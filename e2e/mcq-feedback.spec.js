const { test, expect } = require('@playwright/test');
const fs = require('node:fs');
const path = require('node:path');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const ids = [41, 13, 82, 9];
const letters = 'ABCD';

function pageStyles(name) {
  return fs.readFileSync(path.resolve(assets, '../css-bundle-manifest.txt'), 'utf8')
    .split('\n').filter(line => line.startsWith('* ') || line.split(' ')[0].split(',').includes(name))
    .map(line => `<link rel="stylesheet" href="${line.split(' ')[1]}">`).join('');
}

async function practice(page, width, key, { saved, explain = true, session, height = 720, retry = false } = {}) {
  await page.setViewportSize({ width, height });
  const options = ids.map((id, i) => `<label data-option-id="${id}">
    <input type="radio" name="optionId" value="${id}" required><span>Вариант ${letters[i]}</span></label>`);
  const html = `<!doctype html><html data-design="instrument" data-js lang="ru"><meta charset="utf-8">
    ${pageStyles('focus')}
    <body class="focus-page"><header class="mobile-header">Тренировка</header>
    <main id="main-content" class="ed-page focus-main" tabindex="-1">
    ${session ? `<aside class="focus-session-rail">
      <span class="session-progress">1</span><span class="session-total">/3</span>
      <progress class="session-progress-track" value="1" max="3" aria-valuenow="1" aria-valuemax="3"></progress>
      </aside>` : ''}
    <div class="focus-task"><div class="focus-question-pane">
    <h1 class="focus-question">${'Длинное условие вопроса '.repeat(28)}<span>Оговорка</span></h1>
    <div class="question-materials is-ready"><pre>Код</pre></div></div></div>
    <form id="interview-form"><input type="hidden" name="questionId" value="11">
    <p id="options-flow-hint">Выбери ответ</p>
    <div id="interview-options" role="radiogroup" class="options workspace-surface" aria-describedby="options-flow-hint">
    ${options.join('')}</div><button id="interview-submit">Ответить</button></form>
    <a id="next-question" class="btn next-btn hidden">Следующий вопрос</a>
    ${retry ? '<template id="practice-retry"><form><button class="btn secondary-btn">Новая попытка</button></form></template>' : ''}
    <div data-ui-fragment="post-answer-controls"><p id="result-announce" class="visually-hidden" role="status"></p>
    <div id="result-feedback" class="result-feedback workspace-surface hidden"></div></div></main>
    <nav class="mobile-nav">Меню</nav>
    <script type="module">import { initInterviewForm } from '/js/quiz/interview.js';
      import { initShell } from '/js/ui/shell.js'; initShell(); initInterviewForm();</script>`;
  let recorded;
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname === '/practice' && url.searchParams.has('excludeQuestionId')) {
      return route.fulfill({ contentType: 'text/html', body: '<h1>Q2</h1>' });
    }
    if (url.pathname === '/practice') return route.fulfill({ headers: { 'Set-Cookie': 'XSRF-TOKEN=fixture' }, contentType: 'text/html', body: html });
    if (/^\/(js|css|fonts)\/.+\.(js|css|woff2)$/.test(url.pathname)) return route.fulfill({ path: path.join(assets, url.pathname) });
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
      verdictText: key === selected ? 'Верно' : retry ? 'Ты выбрал B. Правильный ответ A' : 'Неверно',
      xpAwarded: 2, relatedQuestions: [{ id: 7, text: 'Ещё вопрос', topic: 'demo' }],
      answerLeadHtml: '<p>LEAD</p>', answerRestHtml: '<p>REST</p><a href="/theory?topic=demo&amp;section=Q7">Правило</a>',
      optionExplanations: ids.map((id, i) => ({ id, explanationHtml: !explain && key === i ? '' :
        Array.from({ length: key === i ? 5 : 4 }, (_, n) => `<p>${letters[i]}_${n}</p>`).join('') })),
    } });
  });
  await page.goto('https://trainer.test/practice');
}

test('a saved answer counts once and the comparison uses only original options', async ({ page }) => {
  await practice(page, 1440, 3, { session: { index: 1, total: 4 } });
  await page.keyboard.press('2');
  await expect(page.locator('#interview-submit')).toContainText('B');
  await page.keyboard.press('Enter');
  const comparison = page.locator('#result-feedback .answer-comparison');
  await expect(comparison).toBeVisible();
  await expect(comparison.locator('.option-wrong')).toContainText('Вариант B');
  await expect(comparison.locator('.option-correct')).toContainText('Вариант D');
  await expect(page.getByText('Вариант B', { exact: true })).toHaveCount(1);
  const rows = await comparison.locator('label').evaluateAll(labels =>
    labels.map(el => el.getBoundingClientRect().top));
  expect(rows[1]).toBe(rows[3]);
  expect(rows[0]).toBeGreaterThan(rows[1]);
  await expect(page.locator('.session-progress')).toHaveText('1');
  await expect(page.locator('.session-total')).toHaveText('/4');
  const track = page.locator('.session-progress-track');
  await expect(track).toHaveAttribute('aria-valuenow', '1');
  await expect(track).toHaveJSProperty('position', 0.25);
  await page.getByRole('link', { name: 'К продолжению' }).press('Enter');
  await expect(page.locator('#next-question')).toBeFocused();
  await expect(page.locator('#next-question')).toBeInViewport();
});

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
      await expect(page.locator('.answer-comparison')).toHaveCount(choice);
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
      await expect(page.getByRole('link', { name: 'Читать теорию в новой вкладке' })).toBeVisible();
      await checkTail(page);
    });
  }
}

for (const [width, height, choice] of [[320, 568, '2'], [375, 812, '1']]) {
  test(`mobile feedback shows the reason before scrolling at ${width}px`, async ({ page }) => {
    await practice(page, width, 0, { height, retry: true });
    await page.evaluate(() => document.fonts.ready);
    await page.keyboard.press(choice);
    await page.keyboard.press('Enter');
    await expect(page.locator('#result-feedback')).toBeFocused();
    await page.evaluate(() => document.fonts.ready);
    const header = await page.locator('.mobile-header').boundingBox();
    const verdict = await page.locator('.result-verdict').boundingBox();
    expect(verdict.y).toBeGreaterThanOrEqual(header.y + header.height);
    const reason = page.locator('.feedback-insight p');
    await expect(reason).toHaveText(choice === '2' ? 'B_0' : 'A_0');
    await expect(page.locator('.correct-reason p')).toHaveText(['A_0','A_1','A_2','A_3','A_4']);
    expect(await reason.evaluate(el => el.closest('.feedback-insight').nextElementSibling.matches('.feedback-meta'))).toBe(true);
    await expect(reason).toBeInViewport({ ratio: 0.95 });
    const nav = await page.locator('.mobile-nav').boundingBox();
    await expect.poll(() => reason.evaluate(el => el.getBoundingClientRect().bottom)).toBeLessThanOrEqual(nav.y);
    const tabs = page.locator('#feedback-tablist [role="tab"]');
    await expect(tabs).toHaveCount(3);
    expect(await tabs.evaluateAll(items => new Set(items.map(item => item.offsetTop)).size)).toBe(1);
    await page.locator('#feedback-tab-why').press('End');
    await expect(page.locator('#feedback-tab-related')).toBeFocused();
    await page.locator('#feedback-tab-related').press('Home');
    await expect(reason).toBeVisible();
    await page.evaluate(() => { document.documentElement.style.fontSize = '200%'; });
    expect(await page.locator('#result-feedback').evaluate(el => [el, ...el.querySelectorAll('*')]
      .filter(node => node.clientWidth && node.scrollWidth > node.clientWidth + 1)
      .map(node => node.className))).toEqual([]);
  });
}

test.describe('mobile result without JavaScript', () => {
  test.use({ javaScriptEnabled: false, viewport: { width: 320, height: 568 } });

  test('next and retry fit side by side, then wrap at double text size', async ({ page }) => {
    await page.route('**/*', route => {
      const { pathname } = new URL(route.request().url());
      if (pathname !== '/answer') return route.fulfill({ path: path.join(assets, pathname) });
      return route.fulfill({ contentType: 'text/html', body: `<!doctype html>
        <html data-design="folio" lang="ru"><meta charset="utf-8">${pageStyles('result')}
        <body class="result-page"><main class="ed-page"><div class="result-actions">
        <a class="btn next-btn" href="/practice">Следующий вопрос</a>
        <form><button class="btn secondary-btn">Новая попытка</button></form>
        </div></main>` });
    });
    await page.goto('https://trainer.test/answer');
    await page.evaluate(() => document.fonts.ready);
    const next = page.getByRole('link', { name: 'Следующий вопрос' });
    const retry = page.getByRole('button', { name: 'Новая попытка' });
    expect((await next.boundingBox()).y).toBe((await retry.boundingBox()).y);
    await page.evaluate(() => { document.documentElement.style.fontSize = '200%'; });
    const top = await next.boundingBox();
    expect((await retry.boundingBox()).y).toBeGreaterThanOrEqual(top.y + top.height);
    expect(await page.locator('.result-actions').evaluate(el => el.scrollWidth - el.clientWidth)).toBeLessThanOrEqual(1);
  });
});

test('mobile back to top stays after the text and restores keyboard focus', async ({ page }) => {
  await practice(page, 320, 0, { height: 568 });
  await page.evaluate(() => document.fonts.ready);
  const height = await page.evaluate(() => document.documentElement.scrollHeight);
  await page.keyboard.press('End');
  const button = page.getByRole('button', { name: 'Наверх' });
  await expect(button).toBeInViewport({ ratio: 1 });
  await expect(button).toHaveText('↑');
  const box = await button.boundingBox();
  const submit = await page.locator('#interview-submit').boundingBox();
  const nav = await page.locator('.mobile-nav').boundingBox();
  expect(box.y).toBeGreaterThanOrEqual(submit.y + submit.height);
  expect(box.y + box.height).toBeLessThanOrEqual(nav.y);
  expect(await page.evaluate(() => document.documentElement.scrollHeight)).toBe(height);
  await button.press('Enter');
  await expect(page.locator('#main-content')).toBeFocused();
  await expect.poll(() => page.evaluate(() => window.scrollY)).toBe(0);
});

for (const saved of [0, 2]) {
  test(`restores ${letters[saved]} after B`, async ({ page }) => {
    await practice(page, 320, 2, { saved, explain: saved === 2 });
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
        if (['/js/quiz/theory.js', '/js/content/table-scroll.js'].includes(url.pathname)) {
          return route.fulfill({ path: path.join(assets, url.pathname) });
        }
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
        await practice(page, 320, 2, { session: { index: 1, total: 3, correct: 0, wrong: 1, finished: false } });
        await page.keyboard.press('2');
        await page.keyboard.press('Enter');
        await expect(page.getByRole('link', { name: 'Читать теорию в новой вкладке' })).toHaveAttribute('href', '/theory?from=feedback&questionId=11');
      } else {
        await page.goto('https://trainer.test/practice');
        await page.getByRole('button', { name: 'B' }).press('Enter');
      }
      await page.locator('.additional-panel summary').press('Enter');
      const link = page.getByRole('link', { name: 'Правило' });
      // Проверяем возврат к ссылке из видимой части разбора.
      await link.focus();
      await expect(link).toBeInViewport();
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
