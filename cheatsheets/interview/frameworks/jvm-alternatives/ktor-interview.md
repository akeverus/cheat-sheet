---
title: "Вопросы на собеседовании: Ktor"
description: "Ktor позволяет писать асинхронные HTTP-сервисы и клиенты на Kotlin. Серверные и клиентские плагины, маршрутизация, корутины, DI, аутентификация, Netty/CIO, тестирование"
tags:
  - interview
  - frameworks
  - ktor-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Ktor"
  - "Ktor interview"
  - "Ktor собеседование"
prerequisites: []
next: []
updated: "2026-12-12"
---
# Вопросы на собеседовании: `Ktor`

Ktor позволяет писать серверные обработчики и HTTP-клиенты на Kotlin с корутинами. Движок отвечает за сетевой обмен, а плагины подключают возможности вроде сериализации и аутентификации. Примеры ориентированы на Ktor 3.6.2. [История выпусков Ktor](https://ktor.io/docs/releases.html).

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Ktor Official Documentation](https://ktor.io/docs/)
- [Ktor GitHub](https://github.com/ktorio/ktor)
- [Ktor Server Plugins](https://ktor.io/docs/server-plugins.html)
- [Ktor Client Documentation](https://ktor.io/docs/client.html)
- [Ktor Tutorials (Baeldung)](https://www.baeldung.com/kotlin/ktor)
- [Ktor vs Spring Boot (Baeldung)](https://www.baeldung.com/kotlin/spring-boot-ktor-comparison)
- [Kotlin Coroutines (Baeldung)](https://www.baeldung.com/kotlin/coroutines-guide)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Ktor и зачем он нужен?](#q1--что-такое-ktor-и-зачем-он-нужен)
- [Q2. (!) Чем Ktor отличается от Spring Boot?](#q2--чем-ktor-отличается-от-spring-boot)
- [Q3. (!) Какие движки (engines) поддерживает Ktor?](#q3--какие-движки-engines-поддерживает-ktor)
- [Q4. Как создать простейшее Ktor-приложение?](#q4-как-создать-простейшее-ktor-приложение)

**Plugins (бывшие Features)**
- [Q5. (!) Что такое plugin в Ktor?](#q5--что-такое-plugin-в-ktor)
- [Q6. (!) Какие основные plugins существуют?](#q6--какие-основные-plugins-существуют)
- [Q7. Как написать собственный plugin?](#q7-как-написать-собственный-plugin)

**Маршрутизация**
- [Q8. (!) Как работает маршрутизация в Ktor?](#q8--как-работает-маршрутизация-в-ktor)
- [Q9. (!) Какие виды параметров и вложенных маршрутов поддерживает routing DSL?](#q9--какие-виды-параметров-и-вложенных-маршрутов-поддерживает-routing-dsl)
- [Q10. Как обрабатывать path и query параметры?](#q10-как-обрабатывать-path-и-query-параметры)
- [Q11. Что такое type-safe routing через @Resource?](#q11-что-такое-type-safe-routing-через-resource)

**Сериализация**
- [Q12. (!) Какие сериализаторы поддерживает Ktor?](#q12--какие-сериализаторы-поддерживает-ktor)
- [Q13. (!) Как настраивается ContentNegotiation?](#q13--как-настраивается-contentnegotiation)

**Корутины и асинхронность**
- [Q14. (!) Как Ktor использует корутины?](#q14--как-ktor-использует-корутины)
- [Q15. (!) Что такое CoroutineScope у ApplicationCall?](#q15--что-такое-coroutinescope-у-applicationcall)
- [Q16. Как применить структурную concurrency в эндпойнте?](#q16-как-применить-структурную-concurrency-в-эндпойнте)

**Ktor Client**
- [Q17. (!) Что такое Ktor Client и какие у него возможности?](#q17--что-такое-ktor-client-и-какие-у-него-возможности)
- [Q18. Какие client engines доступны?](#q18-какие-client-engines-доступны)
- [Q19. (!) Как реализовать retry, timeout и logging в клиенте?](#q19--как-реализовать-retry-timeout-и-logging-в-клиенте)

**Аутентификация и безопасность**
- [Q20. (!) Какие схемы аутентификации поддерживает Ktor?](#q20--какие-схемы-аутентификации-поддерживает-ktor)
- [Q21. (!) Как реализовать JWT-аутентификацию в Ktor?](#q21--как-реализовать-jwt-аутентификацию-в-ktor)
- [Q22. Как настраиваются CORS, CSRF и security-заголовки?](#q22-как-настраиваются-cors-csrf-и-security-заголовки)

**DI**
- [Q23. (!) Как реализовать DI в Ktor?](#q23--как-реализовать-di-в-ktor)
- [Q24. Что выбрать, Koin или ручное внедрение зависимостей?](#q24-что-выбрать--koin-или-ручное-внедрение-зависимостей)

**Конфигурация**
- [Q25. Как организовать конфигурацию (application.conf)?](#q25-как-организовать-конфигурацию-applicationconf)
- [Q26. Как работать с переменными окружения и профилями?](#q26-как-работать-с-переменными-окружения-и-профилями)

**Тестирование**
- [Q27. (!) Как тестировать Ktor-приложения?](#q27--как-тестировать-ktor-приложения)
- [Q28. Чем `testApplication` отличается от `withTestApplication`?](#q28-чем-testapplication-отличается-от-withtestapplication)

**Сравнение и production**
- [Q29. (!) Когда выбирать Ktor вместо Spring Boot?](#q29--когда-выбирать-ktor-вместо-spring-boot)
- [Q30. (!) Как сделать Ktor production-ready: метрики, healthcheck, graceful shutdown?](#q30--как-сделать-ktor-production-ready-метрики-healthcheck-graceful-shutdown)
- [Q31. Что быстрее, Ktor или Spring WebFlux?](#q31-что-быстрее--ktor-или-spring-webflux)
- [Q32. (!) Какие минусы у Ktor?](#q32--какие-минусы-у-ktor)

## Q1. (!) Что такое Ktor и зачем он нужен?

```text
Ktor 3.6.2. Сервис принимает GET /price, запрашивает цену у поставщика по HTTP
и возвращает её вызывающему клиенту. Какой компонент обслуживает каждый участок обмена?
```

Ktor позволяет писать HTTP-серверы и клиенты на Kotlin. На сервере модуль приложения регистрирует маршруты и плагины. На клиенте общий код описывает запросы, а движок для конкретной платформы выполняет сетевой обмен. Например, Android и iOS могут использовать один класс клиента каталога товаров и разные транспортные движки.

Обработчик маршрута может приостановить корутину до получения ответа от другого сервиса. В это время поток может выполнять другую работу. Вызов блокирующего JDBC-драйвера занимает поток до возврата из драйвера даже внутри обработчика с поддержкой корутин. При выборе модели доступа к БД учитывайте число доступных потоков и соединений.

Примеры ориентированы на Ktor 3.6.2. В материалах по Ktor 1.x расширения называются features, с версии 2.0 используется термин plugins. [История версий Ktor](https://ktor.io/docs/releases.html)

## Q2. (!) Чем Ktor отличается от Spring Boot?

```text
Сравниваем холодный старт Ktor и Spring Boot. При запуске обе версии загружают
одинаковый обязательный справочник. Данные, лимиты CPU и памяти и частота проб одинаковы.
Готовность наступает, когда запрос к справочнику впервые возвращает верный результат.
Между какими событиями нужно измерять время?
```

В Ktor разработчик собирает приложение из модулей, маршрутов и плагинов. Например, для JSON API он выбирает сериализатор и регистрирует его в ContentNegotiation. В Spring Boot набор зависимостей и настройки приложения влияют на то, какие компоненты создаст автоконфигурация. В обоих случаях конфигурацию можно изменить явно.

Для Kotlin-сервиса с несколькими обработчиками удобно передать зависимости в функции маршрутов. Если нужен контейнер, в Ktor с версии 3.2 доступен модуль `ktor-server-di`. В Spring Boot жизненным циклом компонентов управляет Spring ApplicationContext. Для сервиса со Spring Data и Spring Batch стоит учесть, какие интеграции команда уже умеет сопровождать. [DI в Ktor](https://ktor.io/docs/server-dependency-injection.html)

Если выбор зависит от холодного старта, сравните одну прикладную операцию в одинаковых условиях. Например, измерьте время от запуска контейнера до первого успешного запроса с чтением из БД при одинаковом лимите памяти. Размер артефакта и время старта зависят от состава зависимостей, JVM и упаковки.

## Q3. (!) Какие движки (engines) поддерживает Ktor?

```text
Ktor 3.6.2, JVM, серверные движки Netty и CIO. Клиент должен установить HTTP/2
по HTTPS непосредственно с сервисом, без обратного прокси. Какой движок
и какую конфигурацию проверить? Что измерить при проверочном запросе?
```

Движок принимает соединения и передаёт запросы приложению. На JVM доступны Netty, Jetty, Tomcat и CIO. ServletApplicationEngine позволяет развернуть приложение в servlet-контейнере. CIO поддерживает также другие платформы, в том числе Kotlin/Native. Сначала уточните платформу, способ развёртывания и протокол на участке между клиентом и приложением.

Например, для прямого подключения по HTTP/2 к JVM-сервису подходят Netty, Jetty и Tomcat при соответствующей конфигурации. Серверный CIO в Ktor 3.6.2 поддерживает HTTP/1.x. Для HTTPS проверьте TLS и согласование h2 через ALPN на клиенте. С версии 3.6.0 у Netty есть и режим h2c без TLS, который не подходит под условие с HTTPS. За reverse proxy отдельно определяют протокол между прокси и Ktor. [Платформы и протоколы серверных движков](https://ktor.io/docs/server-engines.html)

[Настройка HTTP/2](https://ktor.io/docs/server-http2.html) · [Поддержка h2c в Netty](https://ktor.io/docs/whats-new-360.html#netty)

Один модуль можно передать разным фабрикам движка. Например, выражение `embeddedServer(Netty, port = 8080, module = Application::module)` создаёт сервер для уже определённого модуля. При выборе CIO понадобится соответствующая зависимость и фабрика `CIO`. Пропускную способность проверяют на собственном обработчике с реальными размерами ответов и уровнем параллелизма.

## Q4. Как создать простейшее Ktor-приложение?

```kotlin
// src/main/kotlin/com/example/Application.kt
package com.example

fun main() {
    embeddedServer(Netty, port = 8080) {
        routing { get("/ping") { call.respondText("pong") } }
    }.start(wait = true)
}

// build.gradle.kts: Kotlin/JVM, application и зависимости Ktor 3.6.2 уже подключены.
// Чем заполнить application.mainClass, чтобы ./gradlew run вызвала именно эту main?
```

В Gradle-проекте с Kotlin/JVM, репозиторием Maven Central и плагином `application` подключите ядро и движок одной версии. В этом примере точка входа находится в файле `src/main/kotlin/com/example/Application.kt`.

```kotlin
// build.gradle.kts
dependencies {
    val ktorVersion = "3.6.2"
    implementation("io.ktor:ktor-server-core-jvm:$ktorVersion")
    implementation("io.ktor:ktor-server-netty-jvm:$ktorVersion")
}

application {
    mainClass.set("com.example.ApplicationKt")
}
```

```kotlin
package com.example

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.module() {
    routing {
        get("/") { call.respondText("Hello, World!") }
        get("/greet/{name}") {
            call.respondText("Hello, ${call.pathParameters["name"]}!")
        }
    }
}

fun main() {
    embeddedServer(Netty, port = 8080, module = Application::module).start(wait = true)
}
```

Запустите `./gradlew run` и откройте `http://localhost:8080/greet/Anna`. Ожидаемый ответ приложения: `Hello, Anna!`. Функция `module` регистрирует маршруты отдельно от запуска Netty, поэтому тот же модуль можно передать в `testApplication`. [Запуск сервера Ktor](https://ktor.io/docs/server-engines.html)

## Q5. (!) Что такое plugin в Ktor?

```text
Ktor 3.6.2. Артефакт ktor-server-compression уже подключён. Маршрут возвращает
50 КиБ текста, клиент прислал Accept-Encoding: gzip. Как подключить серверную
обработку, чтобы фактические байты ответа могли передаваться в gzip?
```

Плагин добавляет поведение в обработку запроса или ответа. Сначала подключают артефакт в Gradle, затем устанавливают плагин в модуле приложения. Например, `ContentNegotiation` с конвертером JSON отвечает за преобразование тела, а `Compression` может сжать уже сформированный ответ при согласовании кодировки с клиентом.

```kotlin
embeddedServer(Netty, port = 8080) {
    install(ContentNegotiation) {
        json()
    }
    install(CallLogging) {
        level = Level.INFO
    }
    install(Compression) {
        gzip()
        deflate()
    }
    install(Authentication) {
        jwt("auth-jwt") { /* ... */ }
    }

    routing { /* ... */ }
}
```

Момент выполнения определяют фаза конвейера и зарегистрированный обработчик. У конвейера вызова есть фазы Setup, Monitoring, Plugins, Call и Fallback. У преобразования входящего и исходящего тела есть собственные конвейеры. Поддерживающий установку на маршрут плагин можно ограничить поддеревом маршрутов. [Серверные плагины](https://ktor.io/docs/server-plugins.html)

В примере gzip может сжать текстовый ответ, когда его разрешают настройки плагина и клиент объявил поддержку gzip. Проверьте и заголовок `Content-Encoding`, и декодированное тело. Один заголовок не меняет байты ответа. [Сжатие ответов](https://ktor.io/docs/server-compression.html)

## Q6. (!) Какие основные plugins существуют?

```text
Ktor 3.6.2. POST /orders уже преобразует корректный JSON в CreateOrder(quantity: Int).
Для разобранного объекта требуется quantity > 0. Нарушение этого правила
должно давать 422 с ErrorDto в JSON. Синтаксическая ошибка JSON обрабатывается
отдельно. Каким плагинам поручить проверку и формирование ответа?
```

Выбирайте плагин по операции, которую должен выполнить сервер. Например, чтобы проверить уже разобранный DTO и вернуть клиенту согласованный JSON ошибки, можно описать правила в `RequestValidation`, а преобразование исключения в HTTP-ответ поручить `StatusPages`.

| Plugin | Назначение |
|--------|------------|
| `ContentNegotiation` | Выбор зарегистрированного конвертера тела, например JSON или XML |
| `Authentication` | JWT, OAuth, Basic, Session |
| `CORS` | Cross-Origin Resource Sharing |
| `Compression` | gzip, deflate |
| `CallLogging` | Логирование запросов |
| `StatusPages` | Кастомные обработчики ошибок |
| `WebSockets` | WebSocket-эндпойнты |
| `Sessions` | Управление сессиями |
| `MicrometerMetrics` | Интеграция с Prometheus, Datadog |
| `RateLimit` | Rate limiting (с 2.2+) |
| `RequestValidation` | Валидация входных данных |
| `Resources` | Type-safe routing |
| `HSTS` | Установка Strict-Transport-Security в ответе |
| `XForwardedHeaders`, `ForwardedHeaders` | Восстановление исходных параметров запроса за доверенным прокси |
| `DefaultHeaders` | Общие заголовки ответа, например Date и Server |
| `AutoHeadResponse` | Авто-обработка HEAD-запросов |

После `call.receive<CreateOrder>()` проверка `validate<CreateOrder>` возвращает `ValidationResult.Invalid` для `quantity <= 0`. Обработчик `exception<RequestValidationException>` в `StatusPages` формирует 422 с `ErrorDto`. Например, `{"quantity":0}` разбирается и нарушает правило диапазона. Некорректный JSON останавливается при чтении тела до проверки DTO. Покройте эти два исхода разными тестами. [RequestValidation](https://ktor.io/docs/server-request-validation.html) · [StatusPages](https://ktor.io/docs/server-status-pages.html)

## Q7. Как написать собственный plugin?

```text
Ktor 3.6.2. Собственный плагин вычисляет ID запроса в onCall, а в onCallRespond
должен прочитать его для заголовка ответа. Вызовы A и B могут выполняться одновременно
и приостанавливать работу между хуками. Где хранить ID, чтобы в ответ A попало значение A?
```

Сначала проверьте, достаточно ли настроек готового плагина. Например, общий статический заголовок можно задать через `DefaultHeaders`. Следующий пример показывает устройство собственного плагина на том же простом действии. Фабрика описывает конфигурацию при установке, а `onCall` выполняется для отдельных запросов.

```kotlin
class MyPluginConfig {
    var enabled: Boolean = true
}

val MyPlugin = createApplicationPlugin(
    name = "MyPlugin",
    createConfiguration = ::MyPluginConfig
) {
    val config = pluginConfig
    onCall { call ->
        if (config.enabled) {
            call.response.header("X-Custom-Header", "value")
        }
    }
}

// Использование
install(MyPlugin) {
    enabled = true
}
```

Для преобразования тела при чтении предусмотрен `onCallReceive`, при отправке ответа используется `onCallRespond`. Если между обработчиками нужно передать результат для одного запроса, сохраните его в `call.attributes`. Поле общего экземпляра плагина будут видеть одновременно несколько запросов. [Обработчики собственного плагина](https://ktor.io/docs/server-custom-plugins.html)

Для динамического заголовка объявите один `AttributeKey<String>("request-id")`. В `onCall` сохраните ID в `call.attributes` с этим ключом, а в `onCallRespond` прочитайте его по тому же ключу. Если после записи A обработчик приостановился, а запрос B успел записать свой ID, A всё равно прочитает своё значение. Общий `AtomicReference` обеспечил бы атомарность записи, но удерживал бы только последний записанный ID.

## Q8. (!) Как работает маршрутизация в Ktor?

```kotlin
// Ktor 3.6.2. Это всё объявление маршрутов.
routing {
    route("/api") {
        route("/users") {
            get("{id}") { /* чтение */ }
            post { /* создание */ }
        }
    }
}
// Какой запрос выберет обработчик чтения?
```

В блоке `routing` Ktor строит дерево условий выбора обработчика. Вложенный `route` задаёт общий префикс, а `get` и `post` ограничивают HTTP-метод. В примере сервис пользователей передан в модуль, а JSON-конвертер установлен для чтения и записи объектов.

```kotlin
routing {
    route("/api") {
        route("/users") {
            get("{id}") {
                val id = call.pathParameters["id"]?.toLongOrNull()
                    ?: return@get call.respond(HttpStatusCode.BadRequest)
                val user = userService.findById(id)
                    ?: return@get call.respond(HttpStatusCode.NotFound)
                call.respond(user)
            }
            post {
                val user = call.receive<User>()
                userService.save(user)
                call.respond(HttpStatusCode.Created, user)
            }
        }
    }
}
```

Запрос `GET /api/users/42` проходит селекторы `/api`, `/users`, `{id}` и `GET`. После выбора обработчик проверяет идентификатор и обращается к сервису. `GET /api/users?id=42` не содержит требуемого сегмента пути. Создание зарегистрировано на `POST /api/users`. Нечисловой сегмент даёт 400, отсутствие пользователя с корректным идентификатором даёт 404. Content-Type участвует в выборе ветви, когда маршрут содержит соответствующее условие. Само объявление `post("/users")` такого ограничения не задаёт. [Маршрутизация Ktor](https://ktor.io/docs/server-routing.html)

Дерево можно расширить отдельными `GET /api/health` для проверки процесса и `GET /api/users` для списка. Если также добавить `GET /api/users/current`, этот точный путь получит приоритет над `GET /api/users/{id}` для запроса `/api/users/current`. [Оценки селекторов в исходниках Ktor 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-core-jvm/3.6.2/)

## Q9. (!) Какие виды параметров и вложенных маршрутов поддерживает routing DSL?

```text
Ktor 3.6.2 получает GET /files/reports/2026/may. Число сегментов после /files
заранее неизвестно. Обработчику нужен список оставшихся сегментов пути в исходном порядке.
Как объявить маршрут и прочитать этот список?
```

Шаблон `/items/{id}` требует один сегмент, а необязательный последний сегмент `{lang?}` можно пропустить. Звёздочка в `/files/*` соответствует одному сегменту. Именованный tailcard `{path...}` собирает оставшиеся сегменты, поэтому из `/files/reports/2026/may` можно извлечь список из трёх элементов. Для группы маршрутов можно задать общее условие по заголовку или обернуть группу в `authenticate`.

```kotlin
routing {
    // Path параметры
    get("/items/{id}") {
        val id = call.parameters["id"]
    }

    // Именованный tailcard
    get("/files/{path...}") {
        val path = call.pathParameters.getAll("path")
    }

    // Опциональный параметр
    get("/articles/{lang?}") {
        val lang = call.parameters["lang"] ?: "en"
    }

    // Регулярные выражения
    get(Regex("/articles/(?<year>\\d{4})/(?<month>\\d{2})")) { /* ... */ }

    // Группировка по auth, headers
    authenticate("auth-jwt") {
        route("/admin") {
            get("/dashboard") { /* ... */ }
        }
    }
}
```

## Q10. Как обрабатывать path и query параметры?

```text
Ktor 3.6.2, CIO или testApplication. Маршрут GET /users/{id} читает числовой id
из пути, а page из query. Если параметр page отсутствует, нужна страница 1.
Если page передан, он должен быть положительным Int. Пустое, нечисловое
или неположительное значение даёт 400. В каждом запросе максимум один page.
Как обработать /users/42, /users/42?page, /users/42?page= и /users/42?page=oops?
```

В Ktor 3.x значение из пути можно явно прочитать через `call.pathParameters`, а значение после вопросительного знака через `call.request.queryParameters`. Это сохраняет смысл, даже если у параметров одинаковое имя. Общая коллекция `call.parameters` удобна, когда источник однозначен.

```kotlin
get("/users/{id}") {
    val id = call.pathParameters["id"]?.toLongOrNull()
        ?: return@get call.respond(HttpStatusCode.BadRequest)
    val rawPage = call.request.queryParameters["page"]
    val page = if (rawPage == null) 1 else rawPage.toIntOrNull()
    if (page == null || page < 1) {
        return@get call.respond(HttpStatusCode.BadRequest)
    }
    call.respondText("user=$id page=$page")
}
```

При `GET /users/42` обработчик вернёт `user=42 page=1`. В CIO и `testApplication` версии 3.6.2 публичный `queryParameters` возвращает пустую строку для `?page` и `?page=`. Оба случая дают 400, как и `?page=oops` или `?page=0`. Для отсутствующего ключа getter возвращает `null`. При проверке контрактов других движков опирайтесь на результат их публичного getter. [Исходники CIO](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-cio-jvm/3.6.2/) · [Исходники test host](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-test-host-jvm/3.6.2/) Для поиска по нескольким меткам `?tag=ktor&tag=kotlin` вызовите `call.request.queryParameters.getAll("tag")`. Заголовок читают отдельно, например через `call.request.header("Accept-Language")`.

Способ чтения тела выбирают по контракту. Для объекта JSON с настроенным конвертером используют `call.receive<User>()`, для строки используют `call.receiveText()`, а для полей URL-encoded формы используют `call.receiveParameters()`. Это три самостоятельных сценария обработки входящего тела. [Обработка запросов](https://ktor.io/docs/server-requests.html)

## Q11. Что такое type-safe routing через @Resource?

```kotlin
// Ktor 3.6.2. Resources установлен, зарегистрирован GET для Users.Id.
@Resource("/users")
class Users {
    @Resource("{id}")
    class Id(val parent: Users = Users(), val id: Long)
}
// Ссылки в Kotlin строятся через application.href.
// Какую ошибку найдёт компилятор при построении ссылки? Какие ошибки проявятся в HTTP?
```

Плагин `Resources` связывает тип Kotlin с шаблоном URL. Для примера нужны `ktor-server-resources` и плагин компилятора Kotlin Serialization. Объект `Users.Id` содержит родительский ресурс и числовой идентификатор. По нему можно зарегистрировать обработчик и построить ссылку.

```kotlin
@Resource("/users")
class Users {
    @Resource("{id}")
    class Id(val parent: Users = Users(), val id: Long)
}

install(Resources)

routing {
    get<Users> { call.respond(userService.findAll()) }
    get<Users.Id> { req ->
        val user = userService.findById(req.id)
        if (user == null) call.respond(HttpStatusCode.NotFound)
        else call.respond(user)
    }
}

// Type-safe генерация URL
val url = application.href(Users.Id(id = 42L)) // "/users/42"
```

При построении ссылки в Kotlin компилятор проверит тип аргумента `id`. Например, `application.href(Users.Id(id = "42"))` не соберётся, поскольку `id` имеет тип `Long`. Внешний клиент может прислать произвольную строку, поэтому поведение при некорректном URL проверяют запросом в тесте. Для нескольких стабильных маршрутов обычный DSL требует меньше объявлений. Общая модель ресурса особенно удобна для Kotlin-клиента и сервера, которые вместе меняют контракт. [Типизированные ресурсы](https://ktor.io/docs/server-resources.html)

## Q12. (!) Какие сериализаторы поддерживает Ktor?

```kotlin
@Serializable
data class User(val id: Long, val name: String)

install(ContentNegotiation) {
    json(Json { ignoreUnknownKeys = true })
}

// Ktor 3.6.2. Клиент передаёт Content-Type: application/json.
// Какое из предложенных тел сможет разобрать call.receive<User>()?
```

Плагин `ContentNegotiation` связывает тип содержимого HTTP с конвертером. Для JSON есть интеграции с kotlinx.serialization, Jackson и Gson. Для XML, CBOR и ProtoBuf доступны модули kotlinx.serialization. Для другого формата, например YAML, можно зарегистрировать собственный `ContentConverter`. Поддержка YAML в конфигурации сервера сама по себе не добавляет конвертер тела HTTP.

Здесь нужен модуль `ktor-serialization-kotlinx-json` и плагин компилятора Kotlin Serialization, который генерирует сериализатор для `User`. Если клиент пришлёт дополнительное поле `nickname`, декодер пропустит его. Поле `id` остаётся обязательным, поскольку у него нет значения по умолчанию. Объект вместо числа в `id` и `null` в обязательной строке `name` также приводят к ошибке декодирования. [Форматы и зависимости Ktor Server](https://ktor.io/docs/server-serialization.html).

## Q13. (!) Как настраивается ContentNegotiation?

```text
Ktor 3.6.2. Для сериализуемого User зарегистрированы JSON- и XML-конвертеры.
POST /users/preview читает User через call.receive<User>() и возвращает тот же объект
через call.respond(user). Клиент отправляет JSON и хочет XML в ответе.
Какие два заголовка запроса ему нужны?
```

На входе `Content-Type` описывает формат присланных байтов. На выходе `Accept` перечисляет форматы, которые клиент готов прочитать. Эти заголовки действуют независимо. Например, клиент может прислать JSON и запросить XML в ответ.

```kotlin
install(ContentNegotiation) {
    json()
    xml()
}
routing {
    post("/users/preview") {
        val user = call.receive<User>()
        call.respond(user)
    }
}
```

Для примера нужны оба модуля конвертеров и сериализуемая модель из Q12. При `Content-Type: application/json` сервер читает JSON, а при `Accept: application/xml` кодирует результат в XML. Если API обещает 406 для неподдерживаемого формата ответа, закрепите это в контрактном тесте с конкретным типом ответа. У плагина есть отдельная настройка проверки соответствия заголовку `Accept`. [Настройки ContentNegotiation](https://api.ktor.io/ktor-server-content-negotiation/io.ktor.server.plugins.contentnegotiation/-content-negotiation-config/).

## Q14. (!) Как Ktor использует корутины?

```text
Ktor 3.6.2. GET /users/count выполняет executeQuery обычного JDBC-драйвера.
Вызов до двух секунд блокирует вызывающий поток. Как освободить поток обработки HTTP
на это время, сохранив JDBC-драйвер и возвращая тот же результат?
```

Обработчик маршрута выполняется в корутине. Когда клиент Ktor приостанавливает корутину в ожидании ответа, поток может выполнять другие обработчики. Синхронный вызов JDBC удерживает поток до возврата из драйвера, даже внутри функции с модификатором `suspend`.

```kotlin
get("/users/count") {
    val count = withContext(Dispatchers.IO) {
        dataSource.connection.use { connection ->
            connection.createStatement().use { statement ->
                statement.executeQuery("SELECT COUNT(*) FROM users").use { rows ->
                    rows.next()
                    rows.getLong(1)
                }
            }
        }
    }
    call.respondText(count.toString())
}
```

Здесь JDBC выполняется в пуле для блокирующих операций. Размер пула соединений по-прежнему ограничивает число одновременных запросов к БД. Для медленного SQL отдельно задают таймаут выполнения запроса. [Диспетчер Dispatchers.IO](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/-dispatchers/-i-o.html).

## Q15. (!) Что такое CoroutineScope у ApplicationCall?

```text
Ktor 3.6.2, Netty. Дочерняя корутина обработчика ждёт через delay.
Клиент закрыл соединение, и движок обнаружил разрыв до завершения обработчика.
Как связать отмену ожидания с разрывом именно этого запроса?
```

У `ApplicationCall` есть контекст корутины с `Job`. Когда этот контекст отменяется, отмена распространяется на дочерние корутины. Закрытие клиентского соединения по умолчанию позволяет обработчику продолжить работу. Начиная с Ktor 3.4 для длительных запросов можно включить отмену при отключении клиента.

```kotlin
install(HttpRequestLifecycle) {
    cancelCallOnClose = true
}
```

На CIO и Netty сервер может обнаружить разрыв во время обработки. У сервлетного движка ошибка может обнаружиться только при записи ответа. Отмена кооперативна. Приостанавливаемая функция вроде `delay` реагирует на неё, а долгому циклу вычислений нужны периодические вызовы `ensureActive()`. Для задания, которое должно пережить завершение запроса и перезапуск процесса, сохраните его в надёжной очереди до отправки подтверждения клиенту. [Жизненный цикл HTTP-запроса](https://ktor.io/docs/server-http-request-lifecycle.html) · [Kotlin Coroutines](../../programming-languages/kotlin/kotlin-coroutines-interview.md).

## Q16. Как применить структурную concurrency в эндпойнте?

```text
GET /dashboard возвращает ответ только после получения профиля и заказов.
fetchProfile() и fetchOrders() независимы и приостанавливаются с поддержкой отмены.
Ожидания должны перекрываться. IOException в любом вызове должна отменить второй.
Как запустить операции и собрать результат в обработчике Ktor 3.6.2?
```

Если ответ требует двух независимых результатов, запустите обе операции через `async` внутри `coroutineScope`. Дочерние корутины смогут ждать ввод-вывод одновременно. Ошибка одной операции, например `IOException`, отменяет соседнюю и выходит из области. Родитель дожидается завершения дочерних корутин, включая освобождение ресурсов.

```kotlin
get("/dashboard") {
    val dashboard = withTimeoutOrNull(2.seconds) {
        coroutineScope {
            val profile = async { fetchProfile() }
            val orders = async { fetchOrders() }
            Dashboard(profile.await(), orders.await())
        }
    } ?: return@get call.respond(HttpStatusCode.GatewayTimeout)
    call.respond(dashboard)
}
```

В примере оба источника обязательны и возвращают данные через отменяемые приостанавливаемые вызовы. Истечение общего таймаута во время ожидания даёт 504. В `supervisorScope` сбой дочерней корутины сам по себе не отменяет соседнюю. Если допустим неполный результат, обработайте конкретную ошибку источника в его дочерней операции и отразите пропуск в модели ответа. Если исключение выйдет из блока области при `await()`, область всё равно завершится с ошибкой. [Композиция приостанавливаемых функций](https://kotlinlang.org/docs/composing-suspending-functions.html).

## Q17. (!) Что такое Ktor Client и какие у него возможности?

```text
Ktor 3.6.2. JVM-сервис делает сотни GET в минуту к одному поставщику.
Движок поддерживает пул соединений, HTTP-клиент принадлежит приложению.
Как организовать создание, повторное использование и закрытие HttpClient?
```

Ktor Client отправляет HTTP-запросы из корутин. Общий код описывает URL, метод и тип тела. Сетевой обмен выполняет движок выбранной платформы. Для JSON у клиента своя версия плагина `ContentNegotiation` из пакета `io.ktor.client.plugins.contentnegotiation`.

```kotlin
val client = HttpClient(CIO) {
    expectSuccess = true
    install(ContentNegotiation) { json() }
}

suspend fun fetchUser(id: Long): User =
    client.get("https://api.example.com/users/$id").body()

suspend fun createUser(user: User): User =
    client.post("https://api.example.com/users") {
        contentType(ContentType.Application.Json)
        setBody(user)
    }.body()
```

Модель `User` из Q12 подходит для обоих направлений. При ответе 404 настройка `expectSuccess` приводит к исключению до попытки разобрать тело как пользователя. Клиент переиспользуют между вызовами, чтобы использовать открытые соединения. Владелец вызывает `client.close()` при завершении приложения. [Создание и настройка клиента](https://ktor.io/docs/client-create-and-configure.html).

## Q18. Какие client engines доступны?

```text
Ktor 3.6.2, Kotlin Multiplatform. Android использует OkHttp, iOS требует NSURLSession.
Запрос GET /prices и разбор ответа одинаковы на обеих платформах.
Где разместить код запроса и где выбрать движки?
```

Сначала определите целевую платформу и протокол. Например, на JVM клиенту могут одновременно понадобиться HTTP/2 для обычных запросов и WebSocket для событий. В Ktor 3.6.2 подойдут Java и OkHttp. У CIO есть WebSocket, у Apache5 есть HTTP/2, но каждый из этих двух движков покрывает только одно из требований.

| Движок | Пример применения |
|--------|-------------------|
| Java | Приложение на JVM использует HTTP-клиент JDK 11+. |
| OkHttp | Общий транспорт для JVM и Android. |
| Apache5 | JVM-сервис с настройками пула Apache HttpComponents 5. Старый Apache оставлен для совместимости. |
| CIO | Клиент на корутинах для нескольких платформ, использующий HTTP/1.1. |
| Darwin | Приложение на платформе Apple использует NSURLSession. |
| Curl | Нативное приложение использует libcurl. |
| Js | JavaScript-клиент отправляет запросы через fetch. |

В multiplatform-проекте функцию обращения к API можно оставить в `commonMain`. Конкретный движок и его параметры задают для каждой целевой платформы. [Платформы и возможности движков](https://ktor.io/docs/client-engines.html).

## Q19. (!) Как реализовать retry, timeout и logging в клиенте?

```text
Ktor Client 3.6.2, CIO. На одну операцию разрешено не более трёх сетевых
HTTP-отправок, включая исходную. Автоматические переходы по Location отключены.
Единственный источник повторов в клиенте и движке здесь HttpRequestRetry.
Повтор разрешён только для GET после 503. Ошибка транспорта завершает вызов.
Бюджет на весь отменяемый вызов составляет три секунды, включая паузы
между отправками и чтение тела. Как выполнить все ограничения вместе?
```

`maxRetries` задаёт число повторов после первой отправки. Чтобы уложиться в три отправки, оставляем два повтора. Переход по `Location` тоже потребовал бы отдельного запроса. Его отключаем в настройках клиента.

```kotlin
val client = HttpClient(CIO) {
    followRedirects = false
    install(HttpRequestRetry) {
        maxRetries = 2
        retryIf { request, response ->
            request.method == HttpMethod.Get &&
                response.status == HttpStatusCode.ServiceUnavailable
        }
        retryOnExceptionIf { _, _ -> false }
        constantDelay(millis = 100, randomizationMs = 0, respectRetryAfterHeader = false)
    }
    install(HttpTimeout) {
        connectTimeoutMillis = 500
        socketTimeoutMillis = 1_000
        requestTimeoutMillis = 2_000
    }
    install(Logging) {
        level = LogLevel.INFO
    }
    defaultRequest { url("https://api.example.com/") }
}

suspend fun fetchCatalog(): String = withTimeout(3.seconds) {
    client.get("catalog").bodyAsText()
}
```

Таймаут соединения ограничивает установление связи, сокетный таймаут ограничивает интервал без обмена данными. Таймаут запроса ограничивает одну попытку. Внешний `withTimeout(3.seconds)` охватывает отправки, паузы и чтение тела. `retryIf` переопределяет условия по ответу, а `retryOnExceptionIf` отдельно отключает повторы исключений, которые установленный плагин может повторять по умолчанию. Уровня INFO достаточно для метода, URL и статуса. Чувствительные данные в URL попадут в журнал даже при выключенном логировании заголовков. На уровне HEADERS используйте `sanitizeHeader` для закрытых значений.

Пусть `GET /catalog` возвращает 302 с `Location: /v2/catalog`, а новый адрес последовательно отдаёт 503, 503 и 200. Клиент выше получает 302 и читает тело этого ответа. Запросов к новому адресу нет. При автоматическом переходе и двух повторах на новом адресе получилось бы четыре отправки. [Перенаправления в Ktor](https://ktor.io/docs/client-redirect.html).

Если исходный адрес сразу отвечает 503, две паузы по 100 мс позволяют получить последовательность 503, 503, 200. Если заменить паузы на две паузы по две секунды, общий дедлайн прервёт ожидание до третьей отправки. У стандартной экспоненциальной задержки Ktor 3.6.2 базовые паузы составляют около одной и двух секунд, а `Retry-After` может удлинить ожидание. Для учебного примера паузы фиксированы и этот заголовок не учитывается. В реальном клиенте согласуйте это решение с контрактом поставщика. [Настройки повторов в исходниках 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-client-core-jvm/3.6.2/)

Если клиент потерял ответ на создание заказа, сервер уже мог сохранить заказ. Для безопасного повтора нужен согласованный ключ идемпотентности и серверная обработка, которая распознаёт повтор операции с этим ключом. [Повторы запросов](https://ktor.io/docs/client-request-retry.html) · [Таймауты по движкам](https://ktor.io/docs/client-timeout.html).

## Q20. (!) Какие схемы аутентификации поддерживает Ktor?

```text
Ktor 3.6.2. GET /me получает непрозрачный токен в Authorization: Bearer.
Действующая функция lookup проверяет срок и отзыв токена, затем возвращает пользователя
или null. Как подключить lookup к провайдеру api и защитить этот маршрут?
```

Плагин `Authentication` регистрирует именованные провайдеры. Для пары логин/пароль подходят Basic поверх HTTPS или форма входа. LDAP позволяет проверить учётные данные через каталог. Для существующей сессии есть провайдер session. Для токенов доступны bearer с пользовательской проверкой и jwt с проверкой подписи. Ktor также поддерживает Digest и делегирование входа через OAuth.

```kotlin
fun Application.configureAccess(lookupUser: suspend (String) -> UserIdPrincipal?) {
    install(Authentication) {
        bearer("api") {
            authenticate { credentials -> lookupUser(credentials.token) }
        }
    }
    routing {
        authenticate("api") {
            get("/me") {
                val user = requireNotNull(call.principal<UserIdPrincipal>())
                call.respondText(user.name)
            }
        }
    }
}
```

Здесь приложение передаёт функцию, которая проверяет непрозрачный токен и возвращает пользователя только для действующего токена. Провайдер защищает вложенный маршрут. Для чтения чужого профиля приложению понадобилась бы отдельная проверка прав. [Провайдеры аутентификации](https://ktor.io/docs/server-auth.html).

## Q21. (!) Как реализовать JWT-аутентификацию в Ktor?

```text
Ktor 3.6.2. API принимает JWT только с HS256 от издателя myapp для аудитории users.
У сервера есть доверенный секрет. Контракт требует присутствующий и действующий exp
и строковый username длиной хотя бы один символ. Пробелы учитываются,
даже если имя состоит только из них. Что проверить до выдачи principal и в каком порядке?
```

Провайдер `jwt` из модуля `ktor-server-auth-jwt` извлекает Bearer-токен. Здесь API принимает HS256 с доверенным секретом, конкретными издателем и аудиторией. Контракт требует срока действия и непустого имени пользователя. Секрет поступает из защищённой конфигурации приложения.

```kotlin
fun Application.configureSecurity() {
    val jwtSecret = environment.config.property("jwt.secret").getString()
    val jwtIssuer = environment.config.property("jwt.issuer").getString()
    val jwtAudience = environment.config.property("jwt.audience").getString()

    install(Authentication) {
        jwt("auth-jwt") {
            realm = "myapp"
            verifier(
                JWT.require(Algorithm.HMAC256(jwtSecret))
                    .withAudience(jwtAudience)
                    .withIssuer(jwtIssuer)
                    .build()
            )
            validate { credential ->
                if (credential.payload.expiresAt != null &&
                    !credential.payload.getClaim("username").asString().isNullOrEmpty()
                ) {
                    JWTPrincipal(credential.payload)
                } else null
            }
            challenge { _, _ ->
                call.respond(HttpStatusCode.Unauthorized, "Token expired or invalid")
            }
        }
    }
}

// Генерация токена
fun generateToken(username: String, jwtIssuer: String, jwtAudience: String, jwtSecret: String): String =
    JWT.create()
       .withIssuer(jwtIssuer)
       .withAudience(jwtAudience)
       .withClaim("username", username)
       .withExpiresAt(Date(System.currentTimeMillis() + 60_000))
       .sign(Algorithm.HMAC256(jwtSecret))
```

При `jwt.issuer = myapp` и `jwt.audience = users` проверяющий объект сверяет подпись, издателя, аудиторию и срок действия, если `exp` указан. В `validate` дополнительно требуем наличие срока и проверяем имя. При остальных верных данных `"Alice"` и `" "` дают `JWTPrincipal`. Пустая строка, число или отсутствие `username` приводят к ответу 401 на защищённом маршруте. Проверка `isNullOrBlank()` отклонила бы также строку из пробелов. [Проверка пустой строки в Kotlin](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.text/is-null-or-empty.html).

Маршрут подключает провайдер через `authenticate("auth-jwt")`. Токен выдаётся после проверки учётных данных. [JWT в Ktor](https://ktor.io/docs/server-jwt.html) · [Шпаргалка по JWT](../../security/jwt-interview.md).

## Q22. Как настраиваются CORS, CSRF и security-заголовки?

```text
Ktor 3.6.2. Фронтенд https://client.example.com отправляет PUT /profile
на https://api.example.com с cookie-сессией и Content-Type: application/json.
Браузер должен передавать доступную для запроса cookie и читать ответ.
Сервер должен проверять доверенное происхождение изменения до записи.
Как распределить эти проверки?
```

CORS задаёт браузеру правила доступа к ответам с другого origin. Например, фронтенду на `https://client.example.com` можно разрешить запросы к API с учётными данными. Для cookie-сессий отдельно защищают операции изменения состояния от CSRF. Плагин HSTS сообщает браузеру, что к сайту следует обращаться по HTTPS. Для этого сам сайт должен корректно обслуживать HTTPS.

```kotlin
// Для примера уже установлены обработка cookie-сессии "profile-session"
// и JSON-конвертер для ProfileUpdate.
install(CORS) {
    allowMethod(HttpMethod.Put)
    allowHeader(HttpHeaders.ContentType)
    allowHost("client.example.com", schemes = listOf("https"))
    allowCredentials = true
}

routing {
    authenticate("profile-session") {
        route("/profile") {
            install(CSRF) {
                allowOrigin("https://client.example.com")
            }
            put {
                val update = call.receive<ProfileUpdate>()
                saveProfileForCurrentUser(call, update)
                call.respond(HttpStatusCode.NoContent)
            }
        }
    }
}

install(DefaultHeaders) {
    header("X-Frame-Options", "DENY")
    header("X-Content-Type-Options", "nosniff")
}

install(HSTS) {
    maxAgeInSeconds = 365.days.inWholeSeconds
}
```

На фронтенде укажите `credentials: "include"` в `fetch`. Cookie должна подходить для адреса API и правил браузера. Для JSON-запроса `allowHeader(HttpHeaders.ContentType)` в Ktor 3.6.2 также включает поддержку несейфлистовых типов содержимого. Preflight и ответ на фактический запрос проверяются по CORS. Проверку происхождения перед изменением выполняет `CSRF` из `ktor-server-csrf` на ветке `/profile`.

При доверенном origin, действующей сессии и корректном JSON браузер может прочитать ответ 204. При отклонении по origin изменение не выполняется. Отдельный серверный тест для `PUT /profile` с действующей сессией, без `Origin` и `Referer`, проверяет ответ 400 от штатного обработчика CSRF и отсутствие записи. Preflight от недоверенного origin проверяют отдельно. Для типизированной схемы сессии есть `csrfProtection { allowOrigin("https://client.example.com") }`. В 3.6.2 типизированный API экспериментальный и требует `@OptIn(ExperimentalKtorApi::class)`. [CORS](https://ktor.io/docs/server-cors.html) · [Исходники CORS 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-cors-jvm/3.6.2/) · [Исходники CSRF 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-csrf-jvm/3.6.2/) · [Типизированная сессия](https://ktor.io/docs/server-typed-session-auth.html).

## Q23. (!) Как реализовать DI в Ktor?

```text
Ktor 3.6.2 с ktor-server-di. UserService принимает UserRepository в конструкторе,
а GET /users использует готовый UserService. Рабочая реализация читает БД,
в тесте тот же маршрут должен вернуть данные репозитория в памяти.
Как организовать регистрацию и в какой момент подключить подмену?
```

Сервису можно передать репозиторий через конструктор, а готовый сервис передать в функцию регистрации маршрутов. Сборку объектов также можно поручить штатному контейнеру Ktor. Он доступен с версии 3.2 в модуле `ktor-server-di`.

```kotlin
fun Application.module() {
    dependencies {
        provide<UserRepository> { UserRepositoryImpl() }
        provide<UserService> { UserService(resolve<UserRepository>()) }
    }
    val users: UserService by dependencies
    routing {
        get("/users") { call.respond(users.findAll()) }
    }
}
```

В примере `UserRepositoryImpl` реализует интерфейс `UserRepository`, а конструктор `UserService` принимает этот интерфейс. Регистрация задаёт способ создать объект. Разрешение по типу связывает его с потребителем. В тесте на место репозитория можно зарегистрировать реализацию в памяти. Если проект уже использует Koin, Kodein или Dagger, тот же конструктор можно использовать с его контейнером. [DI в Ktor](https://ktor.io/docs/server-dependency-injection.html).

Подмену зарегистрируйте по тому же ключу `UserRepository` в `testApplication` до вызова `module()` и до первого разрешения сервиса. Например, репозиторий в памяти с единственным пользователем `User(7, "Alice")` должен дать этот объект при `GET /users`. Если вместо явной фабрики указать `provide<UserService>(UserService::class)`, контейнер разрешит параметры конструктора через механизм создания по классу. Для ресурса, которым владеет контейнер, при остановке по умолчанию вызывается `AutoCloseable.close()`. Для своего протокола освобождения есть `cleanup`. [Тестирование с DI](https://ktor.io/docs/server-di-testing.html) · [Исходники DI 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-di-jvm/3.6.2/)

<a id="q24-что-выбрать--koin-или-ручное-внедрение-зависимостей"></a>

## Q24. Что выбрать, Koin или ручное внедрение зависимостей?

```text
Модуль Ktor 3.6.2 использует ручную сборку. UserService принимает UserRepository.
Рабочие маршруты зарегистрированы функцией Route.userRoutes(service: UserService).
Как прогнать тот же маршрут в тесте с репозиторием в памяти?
```

При ручном внедрении место сборки приложения создаёт `UserService(repository)` и передаёт сервис в функцию маршрутов. Так видно, откуда берётся каждая зависимость, а тест может вызвать ту же функцию со своей реализацией.

```kotlin
fun Route.userRoutes(service: UserService) {
    get("/users") { call.respond(service.findAll()) }
}
```

Если несколько модулей приложения уже собираются через Koin, провайдер сервиса удобно зарегистрировать рядом с провайдером репозитория. Подключите `koin-ktor` и передайте полученный экземпляр в ту же функцию маршрутов.

```kotlin
val usersModule = module {
    single<UserRepository> { UserRepositoryImpl() }
    single { UserService(get()) }
}

fun Application.module() {
    install(Koin) { modules(usersModule) }
    val service by inject<UserService>()
    routing { userRoutes(service) }
}
```

`single` переиспользует один экземпляр в контейнере, `factory` создаёт экземпляр при каждом разрешении. Для выбора важны сроки жизни объектов и уже принятый в проекте способ сборки.

При ручной сборке владелец пула создаёт его при запуске и закрывает при остановке приложения. Тест с репозиторием в памяти пользуется теми же маршрутами и обходится без пула. Для ресурса, созданного через Koin, отдельно настройте освобождение при завершении его области жизни. Если нужен только контейнер для модулей Ktor, рассмотрите также штатный вариант из Q23.

## Q25. Как организовать конфигурацию (application.conf)?

```hocon
# application.conf. Ktor 3.6.2, запуск через EngineMain.
ktor.deployment.port = 8080
ktor.deployment.port = ${?PORT}
database.url = ${DATABASE_URL}

# Обе переменные отсутствуют. Других источников этих ключей нет.
# Остальные параметры запуска валидны. Как разрешатся подстановки?
# Откроется ли порт?
```

При запуске через `EngineMain` сервер читает файл конфигурации из ресурсов. В HOCON путь `ktor.deployment.port` задаёт порт, а `ktor.application.modules` перечисляет функции запуска. Свои свойства приложение читает через `environment.config`.

```hocon
ktor {
    deployment {
        port = 8080
        port = ${?PORT}
    }
    application.modules = [ com.example.ApplicationKt.module ]
}
jwt {
    secret = ${JWT_SECRET}
    issuer = "myapp"
    audience = "users"
}
database.url = ${DATABASE_URL}
```

Без `PORT` правило подстановки сохраняет 8080. Если `DATABASE_URL` тоже отсутствует, разрешение конфигурации прерывается и движок не открывает порт. В расширенном примере `JWT_SECRET` также обязателен. [Правила подстановки HOCON](https://github.com/lightbend/config/blob/main/HOCON.md#substitutions). Прочитанный через `environment.config.property("jwt.secret").getString()` секрет используют для настройки провайдера. Для файла `application.yaml` понадобится модуль `ktor-server-config-yaml`. [Конфигурация сервера](https://ktor.io/docs/server-configuration-file.html).

## Q26. Как работать с переменными окружения и профилями?

```text
Ktor 3.6.2. Запуск через EngineMain, оба файла существуют, прочие настройки
валидны, переопределений из окружения и командной строки нет.

base.conf:
    ktor.deployment.port = 8080
    catalog.timeoutMs = 700

prod.conf:
    ktor.deployment.port = 9090

java -jar app.jar -config=base.conf -config=prod.conf

На каком порту запустится сервер и какое значение увидит код для catalog.timeoutMs?
```

Для одного параметра достаточно переменной окружения. Например, с конфигурацией из Q25 команда `PORT=9090 java -jar app.jar` запускает сервер на порту 9090, если обязательные переменные уже заданы. Имя переменной задаёт подстановка в файле.

Если различается несколько параметров, передайте файлы при запуске через `EngineMain`.

```bash
java -jar app.jar -config=base.conf -config=prod.conf
```

Оба указанных файла должны существовать по этим путям. Ktor объединяет их слева направо. Если порт указан в обоих, значение берётся из `prod.conf`. В данном запуске порт будет 9090, а `catalog.timeoutMs` сохранит значение 700. В этой схеме роль профиля выполняет сам выбор файлов и порядок их передачи. `EngineMain` не активирует профили Spring по имени файла. Ключи также могут поступать из поддерживаемых переменных окружения и аргументов `-P:`, поэтому пример явно исключает такие переопределения. [Параметры командной строки EngineMain](https://ktor.io/docs/server-configuration-file.html#command-line).

[Реализация слияния в CommandLine.kt, Ktor 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-core-jvm/3.6.2/)

## Q27. (!) Как тестировать Ktor-приложения?

```kotlin
// Ktor 3.6.2. Фрагмент теста рабочего GET /users с фикстурой в памяти.
application { userModule { listOf(User(7, "Alice")) } }
val response = client.get("/users")

// Контракт требует 200, application/json и массив ровно из одного объекта.
// Объект должен содержать только числовой id: 7 и строковый name: "Alice".
// Как проверить весь HTTP-ответ, включая отсутствие лишних полей?
```

В `testApplication` тестовый движок передаёт запрос обработчику внутри процесса. Подключите модуль с рабочими маршрутами, а данные задайте через тестовую зависимость. В примере модуль `userModule` принимает функцию загрузки пользователей, устанавливает серверный JSON-конвертер и отдаёт её результат по `GET /users`.

```kotlin
fun Application.userModule(load: suspend () -> List<User>) {
    install(ContentNegotiation) { json() }
    routing { get("/users") { call.respond(load()) } }
}

@Test
fun returnsUsers() = testApplication {
    application { userModule { listOf(User(7, "Alice")) } }
    val response = client.get("/users")
    assertEquals(HttpStatusCode.OK, response.status)
    assertEquals(ContentType.Application.Json, response.contentType()?.withoutParameters())
    val expected = Json.parseToJsonElement("""[{"id":7,"name":"Alice"}]""")
    assertEquals(expected, Json.parseToJsonElement(response.bodyAsText()))
}
```

Сравнение деревьев JSON обнаружит лишнее поле, пропущенного пользователя или изменение типа `id`. Порядок полей объекта и пробелы не влияют на результат. Здесь у клиента читают текст. Если тест сам отправляет Kotlin-объект через `setBody`, создайте клиента через `createClient` и установите клиентский JSON-конвертер. Для проверки TLS или разрыва TCP-соединения потребуется запуск с настоящим сетевым движком. [Тестирование Ktor Server](https://ktor.io/docs/server-testing.html).

## Q28. Чем `testApplication` отличается от `withTestApplication`?

```text
Ktor 1.x: withTestApplication загружал рабочий модуль, а handleRequest(GET, "/users")
проверял статус и тело ответа. После перехода на Ktor 3.x тест не собирается.
Как перенести проверку того же маршрута внутри процесса?
```

В Ktor 1.x тесты использовали `withTestApplication` и `handleRequest`. В Ktor 2.x появился `testApplication`. В Ktor 3.0 старый API удалён. При переносе подключите нужный модуль в `application { ... }`, отправьте запрос через тестовый клиент и прочитайте статус и тело из `HttpResponse`.

Например, проверку `response.content` после `handleRequest(HttpMethod.Get, "/users")` переносите на результат `client.get("/users")` с вызовом `bodyAsText()`, как в Q27. В тестовом клиенте доступен обычный API запросов Ktor, но транспорт передаёт запрос тестовому движку внутри процесса. [Руководство по миграции на Ktor 3](https://ktor.io/docs/migrating-3.html).

## Q29. (!) Когда выбирать Ktor вместо Spring Boot?

```text
Сервер уже использует Spring Data, Spring Batch и проверки Actuator.
Новому приложению нужен общий HTTP-клиент для Android и iOS.
Команда предлагает перенести сервер на Ktor ради этого клиента.
Какие части решения оценить и какие затраты сравнить?
```

Выбор зависит от того, какие части приложения команде предстоит сопровождать. Для Kotlin-сервиса с несколькими HTTP-маршрутами и существующими библиотеками доступа к данным в Ktor можно явно собрать модуль, передать зависимости в маршруты и протестировать их через `testApplication`. Общий HTTP-клиент для Android и iOS можно написать на Ktor Client при любом серверном стеке.

Для сервиса с существующей инфраструктурой Spring Data, Batch и Actuator оцените стоимость переноса репозиториев, фоновых заданий и эксплуатационных проверок. Ограничение на холодный старт проверяют запуском собранных приложений с рабочими зависимостями и измерением времени до первого успешного запроса. Для выбора важна разница в конкретном сценарии команды. [Spring Boot](../spring/spring-boot-interview.md).

## Q30. (!) Как сделать Ktor production-ready: метрики, healthcheck, graceful shutdown?

```text
Экземпляр Ktor 3.6.2 отвечает по HTTP, пока загружает локальный справочник.
Загрузка занимает около 40 секунд, без справочника бизнес-запросы обслуживать нельзя.
Какие ответы должны получать liveness и readiness до и после успешной загрузки,
чтобы оркестратор сохранил процесс и отправлял запросы только готовому экземпляру?
```

Плагину Micrometer и обработчику сбора метрик нужен один экземпляр реестра. Тогда запрос к служебному маршруту отдаст метрики, в которые пишет плагин.

```kotlin
val prometheus = PrometheusMeterRegistry(PrometheusConfig.DEFAULT)
install(MicrometerMetrics) { registry = prometheus }
routing {
    get("/metrics") { call.respondText(prometheus.scrape()) }
    get("/live") { call.respondText("ok") }
}
```

Ответ `/live` показывает, что процесс способен обработать запрос. Готовность принимать трафик проверяют отдельно. Например, пока обязательный локальный справочник загружается, `/ready` может возвращать 503, а после успешной загрузки 200. Вызов недоступной внешней БД из liveness-пробы может вызвать бесполезные перезапуски здоровых экземпляров.

Для остановки экземпляр выводят из балансировки и отдельно дают движку время на завершение уже принятых запросов. Например, для Netty с `EngineMain` в Ktor 3.6.2 задайте `ktor.deployment.shutdownGracePeriod = 2000` и `ktor.deployment.shutdownTimeout = 5000`. Оба значения в миллисекундах. Бюджет оркестратора должен учитывать и вывод из балансировки, и остановку движка. Срок загрузки справочника относится к readiness при старте.

На стенде проверьте, что после вывода из балансировки новые запросы идут на другие экземпляры, а уже принятый запрос с достаточным временем успевает вернуть полный ответ. Во втором прогоне удерживайте обработчик дольше бюджета остановки. Полный ответ в этом случае не гарантирован. Измеряйте и исход HTTP-запроса, и время выхода процесса. [Исходники движка Netty 3.6.2](https://repo.maven.apache.org/maven2/io/ktor/ktor-server-netty-jvm/3.6.2/). [Настройка движка](https://ktor.io/docs/server-configuration-file.html) · [Метрики Micrometer](https://ktor.io/docs/server-metrics-micrometer.html).

<a id="q31-что-быстрее--ktor-или-spring-webflux"></a>

## Q31. Что быстрее, Ktor или Spring WebFlux?

```text
Две реализации GET /orders/{id}, на Ktor и Spring WebFlux, читают заказ из БД
и возвращают одинаковый JSON. Требуются p99 ≤ 200 мс и доля ошибок < 0,1%.
Для каждой версии на каждой ступени берём все запросы, начатые за интервал
измерения после прогрева. Доля ошибок равна числу запросов без корректного
ответа в срок, включая таймауты, делённому на число всех этих запросов.
Для p99 измеряем время до ответа или таймаута у той же группы.
Как сопоставить максимальное устойчивое число успешных ответов в секунду
при этих ограничениях?
```

Для сравнения задайте одинаковую работу. Например, обе реализации получают заказ из одного и того же набора данных, обращаются к одной тестовой зависимости с заданной задержкой и возвращают одинаковый JSON. Уравняйте лимиты CPU и памяти, версию JVM, параметры соединений, таймауты и режим TLS.

Дождитесь ответа или таймаута для каждого запроса ступени. При 10 ошибках на 10 000 запросов доля равна 0,1%. Строгий порог уже нарушен. При 0 ошибках на 10 000 запросов доля равна 0%. Если запросов не было, нет наблюдений для доли ошибок и p99. Такую ступень повторите.

После прогрева увеличивайте частоту входящих запросов ступенями. Для каждой ступени фиксируйте число успешных ответов в секунду, p95 и p99 задержки, долю ошибок и загрузку ресурсов. Если p99 растёт, а CPU свободен, проверьте ожидание соединения с БД и задержку зависимости. Для каждой версии возьмите наибольшее устойчивое число успешных ответов в секунду на ступени, где p99 не превышает 200 мс и ошибок меньше 0,1%. Суммарное число завершений, включая ошибки, не отражает выполнение этого контракта. Тест пустого маршрута измеряет другой сценарий и сам по себе не предсказывает время ответа за заказом. [Spring WebFlux](../spring/spring-webflux-interview.md).

## Q32. (!) Какие минусы у Ktor?

```text
SQL-сервис переносится со Spring Boot на Ktor. JDBC и пул из 12 соединений сохраняются.
Стартер предоставлял транзакции, проверки готовности и метрики.
Что включить в оценку переноса, чтобы сохранить эти гарантии?
```

Основная стоимость для команды возникает там, где она сама выбирает и связывает компоненты. Например, для SQL-сервиса понадобятся пул соединений, библиотека доступа к данным и границы транзакций. Можно использовать существующие JDBC, Hibernate или Exposed. Для блокирующего драйвера потребуется ограничить параллелизм с учётом размера пула.

Состав плагинов, правила доступа, readiness и метрики также входят в контракт приложения. Если организация уже поддерживает эти настройки в стартере Spring Boot, сравните стоимость эквивалентного модуля Ktor и его сопровождения. При обновлении старого проекта учитывайте версию: штатный DI появился в 3.2, а старый тестовый API удалён в 3.0. Для каждого изменения полезен проверяемый сценарий, например запрос к закрытому маршруту без учётных данных или остановка во время обработки запроса.

## See also

- [Spring Boot](../spring/spring-boot-interview.md)
- [Spring WebFlux](../spring/spring-webflux-interview.md)
- [Spring MVC](../spring/spring-mvc-interview.md)
- [Kotlin](../../programming-languages/kotlin/kotlin-interview.md)
- [Kotlin Coroutines](../../programming-languages/kotlin/kotlin-coroutines-interview.md)
- [DSL в Kotlin](../../programming-languages/kotlin/kotlin-dsl-interview.md)
- [Сериализация в Kotlin](../../programming-languages/kotlin/kotlin-serialization-interview.md)
- [Quarkus](quarkus-interview.md)
- [Micronaut](micronaut-interview.md)
- [Vert.x](vertx-interview.md)
- [JWT](../../security/jwt-interview.md)
- [OAuth2](../../security/oauth2-interview.md)
- [Микросервисы](../../architecture/microservices-interview.md)
- [Spring Boot Actuator](../spring/spring-boot-actuator-interview.md)
- [Spring AOP](../spring/spring-aop-interview.md)
- [Spring Batch](../spring/spring-batch-interview.md)
