package com.cheatsheet.quiz.persistence;

import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.Difficulty;
import com.cheatsheet.quiz.domain.QuestionType;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Репозиторий для работы с таблицей {@code questions}.
 *
 * <p>Предоставляет CRUD-операции и специализированные запросы для:</p>
 * <ul>
 *   <li>выборки вопросов по фильтрам (тема, важность, ошибки);</li>
 *   <li>выборки вопросов для сессий (with review_state JOIN);</li>
 *   <li>получения случайных ответов для fallback-генерации вариантов.</li>
 * </ul>
 *
 * @see Question
 * @see InterviewFilterSql
 */
@Repository
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class QuestionRepository {

    /** Стандартный набор столбцов для SELECT (с алиасом {@code q}). */
    static final String QUESTION_COLUMNS =
            "q.id, q.slug, q.source_slug, q.file_path, q.topic, q.question_text, q.answer_markdown, q.is_important, q.source_hash, " +
                    "q.question_type, q.code_snippet, q.diagram_mermaid, q.takeaway, q.difficulty, " +
                    "q.short_explanation, q.detailed_explanation, q.common_mistake, q.tags";

    JdbcTemplate jdbcTemplate;

    /**
     * Дописывает хвост сортировки «приоритет повторения», общий для четырёх запросов
     * выборки: первыми — ближайшие к сроку повторения, при равенстве — с меньшим числом
     * ответов (недоученные), затем по возрастанию id. Завершается {@code LIMIT ?}.
     *
     * <p>Все три поля обёрнуты в {@code COALESCE}, потому что {@code review_state}
     * подключена через LEFT JOIN и у нового вопроса строки нет. Срок подставляется
     * текущим временем: непройденный вопрос «созрел» прямо сейчас, но встаёт позади
     * реально просроченного повторения — у того {@code next_review_at} меньше.
     * Раньше того же эффекта добивались побочной записью строки при показе вопроса;
     * теперь это выражено в сортировке, а не в записи в БД.
     */
    private static void appendReviewPriorityOrder(StringBuilder sql, List<Object> params,
                                                  long nowEpoch, int limit) {
        sql.append(" COALESCE(rs.next_review_at, ?) ASC, "
                + "(COALESCE(rs.correct_count, 0) + COALESCE(rs.wrong_count, 0)) ASC, q.id ASC LIMIT ?");
        params.add(nowEpoch);
        params.add(limit);
    }

    /**
     * Находит вопрос по slug (уникальный ключ).
     *
     * @param slug уникальный идентификатор (например, {@code "java.md#Q1"})
     * @return вопрос или пустой Optional
     */
    public Optional<Question> findBySlug(String slug) {
        List<Question> items = jdbcTemplate.query(
                "SELECT " + QUESTION_COLUMNS + " FROM questions q WHERE q.slug = ?",
                questionRowMapper(), slug);
        return items.stream().findFirst();
    }

    /**
     * Возвращает id вопроса по топику и порядковому номеру (как в `## Q<N>` заголовке).
     * Конвенция slug-а: `<topic>.md#Q<number>`, где topic — относительный путь в cheatsheets/interview/.
     *
     * @param topic   тема (например, {@code "databases/elasticsearch-interview"})
     * @param qNumber номер вопроса (например, 5)
     * @return Optional с id вопроса, или пустой, если не найден
     */
    public Optional<Long> findIdByTopicAndQuestionNumber(String topic, int qNumber) {
        // Slug pattern: <topic>.md#Q<qNumber>
        // e.g. "databases/elasticsearch-interview.md#Q5"
        String slug = topic + ".md#Q" + qNumber;
        return jdbcTemplate.query(
                "SELECT id FROM questions WHERE slug = ?",
                (rs, rowNum) -> rs.getLong("id"),
                slug
        ).stream().findFirst();
    }

    public record TheorySection(long id, String slug, String title) {}

    public List<TheorySection> findTheorySections(String topic) {
        return jdbcTemplate.query("""
                SELECT id, slug, question_text FROM questions
                WHERE topic = ? AND (source_slug IS NULL OR source_slug = slug)
                ORDER BY length(slug), slug
                """, (rs, row) -> new TheorySection(rs.getLong("id"), rs.getString("slug"),
                        rs.getString("question_text")), topic);
    }

    /**
     * Находит вопрос по ID.
     *
     * @param id идентификатор вопроса
     * @return вопрос или пустой Optional
     */
    public Optional<Question> findById(long id) {
        List<Question> items = jdbcTemplate.query(
                "SELECT " + QUESTION_COLUMNS + " FROM questions q WHERE q.id = ?",
                questionRowMapper(), id);
        return items.stream().findFirst();
    }

    /**
     * Количество расширенных вариантов у базового вопроса (slug-vN),
     * сгруппированных по source_slug.
     */
    public int countExpandedBySourceSlug(String sourceSlug) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM questions WHERE source_slug = ? AND slug <> source_slug",
                Integer.class,
                sourceSlug
        );
        return count == null ? 0 : count;
    }

    /**
     * Пакетная загрузка вопросов по списку ID (решает проблему N+1).
     *
     * @param ids список идентификаторов
     * @return список найденных вопросов
     */
    public List<Question> findByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        StringBuilder sql = new StringBuilder("SELECT " + QUESTION_COLUMNS + " FROM questions q WHERE q.id IN (");
        var params = new ArrayList<Object>();
        for (int i = 0; i < ids.size(); i++) {
            sql.append(i == 0 ? "?" : ",?");
            params.add(ids.get(i));
        }
        sql.append(")");
        return jdbcTemplate.query(sql.toString(), questionRowMapper(), params.toArray());
    }

    /**
     * Вставляет новый вопрос и возвращает сгенерированный ID.
     *
     * @param question объект вопроса (id игнорируется)
     * @return сгенерированный ID
     */
    @Transactional
    public long insert(Question question) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            var ps = connection.prepareStatement(
                    "INSERT INTO questions (slug, source_slug, file_path, topic, question_text, answer_markdown, is_important, source_hash, question_type, code_snippet, diagram_mermaid, takeaway, difficulty, short_explanation, detailed_explanation, common_mistake, tags) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                    new String[]{"id"});
            String sourceSlug = question.sourceSlug() != null ? question.sourceSlug() : question.slug();
            ps.setString(1, stripNul(question.slug()));
            ps.setString(2, stripNul(sourceSlug));
            ps.setString(3, stripNul(question.filePath()));
            ps.setString(4, stripNul(question.topic()));
            ps.setString(5, stripNul(question.questionText()));
            ps.setString(6, stripNul(question.answerMarkdown()));
            ps.setInt(7, question.important() ? 1 : 0);
            ps.setString(8, stripNul(question.sourceHash()));
            ps.setString(9, questionTypeOrDefault(question));
            ps.setString(10, stripNul(question.codeSnippet()));
            ps.setString(11, stripNul(question.diagramMermaid()));
            ps.setString(12, stripNul(question.takeaway()));
            ps.setString(13, question.difficulty() == null ? Difficulty.MEDIUM.name() : question.difficulty().name());
            ps.setString(14, stripNul(question.shortExplanation()));
            ps.setString(15, stripNul(question.detailedExplanation()));
            ps.setString(16, stripNul(question.commonMistake()));
            ps.setString(17, stripNul(serializeTags(question.tags())));
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        return key == null ? 0L : key.longValue();
    }

    /**
     * Переписывает поля, которые целиком выводятся из {@code answer_markdown}:
     * тип вопроса, фрагмент кода и Mermaid-диаграмму.
     *
     * <p>Отдельный метод, а не {@link #update(Question)}, потому что это другое
     * событие. {@code update} означает «текст вопроса изменился» и тянет за собой
     * сброс прогресса, новую ревизию и удаление вариантов. Здесь текст тот же —
     * изменился парсер, который его разбирает. Прогресс, варианты и ревизии
     * трогать нельзя: пользователь ничего не терял.</p>
     *
     * @param questionId     идентификатор вопроса
     * @param questionType   тип вопроса (TEXT/CODE), выведенный парсером
     * @param codeSnippet    первый непустой блок кода или {@code null}
     * @param diagramMermaid тело первого {@code mermaid}-блока или {@code null}
     */
    @Transactional
    public void updateDerivedContent(long questionId, QuestionType questionType,
                                     String codeSnippet, String diagramMermaid) {
        jdbcTemplate.update(
                "UPDATE questions SET question_type = ?, code_snippet = ?, diagram_mermaid = ? WHERE id = ?",
                questionType.name(), stripNul(codeSnippet), stripNul(diagramMermaid), questionId);
    }

    /**
     * Переключает флаг «избранное» (is_important) для вопроса.
     *
     * @param questionId идентификатор вопроса
     * @param important  новое значение флага
     */
    @Transactional
    public void updateImportant(long questionId, boolean important) {
        jdbcTemplate.update("UPDATE questions SET is_important = ? WHERE id = ?",
                important ? 1 : 0, questionId);
    }

    /**
     * ID вопросов с {@code is_important = 1} (синхронизация с таблицей bookmark, UI-014).
     */
    public List<Long> findImportantQuestionIds() {
        return jdbcTemplate.query(
                "SELECT id FROM questions WHERE is_important = 1 ORDER BY id",
                (rs, rowNum) -> rs.getLong("id"));
    }

    /**
     * Обновляет существующий вопрос (при изменении контента markdown-файла).
     *
     * @param question обновлённый вопрос (id должен быть задан)
     */
    @Transactional
    public void update(Question question) {
        jdbcTemplate.update(
                "UPDATE questions SET source_slug = ?, file_path = ?, topic = ?, question_text = ?, answer_markdown = ?, " +
                        "is_important = ?, source_hash = ?, question_type = ?, code_snippet = ?, diagram_mermaid = ?, difficulty = ?, short_explanation = ?, " +
                        "detailed_explanation = ?, common_mistake = ?, tags = ? WHERE id = ?",
                question.sourceSlug() != null ? question.sourceSlug() : question.slug(),
                question.filePath(), question.topic(), question.questionText(),
                question.answerMarkdown(), question.important() ? 1 : 0,
                question.sourceHash(), questionTypeOrDefault(question), question.codeSnippet(),
                stripNul(question.diagramMermaid()),
                question.difficulty() == null ? Difficulty.MEDIUM.name() : question.difficulty().name(),
                question.shortExplanation(),
                question.detailedExplanation(),
                question.commonMistake(),
                serializeTags(question.tags()),
                question.id());
    }

    private static String questionTypeOrDefault(Question question) {
        if (question.questionType() == null) {
            log.warn("Question slug={} имеет null questionType, подставлен TEXT", question.slug());
            return QuestionType.TEXT.name();
        }
        return question.questionType().name();
    }

    /**
     * Находит вопросы, готовые к показу: просроченные повторения и ещё не пройденные.
     *
     * <p>{@code next_review_at IS NULL} — это вопрос без прогресса, то есть новый.
     * Он готов к показу всегда: срок повторения нельзя просрочить, если повторения
     * ещё не было.
     *
     * @param topic     фильтр по теме (null — все)
     * @param important фильтр «только важные» (null/false — все)
     * @param onlyWrong фильтр «только с ошибками» (null/false — все)
     * @param nowEpoch  текущее время в epoch-секундах
     * @param limit     максимальное количество результатов
     * @return список вопросов
     */
    public List<Question> findDueQuestions(String topic, Boolean important, Boolean onlyWrong, long nowEpoch, int limit) {
        StringBuilder sql = new StringBuilder("SELECT " + QUESTION_COLUMNS + " FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE " + InterviewFilterSql.READY_FOR_REVIEW + " ");
        params.add(nowEpoch);
        InterviewFilterSql.appendFilters(sql, params, topic, important, onlyWrong);
        sql.append(" ORDER BY ");
        appendReviewPriorityOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.query(sql.toString(), questionRowMapper(), params.toArray());
    }

    /**
     * Находит готовые к показу вопросы по списку тем в заданном порядке.
     */
    public List<Question> findDueQuestionsByTopics(List<String> topics, Boolean important, Boolean onlyWrong, long nowEpoch, int limit) {
        if (topics == null || topics.isEmpty()) {
            return List.of();
        }
        StringBuilder sql = new StringBuilder("SELECT " + QUESTION_COLUMNS + " FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE " + InterviewFilterSql.READY_FOR_REVIEW + " ");
        params.add(nowEpoch);
        InterviewFilterSql.appendTopicsFilter(sql, params, topics);
        InterviewFilterSql.appendFilters(sql, params, null, important, onlyWrong);
        sql.append(" ORDER BY ");
        appendTopicOrderCase(sql, params, topics);
        sql.append(", ");
        appendReviewPriorityOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.query(sql.toString(), questionRowMapper(), params.toArray());
    }

    /**
     * Находит следующие вопросы для повторения (ближайшие по дате).
     */
    public List<Question> findNextQuestions(String topic, Boolean important, Boolean onlyWrong, long nowEpoch, int limit) {
        StringBuilder sql = new StringBuilder("SELECT " + QUESTION_COLUMNS + " FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE 1=1 ");
        InterviewFilterSql.appendFilters(sql, params, topic, important, onlyWrong);
        sql.append(" ORDER BY ");
        appendReviewPriorityOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.query(sql.toString(), questionRowMapper(), params.toArray());
    }

    /**
     * Находит следующие вопросы для повторения по списку тем в заданном порядке.
     */
    public List<Question> findNextQuestionsByTopics(List<String> topics, Boolean important, Boolean onlyWrong, long nowEpoch, int limit) {
        if (topics == null || topics.isEmpty()) {
            return List.of();
        }
        StringBuilder sql = new StringBuilder("SELECT " + QUESTION_COLUMNS + " FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE 1=1 ");
        InterviewFilterSql.appendTopicsFilter(sql, params, topics);
        InterviewFilterSql.appendFilters(sql, params, null, important, onlyWrong);
        sql.append(" ORDER BY ");
        appendTopicOrderCase(sql, params, topics);
        sql.append(", ");
        appendReviewPriorityOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.query(sql.toString(), questionRowMapper(), params.toArray());
    }

    /**
     * Выбирает вопросы с наступившим сроком повторения для текущего пользователя.
     */
    public List<Long> findDueReviewQuestionIds(long nowEpoch, int limit) {
        StringBuilder sql = new StringBuilder("SELECT q.id FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE rs.next_review_at <= ? ORDER BY ");
        params.add(nowEpoch);
        appendReviewPriorityOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.queryForList(sql.toString(), Long.class, params.toArray());
    }

    /** Число наступивших повторений и первый вопрос из той же выборки. */
    public record DueReview(int count, long questionId) {}

    /** Вопросы без истории остаются доступными в обычной практике, но не входят в повторы. */
    public Optional<DueReview> findDueReview(String topic, List<String> groupTopics, Boolean important,
                                              Boolean onlyWrong, long nowEpoch) {
        var sql = new StringBuilder("SELECT q.id, COUNT(*) OVER () AS due_count FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE rs.next_review_at <= ? ");
        params.add(nowEpoch);
        InterviewFilterSql.appendFilters(sql, params, topic, important, onlyWrong);
        if (groupTopics != null) {
            InterviewFilterSql.appendTopicsFilter(sql, params, groupTopics);
        }
        sql.append(" ORDER BY ");
        appendReviewPriorityOrder(sql, params, nowEpoch, 1);
        return jdbcTemplate.query(sql.toString(),
                (rs, row) -> new DueReview(rs.getInt("due_count"), rs.getLong("id")), params.toArray())
                .stream().findFirst();
    }

    /**
     * Находит ID вопросов для новой сессии.
     */
    public List<Long> findQuestionIdsForSession(String topic, Boolean important, Boolean onlyWrong, long nowEpoch, int limit) {
        return findQuestionIdsExcluding(List.of(), topic, important, onlyWrong, nowEpoch, limit);
    }

    /**
     * Находит ID вопросов для новой сессии по списку тем в заданном порядке.
     */
    public List<Long> findQuestionIdsForSessionByTopics(List<String> topics, Boolean important, Boolean onlyWrong, long nowEpoch, int limit) {
        if (topics == null || topics.isEmpty()) {
            return List.of();
        }
        return findQuestionIdsExcludingByTopics(List.of(), topics, important, onlyWrong, nowEpoch, limit);
    }

    /**
     * Находит ID вопросов, исключая уже пройденные (для штрафных вопросов экзамена).
     */
    public List<Long> findQuestionIdsExcluding(List<Long> excludeIds, String topic, Boolean important,
                                                Boolean onlyWrong, long nowEpoch, int limit) {
        StringBuilder sql = new StringBuilder("SELECT q.id FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE 1=1 ");
        if (excludeIds != null && !excludeIds.isEmpty()) {
            sql.append(" AND q.id NOT IN (");
            for (int i = 0; i < excludeIds.size(); i++) {
                sql.append(i == 0 ? "?" : ",?");
            }
            sql.append(") ");
            params.addAll(excludeIds);
        }
        InterviewFilterSql.appendFilters(sql, params, topic, important, onlyWrong);
        sql.append(" ORDER BY ");
        appendSessionPickOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.query(sql.toString(), (rs, rowNum) -> rs.getLong("id"), params.toArray());
    }

    /**
     * Находит ID вопросов по списку тем, исключая уже пройденные.
     */
    public List<Long> findQuestionIdsExcludingByTopics(List<Long> excludeIds, List<String> topics, Boolean important,
                                                       Boolean onlyWrong, long nowEpoch, int limit) {
        if (topics == null || topics.isEmpty()) {
            return List.of();
        }
        StringBuilder sql = new StringBuilder("SELECT q.id FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE 1=1 ");
        if (excludeIds != null && !excludeIds.isEmpty()) {
            sql.append(" AND q.id NOT IN (");
            for (int i = 0; i < excludeIds.size(); i++) {
                sql.append(i == 0 ? "?" : ",?");
            }
            sql.append(") ");
            params.addAll(excludeIds);
        }
        InterviewFilterSql.appendTopicsFilter(sql, params, topics);
        InterviewFilterSql.appendFilters(sql, params, null, important, onlyWrong);
        sql.append(" ORDER BY ");
        appendTopicOrderCase(sql, params, topics);
        sql.append(", ");
        appendSessionPickOrder(sql, params, nowEpoch, limit);
        return jdbcTemplate.query(sql.toString(), (rs, rowNum) -> rs.getLong("id"), params.toArray());
    }

    /**
     * Дописывает хвост сортировки набора сессии: сначала всё, что готово к показу
     * (просроченные повторения и непройденные вопросы), внутри группы — по срочности,
     * дальше случайный порядок, чтобы две сессии подряд не совпадали.
     *
     * <p>{@code COALESCE} обязателен по той же причине, что и в
     * {@link #appendReviewPriorityOrder}: у нового вопроса строки прогресса нет, а
     * {@code NULL <= ?} даёт UNKNOWN — в {@code CASE} это ветка {@code ELSE},
     * то есть новые вопросы уезжали бы в хвост набора вместо начала.
     */
    private static void appendSessionPickOrder(StringBuilder sql, List<Object> params,
                                               long nowEpoch, int limit) {
        sql.append(" CASE WHEN COALESCE(rs.next_review_at, ?) <= ? THEN 0 ELSE 1 END, "
                + "COALESCE(rs.next_review_at, ?) ASC, RANDOM() LIMIT ?");
        params.add(nowEpoch);
        params.add(nowEpoch);
        params.add(nowEpoch);
        params.add(limit);
    }

    /**
     * Находит ID вопросов в чисто случайном порядке (для режима «Все вперемешку»).
     * Игнорирует тему и порядок spaced repetition — полная рандомизация.
     *
     * @param important фильтр «только важные»
     * @param onlyWrong фильтр «только с ошибками»
     * @param limit     максимальное количество
     * @return список ID в случайном порядке
     */
    public List<Long> findShuffledQuestionIds(Boolean important, Boolean onlyWrong, int limit) {
        StringBuilder sql = new StringBuilder("SELECT q.id FROM questions q ");
        var params = new ArrayList<Object>();
        InterviewFilterSql.appendReviewStateJoin(sql, params);
        sql.append(" WHERE 1=1 ");
        // topic = null — все темы
        InterviewFilterSql.appendFilters(sql, params, null, important, onlyWrong);
        sql.append(" ORDER BY RANDOM() LIMIT ?");
        params.add(limit);
        return jdbcTemplate.query(sql.toString(), (rs, rowNum) -> rs.getLong("id"), params.toArray());
    }

    /**
     * Возвращает список всех уникальных тем (для фильтра в UI).
     */
    public List<String> findTopics() {
        return jdbcTemplate.query(
                "SELECT DISTINCT topic FROM questions WHERE topic IS NOT NULL ORDER BY topic",
                (rs, rowNum) -> rs.getString("topic"));
    }

    /**
     * Сколько вопросов в каждой теме — по всему банку, независимо от прогресса.
     *
     * <p>Отличается от {@code QuestionStatsRepository.findTopicStats} принципиально:
     * та делает INNER JOIN с {@code review_state} и потому видит только темы, до
     * которых пользователь уже добрался. Каталогу разделов нужен обратный охват —
     * он существует, чтобы показать, куда пойти дальше, и раздел, к которому ещё
     * не притрагивались, обязан быть в нём виден.
     *
     * @return тема → число вопросов, в алфавитном порядке тем
     */
    public Map<String, Long> countQuestionsByTopic() {
        Map<String, Long> counts = new LinkedHashMap<>();
        jdbcTemplate.query(
                "SELECT topic, COUNT(*) AS total FROM questions GROUP BY topic ORDER BY topic",
                rs -> {
                    counts.put(rs.getString("topic"), rs.getLong("total"));
                });
        return counts;
    }

    /**
     * Все ID вопросов, у которых нет вариантов ответов.
     * Используется для полного прогрева при старте.
     *
     * @return полный список ID (без limit)
     */
    public List<Long> findAllQuestionIdsWithoutOptions() {
        return jdbcTemplate.query(
                "SELECT q.id FROM questions q " +
                        "LEFT JOIN (SELECT question_id, COUNT(*) AS cnt FROM answer_options GROUP BY question_id) ao " +
                        "ON ao.question_id = q.id WHERE ao.cnt IS NULL ORDER BY q.id",
                (rs, rowNum) -> rs.getLong("id"));
    }

    /**
     * Все уникальные file_path из таблицы questions.
     * Используется для orphan cleanup при импорте MD-файлов.
     */
    public List<String> findAllFilePaths() {
        return jdbcTemplate.query(
                "SELECT DISTINCT file_path FROM questions",
                (rs, rowNum) -> rs.getString("file_path"));
    }

    /**
     * Удаляет все вопросы по file_path. Связанные данные (answer_options, hints, review_state)
     * удаляются каскадно через FK.
     *
     * @param filePath путь к файлу
     * @return количество удалённых вопросов
     */
    @Transactional
    public int deleteByFilePath(String filePath) {
        return jdbcTemplate.update("DELETE FROM questions WHERE file_path = ?", filePath);
    }

    /**
     * Общее количество вопросов.
     */
    public long countAll() {
        Long count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM questions", Long.class);
        return count != null ? count : 0;
    }

    /**
     * Очищает Mermaid-диаграммы у всех вопросов (полный сброс).
     *
     * @return количество обновлённых записей
     */
    @Transactional
    public int clearAllDiagrams() {
        return jdbcTemplate.update("UPDATE questions SET diagram_mermaid = NULL WHERE diagram_mermaid IS NOT NULL");
    }

    /**
     * Находит связанные вопросы из той же темы, исключая текущий.
     * Приоритет: вопросы с ошибками (wrong_count > 0) → остальные.
     *
     * @param excludeId ID вопроса для исключения
     * @param topic     тема
     * @param limit     максимум результатов
     * @return список related вопросов
     */
    public List<com.cheatsheet.quiz.domain.RelatedQuestion> findRelatedByTopic(long excludeId, String topic, int limit) {
        return jdbcTemplate.query(
                "SELECT q.id, q.question_text, q.topic, " +
                        "CASE WHEN (COALESCE(rs.correct_count, 0) + COALESCE(rs.wrong_count, 0)) > 0 " +
                        "  THEN CAST(COALESCE(rs.correct_count, 0) AS REAL) * 100.0 / (COALESCE(rs.correct_count, 0) + COALESCE(rs.wrong_count, 0)) " +
                        "  ELSE -1 END AS accuracy " +
                        "FROM questions q LEFT JOIN review_state rs ON rs.question_id = q.id AND rs.owner_key = ? " +
                        "WHERE q.topic = ? AND q.id != ? " +
                        "ORDER BY COALESCE(rs.wrong_count, 0) DESC, RANDOM() " +
                        "LIMIT ?",
                (rs, rowNum) -> new com.cheatsheet.quiz.domain.RelatedQuestion(
                        rs.getLong("id"),
                        rs.getString("question_text"),
                        rs.getString("topic"),
                        rs.getDouble("accuracy")
                ),
                OwnerContext.current(), topic, excludeId, limit
        );
    }

    /** Маппер строки ResultSet → {@link Question}. */
    private static RowMapper<Question> questionRowMapper() {
        return (rs, rowNum) -> mapQuestion(rs);
    }

    private static Question mapQuestion(ResultSet rs) throws SQLException {
        String slug = rs.getString("slug");
        String sourceSlug = rs.getString("source_slug");
        if (sourceSlug == null) {
            sourceSlug = slug;
        }
        String questionTypeStr = rs.getString("question_type");
        QuestionType questionType;
        if (questionTypeStr == null || questionTypeStr.isBlank()) {
            questionType = QuestionType.TEXT;
        } else {
            try {
                questionType = QuestionType.valueOf(questionTypeStr.strip().toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalStateException(
                        "Неизвестный question_type='" + questionTypeStr + "' для вопроса slug="
                                + rs.getString("slug") + ". Допустимые значения: TEXT, CODE", e);
            }
        }
        return new Question(
                rs.getLong("id"),
                slug,
                sourceSlug,
                rs.getString("file_path"),
                rs.getString("topic"),
                rs.getString("question_text"),
                rs.getString("answer_markdown"),
                rs.getInt("is_important") == 1,
                rs.getString("source_hash"),
                questionType,
                rs.getString("code_snippet"),
                rs.getString("diagram_mermaid"),
                rs.getString("takeaway"),
                Difficulty.fromString(rs.getString("difficulty")),
                rs.getString("short_explanation"),
                rs.getString("detailed_explanation"),
                rs.getString("common_mistake"),
                parseTags(rs.getString("tags")),
                List.of());
    }

    private static List<String> parseTags(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .toList();
    }

    private static String serializeTags(List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            return null;
        }
        return tags.stream()
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .collect(Collectors.joining(","));
    }

    private static void appendTopicOrderCase(StringBuilder sql, List<Object> params, List<String> topics) {
        if (topics == null || topics.isEmpty()) {
            // Для пустого списка тем appendTopicsFilter добавляет `AND 1 = 0`,
            // поэтому сортировка не влияет на результат. Возвращаем валидное SQL-выражение.
            sql.append("q.id");
            return;
        }
        sql.append("CASE q.topic ");
        for (int i = 0; i < topics.size(); i++) {
            sql.append(" WHEN ? THEN ").append(i);
            params.add(topics.get(i));
        }
        sql.append(" ELSE ").append(FALLBACK_TOPIC_ORDER_WEIGHT).append(" END");
    }

    private static final int FALLBACK_TOPIC_ORDER_WEIGHT = 100_000;

    /**
     * Обновляет takeaway для вопроса.
     *
     * @param questionId   идентификатор вопроса
     * @param takeawayText текст takeaway
     */
    @Transactional
    public void updateTakeaway(long questionId, String takeawayText) {
        jdbcTemplate.update("UPDATE questions SET takeaway = ? WHERE id = ?", stripNul(takeawayText), questionId);
    }

    /**
     * Удаляет NUL-byte ({@code  }) из строки. PostgreSQL не принимает NUL
     * в text/varchar полях (выдаёт «invalid byte sequence for encoding UTF8»),
     * а контент cheatsheets может содержать NUL после копи-паста из бинарных
     * редакторов (Word, terminal output). SQLite в этих местах был более
     * либерален, поэтому проблема всплыла после миграции на Postgres.
     */
    static String stripNul(String s) {
        return s == null ? null : s.replace("\u0000", "");
    }
}
