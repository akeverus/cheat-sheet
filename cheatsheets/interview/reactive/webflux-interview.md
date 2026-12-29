---
title: "Вопросы на собеседовании: Реактивный веб (WebFlux)"
description: "Spring WebFlux: реактивный веб, RouterFunction, WebClient, Server-Sent Events, реактивная безопасность, обработка ошибок"
tags:
  - interview
  - reactive
  - spring-webflux-interview
  - webflux
  - spring
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring WebFlux"
  - "Spring WebFlux interview"
  - "Spring WebFlux собеседование"
prerequisites: []
next: []
updated: "2026-12-15"
---
# Вопросы на собеседовании: Реактивный веб (WebFlux)

Разберём обработку HTTP-запросов в Spring Framework 7.1 и Spring Boot 4.2. Примеры показывают маршрутизацию, работу клиента, потоковую передачу, авторизацию и границы блокирующего кода.

## Полезные ссылки

### Официальная документация

- [Модель WebFlux и кодеки](https://docs.spring.io/spring-framework/reference/web/webflux/reactive-spring.html)
- [Функциональные маршруты](https://docs.spring.io/spring-framework/reference/web/webflux-functional.html)
- [Обработка исключений](https://docs.spring.io/spring-framework/reference/web/webflux/controller/ann-exceptions.html)
- [WebClient](https://docs.spring.io/spring-framework/reference/web/webflux-webclient.html)
- [HTTP-клиенты Spring](https://docs.spring.io/spring-framework/reference/integration/rest-clients.html)
- [Таймауты Reactor Netty](https://projectreactor.io/docs/netty/release/api/reactor/netty/http/client/HttpClient.html)
- [Требования Spring Boot](https://docs.spring.io/spring-boot/system-requirements.html)
- [Переход на Boot 4](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Migration-Guide)
- [Настройки Spring Boot](https://docs.spring.io/spring-boot/appendix/application-properties/index.html)
- [Spring Security для WebFlux](https://docs.spring.io/spring-security/reference/reactive/configuration/webflux.html)
- [Защита методов](https://docs.spring.io/spring-security/reference/reactive/authorization/method.html)
- [Стандарт SSE](https://html.spec.whatwg.org/multipage/server-sent-events.html)
- [Блокирующие вызовы в Reactor](https://projectreactor.io/docs/core/release/reference/faq.html)

### Статьи Baeldung

- [Introduction to Spring WebFlux](https://www.baeldung.com/spring-webflux) – введение
- [Spring WebFlux Filters](https://www.baeldung.com/spring-webflux-filters) – фильтры
- [Spring Security 5 for Reactive Applications](https://www.baeldung.com/spring-security-5-reactive) – безопасность
- [Spring WebFlux and SSE](https://www.baeldung.com/spring-server-sent-events) – `Server-Sent Events`
- [Guide to WebClient](https://www.baeldung.com/spring-5-webclient) – работа с `WebClient`

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Spring WebFlux**
- [Q1. Чем Spring WebFlux отличается от Spring MVC?](#q1-чем-spring-webflux-отличается-от-spring-mvc)
- [Q2. Когда использовать WebFlux, а когда MVC?](#q2-когда-использовать-webflux-а-когда-mvc)
- [Q3. Что такое событийный цикл (event loop) в WebFlux?](#q3-что-такое-событийный-цикл-event-loop-в-webflux)
- [Q4. Какие серверы поддерживает Spring WebFlux?](#q4-какие-серверы-поддерживает-spring-webflux)

**Аннотационная модель**
- [Q5. Как работают @RestController и @RequestMapping в WebFlux?](#q5-как-работают-restcontroller-и-requestmapping-в-webflux)
- [Q6. Что такое @RequestBody и @ResponseBody в реактивном контексте?](#q6-что-такое-requestbody-и-responsebody-в-реактивном-контексте)

**Функциональный роутинг**
- [Q7. Что такое RouterFunction и HandlerFunction?](#q7-что-такое-routerfunction-и-handlerfunction)
- [Q8. Как составить сложный роутер из нескольких маршрутов?](#q8-как-составить-сложный-роутер-из-нескольких-маршрутов)
- [Q9. Чем ServerRequest/ServerResponse отличаются от HttpServletRequest?](#q9-чем-serverrequestserverresponse-отличаются-от-httpservletrequest)
- [Q10. Как добавить WebFilter к функциональному роутеру?](#q10-как-добавить-webfilter-к-функциональному-роутеру)

**WebClient**
- [Q11. Что такое WebClient и чем он лучше RestTemplate?](#q11-что-такое-webclient-и-чем-он-лучше-resttemplate)
- [Q12. Как настроить таймауты в WebClient?](#q12-как-настроить-таймауты-в-webclient)
- [Q13. Как реализовать повторные попытки (retry) в WebClient?](#q13-как-реализовать-повторные-попытки-retry-в-webclient)
- [Q14. Как стримить большой ответ через WebClient?](#q14-как-стримить-большой-ответ-через-webclient)
- [Q15. Как добавить ExchangeFilterFunction для логирования?](#q15-как-добавить-exchangefilterfunction-для-логирования)

**Server-Sent Events**
- [Q16. Что такое Server-Sent Events и как их реализовать в WebFlux?](#q16-что-такое-server-sent-events-и-как-их-реализовать-в-webflux)
- [Q17. Чем SSE отличается от WebSocket?](#q17-чем-sse-отличается-от-websocket)

**Обработка ошибок**
- [Q18. Как обрабатывать ошибки в WebFlux-контроллерах?](#q18-как-обрабатывать-ошибки-в-webflux-контроллерах)
- [Q19. Что такое WebExceptionHandler?](#q19-что-такое-webexceptionhandler)
- [Q20. Как вернуть кастомный HTTP-статус при ошибке?](#q20-как-вернуть-кастомный-http-статус-при-ошибке)
- [Q21. Как работает onErrorResume/onErrorReturn?](#q21-как-работает-onerrorresumeonerrorreturn)

**Реактивная безопасность**
- [Q22. Как настроить Spring Security для WebFlux?](#q22-как-настроить-spring-security-для-webflux)
- [Q23. Что такое ReactiveUserDetailsService?](#q23-что-такое-reactiveuserdetailsservice)
- [Q24. Как получить текущего пользователя в реактивном контексте?](#q24-как-получить-текущего-пользователя-в-реактивном-контексте)
- [Q25. Как применять @PreAuthorize в WebFlux?](#q25-как-применять-preauthorize-в-webflux)

**Конфигурация и производительность**
- [Q26. Как настроить codec для больших тел запросов?](#q26-как-настроить-codec-для-больших-тел-запросов)
- [Q27. Зачем избегать блокирующих операций в event loop?](#q27-зачем-избегать-блокирующих-операций-в-event-loop)
- [Q28. Как выполнить блокирующий вызов безопасно в WebFlux?](#q28-как-выполнить-блокирующий-вызов-безопасно-в-webflux)

---

## Q1. Чем Spring WebFlux отличается от Spring MVC?

Spring MVC работает поверх Servlet API. В обычном синхронном обработчике вызов JDBC занимает поток до получения результата. MVC поддерживает и асинхронные контроллеры, включая ряд реактивных возвращаемых типов. Вывод в Servlet MVC при этом использует другую модель записи.

WebFlux из Spring Framework 5 и новее строит обработку поверх неблокирующего `HttpHandler` и Reactive Streams. В типичной конфигурации Reactor Netty небольшая группа циклов событий обслуживает много соединений. При ожидании неблокирующего HTTP-запроса поток может выполнить другую работу.

```java
@GetMapping("/users/{id}")
Mono<User> find(@PathVariable("id") long id) {
    return service.findById(id);
}
```

Одна сигнатура не позволяет определить стек и характер работы внутри сервиса. Проверьте конфигурацию приложения, драйвер и место выполнения вызова. Наличие `Mono` не превращает ожидание JDBC в асинхронное чтение.

## Q2. Когда использовать WebFlux, а когда MVC?

Для шлюза, который держит много одновременных соединений и ждёт несколько внешних API, рассмотрите WebFlux с неблокирующими клиентами. Он позволяет выразить композицию запросов, отмену и потоковую передачу. Цена выбора включает обучение команды, диагностику асинхронных цепочек и контроль очередей.

Для обычного CRUD с JPA и JDBC часто проще сохранить MVC. Если важна высокая конкуренция блокирующих операций, в Java 21+ оцените также виртуальные потоки. Они не увеличат число соединений в пуле базы данных.

Длительные вычисления загружают CPU в обоих стеках. Сравнивайте решения на одной нагрузке по задержкам, числу ошибок, расходу памяти и насыщению зависимостей. Само требование SSE или WebSocket не исключает MVC.

## Q3. Что такое событийный цикл (event loop) в WebFlux?

В Reactor Netty один event loop последовательно выполняет задачи и обрабатывает события готовности нескольких каналов. Несколько таких циклов составляют группу. Когда ответ по каналу A ещё не поступил, тот же исполнитель может обработать готовые данные B.

```mermaid
sequenceDiagram
    participant A as Канал A
    participant E as Цикл событий
    participant B as Канал B
    A->>E: Начало запроса
    B->>E: Данные готовы
    A->>E: Ответ зависимости готов
```

Если обработчик A выполнит `Thread.sleep`, готовые события B на этом исполнителе подождут. Не выводите размер группы из универсальной формулы удвоения числа ядер. В Reactor Netty настройки ресурсов отличаются от базовых настроек Netty. Оператор `publishOn` или другой клиент может передать продолжение на иной поток.

## Q4. Какие серверы поддерживает Spring WebFlux?

Ориентир для примеров здесь Spring Framework 7.1 и Spring Boot 4.2. В типовой зависимости `spring-boot-starter-webflux` сервером служит Reactor Netty. Spring также предоставляет адаптеры для Tomcat, Jetty и совместимого Servlet-контейнера с неблокирующим вводом и выводом.

Для Boot 4 учитывайте требования к Servlet 6.1. Примеры совместимых линеек включают Tomcat 11 и Jetty 12.1. Историческое появление неблокирующего API в Servlet 3.1 не означает, что старый Tomcat 8.5 подойдёт нынешнему Boot. В материалах по Boot 3 можно встретить Undertow, встроенная поддержка которого удалена в Boot 4.

Для замены встроенного сервера исключите `spring-boot-starter-reactor-netty` из веб-стартера и добавьте подходящий стартер сервера, например `spring-boot-starter-tomcat`. Сверьте дерево зависимостей и транспорт `WebClient`. Замена сервера не меняет автоматически программную модель обработчиков.

## Q5. Как работают @RestController и @RequestMapping в WebFlux?

`@RestController` объединяет `@Controller` и `@ResponseBody`. Условия `@RequestMapping` на классе действуют вместе с условиями метода. В WebFlux результат может быть обычным значением, `Mono`, `Flux` или `ResponseEntity`. Подпиской на возвращённый источник управляет инфраструктура.

```java
@RestController
@RequestMapping("/users")
class UserController {
    private final UserService service;
    UserController(UserService service) { this.service = service; }

    @GetMapping("/{id}")
    Mono<ResponseEntity<UserDto>> find(@PathVariable("id") long id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
```

Для GET `/users/7` пустой результат даёт 404 благодаря явной ветке `defaultIfEmpty`. Один лишь пустой `Mono<UserDto>` не устанавливает 404. Тип `Mono<ResponseEntity<UserDto>>` позволяет выбрать статус после получения результата.

## Q6. Что такое @RequestBody и @ResponseBody в реактивном контексте?

`@RequestBody` поручает чтение тела подходящему `HttpMessageReader`. При реактивном аргументе контроллер получает источник, который декодирует данные по подписке. На выходе `@ResponseBody` поручает запись результата `HttpMessageWriter` с учётом согласованного формата.

```java
@PutMapping("/users/{id}")
Mono<UserDto> update(@PathVariable("id") long id,
                     @RequestBody Mono<UpdateRequest> body) {
    return body.flatMap(request -> service.update(id, request));
}
```

Для одного JSON-объекта декодеру может понадобиться собрать его целиком. Для последовательности записей возможен `Flux<UpdateRequest>`. При потоковой загрузке файла используйте `Flux<DataBuffer>`, например с `DataBufferUtils.write(body, target)` для заранее выбранного уникального `Path`. Перегрузка с `Path` освобождает переданные на запись буферы. Перегрузки с готовым каналом или `OutputStream` оставляют освобождение буферов и закрытие ресурса вызывающему коду. Если промежуточный оператор отбрасывает буферы при отмене или ошибке, обеспечьте их освобождение на этом участке. Для частичного файла нужна отдельная очистка. Публикуйте файл только после успешного завершения записи.

У `Flux` в ответе момент отправки отдельных порций зависит от формата и буферизации. Для независимых JSON-записей подходит NDJSON, для событий браузера подходит SSE.

## Q7. Что такое RouterFunction и HandlerFunction?

В пакете `org.springframework.web.reactive.function.server` маршрутизатор выбирает обработчик, а обработчик строит ответ. Для `T extends ServerResponse` сигнатуры имеют вид `Mono<HandlerFunction<T>> route(ServerRequest request)` и `Mono<T> handle(ServerRequest request)`.

Пустой результат поиска даёт шанс следующему правилу. Если обработчик уже выбран и вернул ответ 404, поиск маршрута заново не начинается. В варианте функционального API для MVC метод поиска возвращает `Optional`. Сверяйте пакет импорта.

```java
@Bean
RouterFunction<ServerResponse> routes(UserHandler handler) {
    return RouterFunctions.route()
        .GET("/users/{id}", handler::find)
        .POST("/users", handler::create)
        .build();
}
```

Метод `find` может вызвать `service.findById(id).flatMap(u -> ServerResponse.ok().bodyValue(u)).switchIfEmpty(ServerResponse.notFound().build())`. Маршруты можно объявлять вместе с аннотированными контроллерами, избегая конкурирующих путей.

## Q8. Как составить сложный роутер из нескольких маршрутов?

Общий префикс группируют через `path`, произвольное общее условие через `nest`. Более конкретные маршруты объявляйте раньше общих. В функциональной модели выигрывает первое совпадение.

```java
var routes = RouterFunctions.route()
    .path("/users", b -> b
        .GET("/me", r -> ServerResponse.ok().bodyValue("self"))
        .GET("/{id}", r -> ServerResponse.ok().bodyValue(r.pathVariable("id"))))
    .build();
```

Для GET `/users/me` ответом будет `self`. Если поменять правила местами, в переменную `id` попадёт `me`. Ту же группировку можно выразить через `nest(RequestPredicates.path("/users"), ...)`. Для независимых групп подходят отдельные роутеры и их последовательная композиция.

## Q9. Чем ServerRequest/ServerResponse отличаются от HttpServletRequest?

`ServerRequest` из WebFlux предоставляет метаданные и операции чтения тела как источника. `ServerResponse` описывает ответ, который запишет инфраструктура. Заголовок можно получить через `request.headers().firstHeader("Accept")`, параметр через `request.queryParam("q")`. Для ответа используют построитель.

```java
Mono<ServerResponse> create(ServerRequest request) {
    return request.bodyToMono(CreateUserRequest.class)
        .flatMap(service::create)
        .flatMap(user -> ServerResponse.created(URI.create("/users/" + user.id()))
            .bodyValue(user))
        .switchIfEmpty(ServerResponse.badRequest().build());
}
```

Здесь предполагается, что успешное создание обязательно возвращает пользователя. Если сервис сам может завершиться пусто, обработайте пустое тело до вызова сервиса.

У `HttpServletRequest` доступен `ServletInputStream`. Его можно использовать в блокирующем режиме или с механизмом неблокирующего чтения `ReadListener`. Сервлетный ответ представлен отдельным `HttpServletResponse`. Ни одна из этих моделей сама по себе не гарантирует повторное чтение тела.

## Q10. Как добавить WebFilter к функциональному роутеру?

Уточните область действия. Для всей цепочки зарегистрируйте бин `WebFilter`. Через него проходят и запросы к функциональным маршрутам. Для одного роутера метод `filter` принимает другой тип, `HandlerFilterFunction`.

```java
@Bean
@Order(Ordered.HIGHEST_PRECEDENCE)
WebFilter trace() {
    return (exchange, chain) -> Mono.defer(() -> {
        long started = System.nanoTime();
        return chain.filter(exchange).doFinally(signal ->
            log.debug("WebFilter chain {} elapsedNs={}",
                signal, System.nanoTime() - started));
    });
}
```

Глобальный фильтр передаёт управление через `chain.filter(exchange)`. Если он сам завершает ответ, вызывать продолжение не нужно. `doFinally` видит завершение, ошибку или отмену обёрнутой части цепочки. Чтобы увидеть ранние отказы Spring Security, измеряющий фильтр должен стоять раньше её фильтра. `@Order` в примере ставит его в начало при отсутствии конкурирующего фильтра с тем же приоритетом. При необработанной ошибке внешняя цепочка `WebExceptionHandler` ещё может сформировать ответ. Для статуса и длительности серверного HTTP-обмена используйте серверные observations.

Локальный вариант `routes.filter((request, next) -> next.handle(request))` получает `ServerRequest` и обработчик. Он действует на выбранные маршруты. Для разграничения доступа используйте Spring Security. Само наличие заголовка не подтверждает полномочий.

## Q11. Что такое WebClient и чем он лучше RestTemplate?

`WebClient` строит HTTP-обмен как реактивную цепочку. С неблокирующим транспортом во время сетевого ожидания поток может обслуживать другие соединения. Клиент подходит для параллельной композиции и постепенного чтения ответа, в том числе в приложении MVC.

```java
Mono<UserDto> user = client.get().uri("/users/{id}", 42)
    .retrieve().bodyToMono(UserDto.class);
Mono<OrderDto> order = client.post().uri("/orders")
    .bodyValue(request).retrieve().bodyToMono(OrderDto.class);
```

При обычном использовании каждый новый подписчик может запустить отдельный HTTP-запрос. Верните цепочку вызывающей стороне. Вызов `block` добавляет ожидание в текущем потоке. Для последовательности используйте `bodyToFlux`.

В Spring Framework 7.0 документация объявила `RestTemplate` устаревшим. В API 7.0 класс ещё не помечен `@Deprecated`. Начиная с 7.1 он помечен `@Deprecated(since = "7.1", forRemoval = true)`. Для нового синхронного кода рекомендуют `RestClient`. Для асинхронной обработки и потоковых ответов выбирайте `WebClient`.

## Q12. Как настроить таймауты в WebClient?

У разных фаз обмена свои пределы. В Reactor Netty `CONNECT_TIMEOUT_MILLIS` ограничивает установление TCP-соединения. `responseTimeout` задаёт допустимый промежуток между сетевыми чтениями ответа после отправки запроса. Это относится и к ожиданию первого чтения.

```java
var http = HttpClient.create()
    .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 500)
    .responseTimeout(Duration.ofSeconds(2));
var client = WebClient.builder()
    .clientConnector(new ReactorClientHttpConnector(http))
    .build();
```

Если данные поступают каждую секунду, ответ может читаться дольше двух секунд. Для отдельного `Mono` после `bodyToMono` оператор `timeout(Duration.ofSeconds(5))` ограничит ожидание результата с момента подписки. Для `Flux` такой оператор контролирует промежутки между сигналами, включая ожидание первого.

Получение соединения из пула, DNS, TLS и запись запроса требуют отдельного рассмотрения. `WriteTimeoutHandler` ограничивает время выполнения записи. Постоянный `ReadTimeoutHandler` на канале может затронуть и простаивающее соединение в пуле.

## Q13. Как реализовать повторные попытки (retry) в WebClient?

`retryWhen` заново подписывается на расположенную выше часть цепочки. У `WebClient` это может повторить сетевой вызов. Определите допустимые ошибки, число повторов, паузы и общий срок операции.

```java
// В одном вызове GET /state считаем подписки на прикладную цепочку запроса.
// Разрешено не больше трёх подписок, включая первую.
// Каждый обмен даёт HTTP-ответ. Повтор допустим только после HTTP 503.
// Бюджет времени с первой подписки до результата, включая паузы, составляет 3 секунды.
```

```java
Mono<String> state = client.get().uri("/state").retrieve()
    .bodyToMono(String.class)
    .retryWhen(Retry.backoff(2, Duration.ofMillis(100))
        .maxBackoff(Duration.ofSeconds(1))
        .filter(ex -> ex instanceof WebClientResponseException w
            && w.getStatusCode().value() == 503)
        .onRetryExhaustedThrow((spec, signal) -> signal.failure()))
    .timeout(Duration.ofSeconds(3));
```

`retrieve` по умолчанию преобразует 503 в исключение. Два повтора дают до трёх попыток на уровне этой цепочки. Внешний `timeout` охватывает и паузы. `backoff` разносит попытки с разбросом задержки. Если два ответа 503, ответ 200 с телом и обе паузы укладываются в три секунды, результатом будет тело ответа 200. Если сначала истечёт общий срок, вызывающая сторона получит ошибку таймаута.

Для подсчёта сетевых попыток нужна отдельная договорённость. Reactor Netty может сам повторить обмен после сброса соединения до отправки заголовков запроса. Для сквозного ограничения отключите этот повтор через `HttpClient.disableRetry(true)` и проверьте правила повторов на прокси. Вводная про HTTP-ответы ограничивает задачу повторами прикладной цепочки.

Для 429 учитывайте указание сервера `Retry-After`. Для POST с побочным эффектом сначала обеспечьте идемпотентность и возможность повторно отправить тело. Сетевой таймаут не доказывает, что операция на сервере не состоялась.

## Q14. Как стримить большой ответ через WebClient?

Декодируйте последовательность через `bodyToFlux` и передавайте элементы следующему этапу без общей коллекции. Для NDJSON граница записи совпадает с концом строки. Декодер Jackson может также разбирать по элементам JSON-массив верхнего уровня. Появление данных у клиента зависит от того, когда сервер и прокси отправляют байты.

```java
// GET /users отвечает Content-Type: application/x-ndjson.
// Сервер отправляет каждую запись с переводом строки по готовности.
// Прокси передаёт порции сразу. Нужно начать обработку до конца ответа.
Flux<UserDto> users = client.get().uri("/users")
    .accept(MediaType.APPLICATION_NDJSON)
    .retrieve().bodyToFlux(UserDto.class);
```

`Accept` выражает предпочтение клиента. Потоковый сценарий использует фактический формат ответа и постепенную отправку данных из вводной. Если `saveBatch` возвращает `Mono<Void>`, можно вернуть из сервиса `users.buffer(100).concatMap(repository::saveBatch, 1).then()`. Записи по сто штук сохраняются последовательно. Если допустим параллелизм, явно ограничьте его в `flatMap`.

Спрос измеряется элементами. Одна огромная запись, очереди операторов, `collectList` или медленная запись могут исчерпать память. Внутренний `subscribe()` отделяет работу от завершения и отмены исходного запроса.

## Q15. Как добавить ExchangeFilterFunction для логирования?

```text
Клиент делает GET через retrieve().bodyToMono(Dto.class).
Фильтр наблюдает получение ClientResponse или ошибку обмена.
Он передаёт ответ дальше, чтение тела выполняет вызывающая цепочка.
Разберите три независимых обмена.
1. Сервер вернул 503 с корректным телом.
2. Транспорт передал ошибку до получения заголовков.
3. Сервер вернул 200, после заголовков чтение тела завершилось ошибкой.
Что увидит фильтр и что получит подписчик в каждом случае?
```

Клиентский `ExchangeFilterFunction` регистрируется на `WebClient.Builder`. Фильтр получает `ClientRequest` и следующий этап обмена. Можно записать метод, статус и длительность до получения ответа без чтения тела.

```java
ExchangeFilterFunction logStatus = (request, next) -> {
    long start = System.nanoTime();
    return next.exchange(request)
        .doOnNext(response -> log.debug("HTTP {} status={} elapsedNs={}",
            request.method(), response.statusCode().value(), System.nanoTime() - start))
        .doOnError(error -> log.warn("HTTP {} failed: {}",
            request.method(), error.getClass().getSimpleName()));
};
WebClient client = WebClient.builder().filter(logStatus).build();
```

Интервал измеряется до получения заголовков или ошибки обмена. При 503 фильтр увидит статус, а `retrieve` со стандартной обработкой статусов завершит цепочку подписчика ошибкой. При обрыве до заголовков фильтр увидит ошибку от этапа обмена, а подписчик получит ошибку запроса. При 200 с последующим сбоем чтения фильтр уже увидел статус 200. Ошибка тела приходит подписчику на этапе `bodyToMono`.

Если зарегистрировать `.filter(correlationId).filter(logStatus)`, запрос сначала проходит через `correlationId`, затем через `logStatus`. Обратный путь проходит в обратном порядке, если оба фильтра делегируют обмен и передают ответ дальше. Для обработки одной стороны есть `ofRequestProcessor` и `ofResponseProcessor`.

Не пишите в журнал токены, тела или полный URL с пользовательскими параметрами. Передайте ответ дальше. Если фильтр заменяет его, освободите исходное тело, например через `releaseBody`. При повторах учитывайте, что один прикладной вызов может дать несколько записей.

## Q16. Что такое Server-Sent Events и как их реализовать в WebFlux?

Server-Sent Events передают текстовые события от сервера клиенту в HTTP-ответе с типом `text/event-stream`. Это удобно для прогресса задачи, котировок и уведомлений.

```java
// updates() выдаёт только цены, опубликованные после подписки.
// EventSource получил id=40 и потерял соединение.
// Событие 41 вышло в паузе. Клиент переподключился с Last-Event-ID: 40.
// Событие 42 вышло после подключения новой подписки.
@GetMapping(value = "/prices", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
Flux<ServerSentEvent<Price>> prices() {
    return service.updates().map(p -> ServerSentEvent.builder(p)
        .event("price").id(p.eventId()).build());
}
```

Для одних данных достаточно вернуть `Flux<Price>` с тем же типом содержимого. Обёртка добавляет имя, идентификатор, комментарий или интервал переподключения. Чтобы поддерживать соединение во время тишины, периодически отправляйте отдельный комментарий.

Браузерный `EventSource` при восстанавливаемом обрыве умеет переподключаться и передавать `Last-Event-ID`. В листинге новая подписка получает событие 42. Событие 41 вышло до новой подписки, а обработчик не читает `Last-Event-ID` и не запрашивает историю. Для восстановления пропусков серверу нужны стабильные идентификаторы, чтение курсора и согласованный переход от истории к живой ленте. Счётчик, начинающийся с нуля при каждой подписке, эту задачу не решает.

## Q17. Чем SSE отличается от WebSocket?

SSE оставляет открытым обычный HTTP-ответ. События в нём идут от сервера клиенту, команды клиента отправляются отдельными запросами. Текстовая лента работает и с HTTP/2. Проверьте задержку отправки через прокси, который может накапливать ответ.

WebSocket даёт двусторонний канал с текстовыми и двоичными сообщениями. В HTTP/1.1 установка соединения использует Upgrade. Браузерный WebSocket сам не восстанавливает прикладную сессию после обрыва. У `EventSource` есть встроенное переподключение для ряда ошибок.

Для прогресса экспорта обычно хватает SSE. Для частого обмена правками документа в обе стороны удобен WebSocket. Ни один вариант сам по себе не передаёт серверу точное число элементов, которое приложение клиента готово принять через `request(n)`.

## Q18. Как обрабатывать ошибки в WebFlux-контроллерах?

```text
Требуется общая политика для аннотированных контроллеров WebFlux.
В первом прогоне метод контроллера сигнализирует UserNotFound до записи ответа.
Клиенту нужен HTTP 404 с безопасным описанием. Во втором прогоне то же исключение
исходит из внешнего WebFilter до выбора контроллера. Как настроить первую ветку
и в какой из двух веток сработает обработчик контроллера?
```

Для аннотированных контроллеров определите `@ExceptionHandler` в самом контроллере или общую политику в `@RestControllerAdvice`. Возвращать можно `ResponseEntity`, `ProblemDetail` либо поддерживаемый реактивный результат. Для готового ответа не требуется искусственная асинхронность.

```java
@RestControllerAdvice
class ApiErrors {
    @ExceptionHandler(UserNotFound.class)
    ProblemDetail missing(UserNotFound error) {
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND, "Пользователь не найден");
    }
}
```

До начала записи ответа исключение `UserNotFound` можно представить статусом 404. Не передавайте произвольный текст внутреннего исключения клиенту. Общий обработчик всех ошибок должен сохранять уже определённые статусы, например ошибки валидации. Для функциональных обработчиков доступен `onError` в построителе маршрута. В первом прогоне показанный обработчик формирует 404. Во втором он не вызывается: ошибка возникла вне обработки контроллера. На общем уровне такую ошибку может обработать `WebExceptionHandler` (Q19).

## Q19. Что такое WebExceptionHandler?

`WebExceptionHandler` обрабатывает ошибку, вышедшую из цепочки фильтров и веб-обработчика. Если локальный `@ExceptionHandler` уже преобразовал ошибку контроллера в успешную обработку ответа, в эту цепочку ошибка не попадёт. При сбое фильтра до входа в контроллер локального обработчика может вообще не быть.

```java
@Override
public Mono<Void> handle(ServerWebExchange exchange, Throwable error) {
    var response = exchange.getResponse();
    if (!(error instanceof ServiceBusy) || response.isCommitted()) {
        return Mono.error(error);
    }
    if (!response.setStatusCode(HttpStatus.SERVICE_UNAVAILABLE)) {
        return Mono.error(error);
    }
    return response.setComplete();
}
```

Нормальное завершение означает, что ошибка обработана. Возврат `Mono.error(error)` передаёт её дальше. Для ответа с телом задайте тип и запишите данные через `writeWith`, соблюдая правила владения буфером. После отправки заголовков нельзя заменить уже выданный 200 на 503.

`@Order` определяет порядок среди обработчиков этого уровня. Если существующий обработчик имеет порядок −1, то −2 будет раньше него. Проверяйте фактическую конфигурацию проекта.

## Q20. Как вернуть кастомный HTTP-статус при ошибке?

На стороне сервера статус можно выбрать через `ResponseEntity`, `ProblemDetail`, `ResponseStatusException` или `@ResponseStatus` над классом исключения. Для пустого поиска, который должен дать 404, подойдёт `switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))`.

```java
// Внешняя служба отвечает 404. По контракту нашего API нужна ошибка 422.
Mono<UserDto> result = client.get().uri("/users/{id}", id)
    .retrieve().bodyToMono(UserDto.class);
```

На клиентской границе можно вставить между `retrieve` и `bodyToMono` вызов `onStatus(s -> s.value() == 404, r -> Mono.just(new UnknownRecipient()))`. На серверной границе сопоставьте `UnknownRecipient` со статусом 422 через `@ExceptionHandler`. Внешний статус не становится статусом ответа вашего API автоматически.

При ошибке валидации аргумента `@Valid @RequestBody` типичный `WebExchangeBindException` даёт 400. При валидации всего метода возможен `HandlerMethodValidationException`. Учитывайте, на каком этапе возник отказ.

## Q21. Как работает onErrorResume/onErrorReturn?

Ошибка завершает исходную последовательность. `onErrorReturn` заменяет подходящую ошибку одним готовым значением. `onErrorResume` выбирает другой источник, например чтение из кэша. Оба сохраняют уже переданные значения.

```java
Flux<Integer> source = Flux.just(1, 2)
    .concatWith(Flux.error(new IllegalStateException("offline")));
```

`source.onErrorReturn(0)` выдаст 1, 2, 0 и завершится. `source.onErrorResume(IllegalStateException.class, e -> Flux.just(8, 9))` выдаст 1, 2, 8, 9. Если запасной источник тоже откажет, следующему этапу придёт его ошибка.

`onErrorMap` меняет исключение и сохраняет ошибочный исход. Для пустого успешного результата применяйте `switchIfEmpty`. Не скрывайте отказ доступа запасными данными.

## Q22. Как настроить Spring Security для WebFlux?

```text
На сервере работает HTTP Basic. GET /public/** открыт для всех,
/admin/** требует роль ADMIN. Остальные запросы требуют входа.
Оба пути ниже существуют и дают 200, если запрос дошёл до обработчика.
Полномочия стандартные, без иерархии ролей. У каждого запроса своя сессия.
1. GET /public/news без учётных данных.
2. GET /admin/report с действительными данными пользователя с ROLE_USER.
3. GET /admin/report с действительными данными пользователя с ROLE_ADMIN.
Какие статусы увидит клиент?
```

В конфигурации WebFlux используйте `@EnableWebFluxSecurity` и бин `SecurityWebFilterChain`, собранный через `ServerHttpSecurity`. Правила `authorizeExchange` проверяются по порядку. Сначала задайте частные условия, затем общее правило.

```java
@Bean
SecurityWebFilterChain security(ServerHttpSecurity http) {
    return http.authorizeExchange(a -> a
        .pathMatchers(HttpMethod.GET, "/public/**").permitAll()
        .pathMatchers("/admin/**").hasRole("ADMIN")
        .anyExchange().authenticated())
        .httpBasic(Customizer.withDefaults())
        .build();
}
```

Три запроса дадут соответственно 200, 403 и 200. Если на защищённый путь придёт запрос без учётных данных при той же настройке HTTP Basic, клиент получит 401. Для этого примера нужны работающая аутентификация и защищённый транспорт. `hasRole("ADMIN")` по умолчанию проверяет `ROLE_ADMIN`. Для OAuth2 Resource Server с JWT настройте `oauth2ResourceServer(o -> o.jwt(Customizer.withDefaults()))` и проверку токена. По умолчанию область доступа преобразуется в полномочие с префиксом `SCOPE_`. Явно согласуйте имена полномочий с правилами.

Защиту CSRF оценивайте с учётом способа передачи учётных данных. Переход на WebFlux сам по себе не повод её отключать. Проверка методов сервиса настраивается отдельно.

## Q23. Что такое ReactiveUserDetailsService?

```text
Механизму входа нужно реактивно найти учётную запись по имени. Репозиторий
в первом прогоне выдаёт запись с именем, хешем и полномочиями. Во втором
он завершает Mono без значения. Преобразование запускается только для
выданной записи, отдельной политики для пустого результата нет.
Какой контракт реализовать и что получит подписчик поиска в каждом прогоне?
```

`ReactiveUserDetailsService` ищет сведения об учётной записи для механизмов аутентификации, которым нужен поиск по имени. Метод `findByUsername(String username)` возвращает `Mono<UserDetails>`. Отсутствие записи можно представить пустым результатом.

```java
@Bean
ReactiveUserDetailsService users(AccountRepository accounts) {
    return name -> accounts.findByUsername(name)
        .map(account -> User.withUsername(account.name())
            .password(account.passwordHash())
            .authorities(account.authorities())
            .build());
}
```

В первом прогоне `map` один раз создаёт `UserDetails`, затем поиск завершается. Во втором `map` не вызывается и поиск завершается без значения. Это сигналы поиска. Ответ механизма входа зависит от дальнейшей обработки.

В примере `accounts` реактивный, `authorities()` возвращает готовые полномочия, а хеш должен соответствовать настроенному `PasswordEncoder`. Если ваш контракт требует именно исключения, преобразуйте пустой результат через `switchIfEmpty` в `UsernameNotFoundException`. Не возвращайте `null` вместо источника и не раскрывайте клиенту существование конкретного имени.

Возвращаемый тип не делает блокирующий поиск безопасным. Для проверки уже выданного JWT этот интерфейс сам по себе не обязателен.

## Q24. Как получить текущего пользователя в реактивном контексте?

В сервисе контекст текущей подписки доступен через `ReactiveSecurityContextHolder.getContext()`. Он предоставляет `Mono<SecurityContext>`. Для уже аутентифицированного пользователя имя можно получить так.

```java
Mono<String> name = ReactiveSecurityContextHolder.getContext()
    .flatMap(context -> Mono.justOrEmpty(context.getAuthentication()))
    .filter(authentication -> authentication.isAuthenticated()
        && !(authentication instanceof AnonymousAuthenticationToken))
    .map(Authentication::getName);
```

В контроллере можно принять `Principal` или использовать `@AuthenticationPrincipal` с подходящим типом. Для JWT типом principal часто является `Jwt`, для аутентификации по паролю возможен `UserDetails`. При пустом контексте, отсутствии `Authentication` или при стандартном `AnonymousAuthenticationToken` пример завершится пустым `Mono`. Имя анонимного principal и даже его `isAuthenticated()` сами по себе не подтверждают личность.

Обычный `SecurityContextHolder` с `ThreadLocal` привязан к потоку. Исполнитель может смениться, а один поток может обслуживать много запросов. Сохраняйте операции в той же реактивной цепочке. Самостоятельный `subscribe` создаёт другую подписку и не обязан получить прежний контекст.

## Q25. Как применять @PreAuthorize в WebFlux?

Включите `@EnableReactiveMethodSecurity` в конфигурации Spring и вызывайте защищаемый метод через Spring-прокси. Для метода с результатом `Mono` или `Flux` проверка использует контекст подписки и предшествует выполнению защищённой операции.

```java
// Класс скомпилирован с -parameters, имя username доступно при проверке.
// Аутентифицированный клиент вызывает Spring-компонент через прокси
// и подписывается на возвращённый Mono.
@PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
public Mono<UserDto> profile(String username) {
    return repository.findByUsername(username).map(mapper::toDto);
}
```

При стандартной настройке доступ разрешён владельцу профиля или пользователю с полномочием `ROLE_ADMIN`. Для ссылки `#username` обеспечьте доступность имени параметра, например через компиляцию с `-parameters`. Требование аутентификации задайте и на входной границе.

Проверяйте разрешённый и запрещённый случаи с подпиской на результат. Вызов метода через `this` в стандартной прокси-модели обходит перехватчик. Вынесите защищаемую операцию в отдельный управляемый компонент.

## Q26. Как настроить codec для больших тел запросов?

`maxInMemorySize` ограничивает объём, который кодек может собрать в памяти за один раз. Для многих стандартных кодеков начальное значение составляет 256 КиБ. Превышение может привести к `DataBufferLimitException`. При потоковом разборе JSON ограничение может относиться к одному объекту.

```text
Spring Boot 4.2, стандартный Jackson-кодек WebFlux, лимит кодека не переопределён.
Дополнительного ограничения на размер всего запроса нет. Данные валидны.
A. application/json, аргумент @RequestBody Mono<Dto>, один объект на 600 КиБ.
B. application/x-ndjson, аргумент @RequestBody Flux<Dto>, 1000 записей по 2 КиБ.
Обработчик B читает записи по одной.
```

При стандартном лимите 256 КиБ декодирование A завершится `DataBufferLimitException`. В B каждая запись укладывается в лимит. При потоковом декодировании можно обработать все 1000 записей, хотя общий объём превышает 256 КиБ. Если объект A допустим, обоснуйте новый предел с учётом конкурентных запросов. В Boot 4.2 свойство `spring.http.codecs.max-in-memory-size=1MB` действует для автоконфигурированного WebFlux-сервера и клиентов на автоконфигурированном `WebClient.Builder`. В старых версиях Boot встречается `spring.codec.max-in-memory-size`.

```java
@Configuration
class Codecs implements WebFluxConfigurer {
    @Override
    public void configureHttpMessageCodecs(ServerCodecConfigurer server) {
        server.defaultCodecs().maxInMemorySize(1024 * 1024);
    }
}
```

Для вручную созданного `WebClient` настраивайте `builder.codecs(c -> c.defaultCodecs().maxInMemorySize(1024 * 1024))`. Предел всего запроса и настройки multipart рассматривайте отдельно. Большой файл удобнее читать частями через `Flux<DataBuffer>`.

## Q27. Зачем избегать блокирующих операций в event loop?

На одном исполнителе Reactor Netty могут ждать обработки события многих соединений. Пока текущий обработчик занят синхронным ожиданием, он не возвращает управление циклу.

```java
// Метод вызван на потоке event loop. lookup выполняет блокирующий JDBC-запрос.
Mono<UserDto> load(long id) {
    return Mono.just(legacy.lookup(id));
}
```

Java сначала вычисляет аргумент `just`. За время ожидания базы может вырасти задержка других запросов на том же исполнителе даже при низкой загрузке процессора. Проверьте стеки потоков, время операций и очереди. Одной метрики CPU недостаточно для диагноза.

Reactor обнаруживает некоторые блокирующие операции на потоках `NonBlocking`, например ожидание через `block`. Произвольный JDBC-вызов он автоматически не переносит и может не обнаружить.

## Q28. Как выполнить блокирующий вызов безопасно в WebFlux?

Отложите саму операцию до подписки и перенесите её на исполнитель для блокирующей работы.

```java
// legacy.call(request) синхронно ожидает удалённый сервис.
// Ограничение ожидания результата для клиента составляет пять секунд.
```

```java
Mono<LegacyResponse> response = Mono.fromCallable(() -> legacy.call(request))
    .subscribeOn(Schedulers.boundedElastic())
    .timeout(Duration.ofSeconds(5));
```

У общего `boundedElastic` в Reactor 3.9 предел по умолчанию составляет `10 × Runtime.getRuntime().availableProcessors()`. Его можно задать через `reactor.schedulers.defaultBoundedElasticSize`. Отдельная настройка `reactor.schedulers.defaultBoundedElasticQueueSize` ограничивает число отложенных задач на поток, по умолчанию 100 000. При насыщении возможны дополнительное ожидание и отказ постановки. Согласуйте конкурентность с пулом соединений и возможностями внешнего сервиса. Для изоляции зависимостей можно выделить отдельный ограниченный исполнитель с управляемым жизненным циклом.

`timeout` ограничивает ожидание результата и отменяет подписку, но блокирующий код может не отреагировать на прерывание. Настройте таймауты клиента и драйвера. Для перевода ошибки в прикладную используйте `onErrorMap(TimeoutException.class, ...)` с сохранением причины. Для штатного неблокирующего R2DBC отдельный перенос обычно не требуется.

## See also

- [Project Reactor](project-reactor-interview.md)
- [Reactive Streams](reactive-streams-interview.md)
- [RxJava](rxjava-interview.md)
- [Reactive Patterns](reactive-patterns-interview.md)
- [Тестирование реактивного кода](reactive-testing-interview.md)
- [Spring Framework](../frameworks/spring/spring-framework-interview.md)
- [Spring Boot](../frameworks/spring/spring-boot-interview.md)
