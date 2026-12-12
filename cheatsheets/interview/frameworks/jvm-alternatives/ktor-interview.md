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

Ktor позволяет писать HTTP-серверы и клиенты на Kotlin. На сервере модуль приложения регистрирует маршруты и плагины. На клиенте общий код описывает запросы, а движок для конкретной платформы выполняет сетевой обмен. Например, Android и iOS могут использовать один класс клиента каталога товаров и разные транспортные движки.

Обработчик маршрута может приостановить корутину до получения ответа от другого сервиса. В это время поток может выполнять другую работу. Вызов блокирующего JDBC-драйвера занимает поток до возврата из драйвера даже внутри обработчика с поддержкой корутин. При выборе модели доступа к БД учитывайте число доступных потоков и соединений.

Примеры ориентированы на Ktor 3.6.2. В материалах по Ktor 1.x расширения называются features, с версии 2.0 используется термин plugins. [История версий Ktor](https://ktor.io/docs/releases.html)

## Q2. (!) Чем Ktor отличается от Spring Boot?

В Ktor разработчик собирает приложение из модулей, маршрутов и плагинов. Например, для JSON API он выбирает сериализатор и регистрирует его в ContentNegotiation. В Spring Boot набор зависимостей и настройки приложения влияют на то, какие компоненты создаст автоконфигурация. В обоих случаях конфигурацию можно изменить явно.

Для Kotlin-сервиса с несколькими обработчиками удобно передать зависимости в функции маршрутов. Если нужен контейнер, в Ktor с версии 3.2 доступен модуль `ktor-server-di`. В Spring Boot жизненным циклом компонентов управляет Spring ApplicationContext. Для сервиса со Spring Data и Spring Batch стоит учесть, какие интеграции команда уже умеет сопровождать. [DI в Ktor](https://ktor.io/docs/server-dependency-injection.html)

Если выбор зависит от холодного старта, сравните одну прикладную операцию в одинаковых условиях. Например, измерьте время от запуска контейнера до первого успешного запроса с чтением из БД при одинаковом лимите памяти. Размер артефакта и время старта зависят от состава зависимостей, JVM и упаковки.

## Q3. (!) Какие движки (engines) поддерживает Ktor?

Движок принимает соединения и передаёт запросы приложению. На JVM доступны Netty, Jetty, Tomcat и CIO. ServletApplicationEngine позволяет развернуть приложение в servlet-контейнере. CIO поддерживает также другие платформы, в том числе Kotlin/Native. Сначала уточните платформу, способ развёртывания и протокол на участке между клиентом и приложением.

Например, для прямого подключения по HTTP/2 к JVM-сервису подходят Netty, Jetty и Tomcat при соответствующей конфигурации. Серверный CIO в Ktor 3.6.2 поддерживает HTTP/1.x. Если HTTP/2 завершается на reverse proxy, протокол соединения от прокси до Ktor определяют отдельно. [Платформы и протоколы серверных движков](https://ktor.io/docs/server-engines.html)

Один модуль можно передать разным фабрикам движка. Например, выражение `embeddedServer(Netty, port = 8080, module = Application::module)` создаёт сервер для уже определённого модуля. При выборе CIO понадобится соответствующая зависимость и фабрика `CIO`. Пропускную способность проверяют на собственном обработчике с реальными размерами ответов и уровнем параллелизма.

## Q4. Как создать простейшее Ktor-приложение?

В Gradle-проекте с Kotlin/JVM, репозиторием Maven Central и плагином `application` подключите ядро и движок одной версии. В этом примере точка входа находится в файле `src/main/kotlin/example/Application.kt`.

```kotlin
// build.gradle.kts
dependencies {
    val ktorVersion = "3.6.2"
    implementation("io.ktor:ktor-server-core-jvm:$ktorVersion")
    implementation("io.ktor:ktor-server-netty-jvm:$ktorVersion")
}

application {
    mainClass.set("example.ApplicationKt")
}
```

```kotlin
package example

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

## Q6. (!) Какие основные plugins существуют?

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

## Q7. Как написать собственный plugin?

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

## Q8. (!) Как работает маршрутизация в Ktor?

В блоке `routing` Ktor строит дерево условий выбора обработчика. Вложенный `route` задаёт общий префикс, а `get` и `post` ограничивают HTTP-метод. В примере сервис пользователей передан в модуль, а JSON-конвертер установлен для чтения и записи объектов.

```kotlin
routing {
    get("/users") { call.respond(userService.findAll()) }

    post("/users") {
        val user = call.receive<User>()
        userService.save(user)
        call.respond(HttpStatusCode.Created, user)
    }

    route("/api/v1") {
        get("/health") { call.respondText("OK") }

        route("/users") {
            get { call.respond(userService.findAll()) }
            get("{id}") {
                val id = call.parameters["id"]?.toLongOrNull()
                    ?: return@get call.respond(HttpStatusCode.BadRequest)
                val user = userService.findById(id)
                    ?: return@get call.respond(HttpStatusCode.NotFound)
                call.respond(user)
            }
        }
    }
}
```

Для `GET /api/v1/users/42` обработчик проверяет идентификатор и обращается к сервису. Нечисловой сегмент даёт 400, отсутствие пользователя с корректным идентификатором даёт 404. Content-Type участвует в выборе ветви, когда маршрут содержит соответствующее условие. Само объявление `post("/users")` такого ограничения не задаёт. [Маршрутизация Ktor](https://ktor.io/docs/server-routing.html)

## Q9. (!) Какие виды параметров и вложенных маршрутов поддерживает routing DSL?

Шаблон `/items/{id}` требует один сегмент, а необязательный последний сегмент `{lang?}` можно пропустить. Звёздочка в `/files/*` соответствует одному сегменту. Именованный tailcard `{path...}` собирает оставшиеся сегменты, поэтому из `/files/reports/2026/may` можно извлечь список из трёх элементов. Для группы маршрутов можно задать общее условие по заголовку или обернуть группу в `authenticate`.

```kotlin
routing {
    // Path параметры
    get("/items/{id}") {
        val id = call.parameters["id"]
    }

    // Именованный tailcard
    get("/files/{path...}") {
        val path = call.parameters.getAll("path")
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

При `GET /users/42` обработчик вернёт `user=42 page=1`. При `GET /users/42?page=oops` он вернёт 400. Для поиска по нескольким меткам `?tag=ktor&tag=kotlin` вызовите `call.request.queryParameters.getAll("tag")`. Заголовок читают отдельно, например через `call.request.header("Accept-Language")`.

Способ чтения тела выбирают по контракту. Для объекта JSON с настроенным конвертером используют `call.receive<User>()`, для строки используют `call.receiveText()`, а для полей URL-encoded формы используют `call.receiveParameters()`. Это три самостоятельных сценария обработки входящего тела. [Обработка запросов](https://ktor.io/docs/server-requests.html)

## Q11. Что такое type-safe routing через @Resource?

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

При построении ссылки в Kotlin компилятор проверит тип аргумента `id`. Внешний клиент может прислать произвольную строку, поэтому поведение при некорректном URL проверяют запросом в тесте. Для нескольких стабильных маршрутов обычный DSL требует меньше объявлений. Общая модель ресурса особенно удобна для Kotlin-клиента и сервера, которые вместе меняют контракт. [Типизированные ресурсы](https://ktor.io/docs/server-resources.html)

## Q12. (!) Какие сериализаторы поддерживает Ktor?

Плагин `ContentNegotiation` связывает тип содержимого HTTP с конвертером. Для JSON есть интеграции с kotlinx.serialization, Jackson и Gson. Для XML, CBOR и ProtoBuf доступны модули kotlinx.serialization. Для другого формата, например YAML, можно зарегистрировать собственный `ContentConverter`. Поддержка YAML в конфигурации сервера сама по себе не добавляет конвертер тела HTTP.

```kotlin
@Serializable
data class User(val id: Long, val name: String)

install(ContentNegotiation) {
    json(Json { ignoreUnknownKeys = true })
}
```

Здесь нужен модуль `ktor-serialization-kotlinx-json` и плагин компилятора Kotlin Serialization, который генерирует сериализатор для `User`. Если клиент пришлёт дополнительное поле `nickname`, декодер пропустит его. Поле `id` остаётся обязательным, поскольку у него нет значения по умолчанию. [Форматы и зависимости Ktor Server](https://ktor.io/docs/server-serialization.html).

## Q13. (!) Как настраивается ContentNegotiation?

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

У `ApplicationCall` есть контекст корутины с `Job`. Когда этот контекст отменяется, отмена распространяется на дочерние корутины. Закрытие клиентского соединения по умолчанию позволяет обработчику продолжить работу. Начиная с Ktor 3.4 для длительных запросов можно включить отмену при отключении клиента.

```kotlin
install(HttpRequestLifecycle) {
    cancelCallOnClose = true
}
```

На CIO и Netty сервер может обнаружить разрыв во время обработки. У сервлетного движка ошибка может обнаружиться только при записи ответа. Отмена кооперативна. Приостанавливаемая функция вроде `delay` реагирует на неё, а долгому циклу вычислений нужны периодические вызовы `ensureActive()`. Для задания, которое должно пережить завершение запроса и перезапуск процесса, сохраните его в надёжной очереди до отправки подтверждения клиенту. [Жизненный цикл HTTP-запроса](https://ktor.io/docs/server-http-request-lifecycle.html) · [Kotlin Coroutines](../../programming-languages/kotlin/kotlin-coroutines-interview.md).

## Q16. Как применить структурную concurrency в эндпойнте?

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

В примере оба источника обязательны и возвращают данные через отменяемые приостанавливаемые вызовы. Истечение общего таймаута во время ожидания даёт 504. Если отсутствие заказов допустимо при недоступности одного сервиса, обработайте конкретную ошибку этого сервиса в его дочерней операции и явно представьте неполный результат в модели ответа. [Композиция приостанавливаемых функций](https://kotlinlang.org/docs/composing-suspending-functions.html).

## Q17. (!) Что такое Ktor Client и какие у него возможности?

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

Для чтения каталога допустим повтор GET после временного ответа 503. Ограничим его двумя дополнительными попытками с растущей задержкой. У этого клиента исключение транспорта завершает вызов. Так поведение при исключениях тоже задано явно.

```kotlin
val client = HttpClient(CIO) {
    install(HttpRequestRetry) {
        maxRetries = 2
        retryIf { request, response ->
            request.method == HttpMethod.Get &&
                response.status == HttpStatusCode.ServiceUnavailable
        }
        retryOnExceptionIf { _, _ -> false }
        exponentialDelay()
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
```

Таймаут соединения ограничивает установление связи, сокетный таймаут ограничивает интервал без обмена данными. Таймаут запроса ограничивает одну попытку. Если пользовательский сценарий должен уложиться в три секунды вместе с задержками и чтением тела, оберните весь вызов в `withTimeout(3.seconds)`. Уровня INFO достаточно для метода, URL и статуса. Чувствительные данные в URL попадут в журнал даже при выключенном логировании заголовков. На уровне HEADERS используйте `sanitizeHeader` для закрытых значений.

Если клиент потерял ответ на создание заказа, сервер уже мог сохранить заказ. Для безопасного повтора нужен согласованный ключ идемпотентности и серверная обработка, которая распознаёт повтор операции с этим ключом. [Повторы запросов](https://ktor.io/docs/client-request-retry.html) · [Таймауты по движкам](https://ktor.io/docs/client-timeout.html).

## Q20. (!) Какие схемы аутентификации поддерживает Ktor?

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
                    !credential.payload.getClaim("username").asString().isNullOrBlank()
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

Маршрут подключает провайдер через `authenticate("auth-jwt")`. Токен выдаётся после проверки учётных данных. [JWT в Ktor](https://ktor.io/docs/server-jwt.html) · [Шпаргалка по JWT](../../security/jwt-interview.md).

## Q22. Как настраиваются CORS, CSRF и security-заголовки?

CORS задаёт браузеру правила доступа к ответам с другого origin. Например, фронтенду на `https://client.example.com` можно разрешить запросы к API с учётными данными. Для cookie-сессий отдельно защищают операции изменения состояния от CSRF. Плагин HSTS сообщает браузеру, что к сайту следует обращаться по HTTPS. Для этого сам сайт должен корректно обслуживать HTTPS.

```kotlin
install(CORS) {
    allowMethod(HttpMethod.Options)
    allowMethod(HttpMethod.Put)
    allowMethod(HttpMethod.Delete)
    allowHeader(HttpHeaders.Authorization)
    allowHost("client.example.com", schemes = listOf("https"))
    allowCredentials = true
}

install(DefaultHeaders) {
    header("X-Frame-Options", "DENY")
    header("X-Content-Type-Options", "nosniff")
}

install(HSTS) {
    maxAgeInSeconds = 365.days.inWholeSeconds
}
```

Для маршрута с cookie-сессией подключите штатный модуль `ktor-server-csrf` и задайте доверенный origin. У типизированной схемы session для этого есть блок `csrfProtection { allowOrigin("https://client.example.com") }`. Политику CORS и проверку изменения состояния тестируют отдельно. [CSRF в сессионной аутентификации](https://ktor.io/docs/server-typed-session-auth.html) · [Настройка CORS](https://ktor.io/docs/server-cors.html).

## Q23. (!) Как реализовать DI в Ktor?

Сервису можно передать репозиторий через конструктор, а готовый сервис передать в функцию регистрации маршрутов. Сборку объектов также можно поручить штатному контейнеру Ktor. Он доступен с версии 3.2 в модуле `ktor-server-di`.

```kotlin
fun Application.module() {
    dependencies {
        provide<UserRepository> { UserRepositoryImpl() }
        provide<UserService> { UserService(resolve<UserRepository>()) }
    }
    val users by dependencies.resolve<UserService>()
    routing {
        get("/users") { call.respond(users.findAll()) }
    }
}
```

В примере `UserRepositoryImpl` реализует интерфейс `UserRepository`, а конструктор `UserService` принимает этот интерфейс. Регистрация задаёт способ создать объект. Разрешение по типу связывает его с потребителем. В тесте на место репозитория можно зарегистрировать реализацию в памяти. Если проект уже использует Koin, Kodein или Dagger, тот же конструктор можно использовать с его контейнером. [DI в Ktor](https://ktor.io/docs/server-dependency-injection.html).

<a id="q24-что-выбрать--koin-или-ручное-внедрение-зависимостей"></a>

## Q24. Что выбрать, Koin или ручное внедрение зависимостей?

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

`single` переиспользует один экземпляр в контейнере, `factory` создаёт экземпляр при каждом разрешении. Для выбора важны сроки жизни объектов и уже принятый в проекте способ сборки. Если нужен только контейнер для модулей Ktor, рассмотрите также штатный вариант из Q23.

## Q25. Как организовать конфигурацию (application.conf)?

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

Без `PORT` сохраняется 8080. Для `JWT_SECRET` и `DATABASE_URL` подстановка обязательна, поэтому при отсутствии значения конфигурация не загрузится. Прочитанный через `environment.config.property("jwt.secret").getString()` секрет используют для настройки провайдера. Для файла `application.yaml` понадобится модуль `ktor-server-config-yaml`. [Конфигурация сервера](https://ktor.io/docs/server-configuration-file.html).

## Q26. Как работать с переменными окружения и профилями?

Для одного параметра достаточно переменной окружения. Например, с конфигурацией из Q25 команда `PORT=9090 java -jar app.jar` запускает сервер на порту 9090, если обязательные переменные уже заданы. Имя переменной задаёт подстановка в файле.

Если различается несколько параметров, передайте файлы при запуске через `EngineMain`.

```bash
java -jar app.jar -config=config-base.conf -config=config-prod.conf
```

Оба указанных файла должны существовать по этим путям. Ktor объединяет их слева направо. Если порт указан в обоих, значение берётся из `config-prod.conf`. Параметры, заданные только в базовом файле, сохраняются. Это позволяет явно выбрать настройки среды при запуске одного и того же JAR. [Параметры командной строки EngineMain](https://ktor.io/docs/server-configuration-file.html#command-line).

## Q27. (!) Как тестировать Ktor-приложения?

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

В Ktor 1.x тесты использовали `withTestApplication` и `handleRequest`. В Ktor 2.x появился `testApplication`. В Ktor 3.0 старый API удалён. При переносе подключите нужный модуль в `application { ... }`, отправьте запрос через тестовый клиент и прочитайте статус и тело из `HttpResponse`.

Например, проверку `response.content` после `handleRequest(HttpMethod.Get, "/users")` переносите на результат `client.get("/users")` с вызовом `bodyAsText()`, как в Q27. В тестовом клиенте доступен обычный API запросов Ktor, но транспорт передаёт запрос тестовому движку внутри процесса. [Руководство по миграции на Ktor 3](https://ktor.io/docs/migrating-3.html).

## Q29. (!) Когда выбирать Ktor вместо Spring Boot?

Выбор зависит от того, какие части приложения команде предстоит сопровождать. Для Kotlin-сервиса с несколькими HTTP-маршрутами и существующими библиотеками доступа к данным в Ktor можно явно собрать модуль, передать зависимости в маршруты и протестировать их через `testApplication`. Общий HTTP-клиент для Android и iOS можно написать на Ktor Client при любом серверном стеке.

Для сервиса с существующей инфраструктурой Spring Data, Batch и Actuator оцените стоимость переноса репозиториев, фоновых заданий и эксплуатационных проверок. Ограничение на холодный старт проверяют запуском собранных приложений с рабочими зависимостями и измерением времени до первого успешного запроса. Для выбора важна разница в конкретном сценарии команды. [Spring Boot](../spring/spring-boot-interview.md).

## Q30. (!) Как сделать Ktor production-ready: метрики, healthcheck, graceful shutdown?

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

При запуске через EngineMain параметры `ktor.deployment.shutdownGracePeriod` и `shutdownTimeout` задают интервалы остановки в миллисекундах. Согласуйте их с периодом завершения процесса в оркестраторе. На проверочном стенде начните длительный запрос, исключите экземпляр из балансировки и отправьте сигнал завершения. Проверьте результат запроса и время выхода процесса. [Настройка движка](https://ktor.io/docs/server-configuration-file.html) · [Метрики Micrometer](https://ktor.io/docs/server-metrics-micrometer.html).

<a id="q31-что-быстрее--ktor-или-spring-webflux"></a>

## Q31. Что быстрее, Ktor или Spring WebFlux?

Для сравнения задайте одинаковую работу. Например, обе реализации получают заказ из одного и того же набора данных, обращаются к одной тестовой зависимости с заданной задержкой и возвращают одинаковый JSON. Уравняйте лимиты CPU и памяти, версию JVM, параметры соединений, таймауты и режим TLS.

После прогрева увеличивайте частоту входящих запросов ступенями. Для каждой ступени фиксируйте число успешных ответов в секунду, p95 и p99 задержки, долю ошибок и загрузку ресурсов. Если p99 растёт, а CPU свободен, проверьте ожидание соединения с БД и задержку зависимости. Сравнение пропускной способности имеет смысл при одинаковых ограничениях на задержку и ошибки. Тест пустого маршрута измеряет другой сценарий и сам по себе не предсказывает время ответа за заказом. [Spring WebFlux](../spring/spring-webflux-interview.md).

## Q32. (!) Какие минусы у Ktor?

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
