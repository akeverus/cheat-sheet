package com.cheatsheet.quiz.feature.learning.incident;

import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import com.cheatsheet.quiz.config.web.CssBundleService;
import com.cheatsheet.quiz.config.web.JsPreloadService;
import com.cheatsheet.quiz.config.web.NavSections;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockServletContext;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.context.support.StaticWebApplicationContext;
import org.springframework.web.servlet.resource.ResourceUrlProvider;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class IncidentControllerTest {
    private static final String INDEX = "/learning/incidents";
    private final MockHttpSession session = new MockHttpSession();
    private final CurrentUserAccessor user = mock(CurrentUserAccessor.class);
    private final IncidentController controller = new IncidentController(user);
    private final StaticWebApplicationContext context = new StaticWebApplicationContext();
    private MockMvc mvc;

    @BeforeEach
    void setup() {
        when(user.ownershipKey()).thenReturn("first");
        context.setServletContext(new MockServletContext());
        context.getBeanFactory().registerSingleton("nav", new NavSections());
        context.getBeanFactory().registerSingleton("jsPreload", new JsPreloadService());
        context.getBeanFactory().registerSingleton("cssBundle", new CssBundleService(new ResourceUrlProvider()));
        context.refresh();
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var views = new ThymeleafViewResolver();
        views.setApplicationContext(context);
        views.setCharacterEncoding("UTF-8");
        views.setTemplateEngine(engine);
        mvc = MockMvcBuilders.standaloneSetup(controller).setViewResolvers(views::resolveViewName).build();
    }

    @AfterEach
    void close() {
        context.close();
    }

    @ParameterizedTest
    @ValueSource(strings = {"kafka", "jdbc", "replication"})
    void allStepsRenderOnServerAndKeepEachObservationSeparate(String id) throws Exception {
        var incident = IncidentCatalog.ALL.stream().filter(i -> id.equals(i.id())).findFirst().orElseThrow();
        var path = INDEX + "/" + id;
        assertThat(page(INDEX).select("main a[href=" + path + "]")).hasSize(1);
        var first = page(path);
        assertThat(first.select("main form[action=" + path + "]")).hasSize(1);
        assertThat(first.text()).doesNotContain(incident.conclusion(), incident.forecast().prompt());
        submit(path, first, "hypothesis", 1);
        var sources = page(path);
        assertThat(sources.select("main button[name=choice]")).hasSize(3);
        assertThat(sources.select("main pre")).isEmpty();
        submit(path, sources, "observe", 2);
        var forecast = page(path);
        assertThat(forecast.select("main pre").text()).contains(incident.observations().get(2).excerpt().strip());
        assertThat(forecast.select("main pre")).hasSize(1);
        assertThat(forecast.text()).doesNotContain(incident.decision().prompt(), incident.conclusion());
        submit(path, forecast, "observe", 0);
        var more = page(path);
        assertThat(more.select("main pre")).hasSize(2);
        assertThat(more.select("main button[name=choice]")).hasSize(1);
        submit(path, more, "forecast", 0);
        var decision = page(path);
        assertThat(decision.text()).contains(incident.decision().prompt()).doesNotContain(incident.conclusion());
        submit(path, decision, "decide", 1);
        var review = page(path);
        assertThat(review.text()).contains(incident.conclusion(), incident.limitation(),
                incident.hypotheses().get(1).finding(), incident.forecast().options().get(0).reasoning(),
                incident.decision().options().get(1).reasoning());
        assertThat(review.select("#experiment pre")).hasSize(1);
        submit(path, review, "change", null);
        var experiment = page(path);
        assertThat(experiment.select("#experiment pre")).hasSize(2);
        assertThat(experiment.text()).contains(incident.experiment().takeaway());
        submit(path, experiment, "change", null);
        var restored = page(path);
        assertThat(restored.select("#experiment pre")).hasSize(1);
        submit(path, restored, "restart", null);
        assertThat(page(path).text()).isEqualTo(first.text());
    }

    @Test
    void replayAndInvalidCommandsCannotReplaceProgressOrSkipTheObservation() throws Exception {
        String kafka = INDEX + "/kafka";
        String jdbc = INDEX + "/jdbc";
        var first = page(kafka);
        submit(kafka, first, "decide", 2);
        submit(kafka, first, "hypothesis", -1);
        submit(kafka, first, "hypothesis", 3);
        assertThat(token(page(kafka))).isEqualTo(token(first));
        submit(kafka, first, "hypothesis", 2);
        var second = page(kafka);
        assertThat(token(second)).isNotEqualTo(token(first));
        submit(kafka, first, "restart", null);
        submit(kafka, second, "forecast", 0);
        submit(kafka, second, "decide", 1);
        assertThat(token(page(kafka))).isEqualTo(token(second));
        var other = page(jdbc);
        submit(jdbc, second, "hypothesis", 2);
        assertThat(token(page(jdbc))).isEqualTo(token(other));
        submit(kafka, second, "observe", 0);
        var third = page(kafka);
        submit(kafka, second, "observe", 1);
        assertThat(token(page(kafka))).isEqualTo(token(third));
        mvc.perform(post(kafka).session(new MockHttpSession()).param("token", token(third))
                .param("action", "forecast").param("choice", "0")).andExpect(redirectedUrl(INDEX));
        mvc.perform(get(INDEX + "/unknown").session(session)).andExpect(redirectedUrl(INDEX));
    }

    @Test
    void anotherOwnerCannotInspectOrChangeTheSameSession() {
        var model = new ExtendedModelMap();
        controller.show("jdbc", session, model);
        var before = (Investigation) model.get("attempt");
        when(user.ownershipKey()).thenReturn("second");
        assertThatThrownBy(() -> controller.index(session, model)).isInstanceOf(AccessDeniedException.class);
        assertThatThrownBy(() -> controller.show("jdbc", session, model)).isInstanceOf(AccessDeniedException.class);
        assertThatThrownBy(() -> controller.act("jdbc", before.token(), "hypothesis", 0, session))
                .isInstanceOf(AccessDeniedException.class);
        when(user.ownershipKey()).thenReturn("first");
        controller.show("jdbc", session, model);
        assertThat(model.get("attempt")).isEqualTo(before);
    }

    private Document page(String path) throws Exception {
        var response = mvc.perform(get(path).session(session)).andExpect(status().isOk()).andReturn().getResponse();
        return Jsoup.parse(response.getContentAsString());
    }

    private void submit(String path, Document page, String action, Integer choice) throws Exception {
        var request = post(path).session(session).param("token", token(page)).param("action", action);
        if (choice != null) request.param("choice", choice.toString());
        mvc.perform(request).andExpect(status().is3xxRedirection());
    }

    private String token(Document page) {
        return page.select("main input[name=token]").val();
    }
}
