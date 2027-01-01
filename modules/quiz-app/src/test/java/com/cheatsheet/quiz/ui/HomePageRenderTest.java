package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.common.util.ModeUtils;
import com.cheatsheet.quiz.common.util.PluralUtils;
import com.cheatsheet.quiz.config.web.CssBundleService;
import com.cheatsheet.quiz.config.web.JsPreloadService;
import com.cheatsheet.quiz.config.web.LearningStepAdvice.Suggestion;
import com.cheatsheet.quiz.config.web.NavSections;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.SessionRecord;
import com.cheatsheet.quiz.feature.interview.dto.response.progress.StreakResponse;
import com.cheatsheet.quiz.feature.interview.service.page.HomePageService;
import com.cheatsheet.quiz.feature.interview.service.page.HomePageService.HomeAction;
import com.cheatsheet.quiz.feature.interview.service.page.HomePageService.HomeSession;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.StaticApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.web.servlet.resource.ResourceUrlProvider;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class HomePageRenderTest {

    @Test
    void offersModeShortcutsWithoutInventingHistory() {
        var start = new HomeAction(HomeAction.Type.START_BUILD, "Выбрать тему и режим", "/train", 0);
        var page = render(start, List.of(), new StreakResponse(0, 10, 0, false, 0, "0 дней"));

        assertThat(page.select("h1").eachText()).containsExactly("Начни тренировку");
        assertThat(page.expectFirst(".home-primary-link").attr("href")).isEqualTo("/train");
        assertThat(page.select(".home-mode").eachAttr("href"))
                .containsExactly("/train?mode=STUDY", "/train?mode=FLASHCARD", "/train?mode=INTERVIEW");
        assertThat(page.select(".home-recent-row")).isEmpty();
        assertThat(page.expectFirst(".home-diagnosis").attr("href")).isEqualTo("/learning/diagnosis");
        assertThat(page.expectFirst(".daily-link").attr("href")).isEqualTo("/learning/progress");
        assertThat(page.expectFirst(".daily-dial [stroke-dasharray]").attr("stroke-dasharray")).isEqualTo("0 10");
        assertThat(page.expectFirst("progress[aria-label]").attr("value")).isEqualTo("0");
    }

    @Test
    void keepsReviewSeparateFromResumeAndDistinguishesSelfAssessment() {
        var repeat = new HomeAction(HomeAction.Type.REVIEW_DUE, "Повторить", "/review/due", 3);
        var records = List.of(
                new SessionRecord(1, Instant.EPOCH, InterviewMode.EXAM, 10, 2, 1, 0, Duration.ofMinutes(3), 0),
                new SessionRecord(2, Instant.EPOCH, InterviewMode.FLASHCARD, 5, 1, 2, 1, Duration.ofMinutes(4), 0));
        var page = render(repeat, records, new StreakResponse(17, 10, 2, true, 10, "2 дня"));

        assertThat(page.expectFirst("form[method=post][action=/review/due] button").text()).isEqualTo("Повторить 3 вопроса");
        assertThat(page.select(".home-mode, .home-discard")).isEmpty();
        assertThat(page.select(".home-recent-row").eachText()).containsExactly(
                "Экзамен 2 из 3 верно 3:00", "Флешкарты 1 из 4 уверенно по самооценке 4:00");
        assertThat(page.expectFirst("progress").attr("value")).isEqualTo("10");
        assertThat(page.expectFirst(".daily-dial [stroke-dasharray]").attr("stroke-dasharray")).isEqualTo("10 10");
        assertThat(page.select(".home-diagnosis")).isEmpty();
        assertThat(page.expectFirst(".page-head-lead").text()).contains("17 ответов");
    }

    @Test
    void pausedSessionNeedsPostAndExplicitDiscardConfirmation() {
        var resume = new HomeAction(HomeAction.Type.RESUME_PAUSED, "Продолжить сессию", "/resume", 2,
                new HomeSession(InterviewMode.MARATHON, "SQL", 1, 3));
        var page = render(resume, List.of(), new StreakResponse(1, 10, 1, false, 1, "1 день"));

        assertThat(page.expectFirst(".home-session-context").text()).contains("Интенсив · SQL", "На паузе · отвечено 1 из 3");
        assertThat(page.select("form[method=post][action=/resume]")).hasSize(1);
        assertThat(page.select("form[method=post][action=/pause/discard] button[data-confirm]")).hasSize(1);
        assertThat(page.select(".home-mode")).isEmpty();
    }

    @Test
    void recommendationExplainsTheOnlyPrimaryActionAndKeepsTheBuilderAvailable() {
        var start = new HomeAction(HomeAction.Type.START_BUILD, "Выбрать тему и режим", "/train", 0);
        var step = new Suggestion("Kafka · Изменить условие", "В первом ответе была ошибка.", "/learning/kafka/B");
        var page = render(start, List.of(), new StreakResponse(0, 10, 0, false, 0, "0 дней"), step);

        assertThat(page.select("h1").eachText()).containsExactly(step.title());
        assertThat(page.select(".home-primary-label").eachText()).containsExactly(step.reason());
        assertThat(page.select(".home-primary .next-btn").eachAttr("href")).containsExactly(step.href());
        assertThat(page.select("details.home-alternatives:not([open]) a[href=/train]")).hasSize(1);
    }

    @Test
    void liveSessionTakesPriorityOverThePracticeSuggestion() {
        var live = new HomeAction(HomeAction.Type.CONTINUE_SESSION, "Продолжить сессию", "/practice", 2,
                new HomeSession(InterviewMode.MARATHON, "SQL", 1, 3));
        var step = new Suggestion("Kafka", "Разбери ошибку.", "/learning/kafka/B");
        var page = render(live, List.of(), new StreakResponse(1, 10, 1, false, 1, "1 день"), step);

        assertThat(page.select("h1").eachText()).containsExactly("Интенсив · SQL");
        assertThat(page.select(".home-primary .next-btn").eachAttr("href")).containsExactly("/practice");
        assertThat(page.select(".home-session-progress").text()).contains("1 из 3");
        assertThat(page.select("a[href=/learning/kafka/B], .home-discard")).isEmpty();
    }

    private Document render(HomeAction primary, List<SessionRecord> history, StreakResponse streak) {
        return render(primary, history, streak, null);
    }

    private Document render(HomeAction primary, List<SessionRecord> history, StreakResponse streak, Suggestion step) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var request = new MockHttpServletRequest("GET", "/");
        var web = JakartaServletWebApplication.buildApplication(request.getServletContext());
        var context = new WebContext(web.buildExchange(request, new MockHttpServletResponse()));
        context.setVariable("homePrimary", primary);
        context.setVariable("practiceStep", step);
        context.setVariable("recentSessions", history);
        context.setVariable("streak", streak);
        context.setVariable("streakLead", HomePageService.streakLead(streak));
        try (var beans = new StaticApplicationContext()) {
            var registry = beans.getBeanFactory();
            registry.registerSingleton("modeUtils", new ModeUtils());
            registry.registerSingleton("plural", new PluralUtils());
            registry.registerSingleton("cssBundle", new CssBundleService(new ResourceUrlProvider()));
            registry.registerSingleton("jsPreload", new JsPreloadService());
            registry.registerSingleton("nav", new NavSections());
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            return Jsoup.parse(engine.process("home", context));
        }
    }
}
