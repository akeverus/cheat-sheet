package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.persistence.LearningProgressRepository;
import com.cheatsheet.quiz.persistence.LearningProgressRepository.Topic;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LearningProgressService {
    private final LearningService learning;
    private final LearningProgressRepository repository;

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public LearningProgress report() {
        var paths = learning.paths();
        var topics = paths.stream().map(p -> new Topic(p.skill().id(), p.skill().version(),
                p.source().questionId(), p.source().revisionId())).toList();
        return LearningProgress.calculate(paths, repository.shows(topics));
    }
}
