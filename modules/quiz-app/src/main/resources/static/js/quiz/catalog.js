// История вкладки хранит раскрытия и позицию только для этой выдачи.
// Фильтры и адрес строки при переходе из конструктора задаёт сервер.
const groups = document.querySelectorAll('.catalog-group');
document.addEventListener('click', event => {
  const link = event.target.closest('.catalog-group a[id]');
  if (!link || event.defaultPrevented || event.ctrlKey || event.metaKey || event.shiftKey || event.altKey) return;
  const catalog = {
    open: Array.from(groups).filter(group => group.open).map(group => group.id),
    id: link.id,
    top: link.getBoundingClientRect().top
  };
  history.replaceState({ ...history.state, catalog }, '');
});

window.addEventListener('pageshow', () => {
  const saved = history.state?.catalog;
  if (!saved) return;
  const link = document.getElementById(saved.id);
  if (!link) return;
  groups.forEach(group => { group.open = saved.open.includes(group.id); });
  requestAnimationFrame(() => {
    link.focus({ preventScroll: true });
    window.scrollBy(0, link.getBoundingClientRect().top - saved.top);
  });
});
