const { test, expect } = require('@playwright/test');

test.use({ viewport: { width: 390, height: 844 }, reducedMotion: 'reduce' });

test('редактирование цели не меняет прогресс до сохранения, отмена возвращает фокус', async ({ page }) => {
  await page.goto('/settings');
  const input = page.locator('#settings-daily-goal');
  const progress = page.locator('.settings-goal-progress');
  const status = page.locator('#settings-goal-status');
  const reset = page.locator('.settings-goal-form button[type=reset]');
  const initial = await input.inputValue();
  await input.fill(initial === '17' ? '18' : '17');
  await expect(status).toContainText('не сохранена');
  await expect(progress).toHaveAttribute('max', initial);
  for (const value of ['101', '0', '1.5', '']) {
    await input.fill(value);
    await expect(status).toContainText('целое число');
  }
  await reset.press('Enter');
  await expect(input).toBeFocused();
  await expect(input).toHaveValue(initial);
  await expect(reset).toBeHidden();
  await expect(status).toBeEmpty();
});

test('переключатели оформления сохраняют целые подписи и явный выбор на узком экране', async ({ page }) => {
  await page.goto('/settings');
  const controls = page.locator('#personalization-card [role="radio"]');
  await expect(controls.first()).toBeVisible();
  const motion = page.locator('#motion-pref-control');
  await motion.getByRole('radio', { checked: true }).press('ArrowRight');
  await expect(motion.getByRole('radio', { checked: true })).toBeFocused();
  for (const width of [320, 390]) {
    await page.setViewportSize({ width, height: 844 });
    for (const size of ['100%', '200%']) {
      const split = await controls.evaluateAll(async (buttons, scale) => {
        document.documentElement.style.fontSize = scale;
        await document.fonts.ready;
        return buttons.filter(button => {
          const range = document.createRange();
          range.selectNodeContents(button);
          return range.getClientRects().length > 1 || button.scrollWidth > button.clientWidth + 1;
        }).map(button => button.textContent);
      }, size);
      expect(split).toEqual([]);
    }
  }
});

for (const javaScriptEnabled of [true, false]) {
  test.describe(`Пустой набор с JavaScript ${javaScriptEnabled}`, () => {
    test.use({ javaScriptEnabled });

    test('сброс фильтров возвращает вопросы и оставляет режим занятия', async ({ page }) => {
      await page.goto('/train?mode=STUDY&topic=missing-topic-for-empty-filter');
      const clear = page.getByRole('link', { name: 'Сбросить фильтры' });
      await expect(clear).toBeVisible();
      await expect(page.locator('#session-start-btn')).toBeDisabled();
      if (javaScriptEnabled) {
        await page.locator('.mode-card').filter({ has: page.locator('[value="FLASHCARD"]') }).click();
      }
      await clear.press('Enter');
      await expect(page.locator('#session-start-btn')).toBeEnabled();
      await expect(page.locator('#session-mode-choice :checked')).toHaveValue(javaScriptEnabled ? 'FLASHCARD' : 'STUDY');
      await expect(page.locator('#filters-form select[name=topic]')).toHaveValue('');
      await expect(clear).toHaveCount(0);
    });
  });
}
