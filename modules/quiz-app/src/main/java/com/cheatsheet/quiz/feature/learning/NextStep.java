package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.persistence.LearningRepository.Dismissal;
import com.cheatsheet.quiz.feature.learning.LearningService.Path;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public record NextStep(Path path, String action, String label, String reason, int priority) {
    private static final Map<String, String> BASICS = Map.of(
            "replication", "transactions", "transactions", "sql", "redis", "cache", "rabbitmq", "kafka");

    public String url() {
        return switch (action) {
            case "review", "first" -> "/practice?questionId=" + path.source().questionId();
            case "theory" -> "/theory?questionId=" + path.source().questionId();
            default -> "/learning/" + path.skill().id() + (path.exercise(action) == null ? "" : "/" + action);
        };
    }

    Dismissal dismissal() {
        return new Dismissal(path.skill().id(), path.skill().version(), action);
    }

    static Optional<NextStep> choose(List<Path> paths, List<Dismissal> dismissed) {
        return paths.stream().map(path -> suggest(path, paths))
                .filter(step -> step != null && !dismissed.contains(step.dismissal()))
                .min(Comparator.comparingInt(NextStep::priority));
    }

    private static NextStep suggest(Path p, List<Path> paths) {
        if (p.cAvailable()) {
            if (p.c() == null || !p.c().finished()) {
                if (p.c() != null && p.c().skippedAt() != null) return null;
                return new NextStep(p, "C", p.c() == null ? "Решить новую задачу" : "Продолжить задачу",
                        p.c() != null && p.c().hintedAt() != null
                                ? "Подсказка уже открыта. Закончи решение, оно будет учтено отдельно."
                                : "Прошла неделя. Попробуй применить правило без подсказки.", 0);
            }
            if (!p.c().correct()) {
                return new NextStep(p, "theory", "Вернуться к основам",
                        p.c().hintedAt() != null
                                ? "Даже с подсказкой ответ не совпал. Сверь ход решения с теорией."
                                : "В самостоятельной задаче возникла ошибка. Сопоставь решение с разделом теории.", 2);
            }
        }
        if (p.bAvailable() && (p.b() == null || !p.b().finished())) {
            if (p.b() != null && p.b().skippedAt() != null) return null;
            if (p.b() != null) {
                return new NextStep(p, "B", "Продолжить решение",
                        p.b().hintedAt() != null ? "Подсказка уже открыта. Вернись к своему решению."
                                : p.b().prediction() == null ? "Ты уже открыл задачу. Вернись к прогнозу результата."
                                : "Прогноз сохранён. Осталось выбрать объяснение.", 1);
            }
            boolean practice = !p.latestIsDiagnostic();
            Boolean confidence = practice ? p.source().lastConfidence() : p.diagnostic().confidence();
            boolean wrong = Boolean.FALSE.equals(practice ? p.source().lastCorrect() : p.diagnostic().correct());
            String reason;
            if (wrong) {
                reason = Boolean.TRUE.equals(confidence)
                        ? "Ты был уверен в ответе, но правило сработало иначе. Проверь его на другом примере."
                        : "После ошибки попробуй изменить одно условие и предсказать результат.";
            } else {
                reason = Boolean.FALSE.equals(confidence)
                        ? "Ты ответил верно с сомнением. Проверь, сохранится ли вывод при другом условии."
                        : "Первый шаг пройден. Попробуй применить правило при другом условии.";
            }
            return new NextStep(p, "B", "Изменить условие", reason, wrong ? 2 : 4);
        }
        if (p.source().nextReview() != null && p.source().nextReview() <= p.now()) {
            return new NextStep(p, "review", "Повторить знакомый вопрос", "Наступил срок повторения по расписанию.", 3);
        }
        if (p.b() != null && p.b().finished() && !p.b().correct() && !p.cAvailable()) {
            return new NextStep(p, "theory", "Свериться с теорией",
                    "В изменённой ситуации ответ не совпал. Вспомни границу применимости правила.", 5);
        }
        if (p.bAvailable() || (p.diagnostic() != null && p.diagnostic().skippedAt() != null)) return null;
        String base = BASICS.get(p.skill().id());
        if (base != null && paths.stream().anyMatch(other -> other.skill().id().equals(base) && !other.bAvailable())) {
            return null;
        }
        return new NextStep(p, "first", "Ответить на вопрос",
                base == null ? "Начни с одного понятия. Затем решение можно проверить на изменённом примере."
                        : "Базовый вопрос уже разобран. Теперь примени эти знания в следующей теме.", 6);
    }
}
