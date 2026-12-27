---
title: "Вопросы на собеседовании: Spring State Machine"
description: "Spring State Machine (FSM): конфигурация состояний и переходов, Guards, Actions, Extended State, persistence, UML-диаграммы"
tags:
  - interview
  - spring
  - spring-state-machine-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring State Machine"
  - "Spring State Machine interview"
  - "Spring FSM interview"
prerequisites:
  - "[[spring-state-machine]]"
next: []
updated: "2026-12-27"
---
# Вопросы на собеседовании: `Spring State Machine`

`Spring State Machine` — фреймворк для реализации конечных автоматов (FSM) на Spring. Подходит там, где у объекта есть строгий жизненный цикл: бизнес-процессы (workflow), жизненный цикл заказа, согласования (approval), переходы статуса платежа. На собеседовании всплывает в контексте stateful-систем — там, где важно явно описать «какие состояния и переходы допустимы».

Дата последнего обновления: 2026-12-27

## Полезные ссылки

### Официальная документация

- [Spring State Machine Docs](https://docs.spring.io/spring-statemachine/docs/current/reference/) — официальная документация
- [Baeldung: Spring State Machine](https://www.baeldung.com/spring-state-machine) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое State Machine и когда её применять?

**State Machine (конечный автомат, FSM)** описывает поведение объекта графом. В плоском графе активна одна вершина из конечного набора. Событие запускает переход, только если граф разрешает его из текущей вершины. Например, до оплаты у заказа нет перехода по команде отгрузки. Это правило задано в графе вместо разрозненных проверок `if (status == ...)`.

**Spring State Machine** — фреймворк, который реализует эту модель в Spring-приложениях: вы описываете состояния, события, переходы, условия и побочные эффекты в `@Configuration`, а фреймворк следит за корректностью переходов.

**Когда применять.** FSM окупается, когда у объекта есть жизненный цикл со строгими правилами:
- Объект проходит через чётко определённые состояния — например, заказ: `PENDING → CONFIRMED → SHIPPED → DELIVERED`, плюс ветка `→ CANCELLED`.
- Переход допустим не всегда: его надо проверять условием (**guard**, например «оплата подтверждена») и сопровождать побочным эффектом (**action**, например «зарезервировать товар»).
- Состояние нужно хранить между запросами и перезапусками приложения (**persistence**).
- Поведение системы зависит от текущего состояния — одно и то же событие должно обрабатываться по-разному.

**Когда не стоит.** Для простого enum-поля без условных переходов и побочных эффектов FSM — избыточная инфраструктура: пара строк с `switch`/`if` понятнее и дешевле в поддержке. State Machine оправдан там, где правил переходов много и они меняются.

**Статус проекта на декабрь 2026.** Линия 4.0.x стала последней открытой, а дальнейшие релизы Spring предназначены для клиентов Tanzu Spring. Открытый релиз [`4.0.2`](https://central.sonatype.com/artifact/org.springframework.statemachine/spring-statemachine-core/4.0.2) вышел 11 июня 2026 года. В июле GitHub перевёл репозиторий в архив. Для существующей системы это рабочая зависимость. В новом проекте сравните требования к поддержке и сложность графа с возможностями простого автомата на enum или движка процессов. [Релиз 4.0.2](https://github.com/spring-attic/spring-statemachine/releases/tag/v4.0.2), [объявление Spring](https://spring.io/blog/2025/04/21/spring-cloud-data-flow-commercial/)

## Q2. Как настроить базовую State Machine?

Конфигурация состоит из трёх шагов: подключить зависимость, описать состояния и события (обычно enum'ами) и задать граф переходов. Класс-конфигуратор расширяет `StateMachineConfigurerAdapter` и переопределяет два метода `configure(...)` — один для **состояний**, второй для **переходов**.

**1. Зависимость.**

```xml
<dependency>
    <groupId>org.springframework.statemachine</groupId>
    <artifactId>spring-statemachine-core</artifactId>
    <version>4.0.2</version>
</dependency>
```

**2. Состояния и события** — два enum'а: что может происходить с заказом и какие команды он принимает.

```java
enum OrderState { PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED }
enum OrderEvent { CONFIRM, SHIP, DELIVER, CANCEL }
```

**3. Конфигурация.** `@EnableStateMachine` создаёт один bean `StateMachine`. В первом `configure` объявляются начальное состояние (`initial`), полный набор состояний и конечные состояния через `end`. В 4.0.2 у одной машины или региона может быть несколько таких состояний. Здесь и `DELIVERED`, и `CANCELLED` завершают плоскую машину. Если объявить `CANCELLED` обычной вершиной без исходящих рёбер, она станет тупиком, но `isComplete()` в ней останется ложным. [Конфигуратор 4.0.2](https://github.com/spring-attic/spring-statemachine/blob/v4.0.2/spring-statemachine-core/src/main/java/org/springframework/statemachine/config/configurers/DefaultStateConfigurer.java#L137) Во втором `configure` каждый `withExternal()` описывает одно ребро графа: из какого состояния (`source`), в какое (`target`), по какому событию (`event`). Цепочки разделяются `.and()`.

```java
@Configuration
@EnableStateMachine
public class OrderStateMachineConfig
        extends StateMachineConfigurerAdapter<OrderState, OrderEvent> {

    @Override
    public void configure(StateMachineStateConfigurer<OrderState, OrderEvent> states)
            throws Exception {
        states.withStates()
            .initial(OrderState.PENDING)
            .states(EnumSet.allOf(OrderState.class))
            .end(OrderState.DELIVERED)
            .end(OrderState.CANCELLED);
    }

    @Override
    public void configure(StateMachineTransitionConfigurer<OrderState, OrderEvent> transitions)
            throws Exception {
        transitions
            .withExternal()
                .source(PENDING).target(CONFIRMED).event(CONFIRM)
                .and()
            .withExternal()
                .source(CONFIRMED).target(SHIPPED).event(SHIP)
                .and()
            .withExternal()
                .source(SHIPPED).target(DELIVERED).event(DELIVER)
                .and()
            .withExternal()
                .source(PENDING).target(CANCELLED).event(CANCEL)
                .and()
            .withExternal()
                .source(CONFIRMED).target(CANCELLED).event(CANCEL);
    }
}
```

## Q3. Как отправить событие и получить текущее состояние?

**Условие.** Машина стартует в `PENDING`. В ней настроен переход по `CONFIRM`. Как отправить сообщение, дождаться обработки и прочитать состояние?

```java
stateMachine.startReactively().block();

Message<OrderEvent> message = MessageBuilder.withPayload(OrderEvent.CONFIRM)
    .setHeader("orderId", "order-42")
    .build();
```

**Разбор.** Перед отправкой нужно дождаться запуска. Реактивный `sendEvent(Mono.just(message))` возвращает поток результатов по регионам. Обработка начинается при подписке. `ACCEPTED` означает приём события к обработке, `DENIED` означает отказ в приёме, а `DEFERRED` сообщает об откладывании. Приём сам по себе не подтверждает переход. Чтобы дождаться завершения обработки, нужно дождаться `complete()` каждого результата. Ошибка обработки может прийти через этот publisher. В 4.0.2 ошибка на этапе постановки в исполнитель также может преобразоваться в `DENIED`. Тип результата сам по себе не объясняет причину отказа (Q5, Q15).

```java
List<StateMachineEventResult<OrderState, OrderEvent>> results =
    stateMachine.sendEvent(Mono.just(message))
        .concatMap(result -> result.complete().thenReturn(result))
        .collectList()
        .block();

OrderState current = stateMachine.getState().getId();
```

Здесь `block()` используется на синхронной границе. В реактивном обработчике верните цепочку вызывающему коду и читайте состояние после завершения обработки.

## Q4. Что такое Guard и для чего он нужен?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Граф плоский, машина запущена.
> PENDING -- CONFIRM [paymentService.isVerified(orderId)] --> CONFIRMED
> Текущее состояние: PENDING. Входное событие: CONFIRM.
> Это единственное ребро по CONFIRM из PENDING. Событие нигде не откладывается.
> Для этого заказа isVerified(orderId) возвращает false.
> Сопоставьте результат приёма и состояние после завершения обработки.
> ```

**Разбор.** **Guard** задаёт булево условие перехода. Ребро можно выполнить, только если проверка вернула `true`. В этом примере машина остаётся в `PENDING`. В показанном графе 4.0.2 совпавший триггер даёт `ACCEPTED` при постановке события на обработку. Ложный guard блокирует смену состояния. Проверяйте состояние после `result.complete()`. [Исходник AbstractStateMachine 4.0.2](https://github.com/spring-attic/spring-statemachine/blob/v4.0.2/spring-statemachine-core/src/main/java/org/springframework/statemachine/support/AbstractStateMachine.java)

Назначение guard'а — не дать совершить недопустимый переход по бизнес-правилу. Граф переходов задаёт, *какие* переходы вообще возможны, а guard добавляет *условие*, при котором конкретный возможный переход разрешён прямо сейчас. Классический пример: переход `PENDING → CONFIRMED` существует в графе, но допустим только когда оплата подтверждена.

**Рекомендация:** guard должен только *проверять* и возвращать `true`/`false`, не меняя состояние системы. Побочные эффекты — задача action (Q5). Тяжёлую логику выносите в сервис, а в guard оставляйте делегирование (как `paymentService.isVerified(...)` ниже).

```java
@Bean
public Guard<OrderState, OrderEvent> paymentVerifiedGuard() {
    return context -> {
        String orderId = (String) context.getMessageHeader("orderId");
        return paymentService.isVerified(orderId);
    };
}

// Подключение в конфигурации
transitions
    .withExternal()
        .source(PENDING).target(CONFIRMED).event(CONFIRM)
        .guard(paymentVerifiedGuard())
        .and()
    ...
```

**Choice State** — это псевдосостояние «развилка»: машина попадает в него и тут же уходит дальше по тому переходу, чей guard сработал первым (`first` — если условие выполнено, иначе fallback-ветка `last`). Аналог `if/else` внутри графа: вместо двух отдельных переходов с инвертированными guard'ами вы получаете явную точку ветвления.

```java
// Условный переход с Choice State
states.withStates()
    .choice(OrderState.PAYMENT_CHECK);

transitions
    .withChoice()
        .source(PAYMENT_CHECK)
        .first(CONFIRMED, paymentVerifiedGuard())  // если оплата прошла
        .last(CANCELLED);                           // иначе — отмена
```

## Q5. Что такое Action в State Machine?

**Action** — это побочный эффект, который State Machine выполняет в привязке к переходу или к состоянию: отправить письмо, зарезервировать товар, записать метку времени. Если guard отвечает на вопрос «*можно* ли перейти?», то action отвечает на «*что сделать*, когда переход происходит».

В конфигурации можно привязать действия к разным фазам:
- **Transition action** — при выполнении конкретного перехода (привязывается через `.action(...)` к ребру).
- **Entry action** выполняется при входе в состояние. Его передают после имени вершины в `.state(state, entryAction, exitAction)`.
- **Exit action** выполняется при выходе из состояния. Его передают после entry action в `.state(state, entryAction, exitAction)`.
- **State do action** задаётся через `.stateDo(...)`, запускается после входа и при стандартной политике отмены может прерываться при выходе. [Действия состояний в 4.0.2](https://docs.spring.io/spring-statemachine/docs/4.0.x/reference/#state-actions)

Внутри action доступен `context`: оттуда берут заголовки сообщения (`getMessageHeader`) и пишут данные в **Extended State** (`getExtendedState()`, см. Q6) — например, `confirmedAt`, чтобы передать значение последующим шагам.

Action обычно делегирует работу сервисам. Следующий фрагмент показывает опасную прямую отправку письма. Если действие уже отправило письмо, а резерв завершился исключением, адресат увидит письмо даже при сохранении `PENDING`. В 4.0.2 действия ребра выполняются до смены состояния, а несколько действий обрабатываются через `flatMap`, поэтому их запись в конфигурации не гарантирует последовательное завершение. [Исполнение действий ребра](https://github.com/spring-attic/spring-statemachine/blob/v4.0.2/spring-statemachine-core/src/main/java/org/springframework/statemachine/transition/AbstractTransition.java#L170)

```java
@Bean
public Action<OrderState, OrderEvent> sendConfirmationEmail() {
    return context -> {
        String orderId = (String) context.getMessageHeader("orderId");
        emailService.sendConfirmation(orderId);
        // Сохранение данных в extended state
        context.getExtendedState().getVariables().put("confirmedAt", LocalDateTime.now());
    };
}

@Bean
public Action<OrderState, OrderEvent> updateInventory() {
    return context -> {
        String orderId = (String) context.getMessageHeader("orderId");
        inventoryService.reserveItems(orderId);
    };
}
```

```java
// Подключение action в конфигурации
transitions
    .withExternal()
        .source(PENDING).target(CONFIRMED).event(CONFIRM)
        .guard(paymentVerifiedGuard())
        .action(sendConfirmationEmail())  // при переходе
        .action(updateInventory());

// Entry/Exit actions — выполняются при входе/выходе из состояния
states.withStates()
    .state(SHIPPED, dispatchShipmentNotification(), null);
    //           entry action ↑                  ↑ exit action
```

В проверке на 4.0.2 действие письма успело выполниться, резерв выбросил исключение, отправка события вернула `DENIED`, а состояние осталось `PENDING`. Для диагностики исключения на самом ребре можно передать отдельный error action в `.action(action, errorAction)` и прочитать `StateContext.getException()`.

Если письмо обещает подтверждённый заказ, сохраните доменное изменение и намерение отправить письмо в одной локальной транзакции с outbox. Отправитель читает зафиксированную запись после коммита. Если резерв находится во внешнем сервисе, для него отдельно нужна идемпотентность или компенсация. Фаза action сама этих гарантий не даёт (Q13, Q15).

## Q6. Что такое Extended State?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Два экземпляра для разных заказов.
> Для первого заказа счётчик попыток уже равен 3.
> При следующем событии guard должен проверить этот счётчик.
> Новое сообщение не несёт retryCount. Второй заказ ведёт свой счётчик.
> ```

**Extended State** — это key-value хранилище (`Map<Object, Object>`), которое живёт внутри машины и переживает переходы. Оно решает проблему: состояние (enum) описывает *где* находится объект, но не хранит *данные*, накопленные по дороге — `retryCount`, `paymentId`, `confirmedAt`. Держать всё это в самих состояниях невозможно (иначе их станет бесконечно много), поэтому переменные кладут в Extended State.

**Зачем именно оно, а не заголовки сообщения:** заголовки живут только в рамках одного события и теряются после обработки. Extended State сохраняется на всё время жизни машины и доступен любому action и guard — это естественный «общий контекст» автомата. Запись делают в action (`put`), чтение — в guard или следующем action (`get`).

```java
// Запись в Extended State после третьей попытки
context.getExtendedState().getVariables().put("retryCount", 3);
context.getExtendedState().getVariables().put("paymentId", "PAY-123");

// Чтение в guard
public Guard<OrderState, OrderEvent> maxRetriesGuard() {
    return context -> {
        Integer retries = context.getExtendedState().get("retryCount", Integer.class);
        return retries != null && retries < 3;
    };
}
```

Для нового заказа запишите `retryCount = 0` при инициализации. В примере показано значение после третьей попытки. При отсутствующем счётчике guard тоже закрывает переход, пока приложение не восстановит или не инициализирует данные.

Чтобы сохранить Extended State между экземплярами машины, включите его в снимок `StateMachineContext` и сохраните вместе с вершиной (Q7).

## Q7. Как сохранять состояние State Machine (persistence)?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Плоский граф заказа, один регион.
> После CONFIRM заказ 42 дошёл до CONFIRMED, paymentId равен PAY-123.
> Процесс перезапустился. По SHIP обработка должна продолжиться
> из CONFIRMED и по-прежнему получить PAY-123 для того же заказа.
> Отложенных событий в этом графе нет.
> ```

Машина в памяти живёт только до перезапуска приложения, а заказ обрабатывается днями и в нескольких HTTP-запросах. Поэтому для долгоживущих процессов состояние выгружают в БД и восстанавливают на каждый запрос. Абстракция для этого — `StateMachinePersist<S, E, ContextKey>`: `write(...)` сохраняет снимок, `read(...)` возвращает его.

Цикл обработки одного события выглядит так:
1. Создать машину для `orderId` через `StateMachineFactory` с отключённым автозапуском (Q8).
2. Прочитать сохранённый `StateMachineContext` из хранилища и восстановить его через `resetStateMachineReactively(ctx)` до старта. Снимок задаёт вершину и переменные.
3. Запустить машину, отправить событие и дождаться `complete()` (Q3).
4. Если событие принято и обработка завершилась без ошибки, записать новый снимок. В любом случае остановить экземпляр.

Порядок аргументов `DefaultStateMachineContext` важен. Третий параметр сигнатуры `(state, event, eventHeaders, extendedState)` принимает заголовки `Map<String, Object>`. Карта переменных `Map<Object, Object>` напрямую туда не подходит. Если адаптировать её тип и передать как заголовки, переменные всё равно не восстановятся через Extended State. Четвёртый параметр принимает `ExtendedState`. Для снимка ниже копируем карту со скалярными значениями в отдельный объект.

Один способ хранить снимок в БД показан схематично. JPA-сущность содержит `orderId`, вершину и сериализованную карту с согласованными типами значений. Конвертер и адаптер `StateMachinePersist` зависят от хранилища. В примере с `Map<String, Object>` адаптер допускает только строковые ключи.

```java
// JPA Entity для сохранения состояния
@Entity
public class OrderStateMachineContext {
    @Id
    private String orderId;

    @Enumerated(EnumType.STRING)
    private OrderState state;

    @Convert(converter = ExtendedStateConverter.class)
    private Map<String, Object> extendedState;
}
```

```java
@Service
@RequiredArgsConstructor
public class PersistableOrderFsmService {
    private final StateMachinePersist<OrderState, OrderEvent, String> persist;
    private final StateMachineFactory<OrderState, OrderEvent> factory;

    public boolean processEvent(String orderId, OrderEvent event) throws Exception {
        var sm = factory.getStateMachine(orderId);
        try {
            var saved = persist.read(orderId);
            if (saved != null) {
                sm.getStateMachineAccessor().withRegion()
                    .resetStateMachineReactively(saved).block();
            }

            sm.startReactively().block();
            var message = MessageBuilder.withPayload(event)
                .setHeader("orderId", orderId)
                .build();
            var result = sm.sendEvent(Mono.just(message))
                .concatMap(r -> r.complete().thenReturn(r))
                .single()
                .block();

            if (result.getResultType() != StateMachineEventResult.ResultType.ACCEPTED) {
                return false;
            }

            var variables = new HashMap<>(sm.getExtendedState().getVariables());
            persist.write(new DefaultStateMachineContext<>(
                sm.getState().getId(), null, null, new DefaultExtendedState(variables)
            ), orderId);
            return true;
        } finally {
            sm.stopReactively().block();
        }
    }
}
```

Это синхронная граница для плоской машины с одним результатом на сообщение. `true` означает приём и успешную запись снимка. Guard всё ещё может оставить машину в прежней вершине. `false` означает `DENIED` или `DEFERRED`. Сценарий предполагает отсутствие отложенных событий, поскольку временный экземпляр останавливается и его очередь не сохраняется. Ошибки чтения и записи идут вызывающему коду через `throws Exception`, ошибка обработки может прийти через `complete()` или проявиться как `DENIED` при ошибке постановки в исполнитель. Поэтому `false` не объясняет причину. Конкурирующие записи требуют проверки версии и согласования побочных эффектов с коммитом (Q15).

Например, после `CONFIRM` снимок содержит `CONFIRMED` и `paymentId=PAY-123`. Следующий экземпляр восстанавливает оба значения перед обработкой `SHIP`. Для иерархий с регионами и историей сохраняйте дочерние контексты и данные истории. Пара из верхней вершины и карты переменных такой граф полностью не восстановит. [Persist и восстановление контекста в 4.0.2](https://docs.spring.io/spring-statemachine/docs/4.0.x/reference/#sm-persist)

## Q8. Что такое StateMachineFactory и когда его использовать?

**StateMachineFactory** — фабрика, которая по запросу создаёт **новый независимый экземпляр** машины (`factory.getStateMachine(id)`). Включается аннотацией `@EnableStateMachineFactory` вместо `@EnableStateMachine`.

Зачем это нужно. `@EnableStateMachine` даёт **один singleton** `StateMachine` на всё приложение. Это нормально, если автомат один (например, конфигуратор UI-визарда). Но когда у каждого заказа свой жизненный цикл, singleton не подходит: машина хранит *текущее* состояние внутри себя, и два заказа, шарящие один экземпляр, будут затирать состояние друг друга, да и параллельные запросы (один экземпляр не thread-safe) дадут гонки.

**Правило:** один бизнес-объект — одна машина. Для каждого `orderId` берёте у фабрики отдельный экземпляр, восстанавливаете его состояние из БД (Q7), обрабатываете событие, сохраняете обратно. Часто фабрику настраивают с `autoStartup(false)`, чтобы стартовать машину вручную уже после загрузки состояния.

```java
@Configuration
@EnableStateMachineFactory
public class OrderStateMachineConfig
        extends StateMachineConfigurerAdapter<OrderState, OrderEvent> {
    // конфигурация аналогична @EnableStateMachine

    @Override
    public void configure(StateMachineConfigurationConfigurer<OrderState, OrderEvent> config)
            throws Exception {
        config.withConfiguration()
            .autoStartup(false);
    }
}
```

```java
// Создание машины для конкретного заказа
StateMachine<OrderState, OrderEvent> sm = factory.getStateMachine(orderId.toString());
sm.startReactively().block();
```

Прямые вызовы `factory.getStateMachine(orderId)` в 4.0.2 создают свежие экземпляры даже для одного ID. `DefaultStateMachineService.acquireStateMachine(id)` может переиспользовать экземпляр до освобождения и поднимать его из хранилища при создании, если задан `StateMachinePersist`. Один экземпляр на заказ или на запрос решает задачу изоляции памяти. Конкурирующие команды требуют отдельного контроля версии или сериализации (Q15). [DefaultStateMachineService 4.0.2](https://github.com/spring-attic/spring-statemachine/blob/v4.0.2/spring-statemachine-core/src/main/java/org/springframework/statemachine/service/DefaultStateMachineService.java#L78)

## Q9. Как реализовать иерархические состояния?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Активен PROCESSING / PAYMENT_PENDING.
> Второе подсостояние PROCESSING: PAYMENT_CONFIRMED.
> Переход родителя: PROCESSING -- CANCEL --> CANCELLED, без guard.
> У активного потомка нет перехода по CANCEL, и он не откладывает CANCEL.
> Вход: CANCEL. Что сделает уже настроенная машина?
> ```

**Разбор.** **Иерархические (вложенные) состояния** — это состояние-контейнер с собственными подсостояниями внутри. Их используют, чтобы вынести общее поведение группы подсостояний на уровень родителя и не дублировать переходы.

Как устроено: объявляете родительское состояние (`PROCESSING`), а затем во втором `withStates()` через `.parent(PROCESSING)` описываете его внутренний автомат — со своим `initial` и `end`. Внешняя машина «видит» `PROCESSING` как одно состояние, но внутри него идёт собственная под-жизнь (`PAYMENT_PENDING → PAYMENT_CONFIRMED`).

```java
states.withStates()
    .initial(PENDING)
    .state(PROCESSING)
    .end(CANCELLED)
    .and()
    .withStates()
        .parent(PROCESSING)
        .initial(PAYMENT_PENDING)
        .state(PAYMENT_CONFIRMED)
        .end(PAYMENT_FAILED);

transitions
    .withExternal()
        .source(PENDING).target(PROCESSING).event(START)
        .and()
    .withExternal()
        .source(PAYMENT_PENDING).target(PAYMENT_CONFIRMED).event(PAYMENT_OK)
        .and()
    .withExternal()
        .source(PAYMENT_PENDING).target(PAYMENT_FAILED).event(PAYMENT_ERROR)
        .and()
    .withExternal()
        .source(PROCESSING).target(CANCELLED).event(CANCEL);
```

Пошлите `START`, дождитесь завершения и проверьте, что активен `PAYMENT_PENDING`. Затем `CANCEL` выводит машину из `PROCESSING` в `CANCELLED`. Одного ребра на родителе достаточно для потомков без собственной обработки. Если потомок объявит `defer(CANCEL)`, тот же вход может остаться в очереди вместо немедленного выхода. [Вложенные состояния и отложенные события](https://docs.spring.io/spring-statemachine/docs/4.0.x/reference/#sm-deferevents)

## Q10. Что такое regions (параллельные регионы)?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Активен PROCESSING с двумя регионами.
> PAYMENT: активен конечный PAY_DONE.
> INVENTORY: активен INV_PENDING, обычная вершина.
> INVENTORY: INV_PENDING -- INVENTORY_OK --> INV_DONE (конечный).
> Join настроен от составного PROCESSING к JOIN_STATE.
> Сравните состояния до INVENTORY_OK и после завершения его обработки.
> ```

**Разбор.** **Regions** — несколько независимых подавтоматов, активных одновременно внутри одного составного состояния. Если иерархия (Q9) — это «в один момент времени мы в одном из подсостояний», то регионы — «мы одновременно в нескольких ветках сразу». Это способ смоделировать параллельные подпроцессы одного объекта.

Пример: внутри `PROCESSING` заказ одновременно проходит оплату (регион `PAYMENT`) и резервирование товара (регион `INVENTORY`) — это два самостоятельных автомата.

Управляют параллелизмом два псевдосостояния:
- **fork** — расщепляет один поток на несколько регионов (активирует несколько регионов).
- **join** — синхронизирует: переход за `join` срабатывает только когда **все** регионы дошли до своих финальных состояний (`PAY_DONE` и `INV_DONE`).

```java
states.withStates()
    .initial(PENDING)
    .state(PROCESSING)
    .state(CONFIRMED)
    .fork(FORK_STATE)
    .join(JOIN_STATE)
    .and()
    .withStates()
        .parent(PROCESSING).region("PAYMENT")
        .initial(PAY_PENDING).end(PAY_DONE)
    .and()
    .withStates()
        .parent(PROCESSING).region("INVENTORY")
        .initial(INV_PENDING).end(INV_DONE);

transitions
    .withExternal().source(PENDING).target(FORK_STATE).event(START).and()
    .withExternal().source(PAY_PENDING).target(PAY_DONE).event(PAYMENT_OK).and()
    .withExternal().source(INV_PENDING).target(INV_DONE).event(INVENTORY_OK).and()
    .withFork().source(FORK_STATE).target(PROCESSING).and()
    .withJoin().source(PROCESSING).target(JOIN_STATE).and()
    .withExternal().source(JOIN_STATE).target(CONFIRMED);
```

В этом примере `START` приводит к fork, который активирует оба региона в их начальных вершинах. После `PAYMENT_OK` активны `PAY_DONE` и `INV_PENDING`, поэтому join ждёт. После `INVENTORY_OK` второй регион достигает `INV_DONE`, и машина автоматически проходит через `JOIN_STATE` в `CONFIRMED`. Для join от составного состояния достаточно одного объявленного финала в каждом регионе. Если в альтернативной ветке `INV_FAILED` объявлен обычной вершиной, достижение этой вершины join не открывает. Если объявить его вторым финалом, составной источник сможет завершиться и по нему. Для бизнес-правила «только успешные финалы» задайте в join конкретные успешные вершины обоих регионов или разведите успешный и аварийный выходы. [Сборка составного источника в 4.0.2](https://github.com/spring-attic/spring-statemachine/blob/v4.0.2/spring-statemachine-core/src/main/java/org/springframework/statemachine/config/AbstractStateMachineFactory.java#L788)

## Q11. Как добавить StateMachineListener?

**Условие.** Нужно наблюдать смену состояний, отказы в приёме событий и ошибки. Как реализовать и подключить наблюдатель?

```java
@Configuration
@EnableStateMachine
class OrderConfig extends StateMachineConfigurerAdapter<OrderState, OrderEvent> {
    // Граф переходов задан в конфигурации.
}
```

**Разбор.** `StateMachineListener` — единая точка наблюдения за жизнью машины: переходы, ошибки, отклонённые события. Удобно расширять `StateMachineListenerAdapter` и переопределять только нужные методы. Типичные применения — логирование и метрики переходов, алертинг на ошибки и, что особенно важно, отлов **отклонённых событий**.

Ключевые колбэки:
- `stateChanged(from, to)` сообщает о смене состояния. На старте `from` может быть `null`. Принятый internal-переход способен выполнить action без смены вершины.
- `eventNotAccepted(event)` сообщает об отказе, например при отсутствии подходящего триггера. На стороне отправителя отказ также виден как `DENIED` (см. Q15).
- `stateMachineError(sm, e)` уведомляет об ошибке машины. Ошибку отдельной отправки также проверяйте через реактивную цепочку и `complete()`.

Listener наблюдает уведомления. Monitor предназначен для измерения длительности переходов и действий, а interceptor подключается к обработке и может влиять на неё.

```java
@Component
@Slf4j
public class OrderStateMachineListener extends StateMachineListenerAdapter<OrderState, OrderEvent> {

    @Override
    public void stateChanged(State<OrderState, OrderEvent> from,
                             State<OrderState, OrderEvent> to) {
        log.info("State changed: {} → {}", from == null ? null : from.getId(), to.getId());
    }

    @Override
    public void eventNotAccepted(Message<OrderEvent> event) {
        log.warn("Event not accepted: {}", event.getPayload());
    }

    @Override
    public void stateMachineError(StateMachine<OrderState, OrderEvent> sm, Exception e) {
        log.error("State machine error", e);
        // алертинг, метрики
    }
}

// Регистрация listener в конфигурации
@Override
public void configure(StateMachineConfigurationConfigurer<OrderState, OrderEvent> config)
        throws Exception {
    config.withConfiguration()
        .listener(orderStateMachineListener);
}
```

## Q12. Как тестировать Spring State Machine?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Две независимо запущенные плоские машины.
> Обе стартуют в PENDING. PENDING -- CONFIRM --> CONFIRMED без guard.
> В PENDING нет триггера SHIP. Ни одно из событий не откладывается.
> Машине 1 отправляют только CONFIRM. Машине 2 отправляют только SHIP.
> Что проверить у каждой после завершения обработки?
> ```

**Разбор.** С тестовой конфигурацией `@EnableStateMachineFactory` получите новый экземпляр в каждом тесте. Отправьте сообщение и дождитесь завершения результата, как в Q3. Проверяйте приём события и фактическое состояние отдельно. Метод ниже получает фабрику из тестового контекста и создаёт свой экземпляр для каждой проверки.

```java
void checkEvent(OrderEvent event, StateMachineEventResult.ResultType expectedResult,
                OrderState expectedState) {
    var machine = factory.getStateMachine(UUID.randomUUID().toString());
    try {
        machine.startReactively().block();
        assertThat(machine.getState().getId()).isEqualTo(PENDING);
        var message = MessageBuilder.withPayload(event).build();
        var result = machine.sendEvent(Mono.just(message))
            .concatMap(r -> r.complete().thenReturn(r))
            .single()
            .block();
        assertThat(result.getResultType()).isEqualTo(expectedResult);
        assertThat(machine.getState().getId()).isEqualTo(expectedState);
    } finally {
        machine.stopReactively().block();
    }
}
```

Для `CONFIRM` из `PENDING` ожидаются `ACCEPTED` и `CONFIRMED`. Для `SHIP` из свежего `PENDING` ожидаются `DENIED` и `PENDING`. В тестовом графе Q2 для `CONFIRM` нет guard.

## Q13. State Machine vs Saga Pattern — когда что применять?

Главное различие — **масштаб границы**. State Machine управляет жизненным циклом **одного объекта внутри одного сервиса**: переходы локальны, состояние хранится тут же, целостность обеспечивает обычная ACID-транзакция. Saga координирует **многошаговый процесс между несколькими сервисами**: единой транзакции нет, согласованность — eventual, а откат делается не rollback'ом, а компенсирующими действиями (например, «отменить резерв», «вернуть платёж»).

State Machine описывает допустимые переходы графа. В этом примере она ведёт жизненный цикл заказа внутри одного сервиса, где можно явно задать локальную ACID-транзакцию для бизнес-записей. Saga координирует несколько локальных транзакций разных сервисов. Если резерв уже зафиксирован как `RESERVED`, а следующий шаг не прошёл, отдельная операция переводит резерв в `RELEASED`. Она тоже требует обработки повторов и ошибок. До её завершения сервисы могут наблюдать разные стадии процесса.

| Критерий | State Machine | Saga Pattern |
|----------|--------------|--------------|
| Область применения | Один объект | Распределённая транзакция |
| Состояние | Локальное (в памяти/БД) | Распределённое (через события) |
| Восстановление при сбое | Rollback локальных записей до коммита, если они входят в одну транзакцию | Новая компенсирующая транзакция для уже зафиксированного шага |
| Сложность | Низкая–средняя | Средняя–высокая |
| Транзакционная граница | Задаёт приложение | Отдельная локальная транзакция на шаг |

Guard решает, разрешено ли ребро. Exit action выполняет работу при выходе. Уже зафиксированную запись или отправленное письмо сами эти механизмы не отменяют. [Локальные транзакции и компенсации Saga](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/saga-patterns.html)

**State Machine** — для локальных объектов с конечным набором состояний (заказ, документ).
**Saga** — для многошаговых распределённых бизнес-процессов между несколькими сервисами.

## Q14. Как использовать @WithStateMachine для декларативной обработки событий?

> [!quiz-input]
> ```text
> Spring State Machine 4.0.2. Spring-контекст, bean машины stateMachine.
> PENDING -- CONFIRM --> CONFIRMED -- SHIP --> SHIPPED
> Нужны отдельные обработчики перехода в CONFIRMED, входа в SHIPPED
> и выхода из PENDING. При подтверждении orderId=42 приходит только
> в заголовке текущего сообщения CONFIRM, в переменных машины его нет.
> ```

**Разбор.** `@WithStateMachine` — аннотация на bean'е, которая позволяет вешать обработчики прямо на методы, без ручной регистрации Action-бинов в графе переходов. Метод помечается аннотацией момента жизненного цикла, и Spring сам вызывает его в нужный момент:
- `@OnTransition(target = "...")` — при переходе в указанное состояние (можно задавать и `source`).
- `@OnStateEntry(target = "...")` / `@OnStateExit(source = "...")` — при входе в состояние / выходе из него.

По умолчанию обработчик связывается с bean `stateMachine`. Для другого имени укажите `@WithStateMachine(name = "...")`. Параметр `@EventHeaders Map<String, Object>` получает заголовки сообщения. Параметр `ExtendedState` даёт доступ к переменным машины (Q6).

**Когда удобно:** обработка событий читается рядом с доменной логикой, а не растворена в конфигурации. **Компромисс:** связь «состояние → метод» задаётся строковыми именами в аннотациях, поэтому такой код хрупче к опечаткам и переименованиям, чем явная привязка action к переходу через `.action(...)`.

```java
@WithStateMachine
@Slf4j
public class OrderEventHandler {

    @OnTransition(target = "CONFIRMED")
    public void onOrderConfirmed(
            @EventHeaders Map<String, Object> headers) {
        String orderId = (String) headers.get("orderId");
        log.info("Order confirmed: {}", orderId);
    }

    @OnStateEntry(target = "SHIPPED")
    public void onOrderShipped(ExtendedState state) {
        state.getVariables().put("shippedAt", LocalDateTime.now());
    }

    @OnStateExit(source = "PENDING")
    public void onPendingExit() {
        log.info("Order leaving PENDING state");
    }
}
```

При `CONFIRM` с заголовком `orderId=42` метод `onOrderConfirmed` читает `42`, а `onPendingExit` отмечает выход из `PENDING`. При следующем `SHIP` метод `onOrderShipped` ставит `shippedAt` в Extended State. Фильтр `source = "CONFIRMED"` для `@OnTransition` выбрал бы второй переход, исходящий из `CONFIRMED`. [Интеграция со Spring-контекстом в 4.0.2](https://docs.spring.io/spring-statemachine/docs/4.0.x/reference/#sm-context)

## Q15. Какие типичные ошибки при работе со Spring State Machine?

Большинство граблей сводятся к тому, что машина — это объект с *изменяемым внутренним состоянием*, и про это забывают.

1. **Один singleton-экземпляр на несколько объектов.** Заказы начинают делить одну машину и затирать состояние друг друга. Решение — `StateMachineFactory` вместо `@EnableStateMachine`: по экземпляру на сущность (Q8).

2. **Гонки при восстановлении и записи.** Даже две отдельные машины могут прочитать `CONFIRMED/v7`. Одна обработает `SHIP`, другая `CANCEL`. При записи с условием `version = 7` выиграет только одна команда. Если она фиксирует доменное изменение и outbox в общей транзакции, у проигравшей команды не будет записи на отправку письма. Обработайте конфликт повторным чтением и проверкой допустимости команды или верните конфликт вызывающему коду (Q7).

3. **Бизнес-логика прямо в конфигурации.** Когда Actions и Guards содержат логику внутри, её невозможно протестировать отдельно, а конфигурация распухает. Они должны лишь делегировать в сервисы.

4. **Смешение приёма, перехода и ошибки.** `DENIED` означает отказ в приёме, например при отсутствии триггера. `ACCEPTED` с ложным guard из Q4 оставляет вершину прежней. Проверяйте ошибки реактивной цепочки и `complete()`. Для исключений действий добавьте обработку на ребре, поскольку часть ошибок в 4.0.2 преобразуется в `DENIED` (Q5).

5. **Обычный тупик вместо `end()`.** Если у работающей машины нет подходящего триггера, она отклоняет команду. В обычной вершине без исходящих рёбер `isComplete()` остаётся ложным. Если бизнес-процесс должен завершать машину в этой вершине, явно пометьте её через `end()` (Q2).

## See also

- [Spring Events](spring-events-interview.md) — ApplicationEvents, альтернатива для простых случаев
- [Spring Integration](spring-integration-interview.md) — EIP, роутинг как альтернативный подход
- [Saga Pattern](../../architecture/saga-pattern-interview.md) — распределённые транзакции, использование state machines
- [CQRS & Event Sourcing](../../architecture/cqrs-event-sourcing-interview.md) — event-driven архитектура для сложных workflow
- [Domain-Driven Design](../../architecture/ddd-interview.md) — aggregate root как контекст state machine
- [Spring Framework](spring-framework-interview.md) — основа Spring Boot
- [Spring @Transactional](spring-transaction-interview.md) — транзакции при переходах
- [Spring Modulith](spring-modulith-interview.md) — модульный подход к workflow
- [Spring Batch](spring-batch-interview.md) — batch jobs с state-driven пошаговой обработкой
- [Microservices](../../architecture/microservices-interview.md) — state machines в межсервисной координации
