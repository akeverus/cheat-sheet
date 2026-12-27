---
title: "Вопросы на собеседовании: Micrometer"
description: "Micrometer как фасад метрик: MeterRegistry, Counter, Gauge, Timer, DistributionSummary, интеграция с Spring Boot и Prometheus, кастомные метрики"
tags:
  - interview
  - monitoring
  - micrometer-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Micrometer"
  - "Micrometer interview"
  - "Micrometer собеседование"
prerequisites:
  - "[[micrometer]]"
next: []
updated: "2026-12-12"
---
# Вопросы на собеседовании: `Micrometer`

Micrometer даёт JVM-приложениям единый API для записи метрик. Примеры рассчитаны на Micrometer 1.18 и Spring Boot 4.2 с обычными соглашениями Micrometer. Для Prometheus разбираем классические гистограммы.

## Полезные ссылки

### Официальная документация

- [Реестры Micrometer](https://docs.micrometer.io/micrometer/reference/concepts/registry.html)
- [Gauge и время жизни объекта](https://docs.micrometer.io/micrometer/reference/concepts/gauges.html)
- [Timer и единицы времени](https://docs.micrometer.io/micrometer/reference/concepts/timers.html)
- [Гистограммы и перцентили](https://docs.micrometer.io/micrometer/reference/concepts/histogram-quantiles.html)
- [Фильтры метрик](https://docs.micrometer.io/micrometer/reference/concepts/meter-filters.html)
- [Spring Boot Actuator и метрики](https://docs.spring.io/spring-boot/reference/actuator/metrics.html)
- [Поддержка аннотаций в Spring Boot](https://docs.spring.io/spring-boot/reference/actuator/observability.html)
- [Расчёт долей и квантилей в Prometheus](https://prometheus.io/docs/practices/histograms/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и архитектура**
- [Q1. (!) Что такое Micrometer и зачем он нужен?](#q1--что-такое-micrometer-и-зачем-он-нужен)
- [Q2. Что такое MeterRegistry?](#q2-что-такое-meterregistry)
- [Q3. Как работает CompositeMeterRegistry?](#q3-как-работает-compositemeterregistry)

**Типы метрик**
- [Q4. (!) Какие типы метрик поддерживает Micrometer?](#q4--какие-типы-метрик-поддерживает-micrometer)
- [Q5. (!) Как работает Counter?](#q5--как-работает-counter)
- [Q6. (!) Как работает Gauge?](#q6--как-работает-gauge)
- [Q7. (!) Как работает Timer?](#q7--как-работает-timer)
- [Q8. Что такое DistributionSummary?](#q8-что-такое-distributionsummary)
- [Q9. Когда использовать LongTaskTimer?](#q9-когда-использовать-longtasktimer)

**Теги и именование**
- [Q10. (!) Что такое Tags и зачем они нужны?](#q10--что-такое-tags-и-зачем-они-нужны)
- [Q11. Какие соглашения по именованию метрик?](#q11-какие-соглашения-по-именованию-метрик)

**Spring Boot интеграция**
- [Q12. (!) Как Micrometer интегрирован в Spring Boot?](#q12--как-micrometer-интегрирован-в-spring-boot)
- [Q13. Какие метрики Spring Boot регистрирует автоматически?](#q13-какие-метрики-spring-boot-регистрирует-автоматически)
- [Q14. Как создать кастомную метрику в Spring Boot?](#q14-как-создать-кастомную-метрику-в-spring-boot)
- [Q15. Что такое аннотация @Timed?](#q15-что-такое-аннотация-timed)

**Гистограммы и перцентили**
- [Q16. (!) Как настроить перцентили и гистограммы?](#q16--как-настроить-перцентили-и-гистограммы)
- [Q17. Что такое SLO (Service Level Objective) в Micrometer?](#q17-что-такое-slo-service-level-objective-в-micrometer)

**Фильтры и Prometheus**
- [Q18. Что такое MeterFilter?](#q18-что-такое-meterfilter)
- [Q19. (!) Как настроить экспорт метрик в Prometheus?](#q19--как-настроить-экспорт-метрик-в-prometheus)
- [Q20. Что такое MeterBinder?](#q20-что-такое-meterbinder)

## Q1. (!) Что такое Micrometer и зачем он нужен?

> [!quiz-input]
>
> ~~~text
> Сервис считает созданные заказы вызовом
> registry.counter("orders.created").increment().
> Вместо Prometheus подключают Datadog. Что из кода регистрации
> и записи события в сервисе можно сохранить при смене реестра?
> ~~~

Micrometer отделяет код измерения от способа публикации. Подобно SLF4J для логов, он сокращает зависимость от API конкретного поставщика. Сервис регистрирует счётчик через `MeterRegistry`. Для Prometheus и Datadog можно подключить разные реализации реестра.

```java
Counter counter = Counter.builder("orders.created")
    .tag("region", "eu-west")
    .register(registry);
counter.increment();
```

При миграции проверь единицы, экспортируемые имена, поддержку гистограмм и запросы дашбордов. Grafana может строить графики по данным Prometheus.

## Q2. Что такое MeterRegistry?

> [!quiz-input]
>
> ~~~text
> Один пустой SimpleMeterRegistry без фильтров:
> Counter a = registry.counter("orders", "region", "eu");
> Counter b = registry.counter("orders", "region", "eu");
> a.increment();
> b.increment(2);
> Других записей нет. Что вернут a.count() и b.count()?
> ~~~

`MeterRegistry` создаёт и хранит измерители. Имя и набор тегов после фильтрации определяют идентичность внутри реестра. Повторный запрос того же счётчика возвращает существующий объект. Другой тип с тем же идентификатором приводит к конфликту. Конкретный реестр определяет, будут ли данные храниться в памяти, отдаваться по запросу или отправляться периодически.

**Основные реализации:**

| Реализация | Назначение |
|---|---|
| `SimpleMeterRegistry` | In-memory, для тестов |
| `PrometheusMeterRegistry` | Экспорт в Prometheus |
| `DatadogMeterRegistry` | Экспорт в Datadog |
| `CompositeMeterRegistry` | Публикация в несколько систем |
| `Metrics.globalRegistry` | Статический глобальный реестр |

```java
// Получение из Spring context
@Autowired
MeterRegistry registry;

// Или статически (не рекомендуется в Spring)
Metrics.globalRegistry.counter("my.counter").increment();
```

В условиях задачи обе ссылки указывают на один счётчик, поэтому каждое чтение даёт 3. Если для второй ссылки задать `region=us`, значения будут 1 и 2. `SimpleMeterRegistry` хранит накопление в памяти. Pull-экспорт вроде Prometheus отдаёт данные по запросу, а в step-реестре счётчик может показывать значение за последний законченный интервал публикации.

## Q3. Как работает CompositeMeterRegistry?

> [!quiz-input]
>
> ~~~text
> CompositeMeterRegistry изначально пуст.
> Counter counter = composite.counter("requests");
> counter.increment(4);
> composite.add(x);       // пустой SimpleMeterRegistry X
> counter.increment(2);
> composite.add(y);       // пустой SimpleMeterRegistry Y
> counter.increment(1);
> Других записей нет. Что вернёт count() в X и в Y?
> ~~~

`CompositeMeterRegistry` объединяет несколько реестров за единым фасадом: метрику регистрируешь один раз через composite, а под капотом она создаётся и обновляется во всех вложенных реестрах сразу. Это нужно, когда метрики надо отправлять одновременно в несколько систем – например, в Prometheus для прода и в локальный `SimpleMeterRegistry` для отладки.

```java
CompositeMeterRegistry composite = new CompositeMeterRegistry();
composite.add(new SimpleMeterRegistry());
composite.add(new PrometheusMeterRegistry(PrometheusConfig.DEFAULT));

Counter counter = composite.counter("requests");
counter.increment(); // записывается в оба реестра
```

Если создать счётчик в пустом composite, его приращения до подключения первого реестра пропадут. Новый реестр получает уже зарегистрированные измерители без истории. В Spring Boot внедряй `MeterRegistry`. Конкретный класс зависит от конфигурации и доступных бинов.

Приращение 4 теряется. Приращение 2 попадает в X, а 1 попадает в X и Y. Значения равны 3 и 1 соответственно. Если добавить Y перед приращением 2, обе записи после подключения получат оба реестра, по 3 в каждом.

## Q4. (!) Какие типы метрик поддерживает Micrometer?

> [!quiz-input]
>
> ~~~text
> Завершились два вызова API. Их длительности известны как Duration
> и составляют 40 мс и 110 мс. Какой один измеритель Micrometer
> принимает такие записи и даёт число завершений и суммарное время?
> ~~~

Все типы – это специализации общего интерфейса `Meter`. Различаются они тем, как ведёт себя значение во времени: монотонно растёт (`Counter`), произвольно колеблется (`Gauge`) или собирается в распределение (`Timer`, `DistributionSummary`). Выбор типа определяет, какие запросы и агрегации будут доступны в мониторинге.

| Тип | Описание | Когда использовать |
|---|---|---|
| `Counter` | Монотонно возрастающий счётчик | Количество запросов, ошибок, событий |
| `Gauge` | Мгновенное значение | Размер очереди, количество соединений, использование памяти |
| `Timer` | Время выполнения + счётчик | Латентность операций, HTTP-запросы |
| `DistributionSummary` | Распределение значений | Размер payload, размер файлов |
| `LongTaskTimer` | Активные долгие задачи | Batch-задачи, фоновые процессы |
| `FunctionCounter` | Обёртка над monotonic function | Метрики из внешних объектов |

```mermaid
graph TD
    M[Meter] --> C[Counter<br/>только increment]
    M --> G[Gauge<br/>любое значение]
    M --> T[Timer<br/>время + count]
    M --> DS[DistributionSummary<br/>распределение]
    M --> LT[LongTaskTimer<br/>активные задачи]
```

Для примера с двумя Duration обычный `Timer` даст 2 записи и суммарные 150 мс. `LongTaskTimer` наблюдает уже запущенные задачи до завершения. Схема выше сравнивает назначение типов после выбора.

## Q5. (!) Как работает Counter?

> [!quiz-input]
>
> ~~~text
> В Prometheus один ряд накопительного cache_misses_total на реплику
> сервиса orders, у всех этих рядов application="orders". В окне 5 минут у каждой серии достаточно точек.
> На одной реплике виден сброс. Как оценить суммарную скорость
> промахов по всем репликам в событиях/с с учётом сброса?
> ~~~

`Counter` – монотонно возрастающее число. Его можно только **увеличивать**; decrement не поддерживается намеренно. Это правильный тип для подсчёта событий, которые произошли: запросов, ошибок, отправленных сообщений. Само абсолютное значение счётчика обычно неинтересно – важна скорость его роста.

```java
// Создание
Counter counter = Counter.builder("http.requests")
    .description("Total HTTP requests")
    .tag("method", "GET")
    .tag("status", "200")
    .register(registry);

// Использование
counter.increment();           // +1
counter.increment(5);          // +5
double total = counter.count(); // получить значение
```

**Fluent API через MeterRegistry:**
```java
registry.counter("cache.misses", "cache", "users").increment();
```

В Prometheus `rate(cache_misses_total[5m])` оценивает число промахов в секунду и учитывает наблюдаемые сбросы при рестарте. Сначала вычисляй скорость каждого ряда, затем суммируй. В step-реестре значение может относиться к последнему интервалу публикации.

Вычисли `sum(rate(cache_misses_total{application="orders"}[5m]))`, если все ряды сервиса помечены `application="orders"`. При скоростях 2 и 3 события/с общая скорость равна 5 событий/с. `rate` учитывает наблюдаемые сбросы отдельных рядов и экстраполирует по окну. События, прошедшие между последней точкой и сбросом, точно восстановить нельзя.

## Q6. (!) Как работает Gauge?

> [!quiz-input]
>
> ~~~text
> void bind(MeterRegistry registry) {
>     var active = new AtomicInteger(4);
>     Gauge.builder("jobs.active", active, AtomicInteger::get)
>         .register(registry);
> }
> После выхода из bind() приложение не держит ссылок на active.
> После подтверждённой сборки объекта Gauge возвращает NaN.
> Почему так происходит и где хранить источник?
> ~~~

`Gauge` читает текущее состояние объекта при сборе. В форме `Gauge.builder(name, object, function)` реестр по умолчанию хранит слабую ссылку. Держи объект в поле живого компонента или осознанно включи `strongReference(true)`. После сборки объекта метрика может исчезнуть или вернуть `NaN`. Пик между двумя опросами можно пропустить.

```java
// Привязка к коллекции (авто-обновление размера)
List<String> queue = new ArrayList<>();
registry.gaugeCollectionSize("queue.size", Tags.of("name", "orders"), queue);

// Привязка к AtomicInteger
AtomicInteger activeConnections = new AtomicInteger(0);
Gauge.builder("connections.active", activeConnections, AtomicInteger::get)
    .register(registry);

// Привязка через лямбду
Gauge.builder("cache.size", cache, c -> c.size())
    .register(registry);
```

**Отличие от Counter:**
- `Counter` только растёт; в запросах берут `rate()`, чтобы получить динамику.
- `Gauge` показывает текущее состояние; в запросах его значение используют напрямую (а тренд считают через `delta()`/`deriv()`).

**Подводный камень:** функция извлечения вызывается при scrape, поэтому она должна быть быстрой и без побочных эффектов – никаких походов в БД или блокировок.

## Q7. (!) Как работает Timer?

> [!quiz-input]
>
> ~~~text
> Вызов отправителя начинается на 0 мс и возвращается на 5 мс.
> Единственный callback в 120 мс сообщает timeout. Итоговый outcome
> известен только в callback. Как записать один замер в обычный Timer
> от начала отправки до получения исхода с тегом outcome?
> ~~~

`Timer` измеряет длительность коротких операций и заодно считает, сколько раз они выполнялись. То есть одной метрикой получаешь сразу и латентность, и частоту (throughput) – это главный инструмент для HTTP-запросов и вызовов сервисов.

Записывать длительность можно тремя способами – выбор зависит от того, есть ли у тебя готовый `Duration` или нужно обернуть выполнение кода:

```java
Timer timer = Timer.builder("http.request.duration")
    .description("HTTP request processing time")
    .tag("endpoint", "/api/orders")
    .publishPercentiles(0.5, 0.95, 0.99)  // p50, p95, p99
    .register(registry);

// Вариант 1: запись вручную
timer.record(Duration.ofMillis(150));

// Вариант 2: обёртка вокруг кода
timer.record(() -> processRequest());

// Вариант 3: Timer.Sample для сложных случаев
Timer.Sample sample = Timer.start(registry);
// ... долгая операция ...
sample.stop(timer);
```

`Timer.Sample` нужен, когда начало и конец измерения разнесены по коду (например, старт в одном методе, стоп – в callback-е): сэмпл фиксирует момент старта и завершает замер при `stop()`.

`Timer` даёт число записей и суммарную длительность. При ненулевом числе записей их отношение даёт среднее. Во многих реализациях максимум относится к скользящему окну и может обнулиться при простое. Чтобы увидеть хвост распределения, настрой перцентили или гистограмму (Q16).

В трассе отправителя `Timer.Sample` стартует перед отправкой и останавливается в единственном callback с таймером для `outcome=timeout`. Выходит один замер в 120 мс. Замер до возврата отправителя дал бы 5 мс, а отдельный замер выполнения callback показал бы время работы его обработчика.

## Q8. Что такое DistributionSummary?

> [!quiz-input]
>
> ~~~text
> В пустом SimpleMeterRegistry зарегистрирован DistributionSummary
> с baseUnit("bytes") без масштабирования. Других записей нет.
> summary.record(1024);
> summary.record(512);
> Что сразу вернут count(), totalAmount() и mean()?
> ~~~

`DistributionSummary` собирает число, сумму и распределение неотрицательных величин, например размеров сообщений. `Timer` имеет отдельный API для времени. При записи укажи длительность, а базовую единицу экспорта выберет реестр. Для Prometheus это секунды.

```java
DistributionSummary summary = DistributionSummary.builder("request.payload.size")
    .baseUnit("bytes")
    .publishPercentiles(0.5, 0.95)
    .register(registry);

summary.record(1024);    // размер запроса в байтах
summary.record(512);

long count = summary.count();
double totalBytes = summary.totalAmount();
double mean = summary.mean();
```

**Когда применять:** размер payload, количество строк в batch, размер загружаемых файлов – везде, где интересно не просто среднее, а распределение значений (медиана, хвосты). Для простого «текущего размера» хватит `Gauge`; `DistributionSummary` подходит для агрегатов по измерениям и оценки распределения.

В этом примере `count=2`, `totalAmount=1536` байт, `mean=768` байт. Пары 1024/512 и 768/768 дают одинаковые число, сумму и среднее. Корзины или максимум могут различить часть таких выборок. Агрегаты не хранят порядок и все исходные размеры. [Документация DistributionSummary](https://docs.micrometer.io/micrometer/reference/concepts/distribution-summaries.html)

## Q9. Когда использовать LongTaskTimer?

> [!quiz-input]
>
> ~~~text
> Сейчас LongTaskTimer наблюдает две активные задачи возрастом
> 4 и 7 минут. Оповещение нужно, только если хотя бы одна активная
> задача работает строго дольше 10 минут. Какой сигнал использовать
> и сработает ли оповещение при этом снимке?
> ~~~

`LongTaskTimer` нужен для долгих задач (минуты, часы), за которыми хочется наблюдать **прямо во время выполнения**, не дожидаясь конца. Классический пример: batch-джоба зависла на 40 минут – обычный `Timer` не покажет ничего, пока она не завершится, а `LongTaskTimer` в каждый scrape сообщает, что задача всё ещё активна и сколько уже работает.

```java
LongTaskTimer taskTimer = LongTaskTimer.builder("batch.job")
    .register(registry);

LongTaskTimer.Sample sample = taskTimer.start();
try {
    // долгий процесс (минуты, часы)
    processBatch();
} finally {
    sample.stop();
}

// Из другого потока, пока processBatch() ещё работает
taskTimer.activeTasks();
taskTimer.duration(TimeUnit.SECONDS);
taskTimer.max(TimeUnit.SECONDS);
```

**Отличие от Timer:**
Обычный `Timer` получает длительность после завершения операции. `LongTaskTimer` показывает активные задачи с момента старта. Для двух задач возрастом 4 и 7 минут сумма равна 11 минутам, максимум равен 7. Для оповещения о любой задаче старше 10 минут нужен максимум. После `stop()` задача исчезает из активных.

Средний возраст равен 5,5 минуты. При остановке задачи возрастом 7 минут на том же снимке остаётся одна активная задача, её возраст около 4 минут. Для порога 10 минут проверка максимума становится истинной, если старшая задача продолжает работать и её возраст достигает 11 минут.

## Q10. (!) Что такое Tags и зачем они нужны?

> [!quiz-input]
>
> ~~~text
> Одна реплика, один Counter по имени. Теги method (2 значения),
> status (3 значения) и uri. Наблюдались 1000 буквальных путей
> /orders/{id}, по одному на ID. У каждого пути встречались все
> сочетания method и status. Других тегов и фильтров нет.
> Сколько Meter ID при буквальном uri и в отдельном прогоне,
> где uri до регистрации заменяют на общий шаблон /orders/{id}?
> ~~~

Теги задают измерения метрики. Например, `method` и `status` позволяют группировать запросы по методу и коду ответа. Каждая наблюдаемая комбинация образует отдельный идентификатор. Один таймер может породить несколько рядов, включая счётчики корзин.

```java
// Тег при создании метрики
Counter.builder("http.requests")
    .tag("method", "POST")
    .tag("status", "500")
    .tag("endpoint", "/api/orders")
    .register(registry);
```

**Общие теги (common tags)** – добавляются ко всем метрикам реестра. Так помечают принадлежность приложению, региону, версии, чтобы потом отличать метрики разных инстансов в общем Prometheus:
```java
registry.config()
    .commonTags("application", "order-service")
    .commonTags("region", "eu-west-1")
    .commonTags("version", "1.2.3");
```

В Spring Boot через `application.yml`:
```yaml
management:
  metrics:
    tags:
      application: ${spring.application.name}
      environment: production
```

В заданном трафике буквальные пути дают `2 × 3 × 1000 = 6000` идентификаторов. Нормализация всех путей до регистрации даёт `2 × 3 × 1 = 6`. При разреженном трафике считаются фактически зарегистрированные комбинации. Общий тег `application=order-service` постоянен для этого реестра, а `method` и `status` различают измерения отдельных операций. Используй шаблон `/orders/{id}`. Конкретный ID заказа оставь в трассировке. Задавай общие теги до регистрации измерителей.

## Q11. Какие соглашения по именованию метрик?

> [!quiz-input]
>
> ~~~text
> В приложении зарегистрирован registry.counter("orders.accepted").
> Micrometer 1.18.0, Prometheus Java Client 1.10.0.
> Включены endpoint metrics и стандартный экспорт Prometheus.
> Переименований нет. Какое имя искать сначала в
> /actuator/metrics/{name}, затем для накопительного ряда в PromQL?
> ~~~

Micrometer рекомендует строчные слова через точку. Для счётчика `orders.accepted` используй логическое имя `orders.accepted` в `/actuator/metrics/{name}` и `orders_accepted_total` в PromQL. Для таймера `orders.lookup` ищи `orders_lookup_seconds_count` и `orders_lookup_seconds_sum`.

У экспортёра есть особый случай. В Micrometer 1.18.0 с Prometheus Java Client 1.10.0 при стандартных настройках `orders.created` экспортируется как `orders_total`: клиент удаляет зарезервированный суффикс `_created` при нормализации, затем добавляет `_total` для счётчика. Логическое имя в Micrometer остаётся `orders.created`. Проверяй фактический экспорт при переносе приложений между версиями. [PrometheusNaming 1.10.0](https://github.com/prometheus/client_java/blob/v1.10.0/prometheus-metrics-model/src/main/java/io/prometheus/metrics/model/snapshots/PrometheusNaming.java)

## Q12. (!) Как Micrometer интегрирован в Spring Boot?

> [!quiz-input]
>
> ~~~text
> Spring Boot 4.2.0 с Actuator и micrometer-registry-prometheus.
> Реестр создан, доступ к prometheus разрешён, базовый путь стандартный.
> В HTTP exposure включён только health.
> Что изменить, чтобы открыть HTTP-сбор и сохранить health?
> ~~~

Actuator подключает ядро Micrometer. Spring Boot настраивает реестры по зависимостям, свойствам и пользовательским бинам. Если внешнего реестра нет, возможен резервный `SimpleMeterRegistry`. Проверь отдельно создание реестра, доступность HTTP-эндпоинта и сетевой доступ к нему.

**Зависимости:**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
<dependency>
    <groupId>io.micrometer</groupId>
    <artifactId>micrometer-registry-prometheus</artifactId>
</dependency>
```

**Конфигурация:**
```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  prometheus:
    metrics:
      export:
        enabled: true
```

`MeterRegistry` доступен через `@Autowired`:
```java
@Service
public class OrderService {
    private final Counter orderCounter;

    public OrderService(MeterRegistry registry) {
        this.orderCounter = registry.counter("orders.created");
    }

    public void onOrderCreated() {
        orderCounter.increment();
    }
}
```

В сценарии с готовым реестром и разрешённым доступом изменение HTTP exposure на `health,prometheus` публикует оба эндпоинта. `metrics` служит для диагностики по логическому имени и для scrape не требуется. Свойство экспорта управляет реестром, а список HTTP exposure управляет публикацией эндпоинта. [Actuator endpoints](https://docs.spring.io/spring-boot/reference/actuator/endpoints.html)

## Q13. Какие метрики Spring Boot регистрирует автоматически?

> [!quiz-input]
>
> ~~~text
> Spring Boot 4.2.0, Actuator и встроенный Tomcat.
> Штатная автоконфигурация активна, фильтров нет, JVM-метрики видны.
> server.tomcat.mbeanregistry.enabled=false
> Метрика tomcat.threads.busy отсутствует. Как получить штатные
> метрики пула потоков Tomcat и где проверить результат?
> ~~~

Набор зависит от библиотек, бинов и настроек. Например, для HTTP нужна обработка запросов, для метрик пула нужен сам пул. Некоторые серии появляются только после первого события.

**JVM:**
- `jvm.memory.used` / `jvm.memory.max` – heap/non-heap по регионам
- `jvm.gc.pause` – время GC пауз
- `jvm.threads.live` / `jvm.threads.daemon`
- `jvm.classes.loaded`

**HTTP (Spring MVC / WebFlux):**
- `http.server.requests` – по методу, URI, статусу, исключению

**HikariCP (connection pool):**
- `hikaricp.connections.active` / `hikaricp.connections.idle`
- `hikaricp.connections.acquire` – время получения соединения

**Tomcat** (для встроенного Tomcat включи `server.tomcat.mbeanregistry.enabled=true`):
- `tomcat.threads.busy` / `tomcat.threads.current`
- `tomcat.sessions.active.current`

**Logback:**
- `logback.events` – по уровню (ERROR, WARN, INFO...)

**Cache (например, Caffeine или Ehcache 3 через JCache):**
- Boot связывает с реестром поддерживаемые кеши, доступные при старте. Для Ehcache через JCache нужен соответствующий `CacheManager` и доступная статистика JCache. Поддерживаемые операции и необходимость включить статистику зависят от провайдера.
- `cache.gets`, `cache.puts` и `cache.evictions` зависят от возможностей реализации. Динамически созданный кеш привяжи через `CacheMetricsRegistrar`. [Spring Boot, Cache Metrics](https://docs.spring.io/spring-boot/reference/actuator/metrics.html#actuator.metrics.supported.cache)

## Q14. Как создать кастомную метрику в Spring Boot?

> [!quiz-input]
>
> ~~~text
> SimpleMeterRegistry, timer.count(), ok.count() и fail.count()
> в начале равны нулю. Выполнение каждого вызова обёрнуто
> в timer.record(...). Внутри при обычном возврате pay()
> увеличивается ok. При RuntimeException из pay() увеличивается
> fail, исключение пробрасывается.
> Вызов 1 возвращается нормально. Вызов 2 бросает RuntimeException.
> Вызывающий код его ловит. Что покажут три count() после двух вызовов?
> ~~~

Внедри `MeterRegistry` в сервис для бизнес-событий. Сохрани счётчики с фиксированными тегами в полях. В примере успешным считаем обычный возврат, ошибкой считаем исключение `RuntimeException`. Таймер учитывает оба исхода. Для общей очереди вынеси регистрацию в `MeterBinder`.

**Вариант 1: инжекция MeterRegistry в конструктор (рекомендуется):**
```java
@Service
public class PaymentService {
    private final Counter successCounter;
    private final Counter failureCounter;
    private final Timer processingTimer;

    public PaymentService(MeterRegistry registry) {
        this.successCounter = Counter.builder("payments")
            .tag("status", "success")
            .register(registry);
        this.failureCounter = Counter.builder("payments")
            .tag("status", "failure")
            .register(registry);
        this.processingTimer = Timer.builder("payment.processing.time")
            .register(registry);
    }

    public PaymentResult process(Payment payment) {
        return processingTimer.record(() -> {
            try {
                PaymentResult result = doProcess(payment);
                successCounter.increment();
                return result;
            } catch (RuntimeException e) {
                failureCounter.increment();
                throw e;
            }
        });
    }
}
```

**Вариант 2: через `MeterBinder` (для переиспользуемой инструментации):**
```java
@Component
public class OrderQueueMetrics implements MeterBinder {
    private final BlockingQueue<Order> queue;

    public OrderQueueMetrics(BlockingQueue<Order> queue) {
        this.queue = queue;
    }

    @Override
    public void bindTo(MeterRegistry registry) {
        Gauge.builder("orders.queue.size", queue, Queue::size)
            .description("Current order queue depth")
            .register(registry);
    }
}
```

После первого вызова `timer/ok/fail = 1/1/0`, после второго `2/1/1`. Обёртка `Timer.record` записывает длительность и при исключении, которое уходит вызывающему. Если ошибка представлена обычным возвращаемым значением, определяй бизнес-исход по этому значению: текущая проверка по исключению сочтёт вызов успешным.

## Q15. Что такое аннотация @Timed?

> [!quiz-input]
>
> ~~~text
> Spring AOP без weaving, TimedAspect активен. В бине OrderLookup
> публичный getOrder(id) помечен @Timed("orders.get").
> Вызов 1: внешний клиент вызывает getOrder(id) через прокси.
> Вызов 2: внешний клиент вызывает refresh(id) того же бина.
> Тело refresh вызывает this.getOrder(id) и затем обновляет кеш.
> Как сохранить декларативный замер именно getOrder на обоих путях?
> ~~~

`@Timed` задаёт параметры таймера. Для обычного сервиса со Spring AOP вызов должен проходить через прокси. В Spring Boot 4.2 можно включить `management.observations.annotations.enabled=true` при наличии `aspectjweaver` (например, через `spring-boot-starter-aspectj`).

```java
@Service
public class OrderLookup {
    private final OrderRepository repository;

    public OrderLookup(OrderRepository repository) {
        this.repository = repository;
    }

    @Timed(value = "orders.get", histogram = true)
    public Order getOrder(Long id) {
        return repository.findById(id).orElseThrow();
    }
}
```

При ручной настройке Spring AOP вместо автоматической регистрации аспекта можно объявить бин:
```java
@Bean
public TimedAspect timedAspect(MeterRegistry registry) {
    return new TimedAspect(registry);
}
```

**Подводный камень:** это обычный AOP proxy, поэтому он не срабатывает при self-invocation – когда метод с `@Timed` вызывается из другого метода того же бина, минуя прокси (подробнее в [Spring AOP](../frameworks/spring/spring-aop-interview.md)).

На первом пути внешний вызов пересекает прокси, на втором прямой вызов `this.getOrder(id)` не пересекает его. Выдели `getOrder` в отдельный Spring-сервис и направь оба пути через внедрённый прокси этого сервиса. Так обновление кеша остаётся за пределами измеряемой операции.

Если пометить ещё и `refresh` именем `orders.get`, замер охватит весь внешний метод. Стандартный `TimedAspect` добавит теги `class` и `method`, поэтому `method=getOrder` и `method=refresh` образуют разные идентификаторы даже при одинаковом имени. Запрос, суммирующий ряды без `method`, может смешать длительности этих операций. При необходимости измеряй весь `refresh` отдельно. [TimedAspect 1.18.0](https://raw.githubusercontent.com/micrometer-metrics/micrometer/v1.18.0/micrometer-core/src/main/java/io/micrometer/core/aop/TimedAspect.java) · [Spring AOP](https://docs.spring.io/spring-framework/reference/core/aop/proxying.html)

## Q16. (!) Как настроить перцентили и гистограммы?

> [!quiz-input]
>
> ~~~text
> Реплики одного сервиса экспортируют lookup_seconds_bucket
> с одинаковыми границами le. Нагрузка на реплики различается.
> За последние 5 минут приросты накопительных корзин составили:
>               le="0.1" (100 мс)    le="+Inf" (все запросы)
>   реплика X          850                    900
>   реплика Y           50                    100
> Как по этим рядам в PromQL оценить p95 запросов всего сервиса?
> ~~~

`publishPercentiles` вычисляет квантили локально для конкретного идентификатора. Так можно получить p95 одного процесса.
```java
Timer.builder("http.request.duration")
    .publishPercentiles(0.5, 0.95, 0.99)  // p50, p95, p99
    .register(registry);
```
Среднее двух p95 не восстанавливает общий p95. Для группы реплик выбери второй способ. Опубликуй одинаковые границы корзин и агрегируй их в Prometheus.
```java
Timer.builder("http.request.duration")
    .publishPercentileHistogram(true)  // отдаёт buckets, Prometheus вычисляет histogram_quantile()
    .register(registry);
```
Для классической гистограммы сохрани `le` при суммировании. Точность оценки зависит от границ корзин.

```promql
histogram_quantile(0.95, sum by (le) (rate(http_request_duration_seconds_bucket[5m])))
```

В примере предполагается один сервис. Для нескольких сервисов добавь фильтр или группировку по сервису. Ниже конфигурация гистограммы встроенного HTTP-таймера. Для одного имени в Prometheus используй согласованный тип экспорта во всех репликах.
```yaml
management:
  metrics:
    distribution:
      # Границы SLO дополняют стандартные корзины.
      percentiles-histogram:
        http.server.requests: true
      slo:
        http.server.requests: 50ms,100ms,200ms,500ms
```

Для задачи подставь имя `lookup_seconds_bucket` в запрос выше. Складываются скорости рядов с тем же `le`. Из данных задачи 900 из 1000 запросов уложились в 100 мс, поэтому искомый ранг выше границы 100 мс. Девятикратное отношение 900 к 100 относится к приростам корзины `+Inf`. Для корзины 100 мс отношение другое. `rate` даёт оценки скоростей, в том числе с учётом перезапусков. Если показаны только 100 мс и `+Inf` и это все доступные границы, Prometheus возвращает верхнюю границу предпоследней корзины для квантиля в `+Inf`; численно оценить хвост выше 100 мс по этим двум корзинам нельзя. [PromQL](https://prometheus.io/docs/prometheus/latest/querying/functions/)

## Q17. Что такое SLO (Service Level Objective) в Micrometer?

> [!quiz-input]
>
> ~~~text
> Группа: все завершённые запросы одного сервиса по всем репликам.
> Цель за 5 минут: не менее 99% группы за 100 мс включительно.
> По окну уже рассчитаны суммы скоростей, в запросах/с:
>   bucket{le="0.1"} (le в секундах, накопительная корзина) = 198
>   count (все завершённые запросы той же группы)         = 200
> Какова доля запросов в пределах порога? Выполнена ли цель?
> ~~~

Цель может звучать так. За пять минут не менее 99% запросов должны завершиться за 100 мс включительно. `serviceLevelObjectives` задаёт границы накопительных корзин. Проверку целевой доли выполняет запрос или правило оповещения.

```java
Timer.builder("http.request.duration")
    .serviceLevelObjectives(
        Duration.ofMillis(50),
        Duration.ofMillis(100),
        Duration.ofMillis(200)
    )
    .register(registry);
```

В Prometheus это превращается в:
```
http_request_duration_seconds_bucket{le="0.05"} 1234
http_request_duration_seconds_bucket{le="0.1"} 5678
http_request_duration_seconds_bucket{le="0.2"} 9012
```

Для одного сервиса при ненулевом трафике сложи скорости по всем репликам. Так метки числителя и знаменателя совпадут. Проверь запись значения `le` в своём Prometheus. При нулевой скорости в знаменателе наблюдений нет и доля не определена. Отделяй это состояние от нулевой доли при положительном знаменателе. В заданных данных `100 × 198 / 200 = 99%`: цель выполняется на границе.

```promql
# Процент запросов за 100 мс или быстрее
100 * sum(rate(http_request_duration_seconds_bucket{le="0.1"}[5m]))
  / sum(rate(http_request_duration_seconds_count[5m]))
```

## Q18. Что такое MeterFilter?

> [!quiz-input]
>
> ~~~text
> До регистрации для http.server.requests задан
> maximumAllowableTags с ключом uri, пределом 100 и MeterFilter.deny().
> Уже приняты 100 разных uri с method=GET, в том числе /orders.
> Другие фильтры отсутствуют. Последовательно регистрируют два Timer:
> 1. uri=/new, method=GET.
> 2. uri=/orders, method=POST. Такой пары ещё не было.
> Что получит код в каждой попытке? Обе метрики пробуют записать.
> ~~~

`MeterFilter` меняет идентификатор, решает, разрешить ли регистрацию, и может настроить распределение. Добавляй фильтры до регистрации. При отказе код получает пустой измеритель. В примере после 100 разных `uri` новые значения отклоняются. Уже принятые маршруты продолжают учитываться. Другие теги могут умножать число рядов.

```java
@Bean
public MeterRegistryCustomizer<MeterRegistry> metricsCustomizer() {
    return registry -> registry.config()
        // запретить метрики по паттерну
        .meterFilter(MeterFilter.deny(id ->
            id.getName().startsWith("jvm.buffer")))
        // ограничить кардинальность тега uri
        .meterFilter(MeterFilter.maximumAllowableTags(
            "http.server.requests", "uri", 100, MeterFilter.deny()))
        // добавить тег ко всем метрикам
        .commonTags("env", "production");
}
```

**Встроенные фильтры:**
- `MeterFilter.deny()` – запрещает регистрацию
- `MeterFilter.accept()` – разрешает явно
- `MeterFilter.ignoreTags(...)` – удаляет теги
- `MeterFilter.maximumAllowableTags(...)` – ограничивает кардинальность

Запись в пустой измеритель нового маршрута теряется. Для ранее принятого `/orders` тег `method=POST` может создать ещё один Meter ID. Число разных `uri` при этом остаётся 100. Чтобы осознанно объединять пути, настрой нормализацию тега до регистрации.

## Q19. (!) Как настроить экспорт метрик в Prometheus?

> [!quiz-input]
>
> ~~~text
> Из сети Prometheus ручной GET
> http://orders:8080/actuator/prometheus возвращает 200 и метрики.
> Текущее задание обращается к /metrics и получает 404:
>   - job_name: orders
>     metrics_path: /metrics
>     static_configs:
>       - targets: ["orders:8080"]
> Стандартный путь Actuator сохраняем. Что изменить в задании?
> ~~~

Prometheus периодически запрашивает метрики. Потребуются Actuator из Q12 и реестр Prometheus. В Boot 3 и 4 свойство экспорта называется `management.prometheus.metrics.export.enabled`. Старый путь `management.metrics.export.prometheus.enabled` относится к Boot 2.
```xml
<dependency>
    <groupId>io.micrometer</groupId>
    <artifactId>micrometer-registry-prometheus</artifactId>
</dependency>
```

**2. application.yml:**
```yaml
management:
  endpoints:
    web:
      exposure:
        include: prometheus
  prometheus:
    metrics:
      export:
        enabled: true
  metrics:
    tags:
      application: ${spring.application.name}
```

При стандартных путях проверь `GET /actuator/prometheus` из сети сборщика. Разреши доступ только доверенным клиентам. В примере имя `orders` разрешается из сети сборщика. Если оба процесса запущены на одном хосте и приложение доступно на loopback, можно использовать `localhost:8080`.

**4. prometheus.yml (настройка scraping):**
```yaml
scrape_configs:
  - job_name: 'spring-app'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['orders:8080']
    scrape_interval: 15s
```

**Итог:** Spring Boot + `micrometer-registry-prometheus` → endpoint `/actuator/prometheus` → Prometheus scrapes → Grafana визуализирует.

С исходным `metrics_path: /metrics` коллектор получает 404 и регистрирует `up=0` после неудачного сбора. После смены пути при том же доступе и корректном формате ответа следующий успешный scrape даёт `up=1`. Ручной HTTP 200 проверяет endpoint, а `up` проверяет фактический сбор. [Prometheus scrape_config](https://prometheus.io/docs/prometheus/latest/configuration/configuration/#scrape_config)

## Q20. Что такое MeterBinder?

> [!quiz-input]
>
> ~~~text
> В нескольких Spring Boot сервисах есть долгоживущая
> BlockingQueue<Order> с фиксированной ёмкостью 10.
> Автоконфигурация метрик включена. Нужен переиспользуемый компонент,
> который при каждом опросе показывает размер и свободные места.
> В двух последовательных снимках размер равен 2 и 7.
> Как организовать регистрацию измерителей?
> ~~~

`MeterBinder` группирует регистрацию измерителей ресурса. Spring Boot при включённой автоконфигурации метрик вызывает `bindTo(MeterRegistry)` у таких бинов. При сборе вызываются функции чтения уже зарегистрированных метрик. Для очереди с фиксированной ёмкостью можно наблюдать и заполненность, и свободные места.

```java
@Bean
MeterBinder queueMetrics(BlockingQueue<Order> queue) {
    return registry -> {
        Gauge.builder("orders.queue.depth", queue, Queue::size)
            .register(registry);
        Gauge.builder("orders.queue.remaining", queue, BlockingQueue::remainingCapacity)
            .register(registry);
    };
}
```

Очередь должна жить вместе с сервисом. Если несколько очередей используют одно имя метрики, различай их ограниченным тегом `queue`. В тесте без Spring вызови `bindTo` вручную с `SimpleMeterRegistry` и проверь значения до и после добавления заказа.

При снимке размера 2 значения равны 2 и 8, при снимке размера 7 получаем 7 и 3. Gauge обращаются к очереди, поэтому старый числовой снимок не подменяет новое состояние. Если измерители считываются раздельно при конкурентных изменениях, их значения могут относиться к разным моментам.

## See also

- [Observability](observability-interview.md) – три столпа наблюдаемости: метрики, логи, трейсинг
- [Prometheus и Grafana](prometheus-grafana-interview.md) – Prometheus scraping, PromQL, Grafana дашборды
- [OpenTelemetry](opentelemetry-interview.md) – стандарт CNCF для трассировки, метрик и логов
- [Spring Boot Actuator](../frameworks/spring/spring-boot-actuator-interview.md) – health checks, info, metrics endpoint
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) – auto-configuration, starter dependencies
- [Spring AOP](../frameworks/spring/spring-aop-interview.md) – механизм @Timed annotation (AOP proxy)
- [JVM Performance Tuning](../performance/jvm-performance-tuning-interview.md) – JVM метрики: GC, heap, threads
- [Database Performance](../performance/database-performance-interview.md) – метрики пулов соединений HikariCP
- [Jaeger и Zipkin](jaeger-zipkin-interview.md) – распределённый трейсинг рядом с метриками
- [Шпаргалка: Micrometer](../../monitoring/metrics/micrometer.md) – теория
