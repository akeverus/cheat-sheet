package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.config.web.CssBundleService;
import com.cheatsheet.quiz.config.web.JsPreloadService;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.PausedSessionInfo;
import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.StaticApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ReviewQuestionAccessibilityTest {

    @Test
    void reviewIdentifiesEachQuestionEvenWhenAnswersMatch() {
        String prefix = "Если ссылка на объект объявлена как final и передана в метод в качестве аргумента, ";
        var first = render(prefix + "можно ли изменить `String`?", false);
        var second = render(prefix + "можно ли изменить `StringBuilder`?", true);
        assertThat(first.title()).contains(prefix + "можно ли изменить String?", "Разбор ошибок");
        assertThat(second.title()).contains(prefix + "можно ли изменить StringBuilder?", "Разбор ошибок");
        assertThat(second.select(".resume-banner")).hasSize(1);
        for (var page : List.of(first, second)) {
            assertThat(page.title()).startsWith(page.selectFirst("h1").text());
            var group = page.selectFirst("[role=radiogroup]");
            assertThat(group.attr("aria-labelledby")).isNotBlank().isEqualTo(page.selectFirst("h1").id());
            assertThat(group.attr("aria-describedby")).isEqualTo("options-flow-hint");
            assertThat(group.select("input").eachAttr("aria-label"))
                    .containsExactly("Вариант 1: A. Да", "Вариант 2: B. Нет");
        }
    }

    private Document render(String question, boolean paused) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var request = new MockHttpServletRequest("GET", "/review");
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, new MockHttpServletResponse()));
        try (var beans = new StaticApplicationContext()) {
            var css = mock(CssBundleService.class);
            when(css.pathFor("focus")).thenReturn("/focus.css");
            beans.getBeanFactory().registerSingleton("cssBundle", css);
            beans.getBeanFactory().registerSingleton("jsPreload", mock(JsPreloadService.class));
            beans.getBeanFactory().registerSingleton("markdownRenderService", new MarkdownRenderService(new AppProperties()));
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            context.setVariable("reviewMode", true);
            context.setVariable("focusModeHintText", "Выбери один вариант.");
            if (paused) {
                context.setVariable("pausedInfo", new PausedSessionInfo(InterviewMode.MARATHON, null, 10, 2, Instant.EPOCH));
            }
            context.setVariable("current", Map.of("question", Map.of("questionText", question),
                    "options", List.of(Map.of("id", 1, "optionText", "A. Да"), Map.of("id", 2, "optionText", "B. Нет"))));
            return Jsoup.parse(engine.process("focus-training", Set.of("head", ".resume-banner",
                    "h1.focus-question", "#options-flow-hint", "#interview-options"), context));
        }
    }
}
