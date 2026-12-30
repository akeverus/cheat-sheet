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
