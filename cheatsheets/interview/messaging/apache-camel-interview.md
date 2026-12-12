---
title: "Вопросы на собеседовании: Apache Camel"
description: "Интеграционный фреймворк Apache Camel: RouteBuilder и DSL, модель Exchange, EIP, error handling, Spring Boot, Saga и тестирование"
tags:
  - interview
  - messaging
  - apache-camel
type: "interview"
difficulty: "intermediate"
aliases:
  - "Apache Camel interview"
  - "Apache Camel собеседование"
  - "Apache Camel вопросы"
related:
  - "[[apache-camel]]"
updated: "2026-12-12"
---

# Вопросы на собеседовании: `Apache Camel`

`Apache Camel` — это open-source интеграционный фреймворк, который реализует каталог Enterprise Integration Patterns (EIP) поверх 300+ готовых компонентов: от файлов и HTTP до Kafka, JMS и облачных API. На собеседованиях по messaging/integration его спрашивают, чтобы проверить, понимаете ли вы маршрутизацию сообщений, модель `Exchange`, обработку ошибок и trade-offs между «оркестратором интеграций» и брокером сообщений.

Дата последнего обновления: 2026-12-12

## Полезные ссылки

### Официальная документация

- [Apache Camel](https://camel.apache.org/) публикует документацию компонентов, EIP и DSL.
- [Camel: User Manual](https://camel.apache.org/manual/) — концепции: `CamelContext`, маршруты, `Exchange`
- [Camel: Enterprise Integration Patterns](https://camel.apache.org/components/latest/eips/enterprise-integration-patterns.html) — список реализованных EIP
- [Camel: Saga EIP](https://camel.apache.org/components/latest/eips/saga-eip.html) — Saga/LRA
- [Enterprise Integration Patterns (Hohpe & Woolf)](https://www.enterpriseintegrationpatterns.com/) — первоисточник каталога паттернов
- [Baeldung: Apache Camel](https://www.baeldung.com/apache-camel-intro) — туториал
- [Baeldung: Apache Camel with Spring Boot](https://www.baeldung.com/apache-camel-spring-boot) — интеграция со Spring Boot

## Содержание

- [Полезные ссылки](#полезные-ссылки)

**Основы и модель**
- [Q1. (!) Что такое Apache Camel и какую задачу он решает](#q1--что-такое-apache-camel-и-какую-задачу-он-решает)
- [Q2. (!) Что такое CamelContext, Route, Endpoint и Component](#q2--что-такое-camelcontext-route-endpoint-и-component)
- [Q3. Что такое Exchange и Message; чем headers отличаются от properties и body](#q3-что-такое-exchange-и-message-чем-headers-отличаются-от-properties-и-body)
- [Q4. Что такое RouteBuilder и какие есть DSL (Java/XML/YAML)](#q4-что-такое-routebuilder-и-какие-есть-dsl-javaxmlyaml)
- [Q5. Как устроен URI эндпоинта; consumer vs producer](#q5-как-устроен-uri-эндпоинта-consumer-vs-producer)

**Enterprise Integration Patterns**
- [Q6. (!) Как работает Content-Based Router (choice/when/otherwise)](#q6--как-работает-content-based-router-choicewhenotherwise)
- [Q7. Splitter и Aggregator: чем отличаются и как собирают результат](#q7-splitter-и-aggregator-чем-отличаются-и-как-собирают-результат)
- [Q8. Чем отличаются `Multicast`, `Recipient List` и `Dynamic Router`?](#q8-чем-отличаются-multicast-recipient-list-и-dynamic-router)
- [Q9. Wire Tap и Message Filter](#q9-wire-tap-и-message-filter)

**Надёжность и обработка ошибок**
- [Q10. (!) Как обрабатывать ошибки: onException, DeadLetterChannel, doTry/doCatch](#q10--как-обрабатывать-ошибки-onexception-deadletterchannel-dotrydocatch)
- [Q11. Как работает RedeliveryPolicy](#q11-как-работает-redeliverypolicy)
- [Q12. Что такое Saga EIP и как реализуется LRA](#q12-что-такое-saga-eip-и-как-реализуется-lra)

**Интеграция, тестирование, эксплуатация**
- [Q13. Как Camel интегрируется со Spring Boot](#q13-как-camel-интегрируется-со-spring-boot)
- [Q14. (!) Camel vs Spring Integration vs Kafka: когда что выбирать](#q14--camel-vs-spring-integration-vs-kafka-когда-что-выбирать)
- [Q15. Как тестировать маршруты: CamelTestSupport, AdviceWith, Mock](#q15-как-тестировать-маршруты-cameltestsupport-advicewith-mock)
- [Q16. Type converters и observability (Micrometer, tracing)](#q16-type-converters-и-observability-micrometer-tracing)

- [See also](#see-also)

## Q1. (!) Что такое Apache Camel и какую задачу он решает

`Apache Camel` — интеграционный фреймворк для соединения разнородных систем по единому API. Он берёт на себя «клей» между протоколами и форматами: вы описываете маршрут сообщения, а Camel занимается транспортом, преобразованием типов и применением паттернов интеграции.

Ключевые свойства:

- **Реализация EIP.** Camel — это исполняемая версия каталога Enterprise Integration Patterns (Hohpe & Woolf): Content-Based Router, Splitter, Aggregator и т.д. — это не абстракции из книги, а готовые DSL-конструкции.
- **300+ компонентов.** Из коробки есть коннекторы к файлам, HTTP/REST, JMS/AMQP, Kafka, базам данных, SFTP, почте, облачным сервисам (AWS S3/SQS/SNS, Azure) и многому другому.
- **Маршрут как первоклассная сущность.** Логика «откуда взять — что сделать — куда отправить» описывается декларативно через DSL.

Компонент берёт на себя работу с протоколом. При переходе с файлов на Kafka отдельно проверьте сериализацию, момент подтверждения обработки и поведение при повторной доставке.

**Итог:** Camel — это оркестратор интеграций и «медиатор» между системами, а не брокер сообщений. Он не хранит сообщения долго и не является транспортом сам по себе — он маршрутизирует и преобразует то, что течёт через него.

## Q2. (!) Что такое CamelContext, Route, Endpoint и Component

Это четыре базовых строительных блока, и на собеседовании важно не путать их уровни.

- **`CamelContext`** — runtime-система Camel, контейнер, который связывает всё вместе: маршруты, компоненты, эндпоинты, type converters, error handlers. Жизненный цикл (`start()`/`stop()`) — на нём.
- **`Route`** — маршрут: цепочка обработки от одного `from(...)` (источник) через шаги до одного или нескольких `to(...)` (получателей).
- **`Component`** — фабрика эндпоинтов для конкретного протокола (`file`, `http`, `kafka`, `jms`). Имя компонента — это схема в URI.
- **`Endpoint`** — конкретный канал, через который сообщение входит или выходит, заданный URI (`file:/data/in`, `kafka:orders`).

```text
CamelContext
 ├── Route 1: from("file:/in") → process → to("kafka:orders")
 ├── Route 2: from("kafka:orders") → ...
 ├── Components: file, kafka, http, ...
 └── TypeConverters, ErrorHandlers
```

**Подвох:** один `Component` (например `kafka`) порождает много `Endpoint` (по одному на топик/настройку). Component — singleton-фабрика, Endpoint — конкретный адрес.

## Q3. Что такое Exchange и Message; чем headers отличаются от properties и body

`Exchange` — это контейнер, который Camel создаёт при поступлении сообщения и проносит через весь маршрут. Внутри него живут `Message` и метаданные.

Структура `Message`:

- **`body`** — полезная нагрузка (тело). Может быть `String`, `byte[]`, POJO, поток — что угодно.
- **`headers`** — пара ключ-значение, живущая в пределах одного `Message` (передаётся между шагами, часто маппится в HTTP-заголовки / JMS-properties на транспорте).
- **`attachments`** — вложения (например для email/SOAP).

У `Exchange` отдельно есть:

- **`properties`** — метаданные уровня всего `Exchange`, живут от начала до конца маршрута (шире по времени жизни, чем headers).
- **`exchangePattern`** (MEP) — `InOnly` (fire-and-forget) или `InOut` (request-reply).

| Что | Уровень | Время жизни | Типичное применение |
|-----|---------|-------------|---------------------|
| `body` | Message | сообщение | полезная нагрузка |
| `headers` | Message | пока живёт текущий Message | маршрутизация, метаданные, маппинг в транспортные заголовки |
| `properties` | Exchange | весь маршрут целиком | сквозной контекст, временные флаги |

```java
public void process(Exchange exchange) {
    String body = exchange.getIn().getBody(String.class);
    Object orderId = exchange.getIn().getHeader("orderId");
    exchange.setProperty("startedAt", System.currentTimeMillis());
}
```

В современном процессоре обращайтесь к текущему сообщению через `exchange.getMessage()`. Например, `exchange.getMessage().setBody(result)` сохраняет заголовки при замене тела. Шаблон `InOut` сообщает о необходимости ответа.

## Q4. Что такое RouteBuilder и какие есть DSL (Java/XML/YAML)

`RouteBuilder` — базовый класс, в котором определяются маршруты: вы наследуетесь от него и переопределяете метод `configure()`.

**Java DSL** — самый мощный вариант (fluent API, доступны все фичи):

```java
public class OrderRoute extends RouteBuilder {
    @Override
    public void configure() {
        from("file:/data/in?noop=true")
            .routeId("order-import")
            .log("Получен файл: ${header.CamelFileName}")
            .unmarshal().json(Order.class)
            .to("kafka:orders");
    }
}
```

**XML DSL** — конфигурация без перекомпиляции (удобно, когда правят интеграторы):

```xml
<route id="order-import">
    <from uri="file:/data/in?noop=true"/>
    <to uri="kafka:orders"/>
</route>
```

**YAML DSL** — компактный декларативный вариант (популярен в Camel K / cloud-native сценариях):

```yaml
- route:
    id: order-import
    from:
      uri: "file:/data/in?noop=true"
      steps:
        - to:
            uri: "kafka:orders"
```

| DSL | Плюсы | Минусы |
|-----|-------|--------|
| Java | все фичи, рефакторинг, типобезопасность | требует компиляции |
| XML | правки без пересборки, привычно интеграторам | многословно, нет полноты Java-фич |
| YAML | компактно, cloud-native (Camel K) | ограниченнее Java, чувствителен к отступам |

**Итог:** для приложений на JVM по умолчанию берут Java DSL; XML/YAML — когда нужна декларативная конфигурация без перекомпиляции.

## Q5. Как устроен URI эндпоинта; consumer vs producer

Эндпоинт задаётся URI вида `схема:контекстный-путь?опции`:

```text
file:/data/in?noop=true&delay=5000
 │     │              │
 │     │              └── опции (query-параметры эндпоинта)
 │     └── контекстный путь (зависит от компонента)
 └── схема = имя компонента
```

Роль эндпоинта зависит от его позиции в маршруте и возможностей компонента. Например, `file` поддерживает обе роли, а `http` выполняет исходящие запросы.

- **Consumer** — когда стоит в `from(...)`: эндпоинт читает входящие сообщения и инициирует маршрут (опрашивает файлы, слушает топик Kafka, принимает HTTP-запрос).
- **Producer** — когда стоит в `to(...)`: эндпоинт отправляет сообщение наружу (пишет файл, публикует в Kafka, делает HTTP-вызов).

Различают также:

- Периодический опрос файловой системы выполняет файловый consumer. Период между опросами задаёт опция `delay`.
- JMS listener получает уведомление о сообщении. Клиент Kafka получает записи вызовом `poll()`. Для входящих HTTP-запросов подходит, например, `platform-http`.

**Подвох с опциями:** опции эндпоинта влияют на его идентичность. `kafka:orders?groupId=a` и `kafka:orders?groupId=b` — это разные эндпоинты, и Camel закэширует их по полному URI.

## Q6. (!) Как работает Content-Based Router (choice/when/otherwise)

Content-Based Router — это маршрутизация по содержимому сообщения. В Camel он выражается конструкцией `choice().when(...).otherwise()`.

```java
from("kafka:orders")
    .choice()
        .when(simple("${body.amount} > 10000"))
            .to("kafka:orders-vip")
        .when(header("country").isEqualTo("RU"))
            .to("kafka:orders-ru")
        .otherwise()
            .to("kafka:orders-default")
    .end();
```

Ключевые моменты:

- Условие проверяется по содержимому: body, header, property — через язык выражений (`simple`, `jsonpath`, `xpath`, `groovy`).
- Срабатывает **первый** подошедший `when` (как `switch` без проваливания) — порядок важен.
- `otherwise()` — ветка по умолчанию; без неё непопавшее сообщение просто проходит дальше по маршруту.
- `.end()` закрывает блок `choice`.

```mermaid
flowchart LR
    A[from: kafka:orders] --> C{choice}
    C -->|amount > 10000| V[kafka:orders-vip]
    C -->|country == RU| R[kafka:orders-ru]
    C -->|otherwise| D[kafka:orders-default]
```

**Подвох:** забыть `.end()` — тогда последующие шаги маршрута ошибочно попадут внутрь блока `choice`. Это классическая ошибка на code-review.

## Q7. Splitter и Aggregator: чем отличаются и как собирают результат

Это парные EIP: один разбивает сообщение, другой собирает обратно.

**Splitter (`split`)** передаёт части тела дочерним обменам. По умолчанию после блока маршрут получает исходный обмен. Для передачи собственных итогов дальше задайте стратегию объединения.

```java
from("file:/data?fileName=orders.csv")
    .split(body().tokenize("\n"))   // каждая строка — отдельный Exchange
        .to("bean:lineProcessor")
    .end();
```

Опции splitter: `parallelProcessing()` (параллельная обработка частей), `streaming()` (потоковая разбивка без загрузки всего в память), `stopOnException()`, `aggregationStrategy(...)` (как собрать результаты частей обратно).

**Aggregator (`aggregate`)** собирает несколько сообщений в одно по ключу корреляции и `AggregationStrategy`:

```java
from("kafka:events")
    .aggregate(header("orderId"), new GroupedBodyAggregationStrategy())
        .completionSize(10)             // собрать по 10 сообщений
        .completionTimeout(5000)        // или по таймауту
        .to("bean:batchProcessor")
    .end();
```

| | Splitter | Aggregator |
|---|----------|------------|
| Направление | 1 → N | N → 1 |
| Корреляция | не нужна | по `correlationExpression` |
| Условие завершения | конец итерации | `completionSize` / `completionTimeout` / predicate |
| Состояние | stateless | stateful (буфер, нужен `AggregationRepository` для надёжности) |

**Подвох:** Aggregator по умолчанию держит буфер в памяти. Для надёжности (переживания рестарта) нужен персистентный `AggregationRepository` (JDBC, Redis и т.п.) — иначе при падении недособранные группы теряются.

## Q8. Чем отличаются `Multicast`, `Recipient List` и `Dynamic Router`?

Все три рассылают сообщение нескольким получателям, но различаются тем, **откуда берётся список получателей**.

| Паттерн | Список получателей | Когда выбирать |
|---------|--------------------|----------------|
| **Multicast** | задан статически в маршруте (`multicast().to(a).to(b)`) | получатели известны на этапе написания |
| **Recipient List** | вычисляется из сообщения (`recipientList(header("targets"))`) | список зависит от содержимого |
| **Dynamic Router** | вычисляется итеративно, шаг за шагом, до `null` | следующий получатель зависит от результата предыдущего |

```java
// Multicast — статика, можно с параллелизмом и aggregationStrategy
from("direct:start")
    .multicast().parallelProcessing()
        .to("kafka:audit").to("http:billing");

// Recipient List — динамика из header
from("direct:recipientList")
    .recipientList(header("recipients"));  // напр. "kafka:a,kafka:b"

// Dynamic Router — повторный вызов бина, пока тот не вернёт null
from("direct:dynamicRouter")
    .dynamicRouter(method(SlipRouter.class, "route"));
```

Нюансы:

- **Multicast** по умолчанию отдаёт наружу последний ответ; для сборки нескольких ответов нужен `aggregationStrategy`. Отличие от splitter: multicast **не меняет** исходное сообщение — каждому получателю уходит копия.
- **Recipient List** разбирает строку получателей (разделитель настраивается).
- **Dynamic Router** реализует Routing Slip с обратной связью: бин возвращает следующий эндпоинт, пока не вернёт `null`.

**Итог:** статичный fan-out → Multicast; список из данных → Recipient List; маршрут «решается на ходу» → Dynamic Router.

## Q9. Wire Tap и Message Filter

**Wire Tap** отправляет копию `Exchange` в отдельную ветвь с шаблоном обмена `InOnly`. Например, диагностическая ветвь может записать, какой заказ поступил, пока основной маршрут обрабатывает заказ.

```java
from("direct:orders")
    .wireTap("direct:diagnostics")
    .to("bean:orderProcessor");
```

Camel копирует оболочку обмена. Если обе ветви получили ссылку на один изменяемый список позиций заказа, вызов `clear()` в диагностической ветви изменит этот список и для обработчика заказа. Используйте неизменяемое тело или в `onPrepare` создайте независимую копию нужных данных. При заполнении стандартного пула и его очереди задачу может выполнить вызывающий поток. В таком случае медленная диагностика увеличит задержку основной обработки. [Wire Tap в Camel 4.22](https://camel.apache.org/components/4.22.x/eips/wireTap-eip.html)

**Message Filter** проверяет предикат для текущего обмена. Результат определяет, выполнятся ли шаги внутри блока фильтра.

```java
from("direct:events")
    .filter(header("type").isEqualTo("PAYMENT"))
        .to("bean:paymentHandler")
    .end()
    .to("bean:countReceived");
```

Событие `PAYMENT` дойдёт до обоих обработчиков при успешном выполнении. Событие `SHIPMENT` сразу попадёт в `countReceived`, поскольку этот шаг расположен после `end()`. Если для некоторого типа нужно завершить маршрут, поместите `stop()` в ветвь, выбирающую этот тип. [Filter в Camel 4.22](https://camel.apache.org/components/4.22.x/eips/filter-eip.html)

## Q10. (!) Как обрабатывать ошибки: onException, DeadLetterChannel, doTry/doCatch

Camel даёт три уровня обработки ошибок — важно понимать, когда какой.

**1. Обработка по типу исключения через `onException`.** В Java DSL общее объявление в `configure()` действует на маршруты данного экземпляра `RouteBuilder`. Для конкретного маршрута можно задать отдельную политику. В примере после трёх повторных попыток обработчик отправит сообщение в отдельный топик и пометит ошибку как обработанную. [Область действия onException](https://camel.apache.org/manual/exception-clause.html#_scopes)

```java
onException(IOException.class)
    .maximumRedeliveries(3)
    .redeliveryDelay(1000)
    .handled(true)
    .to("kafka:orders-dlq")
    .log("Исчерпаны попытки доставки заказа");
```

**2. `DeadLetterChannel` — стратегия error handler для «непереваренных» сообщений.** Её задают явно: после исчерпания ретраев сообщение уходит в dead-letter эндпоинт, а маршрут продолжает работать дальше.

```java
errorHandler(deadLetterChannel("kafka:dlq")
    .maximumRedeliveries(5)
    .redeliveryDelay(2000));
```

По умолчанию же работает `defaultErrorHandler()`: ретраи в нём настраиваются (из коробки их нет), dead-letter-очереди он не знает и при провале пробрасывает исключение наверх. Третий вариант — `noErrorHandler()`, который не делает ничего.

**3. `doTry/doCatch/doFinally` — локальный try-catch прямо в DSL.** Java-эквивалент try-catch-finally для одного участка маршрута, когда ошибку надо обработать «здесь и сейчас», а не глобально.

```java
from("direct:risky")
    .doTry()
        .to("http:flaky-service")
    .doCatch(HttpOperationFailedException.class)
        .to("bean:fallback")
    .doFinally()
        .to("bean:cleanup")
    .end();
```

| Механизм | Область | Ретраи | Типичный кейс |
|----------|---------|--------|---------------|
| `onException` | маршрут или экземпляр RouteBuilder в Java DSL | да | сквозная политика по типу ошибки |
| `DeadLetterChannel` | error handler | да | «недоставленные» → DLQ |
| `doTry/doCatch` | локальный блок | нет | обработать ошибку прямо в участке |

**Подвох с `handled`:** `handled(true)` гасит исключение (Exchange считается успешным), `continued(true)` — продолжает маршрут с места после ошибки. Если оставить дефолт, исключение пробросится дальше согласно error handler.

## Q11. Как работает RedeliveryPolicy

`RedeliveryPolicy` управляет повторными попытками доставки при ошибке — для `onException`, `DeadLetterChannel` и `defaultErrorHandler`.

Ключевые параметры:

- `maximumRedeliveries` — сколько раз повторять (0 = без ретраев, -1 = бесконечно).
- `redeliveryDelay` — пауза между попытками (мс).
- `backOffMultiplier` + `useExponentialBackOff` — экспоненциальный рост задержки.
- `maximumRedeliveryDelay` — потолок задержки при backoff.
- `collisionAvoidanceFactor` / `useCollisionAvoidance` — джиттер, чтобы не ретраить «толпой».
- `retriesExhaustedLogLevel`, `retryAttemptedLogLevel` — уровни логирования.
- `asyncDelayedRedelivery()` освобождает поток на время ожидания в маршруте без транзакции.

```java
onException(ConnectException.class)
    .maximumRedeliveries(5)
    .redeliveryDelay(1000)
    .backOffMultiplier(2)            // 1s, 2s, 4s, 8s...
    .useExponentialBackOff()
    .maximumRedeliveryDelay(30000)
    .handled(true)
    .to("kafka:dlq");
```

Если после успешной валидации завершился ошибкой вызов сервиса оплаты, Camel повторит вызов оплаты. Пять повторов разрешают до шести вызовов с учётом первого. При тайм-ауте сервис уже мог списать деньги, поэтому передавайте один ключ идемпотентности для всех попыток одной операции. В транзакционном маршруте ожидание остаётся блокирующим, когда менеджер транзакций требует тот же поток. [Точка повтора и ожидание](https://camel.apache.org/manual/exception-redelivery.html)

## Q12. Что такое Saga EIP и как реализуется LRA

Saga EIP в Camel реализует распределённую транзакцию как последовательность локальных действий, каждое из которых имеет **компенсирующее** действие на случай отката. Это замена 2PC там, где честная распределённая транзакция невозможна (микросервисы, разные хранилища).

Две реализации Saga Service:

- **`InMemorySagaService`** — базовая, без удалённого распространения контекста и без гарантий при падении приложения. Для простых/локальных сценариев.
- **`LRASagaService`** — полноценная, на основе спецификации MicroProfile **LRA** (Long-Running Action). Поддерживает распространение контекста между сервисами (через HTTP-заголовок `Long-Running-Action`) и даёт гарантии согласованности при сбоях. Требует внешнего LRA-координатора (например Narayana).

```java
from("direct:placeOrder")
    .saga()
        .compensation("direct:cancelOrder")   // что делать при откате
        .completion("direct:confirmOrder")     // что делать при успехе
    .to("direct:reserveStock")
    .to("direct:chargePayment");
```

Режимы propagation совпадают с транзакционными: `REQUIRED` (по умолчанию — присоединиться к saga или создать новую), `MANDATORY`, `SUPPORTS`, `REQUIRES_NEW`, `NOT_SUPPORTED`, `NEVER`.

**Критичный нюанс:** компенсирующие действия **обязаны быть идемпотентными** — координатор может вызвать их более одного раза при аномальном завершении saga. Если компенсация не идемпотентна, повторный вызов испортит данные.

В примере `cancelOrder` отвечает за последствия обоих вызовов. Обработчику нужен устойчивый идентификатор заказа и сведения о фактически выполненных операциях. Например, при успешном резерве и отказе в оплате нужно снять резерв. При потере ответа банка сначала установите результат списания по идентификатору платежа. Участники могут регистрировать отдельные компенсации в собственных маршрутах. Пока они выполняются, другие запросы могут видеть промежуточное состояние. [Saga EIP](https://camel.apache.org/components/4.22.x/eips/saga-eip.html)

## Q13. Как Camel интегрируется со Spring Boot

Интеграция идёт через стартер `camel-spring-boot-starter`. Он поднимает автоконфигурацию: создаёт `CamelContext` как Spring-бин, автоматически регистрирует все `RouteBuilder`-бины и стартует контекст вместе с приложением.

```xml
<dependency>
    <groupId>org.apache.camel.springboot</groupId>
    <artifactId>camel-spring-boot-starter</artifactId>
</dependency>
```

```java
@Component
public class MyRoute extends RouteBuilder {
    @Override
    public void configure() {
        from("timer:hello?period=5000")
            .setBody(constant("Привет из Camel"))
            .to("log:greeting");
    }
}
```

Что даёт стартер:

- **Автоконфиг `CamelContext`** — не нужно создавать вручную; конфигурируется через `camel.*` в `application.yml`.
- **Автоподхват маршрутов** — любой `@Component extends RouteBuilder` регистрируется сам.
- **`ProducerTemplate` как бин** — можно `@Autowired` для отправки сообщений в эндпоинты.
- **Компонентные стартеры** — отдельные `camel-<component>-starter` (например `camel-kafka-starter`) добавляют нужный коннектор.
- **Health checks / Actuator** — Camel интегрируется с Spring Boot Actuator (`/actuator/health` учитывает состояние контекста и маршрутов).

```java
@Autowired
private ProducerTemplate template;

public void send(Order order) {
    template.sendBody("direct:placeOrder", order);
}
```

Подберите совместимые версии Camel и Spring Boot и импортируйте BOM по руководству для выбранного выпуска. Apache указывает Java 17, 21 и 25 для Camel 4.22.3 LTS, а для 4.24.0 указывает Java 21 и 25. [Поддерживаемые выпуски](https://camel.apache.org/download/) · [Настройка стартеров](https://camel.apache.org/camel-spring-boot/4.22.x/)

## Q14. (!) Camel vs Spring Integration vs Kafka: когда что выбирать

Частый вопрос-ловушка: эти три вещи находятся на **разных уровнях** и не являются прямыми заменами друг друга.

| | Apache Camel | Spring Integration | Apache Kafka |
|---|--------------|--------------------|--------------|
| Что это | интеграционный фреймворк (медиатор/роутер) | интеграционный фреймворк внутри Spring | распределённая платформа event streaming |
| Уровень | оркестрация интеграций | оркестрация интеграций | транспорт/хранилище сообщений |
| Коннекторы | 300+ компонентов | ~50–60 адаптеров | сам брокер (Camel/SI к нему подключаются) |
| DSL | Java/XML/YAML, отдельный от Spring | Java DSL/аннотации/XML, родной Spring | нет DSL, это брокер |
| Хранит сообщения | нет (маршрутизирует) | нет | да (лог с ретеншеном) |
| Когда брать | много протоколов, DSL-first, не только Spring | уже всё на Spring Boot, декларативно | нужен durable event streaming, реплей, высокая пропускная способность |

Как это сочетается:

- Camel и Kafka — не конкуренты: Camel **подключается** к Kafka компонентом `camel-kafka`. Kafka — транспорт, Camel — маршрутизация/преобразование вокруг него.
- Camel vs Spring Integration — оба интеграционные. Camel сильнее по широте коннекторов и DSL-first подходу; Spring Integration выигрывает, когда стек уже целиком на Spring и нужна декларативная конфигурация в его стиле.

**Итог:**

- **Camel** — «швейцарский нож» интеграций: много протоколов, EIP, DSL, не привязан к Spring.
- **Spring Integration** — то же, но «по-спринговому», если вы уже all-in на Spring Boot.
- **Kafka** — это брокер/стриминг-платформа; Camel и Spring Integration к нему подключаются, а не заменяют.

Ошибка кандидата — сказать «Camel вместо Kafka»: Camel не хранит сообщения и не даёт durable-лог с реплеем.

## Q15. Как тестировать маршруты: CamelTestSupport, AdviceWith, Mock

Camel даёт развитую инфраструктуру тестирования маршрутов.

**`CamelTestSupport`** — базовый класс для unit-тестов вне Spring. Даёт `ProducerTemplate` для отправки, `getMockEndpoint(...)` и `expectedBodiesReceived(...)` для проверки результата.

```java
class OrderRouteTest extends CamelTestSupport {
    @Override
    public boolean isUseAdviceWith() {
        return true;
    }

    @Override
    protected RouteBuilder createRouteBuilder() {
        return new OrderRoute();
    }

    @Test
    void routesOrderToKafka() throws Exception {
        AdviceWith.adviceWith(context, "order-import", route -> {
            route.replaceFromWith("direct:start");
            route.mockEndpointsAndSkip("kafka:orders");
        });
        context.start();
        MockEndpoint orders = getMockEndpoint("mock:kafka:orders");
        orders.expectedMessageCount(1);
        orders.message(0).body().isInstanceOf(Order.class);

        template.sendBody("direct:start", "{\"id\":1}");

        orders.assertIsSatisfied();
    }
}
```

**Mock endpoint** — «шпион», который записывает прошедшие сообщения и позволяет задавать ожидания (количество, тела, заголовки, порядок).

**`AdviceWith`** — подмена частей реального маршрута в тесте: заменить реальные эндпоинты на mock, не трогая код маршрута. Ключевые приёмы — `mockEndpoints()` и `mockEndpointsAndSkip(...)` (подменить и не вызывать реальный эндпоинт).

```java
AdviceWith.adviceWith(context, "order-import", in ->
    in.mockEndpointsAndSkip("kafka:orders"));   // не пишем в реальную Kafka
```

**В Spring Boot** используют `@SpringBootTest` + `@CamelSpringBootTest` (исторически `@CamelSpringBootRunner`), `@MockEndpoints` для авто-подмены и `@EndpointInject` для инъекции mock-эндпоинта.

В тесте отложите автоматический старт через `isUseAdviceWith()`, примените подмены, затем вызовите `context.start()`. Иначе Camel при внесении изменений остановит и запустит маршрут заново, а до подмены файловый consumer уже может прочитать файл. Пример использует маршрут из Q4 и предполагает доступный JSON data format и класс `Order` с полем `id`. [Жизненный цикл AdviceWith](https://camel.apache.org/manual/advice-with.html)

## Q16. Type converters и observability (Micrometer, tracing)

**Type converters** — механизм автоматического приведения типов body между шагами. Когда вы пишете `getBody(String.class)`, а внутри лежит `InputStream`, Camel сам найдёт зарегистрированный конвертер. Это избавляет маршруты от ручного boilerplate-преобразования.

- Из коробки идут сотни конвертеров (`String` ↔ `byte[]`, `InputStream` → `String`, и т.д.).
- Для автоматической регистрации добавьте к классу `@Converter(generateLoader = true)` и подключите Camel Component Package Plugin при сборке. Он генерирует загрузчик и запись для его обнаружения. [Регистрация конвертеров](https://camel.apache.org/manual/type-converter.html)

```java
@Converter(generateLoader = true)
public class OrderConverter {
    @Converter
    public static Order toOrder(String json) {
        return parse(json);
    }
}
```

**Observability.** Camel интегрируется с современным стеком наблюдаемости:

- **Micrometer** (компонент/стартер `camel-micrometer`) — метрики маршрутов: количество обработанных Exchange, время, ошибки. Они уходят в Prometheus/Grafana через Micrometer registry.
- **Tracing.** Для Spring Boot на ветке 4.22.x доступны `camel-opentelemetry2-starter` и аннотация `@CamelOpenTelemetry2`. Чтобы увидеть трассу в системе наблюдения, настройте SDK, экспортёр и приёмник спанов. [OpenTelemetry2 для Spring Boot](https://camel.apache.org/camel-spring-boot/4.22.x/starters/opentelemetry2.html)
- **Health checks** — через Spring Boot Actuator состояние `CamelContext` и маршрутов попадает в `/actuator/health`.

```mermaid
flowchart LR
    R[Camel Route] --> M[Micrometer registry]
    R --> T[Micrometer Observation / OTel]
    M --> P[Prometheus]
    T --> J[Jaeger / Zipkin]
```

Если нужен график времени обработки заказов, собирайте длительность по маршруту в реестре метрик. Если нужно найти медленный вызов в обработке конкретного заказа, проследите родительские и дочерние спаны по trace ID.

---

## See also

- [Apache Kafka](kafka-interview.md) — брокер/стриминг, к которому Camel подключается компонентом `camel-kafka`
- [RabbitMQ](rabbitmq-interview.md) — AMQP-брокер; типичный транспорт под маршрутами Camel
- [Сравнение брокеров сообщений](message-brokers-comparison-interview.md) — где Camel в ландшафте messaging и чем отличается от брокеров
- [NATS](nats-interview.md) — лёгкий messaging-транспорт, ещё один вариант под интеграцию
- [Spring Integration](../frameworks/spring/spring-integration-interview.md) — конкурирующий интеграционный фреймворк в экосистеме Spring (см. Q14)
- [Event-Driven паттерны](../architecture/event-driven-patterns-interview.md) — EIP и event-driven архитектура, фундамент под Camel
