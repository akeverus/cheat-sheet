package com.cheatsheet.quiz.domain;

import java.util.Collections;
import java.util.List;

/** Счётчики охватывают всю тему. В сетке видны первые вопросы в порядке банка. */
public record TopicMap(List<QuestionProgress> cells, int learned, int due, int fresh, int inProgress) {

    /** Состояние одного вопроса на карте. */
    public enum QuestionProgress {
        /** Ни одной попытки. */
        FRESH,
        /** Есть попытки, срок повторения ещё не наступил. */
        IN_PROGRESS,
        /** Срок повторения наступил. */
        DUE,
        /** Достигнут порог SM-2, срок следующего повторения ещё не наступил. */
        LEARNED
    }

    /** Пустая карта: темы нет или в ней нет вопросов. */
    public static final TopicMap EMPTY = new TopicMap(List.of());

    public TopicMap {
        cells = cells == null ? List.of() : List.copyOf(cells);
    }

    /** Карта без ограничения числа клеток. */
    public TopicMap(List<QuestionProgress> cells) {
        this(cells, count(cells, QuestionProgress.LEARNED), count(cells, QuestionProgress.DUE),
                count(cells, QuestionProgress.FRESH), count(cells, QuestionProgress.IN_PROGRESS));
    }

    public int total() {
        return learned + due + fresh + inProgress;
    }

    public boolean truncated() {
        return cells.size() < total();
    }

    private static int count(List<QuestionProgress> cells, QuestionProgress state) {
        return cells == null ? 0 : Collections.frequency(cells, state);
    }
}
