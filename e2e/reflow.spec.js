const { test, expect } = require('@playwright/test');

/**
 * Reflow на узком CSS viewport. Это проверка перекладки, а не реального
 * browser zoom. Порог +1px допускает субпиксельное округление движков.
 */
const SURFACES = ['/', '/practice', '/train', '/stats', '/topics', '/bookmarks', '/settings', '/nope-404'];

for (const width of [320, 1280]) {
  test(`long inline code stays inside every answer at ${width}px`, async ({ page }) => {
    await page.setViewportSize({ width, height: 812 });
    await page.goto('/practice');
    await expect(page.locator('#interview-options label').first()).toBeVisible();
    // Synthetic content checks clipping independently of document.scrollWidth.
    // Every option receives the same tokens; no answer or user data is submitted.
    const bounds = await page.evaluate(() => [...document.querySelectorAll('#interview-options label')].map(label => {
      const text = label.querySelector('span:not([class])');
      const short = document.createElement('code');
      short.textContent = 'O(log n)';
      const long = document.createElement('code');
      long.textContent = 'VeryLongNamespace'.repeat(18) + '.invoke()';
      text.append(' ', short, ' ', long);
      const outer = text.getBoundingClientRect();
      const shortRect = short.getBoundingClientRect();
      const longRect = long.getBoundingClientRect();
      return { left: outer.left, right: outer.right, shortHeight: shortRect.height,
        lineHeight: parseFloat(getComputedStyle(short).lineHeight),
        longLeft: longRect.left, longRight: longRect.right, text: long.textContent };
    }));
    expect(bounds).toHaveLength(4);
    for (const box of bounds) {
      expect(box.longLeft).toBeGreaterThanOrEqual(box.left - 1);
      expect(box.longRight).toBeLessThanOrEqual(box.right + 1);
      expect(box.shortHeight, 'short complexity token should occupy one line').toBeLessThanOrEqual(box.lineHeight + 1);
      expect(box.text).toBe('VeryLongNamespace'.repeat(18) + '.invoke()');
    }
  });
}

test.describe('reflow 320px', () => {
  for (const path of SURFACES) {
    test(`no horizontal scroll at 320px: ${path}`, async ({ page }) => {
      await page.setViewportSize({ width: 320, height: 256 });
      await page.goto(path, { waitUntil: 'load' });
      await page.waitForTimeout(300);
      const overflow = await page.evaluate(() => {
        const doc = document.documentElement;
        return doc.scrollWidth - doc.clientWidth;
      });
      expect(overflow, `горизонтальный вылет на ${path}`).toBeLessThanOrEqual(1);
    });
  }
});

test('home mobile canvas clears fixed navigation without false viewport scroll', async ({ page }) => {
  await page.setViewportSize({ width: 375, height: 812 });
  await page.goto('/', { waitUntil: 'load' });
  await expect(page.locator('.home-stage')).toBeVisible();

  const geometry = await page.evaluate(() => {
    const doc = document.documentElement;
    const main = document.querySelector('#main-content').getBoundingClientRect();
    const nav = document.querySelector('.mobile-nav').getBoundingClientRect();
    return {
      viewportWidth: window.innerWidth,
      clientWidth: doc.clientWidth,
      clientHeight: doc.clientHeight,
      scrollHeight: doc.scrollHeight,
      mainBottom: main.bottom,
      navTop: nav.top,
    };
  });

  expect(geometry.clientWidth, 'mobile shell не должен резервировать desktop scrollbar gutter')
    .toBe(geometry.viewportWidth);
  expect(geometry.mainBottom, 'контент Home не должен уходить под fixed mobile-nav')
    .toBeLessThanOrEqual(geometry.navTop + 1);
  expect(geometry.scrollHeight - geometry.clientHeight,
    'короткий Home не должен получать ложную прокрутку из min-height + nav clearance')
    .toBeLessThanOrEqual(1);
});

test('long mobile page grows the document and still clears fixed navigation', async ({ page }) => {
  await page.setViewportSize({ width: 375, height: 812 });
  await page.goto('/stats', { waitUntil: 'load' });
  await expect(page.locator('#main-content')).toBeVisible();

  const before = await page.evaluate(() => ({
    clientHeight: document.documentElement.clientHeight,
    scrollHeight: document.documentElement.scrollHeight,
  }));
  expect(before.scrollHeight, 'длинная страница должна прокручиваться документом, а не обрезаться')
    .toBeGreaterThan(before.clientHeight);

  await page.addStyleTag({ content: 'html { scroll-behavior: auto !important; }' });
  await page.evaluate(() => window.scrollTo(0, document.documentElement.scrollHeight));
  await expect.poll(() => page.evaluate(() =>
    window.scrollY >= document.documentElement.scrollHeight - window.innerHeight - 1))
    .toBe(true);
  const bottom = await page.evaluate(() => ({
    mainBottom: document.querySelector('#main-content').getBoundingClientRect().bottom,
    navTop: document.querySelector('.mobile-nav').getBoundingClientRect().top,
  }));
  expect(bottom.mainBottom, 'конец длинной страницы не должен оставаться под fixed mobile-nav')
    .toBeLessThanOrEqual(bottom.navTop + 1);
});

/**
 * Промежуточные ширины проверяют переходы между основными раскладками.
 * setViewportSize не проверяет механизм масштабирования браузера.
 */
const REFLOW_WIDTHS = [756, 1152, 1382, 1571];

test.describe('intermediate reflow widths', () => {
  for (const width of REFLOW_WIDTHS) {
    for (const path of SURFACES) {
      test(`no horizontal scroll at ${width}px: ${path}`, async ({ page }) => {
        await page.setViewportSize({ width, height: 700 });
        await page.goto(path, { waitUntil: 'load' });
        await page.waitForTimeout(300);
        const overflow = await page.evaluate(() => {
          const doc = document.documentElement;
          return doc.scrollWidth - doc.clientWidth;
        });
        expect(overflow, `горизонтальный вылет на ${path} при ${width}px`).toBeLessThanOrEqual(1);
      });
    }
  }
});

test('При двойном размере текста панель проверки не закрывает выбранный ответ', async ({ page }) => {
  await page.setViewportSize({ width: 1280, height: 800 });
  await page.emulateMedia({ reducedMotion: 'reduce' });
  await page.goto('/practice');
  const options = page.locator('#interview-options label');
  await expect(options).toHaveCount(4);
  await page.evaluate(async () => {
    document.documentElement.style.fontSize = '200%';
    document.querySelectorAll('#interview-options label > span:not([class])')
      .forEach(el => { el.textContent = 'Ответ'; });
    await document.fonts.ready;
    await new Promise(resolve => requestAnimationFrame(() => requestAnimationFrame(resolve)));
  });
  await page.keyboard.press('4');
  const selected = options.filter({ has: page.locator('input:checked') });
  await expect(selected).toBeInViewport({ ratio: 1 });
  await expect(page.locator('.back-to-top')).toHaveCSS('position', 'static');
  const panel = page.locator('#interview-form > [data-ui-fragment="training-actions"]');
  await expect.poll(async () => {
    const answer = await selected.boundingBox();
    return (await panel.boundingBox()).y - answer.y - answer.height;
  }).toBeGreaterThanOrEqual(-1);
});

for (const width of [320, 1280, 1440]) {
  test(`double text size keeps question and working surface readable at ${width}px`, async ({ page }) => {
    await page.setViewportSize({ width, height: 800 });
    await page.goto('/practice');
    await expect(page.locator('#interview-options label').first()).toBeVisible();
    // От наличия материалов зависит число колонок. Делаем ветку воспроизводимой
    // независимо от того, какое задание выбрано планировщиком.
    await page.evaluate(() => {
      document.documentElement.style.fontSize = '200%';
      const pane = document.querySelector('.focus-question-pane');
      if (!pane.querySelector('.question-materials.is-ready')) {
        const material = document.createElement('div');
        material.className = 'question-materials is-ready';
        material.textContent = 'select count(*) from orders';
        pane.append(material);
      }
    });
    const bounds = await page.evaluate(() => ({
      heading: document.querySelector('h1.focus-question').getBoundingClientRect().width,
      options: document.querySelector('#interview-options').getBoundingClientRect().right,
      width: document.documentElement.clientWidth,
      overflow: document.documentElement.scrollWidth - document.documentElement.clientWidth,
    }));
    expect(bounds.overflow).toBeLessThanOrEqual(1);
    expect(bounds.heading).toBeGreaterThanOrEqual(Math.min(width / 2, 320));
    expect(bounds.options).toBeLessThanOrEqual(bounds.width + 1);
  });
}
