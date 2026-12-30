package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.domain.AnswerDisplayMode;
import com.cheatsheet.quiz.domain.AnswerResult;

import java.util.List;

public final class LearningCatalog {
    static final List<Skill> SKILLS = List.of(KafkaCases.skill());

    private LearningCatalog() {}

    public static Skill bySlug(String slug) {
        return SKILLS.stream().filter(skill -> skill.slug().equals(slug)).findFirst().orElse(null);
    }

    public static String practiceLink(AnswerResult result) {
        if (result.unknown() || result.answerDisplayMode() != AnswerDisplayMode.FULL
                || result.selected().mcqBlockIdx() != 0) {
            return null;
        }
        Skill skill = bySlug(result.question().slug());
        return skill == null ? null : "/learning/" + skill.id();
    }
}
