package com.cheatsheet.quiz.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class LearningRepository {
    private final JdbcTemplate jdbc;
    private final NamedParameterJdbcTemplate named;

    public record Source(String slug, long questionId, long revisionId, Boolean firstCorrect, Long firstWrong,
                         Long nextReview, Boolean lastCorrect, Boolean lastConfidence, Long lastAnsweredAt) {}

    public record Topic(String slug, int version) {}

    public record Dismissal(String skill, int version, String action) {}

    public List<Dismissal> dismissals() {
        return jdbc.query("SELECT skill, version, action FROM learning_dismissal WHERE owner_key=?",
                (rs, n) -> new Dismissal(rs.getString(1), rs.getInt(2), rs.getString(3)), OwnerContext.current());
    }

    public void dismiss(Dismissal dismissal, long questionId) {
        jdbc.update("""
                INSERT INTO learning_dismissal(owner_key, skill, version, action, question_id)
                VALUES(?,?,?,?,?) ON CONFLICT DO NOTHING
                """, OwnerContext.current(), dismissal.skill(), dismissal.version(), dismissal.action(), questionId);
    }

    public record Exercise(String skill, int version, long revisionId, String stage, long startedAt, Long hintedAt,
                           Long skippedAt, Long completedAt, Integer prediction, String choice, Boolean correct, Boolean confidence) {
        public boolean finished() {
            return completedAt != null;
        }
    }

    public List<Source> sources(Collection<Topic> topics) {
        var rows = topics.stream().map(t -> new Object[]{t.slug(), t.version()}).toList();
        return named.query("""
                WITH pilot(slug, version) AS (VALUES :rows)
                SELECT q.slug, q.id, r.id AS revision_id, s.next_review_at, history.*
                FROM pilot p JOIN questions q ON q.slug=p.slug
                JOIN LATERAL (SELECT id FROM question_revision WHERE question_id=q.id
                              ORDER BY revision_number DESC LIMIT 1) r ON true
                LEFT JOIN review_state s ON s.question_id=q.id AND s.owner_key=:owner
                LEFT JOIN LATERAL (
                    SELECT (array_agg(a.outcome ORDER BY a.created_at, a.id))[1] = 'CORRECT' AS first_correct,
                           max(a.created_at) AS last_answered_at,
                           min(a.created_at) FILTER (WHERE a.outcome = 'WRONG') AS first_wrong,
                           (array_agg(a.outcome ORDER BY a.created_at DESC, a.id DESC))[1] = 'CORRECT' AS last_correct,
                           (array_agg(h.confidence ORDER BY a.created_at DESC, a.id DESC))[1] AS last_confidence
                    FROM attempt a
                    LEFT JOIN learning_show h ON h.owner_key=a.owner_key AND h.attempt_key=a.idempotency_key
                        AND h.question_id=a.question_id AND h.revision_id=a.question_revision_id
                    WHERE a.question_id=q.id AND a.owner_key=:owner AND a.outcome IN ('CORRECT','WRONG')
                        AND a.question_revision_id=r.id
                        AND (h.version=p.version OR
                             (h.version IS NULL AND p.version=1
                              AND EXISTS (SELECT 1 FROM answer_options o WHERE o.id=a.selected_option_id
                                          AND o.question_id=q.id AND o.mcq_block_idx=0)))
                ) history ON true
                """, Map.of("owner", OwnerContext.current(), "rows", rows),
                (rs, n) -> new Source(rs.getString("slug"), rs.getLong("id"), rs.getLong("revision_id"),
                        rs.getObject("first_correct", Boolean.class), rs.getObject("first_wrong", Long.class),
                        rs.getObject("next_review_at", Long.class), rs.getObject("last_correct", Boolean.class),
                        rs.getObject("last_confidence", Boolean.class), rs.getObject("last_answered_at", Long.class)));
    }

    public List<Exercise> exercises() {
        return jdbc.query("SELECT * FROM learning_exercise WHERE owner_key=?",
                (rs, n) -> new Exercise(rs.getString("skill"), rs.getInt("version"), rs.getLong("revision_id"),
                        rs.getString("stage"), rs.getLong("started_at"), rs.getObject("hinted_at", Long.class),
                        rs.getObject("skipped_at", Long.class), rs.getObject("completed_at", Long.class),
                        rs.getObject("prediction", Integer.class), rs.getString("choice"),
                        rs.getObject("correct", Boolean.class), rs.getObject("confidence", Boolean.class)), OwnerContext.current());
    }

    public void start(String skill, int version, long revision, String stage, long now) {
        jdbc.update("""
                INSERT INTO learning_exercise(owner_key,skill,version,revision_id,stage,started_at)
                VALUES(?,?,?,?,?,?) ON CONFLICT (owner_key, skill, version, stage)
                DO UPDATE SET revision_id=EXCLUDED.revision_id, started_at=EXCLUDED.started_at, skipped_at=NULL
                WHERE learning_exercise.stage='A' AND learning_exercise.completed_at IS NULL
                  AND learning_exercise.revision_id<>EXCLUDED.revision_id
                """, OwnerContext.current(), skill, version, revision, stage, now);
    }

    public void predict(Exercise exercise, int number) {
        jdbc.update("""
                UPDATE learning_exercise SET prediction=?
                WHERE owner_key=? AND skill=? AND version=? AND stage=? AND completed_at IS NULL AND prediction IS NULL
                """, number, OwnerContext.current(), exercise.skill(), exercise.version(), exercise.stage());
    }

    public void mark(Exercise exercise, boolean hint, long now, Integer prediction, String choice) {
        jdbc.update("""
                UPDATE learning_exercise SET prediction=coalesce(prediction, ?), choice=?,
                    hinted_at=CASE WHEN ? THEN coalesce(hinted_at, ?) ELSE hinted_at END,
                    skipped_at=CASE WHEN ? THEN skipped_at ELSE coalesce(skipped_at, ?) END
                WHERE owner_key=? AND skill=? AND version=? AND revision_id=? AND stage=? AND completed_at IS NULL
                """, prediction, choice, hint, now, hint, now, OwnerContext.current(), exercise.skill(), exercise.version(),
                exercise.revisionId(), exercise.stage());
    }

    public void finish(Exercise exercise, long now, Integer prediction, String choice, boolean correct, Boolean confidence) {
        jdbc.update("""
                UPDATE learning_exercise SET completed_at=?, prediction=?, choice=?, correct=?, confidence=?
                WHERE owner_key=? AND skill=? AND version=? AND revision_id=? AND stage=? AND completed_at IS NULL
                """, now, prediction, choice, correct, confidence, OwnerContext.current(), exercise.skill(), exercise.version(),
                exercise.revisionId(), exercise.stage());
    }
}
