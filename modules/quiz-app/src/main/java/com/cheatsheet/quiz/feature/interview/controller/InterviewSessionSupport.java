package com.cheatsheet.quiz.feature.interview.controller;

import lombok.AccessLevel;
import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.Attempt;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.QuestionRevision;
import com.cheatsheet.quiz.domain.exception.OptionNotFoundException;
import com.cheatsheet.quiz.domain.exception.QuestionNotFoundException;
import com.cheatsheet.quiz.feature.interview.service.command.SubmitAnswerCommand;
import com.cheatsheet.quiz.feature.interview.service.core.InterviewService;
import com.cheatsheet.quiz.feature.interview.service.review.AttemptRecorder;
import com.cheatsheet.quiz.feature.interview.service.review.RevisionMismatchException;
import com.cheatsheet.quiz.common.util.FilterUtils;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import lombok.Builder;
import lombok.experimental.FieldDefaults;
import org.springframework.web.util.WebUtils;

import java.time.Clock;
import java.util.Objects;

/**
 * Общая логика работы с HTTP-сессией интервью, используемая обоими контроллерами
 * (API и MVC) для устранения дублирования.
 */
@Component
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class InterviewSessionSupport {
    InterviewService interviewService;
    HttpSessionStateService httpSessionStateService;
    AttemptRecorder attemptRecorder;
    SubmitAnswerCommand submitAnswerCommand;
    Clock clock;
    Counter duplicateSubmitCounter;

    public InterviewSessionSupport(InterviewService interviewService,
                                   HttpSessionStateService httpSessionStateService,
                                   AttemptRecorder attemptRecorder,
                                   SubmitAnswerCommand submitAnswerCommand,
                                   Clock clock,
                                   MeterRegistry meterRegistry) {
        this.interviewService = interviewService;
        this.httpSessionStateService = httpSessionStateService;
        this.attemptRecorder = attemptRecorder;
        this.submitAnswerCommand = submitAnswerCommand;
        this.clock = clock;
        this.duplicateSubmitCounter = Counter.builder("attempt.submit.duplicate")
                .description("Duplicate answer submits: failed idempotency claim or stale session question (OBS-002)")
                .register(meterRegistry);
    }

    public InterviewSession getSession(HttpSession session) {
        return httpSessionStateService.getInterviewSession(session);
    }

    public String recallAnswer(HttpSession session, InterviewSession interviewSession) {
        return httpSessionStateService.getRecallAnswer(session, interviewSession);
    }

    /**
     * Фиксирует момент показа текущего вопроса активной сессии (для измерения
     * времени ответа, Фаза 4). Вызывается при рендере страницы вопроса. Без
     * сессии (TRAINING/browse) — no-op: время ответа там не измеряется.
     *
     * @param session          HTTP-сессия
     * @param interviewSession активная сессия интервью (может быть {@code null})
     */
    public void markQuestionServed(HttpSession session, InterviewSession interviewSession) {
        if (interviewSession == null) {
            return;
        }
        synchronized (WebUtils.getSessionMutex(session)) {
            if (getSession(session) != interviewSession) {
                return;
            }
            interviewSession.markQuestionServed(clock.millis());
            httpSessionStateService.setInterviewSession(session, interviewSession);
        }
    }

    /**
     * Обрабатывает ответ пользователя: определяет фильтр из сессии или параметров,
     * отправляет ответ в сервис, обновляет сессию.
     */
    public AnswerContext processAnswer(AnswerSubmission submission, HttpSession session) {
        // Пауза и смена занятия используют тот же mutex от чтения до сохранения прогресса.
        synchronized (WebUtils.getSessionMutex(session)) {
            return submitAnswer(submission, session, getSession(session));
        }
    }

    private AnswerContext submitAnswer(AnswerSubmission submission, HttpSession session, InterviewSession interviewSession) {
        InterviewFilter filter = resolveFilter(
                interviewSession,
                submission.topic(),
                submission.group(),
                submission.important(),
                submission.onlyWrong(),
                submission.shuffle(),
                submission.ordered()
        );
        // Устаревший дубль сессии: только подтверждённый replay без claim/SM-2.
        if (isStaleDuplicate(interviewSession, submission)) {
            duplicateSubmitCounter.increment();
            AnswerResult replay = replayAnswer(submission, session.getId());
            return new AnswerContext(replay, filter, interviewSession);
        }
        Integer responseTimeMs = resolveResponseTimeMs(submission.responseTimeMs(), interviewSession);
        // P0: claim + revision + SM-2 + journal в одной TX (SubmitAnswerCommand).
        AnswerResult result = submitAnswerCommand.executeOrNullIfDuplicate(
                submission, session.getId(), responseTimeMs);
        if (result == null) {
            duplicateSubmitCounter.increment();
            AnswerResult replay = replayAnswer(submission, session.getId());
            return new AnswerContext(replay, filter, interviewSession);
        }
        applySessionProgress(interviewSession, result, session);
        return new AnswerContext(result, filter, interviewSession);
    }

    private AnswerResult replayAnswer(AnswerSubmission submission, String sessionToken) {
        Attempt attempt = attemptRecorder.findByClientAttemptId(submission.clientAttemptId())
                .orElseThrow(() -> new IllegalStateException("Recorded MCQ attempt is unavailable for replay"));
        // Ключ уникален в пределах владельца, но сам по себе не подтверждает
        // принадлежность HTTP-сессии и вопросу. Fallback на новый выбор создал бы
        // видимость сохранённого ответа при уже занятом ключе.
        if (sessionToken == null || !sessionToken.equals(attempt.sessionToken())
                || attempt.questionId() != submission.questionId()
                || attempt.selectedOptionId() == null
                || (attempt.outcome() != AttemptOutcome.CORRECT && attempt.outcome() != AttemptOutcome.WRONG)) {
            throw new IllegalStateException("Recorded MCQ attempt does not match the session, question or answer");
        }
        QuestionRevision revision = attemptRecorder.requireCurrentRevision(
                attempt.questionId(), attempt.questionRevisionId());
        AnswerResult replay;
        try {
            replay = interviewService.evaluateAnswer(attempt.questionId(), attempt.selectedOptionId());
        } catch (QuestionNotFoundException | OptionNotFoundException ex) {
            throw new RevisionMismatchException("Recorded MCQ content is no longer available for replay", ex);
        }
        // Исторического снимка вариантов нет: при новой версии или изменившемся
        // вердикте нельзя выдавать текущую оценку за сохранённую попытку.
        if (!Objects.equals(revision.checksum(), replay.question().sourceHash())
                || replay.correctAnswer() != (attempt.outcome() == AttemptOutcome.CORRECT)) {
            throw new RevisionMismatchException("Recorded MCQ content changed before replay");
        }
        return replay;
    }

    /**
     * Клиентский think-time (0…30 мин) или серверный fallback; иначе {@code null}.
     */
    private Integer resolveResponseTimeMs(Integer clientMs, InterviewSession interviewSession) {
        if (clientMs != null && clientMs >= 0 && clientMs <= 1_800_000) {
            return clientMs;
        }
        return interviewSession == null ? null : interviewSession.responseTimeMs(clock.millis());
    }

    /**
     * Устаревший дубль: у активной незавершённой сессии текущий вопрос уже не тот,
     * что пришёл в submission (сессия ушла вперёд) → повторная запись SM-2 и второй
     * index++ недопустимы. Сверяем именно с вопросом на текущем индексе
     * ({@link InterviewSession#currentQuestionId()}), а не «был ли когда-либо
     * отвечен» — иначе legit-повтор questionId в EXAM (penalty-requeue) заблокировался бы.
     */
    private boolean isStaleDuplicate(InterviewSession interviewSession, AnswerSubmission submission) {
        if (interviewSession == null || interviewSession.isFinished()) {
            return false;
        }
        Long current = interviewSession.currentQuestionId();
        return current != null && current != submission.questionId();
    }

    /**
     * Пропуск меняет прогресс только после записи попытки и обновления расписания.
     * При повторе уже принятого пропуска сохраняем текущую позицию занятия.
     *
     * @param questionId id пропускаемого вопроса
     * @param session HTTP-сессия
     * @return текущая {@link InterviewSession} (может быть {@code null} для TRAINING)
     */
    public InterviewSession processSkip(long questionId, HttpSession session) {
        synchronized (WebUtils.getSessionMutex(session)) {
            InterviewSession active = getSession(session);
            if (active == null || active.isFinished() || !Long.valueOf(questionId).equals(active.currentQuestionId())
                    || active.awaitsRepeatedQuestion()) {
                return active;
            }
            Question question = submitAnswerCommand.submitUnknownOrNullIfDuplicate(
                    questionId, session.getId(), "skip-" + active.currentQuestionKey(),
                    active.responseTimeMs(clock.millis()));
            if (question == null) {
                duplicateSubmitCounter.increment();
                return active;
            }
            active.registerUnknown(questionId, question.topic());
            if (active.getMode() == InterviewMode.EXAM) {
                interviewService.addExamPenaltyQuestions(active);
            }
            if (active.getMode() == InterviewMode.STUDY) {
                active.switchToLearnPhase();
            }
            httpSessionStateService.setInterviewSession(session, active);
            return active;
        }
    }

    /**
     * Фильтр активной сессии — для рендера разбора вне submit-пути (UX-15:
     * страница результата после «не знаю» строится теми же атрибутами модели,
     * что и после ответа, а фильтр там приходит из сессии).
     */
    public InterviewFilter sessionFilter(InterviewSession interviewSession) {
        return resolveFilter(interviewSession, null, null, null, null, null, null);
    }

    private InterviewFilter resolveFilter(
            InterviewSession interviewSession,
            String topic,
            String group,
            Boolean important,
            Boolean onlyWrong,
            Boolean shuffle,
            Boolean ordered
    ) {
        if (interviewSession != null) {
            return new InterviewFilter(
                    interviewSession.getTopic(),
                    interviewSession.getGroup(),
                    interviewSession.getImportantOnly(),
                    interviewSession.getOnlyWrong(),
                    interviewSession.getShuffle(),
                    interviewSession.getOrdered()
            );
        }
        return new InterviewFilter(
                FilterUtils.normalizeTopic(topic),
                FilterUtils.normalizeGroup(group),
                important,
                onlyWrong,
                shuffle,
                ordered
        );
    }

    private void applySessionProgress(InterviewSession interviewSession, AnswerResult result, HttpSession session) {
        if (interviewSession == null || interviewSession.isFinished()) {
            return;
        }
        interviewSession.registerMcqAnswer(result);
        if (interviewSession.getMode() == InterviewMode.EXAM && !result.correctAnswer()) {
            interviewService.addExamPenaltyQuestions(interviewSession);
        }
        if (interviewSession.getMode() == InterviewMode.STUDY) {
            interviewSession.switchToLearnPhase();
        }
        httpSessionStateService.setInterviewSession(session, interviewSession);
    }

    @Builder(toBuilder = true)
    public record AnswerContext(AnswerResult result, InterviewFilter filter, InterviewSession interviewSession) {
    }

    /**
     * Ответ пользователя вместе с контекстом выборки вопросов.
     *
     * <p>Собирается только билдером. Позиционные «обратно совместимые»
     * конструкторы убраны: внешних клиентов у внутреннего record нет, а
     * совместимость они обеспечивали лишь с собственными тестами — ценой
     * вызовов вида {@code (10L, 3L, null, null, null, null, null, null, 4, null)},
     * где перепутанный порядок восьми nullable-полей компилятор не поймает.</p>
     */
    @Builder(toBuilder = true)
    public record AnswerSubmission(
            long questionId,
            long optionId,
            String topic,
            String group,
            Boolean important,
            Boolean onlyWrong,
            Boolean shuffle,
            Boolean ordered,
            Integer confidence,
            String clientAttemptId,
            String openedContentBlockIds,
            Integer responseTimeMs,
            Long questionRevisionId
    ) {
    }
}
