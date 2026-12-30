const { test, expect } = require('@playwright/test');
const fs = require('node:fs');
const path = require('node:path');

const resources = path.resolve(__dirname, '../modules/quiz-app/src/main/resources');
const graph = 'flowchart LR\n  accTitle: Путь запроса\n  A[Телефон] --> B[Балансировщик] --> C[Обработчик] --> D[Хранилище]';
const code = 'public class Example { String value = "' + 'data'.repeat(30) + '"; }';

async function openMaterial(page, type, theme, javascript = true) {
  const question = type === 'question';
  const focus = type !== 'theory';
  const styles = fs.readFileSync(path.join(resources, 'css-bundle-manifest.txt'), 'utf8')
    .split('\n').filter(line => line.startsWith('* ') || line.split(' ')[0].split(',').includes(focus ? 'focus' : 'result'))
    .map(line => '<link rel="stylesheet" href="' + line.split(' ')[1] + '">').join('');
  const material = question ? `
    <div class="question-materials">
      <div class="question-diagram content-box" data-content-type="MERMAID">
        <div class="content-toolbar"><div class="diagram-toolbar-actions">
          <button class="btn secondary-btn diagram-action" data-diagram-action="fit">Вписать</button>
          <button class="btn secondary-btn diagram-action" data-diagram-action="zoom-in">+</button>
          <button class="btn secondary-btn diagram-action" data-diagram-action="zoom-out">−</button>
          <button class="btn secondary-btn diagram-action" data-diagram-action="fullscreen">Экран</button>
        </div></div>
        <div class="diagram-viewport"><pre class="mermaid">${graph}</pre></div>
        <details class="diagram-source-details"><summary class="diagram-source-summary">Исходник</summary><pre class="diagram-source">${graph}</pre></details>
      </div>
      <div class="question-code-wrap content-box" data-content-type="CODE">
        <div class="content-toolbar"><button class="btn code-action" data-code-action="copy">Копировать</button>
          <button class="btn code-action" data-code-action="fullscreen" aria-label="Код на весь экран">Экран</button></div>
        <div class="code-viewport"><pre class="question-code"><code>${code}</code></pre></div>
      </div>
    </div>` : `<div class="answer markdown-content">
      <div class="mermaid">${graph}</div>
      <pre><code class="language-java">${code}</code></pre>
      <div class="table-scroll"><table class="data-table is-ruled"><thead><tr>
        <th>Ключ</th><th>Адрес</th></tr></thead>
        <tbody><tr><td>1</td><td>${'token'.repeat(60)}</td></tr></tbody></table></div>
    </div>`;
  await page.setViewportSize({ width: 320, height: 640 });
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname === '/') return route.fulfill({ contentType: 'text/html; charset=utf-8', body: `
      <!doctype html><html lang="ru" data-design="folio" ${javascript ? 'data-js' : ''} data-theme="${theme}">
      <meta charset="utf-8"><meta name="mermaid-src" content="/vendor/mermaid/mermaid.min.js">
      ${styles}
      <body class="${focus ? 'focus' : 'result'}-page">
      <main class="ed-page"><h1>Маршрут запроса</h1>
      ${type === 'answer' ? '<details><summary>Разбор</summary></details>' : material}
      <a href="#next">Далее</a></main>
      <script src="/vendor/hljs/highlight.min.js"></script>
      <script type="module" src="/js/app-entry.js"></script>
      <script type="module" src="/js/content/mermaid-renderer.js"></script>` });
    if (!/^\/(css|js|vendor|fonts)\//.test(url.pathname)) return route.abort();
    return route.fulfill({ path: path.join(resources, 'static', url.pathname) });
  });
  await page.goto('https://fixture.test/');
  if (!javascript) return;
  if (type === 'answer') {
    await page.evaluate(async html => {
      const { renderDynamicContent } = await import('/js/content/dynamic-content.js');
      const details = document.querySelector('details');
      details.insertAdjacentHTML('beforeend', html);
      renderDynamicContent(details);
    }, material);
    await page.getByText('Разбор').press('Enter');
  }
  await expect(page.locator('.mermaid svg').first()).toBeVisible();
}

test.use({ hasTouch: true });
test.describe.configure({ timeout: 13000 });
for (const [type, theme] of [['theory', 'light'], ['answer', 'dark'], ['question', 'dark']]) {
  test('Схема, масштаб и возврат к материалу с клавиатуры, ' + type, async ({ page }) => {
    await openMaterial(page, type, theme);
    const host = page.locator(type === 'question' ? '.diagram-viewport' : '.mermaid');
    const expand = page.locator('[data-diagram-action=fullscreen]');
    const plus = page.locator('[data-diagram-action=zoom-in]');
    await expect(page.locator('.mermaid > svg')).toHaveAccessibleName('Путь запроса', { timeout: 2000 });
    await expect(plus).toBeVisible({ timeout: 2000 });
    const scale = () => host.getAttribute('data-diagram-scale').then(Number);
    const initial = await scale();
    const label = page.locator('.mermaid .nodeLabel').first();
    expect(await label.evaluate(node => parseFloat(getComputedStyle(node).fontSize)) * initial).toBeGreaterThanOrEqual(11.9);
    await plus.tap();
    expect(await scale()).toBeGreaterThan(initial);
    await host.press('End');
    const offset = await host.evaluate(el => el.scrollLeft);
    expect(offset).toBeGreaterThan(0);
    await expand.press('Enter');
    await expect(page.getByRole('dialog')).toBeVisible({ timeout: 2000 });
    await plus.press('Space');
    await plus.press('Enter');
    expect(await host.locator('> svg, > .mermaid > svg').evaluate(svg =>
      svg.getBoundingClientRect().width / svg.viewBox.baseVal.width)).toBeGreaterThan(1.1);
    await page.keyboard.press('Escape');
    await expect(expand).toBeFocused();
    await expect(page.getByRole('dialog')).toHaveCount(0);
    await expect(page.locator('.mermaid > svg')).toHaveCount(1);
    expect(await host.evaluate(el => el.scrollLeft)).toBeGreaterThan(0);
    await page.locator('[data-diagram-action=fit]').press('Enter');
    await expect(host).not.toHaveAttribute('data-diagram-overflow', 'x');
    await page.locator('.diagram-source-details summary').press('Enter');
    await expect(page.locator('.diagram-source')).toHaveJSProperty('textContent', graph);
    await expect(page.locator('.diagram-source')).toHaveAccessibleName('Исходный текст схемы');
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
    await plus.tap();
    await expect(host).toHaveAttribute('tabindex', '0');
    await page.setViewportSize({ width: 1440, height: 900 });
    await expect(host).not.toHaveAttribute('tabindex', '0');
  });
}

test('Подсветка, копирование без перекрытия и широкая таблица', async ({ page }) => {
  await openMaterial(page, 'theory', 'light');
  await expect(page.locator('.hljs-keyword').first()).toBeVisible();
  const copy = await page.locator('.code-copy-btn').boundingBox();
  const listing = page.locator('.markdown-content pre:has(code.language-java)');
  const text = await listing.locator('code').boundingBox();
  expect(copy.y + copy.height <= text.y || copy.y >= text.y + text.height).toBe(true);
  const table = page.locator('.table-scroll');
  await expect(table).toHaveAccessibleName(/Ключ.*Адрес/);
  for (const box of [listing, table]) {
    await box.press('End');
    expect(await box.evaluate(el => el.scrollLeft > 0 && el.scrollLeft + el.clientWidth >= el.scrollWidth - 1)).toBe(true);
    await box.press('Home');
    await expect(box).toHaveJSProperty('scrollLeft', 0);
  }
});

test('На телефоне схема возвращается на то же место при крупном тексте', async ({ page }) => {
  await page.setViewportSize({ width: 320, height: 568 });
  await openMaterial(page, 'question', 'light');
  const expand = page.locator('[data-diagram-action=fullscreen]');
  await page.evaluate(() => {
    document.documentElement.style.fontSize = '200%';
    document.querySelector('main').style.paddingBlock = '200vh';
  });
  await expand.evaluate(el => el.scrollIntoView({ block: 'center', behavior: 'instant' }));
  const before = await expand.boundingBox();
  await expand.tap();
  await page.getByRole('button', { name: 'Закрыть просмотр' }).tap();
  await expect(page.getByRole('dialog')).toHaveCount(0);
  await expect(expand).toBeFocused();
  await expect(expand).toBeInViewport({ ratio: 1 });
  expect(Math.abs((await expand.boundingBox()).y - before.y)).toBeLessThanOrEqual(1);
});

test('Длинный листинг сохраняет позицию при возврате из просмотра', async ({ page }) => {
  await openMaterial(page, 'question', 'light');
  const viewport = page.locator('.code-viewport');
  const button = page.locator('[data-code-action=fullscreen]');
  await viewport.press('End');
  const offset = await viewport.evaluate(el => el.scrollLeft);
  expect(offset).toBeGreaterThan(0);
  await button.tap();
  await expect(page.getByRole('dialog')).toHaveAccessibleName('Код на весь экран');
  await viewport.press('Home');
  await page.getByRole('button', { name: 'Закрыть просмотр' }).tap();
  await expect(button).toBeFocused();
  await expect(viewport).toHaveJSProperty('scrollLeft', offset);
});

test('Вертикальная схема без заголовка, повторная отрисовка в другой теме', async ({ page }) => {
  await openMaterial(page, 'theory', 'light');
  const panel = page.locator('#architecture');
  await page.evaluate(async () => {
    const { renderDynamicContent } = await import('/js/content/dynamic-content.js');
    const box = document.createElement('div');
    box.id = 'architecture';
    box.className = 'markdown-content';
    box.innerHTML = '<div class="mermaid"></div>';
    box.firstChild.textContent = 'flowchart TB\n A[Клиент] --> B[Шлюз] --> C[Сервис] --> D[Кэш] --> E[Сервер] --> F[Журнал]';
    document.querySelector('main').prepend(box);
    renderDynamicContent(box);
  });
  const host = panel.locator('.mermaid');
  const svg = host.locator('> svg');
  await expect(svg).toHaveAccessibleName(/Клиент.*Шлюз/);
  await panel.locator('[data-diagram-action=fit]').tap();
  expect(await host.evaluate(el => el.scrollHeight - el.clientHeight)).toBeLessThanOrEqual(1);
  const previous = await svg.getAttribute('id');
  await page.evaluate(() => { document.documentElement.dataset.theme = 'dark'; });
  await expect(svg).not.toHaveAttribute('id', previous);
  await expect(panel.locator('.diagram-source-details')).toHaveCount(1);
  await expect(panel.locator('[data-diagram-action=zoom-in]')).toHaveCount(1);
});

test('Текстовая схема прокручивается по обеим осям с одной остановки', async ({ page }) => {
  await openMaterial(page, 'question', 'dark');
  await page.evaluate(async () => {
    const { enhanceScrollableTables } = await import('/js/content/table-scroll.js');
    const box = document.createElement('div');
    box.className = 'diagram-viewport';
    box.innerHTML = '<pre class="ascii-diagram" aria-label="Схема сервиса"></pre>';
    box.firstChild.textContent = ('|' + ' '.repeat(90) + '|\n').repeat(45);
    document.querySelector('main').prepend(box);
    enhanceScrollableTables(box);
  });
  const region = page.getByRole('region', { name: 'Схема сервиса' });
  await region.press('End');
  await region.press('PageDown');
  expect(await region.evaluate(el => el.scrollLeft > 0 && el.scrollTop > 0)).toBe(true);
  await expect(region.locator('[tabindex]')).toHaveCount(0);
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
});

test.describe('Теория без JavaScript', () => {
  test.use({ javaScriptEnabled: false });
  test('Вместо пустого места доступен текст схемы', async ({ page }) => {
    await openMaterial(page, 'theory', 'light', false);
    await expect(page.locator('.mermaid')).toBeVisible();
    await expect(page.locator('.mermaid')).toHaveJSProperty('textContent', graph);
    await expect(page.locator('[data-diagram-action]')).toHaveCount(0);
  });
});
