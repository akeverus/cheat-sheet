package com.cheatsheet.quiz.api.mapper.request;

import com.cheatsheet.quiz.api.dto.request.interview.SubmitAnswerRequest;
import com.cheatsheet.quiz.feature.interview.usecase.AnswerApiService;
import com.cheatsheet.quiz.feature.interview.usecase.NextQuestionApiService;
import com.cheatsheet.quiz.feature.interview.usecase.stats.StatsApiService;
import org.springframework.stereotype.Component;

/**
 * Mapper API request-параметров в command-объекты сервисного слоя.
 */
@Component
public class ApiRequestMapper {

    public AnswerApiService.AnswerCommand toAnswerCommand(SubmitAnswerRequest request) {
        return AnswerApiService.AnswerCommand.builder()
                .questionId(request.getQuestionId())
                .optionId(request.getOptionId())
                .topic(request.getTopic())
                .group(request.getGroup())
                .important(request.getImportant())
                .onlyWrong(request.getOnlyWrong())
                .shuffle(request.getShuffle())
                .ordered(request.getOrdered())
                .confidence(request.getConfidence())
                .preAnswerConfidence(request.getPreAnswerConfidence())
                .clientAttemptId(request.getClientAttemptId())
                .presentationId(request.getPresentationId())
                .openedContentBlockIds(request.getOpenedContentBlockIds())
                .responseTimeMs(request.getResponseTimeMs())
                .questionRevisionId(request.getQuestionRevisionId())
                .build();
    }

    public StatsApiService.StatsCommand toStatsCommand(
            String topic,
            String group,
            Boolean important,
            Boolean onlyWrong
    ) {
        return new StatsApiService.StatsCommand(topic, group, important, onlyWrong);
    }

    public NextQuestionApiService.NextQuestionCommand toNextQuestionCommand(
            String topic,
            String group,
            Boolean important,
            Boolean onlyWrong,
            Boolean shuffle,
            Boolean weakTopics,
            Boolean ordered,
            Long excludeQuestionId
    ) {
        return new NextQuestionApiService.NextQuestionCommand(
                topic,
                group,
                important,
                onlyWrong,
                shuffle,
                weakTopics,
                ordered,
                excludeQuestionId
        );
    }
}
