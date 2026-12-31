package com.cheatsheet.quiz.feature.interview.usecase;

import com.cheatsheet.quiz.feature.learning.LearningCatalog;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.AnswerReply;
import com.cheatsheet.quiz.feature.interview.controller.InterviewSessionSupport;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.AnswerResponse;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.OptionExplanationDto;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.RelatedQuestionDto;
import com.cheatsheet.quiz.feature.interview.dto.response.answer.SessionInfoDto;
import com.cheatsheet.quiz.domain.RelatedQuestion;
import com.cheatsheet.quiz.domain.UserExperience;
import com.cheatsheet.quiz.feature.interview.service.copy.AnswerCopy;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.infrastructure.render.AnswerHtmlSplitter;
import jakarta.servlet.http.HttpSession;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import lombok.Builder;

import java.util.List;
import java.util.Optional;

/**
 * Use-case orchestration для API-ответа `/api/answer`.
 */
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AnswerApiService {
    InterviewSessionSupport sessionSupport;
    InterviewFacade facade;
    ExperienceService experienceService;

    public AnswerReply buildAnswerResponse(AnswerCommand command, HttpSession session) {
        InterviewSessionSupport.AnswerSubmission submission = toSubmission(command);
        InterviewSessionSupport.AnswerContext ctx = sessionSupport.processAnswer(submission, session);
        var active = ctx.interviewSession();
        if (active != null && active.getMode() == InterviewMode.EXAM) {
            return new AnswerReply.Receipt(ctx.result().selected().id(), active.isFinished());
        }
        List<OptionExplanationDto> optionExplanations = toOptionExplanations(ctx);
        List<RelatedQuestionDto> relatedQuestions = toRelatedQuestions(command.questionId(), ctx);
        SessionInfoDto sessionInfo = toSessionInfo(ctx);

        String answerHtml = facade.renderMarkdown(ctx.result().question().answerMarkdown());
        AnswerHtmlSplitter.Split split = AnswerHtmlSplitter.split(answerHtml);

        // XP уже начислен листенером ExperienceService на AnswerEvent во время
        // processAnswer; здесь считаем ту же величину чистой формулой для показа
        // «+N XP», а snapshot() даёт актуальные суммарные XP/уровень (без двойного
        // учёта). Следующий интервал повторения — из обновлённого ReviewState (UI-013).
        boolean correct = ctx.result().correctAnswer();
        long xpAwarded = experienceService.xpFor(correct, ctx.result().question().difficulty());
        UserExperience experience = experienceService.snapshot();

        String correctLetter = AnswerCopy.optionLetter(ctx.result(), ctx.result().correct().id());
        String selectedLetter = AnswerCopy.optionLetter(ctx.result(), ctx.result().selected().id());
        int intervalDays = ctx.result().updatedState().intervalDays();

        return new AnswerResponse(
                correct,
                ctx.result().correct().id(),
                ctx.result().selected().id(),
                // Готовые строки, а не сырьё для сборки на клиенте: вердикт и срок
                // повторения — это текст продукта, и у него один автор (AnswerCopy),
                // общий с no-JS-страницей.
                AnswerCopy.verdict(correct, selectedLetter, correctLetter),
                AnswerCopy.nextReview(intervalDays),
                answerHtml,
                split.leadHtml(),
                split.restHtml(),
                optionExplanations,
                ctx.result().answerDisplayMode().name(),
                ctx.result().updatedState().repetitions(),
                relatedQuestions,
                sessionInfo,
                ctx.result().updatedState().nextReviewAt(),
                intervalDays,
                xpAwarded,
                experience.xp(),
                experience.level(),
                LearningCatalog.practiceLink(ctx.result())
        );
    }

    public ResponseEntity<AnswerReply> toHttpResponse(AnswerCommand command, HttpSession session) {
        return ResponseEntity.ok(buildAnswerResponse(command, session));
    }

    private InterviewSessionSupport.AnswerSubmission toSubmission(AnswerCommand command) {
        return new InterviewSessionSupport.AnswerSubmission(
                command.questionId(),
                command.optionId(),
                command.topic(),
                command.group(),
                command.important(),
                command.onlyWrong(),
                command.shuffle(),
                command.ordered(),
                command.confidence(),
                command.preAnswerConfidence(),
                command.clientAttemptId(),
                command.presentationId(),
                command.openedContentBlockIds(),
                command.responseTimeMs(),
                command.questionRevisionId()
        );
    }

    private List<OptionExplanationDto> toOptionExplanations(InterviewSessionSupport.AnswerContext ctx) {
        return ctx.result().options().stream()
                .map(opt -> new OptionExplanationDto(
                        opt.id(),
                        facade.renderOptionExplanation(opt.explanation()),
                        opt.correct()))
                .toList();
    }

    private List<RelatedQuestionDto> toRelatedQuestions(long questionId, InterviewSessionSupport.AnswerContext ctx) {
        List<RelatedQuestion> related = facade.findRelated(questionId, ctx.result().question().topic());
        return related.stream()
                .map(rq -> new RelatedQuestionDto(rq.id(), rq.questionText(), rq.topic()))
                .toList();
    }

    private SessionInfoDto toSessionInfo(InterviewSessionSupport.AnswerContext ctx) {
        return Optional.ofNullable(ctx.interviewSession())
                .map(session -> new SessionInfoDto(
                        session.getIndex(),
                        session.getTotal(),
                        session.getCorrect(),
                        session.getWrong(),
                        session.isFinished()
                ))
                .orElse(null);
    }

    @Builder(toBuilder = true)
    public record AnswerCommand(
            long questionId,
            long optionId,
            String topic,
            String group,
            Boolean important,
            Boolean onlyWrong,
            Boolean shuffle,
            Boolean ordered,
            Integer confidence,
            Boolean preAnswerConfidence,
            String clientAttemptId,
            String presentationId,
            String openedContentBlockIds,
            Integer responseTimeMs,
            Long questionRevisionId
    ) {
    }
}
