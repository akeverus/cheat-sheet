package com.cheatsheet.quiz.feature.learning.diagram;

import java.util.List;

import static com.cheatsheet.quiz.feature.learning.diagram.IncidentDiagram.Signal.*;

public record IncidentDiagram(String title, String question, String condition, String baseline, String alternative,
                              List<Actor> actors, List<Step> steps) {

    public record Actor(String name, String icon) {}

    public enum Signal {
        LEFT_TO_MIDDLE, MIDDLE_TO_LEFT, MIDDLE_TO_RIGHT, RIGHT_TO_MIDDLE, LEFT, MIDDLE, RIGHT
    }

    public record Step(String title, String explanation, Signal signal, String event, List<String> states) {
        private Step(String title, String explanation, Signal signal, String event, String left, String middle, String right) {
            this(title, explanation, signal, event, List.of(left, middle, right));
        }
    }

    static IncidentDiagram forIncident(String id, boolean changed) {
        return switch (id) {
            case "kafka" -> kafka(changed);
            case "jdbc" -> jdbc(changed);
            case "replication" -> replication(changed);
            default -> null;
        };
    }

    private static IncidentDiagram kafka(boolean deduplicate) {
        var labels = deduplicate ? "L1" : "L1 + L2";
        return new IncidentDiagram("Kafka и этикетки", "Сколько этикеток получит заказ S17 после сбоя?",
                "Как перевозчик использует ключ S17?", "Пишет в журнал", "Исключает дубли",
                List.of(new Actor("Kafka", "log"), new Actor("Сервис", "worker"), new Actor("API", "tag")),
                List.of(
                        new Step("Сервис читает запись 80",
                                "В партиции 2 топика dispatch одна запись. Группа labels начинает с сохранённой позиции 80. Автофиксация выключена.",
                                LEFT_TO_MIDDLE, "offset 80", "Позиция 80", "0 POST", "Нет этикеток"),
                        new Step("Перевозчик создаёт L1",
                                "Сервис отправляет POST /labels с ключом S17. API возвращает L1. Ответ перевозчика сам по себе не меняет позицию группы.",
                                MIDDLE_TO_RIGHT, "POST S17", "Позиция 80", "1 POST", "L1"),
                        new Step("Процесс падает до фиксации",
                                "Ответ уже получен, но процесс не успел отправить commit. Этикетка L1 останется у перевозчика.",
                                MIDDLE, "Сбой", "Позиция 80", "Сбой", "L1"),
                        new Step("Другой процесс снова читает 80",
                                "Новый потребитель той же группы возобновляет чтение с 80. Kafka не знает, что API уже выполнил запрос.",
                                LEFT_TO_MIDDLE, "offset 80", "Позиция 80", "1 POST", "L1"),
                        new Step(deduplicate ? "Повтор возвращает L1" : "Повтор создаёт L2",
                                deduplicate
                                        ? "Тело и ключ прежние. Перевозчик атомарно связывает создание этикетки с ключом и хранит результат дольше всех повторов. Второй POST возвращает L1."
                                        : "Тело и ключ прежние. Перевозчик лишь записывает ключ в журнал, поэтому второй POST создаёт ещё одну этикетку.",
                                MIDDLE_TO_RIGHT, "POST S17", "Позиция 80", "2 POST", labels),
                        new Step("Группа фиксирует позицию 81",
                                deduplicate
                                        ? "Сервис успешно зафиксировал следующую позицию. Было два чтения и два POST. Единственную этикетку обеспечила проверка ключа у перевозчика."
                                        : "Сервис успешно зафиксировал следующую позицию. Это не отменяет L2. Измени обработку ключа и сравни число этикеток при тех же двух POST.",
                                MIDDLE_TO_LEFT, "commit 81", "Позиция 81", "2 POST", labels)));
    }

    private static IncidentDiagram jdbc(boolean extraConnection) {
        var held = extraConnection ? "Занято 2/3" : "Занято 2/2";
        return new IncidentDiagram("JDBC и очередь в пуле", "Успеют ли оба вызова аудита получить соединение за 500 мс?",
                "Сколько соединений в прогретом HikariCP?", "2 соединения", "3 соединения",
                List.of(new Actor("A и B", "worker"), new Actor("Пул", "pool"), new Actor("Аудит", "book")),
                List.of(
                        new Step("Две внешние транзакции уже идут",
                                "A и B удерживают по одному соединению до 600 мс, даже если аудит завершится с ошибкой. Других клиентов нет.",
                                MIDDLE_TO_LEFT, "2 выданы", "Удерживают", held, "Не начат"),
                        new Step("0 мс. Оба вызова запрашивают соединение",
                                "Через прокси Spring каждый вызов REQUIRES_NEW запрашивает отдельное соединение из того же пула. "
                                        + (extraConnection
                                        ? "Третье получает один из вызовов, порядок не задан. Второй ждёт."
                                        : "Свободных нет. Оба ждут, внутренний SQL ещё не начался."),
                                extraConnection ? MIDDLE_TO_RIGHT : RIGHT_TO_MIDDLE, extraConnection ? "Выдача" : "Запрос",
                                "Удерживают", extraConnection ? "Занято 3/3" : held, extraConnection ? "Ждёт 1" : "Ждут 2"),
                        new Step("100 мс. " + (extraConnection ? "Соединение переходит ко второму вызову" : "Очередь не движется"),
                                extraConnection
                                        ? "Первый аудит за 100 мс фиксирует запись и возвращает соединение. Пул сразу выдаёт его второму вызову."
                                        : "Аудит занял бы 100 мс после выдачи. Пока все соединения у внешних транзакций, этот отсчёт не начался.",
                                extraConnection ? MIDDLE_TO_RIGHT : RIGHT, extraConnection ? "Выдача" : "Ждут",
                                "Удерживают", extraConnection ? "Занято 3/3" : held, extraConnection ? "Готов 1/2" : "Ждут 2"),
                        new Step("200 мс. " + (extraConnection ? "Оба аудита завершены" : "Оба вызова ещё ждут"),
                                extraConnection
                                        ? "Второй аудит тоже фиксирует запись и возвращает третье соединение. Оба вызова получили его до истечения лимита."
                                        : "Прошло бы достаточно времени для двух записей подряд. Но пул так и не смог выдать соединение даже для первой.",
                                extraConnection ? RIGHT_TO_MIDDLE : RIGHT, extraConnection ? "Возврат" : "Ждут",
                                "Удерживают", held, extraConnection ? "Готовы 2/2" : "Ждут 2"),
                        new Step("500 мс. " + (extraConnection ? "В очереди никого" : "Оба вызова получают таймаут"),
                                extraConnection
                                        ? "Второй вызов ждал только 100 мс. connectionTimeout ограничивает ожидание выдачи соединения."
                                        : "Истёк connectionTimeout. Оба вызова завершились ошибкой получения соединения. Внутренний SQL не выполнялся.",
                                RIGHT, extraConnection ? "Готово" : "Таймаут",
                                "Удерживают", held, extraConnection ? "Готовы 2/2" : "2 ошибки"),
                        new Step("600 мс. A и B возвращают соединения",
                                extraConnection
                                        ? "При двух внешних транзакциях и аудите по 100 мс хватило одного дополнительного соединения. При другой нагрузке проверь время ожидания заново."
                                        : "Оба соединения освободились слишком поздно. Повторов нет. Добавь одно соединение и проследи, как им воспользуются оба вызова.",
                                LEFT_TO_MIDDLE, "Возврат", "Вернули", extraConnection ? "Занято 0/3" : "Занято 0/2",
                                extraConnection ? "Готовы 2/2" : "2 ошибки")));
    }

    private static IncidentDiagram replication(boolean earlyReplay) {
        var observed = earlyReplay ? "850" : "900";
        return new IncidentDiagram("Цена на реплике", "Какую цену увидит клиент через 50 мс после обновления?",
                "Когда реплика R применит COMMIT?", "Применение в 180 мс", "Применение в 30 мс",
                List.of(new Actor("Primary", "db"), new Actor("Реплика R", "db"), new Actor("Клиент", "client")),
                List.of(
                        new Step("0 мс. Primary подтверждает COMMIT",
                                "Клиент изменил цену с 900 на 850. В PostgreSQL настроена асинхронная физическая репликация. На R пока видна прежняя цена.",
                                LEFT, "COMMIT", "850", "900", "Нет ответа"),
                        new Step("10 мс. Запись дошла до R",
                                "Реплика получила запись COMMIT в журнале WAL. Чтобы новая цена стала видна запросам, R ещё должна применить эту запись.",
                                LEFT_TO_MIDDLE, "WAL", "850", "900", "Нет ответа"),
                        new Step("30 мс. " + (earlyReplay ? "R применила COMMIT" : "R ещё не применила COMMIT"),
                                earlyReplay
                                        ? "Применение завершилось до чтения. Новый снимок на R уже покажет цену 850."
                                        : "Полученная запись ждёт применения. Для нового снимка на R последняя видимая цена всё ещё 900.",
                                MIDDLE, earlyReplay ? "Применено" : "Ожидание", "850", observed, "Нет ответа"),
                        new Step("50 мс. SELECT возвращает " + observed,
                                "Тот же клиент читает с R в новом снимке READ COMMITTED. "
                                        + (earlyReplay ? "R уже применила изменение. Клиент видит свою запись."
                                        : "R ещё не применила изменение. Даже без кэша клиент получает старую цену."),
                                MIDDLE_TO_RIGHT, observed, "850", observed, observed),
                        new Step("180 мс. " + (earlyReplay ? "Цена по-прежнему 850" : "R догоняет primary"),
                                (earlyReplay
                                        ? "Раннее применение помогло в этом случае. При большем отставании такой же SELECT может вернуть старую цену."
                                        : "Теперь на R видна цена 850. Отправленный ранее ответ 900 уже не изменится.")
                                        + " Чтобы гарантировать чтение своей записи, направь этот SELECT на доступный primary с новым снимком.",
                                MIDDLE, earlyReplay ? "Без смены" : "Применено", "850", "850", observed)));
    }
}
