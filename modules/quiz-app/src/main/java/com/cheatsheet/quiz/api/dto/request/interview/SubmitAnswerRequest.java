package com.cheatsheet.quiz.api.dto.request.interview;

import com.cheatsheet.quiz.common.constants.QuizConstants;
import com.cheatsheet.quiz.common.constants.ValidationMessages;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * Параметры отправки ответа на вопрос.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Accessors(chain = true)
public class SubmitAnswerRequest {

    @Positive(message = ValidationMessages.QUESTION_ID_POSITIVE)
    private long questionId;

    @Positive(message = "optionId must be greater than 0")
    private long optionId;

    private String topic;
    private String group;
    private Boolean important;
    private Boolean onlyWrong;
    private Boolean shuffle;
    private Boolean ordered;

    @Min(0) @Max(5)
    private Integer confidence;

    /** Отметка до проверки ответа. Не задаёт оценку памяти для расписания повторений. */
    private Boolean preAnswerConfidence;

    /** Ключ старых клиентов, которые ещё не получают идентификатор показа. */
    @Size(max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH,
            message = ValidationMessages.CLIENT_ATTEMPT_ID_MAX)
    private String clientAttemptId;

    /** Общий идентификатор для ответа и пропуска с одного показа, включая соседние вкладки. */
    @Size(max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH)
    private String presentationId;

    /**
     * Comma-separated id блоков контента (код/схема/доп), которые пользователь
     * раскрывал перед ответом (телеметрия, хендофф-3). Может отсутствовать.
     */
    @Size(max = QuizConstants.OPENED_CONTENT_BLOCK_IDS_MAX_LENGTH,
            message = ValidationMessages.OPENED_CONTENT_BLOCK_IDS_MAX)
    private String openedContentBlockIds;

    /**
     * Клиентское think-time (мс) от показа вопроса до сабмита ({@code performance.now()}).
     * Сервер валидирует диапазон и при отсутствии падает на серверный замер.
     */
    @Min(0)
    @Max(QuizConstants.RESPONSE_TIME_MS_MAX)
    private Integer responseTimeMs;

    /**
     * Ревизия вопроса, которую видел пользователь. Если передана, должна быть
     * последней ревизией этого вопроса, иначе сервер возвращает 409.
     * При отсутствии сервер записывает latest для совместимости с клиентами без ревизии.
     */
    @Positive(message = ValidationMessages.QUESTION_REVISION_ID_POSITIVE)
    private Long questionRevisionId;
}
