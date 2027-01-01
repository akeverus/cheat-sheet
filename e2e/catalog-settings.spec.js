const { test, expect } = require('@playwright/test');

test.use({ viewport: { width: 390, height: 844 } });

for (const javaScriptEnabled of [true, false]) {
  test.describe(`Возврат из конструктора, JavaScript ${javaScriptEnabled}`, () => {
    test.use({ javaScriptEnabled });

    test('запрос и выбранная строка доступны по ссылке возврата, сброс открывает каталог', async ({ page }) => {
      await page.goto('/topics');
      const search = page.getByRole('searchbox', { name: 'Поиск темы' });
      await search.fill('GraphQL');
      await search.press('Enter');
      await expect(page.locator('.filter-bar-count')).toContainText('Найдено');
      const topic = page.locator('.catalog-table a').first();
      await expect(topic).toBeInViewport();
      const id = await topic.getAttribute('id');
      await topic.press('Enter');
      await page.getByRole('link', { name: 'Вернуться к темам' }).click();
      await expect(search).toHaveValue('GraphQL');
      await expect(page.locator('.catalog-table a:target')).toHaveAttribute('id', id);
      await expect(topic).toBeInViewport();
      await page.getByRole('link', { name: 'Сбросить' }).press('Enter');
      await expect(search).toHaveValue('');
      await expect(page.locator('.catalog-group[open]')).toHaveCount(0);
    });
  });
}

test('Назад восстанавливает раскрытие, фокус и позицию ссылки', async ({ page }) => {
  await page.goto('/topics');
  const section = page.locator('.catalog-group').last();
  await section.locator('summary').click();
  const topic = section.locator('.catalog-table a').last();
  await topic.scrollIntoViewIfNeeded();
  await topic.focus();
  const top = await topic.evaluate(link => link.getBoundingClientRect().top);
  await topic.press('Enter');
  await expect(page.getByRole('link', { name: 'Вернуться к темам' })).toBeVisible();
  await page.goBack();
  await expect(topic).toBeFocused();
  await expect.poll(async () => Math.abs(await topic.evaluate(link => link.getBoundingClientRect().top) - top))
    .toBeLessThan(3);
});

test('при смене темы с клавиатуры образец и сохранённое оформление совпадают', async ({ page }) => {
  await page.goto('/settings');
  const themes = page.getByRole('radiogroup', { name: 'Тема оформления' });
  const light = themes.getByRole('radio', { name: 'Светлая' });
  const preview = page.locator('#settings-preview-values');
  await themes.getByRole('radio', { name: 'Авто' }).press('ArrowRight');
  await expect(light).toBeChecked();
  await expect(light).toBeFocused();
  await page.locator('#font-increase').click();
  await expect(preview).toContainText('Светлая тема · 110%');
  await page.reload();
  await expect(page.locator('html')).toHaveAttribute('data-theme', 'light');
  await expect(preview).toContainText('Светлая тема · 110%');
  await page.getByRole('link', { name: 'К образцу' }).click();
  await expect(page.locator('#settings-preview')).toBeFocused();
});

test('можно убрать только запрос или только состояние и сразу перейти к режиму', async ({ page }) => {
  await page.goto('/topics?q=GraphQL&state=due');
  const refine = page.getByRole('navigation', { name: 'Изменить отбор' });
  await refine.getByRole('link', { name: 'Убрать «GraphQL»' }).click();
  await expect(page.locator('[name="state"]')).toHaveValue('due');
  await expect(page.getByRole('searchbox')).toHaveValue('');
  await page.goBack();
  await refine.getByRole('link', { name: 'Искать во всех темах' }).click();
  await expect(page.locator('[name="state"]')).toHaveValue('all');
  await expect(page.getByRole('searchbox')).toHaveValue('GraphQL');
  await page.locator('.catalog-table a').first().click();
  const topic = await page.locator('select[name="topic"]').first().inputValue();
  await page.getByRole('link', { name: 'Режим', exact: true }).press('Enter');
  await expect(page.locator('#builder-mode-title')).toBeFocused();
  await expect(page.locator('select[name="topic"]').first()).toHaveValue(topic);
});
