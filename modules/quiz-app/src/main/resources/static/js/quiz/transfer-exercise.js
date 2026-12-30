/** Состояние самопроверки живёт только в текущем разборе. */
export function appendTransferExercise(feedback, exercise) {
  if (!exercise) return;
  const root = document.createElement('details');
  root.className = 'transfer-exercise';
  root.innerHTML = `
    <summary>Проверить на другом примере</summary>
    <p class="transfer-note">Самопроверка без новой попытки. Оценка и срок повторения не изменятся.</p>
    <h2 id="transfer-title" tabindex="-1"></h2>
    <p class="transfer-scenario" id="transfer-scenario"></p>
    <p class="transfer-change" id="transfer-change"></p>
    <p id="transfer-question"></p>
    <label for="transfer-prediction">Ваш прогноз, <span class="transfer-unit"></span></label>
    <p class="transfer-note" id="transfer-hint">Введите целое число без разделителей.</p>
    <input id="transfer-prediction" type="text" inputmode="numeric" autocomplete="off"
           aria-describedby="transfer-question transfer-hint transfer-error">
    <p id="transfer-error" role="alert"></p>
    <button class="btn secondary-btn transfer-lock" type="button">Зафиксировать прогноз</button>
    <fieldset hidden>
      <legend></legend>
      <button class="btn primary-btn transfer-check" type="button" disabled>Проверить объяснение</button>
    </fieldset>
    <div class="transfer-result" hidden>
      <h3 tabindex="-1">Результат самопроверки</h3>
      <p class="transfer-number-result"></p>
      <p class="transfer-reason-result"></p>
      <p class="transfer-explanation"></p>
      <p class="transfer-choice-reason"></p>
      <pre tabindex="0" aria-label="Пример"></pre>
    </div>
    <button class="btn secondary-btn transfer-return" type="button">Вернуться к ошибке</button>`;
  const find = selector => root.querySelector(selector);
  const write = (selector, value) => { find(selector).textContent = value; };
  write('h2', exercise.title);
  write('.transfer-scenario', exercise.scenario);
  write('.transfer-change', exercise.change);
  write('#transfer-question', exercise.predictionQuestion);
  write('.transfer-unit', exercise.unit);
  write('legend', exercise.mechanismQuestion);

  const input = find('#transfer-prediction');
  const lock = find('.transfer-lock');
  const choices = find('fieldset');
  const check = find('.transfer-check');
  const result = find('.transfer-result');
  let prediction;
  let selected;
  for (const choice of exercise.choices) {
    const label = document.createElement('label');
    const radio = document.createElement('input');
    radio.type = 'radio';
    radio.name = 'transfer-reason';
    radio.value = choice.letter;
    radio.autocomplete = 'off';
    radio.addEventListener('change', () => {
      selected = choice;
      check.disabled = false;
    });
    label.append(radio, choice.letter + '. ' + choice.text);
    choices.insertBefore(label, check);
  }

  function reveal(target, block = 'center') {
    target.focus({ preventScroll: true });
    target.scrollIntoView({ block, behavior: 'instant' });
  }

  function focusStep() {
    if (!result.hidden) reveal(find('h3'), 'start');
    else if (!choices.hidden) reveal(find('input:checked') || find('fieldset input'));
    else reveal(find('h2'), 'start');
  }

  root.addEventListener('toggle', () => {
    if (root.open) focusStep();
  });
  find('.transfer-return').addEventListener('click', () => {
    root.open = false;
    reveal(feedback, 'start');
  });
  input.addEventListener('input', () => {
    input.removeAttribute('aria-invalid');
    write('#transfer-error', '');
  });
  input.addEventListener('keydown', event => {
    if (event.key !== 'Enter' || event.isComposing) return;
    event.preventDefault();
    lock.click();
  });
  lock.addEventListener('click', () => {
    if (input.readOnly) return;
    if (!/^\d+$/.test(input.value)) {
      input.setAttribute('aria-invalid', 'true');
      write('#transfer-error', 'Введите число от нуля и выше. Используйте только цифры.');
      reveal(input);
      return;
    }
    prediction = input.value.replace(/^0+(?=\d)/, '');
    input.readOnly = true;
    lock.hidden = true;
    find('#transfer-hint').hidden = true;
    choices.hidden = false;
    focusStep();
  });
  check.addEventListener('click', () => {
    if (!selected || choices.hidden || !result.hidden) return;
    choices.disabled = true;
    check.hidden = true;
    const numberMatch = prediction === String(exercise.expected);
    const reasonMatch = selected.letter === exercise.correctLetter;
    write('.transfer-number-result', (numberMatch ? 'Прогноз совпал. ' : 'Прогноз не совпал. ')
      + `Ваш прогноз ${prediction} ${exercise.unit}, результат ${exercise.expected} ${exercise.unit}`);
    write('.transfer-reason-result', reasonMatch
      ? `Объяснение ${selected.letter} верно.`
      : `Объяснение ${selected.letter} не подходит. Правильный ответ ${exercise.correctLetter}.`);
    write('.transfer-explanation', exercise.explanation);
    write('.transfer-choice-reason', selected.reason);
    write('pre', exercise.example);
    result.hidden = false;
    focusStep();
  });
  feedback.append(root);
}
