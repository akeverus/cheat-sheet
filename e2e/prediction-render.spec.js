const { test, expect } = require('@playwright/test');
const { execFileSync } = require('node:child_process');
const fs = require('node:fs');
const path = require('node:path');

const root = path.resolve(__dirname, '..');
const assets = path.join(root, 'modules/quiz-app/src/main/resources/static');
const practice = 'https://fixture.test/practice';
let snapshots;

test.beforeAll(({}, info) => {
  info.setTimeout(120000);
  const dir = info.outputPath('prediction');
  fs.mkdirSync(dir, { recursive: true });
  execFileSync('./gradlew', ['--offline', ':quiz-app:test', '--tests',
    'com.cheatsheet.quiz.ui.PredictionTrainingRenderTest', '--rerun'], {
    cwd: root, env: { ...process.env, PREDICTION_RENDER_DIR: dir }, stdio: 'inherit',
  });
  const read = name => fs.readFileSync(path.join(dir, name), 'utf8');
  const page = name => ({
    contentType: 'text/html; charset=utf-8', body: read(name + '.html'),
    headers: { 'Content-Security-Policy': read(name + '.csp') },
  });
  snapshots = {
    input: page('input'), answer: read('answer.html'), code: page('code'),
    plain: page('plain'), materials: page('materials'), css: read('focus.css'),
  };
});

async function openTraining(page, width, feedback = {}, question = 'code') {
  await page.setViewportSize({ width, height: width === 320 ? 640 : 900 });
  const posts = [];
  await page.context().addCookies([{ url: practice, name: 'XSRF-TOKEN', value: 'fixture' }]);
  await page.addInitScript(() => {
    window.violations = [];
    document.addEventListener('securitypolicyviolation', event => {
      window.violations.push([event.effectiveDirective, event.blockedURI]);
    });
  });
  await page.route('**/*', route => {
    const request = route.request();
    const url = new URL(request.url());
    if (request.method() === 'POST') {
      posts.push(request);
      if (url.pathname !== '/api/answer') return route.fulfill({ status: 204 });
      return route.fulfill({ json: {
        correct: false, selectedOptionId: 1, correctOptionId: 2, verdictText: 'Неверно.',
        answerLeadHtml: '<p>Разбор первой попытки</p>', optionExplanations: [], ...feedback,
      } });
    }
    if (url.pathname === '/practice') {
      return route.fulfill(url.searchParams.has('plain') ? snapshots.plain : snapshots[question]);
    }
    if (url.pathname.startsWith('/css/bundle/')) {
      return route.fulfill({ contentType: 'text/css', body: snapshots.css });
    }
    if (url.pathname.startsWith('/api/')) return route.fulfill({ json: {} });
    const file = path.join(assets, url.pathname);
    return fs.existsSync(file) && fs.statSync(file).isFile() ? route.fulfill({ path: file }) : route.abort();
  });
  await page.goto(practice);
  return posts;
}

for (const width of [320, 1440]) {
  test('Thymeleaf с CSP, открытие с клавиатуры и сохранённый ответ, ' + width, async ({ page, browserName }) => {
    const posts = await openTraining(page, width);
    const toggle = page.getByRole('checkbox', { name: 'Сначала предскажи результат' });
    const group = page.getByRole('radiogroup', { name: 'Варианты ответа' });
    const first = group.getByRole('radio', { name: 'Вариант 1: A. 6' });
    const second = group.getByRole('radio', { name: 'Вариант 2: B. 7' });
    await expect(toggle).toBeVisible();
    await expect(toggle).not.toBeChecked();
    await expect(group).toBeVisible();
    await toggle.press('Space');
    await expect(group).toHaveCount(0);
    await expect(page.locator('.question-code')).toBeVisible();
    await page.goto(practice + '?plain');
    const recall = page.getByRole('checkbox', { name: 'Сначала вспомни ответ' });
    await expect(recall).not.toBeChecked();
    await recall.check();
    await expect(group).toHaveCount(0);
    await recall.uncheck();
    await expect(group).toBeVisible();
    await page.goto(practice);
    await expect(toggle).toBeChecked();
    await expect(group).toHaveCount(0);
    await toggle.focus();
    await page.keyboard.press(browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab');
    const prediction = page.locator('#prediction-text');
    await expect(prediction).toBeFocused();
    await prediction.fill('7 <img src=x>\nВычисление слева направо');
    await prediction.press('Enter');
    expect(posts).toHaveLength(0);
    await page.keyboard.press(browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab');
    await expect(page.getByRole('button', { name: 'Показать варианты' })).toBeFocused();
    await page.keyboard.press('Enter');
    await expect(group).toBeVisible();
    await expect(group).toHaveAccessibleDescription('Выбери один вариант.');
    await expect(first).toBeFocused();
    await expect(first).not.toBeChecked();
    await expect(second).toBeEnabled();
    await page.keyboard.press('2');
    await expect(second).toBeChecked();
    expect(posts).toHaveLength(0);
    await page.keyboard.press('Enter');
    const feedback = page.locator('#result-feedback');
    await expect(feedback).toContainText('Восстановлен ответ A');
    const comparison = feedback.locator('.prediction-comparison');
    await comparison.locator('summary').click();
    await expect(comparison.locator('p')).toHaveText(['7 <img src=x> Вычисление слева направо', '7']);
    await expect(comparison.locator('img')).toHaveCount(0);
    expect(posts[0].postData()).not.toContain('src=x');
    await toggle.uncheck();
    await toggle.check();
    await expect(feedback).toBeVisible();
    await expect(feedback).toContainText('Разбор первой попытки');
    const saved = group.getByRole('radio', { name: 'Твой выбор A. 6' });
    await expect(saved).toBeChecked();
    await expect(saved).toBeDisabled();
    await expect(group.getByRole('radio', { name: 'Правильный ответ B. 7' })).not.toBeChecked();
    await expect(page.locator('#next-question')).toBeVisible();
    expect(posts).toHaveLength(1);
    expect(posts[0].postDataJSON()).toMatchObject({ questionId: 42, optionId: 2 });
    expect(await page.evaluate(() => window.violations)).toEqual([]);
  });

  test.describe('Без JavaScript, ' + width, () => {
    test.use({ javaScriptEnabled: false });
    test('Доступна обычная отправка формы', async ({ page }) => {
      const posts = await openTraining(page, width);
      await expect(page.locator('.prediction-mode')).toBeHidden();
      await expect(page.locator('.question-code')).toBeVisible();
      const group = page.getByRole('radiogroup', { name: 'Варианты ответа' });
      await expect(group).toBeVisible();
      await group.locator('label').last().click();
      await expect(group.getByRole('radio').last()).toBeChecked();
      expect(posts).toHaveLength(0);
      const sent = page.waitForRequest(request => request.method() === 'POST');
      await page.locator('#interview-submit').click();
      const request = await sent;
      expect(new URL(request.url()).pathname).toBe('/answer');
      const data = new URLSearchParams(request.postData());
      expect(data.get('questionId')).toBe('42');
      expect(data.getAll('optionId')).toEqual(['2']);
    });
  });
}

const material = `
  <pre><code>${'value + '.repeat(22)}lastToken</code></pre>
  <pre><code>42</code></pre>
  <div class="table-scroll"><table><tbody><tr>
    ${'<td>1234567890</td>'.repeat(16)}<td>Последняя</td>
  </tr></tbody></table></div>
  <a href="/theory?questionId=42">К теории</a>`;

async function scrollToRight(page, box) {
  expect(await box.evaluate(el => el.scrollWidth - el.clientWidth)).toBeGreaterThan(1);
  try {
    await expect.poll(async () => {
      await page.keyboard.down('ArrowRight');
      return box.evaluate(el => el.scrollWidth - el.clientWidth - el.scrollLeft);
    }, { intervals: [30], timeout: 12000 }).toBeLessThanOrEqual(1);
  } finally {
    await page.keyboard.up('ArrowRight');
  }
}

async function readMaterial(page, panel, tab) {
  const code = panel.locator('pre').first();
  const table = panel.locator('.table-scroll');
  await expect(panel.locator('pre').last()).not.toHaveAttribute('tabindex', '0');
  for (const box of [code, table]) {
    await expect(box).toHaveAttribute('tabindex', '0', { timeout: 2000 });
    await page.keyboard.press(tab);
    await expect(box).toBeFocused();
    expect(await box.evaluate(el => el.matches(':focus-visible') && parseFloat(getComputedStyle(el).outlineWidth) > 0)).toBe(true);
    await scrollToRight(page, box);
    await expect(box).toBeFocused();
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.keyboard.press(tab);
  await expect(panel.getByRole('link', { name: 'К теории' })).toBeFocused();
}

for (const width of [320, 1440]) {
  test('Прокрутка кода и таблицы в скрытом разборе, ' + width, async ({ page, browserName }) => {
    const posts = await openTraining(page, width, {
      answerRestHtml: material, optionExplanations: [{ id: 1, explanationHtml: material }],
    }, 'materials');
    const tab = browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab';
    const toggle = page.locator('#prediction-mode');
    await toggle.check();
    await page.locator('#prediction-reveal').press('Enter');
    await page.keyboard.press('1');
    const selected = page.locator('#interview-options input[value="1"]');
    await expect(selected).toBeChecked();
    await page.locator('#qmtab-code').press('End');
    await expect(page.locator('#qmpanel-diagram')).toBeVisible();
    await page.locator('#qmtab-diagram').press('Home');
    await expect(page.locator('#qmtab-code')).toBeFocused();
    await page.locator('[data-code-action="wrap"]').press('Enter');
    await page.locator('[data-code-action="fullscreen"]').press(tab);
    const viewport = page.locator('.code-viewport');
    await expect(viewport).toBeFocused();
    await page.keyboard.press('ArrowDown');
    await expect(viewport).toBeFocused();
    await scrollToRight(page, viewport);
    await page.keyboard.press(tab);
    await expect(toggle).toBeFocused();
    await expect(selected).toBeChecked();
    expect(posts).toHaveLength(0);
    await selected.press('Enter');
    const details = page.locator('#feedback-panel-why details');
    const others = page.locator('#feedback-panel-others');
    await expect(others).toBeAttached();
    await expect(others).toBeHidden();
    await details.locator('summary').press('Enter');
    await readMaterial(page, details, tab);

    const why = page.locator('#feedback-tab-why');
    await why.press('End');
    await expect(others).toBeVisible();
    await page.keyboard.press(tab);
    await expect(others).toBeFocused();
    await readMaterial(page, others, tab);
    await page.locator('#feedback-tab-others').press('Home');
    await expect(why).toBeFocused();
    await expect(toggle).toBeChecked();
    await expect(selected).toBeChecked();
    expect(posts).toHaveLength(1);
  });
}

for (const width of [320, 1440]) {
  test('Вводная второй карточки после перехода, возврата и ошибки сети, ' + width, async ({ page }) => {
    const posts = await openTraining(page, width);
    await expect(page.locator('.quiz-input')).toHaveCount(0);
    await page.locator('#prediction-mode').check();
    await page.locator('#prediction-reveal').press('Enter');
    await page.keyboard.press('1');
    await page.locator('#interview-options input:checked').press('Enter');

    // Только навигация на /practice получает HTML второго вопроса.
    await page.route('**/practice?*', route => {
      const request = route.request();
      if (request.isNavigationRequest() && new URL(request.url()).searchParams.get('excludeQuestionId') === '42') {
        return route.fulfill(snapshots.input);
      }
      return route.fallback();
    });
    // The link is already in the DOM while the answer request is pending.
    const next = page.locator('#next-question');
    await expect(next).toBeVisible();
    await expect(next).toHaveAttribute('href', /[?&]excludeQuestionId=42(?:&|$)/);
    await next.press('Enter');
    await expect(page).toHaveURL(url => url.pathname === '/practice'
      && url.searchParams.get('excludeQuestionId') === '42');
    const input = page.locator('.quiz-input');
    async function checkInput() {
      await expect(page.locator('#interview-form input[name=questionId]')).toHaveValue('43');
      await expect(page.locator('.question-code code')).toHaveText('print(2 + 2)');
      await expect(input.getByRole('table')).toBeVisible();
      await expect(input.getByRole('row').last().getByRole('cell')).toHaveText(
        ['Б', '9', 'Z', 'Омск', '204', 'Юг', '2']);
      if (width === 320) await expect(input.locator('.table-scroll')).toHaveAttribute('tabindex', '0');
      await expect(page.locator('body')).not.toContainText(/STALE|SOLUTION|quiz-input|Быстрее Б/);
      expect(await page.evaluate(() => window.violations)).toEqual([]);
    }
    await checkInput();
    await page.goto(practice + '?plain');
    await expect(input).toHaveCount(0);
    await page.goBack();
    await checkInput();
    await expect(page.locator('#prediction-mode')).toBeChecked();
    await page.locator('#prediction-reveal').press('Enter');
    await page.keyboard.press('1');
    const selected = page.locator('#interview-options input[value="3"]');
    await expect(selected).toBeChecked();
    expect(posts.map(request => request.postDataJSON().questionId)).toEqual([42]);
    const attempts = [];
    await page.route('**/api/answer', route => {
      attempts.push(route.request().postDataJSON());
      if (attempts.length === 1) return route.abort('failed');
      return route.fulfill({ json: {
        correct: false, selectedOptionId: 3, correctOptionId: 4, verdictText: 'Неверно.',
        answerHtml: snapshots.answer, answerLeadHtml: '', answerRestHtml: snapshots.answer,
        optionExplanations: [],
      } });
    });
    await selected.press('Enter');
    await expect(page.getByText(/Сервер недоступен/)).toBeVisible();
    await checkInput();
    await expect(selected).toBeChecked();
    await page.locator('#interview-submit').press('Enter');
    await expect(page.locator('#result-feedback .result-lead')).toContainText('SOLUTION');
    await expect(page.locator('#result-feedback .result-lead table')).toBeVisible();
    expect(attempts.map(({ questionId, optionId }) => [questionId, optionId])).toEqual([[43, 3], [43, 3]]);
  });

  test('Явная вводная до ответа и после очистки разбора, ' + width, async ({ page, browserName }) => {
    const posts = await openTraining(page, width, {
      selectedOptionId: 3, correctOptionId: 4, answerHtml: snapshots.answer, answerLeadHtml: '', answerRestHtml: snapshots.answer,
    }, 'input');
    const tab = browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab';
    const input = page.locator('.quiz-input');
    await expect(page.locator('body')).not.toContainText(/STALE|SOLUTION|quiz-input|Быстрее Б/);
    await expect(page.locator('.question-code code')).toHaveText('print(2 + 2)');
    const toggle = page.locator('#prediction-mode');
    await toggle.check();
    async function checkTable(container) {
      const table = container.getByRole('table');
      await expect(table).toBeVisible();
      await expect(table.getByRole('columnheader')).toHaveText(
        ['Участник', 'Время', 'Группа', 'Город', 'Номер', 'Команда', 'Финиш']);
      await expect(table.getByRole('cell')).toHaveText(
        ['А', '12', 'X|Y', 'Казань', '103', 'Север', '1', 'Б', '9', 'Z', 'Омск', '204', 'Юг', '2']);
      const box = container.locator('.table-scroll');
      if (width === 320) {
        await expect(box).toHaveAttribute('tabindex', '0');
        await box.focus();
        await scrollToRight(page, box);
        await expect(box).toBeFocused();
        await page.keyboard.press(tab);
        await expect(box).not.toBeFocused();
      }
      expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
    }
    await checkTable(input);
    expect(posts).toHaveLength(0);
    await page.locator('#prediction-reveal').press('Enter');
    await page.keyboard.press('1');
    await page.locator('#interview-options input[value="3"]').press('Enter');
    const answer = page.locator('#result-feedback .result-lead');
    await expect(answer).toContainText('SOLUTION');
    await expect(answer).not.toContainText('[!quiz-input]');
    await checkTable(answer);
    expect(posts).toHaveLength(1);
    expect(await page.evaluate(() => window.violations)).toEqual([]);
  });
}
