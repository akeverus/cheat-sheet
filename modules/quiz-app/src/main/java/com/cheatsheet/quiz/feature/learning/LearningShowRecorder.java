package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.domain.AnswerResult;
import com.cheatsheet.quiz.domain.InterviewQuestion;
import com.cheatsheet.quiz.persistence.LearningShowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;

@Service
@RequiredArgsConstructor
public class LearningShowRecorder {
    private final LearningShowRepository shows;
    private final Clock clock;

    public boolean recordShow(InterviewQuestion shown, Long revisionId, String attemptKey) {
        Skill skill = LearningCatalog.bySlug(shown.question().slug());
        if (skill == null || revisionId == null || shown.options().isEmpty()
                || shown.options().stream().anyMatch(option -> option.mcqBlockIdx() != 0)) {
            return false;
        }
        shows.recordShow(attemptKey, shown.question().id(), revisionId, skill.id(), skill.version(),
                clock.instant().getEpochSecond());
        return true;
    }

    public void recordChoice(String attemptKey, AnswerResult result, Boolean confidence) {
        if (result.unknown() || result.selected().mcqBlockIdx() != 0
                || LearningCatalog.bySlug(result.question().slug()) == null) {
            return;
        }
        shows.recordChoice(attemptKey, result.selected().id(), result.selected().displayOrder(), confidence);
    }
}
