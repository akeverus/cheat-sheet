package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.common.util.PluralUtils;
import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.TopicStats;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.page.TopicsPageService;
import com.cheatsheet.quiz.feature.interview.service.page.TopicsPageService.TopicRow;
import com.cheatsheet.quiz.feature.interview.service.page.TopicsPageService.TopicsQuery;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import org.jsoup.Jsoup;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.context.support.StaticApplicationContext;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TopicsPageServiceTest {

    private static final String TOPIC = "programming-languages/java/java-core-interview";

    @ParameterizedTest
    @CsvSource({
            // Все попытки относятся к одному вопросу.
            // верно, ошибок, освоено, к повторению, без попыток
            "0, 0, 0, 0, 10",
            "1, 0, 0, 0, 9",
            "0, 1, 0, 0, 9",
            "1, 0, 0, 1, 9",
            "3, 0, 1, 0, 9",
            "3, 1, 0, 0, 9",
            "4, 1, 0, 0, 9"
    })
    void filtersAndLabelTrackDistinctQuestionsAcrossAttempts(
            long correct, long wrong, long learned, long repeats, long fresh) {
        var facade = mock(InterviewFacade.class);
        var questions = mock(QuestionRepository.class);
        when(questions.countQuestionsByTopic()).thenReturn(Map.of(TOPIC, 10L));
        var stats = TopicStats.builder().topic(TOPIC).total(10).fresh(fresh).due(fresh + repeats)
                .correct(correct).wrong(wrong).learned(learned).build();
        when(facade.getTopicStats()).thenReturn(List.of(stats));
        var service = new TopicsPageService(facade, new TopicCatalogService(new AppProperties()),
                questions, new TopicUtils(new TopicDisplayNames()), new AppProperties());

        boolean started = correct + wrong > 0;
        assertThat(service.build(TopicsQuery.of("", "new")).matchedTopicCount()).isEqualTo(started ? 0 : 1);
        assertThat(service.build(TopicsQuery.of("", "progress")).matchedTopicCount()).isEqualTo(started ? 1 : 0);
        assertThat(service.build(TopicsQuery.of("", "due")).matchedTopicCount()).isEqualTo(repeats);

        var row = service.build(TopicsQuery.of("", "all")).sections().get(0).topics().get(0);
        if (started) {
            assertThat(renderStatus(row)).contains("Охват 1 из 10", "Без попыток 9", learned * 10 + "% освоено")
                    .doesNotContain("не начата");
        } else {
            assertThat(renderStatus(row)).contains("не начата");
        }
    }

    @ParameterizedTest
    @CsvSource({"sm2, 3, 3 раза подряд", "sm2, 5, 5 раз подряд", "fsrs, 3,"})
    void guideExplainsOnlyTheConfiguredSm2Threshold(String algorithm, int threshold, String streak) {
        var properties = new AppProperties();
        properties.getScheduling().setAlgorithm(algorithm);
        properties.getInterview().setLearnedRepetitions(threshold);
        try (var beans = new StaticApplicationContext()) {
            beans.getBeanFactory().registerSingleton("appProperties", properties);
            beans.getBeanFactory().registerSingleton("plural", new PluralUtils());
            beans.refresh();
            var context = new Context(Locale.ROOT);
            context.setVariable("catalogSections", List.of("languages"));
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            String guide = Jsoup.parse(engine().process("topics", Set.of("p.catalog-guide"), context)).text();
            assertThat(guide).contains("Охват");
            if (streak == null) {
                assertThat(guide).doesNotContain("подряд");
            } else {
                assertThat(guide).contains(streak);
            }
        }
    }

    private SpringTemplateEngine engine() {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        return engine;
    }

    private String renderStatus(TopicRow row) {
        String html = engine().process("topics", Set.of("td.catalog-status"),
                new Context(Locale.ROOT, Map.of("row", row)));
        return Jsoup.parseBodyFragment("<table><tr>" + html + "</tr></table>").text();
    }
}
