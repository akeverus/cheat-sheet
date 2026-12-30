package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.common.util.PluralUtils;
import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.LearningMetrics;
import com.cheatsheet.quiz.domain.TopicStats;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.page.StatsPageService.TopicTableView;
import com.cheatsheet.quiz.feature.interview.service.page.StatsPageService.WrongQuestionItem;
import com.cheatsheet.quiz.feature.interview.service.page.TopicsPageService;
import com.cheatsheet.quiz.feature.interview.service.page.TopicsPageService.TopicsQuery;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.feature.interview.usecase.stats.MetricDefinitions;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import org.jsoup.Jsoup;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.context.support.StaticApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SchedulerProgressTest {

    @ParameterizedTest
    @ValueSource(strings = {"sm2", "fsrs"})
    void catalogAndStatisticsRespectScheduler(String algorithm) {
        var properties = new AppProperties();
        properties.getScheduling().setAlgorithm(algorithm);
        var fsrs = properties.getScheduling().isFsrs();
        // В FSRS у первой карточки после ошибки осталось repetitions=3, у второй после трёх успехов всё ещё 0.
        var rows = List.of(new TopicStats("java", 1, 1, 0, 1, 3, 1, 15),
                new TopicStats("sql", 9, 8, 8, 0, 3, 0, 0));
        var questions = mock(QuestionRepository.class);
        when(questions.countQuestionsByTopic()).thenReturn(Map.of("java", 1L, "sql", 9L));
        var facade = mock(InterviewFacade.class);
        when(facade.getTopicStats()).thenReturn(rows);
        var topics = new TopicUtils(new TopicDisplayNames());
        var service = new TopicsPageService(facade, new TopicCatalogService(properties), questions, topics, properties);
        assertThat(service.build(TopicsQuery.of("", "progress")).matchedTopicCount()).isEqualTo(fsrs ? 2 : 1);

        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var request = new MockHttpServletRequest();
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, new MockHttpServletResponse()), Locale.ROOT);
        try (var beans = new StaticApplicationContext()) {
            beans.getBeanFactory().registerSingleton("topicUtils", topics);
            beans.getBeanFactory().registerSingleton("plural", new PluralUtils());
            beans.getBeanFactory().registerSingleton("appProperties", properties);
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            context.setVariable("catalogSections", service.build(TopicsQuery.of("", "all")).sections());
            context.setVariable("catalogFilterActive", true);
            var catalog = Jsoup.parse(engine.process("topics",
                    Set.of("p.catalog-guide", "div.catalog-legend", "details.catalog-group"), context));
            assertThat(catalog.text()).contains("Охват 1 из 9", "Без попыток 8");
            assertThat(catalog.select("progress").stream().mapToInt(el -> Integer.parseInt(el.attr("value"))).sum())
                    .isEqualTo(fsrs ? 2 : 1);

            context.setVariable("metrics", LearningMetrics.EMPTY.toBuilder().cardsTotal(10).cardsSeen(2)
                    .cardsMastered(1).dueNow(9).dueFresh(8).build());
            context.setVariable("metricDefinitions", MetricDefinitions.catalog());
            context.setVariable("topicStats", rows);
            context.setVariable("topicTable", TopicTableView.of(rows));
            context.setVariable("recentWrongQuestions", List.of(
                    new WrongQuestionItem(42, "java", "Java", "Как устроен список?", 1, 0, 1890000000L, null)));
            var stats = Jsoup.parse(engine.process("stats", Set.of("section.dashboard-grid", "details.metrics-legend",
                    "div.charts-row", "table#topic-table", "section.wrong-questions", "form.stats-due"), context));
            assertThat(stats.select(".stats-due[method=post]").attr("action")).isEqualTo("/review/due");
            assertThat(stats.select(".wrong-question-item .question-links a").eachAttr("href"))
                    .containsExactly("/practice?questionId=42&topic=java", "/theory?questionId=42");
            assertThat(stats.select(".wrong-deadline time").attr("datetime")).doesNotContain("[");
            assertThat(stats.select("#topicAccuracyChart")).hasSize(1);
            assertThat(stats.select(".topic-progress-label").eachText()).containsExactly("1/1", "1/9");
            assertThat(stats.select(".topic-progress-bar").first().attr("aria-label"))
                    .startsWith("Охват");
            assertThat(stats.text()).contains("Охват вопросов", "2 из 10")
                    .doesNotContain("Освоено", "Освоенные");
            assertThat(stats.select("#topicProgressChart")).hasSize(1);
            if (fsrs) {
                assertThat(catalog.text()).contains("С ответом", "SM-2").doesNotContain("Освоено", "% освоено");
                assertThat(stats.text()).doesNotContain("Зрелость");
                assertThat(stats.select(".maturity-badge")).isEmpty();
            } else {
                assertThat(catalog.text()).contains("Освоено", "100% освоено");
                assertThat(stats.text()).contains("Зрелость");
                assertThat(stats.select(".maturity-badge")).hasSize(2);
            }
        }
    }
}
