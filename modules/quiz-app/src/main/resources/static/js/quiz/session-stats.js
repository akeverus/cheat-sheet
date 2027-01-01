// После записи index уже учитывает показанный вопрос. Ошибка может увеличить очередь.
export function updateSessionProgress({ session }) {
  const track = document.querySelector('progress.session-progress-track');
  if (!track || !session) return;
  const { index, total } = session;
  if (!Number.isInteger(index) || !Number.isInteger(total) || index < 1 || index > total) return;

  const rail = track.closest('.focus-session-rail');
  rail.querySelector('.session-progress').textContent = String(index);
  rail.querySelector('.session-total').textContent = '/' + total;
  track.max = total;
  track.value = index;
  track.setAttribute('aria-valuenow', String(index));
  track.setAttribute('aria-valuemax', String(total));
  track.setAttribute('aria-valuetext', `Отвечено ${index} из ${total}`);
}
