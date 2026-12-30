package com.cheatsheet.quiz.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class LearningShowRepository {
    private final JdbcTemplate jdbc;

    public void recordShow(String attemptKey, long questionId, long revisionId, String skill, int version, long shownAt) {
        jdbc.update("""
                INSERT INTO learning_show(owner_key, attempt_key, question_id, revision_id, skill, version, shown_at)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                ON CONFLICT (owner_key, attempt_key) DO NOTHING
                """, OwnerContext.current(), attemptKey, questionId, revisionId, skill, version, shownAt);
    }

    public void recordChoice(String attemptKey, long optionId, int displayOrder, Boolean confidence) {
        jdbc.update("""
                UPDATE learning_show s SET confidence = ?, display_order = ?
                FROM attempt a
                WHERE s.owner_key = ? AND s.attempt_key = ? AND s.display_order IS NULL
                  AND a.owner_key = s.owner_key AND a.idempotency_key = s.attempt_key
                  AND a.question_id = s.question_id AND a.question_revision_id = s.revision_id
                  AND a.selected_option_id = ? AND a.outcome IN ('CORRECT', 'WRONG')
                """, confidence, displayOrder, OwnerContext.current(), attemptKey, optionId);
    }
}
