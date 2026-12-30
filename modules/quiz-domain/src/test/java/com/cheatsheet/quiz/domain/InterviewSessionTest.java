package com.cheatsheet.quiz.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
class InterviewSessionTest {

    @Test
    void newSessionStartsAtIndexZero() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L, 2L, 3L),
                "Java", false, false, false, Instant.now());

        assertThat(session.getIndex()).isZero();
        assertThat(session.getCorrect()).isZero();
        assertThat(session.getWrong()).isZero();
        assertThat(session.isFinished()).isFalse();
        assertThat(session.getTotal()).isEqualTo(3);
    }

    @Test
    void registerCorrectAnswerIncrementsCorrectAndIndex() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L, 2L),
                null, null, null, null, Instant.now());

        session.registerAnswer(true);

        assertThat(session.getCorrect()).isEqualTo(1);
        assertThat(session.getWrong()).isZero();
        assertThat(session.getIndex()).isEqualTo(1);
    }

    @Test
    void registerWrongAnswerIncrementsWrongAndIndex() {
        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L),
                null, null, null, null, Instant.now());

        session.registerAnswer(false);

        assertThat(session.getWrong()).isEqualTo(1);
        assertThat(session.getCorrect()).isZero();
        assertThat(session.getIndex()).isEqualTo(1);
    }

    @Test
    void presentationKeySurvivesReloadButChangesForAnotherPositionAndInterview() {
        var first = new InterviewSession(InterviewMode.EXAM, List.of(42L), "java", false, false, false, Instant.EPOCH);
        var second = new InterviewSession(InterviewMode.EXAM, List.of(42L), "java", false, false, false, Instant.EPOCH);
        first.markQuestionServed(100);
        String key = first.currentQuestionKey();
        first.markQuestionServed(200);
        assertThat(first.currentQuestionKey()).isEqualTo(key).isNotEqualTo(second.currentQuestionKey());
        assertThat(first.responseTimeMs(250)).isEqualTo(50);
        assertThat(first.responseTimeMs(270)).isEqualTo(70);

        first.registerUnknown(42L, "java");
        first.addPenaltyQuestions(List.of(42L));
        assertThat(first.currentQuestionKey()).isNotEqualTo(key);
        assertThat(first.responseTimeMs(280)).isNull();
        assertThat(first.awaitsRepeatedQuestion()).isTrue();
        first.markQuestionServed(300);
        assertThat(first.awaitsRepeatedQuestion()).isFalse();
    }

    @Test
    void registerUnknownIncrementsUnknownAndIndexButNotCorrectWrong() {
        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L),
                null, null, null, null, Instant.now());

        session.registerUnknown(1L, "java");

        assertThat(session.getUnknown()).isEqualTo(1);
        assertThat(session.getCorrect()).isZero();
        assertThat(session.getWrong()).isZero();
        assertThat(session.getIndex()).isEqualTo(1);
        // VIS-14: «не знаю» ПИШЕТ запись в историю с флагом unknown — иначе честный
        // отказ от угадывания невидим в разборе итогов, хотя входит в счётчики.
        assertThat(session.getAnswerHistory()).hasSize(1);
        assertThat(session.getAnswerHistory().get(0).unknown()).isTrue();
        assertThat(session.getAnswerHistory().get(0).correct()).isFalse();
        assertThat(session.getAnswerHistory().get(0).questionId()).isEqualTo(1L);
    }

    @Test
    void sessionFinishesWhenAllQuestionsAnswered() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L),
                null, null, null, null, Instant.now());

        assertThat(session.isFinished()).isFalse();
        session.registerAnswer(true);
        assertThat(session.isFinished()).isTrue();
    }

    @Test
    void currentQuestionIdReturnsNullWhenFinished() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(1L),
                null, null, null, null, Instant.now());

        assertThat(session.currentQuestionId()).isEqualTo(1L);
        session.registerAnswer(true);
        assertThat(session.currentQuestionId()).isNull();
    }

    @Test
    void addPenaltyQuestionsExtendsQuestionList() {
        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L, 2L),
                null, null, null, null, Instant.now());

        assertThat(session.getTotal()).isEqualTo(2);
        session.addPenaltyQuestions(List.of(3L, 4L));
        assertThat(session.getTotal()).isEqualTo(4);
    }

    @Test
    void addPenaltyQuestionsWithNullOrEmptyIsNoOp() {
        InterviewSession session = new InterviewSession(
                InterviewMode.EXAM, List.of(1L),
                null, null, null, null, Instant.now());

        session.addPenaltyQuestions(null);
        assertThat(session.getTotal()).isEqualTo(1);

        session.addPenaltyQuestions(List.of());
        assertThat(session.getTotal()).isEqualTo(1);
    }

    @Test
    void emptySessionIsImmediatelyFinished() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TRAINING, List.of(),
                null, null, null, null, Instant.now());

        assertThat(session.isFinished()).isTrue();
        assertThat(session.getTotal()).isZero();
    }

    @Test
    void takeResponseTimeMsReturnsElapsedAndClearsMark() {
        InterviewSession session = trainingSession();
        session.markQuestionServed(1_000_000L);

        assertThat(session.takeResponseTimeMs(1_004_200L)).isEqualTo(4200);
        // Метка потреблена — повторный вызов уже null.
        assertThat(session.takeResponseTimeMs(1_004_300L)).isNull();
    }

    @Test
    void takeResponseTimeMsReturnsNullWithoutMark() {
        assertThat(trainingSession().takeResponseTimeMs(1_000_000L)).isNull();
    }

    @Test
    void takeResponseTimeMsRejectsNegativeAndAbsurdIntervals() {
        InterviewSession negative = trainingSession();
        negative.markQuestionServed(2_000L);
        assertThat(negative.takeResponseTimeMs(1_000L)).isNull(); // часы уехали назад

        InterviewSession absurd = trainingSession();
        absurd.markQuestionServed(0L);
        // 31 минута > лимита 30 мин — вкладку забыли открытой.
        assertThat(absurd.takeResponseTimeMs(31L * 60L * 1000L)).isNull();
    }

    private static InterviewSession trainingSession() {
        return new InterviewSession(
                InterviewMode.TRAINING, List.of(1L, 2L),
                null, null, null, null, Instant.now());
    }

    @Test
    void recallModesInitializeFlashcardPhaseAndFlag() {
        InterviewSession typedRecall = new InterviewSession(
                InterviewMode.TYPED_RECALL, List.of(1L), null, null, null, null, Instant.now());
        InterviewSession interview = new InterviewSession(
                InterviewMode.INTERVIEW, List.of(1L), null, null, null, null, Instant.now());
        InterviewSession code = new InterviewSession(
                InterviewMode.CODE_CHALLENGE, List.of(1L), null, null, null, null, Instant.now());

        assertThat(typedRecall.getFlashcardPhase()).isEqualTo(FlashcardPhase.QUESTION);
        assertThat(interview.getFlashcardPhase()).isEqualTo(FlashcardPhase.QUESTION);
        assertThat(code.getFlashcardPhase()).isEqualTo(FlashcardPhase.QUESTION);
        assertThat(typedRecall.isFlashcardMode()).isTrue();
        assertThat(interview.isFlashcardMode()).isTrue();
        assertThat(code.isFlashcardMode()).isTrue();
    }

    @Test
    void resetFlashcardPhaseWorksForAllRecallModes() {
        InterviewSession session = new InterviewSession(
                InterviewMode.TYPED_RECALL, List.of(1L, 2L), null, null, null, null, Instant.now());
        session.revealFlashcard();
        assertThat(session.getFlashcardPhase()).isEqualTo(FlashcardPhase.REVEALED);
        session.registerAnswer(true, "java/collections-interview.md");
        session.resetFlashcardPhase();
        assertThat(session.getFlashcardPhase()).isEqualTo(FlashcardPhase.QUESTION);
        assertThat(session.getAnswerHistory())
                .as("самооценка режима припоминания обязана попасть в историю — иначе итог сессии пуст")
                .hasSize(1);
        assertThat(session.getCorrect()).isEqualTo(1);
    }
}
