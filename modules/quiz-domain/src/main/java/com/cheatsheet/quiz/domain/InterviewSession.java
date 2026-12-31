package com.cheatsheet.quiz.domain;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serial;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Сессия тестирования: хранит состояние текущей серии вопросов.
 *
 * <p>Сериализуется в HTTP-сессию для сохранения состояния между запросами.</p>
 *
 * <p>Поддерживает режимы {@link InterviewMode#TRAINING}, {@link InterviewMode#EXAM}
 * и {@link InterviewMode#MARATHON} с различной логикой (штрафные вопросы в экзамене и т.д.).</p>
 */
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class InterviewSession implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // String совместим с фильтром десериализации пауз. У старых снимков поле равно null.
    @Getter(AccessLevel.NONE)
    String interviewId = UUID.randomUUID().toString();

    /** Режим тестирования. */
    final InterviewMode mode;

    /** Список ID вопросов в порядке прохождения (может расти при штрафных). */
    final List<Long> questionIds;

    /**
     * Сколько вопросов было при старте — до штрафных. Точка отсчёта потолка
     * эскалации экзамена (iter-181): без него каждый неверный ответ добавлял
     * +examPenaltyQuestions без границы, и «экзамен на 3 вопроса» у слабого
     * ученика рос 3 → 8 → 13 → … до исчерпания банка.
     */
    @Getter(AccessLevel.NONE)
    final int initialQuestionCount;

    /** Фильтр: тема. */
    final String topic;

    /** Фильтр: группа тем. */
    final String group;

    /** Фильтр: только важные вопросы. */
    final Boolean importantOnly;

    /** Фильтр: только вопросы с ошибками. */
    final Boolean onlyWrong;

    /** Режим перемешки: вопросы из всех тем в случайном порядке. */
    final Boolean shuffle;

    /** Режим учебного порядка тем. */
    final Boolean ordered;

    /** Момент начала сессии. */
    final Instant startedAt;

    /** Текущий индекс в списке вопросов. */
    @Getter(AccessLevel.NONE)
    int index;

    /** Количество правильных ответов в сессии. */
    @Getter(AccessLevel.NONE)
    int correct;

    /** Количество неправильных ответов в сессии. */
    @Getter(AccessLevel.NONE)
    int wrong;

    /** Количество вопросов, отмеченных «не знаю» (UNKNOWN, FLOW-03). */
    @Getter(AccessLevel.NONE)
    int unknown;

    /** Текущая фаза в режиме STUDY (LEARN или QUIZ). */
    StudyPhase studyPhase;

    /** Текущая фаза в режиме FLASHCARD (QUESTION или REVEALED). */
    FlashcardPhase flashcardPhase;

    /**
     * Момент показа текущего вопроса (epoch-миллисекунды) — ставится при рендере
     * страницы вопроса, потребляется при сабмите для измерения времени ответа
     * (think-time). {@code null}, если вопрос ещё не показывался или метка уже
     * потреблена. При переходе к следующему вопросу метка сбрасывается.
     */
    @Getter(AccessLevel.NONE)
    Long questionServedAtMillis;

    /** Верхняя граница разумного времени ответа: 30 минут. Больше — вкладку забыли открытой. */
    private static final long MAX_RESPONSE_TIME_MS = 30L * 60L * 1000L;

    // Выбор привязан к показу, а не к обновляемой статистике: reload и разбор
    // после «не знаю» должны сохранять блок, в том числе после pause/resume.
    // У старых сериализованных сессий новое поле равно null.
    @Getter(AccessLevel.NONE)
    List<McqBlockSelection> mcqBlockSelections = new ArrayList<>();

    // Пауза хранит только привязку к показу. При смене текста или пояснений
    // старую попытку нельзя объяснять на материале из новой редакции.
    // Примитивы не расходуют лимит ссылок паузы. Нули соответствуют старому снимку.
    public record McqBlockSelection(int questionIndex, int blockIdx, long revisionHigh, long revisionLow,
                                    long selectedId) implements Serializable {
        private boolean hasRevision() {
            return revisionHigh != 0 || revisionLow != 0;
        }

        private McqBlockSelection withChoice(long choiceId) {
            return new McqBlockSelection(questionIndex, blockIdx, revisionHigh, revisionLow, choiceId);
        }

        public boolean matches(Question question, List<AnswerOption> options) {
            if (!hasRevision() || options.isEmpty()) return false;
            var revision = fingerprint(question, options);
            return revisionHigh == revision.getLong() && revisionLow == revision.getLong();
        }

        private static ByteBuffer fingerprint(Question question, List<AnswerOption> options) {
            try {
                var digest = MessageDigest.getInstance("SHA-256");
                update(digest, question.slug(), question.sourceHash(), question.questionText());
                for (var option : options) {
                    update(digest, Long.toString(option.id()), Integer.toString(option.mcqBlockIdx()),
                            Integer.toString(option.displayOrder()), Boolean.toString(option.correct()),
                            option.optionText(), option.explanation());
                }
                return ByteBuffer.wrap(digest.digest());
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException(e);
            }
        }

        private static void update(MessageDigest digest, String... fields) {
            for (String field : fields) {
                // В текстовых полях PostgreSQL нет нулевого байта.
                if (field != null) digest.update(field.getBytes(StandardCharsets.UTF_8));
                digest.update((byte) 0);
            }
        }
    }

    public synchronized Map<Integer, McqBlockSelection> answeredMcqBlocks() {
        if (mcqBlockSelections == null) return Map.of();
        Map<Integer, McqBlockSelection> answered = new HashMap<>();
        for (var selection : mcqBlockSelections) {
            int position = selection.questionIndex();
            if (selection.hasRevision() && position >= 0 && position < answerHistory.size()
                    && (selection.selectedId() != 0 || answerHistory.get(position).unknown())) {
                answered.put(position, selection);
            }
        }
        return Map.copyOf(answered);
    }

    public synchronized Integer currentMcqBlockIdx() {
        if (mcqBlockSelections == null) return null;
        return mcqBlockSelections.stream()
                .filter(selection -> selection.questionIndex() == index)
                .map(McqBlockSelection::blockIdx)
                .findFirst().orElse(null);
    }

    public synchronized void rememberMcqBlock(long questionId, int blockIdx) {
        if (blockIdx < 0) throw new IllegalArgumentException("blockIdx must be non-negative");
        if (!Long.valueOf(questionId).equals(currentQuestionId())) return;
        if (mcqBlockSelections == null) mcqBlockSelections = new ArrayList<>();
        shownCorrect = null;
        mcqBlockSelections.removeIf(selection -> selection.questionIndex() == index);
        mcqBlockSelections.add(new McqBlockSelection(index, blockIdx, 0, 0, 0));
    }

    public synchronized Integer mcqBlockIdxForQuestion(long questionId) {
        if (mcqBlockSelections == null) return null;
        for (int i = mcqBlockSelections.size() - 1; i >= 0; i--) {
            McqBlockSelection selection = mcqBlockSelections.get(i);
            if (questionIds.get(selection.questionIndex()) == questionId) return selection.blockIdx();
        }
        return null;
    }

    /** Один вопрос может встретиться несколько раз с разными наборами вариантов. */
    public synchronized Integer mcqBlockIdxForPresentation(String presentationId) {
        if (mcqBlockSelections == null) return null;
        for (McqBlockSelection selection : mcqBlockSelections) {
            if (questionKey(selection.questionIndex()).equals(presentationId)) return selection.blockIdx();
        }
        return null;
    }

    // Позиция совпадает с номером ошибки в итогах. В старых паузах списка нет.
    @Getter(AccessLevel.NONE)
    List<MistakeAnswers> mistakeAnswers;
    @Getter(AccessLevel.NONE)
    transient String shownCorrect;

    // Индекс в истории, а не ID вопроса. Повтор может показать другой блок.
    @Getter(AccessLevel.NONE)
    List<String> correctChoices;

    public synchronized String correctChoiceAt(int position) {
        return correctChoices != null && position >= 0 && position < correctChoices.size()
                ? correctChoices.get(position) : null;
    }

    public record MistakeAnswers(String selected, String correct) implements Serializable {}

    public synchronized void rememberShownOptions(Question question, List<AnswerOption> options) {
        if (!Long.valueOf(question.id()).equals(currentQuestionId())) return;
        rememberShownOptions(question.id(), options);
        if (shownCorrect != null && !mode.isRecallMode()) {
            var revision = McqBlockSelection.fingerprint(question, options);
            mcqBlockSelections.set(mcqBlockSelections.size() - 1, new McqBlockSelection(index,
                    options.get(0).mcqBlockIdx(), revision.getLong(), revision.getLong(), 0));
        }
    }

    public synchronized void rememberShownOptions(long questionId, List<AnswerOption> options) {
        if (!Long.valueOf(questionId).equals(currentQuestionId())) return;
        shownCorrect = null;
        if (options.isEmpty()) return;
        int block = options.get(0).mcqBlockIdx();
        rememberMcqBlock(questionId, block);
        for (var option : options) {
            if (option.questionId() != questionId || option.mcqBlockIdx() != block
                    || (option.correct() && shownCorrect != null)) {
                shownCorrect = null;
                return;
            }
            if (option.correct()) shownCorrect = option.optionText();
        }
    }

    public synchronized void registerMcqAnswer(AnswerResult result) {
        var selected = result.selected();
        var correctOption = result.correct();
        long id = result.question().id();
        Integer block = currentMcqBlockIdx();
        if (selected != null && selected.correct() == result.correctAnswer() && correctOption.correct()
                && Long.valueOf(id).equals(currentQuestionId())
                && selected.questionId() == id && correctOption.questionId() == id
                && selected.mcqBlockIdx() == correctOption.mcqBlockIdx()
                && (block == null || block == selected.mcqBlockIdx())
                && (shownCorrect == null || shownCorrect.equals(correctOption.optionText()))) {
            if (block != null) {
                var shown = mcqBlockSelections.get(mcqBlockSelections.size() - 1);
                if (shown.questionIndex() == index && shown.matches(result.question(), result.options())
                        && result.options().contains(selected) && result.options().contains(correctOption)) {
                    mcqBlockSelections.set(mcqBlockSelections.size() - 1, shown.withChoice(selected.id()));
                }
            }
            if (!result.correctAnswer()) {
                rememberMistake(selected.optionText(), correctOption.optionText());
            } else if (selected.id() == correctOption.id() && selected.optionText().equals(correctOption.optionText())) {
                rememberCorrectChoice(selected.optionText());
            }
        }
        registerAnswer(result.correctAnswer(), result.question().topic());
    }

    private void rememberCorrectChoice(String text) {
        if (correctChoices == null) correctChoices = new ArrayList<>();
        while (correctChoices.size() < answerHistory.size()) correctChoices.add(null);
        correctChoices.add(text);
    }

    private void rememberMistake(String selected, String expected) {
        if (mistakeAnswers == null) mistakeAnswers = new ArrayList<>();
        while (mistakeAnswers.size() < wrong + unknown) mistakeAnswers.add(null);
        mistakeAnswers.add(new MistakeAnswers(selected, expected));
    }

    public synchronized Map<Integer, MistakeAnswers> mistakeAnswers() {
        if (mistakeAnswers == null) return Map.of();
        Map<Integer, MistakeAnswers> answers = new HashMap<>();
        for (int i = 0; i < mistakeAnswers.size(); i++) {
            var answer = mistakeAnswers.get(i);
            if (answer != null) answers.put(i, answer);
        }
        return Map.copyOf(answers);
    }

    /** Если тексты не помещаются в паузу, сохраняем прогресс без них. */
    public synchronized void writePauseWithoutAnswers(ObjectOutputStream out) throws IOException {
        var answers = mistakeAnswers;
        var choices = correctChoices;
        try {
            mistakeAnswers = null;
            correctChoices = null;
            out.writeObject(this);
        } finally {
            mistakeAnswers = answers;
            correctChoices = choices;
        }
    }

    /** История ответов в сессии (для итогов). */
    final List<AnswerRecord> answerHistory = new ArrayList<>();

    public InterviewSession(InterviewMode mode, List<Long> questionIds, String topic,
                            Boolean importantOnly, Boolean onlyWrong, Boolean shuffle) {
        this(mode, questionIds, topic, null, importantOnly, onlyWrong, shuffle, true, Instant.now());
    }

    public InterviewSession(InterviewMode mode, List<Long> questionIds, String topic,
                            Boolean importantOnly, Boolean onlyWrong, Boolean shuffle, Instant startedAt) {
        this(mode, questionIds, topic, null, importantOnly, onlyWrong, shuffle, true, startedAt);
    }

    @Builder
    public InterviewSession(InterviewMode mode, List<Long> questionIds, String topic, String group,
                            Boolean importantOnly, Boolean onlyWrong, Boolean shuffle, Boolean ordered) {
        this(mode, questionIds, topic, group, importantOnly, onlyWrong, shuffle, ordered, Instant.now());
    }

    public InterviewSession(InterviewMode mode, List<Long> questionIds, String topic, String group,
                            Boolean importantOnly, Boolean onlyWrong, Boolean shuffle, Boolean ordered, Instant startedAt) {
        this.mode = mode;
        this.questionIds = new ArrayList<>(questionIds);
        this.initialQuestionCount = questionIds.size();
        this.topic = topic;
        this.group = group;
        this.importantOnly = importantOnly;
        this.onlyWrong = onlyWrong;
        this.shuffle = shuffle;
        this.ordered = ordered;
        this.startedAt = startedAt;
        this.index = 0;
        this.correct = 0;
        this.wrong = 0;
        this.unknown = 0;
        this.studyPhase = (mode == InterviewMode.STUDY) ? StudyPhase.LEARN : null;
        this.flashcardPhase = mode.isRecallMode() ? FlashcardPhase.QUESTION : null;
    }

    /** Один показ сохраняет свой ключ при перезагрузке страницы и после паузы. */
    public synchronized String currentQuestionKey() {
        return questionKey(index);
    }

    /** Для старых пауз без идентификатора создаём его при первом показе формы. */
    public synchronized String interviewId() {
        if (interviewId == null) {
            interviewId = UUID.randomUUID().toString();
        }
        return interviewId;
    }

    private String questionKey(int position) {
        return interviewId() + "-" + position;
    }

    public synchronized boolean isCurrentPresentation(long questionId, String presentationId) {
        return questionServedAtMillis != null && Long.valueOf(questionId).equals(currentQuestionId())
                && currentQuestionKey().equals(presentationId);
    }

    public synchronized boolean ownsPresentation(String presentationId) {
        return interviewId != null && presentationId.startsWith(interviewId + "-");
    }

    /** Пока соседний повтор не показан, POST с тем же questionId относится к предыдущей позиции. */
    public synchronized boolean awaitsRepeatedQuestion() {
        return index > 0 && !isFinished() && questionServedAtMillis == null
                && questionIds.get(index - 1).equals(currentQuestionId());
    }

    /**
     * Фиксирует момент показа текущего вопроса (для измерения времени ответа).
     *
     * @param epochMillis текущее время в epoch-миллисекундах
     */
    public synchronized void markQuestionServed(long epochMillis) {
        this.questionServedAtMillis = epochMillis;
    }

    /**
     * Возвращает время ответа (мс) с момента показа вопроса и сбрасывает метку.
     * {@code null}, если метки нет либо интервал вне разумных границ (отрицательный
     * из-за рассинхронизации часов, либо &gt; 30 минут — вкладку оставили открытой).
     *
     * @param nowMillis текущее время в epoch-миллисекундах
     * @return время ответа в мс или {@code null}
     */
    public synchronized Integer takeResponseTimeMs(long nowMillis) {
        Integer elapsed = responseTimeMs(nowMillis);
        questionServedAtMillis = null;
        return elapsed;
    }

    /** До подтверждения записи повтор запроса должен видеть ту же метку показа. */
    public synchronized Integer responseTimeMs(long nowMillis) {
        if (questionServedAtMillis == null) {
            return null;
        }
        long elapsed = nowMillis - questionServedAtMillis;
        if (elapsed < 0 || elapsed > MAX_RESPONSE_TIME_MS) {
            return null;
        }
        return (int) elapsed;
    }

    public synchronized int getTotal() {
        return questionIds.size();
    }

    public synchronized boolean isFinished() {
        return index >= questionIds.size();
    }

    public synchronized Long currentQuestionId() {
        if (isFinished()) {
            return null;
        }
        return questionIds.get(index);
    }

    public synchronized void registerAnswer(boolean isCorrect) {
        registerAnswer(isCorrect, null);
    }

    /** Регистрирует ответ с указанием темы (для итогов сессии). */
    public synchronized void registerAnswer(boolean isCorrect, String questionTopic) {
        shownCorrect = null;
        if (isCorrect) {
            correct++;
        } else {
            wrong++;
        }
        Long qId = index < questionIds.size() ? questionIds.get(index) : null;
        if (qId != null) {
            answerHistory.add(new AnswerRecord(qId, isCorrect, questionTopic, false));
        }
        questionServedAtMillis = null;
        index++;
    }

    /**
     * Регистрирует исход «не знаю» (UNKNOWN, FLOW-03): продвигает сессию как ответ,
     * но НЕ в correct/wrong — отдельный счётчик {@code unknown}. Запись УХОДИТ и в
     * {@code answerHistory} с флагом {@code unknown} (VIS-14): вопрос, на который
     * человек честно сказал «не знаю», — кандидат на разбор №1, и до этой правки он
     * был невидим в списке разбора итогов, хотя входил в headline-счётчики («Ошибки 2»
     * против «Разобрать ошибки: 1» на одном экране). Прежний довод «форма AnswerRecord
     * неизменна ради сериализации» снят: сериализация records терпит добавление
     * компонента (отсутствующий в старом потоке {@code unknown} получает false),
     * а блобов пауз на момент правки в БД не было.
     */
    public synchronized void registerUnknown(long questionId, String questionTopic) {
        if (shownCorrect != null && Long.valueOf(questionId).equals(currentQuestionId())) {
            rememberMistake(null, shownCorrect);
        }
        shownCorrect = null;
        unknown++;
        answerHistory.add(new AnswerRecord(questionId, false, questionTopic, true));
        questionServedAtMillis = null;
        index++;
    }

    /** Количество вопросов, отмеченных «не знаю» (UNKNOWN). */
    public synchronized int getUnknown() {
        return unknown;
    }

    /** Возвращает историю ответов. */
    public synchronized List<AnswerRecord> getAnswerHistory() {
        return List.copyOf(answerHistory);
    }

    /** Запись об ответе в сессии. {@code unknown} — честное «не знаю» (FLOW-03):
     *  {@code correct=false}, но это не промах при попытке, а отказ от угадывания. */
    @Builder(toBuilder = true)
    public record AnswerRecord(long questionId, boolean correct, String topic, boolean unknown)
            implements java.io.Serializable {}

    public synchronized void addPenaltyQuestions(List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            questionIds.addAll(ids);
        }
    }

    public synchronized int getIndex() {
        return index;
    }

    /** Размер сессии при старте, до штрафных вопросов. */
    public synchronized int getInitialQuestionCount() {
        return initialQuestionCount;
    }

    public synchronized int getCorrect() {
        return correct;
    }

    public synchronized int getWrong() {
        return wrong;
    }

    /** Возвращает текущую фазу режима STUDY (или null для других режимов). */
    public synchronized StudyPhase getStudyPhase() {
        return studyPhase;
    }

    /** Переключает фазу из LEARN в QUIZ (для режима STUDY). */
    public synchronized void switchToQuizPhase() {
        if (studyPhase == StudyPhase.LEARN) {
            studyPhase = StudyPhase.QUIZ;
        }
    }

    /** Переключает фазу обратно в LEARN для следующего вопроса (для режима STUDY). */
    public synchronized void switchToLearnPhase() {
        if (mode == InterviewMode.STUDY) {
            studyPhase = StudyPhase.LEARN;
        }
    }

    /** Возвращает текущую фазу режима FLASHCARD (или null для других режимов). */
    public synchronized FlashcardPhase getFlashcardPhase() {
        return flashcardPhase;
    }

    /** Раскрывает ответ в режиме FLASHCARD (переход QUESTION → REVEALED). */
    public synchronized void revealFlashcard() {
        if (flashcardPhase == FlashcardPhase.QUESTION) {
            flashcardPhase = FlashcardPhase.REVEALED;
        }
    }

    /** Сбрасывает flashcard-фазу на QUESTION для следующего вопроса. */
    public synchronized void resetFlashcardPhase() {
        if (mode.isRecallMode()) {
            flashcardPhase = FlashcardPhase.QUESTION;
        }
    }

    
    /**
     * Здесь стоял {@code advanceFlashcard()} — «продвинуть сессию, ничего не
     * записав». Его звал единственный вызывающий (самооценка режимов припоминания),
     * и ровно из-за него у четырёх режимов из восьми экран итогов был пуст при
     * любом числе пройденных вопросов: индекс рос, а correct/wrong и история — нет.
     * Самооценка теперь идёт через {@link #registerAnswer(boolean, String)}, как и
     * ответ на вариантах, а метод удалён, чтобы «продвинуть, не записав» больше
     * нельзя было позвать по ошибке.
     */
    /** Проверяет, является ли сессия режимом active recall (флешкарта и typed-family). */
    public boolean isFlashcardMode() {
        return mode.isRecallMode();
    }
}
