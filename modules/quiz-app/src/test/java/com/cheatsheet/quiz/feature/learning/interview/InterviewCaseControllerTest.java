package com.cheatsheet.quiz.feature.learning.interview;

import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class InterviewCaseControllerTest {
    private static final String INDEX = "/learning/interview";
    private static final String KAFKA = INDEX + "/kafka";
    private final MockHttpSession session = new MockHttpSession();
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new InterviewCaseController(new CurrentUserAccessor())).build();
    private final SpringTemplateEngine engine = engine();

    @AfterEach
    void clearUser() {
        SecurityContextHolder.clearContext();
    }

    @ParameterizedTest
    @ValueSource(strings = {"kafka", "jdbc", "replication"})
    void oralInterviewRevealsOnePromptAtATimeAndKeepsAssessmentOnReload(String id) throws Exception {
        var url = INDEX + "/" + id;
        var scenario = InterviewCase.find(id);
        assertThat(page(INDEX).select("article a").eachAttr("href")).containsExactly(KAFKA, INDEX + "/jdbc", INDEX + "/replication");
        for (int step = 0; step < 3; step++) {
            var html = page(url);
            assertThat(html.text()).contains(scenario.prompts().get(step).question());
            for (var later : scenario.prompts().subList(step + 1, 3)) {
                assertThat(html.text()).doesNotContain(later.question());
            }
            assertThat(html.select(".case-track .reached")).hasSize(step + 1);
            assertThat(html.select("textarea")).hasSize(1);
            assertThat(html.select("input[name=covered]")).isEmpty();
            submit(url, token(html), "answer", "", "#interview-step");
        }

        var assessment = page(url);
        assertThat(assessment.select("input[name=covered]")).hasSize(3);
        assertThat(assessment.text()).doesNotContain("Пример рассуждения");
        mvc.perform(post(url).session(session).param("token", token(assessment)).param("action", "assess")
                        .param("covered", "0", "2"))
                .andExpect(redirectedUrl(url + "#interview-step"));
        var result = page(url);
        assertThat(result.text()).contains("Пример рассуждения", scenario.criteria().get(1).practice());
        for (var prompt : scenario.prompts()) {
            assertThat(result.text()).containsIgnoringWhitespaces(prompt.example());
        }
        assertThat(result.select("a.primary-btn").eachAttr("href")).containsExactly("/learning/incidents/" + id);
        assertThat(page(url).text()).isEqualTo(result.text());
        submit(url, token(assessment), "assess", "", "?stale");
        assertThat(page(url).text()).isEqualTo(result.text());
        submit(url, token(result), "restart", "", "#interview-step");
        assertThat(page(url).text()).contains("Твоё решение").doesNotContain("Пример рассуждения");
    }

    @Test
    void leavingForEvidenceKeepsLatestDraftOnSamePromptAndRejectsStaleOrInvalidActions() throws Exception {
        for (var prompt : InterviewCase.find("kafka").prompts()) {
            var before = page(KAFKA);
            var buttons = before.select("form:has(#interview-note) fieldset button[name=action]");
            assertThat(buttons.eachAttr("value")).containsExactly("save-incident", "save-diagram");
            assertThat(before.select("a[href^=/learning/incidents/], a[href^=/learning/diagrams/]")).isEmpty();
            submit(KAFKA, token(before), "save", "Черновик", "?saved#interview-step");
            var saved = page(KAFKA);
            assertThat(saved.select("a[href=#interview-note]")).hasSize(1);
            submit(KAFKA, token(saved), "save-diagram", "x".repeat(2001), "?invalid");
            submit(KAFKA, token(saved), "save-elsewhere", "Другая заметка", "?invalid");
            assertThat(page(KAFKA).select("textarea").val()).isEqualTo("Черновик");
            var current = saved;
            for (var button : buttons) {
                var action = button.val();
                var target = action.equals("save-incident") ? "incidents" : "diagrams";
                var note = prompt.question() + "\n" + button.text();
                var original = token(current);
                mvc.perform(post(KAFKA).session(session).param("token", original)
                                .param("action", action).param("note", note))
                        .andExpect(redirectedUrl("/learning/" + target + "/kafka"));
                submit(KAFKA, original, action, "Просроченная форма", "?stale");
                current = page(KAFKA);
                assertThat(current.select(".lesson-callout").text()).contains(prompt.question());
                assertThat(current.select("textarea").val()).isEqualTo(note);
            }
            submit(KAFKA, token(current), "answer", "", "#interview-step");
        }
        var assessment = page(KAFKA);
        assertThat(assessment.select("button[value^=save-]")).isEmpty();
        submit(KAFKA, token(assessment), "save-diagram", "", "?invalid");
    }

    @Test
    void draftIsEscapedAndLateSubmissionsCannotReplaceItOrSkipQuestions() throws Exception {
        var original = token(page(KAFKA));
        var note = "</textarea><script>test()</script>";
        submit(KAFKA, original, "save", note, "?saved#interview-step");
        submit(KAFKA, original, "answer", "late", "?stale");
        var saved = page(KAFKA);
        assertThat(saved.select("textarea").val()).isEqualTo(note);
        assertThat(saved.select("script")).isEmpty();
        submit(KAFKA, token(saved), "assess", "", "?invalid");
        submit(KAFKA, token(saved), "answer", "a".repeat(2001), "?invalid");
        submit(KAFKA, token(saved), "answer", note, "#interview-step");
        submit(KAFKA, token(saved), "answer", note, "?stale");
        var second = page(KAFKA);
        assertThat(second.text()).contains("Уточняющий вопрос", note);
        assertThat(second.select("script")).isEmpty();
        assertThat(page(INDEX + "/jdbc").text()).doesNotContain(note);
        submit(KAFKA, token(second), "restart", "", "#interview-step");
        assertThat(page(KAFKA).text()).doesNotContain(note);
    }

    @Test
    void switchingAccountsInTheSameSessionHidesNotesAndInvalidatesOldForms() throws Exception {
        login("a&b");
        submit(KAFKA, token(page(KAFKA)), "answer", "Личная заметка", "#interview-step");
        var firstToken = token(page(KAFKA));
        login("a_b");
        assertThat(page(INDEX).select("article a .practice-action").eachText()).containsExactly("Начать", "Начать", "Начать");
        submit(KAFKA, firstToken, "answer", "second", "?stale");
        var fresh = page(KAFKA);
        assertThat(fresh.text()).contains("Твоё решение").doesNotContain("Личная заметка");
        assertThat(token(fresh)).isNotEqualTo(firstToken);
        mvc.perform(get(INDEX + "/unknown").session(session)).andExpect(redirectedUrl(INDEX));
    }

    @Test
    void noCheckIsRequiredAndFullSelfAssessmentLeadsToSkillPractice() throws Exception {
        for (int i = 0; i < 3; i++) {
            submit(KAFKA, token(page(KAFKA)), "answer", "", "#interview-step");
        }
        var token = token(page(KAFKA));
        mvc.perform(post(KAFKA).session(session).param("token", token).param("action", "assess").param("covered", "4"))
                .andExpect(redirectedUrl(KAFKA + "?invalid"));
        submit(KAFKA, token, "assess", "", "#interview-step");
        assertThat(page(KAFKA).select("a.primary-btn").eachAttr("href")).containsExactly("/learning/diagrams/kafka");
        assertThat(InterviewCase.find("kafka").nextStep(Set.of(0, 1, 2)).url()).isEqualTo("/learning/kafka");
    }

    @Test
    void onlyTheRelevantNoticeIsVisible() throws Exception {
        var notices = "#interview-step [role=status], #interview-step [role=alert]";
        assertThat(page(KAFKA).select(notices)).isEmpty();
        assertThat(page(KAFKA + "?saved").select(notices).eachText()).singleElement().asString().contains("Черновик сохранён");
        assertThat(page(KAFKA + "?invalid").select(notices).eachText()).singleElement().asString().contains("Шаг не сохранён");
        assertThat(page(KAFKA + "?stale&saved").select(notices).eachText()).singleElement().asString().contains("Старая форма");
    }

    private static void login(String name) {
        SecurityContextHolder.getContext().setAuthentication(new TestingAuthenticationToken(name, "", "ROLE_USER"));
    }

    private static String token(Document page) {
        return page.select("input[name=token]").val();
    }

    private void submit(String url, String token, String action, String note, String suffix) throws Exception {
        mvc.perform(post(url).session(session).param("action", action).param("token", token).param("note", note))
                .andExpect(redirectedUrl(url + suffix));
    }

    private Document page(String url) throws Exception {
        var view = mvc.perform(get(url).session(session)).andExpect(status().isOk()).andReturn().getModelAndView();
        var request = new MockHttpServletRequest();
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, new MockHttpServletResponse()));
        context.setVariables(view.getModel());
        return Jsoup.parse(engine.process(view.getViewName(), Set.of("section"), context));
    }

    private static SpringTemplateEngine engine() {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        return engine;
    }
}
