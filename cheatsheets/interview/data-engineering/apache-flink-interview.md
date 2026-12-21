---
title: "Вопросы на собеседовании: Apache Flink"
description: "Apache Flink: streaming-first архитектура, event time vs processing time, watermarks, state, checkpoints, exactly-once, savepoints, KeyedStream, windows, CEP, Flink SQL, отличие от Spark Streaming"
tags:
  - interview
  - data-engineering
  - apache-flink-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Apache Flink"
  - "Apache Flink interview"
  - "Flink interview"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Apache Flink`

Apache Flink обрабатывает ограниченные и непрерывные потоки. В теме примеры опираются на Flink 2.2 и Java DataStream API. Для Kafka используется отдельный совместимый коннектор. Под Spark Streaming в сравнении понимается Spark Structured Streaming 4.0.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Apache Flink Documentation](https://nightlies.apache.org/flink/flink-docs-release-2.2/)
- [Flink Streaming Guide](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/overview/)
- [Flink State and Fault Tolerance](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/stateful-stream-processing/)
- [Flink vs Spark (Baeldung)](https://www.baeldung.com/apache-spark-vs-apache-flink)
- [Stream Processing with Apache Flink (book)](https://www.oreilly.com/library/view/stream-processing-with/9781491974285/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Apache Flink?](#q1--что-такое-apache-flink)
- [Q2. (!) Чем Flink отличается от Spark Streaming?](#q2--чем-flink-отличается-от-spark-streaming)
- [Q3. (!) Архитектура Flink — JobManager, TaskManager?](#q3--архитектура-flink--jobmanager-taskmanager)
- [Q4. Deployment режимы (Standalone, YARN, K8s)?](#q4-deployment-режимы-standalone-yarn-k8s)

**Streaming основы**
- [Q5. (!) DataStream API — основные операции?](#q5--datastream-api--основные-операции)
- [Q6. (!) KeyedStream — что это?](#q6--keyedstream--что-это)
- [Q7. Sources и Sinks?](#q7-sources-и-sinks)

**Time semantics**
- [Q8. (!) Чем отличаются Event time, Processing time и Ingestion time?](#q8--чем-отличаются-event-time-processing-time-и-ingestion-time)
- [Q9. (!) Watermarks — как работают?](#q9--watermarks--как-работают)
- [Q10. (!) Late data — стратегии?](#q10--late-data--стратегии)

**Windows**
- [Q11. (!) Что такое Tumbling windows?](#q11--что-такое-tumbling-windows)
- [Q12. (!) Что такое Sliding windows?](#q12--что-такое-sliding-windows)
- [Q13. Что такое Session windows?](#q13-что-такое-session-windows)
- [Q14. Что такое Global windows?](#q14-что-такое-global-windows)

**State**
- [Q15. (!) Что такое state в Flink?](#q15--что-такое-state-в-flink)
- [Q16. (!) Чем Keyed state отличается от Operator state?](#q16--чем-keyed-state-отличается-от-operator-state)
- [Q17. State backends — какие?](#q17-state-backends--какие)
- [Q18. (!) RocksDB state backend — особенности?](#q18--rocksdb-state-backend--особенности)

**Fault tolerance**
- [Q19. (!) Checkpointing — как работает?](#q19--checkpointing--как-работает)
- [Q20. (!) Как работает семантика Exactly-once?](#q20--как-работает-семантика-exactly-once)
- [Q21. (!) Savepoints — отличие от checkpoints?](#q21--savepoints--отличие-от-checkpoints)
- [Q22. Barriers и алгоритм Chandy-Lamport?](#q22-barriers-и-алгоритм-chandy-lamport)

**APIs**
- [Q23. (!) Чем различаются DataStream, Table и SQL API?](#q23--чем-различаются-datastream-table-и-sql-api)
- [Q24. ProcessFunction — что это?](#q24-processfunction--что-это)
- [Q25. (!) Что такое CEP (Complex Event Processing)?](#q25--что-такое-cep-complex-event-processing)

**Производительность**
- [Q26. (!) Backpressure в Flink?](#q26--backpressure-в-flink)
- [Q27. Parallelism — как настраивать?](#q27-parallelism--как-настраивать)
- [Q28. Network buffering и chains?](#q28-network-buffering-и-chains)

**Применения**
- [Q29. (!) Когда выбирать Flink вместо Spark Streaming?](#q29--когда-выбирать-flink-вместо-spark-streaming)
- [Q30. (!) Где Flink в production?](#q30--где-flink-в-production)
- [Q31. Какие минусы Flink?](#q31-какие-минусы-flink)

## Q1. (!) Что такое Apache Flink?

```text
У сервиса кликов нет конечного файла: события поступают из Kafka весь день. Счётчик на пользователя должен обновляться по мере обработки, а ночной архив читается до конца. Что в этой схеме делает Flink?
```

**Apache Flink** исполняет распределённый граф операторов над непрерывными и ограниченными входами. В потоковом режиме запись может перейти к следующей операции по мере обработки, без общего такта micro-batch. Окна, сеть, состояние, backpressure и приёмник по-прежнему влияют на момент появления результата.

В примере Kafka хранит и выдаёт события, а Flink обновляет счётчик по пользователю и передаёт результат дальше. Ночной архив можно обработать как bounded-вход. Для таких входов Java DataStream поддерживает отдельный режим исполнения BATCH. Event time, таймеры и CEP нужны для потоковой аналитики, рекомендаций, антифрода, телеметрии и ETL. Восстановление состояния требует checkpointing, а сквозная гарантия зависит также от источника и приёмника.

[Модель Flink 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/overview/)

## Q2. (!) Чем Flink отличается от Spark Streaming?

```text
Сравниваем потоковый DataStream в Flink 2.2 и Spark Structured Streaming 4.0 в режиме по умолчанию. У обоих одинаковые источник и приёмник. Что определяет момент обработки новой записи? Какие условия отдельно определяют гарантию записи?
```

Flink в режиме STREAMING продвигает поток по мере обработки записей. Spark **Structured Streaming** в стандартном режиме обрабатывает вход порциями через micro-batch. Spark также имеет экспериментальный Continuous Processing с ограниченным набором операций и семантикой at-least-once. Здесь сравнивается Structured Streaming на Spark SQL, исторический DStream API относится к другой модели.

| Что сравнить | Flink 2.2 | Spark Structured Streaming 4.0 |
|---|---|---|
| Состояние и время событий | Keyed/operator state, окна, watermarks и таймеры | Stateful-операторы, event-time окна, watermarks |
| Ограниченные входы | DataStream BATCH или Table/SQL | Общий стек Spark SQL для пакетных и потоковых вычислений |
| Сбой | Снимок состояния и позиций источников | Checkpoint и журнал прогресса micro-batch |
| Видимость и задержка результата | Зависят от операторов, буферов, нагрузки и sink | Дополнительно зависят от trigger, времени выполнения партии и sink |

Движок сам по себе не определяет p99. В обоих случаях для сквозного exactly-once нужно проверить replay источника, семантику приёмника и способ чтения результата.

[Режимы Spark Structured Streaming 4.0.1](https://spark.apache.org/docs/4.0.1/streaming/index.html)

## Q3. (!) Архитектура Flink — JobManager, TaskManager?

```text
В кластере Flink 2.2 запущены один JobManager и три TaskManager по четыре слота. Job работает непрерывно, HA отключена, для всех операторов используется одна группа slot sharing. Где принимаются решения, где идут вычисления и что значит 12 слотов?
```

```mermaid
graph TD
    Client --> JM["JobManager"]
    JM --> TM1["TaskManager 1 · 4 слота"]
    JM --> TM2["TaskManager 2 · 4 слота"]
    JM --> TM3["TaskManager 3 · 4 слота"]
```

**JobManager** координирует job. Dispatcher принимает отправленные задания, ResourceManager управляет выделением слотов, JobMaster управляет исполнением конкретного job и координирует его checkpoints. В HA-службе согласуются лидерство и доступ к метаданным для восстановления. В показанной схеме HA выключена, поэтому при потере единственного координатора требуется восстановление управляющего контура.

**TaskManager** запускает задачи и обменивается записями с другими исполнителями. Слоты резервируют долю managed memory, выделенное ядро для каждого слота не гарантируется. В трёх TaskManager имеется всего 12 слотов. При стандартном slot sharing в одной группе subtask разных операторов одного job могут делить слот. Для непрерывного графа в этих условиях обычно ориентируются на наибольший параллелизм в группе, а при нескольких группах отдельно проверяют требования каждой. Число слотов настраивают, значение по умолчанию в Flink 2.2 равно одному на TaskManager.

[Архитектура и слоты](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/flink-architecture/)

## Q4. Deployment режимы (Standalone, YARN, K8s)?

```text
Три среды для Flink 2.2: свои серверы с заранее запущенными процессами, общий Hadoop YARN и Kubernetes с установленным Flink Kubernetes Operator. Кто предоставляет ресурсы и как различается жизненный цикл приложения?
```

Платформа отвечает за размещение процессов, а Session и Application Mode описывают жизненный цикл Flink-кластера. Session-кластер позволяет отправлять несколько заданий. Application Mode запускает приложение в выделенном кластере, метод `main` исполняется на стороне JobManager.

| Среда | Как выделяются ресурсы |
|---|---|
| Standalone | Оператор или внешний оркестратор заранее поднимает процессы. Flink распределяет доступные слоты внутри кластера |
| YARN | Flink запрашивает контейнеры у YARN. В Application Mode кластер привязан к приложению |
| Native Kubernetes | Flink использует Kubernetes API для управления TaskManager Pods. Отдельный Flink Kubernetes Operator может управлять развёртыванием и обновлением job через CRD |
| Local | Локальная среда удобна для учебных запусков и отладки |

Пример команды для Flink 2.2 с настроенным YARN, доступным JAR и его зависимостями.

```bash
./bin/flink run -t yarn-application -p 4 ./myapp.jar
```

Восстановление Kubernetes Pod и восстановление состояния Flink требуют собственных настроек. Наличие Kubernetes не включает автоматически ни HA, ни масштабирование задачи по нагрузке. Mesos встречается в старых установках и не входит в поддерживаемые варианты Flink 2.2.

[Развёртывание Flink 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/deployment/overview/) · [YARN](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/deployment/resource-providers/yarn/) · [Flink Kubernetes Operator](https://flink.apache.org/what-is-flink/flink-kubernetes-operator/)

## Q5. (!) DataStream API — основные операции?

```text
В bounded-поток Java DataStream приходят строки «red blue» и «red». Нужно разбить их на слова, посчитать количество для каждого слова и вывести счётчики. Как связать операции от источника до запуска?
```

Java DataStream описывает граф преобразований. **`map`** преобразует запись, **`filter`** отбирает её, **`flatMap`** выдаёт ноль или больше записей. **`keyBy`** перераспределяет данные по ключу. На **`KeyedStream`** можно вести непрерывную агрегацию или сначала назначить окна через **window**. Для оконного сопоставления двух потоков есть **`join`** и **`coGroup`**. **`union`** объединяет однотипные потоки, а **`connect`** даёт работать с двумя входами, в том числе разных типов, в одном операторе.

Пример Java DataStream для Flink 2.2. Вход ограничен, для демонстрации промежуточных сумм используем потоковый режим и одну subtask.

```java
var env = StreamExecutionEnvironment.getExecutionEnvironment();
env.setRuntimeMode(RuntimeExecutionMode.STREAMING);
env.setParallelism(1);
env.fromData("red blue", "red")
    .flatMap((String line, Collector<Tuple2<String, Integer>> out) -> {
        for (String word : line.split(" ")) {
            out.collect(Tuple2.of(word, 1));
        }
    })
    .returns(Types.TUPLE(Types.STRING, Types.INT))
    .keyBy(wordCount -> wordCount.f0)
    .sum(1)
    .print();
env.execute("Word count");
```

При этой последовательности входа выход содержит (red,1), (blue,1), (red,2). Это обновления накопленной суммы. Граф строится вызовами API и запускается через execute. С версии 2.0 отдельный Scala DataStream API удалён. Код на Scala может обращаться к Java API.

[DataStream](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/overview/) · [Удалённые API в Flink 2.0](https://flink.apache.org/2025/03/24/apache-flink-2.0.0-a-new-era-of-real-time-data-processing/)

## Q6. (!) KeyedStream — что это?

```text
Две Kafka-партиции содержат события user=42 с event time 120 и 110 мс. После чтения применяют keyBy по userId, параллелизм обработки равен четырём. Как распределяются события и что можно вывести об их порядке?
```

**`KeyedStream`** получается после keyBy. Один и тот же ключ направляется в одну subtask следующего keyed-оператора при данном распределении key groups. Оператор получает доступ к состоянию текущего ключа, например к счётчику пользователя. В примере оба события попадут к одному исполнителю. Слияние каналов после shuffle не устанавливает порядок по timestamp, поэтому 110 мс может прийти после 120 мс. Сортировка или реакция на опоздание требуют отдельной логики.

Разные ключи могут распределиться по разным subtasks, но могут и попасть к одному исполнителю. Горячий ключ останется горячим при повышении параллелизма, если схема ключей не меняется. Keyed state и keyed timers работают на ключевом потоке. Для неключевых окон существует `windowAll`, которое собирает поток в одну subtask. Operator state также доступно без keyBy.

[Преобразования DataStream](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/overview/) · [Управляемое состояние](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/fault-tolerance/state/)

## Q7. Sources и Sinks?

```text
Flink 2.2 читает Kafka-топик events и передаёт результат в results. После сбоя нужно возобновить чтение со снимка и исключить повторный видимый результат. Какие свойства входного и выходного коннекторов важны?
```

**Source** читает входные данные и передаёт их Flink, **sink** публикует результаты. KafkaSource сохраняет позиции чтения в checkpoint и может их восстановить, пока соответствующие данные остаются в Kafka. Для файлов есть FileSource, а локальный сокет годится для демонстрации без надёжного replay. Для записи существуют KafkaSink, FileSink и отдельные коннекторы для JDBC, Elasticsearch и табличных форматов. S3 и HDFS являются хранилищами, а Iceberg и Delta Lake задают слой таблиц со своими правилами фиксации.

Фрагмент Java для Flink 2.2 с артефактом `flink-connector-kafka:5.1.0-2.2`. Вход должен содержать строки, а Kafka-топики, доступ к брокеру и checkpoint storage должны быть настроены отдельно.

```java
env.enableCheckpointing(30_000);
var source = KafkaSource.<String>builder()
    .setBootstrapServers("kafka:9092")
    .setTopics("events")
    .setGroupId("flink-events")
    .setStartingOffsets(OffsetsInitializer.earliest())
    .setValueOnlyDeserializer(new SimpleStringSchema())
    .build();
var sink = KafkaSink.<String>builder()
    .setBootstrapServers("kafka:9092")
    .setRecordSerializer(KafkaRecordSerializationSchema.<String>builder()
        .setTopic("results")
        .setValueSerializationSchema(new SimpleStringSchema())
        .build())
    .setDeliveryGuarantee(DeliveryGuarantee.EXACTLY_ONCE)
    .setTransactionalIdPrefix("events-to-results-job1-")
    .build();
env.fromSource(source, WatermarkStrategy.noWatermarks(), "Kafka events").sinkTo(sink);
```

`earliest` задаёт позицию нового запуска без восстановленного состояния. При восстановлении используются позиции снимка. `noWatermarks` подходит для показанной передачи строк без event-time логики. Гарантия чтения результата требует `read_committed`, уникальности префикса между одновременно работающими job и подходящих таймаутов транзакции. Подробности в [Q20](#q20--как-работает-семантика-exactly-once).

[Kafka connector](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/connectors/datastream/kafka/)

## Q8. (!) Чем отличаются Event time, Processing time и Ingestion time?

```text
Клик произошёл в 14:00, Kafka приняла запись в 14:02, источник Flink присвоил свою метку в 14:05, оператор обработал запись в 14:07. Какую метку взять для отчёта о времени кликов и что меняется при повторном чтении?
```

| Шкала | Что записываем в примере |
|---|---|
| Event time | 14:00, время реального клика из данных |
| Ingestion time | 14:05, время присвоения метки при входе во Flink |
| Processing time | 14:07, локальные часы оператора при обработке |

Метка Kafka в 14:02 может быть полезна для отдельного измерения задержки. Она не является временем поступления записи в Flink. В современных Java-примерах ingestion time моделируют как event time, назначая метку на границе источника и выбирая watermark-стратегию. Если метка заново ставится по часам при replay, она меняется. Для отчёта по времени кликов используют исходный timestamp. Воспроизводимость итогового окна зависит также от watermarks, порядка прихода, поздних событий и детерминизма расчёта. Processing time полезно для задач, привязанных к часам обработки, например для операционного тайм-аута.

```java
WatermarkStrategy<Event> strategy = WatermarkStrategy
    .<Event>forBoundedOutOfOrderness(Duration.ofSeconds(20))
    .withTimestampAssigner((event, previousTimestamp) -> event.timestampMillis());
```

Здесь Event предоставляет `timestampMillis()` в миллисекундах. Стратегию можно передать в `fromSource` или применить через assignTimestampsAndWatermarks.

[Семантика времени](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/time/) · [Назначение timestamps и watermarks](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/event-time/generating_watermarks/)

## Q9. (!) Watermarks — как работают?

```text
Оператор получает два активных входа. На них пришли watermarks 12 000 и 8 000 мс. Окно [0, 10 000) использует стандартный event-time-триггер. Второй вход замолкает. Когда возможна первая выдача и что изменится при настроенном обнаружении простоя?
```

**Watermark** сообщает оператору, насколько продвинулось event time. Это оценка прогресса: событие с timestamp на уровне watermark или раньше всё ещё может прийти. Оператор с несколькими активными входами продвигается по минимуму их watermarks. В примере минимум 8 000 мс, а стандартный триггер окна [0, 10 000) готов с 9 999 мс. Пока второй вход остаётся активным, первый не закроет окно сам. Если включён `withIdleness` и второй вход признан неактивным, минимум берётся по оставшимся активным входам. При возобновлении чтения watermark оператора назад не откатывается.

`forBoundedOutOfOrderness` вычисляет периодический watermark как `maxTimestamp` − bound − 1 мс. При максимальном timestamp 15 000 и допуске 2 000 мс следующая метка равна 12 999. Частота выдачи и задержка входа влияют на задержку окна по настенным часам. Watermarks запускают event-time таймеры. TTL управляемого keyed state во Flink 2.2 использует processing time.

[Генерация watermarks](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/event-time/generating_watermarks/) · [Формула в исходнике](https://raw.githubusercontent.com/apache/flink/release-2.2/flink-core/src/main/java/org/apache/flink/api/common/eventtime/BoundedOutOfOrdernessWatermarks.java) · [State TTL](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/fault-tolerance/state/#state-time-to-live-ttl)

## Q10. (!) Late data — стратегии?

```text
Окно [0, 300 000) мс, стандартный EventTimeTrigger, allowed lateness 60 000 мс, задан side output. В окне уже было событие. Два новых события с timestamp 280 000 приходят при watermarks 310 000 и 359 999 мс соответственно. Что произойдёт с каждым?
```

Стандартный `EventTimeTrigger` выдаёт первый результат при watermark ≥ end − 1 мс. Окно в условии срабатывает при 299 999 мс и удаляется при 359 999 мс. При 310 000 мс позднее событие ещё добавится в окно и вызовет повторную выдачу. При 359 999 мс окно уже очищено, поэтому следующее событие попадёт в side output. Это граница окна. Одного сравнения timestamp самой записи с watermark недостаточно.

При `allowed lateness` = 0 окно очищается при основном срабатывании. Запись, которую уже ни одно назначенное окно не примет, по умолчанию отбрасывается. Настроенный side output позволяет сохранить её для анализа или коррекции. Увеличение lateness продлевает жизнь состояния. Повторную выдачу downstream должен уметь применить как обновление, например по ключу (userId, windowStart).

```java
OutputTag<Event> late = new OutputTag<Event>("late-events") {};
var main = events.keyBy(Event::userId)
    .window(TumblingEventTimeWindows.of(Duration.ofMinutes(5)))
    .allowedLateness(Duration.ofMinutes(1))
    .sideOutputLateData(late)
    .reduce((left, right) -> new Event(
        left.userId(), left.timestampMillis(), left.amount() + right.amount()));
DataStream<Event> rejected = main.getSideOutput(late);
```

Фрагмент предполагает входной DataStream<Event> с назначенными timestamps и watermarks и тип Event с полями userId, timestampMillis, amount. Side output читается у результата оконного оператора main.

[Триггеры, allowed lateness и side output](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/windows/#allowed-lateness)

## Q11. (!) Что такое Tumbling windows?

```text
Flink 2.2, event time, размер окна 300 000 мс, смещение 0. Для одного ключа приходят события со временем 299 999 и 300 000 мс до соответствующих watermarks. В какие окна они попадут?
```

**Tumbling window** разбивает время на соседние интервалы одинаковой длины. Интервалы полуоткрытые. Левая граница включена, правая исключена. При смещении 0 timestamp 299 999 мс принадлежит [0, 300 000), а 300 000 мс принадлежит [300 000, 600 000).

```java
var windowed = keyedStream.window(TumblingEventTimeWindows.of(Duration.ofMinutes(5)));
```

Пять минут без перекрытия удобно использовать для отчётных счётчиков. Принадлежность одному окну сама по себе не исключает повторную выдачу из-за late firing или повторную запись при сбое. Для event-time окна момент выдачи зависит от watermark.

[Оконные assigner в Flink 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/windows/#window-assigners)

## Q12. (!) Что такое Sliding windows?

```text
Flink 2.2, event time, длина 5 минут, шаг 2 минуты, смещение 0. Для одного ключа приходит своевременное событие на минуте 6. В каких интервалах оно участвует и сколько агрегатов затронет?
```

**Sliding window** создаёт окна фиксированной длины с заданным шагом. В условии окна стартуют на чётных минутах. Событие на отметке 6 относится к [2, 7), [4, 9) и [6, 11). Окно [0, 5) к этому моменту уже закончилось. Перекрытие возникает при шаге меньше длины. При большем шаге возможны промежутки между окнами.

```java
var windowed = keyedStream.window(
    SlidingEventTimeWindows.of(Duration.ofMinutes(5), Duration.ofMinutes(2)));
```

Один элемент обновляет несколько окон. При reduce или aggregate обычно хранится агрегат для каждого окна, а ProcessWindowFunction без предварительной агрегации хранит его элементы. Скользящие окна подходят для показателя за последние пять минут с обновлением каждые две.

[Оконные assigner и функции](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/windows/)

## Q13. Что такое Session windows?

```text
Flink 2.2, один ключ, event time, gap 15 минут. События с минутами 0, 15 и 31 дошли до соответствующих watermarks. Как образуются сессии, в том числе на границе gap?
```

**Session window** строится из интервалов [timestamp, timestamp + gap), по одному на запись. Flink объединяет окна одного ключа при пересечении или касании. В примере [0, 15) и [15, 30) объединяются в [0, 30), а [31, 46) остаётся отдельным. Граница равенства в этой реализации относится к той же сессии.

```java
var windowed = keyedStream.window(EventTimeSessionWindows.withGap(Duration.ofMinutes(15)));
```

Завершение event-time сессии зависит от watermark и триггера. Если поздняя запись ещё допустима и соединяет две живые сессии, возможна повторная выдача объединённого результата. Сессии полезны для визитов на сайт и серий действий пользователя.

[Окна сессий](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/windows/#session-windows)

## Q14. Что такое Global windows?

```text
По одному ключу приходят 200 записей со значением 1. Нужна выдача суммы на каждой сотой записи. Рассматривается GlobalWindows с инкрементальной агрегацией. Какие настройки определяют момент выдачи и сумму второй выдачи?
```

**GlobalWindows** назначает все записи одного ключа одному окну. Триггер по умолчанию не выдаёт результат. Готовый `CountTrigger.of(100)` выдаёт результат после каждой сотни входов. Для инкрементальной суммы без очистки значения будут 100 и 200, поскольку обычный FIRE сохраняет агрегат. Для независимых пачек используют `PurgingTrigger.of(CountTrigger.of(100))`, тогда выход будет 100 и 100.

```java
var windowed = keyedStream.window(GlobalWindows.create())
    .trigger(PurgingTrigger.of(CountTrigger.of(100)));
```

Этот фрагмент задаёт границы выдачи. Чтобы получить суммы, добавьте reduce или aggregate. Глобальное окно без очистки содержимого опасно при хранении всех записей. Инкрементальная сумма хранит компактный агрегат, но число ключей тоже влияет на объём состояния.

[Global Windows и семантика триггеров](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/windows/)

## Q15. (!) Что такое state в Flink?

```text
Два оператора считают события пользователя. Первый хранит сумму в поле объекта, второй в managed keyed state. Последний завершённый checkpoint содержит значение 7, после него обработано ещё два события. Что восстановится при рестарте с replay?
```

**State** хранит контекст между записями: счётчик по пользователю, сумму окна, последнюю цену или параметры модели. Простой `map` без памяти может обработать запись отдельно. Оператор с состоянием использует результат предыдущих событий.

В примере управляемое keyed state восстанавливается со значением 7. Источник переигрывает две записи, и счётчик снова достигает 9. Обычное поле объекта после перезапуска инициализируется заново, если приложение само не включило его в управляемый снимок. Рабочее состояние может жить в памяти. Долговечность обеспечивает завершённый checkpoint в доступном после сбоя хранилище. Для согласованного восстановления нужны сохранённые позиции и возможность replay.

[Управляемое состояние](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/fault-tolerance/state/) · [Восстановление](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/learn-flink/fault_tolerance/)

## Q16. (!) Чем Keyed state отличается от Operator state?

```text
Перед масштабированием с двух до трёх subtasks job хранит сумму на пользователя и список независимых разделов входного файла на subtask. Оба вида состояния зарегистрированы во Flink. Как меняются владельцы данных при восстановлении?
```

| Тип | Что адресует значение | Что происходит при rescale |
|---|---|---|
| Keyed state | Ключ текущей записи | Key groups распределяются между новыми subtasks |
| Operator state | Экземпляр оператора | Элементы list state распределяются по новым subtasks. Для `union` list state каждая subtask получает весь объединённый список |

Сумму пользователя логично хранить в keyed state, а независимые разделы файла можно хранить как записи списка в operator state. В современных коннекторах Source API восстановление разделов и offsets также опирается на протокол снимков reader и enumerator. Это конкретная реализация источника, а не общее правило о хранении всех Kafka offsets через пользовательский ListState.

Keyed state бывает нескольких видов. `ValueState` хранит значение, `ListState` хранит список, `MapState` даёт обращаться к элементам словаря, `ReducingState` поддерживает однотипную свёртку, `AggregatingState` отделяет вход от результата. Пример функции для keyed-потока строк с userId.

```java
class CountPerUser extends KeyedProcessFunction<String, String, Long> {
    private transient ValueState<Long> count;

    @Override
    public void open(OpenContext context) {
        count = getRuntimeContext().getState(new ValueStateDescriptor<>("count", Types.LONG));
    }

    @Override
    public void processElement(String userId, Context ctx, Collector<Long> out)
            throws Exception {
        Long old = count.value();
        long next = old == null ? 1 : old + 1;
        count.update(next);
        out.collect(next);
    }
}
```

На последовательности ключей alice, bob, alice в одной subtask функция выдаёт 1, 1, 2. При масштабировании сохраняется раздельное значение каждого ключа.

[Keyed state и operator state](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/fault-tolerance/state/)

## Q17. State backends — какие?

```text
Flink 2.2. У TaskManager доступно 4 ГиБ JVM heap и локальный SSD, keyed state занимает около 20 ГиБ, а снимки должны пережить потерю узла. Какие решения требуются для рабочего состояния и для снимков?
```

**State backend** управляет рабочим состоянием и создаёт его снимки. **Checkpoint storage** отвечает за место хранения снимков. Эти решения задаются отдельно.

| Backend Flink 2.2 | Рабочее состояние | Ограничение |
|---|---|---|
| `HashMapStateBackend` | Java-объекты в heap | Размер heap, давление на GC и запас под остальное приложение |
| `EmbeddedRocksDBStateBackend` | Keyed state в локальном RocksDB, с диском и нативными кешами | Диск, native memory, сериализация и I/O |
| `ForStStateBackend` | Данные в удалённом FS с локальным кешем, асинхронный доступ | В 2.2 экспериментальный, ограниченный набор поддерживаемых сценариев |

При 20 ГиБ keyed state и 4 ГиБ heap имеет смысл проверить RocksDB с подходящим SSD. Для восстановления после потери узла задают отдельное долговечное хранилище checkpoints. Фрагмент конфигурации Flink 2.2 с установленным S3 filesystem plugin и настроенными правами.

```yaml
state.backend.type: rocksdb
execution.checkpointing.incremental: true
execution.checkpointing.storage: filesystem
execution.checkpointing.dir: s3://flink-demo/checkpoints
execution.checkpointing.interval: 30 s
```

Выбор backend проверяют на реальном размере и шаблоне доступа. Размер памяти, диск и срок восстановления важнее универсального порога в гигабайтах.

[State Backends](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/state/state_backends/) · [Checkpointing](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/fault-tolerance/checkpointing/)

## Q18. (!) RocksDB state backend — особенности?

```text
Flink 2.2, EmbeddedRocksDBStateBackend с включёнными инкрементальными checkpoints. Между двумя снимками ключи почти не менялись, но compaction переписал несколько SST. Что повлияет на объём новой записи, восстановление и стоимость доступа к state?
```

**`EmbeddedRocksDBStateBackend`** использует встраиваемое LSM-хранилище для keyed state. Основной объём состояния можно держать на локальном диске. Нативные кеши и буферы записи всё равно расходуют память, а чтение и запись требуют сериализации и работы с RocksDB. Снижение нагрузки на JVM heap не даёт гарантии меньшего p99.

При включённом incremental checkpoint Flink переиспользует подходящие неизменившиеся файлы предыдущих снимков. Он загружает новые SST, которые создала запись или compaction. Поэтому небольшой логический объём изменений может привести к большой передаче файлов. Восстановление опирается на набор файлов выбранного снимка, включая переиспользованные. Нельзя считать новый объём записи объёмом полного восстановления.

Для выбора и настройки смотрят на IOPS, задержку обращения к state, managed memory и native memory, compaction, размер и длительность checkpoint и время restore. Компрессия и размер кешей меняют баланс CPU, памяти и диска.

[EmbeddedRocksDBStateBackend](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/state/state_backends/#the-embeddedrocksdbstatebackend)

## Q19. (!) Checkpointing — как работает?

```text
Включён aligned checkpointing с EXACTLY_ONCE. В завершённом снимке следующий Kafka offset равен 42, счётчик равен 7. Offset 42 обработан после снимка, а следующий checkpoint прерван сбоем. Как начнётся восстановление?
```

Завершённый **checkpoint** связывает снимок управляемого состояния с позициями источников. В примере Flink восстанавливает счётчик 7 и продолжает с offset 42. Обработка этой записи после снимка будет повторена. Прерванный checkpoint не становится базой восстановления. Видимость уже сделанной записи в sink определяется отдельно.

1. `CheckpointCoordinator` инициирует снимок. Источники фиксируют свои позиции и выпускают barrier с номером checkpoint.
2. В aligned режиме оператор после первого barrier временно приостанавливает соответствующий входной канал. После barrier на всех входах он фиксирует состояние и передаёт marker дальше.
3. Данные снимка сохраняются в checkpoint storage. Основную запись backend может выполнять асинхронно, пока обработка продолжается.
4. Координатор помечает checkpoint завершённым после получения необходимых подтверждений. При сбое политика перезапуска определяет восстановление из доступного завершённого снимка.

```java
env.enableCheckpointing(60_000);
// CheckpointingMode из org.apache.flink.core.execution.
var config = env.getCheckpointConfig();
config.setCheckpointingConsistencyMode(CheckpointingMode.EXACTLY_ONCE);
config.setMinPauseBetweenCheckpoints(500);
config.setCheckpointTimeout(600_000);
```

Это интервал запуска и границы ожидания, а не обещание успешного снимка ровно каждые 60 секунд. Отдельно требуется пригодное для восстановления хранилище.

[Checkpointing API 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/fault-tolerance/checkpointing/) · [Механизм snapshots](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/learn-flink/fault_tolerance/)

## Q20. (!) Как работает семантика Exactly-once?

```text
Kafka → Flink 2.2 → Kafka. Checkpointing включён, источник может перечитать вход, принимающий клиент читает с read_committed. Job падает после обработки записи, но до завершения следующего checkpoint. Чем отличается исход для KafkaSink EXACTLY_ONCE и обычной записи, видимой сразу?
```

**Exactly-once для управляемого состояния** означает согласованный эффект после восстановления. Запись может обрабатываться повторно. Flink возвращает состояние и позиции входа к одному снимку, поэтому результат повторной обработки заменяет откатившийся эффект. Источник должен поддерживать replay с сохранённой позиции.

**Сквозная гарантия** требует согласовать запись приёмника с checkpoint либо обеспечить идемпотентность именно наблюдаемого эффекта. В примере открытая Kafka-транзакция, связанная с незавершённым checkpoint, невидима при read_committed. При восстановлении запись перечитывается, а читатель получает эффект после фиксации успешного повторного прохода. При немедленной нетранзакционной записи первый результат мог уже стать видимым, и повтор создаст дубль.

Для KafkaSink задают `DeliveryGuarantee.EXACTLY_ONCE` и уникальный transactionalIdPrefix. Срок транзакции и лимит брокера подбирают с запасом под checkpoint и восстановление. Источник должен сохранить нужный диапазон offsets достаточно долго. Обычная доставка at-least-once допускает дубли. Идемпотентный upsert или атомарная дедупликация по устойчивому ID помогают, если они охватывают весь требуемый внешний эффект.

Для JDBC есть отдельный XA-вариант, когда версия коннектора, драйвер и БД поддерживают XA. Документация Flink 2.2 для `JdbcSink.exactlyOnceSink` указывает maxRetries = 0. Коммит БД и произвольный HTTP-вызов из оператора этим автоматически не связываются.

[Kafka sink и транзакции](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/connectors/datastream/kafka/#fault-tolerance) · [JDBC и XA](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/connectors/datastream/jdbc/)

## Q21. (!) Savepoints — отличие от checkpoints?

```text
Запланирована остановка Flink 2.2 для обновления JAR и изменения параллелизма. У stateful-операторов заданы стабильные UID и совместимые сериализаторы. Нужно сохранить выбранный снимок для управляемого восстановления. Как он отличается от снимков при обычном сбое?
```

| Критерий | Checkpoint | Savepoint |
|---|---|---|
| Назначение | Автоматическое восстановление при сбое | Управляемый upgrade, перенос или rescale |
| Создание | Обычно периодически, по конфигурации job | По явной операции CLI или API |
| Хранение | Flink управляет retention. Externalized checkpoint можно сохранить после отмены | Владелец операции выбирает, когда удалить |
| Формат | Оптимизирован для восстановления, может быть инкрементальным | Canonical либо native. Canonical привычнее для переноса между backend |

Для планового обновления в примере подходит остановка с savepoint и восстановление из возвращённого пути. Обычная команда savepoint сама по себе job не останавливает. Масштабирование и изменение кода проверяют по UID операторов, совместимости сериализаторов и ограничениям maxParallelism. Снимок не делает несовместимое изменение состояния обратимым.

```bash
./bin/flink stop --savepointPath s3://flink-demo/savepoints "$JOB_ID"
./bin/flink run -s "$SAVEPOINT_PATH" -p 8 ./newapp.jar
```

Переменная `SAVEPOINT_PATH` содержит путь, возвращённый первой командой. Пример предполагает доступное хранилище и совместимую версию job. При обычном upgrade без намерения финализировать все event-time окна флаг `drain` не добавляют. Для параллельного A/B нужно отдельно развести внешние эффекты и идентификаторы транзакций. Для миграции схемы сначала проверяют совместимость формата state.

[Savepoints и CLI](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/state/savepoints/) · [Сравнение снимков](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/state/checkpoints_vs_savepoints/)

## Q22. Barriers и алгоритм Chandy-Lamport?

```text
У оператора два входных канала A и B. Барьер checkpoint 4 уже пришёл по A, за ним стоит a2. По B ещё идут записи до барьера. Что сохранит или задержит оператор в aligned и unaligned режимах?
```

```mermaid
graph LR
    A["A: a1, барьер 4, a2"] --> OP["Оператор с двумя входами"]
    B["B: b1, b2, барьер 4"] --> OP
```

**Barrier** отмечает границу распределённого снимка. Источники помещают его в каналы по сигналу координатора. В aligned режиме оператор блокирует обработку записей канала A после барьера 4, поэтому a2 ждёт. Оператор продолжает читать B до его барьера, фиксирует локальное состояние на согласованной границе, пересылает барьер и возобновляет A.

В **unaligned** режиме барьер может пройти вперёд относительно данных в буферах. Flink включает необходимые записи в пути в channel state. При восстановлении эти данные тоже воспроизводятся. Это адаптация идеи снимка состояния процессов и каналов из Chandy-Lamport. Такой режим уменьшает ожидание выравнивания под backpressure, но может увеличить снимок, I/O и время восстановления. Для Flink 2.2 нужны режим EXACTLY_ONCE и максимум один одновременный checkpoint.

[Снимки распределённого состояния](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/stateful-stream-processing/) · [Checkpoint под backpressure](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/state/checkpointing_under_backpressure/)

## Q23. (!) Чем различаются DataStream, Table и SQL API?

```text
Поток заказов Flink 2.2 нужно агрегировать по пользователю и публиковать обновления суммы. Другой оператор должен вызывать таймер по ключу и хранить собственное состояние. Как распределить эти задачи между API и что должен принимать приёмник агрегата?
```

**Java DataStream API** даёт явный граф, keyed state и таймеры. **Table API** выражает реляционные операции вызовами методов, **SQL** выражает их запросом. SQL и Table API используют общий planner. Конечные физические планы DataStream и Table/SQL могут различаться, поэтому равенство производительности не гарантируется. В Flink 2.2 отдельный Scala DataStream API уже удалён.

```sql
SELECT userId, SUM(amount) AS total
FROM orders
GROUP BY userId
```

Для неограниченных orders это динамическая таблица. Например, суммы 10 и 15 для alice дают сначала 10, затем 25 как обновление текущей строки. Приёмник должен понимать changelog, в том числе update или upsert по ключу, согласно плану. Для задачи с произвольным state и таймером на ключ подходит KeyedProcessFunction. Table и DataStream можно связать, но при конвертации проверяют схему, временные атрибуты и наличие обновлений.

[Интеграция Table и DataStream](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/table/data_stream_api/) · [Dynamic Tables](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/sql-table-concepts/dynamic_tables/)

## Q24. ProcessFunction — что это?

```text
Событие order создаёт ожидание с event time 12:00:00. Для ключа orderId срок равен 60 секундам, подтверждения ещё нет. Какие действия нужны при watermark 12:00:59 и 12:01:00 и как обработать более раннее подтверждение?
```

**KeyedProcessFunction** обрабатывает отдельные записи и даёт доступ к состоянию и таймерам текущего ключа. В `processElement` для нового заказа функция сохраняет срок ожидания и регистрирует event-time таймер. В `onTimer` она проверяет, что срок всё ещё относится к активному ожиданию, и только тогда выдаёт алерт.

```java
// В processElement после сохранения срока в ValueState<Long>:
long deadline = ctx.timestamp() + 60_000;
ctx.timerService().registerEventTimeTimer(deadline);

// При подтверждении до срока после чтения сохранённого deadline:
ctx.timerService().deleteEventTimeTimer(deadline);
```

При watermark 12:00:59 таймер не готов. При 12:01:00 `onTimer` сработает, если таймер всё ещё зарегистрирован. Подтверждение, обработанное до срабатывания, может удалить таймер и очистить state. Если подтверждение приходит после выдачи, политику коррекции определяет приложение. При остановке watermark проходит больше 60 секунд настенного времени без event-time алерта. Для дедлайна по часам процесса выбирают processing-time таймер. Таймеры снимаются вместе с состоянием и восстанавливаются из checkpoint.

[ProcessFunction и таймеры](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/operators/process_function/)

## Q25. (!) Что такое CEP (Complex Event Processing)?

```text
Для одного ключа приходят START в 00:00, NOISE в 00:01, CHECK в 00:02, TRANSFER в 00:03. Общий лимит 10 минут в event time, watermarks продвигаются. Как повлияет строгая или допускающая пропуски смежность между START и CHECK?
```

**Flink CEP** ищет последовательности событий. Строгая смежность `next` требует подходящей соседней записи, а `followedBy` разрешает пропустить неподходящие. В показанной последовательности NOISE разрывает строгую связь START → CHECK. При `followedBy` между START и CHECK и остальных заданных условиях совпадение включает START, CHECK и TRANSFER.

Пример ядра Java-паттерна для Flink CEP 2.2. Вход `KeyedStream`<Event,String> имеет назначенные timestamps и watermarks. У Event есть метод kind(), eq возвращает условие SimpleCondition<Event>, сравнивающее kind с заданной строкой.

```java
var pattern = Pattern.<Event>begin("start")
    .where(eq("START"))
    .followedBy("check").where(eq("CHECK"))
    .next("transfer").where(eq("TRANSFER"))
    .within(Duration.ofMinutes(10));
var matches = CEP.pattern(events, pattern)
    .select(match -> match.get("transfer").get(0).kind());
```

При продвижении watermark за события пример выдаст значение TRANSFER. CEP хранит частичные совпадения. Ограничение `within`, стратегия после совпадения и число однотипных событий влияют на число кандидатов и размер состояния. Сценарии включают антифрод, мониторинг и разбор clickstream.

[Flink CEP 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/libs/cep/)

## Q26. (!) Backpressure в Flink?

```text
В UI Flink 2.2 source и map проводят много времени под backpressure, sink почти всё время занят. Средний вход 6 000 записей/с, приёмник подтверждает 4 000 записей/с. Lag Kafka растёт. Где проверять возможную причину?
```

```mermaid
graph LR
    K["Kafka · вход 6000/с"] --> S["Source · высокий backpressure"]
    S --> M["Map · высокий backpressure"]
    M --> D["Sink · высокая занятость"]
    D --> R["Приёмник · 4000 подтверждений/с"]
```

**Backpressure** ограничивает отправителя, когда следующий этап не успевает принять данные. В сетевом обмене доступность буферов и кредитов ограничивает передачу. Если sink подтверждает примерно 4 000 записей/с при постоянном входе 6 000, в устойчивом режиме разница около 2 000 записей/с накапливается перед job или в источнике. Смена размеров буферов не увеличивает скорость внешней системы.

Здесь первым проверяют sink и его зависимость. Большой `backPressuredTimeMsPerSecond` у `map` показывает, что downstream тормозит отправку. Сравните `busyTimeMsPerSecond`, `idleTimeMsPerSecond`, метрики приёмника, распределение по subtasks и lag источника. Проверяйте рост очереди, timeout checkpoint и skew. Дальше решение зависит от ограничения: ускорить запись, увеличить параллелизм при наличии ресурса у приёмника или снизить входную нагрузку.

Механизм обратного давления сам по себе не выбрасывает записи. Общая сохранность зависит от источника, retention, checkpoint и sink. При лаге дольше Kafka retention нужные данные могут стать недоступны для replay.

[Диагностика backpressure](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/monitoring/back_pressure/)

## Q27. Parallelism — как настраивать?

```text
У Kafka-топика шесть партиций. Для job задан parallelism=8, одному map задано 4, stateful-оператору задан maxParallelism=128. Других переопределений нет, слотов достаточно. Сколько экземпляров запускается и где различаются фактическая работа и верхняя граница масштабирования?
```

**Parallelism** задаёт число subtasks оператора. Настройка оператора имеет приоритет над значением job. Источник и stateful-оператор наследуют значение 8. У `map` четыре subtask. Для шести доступных партиций Kafka одновременно чтением этих партиций заняты максимум шесть reader subtasks. Увеличение до восьми полезно только при других ограничениях или дополнительных партициях.

```java
env.setParallelism(8);
var normalized = input.map(String::trim).setParallelism(4);
var aggregates = normalized.keyBy(value -> value)
    .process(new CountPerUser())
    .setMaxParallelism(128);
```

Здесь CountPerUser берётся из Q16. `maxParallelism` ограничивает горизонтальное масштабирование этого keyed-оператора и определяет число key groups. Значение 128 не запускает 128 subtasks. При восстановлении обычное изменение parallelism в границах поддерживается. Явное изменение `maxParallelism` исходного keyed state создаёт несовместимость при восстановлении, один savepoint её не устраняет.

Стартовую настройку проверяют по пропускной способности, CPU и памяти, источникам, skew и возможностям приёмника. Слоты, ядра и партиции измеряют разные ограничения.

[Parallel Execution](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/datastream/execution/parallel/)

## Q28. Network buffering и chains?

```text
У Flink 2.2 chaining включён. Source, map, filter и sum имеют parallelism 4, одну группу slot sharing и допускают chaining. Между source/map и map/filter связь forward, между filter и sum стоит keyBy. Где возможна цепочка и где нужны буферы обмена?
```

**Operator chaining** соединяет совместимые операторы в одну task, исполняемую одним потоком. Для показанного графа возможна цепочка source → `map` → filter. После `keyBy` связь меняется с forward на распределение по ключу, поэтому sum выполняется в другой цепочке. Равный параллелизм только одно из условий: важны способы передачи, slot sharing group и настройки chaining.

Внутри цепочки нет сетевого обмена между операторами, но передача может включать копирование, например при выключенном object reuse. Между tasks применяются buffers для передачи, в том числе при локальном размещении. Обмен сериализованными записями и заполненные буферы учитывают при диагностике backpressure.

```java
var normalized = input.map(String::trim).disableChaining();
```

Разрыв цепочки иногда полезен при диагностике или для изоляции дорогого оператора, но добавляет обмен. Network memory настраивается параметрами `taskmanager.network.memory.*`, а время сброса буфера влияет на баланс задержки и пропускной способности. Настройки сравнивают на целевой нагрузке.

[Задачи и chaining](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/flink-architecture/#tasks-and-operator-chains) · [Network memory](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/deployment/config/)

## Q29. (!) Когда выбирать Flink вместо Spark Streaming?

```text
Два проекта. В A непрерывный антифрод с состоянием по ключу и целевым p99 80 мс. В B уже работает Spark, нужно переиспользовать SQL для пакетного и потокового расчёта, допустимы секунды. Как выбирать движок и как проверить задержку?
```

В проекте **A** разумно первым проверить Flink. Непрерывная обработка, keyed state, таймеры и CEP позволяют строить реакцию на события без обязательного micro-batch. Целевой p99 80 мс остаётся требованием проекта. Его проверяют по времени от входа до видимости результата на репрезентативной нагрузке, с реальными watermark, checkpoint и sink. Например, транзакционный KafkaSink может сделать вывод видимым только на checkpoint, даже когда оператор обработал запись гораздо раньше.

В проекте **B** Spark Structured Streaming может дать меньше эксплуатационной работы за счёт общей инфраструктуры и Spark SQL. Пакетный режим есть и у Flink. При выборе важны существующие пайплайны, требуемый коннектор, характер состояния и допустимое время восстановления. Сквозной exactly-once проверяют для конкретной пары источник и приёмник у обоих движков.

[Модель Flink 2.2](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/concepts/overview/) · [Spark Structured Streaming 4.0.1](https://spark.apache.org/docs/4.0.1/streaming/index.html)

## Q30. (!) Где Flink в production?

```text
Команда строит поток кликов и заказов, где результат нужен до завершения суточной выгрузки. Варианты нагрузки: сессии, агрегации, последовательности событий и перерасчёт архива. Где Flink даёт преимущество и какие свойства нагрузки его объясняют?
```

Flink используют для непрерывного расчёта: оперативных метрик, сессий, последовательностей событий, обновления признаков и ETL. Для кликов и заказов он может поддерживать состояние по пользователю, привязывать расчёт к времени события и обновлять результат в течение дня. Пересчёт архива тоже возможен на bounded-входе. Он отличается требованиями ко времени выдачи и может использовать режим BATCH.

Из опубликованных кейсов Apache Flink описывает, как Alibaba применяла Blink для ранжирования поиска в реальном времени. Netflix описывает использование Flink для обработки событий при построении распределённого графа и интеграцию с Kafka и хранилищами. В финтехе естественный сценарий для движка такого типа связан с обнаружением последовательностей операций, когда реакция нужна до закрытия пакетного отчёта.

[Кейсы Apache Flink](https://flink.apache.org/what-is-flink/powered-by/) · [Как Netflix обрабатывает поток для распределённого графа](https://netflixtechblog.com/how-and-why-netflix-built-a-real-time-distributed-graph-part-1-ingesting-and-processing-data-80113e124acc)

## Q31. Какие минусы Flink?

```text
Команда уже поддерживает Spark, а новая Flink job должна хранить ключевое состояние и обновляться с сохранением данных. Python-коннектор и поведение sink после сбоя ещё не проверены. Какие расходы и риски сравнить до выбора?
```

У stateful streaming есть цена эксплуатации. Команде нужно разобраться с event time, watermarks, отставанием и восстановлением. При обновлении поддерживают стабильные UID, совместимость сериализаторов и процедуру отката. Для большого state отдельно измеряют диск и память, длительность checkpoint и restore. Для sink проверяют поведение при прерывании между записью и фиксацией снимка.

При сравнении со Spark оценивают конкретные возможности. Если команда уже использует Spark SQL и MLlib, перенос означает новые инструменты и поддержку двух стеков. Для PyFlink проверяют нужный API, доступность и совместимость коннектора, зависимости Python на исполнителях и накладные расходы между языковыми средами. Количество пакетов и общий рейтинг зрелости не заменяют такой проверки.

В примере пригодность Flink подтверждают тестом коннектора и тренировочным восстановлением из снимка. Если обязательный sink не даёт требуемого результата после сбоя, это ограничение архитектуры остаётся и при хорошем p99.

[Совместимость коннекторов Flink](https://flink.apache.org/downloads/) · [Подготовка stateful-обновления](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/ops/state/savepoints/) · [PyFlink](https://nightlies.apache.org/flink/flink-docs-release-2.2/docs/dev/python/overview/)

## See also

- [Apache Spark](apache-spark-interview.md) (сравнение движков)
- [Kafka Streams](kafka-streams-interview.md) (другая JVM streaming opция)
- [Stream Processing](stream-processing-interview.md) (концепции)
- [Apache Kafka](../messaging/kafka-interview.md) (источник и приёмник)
- [Apache Airflow](apache-airflow-interview.md) (оркестрация задач)
- [Event-driven паттерны](../architecture/event-driven-patterns-interview.md) (концепции CEP)
- [Scala](../programming-languages/scala/scala-interview.md) (JVM-язык, в Flink 2.x используется Java API)
- [Микросервисы](../architecture/microservices-interview.md) (интеграция сервисов)
- [Распределённые системы](../architecture/distributed-systems-interview.md) (Chandy-Lamport)
- [Performance Testing](../performance/performance-testing-interview.md) (измерение производительности)
- [Memory Management](../performance/memory-management-interview.md) (RocksDB, off-heap)
- [JVM](../jvm/jvm-interview.md) (Flink на JVM)

- [Apache Spark](apache-spark-interview.md)
- [Data Lake и Lakehouse](data-lake-lakehouse-interview.md)
- [Data Warehousing](data-warehousing-interview.md)
- [dbt](dbt-interview.md)
- [Kafka Streams](kafka-streams-interview.md)
