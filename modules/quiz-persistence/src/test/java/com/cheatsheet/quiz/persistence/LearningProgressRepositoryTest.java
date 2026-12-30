package com.cheatsheet.quiz.persistence;

import com.cheatsheet.quiz.domain.Attempt;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import com.cheatsheet.quiz.persistence.LearningProgressRepository.Show;
import com.cheatsheet.quiz.persistence.LearningProgressRepository.Topic;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LearningProgressRepositoryTest extends AbstractPostgresRepositoryTest {

    @AfterEach
    void clearOwner() {
        OwnerContext.clear();
    }

    @Test
    void currentOwnerAndExactRevisionOnlyWithOneRowPerShowAfterRetries() {
        jdbcTemplate.update("""
                INSERT INTO questions (slug, source_slug, file_path, topic, question_text, answer_markdown, source_hash)
                VALUES ('a.md#Q1', 'a.md#Q1', 'a.md', 'Kafka', 'Question?', 'Answer', 'hash')
                """);
        var revisions = new QuestionRevisionRepository(jdbcTemplate);
        long previous = revisions.append(1, "old", 1).id();
        long revision = revisions.append(1, "hash", 2).id();
        long option = jdbcTemplate.queryForObject("""
                INSERT INTO answer_options (question_id, option_text, is_correct, display_order, source)
                VALUES (1, 'B', 0, 1, 'SEED') RETURNING id
                """, Long.class);
        var progress = new LearningProgressRepository(new NamedParameterJdbcTemplate(jdbcTemplate));
        var shows = new LearningShowRepository(jdbcTemplate);
        var topics = List.of(new Topic("kafka", 1, 1, revision));
        OwnerContext.set("alice");
        shows.recordShow("old", 1, previous, "kafka", 1, 20);
        shows.recordShow("stale", 1, revision, "kafka", 0, 30);
        shows.recordShow("other", 1, revision, "sql", 1, 31);
        shows.recordShow("same", 1, revision, "kafka", 1, 40);
        shows.recordShow("same", 1, revision, "kafka", 1, 45);
        answer("same", revision, AttemptOutcome.WRONG, option);
        shows.recordChoice("same", option, 1, true);
        shows.recordChoice("same", option, 1, false);
        shows.recordShow("staleAnswer", 1, revision, "kafka", 1, 50);
        answer("staleAnswer", previous, AttemptOutcome.CORRECT, option);
        shows.recordShow("unknown", 1, revision, "kafka", 1, 60);
        answer("unknown", revision, AttemptOutcome.UNKNOWN, null);
        shows.recordShow("self", 1, revision, "kafka", 1, 70);
        answer("self", revision, AttemptOutcome.SELF_ASSESSED, null);

        OwnerContext.set("bob");
        assertThat(progress.shows(topics)).isEmpty();
        shows.recordShow("same", 1, revision, "kafka", 1, 80);
        assertThat(progress.shows(topics)).containsExactly(new Show("kafka", 80, null, null, null, null, false));
        answer("same", revision, AttemptOutcome.CORRECT, option);
        shows.recordChoice("same", option, 1, null);
        assertThat(progress.shows(topics)).containsExactly(new Show("kafka", 80, 100L, true, null, 1, false));

        OwnerContext.set("alice");
        var expected = List.of(new Show("kafka", 40, 100L, false, true, 1, false),
                new Show("kafka", 50, null, null, null, null, false),
                new Show("kafka", 60, null, null, null, null, true),
                new Show("kafka", 70, null, null, null, null, false));
        assertThat(progress.shows(topics)).containsExactlyElementsOf(expected);
        jdbcTemplate.update("DELETE FROM answer_options WHERE id=?", option);
        assertThat(progress.shows(topics)).containsExactlyElementsOf(expected);
        assertThat(progress.shows(List.of())).isEmpty();

        var learning = new LearningRepository(jdbcTemplate, new NamedParameterJdbcTemplate(jdbcTemplate));
        var topic = List.of(new LearningRepository.Topic("a.md#Q1", 1));
        assertThat(learning.sources(topic).get(0).lastCorrect()).isFalse();
        revisions.append(1, "edited", 119);
        var source = learning.sources(topic).get(0);
        assertThat(source.firstCorrect()).isNull();
        assertThat(source.lastCorrect()).isNull();
        assertThat(source.lastConfidence()).isNull();
    }

    private void answer(String key, long revisionId, AttemptOutcome outcome, Long option) {
        new AttemptRepository(jdbcTemplate).insert(Attempt.builder().questionId(1L).questionRevisionId(revisionId)
                .selectedOptionId(option).outcome(outcome).idempotencyKey(key).createdAt(100L).build());
    }
}
