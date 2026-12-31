package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.domain.UserExperience;
import com.cheatsheet.quiz.feature.interview.controller.TheoryController;
import com.cheatsheet.quiz.feature.interview.service.core.TrainingSessionService;
import com.cheatsheet.quiz.feature.interview.service.flow.SessionSummaryService;
import com.cheatsheet.quiz.feature.interview.service.page.TheoryPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.review.SpacedRepetitionService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import com.cheatsheet.quiz.persistence.OwnerContext;
import com.cheatsheet.quiz.persistence.AnswerOptionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.cheatsheet.quiz.persistence.UserTopicStatsRepository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.Set;
import java.util.stream.LongStream;

import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.context.support.StaticApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.ui.ExtendedModelMap;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/** Playwright supplies an isolated output directory and H2 on the test classpath. */
@EnabledIfEnvironmentVariable(named = "JOURNEY_DIR", matches = ".+")
class LearningJourneyTest {
    private final Path output = Path.of(System.getenv("JOURNEY_DIR"));
    private final MarkdownRenderService markdown = new MarkdownRenderService(new AppProperties());

    @Test
    void theoryPreservesTheAttemptAndOnlyTheFirstReviewBecomesDue() throws Exception {
        try (var db = new SingleConnectionDataSource("jdbc:h2:mem:;MODE=PostgreSQL", true)) {
            var jdbc = new JdbcTemplate(db);
            var ids = LongStream.rangeClosed(1, 10).boxed().toList();
            jdbc.execute("""
                    CREATE TABLE questions(id BIGINT PRIMARY KEY, slug VARCHAR, source_slug VARCHAR,
                      file_path VARCHAR, topic VARCHAR, question_text VARCHAR, answer_markdown VARCHAR,
                      is_important BOOLEAN, source_hash VARCHAR, question_type VARCHAR, code_snippet VARCHAR,
                      diagram_mermaid VARCHAR, takeaway VARCHAR, difficulty VARCHAR, short_explanation VARCHAR,
                      detailed_explanation VARCHAR, common_mistake VARCHAR, tags VARCHAR)
                    """);
            jdbc.execute("""
                    CREATE TABLE review_state(question_id BIGINT PRIMARY KEY, owner_key VARCHAR,
                      correct_count INT, wrong_count INT, next_review_at BIGINT, last_result VARCHAR)
                    """);
            for (long id : ids) {
                jdbc.update("""
                        INSERT INTO questions(id, slug, topic, question_text, answer_markdown, question_type)
                        VALUES (?, ?, 'demo', ?, ?, 'TEXT')
                        """, id, "demo.md#Q" + id, "Вопрос " + id, "**Правило " + id + "**");
            }

            var questions = new QuestionRepository(jdbc);
            var session = new InterviewSession(InterviewMode.TRAINING, ids, "demo", false, false, false);
            long due = 0;
            for (long id : ids) {
                boolean correct = id != 1;
                if (correct) {
                    session.registerAnswer(true, "demo");
                } else {
                    var result = SessionSummaryActionsTest.wrongAnswer(0);
                    session.rememberShownOptions(id, result.options());
                    session.registerMcqAnswer(result);
                }
                var scheduler = new SpacedRepetitionService(clock(100 + id));
                var state = scheduler.applyAnswer(new ReviewState(id, 0, 0, 2.5, 0, ReviewResult.NEW, 0, 0), correct);
                jdbc.update("INSERT INTO review_state VALUES (?, ?, ?, ?, ?, ?)", id, OwnerContext.current(),
                        state.correctCount(), state.wrongCount(), state.nextReviewAt(), state.lastResult().name());
                if (id == 1) {
                    due = state.nextReviewAt();
                    assertThat(due).isEqualTo(101 + 86400);
                    var before = jdbc.queryForList("SELECT * FROM review_state");
                    var model = new ExtendedModelMap();
                    var controller = new TheoryController(new TheoryPageService(questions));
                    var view = controller.read(null, "demo", "Q7", model);
                    var theory = render(view, Set.of("main"), model);
                    assertThat(Jsoup.parse(theory).select("article strong").text()).isEqualTo("Правило 7");
                    Files.writeString(output.resolve("theory.html"), theory);
                    assertThat(jdbc.queryForList("SELECT * FROM review_state")).isEqualTo(before);
                    assertThat(session.getAnswerHistory()).hasSize(1);
                    assertThat(questions.findDueReview("demo", null, false, false, 102)).isEmpty();
                }
            }
            assertThat(session.isFinished()).isTrue();
            var experience = mock(ExperienceService.class);
            when(experience.snapshot()).thenReturn(UserExperience.EMPTY);
            var properties = new AppProperties();
            var catalog = new TopicCatalogService(properties);
            for (int count : new int[]{0, 1}) {
                var now = clock(due - 1 + count);
                var training = new TrainingSessionService(questions, mock(UserTopicStatsRepository.class),
                        catalog, now, properties);
                var review = training.startDueReview();
                assertThat(review.getTotal()).isEqualTo(count);
                if (count == 1) {
                    assertThat(review.currentQuestionId()).isEqualTo(1L);
                }
                var service = new SessionSummaryService(questions, catalog, experience, now, mock(AnswerOptionRepository.class));
                var summary = service.buildSummary(session);
                assertThat(summary.getDueCount()).isEqualTo(count);
                assertThat(summary.getCorrectCount()).isEqualTo(9);
                assertThat(summary.getWrongCount()).isOne();
                var html = render("session-summary", Set.of("section.summary-hero", "nav.summary-actions",
                        "section#session-mistakes"), Map.of("summary", summary, "summaryRetryId", "fixture"));
                Files.writeString(output.resolve("summary-" + count + ".html"), html);
                if (count == 0) {
                    var repeated = service.buildSummary(SessionSummaryActionsTest.repeatedQuestion());
                    Files.writeString(output.resolve("repeated.html"), render("session-summary",
                            Set.of("section#session-mistakes"), Map.of("summary", repeated)));
                }
            }
            Files.writeString(output.resolve("rest.html"), markdown.toHtml("""
                    ```java
                    int value = 1;
                    value++;
                    ```

                    [[demo#Q7|Правило инкремента]]
                    """));
        }
    }

    private Clock clock(long seconds) {
        return Clock.fixed(Instant.ofEpochSecond(seconds), ZoneOffset.UTC);
    }

    private String render(String template, Set<String> selectors, Map<String, Object> model) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var request = new MockHttpServletRequest();
        if ("theory".equals(template)) {
            request.setParameter("from", "feedback");
        }
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, new MockHttpServletResponse()));
        try (var beans = new StaticApplicationContext()) {
            beans.getBeanFactory().registerSingleton("topicUtils", new TopicUtils(new TopicDisplayNames()));
            beans.getBeanFactory().registerSingleton("markdownRenderService", markdown);
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            context.setVariables(model);
            return engine.process(template, selectors, context);
        }
    }
}
