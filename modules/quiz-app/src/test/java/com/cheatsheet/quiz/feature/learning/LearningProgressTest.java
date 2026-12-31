package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.feature.learning.LearningProgress.Ratio;
import com.cheatsheet.quiz.feature.learning.LearningService.Path;
import com.cheatsheet.quiz.persistence.LearningProgressRepository.Show;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static com.cheatsheet.quiz.feature.learning.LearningService.WEEK;
import static org.assertj.core.api.Assertions.assertThat;

class LearningProgressTest {
    private static final long FINISHED = 100;
    private static final long DUE = FINISHED + WEEK;
    private static final long END = FINISHED + 2 * WEEK;
    private static final Skill KAFKA = KafkaCases.skill();

    @Test
    void sixReturnsIncludeOneHintAndFourCorrectIndependentAnswers() {
        var paths = IntStream.range(0, 10).mapToObj(i -> {
            Skill skill = LearningCatalog.SKILLS.get(i);
            var b = exercise(skill, "B", 10, FINISHED, true, null, null);
            var c = i >= 6 ? null : exercise(skill, "C", DUE, DUE + 1, i != 4, i == 5 ? DUE : null, null);
            return path(skill, null, b, c, END);
        }).toList();

        var report = LearningProgress.calculate(paths, List.of());
        assertThat(report.available()).isEqualTo(new Ratio(10, 10));
        assertThat(report.started()).isEqualTo(new Ratio(6, 10));
        assertThat(report.completed()).isEqualTo(new Ratio(6, 6));
        assertThat(report.returned()).isEqualTo(new Ratio(6, 10));
        assertThat(report.missed()).isEqualTo(new Ratio(4, 10));
        assertThat(report.delayed().independent()).isEqualTo(new Ratio(4, 5));
        assertThat(report.delayed().assisted()).isEqualTo(new Ratio(1, 1));
        assertThat(report.delayed().hints()).isEqualTo(new Ratio(1, 6));
    }

    @Test
    void coverageCountsSkillsOnceRegardlessOfCorrectnessOrRepeat() {
        var show = new Show("kafka", 1, 2L, false, true, 1, false);
        var repeat = new Show("kafka", WEEK + 2, WEEK + 3, true, null, 0, false);
        var report = LearningProgress.calculate(List.of(path(KAFKA, null, null, null, END)),
                List.of(show, repeat));
        assertThat(report.coverage()).isEqualTo(new Ratio(1, 10));
        assertThat(report.initial()).isEqualTo(new Ratio(0, 1));
        assertThat(report.repeat()).isEqualTo(new Ratio(1, 1));
        assertThat(report.delayed().independent().label()).isEqualTo("Пока нет данных");
    }

    @Test
    void noObservationIsNeitherSuccessNorError() {
        var empty = LearningProgress.calculate(List.of(), List.of());
        assertThat(empty.coverage()).isEqualTo(new Ratio(0, 10));
        assertThat(empty.initial().label()).isEqualTo("Пока нет данных");
        assertThat(empty.returned().label()).isEqualTo("Пока нет данных");
        assertThat(empty.delayed().independent().label()).isEqualTo("Пока нет данных");
        assertThat(empty.confidence().wrongConfident().label()).isEqualTo("Пока нет данных");
        assertThat(new Ratio(0, 1).label()).isEqualTo("0/1");
    }

    @Test
    void onlyCompletedBStartsClockAndBothBoundariesUseSeconds() {
        var unfinished = exercise(KAFKA, "B", 5, null, null, null, null);
        var pending = path(KAFKA, null, unfinished, null, END);
        assertThat(LearningProgress.calculate(List.of(pending), List.of()).available()).isEqualTo(new Ratio(0, 0));
        var early = exercise(KAFKA, "C", DUE - 1, DUE, true, null, null);
        assertThat(delayed(early, END).started()).isEqualTo(new Ratio(0, 1));

        var onTime = exercise(KAFKA, "C", DUE, END, true, null, null);
        assertThat(delayed(onTime, DUE - 1).available()).isEqualTo(new Ratio(0, 1));
        assertThat(delayed(onTime, DUE - 1).skills().get(0).startDelay()).isNull();
        assertThat(delayed(null, DUE).available()).isEqualTo(new Ratio(1, 1));
        assertThat(delayed(null, END - 1).returned()).isEqualTo(new Ratio(0, 0));
        var report = delayed(onTime, END);
        assertThat(report.returned()).isEqualTo(new Ratio(1, 1));
        assertThat(report.lateStarts()).isEqualTo(new Ratio(0, 1));
        assertThat(report.lateAnswers()).isEqualTo(new Ratio(1, 1));
        assertThat(report.skills().get(0).startDelay()).isEqualTo("168 ч 0 мин 0 с");
        assertThat(report.skills().get(0).answerDelay()).isEqualTo("336 ч 0 мин 0 с");

        var late = delayed(exercise(KAFKA, "C", END, END, true, null, null), END);
        assertThat(late.returned()).isEqualTo(new Ratio(0, 1));
        assertThat(late.lateStarts()).isEqualTo(new Ratio(1, 1));
        assertThat(late.delayed().independent()).isEqualTo(new Ratio(1, 1));
    }

    @Test
    void startedAndPostponedCountsAsReturnButNeverAsIncorrect() {
        var postponed = new Exercise("kafka", 1, 34, "C", END - 1, END - 1, END, null, null, "B", null, null);
        var report = delayed(postponed, END);
        assertThat(report.returned()).isEqualTo(new Ratio(1, 1));
        assertThat(report.delayed().assisted()).isEqualTo(new Ratio(0, 0));
        assertThat(report.delayed().hints()).isEqualTo(new Ratio(1, 1));
        assertThat(report.delayed().skipped()).isEqualTo(new Ratio(1, 1));
        assertThat(report.completed()).isEqualTo(new Ratio(0, 1));
    }

    @Test
    void diagnosticAndPracticeShareOneFirstAnswerAndOnlyFirstRepeatAfterFullPause() {
        var diagnostic = exercise(KAFKA, "A", 1, 3L, false, null, true);
        var b = exercise(KAFKA, "B", 3, FINISHED, true, null, null);
        var history = List.of(
                new Show("kafka", 5, 6L, true, null, 0, false),
                new Show("kafka", 10, null, null, null, null, true),
                new Show("kafka", 20, null, null, null, null, false),
                new Show("kafka", WEEK + 19, WEEK + 20, false, true, 2, false),
                new Show("kafka", 2 * WEEK + 19, 2 * WEEK + 20, true, false, 0, false),
                new Show("kafka", 3 * WEEK + 19, 3 * WEEK + 20, false, true, 1, false));
        var report = LearningProgress.calculate(List.of(path(KAFKA, diagnostic, b, null, 4 * WEEK)), history);
        assertThat(report.initial()).isEqualTo(new Ratio(0, 1));
        assertThat(report.repeat()).isEqualTo(new Ratio(1, 1));
        assertThat(report.confidence().marked()).isEqualTo(new Ratio(2, 2));
        assertThat(report.confidence().wrongConfident()).isEqualTo(new Ratio(1, 1));
        assertThat(report.confidence().correctUnsure()).isEqualTo(new Ratio(1, 1));
        assertThat(report.afterMistake()).isEqualTo(new Ratio(1, 1));
        assertThat(report.skippedA()).isEqualTo(new Ratio(1, 7));
        assertThat(report.unansweredA()).isEqualTo(new Ratio(2, 7));
        assertThat(report.skills().get(0).alternatives()).containsExactly("№ 1 · 2/5", "№ 2 · 2/5", "№ 3 · 1/5");
    }

    @Test
    void firstGradedAnswerWinsAcrossTabsAndUnmarkedDoesNotMeanUnsure() {
        var olderTab = exercise(KAFKA, "A", 1, 9L, false, null, true);
        var b = exercise(KAFKA, "B", 5, FINISHED, true, null, null);
        var report = LearningProgress.calculate(List.of(path(KAFKA, olderTab, b, null, END)),
                List.of(new Show("kafka", 2, 4L, true, null, 0, false)));
        assertThat(report.initial()).isEqualTo(new Ratio(1, 1));
        assertThat(report.confidence().unmarked()).isEqualTo(new Ratio(1, 1));
        assertThat(report.confidence().correctUnsure()).isEqualTo(new Ratio(0, 0));
        assertThat(report.afterMistake()).isEqualTo(new Ratio(0, 0));
    }

    @Test
    void hintedBAndStaleDiagnosisDoNotEnterIndependentAnswers() {
        var old = new Exercise("kafka", 1, 33, "A", 1, null, null, 2L, null, "1", true, true);
        var b = exercise(KAFKA, "B", 10, FINISHED, true, 11L, null);
        var report = LearningProgress.calculate(List.of(path(KAFKA, old, b, null, END)),
                List.of(new Show("kafka", 3, 4L, false, false, 1, false)));
        assertThat(report.initial()).isEqualTo(new Ratio(0, 1));
        assertThat(report.confidence().wrongUnsure()).isEqualTo(new Ratio(1, 1));
        assertThat(report.afterMistake()).isEqualTo(new Ratio(0, 0));
        assertThat(report.immediate().assisted()).isEqualTo(new Ratio(1, 1));
    }

    private LearningProgress delayed(Exercise c, long now) {
        var b = exercise(KAFKA, "B", 5, FINISHED, false, null, null);
        return LearningProgress.calculate(List.of(path(KAFKA, null, b, c, now)), List.of());
    }

    private Path path(Skill skill, Exercise diagnostic, Exercise b, Exercise c, long now) {
        var source = new Source(skill.slug(), 12, 34, null, null, null, null, null, null);
        return new Path(skill, source, diagnostic, b, c, now);
    }

    private Exercise exercise(Skill skill, String stage, long start, Long finish, Boolean correct, Long hint, Boolean confidence) {
        return new Exercise(skill.id(), skill.version(), 34, stage, start, hint, null, finish, null,
                "A".equals(stage) ? "1" : "B", correct, confidence);
    }
}
