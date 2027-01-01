// Снимки первого экрана на изолированной тестовой базе. Запуск из e2e.
const { chromium, webkit } = require('@playwright/test');
const { mkdir, writeFile } = require('node:fs/promises');
const path = require('node:path');

const routes = {
  home: '/', train: '/train?mode=TRAINING', topics: '/topics', search: '/topics?q=graphql',
  skills: '/learning', list: '/learning#skills', kafka: '/learning/kafka', incidents: '/learning/incidents',
  interviews: '/learning/interview', progress: '/learning/progress', bookmarks: '/bookmarks',
  settings: '/settings', stats: '/stats',
};

function measure() {
  const top = document.querySelector('.mobile-nav')?.getBoundingClientRect().top;
  const bottom = top > 0 ? Math.min(top, innerHeight) : innerHeight;
  const rows = [...document.querySelectorAll('main article a')].filter(link => {
    const rect = link.getBoundingClientRect();
    return rect.height && rect.top >= 0 && rect.bottom <= bottom &&
      link.contains(document.elementFromPoint(rect.x + rect.width / 2, rect.y + rect.height / 2));
  });
  return {
    height: document.documentElement.scrollHeight,
    overflow: Math.max(0, document.documentElement.scrollWidth - innerWidth),
    visibleArticleLinks: rows.length,
  };
}

async function capture(engine, baseURL, dir, viewport, theme, names) {
  const browser = await engine.launch();
  try {
    const page = await browser.newPage({ baseURL, viewport, colorScheme: theme, reducedMotion: 'reduce', serviceWorkers: 'block' });
    await page.route('**/*', route => {
      const request = route.request();
      return request.method() === 'GET' && new URL(request.url()).origin === baseURL
        ? route.continue() : route.abort();
    });
    await page.addInitScript(value => localStorage.setItem('theme', value), theme);
    const results = [];
    for (const name of names) {
      const response = await page.goto(routes[name]);
      if ((response && !response.ok()) || page.url() !== baseURL + routes[name]) {
        throw new Error(`Проверь тестовый стенд. Не открылся экран ${name}`);
      }
      await page.locator('main').waitFor();
      await page.evaluate(() => document.fonts.ready);
      // WebKit применяет цвета темы к подписям и иконкам после загрузки шрифтов.
      if (engine === webkit) await page.waitForTimeout(450);
      if (name === 'list') await page.locator('#skills').evaluate(node => node.scrollIntoView());
      const file = engine.name() + '-' + name + '.png';
      await page.screenshot({ path: path.join(dir, file) });
      results.push({ file, viewport, theme, ...await page.evaluate(measure) });
    }
    return results;
  } finally {
    await browser.close();
  }
}

async function run() {
  const [tag, ...selection] = process.argv.slice(2);
  const names = selection.length ? selection : Object.keys(routes);
  const baseURL = new URL(process.env.E2E_BASE_URL).origin;
  if (!/^https?:\/\/(localhost|127\.0\.0\.1):\d+$/.test(baseURL) ||
      !tag || !/^[a-z0-9_-]+$/i.test(tag) || names.some(n => !Object.hasOwn(routes, n))) {
    throw new Error('Укажи локальный E2E_BASE_URL с портом, метку прогона и имена экранов из routes.');
  }
  const root = path.resolve(__dirname, '../../output/playwright/ui-walk');
  const dir = path.join(root, tag);
  await mkdir(root, { recursive: true });
  await mkdir(dir);
  const results = [
    ...await capture(webkit, baseURL, dir, { width: 390, height: 844 }, 'dark', names),
    ...await capture(chromium, baseURL, dir, { width: 1440, height: 900 }, 'light', names),
  ];
  await writeFile(path.join(dir, 'metrics.json'), JSON.stringify(results, null, 2) + '\n');
  console.log(dir);
}

run().catch(error => { console.error(error); process.exitCode = 1; });
