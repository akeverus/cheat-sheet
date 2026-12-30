package com.cheatsheet.quiz.api.controller;

import com.cheatsheet.quiz.TestQuestionBuilder;
import com.cheatsheet.quiz.api.mapper.request.ApiRequestMapper;
import com.cheatsheet.quiz.api.mapper.request.MvcAnswerRequestMapper;
import com.cheatsheet.quiz.api.mapper.request.MvcRequestMapper;
import com.cheatsheet.quiz.api.mapper.view.MvcModelAttributeMapper;
import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import com.cheatsheet.quiz.common.constants.QuizConstants;
import com.cheatsheet.quiz.common.exception.GlobalExceptionHandler;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.Attempt;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewQuestion;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.QuestionRevision;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.domain.SessionSummary;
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
import com.cheatsheet.quiz.feature.interview.service.page.FocusTrainingPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.review.AttemptRecorder;
import com.cheatsheet.quiz.feature.interview.usecase.AnswerApiService;
import com.cheatsheet.quiz.feature.interview.usecase.mvc.InterviewFlowMvcService;
import com.cheatsheet.quiz.feature.interview.usecase.mvc.InterviewPageMvcService;
import com.cheatsheet.quiz.feature.learning.LearningCatalog;
import com.cheatsheet.quiz.feature.learning.LearningShowRecorder;
import com.cheatsheet.quiz.persistence.AttemptRepository;
import com.cheatsheet.quiz.persistence.LearningShowRepository;
import com.cheatsheet.quiz.persistence.PausedSessionRepository;
import com.cheatsheet.quiz.persistence.QuestionRevisionRepository;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.util.WebUtils;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeoutException;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

class InterviewAttemptTest {
    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-03-02T00:00:00Z"), ZoneOffset.UTC);
    private final LearningShowRepository shows = mock(LearningShowRepository.class);
    private final LearningShowRecorder learningShows = new LearningShowRecorder(shows, CLOCK);
    private final FocusTrainingPageService focus = mock(FocusTrainingPageService.class);
    private final MockHttpSession http = new MockHttpSession();
    private final AppProperties properties = new AppProperties();
    private final HttpSessionStateService state = new HttpSessionStateService(new CurrentUserAccessor(), properties);
    private final AttemptRepository attempts = mock(AttemptRepository.class);
    private final PausedSessionRepository paused = mock(PausedSessionRepository.class);
    private final InterviewService interview = mock(InterviewService.class);
    private final SimpleMeterRegistry metrics = new SimpleMeterRegistry();
    private final QuestionRevisionRepository revisions = mock(QuestionRevisionRepository.class);
    private final AttemptRecorder recorder = new AttemptRecorder(attempts, revisions, CLOCK);
    private final InterviewSessionSupport support = new InterviewSessionSupport(interview, state, recorder,
            new SubmitAnswerCommand(interview, recorder, learningShows, metrics), CLOCK, metrics);
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        http.setAttribute(WebUtils.SESSION_MUTEX_ATTRIBUTE, new Object());
        var keys = new HashSet<String>();
        var journal = new HashMap<String, Attempt>();
        when(attempts.findByIdempotencyKey(anyString()))
                .thenAnswer(call -> Optional.ofNullable(journal.get(call.getArgument(0, String.class))));
        when(attempts.insertIgnoreDuplicate(any())).thenAnswer(call -> {
            Attempt row = call.getArgument(0);
            journal.put(row.idempotencyKey(), row);
            return Optional.of(1L);
        });
        when(attempts.tryClaimIdempotencyKey(anyString(), anyLong()))
                .thenAnswer(call -> keys.add(call.getArgument(0)));
        var question = TestQuestionBuilder.aQuestion().build();
        when(interview.submitUnknown(1L)).thenReturn(question);
        var correct = new AnswerOption(10L, 1L, "option", true, 0, "OPENAI", null);
        var review = new ReviewState(1L, 1, 1, 2.5, 100L, ReviewResult.CORRECT, 1, 0);
        var result = new AnswerResult(question, List.of(correct), correct, correct, true, review, AnswerDisplayMode.FULL);
        when(interview.submitAnswer(1L, 10L, null)).thenReturn(result);
        when(interview.evaluateAnswer(1L, 10L)).thenReturn(result);
        when(revisions.findLatest(1L)).thenReturn(Optional.of(
                new QuestionRevision(55L, 1L, 1, question.sourceHash(), "PUBLISHED", 100L)));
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
        var page = FocusTrainingPageService.FocusPageState.builder().questionRevisionId(55L)
                .current(Optional.of(new InterviewQuestion(question, result.options(), review))).build();
        when(focus.buildFocusPageState(any(), any(), any(), anyBoolean(), any(), any())).thenReturn(page);
        var pages = new InterviewPageMvcService(support, focus, null, null, null, null, null,
                mock(PauseService.class), null, null, new MvcNavigationService(), mock(MvcModelAttributeMapper.class),
                new MvcRequestMapper(), new AppProperties(), learningShows);
        mvc = MockMvcBuilders.standaloneSetup(new InterviewMvcController(pages, flow, null), api)
                .setViewResolvers(new InternalResourceViewResolver("/templates/", ".html"))
                .setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    private void showKafka(int block, boolean flashcard, boolean learn) {
        var question = TestQuestionBuilder.aQuestion().withSlug("messaging/kafka-interview.md#Q22").build();
        var option = new AnswerOption(10L, 1L, "option", true, 2, "SEED", null, 1, 1, block);
        var review = new ReviewState(1L, 1, 1, 2.5, 100L, ReviewResult.CORRECT, 1, 0);
        var result = new AnswerResult(question, List.of(option), option, option, true, review, AnswerDisplayMode.FULL);
        when(interview.submitAnswer(1L, 10L, null)).thenReturn(result);
        when(interview.evaluateAnswer(1L, 10L)).thenReturn(result);
        var page = FocusTrainingPageService.FocusPageState.builder().questionRevisionId(55L)
                .flashcardMode(flashcard).studyLearnPhase(learn)
                .current(Optional.of(new InterviewQuestion(question, result.options(), review))).build();
        when(focus.buildFocusPageState(any(), any(), any(), anyBoolean(), any(), any())).thenReturn(page);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(booleans = {true, false})
    void apiKeepsFirstConfidenceAndLeavesMemoryGradeEmpty(Boolean confidence) throws Exception {
        showKafka(0, false, false);
        var view = mvc.perform(get("/practice").session(http))
                .andExpect(model().attribute("askPreAnswerConfidence", true)).andReturn().getModelAndView();
        String id = (String) view.getModel().get("presentationId");
        var skill = LearningCatalog.bySlug("messaging/kafka-interview.md#Q22");
        verify(shows).recordShow(id, 1L, 55L, skill.id(), skill.version(), CLOCK.instant().getEpochSecond());
        mvc.perform(post("/api/answer").session(http).contentType(MediaType.APPLICATION_JSON).content("""
                {"questionId":1,"optionId":10,"presentationId":"%s","preAnswerConfidence":%s}
                """.formatted(id, confidence))).andExpect(status().isOk());
        mvc.perform(post("/answer").session(http).param("questionId", "1").param("optionId", "10")
                .param("presentationId", id).param("preAnswerConfidence", "true")).andExpect(status().isOk());
        verify(shows).recordChoice(id, 10L, 2, confidence);
        org.mockito.Mockito.verifyNoMoreInteractions(shows);
        var row = ArgumentCaptor.forClass(Attempt.class);
        verify(attempts).insertIgnoreDuplicate(row.capture());
        assertThat(row.getValue().memoryGrade()).isNull();
        verify(interview).submitAnswer(1L, 10L, null);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "false", "true"})
    void htmlFormBindsOptionalConfidenceToQueuedAttempt(String mark) throws Exception {
        start(1L);
        showKafka(0, false, false);
        String id = showQuestion();
        mvc.perform(post("/answer").session(http).param("questionId", "1").param("optionId", "10")
                        .param("presentationId", id).param("preAnswerConfidence", mark))
                .andExpect(status().isOk());
        verify(shows).recordChoice(AttemptRecorder.attemptKey(id), 10L, 2,
                mark.isEmpty() ? null : Boolean.valueOf(mark));
        verify(interview).submitAnswer(1L, 10L, null);
    }

    @Test
    void otherSlugsBlocksAndNonMcqPhasesDoNotOfferOrRecordConfidence() throws Exception {
        mvc.perform(get("/practice").session(http)).andExpect(model().attributeDoesNotExist("askPreAnswerConfidence"));
        showKafka(0, false, true);
        mvc.perform(get("/practice").session(http)).andExpect(model().attributeDoesNotExist("askPreAnswerConfidence"));
        showKafka(0, true, false);
        mvc.perform(get("/practice").session(http)).andExpect(model().attributeDoesNotExist("askPreAnswerConfidence"));
        showKafka(1, false, false);
        mvc.perform(answer(showQuestion(), 10L)).andExpect(status().isOk());
        verifyNoInteractions(shows);
    }

    private InterviewSession start(Long... questions) {
        var active = new InterviewSession(InterviewMode.MARATHON, List.of(questions), "java",
                false, false, false, CLOCK.instant());
        state.setInterviewSession(http, active);
        return active;
    }

    private String showQuestion() throws Exception {
        var view = mvc.perform(get("/practice").session(http)).andExpect(status().isOk())
                .andReturn().getModelAndView();
        assertThat(view).isNotNull();
        String id = (String) view.getModel().get("presentationId");
        assertThat(id).isNotBlank().hasSizeLessThanOrEqualTo(QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH);
        return id;
    }

    private MockHttpServletRequestBuilder answer(String id, long option) {
        return post("/api/answer").session(http).contentType(MediaType.APPLICATION_JSON).content("""
                {"questionId":1,"optionId":%d,"presentationId":"%s","clientAttemptId":"tab-%d"}
                """.formatted(option, id, option));
    }

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void lostFormResponseAndRetryFromSecondTabReturnOnlyTheRecordedChoice(boolean queued) throws Exception {
        InterviewSession active = queued ? start(1L, 1L) : null;
        String first = showQuestion();
        String second = showQuestion();
        assertThat(second).isEqualTo(first);
        mvc.perform(post("/answer").session(http).param("questionId", "1").param("optionId", "10")
                .param("presentationId", first)).andExpect(status().isOk());
        mvc.perform(answer(second, 11L)).andExpect(status().isOk())
                .andExpect(jsonPath("$.selectedOptionId").value(10)).andExpect(jsonPath("$.correct").value(true));
        mvc.perform(get("/practice").session(http).param("questionId", "1").param("submitted", first))
                .andExpect(view().name("result"));
        verify(interview).submitAnswer(1L, 10L, null);
        verify(interview, never()).submitAnswer(1L, 11L, null);
        verify(attempts).insertIgnoreDuplicate(any());
        if (queued) {
            assertThat(active.getIndex()).isOne();
            assertThat(showQuestion()).isNotEqualTo(first);
        } else {
            mvc.perform(get("/practice").session(http).param("questionId", "1"))
                    .andExpect(redirectedUrl("/practice?questionId=1&submitted=" + first));
        }
    }

    private MockHttpServletRequestBuilder retry(String id) {
        return post("/practice/retry").session(http).param("questionId", "1").param("presentationId", id);
    }

    @Test
    void explicitRetryIsSingleUseAndPreservesFiltersWithoutGradingAgain() throws Exception {
        String first = showQuestion();
        mvc.perform(retry(first)).andExpect(status().isConflict());
        mvc.perform(post("/answer").session(http).param("questionId", "1").param("optionId", "10")
                        .param("presentationId", first).param("weakTopics", "true"))
                .andExpect(model().attribute("retryId", first)).andExpect(model().attribute("weakTopics", true));
        mvc.perform(get("/practice").session(http).param("questionId", "1").param("submitted", first))
                .andExpect(model().attribute("retryId", first));
        mvc.perform(retry(first).session(new MockHttpSession())).andExpect(status().isConflict());
        mvc.perform(retry(first).param("topic", "C++").param("group", "backend").param("important", "true")
                        .param("weakTopics", "true").param("ordered", "false").param("shuffle", "true")
                        .param("onlyWrong", "true"))
                .andExpect(redirectedUrl("/review?questionId=1&topic=C%2B%2B&group=backend&important=true"
                        + "&onlyWrong=true&shuffle=true&weakTopics=true&ordered=false"));
        String second = showQuestion();
        assertThat(second).isNotEqualTo(first);
        mvc.perform(retry(first)).andExpect(status().isConflict());
        mvc.perform(get("/practice").session(http).param("questionId", "1").param("submitted", first))
                .andExpect(view().name("result")).andExpect(model().attributeDoesNotExist("retryId"));
        assertThat(showQuestion()).isEqualTo(second);
        verify(interview).submitAnswer(1L, 10L, null);
        mvc.perform(answer(second, 10L)).andExpect(status().isOk());
        verify(attempts, times(2)).insertIgnoreDuplicate(any());
        verify(interview, times(2)).submitAnswer(1L, 10L, null);
        var active = start(1L);
        mvc.perform(retry(second)).andExpect(status().isConflict());
        assertThat(state.getInterviewSession(http)).isSameAs(active);
    }

    @Test
    void concurrentRetriesConsumeTheCompletedPresentationOnlyOnce() throws Exception {
        String first = showQuestion();
        mvc.perform(answer(first, 10L)).andExpect(status().isOk());
        var gate = new CountDownLatch(1);
        var workers = Executors.newFixedThreadPool(2);
        try {
            Callable<Integer> submit = () -> {
                gate.await();
                return mvc.perform(retry(first)).andReturn().getResponse().getStatus();
            };
            var firstTab = workers.submit(submit);
            var secondTab = workers.submit(submit);
            gate.countDown();
            assertThat(List.of(firstTab.get(5, SECONDS), secondTab.get(5, SECONDS)))
                    .containsExactlyInAnyOrder(302, 409);
        } finally {
            workers.shutdownNow();
        }
        assertThat(showQuestion()).isNotEqualTo(first);
        verify(attempts).insertIgnoreDuplicate(any());
    }

    @Test
    void summaryRetryRequiresAMistakeFromTheCurrentSummaryAndKeepsThatSummary() throws Exception {
        var summary = SessionSummary.builder().mode(InterviewMode.EXAM).duration(Duration.ofMinutes(3))
                .totalQuestions(1).wrongCount(1).addMistake(new SessionSummary.MistakeDetail(1, "Вопрос", "java", false))
                .build();
        state.setLastSessionSummary(http, summary);
        String token = (String) mvc.perform(get("/session-summary").session(http)).andReturn()
                .getModelAndView().getModel().get("summaryRetryId");
        assertThat(token).isNotBlank();
        mvc.perform(post("/practice/retry").session(http).param("questionId", "2").param("presentationId", token))
                .andExpect(status().isConflict());
        String old = showQuestion();
        mvc.perform(answer(old, 10L)).andExpect(status().isOk());
        mvc.perform(retry(token).param("topic", "java")).andExpect(redirectedUrl("/practice?questionId=1&topic=java"));
        String renewed = showQuestion();
        assertThat(renewed).isNotEqualTo(old);
        mvc.perform(retry(token)).andExpect(status().isConflict());
        assertThat(showQuestion()).isEqualTo(renewed);
        assertThat(state.getLastSessionSummary(http)).contains(summary);
        verify(attempts).insertIgnoreDuplicate(any());
    }

    @Test
    void presentationSurvivesPauseButCannotBeOmittedOrReusedFromAnotherHttpSession() throws Exception {
        var active = start(1L);
        showKafka(0, false, false);
        String shown = showQuestion();
        mvc.perform(post("/pause").session(http).param("interviewId", active.interviewId()))
                .andExpect(status().is3xxRedirection());
        var blob = ArgumentCaptor.forClass(byte[].class);
        verify(paused).save(blob.capture(), eq(InterviewMode.MARATHON), eq("java"), eq(1), eq(0), any());
        when(paused.takeBlob()).thenReturn(Optional.of(blob.getValue())).thenReturn(Optional.empty());
        mvc.perform(post("/resume").session(http)).andExpect(status().is3xxRedirection());
        assertThat(showQuestion()).isEqualTo(shown);
        var skill = LearningCatalog.bySlug("messaging/kafka-interview.md#Q22");
        verify(shows, times(2)).recordShow(AttemptRecorder.attemptKey(shown), 1L, 55L,
                skill.id(), skill.version(), CLOCK.instant().getEpochSecond());
        mvc.perform(post("/answer").session(http).param("questionId", "1").param("optionId", "10"))
                .andExpect(status().isConflict());
        mvc.perform(post("/skip").session(http).param("questionId", "1")).andExpect(status().isConflict());
        mvc.perform(answer(shown, 10L)).andExpect(status().isOk());
        var foreign = new MockHttpSession();
        mvc.perform(answer(shown, 10L).session(foreign)).andExpect(status().isConflict());
        mvc.perform(get("/practice").session(foreign).param("questionId", "1").param("submitted", shown))
                .andExpect(status().isConflict());
        verify(interview, never()).evaluateAnswer(anyLong(), anyLong());
        verify(attempts).insertIgnoreDuplicate(any());
    }

    @Test
    void freePresentationIsBoundToOwnerAndAnUnsentRequestCannotBeRecordedByReload() throws Exception {
        properties.getSecurity().setMode("multi");
        String shown = showQuestion();
        mvc.perform(get("/practice").session(http).param("questionId", "1").param("submitted", shown))
                .andExpect(view().name("redirect:/practice?questionId=1"));
        mvc.perform(get("/review").session(http).param("questionId", "1").param("submitted", shown)
                        .param("topic", "C++").param("weakTopics", "true").param("ordered", "false"))
                .andExpect(redirectedUrl("/review?questionId=1&topic=C%2B%2B&onlyWrong=true&weakTopics=true&ordered=false"));
        http.setAttribute("sessionOwnershipKey", "someone-else");
        var submission = InterviewSessionSupport.AnswerSubmission.builder()
                .questionId(1L).optionId(10L).presentationId(shown).build();
        assertThatThrownBy(() -> support.processAnswer(submission, http)).isInstanceOf(AccessDeniedException.class);
        assertThatThrownBy(() -> support.recordedAnswer(submission, http)).isInstanceOf(AccessDeniedException.class);
        verify(attempts, never()).tryClaimIdempotencyKey(anyString(), anyLong());
        verify(attempts, never()).insertIgnoreDuplicate(any());
    }

    @Test
    void concurrentApiAndFormSubmissionsAdvanceTheQueueOnce() throws Exception {
        var active = start(1L, 1L);
        String first = showQuestion();
        String second = showQuestion();
        var start = new CountDownLatch(1);
        var executor = Executors.newFixedThreadPool(2);
        try {
            var api = executor.submit(() -> {
                start.await();
                return mvc.perform(answer(first, 10L)).andReturn().getResponse().getStatus();
            });
            var form = executor.submit(() -> {
                start.await();
                return mvc.perform(post("/answer").session(http).param("questionId", "1").param("optionId", "10")
                        .param("presentationId", second)).andReturn().getResponse().getStatus();
            });
            start.countDown();
            assertThat(api.get(5, SECONDS)).isEqualTo(200);
            assertThat(form.get(5, SECONDS)).isEqualTo(200);
        } finally {
            executor.shutdownNow();
        }
        assertThat(active.getIndex()).isOne();
        verify(interview).submitAnswer(1L, 10L, null);
        verify(interview).evaluateAnswer(1L, 10L);
        verify(attempts).insertIgnoreDuplicate(any());
    }

    @Test
    void staleSkipDoesNotConsumeAdjacentRepeatOrReuseItsBlock() throws Exception {
        var active = start(1L, 1L);
        active.rememberMcqBlock(1L, 0);
        String first = showQuestion();
        mvc.perform(post("/skip").session(http).param("questionId", "1").param("presentationId", first))
                .andExpect(status().is3xxRedirection());
        active.rememberMcqBlock(1L, 1);
        String second = showQuestion();
        assertThat(second).isNotEqualTo(first);
        mvc.perform(post("/skip").session(http).param("questionId", "1").param("presentationId", first))
                .andExpect(status().is3xxRedirection());
        mvc.perform(answer(first, 10L)).andExpect(status().isConflict());
        verify(interview, times(2)).evaluateUnknown(1L, 0);
        verify(interview).submitUnknown(1L);
        assertThat(active.getIndex()).isOne();
        mvc.perform(answer(second, 10L)).andExpect(status().isOk());
        mvc.perform(post("/skip").session(http).param("questionId", "1").param("presentationId", second))
                .andExpect(status().isConflict());
        assertThat(active.getCorrect()).isOne();
        assertThat(active.getUnknown()).isOne();
        verify(attempts, times(2)).insertIgnoreDuplicate(any());
    }

    @Test
    void unconfirmedOldFormCannotAnswerTheSameQuestionInAnotherInterviewOrDuringPause() throws Exception {
        var active = start(1L);
        String first = showQuestion();
        mvc.perform(post("/pause").session(http).param("interviewId", active.interviewId()))
                .andExpect(status().is3xxRedirection());
        mvc.perform(answer(first, 10L)).andExpect(status().isConflict());
        var replacement = start(1L);
        assertThat(showQuestion()).isNotEqualTo(first);
        mvc.perform(answer(first, 10L)).andExpect(status().isConflict());
        mvc.perform(post("/skip").session(http).param("questionId", "1").param("presentationId", first))
                .andExpect(status().isConflict());
        assertThat(replacement.getIndex()).isZero();
        verify(attempts, never()).tryClaimIdempotencyKey(anyString(), anyLong());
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
        support.processSkip(1L, null, http);
        support.processSkip(1L, null, http);
        assertThat(active.getIndex()).isOne();
        support.markQuestionServed(http, active);
        support.processSkip(1L, null, http);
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
        when(paused.takeBlob()).thenReturn(Optional.of(blob.getValue())).thenReturn(Optional.empty());

        support.processSkip(1L, null, http);
        InterviewSession restored = pause.resume().orElseThrow();
        state.setInterviewSession(http, restored);
        support.processSkip(1L, null, http);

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
        doThrow(new IllegalStateException("journal")).when(attempts).insertIgnoreDuplicate(any());
        assertThatThrownBy(() -> support.processSkip(1L, null, http)).hasMessage("journal");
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
        doAnswer(call -> {
            writing.countDown();
            assertThat(release.await(10, SECONDS)).isTrue();
            return Optional.of(1L);
        }).when(attempts).insertIgnoreDuplicate(any());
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
                mvc.perform(post("/pause").session(http).param("interviewId", original.interviewId()))
                        .andExpect(status().is3xxRedirection());
                var blob = ArgumentCaptor.forClass(byte[].class);
                verify(paused).save(blob.capture(), eq(InterviewMode.MARATHON), eq("java"), eq(2), eq(1), any());
                when(paused.takeBlob()).thenReturn(Optional.of(blob.getValue())).thenReturn(Optional.empty());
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
