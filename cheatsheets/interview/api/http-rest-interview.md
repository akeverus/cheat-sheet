---
title: "Вопросы на собеседовании: HTTP и REST"
description: "Практичные вопросы и ответы по HTTP/REST для Java-разработчика: семантика методов, статусы, заголовки, кэширование, CORS, версионирование, HATEOAS, безопасность, идемпотентность и тестирование."
tags:
  - interview
  - api
  - http-rest-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "HTTP и REST"
prerequisites: []
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: `HTTP` и `REST`

Практичные вопросы и ответы по `HTTP`/`REST`: как проектировать API, выбирать семантику методов, настраивать кэширование и `CORS`, держать безопасность и диагностировать ошибки в production.

## Полезные ссылки

### Официальная документация

- [HTTP — MDN](https://developer.mozilla.org/en-US/docs/Web/HTTP)
- [RFC 9110: HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110)
- [RFC 9111: HTTP Caching](https://www.rfc-editor.org/rfc/rfc9111)
- [RFC 6749: OAuth 2.0](https://www.rfc-editor.org/rfc/rfc6749)
- [REST Resource Naming Guide](https://restfulapi.net/resource-naming/)
- [REST with Spring Series](https://www.baeldung.com/rest-with-spring-series) — серия статей по построению REST API в Spring
- [Build a REST API with Spring and Java Config](https://www.baeldung.com/building-a-restful-web-service-with-spring-and-java-based-configuration) — построение REST API в Spring
- [Documenting a Spring REST API Using OpenAPI 3.0](https://www.baeldung.com/spring-rest-openapi-documentation) — документирование REST API через OpenAPI
- [A Guide to RestClient in Spring Boot](https://www.baeldung.com/spring-boot-restclient) — HTTP-клиент RestClient в Spring Boot

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [Как отвечать про HTTP/REST (короткий шаблон)](#как-отвечать-про-httprest-короткий-шаблон)
- [See also](#see-also)

**База HTTP/REST**
- [Q1. Как коротко объяснить REST и его ограничения?](#q1)
- [Q2. Что такое ресурс и как проектировать URI?](#q2)
- [Q3. Как правильно выбирать HTTP-методы?](#q3)
- [Q4. В чем разница между безопасностью и идемпотентностью методов?](#q4)
- [Q5. В чем реальная разница между PUT, PATCH и POST?](#q5)

**HTTP-заголовки**
- [Q6. Какие HTTP-заголовки должен знать каждый backend-разработчик?](#q6)
- [Q7. Как работает Content Negotiation?](#q7)
- [Q8. Что такое Transfer-Encoding и чем chunked отличается от Content-Length?](#q8)

**Статусы и ошибки**
- [Q9. Как выбирать HTTP status code без хаоса?](#q9)
- [Q10. Какие status codes чаще всего путают на собеседованиях?](#q10)
- [Q11. Как должен выглядеть хороший error response?](#q11)

**Кэширование**
- [Q12. Как работает HTTP-кэширование?](#q12)
- [Q13. Как работают ETag и conditional requests?](#q13)
- [Q14. В чем разница между Cache-Control директивами?](#q14)

**CORS**
- [Q15. Что такое CORS и зачем он нужен?](#q15)
- [Q16. Что такое preflight-запрос и когда он отправляется?](#q16)

**Версионирование и эволюция API**
- [Q17. Какие стратегии версионирования REST API существуют?](#q17)
- [Q18. Зачем API-контракт и как его поддерживать?](#q18)
- [Q19. Что такое HATEOAS и нужен ли он на практике?](#q19)

**Идемпотентность и надежность**
- [Q20. Как обеспечить идемпотентность на практике?](#q20)
- [Q21. Как реализовать пагинацию в REST API?](#q21)

**Аутентификация и безопасность**
- [Q22. Какие схемы аутентификации используются в HTTP?](#q22)
- [Q23. Что проверяет REST API, принимающий подписанный JWT access token (JWS) по доверенному профилю?](#q23)
- [Q24. Как защищать REST API в production?](#q24)
- [Q25. Какие anti-patterns в безопасности API встречаются чаще всего?](#q25)

**Rate Limiting и устойчивость**
- [Q26. Как реализовать rate limiting в REST API?](#q26)
- [Q27. Что делает REST API масштабируемым на практике?](#q27)

**HTTP/2 и современные протоколы**
- [Q28. Чем HTTP/2 отличается от HTTP/1.1?](#q28)
- [Q29. Когда REST лучше SOAP, а когда наоборот?](#q29)
- [Q30. Когда REST хуже GraphQL/gRPC/WebSocket?](#q30)

**Cookies и управление состоянием**
- [Q31. Как работают cookies в HTTP и когда их используют в API?](#q31)

**Тестирование и диагностика**
- [Q32. Как тестировать REST API системно?](#q32)
- [Q33. Как диагностировать проблемы REST API в production?](#q33)

**Дизайн и лучшие практики**
- [Q34. Как проектировать bulk-операции в REST API?](#q34)
- [Q35. Как обрабатывать long-running операции в REST?](#q35)
- [Q36. Как отвечать на HTTP/REST вопросы сильно на senior-раунде?](#q36)

**Современные протоколы и расширенные темы**
- [Q37. Что такое HTTP/3 и QUIC и чем они отличаются от HTTP/2?](#q37)
- [Q38. Что такое Server-Sent Events (SSE) и чем они отличаются от WebSocket?](#q38)
- [Q39. Как устроен content negotiation: Accept, Content-Type и реализация в Spring MVC?](#q39)
- [Q40. Как работают conditional requests (ETag, If-None-Match, If-Modified-Since)?](#q40)
- [Q41. Как выбрать версию REST API через URI, отдельный заголовок или Accept?](#q41)
- [Q42. Какие HTTP-методы идемпотентны и почему?](#q42)
- [Q43. Что такое Problem Details (RFC 9457) и как он реализован в Spring 6?](#q43)

## Как отвечать про HTTP/REST (короткий шаблон)

На интервью обычно ждут один и тот же каркас: сначала вы задаете контекст, то есть тип API, профиль нагрузки, SLA/SLO и требования безопасности, затем объясняете семантику решения через методы, статусы и контракт, после этого проговариваете trade-off и возможные альтернативы вроде `GraphQL`, `WebSocket`, `gRPC` или `SOAP`, и в конце показываете, как решение валидируется через тесты, метрики и наблюдаемость.

---

<a id="q1"></a>

## Q1. Как коротко объяснить REST и его ограничения?

`REST` — это архитектурный стиль для сетевых систем, который Рой Филдинг описал в 2000 году. Суть: клиент работает с **ресурсами** (бизнес-сущностями), а не вызывает удалённые процедуры, и взаимодействие подчиняется набору ограничений (constraints). Именно эти ограничения, а не «JSON поверх HTTP», и делают API настоящим REST.

Шесть архитектурных ограничений:

| Ограничение | Суть |
|---|---|
| **Client-Server** | Разделение ответственности: клиент отвечает за UI, сервер — за данные и логику |
| **Stateless** | Каждый запрос содержит всю информацию для обработки, сервер не хранит сессию |
| **Cacheable** | Ответы должны явно указывать, можно ли их кэшировать |
| **Uniform Interface** | Единый интерфейс: ресурсы, представления, self-descriptive messages, HATEOAS |
| **Layered System** | Клиент не знает, общается ли он с конечным сервером или с прокси |
| **Code on Demand** | (опциональное) Сервер может отправить исполняемый код клиенту |

**Где REST слабее.** На собеседовании важно проговорить границы стиля, а не хвалить его безусловно:
- **Сложные графы данных** — клиент либо тянет лишнее (over-fetching), либо делает много запросов (under-fetching); здесь выигрывает `GraphQL`.
- **Двунаправленный real-time** — REST синхронен и однонаправлен; для этого есть `WebSocket`.
- **Длинные stateful-сценарии** с явным протоколом состояния — ложатся плохо, потому что REST намеренно stateless.

**Вывод для интервью:** сильный ответ звучит не как «REST всегда лучший», а как «REST — удачный базовый стиль, пока требования не уводят в другой протокол».

<a id="q2"></a>

## Q2. Что такое ресурс и как проектировать URI?

Ресурс в REST представляет именуемое понятие. Например, это пользователь, коллекция заказов или связанный с заказом документ. URI идентифицирует ресурс, а HTTP-метод задаёт семантику запроса к нему. [Ресурсы и идентификаторы в REST](https://ics.uci.edu/~fielding/pubs/dissertation/rest_arch_style.htm#sec_5_2_1_1)

```text
В API есть пользователи и заказы. Каждый заказ принадлежит одному пользователю.
Нужно получить список пользователей и данные пользователя 42,
показать его заказы, создать для него заказ и подтвердить заказ 17.
Подберите методы и URI для этих операций.
```

**Разбор.** Один из вариантов ресурсного дизайна приведён ниже. Подтверждение заказа можно моделировать отдельным ресурсом (например, `POST /api/v1/orders/17/approval`) или допустимым переходом состояния через `PATCH`. Выбор зависит от контракта операции.

```
# Хорошо — существительные, множественное число
GET  /api/v1/users
GET  /api/v1/users/42
GET  /api/v1/users/42/orders
POST /api/v1/users/42/orders

# Плохо — глаголы, действия в URI
POST /api/v1/createUser
GET  /api/v1/getUserOrders?userId=42
POST /api/v1/approveOrder
```

Соглашения проектирования:
- **Существительные во множественном числе** для коллекций (`/users`, а не `/user` или `/getUsers`).
- **Иерархия отражает связь ресурсов.** Например, `/orders/{id}/items` адресует позиции конкретного заказа.
- **Стабильные `URI`** — путь не меняют на лету; эволюцию API ведут через версионирование и контракт.
- **Фильтрацию, сортировку и пагинацию** часто выражают через query-параметры. Например, `/users?role=admin&sort=name&page=2` адресует запрос к отфильтрованной выборке.
- **Глубина вложенности** и множественное число для коллекций являются соглашениями API. Если ресурс имеет собственный идентификатор, более короткий URI вроде `/items/{iid}/reviews` упрощает обращение к нему.

<a id="q3"></a>

## Q3. Как правильно выбирать HTTP-методы?

Метод выбирают по **семантике операции**, а не по тому, как удобнее клиенту. Каждый метод несёт три обещания контракта: меняет ли он состояние (safe), можно ли его безопасно повторить (idempotent) и нужно ли тело. Таблица сводит это вместе:

| Метод | Семантика | Безопасный | Идемпотентный | Тело запроса |
|---|---|---|---|---|
| `GET` | Чтение ресурса | да | да | нет |
| `POST` | Создание / неидемпотентная команда | нет | нет | да |
| `PUT` | Полная замена ресурса | нет | да | да |
| `PATCH` | Частичное обновление | нет | нет* | да |
| `DELETE` | Удаление ресурса | нет | да | редко |
| `HEAD` | Метаданные (как GET, но без тела) | да | да | нет |
| `OPTIONS` | Доступные методы / CORS preflight | да | да | нет |

*`PATCH` может быть идемпотентным в зависимости от реализации (JSON Merge Patch — да, JSON Patch — не всегда).

```http
GET /api/v1/users/42 HTTP/1.1
Host: api.example.com
Accept: application/json

HTTP/1.1 200 OK
Content-Type: application/json

{"id": 42, "name": "Иван", "email": "ivan@example.com"}
```

**Практический критерий** для проверки выбора: представьте, что запрос отвалился по network timeout и клиент повторил его. Если итог стал непредсказуемым (создался дубль, баланс списался дважды) — метод или контракт выбраны неверно.

<a id="q4"></a>

## Q4. В чем разница между безопасностью и идемпотентностью методов?

Safe-метод не просит сервер изменить состояние ресурса. Например, GET и HEAD предназначены для чтения. При этом сервер может записывать логи и метрики: safe не означает полного отсутствия побочных эффектов.

Идемпотентность означает, что намеренный эффект нескольких одинаковых запросов совпадает с эффектом одного. PUT и DELETE идемпотентны по семантике HTTP, хотя могут изменять ресурс. Ответы на первый и повторный DELETE могут иметь разные статусы. Все safe-методы идемпотентны, но не каждый идемпотентный метод safe.

---


<a id="q5"></a>

## Q5. В чем реальная разница между PUT, PATCH и POST?

Метод выбирают по семантике операции:

- **PUT** задаёт состояние целевого ресурса по известному URI; обычно заменяет его представление или создаёт ресурс по этому адресу. Повтор одинакового PUT идемпотентен.
- **PATCH** применяет документ изменений к ресурсу. Семантика и идемпотентность зависят от формата патча и операции.
- **POST** просит целевой ресурс обработать представление по его правилам: это может быть создание, команда или другая операция. POST не обязан быть идемпотентным.

Для защиты повтора неидемпотентного POST можно использовать ключ идемпотентности с документированным сроком действия.

---


<a id="q6"></a>

## Q6. Какие HTTP-заголовки должен знать каждый backend-разработчик?

Заголовки — это метаданные запроса и ответа, и их удобно держать в голове по функциональным категориям, а не списком. Достаточно понимать, кто их ставит и зачем.

**Заголовки запроса (клиент → сервер):**

```http
GET /api/v1/users HTTP/1.1
Host: api.example.com
Accept: application/json
Accept-Language: ru-RU, en;q=0.5
Authorization: Bearer example
If-None-Match: "abc123"
X-Request-Id: 550e8400-e29b-41d4-a716-446655440000

POST /api/v1/users HTTP/1.1
Host: api.example.com
Content-Type: application/json
Content-Length: 14

{"name":"Ada"}
```

`Accept` и `Accept-Language` задают предпочтения для ответа. `Authorization` передаёт учётные данные, `If-None-Match` задаёт предусловие на основе ETag, а `X-Request-Id` служит для корреляции по соглашению API. `Content-Type` описывает передаваемое содержимое. Он понадобится, например, в запросе POST с телом JSON.

**Заголовки ответа (сервер → клиент):**

```http
HTTP/1.1 200 OK
Content-Type: application/json; charset=utf-8
Cache-Control: max-age=3600, public
ETag: "abc123"
X-RateLimit-Limit: 1000
X-RateLimit-Remaining: 999
X-RateLimit-Reset: 1618884000
Access-Control-Allow-Origin: https://app.example.com
Strict-Transport-Security: max-age=31536000; includeSubDomains
```

**Категории заголовков:**

| Категория | Примеры |
|---|---|
| Контент | `Content-Type`, `Content-Length`, `Content-Encoding` |
| Кэширование | `Cache-Control`, `ETag`, `If-None-Match`, `Last-Modified` |
| Аутентификация | `Authorization`, `WWW-Authenticate` |
| CORS | `Origin`, `Access-Control-Allow-*` |
| Безопасность | `Strict-Transport-Security`, `X-Content-Type-Options`, `X-Frame-Options` |
| Трейсинг | `X-Request-Id`, `X-Correlation-Id`, `traceparent` (W3C) |
| Rate Limiting | `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `Retry-After` |

<a id="q7"></a>

## Q7. Как работает Content Negotiation?

`Content Negotiation` — это механизм, которым клиент и сервер договариваются о формате данных (тип контента, язык, кодировка) **без смены URL**. Один и тот же ресурс может быть отдан как JSON или XML — выбор определяется заголовками, а не разными адресами. Есть два варианта:

**Server-driven** (основной) — клиент указывает предпочтения в заголовках, а решение принимает сервер:

```http
GET /api/v1/users/42 HTTP/1.1
Accept: application/json, application/xml;q=0.5
Accept-Language: ru-RU, en;q=0.3
Accept-Encoding: gzip, deflate
```

Значение `q` (quality factor, от 0 до 1) задаёт приоритет: чем выше, тем желаннее формат. В примере выше JSON предпочтительнее XML (`q=0.5`). Если ни одно представление не удовлетворяет `Accept`, HTTP разрешает вернуть `406 Not Acceptable` или проигнорировать предпочтение. Строгий API может закрепить `406` в своём контракте. [RFC 9110 § 12.1](https://www.rfc-editor.org/rfc/rfc9110.html#section-12.1)

**Agent-driven** — сервер возвращает список доступных вариантов, а клиент выбирает сам. На практике почти не используется из-за лишнего round-trip.

В `Spring Boot` content negotiation настраивается через `ContentNegotiationConfigurer`:

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        configurer
            .defaultContentType(MediaType.APPLICATION_JSON)
            .mediaType("json", MediaType.APPLICATION_JSON)
            .mediaType("xml", MediaType.APPLICATION_XML);
    }
}
```

<a id="q8"></a>

## Q8. Что такое Transfer-Encoding и чем chunked отличается от Content-Length?

Сравните два независимых ответа на обычный GET без content coding.

```text
Ниже запись байтов двух ответов. \r\n обозначает CRLF.
Переводы строк для оформления примера в сообщения не входят.

[A]
HTTP/1.1 200 OK\r\n
Content-Type: text/plain\r\n
Content-Length: 11\r\n
\r\n
hello world

[B]
HTTP/1.1 200 OK\r\n
Content-Type: text/plain\r\n
Transfer-Encoding: chunked\r\n
\r\n
5\r\n
hello\r\n
6\r\n
 world\r\n
0\r\n\r\n
```

**Разбор.** В A границу тела определяет Content-Length. После пустой строки получатель читает ровно 11 байт, от `h` до `d` включительно. Разделяющие иллюстрации переводы строк в это тело не входят.

В B получатель читает две порции длиной `5` и `6` байт. Пробел перед `world` находится внутри второй порции. Размер каждой порции записывается в hex. После строки `0` идёт пустая строка, которая завершает пустую секцию трейлеров. Декодированное тело в обоих случаях одинаково.

**Когда используют chunked.** В HTTP/1.1 он позволяет начать отправку до того, как известен общий размер. Примеры включают экспорт CSV, генерацию отчётов и Server-Sent Events. Отправитель не должен включать Content-Length в сообщение с Transfer-Encoding. [RFC 9112, границы тела и chunked](https://www.rfc-editor.org/rfc/rfc9112.html#section-6.3)

<a id="q9"></a>

## Q9. Как выбирать HTTP status code без хаоса?

Выберите коды HTTP для пяти исходов в порядке номеров.

```mermaid
flowchart TB
    A["1. GET выполнен, возвращается представление ресурса"]
    B["2. POST создал ресурс и возвращает его представление"]
    C["3. Изменение выполнено, ответ без содержимого"]
    D["4. GET с If-None-Match: ETag совпал, без условия был бы 200"]
    E["5. Клиент превысил лимит числа запросов за интервал"]
    A ~~~ B ~~~ C ~~~ D ~~~ E
```

**Разбор типичных исходов.** Создание ресурса с представлением в теле допускает `201 Created`. Наличие тела само по себе код не определяет. Для условного GET или HEAD статус `304` применяют, когда без условия выбранное представление вернулось бы с `200`, а условие позволяет использовать уже сохранённую копию. Успешное чтение с представлением даёт `200`. Для выполненного изменения без содержимого подходит `204`, для превышения лимита частоты запросов подходит `429`. [RFC 6585 § 4](https://www.rfc-editor.org/rfc/rfc6585.html#section-4) · [RFC 9110, коды успеха и перенаправления](https://www.rfc-editor.org/rfc/rfc9110.html#section-15.3)

```mermaid
graph TD
    R[Запрос] --> N{Условный GET или HEAD, который без условия дал бы 200?}
    N -->|Да, условие требует использовать сохранённый ответ| N304["304 Not Modified"]
    N -->|Иначе| S{Успешно?}
    S -->|Да| S2{Что вернуть?}
    S2 -->|Создание завершено, с телом или без| N201["201 Created"]
    S2 -->|Успех без создания, возвращаем представление| N200["200 OK"]
    S2 -->|Изменение выполнено, возвращать содержимое не нужно| N204["204 No Content"]
    S -->|Нет| E{Чья ошибка?}
    E -->|Клиента| C{Какая?}
    C -->|Плохой запрос| 400["400 Bad Request"]
    C -->|Не аутентифицирован| 401["401 Unauthorized"]
    C -->|Нет прав| 403["403 Forbidden"]
    C -->|Не найдено| 404["404 Not Found"]
    C -->|Метод не разрешен| 405["405 Method Not Allowed"]
    C -->|Конфликт| 409["409 Conflict"]
    C -->|Слишком много запросов| 429["429 Too Many Requests"]
    E -->|Сервера| 500["500 Internal Server Error"]
```

**Золотое правило:** один и тот же тип ошибки всегда маппится в один и тот же status code — тогда клиент может реагировать на код, а не парсить текст. Самый вредный антипаттерн — отдавать `200 OK` и прятать ошибку в теле (`{"success": false}`): мониторинг видит «всё хорошо», retry-логика клиента ломается, а кэши и прокси могут закэшировать ошибочный ответ как успешный.

<a id="q10"></a>

## Q10. Какие status codes чаще всего путают на собеседованиях?

`401 Unauthorized` связан с HTTP-аутентификацией: запрос не содержит подходящих учётных данных, а ответ включает `WWW-Authenticate` challenge. `403 Forbidden` означает, что сервер понял запрос, но отказывает в его выполнении; клиент не обязан быть уже аутентифицирован.

`404 Not Found` не раскрывает, существует ли ресурс навсегда; `410 Gone` сообщает, что он был удалён и это состояние предположительно постоянно. `400 Bad Request` часто используют для ошибок запроса, а `422 Unprocessable Content` — для синтаксически корректного тела, которое нельзя обработать по смыслу. Выбирайте коды по контракту и не меняйте их значение от эндпоинта к эндпоинту.

---


<a id="q11"></a>

## Q11. Как должен выглядеть хороший error response?

Хороший error response служит сразу двум читателям: **машине** (стабильные поля `type`/`status`/`code`, по которым клиент ветвит логику) и **человеку** (понятный `detail` плюс `traceId` для поддержки). Не нужно изобретать свой формат — есть стандарт RFC 9457 (Problem Details, бывший RFC 7807):

```json
{
  "type": "https://api.example.com/errors/insufficient-funds",
  "title": "Insufficient Funds",
  "status": 422,
  "detail": "Недостаточно средств на счете. Баланс: 100.00, запрошено: 250.00",
  "instance": "/api/v1/payments/abc-123",
  "traceId": "550e8400-e29b-41d4-a716-446655440000",
  "timestamp": "2026-04-11T10:30:00Z",
  "errors": [
    {
      "field": "amount",
      "code": "INSUFFICIENT_BALANCE",
      "message": "Сумма превышает доступный баланс"
    }
  ]
}
```

В `Spring Boot` это реализуется через `@ControllerAdvice`:

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidation(
            MethodArgumentNotValidException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(400);
        problem.setTitle("Validation Error");
        problem.setProperty("errors", ex.getFieldErrors().stream()
            .map(e -> Map.of(
                "field", e.getField(),
                "message", e.getDefaultMessage()))
            .toList());
        return ResponseEntity.badRequest().body(problem);
    }
}
```

**Подводный камень безопасности:** в production из тела ошибки убирают всё, что раскрывает внутренности — `stacktrace`, текст SQL-запроса, имена внутренних сервисов и таблиц. Детали для разбора оставляют в логах, а клиенту дают `traceId`, по которому поддержка эту запись найдёт.

<a id="q12"></a>

## Q12. Как работает HTTP-кэширование?

HTTP-кэш может хранить подходящий ответ в браузере, прокси или CDN. Пока ответ свежий, его можно использовать без нового обращения к серверу. Срок свежести задают директивы `Cache-Control`, например `max-age`.

После потери свежести кэш иногда проверяет сохранённое представление условным запросом: `If-None-Match` с `ETag` или `If-Modified-Since` с `Last-Modified`. Ответ `304 Not Modified` позволяет обновить метаданные без пересылки тела. Не каждому ответу нужны одновременно свежесть и ревалидация: поведение зависит от статуса, заголовков и политики кэша. `no-cache` допускает хранение, но требует проверки перед повторным использованием; `no-store` запрещает хранение.

---


<a id="q13"></a>

## Q13. Как работают ETag и conditional requests?

`ETag` — непрозрачный валидатор представления, который задаёт сервер. Он может быть основан на версии или содержимом, но клиент не должен выводить его устройство из строки. Сильный валидатор пригоден для точного сравнения, слабый `W/` — для семантической эквивалентности.

`If-None-Match` позволяет условно читать сохранённое представление: при совпадении сервер обычно отвечает `304 Not Modified`. `If-Match` применяют к изменению ресурса и сравнивают **сильно**: при несовпадении обычно получают `412 Precondition Failed`. Это помогает избежать потерянного обновления.

---


<a id="q14"></a>

## Q14. В чем разница между Cache-Control директивами?

```http
Cache-Control: public, max-age=300, s-maxage=600
Age: 420

# Один и тот же сохранённый ответ в частном кэше и CDN.
# Текущий возраст в обоих кэшах 420 с. Клиент не задаёт дополнительных директив.
```

Директивы `Cache-Control` отвечают на два вопроса: **кто** может кэшировать (частный кэш или также CDN и другие общие кэши) и **как долго**. Сочетая их, описывают политику для конкретного ресурса:

| Директива | Значение |
|---|---|
| `public` | Может кэшироваться CDN и прокси |
| `private` | Хранение разрешено частному кэшу, например браузеру. Общий кэш такой ответ хранить не может |
| `no-cache` | Кэшировать можно, но перед использованием **обязательна** ревалидация |
| `no-store` | **Не кэшировать** вообще (чувствительные данные) |
| `max-age=N` | Кэш валиден N секунд |
| `s-maxage=N` | То же, но только для shared caches (CDN, прокси) |
| `must-revalidate` | После истечения `max-age` обязательно ревалидировать |
| `immutable` | Представление по этому URI остаётся неизменным в течение срока свежести ответа. Подходит для файлов с версией или хэшем в имени |

**Разбор.** При возрасте 420 с частная копия уже несвежая, поскольку её срок свежести составляет 300 с. Общий кэш применяет `s-maxage=600` вместо `max-age=300`. В CDN копия ещё свежая, поскольку 420 с меньше 600 с. Ровно в 600 с копия в CDN становится несвежей. `s-maxage` требует успешной ревалидации, прежде чем общий кэш сможет снова её выдать. [RFC 9111 § 5.2.2.10](https://www.rfc-editor.org/rfc/rfc9111.html#section-5.2.2.10) · [RFC 8246 § 2](https://www.rfc-editor.org/rfc/rfc8246.html#section-2)

Типичные комбинации:

```http
# Публичный API: свежесть до 5 минут в частном кэше и до 10 минут в CDN
Cache-Control: public, max-age=300, s-maxage=600

# Персональные данные: хранение в частном кэше
Cache-Control: private, max-age=60

# Статические ассеты с хэшем в имени
Cache-Control: public, max-age=31536000, immutable

# Чувствительные данные (банковский баланс)
Cache-Control: no-store

# Данные меняются часто, но кэш полезен для 304
Cache-Control: no-cache
ETag: "xyz789"
```

**Частая ошибка** (и любимый вопрос на собеседовании) — путать `no-cache` и `no-store`. Несмотря на название, `no-cache` **разрешает** хранить ответ, но обязывает ревалидировать его перед каждым использованием. А вот `no-store` запрещает сохранять ответ вообще — это директива для по-настоящему чувствительных данных.

<a id="q15"></a>

## Q15. Что такое CORS и зачем он нужен?

`CORS` (Cross-Origin Resource Sharing) — это механизм, которым сервер **разрешает** браузеру читать ответы с другого origin (origin = протокол + домен + порт). Важно понимать причинно-следственную связь: по умолчанию браузер действует по **Same-Origin Policy** и блокирует доступ к ответам с чужого origin; CORS — это набор заголовков, которыми сервер явно ослабляет это ограничение для доверенных origin. То есть CORS не «защищает API» — он, наоборот, аккуратно открывает доступ. И это правило браузера: серверные клиенты (curl, backend-to-backend) про CORS ничего не знают.

```mermaid
sequenceDiagram
    participant B as Скрипт на https://app.com
    participant S as API на https://api.com
    Note over B,S: credentials omit, preflight-кэш пуст
    Note over B: Вызов fetch для PUT /api/users/42 с Authorization
    Note over S: OPTIONS 204 разрешает origin, метод и заголовок
    Note over B,S: В финальном HTTP-ответе нет заголовков CORS
```

```text
Страница https://app.com вызывает PUT https://api.com/api/users/42
через fetch с credentials: "omit" и явным заголовком Authorization.
Preflight-кэш пуст. API возвращает на OPTIONS статус 204
с Access-Control-Allow-Origin: https://app.com,
Access-Control-Allow-Methods: PUT и Access-Control-Allow-Headers: Authorization.
Ответ на PUT имеет статус 200. В нём нет Access-Control-Allow-*.
Условия о заголовках полные. Отправит ли браузер PUT и сможет ли скрипт прочитать ответ?
```

**Разбор.** Preflight разрешает отправить PUT. Затем браузер отдельно проверяет CORS для ответа на сам PUT. Без `Access-Control-Allow-Origin` этот ответ не пройдёт проверку, и `fetch` завершится ошибкой для скрипта. Сервер при этом уже мог выполнить операцию. Чтобы скрипт мог прочитать ответ в этом сценарии, сервер должен добавить `Access-Control-Allow-Origin: https://app.com` к ответу на PUT. [Fetch Standard, CORS check и preflight](https://fetch.spec.whatwg.org/#cors-check)

Ниже пример обмена, в котором оба запроса проходят CORS-проверку.

```mermaid
sequenceDiagram
    participant B as Браузер<br/>(https://app.com)
    participant S as API-сервер<br/>(https://api.com)
    
    Note over B,S: Простой запрос (GET, без custom headers)
    B->>S: GET /api/users<br/>Origin: https://app.com
    S->>B: 200 OK<br/>Access-Control-Allow-Origin: https://app.com
    
    Note over B,S: Запрос с preflight (PUT, custom headers)
    B->>S: OPTIONS /api/users/42<br/>Origin: https://app.com<br/>Access-Control-Request-Method: PUT<br/>Access-Control-Request-Headers: Authorization
    S->>B: 204 No Content<br/>Access-Control-Allow-Origin: https://app.com<br/>Access-Control-Allow-Methods: GET, PUT, DELETE<br/>Access-Control-Allow-Headers: Authorization<br/>Access-Control-Max-Age: 3600
    B->>S: PUT /api/users/42<br/>Origin: https://app.com<br/>Authorization: Bearer eyJ...
    S->>B: 200 OK<br/>Access-Control-Allow-Origin: https://app.com
```

В `Spring Boot`:

```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("https://app.example.com")
            .allowedMethods("GET", "POST", "PUT", "DELETE")
            .allowedHeaders("Authorization", "Content-Type")
            .allowCredentials(true)
            .maxAge(3600);
    }
}
```

**Подводный камень:** **никогда** не сочетайте `Access-Control-Allow-Origin: *` с `allowCredentials(true)`. При `credentials: include` браузер требует конкретный разрешённый origin и `Access-Control-Allow-Credentials: true`. Явно переданный `Authorization` нужно отдельно разрешить в ответе на preflight. [Fetch Standard, CORS и credentials](https://fetch.spec.whatwg.org/#cors-protocol-and-credentials)

<a id="q16"></a>

## Q16. Что такое preflight-запрос и когда он отправляется?

```javascript
// Страница открыта на https://app.example.com.
// Preflight-кэш пуст. Что отправит браузер перед основным запросом?
fetch("https://api.example.com/api/v1/users", {
  method: "PUT",
  credentials: "omit",
  headers: {
    Authorization: "Bearer example",
    "Content-Type": "application/json"
  },
  body: JSON.stringify({ name: "Иван" })
});
```

Preflight — это `OPTIONS`-запрос, который браузер шлёт **сам**, перед основным cross-origin запросом, чтобы заранее спросить сервер: «мне можно так?». Смысл — не отправлять потенциально опасный запрос (например, `DELETE` с токеном), пока сервер явно не подтвердил, что метод и заголовки разрешены. Поэтому всё делится на «простые» запросы, которые браузер пропускает напрямую, и «непростые», которые требуют предварительной проверки.

**Простые запросы.** Учитывайте метод, имена и значения заголовков.
- Методы: `GET`, `HEAD`, `POST`
- Для заголовков, задаваемых приложением, safelist включает `Accept`, `Accept-Language`, `Content-Language`, `Content-Type` и `Range`. Значения должны проходить ограничения Fetch.
- `Content-Type`: только `application/x-www-form-urlencoded`, `multipart/form-data`, `text/plain`
- `Range`: один диапазон байтов с указанным началом, например `bytes=0-499` или `bytes=500-`. Суффиксный `bytes=-500` и несколько диапазонов в safelist не входят. [Fetch Standard, CORS-safelisted request-header](https://fetch.spec.whatwg.org/#cors-safelisted-request-header)

**Непростые запросы** (с preflight):
- Любой метод кроме `GET`/`HEAD`/`POST`
- Custom заголовки (например, `Authorization`, `X-Request-Id`)
- `Content-Type: application/json`

```http
# Preflight-запрос (отправляет браузер автоматически)
OPTIONS /api/v1/users HTTP/1.1
Host: api.example.com
Origin: https://app.example.com
Access-Control-Request-Method: PUT
Access-Control-Request-Headers: authorization,content-type

# Ответ сервера
HTTP/1.1 204 No Content
Access-Control-Allow-Origin: https://app.example.com
Access-Control-Allow-Methods: GET, POST, PUT, DELETE
Access-Control-Allow-Headers: Authorization, Content-Type
Access-Control-Max-Age: 86400
```

**Оптимизация:** `Access-Control-Max-Age` говорит браузеру, сколько секунд держать результат preflight в кэше. Если заголовка нет, Fetch задаёт срок в 5 секунд. Браузер может ограничить и явно заданный срок. Пока подходящая запись действительна, повторный запрос может обойтись без нового `OPTIONS`. [Fetch Standard, CORS-preflight fetch](https://fetch.spec.whatwg.org/#cors-preflight-fetch)

<a id="q17"></a>

## Q17. Какие стратегии версионирования REST API существуют?

Версию можно передать в пути (`/v1/users`), query-параметре, отдельном заголовке или media type в `Accept`. Путь виден клиенту и маршрутизатору; заголовок сохраняет URI, но требует явной обработки кэшем через `Vary` или отдельный ключ.

Универсально лучшего и обязательного способа нет. Стратегию выбирают с учётом клиентов, кэширования, маршрутизации и срока поддержки старого контракта. Совместимые изменения обычно вносят без новой версии; несовместимые требуют плана миграции.

---


<a id="q18"></a>

## Q18. Зачем API-контракт и как его поддерживать?

Опубликованное описание `OpenAPI` может служить общим машиночитаемым контрактом для backend, frontend и интеграторов, если его поддерживают в соответствии с реальным API. Зачем он нужен:
- **Синхронизация команд** — все смотрят в один документ, а не в чужой код или устные договорённости.
- **Генерация** — из контракта автоматически собирают клиентские SDK, серверные стабы и документацию.
- **Безопасность релизов** — contract testing и проверка обратной совместимости в CI ловят breaking changes до того, как они дойдут до клиентов.

```yaml
# openapi.yaml (фрагмент)
openapi: 3.1.0
info:
  title: User API
  version: 1.0.0
paths:
  /api/v1/users/{id}:
    get:
      operationId: getUserById
      parameters:
        - name: id
          in: path
          required: true
          schema:
            type: integer
            format: int64
      responses:
        '200':
          description: Пользователь найден
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/User'
        '404':
          description: Пользователь не найден
```

**Рабочая модель поддержки.** Контракт версионируют как код: правки проходят review, CI валидирует схему и проверяет обратную совместимость (`openapi-diff`, `spectral`), и если изменение всё же breaking — его выпускают только через новую версию с заранее оговоренным миграционным периодом, а не «по-тихому» в текущей.

<a id="q19"></a>

## Q19. Что такое HATEOAS и нужен ли он на практике?

`HATEOAS` (Hypermedia as the Engine of Application State) — это ограничение `REST`, при котором сервер вместе с данными возвращает **ссылки на доступные дальнейшие действия**. Идея: клиент не хардкодит URL-ы, а обнаруживает их прямо из ответа — как человек ходит по сайту, кликая по ссылкам, а не вводя адреса вручную. Доступность действия диктует сам ответ: например, ссылка `deactivate` появляется, только если пользователя сейчас можно деактивировать.

```json
{
  "id": 42,
  "name": "Иван",
  "email": "ivan@example.com",
  "status": "active",
  "_links": {
    "self": {"href": "/api/v1/users/42"},
    "orders": {"href": "/api/v1/users/42/orders"},
    "deactivate": {"href": "/api/v1/users/42/deactivate", "method": "POST"},
    "update": {"href": "/api/v1/users/42", "method": "PUT"}
  }
}
```

В `Spring Boot` реализуется через `Spring HATEOAS`:

```java
@GetMapping("/users/{id}")
public EntityModel<User> getUser(@PathVariable Long id) {
    User user = userService.findById(id);
    return EntityModel.of(user,
        linkTo(methodOn(UserController.class).getUser(id)).withSelfRel(),
        linkTo(methodOn(UserController.class).getUserOrders(id)).withRel("orders"));
}
```

**На практике полный HATEOAS используется редко.** Причины:
- Большинство клиентов (SPA, мобильные приложения) всё равно хардкодят URL-ы
- Добавляет overhead к размеру ответа
- Усложняет контракт

Частичное использование (ссылки пагинации `next`/`prev`, `self`) встречается чаще и практически полезно.

<a id="q20"></a>

## Q20. Как обеспечить идемпотентность на практике?

После timeout клиент не знает, успел ли сервер выполнить POST. Клиент передаёт уникальный `Idempotency-Key` и повторяет **тот же запрос с тем же ключом**.

Сервер атомарно связывает ключ с параметрами и состоянием операции. Повтор в пределах объявленного окна не должен создавать второй эффект: клиент получает сохранённый результат или согласованный статус выполняющейся операции. Повтор ключа с другими параметрами отклоняют по контракту. Срок хранения ограничен; после него прежний ключ может считаться новым. Для внешних эффектов дополнительно нужна согласованная запись результата.

---


<a id="q21"></a>

## Q21. Как реализовать пагинацию в REST API?

Пагинация разбивает выборку на страницы. API может принимать номер страницы, ключ последней строки или непрозрачный cursor. В базе данных стоимость чтения и устойчивость к сдвигу определяются способом продолжения выборки, например offset или keyset.

**1. Offset-based (самый простой):**

```http
GET /api/v1/users?page=2&size=2 HTTP/1.1

HTTP/1.1 200 OK
Content-Type: application/json

{
  "content": [{"id": 5}, {"id": 6}],
  "page": 2,
  "size": 2,
  "totalElements": 156,
  "totalPages": 78
}
```

В примере страницы нумеруются с нуля, пользователи упорядочены по id.

**Проблема:** offset считает «пропусти N записей», но если между запросами страниц кто-то вставил или удалил запись, всё за ней сдвигается — на следующей странице можно пропустить элемент или увидеть его дважды. Плюс на больших offset БД всё равно вынуждена пройти и отбросить N строк — отсюда деградация `O(n)`.

**2. Продолжение по токену (cursor):**

```http
GET /api/v1/users?cursor=eyJpZCI6NDJ9&size=2 HTTP/1.1

HTTP/1.1 200 OK
Content-Type: application/json

{
  "content": [{"id": 43}, {"id": 44}],
  "nextCursor": "eyJpZCI6NDR9",
  "hasMore": true
}
```

Клиент передаёт непрозрачный токен, выданный предыдущим ответом. Сервер может закодировать в нём смещение, значения ключа сортировки или ссылку на состояние выборки. Токен, который содержит `OFFSET 1000000`, сохраняет стоимость пропуска строк и чувствительность к сдвигу.

**3. Keyset-based:**

```http
GET /api/v1/users?after_id=42&size=20 HTTP/1.1
```

Для порядка `ORDER BY id`, где `id` уникален, следующий запрос использует `WHERE id > 42 ORDER BY id LIMIT 20`. Если сортировка идёт по неуникальному полю, добавьте уникальный ключ для разрешения совпадений, например `ORDER BY created_at, id`, и передайте оба значения из последней строки. Подходящий индекс позволяет продолжить с границы и прочитать ограниченную порцию строк, не пропуская весь префикс. План запроса, фильтры и размер страницы влияют на стоимость. [PostgreSQL 18: LIMIT/OFFSET](https://www.postgresql.org/docs/18/queries-limit.html) · [Индексы и ORDER BY](https://www.postgresql.org/docs/18/indexes-ordering.html)

| Способ чтения | Произвольный доступ | Изменения между страницами | Глубокая страница |
|---|---|---|---|
| Offset | По номеру страницы | Вставка или удаление до границы могут сдвинуть строки | База вычисляет и пропускает строки до смещения |
| Keyset | От известного ключа | Сдвиг строк до границы не меняет условие продолжения. Изменения ключей сортировки могут переместить строки через границу | С подходящим индексом поиск начинается у ключа последней строки |

Для интерфейса с номерами страниц offset даёт простой переход к произвольной странице. Для последовательного обхода большой таблицы cursor поверх keyset даёт продолжение от устойчивой границы при неизменных ключах сортировки. Для чтения фиксированного набора на протяжении всего обхода нужна отдельная гарантия снимка.

<a id="q22"></a>

## Q22. Какие схемы аутентификации используются в HTTP?

Аутентификацию в HTTP несёт заголовок `Authorization`, и его первое слово (`Basic`, `Bearer`, `Digest`) задаёт схему — то есть формат и способ проверки credentials. API-ключи традиционно кладут в отдельный custom-заголовок. Основные схемы:

```text
Заголовки из четырёх независимых запросов по HTTPS к разным API.

Запрос 1
Authorization: Basic dXNlcjpwYXNzd29yZA==

Запрос 2
Authorization: Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9...

Запрос 3
X-API-Key: sk-abc123def456

Запрос 4
Authorization: Digest username="user", realm="api", nonce="..."
```

| Механизм | Что предъявляет клиент | Что учитывает сервер |
|---|---|---|
| `Basic` | Имя и пароль в Base64 | Base64 обратим. Используйте HTTPS и учитывайте повторную передачу пароля |
| `Bearer` с JWT | Токен с утверждениями | Проверка подписи и claims может идти локально. Своевременный отзыв требует отдельного механизма |
| `Bearer` с opaque token | Непрозрачный токен | При introspection сервер получает сведения об активности токена. Кэширование положительного результата может задержать обнаружение отзыва |
| `API Key` | Ключ в заголовке, предусмотренном API | Сервер проверяет ключ и связанные с ним права. Нужны защита, ограничение полномочий и ротация |
| `Digest` | Ответ на challenge | Сервер проверяет ответ по параметрам challenge, включая nonce |
| `mTLS` | Сертификат и доказательство владения ключом при TLS-handshake | Сервер проверяет идентичность по доверенной цепочке и настроенным правилам |

В OAuth 2.0 `client_credentials` определяет получение access token клиентом для доступа от своего имени. Способ аутентификации клиента задаётся отдельно: сервер авторизации может принимать `client_secret` или клиентский сертификат через mTLS. Полученный access token применяется при обращении к API согласно его профилю. Безопасность зависит от конфигурации проверки, защиты учётных данных и срока их действия. [RFC 6749 § 2.3](https://www.rfc-editor.org/rfc/rfc6749.html#section-2.3) · [RFC 8705 § 2](https://www.rfc-editor.org/rfc/rfc8705.html#section-2) · [RFC 7662 § 4](https://www.rfc-editor.org/rfc/rfc7662.html#section-4)

<a id="q23"></a>

## Q23. Что проверяет REST API, принимающий подписанный JWT access token (JWS) по доверенному профилю?

Подписанный JWT (JWS) в компактной форме состоит из header, payload и подписи. Сервер может проверить подпись локально по доверенному ключу и затем проверить issuer, audience, срок действия и нужные claims.

Локальная проверка подписи не означает, что все сведения всегда актуальны. Отзыв токена, смена прав и политика сессий могут требовать отдельного хранилища или короткого срока жизни. Payload показанного JWS кодируется Base64url и читается без ключа, поэтому чувствительные данные требуют отдельной защиты. JWT может быть представлен и как JWE. Тогда получатель расшифровывает и проверяет защищённое содержимое согласно профилю. Тип токена, допустимые алгоритмы и доверенные ключи определяет сервер. [RFC 7519 § 3](https://www.rfc-editor.org/rfc/rfc7519.html#section-3) · [RFC 8725 § 3.1](https://www.rfc-editor.org/rfc/rfc8725.html#section-3.1)

---


<a id="q24"></a>

## Q24. Как защищать REST API в production?

Защита REST API — это несколько слоёв (defence in depth): транспорт, аутентификация, валидация ввода, ограничение нагрузки и операционная гигиена. Для браузерных клиентов HTTP security-заголовки выбирают по типу ответа и модели угроз, а не считают один набор обязательным для каждого API-ответа. Например, для HTTPS-страницы приложения могут подойти:

```http
Strict-Transport-Security: max-age=31536000
X-Content-Type-Options: nosniff
X-Frame-Options: DENY
Content-Security-Policy: default-src 'self'
Referrer-Policy: strict-origin-when-cross-origin
```

`HSTS` браузер принимает только из доверенного HTTPS-ответа; `includeSubDomains` и `preload` добавляют после проверки всего охвата и необходимости предзагрузки (см. [TLS Q40](../security/tls-ssl-interview.md#q40--что-такое-hsts-и-зачем-он-нужен)). `CSP` задают под конкретную страницу, а не копируют одинаково в каждый JSON-ответ. Для небраузерного API важнее корректный TLS, авторизация и проверка входных данных; браузерные заголовки могут им не использоваться.

Чеклист безопасности:

1. **Transport**: `TLS` на всех участках, запрет слабых cipher/protocol версий
2. **AuthN/AuthZ**: `OAuth2`, JWT/introspection или `mTLS` по контексту
3. **Input validation**: строгая server-side валидация, sanitization
4. **Rate limiting**: `429 Too Many Requests` + `Retry-After`
5. **Secrets**: vault / secret manager, ротация ключей
6. **Least privilege**: минимальные scopes, короткоживущие токены
7. **Logging**: аудит доступа без логирования секретов и PII
8. **SDLC**: threat modeling, SAST/DAST, dependency scanning

<a id="q25"></a>

## Q25. Какие anti-patterns в безопасности API встречаются чаще всего?

На интервью сильнее звучит не сам список ошибок, а связка **«ошибка → чем она опасна → конкретная контрмера»**. Поэтому держите её именно в таком виде:

| Anti-pattern | Риск | Контрмера |
|---|---|---|
| Долгоживущие токены без ротации | Украденный токен действует месяцами | Короткий `exp` + `refresh_token` |
| Слишком широкие scopes/roles | Любой пользователь = admin | Least privilege, RBAC/ABAC |
| Отсутствие `429` | DDoS, credential stuffing | Rate limiting + backpressure |
| Секреты и PII в логах | Утечка credentials | Маскирование, structured logging |
| Доверие client input | SQL injection, XSS | Server-side validation + sanitization |
| Verbose error messages | Раскрытие архитектуры | Generic messages в prod, details в traceId |
| `CORS: *` + credentials | CSRF-подобные атаки | Whitelist конкретных origins |

<a id="q26"></a>

## Q26. Как реализовать rate limiting в REST API?

```text
Один клиент исчерпал лимит запросов. Остальные клиенты продолжают работу.
Следующий запрос этого клиента нужно отклонить. Сервер знает, что следующий
допуск возможен через 60 секунд. Клиенту нужно понять причину отказа и время повтора.
```

`Rate limiting` ограничивает число запросов от клиента за интервал времени. Он помогает защитить общий ресурс от перегрузки и распределить пропускную способность между клиентами. Для превышения частоты запросов предназначен `429 Too Many Requests`. Сервер может добавить `Retry-After` с числом секунд или HTTP-датой. [RFC 6585 § 4](https://www.rfc-editor.org/rfc/rfc6585.html#section-4) · [RFC 9110 § 10.2.3](https://www.rfc-editor.org/rfc/rfc9110.html#section-10.2.3)

**Пример контракта поставщика.** У полей `X-RateLimit-*` нет общего стандарта. В этом API `X-RateLimit-Reset` выражен в секундах с начала эпохи Unix. Для другого API формат и единицы нужно сверять с его контрактом.

```http
HTTP/1.1 200 OK
X-RateLimit-Limit: 1000
X-RateLimit-Remaining: 742
X-RateLimit-Reset: 1618884000

# После исчерпания лимита в этом API
HTTP/1.1 429 Too Many Requests
Retry-After: 60
X-RateLimit-Limit: 1000
X-RateLimit-Remaining: 0
```

Редакция 12 отдельного Internet-Draft IETF описывает поля `RateLimit-Policy` для политики квоты и `RateLimit` для текущего состояния лимита. [Internet-Draft, редакция 12](https://datatracker.ietf.org/doc/html/draft-ietf-httpapi-ratelimit-headers-12)

**Основные алгоритмы:**

| Алгоритм | Принцип | Когда использовать |
|---|---|---|
| Fixed Window | N запросов за фиксированное окно | Простые случаи |
| Sliding Window | Скользящее окно, плавнее | Большинство API |
| Token Bucket | Токены накапливаются, позволяя burst | Burst-трафик допустим |
| Leaky Bucket | Фиксированная скорость обработки | Строгое ограничение скорости |

В `Spring Boot` можно реализовать через `Bucket4j` или `Resilience4j`:

```java
@Bean
public Bucket createBucket() {
    Bandwidth limit = Bandwidth.classic(100, 
        Refill.greedy(100, Duration.ofMinutes(1)));
    return Bucket.builder().addLimit(limit).build();
}
```

**Где размещать.** В production rate limiting обычно выносят на API Gateway (`Kong`, `Envoy`, `nginx`): так лимит применяется централизованно, ещё до того как запрос дошёл до приложения, и работает корректно при нескольких инстансах сервиса (счётчик общий, обычно в Redis).

<a id="q27"></a>

## Q27. Что делает REST API масштабируемым на практике?

Масштабируемость REST держится на одном фундаменте — **stateless** — и нескольких механизмах, которые на нём строятся. Без хранения сессии на сервере любой запрос обрабатывает любой инстанс, и систему можно масштабировать горизонтально, просто добавляя инстансы за балансировщиком. Остальное снижает нагрузку на эти инстансы:

1. **Stateless** — нет server session affinity, любой инстанс обработает любой запрос (это и делает горизонтальное масштабирование возможным).
2. **Кэширование** — `Cache-Control`, `ETag`, conditional requests, CDN
3. **Пагинация и фильтрация** — вместо попытки "отдать все"
4. **Идемпотентные retry** — с контролем timeout/retry budget
5. **Rate limiting** — quotas и backpressure на границе системы
6. **Async для heavy operations** — `202 Accepted` + polling / webhook

```mermaid
graph TB
    C[Clients] --> LB[Load Balancer]
    LB --> CDN[CDN / Edge Cache]
    CDN --> GW[API Gateway<br/>Rate Limiting, Auth]
    GW --> S1[Service Instance 1]
    GW --> S2[Service Instance 2]
    GW --> S3[Service Instance 3]
    S1 --> Cache[(Redis Cache)]
    S2 --> Cache
    S3 --> Cache
    Cache --> DB[(Database<br/>Read Replicas)]
```

**Не забудьте про эксплуатацию.** Архитектура — половина дела; вторая половина в том, что масштабируемость надо *видеть*: метрики `RPS`, error rate и latency p95/p99, распределённая трассировка и алерты по SLO. Без них деградация обнаруживается уже по жалобам пользователей, а не по графику.

<a id="q28"></a>

## Q28. Чем HTTP/2 отличается от HTTP/1.1?

Главное отличие — **мультиплексирование**: HTTP/2 гоняет много параллельных запросов по одному TCP-соединению, тогда как HTTP/1.1 на соединение обрабатывает запросы по очереди. Из этой смены модели вытекает и всё остальное (бинарный формат, сжатие заголовков):

| Аспект | HTTP/1.1 | HTTP/2 |
|---|---|---|
| Формат | Текстовый | Бинарный (frames) |
| Мультиплексирование | Нет (1 запрос/соединение или pipelining) | Да (множество потоков в 1 соединении) |
| Сжатие заголовков | Нет | HPACK |
| Server Push | Нет | Да (сервер отправляет ресурсы проактивно) |
| Приоритизация | Нет потоков, которыми можно управлять на одном соединении | RFC 9113 объявил старые приоритеты RFC 7540 устаревшими. RFC 9218 описывает сигналы приоритета для HTTP |
| TLS | Опционально | Фактически обязателен (все браузеры) |

```mermaid
graph LR
    subgraph "HTTP/1.1"
        C1[Клиент] -->|"Соединение 1: GET /api"| S1[Сервер]
        C1 -->|"Соединение 2: GET /img"| S1
        C1 -->|"Соединение 3: GET /css"| S1
    end
    
    subgraph "HTTP/2"
        C2[Клиент] -->|"1 соединение:<br/>Stream 1: GET /api<br/>Stream 3: GET /img<br/>Stream 5: GET /css"| S2[Сервер]
    end
```

Потоки, инициированные клиентом HTTP/2, имеют нечётные идентификаторы. [RFC 9113 § 5.1.1](https://www.rfc-editor.org/rfc/rfc9113.html#section-5.1.1) · [RFC 9218 § 2](https://www.rfc-editor.org/rfc/rfc9218.html#section-2)

Для REST API переход на HTTP/2 дает:
- Снижение latency за счет мультиплексирования (нет head-of-line blocking на уровне HTTP)
- Экономию ресурсов (меньше TCP-соединений)
- Сжатие повторяющихся заголовков (`Authorization`, `Content-Type`)

**HTTP/3** (QUIC) идет дальше: устраняет head-of-line blocking на уровне TCP, использует UDP + собственный congestion control.

<a id="q29"></a>

## Q29. Когда REST лучше SOAP, а когда наоборот?

REST — архитектурный стиль для ресурсных HTTP API, а SOAP — протокол обмена сообщениями с собственной экосистемой спецификаций. REST часто удобен для веб-клиентов и простых ресурсных операций. SOAP сохраняют или выбирают, когда стороны требуют SOAP/WSDL либо конкретные WS-* соглашения.

Строгий контракт сам по себе не требует SOAP: для HTTP API можно использовать OpenAPI. Нельзя утверждать, что SOAP нужен только для транзакций или что REST всегда лучше. Оценивайте требования конкретной интеграции и стоимость поддержки.

---


<a id="q30"></a>

## Q30. Когда REST хуже GraphQL/gRPC/WebSocket?

GraphQL удобен, если клиентам нужны разные наборы связанных полей. gRPC полезен для типизированных RPC и потоков между сервисами. WebSocket даёт двусторонний канал для длительного обмена, а SSE часто достаточно для событий только от сервера к клиенту.

REST хорошо подходит для ресурсных HTTP операций. Выбор зависит от нагрузки, клиентов и требуемого поведения; замена REST другим подходом не является целью сама по себе.

---


<a id="q31"></a>

## Q31. Как работают cookies в HTTP и когда их используют в API?

`Cookies` — пары «ключ-значение», которые сервер задаёт через `Set-Cookie`. Браузер прикладывает cookie к подходящим запросам с учётом `Domain`, `Path`, `SameSite`, `Secure` и режима credentials. Это удобно для сессий, но требует защиты от CSRF в применимых сценариях.

```http
# Сервер устанавливает cookie
HTTP/1.1 200 OK
Set-Cookie: session_id=abc123; Path=/; HttpOnly; Secure; SameSite=Strict; Max-Age=3600

# Браузер отправляет cookie автоматически
GET /api/v1/profile HTTP/1.1
Cookie: session_id=abc123
```

**Атрибуты безопасности:**

| Атрибут | Назначение |
|---|---|
| `HttpOnly` | Недоступна из JavaScript (защита от XSS) |
| `Secure` | Отправляется только по HTTPS |
| `SameSite=Strict` | Не отправляется при cross-site запросах (защита от CSRF) |
| `SameSite=Lax` | Отправляется при навигации, но не при cross-site POST |
| `Max-Age` / `Expires` | Время жизни cookie |
| `Domain` | Домен, для которого действует cookie |

**Cookies vs Bearer tokens в API:**
- `Cookies` — подходят для browser-based приложений (SSR, MPA), автоматически обрабатываются браузером, но привязаны к домену и подвержены CSRF
- `Bearer tokens` — подходят для SPA, мобильных приложений, service-to-service; более гибкие, но требуют ручного управления в клиентском коде

<a id="q32"></a>

## Q32. Как тестировать REST API системно?

```text
Изолированный тестовый стенд. GET /api/v1/health штатно возвращает 200.
На этом маршруте для тестового клиента действует фиксированное окно.
Счётчик клиента пуст, лимит 100 допущенных запросов на окно.
По контракту лимитер отвечает 429 на каждый запрос сверх квоты до нового окна.
Тестовые часы зафиксированы внутри окна. Другого трафика и других ограничений нет.
Отправляем 110 последовательных запросов с одним ключом клиента.
Что проверить на границе квоты?
```

```mermaid
flowchart TB
    A["Сценарии проверки REST API"]
    A --- B["Корректность полей и правил предметной области"]
    A --- C["Совместимость ответа с опубликованным контрактом"]
    A --- D["Запись и чтение данных после HTTP-вызова"]
    A --- E["Критический путь от запроса пользователя до результата"]
    A --- F["Граница квоты одного клиента"]
```

Системное тестирование REST API строят как **пирамиду**: много быстрых дешёвых тестов снизу, мало медленных дорогих сверху. Каждый уровень проверяет своё, и дублировать проверки между уровнями не нужно:

```mermaid
graph TB
    E2E["E2E / Smoke Tests<br/>(мало, критические пути)"]
    INT["Integration Tests<br/>(API-граница, БД, брокеры)"]
    CONTRACT["Contract Tests<br/>(OpenAPI compliance)"]
    UNIT["Unit Tests<br/>(бизнес-логика, валидация)"]
    
    E2E --> INT --> CONTRACT --> UNIT
    
    style UNIT fill:#4CAF50,color:white
    style CONTRACT fill:#8BC34A,color:white
    style INT fill:#FF9800,color:white
    style E2E fill:#F44336,color:white
```

**Примеры тестирования с `curl`:**

```bash
# Тест GET — успешный запрос
curl -s -o /dev/null -w "%{http_code}" \
  -H "Authorization: Bearer $TOKEN" \
  https://api.example.com/api/v1/users/42
# Ожидается: 200

# Тест POST — создание ресурса
curl -s -X POST \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"name": "Иван", "email": "ivan@example.com"}' \
  https://api.example.com/api/v1/users
# Ожидается: 201 + Location header

# Тест 404
curl -s -o /dev/null -w "%{http_code}" \
  https://api.example.com/api/v1/users/999999
# Ожидается: 404

# Тест rate limiting на изолированном стенде из условия
for i in $(seq 1 110); do
  curl -s -o /dev/null -w "%{http_code}\n" \
    -H "Authorization: Bearer $TOKEN" \
    https://api.example.com/api/v1/health
done
```

В заданном окне запросы с 1-го по 100-й включительно проходят со статусом `200`. Запросы с 101-го по 110-й получают `429 Too Many Requests`. Проверьте все 110 статусов по порядку. Затем переведите тестовые часы в следующее окно и отдельно проверьте, что первый запрос снова проходит со статусом `200`. RFC оставляет способ подсчёта запросов и идентификации клиента реализации. Приложение может добавить `Retry-After`. [RFC 6585 § 4](https://www.rfc-editor.org/rfc/rfc6585.html#section-4)

В `Spring Boot` — через `MockMvc` или `WebTestClient`:

```java
@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturn200WhenUserExists() throws Exception {
        mockMvc.perform(get("/api/v1/users/42")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Иван"));
    }

    @Test
    void shouldReturn404WhenUserNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/users/999"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.type").value("not-found"));
    }
}
```

**Помимо функциональной пирамиды** проверяют и нефункциональные свойства: нагрузочные тесты (latency, `RPS` под нагрузкой), security-тесты (обход аутентификации, инъекции) и resilience-тесты (поведение при timeout и retry storm). Их легко забыть, но именно они отделяют «работает на демо» от «выдержит production».

<a id="q33"></a>

## Q33. Как диагностировать проблемы REST API в production?

Диагностика в production опирается на три столпа наблюдаемости (observability), и каждый отвечает на свой вопрос: метрики — **что** сломалось, логи — **что именно** произошло, трейсинг — **где** в цепочке вызовов. Двигаются обычно сверху вниз: от алерта по метрике к конкретной записи лога и трейсу.

**1. Метрики (Metrics) — что сломалось:**
- `RPS` — requests per second по endpoint
- Error rate — процент 4xx/5xx
- Latency — p50, p95, p99 по endpoint
- Saturation — CPU, memory, thread pool, connection pool

**2. Логирование (Logging) — что именно произошло:**

```json
{
  "timestamp": "2026-04-11T10:30:00Z",
  "level": "ERROR",
  "traceId": "4bf92f3577b34da6a3ce929d0e0e4736",
  "spanId": "00f067aa0ba902b7",
  "attempt": 1,
  "method": "POST",
  "path": "/api/v1/payments",
  "status": 500,
  "duration_ms": 2340,
  "error": "Connect timeout: payment-gateway:8443"
}
```

**3. Трейсинг (Distributed Tracing) — где в цепочке проблема:**

```mermaid
graph LR
    GW["API Gateway<br/>0–2340 мс"] --> US["User Service<br/>12–2335 мс"]
    US --> PS["Payment Service<br/>30–2330 мс"]
    PS -->|"попытка 1"| PG["Вызов Payment Gateway<br/>32–2330 мс, connect timeout"]
    T["traceId 4bf92f3577b34da6a3ce929d0e0e4736<br/>Время от начала запроса"] --- GW
    US --> NS["Notification Service<br/>14–29 мс"]
```

Лог и диаграмма описывают один запрос. В обеих вставках совпадают `traceId`, тип ошибки и номер попытки обращения к Payment Gateway. В реальном трейсе `traceId` связывает события запроса, а конкретную попытку обычно различают по идентификатору span вызова или отдельному атрибуту попытки. [W3C Trace Context, trace-id](https://www.w3.org/TR/trace-context/#trace-id)

Практический подход к диагностике:
1. Алерт по SLO (например, p99 > 500ms)
2. Dashboard — какой endpoint деградировал?
3. Логи — фильтр по `traceId`, поиск ошибок
4. Трейс — где bottleneck? (обычно внешний вызов или БД)
5. Fix + postmortem

<a id="q34"></a>

## Q34. Как проектировать bulk-операции в REST API?

Bulk API обрабатывает несколько элементов за один вызов. До реализации задают максимальный размер пакета, атомарность и формат результата.

Если операция атомарна, ошибка может откатить весь пакет; ответ должен объяснить общий исход. Если допускается частичный успех, клиенту нужны результаты отдельных элементов. Длинные импорты лучше оформлять как фоновую задачу с отдельным статусом. Универсального требования возвращать статус каждого элемента при любой модели bulk нет.

---


<a id="q35"></a>

## Q35. Как обрабатывать long-running операции в REST?

```mermaid
flowchart LR
    C["Клиент: абсолютный дедлайн запроса 10 с от отправки"]
    A["API: генерация годового отчёта занимает 5 мин"]
    C -->|"Запрос на отчёт за 2025 год"| A
    R["Клиенту нужно узнать итог и скачать файл при успехе"]
    C --- R
    A --- P["Каждый повторный POST за тот же год запускает отдельное задание"]
```

Генерация отчёта занимает пять минут, а клиент прекращает ожидание через десять секунд от отправки, даже если получает промежуточные данные. Повторный POST за тот же год запускает ещё одно задание. Клиенту нужно позже узнать итог и при успехе скачать файл.

**Паттерн Async Request-Reply.** Сервер принимает задачу, сразу отвечает `202 Accepted` со ссылкой на «ресурс-задачу», выполняет работу в фоне, а клиент опрашивает статус по этой ссылке. `202` подтверждает приём задачи к обработке. Итог ещё неизвестен. Ссылка на статус в `Location` является соглашением этого API. Приём задания, его постановка в очередь и отправка ответа должны укладываться в дедлайн 10 с. Если контракт описывает непосредственное создание ресурса задания, `201 Created` тоже подходит для этого результата. Сам отчёт при этом может ещё готовиться. [RFC 9110 § 15.3.3](https://www.rfc-editor.org/rfc/rfc9110.html#section-15.3.3)

```mermaid
sequenceDiagram
    participant C as Клиент
    participant API as API Server
    participant Q as Очередь
    participant W as Worker

    C->>API: POST /api/v1/reports<br/>{"type": "annual", "year": 2025}
    API->>Q: Поставить задачу в очередь
    API->>C: 202 Accepted<br/>Location: /api/v1/reports/jobs/abc-123

    W->>Q: Взять задачу
    W->>W: Обработка (5 минут)

    C->>API: GET /api/v1/reports/jobs/abc-123
    API->>C: 200 OK<br/>{"status": "processing", "progress": 60}

    C->>API: GET /api/v1/reports/jobs/abc-123
    API->>C: 200 OK<br/>{"status": "completed",<br/>"resultUrl": "/api/v1/reports/abc-123"}

    C->>API: GET /api/v1/reports/abc-123
    API->>C: 200 OK<br/>(файл отчета)
```

Опрос статуса (polling) прост, но шлёт лишние запросы. Если это критично, его заменяют push-механизмами:
- **Webhook** — сервер сам дёргает callback URL клиента, когда задача готова (клиент ничего не опрашивает).
- **SSE** — server-sent events: однонаправленный поток обновлений прогресса в реальном времени.
- **WebSocket** — двунаправленный канал, когда нужна ещё и интерактивность (например, отмена задачи).

<a id="q36"></a>

## Q36. Как отвечать на HTTP/REST вопросы сильно на senior-раунде?

На senior-раунде ценят не перечисление фактов, а **инженерное суждение**: контекст → решение → осознанный trade-off → проверяемый результат. Рабочий шаблон ответа звучит как короткая история по этим четырём пунктам:

1. **Контекст**: публичный API с нагрузкой 6k RPS и p99 ниже 250 ms в multi-tenant среде
2. **Решение**: resource-oriented endpoints, единая error model и `OpenAPI` с contract tests в CI
3. **Trade-off**: почему для real-time событий оставили `WebSocket`, а для чтения справочников — `REST` с кэшированием
4. **Результат**: снижение интеграционных дефектов, MTTR и стабилизация p99

Пример ответа на вопрос "как бы вы спроектировали API для e-commerce":

> Я бы начал с определения bounded contexts: каталог, корзина, заказы, платежи. Каждый контекст — отдельный API с `OpenAPI`-контрактом. Каталог — `GET`-heavy с агрессивным `CDN`-кэшированием (`Cache-Control: public, s-maxage=300`). Корзина — stateless с `ETag` для optimistic locking. Платежи — `POST` с `Idempotency-Key` и async-обработкой (`202 Accepted`). Между сервисами — `gRPC` для синхронных вызовов, `Kafka` для событий. Версионирование через URI path (`/v1/`), backward compatibility проверяется в CI через `openapi-diff`.

Сильный senior-ответ всегда сочетает корректную семантику `HTTP`, осознанные trade-offs и операционно проверяемый эффект.

<a id="q37"></a>

## Q37. Что такое HTTP/3 и QUIC и чем они отличаются от HTTP/2?

```text
Два активных HTTP-потока A и B на одном соединении.
Пакет с данными только для A потерян. Следующие данные для B дошли.
Окна потока и соединения позволяют доставку. Независимых потерь у B нет.
Сравните, когда приложение получит данные B в HTTP/2 и HTTP/3.
Как повлияет ожидание записи динамической таблицы QPACK в заголовках B?
```

**HTTP/3** — третья версия протокола HTTP. Главное в ней — смена транспорта: вместо TCP она работает поверх **QUIC** (UDP). Всё остальное вытекает из этого решения.

**Зачем это понадобилось — проблема HTTP/2.** Его мультиплексирование убрало head-of-line blocking на уровне HTTP, но не на уровне TCP. TCP доставляет байты приложения по порядку. Если потерянный сегмент содержит данные потока A, следующие байты потока B останутся за разрывом TCP-последовательности до восстановления потерянных данных.

**QUIC** обеспечивает порядок байтов отдельно в каждом потоке. Если пропали данные только A, а B полностью получен, на транспортном уровне B может быть доставлен без восстановления A. У HTTP/3 остаются другие зависимости. Например, декодирование секции заголовков B может ждать запись динамической таблицы на потоке QPACK encoder. Потерянный QUIC-пакет также может содержать данные сразу нескольких потоков. [RFC 9114 § 2](https://www.rfc-editor.org/rfc/rfc9114.html#section-2) · [RFC 9204 § 2.1.2](https://www.rfc-editor.org/rfc/rfc9204.html#section-2.1.2)

```
HTTP/1.1  TCP  TLS  ──  последовательные запросы, HOL blocking
HTTP/2    TCP  TLS  ──  multiplexing, но TCP HOL blocking остаётся
HTTP/3   QUIC  ──────   QUIC поверх UDP, TLS 1.3, независимый порядок байтов потоков
```

**Ключевые отличия HTTP/3 / QUIC от HTTP/2:**

| Характеристика | HTTP/2 | HTTP/3 / QUIC |
|---|---|---|
| Транспорт | TCP | UDP (QUIC) |
| Ожидание из-за потери данных | Разрыв в TCP задерживает последующие байты соединения | Разрыв внутри QUIC-потока задерживает его байты. Заголовки могут ждать QPACK |
| TLS | Отдельный слой | Встроен в QUIC |
| Handshake | Настройка TCP и, при TLS, TLS-handshake | QUIC объединяет настройку транспорта и TLS. При возобновлении возможен 0-RTT |
| Connection migration | Обычное TCP-соединение привязано к адресам и портам | QUIC поддерживает миграцию при соблюдении условий протокола |
| Поддержка | Широкая | Растёт (Chrome, Nginx 1.25+) |

**Connection migration.** При переключении клиента с Wi-Fi на LTE меняется сетевой путь. Уже установленное QUIC-соединение может продолжиться по новому пути с помощью Connection ID, если handshake подтверждён, активная миграция разрешена и новый путь успешно проверен. До подтверждения handshake активную миграцию начинать нельзя. Если путь проверить или использовать не удаётся, сохранение соединения не гарантировано. [RFC 9000 § 9](https://www.rfc-editor.org/rfc/rfc9000.html#section-9)

**Когда HTTP/3 особенно полезен:**
- Мобильные пользователи с нестабильным соединением
- Геораспределённые CDN (Cloudflare, Google уже используют)
- Real-time API с низкой latency требованиями

HTTP/3 можно завершать на поддерживающем QUIC пограничном прокси. Протокол между прокси и приложением тогда настраивается отдельно.

<a id="q38"></a>

## Q38. Что такое Server-Sent Events (SSE) и чем они отличаются от WebSocket?

**SSE (Server-Sent Events)** — это поток сообщений **только от сервера к клиенту** поверх обычного долгоживущего HTTP-соединения. Ключевое отличие от WebSocket — однонаправленность: клиент подписывается и слушает, но обратный канал у него один — обычные HTTP-запросы.

**Когда чего хватает.** SSE проще и работает там, где данные идут в одну сторону (уведомления, прогресс, live-лента). WebSocket нужен, когда клиент тоже должен слать данные в реальном времени (чат, игры, совместное редактирование). Сравнение по ключевым осям:

| Характеристика | SSE | WebSocket |
|---|---|---|
| Направление | Только сервер → клиент | Двунаправленный |
| Протокол | HTTP | ws:// / wss:// |
| Reconnect | Автоматически | Вручную |
| Формат | `text/event-stream` | Бинарный или текст |
| Прокси / firewall | Работает (HTTP) | Могут блокировать |
| Поддержка браузером | EventSource API | WebSocket API |
| Когда использовать | Уведомления, live feed | Чат, игры, коллаборация |

**Формат SSE:**

```text
Последняя строка data показана с явным окончанием. \n обозначает LF.

HTTP/1.1 200 OK
Content-Type: text/event-stream
Cache-Control: no-cache
Connection: keep-alive

data: {"event": "order_created", "id": 42}

event: order_shipped
data: {"orderId": 42, "trackingId": "TRK-123"}
id: 15

: это комментарий (heartbeat)

retry: 3000
data: {"message": "reconnect после 3 сек при обрыве"}\n\n
```

Пустая строка завершает событие. При закрытии потока до этой строки браузер отбрасывает незавершённое событие. `retry: 3000` задаёт интервал переподключения в миллисекундах. [HTML Standard, разбор потока событий](https://html.spec.whatwg.org/multipage/server-sent-events.html#event-stream-interpretation)

**Spring WebFlux SSE:**

```java
@GetMapping(value = "/events/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
public Flux<ServerSentEvent<OrderEvent>> streamEvents() {
    return orderEventPublisher.asFlux()
        .map(event -> ServerSentEvent.<OrderEvent>builder()
            .id(String.valueOf(event.getId()))
            .event(event.getType())
            .data(event)
            .retry(Duration.ofSeconds(3))
            .build());
}
```

**Spring MVC SSE (через SseEmitter):**

```java
@GetMapping(value = "/notifications/{userId}/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
public SseEmitter streamNotifications(@PathVariable("userId") Long userId) {
    SseEmitter emitter = new SseEmitter(30_000L); // 30 сек timeout
    notificationService.subscribe(userId, emitter);
    return emitter;
}
```

> SSE — правильный выбор для дашбордов, лент новостей, прогресс-баров, системных уведомлений. WebSocket нужен только когда клиент тоже отправляет данные в реальном времени.

<a id="q39"></a>

## Q39. Как устроен content negotiation: Accept, Content-Type и реализация в Spring MVC?

```text
Spring MVC 6.2, единственный маршрут, выбор по Accept.
@PostMapping(path = "/api/v1/reports",
    consumes = "application/json",
    produces = {"application/json", "application/xml"})
@ResponseBody
Report preview(@RequestBody ReportInput input)
Обработчик возвращает DTO Report со статусом 200. Он не задаёт Content-Type.
Доступны два HttpMessageConverter: JSON и XML. Оба поддерживают эти DTO
в соответствующем формате. Тело запроса валидно, сериализация успешна.

POST /api/v1/reports HTTP/1.1
Host: api.example.com
Content-Type: application/json
Accept: application/xml;q=1, application/json;q=0.5
Content-Length: 13

{"year":2025}
```

**Content negotiation** — механизм, которым клиент и сервер договариваются о формате ответа (тип, язык, кодировка) **не меняя URL**: один и тот же ресурс отдаётся как JSON, XML или CSV в зависимости от заголовков запроса.

**Ключевые заголовки** — и главное помнить, кто их ставит и в какую сторону они «смотрят»:

| Заголовок | Кто ставит | Смысл |
|---|---|---|
| `Content-Type` | Отправитель (клиент или сервер) | Формат тела запроса/ответа |
| `Accept` | Клиент | Форматы, которые клиент может принять |
| `Accept-Language` | Клиент | Предпочтительный язык ответа |
| `Accept-Encoding` | Клиент | Поддерживаемые алгоритмы сжатия (gzip, br) |
| `Content-Language` | Сервер | Язык возвращённого ресурса |

**Разбор Spring MVC.** `consumes` сопоставляется с `Content-Type` запроса. JSON-конвертер читает `ReportInput`. Оба типа из `produces` разрешены, но у XML выше вес в `Accept`. `@ResponseBody` направляет возвращаемое значение в механизм HTTP-конвертеров. XML-конвертер записывает DTO `Report`, клиент получает `200 OK` с типом `application/xml`. Для неподдерживаемого типа тела соответствующий маршрут может ответить `415`, а при отсутствии приемлемого формата ответа действует `406`. [Spring MVC, Mapping Requests](https://docs.spring.io/spring-framework/reference/6.2/web/webmvc/mvc-controller/ann-requestmapping.html) · [HTTP Message Conversion](https://docs.spring.io/spring-framework/reference/6.2/web/webmvc/message-converters.html)

**Дополнительный пример для GET:**

```http
# Клиент хочет JSON, но примет XML если JSON недоступен
GET /api/v1/users/42 HTTP/1.1
Accept: application/json;q=1.0, application/xml;q=0.8

# Сервер возвращает JSON (q=quality factor, 0-1)
HTTP/1.1 200 OK
Content-Type: application/json; charset=UTF-8
```

**q-factor (weight):** 1.0 = максимальный приоритет, 0.0 = неприемлемо.

**Дополнительная настройка Spring MVC.** Для форматов, объявленных в `produces`, нужны подходящие конвертеры. Например, `text/csv` для DTO `Report` требует собственного конвертера в этой конфигурации.

```java
// Один контроллер — несколько форматов ответа
@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    // produces указывает, какие форматы поддерживает endpoint
    @GetMapping(value = "/{id}", produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE,
        "text/csv"
    })
    public Report getReport(@PathVariable Long id) {
        return reportService.findById(id);
    }
}

// Конфигурация стратегий content negotiation
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        configurer
            .favorParameter(true)          // /reports/1?format=json
            .parameterName("format")
            .defaultContentType(MediaType.APPLICATION_JSON)
            .mediaType("json", MediaType.APPLICATION_JSON)
            .mediaType("xml", MediaType.APPLICATION_XML);
    }
}
```

**406 Not Acceptable:** сервер возвращает этот статус, если не может предоставить ни один из запрошенных форматов.

> На собеседованиях часто путают `Content-Type` (описывает тело _этого_ запроса/ответа) и `Accept` (описывает что клиент _хочет_ получить). Это разные заголовки с разными направлениями.

<a id="q40"></a>

## Q40. Как работают conditional requests (ETag, If-None-Match, If-Modified-Since)?

Условный GET позволяет проверить сохранённую копию без обязательной пересылки всего тела. `ETag` — непрозрачный валидатор представления, а `Last-Modified` — время последнего изменения по версии сервера.

Клиент передаёт `If-None-Match` или `If-Modified-Since`. При подтверждении актуальности сервер отвечает `304 Not Modified`; иначе возвращает новое представление. Для предотвращения потерянной записи используют `If-Match` с сильным сравнением, обычно получая `412 Precondition Failed` при несовпадении. ETag не обязан быть хешем содержимого.

---


<a id="q41"></a>

## Q41. Как выбрать версию REST API через URI, отдельный заголовок или Accept?

Версию можно указать в пути (например, `/v1/users`), в отдельном заголовке или в типе представления из `Accept`. `Accept` задаёт предпочтение для возвращаемого представления. `Content-Type` описывает формат фактически переданного тела. В запросе с телом его тип может указывать версию входного контракта. Путь виден в адресе и просто участвует в ключе кэша. Заголовок сохраняет путь, но если от него зависит представление, кэш должен учитывать его через `Vary` или настройку ключа.

CDN не обязан игнорировать заголовки: корректность зависит от ответа и конфигурации. Не существует универсально лучшей стратегии. Выберите её до публикации API и документируйте срок поддержки старых версий.

---


<a id="q42"></a>

## Q42. Какие HTTP-методы идемпотентны и почему?

Идемпотентность HTTP касается намеренного эффекта операции на сервере. Эффект нескольких одинаковых запросов должен совпадать с эффектом одного. Ответы и побочные эффекты вроде записей журнала могут различаться. [RFC 9110 § 9.2.2](https://www.rfc-editor.org/rfc/rfc9110.html#section-9.2.2)

| Метод | Безопасный | Идемпотентный | Обоснование |
|---|---|---|---|
| `GET` | Да | Да | Только чтение, без изменений |
| `HEAD` | Да | Да | Как GET, только заголовки |
| `OPTIONS` | Да | Да | Метаинформация о ресурсе |
| `PUT` | Нет | Да | Заменяет ресурс полностью — N раз = тот же результат |
| `DELETE` | Нет | Да | Второй DELETE на отсутствующий ресурс → 404, ресурс всё равно удалён |
| `POST` | Нет | Нет | Семантика метода не гарантирует одинаковый эффект при повторе |
| `PATCH` | Нет | Нет* | Зависит от реализации |

*PATCH может быть идемпотентным (если задаёт абсолютное значение), но не обязан.

**Почему DELETE идемпотентен, но возвращает разные статусы:**

```text
В начале пользователь 42 существует. Между запросами его никто не создаёт.
Последовательно отправлены два одинаковых запроса.

DELETE /api/v1/users/42 HTTP/1.1
Host: api.example.com
Ответ: 200 OK

DELETE /api/v1/users/42 HTTP/1.1
Host: api.example.com
Ответ: 404 Not Found

Идемпотентен ли DELETE в этом сценарии и что означают разные статусы?
```

После первого запроса пользователь 42 отсутствует. Повтор приводит к тому же намеренному эффекту для ресурса. Разница между `200` и `404` отражает исход конкретного запроса.

**Практические последствия для надёжности:**

При разрыве соединения до получения ответа идемпотентный запрос можно повторить по политике клиента. Учитывайте условия запроса, конкурентные изменения и лимит повторов. Для неидемпотентного метода автоматический повтор требует отдельной гарантии, например реализованной сервером дедупликации через `Idempotency-Key`, или знания, что первый запрос не был применён.

**Обеспечение идемпотентности POST:**

```java
@PostMapping("/api/v1/payments")
public ResponseEntity<Payment> createPayment(
        @RequestHeader("Idempotency-Key") UUID idempotencyKey,
        @RequestBody PaymentRequest request) {
    return idempotencyService.executeIdempotent(
        idempotencyKey,
        () -> paymentService.create(request)
    );
}
```

> Безопасный метод по своей семантике запрашивает чтение. Идемпотентный метод допускает повтор с тем же намеренным эффектом. GET обладает обоими свойствами. PUT идемпотентен и может изменять ресурс.

<a id="q43"></a>

## Q43. Что такое Problem Details (RFC 9457) и как он реализован в Spring 6?

[RFC 9457](https://www.rfc-editor.org/rfc/rfc9457.html) описывает Problem Details для HTTP API и заменяет прежний RFC 7807. Тело JSON ошибки имеет media type `application/problem+json`. Стандартные члены `type`, `title`, `status`, `detail`, `instance` имеют определённый смысл, но не обязаны все присутствовать; расширения разрешены.

Spring Framework 6 предоставляет `ProblemDetail` и `ErrorResponse`. В приложении можно вернуть стандартное тело через обработчик ошибок, сохраняя подходящий HTTP-статус и не выдавая stack trace клиенту.

```json
{"type":"https://api.example.com/problems/not-found","title":"Not Found","status":404,"detail":"Заказ не найден"}
```

---

## See also

- [OAuth2 и авторизация](../security/oauth2-interview.md) — аутентификация и авторизация в REST API
- [GraphQL](graphql-interview.md) — альтернатива REST: гибкие запросы и типизация
- [gRPC](grpc-interview.md) — высокопроизводительный RPC-протокол vs REST
- [Микросервисы](../architecture/microservices-interview.md) — REST как основа межсервисного взаимодействия
- [Интеграционное тестирование](../testing/integration-testing-interview.md) — тестирование REST API
- [Безопасность приложений](../security/application-security-interview.md) — HTTPS, CORS, rate limiting
- [API Design Best Practices](api-design-best-practices-interview.md)
- [API Versioning](api-versioning-interview.md)
- [OpenAPI / Swagger](openapi-swagger-interview.md)
- [Richardson Maturity Model (REST)](rest-maturity-interview.md)
