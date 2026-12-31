package com.cheatsheet.quiz.feature.interview.dto.response.answer;

/** Экзамен подтверждает запись, а ключи и разбор доступны только в итогах. */
public sealed interface AnswerReply permits AnswerResponse, AnswerReply.Receipt {
    record Receipt(long selectedOptionId, boolean finished) implements AnswerReply {}
}
