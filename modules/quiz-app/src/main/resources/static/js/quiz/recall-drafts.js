const STORAGE_KEY = 'recall-typed-answer';
const MAX_DRAFTS = 5;
const MAX_CHARS = 100000;

// Сервер выдаёт UUID занятия и позицию. Один questionId может повторяться в разных занятиях.
function interviewId(key) {
  return typeof key === 'string' && /^([0-9a-f]{8}(?:-[0-9a-f]{4}){3}-[0-9a-f]{12})-\d+$/.exec(key)?.[1];
}

function readDrafts() {
  const raw = sessionStorage.getItem(STORAGE_KEY);
  if (!raw) return [];
  let entries;
  try { entries = JSON.parse(raw); }
  catch { return []; }
  // Старый формат содержал только время начала и номер вопроса, без UUID занятия.
  if (!Array.isArray(entries)) return [];
  return entries.slice(0, MAX_DRAFTS).filter(entry => interviewId(entry?.key)
    && typeof entry.text === 'string' && entry.text.length <= MAX_CHARS);
}

export function readRecallDraft(key) {
  if (!interviewId(key)) return null;
  try { return readDrafts().find(entry => entry.key === key)?.text ?? ''; }
  catch { return null; }
}

export function saveRecallDraft(key, text) {
  const id = interviewId(key);
  if (!id || text.length > MAX_CHARS) return false;
  try {
    // На занятие нужна только текущая позиция. Иначе длинная серия ответов
    // вытеснит из вкладки ввод оставленного на паузе занятия.
    const drafts = readDrafts().filter(entry => interviewId(entry.key) !== id);
    if (text) drafts.unshift({ key, text });
    if (drafts.length) sessionStorage.setItem(STORAGE_KEY, JSON.stringify(drafts.slice(0, MAX_DRAFTS)));
    else sessionStorage.removeItem(STORAGE_KEY);
    return true;
  } catch {
    return false;
  }
}

function clearRecallDrafts() {
  try { sessionStorage.removeItem(STORAGE_KEY); }
  catch { /* Запрет хранилища не должен мешать выходу. */ }
}

export function initRecallDraftCleanup() {
  if (document.body.classList.contains('login-page')) clearRecallDrafts();
  for (const form of document.querySelectorAll('form[action$="/logout"]')) {
    form.addEventListener('submit', clearRecallDrafts);
  }
}
