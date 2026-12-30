package com.cheatsheet.quiz.feature.learning;

import java.util.List;

/** Решение остаётся на сервере до первой отправки. */
public record Challenge(String title, String scenario, String change, String predictionQuestion, String unit,
                        Integer expected, String question, List<Choice> choices, String key, String explanation,
                        String example, String hint) {
    public record Choice(String letter, String text, String reason, String example, String application, String related) {}

    boolean matches(Integer prediction, String letter) {
        return key.equals(letter) && (expected == null || expected.equals(prediction));
    }
}
