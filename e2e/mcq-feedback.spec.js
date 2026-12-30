const { test, expect } = require('@playwright/test');
const path = require('node:path');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const ids = [41, 13, 82, 9];
const letters = 'ABCD';

async function practice(page, width, key, saved, explain = true, session) {
  await page.setViewportSize({ width, height: 720 });
  const styles = ['tokens', 'base', 'shell', 'components-tabs', 'components-answer', 'components-controls', 'components-prose'];
  const options = ids.map((id, i) => `<label data-option-id="${id}">
    <input type="radio" name="optionId" value="${id}" required><span>Вариант ${letters[i]}</span></label>`);
  const html = `<!doctype html><html data-design="instrument" data-js lang="ru"><meta charset="utf-8">
    ${styles.map(name => `<link rel="stylesheet" href="/css/${name}.css">`).join('')}
    <body class="focus-page"><main class="focus-main">
    <div class="focus-task"><div class="focus-question-pane">
    <h1 class="focus-question">${'Длинное условие вопроса '.repeat(28)}<span>Оговорка</span></h1>
    <div class="question-materials is-ready"><pre>Код</pre></div></div></div>
    <form id="interview-form"><input type="hidden" name="questionId" value="11">
    <p id="options-flow-hint">Выбери ответ</p>
    <div id="interview-options" role="radiogroup" class="options workspace-surface" aria-describedby="options-flow-hint">
    ${options.join('')}</div><button id="interview-submit">Ответить</button></form>
    <a id="next-question" class="hidden">Дальше</a>
    <div data-ui-fragment="post-answer-controls"><p id="result-announce" role="status"></p>
    <div id="result-feedback" class="result-feedback workspace-surface hidden"></div></div></main>
    <script type="module">import { initInterviewForm } from '/js/quiz/interview.js'; initInterviewForm();</script>`;
  let recorded;
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname === '/practice' && url.searchParams.has('excludeQuestionId')) {
      return route.fulfill({ contentType: 'text/html', body: '<h1>Q2</h1>' });
    }
    if (url.pathname === '/practice') return route.fulfill({ headers: { 'Set-Cookie': 'XSRF-TOKEN=fixture' }, contentType: 'text/html', body: html });
    if (/^\/(js|css)\/.+\.(js|css)$/.test(url.pathname)) return route.fulfill({ path: path.join(assets, url.pathname) });
    if (url.pathname !== '/api/answer') return route.fulfill({ json: {} });
    const payload = route.request().postDataJSON();
    if (saved !== undefined && !recorded) {
      recorded = payload;
      return route.abort('failed');
    }
    if (recorded) {
      expect(payload.clientAttemptId).toBe(recorded.clientAttemptId);
      expect(payload.optionId).toBe(ids[1]);
    }
    const selected = ids.indexOf((recorded ?? payload).optionId);
    return route.fulfill({ json: {
      session, nextReviewText: 'через 3 дня',
      correct: key === selected, correctOptionId: ids[key], selectedOptionId: ids[selected],
      verdictText: key === selected ? 'Верно' : 'Неверно',
      answerLeadHtml: '<p>LEAD</p>', answerRestHtml: '<p>REST</p><a href="/theory?topic=demo&amp;section=Q7">Правило</a>',
      optionExplanations: ids.map((id, i) => ({ id, explanationHtml: !explain && key === i ? '' :
        Array.from({ length: key === i ? 5 : 4 }, (_, n) => `<p>${letters[i]}_${n}</p>`).join('') })),
    } });
  });
  await page.goto('https://trainer.test/practice');
}

async function checkTail(page) {
  const tail = page.getByText('Оговорка', { exact: true });
  await tail.scrollIntoViewIfNeeded();
  await expect(tail).toBeInViewport({ ratio: 0.95 });
  await expect(tail).toHaveCSS('visibility', 'visible');
  expect(await tail.evaluate(el => {
    const r = el.getBoundingClientRect();
    return document.elementFromPoint(r.x + r.width / 2, r.y + r.height / 2) === el;
  })).toBe(true);
}

for (const width of [320, 1279, 1280, 1440]) {
  for (const choice of [0, 1]) {
    test(`feedback at ${width}px after ${letters[choice]}`, async ({ page, browserName }) => {
      const tab = browserName === 'webkit' ? 'Alt+Tab' : 'Tab';
      await practice(page, width, 0);
      await checkTail(page);
      await page.keyboard.press(String(choice + 1));
      await page.keyboard.press('Enter');
      await expect(page.locator('#result-feedback')).toBeFocused();
      await expect(page.locator('#result-announce')).toHaveText(choice ? 'Неверно' : 'Верно');
      await expect(page.locator('.result-verdict')).toBeInViewport();
      await expect(page.locator('#interview-options')).not.toHaveAttribute('aria-describedby');
      for (const button of await page.locator('.confidence-btn').all()) {
        await page.keyboard.press(tab);
        await expect(button).toBeFocused();
      }
      await page.keyboard.press(tab);
      await expect(page.locator('#next-question')).toBeFocused();
      await page.keyboard.press(tab);
      await expect(page.locator('#feedback-tab-why')).toBeFocused();
      await page.keyboard.press(tab);
      await expect(page.locator('#feedback-panel-why')).toBeFocused();
      await expect(page.locator('.correct-reason p')).toHaveText(['A_0','A_1','A_2','A_3','A_4']);
      await expect(page.getByText('LEAD')).toBeVisible();
      await page.locator('.additional-panel summary').click();
      await expect(page.getByText('REST')).toBeVisible();
      await page.locator('#feedback-tab-why').press('ArrowRight');
      await page.keyboard.press(tab);
      await expect(page.locator('#feedback-panel-others')).toBeFocused();
      await expect(page.locator('.distractor-row-mine')).toHaveCount(choice);
      if (choice) await expect(page.locator('#reason-B')).toContainText('Твой выбор B');
      for (const letter of 'BCD') {
        await expect(page.locator(`#reason-${letter} p`)).toHaveText([0,1,2,3].map(n => letter + '_' + n));
      }
      await page.keyboard.press('Shift+' + tab);
      await expect(page.locator('#feedback-tab-others')).toBeFocused();
      await expect(page.locator('#feedback-panel-why')).toBeHidden();
      await checkTail(page);
    });
  }
}

for (const saved of [0, 2]) {
  test(`restores ${letters[saved]} after B`, async ({ page }) => {
    await practice(page, 320, 2, saved, saved === 2);
    await page.keyboard.press(String(saved + 1));
    await page.keyboard.press('Enter');
    await expect(page.locator('#interview-submit')).toBeEnabled();
    await expect(page.locator('#result-feedback')).toBeHidden();
    await page.getByRole('radio').nth(saved).focus();
    await page.keyboard.press('2');
    await page.keyboard.press('Enter');
    const note = `Восстановлен ответ ${letters[saved]}. Последний выбор B не оценивался.`;
    await expect(page.locator('.result-replay-note')).toHaveText(note);
    await expect(page.locator('#result-announce')).toHaveText(note + (saved ? ' Верно' : ' Неверно'));
    const radio = page.getByRole('radio').nth(saved);
    await expect(radio).toBeChecked();
    await expect(radio).toHaveAccessibleName(saved ? /^Правильный ответ C/ : /^Твой выбор A/);
    await expect(radio).toHaveAttribute('aria-details', 'reason-' + letters[saved]);
    await expect(page.locator('.correct-reason')).toHaveCount(saved ? 1 : 0);
    await expect(page.locator('.distractor-row-mine')).toHaveCount(saved ? 0 : 1);
    await expect(page.getByText('LEAD')).toBeVisible();
  });
}

for (const javaScriptEnabled of [true, false]) {
  test.describe(`theory with JS ${javaScriptEnabled}`, () => {
    test.use({ javaScriptEnabled });
    test('keeps the original answer and the expanded explanation', async ({ page, context }) => {
      const writes = [];
      const next = [];
      context.on('request', request => {
        const url = new URL(request.url());
        if (url.pathname === '/practice' && url.search) next.push(url.search);
        if (request.method() !== 'GET') writes.push(url.pathname);
      });
      await context.route('**/*', route => {
        const url = new URL(route.request().url());
        if (url.pathname === '/js/quiz/theory.js') return route.fulfill({ path: path.join(assets, url.pathname) });
        if (url.pathname === '/practice') return route.fulfill({ contentType: 'text/html', body:
          '<form method="post" action="/answer"><button name="optionId" value="13">B</button></form>' });
        if (url.pathname === '/answer') return route.fulfill({ contentType: 'text/html', body:
          `<meta charset="utf-8"><input name="optionId" type="radio" value="13" checked disabled>
          <p id="result-announce">Неверно</p><details class="additional-panel"><summary>Подробнее</summary>
          <a href="/theory?from=feedback&amp;topic=demo&amp;section=Q7" target="_blank" rel="noopener noreferrer">Правило</a></details>` });
        if (url.pathname !== '/theory') return route.abort();
        return route.fulfill({ contentType: 'text/html', body:
          `<meta charset="utf-8"><button id="return-to-feedback" hidden>Вернуться к разбору</button>
          <p id="feedback-fallback">Закройте эту вкладку.</p><h1>${url.searchParams.get('section')}</h1><script type="module" src="/js/quiz/theory.js"></script>` });
      });
      if (javaScriptEnabled) {
        await practice(page, 320, 2, undefined, true, { index: 1, total: 3, correct: 0, wrong: 1, finished: false });
        await page.keyboard.press('2');
        await page.keyboard.press('Enter');
        await expect(page.locator('#feedback-panel-why .explanation-panel > a')).toHaveAttribute('href', '/theory?from=feedback&questionId=11');
      } else {
        await page.goto('https://trainer.test/practice');
        await page.getByRole('button', { name: 'B' }).press('Enter');
      }
      await page.locator('.additional-panel summary').press('Enter');
      const link = page.getByRole('link', { name: 'Правило' });
      const popup = context.waitForEvent('page');
      await link.press('Enter');
      const reader = await popup;
      await expect(reader).toHaveURL('https://trainer.test/theory?from=feedback&topic=demo&section=Q7');
      await expect(reader.locator('h1')).toHaveText('Q7');
      const closed = reader.waitForEvent('close');
      if (javaScriptEnabled) {
        await reader.locator('#return-to-feedback').focus();
        await reader.keyboard.down('Enter');
      } else {
        await reader.close();
      }
      await closed;
      await page.bringToFront();
      await expect(link).toBeFocused();
      await expect(link).toBeInViewport();
      await expect(page.locator('.additional-panel')).toHaveAttribute('open', '');
      await expect(page.locator('input[name=optionId]:checked')).toHaveValue('13');
      await expect(page.locator('#result-announce')).toHaveText('Неверно');
      if (javaScriptEnabled) await expect(page.locator('#reason-C')).toContainText('Правильный ответ C');
      expect(next).toEqual([]);
      if (javaScriptEnabled) {
        await expect(page.locator('.next-review-when')).toHaveText('через 3 дня');
        await page.locator('#next-question').press('Enter');
        await expect(page.locator('h1')).toHaveText('Q2');
        await expect(page).toHaveURL('https://trainer.test/practice?excludeQuestionId=11');
        expect(next).toEqual(['?excludeQuestionId=11']);
      }
      expect(writes).toEqual(javaScriptEnabled ? ['/api/answer'] : ['/answer']);
    });
  });
}
