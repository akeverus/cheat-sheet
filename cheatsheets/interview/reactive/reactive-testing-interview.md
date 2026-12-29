---
title: "Вопросы на собеседовании: Тестирование реактивного кода"
description: "Тестирование реактивного кода: StepVerifier, TestPublisher, виртуальное время, WebTestClient, тестирование backpressure"
tags:
  - interview
  - reactive
  - reactive-testing-interview
  - testing
  - stepverifier
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Тестирование реактивного кода"
  - "Reactive Testing interview"
  - "StepVerifier interview"
prerequisites: []
next: []
updated: "2026-12-15"
---
# Вопросы на собеседовании: Тестирование реактивного кода

Разберём, как проверить последовательность сигналов, управлять спросом и временем, отличить ошибку приложения от зависания теста и проверить потоковый HTTP-ответ.

## Полезные ссылки

### Официальная документация

- [Reactor Test](https://projectreactor.io/docs/core/release/reference/testing.html)
- [StepVerifier](https://projectreactor.io/docs/test/release/api/reactor/test/StepVerifier.html)
- [TestPublisher](https://projectreactor.io/docs/test/release/api/reactor/test/publisher/TestPublisher.html)
- [WebTestClient](https://docs.spring.io/spring-framework/reference/testing/webtestclient.html)
- [Тестовые срезы Spring Boot](https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html)
- [Транзакции Spring TestContext](https://docs.spring.io/spring-framework/reference/testing/testcontext-framework/tx.html)
- [TransactionalOperator](https://docs.spring.io/spring-framework/reference/data-access/transaction/programmatic.html)

### Статьи

- [Testing Reactive Streams with StepVerifier and TestPublisher](https://www.baeldung.com/reactive-streams-step-verifier-test-publisher) – Baeldung
- [Guide to WebTestClient](https://www.baeldung.com/spring-5-webclient) – тестирование HTTP

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**StepVerifier – основы**
- [Q1. Что такое StepVerifier и как он работает?](#q1-что-такое-stepverifier-и-как-он-работает)
- [Q2. Как проверить элементы Flux через StepVerifier?](#q2-как-проверить-элементы-flux-через-stepverifier)
- [Q3. Как проверить, что Mono завершился ошибкой?](#q3-как-проверить-что-mono-завершился-ошибкой)
- [Q4. Как проверить, что поток пустой (empty)?](#q4-как-проверить-что-поток-пустой-empty)
- [Q5. Что делает verifyComplete() vs verify()?](#q5-что-делает-verifycomplete-vs-verify)

**StepVerifier – продвинутые сценарии**
- [Q6. Как проверить элементы с помощью expectNextMatches?](#q6-как-проверить-элементы-с-помощью-expectnextmatches)
- [Q7. Как проверить N элементов через expectNextCount?](#q7-как-проверить-n-элементов-через-expectnextcount)
- [Q8. Как использовать assertNext для сложных проверок?](#q8-как-использовать-assertnext-для-сложных-проверок)
- [Q9. Как тестировать сигналы с помощью recordWith?](#q9-как-тестировать-сигналы-с-помощью-recordwith)
- [Q10. Как тестировать Hot publishers через StepVerifier?](#q10-как-тестировать-hot-publishers-через-stepverifier)

**Виртуальное время**
- [Q11. Что такое виртуальное время (Virtual Time) и зачем оно нужно?](#q11-что-такое-виртуальное-время-virtual-time-и-зачем-оно-нужно)
- [Q12. Как использовать StepVerifier.withVirtualTime?](#q12-как-использовать-stepverifierwithvirtualtime)
- [Q13. Как тестировать delayElements и interval?](#q13-как-тестировать-delayelements-и-interval)
- [Q14. Как тестировать timeout с виртуальным временем?](#q14-как-тестировать-timeout-с-виртуальным-временем)

**TestPublisher**
- [Q15. Что такое TestPublisher и когда его использовать?](#q15-что-такое-testpublisher-и-когда-его-использовать)
- [Q16. Как эмитировать элементы и ошибки через TestPublisher?](#q16-как-эмитировать-элементы-и-ошибки-через-testpublisher)
- [Q17. Как тестировать backpressure через TestPublisher?](#q17-как-тестировать-backpressure-через-testpublisher)
- [Q18. Как создать TestPublisher без соблюдения спецификации Reactive Streams?](#q18-как-создать-testpublisher-без-соблюдения-спецификации-reactive-streams)

**WebTestClient**
- [Q19. Что такое WebTestClient?](#q19-что-такое-webtestclient)
- [Q20. Как настроить WebTestClient для тестирования WebFlux-контроллера?](#q20-как-настроить-webtestclient-для-тестирования-webflux-контроллера)
- [Q21. Как проверить тело ответа через WebTestClient?](#q21-как-проверить-тело-ответа-через-webtestclient)
- [Q22. Как тестировать SSE через WebTestClient?](#q22-как-тестировать-sse-через-webtestclient)

**Тестирование backpressure**
- [Q23. Как проверить, что publisher соблюдает backpressure?](#q23-как-проверить-что-publisher-соблюдает-backpressure)
- [Q24. Как тестировать onBackpressureDrop через StepVerifier?](#q24-как-тестировать-onbackpressuredrop-через-stepverifier)

**Распространённые ошибки**
- [Q25. Чем отличаются вызовы block() в JUnit и внутри map на Schedulers.parallel()?](#q25-почему-нельзя-вызывать-block-в-тестах-spring-webflux)
- [Q26. Что произойдёт, если не вызвать verify() / verifyComplete()?](#q26-что-произойдёт-если-не-вызвать-verify--verifycomplete)
- [Q27. Как тестировать реактивные методы с @Transactional?](#q27-как-тестировать-реактивные-методы-с-transactional)
- [Q28. Как правильно замокать реактивные зависимости через Mockito?](#q28-как-правильно-замокать-реактивные-зависимости-через-mockito)

---

## Q1. Что такое StepVerifier и как он работает?

`StepVerifier` из `reactor-test` описывает сценарий для `Publisher`. Проверять можно значения и их порядок, успешное завершение, ошибку, отмену и время сигналов.

```java
Mono<String> greeting = Mono.just("Привет");
```

`StepVerifier.create(greeting)` создаёт сценарий. Шаг `expectNext("Привет")` описывает первый элемент. Вызов `verifyComplete()` запускает проверку и ждёт завершения. Несовпадение приводит к `AssertionError`.

В примерах используется Reactor 3.9.0. Добавляйте `reactor-test` в тестовые зависимости той же версии, что и `reactor-core`. В примерах с `verify(limit)` переменная `limit` равна `Duration.ofSeconds(2)`. Это предел ожидания по реальным часам после запуска подписки. Если сама подписка, фабрика источника или задача из `then` блокируется синхронно, `verify(limit)` её не прервёт.

## Q2. Как проверить элементы Flux через StepVerifier?

`expectNext` сравнивает очередные значения по порядку. Перечислить несколько значений можно одним вызовом. Преобразования применяйте к самому источнику.

```java
Flux<String> words = Flux.just("a", "b", "c").map(String::toUpperCase);
```

Для этой цепочки подойдёт `StepVerifier.create(words).expectNext("A", "B", "C").verifyComplete()`. При перестановке B и C тест упадёт. Отдельное ожидание завершения обнаружит и четвёртое значение.

## Q3. Как проверить, что Mono завершился ошибкой?

`Mono` может вернуть управление вызывающему коду и сообщить об ошибке только при подписке. Проверяйте сигнал `onError`.

```java
Mono<String> result = Mono.error(new IllegalStateException("closed"));
// Важны и тип, и точное сообщение.
```

```java
StepVerifier.create(result)
    .expectErrorMatches(e -> e instanceof IllegalStateException
        && "closed".equals(e.getMessage()))
    .verify(limit);
```

`verifyError(IllegalStateException.class)` проверяет тип с учётом подтипов. `expectErrorMessage("closed").verify()` проверяет только сообщение. Для нескольких отдельных утверждений используйте `expectErrorSatisfies` с JUnit или AssertJ. Если метод бросает исключение ещё до возврата `Mono`, проверяйте сам вызов отдельно.

## Q4. Как проверить, что поток пустой (empty)?

Пустой результат означает `onComplete` без `onNext`. Ожидание завершения сразу после подписки обнаружит как неожиданное значение, так и ошибку.

```java
Mono<String> empty = Mono.empty();
Mono<String> fallback = empty.switchIfEmpty(Mono.just("запасной"));
```

```java
StepVerifier.create(empty).expectComplete().verify(limit);
StepVerifier.create(fallback).expectNext("запасной").verifyComplete();
```

Можно явно записать `expectNextCount(0)`, но отсутствие данных до конца проверяет именно следующий шаг завершения. `Mono.never()` не завершится, поэтому для него важно ограничить ожидание.

## Q5. Что делает verifyComplete() vs verify()?

`verifyComplete()` эквивалентен `expectComplete().verify()`. Метод `verify()` выполняет ранее заданный сценарий, включая ожидание ошибки или команду отмены.

Например, `StepVerifier.create(Flux.just(1)).expectNext(1).verifyComplete()` требует успешного завершения после единицы. Для отказа подойдёт `StepVerifier.create(Mono.error(new IllegalStateException())).expectError(IllegalStateException.class).verify()`.

Если сигнал не приходит, по умолчанию проверка может ждать бессрочно. Для отдельного теста задайте `verify(Duration.ofSeconds(2))` после терминального шага. Это ограничение теста не создаёт в приложении сигнал `onError`.

## Q6. Как проверить элементы с помощью expectNextMatches?

`expectNextMatches` применяет предикат к одному очередному значению. Если условие ложно, проверка завершается неудачей. Сравнение через `equals` необязательно.

```java
Flux<Integer> sizes = Flux.just(12, 18);
StepVerifier.create(sizes)
    .expectNextMatches(n -> n > 0)
    .expectNextMatches(n -> n % 2 == 0)
    .verifyComplete();
```

Проверены положительность первого числа и чётность второго. Замена 12 на 13 не сломает этот тест. Если нужны точные значения, используйте `expectNext(12, 18)`.

## Q7. Как проверить N элементов через expectNextCount?

`expectNextCount(n)` потребляет следующие `n` значений без проверки их содержимого. Что должно произойти дальше, определяет следующий шаг.

```java
Flux<Integer> numbers = Flux.range(1, 1000);
// Нужно проверить позиции 501 и 502, хвост читать не требуется.
```

```java
StepVerifier.create(numbers)
    .expectNextCount(500)
    .expectNext(501, 502)
    .thenCancel()
    .verify(limit);
```

Для проверки общей длины используйте `expectNextCount(1000).verifyComplete()`. Отмена после тысячного элемента не обнаружила бы лишний хвост.

## Q8. Как использовать assertNext для сложных проверок?

`assertNext` передаёт очередное значение в `Consumer`. Внутри можно выполнить несколько утверждений. Добавляйте поле к сообщению об ошибке, если проверяете несколько свойств одного типа.

```java
record Profile(long id, String name) {}
Mono<Profile> profile = Mono.just(new Profile(7, "Анна"));
```

```java
StepVerifier.create(profile)
    .assertNext(p -> {
        assertThat(p.id()).as("id").isEqualTo(7L);
        assertThat(p.name()).as("name").isEqualTo("Анна");
    })
    .verifyComplete();
```

В примере используется статический импорт `Assertions.assertThat` из AssertJ. Ошибка утверждения завершит тест. Два шага `assertNext` потребовали бы двух элементов. `consumeNextWith` даёт тот же способ проверить одно значение.

## Q9. Как тестировать сигналы с помощью recordWith?

`recordWith` открывает запись значений в коллекцию. Затем сценарий должен потребить нужный участок и проверить накопленное через `expectRecordedMatches` или `consumeRecordedWith`.

```java
Flux<Integer> ids = Flux.just(3, 1, 2);
// Ожидаем ровно 1, 2, 3 в произвольном порядке, без повторов.
```

```java
StepVerifier.create(ids)
    .recordWith(ArrayList::new)
    .expectNextCount(3)
    .expectRecordedMatches(xs -> xs.size() == 3
        && xs.containsAll(List.of(1, 2, 3)))
    .verifyComplete();
```

Список сохраняет повторы. Если сразу писать в множество, повтор можно потерять. Для конечного источника неизвестной длины возможен `thenConsumeWhile(x -> true)`. На бесконечном потоке сначала ограничьте участок, иначе запись будет расти.

## Q10. Как тестировать Hot publishers через StepVerifier?

У горячего источника часть событий может возникнуть до подключения теста. Поведение опоздавшего слушателя зависит от буфера и режима повтора. Для проверки живой доставки управляйте моментом отправки.

```java
Sinks.Many<String> bus = Sinks.many().multicast().directBestEffort();
```

```java
StepVerifier.create(bus.asFlux())
    .expectSubscription()
    .then(() -> bus.tryEmitNext("start").orThrow())
    .expectNext("start")
    .then(() -> bus.tryEmitComplete().orThrow())
    .expectComplete()
    .verify(limit);
```

В этом режиме до появления слушателя отправка вернёт `FAIL_ZERO_SUBSCRIBER`. Проверка результата отправки отличает отказ источника от ошибки ожидания. Для `ConnectableFlux` аналогично можно отложить `connect` до установки подписки.

## Q11. Что такое виртуальное время (Virtual Time) и зачем оно нужно?

Виртуальное время даёт тесту управляемый планировщик `VirtualTimeScheduler`. Переход на пять секунд вперёд запускает задачи, срок которых наступил на этой шкале. Ждать пять реальных секунд не требуется.

```java
Duration delay = Duration.ofSeconds(5);
StepVerifier.withVirtualTime(() -> Mono.delay(delay))
    .expectSubscription()
    .expectNoEvent(Duration.ofSeconds(4))
    .thenAwait(Duration.ofSeconds(1))
    .expectNext(0L)
    .expectComplete()
    .verify(limit);
```

`thenAwait` допускает события, `expectNoEvent` проверяет их отсутствие. Подписка тоже считается событием. В обычном сценарии без виртуального времени ожидание реальное. Подмена не ускоряет `Thread.sleep`, сеть или независимый планировщик.

## Q12. Как использовать StepVerifier.withVirtualTime?

Передайте фабрику, которая создаёт операторы с таймерами после установки виртуального планировщика.

```java
Duration period = Duration.ofSeconds(1);
Flux<Long> prepared = Flux.interval(period).take(3);
```

```java
StepVerifier.withVirtualTime(() -> Flux.interval(period).take(3))
    .thenAwait(Duration.ofSeconds(3))
    .expectNext(0L, 1L, 2L)
    .expectComplete()
    .verify(limit);
```

У `prepared` планировщик мог сохраниться ещё при сборке. Лямбда `() -> prepared` возвращает тот же объект. Перенесите сборку `interval` в фабрику. Для явно переданных планировщиков обеспечьте использование одних и тех же виртуальных часов.

## Q13. Как тестировать delayElements и interval?

`delayElements(d)` задерживает выдачу каждого значения исходной последовательности. `Flux.interval(d)` сам генерирует числа типа `Long`, начиная с нуля через один период.

```java
Duration tick = Duration.ofSeconds(1);
// Сравниваем Flux.just("a", "b").delayElements(tick)
// и Flux.interval(tick).take(2) при достаточном спросе.
```

```java
StepVerifier.withVirtualTime(() -> Flux.just("a", "b").delayElements(tick))
    .thenAwait(tick).expectNext("a")
    .thenAwait(tick).expectNext("b")
    .expectComplete().verify(limit);

StepVerifier.withVirtualTime(() -> Flux.interval(tick).take(2))
    .thenAwait(tick.multipliedBy(2)).expectNext(0L, 1L)
    .expectComplete().verify(limit);
```

Оба сценария допускают сигналы во время `thenAwait`. Два отдельных шага продвижения времени сами по себе не доказывают отсутствие раннего сигнала. Чтобы поймать преждевременный первый тик, начните с `expectSubscription()`, проверьте тишину через `expectNoEvent(tick.minusMillis(1))`, затем продвиньте часы на оставшуюся миллисекунду и проверьте первый элемент. Такое окно проверяет отсутствие сигнала до последней миллисекунды. Для точной проверки момента выдачи запишите время в `doOnNext` по тем же виртуальным часам. Для неограниченного `interval` задайте отмену либо ограничьте число тиков.

## Q14. Как тестировать timeout с виртуальным временем?

Проверяйте отдельно молчание до истечения срока и ответ, который поступил раньше. Без запасного источника `timeout` сообщает о просрочке через `onError`.

```java
Duration deadline = Duration.ofSeconds(10);
// Две независимые подписки с чистыми виртуальными часами.
Supplier<Mono<String>> silent = () -> Mono.<String>never().timeout(deadline);
Supplier<Mono<String>> fast = () -> Mono.just("ok")
    .delayElement(Duration.ofSeconds(3)).timeout(deadline);
```

```java
StepVerifier.withVirtualTime(silent)
    .expectSubscription()
    .expectNoEvent(Duration.ofSeconds(9))
    .thenAwait(Duration.ofSeconds(1))
    .expectError(TimeoutException.class)
    .verify(limit);

StepVerifier.withVirtualTime(fast)
    .thenAwait(Duration.ofSeconds(3))
    .expectNext("ok")
    .expectComplete().verify(limit);
```

Здесь `TimeoutException` из `java.util.concurrent`. При `timeout(deadline, Mono.just("cached"))` в первом сценарии ожидайте запасное значение. В обоих случаях `verify(limit)` ограничивает ожидание сигнала по реальным часам. Если синхронный код блокируется до входа в этот цикл ожидания, предел из `verify(limit)` его не прервёт.

## Q15. Что такое TestPublisher и когда его использовать?

`TestPublisher` позволяет вручную отправлять сигналы на вход проверяемой цепочки. `StepVerifier` наблюдает её выход. Так можно воспроизвести ошибку после конкретного элемента, проверить отмену или увидеть запросы оператора.

```java
TestPublisher<String> input = TestPublisher.create();
Flux<String> output = input.flux().map(String::toUpperCase);
```

```java
StepVerifier.create(output)
    .then(() -> input.emit("a", "b"))
    .expectNext("A", "B")
    .expectComplete().verify(limit);
```

`emit` уже включает завершение. Для продолжения выдачи используйте `next`. По умолчанию `create()` даёт горячий источник, поэтому управляйте им после подписки.

## Q16. Как эмитировать элементы и ошибки через TestPublisher?

`next` посылает одно или несколько значений и оставляет источник открытым. `complete` завершает его успешно, `error` передаёт ошибку. `emit` объединяет выдачу значений и успешное завершение.

```java
TestPublisher<Integer> input = TestPublisher.create();
// Получатель должен увидеть 10 и затем IllegalStateException.
```

```java
StepVerifier.create(input.flux())
    .then(() -> input.next(10))
    .expectNext(10)
    .then(() -> input.error(new IllegalStateException("closed")))
    .expectError(IllegalStateException.class)
    .verify(limit);
```

Для успешного случая создайте другой источник. Вызов `input.emit(10, 20)` на открытом источнике соответствует `input.next(10, 20).complete()`.

## Q17. Как тестировать backpressure через TestPublisher?

При прямой подписке задайте начальный спрос и измеряйте его остаток до отправки следующей порции. В стандартном `TestPublisher.create()` методы `assertMinRequested` и `assertMaxRequested` проверяют текущие границы у активных подписчиков.

```java
TestPublisher<Integer> input = TestPublisher.create();
// Один слушатель подписан напрямую на input.flux(), без промежуточных операторов.
// Он запрашивает один элемент. После выдачи 1 ждёт, затем запрашивает ещё два.
// Как измерить спрос у input до выдачи, после выдачи и после второго запроса?
```

```java
StepVerifier.create(input.flux(), 1)
    .then(() -> input.assertMinRequested(1).assertMaxRequested(1))
    .then(() -> input.next(1))
    .expectNext(1)
    .then(() -> input.assertMaxRequested(0))
    .thenRequest(2)
    .then(() -> input.assertMinRequested(2).assertMaxRequested(2))
    .then(() -> input.next(2, 3))
    .expectNext(2, 3)
    .thenCancel().verify(limit);
input.assertCancelled();
```

После отмены уже нельзя восстановить историю запросов этими двумя проверками. Для истории добавьте `doOnRequest` на интересующей границе. Оператор с предварительной выборкой может запросить больше, чем конечный получатель.

## Q18. Как создать TestPublisher без соблюдения спецификации Reactive Streams?

```text
Reactor Test 3.9.0. Цепочка input.flux().map(x -> x + 1) без prefetch.
Единственный слушатель запрашивает одно значение. Источник передаёт 10,
затем тест пытается передать 20 без нового запроса. Нужно проверить
остаток спроса у input и реакцию цепочки на второй сигнал.
Как смоделировать нарушение со стороны источника?
```

Для проверки защиты от некорректного источника выберите конкретные нарушения через `TestPublisher.createNoncompliant`.

- `ALLOW_NULL` допускает значение `null`.
- `REQUEST_OVERFLOW` допускает передачу сверх спроса.
- `DEFER_CANCELLATION` моделирует запоздалую реакцию на отмену.
- `CLEANUP_ON_TERMINATE` допускает повторные терминальные сигналы.

Например, `TestPublisher.<Integer>createNoncompliant(TestPublisher.Violation.REQUEST_OVERFLOW)` позволяет отправить вторую запись после запроса одной. В показанном сценарии после передачи 10 у источника остаток 0. Простой `map` передаст слушателю 11 и 21. Для наблюдения обоих сигналов подойдёт прямой подписчик с одним `request(1)` и журналом вызовов `onNext`. Проверьте факт переполнения у источника через `assertRequestOverflow`. В проверке защитного оператора замените `map` на этот оператор и отдельно зафиксируйте исход на его выходе. Если оператор делает prefetch, измерьте спрос у самого источника перед пробной выдачей.

У обычного горячего `TestPublisher.create()` попытка передать значение активному слушателю без спроса приводит к сигналу ошибки этому слушателю. Не рассчитывайте поймать все нарушения через `try/catch` вокруг `next`.

## Q19. Что такое WebTestClient?

`WebTestClient` из Spring Test выполняет HTTP-запрос и предоставляет проверки статуса, заголовков и тела. Клиент использует WebClient. Тестовый вызов `exchange()` синхронно ожидает ответ с ограничением времени, а потоковое тело можно читать по мере поступления.

- `bindToController` и `bindToRouterFunction` подключают контроллер или маршруты без сетевого сервера.
- `bindToApplicationContext` использует веб-конфигурацию контекста.
- `bindToServer` направляет запросы на работающий сервер. Это способ проверить реальный транспорт.

В Spring Boot можно воспользоваться автоконфигурацией тестового клиента через `@AutoConfigureWebTestClient` при наличии подходящего веб-контекста и тестового модуля. Для обычных запросов приложения используйте `WebClient`.

## Q20. Как настроить WebTestClient для тестирования WebFlux-контроллера?

Для среза Spring Boot 4 с аннотированным контроллером используйте `@WebFluxTest`. Срез подключает веб-инфраструктуру и выбранные веб-компоненты. Зависимости сервиса можно заменить через `@MockitoBean` из Spring Framework. Аннотацию Boot `@MockBean` объявили устаревшей в 3.4 и убрали в 4.0.

```java
// Spring Boot 4, тест WebFlux-контроллера без сетевого сервера.
record UserDto(long id, String name) {}
interface UserService { Mono<UserDto> findById(long id); }

@RestController
record UserController(UserService service) {
    @GetMapping("/users/{id}")
    Mono<UserDto> find(@PathVariable("id") long id) {
        return service.findById(id);
    }
}
```

```java
@WebFluxTest(UserController.class)
class UserControllerTest {
    @Autowired WebTestClient client;
    @MockitoBean UserService service;

    @Test
    void readsUser() {
        var user = new UserDto(1L, "Alice");
        given(service.findById(1L)).willReturn(Mono.just(user));
        client.get().uri("/users/1").exchange()
            .expectStatus().isOk()
            .expectBody(UserDto.class).isEqualTo(user);
    }
}
```

В Spring Boot 4 импортируйте `org.springframework.boot.webflux.test.autoconfigure.WebFluxTest` из `spring-boot-webflux-test`. Аннотация `@MockitoBean` находится в `org.springframework.test.context.bean.override.mockito`. Тест предполагает доступный маршрут. Если включена защита, настройте тестового пользователя под правила приложения. Для функционального маршрута можно собрать `WebTestClient.bindToRouterFunction(routes).build()` с готовым объектом маршрутов.

## Q21. Как проверить тело ответа через WebTestClient?

После `exchange()` проверьте статус и выберите способ сравнения тела. Для типизированного ответа подойдёт `expectBody(UserDto.class).isEqualTo(expectedUser)`. Для проверки отдельного поля DTO можно использовать `expectBody(UserDto.class).value(user -> assertThat(user.id()).isEqualTo(1L))`. Для списка доступны `expectBodyList(UserDto.class).hasSize(3).contains(expectedUser)`. Эти проверки зависят от декодирования и равенства объектов.

```text
Spring Framework 6.2+, GET /users/1, статус 200.
Тело по контракту: {"id":1,"name":"Alice"}
Тело после изменения: {"id":1,"name":"Alice","role":"admin"}
Проверка должна принять первое тело, отклонить второе
и сохранить результат при перестановке полей объекта.
```

Для проверки всего документа используйте строгий режим сравнения Spring Framework 6.2+.

```java
String expected = """
    {"id":1,"name":"Alice"}
    """;
client.get().uri("/users/1").exchange()
    .expectStatus().isOk()
    .expectBody().json(expected, JsonCompareMode.STRICT);
```

Используйте `org.springframework.test.json.JsonCompareMode` и библиотеку JSONassert в тестовых зависимостях. Строгий режим обнаружит лишние поля и перестановку элементов массива. Расположение полей объекта значения не имеет. Точечный `jsonPath("$.name").isEqualTo("Alice")` полезен, когда проверяют только имя. Он не проверяет остальные поля. Для ошибки аналогично задайте ожидаемый статус и документ ошибки.

## Q22. Как тестировать SSE через WebTestClient?

В долгоживущем SSE-ответе не ждите конца тела. Проверьте статус и тип содержимого, получите `Flux` декодированных событий и определите конечный сценарий теста.

```text
GET /events
Accept: text/event-stream

data: ready

data: updated

Соединение остаётся открытым.
```

```java
Flux<String> events = client.get().uri("/events")
    .accept(MediaType.TEXT_EVENT_STREAM)
    .exchange()
    .expectStatus().isOk()
    .expectHeader().contentTypeCompatibleWith(MediaType.TEXT_EVENT_STREAM)
    .returnResult(String.class).getResponseBody();

StepVerifier.create(events)
    .expectNext("ready", "updated")
    .thenCancel().verify(limit);
```

Альтернативный сценарий для отдельного запроса использует `events.take(2)`, ожидает два значения и завершение. `take` сам отменит исходную подписку после второй записи. Если важны поля `id` и `event`, декодируйте `ServerSentEvent` с указанием параметра типа. Для проверки реального разрыва соединения понадобится тест с сервером.

## Q23. Как проверить, что publisher соблюдает backpressure?

Проверьте, что источник выдаёт не больше запрошенного. Разрешённое число элементов может превышать фактическое, если источник завершился раньше.

```java
Flux<Integer> source = Flux.range(1, 5);
// На выходе подписки источник сначала получает request(3).
// После первых трёх значений проверяем паузу с нулевым остатком спроса.
// Только после паузы подписчик посылает request(2).
```

```java
Duration pause = Duration.ofSeconds(1);
StepVerifier.withVirtualTime(() -> source, 3)
    .expectSubscription()
    .expectNext(1, 2, 3)
    .expectNoEvent(pause)
    .thenRequest(2)
    .expectNext(4, 5)
    .expectComplete().verify(limit);
```

Если поставить `thenRequest(2)` сразу после третьего значения, StepVerifier может отправить новый запрос из обработки третьего `onNext`. Источник, который выдаёт все пять значений из первого `request(3)` и игнорирует второй запрос, тогда способен пройти тест. Отдельная проверка тишины оставляет видимую границу с нулевым спросом.

Для асинхронного сценария задайте расписание на виртуальных часах. Здесь пауза после третьего элемента длится две секунды. Если источник продолжит выдавать данные с секундным интервалом при нулевом спросе, проверка обнаружит четвёртый элемент в этом окне.

```java
StepVerifier.withVirtualTime(
        () -> Flux.range(1, 5).delayElements(Duration.ofSeconds(1)), 3)
    .expectSubscription()
    .thenAwait(Duration.ofSeconds(3))
    .expectNext(1, 2, 3)
    .expectNoEvent(Duration.ofSeconds(2))
    .thenRequest(2)
    .thenAwait(Duration.ofSeconds(2))
    .expectNext(4, 5)
    .expectComplete().verify(limit);
```

Оба теста наблюдают выход цепочки. Спрос между её операторами может отличаться из-за предварительной выборки. По умолчанию `create(source)` запрашивает `Long.MAX_VALUE`. Для проверки поведения до первого запроса начните с нулевого спроса. Для проверки совместимости собственного источника используйте Reactive Streams TCK.

## Q24. Как тестировать onBackpressureDrop через StepVerifier?

`onBackpressureDrop` запрашивает данные без ограничения у входа и отбрасывает значения при отсутствии выходного спроса. Проверьте оба набора и дождитесь завершения конечного входа.

```java
List<Integer> dropped = new ArrayList<>();
Flux<Integer> values = Flux.range(1, 100).onBackpressureDrop(dropped::add);
// Получатель запросит только пять элементов.
```

```java
StepVerifier.create(values, 5)
    .expectNext(1, 2, 3, 4, 5)
    .expectComplete().verify(limit);
assertThat(dropped).containsExactlyElementsOf(
    IntStream.rangeClosed(6, 100).boxed().toList());
```

При `thenCancel()` сразу после пятёрки диапазон может вообще не произвести оставшиеся 95 значений. Пустой список в таком тесте не доказывает ошибку оператора.

## Q25. Чем отличаются вызовы block() в JUnit и внутри map на Schedulers.parallel()?

<a id="q25-почему-нельзя-вызывать-block-в-тестах-spring-webflux"></a>

```java
// Reactor 3.9.0, обычный поток JUnit, стандартный Schedulers.parallel().
Mono<Long> result = Mono.delay(Duration.ofMillis(10));
Supplier<Long> direct = result::block;
Mono<Long> throughMap = Mono.just(1)
    .publishOn(Schedulers.parallel())
    .map(ignored -> result.block());
// Вызываем direct.get() и отдельно подписываемся на throughMap.
```

На обычном потоке JUnit `result.block()` подписывается и дожидается значения `0L`. Для пустого Mono метод вернул бы `null`, при ошибке пробросил бы исключение. Каждый вызов может запустить работу повторно.

Внутри показанного `map` блокирующее ожидание `Mono.delay` на стандартном `parallel` выбросит `IllegalStateException` при проверке признака `NonBlocking` до ожидания результата. Проверка защищает поток, который обслуживает другие задачи. У некоторых оптимизированных источников, например `Mono.just`, `block()` возвращает готовое значение и обходит этот путь. Для блокирующего ожидания из обычного тестового потока можно задать предел через `block(Duration)`.

Для композиции асинхронных операций используйте `flatMap`. Для неизбежного синхронного вызова подходит `Mono.fromCallable(() -> blockingCall()).subscribeOn(Schedulers.boundedElastic())`. Проверяйте сигналы через `StepVerifier` из тестового потока. Сам `verify` тоже ждёт результат.

## Q26. Что произойдёт, если не вызвать verify() / verifyComplete()?

Рассмотрим тест, где нет ни одного запускающего вызова.

```java
Mono<String> result = Mono.defer(() -> Mono.just("actual"));
StepVerifier.create(result).expectNext("expected").expectComplete();
```

Этот сценарий только описан. Подписки и сравнения значений не будет. Завершите выражение вызовом `verify(limit)`, и тест покажет несовпадение. Формы `verifyComplete` и `verifyError` также запускают проверку.

Отдельный случай даёт `verifyLater()`. Он начинает подписку без ожидания итога. Сохраните возвращённый объект и вызовите на нём `verify`, чтобы дождаться результата и получить ошибку проверки.

## Q27. Как тестировать реактивные методы с @Transactional?

Различайте транзакцию сервиса и транзакцию тестового фреймворка. Реактивный метод Spring с `@Transactional` вызывайте через управляемый прокси и подпишитесь на результат. Для R2DBC нужен `ReactiveTransactionManager`, например `R2dbcTransactionManager`. Участники одной транзакции получают её через Reactor Context.

```java
// Сервис работает с R2DBC. Требуется проверить собственный откат сервиса.
interface Orders {
    // После первой вставки вторая операция завершается ошибкой.
    @Transactional
    Mono<Void> savePair(String key);
}
```

Вызовите `StepVerifier.create(orders.savePair(key)).expectError(DuplicateKeyException.class).verify(limit)` на отдельном тестовом наборе с гарантированным конфликтом второй записи. Проверьте, что до вызова первой записи не было. После ошибки из независимой подписки убедитесь через `StepVerifier.create(repository.findByKey(key)).expectComplete().verify(limit)`, что первая запись отсутствует. Подтвердите, что БД приняла первую вставку до конфликта второй. Например, зафиксируйте в тестовой диагностике успешный результат первой операции внутри цепочки перед запуском второй. Исключение того же типа до первой вставки иначе даст ложноположительный тест. Внешний принудительный откат замаскировал бы отсутствие транзакции сервиса.

Для отдельной задачи, изоляции успешной проверки репозитория, можно явно пометить охватывающую транзакцию на откат.

```java
var tx = TransactionalOperator.create(reactiveManager);
var check = tx.execute(status -> {
    status.setRollbackOnly();
    return repository.save(order)
        .flatMap(saved -> repository.findByKey(saved.key()));
});
StepVerifier.create(check)
    .assertNext(found -> assertThat(found.key()).isEqualTo(order.key()))
    .expectComplete().verify(limit);
```

Проверьте отсутствие новой записи после завершения `check` отдельным чтением. Это предполагает общий менеджер, уникальный ключ и участие всех операций в одной транзакции. Отдельная подписка внутри сервиса или `REQUIRES_NEW` может нарушить это условие.

`@DataR2dbcTest` загружает срез данных. Для сервиса добавьте нужную конфигурацию. Стандартный `TransactionalTestExecutionListener` ожидает `PlatformTransactionManager`. Аннотация `@Transactional` на самом тесте не даёт автоматического отката операций R2DBC.

## Q28. Как правильно замокать реактивные зависимости через Mockito?

Задайте возвращаемый объект того типа, который объявлен в контракте. Для метода поиска это может быть `Mono` со значением, пустым завершением или ошибкой. Для нескольких результатов подходит `Flux.just(a, b)`.

```java
interface UserRepository {
    Mono<String> findName(long id);
}
// 1 найден, 2 отсутствует, для 3 хранилище недоступно.
```

```java
UserRepository repo = mock(UserRepository.class);
given(repo.findName(1L)).willReturn(Mono.just("Alice"));
given(repo.findName(2L)).willReturn(Mono.empty());
given(repo.findName(3L)).willReturn(Mono.error(new IllegalStateException("offline")));

StepVerifier.create(repo.findName(1L)).expectNext("Alice").verifyComplete();
StepVerifier.create(repo.findName(2L)).verifyComplete();
StepVerifier.create(repo.findName(3L)).verifyError(IllegalStateException.class);
```

В примере изолирован контракт заглушки. В тесте сервиса передайте ему этот репозиторий и проверяйте выход сервиса. `willThrow` моделирует исключение при вызове метода. `Mono.error` моделирует ошибку после подписки. Если важно доказать саму подписку, используйте `PublisherProbe`. Проверка Mockito фиксирует вызов метода, даже если возвращённый источник никто не прочитал.

## See also

- [Project Reactor](project-reactor-interview.md)
- [Reactive Streams](reactive-streams-interview.md)
- [RxJava](rxjava-interview.md)
- [Spring WebFlux](../frameworks/spring/spring-webflux-interview.md)
- [Spring Framework](../frameworks/spring/spring-framework-interview.md)
- [Reactive Patterns](reactive-patterns-interview.md)
- [[testing-interview|Тестирование]]
