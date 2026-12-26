---
title: "Вопросы на собеседовании: Spring Integration"
description: "Spring Integration — реализация Enterprise Integration Patterns: MessageChannel, Service Activator, Gateway, Java DSL, Splitter/Aggregator, обработка ошибок"
tags:
  - interview
  - spring
  - spring-integration-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Integration"
  - "Spring Integration interview"
  - "Spring Integration вопросы"
prerequisites:
  - "[[spring-integration]]"
next: []
updated: 2026-05-31
---
# Вопросы на собеседовании: `Spring Integration`

`Spring Integration` — реализация Enterprise Integration Patterns (EIP) поверх Spring. Предоставляет абстракции Channel, Endpoint, Gateway для построения интеграционных конвейеров между системами (JMS, Kafka, FTP, HTTP) с минимальной связностью.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Spring Integration Docs](https://docs.spring.io/spring-integration/reference/html/) — официальная документация
- [EIP Book](https://www.enterpriseintegrationpatterns.com/) — Enterprise Integration Patterns (Hohpe & Woolf)
- [Baeldung: Spring Integration](https://www.baeldung.com/spring-integration) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и каналы**
- [Q1. (!) Что такое Spring Integration и какие EIP-паттерны он реализует?](#q1--что-такое-spring-integration-и-какие-eip-паттерны-он-реализует)
- [Q2. (!) Какие типы MessageChannel существуют?](#q2--какие-типы-messagechannel-существуют)

**Endpoints**
- [Q3. Что такое Service Activator?](#q3-что-такое-service-activator)
- [Q4. Как работает MessagingGateway?](#q4-как-работает-messaginggateway)

**Java DSL и трансформации**
- [Q5. (!) Как устроен Java DSL?](#q5--как-устроен-java-dsl)
- [Q6. Как реализовать Splitter и Aggregator?](#q6-как-реализовать-splitter-и-aggregator)

**Обработка ошибок и интеграции**
- [Q7. Как обрабатывать ошибки?](#q7-как-обрабатывать-ошибки)
- [Q8. Как подключить Kafka через Spring Integration?](#q8-как-подключить-kafka-через-spring-integration)
- [Q9. Как транзакции работают в Spring Integration?](#q9-как-транзакции-работают-в-spring-integration)
- [Q10. Как тестировать Spring Integration потоки?](#q10-как-тестировать-spring-integration-потоки)

**Сравнение и продвинутые паттерны**
- [Q11. Чем Spring Integration отличается от Apache Camel?](#q11-чем-spring-integration-отличается-от-apache-camel)
- [Q12. Когда использовать Spring Integration vs Spring Kafka?](#q12-когда-использовать-spring-integration-vs-spring-kafka)
- [Q13. Что такое Claim Check и как его реализовать?](#q13-что-такое-claim-check-и-как-его-реализовать)
- [Q14. Как работает Enricher (Content Enricher)?](#q14-как-работает-enricher-content-enricher)
- [Q15. Как мониторить Spring Integration?](#q15-как-мониторить-spring-integration)

## Q1. (!) Что такое Spring Integration и какие EIP-паттерны он реализует?

**Spring Integration** — это реализация Enterprise Integration Patterns (EIP) из книги Hohpe & Woolf поверх Spring. Идея проста: компоненты не вызывают друг друга напрямую, а обмениваются сообщениями (`Message`) через каналы (`Channel`). За счёт этого они не знают друг о друге — между ними стоит канал, и любой компонент можно заменить или вставить новый, не трогая остальные.

Это и есть суть EIP: типовые «кирпичики» обработки сообщений, из которых собирается интеграционный конвейер.

Ключевые паттерны, которые даёт Spring Integration:
- **Message Channel** — труба, по которой идут сообщения между компонентами.
- **Message Router** — направляет сообщение в нужный канал по его содержимому (Content-Based Router).
- **Message Transformer** — меняет формат сообщения (например JSON → доменный объект).
- **Message Filter** — пропускает дальше только подходящие сообщения, остальные отбрасывает.
- **Splitter** — разбивает одно сообщение на N (например список заказов → отдельные заказы).
- **Aggregator** — обратная операция: собирает N сообщений в одно по корреляционному ключу.
- **Service Activator** — точка, где сообщение передаётся в бизнес-метод.
- **Gateway** скрывает обмен сообщениями за вызовом метода. Поддерживает одностороннюю отправку и request/reply (Q4).

Компоненты Spring Integration регистрируются в контейнере. Каналы связывают endpoints в поток.

```java
@Configuration
@EnableIntegration
public class IntegrationConfig {}
```

## Q2. (!) Какие типы MessageChannel существуют?

`MessageChannel` определяет, **как и в каком потоке** сообщение доходит от отправителя до обработчика: синхронно или асинхронно, точка-в-точку или всем сразу, с буфером или без. Тип канала — главное архитектурное решение в потоке, потому что от него зависят транзакционность, развязка потоков и поведение под нагрузкой.

| Канал | Поведение | Применение |
|-------|-----------|------------|
| `DirectChannel` | Синхронный, в потоке отправителя | Последовательный вызов обработчика в текущем потоке |
| `PublishSubscribeChannel` | Broadcast всем подписчикам | Уведомления, events |
| `QueueChannel` | Буфер FIFO в памяти, чтение через `receive()` | Буферизация, развязка потоков |
| `PriorityChannel` | Очередь с приоритетом | Приоритизация сообщений |
| `ExecutorChannel` | Асинхронный (TaskExecutor) | Параллельная обработка |
| `FluxMessageChannel` | Реактивный (Reactor) | Bridge к Spring WebFlux |

При **point-to-point** доставке сообщение предназначено одному получателю (`DirectChannel`, `QueueChannel`, `ExecutorChannel`). При включённом failover диспетчер может попробовать другого обработчика после сбоя. При **publish-subscribe** доставке (`PublishSubscribeChannel`) канал рассылает сообщение подписчикам. Для `QueueChannel` успешный `send()` подтверждает приём сообщения в очередь. Отправка может ждать свободного места при заполненном буфере. Endpoint читает очередь через poller, а прикладной код может вызвать `receive()` напрямую. Poller может извлечь сообщение, пока отправитель ещё находится в `send()`, либо после его возврата. Результат обработки не входит в результат отправки. Это разделение действует и для `PriorityChannel`, где порядок чтения задаёт приоритет.

```java
@Bean public MessageChannel ordersInput() { return new DirectChannel(); }
@Bean public MessageChannel ordersQueue() { return new QueueChannel(100); }
@Bean public MessageChannel broadcasts() { return new PublishSubscribeChannel(); }

// Три независимых запуска на Spring Integration 6.5.10, по одному send().
// У ordersInput и broadcasts по два подписчика. Все обработчики успешны.
// У ordersQueue есть свободное место, endpoint читает через запущенный poller.
// Сколько получателей обработает сообщение в каждом случае?
// Что насчёт обработки можно заключить из успешного send()?
```

Неявные каналы между обычными шагами Java DSL обычно являются `DirectChannel`. Для императивной транзакции важны поток выполнения, общий транзакционный ресурс и настройки propagation. Например, `PublishSubscribeChannel` без executor тоже вызывает подписчиков в потоке отправителя. При передаче работы другому потоку транзакция отправителя туда автоматически не переносится (Q9).

## Q3. Что такое Service Activator?

```text
В канале ordersInput приходит Order. Бизнес-метод OrderService.process(Order)
возвращает OrderResult. Результат должен попасть в ordersOutput.
Как связать каналы с существующим методом сервиса?
```

**Service Activator** — это endpoint, который соединяет канал с обычным методом бизнес-компонента. Он берёт сообщение из `inputChannel`, разворачивает его в payload, передаёт в ваш метод, а возвращённое значение заворачивает обратно в `Message` и кладёт в `outputChannel`. По сути это «точка входа» доменной логики в интеграционный поток — благодаря ему бизнес-код остаётся обычным Java-методом и не зависит от Spring Integration.

**Три способа объявить:**
- через `@ServiceActivator` на методе — самый частый вариант;
- через `.handle(...)` в Java DSL;
- через бин `MessageHandler`, если нужен прямой доступ к `Message` и заголовкам.

Если `outputChannel` не задан, ответ отправится в канал из заголовка `replyChannel` (его проставляет, например, Gateway). Если метод возвращает `void`, поток на этом endpoint завершается.

```java
// Через аннотацию
@ServiceActivator(inputChannel = "ordersInput", outputChannel = "ordersOutput")
public OrderResult processOrder(Order order) {
    return orderService.process(order);
}

// Альтернативная конфигурация через Java DSL
IntegrationFlow flow = IntegrationFlow
    .from("ordersInput")
    .handle(Order.class, (order, headers) -> orderService.process(order))
    .channel("ordersOutput")
    .get();

// Односторонний вариант с MessageHandler
@ServiceActivator(inputChannel = "ordersInput")
@Bean
public MessageHandler orderHandler(OrderService service) {
    return message -> service.process((Order) message.getPayload());
}
```

## Q4. Как работает MessagingGateway?

**Gateway** — это интерфейс, который вы только описываете, а реализацию Spring Integration генерирует за вас (через прокси). Его задача — спрятать messaging за обычным Java-вызовом: код, который дёргает `gateway.placeOrder(order)`, не подозревает, что под капотом аргумент заворачивается в `Message`, уходит в `requestChannel`, проходит весь поток, а ответ из `replyChannel` распаковывается обратно в возвращаемое значение.

Так Gateway становится границей между «обычным» приложением и интеграционным слоем: на входе в поток ставят Gateway, на выходе из бизнес-логики — Service Activator (Q3).

**Поведение метода зависит от сигнатуры:**
- Обычный возвращаемый тип задаёт request/reply. Вызывающий поток ждёт ответ.
- `void` задаёт одностороннюю отправку. Ответа нет, но при `DirectChannel` обработчик выполняется в потоке вызывающего до возврата из метода. При `QueueChannel` с poller отправка помещает сообщение в очередь, а обработчик вызывается отдельно.
- Для поддерживаемого `Future` или `CompletableFuture` gateway может выполнять вызов через `AsyncTaskExecutor`. При отключённом async executor downstream сам должен предоставить значение нужного типа. `Mono` задаёт реактивный контракт с отложенным выполнением на подписке. Выбор потока зависит от конфигурации цепочки.

[Messaging Gateways, Spring Integration 6.5](https://docs.spring.io/spring-integration/reference/6.5/gateway.html)

В обычном Spring-контексте с `@EnableIntegration` зарегистрируйте интерфейс, например через `@Import(OrderGateway.class)` на конфигурации или через `@IntegrationComponentScan`. После этого прокси можно внедрить как бин.

Заголовки сообщения задаются через `@Header`, payload — через `@Payload`.

```java
@MessagingGateway(defaultRequestChannel = "ordersInput",
                   defaultReplyChannel = "ordersOutput")
public interface OrderGateway {
    OrderResult placeOrder(Order order);

    // Тип канала orderSubmissions не указан. Что гарантирует сигнатура submitOrder?
    @Gateway(requestChannel = "orderSubmissions")
    void submitOrder(Order order);

    @Gateway(requestChannel = "priorityOrders")
    OrderResult placeUrgentOrder(@Payload Order order,
                                  @Header("priority") String priority);
}
```

```java
// Использование как обычный Spring-бин
@Autowired
private OrderGateway orderGateway;

public void submit(Order order) {
    OrderResult result = orderGateway.placeOrder(order);  // под капотом — сообщение
}
```

## Q5. (!) Как устроен Java DSL?

```text
Spring Integration 6.5.10. Один Kafka-вход принимает JSON заказов.
Сначала нужно прочитать JSON, затем проверить сумму отдельным шагом.
Этот шаг отправляет суммы <= 0 в rejectedOrders, и их тип дальше не читается.
Для прошедших проверку заказов EXPRESS и NORMAL вызывают разные сервисные методы.
Добавление нового типа должно требовать только новой записи в сопоставлении типов.
Для положительной суммы с типом вне сопоставления предусмотрен отдельный выход
unknownOrderTypes. Ошибка чтения JSON обрабатывается отдельно от бизнес-отказа.

id=e1, amount=12.50, type=EXPRESS
id=n1, amount=8.00, type=NORMAL
id=r1, amount=0.00, type=EXPRESS

Как собрать поток и на каком выходе окажется каждый заказ?
```

**Java DSL** — это fluent-способ описать весь интеграционный поток одной цепочкой методов в одном `@Bean`, вместо россыпи отдельных бинов с аннотациями и явно проименованных каналов. Каждый вызов в цепочке (`.transform()`, `.filter()`, `.route()`, …) добавляет в поток очередной EIP-паттерн, а каналы между ними Spring создаёт сам, «по месту» — вручную их объявлять не нужно.

Главное преимущество — **поток читается сверху вниз как последовательность шагов**, а не собирается в голове из разбросанных по конфигу `@ServiceActivator` и `inputChannel`/`outputChannel`. Точка входа — `IntegrationFlow.from(...)` (канал или inbound-адаптер), завершение цепочки — `.get()`, который и возвращает готовый `IntegrationFlow`.

```java
@Configuration
@EnableIntegration
public class OrderIntegrationFlow {

    @Bean
    public IntegrationFlow orderProcessingFlow(
            KafkaMessageDrivenChannelAdapter<String, String> kafkaAdapter,
            OrderService orderService) {

        return IntegrationFlow
            .from(kafkaAdapter)                                  // Inbound adapter
            .transform(Transformers.fromJson(Order.class))       // JSON → Order
            .filter(Order.class, order -> order.amount().signum() > 0,
                f -> f.discardChannel("rejectedOrders"))
            .route(Order.class, Order::type, router -> router
                .channelKeyFallback(false)
                .defaultOutputChannel("unknownOrderTypes")
                .subFlowMapping("EXPRESS", flow -> flow.handle(orderService, "processExpress"))
                .subFlowMapping("NORMAL", flow -> flow.handle(orderService, "processNormal")))
            .get();
    }
}
```

В примере `Order` представляет заказ с полями `String id`, `BigDecimal amount` и `String type`. Каналы `rejectedOrders` и `unknownOrderTypes` имеют своих получателей, а `processExpress(Order)` и `processNormal(Order)` завершают соответствующие ветки и возвращают `void`. Для приведённых входов сервис получает `e1` в EXPRESS и `n1` в NORMAL. Заказ `r1` попадает в `rejectedOrders` до маршрутизации. Положительный заказ с типом `PICKUP` попадает в `unknownOrderTypes`, пока для типа нет записи в сопоставлении. Сумма и тип в этом примере обязательны. Синтаксически невалидный JSON приводит к ошибке преобразования до проверки суммы. Путь этого исключения задаёт конфигурация Kafka-адаптера и контейнера, как и для других технических ошибок.

[Java DSL в Spring Integration 6.5.10](https://github.com/spring-projects/spring-integration/blob/v6.5.10/spring-integration-core/src/main/java/org/springframework/integration/dsl/BaseIntegrationFlowDefinition.java)

**Ключевые методы DSL и их EIP-смысл:**
- `.from()` — источник: канал или inbound-адаптер;
- `.transform()` — преобразование payload (Transformer);
- `.filter()` — пропустить/отбросить сообщение (Filter);
- `.handle()` — вызвать бизнес-логику (Service Activator);
- `.route()` — развести по подпотокам по содержимому (Router);
- `.split()` / `.aggregate()` — разбить на N / собрать N в одно (Splitter / Aggregator);
- `.enrich()` — обогатить данными из другого канала (Content Enricher);
- `.bridge()` — соединить два канала без обработки.

## Q6. Как реализовать Splitter и Aggregator?

```text
Spring Integration 6.5.10. Пакет A содержит A1, A2, A3, пакет B содержит B1, B2.
Заказы обрабатываются отдельно. Результат сохраняет служебные заголовки
исходной части. Для каждого пакета нужен один итог.

Время прихода к Aggregator, в секундах относительно A1:
B2: −1, A1: 0, B1: 2, A3: 4, A2: 7.

Для каждой неполной группы задача истечения назначается на время первого
результата плюс 5 с. Для A задача запускается в t=5 и завершает закрытие
группы до доставки A2. Полная группа выпускается сразу. Неполная группа
при истечении выпускает частичный итог. После закрытия новые результаты
с тем же ключом отклоняются. Других сообщений и сбоев нет.

Как разделить заказы, связать результаты и получить по одному итогу?
Что выйдет для A и B и что произойдёт с A2?
```

**Splitter** делит конечный список заказов на сообщения и добавляет общий для частей пакета `correlationId`, их `sequenceNumber` и `sequenceSize`. **Aggregator** хранит результаты в `MessageGroupStore` по ключу группы. Стандартная корреляция использует `correlationId`, а стандартная стратегия выпуска сверяет количество принятых сообщений с `sequenceSize`. Сохраняйте заголовки от части до результата, включая переход через транспорт. Если этих заголовков нет, явно задайте корреляцию и стратегию выпуска.

```java
@Aggregator(inputChannel = "orderResults", outputChannel = "batchResults")
public BatchResult aggregate(List<OrderResult> results) {
    return new BatchResult(results);
}
```

Для правила из условия можно связать два потока. `processOrder(Order)` возвращает один `OrderResult` и сохраняет корреляцию, поскольку Service Activator передаёт возвращённый payload дальше с исходными заголовками. Канал `singleOrders` в рабочей конфигурации можно связать с отдельным исполнителем. Агрегатор в этом варианте выдаёт список полученных результатов.

```java
@Bean
IntegrationFlow splitOrders() {
    return IntegrationFlow.from("batchOrders")
        .split(BatchOrderRequest.class, BatchOrderRequest::orders)
        .channel("singleOrders")
        .get();
}

@Bean
IntegrationFlow handleSingleOrders() {
    return IntegrationFlow.from("singleOrders")
        .handle(Order.class, (order, headers) -> processOrder(order))
        .channel("orderResults")
        .get();
}

@Bean
IntegrationFlow collectResults() {
    return IntegrationFlow.from("orderResults")
        .aggregate(spec -> spec
            .groupTimeoutExpression("new java.util.Date(timestamp + 5000L)")
            .sendPartialResultOnExpiry(true)
            .expireGroupsUponTimeout(false)
            .expireGroupsUponCompletion(false)
            .discardChannel("lateOrderResults"))
        .channel("batchResults")
        .get();
}
```

Выражение вычисляется на группе. `timestamp` хранит время её создания. Результат типа `Date` задаёт один момент запуска задачи истечения при каждом пересчёте. При `groupTimeout(5000L)` ожидание отсчитывается заново от последнего поступления в неполную группу. Например, после A3 в `t=4` время следующей задачи стало бы `t≈9`, если группа ещё открыта.

| Прогон | Итоги в `batchResults` | Выход `lateOrderResults` |
| --- | --- | --- |
| Задача A завершает закрытие в `t=5` | B1 и B2 в `t=2`. A1 и A3 в `t=5` | A2 в `t=7` |
| A2 приходит в `t=4,5`, задача A назначена на `t=5` | B1 и B2 в `t=2`. A1, A2 и A3 в `t=4,5` | Пусто |
| A2 приходит в `t=7`, задача A задержалась до `t=8` | B1 и B2 в `t=2`. A1, A2 и A3 в `t=7` | Пусто |

В таблице указан состав итогов. Порядок элементов в итоговом списке здесь не проверяется. У B свой срок `t=−1+5=4`. B1 приходит в `t=2` и дополняет B2 до закрытия. Если B1 придёт в `t=4,5`, а задача B завершит закрытие в `t=4`, B выпустит только B2, затем B1 попадёт в discard. Операции над A не меняют сроки и состояние B.

В третьем прогоне A2 первым получает доступ к открытой группе. Aggregator добавляет его и проверяет полноту до планирования истечения неполной группы. Полный выпуск закрывает группу и отменяет ожидающую задачу. Второго выпуска в `t=8` нет. Абсолютная дата управляет постановкой задачи планировщику. Гарантия отклонения в первом прогоне следует из того, что закрытие уже завершилось.

Для строгого отсечения по времени обе операции, приём и истечение, должны сериализоваться по одному ключу группы. В критической секции приём проверяет состояние и срок по согласованным часам. При достижении срока он закрывает группу с накопленным составом и отклоняет новый элемент. Если закрытие уже сделал таймер, приём только отклоняет элемент. Закрытие и решение о составе итога принадлежат одному переходу состояния. При нескольких экземплярах сервиса нужна общая для них граница сериализации, например транзакция с блокировкой строки группы. Один лишь параметр таймера такой проверки не добавляет.

По умолчанию timeout удаляет группу, поэтому поздний результат может открыть группу с тем же ключом. В листинге метаданные закрытой группы сохраняются и после штатного выпуска, и после timeout. Срок их хранения должен покрывать допустимое время доставки и повторов. Для защиты после перезапуска нужен долговечный store и согласованная политика хранения либо идемпотентный потребитель с устойчивым ключом пакета. При отключённой отправке частичного итога сообщения истёкшей группы можно направить в discard-канал.

Если пять секунд отсчитываются от приёма пакета, вычислите абсолютный срок до Splitter и передайте его с элементами. Дедлайн от момента появления группы начинается позже. При полном отсутствии результатов Aggregator сам не увидит пакет, поэтому такой случай требует отдельного учёта при приёме.

[Aggregator, Spring Integration 6.5.10](https://docs.spring.io/spring-integration/reference/6.5/aggregator.html) · [Реализация таймера группы](https://github.com/spring-projects/spring-integration/blob/v6.5.10/spring-integration-core/src/main/java/org/springframework/integration/aggregator/AbstractCorrelatingMessageHandler.java)

## Q7. Как обрабатывать ошибки?

```java
@Bean
DirectChannel directInput() {
    return new DirectChannel();
}

@Bean
QueueChannel queuedInput() {
    return new QueueChannel(10);
}

@Bean
IntegrationFlow directFlow() {
    return IntegrationFlow.from("directInput")
        .handle(String.class, this::processOrder)
        .get();
}

@Bean
IntegrationFlow queuedFlow() {
    return IntegrationFlow.from("queuedInput")
        .handle(String.class, this::processOrder,
            e -> e.poller(Pollers.fixedDelay(1000)))
        .get();
}

private Object processOrder(String orderId, MessageHeaders headers) {
    throw new IllegalStateException("Order service unavailable");
}

// Spring Integration 6.5.10. Два независимых запуска без gateway и retry advice.
// Poller запущен в отдельном потоке со стандартным обработчиком ошибок.
// В очереди есть место. Используется глобальный errorChannel, заголовок
// errorChannel у исходного сообщения отсутствует.
// В каждом запуске вызывается один из методов с соответствующим бином канала.
void sendDirect(DirectChannel directInput) {
    directInput.send(new GenericMessage<>("order-1"));
}

void sendQueued(QueueChannel queuedInput) {
    queuedInput.send(new GenericMessage<>("order-1"));
}
// Где проявится ошибка каждого вызова обработчика?
```

В первом запуске `DirectChannel` вызывает обработчик в стеке `send()`. Исключение возвращается вызывающему, обычно как `MessagingException` с причиной. Во втором запуске `send()` помещает сообщение в очередь. Poller может извлечь его до или после возврата `send()`. Граница проходит по потокам исполнения. Отправитель узнаёт о приёме сообщения в очередь, а сбой обработчика стандартный обработчик ошибок poller публикует как `ErrorMessage`. Сначала учитывается канал в заголовке `errorChannel` исходного сообщения, затем используется глобальный `errorChannel`. Отдельные входные компоненты, например gateway, могут настраивать собственную обработку ошибок.

`ErrorMessage` уже является сообщением. Его payload имеет тип `Throwable`. `getFailedMessage()` можно вызвать после проверки, что исключение относится к `MessagingException`. Метод может вернуть `null`.

```java
@ServiceActivator(inputChannel = "errorChannel")
public void handleError(ErrorMessage errorMessage) {
    Throwable error = errorMessage.getPayload();
    Message<?> failedMessage = error instanceof MessagingException messagingException
        ? messagingException.getFailedMessage()
        : null;
    log.error("Integration error for message: {}", failedMessage, error);
}
```

Для локального повтора на endpoint можно добавить `e.advice(retryAdvice())`. В Spring Integration 6.5 `RequestHandlerRetryAdvice` использует `org.springframework.retry.support.RetryTemplate`. В примере максимум три попытки с учётом первой и повтор только для `IOException`, в том числе вложенного. Без recovery callback исчерпанный сбой выходит из advice по правилам вызвавшего компонента.

```java
@Bean
RequestHandlerRetryAdvice retryAdvice() {
    var advice = new RequestHandlerRetryAdvice();
    advice.setRetryTemplate(org.springframework.retry.support.RetryTemplate.builder()
        .maxAttempts(3)
        .exponentialBackoff(1000, 2, 10000)
        .retryOn(IOException.class)
        .traversingCauses()
        .build());
    return advice;
}
```

Начиная с Spring Integration 7.0 этот advice использует Retry API из Spring Framework Core. Типы `RetryTemplate`, `RetryPolicy` и recovery callback меняются.

[Error Handling](https://docs.spring.io/spring-integration/reference/6.5/error-handling.html) · [Retry Advice](https://docs.spring.io/spring-integration/reference/6.5/handler-advice/classes.html#retry-advice) · [Миграция на 7.0](https://docs.spring.io/spring-integration/reference/changes-6.5-7.0.html)

## Q8. Как подключить Kafka через Spring Integration?

```text
orders-topic содержит JSON заказов. Приложение должно передавать входящие
записи в ordersInput, обрабатывать заказы и публиковать результаты
из ordersOutput в топик order-results. Как подключить оба направления?
```

Kafka подключается через **channel-адаптеры** — мосты между внешним транспортом и каналами Spring Integration. Их два, по направлению:
- **Inbound** (`KafkaMessageDrivenChannelAdapter`) — читает из топика и кладёт сообщения в канал потока. «Message-driven» означает, что адаптер сам слушает Kafka (внутри `MessageListenerContainer`) и проталкивает сообщения, а не вы их опрашиваете.
- **Outbound** (`KafkaProducerMessageHandler`) — берёт сообщения из канала и пишет их в топик через `KafkaTemplate`. Топик можно задать выражением (`setTopicExpression`), то есть динамически, по содержимому сообщения.

Смысл в том, что Kafka становится просто ещё одним источником/приёмником в потоке, а между адаптерами можно вставить любые EIP-паттерны — трансформацию JSON, фильтр, роутер.

```java
@Bean
public KafkaMessageDrivenChannelAdapter<String, String> kafkaInboundAdapter(
        ConcurrentKafkaListenerContainerFactory<String, String> factory) {
    KafkaMessageDrivenChannelAdapter<String, String> adapter =
        new KafkaMessageDrivenChannelAdapter<>(
            factory.createContainer("orders-topic"),
            ListenerMode.record
        );
    adapter.setOutputChannelName("ordersInput");
    return adapter;
}

@Bean
public IntegrationFlow kafkaToServiceFlow(
        OrderService service) {
    return IntegrationFlow
        .from("ordersInput")
        .transform(Transformers.fromJson(Order.class))
        .handle(Order.class, (order, headers) -> service.process(order))
        .transform(Transformers.toJson())
        .channel("ordersOutput")
        .get();
}

@Bean
@ServiceActivator(inputChannel = "ordersOutput")
public KafkaProducerMessageHandler<String, String> kafkaOutboundAdapter(
        KafkaTemplate<String, String> template) {
    KafkaProducerMessageHandler<String, String> handler =
        new KafkaProducerMessageHandler<>(template);
    handler.setTopicExpression(new LiteralExpression("order-results"));
    return handler;
}
```

## Q9. Как транзакции работают в Spring Integration?

```java
@Bean
DirectChannel directOrders() {
    return new DirectChannel();
}

@Bean
QueueChannel queuedOrders() {
    return new QueueChannel(10);
}

@Bean
IntegrationFlow directOrderFlow(JdbcTemplate jdbc) {
    return IntegrationFlow.from("directOrders")
        .handle(String.class, (id, headers) -> updateOrder(jdbc, id))
        .get();
}

@Bean
IntegrationFlow queuedOrderFlow(JdbcTemplate jdbc) {
    return IntegrationFlow.from("queuedOrders")
        .handle(String.class, (id, headers) -> updateOrder(jdbc, id),
            e -> e.poller(Pollers.fixedDelay(1000)))
        .get();
}

private Object updateOrder(JdbcTemplate jdbc, String id) {
    jdbc.update("UPDATE orders SET status = 'PROCESSED' WHERE id = ?", id);
    return null;
}

// Отдельные запуски: отправитель в активной JDBC-транзакции вызывает
// send() на одном из каналов. JdbcTemplate использует тот же DataSource,
// что и менеджер транзакций. Poller выполняется в отдельном потоке.
// Какие обновления входят в транзакцию отправителя?
```

Императивная транзакция Spring привязана к потоку и ресурсу. При `DirectChannel` обработчик выполняется в стеке `send()`. `JdbcTemplate` получает соединение того же `DataSource`, привязанное к транзакции отправителя, поэтому обновление входит в неё. Если обработчик сам задаёт транзакционную границу, учитывается её propagation. Аналогично участвует в транзакции синхронный обработчик другого канала, например `PublishSubscribeChannel` без executor, при том же ресурсе и совместимой propagation.

При `QueueChannel` запись выполняет poller в другом потоке. Транзакция отправителя на него не распространяется. `ExecutorChannel` обычно тоже передаёт работу другому потоку. Проверять нужно фактическое выполнение, поскольку, например, политика `CallerRunsPolicy` может выполнить задачу в потоке отправителя.

Чтобы обернуть чтение из очереди и обработку в **отдельную** транзакцию, замените конфигурацию queued-потока на вариант с транзакционным poller.

```java
@Bean
IntegrationFlow queuedOrderFlow(JdbcTemplate jdbc, PlatformTransactionManager jdbcTx) {
    return IntegrationFlow.from("queuedOrders")
        .handle(String.class, (id, headers) -> updateOrder(jdbc, id),
            e -> e.poller(Pollers.fixedDelay(1000).transactional(jdbcTx)))
        .get();
}
```

Откат этой транзакции отменяет JDBC-изменения. Обычная очередь в памяти не становится транзакционной, и откат сам по себе не возвращает сообщение в неё.

[Transaction Support, Spring Integration 6.5](https://docs.spring.io/spring-integration/reference/6.5/transactions.html)

## Q10. Как тестировать Spring Integration потоки?

```java
@MessagingGateway(defaultRequestChannel = "ordersInput")
interface OrderStatusGateway {
    String process(String orderId);
}

@Bean
DirectChannel ordersInput() {
    return new DirectChannel();
}

@Bean
IntegrationFlow statusFlow() {
    return IntegrationFlow.from("ordersInput")
        .handle(String.class, (id, headers) -> "processed:" + id,
            endpoint -> endpoint.id("orderHandler"))
        .get();
}

// Spring Integration 6.5.10. В конфигурации с @EnableIntegration интерфейс
// зарегистрирован через @Import(OrderStatusGateway.class). У gateway нет errorChannel.
// В каждом из двух независимых тестов клиент вызывает gateway.process("order-1").
// В первом он должен получить строку "processed:order-1". Во втором только
// orderHandler должен выбросить IllegalStateException("Service unavailable"),
// и клиент должен поймать именно это исключение из вызова gateway.process.
// Остальные компоненты потока остаются настоящими. Как построить оба теста?
```

`@SpringIntegrationTest` добавляет в тестовый Spring-контекст инструменты Spring Integration, в том числе `MockIntegrationContext`. В примере `@SpringJUnitConfig` загружает конфигурацию видимого фрагмента. Класс `StatusFlowConfig` содержит оба метода `@Bean`, `@EnableIntegration` и `@Import(OrderStatusGateway.class)`. Для проверки всего Boot-приложения можно использовать `@SpringBootTest`. С помощью `substituteMessageHandlerFor` можно заменить обработчик endpoint по его ID и сохранить остальную конфигурацию. После теста `resetBeans()` восстанавливает исходные обработчики.

В request/reply сценарии проверяем результат вызова gateway. Обработчик вызывается синхронно. При заданной сигнатуре и без `errorChannel` прокси gateway извлекает вложенный `IllegalStateException` и возвращает его вызывающему как исключение.

```java
@SpringJUnitConfig(StatusFlowConfig.class)
@SpringIntegrationTest
class OrderIntegrationTest {
    @Autowired MockIntegrationContext mockIntegrationContext;
    @Autowired OrderStatusGateway gateway;

    @AfterEach
    void restoreHandlers() {
        mockIntegrationContext.resetBeans();
    }

    @Test
    void returnsReply() {
        assertThat(gateway.process("order-1")).isEqualTo("processed:order-1");
    }

    @Test
    void propagatesHandlerFailure() {
        var failure = new IllegalStateException("Service unavailable");
        mockIntegrationContext.substituteMessageHandlerFor(
            "orderHandler", message -> {
                throw failure;
            });

        assertThatThrownBy(() -> gateway.process("order-1")).isSameAs(failure);
    }
}
```

Отдельный тест контракта `MessageChannel` может вызвать `ordersInput.send(new GenericMessage<>("order-1"))` с той же подменой. Для `DirectChannel` этот вызов видит `MessagingException` с причиной `IllegalStateException` и проверяет только участок от канала до обработчика.

Для теста одностороннего потока можно читать отдельный выходной `PollableChannel` через `receive(timeout)`. Для проверки доставки ошибок нужен источник, который публикует ошибку, и настроенный канал, например `QueueChannel`, заданный как канал ошибок poller. Тогда результат `receive(timeout)` проверяют на тип `ErrorMessage`, а его payload проверяют как исключение.

[Testing Support](https://docs.spring.io/spring-integration/reference/6.5/testing.html) · [Error Handling](https://docs.spring.io/spring-integration/reference/6.5/error-handling.html)

## Q11. Чем Spring Integration отличается от Apache Camel?

Оба фреймворка реализуют интеграционные маршруты поверх EIP и могут работать в Spring Boot. В Spring Integration поток связывает endpoints через `MessageChannel`. В Camel маршруты выполняются в `CamelContext`, а между шагами передаётся `Exchange` с сообщением и контекстом обработки. Бины Spring могут участвовать в Camel-маршруте.

Spring Integration предлагает Java DSL, аннотации и XML-конфигурацию, а для тестов есть `@SpringIntegrationTest`. В Camel есть Java, XML и YAML DSL, транспортные компоненты с endpoint URI и тестовые средства вроде `CamelTestSupport`. При выборе сравнивайте нужные адаптеры, модель маршрута и возможности команды поддерживать его в своём окружении.

[Apache Camel DSL](https://camel.apache.org/manual/dsl.html) · [Apache Camel Exchange](https://camel.apache.org/manual/exchange.html)

## Q12. Когда использовать Spring Integration vs Spring Kafka?

```text
A. Сервис читает записи из Kafka и пишет результаты в другой топик Kafka.
B. Сервис читает записи из Kafka, преобразует их и направляет результат
   по содержимому либо в топик Kafka, либо на SFTP-сервер. Цель для B:
   собрать маршрут из готовых адаптеров в одной модели и менять ветки независимо.
Какой инструмент подходит для каждого сценария?
```

В A достаточно `@KafkaListener` и `KafkaTemplate` из Spring Kafka. В B готовые Kafka- и SFTP-адаптеры Spring Integration позволяют описать обе ветки, трансформацию и маршрутизацию в одном потоке. Сборка на Spring Kafka и отдельном SFTP-клиенте тоже возможна, если приложение берёт на себя связывание и обработку сбоев этих компонентов.

Это вопрос про уровень абстракции. **Spring Kafka** — тонкий слой именно над Kafka (`@KafkaListener`, `KafkaTemplate`): берите его, когда задача — просто читать/писать в топик. **Spring Integration** — уровень выше: он не привязан к одному транспорту и даёт EIP-паттерны (маршрутизация, трансформация, агрегация, retry) поверх Kafka и не только. Эмпирическое правило: если кроме чтения/записи нужна заметная логика обработки или несколько источников — поднимайтесь на Spring Integration; если же речь про потоковую аналитику (окна, джойны) — это вообще другой класс инструментов (Kafka Streams / Flink).

```text
Простой Kafka consumer/producer:
  → Spring Kafka (@KafkaListener, KafkaTemplate)

Несколько источников/приёмников с маршрутизацией:
  → Spring Integration с Kafka-адаптером

Сложный ETL с трансформациями, агрегацией, retry:
  → Spring Integration или Spring Batch

Real-time stream processing (windowing, joins):
  → Kafka Streams или Apache Flink
```

## Q13. Что такое Claim Check и как его реализовать?

```text
Брокер допускает сообщения до 1 МБ. Входное вложение на 20 МБ превышает
этот предел даже после разрешённого сжатия и сериализации.
Промежуточный сервис маршрутизирует по orderId и contentType.
Проверяющему сервису за брокером нужны все исходные байты.
Как передать данные между этапами?
```

**Claim Check** — это EIP-паттерн «номерок в гардероб»: вместо того чтобы таскать большой payload через весь поток, его один раз кладут во внешнее хранилище (S3, БД), а по каналам гоняют только лёгкий ключ-ссылку. Когда тяжёлые данные снова нужны, по ключу их забирают обратно.

**Зачем:** очереди, брокеры и сериализация плохо переносят большие сообщения (растёт latency, память, лимиты брокера). Claim Check держит сами очереди и маршрутизацию лёгкими — большой объём «лежит на полке» и не мешает.

Реализуется парой шагов: **store** (payload → хранилище, в сообщении остаётся ключ) на входе и **retrieve** (ключ → payload из хранилища) там, где данные реально понадобились.

Встроенные `ClaimCheckInTransformer` и `ClaimCheckOutTransformer` работают с общим `MessageStore`. Первый сохраняет исходное сообщение и выдаёт его ID, второй по ID восстанавливает сообщение. Для распределённого потока хранилище должно быть доступно обоим этапам.

При хранении вложения в S3 можно использовать два прикладных преобразования. В примере `AttachmentClaimCheck.store(LargeOrder)` возвращает дескриптор только после успешной записи байтов. `retrieve(AttachmentClaim)` восстанавливает `LargeOrder` по ключу и метаданным. `ClaimPublisher.publish(AttachmentClaim)` сериализует компактный дескриптор и публикует его в брокер. Отдельный потребитель передаёт дескриптор в `claimsToCheck` после маршрутизации по `orderId` и `contentType`. Настройки клиентов брокера и хранилища относятся к транспортной конфигурации.

```java
record AttachmentClaim(String objectKey, String orderId, String contentType) {}

@Bean
IntegrationFlow publishAttachmentClaim(AttachmentClaimCheck claimCheck,
                                       ClaimPublisher publisher) {
    return IntegrationFlow.from("largeOrdersInput")
        .transform(LargeOrder.class, claimCheck::store)
        .handle(publisher, "publish")
        .get();
}

@Bean
IntegrationFlow verifyAttachment(AttachmentClaimCheck claimCheck,
                                 AttachmentVerifier verifier) {
    return IntegrationFlow.from("claimsToCheck")
        .transform(AttachmentClaim.class, claimCheck::retrieve)
        .handle(verifier, "verify")
        .get();
}
```

`publish(AttachmentClaim)` и `verify(LargeOrder)` здесь являются терминальными методами с результатом `void`. Например, брокер получает дескриптор с `objectKey=orders/42/attachment`, `orderId=42` и `contentType=application/pdf`, а проверяющий получает исходные байты заказа 42. Если доставка повторяется, проверяющий должен иметь возможность снова прочитать объект по тому же ключу. Срок хранения охватывает задержку маршрутизации и окно повторов. Для повторной обработки используйте идемпотентную проверку либо фиксируйте её результат по устойчивому ключу. Сбой публикации после записи может оставить объект без ссылки в брокере. Публикацию нужно уметь возобновить или удалить невостребованный объект по отдельной политике.

[Claim Check, Spring Integration 6.5](https://docs.spring.io/spring-integration/reference/6.5/claim-check.html)

## Q14. Как работает Enricher (Content Enricher)?

```text
Spring Integration 6.5.10. Приходит заказ 42 с customerId=17.
У заказа есть записываемые свойства customerName и creditLimit.
Сервис клиентов принимает ID и возвращает CustomerInfo("Анна", 25000).
Обработчику заказа нужен тот же заказ с заполненными свойствами.
Как связать запрос к клиентскому сервису с основным потоком?
Что получит обработчик, если сервис не вернёт ответ?
```

**Content Enricher** решает частую проблему: в сообщении не хватает данных, которые лежат в другой системе. Например пришёл заказ только с `customerId`, а дальше по потоку нужны имя клиента и кредитный лимит. Enricher делает запрос за недостающими данными и дописывает их в сообщение — в payload или в заголовки.

Механика: Enricher отправляет «запросное» сообщение в `requestChannel` (как Gateway — туда можно повесить любой поток или Service Activator), дожидается ответа и через `propertyFunction`/`headerExpression` раскладывает поля ответа в обогащаемое сообщение. То есть это не «магия» — под капотом обычный request/reply во вспомогательный канал.

В примере `Order` представляет изменяемый JavaBean с `getCustomerId()`, `setCustomerName(String)` и `setCreditLimit(BigDecimal)`. В `customerLookupChannel` работает обработчик `findCustomer(Long)`, который возвращает `CustomerInfo` либо `null`. Терминальный метод `EnrichedOrderService.process(Order)` возвращает `void`.

```java
@Bean
IntegrationFlow enrichedOrders(EnrichedOrderService service) {
    return IntegrationFlow.from("ordersInput")
        .enrich(enricher -> enricher
            .requestChannel("customerLookupChannel")
            .requestPayloadExpression("payload.customerId")
            .replyTimeout(200L)
            .propertyFunction("customerName",
                response -> ((CustomerInfo) response.getPayload()).name())
            .propertyFunction("creditLimit",
                response -> ((CustomerInfo) response.getPayload()).creditLimit()))
        .handle(service, "process")
        .get();
}
```

Enricher отправляет ID 17 и записывает имя «Анна» и лимит 25 000 в исходный заказ 42. При отсутствии ответа и выражений подстановки обработка в Enricher возвращает `null`. Следующий шаг такого потока не вызывается. `replyTimeout(200L)` ограничивает ожидание ответа в миллисекундах. Синхронный обработчик на `DirectChannel` сам выполняется в стеке отправки, и этот таймаут его не прерывает.

Для неизменяемого `record` сделайте преобразование, которое построит новый экземпляр из исходного заказа и ответа. `propertyFunction` в показанном Enricher присваивает значение свойству существующего payload.

[Content Enricher, Spring Integration 6.5.10](https://docs.spring.io/spring-integration/reference/6.5/content-enrichment.html) · [Реализация ContentEnricher](https://github.com/spring-projects/spring-integration/blob/v6.5.10/spring-integration-core/src/main/java/org/springframework/integration/transformer/ContentEnricher.java)

## Q15. Как мониторить Spring Integration?

```text
Spring Integration 6.5.10. MeterRegistry подключён. Для рассматриваемых
каналов и обработчиков управление метриками включено, Observation выключен.
В QueueChannel ordersQueue растёт число сообщений. За очередью стоит poller,
который передаёт сообщения обработчику orderHandler.
Какие данные покажут топологию, скорость чтения, размер очереди
и изменение длительности работы именно этого обработчика?
```

В Spring Integration 6.5 `MeterRegistry` в контексте включает регистрацию метрик поддерживаемых компонентов. В приложении с Actuator реестр может предоставить Spring Boot. Для диагностики очереди сравнивайте динамику её размера, отправки и чтения сообщений и длительность работы обработчика. Один граф топологии не показывает скорость обработки.

- `spring.integration.channel.queue.size` и `spring.integration.channel.queue.remaining.capacity` показывают текущий размер и свободную ёмкость `QueueChannel`.
- `spring.integration.send` с `type=channel` измеряет число и длительность операций отправки. С `type=handler` тот же таймер измеряет вызовы обработчика. Успешные извлечения из очереди считает `spring.integration.receive` с тегами `type=channel`, `name=ordersQueue` и `result=success`. Пустой `receive()` этот счётчик не увеличивает. Сообщение учитывается при извлечении из очереди, даже если его последующая обработка завершится ошибкой.
- `spring.integration.handlers` показывает число компонентов-обработчиков. Для длительности используется таймер с `type=handler` для режима из условия. Если включить Observation для обработчика, запись длительности делегируется `ObservationHandler`. Со стандартной конвенцией и обработчиком метрик Micrometer это таймер `spring.integration.handler`, где имя компонента задаёт тег `spring.integration.name`.

Сравнивайте приращения отправки и успешного чтения за одно окно и таймер нужного компонента, например `type=handler,name=orderHandler`. Если глубина очереди выросла с 10 до 80 и время работы этого обработчика с 30 до 400 мс, проверьте также входной темп и расписание poller. Глубина меняется из-за разницы между входом и чтением, а на чтение влияют и время обработки, и настройки опроса.

Actuator endpoint `integrationgraph` показывает каналы, endpoints и связи между ними. Для чтения по HTTP добавьте его в экспозицию и обеспечьте авторизацию вызывающего, если маршрут защищён.

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,integrationgraph
```

При стандартном префиксе граф доступен по `GET /actuator/integrationgraph`.

[Metrics and Management](https://docs.spring.io/spring-integration/reference/6.5/metrics.html) · [Actuator Endpoints в Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html)

## See also

- [Spring Kafka](spring-kafka-interview.md) — Kafka как канал/адаптер в Spring Integration
- [Spring Messaging](spring-messaging-interview.md) — JMS, RabbitMQ базовые абстракции
- [Spring Batch](spring-batch-interview.md) — batch-обработка, часто используется совместно
- [Event-Driven Patterns](../../architecture/event-driven-patterns-interview.md) — теория EIP паттернов
- [Spring Modulith](spring-modulith-interview.md) — ApplicationEvents как альтернатива для монолита
- [Spring WebFlux](spring-webflux-interview.md) — FluxMessageChannel как мост к реактивному стеку
- [Apache Kafka](../../messaging/kafka-interview.md) — основы Kafka для KafkaMessageDrivenChannelAdapter
- [RabbitMQ](../../messaging/rabbitmq-interview.md) — основы AMQP для RabbitMQ channel adapter
- [Spring @Transactional](spring-transaction-interview.md) — транзакции в интеграционных потоках
- [Spring Testing](spring-testing-interview.md) — тестирование Spring Integration потоков
- [Spring State Machine](spring-state-machine-interview.md) — конфигурация состояний и переходов, Guards, Actions, Extended State,…
- [Apache Camel](../../messaging/apache-camel-interview.md) — альтернатива Spring Integration для Enterprise Integration Patterns
