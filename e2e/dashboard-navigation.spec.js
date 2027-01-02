const { test, expect } = require('@playwright/test');

test.use({ viewport: { width: 390, height: 844 }, reducedMotion: 'reduce' });

test('после прокрутки вкладки доступны над отчётом мышью и с клавиатуры', async ({ page }) => {
  await page.goto('/stats#topics');
  await page.locator('#stats-panel-topics').evaluate(panel => {
    panel.scrollIntoView();
    window.scrollBy(0, 360);
  });
  const dynamics = page.locator('#stats-tab-dynamics');
  await expect.poll(() => dynamics.evaluate(tab => {
    const box = tab.getBoundingClientRect();
    return tab.contains(document.elementFromPoint(box.x + box.width / 2, box.y + box.height / 2));
  })).toBe(true);

  await dynamics.click();
  await expect(page.locator('#stats-panel-dynamics')).toBeVisible();
  await expect.poll(() => page.locator('#stats-panel-dynamics').evaluate(panel =>
    panel.getBoundingClientRect().top >= document.querySelector('#stats-tablist').getBoundingClientRect().bottom - 1
  )).toBe(true);
  await dynamics.press('ArrowRight');
  await expect(page.locator('#stats-tab-errors')).toBeFocused();
  await expect(page.locator('#stats-panel-errors')).toBeVisible();
  await page.reload();
  await expect(page.locator('#stats-tab-errors')).toHaveAttribute('aria-selected', 'true');
});

test.describe('без JavaScript', () => {
  test.use({ javaScriptEnabled: false });

  test('все отчёты доступны без пустых холстов по темам', async ({ page }) => {
    await page.goto('/stats#dynamics');
    await expect(page.locator('#dynamics')).toBeInViewport();
    await expect(page.locator('#stats-tablist')).toBeHidden();
    for (const id of ['topics', 'dynamics', 'errors']) {
      await expect(page.locator('#stats-panel-' + id)).toBeVisible();
    }
    await expect(page.locator('#topicProgressChart')).toBeHidden();
    await expect(page.locator('#topicAccuracyChart')).toBeHidden();
  });
});
