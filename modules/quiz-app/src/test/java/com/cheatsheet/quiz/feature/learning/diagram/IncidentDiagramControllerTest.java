package com.cheatsheet.quiz.feature.learning.diagram;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.ui.ExtendedModelMap;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class IncidentDiagramControllerTest {
    private final IncidentDiagramController controller = new IncidentDiagramController();
    private final SpringTemplateEngine engine = new SpringTemplateEngine();

    @Test
    void retryRepeatsTheRequestButTheCarrierCanReuseTheLabel() {
        for (var changed : new boolean[]{false, true}) {
            var steps = IncidentDiagram.forIncident("kafka", changed).steps();
            assertThat(steps.get(2).states()).containsExactly("Позиция 80", "Сбой", "L1");
            assertThat(steps.get(4).states()).containsExactly("Позиция 80", "2 POST", changed ? "L1" : "L1 + L2");
            assertThat(steps.get(5).states()).containsExactly("Позиция 81", "2 POST", changed ? "L1" : "L1 + L2");
        }
    }

    @Test
    void aThirdConnectionIsReusedBeforeEitherOuterTransactionReleasesItsConnection() {
        var two = IncidentDiagram.forIncident("jdbc", false).steps();
        var three = IncidentDiagram.forIncident("jdbc", true).steps();
        assertThat(two.get(3).states()).containsExactly("Удерживают", "Занято 2/2", "Ждут 2");
        assertThat(two.get(4).states()).containsExactly("Удерживают", "Занято 2/2", "2 ошибки");
        assertThat(three.get(2).states()).containsExactly("Удерживают", "Занято 3/3", "Готов 1/2");
        assertThat(three.get(3).states()).containsExactly("Удерживают", "Занято 2/3", "Готовы 2/2");
    }

    @Test
    void laterReplayDoesNotChangeTheValueAlreadyRead() {
        for (var changed : new boolean[]{false, true}) {
            var steps = IncidentDiagram.forIncident("replication", changed).steps();
            assertThat(steps.get(1).states()).containsExactly("850", "900", "Нет ответа");
            var price = changed ? "850" : "900";
            assertThat(steps.get(3).states()).containsExactly("850", price, price);
            assertThat(steps.get(4).states()).containsExactly("850", "850", price);
        }
    }

    @ParameterizedTest
    @CsvSource({"kafka,6", "jdbc,6", "replication,5"})
    void linksPreserveTheOtherParameterAndTheTranscriptCoversEveryStep(String id, int total) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        engine.setTemplateResolver(resolver);
        var path = "/learning/diagrams/" + id;
        for (var changed : new boolean[]{false, true}) {
            for (int step = 1; step <= total; step++) {
                var page = render(id, step, changed);
                assertThat(page.select("#diagram-frame[tabindex=-1]")).hasSize(1);
                assertThat(page.select(".sequence-signal")).hasSize(step);
                assertThat(page.select(".is-now .sequence-signal")).hasSize(1);
                assertThat(page.select(".sequence-states dd")).hasSize(3);
                assertThat(page.select("details li")).hasSize(total);
                assertThat(page.select("details li[aria-current=step] p").text())
                        .isNotBlank().isEqualTo(page.select("figcaption").text());
                assertThat(page.select("a[rel=next]").attr("href"))
                        .isEqualTo(step == total ? "" : link(path, step + 1, changed));
                assertThat(page.select("a[rel=prev]").attr("href"))
                        .isEqualTo(step == 1 ? "" : link(path, step - 1, changed));
                assertThat(page.select(".sequence-reset").attr("href")).isEqualTo(path + "#diagram-frame");
                assertThat(page.select("a[aria-current=true]").attr("href")).isEqualTo(link(path, step, changed));
                assertThat(page.select("nav[aria-labelledby] a:not([aria-current])").attr("href"))
                        .isEqualTo(link(path, step, !changed));
            }
        }
    }

    @Test
    void unknownDiagramAndOutOfRangeStepsDoNotRenderOtherLearningContent() {
        assertThat(controller.show("sql", 1, false, new ExtendedModelMap())).isEqualTo("redirect:/learning/incidents");
        for (int step : new int[]{0, -1, 6, Integer.MAX_VALUE}) {
            assertThat(controller.show("replication", step, true, new ExtendedModelMap()))
                    .isEqualTo("redirect:/learning/diagrams/replication");
        }
    }

    private Document render(String id, int step, boolean changed) {
        var model = new ExtendedModelMap();
        var view = controller.show(id, step, changed, model);
        var request = new MockHttpServletRequest();
        var app = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(app.buildExchange(request, new MockHttpServletResponse()));
        context.setVariables(model);
        return Jsoup.parse(engine.process(view, Set.of("section"), context));
    }

    private String link(String path, int step, boolean changed) {
        return path + "?step=" + step + "&changed=" + changed + "#diagram-frame";
    }
}
