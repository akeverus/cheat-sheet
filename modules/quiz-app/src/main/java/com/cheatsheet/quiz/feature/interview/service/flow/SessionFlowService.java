package com.cheatsheet.quiz.feature.interview.service.flow;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.FlashcardGrade;
import com.cheatsheet.quiz.domain.FlashcardPhase;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.SessionSummary;
import com.cheatsheet.quiz.domain.StudyPhase;
import com.cheatsheet.quiz.feature.interview.service.core.TrainingSessionService;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import lombok.Builder;

import java.util.Map;
import java.util.Optional;

/**
 * Сервис управления сценариями жизненного цикла учебной сессии.
 *
 * <p>Инкапсулирует flow-логику, чтобы MVC-контроллер выполнял только транспортные задачи.</p>
 */
@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SessionFlowService {
    InterviewFacade facade;
    SessionSummaryService sessionSummaryService;
    AppProperties appProperties;
    TrainingSessionService trainingSessionService;

    /**
     * Вычисляет результат старта сессии.
     */
    public StartFlowResult startSession(InterviewMode selected, Integer requestedCount, InterviewFilter filter) {
        if (selected != null && selected.isUnlimited()) {
            return new StartFlowResult(true, null);
        }
        int total = resolveSessionTotal(selected, requestedCount);
        InterviewSession session = facade.startSession(selected, total, filter);
        log.info("session_started mode={} total={} topic={} group={}",
                selected, total, filter.topic(), filter.group());
        return new StartFlowResult(false, session);
    }

    public StartFlowResult startDueReview() {
        return new StartFlowResult(false, trainingSessionService.startDueReview());
    }

    /**
     * Переключает STUDY-сессию из LEARN в QUIZ.
     */
    public boolean applyStudyConfirm(InterviewSession interviewSession) {
        if (!canSwitchStudyToQuiz(interviewSession)) {
            return false;
        }
        interviewSession.switchToQuizPhase();
        return true;
    }

    /**
     * Раскрывает ответ в FLASHCARD-сессии.
     */
    public boolean applyFlashcardReveal(InterviewSession interviewSession, long questionId, String presentationId) {
        if (interviewSession == null) return false;
        synchronized (interviewSession) {
            if (!matchesFlashcard(interviewSession, questionId, presentationId, FlashcardPhase.QUESTION)) {
                return false;
            }
            interviewSession.revealFlashcard();
            return true;
        }
    }

    /** Продвигаем очередь только после первой успешной записи оценки этого показа. */
    public boolean applyFlashcardGrade(InterviewSession interviewSession, long questionId, String presentationId, int grade) {
        if (interviewSession == null) return false;
        // Два одновременно пришедших POST должны проверить фазу и изменить индекс атомарно.
        synchronized (interviewSession) {
            if (!matchesFlashcard(interviewSession, questionId, presentationId, FlashcardPhase.REVEALED)) {
                return false;
            }
            boolean correct = FlashcardGrade.isCorrect(grade);
            var question = facade.submitFlashcardGrade(questionId, correct, FlashcardGrade.toSm2Grade(grade), presentationId);
            if (question.isEmpty()) return false;
            interviewSession.registerAnswer(correct, question.get().topic());
            interviewSession.resetFlashcardPhase();
            return true;
        }
    }

    /**
     * Собирает summary для завершения сессии, если это применимо.
     */
    public Optional<SessionSummary> buildSummary(InterviewSession interviewSession,
                                                  Map<Integer, String> recallAnswers) {
        if (interviewSession == null || interviewSession.getMode() == InterviewMode.TRAINING) {
            return Optional.empty();
        }
        try {
            return Optional.of(sessionSummaryService.buildSummary(interviewSession, recallAnswers));
        } catch (Exception e) {
            log.warn("session_summary_build_failed mode={} message={}",
                    interviewSession.getMode(), e.getMessage());
            return Optional.empty();
        }
    }

    @Builder(toBuilder = true)
    public record StartFlowResult(boolean clearSession, InterviewSession interviewSession) {
    }

    private int resolveSessionTotal(InterviewMode selected, Integer requestedCount) {
        int defaultCount = selected == InterviewMode.EXAM
                ? appProperties.getInterview().getDefaultExamCount()
                : appProperties.getInterview().getDefaultMarathonCount();
        int requestedOrDefault = requestedCount != null ? requestedCount : defaultCount;
        return Math.min(Math.max(1, requestedOrDefault), appProperties.getInterview().getMaxSessionCount());
    }

    private boolean canSwitchStudyToQuiz(InterviewSession interviewSession) {
        return interviewSession != null
                && interviewSession.getMode() == InterviewMode.STUDY
                && interviewSession.getStudyPhase() == StudyPhase.LEARN;
    }

    private boolean matchesFlashcard(InterviewSession session, long questionId, String presentationId, FlashcardPhase phase) {
        return session.isFlashcardMode() && session.getFlashcardPhase() == phase
                && session.isCurrentPresentation(questionId, presentationId);
    }
}
