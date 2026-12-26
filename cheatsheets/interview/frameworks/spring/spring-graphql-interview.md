---
title: "Вопросы на собеседовании: Spring for GraphQL"
description: "Spring for GraphQL: @QueryMapping, @MutationMapping, @SchemaMapping, DataLoader для N+1, subscriptions, тестирование, Spring Security интеграция"
tags:
  - interview
  - spring
  - spring-graphql-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring for GraphQL"
  - "Spring GraphQL interview"
  - "Spring GraphQL собеседование"
prerequisites:
  - "[[spring-graphql]]"
next: []
updated: 2026-05-31
---
# Вопросы на собеседовании: `Spring for GraphQL`

`Spring for GraphQL` — официальная интеграция GraphQL в экосистему Spring (с Spring Boot 2.7+). Построена поверх `GraphQL Java`, поддерживает HTTP и WebSocket транспорты, `DataLoader` для решения N+1 проблемы. Часто спрашивается в контексте альтернатив REST.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Spring for GraphQL Docs](https://docs.spring.io/spring-graphql/docs/current/reference/html/) — официальная документация
- [GraphQL Java Docs](https://www.graphql-java.com/documentation/getting-started) — GraphQL Java документация
- [Baeldung: Spring GraphQL](https://www.baeldung.com/spring-graphql) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое Spring GraphQL и в чём его преимущества перед REST?

**Spring GraphQL** объединяет GraphQL Java со Spring. Поддержка в Spring Boot доступна с версии 2.7. Аннотации `@QueryMapping`, `@MutationMapping` и `@SchemaMapping` связывают поля схемы с методами контроллеров. Запросы можно отправлять по HTTP или WebSocket.

**Выбор данных клиентом.** В приложении для заказов мобильный список может запросить `{ ordersByCustomer(customerId: "c1") { id status } }`, а экран деталей добавить `items { productId quantity }` к тому же полю. GraphQL проверяет оба selection set по типизированной схеме. Так можно уменьшить over-fetching (лишние поля) и under-fetching (для экрана не хватило данных одного ответа). Контракт REST тоже может дать выбор полей и связей. Например, JSON:API 1.1 определяет sparse fieldsets и параметр `include`. [JSON:API 1.1](https://jsonapi.org/format/#fetching-sparse-fieldsets)

| Критерий | REST | GraphQL |
|----------|------|---------|
| Объём ответа | Зависит от контракта ресурса, иногда настраивается клиентом | Клиент задаёт поля и связи через selection set |
| Составной экран | Связи можно включить в ответ, если контракт это поддерживает | Несколько полей и ветвей можно запросить за одну операцию |
| Эволюция API | Возможны совместимое расширение или отдельная версия | `@deprecated` даёт клиентам время перейти. Удаление используемого поля ломает контракт |
| Типизация | Например, описание контракта в OpenAPI | Типы и поля объявлены в SDL |
| Подписки | Транспортный контракт задаёт API | Спецификация определяет операцию Subscription, транспорт выбирается отдельно |
| Кэширование | Для cacheable GET можно использовать обычный HTTP-кэш | Для показанного Boot POST обычно нужны другие механизмы кэширования |

Один сетевой запрос клиента может вызвать много запросов к хранилищу. Это серверная проблема N+1 из Q5, отдельная от того, сколько данных не хватало клиенту. Для простого CRUD готовых представлений ресурса часто достаточно. [Устаревание полей в спецификации GraphQL](https://spec.graphql.org/September2025/#sec--deprecated)

## Q2. Как настроить Spring GraphQL?

Базовые примеры темы рассчитаны на Spring Boot 3.5.0, Spring for GraphQL 1.4.0 и GraphQL Java 24.0. У Q14 отдельно указана версия стороннего адаптера. Для запуска нужны стартер, схема и HTTP-транспорт. По умолчанию Boot ищет `*.graphqls` и `*.gqls` в `classpath:graphql/**/`, обычно это `src/main/resources/graphql/`.

**Шаг 1 — зависимости.** `spring-boot-starter-graphql` плюс web- или webflux-стартер для транспорта:

```xml
<!-- Spring Boot 3.5 -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-graphql</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <!-- или spring-boot-starter-webflux для реактивного стека -->
</dependency>
```

**Шаг 2 — конфигурация.** Включаем GraphiQL (встроенный UI для отладки запросов) и задаём endpoint:

```yaml
spring:
  graphql:
    graphiql:
      enabled: true       # UI для тестирования (/graphiql)
    schema:
      printer:
        enabled: true
    http:
      path: /graphql
```

При включённом `spring.graphql.schema.printer.enabled` Spring Boot отдаёт текст схемы по `GET /graphql/schema`. Маршрут строится добавлением `/schema` к `spring.graphql.http.path`. [Свойства Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/appendix/application-properties/).

**Шаг 3 — схема** (SDL) в `src/main/resources/graphql/`. Описывает контракт: точки входа `Query`/`Mutation` и доменные типы:

```graphql
# src/main/resources/graphql/schema.graphqls
type Query {
    order(id: ID!): Order
    ordersByCustomer(customerId: String!): [Order!]!
}

type Mutation {
    createOrder(input: CreateOrderInput!): Order!
    cancelOrder(id: ID!): Order!
}

type Order {
    id: ID!
    customerId: String!
    total: Float!
    status: OrderStatus!
    items: [OrderItem!]!
}

type OrderItem {
    id: ID!
    productId: String!
    quantity: Int!
    price: Float!
}

input CreateOrderInput {
    customerId: String!
    items: [OrderItemInput!]!
}

input OrderItemInput {
    productId: String!
    quantity: Int!
}

enum OrderStatus {
    PENDING
    CONFIRMED
    SHIPPED
    CANCELLED
}
```

## Q3. Как реализовать Query resolver?

Резолвер — это метод в `@Controller`, привязанный к полю схемы. Есть два уровня:

- **`@QueryMapping`** — точка входа: метод обрабатывает корневое поле `Query`. Аргументы запроса достаются через `@Argument`, имя метода по умолчанию совпадает с именем поля.
- **`@SchemaMapping`** связывает метод с полем. Для вложенного поля резолвер вызывается, если оно входит в исполняемую выборку, и может получить родительский объект параметром. Так можно загружать связь только при запросе соответствующего поля.

```graphql
# Нужно связать получение заказа и получение его позиций с полями схемы.
# Сервис позиций принимает ID родительского заказа. У items нет аргументов.
type Query {
    order(id: ID!): Order
    ordersByCustomer(customerId: String!): [Order!]!
}

type Order {
    id: ID!
    items: [OrderItem!]!
}
```

```java
@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // @QueryMapping соответствует полю "order" в type Query
    @QueryMapping
    public Order order(@Argument("id") String id) {
        return orderService.findById(id)
            .orElseThrow(() -> new OrderNotFoundException(id));
    }

    @QueryMapping
    public List<Order> ordersByCustomer(@Argument("customerId") String customerId) {
        return orderService.findByCustomer(customerId);
    }
}
```

```java
// @SchemaMapping для вложенных полей (field resolver)
@Controller
public class OrderItemResolver {

    private final OrderItemService itemService;

    public OrderItemResolver(OrderItemService itemService) {
        this.itemService = itemService;
    }

    // Разрешает поле "items" для типа "Order"
    @SchemaMapping(typeName = "Order", field = "items")
    public List<OrderItem> items(Order order) {
        return itemService.findByOrderId(order.getId());
        // ВНИМАНИЕ: N+1 проблема! Используйте BatchMapping или DataLoader
    }
}
```

**Подводный камень.** Резолвер `items` вызывается **отдельно для каждого** заказа в списке. Запросили 50 заказов — получили 50 запросов за позициями (плюс один за самими заказами). Это и есть N+1; как лечить — в Q5.

## Q4. Как реализовать Mutation?

Mutation — это операция с побочным эффектом (создать, изменить, удалить); в GraphQL она отделена от `Query` явно, на уровне схемы. Реализуется методом с `@MutationMapping` в `@Controller` — всё симметрично query, меняется только аннотация.

**Соглашение:** сложные аргументы заворачивают в `input`-тип. На схеме это `input CreateOrderInput`, на стороне Java удобно отразить его неизменяемым `record`. Spring связывает поля входного объекта с компонентами record. Явное имя в `@Argument` позволяет связать аргумент GraphQL с параметром метода без зависимости от флага компилятора `-parameters`.

```java
@Controller
@RequiredArgsConstructor
public class OrderMutationController {
    private final OrderService orderService;

    @MutationMapping
    public Order createOrder(@Argument("input") CreateOrderInput input) {
        return orderService.create(input);
    }

    @MutationMapping
    public Order cancelOrder(@Argument("id") String id) {
        return orderService.cancel(id);
    }
}
```

```java
public record CreateOrderInput(
    String customerId,
    List<OrderItemInput> items
) {}

public record OrderItemInput(
    String productId,
    int quantity
) {}
```

## Q5. Что такое проблема N+1 в GraphQL и как её решить?

```java
// Клиент запрашивает заказы вместе с items.
// Корневой резолвер одним SQL-запросом возвращает 50 заказов с разными ID.
// Каждый вызов findByOrderId делает один SQL-запрос. Кэш выключен.
@Controller
@RequiredArgsConstructor
class OrderItemResolver {
    private final OrderItemService itemService;

    @SchemaMapping(typeName = "Order", field = "items")
    List<OrderItem> items(Order order) {
        return itemService.findByOrderId(order.getId());
    }
}
```

Для 50 заказов получаем 51 запрос: один за заказами и ещё по одному за позициями каждого заказа. Так возникает N+1. В GraphQL риск особенно заметен при выборке вложенных полей, состав которых определяет клиент.

Идея решения одна — **batching**: вместо N точечных запросов собрать все ключи и сделать один запрос «дай позиции для этих 50 заказов». Spring GraphQL даёт два способа.

**Решение 1 — `@BatchMapping`** (Spring-идиоматичный, высокоуровневый). Spring сам собирает все родительские объекты одного уровня и передаёт их списком; вы возвращаете `Map<родитель, значение>`:

```java
@Controller
@RequiredArgsConstructor
public class OrderBatchResolver {
    private final OrderItemService itemService;

    // Spring GraphQL сам группирует вызовы и передаёт List<Order>
    @BatchMapping(typeName = "Order", field = "items")
    public Map<Order, List<OrderItem>> items(List<Order> orders) {
        List<String> ids = orders.stream().map(Order::getId).distinct().toList();
        Map<String, List<OrderItem>> byOrderId = itemService.findByOrderIds(ids)
            .stream().collect(Collectors.groupingBy(OrderItem::getOrderId));
        Map<Order, List<OrderItem>> result = new LinkedHashMap<>();
        for (Order order : orders) {
            result.put(order, byOrderId.getOrDefault(order.getId(), List.of()));
        }
        return result;
    }
}
```

**Решение 2. Именованный DataLoader** из GraphQL Java. Зарегистрируйте batch loader по имени и вызовите его из резолвера. При dispatch движок передаёт загрузчику накопившиеся ключи. За операцию может быть несколько dispatch, например на разных уровнях вложенности.

```java
@Configuration
public class OrderDataLoaderConfig {

    public OrderDataLoaderConfig(BatchLoaderRegistry registry, OrderItemService itemService) {
        registry.<String, List<OrderItem>>forName("orderItemsLoader")
            .registerMappedBatchLoader((orderIds, env) -> Mono.fromCallable(() -> {
                Map<String, List<OrderItem>> byOrderId =
                    itemService.findByOrderIds(List.copyOf(orderIds)).stream()
                        .collect(Collectors.groupingBy(OrderItem::getOrderId));

                Map<String, List<OrderItem>> result = new LinkedHashMap<>();
                for (String id : orderIds) {
                    result.put(id, byOrderId.getOrDefault(id, List.of()));
                }
                return result;
            }).subscribeOn(Schedulers.boundedElastic()));
    }
}

@Controller
class OrderItemDataLoaderResolver {
    @SchemaMapping(typeName = "Order", field = "items")
    CompletableFuture<List<OrderItem>> items(
            Order order, DataFetchingEnvironment env) {
        DataLoader<String, List<OrderItem>> loader = env.getDataLoader("orderItemsLoader");
        return loader.load(order.getId());
    }
}
```

`@BatchMapping` сам регистрирует загрузчик и резолвер поля поверх DataLoader. Явная регистрация полезна, если один loader нужен нескольким полям или требуется отдельно настроить его параметры. Кэш DataLoader в обоих вариантах относится к конкретному запросу. [Маппинги контроллеров Spring for GraphQL](https://docs.spring.io/spring-graphql/reference/controllers.html).

Регистрируйте только один из двух резолверов `Order.items`. В ручном варианте вызов блокирующего сервиса вынесен на `boundedElastic`. При реактивном доступе к данным загрузчик может вернуть реактивный результат сервиса напрямую.

Для `[41, 42, 41]`, если позиция есть только у 41, после разрешения полей ожидаются `[[позиция 41], [], [позиция 41]]`. Первый вариант заполняет результат по каждому объекту `Order`, второй по каждому запрошенному ID. Без записи для 42 mapped loader вернул бы `null`, и поле `[OrderItem!]!` вызвало бы ошибку с распространением `null` по схеме. При включённом локальном кэше два вызова `load("41")` используют один future. Даже с выключенным кэшем остаётся batching. Формула `51 → 2` для исходной выборки предполагает один корневой запрос и один пакетный SQL-запрос. [Контракт mapped loader](https://github.com/graphql-java/java-dataloader#returning-a-map-of-results-from-your-batch-loader)

## Q6. Как реализовать GraphQL Subscriptions?

Subscription доставляет клиенту поток результатов по одной операции. В Spring for GraphQL резолвер может вернуть `Flux<T>`. Каждое событие проходит GraphQL-исполнение с указанным selection set.

Spring for GraphQL поддерживает WebSocket, а начиная с 1.3 также HTTP SSE на MVC и WebFlux. У WebSocket-клиента `graphql-ws` согласуемый подпротокол называется `graphql-transport-ws`. Сообщение `complete` с ID завершает соответствующую операцию. Другие операции могут продолжаться на том же соединении. Переподключение само по себе не восстанавливает пропущенные события. [Spring for GraphQL 1.3](https://github.com/spring-projects/spring-graphql/wiki/Spring-for-GraphQL-1.3) · [Протокол graphql-ws](https://github.com/enisdenjo/graphql-ws/blob/master/PROTOCOL.md)

```graphql
# Клиент подписывается на один заказ, доступ к которому проверяется до подключения к потоку.
type Subscription {
    orderStatusChanged(orderId: ID!): Order!
}
```

```java
// Вариант на Spring MVC с spring-boot-starter-websocket.
@Controller
@RequiredArgsConstructor
public class OrderSubscriptionController {
    private final OrderEventPublisher eventPublisher;
    private final OrderAccess orderAccess;

    @SubscriptionMapping
    public Flux<Order> orderStatusChanged(
            @Argument("orderId") String orderId, Principal principal) {
        orderAccess.requireReadAccess(principal, orderId);
        return eventPublisher.getOrderEvents()
            .filter(order -> order.getId().equals(orderId));
    }
}
```

```yaml
spring:
  graphql:
    websocket:
      path: /graphql-ws
```

В этом примере `requireReadAccess` выбрасывает исключение при отказе и выполняется до подключения к потоку. Фильтр по ID выбирает события заказа. Если право может измениться после старта, предусмотрите повторную проверку и прекращение доставки при отзыве доступа.

## Q7. Как обрабатывать ошибки в Spring GraphQL?

Показанный адаптер обрабатывает исключение резолвера после валидации GraphQL-документа и начала выполнения. Ошибка поля попадает в `errors`. При штатной доставке результата выполнения HTTP-статус обычно равен 200, а тело может содержать и частичные `data`.

Резолвер исключений полей не получает ошибки запроса до выполнения. В штатном MVC-обработчике Spring for GraphQL 1.4.0 отправьте один и тот же документ `{ unknownField }` для схемы, где поля нет. При `Accept: application/graphql-response+json` ответ имеет HTTP 400, при `Accept: application/json` имеет HTTP 200. В обоих случаях есть ошибка валидации GraphQL, а резолвер поля не вызван. [HTTP-транспорт Spring for GraphQL](https://docs.spring.io/spring-graphql/reference/transports.html).

Есть два подхода — выбирают по охвату:

- **`DataFetcherExceptionResolver`** можно зарегистрировать как глобальный `@Component` для обработки исключений DataFetcher. Удобно для сквозных правил (`AccessDeniedException → FORBIDDEN`). У адаптера `return null` передаёт исключение дальше. Пустой список из `resolveToMultipleErrors` означает, что исключение разрешено без добавления записи в `errors`.
- `@GraphQlExceptionHandler` в `@Controller` обрабатывает исключения его методов. Доступен с Spring GraphQL 1.2. В `@ControllerAdvice` обработчик может применяться к нескольким контроллерам.

```java
// 1. GraphQL DataFetcherExceptionResolver — перехватывает ошибки резолверов
@Component
public class OrderExceptionResolver extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        if (ex instanceof OrderNotFoundException e) {
            return GraphqlErrorBuilder.newError(env)
                .errorType(ErrorType.NOT_FOUND)
                .message("Order not found: " + e.getId())
                .build();
        }
        if (ex instanceof AccessDeniedException) {
            return GraphqlErrorBuilder.newError(env)
                .errorType(ErrorType.FORBIDDEN)
                .message("Access denied")
                .build();
        }
        return null;
    }
}
```

```java
// 2. @GraphQlExceptionHandler (Spring GraphQL 1.2+)
@Controller
public class OrderController {

    @GraphQlExceptionHandler
    public GraphQLError handleOrderNotFound(OrderNotFoundException ex,
                                             DataFetchingEnvironment env) {
        return GraphqlErrorBuilder.newError(env)
            .errorType(ErrorType.NOT_FOUND)
            .message(ex.getMessage())
            .build();
    }
}
```

Для схемы с nullable `Query.order` проверьте `{ missing: order(id: "999") { id } present: order(id: "123") { id } }`. Если 999 отсутствует, а 123 найден, в `data` остаются `missing: null` и `present: {id: "123"}`. В `errors` у первой ветки путь `["missing"]` по псевдониму поля.

## Q8. Как тестировать Spring GraphQL?

```java
// Boot 3.5.0. Сервис заказов в тесте подменён.
// Нужно проверить форму GraphQL-ответа и отдельно отказ HTTP-фильтра.
@GraphQlTest(OrderController.class)
@Import(OrderExceptionResolver.class)
class OrderControllerTest {
}
```

Два инструмента работают в паре:

- **`@GraphQlTest`** — слайс-аннотация: поднимает только GraphQL-слой (схему и указанные контроллеры), без полного контекста и без БД. Сервисы подменяются `@MockitoBean` (в Spring Boot до 3.4 — `@MockBean`, теперь эта аннотация объявлена устаревшей). Быстро, как `@WebMvcTest` для REST.
- **`GraphQlTester`** — fluent-клиент для запросов: шлёт документ, а проверки делает по JSON-пути результата (`path("order.id")`) и по массиву `errors()`.

Запрос задают двумя способами: `documentName("getOrder")` — вынести `.graphql`-файл в `src/test/resources`, либо `document("{ ... }")` — заинлайнить строку.

```java
@GraphQlTest(OrderController.class)
@Import(OrderExceptionResolver.class)
class OrderControllerTest {

    @Autowired
    private GraphQlTester tester;

    @MockitoBean
    private OrderService orderService;

    @Test
    void shouldReturnOrder() {
        when(orderService.findById("123")).thenReturn(
            Optional.of(new Order("123", "customer-1", new BigDecimal("99.99"),
                OrderStatus.PENDING))
        );

        tester.documentName("getOrder")  // src/test/resources/graphql-test/getOrder.graphql
            .variable("id", "123")
            .execute()
            .path("order.id").entity(String.class).isEqualTo("123")
            .path("order.status").entity(String.class).isEqualTo("PENDING");
    }

    @Test
    void shouldReturnErrorForMissingOrder() {
        when(orderService.findById("999")).thenReturn(Optional.empty());

        tester.document("{ order(id: \"999\") { id } }")
            .execute()
            .errors()
            .expect(e -> e.getErrorType() == ErrorType.NOT_FOUND
                && List.of("order").equals(e.getParsedPath()))
            .verify();
    }
}
```

```graphql
# src/test/resources/graphql-test/getOrder.graphql
query GetOrder($id: ID!) {
    order(id: $id) {
        id
        customerId
        status
        total
    }
}
```

`@Import` явно подключает `OrderExceptionResolver` из Q7. `expect` проверяет, что нашлась подходящая ошибка. `verify` требует, чтобы все ошибки были учтены. Если нужен ровно один элемент в `errors`, дополнительно проверьте размер через `errors().satisfy(errors -> assertThat(errors).hasSize(1))`. Тест HTTP-фильтра требует теста через настроенный HTTP-транспорт с цепочкой Spring Security. [GraphQlTester 1.4.0](https://github.com/spring-projects/spring-graphql/blob/v1.4.0/spring-graphql-test/src/main/java/org/springframework/graphql/test/tester/DefaultGraphQlTester.java)

## Q9. Что такое GraphQL Directives и как их использовать?

Директива — это аннотация прямо в схеме (синтаксис `@name`), которая навешивает на поле или тип дополнительное поведение, не меняя сигнатуру. Встроенные — `@deprecated`, `@skip`, `@include`; можно объявлять и свои.

При сборке схемы GraphQL Java вызывает зарегистрированный `SchemaDirectiveWiring`. Для `@auth(role: ...)` он оборачивает исходный `DataFetcher` проверкой роли. Правило видно в схеме, а проверка применяется до вызова резолвера.

```graphql
directive @auth(role: String!) on FIELD_DEFINITION

type Query {
    orders: [Order!]! @deprecated(reason: "Use ordersByCustomer instead")
    ordersByCustomer(customerId: String!): [Order!]!
    adminReport: Report! @auth(role: "ADMIN")
}

type Report {
    id: ID!
}
```

В примере Spring MVC компонент `AuthDirectiveWiring` регистрируется под именем `auth` через бин `RuntimeWiringConfigurer`. Spring Boot передаёт configurer в сборщик схемы. Объявление директивы в SDL задаёт её имя и допустимые места применения. [RuntimeWiringConfigurer](https://docs.spring.io/spring-graphql/reference/request-execution.html#execution.graphqlsource.runtimewiringconfigurer).

```java
@Configuration(proxyBeanMethods = false)
class GraphQlConfig {
    @Bean
    RuntimeWiringConfigurer authDirective(AuthDirectiveWiring authWiring) {
        return builder -> builder.directive("auth", authWiring);
    }
}

// Обработка кастомной директивы
@Component
public class AuthDirectiveWiring implements SchemaDirectiveWiring {

    @Override
    public GraphQLFieldDefinition onField(SchemaDirectiveWiringEnvironment<GraphQLFieldDefinition> env) {
        String requiredRole = env.getAppliedDirective("auth")
            .getArgument("role").getValue();

        DataFetcher<?> original = env.getFieldDataFetcher();
        DataFetcher<?> authFetcher = context -> {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated() || auth.getAuthorities().stream()
                    .noneMatch(a -> a.getAuthority().equals("ROLE_" + requiredRole))) {
                throw new AccessDeniedException("Required role: " + requiredRole);
            }
            return original.get(context);
        };

        return env.setFieldDataFetcher(authFetcher);
    }
}
```

При отсутствии `ROLE_ADMIN` обёртка в примере не вызывает исходный DataFetcher. Если зарегистрирован `OrderExceptionResolver` из Q7 и именно он обрабатывает исключение, ответ содержит `FORBIDDEN` с путём `["adminReport"]`. Поле `adminReport: Report!` находится в корневом типе, поэтому результат операции имеет `data: null`. SDL объявляет место проверки, классификацию исключения задаёт resolver.

## Q10. Как реализовать пагинацию в GraphQL?

Для списков GraphQL часто используют курсорную пагинацию по спецификации Relay Connection. При keyset-пагинации граница страницы задаётся значениями полей сортировки. Вставки и удаления перед курсором не сдвигают эту границу. Обновления ключей сортировки и изменения состава выборки могут повлиять на обход между запросами.

Спецификация задаёт обёртку `Connection` с `edges` и `pageInfo`. У ребра есть узел и курсор. Для движения вперёд клиент может передать `endCursor` предыдущей страницы как `after`. Если нужен `totalCount`, добавьте его в схему и предусмотрите отдельное вычисление.

В Spring Boot 3.5 со Spring Data автоконфигурация подключает адаптеры `Window<T>` и `Slice<T>` для преобразования результата в Relay `Connection`, если используемая `CursorStrategy` поддерживает `ScrollPosition`. В этом примере `orderService.findPage` использует ключевую пару `createdAt: Instant` и `id: Long` и одинаковую сортировку на всех страницах. Поля сортировки ненулевые. Уникальный `id` определяет порядок заказов с одинаковым `created_at`. [Пагинация Spring for GraphQL](https://docs.spring.io/spring-graphql/reference/request-execution.html).

```graphql
# Листание вперёд, first = 2 в обоих запросах. Порядок created_at DESC, id DESC.
# created_at и id не содержат NULL, id уникален.
# Исходные строки (created_at, id): (T, 15), (T, 12), (T, 8), (T-1, 4).
# Первая страница: 15, 12. До второго запроса вставили (T, 18).
# Других изменений нет. Клиент передаёт endCursor первой страницы как after.
# Сервер видит актуальный список: продолжение должно сохранить порядок
# и начать сразу за последней выданной строкой без повторов и пропусков в хвосте.
type Query {
    orders(first: Int, after: String): OrderConnection!
}

type OrderConnection {
    edges: [OrderEdge!]!
    pageInfo: PageInfo!
}

type OrderEdge {
    node: Order!
    cursor: String!
}

type PageInfo {
    hasNextPage: Boolean!
    hasPreviousPage: Boolean!
    startCursor: String
    endCursor: String
}
```

```java
@QueryMapping
public Window<Order> orders(ScrollSubrange subrange) {
    ScrollPosition position = subrange.position().orElse(ScrollPosition.keyset());
    int count = subrange.count().orElse(20);
    return orderService.findPage(count, position);
}
```

Кодек курсора должен восстанавливать значения сортировки и их типы. В проверенной связке Boot 3.5.0, Spring for GraphQL 1.4.0 и Jackson 2.19.0 стандартный JSON-кодек не декодировал проверенный ключ типа `Long`. Для примера с `Instant` и `Long` зарегистрируйте узкий кодек для пары. `ScrollPositionCursorStrategy` отвечает за представление позиции, а внешний Base64-кодек задаёт строковый формат передачи. По контракту клиент использует курсор как непрозрачное значение. Сервер проверяет курсор и при каждом запросе заново применяет нужные фильтры и правила доступа. [Стандартный кодек v1.4.0](https://github.com/spring-projects/spring-graphql/blob/v1.4.0/spring-graphql/src/main/java/org/springframework/graphql/data/query/JsonKeysetCursorStrategy.java)

```java
@Bean
EncodingCursorStrategy<ScrollPosition> orderCursorStrategy() {
    CursorStrategy<Map<String, Object>> keys = new CursorStrategy<>() {
        @Override
        public boolean supports(Class<?> type) {
            return Map.class.isAssignableFrom(type);
        }

        @Override
        public String toCursor(Map<String, Object> position) {
            Instant createdAt = (Instant) position.get("createdAt");
            long id = (Long) position.get("id");
            return createdAt + "|" + id;
        }

        @Override
        public Map<String, Object> fromCursor(String cursor) {
            String[] fields = cursor.split("\\|", -1);
            if (fields.length != 2) {
                throw new IllegalArgumentException("Invalid order cursor");
            }
            return Map.of("createdAt", Instant.parse(fields[0]), "id", Long.parseLong(fields[1]));
        }
    };
    return CursorStrategy.withEncoder(new ScrollPositionCursorStrategy(keys), CursorEncoder.base64());
}
```

Этот бин рассчитан на учебную схему с одним форматом ключей. Для схемы с несколькими форматами разделите стратегии по соответствующим полям. Неподходящий курсор должен давать клиенту ошибку. Приложение задаёт допустимый размер страницы независимо от того, как закодирована позиция.

Во втором запросе актуальный порядок ID равен `18, 15, 12, 8, 4`. Смещение 2 от начала даёт `12, 8`, поэтому 12 повторяется. С границей `(T, 12)` условие для двух колонок DESC выглядит так:

```sql
WHERE created_at < :created_at
   OR (created_at = :created_at AND id < :id)
ORDER BY created_at DESC, id DESC
```

Первые две подходящие строки имеют ID `8, 4`. Запрос окна сохраняет те же фильтры и сортировку. Relay определяет форму соединения и непрозрачность курсора для клиента. Offset внутри курсора возможен, если контракт и изменения данных позволяют ему корректно продолжить обход. Keyset не создаёт общего снимка между HTTP-запросами. Изменение полей сортировки у существующей строки может переместить её через границу и вызвать пропуск или повтор. [Relay Cursor Connections](https://relay.dev/graphql/connections.htm)

## Q11. Как Spring GraphQL интегрируется с Spring Security?

В примере Spring Boot 3.5 и Spring MVC HTTP-цепочка Spring Security аутентифицирует вызов и подготавливает контекст безопасности. Конфигурация с `@EnableMethodSecurity` включает перехват вызовов методов с `@PreAuthorize` на Spring-бинах.

На уровне `/graphql` можно ограничить доступ ко всему транспорту, а на уровне методов-резолверов задать отдельные правила для полей. Например, проверку роли можно поставить на mutation или на метод с `@SchemaMapping` для вложенного поля.

```java
// Spring MVC. HTTP-цепочка пропускает пользователя с ROLE_USER без ROLE_ADMIN.
// Пользователь аутентифицирован и вызывает deleteOrder.
// В GraphQL зарегистрирован SecurityDataFetcherExceptionResolver.
// Других обработчиков исключений безопасности в этом примере нет.
@Configuration(proxyBeanMethods = false)
@EnableMethodSecurity
class MethodSecurityConfig {
}

@Controller
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @QueryMapping
    @PreAuthorize("isAuthenticated()")
    public List<Order> myOrders(Principal principal) {
        return orderService.findByCustomer(principal.getName());
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public boolean deleteOrder(@Argument("id") String id) {
        orderService.delete(id);
        return true;
    }
}
```

```yaml
spring:
  graphql:
    schema:
      inspection:
        enabled: true  # сопоставляет поля схемы с маппингами приложения
```

Для проверки добавьте в учебную схему поля `Query.myOrders: [Order!]!` и `Mutation.deleteOrder(id: ID!): Boolean`. Пример валидного документа:

```graphql
mutation DeleteOrder {
    deleteOrder(id: "42")
}
```

Для `ROLE_ADMIN` при успешном удалении получаем `data.deleteOrder: true`. Для аутентифицированного пользователя только с `ROLE_USER` проверка `@PreAuthorize` запрещает вызов тела метода. Поле `deleteOrder` допускает `null`, поэтому ответ содержит `data.deleteOrder: null` и ошибку с путём `["deleteOrder"]`. Зарегистрированный `SecurityDataFetcherExceptionResolver` классифицирует отказ аутентифицированному пользователю как `FORBIDDEN`. Для анонимного пользователя тот же resolver может вернуть `UNAUTHORIZED`. Если ни security resolver, ни другой обработчик из Q7 не обработает исключение, GraphQL вернёт `INTERNAL_ERROR`. Отказ HTTP-цепочки до начала операции обрабатывается на уровне транспорта.

Boot 3.5 может зарегистрировать servlet resolver автоматически при выполнении условий `GraphQlWebMvcSecurityAutoConfiguration`. В примере его наличие зафиксировано явно. [Method Security](https://docs.spring.io/spring-security/reference/6.5/servlet/authorization/method-security.html) · [SecurityDataFetcherExceptionResolver](https://docs.spring.io/spring-graphql/docs/1.4.x/api/org/springframework/graphql/execution/SecurityDataFetcherExceptionResolver.html).

## Q12. Чем @SchemaMapping отличается от @QueryMapping и @MutationMapping?

```graphql
type Query {
    order(id: ID!): Order
}

type Mutation {
    createOrder(input: CreateOrderInput!): Order!
}

type Order {
    id: ID!
    customer: Customer!
}

input CreateOrderInput {
    customerId: ID!
}

type Customer {
    id: ID!
    name: String!
}
```

`@SchemaMapping` привязывает метод к полю `field` типа `typeName`. Три аннотации ниже задают `typeName` для соответствующих корневых типов:

- `@QueryMapping` ≡ `@SchemaMapping(typeName = "Query")`
- `@MutationMapping` ≡ `@SchemaMapping(typeName = "Mutation")`
- `@SubscriptionMapping` ≡ `@SchemaMapping(typeName = "Subscription")`

Если имя поля не указано, Spring берёт имя метода. `@SchemaMapping` подходит и для корневых полей. Для вложенного поля `Order.customer` можно явно указать тип `Order`. Параметр типа `Order` передаёт в резолвер родительский объект. [Маппинги контроллеров Spring for GraphQL](https://docs.spring.io/spring-graphql/reference/controllers.html).

```java
@QueryMapping
public Order order(@Argument("id") String id) {
    return orderService.findById(id)
        .orElseThrow(() -> new OrderNotFoundException(id));
}

@MutationMapping
public Order createOrder(@Argument("input") CreateOrderInput input) {
    return orderService.create(input);
}

@SubscriptionMapping
public Flux<Order> orderStatusChanged(
        @Argument("orderId") String orderId, Principal principal) {
    orderAccess.requireReadAccess(principal, orderId);
    return orderEventPublisher.getOrderEvents()
        .filter(order -> order.getId().equals(orderId));
}

@SchemaMapping(typeName = "Order", field = "customer")
public Customer customer(Order order) {
    return customerService.findById(order.getCustomerId());
}
```

## Q13. Как работает introspection и когда его отключать?

```yaml
# Boot 3.5.0 создаёт GraphQlSource через автоконфигурацию.
# Клиент сравнивает запрос { __schema { queryType { name } } }
# с известным запросом { order(id: "41") { id } }. Доступ к order разрешён.
spring:
  graphql:
    schema:
      introspection:
        enabled: false
```

Introspection позволяет получить метаданные схемы через `__schema` и `__type`. В Boot 3.5.0 показанное свойство вызывает `Introspection.enabledJvmWide(false)` при автоконфигурации `GraphQlSource`. В GraphQL Java 24.0 запрет действует в пределах JVM, в том числе для другой схемы в том же процессе. Если приложение само создаёт `GraphQlSource` и автоконфигурация отступает, свойство само по себе не меняет эту настройку. [Автоконфигурация Boot 3.5.0](https://github.com/spring-projects/spring-boot/blob/v3.5.0/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/graphql/GraphQlAutoConfiguration.java) · [Introspection в GraphQL Java 24.0](https://github.com/graphql-java/graphql-java/blob/v24.0/src/main/java/graphql/introspection/Introspection.java)

```java
// Ограничение видимости при сборке конкретной схемы: убрать интроспекционные поля из видимости схемы
// import static graphql.schema.visibility.NoIntrospectionGraphqlFieldVisibility.NO_INTROSPECTION_FIELD_VISIBILITY;
@Bean
public GraphQlSourceBuilderCustomizer introspectionCustomizer() {
    return builder -> builder.configureRuntimeWiring(wiring ->
        wiring.fieldVisibility(NO_INTROSPECTION_FIELD_VISIBILITY)
    );
}
```

Для известной разрешённой бизнес-операции интроспекция не требуется. Отдельно опубликованный SDL, например через включённый schema printer из Q2, может остаться доступен. При выборе учитывайте политику публикации контракта и потребности клиентов. Инструменты теряют живой источник схемы, а инструменты с поддержкой сохранённого SDL могут продолжить проверку и автодополнение. Авторизация полей и операций остаётся отдельной проверкой.

## Q14. Как обрабатывать файловый upload в Spring GraphQL?

```graphql
# Spring MVC со штатным Spring for GraphQL. Дополнительной multipart-интеграции нет.
# Клиент отправляет multipart/form-data с файлом для аргумента file.
scalar Upload

type Mutation {
    uploadDocument(file: Upload!, orderId: ID!): Document!
}

type Document {
    id: ID!
}
```

`scalar Upload` задаёт контракт SDL. Для приёма файла нужны серверная реализация скаляра и транспортный обработчик. Штатный Spring for GraphQL не реализует GraphQL multipart request spec напрямую. Части `operations` и `map` описывают операцию и соответствие файлов её переменным. Остальные части содержат файлы. [Spring for GraphQL: File Upload](https://docs.spring.io/spring-graphql/reference/transports.html#server-transports.http.file-upload).

Вариант с `MultipartFile` ниже рассчитан на Spring MVC со сторонним `multipart-spring-graphql` 1.5.x, для которого автор приводит пример на Spring Boot 3.4.x. Интеграция принимает multipart-запрос и передаёт файл в GraphQL-переменную для `Upload`. [Документация multipart-spring-graphql](https://github.com/nkonev/multipart-spring-graphql#compatibility).

```java
@MutationMapping
public Document uploadDocument(
        @Argument("file") MultipartFile file,
        @Argument("orderId") String orderId) {
    return documentService.save(orderId, file);
}
```

В WebFlux с соответствующей интеграцией параметр файла может иметь тип `FilePart`. Другой вариант использует отдельный HTTP-эндпоинт загрузки, а GraphQL-мутация принимает идентификатор уже загруженного файла.

Для локального примера с подключённым адаптером и файлом `sample.txt` три части отправляются так:

```bash
curl http://localhost:8080/graphql \
  -F 'operations={"query":"mutation Upload($file: Upload!, $orderId: ID!) { uploadDocument(file: $file, orderId: $orderId) { id } }","variables":{"file":null,"orderId":"42"}}' \
  -F 'map={"0":["variables.file"]}' \
  -F '0=@sample.txt;type=text/plain'
```

Часть `0` подставляется вместо `null` в `variables.file`. Для браузерного сценария с cookie сохраняйте действующую CSRF-защиту и передавайте токен, требуемый HTTP-цепочкой. Проверка прав на заказ и ограничение размера файла нужны независимо от CSRF. [Multipart request specification](https://github.com/jaydenseric/graphql-multipart-request-spec) · [GraphQL.org: загрузка файлов](https://graphql.org/learn/file-uploads/)

## Q15. Как отлаживать и мониторить GraphQL-запросы?

```text
Spring Boot 3.5.0 и Spring for GraphQL 1.4.0.
Запросы идут через один POST /graphql. У двух операций выросло время ответа.
Нужно отличить задержку транспорта от медленного поля или пакетной загрузки.
Текст запроса и значения аргументов в журнал сохранять нельзя.
```

HTTP-метрики показывают доступность, статусы и длительность транспорта. Для локализации этапа исполнения используйте наблюдения Spring for GraphQL: `graphql.request`, `graphql.datafetcher` и `graphql.dataloader`. Последнее добавлено в 1.4. Boot 3.5 подключает GraphQL instrumentation при активной GraphQL-автоконфигурации, наличии нужных классов и бина `ObservationRegistry`. Регистрация наблюдений и публикация в конкретную систему мониторинга требуют соответствующей настройки. [Spring for GraphQL 1.4](https://github.com/spring-projects/spring-graphql/wiki/Spring-for-GraphQL-1.4#dataloader-observations) · [Автоконфигурация Boot 3.5](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/actuate/autoconfigure/observation/graphql/GraphQlObservationAutoConfiguration.html)

Если долго выполняется `graphql.dataloader`, проверьте связанные наблюдения JDBC или другого клиента хранилища. Время загрузчика включает и другую работу, например преобразование результатов. Транспортное наблюдение позволяет сопоставить это с временем HTTP-запроса.

`Instrumentation` позволяет добавить адресную диагностику. Следующий бин для учебного профиля пишет только длительность примерно 1% операций. Само имя операции тоже приходит от клиента. Если оно нужно в журнале, принимайте только заранее разрешённые имена. Текст GraphQL-документа может содержать чувствительный литерал даже без словаря переменных.

```java
@Bean
@Profile("local-graphql-diagnostics")
public Instrumentation sampledTimingInstrumentation() {
    return new SimplePerformantInstrumentation() {
        @Override
        public @Nullable InstrumentationContext<ExecutionResult> beginExecution(
                InstrumentationExecutionParameters params,
                InstrumentationState state) {
            if (ThreadLocalRandom.current().nextInt(100) != 0) {
                return null;
            }
            long start = System.nanoTime();
            return SimpleInstrumentationContext.whenCompleted((result, ex) ->
                log.info("GraphQL execution completed in {} ms",
                    TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start)));
        }
    };
}
```

Для диагностики на локальных синтетических данных можно временно повысить уровень логирования. Сначала проверьте, какие данные попадают в вывод именно в вашей версии.

```yaml
logging:
  level:
    org.springframework.graphql: DEBUG
    graphql.execution: DEBUG
```

## See also

- [GraphQL](../../api/graphql-interview.md) — основы GraphQL (schema, queries, resolvers, N+1 проблема)
- [Spring WebFlux](spring-webflux-interview.md) — реактивный стек для GraphQL subscriptions
- [Spring Boot](spring-boot-interview.md) — auto-configuration, starter dependencies
- [Spring REST Clients](spring-rest-client-interview.md) — REST как альтернатива GraphQL
- [Spring Security](spring-security-interview.md) — интеграция безопасности с GraphQL
- [Spring Testing](spring-testing-interview.md) — GraphQlTester для тестирования
- [Spring Data JPA](spring-data-jpa-interview.md) — репозитории, используемые в resolvers
- [Micrometer](../../monitoring/micrometer-interview.md) — метрики graphql.* через Actuator
- [HTTP & REST](../../api/http-rest-interview.md) — REST-обзор для сравнения
- [OpenAPI/Swagger](../../api/openapi-swagger-interview.md) — документирование REST в противовес GraphQL introspection
