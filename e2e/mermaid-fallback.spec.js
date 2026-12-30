const { test, expect } = require('@playwright/test');
const path = require('node:path');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const invalid = 'flowchart LR\n  A["A & B<br/> <<interface>> [[x]] <img src=x onerror=alert(1)>"] --> B['
  + 'длинная_подпись'.repeat(15);
const valid = 'flowchart LR\n  A[Второй вопрос] --> B[Проверка] --> C[Расчёт] --> D[Сравнение] --> E[Результат] --> F[Ответ]';

async function openFixture(page, failLoad) {
  await page.setViewportSize({ width: 320, height: 640 });
  let offline = failLoad;
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname === '/') return route.fulfill({ contentType: 'text/html', body: `
      <!doctype html><html data-design="true" lang="ru"><meta charset="utf-8">
      <meta name="mermaid-src" content="/vendor/mermaid/mermaid.min.js">
      <link rel="stylesheet" href="/css/tokens.css">
      <link rel="stylesheet" href="/css/reset.css">
      <link rel="stylesheet" href="/css/reset-layout.css">
      <link rel="stylesheet" href="/css/shell.css">
      <link rel="stylesheet" href="/css/components-prose.css">
      <link rel="stylesheet" href="/css/pages-focus.css">
      <body class="focus-page"><main></main>
      <script type="module">
        import { renderDynamicContent } from '/js/content/dynamic-content.js';
        import { initScrollableTables } from '/js/content/table-scroll.js';
        initScrollableTables();
        window.showQuestion = (source, withTask) => {
          const main = document.querySelector('main');
          main.innerHTML = (withTask ? '<div class="question-materials is-diagram-pending">'
            + '<div class="question-diagram"><div class="diagram-viewport"><div class="mermaid"></div></div>'
            + '<details class="diagram-source-details"><summary>Исходник</summary>'
            + '<pre class="diagram-source"><code></code></pre></details></div></div>' : '')
            + '<details id="answer"><summary>Подробнее</summary>'
            + '<div class="markdown-content"><div class="mermaid"></div></div></details>';
          main.querySelectorAll('.mermaid, code').forEach(el => el.textContent = source);
          renderDynamicContent(main);
        };
      </script>` });
    if (url.pathname.startsWith('/vendor/') && offline) return route.abort();
    if (!/^\/(css|js|vendor)\//.test(url.pathname)) return route.abort();
    return route.fulfill({ path: path.join(assets, url.pathname) });
  });
  await page.goto('http://fixture.test/');
  await page.evaluate(source => window.showQuestion(source, true), invalid);
  return () => { offline = false; };
}

async function checkSource(page, scope) {
  const source = page.locator(scope + ' pre.diagram-source');
  await expect(source).toBeVisible({ timeout: 3000 });
  await expect(source).toHaveJSProperty('textContent', invalid);
  await expect(source.locator('img, br, script')).toHaveCount(0);
  await expect(source).toHaveAttribute('tabindex', '0');
  await expect(source).toHaveAccessibleName('Исходный текст схемы');
  await checkLocalScroll(page, source);
}

async function checkLocalScroll(page, source) {
  await source.focus();
  await page.keyboard.press('Home');
  await expect(source).toHaveJSProperty('scrollLeft', 0);
  await page.keyboard.press('End');
  await expect.poll(() => source.evaluate(el => el.scrollLeft > 0
    && el.scrollLeft + el.clientWidth >= el.scrollWidth - 1)).toBe(true);
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
}

for (const failure of ['загрузки', 'синтаксиса']) {
  test('Исходник схемы в вопросе и повторно открытом разборе, ошибка ' + failure, async ({ page }) => {
    const restoreNetwork = await openFixture(page, failure === 'загрузки');
    const toggle = page.locator('#answer > summary');
    await expect(page.locator('.question-diagram')).toHaveAttribute('data-render-failed', 'true');
    await toggle.click();
    await checkSource(page, '#answer');
    await checkSource(page, '.question-diagram');
    await toggle.click();
    await toggle.click();
    await checkSource(page, '#answer');
    await expect(page.locator('[data-pending], .error-icon, [id^="dmmd-"]')).toHaveCount(0);

    restoreNetwork();
    await page.evaluate(source => window.showQuestion(source, false), valid);
    await toggle.click();
    await expect(page.locator('#answer .mermaid svg')).toBeVisible();
    await expect(page.locator('#answer pre:visible')).toHaveCount(0);
    await checkLocalScroll(page, page.locator('#answer .mermaid'));
    await toggle.click();
    await toggle.click();
    await expect(page.locator('#answer svg')).toHaveCount(1);
    await expect(page.locator('main')).not.toContainText('длинная_подпись');
  });
}
