package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.persistence.LearningRepository;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;
import com.cheatsheet.quiz.persistence.LearningRepository.Source;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LearningService {
    static final long WEEK = Duration.ofHours(168).toSeconds();
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm:ss 'UTC'")
            .withZone(ZoneOffset.UTC);
    private final LearningRepository repository;
    private final Clock clock;

    public record Path(Skill skill, Source source, Exercise diagnostic, Exercise b, Exercise c, long now) {
        public boolean bAvailable() {
            return b != null || source.firstCorrect() != null || (diagnostic != null && diagnostic.finished() && diagnostic.revisionId() == source.revisionId());
        }

        public boolean cAvailable() {
            return b != null && b.finished() && now >= b.completedAt() + WEEK;
        }

        public String dueDate() {
            return b == null || !b.finished() ? null : DATE.format(Instant.ofEpochSecond(b.completedAt() + WEEK));
        }

        boolean latestIsDiagnostic() {
            return diagnostic != null && diagnostic.finished() && diagnostic.revisionId() == source.revisionId()
                    && (source.lastAnsweredAt() == null || diagnostic.completedAt() >= source.lastAnsweredAt());
        }

        public String sourceStatus() {
            if (latestIsDiagnostic()) return diagnostic.correct() ? "Верно в диагностике" : "Ошибка в диагностике";
            if (source.lastCorrect() != null) return source.lastCorrect() ? "Верно" : "Ошибка";
            if (diagnostic == null || diagnostic.revisionId() != source.revisionId()) return "Начни здесь";
            return diagnostic.skippedAt() == null ? "Начато" : "Пропущено";
        }

        public String immediateStatus() {
            return status(b, bAvailable() ? "Можно решать" : "Сначала ответь на A");
        }

        public String delayedStatus() {
            if (cAvailable()) return status(c, "Можно решать");
            return dueDate() == null ? "Сначала заверши B" : "Откроется " + dueDate();
        }

        private static String status(Exercise attempt, String pending) {
            if (attempt == null) return pending;
            String state = attempt.finished() ? (attempt.correct() ? "Верно" : "Ошибка")
                    : attempt.skippedAt() == null ? "Начато" : "Пропущено";
            if (attempt.hintedAt() != null) return state + ", с подсказкой";
            return attempt.finished() ? state + ", самостоятельно" : state;
        }

        boolean available(String stage) {
            return switch (stage) {
                case "B" -> bAvailable();
                case "C" -> cAvailable();
                default -> false;
            };
        }

        Exercise exercise(String stage) {
            return "B".equals(stage) ? b : c;
        }

        Challenge task(String stage) {
            return "B".equals(stage) ? skill.immediate() : skill.delayed();
        }
    }

    @Transactional(readOnly = true)
    public List<Path> paths() {
        var sources = repository.sources(LearningCatalog.SKILLS.stream().map(skill -> new LearningRepository.Topic(skill.slug(), skill.version())).toList());
        var exercises = repository.exercises();
        long now = clock.instant().getEpochSecond();
        return LearningCatalog.SKILLS.stream().flatMap(skill -> sources.stream()
                .filter(source -> skill.slug().equals(source.slug()))
                .map(source -> new Path(skill, source, find(exercises, skill, "A"), find(exercises, skill, "B"),
                        find(exercises, skill, "C"), now))).toList();
    }

    private static Exercise find(List<Exercise> exercises, Skill skill, String stage) {
        return exercises.stream().filter(e -> skill.id().equals(e.skill()) && e.version() == skill.version()
                && stage.equals(e.stage())).findFirst().orElse(null);
    }

    public NextStep next(List<Path> paths) {
        return NextStep.choose(paths, repository.dismissals()).orElse(null);
    }

    @Transactional
    public void dismiss(LearningRepository.Dismissal requested) {
        var step = next(paths());
        if (step != null && step.dismissal().equals(requested)) {
            repository.dismiss(requested, step.path().source().questionId());
        }
    }

    public Path path(String id) {
        return paths().stream().filter(p -> p.skill().id().equals(id)).findFirst().orElse(null);
    }

    @Transactional
    public boolean act(String id, int version, String stage, String action, Integer prediction, String choice) {
        Path path = path(id);
        if (path == null || path.skill().version() != version || !path.available(stage)) return false;
        if ("start".equals(action)) {
            repository.start(id, version, path.source().revisionId(), stage, path.now());
            return true;
        }
        Exercise exercise = path.exercise(stage);
        if (exercise == null) return false;
        if (exercise.finished()) return true;
        Challenge task = path.task(stage);
        if (choice != null && task.choices().stream().noneMatch(c -> c.letter().equals(choice))) return false;
        if ("predict".equals(action)) {
            if (task.expected() == null || prediction == null) return false;
            repository.predict(exercise, prediction);
            return true;
        }
        if (task.expected() == null) prediction = null;
        switch (action) {
            case "hint", "skip" -> repository.mark(exercise, action.equals("hint"), path.now(), prediction, choice);
            case "answer" -> {
                prediction = exercise.prediction();
                if (choice == null || (task.expected() != null && prediction == null)) return false;
                repository.finish(exercise, path.now(), prediction,
                        choice, task.matches(prediction, choice), null);
            }
            default -> { return false; }
        }
        return true;
    }
}
