package com.cheatsheet.quiz.feature.interview.dto.response.progress;

import com.cheatsheet.quiz.domain.TopicMap;

import java.util.List;

public record TopicMapResponse(List<TopicMap.QuestionProgress> cells, int total, int learned,
                               int due, int fresh, int inProgress, boolean truncated) {

    public static TopicMapResponse from(TopicMap map) {
        return new TopicMapResponse(map.cells(), map.total(), map.learned(), map.due(),
                map.fresh(), map.inProgress(), map.truncated());
    }
}
