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

Micrometer отделяет код измерения от способа публикации. Подобно SLF4J для логов, он сокращает зависимость от API конкретного поставщика. Сервис регистрирует счётчик через `MeterRegistry`. Для Prometheus и Datadog можно подключить разные реализации реестра.

```java
Counter counter = Counter.builder("orders.created")
    .tag("region", "eu-west")
    .register(registry);
counter.increment();
```

При миграции проверь единицы, экспортируемые имена, поддержку гистограмм и запросы дашбордов. Grafana может строить графики по данным Prometheus.

## Q2. Что такое MeterRegistry?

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

## Q3. Как работает CompositeMeterRegistry?

`CompositeMeterRegistry` объединяет несколько реестров за единым фасадом: метрику регистрируешь один раз через composite, а под капотом она создаётся и обновляется во всех вложенных реестрах сразу. Это нужно, когда метрики надо отправлять одновременно в несколько систем – например, в Prometheus для прода и в локальный `SimpleMeterRegistry` для отладки.

```java
CompositeMeterRegistry composite = new CompositeMeterRegistry();
composite.add(new SimpleMeterRegistry());
composite.add(new PrometheusMeterRegistry(PrometheusConfig.DEFAULT));

Counter counter = composite.counter("requests");
counter.increment(); // записывается в оба реестра
```

Если создать счётчик в пустом composite, его приращения до подключения первого реестра пропадут. Новый реестр получает уже зарегистрированные измерители без истории. В Spring Boot внедряй `MeterRegistry`. Конкретный класс зависит от конфигурации и доступных бинов.

## Q4. (!) Какие типы метрик поддерживает Micrometer?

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

## Q5. (!) Как работает Counter?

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

## Q6. (!) Как работает Gauge?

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

## Q8. Что такое DistributionSummary?

`DistributionSummary` собирает число, сумму и распределение неотрицательных величин, например размеров сообщений. `Timer` имеет отдельный API для времени. При записи укажи длительность, а базовую единицу экспорта выберет реестр. Для Prometheus это секунды.

```java
DistributionSummary summary = DistributionSummary.builder("request.payload.size")
    .baseUnit("bytes")
    .publishPercentiles(0.5, 0.95)
    .register(registry);

summary.record(1024);    // размер запроса в байтах
summary.record(512);

double mean = summary.mean();
double count = summary.count();
```

**Когда применять:** размер payload, количество строк в batch, размер загружаемых файлов – везде, где интересно не просто среднее, а распределение значений (медиана, хвосты). Для простого «текущего размера» хватит `Gauge`; `DistributionSummary` нужен, когда важна история отдельных замеров.

## Q9. Когда использовать LongTaskTimer?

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

## Q10. (!) Что такое Tags и зачем они нужны?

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

Для двух методов и трёх статусов возможно до шести комбинаций на экземпляр при прочих равных. Используй шаблон `/orders/{id}`. Конкретный ID заказа оставь в трассировке. Задавай общие теги до регистрации измерителей.

## Q11. Какие соглашения по именованию метрик?

Micrometer рекомендует строчные слова через точку. Например, `registry.counter("orders.created")` в стандартном экспорте Prometheus даёт `orders_created_total`. Для таймера `orders.lookup` ищи `orders_lookup_seconds_count` и `orders_lookup_seconds_sum`. Суффиксы формирует соглашение реестра. В `/actuator/metrics` используй исходное имя Micrometer.

## Q12. (!) Как Micrometer интегрирован в Spring Boot?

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

## Q13. Какие метрики Spring Boot регистрирует автоматически?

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

**Cache (Caffeine, EhCache):**
- `cache.gets` / `cache.puts` / `cache.evictions`

## Q14. Как создать кастомную метрику в Spring Boot?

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

## Q15. Что такое аннотация @Timed?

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

## Q16. (!) Как настроить перцентили и гистограммы?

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

## Q17. Что такое SLO (Service Level Objective) в Micrometer?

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

Для одного сервиса при ненулевом трафике сложи скорости по всем репликам. Так метки числителя и знаменателя совпадут. Проверь запись значения `le` в своём Prometheus. При отсутствии запросов отдельно определи поведение оповещения.

```promql
# Процент запросов за 100 мс или быстрее
100 * sum(rate(http_request_duration_seconds_bucket{le="0.1"}[5m]))
  / sum(rate(http_request_duration_seconds_count[5m]))
```

## Q18. Что такое MeterFilter?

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

## Q19. (!) Как настроить экспорт метрик в Prometheus?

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

При стандартных путях проверь `GET /actuator/prometheus` из сети сборщика. Разреши доступ только доверенным клиентам. В примере приложение и сборщик доступны друг другу через localhost. Для разных контейнеров укажи доступный адрес приложения.

**4. prometheus.yml (настройка scraping):**
```yaml
scrape_configs:
  - job_name: 'spring-app'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['localhost:8080']
    scrape_interval: 15s
```

**Итог:** Spring Boot + `micrometer-registry-prometheus` → endpoint `/actuator/prometheus` → Prometheus scrapes → Grafana визуализирует.

## Q20. Что такое MeterBinder?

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
