package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.feature.interview.service.core.OptionLookupService;
import com.cheatsheet.quiz.persistence.LearningRepository;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DiagnosisService {
    private final QuestionRepository questions;
    private final OptionLookupService options;
    private final LearningRepository repository;
    private final Clock clock;

    record Topic(String id, String name, String slug, int version) {}

    private static final List<Topic> TOPICS = List.of(
            new Topic("kafka", "Kafka", "messaging/kafka-interview.md#Q22", 1),
            new Topic("sql", "SQL", "databases/sql-interview.md#Q22", 1),
            new Topic("jdbc", "JDBC", "databases/jdbc-connection-pool-interview.md#Q6", 1));

    public record Item(String id, String name, int version, Source source, Exercise attempt) {
        public boolean previousRevision() {
            return attempt != null && attempt.revisionId() != source.revisionId();
        }

        public boolean pending() {
            return attempt == null || (!attempt.finished() && attempt.skippedAt() == null);
        }

        public String feedback() {
            if (attempt == null) return "Ещё не начато";
            if (previousRevision()) return attempt.finished()
                    ? "Сохранён результат прежней редакции. Обновлённый вопрос доступен в тренировке."
                    : "Вопрос обновлён. Открой его заново.";
            if (!attempt.finished()) return pending() ? "Можно продолжить" : "Отложено";
            if (attempt.confidence() == null) {
                return attempt.correct() ? "Верно, без отметки уверенности" : "Ошибка, без отметки уверенности";
            }
            if (attempt.confidence()) {
                return attempt.correct() ? "Уверенный верный ответ" : "Уверенная ошибка. Проверь границы правила.";
            }
            return attempt.correct() ? "Верно с сомнением. Закрепи решение на примере." : "Ошибка с сомнением. Вернись к основам.";
        }
    }

    public record Prompt(Item item, Question question, List<AnswerOption> choices) {}

    public List<Item> items() {
        var sources = repository.sources(TOPICS.stream().map(Topic::slug).toList());
        var exercises = repository.exercises();
        return TOPICS.stream().flatMap(topic -> sources.stream().filter(s -> s.slug().equals(topic.slug()))
                .map(s -> new Item(topic.id(), topic.name(), topic.version(), s, exercises.stream()
                        .filter(e -> "A".equals(e.stage()) && e.skill().equals(topic.id()) && e.version() == topic.version())
                        .findFirst().orElse(null)))).toList();
    }

    public Prompt prompt(String id) {
        var item = items().stream().filter(i -> i.id().equals(id)).findFirst().orElse(null);
        if (item == null) return null;
        var question = questions.findById(item.source().questionId()).orElseThrow();
        return new Prompt(item, question, options.getOrCreateOptions(question).stream()
                .filter(o -> o.mcqBlockIdx() == 0).toList());
    }

    @Transactional
    public boolean act(String id, int version, long revision, String action, Long selected, Boolean confidence) {
        Prompt prompt = prompt(id);
        if (prompt == null || prompt.item().version() != version || prompt.item().source().revisionId() != revision) {
            return false;
        }
        long now = clock.instant().getEpochSecond();
        if ("start".equals(action)) {
            repository.start(id, version, revision, "A", now);
            return true;
        }
        var attempt = prompt.item().attempt();
        if (attempt == null || prompt.item().previousRevision()) return false;
        if (attempt.finished()) return true;
        if ("skip".equals(action)) {
            repository.mark(attempt, false, now, null, null);
            return true;
        }
        if (!"answer".equals(action) || selected == null) return false;
        var option = prompt.choices().stream().filter(o -> o.id() == selected).findFirst().orElse(null);
        if (option == null) return false;
        repository.finish(attempt, now, null, Integer.toString(option.displayOrder()), option.correct(), confidence);
        return true;
    }
}
