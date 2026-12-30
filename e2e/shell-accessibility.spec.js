const { test, expect } = require('@playwright/test');

test.use({ hasTouch: true });

async function changeSystemTheme(page, colorScheme) {
  // Фон меняется сразу. Даже начальный кадр должен показывать текст новой палитры.
  await page.evaluate(() => {
    window.shellColors = () => [...document.querySelectorAll('.sidebar .nav a, .mobile-nav a, [data-theme-toggle]')]
      .filter(el => el.getClientRects().length)
      .map(el => [getComputedStyle(el).color, getComputedStyle(el).backgroundColor]);
    window.firstColors = null;
    document.addEventListener('themechange', () => { window.firstColors = window.shellColors(); }, { once: true });
  });
  await page.emulateMedia({ colorScheme });
  await expect(page.locator('html')).toHaveAttribute('data-theme', colorScheme);
  const { first, final } = await page.evaluate(async () => {
    const panels = document.querySelectorAll('.sidebar, .mobile-header, .mobile-nav');
    const animations = [...panels].flatMap(el => el.getAnimations({ subtree: true }));
    await Promise.all(animations.map(animation => animation.finished));
    return { first: window.firstColors, final: window.shellColors() };
  });
  expect(first).toEqual(final);
}

test('Шапка и нижнее меню доступны при увеличении текста и повороте телефона', async ({ page }) => {
  await page.setViewportSize({ width: 320, height: 568 });
  await page.goto('/', { waitUntil: 'domcontentloaded' });
  const header = page.locator('.mobile-header');
  const nav = page.getByRole('navigation', { name: 'Мобильная навигация' });
  const settings = header.getByRole('link', { name: 'Настройки' });
  await expect(settings).toBeVisible();
  await expect(header.locator('[data-theme-toggle]')).toBeVisible();
  await expect(nav.locator('[aria-current="page"]')).toHaveAttribute('href', '/');
  await page.evaluate(() => document.fonts.ready);

  for (const [width, height] of [[320, 568], [320, 256], [390, 256], [480, 320], [568, 320], [768, 1024]]) {
    await page.setViewportSize({ width, height });
    for (const percent of [100, 120, 130, 140, 180, 200]) {
      // Увеличиваем только текст, сохраняя размер окна в CSS-пикселях.
      await page.evaluate(async value => {
        document.documentElement.style.fontSize = value + '%';
        await new Promise(resolve => requestAnimationFrame(() => requestAnimationFrame(resolve)));
      }, percent);
      const issues = await page.evaluate(() => {
        const errors = [];
        for (const panel of document.querySelectorAll('.mobile-header, .mobile-nav')) {
          const bounds = panel.getBoundingClientRect();
          for (const el of panel.querySelectorAll('button, a, span')) {
            const rect = el.getBoundingClientRect();
            const label = el.getAttribute('aria-label') || el.textContent.trim();
            // В WebKit граница flex-строки может отличаться на 1/64 CSS-пикселя.
            const rounding = 1 / 32;
            if (rect.left < -rounding || rect.right > innerWidth + rounding
                || rect.top < bounds.top - rounding || rect.bottom > bounds.bottom + rounding
                || rect.bottom > innerHeight + rounding || el.scrollWidth > el.clientWidth + 1) {
              errors.push(label + ' выходит за границу панели');
            }
            if (el.matches('button, a')) {
              if (rect.width < 44 || rect.height < 44) errors.push(label + ' меньше 44×44');
              if (!el.contains(document.elementFromPoint(rect.x + rect.width / 2, rect.y + rect.height / 2))) {
                errors.push(label + ' перекрыт');
              }
            }
          }
        }
        return errors;
      });
      expect(issues, `${width}×${height}, текст ${percent}%`).toEqual([]);
    }
  }

  await page.setViewportSize({ width: 320, height: 568 });
  await settings.tap();
  await expect(page).toHaveURL(/\/settings$/);
  await nav.getByRole('link', { name: 'Сегодня' }).tap();
  await expect(page).toHaveURL(/\/$/);
});

test('Системная тема и клавиатурный фокус работают в обеих навигациях', async ({ page, browserName }) => {
  await page.addInitScript(() => localStorage.setItem('theme', 'auto'));
  await page.emulateMedia({ colorScheme: 'light' });
  await page.setViewportSize({ width: 320, height: 568 });
  await page.goto('/', { waitUntil: 'domcontentloaded' });
  const root = page.locator('html');
  const header = page.locator('.mobile-header');
  const sidebar = page.locator('.sidebar');
  const next = browserName === 'webkit' && process.platform === 'darwin' ? 'Alt+Tab' : 'Tab';
  await expect(root).toHaveAttribute('data-theme', 'light');
  await expect(header.locator('[data-theme-toggle]')).toHaveAccessibleName('Включить тёмную тему');
  await page.keyboard.press(next);
  const skip = page.locator('.skip-link');
  await expect(skip).toBeFocused();
  await expect(skip).toBeInViewport({ ratio: 1 });
  await page.keyboard.press('Enter');
  await expect(page.locator('#main-content')).toBeFocused();
  await header.locator('.brand').focus();
  await page.keyboard.press(next);
  await expect(header.getByRole('link', { name: 'Настройки' })).toBeFocused();

  const links = page.locator('.mobile-nav a');
  await links.first().focus();
  await page.keyboard.press(next);
  await expect(links.nth(1)).toBeFocused();
  await expect(links.nth(1)).toHaveCSS('outline-style', 'solid');
  await changeSystemTheme(page, 'dark');
  await expect(header.locator('[data-theme-toggle]')).toHaveAccessibleName('Включить светлую тему');

  await page.setViewportSize({ width: 1024, height: 450 });
  await expect(header).toBeHidden();
  await expect(sidebar).toBeVisible();
  const toggle = sidebar.locator('[data-theme-toggle]');
  await expect(toggle).toHaveAccessibleName('Светлая тема');
  await sidebar.getByRole('link', { name: 'Настройки' }).focus();
  await page.keyboard.press(next);
  await expect(toggle).toBeFocused();
  await expect(toggle).toBeInViewport({ ratio: 1 });
  await changeSystemTheme(page, 'light');
  await expect(toggle).toHaveAccessibleName('Тёмная тема');
  await expect(toggle).toHaveText('Тёмная тема');
});
