import { enhanceScrollableTables } from '../content/table-scroll.js';

const article = document.querySelector('.reading-text');
if (article) {
  // Без JS Tab доступен на всех листингах и таблицах. В браузере оставляем
  // остановки только там, где после измерения действительно нужна прокрутка.
  const measure = () => enhanceScrollableTables(article);
  const observer = new ResizeObserver(measure);
  for (const block of article.querySelectorAll('[data-scroll-label]')) {
    observer.observe(block);
    if (block.classList.contains('is-scrollable')) continue;
    block.removeAttribute('tabindex');
    block.removeAttribute('role');
    block.removeAttribute('aria-label');
  }
  measure();
  document.getElementById('wrap-listings')?.addEventListener('change', measure);
}

const back = document.getElementById('return-to-feedback');
const fallback = document.getElementById('feedback-fallback');
const afterReading = document.getElementById('return-after-reading');

// После переходов внутри вкладки браузер может запретить window.close().
if (back && fallback && window.history.length === 1) {
  const setAvailable = available => {
    back.hidden = !available;
    fallback.hidden = available;
    if (afterReading) {
      afterReading.hidden = !available;
      document.querySelector('.reading-return-hint').hidden = available;
    }
  };
  setAvailable(true);
  const closeReader = () => {
    window.close();
    if (!window.closed) {
      setAvailable(false);
      fallback.focus();
    }
  };
  back.addEventListener('click', closeReader);
  afterReading?.addEventListener('click', closeReader);
}
