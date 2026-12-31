package com.cheatsheet.quiz.feature.interview.service.flow;

import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.PausedSessionInfo;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.persistence.PausedSessionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PauseServiceTest {

    private static final Instant NOW = Instant.parse("2026-07-15T10:15:30Z");

    @Mock
    private PausedSessionRepository repository;

    private PauseService service;

    @BeforeEach
    void setUp() {
        service = new PauseService(repository, Clock.fixed(NOW, ZoneOffset.UTC));
    }

    private InterviewSession sessionWithOneAnswered() {
        InterviewSession session = InterviewSession.builder()
                .mode(InterviewMode.EXAM)
                .questionIds(List.of(1L, 2L, 3L))
                .topic("java")
                .ordered(true)
                .build();
        session.registerAnswer(true, "java"); // index → 1, correct → 1
        return session;
    }

    @Test
    void pauseSerializesSessionAndSavesMetadata() {
        InterviewSession session = sessionWithOneAnswered();

        service.pause(session);

        ArgumentCaptor<byte[]> blobCaptor = ArgumentCaptor.forClass(byte[].class);
        verify(repository).save(blobCaptor.capture(), eq(InterviewMode.EXAM), eq("java"),
                eq(3), eq(1), eq(NOW));
        assertThat(blobCaptor.getValue()).isNotEmpty();
    }

    @Test
    void pauseIgnoresNullSession() {
        service.pause(null);
        verify(repository, never()).save(any(), any(), any(), anyInt(), anyInt(), any());
    }

    @Test
    void pauseIgnoresFinishedSession() {
        InterviewSession session = InterviewSession.builder()
                .mode(InterviewMode.EXAM)
                .questionIds(List.of(1L))
                .topic("java")
                .ordered(true)
                .build();
        session.registerAnswer(true, "java"); // index → 1 == size → finished

        service.pause(session);

        verify(repository, never()).save(any(), any(), any(), anyInt(), anyInt(), any());
    }

    @Test
    void resumeRestoresStateWithoutClearingANewerPause() {
        // Сериализуем реальную сессию через pause и перехватываем блоб.
        InterviewSession original = sessionWithOneAnswered();
        service.pause(original);
        ArgumentCaptor<byte[]> blobCaptor = ArgumentCaptor.forClass(byte[].class);
        verify(repository).save(blobCaptor.capture(), any(), any(), anyInt(), anyInt(), any());
        byte[] blob = blobCaptor.getValue();

        when(repository.takeBlob()).thenReturn(Optional.of(blob));

        Optional<InterviewSession> resumed = service.resume();

        assertThat(resumed).isPresent();
        InterviewSession session = resumed.get();
        assertThat(session.getMode()).isEqualTo(InterviewMode.EXAM);
        assertThat(session.getTopic()).isEqualTo("java");
        assertThat(session.getTotal()).isEqualTo(3);
        assertThat(session.getIndex()).isEqualTo(1);
        assertThat(session.getCorrect()).isEqualTo(1);
        assertThat(session.getAnswerHistory()).hasSize(1);
        verify(repository).takeBlob();
        verify(repository, never()).clear();
    }

    @Test
    void pauseAndResumePreservePresentedMcqBlock() {
        InterviewSession original = sessionWithOneAnswered();
        original.rememberMcqBlock(2L, 1);
        service.pause(original);
        ArgumentCaptor<byte[]> blob = ArgumentCaptor.forClass(byte[].class);
        verify(repository).save(blob.capture(), any(), any(), anyInt(), anyInt(), any());
        when(repository.takeBlob()).thenReturn(Optional.of(blob.getValue()));

        InterviewSession resumed = service.resume().orElseThrow();

        assertThat(resumed.currentMcqBlockIdx()).isEqualTo(1);
        resumed.registerUnknown(2L, "java");
        assertThat(resumed.currentMcqBlockIdx()).isNull();
        assertThat(resumed.mcqBlockIdxForQuestion(2L)).isEqualTo(1);
    }

    @Test
    void resumeAcceptsSessionSerializedBeforeMcqSelectionWasAdded() throws Exception {
        byte[] encoded;
        try (var input = getClass().getResourceAsStream("/legacy-interview-session.base64")) {
            encoded = input.readAllBytes();
        }
        when(repository.takeBlob()).thenReturn(Optional.of(
                java.util.Base64.getMimeDecoder().decode(encoded)));

        InterviewSession resumed = service.resume().orElseThrow();

        assertThat(resumed.currentQuestionId()).isEqualTo(2L);
        assertThat(resumed.getCorrect()).isEqualTo(1);
        assertThat(resumed.currentMcqBlockIdx()).isNull();
        assertThat(resumed.mistakeAnswers()).isEmpty();
        resumed.rememberMcqBlock(2L, 1);
        assertThat(resumed.currentMcqBlockIdx()).isEqualTo(1);
        recordUnknown(resumed, "После обновления");
        assertThat(resumed.mistakeAnswers()).containsOnlyKeys(0);
    }

    private void recordUnknown(InterviewSession session, String correct) {
        long id = session.currentQuestionId();
        var question = Question.builder().id(id).slug("demo").questionText("Вопрос").build();
        session.rememberShownOptions(question, List.of(new AnswerOption(1, id, correct, true, 0, "MARKDOWN", null)));
        session.registerUnknown(id, "java");
    }

    private InterviewSession roundTrip(InterviewSession original) {
        service.pause(original);
        var blob = ArgumentCaptor.forClass(byte[].class);
        verify(repository).save(blob.capture(), any(), any(), anyInt(), anyInt(), any());
        when(repository.takeBlob()).thenReturn(Optional.of(blob.getValue()));
        return service.resume().orElseThrow();
    }

    @Test
    void oversizedAnswerDropsOnlyTextsAndPreservesPositionsForLaterMistakes() {
        var session = sessionWithOneAnswered();
        recordUnknown(session, "X".repeat(1 << 20));
        var restored = roundTrip(session);
        assertThat(session.mistakeAnswers()).hasSize(1);
        assertThat(restored.mistakeAnswers()).isEmpty();
        assertThat(restored.getAnswerHistory()).isEqualTo(session.getAnswerHistory());
        assertThat(restored.currentQuestionId()).isEqualTo(3L);
        recordUnknown(restored, "Последний");
        assertThat(restored.mistakeAnswers()).containsExactlyEntriesOf(
                Map.of(1, new InterviewSession.MistakeAnswers(null, "Последний")));
    }

    @Test
    void referenceLimitDropsOnlyTexts() {
        var session = InterviewSession.builder().mode(InterviewMode.EXAM)
                .questionIds(Collections.nCopies(1801, 1L)).build();
        for (int i = 0; i < 1800; i++) recordUnknown(session, "A" + i);
        var restored = roundTrip(session);
        assertThat(restored.mistakeAnswers()).isEmpty();
        assertThat(restored.getUnknown()).isEqualTo(1800);
        assertThat(restored.answeredMcqBlocks()).hasSize(1800);
        assertThat(restored.getAnswerHistory()).isEqualTo(session.getAnswerHistory());
    }

    @Test
    void unreadableBaseSessionCannotOverwritePreviousPause() {
        var session = InterviewSession.builder().mode(InterviewMode.EXAM)
                .questionIds(List.of(1L)).topic("X".repeat(1 << 20)).build();
        assertThatThrownBy(() -> service.pause(session)).isInstanceOf(IllegalStateException.class);
        verify(repository, never()).save(any(), any(), any(), anyInt(), anyInt(), any());
    }

    @Test
    void resumeReturnsEmptyAndDoesNotClearWhenNoPause() {
        when(repository.takeBlob()).thenReturn(Optional.empty());

        assertThat(service.resume()).isEmpty();

        verify(repository, never()).clear();
    }

    @Test
    void resumeDiscardsCorruptBlob() {
        when(repository.takeBlob()).thenReturn(Optional.of(new byte[]{1, 2, 3, 4})); // не Java-объект

        assertThat(service.resume()).isEmpty();

        verify(repository).takeBlob();
        verify(repository, never()).clear();
    }

    @Test
    void resumeRejectsBlobWithClassOutsideSessionGraph() throws Exception {
        // CWE-502: валидный Java-сериализованный объект, но НЕ из графа InterviewSession
        // (HashMap не в allowlist). Фильтр обязан отклонить его, не инстанцируя.
        Map<String, String> notASession = new HashMap<>();
        notASession.put("gadget", "payload");
        byte[] hostileBlob = serializeRaw(notASession);
        when(repository.takeBlob()).thenReturn(Optional.of(hostileBlob));

        assertThat(service.resume()).isEmpty(); // класс отклонён → десериализация вернула null

        verify(repository).takeBlob();
        verify(repository, never()).clear();
    }

    private static byte[] serializeRaw(Object object) throws Exception {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(object);
            oos.flush();
            return bos.toByteArray();
        }
    }

    @Test
    void pausedInfoDelegatesToRepository() {
        PausedSessionInfo info = new PausedSessionInfo(InterviewMode.STUDY, "kafka", 20, 7, NOW);
        when(repository.findInfo()).thenReturn(Optional.of(info));

        assertThat(service.pausedInfo()).contains(info);
    }

    @Test
    void discardDelegatesToClear() {
        service.discard();
        verify(repository).clear();
    }
}
