package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.TestQuestionBuilder;
import com.cheatsheet.quiz.api.mapper.view.SessionLog;
import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import com.cheatsheet.quiz.feature.interview.controller.InterviewSessionSupport;
import com.cheatsheet.quiz.feature.interview.controller.MvcNavigationService;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionFlowService;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionHistoryService;
import com.cheatsheet.quiz.feature.interview.usecase.mvc.InterviewFlowMvcService;
import com.cheatsheet.quiz.common.util.ModeUtils;
import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewQuestion;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.SessionRecord;
import com.cheatsheet.quiz.domain.SessionSummary;
import com.cheatsheet.quiz.feature.interview.controller.HttpSessionStateService;
import com.cheatsheet.quiz.feature.interview.controller.InterviewSessionExpiryListener;
import com.cheatsheet.quiz.feature.interview.service.flow.PauseService;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionSummaryService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import com.cheatsheet.quiz.persistence.OwnerContext;
import com.cheatsheet.quiz.persistence.PausedSessionRepository;
import com.cheatsheet.quiz.persistence.AnswerOptionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import jakarta.servlet.http.HttpSessionEvent;
import org.springframework.mock.web.MockHttpSession;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.springframework.context.support.StaticApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SessionSummaryActionsTest {

    private final AnswerOptionRepository options = mock(AnswerOptionRepository.class);
    private final QuestionRepository questions = mock(QuestionRepository.class);
    private final SessionSummaryService service = new SessionSummaryService(questions,
            new TopicCatalogService(new AppProperties()), mock(ExperienceService.class),
            Clock.fixed(Instant.ofEpochSecond(100), ZoneOffset.UTC), options);

    static AnswerResult wrongAnswer(int block) {
        var question = Question.builder().id(1L).slug("demo").topic("demo").questionText("Вопрос 1").build();
        var selected = new AnswerOption(13 + block, 1, block == 0 ? "Вариант B" : "Вариант D",
                false, 1, "MARKDOWN", null, 1, 1, block);
        var correct = new AnswerOption(41 + block, 1, block == 0 ? "Вариант A" : "Вариант C",
                true, 0, "MARKDOWN", null, 1, 1, block);
        return new AnswerResult(question, List.of(selected, correct), selected, correct, false,
                new ReviewState(1L, 0, 1, 2.5, 0L, ReviewResult.WRONG, 0, 1), AnswerDisplayMode.FULL);
    }

    static InterviewSession repeatedQuestion() {
        var session = new InterviewSession(InterviewMode.EXAM, List.of(1L, 1L, 1L, 1L), "demo", false, false, false);
        session.rememberShownOptions(1L, wrongAnswer(0).options());
        session.registerMcqAnswer(wrongAnswer(0));
        session.rememberShownOptions(1L, wrongAnswer(1).options());
        session.registerUnknown(1L, "demo");
        session.registerAnswer(true, "demo");
        session.rememberShownOptions(1L, wrongAnswer(1).options());
        session.registerMcqAnswer(wrongAnswer(1));
        return session;
    }

    @ParameterizedTest
    @EnumSource(value = InterviewMode.class, names = {"CODE_CHALLENGE", "TYPED_RECALL", "INTERVIEW"})
    void typedAnswersSurvivePauseAndFinishOnlyInTheirOwnHttpSession(InterviewMode mode) throws Exception {
        var http = new MockHttpSession();
        var state = new HttpSessionStateService(new CurrentUserAccessor(), new AppProperties());
        var support = mock(InterviewSessionSupport.class);
        when(support.getSession(http)).thenAnswer(call -> state.getInterviewSession(http));
        var facade = mock(InterviewFacade.class);
        var flow = new SessionFlowService(facade, service, new AppProperties(), null);
        var repository = mock(PausedSessionRepository.class);
        var pauses = new PauseService(repository, Clock.systemUTC());
        doAnswer(call -> {
            byte[] blob = call.getArgument(0);
            assertThat(new String(blob, java.nio.charset.StandardCharsets.ISO_8859_1))
                    .doesNotContain("private-value", "private-notes");
            when(repository.takeBlob()).thenReturn(Optional.of(blob)).thenReturn(Optional.empty());
            return null;
        }).when(repository).save(any(), any(), any(), anyInt(), anyInt(), any());
        var mvc = new InterviewFlowMvcService(support, flow, state, mock(MvcNavigationService.class),
                null, null, null, null, pauses, mock(SessionHistoryService.class), null);
        var session = new InterviewSession(mode, List.of(1L, 1L, 2L), "demo", false, false, false);
        state.setInterviewSession(http, session);
        String text = "\n  private-value\n</div><script>throw 1</script>\t & <b>";
        var question = Optional.of(TestQuestionBuilder.aQuestion().withId(1L).withTopic("demo").build());
        session.markQuestionServed(100L);
        String first = session.currentQuestionKey();
        when(facade.submitFlashcardGrade(1L, true, 5, first)).thenReturn(question);
        mvc.flashcardReveal(1L, first, text, http);
        mvc.flashcardGrade(1L, first, 4, http);
        session.markQuestionServed(200L);
        String second = session.currentQuestionKey();
        mvc.flashcardReveal(1L, second, "private-notes", http);
        mvc.flashcardReveal(1L, second, "duplicate", http);
        mvc.pause(session.interviewId(), http, null);
        mvc.resume(http);
        var resumed = state.getInterviewSession(http);
        assertThat(resumed.currentQuestionKey()).isEqualTo(second);
        assertThat(state.getRecallAnswer(http, resumed)).isEqualTo("private-notes");
        when(facade.submitFlashcardGrade(1L, false, 1, second)).thenReturn(question);
        mvc.flashcardGrade(1L, second, 1, http);
        resumed.markQuestionServed(300L);
        mvc.flashcardReveal(2L, resumed.currentQuestionKey(), "без оценки", http);
        mvc.finish(resumed.interviewId(), http);

        var summary = state.getLastSessionSummary(http).orElseThrow();
        assertThat(summary.getTotalQuestions()).isEqualTo(2);
        assertThat(summary.getCorrectCount()).isOne();
        assertThat(summary.getMistakes()).hasSize(1);
        assertThat(state.recallAnswers(http, session)).isEmpty();
        var answers = render(summary).select(".summary-answers");
        assertThat(answers.select("script, b")).isEmpty();
        assertThat(answers.select(".summary-answer-code")).hasSize(mode.usesCodeEditor() ? 3 : 0);
        assertThat(answers.select(".summary-answer-body")).extracting(org.jsoup.nodes.Element::wholeText)
                .containsExactly(text, "private-notes", "без оценки");
        assertThat(answers.select(".summary-answer-status").eachText())
                .containsExactly("Уверенно", "Повторить", "Без самооценки");
        assertThat(new ObjectMapper().findAndRegisterModules().writeValueAsString(summary))
                .doesNotContain("private-value", "private-notes", "answerReviews");
        assertThat(org.springframework.util.SerializationUtils.clone(summary).answerReviews()).isEmpty();
    }

    @Test
    void finishingBeforeGradingNeverCountsAnAnswerAndDistinguishesAnEmptyFieldFromAnExpiredSession() {
        var session = new InterviewSession(InterviewMode.INTERVIEW, List.of(1L), "demo", false, false, false);
        session.revealFlashcard();
        var summary = service.buildSummary(session, Map.of(0, "  "));
        var page = render(summary);
        assertThat(summary.getTotalQuestions()).isZero();
        assertThat(page.select(".summary-hero").text()).contains("без самооценки").doesNotContain("без ответов");
        assertThat(page.select(".summary-answers").text()).contains("Поле оставлено пустым.");
        var resumed = render(service.buildSummary(session));
        assertThat(resumed.select(".summary-answers").text()).contains("Ответ этой попытки не сохранился.");
    }

    private AnswerResult explainedBlock(int block) {
        var answer = wrongAnswer(block);
        var correct = answer.correct().toBuilder().explanation("**Правило " + block + "**\n\n<script>oops()</script>").build();
        var selected = answer.selected().toBuilder().explanation("Причина " + block + "\n\n~~~java\nint n;\n~~~").build();
        var other = selected.toBuilder().id(100 + block).displayOrder(2).optionText("Другая версия")
                .explanation("Разбор альтернативы " + block).build();
        var last = selected.toBuilder().id(200 + block).displayOrder(3).optionText("Ещё один вариант")
                .explanation("Дополнение " + block).build();
        return answer.toBuilder().options(List.of(correct, selected, other, last)).correct(correct).selected(selected).build();
    }

    @Test
    void examRestoresExplanationsByAttemptAndEditionAfterPauseWithoutSerializingReasons() throws Exception {
        var first = explainedBlock(0);
        var second = explainedBlock(1);
        var session = new InterviewSession(InterviewMode.EXAM, List.of(1L, 1L, 1L), "demo", false, false, false);
        session.rememberShownOptions(first.question(), first.options());
        session.registerMcqAnswer(first);
        session.rememberShownOptions(second.question(), second.options());
        session.registerMcqAnswer(second.toBuilder().selected(second.correct()).correctAnswer(true).build());
        session.rememberShownOptions(second.question(), second.options());
        var bytes = new java.io.ByteArrayOutputStream();
        try (var out = new java.io.ObjectOutputStream(bytes)) {
            session.writePauseWithoutAnswers(out);
        }
        assertThat(bytes.toString(java.nio.charset.StandardCharsets.UTF_8)).doesNotContain("Правило", "Причина", "Вариант");
        var repository = mock(PausedSessionRepository.class);
        when(repository.takeBlob()).thenReturn(Optional.of(bytes.toByteArray()));
        var resumed = new PauseService(repository, Clock.systemUTC()).resume().orElseThrow();
        resumed.registerUnknown(1L, "demo");
        when(questions.findByIds(any())).thenReturn(List.of(first.question()));
        when(options.findByQuestionIds(List.of(1L))).thenReturn(
                java.util.stream.Stream.concat(first.options().stream(), second.options().stream()).toList());

        var summary = service.buildSummary(resumed);
        var page = render(summary);
        assertThat(page.select(".summary-hero .summary-jump").attr("href")).isEqualTo("#summary-attempts");
        assertThat(page.select(".summary-answers[open] .summary-attempt")).hasSize(3);
        assertThat(page.select(".summary-answer .summary-reason")).hasSize(12);
        assertThat(page.select("#summary-attempt-1 .summary-option > strong").eachText())
                .containsExactly("Твой выбор", "Верный ответ");
        assertThat(page.select("#summary-attempt-1 .summary-choice").text()).contains("Вариант B", "Причина 0");
        assertThat(page.select("#summary-attempt-1 .summary-choice pre code").text()).contains("int n;");
        assertThat(page.select("#summary-attempt-1 .summary-rule").text()).contains("Вариант A", "Правило 0");
        assertThat(page.select("#summary-attempt-1 .summary-alternative").text()).contains("Разбор альтернативы 0", "Дополнение 0");
        assertThat(page.select("#summary-attempt-2 .summary-rule").text()).contains("Твой выбор верен", "Правило 1");
        assertThat(page.select("#summary-attempt-3").text()).contains("Вариант не выбран.", "Правило 1")
                .doesNotContain("Твой выбор", "Правило 0");
        assertThat(page.select(".summary-answers script")).isEmpty();
        assertThat(page.select("#session-mistakes details p").eachText()).containsExactly(
                "Твой ответ: Вариант B", "Верный ответ: Вариант A",
                "Твой ответ: Не знаю", "Верный ответ: Вариант C");
        assertThat(page.select("#session-mistakes .summary-jump").eachAttr("href"))
                .containsExactly("#summary-attempt-1", "#summary-attempt-3");
        assertThat(page.select("#summary-attempt-3 a").attr("href")).isEqualTo("/theory?from=feedback&questionId=1");
        var mapper = new ObjectMapper().findAndRegisterModules();
        assertThat(mapper.writeValueAsString(summary)).doesNotContain("Правило", "Причина", "Вариант", "selectedId");
        assertThat(mapper.writeValueAsString(resumed)).doesNotContain("revision", "selectedId");
        verify(options).findByQuestionIds(List.of(1L));
        verify(questions, never()).findById(1L);
    }

    @Test
    void singleAnswerHighlightsRuleButNeverBorrowsAnUpdatedExplanation() {
        var first = explainedBlock(0);
        var session = new InterviewSession(InterviewMode.EXAM, List.of(1L, 2L), "demo", false, false, false);
        session.rememberShownOptions(first.question(), first.options());
        session.registerMcqAnswer(first);
        when(questions.findByIds(any())).thenReturn(List.of(first.question()));
        when(options.findByQuestionIds(List.of(1L))).thenReturn(first.options());
        var page = render(service.buildSummary(session));
        assertThat(page.select(".summary-hero .summary-rule").text()).contains("Что запомнить", "Вариант A");
        assertThat(page.select(".summary-hero .summary-jump").attr("href")).isEqualTo("#summary-attempt-1");
        assertThat(page.select(".summary-answer[open] .summary-reason")).hasSize(4);

        var changed = first.options().stream().map(o -> o.correct() ? o.toBuilder()
                .explanation("Новая причина").build() : o).toList();
        when(options.findByQuestionIds(List.of(1L))).thenReturn(changed);
        var updated = render(service.buildSummary(session));
        assertThat(updated.select(".summary-answers").text())
                .contains("Вариант B", "Разбор этой редакции недоступен.").doesNotContain("Новая причина");
        assertThat(updated.select(".summary-rule, .summary-reason")).isEmpty();

        when(questions.findByIds(any())).thenReturn(List.of(first.question().toBuilder()
                .sourceHash("second").questionText("Другое условие").build()));
        when(options.findByQuestionIds(List.of(1L))).thenReturn(first.options());
        var replaced = render(service.buildSummary(session));
        assertThat(replaced.text()).contains("редакция изменилась").doesNotContain("Другое условие", "Правило 0");
    }

    @Test
    void correctAndWrongChoicesStayWithTheirAttemptAfterPause() throws Exception {
        var session = new InterviewSession(InterviewMode.EXAM, List.of(1L, 1L, 1L, 1L), "demo", false, false, false);
        var first = wrongAnswer(0);
        session.rememberShownOptions(1L, first.options());
        session.registerMcqAnswer(first.toBuilder().selected(first.correct()).correctAnswer(true).build());
        session.rememberShownOptions(1L, wrongAnswer(1).options());
        session.registerMcqAnswer(wrongAnswer(1));
        var repository = mock(PausedSessionRepository.class);
        var pauses = new PauseService(repository, Clock.systemUTC());
        doAnswer(call -> {
            byte[] blob = call.getArgument(0);
            when(repository.takeBlob()).thenReturn(Optional.of(blob)).thenReturn(Optional.empty());
            return null;
        }).when(repository).save(any(), any(), any(), anyInt(), anyInt(), any());
        pauses.pause(session);
        var restored = pauses.resume().orElseThrow();
        restored.registerUnknown(1L, "demo");
        restored.rememberShownOptions(1L, wrongAnswer(1).options());
        restored.registerMcqAnswer(first.toBuilder().selected(first.correct()).correctAnswer(true).build());

        var summary = service.buildSummary(restored);
        var answers = render(summary).select(".summary-answers");
        assertThat(answers.select(".summary-answer-number").eachText())
                .containsExactly("Вопрос 1", "Вопрос 2", "Вопрос 3", "Вопрос 4");
        assertThat(answers.select(".summary-answer-status").eachText())
                .containsExactly("Верно", "Неверно", "Не знаю", "Верно");
        assertThat(answers.select(".summary-answer-body").eachText()).containsExactly("Вариант A", "Вариант D");
        assertThat(answers.select(".summary-attempt > .muted").eachText())
                .containsExactly("Вариант не выбран.", "Ответ этой попытки не сохранился.");
        var mapper = new ObjectMapper().findAndRegisterModules();
        assertThat(mapper.writeValueAsString(restored)).doesNotContain("Вариант", "correctChoices");
        assertThat(mapper.writeValueAsString(summary)).doesNotContain("Вариант", "answerReviews");
    }

    @Test
    void repeatedQuestionKeepsEachBlockAfterSerializationWithoutExposingAnswersInJson() throws Exception {
        var session = repeatedQuestion();
        var summary = service.buildSummary(session);
        var page = render(summary);
        assertThat(page.select("details p").eachText()).containsExactly(
                "Твой ответ: Вариант B", "Верный ответ: Вариант A",
                "Твой ответ: Не знаю", "Верный ответ: Вариант C",
                "Твой ответ: Вариант D", "Верный ответ: Вариант C");
        assertThat(summary.getCorrectCount()).isOne();
        assertThat(summary.getWrongCount()).isEqualTo(2);
        assertThat(summary.getUnknownCount()).isOne();
        var mapper = new ObjectMapper().findAndRegisterModules();
        var restored = org.springframework.util.SerializationUtils.clone(session);
        assertThat(restored.mistakeAnswers()).isEqualTo(session.mistakeAnswers());
        assertThat(render(service.buildSummary(restored)).select("details p").eachText())
                .isEqualTo(page.select("details p").eachText());
        assertThat(mapper.valueToTree(session).toString()).isEqualTo(mapper.valueToTree(restored).toString())
                .doesNotContain("mistakeAnswers", "Вариант");
        assertThat(mapper.valueToTree(summary).toString())
                .isEqualTo(mapper.valueToTree(service.buildSummary(restored)).toString())
                .doesNotContain("mistakeAnswers", "Вариант");
    }

    @Test
    void expiryAndSecondPauseKeepOnlyAnsweredBlocksForOriginalOwner() {
        var blobs = new HashMap<String, byte[]>();
        var repository = mock(PausedSessionRepository.class);
        doAnswer(call -> blobs.put(OwnerContext.current(), call.getArgument(0)))
                .when(repository).save(any(), any(), any(), anyInt(), anyInt(), any());
        when(repository.takeBlob()).thenAnswer(call -> Optional.ofNullable(blobs.remove(OwnerContext.current())));
        var pauses = new PauseService(repository, Clock.systemUTC());
        var state = mock(HttpSessionStateService.class);
        var http = new MockHttpSession();
        var session = new InterviewSession(InterviewMode.EXAM, List.of(1L, 1L, 1L), "demo", false, false, false);
        session.rememberShownOptions(1L, wrongAnswer(0).options());
        session.registerMcqAnswer(wrongAnswer(0));
        session.rememberShownOptions(1L, wrongAnswer(1).options());
        when(state.peekInterviewSession(http)).thenReturn(session);
        when(state.peekOwnershipKey(http)).thenReturn("alice");
        new InterviewSessionExpiryListener(pauses, state).sessionDestroyed(new HttpSessionEvent(http));

        try {
            assertThat(blobs).containsOnlyKeys("alice");
            assertThat(new String(blobs.get("alice"), java.nio.charset.StandardCharsets.UTF_8))
                    .doesNotContain("Вариант C");
            assertThat(new ObjectMapper().findAndRegisterModules().valueToTree(session).toString())
                    .doesNotContain("Вариант", "shownCorrect", "mistakeAnswers");
            OwnerContext.set("bob");
            assertThat(pauses.resume()).isEmpty();
            OwnerContext.set("alice");
            var resumed = pauses.resume().orElseThrow();
            assertThat(resumed.currentMcqBlockIdx()).isOne();
            resumed.rememberShownOptions(1L, wrongAnswer(1).options());
            resumed.registerUnknown(1L, "demo");
            pauses.pause(resumed);
            var restored = pauses.resume().orElseThrow();
            assertThat(restored.getAnswerHistory()).isEqualTo(resumed.getAnswerHistory());
            assertThat(restored.getIndex()).isEqualTo(2);
            assertThat(restored.getWrong()).isOne();
            assertThat(restored.getUnknown()).isOne();
            restored.registerAnswer(true, "demo");
            assertThat(render(service.buildSummary(restored)).select("details p").eachText()).containsExactly(
                    "Твой ответ: Вариант B", "Верный ответ: Вариант A",
                    "Твой ответ: Не знаю", "Верный ответ: Вариант C");
        } finally {
            OwnerContext.clear();
        }
    }

    @Test
    void mismatchedBlockAndMissingPresentationHaveNoInventedAnswers() {
        var session = new InterviewSession(InterviewMode.EXAM, List.of(1L, 1L), "demo", false, false, false);
        session.rememberShownOptions(1L, wrongAnswer(0).options());
        session.registerMcqAnswer(wrongAnswer(1));
        session.registerUnknown(1L, "demo");
        assertThat(session.mistakeAnswers()).isEmpty();
        assertThat(render(service.buildSummary(session)).select("#session-mistakes details")).isEmpty();
    }

    @Test
    void currentMistakesIncludeUnknownButExcludeAnEarlierCorrectedError() {
        var previous = new InterviewSession(InterviewMode.TRAINING, List.of(4L, 5L), "B", false, false, false);
        previous.registerAnswer(false, "B");
        previous.registerAnswer(false, "B");
        assertThat(service.buildSummary(previous).getMistakes()).hasSize(2);

        var current = new InterviewSession(InterviewMode.TRAINING, List.of(5L, 6L, 7L), null, false, false, false);
        current.registerAnswer(true, "B");
        current.registerAnswer(false, "A");
        current.registerUnknown(7L, "A");
        when(questions.findDueReview(null, null, false, false, 100))
                .thenReturn(Optional.of(new QuestionRepository.DueReview(1, 9L)));

        var page = render(service.buildSummary(current));
        var action = page.selectFirst(".next-btn");
        assertThat(action.text()).isEqualTo("К списку ошибок (2)");
        assertThat(action.attr("href")).isEqualTo("#session-mistakes");
        var mistakes = page.selectFirst(action.attr("href"));
        var retries = mistakes.select("form[method=post][action=/practice/retry]");
        assertThat(retries.select("input[name=questionId]").eachAttr("value")).containsExactly("6", "7");
        assertThat(retries.select("input[name=topic]").eachAttr("value")).containsExactly("A", "A");
        assertThat(retries.select("input[name=presentationId]").eachAttr("value")).containsExactly("token", "token");
        assertThat(retries.select("button").eachAttr("aria-describedby")).containsExactly("mistakes-hint", "mistakes-hint");
        assertThat(mistakes.select("#mistakes-hint").eachText())
                .containsExactly("В новой попытке варианты ответа могут измениться.");
        assertThat(mistakes.select("details")).isEmpty();
        assertThat(mistakes.text()).contains("Варианты этой попытки не сохранены.", "Твой ответ: Не знаю.");
        assertThat(mistakes.select(".summary-mistake-unknown")).hasSize(1);
        assertThat(page.select("a[href=/practice?questionId=9]").text()).isEqualTo("К повторению на конец занятия: 1");
        assertThat(page.select(".summary-more-link").eachAttr("href"))
                .contains("/practice?topic=A", "/practice?questionId=9").doesNotContain("/review");
    }

    @Test
    void historyAndActiveLogSeparateSelfAssessmentFromTestAccuracy() {
        var flashcards = new SessionRecord(1L, Instant.EPOCH, InterviewMode.FLASHCARD,
                2, 1, 1, 0, Duration.ofMinutes(1), 10);
        var exam = new SessionRecord(2L, Instant.EPOCH, InterviewMode.EXAM,
                2, 1, 1, 0, Duration.ofMinutes(1), 10);
        var history = render("stats", Set.of("section[aria-labelledby='session-history-title']"),
                Map.of("sessionHistory", List.of(flashcards, exam)));
        var rows = history.select("tbody tr");
        assertThat(rows).hasSize(2);
        assertThat(rows.get(0).text()).contains("1 из 2 уверенно", "Самооценка").doesNotContain("%");
        assertThat(rows.get(1).text()).contains("1 из 2", "50%").doesNotContain("Самооценка");

        var log = new SessionLog(List.of(new SessionLog.Entry(3, false, "demo")), 1, 1);
        for (boolean recall : List.of(true, false)) {
            var page = render("focus-training", Set.of("section.session-log"),
                    Map.of("sessionRecallMode", recall, "sessionLog", log));
            assertThat(page.select(".visually-hidden").text()).isEqualTo(recall ? "повторить" : "ошибка");
            assertThat(page.select(".session-log-tail").text()).isEqualTo(recall
                    ? "Ранее уверенно 1, повторить 1" : "Ранее верно 1, с ошибкой 1");
        }
    }

    @Test
    void resumedFlashcardsShowConfidenceInsteadOfTestAccuracy() {
        var session = new InterviewSession(InterviewMode.FLASHCARD, List.of(1L, 2L), "demo", false, false, false);
        session.registerAnswer(false, "demo");
        var repository = mock(PausedSessionRepository.class);
        var pauses = new PauseService(repository, Clock.systemUTC());
        doAnswer(call -> {
            byte[] blob = call.getArgument(0);
            when(repository.takeBlob()).thenReturn(Optional.of(blob)).thenReturn(Optional.empty());
            return null;
        }).when(repository).save(any(), any(), any(), anyInt(), anyInt(), any());
        pauses.pause(session);
        var resumed = pauses.resume().orElseThrow();
        assertThat(resumed.currentQuestionId()).isEqualTo(2L);
        resumed.registerAnswer(true, "demo");
        var page = render(service.buildSummary(resumed));
        assertThat(page.select(".summary-hero").text()).contains("Самооценка", "1 из 2");
        assertThat(page.select(".summary-score-value").attr("data-score-label"))
                .isEqualTo("Доля уверенных ответов по самооценке");
        assertThat(page.select(".next-btn").text()).isEqualTo("К вопросам для повтора (1)");
        assertThat(page.select(".summary-table th").eachText()).contains("Уверенно", "Повторить");
        assertThat(page.text()).doesNotContain("Верно", "Неверно", "Ошибки", "Точность",
                "Варианты этой попытки не сохранены");
    }

    @Test
    void reviewOpensTheScheduledQuestionEvenWhenFreshQuestionsAreAvailable() {
        var session = new InterviewSession(InterviewMode.TRAINING, List.of(1L), "A", false, false, false);
        session.registerAnswer(true, "A");
        when(questions.findDueReview("A", null, false, false, 100))
                .thenReturn(Optional.empty())
                .thenReturn(Optional.of(new QuestionRepository.DueReview(1, 3L)));

        var before = render(service.buildSummary(session));
        assertThat(before.text()).doesNotContain("К повторению на конец занятия");
        var after = render(service.buildSummary(session));
        for (var page : List.of(before, after)) {
            assertThat(page.select("a[href=/topics?state=due]").eachText()).containsExactly("Темы для повторения сейчас");
        }
        var action = after.selectFirst(".next-btn");
        assertThat(action.text()).isEqualTo("К повторению на конец занятия: 1");
        assertThat(action.attr("href")).isEqualTo("/practice?questionId=3");
    }

    @Test
    void practiceAndServerFeedbackUseTheSameRetryFormWithAllFilters() {
        var filter = new InterviewFilter("C++", "core", true, true, true, false);
        var result = wrongAnswer(0);
        Map<String, Object> variables = Map.of("result", result, "filter", filter, "selectedGroup", "core",
                "weakTopics", true, "retryId", "free-id", "presentationId", "free-id", "flashcardMode", false,
                "current", new InterviewQuestion(result.question(), result.options(), result.updatedState()));
        var page = render("result", Set.of("div.result-actions"), variables);
        var focus = render("focus-training", Set.of("template#practice-retry"), variables);
        for (var source : List.of(focus, page)) {
            var retry = source.expectFirst("form[method=post][action=/practice/retry]");
            assertThat(retry.select("input").eachAttr("name")).containsExactly("questionId", "presentationId",
                    "topic", "group", "important", "onlyWrong", "shuffle", "weakTopics", "ordered");
            assertThat(retry.select("input").eachAttr("value")).containsExactly("1", "free-id", "C++",
                    "core", "true", "true", "true", "true", "false");
            assertThat(retry.expectFirst("button[type=submit]").text()).isEqualTo("Новая попытка");
        }
        assertThat(page.expectFirst("a[data-cycle-next]").attr("href"))
                .startsWith("/review?excludeQuestionId=1&").contains("weakTopics=true");
    }

    private Document render(SessionSummary summary) {
        return render("session-summary", Set.of("section.summary-hero", "section.summary-progress",
                "nav.summary-actions", "details.summary-answers", "div.summary-breakdown"),
                Map.of("summary", summary, "summaryRetryId", "token"));
    }

    private Document render(String template, Set<String> selectors, Map<String, Object> variables) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var request = new MockHttpServletRequest();
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, new MockHttpServletResponse()));
        try (var beans = new StaticApplicationContext()) {
            beans.getBeanFactory().registerSingleton("modeUtils", new ModeUtils());
            beans.getBeanFactory().registerSingleton("topicUtils", new TopicUtils(new TopicDisplayNames()));
            beans.getBeanFactory().registerSingleton("markdownRenderService", new MarkdownRenderService(new AppProperties()));
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            context.setVariables(variables);
            return Jsoup.parse(engine.process(template, selectors, context));
        }
    }
}
