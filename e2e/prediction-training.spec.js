const { test, expect } = require('@playwright/test');
const fs = require('node:fs');
const path = require('node:path');

const resources = path.resolve(__dirname, '../modules/quiz-app/src/main/resources');
const template = fs.readFileSync(path.join(resources, 'templates/focus-training.html'), 'utf8');
const panel = template.match(/<div class="prediction-mode"[\s\S]*?id="prediction-reveal"[\s\S]*?<\/button>\s*<\/div>/)[0];
const css = ['tokens', 'base', 'shell', 'components-controls', 'components-answer', 'components-prose'];

function question(kind) {
  const code = kind !== 'plain';
  return `<!doctype html><html lang="ru" data-design="folio" data-js="true">
    <meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    ${css.map(name => `<link rel="stylesheet" href="/css/${name}.css">`).join('')}
    <body class="focus-page"><main id="main-content" class="ed-page" tabindex="-1">
    <section class="focus-training"><div class="focus-main">
    <div class="focus-task"><div class="focus-question-pane">
      <h1 class="focus-question">Чему равно выражение 3 + 4?</h1>
      ${code ? `<div class="question-materials is-ready"><div class="question-code-wrap is-code-wrap" data-content-type="CODE">
        <div class="code-viewport"><pre class="question-code"><code>print(3 + 4)</code></pre></div>
      </div></div>` : ''}
    </div></div>
    <form id="interview-form" action="/answer" method="post">
      <input type="hidden" name="questionId" value="42">
      ${code ? panel : ''}
      <p id="options-flow-hint" class="visually-hidden">Выбери один вариант</p>
      <div class="options workspace-surface" id="interview-options" role="radiogroup">
        <label data-option-id="1"><input required name="optionId" type="radio" value="1" ${kind === 'selected' ? 'checked' : ''}><span>6</span></label>
        <label data-option-id="2"><input required name="optionId" type="radio" value="2"><span>7</span></label>
      </div>
      <div data-ui-fragment="training-actions"><div class="action-footer" id="action-footer">
        <button type="submit" id="interview-submit" class="btn">Проверить ответ</button>
        <a id="next-question" class="btn next-btn hidden" href="/practice">Следующий вопрос</a>
      </div></div>
      <div class="skip-action"><button class="skip-btn" type="submit" formnovalidate formaction="/skip">Не знаю ответа</button></div>
    </form>
    <div data-ui-fragment="post-answer-controls">
      <div id="result-feedback" class="result-feedback workspace-surface ${kind === 'review' ? '' : 'hidden'}">${kind === 'review' ? 'Сохранённый разбор' : ''}</div>
    </div></div></section></main>
    <script type="module" src="/js/app-entry.js"></script></body></html>`;
}

async function fixture(page, width) {
  await page.setViewportSize({ width, height: width === 320 ? 640 : 900 });
  const posts = [];
  await page.context().addCookies([{ url: 'https://fixture.test', name: 'XSRF-TOKEN', value: 'fixture' }]);
  await page.route('**/*', route => {
    const request = route.request();
    const url = new URL(request.url());
    if (request.method() === 'POST') {
      posts.push(url.pathname);
      if (url.pathname !== '/api/answer') return route.fulfill({ status: 204 });
      expect(request.postDataJSON()).toMatchObject({ questionId: 42, optionId: 2 });
      return route.fulfill({ json: {
        correct: false, selectedOptionId: 1, correctOptionId: 2, verdictText: 'Неверно.',
        answerLeadHtml: '<p>Разбор первой попытки</p>', optionExplanations: [],
      } });
    }
    if (url.pathname === '/practice') return route.fulfill({
      contentType: 'text/html', body: question(url.searchParams.get('kind')),
    });
    if (/^\/(js|css)\//.test(url.pathname)) return route.fulfill({ path: path.join(resources, 'static', url.pathname) });
    if (url.pathname.startsWith('/api/')) return route.fulfill({ json: {} });
    return route.abort();
  });
  await page.goto('https://fixture.test/practice');
  return posts;
}

async function fits(page) {
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
}

for (const width of [320, 1440]) {
  test('Прогноз, горячие клавиши и восстановление ответа, ' + width, async ({ page }) => {
    const posts = await fixture(page, width);
    const toggle = page.locator('#prediction-mode');
    const reveal = page.locator('#prediction-reveal');
    const options = page.locator('#interview-options');
    const submit = page.locator('#interview-submit');
    await expect(toggle).toBeVisible();
    await expect(toggle).not.toBeChecked();
    await expect(options).toBeVisible();
    await toggle.press('Space');
    await expect(options).toBeHidden();
    await expect(submit).toBeHidden();
    await expect(page.locator('.skip-btn')).toBeHidden();
    await expect(page.locator('h1')).toBeVisible();
    await expect(page.locator('.question-code')).toBeVisible();
    await fits(page);
    await page.locator('main').focus();
    for (const key of ['2', 'ArrowDown', 'ArrowUp', 'Enter']) await page.keyboard.press(key);
    await expect(options.locator(':checked')).toHaveCount(0);
    await expect(reveal).toBeVisible();
    await reveal.press('Enter');
    await expect(options.locator('input').first()).toBeFocused();
    await expect(submit).toBeDisabled();
    await expect(options.locator(':checked')).toHaveCount(0);
    await page.keyboard.press('2');
    await expect(submit).toBeEnabled();
    expect(posts).toEqual([]);
    await page.keyboard.press('Enter');
    await expect(page.locator('#result-feedback')).toContainText('Восстановлен ответ');
    await toggle.uncheck();
    await toggle.check();
    await expect(options).toBeVisible();
    await expect(options.locator('input').first()).toBeChecked();
    await expect(options.locator('input').first()).toBeDisabled();
    await expect(page.locator('#result-feedback')).toContainText('Разбор первой попытки');
    await expect(page.locator('#next-question')).toBeVisible();
    expect(posts).toEqual(['/api/answer']);
    await fits(page);
  });

  test('Режим сохраняется только для подходящих вопросов, ' + width, async ({ page }) => {
    const posts = await fixture(page, width);
    const toggle = page.locator('#prediction-mode');
    const options = page.locator('#interview-options');
    await toggle.check();
    for (const kind of ['plain', 'selected', 'review']) {
      await page.goto('https://fixture.test/practice?kind=' + kind);
      await expect(page.locator('#interview-submit')).toHaveAttribute('title', /Клавиши/);
      await expect(options).toBeVisible();
      if (kind === 'plain') await expect(toggle).toHaveCount(0);
      if (kind === 'selected') await expect(options.locator('input').first()).toBeChecked();
      if (kind === 'review') await expect(page.locator('#result-feedback')).toBeVisible();
    }
    await page.goto('https://fixture.test/practice?kind=next');
    await expect(toggle).toBeChecked();
    await expect(options).toBeHidden();
    await toggle.uncheck();
    await expect(options).toBeVisible();
    await page.reload();
    await expect(toggle).toBeVisible();
    await expect(toggle).not.toBeChecked();
    await expect(options).toBeVisible();
    expect(posts).toEqual([]);
  });
}

test('Без sessionStorage переключатель работает на текущей странице', async ({ page }) => {
  await page.addInitScript(() => Object.defineProperty(window, 'sessionStorage', {
    get() { throw new DOMException('Forbidden', 'SecurityError'); },
  }));
  const posts = await fixture(page, 320);
  await page.locator('#prediction-mode').check();
  await page.locator('#prediction-reveal').press('Space');
  await expect(page.locator('#interview-options')).toBeVisible();
  await page.reload();
  await expect(page.locator('#prediction-mode')).toBeVisible();
  await expect(page.locator('#interview-options')).toBeVisible();
  expect(posts).toEqual([]);
});

test.describe('Обычная форма без JS', () => {
  test.use({ javaScriptEnabled: false });
  test('Код, выбор и отправка доступны', async ({ page }) => {
    const posts = await fixture(page, 320);
    await expect(page.locator('.prediction-mode')).toBeHidden();
    await expect(page.locator('.question-code')).toBeVisible();
    await page.locator('#interview-options label').first().click();
    await page.locator('#interview-submit').click();
    await expect.poll(() => posts).toEqual(['/answer']);
  });
});

test('Пока загружается JS, варианты не мелькают. При сбое остаётся обычная форма', async ({ page }) => {
  await fixture(page, 320);
  await page.locator('#prediction-mode').check();
  let release;
  const blocked = new Promise(resolve => { release = resolve; });
  await page.route('**/js/app-entry.js', async route => {
    await blocked;
    await route.abort();
  });
  await page.goto('https://fixture.test/practice?kind=slow', { waitUntil: 'commit' });
  const options = page.locator('#interview-options');
  try {
    await expect(options).toBeAttached();
    await expect(options).toBeHidden();
    await expect(page.locator('.question-code')).toBeVisible();
  } finally {
    release();
  }
  const fallback = page.getByRole('button', { name: 'Показать варианты без прогноза' });
  await expect(fallback).toBeVisible();
  await expect(options).toBeHidden();
  await fallback.click();
  await expect(options).toBeVisible();
  await expect(page.locator('#interview-submit')).toBeEnabled();
});

test('Возврат с восстановленным выбором открывает форму без отправки', async ({ page }) => {
  const posts = await fixture(page, 320);
  await page.locator('#prediction-mode').check();
  await page.evaluate(() => {
    document.querySelector('input[name="optionId"]').checked = true;
    window.dispatchEvent(new PageTransitionEvent('pageshow', { persisted: true }));
  });
  await expect(page.locator('#interview-options')).toBeVisible();
  await expect(page.locator('#interview-submit')).toBeEnabled();
  expect(posts).toEqual([]);
});
