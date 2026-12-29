---
title: "Вопросы на собеседовании: Контрактное тестирование"
description: "Контрактное тестирование микросервисов: Consumer-Driven Contracts, Pact JVM, Pact Broker, provider verification, provider states, Spring Cloud Contract, can-i-deploy, интеграция в CI/CD, сравнение с integration/E2E-тестами."
tags:
  - interview
  - testing
  - contract-testing-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Contract Testing"
  - "Contract Testing interview"
  - "Contract Testing собеседование"
prerequisites:
  - "[contract-testing](contract-testing-interview.md)"
next: []
updated: "2026-05-27"
---
# Вопросы на собеседовании: Контрактное тестирование

Контрактное тестирование (`Contract Testing`) проверяет соответствие API-контрактов между сервисами без поднятия полного стенда: consumer фиксирует ожидания, provider верифицирует, что выдаёт именно то, что consumer использует. Этот файл покрывает `Consumer-Driven Contract Testing` (`CDCT`), `Pact JVM`, `Pact Broker`, provider verification и provider states, `Spring Cloud Contract`, `can-i-deploy` и интеграцию в `CI/CD`, а также trade-off'ы по сравнению с интеграционными и `E2E`-тестами.

**Контрактное тестирование** — промежуточный слой между `unit` и `E2E`: оно даёт уверенность, что два сервиса совместимы между собой, но не требует развёртывания их обоих в одном окружении. На собеседовании умение объяснить разницу между CDC и producer-driven подходом, работу `Pact Broker` и `can-i-deploy` — показатель зрелости в микросервисной архитектуре.

## Полезные ссылки

### Официальная документация

- [Pact Docs](https://docs.pact.io/) — основная документация Pact
- [Pact JVM — Consumer JUnit 5](https://docs.pact.io/implementation_guides/jvm/consumer/junit5) — руководство по consumer-тестам на JUnit 5
- [Pact JVM — Provider JUnit 5](https://docs.pact.io/implementation_guides/jvm/provider/junit5) — руководство по provider-верификации
- [Pact Broker](https://docs.pact.io/pact_broker) — центральное хранилище контрактов
- [can-i-deploy](https://docs.pact.io/pact_broker/can_i_deploy) — проверка совместимости перед деплоем
- [Pact Terminology](https://docs.pact.io/getting_started/terminology) — терминология Pact
- [Pact vs other tools](https://docs.pact.io/getting_started/comparisons) — сравнение с другими инструментами
- [Spring Cloud Contract Reference](https://docs.spring.io/spring-cloud-contract/reference/) — официальная документация
- [Baeldung: Consumer Driven Contracts with Pact](https://www.baeldung.com/pact-junit-consumer-driven-contracts) — гайд по Pact + JUnit
- [Baeldung: An Intro to Spring Cloud Contract](https://www.baeldung.com/spring-cloud-contract) — гайд по Spring Cloud Contract
- [Martin Fowler: Consumer-Driven Contracts](https://martinfowler.com/articles/consumerDrivenContracts.html) — классическая статья

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы контрактного тестирования**
- [Q1. (!) Что такое контрактное тестирование и какую проблему оно решает?](#q1--что-такое-контрактное-тестирование-и-какую-проблему-оно-решает)
- [Q2. (!) Что такое Consumer-Driven Contract Testing (CDCT)?](#q2--что-такое-consumer-driven-contract-testing-cdct)
- [Q3. В чём разница между consumer-driven и provider-driven (schema-first) подходами?](#q3-в-чём-разница-между-consumer-driven-и-provider-driven-schema-first-подходами)
- [Q4. Где контрактное тестирование находится в тестовой пирамиде?](#q4-где-контрактное-тестирование-находится-в-тестовой-пирамиде)
- [Q5. Какие инструменты контрактного тестирования существуют?](#q5-какие-инструменты-контрактного-тестирования-существуют)

**Основы Pact**
- [Q6. (!) Что такое Pact и как он работает?](#q6--что-такое-pact-и-как-он-работает)
- [Q7. Что такое pact-файл и как он устроен?](#q7-что-такое-pact-файл-и-как-он-устроен)
- [Q8. Что такое interaction в Pact?](#q8-что-такое-interaction-в-pact)
- [Q9. (!) Какие matchers поддерживает Pact и зачем они нужны?](#q9--какие-matchers-поддерживает-pact-и-зачем-они-нужны)

**Consumer-тесты на Pact JVM**
- [Q10. (!) Как написать consumer-тест на Pact JVM + JUnit 5?](#q10--как-написать-consumer-тест-на-pact-jvm--junit-5)
- [Q11. Что делает `PactConsumerTestExt` и `@PactTestFor`?](#q11-что-делает-pactconsumertestext-и-pacttestfor)
- [Q12. Как собрать тело запроса/ответа через `PactDslJsonBody`?](#q12-как-собрать-тело-запросаответа-через-pactdsljsonbody)
- [Q13. Куда Pact сохраняет сгенерированные контракты?](#q13-куда-pact-сохраняет-сгенерированные-контракты)

**Provider verification**
- [Q14. (!) Что такое provider verification и как она работает?](#q14--что-такое-provider-verification-и-как-она-работает)
- [Q15. (!) Как написать provider-тест на Pact JVM + JUnit 5?](#q15--как-написать-provider-тест-на-pact-jvm--junit-5)
- [Q16. Как подключить провайдера к `Pact Broker`?](#q16-как-подключить-провайдера-к-pact-broker)
- [Q17. Зачем публиковать результаты верификации обратно в брокер?](#q17-зачем-публиковать-результаты-верификации-обратно-в-брокер)

**Provider states**
- [Q18. (!) Что такое provider states и зачем они нужны?](#q18--что-такое-provider-states-и-зачем-они-нужны)
- [Q19. Как реализовать `@State` в Pact JVM?](#q19-как-реализовать-state-в-pact-jvm)
- [Q20. Какие есть антипаттерны в использовании provider states?](#q20-какие-есть-антипаттерны-в-использовании-provider-states)

**Pact Broker**
- [Q21. (!) Что такое Pact Broker и зачем он нужен?](#q21--что-такое-pact-broker-и-зачем-он-нужен)
- [Q22. Как работает Pact Matrix?](#q22-как-работает-pact-matrix)
- [Q23. (!) Как работает `can-i-deploy` и зачем он нужен?](#q23--как-работает-can-i-deploy-и-зачем-он-нужен)
- [Q24. Что такое теги и environments в Pact Broker?](#q24-что-такое-теги-и-environments-в-pact-broker)
- [Q25. Что такое `record-deployment` и WIP (work-in-progress) pacts?](#q25-что-такое-record-deployment-и-wip-work-in-progress-pacts)

**Интеграция с Spring Boot**
- [Q26. Как интегрировать Pact JVM со Spring Boot?](#q26-как-интегрировать-pact-jvm-со-spring-boot)
- [Q27. Как тестировать асинхронный обмен через Pact (Kafka, RabbitMQ)?](#q27-как-тестировать-асинхронный-обмен-через-pact-kafka-rabbitmq)

**Spring Cloud Contract**
- [Q28. (!) Что такое Spring Cloud Contract и чем он отличается от Pact?](#q28--что-такое-spring-cloud-contract-и-чем-он-отличается-от-pact)
- [Q29. (!) Как описать контракт на Groovy DSL в Spring Cloud Contract?](#q29--как-описать-контракт-на-groovy-dsl-в-spring-cloud-contract)
- [Q30. Как устроен producer side в Spring Cloud Contract?](#q30-как-устроен-producer-side-в-spring-cloud-contract)
- [Q31. Как consumer использует stubs через `@AutoConfigureStubRunner`?](#q31-как-consumer-использует-stubs-через-autoconfigurestubrunner)
- [Q32. Можно ли интегрировать Spring Cloud Contract с Pact Broker?](#q32-можно-ли-интегрировать-spring-cloud-contract-с-pact-broker)

**CI/CD и процесс**
- [Q33. (!) Как выглядит CI/CD pipeline с контрактным тестированием?](#q33--как-выглядит-cicd-pipeline-с-контрактным-тестированием)
- [Q34. Как обрабатывать breaking changes в контрактах?](#q34-как-обрабатывать-breaking-changes-в-контрактах)
- [Q35. Что такое bi-directional contract testing?](#q35-что-такое-bi-directional-contract-testing)

**Trade-off'ы и подводные камни**
- [Q36. (!) Когда контрактное тестирование не нужно?](#q36--когда-контрактное-тестирование-не-нужно)
- [Q37. (!) Чем контрактное тестирование отличается от integration и E2E-тестов?](#q37--чем-контрактное-тестирование-отличается-от-integration-и-e2e-тестов)
- [Q38. Может ли контрактное тестирование заменить OpenAPI/Schema validation?](#q38-может-ли-контрактное-тестирование-заменить-openapischema-validation)
- [Q39. Какие типичные ошибки в использовании Pact встречаются на практике?](#q39-какие-типичные-ошибки-в-использовании-pact-встречаются-на-практике)
- [Q40. Как внедрить контрактное тестирование в команду с нуля?](#q40-как-внедрить-контрактное-тестирование-в-команду-с-нуля)
- [Q41. (!) Какие best practices для контрактного тестирования?](#q41--какие-best-practices-для-контрактного-тестирования)
- [Q42. Как тестировать версионирование API через контракты?](#q42-как-тестировать-версионирование-api-через-контракты)

---

## Q1. (!) Что такое контрактное тестирование и какую проблему оно решает?

```text
OrderService читает userId из ответа UserService. Обе команды выпускаются отдельно.
UserService заменил userId на user_id. Unit-тесты обоих сервисов зелёные.
Какую проверку на границе API добавить, чтобы обнаружить изменение до выката?
```

**Контрактное тестирование** (`Contract Testing`) — это техника тестирования интеграций между сервисами, при которой проверяется соблюдение контракта (формата запроса/ответа, HTTP-статусов, обязательных полей) между consumer'ом и provider'ом. Идея: вместо поднятия всей системы и прогона `E2E`-тестов, мы проверяем каждую пару `consumer ↔ provider` в изоляции.

### Проблема, которую решает

В микросервисной архитектуре типичная проблема — **integration hell**:
- Сервис A вызывает сервис B. Команда B случайно переименовала поле `userId → user_id`.
- `Unit`-тесты B проходят, `unit`-тесты A проходят (они мокают B).
- В интеграционном окружении всё падает; баг долетает до прода.
- `E2E`-тесты дорогие, медленные, flaky, и часто не успевают закрыть все сценарии.

Контрактный тест говорит: «вот ожидания consumer'а, вот ответы provider'а — они совместимы». Если B удалит поле `userId`, контрактный тест провайдера упадёт на CI ещё до деплоя.

### Ключевые преимущества

| Преимущество | Объяснение |
|--------------|-----------|
| Быстрые тесты | Каждая сторона тестируется в изоляции, без реальной сети |
| Раннее обнаружение | Breaking change ловится на CI, а не в проде |
| Независимый деплой | Команды могут деплоиться независимо, если контракт совместим |
| Документация | Контракт = живая документация API |
| Уверенность в рефакторинге | Можно менять внутренности сервиса, пока контракт соблюдён |

**На собеседовании** важно подчеркнуть: контрактное тестирование — это не про проверку бизнес-логики, а про проверку **совместимости формата** и предположений, которые делают consumer'ы о provider'е.

## Q2. (!) Что такое Consumer-Driven Contract Testing (CDCT)?

```text
OrderService читает id и name из GET /users/42 и игнорирует неизвестные ключи JSON.
UserService возвращает также email и locale.
У команд независимые релизы. Кто формулирует проверяемые ожидания и какие свойства ответа нужны в этом сценарии?
```

```mermaid
graph LR
    C["OrderService читает id и name"] --> A["GET /users/42"]
    A --> P["UserService возвращает id, name, email и locale"]
```

**Consumer-Driven Contract Testing** (`CDCT`) — подход, при котором **consumer** определяет свои ожидания к provider'у, а provider обязан соответствовать этим ожиданиям. Автор идеи — Ian Robinson, подход популяризировал Martin Fowler.

### Как это работает

```mermaid
graph LR
    subgraph "Consumer side"
        CT[Consumer Test] -->|запускается против| MOCK[Mock Provider]
        MOCK -->|генерирует| PACT[pact.json]
    end
    PACT -->|публикуется в| BROKER[(Pact Broker)]
    subgraph "Provider side"
        BROKER -->|pact скачивается| PV[Provider Verification]
        PV -->|проверяет реальный| PROV[Provider API]
    end
    PV -->|публикует результат| BROKER
```

1. Consumer пишет тест, используя mock provider'а от Pact.
2. Mock сверяет запросы с заявленными взаимодействиями и возвращает заданные ответы. После успеха теста Pact сохраняет описанные взаимодействия в JSON.
3. Pact-файл публикуется в `Pact Broker`.
4. Provider скачивает pact-файл и **верифицирует**: повторяет записанные запросы против реального API и сверяет ответы.
5. Результат верификации возвращается в брокер.

### Ключевой принцип

Контракт фиксирует свойства ответа, от которых зависит клиент. Pact может принять ответ с дополнительным полем, если ожидаемые ключи совпали. Совместимость с самим клиентом зависит от его десериализатора. OrderService в этом сценарии пропустит неизвестный ключ, а другой клиент со строгой десериализацией может отклонить тот же ответ. [Сопоставление JSON в Pact JVM](https://docs.pact.io/implementation_guides/jvm/matching).

### Чем CDCT отличается от обычных API-тестов

- Провайдер не угадывает, какие поля нужны консьюмерам — консьюмеры сами заявляют.
- Для удаления поля учитывают также клиентов, чьих контрактов в Broker нет.
- Формат согласован через взаимную верификацию, а не через одностороннюю документацию.

## Q3. В чём разница между consumer-driven и provider-driven (schema-first) подходами?

```text
Для публичного Users API команда сопровождает OpenAPI. Внутренний Billing
из /users/42 читает только id и status. Как различаются авторы и охват двух контрактов для этой пары задач?
```

Разница в том, **кто задаёт контракт и что он фиксирует**. В consumer-driven контракт пишет потребитель и фиксирует только реально используемые поля. В provider-driven (schema-first) контракт задаёт провайдер и фиксирует всю схему API целиком.

| Аспект | Consumer-Driven (Pact) | Provider-Driven / Schema-First (OpenAPI, Spring Cloud Contract по умолчанию) |
|--------|------------------------|----------------------------------------------------------------------------|
| Кто задаёт контракт | Consumer | Provider |
| Что фиксируется | Только реально используемые поля | Для OpenAPI вся описанная схема. Для SCC DSL выбранные взаимодействия |
| Цель | Безопасность consumer'ов | Стабильность и документация всего API |
| Добавление новых полей | Не ломает consumer'ов автоматически | Может потребовать обновления схемы |
| Источник истины | Pact-файлы от каждого consumer'а | Единый schema/spec-файл (OpenAPI, `.groovy`) |
| Инструменты | `Pact` | `Spring Cloud Contract`, `OpenAPI + Schemathesis`, `Dredd` |

**В реальности** оба подхода дополняют друг друга:
- **Schema-first** хорош, когда API публичный или много consumer'ов неизвестно заранее.
- **Consumer-driven** хорош внутри одной организации, где известно, кто конкретно использует API, и важно минимизировать breaking changes для действующих клиентов.

`Spring Cloud Contract` формально поддерживает оба подхода, но чаще используется как producer-driven.

## Q4. Где контрактное тестирование находится в тестовой пирамиде?

```text
Команда отдельно проверяет локальную валидацию, совместимость HTTP-клиента
с API, работу SQL с PostgreSQL и покупку через весь стенд. Где разместить
проверку HTTP-совместимости и от чего зависит её стоимость?
```

```mermaid
graph LR
    A["Валидация входных данных"]
    B["HTTP-совместимость клиента и API"]
    C["SQL на PostgreSQL"]
    D["Покупка через весь стенд"]
```

В показанном примере контрактные тесты занимают место между unit и сквозными тестами. Их положение рядом с integration зависит от объёма инфраструктуры, которую запускает каждый набор.

```mermaid
graph TB
    E2E["E2E Tests<br/>единицы, минуты"]
    CT["Contract Tests<br/>десятки, секунды"]
    INT["Integration Tests<br/>сотни, секунды"]
    UNIT["Unit Tests<br/>тысячи, миллисекунды"]

    E2E --> CT
    CT --> INT
    INT --> UNIT
```

**Характеристики:**
- Consumer-тест обычно обращается к локальному стабу. Provider verification с реальной БД может быть дороже узкого integration-теста.
- Медленнее `unit`-тестов (всё же поднимается mock-сервер, пишется файл).
- По количеству: десятки-сотни contract-тестов покрывают большинство интеграций.

**Цель** — резко сократить количество дорогих `E2E`-тестов, перенеся проверку интеграций на contract-уровень. Подробнее про пирамиду — в [стратегиях тестирования](test-strategies-interview.md).

## Q5. Какие инструменты контрактного тестирования существуют?

```text
Первой команде нужно проверить ожидания Java- и Python-клиентов. Второй нужны
тесты Spring-провайдера и стабы из одного DSL. Третьей нужно воспроизводить
записанный трафик партнёра. Какой инструмент соответствует каждой задаче?
```

Инструменты делятся по подходу: **consumer-driven** (контракт от потребителя — `Pact`), **producer-driven / schema-first** (контракт от провайдера — `Spring Cloud Contract`, `Schemathesis`, `Dredd`) и **service virtualization** (запись и воспроизведение трафика — `Hoverfly`).

| Инструмент | Подход | Язык | Особенности |
|------------|--------|------|-------------|
| `Pact` | Consumer-driven | Многоязычный (`JVM`, `JS`, `Go`, `Python`, `.NET`, `Ruby`, `Rust`) | Pact Broker, провайдер может быть на любом языке |
| `Spring Cloud Contract` | Producer-driven (по умолчанию) | `JVM`, частично `.NET` | Groovy/YAML DSL, генерирует `WireMock`-стабы |
| `Schemathesis` | Schema-first | Python, любой HTTP API | Property-based тестирование по OpenAPI |
| `Dredd` | Schema-first | Node.js | Проверка API по OpenAPI/API Blueprint |
| `Hoverfly` | Service virtualization | Multi-lang | Запись/воспроизведение трафика |
| `PactFlow` | Managed Pact Broker | SaaS | Enterprise-версия Pact Broker с bi-directional testing |

**Pact** — де-факто стандарт для consumer-driven. **Spring Cloud Contract** — первый выбор для чисто-Spring-экосистемы, особенно когда producer хочет контролировать контракт.

## Q6. (!) Что такое Pact и как он работает?

```text
OrderService выпускается отдельно от UserService. Клиент должен получать
id и name через GET /users/42. Команды используют Pact. Что происходит
в тесте каждой стороны и какой артефакт позволяет связать проверки?
```

**Pact** — это фреймворк для `Consumer-Driven Contract Testing`, изначально созданный в `realestate.com.au`, сейчас поддерживается `Pact Foundation`. Pact делает две вещи:

1. **На стороне consumer'а**: подставляет mock-сервер, сверяет запросы и после успеха теста сохраняет объявленные взаимодействия в pact-файл.
2. **На стороне provider'а**: берёт pact-файл, повторяет запросы против реального API, сверяет ответы.

### Минимальный поток работы

```
Consumer test ──(мок Pact отвечает)──► генерирует pact.json
                                            │
                                            ▼
                                   публикация в Pact Broker
                                            │
                                            ▼
Provider test ──(pact скачивается)──► replay requests → real API
                                            │
                                            ▼
                                     verification result → Broker
```

### Pact JVM

`Pact JVM` — реализация для JVM-языков (`Java`, `Kotlin`, `Scala`, `Groovy`). Поддерживает:
- Интеграцию с `JUnit 4/5`, `ScalaTest`, `Spock`.
- HTTP- и message-контракты (Kafka, RabbitMQ через абстракцию).
- `Gradle`/`Maven` плагины для публикации pact-файлов в брокер.

```groovy
// build.gradle
testImplementation 'au.com.dius.pact.consumer:junit5:4.6.11'
testImplementation 'au.com.dius.pact.provider:junit5:4.6.11'
```

### Ключевое преимущество

Contract написан **в коде теста consumer'а**, не отдельным DSL-файлом. Это снижает порог входа и приучает команду разрабатывать контракт по месту использования API.

## Q7. Что такое pact-файл и как он устроен?

```text
В Pact Specification V3 команда передаёт HTTP-контракт от OrderService к UserService.
В сценарии GET /users/42 должен дать 200 и строковое поле name.
Какие сведения нужны проверяющей стороне в JSON-артефакте, кроме примера ответа?
```

**Pact-файл** — это JSON-документ, который содержит:
- `consumer.name` — имя сервиса-потребителя.
- `provider.name` — имя сервиса-провайдера.
- `interactions` — массив взаимодействий (request + response + provider state).
- `metadata` — версия спецификации Pact (`v2`, `v3`, `v4`).

### Пример pact-файла

```json
{
  "consumer": { "name": "OrderService" },
  "provider": { "name": "UserService" },
  "interactions": [
    {
      "description": "a request for user 42",
      "providerStates": [ { "name": "user 42 exists" } ],
      "request": {
        "method": "GET",
        "path": "/users/42",
        "headers": { "Accept": "application/json" }
      },
      "response": {
        "status": 200,
        "headers": { "Content-Type": "application/json" },
        "body": { "id": 42, "name": "John" },
        "matchingRules": {
          "body": { "$.name": { "matchers": [{ "match": "type" }] } }
        }
      }
    }
  ],
  "metadata": { "pactSpecification": { "version": "3.0.0" } }
}
```

### Версии спецификации

- **v2** — базовая, HTTP only.
- **v3** — провайдер состояний с параметрами, message pacts.
- **v4** — одновременно HTTP и message в одном файле, plugins.

Pact-файл — **источник истины** о контракте. Его не нужно править руками; он генерируется из consumer-тестов.

## Q8. Что такое interaction в Pact?

```text
Pact HTTP V3. GET /users/42 возвращает 200 для существующего пользователя
и 404 для отсутствующего. Оба поведения должен поддерживать клиент.
Что составляет одно interaction и как представить эти случаи?
```

В HTTP-контракте одно interaction описывает запрос и ожидаемый ответ. Можно задать предусловия через provider states. В асинхронном контракте interaction описывает сообщение.

### Анатомия interaction

```
interaction = {
  description:    "человекочитаемое описание",
  providerStates: [ "условия, при которых interaction воспроизводим" ],
  request:        { method, path, query, headers, body },
  response:       { status, headers, body, matchingRules }
}
```

### Пример на Pact JVM DSL

```java
builder
    .given("user 42 exists")                    // provider state
    .uponReceiving("a request for user 42")     // description
    .path("/users/42")                          // request
    .method("GET")
    .willRespondWith()                          // response
    .status(200)
    .body("{\"id\":42,\"name\":\"John\"}")
    .toPact();
```

**На собеседовании:** interaction — это не тест полной user journey; это одна HTTP-транзакция. Сложные сценарии разбиваются на несколько interactions.

## Q9. (!) Какие matchers поддерживает Pact и зачем они нужны?

```text
Pact JVM 4.6.11. Клиент ждёт целочисленный id, произвольное строковое name
и точный статус ACTIVE. Пример: id=42, name=John. Провайдер вернул
id=73, name=Maria, status=ACTIVE. Какие ограничения задают и почему важны все три?
```

**Matchers** позволяют Pact не требовать точного совпадения значений, а сравнивать по **типу, формату или regex**. Без matchers любая случайная разница (ID, timestamp) сломает верификацию.

### Типы matcher'ов в Pact JVM

| Matcher | Описание | Пример |
|---------|----------|--------|
| `stringType(v)` | Совпадение по типу (строка любая) | `.stringType("name", "John")` |
| `integerType(v)` | Целое число любого значения | `.integerType("id", 42)` |
| `numberType(v)` | Число (int/double) | `.numberType("price", 9.99)` |
| `booleanType(v)` | Булево | `.booleanType("active", true)` |
| `stringMatcher(regex, v)` | По regex | `.stringMatcher("email", "^.+@.+$", "a@b.c")` |
| `date("yyyy-MM-dd")` | Дата | `.date("createdDate", "yyyy-MM-dd")` |
| `uuid("field")` | UUID-формат | `.uuid("traceId")` |
| `eachLike(v)` | Массив объектов того же типа | `.eachLike("items", itemBody)` |
| `minArrayLike(min, v)` | Массив минимальной длины | `.minArrayLike("items", 1, itemBody)` |

### Пример: type vs value

```java
new PactDslJsonBody()
    .integerType("id", 42)              // любой integer (не обязательно 42)
    .stringValue("status", "ACTIVE")    // точно "ACTIVE"
    .stringType("name", "John")         // любая строка
    .eachLike("tags", PactDslJsonRootValue.stringType("tag1"), 1)
```

### Зачем это важно

- **Устойчивость к изменениям данных**: тест не падает из-за нового UUID.
- **Контракт — про форму, а не про конкретные значения**: консьюмер заявляет, что ожидает integer, а не «именно 42».
- **Провайдер свободнее**: может возвращать разные значения одного типа.

**Типичная ошибка новичков** — использовать `stringValue` для полей, значение которых меняется (timestamp, ID). Pact-файл становится хрупким. Правильный подход — type matchers + regex для форматов.

## Q10. (!) Как написать consumer-тест на Pact JVM + JUnit 5?

```text
Pact JVM 4.6.11, JUnit 5. UserClient(baseUrl).getUser(42) должен вызвать
GET /users/42 и разобрать JSON с id=42. UserService в consumer CI не запущен.
Как связать описание взаимодействия, тестовый адрес и вызов настоящего клиента?
```

Consumer-тест описывает ожидания от provider'а и запускает реальный HTTP-клиент против **mock-сервера Pact**.

### Полный пример

```java
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "UserService", pactVersion = PactSpecVersion.V3)
class OrderServiceConsumerPactTest {

    @Pact(consumer = "OrderService", provider = "UserService")
    RequestResponsePact getUserPact(PactDslWithProvider builder) {
        return builder
            .given("user 42 exists")
            .uponReceiving("a request for user 42")
                .path("/users/42")
                .method("GET")
            .willRespondWith()
                .status(200)
                .headers(Map.of("Content-Type", "application/json"))
                .body(new PactDslJsonBody().numberValue("id", 42))
            .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "getUserPact")
    void testGetUser(MockServer mockServer) {
        UserClient client = new UserClient(mockServer.getUrl());
        User user = client.getUser(42L);

        assertThat(user.getId()).isEqualTo(42L);
    }
}
```

Значение `id=42` связывает ответ с запросом конкретного пользователя. `numberValue("id", 42)` задаёт ожидаемое числовое значение. `integerType("id", 42)` использовал бы 42 как пример для мока и пропустил бы в verifier другой целочисленный идентификатор. Этот тест задаёт контракт только на поле, которое сценарий проверяет. [PactDslJsonBody в Pact JVM 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/consumer/src/main/kotlin/au/com/dius/pact/consumer/dsl/PactDslJsonBody.kt).

### Что здесь происходит

1. `@ExtendWith(PactConsumerTestExt.class)` — подключает JUnit 5 расширение Pact.
2. `@PactTestFor(providerName = "UserService")` — указывает имя провайдера (должно совпадать с именем в provider-тесте).
3. `@Pact` — метод-фабрика, возвращающий `RequestResponsePact` с описанием взаимодействий.
4. В тестовом методе инжектится `MockServer` с URL, по которому Pact поднимает mock.
5. Pact проверяет, что реальный `UserClient` делает именно те запросы, что описаны в pact'е.
6. По завершении теста Pact **записывает pact-файл** в `target/pacts` (или `build/pacts`).

### Важно

- Если клиент сделает запрос, **не описанный** в pact'е, тест упадёт.
- Если какой-то описанный interaction **не был вызван**, тест тоже упадёт (по умолчанию).
- Pact JVM 4.6.11 по умолчанию объединяет результат с существующим pact-файлом. Для чистого артефакта CI начинайте с пустой директории. [Pact JVM JUnit 5](https://docs.pact.io/implementation_guides/jvm/consumer/junit5).

## Q11. Что делает `PactConsumerTestExt` и `@PactTestFor`?

```text
Pact JVM 4.6.11. В одном JUnit 5 классе фабрики getUserPact и missingUserPact
объявлены для одного провайдера UserService. Каждый тест должен запускать
свою фабрику. Mock-сервер должен автоматически получать свободный порт
при каждом запуске. Как явно связать первый тест с getUserPact и получить адрес?
```

Это связка из двух элементов: `PactConsumerTestExt` поднимает инфраструктуру (mock-сервер + запись pact'а), а `@PactTestFor` указывает, какой именно контракт и для какого провайдера прогнать.

`PactConsumerTestExt` — JUnit 5 extension, заменяющий старый `PactRunner` из JUnit 4. Он:
- Сканирует методы с `@Pact` и строит `RequestResponsePact`.
- Поднимает HTTP mock-сервер на свободном (или явно указанном) порту.
- Инжектит `MockServer` в тестовый метод.
- Проверяет, что все описанные interactions были вызваны.
- Записывает pact-файл после теста.

`@PactTestFor` — аннотация, связывающая тест с конкретным pact-методом и/или провайдером.

### Варианты применения

```java
// Фрагмент одного класса. Обе фабрики @Pact используют provider = "UserService".
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "UserService", pactVersion = PactSpecVersion.V3)
class UserConsumerTest {
    @Test
    @PactTestFor(pactMethod = "getUserPact")
    void testGetUser(MockServer mockServer) {
        UserClient client = new UserClient(mockServer.getUrl());
        assertEquals(42L, client.getUser(42L).getId());
    }

    @Test
    @PactTestFor(pactMethod = "missingUserPact")
    void testMissingUser(MockServer mockServer) {
        UserClient client = new UserClient(mockServer.getUrl());
        assertThrows(UserNotFoundException.class, () -> client.getUser(42L));
    }
}
```

### Параметры

- Без `pactMethod` расширение берёт первую подходящую фабрику для `providerName`. Если обе относятся к UserService, имя провайдера не гарантирует выбор нужного сценария.
- `pactMethod` — имя метода с `@Pact` (если их несколько).
- `port` — фиксированный порт mock-сервера (по умолчанию random).
- `hostInterface` — интерфейс (по умолчанию `localhost`).
- `pactVersion` — `V2`, `V3`, `V4`.

При отсутствующем `port` Pact выбирает свободный порт автоматически. Клиент получает адрес через `mockServer.getUrl()`. В 4.6.11 `afterAll` сообщает об активных фабриках `@Pact`, которые не были выполнены. Поэтому для второй фабрики нужен отдельный тест. Если нужен минимальный класс с одним тестом, оставьте в нём одну фабрику. [PactConsumerTestExt 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/consumer/junit5/src/main/kotlin/au/com/dius/pact/consumer/junit5/PactConsumerTestExt.kt#L695).

## Q12. Как собрать тело запроса/ответа через `PactDslJsonBody`?

```text
Pact JVM 4.6.11. Требуется JSON {"id":1,"address":{"city":"London"},
"items":[{"sku":"ABC","qty":1}]}. id и qty должны быть целыми числами.
Массив с одним и с двумя подходящими элементами должен проходить.
Пустой массив и элемент с qty="1" должны отклоняться. Как задать контракт?
```

`PactDslJsonBody` — fluent-билдер для описания JSON-тел с matcher'ами.

### Простой объект

```java
new PactDslJsonBody()
    .integerType("id", 1)
    .stringType("name", "John")
    .booleanType("active", true)
    .numberType("score", 4.5)
```

### Вложенные объекты

```java
new PactDslJsonBody()
    .integerType("id", 1)
    .object("address")
        .stringType("street", "Main St")
        .stringType("city", "London")
    .closeObject()
```

### Массивы

```java
new PactDslJsonBody()
    .stringType("orderId", "ORD-123")
    .array("items")
        .object()
            .stringType("sku", "ABC")
            .integerType("qty", 1)
        .closeObject()
    .closeArray()

// или minArrayLike: минимум один однотипный элемент
new PactDslJsonBody()
    .minArrayLike("items", 1,
        new PactDslJsonBody()
            .stringType("sku", "ABC")
            .integerType("qty", 1))
```

Для `minArrayLike` пример с одним объектом задаёт форму элементов и допустимый минимум. Ответ с двумя такими объектами проходит. Пустой массив нарушает минимум, а `"qty":"1"` нарушает ограничение на целочисленный тип. [PactDslJsonBody 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/consumer/src/main/kotlin/au/com/dius/pact/consumer/dsl/PactDslJsonBody.kt#L1416).

### Regex

```java
new PactDslJsonBody()
    .stringMatcher("email", "^[\\w.]+@[\\w.]+$", "test@example.com")
    .datetime("createdAt", "yyyy-MM-dd'T'HH:mm:ssXXX")
    .uuid("traceId")
```

Для более сложных случаев (nested arrays, union types) в Pact JVM 4.x есть `LambdaDsl` с более лаконичным синтаксисом.

## Q13. Куда Pact сохраняет сгенерированные контракты?

```text
Pact JVM 4.6.11, JUnit 5. Два успешных consumer-теста запускают штатными
Maven и Gradle задачами из корней своих проектов. Пользовательскую папку
не задавали. Где собирать pact-файлы для публикации в каждом build?
```

По умолчанию pact-файлы записываются в:
- **Maven**: `target/pacts`
- **Gradle**: `build/pacts`

Имя файла: `<consumer>-<provider>.json`.

### Переопределение директории

```bash
# Свойство JVM тестового процесса
-Dpact.rootDir=custom-pacts
```

### Публикация в брокер

При смене каталога укажите один путь для тестового JVM и Gradle-плагина. В 4.6.11 без `pactDirectory` плагин ищет файлы в `build/pacts`. [PactPublishTask 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/provider/gradle/src/main/groovy/au/com/dius/pact/provider/gradle/PactPublishTask.groovy#L34).

```groovy
// build.gradle в GitLab CI
plugins {
    id 'java'
    id 'au.com.dius.pact' version '4.6.11'
}

def pactDir = layout.buildDirectory.dir('contract-tests').get().asFile

test {
    useJUnitPlatform()
    systemProperty 'pact.rootDir', pactDir.absolutePath
}

pact {
    publish {
        pactDirectory = pactDir
        pactBrokerUrl = 'https://broker.example.com'
        pactBrokerToken = System.getenv('PACT_BROKER_TOKEN')
        consumerVersion = System.getenv('CI_COMMIT_SHA')
        consumerBranch = System.getenv('CI_COMMIT_BRANCH')
    }
}
```

В CI сначала выполните `./gradlew clean test`, затем `./gradlew pactPublish` после успешных тестов. Публикуйте под неизменяемым SHA проверенной сборки.

**Рекомендация:** не коммитить pact-файлы в Git — только публиковать в брокер. Брокер становится центральным источником истины.

## Q14. (!) Что такое provider verification и как она работает?

```text
Pact HTTP V3. В контракте GET /users/42 требует 200 и строковое name.
Новый UserService возвращает 200 и поле fullName. Как воспроизвести
взаимодействие и что покажет проверка?
```

```mermaid
graph LR
    C["Pact: HTTP 200, поле name"] --- P["Текущий API: HTTP 200, поле fullName"]
```

**Provider verification** — процесс, когда provider проигрывает pact-файл против своего реального API и проверяет, что ответы соответствуют ожиданиям consumer'а.

### Поток

```mermaid
sequenceDiagram
    participant PT as Provider Test
    participant PB as Pact Broker
    participant APP as Provider App (running)
    PT->>PB: fetch pacts for "MyProvider"
    PB-->>PT: [pact-from-consumer-A, pact-from-consumer-B]
    loop для каждого interaction
        PT->>APP: set up provider state
        PT->>APP: replay request
        APP-->>PT: actual response
        PT->>PT: сравнить с ожиданием
    end
    PT->>PB: publish verification result
```

### Что именно проверяется

- **Статус-код** совпадает.
- **Заголовки**, заданные в ожидании, присутствуют и их значения соответствуют правилам сравнения. Например, `Content-Type: text/plain` не удовлетворяет ожиданию `application/json`.
- **Тело ответа** соответствует matching rules (типы, regex, обязательные поля).

Дополнительные ключи JSON-объекта ответа обычно допускаются. Matcher минимальной длины применяется к массиву. [Правила сопоставления Pact JVM](https://docs.pact.io/implementation_guides/jvm/matching).

### Где запускается

- Локально в dev-сборке.
- В CI pipeline provider'а, с публикацией результата в брокер.
- Перед деплоем `can-i-deploy` читает опубликованные результаты. HTTP-запрос выполняет provider verification.

## Q15. (!) Как написать provider-тест на Pact JVM + JUnit 5?

```text
Pact JVM 4.6.11, JUnit 5. В папке pacts есть два HTTP interactions UserService.
Spring Boot поднимает сервер на случайном порту. Как привязать этот адрес
к verifier и запустить отдельную проверку каждого interaction?
```

Provider-тест загружает pact-файл (из папки или брокера), поднимает приложение и проигрывает все interactions.

### Пример с `@PactFolder`

```java
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Provider("UserService")
@PactFolder("pacts")
class UserServiceProviderPactTest {

    @LocalServerPort
    int port;
    @Autowired UserRepository userRepository;

    @BeforeEach
    void setUp(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port, "/"));
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void verifyPact(PactVerificationContext context) {
        context.verifyInteraction();
    }

    @State("user 42 exists")
    void userExists() {
        userRepository.save(new User(42L, "John Doe", "john@example.com"));
    }
}
```

### Пример с `@PactBroker`

```java
@Provider("UserService")
@PactBroker(
    host = "broker.example.com",
    scheme = "https",
    authentication = @PactBrokerAuth(token = "${PACT_BROKER_TOKEN}"),
    consumerVersionSelectors = {
        @VersionSelector(tag = "main"),
        @VersionSelector(tag = "production", latest = "true")
    }
)
class UserServiceProviderPactTest { ... }
```

### Что здесь происходит

1. `@Provider("UserService")` — имя должно совпадать с `providerName` в consumer-тесте.
2. `@PactFolder` или `@PactBroker` — откуда брать pact-файлы.
3. `@BeforeEach` получает `PactVerificationContext` и задаёт **target** (где запущен сервис).
4. `@TestTemplate + PactVerificationInvocationContextProvider` — JUnit 5 генерирует **по тесту на каждый interaction**.
5. `context.verifyInteraction()` — выполняет HTTP-запрос и сверяет ответ.
6. `@State("user 42 exists")` — метод подготовки данных для конкретного provider state.

### Интеграция со Spring Boot

```java
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Provider("UserService")
@PactBroker
class UserServicePactTest {
    @LocalServerPort int port;
    @Autowired UserRepository userRepository;

    @BeforeEach
    void setUp(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port));
    }

    @State("user 42 exists")
    void userExists() {
        userRepository.save(new User(42L, ...));
    }

    @State(value = "user 42 exists", action = StateChangeAction.TEARDOWN)
    void userExistsTearDown() {
        userRepository.deleteById(42L);
    }
    ...
}
```

## Q16. Как подключить провайдера к `Pact Broker`?

```text
Pact JVM 4.6.11. В provider CI адрес Broker и токен передаются окружением.
Нужны контракты основной ветки клиентов и их активных версий во всех средах.
Как настроить источник, выборку и публикацию результата под SHA провайдера?
```

Брокер передаётся через аннотацию `@PactBroker` или system properties.

### Через аннотацию

```java
@Provider("UserService")
@PactBroker(
    host = "broker.example.com",
    scheme = "https",
    port = "443",
    authentication = @PactBrokerAuth(token = "${PACT_BROKER_TOKEN}")
)
class UserServicePactTest { ... }
```

### Через system properties (предпочтительно для CI)

```bash
-Dpactbroker.url=https://broker.example.com
-Dpactbroker.auth.token=$PACT_BROKER_TOKEN
-Dpact.provider.version=$GIT_SHA
-Dpact.provider.branch=$GIT_BRANCH
-Dpact.verifier.publishResults=true
```

### Consumer Version Selectors

В Pact JVM 4.6.11 современные селекторы задают методом `@PactBrokerConsumerVersionSelectors`. Для `mainBranch()` настройте основную ветку в Broker и передавайте ветку при публикации. `deployedOrReleased()` охватывает текущие deployments и поддерживаемые releases во всех окружениях. [Селекторы Broker](https://docs.pact.io/pact_broker/advanced_topics/consumer_version_selectors).

```java
@PactBrokerConsumerVersionSelectors
public static SelectorBuilder consumerVersions() {
    return new SelectorBuilder().mainBranch().deployedOrReleased();
}
```

Поместите метод внутрь класса provider-теста с `@PactBroker`. Pact JVM 4.6.11 проверяет видимость и отсутствие параметров перед вызовом селектора. [PactBrokerLoader 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/provider/src/main/kotlin/au/com/dius/pact/provider/junitsupport/loader/PactBrokerLoader.kt#L403).

### Публикация результата верификации

```bash
-Dpact.verifier.publishResults=true
-Dpact.provider.version=$GIT_SHA                   # обязательно!
-Dpact.provider.branch=$GIT_BRANCH
```

Указывайте фактическую версию провайдера. В Pact JVM 4.6.11 с JUnit 5 без `pact.provider.version` используется `0.0.0` и пишется предупреждение. Если договор загружен из Broker и публикация включена, итог может быть записан за `0.0.0`. У фактической версии провайдера своего результата при этом не появится. [Выбор версии в Pact JVM 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/provider/src/main/kotlin/au/com/dius/pact/provider/ProviderVersion.kt#L17).

## Q17. Зачем публиковать результаты верификации обратно в брокер?

```text
OrderService c12 опубликовал pact. UserService p19 успешно проверил его
локально, но Broker не получил результат. Перед выкатом c12 в production,
где работает p19, CI сообщает, что результат неизвестен. Какого факта не хватает?
```

Результаты верификации — ключевой вход для **`can-i-deploy`** и `Pact Matrix`. Без них брокер не знает, какие пары версий совместимы.

### Что даёт публикация результатов

1. **`can-i-deploy` работает** — CI/CD может проверить, что версия провайдера совместима со всеми версиями консьюмеров в целевом окружении.
2. **Matrix видна в UI брокера** — команды видят, где сломано.
3. **Webhook-и на breaking change** — автоматические уведомления consumer'ам, когда их pact не прошёл верификацию против последней версии provider'а.
4. **Badge'ы для README** — «Pact verified» на main-ветке.

### Типичная ошибка

Если забыли передать `pact.provider.version`, в Pact JVM 4.6.11 с JUnit 5 проверьте предупреждение и версию результата в Broker. Например, результат за `0.0.0` оставляет пару c12/p19 в состоянии unknown. Передайте в тестовую JVM версию, которую CI использует для выката p19, например SHA сборки, и сверяйте результат для той же пары.

## Q18. (!) Что такое provider states и зачем они нужны?

```text
GET /users/42 возвращает 200 при наличии пользователя и 404 при его отсутствии.
Verifier может запускать эти два Pact interactions в любом порядке.
Как задать предусловие каждого и сделать проверки независимыми?
```

**Provider state** — описание предусловия, при котором конкретное interaction имеет смысл. Примеры: «user 42 exists», «cart has 3 items», «no orders yet».

### Зачем нужны

Один и тот же запрос `GET /users/42` может вернуть:
- `200 OK` если пользователь есть.
- `404 Not Found` если его нет.

Оба сценария — валидный контракт. Они различаются провайдер-состоянием:

```java
// Consumer-side
builder
    .given("user 42 exists")
    .uponReceiving("a request for user 42")
    .path("/users/42").method("GET")
    .willRespondWith().status(200).body(...)
    .toPact();

builder
    .given("user 42 does not exist")
    .uponReceiving("a request for missing user")
    .path("/users/42").method("GET")
    .willRespondWith().status(404)
    .toPact();
```

### Как провайдер отрабатывает

Провайдер реализует методы, помеченные `@State`, которые **перед каждым interaction** приводят систему в нужное состояние:

```java
@State("user 42 exists")
void setupUser42() {
    userRepository.save(new User(42L, "John", "john@example.com"));
}

@State("user 42 does not exist")
void removeUser42() {
    userRepository.deleteById(42L);
}
```

### Provider state с параметрами (Pact v3+)

```java
// Consumer
builder.given("user exists", Map.of("userId", 42, "name", "John"))
       .uponReceiving(...)...

// Provider
@State("user exists")
void userExists(Map<String, Object> params) {
    long userId = ((Number) params.get("userId")).longValue();
    String name = (String) params.get("name");
    userRepository.save(new User(userId, name, "..."));
}
```

Параметризованные states — мощный инструмент: один state-метод обрабатывает много interactions.

## Q19. Как реализовать `@State` в Pact JVM?

```text
Pact JVM 4.6.11. Два interactions используют состояние user exists
с параметрами userId=42 и userId=73. После проверки данные должны
освобождаться. Как связать обработчики подготовки и очистки с контрактом?
```

Аннотация `@State` объявляется на методе в provider-тесте и выполняется **до** каждого interaction с таким state'ом.

### Каркас provider-теста

В примере Spring создаёт репозитории приложения и запускает HTTP-сервер на случайном порту. Записи с тестовыми ID принадлежат этому прогону. Для одновременных прогонов выделяйте отдельные схемы или диапазоны ID.

```java
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Provider("UserService")
@PactBroker
class UserServicePactTest {

    @Autowired UserRepository userRepository;
    @Autowired CartRepository cartRepository;
    @Autowired OrderRepository orderRepository;

    @LocalServerPort int port;

    @BeforeEach
    void setUp(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port));
    }

    // Сетап
    @State("user 42 exists")
    void user42Exists() {
        userRepository.save(new User(42L, "John", "john@example.com"));
    }

    // Очистка — выполняется после interaction
    @State(value = "user 42 exists", action = StateChangeAction.TEARDOWN)
    void user42ExistsTearDown() {
        userRepository.deleteById(42L);
    }

    // Только для изолированной БД этого прогона.
    // Несколько states в одном методе
    @State({ "cart is empty", "user has no orders" })
    void emptyCart() {
        cartRepository.deleteAll();
        orderRepository.deleteAll();
    }

    // С параметрами
    @State("user exists")
    void userExists(Map<String, Object> params) {
        long id = ((Number) params.get("userId")).longValue();
        userRepository.save(new User(id, "Pact user", "pact@example.test"));
    }

    @State(value = "user exists", action = StateChangeAction.TEARDOWN)
    void userExistsTearDown(Map<String, Object> params) {
        long id = ((Number) params.get("userId")).longValue();
        userRepository.deleteById(id);
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void verify(PactVerificationContext context) {
        context.verifyInteraction();
    }
}
```

Для обоих обработчиков `user exists` Pact передаёт параметры текущего interaction. Так при `userId=73` очищается запись 73, а при `userId=42` очищается запись 42. На общей БД ограничьте операции данными конкретной фикстуры. [Вызов state-методов в Pact JVM 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/provider/junit5/src/main/kotlin/au/com/dius/pact/provider/junit5/PactVerificationStateChangeExtension.kt#L82).

### Порядок выполнения

1. Setup-`@State` метод.
2. HTTP-запрос → реальный контроллер.
3. Сравнение ответа с pact'ом.
4. Teardown-`@State` метод (если определён).
5. Следующий interaction.

## Q20. Какие есть антипаттерны в использовании provider states?

```text
Сначала pact-тест записывает пользователя 42. Второй тест ждёт 404,
но рассчитывает на порядок запуска и не чистит данные. При смене порядка
результат меняется. Как устроить provider states для этих двух проверок?
```

Общая ошибка одна: **state пытается делать слишком много**. Здоровый state — это детерминированная подготовка данных (один-два INSERT), а не бизнес-операция, не цепочка зависимостей и не «общий набор тестовых данных». Чем атомарнее и явнее state, тем устойчивее верификация.

| Антипаттерн | Почему плохо | Как правильно |
|-------------|--------------|---------------|
| Сложные бизнес-сценарии в state | State должен быть «установить данные», а не «выполнить use case» | Дроби на атомарные states |
| Один state зависит от другого | Порядок запуска interactions не гарантирован | Каждый state — самодостаточен |
| Общий state «the usual test data» | Непонятно, что именно нужно | Явное описание: «user with id 42 and 3 orders» |
| Подмена проверяемого обработчика или готового HTTP-ответа | Проверка может пройти при ошибке в контроллере или сериализации | Сохраните реальный путь обработки запроса. Управляемые зависимости допустимы, если они воспроизводят предусловие и не скрывают проверяемое поведение |
| State модифицирует глобальное состояние без cleanup | Тесты влияют друг на друга | `StateChangeAction.TEARDOWN` или отдельные данные для каждого interaction |
| State с именем «users have been created» (пассивный залог) | Непонятно, что и сколько | «3 users exist with ids 1, 2, 3» |

State готовит предусловие. Для одной проверки достаточно управляемого ответа внешней службы. Для другой поведение зависит от SQL, и тогда подходит настоящая БД, например в Testcontainers. В обоих случаях verifier проверяет реальный обработчик и его сериализацию. [Provider tests](https://docs.pact.io/provider).

## Q21. (!) Что такое Pact Broker и зачем он нужен?

```text
Три потребителя выпускаются независимо от одного провайдера.
CI должен знать, кто опубликовал контракт и проверил ли его нужный билд.
Что должен хранить общий сервис и что он может сообщить перед выкатом?
```

**Pact Broker** — центральное хранилище pact-файлов и результатов верификации. Это не просто файловый репозиторий, а сервис, который:

- **Хранит pact'ы** с версиями, тегами и метаданными.
- **Ведёт Pact Matrix** — таблицу совместимости consumer × provider.
- **Предоставляет API для `can-i-deploy`** — принимает решение о безопасности деплоя.
- **Отправляет webhook'и** на события (новый pact, сломанная верификация).
- **Показывает UI** — граф зависимостей, история, badge'ы.

### Без брокера vs с брокером

| Аспект | Без брокера | С Pact Broker |
|--------|-------------|---------------|
| Где хранить pact'ы | В Git (хрупко), в shared FS | В брокере |
| Как провайдер узнаёт о новых pact'ах | Manual | Webhook → CI |
| Как проверить совместимость | Manual | `can-i-deploy` |
| История | `git log` | UI, API |
| Matrix | Нет | Автоматически |

### Варианты деплоя

- **OSS Pact Broker** (Ruby + PostgreSQL) — self-hosted через Docker.
- **PactFlow** предоставляет управляемый Broker и bi-directional testing.

```yaml
# Фрагмент compose.yaml с уже настроенной PostgreSQL БД db
services:
  pact-broker:
    image: pactfoundation/pact-broker:latest
    ports: ["9292:9292"]
    environment:
      PACT_BROKER_DATABASE_URL: postgres://postgres:pass@db/pactbroker
```

### На собеседовании

Часто спрашивают: «в чём ценность брокера?». Ответ: **интеграция CDCT в CI/CD**. Без брокера контрактное тестирование превращается в ручной процесс обмена JSON'ами.

## Q22. Как работает Pact Matrix?

```text
C1 и C2 являются версиями одного consumer. Они опубликовали разные
по содержимому Pact для одного provider. В Pact Matrix есть успешный
результат для C1/P1 и провал для C2/P2. Для содержимого Pact от C2
и версии P1 в Broker нет опубликованного результата. В production
сейчас работает P1. Как читать строку C2 перед выкатом этой версии?
```

**Pact Matrix** — двумерная таблица:
- По строкам: версии consumer'а и его pact'ы.
- По столбцам: версии provider'а и результаты верификации.

Ячейка показывает результат проверки содержимого Pact версии consumer конкретной версией provider. Для C2 и работающего P1 результат неизвестен. Для C2 и P2 опубликован провал проверки. Обе ячейки мешают пройти гейт, если соответствующая версия provider активна в целевой среде и проверка этой пары обязательна.

Допустим, C2 опубликовал бы то же содержимое, что и C1, для той же пары приложений. Тогда успех P1 для этого содержимого был бы доступен и в строке C2, даже без отдельного прогона C2/P1. Провал P2 относится к P2. Он не перезаписывает результат P1. [Версионирование в Pact Broker](https://docs.pact.io/getting_started/versioning_in_the_pact_broker).

```
             Provider v1.0  Provider v1.1  Provider v2.0
Consumer v1    ✅             ✅             ❌ (breaking)
Consumer v2    ❌             ✅             ✅
Consumer v3    —              —             ✅
```

### Зачем матрица нужна

1. **`can-i-deploy`** спрашивает матрицу: «Consumer v2 хочет в production, где Provider v1.1 — совместимы?» Смотрим ячейку → ✅ → деплой разрешён.
2. **Анализ breaking changes**: видно, на каком консьюмере перестал работать provider v2.0.
3. **Планирование миграций**: видно, какие консьюмеры ещё не готовы к новой версии.

### Environments и tags

Брокер умеет помечать версии, которые **развёрнуты** в конкретном окружении. Тогда матрица знает: «в production сейчас Consumer v2 и Provider v1.1 — они совместимы».

## Q23. (!) Как работает `can-i-deploy` и зачем он нужен?

```text
В Pact Broker обе активные версии OrderService, c12 и c13, зарегистрированы
в production. Pact от c13 отличается от pact от c12. Для содержимого c12
есть успешная проверка UserService p19. Для содержимого c13 и p19 в Broker
нет результата. Что покажет гейт для p19 и когда записать факт выката?
```

**`can-i-deploy`** — CLI-команда `pact-broker-client`, которая отвечает на вопрос: «безопасно ли задеплоить эту версию сервиса в это окружение?».

### Как это работает

1. Брокер смотрит матрицу.
2. Находит все версии зависимых сервисов, сейчас развёрнутых или выпущенных и ещё поддерживаемых в целевом окружении.
3. Проверяет: есть ли успешная верификация между `моей версией` и **всеми** развёрнутыми версиями?
4. Если да — exit 0 (safe). Если нет — exit 1 + отчёт.

Для нового содержимого c13 матрица показывает неизвестный результат. Гейт p19 не проходит, пока потребность в проверке c13 сохраняется. Если бы c13 опубликовал то же содержимое, что и c12, Broker мог бы использовать существующий успех p19 и отдельный незавершённый прогон не мешал бы выкату при наличии всех прочих результатов. [Версионирование в Broker](https://docs.pact.io/getting_started/versioning_in_the_pact_broker) · [Активные версии среды](https://docs.pact.io/pact_broker/recording_deployments_and_releases).

### Пример использования

```bash
# Перед деплоем провайдера v2.3.1 в production
pact-broker can-i-deploy \
    --pacticipant UserService \
    --version 2.3.1 \
    --to-environment production \
    --broker-base-url https://broker.example.com \
    --broker-token $PACT_BROKER_TOKEN
```

Вывод:
```
Computer says yes \o/

CONSUMER         | C.VERSION | PROVIDER    | P.VERSION | SUCCESS?
OrderService     | 1.5.0     | UserService | 2.3.1     | true
PaymentService   | 1.2.3     | UserService | 2.3.1     | true
```

или:
```
Computer says no ¯\_(ツ)_/¯

CONSUMER         | C.VERSION | PROVIDER    | P.VERSION | SUCCESS?
OrderService     | 1.5.0     | UserService | 2.3.1     | false
```

### После успешного деплоя

```bash
pact-broker record-deployment \
    --pacticipant UserService \
    --version 2.3.1 \
    --environment production
```

Брокер обновляет матрицу «какая версия где развёрнута». Теперь консьюмеры могут спросить, совместимы ли они с prod.

### Проверка перед деплоем

Для независимого деплоя эта команда проверяет версии именно в целевом окружении. [Can I Deploy](https://docs.pact.io/pact_broker/can_i_deploy).

## Q24. Что такое теги и environments в Pact Broker?

```text
У UserService p18 и p19 есть тег production. Последний успешный деплой
p19 заменил p18 в том же application instance. Чем отличается выборка
по тегу от записи фактического состояния среды?
```

Теги и environments — два механизма маркировки версий.

### Tags (устаревший подход)

Версия помечается строкой-тегом: `main`, `production`, `feature-xyz`.

```bash
# Консьюмер помечает свою версию
pact-broker publish pacts/ --tag main --consumer-app-version $GIT_SHA

# can-i-deploy с тегом
pact-broker can-i-deploy --pacticipant MyApp --version X --to production
```

### Environments

Environments — first-class citizens с явными операциями `record-deployment` / `record-release`.

```bash
# Регистрация environment (однократно)
pact-broker create-environment --name production --production

# После деплоя
pact-broker record-deployment --pacticipant MyApp --version X --environment production

# Перед деплоем
pact-broker can-i-deploy --pacticipant MyApp --version X --to-environment production
```

### В чём разница

| Аспект | Tags | Environments |
|--------|------|--------------|
| Семантика | Просто метка | Явное понятие «развёрнуто» |
| Учёт undeploy | Нет | Да (через `record-undeployment`) |
| History | Нет | Да (полная история релизов) |
| Рекомендация | Legacy | Новый код |

### Consumer Version Selectors

Selectors — способ провайдеру сказать «верифицируй эти консьюмер-версии». Вместо старого массива `tags`:

```java
@PactBrokerConsumerVersionSelectors
public static SelectorBuilder consumerVersions() {
    return new SelectorBuilder().mainBranch().deployedOrReleased();
}
```

## Q25. Что такое `record-deployment` и WIP (work-in-progress) pacts?

```text
В production работает UserService p18. Провайдер готовит p19, а OrderService
из feature-ветки опубликовал pact для нового маршрута. Как связать учёт
фактического деплоя p19 и проверку нового контракта без блокировки ветки провайдера?
```

### record-deployment

CLI-команда, уведомляющая брокер, что версия X развёрнута в environment Y. Обязательна после успешного деплоя — иначе матрица отстаёт от реальности и `can-i-deploy` может врать.

```bash
pact-broker record-deployment \
    --pacticipant UserService \
    --version $GIT_SHA \
    --environment production
```

`record-release` подходит для одновременно поддерживаемых клиентских версий, например мобильных приложений. Конец поддержки фиксируют через `record-support-ended`. Для параллельно развёрнутых экземпляров сервиса `record-deployment` поддерживает application instances. [Deployments и releases](https://docs.pact.io/pact_broker/recording_deployments_and_releases).

### WIP pacts (Work-In-Progress)

WIP добавляет к обычной выборке контракты, ожидающие проверки в контексте ветки провайдера и не попавшие в селекторы. Ошибка WIP-проверки публикуется в Broker. Pending позволяет сохранить зелёную сборку провайдера. Версия consumer с несовместимым контрактом по-прежнему не проходит проверку деплоя.

```java
// Передайте pactbroker.providerBranch и pact.provider.branch в тестовый JVM.
@PactBroker(enablePendingPacts = "true", includeWipPactsSince = "2024-01-01")
```

Селекторы задаются методом из Q24. [WIP](https://docs.pact.io/pact_broker/advanced_topics/wip_pacts) · [Pending](https://docs.pact.io/pact_broker/advanced_topics/pending_pacts).

### Pending pacts

При `enablePendingPacts = "true"` Broker определяет pending для конкретного содержимого и ветки провайдера. Ошибка обязательного контракта без pending-статуса по-прежнему валит сборку.

## Q26. Как интегрировать Pact JVM со Spring Boot?

```text
Spring Boot 3.5, Pact JVM 4.6.11. UserClient может принять base URL.
Provider-тест проверяет контроллер через HTTP на случайном порту
и использует PostgreSQL. Когда нужен Spring и в какой момент данные должны стать видимыми серверу?
```

Интеграция асимметрична: **consumer-сторона Spring почти не требует** (тест проверяет HTTP-клиент против mock-сервера), а **provider-сторона поднимает реальное приложение** через `@SpringBootTest` и проигрывает pact'ы против запущенного контроллера с настоящей БД.

### Consumer side

Consumer-тесты **не требуют Spring** — они проверяют HTTP-клиент против mock-сервера. Если клиент — `WebClient` или `RestTemplate`, достаточно поднять его руками:

```java
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "UserService", pactVersion = PactSpecVersion.V3)
class UserClientPactTest {
    // Здесь используется фабрика getUserPact из Q10.

    @Test
    @PactTestFor(pactMethod = "getUserPact")
    void testGetUser(MockServer mockServer) {
        UserClient client = new UserClient(
            WebClient.builder().baseUrl(mockServer.getUrl()).build()
        );
        User user = client.getUser(42L).block();
        assertThat(user.getId()).isEqualTo(42L);
    }
}
```

### Provider side — со `@SpringBootTest`

```java
@SpringBootTest(
    webEnvironment = WebEnvironment.RANDOM_PORT,
    properties = {
        "spring.datasource.url=jdbc:tc:postgresql:16:///test"
    }
)
@Provider("UserService")
@PactBroker
class UserServicePactTest {

    @LocalServerPort int port;
    @Autowired UserRepository userRepository;

    @BeforeEach
    void setUp(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port));
    }

    @State("user 42 exists")
    void user42Exists() {
        userRepository.save(new User(42L, "John", "john@example.com"));
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void verify(PactVerificationContext context) {
        context.verifyInteraction();
    }
}
```

### Подводные камни

- **Security**: если эндпоинты защищены Spring Security, надо либо отключить security в test profile, либо в pact'е отдавать заголовок `Authorization`. Подробнее про тестирование security — в [интеграционном тестировании](integration-testing-interview.md).
- **Транзакции:** запрос к `RANDOM_PORT` обрабатывается в другом потоке. Незакоммиченные данные тестовой транзакции ему не видны. В примере `save` фиксирует данные вне тестовой транзакции до запроса. Очистку можно отдельно зафиксировать в `TEARDOWN`. [Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html).
- **Реальная БД**: используйте `Testcontainers` ([подробнее](testcontainers-interview.md)), а не H2 — иначе тест будет проверять не тот код, что в проде.

## Q27. Как тестировать асинхронный обмен через Pact (Kafka, RabbitMQ)?

```text
Pact JVM 4.6.11, асинхронный Pact V3. OrderService формирует JSON события
order.created. NotificationService читает строковый orderId и ожидает
status=CREATED. Kafka в тесте не запущена. Что можно проверить с каждой
стороны и какие свойства доставки останутся за пределами теста?
```

Pact поддерживает **message pacts** — контракты для асинхронных сообщений. Ключевая идея: Pact не тестирует саму Kafka/Rabbit, а проверяет **формат сообщения**, которое producer шлёт в топик, и что consumer его может разобрать.

### Общий формат примера

На стороне OrderService фабрика и сериализатор вызываются перед отправкой в Kafka. На стороне NotificationService обработчик передаёт полученные байты своему декодеру. Здесь собраны минимальные реализации этих двух путей для примера на Java 17 с Jackson:

```java
record Order(String id, String status) {}
record OrderEvent(String orderId, String status) {}

class OrderEventProducer {
    OrderEvent buildCreatedEvent(Order order) {
        return new OrderEvent(order.id(), order.status());
    }
}

class OrderEventSerializer {
    private final ObjectMapper mapper = new ObjectMapper();

    String toJson(OrderEvent event) throws JsonProcessingException {
        return mapper.writeValueAsString(event);
    }
}

class NotificationDecoder {
    private final ObjectMapper mapper = new ObjectMapper();

    OrderEvent decode(byte[] payload) throws IOException {
        JsonNode root = mapper.readTree(payload);
        return new OrderEvent(requiredText(root, "orderId"), requiredText(root, "status"));
    }

    private String requiredText(JsonNode root, String field) throws IOException {
        JsonNode value = root == null ? null : root.get(field);
        if (value == null || !value.isTextual()) {
            throw new IOException("Expected string field: " + field);
        }
        return value.textValue();
    }
}
```

### Consumer-side (тот, кто читает сообщение)

```java
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "OrderService", providerType = ProviderType.ASYNCH,
    pactVersion = PactSpecVersion.V3)
class OrderEventConsumerPactTest {
    private final NotificationDecoder notificationDecoder = new NotificationDecoder();

    @Pact(consumer = "NotificationService", provider = "OrderService")
    MessagePact orderCreatedPact(MessagePactBuilder builder) {
        return builder
            .given("order is created")
            .expectsToReceive("an order created event")
            .withContent(new PactDslJsonBody()
                .stringType("orderId", "ORD-1")
                .stringValue("status", "CREATED"))
            .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "orderCreatedPact")
    void testConsumeOrderCreated(List<Message> messages) throws IOException {
        // Pact даёт нам сериализованное сообщение
        byte[] payload = messages.get(0).contentsAsBytes();
        OrderEvent event = notificationDecoder.decode(payload);
        assertEquals(new OrderEvent("ORD-1", "CREATED"), event);
    }
}
```

### Provider-side (тот, кто публикует)

Провайдер готовит заказ в одноимённом `@State`. Метод `@PactVerifyProvider` вызывает фабрику события и сериализатор, которые использует приложение при отправке. Пример использует типы приложения `NotificationDecoder`, `OrderEventProducer` и `OrderEventSerializer`. Их экземпляры должны иметь ту же конфигурацию, что и в приложении.

```java
@Provider("OrderService")
@PactBroker
class OrderEventProducerPactTest {
    private final OrderEventProducer producer = new OrderEventProducer();
    private final OrderEventSerializer serializer = new OrderEventSerializer();
    private Order order;

    @State("order is created")
    void orderIsCreated() {
        order = new Order("ORD-1", "CREATED");
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void verify(PactVerificationContext context) {
        context.verifyInteraction();
    }

    @BeforeEach
    void before(PactVerificationContext context) {
        context.setTarget(new MessageTestTarget());
    }

    @PactVerifyProvider("an order created event")
    String orderCreated() throws JsonProcessingException {
        return serializer.toJson(producer.buildCreatedEvent(order));
    }
}
```

В этом сценарии декодер приложения принимает строковый `orderId` без приведения числа к строке. Добавьте отдельный тест декодера: `{"orderId":"ORD-1","status":"CREATED"}` даёт событие с ID `ORD-1`, а `{"orderId":1,"status":"CREATED"}` отклоняется. Pact на стороне провайдера тоже отвергает числовой ID как несовпадение типа. Если убрать `@State("order is created")` из этого примера с обычным JUnit 5 прогоном, verifier 4.6.11 остановится на setup, до сравнения JSON. [Обработка state в 4.6.11](https://github.com/pact-foundation/pact-jvm/blob/4_6_11/provider/junit5/src/main/kotlin/au/com/dius/pact/provider/junit5/PactVerificationStateChangeExtension.kt#L75) · [MessageTestTarget](https://docs.pact.io/implementation_guides/jvm/provider/junit5#messagetesttarget).

### Что проверяется, что нет

- **Проверяется**: формат JSON, типы полей, обязательность.
- **Не проверяется**: что сообщение реально попало в Kafka, что consumer его реально прочитал, маршрутизация и retries. Контракт может отдельно описывать метаданные сообщения.
- Для проверки реальной доставки нужны `Testcontainers` + Kafka ([подробнее](testcontainers-interview.md)).

## Q28. (!) Что такое Spring Cloud Contract и чем он отличается от Pact?

```text
Две Spring-команды хранят согласованный пример HTTP-взаимодействия в Groovy.
Обеим нужны проверка реального контроллера и стабильный стаб для клиента.
Как устроить этот поток в SCC 4.3.4 и чем он отличается от типового Pact?
```

```mermaid
graph LR
    C["Пример HTTP в Groovy"]
    P["Нужна проверка контроллера"]
    S["Нужен стаб для клиента"]
```

**Spring Cloud Contract** (`SCC`) — Spring-ориентированный фреймворк контрактного тестирования. По умолчанию работает **producer-driven**: провайдер описывает контракт, из него генерируются тесты для провайдера и stubs для консьюмера.

### Как SCC работает

```mermaid
graph LR
    CON[contract.groovy<br/>на стороне провайдера] --> PLUGIN[spring-cloud-contract<br/>plugin]
    PLUGIN --> TEST[Auto-generated<br/>Provider test]
    PLUGIN --> STUB[WireMock stub<br/>JAR-артефакт]
    STUB --> NEXUS[(Maven/Nexus)]
    NEXUS --> CONS[Consumer test<br/>через @AutoConfigureStubRunner]
```

1. Провайдер пишет `.groovy` или `.yml` контракт.
2. `spring-cloud-contract-maven-plugin` (или Gradle):
   - Генерирует JUnit-тесты для провайдера (которые автоматически проверяют, что контроллер соответствует контракту).
   - Пакует контракты в `stubs.jar` (`WireMock`-мапинги).
3. Провайдер публикует `stubs.jar` в Maven repository.
4. Консьюмер подтягивает stubs и тестирует свой клиент против `WireMock`.

### Pact vs Spring Cloud Contract

| Аспект | Pact | Spring Cloud Contract |
|--------|------|----------------------|
| Подход | Consumer-driven | Producer-driven (может и CDC) |
| Язык контракта | Код теста + JSON | Groovy/YAML DSL |
| Хранилище | Pact Broker | Maven/Git для типового процесса SCC 4.3 |
| Язык-агностичность | Да (JVM, JS, Go, Python, .NET) | JVM (в основном) |
| Mock на стороне consumer'а | Встроенный mock | `WireMock` |
| Async messaging | Через message pacts | Через `@AutoConfigureMessageVerifier` (Camel, Kafka) |
| Установка | `pact-jvm` зависимости | `spring-cloud-starter-contract-*` |
| CI интеграция | `can-i-deploy` | `Stub Runner` + Maven-версионирование |

### Когда что выбирать

- **Pact** — когда нужна language-agnosticism (есть .NET/Python клиенты), строгий consumer-driven подход, богатая CI-интеграция через брокер.
- **Spring Cloud Contract** — когда весь стек JVM/Spring, хочется декларативных Groovy-контрактов, важна producer-driven модель.

## Q29. (!) Как описать контракт на Groovy DSL в Spring Cloud Contract?

```text
SCC 4.3.4, Groovy DSL. GET /users/42 с Accept: application/json возвращает
200, id=42 и имя из латинских букв и пробелов. Клиентскому стабу нужен пример
John Doe. Как описать контракт для обеих сторон?
```

Контракт описывается в файле `src/test/resources/contracts/<producer>/shouldDoX.groovy`.

### HTTP-контракт

```groovy
import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "should return user by id"
    request {
        method GET()
        url "/users/42"
        headers {
            accept(applicationJson())
        }
    }
    response {
        status OK()
        headers {
            contentType(applicationJson())
        }
        body([
            id: 42,
            name: $(consumer("John Doe"), producer(regex("[A-Za-z ]+"))),
            email: $(consumer("john@example.com"), producer(regex(email())))
        ])
    }
}
```

### POST с телом и regex

```groovy
Contract.make {
    request {
        method POST()
        url "/orders"
        headers { contentType(applicationJson()) }
        body([
            userId: 42,
            amount: $(consumer(regex(number())), producer(19.99))
        ])
    }
    response {
        status CREATED()
        headers {
            contentType(applicationJson())
            header "Location", $(consumer("/orders/42"), producer(regex("/orders/[0-9]+")))
        }
        body([
            orderId: $(consumer("ORD-42"), producer(regex("ORD-[0-9]+"))),
            status: "CREATED"
        ])
    }
}
```

В ответе литерал на стороне `consumer` получает клиентский стаб. Правило на стороне `producer` применяется к фактическому ответу в тесте провайдера. В запросе POST конкретное значение `producer(19.99)` отправляет сгенерированный тест, а правило `consumer(regex(number()))` допускает подходящие значения на стабе. [Динамические свойства SCC 4.3](https://docs.spring.io/spring-cloud-contract/reference/4.3/project-features-contract/dsl-dynamic-properties.html).

### YAML-вариант

```yaml
description: should return user by id
request:
  method: GET
  url: /users/42
  headers:
    Accept: application/json
response:
  status: 200
  headers:
    Content-Type: application/json
  body:
    id: 42
    name: John Doe
  matchers:
    body:
      - path: $.name
        type: by_regex
        value: "[A-Za-z ]+"
```

### Messaging-контракт (Kafka)

```groovy
Contract.make {
    label "orderCreated"
    input { triggeredBy("createOrder()") }
    outputMessage {
        sentTo "orders.created"
        body([orderId: $(consumer("ORD-42"), producer(regex("ORD-[0-9]+"))), status: "CREATED"])
    }
}
```

## Q30. Как устроен producer side в Spring Cloud Contract?

```text
Spring Boot 3.5, SCC 4.3.4, Maven. В src/test/resources/contracts лежат
Groovy-контракты HTTP. Проверяем контроллер через MockMvc, его бизнес-сервис
подменён. Как связаны генерация тестов, базовый класс и публикуемый артефакт?
```

Producer side собирается из четырёх частей: **плагин** (генерирует тесты и стабы), **базовый класс** (готовит окружение для сгенерированных тестов), **контракты** в `src/test/resources/contracts/` и **публикация** `stubs.jar` в Maven-репозиторий. Сборка прогоняет сгенерированные тесты против контроллера. Успех подтверждает описанные взаимодействия в тестовой конфигурации.

### 1. Maven-плагин

```xml
<plugin>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-contract-maven-plugin</artifactId>
    <version>4.3.4</version>
    <extensions>true</extensions>
    <configuration>
        <baseClassForTests>
            com.example.BaseContractTest
        </baseClassForTests>
        <testFramework>JUNIT5</testFramework>
        <testMode>MOCKMVC</testMode>
    </configuration>
</plugin>
```

### 2. Base test class

Пример для Spring Boot 3.5 и SCC 4.3.4 с тестовой зависимостью `spring-cloud-starter-contract-verifier`. `@MockitoBean` находится в пакете `org.springframework.test.context.bean.override.mockito`.

```java
@SpringBootTest(webEnvironment = WebEnvironment.MOCK)
@AutoConfigureMockMvc
public abstract class BaseContractTest {

    @Autowired MockMvc mockMvc;
    @MockitoBean UserService userService;

    @BeforeEach
    void setUp() {
        RestAssuredMockMvc.mockMvc(mockMvc);
        when(userService.findById(42L))
            .thenReturn(new User(42L, "John Doe", "john@example.com"));
    }
}
```

### 3. Контракты в `src/test/resources/contracts/`

```
src/test/resources/contracts/
├── users/
│   ├── shouldReturnUserById.groovy
│   └── shouldReturn404ForMissingUser.groovy
└── orders/
    └── shouldCreateOrder.groovy
```

### 4. Что происходит при build

- Плагин генерирует `org.springframework.cloud.contract.verifier.tests.*` — JUnit-классы, наследующие `BaseContractTest`.
- Сгенерированные тесты бьют по контроллеру через `MockMvc` и проверяют, что ответ соответствует контракту.
- Если тесты проходят — плагин пакует контракты в `stubs.jar`:
  ```
  my-service-stubs.jar
    META-INF/
      com.example/my-service/1.2.3/
        contracts/users/shouldReturnUserById.groovy
        mappings/users/shouldReturnUserById.json
  ```
- `stubs.jar` публикуется в Maven рядом с обычным `.jar` через classifier `stubs`.

### Publishing

```bash
./mvnw clean install                    # локально
./mvnw deploy -DskipTests=false         # в Nexus
```

Consumer подтягивает `stubs.jar` и поднимает локальный `WireMock`-сервер, имитирующий провайдера.

## Q31. Как consumer использует stubs через `@AutoConfigureStubRunner`?

```text
SCC 4.3.4. com.example:user-service:1.2.3:stubs установлен в локальный
Maven-репозиторий. Свободный порт выбирается автоматически, а UserClient
принимает base URL. Как отправить проверочный HTTP-запрос именно к этому стабу?
```

`@AutoConfigureStubRunner` скачивает `stubs.jar` провайдера (из classpath, локального `~/.m2` или Maven-репозитория) и поднимает локальный `WireMock`-сервер по мапингам из этого артефакта. Consumer-тест делает реальный HTTP-запрос к этому WireMock и получает ровно те ответы, что описаны в контракте провайдера — отдельный mock руками писать не нужно.

### Зависимость

```groovy
testImplementation 'org.springframework.cloud:spring-cloud-starter-contract-stub-runner'
```

### Consumer-тест

Версия 1.2.3 уже установлена в локальный Maven-репозиторий. Клиент примера принимает base URL в конструкторе. [Stub Runner 4.3](https://docs.spring.io/spring-cloud-contract/reference/4.3/project-features-stubrunner/stub-runner-core.html).

```java
@SpringBootTest(webEnvironment = WebEnvironment.NONE)
@AutoConfigureStubRunner(
    ids = "com.example:user-service:1.2.3:stubs",
    stubsMode = StubRunnerProperties.StubsMode.LOCAL
)
class UserClientIntegrationTest {

    @Autowired StubFinder stubFinder;

    @Test
    void shouldGetUser() {
        String baseUrl = stubFinder.findStubUrl("com.example", "user-service").toString();
        UserClient userClient = new UserClient(baseUrl);
        User user = userClient.getUser(42L);
        assertThat(user.getId()).isEqualTo(42L);
        assertThat(user.getName()).isEqualTo("John Doe");
    }
}
```

### Режимы `stubsMode`

| Режим | Источник stubs |
|-------|----------------|
| `CLASSPATH` | На classpath (если consumer и provider в одном репо) |
| `LOCAL` | Локальный Maven (`~/.m2`) |
| `REMOTE` | Maven/Nexus/Artifactory |

### Идентификатор stub'а

Формат: `groupId:artifactId:version:classifier:port`

- `com.example:user-service:+:stubs:8081` — последняя версия, порт 8081.
- `com.example:user-service:1.2.3:stubs:8081` — конкретная версия.
- `com.example:user-service:+:stubs` — случайный порт (внедряется через `StubFinder`).

### Проверка

Consumer делает реальный HTTP-запрос, который попадает в WireMock, работающий по правилам из stubs.jar — возвращает именно то, что описано в контракте.

## Q32. Можно ли интегрировать Spring Cloud Contract с Pact Broker?

```text
Команда обновляет SCC с 3.1.10 до 4.3.4. Старый тест использовал
spring-cloud-contract-pact и repositoryRoot с pact:// для чтения из Broker.
Что переносится в штатный Stub Runner и что этот сценарий говорит о provider verification?
```

Исторический модуль `spring-cloud-contract-pact` ветки SCC 3.1 интегрировал Pact Broker с инструментами SCC. Stub Runner мог взять Pact из Broker и преобразовать его в HTTP-стаб. В штатном Stub Runner версии 4.3.4 отдельного Pact-загрузчика нет. Для обычных SCC-стабов в этой версии используют classpath или репозиторий артефактов.

### Consumer: исторический загрузчик Pact для SCC 3.1.10

```java
// Требуется модуль org.springframework.cloud:spring-cloud-contract-pact:3.1.10.
@AutoConfigureStubRunner(
    ids = "com.example:UserService",
    stubsMode = StubRunnerProperties.StubsMode.REMOTE,
    repositoryRoot = "pact://https://broker.example.com"
)
```

По умолчанию `artifactId` задаёт имя провайдера в Broker. Преобразование контракта в стаб само по себе не верифицирует провайдера. Для `can-i-deploy` нужен результат проверки нужной пары версий. [Историческая документация](https://docs.spring.io/spring-cloud-contract/docs/3.0.5/reference/htmlsingle/#how-to-use-pact) · [Исходники модуля 3.1.10](https://repo.maven.apache.org/maven2/org/springframework/cloud/spring-cloud-contract-pact/3.1.10/spring-cloud-contract-pact-3.1.10-sources.jar) · [Stub Runner 4.3](https://docs.spring.io/spring-cloud-contract/reference/4.3/project-features-stubrunner/stub-runner-core.html).

## Q33. (!) Как выглядит CI/CD pipeline с контрактным тестированием?

```text
GitLab CI. OrderService c13 публикует новый Pact. В Broker для production
записан UserService p19, а в main уже p20. Результата для нового договора
и p19 пока нет. CI блокирует неподтверждённый выкат. Какую сборку проверить
для гейта c13 и когда записать версию, которую выкатил deploy.sh?
```

```mermaid
graph LR
    C["Кандидат: OrderService c13"]
    P["Production: UserService p19"]
    M["Main: UserService p20"]
    B["Pact Broker"]
```

Consumer публикует pact, provider публикует результаты его проверки. Перед выкатом каждый спрашивает `can-i-deploy` о совместимости своей версии с активными версиями в среде. После успешного выката `record-deployment` обновляет сведения Broker о среде.

### Consumer pipeline

```mermaid
graph LR
    A[Push to branch] --> B[Build + Unit tests]
    B --> C[Consumer Pact tests]
    C --> D{tests OK?}
    D -->|no| X[Fail]
    D -->|yes| E[Publish pacts to broker]
    E --> F[can-i-deploy ?]
    F -->|no| X
    F -->|yes| G[Deploy]
    G --> H[record-deployment]
```

```yaml
# .gitlab-ci.yml (consumer)
stages: [test, pre-deploy, deploy]

test:
  stage: test
  script:
    - ./gradlew clean test
    - pact-broker publish build/pacts
        --consumer-app-version "$CI_COMMIT_SHA"
        --branch "$CI_COMMIT_BRANCH"

can-i-deploy:
  stage: pre-deploy
  script:
    - pact-broker can-i-deploy
        --pacticipant OrderService
        --version $CI_COMMIT_SHA
        --to-environment production

deploy:
  stage: deploy
  script:
    - ./deploy.sh
    - pact-broker record-deployment
        --pacticipant OrderService
        --version $CI_COMMIT_SHA
        --environment production
```

`deploy.sh` возвращает успех после подтверждённого деплоя версии `CI_COMMIT_SHA`. Запись деплоя идёт в `script` после выката. GitLab выполняет `after_script` и при некоторых ошибках задания. [GitLab after_script](https://docs.gitlab.com/ci/yaml/#after_script).

### Provider pipeline

```yaml
# Фрагмент с теми же стадиями, что у consumer.
test:
  stage: test
  script:
    # JUnit 5 verifier запускается в test. Настройка systemProperty приведена в Q39.
    - PACT_PROVIDER_VERSION="$CI_COMMIT_SHA"
      PACT_PROVIDER_BRANCH="$CI_COMMIT_BRANCH"
      PACT_VERIFIER_PUBLISHRESULTS=true
      ./gradlew test

can-i-deploy:
  stage: pre-deploy
  script:
    - pact-broker can-i-deploy
        --pacticipant UserService
        --version $CI_COMMIT_SHA
        --to-environment production
```

Настройте URL и авторизацию Broker в CI. CLI публикует pact под SHA и веткой consumer. Provider-кандидат проверяет свою сборку и публикует результат под её SHA. [Gradle-плагин](https://docs.pact.io/implementation_guides/jvm/provider/gradle) · [Свойства Pact JVM](https://docs.pact.io/implementation_guides/jvm/docs/system-properties).

### Отдельное задание на проверку версии из Broker

Обычный provider pipeline проверяет кандидата p20. Для гейта consumer c13 нужен результат против p19 из production. Настройте основную ветку провайдера в Broker, публикуйте результаты с веткой и записывайте deployments/releases. Тогда событие `contract_requiring_verification_published` позволяет запросить недостающие проверки нужных версий. [Webhook для нужной версии](https://docs.pact.io/pact_broker/webhooks#using-webhooks-with-the-contract_requiring_verification_published-event).

```json
{
  "events": [{"name": "contract_requiring_verification_published"}],
  "request": {
    "method": "POST",
    "url": "https://ci.example.com/api/v4/projects/42/trigger/pipeline",
    "headers": {"Content-Type": "application/json"},
    "body": {
      "token": "<trigger token>",
      "ref": "pact-verification",
      "variables": {
        "PACT_URL": "${pactbroker.pactUrl}",
        "PACT_CONSUMER": "${pactbroker.consumerName}",
        "TARGET_PROVIDER_SHA": "${pactbroker.providerVersionNumber}",
        "TARGET_PROVIDER_BRANCH": "${pactbroker.providerVersionBranch}"
      }
    }
  }
}
```

Здесь `pact-verification` содержит конфигурацию отдельного pipeline. Она запускает задание верификации и не выкатывает provider. SHA запуска самого pipeline относится к управляющему ref. Задание должно получить артефакт провайдера по `TARGET_PROVIDER_SHA` либо отдельно собрать этот коммит, проверить идентификатор полученного билда и запустить его API. Затем оно загружает из Broker ровно `PACT_URL` и публикует результат с фактическим SHA проверенного API и указанной веткой. Для Pact JVM при загрузке через `@PactBroker` настройте `@AllowOverridePactUrl` и передайте `pact.filter.consumers` и `pact.filter.pacturl` в тестовый JVM. [Изменившийся pact](https://docs.pact.io/implementation_guides/jvm/provider/junit#allowing-just-the-changed-pact-specified-in-a-webhook-to-be-verified-406) · [GitLab trigger API](https://docs.gitlab.com/api/pipeline_triggers/#trigger-a-pipeline).

Например, успех c13/p20 оставляет c13/p19 в состоянии `unknown`. Отдельное задание проверяет c13/p19 и публикует результат. После успеха CI повторяет `can-i-deploy` для c13. Когда все требуемые пары подтверждены, CI выкатывает c13 и записывает deployment после успеха.

Два параллельных кандидата могут пройти гейт против старых версий и оказаться несовместимыми между собой. Если это окно нужно исключить, обе команды согласуют общий порядок изменений среды. Для каждого выката удерживают общий для среды механизм сериализации от проверки гейта до успешного деплоя и записи в Broker. Если выкат состоялся, а запись не удалась, восстанавливают запись до допуска следующего выката.

## Q34. Как обрабатывать breaking changes в контрактах?

```text
Сегодня POST /orders принимает тела без currency. Старые клиенты
обновляются постепенно. Провайдер хочет сделать currency обязательным.
Как изменить API, сохранив работу поддерживаемых клиентов в переходный период?
```

**Breaking change** — изменение, ломающее существующих консьюмеров (удалённое поле, изменённый тип, новое обязательное поле в запросе).

### Стратегии

| Стратегия | Когда применять | Pact / SCC |
|-----------|-----------------|------------|
| Expand/Contract | Переход на новую форму запроса без остановки старых клиентов | Проверяйте старый запрос без поля и новый с полем. Провайдер принимает обе формы и применяет прежний default для старой |
| Версионирование endpoint'ов | Явное API-v1/v2 | Разные pact'ы для разных версий |
| Deprecation period | Удаление поля | WIP pacts, мониторинг использования |
| Параллельная выкатка | Runtime-миграция | Feature flags, A/B |

### Пример: добавление нового обязательного поля в запрос

Плохо: провайдер делает поле обязательным → все старые консьюмеры ломаются.

Правильно:
1. Провайдер добавляет поле как **опциональное**, дефолт на сервере.
2. Все консьюмеры поочерёдно обновляют свои pact'ы с новым полем.
3. Все верификации прошли в брокере.
4. Провайдер делает поле обязательным после вывода из эксплуатации всех поддерживаемых клиентов, которые ещё могут его пропускать.

### Expand/Contract pattern

```java
// Consumer 1 — старый, без поля
new PactDslJsonBody()
    .stringType("name", "John")
// → не требует поле email

// Consumer 2 — новый
new PactDslJsonBody()
    .stringType("name", "John")
    .stringType("email", "john@example.com")
// → требует email, но provider уже умеет его возвращать
```

В этом отдельном примере провайдер добавляет поле ответа. Pact допускает его в старом контракте. Сам старый клиент тоже должен допускать дополнительные поля.

### Что показывает Pact Matrix

Если в production работает Consumer v1 и его pact провалил проверку с Provider v2.0, `can-i-deploy --to-environment production` заблокирует выкат провайдера. Матрица покажет несовместимую пару.

## Q35. Что такое bi-directional contract testing?

```text
OpenAPI описывает ответы 200 и 404. Успешный provider report получен
на запросе с 200. Потребитель проверил клиент и опубликовал Pact с 404.
Провайдер не проигрывает Pact. Что сравнивает PactFlow и какого наблюдения
не хватает, чтобы подтвердить поведение API для отсутствующего ресурса?
```

**Bi-directional contract testing** (`BDCT`) — подход, при котором провайдер и консьюмер независимо публикуют свои артефакты, а сервис сравнивает их на совместимость:

- Провайдер публикует `OpenAPI` и результаты самостоятельной проверки API по этой спецификации. [PactFlow BDCT](https://pactflow.io/bi-directional-contract-testing/).
- Консьюмер публикует Pact-файл.
- `PactFlow` сравнивает: «покрывает ли OpenAPI все ожидания из Pact'а?».

### Преимущества

- Провайдер **не обязан** запускать пакт-верификацию (можно проверять соответствие своего API через Schemathesis или другой инструмент).
- Консьюмер **не обязан** договариваться с командой провайдера.
- Для внешнего API можно сравнить Pact с опубликованной спецификацией. Для вывода о реальном поведении укажите источник спецификации и дату или версию, к которой относится последнее наблюдение ответа API.

### Недостатки

- OpenAPI может расходиться с реальностью («документация соврала»).
- Нет гарантии, что провайдер реально возвращает то, что заявляет в OpenAPI.
- Сверяйте охват provider report с нужными случаями. Если OpenAPI описывает `200` и `404`, Pact с ожиданием `404` может пройти сравнение документов, хотя provider report получен тестом только для `200`. Для подтверждения `404` подготовьте отсутствующий ресурс и проверьте фактический ответ соответствующей сборки. Так же проверяют переименование `name` в `fullName`: ожидание `name` из Pact конфликтует со схемой без `name`, а HTTP-тест отдельно показывает, какое поле возвращает реализация. [Проверка OpenAPI в PactFlow](https://support.smartbear.com/pactflow-on-premises/docs/en/user-guide/contract-testing/bi-directional-contract-testing/supported-contracts/openapi-specification/overview.html).

### Когда выбирать

- Провайдер — legacy или внешний (нельзя повлиять на его CI).
- Важна скорость onboarding'а новых консьюмеров.
- Уже есть OpenAPI ([подробнее](../api/openapi-swagger-interview.md)).

## Q36. (!) Когда контрактное тестирование не нужно?

```text
Одна команда атомарно выкатывает два компонента и прогоняет общий
HTTP-тест для фактически выпускаемой пары. Другая выпускает клиент и сервер
независимо, смешанные версии встречаются в production. При таких выкатах
уже ломались поля ответа. Где отдельный набор контрактных тестов полезнее?
```

Контрактное тестирование — **не silver bullet**. Случаи, когда его добавление не окупится:

| Ситуация | Почему не нужно |
|----------|----------------|
| Монолит | Нет сетевых границ, unit + integration достаточно |
| Один consumer у API | Общего интеграционного теста может хватить, если он проверяет реально выпускаемую пару и все сочетания версий, которые встречаются при выкате |
| Команды сидят в одном репозитории | Совместные релизы и интеграционные тесты могут сделать отдельный набор избыточным. Монорепозиторий сам по себе не гарантирует совместимость HTTP |
| Публичный API с тысячами неизвестных consumer'ов | CDC не работает без списка consumer'ов; лучше OpenAPI + schema evolution |
| Очень стабильный API (не меняется годами) | Накладные расходы на внедрение не окупятся |
| Частые UI-изменения | BFF + E2E часто дешевле |
| Синхронизированные релизы провайдера и консьюмеров | Для атомарной замены достаточно проверить новую пару. При постепенном выкате нужны проверки смешанных версий |

### Стоимость внедрения

- Pact Broker нужно хостить и поддерживать.
- Команда должна понимать terminology (provider state, matrix, can-i-deploy).
- CI pipelines усложняются.
- WIP pacts, pending pacts, environments — всё это требует обучения.

**Эмпирическое правило:** польза растёт при независимых релизах и повторяющихся интеграционных регрессиях. Даже одной пары сервисов может быть достаточно. Для совместно выпускаемых компонентов может хватить OpenAPI и интеграционных тестов ([подробнее](integration-testing-interview.md)).

## Q37. (!) Чем контрактное тестирование отличается от integration и E2E-тестов?

```text
Есть три дефекта: сервер удалил читаемое клиентом поле, SQL-запрос упал
на реальном PostgreSQL, пользователь не может оплатить заказ через весь стенд.
Какой вид теста непосредственно проверяет каждый случай?
```

Все три проверяют разное: **contract** — совместимость формата API между двумя сервисами (без поднятия обоих), **integration** — связку сервиса с его инфраструктурой (БД, очередь, конфиги), **E2E** — сквозной бизнес-сценарий через всю систему. Они не заменяют, а дополняют друг друга: contract ловит то, что мок в integration-тесте пропустит, а E2E — то, что не видно ни тому, ни другому.

| Аспект | Contract Test | Integration Test | E2E Test |
|--------|---------------|------------------|----------|
| Что проверяет | Формат API между двумя сервисами | Связку сервиса с его инфраструктурой | User journey через всю систему |
| Сколько сервисов поднимается | 0 (на consumer) / 1 (на provider) | 1 (свой) + mock внешних | Все |
| Стоимость запуска | Зависит от тестов клиента и провайдера | Зависит от состава инфраструктуры | Зависит от объёма стенда и сценария |
| Где запускается | CI каждой команды | CI каждой команды | Общий staging |
| Кто владеет | Команда сервиса | Команда сервиса | Часто общая QA-команда |
| Что ловит | Breaking changes в API | Баги БД/сети/конфигов | Бизнес-сценарии, UI |
| Что НЕ ловит | Баги инфраструктуры, UX | Межсервисные контракты | Сценарии, не вошедшие в сквозной набор |

### Пример: что ловит contract test, а integration — нет

- Consumer ожидает поле `user.email`. Provider случайно переименовал в `user.emailAddress`.
- **Contract test**: падает на CI провайдера.
- **Integration test** (с WireMock): не падает — мок возвращает то, что его попросили.
- **E2E test**: падает через неделю, когда деплой достигает staging.

### Взаимодополняемость

Идеальный стек:
- **Unit** — покрытие логики (90% кода).
- **Integration с Testcontainers** — проверка связок с реальной БД/Kafka ([подробнее](testcontainers-interview.md)).
- **Contract** — безопасность контрактов между сервисами.
- **E2E** — только критические user journey (login, checkout).

Переизбыток любого слоя — дорого. Подробнее про распределение — в [стратегиях тестирования](test-strategies-interview.md).

## Q38. Может ли контрактное тестирование заменить OpenAPI/Schema validation?

```text
Публичный OpenAPI описывает десять операций. Внутренний Billing зависит
только от GET /users/42 и читает id и status. Что даёт схема, что даёт Pact
и какая проверка подтверждает поведение запущенного API?
```

Короткий ответ: **нет, они дополняют друг друга**.

| Аспект | OpenAPI | Pact |
|--------|---------|------|
| Источник | Дизайн API (до кода) | Реальное использование (из кода consumer'а) |
| Что покрывает | Всю схему API | Только используемые endpoints |
| Документация | Отличная | Частичная |
| Проверка совместимости | Нет (без доп. инструментов) | `can-i-deploy` |
| Генерация клиентов | Да (openapi-generator) | Нет |
| Работа с неизвестными consumer'ами | Да | Нет |

### Как комбинировать

- **OpenAPI как источник истины** для дизайна и документации.
- **Pact для безопасности интеграций** внутри организации.
- Оба синхронизируются: контракт Pact должен быть подмножеством OpenAPI ([подробнее про OpenAPI](../api/openapi-swagger-interview.md)).
- PactFlow bi-directional сравнивает ожидания Pact со схемой. Поведение API подтверждают отдельные запросы к конкретной сборке. Если provider report покрывает только успешный ответ, из него нельзя вывести, что реализация соответствует схеме в сценарии ошибки.

### Типичные антипаттерны

- Считать, что OpenAPI == тест. OpenAPI не исполняется сам по себе — нужны инструменты (`Schemathesis`, `Dredd`, `Prism`) или contract tests.
- Считать, что Pact заменяет документацию. Pact покрывает только «горячие» пути, отличные поля остаются недокументированы.

## Q39. Какие типичные ошибки в использовании Pact встречаются на практике?

```text
Provider меняет значение createdAt на каждом запросе. Consumer разбирает
этот timestamp, ожидая точность до секунд и смещение Z или ±HH:MM.
В pact сохранено одно точное значение, а результат проверки p19
не публикуется в Broker. Как исправить обе проблемы?
```

Большинство граблей сводятся к двум корневым причинам: **хрупкий контракт** (фиксируют точные значения и лишние поля вместо типов) и **разорванный CI-процесс** (нет версий, нет `can-i-deploy`, нет публикации результатов — и брокер перестаёт что-либо гарантировать).

### 1. Фиксация значения для динамического поля

```java
// ❌ Плохо — падает на каждом новом timestamp
.stringValue("createdAt", "2024-01-15T10:30:00Z")

// ✅ Контракт на точность до секунд и смещение
.datetime("createdAt", "yyyy-MM-dd'T'HH:mm:ssXXX")
```

Проверка допускает, например, `2024-01-15T12:30:00+02:00` и `2024-01-15T10:30:01Z`. Если реальный клиент использует доли секунды, отразите соответствующую точность в контракте.

### 2. Коммит pact-файлов в Git

Pact-файлы — **генерированный артефакт**. Коммитить их = создавать merge-конфликты. Публикуйте в брокер.

### 3. Отсутствие провайдер-версий

В проекте с Gradle и JUnit 5 передайте параметры CI как системные свойства тестового JVM. Добавьте в существующий `build.gradle` тестового модуля.

```groovy
tasks.named('test', Test) {
    def pactProperties = [
        'pact.verifier.publishResults': 'PACT_VERIFIER_PUBLISHRESULTS',
        'pact.provider.version': 'PACT_PROVIDER_VERSION',
        'pact.provider.branch': 'PACT_PROVIDER_BRANCH'
    ]
    pactProperties.each { property, variable ->
        def value = providers.environmentVariable(variable).orNull
        if (value != null) {
            systemProperty property, value
        }
    }
}
```

В задании CI запустите настроенную задачу.

```bash
PACT_VERIFIER_PUBLISHRESULTS=true \
PACT_PROVIDER_VERSION="$CI_COMMIT_SHA" \
PACT_PROVIDER_BRANCH="$CI_COMMIT_BRANCH" \
./gradlew test
```

Для публикации задайте версию проверенной сборки провайдера. Имена переменных в верхнем регистре в этом примере принадлежат настройке CI. Gradle явно переводит их в имена свойств Pact JVM. Задача `pactVerify` принадлежит Pact Gradle Plugin и использует его конфигурацию провайдеров. [JUnit 5 verifier](https://docs.pact.io/implementation_guides/jvm/provider/junit5#important-note-jvm-system-properties-needs-to-be-set-on-the-test-jvm-if-your-build-is-running-with-gradle-or-maven) · [Gradle plugin](https://docs.pact.io/implementation_guides/jvm/provider/gradle).

### 4. Игнор `can-i-deploy`

Публикация контракта и результата верификации даёт обратную связь уже на пилоте. Когда матрица заполнена для активных версий в целевой среде и проверены сценарии гейта, сделайте `can-i-deploy` блокирующим шагом перед выкатом.

### 5. Неатомарные provider states

```java
// ❌ Слишком общий, плохо изолирован
@State("the system has data")
void seedSystem() { /* много инсертов */ }

// ✅ Атомарный
@State("user 42 exists with status ACTIVE")
void user42Active() { userRepo.save(new User(42L, "ACTIVE", ...)); }
```

### 6. Тест на провайдере прогоняет only-latest pact

Выбирайте контракты и с основной ветки, и для действующих версий клиентов. В Pact JVM 4.6.11 это можно задать через `mainBranch()` и `deployedOrReleased()`.

### 7. Забыли cleanup после state

При `@SpringBootTest(webEnvironment = RANDOM_PORT)` HTTP-обработчик работает в другом потоке и своей транзакции. Для подготовки можно вызвать `TransactionTemplate.executeWithoutResult` перед запросом и зафиксировать вставку. После проверки из обработчика `@State` с `action = StateChangeAction.TEARDOWN` вызовите отдельный `TransactionTemplate` для удаления и тоже зафиксируйте его. В таком тесте не держите внешнюю тестовую транзакцию. Откат транзакции тестового потока не очищает записи, зафиксированные сервером. [Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html).

### 8. Подмена проверяемого поведения в provider-тесте

Verifier должен вызвать реальный обработчик и увидеть ответ его сериализатора. В MockMvc сценарии можно управлять ответом внешнего клиента или репозитория, если важное для контракта поведение остаётся внутри проверяемого пути. Если контракт зависит от работы конкретной БД, включите её в тест, например через Testcontainers.

### 9. Чрезмерно детальный контракт

Включение **всех** полей ответа провайдера в pact — делает контракт хрупким. Фиксируйте только то, что консьюмер реально читает.

## Q40. Как внедрить контрактное тестирование в команду с нуля?

```text
Три команды впервые внедряют Pact. У них нет Broker, записи окружений
и автоматической provider verification. Нельзя останавливать текущие
релизы неизвестными результатами. Как пройти путь от пилота до блокирующей проверки?
```

Внедряют поэтапно, а не сразу на всё: сначала **одна пара сервисов** как пилот, затем стабилизация брокера и CI, и только потом массовый rollout. На пилоте CI показывает результат `can-i-deploy` и предупреждает о проблемах, продолжая выкат. Режим warn-only задаётся политикой задания CI. Команда Broker по-прежнему возвращает результат проверки.

### Этап 1: Pilot (1-2 недели)

- Выберите **одну** пару consumer-provider (не самую критичную, но важную).
- Поднимите Pact Broker для пилота.
- Напишите 1-2 consumer-теста + provider verification.
- Настройте публикацию pact-файлов и результатов проверки в Broker.
- Создайте целевое окружение. Внесите фактические deployments или поддерживаемые releases, затем сопоставьте записанные версии с теми, которые действительно работают.

### Этап 2: Broker stabilization (1-2 недели)

- Автоматизируйте публикацию результатов и запись успешных выкатов в CI.
- Запустите `can-i-deploy --to-environment <среда>` в наблюдаемом режиме. Проверьте по отчёту, что гейт рассматривает нужные пары и показывает ожидаемые результаты для несовместимости и отсутствия проверки.
- Настройте webhook для недостающих проверок развёрнутых версий. [Can I Deploy](https://docs.pact.io/pact_broker/can_i_deploy).

### Этап 3: Rollout (1-2 месяца)

- Постепенно добавляйте остальные пары.
- Научите команды provider states и matchers.
- Добавьте lint: запрет `stringValue` для динамических полей.
- Включите блокирующий гейт после того, как пилот подтвердил актуальность записей среды и предсказуемый результат для совместимой, несовместимой и ещё не проверенной пары.

### Этап 4: Maturity

- WIP и pending pacts для новых взаимодействий.
- Мониторинг health-а брокера (количество failing pacts, stale pacts).
- Consumer Version Selectors с `deployedOrReleased`.
- Метрики: процент интеграций, покрытых CDC.

### Частые грабли при внедрении

- Команда провайдера не видит пользы: «нам это навязывают». Решение — показать, что `can-i-deploy` сокращает число regression-инцидентов.
- Pact файлы ошибочно руками правят. Решение — code review + lint.
- Если Broker недоступен, блокирующая проверка не подтверждает совместимость. Для штатного процесса предусмотрите повтор и восстановление Broker.

## Q41. (!) Какие best practices для контрактного тестирования?

```text
Статус ACTIVE меняет поведение клиента; traceId только записывается
в лог и ожидается в формате UUID. Команды выпускаются независимо.
Какие свойства закрепить в контракте и какие шаги CI обеспечат обратную связь?
```

Практики группируются вокруг трёх осей: **устойчивый контракт** (matchers по типу, только используемые поля), **рабочий CI-процесс** (брокер, `can-i-deploy`, публикация результатов, версии по git SHA) и **владение** (каждая команда отвечает за свой pact). Ниже — конкретный чек-лист.

1. **Pact описывает контракт, а не тест**. Не используйте pact-тесты как полноценную функциональную проверку — это дешёвая проверка формата. Бизнес-логику тестируйте обычными тестами.
2. Проверяйте точное значение, когда от него зависит поведение клиента. В этой задаче это `ACTIVE`. Для `traceId` задайте UUID matcher. Фиксированный UUID в моке остаётся образцом, а verifier принимает другие UUID того же формата.
3. **Используйте Pact Broker, не Git**. Pact-файлы — генерируемый артефакт.
4. Начните с публикации и верификации договоров. Включите блокирующий `can-i-deploy` после учёта активных версий целевой среды и проверки результатов на пилоте, как в Q40.
5. **Публикуйте результаты верификации**. Без этого матрица пустая.
6. **Provider states — атомарные**. Один state = одна детерминированная подготовка.
7. Проверяйте реальный обработчик и его сериализацию. Используйте реальную БД там, где её поведение влияет на контракт.
8. Включайте действующие версии клиентов в выборку проверок, например через `deployedOrReleased()`.
9. **Environments вместо tags** — для новых проектов.
10. Включайте WIP и pending, если провайдеру нужно видеть новые ожидания без блокировки своей ветки.
11. **Webhooks от брокера в provider CI** — закрывают feedback loop.
12. **Версионируйте по git SHA**, не по semantic version. SHA уникален и точен.
13. **Мониторьте stale pacts** — pact'ы от удалённых консьюмеров нужно чистить.
14. **Документируйте процесс в README каждого сервиса**. Команды должны знать, как запустить локально.
15. **Каждая команда владеет своим pact'ом**. Не консолидируйте в одну «pact-команду» — это убивает ownership.

## Q42. Как тестировать версионирование API через контракты?

```text
В production клиент c12 использует /v1/users/42, а c13 уже ходит на
/v2/users/42. Обе версии клиента поддерживаются. Как представить
обе версии API в контрактах и какие сведения нужны до удаления v1?
```

Для каждой поддерживаемой версии API описывают собственный набор interactions. Способ различения версий (URL, заголовок) определяет, что именно фиксировать в контракте: путь `/v2/...` или заголовок `Accept`. Верификатор провайдера проверяет взаимодействия из выбранных pact-файлов. Broker хранит результаты. Они помогают решить, когда удалить старый API, если учтены все поддерживаемые клиенты.

### URL-versioning

```java
// Consumer v1
builder.given("user 42 exists")
    .uponReceiving("GET /v1/users/42")
    .path("/v1/users/42")
    ...

// Consumer v2
builder.given("user 42 exists")
    .uponReceiving("GET /v2/users/42")
    .path("/v2/users/42")
    ...
```

Контракты для разных версий живут **параллельно**. Pact Broker хранит оба. Верификатор проверяет их, если выбраны соответствующие версии клиентов.

### Header-versioning

У обеих версий путь `/users/42`. В Pact JVM 4.6.11 два взаимодействия фиксируют различия запроса и ответа:

```java
builder.given("user 42 exists")
    .uponReceiving("GET /users/42 v1")
    .method("GET").path("/users/42")
    .headers(Map.of("Accept", "application/vnd.example.v1+json"))
    .willRespondWith().status(200)
    .headers(Map.of("Content-Type", "application/vnd.example.v1+json"))
    .body(new PactDslJsonBody().stringType("name", "John"))
    .given("user 42 exists")
    .uponReceiving("GET /users/42 v2")
    .method("GET").path("/users/42")
    .headers(Map.of("Accept", "application/vnd.example.v2+json"))
    .willRespondWith().status(200)
    .headers(Map.of("Content-Type", "application/vnd.example.v2+json"))
    .body(new PactDslJsonBody().stringType("fullName", "John Doe"))
    .toPact();
```

Если контроллер игнорирует `Accept` и всегда возвращает ответ v1, проверка v1 пройдёт, а v2 упадёт на media type и отсутствующем `fullName`. Сам заголовок запроса задаёт вход. Различить поведение версий позволяют ожидания к ответу. [Сопоставление заголовков и JSON](https://docs.pact.io/implementation_guides/jvm/matching).

### Deprecation через pact

1. Добавьте WIP pact для новой версии API.
2. Провайдер реализует обе версии.
3. Консьюмер переключается на v2, публикует новый pact.
4. Команда проверяет, что в production нет развёрнутых или ещё поддерживаемых клиентов с v1. Для клиентов вне Broker учитывает телеметрию и сроки поддержки.
5. Проверяет релиз без v1 против контрактов поддерживаемых версий. Исторические pact-файлы можно сохранить.

### Интеграция с semver

- Breaking change в API → major-bump провайдера (`2.0.0`).
- Non-breaking (добавили поле) → minor (`1.1.0`).
- Pact Matrix покажет, какие major-версии консьюмеров всё ещё в prod.

Подробнее о паттернах версионирования API — в [REST-интервью](../api/http-rest-interview.md) и [OpenAPI-интервью](../api/openapi-swagger-interview.md).

---

## See also

- [Integration Testing](integration-testing-interview.md) — интеграционные тесты против реальной инфраструктуры, дополняют контрактные
- [Стратегии тестирования](test-strategies-interview.md) — место Contract Testing в тестовой пирамиде и test trophy
- [Testcontainers](testcontainers-interview.md) — реальные контейнеры для provider-верификации с настоящей БД
- [Unit Testing](unit-testing-interview.md) — базовый слой пирамиды, дополняется контрактными тестами
- [Test Automation](test-automation-interview.md) — CI/CD интеграция контрактных тестов
- [Mockito](mockito-interview.md) — мокирование на consumer-side внутри тестов бизнес-логики
- [REST API](../api/http-rest-interview.md) — HTTP-контракты, версионирование API, сжатие breaking changes
- [OpenAPI / Swagger](../api/openapi-swagger-interview.md) — schema-first подход, альтернатива и дополнение к Pact
- [Микросервисы](../architecture/microservices-interview.md) — контекст, в котором контрактное тестирование критично
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — интеграция `@SpringBootTest` c Pact JVM и Spring Cloud Contract

- [Integration Testing](integration-testing-interview.md)
- [Load Testing](load-testing-interview.md)
- [Mockito](mockito-interview.md)
- [Mutation Testing](mutation-testing-interview.md)
- [Property-based Testing](property-based-testing-interview.md)
- [Шпаргалка: Контрактное тестирование (Contract Testi](../../testing/integration-testing/contract-testing/contract-testing.md) — теория
