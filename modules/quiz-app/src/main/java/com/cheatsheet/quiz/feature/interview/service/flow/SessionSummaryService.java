package com.cheatsheet.quiz.feature.interview.service.flow;

import com.cheatsheet.quiz.common.constants.QuizConstants;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.Difficulty;
import com.cheatsheet.quiz.domain.FlashcardPhase;
import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.NextActionType;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.domain.SessionSummary;
import com.cheatsheet.quiz.domain.UserExperience;
import com.cheatsheet.quiz.feature.interview.service.progress.ExperienceService;
import com.cheatsheet.quiz.feature.interview.service.topic.TopicCatalogService;
import com.cheatsheet.quiz.persistence.AnswerOptionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository.DueReview;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Строит {@link SessionSummary} из завершённой сессии (Builder pattern).
 *
 * <p>Анализирует историю ответов, группирует по темам, определяет слабые места
 * и формирует рекомендации.</p>
 */
@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SessionSummaryService {

    private final QuestionRepository questionRepository;
    private final TopicCatalogService topicCatalogService;
    private final ExperienceService experienceService;
    private final Clock clock;
    private final AnswerOptionRepository answerOptionRepository;

    /**
     * Строит сводку завершённой сессии.
     *
     * @param session завершённая сессия с историей ответов
     * @return объект сводки
     */
    public SessionSummary buildSummary(InterviewSession session) {
        return buildSummary(session, Map.of());
    }

    public SessionSummary buildSummary(InterviewSession session, Map<Integer, String> recallAnswers) {
        Long ungradedId = session.getMode().usesTypedInput() && session.getFlashcardPhase() == FlashcardPhase.REVEALED
                ? session.currentQuestionId() : null;
        Map<Long, Question> questionMap = loadQuestionMap(session.getAnswerHistory(), ungradedId);
        List<SessionSummary.TopicResult> topicResults = collectTopicResults(session, questionMap);

        Instant completedAt = clock.instant();
        Duration duration = session.getStartedAt() != null
                ? Duration.between(session.getStartedAt(), completedAt)
                : Duration.ZERO;

        var due = findDueReview(session, completedAt);

        SessionSummary.Builder builder = SessionSummary.builder()
                .totalQuestions(session.getCorrect() + session.getWrong() + session.getUnknown())
                .plannedQuestions(session.getTotal())
                .mistakeAnswers(session.mistakeAnswers())
                .correctCount(session.getCorrect())
                .wrongCount(session.getWrong())
                .unknownCount(session.getUnknown())
                .dueCount(due.map(DueReview::count).orElse(0))
                .duration(duration)
                .completedAt(completedAt)
                .mode(session.getMode());

        addTopicResultsAndWeakRecommendations(builder, topicResults);
        var mistakes = addAnswerReviews(builder, session, questionMap, recallAnswers, ungradedId);
        mistakes.forEach(builder::addMistake);
        addFinalRecommendationIfAllGood(builder, topicResults);
        addNextActions(builder, topicResults, mistakes, due);
        builder.gamification(buildGamification(session, questionMap));

        return builder.build();
    }

    /**
     * Собирает геймификацию итогов (Этап 5): опыт ЗА СЕССИЮ + серия/рекорд.
     * sessionXp суммируется из истории ответов той же {@link ExperienceService#xpFor}
     * функцией, что и начисление в {@code onAnswer} — число честное, а не оценочное.
     * Любая ошибка (нет истории, сбой репозитория) → {@code null}: KPI «Опыт»/«Серия»
     * просто не рендерятся, итоги не падают.
     */
    private SessionSummary.Gamification buildGamification(InterviewSession session, Map<Long, Question> questions) {
        try {
            long sessionXp = 0;
            for (InterviewSession.AnswerRecord answer : session.getAnswerHistory()) {
                Difficulty difficulty = Optional.ofNullable(questions.get(answer.questionId()))
                        .map(Question::difficulty)
                        .orElse(Difficulty.MEDIUM);
                sessionXp += experienceService.xpFor(answer.correct(), difficulty);
            }
            UserExperience snapshot = experienceService.snapshot();
            int currentStreak = experienceService.currentStreak();
            boolean newRecord = currentStreak > 0 && currentStreak >= snapshot.bestStreak();
            return new SessionSummary.Gamification(
                    sessionXp, snapshot.xp(), snapshot.level(),
                    snapshot.xpIntoLevel(), snapshot.xpToNextLevel(),
                    currentStreak, snapshot.bestStreak(), newRecord);
        } catch (RuntimeException e) {
            log.warn("Не удалось собрать геймификацию итогов сессии: {}", e.getMessage());
            return null;
        }
    }

    private Optional<DueReview> findDueReview(InterviewSession session, Instant completedAt) {
        try {
            List<String> groupTopics = session.getTopic() == null && session.getGroup() != null
                    ? topicCatalogService.filterAndSortTopics(questionRepository.findTopics(), session.getGroup(), false)
                    : null;
            return questionRepository.findDueReview(session.getTopic(), groupTopics,
                    session.getImportantOnly(), session.getOnlyWrong(), completedAt.getEpochSecond());
        } catch (RuntimeException e) {
            log.warn("Не удалось получить повторы для итогов занятия", e);
            return Optional.empty();
        }
    }

    /**
     * Формирует типизированный «короткий план» (FLOW-SUMMARY): разобрать ошибки →
     * повторить слабые темы → пройти due → (если всё хорошо) поддержать темп.
     * Дублирует источники строк-рекомендаций, но в машиночитаемом виде — шаблон
     * рендерит кнопки по {@link NextActionType}, не парся текст.
     */
    private void addNextActions(SessionSummary.Builder builder,
                                List<SessionSummary.TopicResult> topicResults,
                                List<SessionSummary.MistakeDetail> mistakes,
                                Optional<DueReview> due) {
        boolean anyAnswered = topicResults.stream().anyMatch(tr -> tr.total() > 0);

        if (!mistakes.isEmpty()) {
            builder.addNextAction(new SessionSummary.NextAction(
                    NextActionType.REVIEW_MISTAKES,
                    "Разобрать ошибки: " + mistakes.size(),
                    null,
                    mistakes.size()));
        }

        for (SessionSummary.TopicResult tr : topicResults) {
            if (tr.accuracy() < QuizConstants.WEAK_TOPIC_THRESHOLD && tr.total() > 0) {
                builder.addNextAction(new SessionSummary.NextAction(
                        NextActionType.PRACTICE_WEAK_TOPIC,
                        "Повторить тему: " + shortTopic(tr.topic()),
                        tr.topic(),
                        tr.wrong()));
            }
        }

        due.ifPresent(review -> builder.addNextAction(new SessionSummary.NextAction(
                NextActionType.REVIEW_DUE,
                "Ждут повторения: " + review.count(),
                Long.toString(review.questionId()),
                review.count())));

        boolean allGood = topicResults.stream().allMatch(tr ->
                tr.total() == 0 || tr.accuracy() >= QuizConstants.WEAK_TOPIC_THRESHOLD);
        if (mistakes.isEmpty() && anyAnswered && allGood && due.isEmpty()) {
            builder.addNextAction(new SessionSummary.NextAction(
                    NextActionType.KEEP_GOING,
                    "Отличный темп — продолжайте",
                    null,
                    0));
        }
    }

    /** Короткое имя темы: последний сегмент пути без суффикса {@code -interview}. */
    private String shortTopic(String topic) {
        String shortTopic = topic.contains("/")
                ? topic.substring(topic.lastIndexOf('/') + 1)
                : topic;
        return shortTopic.replace("-interview", "");
    }

    private List<SessionSummary.MistakeDetail> addAnswerReviews(
            SessionSummary.Builder builder, InterviewSession session, Map<Long, Question> questions,
            Map<Integer, String> recallAnswers, Long ungradedId) {
        var history = session.getAnswerHistory();
        var savedAnswers = session.mistakeAnswers();
        var selections = session.getMode() == InterviewMode.EXAM || history.size() == 1
                ? session.answeredMcqBlocks() : Map.<Integer, InterviewSession.McqBlockSelection>of();
        var blocks = loadAnswerBlocks(history, selections);
        List<SessionSummary.MistakeDetail> mistakes = new ArrayList<>();
        for (int position = 0; position < history.size(); position++) {
            var record = history.get(position);
            var question = questions.get(record.questionId());
            String response;
            if (session.getMode().usesTypedInput()) {
                response = recallAnswers.get(position);
            } else if (record.correct()) {
                response = session.correctChoiceAt(position);
            } else {
                var answers = savedAnswers.get(mistakes.size());
                response = answers == null ? null : answers.selected();
            }
            var review = answerReview(record, question, response, selections.get(position), blocks);
            if (session.getMode() != InterviewMode.FLASHCARD) builder.addAnswerReview(review);
            if (!record.correct()) {
                String topic = record.topic() != null ? record.topic() : (question != null ? question.topic() : "unknown");
                mistakes.add(new SessionSummary.MistakeDetail(record.questionId(), review.questionText(), topic, record.unknown()));
            }
        }
        if (ungradedId != null) {
            builder.addAnswerReview(new SessionSummary.AnswerReview(questionText(questions.get(ungradedId), ungradedId),
                    null, false, recallAnswers.get(session.getIndex())));
        }
        return mistakes;
    }

    private SessionSummary.AnswerReview answerReview(
            InterviewSession.AnswerRecord record, Question question, String response,
            InterviewSession.McqBlockSelection selection, Map<Block, List<AnswerOption>> blocks) {
        String text = questionText(question, record.questionId());
        if (selection == null || question == null) {
            return new SessionSummary.AnswerReview(text, record.correct(), record.unknown(), response);
        }
        var options = blocks.getOrDefault(new Block(record.questionId(), selection.blockIdx()), List.of());
        if (!selection.matches(question, options)) {
            return new SessionSummary.AnswerReview("Вопрос #" + record.questionId() + " (редакция изменилась)",
                    record.correct(), record.unknown(), response);
        }
        var selected = options.stream().filter(option -> option.id() == selection.selectedId()).findFirst();
        return new SessionSummary.AnswerReview(text, record.correct(), record.unknown(),
                selected.map(AnswerOption::optionText).orElse(response), options, selected.map(AnswerOption::id).orElse(null));
    }

    private record Block(long questionId, int index) {}

    private Map<Block, List<AnswerOption>> loadAnswerBlocks(List<InterviewSession.AnswerRecord> history,
            Map<Integer, InterviewSession.McqBlockSelection> selections) {
        if (selections.isEmpty()) return Map.of();
        var ids = selections.keySet().stream().map(position -> history.get(position).questionId()).distinct().toList();
        return answerOptionRepository.findByQuestionIds(ids).stream()
                .collect(Collectors.groupingBy(option -> new Block(option.questionId(), option.mcqBlockIdx())));
    }

    private String questionText(Question question, long id) {
        return question != null ? question.questionText() : "Вопрос #" + id;
    }

    private Map<Long, Question> loadQuestionMap(List<InterviewSession.AnswerRecord> history, Long ungradedId) {
        List<Long> questionIds = new ArrayList<>(history.size() + 1);
        history.forEach(answer -> questionIds.add(answer.questionId()));
        if (ungradedId != null) questionIds.add(ungradedId);
        Map<Long, Question> questionMap = new HashMap<>();
        if (!questionIds.isEmpty()) {
            questionRepository.findByIds(questionIds).forEach(q -> questionMap.put(q.id(), q));
        }
        return questionMap;
    }

    /**
     * Группирует ответы по темам и вычисляет correct/wrong по каждой теме.
     */
    private List<SessionSummary.TopicResult> collectTopicResults(InterviewSession session,
                                                                 Map<Long, Question> questionMap) {
        List<InterviewSession.AnswerRecord> history = session.getAnswerHistory();
        Map<String, int[]> topicCounts = new HashMap<>(); // topic -> [correct, wrong]
        for (var record : history) {
            String topic = record.topic();
            if (topic == null) {
                Question q = questionMap.get(record.questionId());
                topic = q != null ? q.topic() : "unknown";
            }
            topicCounts.computeIfAbsent(topic, k -> new int[2]);
            if (record.correct()) {
                topicCounts.get(topic)[0]++;
            } else {
                topicCounts.get(topic)[1]++;
            }
        }
        List<SessionSummary.TopicResult> result = new ArrayList<>();
        for (var entry : topicCounts.entrySet()) {
            String topic = entry.getKey();
            int correct = entry.getValue()[0];
            int wrong = entry.getValue()[1];
            int total = correct + wrong;
            double accuracy = computeScore(correct, wrong);
            result.add(new SessionSummary.TopicResult(topic, total, correct, wrong, accuracy));
        }
        return result;
    }

    private void addTopicResultsAndWeakRecommendations(SessionSummary.Builder builder,
                                                       List<SessionSummary.TopicResult> topicResults) {
        for (SessionSummary.TopicResult tr : topicResults) {
            builder.addTopicResult(tr);
            if (tr.accuracy() < QuizConstants.WEAK_TOPIC_THRESHOLD && tr.total() > 0) {
                builder.addRecommendation(
                        "Тема \"" + shortTopic(tr.topic()) + "\" — точность "
                                + String.format("%.0f", tr.accuracy()) + "%, рекомендуется повторить"
                );
            }
        }
    }

    private void addFinalRecommendationIfAllGood(SessionSummary.Builder builder,
                                                 List<SessionSummary.TopicResult> topicResults) {
        // anyAnswered ОБЯЗАТЕЛЕН: allMatch на пустом потоке возвращает true
        // (vacuous truth), из-за чего сессия без ответов (0/0) ложно показывала
        // «Отличный результат! Все темы выше порога 70%» при точности 0%.
        // Хвалим только когда реально были отвечены вопросы И все темы ≥ порога.
        boolean anyAnswered = topicResults.stream().anyMatch(tr -> tr.total() > 0);
        boolean allGood = topicResults.stream().allMatch(tr ->
                tr.total() == 0 || tr.accuracy() >= QuizConstants.WEAK_TOPIC_THRESHOLD);
        if (anyAnswered && allGood) {
            builder.addRecommendation("Отличный результат! Все темы выше порога " + (int) QuizConstants.WEAK_TOPIC_THRESHOLD + "%.");
        }
    }

    /**
     * Вычисляет процент правильных ответов (0–100). При total=0 возвращает 0.
     */
    private double computeScore(int correct, int wrong) {
        int total = correct + wrong;
        return total > 0 ? (correct * 100.0) / total : 0.0;
    }
}
