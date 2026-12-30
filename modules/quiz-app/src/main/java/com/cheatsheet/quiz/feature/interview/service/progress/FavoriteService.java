package com.cheatsheet.quiz.feature.interview.service.progress;

import com.cheatsheet.quiz.domain.exception.QuestionNotFoundException;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Избранное пользователя хранится в его закладках. Метка ВАЖНО принадлежит автору вопроса.
 */
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class FavoriteService {
    QuestionRepository questionRepository;
    BookmarkService bookmarkService;

    /**
     * Переключает флаг избранного для вопроса в БД.
     *
     * @param questionId идентификатор вопроса
     * @return результат операции
     */
    @Transactional
    public FavoriteResult toggleFavorite(long questionId) {
        questionRepository.findById(questionId)
                .orElseThrow(() -> new QuestionNotFoundException("Вопрос не найден: id=" + questionId));
        return new FavoriteResult(questionId, bookmarkService.toggle(questionId));
    }

    /**
     * Результат переключения избранного.
     *
     * @param questionId идентификатор вопроса
     * @param favorite новое состояние «избранное»
     */
    @Builder(toBuilder = true)
    public record FavoriteResult(long questionId, boolean favorite) {
    }
}
