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

for (const javaScriptEnabled of [true, false]) {
  test.describe(`Навигация по шагам, JavaScript ${javaScriptEnabled}`, () => {
    test.use({ javaScriptEnabled });

    test('ссылка на объём появляется только при наличии настройки', async ({ page }) => {
      await page.goto('/train?mode=TRAINING');
      const jump = page.locator('.builder-jumps [href="#builder-volume-title"]');
      await expect(page.locator('#builder-volume')).toBeHidden();
      await expect(jump).toBeHidden();
      await page.locator('.mode-card').filter({ has: page.locator('[value="STUDY"]') }).click();
      await expect(jump).toBeVisible();
      await jump.press('Enter');
      await expect(page.locator('#builder-volume-title')).toBeFocused();
    });

    test('фильтры помещаются при ширине 320 px и двойном размере текста', async ({ page }) => {
      await page.setViewportSize({ width: 320, height: 640 });
      await page.goto('/train');
      await page.evaluate(() => { document.documentElement.style.fontSize = '200%'; });
      if (!javaScriptEnabled) await expect(page.locator('.filters-apply-btn')).toBeVisible();
      await expect.poll(() => page.evaluate(() => document.documentElement.scrollWidth)).toBeLessThanOrEqual(320);
      const fits = await page.locator('select[name="ordered"]').evaluate(async field => {
        await document.fonts.ready;
        const style = getComputedStyle(field);
        const ctx = document.createElement('canvas').getContext('2d');
        ctx.font = [style.fontWeight, style.fontSize, style.fontFamily].join(' ');
        const width = field.clientWidth - parseFloat(style.paddingLeft) - parseFloat(style.paddingRight);
        return Array.from(field.options).every(option => ctx.measureText(option.text).width <= width);
      });
      expect(fits).toBe(true);
    });

    test('этапы открывают историю навыка с клавиатуры', async ({ page }) => {
      await page.goto('/learning/progress');
      await expect(page.locator('.skill-route')).toHaveCount(10);
      await page.locator('.skill-route[href="#skill-kafka"]').press('Enter');
      const history = page.locator('#skill-kafka');
      await expect(history).toBeInViewport();
      await expect(history).toBeFocused();
      await history.locator('a[href="#map"]').press('Enter');
      await expect(page.locator('#map')).toBeFocused();
    });
  });
}

test('у запуска есть оценка времени только для допустимого количества вопросов', async ({ page }) => {
  await page.setViewportSize({ width: 1440, height: 900 });
  await page.goto('/train?mode=TRAINING');
  const preview = page.locator('#session-preview');
  const duration = preview.locator('.preview-metric').filter({ has: page.locator('[data-preview-time]') });
  await expect(preview).toContainText('без ограничения');
  await expect(duration).toBeHidden();
  await page.locator('.mode-card').filter({ has: page.locator('[value="STUDY"]') }).click();
  const count = page.locator('#session-count-field input');
  await count.fill('20');
  await expect(duration).toBeVisible();
  await expect(duration).toContainText('≈ 15 минут');
  for (const value of ['0', '1.5', '201', '']) {
    await count.fill(value);
    await expect(duration).toBeHidden();
    await expect(preview).toContainText('целое число');
  }
  await count.fill('4');
  await expect(duration).toBeVisible();
  await expect(duration).toContainText('≈ 3 минуты');
});
