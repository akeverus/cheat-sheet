package com.cheatsheet.quiz.persistence;

import com.cheatsheet.quiz.domain.Attempt;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий построчного лога попыток ответа ({@code attempt}).
 *
 * <p>{@link #insert} пишет одну попытку и возвращает её id. Nullable-поля
 * (ревизия, вариант, время ответа, грейд, токены) передаются как {@code null}.
 * {@code created_at} — epoch-секунды, задаётся вызывающим для детерминизма.</p>
 */
@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AttemptRepository {

    JdbcTemplate jdbcTemplate;

    private static final String COLUMNS =
            "id, question_id, question_revision_id, selected_option_id, outcome, " +
                    "is_first_attempt, response_time_ms, memory_grade, session_token, " +
                    "idempotency_key, opened_content_block_ids, created_at";

    /**
     * Сохраняет попытку и возвращает присвоенный идентификатор.
     * {@code is_first_attempt} вычисляется атомарно (BE-006); при гонке двух
     * concurrent first attempts partial unique index даёт retry с {@code false}.
     */
    public long insert(Attempt attempt) {
        try {
            return executeInsert(attempt);
        } catch (DuplicateKeyException ex) {
            if (isFirstAttemptRace(ex)) {
                Attempt retry = attempt.toBuilder().firstAttempt(false).build();
                return executeInsert(retry);
            }
            throw ex;
        }
    }

    /**
     * Все попытки по вопросу, новые первыми.
     */
    public List<Attempt> findByQuestionId(long questionId) {
        return jdbcTemplate.query(
                "SELECT " + COLUMNS + " FROM attempt WHERE question_id = ? AND owner_key = ? " +
                        "ORDER BY created_at DESC, id DESC",
                (rs, rowNum) -> mapRow(rs),
                questionId, OwnerContext.current());
    }

    /**
     * Была ли уже хоть одна попытка по вопросу, включая самооценку.
     */
    public boolean existsByQuestionId(long questionId) {
        Long count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM attempt WHERE question_id = ? AND owner_key = ?",
                Long.class, questionId, OwnerContext.current());
        return count != null && count > 0;
    }

    /**
     * Попытка по ключу идемпотентности (дедуп двойного POST), если есть.
     */
    public Optional<Attempt> findByIdempotencyKey(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return Optional.empty();
        }
        List<Attempt> rows = jdbcTemplate.query(
                "SELECT " + COLUMNS + " FROM attempt WHERE idempotency_key = ? AND owner_key = ? LIMIT 1",
                (rs, rowNum) -> mapRow(rs),
                idempotencyKey, OwnerContext.current());
        return rows.stream().findFirst();
    }

    /**
     * Атомарно резервирует ключ идемпотентности до side effects (BE-001).
     *
     * @return {@code true}, если этот вызов первым занял ключ; {@code false}, если ключ уже занят
     */
    public boolean tryClaimIdempotencyKey(String idempotencyKey, long createdAtEpochSeconds) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return true;
        }
        List<Integer> claimed = jdbcTemplate.query(
                "INSERT INTO attempt_idempotency_claim (owner_key, idempotency_key, created_at) VALUES (?, ?, ?) "
                        + "ON CONFLICT (owner_key, idempotency_key) DO NOTHING RETURNING 1",
                (rs, rowNum) -> 1,
                OwnerContext.current(),
                idempotencyKey,
                createdAtEpochSeconds);
        return !claimed.isEmpty();
    }

    /**
     * INSERT с игнором конфликта по idempotency_key (partial unique).
     *
     * @return id вставленной строки или empty, если ключ уже есть
     */
    public Optional<Long> insertIgnoreDuplicate(Attempt attempt) {
        if (attempt.idempotencyKey() == null || attempt.idempotencyKey().isBlank()) {
            return Optional.of(insert(attempt));
        }
        try {
            return Optional.of(executeInsert(attempt));
        } catch (DuplicateKeyException ex) {
            if (isIdempotencyConflict(ex)) {
                return Optional.empty();
            }
            if (isFirstAttemptRace(ex)) {
                Attempt retry = attempt.toBuilder().firstAttempt(false).build();
                try {
                    return Optional.of(executeInsert(retry));
                } catch (DuplicateKeyException retryEx) {
                    if (isIdempotencyConflict(retryEx)) {
                        return Optional.empty();
                    }
                    throw retryEx;
                }
            }
            throw ex;
        }
    }

    /** Самооценка прерывает паузу, но в точность входят только проверенные ответы. */
    public ReviewCounts firstDelayedReviews(long pauseSeconds) {
        return jdbcTemplate.queryForObject("""
                WITH answers AS (
                    SELECT question_id, id, outcome, created_at,
                           LAG(created_at) OVER (PARTITION BY question_id ORDER BY created_at, id) AS previous_at
                    FROM attempt
                    WHERE owner_key = ? AND outcome IN ('CORRECT', 'WRONG', 'UNKNOWN', 'SELF_ASSESSED')
                ), delayed AS (
                    SELECT outcome, ROW_NUMBER() OVER (PARTITION BY question_id ORDER BY created_at, id) AS position_in_question
                    FROM answers
                    WHERE outcome <> 'SELF_ASSESSED' AND created_at - previous_at >= ?
                )
                SELECT COUNT(*) AS total, COUNT(*) FILTER (WHERE outcome = 'CORRECT') AS correct
                FROM delayed
                WHERE position_in_question = 1
                """, (rs, row) -> new ReviewCounts(rs.getLong("total"), rs.getLong("correct")),
                OwnerContext.current(), pauseSeconds);
    }

    public record ReviewCounts(long total, long correct) {}

    private long executeInsert(Attempt attempt) {
        String owner = OwnerContext.current();
        Long id = jdbcTemplate.queryForObject(
                "INSERT INTO attempt "
                        + "(owner_key, question_id, question_revision_id, selected_option_id, outcome, "
                        + "is_first_attempt, response_time_ms, memory_grade, session_token, "
                        + "idempotency_key, opened_content_block_ids, created_at) "
                        + "VALUES (?, ?, ?, ?, ?, "
                        + "(? AND NOT EXISTS (SELECT 1 FROM attempt WHERE question_id = ? AND owner_key = ? "
                        + "AND is_first_attempt)), "
                        + "?, ?, ?, ?, ?, ?) RETURNING id",
                Long.class,
                owner,
                attempt.questionId(),
                attempt.questionRevisionId(),
                attempt.selectedOptionId(),
                attempt.outcome().name(),
                attempt.outcome() != AttemptOutcome.SELF_ASSESSED && attempt.outcome() != AttemptOutcome.SKIP,
                attempt.questionId(),
                owner,
                attempt.responseTimeMs(),
                attempt.memoryGrade(),
                attempt.sessionToken(),
                attempt.idempotencyKey(),
                attempt.openedContentBlockIds(),
                attempt.createdAt());
        return id == null ? 0L : id;
    }

    private static boolean isFirstAttemptRace(DuplicateKeyException ex) {
        String message = ex.getMessage();
        return message != null && (message.contains("uq_attempt_first_per_owner_question")
                || message.contains("uq_attempt_first_per_question"));
    }

    private static boolean isIdempotencyConflict(DuplicateKeyException ex) {
        String message = ex.getMessage();
        return message != null && message.contains("uq_attempt_idempotency_key");
    }

    /**
     * Агрегаты по таблице {@code attempt} для семантической аналитики
     * ({@link com.cheatsheet.quiz.domain.LearningMetrics}). Один проход по логу
     * попыток: разводит первую попытку (честная память) от повторений, считает
     * удержание в окнах и среднее время ответа.
     *
     * @param sevenDayCutoffEpoch  epoch-секунды границы окна 7 дней (now − 7д)
     * @param thirtyDayCutoffEpoch epoch-секунды границы окна 30 дней (now − 30д)
     * @return сырой агрегат (проценты вычисляет сервис)
     */
    public AttemptAggregate aggregate(long sevenDayCutoffEpoch, long thirtyDayCutoffEpoch) {
        List<AttemptAggregate> rows = jdbcTemplate.query(
                "SELECT " +
                        "COUNT(DISTINCT question_id) AS cards_seen, " +
                        "COUNT(*) AS attempts_total, " +
                        "COALESCE(SUM(CASE WHEN outcome = 'CORRECT' THEN 1 ELSE 0 END), 0) AS attempts_correct, " +
                        "COALESCE(SUM(CASE WHEN outcome IN ('WRONG', 'UNKNOWN') THEN 1 ELSE 0 END), 0) AS attempts_incorrect, " +
                        "COUNT(*) FILTER (WHERE is_first_attempt AND outcome IN ('CORRECT','WRONG','UNKNOWN')) AS first_total, " +
                        "COALESCE(SUM(CASE WHEN is_first_attempt AND outcome = 'CORRECT' THEN 1 ELSE 0 END), 0) AS first_correct, " +
                        "COALESCE(SUM(CASE WHEN NOT is_first_attempt AND outcome IN ('CORRECT','WRONG','UNKNOWN') AND created_at >= ? THEN 1 ELSE 0 END), 0) AS rev7_total, " +
                        "COALESCE(SUM(CASE WHEN NOT is_first_attempt AND outcome = 'CORRECT' AND created_at >= ? THEN 1 ELSE 0 END), 0) AS rev7_correct, " +
                        "COALESCE(SUM(CASE WHEN NOT is_first_attempt AND outcome IN ('CORRECT','WRONG','UNKNOWN') AND created_at >= ? THEN 1 ELSE 0 END), 0) AS rev30_total, " +
                        "COALESCE(SUM(CASE WHEN NOT is_first_attempt AND outcome = 'CORRECT' AND created_at >= ? THEN 1 ELSE 0 END), 0) AS rev30_correct, " +
                        "AVG(response_time_ms) AS avg_response_ms " +
                        "FROM attempt WHERE owner_key = ?",
                (rs, rowNum) -> {
                    double avg = rs.getDouble("avg_response_ms");
                    double avgResponse = rs.wasNull() ? -1.0 : avg;
                    return new AttemptAggregate(
                            rs.getLong("cards_seen"),
                            rs.getLong("attempts_total"),
                            rs.getLong("attempts_correct"),
                            rs.getLong("attempts_incorrect"),
                            rs.getLong("first_total"),
                            rs.getLong("first_correct"),
                            rs.getLong("rev7_total"),
                            rs.getLong("rev7_correct"),
                            rs.getLong("rev30_total"),
                            rs.getLong("rev30_correct"),
                            avgResponse);
                },
                sevenDayCutoffEpoch, sevenDayCutoffEpoch, thirtyDayCutoffEpoch, thirtyDayCutoffEpoch,
                OwnerContext.current());
        return rows.isEmpty() ? AttemptAggregate.EMPTY : rows.get(0);
    }

    /**
     * Сырой агрегат попыток: числители/знаменатели для долей считает
     * {@code LearningMetricsService}. {@code averageResponseMs = -1} — нет данных.
     */
    public record AttemptAggregate(
            long cardsSeen,
            long attemptsTotal,
            long attemptsCorrect,
            long attemptsIncorrect,
            long firstTotal,
            long firstCorrect,
            long rev7Total,
            long rev7Correct,
            long rev30Total,
            long rev30Correct,
            double averageResponseMs
    ) {
        public static final AttemptAggregate EMPTY =
                new AttemptAggregate(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1.0);
    }

    /**
     * Последние ошибочные попытки ({@code WRONG}/{@code UNKNOWN}) с текстом вопроса,
     * темой и вариантами — для drill-down в аналитике (UI-012, хендофф-3). Верный
     * вариант берётся как первый {@code is_correct = 1} по вопросу (LATERAL).
     *
     * @param limit максимум строк
     */
    public List<MistakeAttempt> findRecentMistakes(int limit) {
        return jdbcTemplate.query(
                "SELECT a.question_id, a.created_at, a.response_time_ms, a.outcome, " +
                        "q.question_text, q.topic, " +
                        "sel.option_text AS selected_text, cor.option_text AS correct_text " +
                        "FROM attempt a " +
                        "JOIN questions q ON q.id = a.question_id " +
                        "LEFT JOIN answer_options sel ON sel.id = a.selected_option_id " +
                        "LEFT JOIN LATERAL (" +
                        "  SELECT option_text FROM answer_options " +
                        "  WHERE question_id = a.question_id AND is_correct = 1 LIMIT 1" +
                        ") cor ON true " +
                        "WHERE a.outcome IN ('WRONG', 'UNKNOWN') AND a.owner_key = ? " +
                        "ORDER BY a.created_at DESC, a.id DESC LIMIT ?",
                (rs, rowNum) -> new MistakeAttempt(
                        rs.getLong("question_id"),
                        rs.getString("question_text"),
                        rs.getString("topic"),
                        rs.getString("selected_text"),
                        rs.getString("correct_text"),
                        rs.getString("outcome"),
                        getNullableInt(rs, "response_time_ms"),
                        rs.getLong("created_at")),
                OwnerContext.current(),
                limit);
    }

    /** Строка drill-down ошибок: вопрос, тема, выбранный/верный вариант, время. */
    public record MistakeAttempt(
            long questionId,
            String questionText,
            String topic,
            String selectedOptionText,
            String correctOptionText,
            String outcome,
            Integer responseTimeMs,
            long createdAt
    ) {}

    private static Attempt mapRow(ResultSet rs) throws SQLException {
        return new Attempt(
                rs.getLong("id"),
                rs.getLong("question_id"),
                getNullableLong(rs, "question_revision_id"),
                getNullableLong(rs, "selected_option_id"),
                AttemptOutcome.valueOf(rs.getString("outcome")),
                rs.getBoolean("is_first_attempt"),
                getNullableInt(rs, "response_time_ms"),
                getNullableInt(rs, "memory_grade"),
                rs.getString("session_token"),
                rs.getString("idempotency_key"),
                rs.getString("opened_content_block_ids"),
                rs.getLong("created_at"));
    }

    private static Long getNullableLong(ResultSet rs, String column) throws SQLException {
        long value = rs.getLong(column);
        return rs.wasNull() ? null : value;
    }

    private static Integer getNullableInt(ResultSet rs, String column) throws SQLException {
        int value = rs.getInt(column);
        return rs.wasNull() ? null : value;
    }
}
