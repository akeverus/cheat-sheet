package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.jsoup.Jsoup;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.context.support.GenericApplicationContext;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import static org.assertj.core.api.Assertions.assertThat;

class FeedbackTemplateTest {
    record Option(long id, String optionText, String explanation) {}
    record Result(List<Option> options, Option selected, Option correct) {
        public Question question() { return new Question(11); }
    }
    record Question(long id) {}

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 1})
    void explainsCorrectAnswerAndMarksOnlySelectedMistake(int selected) {
        var options = List.of(new Option(8, "A. Сохранить позицию до записи", "wrong"), new Option(3, "B. Повторить запись", """
                **Развёрнутое объяснение.** First

                **Пример.** ```kotlin
                val result = await()
                ```

                **Когда применять.** Last
                """));
        var result = new Result(options, selected < 0 ? null : options.get(selected), options.get(1));
        var renderer = new MarkdownRenderService(null);

        try (var beans = new GenericApplicationContext()) {
            beans.getBeanFactory().registerSingleton("markdownRenderService", renderer);
            beans.refresh();
            var context = new Context(Locale.ROOT);
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            context.setVariable("result", result);
            context.setVariable("hasDistractorAnalysis", true);
            context.setVariable("answerLeadHtml", "<p>Theory</p>");
            var resolver = new ClassLoaderTemplateResolver();
            resolver.setPrefix("templates/");
            resolver.setSuffix(".html");
            resolver.setCharacterEncoding("UTF-8");
            var engine = new SpringTemplateEngine();
            engine.setTemplateResolver(resolver);
            var html = engine.process("result", Set.of("div.feedback-insight", "div.options", "div.explanation-panel",
                    "details.distractor-panel", "a.result-reason-link"), context);
            var document = Jsoup.parse(html);
            assertThat(document.select(".answer-comparison")).hasSize(selected == 0 ? 1 : 0);
            assertThat(document.select(".options [role=listitem] > span:first-child").eachText())
                    .containsExactly("A. Сохранить позицию до записи", "B. Повторить запись");
            assertThat(document.select(".feedback-insight p").text()).isEqualTo(selected == 0 ? "wrong" : "First");
            assertThat(document.select("a.result-reason-link").attr("href")).isEqualTo("#answer-reason");
            assertThat(document.select("#answer-reason[tabindex=-1]")).hasSize(1);
            assertThat(document.select("a[target=_blank][rel~=noopener]").attr("href")).isEqualTo("/theory?from=feedback&questionId=11");
            assertThat(document.select(".correct-reason pre code.language-kotlin").text())
                    .isEqualTo("val result = await()");
            assertThat(document.select(".correct-reason p").eachText())
                    .contains("Развёрнутое объяснение. First", "Когда применять. Last");
            assertThat(document.select(".result-lead").text()).isEqualTo("Theory");
            assertThat(document.select(".distractor-row").text())
                    .isEqualTo((selected == 0 ? "Твой выбор " : "") + "A. Неверно. wrong");
        }
    }
}
