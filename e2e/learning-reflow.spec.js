const { test, expect } = require('@playwright/test');

test.describe('Крупный текст на телефоне', () => {
  test.use({ viewport: {width: 320, height: 640}, reducedMotion: 'reduce' });

  test('после увеличения шрифта все разделы доступны над нижней границей', async ({page}) => {
    await page.goto('/learning');
    await page.evaluate(async () => {
      await document.fonts.ready;
      const nodes = [document.body, ...document.querySelectorAll('.mobile-nav, .mobile-nav *')];
      const sizes = nodes.map(node => parseFloat(getComputedStyle(node).fontSize));
      nodes.forEach((node, i) => node.style.setProperty('font-size', sizes[i] * 2 + 'px', 'important'));
    });
    const links = page.locator('.mobile-nav a');
    expect(await links.count()).toBeGreaterThan(0);
    for (const link of await links.all()) {
      // WebKit округляет долю пересечения даже у целиком видимой кнопки.
      await expect(link).toBeInViewport({ratio: 0.999});
      const {x, y, width, height} = await link.boundingBox();
      expect(Math.min(x, y)).toBeGreaterThanOrEqual(-0.5);
      expect(x + width).toBeLessThanOrEqual(page.viewportSize().width + 0.5);
      expect(y + height).toBeLessThanOrEqual(page.viewportSize().height + 0.5);
    }
    const last = page.locator('main a').last();
    await last.focus();
    await last.evaluate(node => node.scrollIntoView({block: 'center'}));
    await expect.poll(() => page.evaluate(() => {
      const links = document.querySelectorAll('main a');
      return links[links.length - 1].getBoundingClientRect().bottom
        <= document.querySelector('.mobile-nav').getBoundingClientRect().top + 1;
    })).toBe(true);
  });

  test('раскрытая сетка знаков помещается при масштабе текста 200%', async ({page}) => {
    await page.goto('/stats');
    const badges = page.locator('details.badges-disclosure');
    await page.evaluate(() => document.documentElement.style.setProperty('font-size', '200%', 'important'));
    if (!await badges.evaluate(node => node.open)) await badges.locator('summary').click();
    await expect(page.locator('.badge-card').first()).toBeVisible();
    await expect.poll(() => page.evaluate(() => document.documentElement.scrollWidth - innerWidth)).toBeLessThanOrEqual(1);
  });
});

for (const javaScriptEnabled of [true, false]) {
  test.describe(`Выбор практики с клавиатуры, JavaScript ${javaScriptEnabled}`, () => {
    test.use({ javaScriptEnabled, viewport: { width: 390, height: 844 }, reducedMotion: 'reduce' });

    test('переход к навыку сохраняет описание всех трёх этапов', async ({ page }) => {
      await page.goto('/learning#skills');
      await expect(page.locator('.practice-skill a')).toHaveCount(10);
      await page.locator('.practice-skill a[href="/learning/kafka"]').press('Enter');
      await expect(page.locator('main .lesson-steps dt')).toHaveCount(3);
    });

    for (const path of ['incidents', 'interview']) {
      test(`на первом экране доступны три сценария ${path}`, async ({ page }) => {
        await page.goto('/learning');
        await page.locator(`.practice-links a[href="/learning/${path}"]`).press('Enter');
        const cases = page.locator('main article a');
        await expect(cases).toHaveCount(3);
        await page.evaluate(() => document.fonts.ready);
        const bottom = await page.locator('.mobile-nav').evaluate(nav => nav.getBoundingClientRect().top);
        for (const row of await cases.all()) {
          const box = await row.boundingBox();
          expect(box.height).toBeGreaterThanOrEqual(44);
          expect(box.y + box.height).toBeLessThanOrEqual(bottom + 1);
        }
        const destination = await cases.last().getAttribute('href');
        await cases.last().press('Enter');
        await expect(page).toHaveURL(destination);
      });
    }
  });
}

test('стрелки остаются рядом с длинными заголовками практики при двойном шрифте', async ({ page }) => {
  for (const path of ['/learning', '/learning/interview', '/learning/incidents']) {
    await page.goto(path);
    await page.addStyleTag({ content: 'html { font-size: 200% !important; }' });
    for (const width of [320, 390]) {
      await page.setViewportSize({ width, height: 844 });
      const overflow = await page.evaluate(async () => {
        await document.fonts.ready;
        const rows = Array.from(document.querySelectorAll('.practice-row'));
        return Math.max(document.documentElement.scrollWidth - innerWidth,
          ...rows.map(row => row.scrollWidth - row.clientWidth));
      });
      expect(overflow, path + ' при ширине ' + width).toBeLessThanOrEqual(1);
    }
  }
});
