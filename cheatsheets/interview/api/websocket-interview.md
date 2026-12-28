---
title: "Вопросы на собеседовании: WebSocket"
description: "Практичные вопросы и ответы по WebSocket для Java-разработчика: handshake, frames, STOMP, SockJS, Spring WebSocket, STOMP-брокеры, масштабирование, безопасность, реактивный стек."
tags:
  - interview
  - api
  - websocket-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "WebSocket"
  - "WebSocket interview"
  - "WebSocket собеседование"
prerequisites: []
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `WebSocket`

Практичные вопросы и ответы по `WebSocket`: протокол `RFC 6455`, handshake через `HTTP/1.1 Upgrade`, двусторонний обмен фреймами, `STOMP` поверх `WebSocket`, `SockJS` как fallback, интеграция со `Spring Boot`, масштабирование через внешний брокер и безопасность.

**`WebSocket`** поддерживает двусторонний обмен сообщениями по открытому каналу. RFC 6455 описывает кадры и установку соединения через HTTP/1.1 Upgrade. RFC 8441 и RFC 9220 описывают установку канала поверх HTTP/2 и HTTP/3 соответственно. Примеры Spring используют Spring Framework 6.2.19 и servlet-стек, если не указан WebFlux.

## Полезные ссылки

### Первичные источники

- [RFC 6455: The WebSocket Protocol](https://datatracker.ietf.org/doc/html/rfc6455)
- [RFC 8441: WebSocket over HTTP/2](https://www.rfc-editor.org/rfc/rfc8441.html)
- [RFC 9220: WebSocket over HTTP/3](https://www.rfc-editor.org/rfc/rfc9220.html)
- [Spring WebSocket Documentation](https://docs.spring.io/spring-framework/reference/web/websocket.html)
- [STOMP Protocol Specification](https://stomp.github.io/stomp-specification-1.2.html)
- [SockJS Client](https://github.com/sockjs/sockjs-client)
- [Spring Security: WebSocket Security](https://docs.spring.io/spring-security/reference/servlet/integrations/websocket.html)
- [Spring WebFlux: WebSockets](https://docs.spring.io/spring-framework/reference/web/webflux-websocket.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы WebSocket**
- [Q1. Что такое WebSocket и чем он отличается от HTTP?](#q1)
- [Q2. Как происходит WebSocket handshake?](#q2)
- [Q3. Что такое WebSocket frames и какие типы существуют?](#q3)
- [Q4. Чем WebSocket отличается от HTTP Long Polling, SSE и gRPC Streaming?](#q4)

**STOMP протокол**
- [Q5. Что такое STOMP и зачем он нужен поверх WebSocket?](#q5)
- [Q6. Какие команды определяет STOMP?](#q6)
- [Q7. Как устроен фрейм STOMP?](#q7)

**Spring WebSocket (низкий уровень)**
- [Q8. Как настроить WebSocket в Spring без STOMP?](#q8)
- [Q9. Что такое `WebSocketHandler` и его методы?](#q9)
- [Q10. Что такое `WebSocketSession` и как отправить сообщение?](#q10)

**Spring STOMP (высокий уровень)**
- [Q11. Как настроить STOMP поверх WebSocket в Spring Boot?](#q11)
- [Q12. Как работает `@MessageMapping` и `@SendTo`?](#q12)
- [Q13. Чем `@SubscribeMapping` отличается от `@MessageMapping`?](#q13)
- [Q14. Как отправить сообщение конкретному пользователю через `@SendToUser`?](#q14)
- [Q15. Как отправить сообщение из сервиса вне контроллера через `SimpMessagingTemplate`?](#q15)

**SockJS**
- [Q16. Что такое SockJS и когда его использовать?](#q16)
- [Q17. Как SockJS выбирает WebSocket, HTTP streaming и polling?](#q17)

**Message Broker**
- [Q18. Чем отличается простой (in-memory) брокер от внешнего STOMP-брокера?](#q18)
- [Q19. Как настроить RabbitMQ как внешний STOMP-брокер в Spring?](#q19)

**Масштабирование**
- [Q20. Почему масштабирование WebSocket сложнее, чем REST? Как решается проблема sticky sessions?](#q20)
- [Q21. Как работает pub/sub через внешний брокер при горизонтальном масштабировании?](#q21)

**Безопасность**
- [Q22. Как защитить WebSocket-соединение: Origin, аутентификация, Spring Security?](#q22)
- [Q23. Как защищать WebSocket от cross-site запросов и можно ли использовать CSRF-токен в STOMP?](#q23)

**Обработка ошибок и переподключение**
- [Q24. Как обрабатывать ошибки STOMP на сервере через `@MessageExceptionHandler`?](#q24)
- [Q25. Как реализовать автоматическое переподключение на клиенте (JS)?](#q25)

**Heartbeat и keepalive**
- [Q26. Как работает heartbeat в STOMP и как его настроить в Spring?](#q26)

**Реактивный стек**
- [Q27. Как работает WebSocket в Spring WebFlux (реактивный стек)?](#q27)
- [Q28. Что такое `WebSocketHandler` в WebFlux и как он отличается от servlet-версии?](#q28)

**Производительность**
- [Q29. Какие ограничения у WebSocket по количеству соединений и как их обойти?](#q29)
- [Q30. Как настроить размер буферов и таймауты для WebSocket в Spring?](#q30)

**Микросервисы, сравнение, эксплуатация**
- [Q31. WebSocket в микросервисной архитектуре: service discovery, gateway, routing](#q31)
- [Q32. WebSocket vs SSE vs Long Polling: детальное сравнение](#q32)
- [Q33. Мониторинг WebSocket: метрики, количество соединений, health](#q33)
- [Q34. WebSocket в Kubernetes: sticky sessions, session affinity, проблемы](#q34)
- [Q35. Бинарные и текстовые фреймы: MessagePack, Protobuf](#q35)
- [Q36. WebSocket и CDN: почему CDN не кэширует WS, CloudFlare](#q36)
- [Q37. Disconnect стратегии: exponential backoff reconnect на клиенте](#q37)
- [Q38. Тестирование WebSocket в Spring: от unit до интеграции](#q38)

---

<a id="q1"></a>

## Q1. Что такое WebSocket и чем он отличается от HTTP?

```text
Чат открыт в браузере. Клиент должен посылать команды, а сервер должен доставлять события даже при отсутствии ожидающего запроса клиента. Для соединения согласован HTTP/1.1. Что меняется после установления WebSocket по сравнению с повторным использованием HTTP-соединения?
```

WebSocket представляет собой протокол двустороннего обмена сообщениями по постоянному соединению ([RFC 6455](https://www.rfc-editor.org/rfc/rfc6455.html)). В распространённом варианте соединение начинается с HTTP/1.1 Upgrade; после него обе стороны передают фреймы без нового HTTP-запроса на каждое сообщение. `ws://` и `wss://` различаются наличием TLS.

HTTP тоже поддерживает длительные соединения и потоковые ответы, например SSE. WebSocket выбирают, когда нужен двусторонний обмен с малой задержкой: чат, совместное редактирование, игры. Накладные расходы зависят от длины фрейма и маскирования, поэтому универсальное сравнение «2–10 байт против сотен» некорректно. WebSocket можно устанавливать и поверх новых версий HTTP другими механизмами; `101 Switching Protocols` относится именно к HTTP/1.1.

---

<a id="q2"></a>

## Q2. Как происходит WebSocket handshake?

```text
Клиент и сервер открывают один и тот же endpoint в двух режимах: HTTP/1.1 и HTTP/2. Для HTTP/2 сервер объявил SETTINGS_ENABLE_CONNECT_PROTOCOL=1. Какие запрос, успешный ответ и границы обмена соответствуют каждому режиму?
```

В HTTP/1.1 браузер посылает `GET` с `Upgrade: websocket`, токеном `Upgrade` в `Connection`, `Sec-WebSocket-Version: 13` и `Sec-WebSocket-Key`. Ключ представляет собой Base64 от 16 случайных байтов. Сервер отвечает `101 Switching Protocols`, также с `Upgrade` и `Connection`. Для `Sec-WebSocket-Accept` сервер вычисляет SHA-1 от текстового значения Key, к которому приписан GUID `258EAFA5-E914-47DA-95CA-C5AB0DC85B11`, и кодирует результат в Base64. Декодировать Key перед конкатенацией не нужно. Проверка связывает ответ с протоколом WebSocket. Подлинность сервера при `wss://` проверяет TLS, прикладную личность проверяет приложение. После 101 фреймы идут по переключённому соединению. [RFC 6455, §4.2.2](https://www.rfc-editor.org/rfc/rfc6455.html#section-4.2.2) В [примере обмена RFC 6455](https://www.rfc-editor.org/rfc/rfc6455.html#section-1.3) проверьте пару `Sec-WebSocket-Key` и `Sec-WebSocket-Accept`. Одного статуса 101 недостаточно, если заголовки не прошли проверку.

В HTTP/2 клиент может использовать extended CONNECT после объявления поддержки через `SETTINGS_ENABLE_CONNECT_PROTOCOL`. Он отправляет `:method = CONNECT`, `:protocol = websocket`, `:scheme`, `:authority` и `:path`. Сервер отвечает успешным статусом 2xx, например 200. В таком запросе отсутствуют HTTP/1.1 заголовки `Upgrade`, `Connection`, а также `Sec-WebSocket-Key` и `Sec-WebSocket-Accept`. Фреймы передаются по одному HTTP/2 stream, другие streams сохраняются. HTTP/3 применяет эквивалентный механизм по RFC 9220. Согласованная версия HTTP и поддержка extended CONNECT проверяются для каждого участка соединения. [RFC 8441, §3–5](https://www.rfc-editor.org/rfc/rfc8441.html#section-3), [RFC 9220](https://www.rfc-editor.org/rfc/rfc9220.html)

---

<a id="q3"></a>

## Q3. Что такое WebSocket frames и какие типы существуют?

```text
RFC 6455, согласованных расширений нет. Ранее Close не поступал. Сервер получает клиентские кадры в таком порядке:
  opcode=0x1 FIN=0 MASK=1 payload="При"
  opcode=0x9 FIN=1 MASK=1 payload="p"
  opcode=0x0 FIN=1 MASK=1 payload="вет"
Какие сообщения и управляющие действия следуют из этой последовательности?
```

В заголовке кадра есть opcode, бит `FIN`, длина и, для клиентских кадров, маска. Payload логического сообщения может занимать несколько кадров. Первый содержит opcode `0x1` для текста или `0x2` для двоичных данных. Следующие используют `0x0`, последний выставляет `FIN=1`. UTF-8 проверяется для всего текстового сообщения, поскольку символ может пересекать границу кадров. Границы TCP-сегментов не определяют границы кадров.

Управляющие кадры `0x8` Close, `0x9` Ping и `0xA` Pong занимают до 125 байтов payload и приходят с `FIN=1`. Они могут вклиниваться между фрагментами. В примере сервер отвечает немаскированным Pong с данными `p`, если ранее не получил Close, и собирает одно сообщение `Привет`. Каждый кадр клиента маскируется, включая управляющие. Маскирование относится к формату передачи, конфиденциальность обеспечивает TLS. [RFC 6455, §5](https://www.rfc-editor.org/rfc/rfc6455.html#section-5)

---

<a id="q4"></a>

## Q4. Чем WebSocket отличается от HTTP Long Polling, SSE и gRPC Streaming?

```text
Продукту нужны браузерная лента обновлений, чат с частыми командами с обеих сторон и внутренний RPC с независимыми потоками в обе стороны. В браузере доступен EventSource, внутренние клиенты поддерживают native gRPC по HTTP/2. Как сопоставить эти требования с WebSocket, long polling, SSE и режимами gRPC streaming?
```

WebSocket даёт двусторонний обмен сообщениями по открытому соединению. SSE доставляет поток событий сервер→клиент по HTTP; браузерный `EventSource` пытается переподключаться автоматически. Long polling завершает HTTP-запрос при появлении данных, затем клиент отправляет следующий запрос.

У gRPC есть server streaming, client streaming и bidirectional streaming поверх HTTP/2. Поэтому «gRPC streaming всегда full-duplex» неточно. Для браузера доступность конкретного режима зависит от клиента и прокси. Для внутреннего двустороннего RPC подходит gRPC bidirectional streaming. Для браузерной ленты без частых клиентских команд подходит EventSource, если промежуточные узлы пропускают поток без неприемлемой буферизации. Чат с частыми командами и ответами в обе стороны выигрывает от одного WebSocket. При long polling каждый выданный ответ требует следующего запроса. [gRPC, Core concepts](https://grpc.io/docs/what-is-grpc/core-concepts/), [WHATWG, Server-sent events](https://html.spec.whatwg.org/multipage/server-sent-events.html)

---

<a id="q5"></a>

## Q5. Что такое STOMP и зачем он нужен поверх WebSocket?

```text
Браузер и сервер уже обмениваются WebSocket-сообщениями. Теперь интерфейс должен подписываться на комнату, отменять подписку и при поддержке брокера подтверждать получение. Какую часть контракта добавляет STOMP 1.2 и откуда берутся гарантии доставки?
```

WebSocket определяет обмен сообщениями, но не задаёт темы, подписки и подтверждения доставки. Текстовый протокол STOMP добавляет команды `SEND`, `SUBSCRIBE`, `UNSUBSCRIBE`, `ACK`/`NACK`, транзакции и destination-адресацию. STOMP может работать поверх WebSocket и других транспортов.

Реальные гарантии зависят от брокера. Встроенный simple broker Spring поддерживает только часть STOMP; подтверждения и сохранность сообщений не появляются автоматически от выбора STOMP. Для простого двустороннего канала STOMP может быть лишним.

---

<a id="q6"></a>

## Q6. Какие команды определяет STOMP?

```text
Брокер поддерживает STOMP 1.2 и ручное подтверждение. Клиент открывает сессию, регистрирует подписку с id=s1, получает сообщение, подтверждает его и отменяет подписку. Кто отправляет каждую команду и какие идентификаторы она использует?
```

Клиент открывает STOMP-сессию, управляет подпиской и отправляет сообщения. Брокер сообщает о готовности сессии, доставляет сообщения и подтверждает обработку команд по запросу.

**Команды клиента:**

| Команда | Описание |
|---|---|
| `CONNECT` / `STOMP` | Открытие сессии. В STOMP 1.2 передаются `accept-version` и `host`. `login`, `passcode` и `heart-beat` зависят от конфигурации |
| `DISCONNECT` | Корректное закрытие сессии |
| `SUBSCRIBE` | Подписка на destination с заданным клиентом `id`, уникальным в пределах соединения |
| `UNSUBSCRIBE` | Отмена подписки по `id` |
| `SEND` | Отправка сообщения на destination |
| `ACK` | Подтверждение по `id` из заголовка `ack` кадра `MESSAGE` в ручном режиме |
| `NACK` | Негативное подтверждение |
| `BEGIN` / `COMMIT` / `ABORT` | Транзакции |

**Команды сервера/брокера:**

| Команда | Описание |
|---|---|
| `CONNECTED` | Ответ на `CONNECT` или `STOMP` |
| `MESSAGE` | Доставка подписчику с заголовками `subscription` и `message-id` |
| `RECEIPT` | Подтверждение обработки (если клиент послал `receipt` заголовок) |
| `ERROR` | Ошибка протокола или обработки. После этого кадра сервер закрывает соединение |

После `SUBSCRIBE id:s1` кадр `MESSAGE` содержит `subscription:s1`. При `ack:client-individual` сервер также передаёт, например, `ack:a42`. Клиент отвечает `ACK id:a42` и отменяет подписку через `UNSUBSCRIBE id:s1`. В режиме `ack:client` подтверждение накопительное для подписки. `RECEIPT` относится к обработке команды сервером. Подтверждение конечного потребителя и сохранность данных задаются отдельно. При штатном выходе клиент может послать `DISCONNECT` с `receipt`, дождаться `RECEIPT` и закрыть транспорт. [STOMP 1.2](https://stomp.github.io/stomp-specification-1.2.html#Client_Frames)

---

<a id="q7"></a>

## Q7. Как устроен фрейм STOMP?

```text
Входной STOMP 1.2 кадр в UTF-8, \0 обозначает один байт 0x00:
SEND
destination:/app/chat
content-type:application/json
content-length:35

{"text":"Привет, WebSocket!"}\0
В каких единицах декодер отмеряет тело, где проходит его граница и что проверяется следом?
```

В STOMP 1.2 сначала идут команда и построчные заголовки `key:value`, за ними пустая строка и тело, если оно есть. В конце кадра обязателен байт `0x00`; в листинге `\0` обозначает этот байт. Тело может быть текстом или бинарными данными.

В примере после пустой строки идут 29 символов JSON. Шесть кириллических букв занимают по два байта, остальные 23 символа по одному. Тело занимает 35 байтов, следующий байт (36-й от начала тела) должен быть `0x00`. При наличии `content-length` декодер читает ровно указанное число байтов, затем проверяет терминатор. Внутренний нулевой байт в таком теле допустим. Без `content-length` первый нулевой байт завершает кадр. Визуальная длина строки подходит для подсчёта лишь у однобайтовых символов. Например, текст `Привет` занимает 12 байтов в UTF-8. [STOMP 1.2, Content-Length](https://stomp.github.io/stomp-specification-1.2.html#Header_content-length)

---

<a id="q8"></a>

## Q8. Как настроить WebSocket в Spring без STOMP?

```text
Spring MVC 6.2.19. Нужен нативный endpoint /ws с обменом текстом, без STOMP и HTTP fallback. Браузерное приложение работает на https://app.example.org. Какая конфигурация зарегистрирует обработчик и ограничит Origin?
```

Для raw WebSocket в Spring MVC используют `@EnableWebSocket`, `WebSocketConfigurer` и `WebSocketHandler`. В примере `handler` передаётся как зарегистрированный бин, например наследник `TextWebSocketHandler`. Обработчик регистрируют на нужный путь, а список Origin задают по аудитории сервиса. SockJS добавляют только если нужен HTTP fallback.

```java
@Configuration
@EnableWebSocket
class WsConfig implements WebSocketConfigurer {
    private final WebSocketHandler handler;

    WsConfig(WebSocketHandler handler) { this.handler = handler; }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(handler, "/ws")
                .setAllowedOrigins("https://app.example.org");
    }
}
```

Такой handler получает сообщения напрямую. Для маршрутизации STOMP применяют отдельную конфигурацию из Q11.

---

<a id="q9"></a>

## Q9. Что такое `WebSocketHandler` и его методы?

```text
Spring MVC 6.2.19. После успешного handshake клиент отправил текст и штатно закрыл соединение. В другой попытке процесс сервера аварийно завершился. Какие callbacks WebSocketHandler ожидаются в обоих случаях?
```

`WebSocketHandler` получает callbacks при установлении соединения, поступлении сообщений, транспортной ошибке и обнаруженном закрытии. `afterConnectionEstablished` вызывается после handshake. `handleTransportError` бывает только при ошибке; фиксированной последовательности «сообщение → ошибка → закрытие» нет.

Для первого соединения при нормальном ходе вызываются `afterConnectionEstablished`, `handleMessage` и `afterConnectionClosed`. Транспортная ошибка в этом сценарии отсутствует.

Обычно расширяют `TextWebSocketHandler`. Если сессии хранятся в общем реестре, он должен поддерживать конкурентный доступ. При аварийном завершении процесса `afterConnectionClosed` не гарантирован. Spring не обещает отдельный поток на каждую сессию или сообщение: модель зависит от контейнера и способа обработки.

---

<a id="q10"></a>

## Q10. Что такое `WebSocketSession` и как отправить сообщение?

```text
Spring MVC 6.2.19. Два фоновых задания отправляют TextMessage в одну стандартную WebSocketSession. Оба видят isOpen() == true. Что нужно учесть при конкурентной отправке и закрытии сессии?
```

`WebSocketSession` представляет одно соединение. `sendMessage(new TextMessage(payload))` отправляет текст; `BinaryMessage` отправляет байты. `getAttributes()` содержит атрибуты, переданные при handshake, а `isOpen()` показывает состояние на момент проверки.

Конкурентные отправки в одну сессию сериализуют, например через `ConcurrentWebSocketSessionDecorator`. Одна проверка `isOpen()` не исключает закрытия соединения сразу после неё, поэтому ошибки отправки тоже обрабатывают. При штатном закрытии сторона посылает Close. Получатель отвечает Close, если ещё не отправил свой. После отправки Close новые кадры данных отправлять нельзя. Код 1006 обозначает локально обнаруженное аномальное завершение и зарезервирован для отчёта приложению. В Close-кадр его не помещают. [RFC 6455, §5.5.1 и §7.4](https://www.rfc-editor.org/rfc/rfc6455.html#section-5.5.1)

---

<a id="q11"></a>

## Q11. Как настроить STOMP поверх WebSocket в Spring Boot?

```text
Приложение Spring Boot 3.5.x на servlet-стеке. Браузер открывает /ws, посылает STOMP SEND /app/hello и подписывается на /topic/greetings. Достаточно локального брокера, fallback не требуется. Какую роль играет каждый из трёх путей в конфигурации?
```

В servlet-стеке Spring Boot 3.5.x STOMP broker messaging включают через `@EnableWebSocketMessageBroker` и `WebSocketMessageBrokerConfigurer`. `enableSimpleBroker("/topic", "/queue")` обслуживает брокерные destination, а `setApplicationDestinationPrefixes("/app")` направляет `SEND /app/...` в методы `@MessageMapping`. В `registerStompEndpoints` задают адрес handshake.

```java
@Configuration
@EnableWebSocketMessageBroker
class StompConfig implements WebSocketMessageBrokerConfigurer {
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic", "/queue");
        registry.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOrigins("https://app.example.org");
    }
}
```

SockJS через `.withSockJS()` добавляют при необходимости fallback. Origin `*` в защищённом сервисе требует отдельного обоснования.

---

<a id="q12"></a>

## Q12. Как работает `@MessageMapping` и `@SendTo`?

```text
Spring MVC 6.2.19. Префиксы приложения и брокера: /app и /topic. Клиент шлёт SEND /app/hello с именем Ada. Метод @MessageMapping("/hello") возвращает Greeting("Hello, Ada"). В одном запуске есть @SendTo("/topic/greetings"), во втором этой аннотации нет. В какие destination публикуется результат?
```

`@MessageMapping("/hello")` обрабатывает STOMP `SEND /app/hello`. Возвращённый результат Spring преобразует в сообщение и отправляет через brokerChannel. `@SendTo("/topic/greetings")` задаёт адрес явно; без этой аннотации адрес по умолчанию выводится из входящего destination с префиксом `/topic`.

```java
@MessageMapping("/hello")
@SendTo("/topic/greetings")
Greeting greeting(HelloMessage message) {
    return new Greeting("Hello, " + message.name());
}

record HelloMessage(String name) {}
record Greeting(String text) {}
```

Если есть подписчик на `/topic/greetings`, он получит результат с текстом `Hello, Ada` в первой конфигурации. Во второй Spring публикует в `/topic/hello`. [Spring Framework 6.2.19, Annotated Controllers](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/websocket/stomp/handle-annotations.adoc)

`@SendToUser` выбирают для ответа в user destination. Метод с `void` тоже может отправить сообщение вручную через `SimpMessagingTemplate`.

---

<a id="q13"></a>

## Q13. Чем `@SubscribeMapping` отличается от `@MessageMapping`?

```text
Spring MVC 6.2.19. Префикс приложения /app, simple broker обслуживает /topic.
В начале каждого из двух запусков на /topic/state подписан только B. У A нет подписок, в том числе на /topic/state.
A отправляет SUBSCRIBE /app/snapshot. Метод @SubscribeMapping("/snapshot") возвращает один снимок.
В первом запуске у метода нет @SendTo, во втором стоит @SendTo("/topic/state"). Других отправок нет.
Кто получит снимок в каждом запуске и какую команду обрабатывает @MessageMapping?
```

`@SubscribeMapping` обрабатывает STOMP `SUBSCRIBE`. Если метод возвращает значение без `@SendTo`, Spring отправляет его прямо подписавшейся сессии, минуя брокер. Это удобно для начального снимка состояния. В примере без аннотации снимок получает A, а ранее зарегистрированный подписчик B ничего не получает. С `@SendTo("/topic/state")` результат публикуется через брокер, поэтому его получает B. Запрос `SUBSCRIBE /app/snapshot` сам по себе не регистрирует долгоживущую брокерную подписку на `/topic/state`. Если бы A заранее подписался и на `/topic/state`, во втором запуске снимок получили бы оба клиента. [Spring, @SubscribeMapping](https://docs.spring.io/spring-framework/reference/web/websocket/stomp/handle-annotations.html#subscribemapping)

`@MessageMapping` обрабатывает `SEND`; его возвращённое значение обычно публикуется через brokerChannel. Отдельную отправку из метода можно сделать и через `SimpMessagingTemplate`, поэтому слово «всегда» для всех действий метода здесь не подходит.

---

<a id="q14"></a>

## Q14. Как отправить сообщение конкретному пользователю через `@SendToUser`?

```text
Spring MVC 6.2.19. Simple broker обслуживает /topic и /queue, префикс пользовательских адресов /user. Сессии S1 и S2 имеют Principal с именем ada и подписаны на /user/queue/messages. S1 отправляет запрос, метод возвращает результат с @SendToUser("/queue/messages"). Кто получит результат при broadcast=true и broadcast=false и что изменится для анонимной сессии с такой же разрешённой подпиской?
```

Клиент подписывается на логический адрес `/user/queue/messages`. `@SendToUser("/queue/messages")` направляет результат в user destination; Spring преобразует его в адрес конкретной сессии или сессий пользователя. Например, стандартный резолвер переводит подписку S1 в `/queue/messages-userS1`, а S2 в `/queue/messages-userS2`. Брокер с одним префиксом `/topic` эти адреса не обслужит.

Для именованного `Principal` доставка по умолчанию может охватывать несколько его сессий. `@SendToUser(broadcast = false)` ограничивает ответ исходной сессией. Анонимная WebSocket-сессия тоже может получить ответ через user destination; для неё доставка фактически ограничена этой сессией. Аннотация не заменяет проверку прав на отправку и подписку.

---

<a id="q15"></a>

## Q15. Как отправить сообщение из сервиса вне контроллера через `SimpMessagingTemplate`?

```text
Spring MVC 6.2.19. Simple broker обслуживает /topic и /queue, префикс пользовательских адресов /user. Планировщик получает событие без входящего STOMP сообщения. Публичные уведомления читают подписчики /topic/notifications, личные читает пользователь ada через /user/queue/alerts. Как сервис отправит каждый тип уведомления?
```

Для отправки из планировщика, обработчика события БД или Kafka используют бин `SimpMessagingTemplate`. Входящий вызов `@MessageMapping` для этого не нужен.

- `convertAndSend("/topic/...", payload)` публикует сообщение для подписчиков топика.
- `convertAndSendToUser(username, "/queue/...", payload)` использует имя `Principal` и механизм пользовательских адресов из Q14.

```java
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    // Отправка всем подписчикам топика
    public void publishToAll(String event) {
        messagingTemplate.convertAndSend("/topic/notifications", event);
    }

    // Отправка конкретному пользователю
    public void notifyUser(String username, String event) {
        messagingTemplate.convertAndSendToUser(username, "/queue/alerts", event);
    }
}

// Из другого сервиса или планировщика используется тот же template.
```

---

<a id="q16"></a>

## Q16. Что такое SockJS и когда его использовать?

```text
Тестовая сеть пропускает обычные HTTP-запросы к серверу, но не даёт установить WebSocket. Команде нужен тот же прикладной обмен в браузере. Что потребуется на клиенте и сервере для SockJS и какой трафик изменится?
```

SockJS даёт WebSocket-подобный API и, когда WebSocket недоступен, использует HTTP streaming или polling. Для fallback нужна поддержка и на сервере (`withSockJS()`), и у клиента (`SockJS`). Библиотека полезна при ограничениях браузера или прокси, но дополнительные HTTP-запросы могут потребовать отдельной настройки маршрутизации.

Клиент сначала запрашивает `/info`, затем выбирает доступный транспорт. SockJS не гарантирует подключение при любом сетевом запрете. Его собственный API соединения не следует путать с командами `subscribe` и `send` библиотеки STOMP, которую можно положить поверх SockJS.

---

<a id="q17"></a>

## Q17. Как SockJS выбирает WebSocket, HTTP streaming и polling?

```text
Клиент SockJS 1.6.1 получил успешный /info. WebSocket недоступен, разрешены xhr-streaming и xhr-polling. Какие данные отличат фактически выбранный транспорт и что произойдёт с уже открытой сессией при потере связи?
```

Клиент SockJS 1.6.1 запрашивает `/info` и строит список пригодных разрешённых транспортов. При попытках подключения обычно сначала выбирается WebSocket, затем подходящие HTTP-транспорты. При XHR streaming ответ на запрос `/xhr_streaming` держится открытым для нескольких сообщений. При XHR polling клиент повторяет запрос `/xhr` после завершения ответа. При потере уже открытой сессии приложение создаёт новое соединение и восстанавливает прикладное состояние. Fallback при установлении соединения не переносит подписки в новую сессию. [SockJS Client 1.6.1, выбор транспорта](https://github.com/sockjs/sockjs-client/blob/v1.6.1/lib/main.js)

Фиксированный список «websocket → xhr-streaming → iframe-eventsource → ...» не является универсальным порядком для всех браузеров. Для диагностики смотрят фактические запросы браузера и настройки SockJS, а не выводят транспорт только из User-Agent.

---

<a id="q18"></a>

## Q18. Чем отличается простой (in-memory) брокер от внешнего STOMP-брокера?

```text
Два экземпляра Spring. Подписчик подключён к A, событие публикуется на B. Нужны доставка активному подписчику и ручные ACK. Как изменится поведение при переходе от simple broker к relay и какие гарантии всё ещё надо задавать отдельно?
```

Spring simple broker хранит подписки в памяти одного экземпляра и поддерживает ограниченную часть STOMP. Он не реплицирует подписки между экземплярами и не обрабатывает протокольные ACK и receipts для клиентских команд. Внешний STOMP broker relay передаёт сообщения отдельному брокеру и помогает доставлять их клиентам разных экземпляров.

В примере A не получит публикацию из локального брокера B. При общей брокерной подписке через relay доставка активному подписчику возможна независимо от узла. При ручных ACK режим подтверждения согласуют с брокером. [Spring Framework, External Broker](https://docs.spring.io/spring-framework/reference/web/websocket/stomp/handle-broker-relay.html)

Персистентность, TTL, DLQ и подтверждения зависят от продукта, назначения и настройки брокера: сам вызов `enableStompBrokerRelay` их не включает. Redis Pub/Sub может решать задачу fan-out иначе, но это не STOMP broker relay и не гарантия сохранности.

---

<a id="q19"></a>

## Q19. Как настроить RabbitMQ как внешний STOMP-брокер в Spring?

```text
Spring Framework 6.2.19, RabbitMQ 4.2. Браузер подключается к /ws приложения, приложение публикует события и обслуживает клиентские подписки. Адрес RabbitMQ rabbitmq.internal:61613, для relay выданы отдельные клиентские и системные учётные данные. Как связать эти компоненты?
```

Для RabbitMQ STOMP relay нужен включённый плагин `rabbitmq_stomp` и доступный STOMP listener. В Spring настраивают `enableStompBrokerRelay(...)`, host, порт и учётные данные; порт 61613 распространён, но не обязателен.

```java
registry.enableStompBrokerRelay("/topic", "/queue")
        .setRelayHost("rabbitmq.internal")
        .setRelayPort(61613)
        .setClientLogin(clientLogin)
        .setClientPasscode(clientPasscode)
        .setSystemLogin(systemLogin)
        .setSystemPasscode(systemPasscode);
```

Relay общается с RabbitMQ по STOMP, а не через `spring-amqp`. Для поддержки TCP соединений Spring указывает зависимости Reactor Netty/Netty; состав зависимостей конкретной сборки проверяют перед добавлением своих. Берите обе пары учётных данных из конфигурации окружения. Клиентская пара применяется к TCP-соединениям relay, открываемым для WebSocket-клиентов. Системная пара требуется для отдельного соединения, по которому приложение публикует события. Браузер аутентифицируется в приложении. Relay подставляет свои `login` и `passcode` при подключении брокера. [Spring Framework 6.2.19, Connecting to a Broker](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/websocket/stomp/handle-broker-relay-configure.adoc), [RabbitMQ 4.2 STOMP](https://www.rabbitmq.com/docs/4.2/stomp)

---

<a id="q20"></a>

## Q20. Почему масштабирование WebSocket сложнее, чем REST? Как решается проблема sticky sessions?

```text
Один клиент держит нативный WebSocket на экземпляре A, событие возникает на B. Оба видят общий брокер, сеансовое состояние доступно любому узлу. Вторая группа клиентов пользуется HTTP fallback SockJS с локальными сессиями. Где нужна привязка запросов и что меняется при падении A?
```

Открытое WebSocket-соединение уже привязано к одному экземпляру: балансировщик выбирает узел при подключении и не перенаправляет каждый фрейм. События, возникшие на других узлах, доставляют через общий брокер или другую шину; пропущенные события после обрыва требуют буфера, replay или нового снимка данных.

Sticky sessions нужны, если состояние сохраняется только на узле между подключениями, или при SockJS HTTP fallback, где несколько запросов должны попасть к одному обработчику. Для нативного WebSocket с общим брокером sticky обычно не требуется. При падении узла соединение оборвётся в любом случае; клиент должен переподключиться.

---

<a id="q21"></a>

## Q21. Как работает pub/sub через внешний брокер при горизонтальном масштабировании?

```text
Spring STOMP relay на A и B подключён к одному RabbitMQ 4.2. Клиент на A уже подписан на /topic/prices.
B публикует цену 10 при активной подписке, затем цену 11 после отключения клиента.
В первом опыте временная очередь уже удалена к моменту второй публикации. Во втором заранее создана долговечная подписка с auto-delete:false.
Клиент возвращается с теми же destination и id. Других потребителей, истечения срока сообщений и перезапуска брокера нет.
Каким путём приходит первая цена и в каком опыте можно получить вторую после возвращения?
```

Spring STOMP broker relay устанавливает TCP-соединение к брокеру от имени каждой клиентской WebSocket-сессии и отдельное системное соединение для сообщений приложения. Сообщения передаются брокеру, а он доставляет их по подпискам через нужные экземпляры Spring. Это не безусловная рассылка «каждому инстансу».

В примере публикация с B идёт по системному соединению B. RabbitMQ направляет её по подписке в клиентское TCP-соединение relay на A, затем A отправляет сообщение в WebSocket. Активная подписка на RabbitMQ `/topic/prices` и персистентность публикации решают разные задачи. Для накопления во время отключения нужна конфигурация подписки и очереди, которая сохраняет сообщение в этот период. [RabbitMQ 4.2, STOMP Destinations](https://www.rabbitmq.com/docs/4.2/stomp#topic-destinations)

В первом опыте у брокера нет очереди для второй цены. Новая подписка пропущенную публикацию не вернёт. Во втором очередь продолжает принимать сообщения. Для долговечной подписки клиент до отключения и после нового `CONNECTED` отправляет один и тот же кадр (обозначение `\0` соответствует байту NUL).

```text
SUBSCRIBE
destination:/topic/prices
id:prices-ada
durable:true
auto-delete:false

\0
```

При возврате клиент читает цену 11 из сохранившейся очереди. Если нужно пережить ещё и рестарт брокера, проверьте долговечность очереди и публикацию с `persistent:true`. Подтверждение обработки потребителем решает отдельную задачу. [RabbitMQ 4.2, Durable Topic Subscriptions](https://www.rabbitmq.com/docs/4.2/stomp#durable-topic-subscriptions)

---

<a id="q22"></a>

## Q22. Как защитить WebSocket-соединение: Origin, аутентификация, Spring Security?

```text
Spring Security 6.5, браузерный клиент и защищённые STOMP destination. В режиме A пользователь уже аутентифицирован на HTTP handshake. В режиме B пользователь предъявляет Bearer-токен в STOMP CONNECT. Отдельную политику CSRF считают выполненной в обоих режимах. В режиме B HTTP-конфигурация разрешает handshake с доверенного Origin до предъявления токена. Только роль USER вправе посылать SEND /app/chat и SUBSCRIBE /topic/chat. Где устанавливается личность и где проверяются права?
```

У WebSocket два участка защиты. На HTTP handshake работают аутентификация Spring Security и проверка `Origin`; при уже аутентифицированном запросе Spring связывает `Principal` с WebSocket/STOMP-сессией. Браузерный Same-Origin Policy сам по себе WebSocket не защищает.

Для STOMP авторизуют `CONNECT` по типу сообщения и состоянию аутентификации. Для `SEND` и `SUBSCRIBE` правила дополнительно учитывают destination. В Spring Security 6.5 используют `@EnableWebSocketSecurity` и `AuthorizationManager<Message<?>>`. Если приложение передаёт JWT в STOMP CONNECT, его нужно явно проверять в `ChannelInterceptor` и устанавливать пользователя через `StompHeaderAccessor.setUser` на `CONNECT`. Этот интерцептор должен отработать до авторизации Spring Security. Браузерный `WebSocket` API не позволяет приложению задать произвольный HTTP-заголовок handshake через конструктор. [Spring Framework, Token Authentication](https://docs.spring.io/spring-framework/reference/web/websocket/stomp/authentication-token-based.html) Настройка Origin не заменяет проверку токена и прав.

Пример правил для входящего канала. Здесь `messages` имеет тип `MessageMatcherDelegatingAuthorizationManager.Builder`, а константы импортированы из `SimpMessageType`. В режиме B к этому моменту интерцептор уже проверил токен.

```java
return messages
        .simpTypeMatchers(CONNECT, DISCONNECT, UNSUBSCRIBE, HEARTBEAT).authenticated()
        .simpMessageDestMatchers("/app/chat").hasRole("USER")
        .simpSubscribeDestMatchers("/topic/chat").hasRole("USER")
        .anyMessage().denyAll()
        .build();
```

Так пользователь может читать топик, но публикует только через прикладной обработчик. Если HTTP-фильтр потребует аутентификацию уже при handshake в режиме B, до `CONNECT` дело не дойдёт. [Spring Security 6.5, авторизация сообщений](https://docs.spring.io/spring-security/reference/6.5/servlet/integrations/websocket.html)

---

<a id="q23"></a>

## Q23. Как защищать WebSocket от cross-site запросов и можно ли использовать CSRF-токен в STOMP?

```text
Spring Security 6.5 с @EnableWebSocketSecurity, аутентификация по cookie. Браузер может приложить cookie к handshake. Приложение обслуживает доверенный Origin и принимает STOMP CONNECT. Какие проверки нужны на обоих этапах и подходит ли Sec-WebSocket-Key на роль CSRF-токена?
```

`Sec-WebSocket-Key` не является CSRF-токеном: значение открыто и подтверждает поддержку протокола. Браузер может приложить cookie сессии к handshake с чужого сайта, а WebSocket не наследует обычную защиту Same-Origin Policy. Поэтому сервер ограничивает допустимые Origin.

Настоящий CSRF-токен использовать можно. В Spring Security для STOMP по умолчанию требуется токен в заголовке `CONNECT`; его передаёт STOMP-клиент после handshake. Это особенно важно при cookie-аутентификации. Схема с Bearer-токеном в CONNECT требует собственного `ChannelInterceptor`, правил авторизации сообщений и явного решения о политике CSRF. Само появление Bearer-токена не меняет требования `@EnableWebSocketSecurity`. [Spring Security 6.5, WebSocket Security](https://docs.spring.io/spring-security/reference/6.5/servlet/integrations/websocket.html) Безопасность не сводится к одному Origin или к отключению CSRF для `/ws/**`.

---

<a id="q24"></a>

## Q24. Как обрабатывать ошибки STOMP на сервере через `@MessageExceptionHandler`?

```text
Spring MVC 6.2.19. Simple broker обслуживает /topic и /queue, префикс пользовательских адресов /user. Один Principal имеет две STOMP-сессии, обе подписаны на /user/queue/errors. Вызванный из S1 @MessageMapping бросил IllegalArgumentException из-за неверного поля. Как сообщить об этом только S1 и чем этот случай отличается от ошибки декодирования STOMP?
```

`@MessageExceptionHandler` перехватывает ошибки методов `@MessageMapping`. Метод можно определить в контроллере или `@ControllerAdvice`. HTTP-статус здесь уже не возвращают: ответ отправляют сообщением, например в user destination.

```java
@MessageExceptionHandler(IllegalArgumentException.class)
@SendToUser(destinations = "/queue/errors", broadcast = false)
public ErrorResponse handleInvalidMessage(IllegalArgumentException ex) {
    return new ErrorResponse("INVALID_INPUT");
}
```

`broadcast=false` отправляет ошибку исходной сессии, а не всем сессиям одного пользователя. Пример возвращает публичный код ошибки приложения. Ошибка декодирования кадра возникает раньше вызова контроллера. На этом уровне обработка относится к протоколу STOMP и может завершиться кадром `ERROR` с закрытием соединения.

---

<a id="q25"></a>

## Q25. Как реализовать автоматическое переподключение на клиенте (JS)?

```text
STOMP 1.2 поверх WebSocket. После сетевого разрыва прежней подписки нет. Клиент применил события одного потока по номер 41 включительно.
Брокер поддерживает RECEIPT для SUBSCRIBE и подтверждает регистрацию. История и живой поток используют общую непрерывную нумерацию.
События становятся доступны в истории по порядку номеров. Каждое событие доступно в истории до его публикации в живой поток. Сервер возвращает верхний номер непрерывного доступного префикса и позволяет читать историю по диапазону.
После подтверждения регистрации новые публикации доставляются по исправному соединению. Живые события могут прийти во время чтения истории.
Как восстановить подписку и данные без пропуска или повторного применения события?
```

После неожиданного `close` клиент планирует одну попытку с ограниченным backoff и jitter. Событие `open` означает готовность WebSocket. Клиент посылает `CONNECT`, ждёт `CONNECTED` и заново отправляет `SUBSCRIBE` с заголовком `receipt`. Обработчик уже готов буферизовать живые сообщения.

Дождавшись соответствующего `RECEIPT`, клиент запрашивает верхнюю границу истории. События, опубликованные до регистрации, уже доступны в истории и входят в непрерывный префикс. Публикации после подтверждения приходят через живую подписку. Событие, опубликованное между регистрацией и подтверждением, к моменту чтения границы также доступно в истории.

Пусть граница равна 45. Клиент применяет 42–45, затем разбирает буфер по номерам. Повтор 45 отбрасывает, 46 применяет один раз. Если вместо 46 пришло 47, курсор остаётся на 45 до восстановления пропуска. При истекшей истории нужен снимок с версией и продолжение после неё. Если живой поток может терять события при открытом соединении, нужна дополнительная сверка позиции с сервером: без следующего события клиент не обнаружит пропуск по номеру. Для восстановления после перезапуска эффект события и курсор сохраняют согласованно.

Если зафиксировать границу 45 до регистрации подписки, событие 46 может выйти до её активации и не попасть ни в один канал. Без подтверждения готовности нужен другой механизм, например серверная подписка с курсором. `RECEIPT` подтверждает обработку команды брокером. Порядок записи в историю и публикации обеспечивает приложение. [STOMP 1.2, RECEIPT](https://stomp.github.io/stomp-specification-1.2.html#RECEIPT)

Обработчики `onerror` и `onclose` могут сработать для одного сбоя, поэтому нельзя планировать два таймера. При намеренном закрытии приложения reconnect не запускают. Готовый STOMP-клиент с поддержкой reconnect и heartbeat часто проще собственного цикла; его конкретные настройки сверяют с версией библиотеки.

---

<a id="q26"></a>

## Q26. Как работает heartbeat в STOMP и как его настроить в Spring?

```text
STOMP 1.2. Клиент отправил CONNECT с heart-beat:10000,20000. Брокер вернул CONNECTED с heart-beat:5000,0. Прикладных сообщений нет. В каком направлении согласован heartbeat и чему равен его интервал? Что нужно настроить для heartbeat у Spring simple broker?
```

STOMP согласует heartbeat в `CONNECT` и `CONNECTED`: первая величина пары означает возможность отправлять, вторая означает желание получать. Для направления клиент→сервер ненулевой интервал равен `max(client_send, server_receive)`; если хотя бы одна величина равна нулю, heartbeat в этом направлении нет. Обратное направление рассчитывают отдельно.

Для Spring simple broker heartbeat нужен `TaskScheduler`; наличие готового scheduler bean зависит от используемой конфигурации. У STOMP broker relay системное соединение и heartbeat настраиваются отдельно. В примере клиент не посылает heartbeat, поскольку брокер указал нулевое пожелание получать. Для направления брокер→клиент согласованный интервал равен `max(5000, 20000) = 20000` мс. По STOMP при отсутствии других данных отправитель передаёт EOL. Получатель учитывает допуск на задержки. Таймер WebSocket Ping/Pong относится к другому уровню, а STOMP heartbeat проходит в данных WebSocket. [STOMP 1.2, Heart-beating](https://stomp.github.io/stomp-specification-1.2.html#Heart-beating)

В Spring Framework 6.2.19 simple broker принимает `setTaskScheduler` и `setHeartbeatValue(new long[]{5000, 0})`. Встроенный scheduler можно внедрить через `@Lazy`, чтобы избежать цикла инициализации. `enableSimpleBroker` и `enableStompBrokerRelay` не включают вместе для одних и тех же destination. [Spring Framework 6.2.19, Simple Broker](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/websocket/stomp/handle-simple-broker.adoc)

С парой `5000,0` simple broker планирует проверки с задержкой 5 с между запусками. Для этой сессии проверка отправляет heartbeat, когда с последней записи прошло строго больше 20 с. Момент первой отправки зависит от фазы проверки. Сама задача heartbeat не обновляет `lastWriteTime`, поэтому после превышения порога heartbeat может уйти на нескольких последовательных проверках. Перед настройкой idle timeout измерьте интервалы между фактическими исходящими байтами на соединении с тем же транспортом и прокси. [Spring Framework 6.2.19, SimpleBrokerMessageHandler](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-messaging/src/main/java/org/springframework/messaging/simp/broker/SimpleBrokerMessageHandler.java#L519)

Для SockJS в этой версии обработчик отключает собственный heartbeat сессии при `CONNECTED`, если второе число `heart-beat` больше нуля. У `5000,0` эта ветка не срабатывает, хотя согласовано направление к клиенту. Частота SockJS heartbeat зависит от активности транспорта: отправка данных может сдвигать его таймер. [Spring Framework 6.2.19, StompSubProtocolHandler](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-websocket/src/main/java/org/springframework/web/socket/messaging/StompSubProtocolHandler.java#L644-L662), [AbstractSockJsSession](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-websocket/src/main/java/org/springframework/web/socket/sockjs/transport/session/AbstractSockJsSession.java#L225)

---

<a id="q27"></a>

## Q27. Как работает WebSocket в Spring WebFlux (реактивный стек)?

```text
Spring WebFlux 6.2.19 на Reactor Netty. Endpoint /echo принимает текстовые сообщения и должен вернуть каждое в той же сессии. Как связать входящий и исходящий потоки и какое завершение должен отражать Mono<Void>?
```

В Spring WebFlux обработчик реализует `org.springframework.web.reactive.socket.WebSocketHandler`: `handle(WebSocketSession)` возвращает `Mono<Void>`, отражающий завершение работы сессии. `session.receive()` даёт `Flux<WebSocketMessage>`, а `session.send(Publisher<WebSocketMessage>)` отправляет исходящий поток.

```java
@Override
public Mono<Void> handle(WebSocketSession session) {
    Flux<WebSocketMessage> replies = session.receive()
            .map(message -> session.textMessage(message.getPayloadAsText()));
    return session.send(replies);
}
```

Для входящего текста `hello` обработчик отдаёт `hello` в этот же WebSocket. Возвращаемый publisher связывает чтение и отправку. Отдельный `subscribe()` внутри обработчика здесь не требуется. При передаче исходного pooled payload через асинхронную границу учитывают владение буфером. В примере текст читается при обработке входящего сообщения и создаётся новое исходящее сообщение. [Spring Framework, WebFlux WebSocket](https://docs.spring.io/spring-framework/reference/web/webflux-websocket.html)

Свяжите путь с обработчиком через `SimpleUrlHandlerMapping`. В конфигурации WebFlux с `WebSocketHandlerAdapter` метод ниже получает бин реактивного обработчика. Порядок −1 даёт маршруту приоритет перед стандартным отображением контроллеров с порядком 0.

```java
@Bean
SimpleUrlHandlerMapping echoMapping(WebSocketHandler echo) {
    return new SimpleUrlHandlerMapping(Map.of("/echo", echo), -1);
}
```

На Reactor Netty I/O обычно обрабатывается event loop, но WebFlux поддерживает и другие серверы. Блокирующую работу выносят с I/O-потоков. Backpressure внутри Reactor не заставляет удалённого WebSocket-отправителя замедлиться: буферы и политика перегрузки остаются задачей приложения.

---

<a id="q28"></a>

## Q28. Что такое `WebSocketHandler` в WebFlux и как он отличается от servlet-версии?

```text
Переносится текстовый endpoint со Spring MVC на Spring WebFlux 6.2.19. Раньше обработчик реагировал на callbacks и отправлял ответы через servlet WebSocketSession. Какие контракты заменяются и на каком участке действует реактивный backpressure?
```

В servlet-стеке `org.springframework.web.socket.WebSocketHandler` использует callbacks вроде `afterConnectionEstablished` и `handleMessage`. В WebFlux одноимённый интерфейс из `org.springframework.web.reactive.socket` возвращает `Mono<Void>` из `handle(session)` и работает с `Flux` входящих сообщений.

Servlet-контейнер не обязан удерживать отдельный поток на всё время открытого WebSocket-соединения. Реактивный API даёт backpressure между компонентами приложения, но WebSocket-протокол не передаёт demand удалённому отправителю. Конфигурация STOMP broker messaging `@EnableWebSocketMessageBroker` относится к servlet-стеку; WebFlux WebSocket обрабатывают отдельно.

---

<a id="q29"></a>

## Q29. Какие ограничения у WebSocket по количеству соединений и как их обойти?

```text
Нагрузочный стенд: 20 000 соединений держатся без трафика, но при рассылке раз в секунду медленным клиентам растут очереди и off-heap. Какие лимиты и метрики измерить, прежде чем повышать лимит file descriptors или добавлять экземпляры?
```

Каждое открытое соединение занимает file descriptor, память под состояние и буферы, место в лимитах балансировщика. Обработка сообщений тратит CPU и потоки в зависимости от сервера и прикладного кода. Универсальных значений «100 КБ на соединение», «65 536 fd по умолчанию» и обязательного `ulimit -n 1000000` нет.

Ёмкость измеряют нагрузочным тестом на своей конфигурации: число соединений, heap/off-heap, очереди отправки, скорость сообщений, CPU, ошибки и idle timeout. Затем настраивают лимиты ОС/прокси, размер буферов, поведение медленных клиентов и масштабирование. WebFlux может помочь неблокирующей обработке, но не отменяет ограничения памяти и сети.

---

<a id="q30"></a>

## Q30. Как настроить размер буферов и таймауты для WebSocket в Spring?

```text
Spring MVC STOMP 6.2.19. Клиент разбил STOMP-кадр целиком размером 70 КиБ на несколько отдельных WebSocket-сообщений до 16 КиБ. Сервер ограничивает каждое WebSocket-сообщение 32 КиБ, а собранный STOMP-кадр 64 КиБ. Другой клиент медленно читает ответы, третий после handshake молчит 12 с при timeToFirstMessage=10 с. Новых подключений за это время нет. Четвёртый успел прислать одно WebSocket-сообщение с началом STOMP-кадра, декодер сохранил его в буфере. Какие настройки относятся к каждому случаю?
```

В конфигурации Spring STOMP `configureWebSocketTransport` позволяет задать `setMessageSizeLimit`, `setSendBufferSizeLimit`, `setSendTimeLimit` и `setTimeToFirstMessage`. Первый ограничивает собранное входящее STOMP-сообщение, которое может быть разбито на несколько отдельных WebSocket-сообщений. Отдельное WebSocket-сообщение тоже может быть фрагментировано на кадры, как в Q3. Контейнерные 32 КиБ в примере пропускают каждую часть, но собранные 70 КиБ превышают 64 КиБ Spring. Остальные ограничивают исходящую буферизацию/время для медленного клиента и ожидание первого сообщения после handshake.

Эти настройки не являются размером TCP-буфера или универсальными лимитами raw WebSocketHandler. `setSendTimeLimit` проверяется при последующих попытках отправки в перегруженную сессию. Единичную зависшую запись этот механизм может не прервать. Настройки таймаута сетевой записи проверяют отдельно на уровне контейнера. `setTimeToFirstMessage` относится к ожиданию первого сообщения подпротокола, поэтому не задаёт idle timeout активной сессии. [Spring Framework 6.2.19, WebSocketTransportRegistration](https://docs.spring.io/spring-framework/docs/6.2.19/javadoc-api/org/springframework/web/socket/config/annotation/WebSocketTransportRegistration.html)

В Spring 6.2.19 `SubProtocolWebSocketHandler` вызывает `checkSessions()` при установлении нового соединения. Проверки ограничены по частоте. Без новых подключений третья сессия может оставаться открытой и через 12 секунд. Для четвёртой сессии возврат из `handleMessageFromClient` уже отмечает входящую активность, хотя декодер ещё ждёт продолжение. Из этого флага нельзя заключить, что получен полный `CONNECT`. [Реализация Spring 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-websocket/src/main/java/org/springframework/web/socket/messaging/SubProtocolWebSocketHandler.java#L339-L360)

---

<a id="q31"></a>

## Q31. WebSocket в микросервисной архитектуре: service discovery, gateway, routing

```text
Spring Cloud Gateway Server WebFlux 4.3.x, сервис chat обнаруживается через discovery, endpoint /ws. На другом контуре HTTP/1.1 до origin проксирует nginx. Что настраивается при выборе маршрута и handshake и что происходит с маршрутом после установления соединения?
```

Для Spring Cloud Gateway маршрут WebSocket используют со схемой `ws://` либо `lb:ws://` при выборе сервиса через discovery. Gateway выбирает экземпляр при установке соединения; каждый фрейм заново через discovery не маршрутизируется.

Для nginx при WebSocket через HTTP/1.1 нужны HTTP/1.1 на участке к origin и явная передача `Upgrade`/`Connection`. Настройка `proxy_http_version 1.1` делает этот выбор явным, в том числе в nginx до 1.29.7, где версией по умолчанию была HTTP/1.0. `proxy_read_timeout` измеряет промежуток между чтениями от origin. Для поддержания туннеля при простое нужен трафик в этом направлении или подходящий таймаут. [nginx, WebSocket proxying](https://nginx.org/en/docs/http/websocket.html), [Spring Cloud Gateway 4.3, Websocket Routing Filter](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/global-filters.html#the-websocket-routing-filter) Межузловую доставку событий решают брокером или шиной. Sticky требуется при локальном состоянии между подключениями или SockJS HTTP fallback, а не для каждого нативного WebSocket по определению.

---

<a id="q32"></a>

## Q32. WebSocket vs SSE vs Long Polling: детальное сравнение

```text
Дашборд получает только серверные обновления. Браузерный EventSource разобрал событие целиком, включая пустую строку после data. Приложение применило его и сохранило номер 41.

id: 41
data: {"price":10}

Прокси оборвал поток. Тот же EventSource автоматически переподключается. Сервер хранит события 42–45 и умеет отдавать историю строго после указанного номера.
Какой транспорт подходит, что уйдёт в запросе возобновления и с какого события продолжится лента? Сравните с WebSocket и long polling.
```

WebSocket подходит для частого двустороннего обмена. SSE передаёт события сервер→клиент по HTTP, работает и на HTTP/1.1, и на HTTP/2; браузерный EventSource автоматически пытается переподключиться. Long polling повторяет HTTP-запрос после каждого полученного ответа.

Поле SSE `id: 41` задаёт идентификатор события. После пустой строки браузер сохраняет его в состоянии `EventSource`. При автоматическом переподключении этот объект передаёт `Last-Event-ID: 41`, и сервер возвращает 42–45. Номер последнего успешно применённого изменения хранит само приложение. Браузер не ждёт подтверждения прикладной обработки.

Если бы первое событие содержало только `data: {"id":41}`, браузер передал бы JSON обработчику, но не установил бы идентификатор SSE. При пустом исходном идентификаторе заголовка не будет. Если идентификатор уже был, отсутствие поля `id` оставит прежнее значение. Новый объект `EventSource` стартует с пустым идентификатором. Для WebSocket и long polling способ передачи курсора определяет приложение. Ответ HTTP 204 прекращает автоматические переподключения EventSource. [WHATWG, обработка SSE](https://html.spec.whatwg.org/multipage/server-sent-events.html#interpreting-an-event-stream)

Прокси может буферизовать SSE или закрывать idle-соединения, поэтому выбор проверяют на конкретной инфраструктуре.

---

<a id="q33"></a>

## Q33. Мониторинг WebSocket: метрики, количество соединений, health

```text
На одном экземпляре Spring STOMP число открытых сессий почти не изменилось, но выросли ошибки отправки и очередь clientOutboundChannel. Один клиент штатно отключился. Какие показатели искать и как отличить перегрузку от причины менять liveness?
```

Для WebSocket измеряют активные соединения, входящие и исходящие сообщения, ошибки, продолжительность сессий, переполнение буфера отправки и работу брокера. Spring STOMP уже предоставляет `WebSocketMessageBrokerStats`; собственные метрики можно добавить через декоратор обработчика и Micrometer.

`ws.connections.active` может быть именем собственной метрики приложения. Health не должен становиться DOWN после каждого обычного отключения клиента. Readiness отражает способность принимать новые подключения и состояние критичных зависимостей. Liveness проверяет живость процесса. Рост очереди `clientOutboundChannel` и ошибок при стабильном числе сессий даёт повод проверить скорость доставки и состояние буферов. Штатное отключение изменит счётчик сессий, но исправность процесса оценивается отдельно. Если health отражает перегрузку, пороги связывают с измеренной ёмкостью.

---

<a id="q34"></a>

## Q34. WebSocket в Kubernetes: sticky sessions, session affinity, проблемы

```text
В Kubernetes два pod обслуживают нативный WebSocket через Service. Есть общий брокер и переносимое состояние, но отдельный SockJS fallback хранит HTTP-сессию локально. Идёт rolling update, часть клиентов за одним NAT. Что меняет affinity и какой сценарий переживёт удаление pod?
```

Открытое WebSocket-соединение в Kubernetes остаётся на выбранном pod до разрыва. При нативном WebSocket с общим брокером sticky обычно не требуется: после переподключения клиента может принять другой pod. Для SockJS HTTP fallback или состояния, привязанного к экземпляру между запросами, affinity может понадобиться.

При `sessionAffinity: ClientIP` NAT может сосредоточить много клиентов на одном pod. Cookie affinity через ingress применяют, если она нужна. При rolling update приложение и балансировщик должны прекратить направлять новые подключения к завершающемуся pod и дать существующим сессиям время закрыться. `preStop` выполняется в пределах grace period. После разрыва клиент устанавливает новое соединение и восстанавливает подписки. Готовность pod и завершение открытого соединения проверяются отдельно. [Kubernetes, Service Session Affinity](https://kubernetes.io/docs/reference/networking/virtual-ips/#session-affinity), [Pod Termination](https://kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle/#pod-termination-flow)

---

<a id="q35"></a>

## Q35. Бинарные и текстовые фреймы: MessagePack, Protobuf

```text
Клиент и сервер согласовали два режима: UTF-8 JSON и Protobuf. В Spring получен read-only ByteBuffer с position=2 и limit=7. Как выбрать тип WebSocket-сообщения и получить только полезные байты?
```

Text-фреймы WebSocket несут UTF-8, binary-фреймы могут нести произвольные байты. JSON обычно передают текстом; MessagePack, Protobuf и CBOR используют с binary-фреймами по согласованному контракту. Формат выбирают по размеру сообщений, частоте, требованиям к схеме и удобству отладки. MessagePack кодирует типы значений вместе с данными, поэтому карту можно разобрать без отдельного файла схемы. Семантику ключей согласуют участники обмена. Для интерпретации полей Protobuf по номерам и типам нужна согласованная схема, обычно в `.proto`.

Бинарное кодирование не гарантирует конкретный процент экономии или большую скорость для любых данных. Сравнение проводят на реальных payload с учётом сжатия и стоимости сериализации. В Spring явно отправляют `TextMessage` или `BinaryMessage`. При чтении `ByteBuffer` не полагаются на `.array()`: direct и read-only буферы его не поддерживают; читают оставшиеся байты через методы буфера. При `position=2` и `limit=7` копируются пять байтов. Вызов `payload.duplicate()` позволяет читать копией позиции без изменения позиции исходного буфера.

```java
static byte[] remainingBytes(ByteBuffer payload) {
    ByteBuffer view = payload.duplicate();
    byte[] result = new byte[view.remaining()];
    view.get(result);
    return result;
}
```

---

<a id="q36"></a>

## Q36. WebSocket и CDN: почему CDN не кэширует WS, CloudFlare

```text
Браузер подключается к origin через включённый Cloudflare proxy. HTTP/1.1 handshake успешен, после него идут WebSocket-сообщения. Что видят HTTP-кэш и WAF и как проверять причины разрыва простаивающей сессии?
```

Обычный HTTP-кэш CDN не кэширует WebSocket-сообщения. Cloudflare может проксировать WebSocket: начальный HTTP-запрос проходит обработку edge, после установления соединения данные передаются между клиентом и origin. WAF Cloudflare применяет правила к начальному HTTP handshake. После установления обычного проксируемого соединения WAF не инспектирует каждое WebSocket-сообщение. Авторизация прикладных сообщений остаётся на стороне приложения. [Cloudflare, WebSockets](https://developers.cloudflare.com/network/websockets/)

Таймауты и требования к heartbeat проверяют для выбранного CDN и конфигурации. Универсальное правило «Cloudflare закрывает все idle WebSocket ровно через 100 секунд» документально не подтверждено. Исходный IP берут из доверенных заголовков прокси, проверяя цепочку доверия; присланному клиентом `X-Forwarded-For` слепо не доверяют.

---

<a id="q37"></a>

## Q37. Disconnect стратегии: exponential backoff reconnect на клиенте

```text
При n=0 потолок задержки равен 1 с. С каждой следующей попыткой он удваивается до 8 с. Политика full jitter использует Math.random() из [0, 1) и округление вниз до целых миллисекунд. Один сетевой сбой вызывает error и close для одного сокета, пользователь может нажать «Выйти», пока таймер ждёт. Как вычислять диапазон задержки и исключить дублирование попыток?
```

При неожиданном разрыве клиент планирует один reconnect с ограниченным exponential backoff и jitter. Намеренное закрытие отмечают собственным флагом: `wasClean` не всегда отражает намерение приложения. `onerror` и `onclose` могут сработать для одного сбоя, поэтому планировщик не должен создавать два таймера.

В примере потолок для задержки задаётся выражением `min(8000, 1000 × 2ⁿ)`. Full jitter случайно выбирает задержку из полуоткрытого диапазона `[0, cap)` в миллисекундах. При n=0 допустимы 0–999 мс. [AWS, Full Jitter](https://aws.amazon.com/blogs/architecture/exponential-backoff-and-jitter/) Первые четыре потолка составляют 1000, 2000, 4000 и 8000 мс. Обработчик `error` может вести диагностику, а единственная ветка `close` планирует повтор для текущего сокета. При выходе приложение ставит флаг остановки и отменяет уже поставленный таймер. Перед открытием нового сокета callback таймера снова проверяет этот флаг.

```javascript
function retryDelayMs(attempt, random = Math.random) {
    const cap = Math.min(8000, 1000 * 2 ** attempt);
    return Math.floor(random() * cap);
}
```

При `random() = 0.25` первая пауза равна 250 мс, а при `n ≥ 3` пауза равна 2000 мс. Счётчик сбрасывают после восстановления связи по условию приложения, например после успешной синхронизации данных. [WHATWG WebSockets, события соединения](https://websockets.spec.whatwg.org/#feedback-from-the-protocol)

После нового подключения восстанавливают подписки и состояние данных. WebSocket сам не предоставляет `Last-Event-ID`; для replay приложение задаёт собственный курсор или запрашивает свежий снимок. Политика предельного числа попыток зависит от продукта: фоновый reconnect возможен, но пользователь должен видеть состояние связи.

---

<a id="q38"></a>

## Q38. Тестирование WebSocket в Spring: от unit до интеграции

```text
Нужно проверить Spring MVC STOMP 6.2.19 на случайном порту с endpoint /ws. Клиент подписывается на /topic/state, ожидается текст ready. Оба брокера обслуживают /topic. Профиль A использует simple broker с доступным тесту реестром подписок, профиль B использует внешний брокер, который подтверждает SUBSCRIBE через RECEIPT. Тест должен отправить событие после регистрации подписки. Как дождаться готовности в обоих профилях и что останется проверить реальным клиентом?
```

Unit-тест с mock `WebSocketSession` проверяет логику raw handler. В интеграционном тесте `StandardWebSocketClient` служит транспортом для `WebSocketStompClient`. Успешный результат `connectAsync` означает, что клиент получил STOMP `CONNECTED`. Регистрацию последующей подписки и получение данных проверяют отдельно.

В профиле A тест наблюдает регистрацию через декоратор `SubscriptionRegistry`. После делегирования `registerSubscription` он проверяет, что `findSubscriptions` для сообщения на `/topic/state` возвращает нужную пару серверной сессии и id подписки. Только тогда тест открывает барьер. Сессию можно связать с тестом по уникальному пользователю. `SessionSubscribeEvent` показывает поступление запроса. Даже `afterMessageHandled` без исключения недостаточно, поскольку [simple broker](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-messaging/src/main/java/org/springframework/messaging/simp/broker/SimpleBrokerMessageHandler.java#L309) может пропустить чужой префикс.

В профиле B настроенный `TaskScheduler` у `WebSocketStompClient` позволяет использовать receipts. Включите `session.setAutoReceipt(true)` перед подпиской и свяжите `subscription.addReceiptTask` с подтверждением именно этой подписки. При потере receipt тест завершается ошибкой. Simple broker такой протокольной гарантии не даёт.

Фрагмент теста использует заранее подготовленный барьер `registered` для профиля A. В профиле B его завершает callback. Обработчик `frames` кладёт текст в отдельную для теста очередь `received`. Публикация выполняется через серверный `SimpMessagingTemplate`.

```java
StompSession session = client.connectAsync(url, handler).get(5, TimeUnit.SECONDS);
try {
    if (external) session.setAutoReceipt(true);
    StompSession.Subscription subscription = session.subscribe("/topic/state", frames);
    if (external) subscription.addReceiptTask(() -> registered.complete(null));
    registered.get(5, TimeUnit.SECONDS);
    template.convertAndSend("/topic/state", "ready");
    assertEquals("ready", received.poll(5, TimeUnit.SECONDS));
} finally {
    session.disconnect();
}
```

Реальный клиент проверяет handshake, безопасность, маршрутизацию и доставку. `MockMvc` сам по себе такой обмен не проверяет. [Spring Framework 6.2.19, Testing](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/websocket/stomp/testing.adoc), [Spring Framework, STOMP Client](https://docs.spring.io/spring-framework/reference/web/websocket/stomp/client.html)

## See also

- [HTTP & REST](http-rest-interview.md)
- [gRPC](grpc-interview.md)
- [Spring WebFlux](../frameworks/spring/spring-webflux-interview.md)
- [Apache Kafka](../messaging/kafka-interview.md)
- [Spring Boot](../frameworks/spring/spring-boot-interview.md)
- [System Design](../system-design/system-design-interview.md)
- [API Design Best Practices](api-design-best-practices-interview.md)
- [API Versioning](api-versioning-interview.md)
- [GraphQL](graphql-interview.md)
- [OpenAPI / Swagger](openapi-swagger-interview.md)
