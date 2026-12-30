package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.QuestionType;
import com.cheatsheet.quiz.domain.exception.QuestionNotFoundException;
import com.cheatsheet.quiz.feature.interview.service.progress.BookmarkService;
import com.cheatsheet.quiz.feature.interview.service.progress.FavoriteService;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FavoriteServiceTest {

    @Mock
    private QuestionRepository questionRepository;
    @Mock
    private BookmarkService bookmarkService;

    private FavoriteService service;

    @BeforeEach
    void setUp() {
        service = new FavoriteService(questionRepository, bookmarkService);
    }

    @Test
    void addsPersonalBookmarkEvenWhenTheAuthorMarkedTheQuestionImportant() {
        long questionId = 301L;
        Question question = question(questionId, true);
        when(bookmarkService.toggle(questionId)).thenReturn(true);
        when(questionRepository.findById(questionId)).thenReturn(Optional.of(question));

        FavoriteService.FavoriteResult result = service.toggleFavorite(questionId);

        assertThat(result.questionId()).isEqualTo(questionId);
        assertThat(result.favorite()).isTrue();
        verify(bookmarkService).toggle(questionId);
        verify(questionRepository).findById(questionId);
        verifyNoMoreInteractions(questionRepository);
    }

    @Test
    void removesPersonalBookmarkEvenIfTheAuthorDidNotFlagTheQuestion() {
        long questionId = 302L;
        Question question = question(questionId, false);
        when(questionRepository.findById(questionId)).thenReturn(Optional.of(question));

        FavoriteService.FavoriteResult result = service.toggleFavorite(questionId);

        assertThat(result.questionId()).isEqualTo(questionId);
        assertThat(result.favorite()).isFalse();
        verify(bookmarkService).toggle(questionId);
        verify(questionRepository).findById(questionId);
        verifyNoMoreInteractions(questionRepository);
    }

    @Test
    void toggleFavoriteThrowsWhenQuestionMissing() {
        when(questionRepository.findById(303L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.toggleFavorite(303L))
                .isInstanceOf(QuestionNotFoundException.class)
                .hasMessageContaining("id=303");
        verifyNoInteractions(bookmarkService);
    }

    private Question question(long id, boolean important) {
        return Question.builder()
                .id(id)
                .slug("topic.md#Q" + id)
                .sourceSlug("topic.md#Q" + id)
                .filePath("topic.md")
                .topic("topic")
                .questionText("Question " + id + "?")
                .answerMarkdown("Answer " + id)
                .important(important)
                .sourceHash("hash-" + id)
                .questionType(QuestionType.TEXT)
                .codeSnippet(null)
                .diagramMermaid(null)
                .takeaway(null)
                .build();
    }
}
