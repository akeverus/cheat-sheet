const { test, expect } = require('@playwright/test');
const path = require('node:path');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const exercise = {
  title: 'Проверка срока',
  scenario: 'Срок считают с момента получения снимка. '.repeat(7),
  change: 'Декодирование заняло 2 мс.',
  predictionQuestion: 'Сколько миллисекунд будет снимку?',
  unit: 'мс',
  expected: 60000,
  mechanismQuestion: 'Когда проверяют срок?',
  choices: ['A', 'B', 'C', 'D'].map(letter => ({
    letter, text: 'Объяснение для проверки переноса длинной строки', reason: 'Разбор ' + letter,
  })),
  correctLetter: 'B',
  explanation: 'Проверка пришлась на границу срока. '.repeat(8),
  example: 'if (age >= deadline) { return null; } // <img src=/example.png>',
};

for (const [width, theme, prediction, letter] of [
  [320, 'dark', '60000', 'A'],
  [1440, 'light', '59999', 'B'],
  [320, 'light', '0', 'D'],
  [1440, 'dark', '060000', 'B'],
]) {
  test(`самопроверка после ошибки, ${width}px, ${theme}, ${prediction} и ${letter}`, async ({ page }) => {
    await page.setViewportSize({ width, height: width === 320 ? 568 : 900 });
    const styles = ['tokens', 'reset', 'utilities-core', 'shell', 'components-controls', 'components-transfer-exercise'];
    await page.route('**/*', route => {
      const url = new URL(route.request().url());
      if (url.pathname === '/') {
        return route.fulfill({ contentType: 'text/html; charset=utf-8', body: `<!DOCTYPE html>
          <html lang="ru" data-design="folio" data-theme="${theme}"><meta charset="utf-8">
          ${styles.map(name => `<link rel="stylesheet" href="/css/${name}.css">`).join('')}
          <body class="focus-page"><header class="mobile-header">Тренировка</header>
          <form id="interview-form" action="/answer"></form>
          <div id="result-feedback" tabindex="-1" style="padding-inline: 24px">
            <a href="/practice">Следующий вопрос</a>
            <details open><summary>Подробнее</summary><p style="min-height: 200vh">Разбор</p></details>
          </div><nav class="mobile-nav">Навигация</nav></body></html>` });
      }
      if (url.pathname === '/js/quiz/transfer-exercise.js'
          || styles.some(name => url.pathname === `/css/${name}.css`)) {
        return route.fulfill({ path: path.join(assets, url.pathname) });
      }
      return route.abort();
    });
    await page.goto('https://trainer.test/');
    await page.evaluate(async task => {
      const { appendTransferExercise } = await import('/js/quiz/transfer-exercise.js');
      const feedback = document.querySelector('#result-feedback');
      appendTransferExercise(feedback, null);
      appendTransferExercise(feedback, task);
    }, exercise);
    const requests = [];
    page.on('request', request => requests.push(request.url()));
    const root = page.locator('.transfer-exercise');
    const open = root.locator('summary');
    const input = root.getByRole('textbox', { name: 'Ваш прогноз, мс' });
    const back = root.getByRole('button', { name: 'Вернуться к ошибке' });
    const expectAboveMenu = async locator => {
      const bounds = await locator.evaluate(node => ({
        top: node.getBoundingClientRect().top,
        bottom: node.getBoundingClientRect().bottom,
        header: document.querySelector('.mobile-header').getBoundingClientRect().bottom,
        menu: document.querySelector('.mobile-nav').getBoundingClientRect().top || innerHeight,
      }));
      expect(bounds.top).toBeGreaterThanOrEqual(bounds.header);
      expect(bounds.bottom).toBeLessThanOrEqual(bounds.menu);
    };
    const title = root.locator('h2');
    const feedback = page.locator('#result-feedback');
    await open.click();
    await expect(title).toBeFocused();
    await expectAboveMenu(title);
    await back.click();
    await expect(feedback).toBeFocused();
    await open.press('Enter');
    await expect(title).toBeFocused();
    for (const value of ['', '-1', '1.5', '2e3', '1 235', 'число']) {
      await input.fill(value);
      await input.press('Enter');
      await expect(input).toHaveAttribute('aria-invalid', 'true');
      await expect(root.locator('fieldset')).toBeHidden();
    }
    await input.fill(prediction);
    await input.press('Enter');
    await expect(input).toHaveJSProperty('readOnly', true);
    await expect(root.locator('.transfer-result')).toBeHidden();
    await expect(root.getByRole('radio').first()).toBeFocused();
    await expectAboveMenu(root.getByRole('radio').first());
    const check = root.getByRole('button', { name: 'Проверить объяснение' });
    await expect(check).toBeDisabled();
    if (letter === 'B') await page.keyboard.press('ArrowDown');
    else await root.locator(`[value="${letter}"]`).check();
    await check.click();
    await expect(root.getByRole('heading', { name: 'Результат самопроверки' })).toBeFocused();
    await expectAboveMenu(root.locator('h3'));
    await expectAboveMenu(root.locator('.transfer-number-result'));
    await expectAboveMenu(root.locator('.transfer-reason-result'));
    await expect(root.locator('.transfer-number-result')).toContainText(
      Number(prediction) === exercise.expected ? 'Прогноз совпал.' : 'Прогноз не совпал.');
    await expect(root.locator('.transfer-reason-result')).toContainText(
      letter === 'B' ? 'Объяснение B верно.' : 'Правильный ответ B.');
    await expect(root.locator('.transfer-choice-reason')).toHaveText('Разбор ' + letter);
    await expect(root.locator('pre')).toHaveText(exercise.example);
    await expect(root.locator('img')).toHaveCount(0);
    await expect(root.locator('input:checked')).toBeDisabled();
    expect(await page.evaluate(() => document.documentElement.scrollWidth)).toBeLessThanOrEqual(width);
    await back.click();
    await expect(feedback).toBeFocused();
    await expectAboveMenu(feedback.locator('a').first());
    await open.click();
    await expect(input).toHaveValue(prediction);
    await expect(root.locator(`[value="${letter}"]`)).toBeChecked();
    await expect(root.locator('.transfer-result')).toBeVisible();
    await expect(page.locator('#result-feedback > details').first()).toHaveJSProperty('open', true);
    await expect(page.getByRole('link', { name: 'Следующий вопрос' })).toBeVisible();
    expect(await page.evaluate(() => [localStorage.length, sessionStorage.length])).toEqual([0, 0]);
    expect(requests).toEqual([]);
  });
}
