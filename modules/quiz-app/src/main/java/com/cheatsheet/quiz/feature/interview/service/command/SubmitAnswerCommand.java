package com.cheatsheet.quiz.feature.interview.service.command;

import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.AttemptOutcome;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.exception.OptionNotFoundException;
import com.cheatsheet.quiz.domain.exception.QuestionNotFoundException;
import com.cheatsheet.quiz.feature.interview.controller.InterviewSessionSupport.AnswerSubmission;
import com.cheatsheet.quiz.feature.interview.service.core.InterviewService;
import com.cheatsheet.quiz.feature.interview.service.review.AttemptRecorder;
import com.cheatsheet.quiz.feature.interview.service.review.RevisionMismatchException;
import com.cheatsheet.quiz.feature.learning.LearningShowRecorder;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Сохраняет ответ или пропуск вместе с обновлением расписания в одной транзакции.
 * Прогресс HTTP-сеанса меняется после её завершения.
 */
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SubmitAnswerCommand {

    InterviewService interviewService;
    AttemptRecorder attemptRecorder;
    LearningShowRecorder learningShows;
    Timer submitTimer;
    Counter duplicateClaimCounter;
    Counter revisionMismatchCounter;
    Counter submitSuccessCounter;
    Counter attemptJournalFailureCounter;

    public SubmitAnswerCommand(InterviewService interviewService,
                               AttemptRecorder attemptRecorder,
                               LearningShowRecorder learningShows,
                               MeterRegistry meterRegistry) {
        this.interviewService = interviewService;
        this.attemptRecorder = attemptRecorder;
        this.learningShows = learningShows;
        this.attemptJournalFailureCounter = Counter.builder("attempt.journal.write.failure")
                .description("Failed writes of unknown answers to the attempt journal")
                .register(meterRegistry);
        this.submitTimer = Timer.builder("attempt.submit.duration")
                .description("Wall time of atomic submit command (claim+SM-2+journal)")
                .register(meterRegistry);
        this.duplicateClaimCounter = Counter.builder("attempt.idempotency.claim.conflict")
                .description("Idempotency key already claimed (duplicate submit)")
                .register(meterRegistry);
        this.revisionMismatchCounter = Counter.builder("attempt.revision.mismatch")
                .description("Submit rejected due to questionRevisionId mismatch")
                .register(meterRegistry);
        this.submitSuccessCounter = Counter.builder("attempt.submit.success")
                .description("Successful atomic answer submits")
                .register(meterRegistry);
    }

    /**
     * @return результат SM-2, или {@code null} если ключ уже занят (replay без side effects)
     */
    @Transactional
    public AnswerResult executeOrNullIfDuplicate(
            AnswerSubmission submission,
            String sessionToken,
            Integer responseTimeMs
    ) {
        return submitTimer.record(() -> doExecute(submission, sessionToken, responseTimeMs));
    }

    /** Резерв ключа, изменение расписания и запись пропуска откатываются вместе. */
    @Transactional
    public Question submitUnknownOrNullIfDuplicate(long questionId, String sessionToken, String attemptKey,
                                                   Integer responseTimeMs) {
        if (!attemptRecorder.tryClaimIdempotencyKey(attemptKey)) {
            duplicateClaimCounter.increment();
            return null;
        }
        Question question = interviewService.submitUnknown(questionId);
        try {
            attemptRecorder.record(questionId, AttemptOutcome.UNKNOWN, 0, null, responseTimeMs, sessionToken, attemptKey);
        } catch (RuntimeException ex) {
            attemptJournalFailureCounter.increment();
            throw ex;
        }
        return question;
    }

    private AnswerResult doExecute(
            AnswerSubmission submission,
            String sessionToken,
            Integer responseTimeMs
    ) {
        if (!attemptRecorder.tryClaimIdempotencyKey(submission.clientAttemptId())) {
            duplicateClaimCounter.increment();
            return null;
        }
        try {
            attemptRecorder.requireValidRevision(submission.questionId(), submission.questionRevisionId());
        } catch (RevisionMismatchException ex) {
            revisionMismatchCounter.increment();
            throw ex;
        }

        AnswerResult result;
        try {
            result = interviewService.submitAnswer(
                    submission.questionId(), submission.optionId(), submission.confidence());
        } catch (QuestionNotFoundException | OptionNotFoundException missingContent) {
            // Импорт мог завершиться после проверки latest. Предлагаем обновить
            // страницу только при подтверждённой смене ревизии, сохраняя обычный 404.
            try {
                attemptRecorder.requireValidRevision(submission.questionId(), submission.questionRevisionId());
            } catch (RevisionMismatchException changedRevision) {
                revisionMismatchCounter.increment();
                throw new RevisionMismatchException("Question changed during answer submission", missingContent);
            }
            throw missingContent;
        }

        attemptRecorder.record(
                submission.questionId(),
                AttemptOutcome.ofCorrect(result.correctAnswer()),
                submission.confidence(),
                submission.optionId(),
                responseTimeMs,
                sessionToken,
                submission.clientAttemptId(),
                submission.openedContentBlockIds(),
                submission.questionRevisionId()
        );
        if (submission.presentationId() != null) {
            learningShows.recordChoice(submission.clientAttemptId(), result, submission.preAnswerConfidence());
        }
        submitSuccessCounter.increment();
        return result;
    }
}
