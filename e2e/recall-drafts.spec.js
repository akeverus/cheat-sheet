const { test, expect } = require('@playwright/test');
const path = require('node:path');
const fs = require('node:fs');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const template = fs.readFileSync(path.join(assets, '../templates/focus-training.html'), 'utf8');
const form = template.match(/<form [^>]*class="typed-answer-input"[\s\S]*?<\/form>/)[0]
  .replace('th:action="@{/flashcard-reveal}"', 'action="/flashcard-reveal"')
  .replace('th:data-question-id="${current.question.id}"', 'data-question-id="42"');
const origin = 'https://fixture.test';
const first = 'd69ab5b5-01e9-4d20-8566-29386b1da7b8';
const other = '319b6db7-8425-4557-bf1c-b31a58dd122c';
const draft = 'Ответ до паузы\n  return a < b;';
const field = '#typed-answer';

function fixture(url) {
  const key = url.searchParams.get('key');
  const binding = key ? `data-recall-key="${key}"` : '';
  const pageClass = { '/login': 'login-page', '/home': 'home-page' }[url.pathname] || 'focus-page';
  let surface = '<form method="post" action="/logout"><button>Выйти</button></form>';
  if (url.pathname === '/practice') {
    surface = form.replace('th:data-recall-key="${presentationId}"', binding);
  } else if (url.pathname === '/answer') {
    surface = `
    <div class="recall-your-answer" data-question-id="42" ${binding} hidden>
      <pre class="recall-your-answer-body">${url.searchParams.has('submitted') ? 'Серверный ответ' : ''}</pre>
    </div>`;
  }
  return `<!doctype html><html lang="ru"><meta charset="utf-8"><body class="${pageClass}">
    ${surface}
    <script type="module" src="/js/app-entry.js"></script>
  </body></html>`;
}

test.beforeEach(async ({ page }) => {
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname.startsWith('/js/')) return route.fulfill({ path: path.join(assets, url.pathname) });
    if (url.pathname.startsWith('/api/')) return route.fulfill({ json: {} });
    if (route.request().method() === 'POST') return route.fulfill({ status: 204 });
    return route.fulfill({ contentType: 'text/html', body: fixture(url) });
  });
});

async function openQuestion(page, id, position = 0) {
  await page.goto(origin + '/practice' + (id ? '?key=' + id + '-' + position : ''));
  await expect(page.locator('.answer-surface')).toHaveClass(/is-numbered/);
}

test('Пауза, другое занятие с тем же вопросом и возврат к своему черновику', async ({ page }) => {
  await openQuestion(page, first);
  await page.locator(field).fill(draft);
  await openQuestion(page, other);
  await expect(page.locator(field)).toHaveValue('');
  await page.locator(field).fill('Второй ответ');
  await openQuestion(page, first);
  await expect(page.locator(field)).toHaveValue(draft, { timeout: 1000 });
  await page.reload();
  await expect(page.locator(field)).toHaveValue(draft);
  await page.locator(field).clear();
  await openQuestion(page, other);
  await expect(page.locator(field)).toHaveValue('Второй ответ');
  await openQuestion(page, first);
  await expect(page.locator(field)).toHaveValue('');
});

test('Повторный показ пуст, длинная серия в другом занятии сохраняет паузу', async ({ page }) => {
  await openQuestion(page, first);
  await page.locator(field).fill(draft);
  for (let position = 0; position < 7; position++) {
    await openQuestion(page, other, position);
    await expect(page.locator(field)).toHaveValue('');
    await page.locator(field).fill('Попытка ' + position);
  }
  await openQuestion(page, first);
  await expect(page.locator(field)).toHaveValue(draft);
  await expect(page.locator('.code-status')).toContainText('2 строки');
  expect(await page.evaluate(() => Object.values(localStorage))).toEqual([]);
});

test('Серверное эхо имеет приоритет, восстановленный текст остаётся текстом', async ({ page }) => {
  await openQuestion(page, first);
  const code = '<b>код</b>\n  return 1;';
  await page.locator(field).fill(code);
  const url = origin + '/answer?key=' + first + '-0';
  await page.goto(url + '&submitted');
  await expect(page.locator('.recall-your-answer')).toBeVisible();
  await expect(page.locator('.recall-your-answer-body')).toHaveText('Серверный ответ');
  await page.goto(url);
  await expect(page.locator('.recall-your-answer')).toBeVisible();
  expect(await page.locator('.recall-your-answer-body').textContent()).toBe(code);
  await expect(page.locator('.recall-your-answer-body b')).toHaveCount(0);
});

test('Без ключа показа нельзя восстановить или записать текст по номеру вопроса', async ({ page }) => {
  await openQuestion(page, first);
  await page.evaluate(() => sessionStorage.setItem('recall-typed-answer', JSON.stringify({ key: '42', text: 'Чужой' })));
  await openQuestion(page);
  await expect(page.locator(field)).toHaveValue('');
  await page.locator(field).fill('Без ключа');
  await expect(page.locator('#recall-draft-warning')).toBeVisible();
  await openQuestion(page);
  await expect(page.locator(field)).toHaveValue('');
  await openQuestion(page, other);
  await expect(page.locator(field)).toHaveValue('');
});

test('Выход из профиля и вход заново очищают только черновики', async ({ page }) => {
  await openQuestion(page, first);
  await page.locator(field).fill(draft);
  await page.evaluate(() => sessionStorage.setItem('unrelated', 'ok'));
  await page.goto(origin + '/home');
  await page.getByText('Выйти').click();
  await openQuestion(page, first);
  await expect(page.locator(field)).toHaveValue('');
  await page.locator(field).fill(draft);
  await page.goto(origin + '/login');
  await openQuestion(page, first);
  await expect(page.locator(field)).toHaveValue('');
  expect(await page.evaluate(() => sessionStorage.getItem('unrelated'))).toBe('ok');
});

for (const failure of ['SecurityError', 'QuotaExceededError']) {
  test(failure + ' показывает предупреждение и сохраняет отправку формы', async ({ page }) => {
    await page.addInitScript(name => {
      const denied = () => { throw new DOMException('Storage denied', name); };
      if (name === 'SecurityError') Object.defineProperty(window, 'sessionStorage', { get: denied });
      else Storage.prototype.setItem = denied;
    }, failure);
    await openQuestion(page, first);
    await page.locator(field).fill(draft);
    await expect(page.locator('#recall-draft-warning')).toBeVisible();
    const request = page.waitForRequest(origin + '/flashcard-reveal');
    await page.getByText('Показать ответ').click();
    const data = new URLSearchParams((await request).postData());
    expect(data.get('typedAnswer').replaceAll('\r\n', '\n')).toBe(draft);
  });
}

test('После повреждения хранилища можно снова сохранить пять последних черновиков', async ({ page }) => {
  await openQuestion(page, first);
  await page.evaluate(() => sessionStorage.setItem('recall-typed-answer', '{'));
  const ids = Array.from({ length: 6 }, (_, i) => first.slice(0, -1) + i);
  for (const id of ids) {
    await openQuestion(page, id);
    await expect(page.locator(field)).toHaveValue('');
    await page.locator(field).fill('Ответ ' + id);
  }
  await openQuestion(page, ids[0]);
  await expect(page.locator(field)).toHaveValue('');
  await openQuestion(page, ids[1]);
  await expect(page.locator(field)).toHaveValue('Ответ ' + ids[1]);
  await openQuestion(page, ids.at(-1));
  await expect(page.locator(field)).toHaveValue('Ответ ' + ids.at(-1));
});
