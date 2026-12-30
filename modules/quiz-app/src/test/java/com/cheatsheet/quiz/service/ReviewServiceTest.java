package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import com.cheatsheet.quiz.domain.FlashcardGrade;
import com.cheatsheet.quiz.domain.FsrsRating;
import com.cheatsheet.quiz.domain.FsrsState;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.QuestionType;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.feature.interview.service.review.AttemptRecorder;
import com.cheatsheet.quiz.feature.interview.service.review.FsrsService;
import com.cheatsheet.quiz.feature.interview.service.review.ReviewService;
import com.cheatsheet.quiz.feature.interview.service.review.SpacedRepetitionService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.cheatsheet.quiz.persistence.ReviewStateRepository;
import com.cheatsheet.quiz.persistence.UserTopicStatsRepository;
import com.cheatsheet.quiz.service.event.AnswerEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    @Mock
    private ReviewStateRepository reviewStateRepository;
    @Mock
    private SpacedRepetitionService spacedRepetitionService;
    @Mock
    private FsrsService fsrsService;
    @Mock
    private UserTopicStatsRepository userTopicStatsRepository;
    @Mock
    private QuestionRepository questionRepository;
    @Mock
    private AttemptRecorder attemptRecorder;
    @Mock
    private ApplicationEventPublisher eventPublisher;
    @Mock
    private AppProperties appProperties;

    private ReviewService reviewService;

    @BeforeEach
    void setUp() {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-03-02T00:00:00Z"), ZoneOffset.UTC);
        // По умолчанию планировщик — SM-2 (текущее поведение). lenient: не все тесты
        // ходят в applyAnswer/applyUnknown.
        lenient().when(appProperties.getScheduling()).thenReturn(new AppProperties.Scheduling());
        reviewService = new ReviewService(
                reviewStateRepository,
                spacedRepetitionService,
                fsrsService,
                userTopicStatsRepository,
                questionRepository,
                attemptRecorder,
                eventPublisher,
                appProperties,
                fixedClock
        );
    }

    private void useFsrsAlgorithm() {
        AppProperties.Scheduling fsrs = new AppProperties.Scheduling();
        fsrs.setAlgorithm("fsrs");
        when(appProperties.getScheduling()).thenReturn(fsrs);
    }

    @Test
    void applyAnswerUpdatesReviewStateAndTopicStats() {
        Question question = sampleQuestion(10L);
        ReviewState updated = new ReviewState(10L, 1, 1, 2.6, 1_777_777L, ReviewResult.CORRECT, 1, 0);

        when(reviewStateRepository.findByQuestionId(10L)).thenReturn(Optional.empty());
        when(spacedRepetitionService.applyAnswer(any(ReviewState.class), eq(true))).thenReturn(updated);

        ReviewState result = reviewService.applyAnswer(question, true, null);

        assertThat(result).isEqualTo(updated);
        verify(reviewStateRepository).update(updated);
        verify(userTopicStatsRepository).recordAnswer("topic", true);
    }

    @Test
    void applyAnswerWithFsrsSchedulesAndPersistsFsrsState() {
        useFsrsAlgorithm();
        Question question = sampleQuestion(20L);
        when(reviewStateRepository.findByQuestionId(20L)).thenReturn(Optional.empty());
        when(reviewStateRepository.findFsrsState(20L)).thenReturn(Optional.empty());
        FsrsService.Result scheduled = FsrsService.Result.builder()
                .stability(4.0).difficulty(5.0).lapses(0)
                .intervalDays(4).nextReviewAt(1_800_345_600L).lastReviewedAt(1_800_000_000L)
                .build();
        when(fsrsService.schedule(any(FsrsState.class), eq(FsrsRating.GOOD), anyLong())).thenReturn(scheduled);

        ReviewState display = reviewService.applyAnswer(question, true, null);

        ArgumentCaptor<FsrsState> captor = ArgumentCaptor.forClass(FsrsState.class);
        verify(reviewStateRepository).updateFsrs(captor.capture(), eq(1_800_345_600L), eq(ReviewResult.CORRECT), eq(1), eq(0));
        FsrsState persisted = captor.getValue();
        assertThat(persisted.stability()).isEqualTo(4.0);
        assertThat(persisted.difficulty()).isEqualTo(5.0);
        assertThat(persisted.algoVersion()).isEqualTo(FsrsService.ALGO_VERSION);
        // FSRS-путь НЕ трогает SM-2-колонки.
        verify(reviewStateRepository, never()).update(any());
        verify(userTopicStatsRepository).recordAnswer("topic", true);
        assertThat(display.nextReviewAt()).isEqualTo(1_800_345_600L);
        assertThat(display.intervalDays()).isEqualTo(4);
    }

    @ParameterizedTest
    @CsvSource({"CORRECT, GOOD, 0, 4", "UNKNOWN, AGAIN, 17, 1"})
    void fsrsReplayAndUnknownUseScheduledDaysWithoutRescheduling(
            ReviewResult outcome, FsrsRating rating, int sm2Days, int expectedDays) {
        useFsrsAlgorithm();
        var scheduled = new FsrsService().schedule(new FsrsState(22L, null, null, 0, null, null),
                rating, 1_800_000_000L);
        var stored = new ReviewState(22L, 0, sm2Days, 2.5, scheduled.nextReviewAt(), outcome, 1, 0);
        when(reviewStateRepository.findScheduleByQuestionId(22L)).thenReturn(Optional.of(
                new ReviewStateRepository.ReviewSchedule(stored, scheduled.lastReviewedAt())));

        assertThat(reviewService.currentState(22L)).isEqualTo(stored.withIntervalDays(expectedDays));
        verifyNoInteractions(fsrsService, spacedRepetitionService, userTopicStatsRepository, eventPublisher);
        verify(reviewStateRepository, never()).updateFsrs(any(), anyLong(), any(), anyInt(), anyInt());
        verify(reviewStateRepository, never()).update(any());
    }

    @Test
    void fsrsKeepsTheExistingScheduleBeforeFirstGradeAndAfterReset() {
        useFsrsAlgorithm();
        var before = new ReviewState(22L, 2, 6, 2.5, 1_800_000_000L, ReviewResult.CORRECT, 2, 0);
        var reset = new ReviewState(23L, 0, 0, 2.5, 1_800_000_000L, ReviewResult.RESET, 0, 0);
        when(reviewStateRepository.findScheduleByQuestionId(22L)).thenReturn(Optional.of(
                new ReviewStateRepository.ReviewSchedule(before, null)));
        when(reviewStateRepository.findScheduleByQuestionId(23L)).thenReturn(Optional.of(
                new ReviewStateRepository.ReviewSchedule(reset, 1_799_654_400L)));

        assertThat(reviewService.currentState(22L)).isEqualTo(before);
        assertThat(reviewService.currentState(23L)).isEqualTo(reset);
    }

    @Test
    void sm2ReplayKeepsTheStoredInterval() {
        var stored = new ReviewState(22L, 2, 6, 2.5, 1_800_000_000L, ReviewResult.CORRECT, 2, 0);
        when(reviewStateRepository.findByQuestionId(22L)).thenReturn(Optional.of(stored));

        assertThat(reviewService.currentState(22L)).isEqualTo(stored);
        verify(reviewStateRepository, never()).findScheduleByQuestionId(anyLong());
    }

    @Test
    void fsrsErrorLeavesPreviouslyMasteredSm2CounterUnchanged() {
        useFsrsAlgorithm();
        var previous = new ReviewState(22L, 3, 6, 2.5, 1_700_000_000L, ReviewResult.CORRECT, 3, 0);
        when(reviewStateRepository.findByQuestionId(22L)).thenReturn(Optional.of(previous));
        when(reviewStateRepository.findFsrsState(22L)).thenReturn(Optional.of(
                new FsrsState(22L, 4.0, 5.0, 0, FsrsService.ALGO_VERSION, 1_700_000_000L)));
        when(fsrsService.schedule(any(), eq(FsrsRating.AGAIN), anyLong())).thenReturn(FsrsService.Result.builder()
                .stability(0.5).difficulty(7.0).lapses(1).intervalDays(1)
                .nextReviewAt(1_800_086_400L).lastReviewedAt(1_800_000_000L).build());

        var result = reviewService.applyAnswer(sampleQuestion(22L), false, null);

        assertThat(result.repetitions()).isEqualTo(3);
        assertThat(result.wrongCount()).isEqualTo(1);
        verify(reviewStateRepository, never()).update(any());
    }

    @Test
    void applyUnknownWithFsrsUsesAgainRatingAndUnknownResult() {
        useFsrsAlgorithm();
        Question question = sampleQuestion(21L);
        when(reviewStateRepository.findByQuestionId(21L)).thenReturn(Optional.empty());
        when(reviewStateRepository.findFsrsState(21L)).thenReturn(Optional.empty());
        FsrsService.Result scheduled = FsrsService.Result.builder()
                .stability(0.5).difficulty(7.0).lapses(1)
                .intervalDays(1).nextReviewAt(1_800_086_400L).lastReviewedAt(1_800_000_000L)
                .build();
        when(fsrsService.schedule(any(FsrsState.class), eq(FsrsRating.AGAIN), anyLong())).thenReturn(scheduled);

        reviewService.applyUnknown(question);

        verify(reviewStateRepository).updateFsrs(any(FsrsState.class), eq(1_800_086_400L), eq(ReviewResult.UNKNOWN), eq(0), eq(1));
        verify(userTopicStatsRepository).recordAnswer("topic", false);
    }

    @Test
    void applyUnknownUpdatesReviewStateAndRecordsIncorrectTopicStat() {
        Question question = sampleQuestion(15L);
        ReviewState updated = new ReviewState(15L, 0, 1, 2.1, 1_900_000L, ReviewResult.UNKNOWN, 0, 1);

        when(reviewStateRepository.findByQuestionId(15L)).thenReturn(Optional.empty());
        when(spacedRepetitionService.applyUnknown(any(ReviewState.class))).thenReturn(updated);

        ReviewState result = reviewService.applyUnknown(question);

        assertThat(result).isEqualTo(updated);
        verify(reviewStateRepository).update(updated);
        verify(userTopicStatsRepository).recordAnswer("topic", false);
    }

    @Test
    void updateConfidenceThrowsWhenNoPreviousAnswer() {
        when(questionRepository.findById(10L)).thenReturn(Optional.of(sampleQuestion(10L)));
        when(reviewStateRepository.findByQuestionId(10L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> reviewService.updateConfidence(10L, 4))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("до первого ответа");
        verify(reviewStateRepository, never()).update(any());
    }

    @Test
    void updateConfidenceAdjustsEaseForBoundedGrade() {
        ReviewState current = new ReviewState(11L, 1, 1, 2.5, 1_700_000_000L, ReviewResult.CORRECT, 1, 0);
        when(questionRepository.findById(11L)).thenReturn(Optional.of(sampleQuestion(11L)));
        when(reviewStateRepository.findByQuestionId(11L)).thenReturn(Optional.of(current));

        reviewService.updateConfidence(11L, 3);

        ArgumentCaptor<ReviewState> stateCaptor = ArgumentCaptor.forClass(ReviewState.class);
        verify(reviewStateRepository).update(stateCaptor.capture());
        double expectedEase = Math.max(
                1.3,
                current.easeFactor() + SpacedRepetitionService.computeEaseDelta(3) - SpacedRepetitionService.computeEaseDelta(5)
        );
        assertThat(stateCaptor.getValue().easeFactor()).isEqualTo(expectedEase);
    }

    @Test
    void submitFlashcardGradePublishesAnswerEventWhenQuestionExists() {
        ReviewState updated = new ReviewState(12L, 2, 6, 2.3, 1_800_000_000L, ReviewResult.CORRECT, 2, 0);
        when(reviewStateRepository.findByQuestionId(12L)).thenReturn(Optional.empty());
        when(spacedRepetitionService.applyAnswer(any(ReviewState.class), eq(true), eq(5))).thenReturn(updated);
        when(questionRepository.findById(12L)).thenReturn(Optional.of(sampleQuestion(12L)));

        when(attemptRecorder.tryClaimIdempotencyKey("skip-card-1")).thenReturn(true, false);

        assertThat(reviewService.submitFlashcardGrade(12L, true, 5, "card-1")).contains(sampleQuestion(12L));
        assertThat(reviewService.submitFlashcardGrade(12L, false, 1, "card-1")).isEmpty();
        verify(questionRepository).findById(12L);

        var saved = ArgumentCaptor.forClass(ReviewState.class);
        verify(reviewStateRepository).update(saved.capture());
        assertThat(saved.getValue().correctCount()).isZero();
        assertThat(saved.getValue().wrongCount()).isZero();
        assertThat(saved.getValue().lastResult()).isEqualTo(ReviewResult.SELF_ASSESSED);
        verify(attemptRecorder).record(12L, AttemptOutcome.SELF_ASSESSED, 5, null, null, null, "skip-card-1");
        assertThat(saved.getValue().nextReviewAt()).isEqualTo(updated.nextReviewAt());
        verifyNoInteractions(userTopicStatsRepository, fsrsService);
        verify(eventPublisher).publishEvent(any(AnswerEvent.class));
    }

    @ParameterizedTest
    @CsvSource({"1, AGAIN", "2, HARD", "3, GOOD", "4, EASY"})
    void flashcardUsesConfiguredFsrsWithoutChangingTestScores(int button, FsrsRating rating) {
        useFsrsAlgorithm();
        var previous = new ReviewState(22L, 3, 6, 2.5, 1_700_000_000L, ReviewResult.WRONG, 3, 1);
        var memory = new FsrsState(22L, 4.0, 5.0, 0, FsrsService.ALGO_VERSION, 1_700_000_000L);
        when(questionRepository.findById(22L)).thenReturn(Optional.of(sampleQuestion(22L)));
        when(reviewStateRepository.findByQuestionId(22L)).thenReturn(Optional.of(previous));
        when(reviewStateRepository.findFsrsState(22L)).thenReturn(Optional.of(memory));
        when(fsrsService.schedule(eq(memory), eq(rating), anyLong())).thenReturn(FsrsService.Result.builder()
                .stability(2.5).difficulty(6.0).lapses(1).intervalDays(2)
                .nextReviewAt(1_800_172_800L).lastReviewedAt(1_800_000_000L).build());

        int grade = FlashcardGrade.toSm2Grade(button);
        when(attemptRecorder.tryClaimIdempotencyKey("skip-card-2")).thenReturn(true);
        reviewService.submitFlashcardGrade(22L, FlashcardGrade.isCorrect(button), grade, "card-2");

        verify(reviewStateRepository).updateFsrs(
                eq(new FsrsState(22L, 2.5, 6.0, 1, FsrsService.ALGO_VERSION, 1_800_000_000L)),
                eq(1_800_172_800L), eq(ReviewResult.SELF_ASSESSED), eq(3), eq(1));
        verify(attemptRecorder).record(22L, AttemptOutcome.SELF_ASSESSED, grade, null, null, null, "skip-card-2");
        verify(reviewStateRepository, never()).update(any());
        verifyNoInteractions(userTopicStatsRepository, spacedRepetitionService);
    }

    private Question sampleQuestion(long id) {
        return Question.builder()
                .id(id)
                .slug("slug-" + id)
                .sourceSlug("source-" + id)
                .filePath("topic.md")
                .topic("topic")
                .questionText("What is Java?")
                .answerMarkdown("Java is a language")
                .important(false)
                .sourceHash("hash")
                .questionType(QuestionType.TEXT)
                .codeSnippet(null)
                .diagramMermaid(null)
                .takeaway(null)
                .build();
    }
}
