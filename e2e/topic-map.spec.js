const { test, expect } = require('@playwright/test');
const fs = require('node:fs');
const path = require('node:path');

const resources = path.resolve(__dirname, '../modules/quiz-app/src/main/resources');
const template = fs.readFileSync(path.join(resources, 'templates/focus-training.html'), 'utf8');
const panel = template.match(/<div class="prediction-mode"[\s\S]*?<\/div>/)[0];
const brief = template.match(/<section class="topic-brief"[\s\S]*?<\/section>/)[0];

function fixture(id, topic, fsrs) {
  const map = fsrs ? brief.replace(/<span th:unless="[^"]+">Освоено .*?<\/span><\/span>/, '') : brief;
  const metric = fsrs ? 'coverage' : 'mastery';
  return `<!doctype html><html lang="ru" data-design="folio"><meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    ${['tokens', 'base', 'components-controls', 'pages-focus'].map(name =>
      `<link rel="stylesheet" href="/css/${name}.css">`).join('')}
    <body class="focus-page"><form id="interview-form">
      <input type="hidden" name="questionId" value="${id}">
      <input type="hidden" name="topic" value="filter">
      ${panel}
      <div id="interview-options"><label data-option-id="1">
        <input type="radio" name="optionId" value="1">Ответ
      </label></div>
      <button id="interview-submit">Проверить</button>
      <a id="next-question" class="hidden">Следующий вопрос</a>
    </form>
    <div id="result-feedback" class="hidden"></div>
    ${map.replace('<section ', `<section data-map-topic="${topic}" data-map-metric="${metric}" `)}
    <script type="module">
      import { initPredictionMode } from '/js/quiz/prediction-mode.js';
      import { initInterviewForm } from '/js/quiz/interview.js';
      initPredictionMode();
      initInterviewForm();
    </script></body></html>`;
}

async function answer(page) {
  await page.locator('#interview-options label').click();
  await page.locator('#interview-submit').click();
  await expect(page.locator('#next-question')).toBeVisible();
}

for (const [width, fsrs] of [[320, false], [1440, false], [320, true], [1440, true]]) {
  const mode = fsrs ? 'FSRS' : 'SM-2';
  test(`Карта следует за вопросом и не блокирует ответ при сбое, ${width} ${mode}`, async ({ page }) => {
    await page.setViewportSize({ width, height: 840 });
    const size = width === 320 ? 10 : 120;
    const topics = [];
    const answers = [];
    let statsRequests = 0;
    await page.context().addCookies([{ url: 'https://fixture.test', name: 'XSRF-TOKEN', value: 'fixture' }]);
    await page.route('**/*', route => {
      const url = new URL(route.request().url());
      if (url.origin !== 'https://fixture.test') return route.abort();
      if (/^\/(js|css)\//.test(url.pathname)) {
        return route.fulfill({ path: path.join(resources, 'static', url.pathname) });
      }
      if (url.pathname === '/practice') return route.fulfill({
        contentType: 'text/html',
        body: fixture(answers.length + 1, ['A / C++', 'B', 'C'][answers.length], fsrs),
      });
      if (url.pathname === '/api/answer') {
        answers.push(route.request().postDataJSON().questionId);
        return route.fulfill({ json: { correct: true, selectedOptionId: 1, correctOptionId: 1,
          verdictText: 'Верно.', answerLeadHtml: '<p>Объяснение</p>' } });
      }
      if (url.pathname === '/api/stats') {
        statsRequests++;
        return route.fulfill({ json: {} });
      }
      if (url.pathname !== '/api/topic-map') return route.abort();
      topics.push(url.searchParams.get('topic'));
      if (topics.length === 2) return route.fulfill({ status: 503, json: {} });
      if (topics.length === 3) return route.fulfill({ json: {
        cells: ['IN_PROGRESS', 'DUE', ...Array(size - 2).fill('FRESH')],
        total: size, learned: 0, inProgress: 1, due: 1, fresh: size - 2, truncated: false,
      } });
      if (fsrs) return route.fulfill({ json: {
        cells: ['IN_PROGRESS', 'DUE', ...Array(118).fill('FRESH')],
        total: 121, learned: 0, inProgress: 2, due: 1, fresh: 118, truncated: true,
      } });
      return route.fulfill({ json: { cells: Array(120).fill('LEARNED'), total: 121,
        learned: 120, inProgress: 1, due: 0, fresh: 0, truncated: true } });
    });
    await page.goto('https://fixture.test/practice');
    await page.locator('#prediction-mode').check();
    await page.locator('#prediction-reveal').click();
    await answer(page);
    const summary = page.locator('.topic-brief-summary-count');
    await expect(summary).toHaveText(fsrs ? 'Охват 3 из 121' : '120 из 121 освоено');
    expect(statsRequests).toBe(0);
    await page.locator('.topic-brief-summary').click();
    await expect(page.locator('.topic-map-cell--learned')).toHaveCount(fsrs ? 0 : 120);
    await expect(page.locator('.topic-map-limit')).toContainText('первые 120 вопросов');
    await expect(page.locator('.topic-map-legend')).toHaveText(fsrs
      ? 'В работе 2 К повторению 1 Не начато 118 Всего 121'
      : 'Освоено 120 В работе 1 К повторению 0 Не начато 0 Всего 121');
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);

    await page.locator('#next-question').click();
    await expect(page.locator('#interview-options')).toBeHidden();
    await page.locator('#prediction-reveal').click();
    await answer(page);
    await expect(summary).toHaveText('Карта не обновилась');
    await page.locator('.topic-brief-summary').click();
    await expect(page.locator('.topic-map')).toBeHidden();
    await expect(page.locator('#result-feedback')).toContainText('Объяснение');
    await expect(page.locator('#interview-submit')).toBeHidden();
    await page.locator('#next-question').click();
    await page.locator('#prediction-reveal').click();
    await answer(page);
    await expect(summary).toHaveText(fsrs ? `Охват 2 из ${size}` : `0 из ${size} освоено`);
    await page.locator('.topic-brief-summary').click();
    await expect(page.locator('.topic-map-limit')).toBeHidden();
    await expect(page.locator('.topic-map-cell')).toHaveCount(size);
    await expect(page.locator('.topic-map-cell--in_progress')).toHaveCount(1);
    await expect(page.locator('.topic-map-legend')).toHaveText(
      `${fsrs ? '' : 'Освоено 0 '}В работе 1 К повторению 1 Не начато ${size - 2} Всего ${size}`);
    expect(topics).toEqual(['A / C++', 'B', 'C']);
    expect(answers).toEqual([1, 2, 3]);
  });
}
