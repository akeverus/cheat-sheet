import { initCodeToolbar, initCopyCode } from '../../modules/quiz-app/src/main/resources/static/js/ui/code-toolbar.js';
import { highlightPageCodeBlocks } from '../../modules/quiz-app/src/main/resources/static/js/content/highlight.js';

const ordinary = document.querySelector('#ordinary');
const reveal = document.querySelector('#reveal');
const form = document.querySelector('form');
const result = document.querySelector('section');
const next = document.querySelector('#next');
const heading = document.querySelector('h1');
let second = false;
let attempts = 0;

function updateProgress() {
  document.querySelector('#progress').textContent = `Задача ${second ? 2 : 1} из 2 · Попыток: ${attempts}`;
}

function setMode() {
  heading.textContent = ordinary.checked ? 'Выбери результат' : 'Сначала предскажи результат';
  reveal.hidden = ordinary.checked;
  form.hidden = !ordinary.checked;
}

function showTask() {
  form.reset();
  form.querySelector('fieldset').disabled = false;
  form.querySelector('button').disabled = true;
  ordinary.disabled = false;
  result.hidden = true;
  result.querySelector('details').open = false;
  setMode();
  updateProgress();
  document.querySelector('#task').textContent = second
    ? 'Добавили только worker.join(). Какие результаты теперь возможны? Объясни себе, что изменилось.'
    : 'Основной поток запускает рабочий и проверяет флаг один раз. Что может напечатать программа?';
  const source = `from threading import Event, Thread

ready = Event()

def publish():
\tready.set()

worker = Thread(target=publish)
worker.start()
${second ? 'worker.join()\n' : ''}print("<A & B>" if ready.is_set() else "[[0]]")`;
  for (const code of document.querySelectorAll('pre code')) {
    code.textContent = source;
    delete code.dataset.highlighted;
  }
  highlightPageCodeBlocks();
}

ordinary.onchange = () => {
  form.reset();
  form.querySelector('button').disabled = true;
  setMode();
};
reveal.onclick = () => {
  reveal.hidden = true;
  form.hidden = false;
  form.querySelector('input').focus();
};
form.onchange = () => { form.querySelector('button').disabled = false; };
form.onsubmit = event => {
  event.preventDefault();
  const answer = new FormData(form).get('answer');
  if (!answer || form.hidden || !result.hidden) return;
  attempts++;
  updateProgress();
  ordinary.disabled = true;
  form.querySelector('fieldset').disabled = true;
  form.querySelector('button').disabled = true;
  result.hidden = false;
  const title = result.querySelector('h2');
  title.textContent = answer === (second ? 'after' : 'both') ? 'Верно' : 'Попробуем разобраться';
  document.querySelector('#reason').textContent = second
    ? 'Теперь возможен только <A & B>. В первом примере проверка могла опередить set(). Здесь join() ждёт завершения worker, а значит, к проверке флаг уже установлен.'
    : 'Возможна любая из двух строк. Если проверка опередит set(), увидим [[0]]. Если рабочий поток успеет установить флаг, увидим <A & B>. Вызов start() не гарантирует порядок этих действий.';
  next.textContent = second ? 'Пройти ещё раз' : 'Изменить одно условие';
  title.focus();
};
next.onclick = () => {
  if (second) attempts = 0;
  second = !second;
  showTask();
  heading.focus();
};

showTask();
initCodeToolbar();
initCopyCode();
