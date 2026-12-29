---
title: "Вопросы на собеседовании: DSL в Kotlin"
description: "Полный набор вопросов по Kotlin DSL — lambda с receiver, @DslMarker, type-safe builders, Gradle Kotlin DSL, Exposed, Ktor, kotlinx.html, context receivers, scope-функции, infix, operator overloading, реальные паттерны"
tags:
  - interview
  - programming-languages
  - kotlin-dsl-interview
  - kotlin
  - dsl
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "DSL в Kotlin"
  - "Kotlin DSL interview"
  - "Kotlin DSL собеседование"
prerequisites:
  - "[[kotlin-dsl]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `DSL` в `Kotlin`

Ответы по созданию **Domain-Specific Language** в `Kotlin` — `type-safe builders`, lambda с receiver, `@DslMarker`, `Gradle Kotlin DSL`, `Exposed`, `Ktor`, `context receivers`, scope-функции и реальные паттерны. На собеседованиях часто спрашивают про механизм lambda с receiver, ограничение scope через `@DslMarker`, конкретные DSL из экосистемы (`Gradle`, `Ktor`, `Exposed`) и отличия от обычного fluent API.

Примеры языка относятся к Kotlin/JVM 2.4.10 без экспериментальных флагов, если в условии не указано иное. В Q21–Q23 скрипты исполняет Gradle 8.9 со встроенным Kotlin 1.9.23. Отдельно указаны версии Ktor, Exposed и kotlinx.coroutines.

## Полезные ссылки

### Официальная документация

- [Type-Safe Builders](https://kotlinlang.org/docs/type-safe-builders.html) — официальная документация Kotlin по type-safe builders
- [Lambda with Receiver](https://kotlinlang.org/docs/lambdas.html#function-literals-with-receiver) — спецификация lambda с receiver
- [Scope Functions](https://kotlinlang.org/docs/scope-functions.html) — `apply`, `with`, `run`, `let`, `also`
- [Gradle Kotlin DSL Primer](https://docs.gradle.org/current/userguide/kotlin_dsl.html) — руководство по Gradle Kotlin DSL
- [Exposed Wiki](https://github.com/JetBrains/Exposed/wiki) — документация ORM-фреймворка Exposed
- [Ktor Routing](https://ktor.io/docs/routing-in-ktor.html) — маршрутизация в Ktor

### Baeldung

- [Building DSLs in Kotlin — Baeldung](https://www.baeldung.com/kotlin/dsl) — построение type-safe DSL: lambda с receiver, builders
- [Kotlin DSL for Gradle — Baeldung](https://www.baeldung.com/kotlin/gradle-dsl) — использование Kotlin DSL вместо Groovy в Gradle
- [Spring Security with Kotlin DSL — Baeldung](https://www.baeldung.com/kotlin/spring-security-dsl) — конфигурация Spring Security через Kotlin DSL
- [HTML Builder in Kotlin — Baeldung](https://www.baeldung.com/kotlin/html-generation) — kotlinx.html DSL для генерации HTML

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Receiver-ы, маркеры и методы**
- [Q1. (!) Внешний и вложенный receiver DSL пометили разными `@DslMarker`-аннотациями. Почему свойство внешнего receiver-а по-прежнему доступно внутри?](#q1)
- [Q2. (!) После настройки `@DslMarker` внутри вложенного блока написали `this@server.host = ...`. Почему это обращение к внешнему receiver-у разрешено?](#q2)
- [Q3. Почему внутри DSL-блока вызывается метод builder-класса, а не одноимённая extension-функция с той же сигнатурой?](#q3)

**Сборка объекта и состояние builder-а**
- [Q4. (!) Почему функция сборки вернула `Boolean` от последнего выражения DSL-блока вместо собранного объекта?](#q4)
- [Q5. Почему при повторном использовании одного builder-объекта настройка первого результата оказалась во втором?](#q5)
- [Q6. (!) Почему изменение builder-а после `build()` изменило уже возвращённый объект?](#q6)
- [Q7. Обязательное поле builder-а объявлено через `lateinit`, но его не заполнили. Почему ошибка возникла при чтении результата, а не при сборке?](#q7)

**Нелокальный возврат и выбор receiver-а**
- [Q8. Почему `return` внутри lambda, переданной `inline`-функции, завершил вызывающую функцию?](#q8)
- [Q9. Почему extension-функция для базового типа вызывается вместо extension-функции для фактического подтипа?](#q9)
- [Q10. У вложенной lambda с receiver нет свойства `host`, а общий `@DslMarker` не скрывает внешний receiver. Почему обращение к `host` меняет внешний объект?](#q10)

**Inline и reified**
- [Q11. (!) Почему компилятор запрещает сохранить обычный inline lambda-параметр в поле?](#q11)
- [Q12. Почему компилятор запретил вызвать lambda-параметр `inline`-функции из анонимного объекта?](#q12)
- [Q13. (!) В builder-е оставили `noinline` lambda-параметр. Почему после добавления `inline` число созданных объектов lambda не уменьшилось?](#q13)
- [Q14. Обобщённая функция-обёртка пытается вызвать `inline reified`-проверку со своим типом `T`, но компилятор отклоняет вызов. Почему?](#q14)

**Инфиксные вызовы и операторы**
- [Q15. Почему выражение `a shl 1 + 2` даёт не тот результат, который ожидают при чтении слева направо?](#q15)
- [Q16. (!) У объекта есть `invoke(() -> Unit)` и `invoke(Builder.() -> Unit)`. Почему вызов `obj { println("ok") }` неоднозначен?](#q16)
- [Q17. Во вложенном DSL-блоке нет своего `unaryPlus`, а внешний receiver доступен. Почему оператор добавил элемент во внешнюю коллекцию?](#q17)

**Копирование, порядок действий и замыкания**
- [Q18. (!) У элемента списка вызвали `items[i].copy(...)`, но результат не записали обратно. Почему значение в списке не изменилось?](#q18)
- [Q19. Почему перестановка двух вызовов в type-safe builder компилируется, но нарушает поведение при выполнении?](#q19)
- [Q20. Почему отложенная lambda увидела новое значение изменённой переменной вместо значения при создании?](#q20)

**Gradle Kotlin DSL**
- [Q21. (!) Проверка в теле `build.gradle.kts` сработала при запуске посторонней задачи. Почему она выполнилась, хотя эта задача её не вызывает?](#q21)
- [Q22. Почему после применения Gradle-плагина через `apply(plugin = ...)` в `build.gradle.kts` недоступны type-safe accessors?](#q22)
- [Q23. (!) Почему после `plugins { id(...) apply false }` в том же build-скрипте нет type-safe accessors плагина?](#q23)

**Маршруты и плагины Ktor**
- [Q24. Почему Ktor выбрал маршрут с литеральным сегментом, хотя маршрут с `{param}` объявлен раньше?](#q24)
- [Q25. Почему маршрут с дополнительным сегментом, вложенный в `{param...}`, не получает запросы с этим сегментом?](#q25)
- [Q26. Почему плагин Ktor, установленный внутри одного маршрута, не обрабатывает соседние маршруты?](#q26)

**Exposed, транзакции и параметры SQL**
- [Q27. `Query` из Exposed создали внутри `transaction {}`, а итерировать начали после выхода из блока. Почему чтение завершилось ошибкой?](#q27)
- [Q28. Сколько SELECT выполнит Exposed DAO при выборке трёх задач и обходе их владельцев?](#q28)
- [Q29. (!) Почему подстановка параметра в SQL через конкатенацию строки изменила результат запроса?](#q29)

**Корутины, повторный вызов и проверка полей**
- [Q30. DSL принимает обычную `Builder.() -> Unit` lambda. Почему после `launch` блок продолжил работу, не дождавшись suspend-вызова?](#q30)
- [Q31. Почему повторное применение DSL-блока дважды добавило записи в общий список?](#q31)
- [Q32. Почему builder с незаданным обязательным параметром собрал объект без ошибки, а сбой случился при использовании?](#q32)

**Аргументы по умолчанию, вывод типов и строковые ключи**
- [Q33. Почему при вызове функции с trailing lambda пропущенный параметр получил значение по умолчанию?](#q33)
- [Q34. В `buildList { add(Cat()); add(Dog()) }` компилятор принимает оба подкласса `Animal`. Почему тип списка не фиксируется по первому элементу?](#q34)
- [Q35. Почему опечатка в строковом ключе `operator set` не была обнаружена при компиляции DSL?](#q35)

**DSL-маркеры и контекстные параметры**
- [Q36. Почему `@DslMarker` на функции builder-а не скрыл внешний receiver во вложенном блоке?](#q36)
- [Q37. В Kotlin/JVM 2.4.10 старый режим context receivers недоступен. Как записать зависимость от `Logger` на актуальном синтаксисе?](#q37)

**Свойства JVM, Java builder и валидация**
- [Q38. Почему `val Config.token get() = UUID.randomUUID()` возвращает новое значение при каждом чтении?](#q38)
- [Q39. Валидационный DSL создаёт новые scope для вложенных блоков и вызывается часто. Откуда берутся дополнительные объекты, если builder-функции не `inline`?](#q39)

**Границы внутреннего DSL**
- [Q40. Почему внутренний Kotlin DSL не может добавить синтаксис, которого нет в Kotlin?](#q40)

---

<a id="q1"></a>

## Q1. (!) Внешний и вложенный receiver DSL пометили разными `@DslMarker`-аннотациями. Почему свойство внешнего receiver-а по-прежнему доступно внутри?

```kotlin
@DslMarker annotation class ServerDsl
@DslMarker annotation class TlsDsl

@ServerDsl class Server { var host = "localhost" }
@TlsDsl class Tls { var enabled = false }

fun main() {
    val server = Server().apply {
        Tls().apply { host = "edge.example" }
    }
    println(server.host)
}
```

Оба присваивания и чтения работают с обычными объектами. Компилятор сравнивает маркеры неявных receiver-ов по типу аннотации: `ServerDsl` и `TlsDsl` образуют разные группы. У `Tls` нет `host`, поэтому вызов setter-а разрешается через внешний `Server`. Если пометить оба класса одним маркером, неявное обращение к `Server` внутри `Tls` станет ошибкой компиляции. [Kotlin, type-safe builders](https://kotlinlang.org/docs/type-safe-builders.html#scope-control-dslmarker)

**Domain-Specific Language** (DSL) — язык, заточенный под конкретную предметную область, а не под универсальное программирование. Ключевое разделение проходит по тому, отдельный это язык или код на хост-языке:

- **Внешний DSL** – самостоятельный язык со своим синтаксисом и парсером (SQL, CSS, регулярные выражения). Синтаксис проверяет его собственный инструмент, например SQL-анализатор в IDE или проверка миграций в CI.
- **Внутренний DSL** (embedded DSL) — DSL, построенный средствами хост-языка. В `Kotlin` это обычный код, организованный так, что читается как декларативное описание: конфигурация, разметка, маршруты, тестовые сценарии. Парсер не нужен — компилятор `Kotlin` сам разбирает и проверяет конструкцию.

```kotlin
// Внутренний DSL — это обычный Kotlin
html {
    body {
        p { +"Hello, World!" }
    }
}

// Внешний DSL — отдельный язык
// SELECT * FROM users WHERE active = true
```

**Почему внутренний DSL в `Kotlin` выигрывает:**

- **Типобезопасность** – компилятор проверяет структуру в пределах ограничений, которые выразил автор DSL.
- **IDE-поддержка** — автодополнение, навигация и рефакторинг работают «из коробки», потому что это обычный код.
- **Нет отдельного разбора во время выполнения**: исходник разбирает компилятор Kotlin. У объектов и вызовов самого DSL остаётся стоимость.
- **Полная мощь языка** — внутри DSL-блоков доступны условия, циклы и переменные `Kotlin`.

<a id="q2"></a>

## Q2. (!) После настройки `@DslMarker` внутри вложенного блока написали `this@server.host = ...`. Почему это обращение к внешнему receiver-у разрешено?

```kotlin
@DslMarker annotation class ServerDsl
@ServerDsl class Server { var host = "localhost" }
@ServerDsl class Tls { var enabled = false }

fun main() {
    val config = Server().apply server@{
        Tls().apply { this@server.host = "edge.example" }
    }
    println(config.host)
}
```

```mermaid
graph TD
    A["Server.apply, метка server"] --> B["Tls.apply"]
    B --> C["this@server.host = edge.example"]
```

В примере сменится `host` объекта `Server`. Метка `server` указывает на receiver внешней lambda. Общий маркер блокирует неявный выбор этого receiver-а из внутреннего блока, а обращение `this@server` явно выбирает его. То же свойство можно менять через обычную ссылку, переданную в блок или захваченную в замыкании. [Kotlin, scope control](https://kotlinlang.org/docs/type-safe-builders.html#scope-control-dslmarker)

**Lambda с receiver** — lambda-выражение, у которого есть неявный `this`, указывающий на объект-receiver. Тип записывается как `T.() -> R` (читается: «функция на `T`, возвращающая `R`»).

```kotlin
// Обычная lambda
val greet: (String) -> String = { name -> "Hello, $name" }

// Lambda с receiver — this указывает на StringBuilder
val build: StringBuilder.() -> Unit = {
    append("Hello, ")  // вызываем метод через неявный this
    append("World!")
}

val result = StringBuilder().apply(build).toString()
```

Это основа DSL потому, что внутри блока методы и свойства receiver-а вызываются **без префикса** — `this` подставляется неявно. Так создаётся контекст «внутри этого блока мы находимся в объекте типа `T`», и вложенные `html { body { } }` читаются как разметка, а не как цепочка вызовов.

```mermaid
graph TD
    A["config { }"] -->|"receiver = Config"| B["this = Config()"]
    B --> C["host = 'localhost'"]
    B --> D["port = 8080"]
    B --> E["ssl { }"]
    E -->|"receiver = SslConfig"| F["this = SslConfig()"]
    F --> G["enabled = true"]
    F --> H["certPath = '/certs'"]
```

**Чем отличается от extension-функции.** Extension-функция объявляется как `fun T.name()`, а lambda с receiver — как значение типа `T.() -> Unit`. Оба дают неявный `this`, но lambda с receiver передаётся как аргумент: именно это и позволяет вложить один DSL-блок в другой.

<a id="q3"></a>

## Q3. Почему внутри DSL-блока вызывается метод builder-класса, а не одноимённая extension-функция с той же сигнатурой?

```kotlin
class Builder { fun mode() = "member" }
fun Builder.mode() = "extension"
fun configure(block: Builder.() -> String) = Builder().block()

fun main() = println(configure { mode() })
```

В показанном блоке mode() печатает `"member"`. Для одного receiver-а применимый член имеет приоритет над extension. Запись `this.mode()` выбирает того же кандидата. Если член принимает другой набор аргументов и неприменим, это правило само по себе вызов extension не запрещает. [Kotlin, extensions](https://kotlinlang.org/docs/extensions.html#extensions-are-resolved-statically)

Ни одно средство не делает DSL в одиночку — читаемость возникает из их сочетания. Lambda с receiver задаёт контекст, extension-функции добавляют в него методы, `@DslMarker` ограничивает scope, операторы и infix убирают синтаксический шум.

Вот ключевые механизмы:

| Средство | Роль в DSL | Пример |
|----------|-----------|--------|
| Lambda с receiver (`T.() -> Unit`) | Вложенные контексты | `html { body { } }` |
| Extension-функции | Расширение API без наследования | `fun Tag.div(init: Div.() -> Unit)` |
| Extension properties | Контекстные свойства | `val Context.currentUser` |
| `@DslMarker` | Ограничение scope | Запрет `head { head { } }` |
| Operator overloading | Синтаксический сахар | `+"text"`, `config["key"]` |
| Infix-функции | Читаемые пары | `x shouldBe 42` |
| Именованные аргументы | Читаемые параметры | `div(class = "card")` |
| Default-аргументы | Опциональные параметры | `fun port(p: Int = 8080)` |
| `inline` | Встраивание подходящих блоков | `inline fun html(...)` |
| Trailing lambda | Вынос блока за скобки | `route("/api") { get { } }` |

<a id="q4"></a>

## Q4. (!) Почему функция сборки вернула `Boolean` от последнего выражения DSL-блока вместо собранного объекта?

```kotlin
class Config(var port: Int = 0)
fun <R> configure(block: Config.() -> R) = Config().run(block)

val result = configure {
    port = 443
    port in 1..65535
}
```

```mermaid
graph TD
    A["Config"] --> B["configure: Config.() -> R"]
    B --> C["Блок: присваивание port, затем проверка диапазона"]
```

Тип результата `configure` выводится как `Boolean`, значение равно `true`. Сигнатура `Config.() -> R` передаёт тип результата блока в `run`, который возвращает этот результат. Для точки входа, возвращающей сам `Config`, подойдёт явный тип `Config`, блок `Config.() -> Unit` и `Config().apply(block)`. Если нужен отдельный объект результата, после `apply` вызывают `build()`. [Kotlin, scope functions](https://kotlinlang.org/docs/scope-functions.html#function-selection)

В HTML-builder точка входа принимает `HTML.() -> Unit`, а метод `body` принимает `Body.() -> Unit`. Типы receiver-ов ограничивают доступные операции, а общий DSL-маркер ограничивает неявный доступ к внешним receiver-ам.

```mermaid
graph TD
    A["html { }"] --> B["HTML"]
    B -->|"head { }"| C["Head"]
    B -->|"body { }"| D["Body"]
    C -->|"title { }"| E["Title"]
    D -->|"div { }"| F["Div"]
    D -->|"p { }"| G["P"]
    F -->|"+text"| H["TextElement"]
```

**Как это устроено.** Классы представляют узлы (`HTML`, `Body`, `Div`); каждый хранит список дочерних элементов и методы для добавления потомков. Метод-потомок делает три вещи: принимает lambda с receiver типа дочернего узла, создаёт его экземпляр, вызывает на нём lambda и добавляет узел в коллекцию родителя:

```kotlin
interface Element

@DslMarker annotation class HtmlDsl

@HtmlDsl
abstract class Tag(val name: String) : Element {
    val children = mutableListOf<Element>()

    protected fun <T : Element> initTag(tag: T, init: T.() -> Unit): T {
        tag.init()          // Инициализация через lambda с receiver
        children.add(tag)   // Добавление в дерево
        return tag
    }
}

class HTML : Tag("html") {
    fun head(init: Head.() -> Unit) = initTag(Head(), init)
    fun body(init: Body.() -> Unit) = initTag(Body(), init)
}

class Body : Tag("body") {
    fun div(init: Div.() -> Unit) = initTag(Div(), init)
    fun p(init: P.() -> Unit) = initTag(P(), init)
}

class Head : Tag("head")
class Div : Tag("div")
class P : Tag("p")
```

```kotlin
fun html(init: HTML.() -> Unit): HTML = HTML().apply(init)
```

**Что сказать на интервью.** Главное — показать понимание механики: каждый вложенный блок это вызов метода на receiver-е, который создаёт дочерний узел, инициализирует его через lambda и подвешивает в дерево родителя. Внешне похоже на разметку, под капотом — обычные вызовы функций.

Точка входа держится на `apply` именно потому, что он возвращает сам receiver, тогда как `run`, `with` и `let` отдают наружу значение последнего выражения блока — и завершающая проверка вроде `isValid()` подменит собранный объект своим `Boolean`.

<a id="q5"></a>

## Q5. Почему при повторном использовании одного builder-объекта настройка первого результата оказалась во втором?

```kotlin
data class Server(val host: String, val port: Int)
class Builder {
    var host = "localhost"
    var port = 8080
    fun build() = Server(host, port)
}
private val builder = Builder()
fun server(init: Builder.() -> Unit) = builder.apply(init).build()

val first = server { host = "edge.example" }
val second = server { port = 443 }
```

Оба результата получают `host = "edge.example"`. Во втором вызове `port` меняется на 443, а `host` остаётся от первого вызова. `Server` в примере хранит собственные значения, поэтому первый результат сохраняет порт 8080. Чтобы настройки сборок были независимы, создавайте `Builder` внутри `server`. Общий экземпляр добавил бы ещё и гонку между параллельными вызовами.

Любой type-safe builder собирается по одной и той же схеме из четырёх шагов.

Разберём её на DSL для конфигурации сервера:

```kotlin
// 1. Определяем классы-контексты
data class Server(val host: String, val port: Int, val ssl: SslSettings?)
data class SslSettings(val enabled: Boolean, val certPath: String, val keyPath: String)

@ServerDsl
class ServerConfig {
    var host = "localhost"
    var port = 8080
    private var _ssl: SslConfig? = null

    fun ssl(init: SslConfig.() -> Unit) {
        _ssl = SslConfig().apply(init)
    }

    fun build(): Server = Server(host, port, _ssl?.let {
        SslSettings(it.enabled, it.certPath, it.keyPath)
    })
}

@ServerDsl
class SslConfig {
    var enabled = false
    var certPath = ""
    var keyPath = ""
}

// 2. Определяем @DslMarker
@DslMarker
annotation class ServerDsl

// 3. Точка входа
fun server(init: ServerConfig.() -> Unit): Server {
    return ServerConfig().apply(init).build()
}

// 4. Использование
val myServer = server {
    host = "0.0.0.0"
    port = 443
    ssl {
        enabled = true
        certPath = "/etc/ssl/cert.pem"
        keyPath = "/etc/ssl/key.pem"
    }
}
```

**Итого, четыре шага:**

1. Создать классы-контексты с нужными свойствами (`var host`) и методами вложенных блоков (`fun ssl`).
2. Пометить их `@DslMarker`, чтобы изолировать scope вложенных receiver-ов.
3. Написать top-level функцию-точку входа (`fun server`), которая создаёт контекст, применяет к нему lambda и вызывает `build()`.
4. Использовать DSL — свойства задаются как присваивания, подконфигурации как вложенные блоки.

<a id="q6"></a>

## Q6. (!) Почему изменение builder-а после `build()` изменило уже возвращённый объект?

```kotlin
data class Config(val tags: List<String>)
class Builder {
    private val tags = mutableListOf<String>()
    fun tag(value: String) { tags += value }
    fun build() = Config(tags)
}
val builder = Builder().apply { tag("api") }
val config = builder.build()
fun updateBuilder() { builder.tag("canary") }
```

После `updateBuilder()` список `config.tags` равен `["api", "canary"]`. Тип List ограничивает операции через ссылку `config.tags`, но backing list у `Config` и `Builder` один. `build()` может передать `tags.toList()`, чтобы отделить состав списка. Если в списке лежат изменяемые элементы, такой снимок по-прежнему разделяет ссылки на элементы. См. также [коллекции в Kotlin](kotlin-collections-interview.md).

Мета-аннотация `kotlin.DslMarker` входит в стандартные импорты Kotlin. Ею помечают свою аннотацию, которую затем применяют к классам-контекстам DSL. [Kotlin API, DslMarker](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-dsl-marker/) Она решает проблему **утечки scope**. По умолчанию во вложенной lambda с receiver могут быть доступны методы внешних receiver-ов, и DSL начинает принимать бессмысленные конструкции.

```kotlin
// БЕЗ @DslMarker — компилируется, но бессмысленно
html {
    body {
        head { }  // Вызывает html.head() — ошибка логики!
    }
}
```

С `@DslMarker` компилятор ограничивает видимость: если два receiver-а помечены одним маркером, из вложенной lambda виден только **ближайший** из них. Доступ к внешнему остаётся, но требует явного `this@label` — и это уже осознанное действие, а не случайность:

```kotlin
@DslMarker
annotation class HtmlDsl

@HtmlDsl
abstract class Tag(val name: String) { ... }

// Теперь компилятор запретит:
html {
    body {
        head { }  // ❌ Ошибка компиляции!
        this@html.head { }  // ✅ Явный доступ — если действительно нужен
    }
}
```

Маркер объявляется один раз, а все аннотированные им классы образуют группу с контролируемым scope. Подклассы наследуют маркер автоматически — пометить достаточно базовый `Tag`, и правило распространится на все его наследники.

<a id="q7"></a>

## Q7. Обязательное поле builder-а объявлено через `lateinit`, но его не заполнили. Почему ошибка возникла при чтении результата, а не при сборке?

```kotlin
class Builder {
    lateinit var host: String
    fun build() = Server(this)
}
class Server(private val builder: Builder) {
    val host: String get() = builder.host
}
val server = Builder().build()
fun address() = server.host
```

```mermaid
graph TD
    A["Builder"] -->|"build()"| B["Server"]
    B -->|"позже"| C["address()"]
```

`Builder.build()` передаёт ссылку на `Builder` и до `host` не обращается. Первый вызов `address()` до присваивания вызывает getter `lateinit` и выбрасывает `UninitializedPropertyAccessException`. Если `build()` напрямую читает `host` для конструктора результата, сбой произойдёт уже при сборке. Удобнее потребовать `host` параметром или проверить его в `build()` и передать готовое значение. [Kotlin, lateinit](https://kotlinlang.org/docs/properties.html#late-initialized-properties-and-variables)

**Без `@DslMarker`** действует стандартное правило разрешения имён: компилятор ищет метод сначала в ближайшем receiver, а не найдя — поднимается по цепочке внешних receiver-ов. Поэтому внутри `body { }` доступны методы и `Body`, и `HTML`, и любого охватывающего контекста — отсюда и утечка.

**С `@DslMarker`** поведение меняется: если два receiver-а помечены одним маркером, видимым остаётся только **самый внутренний** из них, а внешние одноимённого маркера затеняются.

```mermaid
graph TB
    subgraph "Без @DslMarker"
        A1["html { }"] -->|"this = HTML"| B1["body { }"]
        B1 -->|"this = Body + HTML"| C1["div { }"]
        C1 -->|"this = Div + Body + HTML"| D1["head { } ← доступен!"]
    end
    subgraph "С @DslMarker"
        A2["html { }"] -->|"this = HTML"| B2["body { }"]
        B2 -->|"this = Body только"| C2["div { }"]
        C2 -->|"this = Div только"| D2["head { } ← ❌ ошибка"]
    end
```

Аннотацию можно применить на уровне класса или на уровне типа в сигнатуре функции:

```kotlin
// На уровне класса — все подклассы наследуют
@HtmlDsl abstract class Tag(val name: String)

// Для варианта с аннотацией на типе добавьте AnnotationTarget.TYPE.
fun html(init: @HtmlDsl HTML.() -> Unit): HTML = HTML().apply(init)
```

Мета-аннотация `@DslMarker` применяется к объявлению аннотации. Для собственной аннотации значимы применения к классу или интерфейсу, использованию типа и typealias. Если объявление маркера допускает `FUNCTION` или `PROPERTY`, применение к функции или свойству само по себе видимость receiver-а не меняет.

<a id="q8"></a>

## Q8. Почему `return` внутри lambda, переданной `inline`-функции, завершил вызывающую функцию?

```kotlin
inline fun configure(block: () -> Unit) = block()

fun start(enabled: Boolean): String {
    configure {
        if (!enabled) return "skipped"
        println("configuring")
    }
    return "started"
}
```

`start(false)` вернёт `"skipped"` сразу. Обычный `inline`-параметр допускает нелокальный return из именованной функции start. `return@configure` вышел бы только из lambda и позволил бы выполнить оставшуюся часть start. У `noinline` и `crossinline` такой нелокальный return недоступен. [Kotlin, non-local returns](https://kotlinlang.org/docs/inline-functions.html#non-local-jump-expressions)

Перегрузка операторов в `Kotlin` задаёт поведение `+`, `-`, `[]`, `in`, `()` для своих типов. В DSL её применяют, чтобы убрать синтаксический шум: вместо `add(...)` или `put(...)` пишут привычный символ, и блок читается ближе к естественному языку.

**`unaryPlus` — добавление текста в builder:**

```kotlin
abstract class TagWithText(name: String) : Tag(name) {
    operator fun String.unaryPlus() {
        children.add(TextElement(this))
    }
}

// Использование: div { +"Hello, World!" }
```

**`get`/`set` — доступ к конфигурации:**

```kotlin
class Config {
    private val map = mutableMapOf<String, Any>()

    operator fun get(key: String): Any? = map[key]
    operator fun set(key: String, value: Any) { map[key] = value }
}

// Использование: config["host"] = "localhost"
```

**`contains` — проверка принадлежности:**

```kotlin
class RoleSet {
    private val roles = mutableSetOf<String>()
    operator fun contains(role: String) = role in roles
    fun add(role: String) { roles.add(role) }
}

// Использование: if ("admin" in roles) { ... }
```

**`rangeTo` — диапазоны в DSL:**

```kotlin
data class Version(val major: Int, val minor: Int) : Comparable<Version> { ... }
operator fun Version.rangeTo(other: Version) = VersionRange(this, other)

// Использование: Version(1,0)..Version(2,0)
```

**Эмпирическое правило.** Оператор должен быть семантически уместен: `+` для добавления контента читается интуитивно, а вот произвольная перегрузка (`-` как «удалить», `*` как «повторить») заставляет читателя лезть в документацию и только вредит DSL.

<a id="q9"></a>

## Q9. Почему extension-функция для базового типа вызывается вместо extension-функции для фактического подтипа?

```kotlin
open class Route
class AdminRoute : Route()

fun Route.kind() = "route"
fun AdminRoute.kind() = "admin"

fun describe(route: Route) = route.kind()
val result = describe(AdminRoute())
```

describe возвращает `"route"`: внутри неё выражение route имеет тип Route. При вызове `AdminRoute().kind()` виден тип AdminRoute и выбирается другая extension. Smart cast мог бы изменить статический тип выражения в конкретной ветке. Переопределённый member, в отличие от этих top-level extension, выбирается по фактическому классу. [Kotlin, extensions](https://kotlinlang.org/docs/extensions.html#extensions-are-resolved-statically)

**`invoke` convention** — если у класса определён `operator fun invoke(...)`, его экземпляр можно вызывать как функцию: `obj(args)` разворачивается в `obj.invoke(args)`. В DSL это позволяет «вызвать» объект-билдер или синглтон, передав ему путь и конфигурирующую lambda.

```kotlin
class RouteBuilder {
    private val routes = mutableListOf<Route>()

    operator fun invoke(path: String, init: RouteConfig.() -> Unit) {
        routes.add(RouteConfig(path).apply(init).build())
    }

    fun build(): List<Route> = routes.toList()
}

// Использование
val routes = RouteBuilder()
routes("/api/users") {
    method = GET
    handler = { listUsers() }
}
routes("/api/orders") {
    method = POST
    handler = { createOrder() }
}
```

Другой сценарий — объект-синглтон как «вызываемая функция»:

```kotlin
object Query {
    operator fun invoke(table: String, init: QueryBuilder.() -> Unit): SqlQuery {
        return QueryBuilder(table).apply(init).build()
    }
}

// Использование: Query("users") { where("active = true") }
```

**Компромисс.** `invoke` делает DSL лаконичнее, но и рискованнее: строка `routes("/api") { }` выглядит как обычный вызов функции, хотя `routes` — это объект. Применяйте, когда семантика «вызова» очевидна из контекста, иначе читатель не поймёт, что перед ним.

<a id="q10"></a>

## Q10. У вложенной lambda с receiver нет свойства `host`, а общий `@DslMarker` не скрывает внешний receiver. Почему обращение к `host` меняет внешний объект?

```kotlin
class Server { var host = "localhost" }
class Tls { var enabled = false }

val config = Server().apply {
    Tls().apply {
        enabled = true
        host = "edge.example"
    }
}
```

Внутренний receiver `Tls` предоставляет enabled, внешний `Server` предоставляет `host`. У второго name lookup доходит до доступного внешнего receiver-а. Один общий маркер можно задать обоим классам, их общему базовому типу или обоим типам lambda с receiver. Если доступ к `Server` внутри блока нужен осознанно, явная ссылка делает это видимым. [Kotlin, overload resolution](https://kotlinlang.org/spec/overload-resolution.html#receivers)

**Инфиксная функция** (`infix fun`) вызывается без точки и скобок: `a to b` вместо `a.to(b)`. За счёт этого пара «значение—действие» читается как фраза на английском, что особенно ценно в тестах и конфигурации.

Требования жёсткие: это member- или extension-функция, ровно один параметр, без `vararg` и без default-значений.

```kotlin
// Тестовый DSL (Kotest-стиль)
infix fun <T> T.shouldBe(expected: T) {
    if (this != expected) throw AssertionError("Expected $expected but was $this")
}

infix fun <T> T.shouldNotBe(unexpected: T) {
    if (this == unexpected) throw AssertionError("Should not be $unexpected")
}

// Использование
result shouldBe 42
name shouldNotBe ""
```

```kotlin
// Конфигурационный DSL
class PermissionBuilder {
    val permissions = mutableListOf<Pair<String, String>>()

    infix fun String.can(action: String) {
        permissions.add(this to action)
    }
}

fun permissions(init: PermissionBuilder.() -> Unit) =
    PermissionBuilder().apply(init)

// Использование
permissions {
    "admin" can "delete"
    "editor" can "write"
    "viewer" can "read"
}
```

**Когда применять.** Инфикс особенно хорош для assertion-ов в тестах (`result shouldBe 42`) и пар ключ-значение (`"admin" can "delete"`). Но злоупотреблять не стоит: `a plus b` читается хуже привычного `a + b`, а длинные цепочки инфиксов без скобок требуют помнить правила приоритета.

<a id="q11"></a>

## Q11. (!) Почему компилятор запрещает сохранить обычный inline lambda-параметр в поле?

```kotlin
class Registry { var action: (() -> Unit)? = null }

inline fun install(registry: Registry, block: () -> Unit) {
    registry.action = block
}
```

Присваивание отклоняется: обычный `inline`-параметр разрешено вызывать в теле функции и передавать в подходящие `inline`-параметры, но нельзя использовать как сохраняемое значение. Здесь подходит `noinline` или обычная функция без `inline`. `crossinline` позволяет захватить параметр в обёртку, но прямое присваивание самого параметра по-прежнему запрещено. [Kotlin, спецификация inline](https://kotlinlang.org/spec/declarations.html#inlining)

Scope-функции `Kotlin` — `apply`, `with`, `run`, `let`, `also` — это, по сути, готовые DSL-примитивы из stdlib.

Каждая принимает lambda (с receiver или без) и задаёт контекст выполнения; различаются они двумя осями: как доступен объект (`this` или `it`) и что функция возвращает (сам объект или результат lambda):

| Функция | Receiver (`this`) | Аргумент (`it`) | Возвращает | DSL-роль |
|---------|-------------------|------------------|------------|----------|
| `apply` | да | нет | `this` | Конфигурация объекта |
| `with` | да | нет | результат lambda | Работа с объектом |
| `run` | да | нет | результат lambda | Инициализация + вычисление |
| `let` | нет | да | результат lambda | Трансформация |
| `also` | нет | да | `this` | Side-эффект |

Среди них `apply` — основа большинства DSL-builder-ов: он даёт `this` для конфигурации без префикса и возвращает сам объект, что идеально ложится на паттерн «создать → настроить → отдать»:

```kotlin
// apply — сердце паттерна builder
fun server(init: ServerConfig.() -> Unit): Server =
    ServerConfig().apply(init).build()

// with — альтернатива для работы с существующим объектом
with(config) {
    host = "0.0.0.0"
    port = 443
}

// run — инициализация + получение результата
val connection = DatabaseConfig().run {
    url = "jdbc:postgresql://localhost/db"
    username = "admin"
    connect()  // возвращает Connection
}
```

Подробнее о scope-функциях — в [основах Kotlin](kotlin-interview.md).

<a id="q12"></a>

## Q12. Почему компилятор запретил вызвать lambda-параметр `inline`-функции из анонимного объекта?

```kotlin
inline fun deferred(block: () -> Unit): Runnable =
    object : Runnable {
        override fun run() = block()
    }

fun start() {
    val job = deferred { println("configured") }
    job.run()
}
```

`run()` объекта может выполниться после возврата `deferred()`. Тело `block` для обычного `inline`-параметра допускает нелокальный return, которому в таком месте некуда вернуться. `crossinline` запрещает нелокальный return, зато разрешает вызов из `run()`. Если в объекте нужно хранить саму функцию или передавать её произвольному получателю, подойдёт `noinline`. [Kotlin, inline functions](https://kotlinlang.org/docs/inline-functions.html#non-local-jump-expressions)

Обе функции возвращают исходный объект, поэтому обе подходят для цепочек. Ключевое различие — **способ доступа к объекту**: `apply` даёт его как receiver (`this`), а `also` — как параметр (`it`):

```kotlin
// apply — receiver (this), идеально для DSL-конфигурации
val config = ServerConfig().apply {
    host = "0.0.0.0"      // this.host = ...
    port = 8080            // this.port = ...
    ssl {                  // this.ssl { ... }
        enabled = true
    }
}

// also — параметр (it), полезно для side-эффектов
val loggedConfig = ServerConfig().apply {
    host = "0.0.0.0"
    port = 8080
}.also {
    logger.info("Created config: ${it.host}:${it.port}")
    validate(it)
}
```

В DSL почти всегда используют `apply` (или самостоятельно реализованные lambda с receiver), потому что `this` позволяет обращаться к свойствам и методам **без префикса** — это создаёт чистый декларативный синтаксис. `also` полезен для **логирования**, **валидации** и других side-эффектов, где нужно обратиться к объекту по имени.

<a id="q13"></a>

## Q13. (!) В builder-е оставили `noinline` lambda-параметр. Почему после добавления `inline` число созданных объектов lambda не уменьшилось?

```kotlin
val callbacks = mutableListOf<() -> Unit>()

inline fun install(noinline callback: () -> Unit) {
    callbacks += callback
}

fun register(tenant: String) {
    install { println(tenant) }
}
```

```mermaid
graph TD
    A["register(tenant)"] --> B["install(noinline callback)"]
    B --> C["callbacks"]
```

`callback` объявлен как `noinline` и сохраняется в `callbacks` в виде значения функции. Встраивание `install` не встраивает его тело в точку регистрации. Вызов register захватывает tenant. Отдельно измеряйте аллокации захватывающих и незахватывающих блоков: реализация JVM может переиспользовать экземпляр без захвата, а JIT оптимизирует часть временных объектов. [Kotlin, noinline](https://kotlinlang.org/docs/inline-functions.html#noinline)



```mermaid
graph LR
    subgraph "Без inline"
        A1["Вызов html { }"] --> B1["Функциональное значение"]
        B1 --> C1["HTML().apply(fn)"]
        C1 --> D1["fn.invoke(html)"]
    end
    subgraph "С inline"
        A2["Вызов html { }"] --> B2["HTML()"]
        B2 --> C2["Тело обычного inline-блока"]
    end
```

<a id="q14"></a>

## Q14. Обобщённая функция-обёртка пытается вызвать `inline reified`-проверку со своим типом `T`, но компилятор отклоняет вызов. Почему?

```kotlin
inline fun <reified T> matches(value: Any?): Boolean = value is T

fun <T> matchesInWrapper(value: Any?): Boolean = matches<T>(value)

val direct = matches<String>("ok")
```

Прямой вызов с `String` корректен, `matchesInWrapper` не компилируется. Обычный `T` обёртки нельзя передать в `reified`-позицию. Для проверки внешнего класса подойдёт обёртка с собственным `reified`-параметром или явный `KClass<T>` с `isInstance`. Даже `reified` не проверяет на JVM тип каждого элемента `List<String>`. `KType` описывает аргументы типа, а проверку содержимого выполняет прикладной код. [Kotlin, type erasure](https://kotlinlang.org/docs/generics.html#type-erasure)



```kotlin
// Регистрация по типу в DSL без явного указания класса
inline fun <reified T : Handler> ApplicationDsl.handler(
    init: T.() -> Unit = {}
): T {
    val instance = context.getBean(T::class.java)
    instance.init()
    return instance
}

// Использование
application {
    handler<OrderHandler> {
        timeout = 30
    }
}
```

**Ограничения reified в builders:**

| Ограничение | Причина | Обход |
|-------------|---------|-------|
| Только в `inline`-функциях | `reified` недоступен в обычных функциях | Принять `KClass<T>` параметром |
| Нет рекурсивных вызовов | `inline`-функции не могут быть рекурсивными | Вынести рекурсию в не-inline функцию |
| Проверка параметризованного типа | На JVM аргументы типа объекта в общем случае стёрты | Описать нужный тип через `typeOf<List<String>>()` и проверять элементы отдельно |

В Kotlin/JVM обе фабрики ниже требуют `kotlin-reflect`. `createInstance()` ищет ровно один конструктор без параметров или с одними необязательными параметрами. Найденный конструктор должен быть доступен для вызова. Ограничение `T : Any` этого не гарантирует. [Kotlin API, createInstance](https://kotlinlang.org/api/core/kotlin-reflect/kotlin.reflect.full/create-instance.html)

```kotlin
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

// Явный токен типа: вызывающий код передаёт KClass<T>.
fun <T : Any> build(klass: KClass<T>, init: T.() -> Unit): T {
    val instance = klass.createInstance()  // Reflection
    instance.init()
    return instance
}

// Альтернатива через reified, с той же рефлексивной фабрикой.
inline fun <reified T : Any> build(init: T.() -> Unit): T =
    T::class.createInstance().apply(init)
```

Например, для `class Endpoint(val url: String)` вызов `build<Endpoint> { }` компилируется, но выбрасывает `IllegalArgumentException` при создании экземпляра. Если конструктору нужны аргументы, передайте фабрику.

```kotlin
class Endpoint(val url: String) {
    var timeoutSeconds = 5
}

fun <T> build(factory: () -> T, init: T.() -> Unit): T =
    factory().apply(init)

val endpoint = build({ Endpoint("https://example.com") }) {
    timeoutSeconds = 15
}
// endpoint.url == "https://example.com", endpoint.timeoutSeconds == 15
```

`typeOf<T>()` – позволяет получить полный `KType` включая generic-параметры:

```kotlin
inline fun <reified T> registerSerializer() {
    val type = typeOf<T>()  // KType с полными generic-параметрами
    registry[type] = createSerializer(type)
}

registerSerializer<List<String>>()  // Корректно получает List<String>, не List<*>
```

<a id="q15"></a>

## Q15. Почему выражение `a shl 1 + 2` даёт не тот результат, который ожидают при чтении слева направо?

```kotlin
val a = 3
val first = a shl 1 + 2
val second = (a shl 1) + 2
```

Первое выражение даёт 24: Kotlin разбирает его как `a shl (1 + 2)`. Второе даёт 8: скобки задают сначала сдвиг 3 на 1 бит. Приоритет infix-вызова ниже, чем у арифметики. Скобки или вызов `a.shl(1) + 2` явно фиксируют задуманный порядок. [Kotlin, infix notation](https://kotlinlang.org/docs/functions.html#infix-notation)



<a id="q16"></a>

## Q16. (!) У объекта есть `invoke(() -> Unit)` и `invoke(Builder.() -> Unit)`. Почему вызов `obj { println("ok") }` неоднозначен?

```kotlin
class Builder
class Entry {
    operator fun invoke(block: () -> Unit) = block()
    operator fun invoke(block: Builder.() -> Unit) = Builder().block()
}
val obj = Entry()
fun runExample() { obj { println("ok") } }
```

Литерал `{ println("ok") }` подходит к обоим ожидаемым типам. Наличие receiver-а во второй перегрузке не делает её более специфичной для этого вызова. Kotlin/JVM 2.4.10 сообщает о неоднозначности. Можно передать `val block: Builder.() -> Unit = { println("ok") }` или дать операциям разные имена. Арность lambda с явными параметрами и тип уже объявленного значения могут изменить применимость перегрузок. [Kotlin, overload resolution](https://kotlinlang.org/spec/overload-resolution.html)

`Exposed` – `Kotlin`-библиотека от JetBrains для работы с базами данных. DSL-подход строит SQL-запросы через типобезопасные выражения:

```kotlin
// Exposed JDBC 1.0.0: Table из v1.core, операции из v1.jdbc.
// Определение таблицы
object Users : Table("users") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 50)
    val email = varchar("email", 100)
    val active = bool("active").default(true)

    override val primaryKey = PrimaryKey(id)
}

// Запросы через DSL
transaction {
    // INSERT
    Users.insert {
        it[name] = "Alice"
        it[email] = "alice@example.com"
    }

    // SELECT с условием
    val activeUsers = Users
        .select(Users.name, Users.email)
        .where { Users.active eq true }
        .map { row -> row[Users.name] to row[Users.email] }

    // UPDATE
    Users.update({ Users.id eq 1 }) {
        it[active] = false
    }

}
```

В Exposed тип `Column<T>` ограничивает допустимые выражения. `select` строит `Query`, а выражение `where` добавляет условие. В JDBC DSL `insert` и `update` выполняют соответствующие операции в `transaction { }`. В Exposed 1.x импорты и типы JDBC и R2DBC различаются. [Exposed, переход на 1.0](https://www.jetbrains.com/help/exposed/migration-guide-1-0-0.html)

<a id="q17"></a>

## Q17. Во вложенном DSL-блоке нет своего `unaryPlus`, а внешний receiver доступен. Почему оператор добавил элемент во внешнюю коллекцию?

```kotlin
class Page {
    val items = mutableListOf<String>()
    operator fun String.unaryPlus() { items += this }
    fun section(block: Section.() -> Unit) = Section().block()
}
class Section { val items = mutableListOf<String>() }

val page = Page().apply { section { +"Intro" } }
```

+"Intro" вызывает extension `String.unaryPlus()`, объявленную как член Page. Строка служит `extension receiver`, Page служит `dispatch receiver`. `Section.items` сам по себе не создаёт оператора. Поэтому "Intro" попадёт в `Page.items`. Общий DSL-маркер на типах обоих scope ограничит неявный доступ к Page. [Kotlin, operator overloading](https://kotlinlang.org/docs/operator-overloading.html#unary-prefix-operators)

`Exposed` предлагает два подхода к работе с данными, и выбор между ними — это компромисс «контроль над SQL против удобства работы с объектами»:

| Аспект | DSL | DAO |
|--------|-----|-----|
| Стиль | SQL-подобный, запросы | ORM, сущности |
| Определение | `object Users : Table()` | `class User : Entity()` |
| Запрос | `Users.selectAll().where { ... }` | `User.find { ... }` |
| Результат | `ResultRow` (map) | Типизированный объект |
| Ленивые связи | Нет | Да (`referencedOn`) |
| Стоимость | Зависит от SQL и отображения строк | Зависит также от загрузки связей и кэша |
| Контроль выборки | Явная проекция, JOIN и условия | Запросы сущностей и навигация по связям |

```kotlin
// Users для DAO должен быть IntIdTable, Orders.userId ссылается на него.
// Импорты Exposed 1.0.0: v1.core.dao.id, v1.dao и v1.jdbc.
class UserEntity(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<UserEntity>(Users)
    var name by Users.name
    var email by Users.email
    val orders by OrderEntity referrersOn Orders.userId
}

// Использование DAO
transaction {
    val user = UserEntity.new {
        name = "Bob"
        email = "bob@example.com"
    }
    val users = UserEntity.find { Users.active eq true }
}
```

**Когда что выбирать.** DSL предпочтителен для сложных запросов, агрегаций и отчётов — там, где важен контроль над генерируемым SQL и производительность. DAO удобнее для CRUD-операций с объектами и навигации по связям, но платит за это ленивой загрузкой и дополнительными запросами.

<a id="q18"></a>

## Q18. (!) У элемента списка вызвали `items[i].copy(...)`, но результат не записали обратно. Почему значение в списке не изменилось?

```kotlin
data class Item(val quantity: Int)
val items = mutableListOf(Item(2))

fun update() {
    items[0].copy(quantity = 5)
    println(items[0].quantity)
}
```

```mermaid
graph TD
    A["items: список с Item(2)"] --> B["Вызов copy(quantity = 5) для items[0]"]
    B --> C["Чтение items[0].quantity"]
```

В списке остаётся `Item(2)`. `copy(quantity = 5)` возвращает новый `Item`, а вызов без присваивания теряет результат. `items[0] = items[0].copy(quantity = 5)` заменит запись через set. Копирование data class поверхностное: изменяемые вложенные объекты могут остаться общими. [Kotlin, data class copy](https://kotlinlang.org/docs/data-classes.html#copying)

`Ktor` описывает маршруты через вложенные lambda с receiver, и структура кода повторяет структуру URL-дерева. В Ktor 3.4.0 вложенные функции регистрации маршрутов получают контекст `Route`. Обработчик запроса имеет другой receiver, `RoutingContext`, и отдельно получает доступ к `call`.

```kotlin
fun Application.configureRouting() {
    routing {
        route("/api") {
            route("/users") {
                get {
                    val users = userService.findAll()
                    call.respond(users)
                }
                get("/{id}") {
                    val id = call.parameters["id"]?.toIntOrNull()
                        ?: return@get call.respond(HttpStatusCode.BadRequest)
                    val user = userService.findById(id)
                    if (user == null) call.respond(HttpStatusCode.NotFound)
                    else call.respond(user)
                }
                post {
                    val request = call.receive<CreateUserRequest>()
                    val user = userService.create(request)
                    call.respond(HttpStatusCode.Created, user)
                }
            }
        }
    }
}
```

```mermaid
graph TD
    A["routing { }"] -->|Route| B["route('/api') { }"]
    B -->|Route| C["route('/users') { }"]
    C -->|GET /api/users| D["get { }"]
    C -->|"GET /api/users/{id}"| E["get('/{id}') { }"]
    C -->|POST /api/users| F["post { }"]
```

Вложенность блоков формирует путь. Здесь сочетание `route("/api")` и `route("/users")` с обработчиком `get` регистрирует `GET /api/users`. [Ktor, routing](https://ktor.io/docs/server-routing.html)

<a id="q19"></a>

## Q19. Почему перестановка двух вызовов в type-safe builder компилируется, но нарушает поведение при выполнении?

```kotlin
class ClientBuilder {
    private var endpoint: String? = null
    fun endpoint(url: String) { endpoint = url }
    fun connect() = checkNotNull(endpoint) { "Endpoint must be set" }
}
fun client(block: ClientBuilder.() -> Unit) = ClientBuilder().block()

fun start() = client {
    connect()
    endpoint("https://example.test")
}
```

`connect()` и `endpoint(...)` доступны на одном ClientBuilder. Их типы позволяют записать оба порядка, но проверка в `connect()` видит `null` и выбрасывает `IllegalStateException`. Если последовательность принципиальна, можно сначала собирать конфигурацию, затем открывать соединение, либо разделить этапы разными типами, в которых преждевременного `connect()` нет.

В `Ktor` вся конфигурация приложения строится через extension-функции на `Application` и вложенные lambda с receiver — каждый уровень настройки получает свой типизированный контекст:

```kotlin
fun main() {
    embeddedServer(Netty, port = 8080) {
        // this = Application
        install(ContentNegotiation) {
            // this = ContentNegotiationConfig
            json(Json {
                // this = JsonBuilder
                prettyPrint = true
                ignoreUnknownKeys = true
            })
        }
        install(StatusPages) {
            exception<IllegalStateException> { call, _ ->
                call.respond(HttpStatusCode.InternalServerError)
            }
        }
        configureRouting()
        configureSecurity()
    }.start(wait = true)
}

// Модульная конфигурация через extension-функции
fun Application.configureSecurity() {
    install(Authentication) {
        jwt("auth-jwt") {
            realm = "my-app"
            verifier(jwtVerifier)
            validate { credential ->
                credential.payload.subject?.takeIf { it.isNotBlank() }?.let { JWTPrincipal(credential.payload) }
            }
        }
    }
}
```

**Ключевая идея.** Каждый `install(Feature) { ... }` принимает lambda с receiver, тип которой — конфигурация именно этой фичи, поэтому внутри блока доступны только её настройки. А extension-функции на `Application` (`configureRouting`, `configureSecurity`) позволяют разнести конфигурацию по файлам, не теряя DSL-стиль. Это паттерн **модульного DSL** — частый вопрос на собеседованиях, потому что показывает, как масштабировать DSL без «полотна» в одном `main`.

<a id="q20"></a>

## Q20. Почему отложенная lambda увидела новое значение изменённой переменной вместо значения при создании?

```kotlin
class Queue {
    var next: () -> String = { "" }
}
fun runExample(): String {
    val queue = Queue()
    var target = "blue"
    queue.next = { target }
    target = "green"
    return queue.next()
}
```

Результат `"green"`: lambda читает захваченную `var` на момент вызова. Чтобы сохранить строковое значение, снимите его в `val snapshot = target` до присваивания `queue.next = { snapshot }`. Если значение само изменяемый объект, `val` сохраняет ссылку; для снимка его состояния нужна отдельная копия. [Kotlin, closures](https://kotlinlang.org/docs/lambdas.html#closures)

`kotlinx.html` – библиотека, которая генерирует HTML прямо из `Kotlin`-кода через type-safe builder-ы. Каждый HTML-тег представлен классом, а методы внутри него соответствуют разрешённым дочерним тегам – поэтому некоторые комбинации отсекаются типами API. Полная проверка HTML и его входных значений остаётся отдельной задачей:

```kotlin
val page = createHTML().html {
    head {
        title { +"My Page" }
        link(rel = "stylesheet", href = "/css/style.css")
    }
    body {
        div(classes = "container") {
            h1 { +"Welcome" }
            ul {
                for (item in items) {
                    li(classes = if (item.active) "active" else "") {
                        a(href = item.url) { +item.name }
                    }
                }
            }
        }
    }
}
```

| Аспект | `kotlinx.html` | Шаблонизатор (Thymeleaf, FreeMarker) |
|--------|----------------|--------------------------------------|
| Модель | Типы и Kotlin API | Синтаксис шаблона и модель данных |
| IDE-поддержка | Kotlin IDE | Зависит от плагина шаблонизатора |
| Логика | Kotlin (`for`, `if`, `when`) | Свой язык шаблонов |
| Ошибки | Проверка Kotlin и возможные сбои при рендеринге | Проверка шаблона инструментами и возможные сбои при рендеринге |
| Разделение | Код = разметка | HTML отдельно от логики |
| Редактура | Нужен навык работы с Kotlin | HTML хранится отдельно |

**Где применяется.** `kotlinx.html` используют в `Ktor` для серверного рендеринга и в Kotlin/JS для DOM-манипуляций. Главное преимущество перед шаблонизаторами — полная мощь `Kotlin` прямо внутри builder-а: циклы, условия и функции для генерации разметки, без отдельного языка шаблонов. Расплата — разметку нельзя отдать дизайнеру и она компилируется вместе с кодом.

<a id="q21"></a>

## Q21. (!) Проверка в теле `build.gradle.kts` сработала при запуске посторонней задачи. Почему она выполнилась, хотя эта задача её не вызывает?

```text
Gradle 8.9, один проект, ./gradlew help --no-configuration-cache.
Файл release.txt отсутствует. Задача publishLocal не запрошена.

В build.gradle.kts на верхнем уровне:
check(file("release.txt").isFile)
tasks.register("publishLocal") {
    doLast { println("Publishing") }
}
```

Ошибка произойдёт при конфигурации проекта, до запуска `help`. Отдельную проверку для `publishLocal` можно перенести в `doFirst` или `doLast` этой задачи. Тело `tasks.register { ... }` конфигурирует задачу при её реализации и не является действием задачи. При попадании в configuration cache Gradle может переиспользовать граф без исполнения тела `build`-скрипта. [Gradle, жизненный цикл](https://docs.gradle.org/current/userguide/build_lifecycle.html) и [Configuration Cache](https://docs.gradle.org/current/userguide/configuration_cache.html).

Проверку переносим в действие задачи. Значение `releaseFile` получаем при конфигурации как объект `File`, а наличие файла проверяем при исполнении.

```kotlin
val releaseFile = layout.projectDirectory.file("release.txt").asFile

tasks.register("publishLocal") {
    doFirst { check(releaseFile.isFile) { "release.txt is required" } }
    doLast { println("Publishing") }
}
```

<a id="q22"></a>

## Q22. Почему после применения Gradle-плагина через `apply(plugin = ...)` в `build.gradle.kts` недоступны type-safe accessors?

```kotlin
// build.gradle.kts, Gradle 8.9. Других плагинов нет.
apply(plugin = "java")

dependencies {
    implementation(files("libs/demo.jar"))
}
```

Gradle определяет набор сгенерированных accessors после `plugins {}`, до компиляции оставшегося тела project script. Вызов `apply` в теле может добавить конфигурацию `implementation` в модель, но одноимённая функция в уже компилируемом теле от этого не появится. Подойдут `plugins { java }` или `apply` с последующим `dependencies { add("implementation", files("libs/demo.jar")) }`. Для extension можно использовать `extensions.configure<Тип>` при наличии типа в classpath. [Gradle, моменты генерации accessors](https://docs.gradle.org/current/userguide/kotlin_dsl.html#sec:kotlin_using_type-safe-model-accessors)

В примере Kotlin DSL компилирует сам Gradle 8.9 со встроенным Kotlin 1.9.23. Kotlin Gradle plugin управляет компиляцией исходников проекта. Смена его версии сама по себе не меняет компилятор `build.gradle.kts`. [Gradle, Embedded Kotlin](https://docs.gradle.org/current/userguide/kotlin_dsl.html) и [матрица совместимости](https://docs.gradle.org/current/userguide/compatibility.html#kotlin).

```kotlin
plugins { java }

dependencies {
    implementation(files("libs/demo.jar"))
}

tasks.test {
    useJUnitPlatform()
}
```

В этом варианте `implementation` относится к конфигурации зависимостей, а `tasks.test` адресует задачу. Если плагин применён в теле скрипта, аналогами будут `add("implementation", ...)` и `tasks.named<Test>("test") { ... }`. Для accessors важен момент появления элемента модели. Сюда могут входить и элементы, созданные плагинами, которые были применены транзитивно при обработке `plugins {}`.

<a id="q23"></a>

## Q23. (!) Почему после `plugins { id(...) apply false }` в том же build-скрипте нет type-safe accessors плагина?

```kotlin
// Корневой build.gradle.kts, Gradle 8.9. Других плагинов нет.
plugins {
    kotlin("jvm") version "2.1.21" apply false
}

kotlin { jvmToolchain(21) }
```

Kotlin JVM plugin разрешён и доступен скрипту, но `apply false` оставляет его неприменённым к корню. Элемент kotlin в модели корневого проекта не появляется, как и его accessor. Подпроект, который применяет тот же плагин в собственном `plugins {}`, получит соответствующие элементы. Если нужно настроить корневой проект, примените плагин там. Для примера используется внешний плагин: встроенные плагины Gradle не требуют такого объявления с `apply false`. [Gradle, плагины в подпроектах](https://docs.gradle.org/current/userguide/plugins_intermediate.html#sec:subprojects_plugins_dsl)

Типизированные accessors генерируются отдельно для скрипта каждого проекта. Корень с `apply false` может задавать версию плагина, а подпроект может применить его по ID в своём `plugins {}`. Версия 2.1.21 Kotlin Gradle plugin поддерживает Gradle 8.9. [Матрица Kotlin Gradle plugin](https://kotlinlang.org/docs/gradle-configure-project.html#apply-the-plugin).

Для общего набора правил сборки используют convention plugins. `buildSrc` даёт такой логике отдельную сборку; альтернативный вариант состоит в подключении отдельного build с build logic.

```kotlin
// buildSrc/build.gradle.kts
plugins { `kotlin-dsl` }
repositories { gradlePluginPortal() }
```

```kotlin
// buildSrc/src/main/kotlin/java-conventions.gradle.kts
plugins { java }
java { toolchain { languageVersion.set(JavaLanguageVersion.of(21)) } }
tasks.test { useJUnitPlatform() }
```

```kotlin
// app/build.gradle.kts
plugins { id("java-conventions") }
```

Этот пример использует встроенный Java plugin. Если precompiled script plugin использует внешний плагин, его артефакт нужно добавить в зависимости сборки с convention plugin. [Gradle, precompiled script plugin](https://docs.gradle.org/current/userguide/implementing_gradle_plugins_precompiled.html).

<a id="q24"></a>

## Q24. Почему Ktor выбрал маршрут с литеральным сегментом, хотя маршрут с `{param}` объявлен раньше?

```kotlin
// Ktor 3.4.0, только эти маршруты, GET /users/me.
routing {
    get("/users/{id}") { call.respondText("parameter") }
    get("/users/me") { call.respondText("profile") }
}
```

Ответ `"profile"`. В Ktor 3.4.0 у константного сегмента качество совпадения выше, чем у обязательного параметра. Здесь метод, остальной путь и отсутствие дополнительных селекторов одинаковы. Порядок объявления сам по себе не гарантирует выбор во всех конфликтах, например при совпадающем качестве. [Ktor 3.4.0, RouteSelector](https://github.com/ktorio/ktor/blob/3.4.0/ktor-server/ktor-server-core/common/src/io/ktor/server/routing/RouteSelector.kt)

Уровень обязательности задаётся типом параметра и наличием у него default-значения — часть проверок ложится на компилятор, часть на `build()`.

**Обязательный блок** — это параметр без default-значения: компилятор просто не даст вызвать функцию без него:

```kotlin
fun html(init: HTML.() -> Unit): HTML = HTML().apply(init)
// html() — ❌ ошибка компиляции
// html { } — ✅
```

**Опциональный блок** — nullable lambda с default `null`:

```kotlin
class ServerConfig {
    private var _ssl: SslConfig? = null

    fun ssl(init: (SslConfig.() -> Unit)? = null) {
        _ssl = SslConfig().apply { init?.invoke(this) }
    }
}

// Оба варианта валидны:
server { ssl() }              // SSL с defaults
server { ssl { enabled = true } } // SSL с настройками
server { /* без SSL */ }       // Без SSL
```

**Обязательные поля** можно валидировать в `build()`:

```kotlin
class DatabaseConfig {
    var url: String? = null
    var username: String? = null
    var password: String? = null

    fun build(): DataSource {
        val checkedUrl = requireNotNull(url) { "Database URL is required" }
        val checkedUser = requireNotNull(username) { "Username is required" }
        return DataSource(checkedUrl, checkedUser, password.orEmpty())
    }
}
```

**Итог.** Стандартный паттерн — сочетать оба механизма: compile-time проверки гарантируют наличие обязательных блоков, а runtime-валидация в `build()` ловит незаполненные поля и невалидные комбинации, которые типами не выразить.

<a id="q25"></a>

## Q25. Почему маршрут с дополнительным сегментом, вложенный в `{param...}`, не получает запросы с этим сегментом?

```kotlin
// Ktor 3.4.0, только эти маршруты.
// Сравните GET /files/a/b и GET /files/a/b/meta.
routing {
    route("/files/{path...}") {
        get { call.respondText("file") }
        get("meta") { call.respondText("metadata") }
    }
}
```

Оба запроса получают `"file"`. Tailcard забирает весь остаток, включая meta. Поэтому вложенный `get("meta")` не получает сегмента для своего селектора. Ветка с метаданными должна иметь собственный шаблон. Для фиксированной глубины `/files/{dir}/{name}/meta` её можно объявить рядом с `/files/{path...}`. Если глубина произвольная, контракт следует выразить одним подходящим селектором или обработать последние сегменты внутри tailcard. [Ktor, tailcard](https://ktor.io/docs/server-routing.html#path_parameter)

Для гибкого API подходы комбинируют — каждый закрывает свой тип параметров. Вот пять основных:

```kotlin
// 1. Именованные аргументы — для простых параметров
fun div(id: String? = null, classes: String = "", init: Div.() -> Unit) { ... }
div(id = "main", classes = "container") { +"content" }

// 2. Свойства receiver-а — для конфигурации
class ServerConfig {
    var host = "localhost"
    var port = 8080
    var workers = Runtime.getRuntime().availableProcessors()
}
server { host = "0.0.0.0"; port = 443 }

// 3. Вложенные блоки — для сложной подконфигурации
class ServerConfig {
    fun ssl(init: SslConfig.() -> Unit) { ... }
    fun logging(init: LoggingConfig.() -> Unit) { ... }
}
server {
    ssl { certPath = "/certs/cert.pem" }
    logging { level = Level.INFO }
}

// 4. Infix-функции — для пар ключ-значение
class HeadersBuilder {
    infix fun String.to(value: String) { headers[this] = value }
}
headers { "Content-Type" to "application/json" }

// 5. Vararg — для списков
fun tags(vararg values: String) { ... }
tags("kotlin", "dsl", "interview")
```

**Что ценят на собеседовании** — понимание, какой подход когда уместен: именованные аргументы для «плоских» параметров, свойства receiver-а для конфигурации, вложенные блоки для иерархической подконфигурации, infix для читаемых пар ключ-значение, `vararg` для списков.

Ветка ниже подходит, если метаданные всегда запрашивают по двум именованным сегментам.

```kotlin
routing {
    get("/files/{dir}/{name}/meta") { call.respondText("metadata") }
    get("/files/{path...}") { call.respondText("file") }
}
```

<a id="q26"></a>

## Q26. Почему плагин Ktor, установленный внутри одного маршрута, не обрабатывает соседние маршруты?

```kotlin
// Ktor 3.4.0. Сравните GET /private/report и GET /public/report.
val Audit = createRouteScopedPlugin("Audit") {
    onCall { call -> call.response.header("X-Audit", "1") }
}
routing {
    route("/private") {
        install(Audit)
        get("report") { call.respondText("private") }
    }
    get("/public/report") { call.respondText("public") }
}
```

`X-Audit: 1` появляется для `/private/report`. `Audit` создан как route-scoped plugin и установлен на `/private`. Его потомок наследует обработку, а соседний маршрут `/public/report` не входит в эту ветку. При установках одного route-scoped plugin на нескольких уровнях учитывайте переопределение конфигурации. [Ktor, применение плагина к маршруту](https://ktor.io/docs/server-plugins.html)

| Аспект | Fluent API | DSL (Kotlin) |
|--------|-----------|-------------|
| Структура | Плоская цепочка | Вложенные блоки |
| Синтаксис | `builder.setX().setY().build()` | `config { x = ...; y { } }` |
| Контекст | Один объект по цепочке | Каждый блок — свой receiver |
| Вложенность | Через отдельные builder-ы | Через вложенные блоки |
| Ограничение scope | Через типы этапов | Через типы этапов и `@DslMarker` |
| Типичный язык | Java, C# | Kotlin, Groovy, Scala |

```kotlin
// Fluent API (Java-стиль)
val server = ServerBuilder()
    .host("0.0.0.0")
    .port(443)
    .ssl(SslBuilder().certPath("/cert").keyPath("/key").build())
    .build()

// Kotlin DSL
val server = server {
    host = "0.0.0.0"
    port = 443
    ssl {
        certPath = "/cert"
        keyPath = "/key"
    }
}
```

**Суть различия.** DSL читается как конфигурация или разметка, fluent API — как последовательность команд. Технически оба типобезопасны и оба строят объект; разница — в модели чтения (декларативная против императивной) и в форме данных. DSL естественно ложится на иерархические структуры за счёт вложенных receiver-ов, fluent API — на линейные pipeline-ы, где вложенность превращается в неудобные цепочки вложенных билдеров.

<a id="q27"></a>

## Q27. `Query` из Exposed создали внутри `transaction {}`, а итерировать начали после выхода из блока. Почему чтение завершилось ошибкой?

```kotlin
// Exposed JDBC 1.0.0, H2. База подключена, таблица уже создана.
// People.name имеет тип varchar. Другой активной транзакции нет.
val query = transaction { People.select(People.name) }
val names = query.map { it[People.name] }
```

В Exposed JDBC 1.0.0 создание `Query` и потребление строк происходят отдельно. Итерация обращается к текущему `JdbcTransaction`, а в примере на этом месте активной транзакции уже нет. Перенесите map внутрь transaction и возвращайте `List<String>` или DTO. Само построение `Query` тоже может пользоваться контекстом транзакции; отложенный SELECT не доказывает, что соединение впервые потребовалось при итерации. [Exposed 1.0.0, Query](https://github.com/JetBrains/Exposed/blob/1.0.0/exposed-jdbc/src/main/kotlin/org/jetbrains/exposed/v1/jdbc/Query.kt)

Тестовые DSL не вводят ничего нового — они комбинируют уже знакомые приёмы (**infix-функции**, **extension-функции**, **lambda с receiver**), чтобы assertion-ы и сценарии читались как обычный текст:

```kotlin
// Kotest-стиль: infix + extension
class StringSpec : FunSpec({
    test("string length") {
        "hello" shouldHaveLength 5
        "hello".shouldStartWith("hel")
        "hello" shouldBe "hello"
    }

    test("collection matchers") {
        listOf(1, 2, 3) shouldContain 2
        listOf(1, 2, 3) shouldHaveSize 3
        listOf(1, 2, 3).shouldBeSorted()
    }

    test("exception matchers") {
        shouldThrow<IllegalArgumentException> {
            parseAge(-1)
        }.message shouldBe "Age must be positive"
    }
})
```

```kotlin
// Kotest 6.0.0, BehaviorSpec с вложенными блоками
class UserServiceSpec : BehaviorSpec({
    given("a registered user") {
        val user = createUser("alice@test.com")

        `when`("login with correct password") {
            val result = authService.login(user.email, "correct")

            then("returns success token") {
                result.shouldBeInstanceOf<LoginResult.Success>()
                result.token.shouldNotBeBlank()
            }
        }

        `when`("login with wrong password") {
            val result = authService.login(user.email, "wrong")

            then("returns failure") {
                result.shouldBeInstanceOf<LoginResult.Failure>()
            }
        }
    }
})
```

В Kotest 6.0.0 `BehaviorSpec` предоставляет корневые операции через `BehaviorSpecRootScope`. У блока `given` receiver типа `BehaviorSpecGivenContainerScope`, у блока `when` тип `BehaviorSpecWhenContainerScope`, а у тела конечного теста `then` тип `TestScope`. Поэтому у вложенных блоков разные операции. [Kotest 6.0.0, given](https://github.com/kotest/kotest/blob/v6.0.0/kotest-framework/kotest-framework-engine/src/commonMain/kotlin/io/kotest/core/spec/style/scopes/BehaviorSpecRootScope.kt#L17-L42), [when](https://github.com/kotest/kotest/blob/v6.0.0/kotest-framework/kotest-framework-engine/src/commonMain/kotlin/io/kotest/core/spec/style/scopes/BehaviorSpecGivenContainerScope.kt#L58-L77) и [then](https://github.com/kotest/kotest/blob/v6.0.0/kotest-framework/kotest-framework-engine/src/commonMain/kotlin/io/kotest/core/spec/style/scopes/BehaviorSpecWhenContainerScope.kt#L78-L92)

`shouldBe` в примере вызывается как infix extension-функция. `shouldThrow<T>` принимает ожидаемый тип исключения через `reified`.

Подробнее о тестировании в `Kotlin` – в [основах Kotlin](kotlin-interview.md).

Если наружу нужны только имена, верните уже материализованные строки. Для полей, зависящих от JDBC-ресурсов, также извлеките нужное значение внутри транзакции.

```kotlin
val names: List<String> = transaction {
    People.select(People.name).map { it[People.name] }
}
```

<a id="q28"></a>

## Q28. Сколько SELECT выполнит Exposed DAO при выборке трёх задач и обходе их владельцев?

```kotlin
// Exposed 1.0.0, JDBC. Обычные DAO без переопределения запросов.
// В Tasks ровно три строки. Они ссылаются на разных владельцев с PK 11, 12, 13.
object Owners : IntIdTable("owners") {
    val name = varchar("name", 100)
}
object Tasks : IntIdTable("tasks") {
    val ownerId = reference("owner_id", Owners)
}
class Owner(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Owner>(Owners)
    val name by Owners.name
}
class Task(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Task>(Tasks)
    val owner by Owner referencedOn Tasks.ownerId
}

fun printOwnerNames() = transaction {
    val tasks = Task.all().toList()
    // После toList() в кэше этой транзакции нет ни одного Owner.
    // Предзагрузки связей нет. name читается из строки Owner.
    tasks.forEach { println(it.owner.name) }
}
```

В этой транзакции выполняются четыре SELECT. Первый загружает задачи и значения внешних ключей. При первом обращении к `owner` для каждого из трёх разных PK делегат `referencedOn` ищет владельца через `Owner.findById`. После промаха в кэше он выполняет SELECT по PK. `name` уже находится в выбранной строке владельца. [Exposed 1.0.0, делегат Reference](https://github.com/JetBrains/Exposed/blob/1.0.0/exposed-dao/src/main/kotlin/org/jetbrains/exposed/v1/dao/Entity.kt#L136-L180) и [EntityClass.findById](https://github.com/JetBrains/Exposed/blob/1.0.0/exposed-dao/src/main/kotlin/org/jetbrains/exposed/v1/dao/EntityClass.kt#L95)

Число запросов зависит от состояния кэша на момент обхода. Если несколько задач ссылаются на одного владельца, следующий доступ по тому же PK может взять его из кэша. При самоссылке на PK той же DAO-сущности все цели могут уже оказаться в кэше после `all().toList()`. Например, для цикла `1 → 2 → 3 → 1` среди трёх загруженных задач обход тогда укладывается в один начальный SELECT. [Exposed 1.0.0, EntityClass.wrap](https://github.com/JetBrains/Exposed/blob/1.0.0/exposed-dao/src/main/kotlin/org/jetbrains/exposed/v1/dao/EntityClass.kt#L346-L352)

| DSL | Область | Ключевой механизм |
|-----|---------|-------------------|
| **Gradle Kotlin DSL** | Сборка проекта | Lambda с receiver на `Project` |
| **Ktor** | HTTP-сервер | Extension-функции на `Application`, `Route` |
| **Exposed** | SQL-запросы | Type-safe builder на `Table`, `Transaction` |
| **kotlinx.html** | HTML-генерация | Type-safe builder с `@HtmlTagMarker` |
| **Kotest** | Тестирование | Infix-функции, lambda с receiver |
| **Koin** | DI-контейнер | `module { single { } factory { } }` |
| **Compose** | UI (Android/Desktop) | `@Composable` + lambda с receiver |
| **Arrow** | FP-паттерны | Monad comprehensions, DSL для Either/Option |
| **kotlinx.serialization** | Сериализация | `Json { prettyPrint = true }` |
| **Spring Security DSL** | Безопасность | Lambda-конфигурация вместо chained builder-ов |
| **Detekt** | Статический анализ | Конфигурация правил |

Обратите внимание: при всём разнообразии доменов в основе почти каждого DSL лежат одни и те же два механизма — lambda с receiver и extension-функции. Именно поэтому, разобравшись в одном Kotlin DSL, легко читать остальные.

```kotlin
// Koin DSL
val appModule = module {
    single { DatabaseConnection(get()) }
    factory { UserRepository(get()) }
    viewModel { UserViewModel(get()) }
}

// Compose DSL
@Composable
fun UserCard(user: User) {
    Card(modifier = Modifier.padding(16.dp)) {
        Text(text = user.name, style = MaterialTheme.typography.h6)
        Text(text = user.email, style = MaterialTheme.typography.body2)
    }
}

// Spring Security Kotlin DSL
http {
    authorizeHttpRequests {
        authorize("/api/public/**", permitAll)
        authorize("/api/admin/**", hasRole("ADMIN"))
        authorize(anyRequest, authenticated)
    }
    oauth2ResourceServer { jwt { } }
}
```

В отдельной транзакции на тех же данных `with` даёт два SELECT: сначала за задачами, затем за всеми тремя владельцами. Чтение имён в этой же транзакции использует загруженные связи. Для одной уже выбранной задачи есть `task.load(Task::owner)`. Если из обеих таблиц нужны только отдельные поля, подойдёт явный JOIN с проекцией. [Exposed 1.0.0, with и load](https://github.com/JetBrains/Exposed/blob/1.0.0/exposed-dao/src/main/kotlin/org/jetbrains/exposed/v1/dao/References.kt#L395-L416)

```kotlin
val ownerNames = transaction {
    Task.all().with(Task::owner).map { it.owner.name }
}
```

<a id="q29"></a>

## Q29. (!) Почему подстановка параметра в SQL через конкатенацию строки изменила результат запроса?

```text
Приложение ищет товар по точной текстовой метке в H2.
В таблице Goods есть строка label = "NULL" (четыре буквы).
Пользователь задал те же четыре буквы. После склейки журнал показал:

SELECT label FROM goods WHERE label = NULL

Запрос выполнен без ошибки и вернул ноль строк.
```

В показанном SQL `NULL` интерпретируется как специальное значение SQL. Сравнение `label = NULL` даёт `UNKNOWN`, поэтому `WHERE` не пропускает строку. Искомые четыре буквы нужно передать параметром `String`. `PreparedStatement` связывает значение отдельно от текста `WHERE label = ?`. В Exposed тот же подход даёт `Goods.label eq input` с подготовленным JDBC-выражением. Параметры предназначены для значений. Имена колонок берут из заранее разрешённых полей. [Oracle, PreparedStatement](https://docs.oracle.com/en/java/javase/21/docs/api/java.sql/java/sql/PreparedStatement.html)

Большинство ошибок в DSL — это либо потеря контроля над scope, либо подмена читаемости «магией». Шесть самых частых:

**1. Отсутствие `@DslMarker`** — методы внешних scope утекают во вложенные блоки, порождая компилируемые, но бессмысленные конструкции и труднонаходимые баги:

```kotlin
// Плохо: body доступен внутри div из-за утечки scope
html { body { div { body { } } } }  // Компилируется, но бессмысленно
```

**2. Слишком глубокая вложенность** — DSL становится трудночитаемым:

```kotlin
// Плохо
config {
    server {
        network {
            ssl {
                certificate {
                    path { ... }  // 6 уровней — чрезмерно
                }
            }
        }
    }
}
```

**3. Неочевидная семантика операторов** — `+` и `-` для нестандартных действий:

```kotlin
// Плохо: что значит минус на Route?
-route("/api")  // Удаление? Отключение? Неочевидно
```

**4. Стоимость в горячем пути.** Измеряйте создание объектов scope, коллекций и захватывающих lambda на целевой JVM.

**5. Mutable state без валидации** — DSL позволяет установить невалидную комбинацию свойств:

```kotlin
// Плохо: port может быть отрицательным
server { port = -1 }

// Лучше: валидация в build() или через setter
var port: Int = 8080
    set(value) {
        require(value in 1..65535) { "Port must be 1..65535" }
        field = value
    }
```

**6. Нет точки входа** — DSL доступен только через конструктор + apply, а не через удобную top-level функцию.

Подготовленный запрос для того же сценария. `connection` уже открыто, `input` содержит строку `"NULL"`. В результате вернётся сохранённая метка.

```kotlin
val labels = connection.prepareStatement("SELECT label FROM goods WHERE label = ?").use { statement ->
    statement.setString(1, input)
    statement.executeQuery().use { rows ->
        buildList { while (rows.next()) add(rows.getString("label")) }
    }
}
```

<a id="q30"></a>

## Q30. DSL принимает обычную `Builder.() -> Unit` lambda. Почему после `launch` блок продолжил работу, не дождавшись suspend-вызова?

```kotlin
// Kotlin/JVM и kotlinx.coroutines 1.10.2. runBlocking на одном потоке.
class Builder
fun flow(block: Builder.() -> Unit) = Builder().block()
suspend fun fetch() = "ready"

fun main() = runBlocking {
    flow {
        launch { println(fetch()) }
        println("configured")
    }
}
```

```mermaid
sequenceDiagram
    participant B as Блок flow
    participant J as Дочерняя корутина
    B->>J: launch { println(fetch()) }
    Note over B,J: Где и когда отработают оба println?
```

В этом `runBlocking` сначала печатается `"configured"`, затем `"ready"`. `launch` с обычным стартом планирует дочернюю корутину и возвращает `Job`. Родительский scope ждёт дочернюю корутину перед своим завершением, а строки тела `flow` выполняются в установленном порядке. Если порядок нужен внутри DSL, сделайте точку входа `suspend fun flow(block: suspend Builder.() -> Unit)` и вызовите `fetch` напрямую. В примере `flow` не `inline`. Обычный встраиваемый lambda-параметр, вызываемый из suspend-контекста, имеет особое правило, позволяющее точки приостановки. [Kotlin, правила suspend](https://kotlinlang.org/spec/asynchronous-programming-with-coroutines.html)

Короткий ответ: DSL оправдан, когда он многократно экономит усилия на чтении кода, и не оправдан, когда добавляет сложности больше, чем убирает. Конкретные ориентиры:

**Стоит создавать DSL, когда:**
- Конфигурация **иерархическая** и вложенная (маршруты, деревья, разметка)
- API используется **многократно** разными людьми или командами
- Важна **читаемость** для не-разработчиков (BDD-тесты, конфигурация)
- Есть **повторяющийся паттерн** с вариациями (SQL-запросы, UI-компоненты)
- Нужна **type-safety** вместо строковых конфигов (YAML, JSON, XML)

**Не стоит создавать DSL, когда:**
- Достаточно **обычного API** с именованными аргументами
- Конфигурация **плоская** (несколько полей без вложенности)
- DSL будет использоваться **один раз** — стоимость разработки не окупится
- Команда **не знакома** с Kotlin-специфичными приёмами (lambda с receiver, operator overloading)
- Задача **линейная** — fluent API или обычные функции проще и понятнее

```mermaid
graph TD
    A["Нужен ли DSL?"] -->|"Иерархическая структура?"| B{"Да"}
    A -->|"Плоская конфигурация?"| C{"Нет"}
    B -->|"Многократное использование?"| D{"Да"}
    B -->|"Одноразовый код?"| C
    D -->|"Команда знает Kotlin?"| E["Создавать DSL ✅"]
    D -->|"Команда на Java?"| F["Fluent API ✅"]
    C --> G["Обычный API / именованные аргументы ✅"]
```

Золотое правило: DSL оправдан, когда **стоимость чтения кода с DSL значительно ниже**, чем без него, и эта экономия проявляется **многократно** за время жизни проекта.

```kotlin
suspend fun configure(block: suspend Builder.() -> Unit) = Builder().block()

fun main() = runBlocking {
    configure {
        println(fetch())
        println("configured")
    }
}
```

В этой версии порядок вывода `ready`, затем `configured`.

<a id="q31"></a>

## Q31. Почему повторное применение DSL-блока дважды добавило записи в общий список?

```kotlin
val steps = mutableListOf<String>()
class Builder(private val steps: MutableList<String>) {
    fun step(name: String) { steps += name }
}
val init: Builder.() -> Unit = { step("validate") }

fun runExample() {
    Builder(steps).apply(init)
    Builder(steps).apply(init)
    println(steps)
}
```

Печатается [validate, validate]. Вызов `apply` исполняет `init` каждый раз, а оба `Builder` получают одну коллекцию. Новый экземпляр `Builder` сам по себе не устраняет общий побочный эффект. Для независимых конфигураций храните списки внутри соответствующих сборок; для регистрации с повтором определите ключ записи и политику дубликатов.

Схожая модель встречается в функциональной регистрации бинов Spring. В Spring Framework 6.2 DSL `beans { }` формирует инициализатор контекста. При применении инициализатора выполняется код регистрации, поэтому побочные эффекты в нём требуют такого же внимания к повторным вызовам, как и побочные эффекты примера со списком.

```kotlin
val definitions = beans {
    bean<UserRepository> { JdbcUserRepository(ref()) }
    bean<UserService> { UserServiceImpl(ref()) }
}

val context = GenericApplicationContext().apply {
    definitions.initialize(this)
    refresh()
}
```

Явная регистрация фабрик убирает потребность сканировать эти два класса. Остальные части приложения могут по-прежнему использовать рефлексию. Из выбора способа регистрации нельзя вывести время запуска. [Spring Framework 6.2, Bean Definition DSL](https://docs.spring.io/spring/reference/6.2/languages/kotlin/bean-definition-dsl.html)

<a id="q32"></a>

## Q32. Почему builder с незаданным обязательным параметром собрал объект без ошибки, а сбой случился при использовании?

```kotlin
data class Request(val url: String)
class Builder {
    var url = ""
    fun build() = Request(url)
}
fun request(init: Builder.() -> Unit) = Builder().apply(init).build()
fun send(request: Request) {
    require(request.url.isNotBlank()) { "URL is required" }
}

fun runExample() = send(request { })
```

Пустой блок оставляет `url = ""`. Эта строка удовлетворяет типу `String` и проходит конструктор Request. Условие непустоты проверяется только в `send`, поэтому исключение появляется там. Для fail-fast добавьте проверку в `build` или потребуйте url при создании результата. В отличие от Q7 свойство инициализировано, а ошибка относится к значению.

Идея паттерна — отделить изменяемое состояние сборки от неизменяемого результата. Функция-билдер принимает lambda с receiver на mutable `Builder`-класс, выполняет её (lambda заполняет поля), а затем `build()` собирает из накопленного состояния immutable-объект. Снаружи остаётся чистый декларативный блок, внутри — управляемая мутабельность.

```kotlin
// Шаг 1: неизменяемый объект (результат)
data class HttpRequest(
    val method: String,
    val url: String,
    val headers: Map<String, String>,
    val body: String?,
    val timeout: Long
)

// Шаг 2: mutable builder с DSL-методами
@HttpDsl
class HttpRequestBuilder {
    var method: String = "GET"
    var url: String = ""
    var body: String? = null
    var timeout: Long = 30_000
    private val headers = mutableMapOf<String, String>()

    fun header(name: String, value: String) {
        headers[name] = value
    }

    fun authorization(token: String) = header("Authorization", "Bearer $token")
    fun contentType(type: String) = header("Content-Type", type)
    fun json() = contentType("application/json")

    internal fun build(): HttpRequest {
        require(url.isNotBlank()) { "URL is required" }
        return HttpRequest(method, url, headers.toMap(), body, timeout)
    }
}

// Шаг 3: top-level функция-точка входа
@DslMarker annotation class HttpDsl

fun httpRequest(init: HttpRequestBuilder.() -> Unit): HttpRequest =
    HttpRequestBuilder().apply(init).build()

// Использование
val request = httpRequest {
    method = "POST"
    url = "https://api.example.com/users"
    authorization("my-token")
    json()
    body = """{"name": "Alice"}"""
    timeout = 5_000
}
```

**Паттерн с вложенными builder-ами:**

```kotlin
// Для сложных структур — вложенные DSL-блоки
data class Pipeline(val stages: List<Stage>)
data class Stage(val name: String, val steps: List<String>)

@DslMarker annotation class PipelineDsl

@PipelineDsl
class PipelineBuilder {
    private val stages = mutableListOf<Stage>()

    fun stage(name: String, init: StageBuilder.() -> Unit) {
        stages += StageBuilder(name).apply(init).build()
    }

    fun build() = Pipeline(stages.toList())
}

@PipelineDsl
class StageBuilder(private val name: String) {
    private val steps = mutableListOf<String>()

    fun step(command: String) { steps += command }
    fun build() = Stage(name, steps.toList())
}

fun pipeline(init: PipelineBuilder.() -> Unit) = PipelineBuilder().apply(init).build()

val ci = pipeline {
    stage("build") {
        step("./gradlew build")
        step("./gradlew test")
    }
    stage("deploy") {
        step("docker build .")
        step("kubectl apply -f k8s/")
    }
}
```

<a id="q33"></a>

## Q33. Почему при вызове функции с trailing lambda пропущенный параметр получил значение по умолчанию?

```kotlin
class Builder { var host = "localhost" }
fun server(port: Int = 8080, init: Builder.() -> Unit): Pair<String, Int> =
    Builder().apply(init).host to port

val address = server { host = "edge.example" }
```

Выражение возвращает пару (`"edge.example"`, 8080). Блок за скобками передаётся последнему функциональному параметру `init`. Аргумент для `port` отсутствует, поэтому действует значение по умолчанию. Запись `server`(443) { ... } задаст порт явно, а без дефолта вызов с одним блоком не скомпилируется. [Kotlin, параметры функций](https://kotlinlang.org/docs/functions.html#parameters)



<a id="q34"></a>

## Q34. В `buildList { add(Cat()); add(Dog()) }` компилятор принимает оба подкласса `Animal`. Почему тип списка не фиксируется по первому элементу?

```kotlin
sealed interface Animal
class Cat : Animal
class Dog : Animal

// Kotlin/JVM 2.4.10. У переменной нет явно заданного типа.
val pets = buildList {
    add(Cat())
    add(Dog())
}
```

При builder inference оба вызова `add` ограничивают один параметр `T`. `Cat` и `Dog` должны быть его подтипами. В этом примере компилятор выводит общий тип `Animal`. Для публичного API можно явно задать `buildList<Animal>` или ожидаемый `List<Animal>`. При `buildList<Cat>` второй `add` уже отвергается. Возвращаемый список имеет интерфейс только для чтения. Изменяемый receiver доступен внутри builder-блока. [Kotlin, builder inference](https://kotlinlang.org/docs/using-builders-with-builder-inference.html)

Для разных типов элементов можно использовать конкретный общий тип из API.

```kotlin
val animals: List<Animal> = buildList {
    add(Cat())
    add(Dog())
}
```

Ограничения берутся из операций DSL, которые связывают тип аргумента с параметром receiver-а. В общем случае вывод может выбрать другой общий тип, если меняются классы, ожидаемый тип или вызовы в блоке. Для стабильной публичной сигнатуры задавайте тип явно.

<a id="q35"></a>

## Q35. Почему опечатка в строковом ключе `operator set` не была обнаружена при компиляции DSL?

```kotlin
class Config {
    private val props = mutableMapOf<String, Int>()
    operator fun set(key: String, value: Int) { props[key] = value }
    fun port() = props.getValue("port")
}
val config = Config().apply { this["prot"] = 443 }
fun start() = config.port()
```

Объявление set принимает любой `String` и хранит значение под точным ключом `"prot"`. start() читает `"port"`, которого нет, и `getValue` выбрасывает `NoSuchElementException`. Для фиксированного набора настроек подойдёт свойство `port` или ключ enum, а произвольные строковые ключи приходится валидировать отдельно.

**Test Data Builder** через Kotlin DSL создаёт тестовые фикстуры декларативно: все поля имеют разумные дефолты, а тест переопределяет только то, что важно для проверки. Это заметно чище конструктора с десятком позиционных параметров, где половина значений — заглушки «лишь бы скомпилировалось».

```kotlin
// Доменный объект
data class Order(
    val id: Long,
    val customerId: Long,
    val items: List<OrderItem>,
    val status: OrderStatus,
    val totalAmount: BigDecimal,
    val createdAt: Instant
)

// DSL Builder
class OrderBuilder {
    var id: Long = 1L
    var customerId: Long = 100L
    var status: OrderStatus = OrderStatus.PENDING
    var createdAt: Instant = Instant.parse("2026-01-01T00:00:00Z")
    private val items = mutableListOf<OrderItem>()

    fun item(init: OrderItemBuilder.() -> Unit) {
        items += OrderItemBuilder().apply(init).build()
    }

    fun build(): Order {
        val resolvedItems = items.toList().ifEmpty { listOf(OrderItemBuilder().build()) }
        return Order(id, customerId, resolvedItems, status,
            resolvedItems.sumOf { it.price }, createdAt)
    }
}

fun order(init: OrderBuilder.() -> Unit = {}): Order =
    OrderBuilder().apply(init).build()

// В тестах:
@Test
fun `should cancel pending order`() {
    val pendingOrder = order {
        id = 42L
        status = OrderStatus.PENDING
        item { productId = 1L; price = BigDecimal("99.99") }
        item { productId = 2L; price = BigDecimal("49.99") }
    }

    val cancelledOrder = orderService.cancel(pendingOrder)
    assertThat(cancelledOrder.status).isEqualTo(OrderStatus.CANCELLED)
}

// Дефолтный объект — один вызов без параметров
val anyOrder = order()
```

**Преимущества перед обычными конструкторами:**
- Все параметры имеют разумные дефолты — тест указывает только значимые
- Читаемость: `order { status = PAID }` vs `Order(1L, 100L, emptyList(), PAID, ...)`
- Переиспользование: `fun paidOrder() = order { status = OrderStatus.PAID }`
- Вложенность: `item { }` создаёт связанные объекты декларативно

<a id="q36"></a>

## Q36. Почему `@DslMarker` на функции builder-а не скрыл внешний receiver во вложенном блоке?

```kotlin
@DslMarker
@Target(AnnotationTarget.FUNCTION)
annotation class ServerDsl

class Server { var host = "localhost" }
class Tls { var enabled = false }

@ServerDsl fun server(block: Server.() -> Unit) = Server().apply(block)
@ServerDsl fun tls(block: Tls.() -> Unit) = Tls().apply(block)

val result = server { tls { host = "edge.example" } }
```

Функции помечены маркером, а типы `Server` и `Tls` и функциональные типы `block` не помечены. Поэтому у неявных receiver-ов нет общего DSL-маркера и присваивание работает. Поместите один маркер на типы обоих receiver-ов или оба использования типа DSL-lambda и разрешите у аннотации соответствующие targets. [Kotlin, type-safe builders](https://kotlinlang.org/docs/type-safe-builders.html#scope-control-dslmarker)

**Operator overloading** в DSL применяют там, где операция естественно выглядит как унарный или математический оператор: «добавить элемент» через `+`, «обратиться по ключу» через `[]`, «настроить блок» через `()`. Цель — убрать имена методов и приблизить код к привычной нотации.

```kotlin
// unaryPlus для добавления элементов
class HtmlListBuilder {
    private val items = mutableListOf<String>()
    operator fun String.unaryPlus() { items += this }
    fun build() = items.toList()
}

fun ul(init: HtmlListBuilder.() -> Unit): List<String> =
    HtmlListBuilder().apply(init).build()

val list = ul {
    +"First item"
    +"Second item"
    +"Third item"
}
// Именно так работает kotlinx.html!
```

**`invoke` для вложенных конфигураций:**

```kotlin
class RouteBuilder(val path: String) {
    operator fun invoke(init: RouteBuilder.() -> Unit) = apply(init)
    fun get(handler: () -> String) { /* регистрация */ }
}

// DSL с invoke:
routes {
    RouteBuilder("/api/users") {
        get { "users list" }
    }
}
```

**`get`/`set` для конфигурации словарём:**

```kotlin
class ConfigBuilder {
    private val props = mutableMapOf<String, Any>()
    operator fun get(key: String): Any? = props[key]
    operator fun set(key: String, value: Any) { props[key] = value }
}

val config = ConfigBuilder().apply {
    this["host"] = "localhost"
    this["port"] = 8080
}
```

**`rangeTo` и `contains` для валидационного DSL:**

```kotlin
infix fun Int.shouldBeIn(range: IntRange): Int {
    require(this in range) { "$this not in $range" }
    return this
}

val age = 25 shouldBeIn (0..150)
```

**Правила применения operator overloading в DSL:**
- Используйте только там, где семантика оператора очевидна без комментария
- `unaryPlus` уместен для «добавить элемент» (HTML, списки, коллекции)
- `invoke` уместен для «настроить блок» объекта по значению
- Не перегружайте арифметические операторы без явной математической семантики

Вариант с аннотированием функциональных типов. С классами из условия вызов `server { tls { host = "edge.example" } }` теперь отклоняется до запуска.

```kotlin
@DslMarker
@Target(AnnotationTarget.TYPE)
annotation class ServerDsl

fun server(block: @ServerDsl Server.() -> Unit) = Server().apply(block)
fun tls(block: @ServerDsl Tls.() -> Unit) = Tls().apply(block)
```

<a id="q37"></a>

## Q37. В Kotlin/JVM 2.4.10 старый режим context receivers недоступен. Как записать зависимость от `Logger` на актуальном синтаксисе?

```kotlin
// Kotlin/JVM 2.4.10 распознаёт -Xcontext-receivers, но отклоняет включение старого режима.
// Новый код должен компилироваться без экспериментальных флагов.
class Logger { fun log(message: String) = println(message) }

context(Logger)
fun announce() {
    log("ready")
}

// Нужно сохранить доступность Logger из окружающего контекста.
```

В Kotlin 2.4 используйте `context(logger: Logger)` перед `fun announce()` и вызов `logger.log("ready")` в теле. Контекстный параметр резолвится по типу из окружения в месте вызова, но не добавляет неявный this в тело. Базовые именованные context parameters стабильны с 2.4.0. При внедрении в 2.2 для новых параметров использовался флаг `-Xcontext-parameters`. Kotlin/JVM 2.4.10 распознаёт аргумент `-Xcontext-receivers` и выдаёт ошибку при проверке настроек языка, если этот аргумент включает старый режим. Для явной передачи аргументов контекста в вызове в 2.4 нужен отдельный экспериментальный флаг `-Xexplicit-context-arguments`. [Kotlin 2.4.0](https://kotlinlang.org/docs/whatsnew24.html#language) и [context parameters](https://kotlinlang.org/docs/context-parameters.html).

Для передачи контекста подходит уже знакомая scope-функция `with`. Блок ниже дополняет определение `Logger` из условия.

```kotlin
context(logger: Logger)
fun announce() {
    logger.log("ready")
}

fun main() {
    with(Logger()) {
        announce()
    }
}
```

Обычное `announce()` вне подходящего контекста не компилируется. Это языковой контракт Kotlin/JVM 2.4, поэтому на скрипт Gradle 8.9 с его встроенным Kotlin 1.9.23 он не распространяется.

<a id="q38"></a>

## Q38. Почему `val Config.token get() = UUID.randomUUID()` возвращает новое значение при каждом чтении?

```kotlin
import java.util.UUID

class Config
val Config.token: UUID get() = UUID.randomUUID()

fun read(config: Config) {
    val first = config.token
    val second = config.token
    println(first)
    println(second)
}
```

Каждое чтение вызывает getter, который в этом примере заново вызывает `UUID.randomUUID()`. Это два независимых вызова генератора, а не строгая гарантия, что значения никогда не совпадут. У extension-свойства нет собственного backing `field`, однако getter может вернуть стабильное значение из `Config`. Обычное `val token = UUID.randomUUID()` в классе создаст значение один раз на экземпляр. [Kotlin, extension properties](https://kotlinlang.org/docs/extensions.html#extension-properties)

Оба подхода создают сконфигурированный объект, но различаются по двум ключевым осям — вложенность конфигурации и совместимость с Java.

Из этих осей и складывается выбор:

| Критерий | DSL (lambda с receiver) | Builder паттерн (Java-стиль) |
|----------|-------------------------|------------------------------|
| Синтаксис | `config { host = "..." }` | `builder.setHost("...")`, затем `builder.build()` |
| Вложенность | Отлично — нативные блоки | Плохо — цепочки flatMap/nested builders |
| Java-интероп | Плохо — неудобно из Java | Отлично — стандартный Java-паттерн |
| Валидация | В `build()` или `init`-блоке | В `build()` |
| IDE-поддержка | Отличная в Kotlin | Отличная везде |
| Иммутабельность | Зависит от контракта результата и копирования | Зависит от контракта результата и копирования |
| Компиляция | Требует Kotlin | Работает из Java/Groovy/Scala |

**Когда выбрать DSL:**
- Проект только на Kotlin
- Нужна иерархическая/вложенная конфигурация (HTML, роутинг, тесты)
- Структура похожа на декларативное описание (CI/CD pipeline, HTML, UI)
- Основная аудитория — Kotlin-разработчики

**Когда выбрать Builder:**
- Библиотека используется из Java
- Линейная, плоская конфигурация без вложенности
- Нужна совместимость с Java frameworks (Jackson, Hibernate)

```kotlin
// DSL — выигрывает при вложенности
val pipeline = pipeline {
    stage("build") {
        step("./gradlew build")
        environment { set("JAVA_HOME", "/usr/lib/jvm/java-17") }
    }
}
```

**Гибридный подход.** Один builder можно использовать из обоих языков. Kotlin-вызов с блоком превращается в настройку того же объекта перед `build()`.
```kotlin
class ServerConfig private constructor(val host: String, val port: Int) {
    class Builder {
        var host: String = "localhost"
        var port: Int = 8080
        fun build() = ServerConfig(host, port)
    }
    companion object {
        fun builder() = Builder()
        operator fun invoke(init: Builder.() -> Unit) =
            Builder().apply(init).build()
    }
}

// Kotlin DSL
val config = ServerConfig {
    host = "prod"
    port = 443
}
```

Из Java `builder()` доступен через `Companion`. Свойства `var` дают обычные setter-ы с результатом `void`, поэтому вызовы записаны отдельно. Оба примера строят конфигурацию с `host = "prod"` и `port = 443`. [Kotlin, вызовы из Java](https://kotlinlang.org/docs/java-to-kotlin-interop.html#static-methods)

```java
ServerConfig.Builder builder = ServerConfig.Companion.builder();
builder.setHost("prod");
builder.setPort(443);
ServerConfig config = builder.build();
```

<a id="q39"></a>

## Q39. Валидационный DSL создаёт новые scope для вложенных блоков и вызывается часто. Откуда берутся дополнительные объекты, если builder-функции не `inline`?

```kotlin
class Field(val name: String) {
    val errors = mutableListOf<String>()
}
class Validator {
    fun field(name: String, rule: Field.() -> Unit) = Field(name).apply(rule)
}
fun validate(validator: Validator, limit: Int) =
    validator.field("items") { if (limit < 1) errors += name }
```

При каждом вызове `field` в коде создаются `Field` и его список ошибок. Блок захватывает `limit`. Встраивание подходящего параметра может убрать объект функции. Выражения создания `Field` и списка останутся в исходном коде. Чтобы оценить реальные аллокации, учитывайте выход результата за пределы вызова и оптимизации JVM. [Kotlin, inline functions](https://kotlinlang.org/docs/inline-functions.html)

**Validation DSL** позволяет объявить правила валидации декларативно и собрать **все** ошибки за один проход. Это его главное отличие от fail-fast через исключения: пользователь видит сразу полный список проблем, а не первую попавшуюся. Ошибки накапливаются в списке внутри scope, а результатом становится `Valid` или `Invalid(errors)`.

```kotlin
// Результат валидации
sealed class ValidationResult {
    object Valid : ValidationResult()
    data class Invalid(val errors: List<String>) : ValidationResult()
}

// Builder правил
class ValidationScope<T>(val value: T) {
    private val errors = mutableListOf<String>()

    fun rule(message: String, predicate: T.() -> Boolean) {
        if (!value.predicate()) errors += message
    }

    fun build(): ValidationResult =
        if (errors.isEmpty()) ValidationResult.Valid
        else ValidationResult.Invalid(errors.toList())
}

fun <T> validate(value: T, init: ValidationScope<T>.() -> Unit): ValidationResult =
    ValidationScope(value).apply(init).build()

// Использование
data class UserRegistration(val name: String, val email: String, val age: Int)

fun validateUser(user: UserRegistration): ValidationResult = validate(user) {
    rule("Name must not be blank") { name.isNotBlank() }
    rule("Email must contain @") { email.contains("@") }
    rule("Age must be 18+") { age >= 18 }
    rule("Age must be realistic") { age <= 150 }
}

val result = validateUser(UserRegistration("", "invalid", 15))
// Invalid(errors=["Name must not be blank", "Email must contain @", "Age must be 18+"])
```

**Расширенный DSL с полями:**

```kotlin
class ObjectValidationScope<T>(val obj: T) {
    private val errors = mutableListOf<String>()

    fun <F> field(name: String, selector: T.() -> F, init: FieldScope<F>.() -> Unit) {
        val fieldValue = obj.selector()
        val fieldScope = FieldScope(name, fieldValue)
        fieldScope.init()
        errors += fieldScope.errors
    }

    fun build() = errors.toList()
}

class FieldScope<F>(val name: String, val value: F) {
    val errors = mutableListOf<String>()

    fun notNull(message: String = "$name must not be null") {
        if (value == null) errors += message
    }
}

fun FieldScope<out String?>.matches(
    regex: Regex,
    message: String = "$name has invalid format"
) {
    val text = value
    if (text != null && !text.matches(regex)) errors += message
}

data class Profile(val zip: String?, val age: Int)

fun validateProfile(profile: Profile): List<String> =
    ObjectValidationScope(profile).apply {
        field("zip", Profile::zip) {
            notNull()
            matches(Regex("[0-9]{5}"))
        }
    }.build()
```

`matches` доступен для строковых полей, включая nullable, и пропускает `null`. Вызов для `Profile::age` отклонит компилятор. В этом примере за обязательность отвечает `notNull()`: для `Profile(null, 20)` получится `["zip must not be null"]`, для `Profile("12", 20)` получится `["zip has invalid format"]`, для `Profile("12345", 20)` список будет пуст.

В Spring результат можно адаптировать к `org.springframework.validation.Validator`. Его контракт использует `supports(Class<*>)` и `validate(target, errors)`. Пример выше остаётся функцией, которая возвращает собственный `ValidationResult`.

<a id="q40"></a>

## Q40. Почему внутренний Kotlin DSL не может добавить синтаксис, которого нет в Kotlin?

```text
Команда пишет API для маршрутов внутри обычного Kotlin/JVM файла.
Требуемая запись должна находиться прямо в теле функции:

route /reports -> GET { report() }

Можно менять функции, типы и операторы библиотеки.
Компилятор и редактор исходного файла остаются штатными.
```

Обычный Kotlin-компилятор сначала разбирает исходник по грамматике Kotlin. Библиотека может менять смысл разрешённых операций через функции и convention-методы, но приведённая комбинация токенов в теле функции этой грамматике не соответствует. Для такого исходного формата нужен отдельный парсер или преобразование до компиляции. Запись `route("/reports") { get { report() } }` использует обычный Kotlin. [Грамматика Kotlin](https://kotlinlang.org/spec/syntax-and-grammar.html)

Граница между двумя видами проходит по одному вопросу: разбирает синтаксис отдельный парсер или компилятор хост-языка.

**Внешний DSL** — самостоятельный язык с собственным синтаксисом и парсером (SQL, YAML, Dockerfile, Regex, CSS). Даёт полную свободу синтаксиса, но ценой отдельного инструментария.

**Внутренний DSL** (embedded DSL) — DSL, построенный средствами host-языка. В Kotlin его собирают из lambda с receiver, operator overloading, infix-функций и `@DslMarker`, а проверяет его обычный компилятор Kotlin.

**Сравнение подходов:**

| Аспект | Внешний DSL | Внутренний Kotlin DSL |
|--------|-------------|----------------------|
| Синтаксис | Полная свобода | Ограничен синтаксисом Kotlin |
| Типобезопасность | Зависит от проверок своего инструмента | Проверки компилятора Kotlin в рамках API |
| IDE поддержка | Требует отдельного плагина | Бесплатно — вся Kotlin IDE |
| Разработка | Нужен отдельный разбор | Нужен API на Kotlin |
| Обучение | Новый синтаксис для пользователей | Kotlin-разработчик уже знает |
| Отладка | Сложно — отдельный runtime | Kotlin debugger работает |
| Расширяемость | Изменение парсера | Extension-функции |
| Вызов из другого языка | Через формат и его инструменты | Через доступный API и правила interop |

**Когда внешний DSL оправдан:**
- Пользователи не программисты (бизнес-аналитики, devops)
- Нужна машинная обработка/трансформация (парсинг YAML в CI/CD)
- Синтаксис принципиально не вписывается в Kotlin (Regex, SQL)
- Файлы конфигурации, которые редактирует не-разработчик

**Когда Kotlin внутренний DSL оправдан:**
- Все пользователи — Kotlin-разработчики
- Нужна типобезопасность и IDE поддержка
- DSL используется внутри Kotlin-кода (тесты, конфигурация, UI)
- Скорость разработки важнее гибкости синтаксиса

```kotlin
// Внутренний DSL — полная проверка компилятором
val query = query<User> {
    where { age greaterThan 18 }
    orderBy { name ascending true }
    limit(10)
}
// Ошибка типа поймается сразу — age не String, нельзя вызвать contains

// Внешний DSL: синтаксис строки проверяет SQL-инструмент.
val sql = "SELECT * FROM users WHERE age > 18"
```

**Компромисс — мультиуровневый подход:** внешний DSL для файлов конфигурации + Kotlin DSL для программного API (пример: Gradle поддерживает и TOML-каталог зависимостей, и Kotlin DSL для `build.gradle.kts`).

## See also

- [Основы Kotlin](kotlin-interview.md) — extension-функции и лямбды как основа DSL
- [Коллекции в Kotlin](kotlin-collections-interview.md) — buildList/buildMap как пример DSL-паттерна
- [Корутины в Kotlin](kotlin-coroutines-interview.md) — корутины активно используют DSL-стиль (launch, async)
- [Kotlin/Java interop](kotlin-interop-java-interview.md) — как DSL выглядит при вызове из Java
- [Исключения в Kotlin](kotlin-exceptions-interview.md) — обработка ошибок в DSL-блоках
- [Сериализация в Kotlin](kotlin-serialization-interview.md) — JsonElement DSL как пример внутреннего DSL
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — Builder и Fluent API как альтернативы DSL
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — Spring Security DSL и Beans DSL на Kotlin
- [Java Core](../java/java-core-interview.md) — сравнение с Java Builder-паттерном

- [Kotlin Coroutines](kotlin-coroutines-interview.md)
- [исключения в Kotlin](kotlin-exceptions-interview.md)
- [интероп Kotlin и Java](kotlin-interop-java-interview.md)
- [Kotlin](kotlin-interview.md)
- [сериализация в Kotlin](kotlin-serialization-interview.md)
- [Шпаргалка: Kotlin DSL](../../../languages/kotlin/kotlin-dsl.md) — теория
