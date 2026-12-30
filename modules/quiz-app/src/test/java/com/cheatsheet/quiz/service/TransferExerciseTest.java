package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.TestQuestionBuilder;
import com.cheatsheet.quiz.api.mapper.view.MvcModelAttributeMapper;
import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.LearningMetrics;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.domain.UserExperience;
import com.cheatsheet.quiz.feature.interview.controller.InterviewSessionSupport;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.AnswerResponse;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.TransferExercise;
import com.cheatsheet.quiz.feature.interview.service.copy.TransferExercises;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.page.AnswerPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.BookmarkService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.feature.interview.usecase.AnswerApiService;
import com.cheatsheet.quiz.feature.interview.usecase.stats.LearningMetricsService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.cheatsheet.quiz.persistence.ReviewStateRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TransferExerciseTest {
    private static final String CACHE = "performance/caching-performance-interview.md#Q11";
    private final InterviewFilter filter = new InterviewFilter("другая тема", "backend", false, false, false, true);
    private final InterviewFacade facade = mock(InterviewFacade.class);
    private final ExperienceService xp = mock(ExperienceService.class);

    @ParameterizedTest
    @CsvSource({
            CACHE + ", 60000, B, deadline_ms",
            "monitoring/observability-interview.md#Q16, 1235, D, trace_id",
            "code-quality/refactoring-patterns-interview.md#Q8, 120, C, plan.charge(this)"
    })
    void sameExerciseForReplayedMistakeAndServerPage(String slug, int expected, String letter, String example) {
        AnswerResult result = mistake(slug);
        AnswerResponse response = answerApi(result);
        TransferExercise task = response.transferExercise();
        assertThat(response.relatedQuestions()).isEmpty();
        assertThat(response.selectedOptionId()).isEqualTo(result.selected().id());
        assertThat(task.expected()).isEqualTo(expected);
        assertThat(task.correctLetter()).isEqualTo(letter);
        assertThat(task.choices()).extracting(TransferExercise.Choice::letter).containsExactly("A", "B", "C", "D");
        assertThat(answerModel(result).getAttribute("transferExercise")).isEqualTo(task);

        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        var engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        var context = new Context();
        context.setVariable("task", task);
        var html = Jsoup.parse(engine.process("fragments/transfer-exercise", Set.of("exercise"), context));
        assertThat(html.select("form, script")).isEmpty();
        assertThat(html.select("details[open]")).isEmpty();
        assertThat(html.select("details > details > details pre").text()).contains(example);
        assertThat(html.select("details > details > details").text()).contains(expected + " " + task.unit(),
                "Правильный ответ " + letter, task.explanation());
        for (var choice : task.choices()) {
            assertThat(html.text()).contains(choice.text(), choice.reason());
        }

        AnswerResult correct = result.toBuilder().selected(result.correct()).correctAnswer(true).build();
        assertThat(new ObjectMapper().valueToTree(answerApi(correct)).has("transferExercise")).isFalse();
        assertThat(answerModel(correct).getAttribute("transferExercise")).isNull();
        AnswerResult unknown = result.toBuilder().selected(null).build();
        assertThat(answerModel(unknown).getAttribute("transferExercise")).isNull();
    }

    @Test
    void noFallbackToAdjacentQuestionOtherTopicDifferentBlockOrHiddenAnswer() {
        AnswerResult result = mistake(CACHE);
        assertThat(TransferExercises.forMistake(mistake("performance/caching-performance-interview.md#Q12"))).isNull();
        assertThat(TransferExercises.forMistake(mistake("ai-ml/ai-observability-interview.md#Q16"))).isNull();
        var otherSelection = result.selected().toBuilder().mcqBlockIdx(1).build();
        var otherCorrect = result.correct().toBuilder().mcqBlockIdx(1).build();
        assertThat(TransferExercises.forMistake(result.toBuilder().selected(otherSelection).build())).isNull();
        assertThat(TransferExercises.forMistake(result.toBuilder().correct(otherCorrect).build())).isNull();
        for (var mode : List.of(AnswerDisplayMode.SUMMARY, AnswerDisplayMode.MINIMAL)) {
            assertThat(TransferExercises.forMistake(result.toBuilder().answerDisplayMode(mode).build())).isNull();
        }
    }

    private AnswerResponse answerApi(AnswerResult result) {
        var session = new MockHttpSession();
        var support = mock(InterviewSessionSupport.class);
        when(support.processAnswer(any(), eq(session)))
                .thenReturn(new InterviewSessionSupport.AnswerContext(result, filter, null));
        when(xp.snapshot()).thenReturn(UserExperience.EMPTY);
        // При повторе запроса последний выбор может не совпасть с уже сохранённым.
        var command = AnswerApiService.AnswerCommand.builder()
                .questionId(result.question().id()).optionId(result.correct().id()).topic(filter.topic()).build();
        return new AnswerApiService(support, facade, xp).buildAnswerResponse(command, session);
    }

    private ExtendedModelMap answerModel(AnswerResult result) {
        var topics = mock(TopicCatalogService.class);
        var metrics = mock(LearningMetricsService.class);
        when(metrics.compute()).thenReturn(LearningMetrics.EMPTY);
        var service = new AnswerPageService(facade, mock(QuestionRepository.class), topics,
                mock(ReviewStateRepository.class), metrics, xp, mock(BookmarkService.class));
        var model = new ExtendedModelMap();
        new MvcModelAttributeMapper(null, null, topics).applyAnswerPageState(model, service.build(result, filter, null));
        return model;
    }

    private AnswerResult mistake(String slug) {
        var question = TestQuestionBuilder.aQuestion().withSlug(slug).build();
        var wrong = new AnswerOption(10L, 1L, "A", false, 0, "MCQ", null);
        var correct = new AnswerOption(11L, 1L, "B", true, 1, "MCQ", null);
        return new AnswerResult(question, List.of(wrong, correct), wrong, correct, false,
                new ReviewState(1L, 0, 1, 2.5, 0L, ReviewResult.WRONG, 0, 1), AnswerDisplayMode.FULL);
    }
}
