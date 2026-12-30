package com.cheatsheet.quiz.feature.interview.dto.response.answer;

import java.util.List;

/** Самопроверка в разборе. Эталон открыт клиенту и не участвует в оценке попытки. */
public record TransferExercise(
        String title,
        String scenario,
        String change,
        String predictionQuestion,
        String unit,
        int expected,
        String mechanismQuestion,
        List<Choice> choices,
        String correctLetter,
        String explanation,
        String example
) {
    public record Choice(String letter, String text, String reason) {
    }
}
