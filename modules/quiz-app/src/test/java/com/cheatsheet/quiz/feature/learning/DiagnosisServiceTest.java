package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class DiagnosisServiceTest {
    @Test
    void distinguishesConfidenceFromCorrectnessAndDoesNotInferGuessing() {
        var feedback = Set.of(response(true, true), response(false, true),
                response(true, false), response(false, false), response(true, null), response(false, null));
        assertThat(feedback).hasSize(6).noneMatch(text -> text.contains("угад"));
        assertThat(response(false, true)).contains("Уверенная ошибка");
        assertThat(response(true, false)).contains("сомнением");
        assertThat(response(true, null)).contains("без отметки");
    }

    @Test
    void skipCanBeResumedWithoutAnIncorrectMark() {
        var skipped = new Exercise("sql", 1, 42, "A", 10, null, 11L, null, null, null, null, null);
        var item = new DiagnosisService.Item("sql", "SQL", 1, source(42), skipped);
        assertThat(item.pending()).isFalse();
        assertThat(skipped.finished()).isFalse();
        assertThat(item.feedback()).isEqualTo("Отложено");
    }

    @Test
    void oldSelectionNeverLabelsNewOptions() {
        var saved = new Exercise("sql", 1, 42, "A", 10, null, null, 11L, null, "2", true, true);
        var item = new DiagnosisService.Item("sql", "SQL", 1, source(43), saved);
        assertThat(item.previousRevision()).isTrue();
        assertThat(item.feedback()).contains("прежней редакции");
    }

    private Source source(long revision) {
        return new Source("sql", 10L, revision, null, null, null, null, null, null);
    }

    private String response(boolean correct, Boolean confidence) {
        var answer = new Exercise("sql", 1, 42, "A", 10, null, null, 11L, null, "2", correct, confidence);
        return new DiagnosisService.Item("sql", "SQL", 1, source(42), answer).feedback();
    }
}
