const { test, expect } = require('@playwright/test');
const path = require('node:path');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const styles = ['tokens', 'base', 'shell', 'components-answer', 'components-controls',
  'components-notice', 'pages-focus'];
const html = `<!doctype html><html lang="ru" data-design="folio" data-js data-motion="off"><meta charset="utf-8">
  ${styles.map(name => `<link rel="stylesheet" href="/css/${name}.css">`).join('')}
  <body class="focus-page"><section class="focus-training"><main class="focus-main">
  <form id="interview-form"><input type="hidden" name="questionId" value="11">
    <div class="options workspace-surface" id="interview-options" role="radiogroup">
      ${[1, 2, 3, 4].map(id => `<label data-option-id="${id}">
        <input type="radio" name="optionId" value="${id}" required>
        <span>Вариант ${'ABCD'[id - 1]} ${id === 3 ? 'длинный текст '.repeat(80) : ''}</span></label>`).join('')}
    </div>
    <div data-ui-fragment="training-actions"><div class="action-footer">
      <button class="btn" id="interview-submit">Проверить ответ</button>
      <a id="next-question" class="hidden" href="/practice">Дальше</a>
    </div></div>
  </form>
  <div data-ui-fragment="post-answer-controls">
    <div id="interview-alert" data-notice-host="page" class="notice hidden" role="alert" aria-live="assertive" hidden></div>
    <p id="result-announce" role="status"></p><div id="result-feedback" class="hidden"></div>
  </div>
  <div class="focus-companions"><p>${'Материал о теме. '.repeat(100)}</p><a href="/theory">Теория</a></div>
  </main></section>
  <script type="module">import { initInterviewForm } from '/js/quiz/interview.js'; initInterviewForm();</script>`;

test.use({ viewport: { width: 320, height: 568 }, reducedMotion: 'reduce' });

test.beforeEach(async ({ page }) => {
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname === '/practice') return route.fulfill({ contentType: 'text/html', body: html,
      headers: { 'Set-Cookie': 'XSRF-TOKEN=fixture' } });
    if (/^\/(js|css)\/.+\.(js|css)$/.test(url.pathname)) return route.fulfill({ path: path.join(assets, url.pathname) });
    return route.abort();
  });
  await page.goto('https://trainer.test/practice');
  await page.keyboard.press('2');
  await expect(page.locator('input[value="2"]')).toBeChecked();
});

test('keyboard retry preserves B and describes each failure until success', async ({ page }) => {
  const button = page.locator('#interview-submit');
  const alert = page.getByRole('alert');
  const conflict = 'Вопрос изменился. Обнови страницу и ответь снова.';
  const requests = [];
  await page.locator('#interview-alert').evaluate(host => {
    window.failures = [];
    new MutationObserver(records => {
      for (const record of records) {
        for (const node of record.addedNodes) {
          if (node.textContent) window.failures.push(node.textContent);
        }
      }
    }).observe(host, { childList: true });
  });
  await page.route('**/api/answer', route => {
    requests.push(route.request().postDataJSON());
    if (requests.length <= 2) return route.fulfill({ status: 503 });
    if (requests.length === 3) return route.abort('failed');
    if (requests.length === 4) return route.fulfill({ status: 409, json: { status: 409, detail: conflict } });
    return route.fulfill({ json: { correct: false, selectedOptionId: 2, correctOptionId: 1,
      verdictText: 'Неверно', answerLeadHtml: '<p>Разбор</p>', optionExplanations: [] } });
  });
  const messages = [];
  for (const message of [/повтори отправку/i, /повтори отправку/i, /соединение/, conflict]) {
    const request = page.waitForRequest('**/api/answer');
    await page.keyboard.press('Enter');
    await request;
    await expect(button).toBeEnabled();
    await expect(alert).toHaveText(message);
    await expect(button).toBeFocused();
    await expect(button).toBeInViewport({ ratio: 1 });
    await expect(page.locator('input[value="2"]')).toBeChecked();
    await expect(page.locator('#result-announce')).toBeEmpty();
    await expect(page.locator('#result-feedback')).toBeHidden();
    await expect(alert).toBeInViewport({ ratio: 1 });
    await expect(page.locator('#pending-status')).toBeEmpty();
    const text = await alert.innerText();
    messages.push(text);
    expect(await page.evaluate(() => window.failures)).toEqual(messages);
    await expect(button).toHaveAccessibleDescription(text);
  }
  await page.keyboard.press('Enter');
  await expect(page.locator('#result-announce')).toHaveText('Неверно');
  await expect(alert).toHaveCount(0);
  await expect(button).not.toHaveAttribute('aria-describedby');
  expect(requests.map(r => r.optionId)).toEqual([2, 2, 2, 2, 2]);
  expect(new Set(requests.map(r => r.clientAttemptId)).size).toBe(1);
});

test('Tab during submission keeps the chosen link in view after failure', async ({ page, browserName }) => {
  let intercept;
  const intercepted = new Promise(resolve => { intercept = resolve; });
  await page.route('**/api/answer', intercept);
  await page.keyboard.press('Enter');
  const route = await intercepted;
  await page.keyboard.press(browserName === 'webkit' ? 'Alt+Tab' : 'Tab');
  const link = page.getByRole('link', { name: 'Теория' });
  await expect(link).toBeFocused();
  await expect(link).toBeInViewport();
  await route.fulfill({ status: 503 });
  await expect(page.getByRole('alert')).toBeVisible();
  // Дожидаемся отрисовки прокрутки, иначе проверка может увидеть старую позицию ссылки.
  await page.evaluate(() => new Promise(resolve => {
    requestAnimationFrame(() => requestAnimationFrame(() => resolve()));
  }));
  await expect(link).toBeFocused();
  await expect(link).toBeInViewport();
  await expect(page.locator('#interview-submit')).toHaveAccessibleDescription(/повтори отправку/i);
});
