---
title: "Вопросы на собеседовании: Project Reactor"
description: "Комплексное руководство по Project Reactor: Mono, Flux, операторы, backpressure, Schedulers, Context, тестирование, отладка, Hot/Cold publishers"
tags:
  - interview
  - reactive
  - project-reactor-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Project Reactor"
  - "Project Reactor interview"
  - "Project Reactor собеседование"
prerequisites: []
next: []
updated: "2026-12-15"
---
# Вопросы на собеседовании: `Project Reactor`

Комплексное руководство по вопросам собеседования на тему `Project Reactor` для `Senior Java Developer`. Охватывает реактивное программирование, `Mono`/`Flux`, операторы трансформации, backpressure, `Schedulers`, `Context`, тестирование с `StepVerifier`, отладку и интеграцию со `Spring WebFlux`.

**Project Reactor** реализует Reactive Streams на JVM. Примеры рассчитаны на Reactor Core и reactor-test 3.9.0. Фрагменты с репозиториями и сервисами показывают альтернативы в разных методах. Время подписки, момент запуска операции и поток выполнения могут различаться.

## Полезные ссылки

### Официальная документация

- [Project Reactor Reference Guide](https://projectreactor.io/docs/core/release/reference/) – полная документация по `Reactor Core`
- [Reactor API Javadoc](https://projectreactor.io/docs/core/release/api/) – API Javadoc
- [Reactive Streams Specification](https://www.reactive-streams.org/) – спецификация `Reactive Streams`
- [Marble Diagrams](https://rxmarbles.com/) для визуализации последовательностей
- [Программное создание источников](https://projectreactor.io/docs/core/release/reference/coreFeatures/programmatically-creating-sequence.html)
- [Планировщики и потоки](https://projectreactor.io/docs/core/release/reference/coreFeatures/schedulers.html)
- [Перенос контекста](https://projectreactor.io/docs/core/release/reference/advanced-contextPropagation.html)
- [Тестирование](https://projectreactor.io/docs/core/release/reference/testing.html) и [отладка](https://projectreactor.io/docs/core/release/reference/debugging.html)
- [Модель выполнения WebFlux](https://docs.spring.io/spring-framework/reference/web/webflux/new-framework.html)
- [RxJava 3](https://reactivex.io/RxJava/3.x/javadoc/io/reactivex/rxjava3/core/package-summary.html)

### Статьи Baeldung

- [Intro To Reactor Core](https://www.baeldung.com/reactor-core) – введение в `Reactor Core`
- [Handling Exceptions in Project Reactor](https://www.baeldung.com/reactor-exceptions) – обработка исключений
- [Backpressure Mechanism in Spring WebFlux](https://www.baeldung.com/spring-webflux-backpressure) – backpressure
- [Testing Reactive Streams Using StepVerifier and TestPublisher](https://www.baeldung.com/reactive-streams-step-verifier-test-publisher) – тестирование
- [Project Reactor: map() vs flatMap()](https://www.baeldung.com/java-reactor-map-flatmap) – операторы трансформации
- [Combining Publishers in Project Reactor](https://www.baeldung.com/reactor-combine-streams) – комбинирование потоков
- [Debugging Reactive Streams in Spring 5](https://www.baeldung.com/spring-debugging-reactive-streams) – отладка
- [Programmatically Creating Sequences with Project Reactor](https://www.baeldung.com/flux-sequences-reactor) – создание последовательностей
- [Parallel Flux vs Flux in Project Reactor](https://www.baeldung.com/reactor-flux-vs-parallel-flux) – параллельная обработка
- [Mono just() vs defer() vs create()](https://www.baeldung.com/reactive-mono-just-defer-create) – создание `Mono`
- [Concurrency in Spring WebFlux](https://www.baeldung.com/spring-webflux-concurrency) – конкурентность

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы реактивного программирования и Reactive Streams**
- [Q1. (!) Что такое реактивное программирование?](#q1--что-такое-реактивное-программирование)
- [Q2. (!) Что такое спецификация Reactive Streams?](#q2--что-такое-спецификация-reactive-streams)
- [Q3. Что такое Project Reactor и чем он отличается от RxJava?](#q3-что-такое-project-reactor-и-чем-он-отличается-от-rxjava)
- [Q4. (!) Что такое backpressure и почему это важно?](#q4--что-такое-backpressure-и-почему-это-важно)

**Mono и Flux: создание и базовые операции**
- [Q5. (!) В чём разница между Mono и Flux?](#q5--в-чём-разница-между-mono-и-flux)
- [Q6. Какие способы создания Mono существуют?](#q6-какие-способы-создания-mono-существуют)
- [Q7. Какие способы создания Flux существуют?](#q7-какие-способы-создания-flux-существуют)
- [Q8. (!) В чём разница между Mono.just() и Mono.defer()?](#q8--в-чём-разница-между-monojust-и-monodefer)
- [Q9. Что такое Flux.create() и Flux.push() и когда их использовать?](#q9-что-такое-fluxcreate-и-fluxpush-и-когда-их-использовать)
- [Q10. Что такое Flux.generate() и чем он отличается от Flux.create()?](#q10-что-такое-fluxgenerate-и-чем-он-отличается-от-fluxcreate)

**Операторы трансформации**
- [Q11. (!) В чём разница между map() и flatMap()?](#q11--в-чём-разница-между-map-и-flatmap)
- [Q12. (!) В чём разница между flatMap(), concatMap() и switchMap()?](#q12--в-чём-разница-между-flatmap-concatmap-и-switchmap)
- [Q13. Что такое flatMapSequential()?](#q13-что-такое-flatmapsequential)
- [Q14. Для чего используются операторы transform() и as()?](#q14-для-чего-используются-операторы-transform-и-as)
- [Q15. Что делают операторы doOnNext(), doOnComplete(), doOnError()?](#q15-что-делают-операторы-doonnext-dooncomplete-doonerror)

**Операторы фильтрации**
- [Q16. Какие операторы фильтрации предоставляет Project Reactor?](#q16-какие-операторы-фильтрации-предоставляет-project-reactor)
- [Q17. Что делает оператор switchIfEmpty()?](#q17-что-делает-оператор-switchifempty)
- [Q18. Что делают операторы take() и skip()?](#q18-что-делают-операторы-take-и-skip)

**Комбинирование потоков**
- [Q19. (!) В чём разница между merge(), concat() и zip()?](#q19--в-чём-разница-между-merge-concat-и-zip)
- [Q20. Что такое combineLatest() и когда его использовать?](#q20-что-такое-combinelatest-и-когда-его-использовать)
- [Q21. В чём разница между zipWith() и withLatestFrom()?](#q21-в-чём-разница-между-zipwith-и-withlatestfrom)

**Обработка ошибок**
- [Q22. (!) Какие операторы используются для обработки ошибок в Project Reactor?](#q22--какие-операторы-используются-для-обработки-ошибок-в-project-reactor)
- [Q23. В чём разница между onErrorReturn() и onErrorResume()?](#q23-в-чём-разница-между-onerrorreturn-и-onerrorresume)
- [Q24. Что делает оператор onErrorMap()?](#q24-что-делает-оператор-onerrormap)
- [Q25. (!) Как работают операторы retry() и retryWhen()?](#q25--как-работают-операторы-retry-и-retrywhen)
- [Q26. Что такое Exceptions.propagate() и когда его применять?](#q26-что-такое-exceptionspropagate-и-когда-его-применять)

**Backpressure и управление потоком**
- [Q27. (!) Как Project Reactor реализует backpressure?](#q27--как-project-reactor-реализует-backpressure)
- [Q28. Какие стратегии backpressure существуют?](#q28-какие-стратегии-backpressure-существуют)
- [Q29. Что делает оператор limitRate()?](#q29-что-делает-оператор-limitrate)

**Schedulers: управление потоками**
- [Q30. (!) Какие Schedulers существуют в Project Reactor?](#q30--какие-schedulers-существуют-в-project-reactor)
- [Q31. (!) В чём разница между subscribeOn() и publishOn()?](#q31--в-чём-разница-между-subscribeon-и-publishon)
- [Q32. Что такое ParallelFlux и когда его использовать?](#q32-что-такое-parallelflux-и-когда-его-использовать)

**Context: передача данных в реактивной цепочке**
- [Q33. (!) Что такое Context в Project Reactor?](#q33--что-такое-context-в-project-reactor)
- [Q34. Как записывать и читать данные из Context?](#q34-как-записывать-и-читать-данные-из-context)

**Hot vs Cold publishers**
- [Q35. (!) В чём разница между Cold и Hot publisher?](#q35--в-чём-разница-между-cold-и-hot-publisher)
- [Q36. Как преобразовать Cold publisher в Hot?](#q36-как-преобразовать-cold-publisher-в-hot)
- [Q37. Что такое ConnectableFlux?](#q37-что-такое-connectableflux)

**Операторы времени**
- [Q38. Какие операторы для работы со временем предоставляет Project Reactor?](#q38-какие-операторы-для-работы-со-временем-предоставляет-project-reactor)
- [Q39. Что делает оператор timeout()?](#q39-что-делает-оператор-timeout)

**Тестирование**
- [Q40. (!) Что такое StepVerifier и как его использовать?](#q40--что-такое-stepverifier-и-как-его-использовать)
- [Q41. Как тестировать потоки, зависящие от времени?](#q41-как-тестировать-потоки-зависящие-от-времени)
- [Q42. Что такое TestPublisher?](#q42-что-такое-testpublisher)

**Отладка**
- [Q43. (!) Как отлаживать реактивные цепочки в Project Reactor?](#q43--как-отлаживать-реактивные-цепочки-в-project-reactor)
- [Q44. Что такое checkpoint() и как он помогает при отладке?](#q44-что-такое-checkpoint-и-как-он-помогает-при-отладке)
- [Q45. Что такое Hooks и как использовать Hooks.onOperatorDebug()?](#q45-что-такое-hooks-и-как-использовать-hooksonoperatordebug)

**Интеграция со Spring WebFlux**
- [Q46. (!) Как Project Reactor интегрируется со Spring WebFlux?](#q46--как-project-reactor-интегрируется-со-spring-webflux)
- [Q47. Почему нельзя вызывать block() в WebFlux-приложении?](#q47-почему-нельзя-вызывать-block-в-webflux-приложении)
- [Q48. (!) Как пробросить `ThreadLocal`-контекст в реактивную цепочку (context-propagation)?](#q48--как-пробросить-threadlocal-контекст-в-реактивную-цепочку-context-propagation)

---

## Q1. (!) Что такое реактивное программирование?

**Реактивное программирование** – это парадигма работы с асинхронными потоками данных, где компоненты **реагируют** на события (новый элемент, ошибка, завершение), а не блокируются в ожидании результата. В основе лежит паттерн `Observer`: потребитель подписывается на источник и получает данные по мере их появления.

Пока неблокирующий драйвер ждёт ответа, поток может обслуживать другие запросы. Выигрыш зависит от нагрузки и доступных ресурсов. Синхронный `Flux.range` может отдать всё на вызывающем потоке, а JDBC внутри `map` по-прежнему блокирует его.

Идеологию задаёт [Reactive Manifesto](https://www.reactivemanifesto.org/) – четыре свойства реактивной системы:
- **Responsive** – отвечает быстро и предсказуемо
- **Resilient** – сохраняет отзывчивость при сбоях (изоляция, репликация)
- **Elastic** – масштабируется под нагрузку вверх и вниз
- **Message Driven** – компоненты общаются асинхронными сообщениями, что и даёт первые три свойства

Ключевое отличие от императивного стиля: реактивный код **декларативен** – он описывает, *что* произойдёт с данными по мере поступления, а не пошагово *как* их извлечь:

```java
// findById возвращает Mono<User>, findByUser возвращает Mono<Order>.
// Сравните подписки на цепочку для найденного и отсутствующего пользователя.
Mono<Order> order = userRepository.findById(id)
    .flatMap(user -> orderRepository.findByUser(user));
```

```java
// Императивный подход (блокирующий)
User user = userRepository.findById(id); // блокирует поток
Order order = orderRepository.findByUser(user); // ещё блокировка
return order;

// Реактивный подход (неблокирующий)
return userRepository.findById(id)          // Mono<User>
    .flatMap(user -> orderRepository.findByUser(user)); // Mono<Order>
```

---

## Q2. (!) Что такое спецификация Reactive Streams?

**Reactive Streams** задаёт протокол обмена сигналами с неблокирующим управлением спросом. Он позволяет соединять источники и подписчиков разных библиотек. Интерфейсы `java.util.concurrent.Flow` в JDK 9+ семантически эквивалентны `org.reactivestreams`, но для перехода между типами нужен адаптер.

Спецификация сводится к 4 интерфейсам:

| Интерфейс | Описание |
|-----------|----------|
| `Publisher<T>` | Источник данных. Метод `subscribe(Subscriber)` |
| `Subscriber<T>` | Потребитель. Методы `onSubscribe`, `onNext`, `onError`, `onComplete` |
| `Subscription` | Связь между `Publisher` и `Subscriber`. Методы `request(n)`, `cancel()` |
| `Processor<T,R>` | Комбинирует `Publisher` и `Subscriber` |

Протокол взаимодействия:
```text
Publisher                Subscriber
   |<-- subscribe() ---------|
   |--- onSubscribe(sub) --->|
   |                         |
Начальный спрос равен 0. В отдельных прогонах источник пуст
или содержит один элемент 7. Затем подписчик вызывает request(1).
Какие сигналы допустимы до запроса и после него?
```

```
Publisher                Subscriber
   |                         |
   |<-- subscribe() ---------|
   |                         |
   |--- onSubscribe(sub) --->|
   |                         |
   |<-- request(n) ----------|  backpressure!
   |                         |
   |--- onNext(item) ------->|  от 0 до n раз при одном запросе
   |--- onComplete() ------->|  или onError()
```

Положительные запросы складываются. После `request(2)` и `request(3)` допустимо до пяти элементов суммарно. Источник может завершиться раньше. Для `onError` и `onComplete` спрос не требуется. После терминального сигнала новых сигналов быть не должно.

`Project Reactor` полностью реализует эту спецификацию: `Flux` и `Mono` реализуют интерфейс `Publisher<T>`, поэтому совместимы с любым `Subscriber`, написанным под `Reactive Streams`.

---

## Q3. Что такое Project Reactor и чем он отличается от RxJava?

**`Project Reactor`** – реактивная библиотека для `JVM` от команды `Spring/Pivotal`, реализующая спецификацию `Reactive Streams`. Это фундамент `Spring WebFlux`: весь реактивный стек Spring построен на `Mono`/`Flux`.

И `Reactor`, и `RxJava` решают одну задачу, но различаются API и философией. Ключевые различия:

| Характеристика | Project Reactor | RxJava 3 |
|----------------|-----------------|----------|
| Основные типы | `Mono<T>`, `Flux<T>` | `Single`, `Maybe`, `Observable`, `Flowable` |
| Backpressure | Встроен во все типы | Только `Flowable` |
| Интеграция со Spring | Нативная | Через адаптер |
| Значение `null` в `onNext` | Запрещено | Запрещено |
| Java версия | Java 8+ | Java 8+ |
| `Context` | Есть (`Context`) | Отсутствует аналог |

**Когда что выбирать.** Если проект на Spring – берите `Reactor`: он нативно интегрирован с `Spring WebFlux`, `Spring Data Reactive`, `Spring Security` и не требует адаптеров. `RxJava` исторически популярен на Android и в проектах вне Spring; его сильная сторона – богатый набор типов под каждый кейс (`Single`, `Maybe`, `Completable`). API двух библиотек во многом похож, поэтому переход между ними не составляет большого труда.

---

## Q4. (!) Что такое backpressure и почему это важно?

**Backpressure** позволяет подписчику ограничить число элементов, которые источник вправе передать. `request(5)` разрешает до пяти следующих `onNext`. Время их доставки не задано.

Когда обработка отстаёт, ограничение спроса помогает не перегрузить потребителя. Внешняя система может продолжить производство. Для такого источника отдельно определяют размер очереди и действие при переполнении.

```text
Источник содержит A, B и C и соблюдает Reactive Streams.
Потребитель ставит работу в очередь с одним свободным слотом.
При подписке: request(1).
Обработка A асинхронна. После освобождения слота потребитель
вызывает request(1) повторно. Проследите передачу A и B.
```

```
Без backpressure:
Producer ----[1,2,3,4,5,6,7,8...]----> Consumer (обрабатывает 1 в секунду)
                                        ↑ переполнение буфера!

С backpressure:
Producer ----[1]---[2]---[3]-------> Consumer
             ↑     ↑     ↑
             request(1) → обработал → request(1) → ...
```

В `Reactive Streams` это реализовано через метод `Subscription.request(n)`: подписчик запрашивает ровно столько элементов, сколько готов принять. Чаще всего backpressure работает прозрачно – операторы сами пробрасывают запросы вверх по цепочке. Но при необходимости его можно контролировать вручную через `BaseSubscriber`:

```java
// Явный контроль backpressure через BaseSubscriber
flux.subscribe(new BaseSubscriber<String>() {
    @Override
    protected void hookOnSubscribe(Subscription subscription) {
        request(1); // запрашиваем по 1 элементу
    }

    @Override
    protected void hookOnNext(String value) {
        process(value);
        request(1); // запрашиваем следующий
    }
});
```

---

## Q5. (!) В чём разница между Mono и Flux?

Оба типа – это `Publisher`, разница только в **количестве элементов**, которое они обещают.

`Mono<T>` передаёт максимум один элемент. При успехе возможны `onNext → onComplete` и пустой `onComplete`. Ошибка исключает выдачу значения. `Mono.never()` не передаёт даже терминального сигнала.

`Flux<T>` может передать сколько угодно элементов, включая ноль. Возможны ошибка после части данных и бесконечная последовательность.

`Flux<User>` позволяет обрабатывать пользователей по одному. `Mono<List<User>>` передаёт список целиком. `collectList()` на пустом успешном источнике выдаёт пустой список, а на бесконечном накапливает данные без выдачи результата.

```java
// Для каждой подписки выпишите число onNext, payload и terminal.
Flux.<Integer>empty().collectList();
Mono.<List<Integer>>empty();
Mono.just(List.<Integer>of());
```

```java
// Mono – один результат
Mono<User> userMono = userRepository.findById(42L);

// Flux – коллекция результатов
Flux<User> usersFlux = userRepository.findAll();

// Mono из Flux – сворачивание потока
Mono<List<User>> listMono = usersFlux.collectList();

// Flux из Mono – разворачивание
Flux<String> flux = Mono.just("hello").flux();
```

**Когда что использовать:**
- `Mono` – поиск по ID, сохранение одной сущности, единичный HTTP-запрос, подсчёт (`count()`)
- `Flux` – список результатов, стриминг событий, чтение файла построчно, Server-Sent Events

---

## Q6. Какие способы создания Mono существуют?

`just` сохраняет готовое значение, `empty` и `error` задают завершение. `defer` вызывает фабрику при каждой подписке. `fromCallable` откладывает вычисление до получения спроса и трактует `null` как пустой результат. `create` позволяет связать обратный вызов с `MonoSink`. В `fromFuture(asyncOperation())` Java вызывает метод сразу. Для нового будущего на каждую подписку передайте `Mono.fromFuture(() -> asyncOperation())`.

```java
AtomicInteger calls = new AtomicInteger();
Mono<Integer> a = Mono.just(calls.incrementAndGet());
Mono<Integer> b = Mono.defer(() -> Mono.just(calls.incrementAndGet()));
Mono<Integer> c = Mono.fromCallable(calls::incrementAndGet);
// Запишите счётчик после сборки, затем подпишитесь дважды
// на каждый источник в порядке a, a, b, b, c, c с request(1).
```

```java
// Уже готовое значение (eager – вычисляется немедленно)
Mono<String> just = Mono.just("value");

// Пустой Mono (только onComplete)
Mono<String> empty = Mono.empty();

// Ошибка
Mono<String> error = Mono.error(new RuntimeException("fail"));

// Lazy-вычисление (вычисляется при подписке)
Mono<String> deferred = Mono.defer(() -> Mono.just(computeValue()));

// Из Callable/Supplier
Mono<String> fromCallable = Mono.fromCallable(() -> blockingOperation());

// Из CompletableFuture
Mono<String> fromFuture = Mono.fromFuture(asyncOperation());

// Из Publisher (адаптер)
Mono<String> fromPublisher = Mono.from(somePublisher);

// Из Optional
Mono<String> fromOptional = Mono.justOrEmpty(Optional.of("value"));

// Ручное управление через MonoSink
Mono<String> create = Mono.create(sink -> {
    sink.success("value"); // или sink.error(ex)
});
```

---

## Q7. Какие способы создания Flux существуют?

Способы создания `Flux` группируются так: **из конечных данных** (`just`, `fromIterable`, `fromArray`, `range`), **специальные сигналы** (`empty`, `error`), **временны́е/бесконечные** (`interval`) и **программная генерация** (`generate` для синхронного источника, `create` – для асинхронного с произвольным числом элементов).

```java
// Из элементов vararg
Flux<Integer> fromValues = Flux.just(1, 2, 3, 4, 5);

// Из коллекции
Flux<String> fromIterable = Flux.fromIterable(List.of("a", "b", "c"));

// Из массива
Flux<Integer> fromArray = Flux.fromArray(new Integer[]{1, 2, 3});

// Диапазон
Flux<Integer> range = Flux.range(4, 3);

// Пустой
Flux<String> empty = Flux.empty();

// Ошибка
Flux<String> error = Flux.error(new RuntimeException());

// Интервал (бесконечный поток с задержкой)
Flux<Long> interval = Flux.interval(Duration.ofSeconds(1));

// Программное создание с поддержкой backpressure
Flux<String> generate = Flux.generate(
    () -> 0, // начальное состояние
    (state, sink) -> {
        sink.next("value " + state);
        if (state == 10) sink.complete();
        return state + 1;
    }
);

// Создание с произвольным числом элементов
Flux<String> create = Flux.create(sink -> {
    for (String item : dataSource) {
        sink.next(item);
    }
    sink.complete();
});
```

У `range(4, 3)` получаются 4, 5 и 6. Второй аргумент задаёт количество. Если изменить его на 5, последним будет 8.

---

## Q8. (!) В чём разница между Mono.just() и Mono.defer()?

Разница – в **моменте вычисления значения**.

Java вычисляет аргумент `Mono.just(value)` до вызова фабрики. Подписчики получают одну и ту же ссылку. Если объект изменяемый, его состояние может меняться.

`Mono.defer(supplier)` вызывает фабрику для каждого подписчика. Свежесть результата зависит от самой фабрики. Например, `Mono.defer(() -> cached)` может каждый раз возвращать один и тот же кэшированный источник.

```java
AtomicInteger calls = new AtomicInteger();
Mono<Integer> first = Mono.just(calls.incrementAndGet());
Mono<Integer> second = Mono.defer(() -> Mono.just(calls.incrementAndGet()));
first.subscribe(System.out::println);
first.subscribe(System.out::println);
second.subscribe(System.out::println);
second.subscribe(System.out::println);
```

В консоли будут 1, 1, 2, 3. Так же ведёт себя `LocalDateTime.now()` в аргументе `just` и внутри фабрики `defer`. Для проверки кэша при подписке и вызова метода репозитория только при промахе используйте `Mono.defer(() -> cache.getUser(id)).switchIfEmpty(Mono.defer(() -> repository.findById(id)))`.

`Mono.just(blockingCall())` блокирует уже при сборке. Чтобы отложить вызов и вынести его с потока обработки событий, используйте `Mono.fromCallable(this::blockingCall).subscribeOn(Schedulers.boundedElastic())`.

---

## Q9. Что такое Flux.create() и Flux.push() и когда их использовать?

Оба оператора – мост между «миром callback-ов» (события приходят извне: event bus, WebSocket, callback-based API) и реактивным потоком. Вы получаете `FluxSink`, в который вручную пушите элементы через `sink.next()`. Разница – в том, из скольких потоков можно безопасно вызывать `sink`.

**`Flux.create(consumer)`** допускает **многопоточную** генерацию: `FluxSink` потокобезопасен, его можно вызывать из разных потоков. Поддерживает `OverflowStrategy` – что делать, если данные приходят быстрее, чем подписчик их запрашивает.

`Flux.push` рассчитан на одного производителя, который последовательно передаёт сигналы. Оба адаптера поддерживают стратегию переполнения. Для долгоживущего слушателя зарегистрируйте снятие подписки через `sink.onDispose`, иначе после отмены источник может удерживать слушателя.

```text
// Шина A может вызывать data и close конкурентно на разных потоках.
// Шина B вызывает data, error и complete последовательно на одном потоке.
// Обе возвращают регистрацию всех callback и могут оставаться открытыми.
// Выберите способ адаптации каждой шины. Подписчик вызывает take(1).
```

```java
// listen возвращает Disposable, снимающий все переданные callback.
Flux<String> multiThreadFlux = Flux.create(sink -> {
    Disposable registration = eventBus.listen(sink::next, sink::error, sink::complete);
    sink.onDispose(registration);
}, FluxSink.OverflowStrategy.BUFFER);

// Один поток API вызывает все callback последовательно.
Flux<String> callbackFlux = Flux.push(sink -> {
    Disposable registration = asyncApi.listen(sink::next, sink::error, sink::complete);
    sink.onDispose(registration);
});
```

При `take(1)` после первого значения подписка на адаптер отменяется, а регистрация снимается. Если источник успел завершиться внутри `listen`, регистрация `onDispose` на уже закрытом sink сразу освободит полученный дескриптор.

**Стратегии `OverflowStrategy`** (что делать, если подписчик не успевает):
- `BUFFER` – копить лишние элементы в буфере (по умолчанию; риск роста памяти)
- `DROP` – отбрасывать **новые** элементы при переполнении
- `LATEST` – хранить только **последний** элемент
- `ERROR` – сигнализировать `IllegalStateException`
- `IGNORE` – полностью игнорировать backpressure (нарушает спецификацию, на свой риск)

---

## Q10. Что такое Flux.generate() и чем он отличается от Flux.create()?

`Flux.generate` вызывает синхронную функцию по мере спроса. За один вызов разрешён максимум один `next`. Можно завершиться через `complete` или `error` без значения. Просто вернуться без сигнала нельзя.

Один `request(3)` может вызвать генератор трижды. Например, первые два вызова дают значения, третий сообщает об исчерпании данных. Объект `SynchronousSink` нельзя сохранять для асинхронного ответа. Для этого подходит `Flux.create`.

```java
// Начальное состояние 0. Спрос подписчика равен 3.
Flux<Integer> source = Flux.generate(() -> 0, (state, sink) -> {
    if (state < 2) sink.next(state);
    else sink.complete();
    return state + 1;
});
```

```java
// Генерация последовательности Фибоначчи
Flux<Long> fibonacci = Flux.generate(
    () -> Tuples.of(0L, 1L), // начальное состояние (a, b)
    (state, sink) -> {
        sink.next(state.getT1());         // эмитируем текущее значение
        return Tuples.of(state.getT2(),   // переходим к следующей паре
            state.getT1() + state.getT2());
    }
);

fibonacci.take(10).subscribe(System.out::println);
// 0, 1, 1, 2, 3, 5, 8, 13, 21, 34
```

Различия:

| | `generate()` | `create()` |
|--|--------------|-----------|
| Производители | Последовательные вызовы | Допустимы конкурентные вызовы |
| Вызовов `next` | Не более одного за шаг | Произвольное число |
| Backpressure | Встроен (pull-based) | Через `OverflowStrategy` |
| Применение | Синхронные генераторы | Async/callback-based API |

---

## Q11. (!) В чём разница между map() и flatMap()?

Главное различие – в типе результата функции: `map` ждёт **готовое значение**, `flatMap` – **другой реактивный поток**.

**`map(Function<T, R>)`** выполняет **синхронную** трансформацию «значение → значение»: каждый `T` превращается в `R` прямо здесь и сейчас. Подходит для дешёвых преобразований без обращений к БД/сети.

`Flux.flatMap` подписывается на внутренние `Publisher` и объединяет их элементы. Лимит `concurrency` регулирует число активных внутренних подписок. Для синхронной работы на одном потоке фактического перекрытия может не быть. `Mono.flatMap` принимает функцию, возвращающую `Mono`. Для нескольких результатов из одного значения есть `Mono.flatMapMany`.

Если нужен сам объект `Publisher` как значение, подходит `map`. Если нужны его данные, выбирайте оператор, который подпишется на него.

```java
Flux<Integer> ids = Flux.just(1, 2, 3);
Function<Integer, Mono<String>> load = id -> Mono.just("order-" + id);
Flux<String> names = ids.map(id -> "order-" + id);
Flux<Mono<String>> tasks = ids.map(load);
Flux<String> orders = ids.flatMap(load, 2);
```

**Подводный камень:** `flatMap()` **не сохраняет порядок** элементов в результирующем потоке – внутренние потоки выполняются конкурентно, и кто первым отдал результат, тот первым и попал в выход. Если порядок важен, нужен `concatMap()` или `flatMapSequential()` (см. далее).

---

## Q12. (!) В чём разница между flatMap(), concatMap() и switchMap()?

Все три принимают одну и ту же функцию `Function<T, Publisher<R>>` (значение → поток), но по-разному управляют **конкурентностью и порядком** внутренних подписок. Выбор между ними – это выбор компромисса «скорость против порядка против актуальности»:

| Оператор | Подписки | Порядок | Применение |
|----------|----------|---------|------------|
| `flatMap()` | Одновременно (concurrently) | Не гарантирован | Независимые параллельные запросы |
| `concatMap()` | Последовательно (одна за раз) | Сохраняется | Последовательные зависимые операции |
| `switchMap()` | Отменяет предыдущую при новом элементе | Только последний | Поиск по вводу (typeahead) |

```java
// Каждый оператор проверяется отдельно с новым источником.
// Виртуальное время начинается при подписке, конечный спрос не ограничен.
Flux<String> source = Flux.just("A", "B", "C");
Function<String, Mono<String>> load = s ->
    Mono.delay(Duration.ofMillis(s.equals("A") ? 100 : 10)).thenReturn(s);
Flux<String> merged = source.flatMap(load, 2);
Flux<String> serial = source.concatMap(load);
Flux<String> latest = source.switchMap(load);
```

При достаточном спросе `flatMap` может выдать B раньше A. `concatMap` дождётся завершения A перед подпиской на B. Если все три входа пришли до ответа A или B, `switchMap` выдаст только C. Уже переданные данные он не отзывает. Отмена подписки не гарантирует отмену записи на сервере.

Практический пример `switchMap` – поиск с дебаунсом:
```java
inputFlux
    .sampleTimeout(query -> Mono.delay(Duration.ofMillis(300)))
    .switchMap(query -> searchService.search(query));
```

---

## Q13. Что такое flatMapSequential()?

`flatMapSequential` допускает несколько активных подписок, но передаёт результаты группами в порядке исходных элементов. Порядок внутри каждой группы сохраняется.

Например, при `maxConcurrency = 2` запрос B может завершиться раньше A. Его данные останутся в очереди, пока A не завершится. Если A бесконечен, B так и не попадёт на выход. Для строгой очередности запуска нужен `concatMap`.

```java
// Reactor 3.9.0. Спрос downstream не ограничен.
// A и B приходят синхронно при подписке. Таймеры идут по виртуальной шкале.
Flux<String> result = Flux.just("A", "B")
    .flatMapSequential(id ->
        Mono.delay(Duration.ofMillis(id.equals("A") ? 100 : 10))
            .thenReturn(id)
            .doOnRequest(n -> journal.add("request:" + id))
            .doOnNext(v -> journal.add("inner:" + v)),
        2, 1)
    .doOnNext(v -> journal.add("out:" + v));
```

До завершения A внутренний B уже получает запрос. Журнал значений содержит `inner:B` на 10 мс, а на 100 мс `inner:A`, `out:A` и `out:B`. При `concatMap` таймер B начнётся после A. При `flatMap` B также появится первым в общем журнале.

| Оператор | Активные внутренние подписки | Порядок групп |
|----------|------------------------------|---------------|
| `flatMap` | До лимита | Произвольный |
| `concatMap` | Одна | Исходный |
| `flatMapSequential` | До лимита | Исходный |

---

## Q14. Для чего используются операторы transform() и as()?

Оба оператора нужны, чтобы **переиспользовать готовые куски цепочки** и не дублировать одни и те же операторы по всему коду.

**`transform(Function<Flux<T>, Publisher<V>>)`** применяет функцию-трансформер ко всей цепочке **один раз при сборке** (а не при каждой подписке). Это удобно, чтобы вынести типовой набор операторов (`filter` + `map` + `timeout`) в переменную и применять его к разным потокам. Если нужно, чтобы трансформер пересобирался для каждого подписчика, есть вариант `transformDeferred`.

**`as(Function<Flux<T>, P>)`** конвертирует весь `Flux` в **другой тип** – например, свернуть его в `Mono<List<T>>` через `Flux::collectList` или передать в сторонний адаптер. По сути это просто синтаксис «применить функцию к потоку как к целому».

```java
// Переиспользуемый трансформер
Function<Flux<String>, Flux<String>> applyCommonOps = flux -> flux
    .filter(s -> !s.isEmpty())
    .map(String::trim)
    .timeout(Duration.ofSeconds(5));

Flux<String> stream1 = Flux.just("a", " b ", "c")
    .transform(applyCommonOps);

// as() – конвертация типа
Mono<List<String>> list = Flux.just("a", "b", "c")
    .as(flux -> flux.collectList());

// Или через метод-ссылку
Mono<List<String>> list2 = Flux.just("a", "b", "c")
    .as(Flux::collectList);
```

---

## Q15. Что делают операторы doOnNext(), doOnComplete(), doOnError()?

Операторы `doOn*` добавляют действие при определённом сигнале. Они возвращают декорированный источник. Если обработчик отработал нормально, исходный сигнал проходит дальше. Исключение из самого обработчика может изменить результат. Например, при обычной обработке ошибок исключение из `doOnNext` прерывает выдачу.

**Важный нюанс:** `doOn*` не обрабатывают событие, а только реагируют на него. Например, `doOnError()` залогирует ошибку, но **не погасит** её – поток всё равно завершится с этой ошибкой. Чтобы её обработать, нужен `onErrorResume()`/`onErrorReturn()`.

```java
Flux.just(1, 2, 3)
    .doOnSubscribe(sub -> log.info("Subscribed"))
    .doOnNext(item -> log.info("Processing: {}", item))
    .doOnError(ex -> log.error("Error: {}", ex.getMessage()))
    .doOnComplete(() -> log.info("Completed"))
    .doFinally(signalType -> log.info("Finally: {}", signalType))
    .subscribe();
```

Примеры операторов наблюдения для `Flux`. У `Mono` успешное завершение можно наблюдать через `doOnSuccess`, который получает `null` при пустом результате.

| Оператор | Событие |
|----------|---------|
| `doOnSubscribe()` | При подписке |
| `doOnRequest()` | При `request(n)` |
| `doOnNext()` | При каждом элементе |
| `doOnError()` | При ошибке |
| `doOnComplete()` | При завершении |
| `doOnCancel()` | При отмене подписки |
| `doOnTerminate()` | При завершении или ошибке |
| `doFinally()` | В любом случае (завершение, ошибка, отмена) |
| `doOnEach()` | Значение, ошибка или успешное завершение |

---

## Q16. Какие операторы фильтрации предоставляет Project Reactor?

`filter` проверяет синхронный предикат. `filterWhen` последовательно подписывается на результаты проверок типа `Publisher<Boolean>`. Учитывается первое значение. Пустая проверка или `false` отбрасывает элемент. `distinct` помнит все встреченные ключи в рамках подписки, `distinctUntilChanged` сравнивает соседние. На бесконечном потоке с растущим числом ключей первый вариант требует всё больше памяти.

```java
Flux<Integer> values = Flux.just(1, 1, 2, 2, 1);
values.distinct();
values.distinctUntilChanged();
values.filter(n -> n > 1);
values.filterWhen(n -> Mono.just(n > 1));
values.elementAt(2);
// Для каждого выражения сравните тип и значения отдельной подписки.
```

```java
Flux<Integer> numbers = Flux.range(1, 10);

// filter – базовый фильтр по предикату
numbers.filter(n -> n % 2 == 0); // 2, 4, 6, 8, 10

// filterWhen – асинхронный фильтр (предикат возвращает Mono<Boolean>)
numbers.filterWhen(n -> isAllowed(n)); // асинхронная проверка

// distinct – уникальные элементы
Flux.just(1, 2, 1, 3, 2).distinct(); // 1, 2, 3

// distinctUntilChanged – убирает последовательные дубликаты
Flux.just(1, 1, 2, 2, 1).distinctUntilChanged(); // 1, 2, 1

// take – первые N элементов
numbers.take(3); // 1, 2, 3

// takeLast – последние N элементов
numbers.takeLast(3); // 8, 9, 10

// takeWhile – пока условие истинно
numbers.takeWhile(n -> n < 5); // 1, 2, 3, 4

// skip – пропустить первые N
numbers.skip(7); // 8, 9, 10

// skipWhile – пропускать пока условие истинно
numbers.skipWhile(n -> n < 5); // 5, 6, 7, 8, 9, 10

// ignoreElements – только завершение/ошибка
numbers.ignoreElements(); // Mono<Integer> (empty);

// elementAt – элемент по индексу
numbers.elementAt(4); // Mono<Integer>(5);
```

---

## Q17. Что делает оператор switchIfEmpty()?

`switchIfEmpty` подписывается на запасной источник, только если основной завершился без единого элемента. Сам аргумент Java вычисляет при сборке. Если даже создание запасного источника выполняет работу, оберните его в `defer`.

```java
// Поиск в кэше, при промахе – в БД
Mono<User> user = cacheRepository.findById(id)
    .switchIfEmpty(Mono.defer(() -> dbRepository.findById(id)))
    .switchIfEmpty(Mono.error(new UserNotFoundException(id))); // или ошибка

// Flux-вариант
Flux<Product> products = cache.getProducts()
    .switchIfEmpty(database.loadProducts());
```

**Подводный камень:** `switchIfEmpty` реагирует только на **пустоту**, но не на **ошибку**. Если источник упал с `onError`, fallback не сработает – для этого нужен `onErrorResume()`. Пустой результат и ошибка – это два разных терминальных сигнала, и операторы их не путают.

---

## Q18. Что делают операторы take() и skip()?

`take(n)` передаёт до n первых элементов и при достижении лимита отменяет подписку на источник. `skip(n)` отбрасывает первые n и передаёт остаток. При досрочном завершении короткого источника `skip` может ничего не выдать. До получения отмены источник мог уже выполнить работу, например из-за предварительной выборки соседнего оператора.

```java
// reactor-core и reactor-test 3.9.0. В каждом прогоне свежие часы с 0 мс.
// Конечный подписчик запрашивает без ограничения. Сначала подписка, затем ход часов.
static void run(BiFunction<Flux<Long>, Mono<Void>, Flux<Long>> select, long stopMs) {
    VirtualTimeScheduler clock = VirtualTimeScheduler.create();
    Consumer<String> log = event ->
        System.out.println(clock.now(TimeUnit.MILLISECONDS) + " ms " + event);

    try {
        Flux<Long> data = Flux.interval(Duration.ofMillis(100), clock)
            .doOnCancel(() -> log.accept("cancel data"));
        Mono<Void> signal = Mono.delay(Duration.ofMillis(stopMs), clock).then();
        Disposable subscription = select.apply(data, signal).subscribe(
            value -> log.accept("next " + value),
            error -> log.accept("error " + error.getClass().getSimpleName()),
            () -> log.accept("complete"));
        try {
            clock.advanceTimeBy(Duration.ofMillis(350));
        } finally {
            System.out.println("Конец наблюдения. Очистка теста.");
            subscription.dispose();
        }
    } finally {
        clock.dispose();
    }
}

// Три независимых вызова из теста. Спрогнозируйте журнал до отметки очистки.
run((data, signal) -> data.takeUntilOther(signal), 250);
run((data, signal) -> data.take(2), 250);
run((data, signal) -> data.skip(2), 250);
```

```java
// take(n) – взять первые n элементов, затем отменить подписку
Flux.range(1, 100).take(5); // 1, 2, 3, 4, 5

// take(duration) – брать элементы в течение указанного времени
Flux.interval(Duration.ofMillis(100)).take(Duration.ofSeconds(1));

// takeUntil(predicate) – брать до выполнения условия (включительно)
Flux.range(1, 10).takeUntil(n -> n == 5); // 1, 2, 3, 4, 5

// takeWhile(predicate) – брать пока условие истинно (исключая нарушившее)
Flux.range(1, 10).takeWhile(n -> n < 5); // 1, 2, 3, 4
// takeUntilOther реагирует и на завершение сигнального источника
// Сигнал stopSignal завершается без значения.
Flux<String> data = Flux.interval(Duration.ofMillis(100)).map(Object::toString);
Mono<Void> stopSignal = Mono.delay(Duration.ofSeconds(1)).then();
data.takeUntilOther(stopSignal);

// skip(n) – пропустить первые n элементов
Flux.range(1, 10).skip(7); // 8, 9, 10

// skip(duration) – пропускать элементы в течение указанного времени
Flux.interval(Duration.ofMillis(100)).skip(Duration.ofSeconds(1));
```

В первом прогоне данные дают 0 и 1 на 100 и 200 мс. На 250 мс управляющий `Mono<Void>` завершается без значения. `takeUntilOther` отменяет ещё открытый источник данных и посылает конечному подписчику `onComplete`. У `take(2)` тот же префикс, а отмена и `onComplete` приходят уже на 200 мс. У `skip(2)` первое видимое значение 2 приходит на 300 мс. К концу наблюдения подписка остаётся открытой. Отмена при очистке принадлежит тесту.

В повторном прогоне с `takeUntilOther` замени только 250 на 150 мс. Сначала спрогнозируй ряд, затем проверь журнал. Конечный подписчик получает только 0 на 100 мс. Отмена данных и `onComplete` приходят на 150 мс. Эти точные отметки относятся к общим виртуальным часам. У таймеров на реальном исполнителе порядок фактического выполнения может зависеть от доступности работников.

---

## Q19. (!) В чём разница между merge(), concat() и zip()?

Это три способа «соединить» несколько потоков в один, и различаются они тем, **как именно** элементы источников попадают в результат:

- `merge()` – **выдаёт** элементы по мере поступления (как слияние двух очередей);
- `concat()` – **склеивает** потоки встык: сначала весь первый, затем весь второй;
- `zip()` – **спаривает** элементы по индексу: i-й из первого с i-м из второго.

| Оператор | Подписка | Порядок | Завершение |
|----------|----------|---------|------------|
| `merge()` | Возможны перекрытия | По готовности | После всех источников |
| `concat()` | По очереди | Сначала первый источник | После всех источников |
| `zip()` | По мере подключения источников | По индексам | Когда очередной набор уже не собрать |

```java
// reactor-core и reactor-test 3.9.0. Два независимых запуска.
// Для каждого запуска часы начинают с 0, F и S используют одни часы.
// Первый таймер отсчитывается от подписки на источник, второй идёт следом.
// Конечный подписчик запрашивает без ограничения. Наблюдаем его onNext.
static <T> void run(BiFunction<Flux<String>, Flux<String>, Flux<T>> combine) {
    VirtualTimeScheduler clock = VirtualTimeScheduler.create();
    try {
        Flux<String> fast = Flux.just("F1")
            .delayElements(Duration.ofMillis(10), clock)
            .concatWith(Mono.delay(Duration.ofMillis(30), clock).thenReturn("F2"));
        Flux<String> slow = Flux.just("S1")
            .delayElements(Duration.ofMillis(20), clock)
            .concatWith(Mono.delay(Duration.ofMillis(30), clock).thenReturn("S2"));

        combine.apply(fast, slow).subscribe(value ->
            System.out.println(clock.now(TimeUnit.MILLISECONDS) + " ms " + value));
        clock.advanceTimeBy(Duration.ofMillis(100));
    } finally {
        clock.dispose();
    }
}

// Вызовы из тестового метода
run(Flux::merge);
run(Flux::concat);
// Для zip сравните состав пар на тех же холодных входах.
```

В прогоне с `merge` оба источника получают подписку на 0 мс. Конечный подписчик видит F1, S1, F2, S2 на 10, 20, 40 и 50 мс. В прогоне с `concat` F получает подписку на 0 мс, а S на 40 мс после завершения F. S1 и S2 приходят через 20 и 50 мс от подписки на S, то есть на 60 и 90 мс по общим часам. Выход идёт в порядке F1, F2, S1, S2.

Для сравнения запусти `zip` отдельно на таких же входах. Оба получают подписку на 0 мс. Пары (F1, S1) и (F2, S2) готовы на 20 и 50 мс. F успевает завершиться на 40 мс, а уже полученное F2 остаётся доступным для второй пары.

```java
run(Flux::zip);
run((fast, slow) -> Flux.zip(fast, slow, (f, s) -> f + "+" + s));
```

Второй вызов превращает те же пары в строки `F1+S1` и `F2+S2`.

Для последовательной загрузки частей файла подходит `concat`. Независимые обновления удобно получать через `merge`. Для двух частей одного DTO подходит `zip`. Когда запас значений одного из источников исчерпан и новых значений от него уже не будет, `zip` завершится. Пустой источник может завершить объединение до подписки на остальные. При ошибке обычные варианты операторов завершаются с ошибкой.

---

## Q20. Что такое combineLatest() и когда его использовать?

`combineLatest` ждёт хотя бы одного значения от каждого источника. Затем любое обновление запускает комбинацию с последними значениями остальных. При порядке A1, A2, B1, B2 получатся пары (A2, B1), (A2, B2). Если источник завершился пустым, собрать даже первую пару нельзя.

Типичный сценарий – UI или конфигурация, зависящая от нескольких независимо меняющихся параметров: поменялся любой из них – пересчитываем результат с актуальными значениями всех.

```java
// Оба входа подключены в 0 мс. Подписчик запрашивает без ограничения.
// Запросы red и blue приходят на 0 и 15 мс, категория X приходит на 5 мс.
// Поиск возвращает Mono на каждый вызов: red/X через 100 мс,
// blue/X через 10 мс от подписки на соответствующий Mono.
var pairs = Flux.combineLatest(searchQuery, selectedCategory, Tuples::of);
pairs.flatMap(p -> searchService.search(p.getT1(), p.getT2()));
pairs.switchMap(p -> searchService.search(p.getT1(), p.getT2()));
// Сравните два независимых прогона на одной виртуальной шкале.
```

В обоих прогонах поиск стартует на 5 и 15 мс. С `flatMap` новый ответ `blue/X` приходит на 25 мс, затем старый `red/X` на 105 мс. Если интерфейс должен показывать актуальную выдачу, после формирования пары примените `switchMap`. В этом прогоне он отменяет подписку на `red/X` на 15 мс и передаёт только `blue/X`. Отмена подписки сама по себе не гарантирует остановку запроса во внешней системе.

Отличие от `zip()`:
- `zip()` – ждёт **нового элемента** от **каждого** источника (попарное соответствие)
- `combineLatest()` – реагирует на любое обновление, используя последние значения

---

## Q21. В чём разница между zipWith() и withLatestFrom()?

Оба оператора комбинируют основной `Flux` с дополнительным, но по-разному относятся к их **темпу**.

**`zipWith(other)`** работает **симметрично и попарно**: i-й элемент основного потока ждёт i-й элемент `other`. Если один источник быстрее, он притормаживает и ждёт пару. Подходит, когда оба потока поставляют равноправные части одного результата.

**`withLatestFrom(other, combinator)`** **асимметричен**: ведущим является основной `Flux`, а `other` лишь поставляет «последнее известное значение». Каждый элемент основного потока комбинируется с тем, что было в `other` на этот момент. Если `other` ещё ничего не эмитировал – элемент основного потока **просто пропускается**. Применяется, когда один поток задаёт ритм (тики, события), а другой – фоновое состояние.

```java
// Подписки уже открыты, спрос достаточен. Общая шкала событий.
// ticks: T0 на 10 мс, T1 на 30 мс, T2 на 40 мс.
// updates: X на 20 мс. Оба источника остаются открытыми.
ticks.zipWith(updates);
ticks.withLatestFrom(updates, (tick, update) -> tick + "/" + update);
// Укажите выход каждого прогона. Затем вместо X задайте
// пустое завершение updates на 20 мс.
```

```java
Flux<Integer> ticks = Flux.interval(Duration.ofSeconds(1)).map(Long::intValue);
Flux<String> updates = externalService.getUpdates(); // нерегулярный поток

// withLatestFrom – каждый тик берёт последний апдейт
ticks.withLatestFrom(updates, (tick, update) -> tick + " " + update);
```

Если фон завершается пустым, выход завершается, а основная подписка отменяется, если её уже открыли. Если фон завершился после значения X, следующие тики по-прежнему могут использовать X.

---

## Q22. (!) Какие операторы используются для обработки ошибок в Project Reactor?

`try/catch` вокруг сборки может поймать исключение из вычисления аргумента. Асинхронный `onError` придёт позже. Он завершает исходную последовательность, а дальнейшее поведение зависит от операторов ниже места сбоя.

- **подменить результат:** `onErrorReturn` (статическое значение), `onErrorResume` (целый запасной поток), `onErrorComplete` (тихо завершить без ошибки);
- **переписать ошибку:** `onErrorMap` (заменить тип/обернуть);
- **повторить:** `retry`, `retryWhen`;
- **только наблюдать:** `doOnError` (логирование, ошибку не гасит);
- **по таймауту:** `timeout` (превратить «зависание» в ошибку).

| Оператор | Описание |
|----------|----------|
| `onErrorReturn(value)` | Возвращает фиксированное значение при ошибке |
| `onErrorResume(fallback)` | Переключается на другой `Publisher` |
| `onErrorMap(mapper)` | Преобразует тип ошибки |
| `onErrorComplete()` | Завершает поток при ошибке (без ошибки) |
| `doOnError(consumer)` | Side-effect при ошибке (не обрабатывает) |
| `retry(n)` | Повторяет подписку при ошибке n раз |
| `retryWhen(spec)` | Повторяет по сложной стратегии |
| `timeout(duration)` | Бросает `TimeoutException` при превышении времени |

```java
Mono<User> result = userService.findUser(id)
    .onErrorMap(DatabaseException.class, ex ->
        new ServiceException("DB unavailable", ex))    // wrap ошибки
    .onErrorResume(ServiceException.class, ex ->
        cacheService.getCachedUser(id))                // fallback
    .onErrorReturn(new User("default"))                // последний resort
    .timeout(Duration.ofSeconds(5));
```

Если сработает последний `timeout`, расположенный выше `onErrorReturn` эту ошибку не получит. Чтобы обработать и таймаут, поставьте соответствующий обработчик после `timeout`.

---

## Q23. В чём разница между onErrorReturn() и onErrorResume()?

Оба заменяют упавший поток на запасной результат, но различаются гибкостью fallback-а.

**`onErrorReturn(T)`** подставляет заранее известное **статическое значение** и завершает поток успешно. Это «значение по умолчанию» – никакой логики, никаких новых асинхронных вызовов.

**`onErrorResume(Function<Throwable, Publisher<T>>)`** переключается на **целый запасной `Publisher`**, который можно построить динамически, исходя из самой ошибки. Так реализуется настоящий fallback: сходить в резервный сервис, в кэш, вернуть результат другого запроса.

**Эмпирическое правило:** нужна простая константа – `onErrorReturn`; нужно выполнить ещё одну асинхронную операцию или выбрать fallback по типу ошибки – `onErrorResume`.

```java
// onErrorReturn – простая замена на значение по умолчанию
Mono<String> result1 = apiCall()
    .onErrorReturn("default");

// onErrorReturn с типом – только для конкретного типа ошибки
Mono<String> result2 = apiCall()
    .onErrorReturn(TimeoutException.class, "timeout-default");

// onErrorResume – динамический fallback
Mono<String> result3 = primaryService.call()
    .onErrorResume(ex -> {
        log.warn("Primary failed: {}", ex.getMessage());
        return fallbackService.call(); // вызов резервного сервиса
    });

// onErrorResume с типом
Mono<User> result4 = dbRepository.findById(id)
    .onErrorResume(DataAccessException.class,
        ex -> cacheRepository.findById(id));
```

---

## Q24. Что делает оператор onErrorMap()?

**`onErrorMap(mapper)`** заменяет одно исключение другим, **не подавляя** ошибку: поток всё равно завершится с `onError`, но уже с новым типом. Это прямой реактивный аналог `catch (LowLevelEx e) { throw new HighLevelEx(e); }`.

**Зачем это нужно.** Чтобы не «протекали» детали реализации: инфраструктурные исключения (`SQLException`, `TimeoutException`) оборачивают в доменные (`UserRepositoryException`, `ServiceUnavailableException`). Верхние слои тогда ловят понятные доменные ошибки, а исходную причину сохраняют как `cause`.

```java
// Оборачивание инфраструктурных исключений в доменные
userRepository.findById(id)
    .onErrorMap(SQLException.class,
        ex -> new UserRepositoryException("Failed to find user: " + id, ex))
    .onErrorMap(TimeoutException.class,
        ex -> new ServiceUnavailableException("DB timeout", ex));

// Без типа – любая ошибка
Mono<User> result = operation()
    .onErrorMap(ex -> new CustomException("Operation failed", ex));
```

---

## Q25. (!) Как работают операторы retry() и retryWhen()?

`retry()` заново подписывается после ошибки без лимита повторов. `retry(n)` допускает до n повторных подписок сверх исходной, без встроенной паузы. `retry(3)` при постоянных сбоях даёт четыре подписки.

`retryWhen(Retry)` делегирует решение стратегии. Сигнал значения от управляющей последовательности вызывает новую подписку, завершение поглощает ошибку, а ошибка этой последовательности передаётся дальше. `Retry.backoff` поддерживает задержки, случайный разброс и отбор временных ошибок.

```java
AtomicInteger launches = new AtomicInteger();
Supplier<CompletableFuture<String>> fail = () -> {
    launches.incrementAndGet();
    return CompletableFuture.failedFuture(new IllegalStateException("unavailable"));
};
CompletableFuture<String> started = fail.get();
Mono<String> sameOperation = Mono.fromFuture(started).retry(3);
Mono<String> newOperations = Mono.fromFuture(fail).retry(3);
```

При минимуме 100 мс первый повтор не запланируется через 50 мс даже с `jitter(0.5)`. Для проверки точной шкалы отключите jitter.

```java
// retry(n) – простой retry без задержки
Mono<String> result = apiCall()
    .retry(3); // до 3 повторных попыток

// retryWhen – продвинутая стратегия (экспоненциальный backoff)
Mono<String> result2 = apiCall()
    .retryWhen(Retry.backoff(3, Duration.ofMillis(100))
        .maxBackoff(Duration.ofSeconds(5))
        .jitter(0.5)   // разброс ограничен minBackoff и maxBackoff
        .filter(ex -> ex instanceof TransientException) // только для временных ошибок
        .onRetryExhaustedThrow((spec, signal) ->
            new ServiceException("Retry exhausted", signal.failure())));

// retryWhen с фиксированной задержкой
Mono<String> result3 = apiCall()
    .retryWhen(Retry.fixedDelay(3, Duration.ofSeconds(1)));
```

При одной внешней подписке и постоянном сбое в каждом запуске будет по четыре подписки на адаптер. У `sameOperation` счётчик запусков не изменится после создания `started`. У `newOperations` он вырастет на четыре.

У холодного `Flux` повтор может заново выдать уже обработанный префикс. У горячего источника подписка может увидеть только будущие события. Повтор подписки на один уже завершившийся `CompletableFuture` не перезапустит запрос. Для нового вызова применяйте `defer` или фабрику будущего. Для записи требуется идемпотентность или дедупликация по ключу операции.

---

## Q26. Что такое Exceptions.propagate() и когда его применять?

**Проблема.** Лямбды операторов (`map`, `filter`, …) не объявляют `throws`, поэтому из них нельзя пробросить checked-исключение вроде `IOException` напрямую. Приходится оборачивать его в unchecked.

`Exceptions.propagate` возвращает `RuntimeException`, который можно бросить из лямбды. Обычное непроверяемое исключение сохраняется, проверяемое получает обёртку. Фатальные ошибки Reactor пробрасывает отдельно. Если для решения важен исходный тип, применяйте `Exceptions.unwrap`. Для функции с `throws` часто проще использовать `fromCallable`.

```java
Mono<String> result = Mono.just("file.txt")
    .map(filename -> {
        try {
            return Files.readString(Path.of(filename));
        } catch (IOException e) {
            throw Exceptions.propagate(e);
        }
    })
    .subscribeOn(Schedulers.boundedElastic());

result.subscribe(System.out::println, error -> {
    Throwable cause = Exceptions.unwrap(error);
    if (cause instanceof IOException io) {
        System.err.println(io.getMessage());
    } else {
        cause.printStackTrace();
    }
});
```

---

## Q27. (!) Как Project Reactor реализует backpressure?

У каждого звена своя подписка и свой счётчик спроса. `Subscription.request(n)` разрешает до n дополнительных элементов. Оператор может изменить запрос к предыдущему звену даже на том же потоке. Например, `buffer(5)` при запросе двух полных списков запрашивает десять значений.

`publishOn` может запрашивать элементы заранее и держать их в очереди. Поэтому ограничение конечного подписчика нельзя напрямую переносить на число прочитанных строк или на память всей цепочки.

```java
// Управление скоростью через BaseSubscriber
Flux.range(1, 1000)
    .subscribe(new BaseSubscriber<Integer>() {
        @Override
        protected void hookOnSubscribe(Subscription subscription) {
            request(10); // запрашиваем первые 10
        }

        @Override
        protected void hookOnNext(Integer value) {
            process(value);
            if (value % 10 == 0) {
                request(10); // запрашиваем следующие 10
            }
        }
    });

// limitRate – автоматическое управление backpressure
Flux.range(1, 1000)
    .limitRate(100) // запрашивать не более 100 элементов за раз
    .publishOn(Schedulers.boundedElastic())
    .subscribe(this::process);
```

---

## Q28. Какие стратегии backpressure существуют?

Внешний источник событий не всегда можно остановить. Операторы `onBackpressure*` запрашивают у предыдущего звена неограниченный объём и локально решают, что делать при недостаточном спросе ниже. Для управляемого источника сначала рассмотрите ограничение запроса.

- `onBackpressureBuffer` – **копить** в буфере (надёжно, но грозит ростом памяти);
- `onBackpressureDrop` – **выбрасывать новые** элементы;
- `onBackpressureLatest` – хранить только **самый свежий**;
- `onBackpressureError` – **падать** с ошибкой переполнения.

Выбор – это компромисс между полнотой данных и безопасностью по памяти:

```java
// Ограниченный буфер. При переполнении ошибка дойдёт после выдачи накопленного.
Flux.interval(Duration.ofMillis(1))
    .onBackpressureBuffer(1000) // максимальный размер буфера
    .publishOn(Schedulers.boundedElastic())
    .subscribe(this::slowProcess);

// onBackpressureBuffer с callback при переполнении
hotFlux.onBackpressureBuffer(
    1000,
    dropped -> log.warn("Dropped: {}", dropped),
    BufferOverflowStrategy.DROP_OLDEST
);

// onBackpressureDrop – отбрасывает новые элементы при переполнении
hotFlux.onBackpressureDrop(dropped -> log.warn("Dropped: {}", dropped));

// onBackpressureLatest – хранит только последний непрочитанный элемент
hotFlux.onBackpressureLatest();

// onBackpressureError – бросает OverflowException
hotFlux.onBackpressureError();
```

---

## Q29. Что делает оператор limitRate()?

`limitRate(highTide)` ограничивает размер запросов к предыдущему звену. При большом спросе после потребления примерно 75% партии оператор пополняет запас. Например, для `Flux.range(1, 13).hide().doOnRequest(System.out::println).limitRate(8).blockLast()` в Reactor 3.9.0 видны запросы 8, 6, 6. Последний запрос может превышать число оставшихся значений.

`limitRate(8, 0)` запрашивает следующую полную партию после исчерпания предыдущей. Для ограничения числа операций в секунду нужен отдельный механизм с часами. Размер запроса сам по себе не задаёт скорость или суммарную память всех очередей.

```java
// Reactor 3.9.0. Подписчик запрашивает Long.MAX_VALUE.
// requests изначально пуст, зонд стоит перед limitRate.
List<Long> requests = new ArrayList<>();
Flux.range(1, 13).hide()
    .doOnRequest(requests::add)
    .limitRate(8)
    .subscribe(value -> {});
// Запишите requests и сравните с отдельным прогоном limitRate(8, 0).
```

Со строгим порогом журнал содержит 8, 8. Оба прогона передают 13 значений. `hide()` исключает синхронный fusion с диапазоном. В прямой связке `range().limitRate()` на 3.9.0 оператор может считывать элементы из очереди источника. Вставленный зонд сам способен поменять согласование fusion, поэтому журнал изменённой цепочки не доказывает ту же трассу прямой.

---

## Q30. (!) Какие Schedulers существуют в Project Reactor?

`Scheduler` планирует выполнение задач и служит источником времени. Он может использовать текущий поток, пул или отдельный поток на задачу. Блокирующая операция на общем `parallel` отнимает ресурс у других вычислений.

| Scheduler | Описание | Применение |
|-----------|----------|------------|
| `Schedulers.immediate()` | Текущий поток | Синхронный код, тесты |
| `Schedulers.single()` | Один переиспользуемый поток | Лёгкие асинхронные задачи |
| `Schedulers.parallel()` | `N` потоков (по числу CPU) | CPU-intensive операции |
| `Schedulers.boundedElastic()` | Динамический пул, max 10×CPU потоков + очередь | Блокирующие I/O операции |
| `Schedulers.fromExecutor(e)` | Адаптер над `ExecutorService` | Интеграция с существующим пулом |
| `Schedulers.newSingle(name)` | Новый одиночный поток | Изолированные задачи |
| `Schedulers.newParallel(name)` | Новый параллельный пул | Изолированные параллельные задачи |

Указаны стандартные настройки. У `boundedElastic` ограничены и параллелизм, и очередь. При насыщении задачи могут быть отклонены. Начиная с Reactor 3.6 на Java 21+ свойство `reactor.schedulers.defaultBoundedElasticOnVirtualThreads=true` позволяет использовать виртуальные потоки для общего `boundedElastic()`. Размер пула соединений JDBC по-прежнему ограничивает число одновременных обращений к БД.

```java
// boundedElastic для блокирующих операций
Mono.fromCallable(() -> jdbcRepository.findById(id)) // блокирующий вызов
    .subscribeOn(Schedulers.boundedElastic());

// parallel для CPU-intensive
Flux.range(1, 1000)
    .parallel()
    .runOn(Schedulers.parallel())
    .map(i -> heavyComputation(i))
    .sequential()
    .subscribe();
```

---

## Q31. (!) В чём разница между subscribeOn() и publishOn()?

Оба переключают поток выполнения, но действуют на **разные части цепочки** и в разном направлении. Это одна из самых частых тем на собеседовании, поэтому важно понять механику.

`subscribeOn` планирует подписку на предшествующий участок. У синхронного источника его вычисление обычно произойдёт там же. Порядок важен для побочных действий во время подписки. Ближайший к источнику `subscribeOn` задаёт место подписки на него, а остальные могут добавить переключения. Таймер или внешний обратный вызов может выдавать данные на собственном потоке.

**`publishOn(Scheduler)`** переключает поток **для операторов, идущих после него** (downstream). В отличие от `subscribeOn`, позиция здесь критична, и таких переключателей может быть несколько: каждый `publishOn` начинает новый «участок» цепочки в указанном планировщике.

Короткая мнемоника: `subscribeOn` отвечает на вопрос «**где выполняется** подписка», `publishOn` – «**куда переключиться** дальше по ходу».

```java
// Reactor 3.9.0. Отметьте имена потоков у трёх зондов.
// Направления в цепочке: подписка от подписчика к источнику,
// сигналы данных от источника к подписчику.
Flux.just(1, 2, 3)
    .doOnSubscribe(s -> log("subscription"))
    .doOnNext(v -> log("first"))
    .subscribeOn(Schedulers.boundedElastic())
    .publishOn(Schedulers.parallel())
    .doOnNext(v -> log("second"))
    .subscribe();
```

```
subscribeOn влияет на: [SOURCE] → [op1] → [op2] → subscribeOn → [op3]
                        ↑ меняет поток здесь

publishOn влияет на:  [SOURCE] → [op1] → publishOn → [op2] → [op3]
                                           ↑ меняет поток отсюда и дальше
```

```java
Flux.just(1, 2, 3)
    .map(i -> i * 2)                          // Поток: boundedElastic (из subscribeOn)
    .subscribeOn(Schedulers.boundedElastic()) // Устанавливает поток для источника
    .publishOn(Schedulers.parallel())         // Меняет поток для следующих операторов
    .map(i -> i + 1)                          // Поток: parallel
    .subscribe(System.out::println);          // Поток: parallel

// Практический паттерн: блокирующий источник + неблокирующая обработка
Mono.fromCallable(() -> blockingDbCall())
    .subscribeOn(Schedulers.boundedElastic()) // чтение в отдельном потоке
    .publishOn(Schedulers.parallel())         // обработка в другом потоке
    .map(this::processResult);
```

В первом опыте подписка и первый зонд работают на `boundedElastic`, второй зонд на `parallel`. У `Mono.delay(delay, timer)` задержанное значение выдаёт заданный `timer`, даже если подписку перенесли на другой worker. Чтобы проверить границу `publishOn`, поместите синхронную работу в фабрику `Mono.defer(() -> Mono.just(blockingDbCall()))`. Один `publishOn` после такой фабрики не переносит её вызов. У прямого `Mono.fromCallable(...).publishOn(...)` в Reactor 3.9.0 есть специализация `MonoSubscribeOnCallable`, которая планирует сам вызов.

---

## Q32. Что такое ParallelFlux и когда его использовать?

`ParallelFlux` представляет несколько логических каналов (rails). `parallel(4)` распределяет элементы по четырём каналам. Для параллельной обработки синхронных вычислений назначьте `runOn` с достаточным числом рабочих потоков. На одном рабочем потоке задачи будут конкурировать за одну очередь.

`sequential()` объединяет каналы в обычный `Flux`. Исходный порядок при этом не гарантируется. Если он важен, рассмотрите `flatMapSequential` с запланированными отдельно вычислениями.

```java
// Параллельная обработка элементов
Flux.range(1, 100)
    .parallel(4)                    // 4 рельсы (по умолчанию = CPU count)
    .runOn(Schedulers.parallel())   // указываем Scheduler
    .map(i -> heavyComputation(i))  // выполняется параллельно
    .sequential()                   // обратно в обычный Flux
    .subscribe(System.out::println);

// Параллельная обработка с агрегацией
Flux<Integer> result = Flux.range(1, 1000)
    .parallel()
    .runOn(Schedulers.parallel())
    .filter(i -> i % 2 == 0)
    .map(i -> i * i)
    .sequential()
    .reduce(0, Integer::sum)
    .flux();
```

**`ParallelFlux` vs `flatMap` + `Scheduler`:**
- `ParallelFlux` – явное распределение данных по фиксированному числу рельс; параллелизм предсказуем и ограничен числом рельс. Хорош для CPU-bound обработки большого набора элементов.
- `flatMap` + `Scheduler` – гибче (степень конкурентности задаётся параметром `concurrency`), но параллелизм менее жёстко предсказуем. Привычнее для I/O-bound задач, где каждый элемент порождает асинхронный запрос.

**Эмпирическое правило:** тяжёлые вычисления над коллекцией – `parallel().runOn(...)`; множество независимых асинхронных запросов – `flatMap`.

---

## Q33. (!) Что такое Context в Project Reactor?

**`Context`** – неизменяемая (immutable) карта пар ключ-значение, привязанная к **подписке** (а не к потоку). Это реактивная замена `ThreadLocal`.

**Почему не `ThreadLocal`.** В реактивном коде один логический поток данных свободно «перескакивает» между потоками ОС (через `publishOn`/`subscribeOn`), поэтому `ThreadLocal` теряется на границе потоков. `Context` же привязан к подписке и путешествует вместе с ней независимо от того, какой поток сейчас выполняет операторы.

**Ключевые особенности:**
- Распространяется **снизу вверх** – от `subscriber` к `source` (upstream). Это контринтуитивно, но логично: контекст пишется при подписке (внизу) и должен быть виден операторам выше, которые исполнятся уже после подписки.
- **Неизменяем:** `put()` не меняет карту, а возвращает новый `Context`.
- Читается через `Mono.deferContextual()` / `Flux.deferContextual()` или оператор `transformDeferredContextual()`.

```java
// Две подписки выполняются на одном worker. Журнал изначально пуст.
Mono<String> id = Mono.deferContextual(ctx -> Mono.just(ctx.get("id")));
id.contextWrite(Context.of("id", "X")).subscribe(log::add);
id.contextWrite(Context.of("id", "Y")).subscribe(log::add);
// Сравните значения в журнале и момент чтения.
```

```
Source ←--- Context --- Operator ←--- Context --- Subscriber
       (Context читается здесь)              (Context пишется здесь)
```

**Типичное применение:** сквозные данные запроса – `userId`, `traceId`, `locale`, токен авторизации, – которые нужны глубоко в цепочке, но которые не хочется тащить параметром через каждый метод.

---

## Q34. Как записывать и читать данные из Context?

**Запись** – оператором `contextWrite()`, **чтение** – через `deferContextual()` или `transformDeferredContextual()`. Из-за того что `Context` идёт снизу вверх, есть важное правило размещения: `contextWrite()` должен стоять в цепочке **ниже** (то есть позже) тех операторов, которые этот контекст читают. Запись создаёт контекст для операторов между собой и источником. Чтение ниже записи получает контекст своей стороны подписки.

```java
Mono<String> read = Mono.deferContextual(ctx ->
    Mono.just(ctx.getOrDefault("traceId", "missing")));
read.contextWrite(Context.of("traceId", "q-42")).subscribe(log::add);
read.subscribe(log::add);
// Обе подписки сделаны отдельно. Какие значения получит log?
```

```java
// Запись – при подписке через contextWrite()
Mono<String> result = service.process()
    .contextWrite(ctx -> ctx.put("userId", "user-123"))
    .contextWrite(ctx -> ctx.put("traceId", UUID.randomUUID().toString()));

// Чтение – через deferContextual()
Mono<String> withContext = Mono.deferContextual(ctx -> {
    String userId = ctx.get("userId");
    return userService.findUser(userId);
});

// Чтение – через transformDeferredContextual()
Flux<String> data = sourceFlux
    .transformDeferredContextual((flux, ctx) ->
        flux.map(item -> ctx.getOrDefault("prefix", "") + item));

// Полный пример – MDC-логирование
public Mono<Response> handle(Request request) {
    return processRequest(request)
        .contextWrite(ctx -> ctx
            .put("traceId", request.getTraceId())
            .put("userId", request.getUserId()));
}

// В глубине цепочки читаем без явной передачи:
Mono<String> loggedOperation() {
    return Mono.deferContextual(ctx ->
        Mono.fromCallable(() -> {
            String previous = MDC.get("traceId");
            try {
                MDC.put("traceId", ctx.getOrDefault("traceId", "unknown"));
                return doWork();
            } finally {
                if (previous == null) MDC.remove("traceId");
                else MDC.put("traceId", previous);
            }
        })
    );
}
```

Две подписки в первом опыте дают `q-42` и `missing`. Неизменяемость `Context` относится к карте. Само значение по ключу может быть изменяемым объектом.

---

## Q35. (!) В чём разница между Cold и Hot publisher?

Разница в том, **привязана ли генерация данных к подписке**.

**Холодный источник** запускает работу отдельно для каждого подписчика. Повторный HTTP-запрос может вернуть уже другие данные. Отдельная подписка не гарантирует глубокую копию результата.

**Горячий источник** может разделять один запуск или уже полученные данные. У трансляции без истории поздний подписчик пропустит прошлые события. `replay` или `cache` позволяют вернуть ему сохранённые значения.

```text
Сценарий A. Каждая подписка запускает свой источник 1, 2, 3, 4, 5.
В двух запусках одинаковые интервалы. B подписывается позже A.

Сценарий B. Один уже работающий источник 1, 2, 3, 4, 5 без replay.
A подключается до 1, B подключается между 2 и 3.
Посчитайте запуски и значения для каждого потребителя.
```

```
Cold publisher:
  Subscriber A ----подписался----> [1, 2, 3, 4, 5] (с начала)
  Subscriber B ----подписался----> [1, 2, 3, 4, 5] (с начала)

Hot publisher (поток уже идёт):
  Время: --------[1]---[2]---[3]---[4]---[5]------
  Sub A подписался в начале:  [1, 2, 3, 4, 5]
  Sub B подписался после [2]: [3, 4, 5] (1 и 2 пропущены)
```

```java
// Cold – HTTP-запрос (каждая подписка = новый запрос)
Mono<Response> coldMono = webClient.get().retrieve().bodyToMono(Response.class);

// Hot – WebSocket, Kafka-топик, UI-события
Flux<StockPrice> hotFlux = stockService.priceStream(); // уже работает
```

По одному типу `Flux` или `Mono` режим не определить. `just` захватывает значение при сборке, `defer` вызывает фабрику при подписке. `share` может разделять выполнение только на время присутствия подписчиков.

---

## Q36. Как преобразовать Cold publisher в Hot?

Превратить Cold в Hot – значит сделать поток **мультикастовым**: один запуск источника, общий для всех подписчиков. Способы различаются тем, **когда источник стартует** и **что видят опоздавшие** подписчики:

- `share()` – самый простой мультикаст: стартует при первой подписке, останавливается при последней (под капотом – `publish().refCount(1)`);
- `publish().connect()` – ручной контроль момента старта;
- `publish().autoConnect(n)` – старт автоматически при `n` подписчиках;
- `publish().refCount(n)` подключается при наличии n активных подписчиков и отключается после ухода последнего. `autoConnect(n)` считает подписки и сам соединение при уходе слушателей не закрывает.
- `cache()` запоминает и значения, и завершение или ошибку. Для бесконечного источника задайте размер истории или время хранения.

```java
Flux<String> coldFlux = Flux.interval(Duration.ofMillis(500))
    .map(i -> "item-" + i);

// Способ 1: share() – multicast + автоподключение
Flux<String> hotFlux = coldFlux.share();
// Первая подписка активирует источник, последняя отменяет

// Способ 2: publish().connect() – ручное управление
ConnectableFlux<String> connectable = coldFlux.publish();
connectable.subscribe(sub1); // не запускает ещё
connectable.subscribe(sub2); // не запускает ещё
connectable.connect();       // запускает источник для всех

// Способ 3: publish().autoConnect(n) – автозапуск при n подписчиках
Flux<String> autoHot = coldFlux.publish().autoConnect(2);
// Запустится, когда подпишутся 2 подписчика

// Способ 4: publish().refCount(n) – autoConnect + автоотключение
Flux<String> refCounted = coldFlux.publish().refCount(1);
// Запускается при 1 подписчике, останавливается когда их 0

// Способ 5: cache() – replay + hot (кэширует все элементы)
Flux<String> cached = coldFlux.cache();
Flux<String> cached3 = coldFlux.cache(3); // последние 3 элемента
```

---

## Q37. Что такое ConnectableFlux?

`ConnectableFlux` отделяет регистрацию подписчиков от подключения к источнику. `publish()` позволяет разделить живой поток, `replay(n)` дополнительно хранит историю. Можно вызвать `connect()` вручную или настроить автоматическое подключение. При `publish` подписчик без спроса может задержать выдачу остальным.

**Зачем нужна задержка через `connect()`.** Она позволяет сначала подписать всех потребителей, а уже потом одним вызовом запустить поток – так гарантируется, что никто из них не пропустит начальные элементы. Это тонкий контроль над моментом старта, которого нет у `share()`.

```java
// Прогон останавливается, пока source активен, после первого тика.
Flux<Long> source = Flux.interval(Duration.ofSeconds(1)).take(5);
ConnectableFlux<Long> connectable = source.publish();

connectable.subscribe(v -> System.out.println("A: " + v),
    ex -> System.out.println("A: " + ex));
connectable.subscribe(v -> System.out.println("B: " + v),
    ex -> System.out.println("B: " + ex));
Disposable connection = connectable.connect();

// Вызывается при остановке сервиса.
Runnable stop = connection::dispose;
```

В этом опыте активный `publish()` при общем отключении отменяет upstream и передаёт оставшимся подписчикам `CancellationException("Disconnected")`. Для индивидуальной остановки освобождают дескриптор конкретной подписки. Активный подписчик с нулевым спросом может задержать общую выдачу.

Методы `ConnectableFlux`:
- `connect()` – запуск, возвращает `Disposable`
- `autoConnect(n)` – автозапуск при `n` подписчиках
- `refCount(n)` – автозапуск/автоостановка

---

## Q38. Какие операторы для работы со временем предоставляет Project Reactor?

`interval` создаёт тики, `delayElements` откладывает значения, `delaySubscription` переносит подписку. `timeout` ограничивает ожидание. `elapsed` измеряет интервал от подписки или предыдущего значения, `timestamp` добавляет метку времени. Чтение часов само по себе не переключает поток. В Reactor 3.9.0 обычные перегрузки `interval` и `delayElements` используют `Schedulers.parallel()`. Для таймеров есть перегрузки с явным планировщиком. В первом опыте `delayElements` подписывается сразу, выдаёт a на 500 мс, b на 1000 мс. `delaySubscription` подписывается на 500 мс, синхронный источник выдаёт a и b в этот же момент.

```java
// Reactor 3.9.0. Источник синхронный, два независимых прогона.
// На виртуальной шкале фиксируем подписку и значения.
Flux<String> source = Flux.just("a", "b")
    .doOnSubscribe(s -> record("subscribe"));
source.delayElements(Duration.ofMillis(500))
    .doOnNext(value -> record(value));
source.delaySubscription(Duration.ofMillis(500))
    .doOnNext(value -> record(value));
// Сравните также форму результатов source.elapsed() и source.timestamp().
```

```java
// interval – периодический поток
Flux<Long> ticks = Flux.interval(Duration.ofSeconds(1)); // 0, 1, 2, 3...

// delayElements – задержка между каждым элементом
Flux.just("a", "b", "c")
    .delayElements(Duration.ofMillis(500));

// delaySubscription – задержка перед подпиской
Flux.range(1, 5)
    .delaySubscription(Duration.ofSeconds(2));

// delay – Mono: задержка перед эмиссией
Mono.just("result")
    .delayElement(Duration.ofSeconds(1));

// timeout – прерывает если нет элементов за указанное время
Mono<String> withTimeout = apiCall()
    .timeout(Duration.ofSeconds(5));

// timeout с fallback
Mono<String> withFallback = apiCall()
    .timeout(Duration.ofSeconds(5), Mono.just("fallback"));

// elapsed – добавляет время с последнего элемента
Flux.interval(Duration.ofMillis(100))
    .elapsed() // Flux<Tuple2<Long, Long>> – (прошло мс, значение)
    .take(5)
    .subscribe(t -> System.out.println(t.getT1() + "ms: " + t.getT2()));

// timestamp – добавляет timestamp
Flux.just("a", "b").timestamp();
// Flux<Tuple2<Long, String>> – (Unix ms, значение)
```

---

## Q39. Что делает оператор timeout()?

**`timeout(Duration)`** – страховка от «зависания»: если очередной элемент не пришёл за отведённое время, оператор прерывает ожидание, отменяет подписку на источник и сигнализирует `TimeoutException`.

Первый срок начинается с подписки. У `Flux` каждый `onNext` запускает новый отсчёт. Поток с элементами каждые четыре секунды может работать часами при `timeout(Duration.ofSeconds(5))`. Если раньше срока пришло завершение или ошибка, ожидание заканчивается. На показанном открытом источнике видны A и B, затем `TimeoutException` на 13-й секунде. Альтернативный источник в перегрузке с резервом заменяет ошибку таймаута.

```java
// Reactor 3.9.0. Достаточный спрос, виртуальная шкала от подписки.
Flux<String> source = Flux.just("A", "B")
    .delayElements(Duration.ofSeconds(4))
    .concatWith(Flux.never());
Flux<String> result = source.timeout(Duration.ofSeconds(5));
// Исходные A и B приходят на 4-й и 8-й секунде. Источник остаётся открыт.
// Проследите выдачу и terminal у result. Используется перегрузка с одним аргументом.
```

```java
// Базовый timeout
Mono<User> user = userService.findById(id)
    .timeout(Duration.ofSeconds(3));

// Timeout с fallback вместо ошибки
Mono<User> userWithFallback = userService.findById(id)
    .timeout(Duration.ofSeconds(3), Mono.just(User.anonymous()));

// timeout для Flux – таймаут ожидания КАЖДОГО следующего элемента
Flux<Data> stream = dataSource.stream()
    .timeout(Duration.ofSeconds(5)); // 5 сек на каждый элемент

// Обработка TimeoutException
Mono<Response> result = apiCall()
    .timeout(Duration.ofSeconds(2))
    .onErrorResume(TimeoutException.class,
        ex -> Mono.just(Response.timeout()));
```

---

## Q40. (!) Что такое StepVerifier и как его использовать?

**`StepVerifier`** – основной инструмент тестирования реактивных потоков из модуля `reactor-test`. Идея проста: вы описываете **ожидаемый сценарий** сигналов (`onNext` со значениями, затем `onComplete` или `onError`), а `StepVerifier` подписывается на поток и пошагово сверяет реальность с ожиданием.

Сравнение объектов `Flux` не проверяет доставленные сигналы. `verify()` подписывается и сверяет сценарий до ожидаемого завершения, ошибки или отмены. После возврата из подписки `verify(Duration)` ограничивает реальное ожидание сценария. В Reactor Test 3.9.0 вызов подписки происходит до ограниченного ожидания. Если синхронная фабрика или `subscribe` не возвращает управление, такой лимит сам по себе не прервёт зависание.

```java
Flux<Integer> input = Flux.just(1, 9, 3);
var check = StepVerifier.create(input)
    .expectNext(1, 2, 3)
    .expectComplete();
// Сравните состояние до вызова check.verify() и после него.
// Повторите опыт с expectNextCount(3) вместо expectNext(1, 2, 3).
```

```java
// Зависимость
// testImplementation 'io.projectreactor:reactor-test'

// Базовое использование
@Test
void testFlux() {
    Flux<Integer> flux = Flux.just(1, 2, 3);

    StepVerifier.create(flux)
        .expectNext(1)
        .expectNext(2, 3)        // можно несколько сразу
        .expectComplete()
        .verify();               // запускает и ждёт завершения
}

// Проверка ошибки
@Test
void testError() {
    Mono<String> failingMono = Mono.error(new RuntimeException("oops"));

    StepVerifier.create(failingMono)
        .expectErrorMessage("oops")
        .verify();
}

// Более детальная проверка ошибки
StepVerifier.create(Mono.error(new RuntimeException("oops")))
    .expectErrorMatches(ex ->
        ex instanceof RuntimeException && ex.getMessage().equals("oops"))
    .verify();

// Проверка с условием на элемент
StepVerifier.create(userFlux)
    .expectNextMatches(user -> user.isActive())
    .expectNextCount(4)          // следующие 4 без проверки содержимого
    .expectComplete()
    .verify(Duration.ofSeconds(5)); // с таймаутом

// Потребление N элементов и завершение вручную
StepVerifier.create(Flux.range(1, 100))
    .expectNextCount(10)
    .thenCancel()               // отменяем после 10 элементов
    .verify();
```

---

## Q41. Как тестировать потоки, зависящие от времени?

**Проблема.** Поток с `interval(1h)` или `timeout(5s)` в обычном тесте заставил бы тест реально ждать – час или пять секунд. Это недопустимо.

`StepVerifier.withVirtualTime` устанавливает виртуальный планировщик перед вызовом фабрики. `thenAwait` продвигает часы, `expectNoEvent` заодно проверяет отсутствие сигналов. Подписка тоже считается событием. Виртуальные часы не ускорят сетевой запрос, `Thread.sleep` или заранее созданный независимый планировщик.

```java
// Два независимых теста в Reactor Test 3.9.0.
Mono<Long> timer = Mono.delay(Duration.ofHours(1));
var a = StepVerifier.withVirtualTime(() -> timer);
var b = StepVerifier.withVirtualTime(() -> Mono.delay(Duration.ofHours(1)));
// В каждом сценарии verifier получает подписку, часы продвигаются
// на час. Как сработает ожидание первого значения при проверке?
```

```java
// Без виртуального времени три тика займут три часа.
// Flux.interval(Duration.ofHours(1)).take(3)

// С виртуальным временем – мгновенно
@Test
void testWithVirtualTime() {
    StepVerifier.withVirtualTime(() ->
            Flux.interval(Duration.ofHours(1)).take(3))
        .expectSubscription()
        .expectNoEvent(Duration.ofMinutes(59))
        .thenAwait(Duration.ofMinutes(1))
        .expectNext(0L)
        .thenAwait(Duration.ofHours(1))     // перематываем ещё 1 час
        .expectNext(1L)
        .thenAwait(Duration.ofHours(1))
        .expectNext(2L)
        .expectComplete()
        .verify();
}

// Тестирование timeout
@Test
void testTimeout() {
    StepVerifier.withVirtualTime(() ->
            Mono.never()
                .timeout(Duration.ofSeconds(5)))
        .expectSubscription()
        .thenAwait(Duration.ofSeconds(5))
        .expectError(TimeoutException.class)
        .verify();
}
```

Продвижение виртуальных часов управляет таймерами подменённого планировщика. `verify(Duration)` задаёт реальный предел ожидания после возврата из подписки, как в Q40.

**Подводный камень:** в `withVirtualTime()` поток передаётся именно `Supplier`-ом (лямбдой `() -> ...`), а не готовым значением. Это не прихоть API: `StepVerifier` должен сначала установить виртуальный планировщик, и только затем собрать поток внутри лямбды – иначе операторы захватят реальный планировщик и виртуальное время не сработает.

---

## Q42. Что такое TestPublisher?

**`TestPublisher<T>`** – управляемый источник из `reactor-test`: в тесте вы **вручную** решаете, когда и какой сигнал отправить (`next`, `error`, `complete`). Это противоположность готовому `Flux.just(...)`, где последовательность фиксирована заранее.

**Когда нужен.** Когда тестируется реакция на **точную хореографию** событий: «пришло два элемента, затем ошибка», «долгая пауза, потом завершение». Также `TestPublisher.createNoncompliant(...)` умеет намеренно **нарушать** спецификацию `Reactive Streams` (например, слать `null`) – чтобы проверить, как ваш код держит удар от некорректного источника.

```java
TestPublisher<Integer> input = TestPublisher.create();
Flux<Integer> chain = input.flux().map(n -> n * 10);
var scenario = StepVerifier.create(chain, 2)
    .then(() -> input.next(1, 2))
    .then(() -> input.error(new IllegalStateException("failure")));
// Какой выход нужно проверить? Повторите с onErrorReturn(-1)
// и дополнительным request(1) для резерва.
```

```java
@Test
void testWithTestPublisher() {
    TestPublisher<String> publisher = TestPublisher.create();

    StepVerifier.create(publisher.flux()
            .map(String::toUpperCase))
        .then(() -> publisher.next("hello"))    // эмитируем элемент
        .expectNext("HELLO")
        .then(() -> publisher.next("world"))
        .expectNext("WORLD")
        .then(publisher::complete)              // завершаем
        .expectComplete()
        .verify();
}

// TestPublisher для тестирования обработки ошибок
@Test
void testErrorHandling() {
    TestPublisher<Integer> publisher = TestPublisher.create();

    StepVerifier.create(publisher.flux()
            .onErrorReturn(-1))
        .then(() -> publisher.next(1, 2))
        .expectNext(1, 2)
        .then(() -> publisher.error(new RuntimeException("test error")))
        .expectNext(-1)
        .expectComplete()
        .verify();
}

// Nonconforming publisher – нарушает Reactive Streams spec (для тестирования устойчивости)
TestPublisher<String> nonConforming = TestPublisher.createNoncompliant(
    TestPublisher.Violation.ALLOW_NULL);
```

---

## Q43. (!) Как отлаживать реактивные цепочки в Project Reactor?

**Главная сложность отладки.** Сборка цепочки и её выполнение разнесены во времени: операторы создаются в одном месте, а ошибка возникает позже, при подписке, в другом потоке. Поэтому стандартный стек-трейс показывает внутренности `Reactor`, а не ту строку вашего кода, где «настоящая» проблема. `Reactor` даёт несколько инструментов, чтобы вернуть в трейс смысл:

**1. `log()` – логирование всех сигналов:**
```java
Flux.just(1, 2, 3)
    .log("MyFlux") // логирует onSubscribe, request, onNext, onComplete
    .map(i -> i * 2)
    .log("AfterMap")
    .subscribe();
```

**2. `checkpoint()` – именованная точка для стек-трейсов:**
```java
Flux.just(1, 2, 3)
    .map(i -> i / 0) // ArithmeticException
    .checkpoint("after-map") // добавляет к стек-трейсу
    .subscribe(System.out::println, Throwable::printStackTrace);
```

**3. `Hooks.onOperatorDebug()` – полные стек-трейсы для всех операторов:**
```java
// В тестах или при запуске (влияет на производительность!)
Hooks.onOperatorDebug();

// Для инструментирования байткода есть ReactorDebugAgent.
// ReactorDebugAgent.init();
```

**4. `doOnEach()` – полный трейсинг каждого сигнала:**
```java
Flux.just(1, 2, 3)
    .doOnEach(signal -> {
        if (signal.isOnNext()) log.debug("Next: {}", signal.get());
        if (signal.isOnError()) log.error("Error", signal.getThrowable());
    });
```

---

## Q44. Что такое checkpoint() и как он помогает при отладке?

`checkpoint(description)` добавляет метку к диагностике ошибки, которая прошла через этот оператор от источника к подписчику. Если деление упало в `map`, ошибку увидит метка после него. Метка перед `map` её не увидит.

Описание без полного стека дешевле, чем захват стека при сборке. Для точного места вызова используйте `checkpoint()` или `checkpoint("division", true)`. Диагностика прикрепляется как подавленное исключение. Одного `getMessage()` для её просмотра недостаточно.

```java
Flux.just(1, 2, 0, 3)
    .map(i -> 10 / i)
    .subscribe(System.out::println, Throwable::printStackTrace);

Flux.just(1, 2, 0, 3)
    .checkpoint("before-division")
    .map(i -> 10 / i)
    .checkpoint("after-division")
    .subscribe(System.out::println, Throwable::printStackTrace);
```

В обоих прогонах значения 10 и 5 сменяются `ArithmeticException`. Во втором в подавленной диагностике присутствует `after-division`. Для принудительного стека сборки используйте `checkpoint("division", true)`.

```java
Flux.just(1, 0).map(i -> 10 / i).checkpoint("division", true);
```

---

## Q45. Что такое Hooks и как использовать Hooks.onOperatorDebug()?

**`Hooks`** – класс для **глобальной** настройки поведения `Reactor`. В отличие от точечных `log()`/`checkpoint()`, хуки влияют сразу на все операторы во всём приложении и позволяют централизованно перехватывать диагностические события.

**`Hooks.onOperatorDebug()`** включает сбор полного стек-трейса сборки для **каждого** оператора. Это мощно, но дорого: на каждом операторе захватывается стек, что заметно бьёт по производительности. Поэтому его держат включённым только при отладке.

Включайте диагностику до сборки изучаемой цепочки. Сброс влияет на будущую сборку. `onErrorDropped` и `onNextDropped` предназначены для сигналов, которые уже нельзя доставить, например после завершения. Для освобождения ресурсов штатно отфильтрованных значений у поддерживающих операторов есть `doOnDiscard`.

```java
Hooks.onOperatorDebug();
try {
    Flux.just(1, 0).map(i -> 10 / i)
        .subscribe(System.out::println, Throwable::printStackTrace);
} finally {
    Hooks.resetOnOperatorDebug();
}

// Перехват ошибок для глобального логирования
Hooks.onErrorDropped(ex -> log.error("Unhandled error in Reactor", ex));

// Перехват отброшенных элементов
Hooks.onNextDropped(item -> log.warn("Dropped item: {}", item));

// Альтернатива для продакшена – ReactorDebugAgent (Java Agent)
// В pom.xml: io.projectreactor:reactor-tools
// В коде:
ReactorDebugAgent.init();
// ИЛИ через командную строку:
// -javaagent:reactor-tools.jar
```

`ReactorDebugAgent` из `reactor-tools` инструментирует байткод. Инициализируйте его до загрузки прикладных классов. Покрытие и накладные расходы стоит измерить на своём приложении.

---

## Q46. (!) Как Project Reactor интегрируется со Spring WebFlux?

WebFlux понимает `Mono` и `Flux` как асинхронные результаты. Контроллер возвращает цепочку. Подпиской и записью HTTP-ответа управляет фреймворк. Потоковую выдачу определяют также медиатип и кодек. Для событий выберите `text/event-stream`. Реактивный тип результата сам по себе не делает вызов JDBC неблокирующим.

**Контроллеры** возвращают `Mono`/`Flux`:
```java
@RestController
public class UserController {

    @GetMapping("/users/{id}")
    public Mono<User> getUser(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping("/users")
    public Flux<User> getUsers() {
        return userService.findAll();
    }

    // Server-Sent Events
    @GetMapping(value = "/users/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<User> streamUsers() {
        return userService.findAll()
            .delayElements(Duration.ofMillis(100));
    }
}
```

**`WebClient`** – реактивный HTTP-клиент:
```java
WebClient client = WebClient.create("http://api.example.com");

Mono<User> user = client.get()
    .uri("/users/{id}", id)
    .retrieve()
    .bodyToMono(User.class);
```

**`R2DBC`** – реактивный доступ к БД:
```java
public interface UserRepository extends ReactiveCrudRepository<User, Long> {
    Flux<User> findByActiveTrue();
    Mono<User> findByEmail(String email);
}
```

**Обработка ошибок** через `@ExceptionHandler`:
```java
@ExceptionHandler(UserNotFoundException.class)
public Mono<ResponseEntity<ErrorResponse>> handleNotFound(UserNotFoundException ex) {
    return Mono.just(ResponseEntity.notFound().build());
}
```

---

## Q47. Почему нельзя вызывать block() в WebFlux-приложении?

`block()` создаёт подписку и синхронно ждёт результат. В обработчике WebFlux это особенно опасно на потоке цикла событий. Например, на Reactor Netty один такой поток обслуживает множество соединений. Его остановка задерживает другие запросы.

Если получение результата требует работы того же занятого потока, возможно взаимное ожидание. Некоторые блокирующие операции Reactor обнаруживает раньше и отклоняет.

```java
// Три тела для одного обработчика на потоке Reactor Netty.
// findById возвращает Mono<User>; transform не блокирует.
Mono<User> a(Long id) {
    return Mono.just(transform(userService.findById(id).block()));
}
Mono<User> b(Long id) {
    return Mono.just(transform(userService.findById(id)
        .subscribeOn(Schedulers.boundedElastic()).block()));
}
Mono<User> c(Long id) {
    return userService.findById(id).map(this::transform);
}
```

```java
// НЕПРАВИЛЬНО – вызов block() в reactive chain
@GetMapping("/users/{id}")
public Mono<User> getUser(@PathVariable Long id) {
    User user = userService.findById(id).block(); // ДЕДЛОК ВОЗМОЖЕН!
    return Mono.just(transform(user));
}

// ПРАВИЛЬНО – полная реактивная цепочка
@GetMapping("/users/{id}")
public Mono<User> getUser(@PathVariable Long id) {
    return userService.findById(id)
        .map(this::transform);
}

// Если нужна блокирующая операция – изолируем в boundedElastic
Mono<Result> result = Mono.fromCallable(() -> blockingOperation())
    .subscribeOn(Schedulers.boundedElastic());
```

При попытке блокирующего ожидания на потоке с признаком `NonBlocking` сам Reactor может выбросить `IllegalStateException`. Эта защита не обнаруживает произвольный JDBC-вызов. Перенос подписки через `subscribeOn` не меняет поток, на котором вызывается `block()`. Возвращайте цепочку фреймворку. Для неизбежного синхронного вызова ограничьте конкурентность и выделите ресурс через `boundedElastic`.

---

## Q48. (!) Как пробросить `ThreadLocal`-контекст в реактивную цепочку (context-propagation)?

В реактивном коде операторы выполняются на разных потоках, поэтому обычный `ThreadLocal` (MDC для логов, `SecurityContext`, контекст трейсинга) «теряется» между шагами. Решение – библиотека `io.micrometer:context-propagation`, мост между `ThreadLocal` и `Reactor Context`.

Механизм:

- `ThreadLocalAccessor` – описывает, как читать/писать конкретный `ThreadLocal`; регистрируется в `ContextRegistry`.
- `ContextSnapshot` – захватывает значения зарегистрированных `ThreadLocal` и восстанавливает их вокруг выполнения.

Начиная с Reactor 3.5 для интеграции с Micrometer доступен `contextCapture`. Он считывает зарегистрированные значения с потока подписки и помещает их в контекст для вышестоящих операторов. В стандартном режиме восстановление ограничено, в частности операторами `handle` и `tap`. Автоматический режим доступен с 3.5.3 для новых подписок.

```java
// Reactor 3.9.0 и io.micrometer:context-propagation 1.1.1.
// Сборка и subscribe выполняются на одном вызывающем потоке.
ThreadLocal<String> trace = new ThreadLocal<>();
ContextRegistry.getInstance().registerThreadLocalAccessor(
    "traceId", trace::get, trace::set, trace::remove);
Hooks.enableAutomaticContextPropagation();
try {
    trace.set("A");
    Mono<String> result = Mono.delay(Duration.ofMillis(10), Schedulers.parallel())
        .map(tick -> trace.get())
        .contextCapture();
    trace.set("B");
    result.subscribe(System.out::println, Throwable::printStackTrace);
} finally {
    trace.remove();
}
```

Регистрацию и глобальный хук выполняют один раз при старте. В примере до `contextCapture` подписка доходит на вызывающем потоке со значением B. После сборки с A обработчик таймера всё равно читает B благодаря восстановлению на другом потоке. Для изолированного теста снимите глобальный хук и регистрацию после завершения подписки. Реактивный код может читать значение напрямую из `ContextView` через `deferContextual(ctx -> Mono.just(ctx.get("traceId")))`, если чтение расположено выше записи или захвата. Если значение изначально известно в реактивной цепочке, запишите его через `contextWrite`. Для реактивного контекста Spring Security есть `ReactiveSecurityContextHolder`. Копировать весь контекст безопасности в произвольный поток не требуется.

---

## See also

- [RxJava](rxjava-interview.md) – альтернативная реактивная библиотека, похожая концепция `Observable`/`Flowable`
- [Spring WebFlux](../frameworks/spring/spring-webflux-interview.md) – реактивный веб-стек на основе `Project Reactor`
- [Java Concurrency](../programming-languages/java/java-concurrency-interview.md) – основы многопоточности и асинхронного программирования в `Java`
- [Java Stream API](../programming-languages/java/java-stream-interview.md) – синхронный аналог для работы с коллекциями, схожий API
- [Apache Kafka](../messaging/kafka-interview.md) – типичный источник данных для реактивных приложений
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) – экосистема, в которой используется `Spring WebFlux`
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) – сравнение с реактивными репозиториями `R2DBC`
- [Java 8](../programming-languages/java/java-8-interview.md) – `CompletableFuture` как альтернативный подход к асинхронности
- [Kotlin Coroutines](../programming-languages/kotlin/kotlin-coroutines-interview.md) – сравнение с корутинами как альтернативой реактивному программированию
- [Распределённые системы](../architecture/distributed-systems-interview.md) – реактивное программирование в контексте микросервисов

- [Reactive Patterns](reactive-patterns-interview.md)
- [Reactive Streams](reactive-streams-interview.md)
- [Тестирование реактивного кода](reactive-testing-interview.md)
- [RxJava](rxjava-interview.md)
- [Spring WebFlux](webflux-interview.md)
- [AI Agents](../ai-ml/ai-agents-interview.md)
- [Cats Effect и ZIO](../programming-languages/scala/scala-effects-interview.md) – эффект-системы Scala с fibers и structured concurrency
