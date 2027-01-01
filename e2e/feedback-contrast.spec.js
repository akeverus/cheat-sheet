const { test, expect } = require('@playwright/test');
const path = require('node:path');

const styles = path.resolve(__dirname, '../modules/quiz-app/src/main/resources/static/css');

function luminance(color) {
  expect(color).toMatch(/^rgb\(/);
  const [r, g, b] = color.match(/\d+/g).map(value => {
    const c = Number(value) / 255;
    return c <= 0.04045 ? c / 12.92 : ((c + 0.055) / 1.055) ** 2.4;
  });
  return 0.2126 * r + 0.7152 * g + 0.0722 * b;
}

for (const theme of ['dark', 'light']) {
  for (const reducedMotion of ['no-preference', 'reduce']) {
    test(`feedback is legible from the first frame, ${theme}, ${reducedMotion}`, async ({ page }) => {
      await page.emulateMedia({ reducedMotion });
      await page.route('https://trainer.test/css/*.css', route =>
        route.fulfill({ path: path.join(styles, path.basename(route.request().url())) }));
      await page.setContent(`<!doctype html><html data-design="folio" data-theme="${theme}">
        <base href="https://trainer.test/">
        ${['tokens', 'base', 'shell', 'components-answer'].map(name => `<link rel="stylesheet" href="/css/${name}.css">`).join('')}
        <body class="focus-page"><div id="interview-options">
          <label><input type="radio" checked><span>A</span></label>
          <label><input type="radio"><span>B</span></label>
        </div></body></html>`);

      // Снять цвета одновременно со сменой статуса, пока переходы ещё на первом кадре.
      const result = await page.evaluate(() => {
        const labels = [...document.querySelectorAll('label')];
        // Сначала отрисовать ещё активные варианты, иначе браузер пропустит переход цветов.
        const initialMarker = getComputedStyle(labels[0], '::before').content;
        document.getElementById('interview-options').classList.add('answer-comparison');
        labels.forEach((label, i) => {
          label.querySelector('input').disabled = true;
          label.className = i ? 'option-correct' : 'option-wrong';
          label.insertAdjacentHTML('beforeend',
            `<span class="option-status-label option-status-${i ? 'correct' : 'selected'}">${i ? 'Правильный ответ' : 'Твой выбор'}</span>`);
        });
        for (const verdict of ['correct', 'wrong', 'unknown']) {
          document.body.insertAdjacentHTML('beforeend',
            `<div class="feedback-verdict result-banner result-${verdict}"><strong class="result-verdict">Итог</strong></div>`);
        }
        const samples = [...document.querySelectorAll('.result-verdict, .option-status-label')].map(el =>
          [el.parentElement.className, getComputedStyle(el).color, getComputedStyle(el.parentElement).backgroundColor]);
        for (const label of labels) {
          const marker = getComputedStyle(label, '::before');
          samples.push([label.className + '::before', marker.color, marker.backgroundColor]);
        }
        return {
          samples,
          initialMarker,
          markers: labels.map(label => getComputedStyle(label, '::before').content),
          banners: [...document.querySelectorAll('.result-banner')].map(el => {
            const duration = Math.max(0, ...el.getAnimations().map(a => a.effect.getComputedTiming().activeDuration));
            return { opacity: getComputedStyle(el).opacity, duration };
          }),
        };
      });
      for (const banner of result.banners) {
        expect(banner.opacity).toBe('1');
        if (reducedMotion === 'reduce') expect(banner.duration).toBeLessThan(1);
      }
      expect(result.initialMarker).toContain('•');
      expect(result.initialMarker).not.toContain('✓');
      expect(result.markers[0]).toContain('×');
      expect(result.markers[1]).toContain('✓');
      for (const [name, fg, bg] of result.samples) {
        const [lo, hi] = [luminance(fg), luminance(bg)].sort((a, b) => a - b);
        expect((hi + 0.05) / (lo + 0.05), `${name} (${fg} on ${bg})`).toBeGreaterThanOrEqual(4.5);
      }
    });
  }
}
