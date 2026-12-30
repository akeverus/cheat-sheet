package com.cheatsheet.quiz.feature.learning.incident;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record Investigation(String token, Integer hypothesis, List<Integer> observations, Integer forecast,
                            Integer decision, boolean changed) implements Serializable {

    static Investigation start() {
        return new Investigation(nextToken(), null, List.of(), null, null, false);
    }

    private static String nextToken() {
        return UUID.randomUUID().toString();
    }

    public int step() {
        if (hypothesis == null) return 1;
        if (observations.isEmpty()) return 2;
        if (forecast == null) return 3;
        if (decision == null) return 4;
        return 5;
    }

    public String label() {
        return switch (step()) {
            case 1 -> "Гипотеза";
            case 2 -> "Наблюдения";
            case 3 -> "Прогноз";
            case 4 -> "Решение";
            default -> "Разбор";
        };
    }

    Investigation advance(Incident incident, String action, Integer choice) {
        if ("restart".equals(action)) return start();
        if ("change".equals(action) && decision != null) {
            return new Investigation(nextToken(), hypothesis, observations, forecast, decision, !changed);
        }
        if (choice == null || choice < 0) return this;
        if ("hypothesis".equals(action) && hypothesis == null && choice < incident.hypotheses().size()) {
            return new Investigation(nextToken(), choice, observations, null, null, false);
        }
        if ("observe".equals(action) && hypothesis != null && forecast == null
                && choice < incident.observations().size() && !observations.contains(choice)) {
            var selected = new ArrayList<>(observations);
            selected.add(0, choice);
            return new Investigation(nextToken(), hypothesis, List.copyOf(selected), null, null, false);
        }
        if ("forecast".equals(action) && step() == 3 && choice < incident.forecast().options().size()) {
            return new Investigation(nextToken(), hypothesis, observations, choice, null, false);
        }
        if ("decide".equals(action) && step() == 4 && choice < incident.decision().options().size()) {
            return new Investigation(nextToken(), hypothesis, observations, forecast, choice, false);
        }
        return this;
    }
}
