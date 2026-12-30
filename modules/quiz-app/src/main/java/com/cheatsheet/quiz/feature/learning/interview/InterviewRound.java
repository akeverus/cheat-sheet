package com.cheatsheet.quiz.feature.learning.interview;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
public final class InterviewRound {
    static final int MAX_NOTE_LENGTH = 2000;
    private final String token = UUID.randomUUID().toString();
    private final List<String> notes;
    private final String draft;
    private final Set<Integer> covered;

    private InterviewRound(List<String> notes, String draft, Set<Integer> covered) {
        this.notes = List.copyOf(notes);
        this.draft = draft;
        this.covered = covered;
    }

    static InterviewRound start() {
        return new InterviewRound(List.of(), "", null);
    }

    public boolean finished() {
        return covered != null;
    }

    InterviewRound submit(InterviewCase scenario, String action, String note, Set<Integer> checks) {
        if ("restart".equals(action)) return start();
        if (finished()) return this;
        if (notes.size() == scenario.prompts().size()) {
            if (!"assess".equals(action) || checks.stream().anyMatch(i -> i == null || i < 0 || i >= scenario.criteria().size())) {
                return this;
            }
            return new InterviewRound(notes, "", Set.copyOf(checks));
        }
        if (note.length() > MAX_NOTE_LENGTH) return this;
        if ("save".equals(action)) return new InterviewRound(notes, note, null);
        if (!"answer".equals(action)) return this;

        var answers = new ArrayList<>(notes);
        answers.add(note.strip());
        return new InterviewRound(answers, "", null);
    }
}
