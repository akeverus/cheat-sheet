package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.api.mapper.view.MvcModelAttributeMapper;
import com.cheatsheet.quiz.common.util.ModeUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.Difficulty;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewStats;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.QuestionType;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.page.AnswerPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.BookmarkService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnswerPageServiceTest {

    @Mock
    InterviewFacade facade;
    @Mock
    QuestionRepository questionRepository;
    @Mock
    TopicCatalogService topicCatalogService;
    @Mock
    com.cheatsheet.quiz.feature.interview.usecase.stats.LearningMetricsService learningMetricsService;

    @Mock
    BookmarkService bookmarkService;

    AnswerPageService service;

    @BeforeEach
    void setUp() {
        // ExperienceService — настоящий, а не мок: xpFor чистая и не трогает поля,
        // поэтому тест проверяет реальную формулу, а не заглушку.
        service = new AnswerPageService(facade, questionRepository, topicCatalogService,
                learningMetricsService, new ExperienceService(null, null, null, null), bookmarkService);
    }

    @ParameterizedTest
    @CsvSource({"fsrs, 4, через 4 дня", "sm2, 1, завтра"})
    void buildsTrainingPageWithTheScheduleFromTheAnswer(String algorithm, int interval, String whenText) {
        Question question = Question.builder()
                .id(1L)
                .slug("slug")
                .sourceSlug("source")
                .filePath("file")
                .topic("java")
                .questionText("q")
                .answerMarkdown("answer-md")
                .sourceHash("hash")
                .questionType(QuestionType.TEXT)
                // Пробельная диаграмма: страница должна счесть её отсутствующей.
                .diagramMermaid("   ")
                .difficulty(Difficulty.MEDIUM)
                .shortExplanation("short explanation long enough")
                .detailedExplanation("detailed explanation long enough for state building")
                .commonMistake("common mistake")
                .tags(List.of("java"))
                .build();
        AnswerOption option = new AnswerOption(10L, 1L, "opt", true, 0, "OPENAI", null);
        AnswerResult result = new AnswerResult(
                question, List.of(option), option, option, true,
                new ReviewState(1L, 1, interval, 2.5, 1_800_000_000L + interval * 86_400L, ReviewResult.CORRECT, 1, 0),
                AnswerDisplayMode.FULL
        );
        InterviewFilter filter = new InterviewFilter("java", "backend", false, false, false, true);
        when(learningMetricsService.compute()).thenReturn(new com.cheatsheet.quiz.domain.LearningMetrics(
                10, 8, 2, 10, 7, 3, 70.0, 70.0, -1.0, -1.0, 5, 0, 2, 1200.0));
        when(questionRepository.findTopics()).thenReturn(List.of("java"));
        when(topicCatalogService.normalizeGroup("backend")).thenReturn("backend");
        when(topicCatalogService.filterAndSortTopics(List.of("java"), "backend", true)).thenReturn(List.of("java"));
        when(topicCatalogService.groupOptions(List.of("java"))).thenReturn(List.of());
        when(facade.renderMarkdown("answer-md")).thenReturn("<p>answer</p>");
        when(facade.findRelated(anyLong(), org.mockito.ArgumentMatchers.eq("java"))).thenReturn(List.of());

        when(bookmarkService.isBookmarked(1L)).thenReturn(true);
        AnswerPageService.AnswerPageState state = service.build(result, filter, null);

        assertThat(state.bookmarked()).isTrue();
        assertThat(state.mode()).isEqualTo(InterviewMode.TRAINING);
        assertThat(state.diagram()).isNull();
        assertThat(state.answerHtml()).isEqualTo("<p>answer</p>");
        assertThat(state.stats().total()).isEqualTo(10);
        // Верный ответ на MEDIUM: 10 × 1.5. Страница обязана показать ровно ту же
        // величину, что листенер начислил на AnswerEvent.
        assertThat(state.xpAwarded()).isEqualTo(15L);
        assertThat(state.reviewState()).isEqualTo(result.updatedState());

        AppProperties properties = new AppProperties();
        properties.getScheduling().setAlgorithm(algorithm);
        var model = new ExtendedModelMap();
        new MvcModelAttributeMapper(properties, new ModeUtils(), topicCatalogService).applyAnswerPageState(model, state);
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var html = Jsoup.parse(engine.process("result",
                Set.of("span[class='next-review-when']", "details[class='sm2-details']"),
                new Context(Locale.ROOT, model.asMap())));
        assertThat(html.select(".next-review-when").text()).isEqualTo(whenText);
        assertThat(html.select(".sm2-grid").text()).contains("Интервал " + interval + " дн.", "Следующее повторение");
        if (algorithm.equals("sm2")) {
            assertThat(html.text()).contains("Повторений", "Коэффициент сложности");
        } else {
            assertThat(html.text()).doesNotContain("Повторений", "Коэффициент сложности");
        }
    }
}
