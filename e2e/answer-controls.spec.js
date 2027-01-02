const { test, expect } = require('@playwright/test');
const fs = require('node:fs');
const path = require('node:path');

const resources = path.resolve(__dirname, '../modules/quiz-app/src/main/resources');
const focus = fs.readFileSync(path.join(resources, 'templates/focus-training.html'), 'utf8');
const actions = fs.readFileSync(path.join(resources, 'templates/fragments/training-actions.html'), 'utf8');
const panel = focus.match(/<div class="prediction-mode"[\s\S]*?id="prediction-reveal"[\s\S]*?<\/button>\s*<\/div>/)[0];
const clear = actions.match(/<button type="button"[^>]+id="clear-selection"[\s\S]*?<\/button>/)[0];
const note = focus.match(/<section class="question-note"[\s\S]*?<\/section>/)[0]
  .replace(/<(span|p) [^>]*th:if="[^"]+"[^>]*>[^<]*<\/\1>/g, '')
  .replace('class="bookmark-note-form', 'data-question-id="11" class="bookmark-note-form');

test.use({ viewport: { width: 320, height: 640 }, reducedMotion: 'reduce' });

test.beforeEach(async ({ page }) => {
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.origin !== 'https://trainer.test') return route.abort();
    if (url.pathname.startsWith('/js/')) return route.fulfill({ path: path.join(resources, 'static', url.pathname) });
    if (url.pathname !== '/practice') return route.abort();
    return route.fulfill({ contentType: 'text/html', headers: { 'Set-Cookie': 'XSRF-TOKEN=fixture' }, body:
      `<!doctype html><html lang="ru"><meta charset="utf-8"><body class="focus-page">
       <h1 id="focus-question">Сколько будет два плюс три?</h1>
       <form id="interview-form"><input type="hidden" name="questionId" value="11">
         ${panel}
         <div id="interview-options" role="radiogroup">
           <label data-option-id="1"><input type="radio" name="optionId" value="1"><span>4</span></label>
           <label data-option-id="2"><input type="radio" name="optionId" value="2"><span>5</span></label>
         </div>
         <div data-ui-fragment="training-actions"><button id="interview-submit">Проверить</button>
           ${clear}<a id="next-question" class="hidden" href="/practice">Далее</a>
         </div>
       </form>
       <div id="result-feedback" class="hidden"></div>
       ${note}
       <script type="module" src="/js/app-entry.js"></script></body></html>` });
  });
  await page.goto('https://trainer.test/practice');
  await expect(page.locator('#prediction-mode')).toBeVisible();
});

test('Снятие выбора сохраняет прогноз, возврат к условию не отправляет ответ повторно', async ({ page }) => {
  const requests = [];
  await page.route('**/api/answer', route => {
    requests.push(route.request().postDataJSON());
    return route.fulfill({ json: { correct: false, selectedOptionId: 1, correctOptionId: 2,
      verdictText: 'Правильный ответ B', answerLeadHtml: '<p>Сложение</p>' } });
  });
  const draft = 'Здесь <b>5</b>';
  await page.locator('#prediction-mode').press('Space');
  await page.locator('#prediction-text').fill(draft);
  await page.locator('#prediction-reveal').press('Enter');
  await page.keyboard.press('1');
  await page.locator('#clear-selection').click();
  await expect(page.locator('#interview-options input').first()).toBeFocused();
  await expect(page.locator('#interview-options :checked')).toHaveCount(0);
  await expect(page.locator('#interview-submit')).toBeDisabled();
  await expect(page.locator('#clear-selection')).toBeHidden();
  await page.locator('.prediction-preview summary').press('Enter');
  await expect(page.locator('.prediction-preview p')).toHaveText(draft);
  expect(requests).toEqual([]);
  await page.locator('#interview-options input').first().press('1');
  await page.keyboard.press('Enter');
  await expect(page.locator('#feedback-controls + .prediction-comparison')).toHaveCount(1);
  await expect(page.locator('.prediction-comparison p')).toHaveText([draft, '5']);
  await page.locator('a[href="#focus-question"]').press('Enter');
  await expect(page.locator('#focus-question')).toBeFocused();
  await page.locator('a[href="#result-feedback"]').press('Enter');
  await expect(page.locator('#result-feedback')).toBeFocused();
  expect(requests).toHaveLength(1);
  expect(JSON.stringify(requests)).not.toContain(draft);
});

test('Пустая заметка открывается за один шаг, метка черновика сохраняется до ответа сервера', async ({ page }) => {
  const outer = page.locator('.question-note-outer-summary');
  await outer.press('Enter');
  const field = page.locator('.question-note-form textarea');
  await expect(field).toBeVisible();
  await expect(field).toBeFocused();
  await field.fill('Мысль');
  await outer.press('Enter');
  const mark = outer.locator('.question-note-draft');
  await expect(mark).toBeVisible();
  await outer.press('Enter');
  await expect(field).toHaveValue('Мысль');
  await page.route('**/api/bookmark/note', route => route.fulfill({ json: { note: 'Мысль' } }));
  await page.locator('.question-note-form button').press('Enter');
  await expect(mark).toBeHidden();
  await expect(page.locator('.question-note-text')).toHaveText('Мысль');
  await field.fill('Правка');
  await expect(mark).toBeVisible();
  await field.fill('Мысль');
  await expect(mark).toBeHidden();
});

test('разбор возвращает к черновику и предупреждает об уходе только до сохранения', async ({ page }) => {
  await page.route('**/api/answer', route => route.fulfill({ json: {
    correct: true, selectedOptionId: 2, correctOptionId: 2, verdictText: 'Верно'
  } }));
  await page.route('**/api/bookmark/note', route => route.fulfill({ json: { note: 'Мысль' } }));
  const summary = page.locator('.question-note-outer-summary');
  const field = page.locator('.question-note-form textarea');
  await summary.press('Enter');
  await field.fill('Мысль');
  await summary.press('Enter');
  await page.locator('#interview-options input').last().check();
  await page.locator('#interview-submit').click();
  const reminder = page.locator('#note-reminder');
  await expect(reminder).toBeVisible();
  const canLeave = () => page.evaluate(() => window.dispatchEvent(new Event('beforeunload', { cancelable: true })));
  expect(await canLeave()).toBe(false);
  await reminder.press('Enter');
  await expect(field).toBeFocused();
  await expect(field).toHaveValue('Мысль');
  await page.locator('.question-note-form button').press('Enter');
  await expect(reminder).toBeHidden();
  expect(await canLeave()).toBe(true);
});
