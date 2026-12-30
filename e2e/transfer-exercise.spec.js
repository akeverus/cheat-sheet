const { test, expect } = require('@playwright/test');

test.skip(process.env.E2E_ISOLATED_DATA !== '1'
    || !/^http:\/\/(?:localhost|127\.0\.0\.1):8081\/?$/.test(process.env.E2E_BASE_URL || ''),
'Requires a dedicated isolated training database');

for (const [width, colorScheme, javaScriptEnabled] of [[320, 'dark', false], [1440, 'light', true]]) {
  test.describe(`Серверная практика при ширине ${width}`, () => {
    test.use({ viewport: {width, height: 800}, colorScheme, javaScriptEnabled });
    test('сохранение прогноза, возврат к разбору и отложенный шаг', async ({page}) => {
      await page.goto('/learning/cache');
      const link = page.locator('a[href^="/practice?questionId="]');
      if (await link.count()) {
        await link.click();
        await page.locator('#interview-options label[data-option-id]').first().click();
        await page.locator('#interview-submit').click();
        await page.locator('a[href="/learning/cache"]').first().click();
      }
      await page.locator('form[action="/learning/cache/B"] button').click();
      const prediction = page.locator('input[name=prediction]');
      if (await prediction.count()) {
        await expect(page.locator('input[name=choice]')).toHaveCount(0);
        await prediction.fill('57000');
        await page.locator('button[value=predict]').click();
      }
      if (await page.locator('input[name=choice]').count()) {
        await page.locator('input[name=choice]').first().check();
        await page.locator('button[value=answer]').click();
      }
      await expect(page.locator('#verdict')).toBeVisible();
      await page.reload();
      await expect(page.locator('#verdict')).toContainText('Новая задача');
      await expect(page.locator('main details')).toHaveCount(4);
      expect(await page.evaluate(() => document.documentElement.scrollWidth - innerWidth)).toBeLessThanOrEqual(1);
    });
  });
}
