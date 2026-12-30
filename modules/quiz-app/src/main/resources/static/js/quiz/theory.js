const back = document.getElementById('return-to-feedback');
const fallback = document.getElementById('feedback-fallback');

// После переходов внутри вкладки браузер может запретить window.close().
if (back && fallback && window.history.length === 1) {
  fallback.hidden = true;
  back.hidden = false;
  back.addEventListener('click', () => {
    window.close();
    if (!window.closed) {
      back.hidden = true;
      fallback.hidden = false;
      fallback.focus();
    }
  });
}
