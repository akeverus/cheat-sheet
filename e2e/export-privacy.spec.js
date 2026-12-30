const { test, expect } = require('@playwright/test');
const path = require('node:path');

const assets = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static');
const legacyKey = 'cheatsheet-admin-token';

async function openExport(page, requiresToken) {
  const requests = [];
  await page.route('**/*', route => {
    const url = new URL(route.request().url());
    if (url.pathname.startsWith('/js/')) return route.fulfill({ path: path.join(assets, url.pathname) });
    if (url.pathname === '/export') {
      requests.push(route.request().headers()['x-admin-token']);
      return route.fulfill({ contentType: 'application/json', body: '{}' });
    }
    if (url.pathname !== '/settings') return route.abort();
    return route.fulfill({ contentType: 'text/html', body: `<!doctype html><meta charset="utf-8">
      <section id="data-export-block" data-admin-token-required="${requiresToken}">
        <button data-export-format="json">Экспорт JSON</button><p id="export-status" role="status"></p>
      </section>
      <script type="module">
        import { initExportButtons } from '/js/ui/export.js';
        localStorage.setItem('${legacyKey}', 'previous-user');
        initExportButtons();
      </script>` });
  });
  await page.goto('/settings');
  return requests;
}

test('Экспорт запрашивает токен заново и не оставляет его следующему пользователю', async ({ page }) => {
  const requests = await openExport(page, true);
  expect(await page.evaluate(key => localStorage.getItem(key), legacyKey)).toBeNull();
  const button = page.getByRole('button', { name: 'Экспорт JSON' });
  await button.click();
  await page.locator('input[type=password]').fill('one-use');
  await page.getByRole('button', { name: 'Продолжить' }).click();
  await expect(page.locator('#export-status')).toContainText('Готово');
  expect(requests).toEqual(['one-use']);
  expect(await page.evaluate(() => [localStorage, sessionStorage].map(s => Object.values(s)))).toEqual([[], []]);
  await button.click();
  await expect(page.locator('input[type=password]')).toHaveValue('');
  await expect(page.locator('input[type=password]')).toBeFocused();
  await page.keyboard.press('Escape');
  await expect(page.getByRole('dialog')).toHaveCount(0);
  expect(requests).toHaveLength(1);
});

test('Администратор выгружает прогресс без токена прошлого пользователя', async ({ page }) => {
  const requests = await openExport(page, false);
  await page.getByRole('button', { name: 'Экспорт JSON' }).click();
  await expect(page.locator('#export-status')).toContainText('Готово');
  expect(requests).toEqual([undefined]);
  expect(await page.evaluate(key => localStorage.getItem(key), legacyKey)).toBeNull();
});
