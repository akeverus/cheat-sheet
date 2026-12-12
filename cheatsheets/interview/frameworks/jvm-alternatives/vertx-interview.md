---
title: "Вопросы на собеседовании: Vert.x"
description: "Eclipse Vert.x для событийных JVM-приложений. Verticles, EventBus, async DB clients, multi-reactor pattern, polyglot, сравнение с Netty, Reactor, Akka"
tags:
  - interview
  - frameworks
  - vertx-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Vert.x"
  - "Vert.x interview"
  - "Vertx interview"
prerequisites:
  - "[[vertx-basics]]"
next: []
updated: "2026-12-12"
---
# Вопросы на собеседовании: `Vert.x`

Eclipse Vert.x объединяет библиотеки для асинхронных JVM-приложений. На примере HTTP-сервиса разберём, какой поток принимает запрос, кто ждёт ответа базы и как сообщить об ошибке запуска. Примеры ориентированы на Vert.x 5.2.4. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Eclipse Vert.x Official Site](https://vertx.io/)
- [Vert.x Documentation](https://vertx.io/docs/)
- [Vert.x GitHub](https://github.com/eclipse-vertx/vert.x)
- [Vert.x Tutorial — Baeldung](https://www.baeldung.com/vertx)
- [Reactive Programming with Vert.x — Baeldung](https://www.baeldung.com/java-vertx-reactive-programming)
- [Multi-Reactor Pattern](https://vertx.io/docs/vertx-core/java/#_reactor_and_multi_reactor)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Vert.x?](#q1--что-такое-vertx)
- [Q2. (!) Чем Vert.x отличается от Spring Boot/WebFlux?](#q2--чем-vertx-отличается-от-spring-bootwebflux)
- [Q3. (!) Что такое event-driven и non-blocking?](#q3--что-такое-event-driven-и-non-blocking)
- [Q4. (!) Что такое verticle?](#q4--что-такое-verticle)
- [Q5. Чем отличаются Standard, Worker и Multi-Threaded Worker verticles?](#q5-чем-отличаются-standard-worker-и-multi-threaded-worker-verticles)

**Архитектура**
- [Q6. (!) Как устроен multi-reactor pattern в Vert.x?](#q6--как-устроен-multi-reactor-pattern-в-vertx)
- [Q7. (!) Золотое правило: почему нельзя блокировать event loop?](#q7--золотое-правило-почему-нельзя-блокировать-event-loop)
- [Q8. (!) Зачем нужен executeBlocking и как он работает?](#q8--зачем-нужен-executeblocking-и-как-он-работает)

**Event Bus**
- [Q9. (!) Что такое Event Bus?](#q9--что-такое-event-bus)
- [Q10. Чем различаются publish, send и request в Event Bus?](#q10-чем-различаются-publish-send-и-request-в-event-bus)
- [Q11. Как передавать через Event Bus нестандартные типы (codecs)?](#q11-как-передавать-через-event-bus-нестандартные-типы-codecs)

**HTTP**
- [Q12. (!) Как создать HTTP-сервер в Vert.x?](#q12--как-создать-http-сервер-в-vertx)
- [Q13. (!) Как устроена маршрутизация через Vert.x Web?](#q13--как-устроена-маршрутизация-через-vertx-web)
- [Q14. Как Vert.x поддерживает WebSocket?](#q14-как-vertx-поддерживает-websocket)
- [Q15. Поддерживает ли Vert.x HTTP/2 и gRPC?](#q15-поддерживает-ли-vertx-http2-и-grpc)

**Database**
- [Q16. (!) Что такое async DB-клиенты в Vert.x?](#q16--что-такое-async-db-клиенты-в-vertx)
- [Q17. Как работают пул соединений и транзакции в Vert.x SQL Client?](#q17-как-работают-пул-соединений-и-транзакции-в-vertx-sql-client)

**Async patterns**
- [Q18. (!) Как устроены Future и Promise в Vert.x?](#q18--как-устроены-future-и-promise-в-vertx)
- [Q19. Как комбинировать Future в Vert.x?](#q19-как-комбинировать-future-в-vertx)
- [Q20. Как Vert.x интегрируется с RxJava, Mutiny и Kotlin coroutines?](#q20-как-vertx-интегрируется-с-rxjava-mutiny-и-kotlin-coroutines)

**Кластеризация и распределённость**
- [Q21. (!) Что такое clustering в Vert.x?](#q21--что-такое-clustering-в-vertx)
- [Q22. Что такое cluster manager и какие они бывают (Hazelcast, Infinispan, ZK)?](#q22-что-такое-cluster-manager-и-какие-они-бывают-hazelcast-infinispan-zk)
- [Q23. Как работает распределённый Event Bus?](#q23-как-работает-распределённый-event-bus)

**Тестирование**
- [Q24. (!) Как тестировать Vert.x с JUnit 5?](#q24--как-тестировать-vertx-с-junit-5)
- [Q25. Как тестировать verticles и асинхронный код (например, Event Bus)?](#q25-как-тестировать-verticles-и-асинхронный-код-например-event-bus)

**Сравнения**
- [Q26. (!) Чем Vert.x отличается от Netty?](#q26--чем-vertx-отличается-от-netty)
- [Q27. (!) Чем Vert.x отличается от Akka?](#q27--чем-vertx-отличается-от-akka)
- [Q28. Чем Vert.x отличается от Reactor Netty?](#q28-чем-vertx-отличается-от-reactor-netty)

**Production**
- [Q29. (!) Когда стоит выбирать Vert.x?](#q29--когда-стоит-выбирать-vertx)
- [Q30. (!) Какие у Vert.x минусы?](#q30--какие-у-vertx-минусы)
- [Q31. Где Vert.x используется в production?](#q31-где-vertx-используется-в-production)

## Q1. (!) Что такое Vert.x?

Vert.x Core предоставляет сетевой ввод-вывод, таймеры, event bus и модель выполнения обработчиков. Для HTTP-сервиса достаточно создать экземпляр `Vertx`, зарегистрировать обработчик и открыть порт. Маршрутизацию добавляет модуль Vert.x Web. Доступ к PostgreSQL через его сетевой протокол даёт отдельный SQL-клиент. Наличие JDBC-драйвера само по себе не превращает вызов JDBC в неблокирующий.

Verticle пригодится, когда компоненту нужен управляемый жизненный цикл. Простой клиент может использовать тот же toolkit без развёртывания verticle. Примеры ниже написаны на Java. Для Kotlin есть интеграция с корутинами. При выборе другого JVM-языка стоит проверить поддержку конкретного модуля и версии.

## Q2. (!) Чем Vert.x отличается от Spring Boot/WebFlux?

Spring Boot настраивает и запускает приложение. WebFlux отвечает за реактивный веб-слой Spring. В Vert.x обработчик можно привязать прямо к HTTP-серверу или зарегистрировать в Router. В WebFlux ту же задачу решают аннотированный контроллер или функциональный маршрут.

Например, для загрузки заказа по ID обработчик Vert.x получает `Future<Order>` от клиента и формирует ответ после завершения операции. В WebFlux контроллер может вернуть `Mono<Order>`, на который подпишется веб-слой. В обоих случаях синхронный JDBC-вызов на потоке event loop задержит соседние запросы. Для сравнения времени старта и памяти нужны одинаковые зависимости, JVM, лимиты контейнера и критерий готовности сервиса.

## Q3. (!) Что такое event-driven и non-blocking?

Событийная модель определяет, что запускает код. Например, приход HTTP-запроса вызывает зарегистрированный обработчик. Неблокирующий ввод-вывод определяет, чем занят поток во время ожидания. После отправки SQL-запроса асинхронный клиент возвращает управление, и event loop может принять следующий запрос. При получении результата клиент уведомит обработчик завершения.

Если внутри того же HTTP-обработчика вызвать синхронный JDBC-драйвер, вход по-прежнему событийный, но поток будет занят до возврата из драйвера. Оборачивание уже вычисленного результата в `Future.succeededFuture` эту задержку не устраняет. Число открытых соединений само по себе не показывает, сколько обработчиков одновременно требуют процессор.

## Q4. (!) Что такое verticle?

Verticle объединяет компонент и его жизненный цикл. В Vert.x 5 для нового компонента удобно наследовать `VerticleBase`. Метод `start()` возвращает Future, по которому Vert.x определяет исход запуска.

```java
class StatusServer extends VerticleBase {
    @Override
    public Future<?> start() {
        return vertx.createHttpServer()
                .requestHandler(request -> request.response().end("ready"))
                .listen(8080);
    }
}
```

Если привязка порта завершится ошибкой, Future развёртывания тоже завершится ошибкой. Если вернуть успешный Future сразу после вызова `listen`, вызывающая сторона может увидеть успешный запуск до готовности сервера. Vert.x также поддерживает прежний контракт `AbstractVerticle.start(Promise<Void>)`. [Руководство по миграции на Vert.x 5](https://vertx.io/docs/guides/vertx-5-migration-guide/)

Экземпляры verticle живут в обычной JVM. Для поля одного standard verticle достаточно последовательного доступа из его контекста. Если передать ссылку внешнему потоку или писать в общий static-кэш из нескольких экземпляров, потребуется отдельно обеспечить безопасность общего состояния.

## Q5. Чем отличаются Standard, Worker и Multi-Threaded Worker verticles?

Standard verticle выполняет свои обработчики на закреплённом event loop. Такой режим подходит для неблокирующего сетевого ввода-вывода. Worker verticle использует пул рабочих потоков. Vert.x вызывает обработчики одного экземпляра последовательно, при этом разные вызовы могут попасть на разные потоки. Поэтому хранить состояние экземпляра в ThreadLocal рискованно.

Например, для синхронного JDBC-драйвера можно развернуть worker с параметром `new DeploymentOptions().setThreadingModel(ThreadingModel.WORKER)`. Чтобы обслуживать независимые запросы параллельно, используют несколько экземпляров. Полезный параллелизм ограничен также числом соединений с базой. Последовательность вызовов обработчиков сама по себе не сериализует асинхронные операции, которые продолжаются после выхода из обработчика.

Multi-threaded worker встречается в старом коде Vert.x 3. В Vert.x 5 для Java 21+ доступна модель `ThreadingModel.VIRTUAL_THREAD`. Она позволяет ждать Vert.x Future в подходящем виртуальном потоке. На обычном event loop по-прежнему нужно вернуть управление и продолжить обработку после завершения Future. [Модели выполнения verticle](https://vertx.io/docs/vertx-core/java/#_verticle_types)

## Q6. (!) Как устроен multi-reactor pattern в Vert.x?

Один event loop последовательно вызывает обработчики готовых событий. Multi-reactor распределяет контексты между несколькими такими циклами. Экземпляр standard verticle остаётся на назначенном ему цикле. Увеличение пула само по себе не распараллелит обработчик этого экземпляра.

Например, у сервиса два цикла и три экземпляра standard verticle. Возможное размещение выглядит так:

```text
event loop A   HTTP-обработчики экземпляра 1, таймер экземпляра 3
event loop B   HTTP-обработчики экземпляра 2
```

Если обработчик первого экземпляра долго считает результат, третий позже получит событие таймера. Второй может продолжать работу. Потоки планирует ОС, отдельное ядро каждому циклу не резервируется. Число циклов настраивается через `VertxOptions.setEventLoopPoolSize`. По умолчанию Vert.x использует удвоенное число доступных процессоров.

## Q7. (!) Золотое правило: почему нельзя блокировать event loop?

Пока обработчик занимает поток, этот event loop не может начать следующий обработчик. Например, синхронный JDBC-запрос занимает 400 мс. Таймер, готовый через 10 мс после начала запроса, на том же цикле опоздает как минимум на оставшиеся 390 мс. Другой event loop может продолжать обрабатывать свои события.

Неблокирующий SQL-клиент отдаёт управление после запуска запроса. Обработчик результата выполнится позже. Для синхронной библиотеки вызов выносят в рабочий пул (Q8). Тяжёлый расчёт в обработчике тоже задерживает очередь, хотя поток вообще не ждёт ввода-вывода.

Blocked thread checker периодически проверяет длительность выполнения. Порог и интервал проверки настраиваются. Предупреждение со стеком помогает найти причину. Пример с 400 мс может заметно испортить задержку ответа и при этом ни разу не превысить настроенный порог.

## Q8. (!) Зачем нужен executeBlocking и как он работает?

`executeBlocking` принимает `Callable` и возвращает Vert.x Future. При вызове из standard verticle блокирующая часть идёт в worker pool, а обработчик завершения возвращается в исходный контекст. Например, в HTTP-обработчике имя отчёта можно считать заранее, а синхронное чтение поручить рабочему потоку:

```java
String id = request.getParam("id");
vertx.executeBlocking(() -> reportStore.readText(id), false)
        .onSuccess(text -> request.response().end(text))
        .onFailure(error -> request.response().setStatusCode(503).end());
```

Здесь предполагается, что чтения независимы, хранилище потокобезопасно, а ошибка чтения означает временную недоступность. По умолчанию вызовы из одного контекста выполняются последовательно. Параметр `false` разрешает им пересекаться. Если второй вызов зависит от результата первого, эту зависимость выражают через `compose`.

Когда все работники заняты, новая операция ждёт свободного потока. Для медленного внешнего сервиса задают тайм-аут в самой библиотеке и ограничивают число принятых задач. Для изоляции такой нагрузки от общего пула можно создать именованный `WorkerExecutor`. [Выполнение блокирующего кода](https://vertx.io/docs/vertx-core/java/#_running_blocking_code)

## Q9. (!) Что такое Event Bus?

Event Bus связывает отправителей и обработчики через строковый адрес. Для расчёта стоимости доставки обработчик регистрируют на `shipping.quote`. Вызывающий код знает адрес, формат запроса и ответа, но может не знать класс и число экземпляров обработчика. В обычном режиме обмен ограничен экземпляром Vert.x. В кластере адрес может вести на другой узел.

Шина доставляет сообщения в режиме best effort. Если подписчик был отключён во время публикации, последующая регистрация не воспроизводит прошлое событие. Для подсказки «обнови кэш» этого может быть достаточно при наличии TTL. Если заказ должен обязательно попасть в обработку после сбоя, нужны сохраняемый журнал или очередь и протокол подтверждений. [Гарантии Event Bus](https://vertx.io/docs/vertx-core/java/#_best_effort_delivery)

## Q10. Чем различаются publish, send и request в Event Bus?

Пусть на адресе зарегистрированы три обработчика. `publish` направляет событие каждому из них, поэтому подходит для уведомления активных подписчиков. `send` выбирает одного для обработки команды. Если отправителю нужен результат, `request` также выбирает одного и возвращает Future ответа.

```java
EventBus bus = vertx.eventBus();
bus.<Integer>consumer("price.double", msg -> msg.reply(2 * msg.body()));
Future<Integer> total = bus.<Integer>request("price.double", 21)
        .map(Message::body);
```

После регистрации обработчика успешный результат в этом примере равен 42. Если подходящих обработчиков нет, запрос может завершиться ошибкой `NO_HANDLERS`. Если обработчик получил команду и не успел ответить, возможен `TIMEOUT`. Для команды с записью тайм-аут оставляет исход неопределённым. При повторе используют тот же ключ операции и проверяют его в рамках транзакции записи.

## Q11. Как передавать через Event Bus нестандартные типы (codecs)?

Для сообщения с полями проще сначала рассмотреть встроенный `JsonObject`. Например, отправитель и получатель договариваются о числовом поле `customerId`. Если нужен типизированный объект, регистрируют `MessageCodec`. Для типа `record CustomerId(long value) {}` можно выбрать фиксированный двоичный формат:

```java
class CustomerIdCodec implements MessageCodec<CustomerId, CustomerId> {
    public void encodeToWire(Buffer out, CustomerId id) {
        out.appendLong(id.value());
    }

    public CustomerId decodeFromWire(int pos, Buffer in) {
        return new CustomerId(in.getLong(pos));
    }

    public CustomerId transform(CustomerId id) { return id; }
    public String name() { return "customer-id-v1"; }
    public byte systemCodecID() { return -1; }
}
```

Регистрация через `bus.registerDefaultCodec(CustomerId.class, new CustomerIdCodec())` связывает тип тела с кодеком. При локальной доставке вызывается `transform`. Возврат того же экземпляра здесь безопасен, поскольку поле примитивное и неизменно. Объект со списком, который отправитель продолжает менять, потребует копии вложенного списка либо неизменяемого представления данных.

Для межузловой доставки нужен совместимый кодек на обоих концах. Декодер читает с переданной позиции `pos`, поэтому работает и при ненулевом смещении в буфере. Локальный тест проходит через `transform` и не проверяет этот случай. Для проверки формата можно дописать ID в буфер с префиксом и прочитать его с позиции сразу за префиксом. [Контракт MessageCodec](https://vertx.io/docs/apidocs/io/vertx/core/eventbus/MessageCodec.html)

## Q12. (!) Как создать HTTP-сервер в Vert.x?

У HTTP-сервера есть два разных момента готовности. Вызов `requestHandler` задаёт поведение для входящего запроса. Успех Future от `listen` означает, что сервер открыл порт. Это удобно использовать в тесте, где операционная система выбирает свободный порт:

```java
Future<HttpServer> started = vertx.createHttpServer()
        .requestHandler(req -> req.response()
                .putHeader("content-type", "text/plain; charset=utf-8")
                .end("готов"))
        .listen(0, "127.0.0.1");
```

В тесте получают номер через `started` после успешного завершения и вызывают `actualPort()` у сервера. Для запуска внутри verticle этот же Future можно вернуть из `start()` (Q4). Если приложение должно принимать запросы на конкретном порту и тот уже занят другим процессом, ошибка открытия попадёт вызывающему коду.

## Q13. (!) Как устроена маршрутизация через Vert.x Web?

Vert.x Core даёт обработчику путь и метод запроса. Модуль Vert.x Web добавляет Router, который сам сопоставляет метод и шаблон пути, извлекает параметры и передаёт запрос по цепочке. Например, для `GET /users/42` обработчик ниже получает строку `42`:

```java
Router router = Router.router(vertx);
router.get("/users/:id").handler(ctx ->
        ctx.response().end(ctx.pathParam("id")));
router.post("/length")
        .handler(BodyHandler.create().setBodyLimit(8192))
        .handler(ctx -> ctx.response().end(
                Integer.toString(ctx.body().buffer().length())));
```

Router передают в `requestHandler(router)`. В примере POST возвращает число байт тела. BodyHandler должен сработать до чтения тела и ограничивает его размер 8192 байтами. Для раздачи файлов есть StaticHandler. По умолчанию маршруты проверяются в порядке регистрации. Если собственный промежуточный обработчик лишь добавил атрибут в контекст, он вызывает `ctx.next()`. Иначе цепочка на нём остановится и ответ придётся завершить ему самому. [Vert.x Web](https://vertx.io/docs/vertx-web/java/)

## Q14. Как Vert.x поддерживает WebSocket?

После успешного согласования протокола HTTP-сервер передаёт соединение в `webSocketHandler`. Затем обе стороны могут отправлять сообщения независимо. Обработчик полного текстового сообщения удобен для эхо-сервиса, поскольку одно сообщение может состоять из нескольких кадров:

```java
HttpServer server = vertx.createHttpServer();
server.webSocketHandler(socket ->
        socket.textMessageHandler(text -> socket.writeTextMessage(text)));
```

Сервер начинает принимать соединения после `listen`. Для проверки доступа до открытия соединения предусмотрен `webSocketHandshakeHandler`: по результату проверки он принимает или отклоняет handshake. Через `closeHandler` удобно удалить соединение из списка подписчиков при отключении клиента.

Если браузеру нужны запасные транспорты, у Vert.x Web есть SockJS. Мост SockJS к Event Bus решает отдельную задачу: он разрешает обмен с адресами шины по заданным правилам. Для обычного WebSocket эхо-сервиса мост не требуется. [WebSocket в Vert.x Core](https://vertx.io/docs/vertx-core/java/#_websockets)

## Q15. Поддерживает ли Vert.x HTTP/2 и gRPC?

Vert.x HTTP-сервер поддерживает HTTP/2. При TLS клиент и сервер могут согласовать `h2` через ALPN. Если перед сервисом стоит прокси, клиентское соединение и соединение от прокси до приложения могут использовать разные версии HTTP. Версию на входе приложения показывает `req.version()`.

gRPC задаёт контракт поверх транспорта. Например, для метода `GetPrice` контракт описывает тип запроса, сообщения ответа и статус RPC. Возврат произвольного JSON через HTTP/2 не реализует этот контракт. В Vert.x 5 для серверной части используют модуль `vertx-grpc-server`: регистрируют обработчик RPC в `GrpcServer` и передают этот сервер в `requestHandler` HTTP-сервера. Для типизированного сервиса код генерируют из файла `.proto`. Проверить всю цепочку можно вызовом конкретного метода через клиентский stub и проверкой ответа и статуса RPC. [Vert.x gRPC](https://vertx.io/docs/vertx-grpc/java/)

## Q16. (!) Что такое async DB-клиенты в Vert.x?

Реактивный клиент PostgreSQL работает по сетевому протоколу базы. Пока сервер БД выполняет SQL, event loop может обслуживать другие события. Внешне похожий Future может возвращать и адаптер над JDBC. В таком случае на время синхронного вызова занят работник пула. Выбор драйвера влияет на то, какой ресурс закончится под нагрузкой.

В Vert.x 5 пул PostgreSQL создают через builder. В примере `connectOptions` содержит параметры подключения, а запрос получает идентификатор отдельным параметром:

```java
Pool pool = PgBuilder.pool()
        .using(vertx)
        .connectingTo(connectOptions)
        .with(new PoolOptions().setMaxSize(5))
        .build();
Future<RowSet<Row>> result = pool
        .preparedQuery("SELECT name FROM customers WHERE id = $1")
        .execute(Tuple.of(42));
```

Если пользователь с таким ID отсутствует, SELECT успешно вернёт пустой набор. Ошибка соединения завершит Future с ошибкой. При выборе модулей различайте семейство SQL-клиентов и клиенты для других хранилищ: Redis и MongoDB имеют собственные команды и API. [Клиент PostgreSQL](https://vertx.io/docs/vertx-pg-client/java/)

## Q17. Как работают пул соединений и транзакции в Vert.x SQL Client?

Пул выдаёт соединение на время операции и затем использует его повторно. Два независимых запроса через `pool` могут получить разные соединения. Для атомарной записи заказа и строки аудита `withTransaction` выдаёт один клиент на всю транзакцию:

```java
Future<Void> saved = pool.withTransaction(tx ->
        tx.preparedQuery("INSERT INTO orders(id) VALUES ($1)")
                .execute(Tuple.of(orderId))
                .compose(rows -> tx.preparedQuery(
                        "INSERT INTO order_audit(order_id) VALUES ($1)")
                        .execute(Tuple.of(orderId)))
                .mapEmpty());
```

Если запись аудита нарушит ограничение таблицы, ошибка дойдёт до Future из лямбды, и клиент инициирует rollback. Если обе записи успешны, клиент инициирует commit. Прикладной код сообщает об успехе после завершения внешнего `saved`. Запуск второго запроса через `pool` вместо `tx` выводит его из этой транзакции. При пуле размером в одно соединение такой запрос может ждать именно то соединение, которое уже удерживает первая операция. [Транзакции Vert.x SQL Client](https://vertx.io/docs/vertx-pg-client/java/#_simplified_transaction_api)

## Q18. (!) Как устроены Future и Promise в Vert.x?

Операция завершается один раз. Через `Promise<T>` производитель записывает результат или ошибку. Через `Future<T>` вызывающий код получает результат и связывает его со следующим шагом. Например, адаптер к таймеру отдаёт вызывающему только Future.

```java
Future<Void> delay(Vertx vertx, long millis) {
    Promise<Void> done = Promise.promise();
    vertx.setTimer(millis, id -> done.complete());
    return done.future();
}
```

Если завершить обещание могут два события, например ответ и тайм-аут, `tryComplete` и `tryFail` возвращают признак того, какое событие победило. Сам тайм-аут не отменяет внешнюю операцию. При адаптации библиотечного `CompletionStage` из обработчика verticle передайте его контекст в `Future.fromCompletionStage(stage, context)`, если продолжение обращается к состоянию verticle. Перегрузка без контекста может вызвать продолжение в потоке, завершившем stage. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q19. Как комбинировать Future в Vert.x?

Если второму запросу нужен результат первого, используйте `compose`. Если результат уже можно вычислить синхронно, используйте `map`. Здесь метод возвращает Future отправки письма, а ошибка поиска пользователя или заказов прерывает цепочку до отправки.

```java
return users.find(id).compose(user ->
    orders.findByUser(user.id()).compose(items ->
        mail.sendSummary(user.email(), items)));
```

Чтобы независимо получить профиль и настройки, вызовите оба клиента и передайте полученные Future в `Future.all(profile, settings)`. Операции запускают клиенты. Агрегат завершается успешно после обоих результатов или с ошибкой при первом сбое. Второй запрос при этом может продолжаться. Если надо дождаться исхода каждого запроса даже при сбое, используйте `Future.join`.

Через `recover` можно вернуть другой Future после ошибки. Например, при недоступности сервиса оформления допустима тема по умолчанию. Подмена любой ошибки пустым списком заказов показала бы пользователю ложную историю покупок. [Vert.x Future](https://vertx.io/docs/apidocs/io/vertx/core/Future.html)

## Q20. Как Vert.x интегрируется с RxJava, Mutiny и Kotlin coroutines?

Один ответ HTTP удобно представить как Future, RxJava `Single` или Mutiny `Uni`. Для потока элементов с управлением спросом подходят `Flowable` и `Multi`. При использовании сгенерированных RxJava 3 и Mutiny API учитывайте момент подписки. Метод, возвращающий ленивую операцию, позволяет сначала собрать цепочку, а затем запустить её подпиской. Mutiny-привязки поддерживает SmallRye. [Vert.x RxJava 3](https://vertx.io/docs/vertx-rx/java3/) и [SmallRye Mutiny Vert.x Bindings](https://smallrye.io/smallrye-mutiny-vertx-bindings/latest/)

В Kotlin расширение `coAwait()` приостанавливает корутину до завершения Future и выбрасывает исключение при ошибке. Например, запуск verticle завершается после привязки порта. Другие обработчики могут работать, пока корутина ждёт.

```kotlin
class HealthServer : CoroutineVerticle() {
    override suspend fun start() {
        vertx.createHttpServer()
            .requestHandler { it.response().end("ok") }
            .listen(8080)
            .coAwait()
    }
}
```

Обычный синхронный вызов JDBC внутри suspend-функции по-прежнему занимает поток. Для него нужен выделенный исполнитель или замена на асинхронный драйвер. [Vert.x Kotlin coroutines](https://vertx.io/docs/vertx-lang-kotlin-coroutines/kotlin/)

## Q21. (!) Что такое clustering в Vert.x?

Кластер позволяет экземплярам Vert.x находить обработчики Event Bus на других узлах. Например, HTTP-шлюз в одной JVM вызывает `request("price.lookup", sku)`, а зарегистрированный обработчик в другой JVM отвечает ценой. Участники должны видеть друг друга через механизм обнаружения и иметь сетевой доступ к объявленным адресам Event Bus.

```java
Future<Vertx> node = Vertx.builder()
    .withClusterManager(new HazelcastClusterManager())
    .buildClustered();
```

Успешное завершение Future означает, что экземпляр запущен в кластере. У готовности обработчика отдельный срок жизни. Если сервис цен ещё не подписался на адрес, запрос может завершиться ошибкой отсутствия обработчиков. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q22. Что такое cluster manager и какие они бывают (Hazelcast, Infinispan, ZK)?

Cluster manager отслеживает состав кластера, распространяет сведения о подписках и предоставляет распределённые структуры данных. Когда узел узнаёт адрес получателя, байты сообщения передаёт транспорт Event Bus. Поэтому исправное обнаружение узлов ещё не доказывает, что TCP-соединение между ними доступно. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

Для примера в Q21 понадобится зависимость `io.vertx:vertx-hazelcast` и настройки обнаружения Hazelcast для среды запуска. В документации Vert.x 5 также перечислены Infinispan и Apache Ignite. ZooKeeper встречается в материалах Vert.x 4. При переносе такой конфигурации нужно отдельно установить, поддерживает ли конкретный модуль выбранную версию Vert.x. [Hazelcast](https://vertx.io/docs/vertx-hazelcast/java/), [Infinispan](https://vertx.io/docs/vertx-infinispan/java/) и [ZooKeeper для Vert.x 4](https://vertx.io/docs/4.5.22/vertx-zookeeper/java/)

## Q23. Как работает распределённый Event Bus?

При отправке на удалённый адрес Event Bus выбирает получателя по известным подпискам. Одно сообщение `send` адресуется одному обработчику, `publish` рассылает его подписчикам. Для пользовательского типа отправитель кодирует тело, а получатель декодирует его. При постепенном обновлении версий приложения обе стороны должны понимать формат друг друга. См. Q11.

Предположим, узел зарезервировал товар и упал до отправки ответа. Отправитель увидит тайм-аут и не сможет по нему определить исход бронирования. Безопасный повтор требует устойчивого идентификатора команды и атомарного сохранения результата вместе с изменением остатка. Если команда должна пережить отключение получателя, потребуется устойчивое хранение до обработки и протокол подтверждения. Сам Event Bus доставляет сообщения по принципу best effort. [Vert.x Event Bus](https://vertx.io/docs/vertx-core/java/#event_bus)

## Q24. (!) Как тестировать Vert.x с JUnit 5?

JUnit должен получить и результат проверки, и ошибку любого асинхронного шага. Расширение `VertxExtension` предоставляет тесту экземпляр Vert.x и ждёт завершения `VertxTestContext`. Например, тест поднимает сервер на свободном порту и проверяет статус ответа по сети.

```java
@ExtendWith(VertxExtension.class)
class HealthTest {
    @Test
    void respondsWithNoContent(Vertx vertx, VertxTestContext ctx) {
        var client = vertx.createHttpClient();
        vertx.createHttpServer()
            .requestHandler(req -> req.response().setStatusCode(204).end())
            .listen(0, "127.0.0.1")
            .compose(server -> client.request(HttpMethod.GET, server.actualPort(),
                "127.0.0.1", "/health"))
            .compose(req -> req.send())
            .onComplete(ctx.succeeding(response -> ctx.verify(() -> {
                assertEquals(204, response.statusCode());
                ctx.completeNow();
            })));
    }
}
```

Ошибка привязки порта или отправки запроса доходит до `succeeding` и проваливает тест. Ошибку сравнения перехватывает `verify`. Тест сигнализирует об успехе только после сравнения. [Vert.x JUnit 5](https://vertx.io/docs/vertx-junit5/java/)

## Q25. Как тестировать verticles и асинхронный код (например, Event Bus)?

Если verticle обслуживает Event Bus, тесту полезно проверять его контракт через тот же адрес. Допустим, `PriceVerticle` в методе запуска регистрирует consumer и связывает готовность с `consumer.completion()`. Для артикула `P-7` тестовая цена равна 125. Тогда всю проверку можно выразить одной цепочкой внутри класса с `VertxExtension`.

```java
@Test
void returnsPrice(Vertx vertx, VertxTestContext ctx) {
    vertx.deployVerticle(new PriceVerticle())
        .compose(id -> vertx.eventBus().<Integer>request("price.lookup", "P-7"))
        .onComplete(ctx.succeeding(reply -> ctx.verify(() -> {
            assertEquals(Integer.valueOf(125), reply.body());
            ctx.completeNow();
        })));
}
```

Если обработчик только зарегистрировался, а ответа ещё нет, проверка продолжает ждать. Если verticle отвечает неверной ценой, тест показывает ошибку сравнения. Для нескольких независимых сигналов, например двух получателей публикации, можно создать по checkpoint на получателя и отмечать каждый после проверки тела сообщения. [Vert.x JUnit 5](https://vertx.io/docs/vertx-junit5/java/)

## Q26. (!) Чем Vert.x отличается от Netty?

В Netty соединение представлено каналом. Цепочка обработчиков канала разбирает входные данные и кодирует исходящие. Например, для протокола с длиной в заголовке нужен декодер, который дождётся полного кадра: одна операция чтения TCP может вернуть только часть сообщения. Netty даёт прямой доступ к этой цепочке и буферам. [Руководство Netty](https://netty.io/wiki/user-guide-for-4.x.html)

Vert.x использует Netty для сетевого ввода-вывода и предлагает прикладные API. Для маршрута с JSON-ответом обычно достаточно Router и HTTP-сервера. Если проекту нужен собственный TCP-протокол, разработчик может использовать NetServer или работать напрямую с Netty, когда требуется управлять отдельными этапами pipeline. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q27. (!) Чем Vert.x отличается от Akka?

Актор Akka обрабатывает сообщения своего протокола по одному и может менять своё поведение после каждого сообщения. Отправитель обращается к нему по ссылке `ActorRef`. Например, для корзины удобно выражать изменения командами одному актору, когда важны идентичность корзины, изоляция её состояния и стратегия восстановления после сбоя. Долговечное состояние требует отдельного механизма сохранения. [Akka Actors](https://doc.akka.io/libraries/akka-core/current/typed/actors.html)

В Vert.x единицей развёртывания служит verticle. Его могут активировать запрос HTTP, таймер или сообщение Event Bus. Адрес шины обозначает подписку: при нескольких обработчиках `send` выбирает одного. Если сообщения одной корзины должны всегда менять одно состояние, привязку ключа к владельцу и восстановление состояния придётся спроектировать. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q28. Чем Vert.x отличается от Reactor Netty?

Reactor Netty предоставляет сетевые клиенты и серверы с API Reactor. Для HTTP-клиента легко связать отправку запроса, чтение ответа и обработку ошибки в одной цепочке Mono или Flux. Такой контракт естественен для приложения на Spring WebFlux. Сам Reactor Netty также работает самостоятельно и поддерживает TCP. [Reactor Netty HTTP Client](https://projectreactor.io/docs/netty/release/reference/http-client.html) и [TCP Server](https://projectreactor.io/docs/netty/release/reference/tcp-server.html)

Vert.x включает сетевые API, развёртывание verticles и Event Bus. Для службы, в которой TCP-шлюз передаёт команды нескольким обработчикам внутри процесса, эти компоненты можно использовать вместе. Выбор зависит от нужных контрактов. Для сравнения задержек обе реализации надо измерять при одинаковой нагрузке, размерах ответов и лимитах соединений. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q29. (!) Когда стоит выбирать Vert.x?

Vert.x подходит шлюзу, который держит много открытых соединений и большую часть времени ждёт ответов внешних сервисов. Пока один запрос ждёт сеть, event loop может принимать другие события. Проверять выбор стоит под ожидаемым профилем нагрузки: сколько соединений активно, как долго живёт запрос, сколько запросов допускает downstream и что происходит при его замедлении.

Например, у сервиса с 20 подключениями к БД рост числа HTTP-клиентов сам по себе не увеличит число одновременно исполняемых запросов к БД. Здесь нужны ограничение очереди, тайм-аут ожидания и определённый ответ при перегрузке. Если время уходит на вычисление в каждом обработчике, сначала оценивают ресурсы для вычислений. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q30. (!) Какие у Vert.x минусы?

Основная эксплуатационная трудность возникает, когда один обработчик занимает event loop дольше расчётного времени. Например, синхронный экспорт отчёта может задержать таймеры и ответы соседних запросов на том же потоке. Если перенести экспорт в worker pool, очередь может накопиться уже там. Нужно измерять и время ожидания задачи, и время её выполнения.

Другая трудность связана с границами асинхронных операций. Лог о принятом запросе сам по себе ничего не говорит об исходе записи в БД. Возвращайте Future всей операции, назначайте срок ожидания и передавайте идентификатор запроса через границы сервисов. При выборе модулей отдельно определите владельцев пулов и порядок их закрытия при остановке. [Vert.x Core](https://vertx.io/docs/vertx-core/java/)

## Q31. Где Vert.x используется в production?

Команда HCL Domino описала, как применяет Vert.x в Domino REST API. Маршрутизатор читает спецификации OpenAPI, а идентификатор операции определяет обработчик Event Bus. Вызовы нативного Domino API требуют привязки к потокам, поэтому команда отдельно организовала выполнение блокирующей части. Это пример интеграции событийного HTTP-сервера с существующим ядром продукта. [Разбор команды Domino REST API](https://vertx.io/blog/drapi-a-vert-x-success-story/)

Vert.x также входит в другие проекты. В Quarkus приложение может получить управляемый экземпляр Vert.x и работать с HTTP-маршрутами или Event Bus. Hibernate Reactive использует реактивные SQL-клиенты Vert.x для обращения к реляционным БД. [Руководство Quarkus](https://quarkus.io/guides/vertx/) и [Hibernate Reactive](https://hibernate.org/reactive/)

## See also

- [Ktor](ktor-interview.md). другой lightweight JVM toolkit
- [Quarkus](quarkus-interview.md). построен на Vert.x
- [Micronaut](micronaut-interview.md). compile-time альтернатива
- [Spring WebFlux](../spring/spring-webflux-interview.md). реактивный аналог
- [Spring Boot](../spring/spring-boot-interview.md). традиционный конкурент
- [Project Reactor](../../reactive/project-reactor-interview.md). другая reactive lib
- [RxJava](../../reactive/rxjava-interview.md). bridge для Vert.x
- [Kotlin Coroutines](../../programming-languages/kotlin/kotlin-coroutines-interview.md). bridge для Vert.x
- [Микросервисы](../../architecture/microservices-interview.md). основное применение
- [Event-driven паттерны](../../architecture/event-driven-patterns-interview.md). фундамент Vert.x
- [Apache Kafka](../../messaging/kafka-interview.md). vs Event Bus для distributed messaging
- [Hibernate](../../databases/hibernate-interview.md). vs Hibernate Reactive (на Vert.x)
- [Сетевые протоколы](../../architecture/networking-interview.md). Netty under the hood

- [Micronaut](micronaut-interview.md)
- [Quarkus](quarkus-interview.md)
- [Spring AOP](../spring/spring-aop-interview.md)
- [Spring Batch](../spring/spring-batch-interview.md)
- [Spring Boot Actuator](../spring/spring-boot-actuator-interview.md)
