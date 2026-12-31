package com.cheatsheet.quiz.feature.learning.diagram;

import java.util.List;

import static com.cheatsheet.quiz.feature.learning.diagram.IncidentDiagram.Step;

public record DiagramComparison(String guide, List<Run> runs, List<Integer> ticks, int elapsed) {

    public record Run(String label, String summary, List<Event> events, List<Band> bands, List<Marker> markers) {
        private Run(String label, String summary, List<Event> events) {
            this(label, summary, events, List.of(), List.of());
        }
    }

    public record Event(String action, String value) {}
    public record Band(int start, int end, int lane, String kind) {
        public int durationAt(int elapsed) {
            return Math.max(0, Math.min(end, elapsed) - start);
        }
    }
    public record Marker(int time, String kind) {}

    static DiagramComparison at(String id, int step, IncidentDiagram original, IncidentDiagram modified) {
        var first = original.steps().get(step - 1);
        var second = modified.steps().get(step - 1);
        var a = original.baseline();
        var b = modified.alternative();
        return switch (id) {
            case "kafka" -> new DiagramComparison(
                    "Числа показывают сохранённую позицию группы, L1 и L2 обозначают ответы API.",
                    List.of(kafka(a, first, "L2"), kafka(b, second, "L1")), List.of(), 0);
            case "redis" -> new DiagramComparison(
                    "Под SET и DEL видно состояние ключа сразу после команды. Знак ∅ означает, что ключа нет.",
                    List.of(redis(a, first, false), redis(b, second, true)), List.of(), 0);
            case "transactions" -> new DiagramComparison(
                    "W меняет строку. R читает её на шагах 3 и 5. Под БД видно зафиксированное число мест.",
                    List.of(transactions(a, first, "37"), transactions(b, second, "42")), List.of(), 0);
            case "replication" -> new DiagramComparison(
                    "Круг отмечает применение COMMIT. От него тянется полоса новой цены. Вертикальная черта отмечает чтение в 50 мс.",
                    List.of(replication(a, first, 180), replication(b, second, 30)),
                    List.of(0, 90, 180), List.of(0, 10, 30, 50, 180).get(step - 1));
            case "jdbc" -> new DiagramComparison(
                    "Сверху два занятых соединения. Ниже два вызова аудита. Штриховка показывает ожидание, сплошная полоса показывает SQL.",
                    List.of(jdbc(a, first, false, step), jdbc(b, second, true, step)),
                    List.of(0, 300, 600), List.of(0, 0, 100, 200, 500, 600).get(step - 1));
            default -> throw new IllegalArgumentException("Нет схемы для " + id);
        };
    }

    private static Run kafka(String label, Step current, String retry) {
        return new Run(label, String.join(" · ", current.states()), List.of(
                new Event("Чтение", "80"), new Event("POST", "L1"), new Event("Сбой", "80"),
                new Event("Чтение", "80"), new Event("POST", retry), new Event("commit", "81")));
    }

    private static Run redis(String label, Step current, boolean deleteFirst) {
        var set = new Event("SET", "12");
        var delete = new Event("DEL", "∅");
        return new Run(label, "Redis · " + current.states().get(1), List.of(
                new Event("Копия", "12"), new Event("БД", "16"),
                deleteFirst ? delete : set, deleteFirst ? set : delete,
                new Event("GET", deleteFirst ? "12" : "nil")));
    }

    private static Run transactions(String label, Step current, String secondRead) {
        return new Run(label, "База · " + current.states().get(1) + " / R · " + current.states().get(2), List.of(
                new Event("БД", "42"), new Event("W", "37"), new Event("R", "42"),
                new Event("БД", "37"), new Event("R", secondRead)));
    }

    private static Run replication(String label, Step current, int replay) {
        var response = current.states().get(2);
        var reading = response.equals("Нет ответа") ? "Чтения ещё не было" : "Ответ в 50 мс · " + response;
        return new Run(label, "На R · " + current.states().get(1) + " / " + reading, List.of(),
                List.of(new Band(replay, 180, 1, "visible")),
                List.of(new Marker(replay, "replay"), new Marker(50, "read")));
    }

    private static Run jdbc(String label, Step current, boolean extra, int step) {
        var held = new Band(0, 600, 0, "held");
        var bands = extra
                ? List.of(held, new Band(0, 100, 1, "sql"), new Band(0, 100, 2, "wait"), new Band(100, 200, 2, "sql"))
                : List.of(held, new Band(0, 500, 1, "wait"), new Band(0, 500, 2, "wait"));
        var summary = switch (step) {
            case 1, 2 -> current.states().get(2);
            case 3 -> extra ? "SQL 0–100 мс · второй ждал 100 мс" : "Оба ждут 100 мс";
            case 4 -> extra ? "SQL 0–100 и 100–200 мс" : "Оба ждут 200 мс";
            default -> extra ? "SQL 0–100 и 100–200 мс" : "Два таймаута по 500 мс · без SQL";
        };
        return new Run(label, summary, List.of(), bands, List.of(new Marker(500, "limit")));
    }

    public String position(int time) {
        return (100.0 * time / ticks.get(ticks.size() - 1)) + "%";
    }
}
