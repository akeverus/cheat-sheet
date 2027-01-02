package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.feature.learning.LearningService.Path;
import com.cheatsheet.quiz.persistence.LearningProgressRepository.Show;
import com.cheatsheet.quiz.persistence.LearningRepository.Exercise;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.cheatsheet.quiz.feature.learning.LearningService.WEEK;

public record LearningProgress(Ratio coverage, Ratio initial, Ratio repeat, Confidence confidence, Ratio afterMistake,
                               Practice immediate, Practice delayed, Ratio available, Ratio started,
                               Ratio completed, Ratio returned, Ratio missed, Ratio lateStarts,
                               Ratio lateAnswers, Ratio skippedA, Ratio unansweredA, List<SkillProgress> skills) {

    public record Ratio(long numerator, long denominator) {
        public String label() {
            return denominator == 0 ? "Пока нет данных" : numerator + "/" + denominator;
        }
    }

    public record Confidence(Ratio marked, Ratio confident, Ratio correctConfident, Ratio wrongConfident,
                             Ratio correctUnsure, Ratio wrongUnsure, Ratio unmarked) {
        static Confidence of(List<Show> answers) {
            var marked = answers.stream().filter(a -> a.confidence() != null).toList();
            var confident = marked.stream().filter(Show::confidence).toList();
            var unsure = marked.stream().filter(a -> !a.confidence()).toList();
            return new Confidence(new Ratio(marked.size(), answers.size()), new Ratio(confident.size(), marked.size()),
                    share(confident, Show::correct), share(confident, a -> !a.correct()),
                    share(unsure, Show::correct), share(unsure, a -> !a.correct()),
                    new Ratio(answers.size() - marked.size(), answers.size()));
        }
    }

    public record Practice(Ratio independent, Ratio assisted, Ratio hints, Ratio skipped, Ratio unfinished) {
        static Practice of(List<Exercise> starts) {
            var answers = starts.stream().filter(Exercise::finished).toList();
            return new Practice(share(answers.stream().filter(e -> e.hintedAt() == null).toList(), Exercise::correct),
                    share(answers.stream().filter(e -> e.hintedAt() != null).toList(), Exercise::correct),
                    share(starts, e -> e.hintedAt() != null), share(starts, e -> e.skippedAt() != null && !e.finished()),
                    share(starts, e -> !e.finished()));
        }
    }

    public record SkillProgress(String id, String name, String goal, int version, List<Step> steps, String repeat,
                                String startDelay, String answerDelay,
                                Ratio confidentErrors, Ratio unanswered, List<String> alternatives) {
        public boolean withoutActivity() {
            return steps.stream().allMatch(step -> step.state() == StepState.EMPTY);
        }
    }

    public enum StepState { EMPTY, OPEN, WAITING, CORRECT, WRONG }

    public record Step(String stage, String label, StepState state) {
        public boolean hasReview() {
            return ("B".equals(stage) || "C".equals(stage)) && (state == StepState.CORRECT || state == StepState.WRONG);
        }

        static Step graded(String stage, String label, boolean correct) {
            return new Step(stage, label, correct ? StepState.CORRECT : StepState.WRONG);
        }

        static Step practice(String stage, String label, Exercise exercise, StepState pending) {
            if (exercise == null) return new Step(stage, label, pending);
            return exercise.finished() ? graded(stage, label, exercise.correct()) : new Step(stage, label, StepState.OPEN);
        }
    }

    static LearningProgress calculate(List<Path> paths, List<Show> shows) {
        var bySkill = shows.stream().collect(Collectors.groupingBy(Show::skill));
        var histories = paths.stream().map(p -> History.of(p, bySkill.getOrDefault(p.skill().id(), List.of()))).toList();
        var allShows = histories.stream().flatMap(h -> h.shows().stream()).toList();
        var first = histories.stream().map(History::first).filter(Objects::nonNull).toList();
        var repeats = histories.stream().map(History::repeat).filter(Objects::nonNull).toList();
        var immediate = paths.stream().map(Path::b).filter(Objects::nonNull).toList();
        var afterMistake = histories.stream().filter(History::practisedAfterMistake).map(h -> h.path().b()).toList();
        var eligible = histories.stream().filter(h -> h.path().cAvailable()).toList();
        var mature = eligible.stream().filter(h -> h.path().now() >= h.deadline()).toList();
        var started = eligible.stream().filter(h -> h.delayed() != null).toList();
        var delayed = started.stream().map(History::delayed).toList();
        var completed = started.stream().filter(h -> h.delayed().finished()).toList();
        return new LearningProgress(new Ratio(first.size(), LearningCatalog.SKILLS.size()),
                share(first, Show::correct), share(repeats, Show::correct),
                Confidence.of(Stream.concat(first.stream(), repeats.stream()).toList()),
                share(afterMistake, Exercise::correct), Practice.of(immediate), Practice.of(delayed),
                new Ratio(eligible.size(), immediate.stream().filter(Exercise::finished).count()),
                new Ratio(started.size(), eligible.size()), new Ratio(completed.size(), started.size()),
                share(mature, h -> h.delayed() != null && h.delayed().startedAt() < h.deadline()),
                share(mature, h -> h.delayed() == null || h.delayed().startedAt() >= h.deadline()),
                share(started, h -> h.delayed().startedAt() >= h.deadline()),
                share(completed, h -> h.delayed().completedAt() >= h.deadline()),
                share(allShows, Show::skipped), share(allShows, a -> a.correct() == null),
                histories.stream().map(History::summary).toList());
    }

    private static <T> Ratio share(List<T> group, Predicate<T> condition) {
        return new Ratio(group.stream().filter(condition).count(), group.size());
    }

    private record History(Path path, List<Show> shows, Show first, Show repeat, Exercise delayed) {
        static History of(Path path, List<Show> practice) {
            var shows = new ArrayList<>(practice);
            var diagnostic = path.diagnostic();
            if (diagnostic != null && diagnostic.revisionId() == path.source().revisionId()) {
                shows.add(new Show(path.skill().id(), diagnostic.startedAt(), diagnostic.completedAt(),
                        diagnostic.correct(), diagnostic.confidence(),
                        diagnostic.finished() && diagnostic.choice() != null ? Integer.valueOf(diagnostic.choice()) : null,
                        !diagnostic.finished() && diagnostic.skippedAt() != null));
            }
            shows.sort(Comparator.comparingLong(Show::shownAt)
                    .thenComparing(Show::answeredAt, Comparator.nullsLast(Comparator.naturalOrder())));
            var first = shows.stream().filter(s -> s.correct() != null)
                    .min(Comparator.comparingLong(Show::answeredAt)).orElse(null);
            Show repeat = null;
            for (int i = 1; first != null && i < shows.size(); i++) {
                var current = shows.get(i);
                if (current.correct() != null && current != first && current.shownAt() >= first.answeredAt()
                        && current.shownAt() - shows.get(i - 1).shownAt() >= WEEK) {
                    repeat = current;
                    break;
                }
            }
            Exercise delayed = path.cAvailable() && path.c() != null
                    && path.c().startedAt() >= path.b().completedAt() + WEEK && path.c().startedAt() <= path.now()
                    ? path.c() : null;
            return new History(path, shows, first, repeat, delayed);
        }

        long deadline() {
            return path.b().completedAt() + 2 * WEEK;
        }

        boolean practisedAfterMistake() {
            var b = path.b();
            if (b == null || !b.finished() || b.hintedAt() != null) return false;
            return shows.stream().anyMatch(a -> Boolean.FALSE.equals(a.correct()) && a.answeredAt() <= b.startedAt());
        }

        SkillProgress summary() {
            var skill = path.skill();
            var answers = shows.stream().filter(s -> s.correct() != null).toList();
            var choices = answers.stream().map(Show::displayOrder).filter(Objects::nonNull)
                    .collect(Collectors.groupingBy(i -> i, TreeMap::new, Collectors.counting()));
            var alternatives = choices.entrySet().stream().map(e -> "№ " + (e.getKey() + 1) + " · "
                    + new Ratio(e.getValue(), answers.size()).label()).toList();
            return new SkillProgress(skill.id(), skill.name(), skill.goal(), skill.version(), steps(), answer(repeat),
                    delayed == null ? null : elapsed(delayed.startedAt()),
                    delayed == null || !delayed.finished() ? null : elapsed(delayed.completedAt()),
                    share(answers.stream().filter(a -> Boolean.TRUE.equals(a.confidence())).toList(), a -> !a.correct()),
                    share(shows, a -> a.correct() == null), alternatives);
        }

        private List<Step> steps() {
            var immediate = Step.practice("B", path.immediateStatus(), path.b(),
                    path.bAvailable() ? StepState.OPEN : StepState.EMPTY);
            var pending = path.cAvailable() ? StepState.OPEN
                    : path.dueDate() == null ? StepState.EMPTY : StepState.WAITING;
            String label = path.cAvailable() && delayed == null ? "Можно решать" : path.delayedStatus();
            return List.of(initialStep(), immediate, Step.practice("C", label, delayed, pending));
        }

        private Step initialStep() {
            if (first != null) return Step.graded("A", answer(first), first.correct());
            if (shows.isEmpty()) return new Step("A", "Пока нет данных", StepState.EMPTY);
            var last = shows.get(shows.size() - 1);
            return new Step("A", last.skipped() ? "Пропущено" : "Показан без ответа", StepState.OPEN);
        }

        private String elapsed(long at) {
            Duration d = Duration.ofSeconds(at - path.b().completedAt());
            return d.toHours() + " ч " + d.toMinutesPart() + " мин " + d.toSecondsPart() + " с";
        }

        private static String answer(Show show) {
            if (show == null) return "Пока нет данных";
            String confidence = show.confidence() == null ? "без отметки" : show.confidence() ? "уверенно" : "с сомнением";
            return (show.correct() ? "Верно" : "Ошибка") + ", " + confidence;
        }
    }
}
