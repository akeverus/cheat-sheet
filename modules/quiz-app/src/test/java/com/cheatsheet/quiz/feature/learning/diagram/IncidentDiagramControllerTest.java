package com.cheatsheet.quiz.feature.learning.diagram;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.BeforeEach;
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

    @BeforeEach
    void configureTemplates() {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        engine.setTemplateResolver(resolver);
    }

    @Test
    void deletingAnAbsentKeyDoesNotCancelAnOutstandingFill() {
        var regular = IncidentDiagram.forIncident("redis", false).steps();
        var delayed = IncidentDiagram.forIncident("redis", true).steps();
        assertThat(delayed.subList(0, 2)).isEqualTo(regular.subList(0, 2));
        assertThat(regular.get(2).states()).containsExactly("Копия 12", "12", "Лимит 16");
        assertThat(delayed.get(2).states()).containsExactly("Копия 12", "Нет ключа", "Лимит 16");
        assertThat(regular.get(4).states()).containsExactly("Ответ nil", "Нет ключа", "Лимит 16");
        assertThat(delayed.get(4).states()).containsExactly("Ответ 12", "12", "Лимит 16");
        var page = render("redis", 5, false);
        assertThat(page.select(".comparison-events strong").eachText())
                .containsExactly("12", "16", "12", "∅", "nil", "12", "16", "∅", "12", "12");
    }

    @Test
    void commitBetweenTwoSelectsDoesNotChangeTheFirstResult() {
        var readCommitted = IncidentDiagram.forIncident("transactions", false).steps();
        var repeatable = IncidentDiagram.forIncident("transactions", true).steps();
        assertThat(repeatable.subList(0, 4)).isEqualTo(readCommitted.subList(0, 4));
        assertThat(readCommitted.get(3).states()).containsExactly("Готово", "37", "42");
        assertThat(readCommitted.get(4).states()).containsExactly("Готово", "37", "42 → 37");
        assertThat(repeatable.get(4).states()).containsExactly("Готово", "37", "42 → 42");
        assertThat(render("transactions", 5, true).select(".comparison-events .differs").eachText())
                .containsExactly("37", "42");
    }

    @Test
    void theKafkaTracksDivergeOnRetryAndKeepThePositionAtFailure() {
        var crash = render("kafka", 3, false);
        assertThat(crash.select(".comparison-events strong").eachText())
                .containsExactly("80", "L1", "80", "80", "L1", "80");
        assertThat(crash.select(".comparison-events .differs")).isEmpty();
        var end = render("kafka", 6, true);
        assertThat(end.select(".comparison-events .differs").eachText()).containsExactly("L2", "L1");
        assertThat(end.select(".comparison-events li:last-child strong").eachText()).containsExactly("81", "81");
    }

    @Test
    void jdbcTracksClipEachIntervalAtTheSelectedInstant() {
        var at100 = render("jdbc", 3, true);
        assertThat(at100.select("[data-kind=sql]")).hasSize(1);
        assertThat(at100.select("[data-kind=wait]")).hasSize(3);
        assertThat(at100.select(".time-boundary")).isEmpty();
        var end = render("jdbc", 6, false);
        assertThat(end.select(".is-selected [data-kind=sql]")).isEmpty();
        assertThat(end.select("[data-kind=held]").eachAttr("width")).containsExactly("100.0%", "100.0%");
        var sql = end.select("[data-kind=sql]");
        assertThat(sql).hasSize(2);
        assertThat(sql.get(0).attr("width")).isEqualTo(sql.get(1).attr("x")).isEqualTo(sql.get(1).attr("width"));
        assertThat(end.select("[data-kind=limit]")).hasSize(2);
    }

    @Test
    void replicaTracksShowTheSameReadTimeAndPreserveBothResponses() {
        var at30 = render("replication", 3, false);
        assertThat(at30.select(".time-replay")).hasSize(1);
        assertThat(at30.select(".time-boundary")).isEmpty();
        var at50 = render("replication", 4, true);
        var at180 = render("replication", 5, true);
        assertThat(at180.select(".time-replay")).hasSize(2);
        assertThat(at180.select(".time-boundary").eachAttr("x1"))
                .hasSize(2).containsOnly(at50.select(".time-boundary").attr("x1"));
        assertThat(at180.select(".comparison-summary").eachText())
                .containsExactly("На R · 850 / Ответ в 50 мс · 900", "На R · 850 / Ответ в 50 мс · 850");
    }

    @ParameterizedTest
    @CsvSource({"kafka,6", "jdbc,6", "replication,5", "redis,5", "transactions,5"})
    void linksPreserveTheOtherParameterAndTheTranscriptCoversEveryStep(String id, int total) {
        var path = "/learning/diagrams/" + id;
        for (var changed : new boolean[]{false, true}) {
            for (int step = 1; step <= total; step++) {
                var page = render(id, step, changed);
                var parent = Set.of("redis", "transactions").contains(id) ? "/learning/" : "/learning/incidents/";
                assertThat(page.select(".diagram-return").attr("href")).isEqualTo(parent + id);
                assertThat(page.select(".comparison-run")).hasSize(2);
                assertThat(page.select(".comparison-run.is-selected a[aria-current=true]")).hasSize(1);
                assertThat(page.select(".comparison-run.is-selected a").text()).isEqualTo(page.select(".sequence-meta span").text());
                assertThat(page.select("#diagram-frame[tabindex=-1]")).hasSize(1);
                var events = page.select(".event-track a");
                assertThat(events).hasSize(total);
                assertThat(page.select(".event-track a[aria-current=step]").eachText())
                        .containsExactly(String.valueOf(step));
                for (int target = 1; target <= total; target++) {
                    var href = link(path, target, changed);
                    assertThat(events.get(target - 1).attr("href")).isEqualTo(href);
                    assertThat(page.select(".sequence-transcript li a").get(target - 1).attr("href")).isEqualTo(href);
                }
                assertThat(page.select(".sequence-signal")).hasSize(step);
                assertThat(page.select(".is-now .sequence-signal")).hasSize(1);
                assertThat(page.select(".sequence-states dd")).hasSize(3);
                assertThat(page.select("details li")).hasSize(total);
                assertThat(page.select("details li[aria-current=step] p").text())
                        .isNotBlank().isEqualTo(page.select("figcaption").text());
                assertThat(page.select("a[rel=next]").attr("href"))
                        .isEqualTo(step == total ? "" : link(path, step + 1, changed));
                assertThat(page.select(".sequence-continue a.btn").attr("href"))
                        .isEqualTo(step == total ? "" : link(path, step + 1, changed));
                assertThat(page.select("a[rel=prev]").attr("href"))
                        .isEqualTo(step == 1 ? "" : link(path, step - 1, changed));
                assertThat(page.select(".sequence-reset").attr("href")).isEqualTo(path + "#diagram-frame");
                assertThat(page.select("#selected-branch[aria-current=true]").attr("href"))
                        .isEqualTo(branchLink(path, step, changed));
                assertThat(page.select("nav[aria-labelledby] a:not([aria-current])").attr("href"))
                        .isEqualTo(branchLink(path, step, !changed));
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

    private String branchLink(String path, int step, boolean changed) {
        return path + "?step=" + step + "&changed=" + changed + "#selected-branch";
    }

    private String link(String path, int step, boolean changed) {
        return path + "?step=" + step + "&changed=" + changed + "#diagram-frame";
    }
}
