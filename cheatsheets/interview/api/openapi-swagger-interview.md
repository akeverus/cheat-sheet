---
title: "Вопросы на собеседовании: OpenAPI / Swagger"
description: "Вопросы и ответы по OpenAPI Specification и Swagger для Java-разработчика: структура документа, springdoc-openapi, аннотации, contract-first vs code-first, генерация клиентов, OAuth2, линтинг."
tags:
  - interview
  - api
  - openapi-swagger-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "OpenAPI / Swagger"
  - "OpenAPI interview"
  - "Swagger interview"
prerequisites:
  - "[[openapi-swagger]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `OpenAPI` / `Swagger`

Практичные вопросы и ответы по `OpenAPI Specification` и экосистеме `Swagger` для Java-разработчика: структура документа, `springdoc-openapi`, аннотации, `contract-first` vs `code-first`, генерация клиентов, `OAuth2`, контрактное тестирование, обратная совместимость.

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и структура**
- [Q1. Что такое OpenAPI Specification (OAS)?](#q1)
- [Q2. Версии OAS: 2.0 vs 3.0 vs 3.1 — ключевые отличия](#q2)
- [Q3. Swagger vs OpenAPI — в чём разница терминологии?](#q3)
- [Q4. Структура OpenAPI-документа: верхнеуровневые секции](#q4)
- [Q5. Секция paths: как описывается эндпоинт?](#q5)
- [Q6. Секция components: для чего используется?](#q6)

**Swagger UI и springdoc**
- [Q7. Что такое Swagger UI и как он работает?](#q7)
- [Q8. springdoc-openapi: зависимость и автоконфигурация](#q8)
- [Q9. Как подключить springdoc-openapi к Spring Boot проекту?](#q9)

**Аннотации springdoc**
- [Q10. Аннотация @Operation: назначение и параметры](#q10)
- [Q11. Аннотации @Parameter и @Schema](#q11)
- [Q12. Аннотация @ApiResponse и @ApiResponses](#q12)
- [Q13. Аннотации @Tag и @Tags для группировки](#q13)
- [Q14. @SecurityScheme и @SecurityRequirement](#q14)
- [Q15. springdoc + Spring Security: как настроить доступ к документации?](#q15)

**Contract-first vs code-first**
- [Q16. Contract-first подход: определение и преимущества](#q16)
- [Q17. Code-first подход: определение и компромиссы](#q17)
- [Q18. Contract-first vs Code-first: когда что выбирать?](#q18)

**openapi-generator**
- [Q19. openapi-generator: что это и как использовать?](#q19)
- [Q20. Генерация серверных стабов через openapi-generator](#q20)
- [Q35. API-first workflow: практический пайплайн с openapi-generator](#q35)
- [Q36. Delegate pattern в openapi-generator: когда применять](#q36)
- [Q37. Кастомизация Mustache-шаблонов openapi-generator](#q37)

**Продвинутая конфигурация springdoc**
- [Q21. springdoc с Spring WebFlux / реактивным API](#q21)
- [Q22. Кастомизация springdoc: OpenApiCustomizer](#q22)
- [Q23. GroupedOpenApi: разбивка документации на группы](#q23)
- [Q24. Валидация входящих запросов по схеме: @Valid и @Validated](#q24)
- [Q40. @Hidden и скрытие операций из документации](#q40)

**Проектирование спецификаций**
- [Q25. Spectral: линтинг OpenAPI-спецификаций](#q25)
- [Q26. Версионирование API: /v1/ vs заголовки](#q26)
- [Q27. discriminator и полиморфизм: oneOf / anyOf / allOf](#q27)
- [Q28. $ref: переиспользование компонентов спецификации](#q28)
- [Q34. Callbacks vs Webhooks в OpenAPI 3.1](#q34)
- [Q39. Множественные примеры: examples vs example, переиспользуемые примеры](#q39)
- [Q41. Пагинация в OpenAPI: query параметры, cursor, Link header](#q41)
- [Q42. multipart/form-data и загрузка файлов в OpenAPI](#q42)

**CI/CD и контрактное тестирование**
- [Q29. OpenAPI в CI/CD: generate-and-compare, contract testing](#q29)
- [Q30. Contract testing с Pact: как соотносится с OpenAPI?](#q30)
- [Q38. Backward compatibility: openapi-diff и oasdiff в CI](#q38)

**Ошибки и безопасность**
- [Q31. Документирование ошибок: ProblemDetail (RFC 7807)](#q31)
- [Q32. OAuth2 и Bearer token в Swagger UI](#q32)

**Практика**
- [Q33. Лучшие практики написания OpenAPI-спецификаций](#q33)

---

<a id="q1"></a>

## Q1. Что такое OpenAPI Specification (OAS)?

```text
Команды Java и TypeScript согласовали HTTP-методы, пути, тела, коды ответов и
аутентификацию. Им нужен один машиночитаемый контракт для документации, SDK
и проверок. Какую роль в этой цепочке выполняет OAS?
```

**OpenAPI Specification (OAS)** – это стандарт формального описания HTTP API в машиночитаемом формате (`YAML` или `JSON`). Описание может состоять из входного документа и связанных по `$ref` файлов. Оно задаёт опубликованный контракт API: эндпоинты, параметры запросов, тела запросов и ответов, схемы данных, коды ошибок, механизмы аутентификации.

Главная идея — описать API не текстом для человека, а структурой, которую может прочитать машина. Из этого вытекают все остальные свойства:

- **Независимость от языка** — описание отделено от реализации, поэтому один и тот же контракт обслуживает сервер на Java и клиента на TypeScript.
- **Инструментальная экосистема** — раз формат машиночитаем, по нему автоматически генерируют клиентов, серверные стабы и документацию (Swagger UI), а не пишут их руками.
- **Контракт** — спецификация становится единым соглашением между командами frontend и backend: обе стороны работают против неё, а не против чужого кода.
- **Валидация** — запросы и ответы можно автоматически проверять на соответствие спецификации (в тестах, на gateway, в CI).

Формат развивает консорциум **OpenAPI Initiative (OAI)** под эгидой Linux Foundation — поэтому это открытый отраслевой стандарт, а не продукт одного вендора.

---

<a id="q2"></a>

## Q2. Версии OAS: 2.0 vs 3.0 vs 3.1 — ключевые отличия

```text
Контракт Swagger 2.0 содержит body, definitions и один host. При миграции нужны
два адреса сервера, обязательное поле note со значением строка или JSON null
и исходящее событие без привязки к операции. Сравните OAS 3.0.4 и 3.1.2.
```

| Аспект | OAS 2.0 (Swagger) | OAS 3.0.x | OAS 3.1.x |
|--------|-------------------|-----------|-----------|
| Тело запроса | `body`/`formData` параметры | `requestBody` объект | `requestBody` объект |
| Компоненты | `definitions`, `parameters` | `components` | `components` |
| Примеры | ограничены | `examples` объект | `examples` объект |
| Webhooks | нет | нет | `webhooks` секция |
| JSON Schema | собственный вариант схем | собственный вариант схем | совместимость с draft 2020-12 |
| Multiple servers | нет (`host`, `basePath`) | `servers` массив | `servers` массив |
| Nullable | `x-nullable` (расширение) | `nullable: true` | `type: ["string", "null"]` |
| Links | нет | `links` объект | `links` объект |

Главные смысловые сдвиги между поколениями:

- **2.0 → 3.0** — тело запроса вынесли в отдельный `requestBody` (раньше оно мешалось среди параметров), несколько серверов стало можно описать массивом `servers` вместо одиночных `host`/`basePath`, а переиспользуемые объекты собрали под единый `components`.
- **3.0 → 3.1** — спецификацию привели к **совместимости с JSON Schema draft 2020-12**. До этого OAS использовал лишь подмножество JSON Schema, из-за чего схемы из других инструментов не подходили один-в-один. Заодно `nullable: true` заменили на честный `type: ["string", "null"]` и добавили секцию `webhooks`.

Наличие поля `note` задаётся через `required: [note]` в объекте. Допустимость `null` задаётся схемой самого поля. В 3.0 `nullable` требует явно указанного `type` в том же Schema Object. В 3.1 Schema Object по умолчанию использует диалект OpenAPI на основе JSON Schema 2020-12. Поддержку его возможностей проверяют отдельно для каждого инструмента.

Это сравнение поколений 2.0/3.0/3.1. Также опубликована OAS 3.2; версию, которую выдаёт `springdoc-openapi`, и поддержку нужных полей инструментами проверяют в конфигурации конкретного проекта.

---

<a id="q3"></a>

## Q3. Swagger vs OpenAPI — в чём разница терминологии?

```text
Команда хранит YAML с полем openapi: 3.1.2, открывает его в Swagger UI
и помнит старые документы со swagger: "2.0". Что здесь имя формата,
историческое название и имя инструмента?
```

OpenAPI Specification (OAS) определяет формат описания HTTP API. Swagger UI читает это описание. Поле `openapi: 3.1.2` называет точную версию спецификации. Набор возможностей определяет пара `3.1`. Исправления в третьей позиции уточняют текст спецификации в пределах этой линии.

Как так вышло. Исторически **Swagger** — это проект компании SmartBear, включавший три части:
1. **Swagger Specification** — формат описания API (версии 1.x, 2.0)
2. **Swagger UI** — визуализация и тестирование API
3. **Swagger Codegen** — генератор клиентов

В 2015 году SmartBear передал спецификацию в создаваемую **OpenAPI Initiative**. Историческая версия 2.0 также опубликована OAI как OpenAPI Specification 2.0. В документах 2.0 используется поле `swagger`, а в 3.x используется `openapi`. [Объявление OAI](https://openapis.org/announcement/2015/11/05/new-collaborative-project-to-extend-swagger-specification-for-building-connected-applications-and-services/). А вот инструменты остались под брендом Swagger. Отсюда и водораздел:

- **OpenAPI** = спецификация, в версиях 3.x используется поле `openapi`.
- **Swagger** = инструменты (UI, Codegen, Editor) и старое имя самого формата (версии 1.x–2.0).

Поэтому говорить «Swagger-спецификация» про OAS 3.x формально некорректно (это уже OpenAPI), хотя в обиходе так делают повсеместно.

---

<a id="q4"></a>

## Q4. Структура OpenAPI-документа: верхнеуровневые секции

```text
Даны три независимых документа. Помимо указанных полей других секций нет.
В каждом info содержит строковые title и version. Какие документы допустимы?
I. openapi: 3.0.4, info, components: {}
II. openapi: 3.1.2, info, components: {}
III. openapi: 3.1.2, info
Объясните, как версию документа отличить от версии формата.
```

```yaml
openapi: "3.1.2"
info:
  title: "My API"
  version: "1.0.0"
  contact:
    name: "Team"
    email: "team@example.com"
servers:
  - url: "https://api.example.com/v1"
paths:
  /users:
    get:
      tags: [Users]
      responses:
        "200":
          description: "Список пользователей"
          content:
            application/json:
              schema:
                type: array
                items: { $ref: "#/components/schemas/User" }
components:
  schemas:
    User:
      type: object
      properties:
        id: { type: integer }
  securitySchemes:
    BearerAuth:
      type: http
      scheme: bearer
tags:
  - name: Users
security:
  - BearerAuth: []
webhooks:
  newOrder:
    post:
      security: []
      responses:
        "204": { description: "Событие принято" }
```

В условиях подходит II. В OAS 3.1 обязательны `openapi`, `info` и хотя бы одно из `paths`, `components` или `webhooks`. `paths` может быть пустым. В OAS 3.0 поле `paths` обязательно. `openapi` указывает версию формата, а `info.version` версию документа. [OpenAPI Object в 3.1.2](https://spec.openapis.org/oas/v3.1.2.html#openapi-object) · [OpenAPI Object в 3.0.4](https://spec.openapis.org/oas/v3.0.4.html#openapi-object).

---

<a id="q5"></a>

## Q5. Секция paths: как описывается эндпоинт?

```text
OAS 3.1.2. GET /users/{id} принимает целый id из пути и список ролей из query.
Для roles задано style=form, explode=true, вход ["USER", "ADMIN"].
Где описать оба параметра и ответы 200/404? Как выглядит query-строка?
```

`paths` — сердце спецификации: здесь перечислены все URL-шаблоны, а внутри каждого — операции по HTTP-методам (`get`, `post`, …). Один эндпоинт = путь + метод + его параметры, тело и возможные ответы.

```yaml
paths:
  /users/{id}:
    get:
      summary: "Получить пользователя"
      operationId: "getUserById"      # уникальный ID операции
      tags:
        - "Users"
      parameters:
        - name: id
          in: path                    # path | query | header | cookie
          required: true
          schema:
            type: integer
        - name: roles
          in: query
          style: form
          explode: true
          schema:
            type: array
            items: { type: string }
      responses:
        "200":
          description: "Успешный ответ"
          content:
            application/json:
              schema:
                $ref: "#/components/schemas/User"
        "404":
          $ref: "#/components/responses/NotFound"
```

Разбор по полям:
- `parameters` — каждый параметр привязан к месту: `in: path` (часть URL), `query`, `header` или `cookie`. Для path-параметров `required: true` обязателен.
- `responses` — карта по кодам ответа; тело описывается через `content` → media type → `schema`. Часть ответов вынесена в `components` и подключена через `$ref` (`404`), чтобы не дублировать.
- `operationId` – уникальный идентификатор операции. Важен для генерации клиентов: часто служит основой имени метода (`getUserById(...)`), которое генератор может адаптировать к языку.

Для `id=42` получится `/users/42?roles=USER&roles=ADMIN`. При `explode: false` тот же массив в формате `form` передаётся как `roles=USER,ADMIN`. [OAS 3.1.2, Parameter Object](https://spec.openapis.org/oas/v3.1.2.html#parameter-object).

---

<a id="q6"></a>

## Q6. Секция components: для чего используется?

```text
OAS 3.1.2. Для GET /users/{id} и GET /orders/{id} нужны один и тот же
обязательный path-параметр id и одинаковое описание 404. Операции независимы.
Где определить общие объекты и как подключить их к обеим операциям?
```

`components` – это «библиотека» переиспользуемых объектов спецификации. Объекты влияют на описание при подключении из других частей документа. Схемы, параметры и ответы обычно подключают через `$ref`, а схему безопасности указывают по имени в `security`. Смысл – убрать дублирование: одну схему `User` или ответ `NotFound` определяют один раз, а используют во множестве операций.

```yaml
components:
  schemas:           # модели данных
    User:
      type: object
      properties:
        id: { type: integer }
        name: { type: string }
  parameters:        # общие параметры
    IdParam:
      name: id
      in: path
      required: true
      schema: { type: integer }
    PageParam:
      name: page
      in: query
      schema: { type: integer, default: 0 }
  responses:         # стандартные ответы
    NotFound:
      description: "Ресурс не найден"
  requestBodies: {}
  headers: {}
  securitySchemes: {}
  links: {}
  callbacks: {}      # callbacks операций
  examples: {}
  pathItems: {}      # переиспользуемые Path Item в OAS 3.1
```

В обеих операциях можно включить `{ $ref: "#/components/parameters/IdParam" }` элементом массива `parameters`, а `{ $ref: "#/components/responses/NotFound" }` значением `responses."404"`.

---

<a id="q7"></a>

## Q7. Что такое Swagger UI и как он работает?

```text
Swagger UI открыт на https://docs.example.com. Документ OAS 3.1.2 загружен.
Для GET /users выбран единственный сервер из корневого servers,
https://api.example.com. У пути и операции своего servers нет.
Прокси, перехватчиков и других подмен URL нет. Пользователь выполняет
запрос через Try it out. Откуда и куда он пойдёт? При каком условии
браузер разрешит странице прочитать ответ?

```

**Swagger UI** — это веб-приложение (статичная страница на JS), которое превращает «сырой» OpenAPI-документ в интерактивную страницу с живыми кнопками. Спецификацию в JSON неудобно читать человеку — Swagger UI делает её наглядной и сразу пригодной для ручного тестирования.

Что он даёт:
- отображает все эндпоинты с описаниями, параметрами и схемами ответов;
- позволяет выполнять реальные HTTP-запросы прямо из браузера (кнопка **Try it out**);
- поддерживает аутентификацию (Bearer token, OAuth2, Basic Auth) — токен можно ввести один раз и отправлять запросы от своего имени.

Как это работает под капотом:
1. Swagger UI **сам не знает** про ваше API — он подгружает спецификацию (JSON/YAML) по HTTP. В `springdoc-openapi` это `/v3/api-docs`.
2. Парсит документ и динамически строит интерактивный UI из его содержимого.
3. Запросы из UI идут **напрямую к вашему API** из браузера (не через прокси Swagger UI). Поэтому для cross-origin сценариев важны CORS-настройки.

Для `GET /users` браузер обращается к `https://api.example.com/users`. Хост отличается от `docs.example.com`. Чтобы скрипт получил ответ, API должен допустить origin страницы через CORS. Для простого GET отсутствие разрешения может помешать чтению уже полученного ответа. Если требуется предварительный запрос OPTIONS, его отказ остановит основной запрос.

Сначала проверьте `servers` операции, затем пути, затем корня. Например, собственный `servers` у GET с адресом `https://docs.example.com` сделал бы вызов одноисточниковым даже при прежнем корне. [OAS 3.1.2, Operation Object](https://spec.openapis.org/oas/v3.1.2.html#operation-object).

Пути по умолчанию в `springdoc-openapi`:
- Документация: `GET /v3/api-docs`
- UI: `GET /swagger-ui.html` → редиректит на `/swagger-ui/index.html`

Настройка пути:
```yaml
springdoc:
  api-docs:
    path: /api-docs
  swagger-ui:
    path: /swagger-ui.html
```

---

<a id="q8"></a>

## Q8. springdoc-openapi: зависимость и автоконфигурация

```text
Spring Boot 3.4.x, приложение на Spring MVC с аннотированными контроллерами,
springdoc 2.7.0. Нужны JSON с описанием API и Swagger UI, отдельного OAS-файла нет.
Какой стартер выбрать и из каких данных строится описание?
```

**springdoc-openapi** – библиотека, которая автоматически генерирует OpenAPI 3.x документацию из кода Spring Boot-приложения (подход code-first). Стартер с суффиксом `-ui` подключает Swagger UI и публикацию документа. Стартер с суффиксом `-api` подходит, если нужен только документ.

В примерах используются Spring Boot `3.4.x` и springdoc `2.7.0`. Для явного выбора OAS 3.1 укажите `springdoc.api-docs.version=openapi_3_1`. Для других веток Boot используйте матрицу совместимости. [Springdoc v2](https://springdoc.org/v2/) · [Свойства springdoc](https://springdoc.org/v2/properties.html).

Зависимости для MVC:
```xml
<!-- Maven -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.7.0</version>
</dependency>
```

```gradle
// Gradle
implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.7.0'
```

Для WebFlux:
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webflux-ui</artifactId>
    <version>2.7.0</version>
</dependency>
```

Почему не нужен дополнительный код: springdoc при построении документа учитывает `@RestController`, `@RequestMapping`, `@GetMapping` и т.п., читает типы параметров и возвращаемых значений (DTO) и строит спецификацию по ним. Аннотации (`@Operation`, `@Schema` и др.) нужны только чтобы **обогатить** документацию описаниями и примерами – для базовой работоспособности они не обязательны.

---

<a id="q9"></a>

## Q9. Как подключить springdoc-openapi к Spring Boot проекту?

```text
Spring Boot 3.4.x, MVC, springdoc 2.7.0. UI-стартер уже подключён, используются
пути по умолчанию, ограничений доступа нет. Нужно задать заголовок и контакты
и включить в документ только /api/**. Где задаются эти две настройки?
```

Минимум — одна зависимость: после неё документация и Swagger UI уже работают. Остальное (бин `OpenAPI`, настройки в `application.yml`) — это тонкая настройка под себя.

1. Добавить зависимость (см. Q8) — это единственный обязательный шаг.
2. Опционально — описать метаданные API (title, версия, контакты) через бин `OpenAPI`. Так заголовок страницы и описание будут осмысленными, а не дефолтными:

```java
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("My API")
                .version("1.0.0")
                .description("Описание API")
                .contact(new Contact()
                    .name("Team")
                    .email("team@example.com")))
            .externalDocs(new ExternalDocumentation()
                .description("Wiki")
                .url("https://wiki.example.com"));
    }
}
```

3. Опционально — тонкая настройка через `application.yml`. Полезно ограничить область сканирования (`packages-to-scan`/`paths-to-match`), чтобы в документацию не попадало лишнее, и убрать actuator-эндпоинты:
```yaml
springdoc:
  swagger-ui:
    enabled: true
    try-it-out-enabled: true
    operations-sorter: alpha
  api-docs:
    enabled: true
    version: openapi_3_1
  show-actuator: false
  packages-to-scan: com.example.api
  paths-to-match: /api/**
```

---

<a id="q10"></a>

## Q10. Аннотация @Operation: назначение и параметры

```text
В springdoc 2.7.0 метод GET /users/{id} уже описан по типам и mapping.
Нужно добавить краткое описание, стабильный operationId и тег Users,
сохранив путь и HTTP-метод. Что для этого меняют?
```

`@Operation` навешивают на метод контроллера, чтобы описать одну HTTP-операцию (метод + путь) человеческим языком: что она делает, как называется в codegen, в какую группу попадает. Без неё springdoc возьмёт лишь имя метода и типы — `@Operation` добавляет смысл поверх этого.

```java
@Operation(
    summary = "Получить пользователя по ID",
    description = "Возвращает полные данные пользователя. Требует роль USER.",
    operationId = "getUserById",
    tags = {"Users"},
    deprecated = false,
    responses = {
        @ApiResponse(responseCode = "200", description = "Успешно"),
        @ApiResponse(responseCode = "404", description = "Не найден")
    }
)
@GetMapping("/users/{id}")
public UserDto getUser(@PathVariable Long id) { ... }
```

Ключевые параметры:
- `summary` – краткое описание. Лимит длины может вводить команда через линтер
- `description` — подробное описание (Markdown поддерживается)
- `operationId` — уникальный идентификатор (важен для codegen)
- `tags` — группировка операций
- `hidden = true` — скрыть операцию из документации

---

<a id="q11"></a>

## Q11. Аннотации @Parameter и @Schema

```text
Spring MVC и springdoc 2.7.0. GET /users принимает query-параметр page,
возвращает UserDto с email и получает пользователя из контекста безопасности.
Как описать page, уточнить формат email и исключить служебный аргумент?
```

Это две разные «зоны ответственности»: `@Parameter` описывает **входной параметр операции** (query/path/header), а `@Schema` — **поле модели данных** (DTO) или ограничения типа. Грубо: `@Parameter` — про сигнатуру эндпоинта, `@Schema` — про структуру JSON.

`@Parameter` описывает параметр запроса:

```java
@GetMapping("/users")
public Page<UserDto> getUsers(
    @Parameter(
        description = "Номер страницы (0-based)",
        example = "0",
        required = false,
        schema = @Schema(minimum = "0")
    )
    @RequestParam(defaultValue = "0") int page,

    @Parameter(hidden = true)  // скрыть из документации
    @AuthenticationPrincipal UserDetails user
) { ... }
```

`@Schema` описывает модель данных:

```java
@Schema(description = "Данные пользователя")
public class UserDto {

    @Schema(description = "Идентификатор пользователя", example = "42")
    private Long id;

    @Schema(description = "Email адрес", format = "email", maxLength = 255)
    private String email;

    @Schema(description = "Роль", allowableValues = {"USER", "ADMIN"})
    private String role;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Instant createdAt;
}
```

---

<a id="q12"></a>

## Q12. Аннотация @ApiResponse и @ApiResponses

```text
Spring MVC и springdoc 2.7.0. POST /users динамически возвращает 201 с UserDto
и Location, 400 с Problem Details или 409 без тела. Как описать все три исхода
и от чего зависит фактический статус ответа?
```

`@ApiResponse` описывает один возможный исход операции – конкретный HTTP-код вместе с телом, схемой и заголовками. `@ApiResponses` – это просто контейнер для нескольких `@ApiResponse`, потому что у операции исходов обычно несколько (`201`, `400`, `409`). Главная польза – задокументировать **ошибочные** ответы, а не только happy path: `ResponseEntity<UserDto>` указывает тип тела. Статус, выбираемый внутри метода, из этого типа не выводится. Фактический ответ задаёт контроллер или обработчик ошибки.

`@ApiResponse` описывает возможный HTTP-ответ:

```java
@Operation(summary = "Создать пользователя")
@ApiResponses({
    @ApiResponse(
        responseCode = "201",
        description = "Пользователь создан",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = UserDto.class),
            examples = @ExampleObject(
                name = "example",
                value = "{\"id\":1,\"email\":\"user@example.com\"}"
            )
        ),
        headers = @Header(
            name = "Location",
            description = "URL созданного ресурса",
            required = true,
            schema = @Schema(type = "string")
        )
    ),
    @ApiResponse(responseCode = "400", description = "Невалидные данные",
        content = @Content(mediaType = "application/problem+json",
            schema = @Schema(implementation = ProblemDetail.class))),
    @ApiResponse(responseCode = "409", description = "Email уже занят",
        content = @Content)
})
@PostMapping("/users")
public ResponseEntity<UserDto> createUser(@RequestBody @Valid CreateUserRequest req) { ... }
```

В `/v3/api-docs` у ответа `201` в `headers.Location` должны быть `required: true` и `schema.type: string`. У ответа `409` нет поля `content`. Наличие `Location` в фактическом ответе `201` проверяют HTTP-вызовом.

Для переиспользования ответов используют аннотацию на уровне класса или `@ControllerAdvice`.

---

<a id="q13"></a>

## Q13. Аннотации @Tag и @Tags для группировки

```text
В одном OpenAPI-документе GET /users должен отображаться в разделе Users,
а DELETE /users/{id} в разделах Users и Admin. Дополнительные JSON-документы
не нужны. Как задать группировку и метаданные разделов в springdoc 2.7.0?
```

`@Tag` объединяет операции в логические разделы Swagger UI (например, «Users», «Orders») — это визуальная группировка внутри одной спецификации, не путать с `GroupedOpenApi`, который делит документацию на отдельные документы (см. Q23). Обычно `@Tag` вешают на контроллер, и все его методы попадают в одну группу.

`@Tag` группирует операции в Swagger UI:

```java
// На уровне контроллера
@Tag(name = "Users", description = "Операции с пользователями")
@RestController
@RequestMapping("/api/users")
public class UserController { ... }

// Вариант разметки операции в контроллере
@Tag(name = "Admin", description = "Административные операции")
@Operation(tags = {"Users", "Admin"})
@DeleteMapping("/{id}")
public void deleteUser(@PathVariable Long id) { ... }
```

`@Tags` позволяет объявить несколько `@Tag`. Для проверки итоговой группировки смотрите массив `tags` у операции в опубликованном документе.

Глобальные теги в бине `OpenAPI` удобны для общего описания групп и их порядка в спецификации. Порядок в Swagger UI зависит также от настроек интерфейса, в частности `tagsSorter`.

```java
@Bean
public OpenAPI customOpenAPI() {
    return new OpenAPI()
        .addTagsItem(new Tag().name("Users").description("Управление пользователями"))
        .addTagsItem(new Tag().name("Orders").description("Управление заказами"));
}
```

---

<a id="q14"></a>

## Q14. @SecurityScheme и @SecurityRequirement

```text
OAS 3.1.2 и springdoc 2.7.0. /users/me требует JWT в Authorization,
а /health открыта. В документе уже объявлена HTTP-схема BearerAuth, глобального
security нет. Что требуется в описании операции и что обязано проверить приложение?
```

Документирование безопасности – это два шага: сначала **объявить** способ аутентификации, потом **применить** его. `@SecurityScheme` объявляет схему (как именно клиент аутентифицируется: Bearer JWT, OAuth2, Basic), а `@SecurityRequirement` указывает, что конкретная операция (или всё API) требует эту схему. Схему подключают на уровне операции или всего API. Добавление токена зависит от действующего `security` для операции и от настроек Swagger UI.

Шаг 1 — объявление схемы на уровне приложения:

```java
@Configuration
@SecurityScheme(
    name = "BearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT",
    description = "JWT токен в заголовке Authorization"
)
@SecurityScheme(
    name = "OAuth2",
    type = SecuritySchemeType.OAUTH2,
    flows = @OAuthFlows(
        authorizationCode = @OAuthFlow(
            authorizationUrl = "https://auth.example.com/oauth/authorize",
            tokenUrl = "https://auth.example.com/oauth/token",
            scopes = {
                @OAuthScope(name = "read", description = "Чтение данных"),
                @OAuthScope(name = "write", description = "Запись данных")
            }
        )
    )
)
public class OpenApiSecurityConfig { ... }
```

Шаг 2 — применение схемы к конкретной операции (по `name` из объявления):
```java
@SecurityRequirement(name = "BearerAuth")
@GetMapping("/users/me")
public UserDto getCurrentUser() { ... }
```

Либо глобально — для всех операций сразу (удобно, если защищено почти всё; публичные эндпоинты потом помечают пустым `security: []`):
```java
new OpenAPI().security(List.of(new SecurityRequirement().addList("BearerAuth")));
```

Массив `security` перечисляет альтернативы. Несколько имён в одном объекте требования означают, что нужны все перечисленные схемы. Пустой массив на операции снимает глобальное требование в описании. [OAS 3.1.2, Security Requirement Object](https://spec.openapis.org/oas/v3.1.2.html#security-requirement-object).

**Важно:** обе аннотации влияют только на документацию. Реальную защиту обеспечивает Spring Security — `@SecurityScheme` лишь описывает, как клиенту авторизоваться.

---

<a id="q15"></a>

## Q15. springdoc + Spring Security: как настроить доступ к документации?

```text
Внутренний профиль Spring MVC, springdoc 2.7.0, пути по умолчанию и одна цепочка
Spring Security. UI, assets и JSON должны открываться сотрудникам в закрытой
среде без входа в приложение, прикладные API требуют аутентификации.
Какие маршруты учесть, включая запрос конфигурации Swagger UI?
```

Суть проблемы: когда в проекте включён Spring Security, `anyRequest().authenticated()` закрывает в том числе служебные пути Swagger, и вместо документации вы получаете 401/редирект на логин. Решение — явно открыть пути документации в цепочке фильтров.

В учебном профиле уже настроены HTTPS и проверка учётных данных пользователей. Цепочка сохраняет HTTP Basic для прикладных запросов. Правило `authenticated()` требует подтверждённую личность, а `httpBasic` подключает обработку заголовка Basic. Включите в разрешённые пути ресурсы UI и `/v3/api-docs/swagger-config`. В примере дополнительно разрешён YAML.

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
            // Открыть документацию
            .requestMatchers(
                "/v3/api-docs",
                "/v3/api-docs/**",
                "/v3/api-docs.yaml",
                "/swagger-ui/**",
                "/swagger-ui.html"
            ).permitAll()
            .anyRequest().authenticated()
        ).httpBasic(org.springframework.security.config.Customizer.withDefaults());
        return http.build();
    }
}
```

Если документация предназначена только для внутренней среды, в рабочем профиле можно отключить и публикацию схемы, и UI.
```yaml
# application-prod.yml
springdoc:
  api-docs:
    enabled: false
  swagger-ui:
    enabled: false
```

Для ограниченной аудитории примените действующую аутентификацию и проверку полномочий к UI, его ресурсам, `/v3/api-docs/swagger-config`, JSON и YAML. При переопределении путей сверяйте фактические запросы UI и выбранную цепочку фильтров. [Свойства springdoc v2](https://springdoc.org/v2/properties.html).

---

<a id="q16"></a>

## Q16. Contract-first подход: определение и преимущества

```text
Три команды согласуют новый HTTP API до реализации. Клиент на TypeScript
должен начать работу до готовности сервера на Java. Как организовать работу
с контрактом и что проверять после генерации интерфейсов?
```

В этом API-first процессе сначала пишут OpenAPI-спецификацию (`openapi.yaml`) как первичный артефакт, и уже из неё генерируют код. Спецификация служит первичным артефактом для согласования изменений, генерации и проверки.

Процесс:
1. Команды согласуют `openapi.yaml` (ревьюят его как обычный код в PR).
2. Из спецификации генерируют серверные интерфейсы (`openapi-generator-maven-plugin`).
3. Эти интерфейсы реализуют в контроллерах.
4. Для потребителей генерируют клиентские SDK из той же спецификации.

Почему это выгодно:
- **Параллельная разработка** — как только контракт согласован, frontend и backend работают одновременно: фронт мокает по спецификации, не дожидаясь готового бэкенда.
- **Единый источник правды** — API определяет спецификация, а не текущее состояние кода; меньше расхождений между «как задумано» и «как реализовано».
- **Стабильный контракт** — изменить API нельзя случайно: нужно осознанно поправить спецификацию, что заметно в ревью.
- **Лучшее проектирование** — API сначала продумывают, а не позволяют ему стихийно «вырасти» из реализации.
- **Валидация** зависит от генератора и приложения. Генерируемые аннотации полезны при включённой проверке на сервере. Сериализацию, статусы и ошибки проверяют отдельными тестами.

---

<a id="q17"></a>

## Q17. Code-first подход: определение и компромиссы

```text
В Spring MVC команды меняют контроллеры и DTO, а описание springdoc получают
на тестовом экземпляре. Отдельный YAML вручную не ведут. Какой это подход
и какой риск остаётся при смене сериализации DTO?
```

**Code-first** — обратный подход: первичен код контроллеров, а спецификация генерируется из него автоматически (`springdoc-openapi`). Спецификация здесь — производная от кода, а не наоборот.

Плюсы:
- **Скорость старта** — не нужно заранее писать YAML, начинаешь сразу с контроллеров.
- **Меньше ручной синхронизации** — спецификация выводится из кода и аннотаций; её точность всё равно нужно проверять.
- **Меньше дублирования** — одна кодовая база, один источник правды; нет отдельного артефакта, который можно забыть обновить.

Минусы (по сути это зеркало плюсов contract-first):
- **Дизайн диктует реализация** — каким получился код, таким будет и API; неудачные технические решения протекают в контракт.
- **Поздний контракт** — без предварительного согласования потребитель получает стабильное описание лишь после реализации. Параллельная работа возможна, если заранее согласовать черновой контракт.
- **Хрупкий контракт** — изменение кода мгновенно меняет контракт, иногда ломая клиентов незаметно.
- **Качество документации зависит от дисциплины** — забыл аннотацию `@Schema`/`@ApiResponse` — описание неполное.

**Сценарий применения:** code-first хорош для небольших команд и внутренних API, где скорость важнее строгости контракта. Для публичных API с внешними потребителями предпочтительнее contract-first.

---

<a id="q18"></a>

## Q18. Contract-first vs Code-first: когда что выбирать?

```text
Публичное API проектируют до кода: внешние потребители работают параллельно,
формат меняют через ревью. Внутренний прототип разрабатывает одна команда,
и он меняется каждый день. Как выбрать источник контракта в каждом случае?
```

Эмпирическое правило одной фразой: чем больше **внешних** потребителей и чем критичнее стабильность контракта — тем сильнее перевешивает contract-first; чем меньше команда и важнее скорость — тем уместнее code-first.

| Критерий | Contract-first | Code-first |
|----------|----------------|------------|
| Публичный API | предпочтительно | рискованно |
| Внутренний API | да | да |
| Параллельная разработка (FE+BE) | да | возможна при раннем согласовании |
| Быстрый прототип / MVP | медленнее | да |
| Много потребителей API | да | с оговорками |
| Размер команды < 3 | overhead | да |
| Микросервисы | да | оба применимы |

Гибридный подход: начать с code-first → зафиксировать спецификацию → перейти на contract-first для стабильного API.

---

<a id="q19"></a>

## Q19. openapi-generator: что это и как использовать?

```text
OpenAPI Generator 7.10.0. Дан согласованный openapi.yaml. Нужен Java SDK
с RestTemplate. Сборка должна воспроизводить генерацию при изменениях API.
Какие параметры передать генератору и какой результат он создаст?

```

**openapi-generator** — инструмент, который по OpenAPI-спецификации генерирует код: клиентские SDK, серверные стабы, модели данных. Это рабочая лошадка contract-first подхода (см. Q16): спецификация на входе, готовый код на выходе. Поддерживает 50+ языков и фреймворков, что и делает контракт по-настоящему language-agnostic.

Установка и использование CLI:
```bash
# После установки CLI-обёртки закрепить версию генератора
openapi-generator-cli version-manager set 7.10.0

# Генерация Java-клиента
openapi-generator-cli generate \
  -i openapi.yaml \
  -g java \
  -o ./client \
  --library resttemplate \
  --api-package com.example.client.api \
  --model-package com.example.client.model
```

Доступные генераторы (`-g`):
- Клиенты: `java`, `kotlin`, `typescript-axios`, `python`, `go`
- Серверы: `spring`, `kotlin-spring`, `nodejs-express-server`

Для той же генерации через Maven положите этот же `openapi.yaml` в `src/main/resources`. Плагин запишет клиент в каталог сборки. Для серверных интерфейсов в Q20 используется другой генератор.
```xml
<plugin>
    <groupId>org.openapitools</groupId>
    <artifactId>openapi-generator-maven-plugin</artifactId>
    <version>7.10.0</version>
    <executions>
        <execution>
            <goals><goal>generate</goal></goals>
            <configuration>
                <inputSpec>${project.basedir}/src/main/resources/openapi.yaml</inputSpec>
                <generatorName>java</generatorName>
                <library>resttemplate</library>
                <output>${project.build.directory}/client</output>
                <apiPackage>com.example.client.api</apiPackage>
                <modelPackage>com.example.client.model</modelPackage>

            </configuration>
        </execution>
    </executions>
</plugin>
```

---

<a id="q20"></a>

## Q20. Генерация серверных стабов через openapi-generator

```text
OpenAPI Generator 7.10.0, генератор spring, цель Spring Boot 3.
Нужны API-интерфейсы и модели, контроллер пишет команда. После правки контракта
меняются Java-сигнатура и ожидаемый HTTP-статус. Какие проверки выявят
несовместимость ручного контроллера с новым интерфейсом и расхождение
фактического HTTP-статуса с новым контрактом?
```

Ключевая идея серверной генерации: в режиме `interfaceOnly=true` генератор `spring` создаёт **интерфейсы** (с готовыми аннотациями `@RequestMapping` и сигнатурами методов из `operationId`), которые вы реализуете своим кодом. Так контракт (интерфейс) генерируется, а бизнес-логика остаётся вашей и не перезатирается.

Генератор `spring` создаёт интерфейсы под реализацию:

```bash
openapi-generator-cli generate \
  -i openapi.yaml \
  -g spring \
  -o ./server \
  --api-package com.example.api \
  --model-package com.example.model \
  --additional-properties interfaceOnly=true,useSpringBoot3=true,useTags=true
```

`interfaceOnly=true` исключает генерируемый контроллер. API-интерфейсы и модели остаются. `useSpringBoot3=true` выбирает Jakarta-вариант импортов. `skipDefaultInterface=true` позволяет требовать явной реализации методов, для которых иначе создавались бы дефолтные реализации. [OpenAPI Generator 7.10.0, spring](https://github.com/OpenAPITools/openapi-generator/blob/v7.10.0/docs/generators/spring.md).

Реализация:
```java
@RestController
public class UsersApiController implements UsersApi {

    @Override
    public ResponseEntity<UserDto> getUserById(Long id) {
        // своя реализация
        return ResponseEntity.ok(userService.findById(id));
    }
}
```

В этом и главное преимущество: при изменении спецификации интерфейс перегенерируется, и **компилятор укажет** на несовместимые Java-сигнатуры реализации. Реальные HTTP-статусы, сериализацию и ошибки проверяют контрактными тестами. Diff сгенерированного кода показывает изменения сигнатур и объявленных статусов. Чтобы проверить ручной контроллер, нужны результаты компиляции и HTTP-вызова.

---

<a id="q21"></a>

## Q21. springdoc с Spring WebFlux / реактивным API

```text
Spring Boot 3.4.x, приложение на WebFlux, springdoc 2.7.0.
Аннотированный GET /me возвращает Mono<UserDto> в JSON. GET /events передаёт
SSE (text/event-stream), в data каждого события JSON одного UserDto.
GET /users/{id} задан через RouterFunction. Обработчик читает id как long
из ServerRequest и при успехе возвращает 200 с одним UserDto в JSON.
Какой стартер нужен и как описать эти три ответа и вход маршрута?

```

springdoc поддерживает реактивный стек, но через **отдельный стартер** (`-webflux-ui` вместо `-webmvc-ui`) — это первое, что нужно поменять при переходе на WebFlux. Дальше работа аннотированных контроллеров почти не отличается от MVC; реактивные обёртки springdoc «разворачивает» сам.

Зависимость для реактивных приложений:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webflux-ui</artifactId>
    <version>2.7.0</version>
</dependency>
```

Реактивные типы springdoc разворачивает в их «полезную нагрузку» — в схему попадает `T`, а не обёртка:
- `Mono<T>` обычно описывается схемой тела `T`.
- `Flux<T>` с обычным JSON-ответом может описываться массивом. Для потоковой передачи явно задайте media type и проверьте итоговую схему.
- Для SSE явно объявите `produces = MediaType.TEXT_EVENT_STREAM_VALUE` и опишите полезную нагрузку событий. Реактивная обёртка сама по себе не закрепляет формат HTTP-ответа.

**Подводный камень:** автоматика работает для аннотированных `@RestController`. Для Router Functions можно добавить `@RouterOperation`/`@RouterOperations` или документировать маршруты через DSL springdoc. Для аннотации укажите данные, однозначно связывающие её с маршрутом, и `operationId`. [Springdoc v2, функциональные эндпоинты](https://springdoc.org/v2/).

```java
@RouterOperation(
    path = "/users/{id}",
    method = RequestMethod.GET,
    operation = @Operation(
        operationId = "getUser", tags = "Users",
        parameters = @Parameter(name = "id", in = ParameterIn.PATH,
            required = true, schema = @Schema(type = "integer", format = "int64")),
        responses = @ApiResponse(responseCode = "200", description = "Пользователь",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = UserDto.class)))
    )
)

@Bean
public RouterFunction<ServerResponse> routes(UserHandler handler) {
    return route()
        .GET("/users/{id}", handler::getUser)
        .build();
}
```

В `UserHandler.getUser` вызов `Long.parseLong(request.pathVariable("id"))` читает значение при обработке запроса. Аннотация выше даёт генератору метаданные для аргумента SDK. Проверьте в документе имя `id`, `in: path`, `required: true` и тип `integer/int64`.

Для отдельного метода контроллера укажем формат потока и опишем содержимое поля `data`. Здесь `events.users()` возвращает `Flux<UserDto>`.

```java
@GetMapping(value = "/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
@ApiResponse(responseCode = "200", description = "SSE. В data каждого события один UserDto в JSON",
    content = @Content(mediaType = "text/event-stream",
        schema = @Schema(type = "string", example = "data: {\"id\":7}\n\n")))
public Flux<ServerSentEvent<UserDto>> streamUsers() {
    return events.users().map(user -> ServerSentEvent.builder(user).build());
}
```

В этом примере у `UserDto` одно поле `id`. Схема строки показывает текст потока на проводе. Пустая строка завершает событие. Клиент SSE извлекает `data` и разбирает JSON отдельного пользователя. Проверьте границу двух событий в потоке и обычный JSON-объект у `/me`.

---

<a id="q22"></a>

## Q22. Кастомизация springdoc: OpenApiCustomizer

```text
springdoc 2.7.0 формирует основной документ и две группы. В каждый документ
нужно добавить необязательный X-Request-ID. Все параметры в примере объявлены
на уровне операций напрямую. У операций с таким заголовком нужно сохранить его.
Как выбрать область хука и когда он меняет объект OpenAPI?
```

`OpenApiCustomizer` – это хук, который springdoc вызывает **после** того, как построил спецификацию из аннотаций, давая вам код-доступ к готовому объекту `OpenAPI`. Нужен, когда что-то невозможно или неудобно выразить аннотациями: добавить общий заголовок ко всем операциям, отсортировать теги, дописать поля массово. Бин `OpenApiCustomizer` применяется к основному документу. Для отдельной группы передайте хук через `addOpenApiCustomizer`. Для основного документа и всех групп используйте бин `GlobalOpenApiCustomizer`. [Springdoc v2](https://springdoc.org/v2/).

Сценарий применения — программная правка готового объекта `OpenAPI`:

```java
@Bean
public GlobalOpenApiCustomizer requestIdCustomizer() {
    return openApi -> {
        if (openApi.getPaths() == null) return;
        openApi.getPaths().values().forEach(pathItem ->
            pathItem.readOperations().stream()
                .filter(op -> op.getParameters() == null || op.getParameters().stream()
                    .noneMatch(p -> "header".equals(p.getIn())
                        && "X-Request-ID".equalsIgnoreCase(p.getName())))
                .forEach(operation ->
                operation.addParametersItem(
                    new Parameter()
                        .name("X-Request-ID")
                        .in("header")
                        .required(false)
                        .schema(new StringSchema())
                        .description("Идентификатор запроса для трейсинга")
                )
            )
        );
    };
}

@Bean
public OpenApiCustomizer sortTagsCustomizer() {
    return openApi -> {
        // Сортировать теги
        if (openApi.getTags() != null) {
            openApi.getTags().sort(Comparator.comparing(Tag::getName));
        }
    };
}
```

---

<a id="q23"></a>

## Q23. GroupedOpenApi: разбивка документации на группы

```text
springdoc 2.7.0. /api/public/** и /api/admin/** нужны в двух отдельных
OpenAPI-документах с разными URL. UI должен уметь переключать документы.
Как разделить наборы операций и какую роль здесь играют теги?
```

`GroupedOpenApi` делит одно приложение на **несколько независимых OpenAPI-документов**, каждый со своим URL и своим набором путей. В отличие от `@Tag` (который лишь группирует операции внутри одного документа, см. Q13), здесь это физически разные спецификации — типичные кейсы: разделить public/admin API, версии v1/v2 (см. Q26), внутреннее и внешнее.

В springdoc 2.7.0 вызов `GroupedOpenApi.builder().group("public").build()` без других настроек завершится `IllegalStateException` ещё при создании бина. Если добавить только допустимый кастомизатор, бин можно создать, но имя `public` по-прежнему не отбирает операции с таким тегом. В примере ниже набор путей задаёт `pathsToMatch`.

Пример — публичный и админский разделы:

```java
@Configuration
public class OpenApiGroupConfig {

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
            .group("public")
            .displayName("Public API")
            .pathsToMatch("/api/public/**")
            .build();
    }

    @Bean
    public GroupedOpenApi adminApi() {
        return GroupedOpenApi.builder()
            .group("admin")
            .displayName("Admin API")
            .pathsToMatch("/api/admin/**")
            .addOpenApiCustomizer(openApi ->
                openApi.info(new Info().title("Admin API").version("1.0"))
            )
            .build();
    }
}
```

В Swagger UI появится выпадающий список групп. Каждая группа доступна по своему URL: `/v3/api-docs/public`, `/v3/api-docs/admin`.

Для этих бинов springdoc формирует список групп. При явной конфигурации источников UI можно также перечислить URL в `application.yml`:
```yaml
springdoc:
  swagger-ui:
    urls:
      - name: Public API
        url: /v3/api-docs/public
      - name: Admin API
        url: /v3/api-docs/admin
```

---

<a id="q24"></a>

## Q24. Валидация входящих запросов по схеме: @Valid и @Validated

```text
Spring MVC, Boot 3.4.x, springdoc 2.7.0, Hibernate Validator 8,
стандартная обработка ошибок, без BindingResult и собственных обработчиков.
Для POST /users схема JSON Schema 2020-12 задаёт minLength: 2 для name.
Клиент прислал корректный JSON с name="A", остальные поля валидны.
Как включить проверку этого значения на сервере и когда ожидается 400?

```

В Spring MVC проверка тела запускается через Bean Validation. Описание ограничения в OpenAPI полезно клиентам и инструментам. Условия фактической проверки задают отдельно.

Bean Validation в связке с OpenAPI-аннотациями:

```java
public class CreateUserRequest {

    @NotBlank
    @Size(min = 2, max = 100)
    @Schema(description = "Имя пользователя", minLength = 2, maxLength = 100)
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @NotNull
    @Email
    @Schema(description = "Email", format = "email")
    private String email;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    @Min(18) @Max(120)
    @Schema(description = "Возраст", minimum = "18", maximum = "120")
    private Integer age;

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}

@PostMapping("/users")
public ResponseEntity<UserDto> createUser(
    @RequestBody @Valid CreateUserRequest request
) { ... }
```

Зависимость Bean Validation в Spring Boot 3:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

`@Size(min = 2)` и `@Valid @RequestBody` отклонят имя `"A"` при активной Bean Validation. По умолчанию ошибка валидации тела даёт HTTP 400. `@Schema(minLength = 2)` только описывает ограничение. `@Validated` позволяет выбрать группы Bean Validation. Поддерживаемые аннотации springdoc и Swagger Core отражают в схеме, но выбранные группы и прикладные проверки нужно сверять с опубликованным контрактом.

**Граница проверки.** Для `"A"` обе меры длины дают 1. У символа U+1F600 за пределами BMP две кодовые единицы UTF-16. Hibernate Validator 8 использует `CharSequence.length()`, поэтому такой символ проходит `@Size(min = 2, max = 100)`. JSON Schema считает одну кодовую точку и отклоняет строку.

```java
String name = new String(Character.toChars(0x1F600));
int units = name.length();
int points = name.codePointCount(0, units);
```

Для точного соответствия схеме замените `@Size` ограничением Bean Validation с проверкой `2 <= points && points <= 100` для непустого значения. Обязательность и запрет пробельных имён проверяйте отдельно. В тесте сравните один такой символ, два и 100. Последний случай выявляет ошибку верхней границы, если оставить прежний `@Size`.

---

<a id="q25"></a>

## Q25. Spectral: линтинг OpenAPI-спецификаций

```text
В PR меняют OAS 3.1.2. Политика требует summary для HTTP-операции в paths.
У Path Item есть общая секция parameters, у get нет summary. Что должен
проверить линтер и какое нарушение должно остановить CI?
```

**Spectral** — линтер OpenAPI/AsyncAPI от Stoplight: то же, что ESLint для кода, только для спецификации. Он проверяет документ по правилам (встроенным и своим) и помогает держать единый стиль во всех API: у каждой операции есть `summary`, нет «забытых» полей, соблюдены гайдлайны компании. Главное применение — гейт в CI, чтобы плохая спецификация не доезжала до мерджа.

Установка и запуск:
```bash
npm install -g @stoplight/spectral-cli

# Линтинг файла
spectral lint openapi.yaml

# С кастомным набором правил
spectral lint openapi.yaml --ruleset .spectral.yml
```

Пример правил в `.spectral.yml`. Алиас `#OperationObject` выбирает операции из `paths`, включая `get`, и пропускает общие `parameters`. Отсутствующий у `get` `summary` даёт ошибку. [Правила Spectral OAS](https://github.com/stoplightio/spectral/blob/develop/packages/rulesets/src/oas/index.ts).
```yaml
extends: ["spectral:oas"]  # встроенные правила OAS

rules:
  operation-summary:
    description: "Каждая операция должна иметь summary"
    severity: error
    given: "#OperationObject"
    then:
      field: summary
      function: truthy

  no-x-internal:
    description: "Не использовать x-internal в публичном API"
    severity: warn
    given: "$..x-internal"
    then:
      function: undefined
```

Интеграция в CI:
```yaml
# GitHub Actions
- name: Lint OpenAPI
  run: spectral lint openapi.yaml --fail-severity=error
```

---

<a id="q26"></a>

## Q26. Версионирование API: /v1/ vs заголовки

```text
Два GET /api/users имеют один URL, но разные ответы на Accept-Version: v1
и Accept-Version: v2. Общий HTTP-кэш может переиспользовать ответы.
Как различить представления в кэше и что изменится при переносе версии в путь?
```

Версионирование позволяет поддерживать старых клиентов при несовместимых изменениях API. Версию передают в пути, query-параметре, заголовке или media type. Выбор влияет на маршрутизацию, документацию и ключи кэша; универсального обязательного способа нет.

**1. URI Path:**
```
GET /api/v1/users
GET /api/v2/users
```
- Версия явно видна в URL и логах; разные пути удобно маршрутизировать и различать в кэше
- `springdoc` поддерживает через `GroupedOpenApi` с `pathsToMatch("/api/v1/**")`

**2. Заголовок запроса:**
```
GET /api/users
Accept-Version: v2
```
- URL не меняется; обработчик и кэш должны учитывать заголовок версии
- В OpenAPI: параметр с `in: header` для собственного заголовка `Accept-Version`.

**3. Content Negotiation (Media Type):**
```
Accept: application/vnd.example.v2+json
```
- Версия задаётся в типе представления; клиент и кэш должны учитывать `Accept`
- Представления в OAS описывают ключами media type в `content` ответа. `Accept` как параметр `in: header` будет проигнорирован по OAS. В Spring MVC условия на media type задают через `produces`.

**4. Query Parameter:**
```
GET /api/users?version=2
```
- Версия видна в URL и входит в ключ обычного HTTP-кэша; параметр нужно учитывать в маршрутизации и ссылках

**Выбор:** для каждого API сравните удобство клиентов, маршрутизацию, документацию и поведение кэша. Для кэшируемого ответа, зависящего от заголовка версии, задайте соответствующий `Vary: Accept-Version` или `Vary: Accept`, чтобы HTTP-кэш различал варианты; проверьте поддержку на всём пути запроса. OpenAPI описывает контракт, но не реализует маршрутизацию и настройку кэша.

Документирование в `springdoc`:
```java
@Bean
public GroupedOpenApi v1Api() {
    return GroupedOpenApi.builder()
        .group("v1").pathsToMatch("/api/v1/**").build();
}

@Bean
public GroupedOpenApi v2Api() {
    return GroupedOpenApi.builder()
        .group("v2").pathsToMatch("/api/v2/**").build();
}
```

---

<a id="q27"></a>

## Q27. discriminator и полиморфизм: oneOf / anyOf / allOf

```text
OAS 3.1.2. Две объектные схемы A и B требуют соответственно поля a и b
типа integer. Дополнительные поля разрешены. Объект {"kind":"A","a":1,"b":2} проверяют
через allOf, anyOf и oneOf из A и B. При oneOf задан discriminator по kind с mapping A → схема A.
Рассматривайте результат проверки схем, а не выбор Java-класса.
```

В OpenAPI нет ключевого слова «наследование» — полиморфизм собирают из трёх композиторов схем. Запомнить их проще через аналогию с логикой: `allOf` = И (объект удовлетворяет всем схемам; генераторы могут представить это как наследование), `oneOf` = исключающее ИЛИ (ровно одна схема), `anyOf` = ИЛИ (одна или несколько).

**`allOf`** — композиция ограничений (объект должен удовлетворять базе и дополнительной схеме):
```yaml
schemas:
  Animal:
    type: object
    properties:
      name: { type: string }
  Dog:
    allOf:
      - $ref: "#/components/schemas/Animal"
      - type: object
        properties:
          breed: { type: string }
```

**`oneOf`** — ровно одна из схем:
```yaml
schemas:
  Payment:
    oneOf:
      - $ref: "#/components/schemas/CardPayment"
      - $ref: "#/components/schemas/CashPayment"
    discriminator:
      propertyName: type        # поле-дискриминатор
      mapping:
        card: "#/components/schemas/CardPayment"
        cash: "#/components/schemas/CashPayment"
```

**`anyOf`** — объект подходит под одну или несколько схем (валиден, если совпала хотя бы одна).

В сценарии объект удовлетворяет обеим схемам. `allOf` и `anyOf` его принимают, `oneOf` отклоняет. `discriminator` помогает выбрать ожидаемый подтип при десериализации. Он не меняет результат проверки схем. Чтобы ветки `Payment` были взаимоисключающими, добавьте в обе `required: [type]` и разные `const` для `type` в OAS 3.1. Java-наследование и конкретное поведение десериализации зависят от генератора и Jackson. [OAS 3.1.2, Discriminator Object](https://spec.openapis.org/oas/v3.1.2.html#discriminator-object).

В Java/springdoc:
```java
@JsonTypeInfo(use = Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = CardPayment.class, name = "card"),
    @JsonSubTypes.Type(value = CashPayment.class, name = "cash")
})
@Schema(oneOf = {CardPayment.class, CashPayment.class},
    discriminatorProperty = "type")
public abstract class Payment { ... }
```

---

<a id="q28"></a>

## Q28. $ref: переиспользование компонентов спецификации

```text
OAS 3.1.2. Для всех схем действует диалект OAS 3.1 по умолчанию.
Нет jsonSchemaDialect и переопределений через $schema. В schema ответа
$ref указывает на строку с minLength: 3. Рядом с $ref стоит maxLength: 5.
Других ограничений нет. Проверьте строку "abcdef". Отдельно в Reference
Object ответа рядом с $ref задано content для замены тела. Каков результат
в каждом из двух случаев?

```

`$ref` указывает на переиспользуемое описание по URI. Сначала определите место ссылки. Для ссылки внутри схемы важен диалект JSON Schema, для ссылки на Response Object действуют правила Reference Object из OAS.

Пример — ссылки на параметр и схему:

```yaml
paths:
  /users/{id}:
    get:
      parameters:
        - $ref: "#/components/parameters/IdParam"     # локальная ссылка
      responses:
        "200":
          description: "Пользователь"
          content:
            application/json:
              schema:
                $ref: "#/components/schemas/User"
        "404":
          $ref: "#/components/responses/NotFound"

  /orders/{id}:
    get:
      parameters:
        - $ref: "#/components/parameters/IdParam"     # повторное использование
      responses:
        "200": { description: "Заказ" }
        "404": { $ref: "#/components/responses/NotFound" }
```

В диалекте OAS 3.1 по умолчанию соседнее `maxLength` действует вместе с ограничениями схемы по `$ref`. Строка длиной 3–5 проходит при отсутствии других ограничений. В Reference Object ответа соседнее `content` игнорируется. В OAS 3.1 для Reference Object предусмотрены `summary` и `description`, где эти поля применимы к цели. У Reference Object в 3.0.4 дополнительные поля игнорируются. Относительная ссылка разрешается относительно базового URI. В схемах OAS 3.1 `$id` может задать новую базу. [OAS 3.1.2, Reference Object](https://spec.openapis.org/oas/v3.1.2.html#reference-object) · [OAS 3.0.4, Reference Object](https://spec.openapis.org/oas/v3.0.4.html#reference-object).

У `"abcdef"` шесть кодовых точек. Строка проходит минимум 3 и нарушает максимум 5. Для сравнения, при явном выборе поддерживаемого draft-07 соседнее ограничение у `$ref` игнорировалось бы и строка прошла бы проверку. Эта смена диалекта никак не меняет правила Reference Object ответа. [Диалекты OAS](https://spec.openapis.org/oas/v3.1.2.html#specifying-schema-dialects) и [draft-07, раздел 8.3](https://json-schema.org/draft-07/draft-handrews-json-schema-01#rfc.section.8.3).

Для рекурсивной модели дерева `children.items` может ссылаться на ту же схему узла. Проверьте, что целевой генератор сохраняет ссылку на тип и завершает генерацию на примере узла с листом.

Типы ссылок:
- **Локальная** (`#/components/...`) — внутри документа
- **Файловая** (`./schemas/user.yaml#/User`) указывает на внешний документ относительно базового URI
- **URL** (`https://example.com/schemas/user.yaml`) — удалённый ресурс

Разбивка на файлы для больших спецификаций:
```
api/
  openapi.yaml          # главный файл
  paths/
    users.yaml
    orders.yaml
  schemas/
    user.yaml
    order.yaml
```

---

<a id="q29"></a>

## Q29. OpenAPI в CI/CD: generate-and-compare, contract testing

```text
В CI есть три риска: спецификация из текущего приложения отличается от эталона,
новая публичная версия ломает клиентов и реальный ответ нарушает контракт.
Какая проверка обнаружит каждый риск и что отдельно проверяет Spectral?
```

Цель этих практик одна — **не дать контракту измениться незаметно**. Спецификацию встраивают в пайплайн как полноценный артефакт с гейтами: проверяют, что код не разошёлся с эталоном, что изменения не ломают клиентов и что стиль соблюдён.

**1. Generate-and-compare** — ловит расхождение кода и зафиксированной спецификации. Генерируем спецификацию из текущего кода и сравниваем с эталоном в репозитории; если разошлись — кто-то поменял API, не обновив контракт:
```bash
# Генерация текущей спецификации
curl --fail --silent --show-error http://localhost:8080/v3/api-docs -o current.json

# Сравнение с зафиксированной версией
jq -S . expected-openapi.json > expected.sorted.json
jq -S . current.json > current.sorted.json
diff -u expected.sorted.json current.sorted.json
# Если есть отличия — сборка падает
```

Сортировка ключей устраняет различия порядка полей объекта. Порядок массивов сохраняется. Если документ содержит нестабильные значения окружения, нормализуйте их по согласованной политике.

**2. Backward compatibility check с `openapi-diff`:**
```bash
docker run --rm \
  -v $(pwd):/specs openapitools/openapi-diff \
  /specs/old-openapi.yaml /specs/new-openapi.yaml \
  --fail-on-incompatible
```

**3. Lint в PR:**
```yaml
# GitHub Actions
- name: Lint OpenAPI spec
  run: spectral lint openapi.yaml --fail-severity=warn
```

**4. Генерация клиентов при изменении спецификации:**
```yaml
- name: Generate client
  if: steps.diff.outputs.changed == 'true'
  run: openapi-generator-cli generate -i openapi.yaml -g java -o target/client
```

Эти гейты проверяют документы и артефакты. Отдельный тест отправляет HTTP-запрос приложению и проверяет статус, media type и тело. Например, при обещанном `201` фактический `200` обнаружится тестом поведения, даже если документы совпали.

---

<a id="q30"></a>

## Q30. Contract testing с Pact: как соотносится с OpenAPI?

```text
Спецификация описывает GET /users/{id} и DELETE /users/{id}. Pact потребителя
записал только GET /users/1 с ответом 200. Верификация Pact прошла.
Что она подтверждает и какой контракт DELETE можно из этого вывести?
```

**Contract Testing** проверяет, что потребитель (consumer) и поставщик (provider) API понимают друг друга, без поднятия обоих сервисов в одном тесте. Идея Pact — **consumer-driven**: потребитель записывает свои ожидания («я зову `GET /users/1` и жду такое тело»), а поставщик в своём пайплайне прогоняет эти ожидания против себя и падает, если сломал то, чем реально пользуются.

Пример объявления взаимодействия в Pact JVM с JUnit 5. `@PactTestFor` задают на тесте или тестовом классе, `@Pact` на фабричном методе. Тест потребителя делает запрос к локальному mock-серверу, затем контракт проверяет поставщик. [Pact JVM, JUnit 5](https://docs.pact.io/implementation_guides/jvm/consumer/junit5).
```java
// Consumer side: определяем ожидания
@Pact(consumer = "OrderService", provider = "UserService")
public RequestResponsePact createPact(PactDslWithProvider builder) {
    return builder
        .given("user 1 exists")
        .uponReceiving("a request for user 1")
        .path("/api/users/1")
        .method("GET")
        .willRespondWith()
        .status(200)
        .body(new PactDslJsonBody()
            .integerType("id", 1)
            .stringType("email", "test@example.com"))
        .toPact();
}
```

**Pact vs OpenAPI — это не конкуренты, а разные срезы:**
- **OpenAPI** описывает объявленный контракт API: операции, схемы запросов и ответов, ограничения и безопасность. Полнота описания зависит от самой спецификации.
- **Pact** фиксирует ожидаемые взаимодействия, которые потребитель включил в свои контрактные тесты. Он не проверяет автоматически все операции API или все способы использования конкретной интеграции.
- Инструменты дополняют друг друга: OpenAPI помогает документировать контракт и проверять изменения спецификации, Pact проверяет совместимость поставщика с записанными ожиданиями потребителей.

Контракты Pact создают на стороне потребителя и проверяют на стороне поставщика. Проверку спецификации OpenAPI и Pact-контрактов можно включить в один пайплайн как отдельные шаги.

---

<a id="q31"></a>

## Q31. Документирование ошибок: ProblemDetail (RFC 7807)

```text
Spring Boot 3.4.x, Spring MVC. При POST /users приложение возвращает HTTP 400,
application/problem+json и поля type, title, status, detail, instance, errors.
Какую роль играют ProblemDetail, RFC 9457 и расширение errors?
```

**Problem Details for HTTP APIs** задаёт машиночитаемое тело ошибки. В примере `errors` является прикладным расширением. Клиент получает HTTP-статус из самого ответа. Если тело содержит `status`, сервер указывает в нём тот же код. [RFC 9457](https://www.rfc-editor.org/rfc/rfc9457.html#section-3). Формат описан в RFC 7807, а с 2023 года действует заменивший его RFC 9457 с тем же набором полей, поэтому в названиях классов и в обиходе часто остаётся старый номер. Проблема, которую он решает: без стандарта каждый сервис придумывает свою форму ошибки (`{"error": ...}`, `{"message": ...}`, `{"code": ...}`), и клиентам приходится разбирать их по-разному. RFC 7807 задаёт единый набор полей (`type`, `title`, `status`, `detail`, `instance`) с фиксированным media type `application/problem+json`. Класс `ProblemDetail` входит в Spring Framework 6, а Spring Boot 3 умеет использовать его для ответов об ошибках.

Структура:
```json
{
  "type": "https://example.com/problems/validation-error",
  "title": "Validation Failed",
  "status": 400,
  "detail": "Email адрес обязателен",
  "instance": "/api/users",
  "errors": [{"field": "email", "message": "must not be blank"}]
}
```

Использование в Spring Boot 3:
```java
@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ProblemDetail handleNotFound(UserNotFoundException ex) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND, ex.getMessage()
        );
        pd.setType(URI.create("https://example.com/problems/user-not-found"));
        pd.setTitle("User Not Found");
        return pd;
    }
}
```

Включить поддержку встроенных ошибок Spring MVC в Spring Boot:
```yaml
spring:
  mvc:
    problemdetails:
      enabled: true
```

Документирование в OpenAPI:
```java
@ApiResponse(
    responseCode = "400",
    description = "Некорректный запрос",
    content = @Content(mediaType = "application/problem+json",
        schema = @Schema(implementation = ProblemDetail.class))
)
```

Если клиенту обещан структурированный массив `errors`, явно задокументируйте его в отдельной схеме ответа. Схема базового `ProblemDetail` сама не описывает структуру вашего расширения.

---

<a id="q32"></a>

## Q32. OAuth2 и Bearer token в Swagger UI

```text
Swagger UI использует публичный клиент. В OAS 3.1.2 объявлены oauth2
(authorization code, scope read) и bearer (HTTP). В корне security: [{oauth2: [read]}].
У GET /users локально задано security: [{bearer: []}]. Пользователь вошёл
только через oauth2 со scope read. Перехватчиков нет. Передаст ли UI этот
токен при GET /users? Как настроить операцию и клиент для такого вызова?

```

Swagger UI связывает авторизацию с именем схемы из действующего `security` операции. В условии токен, полученный для `oauth2`, сам не заполнит отдельную схему `bearer`. Чтобы использовать OAuth2 для `GET /users`, объявите требование к `oauth2` со scope `read` на операции или через наследуемый глобальный `security`.

Объявление схем безопасности (OAuth2 + Bearer) в бине `OpenAPI`:

```java
@Bean
public OpenAPI openAPI() {
    return new OpenAPI()
        .components(new Components()
            .addSecuritySchemes("oauth2", new SecurityScheme()
                .type(SecurityScheme.Type.OAUTH2)
                .flows(new OAuthFlows()
                    .authorizationCode(new OAuthFlow()
                        .authorizationUrl("https://auth.example.com/oauth/authorize")
                        .tokenUrl("https://auth.example.com/oauth/token")
                        .scopes(new Scopes()
                            .addString("read", "Чтение данных")
                            .addString("write", "Запись данных")
                        )
                    )
                )
            )
            .addSecuritySchemes("bearer", new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
            )
        )
        .security(List.of(new SecurityRequirement().addList("oauth2", "read")));
}
```

Бин задаёт общее правило. Если оставить локальное `security: [{bearer: []}]`, оно заменит общее правило целиком. В источнике контракта замените требование у GET и проверьте итоговый документ.

```yaml
paths:
  /users:
    get:
      security:
        - oauth2: [read]
      responses:
        "200":
          description: Список пользователей
```

При том же корне можно удалить поле `security` у GET и унаследовать требование. Значение `security: []` снимает глобальное требование для этой операции. Это важно различать при ревью описания. Серверную авторизацию по-прежнему проверяют отдельно.

Конфигурация Swagger UI для OAuth2:
```yaml
springdoc:
  swagger-ui:
    oauth:
      client-id: swagger-client
      scopes: read
      use-pkce-with-authorization-code-grant: true
    oauth2-redirect-url: https://docs.example.com/swagger-ui/oauth2-redirect.html
```

Зарегистрируйте точный `oauth2-redirect-url` для публичного клиента и настройте PKCE и разрешённые scopes у провайдера. Секрет клиента в браузерную конфигурацию не помещают. API проверяет токен и полномочия серверной конфигурацией. [Swagger UI OAuth2](https://swagger.io/docs/open-source-tools/swagger-ui/usage/oauth2/) · [Свойства Swagger UI в springdoc](https://springdoc.org/v2/ui-properties.html).

---

<a id="q33"></a>

## Q33. Лучшие практики написания OpenAPI-спецификаций

```text
Ревью OAS 3.1.2. Две операции повторяют одну модель ошибки, у одной нет
summary, у другой меняется operationId, который используют SDK. Какие правки
улучшают сопровождение и какие проверки подтвердят совместимость?
```

Общая идея всех правил ниже: спецификация — это контракт и документация для людей и инструментов, поэтому она должна быть DRY (без дублирования), самодокументированной (описания и примеры) и проверяемой в CI. Сгруппировано по областям.

**Структура и организация:**
- Выносить переиспользуемые компоненты в `components`
- Использовать `$ref` вместо дублирования схем
- Разбивать большие спецификации на несколько файлов
- Давать стабильный уникальный `operationId`, если его используют генераторы; по OAS поле необязательно

**Описания:**
- Полезные `summary` и `description` улучшают документацию. Требования к их наличию можно закрепить в линтере.
- Добавлять полезные `description` и примеры к неоднозначным полям
- Документировать значимые коды ответов и схемы ошибок

**Схемы данных:**
- Использовать `$ref` для общих моделей (не копировать)
- Указывать `format` для строк: `email`, `date-time`, `uuid`, `uri`
- Задавать `nullable: true` явно (OAS 3.0) или `type: ["string", "null"]` (OAS 3.1)
- Помечать поля только для чтения: `readOnly: true`

**Безопасность:**
- Документировать все схемы безопасности в `components/securitySchemes`
- Задавать общую `security` глобально и переопределять на операциях, где правила отличаются
- Явно указывать `[]` (пустой массив) для публичных эндпоинтов при глобальной security

**CI/CD:**
- Линтинг Spectral в пайплайне
- Проверка backward compatibility при изменениях
- Версионирование спецификации вместе с кодом

---

<a id="q34"></a>

## Q34. Callbacks vs Webhooks в OpenAPI 3.1

```text
Событие A приходит на URL из тела именно этого POST /subscribe.
Событие B поставщик отправляет на заранее согласованный URL, без операции,
к которой привязано его описание. Где описать A и B в OAS 3.1.2?
```

И `callbacks`, и `webhooks` описывают запросы, которые **сервер инициирует сам** (асинхронные out-of-band вызовы), но привязаны к разным точкам спецификации.

**`callbacks`** — описываются внутри конкретной операции и связаны с ней. Это запрос, который сервер пошлёт клиенту **в ответ на ранее сделанный вызов** (например, клиент подписался через `POST /subscribe`, передав свой `callbackUrl`):

```yaml
paths:
  /subscribe:
    post:
      requestBody:
        content:
          application/json:
            schema:
              type: object
              required: [callbackUrl]
              properties:
                callbackUrl: { type: string, format: uri }
      responses:
        "202": { description: "Подписка принята" }
      callbacks:
        onData:
          "{$request.body#/callbackUrl}":   # runtime-выражение
            post:
              requestBody:
                content:
                  application/json:
                    schema: { $ref: "#/components/schemas/Event" }
              responses:
                "200": { description: "Клиент принял событие" }
```

**`webhooks`** — секция верхнего уровня (появилась в OAS 3.1). Описывает запросы, которые API шлёт потребителю **без привязки к конкретной операции в спецификации**. У такого вызова может быть предшествующий контекст, но его описание не вложено в эту операцию. Это эндпоинты «наоборот»:

```yaml
webhooks:
  newOrder:
    post:
      requestBody:
        content:
          application/json:
            schema: { $ref: "#/components/schemas/Order" }
      responses:
        "200": { description: "Получатель обработал заказ" }
```

Главное отличие: `callbacks` контекстно зависят от операции и используют runtime-выражения для URL; `webhooks` глобальны и описывают паттерн «provider шлёт — consumer слушает» без привязки к запросу-предшественнику.

---

<a id="q35"></a>

## Q35. API-first workflow: практический пайплайн с openapi-generator

```text
Команда хранит контракт в репозитории и использует OpenAPI Generator 7.10.0
для Spring Boot 3. Потребители зависят от старой версии, а сервер может
вернуть неверный статус при корректной Java-сигнатуре. Какие этапы нужны в CI?
```

**API-first** — спецификация `openapi.yaml` является единственным источником правды и хранится в репозитории; код сервера и клиентов генерируется из неё.

Практический пайплайн:
1. **Дизайн** — пишем/правим `openapi.yaml`, ревьюим как обычный код в PR.
2. **Линтинг** — Spectral проверяет стиль и обязательные поля (`spectral lint`).
3. **Backward-compat** — `oasdiff`/`openapi-diff` сравнивает с предыдущей версией, ломающие изменения валят сборку.
4. **Генерация** — `openapi-generator` создаёт серверные интерфейсы и клиентские SDK на этапе `generate-sources`.
5. **Реализация** — разработчик имплементирует сгенерированные интерфейсы; компилятор проверяет Java-сигнатуры; фактические HTTP-ответы, ошибки и сериализацию проверяют отдельно.

Maven-конфигурация генерации на каждой сборке:
```xml
<plugin>
    <groupId>org.openapitools</groupId>
    <artifactId>openapi-generator-maven-plugin</artifactId>
    <version>7.10.0</version>
    <executions>
        <execution>
            <goals><goal>generate</goal></goals>
            <configuration>
                <inputSpec>${project.basedir}/src/main/resources/openapi.yaml</inputSpec>
                <generatorName>spring</generatorName>
                <configOptions>
                    <interfaceOnly>true</interfaceOnly>
                    <useSpringBoot3>true</useSpringBoot3>
                </configOptions>
            </configuration>
        </execution>
    </executions>
</plugin>
```

Согласованный контракт даёт frontend и backend общий вход для параллельной работы. Гейт совместимости сравнивает версии контракта. Контрактные тесты и проверка HTTP-ответов подтверждают, что код реализует согласованное поведение.

---

<a id="q36"></a>

## Q36. Delegate pattern в openapi-generator: когда применять

```text
OpenAPI Generator 7.10.0, spring, библиотека spring-boot. Команда хочет
получать контроллер и интерфейс делегата, а реализацию хранить вручную.
Чем этот режим отличается от прямой реализации интерфейса API?
```

При регулярной генерации собственную реализацию держат отдельно от генерируемых файлов. Можно реализовать `XxxApi` напрямую с `interfaceOnly=true` или выбрать delegate pattern, если нужен дополнительный слой делегирования.

Для генератора `spring` версии 7.10.0 с библиотекой `spring-boot`, `delegatePattern=true` и `interfaceOnly=false` генератор создаёт три основных артефакта API:
- `XxxApi` — интерфейс с дефолтными методами и аннотациями (генерируется, не трогаем).
- `XxxApiController` — тонкий контроллер, делегирующий в `XxxApiDelegate` (генерируется).
- `XxxApiDelegate` — интерфейс **без** Spring-аннотаций, который вы реализуете в своём бине.

```xml
<configOptions>
    <delegatePattern>true</delegatePattern>
    <interfaceOnly>false</interfaceOnly>
    <useSpringBoot3>true</useSpringBoot3>
</configOptions>
```

```java
@Service
public class UsersApiDelegateImpl implements UsersApiDelegate {
    @Override
    public ResponseEntity<UserDto> getUserById(Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }
}
```

**Когда применять:** если отдельный делегат упрощает структуру сервиса. Для регулярной регенерации подходит и `interfaceOnly=true`; выбор зависит от нужного разделения кода, а не от частоты генерации.

---

<a id="q37"></a>

## Q37. Кастомизация Mustache-шаблонов openapi-generator

```text
OpenAPI Generator 7.10.0, spring. Требуется единый заголовок в модели,
штатной настройки для него нет. После повторной генерации изменение должно
сохраниться. Как настроить шаблоны и что зафиксировать в проекте?
```

`openapi-generator` рендерит код по **Mustache-шаблонам**. Когда дефолтного вывода не хватает (свои аннотации, лицензионный заголовок, нестандартный базовый класс), шаблоны переопределяют, не форкая генератор.

Шаги:
1. Выгрузить эталонные шаблоны нужного генератора и библиотеки той же версии:
   ```bash
   openapi-generator-cli author template -g spring --library spring-boot -o ./templates
   ```
2. Отредактировать нужный `.mustache` (например, `model.mustache`, `api.mustache`).

   Например, внутри секции `{{#models}}{{#model}}` шаблона `model.mustache` добавьте строку `// Модель API: {{classname}}` перед объявлением типа. У модели `UserDto` проверьте комментарий `// Модель API: UserDto` после двух запусков генерации.
3. Указать каталог при генерации:
   ```bash
   openapi-generator-cli generate -i openapi.yaml -g spring \
     -o ./server -t ./templates
   ```

В Maven — параметр `templateDirectory`:
```xml
<configuration>
    <templateDirectory>${project.basedir}/src/main/templates</templateDirectory>
</configuration>
```

Доступны переменные модели (`{{classname}}`, `{{#vars}}…{{/vars}}`, `{{#operations}}`). Переопределять стоит **только нужные** файлы — остальные генератор берёт встроенные, поэтому при обновлении версии генератора расхождений меньше. Альтернатива точечным правкам — `--additional-properties` и vendor-extensions (`x-*`), если хватает их.

---

<a id="q38"></a>

## Q38. Backward compatibility: openapi-diff и oasdiff в CI

```text
Даны два OAS-снимка одного публичного API. В новом в запросе POST /users
появилось обязательное поле tenant, а в ответе новое необязательное поле.
Старые клиенты отправляют запросы без tenant. Как проверить совместимость
и что может зависеть от поведения клиентского десериализатора?
```

Изменение спецификации может **сломать существующих клиентов** (удаление поля, сужение типа, новое обязательное поле в запросе). Чтобы ловить это автоматически, в CI сравнивают новую спецификацию со старой.

**`openapi-diff`** (OpenAPITools) — классифицирует изменения на breaking/non-breaking:
```bash
docker run --rm -v $(pwd):/specs openapitools/openapi-diff \
  /specs/old-openapi.yaml /specs/new-openapi.yaml \
  --fail-on-incompatible
```

**`oasdiff`** применяет правила совместимости и поддерживает порог сбоя по уровню замечаний. При `--fail-on ERR` ошибка совместимости даёт ненулевой код выхода. [Документация oasdiff](https://github.com/oasdiff/oasdiff/blob/main/docs/BREAKING-CHANGES.md).
```bash
oasdiff breaking old-openapi.yaml new-openapi.yaml --fail-on ERR
```

Потенциально ломают удаление операции или обязательного поля ответа, добавление обязательного поля запроса, изменение типа и ограничений. Новое поле ответа обычно совместимо с толерантным клиентом, но строгий клиент может его отвергнуть. Дифф инструмента проверяют по семантике API и поведению потребителей.

В пайплайне «эталон» берут из main-ветки или из задеплоенной версии, а проверку ставят обязательным гейтом PR — так контракт не деградирует незаметно.

---

<a id="q39"></a>

## Q39. Множественные примеры: examples vs example, переиспользуемые примеры

```text
OAS 3.1.2. Нужно дать два именованных примера JSON-тела для application/json
и переиспользовать один из них. Отдельно примеры принадлежат самой схеме DTO.
Какие формы example и examples допустимы на каждом уровне?
```

На уровне media type и параметра OpenAPI различает два поля для примеров:

- **`example`** (единственное число) — одно значение на уровне media type или параметра. В Schema Object это поле устарело в OAS 3.1.
- **`examples`** (множественное) — карта **именованных** примеров; в Swagger UI появляется выпадающий список. Доступно на уровне `media type`, параметра, заголовка (а в OAS 3.1 внутри `schema` есть отдельный массив JSON Schema `examples`).

```yaml
paths:
  /users:
    post:
      requestBody:
        content:
          application/json:
            schema: { $ref: "#/components/schemas/CreateUser" }
            examples:
              valid:
                $ref: "#/components/examples/UserSample"
              secondUser:
                summary: "Другой пользователь"
                value: { name: "Анна", email: "anna@example.com" }
      responses:
        "201": { description: "Пользователь создан" }
```

Переиспользуемые примеры выносят в `components/examples` и ссылаются через `$ref`:
```yaml
components:
  examples:
    UserSample:
      value: { name: "Иван", email: "ivan@example.com" }
```

В springdoc – аннотация `@ExampleObject` внутри `@Content(examples = {...})`. Несколько `@ExampleObject` с разными `name` дают тот же выпадающий список. `example` и `examples` взаимоисключающи внутри одного объекта media type, параметра или заголовка. Имена примеров относятся к карте объекта, а отображение списка зависит от UI. Массив `schema.examples` в OAS 3.1 относится к JSON Schema и устроен иначе.

---

<a id="q40"></a>

## Q40. @Hidden и скрытие операций из документации

```text
springdoc 2.7.0. Маршрут GET /internal/metrics должен остаться рабочим для
авторизованного клиента, но исчезнуть из публикуемого OpenAPI. Как отделить
фильтрацию документа от контроля доступа?
```

Иногда эндпоинт существует, но не должен попадать в публичную спецификацию (служебный, внутренний, технический).

`@Hidden` (`io.swagger.v3.oas.annotations.Hidden`) позволяет убрать контроллер или метод из OpenAPI. Для поля схемы можно явно использовать `@Schema(hidden = true)`:
```java
@Hidden
@GetMapping("/internal/metrics")
public MetricsDto internalMetrics() { ... }
```

Альтернативы для частичного скрытия:
- `@Operation(hidden = true)` — скрыть отдельную операцию.
- `@Parameter(hidden = true)` — убрать параметр (например, `@AuthenticationPrincipal`).
- `@Schema(hidden = true)` — скрыть поле модели из схемы.

Скрыть пакеты/пути на уровне конфигурации:
```yaml
springdoc:
  packages-to-exclude: com.example.internal
  paths-to-exclude: /internal/**
```

Важно: `@Hidden` влияет **только на документацию** — сам эндпоинт остаётся доступным по HTTP. Для реального ограничения доступа нужен Spring Security, а не скрытие из Swagger UI.

---

<a id="q41"></a>

## Q41. Пагинация в OpenAPI: query параметры, cursor, Link header

```text
Список пользователей сортируется по (created_at, id), пара уникальна,
индекс соответствует порядку. Новые записи добавляются, переход к номеру
страницы не нужен. Что зафиксировать в запросе и как передать ссылку на продолжение?
```

Пагинацию описывают явно через параметры и/или заголовки ответа. Два основных стиля:

**1. Page/size (выборка со смещением):**
```yaml
parameters:
  - name: page
    in: query
    schema: { type: integer, default: 0, minimum: 0 }
  - name: size
    in: query
    schema: { type: integer, default: 20, minimum: 1, maximum: 100 }
```
Ответ — обёртка с метаданными (`content`, `totalElements`, `totalPages`) — стиль Spring Data `Page`. Просто, но дорог `OFFSET` на больших таблицах и нестабилен при вставках.

**2. Cursor-based (keyset):**
```yaml
parameters:
  - name: cursor
    in: query
    description: "Непрозрачный курсор последней записи"
    schema: { type: string }
  - name: limit
    in: query
    schema: { type: integer, default: 20, minimum: 1, maximum: 100 }
```
Клиент передаёт `cursor` из предыдущего ответа. Keyset требует однозначного устойчивого порядка, например `(created_at, id)`, где уникальный `id` различает записи с одинаковым временем. При подходящем индексе это помогает избежать большого `OFFSET` и сдвигов страниц при вставках; переход к произвольному номеру страницы обычно не предусмотрен. Сам по себе курсор не обеспечивает неизменный снимок данных между запросами.

**3. Link header (RFC 8288):**
```yaml
responses:
  "200":
    description: "Страница пользователей"
    headers:
      Link:
        schema: { type: string }
        description: "Ссылка на следующую страницу, если она есть"
        example: '<https://api.example.com/users?cursor=next-token>; rel="next"'
```
Навигация (`next`, `prev`, `first`, `last`) живёт в заголовке ответа. В OpenAPI его описывают через `headers`. `Link` по [RFC 8288](https://www.rfc-editor.org/rfc/rfc8288.html#section-3) может сопровождать как offset-, так и cursor-пагинацию: он передаёт ссылки, а не задаёт алгоритм выборки.

Выбор зависит от требований к переходу на произвольную страницу, изменчивости данных, индексов и стоимости запроса. Способ навигации через `Link` выбирают отдельно от способа выборки. Указанные границы `page`, `size` и `limit` — пример контракта: сервер должен проверять их сам; описание OAS не включает такую проверку автоматически.

---

<a id="q42"></a>

## Q42. multipart/form-data и загрузка файлов в OpenAPI

```text
OAS 3.0.4 и 3.1.2. POST /avatar принимает multipart/form-data с обязательной
частью file (сырые байты PNG или JPEG) и необязательной строкой description.
Как описать части по версиям, где задать их media type и что указывать
в контроллере Spring MVC?
```

В обеих версиях форма описывается в `requestBody.content.multipart/form-data`. Ниже пример OAS 3.0.4. `requestBody.required` требует тело, а `schema.required` требует часть `file`.

```yaml
paths:
  /avatar:
    post:
      requestBody:
        required: true
        content:
          multipart/form-data:
            schema:
              type: object
              required: [file]
              properties:
                file:
                  type: string
                  format: binary       # сам файл
                description:
                  type: string         # сопутствующее поле
            encoding:
              file:
                contentType: image/png, image/jpeg
      responses:
        "201": { description: "Файл загружен" }
```

Ключевые моменты:
- В OAS 3.0 сырой файл описывает `type: string, format: binary`. Для нескольких файлов под одним именем поле имеет тип `array` с такой схемой в `items`.
- Секция `encoding` уточняет `contentType` и заголовки для отдельных частей.
- В OAS 3.1.2 сырой файл в multipart можно описать как `file: {}` и задать допустимые media type в `encoding.file.contentType`. Если media type уже задан через `encoding`, дублировать его в схеме части не нужно. Base64-данные внутри JSON описываются строковой схемой с `contentEncoding: base64` и при необходимости `contentMediaType`. [OAS 3.1.2, Binary Data](https://spec.openapis.org/oas/v3.1.2.html#working-with-binary-data) · [OAS 3.0.4](https://spec.openapis.org/oas/v3.0.4.html#considerations-for-file-uploads).

Для OAS 3.1.2 эквивалентная форма в операции оформляется так:

```yaml
requestBody:
  required: true
  content:
    multipart/form-data:
      schema:
        type: object
        required: [file]
        properties:
          file: {}
          description:
            type: string
      encoding:
        file:
          contentType: "image/png, image/jpeg"
```

Пример метода Spring MVC. Сервис хранения и импорты опущены:

```java
@PostMapping(value = "/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ResponseEntity<Void> upload(
    @RequestPart("file") MultipartFile file,
    @RequestParam(name = "description", required = false) String description
) {
    avatarService.store(file, description);
    return ResponseEntity.status(HttpStatus.CREATED).build();
}
```

`MultipartFile` описывает аргумент Spring MVC. Проверьте итоговую схему springdoc и поддержку выбора файла в используемой версии Swagger UI. Типы частей из OAS не заменяют проверку содержимого и ограничений загрузки на сервере.

Для нескольких файлов с одинаковым именем части `file` задайте у свойства `file` массив. В OAS 3.0.4 используйте `{type: array, items: {type: string, format: binary}}`, в 3.1.2 для сырых байтов подходит `{type: array, items: {}}`. Сохраните `encoding.file.contentType` и проверьте на двух файлах, что клиент отправляет две части с именем `file`. Поддержка такого ввода в UI зависит от версии.

---

## Полезные ссылки

### Официальная документация
- [OpenAPI Specification 3.1](https://spec.openapis.org/oas/v3.1.0)
- [springdoc-openapi документация](https://springdoc.org/)
- [openapi-generator](https://openapi-generator.tech/)
- [Swagger UI](https://swagger.io/tools/swagger-ui/)

### Инструменты
- [Swagger Editor](https://editor.swagger.io/) — онлайн-редактор спецификаций
- [Stoplight Studio](https://stoplight.io/studio) — GUI-редактор OpenAPI
- [Spectral](https://stoplight.io/open-source/spectral) — линтер OpenAPI
- [openapi-diff](https://github.com/OpenAPITools/openapi-diff) — сравнение версий
- [Redoc](https://redocly.com/redoc/) — альтернатива Swagger UI

### Статьи
- [Documenting a Spring REST API Using OpenAPI 3.0 (Baeldung)](https://www.baeldung.com/spring-rest-openapi-documentation)
- [Spring Boot 3 и ProblemDetail (Baeldung)](https://www.baeldung.com/spring-boot-problem-details)

---

## See also

- [HTTP и REST](http-rest-interview.md) — семантика HTTP, REST-принципы, CORS, кэширование
- [gRPC](grpc-interview.md) — бинарный протокол, Protocol Buffers, стриминг, сравнение с REST
- [GraphQL](graphql-interview.md) — схема, резолверы, N+1 проблема, подписки
- [WebSocket](websocket-interview.md) — двунаправленная связь, STOMP, масштабирование
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — автоконфигурация, стартеры, Actuator
- [Spring Security](../frameworks/spring/spring-security-interview.md) — аутентификация, авторизация, OAuth2, JWT
- [Spring MVC](../frameworks/spring/spring-mvc-interview.md) — контроллеры, фильтры, перехватчики, DispatcherServlet
- [API Gateway](../architecture/api-gateway-interview.md) — маршрутизация, rate limiting, аутентификация на уровне шлюза
- [API Design Best Practices](api-design-best-practices-interview.md)
- [API Versioning](api-versioning-interview.md)
- [Richardson Maturity Model (REST)](rest-maturity-interview.md)
- [Шпаргалка: OpenAPI/Swagger](../../development/api/api-tools/swagger/openapi-swagger.md) — теория
