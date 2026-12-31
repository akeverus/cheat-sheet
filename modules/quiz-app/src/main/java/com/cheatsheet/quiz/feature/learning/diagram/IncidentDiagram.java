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
            case "redis" -> redis(changed);
            case "transactions" -> transactions(changed);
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
                                "В партиции 2 топика dispatch доступна одна запись с offset 80. Группа labels начинает с сохранённой позиции 80. Автофиксация выключена.",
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
                                "A и B удерживают по одному соединению до 600 мс, даже если аудит завершится с ошибкой. Других клиентов нет. Для наглядности SQL аудита занимает 100 мс, выдача, COMMIT и возврат мгновенны.",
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
                                        : "У обоих вызовов уже по 200 мс ожидания. Выполнение SQL по-прежнему не началось.",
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

    private static IncidentDiagram redis(boolean deleteFirst) {
        var set = new Step("Читатель отправляет SET",
                "Читатель сохраняет в Redis свою копию лимита. Безусловный SET quota:team 12 создаёт ключ, даже если его уже удаляли.",
                LEFT_TO_MIDDLE, "SET 12", "Копия 12", "12", "Лимит 16");
        var delete = new Step(deleteFirst ? "DEL не находит ключ" : "DEL удаляет ключ",
                deleteFirst
                        ? "Редактор отправляет DEL quota:team. Ключа пока нет, Redis возвращает 0. У читателя по-прежнему есть копия лимита."
                        : "Редактор отправляет DEL quota:team. Redis удаляет сохранённую копию и возвращает 1.",
                RIGHT_TO_MIDDLE, "DEL", "Копия 12", "Нет ключа", "Лимит 16");
        return new IncidentDiagram("Redis и запоздалая запись", "Какой лимит вернёт GET после обновления в базе?",
                "В каком порядке Redis выполнит команды?", "SET, затем DEL", "DEL, затем SET",
                List.of(new Actor("Читатель", "client"), new Actor("Redis", "cache"), new Actor("Редактор", "worker")),
                List.of(
                        new Step("Читатель получает старый лимит",
                                "Ключа quota:team нет. После промаха читатель берёт из базы лимит 12 и откладывает запись в кэш. В примере один сервер Redis, без вытеснения и других операций.",
                                LEFT, "Копия 12", "Копия 12", "Нет ключа", "Лимит 12"),
                        new Step("Редактор фиксирует лимит 16",
                                "Новая версия уже в базе. Читатель не перечитывает данные. Редактор собирается удалить ключ, а читатель записать свою копию.",
                                RIGHT, "COMMIT", "Копия 12", "Нет ключа", "Лимит 16"),
                        deleteFirst ? delete : set,
                        deleteFirst ? set : delete,
                        new Step(deleteFirst ? "GET возвращает старый лимит 12" : "GET возвращает nil",
                                deleteFirst
                                        ? "После DEL читатель заново создал ключ. Удаление действует только в момент команды. Чтобы отсечь поздний SET, можно атомарно сверять версию с отдельно сохранённой границей."
                                        : "После SET редактор удалил ключ. При промахе приложение может запросить в базе лимит 16. Сам GET к базе не обращается.",
                                MIDDLE_TO_LEFT, "GET", deleteFirst ? "Ответ 12" : "Ответ nil",
                                deleteFirst ? "12" : "Нет ключа", "Лимит 16")));
    }

    private static IncidentDiagram transactions(boolean repeatableRead) {
        var second = repeatableRead ? "42" : "37";
        return new IncidentDiagram("Два чтения в PostgreSQL", "Сколько свободных мест покажет повторный SELECT?",
                "Какой уровень изоляции у читателя R?", "READ COMMITTED", "REPEATABLE READ",
                List.of(new Actor("Сеанс W", "worker"), new Actor("В базе", "db"), new Actor("Сеанс R", "client")),
                List.of(
                        new Step("Два сеанса начинают транзакции",
                                "В базе зафиксировано 42 свободных места. Сеанс W меняет строку, а R дважды читает её обычным SELECT без блокировки. Других изменений нет.",
                                MIDDLE, "BEGIN", "Начало", "42", "Нет чтений"),
                        new Step("W резервирует пять мест",
                                "UPDATE установил остаток 37. Сеанс W уже видит собственную правку. В центре схемы показано последнее зафиксированное значение.",
                                LEFT_TO_MIDDLE, "UPDATE", "Видит 37", "42", "Нет чтений"),
                        new Step("Первый SELECT возвращает 42",
                                "R получает первый снимок данных. Транзакция W ещё открыта, поэтому снимок содержит прежнюю версию строки.",
                                MIDDLE_TO_RIGHT, "SELECT", "Видит 37", "42", "42"),
                        new Step("W подтверждает бронь",
                                "COMMIT завершён. Теперь новый снимок включит остаток 37. Ответ первого SELECT уже получен и остаётся прежним.",
                                LEFT_TO_MIDDLE, "COMMIT", "Готово", "37", "42"),
                        new Step("Второй SELECT возвращает " + second,
                                repeatableRead
                                        ? "В той же транзакции REPEATABLE READ сеанс R повторно использует снимок первого SELECT. Фиксация W в него не попала."
                                        : "При READ COMMITTED каждый обычный SELECT получает свой снимок. Вторая команда началась после COMMIT сеанса W и видит оставшиеся 37 мест.",
                                MIDDLE_TO_RIGHT, "SELECT", "Готово", "37", "42 → " + second)));
    }
}
