package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.NextActionType;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.SessionSummary;
import com.cheatsheet.quiz.domain.UserExperience;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionSummaryService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.persistence.QuestionRepository.DueReview;
import com.cheatsheet.quiz.persistence.AnswerOptionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static com.cheatsheet.quiz.TestQuestionBuilder.aQuestion;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SessionSummaryServiceTest {

    @Mock
    AnswerOptionRepository options;
    @Mock
    QuestionRepository questionRepository;

    @Mock
    com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService experienceService;

    private final Clock clock = Clock.fixed(Instant.ofEpochSecond(1_700_000_000L), ZoneOffset.UTC);
    SessionSummaryService service;

    @BeforeEach
    void setUp() {
        service = new SessionSummaryService(questionRepository, new TopicCatalogService(new AppProperties()),
                experienceService, clock, options);
    }

    @Test
    void buildSummaryWithAllCorrectAnswers() {
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        Question q2 = aQuestion().withId(2).withTopic("java").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1, q2));

        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L, 2L), "java", false, false, false);
        session.registerAnswer(true, "java");
        session.registerAnswer(true, "java");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getTotalQuestions()).isEqualTo(2);
        assertThat(summary.getPlannedQuestions()).isEqualTo(2);
        assertThat(summary.isPartial()).isFalse();
        assertThat(summary.getCorrectCount()).isEqualTo(2);
        assertThat(summary.getWrongCount()).isEqualTo(0);
        assertThat(summary.getAccuracy()).isEqualTo(100.0);
        assertThat(summary.getTopicResults()).hasSize(1);
        assertThat(summary.getTopicResults().get(0).topic()).isEqualTo("java");
        assertThat(summary.getMistakes()).isEmpty();
        assertThat(summary.getRecommendations()).anyMatch(r -> r.contains("Отличный результат"));
    }

    @Test
    void buildSummaryComputesRealSessionXpAndStreak() {
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1));
        // sessionXp суммируется той же xpFor: 2 верных по 15 + 1 неверный по 2 = 32.
        when(experienceService.xpFor(eq(true), any())).thenReturn(15L);
        when(experienceService.xpFor(eq(false), any())).thenReturn(2L);
        when(experienceService.snapshot()).thenReturn(new UserExperience(240, 7, 0));
        when(experienceService.currentStreak()).thenReturn(7);

        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L, 2L, 3L), "java", false, false, false);
        session.registerAnswer(true, "java");
        session.registerAnswer(true, "java");
        session.registerAnswer(false, "java");

        SessionSummary summary = service.buildSummary(session);

        SessionSummary.Gamification g = summary.getGamification();
        assertThat(g).isNotNull();
        assertThat(g.sessionXp()).isEqualTo(32L);
        assertThat(g.totalXp()).isEqualTo(240L);
        assertThat(g.currentStreak()).isEqualTo(7);
        assertThat(g.bestStreak()).isEqualTo(7);
        assertThat(g.newStreakRecord()).isTrue();
    }

    @Test
    void buildSummaryWithMixedAnswersGeneratesMistakesAndRecommendations() {
        Question q1 = aQuestion().withId(1).withTopic("java").withQuestionText("Q1").build();
        Question q2 = aQuestion().withId(2).withTopic("spring").withQuestionText("Q2").build();
        Question q3 = aQuestion().withId(3).withTopic("spring").withQuestionText("Q3").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1, q2, q3));

        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L, 3L), null, false, false, false);
        session.registerAnswer(true, "java");
        session.registerAnswer(false, "spring");
        session.registerAnswer(false, "spring");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getTotalQuestions()).isEqualTo(3);
        assertThat(summary.getCorrectCount()).isEqualTo(1);
        assertThat(summary.getWrongCount()).isEqualTo(2);
        assertThat(summary.getMistakes()).hasSize(2);
        assertThat(summary.getTopicResults()).hasSize(2);

        SessionSummary.TopicResult springResult = summary.getTopicResults().stream()
                .filter(tr -> "spring".equals(tr.topic()))
                .findFirst().orElseThrow();
        assertThat(springResult.correct()).isEqualTo(0);
        assertThat(springResult.wrong()).isEqualTo(2);
        assertThat(springResult.accuracy()).isEqualTo(0.0);

        assertThat(summary.getRecommendations()).anyMatch(r -> r.contains("spring") && r.contains("рекомендуется повторить"));
    }

    @Test
    void buildSummaryWithEmptySession() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(), null, false, false, false);

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getTotalQuestions()).isEqualTo(0);
        assertThat(summary.getCorrectCount()).isEqualTo(0);
        assertThat(summary.getTopicResults()).isEmpty();
        assertThat(summary.getMistakes()).isEmpty();
        // Регресс-гард: сессия без ответов (0/0, точность 0%) НЕ должна хвалить
        // «Отличный результат!». Раньше allMatch на пустом потоке темрезультатов
        // возвращал true (vacuous truth) → ложная похвала. Рекомендаций быть не должно.
        assertThat(summary.getRecommendations()).noneMatch(r -> r.contains("Отличный результат"));
        assertThat(summary.getRecommendations()).isEmpty();
    }

    @Test
    void earlyFinishKeepsAnsweredAndPlannedCountsSeparate() {
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1));
        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L, 3L), "java", false, false, false);
        session.registerAnswer(true, "java");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getTotalQuestions()).isEqualTo(1);
        assertThat(summary.getPlannedQuestions()).isEqualTo(3);
        assertThat(summary.isPartial()).isTrue();
        assertThat(summary.getAccuracy()).isEqualTo(100.0);
    }

    @Test
    void buildSummaryCountsUnknownInTotalAndHeadline() {
        // FLOW-03 + VIS-14: «не знаю» продвигает сессию, но не в correct/wrong —
        // отдельный счётчик unknown. Он входит в total (снижая accuracy) И в разбор
        // ошибок с флагом unknown: до VIS-14 headline говорил «Ошибки 2», а CTA —
        // «Разобрать ошибки: 1», и честное «не знаю» было невидимо в разборе.
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        Question q2 = aQuestion().withId(2).withTopic("java").withQuestionText("Unknown Q").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1, q2));

        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L), "java", false, false, false);
        session.registerAnswer(true, "java");
        session.registerUnknown(2L, "java");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getCorrectCount()).isEqualTo(1);
        assertThat(summary.getWrongCount()).isEqualTo(0);
        assertThat(summary.getUnknownCount()).isEqualTo(1);
        assertThat(summary.getTotalQuestions()).isEqualTo(2);
        assertThat(summary.getAccuracy()).isEqualTo(50.0);
        assertThat(summary.getMistakes())
                .as("«не знаю» обязан быть виден в разборе — это кандидат на разбор №1")
                .hasSize(1);
        assertThat(summary.getMistakes().get(0).unknown()).isTrue();
        assertThat(summary.getMistakes().get(0).questionId()).isEqualTo(2L);
        // Один знаменатель у одного слова: CTA «Разобрать ошибки: N» = wrong + unknown.
        assertThat(summary.getNextActions())
                .anySatisfy(na -> assertThat(na.label()).isEqualTo("Разобрать ошибки: 1"));
    }

    @Test
    void buildSummaryPopulatesDueCountAndTypedNextActions() {
        Question q1 = aQuestion().withId(1).withTopic("java").withQuestionText("Q1").build();
        Question q2 = aQuestion().withId(2).withTopic("spring").withQuestionText("Q2").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1, q2));
        when(questionRepository.findDueReview(null, null, false, false, clock.instant().getEpochSecond()))
                .thenReturn(Optional.of(new DueReview(7, 42L)));

        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L), null, false, false, false);
        session.registerAnswer(true, "java");
        session.registerAnswer(false, "spring");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getDueCount()).isEqualTo(7);
        assertThat(summary.getNextActions().get(2).target()).isEqualTo("42");
        assertThat(summary.getNextActions()).extracting(SessionSummary.NextAction::type)
                .containsExactly(
                        NextActionType.REVIEW_MISTAKES,
                        NextActionType.PRACTICE_WEAK_TOPIC,
                        NextActionType.REVIEW_DUE);
        assertThat(summary.getNextActions().get(0).count()).isEqualTo(1);
        assertThat(summary.getNextActions().get(1).target()).isEqualTo("spring");
        assertThat(summary.getNextActions().get(2).count()).isEqualTo(7);
    }

    @Test
    void cleanSessionWithDueBacklogPlansOnlyTheDueAction() {
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1));
        when(questionRepository.findDueReview("java", null, false, false, clock.instant().getEpochSecond()))
                .thenReturn(Optional.of(new DueReview(7, 42L)));

        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L), "java", false, false, false);
        session.registerAnswer(true, "java");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getNextActions()).extracting(SessionSummary.NextAction::type)
                .containsExactly(NextActionType.REVIEW_DUE);
        assertThat(summary.getNextActions())
                .as("два действия с одним назначением — это кнопки, предлагающие выбор, которого нет")
                .extracting(a -> a.type().getDestination().name()
                        + (a.target() != null ? ":" + a.target() : ""))
                .doesNotHaveDuplicates();
        assertThat(summary.getRecommendations())
                .as("похвала не должна исчезнуть вместе с дублирующим действием")
                .anyMatch(r -> r.startsWith("Отличный результат"));
    }

    @Test
    void buildSummaryAllCorrectProducesKeepGoingNextAction() {
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1));

        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L), "java", false, false, false);
        session.registerAnswer(true, "java");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getDueCount()).isZero();
        assertThat(summary.getNextActions()).extracting(SessionSummary.NextAction::type)
                .containsExactly(NextActionType.KEEP_GOING);
    }

    @Test
    void dueReviewKeepsGroupAndAnswerFilters() {
        String java = "programming-languages/java/java-core-interview";
        when(questionRepository.findTopics()).thenReturn(List.of(java, "frameworks/spring/spring-boot-interview"));
        when(questionRepository.findDueReview(null, List.of(java), true, true, clock.instant().getEpochSecond()))
                .thenReturn(Optional.of(new DueReview(1, 12L)));
        var session = new InterviewSession(InterviewMode.TRAINING, List.of(1L), null, "languages",
                true, true, false, true);
        session.registerAnswer(true, java);

        var summary = service.buildSummary(session);

        assertThat(summary.getDueCount()).isOne();
        assertThat(summary.getNextActions()).singleElement().extracting(SessionSummary.NextAction::target)
                .isEqualTo("12");
    }

    @Test
    void buildSummaryDueCountFailureIsSwallowed() {
        Question q1 = aQuestion().withId(1).withTopic("java").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1));
        when(questionRepository.findDueReview("java", null, false, false, clock.instant().getEpochSecond()))
                .thenThrow(new RuntimeException("db down"));

        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L), "java", false, false, false);
        session.registerAnswer(true, "java");

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getDueCount()).isZero();
        assertThat(summary.getNextActions()).extracting(SessionSummary.NextAction::type)
                .doesNotContain(NextActionType.REVIEW_DUE);
    }

    @Test
    void buildSummaryUsesQuestionTopicWhenAnswerTopicIsNull() {
        Question q1 = aQuestion().withId(1).withTopic("kotlin").withQuestionText("Q about Kotlin").build();
        when(questionRepository.findByIds(anyList())).thenReturn(List.of(q1));

        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L), null, false, false, false);
        session.registerAnswer(false);

        SessionSummary summary = service.buildSummary(session);

        assertThat(summary.getMistakes()).hasSize(1);
        assertThat(summary.getMistakes().get(0).topic()).isEqualTo("kotlin");
        assertThat(summary.getMistakes().get(0).questionText()).isEqualTo("Q about Kotlin");
    }
}
