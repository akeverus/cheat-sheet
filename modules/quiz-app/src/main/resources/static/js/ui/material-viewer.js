/** Один и тот же блок остаётся доступен и в браузерах без Element.requestFullscreen. */
export function toggleMaterialViewer(panel, button, viewport, resize) {
  const active = panel.closest('dialog.material-viewer');
  if (active) {
    active.close();
    return;
  }

  // Сохраняем место панели в статье и сам узел со всеми обработчиками, без копии SVG.
  const slot = document.createElement('div');
  slot.style.height = panel.getBoundingClientRect().height + 'px';
  const dialog = document.createElement('dialog');
  dialog.className = 'material-viewer';
  const label = button.getAttribute('aria-label') || button.textContent;
  const text = button.textContent;
  const left = viewport.scrollLeft;
  const top = viewport.scrollTop;
  const buttonTop = button.getBoundingClientRect().top;
  dialog.setAttribute('aria-label', label);
  panel.replaceWith(slot);
  slot.append(dialog);
  dialog.append(panel);
  button.textContent = 'Закрыть';
  button.setAttribute('aria-label', 'Закрыть просмотр');
  dialog.addEventListener('close', () => {
    slot.replaceWith(panel);
    button.textContent = text;
    button.setAttribute('aria-label', label);
    resize();
    viewport.scrollTo(left, top);
    button.focus({ preventScroll: true });
    // В WebKit при открытии диалога может прокрутиться и сама статья.
    window.scrollBy({ top: button.getBoundingClientRect().top - buttonTop, behavior: 'instant' });
  }, { once: true });
  dialog.showModal();
  resize();
  viewport.scrollTo(left, top);
  button.focus({ preventScroll: true });
}
