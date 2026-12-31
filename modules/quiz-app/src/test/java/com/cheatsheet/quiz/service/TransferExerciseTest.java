package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.TestQuestionBuilder;
import com.cheatsheet.quiz.feature.learning.LearningCatalog;
import com.cheatsheet.quiz.api.mapper.view.MvcModelAttributeMapper;
import com.cheatsheet.quiz.config.app.AppProperties;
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
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.page.AnswerPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.BookmarkService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.feature.interview.usecase.AnswerApiService;
import com.cheatsheet.quiz.feature.interview.usecase.stats.LearningMetricsService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;

import java.util.List;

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
            CACHE + ", cache",
            "monitoring/observability-interview.md#Q16, observability",
            "code-quality/refactoring-patterns-interview.md#Q8, refactoring"
    })
    void sameLinkForReplayedMistakeAndServerPageWithoutLeakingTheSolution(String slug, String id) {
        AnswerResult result = mistake(slug);
        AnswerResponse response = answerApi(result);
        assertThat(response.relatedQuestions()).isEmpty();
        assertThat(response.selectedOptionId()).isEqualTo(result.selected().id());
        assertThat(response.practiceLink()).isEqualTo("/learning/" + id);
        assertThat(answerModel(result).getAttribute("practiceLink")).isEqualTo(response.practiceLink());
        assertThat(new ObjectMapper().valueToTree(response).has("transferExercise")).isFalse();
        assertThat(answerModel(result.toBuilder().selected(null).build()).getAttribute("practiceLink")).isNull();
    }

    @Test
    void noFallbackToAdjacentQuestionOtherTopicDifferentBlockOrHiddenAnswer() {
        AnswerResult result = mistake(CACHE);
        assertThat(LearningCatalog.practiceLink(mistake("performance/caching-performance-interview.md#Q12"))).isNull();
        assertThat(LearningCatalog.practiceLink(mistake("ai-ml/ai-observability-interview.md#Q16"))).isNull();
        var otherSelection = result.selected().toBuilder().mcqBlockIdx(1).build();
        var otherCorrect = result.correct().toBuilder().mcqBlockIdx(1).build();
        assertThat(LearningCatalog.practiceLink(result.toBuilder().selected(otherSelection).build())).isNull();
        assertThat(LearningCatalog.practiceLink(result.toBuilder().correct(otherCorrect).build())).isNull();
        for (var mode : List.of(AnswerDisplayMode.SUMMARY, AnswerDisplayMode.MINIMAL)) {
            assertThat(LearningCatalog.practiceLink(result.toBuilder().answerDisplayMode(mode).build())).isNull();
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
        return (AnswerResponse) new AnswerApiService(support, facade, xp).buildAnswerResponse(command, session);
    }

    private ExtendedModelMap answerModel(AnswerResult result) {
        var topics = mock(TopicCatalogService.class);
        var metrics = mock(LearningMetricsService.class);
        when(metrics.compute()).thenReturn(LearningMetrics.EMPTY);
        var service = new AnswerPageService(facade, mock(QuestionRepository.class), topics,
                metrics, xp, mock(BookmarkService.class));
        var model = new ExtendedModelMap();
        new MvcModelAttributeMapper(new AppProperties(), null, topics)
                .applyAnswerPageState(model, service.build(result, filter, null));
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
