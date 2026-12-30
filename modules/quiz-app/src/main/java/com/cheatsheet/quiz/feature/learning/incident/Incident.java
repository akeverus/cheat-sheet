package com.cheatsheet.quiz.feature.learning.incident;

import java.util.List;

public record Incident(String id, String topic, String title, String situation, List<Hypothesis> hypotheses,
                       List<Observation> observations, Question forecast, Question decision,
                       String conclusion, String limitation, Experiment experiment, String reference) {

    public record Hypothesis(String text, String finding) {}

    public record Observation(String title, String excerpt, String inference) {}

    public record Question(String facts, String prompt, List<Option> options) {}

    public record Option(String text, boolean correct, String reasoning) {}

    public record Experiment(String change, String original, String result, String takeaway) {}
}
