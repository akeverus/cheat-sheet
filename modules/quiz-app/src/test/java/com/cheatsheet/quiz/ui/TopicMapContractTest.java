package com.cheatsheet.quiz.ui;

import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.TopicMap;
import com.cheatsheet.quiz.common.util.TopicDisplayNames;
import com.cheatsheet.quiz.common.util.TopicUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.context.support.StaticApplicationContext;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.expression.ThymeleafEvaluationContext;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Карта темы и вертикальная балансировка рабочей области.
 *
 * <h2>Найденный дефект, а не гипотеза</h2>
 * Замер нижней пустоты первого экрана вопроса (Chromium и WebKit, короткий вопрос без
 * кода): 68px (8%) на 1440×900, 150px (15%) на 1512×982, 434px (36%) на 1920×1200 и
 * 674px (47%) на 2560×1440. На больших экранах почти половина окна — фон под композицией.
 *
 * <h2>Отозванная гипотеза</h2>
 * Сначала предполагалось закрыть пустоту содержимым — картой темы. Карта сделана и
 * полезна сама по себе, но замер после неё дал ТЕ ЖЕ 674px и 434px: сетка из 27 клеток
 * занимает 18px высоты. «Материал закроет пустоту» — не подтвердилось; пустота
 * распределяется, а не заполняется.
 *
 * <h2>Что закреплено</h2>
 * <ol>
 *   <li>состояние клетки считается в домене, а не в шаблоне;</li>
 *   <li>цвет не единственный носитель: числа названы прозой, сетка скрыта от скринридера;</li>
 *   <li>балансировка включается по ВЫСОТЕ окна и не режет длинный вопрос.</li>
 * </ol>
 */
class TopicMapContractTest {

    private static final Pattern COMMENT = Pattern.compile("<!--.*?-->", Pattern.DOTALL);

    @ParameterizedTest
    @ValueSource(ints = {10, 120, 121})
    void totalsCoverTheEntireTopicEvenWithoutDescription(int total) {
        int shown = Math.min(120, total);
        var map = new TopicMap(Collections.nCopies(shown, TopicMap.QuestionProgress.LEARNED),
                shown, 0, 0, total - shown);
        var page = renderMap(map, "sm2");
        assertThat(page.select(".topic-brief").attr("data-map-metric")).isEqualTo("mastery");
        assertThat(page.select(".topic-brief").attr("data-map-topic")).isEqualTo("java/map & set");
        assertThat(page.select(".topic-brief-text")).isEmpty();
        assertThat(page.select(".topic-brief-summary-count").text()).isEqualTo(shown + " из " + total + " освоено");
        assertThat(page.select(".topic-map-cell--learned")).hasSize(shown);
        assertThat(page.select(".topic-map-limit").hasAttr("hidden")).isEqualTo(total <= 120);
        assertThat(page.select(".topic-map-limit").text()).contains("первые " + shown + " вопросов");
        assertThat(page.select(".topic-map-legend").text()).isEqualTo("Освоено " + shown
                + " В работе " + (total - shown) + " К повторению 0 Не начато 0 Всего " + total);
    }

    @Test
    void fsrsShowsCoverageAcrossAllQuestionsWithoutMastery() {
        var cells = new ArrayList<>(Collections.nCopies(120, TopicMap.QuestionProgress.FRESH));
        cells.set(0, TopicMap.QuestionProgress.IN_PROGRESS);
        cells.set(1, TopicMap.QuestionProgress.DUE);
        var page = renderMap(new TopicMap(cells, 0, 1, 118, 2), "fsrs");

        assertThat(page.select(".topic-brief").attr("data-map-metric")).isEqualTo("coverage");
        assertThat(page.select(".topic-brief-summary-count").text()).isEqualTo("Охват 3 из 121");
        assertThat(page.select(".topic-map-cell")).hasSize(120);
        assertThat(page.select(".topic-map-cell--learned, [data-map-count=learned]")).isEmpty();
        assertThat(page.select(".topic-map-limit").hasAttr("hidden")).isFalse();
        assertThat(page.select(".topic-map-legend").text())
                .isEqualTo("В работе 2 К повторению 1 Не начато 118 Всего 121");
    }

    private Document renderMap(TopicMap map, String algorithm) {
        var properties = new AppProperties();
        properties.getScheduling().setAlgorithm(algorithm);
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var context = new Context(Locale.forLanguageTag("ru"));
        context.setVariable("current", Map.of("question", Map.of("topic", "java/map & set")));
        context.setVariable("topicMap", map);
        try (var beans = new StaticApplicationContext()) {
            beans.getBeanFactory().registerSingleton("topicUtils", new TopicUtils(new TopicDisplayNames()));
            beans.getBeanFactory().registerSingleton("appProperties", properties);
            beans.refresh();
            context.setVariable(ThymeleafEvaluationContext.THYMELEAF_EVALUATION_CONTEXT_CONTEXT_VARIABLE_NAME,
                    new ThymeleafEvaluationContext(beans, null));
            return Jsoup.parse(engine.process("focus-training", Set.of("section.topic-brief"), context));
        }
    }

    private String read(String classpathLocation) throws IOException {
        return new String(new ClassPathResource(classpathLocation).getInputStream().readAllBytes(),
                StandardCharsets.UTF_8);
    }

    /** Счёт по состояниям — в домене: подсчёт в разметке не проверить тестом. */
    @Test
    void theMapCountsStatesItself() {
        TopicMap map = new TopicMap(List.of(
                TopicMap.QuestionProgress.LEARNED,
                TopicMap.QuestionProgress.LEARNED,
                TopicMap.QuestionProgress.DUE,
                TopicMap.QuestionProgress.IN_PROGRESS,
                TopicMap.QuestionProgress.FRESH,
                TopicMap.QuestionProgress.FRESH,
                TopicMap.QuestionProgress.FRESH));

        assertThat(map.total()).isEqualTo(7);
        assertThat(map.learned()).isEqualTo(2);
        assertThat(map.due()).isEqualTo(1);
        assertThat(map.inProgress()).isEqualTo(1);
        assertThat(map.fresh()).isEqualTo(3);
        assertThat(map.learned() + map.due() + map.inProgress() + map.fresh())
                .as("сумма состояний обязана сходиться с числом клеток — иначе подпись врёт")
                .isEqualTo(map.total());

        assertThat(TopicMap.EMPTY.total()).isZero();
        assertThat(new TopicMap(null).total()).as("карта без клеток — пустая, а не падение").isZero();
    }

    /**
     * Цвет не может быть единственным носителем смысла (WCAG 1.4.1). Сетка помечена
     * aria-hidden намеренно: сто одинаковых «элементов списка» не сообщают скринридеру
     * ничего, чего нет в подписи, — а подпись обязана называть все состояния числами.
     */
    @Test
    void colourIsNotTheOnlyCarrier() throws IOException {
        String markup = COMMENT.matcher(read("templates/focus-training.html")).replaceAll("\n");

        assertThat(markup).as("карта темы исчезла с экрана вопроса").contains("class=\"topic-map\"");
        assertThat(markup).as("сетка карты не скрыта от скринридера — он прочтёт десятки пустых пунктов")
                .contains("class=\"topic-map-grid\" aria-hidden=\"true\"");
        for (String word : List.of("Освоено", "В работе", "К повторению", "Не начато", "Всего")) {
            assertThat(markup).as("подпись карты не называет состояние «%s» словами", word)
                    .contains(word);
        }

        String css = read("static/css/pages-focus.css").replaceAll("(?s)/\\*.*?\\*/", "\n");
        assertThat(css).as("состояние «ждёт повторения» отличается от освоенного только цветом — "
                        + "нужна другая форма (контур вместо заливки)")
                .contains(".topic-map-cell--due");
        Matcher due = Pattern.compile("\\.topic-map-cell--due\\s*\\{([^}]*)}").matcher(css);
        assertThat(due.find()).isTrue();
        assertThat(due.group(1)).contains("inset");
    }

    /**
     * Балансировка включается по высоте окна и делает это через {@code margin-block: auto},
     * а не {@code justify-content: center}: центрирование через justify-content режет верх
     * композиции, когда контент перерастает контейнер (проверено на 1512×1000 — вопрос
     * выше окна, верх на месте, страница прокручивается).
     */
    @Test
    void theWorkAreaIsBalancedByViewportHeightWithoutClipping() throws IOException {
        String css = read("static/css/pages-focus.css").replaceAll("(?s)/\\*.*?\\*/", "\n");

        Matcher rule = Pattern.compile("@media \\(min-height: (\\d+)px\\)\\s*\\{(.*?)\\n\\}", Pattern.DOTALL)
                .matcher(css);
        boolean found = false;
        while (rule.find()) {
            if (rule.group(2).contains(".focus-page .ed-page")) {
                found = true;
                assertThat(Integer.parseInt(rule.group(1)))
                        .as("порог балансировки опустился туда, где делить нечего: на 1440×900 "
                                + "пустоты 68px")
                        .isGreaterThanOrEqualTo(1000);
                assertThat(rule.group(2))
                        .as("центрирование через justify-content режет верх длинного вопроса")
                        .contains("margin-block: auto")
                        .doesNotContain("justify-content: center");
            }
        }
        assertThat(found).as("правило вертикальной балансировки рабочей области исчезло").isTrue();
    }
}
