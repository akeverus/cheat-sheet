package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.Difficulty;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewStats;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.QuestionType;
import com.cheatsheet.quiz.domain.ReviewResult;
import com.cheatsheet.quiz.domain.ReviewState;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.page.AnswerPageService;
import com.cheatsheet.quiz.feature.interview.service.progress.BookmarkService;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.cheatsheet.quiz.persistence.ReviewStateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnswerPageServiceTest {

    @Mock
    InterviewFacade facade;
    @Mock
    QuestionRepository questionRepository;
    @Mock
    TopicCatalogService topicCatalogService;
    @Mock
    ReviewStateRepository reviewStateRepository;
    @Mock
    com.cheatsheet.quiz.feature.interview.usecase.stats.LearningMetricsService learningMetricsService;

    @Mock
    BookmarkService bookmarkService;

    AnswerPageService service;

    @BeforeEach
    void setUp() {
        // ExperienceService — настоящий, а не мок: xpFor чистая и не трогает поля,
        // поэтому тест проверяет реальную формулу, а не заглушку.
        service = new AnswerPageService(facade, questionRepository, topicCatalogService, reviewStateRepository,
                learningMetricsService, new ExperienceService(null, null, null, null), bookmarkService);
    }

    @Test
    void buildsAnswerStateWithTrainingModeWhenSessionMissing() {
        Question question = Question.builder()
                .id(1L)
                .slug("slug")
                .sourceSlug("source")
                .filePath("file")
                .topic("java")
                .questionText("q")
                .answerMarkdown("answer-md")
                .sourceHash("hash")
                .questionType(QuestionType.TEXT)
                // Пробельная диаграмма: страница должна счесть её отсутствующей.
                .diagramMermaid("   ")
                .difficulty(Difficulty.MEDIUM)
                .shortExplanation("short explanation long enough")
                .detailedExplanation("detailed explanation long enough for state building")
                .commonMistake("common mistake")
                .tags(List.of("java"))
                .build();
        AnswerOption option = new AnswerOption(10L, 1L, "opt", true, 0, "OPENAI", null);
        AnswerResult result = new AnswerResult(
                question, List.of(option), option, option, true,
                new ReviewState(1L, 0, 1, 2.5, 0L, ReviewResult.NEW, 0, 0),
                AnswerDisplayMode.FULL
        );
        InterviewFilter filter = new InterviewFilter("java", "backend", false, false, false, true);
        when(learningMetricsService.compute()).thenReturn(new com.cheatsheet.quiz.domain.LearningMetrics(
                10, 8, 2, 10, 7, 3, 70.0, 70.0, -1.0, -1.0, 5, 0, 2, 1200.0));
        when(questionRepository.findTopics()).thenReturn(List.of("java"));
        when(topicCatalogService.normalizeGroup("backend")).thenReturn("backend");
        when(topicCatalogService.filterAndSortTopics(List.of("java"), "backend", true)).thenReturn(List.of("java"));
        when(topicCatalogService.groupOptions(List.of("java"))).thenReturn(List.of());
        when(facade.renderMarkdown("answer-md")).thenReturn("<p>answer</p>");
        when(facade.findRelated(anyLong(), org.mockito.ArgumentMatchers.eq("java"))).thenReturn(List.of());

        when(bookmarkService.isBookmarked(1L)).thenReturn(true);
        AnswerPageService.AnswerPageState state = service.build(result, filter, null);

        assertThat(state.bookmarked()).isTrue();
        assertThat(state.mode()).isEqualTo(InterviewMode.TRAINING);
        assertThat(state.diagram()).isNull();
        assertThat(state.answerHtml()).isEqualTo("<p>answer</p>");
        assertThat(state.stats().total()).isEqualTo(10);
        // Верный ответ на MEDIUM: 10 × 1.5. Страница обязана показать ровно ту же
        // величину, что листенер начислил на AnswerEvent.
        assertThat(state.xpAwarded()).isEqualTo(15L);
    }
}
