import { setProgressValue } from '../core/dom.js';

export function updateSessionProgress(data) {
  const progressSpans = document.querySelectorAll('.session-progress');
  if (!progressSpans.length) return;
  if (!data?.session) {
    const fallbackIndex = progressSpans[0]?.dataset.field === 'index'
      ? Number.parseInt(progressSpans[0].textContent || '0', 10)
      : 0;
    const fallbackTotal = Array.from(progressSpans).find((span) => span.dataset.field === 'total');
    const totalValue = Number.parseInt(fallbackTotal?.textContent || '0', 10) || 0;
    const progressFill = document.querySelector('.session-progress-fill');
    if (progressFill && totalValue > 0) {
      setProgressValue(progressFill, (Math.max(0, fallbackIndex) * 100) / totalValue);
    }
    return;
  }

  const sessionInfo = data.session;
  const total = Number.isFinite(sessionInfo.total) ? sessionInfo.total : 0;
  const index = Number.isFinite(sessionInfo.index) ? sessionInfo.index : 0;
  const displayIndex = Math.min(total, index + 1);
  const correct = Number.isFinite(sessionInfo.correct) ? sessionInfo.correct : 0;
  const wrong = Number.isFinite(sessionInfo.wrong) ? sessionInfo.wrong : 0;

  progressSpans.forEach((span) => {
    if (span.dataset.field === 'index') span.textContent = String(displayIndex);
    if (span.dataset.field === 'total') span.textContent = String(total);
    if (span.dataset.field === 'correct') span.textContent = String(correct);
    if (span.dataset.field === 'wrong') span.textContent = String(wrong);
  });

  const progressTrack = document.querySelector('.session-progress-track');
  const progressFill = document.querySelector('.session-progress-fill');
  if (progressTrack) {
    progressTrack.setAttribute('aria-valuenow', String(displayIndex));
    progressTrack.setAttribute('aria-valuemax', String(total));
  }
  if (progressFill) {
    const width = total > 0 ? Math.min(100, (displayIndex * 100) / total) : 0;
    setProgressValue(progressFill, width);
  }
}
