package com.cheatsheet.quiz.feature.interview.controller;

import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.SessionSummary;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;
import java.util.UUID;

/**
 * Адаптер доступа к HTTP-session атрибутам MVC-интерфейса.
 *
 * <p>Централизует ключи и операции с состоянием UI-сессии,
 * чтобы контроллеры и сервисы не дублировали строковые ключи.</p>
 *
 * <p>In {@code app.security.mode=multi}, session payloads are tagged with
 * {@link CurrentUserAccessor#ownershipKey()}; cross-principal access is denied.</p>
 */
@Component
@RequiredArgsConstructor
public class HttpSessionStateService {

    private static final String INTERVIEW_SESSION_KEY = "interviewSession";
    private static final String LAST_SESSION_SUMMARY_KEY = "lastSessionSummary";
    private static final String OWNERSHIP_KEY = "sessionOwnershipKey";
    private static final String RECALL_ANSWER_KEY = "recallAnswer";
    // До 1 МиБ UTF-16 на занятие. Последний ответ целиком помещается даже при максимуме формы.
    private static final int MAX_RECALL_CHARS = 512 * 1024;
    private static final String FREE_PRESENTATION = "freePresentation";
    private static final String SUMMARY_RETRY_ID = "summaryRetryId";
    private static final String PRESENTATION_REQUIRED = "presentationRequired";

    private final CurrentUserAccessor currentUserAccessor;
    private final AppProperties appProperties;

    /**
     * Читает активную interview-сессию без ownership-check (reaper / sessionDestroyed).
     */
    public InterviewSession peekInterviewSession(HttpSession session) {
        Object value = session.getAttribute(INTERVIEW_SESSION_KEY);
        return value instanceof InterviewSession interviewSession ? interviewSession : null;
    }

    /**
     * Ownership tag stored on the HTTP session, or {@code null} if unset.
     */
    public String peekOwnershipKey(HttpSession session) {
        Object stored = session.getAttribute(OWNERSHIP_KEY);
        return stored == null ? null : String.valueOf(stored);
    }

    /**
     * Читает активную interview-сессию из HttpSession.
     */
    public InterviewSession getInterviewSession(HttpSession session) {
        assertOwnership(session);
        Object value = session.getAttribute(INTERVIEW_SESSION_KEY);
        return value instanceof InterviewSession interviewSession ? interviewSession : null;
    }

    /**
     * Записывает активную interview-сессию в HttpSession.
     */
    public void setInterviewSession(HttpSession session, InterviewSession interviewSession) {
        session.removeAttribute(FREE_PRESENTATION);
        session.setAttribute(OWNERSHIP_KEY, currentUserAccessor.ownershipKey());
        session.setAttribute(INTERVIEW_SESSION_KEY, interviewSession);
    }

    /** После выдачи новой формы отсутствие её ключа не должно открывать старый путь записи. */
    boolean requiresPresentation(HttpSession session) {
        return Boolean.TRUE.equals(session.getAttribute(PRESENTATION_REQUIRED));
    }

    String presentationId(HttpSession session, InterviewSession active, long questionId, Long revisionId) {
        assertOwnership(session);
        session.setAttribute(PRESENTATION_REQUIRED, true);
        if (active != null) return active.currentQuestionKey();
        if (session.getAttribute(FREE_PRESENTATION) instanceof FreePresentation shown
                && shown.questionId() == questionId && Objects.equals(shown.revisionId(), revisionId)) {
            return shown.id();
        }
        var shown = new FreePresentation(questionId, revisionId, "free-" + UUID.randomUUID(), false);
        session.setAttribute(OWNERSHIP_KEY, currentUserAccessor.ownershipKey());
        session.setAttribute(FREE_PRESENTATION, shown);
        return shown.id();
    }

    boolean isFreePresentation(HttpSession session, long questionId, String presentationId) {
        return session.getAttribute(FREE_PRESENTATION) instanceof FreePresentation shown
                && shown.questionId() == questionId && shown.id().equals(presentationId);
    }

    void markFreeAnswer(HttpSession session) {
        if (session.getAttribute(FREE_PRESENTATION) instanceof FreePresentation shown && !shown.answered()) {
            session.setAttribute(FREE_PRESENTATION,
                    new FreePresentation(shown.questionId(), shown.revisionId(), shown.id(), true));
        }
    }

    public boolean answeredFreePresentation(HttpSession session, String id) {
        assertOwnership(session);
        return session.getAttribute(FREE_PRESENTATION) instanceof FreePresentation shown
                && shown.answered() && shown.id().equals(id);
    }

    public String summaryRetryId(HttpSession session) {
        assertOwnership(session);
        if (session.getAttribute(SUMMARY_RETRY_ID) == null) {
            session.setAttribute(SUMMARY_RETRY_ID, UUID.randomUUID().toString());
        }
        return (String) session.getAttribute(SUMMARY_RETRY_ID);
    }

    /** Вызывается под mutex сеанса. Новый ключ выдаст GET после выбора актуальной ревизии. */
    public boolean retryQuestion(HttpSession session, long questionId, String id) {
        if (getInterviewSession(session) != null) return false;
        if (id.equals(session.getAttribute(SUMMARY_RETRY_ID))) {
            boolean mistake = getLastSessionSummary(session).stream()
                    .flatMap(summary -> summary.getMistakes().stream())
                    .anyMatch(item -> item.questionId() == questionId);
            if (!mistake) return false;
            session.removeAttribute(SUMMARY_RETRY_ID);
        } else if (!isFreePresentation(session, questionId, id) || !answeredFreePresentation(session, id)) {
            return false;
        }
        session.removeAttribute(FREE_PRESENTATION);
        return true;
    }

    private record FreePresentation(long questionId, Long revisionId, String id, boolean answered)
            implements java.io.Serializable {}

    /** Ключ конкретного показа: одинаковый вопрос в новой сессии не получает старый ответ. */
    public static String recallAnswerKey(InterviewSession interviewSession) {
        if (interviewSession == null || interviewSession.currentQuestionId() == null) return "";
        return interviewSession.getStartedAt() + ":" + interviewSession.getMode()
                + ":" + interviewSession.getIndex() + ":" + interviewSession.currentQuestionId();
    }

    /** Текст нужен при раскрытии и в итогах. В сериализуемую паузу занятия он не входит. */
    public void setRecallAnswer(HttpSession session, InterviewSession interviewSession, String text) {
        var texts = new TreeMap<>(recallAnswers(session, interviewSession));
        texts.put(interviewSession.getIndex(), text);
        int chars = texts.values().stream().mapToInt(String::length).sum();
        while (chars > MAX_RECALL_CHARS) {
            chars -= texts.pollFirstEntry().getValue().length();
        }
        session.setAttribute(OWNERSHIP_KEY, currentUserAccessor.ownershipKey());
        session.setAttribute(RECALL_ANSWER_KEY, new RecallAnswers(interviewSession.currentQuestionKey(), Map.copyOf(texts)));
    }

    public String getRecallAnswer(HttpSession session, InterviewSession interviewSession) {
        var texts = recallAnswers(session, interviewSession);
        return interviewSession == null ? "" : texts.getOrDefault(interviewSession.getIndex(), "");
    }

    public Map<Integer, String> recallAnswers(HttpSession session, InterviewSession interviewSession) {
        assertOwnership(session);
        Object value = session.getAttribute(RECALL_ANSWER_KEY);
        if (interviewSession != null && value instanceof RecallAnswers answers
                && answers.texts != null && interviewSession.ownsPresentation(answers.presentationId)) {
            return answers.texts;
        }
        return Map.of();
    }

    public void clearRecallAnswer(HttpSession session) {
        session.removeAttribute(RECALL_ANSWER_KEY);
    }

    @RequiredArgsConstructor
    private static final class RecallAnswers implements java.io.Serializable {
        private final String presentationId;
        private final transient Map<Integer, String> texts;
    }

    /**
     * Удаляет активную interview-сессию из HttpSession.
     * Ownership tag retained while {@link #LAST_SESSION_SUMMARY_KEY} is still present
     * so finish → summary remains scoped to the same principal in multi mode.
     */
    public void clearInterviewSession(HttpSession session) {
        session.removeAttribute(INTERVIEW_SESSION_KEY);
        session.removeAttribute(FREE_PRESENTATION);
        if (session.getAttribute(LAST_SESSION_SUMMARY_KEY) == null && session.getAttribute(RECALL_ANSWER_KEY) == null) {
            session.removeAttribute(OWNERSHIP_KEY);
        }
    }

    /**
     * Читает summary последней завершенной сессии.
     */
    public Optional<SessionSummary> getLastSessionSummary(HttpSession session) {
        assertOwnership(session);
        Object value = session.getAttribute(LAST_SESSION_SUMMARY_KEY);
        if (value instanceof SessionSummary summary) {
            return Optional.of(summary);
        }
        return Optional.empty();
    }

    /**
     * Сохраняет summary последней завершенной сессии.
     */
    public void setLastSessionSummary(HttpSession session, SessionSummary summary) {
        session.setAttribute(OWNERSHIP_KEY, currentUserAccessor.ownershipKey());
        session.removeAttribute(SUMMARY_RETRY_ID);
        session.setAttribute(LAST_SESSION_SUMMARY_KEY, summary);
    }

    /**
     * Удаляет summary последней завершенной сессии.
     */
    public void clearLastSessionSummary(HttpSession session) {
        session.removeAttribute(SUMMARY_RETRY_ID);
        session.removeAttribute(LAST_SESSION_SUMMARY_KEY);
        if (session.getAttribute(INTERVIEW_SESSION_KEY) == null && session.getAttribute(RECALL_ANSWER_KEY) == null
                && session.getAttribute(FREE_PRESENTATION) == null) {
            session.removeAttribute(OWNERSHIP_KEY);
        }
    }

    private void assertOwnership(HttpSession session) {
        Object stored = session.getAttribute(OWNERSHIP_KEY);
        boolean hasPayload = session.getAttribute(INTERVIEW_SESSION_KEY) != null
                || session.getAttribute(FREE_PRESENTATION) != null
                || session.getAttribute(LAST_SESSION_SUMMARY_KEY) != null
                || session.getAttribute(RECALL_ANSWER_KEY) != null;
        if (stored == null) {
            // Multi: untagged payload is unsafe (e.g. after clear that dropped ownership early).
            if (isMultiMode() && hasPayload) {
                session.removeAttribute(INTERVIEW_SESSION_KEY);
                session.removeAttribute(FREE_PRESENTATION);
                session.removeAttribute(LAST_SESSION_SUMMARY_KEY);
                session.removeAttribute(RECALL_ANSWER_KEY);
                throw new AccessDeniedException("HTTP session ownership missing");
            }
            return;
        }
        if (currentUserAccessor.ownershipKey().equals(String.valueOf(stored))) {
            return;
        }
        if (isMultiMode()) {
            throw new AccessDeniedException("HTTP session ownership mismatch");
        }
        // Local mode: treat as empty rather than hard-fail.
        session.removeAttribute(INTERVIEW_SESSION_KEY);
        session.removeAttribute(FREE_PRESENTATION);
        session.removeAttribute(LAST_SESSION_SUMMARY_KEY);
        session.removeAttribute(RECALL_ANSWER_KEY);
        session.removeAttribute(OWNERSHIP_KEY);
    }

    private boolean isMultiMode() {
        return "multi".equalsIgnoreCase(appProperties.getSecurity().getMode());
    }
}
