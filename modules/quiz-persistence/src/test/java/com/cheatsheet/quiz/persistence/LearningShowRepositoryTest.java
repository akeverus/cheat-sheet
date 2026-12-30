package com.cheatsheet.quiz.persistence;

import com.cheatsheet.quiz.domain.Attempt;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

class LearningShowRepositoryTest extends AbstractPostgresRepositoryTest {
    private LearningShowRepository shows;
    private long revisionId;
    private long optionId;

    @BeforeEach
    void prepareQuestion() {
        shows = new LearningShowRepository(jdbcTemplate);
        jdbcTemplate.update("""
                INSERT INTO questions (slug, source_slug, file_path, topic, question_text, answer_markdown, source_hash)
                VALUES ('a.md#Q1', 'a.md#Q1', 'a.md', 'Kafka', 'Question?', 'Answer', 'hash')
                """);
        revisionId = new QuestionRevisionRepository(jdbcTemplate).append(1L, "hash", 1L).id();
        optionId = jdbcTemplate.queryForObject("""
                INSERT INTO answer_options (question_id, option_text, is_correct, display_order, source)
                VALUES (1, 'B', 0, 1, 'SEED') RETURNING id
                """, Long.class);
        OwnerContext.set("alice");
    }

    @AfterEach
    void clearOwner() {
        OwnerContext.clear();
    }

    @Test
    void reloadKeepsFirstTimestampAndAnotherOwnerHasAnIndependentChoice() {
        shows.recordShow("same", 1, revisionId, "kafka", 1, 100);
        shows.recordShow("same", 1, revisionId, "kafka", 1, 200);
        answer("same", AttemptOutcome.WRONG, optionId);
        OwnerContext.set("bob");
        shows.recordShow("same", 1, revisionId, "kafka", 1, 300);
        answer("same", AttemptOutcome.WRONG, optionId);
        shows.recordChoice("same", optionId, 1, false);

        OwnerContext.set("alice");
        shows.recordChoice("same", optionId, 1, true);
        shows.recordChoice("same", optionId, 1, false);
        jdbcTemplate.update("DELETE FROM answer_options WHERE id = ?", optionId);
        assertThat(jdbcTemplate.queryForList("""
                SELECT s.owner_key, s.shown_at, s.confidence, s.display_order, a.outcome
                FROM learning_show s JOIN attempt a ON a.owner_key = s.owner_key AND a.idempotency_key = s.attempt_key
                ORDER BY s.owner_key
                """)).extracting(row -> row.get("owner_key"), row -> row.get("shown_at"), row -> row.get("confidence"),
                        row -> row.get("display_order"), row -> row.get("outcome"))
                .containsExactly(tuple("alice", 100L, true, 1, "WRONG"), tuple("bob", 300L, false, 1, "WRONG"));
        jdbcTemplate.update("DELETE FROM questions WHERE id = 1");
        assertThat(jdbcTemplate.queryForObject("SELECT count(*) FROM learning_show", Long.class)).isZero();
    }

    @Test
    void unansweredSkipAndUnmarkedAnswerRemainDistinct() {
        shows.recordShow("open", 1, revisionId, "kafka", 1, 100);
        shows.recordShow("skip", 1, revisionId, "kafka", 1, 110);
        answer("skip", AttemptOutcome.UNKNOWN, null);
        shows.recordShow("answer", 1, revisionId, "kafka", 1, 120);
        answer("answer", AttemptOutcome.WRONG, optionId);
        shows.recordChoice("answer", optionId, 1, null);
        shows.recordChoice("answer", optionId, 1, true);
        shows.recordChoice("skip", optionId, 1, true);
        assertThat(jdbcTemplate.queryForList("""
                SELECT s.attempt_key, s.confidence, s.display_order, a.outcome
                FROM learning_show s LEFT JOIN attempt a ON a.owner_key = s.owner_key AND a.idempotency_key = s.attempt_key
                ORDER BY s.shown_at
                """)).extracting(row -> row.get("attempt_key"), row -> row.get("confidence"),
                        row -> row.get("display_order"), row -> row.get("outcome"))
                .containsExactly(tuple("open", null, null, null),
                        tuple("skip", null, null, "UNKNOWN"),
                        tuple("answer", null, 1, "WRONG"));
    }

    private void answer(String key, AttemptOutcome outcome, Long selectedOption) {
        new AttemptRepository(jdbcTemplate).insert(Attempt.builder().questionId(1L).questionRevisionId(revisionId)
                .selectedOptionId(selectedOption).outcome(outcome).idempotencyKey(key).createdAt(150L).build());
    }
}
