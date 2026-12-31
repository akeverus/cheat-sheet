package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.feature.learning.LearningService.Path;
import com.cheatsheet.quiz.persistence.LearningRepository.Dismissal;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class NextStepTest {
    private final Source fresh = new Source("test", 1, 1, null, null, null, null, null, null);
    private final Source wrong = new Source("test", 2, 1, false, 1L, 2L, false, true, 1L);
    private final Exercise done = new Exercise("sql", 1, 1, "B", 1, null, null, 3L, null, "A", true, null);

    @Test
    void routeAndCardUseTheSameLatestAnswerForTheCurrentRevision() {
        var diagnostic = new Exercise("sql", 1, 1, "A", 2, null, null, 3L, null, "1", true, true);
        var path = new Path(SqlCases.skill(), wrong, diagnostic, null, null, 5);
        assertThat(path.sourceStatus()).isEqualTo("Верно в диагностике");
        assertThat(NextStep.choose(List.of(path), List.of()).orElseThrow().reason()).contains("Первый шаг пройден");
        var later = new Source("test", 2, 1, false, 1L, 2L, false, true, 4L);
        var retry = new Path(SqlCases.skill(), later, diagnostic, null, null, 5);
        assertThat(retry.sourceStatus()).isEqualTo("Ошибка");
        assertThat(NextStep.choose(List.of(retry), List.of()).orElseThrow().reason()).contains("уверен");
    }

    @Test
    void noCyclesAfterDismissalsAndNoUnstudiedPrerequisites() {
        var paths = LearningCatalog.SKILLS.stream().map(s -> new Path(s, fresh, null, null, null, 10)).toList();
        var skipped = new ArrayList<Dismissal>();
        for (int i = 0; i < 6; i++) {
            var step = NextStep.choose(paths, skipped).orElseThrow();
            assertThat(step.dismissal().skill()).isNotIn("replication", "transactions", "rabbitmq", "redis");
            assertThat(skipped).doesNotContain(step.dismissal());
            skipped.add(step.dismissal());
        }
        assertThat(NextStep.choose(paths, skipped)).isEmpty();
    }

    @Test
    void continuingAfterAHintDoesNotOfferAnIndependentAttempt() {
        long now = LearningService.WEEK + 5;
        var hinted = new Exercise("sql", 1, 1, "C", now, now, null, null, null, null, null, null);
        var path = new Path(SqlCases.skill(), wrong, null, done, hinted, now);
        var step = NextStep.choose(List.of(path), List.of()).orElseThrow();
        assertThat(step.reason()).contains("Подсказка уже открыта").doesNotContain("без подсказки");
        assertThat(step.url()).isEqualTo("/learning/sql/C");
        var answered = new Exercise("sql", 1, 1, "C", now, now, null, now, null, "A", false, null);
        path = new Path(SqlCases.skill(), wrong, null, done, answered, now);
        assertThat(NextStep.choose(List.of(path), List.of()).orElseThrow().reason()).contains("с подсказкой");
    }

    @Test
    void independentTaskThenConfidentMistakeThenScheduledRepeat() {
        var sql = new Path(SqlCases.skill(), wrong, null, done, null, LearningService.WEEK + 3);
        var kafka = new Path(KafkaCases.skill(), wrong, null, null, null, 10);
        assertThat(NextStep.choose(List.of(kafka, sql), List.of()).orElseThrow().action()).isEqualTo("C");
        var repeat = new Path(SqlCases.skill(), wrong, null, done, null, 7);
        var step = NextStep.choose(List.of(repeat, kafka), List.of()).orElseThrow();
        assertThat(step.reason()).contains("уверен");
        assertThat(NextStep.choose(List.of(repeat, kafka), List.of(step.dismissal())).orElseThrow().action()).isEqualTo("review");
    }

    @Test
    void theoryInSameTabKeepsTheLinkBackToPractice() {
        long now = LearningService.WEEK + 5;
        var failed = new Exercise("sql", 1, 1, "C", now, now, null, now, null, "B", false, null);
        var path = new Path(SqlCases.skill(), wrong, null, done, failed, now);
        var step = NextStep.choose(List.of(path), List.of()).orElseThrow();
        assertThat(step.url()).isEqualTo("/theory?questionId=2");
    }
}
