package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.feature.interview.controller.TheoryController;
import com.cheatsheet.quiz.feature.interview.service.page.TheoryPageService;
import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository.TheorySection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.thymeleaf.context.AbstractContext;
import org.thymeleaf.context.Context;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

class TheoryPageTest {
    private final QuestionRepository questions = mock(QuestionRepository.class);
    private final TheoryController controller = new TheoryController(new TheoryPageService(questions));
    private final List<TheorySection> sections = List.of(new TheorySection(21, "demo.md#Q1", "Первый"),
            new TheorySection(37, "demo.md#Q7", "Седьмой"));
    private final Question seventh = Question.builder().id(37).slug("demo.md#Q7").topic("demo").questionText("Седьмой")
            .answerMarkdown("**Ответ Q7**").build();

    @Test
    void longAnswerHasDistinctAnchorsAndAccessibleScrollAreasBeforeScriptsRun() throws Exception {
        var lesson = Question.builder().id(39).slug("demo.md#Q8").topic("demo").questionText("Пример")
                .answerMarkdown("""
                        ### Сравнение

                        ```java
                        int result = 42;
                        ```

                        ### Сравнение

                        | A | B |
                        |---|---|
                        | 1 | 2 |

                        **Вывод.** [[demo#Q7|Другой случай]]
                        """).build();
        when(questions.findById(39)).thenReturn(Optional.of(lesson));

        var page = render("/theory?questionId=39&from=feedback");
        var entries = page.select(".reading-index a");
        assertThat(entries.eachText()).containsExactly("Сравнение", "Листинг 1", "Сравнение", "Таблица 1", "Вывод.");
        assertThat(entries.eachAttr("href")).doesNotHaveDuplicates();
        for (var entry : entries) {
            assertThat(page.select(".reading-text " + entry.attr("href"))).hasSize(1);
        }
        assertThat(page.select(".reading-text [role=region][tabindex=0]").eachAttr("aria-label"))
                .containsExactly("Листинг 1", "Таблица 1");
        assertThat(page.select(".reading-text pre code").text()).isEqualTo("int result = 42;");
        assertThat(page.select(".reading-text table th")).hasSize(2);
        assertThat(page.select("label input#wrap-listings[type=checkbox]")).hasSize(1);
        assertThat(page.select(".reading-text a").attr("href")).isEqualTo("/theory?from=feedback&topic=demo&section=Q7");
        assertThat(page.select(".theory-parent").attr("href")).isEqualTo("/theory?topic=demo&from=feedback");
        assertThat(page.select("#return-after-reading[hidden]")).hasSize(1);

        var direct = render("/theory?questionId=39");
        assertThat(direct.select(".reading-text a").attr("href")).isEqualTo("/theory?topic=demo&section=Q7");
        assertThat(direct.select("#return-after-reading")).isEmpty();
    }

    @Test
    void examplesFollowTheSourceSlugAndKeepResultsOutsideCopiedCode() throws Exception {
        var sql = Question.builder().id(41).slug("databases/sql-interview.md#Q22").topic("sql")
                .questionText("Фильтр").answerMarkdown("Исходный ответ").build();
        var java = Question.builder().id(42).slug("code-quality/refactoring-patterns-interview.md#Q8")
                .topic("refactoring").questionText("Порядок").answerMarkdown("Исходный ответ").build();
        when(questions.findById(41)).thenReturn(Optional.of(sql));
        when(questions.findById(42)).thenReturn(Optional.of(java));
        var join = render("/theory?questionId=41&from=feedback");
        assertThat(join.select(".theory-rule").text()).contains("LEFT JOIN");
        assertThat(join.select(".theory-example pre code").text()).contains("WHERE").doesNotContain("Итог");
        assertThat(join.select(".theory-example tbody tr")).hasSize(2);
        assertThat(join.select(".theory-end a").attr("href")).isEqualTo("#main-content");
        var calls = render("/theory?questionId=42");
        assertThat(calls.select(".theory-example pre code").text()).contains("send()").doesNotContain("Итог");
        assertThat(calls.select(".theory-example ol")).hasSize(2);
        assertThat(calls.select(".theory-end")).isEmpty();
        assertThat(calls.select("article").text()).contains("Исходный ответ");
    }

    @Test
    void opensOnlyTheLinkedSection() throws Exception {
        when(questions.findTheorySections("demo")).thenReturn(sections);
        when(questions.findById(37)).thenReturn(Optional.of(seventh));
        var page = render("/theory?topic=demo&section=Q7");
        assertThat(page.select("article h1").text()).isEqualTo("Седьмой");
        assertThat(page.select("article strong").text()).isEqualTo("Ответ Q7");
        verify(questions).findTheorySections("demo");
        verify(questions).findById(37);
        verifyNoMoreInteractions(questions);
    }

    @Test
    void missingSectionShowsOverviewWithoutPickingAnotherQuestion() throws Exception {
        when(questions.findTheorySections("demo")).thenReturn(sections);
        var missing = render("/theory?topic=demo&section=Q999");
        assertThat(missing.text()).contains("Q999", "не найден");
        assertThat(missing.select("article")).isEmpty();
        var overview = render("/theory?topic=demo");
        assertThat(overview.text()).doesNotContain("не найден");
        assertThat(overview.select("nav a").eachAttr("href"))
                .containsExactly("/theory?questionId=21", "/theory?questionId=37");
        assertThat(missing.select("nav").html()).isEqualTo(overview.select("nav").html());
    }

    @Test
    void directLinkWorksWithoutSessionAndDoesNotExposeAttemptDetails() throws Exception {
        when(questions.findById(37)).thenReturn(Optional.of(seventh));
        var page = render("/theory?questionId=37");
        assertThat(page.select("article strong").text()).isEqualTo("Ответ Q7");
        assertThat(page.select("form, input, [data-option-id], #return-to-feedback, #feedback-fallback")).isEmpty();
        assertThat(page.select("a[href^=/practice]").eachAttr("href")).containsExactly("/practice?questionId=37");
        assertThat(page.select("a[href^=/theory]").eachAttr("href")).containsExactly("/theory?topic=demo");
        assertThat(page.select("a[href^=/theory]").text()).contains("Demo");
        assertThat(render("/theory?questionId=38").text()).contains("больше недоступен");
    }

    @Test
    void linksFromFeedbackKeepTheOriginalTabAndDoNotStartPractice() throws Exception {
        when(questions.findTheorySections("demo")).thenReturn(sections);
        when(questions.findById(37)).thenReturn(Optional.of(seventh));
        var reader = render("/theory?topic=demo&section=Q7&from=feedback");
        assertThat(reader.select("#return-to-feedback[hidden]")).hasSize(1);
        assertThat(reader.select("#feedback-fallback").text()).contains("закройте");
        assertThat(reader.select("a[href^=/practice], form, input")).isEmpty();
        assertThat(reader.select("nav a").eachAttr("href")).containsExactly(
                "/theory?questionId=21&from=feedback", "/theory?questionId=37&from=feedback");
        assertThat(reader.select("nav a[aria-current=page]").text()).isEqualTo("Седьмой");
        var missing = render("/theory?questionId=999&from=feedback");
        assertThat(missing.select("#feedback-fallback")).hasSize(1);
        assertThat(missing.select("a[href^=/practice]")).isEmpty();
    }

    @Test
    void shortNameMustIdentifyExactlyOneTopic() throws Exception {
        when(questions.findTopics()).thenReturn(List.of("one/demo", "two/demo")).thenReturn(List.of("one/demo"));
        when(questions.findTheorySections("one/demo")).thenReturn(sections);
        assertThat(render("/theory?topic=demo").text()).contains("Нужен полный путь");
        assertThat(render("/theory?topic=demo.md").select("nav a")).hasSize(2);
    }

    record Option(long id, String explanation) {}
    record QuestionRef(long id) {}
    record Result(Option correct, Option selected, List<Option> options, QuestionRef question) {}

    @Test
    void serverResultLinksOpenTheoryWithoutSubmittingTheAnswerAgain() {
        var correct = new Option(21, """
                Почему верно.

                ```java
                int result = 7;
                ```

                См. [[demo#Q7|Правило]].
                """);
        var selected = new Option(37, "См. [[demo#Q7|Причина ошибки]].");
        var doc = renderFragment("result", Set.of("div.explanation-panel", "details.distractor-panel"),
                new Context(Locale.ROOT, java.util.Map.of(
                        "result", new Result(correct, selected, List.of(correct, selected), new QuestionRef(21)),
                        "hasDistractorAnalysis", true)));

        assertThat(doc.select("div.correct-reason pre code").text()).isEqualTo("int result = 7;");
        assertThat(doc.select(".distractor-row-mine").text()).contains("Причина ошибки");
        var links = doc.select("a[href*=section]");
        assertThat(links.eachAttr("href")).containsExactly("/theory?from=feedback&topic=demo&section=Q7",
                "/theory?from=feedback&topic=demo&section=Q7");
        assertThat(links).allMatch(link -> link.attr("target").equals("_blank")
                && link.attr("rel").equals("noopener noreferrer"));
        assertThat(doc.select("form")).isEmpty();
    }

    private Document render(String url) throws Exception {
        var mvc = MockMvcBuilders.standaloneSetup(controller).setSingleView(
                (model, request, response) -> {}).build();
        var result = mvc.perform(get(url)).andExpect(view().name("theory")).andReturn();
        assertThat(result.getRequest().getSession(false)).isNull();
        var web = JakartaServletWebApplication.buildApplication(result.getRequest().getServletContext());
        var context = new WebContext(web.buildExchange(result.getRequest(), result.getResponse()));
        context.setVariables(result.getModelAndView().getModel());
        return renderFragment("theory", Set.of("main"), context);
    }

    private Document renderFragment(String template, Set<String> selectors, AbstractContext context) {
        try (var beans = new GenericApplicationContext()) {
            beans.getBeanFactory().registerSingleton("markdownRenderService", new MarkdownRenderService(new AppProperties()));
            beans.getBeanFactory().registerSingleton("topicUtils", new TopicUtils(new TopicDisplayNames()));
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            var resolver = new ClassLoaderTemplateResolver();
            resolver.setPrefix("templates/");
            resolver.setSuffix(".html");
            resolver.setCharacterEncoding("UTF-8");
            var engine = new SpringTemplateEngine();
            engine.setTemplateResolver(resolver);
            return Jsoup.parse(engine.process(template, selectors, context));
        }
    }
}
