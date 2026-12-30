import { apiGet } from '../core/api-client.js';
import { API } from '../core/constants.js';

// Фильтр занятия может охватывать несколько тем. Карта относится к самому вопросу.
export async function refreshTopicMap() {
  const brief = document.querySelector('[data-map-topic]');
  const topic = brief?.dataset.mapTopic;
  const map = brief?.querySelector('.topic-map');
  const summary = brief?.querySelector('.topic-brief-summary-count');
  if (!topic || !map || !summary) return;

  summary.textContent = 'Обновляем карту…';
  map.hidden = true;
  try {
    const data = await apiGet(API.TOPIC_MAP + '?topic=' + encodeURIComponent(topic));
    if (!brief.isConnected || brief.dataset.mapTopic !== topic) return;
    const cells = data.cells.map(state => {
      const cell = document.createElement('li');
      cell.className = 'topic-map-cell topic-map-cell--' + state.toLowerCase();
      return cell;
    });
    map.querySelector('.topic-map-grid').replaceChildren(...cells);
    map.querySelector('.topic-map-limit').hidden = !data.truncated;
    map.querySelectorAll('[data-map-count]').forEach(node => {
      const field = node.dataset.mapCount;
      node.textContent = field === 'shown' ? cells.length : data[field];
    });
    summary.textContent = brief.dataset.mapMetric === 'coverage'
      ? 'Охват ' + (data.total - data.fresh) + ' из ' + data.total
      : data.learned + ' из ' + data.total + ' освоено';
    map.hidden = false;
  } catch {
    if (brief.dataset.mapTopic === topic) summary.textContent = 'Карта не обновилась';
  }
}
