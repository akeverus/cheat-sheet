package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.domain.LearningMetrics;
import com.cheatsheet.quiz.feature.interview.usecase.stats.LearningMetricsService.DelayedReviews;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.util.Locale;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class StatsLearningMetricsTest {

    @Test
    void threeImmediateSuccessesCoverOneQuestionAndDoNotMeasureDelayedAccuracy() {
        var metrics = LearningMetrics.EMPTY.toBuilder().cardsTotal(10).cardsSeen(1)
                .attemptsTotal(3).attemptsCorrect(3).overallAccuracy(100).firstAttemptAccuracy(100)
                .retention7d(100).retention30d(100).build();
        var page = render(metrics, new DelayedReviews(24, 0, 0, LearningMetrics.NO_DATA));
        assertThat(page.select(".metric-group-title").eachText()).containsExactly(
                "Охват вопросов", "Точность", "Первый ответ после паузы", "Точность повторных ответов");
        var groups = page.select(".metric-group");
        assertThat(groups.get(0).text()).contains("1 из 10", "Без попыток 9");
        assertThat(groups.get(1).text()).contains("100,0%");
        assertThat(groups.get(2).text()).contains("Ещё не проверено", "24 ч").doesNotContain("%");
        assertThat(groups.get(3).text()).contains("За 7 дней 100,0%", "За 30 дней 100,0%");
    }

    @Test
    void selfAssessmentAddsCoverageWithoutReportingAccuracy() {
        var metrics = LearningMetrics.EMPTY.toBuilder().cardsTotal(10).cardsSeen(1).attemptsTotal(1).build();
        var page = render(metrics, new DelayedReviews(24, 0, 0, LearningMetrics.NO_DATA));
        assertThat(page.text()).contains("Самооценки входят в охват и число попыток", "1 из 10",
                "Первая проверка Нет данных", "Все проверки Нет данных", "Всего попыток 1",
                "Самооценка начинает отсчёт паузы заново").doesNotContain("%");
    }

    @Test
    void wrongDelayedAnswerShowsZeroAndItsDenominatorEvenOutsideRecentWindows() {
        var metrics = LearningMetrics.EMPTY.toBuilder().cardsTotal(10).cardsSeen(1)
                .attemptsTotal(2).attemptsIncorrect(2).firstAttemptAccuracy(0).overallAccuracy(0).build();
        var page = render(metrics, new DelayedReviews(24, 1, 0, 0));
        var groups = page.select(".metric-group");
        assertThat(groups.get(2).text()).contains("0 из 1", "0,0%").doesNotContain("Ещё не проверено");
        assertThat(groups.get(3).text()).contains("Нет данных").doesNotContain("%");
    }

    private Document render(LearningMetrics metrics, DelayedReviews delayed) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var context = new Context(Locale.forLanguageTag("ru"));
        context.setVariable("metrics", metrics);
        context.setVariable("delayedReviews", delayed);
        return Jsoup.parse(engine.process("stats", Set.of("section.learning-metrics"), context));
    }
}
