package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.config.web.CssBundleService;
import com.cheatsheet.quiz.config.web.JsPreloadService;
import com.cheatsheet.quiz.config.web.NavSections;
import com.cheatsheet.quiz.persistence.LearningRepository;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.mock.web.MockServletContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.support.StaticWebApplicationContext;
import org.springframework.web.servlet.resource.ResourceUrlProvider;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class SkillComparisonControllerTest {
    private static final String CACHE = "/learning/cache/comparison";
    private final StaticWebApplicationContext context = new StaticWebApplicationContext();
    private final LearningRepository repository = mock(LearningRepository.class);
    private MockMvc mvc;

    @BeforeEach
    void setup() {
        var learning = new LearningService(repository, Clock.fixed(Instant.ofEpochSecond(100), ZoneOffset.UTC));
        when(repository.sources(anyCollection())).thenReturn(LearningCatalog.SKILLS.stream()
                .map(skill -> new Source(skill.slug(), 12, 34, false, 90L, 101L, false, null, 90L)).toList());
        when(repository.exercises()).thenReturn(LearningCatalog.SKILLS.stream()
                .map(skill -> new Exercise(skill.id(), skill.version(), 34, "B", 91, 92L, null, 100L,
                        null, "A", false, null)).toList());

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
        mvc = MockMvcBuilders.standaloneSetup(new LearningController(learning), new SkillComparisonController(learning))
                .setViewResolvers(views::resolveViewName).build();
    }

    @AfterEach
    void close() {
        context.close();
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "kafka | Позиция 63, две строки | Позиция 64, одна строка",
            "sql | Ни одной строки | Строку (7, NULL)",
            "jdbc | Ожидание завершится ошибкой до SQL | Ожидание завершится ошибкой до SQL",
            "transactions | 55 | 40",
            "replication | Витрина 80, реплика 95 | Витрина 80, реплика 95",
            "cache | Можно | Нельзя",
            "redis | 42 | Ключ отсутствует",
            "rabbitmq | Нет | Да",
            "observability | Измерение видно, трассы нет | Измерение видно, трасса открывается",
            "refactoring | Одна строка «старт» | Журнал пуст"
    })
    void twoIndependentPredictionsAfterFinishedBRevealOnlyTheComparison(String id, String first, String second)
            throws Exception {
        var url = "/learning/" + id + "/comparison";
        var comparison = SkillComparison.forSkill(id);
        var delayed = LearningCatalog.SKILLS.stream().filter(skill -> skill.id().equals(id))
                .findFirst().orElseThrow().delayed();
        var form = page(get(url).param("first", first).param("second", second));
        assertThat(form.select("main form[method=post]").attr("action")).isEqualTo(url);
        assertThat(form.select("main fieldset legend")).hasSize(2);
        for (var name : List.of("first", "second")) {
            assertThat(form.select("main input[required][type=radio][name=" + name + "]").eachAttr("value"))
                    .containsExactlyElementsOf(comparison.prompt().options());
        }
        assertThat(form.select("main input[checked]")).isEmpty();
        assertThat(form.html()).doesNotContain(comparison.rule(), comparison.first().reason(),
                comparison.second().reason(), delayed.title(), delayed.question());
        var version = form.select("main input[name=version]").val();
        var review = page(post(url).param("version", version).param("first", first).param("second", second));
        assertThat(review.select("main .lesson-success")).hasSize(2);
        assertThat(review.select("main .lesson-error")).isEmpty();
        assertThat(review.select("main").text()).contains(comparison.rule(), comparison.first().reason(),
                comparison.second().reason(), first.equals(second) ? "Итог в обоих случаях один" : "Итоги различаются");
        assertThat(review.html()).doesNotContain(delayed.title(), delayed.question());
        onlyReads(2);
    }

    @Test
    void missingSkippedOrOutdatedBLocksBothRoutesEvenWhenOtherSkillsAreComplete() throws Exception {
        var skipped = new Exercise("cache", 1, 34, "B", 91, null, 93L, null, null, null, null, null);
        var outdated = new Exercise("cache", 0, 34, "B", 91, null, null, 99L, null, "A", true, null);
        var other = new Exercise("sql", 1, 34, "B", 91, null, null, 99L, null, "A", true, null);
        for (var rows : List.of(List.of(other), List.of(other, skipped, outdated))) {
            when(repository.exercises()).thenReturn(rows);
            mvc.perform(get(CACHE)).andExpect(redirectedUrl("/learning"));
            mvc.perform(post(CACHE).param("version", "1").param("first", "Можно").param("second", "Нельзя"))
                    .andExpect(redirectedUrl("/learning"));
        }
        mvc.perform(get("/learning/unknown/comparison")).andExpect(redirectedUrl("/learning"));
        onlyReads(5);
    }

    @Test
    void staleMissingUnknownAndDuplicatePredictionsDoNotRevealAnyFeedback() throws Exception {
        var comparison = SkillComparison.forSkill("cache");
        for (var request : List.of(
                post(CACHE).param("version", "0").param("first", "Можно").param("second", "Нельзя"),
                post(CACHE).param("version", "1").param("first", "Можно"),
                post(CACHE).param("version", "1").param("first", "invalid").param("second", "Нельзя"),
                post(CACHE).param("version", "1").param("first", "Можно", "Нельзя").param("second", "Нельзя"))) {
            var page = page(request);
            assertThat(page.select("main form [role=alert]")).hasSize(1);
            assertThat(page.html()).doesNotContain(comparison.rule(), comparison.first().reason(),
                    comparison.second().reason());
        }
        onlyReads(4);
    }

    @Test
    void repeatedSubmissionShowsTheMismatchWithoutSavingOrCarryingItIntoTheNextView() throws Exception {
        for (int attempt = 0; attempt < 2; attempt++) {
            var review = page(post(CACHE).param("version", "1").param("first", "Можно").param("second", "Можно"));
            assertThat(review.select("main .lesson-success")).hasSize(1);
            assertThat(review.select("main .lesson-error").text()).contains("Прогноз не совпал", "Можно", "Нельзя", "12 000");
        }
        var fresh = page(get(CACHE));
        assertThat(fresh.select("main input[checked], main .lesson-error, main .lesson-success")).isEmpty();
        onlyReads(3);
    }

    private Document page(RequestBuilder request) throws Exception {
        return Jsoup.parse(mvc.perform(request).andExpect(status().isOk()).andReturn().getResponse().getContentAsString());
    }

    private void onlyReads(int count) {
        verify(repository, times(count)).sources(anyCollection());
        verify(repository, times(count)).exercises();
        verifyNoMoreInteractions(repository);
    }
}
