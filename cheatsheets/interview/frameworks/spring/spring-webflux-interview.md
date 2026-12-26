---
title: "Вопросы на собеседовании: Spring WebFlux"
description: "Краткие ответы по Spring WebFlux: Mono / Flux, реактивная модель, WebClient, отличия от MVC, R2DBC."
tags:
  - interview
  - frameworks
  - spring-webflux-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring WebFlux"
  - "Spring WebFlux interview"
  - "Spring WebFlux собеседование"
prerequisites:
  - "[[spring-webflux]]"
next: []
updated: "2026-05-07"
---
# Вопросы на собеседовании: `Spring WebFlux`

Краткие ответы по `Spring WebFlux`: `Mono / Flux`, реактивная модель, `WebClient`, отличия от `MVC`, `R2DBC`.

Краткое введение: `Spring WebFlux` — реактивный веб-стек на `Project Reactor`. На собеседованиях проверяют понимание реактивной модели, `Mono / Flux` и отличий от `Spring MVC`.

## Полезные ссылки

### Официальная документация

- [Spring WebFlux Documentation](https://docs.spring.io/spring-framework/reference/web/webflux.html) — основной справочник по реактивному веб-стеку
- [Project Reactor Reference](https://projectreactor.io/docs/core/release/reference/) — документация Reactor: Mono, Flux, операторы

### Baeldung

- [Guide to Spring WebFlux](https://www.baeldung.com/spring-webflux) — полный туториал по WebFlux
- [Difference Between Flux and Mono](https://www.baeldung.com/java-reactor-flux-vs-mono) — когда использовать Mono, а когда Flux
- [Spring WebClient](https://www.baeldung.com/spring-5-webclient) — реактивный HTTP-клиент: настройка и использование
- [Concurrency in Spring WebFlux](https://www.baeldung.com/spring-webflux-concurrency) — модель потоков, event loop и Schedulers
- [Set a Timeout in Spring WebClient](https://www.baeldung.com/spring-webflux-timeout) — настройка таймаутов и retry в WebClient
- [Using Reactor Mono.cache() for Memoization](https://www.baeldung.com/spring-reactor-mono-cache) — кеширование в реактивных цепочках

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Spring WebFlux**
- [Q1. Что такое `Project Reactor` и `Spring WebFlux`?](#q1-что-такое-project-reactor-и-spring-webflux)
- [Q2. (!) В чем отличие между `Project Reactor` и `Spring WebFlux`?](#q2--в-чем-отличие-между-project-reactor-и-spring-webflux)
- [Q3. (!) Какова архитектура `Project Reactor`?](#q3--какова-архитектура-project-reactor)
- [Q4. (!) Какова архитектура `Spring WebFlux`?](#q4--какова-архитектура-spring-webflux)

**Реактивное программирование**
- [Q5. Что такое реактивное программирование?](#q5-что-такое-реактивное-программирование)
- [Q6. Какие основные принципы реактивного программирования?](#q6-какие-основные-принципы-реактивного-программирования)
- [Q7. (!) Как реализована асинхронность в `Project Reactor`?](#q7--как-реализована-асинхронность-в-project-reactor)
- [Q8. (!) Как реализована асинхронность в `Spring WebFlux`?](#q8--как-реализована-асинхронность-в-spring-webflux)

**Flux, Mono и операторы**
- [Q9. Что такое `Flux` и `Mono` в `Project Reactor`?](#q9-что-такое-flux-и-mono-в-project-reactor)
- [Q10. Какие методы доступны для работы с реактивными потоками в `Spring WebFlux`?](#q10-какие-методы-доступны-для-работы-с-реактивными-потоками-в-spring-webflux)
- [Q11. Как обрабатывать ошибки в `Project Reactor`?](#q11-как-обрабатывать-ошибки-в-project-reactor)
- [Q12. Как обрабатывать ошибки в `Spring WebFlux`?](#q12-как-обрабатывать-ошибки-в-spring-webflux)
- [Q13. Как тестировать реактивные приложения, построенные на `Project Reactor` и `Spring WebFlux`?](#q13-как-тестировать-реактивные-приложения-построенные-на-project-reactor-и-spring-webflux)
- [Q14. Что такое `backpressure` и как с ним работать?](#q14-что-такое-backpressure-и-как-с-ним-работать)

**WebClient и R2DBC**
- [Q15. Чем `WebClient` отличается от `RestTemplate`?](#q15-чем-webclient-отличается-от-resttemplate)
- [Q16. Как использовать `R2DBC` с `Spring Data`?](#q16-как-использовать-r2dbc-с-spring-data)
- [Q17. Что такое `Schedulers` и когда какой использовать?](#q17-что-такое-schedulers-и-когда-какой-использовать)
- [Q18. Как реализовать `Server-Sent Events` (`SSE`) в `WebFlux`?](#q18-как-реализовать-server-sent-events-sse-в-webflux)
- [Q19. Что такое cold и hot publishers?](#q19-что-такое-cold-и-hot-publishers)
- [Q20. Как комбинировать `Mono` и `Flux` (zip, merge, concat)?](#q20-как-комбинировать-mono-и-flux-zip-merge-concat)

**Безопасность и маршрутизация**
- [Q21. Как обеспечить безопасность в `WebFlux` (`Spring Security`)?](#q21-как-обеспечить-безопасность-в-webflux-spring-security)
- [Q22. Что такое `RouterFunction` vs `@RestController`?](#q22-что-такое-routerfunction-vs-restcontroller)
- [Q23. Как валидировать запросы в реактивном стеке?](#q23-как-валидировать-запросы-в-реактивном-стеке)
- [Q24. Когда выбирать `WebFlux` вместо `Spring MVC`?](#q24-когда-выбирать-webflux-вместо-spring-mvc)

**Продвинутые темы**
- [Q25. Как обрабатывать таймауты и retry в реактивных цепочках?](#q25-как-обрабатывать-таймауты-и-retry-в-реактивных-цепочках)
- [Q26. Что такое `Reactor Context` и для чего он нужен?](#q26-что-такое-reactor-context-и-для-чего-он-нужен)
- [Q27. Как тестировать с `StepVerifier`?](#q27-как-тестировать-с-stepverifier)
- [Q28. Как обеспечить транзакционность в `R2DBC`?](#q28-как-обеспечить-транзакционность-в-r2dbc)
- [Q29. Какие метрики и мониторинг для `WebFlux`?](#q29-какие-метрики-и-мониторинг-для-webflux)
- [Q30. Какие best practices для реактивных приложений?](#q30-какие-best-practices-для-реактивных-приложений)

**Реактивная маршрутизация и фильтры**
- [Q31. (!) Как использовать `RouterFunction` для функционального стиля маршрутизации?](#q31--как-использовать-routerfunction-для-функционального-стиля-маршрутизации)
- [Q32. (!) Что такое `WebFilter` и как он работает?](#q32--что-такое-webfilter-и-как-он-работает)
- [Q33. Как реализовать `WebSocket` в `Spring WebFlux`?](#q33-как-реализовать-websocket-в-spring-webflux)
- [Q34. (!) Как настроить реактивный `WebClient` с retry и таймаутами?](#q34--как-настроить-реактивный-webclient-с-retry-и-таймаутами)
- [Q35. Как управлять `WebSession` в реактивном стеке?](#q35-как-управлять-websession-в-реактивном-стеке)
- [Q36. (!) Как интегрировать `R2DBC` с `Spring Data` и получить полностью реактивный стек?](#q36--как-интегрировать-r2dbc-с-spring-data-и-получить-полностью-реактивный-стек)
- [Q37. Какие операторы `Project Reactor` важнее всего знать для собеседования?](#q37-какие-операторы-project-reactor-важнее-всего-знать-для-собеседования)

**WebFlux и современные альтернативы**
- [Q38. Как WebFlux работает совместно с Virtual Threads (Java 21)?](#q38-как-webflux-работает-совместно-с-virtual-threads-java-21)
- [Q39. Как интегрировать Resilience4j с WebFlux?](#q39-как-интегрировать-resilience4j-с-webflux)
- [Q40. Как Spring Security работает в реактивном стеке?](#q40-как-spring-security-работает-в-реактивном-стеке)
- [Q41. Чем R2DBC отличается от JDBC и как использовать ReactiveCrudRepository?](#q41-чем-r2dbc-отличается-от-jdbc-и-как-использовать-reactivecrudrepository)
- [Q42. WebClient vs RestTemplate vs RestClient — когда что выбирать?](#q42-webclient-vs-resttemplate-vs-restclient--когда-что-выбирать)
- [Q43. Как тестировать WebFlux-приложения с WebTestClient и StepVerifier?](#q43-как-тестировать-webflux-приложения-с-webtestclient-и-stepverifier)

## Q1. Что такое `Project Reactor` и `Spring WebFlux`?

Это две связанные технологии для реактивного программирования в `Java`: `Project Reactor` — библиотека, `Spring WebFlux` — построенный на ней веб-фреймворк.

- **Project Reactor** — реактивная библиотека от команды `Spring`. Даёт два базовых типа: `Flux` (поток из нуля и более элементов) и `Mono` (ноль или один элемент), плюс богатый набор операторов для асинхронной обработки данных. Не привязана к вебу — её можно использовать в любом коде.
- **Spring WebFlux** — реактивный веб-модуль Spring Framework. Поддерживает аннотированные и функциональные обработчики, SSE и WebSocket. Пропускная способность зависит от сервера, конфигурации и зависимостей.

Примеры ориентированы на Spring Framework 6.2, Spring Boot 3.5 и Reactor 3.7.

## Q2. (!) В чем отличие между `Project Reactor` и `Spring WebFlux`?

Разница в уровне: Reactor — это библиотека реактивных типов, WebFlux — веб-фреймворк, который её использует.

- **Project Reactor** — самостоятельная библиотека: `Flux`, `Mono`, операторы, реализация спецификации `Reactive Streams`. Не зависит от веба и работает где угодно (сервисы, обработка данных, тесты).
- **Spring WebFlux** — модуль `Spring`, надстройка над Reactor для веб-слоя: аннотированные контроллеры (`@RestController` с возвратом `Mono`/`Flux`) или функциональные маршруты (`RouterFunction`), плюс реактивный `WebClient` для исходящих вызовов.

Аннотация `@GetMapping` объявлена в модуле `spring-web`. Её поддерживают аннотированные контроллеры как Spring MVC, так и Spring WebFlux. [Исходник Spring Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-web/src/main/java/org/springframework/web/bind/annotation/GetMapping.java).

**Как запомнить:** Reactor можно подключить в проект без WebFlux, а WebFlux без Reactor существовать не может — он построен поверх его типов. На собеседовании частая ловушка — путать их или считать одним целым.

## Q3. (!) Какова архитектура `Project Reactor`?

```text
Подписчик готов принять два значения. Какие части контракта передают спрос
и сигналы? Как с этим контрактом связаны типы и операторы Reactor?
```

В основе — спецификация **Reactive Streams** из четырёх интерфейсов:

- **Publisher** — источник данных (в Reactor это `Flux` и `Mono`).
- **Subscriber** — потребитель: получает данные через колбэки `onNext` / `onComplete` / `onError`.
- **Subscription** — связь между ними; через неё подписчик запрашивает данные (`request(n)`) и управляет потоком (`backpressure`).
- **Processor** — одновременно и Publisher, и Subscriber (промежуточное звено).

Сначала собирается цепочка операторов. Подписка связывает источник с подписчиком, а `request(n)` задаёт спрос. `Mono.just(load())` вычисляет `load()` при сборке. `Mono.defer(() -> source())` вызывает фабрику на подписке. Горячий источник может генерировать события независимо от подписки. [Reactor Reference](https://projectreactor.io/docs/core/release/reference/).

```mermaid
flowchart LR
    S["Источник значений"] --- C["Потребитель"]
    C --- R["Потребитель готов принять 2 значения"]
```

```mermaid
graph LR
    subgraph "Reactive Streams — контракт"
        SUB["Subscriber"] -->|"subscribe()"| PUB["Publisher<br/>(Flux / Mono)"]
        PUB -->|"onSubscribe(Subscription)"| SUB
        SUB -->|"request(n)"| PUB
        PUB -->|"onNext(item)"| SUB
        PUB -->|"onComplete() / onError()"| SUB
    end

    subgraph "Project Reactor — слои"
        RS["Reactive Streams API"] --> CORE["reactor-core<br/>(Flux, Mono, Schedulers)"]
        CORE --> OPS["Операторы<br/>(map, flatMap, retry, cache)"]
        CORE --- EXT["reactor-extra<br/>(дополнительные операторы, например MathFlux)"]
        NETTY["reactor-netty<br/>(HTTP, TCP)"] --> CORE
    end
```

**Связь с Java:** сам `Reactive Streams` API вошёл в JDK 9+ как `java.util.concurrent.Flow` (см. [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md)). Reactor совместим с ним и даёт мост через `JdkFlowAdapter` — поэтому его типы можно стыковать со стандартными `Flow.Publisher`/`Flow.Subscriber`.

## Q4. (!) Какова архитектура `Spring WebFlux`?

```text
Один и тот же HTTP-запрос обслуживают две конфигурации WebFlux 6.2.19.
В первой задан @GetMapping("/users/{id}"), во второй задан RouterFunction.
Кто находит обработчик, кто его вызывает и кто записывает ответ?
```

Архитектура повторяет `MVC` по структуре, но работает на неблокирующем стеке. Запрос проходит цепочку:

- **DispatcherHandler** — реактивный аналог `DispatcherServlet`: принимает запрос и оркеструет обработку.
- `HandlerMapping` сопоставляет запрос с обработчиком. Для функционального маршрута `RouterFunctionMapping` обращается к `RouterFunction` и получает `HandlerFunction`.
- `HandlerAdapter` вызывает найденный обработчик. У функционального обработчика контракт `Mono<ServerResponse>`. Адаптер формирует `HandlerResult`, с которым работает подходящий `HandlerResultHandler`.

Маршруты задают аннотациями или через `RouterFunction`. HTTP-абстракции WebFlux подключаются к серверу через адаптер.

В Boot 3.5 WebFlux starter по умолчанию подключает Reactor Netty. Возможны и другие серверы, например Tomcat и Jetty. Число потоков зависит от сервера и настроек. [WebFlux Overview](https://docs.spring.io/spring-framework/reference/6.2/web/webflux/new-framework.html).

```mermaid
flowchart LR
    HTTP["GET /users/42"] --> A["Приложение с аннотациями"]
    HTTP --> B["Приложение с функциональными маршрутами"]
```

```mermaid
graph TB
    subgraph "Spring WebFlux — обработка запроса"
        Client["Клиент<br/>(HTTP-запрос)"] --> Netty["Netty Server<br/>(Event Loop)"]
        Netty --> DH["DispatcherHandler"]
        DH --> HM["HandlerMapping"]
        HM -->|"RequestMappingHandlerMapping"| RC["HandlerMethod"]
        HM -->|"RouterFunctionMapping вызывает RouterFunction"| RF["HandlerFunction"]
        RC --> RA["RequestMappingHandlerAdapter"]
        RF --> FA["HandlerFunctionAdapter"]
        FA -->|"вызывает handler, получает Mono&lt;ServerResponse&gt;"| HR["HandlerResult"]
        RA --> HR
        HR --> RW["HandlerResultHandler записывает ответ"]
        RW --> Netty
    end

    subgraph "Внешние вызовы"
        RC -.->|WebClient| ExtAPI["Внешний API"]
        RC -.->|R2DBC| DB["База данных"]
    end
```

MVC использует `DispatcherServlet` и поддерживает Servlet async. WebFlux использует `DispatcherHandler` и реактивную обработку HTTP.

[RouterFunctionMapping в Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-webflux/src/main/java/org/springframework/web/reactive/function/server/support/RouterFunctionMapping.java).

## Q5. Что такое реактивное программирование?

Реактивное программирование описывает обработку сигналов и данных. Доставка может быть синхронной или асинхронной. Блокирующий callback продолжает занимать выполняющий его поток.

Ключевая разница с обычным (императивным) подходом: вместо «вызвал метод → ждём ответа → продолжили» мы строим конвейер из операторов и подписываемся на результат. Когда данные приходят, конвейер срабатывает сам.

Из чего складывается подход:

- **Потоки данных (Streams)** — последовательности событий или значений во времени; их обрабатывают и передают дальше.
- **Функциональные операторы** — `map`, `filter`, `flatMap` и др.: преобразуют, фильтруют и комбинируют потоки декларативно.
- **Подписки (Subscriptions)** — компонент подписывается на поток и реагирует на каждое новое значение.
- **Асинхронность** — источник может доставить сигнал позже, например после завершения неблокирующего I/O.

**Где применяют:** веб-приложения, микросервисы, шлюзы — везде, где много одновременных I/O-операций и важна масштабируемость при ограниченном числе потоков.

## Q6. Какие основные принципы реактивного программирования?

[Reactive Manifesto 2.0](https://www.reactivemanifesto.org/) описывает четыре свойства системы.

- **Отзывчивость (Responsive).** Система отвечает за предсказуемое время. Для сервиса заказов можно проверить задержку ответа при пиковой нагрузке.
- **Эластичность (Elastic).** Система меняет объём ресурсов в зависимости от нагрузки. При росте очереди можно добавить обработчики и проверить, успевают ли они разбирать новые заказы.
- **Устойчивость к сбоям (Resilient).** Система изолирует отказы. Сбой отправки уведомлений может задержать письмо, пока приём новых заказов продолжает работать.
- **Обмен сообщениями (Message Driven).** Компоненты обмениваются асинхронными сообщениями. Сервис заказов публикует событие, а обработчик уведомлений получает его независимо от HTTP-запроса. Такой обмен помогает изолировать сбои и масштабировать обработчики.

Конкретный транспорт сообщений и операторы обработки выбирают при реализации. Неблокирующий I/O освобождает поток на время ожидания, а декларативная цепочка Reactor выражает преобразования и обработку сигналов через `map`, `filter` и `flatMap`. Спрос подписчика позволяет регулировать выдачу в рамках Reactive Streams. Чтобы оценить свойства всей системы, измеряйте задержку под нагрузкой и проверяйте поведение при отказе зависимости.

## Q7. (!) Как реализована асинхронность в `Project Reactor`?

Асинхронность в Reactor держится на двух вещах: реактивных типах (`Flux`/`Mono`) и планировщиках (`Schedulers`).

- **Сборка и подписка.** `just(value)` захватывает уже вычисленное значение, `defer` запускает фабрику при подписке.
- **Исполнение.** Callback обычно работает в потоке доставки сигнала. Синхронный источник может использовать поток подписки, а I/O-источник — поток своего runtime.

Примеры планировщиков:

- `Schedulers.parallel()` — пул из N потоков (по числу ядер) для параллельных CPU-задач.
- `Schedulers.single()` — один поток для строго последовательного выполнения.

`flatMap`, `merge` и `zip` сами не создают потоки. Границы исполнения определяют источники и планировщики.

## Q8. (!) Как реализована асинхронность в `Spring WebFlux`?

Асинхронность в WebFlux обеспечивают четыре связанных элемента — реактивные типы, неблокирующий I/O, реактивные контроллеры и event-loop-сервер:

1. **Реактивные типы данных.** Контроллер может вернуть `Mono<T>` или `Flux<T>`, чтобы MVC-подобная инфраструктура WebFlux обработала результат по сигналам.
2. **Неблокирующий I/O.** Неблокирующие HTTP-клиенты и драйверы БД позволяют не занимать поток ожиданием операции.
3. **Реактивные контроллеры.** `@GetMapping` и прочие маппинги выглядят как в [Spring MVC](spring-mvc-interview.md), а метод может возвращать реактивный или синхронный результат.
4. **Сервер.** Reactor Netty по умолчанию в Boot использует event loop. Размер пула зависит от версии и настроек сервера.

```mermaid
graph LR
    subgraph "Модель Event Loop (Netty)"
        EL["Event Loop"]
        Q1["Очередь<br/>событий"]
        Q1 --> EL
        EL -->|"read"| R["Чтение<br/>запроса"]
        EL -->|"decode"| D["Декодирование"]
        EL -->|"handler"| H["Обработчик<br/>(Mono/Flux)"]
        EL -->|"write"| W["Запись<br/>ответа"]
    end

    subgraph "Сравнение: Thread-per-Request (MVC)"
        T1["Поток 1 → Запрос 1<br/>(блокирован на I/O)"]
        T2["Поток 2 → Запрос 2<br/>(блокирован на I/O)"]
        T3["Поток N → Запрос N<br/>(блокирован на I/O)"]
    end
```

Синхронный MVC-обработчик может занимать поток до завершения запроса. Servlet async позволяет освободить поток исходного dispatch и завершить ответ позже. Число соединений и задержку сравнивают измерениями.

## Q9. Что такое `Flux` и `Mono` в `Project Reactor`?

Какой тип Reactor подходит каждому из этих контрактов?

```text
Поиск: запрос записи по ID. Запись может отсутствовать.
Лента: новые события поступают, пока подписка активна.
```

```mermaid
flowchart LR
    A["ID записи"] --> B["Поиск"]
    C["События приложения"] --> D["Лента событий"]
```

**Разбор.** `Flux` и `Mono` — два базовых реактивных типа Reactor. Разница только в кардинальности: сколько элементов может прийти.

**`Flux<T>` — поток из 0..N элементов.** Это асинхронная «коллекция»: конечная (как список) или бесконечная (как `Flux.interval`). Поддерживает все операторы преобразования, фильтрации и комбинирования, а также параллельную обработку.

Пример использования `Flux`:

```java
Flux<Integer> numbers = Flux.just(1, 2, 3, 4, 5);
numbers.map(n -> n * 2).filter(n -> n > 5).subscribe(System.out::println);
```

**`Mono<T>` — 0..1 элемент.** Аналог `Optional`, а в других библиотеках — `Single`/`Maybe`. Подходит для результата одиночной операции: запрос по id, сохранение сущности, вызов сервиса, который вернёт одно значение или ничего.

Пример использования `Mono`:

```java
Mono<String> greeting = Mono.just("Hello");
greeting.map(s -> s + " World").subscribe(System.out::println);
```

```mermaid
graph LR
    subgraph "Mono — 0..1 элемент"
        MS["Mono.just(x)"] --> MOP["map / flatMap /<br/>filter / zipWith"] --> MR["onNext(x) → onComplete()"]
    end

    subgraph "Flux — 0..N элементов"
        FS["Flux.just(1,2,3)"] --> FOP["map / flatMap /<br/>filter / take / reduce"] --> FR["onNext(1) → onNext(2) →<br/>onNext(3) → onComplete()"]
    end

    subgraph "Преобразования"
        MONO2["Mono"] -->|"flatMapMany()"| FLUX2["Flux"]
        FLUX3["Flux"] -->|"next() / single()"| MONO3["Mono"]
        FLUX4["Flux"] -->|"collectList()"| MONO4["Mono&lt;List&gt;"]
    end
```

Оба типа доставляют данные и терминальный сигнал. `Flux.reduce` возвращает `Mono`. Асинхронность и повторное вычисление зависят от источника.

## Q10. Какие методы доступны для работы с реактивными потоками в `Spring WebFlux`?

Это операторы Reactor — методы `Flux`/`Mono`, которые строят цепочку обработки. Их сотни; на собеседовании достаточно уверенно владеть базовым набором по группам:

Преобразование и фильтрация:

- **`map`** — синхронно преобразует каждый элемент (`1:1`).
- **`flatMap`** отображает элемент во вложенный publisher и объединяет результаты. Новые потоки сам оператор не создаёт.
- **`filter`** — пропускает только элементы, удовлетворяющие условию.

Ограничение и агрегация:

- **`take`** — берёт первые N элементов и завершает поток.
- **`reduce`** — сворачивает поток в одно значение (агрегация в `Mono`).

Комбинирование и обработка ошибок:

- **`zip`** объединяет элементы по позиции, когда есть значение от каждого источника.
- **`onErrorResume`** — подставляет альтернативный поток при ошибке.
- **`retry`** — повторяет цепочку при ошибке.

Помимо операторов, реактивный стек даёт компоненты для I/O: `WebClient` для HTTP-вызовов и `R2DBC` для реактивного доступа к БД — они возвращают `Mono`/`Flux` и встраиваются в те же цепочки.

## Q11. Как обрабатывать ошибки в `Project Reactor`?

```text
Источник выдаёт "начало", затем завершается ошибкой.
Для этого запроса нужно сохранить выданный элемент и прочитать резервный поток.
Для других запросов предусмотрены фиксированная замена, повтор или только запись
в журнал. Какой оператор соответствует каждому действию?
```

Ошибка в реактивном потоке — это терминальный сигнал `onError`: он прекращает поток так же, как исключение прерывает обычный код. Reactor даёт операторы, чтобы перехватить ошибку и решить, что делать дальше — вернуть запасное значение, переключиться на другой поток или повторить попытку.

1. `doOnError`: побочное действие при ошибке — логирование, метрики, алерт. Важный нюанс: оператор **не перехватывает** ошибку и не «гасит» её — поток всё равно завершится сигналом `onError`, который пойдёт дальше по цепочке. Это «подсмотреть», а не «обработать». Отдельного оператора `onError` в Reactor нет: `onError` — это терминальный *сигнал*, а реагируют на него `doOnError` и операторы семейства `onError*` ниже.

```java
flux.doOnError(err -> {
    log.warn("Ошибка основного источника", err);
});
```

2. `onErrorReturn`: при ошибке подставляет фиксированное значение по умолчанию вместо неё — поток завершается этим значением, а не падает.

```java
flux.onErrorReturn("Default Value")
```

3. `onErrorResume`: при ошибке переключается на альтернативный поток (в отличие от `onErrorReturn`, который даёт одно значение, — здесь можно вернуть целый `Mono`/`Flux`, например запрос к резервному источнику).

```java
Flux<String> source = Flux.concat(Flux.just("начало"),
    Flux.error(new IllegalStateException("primary failed")));
Flux<String> result = source.onErrorResume(IllegalStateException.class,
    error -> Flux.just("резерв-1", "резерв-2"));
```

4. `retry`: повторно подписывается на источник при ошибке (по сути — перезапускает операцию). Можно задать число попыток или, через `retryWhen`, условия и задержку между ними.

```java
flux.retry(3) // до трёх переподписок после первой попытки
```

**Как выбрать:** запасное значение → `onErrorReturn`; запасной поток/источник → `onErrorResume`; повтор → `retry`/`retryWhen`; только залогировать, не глуша ошибку → `doOnError`.

## Q12. Как обрабатывать ошибки в `Spring WebFlux`?

```text
Три места отказа: внешний вызов с доступным резервным источником,
доменное исключение в аннотированном контроллере и ошибка в WebFilter.
Как обработать каждый случай и что меняется после отправки первых данных SSE?
```

В WebFlux ошибки ловят на разных уровнях — от точечного перехвата в цепочке до глобального обработчика на всё приложение. Выбор зависит от того, насколько широко нужно покрыть ошибки.

1. **`@ExceptionHandler` (локально/в `@ControllerAdvice`)** — метод-обработчик для конкретного типа исключения: логирует, формирует кастомный ответ. Удобно для доменных исключений с понятным маппингом на HTTP-статус.

```java
@ExceptionHandler(YourException.class)
public ResponseEntity<ProblemDetail> handleYourException(YourException ex) {
    ProblemDetail body = ProblemDetail.forStatusAndDetail(
        HttpStatus.INTERNAL_SERVER_ERROR, "Custom error message");
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
}
```

2. `WebExceptionHandler` может обработать ошибку или передать её следующему обработчику error-сигналом. В Boot 3.5.16 стандартный обработчик имеет порядок `-1`. Следующий пример с порядком `-2` обрабатывает только `ReportGenerationException`. Уже начатый SSE-ответ при сбое после первого отправленного события нельзя заменить новым ответом с кодом `500`. [WebFlux Exceptions](https://docs.spring.io/spring-framework/reference/6.2/web/webflux/controller/ann-exceptions.html).

```java
@Component
@Order(-2)
public class CustomExceptionHandler implements WebExceptionHandler {
    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        ServerHttpResponse response = exchange.getResponse();
        if (response.isCommitted() || !(ex instanceof ReportGenerationException)) {
            return Mono.error(ex);
        }
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        response.getHeaders().setContentType(MediaType.TEXT_PLAIN);
        DataBuffer buffer = response.bufferFactory()
            .wrap("Custom error message".getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }
}
```

3. **Оператор `onErrorResume` (точечно в цепочке)** — обработка ошибки прямо в реактивном конвейере: подставляет альтернативный поток или ответ. Подходит, когда обработка специфична для конкретной операции, а не общая для приложения.

```java
flux.onErrorResume(ex -> {
    // обработка ошибки
    return Mono.just("Error occurred");
})
```

4. **`HandlerExceptionResolver` (Servlet-механизм, для сравнения).** Это глобальный обработчик из мира `Spring MVC` (Servlet-стек, `HttpServletRequest`, `ModelAndView`). В чисто реактивном WebFlux он не используется — его реактивный аналог как раз `WebExceptionHandler` из п. 2. Полезно знать различие, чтобы не перепутать стеки на собеседовании.

```java
@Component
public class GlobalExceptionHandler implements HandlerExceptionResolver {
    @Override
    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // обработка исключения
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("errorMessage", "An error occurred");
        modelAndView.setViewName("error");
        return modelAndView;
    }
}
```

**Эмпирическое правило:** локальная ошибка одной операции → `onErrorResume`; маппинг доменных исключений на ответы → `@ExceptionHandler` в `@ControllerAdvice`; единый перехват всего → `WebExceptionHandler`.

[Порядок стандартного обработчика Boot 3.5.16](https://github.com/spring-projects/spring-boot/blob/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/web/reactive/error/ErrorWebFluxAutoConfiguration.java#L55).

## Q13. Как тестировать реактивные приложения, построенные на `Project Reactor` и `Spring WebFlux`?

Тестируют на двух уровнях: реактивные цепочки (сервисы) — через `StepVerifier`, HTTP-эндпоинты — через `WebTestClient`.

- **`StepVerifier` (Reactor)** — для unit-тестов `Mono`/`Flux`. Подписывается на поток и пошагово проверяет: ожидаемые элементы (`expectNext`), ошибки (`expectError`), завершение (`verifyComplete`). Главное преимущество — корректно работает с асинхронностью, а через виртуальное время (`withVirtualTime`) тестирует `delay`/`interval` без реальных задержек.
- **`WebTestClient` (Spring)** — для интеграционных тестов контроллеров: шлёт HTTP-запросы и проверяет статус, заголовки, тело. Умеет работать как против запущенного сервера, так и против замоканного (`@WebFluxTest`, `bindToRouterFunction`).
- **JUnit + `Mockito`** — для компонентов без HTTP: моки репозиториев/сервисов возвращают `Mono.just(...)`/`Flux.just(...)`, а результат проверяется через `StepVerifier`.
- **Тестовая БД** — для интеграции с хранилищем: эмбеддед-варианты вроде `H2` или `Embedded MongoDB` проверяют реальные запросы.

**Главный нюанс реактивного тестирования:** поток ничего не делает без подписки. `StepVerifier` сам подписывается при `verify()`; если просто вызвать сервис и не проверить через верификатор — тест не выполнит цепочку и ничего не проверит.

## Q14. Что такое `backpressure` и как с ним работать?

Какие сигналы получит подписчик в Reactor 3.7.0?

```text
Reactor 3.7.0. Источник: Flux.range(1, 4)
Оператор: onBackpressureBuffer(2)
Начальный спрос подписчика: 0
После синхронной подписки: request(2)
```

```mermaid
sequenceDiagram
    participant P as Источник
    participant B as Буфер ёмкостью 2
    participant S as Подписчик
    S->>B: Подписка с начальным спросом 0
    Note over P,B: Диапазон источника: от 1 до 4
    S->>B: request(2)
```

**Разбор.** **Backpressure** — механизм протокола `Reactive Streams`, при котором подписчик через `Subscription.request(n)` сообщает издателю, сколько элементов он готов принять. Это предотвращает переполнение потребителя, когда издатель выдаёт данные быстрее, чем потребитель их обрабатывает.

```mermaid
sequenceDiagram
    participant P as Publisher (Flux)
    participant S as Subscriber

    S->>P: subscribe()
    P->>S: onSubscribe(Subscription)
    S->>P: request(3)
    P->>S: onNext(item1)
    P->>S: onNext(item2)
    P->>S: onNext(item3)
    Note over P: Ждёт request()
    S->>P: request(2)
    P->>S: onNext(item4)
    P->>S: onNext(item5)
    P->>S: onComplete()
```

```mermaid
graph LR
    subgraph "Стратегии backpressure"
        Fast["Быстрый Publisher<br/>1000 элементов/сек"] --> Strategy{Стратегия}
        Strategy -->|buffer| BUF["onBackpressureBuffer(100)<br/>📦 Буферизация до лимита"]
        Strategy -->|drop| DROP["onBackpressureDrop()<br/>🗑️ Отброс лишних"]
        Strategy -->|latest| LAT["onBackpressureLatest()<br/>📌 Только последний"]
        BUF --> Slow["Медленный Subscriber<br/>10 элементов/сек"]
        DROP --> Slow
        LAT --> Slow
    end
```

В `Project Reactor backpressure` поддерживается из коробки: при подписке передаётся запрос на объём данных. Операторы обратной связи:

- **`onBackpressureBuffer(int capacity)`** — буферизует элементы до заданного лимита; при переполнении по умолчанию бросает overflow-ошибку (`Exceptions.failWithOverflow()` → сигнал `onError` с `IllegalStateException`); можно задать стратегию переполнения (DROP_OLDEST и т.д.).
- **`onBackpressureDrop()`** — отбрасывает элементы, которые потребитель не успел запросить; подходит, когда допустима потеря части данных (например, сенсорные сэмплы).
- **`onBackpressureLatest()`** — хранит только последний необработанный элемент; старые отбрасываются; полезно для «текущего значения» (например, курс, температура).

Для медленного потребителя (запись в БД, внешний `API`) часто ограничивают параллелизм через **`flatMap(`maxConcurrency`)`**, а не полагаются только на буфер: `flux.flatMap(item -> saveToDb(item), 10)` — не более 10 одновременных сохранений.

```java
List<Integer> upstream = new ArrayList<>();
List<Integer> received = new ArrayList<>();
List<Throwable> errors = new ArrayList<>();

BaseSubscriber<Integer> subscriber = new BaseSubscriber<>() {
    @Override
    protected void hookOnSubscribe(Subscription subscription) {
        // Начальный спрос равен нулю.
    }

    @Override
    protected void hookOnNext(Integer value) {
        received.add(value);
    }

    @Override
    protected void hookOnError(Throwable error) {
        errors.add(error);
    }
};
Flux.range(1, 4).doOnNext(upstream::add).onBackpressureBuffer(2).subscribe(subscriber);
assertEquals(List.of(1, 2, 3), upstream);
assertTrue(received.isEmpty());
assertTrue(errors.isEmpty());

subscriber.request(2);
assertEquals(List.of(1, 2), received);
assertEquals(1, errors.size());
assertTrue(Exceptions.isOverflow(errors.get(0)));

// Ограничение параллелизма вместо неограниченного потока
Flux.range(1, 1000)
    .flatMap(id -> repository.save(entity(id)), 5)
    .subscribe();
```

На третьем значении оператор отменяет upstream. Четвёртое значение до буфера не доходит. Затем `onBackpressureBuffer(2)` передаёт ошибку после выдачи двух уже накопленных элементов. Обычный `subscribe(consumer)` запрашивает неограниченный спрос. Медленный синхронный callback сам по себе не демонстрирует переполнение.

## Q15. Чем `WebClient` отличается от `RestTemplate`?

| Критерий | `WebClient` | `RestTemplate` |
|----------|-----------|--------------|
| Модель | Реактивная, неблокирующая | Блокирующая (один запрос — один поток) |
| Возвращаемый тип | `Mono<T>`, `Flux<T>` | `ResponseEntity<T>`, тело напрямую |
| Транспорт | `ClientHttpConnector` по classpath или настройке | `ClientHttpRequestFactory` зависит от способа создания и настройки |
| Ожидание I/O | Неблокирующее с подходящим коннектором | Занимает вызывающий поток |

**WebClient** предпочтителен в реактивном стеке (`Spring WebFlux`), при высокой нагрузке и при необходимости стриминга тела ответа (`bodyToFlux`). **RestTemplate** проще для синхронного кода и legacy-интеграций.

В `WebFlux`-приложении вызов **RestTemplate** блокирует event loop; если его нельзя убрать, выполняют в отдельном пуле: `Mono.fromCallable(() -> restTemplate.getForObject(...)).subscribeOn(Schedulers.boundedElastic())`. Для новых интеграций используют `WebClient`.

```java
// WebClient — один запрос, Mono
WebClient client = WebClient.create("https://api.example.com");
Mono<User> user = client.get()
    .uri("/users/{id}", id)
    .retrieve()
    .bodyToMono(User.class);

// Стриминг списка
Flux<Item> items = client.get()
    .uri("/items")
    .retrieve()
    .bodyToFlux(Item.class);

// В тесте или при миграции — блокирующий вызов (не в реактивной цепочке!)
User u = user.block(Duration.ofSeconds(5));
```

`WebClient` также доступен из MVC. `new RestTemplate()` и клиент, собранный Boot, могут использовать разные фабрики запросов. [Spring REST Clients](https://docs.spring.io/spring-framework/reference/6.2/integration/rest-clients.html).

## Q16. Как использовать `R2DBC` с `Spring Data`?

`R2DBC` — реактивный доступ к реляционным БД; со `Spring Data` он работает почти как `JPA`, но репозитории отдают `Mono`/`Flux` вместо синхронных объектов.

Что нужно сделать:

- Подключить стартер `spring-boot-starter-data-r2dbc` и драйвер БД, настроить `ConnectionFactory`.
- Объявить репозиторий, наследующий `ReactiveCrudRepository`; его методы возвращают `Mono`/`Flux`.
- Запросы задаются как derived queries (по имени метода) или через `@Query` с SQL.
- Транзакции — через `@Transactional` в сервисе (работает реактивный `ReactiveTransactionManager`) или программно через `TransactionalOperator`.

**Чего нет по сравнению с JPA:** кэша 2-го уровня, lazy-загрузки связей и автоматических `@OneToMany`. Связанные сущности приходится грузить явными запросами. Это плата за неблокирующую модель — подробнее в Q36 и Q41.

## Q17. Что такое `Schedulers` и когда какой использовать?

Подписка начинается на потоке обработки HTTP. Как планировать блокирующий источник и вычислительный этап?

```text
Подписка начинается на HTTP event loop. Используется Reactor 3.7.0.
blockingService.call() может долго ждать ответа внешней системы.
heavyComputation(n) нагружает CPU. Пока I/O ждёт, пул вычислений должен
оставаться доступен другим вычислениям. Как запланировать оба этапа?
```

**Разбор.** `Schedulers` задают пул потоков (подробнее о пулах — в [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md)) для операторов:

| Scheduler | Потоки | Назначение |
|-----------|--------|------------|
| `parallel()` | Фиксированный пул (N = кол-во ядер) | CPU-bound задачи |
| `boundedElastic()` | Растущий пул с лимитом | Блокирующий I/O (JDBC, файлы) |
| `single()` | Один поток | Последовательные задачи |
| `immediate()` | Текущий поток | Без переключения |

`publishOn` переносит downstream на worker, но сам не распараллеливает элементы. `subscribeOn` планирует подписку и взаимодействие с источником, а асинхронный источник может использовать свои потоки. Для блокирующей операции используют `fromCallable` с `subscribeOn(boundedElastic())` рядом с источником.

```java
// Последовательный map на одном worker
Flux.range(1, 100)
    .publishOn(Schedulers.parallel())
    .map(n -> heavyComputation(n))
    .subscribe();

// Блокирующий вызов на boundedElastic
Mono<Result> response = Mono.fromCallable(blockingService::call)
    .subscribeOn(Schedulers.boundedElastic())
    .publishOn(Schedulers.parallel())
    .map(this::heavyComputation);
```

В Reactor 3.7.0 прямой вызов `Mono.fromCallable(blockingService::call).publishOn(scheduler)` использует специальный путь для `Callable` и переносит сам вызов. Для общей границы сравните `Mono.defer(() -> Mono.fromCallable(blockingService::call)).publishOn(scheduler)`: фабрика и вызов происходят при подписке на исходную часть цепочки, до переключения. Для явного переноса подписки используйте `subscribeOn` рядом с источником. [Реализация Mono.publishOn в Reactor 3.7.0](https://github.com/reactor/reactor-core/blob/v3.7.0/reactor-core/src/main/java/reactor/core/publisher/Mono.java#L3867).

## Q18. Как реализовать `Server-Sent Events` (`SSE`) в `WebFlux`?

```text
GET /progress передаёт клиенту прогресс job-42 как SSE.
Первое событие имеет ID job-42:1 и непустые данные типа Event.
После него сервер держит поток открытым до отмены подписки клиентом.
Как объявить ответ и проверить HTTP 200, тип контента, ID и данные
первого события, пока поток ещё открыт?
```

**SSE** — однонаправленный поток событий от сервера к клиенту по одному долгоживущему HTTP-соединению. В WebFlux он ложится на `Flux` естественно: эндпоинт просто возвращает поток, а фреймворк дописывает каждый элемент в открытый ответ по мере появления.

Как реализовать:

- Контроллер возвращает `Flux<T>` или `Flux<ServerSentEvent<T>>` с типом контента `MediaType.TEXT_EVENT_STREAM_VALUE`: `@GetMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE) Flux<Event> stream()`.
- `Flux<ServerSentEvent<T>>` нужен, когда хотите управлять метаданными события (id, event-name, retry); для простого случая хватает `Flux<T>`.
- Событие собирают через `ServerSentEvent.builder(...).build()`.

В браузере поток читает `EventSource`. В тесте сначала проверяем HTTP-ответ, затем подписываемся на декодированный поток. Тестовый источник отдаёт первое событие и продолжает ожидание до отмены подписки. Его можно собрать как `Flux.concat(Mono.just(first), Mono.never())`, где `first` имеет тип `ServerSentEvent<Event>`.

```java
Flux<ServerSentEvent<Event>> events = webTestClient.get()
    .uri("/progress")
    .accept(MediaType.TEXT_EVENT_STREAM)
    .exchange()
    .expectStatus().isOk()
    .expectHeader().contentTypeCompatibleWith(MediaType.TEXT_EVENT_STREAM)
    .returnResult(new ParameterizedTypeReference<ServerSentEvent<Event>>() {})
    .getResponseBody();

StepVerifier.create(events)
    .assertNext(event -> {
        assertEquals("job-42:1", event.id());
        assertNotNull(event.data());
    })
    .thenCancel()
    .verify(Duration.ofSeconds(2));
```

`ParameterizedTypeReference` сохраняет тип данных `Event`. `thenCancel()` завершает тест после нужного события при открытой подписке. Если заменить источник на `Flux.just(first)`, тест полного тела тоже сможет дождаться завершения. У открытого источника проверка с ожиданием полного тела зависела бы от таймаута. [WebTestClient.ResponseSpec в Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-test/src/main/java/org/springframework/test/web/reactive/server/WebTestClient.java#L814).

**Сценарий применения:** push-уведомления, прогресс долгой задачи, котировки, лента событий. Если нужна двусторонняя связь — это уже `WebSocket` (Q33).

## Q19. Что такое cold и hot publishers?

Различие — в том, когда возникают данные и сколько раз они генерируются.

- **Cold publisher** создаёт работу для каждой подписки, например HTTP-запрос. `defer` вызывает фабрику на подписке. `just` отдаёт ранее захваченное значение.
- **Hot publisher** может делить активный источник между подписчиками. Поздний подписчик может получить историю, если она сохраняется через `replay` или `cache`.

**Почему это важно:** повторная подписка может повторить HTTP-запрос и его эффекты. Hot нужен для широковещания событий, когда один источник кормит много подписчиков и дублировать работу не нужно (биржевые тики, шина событий).

**Подводный камень:** превратить cold в hot (`share()`) без понимания приводит к тому, что поздние подписчики теряют ранние элементы. Если нужно, чтобы они получили историю, используют буферизацию (`replay()`/`cache()`).

## Q20. Как комбинировать `Mono` и `Flux` (zip, merge, concat)?

Какие значения и в каком порядке выдаст каждый способ комбинирования? Оба источника холодные. Время задано от подписки на соответствующий источник. Спрос подписчика не ограничен.

```text
Вычислите порядок выдачи для zip, merge и concat.
A и B холодные, каждый оператор проверяется отдельным запуском.
Подписка на результат каждого оператора начинается в виртуальный момент 0.
Для zip и merge подписки на A и B начинаются в тот же виртуальный момент 0.
Время сигналов отсчитывается от подписки на соответствующий источник.
Единые виртуальные часы доставляют сигналы без дополнительных задержек.
Подписчик запрашивает неограниченное число элементов.
Источник A: A1 через 10 мс, A2 через 30 мс, завершение через 40 мс.
Источник B: B1 через 20 мс, B2 через 35 мс, завершение через 45 мс.
```

```mermaid
flowchart LR
    A["Источник A"] --- A1["10 мс · A1"] --- A2["30 мс · A2"] --- AE["40 мс · завершение"]
    B["Источник B"] --- B1["20 мс · B1"] --- B2["35 мс · B2"] --- BE["45 мс · завершение"]
```

**Разбор.** `zip` требует значения каждого источника. При пустом источнике `Mono.zip` может завершиться без результата. `merge` объединяет сигналы по готовности, а `concat` подписывается на источники по очереди. Операторы не создают потоки сами.

```mermaid
graph TB
    subgraph "Операторы комбинирования"
        direction TB

        subgraph "zip — попарно"
            ZA["Mono A: 👤 User"] --> ZIP["Mono.zip(A, B)"]
            ZB["Mono B: 📋 Orders"] --> ZIP
            ZIP --> ZR["Tuple2(User, Orders)"]
        end

        subgraph "merge — чередование по готовности"
            MA["Flux 1: A₁ A₂ A₃"] --> MERGE["Flux.merge(1, 2)"]
            MB["Flux 2: B₁ B₂"] --> MERGE
            MERGE --> MR["A₁ B₁ A₂ B₂ A₃"]
        end

        subgraph "concat — последовательно"
            CA["Flux 1: A₁ A₂"] --> CONCAT["Flux.concat(1, 2)"]
            CB["Flux 2: B₁ B₂"] --> CONCAT
            CONCAT --> CR["A₁ A₂ B₁ B₂"]
        end

        subgraph "flatMap — 1:N трансформация"
            FM["Flux: id₁ id₂ id₃"] --> FMAP["flatMap(id → getOrders(id))"]
            FMAP --> FR["Order₁₁ Order₂₁ Order₁₂ ..."]
        end
    end
```

В заданном сценарии получаются следующие дорожки. Время указано на общей виртуальной шкале.

| Оператор | Подписка на A и B | Сигналы результата |
|----------|------------------|--------------------|
| `Flux.zip` | A: 0 мс, B: 0 мс | 20 мс: `(A1, B1)`, 35 мс: `(A2, B2)` |
| `Flux.merge` | A: 0 мс, B: 0 мс | 10 мс: `A1`, 20 мс: `B1`, 30 мс: `A2`, 35 мс: `B2` |
| `Flux.concat` | A: 0 мс, B: 40 мс | 10 мс: `A1`, 30 мс: `A2`, 60 мс: `B1`, 75 мс: `B2` |

Для `concat` подписка на B начинается при завершении A, поэтому к задержкам B прибавляются 40 мс. Для самопроверки повторите только опыт с `merge`, сдвинув момент подписки на B с 0 до 15 мс через `delaySubscription` на тех же виртуальных часах. Тогда `A1` и `A2` придут на 10-й и 30-й мс, а `B1` и `B2` на 35-й и 50-й. `mergeSequential` подписывается на источники заранее, но выдаёт результаты в порядке источников и при необходимости буферизует данные B. [Flux в Reactor Core 3.7.0](https://projectreactor.io/docs/core/3.7.0/api/reactor/core/publisher/Flux.html).

**Когда что использовать:**

| Оператор | Порядок | Подписки | Типичный сценарий |
|----------|---------|----------------|-------------------|
| `zip` | Попарно | Нужно значение каждого | Собрать данные из нескольких источников |
| `merge` | По готовности | Могут перекрываться | Объединить события из нескольких потоков |
| `concat` | Последовательный | По очереди | Чтение двух источников по порядку |
| `flatMap` | По готовности | Могут перекрываться | Запрос вложенных данных |
| `concatMap` | Последовательный | По очереди | Порядок важен |

```java
// zip — объединение результатов запроса пользователя и его заказов
Mono<User> user = userService.findById(id);
Mono<List<Order>> orders = orderService.findByUserId(id);
Mono<UserProfile> profile = Mono.zip(user, orders)
    .map(t -> new UserProfile(t.getT1(), t.getT2()));

// merge — объединение событий из нескольких источников
Flux<Event> allEvents = Flux.merge(
    kafkaEvents,
    webSocketEvents,
    scheduledEvents
);

// concat — сначала кэш, потом БД, если подписка ещё активна
Flux<Product> products = Flux.concat(
    cacheService.find(query),
    databaseService.find(query)
).take(10);
```

Чтобы обратиться к БД только при пустом кэше, используйте `cacheService.find(query).switchIfEmpty(Flux.defer(() -> databaseService.find(query)))`.

## Q21. Как обеспечить безопасность в `WebFlux` (`Spring Security`)?

Подробнее о `Spring Security` — в [Spring Security](spring-security-interview.md). В реактивном стеке используются реактивные аналоги:

- **`ReactiveUserDetailsService`** вместо `UserDetailsService`
- **`ServerSecurityContextRepository`** вместо `SecurityContextRepository`
- **`SecurityWebFilterChain`** вместо `SecurityFilterChain`
- Фильтры работают с `ServerWebExchange` вместо `HttpServletRequest`

**Ключевая идея:** механизм тот же (фильтры, аутентификация, авторизация), но всё неблокирующее и возвращает `Mono`. Самое важное отличие — `SecurityContext` хранится не в `ThreadLocal` (он бесполезен в event-loop-модели, где запрос «прыгает» между потоками), а в **Reactor Context**. Доступ к нему — через `ReactiveSecurityContextHolder.getContext()`, и он автоматически прокидывается по цепочке. Подробнее с примерами конфигурации — в Q40.

## Q22. Что такое `RouterFunction` vs `@RestController`?

Это два стиля описания маршрутов в WebFlux; функционально они равноценны, разница — в подходе.

- **`@RestController`** — аннотационная модель, как в `Spring MVC`: маршруты «прибиты» к методам через `@GetMapping` и т.п. Привычнее, меньше шаблонного кода, понятна большинству.
- **`RouterFunction`** — функциональная модель: маршруты описываются явно в коде как данные (`route().GET(...).build()`), а логика — в отдельных `HandlerFunction`. Маршрутизация отделена от обработки.

**Когда что:** `@RestController` — для типового `REST API` (по умолчанию). `RouterFunction` — когда маршруты собираются динамически/программно, нужна лёгкая композиция и тестирование без поднятия HTTP-сервера (`bindToRouterFunction`). Оба стиля можно смешивать в одном приложении. Подробный пример — в Q31.

Функциональный handler возвращает `Mono<ServerResponse>`. В аннотированном API можно вернуть `Mono<Dto>`, `ResponseEntity<Dto>` или `ProblemDetail` для ошибки (Q12).

## Q23. Как валидировать запросы в реактивном стеке?

```text
Boot 3.5, подключён Bean Validation provider. DTO содержит @NotBlank name.
POST получает {"name":""}. Сравните проверку @Valid @RequestBody Mono<Dto>
в контроллере и чтение того же DTO в HandlerFunction.
```

Валидация работает через привычный Bean Validation — `@Valid` с `@RequestBody` в WebFlux **работает так же надёжно, как в MVC**. Разница не в том, «сработает ли проверка», а в том, *как приходит ошибка*.

- На параметре ставят `@Valid` вместе с телом: `@Valid @RequestBody Dto body` — обычный вариант, проверка выполняется после десериализации тела. Можно валидировать и обёрнутое тело: `@Valid @RequestBody Mono<Dto> body` — тогда проверка произойдёт в момент, когда тело реально прочитано и `Mono` материализуется.
- При нарушении ограничений возникает `WebExchangeBindException` (реактивный аналог `MethodArgumentNotValidException` из MVC). **Ключевой реактивный нюанс:** с `Mono<Dto>` ошибка не бросается синхронно до входа в метод, а приходит **error-сигналом внутри реактивной цепочки** — её можно перехватить точечно через `onErrorResume` прямо на `Mono` тела.
- Глобально ошибку перехватывают в `@ControllerAdvice` через `@ExceptionHandler(WebExchangeBindException.class)` и формируют понятный ответ (список полей с ошибками); без обработчика клиент получит `400 Bad Request`.

В Boot 3.5 добавьте `spring-boot-starter-validation`, который подключает реализацию Jakarta Bean Validation. В функциональном обработчике (Q31) вызовите внедрённый `jakarta.validation.Validator` сами после декодирования. Если `CreateUserRequest` объявляет `@NotBlank String name`, тело `{"name":""}` должно дать `400` до вызова сервиса.

```java
Mono<ServerResponse> create(ServerRequest request) {
    return request.bodyToMono(CreateUserRequest.class)
        .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST)))
        .flatMap(dto -> {
            if (!validator.validate(dto).isEmpty()) {
                return ServerResponse.badRequest().build();
            }
            return userService.create(dto).flatMap(user -> ServerResponse
                .created(URI.create("/api/users/" + user.getId())).bodyValue(user));
        });
}
```

При встроенной валидации метода, например с прямым ограничением на параметре, возможен `HandlerMethodValidationException`. Это отдельная ветка от проверки DTO. `@Validated` на классе контроллера включает AOP-валидацию вместо встроенной валидации метода. [WebFlux Validation](https://docs.spring.io/spring-framework/reference/6.2/web/webflux/controller/ann-validation.html).

## Q24. Когда выбирать `WebFlux` вместо `Spring MVC`?

Выбор зависит от измеренной нагрузки и поддержки неблокирующих операций в зависимостях. WebFlux может помочь при высокой конкурентности I/O, если работа не блокирует event loop. Учитывайте стоимость миграции и ограничения внешних систем.

MVC поддерживает Servlet async, SSE и реактивный `WebClient`. Для JDBC и других блокирующих зависимостей стоит сравнить оба варианта на своём профиле нагрузки. Универсального порога соединений нет. [WebFlux Overview](https://docs.spring.io/spring-framework/reference/6.2/web/webflux/new-framework.html).

## Q25. Как обрабатывать таймауты и retry в реактивных цепочках?

Таймауты и повторы строятся из трёх операторов, которые ставят в цепочку друг за другом:

- **`timeout(Duration)`** — если за указанное время не пришёл следующий элемент, поток падает с `TimeoutException`. Вариант `timeout(Duration, fallback)` вместо ошибки переключается на запасной `Mono`/`Flux`.
- **`retry(n)`** — при ошибке переподписывается на источник до n раз (без задержки). Для внешних вызовов так делать опасно — мгновенные повторы добивают уже перегруженный сервис.
- **`retryWhen(Retry.backoff(...))`** — правильный способ для сети: повторы с нарастающей задержкой (экспоненциальный backoff) и `jitter`, чтобы развести во времени волну ретраев от множества клиентов.

Для `Mono` таймаут до `retryWhen` ограничивает попытку, а после него — весь вызов с задержками. Повторяйте только выбранные временные ошибки с учётом идемпотентности. Fallback учитывает тип ошибки при исчерпании повторов (Q34).

## Q26. Что такое `Reactor Context` и для чего он нужен?

**Reactor Context** — это иммутабельное хранилище «ключ-значение», привязанное к подписке. По сути, реактивная замена `ThreadLocal`: в event-loop-модели обработка «прыгает» между потоками, поэтому `ThreadLocal` не работает, а Context следует за цепочкой независимо от того, на каком потоке выполняется оператор.

Как с ним работают:

- **Запись** — `contextWrite(...)`. Важная особенность: контекст распространяется *снизу вверх* (от подписчика к источнику), поэтому `contextWrite` ставят **после** операторов, которые должны его видеть.
- **Чтение** — `deferContextual(ctx -> ...)` или специальные перегрузки операторов.
- Контекст иммутабелен: каждая запись создаёт новый экземпляр, старые значения не перезаписываются «вживую».

**Зачем нужен:** прокинуть сквозные данные без захламления сигнатур методов — `traceId` для трассировки, `SecurityContext` (так его и хранит Spring Security, Q40), локаль, tenant.

Вложенный publisher в `flatMap` участвует в композиции и может читать контекст downstream-подписчика. Отдельный ручной `subscribe()` не наследует его автоматически. `contextWrite` влияет на доступный контекст выше себя. [Reactor Context](https://projectreactor.io/docs/core/release/reference/advancedFeatures/context.html).

## Q27. Как тестировать с `StepVerifier`?

`StepVerifier.create(`fluxOrMono`)` — создать верификатор. Затем: `expectNext(...)`, `expectNextCount(n)`, `expectComplete()`, `expectError()`, `expectNextMatches(...)`. Завершить вызовом `verify()` или `verify(`Duration`)`. Для виртуального времени — `StepVerifier.withVirtualTime(() -> flux).thenAwait(...).expectNext(...).verify()`.

**Пример:** `StepVerifier.create(service.getUser(id)).expectNextMatches(u -> u.getName().equals("Alice")).expectComplete().verify(Duration.ofSeconds(2))` — проверяем, что `Mono` выдаёт один элемент и завершается. Для `Flux`: `expectNext(1).expectNext(2).expectNextCount(5).expectComplete().verify()`. Без вызова `verify()` подписка не выполняется — тест не проверит поток.

## Q28. Как обеспечить транзакционность в `R2DBC`?

Транзакции в R2DBC реактивные — управляются `ReactiveTransactionManager`. Есть три способа, от самого удобного к самому ручному:

- **`@Transactional`** с реактивным менеджером открывает транзакцию на подписке. Откат определяется правилами: по умолчанию для `RuntimeException` и `Error`, а checked-исключения можно настроить.
- **`TransactionalOperator`** — программный: оборачивает цепочку оператором `transactional(...)`. Удобно, когда границу транзакции нужно задать в коде, а не аннотацией.
- **Ручное управление** через `Connection`: `beginTransaction()`, операции на том же `Connection`, затем `commitTransaction()` или `rollbackTransaction()`. При ручном управлении закройте соединение и на успехе, и при ошибке или отмене. Для асинхронной очистки можно использовать `usingWhen` с отдельными ветками завершения. [R2DBC SPI 1.0, Connection](https://r2dbc.io/spec/1.0.0.RELEASE/api/io/r2dbc/spi/Connection.html).

Участвующим операциям нужен общий Reactor Context транзакции. Самостоятельный `subscribe()` обычно её не получает. Fallback внутри границы может превратить ошибку в успешное завершение. [Spring Transactional Annotation](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html).

В Spring Framework 6.2.19 отмена подписки на работу внутри `TransactionalOperator` вызывает откат. Например, `take(1)` после оператора может отменить незавершившийся транзакционный поток. Если `onErrorResume` внутри границы превращает сбой приложения в обычное завершение, оператор может зафиксировать уже сделанную запись. Это зависит от состояния транзакции. Если fallback требуется после отката, разместите его снаружи. [TransactionalOperatorImpl в Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-tx/src/main/java/org/springframework/transaction/reactive/TransactionalOperatorImpl.java#L74).

## Q29. Какие метрики и мониторинг для `WebFlux`?

Мониторинг WebFlux строится на тех же `Actuator` и `Micrometer`, что и MVC, плюс специфика реактивного стека:

- **HTTP-метрики** — через `Actuator`: длительность запросов, коды ответов, ошибки, таймауты (по эндпоинтам).
- **Метрики Netty** — `reactor.netty.*`: количество активных соединений, состояние пула, занятость event loop. Полезны, чтобы поймать насыщение сети раньше, чем оно ударит по latency.
- **Кастомные метрики** — через `MeterRegistry`: счётчики и таймеры на критичных участках цепочки.
- **Логирование потока** — оператор `log()` в цепочке печатает все реактивные сигналы (`onNext`, `onError`, `request`), что помогает отлаживать backpressure и порядок событий.
- **Распределённая трассировка** — `Micrometer Tracing` (бывший `Sleuth`): `traceId` прокидывается через `Reactor Context`, поэтому сквозная трассировка работает несмотря на смену потоков.

Reactor Context поддерживает корреляцию при смене потоков. С Micrometer Context Propagation и подходящими адаптерами значения можно переносить в `ThreadLocal`, например MDC.

## Q30. Какие best practices для реактивных приложений?

Главное правило одно: **никогда не блокировать поток event loop** — всё остальное вытекает из него.

- **Не блокировать в цепочке.** Любой блокирующий вызов (`JDBC`, синхронный SDK, `.block()`) на потоке Netty замораживает обслуживание сотен запросов. Если убрать нельзя — выносите на отдельный пул через `subscribeOn(Schedulers.boundedElastic())`.
- **BlockHound** обнаруживает поддерживаемые инструментированные блокировки на отмеченных неблокирующих потоках. Покрытие зависит от интеграции и версии.
- **Не «глотать» подписку.** Пустой `subscribe()` без обработки ошибок прячет сбои; в контроллере цепочку должен подписать сам Spring (вернуть `Mono`/`Flux`), а не вы вручную.
- **Всегда обрабатывать ошибки** — `onErrorResume`/`onErrorReturn` для восстановления, `doOnError` для логирования. Необработанная ошибка терминально гасит поток.
- **Учитывать backpressure** — для быстрых источников и медленных потребителей (Q14), иначе риск переполнения памяти.
- **Не плодить лишние подписки** — повторный `subscribe()` на cold-источник = повторное выполнение (повторный запрос к БД/сети).
- **Тестировать через `StepVerifier`** — обычные ассерты не дождутся асинхронного результата.
- **Документировать контракт потока** — cold или hot, одноразовый ли он; от этого зависит, можно ли его переиспользовать.

## Q31. (!) Как использовать `RouterFunction` для функционального стиля маршрутизации?

Как связать маршруты с обработчиками в функциональной конфигурации?

```java
interface UserRoutesInput {
    // GET /api/users
    Mono<ServerResponse> getAll(ServerRequest request);

    // GET /api/users/{id}
    Mono<ServerResponse> getById(ServerRequest request);

    // POST /api/users
    Mono<ServerResponse> create(ServerRequest request);
}
```

**Разбор.** `RouterFunction` — альтернатива аннотационной модели. Маршруты и обработчики определяются явно в коде, что упрощает тестирование и композицию.

```java
// Handler — обработчик запросов (аналог методов контроллера)
@Component
public class UserHandler {
    private final UserService userService;
    private final jakarta.validation.Validator validator;

    public UserHandler(UserService userService, jakarta.validation.Validator validator) {
        this.userService = userService;
        this.validator = validator;
    }

    public Mono<ServerResponse> getAll(ServerRequest request) {
        return ServerResponse.ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(userService.findAll(), UserDto.class);
    }

    public Mono<ServerResponse> getById(ServerRequest request) {
        long id;
        try {
            id = Long.parseLong(request.pathVariable("id"));
        } catch (NumberFormatException ex) {
            return ServerResponse.badRequest().build();
        }
        return userService.findById(id)
            .flatMap(user -> ServerResponse.ok().bodyValue(user))
            .switchIfEmpty(ServerResponse.notFound().build());
    }

    public Mono<ServerResponse> create(ServerRequest request) {
        return request.bodyToMono(CreateUserRequest.class)
            .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST)))
            .flatMap(dto -> {
                if (!validator.validate(dto).isEmpty()) {
                    return ServerResponse.badRequest().build();
                }
                return userService.create(dto).flatMap(user -> ServerResponse
                    .created(URI.create("/api/users/" + user.getId()))
                    .bodyValue(user));
            });
    }
}

// Router — определяет маршруты
@Configuration
public class UserRouter {
    @Bean
    public RouterFunction<ServerResponse> userRoutes(UserHandler handler) {
        return RouterFunctions.route()
            .path("/api/users", builder -> builder
                .GET("", handler::getAll)
                .GET("/{id}", handler::getById)
                .POST("", handler::create)
            )
            .build();
    }
}

// Несколько router'ов объединяются автоматически через Spring-контекст.
// Можно комбинировать вручную:
@Bean
public RouterFunction<ServerResponse> allRoutes(UserHandler u, OrderHandler o) {
    return RouterFunctions.route()
        .path("/api/users", b -> b.GET("", u::getAll).POST("", u::create))
        .path("/api/orders", b -> b.GET("", o::getAll))
        .filter((req, next) -> {
            log.info(">>> {} {}", req.method(), req.path());
            return next.handle(req);
        })
        .build();
}
```

**Тестирование `RouterFunction` без HTTP-сервера:**
```java
@Test
void shouldReturnUsers() {
    RouterFunction<ServerResponse> router = new UserRouter().userRoutes(handler);

    WebTestClient client = WebTestClient.bindToRouterFunction(router).build();

    client.get().uri("/api/users")
        .exchange()
        .expectStatus().isOk()
        .expectBodyList(UserDto.class).hasSize(3);
}
```

Два примера конфигурации маршрутов — альтернативы. При регистрации совпадающих маршрутов порядок становится частью поведения. [WebFlux.fn](https://docs.spring.io/spring-framework/reference/6.2/web/webflux-functional.html).

С валидным DTO и созданным ID `42` POST возвращает `201` с `Location: /api/users/42`. Нечисловой ID `abc` даёт `400` до вызова сервиса. Если поиск по числовому ID вернул `Mono.empty()`, клиент получает `404`. Для проверки DTO нужен `Validator` из Q23.

## Q32. (!) Что такое `WebFilter` и как он работает?

```text
GET /internal/reports без Authorization должен получить 401,
причём счётчик вызовов обработчика должен остаться равным нулю.
GET /public/ping доступен без токена.
Где реализовать это правило и как продолжить обработку допустимого запроса?
```

`WebFilter` — реактивный аналог `jakarta.servlet.Filter`. Встраивается в цепочку обработки до `DispatcherHandler` и работает с `ServerWebExchange`.

```java
// Фильтр наблюдает завершение своей цепочки
@Component
@Order(1)  // порядок применения
public class RequestLoggingFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpRequest req = exchange.getRequest();
        long startTime = System.currentTimeMillis();

        return chain.filter(exchange)
            .doOnSuccess(v -> {
                long elapsed = System.currentTimeMillis() - startTime;
                log.info("{} {} → {} [{}ms]",
                    req.getMethod(), req.getPath(),
                    exchange.getResponse().getStatusCode(), elapsed);
            })
            .doOnError(ex -> log.error("{} {}: ошибка цепочки",
                req.getMethod(), req.getPath(), ex));
    }
}

// Фильтр аутентификации по токену
@Component
@Order(2)
public class TokenAuthFilter implements WebFilter {

    private final TokenService tokenService;
    private final PathPattern internal = new PathPatternParser().parse("/internal/**");

    public TokenAuthFilter(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        if (!internal.matches(exchange.getRequest().getPath().pathWithinApplication())) {
            return chain.filter(exchange);
        }
        String token = exchange.getRequest().getHeaders()
            .getFirst(HttpHeaders.AUTHORIZATION);

        if (token == null || !token.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        return tokenService.validate(token.substring(7))
            .onErrorResume(InvalidTokenException.class, ex -> Mono.empty())
            .map(Optional::of)
            .defaultIfEmpty(Optional.empty())
            .flatMap(claims -> {
                if (claims.isEmpty()) {
                    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                    return exchange.getResponse().setComplete();
                }
                return chain.filter(exchange)
                    .contextWrite(Context.of("userId", claims.get().getSubject()));
            });
    }
}
```

**Отличие от `HandlerFilterFunction`** (для `RouterFunction`):
```java
// HandlerFilterFunction — только для функционального стиля, более типобезопасен
RouterFunction<ServerResponse> routes = RouterFunctions.route()
    .GET("/api/users", handler::getAll)
    .filter((request, next) -> {
        // работает только внутри этого router'а
        return next.handle(request);
    })
    .build();
```

`InvalidTokenException` — условная ошибка проверки токена. Технические ошибки проверки и ошибки дальнейшей цепочки проходят дальше.

Этот фильтр иллюстрирует локальный контракт маршрутов и запускается отдельно от цепочки Spring Security из Q40. `doOnError` видит исключение до внешнего `WebExceptionHandler`. Окончательный HTTP-статус для логов берите на уровне сервера после обработки обмена, например из access log Reactor Netty. [Порядок обёрток WebHttpHandlerBuilder в Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-web/src/main/java/org/springframework/web/server/adapter/WebHttpHandlerBuilder.java).

## Q33. Как реализовать `WebSocket` в `Spring WebFlux`?

Как организовать обмен сообщениями и завершение реактивной обработки для этого маршрута?

```text
Путь: /ws/chat
Приём: читать текстовые сообщения клиента.
Отправка: доставлять принятые сообщения подключённым клиентам.
Если любое направление сессии завершилось, работа второго должна остановиться.
При сбое сессии остальные остаются подключёнными. После ухода всех клиентов
новые клиенты снова могут обмениваться сообщениями. История не нужна.
Если медленный клиент не готов принять сообщение, его допустимо пропустить.
Какой publisher должен вернуть handle и где живёт общая шина?
```

**Разбор.** В отличие от `SSE` (Q18, поток только от сервера), `WebSocket` — полнодуплексный канал. В WebFlux он реализуется через `WebSocketHandler`: внутри одного метода `handle(session)` описываются оба направления — приём (`session.receive()`) и отправка (`session.send(...)`), оба как реактивные потоки. Для рассылки сообщения нескольким подписчикам используют `Sinks.Many` (мост из императивного кода в реактивный поток).

```java
// Handler для WebSocket-сессии
@Component
public class ChatWebSocketHandler implements WebSocketHandler {

    private static final org.slf4j.Logger log =
        org.slf4j.LoggerFactory.getLogger(ChatWebSocketHandler.class);

    private final Object emissionLock = new Object();
    private final Sinks.Many<String> chatSink =
        Sinks.many().multicast().directBestEffort();

    @Override
    public Mono<Void> handle(WebSocketSession session) {
        // Получение сообщений от клиента и публикация в sink
        Mono<Void> input = session.receive()
            .map(WebSocketMessage::getPayloadAsText)
            .doOnNext(msg -> publish(session.getId() + ": " + msg))
            .doOnError(ex -> log.warn("WebSocket receive failed for {}", session.getId(), ex))
            .then();

        // Отправка сообщений всем подписчикам
        Flux<WebSocketMessage> output = chatSink.asFlux()
            .map(session::textMessage);

        return Mono.firstWithSignal(session.send(output), input);
    }

    private void publish(String message) {
        Sinks.EmitResult result;
        synchronized (emissionLock) {
            result = chatSink.tryEmitNext(message);
        }
        if (result.isFailure()) {
            log.warn("Chat message was not emitted: {}", result);
        }
    }
}

// Регистрация маршрута WebSocket
@Configuration
public class WebSocketConfig {
    @Bean
    public HandlerMapping webSocketMapping(ChatWebSocketHandler handler) {
        Map<String, WebSocketHandler> map = Map.of("/ws/chat", handler);

        SimpleUrlHandlerMapping mapping = new SimpleUrlHandlerMapping();
        mapping.setUrlMap(map);
        mapping.setOrder(-1); // порядок среди HandlerMapping
        return mapping;
    }

    @Bean
    public WebSocketHandlerAdapter webSocketHandlerAdapter() {
        return new WebSocketHandlerAdapter();
    }
}
```

`firstWithSignal` завершает обработку сессии по первому терминальному сигналу одной из двух веток и отменяет другую. `and` при нормальном завершении ждёт вторую ветку. Жизненным циклом соединения управляет реактивный адаптер. Терминальный сигнал одной сессии не передаётся в общий sink.

Все сессии вызывают `publish` одного экземпляра handler. Монитор охватывает вызов `tryEmitNext`: две публикации из разных сессий проходят его по очереди. Если у обоих клиентов на момент каждой эмиссии есть спрос, оба получат оба сообщения в одном порядке. Какая публикация войдёт первой, заранее неизвестно. В этом учебном примере синхронная ветка подписчика только создаёт кадр и передаёт его в асинхронную отправку. Контенция за монитор занимает event loop, поэтому под высокой нагрузкой отдельно проектируйте и измеряйте границу сериализации.

`directBestEffort()` пропускает сообщение у подписчика без спроса, а `OK` означает, что сообщение принял хотя бы один подписчик шины. Это ещё не подтверждение записи кадра в сеть. `FAIL_ZERO_SUBSCRIBER` означает отсутствие подписчиков, `FAIL_OVERFLOW` при этой стратегии означает отсутствие спроса у всех. Оба исхода логируются. Конкурентные вызовы сессий через общий монитор исключают `FAIL_NON_SERIALIZED` для этого маршрута. При ошибке записи завершается только соответствующая сессия. Её подписка снимается, общий sink остаётся доступен новым клиентам и не хранит историю.

**Проверка с двумя клиентами.** Подключите A и B через `ReactorNettyWebSocketClient`, дождитесь двух подписок на шину и обеспечьте спрос минимум на два сообщения у каждого. По одному стартовому сигналу отправьте с A и B тексты с разными ID. До проверки не закрывайте соединения. Каждый клиент должен получить оба ID, порядок списков совпадает. Отдельно закройте B, дождитесь одной подписки и проверьте, что A продолжает получать сообщения. Затем закройте A, дождитесь нуля подписок и повторите обмен с новой парой на том же сервере. Ограничьте ожидание каждого шага. В опыте со сбоем канала B проверьте те же границы подписок и обмен A.

[WebFlux WebSocket](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webflux-websocket.adoc#L185) · [Стратегии Sinks в Reactor 3.7.0](https://github.com/reactor/reactor-core/blob/v3.7.0/reactor-core/src/main/java/reactor/core/publisher/SinksSpecs.java).

## Q34. (!) Как настроить реактивный `WebClient` с retry и таймаутами?

Как настроить клиент для заданной политики времени ожидания, повторов и резервного результата?

```text
Запрос: идемпотентный GET /api/payments/{id}
Лимит попытки: 2 с. Общий лимит с повторами и паузами: 6 с.
Reactor Netty 1.2.0. Максимум три отправки из этого клиента.
Повтор: только HTTP 503 или прикладной таймаут попытки.
Максимум два повтора. Минимальный backoff 200 мс, с jitter.
Успешный ответ без тела считается ошибкой контракта, повторять его нельзя.
Fallback: вернуть неизвестный статус, если исчерпаны повторы по этим причинам
или истёк общий лимит. Остальные ошибки передать вызывающему коду.
```

**Разбор.** Надёжный `WebClient` собирают из двух уровней настроек: **транспортных таймаутов** (на уровне `Reactor Netty` — connect/read/write/response) и **логики устойчивости** в цепочке вызова (`timeout`, `retryWhen` с backoff, маппинг статусов, fallback). Ниже — `@Bean` с настроенным коннектором и сервис, который применяет ретраи только к временным ошибкам.

```java
@Configuration
public class WebClientConfig {

    @Bean
    public WebClient paymentWebClient() {
        // Настройка Reactor Netty соединения
        HttpClient httpClient = HttpClient.create()
            .disableRetry(true)
            .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 3000)
            .responseTimeout(Duration.ofSeconds(10));

        return WebClient.builder()
            .baseUrl("https://payment-api.example.com")
            .clientConnector(new ReactorClientHttpConnector(httpClient))
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader("X-Client-Id", "cheatsheet-app")
            .filter(logRequest())
            .build();
    }

    private ExchangeFilterFunction logRequest() {
        return (req, next) -> {
            log.info("WebClient → {} {}", req.method(), req.url());
            return next.exchange(req);
        };
    }
}

// Чтение статуса платежа: GET без побочных эффектов.
@Service
public class PaymentStatusClient {
    private final WebClient webClient;

    public PaymentStatusClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<PaymentStatus> readStatus(String id) {
        return Mono.defer(() -> webClient.get()
                .uri("/api/payments/{id}", id)
                .retrieve()
                .onStatus(status -> status.value() == 503, response ->
                    Mono.error(new ServiceUnavailableException("Payment service unavailable")))
                .bodyToMono(PaymentStatus.class)
                .switchIfEmpty(Mono.error(new EmptyPaymentResponseException())))
            .timeout(Duration.ofSeconds(2), Mono.error(AttemptDeadlineExceeded::new))
            .retryWhen(Retry.backoff(2, Duration.ofMillis(200))
                .filter(ex -> ex instanceof ServiceUnavailableException
                    || ex instanceof AttemptDeadlineExceeded)
                .onRetryExhaustedThrow((spec, signal) -> signal.failure()))
            .timeout(Duration.ofSeconds(6), Mono.error(CallDeadlineExceeded::new))
            .onErrorResume(ex ->
                ex instanceof ServiceUnavailableException
                    || ex instanceof AttemptDeadlineExceeded
                    || ex instanceof CallDeadlineExceeded
                    ? Mono.just(PaymentStatus.unknown())
                    : Mono.error(ex));
    }
}
```

Все четыре класса в примере обозначают отдельные прикладные исключения, наследующие `RuntimeException`. `ServiceUnavailableException` обозначает HTTP 503, `AttemptDeadlineExceeded` отмечает дедлайн попытки, `CallDeadlineExceeded` отмечает дедлайн всего вызова, а `EmptyPaymentResponseException` обозначает успешный ответ без тела. Первый дедлайн ограничивает одну подписку, второй включает подписки и паузы. Транспортные ошибки, HTTP 400 и пустое успешное тело остаются ошибками. Без `disableRetry(true)` коннектор Reactor Netty 1.2.0 может повторить запрос при определённом сбросе соединения внутри одной подписки. Здесь также нет редиректов и повторов во внешних фильтрах клиента, поэтому одна прикладная попытка может дать максимум одну отправку из этого клиента. Промежуточные прокси могут иметь собственную политику. [HttpClient.disableRetry в Reactor Netty 1.2.0](https://github.com/reactor/reactor-netty/blob/v1.2.0/reactor-netty-http/src/main/java/reactor/netty/http/client/HttpClient.java#L631). По умолчанию Reactor оборачивает причину при исчерпании повторов. Здесь `onRetryExhaustedThrow` сохраняет исходный тип для fallback. Для записи через POST нужен отдельный контракт идемпотентности. [RetryBackoffSpec](https://projectreactor.io/docs/core/release/api/reactor/util/retry/RetryBackoffSpec.html).

## Q35. Как управлять `WebSession` в реактивном стеке?

Какие операции с сессией нужны для этих маршрутов?

```text
GET /api/session/data: прочитать атрибуты текущей сессии.
GET /api/session/info: получить ID, время создания и количество атрибутов.
POST /api/session/logout: завершить текущую сессию.
```

**Разбор.** `WebSession` — реактивный аналог `HttpSession`. Управляется через `WebSessionManager` (по умолчанию — in-memory с `DefaultWebSessionManager`).

```java
@RestController
@RequestMapping("/api/session")
public class SessionController {

    private final CartService cartService;

    public SessionController(CartService cartService) {
        this.cartService = cartService;
    }

    // Получение сессии через параметр метода
    @GetMapping("/data")
    public Mono<Map<String, Object>> getSessionData(WebSession session) {
        return Mono.just(session.getAttributes());
    }

    // Сохранение данных в сессии
    @PostMapping("/cart/add")
    public Mono<ResponseEntity<List<CartItem>>> addToCart(WebSession session,
                                          @RequestBody CartItem item) {
        session.start();
        return cartService.addItemAtomically(session.getId(), item)
            .map(ResponseEntity::ok);
    }

    // Сессия через ServerWebExchange
    @GetMapping("/info")
    public Mono<String> sessionInfo(ServerWebExchange exchange) {
        return exchange.getSession()
            .map(ws -> "Session ID: " + ws.getId() +
                       ", Created: " + ws.getCreationTime() +
                       ", Attrs: " + ws.getAttributes().size());
    }

    // Инвалидация сессии (logout)
    @PostMapping("/logout")
    public Mono<Void> logout(WebSession session) {
        return session.invalidate();
    }
}
```

**Не путать типы ответов двух стилей:** в аннотированном `@RestController` возвращают `Mono<T>`/`Flux<T>` или `ResponseEntity`, когда нужно управлять статусом и заголовками. `ServerResponse` — тип из **функционального стиля** (`RouterFunction` + `HandlerFunction`, Q31); внутри аннотированного контроллера он не работает — фреймворк не знает, как его сериализовать в ответ.

`CartService` обозначает атомарную операцию хранилища корзины. Чтение и изменение общего списка в сессии может потерять параллельные обновления. Отдельное хранилище должно управлять сроком хранения корзин. Для Redis-сессий в Boot 3.5 подключите `spring-session-data-redis` и реактивный Redis starter:
```yaml
spring:
  session:
    timeout: 30m
  data:
    redis:
      host: localhost
      port: 6379
```

Для ручной конфигурации можно использовать `@EnableRedisWebSession` вместо автоконфигурации Boot.

Возвращайте `session.invalidate()` из обработчика, чтобы дождаться завершения по контракту `WebSession`. В Framework 6.2.19 встроенное in-memory хранилище удаляет сессию уже при вызове метода. Реактивное внешнее хранилище может завершить удаление позже. [InMemoryWebSessionStore.invalidate](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-web/src/main/java/org/springframework/web/server/session/InMemoryWebSessionStore.java#L279).

## Q36. (!) Как интегрировать `R2DBC` с `Spring Data` и получить полностью реактивный стек?

**R2DBC (Reactive Relational Database Connectivity)** — реактивный драйвер для реляционных БД.

**Зависимости (PostgreSQL):**
```groovy
implementation 'org.springframework.boot:spring-boot-starter-data-r2dbc'
implementation 'org.postgresql:r2dbc-postgresql'
```

**Конфигурация:**
```yaml
spring:
  r2dbc:
    url: r2dbc:postgresql://localhost:5432/mydb
    username: user
    password: secret
    pool:
      max-size: 10
      initial-size: 5
```

**Entity и репозиторий:**
```java
// Entity — без JPA-аннотаций, только Spring Data
@Table("users")
public record User(@Id Long id, String name, String email,
                   @Column("created_at") LocalDateTime createdAt) {}

// Реактивный репозиторий
public interface UserRepository extends ReactiveCrudRepository<User, Long> {

    Flux<User> findByEmail(String email);

    @Query("SELECT * FROM users WHERE created_at > :since ORDER BY created_at DESC")
    Flux<User> findRecentUsers(LocalDateTime since);

    @Modifying
    @Query("UPDATE users SET email = :email WHERE id = :id")
    Mono<Integer> updateEmail(Long id, String email);
}

// Сервис с транзакциями
@Service
@Transactional(transactionManager = "connectionFactoryTransactionManager")
public class UserService {
    private final UserRepository userRepo;
    private final AuditRepository auditRepo;

    public UserService(UserRepository userRepo, AuditRepository auditRepo) {
        this.userRepo = userRepo;
        this.auditRepo = auditRepo;
    }

    public Mono<User> createUser(CreateUserRequest req) {
        User user = new User(null, req.name(), req.email(), LocalDateTime.now());
        return userRepo.save(user)
            .flatMap(saved ->
                auditRepo.save(new AuditLog("user_created", saved.id()))
                    .thenReturn(saved)
            );
        // RuntimeException от auditRepo по умолчанию приводит к откату.
    }
}
```

**Ключевые отличия от JPA:**
- Нет JPA lazy loading. Отдельный запрос на каждую строку по-прежнему может дать N+1.
- Связи (`@OneToMany`) — только вручную через JOIN или отдельные запросы
- SQL-скрипты в Boot 3.5 настраиваются через `spring.sql.init.*`. Для внешней БД можно задать `spring.sql.init.mode=always`. [Boot Database Initialization](https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html).
- Аннотация `@Transactional` работает через реактивный `ReactiveTransactionManager`

В примере оба репозитория и `R2dbcTransactionManager` из автоконфигурации Boot, бин `connectionFactoryTransactionManager`, используют один `ConnectionFactory`. [R2DBC-автоконфигурация Boot 3.5.16](https://github.com/spring-projects/spring-boot/blob/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/r2dbc/R2dbcTransactionManagerAutoConfiguration.java).

Внешний клиент вызывает `createUser` через Spring-прокси и подписывается на возвращённый `Mono`. Если INSERT пользователя прошёл, запись аудита завершилась `RuntimeException` и ошибка покинула цепочку, следующий запрос после отката не найдёт пользователя. Оба репозитория должны участвовать в Reactor Context этой транзакции. См. также сценарии отмены и fallback в Q28.

## Q37. Какие операторы `Project Reactor` важнее всего знать для собеседования?

Какие операторы подходят для синхронного преобразования и для двух вариантов асинхронной обработки: выдача по готовности или сохранение порядка входа? Какой порядок получится в каждом случае?

```text
Сравните concatMap, map и flatMap. Выберите оператор для преобразования,
выдачи по готовности и последовательного поиска. Укажите порядок результатов.
Вход: синхронный Flux.just(1, 2, 3). Спрос не ограничен.
Синхронный вариант преобразует каждый ID в строку.
Каждая подписка на поиск неблокирующая, поиск выдаёт один ответ и завершается.
Задержки от подписки на поиск: ID 1 = 90 мс, ID 2 = 20 мс, ID 3 = 50 мс.
В варианте выдачи по готовности конкурентность 3, поэтому три подписки
стартуют практически одновременно.
В этой модели разницей во времени их старта можно пренебречь.
```

**Разбор.** Для указанных ID синхронный `map` сохраняет входной порядок. При перекрывающихся подписках и заданных задержках `flatMap` выдаст ответы в порядке 2, 3, 1. `concatMap` подписывается на каждый поиск после завершения предыдущего, поэтому ответы 1, 2, 3 придут примерно на 90, 110 и 160-й мс. `flatMapSequential` с конкурентностью 3 тоже подписывается заранее, но буферизует опередившие результаты для выдачи по порядку входа.

Минимальный набор, который спрашивают чаще всего, удобно держать в голове по группам:

- **Преобразование:** `map` преобразует значение, `flatMap` объединяет вложенные publishers, а `concatMap` подписывается последовательно.
- **Фильтрация и ограничение:** `filter`, `take`, `skip`.
- **Агрегация:** `reduce`, `collectList`, `buffer`, `groupBy`.
- **Комбинирование:** `zip` (попарно), `merge` (по готовности), `concat` (последовательно).
- **Пустота и ошибки:** `switchIfEmpty`, `defaultIfEmpty`, `onErrorResume`, `doOnError`.
- **Прочее:** `cache` (мемоизация результата), `doOnNext`/`doOnComplete` (побочные эффекты без вмешательства в поток).

`flatMap` и `merge` могут объединять одновременно активные источники без создания новых потоков. `zip` требует значения каждого источника.

```java
// map — синхронное преобразование каждого элемента
Flux.just("alice", "bob")
    .map(String::toUpperCase)
    // → "ALICE", "BOB"

// flatMap — объединение вложенных publishers
Flux.just(1L, 2L, 3L)
    .flatMap(id -> userRepo.findById(id)) // порядок может измениться
    .subscribe(System.out::println);

// concatMap — как flatMap, но сохраняет порядок (последовательно)
Flux.just(1L, 2L, 3L)
    .concatMap(id -> userRepo.findById(id)) // последовательно, порядок сохраняется

// filter — фильтрация
Flux.range(1, 10)
    .filter(n -> n % 2 == 0)  // → 2, 4, 6, 8, 10

// reduce — агрегация в Mono
Flux.range(1, 5)
    .reduce(0, Integer::sum)   // → Mono.just(15)

// collectList — Flux → Mono<List>
Flux.just("a", "b", "c")
    .collectList()  // → Mono.just(["a","b","c"])

// zip — объединение по позиции
Mono<String> name = Mono.just("Alice");
Mono<Integer> age = Mono.just(30);
Mono.zip(name, age, (n, a) -> n + " is " + a)  // → "Alice is 30"

// merge — по готовности источников
Flux.merge(flux1, flux2, flux3)

// concat — последовательно, с сохранением порядка
Flux.concat(flux1, flux2, flux3)

// switchIfEmpty — fallback при пустом publisher
userRepo.findById(id)
    .switchIfEmpty(Mono.error(new NotFoundException("User " + id)))

// defaultIfEmpty — значение по умолчанию
userRepo.findById(id)
    .defaultIfEmpty(User.anonymous())

// doOnNext / doOnError / doOnComplete — side effects без изменения потока
flux
    .doOnNext(item -> log.info("Processing: {}", item))
    .doOnError(ex -> metrics.incrementError())
    .doOnComplete(() -> log.info("Done"))

// onErrorResume — восстановление при ошибке
userRepo.findById(id)
    .onErrorResume(DatabaseException.class, ex -> Mono.just(User.fallback()))

// cache — подписка вычисляется один раз, результат переиспользуется
Mono<Config> config = configService.load().cache(Duration.ofMinutes(5));

// take / skip — ограничение и пропуск
Flux.range(1, 100).skip(10).take(5)  // → 11, 12, 13, 14, 15

// buffer — группировка элементов
Flux.range(1, 10).buffer(3)  // → [1,2,3], [4,5,6], [7,8,9], [10]

// groupBy — разделение на подпотоки по ключу
Flux.just("a1", "b1", "a2", "b2")
    .groupBy(s -> s.charAt(0))
    .flatMap(group -> group.collectList()
        .map(list -> group.key() + ": " + list))
    // → "a: [a1, a2]", "b: [b1, b2]"
```

---

## Q38. Как WebFlux работает совместно с Virtual Threads (Java 21)?

```text
Java 21, Spring Boot 3.5, Reactor 3.7. Включено только
spring.threads.virtual.enabled=true. Свойства JVM для Reactor не заданы.
Legacy-вызов нельзя выполнять на HTTP event loop. Как его вынести?
Что покажет Thread.currentThread().isVirtual() внутри вызова
на стандартном Schedulers.boundedElastic() при этих настройках?
```

**Virtual Threads** (Project Loom) и **WebFlux** решают одну проблему — масштабируемость при I/O-нагрузке, но разными способами. Важно понимать, когда их комбинирование имеет смысл, а когда нет.

**Ключевое различие:**

| | WebFlux (Reactor) | Virtual Threads (Loom) |
|--|--|--|
| Модель | Неблокирующий event-loop | Блокирующий код на лёгких потоках |
| Стек | Реактивный (`Mono`/`Flux`) | Привычный императивный |
| Стек вызовов | Плохо читаемый (операторы) | Обычный, понятный stacktrace |
| Подходит для | Streaming, SSE, WebSocket | CRUD с блокирующим I/O |

**Когда комбинировать WebFlux + Virtual Threads имеет смысл:**

```java
// Перенос блокирующей операции с event loop на отдельный пул
Mono<String> result = Mono.fromCallable(() -> blockingLegacyService.call())
    .subscribeOn(Schedulers.boundedElastic()); // по умолчанию — пул платформенных потоков
```

```yaml
# Spring Boot 3.2+ / Spring 6.1+: включение virtual threads (по умолчанию выключено)
spring:
  threads:
    virtual:
      enabled: true
```

**Важный нюанс, который любят на собеседованиях:** `Schedulers.boundedElastic()` по умолчанию работает на **платформенных потоках** — никакой «автоматической дружбы» с virtual threads у него нет. VT-исполнение появилось позже (Reactor 3.6+) и включается **явно**: системным свойством `reactor.schedulers.defaultBoundedElasticOnVirtualThreads=true` (тогда `boundedElastic()` отдаёт scheduler на виртуальных потоках, по одному на задачу) или созданием собственного VT-исполнителя (`Thread.ofVirtual()`, в Spring — `VirtualThreadTaskExecutor`). Флаг `spring.threads.virtual.enabled=true` переводит на виртуальные потоки инфраструктурные исполнители Spring Boot, но сам по себе не делает Reactor-шедулеры виртуальными.

**Практические сценарии:**
- **WebFlux + Virtual Threads**: если часть операций блокирующая (legacy JDBC, синхронные SDK) — перенос на `Schedulers.boundedElastic()`; при явно включённом VT-режиме эти блокирующие задачи лягут на виртуальные потоки
- **Spring MVC + Virtual Threads** (Spring Boot 3.2+): для простых REST API более читаемая альтернатива WebFlux
- **WebFlux без Virtual Threads**: для чисто реактивного стека (R2DBC, WebClient) — виртуальные потоки не нужны

Виртуальные потоки не переносят блокирующий вызов с event loop автоматически. Оберните вызов в `fromCallable` и явно выберите планировщик или исполнитель. Флаг Boot сам не меняет `boundedElastic()`.

---

## Q39. Как интегрировать Resilience4j с WebFlux?

```text
Холодный Mono запускает HTTP-запрос при каждой подписке.
Нужно перед запросом проверять состояние общего circuit breaker.
Вызывающий код различает отказ в разрешении и ошибку HTTP-вызова.
Как встроить эту политику в реактивную цепочку?
```

`Resilience4j` поддерживает реактивный стек через модуль `resilience4j-reactor`. Операторы-трансформеры оборачивают `Mono`/`Flux` в `CircuitBreaker`, `RateLimiter`, `Retry`, `Bulkhead`.

**Подключение:**
```kotlin
implementation("io.github.resilience4j:resilience4j-reactor:2.3.0")
implementation("io.github.resilience4j:resilience4j-spring-boot3:2.3.0")
implementation("org.springframework.boot:spring-boot-starter-aop")
implementation("org.springframework.boot:spring-boot-starter-actuator")
```

**Один breaker на клиент сервиса.** Создайте его при инициализации и сохраните в поле. Метод чтения использует тот же экземпляр для всех вызовов.

```java
private final CircuitBreaker cb =
    CircuitBreakerRegistry.ofDefaults().circuitBreaker("userService");

Mono<User> getUser(long id) {
    return userWebClient.get()
        .uri("/users/{id}", id)
        .retrieve()
        .bodyToMono(User.class)
        .transformDeferred(CircuitBreakerOperator.of(cb));
}
```

При открытом breaker оператор выдаёт `CallNotPermittedException` до подписки на источник. HTTP-запрос не отправляется. Если breaker разрешил подписку, HTTP 503 при настройках `retrieve()` по умолчанию даёт `WebClientResponseException.ServiceUnavailable`. Цепочка сохраняет оба сигнала, и вызывающий код может обработать их по-разному.

**Проверка.** Настройте тестовый upstream на HTTP 503. При закрытом breaker подпишитесь один раз и проверьте одну HTTP-отправку и ошибку 503. Затем явно переведите тот же breaker в состояние `OPEN` и повторите подписку. Проверьте `CallNotPermittedException` и отсутствие прироста счётчика запросов.

**Retry с Flux:**
```java
Retry retry = RetryRegistry.ofDefaults().retry("dataStream");

Flux<Event> events = eventService.streamEvents()
    .transformDeferred(RetryOperator.of(retry));
```

**Rate Limiter:**
```java
RateLimiter rateLimiter = RateLimiterRegistry.ofDefaults().rateLimiter("api");

Mono<Response> response = apiClient.call()
    .transformDeferred(RateLimiterOperator.of(rateLimiter));
```

**Другой контракт с fallback через аннотацию.** Если при запрете допуска вызывающему коду полагается анонимный пользователь, обрабатывайте только `CallNotPermittedException`. В примере со Spring Boot Starter HTTP-ошибка по-прежнему выходит наружу.
```java
@CircuitBreaker(name = "userService", fallbackMethod = "fallback")
public Mono<User> getUser(Long id) {
    return webClient.get().uri("/users/" + id).retrieve().bodyToMono(User.class);
}

public Mono<User> fallback(Long id, CallNotPermittedException ex) {
    return Mono.just(User.anonymous());
}
```

`transformDeferred` применяет трансформацию заново при каждой подписке. Если тот же `CircuitBreakerOperator` применён через `transform` при сборке цепочки, разрешение всё равно проверяется в `subscribe`. Аннотация в этом примере требует вызова через Spring AOP-прокси. [Resilience4j 2.3.0, MonoCircuitBreaker](https://github.com/resilience4j/resilience4j/blob/v2.3.0/resilience4j-reactor/src/main/java/io/github/resilience4j/reactor/circuitbreaker/operator/MonoCircuitBreaker.java#L32) · [Зависимости Boot 3](https://resilience4j.readme.io/docs/getting-started-3).

Если `retryWhen` оборачивает breaker, каждая переподписка снова запрашивает разрешение и отдельно влияет на статистику breaker. Если breaker оборачивает всю цепочку с повторами, он наблюдает один итог вызова.

Повтор подписки на потоковый источник может повторно доставить элементы, выданные до ошибки. Для побочных эффектов предусмотрите дедупликацию или возобновление по позиции.


---

## Q40. Как Spring Security работает в реактивном стеке?

```text
WebFlux, Spring Security 6.5.11. /public/** открыт, /profile требует
аутентификации, /admin/** требует ROLE_ADMIN. API принимает bearer JWT.
Имеются валидные токены с scope=read и без роли либо с roles=["ADMIN"].
Как настроить правила и как обработчик получает аутентификацию?
```

В WebFlux-приложениях Spring Security использует **реактивный стек безопасности** — `ReactiveSecurityContextHolder` вместо `SecurityContextHolder`, и `SecurityWebFilterChain` вместо `SecurityFilterChain`.

**Ключевые компоненты:**

| Servlet (MVC) | Reactive (WebFlux) |
|--|--|
| `SecurityContextHolder` | `ReactiveSecurityContextHolder` |
| `SecurityFilterChain` | `SecurityWebFilterChain` |
| `UserDetailsService` | `ReactiveUserDetailsService` |
| `AuthenticationManager` | `ReactiveAuthenticationManager` |

Для этого API в Boot 3.5 подключите `spring-boot-starter-oauth2-resource-server` и задайте `spring.security.oauth2.resourceserver.jwt.issuer-uri` издателя. Boot предоставит `ReactiveJwtDecoder`, который проверяет подпись, издателя и сроки действия. При необходимости ограничения по аудитории задайте `spring.security.oauth2.resourceserver.jwt.audiences`. Правила ниже доверяют ролям только из JWT такого издателя.

**Настройка SecurityWebFilterChain:**
```java
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
            .authorizeExchange(ex -> ex
                .pathMatchers("/public/**").permitAll()
                .pathMatchers("/admin/**").hasRole("ADMIN")
                .pathMatchers(HttpMethod.DELETE, "/users/**").hasRole("ADMIN")
                .anyExchange().authenticated()
            )
            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter()))
            )
            .csrf(ServerHttpSecurity.CsrfSpec::disable)
            .build();
    }

    private Converter<Jwt, Mono<AbstractAuthenticationToken>> jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter scopes = new JwtGrantedAuthoritiesConverter();
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            List<GrantedAuthority> authorities = new ArrayList<>(scopes.convert(jwt));
            List<String> roles = jwt.getClaimAsStringList("roles");
            if (roles != null && roles.contains("ADMIN")) {
                authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            }
            return authorities;
        });
        return new ReactiveJwtAuthenticationConverterAdapter(converter);
    }
}
```

**Извлечение SecurityContext в реактивной цепочке:**
```java
public Mono<String> getCurrentUsername() {
    return ReactiveSecurityContextHolder.getContext()
        .map(ctx -> ctx.getAuthentication().getName());
}

// Передача контекста через Reactor Context автоматически
@GetMapping("/profile")
public Mono<UserProfile> getProfile() {
    return ReactiveSecurityContextHolder.getContext()
        .map(SecurityContext::getAuthentication)
        .map(auth -> (JwtAuthenticationToken) auth)
        .flatMap(token -> userService.findById(token.getName()));
}
```

Пусть оба JWT валидны у этого издателя и содержат `scope=read`, а второй дополнительно содержит `roles=["ADMIN"]`. Из первого получаем `SCOPE_read`: `/profile` доступен, `/admin/**` отвечает `403`. Конвертер второго добавляет `ROLE_ADMIN`, поэтому он проходит проверку обоих маршрутов. Стандартный конвертер без этой настройки читает scopes и не добавит `ROLE_ADMIN` из `roles`.

`ReactorContextWebFilter` загружает сохранённый контекст через `ServerSecurityContextRepository`. После успешной аутентификации запроса `AuthenticationWebFilter` передаёт свежий `SecurityContext` дальше через Reactor Context. [Spring Security 6.5, реактивный JWT](https://docs.spring.io/spring-security/reference/6.5/reactive/oauth2/resource-server/jwt.html) · [AuthenticationWebFilter 6.5.11](https://github.com/spring-projects/spring-security/blob/6.5.11/web/src/main/java/org/springframework/security/web/server/authentication/AuthenticationWebFilter.java#L120).

**Отдельная схема с поиском пользователя.** `ReactiveUserDetailsService` можно использовать для аутентификации по имени и паролю. Он не участвует в приведённой JWT-цепочке.
```java
@Bean
public ReactiveUserDetailsService userDetailsService(UserRepository repo) {
    return username -> repo.findByUsername(username)
        .map(user -> User.withUsername(user.username())
            .password(user.passwordHash())
            .roles(user.roles().toArray(String[]::new))
            .build());
}
```

Отключение CSRF в примере предполагает, что клиент явно добавляет bearer-токен в `Authorization`, а браузер не прикладывает средства аутентификации автоматически. Для cookie и сессий оцените CSRF и настройте защиту.


---

## Q41. Чем R2DBC отличается от JDBC и как использовать ReactiveCrudRepository?

**R2DBC** (Reactive Relational Database Connectivity) — стандарт реактивного доступа к реляционным БД. В отличие от JDBC (блокирующий), R2DBC возвращает `Publisher` (`Mono`/`Flux`).

**Сравнение:**

| | JDBC | R2DBC |
|--|--|--|
| I/O модель | Блокирующий | Неблокирующий |
| Spring интеграция | Spring Data JPA | Spring Data R2DBC |
| Поддержка lazy loading | Через Hibernate | Нет JPA lazy loading. N+1 возможен при отдельных запросах |
| Поддержка join fetch | HQL/JPQL | Ручные запросы или `@Query` |
| Транзакции | `@Transactional` (синхронный) | `@Transactional` (реактивный) |

**Подключение (Spring Boot):**
```kotlin
// build.gradle.kts
implementation("org.springframework.boot:spring-boot-starter-data-r2dbc")
implementation("org.postgresql:r2dbc-postgresql")  // или другой драйвер
```

```yaml
# application.yml
spring:
  r2dbc:
    url: r2dbc:postgresql://localhost:5432/mydb
    username: user
    password: pass
```

**Сущность и репозиторий:**
```java
@Table("users")
public record User(@Id Long id, String username, String email) {}

public interface UserRepository extends ReactiveCrudRepository<User, Long> {

    Flux<User> findByEmail(String email);

    @Query("SELECT * FROM users WHERE username ILIKE :pattern")
    Flux<User> searchByUsername(String pattern);
}
```

**Использование в сервисе:**
```java
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public Mono<User> createUser(CreateUserRequest req) {
        return userRepository.save(new User(null, req.username(), req.email()));
    }

    public Flux<User> findAll() {
        return userRepository.findAll();
    }
}
```

**Ограничения R2DBC относительно JPA:**
- Нет lazy loading — связи нужно загружать явно
- Нет `@OneToMany`, `@ManyToOne` — joins через `@Query` или `DatabaseClient`
- Нет кеша первого/второго уровня

**Когда выбирать R2DBC:** когда весь стек реактивный (WebFlux + R2DBC + WebClient) и нужна максимальная масштабируемость без блокировок.

SPI R2DBC возвращает `Publisher`, а Spring Data предоставляет адаптированные API с `Mono` и `Flux`. [Spring Data R2DBC Repositories](https://docs.spring.io/spring-data/relational/reference/r2dbc/repositories.html).


---

## Q42. WebClient vs RestTemplate vs RestClient — когда что выбирать?

В Spring 6.1 появился **RestClient** — синхронный fluent API, похожий на WebClient по стилю, но без реактивности.

**Сравнение трёх клиентов:**

| | RestTemplate | WebClient | RestClient |
|--|--|--|--|
| API-стиль | Template methods | Fluent, реактивный | Fluent, синхронный |
| Модель I/O | Синхронный, блокирующий | Асинхронный, неблокирующий | Синхронный, блокирующий |
| Статус API | См. границы версий ниже | Активный | Активный с Spring 6.1 |
| Возвращаемый тип | `T` | `Mono<T>` / `Flux<T>` | `T` |
| Стек | Spring MVC / любой | WebFlux / любой | Spring MVC / любой |
| Тест-поддержка | `MockRestServiceServer` | `MockWebServer` | `MockRestServiceServer` |

**RestTemplate (legacy):**
```java
RestTemplate restTemplate = new RestTemplate();
User user = restTemplate.getForObject("https://api.example.com/users/{id}", User.class, 1L);
// Более ранний блокирующий API Framework 6.x
```

**WebClient (реактивный стек):**
```java
WebClient client = WebClient.builder().baseUrl("http://api.example.com").build();

Mono<User> user = client.get()
    .uri("/users/{id}", 1L)
    .retrieve()
    .bodyToMono(User.class);
```

**RestClient (Spring 6.1+, синхронный):**
```java
RestClient restClient = RestClient.builder()
    .baseUrl("http://api.example.com")
    .build();

User user = restClient.get()
    .uri("/users/{id}", 1L)
    .retrieve()
    .body(User.class);
```

**Рекомендации по выбору:**
- **WebFlux-приложение** → `WebClient`
- **Spring MVC, новый проект** → `RestClient` (Spring 6.1+)
- **Spring MVC, legacy** → мигрируйте с `RestTemplate` на `RestClient`
- `WebClient` позволяет потреблять SSE и другие потоки реактивно через `Flux`. Синхронные клиенты могут обрабатывать потоковое тело в блокирующем callback, пока ответ открыт. [Spring REST Clients](https://docs.spring.io/spring-framework/reference/6.2/integration/rest-clients.html).

Документация Framework 7.0 называет `RestTemplate` устаревшим и рекомендует миграцию. В Java-коде `@Deprecated(since = "7.1", forRemoval = true)` появился в Framework 7.1, удаление запланировано на 8.0. [Документация 7.0.0](https://github.com/spring-projects/spring-framework/blob/v7.0.0/framework-docs/modules/ROOT/pages/integration/rest-clients.adoc) · [RestTemplate 7.1.0](https://github.com/spring-projects/spring-framework/blob/v7.1.0/spring-web/src/main/java/org/springframework/web/client/RestTemplate.java#L98).

---

## Q43. Как тестировать WebFlux-приложения с WebTestClient и StepVerifier?

```text
GET /progress возвращает открытый SSE-поток. Нужно отдельно проверить
код и Content-Type HTTP-ответа, затем ID первого события и отмену чтения.
Другой тест проверяет сигналы Mono<User> из сервиса без HTTP.
Какие инструменты использовать в каждом месте?
```

Для интеграционного тестирования WebFlux используют **WebTestClient**, для unit-тестирования реактивных цепочек — **StepVerifier**.

**HTTP-тест на реальном порту.** Используется цепочка Q40. Тестовые контроллеры отвечают `200` на чтение существующего пользователя и `204` на разрешённое удаление. В тесте decoder заменён заглушкой, чтобы проверить HTTP-авторизацию без обращения к серверу ключей. Подпись токена этим тестом не проверяется.

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(UserControllerIntegrationTest.Tokens.class)
class UserControllerIntegrationTest {
    @Autowired WebTestClient client;

    @TestConfiguration(proxyBeanMethods = false)
    static class Tokens {
        @Bean
        ReactiveJwtDecoder testJwtDecoder() {
            return token -> switch (token) {
                case "reader" -> Mono.just(jwt(token, List.of()));
                case "admin" -> Mono.just(jwt(token, List.of("ADMIN")));
                default -> Mono.error(new BadJwtException("Unknown test token"));
            };
        }

        private static Jwt jwt(String token, List<String> roles) {
            return Jwt.withTokenValue(token).header("alg", "RS256")
                .subject(token).claim("scope", "read").claim("roles", roles)
                .issuedAt(Instant.now()).expiresAt(Instant.now().plusSeconds(60)).build();
        }
    }

    @Test
    void enforcesBearerAndRole() {
        client.get().uri("/users/1").exchange().expectStatus().isUnauthorized();
        client.get().uri("/users/1").headers(h -> h.setBearerAuth("reader"))
            .exchange().expectStatus().isOk()
            .expectBody().jsonPath("$.id").isEqualTo(1);
        client.delete().uri("/users/1").headers(h -> h.setBearerAuth("reader"))
            .exchange().expectStatus().isForbidden();
        client.delete().uri("/users/1").headers(h -> h.setBearerAuth("admin"))
            .exchange().expectStatus().isNoContent();
    }
}
```

В приложении с Boot-автоконфигурацией тестовый `ReactiveJwtDecoder` заменяет автоматически создаваемый decoder. `@WithMockUser` меняет контекст теста и не передаёт учётные данные через сеть. [Spring Security 6.5, тестирование WebFlux](https://docs.spring.io/spring-security/reference/6.5/reactive/test/web/index.html).

**Тест контроллера без сети и без фильтров приложения.** Здесь проверяем только контракт контроллера. Для теста Security можно привязать клиент к контексту приложения через `bindToApplicationContext` и подключить `springSecurity()`, затем использовать `mockJwt()` или `mockUser()` для соответствующей схемы.

```java
@Test
void shouldGetUser() {
    UserService service = mock(UserService.class);
    when(service.findById(1L))
        .thenReturn(Mono.just(new User(1L, "alice", "alice@example.com")));

    WebTestClient.bindToController(new UserController(service)).build()
        .get().uri("/users/1")
        .exchange().expectStatus().isOk()
        .expectBody().jsonPath("$.username").isEqualTo("alice");
}
```

**Отдельная HTTP-фикстура для открытого SSE.** Первый кадр содержит ID и данные типа `String`, после него источник остаётся открыт. Привязка к контроллеру проверяет HTTP-контракт через тестовый обмен Spring без сетевого соединения.

```java
import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class ProgressSseTest {
    @RestController
    static class ProgressController {
        @GetMapping(path = "/progress", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
        public Flux<ServerSentEvent<String>> progress() {
            var first = ServerSentEvent.builder("started").id("job-42:1").build();
            return Flux.concat(Mono.just(first), Mono.never());
        }
    }

    @Test
    void checksFirstEventAndCancels() {
        var client = WebTestClient.bindToController(new ProgressController()).build();
        var result = client.get().uri("/progress")
            .accept(MediaType.TEXT_EVENT_STREAM)
            .exchange()
            .expectStatus().isOk()
            .expectHeader().contentTypeCompatibleWith(MediaType.TEXT_EVENT_STREAM)
            .returnResult(new ParameterizedTypeReference<ServerSentEvent<String>>() {});

        StepVerifier.create(result.getResponseBody())
            .expectNextMatches(event -> "job-42:1".equals(event.id())
                && "started".equals(event.data()))
            .thenCancel()
            .verify(Duration.ofSeconds(2));
    }
}
```

Для проверки передайте тот же payload с ID `job-42:2`. HTTP-статус и тип содержимого останутся прежними, а проверка кадра упадёт. `thenCancel()` проверяет сценарий отмены чтения со стороны клиента. Отмену у источника можно проверить отдельно по `doOnCancel` с ограниченным ожиданием. Для проверки записи и flush кадров через сеть нужен клиент, привязанный к реальному HTTP-серверу.

**StepVerifier — unit-тесты реактивных цепочек:**
```java
class UserServiceTest {

    private final UserRepository userRepo = mock(UserRepository.class);
    private final UserService userService = new UserService(userRepo);

    @Test
    void shouldFindUser() {
        User expected = new User(1L, "alice", "alice@example.com");
        when(userRepo.findById(1L)).thenReturn(Mono.just(expected));

        StepVerifier.create(userService.findById(1L))
            .expectNext(expected)
            .verifyComplete();
    }

    @Test
    void shouldHandleNotFound() {
        when(userRepo.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(userService.findById(99L))
            .expectError(UserNotFoundException.class)
            .verify();
    }

    @Test
    void shouldTestWithVirtualTime() {
        // Тест с виртуальным временем для delay/interval
        StepVerifier.withVirtualTime(() -> Mono.delay(Duration.ofHours(1)))
            .thenAwait(Duration.ofHours(1))
            .expectNextCount(1)
            .verifyComplete();
    }
}
```

**Ключевые методы StepVerifier:**
- `expectNext(T)` — проверить следующий элемент
- `expectNextCount(n)` — проверить количество элементов
- `expectError(Class)` — ожидать ошибку определённого типа
- `verifyComplete()` — проверить завершение и запустить
- `withVirtualTime()` — тест с виртуальным временем (для `delay`, `interval`)

---

## See also

- [Spring Framework](spring-framework-interview.md) — IoC-контейнер, на котором стоит WebFlux
- [Spring MVC](spring-mvc-interview.md) — классический синхронный стек, альтернатива WebFlux
- [Spring Boot](spring-boot-interview.md) — автоконфигурация реактивного стека
- [Spring Security](spring-security-interview.md) — реактивная безопасность (SecurityWebFilterChain)
- [Spring Data JPA](spring-data-jpa-interview.md) — сравнение с R2DBC в реактивном стеке
- [Spring Cloud](spring-cloud-interview.md) — Gateway на WebFlux под капотом
- [Spring Boot Actuator](spring-boot-actuator-interview.md) — мониторинг реактивных приложений
- [Spring Batch](spring-batch-interview.md) — пакетная обработка vs. реактивные потоки
- [Микросервисы](../../architecture/microservices-interview.md) — реактивные паттерны в распределённых системах
- [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md) — потоки и модели конкурентности

- [Spring AOP](spring-aop-interview.md) — аспектно-ориентированное программирование
- [Шпаргалка: Spring WebFlux для Java](../../../frameworks/java-frameworks/spring/spring-webflux.md) — теория
- [Spring for GraphQL](spring-graphql-interview.md) — @QueryMapping, @MutationMapping, @SchemaMapping, DataLoader для N+1,…
