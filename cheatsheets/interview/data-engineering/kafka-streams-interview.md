---
title: "Вопросы на собеседовании: Kafka Streams"
description: "Kafka Streams: stream processing library поверх Kafka, KStream/KTable/GlobalKTable, joins, windows, state stores (RocksDB), exactly-once, interactive queries, ksqlDB, отличие от Flink"
tags:
  - interview
  - data-engineering
  - kafka-streams-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Kafka Streams"
  - "Kafka Streams interview"
  - "Kafka Streams собеседование"
prerequisites:
  - "[[kafka]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Kafka Streams`

Kafka Streams встраивается в JVM-приложение для потоковой обработки данных Kafka. Топология исполняется в процессах приложения. Брокеры обслуживают топики, координацию группы и транзакции. Примеры DSL и конфигурации ниже рассчитаны на Kafka Streams 3.6.2 и JDK 17. Версии других инструментов указаны там, где они влияют на сравнение.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Kafka Streams 3.6](https://kafka.apache.org/36/streams/)
- [Kafka Streams Tutorials — Confluent](https://developer.confluent.io/learn-kafka/kafka-streams/get-started/)
- [Kafka Streams Examples GitHub](https://github.com/confluentinc/kafka-streams-examples)
- [Kafka Streams — Baeldung](https://www.baeldung.com/java-kafka-streams)
- [ksqlDB](https://ksqldb.io/)
- [Designing Event-Driven Systems (book)](https://www.confluent.io/designing-event-driven-systems/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Kafka Streams?](#q1--что-такое-kafka-streams)
- [Q2. (!) Чем Kafka Streams отличается от Spark/Flink?](#q2--чем-kafka-streams-отличается-от-sparkflink)
- [Q3. (!) Application как отдельный процесс — почему?](#q3--application-как-отдельный-процесс--почему)

**Топология**
- [Q4. (!) Что такое topology в Kafka Streams?](#q4--что-такое-topology-в-kafka-streams)
- [Q5. (!) Чем Streams DSL отличается от Processor API?](#q5--чем-streams-dsl-отличается-от-processor-api)

**KStream, KTable, GlobalKTable**
- [Q6. (!) Чем KStream отличается от KTable?](#q6--чем-kstream-отличается-от-ktable)
- [Q7. (!) GlobalKTable — когда использовать?](#q7--globalktable--когда-использовать)
- [Q8. (!) Конвертации KStream ↔ KTable?](#q8--конвертации-kstream--ktable)

**Операции**
- [Q9. (!) Операции преобразования потока: `map`, `filter`, `flatMap`, `branch`?](#q9--операции-преобразования-потока-map-filter-flatmap-branch)
- [Q10. (!) Чем `groupByKey` отличается от `groupBy`?](#q10--чем-groupbykey-отличается-от-groupby)
- [Q11. (!) Чем различаются `aggregate`, `reduce` и `count`?](#q11--чем-различаются-aggregate-reduce-и-count)
- [Q12. (!) Joins — типы и семантика?](#q12--joins--типы-и-семантика)

**Windows**
- [Q13. (!) Окна Tumbling, Hopping и Session — в чём разница?](#q13--окна-tumbling-hopping-и-session--в-чём-разница)
- [Q14. Что такое Sliding windows?](#q14-что-такое-sliding-windows)
- [Q15. (!) Grace period для late events?](#q15--grace-period-для-late-events)

**State**
- [Q16. (!) Что такое state store?](#q16--что-такое-state-store)
- [Q17. RocksDB как state backend?](#q17-rocksdb-как-state-backend)
- [Q18. (!) Changelog topic — для чего?](#q18--changelog-topic--для-чего)
- [Q19. (!) Что такое Interactive Queries?](#q19--что-такое-interactive-queries)

**Time semantics**
- [Q20. (!) Чем event time отличается от processing time?](#q20--чем-event-time-отличается-от-processing-time)
- [Q21. Зачем нужен `TimestampExtractor`?](#q21-зачем-нужен-timestampextractor)

**Exactly-once и fault tolerance**
- [Q22. (!) Exactly-once семантика в Kafka Streams?](#q22--exactly-once-семантика-в-kafka-streams)
- [Q23. Зачем нужны Standby replicas?](#q23-зачем-нужны-standby-replicas)
- [Q24. (!) Что происходит при сбое instance?](#q24--что-происходит-при-сбое-instance)

**ksqlDB**
- [Q25. (!) Что такое ksqlDB?](#q25--что-такое-ksqldb)

**Сравнения и применение**
- [Q26. (!) Kafka Streams vs Flink — когда что?](#q26--kafka-streams-vs-flink--когда-что)
- [Q27. (!) Где Kafka Streams в production?](#q27--где-kafka-streams-в-production)
- [Q28. Какие минусы Kafka Streams?](#q28-какие-минусы-kafka-streams)

## Q1. (!) Что такое Kafka Streams?

```text
Нужно запустить JVM-сервис: читать orders из Kafka, держать счётчик заказов по клиенту и
публиковать totals обратно в Kafka. Сервис должен переживать замену pod. Что даёт Kafka Streams
и где выполняется обработка?
```

Kafka Streams входит в Apache Kafka с версии 0.10. Приложение включает библиотеку как зависимость, запускает топологию в собственном JVM-процессе и подключается к брокерам. Отдельный планировщик вычислений для этой топологии не требуется.

В примере процесс читает `orders`, обновляет локальный state store и публикует результат в `totals`. При включённом журналировании store Kafka хранит изменения в changelog. Другая задача может восстановить по нему локальное состояние. Kafka также хранит offsets и участвует в координации задач.

Для атомарной фиксации offsets, изменений changelog и выходных записей нужна настройка `processing.guarantee=exactly_once_v2` и поддержка транзакций брокером. Подробнее в Q22. Типичные сценарии включают агрегации, обогащение событий и расчёт сигналов риска. [Базовые понятия Kafka Streams](https://kafka.apache.org/36/streams/core-concepts/).

## Q2. (!) Чем Kafka Streams отличается от Spark/Flink?

```text
Команда A обрабатывает Kafka → Kafka в JVM-сервисе, которым владеет одна команда. Команда B
хочет общий runtime для отдельных заданий, в том числе чтение файлов и запись через внешние
коннекторы. Сравните модель развёртывания и восстановления.
```

Kafka Streams работает внутри поставляемого командой JVM-приложения. Библиотека распределяет задачи между процессами одного приложения и использует Kafka для входа, выхода, offsets и восстановления журналируемого состояния. Для файлов или БД обычно добавляют отдельный коннектор либо сервис перед входным топиком или после выходного.

| Критерий | Kafka Streams | Spark Structured Streaming / Flink |
|---|---|---|
| Исполнение | JVM-процессы приложения | Runtime заданий, например Spark driver и executors или Flink JobManager и TaskManagers |
| Источники и приёмники | Kafka в топологии | Зависит от доступных коннекторов, включая Kafka, файлы и внешние системы |
| Параллелизм | Задачи топологии, граница задаётся её партициями | Параллелизм операторов и выделенные ресурсы |
| Восстановление | Kafka offsets и локальное состояние с changelog при включённом журналировании | Checkpoints и состояние движка, с учётом контракта источника и sink |

Для A библиотека вписывается в существующий деплой. Для B платформа заданий и коннекторы соответствуют требованиям. В production оба подхода требуют наблюдения за lag, временем восстановления и ресурсами. Локальный режим Spark или Flink для разработки возможен. [Архитектура Kafka Streams](https://kafka.apache.org/36/streams/architecture/), [Spark Structured Streaming 4.0.1](https://spark.apache.org/docs/4.0.1/streaming/index.html), [Архитектура Flink 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/flink-architecture/).

## Q3. (!) Application как отдельный процесс — почему?

```text
Kafka Streams 3.6.2. Три JVM-процесса запускают одну топологию, у всех один application.id. У
единственного входного топика шесть партиций. Один процесс аварийно завершается, брокеры и два
других процесса доступны. Кто координирует работу?
```

```mermaid
flowchart LR
    KA[Kafka cluster]
    A[Streams pod A]
    B[Streams pod B]
    C[Streams pod C]
    KA --- A
    KA --- B
    KA --- C
```

У каждого процесса есть экземпляр `KafkaStreams` и собственные потоки обработки. Их связывает одинаковый `application.id`, который, среди прочего, служит идентификатором consumer group и префиксом внутренних топиков.

В Kafka Streams 3.6.2 координатор группы Kafka участвует в обнаружении изменений состава группы. Streams использует протокол группы и распределение своих tasks с учётом топологии и состояния. У одного входного топика с шестью партициями в одной под-топологии до шести активных задач. Живые процессы могут принять задачи потерянного процесса. Если у задачи был журналируемый store, обработка на новом владельце начнётся после его восстановления.

Дополнительные pod делят задачи между собой. При шести активных задачах седьмой процесс не добавит седьмую активную задачу в этой под-топологии. [Модель задач и отказоустойчивость](https://kafka.apache.org/36/streams/architecture/).

## Q4. (!) Что такое topology в Kafka Streams?

```text
Вход input-topic: (a, "kafka"), (b, null). Нужно отфильтровать null, перевести оставшиеся
значения в верхний регистр и записать их в output-topic. Что описывает topology и пригодится ли
она, чтобы проверить связи между этими шагами?
```

Топология описывает граф процессоров: источник из топика, узлы обработки и приёмник записей. Узлы строятся до запуска, а при обработке данные проходят по их связям. В примере на выходе появится `(a, "KAFKA")`. Запись с ключом `b` остановит фильтр.

```java
StreamsBuilder builder = new StreamsBuilder();
builder.stream("input-topic", Consumed.with(Serdes.String(), Serdes.String()))
    .filter((key, value) -> value != null)
    .mapValues(value -> value.toUpperCase(Locale.ROOT))
    .to("output-topic", Produced.with(Serdes.String(), Serdes.String()));

Topology topology = builder.build();
System.out.println(topology.describe());
KafkaStreams streams = new KafkaStreams(topology, config);
streams.start();
```

Для запуска `config` задаёт как минимум `application.id` и `bootstrap.servers`. `describe()` показывает узлы и связи между ними, включая источники и sinks внутренних repartition-топиков, если они есть. Число экземпляров узла при исполнении зависит от задач, поэтому описание графа не подменяет диагностику assignment. [Модель топологии](https://kafka.apache.org/36/streams/architecture/).

## Q5. (!) Чем Streams DSL отличается от Processor API?

```text
Kafka Streams 3.6.2. Сервис считает сумму заказов за пять минут. В отдельной ветке он должен по
часам JVM проверять локальное состояние даже при отсутствии новых входных записей и решать,
какие записи передавать дальше. Сравните два уровня API.
```

DSL предоставляет готовые преобразования и stateful-операции. У оконной агрегации библиотека организует store, сериализацию состояния по заданным Serdes и необходимые внутренние шаги. `orders` в примере имеет тип `KStream<String, Order>`, где `amount()` возвращает сумму в минимальных денежных единицах.

```java
KTable<Windowed<String>, Long> totals = orders
    .groupByKey(Grouped.with(Serdes.String(), orderSerde))
    .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofMinutes(5)))
    .aggregate(() -> 0L, (key, order, sum) -> sum + order.amount(),
        Materialized.<String, Long, WindowStore<Bytes, byte[]>>as("totals-store")
            .withKeySerde(Serdes.String())
            .withValueSerde(Serdes.Long()));
```

В Processor API разработчик задаёт методы обработки, доступ к подключённым stores, forwarding и расписание через `ProcessorContext`. Например, в `init()` можно получить подключённый `KeyValueStore` через `context.getStateStore("my-store")` и зарегистрировать периодическую проверку через `context.schedule(interval, PunctuationType.WALL_CLOCK_TIME, callback)`. Это best-effort вызов на потоке обработки. Пауза JVM или занятый stream thread могут задержать вызов. Планировщик не обязан отрабатывать каждый пропущенный тик. `STREAM_TIME` продвигается при обработке записей.

Можно начать с DSL и вставить `process()` с современным `org.apache.kafka.streams.processor.api.Processor` там, где нужны эти возможности. [DSL](https://kafka.apache.org/36/streams/developer-guide/dsl-api/), [Processor API](https://kafka.apache.org/36/streams/developer-guide/processor-api/).

## Q6. (!) Чем KStream отличается от KTable?

```text
Один и тот же набор записей читают как KStream и как обычную KTable. В одной партиции по
порядку offset идут (alice, 10), (bob, 20), (alice, 30), (bob, null). Какие записи и какое
текущее состояние представляют эти модели?
```

В `KStream` повтор ключа сам по себе не заменяет раннюю запись. В условии три записи с числом и ещё запись с `null` доступны downstream-операции. Конкретная операция может отфильтровать `null` по своему контракту.

Для обычной `KTable` те же записи означают установки значений, затем удаление `bob` по tombstone. После всех четырёх записей остаётся `{alice: 30}`. Для обычного источника таблицы важен порядок обработки. Версионированные stores могут менять семантику при обновлениях с запоздавшими timestamp.

Поток подходит для заказов, кликов и иных отдельных фактов. Таблица подходит для профилей, цен и остатков, когда нужно представлять текущее значение по ключу. [Stream-table duality](https://kafka.apache.org/36/streams/core-concepts/).

## Q7. (!) GlobalKTable — когда использовать?

```text
Три инстанса обогащают orders, где ключ orderId, а userId лежит в значении. У orders шесть
партиций, у users две. Справочник мал и помещается целиком на каждом инстансе. Как выполнить
локальный lookup по userId без смены ключа потока?
```

У обычной `KTable` состояние распределено по задачам. У `GlobalKTable` каждый экземпляр загружает все партиции исходного топика таблицы и поддерживает свою полную локальную копию. Исходный топик при этом остаётся партиционированным.

```java
GlobalKTable<String, User> users = builder.globalTable(
    "users", Consumed.with(Serdes.String(), userSerde)
);
KStream<String, EnrichedOrder> enriched = orders.join(
    users,
    (orderId, order) -> order.userId(),
    (order, user) -> enrich(order, user)
);
```

`orderId` остаётся ключом результата. Селектор даёт ключ lookup `userId`, и число партиций двух топиков может различаться. При `join` заказ без найденного пользователя результата не даёт. `leftJoin` позволяет обработать отсутствие пользователя в `ValueJoiner`.

Обновления таблицы идут отдельно от обработки заказов. Событие из `users` само не порождает новое обогащение старых заказов, а две локальные копии могут применить одно обновление в разные моменты. Если pod A уже получил новую запись для U2, а pod B ещё применяет предыдущие записи справочника, новые заказы для U2 могут получить на A и B разные данные. За отсутствие co-partitioning платим диском, сетевым трафиком и временем начальной загрузки на каждом инстансе. [GlobalKTable и join](https://kafka.apache.org/36/streams/developer-guide/dsl-api/#kstream-globalktable-join).

## Q8. (!) Конвертации KStream ↔ KTable?

```text
На входе KStream<String, Long> с сохранённым ключом. В порядке обработки идут (a, 10), (a, 30),
(a, null). Нужны таблица числа записей, таблица текущего значения с удалением по null и поток
обновлений таблицы. Как собрать эти представления?
```

Агрегация и интерпретация потока как changelog дают разные таблицы:

```java
KTable<String, Long> counts = events
    .groupByKey(Grouped.with(Serdes.String(), Serdes.Long()))
    .count();

KTable<String, Long> current = events.toTable();
KStream<String, Long> changes = current.toStream();
```

`count()` даёт итоговое число `2` для `a`, поскольку запись с `null` пропускается при агрегации потока. `toTable()` интерпретирует запись с `null` как удаление, поэтому ключа `a` в `current` в итоге нет. Если нужен последний ненулевой элемент в порядке обработки, допустим `groupByKey().reduce((previous, next) -> next)`. Такая свёртка оставит `30` и пропустит tombstone.

`toStream()` передаёт изменения, которые таблица отдаёт дальше в граф. Вызов не перечисляет снимок store. Record cache может схлопнуть несколько промежуточных обновлений одного ключа. [Операции DSL](https://kafka.apache.org/36/streams/developer-guide/dsl-api/).

## Q9. (!) Операции преобразования потока: `map`, `filter`, `flatMap`, `branch`?

```text
Входная запись ("K", "AB") проходит четыре независимые ветки. Нужно: получить ("k", "AB"),
оставить только значения длиной 2, получить две записи на входную и направить запись по первому
совпавшему префиксу. Условиями маршрутизации идут startsWith("A"), затем startsWith("AB").
```

`map` возвращает одну новую пару ключ-значение. `mapValues` оставляет ключ. `filter` пропускает исходную запись при выполнении условия. `flatMap` может вернуть ноль, одну или несколько пар. `split().branch(...)` проверяет предикаты в порядке объявления и передаёт запись в первую подходящую ветку. Используйте `defaultBranch` для несовпавших записей, если их нужно сохранить.

```java
stream.map((k, v) -> KeyValue.pair(k.toLowerCase(Locale.ROOT), v));
stream.filter((k, v) -> v.length() == 2);
stream.flatMap((k, v) -> List.of(KeyValue.pair(k, v + "1"), KeyValue.pair(k, v + "2")));
stream.split()
    .branch((k, v) -> v.startsWith("A"), Branched.as("a"))
    .branch((k, v) -> v.startsWith("AB"), Branched.as("ab"))
    .defaultBranch(Branched.as("other"));
```

Для `("K", "AB")` получатся `("k", "AB")`, исходная запись после фильтра, пары с `AB1` и `AB2` и маршрут только в ветку `a`. Современный `split()` появился в Kafka Streams 2.8.

`map` и `flatMap` помечают поток как потенциально перепартиционируемый. Внутренний топик потребуется при последующей операции DSL, которой нужно распределение по ключу, например агрегации после смены ключа. Сам `map` не создаёт внутренний топик. Для преобразования только значения доступны `mapValues` и `flatMapValues`. [Операции DSL](https://kafka.apache.org/36/streams/developer-guide/dsl-api/), [KIP-418](https://cwiki.apache.org/confluence/display/KAFKA/KIP-418%3A+A+method-chaining+way+to+branch+KStream).

## Q10. (!) Чем `groupByKey` отличается от `groupBy`?

```text
orders разделён по orderId, userId находится в значении. Сравните три счётчика:
orders.groupByKey().count(), orders.groupBy((k, v) -> v.userId()).count() и
orders.selectKey((k, v) -> v.userId()).groupByKey().count(). Оптимизации топологии и ручного
repartition нет.
```

`groupByKey()` группирует по текущему ключу. Для исходного `orders`, уже разделённого по `orderId`, первый счётчик работает с исходными разделами. `groupBy((k, v) -> v.userId())` выбирает ключ клиента. Для его агрегации записи одного клиента должны попасть в одну партицию внутреннего repartition-топика.

Третий вариант тоже считает по клиенту. `selectKey()` меняет ключ в записи, но на этом шаге физический раздел ещё прежний. Следующая агрегация после `groupByKey()` заставит DSL перераспределить поток. Поэтому у `groupByKey()` нет безусловной гарантии обойтись без repartition. `Grouped.with(Serdes.String(), orderSerde)` позволяет явно задать сериализацию для маршрута через Kafka. [Группировка в DSL](https://kafka.apache.org/36/streams/developer-guide/dsl-api/#grouping).

## Q11. (!) Чем различаются `aggregate`, `reduce` и `count`?

```text
Kafka Streams 3.6.2, JDK 17. В KStream<String, Long> для a приходят 2, 7 и 4. Нужны число записей, сумма и объект Stats(min,
max) после каждой записи. Данные без null, кеширование результата выключено. Сопоставьте задачи
с операциями и типами результата.
```

Все три операции на `KGroupedStream` строят `KTable` и пропускают записи с `null`-ключом или `null`-значением.

- `count()` считает записи. Для `a` получается `1 → 2 → 3` с типом `Long`.
- `reduce(Long::sum)` сворачивает значения в тот же тип. Для `a` получается `2 → 9 → 13`. Для первого элемента берётся само значение.
- `aggregate()` задаёт начальное состояние и обновляет его на каждой записи. Оно может иметь другой тип. Для `Stats(min, max)` получается `(2, 2) → (2, 7) → (2, 7)`.

```java
record Stats(long min, long max) {}
KGroupedStream<String, Long> grouped =
    events.groupByKey(Grouped.with(Serdes.String(), Serdes.Long()));

KTable<String, Long> counts = grouped.count();
KTable<String, Long> sums = grouped.reduce(Long::sum);
KTable<String, Stats> stats = grouped.aggregate(
    () -> new Stats(Long.MAX_VALUE, Long.MIN_VALUE),
    (key, value, acc) ->
        new Stats(Math.min(acc.min(), value), Math.max(acc.max(), value)),
    Materialized.with(Serdes.String(), statsSerde)
);
```

Для восстановления и записи состояния нужны совместимые Serdes. При включённом record cache наблюдаемый downstream-поток может содержать меньше промежуточных обновлений. [Агрегации DSL](https://kafka.apache.org/36/streams/developer-guide/dsl-api/#aggregating).

## Q12. (!) Joins — типы и семантика?

```text
Kafka Streams 3.6.2. Три независимых соединения. Все упомянутые записи имеют ненулевые значения.
1. Два KStream: заказ и отгрузка с одним orderId, разница timestamp 4 минуты, симметричное
   окно 5 минут. Обе записи приняты до закрытия окон.
2. KStream заказов и обычная KTable клиентов: ключ обеих сторон userId. Строка клиента
   уже загружена к моменту заказа, затем её значение меняется.
3. Две обычные KTable: primary-key join по userId, ключу записи с обеих сторон.
   После появления пары строк одна из таблиц обновляет строку с тем же userId.
Когда возникают результаты и какие требования к партициям у каждого соединения?
```

| Операция | Когда появляется результат | Требование к партициям |
|---|---|---|
| KStream–KStream | Два события одного ключа в заданном интервале. Две записи с разницей 4 минуты подходят для допуска 5 минут, если при обработке окно ещё открыто. | Согласованное разбиение по join key |
| KStream–KTable | Новая запись потока делает lookup. Последующее обновление обычной таблицы не пересчитывает старый результат. | Согласованное разбиение по join key |
| KStream–GlobalKTable | Новая запись потока делает lookup в локальной копии. Ключ lookup можно получить из значения. | Стриму не нужно co-partitioning с таблицей |
| KTable–KTable по primary key | Изменение любой стороны обновляет таблицу результата. | Согласованное разбиение по join key |
| KTable–KTable по foreign key | Изменения обрабатываются с учётом связи между левой записью и её foreign key в правой таблице. | Нет требования одинакового разбиения двух исходных таблиц |

```java
KStream<String, OrderShipment> joined = orders.join(
    shipments,
    OrderShipment::new,
    JoinWindows.ofTimeDifferenceAndGrace(Duration.ofMinutes(5), Duration.ofMinutes(1)),
    StreamJoined.with(Serdes.String(), orderSerde, shipmentSerde)
);

KStream<String, Enriched> enriched = events.leftJoin(
    userTable, (event, user) -> enrich(event, user),
    Joined.with(Serdes.String(), eventSerde, userSerde)
);
```

`enrich` в `leftJoin` должен уметь обработать отсутствующего пользователя. `outerJoin` доступен для двух потоков и двух таблиц по primary key. При современных фабриках `JoinWindows` непарный результат left/outer stream–stream join ждёт окончания возможности совпадения по правилам окна и grace. Непарный результат не обязан выходить сразу. Для lookup с версионированной `KTable` важна версия значения на timestamp события, если история для такого чтения доступна.

В третьем случае `leftTable.join(rightTable, joiner)` соединяет записи с одинаковым ключом. Для сравнения, `orderTable.join(userTable, order -> order.userId(), joiner)` извлекает foreign key из значения заказа. При изменении клиента Kafka Streams может обновить результаты связанных заказов через внутренние топики, даже если исходная таблица с ключом `orderId` разбита иначе.

Co-partitioning требует одинакового числа партиций и попадания записей с одним join key в партицию с одинаковым номером на обеих сторонах. Для стандартного разбиения по ключу нужна совместимая сериализация. Streams умеет автоматически вставить repartition на помеченной ветке DSL. Он проверяет количество партиций на входах join, но не проверяет эквивалентность partitioner. Два произвольно несовместимых входных топика нельзя считать автоматически исправленными. [Join в DSL](https://kafka.apache.org/36/streams/developer-guide/dsl-api/#joining).

## Q13. (!) Окна Tumbling, Hopping и Session — в чём разница?

```text
Две записи одного ключа с event time 12:04 и 12:06 UTC, в этом порядке. Сравните сетку окон по
5 минут с шагом 5 минут, те же окна с шагом 1 минута и сессии с gap 3 минуты. Вход один,
stream-time до первой записи не продвинут, grace для сессий 1 минута.
Сравните принадлежность событий окнам в момент обработки. Store и его retention здесь
не ограничивают наблюдение.
```

Tumbling и hopping используют фиксированную сетку. Окна имеют границы `[start, end)`. При размере и шаге 5 минут записи из условия попадут в разные окна. При шаге 1 минута окно `[12:02, 12:07)` содержит обе записи, а `[12:00, 12:05)` только первую. Каждая запись может участвовать в нескольких hopping-окнах.

Сессии строятся по ключу и фактической активности. Разрыв 2 минуты укладывается в gap 3 минуты. Итоговая сессия охватывает события с 12:04 до 12:06. При запоздавших записях один элемент может связать две сессии, пока правила закрытия ещё разрешают обновление. Ожидание между записями по часам JVM само по себе окно не закрывает.

```java
Duration size = Duration.ofMinutes(5);
TimeWindows tumbling = TimeWindows.ofSizeWithNoGrace(size);
TimeWindows hopping = TimeWindows.ofSizeWithNoGrace(size)
    .advanceBy(Duration.ofMinutes(1));
SessionWindows sessions = SessionWindows.ofInactivityGapAndGrace(
    Duration.ofMinutes(3), Duration.ofMinutes(1)
);
```

Оконная агрегация потока строится через `groupByKey().windowedBy(...).count()`. В Flink выражением sliding event-time windows часто называют фиксированные перекрывающиеся интервалы, соответствующие hopping. У Kafka Streams `SlidingWindows` отдельная семантика. [Окна Kafka Streams](https://kafka.apache.org/36/streams/developer-guide/dsl-api/#windowing), [Окна Flink 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/windows/).

## Q14. Что такое Sliding windows?

```text
Kafka Streams 3.6.2. Один ключ, три записи с метками 10 000, 13 000 и 18 000 мс по порядку.
Оконная агрегация SlidingWindows с timeDifference 5 000 мс и grace 10 000 мс. Как меняется
состав окон и от чего зависят их границы?
```

`SlidingWindows` в Kafka Streams появились в 2.7. Здесь границы привязаны к временным меткам записей. Новое окно представляет изменение набора записей, когда запись входит в интервал или выходит из него. Пара записей сама по себе не является единицей агрегации. Обе границы интервала включительные.

```java
SlidingWindows windows = SlidingWindows.ofTimeDifferenceAndGrace(
    Duration.ofMillis(5_000), Duration.ofMillis(10_000)
);
```

Окно `[8 000, 13 000]` включает первые две записи. Окно `[10 001, 15 001]` начинается сразу после метки первой записи и оставляет в составе вторую. Окно `[13 000, 18 000]` включает вторую и третью, поскольку разница ровно 5 000 мс. `[13 001, 18 001]` оставляет третью запись. Это примеры среди затронутых окон, а не перечень всей истории обновлений. Для последовательностей с условиями на порядок или тип событий добавляют отдельную логику.

При нулевой терпимости после временной границы используют `ofTimeDifferenceWithNoGrace(...)`. Здесь положительный grace задан явно, чтобы рассмотреть состав окон независимо от закрытия в ранней части последовательности. [SlidingWindows, Kafka 3.6.2](https://kafka.apache.org/36/javadoc/org/apache/kafka/streams/kstream/SlidingWindows.html).

## Q15. (!) Grace period для late events?

```text
Kafka Streams 3.6.2. Одно task, один входной раздел. Tumbling-окно [12:00, 12:05) UTC, grace =
1 минута, retention store = 1 час. Сначала наблюдаем 12:05:40 и получаем запись с timestamp
12:04:50. Затем наблюдаем ровно 12:06:00 и получаем ещё одну запись с timestamp 12:04:50. Что
произойдёт с каждой запоздавшей записью?
```

Для фиксированных окон grace отвечает за допуск поздней записи, а retention определяет срок хранения окна в store. В условии первая запись обновит агрегат окна `[12:00, 12:05)`, потому что наблюдаемое время 12:05:40 меньше 12:06:00. Вторая будет отброшена для этого окна. При равенстве `stream-time = window end + grace` окно уже закрыто для новых записей.

```java
TimeWindows windows = TimeWindows.ofSizeAndGrace(
    Duration.ofMinutes(5), Duration.ofMinutes(1)
);
KTable<Windowed<String>, Long> counts = events
    .groupByKey(Grouped.with(Serdes.String(), Serdes.String()))
    .windowedBy(windows)
    .count(Materialized.<String, Long, WindowStore<Bytes, byte[]>>as("counts")
        .withRetention(Duration.ofHours(1)));
```

В этом примере одна задача и один раздел, поэтому достаточно последовательности timestamp на входе её агрегации. Пауза в поступлении записей сама по себе не продвигает наблюдаемое время. Закрытие в 12:06 не удаляет запись из store в ту же секунду. Заданный retention позволяет держать итог для чтения. Наблюдаемый выход зависит от кеширования и настройки выдачи, например от `suppress(...)`.

В старом API стандартный горизонт был связан с 24 часами. Для фиксированного окна исторический grace по умолчанию вычислялся с учётом его размера. Фабрики, введённые KIP-633, требуют сделать выбор явным, например через `ofSizeAndGrace` или `ofSizeWithNoGrace`. [TimeWindows, Kafka 3.6.2](https://kafka.apache.org/36/javadoc/org/apache/kafka/streams/kstream/TimeWindows.html), [Изменения в Kafka Streams 3.1](https://kafka.apache.org/31/streams/upgrade-guide/).

## Q16. (!) Что такое state store?

```text
В задаче счётчика после (a, 10) и (a, 30) нужно обработать (a, 40), не перечитывая всю историю
на каждой записи. Инстанс хранит состояние задачи, а при его потере доступна Kafka. Что за
хранилище использует процессор и где оно расположено?
```

State store хранит локальное состояние задачи: счётчики, данные окон, историю версий или буферы для соединения. Третья запись счётчика читает значение 2 из store по ключу и обновляет его до 3. Для восстановления на другой машине используется Kafka, если источник восстановления настроен и доступен. Обычный persistent store по умолчанию построен на RocksDB. Есть и in-memory stores.

DSL может создать store как часть агрегации. Имя делает его доступным по явному контракту запроса в приложении.

```java
KTable<String, Long> counts = events
    .groupByKey(Grouped.with(Serdes.String(), Serdes.Long()))
    .count(Materialized.as("counts"));
```

В Processor API можно объявить store явно. При вызове DSL `process(supplier, "processor-counts")` имя связывает объявленный store с процессором.

```java
StoreBuilder<KeyValueStore<String, Long>> storeBuilder = Stores.keyValueStoreBuilder(
    Stores.persistentKeyValueStore("processor-counts"),
    Serdes.String(),
    Serdes.Long()
);
builder.addStateStore(storeBuilder);
```

У локального представления и changelog разные роли. Store обслуживает обработку. Changelog помогает заново построить состояние после потери копии, если журналирование включено. [Processor API и state stores](https://kafka.apache.org/36/streams/developer-guide/processor-api/).

## Q17. RocksDB как state backend?

```text
JVM-приложение поддерживает persistent key-value store объёмом 12 ГиБ на инстанс при heap 2
ГиБ. Диск вмещает состояние. RSS процесса растёт вместе с числом открытых store. Какой backend
обычно используется и какие ресурсы нужно учитывать?
```

RocksDB является встроенным LSM-хранилищем и стандартным backend для persistent state stores Kafka Streams в примерах. Файлы состояния находятся на локальном диске. Объём данных может превышать JVM heap, поскольку RocksDB также использует нативную память и файловый кеш ОС.

Записи накапливаются в memtables, затем попадают в SST-файлы. Compaction переписывает файлы, освобождает место и влияет на нагрузку на диск. Сжатие может уменьшать объём файлов ценой CPU. Число открытых stores и задач влияет на число кешей и memtables. Поэтому для условия с heap 2 ГиБ проверяют также RSS, block cache, write buffers, page cache, диск и метрики compaction.

Через `rocksdb.config.setter` можно подключить `RocksDBConfigSetter`. Вариант для общего бюджета использует один `org.rocksdb.Cache` для stores и один `WriteBufferManager`. Setter настраивает текущий `BlockBasedTableConfig` и `Options`, а владелец общих нативных объектов закрывает их после завершения всех пользователей. Один лимит block cache произвольно выбранного store не ограничивает RSS процесса. [Управление памятью Kafka Streams 3.6](https://kafka.apache.org/36/streams/developer-guide/memory-mgmt/).

## Q18. (!) Changelog topic — для чего?

```text
Активная задача потеряла локальный store. В Kafka доступны записи changelog её раздела в
порядке offset: (a, 1), (b, 2), (a, 3), (b, null). Исходный топик хранится по ограниченному
retention. Как восстановить логическое содержимое store?
```

Changelog записывает изменения журналируемого store в Kafka. Состояние восстанавливают из соответствующей партиции changelog и, если есть, пригодной локальной копии с её позицией. Физическая запись в store и отправка в Kafka могут буферизоваться. Порядок вида «сначала подтверждён Kafka, затем локальная запись» нельзя считать контрактом каждой операции.

При проигрывании записей из условия ключ `a` обновится до 3, а `b` будет удалён. При наличии локальной копии читается нужный хвост. При её потере задача восстанавливается из доступной истории журнала, которая могла уже пройти compaction.

Compaction работает асинхронно. В журнале временно могут быть несколько значений одного ключа и tombstones. У оконных changelog есть также удаление по retention, а ключ содержит информацию об окне. Отдельный внутренний changelog нужен не всегда. Например, исходный топик может служить журналом исходной таблицы, а у store с отключённым logging автоматическое восстановление из собственного changelog отсутствует. [Восстановление по changelog](https://kafka.apache.org/36/streams/architecture/), [Log compaction](https://kafka.apache.org/36/documentation.html#compaction).

## Q19. (!) Что такое Interactive Queries?

```text
Kafka Streams 3.6.2. Инстансы A и B используют один application.id и разные application.server.
Входные записи для store totals распределены стандартным хешированием сериализованного ключа.
Ключ alice находится в активной партиции на B. HTTP-запрос с alice попал на A.
Как прочитать значение без отдельной БД и как попасть на нужный инстанс?
```

Interactive Queries дают приложению доступ на чтение к локальной части материализованного состояния. `queryMetadataForKey()` помогает найти владельца по ключу и сериализатору. Для удалённого вызова приложение само реализует транспорт и обработчик. Настройка `application.server` публикует адрес, но не запускает HTTP-сервер.

```java
KeyQueryMetadata metadata = streams.queryMetadataForKey(
    "totals", "alice", Serdes.String().serializer()
);
HostInfo owner = metadata.activeHost();

// На активном владельце после готовности store:
ReadOnlyKeyValueStore<String, Long> store = streams.store(
    StoreQueryParameters.fromNameAndType("totals", QueryableStoreTypes.keyValueStore())
);
Long value = store.get("alice");
```

На A запрос направляется на B, где выполняется `store.get("alice")`. Перегрузка с сериализатором воспроизводит стандартное разбиение, если сериализатор совпадает с исходным. При пользовательском разбиении, которое можно восстановить по одному ключу, передайте совместимый `StreamPartitioner` в другую перегрузку `queryMetadataForKey()`. Если исходное правило зависит от значения, метаданных ключа может не хватить для определения партиции. Во время rebalance метаданные могут быть временно недоступны или устареть, а store может быть ещё не готов. Обработчик проверяет доступность адреса, обновляет маршрутизацию при смене владельца и соблюдает свой дедлайн. Чтение standby требует явной настройки и допускает устаревшее значение. [Interactive Queries, Kafka 3.6](https://kafka.apache.org/36/streams/developer-guide/interactive-queries/), [KafkaStreams API 3.6.2](https://kafka.apache.org/36/javadoc/org/apache/kafka/streams/KafkaStreams.html).

## Q20. (!) Чем event time отличается от processing time?

```text
Kafka Streams 3.6.2. Топик использует CreateTime. Timestamp заказа от продюсера: 12:04:50 UTC.
При вызове WallclockTimestampExtractor в очереди входной партиции часы показывают 12:07:10 UTC.
Сравните назначение пятиминутного tumbling-окна при использовании timestamp записи и часов JVM.
Отдельно учтите, что grace и наблюдаемое оператором время влияют на приём записи.
```

Event time описывает момент самого события. В условии метка 12:04:50 назначает окно `[12:00, 12:05)`. Будет ли событие учтено, зависит ещё от наблюдаемого времени оператора и grace. Порядок доставки поэтому может влиять на итог даже при выборе event time.

В этом режиме источником метки служат часы JVM при вызове extractor. Метка 12:07:10 назначает окно `[12:05, 12:10)`. При повторном чтении событие может попасть в другое окно. У Kafka есть и третья возможность: при `LogAppendTime` метку записи проставляет брокер при добавлении в лог.

Стандартный `FailOnInvalidTimestamp` использует timestamp записи. Его смысл зависит от настроек топика и продюсера. Для времени приложения можно поставить `WallclockTimestampExtractor` через `StreamsConfig.DEFAULT_TIMESTAMP_EXTRACTOR_CLASS_CONFIG`. Extractor вызывается в очереди входной партиции, до вызова процессора агрегации. Например, если метка извлечена в 12:04:59, а агрегация получила запись в 12:05:01, окно выбирается по 12:04:59. Оконный оператор по-прежнему получает метки от обработанных записей и не продвигает stream-time одним лишь течением часов. [Время в Kafka Streams](https://kafka.apache.org/36/streams/core-concepts/), [WallclockTimestampExtractor 3.6.2](https://kafka.apache.org/36/javadoc/org/apache/kafka/streams/processor/WallclockTimestampExtractor.html), [RecordQueue 3.6.2](https://github.com/apache/kafka/blob/3.6.2/streams/src/main/java/org/apache/kafka/streams/processor/internals/RecordQueue.java).

## Q21. Зачем нужен `TimestampExtractor`?

```text
Kafka Streams 3.6.2, JDK 17. Значение Order десериализуется на входе. В payload eventTimeMs = 1 000,
timestamp Kafka record = 4 000, partitionTime = 5 000. Контракт приложения требует eventTimeMs.
Что поменять и повлияет ли это на уже сохранённую запись в Kafka?
```

`TimestampExtractor` возвращает timestamp в миллисекундах для записи, которую обрабатывает топология. При контракте из условия он вернёт 1 000. Kafka record сохранит исходную метку 4 000. `partitionTime` передаётся как контекст уже наблюдённого времени этой партиции и может быть неизвестным.

```java
public class OrderTimestamp implements TimestampExtractor {
    @Override
    public long extract(ConsumerRecord<Object, Object> record, long partitionTime) {
        if (!(record.value() instanceof Order order) || order.eventTimeMs() < 0) {
            throw new IllegalArgumentException("Missing or invalid order event time");
        }
        return order.eventTimeMs();
    }
}
```

В этом примере топик содержит только валидные события `Order`. Ошибка для tombstone, неверного типа или отрицательной метки задана намеренно. Для другого топика политику выбирают по его контракту. Например, отрицательный результат extractor пропускает запись с предупреждением. Извлекатель задаётся глобально или для конкретного source через `Consumed.withTimestampExtractor(...)`. [TimestampExtractor API 3.6.2](https://kafka.apache.org/36/javadoc/org/apache/kafka/streams/processor/TimestampExtractor.html).

## Q22. (!) Exactly-once семантика в Kafka Streams?

```text
Kafka Streams 3.6.2, Kafka 3.6.2, один Kafka-кластер, processing.guarantee=exactly_once_v2. До
сбоя задача прочла offset 42, изменила logged store, произвела Kafka-результат и отправила HTTP
POST. Получатель мог выполнить команду, ключ идемпотентности не задан. Последний сохранённый
offset группы указывает на 42, входная запись доступна. Брокер отменил незавершённую
транзакцию. Потребитель выхода читает с read_committed. Что произойдёт при успешном повторе?
```

При `processing.guarantee=exactly_once_v2` Streams фиксирует в одной Kafka-транзакции выходные записи, изменения changelog и offsets потребления. Код обработки может запуститься повторно. Атомарность относится к фиксации эффекта в Kafka и восстановлению журналируемого состояния, а видимость только зафиксированных записей требует `read_committed`.

```java
props.put(StreamsConfig.PROCESSING_GUARANTEE_CONFIG, StreamsConfig.EXACTLY_ONCE_V2);
```

В условии транзакция отменена. Потребитель `read_committed` не увидит её результат, а входной offset 42 будет обработан заново при восстановлении с прежней позиции. Локальный store приводит состояние в соответствие с зафиксированным changelog. После успешного повтора новый Kafka-результат станет видимым.

HTTP-вызов не участвует в транзакции. Если внешний сервис успел принять команду до сбоя, повтор может вызвать её второй раз. Для такого эффекта используют внешний контракт идемпотентности, например стабильный идентификатор команды с уникальным сохранением результата на стороне получателя. Два разных offsets с одинаковым бизнес-событием остаются двумя входными записями до бизнес-дедупликации.

Транзакции появились в Kafka 0.11. Для EOS v2 у клиента 3.6.2 нужны брокеры 2.5+ с поддержкой нужного протокола. По умолчанию применяется `at_least_once`: результат, записанный до фиксации offsets, может повториться после сбоя. Оверхед EOS зависит от нагрузки, настроек коммита и брокеров. [Processing guarantee, Kafka 3.6](https://kafka.apache.org/36/streams/developer-guide/config-streams/#processing-guarantee).

## Q23. Зачем нужны Standby replicas?

```text
Три процесса с одним application.id, num.standby.replicas=1. После сбоя активного процесса
пригодная копия его store живёт на другом процессе и отстаёт от доступной границы
восстановления на 800 записей. Что даёт эта копия и чего ожидать до возобновления обработки?
```

`num.standby.replicas` задаёт желаемое число резервных копий состояния для stateful-задач, когда хватает процессов. Standby догоняет по changelog и занимает ресурсы на другом экземпляре приложения. Он не выполняет основную топологию для параллельного выпуска выходных результатов той же задачи.

```java
props.put(StreamsConfig.NUM_STANDBY_REPLICAS_CONFIG, 1);
```

В условии у пригодного процесса уже есть основа store. Если задача перейдёт к нему, потребуется дочитать недостающий хвост, включая указанные 800 записей при неизменной границе. Останутся задержки обнаружения сбоя, назначения задачи и восстановления. Если отставание выросло или пригодная копия потеряна, время увеличится. Репликация changelog на брокерах и standby в процессах Streams решают разные задачи. [Standby и восстановление задач](https://kafka.apache.org/36/streams/architecture/).

## Q24. (!) Что происходит при сбое instance?

```text
Kafka Streams 3.6.2, два процесса с одним application.id, одна stateful-задача на каждую из
двух входных партиций. A падает без close(), B доступен. Для задачи A у B нет локальной копии,
changelog доступен, последний committed offset для входной партиции указывает на 42. Как
возобновится работа?
```

При недоступности A координатор группы обнаруживает потерю участника по таймауту, если участник не вышел из группы штатно. После перераспределения задачи B поднимает её локальное состояние из соответствующего changelog. Затем B продолжает чтение входной партиции с зафиксированного offset 42. Это позиция следующей записи, а не обязательно последнее событие, которое A успел обработать.

Если A уже обработал запись 42, но не зафиксировал соответствующий offset, она будет обработана повторно. При `at_least_once` запись в changelog и фиксация входного offset могут пережить сбой по-разному. Если инкремент от записи 42 уже сохранил в changelog счётчик 6, а зафиксированная позиция входа всё ещё 42, B восстановит 6, повторит инкремент и получит 7. При `exactly_once_v2` изменения changelog и позиция входа фиксируются одной транзакцией, как в Q22. Для оставшихся задач паузы зависят от перераспределения, состояния группы и готовности процессов. [KIP-129](https://cwiki.apache.org/confluence/spaces/KAFKA/pages/68717010/KIP-129%2BStreams%2BExactly-Once%2BSemantics).

Длительность восстановления включает обнаружение сбоя, rebalance и restore. На restore влияют объём чтения, скорость Kafka и локального хранилища, наличие checkpoint и отставание standby, если копия существует. [Архитектура Kafka Streams 3.6](https://kafka.apache.org/36/streams/architecture/).

## Q25. (!) Что такое ksqlDB?

```text
У аналитика есть Kafka-топик orders с JSON (id, amount, user_id). Нужно задать пятиминутные
суммы по user_id в SQL, вывести обновления и сохранить результаты для downstream. Какой процесс
выполняет запросы и где работает Kafka Streams?
```

ksqlDB Server принимает SQL-подобные запросы. Длительные преобразования и агрегации выполняются как топологии Kafka Streams в процессе сервера. Пример ниже создаёт исходный stream над существующим топиком и материализованный оконный результат. Клиент может подписаться на изменения push-запросом.

```sql
CREATE STREAM orders (id INT, amount DOUBLE, user_id VARCHAR)
  WITH (KAFKA_TOPIC='orders', VALUE_FORMAT='JSON');

CREATE TABLE total_per_user AS
  SELECT user_id, SUM(amount) AS total
  FROM orders
  WINDOW TUMBLING (SIZE 5 MINUTES)
  GROUP BY user_id
  EMIT CHANGES;

SELECT * FROM total_per_user EMIT CHANGES;
```

Для двух обработанных заказов одного клиента на 10 и 20 в одном окне итоговая сумма будет 30. Время записи или указанная колонка timestamp влияют на выбор окна. CTAS держит persistent query и пишет результат в выходной топик, а отдельный `SELECT ... EMIT CHANGES` отдаёт изменения клиенту. Может быть видно несколько промежуточных сумм. Pull-запрос возвращает доступное текущее состояние и имеет свои допустимые формы. Processing guarantee зависит от настроек сервера и запроса. [Виды запросов ksqlDB](https://docs.confluent.io/platform/current/ksqldb/concepts/queries.html), [CREATE TABLE AS SELECT](https://docs.confluent.io/platform/current/ksqldb/developer-guide/ksqldb-reference/create-table-as-select.html).

## Q26. (!) Kafka Streams vs Flink — когда что?

```text
Система A обогащает события между топиками Kafka, команда уже поддерживает JVM-сервисы. Системе
B нужны паттерны последовательностей событий и чтение файлового источника через коннектор,
команда готова поддерживать runtime обработки. Как выбрать платформу для каждой системы?
```

Для A естественен Kafka Streams: команде достаточно деплоя приложения и Kafka, а DSL покрывает нужное обогащение. Следует проверить партиционирование, объём состояния, восстановление и требования к согласованности.

Для B Flink даёт каталог коннекторов, управляемое состояние, таймеры и библиотеку CEP для шаблонов в потоках. Это сокращает объём собственной логики, если команда уже готова эксплуатировать runtime заданий и инфраструктуру checkpoints.

| Критерий | Kafka Streams 3.6 | Flink 2.2 |
|---|---|---|
| Вход и выход | Kafka в топологии | Поддерживаемые коннекторы |
| Модель деплоя | Отдельные экземпляры JVM-приложения | Flink jobs в runtime обработки |
| Состояние | Stores задач, восстановление из Kafka для журналируемых stores | Управляемое состояние и checkpoints |
| CEP | Паттерны можно реализовать процессорами и state stores | FlinkCEP |
| Параллелизм | Ограничен числом активных задач по партициям в под-топологии | Задаётся операторам с учётом источника и ограничений состояния |

Фиксированного порога задержки для выбора нет. Сравнивают end-to-end latency под соразмерной нагрузкой, всплески, время восстановления и гарантии конкретного sink. [Kafka Streams Architecture](https://kafka.apache.org/36/streams/architecture/), [FlinkCEP 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/libs/cep/).

## Q27. (!) Где Kafka Streams в production?

```text
В production нужны фильтрация и преобразование Kafka-топиков, локальные агрегаты и доставка
событий другим сервисам. В отдельном сценарии приложение отправляет платёжный HTTP-запрос. Где
применима библиотека, а где потребуются отдельные гарантии?
```

Публичный пример из LINE описывает применение Kafka Streams во внутреннем конвейере доставки сообщений, в том числе для преобразования и маршрутизации событий в Kafka. Архитектурный вопрос на собеседовании можно разбирать через входные топики, выходы для потребителей и владение приложением. [Инженерный разбор LINE](https://engineering.linecorp.com/en/blog/applying-kafka-streams-for-internal-message-delivery-pipeline/).

Другие подходящие сценарии: обогащение заказа справочником, материализация счётчиков и подготовка сигналов риска. Kafka Streams может надёжно выпускать Kafka-события с настройкой EOS. Эффект внешнего платёжного запроса имеет собственный контракт. Даже если передать его как команду из транзакционного выходного топика, обработчику нужна защита от повтора бизнес-операции. См. Q22.

## Q28. Какие минусы Kafka Streams?

```text
Kafka Streams 3.6.2. Текущая топология состоит из одной под-топологии с единственным входным
Kafka-топиком на 6 партиций. Repartition отсутствует, число партиций фиксировано.
В этой под-топологии 800 ГиБ активного состояния, для оценки считайте распределение равномерным.
У каждого pod один stream thread. Планируют масштабирование с 6 до 12 pod без смены топологии.
Проекту также нужны чтение файлов и распознавание сложных последовательностей событий.
Что изменится при масштабировании и какие ограничения нужно учесть?
```

При заданной топологии есть шесть активных задач. Переход с 6 на 12 pod сохранит предел параллелизма обработки: каждой задаче достаточно одного stream thread. При равномерном распределении на одну задачу приходится примерно 133 ГиБ активного состояния (800 / 6). Чтобы читать файлы, нужен отдельный источник доставки данных в Kafka. Для сложного распознавания последовательностей понадобится логика на DSL и Processor API или движок с готовым CEP.

Состояние требует локального диска и ресурсов Kafka для журналирования. Для общего объёма 800 ГиБ важны распределение по ключам, размер крупнейшей задачи, запас на compaction, стоимость standby и время восстановления. При другой топологии предел считают для каждого этапа. Например, явный repartition в 12 партиций между чтением и агрегацией оставляет шесть задач в первой под-топологии и даёт 12 задач во второй. Если все 800 ГиБ равномерно распределены по store второй под-топологии, получается около 67 ГиБ на задачу. Новые задачи в этом примере появляются благодаря конфигурации repartition.

Изменение группы вызывает перераспределение. Паузы зависят от перехода задач и готовности их состояния. Диагностику ведут по лагу партиций, времени restore, метрикам tasks и локальных stores.

Библиотека ориентирована на JVM. ksqlDB предоставляет другие интерфейсы поверх Kafka Streams, с собственным набором операций. Ограничение по масштабу нужно считать по топологии и нагрузке. Один крупный production workload не даёт общего правила выбора движка. [Архитектура Kafka Streams 3.6](https://kafka.apache.org/36/streams/architecture/), [ksqlDB Queries](https://docs.confluent.io/platform/current/ksqldb/concepts/queries.html).

## See also

- [Apache Spark](apache-spark-interview.md) — другой stream processing
- [Apache Flink](apache-flink-interview.md) — главный конкурент для streaming
- [Apache Kafka](../messaging/kafka-interview.md) — основа Kafka Streams
- [Stream Processing](stream-processing-interview.md) — общие концепции
- [Event-driven паттерны](../architecture/event-driven-patterns-interview.md) — где Kafka Streams сильны
- [Микросервисы](../architecture/microservices-interview.md) — естественная среда Kafka Streams
- [Scala](../programming-languages/scala/scala-interview.md) — может быть использован для Kafka Streams
- [Spring Cloud](../frameworks/spring/spring-cloud-interview.md) — Spring Cloud Stream поверх Kafka Streams
- [Apache Airflow](apache-airflow-interview.md) — orchestration не-streaming
- [Data Warehousing](data-warehousing-interview.md) — обычно sink Kafka Streams
- [Saga Pattern](../architecture/saga-pattern-interview.md) — Kafka Streams для choreographed sagas

- [Apache Flink](apache-flink-interview.md)
- [Apache Spark](apache-spark-interview.md)
- [Data Lake и Lakehouse](data-lake-lakehouse-interview.md)
- [Data Warehousing](data-warehousing-interview.md)
- [dbt](dbt-interview.md)
