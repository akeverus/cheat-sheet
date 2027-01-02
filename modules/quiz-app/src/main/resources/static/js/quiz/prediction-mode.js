import { isSecondaryControl, isShortcutEventIgnored } from '../core/keyboard.js';

// Свободный текст сравнивает сам ученик. В запрос уходит только выбранный вариант.
export function comparePrediction(feedback, correctOptionId) {
  const draft = document.querySelector('.prediction-draft:not([hidden])');
  const prediction = draft?.querySelector('textarea')?.value.trim();
  const answer = document.querySelector('#interview-options label[data-option-id="' + Number(correctOptionId) + '"] span');
  if (!prediction || !answer) return;
  const comparison = document.createElement('details');
  comparison.className = 'prediction-comparison';
  const summary = document.createElement('summary');
  summary.textContent = 'Сравнить прогноз с ответом';
  comparison.append(summary);
  for (const [label, value] of [['Мой прогноз', prediction], ['Верный ответ', answer.textContent]]) {
    const heading = document.createElement('strong');
    heading.textContent = label;
    const content = document.createElement('p');
    content.textContent = value;
    comparison.append(heading, content);
  }
  feedback.querySelector('.feedback-controls').after(comparison);
  draft.hidden = true;
}

export function initPredictionMode() {
  const form = document.getElementById('interview-form');
  const panel = form?.querySelector('.prediction-mode');
  if (!panel || !panel.hidden) return;
  const toggle = panel.querySelector('#prediction-mode');
  const reveal = panel.querySelector('#prediction-reveal');
  const options = form.querySelector('#interview-options');
  const inputs = [...form.querySelectorAll('input[name="optionId"]')];
  if (!toggle || !reveal || !options || !inputs.length) return;

  const draft = panel.querySelector('.prediction-draft');
  const text = panel.querySelector('#prediction-text');
  const preview = panel.querySelector('.prediction-preview');
  const controls = form.querySelectorAll('#options-flow-hint, #interview-options, [data-ui-fragment="training-actions"], .skip-action');

  function setConcealed(concealed) {
    if (draft) {
      draft.hidden = !concealed && !text.value.trim();
      text.readOnly = !concealed;
      if (preview) {
        text.closest('.field').hidden = !concealed;
        preview.hidden = concealed;
        preview.open = false;
        preview.querySelector('p').textContent = text.value;
      }
    }
    if (options.hidden === concealed) return;
    reveal.hidden = !concealed;
    controls.forEach(control => { control.hidden = concealed; });
    // Цифры и стрелки в interview.js пропускают недоступные варианты.
    inputs.forEach(input => { input.disabled = concealed; });
  }

  function applyMode() {
    const hasAnswer = inputs.some(input => input.checked)
      || document.querySelector('#result-feedback:not(.hidden)');
    if (!options.hidden && inputs.some(input => input.disabled)) return;
    setConcealed(toggle.checked && !hasAnswer);
  }

  toggle.checked = false;
  try { toggle.checked = sessionStorage.getItem(panel.dataset.modeKey) === '1'; }
  catch { /* Без хранилища режим действует до перехода. */ }

  toggle.addEventListener('change', () => {
    delete panel.dataset.revealed;
    try { sessionStorage.setItem(panel.dataset.modeKey, toggle.checked ? '1' : '0'); }
    catch { /* Настройка самого вопроса остаётся доступна. */ }
    applyMode();
  });
  reveal.addEventListener('click', () => {
    setConcealed(false);
    inputs[0].focus({ preventScroll: true });
    inputs[0].closest('label')?.scrollIntoView({ block: 'nearest' });
  });

  // Регистрируем до обработчика формы. Enter на самой кнопке остаётся нативным.
  document.addEventListener('keydown', event => {
    if (options.hidden && event.key === 'Enter' && !isShortcutEventIgnored(event)
        && !isSecondaryControl(event.target, options)) event.preventDefault();
  });

  // При возврате браузер может восстановить выбор после инициализации формы.
  window.addEventListener('pageshow', () => {
    if (!options.hidden) return;
    const restored = inputs.find(input => input.checked);
    if (!restored) return;
    setConcealed(false);
    restored.dispatchEvent(new Event('change', { bubbles: true }));
  });
  if (panel.nextElementSibling?.matches('.prediction-fallback')) panel.nextElementSibling.remove();
  panel.hidden = false;
  if (!panel.dataset.revealed) applyMode();
}
