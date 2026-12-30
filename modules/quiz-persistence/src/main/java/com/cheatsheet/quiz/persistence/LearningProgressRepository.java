package com.cheatsheet.quiz.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class LearningProgressRepository {
    private final NamedParameterJdbcTemplate jdbc;

    public record Topic(String skill, int version, long questionId, long revisionId) {}

    public record Show(String skill, long shownAt, Long answeredAt, Boolean correct,
                       Boolean confidence, Integer displayOrder, boolean skipped) {}

    public List<Show> shows(List<Topic> topics) {
        if (topics.isEmpty()) return List.of();
        var rows = topics.stream().map(t -> new Object[]{t.skill(), t.version(), t.questionId(), t.revisionId()}).toList();
        // Даже показ без ответа прерывает паузу перед следующим повтором.
        return jdbc.query("""
                WITH current_topic(skill, version, question_id, revision_id) AS (VALUES :rows)
                SELECT s.skill, s.shown_at, s.confidence, s.display_order,
                       CASE WHEN a.outcome IN ('CORRECT', 'WRONG') THEN a.created_at END AS answered_at,
                       CASE WHEN a.outcome IN ('CORRECT', 'WRONG') THEN a.outcome='CORRECT' END AS correct,
                       a.outcome IN ('SKIP', 'UNKNOWN') AS skipped
                FROM learning_show s
                JOIN current_topic USING (skill, version, question_id, revision_id)
                LEFT JOIN attempt a ON a.owner_key=s.owner_key AND a.idempotency_key=s.attempt_key
                     AND a.question_id=s.question_id AND a.question_revision_id=s.revision_id
                WHERE s.owner_key=:owner
                ORDER BY s.shown_at, a.created_at, a.id
                """, Map.of("rows", rows, "owner", OwnerContext.current()),
                (rs, n) -> new Show(rs.getString("skill"), rs.getLong("shown_at"),
                        rs.getObject("answered_at", Long.class), rs.getObject("correct", Boolean.class),
                        rs.getObject("confidence", Boolean.class), rs.getObject("display_order", Integer.class),
                        rs.getBoolean("skipped")));
    }
}
