import { apiFetch, apiPostJson, parseApiError } from '../core/api-client.js';
import { API } from '../core/constants.js';
import { isSecondaryControl, isShortcutEventIgnored } from '../core/keyboard.js';
import { icon, escapeHtml } from '../core/dom.js';
import { sanitizeHtml } from '../content/sanitize.js';
import { renderDynamicContent } from '../content/dynamic-content.js';
import { enhanceScrollableTables } from '../content/table-scroll.js';
import { clearInlineAlert, setInlineAlert } from '../ui/alerts.js';
import { setPending, clearPending } from '../ui/pending.js';
import { initTablist } from '../ui/tablist.js';
import { attachNoteReminder } from './bookmarks.js';
import { comparePrediction } from './prediction-mode.js';
import { refreshTopicMap } from './topic-map.js';
import { updateSessionProgress } from './session-stats.js';

let interviewBound = false;

/**
 * Поля SubmitAnswerRequest и способ приведения типа. Список явный, а не
 * «всё что есть в форме»: в форме живут и `_csrf` (уходит заголовком
 * X-XSRF-TOKEN), и `weakTopics` — параметр выборки вопросов, которого в DTO
 * нет. Слепая сериализация FormData в JSON роняла бы привязку на них.
 */
const ANSWER_FIELD_TYPES = {
  questionId: 'number',
  optionId: 'number',
  questionRevisionId: 'number',
  confidence: 'number',
  preAnswerConfidence: 'boolean',
  responseTimeMs: 'number',
  important: 'boolean',
  onlyWrong: 'boolean',
  shuffle: 'boolean',
  ordered: 'boolean',
  topic: 'string',
  group: 'string',
  clientAttemptId: 'string',
  presentationId: 'string',
  openedContentBlockIds: 'string'
};

/** FormData формы ответа → JSON-тело для POST /api/answer. */
function formDataToAnswerPayload(formData) {
  const payload = {};
  Object.keys(ANSWER_FIELD_TYPES).forEach((field) => {
    const raw = formData.get(field);
    if (raw === null || raw === '') return;
    const value = String(raw);
    switch (ANSWER_FIELD_TYPES[field]) {
      case 'number': {
        const num = Number(value);
        if (Number.isFinite(num)) payload[field] = num;
        break;
      }
      case 'boolean':
        // Чекбокс присылает своё value только когда отмечен, поэтому само
        // присутствие поля уже значит true — кроме явного "false".
        payload[field] = value !== 'false' && value !== '0';
        break;
      default:
        payload[field] = value;
    }
  });
  return payload;
}

/** Think-time tracker: pauses while tab is hidden (Page Visibility). */
function createThinkTimeTracker() {
  let questionShownAt = (typeof performance !== 'undefined' && performance.now)
    ? performance.now()
    : Date.now();
  let pausedMs = 0;
  let pauseStartedAt = null;

  function nowMs() {
    return (typeof performance !== 'undefined' && performance.now)
      ? performance.now()
      : Date.now();
  }

  function pause() {
    if (pauseStartedAt === null) pauseStartedAt = nowMs();
  }

  function resume() {
    if (pauseStartedAt !== null) {
      pausedMs += nowMs() - pauseStartedAt;
      pauseStartedAt = null;
    }
  }

  function markQuestionShown() {
    questionShownAt = nowMs();
    pausedMs = 0;
    pauseStartedAt = document.hidden ? nowMs() : null;
  }

  function currentResponseTimeMs() {
    let activePause = 0;
    if (pauseStartedAt !== null) activePause = nowMs() - pauseStartedAt;
    const ms = Math.round(nowMs() - questionShownAt - pausedMs - activePause);
    if (!Number.isFinite(ms) || ms < 0) return 0;
    return Math.min(ms, 1_800_000);
  }

  document.addEventListener('visibilitychange', () => {
    if (document.hidden) pause();
    else resume();
  });

  return { markQuestionShown, currentResponseTimeMs };
}

export function initInterviewForm() {
  if (interviewBound) return;
  const form = document.getElementById('interview-form');
  const optionsContainer = document.getElementById('interview-options');
  const submitBtn = document.getElementById('interview-submit');
  const clearBtn = form?.querySelector('#clear-selection');
  const feedbackDiv = document.getElementById('result-feedback');
  const answerFlowHint = document.getElementById('answer-flow-hint');
  if (!form || !optionsContainer) return;
  interviewBound = true;

  const thinkTime = createThinkTimeTracker();
  thinkTime.markQuestionShown();

  const optionInputs = Array.from(form.querySelectorAll('input[name="optionId"]'));
  const skipBtn = form.querySelector('.skip-btn');
  const preAnswerConfidence = form.querySelector('.pre-answer-confidence');
  const trainingActions = form.querySelector('[data-ui-fragment="training-actions"]');
  let answered = false;
  let clientAttemptId = null;
  let clientAttemptQuestionId = null;

  // BFCache возвращает документ вместе с флагом native POST. Навигация уже
  // закончилась, поэтому её блокировка больше не должна запрещать отправку.
  window.addEventListener('pageshow', (event) => {
    if (event.persisted) delete form.dataset.skipSubmitted;
  });

  // #result-feedback НЕ live-регион (иначе SR зачитывает весь ~2900-симв. разбор атомарно).
  // Краткий вердикт анонсируется через #result-announce; сюда переносится focus (см. ниже).
  const announceEl = document.getElementById('result-announce');

  // Варианты на время проверки — именно НЕДОСТУПНЫ, а не «заняты»: работа идёт
  // на кнопке, и она же её показывает (setPending). До iter-84 сюда вешался ещё
  // и `aria-busy` на форму — второй ключ того же состояния, ничего не менявший
  // ни на экране, ни в озвучке.
  function setInteractionBusy(busy) {
    const disabled = busy || answered;
    optionsContainer.setAttribute('aria-disabled', disabled ? 'true' : 'false');
    optionInputs.forEach((input) => { input.disabled = disabled; });
    if (skipBtn) skipBtn.disabled = disabled;
    if (clearBtn) clearBtn.disabled = disabled;
    if (preAnswerConfidence) preAnswerConfidence.disabled = disabled;
  }

  function currentClientAttemptId() {
    const qid = (form.querySelector('input[name="questionId"]') || {}).value || '';
    if (clientAttemptId === null || clientAttemptQuestionId !== qid) {
      clientAttemptId = (window.crypto?.randomUUID)
        ? crypto.randomUUID()
        : 'ca-' + qid + '-' + Date.now().toString(36) + Math.floor(Math.random() * 1e9).toString(36);
      clientAttemptQuestionId = qid;
    }
    return clientAttemptId;
  }

  function updateSubmitAvailability() {
    if (answered) return;
    const selected = form.querySelector('input[name="optionId"]:checked');
    if (clearBtn) clearBtn.hidden = !selected;
    if (submitBtn) {
      const armed = !!selected;
      submitBtn.disabled = !armed;
      submitBtn.classList.toggle('is-disabled', !armed);
      submitBtn.classList.toggle('is-armed', armed);
      submitBtn.textContent = armed ? 'Проверить ответ ' + optionLetter(Number(selected.value)) : 'Проверить ответ';
    }
  }

  function clearSelection() {
    const selected = optionInputs.find(input => input.checked);
    if (!selected || selected.disabled || answered) return;
    selected.checked = false;
    selected.dispatchEvent(new Event('change', { bubbles: true }));
    selected.focus({ preventScroll: true });
    selected.closest('label')?.scrollIntoView({ block: 'nearest' });
  }
  clearBtn?.addEventListener('click', clearSelection);

  function selectOptionByIndex(index) {
    const target = optionInputs[index];
    if (!target || target.disabled) return false;
    target.checked = true;
    /* Скрытый radio занимает 1px у верхнего края label: нативный focus-scroll
       показывал только этот пиксель, оставляя выбранный длинный вариант целиком
       под сгибом/mobile-nav. Фокусируем без промежуточного скачка и прокручиваем
       реальную тач-/визуальную цель с её scroll-margin. */
    target.focus({ preventScroll: true });
    const label = target.closest('label');
    if (label) {
      // При крупном тексте подсказки под кнопкой переносятся на несколько строк.
      if (trainingActions) {
        optionsContainer.style.setProperty('--actions-height', trainingActions.offsetHeight + 'px');
      }
      // При возврате вверх к длинному ответу nearest может показать только его конец.
      const style = getComputedStyle(label);
      const height = label.offsetHeight + parseFloat(style.scrollMarginTop) + parseFloat(style.scrollMarginBottom);
      label.scrollIntoView({ block: height >= window.innerHeight ? 'start' : 'nearest', inline: 'nearest' });
    }
    target.dispatchEvent(new Event('change', { bubbles: true }));
    updateSubmitAvailability();
    return true;
  }

  updateSubmitAvailability();

  optionInputs.forEach((input) => {
    input.addEventListener('change', updateSubmitAvailability);
  });

  if (submitBtn) {
    submitBtn.setAttribute('title', `Клавиши 1–${Math.min(optionInputs.length, 9)} — выбор, Enter — ответить`);
  }

  document.addEventListener('keydown', (event) => {
    if (isShortcutEventIgnored(event)) return;
    if (document.querySelector('.kbd-help-overlay:not(.hidden)')) return;
    if (answered) return;
    if (isSecondaryControl(event.target, optionsContainer)) return;
    if (event.target?.type === 'radio' && event.key === 'Enter') {
      event.preventDefault();
      form.dispatchEvent(new Event('submit', { cancelable: true }));
      return;
    }
    const key = event.key;
    /* A11Y-02 (REF-021): стрелки с фокуса внутри скролл-региона (код-листинг,
       диаграмма, таблица — рецепт REF-007 «переполнен → фокусируем») остаются
       браузерным скроллом. Без этого ArrowDown с код-региона ВЫБИРАЛ вариант
       и угонял фокус — чтение кода с клавиатуры меняло ответ на экзамене. */
    if ((key === 'ArrowDown' || key === 'ArrowUp')
        && event.target instanceof Element
        && event.target.closest('.code-viewport, .diagram-viewport, .table-scroll, pre[tabindex], .is-scrollable')) {
      return;
    }
    if (key === 'ArrowDown' || key === 'ArrowUp') {
      event.preventDefault();
      const currentIndex = optionInputs.findIndex((input) => input.checked);
      if (currentIndex === -1) { selectOptionByIndex(0); return; }
      const delta = key === 'ArrowDown' ? 1 : -1;
      selectOptionByIndex((currentIndex + delta + optionInputs.length) % optionInputs.length);
      return;
    }
    if (key === 'Escape') {
      if (optionInputs.some(input => input.checked)) {
        event.preventDefault();
        clearSelection();
      }
      return;
    }
    if (key >= '1' && key <= '9') {
      // Работают со всей страницы (кроме текстовых полей — гейт выше), чтобы
      // не требовать автофокус первого radio при load (он ломал skip-link / Tab).
      const index = parseInt(key, 10) - 1;
      if (selectOptionByIndex(index)) event.preventDefault();
    }
    if (key === 'Enter') {
      event.preventDefault();
      form.dispatchEvent(new Event('submit', { cancelable: true }));
    }
  });

  // Не автофокусируем первый radio при загрузке: иначе первый Tab уходит
  // mid-page (дальше по форме → «Сообщить о проблеме»), а skip-link обходится.
  // Выбор 1–9 / стрелки остаётся; фокус ставит selectOptionByIndex по действию.

  // Формулировку вердикта здесь больше не собирают: её присылает сервер
  // (`verdictText`, общий AnswerCopy). Раньше строку строили дважды — тут и в
  // Java для no-JS-страницы, — и редакции разъезжались.
  function buildVerdictLine(data) {
    const name = data.correct ? 'circle-check' : 'circle-x';
    const tone = data.correct ? 'ui-icon-success' : 'ui-icon-error';
    return icon(name, 'ui-icon-lead ' + tone)
      + `<span>${escapeHtml(data.verdictText || '')}</span>`;
  }

  function buildXpBadge(data) {
    const xp = Number(data.xpAwarded || 0);
    if (!(xp > 0)) return '';
    return `<span class="result-xp" aria-label="Начислено ${xp} XP">+${xp} XP</span>`;
  }

  function buildNextReviewLine(data) {
    // Срок тоже приходит готовым (`nextReviewText`): склонение «день/дня/дней» и
    // подмена «через 1 день» на «завтра» — один раз в AnswerCopy, а не по разу
    // на каждом рендерере.
    const when = escapeHtml(data.nextReviewText || '—');
    return `<p class="next-review">`
      + `<span class="next-review-eyebrow">Следующее повторение:</span> `
      + `<span class="next-review-when">${when}</span></p>`
      + `<p class="review-policy muted tiny">`
      + `Интервальные повторения: верный ответ отодвигает карточку, ошибка возвращает её раньше.`
      + `</p>`;
  }

  function optionLetter(id) {
    const index = optionInputs.findIndex(input => Number(input.value) === id);
    return index >= 0 ? String.fromCharCode(65 + index) : '';
  }

  function buildDistractorPanel(data) {
    let rows = '';
    for (const oe of data.optionExplanations || []) {
      if (oe.id === data.correctOptionId || !oe.explanationHtml?.trim()) continue;
      const mine = oe.id === data.selectedOptionId;
      const letter = optionLetter(oe.id);
      rows += `<div class="distractor-row${mine ? ' distractor-row-mine' : ''}" id="reason-${letter}">`
        + `<strong class="distractor-letter">${mine ? 'Твой выбор ' : ''}${letter}. Неверно.</strong> `
        + `<div class="distractor-reason markdown-content">${sanitizeHtml(oe.explanationHtml)}</div>`
        + `</div>`;
    }
    if (!rows) return '';
    return `<div class="explanation-panel distractor-panel">`
      + `<span class="explanation-eyebrow">Почему другие варианты не подходят</span>`
      + `<div class="distractor-list">${rows}</div>`
      + `</div>`;
  }

  function choiceReason(data) {
    const option = data.optionExplanations?.find(item => item.id === data.selectedOptionId);
    if (!option?.explanationHtml) return '';
    const fragment = document.createElement('template');
    fragment.innerHTML = sanitizeHtml(option.explanationHtml);
    const first = fragment.content.firstElementChild;
    if (first?.tagName !== 'P') return '';
    const reason = first.textContent.trim().replace(/^(?:Развёрнутое объяснение|Что на самом деле)[.]\s*/, '');
    if (!reason) return '';
    const label = data.correct ? 'Почему верно' : 'Почему вариант ' + optionLetter(option.id) + ' не подходит';
    return `<div class="feedback-insight"><strong>${label}</strong><p>${escapeHtml(reason)}</p></div>`;
  }

  function renderFeedbackHtml(data, replayNote, questionId) {
    const isCorrect = data.correct;
    const leadHtml = sanitizeHtml(data.answerLeadHtml || '');
    const restHtml = sanitizeHtml(data.answerRestHtml || '');
    const hasLead = leadHtml.trim().length > 0;
    const fullHtml = sanitizeHtml(data.answerHtml || '');
    const correct = data.optionExplanations?.find(option => option.id === data.correctOptionId);
    const reason = sanitizeHtml(correct?.explanationHtml || '').trim();
    const letter = optionLetter(data.correctOptionId);
    const theory = hasLead ? leadHtml : fullHtml;
    const theoryUrl = '/theory?questionId=' + encodeURIComponent(questionId);
    const explanationPanel = (reason || theory.trim())
      ? `<div class="explanation-panel">`
        + `<span class="explanation-eyebrow">Почему это так?</span>`
        + (reason ? `<div id="reason-${letter}" class="correct-reason answer markdown-content">`
          + `<strong>Правильный ответ ${letter}.</strong>${reason}</div>` : '')
        + (theory.trim() ? `<div class="result-lead answer markdown-content">${theory}</div>` : '')
        + `</div>`
      : '';
    const additionalPanel = (hasLead && restHtml.trim())
      ? `<details class="explanation-panel additional-panel">`
        + `<summary class="explanation-eyebrow">Подробнее</summary>`
        + `<div class="answer markdown-content">${restHtml}</div>`
        + `</details>`
      : '';

    // РАЗБОР — ВКЛАДКИ, А НЕ ЛЕНТА В ТРИ ЭКРАНА.
    //
    // Замер до правки (Chromium, экзамен с кодом): документ после ответа рос с 1205 до
    // 3369 на 1440×900 и с 2146 до 5278 на 390×844, то есть в 2.5–2.8 раза. Три четверти
    // прироста давала одна панель — разбор неверных вариантов (1499px из 1955).
    //
    // Вердикт и мета остаются ВНЕ вкладок: это результат, он нужен всегда. Переключаются
    // объяснения — почему верно, почему остальные нет, что почитать рядом. Панель без
    // содержимого не создаётся, и если панель осталась одна, переключателя нет вовсе:
    // вкладка, у которой нет соседей, — это заголовок, притворяющийся управлением.
    const panels = [];
    if (explanationPanel || additionalPanel) {
      panels.push({ id: 'why', label: 'Почему это так', html: explanationPanel + additionalPanel });
    }
    const distractors = buildDistractorPanel(data);
    if (distractors) {
      panels.push({ id: 'others', label: 'Другие варианты', html: distractors });
    }
    const related = buildRelatedPanel(data);
    if (related) {
      panels.push({ id: 'related', label: 'Похожие вопросы', html: related });
    }

    const tablist = panels.length > 1
      ? `<div class="section-tabs feedback-tabs" role="tablist" id="feedback-tablist" aria-label="Разбор ответа">`
        + panels.map((panel, i) => `<button type="button" class="section-tab" role="tab"`
            + ` id="feedback-tab-${panel.id}" aria-controls="feedback-panel-${panel.id}"`
            + ` aria-selected="${i === 0}" tabindex="${i === 0 ? 0 : -1}">${panel.label}</button>`).join('')
        + `</div>`
      : '';
    const panelsHtml = panels.map((panel, i) => `<div class="feedback-panel${i === 0 ? ' is-active' : ''}"`
      + ` id="feedback-panel-${panel.id}"`
      + (panels.length > 1 ? ` role="tabpanel" tabindex="0" aria-labelledby="feedback-tab-${panel.id}"` : '') + '>'
      + panel.html + `</div>`).join('');

    // Короткая причина относится к сохранённому выбору. Полный разбор остаётся
    // во вкладках, чтобы следующее действие было доступно без обхода всех ссылок.
    feedbackDiv.innerHTML = `
      <div class="feedback-verdict result-banner ${isCorrect ? 'result-correct' : 'result-wrong'}">
        <strong class="result-verdict">${buildVerdictLine(data)}</strong>
        ${replayNote ? `<p class="result-replay-note">${replayNote}</p>` : ''}
      </div>
      ${choiceReason(data)}
      <div class="feedback-meta">
        ${buildXpBadge(data)}
        ${buildNextReviewLine(data)}
      </div>
      <div class="feedback-controls" id="feedback-controls"></div>
      ${tablist}
      ${panelsHtml}
      ${explanationPanel ? `<a href="${theoryUrl}" target="_blank" rel="noopener noreferrer">Читать теорию в новой вкладке</a>` : ''}
    `;
    feedbackDiv.querySelectorAll('a[href^="/theory?"]').forEach(link => {
      link.setAttribute('href', link.getAttribute('href').replace('/theory?', '/theory?from=feedback&'));
    });
    if (panels.length > 1) {
      initTablist(document.getElementById('feedback-tablist'), {
        // До открытия вкладки у скрытых таблиц и листингов нулевая ширина.
        onActivate() {
          enhanceScrollableTables(feedbackDiv.querySelector('.feedback-panel.is-active'));
        },
      });
    }
    feedbackDiv.classList.remove('hidden');
    renderDynamicContent(feedbackDiv);
    // WCAG 4.1.3: лаконичный статус — только строка вердикта, а не весь разбор.
    if (announceEl) {
      announceEl.textContent = [replayNote, data.verdictText].filter(Boolean).join(' ');
    }
  }

  function applyOptionStyles(data) {
    const labels = optionsContainer.querySelectorAll('label[data-option-id]');
    optionInputs.forEach((input) => {
      input.checked = Number(input.value) === data.selectedOptionId;
      input.disabled = true;
    });
    // «Выбери один вариант» над списком, в котором уже ничего не выбрать, —
    // инструкция к действию, которое кончилось. Снимаем вместе с блокировкой
    // радиокнопок: с этого момента список читается как разбор, а не как форма.
    optionsContainer.removeAttribute('aria-describedby');
    document.getElementById('options-flow-hint')?.remove();
    labels.forEach((label) => {
      const optionId = parseInt(label.getAttribute('data-option-id'), 10);
      const input = label.querySelector('input');
      const letter = optionLetter(optionId);
      const reasonId = 'reason-' + letter;
      if (document.getElementById(reasonId)) input.setAttribute('aria-details', reasonId);
      let statusLabelText = '';
      if (optionId === data.correctOptionId) {
        label.classList.add('option-correct');
        statusLabelText = 'Правильный ответ';
      } else if (optionId === data.selectedOptionId) {
        label.classList.add('option-wrong');
        // Без «(ошибка)»: вариант уже в красной рамке, а вердикт над списком
        // сказал, что ответ неверный. Формулировка ровно та же, что печатает
        // сервер на result.html — один компонент, один текст.
        statusLabelText = 'Твой выбор';
      } else {
        // Нейтральный вариант: приглушаем визуально, но БЕЗ метки-чипа —
        // зеркалим канон server-шаблона result.html (UX-13: «опции = только
        // марка состояния»). Три чипа «Не выбран» на каждый отвеченный вопрос
        // = шум; значимы лишь «Правильный ответ» и «Твой выбор». option-dimmed
        // достаточно как affordance «это не ответ и ты его не выбирал».
        label.classList.add('option-dimmed');
      }
      if (statusLabelText) {
        const optionText = label.querySelector('span')?.textContent?.trim() || '';
        input.setAttribute('aria-label', `${statusLabelText} ${letter}. ${optionText}`);
        const statusLabel = document.createElement('span');
        // Ветки ровно две: чип ставится только когда statusLabelText непуст, а он
        // непуст только для верного и для выбранного. Третьей марки («не выбран»)
        // здесь быть не может — нейтральный вариант уходит в option-dimmed выше.
        statusLabel.className = 'option-status-label ' + (optionId === data.correctOptionId
          ? 'option-status-correct'
          : 'option-status-selected');
        statusLabel.textContent = statusLabelText;
        label.appendChild(statusLabel);
      }
    });
    if (optionsContainer.querySelector('.option-wrong') && optionsContainer.querySelector('.option-correct')) {
      // Сохраняем исходные буквы и связи с пояснениями, не создавая второй список.
      optionsContainer.classList.add('answer-comparison');
      feedbackDiv.querySelector('.feedback-controls').after(optionsContainer);
    }
  }

  /**
   * Похожие вопросы. Раньше они лежали за отдельной кнопкой «Похожие вопросы» и
   * дописывались в зону #extra-analysis-content ПОД разбором — то есть под лентой в
   * полторы тысячи пикселей, куда доскроллить успевали немногие. Теперь это третья
   * вкладка разбора: то же содержимое, но в одном переключателе с остальными
   * объяснениями, без второй кнопки и второй зоны.
   */
  function buildRelatedPanel(data) {
    if (!data.relatedQuestions?.length) return '';
    const currentGroup = form.querySelector('input[name="group"]')?.value || '';
    const currentOrdered = form.querySelector('input[name="ordered"]')?.value || 'true';
    const currentImportant = form.querySelector('input[name="important"]')?.value === 'true';
    const currentOnlyWrong = form.querySelector('input[name="onlyWrong"]')?.value === 'true';
    const currentShuffle = form.querySelector('input[name="shuffle"]')?.value === 'true';
    const currentWeakTopics = form.querySelector('input[name="weakTopics"]')?.value === 'true';

    let relatedHtml = '<h2 class="related-questions-title">' + icon('link', 'ui-icon-lead') + 'Похожие вопросы для закрепления:</h2>';
    relatedHtml += '<div class="related-questions-list" role="list">';
    data.relatedQuestions.forEach((rq) => {
      relatedHtml += '<div role="listitem"><a class="related-question-item" href="/practice?topic=' + encodeURIComponent(rq.topic)
        + '&questionId=' + encodeURIComponent(rq.id)
        + '&group=' + encodeURIComponent(currentGroup)
        + '&ordered=' + encodeURIComponent(currentOrdered)
        + (currentImportant ? '&important=true' : '')
        + (currentOnlyWrong ? '&onlyWrong=true' : '')
        + (currentShuffle ? '&shuffle=true' : '')
        + (currentWeakTopics ? '&weakTopics=true' : '')
        + '">' + escapeHtml(rq.text) + '</a></div>';
    });
    relatedHtml += '</div>';
    return '<div class="related-questions">' + relatedHtml + '</div>';
  }

  function attachConfidenceButtons(data) {
    if (!data.correct) return;
    const confidenceDiv = document.createElement('div');
    confidenceDiv.className = 'confidence-buttons';
    confidenceDiv.setAttribute('role', 'group');
    confidenceDiv.setAttribute('aria-labelledby', 'confidence-label');
    confidenceDiv.setAttribute('aria-live', 'polite');
    confidenceDiv.innerHTML = `
      <span class="confidence-label" id="confidence-label">Насколько ты уверен по этому вопросу?</span>
      <button type="button" class="confidence-btn confidence-guess" data-grade="3" aria-pressed="false" aria-label="Уровень уверенности: угадал">Угадал</button>
      <button type="button" class="confidence-btn confidence-hard" data-grade="4" aria-pressed="false" aria-label="Уровень уверенности: с трудом">С трудом</button>
      <button type="button" class="confidence-btn confidence-sure" data-grade="5" aria-pressed="false" aria-label="Уровень уверенности: знал точно">Знал точно</button>
    `;
    // Уверенность спрашивают о ТОЛЬКО ЧТО прошедшем ответе — её место рядом с
    // вердиктом, до разбора, а не после него.
    (document.getElementById('feedback-controls') || feedbackDiv).appendChild(confidenceDiv);

    let confidenceSubmitted = false;
    const questionId = (form.querySelector('input[name="questionId"]') || {}).value || '';
    const confidenceBtns = confidenceDiv.querySelectorAll('.confidence-btn');
    confidenceBtns.forEach((btn) => {
      btn.addEventListener('click', async () => {
        if (confidenceSubmitted) return;
        confidenceSubmitted = true;
        confidenceBtns.forEach((b) => { b.disabled = true; });
        const grade = btn.getAttribute('data-grade');
        try {
          const confidenceResp = await apiFetch(
            API.CONFIDENCE + '?questionId=' + encodeURIComponent(questionId)
              + '&grade=' + encodeURIComponent(grade),
            { method: 'POST' }
          );
          if (!confidenceResp.ok) throw await parseApiError(confidenceResp);
          clearInlineAlert();
        } catch (err) {
          console.error('Confidence update failed:', err);
          confidenceSubmitted = false;
          confidenceBtns.forEach((b) => { b.disabled = false; });
          setInlineAlert('Не удалось сохранить уверенность. Попробуй ещё раз.');
          return;
        }
        confidenceBtns.forEach((b) => {
          b.classList.remove('selected');
          b.setAttribute('aria-pressed', 'false');
          b.disabled = true;
        });
        btn.classList.add('selected');
        btn.setAttribute('aria-pressed', 'true');
      });
    });
  }

  function buildNextQuestionHref(excludeQuestionId) {
    const params = new URLSearchParams();
    const bind = (name) => {
      const input = form.querySelector(`input[name="${name}"]`);
      if (input?.value) params.set(name, input.value);
    };
    bind('topic');
    bind('group');
    bind('ordered');
    ['important', 'onlyWrong', 'shuffle', 'weakTopics'].forEach((name) => {
      const input = form.querySelector(`input[name="${name}"]`);
      if (input?.value === 'true') params.set(name, 'true');
    });
    if (excludeQuestionId) params.set('excludeQuestionId', String(excludeQuestionId));
    const query = params.toString();
    // Stay on /review surface when answering in mistake-review mode.
    const base = location.pathname.startsWith('/review') ? '/review' : '/practice';
    return query ? base + '?' + query : base;
  }

  function showResult(data, submittedId) {
    const questionId = (form.querySelector('input[name="questionId"]') || {}).value || '';
    const replayNote = submittedId !== data.selectedOptionId
      ? `Восстановлен ответ ${optionLetter(data.selectedOptionId)}. Последний выбор ${optionLetter(submittedId)} не оценивался.`
      : '';
    submitBtn.classList.add('hidden');
    const deferred = typeof data.finished === 'boolean';
    if (deferred) {
      const receipt = 'Ответ принят. Разбор откроется в итогах экзамена.';
      feedbackDiv.innerHTML = '<strong class="result-verdict"></strong><div id="feedback-controls" class="feedback-controls"></div>';
      feedbackDiv.querySelector('strong').textContent = [replayNote, receipt].filter(Boolean).join(' ');
      feedbackDiv.classList.remove('hidden');
      if (announceEl) announceEl.textContent = '';
      optionInputs.forEach(input => { input.checked = Number(input.value) === data.selectedOptionId; });
    } else {
      renderFeedbackHtml(data, replayNote, questionId);
      applyOptionStyles(data);
      comparePrediction(feedbackDiv, data.correctOptionId);
      updateSessionProgress(data);
      refreshTopicMap();
      attachConfidenceButtons(data);
    }
    if (data.practiceLink?.startsWith('/learning/')) {
      const practice = document.createElement('a');
      practice.href = data.practiceLink;
      practice.className = 'btn secondary-btn';
      practice.textContent = 'К практике навыка';
      const reason = document.createElement('p');
      reason.className = 'muted';
      reason.textContent = data.correct
        ? 'Проверь, сохранится ли вывод, если изменить одно условие.'
        : 'Сверь правило с разбором и попробуй снова при другом условии.';
      feedbackDiv.append(reason, practice);
    }
    if (preAnswerConfidence) preAnswerConfidence.hidden = true;
    if (answerFlowHint && !deferred) answerFlowHint.classList.remove('hidden');

    const nextLink = document.getElementById('next-question');
    let nextAction = nextLink;
    if (data.finished || data.session?.finished) {
      // Завершение отправляет существующую форму с CSRF и подтверждением.
      nextAction = document.createElement('button');
      nextAction.type = 'submit';
      nextAction.id = nextLink.id;
      nextAction.className = nextLink.className;
      nextAction.setAttribute('form', 'finish-session');
      nextAction.textContent = 'Итоги сессии';
      nextLink.replaceWith(nextAction);
    } else {
      nextLink.href = deferred || data.session
        ? '/practice?excludeQuestionId=' + encodeURIComponent(questionId)
        : buildNextQuestionHref(questionId);
      nextLink.onkeydown = (event) => {
        if (event.key === ' ') {
          event.preventDefault();
          nextLink.click();
        }
      };
    }
    nextAction.classList.remove('hidden');

    // «Следующий вопрос» переезжает в слот управления сразу под вердиктом и мета.
    // Прежде он дописывался в конец пост-ответной зоны, то есть ПОСЛЕ всего
    // разбора; откат к прежнему месту — только если слота почему-то нет.
    const controlsSlot = document.getElementById('feedback-controls');
    attachNoteReminder(controlsSlot);
    const postAnswerZone = controlsSlot
      || document.querySelector('[data-ui-fragment="post-answer-controls"]');
    if (postAnswerZone && nextAction.parentElement !== postAnswerZone) {
      postAnswerZone.appendChild(nextAction);
      const retry = document.getElementById('practice-retry');
      if (retry && !deferred && !data.session) postAnswerZone.appendChild(retry.content.cloneNode(true));
      if (trainingActions) trainingActions.classList.add('is-answered');
    }
    if (controlsSlot && feedbackDiv.querySelector('.feedback-panel')) {
      const links = document.createElement('div');
      links.className = 'feedback-links';
      const back = document.createElement('a');
      back.href = '#next-question';
      back.className = 'feedback-return';
      back.textContent = '↑ К продолжению';
      links.append(back);
      const question = document.getElementById('focus-question');
      if (question) {
        const reread = document.createElement('a');
        reread.href = '#focus-question';
        reread.textContent = '↑ К условию';
        links.append(reread);
        question.tabIndex = -1;
        const review = document.createElement('a');
        review.href = '#result-feedback';
        review.className = 'question-to-feedback';
        review.textContent = '↓ К разбору ответа';
        question.after(review);
      }
      feedbackDiv.append(links);
    }
    setInteractionBusy(false);
    // ПРОКРУТКА ЦЕЛИТСЯ В ВЕРХ РАЗБОРА, А НЕ «КУДА ПОЛУЧИТСЯ». Раньше её делал сам
    // `focus()`, и точка остановки зависела от движка и высоты панели: замер WebKit
    // 390×844 на длинном вопросе (документ 4296) показал прокрутку на 2241 при
    // вердикте на 1805 — экран уезжал НИЖЕ вердикта, а вместе с ним и «Следующий
    // вопрос», который теперь стоит сразу под ним. Фокус ставим без прокрутки, а
    // прокрутку задаём явно: верх приёмника к верху экрана.
    feedbackDiv.setAttribute('tabindex', '-1');
    feedbackDiv.focus({ preventScroll: true });
    // Плавная прокрутка в WebKit может догнать следующий Tab и скрыть ссылку в разборе.
    feedbackDiv.scrollIntoView({ block: 'start', behavior: 'instant' });
  }

  function isSkipSubmit(event) {
    const submitter = event.submitter;
    if (!(submitter instanceof HTMLElement)) return false;
    const action = (submitter.getAttribute('formaction') || submitter.formAction || '').toString();
    return /\/skip(?:\?|$)/.test(action);
  }

  function showAnswerFailure(message) {
    answered = false;
    clearPending(submitBtn, '');
    setInteractionBusy(false);
    updateSubmitAvailability();
    thinkTime.markQuestionShown();

    if (document.activeElement === document.body) submitBtn.focus({ preventScroll: true });
    const alert = setInlineAlert(message, 'error', { scroll: false });
    if (alert?.id) submitBtn.setAttribute('aria-describedby', alert.id);
    // За время запроса ученик мог перейти по Tab. Оставляем в поле зрения его действие.
    const active = document.activeElement;
    active.scrollIntoView({ block: active === submitBtn ? 'center' : 'nearest', inline: 'nearest' });
  }

  async function handleSubmit(event) {
    // Ответ и «Не знаю» завершают один вопрос: пока один исход отправляется
    // или уже принят, другой submit не должен запускать конкурирующий POST.
    if (answered || form.dataset.skipSubmitted === '1') {
      event.preventDefault();
      return;
    }

    // Skip uses formaction=/skip — let the browser POST (no option required).
    if (isSkipSubmit(event)) {
      form.dataset.skipSubmitted = '1';
      return;
    }

    event.preventDefault();

    const selected = form.querySelector('input[name="optionId"]:checked');
    if (!selected) {
      setInlineAlert('Сначала выбери один вариант ответа.');
      if (optionInputs[0]) optionInputs[0].focus();
      return;
    }

    // Capture the checked radio before disabling the controls: disabled fields
    // are deliberately omitted by FormData.
    const formData = new FormData(form);
    answered = true;
    submitBtn.removeAttribute('aria-describedby');
    setPending(submitBtn, 'Проверяю…');
    if (optionsContainer.contains(document.activeElement)) submitBtn.focus({ preventScroll: true });
    setInteractionBusy(true);
    clearInlineAlert();

    const presentationId = formData.get('presentationId');
    formData.set('clientAttemptId', currentClientAttemptId());
    formData.set('responseTimeMs', String(thinkTime.currentResponseTimeMs()));

    // При потере ответа обновление страницы только читает журнал, даже если
    // пользователь перезагрузил вкладку до завершения запроса.
    if (presentationId) {
      try {
        const url = new URL(window.location.href);
        url.searchParams.set('submitted', presentationId);
        url.searchParams.set('questionId', formData.get('questionId'));
        window.history.replaceState(window.history.state, '', url);
      } catch {
        // Ограничения History API не должны блокировать отправку формы.
      }
    }

    try {
      const response = await apiPostJson(API.ANSWER, formDataToAnswerPayload(formData));

      if (!response.ok) {
        const conflict = response.status === 409 ? await parseApiError(response) : null;
        showAnswerFailure(conflict
          ? conflict.detail || 'Не удалось восстановить попытку. Обнови страницу и повтори действие.'
          : 'Не удалось проверить ответ. Выбранный вариант сохранён. Повтори отправку.');
        return;
      }

      const data = await response.json();
      // Вердикт объявляет #result-announce — регион ожидания замолкает.
      clearPending(submitBtn, '');
      showResult(data, Number(formData.get('optionId')));
    } catch (err) {
      console.error('AJAX answer failed:', err);
      showAnswerFailure('Сервер недоступен. Проверь соединение и повтори отправку.');
    }
  }

  form.addEventListener('submit', handleSubmit);
}
