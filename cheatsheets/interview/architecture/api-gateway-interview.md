---
title: "Вопросы на собеседовании: API Gateway"
description: "Полное покрытие паттерна API Gateway: маршрутизация, аутентификация, rate limiting, трансформация запросов, агрегация, Spring Cloud Gateway, фильтры, предикаты, BFF, безопасность, CORS, версионирование API."
tags:
  - interview
  - architecture
  - api-gateway-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "API Gateway"
  - "API Gateway interview"
  - "API Gateway собеседование"
prerequisites:
  - "[[api-gateway]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `API Gateway`

Полное покрытие паттерна `API Gateway`: маршрутизация, аутентификация, `rate limiting`, трансформация запросов, агрегация, `Spring Cloud Gateway`, фильтры, предикаты, `BFF`, безопасность, `CORS`, версионирование API.

**API Gateway** -- один из ключевых паттернов микросервисной архитектуры. На собеседованиях ожидают глубокое понимание его роли, ответственностей, различий с `reverse proxy`, а также практический опыт с `Spring Cloud Gateway` или аналогами (`Kong`, `Nginx`, `AWS API Gateway`). Этот файл охватывает теорию паттерна, архитектуру `Spring Cloud Gateway`, фильтры, предикаты, безопасность и продвинутые сценарии.

## Полезные ссылки

### Официальная документация

- [Spring Cloud Gateway Reference](https://docs.spring.io/spring-cloud-gateway/reference/html/) -- официальная документация
- [Exploring the New Spring Cloud Gateway (Baeldung)](https://www.baeldung.com/spring-cloud-gateway) -- маршрутизация, фильтры, предикаты
- [Spring Cloud Series - The Gateway Pattern (Baeldung)](https://www.baeldung.com/spring-cloud-gateway-pattern) -- паттерн Gateway в Spring Cloud
- [Writing Custom Spring Cloud Gateway Filters (Baeldung)](https://www.baeldung.com/spring-cloud-custom-gateway-filters) -- кастомные фильтры
- [Spring Cloud Gateway WebFilter Factories (Baeldung)](https://www.baeldung.com/spring-cloud-gateway-webfilter-factories) -- встроенные WebFilter фабрики
- [API Gateway vs Reverse Proxy (Baeldung)](https://www.baeldung.com/cs/api-gateway-vs-reverse-proxy) -- сравнение API Gateway и Reverse Proxy
- [Using Spring Cloud Gateway with OAuth 2.0 (Baeldung)](https://www.baeldung.com/spring-cloud-gateway-oauth2) -- OAuth 2.0 паттерны
- [OAuth2 BFF With Spring Cloud Gateway (Baeldung)](https://www.baeldung.com/spring-cloud-gateway-bff-oauth2) -- паттерн Backend for Frontend

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы паттерна API Gateway**
- [Q1. (!) Что такое API Gateway и зачем он нужен?](#q1--что-такое-api-gateway-и-зачем-он-нужен)
- [Q2. (!) Какие основные обязанности API Gateway?](#q2--какие-основные-обязанности-api-gateway)
- [Q3. (!) Чем API Gateway отличается от Reverse Proxy?](#q3--чем-api-gateway-отличается-от-reverse-proxy)
- [Q4. Какие преимущества и недостатки у паттерна API Gateway?](#q4-какие-преимущества-и-недостатки-у-паттерна-api-gateway)
- [Q5. Что такое паттерн BFF (Backend for Frontend)?](#q5-что-такое-паттерн-bff-backend-for-frontend)

**Spring Cloud Gateway -- архитектура и конфигурация**
- [Q6. (!) Что такое Spring Cloud Gateway и на чём он основан?](#q6--что-такое-spring-cloud-gateway-и-на-чём-он-основан)
- [Q7. (!) Что такое Route, Predicate и Filter в Spring Cloud Gateway?](#q7--что-такое-route-predicate-и-filter-в-spring-cloud-gateway)
- [Q8. Как настроить маршрутизацию через YAML и Java DSL?](#q8-как-настроить-маршрутизацию-через-yaml-и-java-dsl)
- [Q9. Какие встроенные предикаты (Route Predicates) существуют?](#q9-какие-встроенные-предикаты-route-predicates-существуют)

**Фильтры Spring Cloud Gateway**
- [Q10. (!) Какие типы фильтров существуют в Spring Cloud Gateway?](#q10--какие-типы-фильтров-существуют-в-spring-cloud-gateway)
- [Q11. (!) Как написать кастомный GatewayFilter?](#q11--как-написать-кастомный-gatewayfilter)
- [Q12. Что такое GlobalFilter и чем он отличается от GatewayFilter?](#q12-что-такое-globalfilter-и-чем-он-отличается-от-gatewayfilter)
- [Q13. Как работает цепочка фильтров и порядок их выполнения?](#q13-как-работает-цепочка-фильтров-и-порядок-их-выполнения)
- [Q14. Какие встроенные фильтры для трансформации запросов и ответов существуют?](#q14-какие-встроенные-фильтры-для-трансформации-запросов-и-ответов-существуют)

**Безопасность и аутентификация**
- [Q15. (!) Как реализовать аутентификацию и авторизацию через API Gateway?](#q15--как-реализовать-аутентификацию-и-авторизацию-через-api-gateway)
- [Q16. Как настроить CORS в Spring Cloud Gateway?](#q16-как-настроить-cors-в-spring-cloud-gateway)
- [Q17. Как реализовать OAuth 2.0 Token Relay через Gateway?](#q17-как-реализовать-oauth-20-token-relay-через-gateway)

**Rate Limiting и отказоустойчивость**
- [Q18. (!) Как реализовать Rate Limiting в API Gateway?](#q18--как-реализовать-rate-limiting-в-api-gateway)
- [Q19. (!) Как интегрировать Circuit Breaker с API Gateway?](#q19--как-интегрировать-circuit-breaker-с-api-gateway)

**Интеграция с инфраструктурой**
- [Q20. (!) Как API Gateway интегрируется с Service Discovery?](#q20--как-api-gateway-интегрируется-с-service-discovery)
- [Q21. Как реализовать балансировку нагрузки через Gateway?](#q21-как-реализовать-балансировку-нагрузки-через-gateway)
- [Q22. Поддерживает ли Spring Cloud Gateway WebSocket?](#q22-поддерживает-ли-spring-cloud-gateway-websocket)

**Версионирование и агрегация API**
- [Q23. Как реализовать версионирование API через Gateway?](#q23-как-реализовать-версионирование-api-через-gateway)
- [Q24. Что такое API Composition/Aggregation и как реализовать через Gateway?](#q24-что-такое-api-compositionaggregation-и-как-реализовать-через-gateway)

**Сравнение решений и production-практики**
- [Q25. (!) Сравните Spring Cloud Gateway, Kong и Nginx как API Gateway](#q25--сравните-spring-cloud-gateway-kong-и-nginx-как-api-gateway)
- [Q26. Как организовать мониторинг и логирование API Gateway?](#q26-как-организовать-мониторинг-и-логирование-api-gateway)
- [Q27. Какие anti-паттерны связаны с API Gateway?](#q27-какие-anti-паттерны-связаны-с-api-gateway)

**Продвинутые темы**
- [Q28. (!) Как реализовать request/response трансформацию на уровне Gateway?](#q28--как-реализовать-requestresponse-трансформацию-на-уровне-gateway)
- [Q29. Как настроить Kong API Gateway для rate limiting и аутентификации?](#q29-как-настроить-kong-api-gateway-для-rate-limiting-и-аутентификации)
- [Q30. (!) Как организовать observability (метрики, трейсинг, логи) для API Gateway?](#q30--как-организовать-observability-метрики-трейсинг-логи-для-api-gateway)
- [Q31. (!) Алгоритмы Rate Limiting: Token Bucket, Leaky Bucket, Fixed Window, Sliding Window](#q31--алгоритмы-rate-limiting-token-bucket-leaky-bucket-fixed-window-sliding-window)
- [Q32. (!) API Gateway vs Service Mesh: когда что выбирать?](#q32--api-gateway-vs-service-mesh-когда-что-выбирать)
- [Q33. Как работает gRPC-Web через API Gateway?](#q33-как-работает-grpc-web-через-api-gateway)
- [Q34. WebSocket через API Gateway: sticky sessions и масштабирование](#q34-websocket-через-api-gateway-sticky-sessions-и-масштабирование)
- [Q35. API Gateway в serverless архитектуре (AWS API Gateway)](#q35-api-gateway-в-serverless-архитектуре-aws-api-gateway)
- [Q36. GraphQL через API Gateway: federation и schema stitching](#q36-graphql-через-api-gateway-federation-и-schema-stitching)
- [Q37. (!) Стратегии версионирования API через Gateway](#q37--стратегии-версионирования-api-через-gateway)
- [Q38. (!) Retry и Circuit Breaker на уровне API Gateway](#q38--retry-и-circuit-breaker-на-уровне-api-gateway)

---

## Q1. (!) Что такое API Gateway и зачем он нужен?

```text
Три клиента используют один публичный API магазина. За ним отдельно развёрнуты пользователи, каталог и заказы. Адреса и число экземпляров меняются при релизах. Какой компонент стоит поставить на клиентской границе и какой контракт он должен сохранить?
```

```mermaid
graph LR
    W[Web] --> D["api.example.test"]
    M[Mobile] --> D
    P[Партнёр] --> D
    U["Пользователи: 2 реплики"]
    O["Заказы: 3 реплики"]
    C["Каталог: адрес меняется при релизе"]
```

**API Gateway** -- серверный вход для выбранных клиентских API в микросервисной архитектуре. Он принимает запрос, маршрутизирует его к нужному backend-сервису и может применить общие политики. Для некоторых сценариев отдельный BFF или сервис композиции собирает ответы нескольких сервисов. Клиент видит согласованный API, а топология backend остаётся внутренней деталью.

```mermaid
graph LR
    C1[Web Client] --> GW[API Gateway]
    C2[Mobile Client] --> GW
    C3[Partner API] --> GW
    GW --> S1[User Service]
    GW --> S2[Order Service]
    GW --> S3[Product Service]
    GW --> S4[Payment Service]
```

**Какие проблемы он решает:**

- **Единая точка входа** -- клиенты обращаются к одному URL вместо десятков адресов сервисов.
- **Скрытие внутренней структуры** -- клиенту достаточно публичного адреса. Сервисы можно дробить и перемещать при сохранении внешнего контракта.
- **Инкапсуляция cross-cutting concerns** -- общие правила входа, логирование и rate limiting обслуживаются на границе. Доменные проверки остаются в сервисах.
- **Упрощение клиентского кода** -- клиент не занимается обнаружением сервисов и агрегацией данных; вместо пяти вызовов делает один.
- **Протокольная трансляция** -- наружу можно отдавать REST, а внутри общаться по gRPC.

**Что было бы без Gateway:** каждый клиент знал бы адреса всех сервисов и сам обрабатывал бы ошибки, аутентификацию и ретраи. Эта логика расползлась бы по всем клиентам (web, mobile, партнёры), а любое изменение топологии сервисов ломало бы их. Gateway убирает это дублирование и тесную связанность.

---

## Q2. (!) Какие основные обязанности API Gateway?

```text
Для POST /orders/42/cancel требуется проверить токен, ограничить частоту запросов и решить, вправе ли пользователь отменить конкретный заказ. Владелец заказов хранит актуального покупателя и состояние заказа. Где выполнить каждую проверку?
```

API Gateway может выполнять общие задачи на границе API. Нужный набор зависит от архитектуры. Часть политик остаётся на ingress, часть в отдельных сервисах. Доменную авторизацию сервис-владелец проверяет сам.

| Обязанность | Описание |
|---|---|
| **Маршрутизация** | Направление запросов к нужному backend-сервису по URL, заголовкам, параметрам |
| **Аутентификация/Авторизация** | Проверка личности и доступа к маршруту до передачи запроса сервису; права на доменный объект проверяет сервис-владелец |
| **Rate Limiting** | Ограничение количества запросов от клиента за единицу времени |
| **Трансформация запросов** | Модификация заголовков, тела, query-параметров |
| **Агрегация** | Объединение ответов нескольких сервисов в один для клиента |
| **Кэширование** | Кэширование часто запрашиваемых ответов |
| **Балансировка нагрузки** | Распределение запросов между инстансами сервиса |
| **Circuit Breaker** | Защита от каскадных сбоев при недоступности backend |
| **Логирование и мониторинг** | Централизованный сбор метрик, трейсов, логов |
| **CORS** | Управление Cross-Origin Resource Sharing |
| **SSL Termination** | Завершение TLS на уровне Gateway |

**Что важно на собеседовании.** Таблица описывает возможные функции, а не обязательный набор одного Gateway. Расчёт цены, валидацию заказа и проверку прав на конкретный заказ сохраняют в доменных сервисах. Когда для маршрутизации требуется знать бизнес-смысл данных, границу ответственности стоит пересмотреть.

---

## Q3. (!) Чем API Gateway отличается от Reverse Proxy?

```text
Два сервиса уже работают за прокси, завершающим TLS и выбирающим upstream. Партнёрам нужен публичный контракт с отдельными маршрутами, квотами и правилами доступа. Как отличить новую архитектурную роль от возможностей уже установленного прокси?
```

**Reverse proxy** принимает запросы и пересылает их внутренним узлам. **API Gateway** описывает роль границы клиентского API: маршруты и политики задают с учётом его потребителей. Reverse proxy тоже может выполнять TLS, аутентификацию, лимиты и преобразование запроса; различие нельзя сводить к отсутствию у него этих возможностей. Один продукт может выполнять обе роли.

| Аспект | Reverse Proxy | API Gateway |
|---|---|---|
| **Уровень работы** | L4/L7 (TCP/HTTP) | L7 (Application) |
| **Основная задача** | Проксирование и балансировка | Управление API lifecycle |
| **Маршрутизация** | По сетевым и HTTP-признакам в пределах возможностей продукта | По правилам клиентского API, например по пути, методу или версии |
| **Аутентификация** | Зависит от продукта и конфигурации | Политика доступа для клиентов API |
| **Трансформация** | Зависит от конфигурации и расширений | Зависит от контрактов и поддерживаемых преобразований |
| **Rate Limiting** | Зависит от продукта и конфигурации | Лимит по выбранной идентичности клиента или маршруту |
| **Агрегация** | Возможна с расширениями | Возможна, когда этого требует контракт клиента |
| **API Management** | Зависит от продукта и конфигурации | Может включать версионирование, документацию и аналитику |
| **Примеры** | `Nginx`, `HAProxy`, `Envoy` | `Kong`, `Spring Cloud Gateway`, `AWS API Gateway` |

**Где граница размывается.** Различие не абсолютное, а по объёму функциональности: reverse proxy решает задачу транспорта, Gateway -- задачу управления API. Хорошая иллюстрация -- `Kong`: это `Nginx` (reverse proxy), на который навесили плагины аутентификации, rate limiting и аналитики, и так он стал полноценным API Gateway. То есть один продукт может играть обе роли в зависимости от конфигурации.

---

## Q4. Какие преимущества и недостатки у паттерна API Gateway?

```text
Три публичных API объединяют за одним доменом. В первом варианте шлюз запускают в одном экземпляре. Backend по-прежнему доступен внутри сети, а клиенты идут только через этот домен. Что меняется для клиентов и какие свойства развёртывания нужны границе?
```

Суть компромисса: Gateway убирает сложность из клиентов и сервисов, но сам становится критически важным звеном, через которое идёт весь трафик.

**Плюсы:**

- **Упрощение клиентского кода** -- один endpoint вместо десятков адресов.
- **Инкапсуляция** -- внутреннюю структуру можно менять, не затрагивая клиентов.
- **Централизация cross-cutting concerns** -- безопасность и логирование пишутся один раз (DRY), а не дублируются по сервисам.
- **Адаптация API под клиента** -- можно отдавать разным клиентам разные представления (паттерн BFF).
- **Протокольная изоляция** -- наружу REST, внутри gRPC/AMQP.

**Минусы:**

- **Единая точка отказа (SPOF)** -- при отказе единственного экземпляра недоступен публичный вход, даже если сервисы здоровы, поэтому он обязан быть высокодоступным.
- **Дополнительная задержка** -- каждый запрос проходит лишний сетевой hop.
- **Сложность эксплуатации** -- ещё один компонент, который надо деплоить, мониторить и масштабировать.
- **Риск «толстого» Gateway** -- соблазн положить в него бизнес-логику (anti-паттерн, см. Q27).
- **Bottleneck** -- весь трафик идёт через одну точку, и она легко становится узким местом.

Реплики Gateway размещают за балансировщиком с проверками здоровья. Состояние, обязательное между запросами, выносят в подходящее общее хранилище. Для расчёта ёмкости учитывают пиковый трафик и зависимость от балансировщика и общих хранилищ.

---

## Q5. Что такое паттерн BFF (Backend for Frontend)?

```text
Вебу нужен полный каталог, мобильному экрану нужны карточки с остатком и доставкой в одном компактном ответе. Команды выпускают клиенты независимо. Общие политики доступа должны действовать в обоих случаях. Где разместить адаптацию ответов?
```

```mermaid
graph LR
    W["Веб: полный каталог"]
    M["Mobile: карточка с остатком и доставкой"]
    C[Каталог]
    S[Остатки]
    D[Доставка]
```

**BFF (Backend for Frontend)** обслуживает контракт определённого клиентского приложения. Он может работать за общим API Gateway, который продолжает применять общие правила входа. Веб и мобильное приложение могут получить разные способы агрегации, когда их требования и циклы выпусков расходятся.

```mermaid
graph TD
    WEB[Web App] --> BFF_WEB[BFF for Web]
    MOB[Mobile App] --> BFF_MOB[BFF for Mobile]
    IOT[IoT Device] --> BFF_IOT[BFF for IoT]
    BFF_WEB --> S1[User Service]
    BFF_WEB --> S2[Product Service]
    BFF_MOB --> S1
    BFF_MOB --> S3[Notification Service]
    BFF_IOT --> S4[Telemetry Service]
```

**Зачем разделять Gateway по клиентам:**

- **Разные форматы данных** -- мобильному клиенту с медленной сетью нужны компактные ответы, веб-клиенту -- полные; общий API заставлял бы мобильник тащить лишнее.
- **Разные паттерны агрегации** -- одна страница мобильного приложения может собирать данные сразу из 5 сервисов, и эта склейка специфична именно для неё.
- **Разные требования к безопасности** -- например, пользовательская OAuth 2.0-сессия для веба и отдельная учётная запись устройства для IoT.
- **Независимые релизные циклы** -- команда мобильной разработки владеет своим BFF и катит его в своём темпе, не согласовывая изменения с web-командой.

Разделение оправдано, когда требования клиентов существенно расходятся. Оно добавляет несколько клиентских backend с собственными контрактами и стоимостью эксплуатации. Для похожих клиентов может хватить одного общего API.

[Паттерн Backends for Frontends в Azure Architecture Center](https://learn.microsoft.com/en-us/azure/architecture/patterns/backends-for-frontends).

**Подробнее** о реализации BFF с `Spring Cloud Gateway` и `OAuth 2.0` -- в [вопросах по Spring Cloud](../frameworks/spring/spring-cloud-interview.md).

---

## Q6. (!) Что такое Spring Cloud Gateway и на чём он основан?

```text
В Spring Cloud Gateway 4.3 приложение A использует spring-cloud-starter-gateway-server-webflux, приложение B использует spring-cloud-starter-gateway-server-webmvc. Как различаются серверные стеки и в каком случае блокирующий вызов в обработчике особенно опасен?
```

`Spring Cloud Gateway` представляет собой проект Spring для маршрутизации запросов и сквозных задач на границе API. У **Server WebFlux** стек основан на Spring WebFlux и Project Reactor; при типовой конфигурации он использует Reactor Netty. Это неблокирующая обработка сетевого I/O, поэтому внутри такого Gateway нельзя бездумно выполнять блокирующие операции.

У проекта есть и отдельный вариант **Server Web MVC** на Servlet-стеке. Утверждение «Spring Cloud Gateway несовместим с Spring MVC» неверно для семейства в целом: конфигурация, фильтры и зависимости зависят от выбранного варианта и версии. Старый `spring-cloud-starter-gateway` относится к WebFlux-варианту, а в новых выпусках используются отдельные starter-артефакты. Не смешивайте документацию WebFlux и MVC при копировании примеров.

В примерах используется Spring Cloud Gateway Server WebFlux 4.3.5 из ветки Spring Cloud 2025.0 для Spring Boot 3.5.x. Для свойств WebFlux в этой ветке используется префикс `spring.cloud.gateway.server.webflux`. Старый префикс встречается в ранних версиях и в отдельных примерах документации. [Выпуск Spring Cloud 2025.0](https://github.com/spring-cloud/spring-cloud-release/wiki/Spring-Cloud-2025.0-Release-Notes), [свойства Gateway 4.3.5](https://docs.spring.io/spring-cloud-gateway/reference/4.3/configprops.html).

---

## Q7. (!) Что такое Route, Predicate и Filter в Spring Cloud Gateway?

```text
Server WebFlux 4.3.5. Маршрут orders имеет URI http://orders:8080, условия Path=/api/orders/** и Method=GET и обработку StripPrefix=1. На входе GET /api/orders/42. Какая часть конфигурации выбирает маршрут, а какая изменяет путь к сервису?
```

```mermaid
graph LR
    R["GET /api/orders/42"]
    P["Path=/api/orders/**, Method=GET"]
    F["StripPrefix=1"]
    U["http://orders:8080"]
```

Это три кирпичика, из которых складывается вся конфигурация `Spring Cloud Gateway`. Их связь проще всего описать так: **Route** говорит «куда», **Predicate** -- «при каких условиях», **Filter** -- «что по дороге сделать».

**Route** (маршрут) -- основная единица конфигурации; описывает, куда направить запрос. Состоит из:
- `id` -- уникальный идентификатор маршрута;
- `uri` -- целевой адрес backend-сервиса;
- `predicates` -- условия, по которым выбирается этот маршрут;
- `filters` -- модификации запроса и ответа.

**Predicate** (предикат) -- условие, которому должен удовлетворять входящий запрос, чтобы сработал маршрут (по пути, методу, заголовку и т.д.). DSL поддерживает синхронные проверки и адаптирует их к асинхронной модели `AsyncPredicate<ServerWebExchange>`. Gateway берёт первый совпавший маршрут в порядке кандидатов. Пересекающимся маршрутам можно явно задать `order`, где меньшее значение идёт раньше. В сценарии совпадают оба предиката и `StripPrefix=1` передаёт `/orders/42`. [Предикаты WebFlux 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/request-predicates-factories.html).

**Filter** (фильтр) -- компонент, который что-то делает с запросом или ответом: pre-filter правит запрос до отправки в backend, post-filter -- ответ перед возвратом клиенту. Именно фильтры выполняют всю «работу» Gateway: аутентификацию, добавление заголовков, rate limiting, трансформацию.

```mermaid
graph LR
    REQ[HTTP Request] --> P{Predicate<br/>Match?}
    P -->|Да| F1[Pre-Filter 1]
    P -->|Нет| NEXT[Next Route]
    F1 --> F2[Pre-Filter N]
    F2 --> SVC[Backend Service]
    SVC --> PF1[Post-Filter N]
    PF1 --> PF2[Post-Filter 1]
    PF2 --> RES[HTTP Response]
```

---

## Q8. Как настроить маршрутизацию через YAML и Java DSL?

```text
Server WebFlux 4.3.5. GET и POST /api/users/{id} должны идти на http://localhost:8081 по пути /users/{id}. DELETE не входит в этот маршрут. Как задать эквивалентное поведение в YAML и Java DSL?
```

Маршруты задаются декларативно в YAML или программно через Java DSL. Логика одна и та же -- набор `Route` с предикатами и фильтрами. Оба варианта ниже задают одинаковые правила в Server WebFlux 4.3.5. Это альтернативные конфигурации. Для маршрута заказов дополнительно нужны LoadBalancer, интеграция CircuitBreaker и обработчик fallback.

**YAML-конфигурация** (декларативный подход):

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: user-service
              uri: http://localhost:8081
              predicates:
                - Path=/api/users/**
                - Method=GET,POST
              filters:
                - AddRequestHeader=X-Request-Source, gateway
                - RewritePath=/api/users/(?<segment>.*), /users/$\{segment}

            - id: order-service
              uri: lb://order-service  # через Service Discovery
              predicates:
                - Path=/api/orders/**
                - Header=X-Api-Version, v2
              filters:
                - name: CircuitBreaker
                  args:
                    name: orderCB
                    fallbackUri: forward:/fallback/orders
```

**Java DSL** (программный подход):

```java
@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("user-service", r -> r
                .path("/api/users/**")
                .and().method(HttpMethod.GET, HttpMethod.POST)
                .filters(f -> f
                    .addRequestHeader("X-Request-Source", "gateway")
                    .rewritePath("/api/users/(?<segment>.*)", "/users/${segment}"))
                .uri("http://localhost:8081"))
            .route("order-service", r -> r
                .path("/api/orders/**")
                .and().header("X-Api-Version", "v2")
                .filters(f -> f
                    .circuitBreaker(c -> c
                        .setName("orderCB")
                        .setFallbackUri("forward:/fallback/orders")))
                .uri("lb://order-service"))
            .build();
    }
}
```

В обоих вариантах `GET /api/users/42` превращается в `GET /users/42`, а `DELETE /api/users/42` не выбирает этот маршрут. В YAML ссылка на именованную группу записана как `$\{segment}`, чтобы Spring не обработал её как placeholder. В Java DSL используется обычная строка `${segment}`. [RewritePath в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/rewritepath-factory.html).

**Что выбрать.** YAML удобен для простых маршрутов и может храниться в Config Server. Обновление без перезапуска требует настроенного механизма refresh. Java DSL берут, когда маршрутизация опирается на код или бины кастомных фильтров; изменение кода требует новой сборки.

---

## Q9. Какие встроенные предикаты (Route Predicates) существуют?

```text
Server WebFlux 4.3.5. Единственный маршрут имеет Path=/api/v2/**, Method=GET и Header=Accept, application/json. Сравните GET с Accept: application/json, GET без заголовка и POST с Accept: application/json. У всех путь /api/v2/users.
```

Предикаты определяют, при каких условиях запрос попадёт на маршрут. `Spring Cloud Gateway` поставляет готовый набор `RoutePredicateFactory` -- их хватает для большинства задач, кастомный предикат нужен редко:

| Предикат | Описание | Пример |
|---|---|---|
| `Path` | Совпадение по пути | `Path=/api/users/**` |
| `Method` | HTTP-метод | `Method=GET,POST` |
| `Header` | Наличие/значение заголовка | `Header=X-Api-Key, \w+` |
| `Query` | Наличие/значение query-параметра | `Query=category, electronics` |
| `Host` | Хост запроса | `Host=**.example.com` |
| `Cookie` | Наличие/значение cookie | `Cookie=session, \w+` |
| `After` | Запрос после указанного времени | `After=2026-01-01T00:00:00+03:00` |
| `Before` | Запрос до указанного времени | `Before=2026-12-31T23:59:59+03:00` |
| `Between` | Запрос в интервале времени | `Between=..., ...` |
| `RemoteAddr` | IP-адрес клиента | `RemoteAddr=192.168.1.0/24` |
| `Weight` | Распределение трафика по весу | `Weight=group1, 80` |
| `CloudFoundryRouteService` | Cloud Foundry-специфичный | -- |

Несколько предикатов в одном маршруте комбинируются по логическому **И** -- запрос обязан удовлетворять всем сразу:

```yaml
predicates:
  - Path=/api/v2/**
  - Method=GET
  - Header=Accept, application/json
```

Совпадёт только первый запрос. `Header` проверяет регулярное выражение для значения заголовка, поэтому наличие заголовка и значение `application/json` здесь входят в условие. При работе за прокси для правил по IP явно задают доверенную границу, а не принимают произвольный присланный клиентом `X-Forwarded-For`. [Предикаты WebFlux 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/request-predicates-factories.html).

---

## Q10. (!) Какие типы фильтров существуют в Spring Cloud Gateway?

```text
Server WebFlux 4.3.5. Для любого выбранного маршрута нужно измерить длительность, для /catalog/** нужно изменить заголовок запроса, а для /orders/** добавить заголовок к ответу. Как различить область действия и момент выполнения?
```

Фильтры классифицируют по двум независимым осям: **по области применения** (один маршрут или все) и **по фазе выполнения** (до или после backend). Один и тот же фильтр одновременно характеризуется обеими осями.

**1. По области применения:**

| Тип | Описание | Пример |
|---|---|---|
| `GatewayFilter` | Применяется к конкретному маршруту | `AddRequestHeader`, `RewritePath` |
| `GlobalFilter` | Входит в цепочку всех совпавших маршрутов | Логирование, метрики |

**2. По фазе выполнения:**

| Фаза | Когда выполняется | Типичное использование |
|---|---|---|
| **Pre-filter** | До отправки запроса в backend | Аутентификация, добавление заголовков, rate limiting |
| **Post-filter** | При завершении вложенной части цепочки, согласно оператору Reactor | Измерение длительности, работа с ответом до его фиксации |

**3. Основные встроенные GatewayFilter фабрики:**

- **Заголовки**: `AddRequestHeader`, `AddResponseHeader`, `RemoveRequestHeader`, `RemoveResponseHeader`, `SetRequestHeader`, `SetResponseHeader`
- **Пути**: `RewritePath`, `StripPrefix`, `PrefixPath`, `SetPath`
- **Параметры**: `AddRequestParameter`, `RemoveRequestParameter`
- **Отказоустойчивость**: `CircuitBreaker`, `Retry`, `RequestRateLimiter`
- **Размер**: `RequestSize` -- ограничение размера тела запроса
- **Редиректы**: `RedirectTo` -- HTTP-редирект
- **Тело**: `ModifyRequestBody`, `ModifyResponseBody` -- трансформация тела

---

## Q11. (!) Как написать кастомный GatewayFilter?

```text
Server WebFlux 4.3.5. На маршрутах orders и catalog нужен один повторно используемый механизм измерения времени до успешного завершения вложенной цепочки. Обычный маршрутный фильтр с положительным order выполняется внутри NettyWriteResponseFilter с order = -1. Из YAML передают thresholdMs=500 и thresholdMs=1000. Общий endpoint /health в эту цепочку не входит. Как связать параметры с исполняемым фильтром?
```

Кастомный `GatewayFilter` для конкретного маршрута создаётся как наследник `AbstractGatewayFilterFactory`. Класс-фабрика принимает типобезопасный объект `Config` (его поля задаются в YAML через `args`) и возвращает сам фильтр из метода `apply`. Фильтр ниже измеряет длительность вложенной цепочки и пишет предупреждение при превышении порога.

```java
@Component
public class RequestTimingGatewayFilterFactory
        extends AbstractGatewayFilterFactory<RequestTimingGatewayFilterFactory.Config> {

    private static final Logger log = LoggerFactory.getLogger(RequestTimingGatewayFilterFactory.class);

    public RequestTimingGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            long startTime = System.nanoTime();
            String path = exchange.getRequest().getURI().getPath();

            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                long duration = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);
                if (config.isLogEnabled()) {
                    log.info("Request to {} took {} ms", path, duration);
                }
                if (duration > config.getThresholdMs()) {
                    log.warn("Slow request to {}: {} ms (threshold: {} ms)",
                             path, duration, config.getThresholdMs());
                }
            }));
        };
    }

    @Data
    public static class Config {
        private boolean logEnabled = true;
        private long thresholdMs = 1000;
    }
}
```

Использование в YAML:

```yaml
filters:
  - name: RequestTiming
    args:
      logEnabled: true
      thresholdMs: 500
```

В примере используется Lombok `@Data` для свойств конфигурации и `java.util.concurrent.TimeUnit` для перевода в миллисекунды. Если вложенная цепочка успешно завершилась за 720 мс, маршрут с порогом 500 мс выдаст предупреждение. При пороге 1000 мс останется обычная запись, если `logEnabled=true`.

Внешний [NettyWriteResponseFilter](https://github.com/spring-cloud/spring-cloud-gateway/blob/v4.3.5/spring-cloud-gateway-server/src/main/java/org/springframework/cloud/gateway/filter/NettyWriteResponseFilter.java) может ещё писать тело ответа после этого замера. Если заголовки пришли через 80 мс и вложенная цепочка на этом завершилась, а клиент получил последний байт через 720 мс, предупреждения при пороге 500 мс не будет. Для времени записи на шлюзе измеряют завершение внешней цепочки, охватывающей запись. Получение всего ответа измеряют на клиенте.

Фильтр фиксирует `startTime` до вызова `chain.filter(exchange)`. Код внутри `then(...)` выполняется при успешном завершении вложенной цепочки. При ошибке или отмене `then(...)` этот замер пропустит. Для метрик по всем терминальным исходам используют соответствующий сигнал, например `doFinally`, и отдельно классифицируют его. Имя фабрики `RequestTimingGatewayFilterFactory` даёт короткое имя фильтра в YAML -- `RequestTiming` (суффикс `GatewayFilterFactory` отбрасывается).

---

## Q12. Что такое GlobalFilter и чем он отличается от GatewayFilter?

```text
Server WebFlux 4.3.5. Для всех совпавших маршрутов нужен новый внутренний X-Request-Id, а у каталога своя правка пути. Путь /missing не соответствует ни одному маршруту. Какие компоненты будут вызваны на каждом пути?
```

**`GlobalFilter`** применяется ко **всем** маршрутам автоматически, как только бин зарегистрирован, -- его не надо прописывать в каждом маршруте. Этим он и отличается от `GatewayFilter`, который привязан к конкретному маршруту. При отсутствии совпавшего маршрута цепочки `GlobalFilter` нет. Для обработки на уровне всего WebFlux-приложения, включая запросы без маршрута, служит `WebFilter`. Пример добавляет внутренний `X-Request-Id` в запрос перед передачей дальше.

```java
@Component
public class RequestLoggingGlobalFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingGlobalFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String requestId = UUID.randomUUID().toString();
        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
            .header("X-Request-Id", requestId)
            .build();

        log.info("[{}] {} {} from {}",
            requestId,
            exchange.getRequest().getMethod(),
            exchange.getRequest().getURI().getPath(),
            exchange.getRequest().getRemoteAddress());

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return -1; // чем ниже число, тем раньше выполняется
    }
}
```

| Аспект | `GatewayFilter` | `GlobalFilter` |
|---|---|---|
| Область | Конкретный маршрут | Все маршруты |
| Конфигурация | В YAML/DSL маршрута | Автоматически через `@Component` |
| Создание | `AbstractGatewayFilterFactory` | Реализация `GlobalFilter` |
| Типичное применение | Трансформация, retry | Логирование и метрики для выбранных маршрутов |

---

## Q13. Как работает цепочка фильтров и порядок их выполнения?

```text
Server WebFlux 4.3.5. Глобальные G1/G2 имеют order -2 и 5, маршрутные R1/R2 имеют order 1 и 6. Все добавляют метку до chain.filter и следующую метку после его успешного завершения. Какую последовательность увидим при успешном backend-ответе?
```

```mermaid
graph LR
    G1["G1: -2, Global"]
    G2["G2: 5, Global"]
    R1["R1: 1, Route"]
    R2["R2: 6, Route"]
    S[Backend]
```

Все фильтры -- и глобальные, и привязанные к маршруту -- собираются в единую цепочку и сортируются по значению `order` (интерфейс `Ordered`). Каждый фильтр оборачивает вложенную часть цепочки. Для обычной успешной цепочки последовательность получается из вложенности. Фильтр, который возвращает ответ без вызова `chain.filter`, останавливает дальнейший проход.

```mermaid
graph TD
    REQ[Входящий запрос] --> GF1[Global Pre-Filter<br/>order = -2]
    GF1 --> RF1[Route Pre-Filter<br/>order = 1]
    RF1 --> GF2[Global Pre-Filter<br/>order = 5]
    GF2 --> RF2[Route Pre-Filter<br/>order = 6]
    RF2 --> SVC[Backend Service]
    SVC --> RF2P[Route Post-Filter<br/>order = 6]
    RF2P --> GF2P[Global Post-Filter<br/>order = 5]
    GF2P --> RF1P[Route Post-Filter<br/>order = 1]
    RF1P --> GF1P[Global Post-Filter<br/>order = -2]
    GF1P --> RES[Ответ клиенту]
```

**Правила порядка:**

1. **Pre-фаза** -- фильтры идут в порядке возрастания `order` (от меньшего к большему).
2. **Post-фаза** -- в обратном порядке (от большего к меньшему), как при разворачивании стека.
3. `GlobalFilter` и `GatewayFilter` сортируются **вместе** в одной цепочке -- глобальный фильтр с `order = 5` встанет между двумя маршрутными с `order = 4` и `order = 6`.
4. Для фильтров с одинаковым порядком не полагайтесь на порядок объявления: задайте явный `order`, если последовательность важна.

Для видимых значений порядок такой: `G1 pre → R1 pre → G2 pre → R2 pre → backend → R2 post → G2 post → R1 post → G1 post`. Если post-оператор требует успешного завершения, на ошибке он не сработает. Для изменения заголовка нужно также учесть момент фиксации ответа. Spring Security WebFlux работает в отдельной цепочке `WebFilter`. [Global filters в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/global-filters.html).

---

## Q14. Какие встроенные фильтры для трансформации запросов и ответов существуют?

```text
Server WebFlux 4.3.5. На входе GET /api/items/42 с Cookie и без source. Downstream ждёт /items/42?source=gateway без Cookie. Нужно также обработать JSON-ответ. Какие изменения можно описать готовыми фильтрами и где задаётся преобразование тела?
```

Трансформация заголовков и пути запроса покрывается встроенными фильтрами -- кастомный код не нужен. Для тела запроса/ответа есть `ModifyRequestBody`/`ModifyResponseBody`. Ниже -- типовой набор для запроса (правка заголовков, пути, параметров, размера):

**Трансформация запросов:**

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: transform-example
              uri: http://backend:8080
              predicates:
                - Path=/api/**
              filters:
                # Добавление заголовка
                - AddRequestHeader=X-Tenant-Id, default
                # Удаление заголовка
                - RemoveRequestHeader=Cookie
                - StripPrefix=1
                # Добавление query-параметра
                - AddRequestParameter=source, gateway
                # Ограничение размера запроса
                - name: RequestSize
                  args:
                    maxSize: 5000000B
```

В этом маршруте запрос доходит как `/items/42?source=gateway` без `Cookie`. `RewritePath` можно применить вместо `StripPrefix`, если нужна произвольная подстановка по регулярному выражению. `RequestSize` сравнивает `Content-Length` с лимитом и отвечает `413` при превышении. Для потоков без этого заголовка нужен отдельный контроль фактически прочитанных байтов. [RequestSize в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/requestsize-factory.html).

Для тела ответа удобен `modifyResponseBody` в Java DSL для успешного JSON-ответа на маршруте, где backend отдаёт JSON. Настроенный JSON-кодек собирает документ в один `JsonNode`. Даже у маленького GET-запроса ответ может быть больше лимита буферизации декодера. Фильтр `RequestSize` ограничивает входящий запрос. Для открытого потока событий такая обёртка не годится, поскольку для выдачи результата ей нужен законченный документ.

**Трансформация ответов (программно)** с `JsonNode`, `ObjectNode` и `JsonNodeFactory` из Jackson 2.

```java
@Bean
public RouteLocator routes(RouteLocatorBuilder builder) {
    return builder.routes()
        .route("modify-response", r -> r
            .path("/api/data/**")
            .filters(f -> f.modifyResponseBody(JsonNode.class, JsonNode.class,
                (exchange, body) -> {
                    var status = exchange.getResponse().getStatusCode();
                    if (body == null) {
                        return Mono.empty();
                    }
                    if (status == null || !status.is2xxSuccessful()) {
                        return Mono.just(body);
                    }
                    ObjectNode envelope = JsonNodeFactory.instance.objectNode();
                    envelope.put("status", "ok");
                    envelope.set("data", body);
                    return Mono.just(envelope);
                }))
            .uri("http://data-service:8080"))
        .build();
}
```

---

## Q15. (!) Как реализовать аутентификацию и авторизацию через API Gateway?

```text
Spring Security 6.5 и Server WebFlux 4.3.5. API принимает Bearer JWT с issuer и audience системы заказов, браузерные сессии здесь отсутствуют. Маршрут /orders/42 доступен по scope orders.read, а конкретный заказ должен принадлежать пользователю. Где проверять оба условия?
```

Для WebFlux Gateway обычно применяют Spring Security. `SecurityWebFilterChain` задаёт доступ к маршрутам, а OAuth2 Resource Server валидирует Bearer JWT по настроенному issuer/JWK. Если Gateway действует как OAuth2 client, `TokenRelay` может передать токен downstream. Права на конкретный заказ или другой доменный объект остаются обязанностью сервиса, который владеет этим объектом.

Проверять JWT вручную в `GlobalFilter` без необходимости опасно: легко ошибиться в проверке подписи, issuer, audience, сроков и ротации ключей. Передача личности через `X-User-*` допустима только при защищённой границе доверия: клиентские одноимённые заголовки удаляют, а сервисы не должны быть доступны в обход Gateway. Для cookie-сессий отдельно оценивают CSRF; отключение CSRF не является правилом для всех Gateway.

```java
@Bean
SecurityWebFilterChain security(ServerHttpSecurity http) {
    return http.authorizeExchange(ex -> ex
            .pathMatchers("/public/**").permitAll()
            .pathMatchers(HttpMethod.GET, "/orders/**").hasAuthority("SCOPE_orders.read")
            .anyExchange().denyAll())
        .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()))
        .build();
}
```

Для этого примера Boot 3.5 получает JWT-настройки через `spring.security.oauth2.resourceserver.jwt.issuer-uri` и `spring.security.oauth2.resourceserver.jwt.audiences`. Если определить собственный `ReactiveJwtDecoder`, валидаторы issuer и audience должны быть настроены и в нём. Невалидный Bearer даёт `401`, действительный токен без нужного scope даёт `403`. Заказ другого пользователя остаётся недоступным даже с `orders.read`, поскольку сервис проверяет владельца.

Источники: [Spring Cloud Gateway Security](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/spring-security.html), [Spring Security 6.5 Reactive Resource Server](https://docs.spring.io/spring-security/reference/6.5/reactive/oauth2/resource-server/jwt.html), [свойства Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/appendix/application-properties/index.html#application-properties.security.spring.security.oauth2.resourceserver.jwt.audiences).

---

## Q16. Как настроить CORS в Spring Cloud Gateway?

```text
Server WebFlux 4.3.5. Браузер https://frontend.example.com перед POST /api/orders посылает OPTIONS с Access-Control-Request-Method: POST. Маршрут объявлен только для POST. Разрешён один origin, backend заголовков CORS не добавляет. Отдельная цепочка Spring Security в этом сценарии не включена. Как обработать предварительный запрос?
```

CORS задаёт, из каких origin браузер может читать ответы. В сценарии браузер сначала проверяет разрешение отдельным `OPTIONS`. Предикат `Method=POST` такой запрос не выбирает, поэтому общую политику регистрируют и в `SimpleUrlHandlerMapping`. Если включён Spring Security, CORS обрабатывают до проверок безопасности, поскольку preflight приходит без пользовательской сессии. [CORS в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/cors-configuration.html), [свойства 4.3.5](https://docs.spring.io/spring-cloud-gateway/reference/4.3/configprops.html), [CORS в Spring Security 6.5](https://docs.spring.io/spring-security/reference/6.5/reactive/integrations/cors.html).

**Глобальная CORS-конфигурация через YAML:**

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          globalcors:
            add-to-simple-url-handler-mapping: true
            cors-configurations:
              '[/**]':
                allowedOrigins:
                  - "https://frontend.example.com"
                allowedMethods:
                  - GET
                  - POST
                allowedHeaders:
                  - Content-Type
                  - Authorization
                exposedHeaders:
                  - "X-Request-Id"
                  - "X-Total-Count"
                allowCredentials: true
                maxAge: 3600
```

Для `OPTIONS` с разрешённым origin и методом Spring выдаёт `Access-Control-Allow-Origin` и разрешённые методы. После положительного ответа браузер выполняет фактический POST, к которому применяются обычные проверки доступа. Для варианта со Spring Security тот же реактивный `CorsConfigurationSource` можно подключить через `http.cors(...)`. YAML и `CorsWebFilter` ниже иллюстрируют альтернативные способы обработки.

Пример программной конфигурации рассчитан на приложение без отдельной цепочки Spring Security.

```java
@Bean
public CorsWebFilter corsWebFilter() {
    CorsConfiguration config = new CorsConfiguration();
    config.addAllowedOrigin("https://frontend.example.com");
    config.addAllowedMethod("GET");
    config.addAllowedMethod("POST");
    config.addAllowedHeader("Content-Type");
    config.addAllowedHeader("Authorization");
    config.setAllowCredentials(true);
    config.setMaxAge(3600L);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);
    return new CorsWebFilter(source);
}
```

**Частый баг -- дублирование заголовков.** Если CORS настроен и на Gateway, и на backend-сервисе, в ответе окажется два значения `Access-Control-Allow-Origin`. Браузер по спецификации воспринимает это как ошибку и блокирует ответ. Решение -- либо настраивать CORS только в одном месте (на Gateway), либо удалить повтор одинакового значения фильтром `DedupeResponseHeader`. `RETAIN_UNIQUE` сохраняет разные значения, поэтому конфликт между двумя политиками требует исправить сами политики.

```yaml
filters:
  - DedupeResponseHeader=Access-Control-Allow-Origin Access-Control-Allow-Credentials, RETAIN_UNIQUE
```

---

## Q17. Как реализовать OAuth 2.0 Token Relay через Gateway?

```text
Server WebFlux 4.3.5 и Spring Security 6.5. Пользователь вошёл по authorization code через регистрацию keycloak. В текущей сессии OAuth2AuthenticationToken указывает на keycloak. У авторизованного клиента этой же регистрации есть действующий access token с аудиторией и правами, которые требует Orders. Браузер присылает только cookie сессии. Как шлюзу вызвать Orders от имени пользователя?
```

```mermaid
graph LR
    B["Браузер: cookie сессии"] --> G[Gateway]
    A[Authorization Server]
    O["Orders: Resource Server"]
```

**Token Relay** -- паттерн, при котором `API Gateway` сам выступает `OAuth 2.0 Client`: проводит пользователя через логин на Authorization Server, получает access token и затем «передаёт» (relay) его downstream-сервисам в заголовке `Authorization`. Ключевая выгода -- браузеру не отдаётся access token: его хранит серверная сторона OAuth2-клиента, а наружу клиент работает по обычной cookie-сессии. Это основа BFF-паттерна безопасности для SPA.

```mermaid
sequenceDiagram
    participant U as User
    participant GW as API Gateway<br/>(OAuth2 Client)
    participant AS as Auth Server<br/>(Keycloak)
    participant SVC as Backend Service<br/>(Resource Server)

    U->>GW: GET /api/resource (без токена)
    GW->>AS: Redirect to login
    U->>AS: Вводит credentials
    AS-->>U: Redirect to callback with authorization code
    U->>GW: Callback with authorization code
    GW->>AS: Exchange code → Access Token
    GW->>SVC: GET /resource + Bearer Token
    SVC->>GW: Response
    GW->>U: Response
```

**Конфигурация:**

```yaml
spring:
  security:
    oauth2:
      client:
        provider:
          keycloak:
            issuer-uri: https://auth.example.com/realms/my-realm
        registration:
          keycloak:
            client-id: gateway-client
            client-secret: ${KEYCLOAK_SECRET}
            scope: openid,profile
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: orders
              uri: lb://orders
              predicates:
                - Path=/api/orders/**
              filters:
                - TokenRelay=
```

Добавляют OAuth2 Client и настраивают `oauth2Login` в `SecurityWebFilterChain`. `TokenRelay=` без ID регистрации берёт access token авторизованного клиента текущего OAuth2-входа. Здесь ID регистрации равен `keycloak`. Cookie связывает браузер с сессией шлюза, а ID token подтверждает вход пользователя для клиента. Orders ожидает access token. Если вход выполнен через `portal-login`, а нужный токен доступен только у авторизованного клиента регистрации `orders-client`, задают `TokenRelay=orders-client`. Пустая настройка выбрала бы `portal-login`. Фильтр подставляет `Authorization: Bearer ...` для вызова downstream, а Resource Server проверяет срок, аудиторию и права токена. `TokenRelay` не заменяет вход пользователя и сам не выдаёт токен. Для отказоустойчивой cookie-сессии отдельно проектируют хранилище сессий и authorized clients. Встроенный сервис authorized clients по умолчанию хранит данные в памяти. [TokenRelay в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/tokenrelay-factory.html).

---

## Q18. (!) Как реализовать Rate Limiting в API Gateway?

```text
Server WebFlux 4.3.5, два экземпляра Gateway и один Redis. Один клиент последовательно отправляет 6 запросов через A и 5 через B. Обе реплики используют RedisRateLimiter с одним и тем же доступным Redis, routeId=rate-limited-service и одинаковыми настройками. На обеих KeyResolver возвращает имя user42 из проверенного Principal. Статус отказа RequestRateLimiter оставлен по умолчанию. Refill 10 токенов/с, ёмкость 20, запрос стоит 2, корзина полная. Сколько запросов пропустит ограничитель без пополнения и как он обработает последний?
```

`RequestRateLimiter` делегирует решение реализации `RateLimiter`. С `RedisRateLimiter` и реактивным драйвером Redis он использует общий token bucket. В версии 4.3.5 префикс ключей Redis включает `routeId` и результат `KeyResolver`. Поэтому после шести запросов через A для B остаётся `20 − 6 × 2 = 8` токенов. Если при развёртывании сменить ID на `orders-old` и `orders-new` и начать с двух полных корзин, все 6 и 5 запросов пройдут даже в одном Redis. Локальные счётчики на трёх репликах обычно дают три отдельных бюджета.

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: rate-limited-service
              uri: lb://api-service
              predicates:
                - Path=/api/**
              filters:
                - name: RequestRateLimiter
                  args:
                    redis-rate-limiter.replenishRate: 10   # токенов в секунду
                    redis-rate-limiter.burstCapacity: 20   # ёмкость в токенах
                    redis-rate-limiter.requestedTokens: 2  # токенов за запрос
                    key-resolver: "#{@userKeyResolver}"
  data:
    redis:
      host: redis
      port: 6379
```

`KeyResolver` привязывает бюджет к проверенной личности либо к иной выбранной единице учёта. За общим NAT IP группирует разных людей. Для IP-лимита учитывают адрес доверенного прокси и правила обработки forwarding-заголовков. Для API key используют идентификатор уже проверенной учётной записи.

```java
@Configuration
public class RateLimiterConfig {

    @Bean
    public KeyResolver userKeyResolver() {
        return exchange -> exchange.getPrincipal().map(Principal::getName);
    }
}
```

При превышении лимита Gateway возвращает `429 Too Many Requests` и кладёт в ответ заголовки, по которым клиент может понять своё состояние и притормозить:
- `X-RateLimit-Remaining` -- сколько токенов осталось в корзине;
- `X-RateLimit-Replenish-Rate` -- скорость пополнения токенов;
- `X-RateLimit-Burst-Capacity` -- ёмкость корзины в токенах.

При отсутствии пополнения десять запросов расходуют двадцать токенов, а одиннадцатый получает `429`. В устойчивом режиме при такой стоимости получается около пяти запросов в секунду. В версии 4.3.5 ошибка выполнения Redis-скрипта может пропустить запрос. Если политика требует блокировки при недоступном Redis, это отдельное требование к реализации ограничителя. [RedisRateLimiter 4.3.5](https://github.com/spring-cloud/spring-cloud-gateway/blob/v4.3.5/spring-cloud-gateway-server/src/main/java/org/springframework/cloud/gateway/filter/ratelimit/RedisRateLimiter.java). Отсутствующий ключ при настройках по умолчанию отклоняется по политике пустого ключа. [RequestRateLimiter в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/requestratelimiter-factory.html).

---

## Q19. (!) Как интегрировать Circuit Breaker с API Gateway?

```text
Server WebFlux 4.3.5 и Resilience4j. Breaker начинает с пустого окна в CLOSED, fallback настроен на локальный ответ 503. Окно COUNT_BASED равно 10, minimumNumberOfCalls=10, порог 50%. Из 10 одиночных GET пять завершаются HTTP 503, остальные успешны. 503 явно настроен как отказ, Retry нет. Что произойдёт с 11-м запросом сразу после десятого?
```

WebFlux-фильтр `CircuitBreaker` использует Spring Cloud CircuitBreaker с реактивным стартером Resilience4j. В `OPEN` он отклоняет новые вызовы без обращения к backend. Ограничение времени одного вызова задают отдельно. Уже выполняющиеся вызовы и число параллельных запросов требуют своих механизмов, например таймаутов и bulkhead.

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: order-service
              uri: lb://order-service
              predicates:
                - Path=/api/orders/**
              filters:
                - name: CircuitBreaker
                  args:
                    name: orderServiceCB
                    fallbackUri: forward:/fallback/orders
                    statusCodes:
                      - SERVICE_UNAVAILABLE

# Конфигурация Resilience4j
resilience4j:
  circuitbreaker:
    instances:
      orderServiceCB:
        slidingWindowType: COUNT_BASED
        slidingWindowSize: 10
        minimumNumberOfCalls: 10
        failureRateThreshold: 50
        waitDurationInOpenState: 10s
        permittedNumberOfCallsInHalfOpenState: 3
  timelimiter:
    instances:
      orderServiceCB:
        timeoutDuration: 3s
```

`minimumNumberOfCalls` нужен, чтобы порог отказов начал применяться после достаточного числа вызовов; одного размера окна для этого недостаточно. Порядок `Retry` и `CircuitBreaker` влияет на число вызовов, которые видит breaker, поэтому его проверяют при настройке конкретного маршрута. Источник: [Resilience4j CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker).

**Fallback-контроллер** -- то, что Gateway вернёт клиенту, когда «рубильник» открыт. Параметр `fallbackUri: forward:/fallback/orders` внутренне перенаправляет запрос на этот эндпоинт. Главное -- отдать осмысленный деградированный ответ (заглушку, кэш, понятную ошибку), а не повисший таймаут:

```java
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/orders")
    public ResponseEntity<Map<String, String>> ordersFallback() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(Map.of("status", "SERVICE_UNAVAILABLE"));
    }
}
```

После десяти завершившихся вызовов доля отказов равна 50%, порог достигнут. Немедленный одиннадцатый запрос минует backend и проходит через локальный fallback с HTTP `503`. По истечении периода ожидания следующие вызовы могут стать пробными в `HALF_OPEN`. Без `statusCodes` один лишь ответ HTTP `503` не становится ошибкой для этого фильтра. [CircuitBreaker в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/circuitbreaker-filter-factory.html).

Подробнее о паттернах отказоустойчивости -- в [вопросах по Resilience-паттернам](resilience-patterns-interview.md).

---

## Q20. (!) Как API Gateway интегрируется с Service Discovery?

```text
Server WebFlux 4.3.5. Eureka знает user-service с двумя экземплярами и внутренний billing-admin. Внешнему клиенту разрешён только /api/users/**. Как связать этот путь с экземплярами user-service, сохранив контроль над публикацией маршрутов?
```

```mermaid
graph LR
    U1["user-service: 8081"] --> E[Eureka]
    U2["user-service: 8082"] --> E
    B["billing-admin: 9090"] --> E
    C["Публичный клиент: /api/users/**"] --> G[Gateway]
```

При динамическом наборе инстансов DiscoveryClient избавляет Gateway от ручного перечня адресов. При подключённом Spring Cloud LoadBalancer маршрут с `uri: lb://service-name` выбирает инстанс из доступных в реестре, например Eureka или Consul. Способ получения адресов Kubernetes зависит от подключённого discovery-адаптера или сетевой конфигурации.

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          discovery:
            locator:
              enabled: false
          routes:
            - id: user-service
              uri: lb://user-service   # lb:// = load-balanced через Service Discovery
              predicates:
                - Path=/api/users/**
  application:
    name: api-gateway

eureka:
  client:
    service-url:
      defaultZone: http://eureka:8761/eureka/
```

```mermaid
graph LR
    GW[API Gateway] -->|"lb://user-service"| LB[Load Balancer<br/>Spring Cloud LoadBalancer]
    LB -->|Round Robin| US1[User Service :8081]
    LB -->|Round Robin| US2[User Service :8082]
    LB -->|Round Robin| US3[User Service :8083]
    GW <-->|Registry Lookup| EUR[Eureka Server]
    US1 <-->|Registration| EUR
    US2 <-->|Registration| EUR
    US3 <-->|Registration| EUR
```

**Нюанс auto-locator.** При `discovery.locator.enabled=true` Gateway сам генерирует маршрут для каждого сервиса в реестре: `/SERVICE-NAME/**` -> `lb://SERVICE-NAME`. Это удобно на старте и в dev, но в production опасно: наружу могут появиться маршруты к любому обнаруженному сервису, если ограничение набора не задано. Фактический доступ зависит также от сетевых правил и авторизации. Поэтому в проде локатор обычно выключают и объявляют маршруты явно -- так контролируешь, что именно публикуется. При `enabled: false` запрос к регистрации `billing-admin` позволен только при наличии отдельного подходящего маршрута. Маршрут `/api/users/**` продолжает использовать LoadBalancer. [DiscoveryClient Locator в Gateway 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/the-discoveryclient-route-definition-locator.html).

---

## Q21. Как реализовать балансировку нагрузки через Gateway?

```text
Server WebFlux 4.3.5 с Spring Cloud LoadBalancer 4.3. Реестр отдаёт стабильный список A, B, C. Для orders нужна штатная стратегия, для heavy-service нужен случайный выбор. Как задать отличия на уровне клиентов LoadBalancer?
```

Балансировку выполняет `Spring Cloud LoadBalancer` (пришёл на смену устаревшему `Ribbon`). Важно, что это **клиентская** балансировка: список инстансов берётся из Service Discovery, и сам Gateway выбирает, на какой инстанс отправить запрос -- без отдельного балансировщика-посредника. По умолчанию работает Round Robin, но стратегию можно переопределить для конкретного сервиса:

```java
@Configuration(proxyBeanMethods = false)
@LoadBalancerClient(name = "heavy-service", configuration = HeavyServiceLBConfig.class)
class LoadBalancerConfig {
}

class HeavyServiceLBConfig {

    @Bean
    ReactorLoadBalancer<ServiceInstance> randomLoadBalancer(
            Environment environment, LoadBalancerClientFactory factory) {
        String serviceId = environment.getProperty(LoadBalancerClientFactory.PROPERTY_NAME);
        return new RandomLoadBalancer(
            factory.getLazyProvider(serviceId, ServiceInstanceListSupplier.class), serviceId);
    }
}
```

Конфигурация `HeavyServiceLBConfig` загружается в дочерний контекст `heavy-service`, поэтому её не включают в общий component scan. При неизменном списке Round Robin для `orders` проходит по всем трём инстансам за три последовательных выбора с произвольной начальной позицией. Для `heavy-service` повтор одного инстанса подряд допустим. [Spring Cloud LoadBalancer 4.3](https://docs.spring.io/spring-cloud-commons/reference/4.3/spring-cloud-commons/loadbalancer.html).

**Доступные стратегии:**

| Стратегия | Описание |
|---|---|
| `RoundRobinLoadBalancer` | Циклическое распределение (по умолчанию) |
| `RandomLoadBalancer` | Случайный выбор инстанса |
| Кастомная | Реализация `ReactorServiceInstanceLoadBalancer` |

Подробнее о стратегиях балансировки -- в [вопросах по балансировке нагрузки](load-balancing-interview.md).

---

## Q22. Поддерживает ли Spring Cloud Gateway WebSocket?

```text
Server WebFlux 4.3.5. /ws/notifications/** обслуживает notification-service, инстансы берутся из реестра. Клиент начинает с HTTP/1.1 Upgrade. Требуется проверить вход и отдельно ограничить частоту прикладных сообщений после установки соединения. Где проходит граница фильтров?
```

Да, и нативно -- благодаря реактивному стеку на Reactor Netty. Чтобы проксировать WebSocket, в `uri` маршрута указывают схему `ws://` (или `wss://` для TLS) вместо `http://`:

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: websocket-route
              uri: ws://localhost:8081
              predicates:
                - Path=/ws/**
```

Или через `Service Discovery`:

```yaml
routes:
  - id: websocket-service
    uri: lb:ws://notification-service
    predicates:
      - Path=/ws/notifications/**
```

**Особенности, о которых спрашивают:**

- Gateway выполняет `HTTP Upgrade` -- обычный HTTP-запрос «повышается» до постоянного WebSocket-соединения.
- Поддерживаются `ws://` и `wss://` (с TLS).
- Gateway строит HTTP-цепочку один раз для запроса Upgrade. Допуск проверяют до переключения протокола, заголовки ответа меняют до фиксации `101`. Частоту сообщений контролирует WebSocket-обработчик, поскольку отдельный кадр не создаёт новый HTTP-запрос.
- [WebsocketRoutingFilter 4.3.5](https://github.com/spring-cloud/spring-cloud-gateway/blob/v4.3.5/spring-cloud-gateway-server/src/main/java/org/springframework/cloud/gateway/filter/WebsocketRoutingFilter.java) возвращает publisher обработчика соединения. Внешний `then` может дождаться закрытия канала. Для замера рукопожатия на сервере отмечают момент фиксации ответа, иначе в замер попадёт время открытой сессии.
- Длительность соединения, heartbeat и idle timeout проверяют на каждом звене пути. Свойство ниже задаёт максимальный размер кадра в WebSocket-клиенте Gateway, а таймауты и лимит прикладного сообщения настраивают отдельно. [WebSocket Routing Filter](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/global-filters.html#the-websocket-routing-filter), [свойства Gateway 4.3.5](https://docs.spring.io/spring-cloud-gateway/reference/4.3/configprops.html).

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          httpclient:
            websocket:
              max-frame-payload-length: 65536
```

---

## Q23. Как реализовать версионирование API через Gateway?

```text
Server WebFlux 4.3.5. Клиент явно запрашивает /api/v2/users/42, сервис v2 обслуживает /users/42. Отдельно 10% запросов совместимого API хотят направить в новый бинарник. Как разделить выбор контракта и постепенное развёртывание?
```

Gateway может направлять версии API на разные сервисы, если версии развёрнуты отдельно. Клиент при этом обращается к одному домену. Ниже два способа выбрать версию по запросу и отдельный приём для постепенного перевода трафика.

**1. Через URL-путь** -- самая явная: версия зашита в URL, маршрутизация тривиальна. `StripPrefix` или `RewritePath` применяют, только если backend ожидает другой путь.

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: user-service-v1
              uri: lb://user-service-v1
              predicates:
                - Path=/api/v1/users/**
              filters:
                - StripPrefix=2  # если backend ожидает /users/** вместо /api/v1/users/**

            - id: user-service-v2
              uri: lb://user-service-v2
              predicates:
                - Path=/api/v2/users/**
              filters:
                - StripPrefix=2
```

**2. Через заголовок** -- URL остаётся «чистым», версию выбирает заголовок-предикат (подробнее о плюсах/минусах -- в Q37):

```yaml
routes:
  - id: user-service-v1
    uri: lb://user-service-v1
    predicates:
      - Path=/api/users/**
      - Header=X-Api-Version, v1

  - id: user-service-v2
    uri: lb://user-service-v2
    predicates:
      - Path=/api/users/**
      - Header=X-Api-Version, v2
```

**3. Canary-деплой через Weight-предикат** -- не совсем версионирование клиентом, а постепенный перевод трафика: основная часть запросов идёт на стабильную версию, малая доля -- на новую, чтобы проверить её на реальном трафике:

```yaml
routes:
  - id: user-service-stable
    uri: lb://user-service-v1
    predicates:
      - Path=/api/users/**
      - Weight=user-group, 90  # 90% трафика

  - id: user-service-canary
    uri: lb://user-service-v2
    predicates:
      - Path=/api/users/**
      - Weight=user-group, 10  # 10% трафика
```

Предикат `Weight` распределяет запросы по указанным долям (90/10). Это подходит для canary-проверки совместимой реализации. Версия в запросе выбирается явным предикатом. В сценарии `StripPrefix=2` даёт `/users/42` для backend v2. При выборе версии по заголовку HTTP-кэш учитывает его через `Vary` и свою политику ключей. [Предикаты WebFlux 4.3](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/request-predicates-factories.html), [RFC 9111 §4.1](https://www.rfc-editor.org/rfc/rfc9111.html#section-4.1).

---

## Q24. Что такое API Composition/Aggregation и как реализовать через Gateway?

```text
Экран /api/dashboard ждёт профиль и заказы, рекомендации можно опустить. Вызовы независимы. Профиль отвечает за 45 мс, заказы за 70 мс, рекомендации зависли. Общий бюджет 150 мс, на рекомендации выделено 90 мс. Где собирать ответ и когда его можно вернуть?
```

```mermaid
graph LR
    C["GET /api/dashboard: бюджет 150 мс"]
    P["Профиль: 45 мс"]
    O["Заказы: 70 мс"]
    R["Рекомендации: нет ответа за 90 мс"]
```

**API Composition** -- паттерн, при котором на один запрос клиента BFF или другой слой композиции обращается к нескольким backend-сервисам, собирает их ответы и возвращает единый результат. Зачем: вместо 5 round-trip'ов от мобильного клиента по медленной сети делается 1, а параллельные внутренние вызовы происходят по быстрой сети дата-центра. Клиент получает готовую «склейку» для своего экрана.

```mermaid
graph LR
    C[Client] -->|"GET /api/dashboard"| GW[BFF / composition service]
    GW -->|parallel| US[User Service]
    GW -->|parallel| OS[Order Service]
    GW -->|parallel| RS[Recommendation Service]
    US -->|user data| GW
    OS -->|recent orders| GW
    RS -->|recommendations| GW
    GW -->|aggregated response| C
```

**Где выполнять композицию.** Если ответ собирается под конкретный экран, обычно проще выделить BFF или composition service. Gateway продолжает маршрутизировать и применять общие политики. В WebFlux композицию можно выполнить неблокирующими вызовами `WebClient` и `Mono.zip`, когда ответы независимы. Для всех вызовов нужны таймауты; заранее решают, можно ли вернуть частичный результат.

Параллельные независимые вызовы дают время, близкое к самому медленному из них, а зависимые выполняются последовательно. Бизнес-правила и владение контрактом лучше сохранять в соответствующем сервисе. В сценарии три вызова начинаются одновременно. Для рекомендаций ставят `timeout` 90 мс и преобразуют предусмотренную ошибку в явное значение, например пустой список. `Mono.zip` ждёт значение от каждого источника. Если вместо значения вернуть `Mono.empty()`, сборка также завершится без результата. При пренебрежимо малых накладных расходах профиль и заказы можно вернуть около 90 мс, уложившись в 150 мс. Для обязательных данных ошибка обрабатывается по контракту экрана. [Reactor FAQ о zip с пустыми источниками](https://projectreactor.io/docs/core/release/reference/faq.html#faq.zipEmptyCompletion).

---

## Q25. (!) Сравните Spring Cloud Gateway, Kong и Nginx как API Gateway

```text
Три команды оценивают шлюз. A разрабатывает Java-фильтры и использует Spring Security. B ведёт маршруты и общие политики через плагины для разнородных сервисов. C уже держит Nginx для TLS и HTTP-прокси. Какие свойства решений важны для каждого случая?
```

Выбор зависит от стека команды, нужных политик и требований к эксплуатации. `Spring Cloud Gateway` хорошо встраивается в Spring-приложение, `Kong` предлагает модель плагинов и управления маршрутами, а `Nginx` может работать как reverse proxy или как основа API Gateway с дополнительной конфигурацией. Производительность сравнивают на своей нагрузке.

| Аспект | Spring Cloud Gateway | Kong | Nginx |
|---|---|---|---|
| **Язык/Стек** | Java, Spring WebFlux | Lua + OpenResty (Nginx) | C |
| **Модель** | Вариант WebFlux на Reactor Netty или отдельный вариант Server Web MVC | Событийная | Событийная |
| **Конфигурация** | YAML / Java DSL | Admin API / YAML / GUI | `nginx.conf` |
| **Расширение** | Java-фильтры | Lua-плагины | C-модули / Lua (OpenResty) |
| **Service Discovery** | Eureka, Consul, K8s | DNS, Consul, K8s | DNS, ручная |
| **Rate Limiting** | Например, `RequestRateLimiter` с Redis Token Bucket | Плагин Rate Limiting с политиками `local`, `redis` и `cluster` в поддерживаемых режимах | `ngx_http_limit_req_module` |
| **Аутентификация** | Spring Security | Плагины (JWT, OAuth, LDAP) | Базовая / модули |
| **Управление** | Конфигурация приложения и Actuator | Admin API, декларативный режим или Kong Manager в подходящем развёртывании | Конфигурация Nginx, возможности Dashboard зависят от редакции |
| **Производительность** | Зависит от конфигурации и нагрузки | Зависит от конфигурации и нагрузки | Зависит от конфигурации и нагрузки |
| **Экосистема Spring** | Нативная | Нет | Нет |
| **Лицензия** | Apache 2.0 | Apache 2.0 / Enterprise | BSD / Nginx Plus |

**Когда что выбрать:**

- **Spring Cloud Gateway** -- когда backend на Spring, нужна глубокая интеграция с Spring Security, Eureka, Resilience4j. Идеален для Java-команд
- **Kong** -- когда нужен language-agnostic Gateway с богатой экосистемой плагинов, GUI и enterprise-поддержкой
- **Nginx** -- когда нужны настроенные на нём проксирование, TLS и обработка статического контента; при необходимости его расширяют для политик API

В сценарии A может переиспользовать Spring Security и Java DSL, B централизовать политики Kong независимо от стека backend, а C сохранить Nginx для TLS и проксирования. `ngx_http_limit_req_module` ограничивает частоту по выбранному ключу. Объединять несколько прокси имеет смысл, если они закрывают разные эксплуатационные задачи. [Kong Rate Limiting](https://developer.konghq.com/plugins/rate-limiting/), [NGINX limit_req](https://nginx.org/en/docs/http/ngx_http_limit_req_module.html).

---

## Q26. Как организовать мониторинг и логирование API Gateway?

```text
Server WebFlux 4.3.5 и Boot 3.5. Служба хочет увидеть p95 конкретного routeId, связать один медленный запрос с backend и найти соответствующее событие в логе. Путь содержит произвольный orderId, токены и тела логировать запрещено. Какие данные нужны?
```

Для Spring Cloud Gateway Server WebFlux 4.3.5 подключают Actuator и Micrometer. При активной автоконфигурации Gateway и наличии `MeterRegistry` фильтр метрик регистрируется и без явного `spring.cloud.gateway.server.webflux.metrics.enabled=true`. Если таймера нет, проверьте наличие реестра, отсутствие явного `false` и прохождение запросов по маршруту. Метрика `spring.cloud.gateway.requests` включает длительность и теги route ID, статуса и метода. Для экспорта в Prometheus требуется соответствующий registry. Кардинальность тегов контролируют: полный URL с произвольными ID нельзя без проверки добавлять как метку. Доступность `/actuator/prometheus` и других endpoint настраивают отдельно.

Трейсы на современных Spring Boot используют Micrometer Tracing с мостом к OpenTelemetry или Brave; Spring Cloud Sleuth не применяется в Boot 3+. Для сквозного трейса нужны `Tracer`, `Propagator` и инструментированный downstream, который извлекает тот же формат контекста. Если backend создаёт новый корневой span, в двух системах могут быть записи об одном вызове с разными trace ID. Логи связывают с trace ID и не пишут секреты и тела запросов по умолчанию. Процент семплирования выбирают по нагрузке и цели диагностики, универсального значения для production нет.

Для p95 по `routeId` настраивают гистограмму и считают квантиль по её корзинам. Усреднение p95 отдельных реплик даёт другой результат. Тег маршрута сохраняет низкую кардинальность, если набор маршрутов ограничен.

Источники: [метрики Spring Cloud Gateway](https://docs.spring.io/spring-cloud-gateway/reference/4.3/configprops.html), [трейсинг Spring Boot](https://docs.spring.io/spring-boot/3.5/reference/actuator/tracing.html).

---

## Q27. Какие anti-паттерны связаны с API Gateway?

```text
Один публичный шлюз хранит расчёт скидок и сессии в памяти. При медленном backend исчерпываются соединения, а остановка единственного экземпляра прерывает весь публичный API. Что мешает устойчивости и где разместить эти обязанности?
```

```mermaid
graph LR
    C[Клиенты] --> G["Gateway: 1 экземпляр, локальные сессии"]
    G --> O["Orders: медленные ответы"]
    G --> P[Каталог]
```

В сценарии расчёт скидок меняется вместе с доменом, локальная сессия теряется при переносе клиента, а медленный backend занимает ограниченные ресурсы. У каждого сбоя своя причина и свой способ устранения.

**1. «Толстый» Gateway (God Gateway)**

Самый частый. В Gateway переезжает бизнес-логика, он начинает «знать» предметную область и превращается в монолит-узкое-горло. Правило: в Gateway -- **только инфраструктура** (routing, auth, rate limiting), бизнес-правила -- в сервисах.

**2. Единая точка отказа без резервирования**

Один экземпляр Gateway образует точку отказа публичного входа. Несколько экземпляров за отказоустойчивым балансировщиком с health checks уменьшают риск.

```mermaid
graph LR
    LB[Load Balancer] --> GW1[Gateway Instance 1]
    LB --> GW2[Gateway Instance 2]
    LB --> GW3[Gateway Instance 3]
    GW1 --> SVCS[Backend Services]
    GW2 --> SVCS
    GW3 --> SVCS
```

**3. Отсутствие timeouts и circuit breakers**

Без таймаутов медленный backend может "подвесить" весь Gateway, исчерпав пул соединений.

**4. Чрезмерная агрегация**

Сложная агрегация данных в Gateway увеличивает latency и coupling. Для сложных сценариев используйте отдельный BFF-сервис.

**5. Один слой без учёта потребностей клиентов**

Разные клиенты (web, mobile, IoT, партнёры) могут иметь разные требования к формату данных и безопасности. Если общий Gateway обрастает множеством клиентских веток, выделяют BFF. Один общий Gateway сам по себе не является anti-паттерном.

**6. Хранение состояния в Gateway**

Сессии и общие лимиты, которые должны переживать перенос клиента между репликами, требуют общего состояния или другого явного механизма репликации. Локальный необязательный кэш можно использовать при приемлемой модели согласованности.

**7. Игнорирование мониторинга**

Gateway -- первая точка контакта. Без метрик, трейсов и алертов проблемы в маршрутизации остаются незамеченными до жалоб пользователей.

**На собеседовании** умение назвать anti-паттерны демонстрирует реальный production-опыт и зрелость архитектурного мышления.

## Q28. (!) Как реализовать request/response трансформацию на уровне Gateway?

```text
Server WebFlux 4.3.5. Входной JSON {"amount":1250} надо преобразовать в {"amountMinor":1250} перед отправкой в старый API. Backend отвечает либо 204 без тела, либо 200 с JSON, который нужно завернуть в envelope. Как обработать путь данных и пустой ответ?
```

Для пути, заголовков и параметров Spring Cloud Gateway Server WebFlux предоставляет готовые фильтры: `RewritePath`, `StripPrefix`, `AddRequestHeader`, `RemoveResponseHeader` и другие. Тело запроса и ответа меняют через `ModifyRequestBody` и `ModifyResponseBody` в Java DSL. Эти фабрики уже учитывают реактивное чтение и запись тела; вручную писать декораторы `ServerHttpRequest` и `ServerHttpResponse` для обычной трансформации не требуется.

Менять тело на Gateway стоит только при ясной границе ответственности. Нужно учитывать кодировку, content type, пустые тела, размер буфера и ошибки преобразования. Если меняется бизнес-смысл объекта, эту логику лучше держать в BFF или сервисе, владеющем контрактом.

В примере DSL для `POST /api/charges` можно связать две типизированные функции с фабриками изменения тела. Типы здесь служат демонстрацией адаптации технического контракта. Пустой ответ оставляют пустым, а envelope формируют только для успешного JSON-ответа.

```java
record PublicCharge(int amount) {}
record InternalCharge(int amountMinor) {}
record ChargeResult(String id) {}
record Envelope(ChargeResult data) {}

@Bean
RouteLocator chargeRoute(RouteLocatorBuilder builder) {
    return builder.routes()
        .route("charges", r -> r.path("/api/charges").and().method(HttpMethod.POST)
            .filters(f -> f
                .modifyRequestBody(PublicCharge.class, InternalCharge.class,
                    (exchange, body) -> body == null ? Mono.empty()
                        : Mono.just(new InternalCharge(body.amount())))
                .modifyResponseBody(ChargeResult.class, Envelope.class,
                    (exchange, body) -> body == null ? Mono.empty()
                        : Mono.just(new Envelope(body))))
            .uri("http://charges:8080"))
        .build();
}
```

Для этого компактного листинга контракт backend ограничен JSON-ответом `200` и ответом `204`, а обязательное тело входного POST проверяется отдельно. При `200` с `{"id":"c42"}` клиент получает `{"data":{"id":"c42"}}`. При `204` функция может получить `null` и возвращает `Mono.empty()`. Если маршрут также проксирует JSON ошибок другой формы, их надо сохранить отдельно от декодирования успешной модели, например в отдельном обработчике контракта.

Источники: [ModifyRequestBody](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/modifyrequestbody-factory.html), [ModifyResponseBody](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/modifyresponsebody-factory.html).

---

## Q29. Как настроить Kong API Gateway для rate limiting и аутентификации?

```text
Kong Gateway 3.9.1 в DB-less, два узла и общий Redis. Маршрут /api/orders требует JWT с exp и квоту 100 запросов в минуту на Consumer. Оба узла используют один снимок конфигурации с одинаковыми ID маршрута и Consumer, а также одну базу Redis. Redis доступен. Квота должна действовать на обоих узлах при обработке каждого запроса, без ожидания фоновой синхронизации. Все запросы в примере предъявляют действительный JWT одного Consumer. В одной минуте с нулевым начальным счётчиком последовательно проходят 60 запросов через A и 40 через B. Следующая попытка приходится на ту же минуту. Часовой лимит не исчерпан. Какие сущности, плагины и настройки нужны?
```

**Kong** -- высокопроизводительный API Gateway на базе `Nginx` + `OpenResty`. Главное отличие от Spring Cloud Gateway: вся функциональность собирается из **плагинов**, которые декларативно навешиваются на сервис или маршрут (`jwt`, `rate-limiting`, `http-log` и т.д.), -- свой код почти не нужен. Конфигурация задаётся декларативно (`kong.yml`) или динамически через Admin API. Это делает Kong удобным для polyglot-архитектур, где backend написаны на разных языках.

**Декларативная конфигурация Kong Gateway 3.9.1 в DB-less.** В примере `jwt` и `rate-limiting` действуют на маршрут. Consumer связан с JWT credential. Значение `PUBLIC_KEY_PEM` является заполнителем. Перед загрузкой подставляют открытый ключ RS256 доверенного издателя. Scope и доступ к заказу проверяются по контракту backend. Для режима DB-less конфигурация загружается в Kong как декларативный снимок. Процесс управления через decK в режиме с БД отличается.

```yaml
# kong.yml
_format_version: "3.0"

services:
  - name: order-service
    url: http://order-service:8080
    routes:
      - name: order-route
        id: 777b180f-598b-421b-8cb4-7e4e506c4491
        paths:
          - /api/orders
        methods:
          - GET
          - POST
        strip_path: false
        plugins:
          - name: jwt
            config:
              claims_to_verify: [exp]
              key_claim_name: iss
          - name: rate-limiting
            config:
              minute: 100
              hour: 5000
              limit_by: consumer
              policy: redis
              sync_rate: -1
              fault_tolerant: false
              redis:
                host: redis
                port: 6379

consumers:
  - username: partner-demo
    id: ec506fc9-97f1-4070-b4b8-d668165c8739
    jwt_secrets:
      - key: https://issuer.example.test/partner-demo
        algorithm: RS256
        rsa_public_key: PUBLIC_KEY_PEM
```

JWT-плагин связывает `iss` с ключом credential, проверяет подпись и настроенный `exp`. Конфигурация не вводит проверки audience, которые требуются отдельно при таком контракте. В этом примере плагин привязан к маршруту. Ключ счётчика включает область привязки плагина (ID маршрута и сервиса), ID аутентифицированного Consumer, период и начало окна. При одинаковой конфигурации и одной базе Redis оба узла обращаются к одному минутному ключу. [Ключ счётчика](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/policies/init.lua#L50-L73), [выбор идентификатора](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/handler.lua#L60-L85).

При `policy: redis` и `sync_rate: -1` вызов `usage()` выполняет Lua-скрипт в Redis. Скрипт атомарно увеличивает счётчик, задаёт срок жизни при первом увеличении и возвращает значение до увеличения. Обработчик для каждого заданного периода вычисляет `limit - current_usage`. При остатке 0 или меньше Kong возвращает `429` с настройками по умолчанию. Последующий вызов `increment()` в синхронной Redis-политике ничего не прибавляет. При ошибке чтения или обновления в `usage()` настройка `fault_tolerant: false` останавливает запрос с ошибкой. [Redis-политика](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/policies/init.lua#L366-L438), [расчёт остатка](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/handler.lua#L89-L114), [ошибка хранилища](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/handler.lua#L143-L150), [отказ по лимиту](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/handler.lua#L193-L215).

- **Последовательно.** После 60 запросов через A и 40 через B значение равно 100. Следующая попытка в той же минуте увеличивает счётчик до 101, получает прежнее значение 100 и завершается с `429`.
- **Одновременно.** В отдельном опыте со значением 99 два запроса к тому же ключу получают прежние значения 99 и 100 в порядке исполнения скриптов Redis. Если часовой лимит позволяет оба запроса, один проходит ограничитель, второй получает `429`. Какой узел выполнит скрипт первым, заранее неизвестно.
- **Несколько периодов.** Увеличение происходит до решения о допуске, поэтому счётчик включает и некоторые отклонённые попытки. У минуты и часа отдельные ключи и отдельные вызовы `usage()`. Операция над одним ключом не даёт общей транзакции по всем периодам. Например, отклонение по часу может увеличить минутный счётчик.

При положительном `sync_rate` плагин может вычислять usage по локальному снимку Redis и локальной дельте. Изменения отправляются по таймеру. До обмена накопленными изменениями узлы могут учитывать разные значения и превысить общую квоту. При заполнении локального кэша Redis-политика тоже вызывает скрипт с `INCR`, а затем компенсирует это увеличение в локальной дельте. Атомарность отдельного обращения к Redis не устраняет задержку между обновлениями узлов в этом режиме. [Периодическая синхронизация](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/policies/init.lua#L177-L206), [таймер и локальная дельта](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/policies/init.lua#L231-L297), [обращение к кэшу и компенсация](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/policies/init.lua#L379-L438).

Для `http-log` отдельно задают HTTP-приёмник и исключают из записи секреты. [Kong JWT](https://developer.konghq.com/plugins/jwt/), [схема Rate Limiting 3.9.1](https://github.com/Kong/kong/blob/3.9.1/kong/plugins/rate-limiting/schema.lua), [Kong 3.9 с Redis](https://redis.io/docs/latest/integrate/kong/).

**Сравнение Kong vs Spring Cloud Gateway:**

| Критерий | Kong | Spring Cloud Gateway |
|----------|------|---------------------|
| **Производительность** | Измеряется с выбранными плагинами | Измеряется с выбранными фильтрами |
| **Экосистема** | Готовые плагины Kong | Spring экосистема |
| **Polyglot** | Да (любой бэкенд) | Да |
| **Кастомизация** | Lua/Go плагины | Java фильтры |
| **Операционная сложность** | Зависит от топологии Kong и хранилищ политик | Зависит от приложения Spring Boot и хранилищ политик |
| **Динамический конфиг** | Admin API или доставка декларативной конфигурации | Spring Cloud Config |

**Практический выбор:**
- **Kong** -- нужны готовые плагины «из коробки» и polyglot-окружение, где Gateway не должен зависеть от языка backend.
- **Spring Cloud Gateway** -- команда Java-ориентирована и нужна тесная интеграция со Spring Cloud (Eureka, Config Server, Resilience4j); Gateway деплоится как обычное Spring Boot-приложение без отдельной БД.

## Q30. (!) Как организовать observability (метрики, трейсинг, логи) для API Gateway?

```text
В Prometheus экспортируется классическая гистограмма spring_cloud_gateway_requests_seconds_bucket с метками le, routeId и instance для одного шлюза. Границы корзин совпадают на всех репликах. Сравнивают интервалы по 5 минут. После релиза p95 на orders вырос со 120 до 450 мс, на catalog изменений нет. Один семплированный трейс содержит 390 мс в span downstream, логи содержат routeId и traceId. Что можно установить из каждого сигнала и чего не доказывает один трейс?
```

Наблюдаемость Gateway соединяет три вида данных. Метрики показывают нагрузку, ошибки и распределение задержек по маршрутам. Трейсы связывают входящий запрос с вызовом backend и помогают локализовать задержку. Структурированные логи дают детали события по trace ID без записи токенов и персональных данных. Для Spring Cloud Gateway подходит Actuator/Micrometer, Micrometer Tracing и выбранные экспортеры метрик и трейсов.

В этом экспорте [histogram_quantile](https://prometheus.io/docs/prometheus/latest/querying/functions/#histogram_quantile) оценивает p95 в секундах. Для сравнения с графиком в миллисекундах умножаем результат на 1000.

```promql
1000 * histogram_quantile(
  0.95,
  sum by (routeId, le) (
    rate(spring_cloud_gateway_requests_seconds_bucket[5m])
  )
)
```

Сначала `rate` учитывает сбросы счётчиков каждой реплики. Затем `sum` объединяет реплики, сохраняя границы `le` и маршрут. Сверьте имена меток с экспортом конкретного реестра. Например, оценка 0,45 с соответствует 450 мс. Вычитать из неё 390 мс одного span для оценки накладных расходов шлюза нельзя.

В сценарии метрика ограничивает область проблемы маршрутом `orders`. Трейс показывает вклад downstream в конкретный запрос, а журнал помогает найти событие по `traceId`. Чтобы увидеть, насколько такой вклад типичен, сравнивают распределения задержек и ошибки на обоих звеньях.

SLO задают под требования сервиса и измеряют отдельно доступность Gateway и успешность всей цепочки. Нельзя объявить универсальные 99.9% доступности, 50 мс p99 или 10% семплирования для всех систем. У метки маршрута должна быть контролируемая кардинальность; иначе мониторинг сам становится дорогим. Источники: [Spring Gateway metrics](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/global-filters.html), [Spring Boot tracing](https://docs.spring.io/spring-boot/3.5/reference/actuator/tracing.html).

---

## Q31. (!) Алгоритмы Rate Limiting: Token Bucket, Leaky Bucket, Fixed Window, Sliding Window

```text
Время в минутах и секундах. В 00:59 и 01:00 мгновенно поступает по 100 запросов одного клиента. До этого запросов нет. Сравните четыре независимые политики.
Fixed Window допускает до 100 запросов в каждом окне [00:00, 01:00) и [01:00, 02:00).
Sliding Log допускает до 100 запросов за последние 60 с с учётом текущего. Проверка и запись атомарны.
Token Bucket вмещает 20 токенов, изначально полон и получает 10 токенов/с. Запрос стоит один токен.
Leaky Bucket реализован пустой очередью на 200 запросов. За секунду между группами обработчик успевает снять 10 запросов.
Сколько запросов каждой группы пройдёт или попадёт в очередь?
```

Это классический вопрос на алгоритмы. Четыре подхода различаются по трём осям: разрешают ли всплеск (burst), насколько точны и сколько памяти едят. Главный водораздел -- как они ведут себя на границе временного окна: наивный Fixed Window пропускает двойной всплеск, остальные с этим борются по-разному.

### Token Bucket

В стандартной Redis-реализации Spring Cloud Gateway используется Token Bucket. У клиента есть «ведро» на N токенов; каждый принятый запрос списывает заданное число токенов, запас пополняется с фиксированной скоростью. Если токенов меньше стоимости запроса, ограничитель отказывает. Накопленные токены и дают возможность всплеска: после паузы клиент может разом потратить полное ведро.

```
bucket capacity = 100 tokens
refill rate     = 10 tokens/sec

request arrived → token available? → consume token → allow
                                   → no token      → reject (429)
```

**Плюсы:** допускает burst до размера ведра; интуитивная модель.  
**Минусы:** требует хранить состояние (capacity + current\_tokens + last\_refill).  
**Реализация в Spring Cloud Gateway:**

```yaml
filters:
  - name: RequestRateLimiter
    args:
      redis-rate-limiter.replenishRate: 10    # токенов/сек
      redis-rate-limiter.burstCapacity: 100   # размер ведра
      redis-rate-limiter.requestedTokens: 1
      key-resolver: "#{@userKeyResolver}"
```

При Redis-реализации Gateway хранит состояние токенов и времени пополнения в Redis; формат ключей зависит от версии.

### Leaky Bucket

Запросы поступают в «ведро» (очередь) и обрабатываются с постоянной скоростью («вытекают»). Если ведро переполнено, запросы отбрасываются.

```
incoming requests → [queue / bucket] → process at fixed rate → downstream
                 → bucket full      → drop request
```

**Плюсы:** гарантирует равномерный поток к backend, защищает от burst.  
**Минусы:** добавляет задержку (queuing); высокий burst → большое время ожидания.  
**Применение:** защита downstream-сервисов с низкой пропускной способностью.

### Fixed Window

Временная шкала делится на окна фиксированной длины (например, 1 мин). Считается число запросов в текущем окне.

```
[00:00, 01:00): первые 100 запросов проходят, 101-й получает отказ
[01:00, 02:00): новый счётчик, первые 100 снова проходят
```

**Граничный всплеск.** Между двумя группами проходит одна секунда. В 01:00 начинается новое окно, поэтому проходят все 200 запросов. При сдвиге сетки на 30 секунд обе группы попадут в одно окно `[00:30, 01:30)` и вторая получит отказ. Для Fixed Window важна заранее заданная сетка, её начало выбирает разработчик.

**Плюсы:** проще некуда, O(1) памяти (один счётчик + TTL).  
Окно кодируют в ключе. Установку TTL и увеличение счётчика выполняют атомарно, например в Lua-скрипте Redis, чтобы ошибка между операциями не оставила ключ без срока. [Шаблон rate limiter для Redis INCR](https://redis.io/docs/latest/commands/incr/#pattern-rate-limiter).

### Sliding Window (Log / Counter)

**Sliding Window Log:** хранит отдельную запись для каждого принятого запроса. В Redis ZSET уникальный ID позволяет различить запросы с одной временной меткой. Проверяет принятые запросы в полуоткрытом окне `(now - window, now]`.

```
# Атомарная операция, Redis ZSET: score = timestamp in ms
Удалить принятые записи со временем <= now - window_ms
Если ZCARD key >= limit, отклонить запрос
Иначе добавить accepted UUID с отметкой now и обновить TTL
```

**Плюсы:** точное ограничение, нет граничного всплеска.  
**Минусы:** память O(requests\_per\_window), дороже для высоких лимитов.

**Sliding Window Counter (гибрид):** хранит счётчики двух соседних фиксированных окон и интерполирует:

```
rate = prev_window_count × (1 - elapsed/window) + curr_window_count
```

**Плюсы:** O(1) память; оценка приближённая, потому что события внутри соседних окон распределяются неравномерно.
**Применение:** когда нужен компромисс между расходом памяти и приближённой оценкой числа запросов.

### Сравнение алгоритмов

| Алгоритм | Burst | Точность | Память | Сложность |
|---|---|---|---|---|
| Token Bucket | разрешён | высокая | O(1) | средняя |
| Leaky Bucket | выравнивает | высокая | O(queue) | средняя |
| Fixed Window | граничный всплеск | низкая | O(1) | низкая |
| Sliding Log | до лимита в любом окне, без двойного всплеска на границе | точное скользящее окно при атомарной проверке | O(N) | высокая |
| Sliding Counter | меньше, чем у Fixed Window | приближённая | O(1) | средняя |

В сценарии Fixed Window пропускает обе группы, а Sliding Log отклонит вторую, поскольку первая по-прежнему целиком в последних 60 секундах. Token Bucket пропустит 20 запросов из первой группы и 10 из второй, поскольку за секунду пополнится на 10 токенов. Очередь вместит обе группы и растянет выполнение. После первых десяти обработанных запросов и прихода второй группы в очереди будет 190 запросов.

---

## Q32. (!) API Gateway vs Service Mesh: когда что выбирать?

```text
На входе в кластер нужны JWT и квоты для внешних клиентов. Между orders и billing нужны mTLS и отдельные политики сетевых вызовов. Где применить каждую группу политик и как согласовать повтор на обеих границах?
```

Короткий ответ: это **не конкуренты, а дополняющие инструменты для разных видов трафика**. API Gateway управляет входом снаружи (клиент → кластер), Service Mesh -- общением сервисов между собой внутри кластера. Их часто путают, потому что оба занимаются маршрутизацией, retry и rate limiting, но делают это на разных границах.

### API Gateway

Работает на **North-South** трафике (клиент → кластер). Основная задача -- управление внешним входом в систему.

```
Internet → [API Gateway] → Service A
                         → Service B
                         → Service C
```

**Функции:** аутентификация/авторизация, rate limiting, SSL termination, маршрутизация, трансформация запросов, API versioning, документация (Developer Portal).

**Примеры:** Kong, AWS API Gateway, Spring Cloud Gateway, Nginx, Traefik.

### Service Mesh

Типичное применение mesh связано с **East-West** трафиком между сервисами. У mesh также могут быть ingress и egress-компоненты. Может использовать sidecar-прокси рядом с pod или ambient-режим без sidecar у каждого pod.

```
Service A → [Envoy sidecar] → [Envoy sidecar] → Service B
```

**Функции:** mTLS между сервисами, observability (трейсинг, метрики), retry/circuit breaker, traffic splitting (канареечный деплой), load balancing.

**Примеры:** Istio, Linkerd, Consul Connect. В Istio ambient для трафика применяются инфраструктурные прокси без sidecar у каждого pod.

### Сравнение

| Критерий | API Gateway | Service Mesh |
|---|---|---|
| Трафик | North-South | East-West |
| Аутентификация | внешних клиентов | между сервисами (mTLS) |
| Rate Limiting | внешние лимиты | между сервисами |
| Операционная сложность | зависит от выбранного продукта | зависит от выбранного режима |
| Область применения | граница кластера | внутри кластера |

### Когда что выбирать

**Только API Gateway** подходит, если достаточно политик внешнего входа, а сетевые вызовы между сервисами не требуют отдельного mesh-слоя.

**Только Service Mesh** подходит, если требуется управлять вызовами между сервисами и нет отдельного клиентского API на этой границе.

**Оба вместе**, когда нужны обе группы политик:

```
Internet → API Gateway (аутентификация, rate limit, SSL)
         → Service Mesh (mTLS, retry, circuit breaker между сервисами)
         → Service A, B, C
```

При совместном использовании согласуют таймауты и повторы. Если Gateway допускает две попытки, а mesh для каждой из них допускает ещё две, backend может получить до четырёх вызовов. Общий дедлайн и правила повторов задают с учётом обоих слоёв. Источник: [Istio ambient](https://istio.io/latest/docs/ambient/overview/).

---

## Q33. Как работает gRPC-Web через API Gateway?

```text
Браузер использует официальный клиент grpc-web 2.0.2 в бинарном режиме, сервер принимает обычный gRPC по HTTP/2. Сначала нужен unary GetUser, затем поток ответов WatchOrders. Что необходимо на прокси и какие ограничения есть у выбранного клиента?
```

### Проблема

gRPC работает поверх HTTP/2 с двунаправленным стримингом и HTTP-trailers, но браузер до этого «не дотягивается»: `fetch` API не даёт контроля над HTTP/2-фреймами и не читает trailers. Поэтому появился **gRPC-Web** -- облегчённая обёртка поверх HTTP/1.1 или HTTP/2, понятная браузеру. Роль Gateway здесь -- транскодинг: принять gRPC-Web от браузера и превратить его в обычный gRPC для backend.

### Схема работы

```
Browser (gRPC-Web client)
    → HTTP/1.1 POST /ServiceName/MethodName
    → Content-Type: application/grpc-web+proto
    → [API Gateway: gRPC-Web → gRPC транскодинг]
    → HTTP/2 gRPC к backend-сервису
```

### Реализация в Nginx / Envoy

Envoy предоставляет фильтр `grpc_web`. Список ниже является фрагментом `HttpConnectionManager`. Upstream-кластер также должен быть настроен на HTTP/2. В Istio возможность зависит от выбранной конфигурации Envoy.

```yaml
# Envoy filter
http_filters:
  - name: envoy.filters.http.grpc_web
    typed_config:
      "@type": type.googleapis.com/envoy.extensions.filters.http.grpc_web.v3.GrpcWeb
  - name: envoy.filters.http.router
    typed_config:
      "@type": type.googleapis.com/envoy.extensions.filters.http.router.v3.Router
```

Kong поддерживает плагин `grpc-web`. Перед Spring Cloud Gateway можно поставить Envoy для преобразования протокола.

### Особенности

- **Trailers:** gRPC-Web инкапсулирует trailers в тело ответа (не в HTTP trailers), т.к. браузеры не читают HTTP trailers.
- **Стриминг:** официальный клиент `grpc-web` 2.0.2 допускает unary в бинарном и текстовом режимах, server streaming поддерживается в `grpcwebtext`. Client streaming и bidi streaming в этом клиенте отсутствуют. Сценарий `WatchOrders` требует сменить режим клиента.
- **Content-Type:** `application/grpc-web+proto` для бинарного режима официального генератора и `application/grpc-web-text` для Base64 в текстовом режиме.
- **CORS:** для другого origin разрешают метод и заголовки запроса, которые реально посылает клиент, например `content-type`, `x-grpc-web`, `authorization`. Если статус RPC приходит как заголовок доступного браузеру ответа, нужные поля `grpc-status` и `grpc-message` указывают в expose headers. Трейлеры обычного gRPC-Web ответа клиент декодирует из тела.

### Альтернатива: gRPC транскодинг в JSON

Gateway может транслировать HTTP/JSON ↔ gRPC автоматически через аннотации `google.api.http` в `.proto`:

```protobuf
service UserService {
  rpc GetUser(GetUserRequest) returns (User) {
    option (google.api.http) = {
      get: "/v1/users/{user_id}"
    };
  }
}
```

Envoy выполняет такую трансляцию фильтром gRPC-JSON transcoder, а Kong использует соответствующий плагин. Это отдельный механизм с HTTP/JSON-контрактом. [Режимы grpc-web](https://github.com/grpc/grpc-web#streaming-support), [Envoy gRPC-Web](https://www.envoyproxy.io/docs/envoy/latest/configuration/http/http_filters/grpc_web_filter), [Envoy gRPC-JSON transcoder](https://www.envoyproxy.io/docs/envoy/latest/configuration/http/http_filters/grpc_json_transcoder_filter).

---

## Q34. WebSocket через API Gateway: sticky sessions и масштабирование

```text
У клиента есть открытое HTTP/1.1 WebSocket-соединение через Gateway A к Chat 1. Появились Gateway B и Chat 2. После обрыва клиент может попасть на Chat 2, а локальные подписки Chat 1 туда не копируются. Чем отличаются уже открытый канал и новое подключение?
```

После HTTP Upgrade WebSocket работает как длительное соединение. Load balancer и Gateway удерживают **существующее соединение** на выбранных инстансах без отдельной sticky-сессии: отдельные кадры не балансируются как новые HTTP-запросы. Sticky affinity может понадобиться при новом подключении клиента, если приложение хранит состояние только локально, но это следствие архитектуры состояния, а не требование протокола.

```text
Client A ── Load Balancer ── Gateway 1 ── Chat Service 1
Client B ── Load Balancer ── Gateway 2 ── Chat Service 2
```

Маршрут Spring Cloud Gateway Server WebFlux может проксировать WebSocket через `ws://` или `wss://` URI. Если backend выбирают через service discovery, используют схему `lb:ws://` и проверяют её поддержку в выбранной версии.

При масштабировании новые соединения направляют на новые инстансы, а старые остаются там, где открыты, до закрытия. Для доставки сообщений между инстансами используют внешний broker или общее хранилище состояния по требованиям приложения. Проверяют idle timeout, heartbeat, лимит соединений и graceful shutdown; переподключение клиента должно быть предусмотрено. В сценарии развёртывание Chat 2 само по себе не переносит открытый канал. После обрыва новая сессия на Chat 2 может восстановить подписки из общего источника или получить их повторно от клиента. При плановой остановке Chat 1 сначала исключают из выбора для новых соединений, затем закрывают оставшиеся каналы с сигналом перезапуска. Клиент переподключается и повторяет подписку. Брокер доставляет события узлам. Чтобы получить пропущенные события, клиенту нужен, например, курсор последнего принятого события и поддержка повторного чтения на сервере. Affinity может помочь лишь пока прежний инстанс доступен. [RFC 6455](https://www.rfc-editor.org/rfc/rfc6455.html), [WebSocket Routing Filter](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/global-filters.html#the-websocket-routing-filter).

---

## Q35. API Gateway в serverless архитектуре (AWS API Gateway)

```text
AWS API Gateway. Партнёрам нужны usage plans с API keys и проверка тела. Для другого API достаточно JWT authorizer, а генерация отчёта Lambda занимает 70 с. Как выбрать типы HTTP-интерфейсов и спроектировать ожидание результата отчёта?
```

AWS API Gateway предлагает REST, HTTP и WebSocket API с разными возможностями. HTTP API поддерживает JWT authorizer и route/stage throttling; REST API нужен, например, для API keys, usage plans и request validation. WebSocket API управляет соединениями и предоставляет connection ID, но хранение прикладного состояния или адресов подписок в DynamoDB выбирает разработчик приложения.

Lambda proxy integration передаёт событие в функцию и возвращает ответ по контракту выбранного типа API. REST Lambda authorizer и HTTP Lambda authorizer имеют разные форматы ответа, поэтому пример IAM policy нельзя без проверки переносить между ними. Usage plans относятся к REST API; HTTP API имеет другие механизмы throttling. Цена зависит от региона, объёма и типа API. Фиксированный процент экономии не годится как правило.

Для буферизованной интеграции есть отдельный таймаут API Gateway: у HTTP API максимум 30 секунд, а для регионального и private REST API некоторые лимиты можно повысить. Таймаут Lambda в 15 минут не продлевает ожидание HTTP API через Gateway. В примере партнёрский интерфейс с usage plans подходит для REST API. Сам API key служит для учёта, а доступ проверяет authorizer или другой механизм аутентификации. Лимиты usage plans действуют по модели best effort. Для строгих ограничений они требуют дополнительного контроля. Для HTTP API с JWT можно вернуть `202` с ID задачи и отдельным URI результата, а затем создать отчёт фоновым исполнителем. Поддерживаемые прокси-интеграции REST API отдельно могут работать в режиме `STREAM` с другими лимитами и idle timeout. Источники: [сравнение типов AWS API](https://docs.aws.amazon.com/apigateway/latest/developerguide/http-api-vs-rest.html), [квоты HTTP API](https://docs.aws.amazon.com/apigateway/latest/developerguide/http-api-quotas.html), [квоты REST API](https://docs.aws.amazon.com/apigateway/latest/developerguide/api-gateway-execution-service-limits-table.html), [response streaming для REST API](https://docs.aws.amazon.com/apigateway/latest/developerguide/response-transfer-mode.html), [usage plans](https://docs.aws.amazon.com/apigateway/latest/developerguide/api-gateway-api-usage-plans.html).

Например, REST Lambda proxy integration может вернуть ответ с `statusCode`, `headers` и строковым `body`. Для HTTP API формат события и ответа зависит от выбранной payload format version; его проверяют в контракте интеграции, а не копируют из REST-примера.

---

## Q36. GraphQL через API Gateway: federation и schema stitching

```text
Apollo Federation 2. Orders владеет полем Order.user и знает id пользователя, Users владеет User.name и умеет разрешать User по id. Клиент запрашивает order(id: 42) { user { name } }. Что должен сделать слой композиции и как ограничить стоимость запросов?
```

### Зачем GraphQL через Gateway

GraphQL часто доступен через один endpoint (обычно `POST /graphql`), но за ним данные могут жить в разных сервисах. Возникает вопрос: как из одного запроса собрать ответ, части которого владеют разные команды? Это может решать GraphQL router, а внешний Gateway добавляет маршрутизацию, аутентификацию и rate limiting (который для GraphQL нетривиален -- см. ниже). Есть два подхода к объединению схем.

### Schema Stitching

Gateway объединяет несколько GraphQL схем в одну, делегируя запросы к нужному сервису:

```
Client → Gateway (merged schema) → UserService (User schema)
                                 → ProductService (Product schema)
```

**Компромисс:** слой композиции знает удалённые схемы и правила делегирования. Их изменения требуют согласования, но stitching остаётся рабочим подходом.

### Apollo Federation

Каждый сервис владеет своей частью схемы. Специальная `@key` директива позволяет ссылаться на типы из других сервисов:

```graphql
# Users. Subgraph с подключённой Federation 2 и импортированной @key.
type User @key(fields: "id") {
  id: ID!
  name: String!
}

# Orders. Отдельный subgraph с той же директивой.
type Query {
  order(id: ID!): Order
}

type Order {
  id: ID!
  user: User
}

type User @key(fields: "id", resolvable: false) {
  id: ID!
}
```

**Apollo Router** строит план выполнения запроса по supergraph:

```
query { order(id: 42) { user { name } } }
  → Orders: order.user с __typename и id
  → Users: _entities по представлению { "__typename": "User", "id": "7" }
  → Ответ: {"data":{"order":{"user":{"name":"Anna"}}}}
```

### Rate Limiting для GraphQL

Одного лимита «N запросов в секунду» недостаточно: в GraphQL один-единственный запрос может быть сколь угодно тяжёлым -- глубоко вложенным и тянущим тысячи объектов. Помимо числа запросов оценивают их «вес»:

```graphql
{ users { orders { items { product { reviews { rating } } } } } }
```

**Стоимость операции.** На уровне [Apollo Router](https://www.apollographql.com/docs/graphos/routing/security/demand-control) можно оценить совокупную стоимость федеративного запроса и отклонить слишком дорогую операцию до обращения к подграфам. При оценке учитывают размеры списков. Например, при одинаковой глубине `users(first: 100)` с десятью заказами на пользователя может вернуть до 1000 заказов, а `users(first: 1)` до десяти. Для такой оценки модель стоимости должна учитывать аргументы пагинации и ограничения схемы.

Код ниже подключает локальные проверки в Java-исполнителе GraphQL. Если это один подграф, его лимиты действуют только на полученную им часть запроса. Они не ограничивают суммарную работу остальных подграфов.

```java
// graphql-java 22.4
GraphQL.newGraphQL(schema)
    .instrumentation(new ChainedInstrumentation(List.of(
        new MaxQueryComplexityInstrumentation(100),
        new MaxQueryDepthInstrumentation(10))))
    .build();
```

**Persisted Queries:** клиент может передавать идентификатор заранее зарегистрированного запроса. Запрет произвольных операций требует отдельной allowlist-политики:

```
POST /graphql
{"id": "abc123hash"}  // вместо полного query body
```

Источники: [Apollo Federation](https://www.apollographql.com/docs/graphos/schema-design/federated-schemas/schema-types), [ссылки на сущности Federation 2](https://www.apollographql.com/docs/graphos/schema-design/federated-schemas/entities/contribute-fields), [миграция со stitching](https://www.apollographql.com/docs/graphos/schema-design/guides/migrating-from-stitching), [ChainedInstrumentation 22.4](https://github.com/graphql-java/graphql-java/blob/v22.4/src/main/java/graphql/execution/instrumentation/ChainedInstrumentation.java).

---

## Q37. (!) Стратегии версионирования API через Gateway

```text
GET /api/users отдаёт разные представления по Accept, общий HTTP-кэш включён. Старой версии планируют объявить дату прекращения поддержки и дату отключения. Что изменится при версии в URI, заголовке или query и как сохранить корректные ответы кэша?
```

Есть четыре способа передать версию API: в пути, отдельном заголовке, media type или query-параметре. Gateway может выбрать маршрут по этим данным. Выбор зависит от клиентов, кэша и способа описания контракта.

### 1. URI Versioning

```
GET /api/v1/users
GET /api/v2/users
```

**Реализация в Gateway:**

```yaml
routes:
  - id: users-v1
    uri: lb://users-service-v1
    predicates:
      - Path=/api/v1/users/**
  - id: users-v2
    uri: lb://users-service-v2
    predicates:
      - Path=/api/v2/users/**
```

**Плюсы:** явность, простота кэширования, легко тестировать.  
**Минусы:** версия становится частью URI, поэтому при её смене клиентам приходится обновлять ссылки и настройки.

### 2. Header Versioning

```
GET /api/users
Accept-Version: v2
# или
X-API-Version: 2
```

**Реализация через предикат на заголовок:**

```yaml
routes:
  - id: users-v2
    uri: lb://users-service-v2
    predicates:
      - Path=/api/users/**
      - Header=Accept-Version, v2
  - id: users-v1
    uri: lb://users-service-v1
    predicates:
      - Path=/api/users/**
      - Header=Accept-Version, v1
```

### 3. Content Negotiation (Media Type Versioning)

```
GET /api/users
Accept: application/vnd.company.api+json;version=2
```

Связывает версию с представлением ресурса. При выборе по `Accept` сервер добавляет `Vary: Accept`, чтобы совместимый HTTP-кэш не смешивал ответы. При выборе по `Accept-Version` указывают `Vary: Accept-Version`. Версии в пути или query уже входят в URI, но настройки CDN могут игнорировать параметры query. [RFC 9111 §4.1](https://www.rfc-editor.org/rfc/rfc9111.html#section-4.1).

### 4. Query Parameter Versioning

```
GET /api/users?version=2
```

Простой для отладки, но параметр нужно учитывать в кэшировании и документации.

### Стратегии управления версиями на Gateway

**Canary.** Для постепенного перевода трафика на совместимую реализацию можно задать два маршрута с `Weight` из одной группы, как в Q23. Версию клиентского контракта выбирают отдельно.

**Объявление сроков.** `Deprecation` передаёт дату устаревания как Structured Field Date. `Sunset` сообщает момент ожидаемого отключения в формате HTTP-date. Пример ниже обозначает устаревание 1 декабря и отключение 31 декабря 2026 года.

```http
Deprecation: @1796083200
Sunset: Thu, 31 Dec 2026 23:59:59 GMT
```

[RFC 9745 о Deprecation](https://www.rfc-editor.org/rfc/rfc9745.html), [RFC 8594 о Sunset](https://www.rfc-editor.org/rfc/rfc8594.html).

Срок поддержки каждой версии определяют по обязательствам перед клиентами. Об устаревании сообщают заранее и указывают срок миграции; универсального ограничения в две версии нет.

---

## Q38. (!) Retry и Circuit Breaker на уровне API Gateway

```text
Server WebFlux 4.3.5. GET /orders идемпотентен. CircuitBreaker в состоянии CLOSED оборачивает Retry с retries=1 и правилом повторить HTTP 503. Backend отвечает 503, затем 200. Все попытки укладываются в дедлайн. Отдельный POST создаёт заказ без механизма идемпотентности. Как различаются результаты и безопасность повторов?
```

`Retry` помогает пережить кратковременный сбой, а `CircuitBreaker` ограничивает новые вызовы к сервису, который устойчиво ошибается. В `CLOSED` вызовы проходят, в `OPEN` новые вызовы отклоняются, а в `HALF_OPEN` допускается ограниченная пробная группа. Для Retry задают число попыток, условия, backoff и общий бюджет времени; для CircuitBreaker – окно, порог отказов, ожидание в OPEN и пробные вызовы в HALF_OPEN. `fallbackUri` возможен, но должен давать корректный ответ для конкретной операции.

Безопасность повторов зависит от **идемпотентности операции**. GET по контракту HTTP идемпотентен. Прокси не должен автоматически повторять неидемпотентный запрос. Повтор POST допустим, если контракт делает операцию идемпотентной, например backend атомарно фиксирует ключ и результат и возвращает тот же исход при повторе. [RFC 9110 §9.2.2](https://www.rfc-editor.org/rfc/rfc9110.html#section-9.2.2). Повтор запроса с телом может требовать буферизации и увеличивать память Gateway. Таймауты обязательны, иначе одна попытка способна занять весь бюджет. Сочетание Retry и CircuitBreaker зависит от порядка фильтров: Gateway повторяет фильтры, стоящие после Retry; нельзя утверждать, что Resilience4j автоматически всегда блокирует повторы при открытой цепи.

```yaml
filters:
  - name: CircuitBreaker
    args:
      name: downstream-cb
      fallbackUri: forward:/fallback/downstream
      statusCodes:
        - SERVICE_UNAVAILABLE
  - name: Retry
    args:
      retries: 1
      statuses:
        - SERVICE_UNAVAILABLE
      methods:
        - GET
      backoff:
        firstBackoff: 50ms
        maxBackoff: 500ms
        factor: 2
```

В видимом сценарии breaker изначально CLOSED. `retries: 1` разрешает до двух попыток. На первой `503` остаётся внутри Retry, на второй приходит `200`. Внешний breaker учитывает один успешный логический вызов. Если порядок поменять, breaker может увидеть отдельные попытки. Будет ли Retry повторять открытие цепи или выданный fallback, зависит от критериев повторения и наблюдаемого результата. YAML иллюстрирует именно трассу `503 → 200`, а не исчерпывающую настройку списка ошибок: в 4.3 Retry учитывает также серию `5XX` и классы исключений `IOException` и `TimeoutException`, если их не переопределить. Для строгой политики эти критерии настраивают явно. Реальный временной бюджет включает таймауты попыток и паузы. Jitter уменьшает синхронность повторов.

Источники: [Spring Gateway Retry](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/retry-factory.html), [Spring Gateway CircuitBreaker](https://docs.spring.io/spring-cloud-gateway/reference/4.3/spring-cloud-gateway-server-webflux/gatewayfilter-factories/circuitbreaker-filter-factory.html).

---

## See also

- [Микросервисы](microservices-interview.md) - паттерн API Gateway как точка входа в микросервисную систему
- [Spring Cloud](../frameworks/spring/spring-cloud-interview.md) - экосистема Spring Cloud: Service Discovery, Config Server, Circuit Breaker
- [Балансировка нагрузки](load-balancing-interview.md) - интеграция Gateway с Ribbon/Spring Cloud LoadBalancer для распределения трафика
- [Паттерны отказоустойчивости](resilience-patterns-interview.md) - Circuit Breaker, Retry и Bulkhead на уровне Gateway
- [Распределённые системы](distributed-systems-interview.md) - API Gateway как facade для распределённой системы
- [Сетевые протоколы](networking-interview.md) - HTTP/2, TLS termination и WebSocket proxying на уровне Gateway
- [HTTP & REST](../api/http-rest-interview.md) - версионирование API, CORS и трансформация запросов/ответов
- [Стратегии кэширования](caching-strategies-interview.md) - кэширование ответов на уровне Gateway для снижения нагрузки
- [Strangler Fig Pattern](strangler-fig-interview.md) - proxy, routing, Martin Fowler, incremental, rollback, feature flags, real…
