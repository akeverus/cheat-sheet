const { test, expect } = require('@playwright/test');
const { execFileSync } = require('node:child_process');
const fs = require('node:fs');
const path = require('node:path');

const root = path.resolve(__dirname, '..');
const assets = path.join(root, 'modules/quiz-app/src/main/resources/static');
const sections = ['Правило', 'Пример', 'Граница', 'Ошибка', 'Связь'];
const ids = [41, 13, 82, 9];
let theory, rest, summaries, repeated;

// Render snapshots with the real Java services and templates. Only this test run needs
// H2 (2.3.232 in the Gradle cache). No application server or database configuration.
test.beforeAll(({}, info) => {
  info.setTimeout(120000);
  const dir = info.outputPath('journey');
  fs.mkdirSync(dir, { recursive: true });
  const init = path.join(dir, 'journey.gradle');
  fs.writeFileSync(init, `
    gradle.projectsEvaluated {
      def app = gradle.rootProject.project(':quiz-app')
      app.dependencies.add('testRuntimeOnly', 'com.h2database:h2:2.3.232')
      app.tasks.register('learningJourneyTest', Test) {
        testClassesDirs = app.sourceSets.test.output.classesDirs
        classpath = app.sourceSets.test.runtimeClasspath
        useJUnitPlatform()
        filter { includeTestsMatching 'com.cheatsheet.quiz.ui.LearningJourneyTest' }
        outputs.upToDateWhen { false }
      }
    }
  `);
  execFileSync('./gradlew', ['--offline', '-I', init, ':quiz-app:learningJourneyTest'],
    { cwd: root, env: { ...process.env, JOURNEY_DIR: dir }, stdio: 'inherit' });
  const read = name => fs.readFileSync(path.join(dir, name + '.html'), 'utf8');
  repeated = read('repeated');
  theory = read('theory');
  rest = read('rest');
  summaries = [read('summary-0'), read('summary-1')];
});

function screen(name, content) {
  const styles = ['tokens', 'base', 'shell', 'components-tabs', 'components-answer', 'components-controls',
    'components-prose', 'pages-' + name];
  return `<!doctype html><html lang="ru" data-design="folio" data-js><meta charset="utf-8">
    ${styles.map(s => `<link rel="stylesheet" href="/css/${s}.css">`).join('')}
    <body class="${name}-page">${content}</body></html>`;
}

function practice(id) {
  return screen('focus', `<main class="ed-page focus-main">
    <div class="focus-task"><div class="focus-question-pane"><h1 class="focus-question">Вопрос ${id}</h1></div></div>
    <form id="interview-form"><input type="hidden" name="questionId" value="${id}">
    <input type="hidden" name="topic" value="demo">
    <div id="interview-options" role="radiogroup" class="options workspace-surface">
    ${ids.map((value, i) => `<label data-option-id="${value}"><input type="radio" required name="optionId"
      value="${value}"><span>Вариант ${'ABCD'[i]}</span></label>`).join('')}
    </div><button id="interview-submit">Ответить</button></form>
    <form id="finish-session" method="post" action="/finish" hidden>
      <button type="submit" data-confirm="Перейти к итогам сессии?"></button>
    </form>
    <a id="next-question" class="hidden">Дальше</a>
    <div data-ui-fragment="post-answer-controls"><p id="result-announce" role="status"></p>
    <div id="result-feedback" class="result-feedback workspace-surface hidden"></div></div></main>
    <script type="module">import { initInterviewForm } from '/js/quiz/interview.js';
      import { initDangerousFormGuard } from '/js/ui/form-guards.js';
      initDangerousFormGuard(); initInterviewForm(); document.body.dataset.ready = 'true';</script>`);
}

async function fits(page) {
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
}

for (const width of [320, 1440]) {
  test(`first mistake through scheduled review at ${width}px`, async ({ page, context, browserName }) => {
    test.setTimeout(60000);
    await page.setViewportSize({ width, height: 800 });
    const answers = [];
    const writes = [];
    // HTTP and the clock transition are simulated. Match every choice to the server fixture.
    await context.route('**/*', route => {
      const request = route.request();
      const { pathname, searchParams } = new URL(request.url());
      const html = body => route.fulfill({ contentType: 'text/html', body,
        headers: { 'Set-Cookie': 'XSRF-TOKEN=fixture' } });
      if (request.method() === 'POST') writes.push(pathname);
      if (/^\/(js|css)\/.+\.(js|css)$/.test(pathname)) return route.fulfill({ path: path.join(assets, pathname) });
      if (pathname === '/practice/retry' && request.method() === 'POST') {
        const fields = new URLSearchParams(request.postData());
        expect(Object.fromEntries(fields)).toMatchObject({ questionId: '1', topic: 'demo', presentationId: 'fixture' });
        // WebKit не поддерживает редирект в route.fulfill. Имитируем переход так же, как для /finish.
        return html('<meta http-equiv="refresh" content="0;url=/practice?questionId=1&amp;topic=demo">');
      }
      if (pathname === '/practice') {
        const id = Number(searchParams.get('questionId')) || Number(searchParams.get('excludeQuestionId')) + 1;
        return html(practice(id));
      }
      if (pathname === '/theory' && searchParams.get('topic') === 'demo' && searchParams.get('section') === 'Q7') {
        return html(screen('result', theory + '<script type="module" src="/js/quiz/theory.js"></script>'));
      }
      if (pathname === '/api/answer') {
        const { questionId, optionId } = request.postDataJSON();
        answers.push([questionId, optionId]);
        const correct = optionId === ids[0];
        return route.fulfill({ json: {
          correct, selectedOptionId: optionId, correctOptionId: ids[0], verdictText: correct ? 'Верно' : 'Неверно',
          session: { index: answers.length, total: 10, finished: answers.length === 10, correct: answers.length - 1, wrong: 1 },
          nextReviewText: 'через день', answerLeadHtml: '<p>Значение увеличится.</p>', answerRestHtml: rest,
          optionExplanations: [{ id: ids[0], explanationHtml: sections.map(s => `<p>${s}</p>`).join('') },
            { id: ids[1], explanationHtml: '<p>Пропущен инкремент.</p>' }],
        } });
      }
      if (pathname === '/fixture/repeated') return html(screen('summary',
        `<main class="ed-page page-canvas">${repeated}</main>`));
      if (pathname === '/finish') return html('<meta http-equiv="refresh" content="0;url=/session-summary">');
      if (['/session-summary', '/fixture/finished-at-deadline'].includes(pathname)) return html(screen('summary',
        `<main class="ed-page page-canvas">${summaries[pathname === '/session-summary' ? 0 : 1]}</main>`));
      return route.fulfill({ json: {} });
    });

    await page.goto('https://trainer.test/practice?topic=demo');
    for (let id = 1; id <= 10; id++) {
      await expect(page.locator('h1')).toHaveText('Вопрос ' + id);
      await expect(page.locator('body')).toHaveAttribute('data-ready', 'true');
      await page.keyboard.press(id === 1 ? '2' : '1');
      await page.keyboard.press('Enter');
      await expect(page.locator('#result-announce')).toHaveText(id === 1 ? 'Неверно' : 'Верно');
      if (id === 1) {
        await page.locator('#feedback-tab-why').press('ArrowRight');
        await expect(page.locator('.distractor-row-mine')).toContainText('Пропущен инкремент');
        await page.locator('#feedback-tab-others').press('ArrowLeft');
        await expect(page.locator('.correct-reason p')).toHaveText(sections);
        await page.locator('.additional-panel summary').press('Enter');
        const code = page.locator('.additional-panel pre code');
        await expect(code).toBeVisible();
        await expect(code).toHaveJSProperty('textContent', 'int value = 1;\nvalue++;\n');
        await fits(page);
        const link = page.getByRole('link', { name: 'Правило инкремента' });
        const opened = page.waitForEvent('popup');
        await link.press('Enter');
        const reader = await opened;
        await expect(reader.locator('article h1')).toHaveText('Вопрос 7');
        await expect(reader.locator('article strong')).toHaveText('Правило 7');
        await fits(reader);
        const closed = reader.waitForEvent('close');
        await reader.locator('#return-to-feedback').focus();
        // Chromium can close the popup before acknowledging the key event.
        await reader.keyboard.down('Enter').catch(error => {
          if (!reader.isClosed()) throw error;
        });
        await closed;
        await page.bringToFront();
        await expect(link).toBeFocused();
        await expect(code).toBeVisible();
        await expect(page.locator('input:checked')).toHaveValue('13');
        await expect(page.locator('.next-review-when')).toHaveText('через день');
        expect(writes).toEqual(['/api/answer']);
      }
      if (id === 10) {
        await expect(page.locator('button#next-question[form="finish-session"]')).toHaveText('Итоги сессии');
        await expect(page.locator('a#next-question')).toHaveCount(0);
      }
      await page.locator('#next-question').press('Enter');
    }
    await expect(page.locator('[data-prompt-cancel]')).toBeFocused();
    await page.locator('[data-prompt-ok]').press('Enter');
    await expect(page.locator('.summary-score-value')).toHaveText('90%');
    await expect(page.locator('.next-btn')).toHaveAttribute('href', '#session-mistakes');
    await page.getByRole('link', { name: 'К списку ошибок (1)', exact: true }).press('Enter');
    const tab = browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab';
    const answer = page.locator('.summary-mistake-card summary');
    await page.keyboard.press(tab);
    await expect(answer).toBeFocused();
    await page.keyboard.press('Enter');
    const lines = page.locator('.summary-mistake-card details p');
    await expect(lines).toHaveText(['Твой ответ: Вариант B', 'Верный ответ: Вариант A']);
    await expect(lines.first()).toBeVisible();
    await fits(page);
    await page.keyboard.press(tab);
    const retry = page.locator('.summary-mistake-item');
    await expect(retry).toBeFocused();
    await expect(retry).toHaveText('Новая попытка');
    await expect(retry).toHaveCount(1);
    await expect(retry).toHaveAccessibleDescription('В новой попытке варианты ответа могут измениться.');
    await expect(page.locator('#mistakes-hint')).toBeVisible();
    await expect(retry).toHaveAttribute('type', 'submit');
    await expect(page.locator('.summary-mistake-question')).toHaveText('Вопрос 1');
    await retry.press('Enter');
    await expect(page).toHaveURL('https://trainer.test/practice?questionId=1&topic=demo');
    await expect(page.locator('h1')).toHaveText('Вопрос 1');
    await page.goBack();
    await expect(page.locator('.summary-score-value')).toHaveText('90%');
    await page.reload();
    await answer.press('Space');
    await expect(lines.last()).toBeVisible();
    await expect(lines.first()).toHaveText('Твой ответ: Вариант B');
    await page.goto('https://trainer.test/fixture/repeated');
    for (const [index, selected, correct] of [[0, 'Вариант B', 'Вариант A'], [1, 'Не знаю', 'Вариант C'],
      [2, 'Вариант D', 'Вариант C']]) {
      await answer.nth(index).press('Enter');
      const pair = page.locator('.summary-mistake-card details').nth(index).locator('p');
      await expect(pair.first()).toBeVisible();
      await expect(pair).toHaveText(['Твой ответ: ' + selected, 'Верный ответ: ' + correct]);
    }
    await fits(page);
    await page.goto('https://trainer.test/session-summary');
    await page.locator('.summary-more summary').press('Enter');
    const current = page.getByRole('link', { name: 'Темы для повторения сейчас', exact: true });
    await expect(current).toHaveAttribute('href', '/topics?state=due');
    await expect(page.getByText(/К повторению на конец занятия/)).toHaveCount(0);
    await fits(page);
    // GET /session-summary reuses the saved snapshot. Compare a separate finish at the deadline.
    await page.goto('https://trainer.test/fixture/finished-at-deadline');
    await page.locator('.summary-more summary').press('Enter');
    await expect(current).toHaveAttribute('href', '/topics?state=due');
    const review = page.getByRole('link', { name: 'К повторению на конец занятия: 1', exact: true });
    await expect(review).toBeVisible();
    expect(await review.evaluate(link => [...link.getClientRects()].every(rect =>
      rect.left >= 0 && rect.right <= innerWidth))).toBe(true);
    await expect(review).toHaveAttribute('href', '/practice?questionId=1');
    await fits(page);
    await review.press('Enter');
    await expect(page.locator('h1')).toHaveText('Вопрос 1');
    expect(answers).toEqual(Array.from({ length: 10 }, (_, i) => [i + 1, i ? ids[0] : ids[1]]));
    expect(writes).toEqual([...Array(10).fill('/api/answer'), '/finish', '/practice/retry']);
  });
}
