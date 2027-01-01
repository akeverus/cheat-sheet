package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.config.web.CspNonceFilter;
import com.cheatsheet.quiz.config.web.CssBundleService;
import com.cheatsheet.quiz.config.web.JsPreloadService;
import com.cheatsheet.quiz.config.web.NavSections;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.BlockType;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewQuestion;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.QuestionType;
import com.cheatsheet.quiz.feature.interview.mapper.ContentBlockMapper;
import com.cheatsheet.quiz.infrastructure.render.AnswerHtmlSplitter;
import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import com.cheatsheet.quiz.service.diagram.DiagramPaletteNormalizer;
import com.cheatsheet.quiz.service.imports.MarkdownQuestionParser;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.context.support.StaticApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.web.servlet.resource.ResourceUrlProvider;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class QuizInputRenderTest {
    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void keepsInputSeparateFromTheory(boolean withSolution, @TempDir Path dir) throws Exception {
        var source = dir.resolve("demo.md");
        String solution = """
                ```python
                winner = min(participants, key=lambda row: row.time)
                print("SOLUTION", winner)
                ```
                """;
        Files.writeString(source, """
                ## Q1. Кто быстрее по таблице и что напечатает код?

                > [!quiz-input]
                > | Участник | Время | Группа | Город | Номер | Команда | Финиш |
                > | --- | --- | --- | --- | --- | --- | --- |
                > | А | 12 | X\\|Y | Казань | 103 | Север | 1 |
                > | Б | 9 | Z | Омск | 204 | Юг | 2 |
                >
                > ```python
                > print(2 + 2)
                > ```

                ### Разбор

                Быстрее Б. Программа напечатает четыре.
                """ + (withSolution ? solution : ""));
        var props = new AppProperties();
        var parsed = new MarkdownQuestionParser(props, new DiagramPaletteNormalizer()).parse(source).get(0);
        assertThat(parsed.codeSnippet()).isEqualTo("print(2 + 2)");
        assertThat(parsed.questionType()).isEqualTo(QuestionType.CODE);
        var question = Question.forImport("demo.md#Q1", "demo.md", "demo", parsed.questionText(),
                parsed.answerMarkdown(), parsed.important(), "demo", parsed.questionType(), parsed.codeSnippet())
                .toBuilder().id(42).codeSnippet(withSolution ? "STALE" : parsed.codeSnippet())
                .diagramMermaid(withSolution ? "STALE" : null).build();
        String answerHtml = new MarkdownRenderService(props).toHtml(question.answerMarkdown());
        assertThat(AnswerHtmlSplitter.split(answerHtml))
                .isEqualTo(new AnswerHtmlSplitter.Split("", answerHtml.trim()));
        var after = Jsoup.parse(answerHtml);
        assertThat(after.text()).doesNotContain("quiz-input");
        assertThat(after.select(".table-scroll th").eachText())
                .containsExactly("Участник", "Время", "Группа", "Город", "Номер", "Команда", "Финиш");
        assertThat(after.select(".table-scroll td").eachText()).containsExactly(
                "А", "12", "X|Y", "Казань", "103", "Север", "1", "Б", "9", "Z", "Омск", "204", "Юг", "2");
        assertThat(after.select("pre code").first().text().trim()).isEqualTo("print(2 + 2)");
        assertThat(after.text()).contains("Быстрее Б");
        if (withSolution) {
            assertThat(after.text()).contains("SOLUTION");
        }

        var request = new MockHttpServletRequest("GET", "/practice");
        var response = new MockHttpServletResponse();
        var css = new CssBundleService(new ResourceUrlProvider());
        response.setCharacterEncoding("UTF-8");
        new CspNonceFilter().doFilter(request, response, (req, res) ->
                res.getWriter().write(render(request, response, css, question, false)));
        var before = Jsoup.parse(response.getContentAsString());
        assertThat(before.select(".question-code code").eachText()).containsExactly("print(2 + 2)");
        assertThat(before.select(".quiz-input th").eachText()).isEqualTo(after.select("th").eachText());
        assertThat(before.select(".quiz-input td").eachText()).isEqualTo(after.select("td").eachText());
        assertThat(before.html()).doesNotContain("SOLUTION", "Быстрее Б", "STALE", "[!quiz-input]");
    }

    private String render(MockHttpServletRequest request, MockHttpServletResponse response,
                          CssBundleService css, Question question, boolean withDiagram) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, response));
        var options = List.of(new AnswerOption(1, 42, "A. 6", false, 1, "demo", null),
                new AnswerOption(2, 42, "B. 7", true, 2, "demo", null));
        context.setVariable("current", new InterviewQuestion(question, options, null));
        var session = new InterviewSession(InterviewMode.TRAINING,
                List.of(42L, 43L), "demo", false, false, false);
        context.setVariable("interviewSession", session);
        context.setVariable("visibleTotal", session.getTotal());
        context.setVariable("extraExamQuestion", false);
        context.setVariable("focusModeHintText", "Выбери один вариант.");
        context.setVariable("focusModeChipText", "Тренировка");
        context.setVariable("flashcardMode", false);
        context.setVariable("reviewMode", false);
        context.setVariable("studyLearnPhase", false);
        context.setVariable("needsMermaid", withDiagram);
        for (var block : new ContentBlockMapper().toContentBlocks(question)) {
            context.setVariable(block.type() == BlockType.CODE ? "codeBlock" : "diagramBlock", block);
        }
        try (var beans = new StaticApplicationContext()) {
            var registry = beans.getBeanFactory();
            registry.registerSingleton("topicUtils", new TopicUtils(new TopicDisplayNames()));
            registry.registerSingleton("markdownRenderService", new MarkdownRenderService(new AppProperties()));
            registry.registerSingleton("cssBundle", css);
            registry.registerSingleton("jsPreload", new JsPreloadService());
            registry.registerSingleton("nav", new NavSections());
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            return engine.process("focus-training", context);
        }
    }
}
