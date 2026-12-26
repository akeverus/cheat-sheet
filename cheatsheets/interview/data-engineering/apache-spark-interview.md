---
title: "Вопросы на собеседовании: Apache Spark"
description: "Apache Spark: RDD, DataFrame, Dataset, Catalyst optimizer, Tungsten, lazy evaluation, partitioning, shuffle, caching, Spark Streaming, Structured Streaming, joins, broadcast, скос (skew)"
tags:
  - interview
  - data-engineering
  - apache-spark-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Apache Spark"
  - "Apache Spark interview"
  - "Spark interview"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Apache Spark`

Apache Spark выполняет распределённые вычисления над пакетными и потоковыми данными. Примеры используют Spark Classic 4.0.1 и Scala 2.13, если не указан PySpark. Batch, Structured Streaming micro-batch и экспериментальный Continuous Processing рассматриваются отдельно.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Apache Spark Documentation](https://spark.apache.org/docs/4.0.1/)
- [Spark Programming Guide](https://spark.apache.org/docs/4.0.1/rdd-programming-guide.html)
- [Spark SQL Guide](https://spark.apache.org/docs/4.0.1/sql-programming-guide.html)
- [Structured Streaming Guide](https://spark.apache.org/docs/4.0.1/streaming/index.html)
- [Архитектура кластера Apache Spark](https://spark.apache.org/docs/4.0.1/cluster-overview.html)
- [Spark Performance Tuning](https://spark.apache.org/docs/4.0.1/sql-performance-tuning.html)
- [Tungsten Project](https://databricks.com/glossary/tungsten)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Apache Spark?](#q1--что-такое-apache-spark)
- [Q2. (!) Чем Spark отличается от Hadoop MapReduce?](#q2--чем-spark-отличается-от-hadoop-mapreduce)
- [Q3. (!) Архитектура Spark — Driver, Executor, Cluster Manager?](#q3--архитектура-spark--driver-executor-cluster-manager)
- [Q4. Cluster managers — какие?](#q4-cluster-managers--какие)

**RDD**
- [Q5. (!) Что такое RDD?](#q5--что-такое-rdd)
- [Q6. (!) Чем отличаются Transformations и Actions?](#q6--чем-отличаются-transformations-и-actions)
- [Q7. (!) Lazy evaluation в Spark?](#q7--lazy-evaluation-в-spark)
- [Q8. (!) Lineage — что это и зачем?](#q8--lineage--что-это-и-зачем)
- [Q9. Чем отличаются Wide и Narrow transformations?](#q9-чем-отличаются-wide-и-narrow-transformations)

**DataFrame / Dataset**
- [Q10. (!) Чем отличаются DataFrame, Dataset и RDD?](#q10--чем-отличаются-dataframe-dataset-и-rdd)
- [Q11. (!) Как работает Catalyst Optimizer?](#q11--как-работает-catalyst-optimizer)
- [Q12. Tungsten — что это?](#q12-tungsten--что-это)
- [Q13. Как работают Spark SQL queries?](#q13-как-работают-spark-sql-queries)

**Partitioning и Shuffle**
- [Q14. (!) Что такое partition в Spark?](#q14--что-такое-partition-в-spark)
- [Q15. (!) Что такое shuffle?](#q15--что-такое-shuffle)
- [Q16. (!) Как минимизировать shuffle?](#q16--как-минимизировать-shuffle)
- [Q17. Чем отличаются coalesce и repartition?](#q17-чем-отличаются-coalesce-и-repartition)
- [Q18. (!) Data skew — как решать?](#q18--data-skew--как-решать)

**Joins**
- [Q19. (!) Какие типы joins в Spark?](#q19--какие-типы-joins-в-spark)
- [Q20. (!) Broadcast join — когда применяется?](#q20--broadcast-join--когда-применяется)
- [Q21. Чем отличается sort-merge join от hash join?](#q21-чем-отличается-sort-merge-join-от-hash-join)

**Caching и Persistence**
- [Q22. (!) Чем отличается cache() от persist()?](#q22--чем-отличается-cache-от-persist)
- [Q23. Какие бывают storage levels?](#q23-какие-бывают-storage-levels)
- [Q24. (!) Когда стоит кэшировать?](#q24--когда-стоит-кэшировать)

**Spark SQL и DataFrame API**
- [Q25. (!) Window functions в Spark?](#q25--window-functions-в-spark)
- [Q26. (!) Что такое UDF (User Defined Functions)?](#q26--что-такое-udf-user-defined-functions)
- [Q27. Spark SQL vs DataFrame API — производительность?](#q27-spark-sql-vs-dataframe-api--производительность)

**Streaming**
- [Q28. (!) Чем отличаются Spark Streaming и Structured Streaming?](#q28--чем-отличаются-spark-streaming-и-structured-streaming)
- [Q29. (!) Что такое micro-batch?](#q29--что-такое-micro-batch)
- [Q30. (!) Watermark и late data?](#q30--watermark-и-late-data)
- [Q31. Что такое Continuous Processing mode?](#q31-что-такое-continuous-processing-mode)

**Performance**
- [Q32. (!) Spark UI — что смотреть?](#q32--spark-ui--что-смотреть)
- [Q33. Что такое AQE (Adaptive Query Execution)?](#q33-что-такое-aqe-adaptive-query-execution)
- [Q34. (!) Какие частые проблемы в production Spark?](#q34--какие-частые-проблемы-в-production-spark)
- [Q35. PySpark vs Spark Scala — производительность?](#q35-pyspark-vs-spark-scala--производительность)

## Q1. (!) Что такое Apache Spark?

```text
Команда на Spark 4.0.1 читает Parquet из общего хранилища, считает агрегаты на нескольких узлах и записывает итоговую таблицу. Где в этой схеме находится Spark и за что он отвечает?
```

Spark исполняет распределённые вычисления. Он строит задачи по партициям и запускает их на доступных исполнителях. Входные и выходные данные могут храниться за пределами приложения, например в Parquet на HDFS или в объектном хранилище.

В одном проекте доступны пакетная обработка через RDD и Spark SQL, Structured Streaming для потоков, MLlib и GraphX. Есть API на Scala, Java, Python и R, с разным покрытием по библиотекам. Spark работает на JVM, а PySpark также может запускать Python workers. Трансформации позволяют отложить вычисление, а кэширование даёт возможность повторно использовать материализованные партиции. Shuffle, нехватка памяти и запись результата всё равно могут приводить к дисковому вводу-выводу.

## Q2. (!) Чем Spark отличается от Hadoop MapReduce?

```text
Три последовательные итерации используют один и тот же дорогой промежуточный набор. В Hadoop MapReduce каждая итерация представляет отдельный job. Spark может переиспользовать набор в одном приложении. Какие чтения и записи будут различаться?
```

В цепочке отдельных MapReduce jobs результат одного job обычно записан в файловую систему, например HDFS, и прочитан следующим. Внутри job вывод mapper для reducer проходит свой shuffle, обычно через локальные файлы mapper. Spark может выполнить последовательные узкие операции в одном stage и по запросу сохранить общий промежуточный набор между итерациями.

В трёх итерациях после первого вычисления закэшированный набор может дать два повторных чтения из кэша. Потерянные блоки или блоки, которые не удалось сохранить, могут потребовать повторного вычисления. Spark тоже пишет shuffle-файлы и использует диск при spill. Выигрыш зависит от объёма переиспользованных данных, памяти, сети и плана. API Map/Reduce ориентирован на пакетные jobs, а Spark предлагает также DataFrame, SQL, потоковый API и MLlib. [Руководство MapReduce 3.4.2](https://hadoop.apache.org/docs/r3.4.2/hadoop-mapreduce-client/hadoop-mapreduce-client-core/MapReduceTutorial.html)

## Q3. (!) Архитектура Spark — Driver, Executor, Cluster Manager?

```text
Приложение Spark 4.0.1 запущено в YARN cluster mode. Один процесс содержит SparkContext, YARN выделяет контейнеры, в двух рабочих процессах идут задачи чтения, один хранит кэш. Кто планирует работу и что произойдёт при потере рабочего процесса?
```

Driver с `SparkContext` преобразует работу в jobs, stages и tasks и назначает задачи executors. Cluster manager выделяет ресурсы приложения, в этом примере через YARN. Executors выполняют задачи, хранят блоки кэша и передают driver статусы и результаты. На одном узле могут работать несколько процессов, а число одновременных задач зависит от выделенных ресурсов и требований задач.

```mermaid
flowchart LR
    P["Процесс с SparkContext"] --- M["YARN"]
    M --- C1["Контейнер A"]
    M --- C2["Контейнер B"]
    P --- C1
    P --- C2
    C1 --- T1["Чтение партиции 1"]
    C2 --- T2["Чтение партиции 2"]
```

При потере executor Spark может перепланировать задачи и восстановить потерянные блоки из доступных зависимостей. Потеря driver завершает текущую попытку приложения. Перезапуск зависит от менеджера и настроек, а восстановление результатов streaming требует совместимого checkpoint и соблюдения контракта source и sink.

## Q4. Cluster managers — какие?

```text
Для Spark 4.0.1 есть три среды: готовый Hadoop-кластер, Kubernetes и ноутбук с двумя потоками для теста. Дополнительно рассматривают встроенный менеджер выделенного кластера и инструкцию для Mesos от Spark 3.2. Что подходит каждой среде?
```

Spark 4.0.1 поддерживает встроенный Standalone, YARN и Kubernetes. На готовом Hadoop-кластере обычно используют YARN, на Kubernetes driver и executors размещаются в pod. `local[2]` запускает тесты локально с двумя рабочими потоками без выделенного cluster manager. Mesos объявлен устаревшим в Spark 3.2 и удалён в 4.0.

В примере YARN запускает driver в кластере. Приложение упаковано в JAR с главным классом `example.BatchApp`, динамическое выделение executors отключено.

```bash
spark-submit \
  --class example.BatchApp \
  --master yarn \
  --deploy-mode cluster \
  --conf spark.dynamicAllocation.enabled=false \
  --num-executors 10 \
  --executor-memory 4g \
  --executor-cores 2 \
  myapp.jar
```

[Миграция Spark Core](https://spark.apache.org/docs/4.0.1/core-migration-guide.html)

## Q5. (!) Что такое RDD?

```scala
val base = sc.parallelize(Seq(1, 2, 3, 4, 5), 2)
val doubled = base.map(_ * 2)
val total = doubled.reduce(_ + _)
```

RDD (Resilient Distributed Dataset) представляет неизменяемую распределённую коллекцию с партициями. В листинге `map` описывает новый RDD. `reduce` запускает вычисление и возвращает `30`. Исходная коллекция остаётся прежней. Изменяемые объекты внутри элементов всё равно остаются изменяемыми по правилам языка.

Spark может пересчитать потерянную партицию из зависимостей при доступном источнике. Хранение вычисленных блоков между actions задаётся через `persist`, уровень может включать память и диск. RDD подходит там, где нужен контроль над partitioner, заданиями на партицию или обработкой произвольных объектов. Декларативные операции с колонками обычно удобнее в DataFrame, где Spark видит схему и выражения.

## Q6. (!) Чем отличаются Transformations и Actions?

```scala
val rdd = sc.parallelize(Seq("ok", "error"), 2)
val selected = rdd.filter(_.contains("error"))
val upper = selected.map(_.toUpperCase(java.util.Locale.ROOT))
val size = upper.count()
val result = upper.collect()
```

`filter` и `map` строят зависимости, а `count` и `collect` требуют вычисления. В примере driver получает `1` и массив со строкой `ERROR`. При отсутствии кэша второй action обычно снова вычисляет необходимые партиции. Действие также может записывать результат во внешнее хранилище, как `saveAsTextFile`.

`collect()` загружает весь результат в driver. Большой результат может превысить `spark.driver.maxResultSize` или доступную память. Для нескольких строк подходит `take(n)`, для передачи большого результата обычно используют распределённую запись.

## Q7. (!) Lazy evaluation в Spark?

```text
Spark Classic 4.0.1, batch. В локальном Parquet есть id, age, name; схема передана явно.
val q = spark.read.schema("id LONG, age INT, name STRING")
  .parquet("input/people").filter("age > 18").select("id", "name")
q.show(20)
```

Spark откладывает обработку строк до action. `show(20)` требует данные и запускает нужную часть плана. Проверка пути, анализ выражений и чтение метаданных могут произойти раньше. Например, чтение Parquet без переданной схемы может потребовать чтения метаданных для её определения.

Catalyst видит фильтр и список колонок сразу. Он может исключить лишние колонки и передать поддерживаемый фильтр источнику. Поддержка источника и формат данных определяют, сколько ввода-вывода реально удастся исключить. В RDD последовательность узких зависимостей также может исполняться в одном stage, но Catalyst не переписывает тела RDD-функций.

## Q8. (!) Lineage — что это и зачем?

```text
RDD читает неизменяемые данные из доступного общего хранилища. После map и filter сохранены три блока. Executor с блоком второй партиции погиб, реплик нет, остальные блоки доступны. Следующий action запрашивает все три партиции.
```

Lineage хранит зависимости RDD и операции, позволяющие заново вычислить блоки. При узких зависимостях в данном примере Spark может пересчитать вторую партицию и взять две сохранившиеся из кэша. Если потеряны нужные shuffle-блоки, может потребоваться повтор части предыдущего stage.

Пересчёт предполагает доступные исходные данные и воспроизводимые операции. Репликация кэша, например через `MEMORY_ONLY_2`, уменьшает вероятность пересчёта отдельных блоков. Надёжный RDD checkpoint обрывает длинную цепочку зависимостей после записи в checkpoint directory. Логический план Catalyst описывает запрос SQL и служит другой цели.

## Q9. Чем отличаются Wide и Narrow transformations?

```text
RDD[(String, Int)] без partitioner. P0 содержит (a,1), (b,2), P1 содержит (a,3), (b,4). Сравните mapValues(_ + 1) и reduceByKey(_ + _) с HashPartitioner(2).
```

До преобразования обе партиции содержат записи с одинаковыми ключами.

```mermaid
flowchart LR
    A["P0: (a,1), (b,2)"]
    B["P1: (a,3), (b,4)"]
```

При `mapValues` каждая выходная партиция вычисляется из соответствующей входной. Узкая зависимость позволяет выполнить несколько операций одним pipeline внутри stage. При `reduceByKey` два значения ключа `a` и два значения ключа `b` надо свести вместе. Возникает shuffle, который разделяет stages. Результат редукции содержит `(a,4)` и `(b,6)`.

```mermaid
flowchart LR
    A["P0: a=1, b=2"] --> M0["mapValues: a=2, b=3"]
    B["P1: a=3, b=4"] --> M1["mapValues: a=4, b=5"]
    A --> R["reduceByKey: a=4, b=6"]
    B --> R
```

В узкой зависимости вклад каждой родительской партиции ограничен дочерними партициями, которым она назначена. При shuffle входная партиция может направить записи в разные выходы. Название операции само по себе не доказывает новый обмен. Например, `reduceByKey` может переиспользовать совместимый partitioner, а `join` двух RDD с нужным одинаковым partitioner может обойтись без нового shuffle.

## Q10. (!) Чем отличаются DataFrame, Dataset и RDD?

```text
Spark Classic 4.0.1, Scala 2.13. User(name: String, age: Int) представлен как RDD[User], Dataset[User] и DataFrame. В каких API компилятор обнаружит опечатку u.agge в типизированной лямбде и когда разрешается строковое имя колонки "agge"?
```

RDD содержит типизированные объекты, но его произвольные `map` и `filter` не анализируются Catalyst. DataFrame в Scala представляет собой `Dataset[Row]` со схемой. Строковое имя колонки разрешается в ходе анализа запроса, и опечатку Scala-компилятор не обнаружит. У типизированного `Dataset[User]` encoder связывает объект со схемой. В лямбде `_.age` имя поля проверяется компилятором, а `ds.select("agge")` остаётся операцией с колонкой, которую проверяет Spark.

```scala
import spark.implicits._

case class User(name: String, age: Int)
val ds = Seq(User("Ana", 19), User("Bo", 17)).toDS()
val df = ds.toDF()
val rdd = ds.rdd

ds.filter(_.age > 18).map(_.name).collect().toList
df.filter("age > 18").select("name").show()
rdd.filter(_.age > 18).map(_.name).collect().toList
```

Во всех трёх случаях получается имя `Ana`. Catalyst видит колоночное выражение `age > 18` в DataFrame, а тело произвольной типизированной функции для него непрозрачно. В PySpark программный API Spark SQL представлен DataFrame, типизированного API Dataset из Scala/Java там нет.

## Q11. (!) Как работает Catalyst Optimizer?

```text
Spark 4.0.1, batch. users(name, age, country, biography) зарегистрирована поверх Parquet. Запрос выбирает name с условием age > 18 AND country = 'US'. Какие стадии видны в EXPLAIN EXTENDED и где используются схема и статистика?
```

Парсер переводит SQL в неразрешённый логический план. Анализатор связывает таблицу и колонки со схемой. Логический оптимизатор применяет правила, например свёртку констант и удаление неиспользуемых колонок. Физический планер выбирает операторы исполнения, в том числе стратегию соединения на основе типа, статистики и параметров. При поддержке источника часть предикатов передаётся чтению. Whole-stage code generation используется на этапе исполнения для совместимых физических операторов.

```sql
EXPLAIN EXTENDED
SELECT name FROM users WHERE age > 18 AND country = 'US'
```

В оптимизированном плане и схеме чтения ожидаются только нужные запросу колонки. В физическом плане следует искать `ReadSchema` и `PushedFilters` у Parquet scan, если используется файловый источник V1. Остаточный фильтр может сохраниться даже при наличии pushed filters.

## Q12. Tungsten — что это?

```text
Spark 4.0.1, batch DataFrame. В explain("codegen") виден общий участок для фильтра и проекции. spark.memory.offHeap.enabled=false. Какие оптимизации исполнения здесь возможны и зачем они нужны?
```

Project Tungsten появился в истории Spark как работа над снижением накладных расходов JVM. В SQL-движке этому служат компактное бинарное представление строк, учёт локальности CPU-кэша и whole-stage code generation для совместимых операторов. Например, фильтр и проекция могут исполняться в одном сгенерированном коде с меньшим числом промежуточных объектов.

Бинарное представление и генерация кода применимы и при выключенной off-heap памяти. Использование off-heap зависит от типа операции и конфигурации. Кроме того, границы вроде `Exchange` или несовместимого оператора могут разделить области codegen. Оптимизация логического плана относится к Catalyst, а улучшения представления и исполнения сами по себе не гарантируют кратного ускорения. [Настройки Spark](https://spark.apache.org/docs/4.0.1/configuration.html#memory-management) · [WholeStageCodegenExec 4.0.1](https://github.com/apache/spark/blob/v4.0.1/sql/core/src/main/scala/org/apache/spark/sql/execution/WholeStageCodegenExec.scala)

## Q13. Как работают Spark SQL queries?

```text
В Spark Classic 4.0.1 DataFrame people содержит ("Ana",19) и ("Bo",17) с колонками name и age. Его регистрируют методом createOrReplaceTempView("users"). Что вернёт SELECT name, age FROM users WHERE age > 18 и кто увидит users?
```

Spark SQL анализирует SQL-строку и затем использует тот же движок запросов, что и DataFrame API. Временное представление принадлежит создавшей его `SparkSession`. Оно даёт имя логическому плану и само по себе не сохраняет строки как таблицу общего каталога.

```scala
import spark.implicits._

val people = Seq(("Ana", 19), ("Bo", 17)).toDF("name", "age")
people.createOrReplaceTempView("users")
spark.sql("SELECT name, age FROM users WHERE age > 18").show()
spark.table("users").filter($"age" > 18).select("name", "age").show()
```

Оба запроса возвращают `(Ana,19)`. `write.saveAsTable` сохраняет данные как таблицу по правилам настроенного каталога и формата. Доступ из другого приложения зависит от совместного каталога и хранилища.

## Q14. (!) Что такое partition в Spark?

```text
Batch RDD имеет 10 партиций. Stage обрабатывает все партиции, доступны 4 task slots, каждый task требует один slot. Спекуляция выключена, отказов нет. Сколько задач может выполняться одновременно?
```

В этом stage будет 10 задач. В каждый момент одновременно могут идти до четырёх, остальные ждут свободных слотов. При повторе после сбоя или speculative execution у одной партиции возможны несколько task attempts. Один executor может исполнять несколько задач.

```scala
val rdd = sc.parallelize(1 to 1000, 10)
rdd.getNumPartitions
```

Результат `10` задан явно. Для файлового DataFrame число входных партиций зависит от формата, размеров и разбиения файлов и конфигурации чтения. В SQL размер и число партиций после shuffle могут меняться через AQE. Слишком мало партиций оставляют свободные слоты и увеличивают задачи, а слишком много дробят работу и увеличивают расходы планировщика. Начальную оценку уточняют по длительности задач, объёму данных и spill.

## Q15. (!) Что такое shuffle?

```text
Два map task читают P0 = [(a,1),(b,2)] и P1 = [(a,3),(b,4)]. В batch Spark применяется groupByKey с новым HashPartitioner. Часть map-блоков находится на другом узле. Как каждый reduce task получит записи для своих ключей?
```

Shuffle перераспределяет записи, чтобы потребитель получил свою партицию от всех производителей. В типичной реализации Spark map task вычисляет целевой номер партиции и записывает блоки. Reduce task читает относящиеся к нему блоки от каждого map task. Блоки на том же узле могут читаться локально, удалённые требуют передачи по сети. В примере группы содержат значения `a: 1,3` и `b: 2,4`, без гарантии порядка.

Стоимость складывается из сериализации, записи, чтения, передачи, ожидания fetch и работы с буферами. При нехватке памяти сортировка или агрегация может дополнительно использовать spill. В Spark UI сравнивают объём и время передачи. Фиксированного коэффициента замедления для всех shuffle нет.

## Q16. (!) Как минимизировать shuffle?

```text
В batch RDD P0 содержит 100 записей (a,1), P1 ещё 100 таких записей. Partitioner отсутствует. Нужна только сумма по ключу, исходные значения для дальнейшей логики не используются. Как уменьшить объём shuffle?
```

Используйте `reduceByKey` с ассоциативной и коммутативной функцией. Суммы можно объединить локально на каждом map task. Для этих данных после локальной агрегации достаточно передать по одному частичному результату на партицию, итог `(a,200)`. `groupByKey` перед последующим `sum` переносит исходные значения.

```scala
val pairs = sc.parallelize(Seq.fill(200)(("a", 1)), 2)
val grouped = pairs.groupByKey().mapValues(_.sum)
val combined = pairs.reduceByKey(_ + _)
```

В DataFrame можно сократить вход `Exchange` фильтром, проекцией или ранней агрегацией, если она сохраняет смысл запроса. Broadcast небольшой стороны может убрать shuffle большой стороны. Для RDD одинаковые совместимые partitioners позволяют переиспользовать раскладку. В SQL граница зависит от физических требований оператора и свойств входного плана. Вставленный вручную `repartition` сам требует shuffle при необходимости перераскладки, поэтому сравнивают планы и метрики.

## Q17. Чем отличаются coalesce и repartition?

```text
Spark Classic 4.0.1, batch DataFrame с 12 партициями, AQE выключен. Есть три запроса к одному входу: coalesce(4), coalesce(20), repartition(20). Что изменится в числе партиций и плане каждого запроса?
```

`coalesce(4)` объединяет группы входных партиций без нового shuffle. `coalesce(20)` сохраняет 12, потому что DataFrame `coalesce` не увеличивает число партиций. `repartition(20)` перераспределяет строки через `Exchange` и создаёт 20 партиций. `repartition(20, col("country"))` распределяет по хэшу ключа. Популярное значение может перегрузить одну партицию. Равный объём байтов и ненулевое число строк во всех партициях не гарантируются.

```scala
spark.conf.set("spark.sql.adaptive.enabled", "false")
val df = spark.range(0, 120, 1, 12)
Seq(df.coalesce(4), df.coalesce(20), df.repartition(20))
  .map(_.rdd.getNumPartitions)
```

Результат `Seq(4, 12, 20)`. Ранний `coalesce(1)` может резко снизить параллелизм вычисления. Число файлов при записи зависит также от формата, пустых партиций и настроек sink. В RDD API у `coalesce` отдельно есть параметр `shuffle`, поэтому вывод про DataFrame нельзя переносить на `rdd.coalesce(n, shuffle = true)`.

## Q18. (!) Data skew — как решать?

```text
Batch Spark 4.0.1. В таблице events один ключ получает 90% строк. Для агрегации нужна сумма целочисленного amount, event_id уникален. Частичные и итоговые суммы помещаются в BIGINT. В отдельном запросе есть inner equi-join с компактным справочником, помещающимся в память driver и executors. Какие меры подходят каждому запросу?
```

При перекосе один task может обрабатывать намного больше данных, чем остальные. В Spark UI это видно по распределению длительности, shuffle read и spill по задачам. Для суммы сначала проверьте частичную агрегацию Spark. Если крупный ключ всё ещё даёт длинный хвост, можно распределить его по дополнительному полю, затем сложить частичные суммы. Исходный ключ сохраняется в отдельной колонке.

```scala
import org.apache.spark.sql.functions._

val partial = events
  .withColumn("salt", pmod(xxhash64(col("event_id")), lit(16)))
  .groupBy("key", "salt").agg(sum("amount").as("subtotal"))
val totals = partial.groupBy("key").agg(sum("subtotal").as("total"))
```

Для ключа с тремя частичными суммами `12, 8, 5` итог равен `25`. В Spark 4.0.1 `sum` целых значений возвращает `BIGINT` на обоих этапах. Для другого типа проверяйте переполнение, точность и выходную схему. Например, при входном `DECIMAL(10,2)` прямая сумма имеет тип `DECIMAL(20,2)`, а сумма частичных сумм имеет тип `DECIMAL(30,2)`. Для `FLOAT` и `DOUBLE` изменение порядка сложения может изменить округление. [Тип результата Sum в Spark 4.0.1](https://github.com/apache/spark/blob/v4.0.1/sql/catalyst/src/main/scala/org/apache/spark/sql/catalyst/expressions/aggregate/Sum.scala#L68-L75)

Этот приём подходит для разложимого агрегата. Для среднего нужны и сумма, и число значений. В join нельзя независимо солить обе стороны: совпадения потеряются. Справочник из условия можно передать broadcast, при поддерживаемом типе обходя shuffle большой стороны. AQE умеет дробить отдельные перекошенные shuffle-партиции подходящих joins. Это не универсальное решение для любого `groupBy`. Для RDD возможен и пользовательский partitioner, но один ключ без дробления остаётся вместе.

## Q19. (!) Какие типы joins в Spark?

```text
Spark SQL 4.0.1. Слева (id=1,L1), (id=2,L2). Справа две строки id=1 и одна id=3. Сравните результат LEFT SEMI, LEFT ANTI и INNER по равенству id, включая столбцы и кратность.
```

SQL-тип соединения определяет строки результата. Inner вернёт две пары с `L1`. Left semi вернёт `L1` один раз с колонками левой стороны, left anti вернёт `L2` с теми же колонками. Left outer добавит к двум совпадениям строку `L2` с `NULL` справа, right outer симметричен, full outer даёт также правую строку `id=3`. Cross join даёт шесть пар и не использует условие равенства. При обычном `=` ключи NULL между собой не совпадают.

```scala
left.join(right, Seq("id"), "inner")
left.join(right, Seq("id"), "left_semi")
left.join(right, Seq("id"), "left_anti")
left.crossJoin(right)
```

Здесь `left` и `right` содержат строки из условия. Broadcast hash, shuffled hash, sort-merge и другие физические стратегии выбираются отдельно. Их применимость зависит от предиката, типа соединения, статистики и настроек.

## Q20. (!) Broadcast join — когда применяется?

```text
Spark 4.0.1, batch inner equi-join по id. Оценка Spark для facts 300 GiB и для dim 4 MiB. Порог autoBroadcastJoinThreshold равен 10 MiB, обе стороны без подходящей раскладки. Driver и executors имеют запас памяти под хэш-таблицу dim. Какой обмен можно избежать?
```

Broadcast hash join строит хэш-структуру для `dim` и делает её доступной executors. Задачи обрабатывают свои партиции `facts` и ищут совпадения локально. Для этого join не нужен shuffle большой стороны. Передача `dim` сама стоит времени и памяти, а в других частях плана могут остаться `Exchange`.

```scala
import org.apache.spark.sql.functions.broadcast

val joined = facts.join(broadcast(dim), Seq("id"), "inner")
joined.explain()
```

В запросе из условия ожидается `BroadcastHashJoin` с `BroadcastExchange` для `dim`. SQL-аналог использует хинт `/*+ BROADCAST(dim) */` в SELECT. Автоматический порог по умолчанию в Spark 4.0.1 равен 10 MiB и сравнивается с оценкой размера. Он не гарантирует, что структура поместится в память. Хинт может повлиять на выбор даже выше порога, если стратегия поддерживается. При AQE малый фактический размер иногда позволяет сменить стратегию после начала исполнения.

## Q21. Чем отличается sort-merge join от hash join?

```text
Spark 4.0.1, batch inner equi-join с одинаковыми типами ключей. Broadcast отключён, входы не отсортированы и не разложены для join. После обмена меньшая сторона отдельно в каждой партиции может поместиться в память. Чем различается дальнейшая работа двух стратегий?
```

Sort-merge join сортирует входы внутри соответствующих партиций и сливает группы равных ключей. Shuffled hash join строит хэш-таблицу одной стороны для каждой пары партиций и проверяет ключи другой стороны. Обе стратегии в примере требуют подходящего распределения, которого изначально нет. Broadcast hash join является отдельным способом подготовить build side.

Для пары партиций из `n` и `m` строк сортировка стоит порядка `O(n log n + m log m)`, хэш-поиск при обычном распределении ключей и достаточной памяти ожидаемо линейный. Обе оценки дополняет стоимость фактического результата. Например, 100 одинаковых ключей слева и 100 справа дают 10 000 пар, даже если сортировка и поиск дешевы. Sort-merge часто подходит крупным сторонам, но сортировка и буферы групп тоже могут потребовать spill. Выбор Spark зависит от оценок, хинтов, конфигурации и AQE.

## Q22. (!) Чем отличается cache() от persist()?

```text
Spark Classic 4.0.1. Сравниваются Scala RDD, Scala DataFrame и PySpark DataFrame.
В SparkSession для Scala и в SparkSession для PySpark действует spark.sql.defaultCacheStorageLevel=MEMORY_AND_DISK, штатное значение настройки.
RDD ранее не сохраняли. У двух DataFrame разные планы, и ни для одного из них в SQL-кэше нет записи с эквивалентным планом.
Для каждого вызывают cache(), затем count(). Какие уровни хранения применяются и на каком шаге заполняются блоки?
```

`cache()` использует уровень хранения по умолчанию, а `persist(level)` задаёт его явно. Для Scala RDD `cache()` выбирает `MEMORY_ONLY`. В Spark Classic 4.0.1 JVM Dataset берёт уровень из `spark.sql.defaultCacheStorageLevel` своей сессии. В PySpark Classic `DataFrame.cache()` вызывает тот же метод JVM Dataset. В заданной конфигурации Scala `MEMORY_AND_DISK` и PySpark `MEMORY_AND_DISK_DESER` обозначают один набор флагов `storageLevel`. Диск и память разрешены, off-heap выключен, `deserialized=true` и фактор репликации равен 1. [Настройки Spark SQL 4.0.1](https://spark.apache.org/docs/4.0.1/configuration.html#runtime-sql-configuration) · [Classic Dataset](https://github.com/apache/spark/blob/v4.0.1/sql/core/src/main/scala/org/apache/spark/sql/classic/Dataset.scala#L1431-L1446) · [PySpark Classic DataFrame](https://github.com/apache/spark/blob/v4.0.1/python/pyspark/sql/classic/dataframe.py#L439-L459)

`storageLevel` показывает зарегистрированный уровень сразу после `cache()`. Блоки заполняются при вычислении партиций, в условии его запускает `count()`. Новый объект DataFrame может использовать существующую запись SQL-кэша, если Spark считает планы эквивалентными. Для смены уровня такой записи сначала используйте `unpersist`, при необходимости с ожиданием удаления. [Сопоставление планов в CacheManager](https://github.com/apache/spark/blob/v4.0.1/sql/core/src/main/scala/org/apache/spark/sql/execution/CacheManager.scala#L308-L329)

В отдельном локальном приложении с пустым SQL-кэшем изменим настройку сессии. Этот `cache()` выбирает `DISK_ONLY`, `count()` возвращает `8`. В PySpark Classic с той же настройкой `cache()` тоже выберет `DISK_ONLY`, если план ещё не закэширован. Уровень Scala RDD от этой SQL-настройки не меняется.

```scala
import org.apache.spark.storage.StorageLevel

val diskSession = spark.newSession()
diskSession.conf.set("spark.sql.defaultCacheStorageLevel", "DISK_ONLY")
val df = diskSession.range(8).cache()
try {
  assert(df.storageLevel == StorageLevel.DISK_ONLY)
  assert(df.count() == 8L)
} finally {
  df.unpersist(blocking = true)
}
```

Тот же уровень можно указать для отдельного незакэшированного плана через `persist(StorageLevel.DISK_ONLY)` независимо от настройки сессии. Для `MEMORY_ONLY` отсутствующий блок придётся пересчитать. Уровень с диском позволяет сохранить доступный блок, который не удерживается в памяти.

## Q23. Какие бывают storage levels?

```text
Spark 4.0.1, Scala RDD. Повторные чтения нужны, память ограничена, диск доступен. Требуется сравнить хранение JVM-объектов, сериализованных блоков и репликацию при потере одного executor.
```

Уровни задают размещение блока, его представление в памяти и число копий. Для Scala RDD:

| Уровень | Как размещаются блоки |
|----------|-----------------------|
| `MEMORY_ONLY` | Объекты JVM в памяти, отсутствующие блоки пересчитываются |
| `MEMORY_AND_DISK` | Объекты в памяти, диск доступен для блоков вне памяти |
| `MEMORY_ONLY_SER` | Сериализованные блоки в памяти |
| `MEMORY_AND_DISK_SER` | Сериализованные блоки в памяти или на диске |
| `DISK_ONLY` | Блоки на диске |
| `MEMORY_ONLY_2` | Целевой фактор репликации 2 |

Сериализация может уменьшить расход памяти и число объектов, но требует CPU при чтении. Например, сохранённый на одном executor блок при его потере считается заново, если другой копии нет. При наличии второй доступной копии блок можно взять из неё. Локальные блоки кэша не заменяют надёжный checkpoint. Значения и имена уровней RDD на JVM и PySpark различаются, а хранение DataFrame также использует внутреннее представление SQL-кэша.

## Q24. (!) Когда стоит кэшировать?

```text
В одном batch-приложении две action используют один и тот же дорогой агрегат. Результат умещается в доступном кэше, источники не меняются. Второй набор данных читает только одна action. Где разумно вызвать persist и когда освободить блоки?
```

Кэшировать стоит переиспользуемый результат, если экономия на повторном чтении и вычислении превышает расходы на материализацию и хранение. Выберите общий дорогой подграф и освободите его после последнего потребителя. Для однократной обработки по этому сценарию запись в кэш добавит работу.

```scala
import spark.implicits._
import org.apache.spark.sql.functions._

val rows = Seq(("a", 2), ("a", 3), ("b", 4)).toDF("key", "amount")
val totals = rows.groupBy("key").agg(sum("amount").as("total")).cache()
try {
  totals.count()
  totals.filter($"total" >= 5).show()
} finally {
  totals.unpersist()
}
```

`count()` материализует две агрегированные строки, `show()` выводит `(a,5)`. Action с ограничением вроде `take(1)` может прочитать лишь часть нужных партиций. Повторный запрос может снова вычислить вытесненные блоки. Проверяйте покрытие и размер в Storage и использование `InMemoryTableScan` в SQL-плане. Кэширование не обрывает lineage.

## Q25. (!) Window functions в Spark?

```text
Batch Spark SQL. Для отдела A заданы (id,salary): (1,100), (2,100), (3,80). rank() сортирует salary DESC; lag и накопительная сумма используют salary DESC, id ASC. Для суммы задан ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW. Вычислите значения для каждой строки.
```

Оконная функция сохраняет исходные строки и вычисляет значение в пределах группы. `PARTITION BY` задаёт логическую группу, `ORDER BY` задаёт порядок, а frame определяет набор строк для агрегата. У `rank` равные значения дают общий ранг с пропуском следующего.

```sql
WITH salaries AS (
  SELECT * FROM VALUES ('A', 1, 100), ('A', 2, 100), ('A', 3, 80)
    AS t(department, id, salary)
)
SELECT id,
       rank() OVER (PARTITION BY department ORDER BY salary DESC) AS r,
       lag(salary) OVER (PARTITION BY department ORDER BY salary DESC, id) AS prev,
       sum(salary) OVER (
         PARTITION BY department ORDER BY salary DESC, id
         ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
       ) AS total
FROM salaries ORDER BY id
```

Для `id=1,2,3` ранги равны `1,1,3`, предыдущие зарплаты `NULL,100,100`, суммы `100,200,280`. Дополнительный ключ устраняет неоднозначность порядка равных зарплат для `lag` и `ROWS`. Без него с `RANGE` по одной зарплате обе строки с `100` входят в один frame и могут сразу получить сумму `200`. Окна применяют также для top-N, `lead` и `percent_rank`. Логическая группа окна не гарантирует конкретного числа физических партиций.

## Q26. (!) Что такое UDF (User Defined Functions)?

```text
Spark 4.0.1. Колонка name содержит ASCII-имя "ana" и NULL. Нужна верхняя раскладка с сохранением NULL. Сравните встроенное выражение, явно null-safe Scala UDF и Python scalar UDF. Что увидит оптимизатор?
```

UDF позволяет применять собственный код к колонкам. Catalyst видит входы и метаданные функции, но не выводит эквивалентные SQL-выражения из её тела. Встроенная `upper` доступна оптимизатору и в этой задаче выражает нужную операцию. Наличие JVM UDF не обязательно отключает весь codegen запроса. Предикаты, независимые от результата UDF, по-прежнему могут оптимизироваться.

```scala
import spark.implicits._
import org.apache.spark.sql.functions._

val names = Seq("ana", null).toDF("name")
val localUpper = udf((s: String) =>
  Option(s).map(_.toUpperCase(java.util.Locale.ROOT)).orNull
)
names.select(upper(col("name")), localUpper(col("name"))).show()
```

Обе колонки дают `ANA` и `NULL` на указанных данных. В PySpark обычная скалярная UDF исполняется в отдельном Python worker. Есть скалярные UDF с Arrow для обмена и Pandas UDF для обработки серий через Arrow. Arrow сокращает определённые расходы на обмен, но сохраняет границу процессов. [Руководство PySpark по UDF](https://spark.apache.org/docs/4.0.1/api/python/user_guide/udfandudtf.html)

## Q27. Spark SQL vs DataFrame API — производительность?

```text
Spark Classic 4.0.1, один SparkSession. SQL SELECT name FROM users WHERE age > 18 и spark.table("users").filter("age > 18").select("name") обращаются к одной таблице. Конфигурация, statistics и hints одинаковы, сравнивается выполнение запроса.
```

Оба API используют Catalyst. Для этих выражений ожидаются эквивалентные оптимизированный и физический планы. Если физические операторы, вход, режим и настройки совпадают, сам выбор языка записи запроса не даёт систематического преимущества при исполнении задач. Парсинг, построение запроса, прогрев и случайные колебания могут различаться.

Сравните `explain("extended")` обоих DataFrame и фактический план в SQL UI, когда применяется AQE. Равенства результата мало для вывода о скорости. Замена встроенного выражения на типизированную лямбду или UDF может изменить план, хотя итоговые значения совпадут.

## Q28. (!) Чем отличаются Spark Streaming и Structured Streaming?

```text
Spark 4.0.1, источник Kafka. Нужны подсчёт по пятиминутным окнам event time, правила для опоздавших событий и восстановление прогресса после рестарта. Сравните существующий DStream[RDD] и запрос через readStream/DataFrame.
```

DStream представляет поток как последовательность RDD по интервалам обработки и использует RDD-трансформации. В Spark 4.0.1 это legacy API. Structured Streaming использует Spark SQL и инкрементально выполняет поддерживаемые запросы над streaming DataFrame. По умолчанию это micro-batch. Для окон с event time есть `window` и `withWatermark`. Для некоторых простых запросов существует отдельный экспериментальный режим Continuous Processing.

В сценарии оконные агрегаты и watermark подходят для Structured Streaming micro-batch, а совместимый checkpoint восстанавливает offsets и state. При выборе output mode учитывайте sink. Например, file sink принимает Append и публикует финализированные строки. Kafka sink может повторно записать строки при повторах. Гарантии приложения зависят от источника, checkpoint, плана и sink. [Руководство DStreams](https://spark.apache.org/docs/4.0.1/streaming-programming-guide.html)

## Q29. (!) Что такое micro-batch?

```text
Spark 4.0.1, Structured Streaming. Spark сохраняет offset-диапазон Kafka в checkpoint, а Kafka ещё хранит записи. Синхронная запись прогресса. Trigger.ProcessingTime("2 seconds"), batch 41 длится 5 секунд и данные ждут. Kafka sink успел записать вывод, но batch не отмечен завершённым в checkpoint. Что происходит в штатном цикле и после рестарта с тем же checkpoint?
```

```mermaid
flowchart LR
    T["Триггер: 2 секунды"] --- B["Batch 41: 5 секунд"]
    B --- S["Вывод уже записан в Kafka"]
    B --- C["Отметки о завершении нет"]
```

Micro-batch обрабатывает диапазон входных данных как ограниченный набор. Следующий batch одного запроса не выполняется одновременно с предыдущим. Когда batch занял 5 секунд при интервале 2 секунды, следующий при наличии данных может начаться сразу после окончания текущего. Trigger задаёт расписание, а предел чтения Kafka на один batch настраивается отдельно, например `maxOffsetsPerTrigger`.

```mermaid
flowchart LR
    O["Offset log: диапазон входа"] --> B["Вычисление batch 41"]
    B --> S["Запись вывода в Kafka"]
    S --> C["Commit log: batch завершён"]
    S -.-> F["Точка сбоя: до commit log"]
```

При синхронном прогрессе Spark сначала сохраняет входные offsets, затем выполняет batch и пишет в sink. Запись в commit log появляется после успешного выполнения batch. В точке сбоя из условия незавершённый batch может быть повторён из сохранённых offsets, если источник ещё хранит диапазон. Kafka sink Spark 4.0.1 имеет семантику at-least-once, поэтому в выходе возможны дубли. Для совместимого file sink + повторяемого источника Spark документирует exactly-once для зафиксированного файлового результата. Произвольные эффекты в `foreachBatch` требуют собственного контракта записи. Например, идентификатор batch пригоден для дедупликации при сохранении его вместе с результатом в одной транзакции в рамках того же запроса. Задержка зависит от очереди у источника, расписания, вычисления и записи. [MicroBatchExecution 4.0.1](https://github.com/apache/spark/blob/v4.0.1/sql/core/src/main/scala/org/apache/spark/sql/execution/streaming/MicroBatchExecution.scala) · [Kafka Integration Guide](https://spark.apache.org/docs/4.0.1/streaming/structured-streaming-kafka-integration.html)

## Q30. (!) Watermark и late data?

```text
Spark 4.0.1, один JSON file source, Structured Streaming micro-batch, UTC, Append и Parquet file sink. Колонка ts имеет тип TimestampType. Все события относятся к одной дате.
До агрегации задан withWatermark("ts", "10 minutes"). Подсчёт группирует по user_id и неперекрывающимся окнам ts длительностью 5 минут, с шагом 5 минут и нулевым смещением от эпохи UTC. Левая граница включена, правая исключена.
В первом batch для user_id=a обработаны события 12:01 и 12:16. Затем завершился служебный batch без новых событий с watermark 12:06. После него в одном batch для того же пользователя приходят события 12:03 и 12:11. Как изменятся state и записанный результат?
```

Watermark основан на наблюдённом event time, а не на настенных часах. Для одного входа Spark вычисляет порог на основе максимального обработанного timestamp минус заданная задержка и применяет обновлённое значение в последующих micro-batches. Если вход стоит, сам ход часов порог не продвигает.

```scala
import org.apache.spark.sql.functions._

val counts = events.withWatermark("ts", "10 minutes")
  .groupBy(window(col("ts"), "5 minutes", "5 minutes", "0 seconds"), col("user_id"))
  .count()

val query = counts.writeStream.format("parquet").outputMode("append")
  .option("checkpointLocation", checkpointDir)
  .start(outputDir)
```

В этой агрегации Spark сравнивает с соответствующим watermark конец окна. Условие фильтрации и удаления для применяемого порога имеет вид `window.end <= watermark`. В условии служебный batch опубликовал `[12:00,12:05)` с `count=1` и удалил эту группу из state. В следующем batch watermark для фильтрации уже равен `12:06`. Строка `12:03` относится к закрытому окну и отбрасывается. Строка `12:11` открывает окно `[12:10,12:15)` для пользователя `a`. В state остаются это окно и `[12:15,12:20)` от события `12:16`, каждое с `count=1`. Ни одно из этих двух окон пока не записывается.

В реализации Spark 4.0.1 пороги фильтрации поздних строк и удаления состояния могут различаться в одном batch. Если отключить служебные batches и подать `12:03` сразу при первом применении `12:06` для очистки, фильтр ещё может использовать предыдущий порог. Тогда окно примет запись перед удалением и выйдет с `count=2`. Поэтому важен порядок batches. [IncrementalExecution](https://github.com/apache/spark/blob/v4.0.1/sql/core/src/main/scala/org/apache/spark/sql/execution/streaming/IncrementalExecution.scala) · [StateStoreSaveExec](https://github.com/apache/spark/blob/v4.0.1/sql/core/src/main/scala/org/apache/spark/sql/execution/streaming/statefulOperators.scala)

Spark гарантирует, что watermark не отсеет записи с отставанием меньше настроенной задержки. Для более поздних обработка зависит от фактического порога, границ окон и момента выполнения. В Update изменившиеся результаты могут выходить до финализации, если sink поддерживает режим. В Complete агрегаты хранятся для вывода всей таблицы, и watermark не удаляет их из state. [Семантика watermark](https://spark.apache.org/docs/4.0.1/streaming/apis-on-dataframes-and-datasets.html#semantic-guarantees-of-aggregation-with-watermarking)

## Q31. Что такое Continuous Processing mode?

```text
Spark Classic 4.0.1 с Kafka source и Kafka sink. В запросе только фильтр и проекция Kafka key/value. Настроен Trigger.Continuous("1 second") и выделено достаточно слотов для всех входных партиций. Что означает секунда и можно ли добавить оконную агрегацию или foreachBatch?
```

Continuous Processing появился в Spark 2.3 и в 4.0.1 остаётся экспериментальным. В этом режиме задачи длительно читают записи, обрабатывая их без последовательного запуска micro-batches. Секунда задаёт интервал checkpoint эпох. Это не обещание задержки на запись.

```scala
import org.apache.spark.sql.streaming.Trigger

val query = kafkaInput
  .filter("value IS NOT NULL")
  .select("key", "value")
  .writeStream.format("kafka")
  .option("kafka.bootstrap.servers", brokers)
  .option("topic", outputTopic)
  .option("checkpointLocation", checkpointDir)
  .trigger(Trigger.Continuous("1 second"))
  .start()
```

`kafkaInput` читается через Kafka connector той же версии, а `brokers`, `outputTopic`, `checkpointDir` заданы окружением. Kafka относится к поддерживаемым источникам и приёмникам. Режим допускает ограниченное множество map-подобных операторов, а stateful агрегация и `foreachBatch` в нём недоступны. При повторе возможны дубли, поэтому гарантия at-least-once. Например, если запись уже вышла, а эпоха не подтверждена, восстановление может передать её повторно. [Ограничения Continuous Processing](https://spark.apache.org/docs/4.0.1/streaming/performance-tips.html#continuous-processing) · [Apache Flink](apache-flink-interview.md)

## Q32. (!) Spark UI — что смотреть?

```text
Batch Spark SQL. В одном stage 199 задач прочитали по 60 MiB shuffle, каждая длилась около 3 с. Одна задача прочитала 3 GiB, шла 80 с и дала spill, fetch wait у неё низкий. Где сопоставить план и задачи и какую причину проверить первой?
```

Начните с SQL и Jobs, чтобы связать медленный запрос и stage с оператором плана. В Stages сравните распределение времени, shuffle read/write, fetch wait, GC и spill по tasks. В условии размер и длительность выделяют одну партицию. Это аргумент проверить перекос ключей и план распределения, а низкий fetch wait ослабляет гипотезу о сетевом ожидании.

Executors помогает сверить размещение задач, GC, потерянные executors и сообщения об ошибках. Storage показывает покрытие и размер кэшированных блоков. Большой shuffle сам по себе не устанавливает узкое место. Spill показывает работу с данными вне выделенной памяти оператора и может быть ожидаемым при сортировке. Активный UI driver обычно начинает с порта 4040, а History Server показывает завершённые приложения при наличии сохранённых event logs. [Web UI Spark](https://spark.apache.org/docs/4.0.1/web-ui.html)

## Q33. Что такое AQE (Adaptive Query Execution)?

```text
Spark 4.0.1, batch inner equi-join. AQE включён. Исходный план SortMergeJoin выбран по оценке справочника 500 MiB. После materialization фактический размер справочника 4 MiB, adaptive broadcast threshold 10 MiB; тип join и ограничения памяти допускают broadcast. Что может измениться в плане?
```

AQE использует статистику завершившихся query stages для корректировки остального физического плана. В условии он может перейти на broadcast hash join. Если shuffle-файлы уже записаны, перестройка не отменяет их стоимость. Она может убрать последующую сортировку и сократить удалённые чтения при использовании local shuffle reader.

```properties
spark.sql.adaptive.enabled=true
spark.sql.adaptive.coalescePartitions.enabled=true
spark.sql.adaptive.skewJoin.enabled=true
```

AQE также может объединять мелкие соседние shuffle-партиции, дробить перекошенные партиции подходящего join и выбирать shuffled hash join при подходящих размерах партиций и порогах. Основные правила AQE доступны с 3.0, а по умолчанию AQE включён с 3.2. Сравнивайте initial и final plan в SQL UI после выполнения, поскольку решение зависит от статистики и ограничений. [Spark SQL Performance Tuning](https://spark.apache.org/docs/4.0.1/sql-performance-tuning.html#adaptive-query-execution)

## Q34. (!) Какие частые проблемы в production Spark?

```text
Два независимых сбоя batch Spark. A: driver завершается во время collect() результата в несколько GiB, executors исходный stage закончили. B: driver жив, executor падает на одном task; этот task читает 3 GiB shuffle, медиана 60 MiB. Как развести причины и проверить исправление?
```

Для A сначала проверьте размер результата, лимит `spark.driver.maxResultSize` и логи driver. Если нужен весь набор, пишите его распределённо. Для B сопоставьте причину завершения executor с распределением размеров партиций и планом join или агрегации. При горячем ключе простое увеличение общего числа партиций может оставить этот ключ в одном месте. Сравните максимум shuffle read на задачу и длительность stage после изменения.

| Наблюдение | Что проверить и где изменить |
|------------|-------------------------------|
| Большие партиции у большинства задач | Уменьшение объёма до shuffle, начальное число партиций, объём памяти на задачу |
| Несколько больших партиций | Ключи, AQE skew join, salting для подходящего агрегата |
| Много мелких и коротких задач | Время планировщика, число входных партиций и AQE coalescing |
| Много fetch wait или spill | Сеть, локальность чтения, размеры партиций и память физического оператора |
| Дорогая Python UDF | Встроенные выражения или подходящая Arrow/Pandas UDF с повторным измерением |
| Медленное файловое чтение | Формат Parquet/ORC, pushdown, число и размеры файлов, входные партиции |
| Длинные паузы GC | GC time, профиль аллокаций, объём кэша и JVM heap |
| Большой `groupByKey` ради суммы | Частичный агрегат, например `reduceByKey` на RDD |
| Низкая загрузка | Число готовых tasks и фактически доступных slots |

Проверяйте изменения на сопоставимом входе по плану и метрикам. Изменение настроек GC или числа executors имеет смысл после подтверждения причины.

## Q35. PySpark vs Spark Scala — производительность?

```text
Spark Classic 4.0.1. Python и Scala читают одни и те же Parquet-файлы и вызывают равносильные встроенные filter и upper. Затем в Python для той же операции пробуют обычную scalar UDF и Pandas UDF. Что происходит с исполнением и где измерять разницу?
```

Для одинакового физического плана со встроенными SQL-выражениями работа с партициями исполняется JVM в обеих интеграциях. Python-драйвер имеет свои затраты на построение и отправку плана, а `collect()` также передаёт результаты в Python. Стоимость этих границ зависит от нагрузки.

При RDD-функции или Python UDF данные проходят между JVM и Python worker. Скалярная функция обычно вызывается для каждой строки, хотя обмен может использовать пакеты. Pandas UDF обрабатывает серии, а Arrow помогает передавать колоночные данные порциями. Это может уменьшить накладные расходы, но требует подходящих типов, зависимостей и размера batches. JVM Scala UDF сохраняет выполнение пользовательского кода в JVM, при этом её тело тоже непрозрачно для Catalyst.

Проверьте планы и сравните время tasks, Python time и объёмы обмена при одинаковом входе, прогреве и конфигурации. В плане встроенных выражений не нужен `BatchEvalPython`, который обычно появляется у обычной Python scalar UDF без Arrow. Для Pandas UDF характерен `ArrowEvalPython`. Код на любом языке может получить дорогой план, если меняется способ выражения операции.

## See also

- [Apache Flink](apache-flink-interview.md). потоковое исполнение
- [Kafka Streams](kafka-streams-interview.md). JVM streaming на Kafka
- [Apache Airflow](apache-airflow-interview.md). orchestration Spark jobs
- [Scala](../programming-languages/scala/scala-interview.md). основной язык Spark
- [Stream Processing](stream-processing-interview.md). концепции
- [Data Warehousing](data-warehousing-interview.md). где Spark часто ETL
- [Data Lake / Lakehouse](data-lake-lakehouse-interview.md). Delta Lake, Iceberg, Hudi
- [PostgreSQL](../databases/postgresql-interview.md). частый source/destination
- [Apache Kafka](../messaging/kafka-interview.md). Spark читает/пишет
- [Микросервисы](../architecture/microservices-interview.md). vs аналитика на Spark
- [Performance Testing](../performance/performance-testing-interview.md). Spark UI и benchmarking
- [JVM](../jvm/jvm-interview.md). Spark на JVM, GC tuning
- [Memory Management](../performance/memory-management-interview.md). Tungsten off-heap

- [Apache Flink](apache-flink-interview.md)
- [Data Lake и Lakehouse](data-lake-lakehouse-interview.md)
- [Data Warehousing](data-warehousing-interview.md)
- [dbt](dbt-interview.md)
- [Kafka Streams](kafka-streams-interview.md)
