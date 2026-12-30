const { test, expect } = require('@playwright/test');
const path = require('node:path');

const source = `from threading import Event, Thread

ready = Event()

def publish():
\tready.set()

worker = Thread(target=publish)
worker.start()
print("<A & B>" if ready.is_set() else "[[0]]")`;

async function openPilot(page, width) {
  await page.setViewportSize({ width, height: width === 320 ? 640 : 900 });
  await page.addInitScript(() => {
    window.copies = [];
    Object.defineProperty(navigator.clipboard, 'writeText', {
      value: async text => { window.copies.push(text); },
    });
  });
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.origin !== 'https://pilot.test' || route.request().method() !== 'GET'
      || !/^\/(e2e\/prediction|modules\/quiz-app\/src\/main\/resources\/static)\//.test(url.pathname)) {
      return route.abort();
    }
    return route.fulfill({ path: path.join(__dirname, '..', url.pathname) });
  });
  await page.goto('https://pilot.test/e2e/prediction/index.html');
  await expect(page.locator('.question-code .hljs-string').first()).toBeVisible();
}

async function fits(page) {
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
}

for (const width of [320, 1440]) {
  test('Прогноз и смена условия с клавиатуры, ' + width, async ({ page, browserName }) => {
    await openPilot(page, width);
    const progress = page.locator('#progress');
    const radios = page.getByRole('radio');
    const submit = page.getByRole('button', { name: 'Проверить ответ' });
    const reveal = page.locator('#reveal');
    await expect(page.locator('form')).toBeHidden();
    await fits(page);
    await reveal.focus();
    await page.keyboard.press('Enter');
    await expect(radios.first()).toBeFocused();
    await expect(submit).toBeDisabled();
    await expect(progress).toContainText('Попыток: 0');
    await page.keyboard.press('Space');
    await page.keyboard.press('ArrowDown');
    await page.keyboard.press('ArrowDown');
    await expect(radios.last()).toBeChecked();
    await expect(progress).toContainText('Попыток: 0');
    await expect(page.locator('section')).toBeHidden();
    // В WebKit на macOS Option+Tab включает кнопки в обход фокуса.
    await page.keyboard.press(browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab');
    await expect(submit).toBeFocused();
    await page.keyboard.press('Enter');
    await expect(page.locator('h2')).toBeFocused();
    await expect(page.locator('h2')).toHaveText('Верно');
    await expect(progress).toContainText('Попыток: 1');
    await expect(submit).toBeDisabled();
    await page.locator('#next').press('Enter');
    await expect(page.locator('h1')).toBeFocused();
    await expect(page.locator('form')).toBeHidden();
    await expect(page.locator('.question-code code')).toHaveJSProperty('textContent',
      source.replace('worker.start()', 'worker.start()\nworker.join()'));
    await reveal.press('Space');
    await expect(page.locator(':checked')).toHaveCount(0);
    await expect(progress).toContainText('Попыток: 1');
    await radios.nth(1).press('Space');
    await submit.press('Enter');
    await expect(progress).toContainText('Попыток: 2');
    await expect(page.locator('h2')).toHaveText('Верно');
    await expect(page.locator('#reason')).toContainText('join()');
    await fits(page);
    await page.locator('#next').press('Enter');
    await expect(progress).toContainText('Попыток: 0');
  });

  test('Обычный режим и точный текст при копировании до и после ответа, ' + width, async ({ page }) => {
    await openPilot(page, width);
    await page.locator('#ordinary').check();
    await expect(page.locator('#reveal')).toBeHidden();
    await expect(page.getByRole('radio')).toHaveCount(3);
    const code = page.locator('.question-code code');
    const wrap = page.locator('[data-code-action=wrap]');
    for (const enabled of [true, false]) {
      await expect(wrap).toHaveAttribute('aria-pressed', String(enabled));
      await expect(code).toHaveJSProperty('textContent', source);
      await page.locator('[data-code-action=copy]').click();
      await fits(page);
      await wrap.click();
    }
    await page.getByRole('radio').first().check();
    await expect(page.locator('#progress')).toContainText('Попыток: 0');
    await page.locator('form button').click();
    await expect(page.locator('h2')).toHaveText('Попробуем разобраться');
    await page.locator('summary').click();
    await expect(page.locator('details code')).toHaveJSProperty('textContent', source);
    await page.locator('.code-copy-btn').click();
    expect(await page.evaluate(() => window.copies)).toEqual([source, source, source]);
    await fits(page);
    await page.locator('#next').click();
    await expect(page.getByRole('radio')).toHaveCount(3);
    await expect(page.locator('form button')).toBeDisabled();
  });
}

for (const width of [320, 1440]) {
  test('Т3 сохраняет границы строк, отступы и литералы в Clipboard API, ' + width, async ({ page }) => {
    await openPilot(page, width);
    const listing = '    if left < right and ready:\n\t\temit("A & B", [[0]])\n\n'
      + '    finish_with_a_very_long_identifier_to_force_visual_wrapping("<tag>", "[[topic|тема]]")  ';
    // Имитируем два входа панели копирования. Рендерер Markdown завершает блок переводом строки.
    await page.evaluate(async text => {
      const { highlightPageCodeBlocks } = await import('/modules/quiz-app/src/main/resources/static/js/content/highlight.js');
      for (const block of document.querySelectorAll('pre code')) {
        block.textContent = block.closest('details') ? text + '\n' : text;
        block.className = block.closest('details') ? 'language-python3' : 'language-python';
        delete block.dataset.highlighted;
      }
      highlightPageCodeBlocks();
    }, listing);
    await expect(page.locator('.question-code code')).toHaveJSProperty('textContent', listing);
    await page.locator('[data-code-action=copy]').click();
    await page.locator('[data-code-action=wrap]').click();
    await page.locator('[data-code-action=copy]').click();
    await page.locator('#reveal').click();
    await page.getByRole('radio').last().check();
    await page.locator('form button').click();
    await page.locator('summary').click();
    await expect(page.locator('details code')).toHaveJSProperty('textContent', listing + '\n');
    await page.locator('.code-copy-btn').click();
    expect(await page.evaluate(() => window.copies)).toEqual([listing, listing, listing + '\n']);
    await fits(page);
  });
}
