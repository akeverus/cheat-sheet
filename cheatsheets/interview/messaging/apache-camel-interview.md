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
updated: "2026-12-26"
---

# Вопросы на собеседовании: `Apache Camel`

Apache Camel связывает системы с разными протоколами и форматами сообщений. Примеры рассчитаны на Camel 4.22.3 и Java 21. В Java DSL показаны фрагменты `configure()`, если не указан другой контекст.

Дата последнего обновления: 2026-12-26

## Полезные ссылки

### Официальная документация

- [Apache Camel](https://camel.apache.org/) публикует документацию компонентов, EIP и DSL.
- [Camel: User Manual](https://camel.apache.org/manual/) – концепции: `CamelContext`, маршруты, `Exchange`
- [Camel: Enterprise Integration Patterns](https://camel.apache.org/components/latest/eips/enterprise-integration-patterns.html) – список реализованных EIP
- [Camel: Saga EIP](https://camel.apache.org/components/latest/eips/saga-eip.html) – Saga/LRA
- [Enterprise Integration Patterns (Hohpe & Woolf)](https://www.enterpriseintegrationpatterns.com/) – первоисточник каталога паттернов
- [Baeldung: Apache Camel](https://www.baeldung.com/apache-camel-intro) – туториал
- [Baeldung: Apache Camel with Spring Boot](https://www.baeldung.com/apache-camel-spring-boot) – интеграция со Spring Boot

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

```text
Склад выгружает файлы заказов. Биллинг читает JSON из Kafka.
Брокер уже есть. Нужно проверять сумму, отделять отмены и преобразовывать записи.
Какую часть работы можно поручить Camel?
```

`Apache Camel` – интеграционный фреймворк для соединения разнородных систем по единому API. Он берёт на себя «клей» между протоколами и форматами: вы описываете маршрут сообщения, а Camel занимается транспортом, преобразованием типов и применением паттернов интеграции.

Ключевые свойства:

- **Реализация EIP.** Camel – это исполняемая версия каталога Enterprise Integration Patterns (Hohpe & Woolf): Content-Based Router, Splitter, Aggregator и т.д. – это не абстракции из книги, а готовые DSL-конструкции.
- **Готовые компоненты.** Из коробки есть коннекторы к файлам, HTTP/REST, JMS/AMQP, Kafka, базам данных, SFTP, почте, облачным сервисам (AWS S3/SQS/SNS, Azure) и многому другому.
- **Маршрут как первоклассная сущность.** Логика «откуда взять – что сделать – куда отправить» описывается декларативно через DSL.

Компонент берёт на себя работу с протоколом. При переходе с файлов на Kafka отдельно проверьте сериализацию, момент подтверждения обработки и поведение при повторной доставке.

Проверку и преобразование можно вынести в процессор, а выбор топика описать через `choice`. За повторное чтение событий по смещению отвечает Kafka. Даже если маршрут сохраняет промежуточные данные, это ещё не даёт каждому читателю отдельную позицию в журнале.

## Q2. (!) Что такое CamelContext, Route, Endpoint и Component

```text
В одном CamelContext запущены два маршрута.
from("file:/in").to("file:/out");
from("file:/returns").to("file:/archive");
Что переиспользуется при обращении к разным каталогам?
```

Это четыре базовых строительных блока, и на собеседовании важно не путать их уровни.

- **`CamelContext`** – runtime-система Camel, контейнер, который связывает всё вместе: маршруты, компоненты, эндпоинты, type converters, error handlers. Жизненный цикл (`start()`/`stop()`) – на нём.
- **`Route`** – маршрут: цепочка обработки от одного `from(...)` (источник) через шаги до одного или нескольких `to(...)` (получателей).
- **`Component`** – фабрика эндпоинтов для конкретного протокола (`file`, `http`, `kafka`, `jms`). Имя компонента – это схема в URI.
- **`Endpoint`** – конкретный канал, через который сообщение входит или выходит, заданный URI (`file:/data/in`, `kafka:orders`).

```text
CamelContext
 ├── Route 1: from("file:/in") → process → to("kafka:orders")
 ├── Route 2: from("kafka:orders") → ...
 ├── Components: file, kafka, http, ...
 └── TypeConverters, ErrorHandlers
```

Здесь один зарегистрированный компонент `file` создаёт эндпоинты для четырёх URI. Создание второго маршрута не требует второго контекста. При этом два разных адреса не означают, что нужны две реализации файлового протокола.

## Q3. Что такое Exchange и Message; чем headers отличаются от properties и body

```text
В одном Exchange процессор заменяет только тело текущего Message.
До вызова body = "order", header orderId = 17, exchange property startedAt = 900.
Вызов exchange.getMessage().setBody("paid") завершился успешно.
Что увидит следующий процессор того же маршрута?
```

`Exchange` – это контейнер, который Camel создаёт при поступлении сообщения и проносит через весь маршрут. Внутри него живут `Message` и метаданные.

Структура `Message`:

- **`body`** – полезная нагрузка (тело). Может быть `String`, `byte[]`, POJO, поток – что угодно.
- **`headers`** – пара ключ-значение, живущая в пределах одного `Message` (передаётся между шагами, часто маппится в HTTP-заголовки / JMS-properties на транспорте).
- для вложений почтового сообщения предусмотрен отдельный API `AttachmentMessage`.

У `Exchange` отдельно есть:

- **`properties`** – метаданные уровня всего `Exchange`, живут от начала до конца маршрута (шире по времени жизни, чем headers).
- **`exchangePattern`** (MEP) – `InOnly` (fire-and-forget) или `InOut` (request-reply).

| Что | Уровень | Время жизни | Типичное применение |
|-----|---------|-------------|---------------------|
| `body` | Message | сообщение | полезная нагрузка |
| `headers` | Message | пока живёт текущий Message | маршрутизация, метаданные, маппинг в транспортные заголовки |
| `properties` | Exchange | весь маршрут целиком | сквозной контекст, временные флаги |

```java
public void process(Exchange exchange) {
    String body = exchange.getMessage().getBody(String.class);
    Object orderId = exchange.getMessage().getHeader("orderId");
    exchange.setProperty("startedAt", System.currentTimeMillis());
}
```

После замены тело равно `"paid"`. Заголовок `orderId` и свойство `startedAt` сохранились. Перенос заголовков на другой транспорт зависит от компонента. Свойства обмена сами по себе туда не отправляются.

В современном процессоре обращайтесь к текущему сообщению через `exchange.getMessage()`. Например, `exchange.getMessage().setBody(result)` сохраняет заголовки при замене тела. Шаблон `InOut` сообщает о необходимости ответа.

## Q4. Что такое RouteBuilder и какие есть DSL (Java/XML/YAML)

```text
Camel 4.22.3. Импорт читает file:/data/in?noop=true, разбирает JSON
заказа через Jackson и отправляет JSON в kafka:orders. Есть Java-сборка
и загрузчики XML и YAML. Какие части маршрута можно описать в каждом DSL?
```

`RouteBuilder` – базовый класс, в котором определяются маршруты: вы наследуетесь от него и переопределяете метод `configure()`.

**Java DSL** – самый мощный вариант (fluent API, доступны все фичи):

```java
public class OrderRoute extends RouteBuilder {
    @Override
    public void configure() {
        from("file:/data/in?noop=true")
            .routeId("order-import")
            .log("Получен файл: ${header.CamelFileName}")
            .unmarshal().json(JsonLibrary.Jackson, Order.class)
            .marshal().json(JsonLibrary.Jackson)
            .convertBodyTo(String.class, "UTF-8")
            .to("kafka:orders");
    }
}
```

В этом примере `Order` имеет одно публичное поле `public int id;` и открытый конструктор без аргументов. Подключены `camel-jackson`, `camel-file` и `camel-kafka`. После разбора можно проверить поля заказа. Для стандартного Kafka `StringSerializer` маршрут снова формирует JSON и явно получает строку UTF-8. Обычный `Order.toString()` не гарантирует этот формат.

Ниже XML и YAML показывают только вход и выход того же маршрута. Для эквивалентного поведения добавьте между ними логирование, `unmarshal`, `marshal` и `convertBodyTo` из Java-примера. Без них проверка структуры заказа пропадёт.

**XML DSL** – конфигурация без перекомпиляции (удобно, когда правят интеграторы):

```xml
<route id="order-import">
    <from uri="file:/data/in?noop=true"/>
    <to uri="kafka:orders"/>
</route>
```

**YAML DSL** – компактный декларативный вариант (популярен в Camel K / cloud-native сценариях):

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

**Итог:** для приложений на JVM по умолчанию берут Java DSL; XML/YAML – когда нужна декларативная конфигурация без перекомпиляции.

## Q5. Как устроен URI эндпоинта; consumer vs producer

```text
from("file:/data/in?noop=true&delay=5000")
    .to("file:/data/out");
Как соотносятся части URI, опрос каталога и запись результата?
```

Эндпоинт задаётся URI вида `схема:контекстный-путь?опции`:

```text
file:/data/in?noop=true&delay=5000
 │     │              │
 │     │              └── опции (query-параметры эндпоинта)
 │     └── контекстный путь (зависит от компонента)
 └── схема = имя компонента
```

Роль эндпоинта зависит от его позиции в маршруте и возможностей компонента. Например, `file` поддерживает обе роли, а `http` выполняет исходящие запросы.

- **Consumer** – когда стоит в `from(...)`: эндпоинт читает входящие сообщения и инициирует маршрут (опрашивает файлы, слушает топик Kafka, принимает HTTP-запрос).
- **Producer** – когда стоит в `to(...)`: эндпоинт отправляет сообщение наружу (пишет файл, публикует в Kafka, делает HTTP-вызов).

Различают также:

- Периодический опрос файловой системы выполняет файловый consumer. Период между опросами задаёт опция `delay`.
- JMS listener получает уведомление о сообщении. Клиент Kafka получает записи вызовом `poll()`. Для входящих HTTP-запросов подходит, например, `platform-http`.

**Подвох с опциями:** опции эндпоинта влияют на его идентичность. `kafka:orders?groupId=a` и `kafka:orders?groupId=b` – это разные эндпоинты, и Camel закэширует их по полному URI.

## Q6. (!) Как работает Content-Based Router (choice/when/otherwise)

```java
// Camel 4.22.3, camel-jackson и camel-bean. Обычный choice.
// Kafka StringDeserializer, значение {"amount":15000}, UTF-8.
// Order имеет пустой конструктор, setAmount(int) и int getAmount().
// Страна задана маршрутом. Все три direct-обработчика доступны.
from("kafka:orders")
    .unmarshal().json(JsonLibrary.Jackson, Order.class)
    .setHeader("country", constant("RU"))
    .choice()
        .when(simple("${body.amount} > 10000"))
            .to("direct:vip")
        .when(header("country").isEqualTo("RU"))
            .to("direct:ru")
        .otherwise()
            .to("direct:standard")
    .end();

from("direct:vip").marshal().json(JsonLibrary.Jackson)
    .convertBodyTo(String.class, "UTF-8").to("kafka:orders-vip");
from("direct:ru").marshal().json(JsonLibrary.Jackson)
    .convertBodyTo(String.class, "UTF-8").to("kafka:orders-ru");
from("direct:standard").marshal().json(JsonLibrary.Jackson)
    .convertBodyTo(String.class, "UTF-8").to("kafka:orders-default");
```

Content-Based Router выбирает ветвь по данным сообщения. Kafka отдаёт строку. Jackson создаёт `Order`, поэтому Simple может прочитать `amount` через `getAmount()`. У строки с текстом JSON такого свойства нет. Класс заказа в этом примере описывает сумму, в отличие от сокращённого DTO импорта из Q4.

Обычный `choice` проверяет `when` по порядку и выполняет только первую совпавшую ветвь. При 15000 маршрут выберет `direct:vip` и отправит JSON в `orders-vip`. Страна RU не приведёт ко второй отправке. При сумме ровно 10000 с той же страной сработает `direct:ru`. Если изменить установленное в маршруте значение страны на другое и сумма не превышает порог, сработает `otherwise`.

Без `otherwise` при отсутствии совпадений обработка перейдёт к шагам после `end()`. Предикат может читать тело, заголовки и свойства обмена. В режиме `precondition` ветвь выбирается при запуске, так что для проверки суммы каждого заказа он не подходит. [Kafka](https://camel.apache.org/components/4.22.x/kafka-component.html) · [Choice](https://camel.apache.org/components/4.22.x/eips/choice-eip.html)

```mermaid
flowchart LR
    K["kafka:orders"] --> S["String"]
    S --> J["Jackson"]
    J --> O["Order, country = RU"]
    O --> C{"choice"}
    C --> V["direct:vip"]
    C --> R["direct:ru"]
    C --> D["direct:standard"]
```

## Q7. Splitter и Aggregator: чем отличаются и как собирают результат

```text
Camel 4.22.3. На один вход поступает файл из трёх строк без заголовка.
Split делит его по переносу строки, пустых строк и ошибок нет.
На direct:events поступают отдельные события с заголовком orderId A, B, A за одну секунду.
Группируем по orderId, completionSize=2, completionTimeout=5000 мс,
completionOnNewCorrelationGroup=false. Других условий завершения нет.
Какие обмены образуются до истечения тайм-аута?
```

Split работает в пределах одного входа. Aggregate может объединять события из независимых входов.

**Splitter (`split`)** передаёт части тела дочерним обменам. По умолчанию после блока маршрут получает исходный обмен. Для передачи собственных итогов дальше задайте стратегию объединения.

```java
from("file:/data?fileName=orders.csv")
    .split(body().tokenize("\n"))   // каждая строка – отдельный Exchange
        .to("bean:lineProcessor")
    .end();
```

Опции splitter: `parallelProcessing()` (параллельная обработка частей), `streaming()` (обход частей по мере необходимости), `stopOnException()`, `aggregationStrategy(...)` (как собрать результаты частей обратно).

**Aggregator (`aggregate`)** собирает несколько сообщений в одно по ключу корреляции и `AggregationStrategy`:

```java
from("direct:events")
    .aggregate(header("orderId"), new GroupedBodyAggregationStrategy())
        .completionSize(2)
        .completionTimeout(5000)        // или по таймауту
        .to("bean:batchProcessor")
    .end();
```

| | Splitter | Aggregator |
|---|----------|------------|
| Направление | 1 → N | N → 1 |
| Корреляция | не нужна | по `correlationExpression` |
| Условие завершения | конец итерации | `completionSize` / `completionTimeout` / predicate |
| Состояние | состояние обработки частей одного входа | stateful (буфер, нужен `AggregationRepository` для надёжности) |

В первом потоке обработчик получит три части. Во втором при последнем A готова группа из двух A. B останется до следующего B или проверки тайм-аута бездействия. Таймер срабатывает приблизительно. При `completionOnNewCorrelationGroup=true` уже первый B закрыл бы предыдущую группу A. Такой режим рассчитан на вход, упорядоченный по группам. [Aggregate](https://camel.apache.org/components/4.22.x/eips/aggregate-eip.html)

`streaming()` позволяет получать части по мере обхода, но исходное тело уже может занимать память. `stopOnException()` останавливает дальнейшее разбиение при ошибке обработки части.

**Подвох:** Aggregator по умолчанию держит буфер в памяти. Для надёжности (переживания рестарта) нужен персистентный `AggregationRepository` (JDBC, Redis и т.п.) – иначе при падении недособранные группы теряются.

## Q8. Чем отличаются `Multicast`, `Recipient List` и `Dynamic Router`?

```text
Camel 4.22.3. Выберите EIP для трёх независимых потоков.
1. Аудит и биллинг должны получить каждый заказ.
2. Для заказа 17 нужны магазины 1 и 2, для заказа 18 только магазин 3.
   Эти данные известны при приёме заказа.
3. Согласующий может завершить проверку или назначить следующего участника.
   До его ответа неизвестно, кто ещё понадобится.
```

Все три рассылают сообщение нескольким получателям, но различаются тем, **откуда берётся список получателей**.

| Паттерн | Список получателей | Когда выбирать |
|---------|--------------------|----------------|
| **Multicast** | задан статически в маршруте (`multicast().to(a).to(b)`) | получатели известны на этапе написания |
| **Recipient List** | вычисляется из сообщения (`recipientList(header("targets"))`) | список зависит от содержимого |
| **Dynamic Router** | вычисляется итеративно, шаг за шагом, до `null` | следующий получатель зависит от результата предыдущего |

```java
from("direct:copies").multicast()
    .to("direct:audit", "direct:billing").end();

from("direct:shops").recipientList(header("recipients"));

from("direct:approval").dynamicRouter(method(SlipRouter.class, "route"));
```

1. Для аудита и биллинга подходит Multicast. По умолчанию наружу возвращается последний обработанный обмен. Для общего результата задайте `AggregationStrategy`. Копирование поверхностное. Если аудит очистит общий список, следующая ветвь увидит пустой список. Передавайте неизменяемые данные или копируйте тело в `onPrepare`. Для независимых ветвей доступен `parallelProcessing()`.
2. Для магазинов подходит Recipient List. Внутренний обработчик формирует `recipients` из разрешённых адресов, например `direct:shop1,direct:shop2`. Разделитель можно изменить.
3. Для согласования подходит EIP `dynamicRouter(...)`. После каждого шага Camel снова вызывает `route`. Метод возвращает URI следующего обработчика или `null` для завершения. Храните состояние в обмене, чтобы параллельные заявки не смешивались. Отдельный компонент `dynamic-router:` распределяет сообщения по подпискам с предикатами и приоритетами.

[Multicast](https://camel.apache.org/components/4.22.x/eips/multicast-eip.html) · [Dynamic Router EIP](https://camel.apache.org/components/4.22.x/eips/dynamicRouter-eip.html) · [Компонент Dynamic Router](https://camel.apache.org/components/4.22.x/dynamic-router-component.html)

## Q9. Wire Tap и Message Filter

```text
Два независимых маршрута. Оба работают без ошибок.
from("direct:orders").wireTap("direct:diagnostics").to("bean:orderProcessor");
from("direct:events").filter(header("type").isEqualTo("PAYMENT"))
    .to("bean:paymentHandler").end().to("bean:countReceived");
На первый вход поступает заказ, на второй событие с type=SHIPMENT.
Какие обработчики получат данные?
```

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

```text
Camel 4.22.3. Рассмотрите три независимых случая.
1. Во всех маршрутах одного RouteBuilder нужно повторять вызовы при IOException.
2. Доставка исчерпала попытки. За ней в маршруте стоит уведомление об успехе.
   Настроен DeadLetterChannel, запись в DLQ успешна, continued не задан.
3. Только для одного HTTP-вызова нужен локальный запасной ответ и очистка.
Как задать обработку и что произойдёт с уведомлением во втором случае?
```

Camel даёт три уровня обработки ошибок – важно понимать, когда какой.

**1. Обработка по типу исключения через `onException`.** В Java DSL общее объявление в `configure()` действует на маршруты данного экземпляра `RouteBuilder`. Для конкретного маршрута можно задать отдельную политику. В примере после трёх повторных попыток обработчик отправит сообщение в отдельный топик и пометит ошибку как обработанную. [Область действия onException](https://camel.apache.org/manual/exception-clause.html#_scopes)

```java
onException(IOException.class)
    .maximumRedeliveries(3)
    .redeliveryDelay(1000)
    .handled(true)
    .to("kafka:orders-dlq")
    .log("Исчерпаны попытки доставки заказа");
```

**2. `DeadLetterChannel` – стратегия error handler для «непереваренных» сообщений.** После исчерпания попыток обработчик передаёт обмен на dead-letter эндпоинт. При успешной отправке обработка этого обмена завершается. Уведомление об успехе не выполняется. Маршрут может принимать следующие сообщения. Если сама отправка в DLQ вызовет новое исключение, обработчик по умолчанию запишет предупреждение и подавит это исключение. Для передачи новой ошибки вызывающей стороне задайте `deadLetterHandleNewException=false`. [Dead Letter Channel](https://camel.apache.org/components/4.22.x/eips/dead-letter-channel.html)

```java
errorHandler(deadLetterChannel("kafka:dlq")
    .maximumRedeliveries(5)
    .redeliveryDelay(2000));
```

По умолчанию же работает `defaultErrorHandler()`: ретраи в нём настраиваются (из коробки их нет), dead-letter-очереди он не знает и при провале пробрасывает исключение наверх. Третий вариант – `noErrorHandler()`, который не делает ничего.

**3. `doTry/doCatch/doFinally` – локальный try-catch прямо в DSL.** Java-эквивалент try-catch-finally для одного участка маршрута, когда ошибку надо обработать «здесь и сейчас», а не глобально.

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

Для `onException` настройка `handled(true)` означает, что ошибка обработана и исходная цепочка на этом заканчивается. Если требуется выполнить последующие шаги исходной цепочки, это отдельное решение `continued(true)`. Внутри `doTry` действует собственная обработка ошибок. Примеры трёх политик независимы.

## Q11. Как работает RedeliveryPolicy

```text
Нетранзакционный маршрут Camel 4.22.3. После успешной проверки заказ
передан на оплату. Каждый вызов оплаты бросает ConnectException.
maximumRedeliveries=5, redeliveryDelay=1000 мс, exponential backoff включён,
множитель 2, потолок 30000 мс. Джиттер и asyncDelayedRedelivery отключены.
Брокер заказ повторно не доставляет. Какие шаги и с какими паузами выполнятся?
```

`RedeliveryPolicy` управляет повторными попытками доставки при ошибке – для `onException`, `DeadLetterChannel` и `defaultErrorHandler`.

Ключевые параметры:

- `maximumRedeliveries` – сколько раз повторять (0 = без ретраев, -1 = бесконечно).
- `redeliveryDelay` – пауза между попытками (мс).
- `backOffMultiplier` + `useExponentialBackOff` – экспоненциальный рост задержки.
- `maximumRedeliveryDelay` – потолок задержки при backoff.
- `collisionAvoidanceFactor` / `useCollisionAvoidance` – джиттер, чтобы не ретраить «толпой».
- `retriesExhaustedLogLevel`, `retryAttemptedLogLevel` – уровни логирования.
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

Если после успешной валидации завершился ошибкой вызов сервиса оплаты, Camel повторит вызов оплаты. При постоянном отказе будет шесть вызовов оплаты. Плановые паузы составят 1, 2, 4, 8 и 16 секунд. В сумме это 31 секунда без учёта времени вызовов. По умолчанию во время паузы поток занят. Повторная доставка брокером создаёт новый вход в маршрут и может снова запустить проверку заказа. При тайм-ауте сервис уже мог списать деньги, поэтому передавайте один ключ идемпотентности для всех попыток одной операции. В транзакционном маршруте ожидание остаётся блокирующим, когда менеджер транзакций требует тот же поток. [Точка повтора и ожидание](https://camel.apache.org/manual/exception-redelivery.html)

## Q12. Что такое Saga EIP и как реализуется LRA

```text
Заказ 17. Склад подтвердил резерв, банк не вернул ответ о списании.
Каждый сервис фиксирует изменения локально. Результат платежа можно запросить
по paymentId. Координатор может повторить callback отмены после потери ответа.
Нужны восстановление после перезапуска и координация сервисов через HTTP.
Как завершить операцию и не вернуть товар на склад дважды?
```

Saga связывает локальные операции разных сервисов. Для обратимых эффектов участники регистрируют компенсации. В отличие от атомарной транзакции с двухфазной фиксацией (2PC), уже зафиксированные изменения могут быть видны до компенсации.

Две реализации Saga Service:

- **`InMemorySagaService`** – базовая, без удалённого распространения контекста и без гарантий при падении приложения. Для простых/локальных сценариев.
- **`LRASagaService`** – полноценная, на основе спецификации MicroProfile **LRA** (Long-Running Action). Поддерживает распространение контекста между сервисами (через HTTP-заголовок `Long-Running-Action`) и позволяет координатору повторять уведомления. Для восстановления нужны устойчивое состояние координатора и доступные после рестарта обработчики участников. Требует внешнего LRA-координатора (например Narayana).

В локальной демонстрации зарегистрируйте сервис до запуска контекста. Пример предполагает четыре отдельных обработчика `direct:` и заголовок `orderId`. Через `option` передаём идентификатор в обработчики завершения и компенсации.

```java
getContext().addService(new org.apache.camel.saga.InMemorySagaService());
from("direct:placeOrder")
    .saga()
        .option("orderId", header("orderId"))
        .compensation("direct:cancelOrder")   // что делать при откате
        .completion("direct:confirmOrder")     // что делать при успехе
    .to("direct:reserveStock")
    .to("direct:chargePayment");
```

В режиме `AUTO` успешный исход обмена, начавшего сагу, ведёт к завершению, а необработанная ошибка к компенсации. Если решение придёт позже, используйте `MANUAL` и явно вызовите `saga:complete` или `saga:compensate` с контекстом саги. Для распределённого случая из условия вместо локального сервиса нужны `camel-lra`, LRA-координатор, REST-конфигурация и доступный координатору адрес обратных вызовов.

Режимы propagation совпадают с транзакционными: `REQUIRED` (по умолчанию – присоединиться к saga или создать новую), `MANDATORY`, `SUPPORTS`, `REQUIRES_NEW`, `NOT_SUPPORTED`, `NEVER`.

**Критичный нюанс:** компенсирующие действия **обязаны быть идемпотентными** – координатор может вызвать их более одного раза при аномальном завершении saga. Если компенсация не идемпотентна, повторный вызов испортит данные.

В примере `cancelOrder` отвечает за последствия обоих вызовов. Обработчику нужен устойчивый идентификатор заказа и сведения о фактически выполненных операциях. Например, при успешном резерве и отказе в оплате нужно снять резерв. При потере ответа банка сначала установите результат списания по идентификатору платежа. Если списание подтверждено и заказ отменён, оформите возврат по устойчивому ключу. На складе в одной транзакции смените статус активного резерва на снятый и верните количество. Повтор для уже снятого резерва ничего не меняет. Участники могут регистрировать отдельные компенсации в собственных маршрутах. Пока они выполняются, другие запросы могут видеть промежуточное состояние. [Saga EIP](https://camel.apache.org/components/4.22.x/eips/saga-eip.html)

## Q13. Как Camel интегрируется со Spring Boot

```text
Spring Boot, Java 17, Camel 4.22.3, совместимый BOM.
Подключены camel-spring-boot-starter и camel-direct-starter.
Класс MyRoute с @Component попадает в область сканирования.
В нём from("direct:placeOrder").setBody(constant("accepted")).
Подключена автоконфигурация Camel, старт разрешён, нужен ответ на запрос.
Как вызвать маршрут из другого Spring-бина и получить ответ?
```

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
        from("direct:placeOrder").setBody(constant("accepted"));
    }
}
```

Что даёт стартер:

- **Автоконфиг `CamelContext`** – не нужно создавать вручную; конфигурируется через `camel.*` в `application.yml`.
- **Автоподхват маршрутов** – любой `@Component extends RouteBuilder` регистрируется сам.
- **`ProducerTemplate` как бин** – можно `@Autowired` для отправки сообщений в эндпоинты.
- **Компонентные стартеры** – отдельные `camel-<component>-starter` (например `camel-kafka-starter`) добавляют нужный коннектор.
- **Health checks / Actuator** – Camel интегрируется с Spring Boot Actuator (`/actuator/health` учитывает состояние контекста и маршрутов).

```java
@Autowired
private ProducerTemplate template;

public String send(int orderId) {
    return template.requestBody("direct:placeOrder", orderId, String.class);
}
```

После запуска контекста `send(17)` вернёт `"accepted"`. Один только файловый маршрут из Q4 не создаст consumer для `direct:placeOrder`. Подберите совместимые версии Camel и Spring Boot и импортируйте BOM по руководству для выбранного выпуска. Apache указывает Java 17, 21 и 25 для Camel 4.22.3 LTS, а для 4.24.0 указывает Java 21 и 25. [Поддерживаемые выпуски](https://camel.apache.org/download/) · [Настройка стартеров](https://camel.apache.org/camel-spring-boot/4.22.x/)

## Q14. (!) Camel vs Spring Integration vs Kafka: когда что выбирать

```text
Файлы приходят по SFTP. Сервис на Spring Boot приводит заказы к общей схеме.
Аналитика и биллинг читают события независимо. Аналитика должна перечитать
неделю истории, не меняя позиции биллинга. Какие роли нужны в этой системе?
```

Частый вопрос-ловушка: эти три вещи находятся на **разных уровнях** и не являются прямыми заменами друг друга.

| | Apache Camel | Spring Integration | Apache Kafka |
|---|--------------|--------------------|--------------|
| Что это | интеграционный фреймворк (медиатор/роутер) | интеграционный фреймворк внутри Spring | распределённая платформа event streaming |
| Уровень | оркестрация интеграций | оркестрация интеграций | транспорт/хранилище сообщений |
| Подключение | Компоненты, например `camel-ftp` для SFTP | Адаптеры Spring Integration, в том числе SFTP | Клиенты, Kafka Connect |
| Описание потока | Java, XML, YAML | Java DSL, аннотации, XML | Продюсеры и потребители, для обработки есть Kafka Streams |
| История с независимыми позициями групп | Репозиторий агрегации хранит состояние группировки | Message Store может сохранять очередь в JDBC | Журнал по разделам с политикой хранения и смещениями групп |

Проверьте поддержку нужного режима SFTP, обработку повторных файлов и совместимость со стеком команды. Если поддерживаемый адаптер Spring Integration уже встроен в приложение, его можно использовать для импорта. Если команда ведёт маршруты Camel, она может связать SFTP и Kafka через EIP. Внедрять сразу оба фреймворка для этого потока не требуется.

Для повторного чтения нужна история. В Kafka назначьте аналитике и биллингу разные группы. Убедитесь, что политика хранения по времени и размеру сохраняет всю неделю событий и что компактация не удаляет нужные версии. Тогда аналитика может вернуть свои позиции назад независимо от биллинга. Сохранение очереди или незавершённой агрегации само по себе такой истории не создаёт. [Spring Integration Message Store](https://docs.spring.io/spring-integration/reference/message-store.html) · [Aggregate](https://camel.apache.org/components/4.22.x/eips/aggregate-eip.html)

## Q15. Как тестировать маршруты: CamelTestSupport, AdviceWith, Mock

```java
// Camel 4.22.3, JUnit 5, CamelTestSupport, camel-jackson.
// Order имеет только public int id и открытый пустой конструктор.
// Вход теста: {"id":1}. Проверить одно сообщение и JSON у выхода.
// Запрещены чтение каталога и соединение с Kafka даже при запуске.
// Как изолировать этот маршрут без изменений в OrderRoute?
public class OrderRoute extends RouteBuilder {
    @Override
    public void configure() {
        from("file:/data/in?noop=true")
            .routeId("order-import")
            .log("Получен файл: ${header.CamelFileName}")
            .unmarshal().json(JsonLibrary.Jackson, Order.class)
            .marshal().json(JsonLibrary.Jackson)
            .convertBodyTo(String.class, "UTF-8")
            .to("kafka:orders");
    }
}
```

Camel даёт развитую инфраструктуру тестирования маршрутов.

**`CamelTestSupport`** – базовый класс для unit-тестов вне Spring. Даёт `ProducerTemplate` для отправки, `getMockEndpoint(...)` и `expectedBodiesReceived(...)` для проверки результата.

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
            route.weaveByToUri("kafka:orders").replace().to("mock:orders");
        });
        context.start();
        MockEndpoint orders = getMockEndpoint("mock:orders");
        orders.expectedMessageCount(1);
        orders.expectedBodiesReceived("{\"id\":1}");

        template.sendBody("direct:start", "{\"id\":1}");

        orders.assertIsSatisfied();
    }
}
```

**Mock endpoint** – «шпион», который записывает прошедшие сообщения и позволяет задавать ожидания (количество, тела, заголовки, порядок).

`AdviceWith` меняет модель маршрута до старта. `isUseAdviceWith()` откладывает запуск, `replaceFromWith` исключает файловый вход, а `weaveByToUri` полностью заменяет узел отправки. В этом тесте Kafka producer не нужен даже при инициализации. Ожидаем строку JSON после маршалинга. Проверка типа `Order` уместна сразу после `unmarshal`. Точное сравнение строки здесь рассчитано на одно поле и стандартный компактный вывод Jackson.

Если исходный эндпоинт можно создавать, `mockEndpoints()` позволяет наблюдать отправку и передаёт сообщение дальше. `mockEndpointsAndSkip("kafka:orders")` пропускает отправку оригиналу. При требовании исключить саму инициализацию внешнего клиента надёжнее заменить узел. В Spring Boot доступны `@CamelSpringBootTest`, `@SpringBootTest`, `@UseAdviceWith` и `@EndpointInject` для подключения mock.

Тест проверяет JSON внутри маршрута. Работу Kafka-сериализатора, права ACL и фактическую доставку проверяют отдельно с тестовым брокером. [Жизненный цикл AdviceWith](https://camel.apache.org/manual/advice-with.html)

## Q16. Type converters и observability (Micrometer, tracing)

```text
Camel Spring Boot 4.22.3. Маршрут order-import читает байты JSON в UTF-8.
Независимый пример с проверкой и внешней доставкой.
Процессор запрашивает Order через getBody(Order.class). Есть собственный
конвертер String → Order, но нет прямого byte[] → Order. Нужно получить
объект, отслеживать время маршрута и изучить задержку одного заказа.
```

**Type converters** – механизм автоматического приведения типов body между шагами. Когда вы пишете `getBody(String.class)`, а внутри лежит `InputStream`, Camel сам найдёт зарегистрированный конвертер. Это избавляет маршруты от ручного boilerplate-преобразования.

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

Для этого входа явно получите строку через `convertBodyTo(String.class, "UTF-8")` до вызова процессора. Убедитесь, что сгенерированный загрузчик и запись `META-INF/services/org/apache/camel/TypeConverterLoader` попали в classpath. В примере `parse` обозначает прикладной разбор JSON. Наличие метода для `String` само по себе не гарантирует преобразования `byte[]` в `Order`. Если преобразование обязательно, используйте `getMandatoryBody(Order.class)`.

**Observability.** Camel интегрируется с современным стеком наблюдаемости:

- **Micrometer.** Для `order-import` подключите [camel-micrometer-starter](https://camel.apache.org/camel-spring-boot/4.22.x/starters/micrometer.html). Политика `camel.metrics.enable-route-policy=true` включена по умолчанию. Найдите таймер по идентификатору маршрута в реестре. В обычном Java-контексте зарегистрируйте `MicrometerRoutePolicyFactory` до запуска маршрутов. Для Prometheus нужен соответствующий реестр и сбор метрик.
- **Tracing.** Для Spring Boot на ветке 4.22.x доступны `camel-opentelemetry2-starter` и аннотация `@CamelOpenTelemetry2`. Чтобы увидеть трассу в системе наблюдения, настройте SDK, экспортёр и приёмник спанов. [OpenTelemetry2 для Spring Boot](https://camel.apache.org/camel-spring-boot/4.22.x/starters/opentelemetry2.html)
- **Health checks** – через Spring Boot Actuator состояние `CamelContext` и маршрутов попадает в `/actuator/health`.

```mermaid
flowchart LR
    B["byte[] UTF-8"] --> R["order-import"]
    R --> V["Проверка заказа"]
    V --> D["Внешняя доставка"]
```

Для `order-import` сравните длительность обработки за два интервала с одинаковым профилем нагрузки. Чтобы локализовать задержку отдельного заказа, найдите его трассу по trace ID и сравните длительности вложенных спанов. Убедитесь, что нужный вызов инструментирован. Семплирование может исключить трассу, даже если таймер зарегистрировал обработку.

---

## See also

- [Apache Kafka](kafka-interview.md) – брокер/стриминг, к которому Camel подключается компонентом `camel-kafka`
- [RabbitMQ](rabbitmq-interview.md) – AMQP-брокер; типичный транспорт под маршрутами Camel
- [Сравнение брокеров сообщений](message-brokers-comparison-interview.md) – где Camel в ландшафте messaging и чем отличается от брокеров
- [NATS](nats-interview.md) – лёгкий messaging-транспорт, ещё один вариант под интеграцию
- [Spring Integration](../frameworks/spring/spring-integration-interview.md) – конкурирующий интеграционный фреймворк в экосистеме Spring (см. Q14)
- [Event-Driven паттерны](../architecture/event-driven-patterns-interview.md) – EIP и event-driven архитектура, фундамент под Camel
