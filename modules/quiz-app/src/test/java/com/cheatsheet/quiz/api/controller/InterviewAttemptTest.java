package com.cheatsheet.quiz.api.controller;

import com.cheatsheet.quiz.TestQuestionBuilder;
import com.cheatsheet.quiz.api.mapper.request.ApiRequestMapper;
import com.cheatsheet.quiz.api.mapper.request.MvcAnswerRequestMapper;
import com.cheatsheet.quiz.api.mapper.request.MvcRequestMapper;
import com.cheatsheet.quiz.api.mapper.view.MvcModelAttributeMapper;
import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import com.cheatsheet.quiz.common.constants.QuizConstants;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.Attempt;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.domain.UserExperience;
import com.cheatsheet.quiz.feature.interview.controller.HttpSessionStateService;
import com.cheatsheet.quiz.feature.interview.controller.InterviewApiController;
import com.cheatsheet.quiz.feature.interview.controller.InterviewMvcController;
import com.cheatsheet.quiz.feature.interview.controller.InterviewSessionSupport;
import com.cheatsheet.quiz.feature.interview.controller.MvcNavigationService;
import com.cheatsheet.quiz.feature.interview.service.command.SubmitAnswerCommand;
import com.cheatsheet.quiz.feature.interview.service.core.InterviewService;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.flow.PauseService;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionFlowService;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionHistoryService;
import com.cheatsheet.quiz.feature.interview.service.page.AnswerPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.review.AttemptRecorder;
import com.cheatsheet.quiz.feature.interview.usecase.AnswerApiService;
import com.cheatsheet.quiz.feature.interview.usecase.mvc.InterviewFlowMvcService;
import com.cheatsheet.quiz.persistence.AttemptRepository;
import com.cheatsheet.quiz.persistence.PausedSessionRepository;
import com.cheatsheet.quiz.persistence.QuestionRevisionRepository;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.util.WebUtils;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeoutException;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class InterviewAttemptTest {
    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-03-02T00:00:00Z"), ZoneOffset.UTC);
    private final MockHttpSession http = new MockHttpSession();
    private final HttpSessionStateService state = new HttpSessionStateService(new CurrentUserAccessor(), new AppProperties());
    private final AttemptRepository attempts = mock(AttemptRepository.class);
    private final PausedSessionRepository paused = mock(PausedSessionRepository.class);
    private final InterviewService interview = mock(InterviewService.class);
    private final SimpleMeterRegistry metrics = new SimpleMeterRegistry();
    private final AttemptRecorder recorder = new AttemptRecorder(attempts, mock(QuestionRevisionRepository.class), CLOCK);
    private final InterviewSessionSupport support = new InterviewSessionSupport(interview, state, recorder,
            new SubmitAnswerCommand(interview, recorder, metrics), CLOCK, metrics);
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        http.setAttribute(WebUtils.SESSION_MUTEX_ATTRIBUTE, new Object());
        var keys = new HashSet<String>();
        when(attempts.tryClaimIdempotencyKey(anyString(), anyLong()))
                .thenAnswer(call -> keys.add(call.getArgument(0)));
        var question = TestQuestionBuilder.aQuestion().build();
        when(interview.submitUnknown(1L)).thenReturn(question);
        var correct = new AnswerOption(10L, 1L, "option", true, 0, "OPENAI", null);
        var review = new ReviewState(1L, 1, 1, 2.5, 100L, ReviewResult.CORRECT, 1, 0);
        when(interview.submitAnswer(1L, 10L, null)).thenReturn(new AnswerResult(
                question, List.of(correct), correct, correct, true, review, AnswerDisplayMode.FULL));
        var flow = new InterviewFlowMvcService(support, mock(SessionFlowService.class), state,
                new MvcNavigationService(), new MvcAnswerRequestMapper(), mock(MvcModelAttributeMapper.class),
                new MvcRequestMapper(), mock(AnswerPageService.class), new PauseService(paused, CLOCK),
                mock(SessionHistoryService.class), interview);
        var xp = mock(ExperienceService.class);
        when(xp.snapshot()).thenReturn(UserExperience.EMPTY);
        var facade = mock(InterviewFacade.class);
        when(facade.renderMarkdown(anyString())).thenReturn("answer");
        var answers = new AnswerApiService(support, facade, xp);
        var api = new InterviewApiController(answers, null, null, null, null, null, null, null, new ApiRequestMapper());
        mvc = MockMvcBuilders.standaloneSetup(new InterviewMvcController(null, flow, null), api).build();
    }

    private InterviewSession start(Long... questions) {
        var active = new InterviewSession(InterviewMode.MARATHON, List.of(questions), "java",
                false, false, false, CLOCK.instant());
        state.setInterviewSession(http, active);
        return active;
    }

    @Test
    void skipRetryIsRecordedOncePerInterviewEvenWithTheSameStartInstant() throws Exception {
        for (int i = 0; i < 2; i++) {
            InterviewSession active = start(1L);
            mvc.perform(post("/skip").session(http).param("questionId", "1")).andExpect(status().is3xxRedirection());
            mvc.perform(post("/skip").session(http).param("questionId", "1")).andExpect(status().is3xxRedirection());
            assertThat(active.getUnknown()).isOne();
        }
        verify(interview, times(2)).submitUnknown(1L);
        var rows = ArgumentCaptor.forClass(Attempt.class);
        verify(attempts, times(2)).insertIgnoreDuplicate(rows.capture());
        assertThat(rows.getAllValues()).extracting(Attempt::idempotencyKey).doesNotHaveDuplicates()
                .allSatisfy(key -> assertThat(key).hasSizeLessThanOrEqualTo(QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH));
        assertThat(rows.getAllValues()).extracting(Attempt::outcome)
                .containsExactly(AttemptOutcome.UNKNOWN, AttemptOutcome.UNKNOWN);
    }

    @Test
    void adjacentRepeatNeedsAnotherPresentationBeforeAcceptingAnotherSkip() {
        InterviewSession active = start(1L, 1L, 2L);
        support.markQuestionServed(http, active);
        support.processSkip(1L, http);
        support.processSkip(1L, http);
        assertThat(active.getIndex()).isOne();
        support.markQuestionServed(http, active);
        support.processSkip(1L, http);
        assertThat(active.getUnknown()).isEqualTo(2);
        verify(attempts, times(2)).insertIgnoreDuplicate(any());
    }

    @Test
    void retryFromRestoredSnapshotCannotCountTheSameSkipTwice() {
        InterviewSession original = start(1L, 2L);
        var pause = new PauseService(paused, CLOCK);
        pause.pause(original);
        var blob = ArgumentCaptor.forClass(byte[].class);
        verify(paused).save(blob.capture(), eq(InterviewMode.MARATHON), eq("java"), eq(2), eq(0), any());
        when(paused.findBlob()).thenReturn(Optional.of(blob.getValue()));

        support.processSkip(1L, http);
        InterviewSession restored = pause.resume().orElseThrow();
        state.setInterviewSession(http, restored);
        support.processSkip(1L, http);

        assertThat(original.getUnknown()).isOne();
        assertThat(restored.getUnknown()).isZero();
        assertThat(restored.getIndex()).isZero();
        verify(interview).submitUnknown(1L);
        verify(attempts).insertIgnoreDuplicate(any());
    }

    @Test
    void failedSkipWriteDoesNotAdvanceTheSession() {
        InterviewSession active = start(1L);
        support.markQuestionServed(http, active);
        when(attempts.insertIgnoreDuplicate(any())).thenThrow(new IllegalStateException("journal"));
        assertThatThrownBy(() -> support.processSkip(1L, http)).hasMessage("journal");
        assertThat(active.responseTimeMs(CLOCK.millis() + 20)).isEqualTo(20);
        assertThat(active.getIndex()).isZero();
        assertThat(active.getUnknown()).isZero();
        assertThat(metrics.get("attempt.journal.write.failure").counter().count()).isEqualTo(1);
    }

    @Test
    void latePageRenderDoesNotRestoreReplacedInterview() {
        InterviewSession previous = start(1L);
        InterviewSession current = start(2L);
        support.markQuestionServed(http, previous);
        assertThat(support.getSession(http)).isSameAs(current);
        assertThat(previous.takeResponseTimeMs(CLOCK.millis())).isNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {"/api/answer", "/answer", "/skip"})
    void pauseAndResumePreserveTheCommittedAnswer(String path) throws Exception {
        InterviewSession original = start(1L, 2L);
        var writing = new CountDownLatch(1);
        var release = new CountDownLatch(1);
        var pausing = new CountDownLatch(1);
        when(attempts.insertIgnoreDuplicate(any())).thenAnswer(call -> {
            writing.countDown();
            assertThat(release.await(10, SECONDS)).isTrue();
            return Optional.of(1L);
        });
        var executor = Executors.newFixedThreadPool(2);
        try {
            var submit = executor.submit(() -> {
                var request = post(path).session(http);
                if (path.startsWith("/api/")) {
                    request.contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                    {"questionId":1,"optionId":10,"clientAttemptId":"attempt-1"}
                                    """);
                } else {
                    request.param("questionId", "1").param("optionId", "10").param("clientAttemptId", "attempt-1");
                }
                return mvc.perform(request).andReturn().getResponse().getStatus();
            });
            assertThat(writing.await(5, SECONDS)).isTrue();
            var pause = executor.submit(() -> {
                pausing.countDown();
                mvc.perform(post("/pause").session(http)).andExpect(status().is3xxRedirection());
                var blob = ArgumentCaptor.forClass(byte[].class);
                verify(paused).save(blob.capture(), eq(InterviewMode.MARATHON), eq("java"), eq(2), eq(1), any());
                when(paused.findBlob()).thenReturn(Optional.of(blob.getValue()));
                mvc.perform(post("/resume").session(http)).andExpect(status().is3xxRedirection());
                return support.getSession(http);
            });
            assertThat(pausing.await(5, SECONDS)).isTrue();
            try {
                assertThatThrownBy(() -> pause.get(250, MILLISECONDS))
                        .isInstanceOf(TimeoutException.class);
            } finally {
                release.countDown();
            }
            assertThat(submit.get(5, SECONDS)).isEqualTo(path.equals("/skip") ? 302 : 200);
            var resumed = pause.get(5, SECONDS);
            assertThat(support.getSession(http)).isSameAs(resumed).isNotSameAs(original);
            assertThat(resumed.currentQuestionId()).isEqualTo(2L);
            assertThat(resumed.getAnswerHistory()).hasSize(1);
            assertThat(resumed.getUnknown()).isEqualTo(path.equals("/skip") ? 1 : 0);
            verify(attempts).insertIgnoreDuplicate(any());
        } finally {
            release.countDown();
            executor.shutdownNow();
        }
    }
}
