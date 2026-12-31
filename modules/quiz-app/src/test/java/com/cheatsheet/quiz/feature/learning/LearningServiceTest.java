package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.persistence.LearningRepository;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LearningServiceTest {
    private final LearningRepository repository = mock(LearningRepository.class);
    private final Skill skill = KafkaCases.skill();
    private final Source wrong = new Source(skill.slug(), 12, 34, false, 90L, 101L, false, null, 90L);
    private final Exercise completed = new Exercise(skill.id(), 1, 34, "B", 91, null, null, 100L, 42, "B", false, null);

    @Test
    void firstCompletionUnlocksAtExactly168HoursEvenAfterMistake() {
        when(repository.sources(anyCollection())).thenReturn(List.of(wrong));
        when(repository.exercises()).thenReturn(List.of(completed));
        long due = 100L + 168 * 3600;
        var before = service(due - 1);
        assertThat(before.path("kafka").cAvailable()).isFalse();
        for (String action : List.of("start", "hint", "answer", "skip")) {
            assertThat(before.act("kafka", 1, "C", action, null, "A")).isFalse();
        }
        verify(repository, never()).start("kafka", 1, 34, "C", due - 1);
        var ready = service(due);
        assertThat(ready.path("kafka").cAvailable()).isTrue();
        assertThat(ready.act("kafka", 1, "C", "start", null, null)).isTrue();
        verify(repository).start("kafka", 1, 34, "C", due);
    }

    @Test
    void differentVersionOrSkipsDoNotStartCountdown() {
        when(repository.sources(anyCollection())).thenReturn(List.of(wrong));
        var skipped = new Exercise("kafka", 1, 34, "B", 91, 92L, 93L, null, null, null, null, null);
        var old = new Exercise("kafka", 0, 34, "B", 91, null, null, 100L, 41, "B", true, null);
        when(repository.exercises()).thenReturn(List.of(skipped, old));
        var service = service(1_000_000);
        assertThat(service.path("kafka").cAvailable()).isFalse();
        assertThat(service.act("kafka", 0, "B", "answer", 41, "B")).isFalse();
        assertThat(service.act("kafka", 1, "B", "answer", null, "A")).isFalse();
        assertThat(service.act("kafka", 1, "B", "predict", 42, null)).isTrue();
        verify(repository).predict(skipped, 42);
        var predicted = new Exercise("kafka", 1, 34, "B", 91, 92L, 93L, null, 42, null, null, null);
        when(repository.exercises()).thenReturn(List.of(predicted));
        assertThat(service.act("kafka", 1, "B", "answer", 41, "B")).isTrue();
        verify(repository).finish(predicted, 1_000_000, 42, "B", false, null);
    }

    @Test
    void noAnswerMeansNoFollowUp() {
        when(repository.sources(anyCollection())).thenReturn(List.of(new Source(skill.slug(), 12, 34, null, null, null, null, null, null)));
        assertThat(service(200).act("kafka", 1, "B", "start", null, null)).isFalse();
    }

    private LearningService service(long seconds) {
        return new LearningService(repository, Clock.fixed(Instant.ofEpochSecond(seconds), ZoneOffset.UTC));
    }
}
