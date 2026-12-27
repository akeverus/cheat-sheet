---
title: "Вопросы на собеседовании: Kotlin"
description: "Комплексное руководство по вопросам собеседования на тему Kotlin: null-safety, классы, корутины, функциональное программирование, делегирование, scope-функции, DSL и интероп с Java."
tags:
  - interview
  - programming-languages
  - kotlin-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Kotlin"
  - "Kotlin interview"
  - "Kotlin собеседование"
prerequisites:
  - "[[kotlin-basics]]"
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: `Kotlin`

Комплексное руководство по вопросам собеседования на тему `Kotlin` для `Senior Java/Kotlin Developer`. Включает детальные объяснения концепций, практические примеры на `Kotlin/JVM`, best practices и troubleshooting.

Основные примеры рассчитаны на Kotlin/JVM 2.4.10 с обычными опциями компилятора. Сравнение с Java использует Java 21. Для корутин используется `kotlinx.coroutines` 1.10.2. Другие режимы и версии указаны в самих заданиях.

## Полезные ссылки

### Официальная документация

- [Kotlin Documentation](https://kotlinlang.org/docs/home.html) — официальная документация
- [Kotlin Language Specification](https://kotlinlang.org/spec/spec.html) — спецификация языка
- [Kotlin Coroutines Guide](https://kotlinlang.org/docs/coroutines-guide.html) — руководство по корутинам

### Baeldung

- [Kotlin Interview Questions — Baeldung](https://www.baeldung.com/kotlin/interview-questions) — подборка вопросов на Baeldung
- [Introduction to the Kotlin Language — Baeldung](https://www.baeldung.com/kotlin/intro) — введение в Kotlin: классы, null-safety, extension functions
- [A Guide to Kotlin's Any, Unit, Nothing — Baeldung](https://www.baeldung.com/kotlin/any-unit-nothing-tutorial) — специальные типы Kotlin
- [Guide to the when{} Block in Kotlin — Baeldung](https://www.baeldung.com/kotlin/when) — when-выражение и его возможности

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Kotlin**
- [Q1. (!) Что такое `Kotlin` и почему он стал популярен?](#q1--что-такое-kotlin-и-почему-он-стал-популярен)
- [Q2. (!) В чём ключевые отличия Kotlin от Java?](#q2--в-чём-ключевые-отличия-kotlin-от-java)
- [Q3. Какова система типов в Kotlin?](#q3-какова-система-типов-в-kotlin)

**Null-safety**
- [Q4. (!) Как реализована null-safety в Kotlin?](#q4--как-реализована-null-safety-в-kotlin)
- [Q5. В чём разница между `?.` и `!!`?](#q5-в-чём-разница-между--и-)
- [Q6. Что такое оператор Элвис `?:` и `let` для работы с null?](#q6-что-такое-оператор-элвис--и-let-для-работы-с-null)

**Функции и лямбды**
- [Q7. (!) Что такое лямбда-выражения и функциональные типы?](#q7--что-такое-лямбда-выражения-и-функциональные-типы)
- [Q8. Что такое функции высшего порядка?](#q8-что-такое-функции-высшего-порядка)
- [Q9. (!) Что такое функции расширения и как они работают?](#q9--что-такое-функции-расширения-и-как-они-работают)
- [Q10. (!) Что такое `inline` функции и зачем они нужны?](#q10--что-такое-inline-функции-и-зачем-они-нужны)
- [Q11. Что такое `infix` функции?](#q11-что-такое-infix-функции)

**Scope-функции**
- [Q12. (!) Что такое scope-функции (`let`, `run`, `with`, `apply`, `also`)?](#q12--что-такое-scope-функции-let-run-with-apply-also)

**Классы и объекты**
- [Q13. (!) Что такое `data class`?](#q13--что-такое-data-class)
- [Q14. (!) Что такое `sealed class` и `sealed interface`?](#q14--что-такое-sealed-class-и-sealed-interface)
- [Q15. (!) В чём разница между `class`, `object` и `companion object`?](#q15--в-чём-разница-между-class-object-и-companion-object)
- [Q16. Какие типы конструкторов есть в Kotlin?](#q16-какие-типы-конструкторов-есть-в-kotlin)
- [Q17. Что такое `enum class` и чем он отличается от `sealed class`?](#q17-что-такое-enum-class-и-чем-он-отличается-от-sealed-class)
- [Q18. Что такое `value class` (inline class)?](#q18-что-такое-value-class-inline-class)

**Свойства и модификаторы**
- [Q19. (!) В чём разница между `var`, `val` и `const val`?](#q19--в-чём-разница-между-var-val-и-const-val)
- [Q20. (!) В чём разница между `lazy` и `lateinit`?](#q20--в-чём-разница-между-lazy-и-lateinit)
- [Q21. Что такое `Visibility Modifiers` в Kotlin?](#q21-что-такое-visibility-modifiers-в-kotlin)
- [Q22. Что такое ключевое слово `open` и почему классы по умолчанию `final`?](#q22-что-такое-ключевое-слово-open-и-почему-классы-по-умолчанию-final)
- [Q23. Как работают пользовательские геттеры и сеттеры?](#q23-как-работают-пользовательские-геттеры-и-сеттеры)

**Generics и вариантность**
- [Q24. (!) Что такое `Generics` и как работает вариантность (`in`, `out`)?](#q24--что-такое-generics-и-как-работает-вариантность-in-out)
- [Q25. Что такое `reified` type parameters?](#q25-что-такое-reified-type-parameters)
- [Q26. Что такое `Type Inference`?](#q26-что-такое-type-inference)

**Делегирование**
- [Q27. (!) Что такое делегирование классов и свойств?](#q27--что-такое-делегирование-классов-и-свойств)

**Операторы и выражения**
- [Q28. Что такое выражение `when` и чем оно лучше `switch`?](#q28-что-такое-выражение-when-и-чем-оно-лучше-switch)
- [Q29. Что такое перегрузка операторов?](#q29-что-такое-перегрузка-операторов)
- [Q30. В чём разница между `==` и `===`?](#q30-в-чём-разница-между--и-)
- [Q31. Как работает деструктуризация (`destructuring declarations`)?](#q31-как-работает-деструктуризация-destructuring-declarations)

**Коллекции и последовательности**
- [Q32. (!) В чём разница между `List` и `MutableList`?](#q32--в-чём-разница-между-list-и-mutablelist)
- [Q33. В чём разница между `Sequence` и `Iterable`?](#q33-в-чём-разница-между-sequence-и-iterable)
- [Q34. В чём разница между `map` и `flatMap`?](#q34-в-чём-разница-между-map-и-flatmap)

**Корутины (обзор)**
- [Q35. (!) Что такое корутины и чем они отличаются от потоков?](#q35--что-такое-корутины-и-чем-они-отличаются-от-потоков)
- [Q36. Что такое `CoroutineScope`, `Job` и `Dispatcher`?](#q36-что-такое-coroutinescope-job-и-dispatcher)
- [Q37. В чём разница между `launch` и `async`?](#q37-в-чём-разница-между-launch-и-async)

**Интероп с Java**
- [Q38. (!) Какая польза от `@JvmStatic`, `@JvmOverloads` и `@JvmField`?](#q38--какая-польза-от-jvmstatic-jvmoverloads-и-jvmfield)
- [Q39. Что такое плагины `allOpen` и `noArg`?](#q39-что-такое-плагины-allopen-и-noarg)

**Продвинутые темы**
- [Q40. Что такое `Reflection API` в Kotlin?](#q40-что-такое-reflection-api-в-kotlin)
- [Q41. Как работает интерполяция строк (string templates)?](#q41-как-работает-интерполяция-строк-string-templates)
- [Q42. Что такое `contracts` в Kotlin?](#q42-что-такое-contracts-в-kotlin)
- [Q43. (!) Какие best practices при написании идиоматичного Kotlin-кода?](#q43--какие-best-practices-при-написании-идиоматичного-kotlin-кода)
- [Q44. Что такое `typealias` и когда его использовать?](#q44-что-такое-typealias-и-когда-его-использовать)
- [Q45. Что такое `object expression` (анонимный объект) и чем отличается от `object declaration`?](#q45-что-такое-object-expression-анонимный-объект-и-чем-отличается-от-object-declaration)

---

## Q1. (!) Что такое `Kotlin` и почему он стал популярен?

```text
Сервис скидок на Java 21 уже публикует интерфейс Discount. Команда хочет реализовать
один тариф на Kotlin/JVM 2.4.10 и оставить Java-клиента. Другой модуль нужен в
браузере и iOS. Что можно перенести по частям и какие цели компиляции доступны?
```

**Разбор примера.** Например, Java-интерфейс `Discount` с методом `int apply(int amount)` может реализовать `class Fixed : Discount { override fun apply(amount: Int) = amount - 5 }`. Прежний Java-клиент вызывает `new Fixed().apply(100)` и получает `95`. Сборка должна включать Kotlin и требуемые runtime-зависимости, а байткод должен подходить целевой JVM. Для браузера есть Kotlin/JS и Kotlin/Wasm, для iOS используется Kotlin/Native. Общий код ограничен API выбранных целей. [Java interop](https://kotlinlang.org/docs/java-to-kotlin-interop.html), [цели Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform/multiplatform-dsl-reference.html#targets), [Android Kotlin-first](https://developer.android.com/kotlin/first).

`Kotlin`, статически типизированный язык от JetBrains, поддерживает цели `JVM`, `JavaScript`, `Native` и `WebAssembly`. С 2019 года Google рекомендует его как основной язык для Android-разработки.

Популярность языка объясняется сочетанием прагматичных решений: nullable-типы, лаконичные конструкции и возможность постепенно внедрять Kotlin в проекты на JVM. Эти средства снижают риск отдельных ошибок, но не устраняют их автоматически. Главные причины:

| Характеристика | Описание |
|---|---|
| **Null-safety** | Система типов различает nullable и non-nullable ссылки и снижает риск NPE |
| **Лаконичность** | Вывод типов, свойства и data-классы сокращают повторяющийся код |
| **Интероп с Java** | Код Kotlin/JVM может вызывать Java-код и наоборот; границы API нужно проверять |
| **Корутины** | Язык поддерживает `suspend`; большинство средств запуска даёт `kotlinx.coroutines` |
| **Multiplatform** | Общий код для выбранных целей, отдельный код для платформенных API |

Ключевой практический аргумент — постепенная миграция. `Kotlin/JVM` компилируется в байткод JVM и поддерживает двусторонние вызовы с Java ([Spring Boot](../../frameworks/spring/spring-boot-interview.md), `Hibernate`, `Gradle` с Kotlin DSL). Kotlin-классы можно добавлять по одному, проверяя совместимость публичного API и nullability.

## Q2. (!) В чём ключевые отличия Kotlin от Java?

```text
Сравните Kotlin/JVM 2.4.10 и Java 21. У пользователя обязательное имя и необязательная
почта. Записи сравнивают по данным, иногда нужен другой экземпляр с новым именем.
Java позволяет использовать record и аннотации nullability. Что меняет каждый язык?
```

**Разбор примера.** В Kotlin `data class User(val name: String, val email: String?)` различает типы статически и даёт `user.copy(name = "Lin")`. В Java 21 `record User(String name, String email) {}` тоже получает сравнение по компонентам и аксессоры. Для обязательного имени можно добавить проверку `Objects.requireNonNull(name)` в компактный конструктор, а для копии вызвать конструктор с новым именем и прежним `user.email()`. Аннотации помогают внешнему анализу Java. [Data classes](https://kotlinlang.org/docs/data-classes.html), [JLS 21, record](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10).

Kotlin добавляет nullable-типы и smart cast, сокращает повторяющийся код через свойства и data-классы, а также поддерживает функции расширения и `suspend`. Эти механизмы отличаются от Java по контрактам, а не только по синтаксису.

| Аспект | `Kotlin` | `Java` |
|---|---|---|
| Null-safety | Встроена в систему типов (`String?`) | Аннотации помогают анализу, но nullable-ссылка не отдельный тип языка |
| Data-классы | `data class` обычно получает `equals`, `hashCode`, `toString`, `copy` | `record` даёт сходные операции, но с другим контрактом |
| Расширения | Extension functions / properties | Нет аналога |
| Корутины | `suspend fun`; запуск и координация обычно через библиотеку | `CompletableFuture`, Virtual Threads (Java 21+) |
| Проверка типа | Smart cast после проверки при стабильном значении | Pattern matching для ряда проверок типа |
| По умолчанию | Классы `final`, свойства с `val` или `var` | Обычные классы не `final`, поля зависят от объявления |
| Scope-функции | `let`, `run`, `apply`, `also`, `with` | Нет |
| Singleton | `object` declaration | Например, enum с одной константой |

```text
Kotlin: data class User(val name: String, val email: String?)

Java 21: record User(String name, String email) {
    User { java.util.Objects.requireNonNull(name); }
}

У обеих записей есть равенство по данным. При копировании с новым именем
Kotlin подставляет прежнюю почту, если параметр email не передан в copy().
```

Подробнее о совместимости — [интероп Kotlin и Java](kotlin-interop-java-interview.md).

## Q3. Какова система типов в Kotlin?

```kotlin
fun stop(): Nothing = error("missing")
fun label(input: String?): String = input ?: stop()
fun note(): Unit = Unit
fun accept(x: Any?) = x
// Какие из accept(1), accept(null), accept(note()) допустимы?
// Почему тело label подходит для String? Примет ли параметр Any значение null?
```

```mermaid
graph LR
    A["1"] --> P["accept(x: Any?)"]
    B["null"] --> P
    C["note()"] --> P
    D["input: String?"] --> L["label(input)"]
```

**Разбор примера.** Все три вызова `accept` допустимы. `Any` принимает `1` и `Unit`, а для `null` нужен `Any?`. Если `input` равен `null`, `stop()` бросает исключение, поэтому у `label` любой нормально возвращённый результат имеет тип `String`. На JVM `Int` в параметре `Any?` представлен объектом, а в обычном параметре `Int` может быть `int`. [Система типов](https://kotlinlang.org/spec/type-system.html), [числа на JVM](https://kotlinlang.org/docs/numbers.html#boxing-and-caching-numbers-on-the-java-virtual-machine).

Система типов Kotlin не разделяет «примитивы» и «объекты» так, как Java: `Int`, `Boolean` и `Char` участвуют в общей системе типов. `Any` — верхний тип для ненулевых значений, `Any?` включает также `null`. На JVM представление может быть примитивным или объектным в зависимости от контекста, поэтому стоимость упаковки нужно учитывать отдельно.

```mermaid
graph TD
    AnyNullable["Any? — включает null"] --> Any["Any — верхний ненулевой тип"]
    Any --> Number
    Any --> String
    Any --> Boolean
    Any --> Char
    Any --> Unit["Unit (одно значение)"]
    Number --> Int
    Number --> Long
    Number --> Double
    Number --> Float
    Any --> Collection
    Collection --> List
    Collection --> Set
    Any --> Map
    Nothing["Nothing — подтип всех типов"]
```

Особую роль играют три «специальных» типа — их часто спрашивают именно для проверки понимания системы типов:

- **`Any`** — верхний тип для ненулевых значений; для nullable-значений используют `Any?`. Это не прямой эквивалент всего API `java.lang.Object`.
- **`Unit`** — аналог `void`, но это полноценный тип-singleton с единственным значением. Благодаря этому функцию, возвращающую `Unit`, можно подставлять туда, где ожидается значение (например, в обобщённый код).
- **`Nothing`** — подтип сразу всех типов. Функция, возвращающая `Nothing`, никогда не завершается нормально (`throw` или бесконечный цикл). Это позволяет компилятору понимать, что после вызова такой функции код недостижим — отсюда смарт-каст в примере ниже.
- **Nullable-типы.** `String?` допускает строки и `null`. У `String` такого значения нет. Компилятор проверяет использование этих типов. На границах JVM возможны также проверки во время выполнения.

```kotlin
fun fail(message: String): Nothing {
    throw IllegalArgumentException(message)
}

fun demand(input: String?): String = input ?: fail("input is null")
```

## Q4. (!) Как реализована null-safety в Kotlin?

```kotlin
class Box(var text: String?)
fun fromBox(b: Box): Int {
    if (b.text != null) return b.text.length
    return 0
}
// Kotlin/JVM 2.4.10. Сравните с таким же if для локального параметра s: String?.
// Что компилируется и как сохранить контракт fromBox?
```

**Разбор примера.** У локального параметра `s` проверка `s != null` позволяет читать `s.length` в ветви. `b.text` является изменяемым свойством. Его повторное чтение может дать другое значение, поэтому компилятор отклонит smart cast. `return b.text?.length ?: 0` читает свойство один раз. Для более сложной ветви сохраните значение в локальном `val` и проверяйте его. [Smart cast prerequisites](https://kotlinlang.org/docs/typecasts.html#smart-cast-prerequisites).

Nullability входит в статическую систему типов: `String` не допускает `null`, а `String?` допускает. Потенциально nullable-значение нельзя напрямую использовать как ненулевой receiver, например читать его `length`. Нужны доказательство ненулевости для smart cast, безопасный вызов `?.` либо явное утверждение `!!`, которое проверяется уже во время выполнения.

```kotlin
data class User(val name: String)

fun show(user: User?, value: Any?) {
    val length: Int? = user?.name?.length
    val displayName: String = user?.name ?: "Anonymous"
    println("$length / $displayName")

    if (user != null) {
        println(user.name) // smart cast локального параметра
    }
    val text: String? = value as? String
    println(text ?: "not a String")
    user?.let { println("User: ${it.name}") }
}

fun main() {
    show(null, 42)
    show(User("Kotlin"), "text")
}
```

- `?.` пропускает обращение при null receiver; `?:` выбирает запасное выражение при null слева.
- `as?` возвращает null при несовместимом типе; `!!` возвращает ненулевое значение или бросает NPE при null. Это явное утверждение инварианта, а не способ доказать его компилятору заранее.
- Smart cast возможен, только когда компилятор может считать проверенное значение стабильным. У изменяемого свойства или custom getter такой гарантии может не быть. Расширения с nullable receiver, например `isNullOrEmpty()`, могут вызываться и без `?.`.

**Оговорка о generics:** нельзя считать любой параметр `T` ненулевым. Без ограничения его верхняя граница — `Any?`, поэтому `T` может быть, например, `String?`. Ограничение `<T : Any>` исключает nullable type arguments. Сравнение `String`/`String?` выше не является универсальным утверждением о любом generic `T`.

Null-safety снижает риск NPE, но не исключает его полностью: `!!`, явный throw и ошибки инициализации могут привести к нему и без Java. При Java-интеропе API без распознанной nullability-информации могут давать platform types (`String!` — обозначение IDE, не синтаксис объявления Kotlin). Проверки для них ослаблены; принятие null за `String` может закончиться runtime-проверкой и NPE. Распознанные nullability-аннотации Java уточняют тип, поэтому не все Java-ссылки остаются platform types. [Null safety](https://kotlinlang.org/docs/null-safety.html), [generic upper bounds](https://kotlinlang.org/docs/generics.html#upper-bounds), [Java platform types и аннотации](https://kotlinlang.org/docs/java-interop.html#null-safety-and-platform-types).

## Q5. В чём разница между `?.` и `!!`?

```kotlin
fun first(s: String?) = s?.take(1)
fun second(s: String?) = s!!.take(1)
// Kotlin/JVM 2.4.10. Вызовите каждую функцию отдельно с null и "Ada".
// Какие результаты, типы и исключения получатся?
```

**Разбор примера.** С `"Ada"` обе функции возвращают `"A"`. Тип результата `first` равен `String?`, а `second` возвращает `String` при успешном завершении. Для `null` первая возвращает `null`, вторая бросает `NullPointerException` до вызова `take`.

Оба оператора применяют к значению, которое может быть `null`. `?.` пропускает вызов при `null` и возвращает `null`; `!!` утверждает, что значение не `null`, и при ошибочном предположении выбрасывает исключение.

**Оператор безопасного вызова `?.`** — если объект `null`, выражение возвращает `null` без исключений:

```kotlin
val name: String? = null
println(name?.length)    // null (без NPE)
println(name?.uppercase()) // null
```

**Not-null assertion `!!`** — превращает результат в ненулевой тип и при `null` выбрасывает `NullPointerException` на Kotlin/JVM. Переход к этому типу исключения произошёл в Kotlin 1.4; для ответа о семантике оператора важнее сам факт ошибки, чем исторический класс исключения:

```kotlin
val name: String? = null
println(name!!.length)   // NullPointerException!
```

Выбирайте `?.`, когда отсутствие значения — нормальный сценарий. `!!` уместен, если ненулевое значение гарантирует инвариант, который компилятор не может доказать, и нарушение инварианта должно немедленно обнаружиться. Когда нужно явно описать ошибку или запасной путь, используйте `?:`, `requireNotNull`, `checkNotNull` либо ранний `return`. [Kotlin Null safety](https://kotlinlang.org/docs/null-safety.html), [Kotlin 1.4](https://kotlinlang.org/docs/whatsnew14.html).

## Q6. Что такое оператор Элвис `?:` и `let` для работы с null?

```kotlin
fun probe(s: String?) {
    println(s.let { println("plain"); it?.takeIf(String::isNotBlank) })
    println(s?.let { println("safe"); it.takeIf(String::isNotBlank) }
        ?: run { println("fallback"); "?" })
}
// Проследите вызовы probe(null), probe(" "), probe("Ada") по отдельности.
```

**Разбор примера.** `probe(null)` печатает `plain → null → fallback → ?`, `probe(" ")` печатает `plain → null → safe → fallback → ?`, `probe("Ada")` печатает `plain → Ada → safe → Ada`. Обычный `let` выполняется во всех трёх случаях. При пробеле безопасный вызов выполняет блок, но его результат тоже приводит к запасной ветви.

`?:` выбирает левое значение, если оно не null, иначе вычисляет правое выражение. Правая часть вычисляется **только при null слева**; это может быть запасное значение, `throw` или ранний `return`.

```kotlin
fun greeting(name: String?): String {
    val present = name ?: return "No name"
    return "Hello, $present"
}

fun main() {
    val missing: String? = null
    println(missing ?: "Unknown") // Unknown
    println(greeting(null))       // No name
    println(greeting("Kotlin"))   // Hello, Kotlin
}
```

`let` передаёт receiver аргументом `it` и возвращает результат лямбды. Сам по себе он **не проверяет null**: при обычном вызове `value.let { ... }` блок получает и nullable-значение, включая null. В конструкции `value?.let { ... }` пропуск блока обеспечивает именно `?.`; внутри вызванного блока `it` ненулевой.

```kotlin
fun main() {
    val missing: String? = null
    println(missing.let { it ?: "let saw null" }) // let saw null
    println(missing?.let { it.uppercase() })     // null — блок пропущен

    val supplied: String? = "   "
    val label = supplied?.let { text ->
        if (text.isBlank()) null else text.trim()
    } ?: "Unknown"
    println(label) // Unknown, хотя исходная строка не null
}
```

В цепочке `value?.let { transform(it) } ?: fallback` Elvis проверяет **результат всей левой части**. Fallback нужен не только при null receiver, но и когда вызванный блок вернул null. Исключение из блока не превращается в null и не перехватывается Elvis. Для утверждения об ошибке можно явно написать `value ?: throw IllegalArgumentException("value required")`; выбирайте это, если отсутствие значения нарушает контракт, а не должно давать запасной результат. [Elvis operator](https://kotlinlang.org/docs/null-safety.html#elvis-operator), [let API](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/let.html), [scope-functions let](https://kotlinlang.org/docs/scope-functions.html#let).

## Q7. (!) Что такое лямбда-выражения и функциональные типы?

```kotlin
val twice: (Int) -> Int = { it * 2 }
val suffix: StringBuilder.() -> Unit = { append("!") }
// Чему равен listOf(2, 3).map(twice)? Что напечатает b после b.suffix(),
// если b = StringBuilder("Hi")? Что доступно в каждом блоке?
```

**Разбор примера.** `map(twice)` возвращает `[4, 6]`. `twice` принимает `Int`, доступный как `it`. `suffix` получает `StringBuilder` как `this` и возвращает `Unit`. После вызова `b.suffix()` строка в буфере равна `Hi!`. [Функциональные типы](https://kotlinlang.org/docs/lambdas.html#function-types).

Лямбда-выражение — это анонимная функция, записанная как значение, которое можно сохранить в переменную, передать в другую функцию или вернуть из неё. Это возможно потому, что в Kotlin функции — **граждане первого класса**: у функций есть собственные типы (функциональные типы вида `(Int, Int) -> Int`), и переменная такого типа хранит вызываемое значение.

```kotlin
// Функциональный тип: (Int, Int) -> Int
val sum: (Int, Int) -> Int = { a, b -> a + b }

// it — неявное имя единственного параметра
val double: (Int) -> Int = { it * 2 }

// Trailing lambda — лямбда вынесена за скобки
val evens = listOf(1, 2, 3, 4, 5).filter { it % 2 == 0 }

// Ссылка на функцию (function reference)
fun isPositive(n: Int) = n > 0
val positives = listOf(-1, 2, -3, 4).filter(::isPositive)
```

Функциональный тип с `receiver` — основа для DSL (подробнее в [DSL в Kotlin](kotlin-dsl-interview.md)):

```kotlin
// Тип: StringBuilder.() -> Unit
fun buildGreeting(block: StringBuilder.() -> Unit): String {
    return StringBuilder().apply(block).toString()
}

val greeting = buildGreeting {
    append("Hello, ")
    append("Kotlin!")
}
```

## Q8. Что такое функции высшего порядка?

```kotlin
fun evaluate(x: Int, f: (Int) -> Int) = f(x)
fun scale(factor: Int): (Int) -> Int = { it * factor }
fun sum(x: Int, y: Int) = x + y
// Какие функции относятся к высшему порядку?
// Что даст evaluate(5, scale(3)) и откуда берётся множитель?
```

**Разбор примера.** `evaluate` принимает функциональное значение, `scale` его возвращает, а `sum` работает только с числами. `scale(3)` возвращает лямбду, захватывающую `factor = 3`, поэтому `evaluate(5, scale(3))` даёт `15`.

Функция высшего порядка (higher-order function, HOF) — это функция, которая принимает другую функцию как параметр или возвращает функцию. Возможно это благодаря тому, что функции в Kotlin — значения первого класса (см. Q7). HOF — основа декларативного стиля: вместо ручного цикла вы описываете «что сделать с элементом», а как именно его обойти, решает сама функция.

```kotlin
// Принимает функцию как параметр
fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

val sum = calculate(10, 5) { x, y -> x + y }       // 15
val diff = calculate(10, 5) { x, y -> x - y }      // 5

// Возвращает функцию
fun multiplier(factor: Int): (Int) -> Int = { it * factor }
val triple = multiplier(3)
println(triple(5))  // 15
```

Стандартная библиотека `Kotlin` активно использует HOF: `map`, `filter`, `reduce`, `fold`, `groupBy`, `flatMap` и др. (подробнее в [коллекциях Kotlin](kotlin-collections-interview.md)).

## Q9. (!) Что такое функции расширения и как они работают?

```kotlin
open class Shape { open fun draw() = "base" }
class Circle : Shape() { override fun draw() = "round" }
fun Shape.name() = "shape"
fun Circle.name() = "circle"
val s: Shape = Circle()
val c = Circle()
// Что вернут s.name(), c.name() и s.draw()?
```

**Разбор примера.** `s.name()` равно `"shape"`, `c.name()` равно `"circle"`. При выборе перегрузки расширения компилятор использует статический тип receiver. `s.draw()` равно `"round"` благодаря виртуальному вызову члена `Circle`. [Extensions](https://kotlinlang.org/docs/extensions.html#extensions-are-resolved-statically).

Функции расширения (extension functions) позволяют «дописать» новый метод к уже существующему классу — **без изменения его исходного кода** и **без наследования**. Это лишь синтаксический сахар: внутри `this` указывает на объект-получатель, но реального доступа к внутренностям класса функция не получает. Главная польза — вызывать утилитарную логику в естественном виде `obj.helper()` вместо `Helper.process(obj)`.

```kotlin
// Расширение для String
fun String.wordCount(): Int = trim().split("\\s+".toRegex()).count { it.isNotEmpty() }

fun main() = println("Hello Kotlin World".wordCount()) // 3

// Расширение для коллекций
fun <T> List<T>.secondOrNull(): T? = if (size >= 2) this[1] else null

// Extension property
val String.lastChar: Char
    get() = this[length - 1]
```

**Важные нюансы** (часто спрашивают на собеседовании):

1. **Разрешаются статически.** Компилятор выбирает расширение по статическому типу выражения в точке вызова, с учётом smart cast. После проверки `is Circle` внутри ветви статический тип стабильного `shape` позволяет выбрать расширение для `Circle`. [Smart casts](https://kotlinlang.org/docs/typecasts.html#smart-casts).

```kotlin
open class Shape
class Circle : Shape()

fun Shape.name() = "Shape"
fun Circle.name() = "Circle"

fun main() {
    val shape: Shape = Circle()
    println(shape.name()) // Shape
    if (shape is Circle) {
        println(shape.name()) // Circle
    }
}
```

2. Расширение само по себе не даёт прав доступа к закрытым членам receiver. Права определяет место объявления.
3. Top-level-расширение на JVM обычно компилируется в статический метод с receiver как первым параметром. У member-расширения есть также объект, в котором оно объявлено. Переопределение такого расширения может зависеть от типа этого объекта, а перегрузка по extension receiver выбирается статически.
4. Применимый член класса имеет приоритет перед одноимённым расширением. Если сигнатура члена не подходит, применимое расширение может быть вызвано.

## Q10. (!) Что такое `inline` функции и зачем они нужны?

```kotlin
inline fun <T> once(block: () -> T): T = block()
fun result(): Int {
    once { return 7 }
    return 9
}
// Что вернёт result()? Рассмотрите по отдельности замену block
// на crossinline block и на noinline block в объявлении once.
```

**Разбор примера.** `return 7` выходит из `result`. В обоих отдельных вариантах с `crossinline` и `noinline` компилятор отклоняет нелокальный `return`. Локальный `return@once` возвращает значение из лямбды. Возможность убрать функциональный объект касается конкретной формы вызова и не гарантирует, что весь код обойдётся без аллокаций. [Inline functions](https://kotlinlang.org/docs/inline-functions.html).

`inline` встраивает тело функции в место вызова и обычно встраивает переданные ей лямбды. Это может убрать создание функционального объекта и вызов через него, но зависит от формы лямбды: параметр `noinline` не встраивается. Код на месте вызова при этом увеличивается, поэтому выгоду оценивают по конкретному случаю.

```kotlin
inline fun <T> measureTime(block: () -> T): T {
    val start = System.nanoTime()
    val result = block()
    println("Took ${System.nanoTime() - start} ns")
    return result
}

fun main() { println(measureTime { (1..3).sum() }) }
```

У подходящего inline-параметра разрешён нелокальный `return` из функции, содержащей вызов. Для `noinline` и `crossinline` он запрещён. Inline-функция также может объявлять `reified`-параметр типа (см. Q25).

**Когда использовать**: прежде всего для небольших функций с лямбда-параметрами, когда важны накладные расходы на их вызов или нужны `reified` и допустимый нелокальный `return`. Стандартные scope-функции (`let`, `run`, `apply`, `also`, `with`) объявлены `inline`. Для функций без встраиваемых лямбд и `reified` компилятор предупреждает, что инлайнинг, вероятно, невыгоден.

**`noinline`** — запрещает инлайнинг конкретного лямбда-параметра (например, если эту лямбду нужно сохранить в переменную или передать дальше):

```kotlin
inline fun foo(inlined: () -> Unit, noinline notInlined: () -> Unit) { ... }
```

**`crossinline`** — лямбда остаётся встроенной, но из неё запрещён нелокальный `return`. Нужен, когда лямбда вызывается не напрямую, а из другого контекста (например, внутри `Thread`), где такой `return` был бы небезопасен:

```kotlin
inline fun runInThread(crossinline block: () -> Unit) {
    Thread { block() }.start() // block не может сделать return из runInThread
}
```

## Q11. Что такое `infix` функции?

```kotlin
infix fun Int.shiftBy(n: Int): Int = this shl n
// Сравните 1 shiftBy 1 + 1 и 1.shiftBy(1) + 1.
// Допустимы ли n: Int = 1 или vararg n: Int у infix-функции?
```

**Разбор примера.** В `1 shiftBy 1 + 1` сначала вычисляется `1 + 1`, результат равен `4`. В `1.shiftBy(1) + 1` сначала выполняется вызов с аргументом `1`, результат равен `3`. Единственный параметр `infix` не может быть `vararg` или иметь значение по умолчанию. [Infix notation](https://kotlinlang.org/docs/functions.html#infix-notation).

Модификатор `infix` разрешает вызов без точки и скобок, например `a power b` вместо `a.power(b)`. Стандартная библиотека использует эту форму для `1 to "a"`. Модификатор применим, только если функция: (1) является членом класса или extension-функцией и (2) принимает ровно один параметр, без `vararg` и default-значения.

```kotlin
infix fun Int.power(exp: Int): Int {
    require(exp >= 0)
    var result = 1
    repeat(exp) { result *= this }
    return result
}

val result = 2 power 10   // 1024 (вместо 2.power(10))

// Стандартные infix-функции:
val pair = "key" to "value"       // Pair
val result2 = true and false      // Boolean
```

В `power` отрицательные степени исключены, результат ограничен диапазоном `Int`. Запись `5 in 1..10` использует оператор `contains`, который из-за своего синтаксиса не требует `infix`.

## Q12. (!) Что такое scope-функции (`let`, `run`, `with`, `apply`, `also`)?

```kotlin
class Config(var port: Int)
val c = Config(80)
// В c.let, c.run, with(c), c.apply и c.also нужно прочитать port
// и последним выражением блока вычислить port + 1.
// Как обратиться к c и какой тип и значение вернёт каждый вызов?
```

**Разбор примера.** В `let` и `also` порт доступен через `it.port`, в `run`, `with` и `apply` через `port` или `this.port`. `let`, `run` и `with` возвращают `81` типа `Int`. `apply` и `also` возвращают тот же `Config`, его порт остаётся `80`. [Scope functions](https://kotlinlang.org/docs/scope-functions.html).

Scope-функции — пять стандартных функций, выполняющих блок кода «в контексте» объекта, чтобы обращаться к нему компактно, без повторения имени переменной. Они различаются всего по двум осям, и именно их и спрашивают: **как объект доступен внутри** (`this` или `it`) и **что функция возвращает** (сам объект или результат лямбды). Из этих двух осей и выводится выбор нужной функции.

| Функция | Объект как | Возвращает | Типичное использование |
|---------|-----------|-----------|----------------------|
| `let` | `it` | результат лямбды | null-check, преобразование |
| `run` | `this` | результат лямбды | конфигурация + вычисление |
| `with` | `this` | результат лямбды | группировка вызовов с объектом как первым аргументом |
| `apply` | `this` | сам объект | конфигурация объекта (builder) |
| `also` | `it` | сам объект | побочные эффекты (логирование) |

```kotlin
// let — работа с nullable
val name: String? = "Kotlin"
name?.let { println("Length: ${it.length}") }

// apply — конфигурация объекта
val config = HttpClient().apply {
    timeout = 30_000
    retries = 3
    baseUrl = "https://api.example.com"
}

// also — побочный эффект (logging, validation)
val user = createUser()
    .also { log.info("Created user: ${it.id}") }
    .also { require(it.isValid()) }

// run — вычисление с контекстом
val greeting = user.run { "Hello, $name! Age: $age" }

// with — группировка вызовов
with(canvas) {
    drawRect(0, 0, 100, 100)
    drawText("Hello", 50, 50)
    drawLine(0, 0, 100, 100)
}
```

У `run` есть также перегрузка без receiver, `run { ... }`.

**На собеседовании** удобно держать в голове связку «возвращает → используй»: нужен сам объект (конфигурация, side-effect) — бери `apply`/`also`; нужен результат вычисления — бери `let`/`run`/`with`. А `this`-вариант (`run`, `apply`, `with`) удобен, когда внутри много вызовов методов объекта, а `it`-вариант (`let`, `also`) — когда объект передаётся как аргумент или есть риск спутать его с внешним `this`.

## Q13. (!) Что такое `data class`?

```kotlin
data class User(val id: Int, val roles: MutableList<String>) {
    var note: String = "new"
}
// У a = User(7, mutableListOf("reader")) меняем note на "edited".
// Затем b = a.copy() и b.roles.add("writer").
// Чему равны a == b, a.roles === b.roles и b.note?
```

**Разбор примера.** `a == b` и `a.roles === b.roles` дают `true`, у `b.note` значение `"new"`. Сгенерированный `copy` заново вызывает конструктор с теми же ссылками на свойства, если аргументы не заменили явно. Список `roles` общий, а свойство из тела инициализируется заново. [Data classes, shallow copy](https://kotlinlang.org/docs/data-classes.html#copying).

`data class` — класс для хранения данных. Компилятор генерирует `copy()` и `componentN()` по свойствам первичного конструктора, а также `equals()`, `hashCode()` и `toString()`, если их не задали явно и не унаследовали как `final`. Такое поведение сокращает повторяющийся код; конкретная семантика равенства зависит от доступной реализации `equals()`.

```kotlin
data class User(
    val name: String,
    val email: String,
    val age: Int = 0
)

val user1 = User("Alice", "alice@mail.com", 30)
val user2 = user1.copy(name = "Bob")  // копия с изменённым полем

// Деструктуризация
val (name, email, age) = user1

// toString()
println(user1) // User(name=Alice, email=alice@mail.com, age=30)

// equals по значению
println(user1 == User("Alice", "alice@mail.com", 30)) // true
```

**Ограничения и нюансы:**
- Должен иметь хотя бы один параметр в primary constructor
- Параметры конструктора объявляют с `val` или `var`. `val` защищает свойство от повторного присваивания.
- Не может быть `abstract`, `open`, `sealed` или `inner`
- Сгенерированные `equals` и `hashCode` учитывают свойства первичного конструктора. Свойства тела могут участвовать в вашей собственной реализации.

```kotlin
data class Tricky(val id: Int) {
    var name: String = ""  // НЕ участвует в equals/hashCode!
}
```

## Q14. (!) Что такое `sealed class` и `sealed interface`?

```kotlin
sealed interface Result
data class Ok(val body: String) : Result
data class Failed(val code: Int) : Result
fun label(r: Result?): String = when (r) {
    is Ok -> r.body
    is Failed -> r.code.toString()
}
// Kotlin/JVM 2.4.10, один пакет и модуль. Достаточно ли ветвей?
// Что изменится, если параметр объявлен как Result без знака ?
```

```mermaid
graph TD
    R["Result"] --> O["Ok(body: String)"]
    R --> F["Failed(code: Int)"]
```

**Разбор примера.** Для `Result?` нужно покрыть также `null`, например `null -> "no result"`. Для `Result` обеих ветвей достаточно. Если добавить новый прямой вариант `object Pending : Result`, нужно обработать и его. Если прямой наследник открыт для расширения, ветка с проверкой его типа покрывает и его потомков. [Sealed classes](https://kotlinlang.org/docs/sealed-classes.html), [исчерпываемость when](https://kotlinlang.org/spec/expressions.html#exhaustive-when-expressions).

`sealed class` объявляет абстрактный класс с известным компилятору набором прямых наследников. Все они должны лежать в том же модуле и пакете в обычной Kotlin/JVM-компиляции. Эти правила действуют с Kotlin 1.5, раньше требовался тот же файл. В Multiplatform дополнительно действуют ограничения source set. [Kotlin 1.5](https://kotlinlang.org/docs/whatsnew15.html#sealed-interfaces), [Sealed classes, Multiplatform](https://kotlinlang.org/docs/sealed-classes.html#inheritance-in-multiplatform-projects). При обработке `when` по sealed-типу `else` не требуется, если ветви исчерпывают все возможные варианты. Это удобно для моделирования замкнутого множества состояний (результат запроса, события UI, узлы AST).

```kotlin
sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val code: Int, val message: String) : NetworkResult<Nothing>()
    data object Loading : NetworkResult<Nothing>()
}

// Исчерпывающий when — компилятор проверяет все варианты
fun handleResult(result: NetworkResult<String>): String = when (result) {
    is NetworkResult.Success -> "Data: ${result.data}"
    is NetworkResult.Error   -> "Error ${result.code}: ${result.message}"
    is NetworkResult.Loading -> "Loading..."
    // else не нужен — все варианты покрыты!
}
```

```mermaid
graph TD
    Sealed["sealed class NetworkResult"]
    Sealed --> Success["data class Success"]
    Sealed --> Error["data class Error"]
    Sealed --> Loading["data object Loading"]
```

**Sealed vs Enum:**

| | `sealed class` | `enum class` |
|---|---|---|
| Экземпляры | Каждый подкласс может иметь разное состояние | Фиксированные singleton-экземпляры |
| Иерархия | Разные классы с разными свойствами | Одинаковая структура |
| `when` | Исчерпывающая проверка | Исчерпывающая проверка |

`sealed interface` (Kotlin 1.5+) — то же, но класс может реализовать несколько sealed interfaces.

## Q15. (!) В чём разница между `class`, `object` и `companion object`?

```kotlin
class Ticket(val id: Int) {
    companion object Factory { fun issue(id: Int) = Ticket(id) }
}
object Desk
// Kotlin/JVM, один загрузчик, без @JvmStatic. Сравните Ticket.issue(1) и Ticket(1)
// по ===, затем Desk и Desk. Как Java вызовет issue?
```

**Разбор примера.** `Ticket.issue(1) === Ticket(1)` даёт `false`, `Desk === Desk` даёт `true`. `Factory` является объектом-компаньоном. Java вызывает `Ticket.Factory.issue(1)`. Для безымянного компаньона имя по умолчанию `Companion`. [Object declarations](https://kotlinlang.org/docs/object-declarations.html#companion-objects).

`class` задаёт тип, для которого можно создавать экземпляры. `object` объявляет один экземпляр. `companion object` объявляет объект-компаньон, члены которого Kotlin позволяет вызывать через имя класса.

```kotlin
// 1. class — обычный класс, можно создавать экземпляры
class UserService(private val repo: UserRepository)

// 2. object: один экземпляр в данном загрузчике
object DatabaseConfig {
    val url = "jdbc:postgresql://localhost/db"
    fun connect() { /* ... */ }
}
DatabaseConfig.connect() // доступ через имя объекта

// 3. companion object — «статические» члены класса
class User(val name: String) {
    companion object Factory {
        fun create(name: String) = User(name)
        const val MAX_NAME_LENGTH = 50
    }
}
val user = User.create("Alice")   // вызов через имя класса
```

**Ключевые отличия:**
- На JVM `object` имеет потокобезопасную инициализацию при первом обращении для данного загрузчика класса
- `companion object` — привязан к классу, может реализовывать интерфейсы, может использоваться как factory
- На JVM компаньон представлен вложенным классом с именем из объявления, например `Factory`, и доступным экземпляром. Без явного имени используется `Companion`.

## Q16. Какие типы конструкторов есть в Kotlin?

```kotlin
class Guest {
    val events = mutableListOf("property")
    init { events += "init" }
    constructor(name: String) { events += name }
}
class Member(val id: Int) {
    constructor() : this(0)
}
// Какие конструкторы есть у каждого класса?
// Что покажут Guest("secondary").events и Member().id?
```

**Разбор примера.** `Guest` объявляет только вторичный конструктор. Список событий равен `[property, init, secondary]`. У `Member` первичный принимает `id`, а вторичный делегирует ему и устанавливает `id = 0`.

В Kotlin есть **первичный** конструктор в заголовке класса и **вторичные** конструкторы с ключевым словом `constructor` в его теле. У обычного класса может не быть первичного конструктора.

- Если первичный объявлен, каждый вторичный достигает его через `this(...)` — прямо или через другие вторичные.
- Без первичного цепочка вторичных может достигать конструктора суперкласса через `super(...)`. Если единственный суперкласс — `Any`, явное делегирование необязательно.
- Циклы делегирования запрещены. Когда не объявлено ни одного конструктора, подразумевается первичный без параметров; это правило не добавляет скрытый первичный к классу с объявленными вторичными.

У первичного нет собственного тела: для общей инициализации служат инициализаторы свойств и `init`. Вторичный может иметь своё тело с дополнительной логикой. `init` не является третьим видом конструктора и работает также у класса без первичного.

```kotlin
class NamedUser(val name: String) {
    var email: String = ""

    init {
        require(name.isNotBlank())
    }

    constructor(name: String, email: String) : this(name) {
        this.email = email
    }
}

// Только вторичный; неявный суперкласс Any не требует явного super().
class Guest {
    val name: String
    val events = mutableListOf("property")

    init {
        events += "init"
    }

    constructor(name: String) {
        require(name.isNotBlank())
        this.name = name
        events += "secondary"
    }
}

open class Parent(val id: Int)

class Child : Parent {
    constructor(id: Int) : super(id)
    constructor() : this(0)
}

class Empty

fun main() {
    check(NamedUser("Ada", "ada@example.test").email == "ada@example.test")
    val guest = Guest("Гость")
    check(guest.name == "Гость")
    check(guest.events == listOf("property", "init", "secondary"))
    check(Child().id == 0)
    Empty()
    println(guest.events)
}
```

Общая инициализация идёт от суперкласса к свойствам первичного конструктора (если он есть), затем к инициализаторам свойств и `init`-блокам в порядке объявления. После этого выполняются тела вызванных вторичных: сначала делегированного, затем вызывающего. В `Guest` общая инициализация предшествует его телу конструктора; чтение ещё не присвоенного `name` из `init` было бы ошибочным подходом.

Источники: [спецификация: конструкторы](https://kotlinlang.org/spec/declarations.html#constructor-declaration) и [порядок инициализации](https://kotlinlang.org/spec/declarations.html#classifier-initialization).

## Q17. Что такое `enum class` и чем он отличается от `sealed class`?

```text
У протокола HTTP фиксированные именованные статусы, каждый с code: Int.
У клиента возможны Ok с телом, Rejected с кодом и Offline без данных.
Код разбора каждого набора должен проверяться на полноту компилятором.
Как объявить оба набора и что именно фиксируется в каждом?
```

**Разбор примера.** HTTP-статусы представимы как `enum class HttpStatus(val code: Int)`. Для исходов удобно объявить `sealed interface Outcome` и варианты `data class Ok(val body: String)`, `data class Rejected(val code: Int)` и `data object Offline`. `when` проверит полноту при покрытии всех вариантов. `Enum.entries` и `data object` стабильны с Kotlin 1.9. [Kotlin 1.9](https://kotlinlang.org/docs/whatsnew19.html).

`enum class` задаёт фиксированный набор именованных констант одного enum-типа; каждой можно приписать данные и поведение. У констант общий набор свойств enum-класса, хотя отдельные константы могут переопределять поведение. Наследники `sealed class` могут быть разными типами с разными данными.

```kotlin
enum class HttpStatus(val code: Int, val description: String) {
    OK(200, "Success"),
    NOT_FOUND(404, "Not Found"),
    INTERNAL_ERROR(500, "Internal Server Error");

    fun isSuccess() = code in 200..299
}

// Использование
val status = HttpStatus.OK
println(status.code)         // 200
println(HttpStatus.valueOf("OK")) // HttpStatus.OK
HttpStatus.entries.forEach { println(it) } // итерация
```

Для моделирования **состояний с разным набором данных** используйте `sealed class` (см. Q14), для **фиксированных констант** — `enum class`.

## Q18. Что такое `value class` (inline class)?

```kotlin
@JvmInline value class UserId(val raw: Long)
@JvmInline value class OrderId(val raw: Long)
fun raw(id: UserId): Long = id.raw
fun isUser(x: Any): Boolean = x is UserId
// Kotlin/JVM 2.4.10. Сравните raw(UserId(1)), raw(OrderId(1))
// и isUser(UserId(1)). Последний вызов пересекает границу Any.
```

**Разбор примера.** `raw(UserId(1))` возвращает `1L`. `raw(OrderId(1))` не компилируется даже при совпадающем JVM-представлении. `isUser(UserId(1))` возвращает `true`. В байткоде прямая функция `raw` принимает `long`, а передача `UserId` как `Any` требует wrapper. Это свойство представления, а не измерение фактических аллокаций после JIT. [Inline value classes](https://kotlinlang.org/docs/inline-classes.html), [Kotlin 1.5](https://kotlinlang.org/docs/whatsnew15.html#inline-classes).

Однопараметрический `value class` (ранее `inline class`) в Kotlin/JVM 2.4.10 задаёт отдельный тип с одним свойством в первичном конструкторе. На JVM значение часто представлено непосредственно обёрнутым значением, но в некоторых контекстах боксируется, например при использовании как nullable-типа или через интерфейс. Отсутствие аллокации не гарантировано для каждого использования.

```kotlin
@JvmInline
value class Email(val value: String) {
    init { require(value.contains("@")) { "Invalid email" } }
}

@JvmInline
value class UserId(val id: Long)

fun rawValue(id: UserId): Long = id.id
fun main() = println(rawValue(UserId(1)))
```

**Сценарий применения**: различить доменные типы с одним базовым представлением. Два параметра одного типа `Email` компилятор по роли не различает. `UserId` с базовым `Long` боксируется, например, при передаче как `Any` или как `UserId?`. Для обёрток с другим базовым типом точное JVM-представление нужно проверять отдельно.

## Q19. (!) В чём разница между `var`, `val` и `const val`?

```kotlin
const val LIMIT = 2
class Counter {
    var n = 0
    val current get() = n
    val samples = mutableListOf<Int>()
}
// Что из этого является константой? После n++ и samples.add(7)
// что прочитает клиент и какие имена можно переприсвоить?
```

**Разбор примера.** `LIMIT` является compile-time константой. После изменений `n` и `current` равны `1`, а `samples` содержит `[7]`. Переприсвоить можно `n`. `current` вычисляется при чтении, `samples` разрешает изменять содержимое списка через его API. [Properties](https://kotlinlang.org/docs/properties.html#compile-time-constants).

Эти объявления задают разные правила присваивания: `var` допускает повторную запись, `val` — только чтение через это имя, а `const val` требует константного значения времени компиляции. `val` не делает объект глубоко неизменяемым; пользовательский getter может вычислять значение при каждом чтении.

| | `var` | `val` | `const val` |
|---|---|---|---|
| Изменяемость | Mutable | Только чтение через это имя | Compile-time constant |
| Инициализация | По правилам свойства или локальной переменной | При объявлении, в `init` или через getter/делегат | Константное выражение при объявлении |
| Тип | Любой | Любой | Примитивы и `String` |
| Где | Везде | Везде | Top-level, `object`, `companion object` |

```kotlin
var counter = 0           // можно менять
counter = 1

val list = mutableListOf(1, 2, 3)  // ссылка неизменна, содержимое — да!
// list = otherList // Ошибка!
list.add(4)               // OK — содержимое мутабельно

const val MAX_SIZE = 100  // подставляется как литерал при компиляции
```

Свойство `val` с вычисляемым getter может возвращать разные значения:

```kotlin
val currentTime: Long
    get() = System.currentTimeMillis()  // каждый раз разное!
```

## Q20. (!) В чём разница между `lazy` и `lateinit`?

```kotlin
class State {
    var attempts = 0
    val message by lazy {
        attempts++
        check(attempts > 1)
        "ready"
    }
    lateinit var name: String
}
// Один поток. В отдельных try/catch читаем name до присваивания,
// затем message трижды, затем присваиваем name = "Ada" и читаем name.
```

**Разбор примера.** Первое чтение `name` даёт `UninitializedPropertyAccessException`. Чтения `message` дают `IllegalStateException`, затем `"ready"` дважды при `attempts == 2`. Явное присваивание `name` независимо от делегата, следующее чтение возвращает `"Ada"`.

**`lazy`** — библиотечная функция, создающая `Lazy<T>`: стандартный делегат свойства `val` вычисляет значение при чтении и сохраняет **успешный результат**. Если initializer бросил исключение, значение ещё не получено и следующая попытка чтения повторит вычисление.

**`lateinit`** — модификатор `var` без начального значения: код должен явно присвоить значение до чтения. Присваивание может выполнять метод самого объекта, внешний код или DI-контейнер; внешний источник не является условием механизма. После инициализации `var` можно присваивать снова. Раннее чтение вызывает `UninitializedPropertyAccessException`.

| Свойство | Стандартный `lazy` | `lateinit` |
|---|---|---|
| Способ получения | Выполнение заданной lambda при необходимости | Явное присваивание позднее |
| Объявление | `val value by lazy { ... }` | Подходящий `lateinit var value: Type` |
| Примеры типов | `Int` и `String?` допустимы | `String` допустим; `Int` и `String?` запрещены |
| Сбой вычисления / раннее чтение | Исключение initializer; при следующем доступе новая попытка | Исключение до присваивания |
| Проверка состояния без чтения значения | `isInitialized()` у сохранённого объекта `Lazy<T>` | `::property.isInitialized` в разрешённой области |
| Синхронизация на Kotlin/JVM | По умолчанию `SYNCHRONIZED`; можно выбрать другой режим | Сам модификатор не добавляет синхронизации |

Для `lateinit` нужен non-null непримитивный тип. У свойства класса не должно быть пользовательских getter/setter, и оно не объявляется таким образом в первичном конструкторе. Проверка `isInitialized` имеет ограничения области доступа; ниже она находится внутри класса, объявляющего свойство.

### Пример с повторной попыткой

```kotlin
class DeferredState {
    var attempts = 0
        private set

    private val messageDelegate = lazy {
        attempts++
        if (attempts == 1) error("Первая попытка не удалась")
        "готово"
    }
    val message: String by messageDelegate

    lateinit var name: String

    fun hasMessage(): Boolean = messageDelegate.isInitialized()
    fun hasName(): Boolean = this::name.isInitialized
    fun setup() { name = "Гость" }
}

fun main() {
    val state = DeferredState()
    check(!state.hasMessage() && state.attempts == 0)
    check(!state.hasName())
    check(runCatching { state.name }.exceptionOrNull()
        is UninitializedPropertyAccessException)

    check(runCatching { state.message }.exceptionOrNull() is IllegalStateException)
    check(state.attempts == 1 && !state.hasMessage())
    check(state.message == "готово")
    check(state.message == "готово")
    check(state.attempts == 2 && state.hasMessage())

    state.setup() // Присваивание из метода самого объекта.
    check(state.hasName() && state.name == "Гость")
    state.name = "Другое имя"
    check(state.name == "Другое имя")
    println("lazy/lateinit: PASS")
}
```

Здесь `hasMessage()` не запускает initializer; после первого исключения результат ещё не сохранён. Успешная вторая попытка кэшируется. `hasName()` не присваивает значение: это делает обычный метод `setup()`.

### Что учитывать при выборе

`lazy` подходит, когда вычисление можно задать заранее и отложить до потребности. `lateinit` подходит для явного более позднего присваивания подходящего `var`, например при настройке объекта или в тесте. Это выбор способа инициализации, а не обязательного источника значения.

В Kotlin/JVM `PUBLICATION` может выполнять initializer несколько раз при конкуренции, публикуя один результат; `NONE` не задаёт безопасного контракта для одновременного доступа нескольких потоков. Синхронизация инициализации не делает сам возвращённый изменяемый объект потокобезопасным. Поэтому фраза «блок всегда вызывается ровно один раз» требует условий и не описывает все режимы и сбои.

Объект `Lazy<T>` можно хранить в обычной переменной `var`; это не добавляет стандартному делегату `setValue` и не делает `var value by lazy { ... }` допустимым без дополнительных операторов.

Источники: [lateinit](https://kotlinlang.org/docs/properties.html#late-initialized-properties-and-variables), [делегирование свойств](https://kotlinlang.org/docs/delegated-properties.html), [lazy API 2.4](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/lazy.html), [Lazy.isInitialized](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-lazy/is-initialized.html), [PUBLICATION](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-lazy-thread-safety-mode/-p-u-b-l-i-c-a-t-i-o-n/).

## Q21. Что такое `Visibility Modifiers` в Kotlin?

```text
Kotlin/JVM, две обычные Gradle-компиляции core и app, без friend paths.
В core файл Token.kt в пакете demo объявляет top-level internal fun load()
и private fun parse(). В том же пакете есть второй файл core и файл app.
Кто из них может вызвать каждую функцию из Kotlin? Что с top-level protected?
```

**Разбор примера.** Второй файл `core` видит `load`, но `parse` доступна на уровне исходника только из `Token.kt`. Файл `app` не видит обе функции, даже в пакете `demo`. `protected` на верхнем уровне недопустим. `internal` задаёт границу компиляции Kotlin, его не следует использовать как ограничение доступа для Java или reflection. [Visibility modifiers](https://kotlinlang.org/docs/visibility-modifiers.html), [видимость Java API](https://kotlinlang.org/docs/java-to-kotlin-interop.html#visibility).

Модификаторы видимости управляют тем, откуда виден объявленный элемент. В Kotlin их четыре. У обычных top-level объявлений и новых членов класса по умолчанию `public`. Переопределение без собственного модификатора сохраняет видимость переопределяемого члена. `internal` ограничивает видимость модулем компиляции.

| Модификатор | Класс / Top-level | Член класса |
|---|---|---|
| `public` (по умолчанию) | Виден везде | Виден везде |
| `internal` | Виден в модуле | Виден в модуле |
| `protected` | Недоступен для top-level | Виден в объявляющем классе и подклассах |
| `private` | Виден в файле | Виден в классе |

У объявлений Java без модификатора доступа видимость обычно ограничена пакетом. В Kotlin `internal` допускает обращения из других пакетов того же модуля.

## Q22. Что такое ключевое слово `open` и почему классы по умолчанию `final`?

```kotlin
open class Base {
    open fun draw() = "base"
    fun reset() = Unit
}
open class Mid : Base() { override fun draw() = "mid" }
// Compiler plugins выключены. Разберите отдельно override для draw и reset
// в классе Child : Mid(). Что изменит final override в Mid?
```

**Разбор примера.** `Child` может переопределить `draw`. `reset` остаётся final. После `final override` в `Mid` потомок больше не может переопределить и `draw`.

Обычный класс, объявленный через `class`, по умолчанию `final`: от него нельзя унаследоваться. `open class` разрешает наследование, но **не открывает автоматически все члены**. Для нового переопределяемого метода или свойства нужен `open`; в наследнике реализацию отмечают `override`.

Практический смысл закрытости по умолчанию — сделать точки расширения явными. Наследование и переопределение могут менять поведение базового API, поэтому автор типа отдельно разрешает поддерживаемые сценарии расширения. Это не обещание безопасности от любого изменения и не гарантия ускорения исполнения.

```kotlin
open class Animal {
    open fun speak() = "..."
    fun breathe() = "breathing" // остаётся final
}

open class Dog : Animal() {
    override fun speak() = "Woof!" // override сам open по умолчанию
}

class Puppy : Dog() {
    override fun speak() = "Yip!"  // дополнительный open у Dog.speak не нужен
}

fun main() {
    println(Puppy().speak())   // Yip!
    println(Puppy().breathe()) // breathing
}
```

Фраза «наследование возможно только с явным open» слишком сильна: `abstract` классы и абстрактные члены уже допускают наследование/реализацию. Переопределённый член остаётся открытым, если его не закрыть `final override`; при этом сам класс-наследник тоже должен допускать дальнейшее наследование.

`all-open` открывает подходящие классы и члены на этапе компиляции по настроенным аннотациям; `kotlin-spring` — готовый preset для Spring-аннотаций. Это полезно для прокси через подкласс: final class нельзя унаследовать, final method нельзя перехватить переопределением. Но плагин не является обязательным для любого Spring AOP: JDK-прокси работают через интерфейсы, и целевой класс может оставаться final. Выбор механизма проксирования и конкретного API важен. [Inheritance](https://kotlinlang.org/docs/inheritance.html), [abstract classes](https://kotlinlang.org/docs/classes.html#abstract-classes), [All-open](https://kotlinlang.org/docs/all-open-plugin.html), [Spring proxying](https://docs.spring.io/spring-framework/reference/core/aop/proxying.html).

## Q23. Как работают пользовательские геттеры и сеттеры?

```kotlin
class Thermometer {
    var writes = 0
    var c = -300.0
        set(value) {
            require(value >= -273.15)
            writes++
            field = value
        }
    val f get() = c * 9 / 5 + 32
}
// Что прочитаем сразу после создания и после присваивания c = 100.0?
```

**Разбор примера.** Сразу `c = -300.0`, `f = -508.0` и `writes = 0`. Инициализатор записывает поле напрямую. Присваивание `100.0` пройдёт проверку, после чего `f = 212.0` и `writes = 1`. Если отрицательная граница обязательна уже при создании, проверяйте начальное значение отдельно.

Свойство — API чтения и, для `var`, записи, а не просто поле. Пользовательский `get()` вычисляет результат при чтении; `set(value)` выполняется при присваивании и может проверять значение или менять другие свойства. Инициализатор свойства **не вызывает setter**, поэтому проверка в setter сама по себе не валидирует начальное значение.

Для обычного backing field внутри аксессора используется специальный идентификатор `field`. Он обращается к хранилищу напрямую, без повторного вызова аксессора. Getter, читающий то же свойство по имени, вызывает getter снова; setter, записывающий то же свойство по имени, повторно вызывает setter.

```kotlin
class Temperature {
    var celsius: Double = 0.0
        set(value) {
            require(value >= -273.15) { "Below absolute zero" }
            field = value
        }

    val fahrenheit: Double
        get() = celsius * 9 / 5 + 32 // вычисляется, своего поля нет

    var updateCount: Int = 0
        private set // default-accessors с ограниченной видимостью записи

    fun update(value: Double) {
        celsius = value
        updateCount++
    }
}

fun main() {
    val temperature = Temperature()
    temperature.update(100.0)
    println(temperature.fahrenheit) // 212.0
    println(temperature.updateCount) // 1
}
```

**Когда есть хранилище:** default-accessor может требовать неявного backing field, даже если в тексте свойства нет слова `field`. Например, у `updateCount` оно есть. Custom-accessor, использующий `field`, тоже требует хранилище. У `fahrenheit` только вычисляемый getter, и собственного поля для результата нет. Поэтому формула «нет явного field — нет хранилища» неверна.

`private set` ограничивает внешнюю запись, сохраняя доступный getter; это не отдельное неизменяемое значение. Для `val` setter отсутствует. В Kotlin 2.4 explicit backing fields стали стабильными; их следует отличать от показанных обычных accessor-объявлений и backing properties. [Properties: custom accessors](https://kotlinlang.org/docs/properties.html#custom-getters-and-setters), [backing fields](https://kotlinlang.org/docs/properties.html#backing-fields), [explicit backing fields](https://kotlinlang.org/docs/properties.html#explicit-backing-fields).

## Q24. (!) Что такое `Generics` и как работает вариантность (`in`, `out`)?

```kotlin
open class Animal
class Cat : Animal()
interface Source<out T> { fun next(): T }
interface Sink<in T> { fun put(x: T) }
// Есть Source<Cat>, Sink<Animal>, Array<Cat>.
// Какие из них подходят для Source<Animal>, Sink<Cat> и Array<out Animal>
// соответственно? Можно ли записать в массив через ссылку с проекцией?
```

**Разбор примера.** Все три передачи разрешены: источник расширяется до `Animal`, потребитель `Animal` справится с `Cat`, а проекция массива сохраняет безопасное чтение. В `Array<out Animal>` записать даже `Cat()` через эту ссылку нельзя. Исходный `Array<Cat>` остаётся изменяемым через собственную ссылку.

**Generics** параметризуют типы и функции типами, например `Box<T>`. **Вариантность** описывает отношения между обобщёнными типами: из `Cat : Animal` не следует автоматически `Box<Cat> : Box<Animal>`. Параметр без `in`/`out` по умолчанию инвариантен.

Kotlin поддерживает **оба** способа задания вариантности:

| Способ | Значение при `Cat : Animal` |
|---|---|
| `Source<out T>` в объявлении | Ковариантный источник: `Source<Cat>` подходит вместо `Source<Animal>` |
| `Sink<in T>` в объявлении | Контравариантный потребитель: `Sink<Animal>` подходит вместо `Sink<Cat>` |
| `Array<out Animal>` при использовании | Проекция инвариантного массива: принимает `Array<Cat>`, разрешает читать `Animal`, запрещает запись элемента через эту ссылку |
| `Array<in Cat>` при использовании | Принимает в том числе `Array<Animal>`: позволяет записать `Cat`, при чтении гарантируется только `Any?` |

Первые два случая — **declaration-site variance**, последние — **use-site variance / проекции типов**. Проекция ограничивает доступные операции через ссылку; исходный объект не преобразуется в другой массив. Мнемоника: `out` — источник, `in` — потребитель. Запрещённые позиции в API проверяет компилятор; во вложенных обобщённых типах и типах функций нужно учитывать их собственную вариантность, а не только положение слова в строке.

```kotlin
open class Animal(val name: String)
class Cat(name: String) : Animal(name)

interface Source<out T> {
    fun next(): T
}

fun interface Sink<in T> {
    fun put(item: T)
}

class Box<T>(var value: T)

fun names(from: Array<out Animal>): List<String> = from.map { it.name }

fun putCat(to: Array<in Cat>, cat: Cat) {
    to[0] = cat
    val readBack: Any? = to[0]
    check(readBack === cat)
}

fun firstUnknown(items: List<*>): Any? = items.firstOrNull()

fun main() {
    val cats: Array<Cat> = arrayOf(Cat("Мурка"))
    val animals: Array<Animal> = arrayOf(Animal("Зверь"))
    check(names(cats) == listOf("Мурка"))
    putCat(animals, cats[0])
    check(animals[0] is Cat)

    val catSource: Source<Cat> = object : Source<Cat> {
        override fun next(): Cat = cats[0]
    }
    val animalSource: Source<Animal> = catSource
    check(animalSource.next().name == "Мурка")

    val accepted = mutableListOf<Animal>()
    val animalSink: Sink<Animal> = Sink { accepted += it }
    val catSink: Sink<Cat> = animalSink
    catSink.put(cats[0])
    check(accepted.single() === cats[0])
    check(firstUnknown(listOf("text", 1)) == "text")
    println("variance: PASS")
}
```

`out` у объявления не делает объект неизменяемым: он ограничивает использование параметра типа в API. Для обычного публичного `Source<out T>` нельзя добавить `fun put(value: T)`; для `Sink<in T>` — `fun next(): T`. Особые механизмы вроде `@UnsafeVariance` не заменяют доказательство безопасности такого API.

**Star projection** `List<*>` означает неизвестный аргумент типа; для данного `List` элементы читаются как `Any?`. В общем случае верхняя граница параметра может быть уже. Звёздочка не подменяет неизвестный тип произвольным выбранным типом и не разрешает безопасно записывать значения любого типа.

Источники: [Kotlin: generics и проекции](https://kotlinlang.org/docs/generics.html), [спецификация: mixed-site variance](https://kotlinlang.org/spec/type-system.html#mixed-site-variance). Сравнение с wildcard — в [Generics в Java](../java/java-generics-interview.md).

## Q25. Что такое `reified` type parameters?

```kotlin
inline fun <reified T> matches(x: Any): Boolean = x is T
// Kotlin/JVM. Разберите matches<String>(1) и matches<List<String>>(listOf(1)).
// Что именно проверяется у списка? Скомпилируется ли то же тело в обычной fun <T>?
```

**Разбор примера.** `matches<String>(1)` даёт `false`, а `matches<List<String>>(listOf(1))` даёт `true`. Проверка распознаёт сам `List`, но не проверяет элементы. В обычной `fun <T>` выражение `x is T` отклоняется. `typeOf<T>()` может передать описание типа с аргументами в API, которое умеет его интерпретировать. `T::class.java` даёт только класс. [Type erasure](https://kotlinlang.org/docs/generics.html#type-erasure), [typeOf](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.reflect/type-of.html).

Из-за стирания типов (type erasure) на JVM обобщённый параметр `T` в обычной функции в рантайме недоступен — нельзя написать `T::class` или `value is T`. Модификатор `reified` решает это для inline-функций: поскольку их тело подставляется в место вызова, компилятор знает конкретный тип на месте и «материализует» его. Поэтому `reified` доступен только вместе с `inline`.

```kotlin
inline fun <reified T> matchesType(value: Any?): Boolean = value is T

fun main() {
    println(matchesType<String>("hello"))           // true
    println(matchesType<List<String>>(listOf(1)))   // true
}
```

Без `reified` выражения `T::class` и `value is T` не компилируются из-за стирания типов.

## Q26. Что такое `Type Inference`?

```kotlin
fun twice(x: Int) = x * 2
val codes = listOf(1, 2)
val n: Number = twice(codes.first())
// Каковы типы codes, twice(1) и n? Можно ли передать n в fun use(i: Int)
// без отдельного приведения или проверки типа?
```

**Разбор примера.** `codes` имеет тип `List<Int>`, `twice(1)` тип `Int`, `n` объявлен как `Number`. `use(n)` не компилируется. Вывод типов учитывает ожидаемые типы и аргументы, а явное объявление позволяет скрыть детали реализации. [Type inference](https://kotlinlang.org/spec/type-inference.html).

Вывод типов (type inference) — это способность компилятора сам определить тип переменной, выражения или возвращаемого значения по контексту, чтобы его не приходилось писать руками. При этом язык остаётся статически типизированным: тип фиксируется на компиляции, просто его не нужно дублировать в коде.

```kotlin
val name = "Kotlin"          // String
val numbers = listOf(1, 2, 3) // List<Int>
val map = mapOf("a" to 1)    // Map<String, Int>

// Тип возвращаемого значения выводится
fun double(x: Int) = x * 2   // : Int (выведен)

// Но для public API рекомендуется указывать явно
fun createService(): UserService = UserServiceImpl()
```

**Когда указывать тип явно**: public API (для читаемости и стабильности), сложные выражения, где тип неочевиден.

Для функции с блочным телом возвращаемое значение типа, отличного от `Unit`, объявляют явно. Вывод типа возвращаемого значения в `twice` использует тело-выражение. [Типы возвращаемых значений](https://kotlinlang.org/docs/functions.html#explicit-return-types).

## Q27. (!) Что такое делегирование классов и свойств?

```kotlin
interface Speaker { fun label(): String; fun speak(): String }
class Base : Speaker {
    override fun label() = "base"
    override fun speak() = label()
}
class Decorated(delegate: Speaker) : Speaker by delegate {
    override fun label() = "outer"
    val note by lazy { label() }
}
// Сравните Decorated(Base()).speak() и Decorated(Base()).note.
```

**Разбор примера.** `speak()` возвращает `"base"`, потому что выполняется на делегате `Base` и вызывает его `label`. `note` вычисляется на `Decorated` и возвращает `"outer"`. Переопределение в оболочке не подменяет вызовы внутри делегата. Для `by lazy` чтение свойства обращается к делегату через `getValue`. [Delegation](https://kotlinlang.org/docs/delegation.html), [Delegated properties](https://kotlinlang.org/docs/delegated-properties.html).

Делегирование — это «передача работы другому объекту», и Kotlin встраивает этот паттерн прямо в язык через ключевое слово `by`. Есть два независимых вида: делегирование реализации интерфейса (класс перепоручает методы другому объекту вместо наследования) и делегирование свойств (его `get`/`set` обрабатывает объект-делегат). Оба избавляют от ручного шаблонного кода — «композиция вместо наследования» получается почти бесплатно.

**Делегирование класса** — реализация интерфейса делегируется другому объекту:

```kotlin
interface Logger {
    fun log(message: String)
}

class ConsoleLogger : Logger {
    override fun log(message: String) = println("[LOG] $message")
}

// UserService реализует Logger, делегируя вызовы в logger
class UserService(private val logger: Logger) : Logger by logger {
    fun createUser(name: String) {
        log("Creating user $name")  // вызывается logger.log()
    }
}
```

**Делегирование свойств** — get/set делегируются объекту-делегату:

```kotlin
import kotlin.properties.Delegates

val lazyValue: String by lazy { "ready" }
var observed: String by Delegates.observable("initial") { _, old, new ->
    println("Changed from $old to $new")
}
var cached: String by Delegates.vetoable("valid") { _, _, new ->
    new.isNotBlank()  // отклоняет пустые значения
}

// Map-делегат — свойства из Map
class Config(map: Map<String, Any>) {
    val host: String by map
    val port: Int by map
}
val config = Config(mapOf("host" to "localhost", "port" to 8080))
```

**Кастомный делегат:**

```kotlin
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class Trimmed : ReadWriteProperty<Any?, String> {
    private var value = ""
    override fun getValue(thisRef: Any?, property: KProperty<*>) = value
    override fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
        this.value = value.trim()
    }
}

class Form {
    var name: String by Trimmed()  // автоматически trim при set
}
```

## Q28. Что такое выражение `when` и чем оно лучше `switch`?

```kotlin
fun label(x: Any): String = when (x) {
    is String -> "len=" + x.length
    is Int -> if (x in 1..10) "small" else "other"
    else -> "other"
}
fun grade(n: Int) = when {
    n > 0 -> "positive"
    n > 5 -> "large"
    else -> "other"
}
// Что вернут label("7"), label(7) и grade(7)? Сравните с Java 21.
```

**Разбор примера.** Результаты по порядку равны `"len=1"`, `"small"` и `"positive"`. У `when` без субъекта условие первой подходящей ветви достаточно. Java 21 тоже поддерживает ветви с типами и охранными условиями в `switch`, а форма `->` не проваливается в следующую ветвь. У `when` без субъекта условия записываются напрямую. [When](https://kotlinlang.org/docs/control-flow.html#when-expressions-and-statements), [JLS 21, switch](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11).

`when` может возвращать значение и проверять тип, диапазон или произвольное условие. Его ветви не проваливаются друг в друга. Сравнение с Java зависит от версии и формы `switch`: современный `switch` тоже бывает выражением, поддерживает pattern matching и при записи со стрелками не имеет fall-through.

```kotlin
enum class HttpStatus { OK, NOT_FOUND, INTERNAL_ERROR }

fun describeStatus(status: HttpStatus): String = when (status) {
    HttpStatus.OK -> "Success"
    HttpStatus.NOT_FOUND -> "Not found"
    HttpStatus.INTERNAL_ERROR -> "Server error"
}

// Проверка типа (smart cast)
fun describe(obj: Any): String = when (obj) {
    is String  -> "String of length ${obj.length}"  // smart cast!
    is Int     -> "Integer: $obj"
    is List<*> -> "List of size ${obj.size}"
    else       -> "Unknown"
}

// Диапазоны и условия
fun classify(n: Int) = when {
    n < 0      -> "Negative"
    n == 0     -> "Zero"
    n in 1..10 -> "Small"
    n in 11..100 -> "Medium"
    else       -> "Large"
}

// Sealed class — else не нужен
sealed class Shape
data class Circle(val r: Double) : Shape()
data class Rect(val w: Double, val h: Double) : Shape()

fun area(shape: Shape): Double = when (shape) {
    is Circle -> Math.PI * shape.r * shape.r
    is Rect   -> shape.w * shape.h
    // Компилятор знает все варианты — else не нужен
}
```

**Практический выбор:** `when` объединяет эти формы условий в одном синтаксисе. Компилятор проверяет полноту ветвей у `when`-выражения. С Kotlin 1.7 `when` над `Boolean`, enum и sealed требует полноты и при использовании в качестве инструкции. С Kotlin 2.2 стабильны охранные условия у `when` с субъектом. [Kotlin 1.7, compatibility guide](https://kotlinlang.org/docs/compatibility-guide-17.html#make-when-statements-with-enum-sealed-and-boolean-subjects-exhaustive-by-default), [Kotlin 2.2](https://kotlinlang.org/docs/whatsnew22.html#stable-guard-conditions-in-when-with-a-subject).

## Q29. Что такое перегрузка операторов?

```kotlin
data class Counter(val n: Int) {
    operator fun plus(other: Counter) = Counter(n + other.n)
    operator fun contains(value: Int) = value == n
}
val a = Counter(2)
val b = Counter(3)
// Какие вызовы и результат у a + b и 2 in a? Можно ли заменить plus
// на operator fun combine с той же сигнатурой и сохранить знак +?
```

**Разбор примера.** `a + b` вызывает `a.plus(b)` и возвращает `Counter(5)`. `2 in a` вызывает `a.contains(2)` и возвращает `true`. `combine` не является допустимым операторным именем для `+`.

Перегрузка операторов задаёт поведение поддерживаемых операторных выражений для своих типов. Используются member-функции или функции расширения с предусмотренными языком именами и сигнатурами: например, `a + b` соответствует вызову `a.plus(b)`. Нельзя ввести произвольный новый оператор или изменить приоритет символов.

При объявлении такой функции указывают `operator`. Компилятор проверяет соглашение для конкретного имени; одного произвольного имени с этим модификатором недостаточно. При переопределении уже операторной функции модификатор можно не повторять: операторный контракт наследуется.

```kotlin
data class Vector(val x: Double, val y: Double) {
    operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
    operator fun minus(other: Vector) = Vector(x - other.x, y - other.y)
    operator fun times(scalar: Double) = Vector(x * scalar, y * scalar)
    operator fun unaryMinus() = Vector(-x, -y)
}

fun main() {
    val v1 = Vector(1.0, 2.0)
    val v2 = Vector(3.0, 4.0)
    println(v1 + v2)  // Vector(x=4.0, y=6.0)
    println(v1 * 2.0) // Vector(x=2.0, y=4.0)
    println(-v1)      // Vector(x=-1.0, y=-2.0)
}
```

Примеры соглашений: `plus`/`minus`/`times` для `+`/`-`/`*`, `get`/`set` для `[]`, `invoke` для вызова `()`, `contains` для `in`, `compareTo` для сравнений. У `a in b` получатель — **правый** операнд: вызывается `b.contains(a)`, возвращающий `Boolean`. Для `<`, `>`, `<=`, `>=` используется знак результата `compareTo`, который должен иметь тип `Int`.

Выбирайте операторную запись, когда её смысл естественен для типа: например, сложение векторов. Имя `plus` определяет способ вызова, но само по себе не доказывает математические свойства вашей реализации. [Kotlin Operator overloading](https://kotlinlang.org/docs/operator-overloading.html).

## Q30. В чём разница между `==` и `===`?

```kotlin
fun eqDouble(a: Double?, b: Double?) = a == b
fun eqAny(a: Any?, b: Any?) = a == b
data class Point(val x: Int)
// Kotlin/JVM. Сравните результаты обеих функций для пары NaN и пары -0.0, 0.0.
// Два отдельно созданных Point(1) сравните операторами == и ===.
```

**Разбор примера.** Для пары NaN `eqDouble` возвращает `false`, `eqAny` возвращает `true`. Для знаковых нулей результаты `true` и `false`. Два разных `Point(1)` равны по `==` и различаются по `===`.

`==` проверяет равенство значений, а `===` — идентичность: ссылаются ли операнды на один объект. Для обычных объектов `==` использует `equals`; это не означает автоматическое сравнение полей любого класса. Если обычный класс не переопределил `equals`, он наследует от `Any` сравнение идентичности.

- **`==` для объектов** — вызывает `equals()` с защитой от `null`: `a == b` соответствует `a?.equals(b) ?: (b === null)`. Сгенерированный `equals` у `data class` сравнивает свойства первичного конструктора; свойства, объявленные только в теле класса, в него не входят.
- **`===`** — проверяет идентичность ссылок. На Kotlin/JVM числовые значения могут упаковываться в объекты; не используйте идентичность таких объектов как проверку равенства чисел.

```kotlin
data class Point(val x: Int, val y: Int)
val p1 = Point(1, 2)
val p2 = Point(1, 2)
println(p1 == p2)  // true — data class генерирует equals по полям
println(p1 === p2) // false — созданы два экземпляра

class Box(val value: Int)
println(Box(1) == Box(1)) // false — обычный класс не переопределил equals
```

**Граница формулы через `equals` — числа с плавающей точкой.** Если оба операнда статически имеют тип `Float` или `Double` (в том числе nullable), `==` следует IEEE 754: `NaN` не равен себе, а `-0.0` равен `0.0`. При сравнении через `Any?` действует объектный `equals`: для упакованных `Double` эти два результата противоположны. В примере параметры функций фиксируют статические типы сравнения:

```kotlin
fun equalAsDouble(a: Double?, b: Double?): Boolean = a == b
fun equalAsAny(a: Any?, b: Any?): Boolean = a == b

fun main() {
    println(equalAsDouble(Double.NaN, Double.NaN)) // false
    println(equalAsAny(Double.NaN, Double.NaN))    // true
    println(equalAsDouble(-0.0, 0.0))             // true
    println(equalAsAny(-0.0, 0.0))                // false
    println(equalAsDouble(null, null))            // true
}
```

Для содержимого массивов используйте `contentEquals()`. Не опирайтесь на `===` для сравнения текста: одинаковые строковые литералы могут ссылаться на один объект, но оператор проверяет именно идентичность. [Kotlin Equality](https://kotlinlang.org/docs/equality.html), [числа и упаковка на JVM](https://kotlinlang.org/docs/numbers.html#boxing-and-caching-numbers-on-the-java-virtual-machine).

## Q31. Как работает деструктуризация (`destructuring declarations`)?

```kotlin
data class Person(val given: String, val family: String)
fun main() {
    val p = Person("Ada", "Lovelace")
    val (family, given) = p
    println(family + "/" + given)
}
// Kotlin 2.4.10. Какие значения в family и given при обычных опциях
// и при -Xname-based-destructuring=complete? Что делает "_" в позиции
// при обычных опциях, если componentN() имеет побочный эффект?
```

**Разбор примера.** Обычный режим даёт `family = "Ada"` и `given = "Lovelace"`. В `complete` имена совпадают со свойствами, поэтому `family = "Lovelace"` и `given = "Ada"`. В позиционном режиме `_` пропускает вызов соответствующего компонента.

Деструктуризация объявляет несколько переменных из одного значения. В стандартной позиционной форме, без экспериментального name-based режима, запись `val (a, b) = value` использует `operator fun component1()` и `component2()`: имена новых переменных не участвуют в выборе компонентов. Функции могут быть членами типа или расширениями; механизм не ограничен `data class`. Для data class компилятор генерирует `componentN()` по порядку свойств первичного конструктора.

```kotlin
data class User(val name: String, val age: Int)

class Coordinates(val x: Int, val y: Int) {
    operator fun component1() = x
    operator fun component2() = y
}

fun getUserData(): Pair<Long, String> = 42L to "alice@example.test"

fun main() {
    val (name, age) = User("Alice", 30)
    println("$name / $age") // Alice / 30

    val (x, y) = Coordinates(10, 20)
    println("$x / $y") // 10 / 20 — обычный класс с componentN

    for ((key, value) in mapOf("a" to 1, "b" to 2)) {
        println("$key -> $value")
    }
    listOf(User("Alice", 30), User("Bob", 25))
        .forEach { (userName, userAge) -> println("$userName is $userAge") }

    val (_, email) = getUserData()
    println(email) // alice@example.test
}
```

`_` пропускает не только создание переменной, но и вызов соответствующего `componentN()`. В lambda `{ (a, b) -> ... }` это один параметр, разбитый на компоненты; `{ a, b -> ... }` объявляет два отдельных параметра.

**Экспериментальный name-based режим:** В 2.4.10 `only-syntax` сохраняет позиционную краткую форму в круглых скобках. Поимённый разбор можно записать явно, например `(val family, val given) = p`. Экспериментальный `name-mismatch` сохраняет позиционный порядок и предупреждает о несовпадении имён. Явная поимённая форма стала стабильной в Kotlin 2.5.0. [Версии языковых возможностей](https://kotlinlang.org/docs/kotlin-language-features-and-proposals.html). Режим `complete` меняет краткую форму в круглых скобках на сопоставление по именам; для позиционной формы тогда используются квадратные скобки. Поэтому перед переносом кода проверяйте compiler options: приведённое выше описание и пример относятся к обычной позиционной форме, а не ко всем экспериментальным режимам. [Режимы name-based destructuring](https://kotlinlang.org/docs/destructuring-declarations.html#name-based-destructuring).

**Риск изменения порядка:** позиционная связь может сломать код. Если компоненты имеют одинаковые типы, перестановка может остаться незамеченной компилятором: две `String`-переменные получат чужие значения. Если новые типы компонентов несовместимы с явными типами переменных или дальнейшим использованием, возникнет ошибка компиляции. Поэтому неверны обе универсальные гарантии: «перестановка всегда будет поймана» и «все перестановки всегда пройдут молча». [Destructuring declarations](https://kotlinlang.org/docs/destructuring-declarations.html), [data class и порядок componentN](https://kotlinlang.org/docs/data-classes.html).

## Q32. (!) В чём разница между `List` и `MutableList`?

```kotlin
class User(var name: String)
val data = mutableListOf(User("Ada"))
val view: List<User> = data
val copy: List<User> = data.toList()
// После data.add(User("Lin")) и data[0].name = "A" сравните размеры и
// имена первых элементов. Доступен ли view.add через эту ссылку?
```

**Разбор примера.** `view.size` равно `2`, `copy.size` равно `1`. Оба первых элемента имеют `name == "A"`. Вызов `view.add(...)` через статический тип `List` не компилируется.

`List<T>` предоставляет операции чтения: доступ по индексу, обход и проверку размера. `MutableList<T>` расширяет `List<T>` операциями изменения: `add`, `remove`, заменой элемента через `set` и другими. Тип параметра `List` ограничивает доступные через него операции; он не доказывает, что объект никогда не изменяется.

| Ссылка | Что разрешает интерфейс | Что не гарантирует |
|---|---|---|
| `List<T>` | Читать элементы | Неизменность списка через другие ссылки и неизменность объектов-элементов |
| `MutableList<T>` | Читать, добавлять, удалять и заменять элементы | Потокобезопасность |

```kotlin
class Person(var name: String)

fun main() {
    val source = mutableListOf(Person("Alice"), Person("Bob"))
    val view: List<Person> = source
    val snapshot: List<Person> = source.toList()

    source.add(Person("Charlie"))
    println("${view.size} / ${snapshot.size}") // 3 / 2

    source[0].name = "Alicia"
    println(snapshot[0].name) // Alicia — объект-элемент общий
}
```

Присваивание `source` переменной типа `List` не копирует список: обе ссылки ведут к одному объекту. `toList()` создаёт **поверхностный снимок**: последующие добавления и удаления в исходном списке не меняют состав снимка, но ссылки на элементы остаются общими. Это не глубокая копия и не обещание полной неизменности объектного графа.

`val` запрещает переприсвоить переменную, но не мешает изменять `MutableList`, на который она ссылается. `List` ковариантен, `MutableList` инвариантен; причины и ограничения рассмотрены в [Q24](#q24--что-такое-generics-и-как-работает-вариантность-in-out). [Интерфейсы коллекций](https://kotlinlang.org/docs/collections-overview.html#read-only-and-mutable-collections), [копирование коллекций](https://kotlinlang.org/docs/constructing-collections.html#copy), [подробнее о коллекциях](kotlin-collections-interview.md).

## Q33. В чём разница между `Sequence` и `Iterable`?

```text
Вход 1..10. Сравните цепочки filter { it % 2 == 0 }.map { it * 10 }.take(2)
на IntRange и на (1..10).asSequence(). Оба блока считают число вызовов.
Снимите счётчики при построении каждой цепочки и после её toList().
Какими будут счётчики и итоговые списки?
```

**Разбор примера.** Обе цепочки дают `[20, 40]`. Для `Iterable` счётчики `10 / 5` уже после построения. Для `Sequence` сначала `0 / 0`, после `toList()` получаем `4 / 2`.

Оба интерфейса позволяют обходить элементы через `iterator()`. Сам `Iterable` не требует заранее хранить все элементы или вычислять их жадно: реализация итератора может производить их по запросу. Различается поведение стандартных **цепочек операций**: `Iterable.filter` и `map` сразу обходят вход и возвращают списки результатов, а `Sequence.filter` и `map` откладывают обработку до потребления результата.

| | Стандартная цепочка `Iterable.filter().map()` | `Sequence.filter().map()` |
|---|---|---|
| Порядок | Сначала весь `filter`, затем весь `map` | Через оба шага проходит очередной запрошенный элемент |
| Промежуточные результаты | Списки после `filter` и `map` | Отдельные списки между этими двумя шагами не нужны |
| Ограничение через `take(n)` | Предыдущие шаги уже обработали вход | Может прекратить чтение источника раньше |

```kotlin
fun main() {
    var eagerFilters = 0
    var eagerMaps = 0
    val eager = (1..10)
        .filter { eagerFilters++; it % 2 == 0 }
        .map { eagerMaps++; it * 10 }
        .take(2)
    println("$eager: $eagerFilters / $eagerMaps") // [20, 40]: 10 / 5

    var lazyFilters = 0
    var lazyMaps = 0
    val pipeline = (1..10).asSequence()
        .filter { lazyFilters++; it % 2 == 0 }
        .map { lazyMaps++; it * 10 }
        .take(2)
    println("$lazyFilters / $lazyMaps") // 0 / 0 — пока не потребляли
    val lazyResult = pipeline.toList()
    println("$lazyResult: $lazyFilters / $lazyMaps") // [20, 40]: 4 / 2
}
```

`toList()`, `sum()`, `first()` и обход `for` потребляют последовательность. Не любая операция сохраняет потоковую обработку: `sorted()` — ленивый промежуточный шаг, который при потреблении буферизует весь конечный вход перед выдачей отсортированных элементов. Итоговый `toList()` тоже материализует результат.

Ленивый конвейер добавляет накладные расходы, поэтому размер входа сам по себе не гарантирует ускорения: важны число шагов, раннее завершение и стоимость преобразований. Некоторые последовательности допускают только один обход. `Sequence` сам по себе не включает параллельную обработку. [Sequences](https://kotlinlang.org/docs/sequences.html), [контракт Iterable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-iterable/), [stateful sorted](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.sequences/sorted.html).

## Q34. В чём разница между `map` и `flatMap`?

```kotlin
data class Post(val tags: List<String>)
val posts = listOf(Post(listOf("jvm", "kt")), Post(emptyList()), Post(listOf("kt")))
// Каковы типы и элементы posts.map { it.tags } и posts.flatMap { it.tags }?
// Что будет с пустым списком и повтором "kt"?
```

**Разбор примера.** `map` возвращает `List<List<String>>` со значениями `[[jvm, kt], [], [kt]]`, `flatMap` возвращает `List<String>` со значениями `[jvm, kt, kt]`. Пустая коллекция даёт ноль элементов при раскрытии, повтор сохраняется. [Collection transformations](https://kotlinlang.org/docs/collection-transformations.html#flatten).

`map` преобразует каждый элемент один к одному, а `flatMap` — один ко многим с последующим «раскрытием» вложенных коллекций в один плоский список.

```kotlin
val words = listOf("Hello World", "Kotlin is great")

// map: List<T> -> List<R> (1 к 1)
val lengths = words.map { it.length }   // [11, 15]

// flatMap: List<T> -> List<R> (1 ко многим, результат «раскрывается»)
val chars = words.flatMap { it.toList() }
// Первые четыре элемента: H, e, l, l

// Пример: получить все теги всех постов
data class Post(val tags: List<String>)
val posts = listOf(Post(listOf("kotlin", "jvm")), Post(listOf("spring", "kotlin")))
val allTags = posts.flatMap { it.tags }  // [kotlin, jvm, spring, kotlin]
val uniqueTags = allTags.toSet()         // [kotlin, jvm, spring]
```

`flatMap` = `map` + `flatten`. Используется когда из каждого элемента получается коллекция, и нужен плоский результат.

## Q35. (!) Что такое корутины и чем они отличаются от потоков?

```text
Kotlin/JVM, kotlinx.coroutines 1.10.2. Первый launch начинает работу раньше второго в одном runBlocking
на одном потоке и без смены диспетчера. Первый пишет "start", ждёт 100 мс
и пишет "end". Второй пишет "peer". Сравните ожидание через delay(100)
и Thread.sleep(100). Какие строки сосед сможет вывести во время ожидания?
```

```mermaid
graph LR
    T["Поток runBlocking"] --> A["Первая задача: start → ожидание → end"]
    T --> B["Вторая задача: peer"]
```

**Разбор примера.** С `delay` порядок `start → peer → end`, с `Thread.sleep` порядок `start → end → peer`. `runBlocking` блокирует поток вызова до своего завершения, но его внутренний event loop может исполнять другие корутины во время `delay`. [runBlocking](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/run-blocking.html), [delay](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/delay.html).

Корутина — вычисление, которое может приостановиться и возобновиться позже. При вызове действительно приостанавливающей операции поток освобождается для другой работы; обычный блокирующий вызов внутри корутины всё равно занимает поток. Корутины позволяют выполнять много ожидающих задач на ограниченном числе потоков, но количество и стоимость зависят от нагрузки. Подробные вопросы — в [Kotlin Coroutines](kotlin-coroutines-interview.md).

```mermaid
graph LR
    subgraph Thread["Один поток ОС"]
        C1["Coroutine 1<br>suspend...resume"]
        C2["Coroutine 2<br>suspend...resume"]
        C3["Coroutine 3<br>suspend...resume"]
    end
    style Thread fill:#e1f5fe
```

| | Потоки (Threads) | Корутины (Coroutines) |
|---|---|---|
| Стоимость ожидания | Заблокированный поток занимает ресурсы ОС | Приостанавливающая операция освобождает поток; продолжение хранится отдельно |
| Масштабирование | Число потоков ограничено ресурсами процесса и ОС | Много ожидающих корутин может разделять пул потоков |
| Блокирующий код | Занимает поток до завершения вызова | Тоже занимает поток, если вызван внутри корутины |
| Отмена | Доступно прерывание потока | `Job.cancel()` запрашивает кооперативную отмену |

```kotlin
suspend fun fetchUser(): User {
    // Схематично: API клиента должен реально приостанавливать вызов.
    val response = httpClient.get("https://api.example.com/user")
    return response.body()
}

// Запуск корутины
val scope = CoroutineScope(Dispatchers.IO)
scope.launch {
    val user = fetchUser()
    withContext(Dispatchers.Main) {
        updateUI(user)
    }
}
```

```kotlin
import kotlinx.coroutines.*

fun trace(blocking: Boolean) = runBlocking {
    val events = mutableListOf<String>()
    val first = launch {
        events += "start"
        if (blocking) Thread.sleep(100) else delay(100)
        events += "end"
    }
    val second = launch { events += "peer" }
    joinAll(first, second)
    events
}

fun main() {
    println(trace(blocking = false)) // [start, peer, end]
    println(trace(blocking = true))  // [start, end, peer]
}
```

## Q36. Что такое `CoroutineScope`, `Job` и `Dispatcher`?

```text
Kotlin/JVM, kotlinx.coroutines 1.10.2. Сервис владеет scope с SupervisorJob
и Dispatchers.Default. Две его дочерние задачи приостановились на delay,
а третья запущена в независимом scope с тем же Default. Сервис закрывается
и отменяет свой scope. Что произойдёт с задачами и какую роль играет диспетчер?
```

**Разбор примера.** Обе дочерние задачи получают отмену через родительский `Job`. Независимый scope продолжает работу. `SupervisorJob` изолирует обычный сбой одной дочерней задачи от других, но явная отмена родителя всё равно распространяется вниз. Общий `Dispatchers.Default` не делает задачи родственными. [CoroutineScope](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/-coroutine-scope/), [SupervisorJob](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/-supervisor-job.html).

`CoroutineScope` задаёт контекст и область жизни запущенных в нём корутин. `Job` представляет их состояние, иерархию и отмену, а `CoroutineDispatcher` определяет, где и как запланировать продолжение работы. Это не закрепление корутины за одним потоком: после приостановки она может возобновиться на другом потоке, если диспетчер это допускает.

| Компонент | Назначение |
|---|---|
| `CoroutineScope` | Владеет контекстом. Отмена его `Job` распространяется на дочерние задачи |
| **`Job`** | «Ручка» корутины — можно проверить статус, дождаться завершения, отменить |
| **`Dispatcher`** | Планирует выполнение корутины на потоке или пуле; не закрепляет её за одним потоком |

Стандартные диспетчеры:

| Dispatcher | Пул потоков | Использование |
|---|---|---|
| `Dispatchers.Default` | Общий пул рабочих потоков | CPU-bound задачи |
| `Dispatchers.IO` | Потоки для блокирующего I/O; использует общие ресурсы с Default | Блокирующие операции ввода-вывода |
| `Dispatchers.Main` | Поток UI, если платформенный модуль его предоставляет | Обновление UI |
| `Dispatchers.Unconfined` | Не закрепляет выполнение за определённым потоком | Специальные случаи |

Подробнее — [Kotlin Coroutines](kotlin-coroutines-interview.md).

## Q37. В чём разница между `launch` и `async`?

```text
Kotlin/JVM, kotlinx.coroutines 1.10.2. Внутри coroutineScope один блок
отправляет метрику и завершается, другой вычисляет число 42. Число нужно
вызывающему, а отправку нужно дождаться. Что возвращают launch и async?
Что будет, если дочерний async бросит IllegalStateException до await?
```

**Разбор примера.** `launch` возвращает `Job`, его `join()` ждёт завершения. `async` возвращает `Deferred<Int>`, его `await()` отдаёт `42`. Обычный `coroutineScope` ждёт дочерние задачи при выходе. Необработанный `IllegalStateException` из дочернего `async` запускает отмену родителя и соседей без ожидания `await()`. При `supervisorScope` можно изолировать сбой ребёнка и обработать исключение из `await()` внутри области. [async](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/async.html), [обработка исключений](https://kotlinlang.org/docs/exception-handling.html).

Оба билдера запускают корутину, но различаются результатом. `launch` возвращает `Job` для ожидания завершения и отмены, но не отдаёт вычисленное значение. `async` возвращает `Deferred<T>` с результатом; `await()` приостанавливает вызывающую корутину до готовности. Оба билдера следует использовать в управляемой области, чтобы ошибки и отмена не терялись.

```kotlin
import kotlinx.coroutines.*

suspend fun measuredResult(): Int = coroutineScope {
    val metric: Job = launch { println("metric") }
    val result: Deferred<Int> = async { 42 }
    metric.join()
    result.await()
}

fun main() = runBlocking {
    println(measuredResult()) // metric, затем 42
}
```

`launch` удобен для действия, а `async` для вычисления значения. Независимые вычисления могут идти конкурентно. Реальный параллелизм зависит от диспетчера и задач.

## Q38. (!) Какая польза от `@JvmStatic`, `@JvmOverloads` и `@JvmField`?

```kotlin
// Kotlin/JVM 2.4.10
class Config {
    companion object {
        public val VERSION: String = "1.0"
        fun make(): Config = Config()
    }

    fun connect(host: String, port: Int = 8080): String = "$host:$port"
}

// Java-клиенту нужны Config.make(), Config.VERSION как поле
// и вызовы connect("host") и connect("host", 443) на экземпляре.
// Какие объявления нужно аннотировать? Ручные мосты добавлять нельзя.
```

**Разбор примера.** `@JvmStatic` на `make` добавляет статический метод `Config.make()` и сохраняет `Config.Companion.make()`. Для обычного публичного `val VERSION` с backing field подходит `@JvmField`. Java получает `public static final String VERSION`. `@JvmOverloads` на `connect` сохраняет `connect(String, int)` и добавляет `connect(String)`, который передаёт порт `8080`.

| Аннотация | Что увидит Java | Где действует |
|---|---|---|
| `@JvmStatic` | Статический метод или статический аксессор свойства | В примере метод добавляется во внешний класс, метод companion сохраняется |
| `@JvmOverloads` | Перегрузки с подстановкой значений по умолчанию | Java вызывает конкретную сигнатуру, обязательные параметры остаются |
| `@JvmField` | Поле без сгенерированных getter/setter | У companion поле статическое, а у обычного свойства экземпляра оно принадлежит экземпляру |

```kotlin
// Config.kt
class Config {
    companion object {
        @JvmField
        public val VERSION: String = "1.0"

        @JvmStatic
        fun make(): Config = Config()
    }

    @JvmOverloads
    fun connect(host: String, port: Int = 8080): String = "$host:$port"
}
```

```java
// JavaClient.java
public class JavaClient {
    public static void main(String[] args) {
        Config config = Config.make();
        System.out.println(Config.VERSION);             // 1.0
        System.out.println(config.connect("host"));     // host:8080
        System.out.println(config.connect("host", 443)); // host:443
    }
}
```

У `VERSION` без `@JvmField` доступен getter `Config.Companion.getVERSION()`. Аннотация `@JvmStatic` на этом свойстве добавила бы `Config.getVERSION()`. Для прямого доступа к полю нужно свойство с backing field, которое допускает `@JvmField`. Аннотацию нельзя поставить на `private`, `open`, `override`, `const` или делегированное свойство. Один из примеров запрета: companion реализует интерфейс с `val VERSION` и объявляет `override val VERSION: String = "1.0"`.

`@JvmOverloads` последовательно убирает параметры со значением по умолчанию справа налево, оставляя обязательные параметры на месте. Например, для `fun connect(host: String = "localhost", port: Int, ssl: Boolean = false)` добавятся `connect(String, int)` и `connect(int)`. Вызов `connect(443)` использует `"localhost"` и `false`. Перегрузка `connect(int, boolean)` не появится. При значениях по умолчанию у всех трёх параметров появятся `connect(String, int)`, `connect(String)` и `connect()` в дополнение к полной сигнатуре. У класса, все параметры первичного конструктора которого имеют значения по умолчанию, Kotlin/JVM может предоставить публичный конструктор без параметров и без этой аннотации. [Calling Kotlin from Java](https://kotlinlang.org/docs/java-to-kotlin-interop.html), [JvmStatic](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-static/), [JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/), [JvmField](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-field/).

## Q39. Что такое плагины `allOpen` и `noArg`?

```text
Kotlin/JVM и compiler plugins 2.4.10. class Model(val name: String)
помечен @ModelMarker, у name нет default. Framework хочет создать подкласс,
переопределить обычный метод и вызвать рефлексией конструктор без аргументов.
Marker можно настроить у обоих плагинов. Какие преобразования нужны?
```

**Разбор примера.** `all-open` открывает класс и подходящие члены, `no-arg` генерирует отдельный конструктор без аргументов. В настройках ниже параметр `invokeInitializers` определяет, запустится ли инициализация из этого конструктора. Конструктор сам по себе не передаёт корректное значение обязательного `name`.

Это compiler plugins с разными преобразованиями для классов с настроенными аннотациями:

- **`all-open`** делает подходящие классы и члены открытыми для наследования/override без ручного `open`. Он полезен, когда framework строит прокси через подкласс. Для JDK interface proxy final target class сам по себе не препятствие, поэтому плагин не обязателен для любого Spring AOP.
- **`no-arg`** добавляет конструктор **без аргументов**, например для reflective-создания объектов framework-ом. Он не открывает класс сам по себе. Если нужный конструктор уже существует, плагин не требуется ради его добавления.

Пример фрагмента `build.gradle.kts` для Kotlin 2.4.10, с собственной marker-аннотацией:

```kotlin
plugins {
    kotlin("jvm") version "2.4.10"
    kotlin("plugin.allopen") version "2.4.10"
    kotlin("plugin.noarg") version "2.4.10"
}

allOpen {
    annotation("example.ModelMarker")
}
noArg {
    annotation("example.ModelMarker")
    invokeInitializers = false // значение по умолчанию
}
```

```kotlin
// Model.kt
package example

@Target(AnnotationTarget.CLASS)
annotation class ModelMarker

object ConstructionTrace {
    var calls = 0
}

@ModelMarker
class Model(var name: String) {
    val marker = 7
    init { ConstructionTrace.calls++ }
}

fun main() {
    val constructor = Model::class.java.getDeclaredConstructor()
    val model = constructor.newInstance()
    println(model.marker)            // 0: initializer не выполнен
    println(ConstructionTrace.calls) // 0
}
```

При `invokeInitializers=true` тот же generated constructor выполняет initializers: пример напечатает `7` и `1`. Это не обычный вызов primary constructor с корректными обязательными аргументами: framework ещё должен заполнить состояние объекта. Не следует считать «без аргументов» обещанием пустого тела или обычной инициализации.

В Kotlin 2.4.10 сгенерированный конструктор в этом примере скрыт от Kotlin-вызова `Model()`. Java-код и reflection могут его вызвать. В Java-компиляции возможна диагностика об устаревшем API. `kotlin-spring` настраивает all-open для Spring-аннотаций. С Kotlin 2.3.20 Gradle-плагин `kotlin-jpa` автоматически настраивает **no-arg и all-open** для JPA-аннотаций. Прежний preset настраивал `no-arg`. [Kotlin 2.3.20](https://kotlinlang.org/docs/whatsnew2320.html#improved-jpa-support-in-the-kotlin-plugin-jpa-plugin). Версии compiler plugins должны соответствовать версии Kotlin. [All-open](https://kotlinlang.org/docs/all-open-plugin.html), [No-arg](https://kotlinlang.org/docs/no-arg-plugin.html), [kotlin-spring](https://kotlinlang.org/docs/kotlin-spring-plugin.html), [kotlin-jpa](https://kotlinlang.org/docs/kotlin-jpa-plugin.html), [Spring proxying](https://docs.spring.io/spring-framework/reference/core/aop/proxying.html).

## Q40. Что такое `Reflection API` в Kotlin?

```kotlin
data class User(val name: String, val email: String?)
// Kotlin/JVM 2.4.10, kotlin-reflect подключён. Известно имя "email" только
// во время исполнения. Нужно получить значение для User("Ada", null)
// и узнать, допускает ли тип свойства null. Какие метаданные искать?
```

**Разбор примера.** `User::class.memberProperties.single { it.name == "email" }` находит свойство. У `returnType.isMarkedNullable` значение `true`, а `get(User("Ada", null))` возвращает `null`. Это метаданные объявления и конкретное значение соответственно. Порядок перечисления свойств не нужен. [Reflection](https://kotlinlang.org/docs/reflection.html), [KType.isMarkedNullable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.reflect/-k-type/is-marked-nullable.html).

Reflection — API для изучения структуры класса и вызова его членов во время выполнения. Библиотека `kotlin-reflect` представляет Kotlin-типы, свойства и функции с учётом особенностей языка, включая nullability. Некоторые библиотеки сериализации и DI используют рефлексию; другие работают без неё.

```kotlin
import kotlin.reflect.full.memberProperties

data class User(val name: String, val email: String?)

fun main() {
    val user = User("Ada", null)
    val property = User::class.memberProperties.single { it.name == "email" }
    println(property.returnType.isMarkedNullable) // true
    println(property.get(user))                  // null
    println(User::name.get(user))                // Ada
}
```

**Зачем**: динамический анализ типов, вызовы по метаданным и инструменты, которым недоступна статическая информация. Для Kotlin Reflection на JVM нужна библиотека `kotlin-reflect`, например `implementation(kotlin("reflect"))` в Gradle. Для обычной ссылки `User::name` с прямым вызовом `get` или Java reflection такой обход метаданных не требуется.

## Q41. Как работает интерполяция строк (string templates)?

```kotlin
fun main() {
    val name = "Ada"
    println("Hi $name ${name.length}\t!")
    println("""Hi $name ${name.length}\t!""")
    println("Price: ${'$'}9")
}
// Где будет табуляция, а где два отдельных символа \ и t? Что подставится?
```

**Разбор примера.** Обе первые строки подставляют `Ada` и `3`. В обычной строке `\t` становится табуляцией, в raw-строке остаётся двумя символами. Третья строка равна `Price: $9`. Kotlin 2.2 стабилизировал также отдельную форму multi-dollar interpolation, которой в примере нет. [Strings](https://kotlinlang.org/docs/strings.html#string-templates), [Kotlin 2.2](https://kotlinlang.org/docs/whatsnew22.html).

Строковые шаблоны позволяют вставлять значения переменных и выражений прямо в строковый литерал: `$name` для простой переменной и `${...}` для выражения. Они улучшают читаемость, но сами по себе не экранируют данные для SQL, HTML или других форматов. Способ сборки строки на JVM зависит от версии компилятора и целевой платформы.

```kotlin
val name = "Kotlin"
val version = 2.0

// Простая подстановка
println("Hello, $name!")                    // Hello, Kotlin!

// Выражение в фигурных скобках
println("Name length: ${name.length}")       // Name length: 6
println("Next version: ${version + 0.1}")    // Next version: 2.1

// Многострочные строки (raw strings)
val json = """
    {
        "name": "$name",
        "version": $version
    }
""".trimIndent()

// Экранирование $
println("Price: ${'$'}9.99")  // Price: $9.99
```

В обычных и raw-строках используются те же формы `$name` и `${...}`; raw-строки отличаются правилами экранирования символов.

## Q42. Что такое `contracts` в Kotlin?

```text
Kotlin/JVM 2.4.10. Есть top-level fun present(s: String?): Boolean,
чьё тело возвращает s != null. Клиент с параметром s: String? пишет
if (present(s)) println(s.length). Можно ли это скомпилировать?
Как меняется анализ при корректном объявленном контракте функции?
```

**Разбор примера.** Обычный вызов `present(s)` не сообщает анализатору факт ненулевости. Контракт `returns(true) implies (s != null)` позволяет анализатору считать стабильный параметр `s` ненулевым в ветви `if`. Компилятор использует декларацию при анализе, а реализация обязана соблюдать её при каждом вызове. [Kotlin contracts](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.contracts/).

Contracts (экспериментальная фича) — это способ «подсказать» компилятору неочевидную связь между результатом функции и её аргументами, чтобы он мог точнее делать smart cast и анализ потока. Без контракта компилятор не знает, что внутри функции вы проверили аргумент на null; с контрактом — учитывает это после вызова. По сути вы декларируете гарантию вида «если функция вернула `true`, то аргумент точно не null».

```kotlin
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

@OptIn(ExperimentalContracts::class)
fun present(s: String?): Boolean {
    contract { returns(true) implies (s != null) }
    return s != null
}

fun report(s: String?) {
    if (present(s)) println(s.length)
}

fun main() {
    report(null)
    report("Ada") // 3
}
```

`require` и `check` описывают условие нормального возврата. `let` и `run` описывают вызов переданной лямбды через `callsInPlace`. Это разные эффекты, нужные анализу потока.

## Q43. (!) Какие best practices при написании идиоматичного Kotlin-кода?

```text
API принимает List<String> и возвращает все непустые после trim строки
в верхнем регистре, в исходном порядке. Источник может быть изменяемым,
но эта функция менять его не должна. Результат нужен целиком, профиля замеров нет.
Как выразить преобразование и где действительно нужен var?
```

**Разбор примера.** `fun normalize(items: List<String>): List<String> = items.map { it.trim() }.filter { it.isNotEmpty() }.map { it.uppercase() }`. Для `[" a ", "", " B"]` результат `["A", "B"]`, исходный список сохраняется. Реализация обходится без `var`. Если потребуется уменьшить число промежуточных списков, можно рассмотреть `mapNotNull` и проверить результат и стоимость на нужной нагрузке. [Coding conventions](https://kotlinlang.org/docs/coding-conventions.html).

Идиоматичный Kotlin помогает выразить контракт коротко и понятно. Выбор конструкции зависит от задачи и границ API:

1. **`val` по умолчанию** — используйте `var` только когда мутабельность действительно нужна
2. **`data class` для DTO** — вместо boilerplate equals/hashCode/toString
3. **Scope-функции** — `apply` для конфигурации, `let` для null-check, `also` для побочных эффектов
4. **Extension functions** — когда вызов через receiver делает API понятнее
5. **`sealed class`** для ADT — моделирование состояний с исчерпывающим `when`
6. **`Sequence`** — когда ленивость или раннее завершение полезны; для производительности нужен замер
7. **Именованные аргументы** — `createUser(name = "Alice", admin = false)` вместо `createUser("Alice", false)`
8. **Default parameters** — для Kotlin-вызовов; Java API при необходимости требует отдельных перегрузок
9. **`require`/`check`/`error`** — когда их семантика исключений подходит для проверки
10. **Корутины** — когда библиотека и модель жизненного цикла позволяют приостанавливать задачи

```kotlin
fun normalize(items: List<String>): List<String> =
    items.map { it.trim() }
        .filter { it.isNotEmpty() }
        .map { it.uppercase() }

fun main() {
    val input = mutableListOf(" a ", "", " B")
    println(normalize(input)) // [A, B]
    check(input == listOf(" a ", "", " B"))
}
```

## Q44. Что такое `typealias` и когда его использовать?

```kotlin
typealias UserId = String
typealias OrderId = String
fun findUser(id: UserId): String = id
val order: OrderId = "o-7"
// Скомпилируется ли findUser(order)?
// Можно ли объявить две перегрузки find(UserId) и find(OrderId)?
```

**Разбор примера.** `findUser(order)` компилируется и возвращает `"o-7"`. Две перегрузки конфликтуют уже в Kotlin: после раскрытия обоих псевдонимов сигнатура принимает `String`. Для отдельных доменных типов подойдут два `value class`. [Type aliases](https://kotlinlang.org/docs/type-aliases.html).

`typealias` даёт существующему типу дополнительное имя. После объявления `typealias UserId = String` оба имени обозначают один и тот же тип в исходном Kotlin.

```kotlin
// Упрощение сложных типов
typealias UserMap = Map<String, List<User>>
typealias Predicate<T> = (T) -> Boolean
typealias EventHandler = suspend (Event) -> Unit

// Псевдонимы для функциональных типов
typealias Comparator<T> = (T, T) -> Int

// Применение
fun findUsers(predicate: Predicate<User>): List<User> =
    users.filter(predicate)

val byName: Predicate<User> = { it.name.isNotBlank() }
val result = findUsers(byName)
```

Типичные случаи использования:
- **Длинные generic-типы** — `Map<String, List<Pair<Int, String>>>` → `typealias`
- **Функциональные типы** — именование `(Event) -> Unit` для читаемости
- **Псевдонимы для сторонних типов** — упрощение перехода между библиотеками

Вложенные aliases стабильны с Kotlin 2.3. Такой alias не может захватывать параметры типа внешнего класса. [Kotlin 2.3](https://kotlinlang.org/docs/whatsnew23.html#stable-features), [ограничения type aliases](https://kotlinlang.org/docs/type-aliases.html#nested-type-aliases).

**Отличие от `value class`:** `typealias` не даёт type-safety (компилятор принимает оригинальный тип вместо псевдонима). `value class` — это новый тип.

```kotlin
typealias UserId = String
typealias ProductId = String

fun findUser(id: UserId) { /* ... */ }

val productId: ProductId = "prod-1"
findUser(productId)  // Компилируется! — нет type-safety

// Два отдельных типа, если нужно проверять назначение идентификатора:
@JvmInline value class TypedUserId(val value: String)
@JvmInline value class TypedProductId(val value: String)
fun findTypedUser(id: TypedUserId) = id.value
// findTypedUser(TypedProductId("x")) вызывает ошибку компиляции.
```

## Q45. Что такое `object expression` (анонимный объект) и чем отличается от `object declaration`?

```kotlin
object Desk
fun make() = object { val code = 7 }
// make публичная. Вызовите make() дважды и сравните результаты по ===.
// Отдельно сравните Desk === Desk. Доступен ли make().code клиенту
// и доступен ли code у такого же локального анонимного объекта?
```

**Разбор примера.** Два результата `make()` дают `false` по `===`, `Desk === Desk` даёт `true`. Публичная функция без указанного суперкласса или интерфейса раскрывает анонимный тип как `Any`, поэтому `make().code` недоступен. У локальной переменной с выведенным анонимным типом `code` доступен. [Object expressions](https://kotlinlang.org/docs/object-declarations.html#object-expressions).

Оба используют ключевое слово `object`, но это разные вещи. `object declaration` (`object Foo { }`) — именованный синглтон, инициализируемый при первом обращении в рамках соответствующей загрузки класса. `object expression` (`object : Interface { }`) создаёт анонимный объект при выполнении выражения. Первый подходит для общего экземпляра, второй — для локальной реализации.

```kotlin
// object expression — анонимный объект (создаётся каждый раз заново)
val comparator = object : Comparator<String> {
    override fun compare(a: String, b: String) = a.length - b.length
}

// Можно реализовывать несколько интерфейсов
val handler = object : EventListener, Closeable {
    override fun onEvent(e: Event) { println(e) }
    override fun close() { println("closed") }
}

// Без базового типа — просто анонимная структура данных
val point = object {
    val x = 10
    val y = 20
}
println(point.x)  // 10 (доступно в локальном контексте)
```

**Отличия от `object declaration`:**

| | `object declaration` | `object expression` |
|---|---|---|
| Синтаксис | `object MySingleton { }` | `object : Interface { }` |
| Создание | Один экземпляр на JVM в пределах загрузчика класса | Новый объект при каждом вычислении выражения |
| Имя | Именованный | Анонимный |
| Инициализация | Lazy (при первом обращении) | Немедленно |
| Применение | Синглтоны, утилиты, factory | Реализация интерфейса на месте |

```kotlin
// object declaration — Singleton
object Registry {
    private val entries = mutableMapOf<String, Any>()
    fun register(key: String, value: Any) { entries[key] = value }
}

// object expression — одноразовая реализация
button.addClickListener(object : ClickListener {
    override fun onClick() { doSomething() }
})

// В Kotlin предпочтительнее SAM-конверсия (если это Java SAM или Kotlin fun interface):
button.addClickListener { doSomething() }
```

Официальный Kotlin Coding Conventions: [kotlinlang.org/docs/coding-conventions.html](https://kotlinlang.org/docs/coding-conventions.html)

---

## See also

- [Kotlin Coroutines](kotlin-coroutines-interview.md) — подробные вопросы по корутинам и Flow
- [Kotlin коллекции](kotlin-collections-interview.md) — List, Set, Map, Sequence и операции
- [Исключения в Kotlin](kotlin-exceptions-interview.md) — обработка ошибок, Result, sealed hierarchy
- [DSL в Kotlin](kotlin-dsl-interview.md) — domain-specific languages и type-safe builders
- [Интероп Kotlin и Java](kotlin-interop-java-interview.md) — @JvmStatic, platform types, SAM
- [Сериализация в Kotlin](kotlin-serialization-interview.md) — `kotlinx.serialization` и форматы
- [Java Core](../java/java-core-interview.md) — основы Java для сравнения с Kotlin
- [Java Concurrency](../java/java-concurrency-interview.md) — многопоточность JVM, сравнение с корутинами
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — Kotlin со Spring Boot и Spring Data
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — паттерны, реализованные на Kotlin

- [Kotlin Coroutines](kotlin-coroutines-interview.md)
- [DSL в Kotlin](kotlin-dsl-interview.md)
- [исключения в Kotlin](kotlin-exceptions-interview.md)
- [интероп Kotlin и Java](kotlin-interop-java-interview.md)
- [сериализация в Kotlin](kotlin-serialization-interview.md)
