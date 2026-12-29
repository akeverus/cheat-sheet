---
title: "Вопросы на собеседовании: Исключения в Kotlin"
description: "Обработка исключений в Kotlin: отсутствие checked exceptions, try как выражение, Nothing, runCatching/Result, @Throws, use(), require/check/error, обработка в корутинах, sealed-иерархии ошибок, Arrow Either."
tags:
  - interview
  - programming-languages
  - kotlin-exceptions-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "исключения в Kotlin"
  - "Kotlin exceptions interview"
  - "Kotlin error handling"
prerequisites: []
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: исключения в `Kotlin`

Обработка исключений в `Kotlin`: отсутствие `checked exceptions`, `try` как выражение, тип `Nothing`, `runCatching`/`Result`, аннотация `@Throws`, функция `use()`, `require`/`check`/`error`, обработка исключений в корутинах (`CoroutineExceptionHandler`, `SupervisorJob`), `sealed class` иерархии для ошибок, `Arrow Either`/`Raise`.

## Введение

В Kotlin/JVM компилятор позволяет вызывать функции с исключениями без обязательного `catch` или объявления `throws`. `try` может вычислять значение, а `Result`, закрытые иерархии и Arrow позволяют передавать отказ вместе с успешными исходами. В корутинах важно различать отмену, сбой дочерней задачи и то, где вызывающий код наблюдает причину.

Примеры рассчитаны на Kotlin/JVM 2.4.10 с целевой JVM 17, `kotlinx.coroutines` 1.10.2 и Arrow 2.2.0. Вопросы о старом поведении указывают отдельную версию. Версию библиотеки выбирают независимо от версии компилятора.

## Полезные ссылки

### Официальная документация

- [Kotlin Exception handling](https://kotlinlang.org/docs/exceptions.html) — базовые механизмы обработки исключений
- [Kotlin Nothing type](https://kotlinlang.org/docs/exceptions.html#the-nothing-type) — тип `Nothing` и его роль
- [Kotlin Coroutines: Exception handling](https://kotlinlang.org/docs/exception-handling.html) — исключения в корутинах
- [Kotlin Result](https://kotlinlang.org/api/latest/jvm/stdlib/kotlin/-result/) — API класса `Result`
- [Arrow Error Handling](https://arrow-kt.io/learn/typed-errors/) — типизированные ошибки в Arrow

### Baeldung

- [Exception Handling in Kotlin — Baeldung](https://www.baeldung.com/kotlin/exception-handling) — try-catch, множественные блоки catch, finally
- [Functional Error Handling in Kotlin — Baeldung](https://www.baeldung.com/kotlin/functional-error-handling) — функциональные подходы к обработке ошибок
- [Async Exception Handling in Kotlin — Baeldung](https://www.baeldung.com/kotlin/coroutine-exception-handling) — обработка исключений в корутинах
- [Result Class in Kotlin — Baeldung](https://www.baeldung.com/kotlin/result-class) — работа с классом Result для явной обработки ошибок

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы: checked/unchecked, try-catch, Nothing**
- [Q1. (!) Есть ли в `Kotlin` проверяемые исключения?](#q1--есть-ли-в-kotlin-проверяемые-исключения)
- [Q2. (!) Какое значение даёт `try-catch`, если `finally` завершается без `return` и `throw`?](#q2)
- [Q3. (!) Что означает `Nothing` как возвращаемый тип функции, которая всегда бросает исключение?](#q3)
- [Q4. Чем `Nothing` отличается от `Unit` как возвращаемый тип функции?](#q4)

**`runCatching`, `Result`, функциональная обработка**
- [Q5. (!) Что такое `runCatching` и как работает `Result`?](#q5--что-такое-runcatching-и-как-работает-result)
- [Q6. На какие группы делятся операции над `Result`?](#q6)
- [Q7. Почему в Kotlin 1.3–1.4 прямой возврат `Result` был запрещён, а сейчас разрешён?](#q7)
- [Q8. Чем `Result` отличается от `try-catch` при передаче ошибки вызывающему коду?](#q8)

**`require`, `check`, `error` и валидация**
- [Q9. (!) Для чего нужны `require`, `check` и `error`?](#q9--для-чего-нужны-require-check-и-error)
- [Q10. Чем `assert` отличается от `require`/`check` на Kotlin/JVM?](#q10)

**Java-интероп: `@Throws`, checked exceptions**
- [Q11. (!) Как работает аннотация `@Throws` для Java-интеропа?](#q11--как-работает-аннотация-throws-для-java-интеропа)
- [Q12. Как из `Kotlin` вызывать Java-код с `checked exceptions`?](#q12-как-из-kotlin-вызывать-java-код-с-checked-exceptions)

**Управление ресурсами: `use()`**
- [Q13. (!) Как `use()` закрывает `Closeable` и что происходит, если и блок, и `close()` выбросили исключение?](#q13)
- [Q14. Чем `use()` отличается от `try-with-resources` в Java?](#q14-чем-use-отличается-от-try-with-resources-в-java)

**Исключения в корутинах**
- [Q15. (!) Как сбой дочернего `launch` распространяется при обычном родительском `Job`?](#q15)
- [Q16. (!) Когда `CoroutineExceptionHandler` получает необработанный сбой `launch`?](#q16)
- [Q17. (!) Чем `SupervisorJob` отличается от обычного `Job` при сбое прямого дочернего `launch`?](#q17)
- [Q18. Почему `CancellationException` нельзя превращать в обычный результат в широком `catch` внутри корутины?](#q18)
- [Q19. Как локально обработать сбой `async` через `await` и что происходит с обычным родителем до ожидания?](#q19)
- [Q20. Какие ошибки перехватывает оператор `catch` в Kotlin Flow?](#q20)
- [Q21. Что происходит при сбое прямого ребёнка внутри `supervisorScope`?](#q21)

**Sealed-классы для обработки ошибок**
- [Q22. (!) Когда вместо исключений лучше использовать `sealed class` результаты?](#q22--когда-вместо-исключений-лучше-использовать-sealed-class-результаты)
- [Q23. Как представить одну ошибку сразу в двух группах закрытой типизированной иерархии?](#q23)

**Arrow: функциональная обработка ошибок**
- [Q24. (!) Что такое `Either` в Arrow и чем он лучше исключений?](#q24--что-такое-either-в-arrow-и-чем-он-лучше-исключений)
- [Q25. Что такое `Raise` DSL в Arrow?](#q25-что-такое-raise-dsl-в-arrow)
- [Q26. Можно ли вызывать `bind()` внутри `suspend`-функции вместе с `withContext`?](#q26)

**Иерархия пользовательских исключений и практики**
- [Q27. Как спроектировать неглубокую иерархию непроверяемых доменных исключений для Kotlin/JVM?](#q27-как-проектировать-иерархию-пользовательских-исключений)
- [Q28. (!) Какие практики обработки ошибок рекомендуются в `Kotlin`?](#q28--какие-практики-обработки-ошибок-рекомендуются-в-kotlin)
- [Q29. Как правильно логировать и пробрасывать исключения?](#q29-как-правильно-логировать-и-пробрасывать-исключения)
- [Q30. Какая пара действий показывает анти-паттерны обработки ошибок?](#q30)
- [Q31. Где перехватить обычное исключение из блока `withContext`?](#q31)
- [Q32. Чем `kotlin.Result` отличается от `Either` Arrow по типу ошибки?](#q32)

**kotlin.Result и runCatching**
- [Q33. Как использовать `kotlin.Result` как функциональную альтернативу `try-catch`?](#q33-как-использовать-kotlinresult-как-функциональную-альтернативу-try-catch)
- [Q34. Почему `runCatching` в suspend-коде может скрыть отмену корутины?](#q34)

**Kotlin Nothing и иерархия исключений**
- [Q35. Как `Nothing` используется в функциях, всегда бросающих исключение?](#q35-как-nothing-используется-в-функциях-всегда-бросающих-исключение)
- [Q36. Иерархия `Error` vs `Exception` в JVM — что доступно в Kotlin?](#q36-иерархия-error-vs-exception-в-jvm--что-доступно-в-kotlin)

**@Throws и inline-функции**
- [Q37. Как `@Throws` работает с inline-функциями?](#q37-как-throws-работает-с-inline-функциями)

**Structured concurrency и propagation**
- [Q38. Как сбой дочерней корутины распространяется в `coroutineScope` с обычным `Job`?](#q38)
- [Q39. Чем различаются `bind` и `zipOrAccumulate` при обработке ошибок Arrow?](#q39)
- [Q40. Что делают `SupervisorJob` и `CoroutineExceptionHandler` при сбое прямого дочернего `launch`?](#q40)

---

## Q1. (!) Есть ли в `Kotlin` проверяемые исключения?

```text
Kotlin/JVM. Java-метод Config.read() объявлен как String read() throws IOException.
Код Kotlin вызывает Config.read() без try/catch. При чтении отсутствующего файла
Java-метод выбрасывает IOException. Что проверит компилятор и что произойдёт при вызове?
```

У компилятора Kotlin нет требования обрабатывать или объявлять исключения, в том числе те, которые Java объявляет как проверяемые. Вызов `Config.read()` компилируется. Если метод выбросит `IOException`, этот же объект исключения распространится по стеку до подходящего обработчика. Проверка Java остаётся в силе при компиляции Java-кода.

Отсутствие требования `catch` упрощает промежуточные вызовы. Оно оставляет библиотеке решение о том, как выразить ожидаемый отказ. Сигнатура может возвращать `Result<T>`, закрытую иерархию исходов или `Either<E, T>`. Для Java API можно отдельно объявить контракт через `@Throws`.

См. [обработку исключений в Kotlin](https://kotlinlang.org/docs/exceptions.html) и [Kotlin/Java интероп](kotlin-interop-java-interview.md).

<a id="q2"></a>

## Q2. (!) Какое значение даёт `try-catch`, если `finally` завершается без `return` и `throw`?

```text
Два независимых вызова parse("42") и parse("bad"):
fun parse(s: String): Int = try {
    s.toInt()
} catch (e: NumberFormatException) {
    -1
} finally {
    println("done")
}
Какие значения вернёт функция и что напечатает?
```

В Kotlin значение выражения `try-catch` можно присвоить переменной. Результатом становится последнее выражение той ветки, которая реально выполнилась (`try` при успехе или `catch` при перехвате). При нормальном завершении `finally` вычисленное значение сохраняется. В примере оба вызова печатают `done`. Первый возвращает `42`, второй `-1`. Если сам `finally` бросит исключение или выйдет из функции через `return`, этим завершится весь вызов.

```kotlin
val number: Int = try {
    input.toInt()
} catch (e: NumberFormatException) {
    0  // значение по умолчанию при ошибке парсинга
}

// Можно комбинировать с when, let, и т.д.
val result = try { parseJson(raw) } catch (e: Exception) { null }
    ?: defaultValue
```

Тип всего выражения — общий супертип типов обеих веток. Если `try` возвращает `Int`, а `catch` — `Nothing` (например, заканчивается на `throw`), то тип выражения сужается до `Int`: ветка с `Nothing` «не считается», ведь она не возвращает значение.

Значение ветки задаёт её последнее выражение. Предшествующие операции выполняются прежде, чем оно будет вычислено.

```kotlin
val parsed = try {
    logger.info("Parsing...")
    parse(input)  // это значение вернётся
} catch (e: ParseException) {
    logger.warn("Parse failed", e)
    fallback      // и это значение вернётся
}
```

<a id="q3"></a>

## Q3. (!) Что означает `Nothing` как возвращаемый тип функции, которая всегда бросает исключение?

```text
fun fail(): Nothing = throw IllegalStateException("missing")
fun name(input: String?) {
    val value = input ?: fail()
    println(value.length)
}
Почему последняя строка компилируется и выполнится ли она при input == null?
```

**`Nothing`** — тип, у которого **нет ни одного экземпляра**. Раз значение типа `Nothing` создать невозможно, функция с таким возвращаемым типом **никогда не завершается нормально**: она либо всегда бросает исключение, либо уходит в бесконечный цикл. Это позволяет компилятору точно знать, что код после её вызова недостижим.

```kotlin
fun fail(message: String): Nothing {
    throw IllegalStateException(message)
}

// Компилятор знает, что после fail() код недостижим
val name = value ?: fail("Value is required")
// name имеет тип String (не String?), потому что fail() — Nothing
```

**Зачем нужен `Nothing`:**

1. **Анализ потока управления** — компилятор понимает, что ветка с `Nothing` прерывает выполнение, поэтому она не участвует в выводе общего типа и не требует возвращать значение:

```kotlin
val x: String = when (input) {
    is String -> input
    is Int -> input.toString()
    else -> throw IllegalArgumentException("Unsupported") // Nothing — все ветки покрыты
}
```

2. **`Nothing?`** — тип, допускающий единственное значение `null`. Литерал `null` имеет тип `Nothing?`, что позволяет присваивать его любому nullable-типу.

3. **Пустые коллекции** — `emptyList<Nothing>()` совместим с любым `List<T>`.

При `input = null` вызов `fail()` завершает выполнение до `println`. Для ненулевого входа `value` имеет тип `String`: у правого операнда `?:` нет нормального результата. См. [спецификацию Nothing](https://kotlinlang.org/spec/type-system.html#kotlinnothing).

<a id="q4"></a>

## Q4. Чем `Nothing` отличается от `Unit` как возвращаемый тип функции?

```text
fun record(): Unit { println("saved") }
fun reject(): Nothing { throw IllegalStateException("rejected") }
Для каждого вызова отдельно: возможен ли нормальный возврат и какое значение
получит вызывающий код?
```

Все три связаны с «отсутствием полезного результата», но означают разное: `Nothing` — функция вообще не возвращается, `Unit` — возвращается, но ничего значимого не отдаёт, `Void` (`Java`) — заглушка-обёртка для дженериков.

| Характеристика | `Nothing` | `Unit` | `Void` (Java) |
|---|---|---|---|
| Экземпляры | Ни одного | Один (`Unit`) | Нет обычных экземпляров. Nullable-ссылка может быть `null` |
| Семантика | Функция не возвращается | Функция ничего полезного не возвращает | Аналог `void` для generics |
| Пример | `throw`, бесконечный цикл | `println()`, setter | `Callable<Void>` |
| Подтип всех типов | Да | Нет | Нет |

`Nothing` является нижним типом Kotlin. Выражение `throw Exception()` имеет этот тип и подходит в позиции, где ожидается значение другого типа.

```kotlin
val value: String = TODO()  // TODO() возвращает Nothing — компилируется
```

После `record()` выполнение продолжается, и в Kotlin выражение имеет значение `Unit`. После `reject()` значение получить невозможно. На JVM `void` в дескрипторе метода и класс `java.lang.Void` для generic API имеют разные роли.

## Q5. (!) Что такое `runCatching` и как работает `Result`?

```text
val ok = runCatching { "42".toInt() }
val bad = runCatching { "xyz".toInt() }
Что получат вызывающий код и следующий обработчик в каждом случае?
```

```mermaid
flowchart LR
    A["Вход 42"] --> C["runCatching"]
    B["Вход xyz"] --> C
    C --> D["Вызывающий код"]
```

**`runCatching { ... }`** — функция стандартной библиотеки, которая выполняет блок и оборачивает исход в **`Result<T>`** вместо того, чтобы пробрасывать исключение:
- при успехе — `Result.success(value)`;
- при любом `Throwable` — `Result.failure(exception)`.

Главная идея: ошибка превращается в **значение**, которое можно передавать дальше и обрабатывать функционально (`map`, `getOrElse`, `fold`), не разрывая поток выполнения через `try-catch`.

```kotlin
data class User(val displayName: String)
class UserNotFoundException(val id: Long) : RuntimeException("User $id not found")

fun loadUser(
    id: Long,
    findById: (Long) -> User?,
    defaultUser: User
): User {
    val result = runCatching { findById(id) ?: throw UserNotFoundException(id) }
    return result.getOrElse { cause ->
        if (cause is UserNotFoundException) defaultUser else throw cause
    }
}
```

Если поиск вернул `null`, функция отдаст запасного пользователя. Сетевой сбой или отмена выйдут наружу с исходной причиной.

Есть также **extension-вариант**: `obj.runCatching { method() }` — вызывает метод на объекте и оборачивает результат.

```kotlin
val parsed = "42".runCatching { toInt() }  // Result.success(42)
val failed = "abc".runCatching { toInt() } // Result.failure(NumberFormatException)
```

```mermaid
graph LR
    A["runCatching { block }"] --> B{Исключение?}
    B -- Нет --> C["Result.success(value)"]
    B -- Да --> D["Result.failure(exception)"]
    C --> E[".getOrElse / .map / .onSuccess"]
    D --> E
```

`runCatching` возвращает `Success(42)` и `Failure(NumberFormatException)` соответственно. Он охватывает весь `Throwable`, в том числе `Error` и `CancellationException`. Решение о запасном исходе принимается отдельно. См. [контракт runCatching](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/run-catching.html).

<a id="q6"></a>

## Q6. На какие группы делятся операции над `Result`?

```text
Для Result.success(6) и Result.failure<Int>(IOException("disk")) выберите операции
для трёх независимых действий: получить число с запасным значением при сбое,
изменить только успешное значение и записать причину ошибки.
Дальнейшая цепочка получает результат самого действия записи. На входе с ошибкой
этот результат должен остаться failure с тем же объектом IOException.
Запись причины завершается штатно.
```

`Result<T>` даёт набор операторов трёх групп: **извлечь значение** (`getOrNull`, `getOrElse`, `getOrThrow`), **преобразовать** (`map`, `recover` и их `*Catching`-варианты) и **отреагировать на исход** (`onSuccess`, `onFailure`, `fold`). Это позволяет строить цепочки без явных `try-catch`.

| Оператор | Описание |
|---|---|
| `getOrNull()` | Значение или `null` |
| `getOrDefault(default)` | Значение или значение по умолчанию |
| `getOrElse { e -> ... }` | Значение или результат лямбды |
| `getOrThrow()` | Значение или проброс исключения |
| `map { v -> ... }` | Трансформация успешного значения |
| `mapCatching { v -> ... }` | `map` + перехват исключений в лямбде |
| `recover { e -> ... }` | Замена ошибки на значение |
| `recoverCatching { e -> ... }` | `recover` + перехват исключений |
| `onSuccess { v -> ... }` | Побочный эффект при успехе |
| `onFailure { e -> ... }` | Побочный эффект при ошибке |
| `fold(onSuccess, onFailure)` | Свёртка обоих случаев |

```kotlin
import java.io.IOException

fun main() {
    val cause = IOException("disk")
    val original = Result.failure<Int>(cause)
    val logged = original.onFailure { println(it.message) }
    val recovered = original.recover {
        println(it.message)
        if (it is IOException) 0 else throw it
    }

    check(logged.exceptionOrNull() === cause)
    check(recovered.exceptionOrNull() == null)
    check(recovered.getOrThrow() == 0)
    check(original.exceptionOrNull() === cause)
}
```

Каждый вызов печатает `disk`. `onFailure` отдаёт в следующую операцию исходный сбой. `recover` в этом примере возвращает `Success(0)`, хотя отдельно сохранённый `original` по-прежнему содержит ту же ошибку. Если само действие записи бросит исключение, `onFailure` его пробросит.

`map` вызовет преобразование только для `6`. На исходной ошибке оно сохранит `IOException`. `onFailure` выполнит действие для ошибки и вернёт исходный `Result`. Если преобразование само бросит исключение, `map` пробросит его, а `mapCatching` вернёт новый failure. Аналогичное различие есть у `recover` и `recoverCatching`. `fold` возвращает значение выбранного обработчика. [Контракт onFailure](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/on-failure.html) · [Контракт recover](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/recover.html).

Для необязательного файла конфигурации можно подставить настройки по умолчанию только при `NoSuchFileException` на этапе чтения. Ошибка разбора или проверки конфигурации должна остаться видимой вызывающему коду.

```kotlin
import java.nio.file.Files
import java.nio.file.NoSuchFileException
import java.nio.file.Path

fun loadConfig(path: Path): Config {
    val raw = try {
        Files.readString(path)
    } catch (e: NoSuchFileException) {
        return Config.default()
    }

    return runCatching { parseConfig(raw) }
        .mapCatching { validate(it) } // возвращает проверенный Config
        .onFailure { logger.error("Config error", it) }
        .getOrThrow()
}
```

<a id="q7"></a>

## Q7. Почему в Kotlin 1.3–1.4 прямой возврат `Result` был запрещён, а сейчас разрешён?

```text
Сравните Kotlin 1.4 и 1.5 со штатными настройками компилятора:
fun lookup(): Result<Int> = Result.success(42)
Как изменилась допустимость сигнатуры и зачем существовало прежнее ограничение?
```

Сегодня такого ограничения уже нет: прямой возврат `Result<T>` разрешён начиная с Kotlin 1.5. Компиляторы 1.3–1.4 по умолчанию отклоняли такой прямой возврат. Для осознанного обхода существовал флаг `-Xallow-result-return-type`.

**Почему запрет существовал.** Разработчики Kotlin оставляли возможность изменить семантику функций, возвращающих `Result`, и работу nullable-операторов с этим типом без поломки уже написанного кода. Ограничение сняли в Kotlin 1.5. Представление `Result` как value class на JVM — отдельная деталь реализации, не названная причиной запрета в [Kotlin KEEP](https://github.com/Kotlin/KEEP/blob/main/proposals/stdlib/KEEP-0127-result.md).

**Что выбрать сейчас.** Технически `Result` в сигнатурах разрешён, но для **доменных ошибок** часто выразительнее `sealed class`-иерархия: она называет каждый вид ошибки отдельным типом, тогда как `Result` всегда несёт безликий `Throwable`.

```kotlin
fun lookup(): Result<Int> = Result.success(42)

sealed class UserResult {
    data class Found(val name: String) : UserResult()
    data class NotFound(val id: Long) : UserResult()
    data class AccessDenied(val reason: String) : UserResult()
}
```

<a id="q8"></a>

## Q8. Чем `Result` отличается от `try-catch` при передаче ошибки вызывающему коду?

```text
Kotlin/JVM. Два suspend API вызывают один и тот же readRaw().
Контракт readResult(): Result<Int> предписывает вернуть Failure для IOException
от чтения. Контракт readInt(): Int оставляет этот IOException исключением.
Отмена корутины должна распространяться в обоих API.
Как вызывающий код получит и передаст сбой чтения в каждом случае?
```

Ключевое различие: `Result` трактует ошибку как **значение** (данные, которые можно вернуть и скомпоновать), а исключение передаётся по стеку до `catch`. Внутри `catch` его также можно преобразовать в значение. Отсюда вытекают и остальные отличия.

| Критерий | `Result` / `runCatching` | `try-catch` |
|---|---|---|
| Стиль | Функциональный | Императивный |
| Ошибка как... | Значение (данные) | Исключение (control flow) |
| Композиция | `map`/`recover`/`fold` цепочки | Вложенные блоки |
| Проброс наверх | Возврат `Result` | `throw` / `rethrow` |
| Очистка ресурсов | Нет `finally` | Есть `finally` |

**`Result` уместен**, когда:
- ошибка — часть доменной логики (файл не найден, невалидный формат)
- нужно передать ошибку выше как данные
- нужно скомпоновать несколько операций, каждая из которых может упасть

**`try-catch` уместен**, когда:
- нужна очистка ресурсов (`finally`)
- перехват на границе приложения (контроллер, `main`)
- нужно обработать конкретный известный тип сбоя и сохранить прочие причины

Узкий перехват связывает контракт с реализацией:

```kotlin
import java.io.IOException

suspend fun readResult(readRaw: suspend () -> Int): Result<Int> = try {
    Result.success(readRaw())
} catch (e: IOException) {
    Result.failure(e)
}

suspend fun readInt(readRaw: suspend () -> Int): Int = readRaw()
```

Если чтение бросило `IOException("disk")`, `readResult` возвращает контейнер с исходной причиной. Вызывающий код может вернуть его дальше или прочитать причину через `exceptionOrNull()`. Из `readInt` исключение выходит к ближайшему подходящему `catch`. При `CancellationException` оба вызова пробрасывают отмену. Запись `Result.success(readRaw())` сама по себе вычисляет аргумент до вызова фабрики, поэтому без перехвата она тоже пробросила бы `IOException`. [Фабрики Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/) · [Отмена корутин](https://kotlinlang.org/docs/cancellation-and-timeouts.html).

## Q9. (!) Для чего нужны `require`, `check` и `error`?

```text
У сервиса три независимых случая:
- вызывающий передал отрицательное значение суммы;
- сервис вызван после завершения его жизненного цикла;
- достигнута ветка, которая по контракту недостижима.
Какая проверка уместна в каждом месте и какого типа будет исключение?
```

Это три функции стандартной библиотеки для **fail-fast**-валидации: они проверяют условие и бросают исключение, как только что-то не так, — чтобы программа упала раньше и ближе к источнику проблемы, а не позже с непонятным сообщением. Различаются они тем, **что именно** проверяют и какое исключение бросают:

| Функция | Назначение | Исключение |
|---|---|---|
| `require(condition)` | Проверка **аргументов** | `IllegalArgumentException` |
| `check(condition)` | Проверка **состояния** | `IllegalStateException` |
| `error(message)` | Безусловное прерывание | `IllegalStateException` |

```kotlin
fun transfer(amount: BigDecimal, from: Account, to: Account): TransferResult {
    require(amount > BigDecimal.ZERO) { "Amount must be positive: $amount" }
    check(from.isActive) { "Source account ${from.id} is inactive" }
    if (from.balance < amount) return TransferResult.InsufficientFunds

    return when (val phase = from.transferPhase) {
        "READY" -> postTransfer(amount, from, to)
        else -> error("Unexpected phase after account validation: $phase")
    }
}
```

**`requireNotNull(value)`** и **`checkNotNull(value)`** — варианты для проверки на `null`, возвращающие non-null значение (smart cast):

```kotlin
val user = requireNotNull(findUser(id)) { "User $id not found" }
// user имеет тип User (не User?)
```

`error` возвращает `Nothing`. `require` и `check` при успехе возвращают `Unit`, а варианты `*NotNull` возвращают ненулевое значение. Контракты stdlib помогают анализу потока, например после `require(value != null)` компилятор может сузить тип стабильной локальной переменной. В примере к переводу допускается только внутренняя фаза `READY`. Любая другая фаза после валидации нарушает инвариант сервиса. Нехватка средств возвращается как штатный доменный исход, как в Q22. [Контракт error](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/error.html).

<a id="q10"></a>

## Q10. Чем `assert` отличается от `require`/`check` на Kotlin/JVM?

```text
Kotlin/JVM 2.4.10, режим компилятора -Xassertions=legacy.
fun predicate(): Boolean { println("predicate"); return false }
fun test() { assert(predicate()) { "invalid" } }
Запустите test() с -da и -ea в отдельных JVM. Как меняются вычисление predicate()
и исключение? Что будет, если заменить assert одним из require/check?
```

В режиме `legacy` оба запуска напечатают `predicate`: аргумент `Boolean` вычисляется до проверки режима. При `-da` исключения не будет. При `-ea` сработает ленивое сообщение и будет выброшен `AssertionError("invalid")`. Для `require` и `check` флаг JVM роли не играет. При ложном условии они выбросят соответственно `IllegalArgumentException` и `IllegalStateException`.

Для контракта входа или инварианта нужна проверка, обязательная в рабочем запуске. Условие `assert` стоит писать без полезных побочных эффектов. Kotlin/JVM 2.4.10 также предоставляет режимы `-Xassertions=jvm`, `always-enable` и `always-disable`. Они меняют генерацию проверки, поэтому пример с вычислением аргумента зафиксирован для `legacy`. См. [API assert](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/assert.html) и справку `kotlinc -X` для выбранной версии.

## Q11. (!) Как работает аннотация `@Throws` для Java-интеропа?

```text
Kotlin/JVM. Сравните два публичных метода с одним телом:
fun plain(): String = throw java.io.IOException("disk")
@Throws(java.io.IOException::class)
fun declared(): String = throw java.io.IOException("disk")
Какие отдельные вызовы пропустит javac без catch или throws и что реально бросит JVM?
```

Аннотация `@Throws` добавляет объявление `throws` в атрибут `Exceptions` сгенерированного JVM-метода. Kotlin по-прежнему разрешает вызов без `catch`. Компилятор Java читает объявление и требует обработать или объявить проверяемый тип, такой как `IOException`. Объявление также доступно через reflection.

```kotlin
@Throws(IOException::class)
fun readConfig(path: String): Config {
    return File(path).readText().let { parseConfig(it) }
}
```

В байткоде метод будет иметь `throws IOException`, и Java-компилятор потребует обработки:

```java
// Java-код — компилятор требует try-catch или throws
try {
    Config config = KotlinUtilKt.readConfig("/etc/app.conf");
} catch (IOException e) {
    // обязательная обработка
}
```

**Без `@Throws`** Java-код вызовет метод без обязательной обработки. Если исключение всё-таки возникнет, то это будет тот же `IOException`. Проверяемость ограничивает компиляцию исходников Java, а JVM не меняет тип на `RuntimeException`. Поэтому `@Throws` ставят на Kotlin-функции, которые осознанно бросают исключения и предназначены для вызова из Java.

Можно перечислить несколько типов: `@Throws(IOException::class, ParseException::class)`.

> Подробнее об интеропе — [Kotlin/Java интероп](kotlin-interop-java-interview.md).

Поэтому `plain()` допустим в Java без `catch`, а для `declared()` нужно обработать или объявить `IOException`. Изолированный `catch (IOException)` вокруг одного `plain()` Java-компилятор отклонит. См. [Kotlin и Java](https://kotlinlang.org/docs/java-to-kotlin-interop.html#checked-exceptions) и [JLS §11.2.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html#jls-11.2.3).

## Q12. Как из `Kotlin` вызывать Java-код с `checked exceptions`?

```text
Kotlin/JVM. У Java-метода Files.readString(path) есть throws IOException.
Файл отсутствует. Клиент Kotlin в одном случае вызывает его напрямую, в другом
перехватывает NoSuchFileException. Что произойдёт при компиляции и запуске?
```

`Kotlin` **не различает** `checked` и `unchecked` исключения. Java-метод с `throws IOException` из `Kotlin` вызывается как обычная функция — обрабатывать исключение **не обязательно**:

```kotlin
// Java: void close() throws IOException
// Kotlin: вызов без обязательной обработки
stream.close()  // компилятор не жалуется

// Но можно обработать по желанию
try {
    stream.close()
} catch (e: IOException) {
    logger.warn("Failed to close stream", e)
}
```

Это одно из ключевых отличий `Kotlin` от `Java`: Kotlin не применяет Java-проверку `throws` к вызову. Ответственность за обработку лежит на разработчике, а не на компиляторе.

Оба вызова компилируются. В стандартной локальной файловой системе при отсутствии файла `Files.readString` бросит `NoSuchFileException`, подтип `IOException`. При прямом вызове он уйдёт выше, при втором будет доступен в `catch`. `Files.readString` доступен с JDK 11.

<a id="q13"></a>

## Q13. (!) Как `use()` закрывает `Closeable` и что происходит, если и блок, и `close()` выбросили исключение?

```text
Kotlin/JVM, JDK 17+. Ресурс R реализует java.io.Closeable:
его close() бросает IOException("close"). Сравните два независимых вызова:
R().use { throw IllegalStateException("read") }
R().use { 42 }
Что увидит внешний catch в каждом случае, включая suppressed?
```

```mermaid
flowchart LR
    A["Вызов 1"] --> B["Блок бросает read"] --> C["close бросает close"]
    D["Вызов 2"] --> E["Блок вычисляет 42"] --> F["close бросает close"]
```

Функция `use()` решает ту же задачу управления ресурсом, что Java `try-with-resources`. Это extension-функция на `Closeable` (для `AutoCloseable` есть соответствующая перегрузка; common API появилась в Kotlin 2.0), которая после выполнения блока вызывает `close()` для ненулевого ресурса, даже если блок завершился исключением. Успешность закрытия зависит от самого `close()`:

```kotlin
File("data.txt").bufferedReader().use { reader ->
    reader.lineSequence().forEach { println(it) }
}
// close() был вызван при выходе из блока

// use() возвращает результат блока
val content = File("data.txt").inputStream().use { it.readBytes() }

// Несколько ресурсов — вложенные use
File("input.txt").bufferedReader().use { reader ->
    File("output.txt").bufferedWriter().use { writer ->
        reader.lineSequence().forEach { writer.appendLine(it) }
    }
}
```

**Как работает под капотом:**

```mermaid
graph TD
    A["resource.use { block }"] --> B["try { block(resource) }"]
    B --> C{Исключение?}
    C -- Нет --> D["resource.close()"]
    C -- Да --> E["try { resource.close() }"]
    E --> F{close() бросил<br>исключение?}
    F -- Да --> G["addSuppressed()"]
    F -- Нет --> H["rethrow original"]
    G --> H
    D --> J{"close() завершился штатно?"}
    J -- Да --> I["return result"]
    J -- Нет --> K["throw close failure"]
```

Если и блок, и `close()` бросают исключения, ошибка блока остаётся основной, а ошибка закрытия добавляется к ней как `suppressed` — аналогично Java `try-with-resources`. Если блок завершился успешно, а закрытие упало, исключение `close()` выходит наружу как основное.

Для первого вызова внешний код получит `IllegalStateException("read")` с `IOException("close")` в `suppressed`. Для второго он получит `IOException("close")` и значение `42` не будет возвращено. См. [Closeable.use](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.io/use.html) и [AutoCloseable.use](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/use.html).

## Q14. Чем `use()` отличается от `try-with-resources` в Java?

```text
Kotlin/JVM и Java 17. Нужно открыть ресурсы reader, затем writer, и сохранить число
скопированных строк. Оба ресурса реализуют Closeable. Предположите, что копирование
успешно. Как записываются два ресурса и результат в каждом языке? Каков порядок закрытия?
```

Обе формы вызывают `close()` для успешно открытых ненулевых ресурсов и учитывают вторичные исключения при закрытии. В Java это языковая конструкция, в Kotlin это extension-функция. Отсюда два практических различия: `use()` возвращает значение (его можно присвоить), но несколько ресурсов приходится вкладывать друг в друга, а не перечислять через `;`.

| Критерий | `Kotlin use()` | Java `try-with-resources` |
|---|---|---|
| Синтаксис | Extension-функция | Языковая конструкция |
| Несколько ресурсов | Вложенные `use` | Через `;` в одном блоке |
| Возвращает значение | Да | Нет (statement) |
| `Suppressed exceptions` | Поддерживает | Поддерживает |
| Область видимости | Параметр доступен в лямбде | Переменная из заголовка доступна в try; с Java 9 можно указать уже объявленную effectively final переменную |

```kotlin
// Kotlin — use() как выражение
val lines = File("data.txt").bufferedReader().use { it.readLines() }

// Java — try-with-resources
// List<String> lines;
// try (var reader = new BufferedReader(new FileReader("data.txt"))) {
//     lines = reader.lines().toList();
// }
```

Недостаток `use()`: для нескольких ресурсов приходится вкладывать вызовы, что менее элегантно, чем Java-вариант с перечислением ресурсов через `;`. Оба варианта принимают самописные `Closeable` на JVM. Вложение `reader.use { writer.use { ... } }` открывает ресурсы по очереди и закрывает их в обратном порядке, как Java `try (Reader reader = ...; Writer writer = ...)`, если writer создаётся внутри блока reader. Если открытие writer завершится ошибкой, будет вызван `reader.close()`. При сбое закрытия ошибка открытия останется основной, а сбой закрытия добавится как `suppressed`. В Kotlin присвойте значение всего выражения, в Java присвойте результат счётчику внутри блока. См. [JLS §14.20.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.20.3).

<a id="q15"></a>

## Q15. (!) Как сбой дочернего `launch` распространяется при обычном родительском `Job`?

```text
Обычный родительский Job. Его два прямых ребёнка запущены через launch и уже стартовали.
Первый выбрасывает IOException. Второй ждёт через awaitCancellation() внутри try/finally.
Родитель снаружи не отменяли. Что произойдёт с обоими детьми и родительским Job?
```

```mermaid
flowchart TD
    P["Обычный родительский Job"] --> A["launch A: IOException"]
    P --> B["launch B: ожидание в try/finally"]
```

Исключения в корутинах распространяются **вверх по иерархии `Job`**: необработанный сбой дочерней корутины с причиной, отличной от `CancellationException` **отменяет родительскую `Job`**, что каскадно отменяет всех остальных детей (siblings). При обычном родителе сбой инициирует отмену всей группы. В примере второй ребёнок покидает ожидание и выполняет `finally`. Родитель завершится после завершения детей. Уже выполненный внешний эффект сам по себе не откатывается.

```mermaid
graph TD
    P["Parent Job"] --> C1["Child 1<br>throw Exception"]
    P --> C2["Child 2<br>cancelled"]
    P --> C3["Child 3<br>cancelled"]
    C1 -- "exception ↑" --> P
    P -- "cancel ↓" --> C2
    P -- "cancel ↓" --> C3
    style C1 fill:#f96,stroke:#333
    style C2 fill:#ff9,stroke:#333
    style C3 fill:#ff9,stroke:#333
```

**Три стратегии обработки:**

1. **`try-catch` внутри корутины** — перехват в месте возникновения
2. `CoroutineExceptionHandler` получает необработанный сбой, когда его некому передать.
3. **`SupervisorJob`** — изоляция: падение одного ребёнка не отменяет остальных

```kotlin
import java.io.IOException
import kotlinx.coroutines.*

fun main(): Unit = runBlocking {
    val parent = Job()
    val handler = CoroutineExceptionHandler { _, cause ->
        println("reported: ${cause.message}")
    }
    val scope = CoroutineScope(coroutineContext + parent + handler)
    val ready = CompletableDeferred<Unit>()

    scope.launch {
        ready.await()
        throw IOException("disk")
    }
    scope.launch {
        try {
            ready.complete(Unit)
            awaitCancellation()
        } finally {
            println("cleanup")
        }
    }

    parent.join()
    println("parent cancelled: ${parent.isCancelled}")
}
```

`ready` разрешает сбой A только после входа B в `try`. После сбоя будет выполнен `cleanup`, а после `parent.join()` программа напечатает `parent cancelled: true`. Отдельный обработчик зарегистрирует `disk`. [Распространение исключений корутин](https://kotlinlang.org/docs/exception-handling.html).

> Подробнее — [Корутины в Kotlin](kotlin-coroutines-interview.md).

<a id="q16"></a>

## Q16. (!) Когда `CoroutineExceptionHandler` получает необработанный сбой `launch`?

```text
kotlinx.coroutines 1.10.2. Сравните независимые необработанные IOException:
1. Корневой launch с CoroutineExceptionHandler.
2. Обычный дочерний launch со своим handler внутри runBlocking без catch снаружи.
3. Прямой launch в scope с SupervisorJob и handler в контексте.
4. async в том же супервизорном scope.
На каком уровне сбой наблюдается в каждом случае?
```

Элемент контекста `CoroutineExceptionHandler` получает необработанный сбой корутины, когда для него нет обычного пути распространения к родителю. Это бывает у корневого `launch` и у прямого дочернего `launch` под `SupervisorJob` или в `supervisorScope`. Обычный дочерний `launch` передаёт сбой родителю; обработчик не служит локальным `catch` для каждого уровня.

```kotlin
val handler = CoroutineExceptionHandler { context, exception ->
    logger.error("Unhandled exception in ${context[CoroutineName]}", exception)
    metrics.incrementErrorCount()
}

val scope = CoroutineScope(SupervisorJob() + handler)

scope.launch { // handler получит исключение
    throw RuntimeException("oops")
}

scope.launch { // эта корутина продолжит работу (SupervisorJob)
    delay(100)
    println("OK")
}
```

**Когда `CoroutineExceptionHandler` не заменяет локальную обработку:**
- в `async` ошибка хранится в `Deferred` и доступна через `await()`;
- дочерний `launch` под обычным `Job` отменяет родителя, а не обрабатывает сбой на месте;
- `runBlocking` пробрасывает собственный сбой вызывающему коду.

В первом случае сработает заданный handler. Во втором дочерний handler не используется для этого сбоя, а `runBlocking` выбросит его своему вызывающему. В третьем сработает handler супервизорного scope, унаследованный прямым ребёнком. В четвёртом причина хранится в `Deferred` и доступна через `await()`. Handler вызывается после завершения соответствующей корутины и её детей и не может её восстановить. См. [обработку исключений](https://kotlinlang.org/docs/exception-handling.html).

<a id="q17"></a>

## Q17. (!) Чем `SupervisorJob` отличается от обычного `Job` при сбое прямого дочернего `launch`?

```text
Два одинаковых scope, различается только родитель: Job() либо SupervisorJob().
В каждом два прямых launch. Оба ребёнка стартовали, первый бросает IOException,
второй ждёт сигнала. Внешней отмены и взаимных зависимостей между детьми нет.
Сравните состояние родителей и возможность завершить второго ребёнка.
```

```mermaid
flowchart TD
    J["Область 1: Job"] --> A["launch A: IOException"]
    J --> B["launch B: ожидание сигнала"]
    S["Область 2: SupervisorJob"] --> C["launch A: IOException"]
    S --> D["launch B: ожидание сигнала"]
```

Обычный `Job` при сбое ребёнка отменяет и родителя, и соседние задачи. `SupervisorJob` сохраняет активность родителя и позволяет соседям завершиться. Первый ребёнок в обоих примерах завершится со сбоем.

| Критерий | `Job` | `SupervisorJob` |
|---|---|---|
| Падение ребёнка | Отменяет родителя и всех siblings | Отменяет только упавшего ребёнка |
| Стратегия | Отмена группы при сбое | Изоляция: независимые задачи |
| Применение | Связанные операции | Независимые операции |

```mermaid
graph TD
    subgraph "Job (обычный)"
    P1["Parent Job"] --> A1["Child 1 💥"]
    P1 --> A2["Child 2 ❌"]
    P1 --> A3["Child 3 ❌"]
    end

    subgraph "SupervisorJob"
    P2["Supervisor"] --> B1["Child 1 💥"]
    P2 --> B2["Child 2 ✅"]
    P2 --> B3["Child 3 ✅"]
    end
```

```kotlin
// Независимые задачи — SupervisorJob
val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

scope.launch { fetchUserProfile(userId) }   // падение здесь
scope.launch { fetchNotifications(userId) } // НЕ отменится
scope.launch { fetchRecommendations() }     // НЕ отменится
```

**Типичная ошибка:** установить `SupervisorJob` как parent, но запустить корутины через `coroutineScope { }` — внутри `coroutineScope` создаётся обычный `Job`, и `SupervisorJob` из scope не действует. Для supervisor-поведения нужен `supervisorScope { }`.

Супервизор защищает от распространения сбоя вверх только на границе с прямым ребёнком. Отмена самого супервизора по-прежнему отменяет всех его детей. Изоляция не обеспечивает откат завершённых действий. Необработанному сбою `launch` всё ещё нужен путь диагностики, например handler из Q16.

<a id="q18"></a>

## Q18. Почему `CancellationException` нельзя превращать в обычный результат в широком `catch` внутри корутины?

```text
Родитель явно отменяет дочерний launch, пока тот ждёт awaitCancellation().
Внутри ребёнка: try { awaitCancellation() } catch (e: Exception) { 0 }
После catch идут обычный вызов saveFallback() и отменяемая delay(1).
Какие действия ещё возможны и что произойдёт с состоянием Job?
```

**`CancellationException`** — часть механизма **кооперативной отмены** корутин, а не ошибка бизнес-логики. Если широкий `catch` превратит её в запасное значение, строки после перехвата могут продолжить работу, хотя `Job` уже отменена. Это может задержать остановку и нарушить очистку ресурсов. Следующая отменяемая приостановка обычно снова бросит `CancellationException`, но она не отменяет уже выполненную лишнюю работу.

```kotlin
// ❌ ПЛОХО — глотает CancellationException
try {
    longRunningOperation()
} catch (e: Exception) {
    logger.error("Error", e) // CancellationException тоже перехватится
}

// ✅ ПРАВИЛЬНО — пробрасываем CancellationException
try {
    longRunningOperation()
} catch (e: CancellationException) {
    throw e  // обязательно пробросить!
} catch (e: Exception) {
    logger.error("Error", e)
}

// Если широкий catch необходим, перед продолжением можно вызвать ensureActive()
// Отменяемые точки приостановки тоже проверяют состояние Job
```

`CoroutineExceptionHandler` **не вызывается** для `CancellationException` — это не ошибка, а нормальный сигнал отмены.

В сценарии `saveFallback()` может выполниться, а `delay(1)` снова сигнализирует отмену. `Job` остаётся отменённой даже при обычном выходе из её блока после перехвата. `ensureActive()` проверяет состояние текущей `Job`. Если `CancellationException` была брошена вручную либо пришла от отдельного отменённого `Deferred` при ещё активной текущей `Job`, эта проверка её не воспроизведёт. См. [отмену и таймауты](https://kotlinlang.org/docs/cancellation-and-timeouts.html).

<a id="q19"></a>

## Q19. Как локально обработать сбой `async` через `await` и что происходит с обычным родителем до ожидания?

```text
Два независимых запуска с kotlinx.coroutines 1.10.2: coroutineScope и supervisorScope.
В каждом async уже стартовал, бросил IOException, а его Deferred уже завершился
до первой попытки await(). Соседний launch ждёт отменяемого сигнала.
Каких последствий удастся избежать за счёт catch (e: IOException) вокруг await()?
```

`async` сохраняет исключение в `Deferred`, а `await()` бросает его вызывающему. При обычном родительском `Job` сбой дочерней корутины одновременно отменяет родителя и соседей, даже если `await()` ещё не вызван. Поэтому один `try-catch` вокруг ожидания не изолирует ошибку. Для локальной обработки используйте `supervisorScope` и перехватывайте исключение у `await()`:

```kotlin
supervisorScope {
    val deferred: Deferred<User> = async { riskyOperation() }
    try {
        val user = deferred.await()
        show(user)
    } catch (e: ExpectedFailure) {
        handle(e)
    }
}
```

`CancellationException` не превращайте в обычный запасной результат: отмену нужно передать дальше. Если нужен `SupervisorJob` вместо локального `supervisorScope`, его задают в контексте родительского scope, а не рассчитывают, что перехват вокруг `await()` изменит уже случившуюся отмену.

В обычном `coroutineScope` даже локальный перехват того же `IOException` у `await()` не возвращает отменённый scope в активное состояние. Сам вызов `coroutineScope` выбросит исходный сбой снаружи. В `supervisorScope` перехват ожидаемого `IOException` внутри блока позволяет соседу завершиться штатно.

В `kotlinx.coroutines` 1.10.2, если код дошёл до вызова `await()` у уже завершившегося с ошибкой `Deferred`, быстрый путь `awaitInternal` выбрасывает сохранённый `IOException` без приостановки. Это возможно даже при уже начавшейся отмене обычной области. Предшествующая отменяемая операция может прервать код до вызова `await()`. Если `Deferred` ещё не завершился и вызов приостановился, отмена ожидающей корутины тоже может завершить ожидание. [Контракт Deferred.await](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/-deferred/await.html) · [JobSupport.awaitInternal в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/JobSupport.kt#L1320).

<a id="q20"></a>

## Q20. Какие ошибки перехватывает оператор `catch` в Kotlin Flow?

```text
Два отдельных сбора одного Flow, k = 1 и k = 2:
flowOf(k).map { if (it == 1) throw IOException("map") else it }
    .catch { emit(-1) }
    .collect { if (it == 2) throw IOException("collect") else println(it) }
Что напечатается и какое исключение увидит внешний код?
```

В `Flow` исключения обрабатываются оператором **`catch`**, который перехватывает ошибки **upstream**-части (эмиттеров и промежуточных операторов выше по цепочке):

```kotlin
flow {
    emit(fetchData())       // upstream — перехватывается catch
    emit(fetchMoreData())
}
.map { transform(it) }     // upstream — перехватывается catch
.catch { e ->
    emit(fallbackValue)     // можно эмитировать fallback
    // или: logger.error("Error", e)
}
.collect { value ->         // downstream — НЕ перехватывается catch
    process(value)
}
```

**`catch` НЕ ловит исключения из `collect`** (downstream). Чтобы одна точка видела и ошибку обработки, перенесите её в `onEach` и добавьте следом отдельный `catch`. Последующий `collect { ... }` всё равно останется downstream:

```kotlin
flow { emit(riskyOperation()) }
    .catch { emit(default) }
    .onEach { process(it) }  // перенесли логику из collect
    .catch { logger.error("Process failed", it) }  // теперь catch ловит
    .collect()
```

Для повторных попыток используют **`retry`** / **`retryWhen`**:

```kotlin
fetchDataFlow()
    .retryWhen { cause, attempt ->
        cause is IOException && attempt < 3
    }
    .catch { e -> if (e is IOException) emit(emptyList()) else throw e }
    .collect { updateUI(it) }
```

При `k = 1` печатается `-1`. При `k = 2` обработчик Flow бездействует и наружу уйдёт `IOException("collect")`. `catch` прозрачен для исключения, которым отменяется текущий сбор, и не повторяет upstream сам. Исключение из собственного блока `catch` тоже уходит дальше. См. [реализацию Flow 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Errors.kt).

<a id="q21"></a>

## Q21. Что происходит при сбое прямого ребёнка внутри `supervisorScope`?

```text
В supervisorScope прямой launch бросает IOException и имеет handler.
Другой прямой launch уже стартовал и должен закончить запись. Блок scope сам
завершается нормально. Сравните с отдельным запуском, где IOException бросает
сам блок supervisorScope, пока второй ребёнок ждёт. Когда вернётся вызов?
```

Функция `supervisorScope` приостанавливает вызывающую корутину и создаёт дочернюю область со своей Job и супервизорной семантикой. Сбой одного прямого `launch` сам по себе не отменяет остальных детей.

```kotlin
suspend fun loadDashboard(): Dashboard {
    return supervisorScope {
        val profile = async { fetchProfile() }
        val orders = async { fetchOrders() }
        val recs = async { fetchRecommendations() }

        Dashboard(
            profile = profile.await(),
            orders = try { orders.await() } catch (e: java.io.IOException) { emptyList() },
            recommendations = try { recs.await() } catch (e: java.io.IOException) { emptyList() }
        )
    }
}
```

Сбой прямого `launch` с обычным исключением наблюдает его handler. Второй ребёнок может завершить запись, и вызов дождётся его. Если исключение выбрасывает сам блок области, область отменяет своих детей, ждёт их завершения и выбрасывает причину вызывающему. Так же может завершиться пример с `profile.await()`: для этой ошибки блок не задаёт fallback.

**Важно:** `supervisorScope` сама по себе **дожидается** завершения всех детей перед возвратом (как и `coroutineScope`).

См. [контракт supervisorScope](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/supervisor-scope.html).

## Q22. (!) Когда вместо исключений лучше использовать `sealed class` результаты?

```text
API перевода должно различать чек, нехватку средств с величиной дефицита
и превышение дневного лимита. Это штатные исходы. При добавлении нового исхода
компилятор должен указать места, где вызывающий код ещё не обработал его.
Как выразить контракт?
```

```mermaid
flowchart LR
    A["Запрос перевода"] --> S["Сервис"]
    S --> B["Чек"]
    S --> C["Нехватка средств"]
    S --> D["Дневной лимит"]
```

`sealed class` предпочтительнее исключений, когда ошибка **ожидаема** и является частью бизнес-потока. В исчерпывающем `when` без общего `else` компилятор проверяет покрытие веток. При добавлении нового исхода при перекомпиляции нужно обработать его, если он ещё не покрыт существующей веткой:

```kotlin
sealed class TransferResult {
    data class Success(val txId: String) : TransferResult()
    data class InsufficientFunds(val deficit: BigDecimal) : TransferResult()
    data class AccountBlocked(val reason: String) : TransferResult()
    data class DailyLimitExceeded(val limit: BigDecimal) : TransferResult()
}

fun transfer(from: Account, to: Account, amount: BigDecimal): TransferResult {
    if (!from.isActive) return TransferResult.AccountBlocked("Account inactive")
    if (from.balance < amount) return TransferResult.InsufficientFunds(amount - from.balance)
    // ...
    return TransferResult.Success(txId)
}

// Обработка — компилятор гарантирует полноту
when (val result = transfer(from, to, amount)) {
    is TransferResult.Success -> showReceipt(result.txId)
    is TransferResult.InsufficientFunds -> showError("Не хватает ${result.deficit}")
    is TransferResult.AccountBlocked -> showError("Счёт заблокирован: ${result.reason}")
    is TransferResult.DailyLimitExceeded -> showError("Превышен лимит: ${result.limit}")
}
```

```mermaid
graph TD
    A[Ошибка] --> B{Ожидаема?}
    B -- Да --> C["sealed class<br>Валидация, бизнес-правила,<br>Result/Either"]
    B -- Нет --> D["Exception<br>Баги, сбои инфраструктуры,<br>нарушение инвариантов"]
    C --> E["when — exhaustive check"]
    D --> F["try-catch на границе"]
```

<a id="q23"></a>

## Q23. Как представить одну ошибку сразу в двух группах закрытой типизированной иерархии?

```text
Kotlin 1.5+. Общий тип DomainError закрыт. UpstreamInvalidData одновременно относится
к ValidationError и InfrastructureError; оба типа должны подходить для параметров API.
Все типы объявляются в одном пакете и модуле. Как связать их и сохранить проверку when?
```

Если один вид ошибки должен принадлежать двум группам, группы удобно объявить как `sealed interface`. Класс конкретной ошибки может реализовать оба интерфейса; два класса наследовать нельзя. Общий `sealed interface` сохраняет закрытое семейство для исчерпывающего `when`.

```kotlin
// Общий тип результата для модуля
sealed interface DomainError {
    val message: String
}

// Группы ошибок
sealed interface ValidationError : DomainError
sealed interface InfrastructureError : DomainError

// Конкретные ошибки
data class InvalidEmail(val email: String) : ValidationError {
    override val message = "Invalid email: $email"
}

data class FieldRequired(val field: String) : ValidationError {
    override val message = "Field required: $field"
}

data class ServiceUnavailable(val service: String) : InfrastructureError {
    override val message = "Service unavailable: $service"
}

// Одна ошибка относится к обеим группам
data class UpstreamInvalidData(val source: String) : ValidationError, InfrastructureError {
    override val message = "Invalid data from $source"
}

// Собственный generic-результат: у kotlin.Result тип ошибки
// фиксирован как Throwable, поэтому определяем свой
sealed interface Result<out T, out E> {
    data class Ok<T>(val value: T) : Result<T, Nothing>
    data class Err<E>(val error: E) : Result<Nothing, E>
}

typealias DomainResult<T> = Result<T, DomainError>

// sealed interface вместо sealed class — позволяет множественное наследование
```

**Принципы:**
- используйте `sealed interface` (не `sealed class`) — позволяет реализовывать несколько интерфейсов
- не делайте более 2-3 уровней вложенности
- добавляйте machine-readable поля (коды, идентификаторы), а не только текст

`sealed interface` стабилен с Kotlin 1.5. Прямые наследники находятся в том же модуле и пакете и имеют квалифицированные имена. В `when` по `DomainError` ветки `is ValidationError` и `is InfrastructureError` вместе покрывают закрытую иерархию. Объект, реализующий обе группы, попадёт в первую подходящую ветку. См. [sealed-классы и интерфейсы](https://kotlinlang.org/docs/sealed-classes.html).

## Q24. (!) Что такое `Either` в Arrow и чем он лучше исключений?

```text
Arrow 2.2.0. Поиск пользователя должен вернуть User либо передать вызывающему ровно
один из двух типов отказа: NotFound(id) и AccessDenied(id).
Ошибку чтения из БД рассматривают отдельно. Следующий шаг loadPermissions
принимает User и возвращает Either<UserError, Permissions>.
Как выразить контракт поиска и соединить его со следующим шагом?
```

**`Either<E, A>`** из библиотеки **Arrow** — тип с двумя вариантами:
- `Either.Left(error)` — ошибка типа `E`
- `Either.Right(value)` — успешное значение типа `A`

В отличие от брошенного исключения, ожидаемая ошибка **явно присутствует в системе типов** и возвращается как `Left`. Вызывающий код может разобрать её как значение; цепочка `flatMap` при `Left` дальше не выполняется:

```kotlin
import arrow.core.Either
import arrow.core.flatMap
import arrow.core.left
import arrow.core.right

sealed interface UserError {
    data class NotFound(val id: Long) : UserError
    data class AccessDenied(val id: Long) : UserError
}

fun findUser(id: Long): Either<UserError, User> {
    if (!mayReadUser(id)) return UserError.AccessDenied(id).left()
    val user = repository.findById(id)
        ?: return UserError.NotFound(id).left()
    return user.right()
}

fun showLookup(id: Long) {
    when (val result = findUser(id)) {
        is Either.Left -> handleError(result.value)
        is Either.Right -> showUser(result.value)
    }
}

// map извлекает поле, не вводя новую ветку ошибки.
val email: Either<UserError, String> = findUser(42).map { it.email }

fun permissionsFor(
    id: Long,
    loadPermissions: (User) -> Either<UserError, Permissions>
): Either<UserError, Permissions> = findUser(id).flatMap(loadPermissions)
```

**Преимущества `Either` перед `Result`:**
- тип ошибки **параметризован** (`E`), а не фиксирован как `Throwable`
- композиция через `flatMap` / `bind`
- интеграция с `Raise` DSL для последовательной записи шагов

В сценарии подойдёт `Either<UserError, User>` с двумя вариантами `UserError`. `flatMap` выполнит следующий зависимый шаг только на `Right(User)`. Брошенная в шаге ошибка БД не упакуется в `Left` сама. [Типизированные ошибки Arrow](https://arrow-kt.io/learn/typed-errors/working-with-typed-errors/) · [flatMap в Arrow 2.2.0](https://github.com/arrow-kt/arrow/blob/2.2.0/arrow-libs/core/arrow-core/src/commonMain/kotlin/arrow/core/Either.kt#L1322).

## Q25. Что такое `Raise` DSL в Arrow?

```text
Arrow 2.2.0. Right(null) из lookup означает, что адрес свободен.

fun register(
    email: String,
    lookup: (String) -> Either<UserError, User?>,
    save: (User) -> User
): Either<UserError, User> = either {
    ensure('@' in email) { UserError.InvalidEmail }
    val existing = lookup(email).bind()
    ensure(existing == null) { UserError.AlreadyExists }
    save(User(email))
}

Что произойдёт при невалидном email, Left из lookup и Right(null)?
```

**`Raise<E>`** — DSL из Arrow, который позволяет писать код с `Either`-семантикой в **императивном стиле**, без цепочек `flatMap`:

```kotlin
import arrow.core.Either
import arrow.core.raise.Raise
import arrow.core.raise.either
import arrow.core.raise.ensure

data class User(val email: String)

sealed interface UserError {
    data object InvalidEmail : UserError
    data object AlreadyExists : UserError
    data object DirectoryUnavailable : UserError
}

fun Raise<UserError>.validateAndSave(
    email: String,
    lookup: (String) -> Either<UserError, User?>,
    save: (User) -> User
): User {
    ensure('@' in email) { UserError.InvalidEmail }
    val existing = lookup(email).bind()
    ensure(existing == null) { UserError.AlreadyExists }
    return save(User(email))
}

fun register(
    email: String,
    lookup: (String) -> Either<UserError, User?>,
    save: (User) -> User
): Either<UserError, User> = either { validateAndSave(email, lookup, save) }
```

`ensure` поднимает типизированный отказ в текущий `Raise`. Внешний `either` превращает его в `Left`. При невалидном email lookup не вызывается, при `Left` не выполняется запись, а `Right(null)` позволяет перейти к записи.
**`bind()`** — извлекает значение из `Either.Right` или «прерывает» выполнение с `Left`.

Это решает проблему «пирамиды `flatMap`» и делает функциональный код таким же читаемым, как императивный.

См. [переход от Either к Raise](https://arrow-kt.io/learn/typed-errors/from-either-to-raise/).

<a id="q26"></a>

## Q26. Можно ли вызывать `bind()` внутри `suspend`-функции вместе с `withContext`?

```text
Arrow 2.2.0 и kotlinx.coroutines 1.10.2. suspend fun load(): Either<ApiError, String>.
В suspend-функции код выполняет either { withContext(Dispatchers.IO) { load().bind() } }.
Сравните Left(ApiError.Unavailable), выброшенную IOException и отмену вызывающей Job.
```

В Arrow 2.2.0 `either` является inline-функцией с лямбдой `Raise<E>.() -> A`. Вызов внутри `suspend`-функции позволяет этой inline-лямбде вызывать suspend API. Блок `withContext` сам является suspend-лямбдой, а `bind()` доступен через окружающий `Raise`. Поэтому оба механизма можно использовать вместе, пока выполнение остаётся в пределах этого `either`.

```kotlin
suspend fun Raise<ApiError>.fetchAndProcess(): ProcessedData {
    val raw = withContext(Dispatchers.IO) {
        loadFromApi().bind() // loadFromApi: suspend () -> Either<ApiError, String>
    }
    val parsed = parseResponse(raw).bind()
    return process(parsed)
}

// В корутине
scope.launch {
    either { fetchAndProcess() }
        .onLeft { error -> showError(error) }
        .onRight { data -> updateUI(data) }
}
```

`bind()` поднимает `Left` в текущем контексте `Raise`; внешняя `either { }` возвращает его как значение. Обычное исключение из `suspend`-вызова не становится типизированной ошибкой автоматически: его обрабатывают отдельно и не превращают отмену корутины в доменный результат.

Возврат `Left(ApiError.Unavailable)` из `load` даст такой же `Left` у всего `either`. `IOException` выйдет наружу как исключение. Отмена вызывающей `Job` продолжит распространяться; широкий перехват вокруг `bind()` способен также перехватить внутренний сигнал `Raise`. См. [inline-функции Kotlin](https://kotlinlang.org/docs/inline-functions.html) и [типизированные ошибки Arrow](https://arrow-kt.io/learn/typed-errors/working-with-typed-errors/).

<a id="q27-как-проектировать-иерархию-пользовательских-исключений"></a>

## Q27. Как спроектировать неглубокую иерархию непроверяемых доменных исключений для Kotlin/JVM?

```text
Библиотека Kotlin/JVM вызывается из Kotlin и Java. Ей нужны три доменных исключения:
невалидное поле, отсутствующая сущность, исчерпание лимита с retryAfterMs.
Java-клиент должен уметь поймать общий доменный тип без обязательного catch или throws.
Как устроить типы и сохранить диагностические данные?
```

Пользовательские исключения группируют по домену с 1-2 уровнями наследования:

```kotlin
// Базовый тип для всех доменных исключений
abstract class DomainException(
    message: String,
    val code: String,       // machine-readable код
    val context: Map<String, Any> = emptyMap(),
    cause: Throwable? = null
) : RuntimeException(message, cause)

// Конкретные исключения
class ValidationException(
    message: String,
    val field: String,
    cause: Throwable? = null
) : DomainException(message, "VALIDATION_ERROR", mapOf("field" to field), cause)

class EntityNotFoundException(
    val entityType: String,
    val entityId: Any
) : DomainException(
    "$entityType with id $entityId not found",
    "NOT_FOUND",
    mapOf("entityType" to entityType, "entityId" to entityId)
)

class RateLimitExceededException(
    val retryAfterMs: Long
) : DomainException(
    "Rate limit exceeded, retry after ${retryAfterMs}ms",
    "RATE_LIMIT",
    mapOf("retryAfterMs" to retryAfterMs)
)
```

**Принципы:**
- не делайте глубокую иерархию (>2 уровня) без реальной необходимости
- добавляйте machine-readable поля (`code`, контекст), а не только текст
- для привычной непроверяемой семантики JVM наследуйте от `RuntimeException`; один лишь предок `Exception` в Kotlin-функции не добавляет `throws` в её байткод — Java-контракт задают отдельно через `@Throws`, если он нужен
- для `sealed`-подхода (без исключений) см. Q23

## Q28. (!) Какие практики обработки ошибок рекомендуются в `Kotlin`?

```text
HTTP-обработчик переводит деньги. Недостаток средств ожидаем, сбой БД должен быть
диагностируем, отмена запроса не должна превращаться в успех, открытый ресурс
принадлежит обработчику. Как организовать исходы и место принятия решения?
```

```mermaid
flowchart LR
    A["HTTP-запрос"] --> B["Обработчик перевода"]
    B --> C["Доменное правило"]
    B --> D["Ресурс и БД"]
```

Главный принцип — **разделять ожидаемые отказы и неожиданные сбои**: первые передавать как значения (`Result`/`sealed`/`Either`), вторые не маскировать запасным результатом, а пробрасывать до подходящей границы обработки. Ниже схема выбора и восемь практик.

```mermaid
graph TD
    A["Ошибка"] --> B{Тип ошибки}
    B -- "Ожидаемая<br>(валидация, not found)" --> C["Значение:<br>Result / sealed / Either"]
    B -- "Неожиданная<br>(сбой, баг)" --> D["Проброс до<br>границы обработки"]
    C --> E["when — exhaustive"]
    D --> F["CoroutineExceptionHandler /<br>@ExceptionHandler"]
```

**Основные рекомендации:**

1. **Ожидаемые ошибки — как значения:** `null`, `Result`, `sealed class`, `Arrow Either` — ошибка видна в типе
2. **Неожиданные сбои — исключения:** не подменяйте баг или сбой инфраструктуры успешным значением; дайте подходящей границе определить реакцию
3. **Fail-fast валидация:** `require` для аргументов, `check` для состояния, `error` для невозможных веток
4. **Восстанавливайтесь осознанно.** Если обработчик не может восстановить операцию или корректно выразить отказ, передайте сбой дальше с причиной.
5. **Корутины:** `CoroutineExceptionHandler` + `SupervisorJob` для независимых задач; если поймали `CancellationException`, сразу пробросьте её дальше
6. **Ресурсы.** Закрывайте принадлежащий вам `Closeable` через `use()`. Если жизненным циклом управляет вызывающая сторона, оставьте закрытие ей.
7. **Java-интероп:** `@Throws` там, где Java-вызывающему нужен объявленный контракт `throws`
8. **Одно место логирования:** логируйте исключение один раз на границе, где принимается решение

## Q29. Как правильно логировать и пробрасывать исключения?

```text
Репозиторий бросает IOException("disk"). Сервис переводит её в конкретный подтип DomainException,
HTTP-граница отвечает 500; только она отвечает за диагностическую запись.
Как сделать причину доступной из ошибки и получить одну запись с requestId?
```

**Правило:** логировать один раз на границе, где принимается решение о реакции (HTTP-ответ, `retry`, `fail-fast`).

```kotlin
// ❌ ПЛОХО — логирование на каждом уровне
fun serviceA() {
    try { repository.save(entity) }
    catch (e: Exception) {
        logger.error("Error in serviceA", e)  // 1-й раз
        throw e
    }
}
fun controller() {
    try { serviceA() }
    catch (e: Exception) {
        logger.error("Error in controller", e) // 2-й раз — дубль
        throw ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR)
    }
}
```

При переводе ошибки сервис передаёт исходное исключение в `cause` конкретного подкласса из иерархии Q27. HTTP-граница делает одну запись и формирует ответ.

```kotlin
import java.io.IOException

class SaveFailedException(cause: IOException) : DomainException(
    message = "Save failed",
    code = "SAVE_FAILED",
    cause = cause
)

fun save() {
    try {
        repository.save(entity)
    } catch (e: IOException) {
        throw SaveFailedException(e)
    }
}

fun handleSave(requestId: String): Int = try {
    save()
    204
} catch (e: SaveFailedException) {
    logger.error("Save failed [requestId=$requestId]", e)
    500
}
```

При сбое `e.cause` указывает на тот же объект `IOException("disk")`. Если сохранение прошло успешно, граница отвечает 204 и ошибка в журнале не появляется.

Добавляйте **контекст** (например, `requestId`), исключая чувствительные данные.

<a id="q30"></a>

## Q30. Какая пара действий показывает анти-паттерны обработки ошибок?

```text
Рассмотрите два вызова. В первом save() бросает IOException, а вызывающий код
пишет «сохранено» после пустого catch. Во втором штатный промах кеша означает
переход к БД, но API кеша бросает для каждого промаха однотипное исключение.
Какие проблемы есть у этих двух решений?
```

Полезно искать две группы проблем: **информация об ошибке теряется** (пустой `catch`, потеря `cause`, общие сообщения) или **исключение используют как штатную ветку результата**. Широкий перехват добавляет отдельный риск для отмены корутины. Примеры:

| Анти-паттерн | Проблема | Решение |
|---|---|---|
| Пустой `catch` | Ошибка теряется, код может сообщить об успехе после отказа | Пробросить исключение или вернуть явный отказ. Статус успеха выдавать только после подтверждённой записи |
| `catch (e: Exception)` без разбора | Включает `CancellationException` и много несвязанных с операцией ошибок | Ловить конкретные типы |
| Перехват `CancellationException` | Ломает кооперативную отмену | `throw e` для `CancellationException` |
| Исключения как control flow | Скрывает штатный исход в контракте и может увеличить стоимость частого промаха | `sealed class` / `Result` / `Either` |
| Логирование на каждом уровне | Дублирование, шум в логах | Один раз на границе |
| Потеря `cause` при пробросе | Теряется доступ к исходному исключению и его стеку | `throw MyException(msg, cause)` |
| Слишком общие сообщения | Невозможно диагностировать | Добавлять контекст: ID, параметры |
| `throw Exception("...")` | Трудно отличить доменный сбой от других Exception | Использовать конкретные типы |

```kotlin
// ❌ Топ-1 анти-паттерн: пустой catch
try { riskyOperation() } catch (e: Exception) { /* TODO */ }

// ❌ Исключение для штатного отсутствия записи
fun findUser(id: Long): User {
    throw UserNotFoundException(id) // лучше вернуть null или sealed
}

// ✅ Правильный подход
fun findUser(id: Long): User? = repository.findById(id)
// или
fun findUser(id: Long): Either<UserError, User> = ...
```

<a id="q31"></a>

## Q31. Где перехватить обычное исключение из блока `withContext`?

```text
Kotlin/JVM 2.4.10, kotlinx.coroutines 1.10.2.
suspend fun load(): Unit = withContext(Dispatchers.IO) {
    throw java.io.IOException("disk")
}
Используется обычный Job, вызывающая корутина активна и внешней отмены нет.
Где вызывающий код может обработать IOException, если в самом блоке нет catch?
```

`withContext` доставляет сбой блока на границу вызова. В заданном сценарии вызывающий код может перехватить `IOException` вокруг `load()`.

```kotlin
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

suspend fun load(): Unit = withContext(Dispatchers.IO) {
    throw IOException("disk")
}

fun main(): Unit = runBlocking {
    try {
        load()
    } catch (e: IOException) {
        println(e.message)
    }
}
```

Пример печатает `disk`. Явный `Unit` задаёт тип публичной сигнатуры. В исходной записи без аннотации компилятор 2.4.10 выводил `Nothing` для выражения с `withContext` и требовал указать возвращаемый тип явно. [Спецификация объявления функций](https://kotlinlang.org/spec/declarations.html#function-declaration) · [withContext в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/Builders.common.kt#L140).

```kotlin
// withContext пробрасывает исключение — try/catch снаружи
suspend fun loadUser(id: Long): User? {
    return try {
        withContext(Dispatchers.IO) {
            repository.findById(id) ?: throw NotFoundException("User $id")
        }
    } catch (e: NotFoundException) {
        null  // возвращаем null вместо исключения
    }
}

// Преобразуем только ожидаемый отказ
suspend fun loadUserSafe(id: Long): Result<User> = try {
    Result.success(withContext(Dispatchers.IO) {
        repository.findById(id) ?: throw NotFoundException("User $id")
    })
} catch (e: NotFoundException) {
    Result.failure(e)
}
```

`runCatching` ловит также `CancellationException`: если результат затем превращают в fallback, отмену можно скрыть. Для корутинного кода явно пробрасывайте отмену дальше.

**Паттерн: разделение IO-исключений и бизнес-ошибок:**

```kotlin
sealed class UserResult {
    data class Success(val user: User) : UserResult()
    data class NotFound(val id: Long) : UserResult()
    data class DatabaseError(val cause: Throwable) : UserResult()
}

suspend fun findUser(id: Long): UserResult {
    return try {
        val user = withContext(Dispatchers.IO) { repository.findById(id) }
        if (user != null) UserResult.Success(user)
        else UserResult.NotFound(id)
    } catch (e: CancellationException) {
        throw e  // ВАЖНО: всегда пробрасываем CancellationException!
    } catch (e: java.sql.SQLException) {
        UserResult.DatabaseError(e)
    }
}
```

**Главное правило**: если `CancellationException` попала в общий `catch`, сразу пробрасывайте её дальше — это сигнал отмены корутины:

```kotlin
// ❌ Плохо — ломает кооперативную отмену
try { withContext(IO) { riskyOp() } } catch (e: Exception) { /* глотает CancellationException */ }

// ✅ Хорошо
try {
    withContext(IO) { riskyOp() }
} catch (e: CancellationException) {
    throw e  // пробрасываем
} catch (e: Exception) {
    handleError(e)
}
```

Внешний `try { load() } catch (e: IOException) { ... }` увидит причину сразу при завершении вызова. При смене dispatcher есть отдельный сценарий: если исходный контекст отменён к моменту доставки успешного результата, `withContext` может отбросить значение и выбросить `CancellationException`. См. [контракт withContext](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/with-context.html).

<a id="q32"></a>

## Q32. Чем `kotlin.Result` отличается от `Either` Arrow по типу ошибки?

```text
Два контракта для parseAge("200"): Result<Int> и Either<ParseError, Int>.
ParseError.OutOfRange хранит недопустимое число и не наследует Throwable.
Какой статический тип ошибки получит вызывающий код в каждом API?
```

У `kotlin.Result<T>` из стандартной библиотеки тип сбоя всегда `Throwable`. `Either<E, T>` из Arrow позволяет указать в параметре `E` доменный тип ошибки.

| | `kotlin.Result<T>` | `Arrow Either<E, T>` |
|---|---|---|
| Зависимость | Стандартная библиотека | `io.arrow-kt:arrow-core` |
| Тип ошибки | Только `Throwable` | Любой тип `E` |
| Операторы | `map`, `mapCatching`, `recover`, `fold` | `map`, `flatMap`, `mapLeft`, `fold`, `getOrElse`, ... |
| Статический тип ошибки | `Throwable` | Параметр `E` |
| Интеграция | Нативно в Kotlin | Через библиотеку Arrow |
| Raise DSL | Нет | `either { }` с `bind()` |

```kotlin
import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure

// Стандартная библиотека
fun parseAgeResult(input: String): Result<Int> = runCatching {
    val n = input.toInt()
    require(n in 0..150) { "Age outside 0..150: $n" }
    n
}

parseAgeResult("25")
    .map { it * 2 }
    .getOrElse { 0 }

// Arrow Either — хорошо для явных типизированных ошибок
sealed class ParseError {
    object NotANumber : ParseError()
    data class OutOfRange(val value: Int) : ParseError()
}

fun parseAgeEither(input: String): Either<ParseError, Int> = either {
    val n = input.toIntOrNull() ?: raise(ParseError.NotANumber)
    ensure(n in 0..150) { ParseError.OutOfRange(n) }
    n
}

parseAgeEither("200")
    .mapLeft { err -> "Error: $err" }
    .fold({ msg -> println(msg) }, { age -> println("Age: $age") })
```

**Правило выбора:**
- `Result<T>` — когда ошибка всегда `Throwable`, нужна простота, без зависимостей
- `Either<E, T>` — когда нужна типизированная иерархия ошибок, цепочки `flatMap`, или проект уже использует Arrow

Если оба API должны отвергать `200`, установите одинаковый диапазон в реализациях, например `0..150`. В случае `Result` вызов `exceptionOrNull()` вернёт `Throwable?`, а в случае `Left` у `Either` значение имеет тип `ParseError`. В примере `parseAgeResult("200")` несёт `IllegalArgumentException`, а `parseAgeEither("200")` возвращает `Left(OutOfRange(200))`.

## Q33. Как использовать `kotlin.Result` как функциональную альтернативу `try-catch`?

```text
fun parse(s: String): Int = runCatching { s.toInt() }
    .map { it * 2 }
    .recover { 0 }
    .getOrThrow()
Сравните parse("21") и parse("bad"). Что произойдёт в отдельном опыте,
где преобразование внутри map само бросает IllegalStateException?
```

**`kotlin.Result<T>`** — встроенный тип-обёртка (value class), который хранит либо успешный результат типа `T`, либо исключение. Позволяет работать с ошибками как со значениями, не прерывая поток выполнения.

```kotlin
// Создание Result
val success: Result<Int> = Result.success(42)
val failure: Result<Int> = Result.failure(IllegalArgumentException("bad input"))

// runCatching — обернуть блок в Result
val result: Result<Int> = runCatching { "123".toInt() }

// Трансформации — цепочка без try-catch
val doubled = runCatching { "123".toInt() }
    .map { it * 2 }           // применяется только при успехе
    .recover { 0 }             // значение по умолчанию при ошибке
    .getOrThrow()              // извлечь или бросить

// Полный API
result.isSuccess
result.isFailure
result.getOrNull()                          // T? — null при ошибке
result.exceptionOrNull()                    // Throwable? — null при успехе
result.getOrElse { ex -> -1 }              // значение или fallback
result.getOrDefault(0)                      // значение или константа
result.onSuccess { value -> log(value) }   // side-effect при успехе
result.onFailure { ex -> log(ex) }         // side-effect при ошибке
result.mapCatching { transform(it) }       // map с перехватом исключений
result.recoverCatching { ex -> fallback() } // recover с перехватом
```

**Применение в сервисном слое:**

```kotlin
suspend fun fetchUser(id: Long): Result<User> = try {
    val user = userRepository.findById(id) ?: throw UserNotFoundException(id)
    Result.success(user)
} catch (e: UserNotFoundException) {
    Result.failure(e)
}

// Вызывающий код — без try-catch
val userName = fetchUser(userId)
    .map { it.name }
    .recover { "Unknown" }
    .getOrDefault("Unknown")
```

**Историческая деталь:** до Kotlin 1.5 компилятор запрещал `Result` как тип возврата обычных функций. Начиная с Kotlin 1.5 ограничение снято — `Result` можно свободно использовать в сигнатурах public-функций, свойств и параметров (подробности и причины старого запрета — в Q7).

Для `"21"` результат равен `42`, для `"bad"` результат равен `0`. Обычный `map` пробрасывает исключение из преобразования, поэтому последующий `recover` не вызовется. Если сбой преобразования должен стать failure, используйте `mapCatching` и обрабатывайте только допустимые причины.

<a id="q34"></a>

## Q34. Почему `runCatching` в suspend-коде может скрыть отмену корутины?

```text
kotlinx.coroutines 1.10.2. Дочерний launch выполняет
val n = runCatching { awaitCancellation() }.getOrElse { 0 }
publish(n)
Родитель отменяет ребёнка во время ожидания. publish синхронная и не проверяет Job.
Что может увидеть получатель и изменилась ли отмена Job?
```

`runCatching` перехватывает **все** `Throwable`, включая `Error` и `CancellationException`. Если после этого превратить failure в запасное успешное значение, отмена будет скрыта от локального кода. Для suspend-операций проверяйте тип ошибки и пробрасывайте `CancellationException`; неожиданные `Error` тоже не стоит молча заменять fallback.

**Антипаттерны:**

```kotlin
// ПЛОХО: runCatching глотает CancellationException в корутинах
suspend fun dangerousOp(): Result<Data> = runCatching {
    delay(1000)  // если корутина отменена, CancellationException будет поглощён!
    fetchData()
}

// ПЛОХО: игнорирование типа исключения
val result = runCatching { riskyOperation() }
    .recover { 0 }  // recover от OutOfMemoryError тоже!

// Внешний Result не проверяет внутренние
fun process() = runCatching {
    runCatching { step1() }  // внутренний Result не пробрасывается
    runCatching { step2() }  // итог может иметь вид Success(Failure(...))
}
```

**Рекомендации:**

```kotlin
// Запасное значение только для ожидаемого сбоя чтения
suspend fun loadCount(fetch: suspend () -> Int): Int =
    runCatching { fetch() }.getOrElse { cause ->
        if (cause is java.io.IOException) 0 else throw cause
    }

// ХОРОШО: фильтрация типов ошибок
val result = runCatching { parse(input) }
    .recover { ex ->
        when (ex) {
            is NumberFormatException -> 0
            is IllegalArgumentException -> -1
            else -> throw ex  // пробросить неожиданные ошибки
        }
    }

// На сетевой границе преобразуем только согласованный тип сбоя.
suspend fun getUser(id: Long): Result<User> = try {
    Result.success(httpClient.get("/users/$id").body<User>())
} catch (e: java.io.IOException) {
    Result.failure(e)
}
```

**Когда `runCatching` уместен:**
- Вызов внешнего IO (сеть, файлы, БД) — граница системы
- Парсинг данных от пользователя
- Вызов Java-кода с checked exceptions

**Когда лучше явный `try-catch`:**
- Нужна обработка конкретных типов исключений с разной логикой
- В корутинах, где важно не потерять `CancellationException`
- Когда нужен `finally` для освобождения ресурсов

В видимом примере `publish(0)` может выполниться уже после запроса отмены, пока в блоке нет новой отменяемой операции. Состояние `Job` остаётся отменённым. В исправленном примере `0` относится только к ожидаемой ошибке чтения. При отмене или `Error` функция пробрасывает исходное исключение, поэтому последующий синхронный `publish` не вызывается. Ту же границу можно выразить узким `catch (e: IOException)`. [Контракт runCatching](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/run-catching.html).

## Q35. Как `Nothing` используется в функциях, всегда бросающих исключение?

```text
fun missing(id: Long): Nothing = throw NoSuchElementException("$id")
fun label(id: Long, name: String?): Int {
    val found = name ?: missing(id)
    return found.length
}
Каков тип found и в каком случае выполняется строка с length?
```

**`Nothing`** — тип без единого значения. Компилятор знает, что функция с возвратом `Nothing` никогда не возвращает нормально — она либо бросает исключение, либо уходит в бесконечный цикл.

```kotlin
// Своя функция-бросатель
fun notFound(id: Long): Nothing =
    throw ResourceNotFoundException("Entity $id not found")

fun failValidation(field: String, message: String): Nothing =
    throw ValidationException("[$field] $message")
```

**Практическое применение — умный cast и exhaustive when:**

```kotlin
fun getUser(id: Long): User = userRepo.findById(id) ?: notFound(id)

// Полнота зависит от покрытия вариантов Status.
enum class Status { ACTIVE, INACTIVE }

fun processStatus(status: Status): String = when (status) {
    Status.ACTIVE -> "Active"
    Status.INACTIVE -> "Inactive"
}
```

В примере `found` имеет тип `String`. Добавление `BANNED` потребует новой ветки в `processStatus` при перекомпиляции. Если добавить `else -> error(...)`, эта общая ветка уже покроет `BANNED`, и компилятор не потребует отдельного случая.

Тип `Nothing?` имеет единственное значение `null`.

```kotlin
val x: Nothing? = null
// Nothing? используется как нижняя граница типов:
val list: List<Nothing> = emptyList()  // подходит для List<Any>
```

**В sealed-иерархиях:**

```kotlin
sealed class Result<out T>
data class Success<T>(val value: T) : Result<T>()
data class Failure(val error: Throwable) : Result<Nothing>()
// Failure — Result<Nothing> совместим с Result<String>, Result<Int> и т.д.
```

Стандартные функции `error(message)` и `TODO(reason)` тоже объявляют `Nothing`. Первая выбрасывает `IllegalStateException`, вторая `NotImplementedError`.

## Q36. Иерархия `Error` vs `Exception` в JVM — что доступно в Kotlin?

```text
Kotlin/JVM. Два независимых вызова: один бросает IOException, другой AssertionError.
Вызывающий Kotlin ставит catch (e: Exception) вокруг каждого вызова.
Какие исходы он перехватит и что меняется в требованиях компилятора по сравнению с Java?
```

`Kotlin` на JVM использует ту же иерархию `Throwable`, что и `Java`: `Error` обычно обозначает тяжёлые сбои, `Exception` — ошибки, которые приложение может обрабатывать. Kotlin-компилятор не требует ловить Java checked exceptions; для Java-кода это различие сохраняется, а объявление `throws` в скомпилированной сигнатуре Kotlin-функции задают через `@Throws`.

**JVM-иерархия:**

```text
Throwable
├── Error
│   ├── VirtualMachineError
│   │   ├── OutOfMemoryError
│   │   └── StackOverflowError
│   └── AssertionError
└── Exception
    ├── RuntimeException
    │   ├── IllegalArgumentException
    │   └── IllegalStateException
    │       └── CancellationException
    └── IOException
        └── FileNotFoundException
```

**Kotlin-специфика:**
- Все исключения — unchecked, но иерархия JVM сохраняется
- `kotlin.Exception` = `java.lang.Exception`
- `kotlin.Error` = `java.lang.Error`
- `CancellationException` — особая роль в корутинах (не перехватывается `CoroutineExceptionHandler`)

```kotlin
// Kotlin-specific exceptions
class MyException(message: String, cause: Throwable? = null)
    : RuntimeException(message, cause)

// Error — обычно не перехватывают
try {
    recursiveCall()
} catch (e: StackOverflowError) {
    // Можно поймать, но восстановление почти невозможно
    logger.error("Stack overflow", e)
    throw e  // Лучше пробросить
}

// Этот обработчик рассчитан на Exception. Error продолжает распространяться.
try {
    dangerousOp()
} catch (e: Exception) {  // Только Exception, не Throwable!
    handleError(e)
}
```

**В Kotlin catch-блоки могут использоваться как выражение:**

```kotlin
val value = try {
    riskyParse(input)
} catch (e: NumberFormatException) {
    0
} catch (e: IllegalArgumentException) {
    -1
}
// value: Int
```

Из двух вызовов `catch (Exception)` перехватит только `IOException`. `AssertionError` относится к другой ветви. Для Java `IOException` по-прежнему проверяемый, а потомки `Error` и `RuntimeException` непроверяемые. Kotlin не вводит соответствующее требование к вызывающему. См. [JLS §11.1.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html#jls-11.1.1) и [CancellationException в JDK](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CancellationException.html).

## Q37. Как `@Throws` работает с inline-функциями?

```text
Kotlin/JVM. Публичная inline-функция без reified:
@Throws(java.io.IOException::class)
inline fun <T> read(block: () -> T): T {
    if (System.getProperty("file") == null) throw java.io.IOException("missing")
    return block()
}
Сравните вызов из Kotlin и из Java. Нужен ли catch или throws при компиляции?
```

`@Throws` добавляет `throws`-клаузу в метаданные сгенерированного JVM-метода. У публичной inline-функции без `reified` этот метод доступен для вызова из Java.

```kotlin
// @Throws на обычной функции
@Throws(IOException::class)
fun readFile(path: String): String = File(path).readText()
// В Java: String readFile(String path) throws IOException

// @Throws на inline-функции
@Throws(IOException::class)
inline fun <T> withFile(path: String, block: (String) -> T): T {
    val content = File(path).readText()  // IOException может вылететь
    return block(content)
}
```

**Что происходит при инлайнинге:**
- **Kotlin-вызовы.** Тело inline-функции встраивается в место вызова, и `throws`-клауза не играет никакой роли: в Kotlin все исключения unchecked, они просто распространяются из встроенного кода, как из любого другого.
- **Java-вызовы.** Java-компилятор вызывает сгенерированный метод публичной inline-функции без `reified`. Он читает объявление `throws` и требует обработать или объявить `IOException`. Это правило компиляции исходников, независимо от оптимизаций JIT.

**Лямбды inline-функций и исключения:**
- `throw` из лямбда-параметра работает свободно — одинаково для inline-, `noinline`- и `crossinline`-лямбд; никаких особых ограничений `@Throws` здесь не добавляет.
- `crossinline` запрещает только **non-local return** из лямбды (её исполняют из другого контекста, например из `Runnable`); на выброс исключений модификатор не влияет.

```kotlin
inline fun execute(crossinline block: () -> Unit) {
    Runnable { block() }.run()
}

execute {
    // return  // нельзя: crossinline запрещает non-local return
    throw IllegalStateException("а throw — можно")
}
```

**Практика с Java-интеропом:**

```kotlin
import java.time.LocalDate
import java.time.format.DateTimeParseException
import java.text.ParseException

@Throws(ParseException::class)
fun parseDate(input: String): LocalDate = try {
    LocalDate.parse(input)
} catch (e: DateTimeParseException) {
    throw ParseException("Invalid ISO date", e.errorIndex).apply { initCause(e) }
}
```

`@Throws` само по себе не преобразует выброшенное исключение. В примере перевод `DateTimeParseException` в объявленный `ParseException` и передача причины сделаны явно. Для вызова из Kotlin `catch` остаётся необязательным. Правила для `reified` отличаются. См. [inline-функции Kotlin](https://kotlinlang.org/docs/inline-functions.html).

<a id="q38"></a>

## Q38. Как сбой дочерней корутины распространяется в `coroutineScope` с обычным `Job`?

```text
В активной корутине вызван coroutineScope внутри внешнего try/catch.
Первый дочерний launch ждёт сигнал, что второй вошёл в try, затем бросает IOException.
Второй ждёт отмены и записывает "cleanup" в finally. Внешний catch пишет "caught".
Какие записи появятся и в каком порядке?
```

Обычный `coroutineScope` ждёт завершения детей. Если дочерний `launch` завершается с `IOException`, область инициирует отмену соседей и только после их завершения выбрасывает причину наружу. Во вводной сначала появится `cleanup`, затем `caught`. Сам внешний вызов можно обработать и продолжить в активной вызывающей корутине.

```kotlin
import java.io.IOException
import kotlinx.coroutines.*

fun main(): Unit = runBlocking {
    val ready = CompletableDeferred<Unit>()
    try {
        coroutineScope {
            launch {
                ready.await()
                throw IOException("child failed")
            }
            launch {
                try {
                    ready.complete(Unit)
                    awaitCancellation()
                } finally {
                    println("cleanup")
                }
            }
        }
    } catch (e: IOException) {
        println("caught")
    }
}
```

Обычная отмена отдельного ребёнка через `CancellationException` сама по себе не является сбоем области. Сбой `async` под обычным родителем также начинает отмену до `await()` (Q19). В `supervisorScope` прямые дети изолированы по причине сбоя, но область всё равно ждёт их завершения (Q21).

См. [контракт coroutineScope](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/coroutine-scope.html).

<a id="q39"></a>

## Q39. Чем различаются `bind` и `zipOrAccumulate` при обработке ошибок Arrow?

```text
Arrow 2.2.0. Независимые проверки имени "", email "bad" и возраста 15 дают
соответственно NameBlank, EmailInvalid и Underage. Сравните последовательные
вызовы validateX(...).bind() в either и объединение независимых проверок
через zipOrAccumulate без пользовательской функции слияния ошибок.
```

**`Either<E, A>`** — тип, представляющий либо ошибку (`Left<E>`), либо успех (`Right<A>`). Ключевое отличие от `Result` — тип ошибки `E` явно задан, это может быть любой sealed class, не только `Throwable`.

```kotlin
// Объявление типизированных ошибок
sealed class UserError {
    data class NotFound(val id: Long) : UserError()
    data class InvalidEmail(val email: String) : UserError()
    object Unauthorized : UserError()
}

// Функция возвращает Either
suspend fun findUser(id: Long): Either<UserError, User> =
    userRepo.findById(id)?.right() ?: UserError.NotFound(id).left()

// Цепочка операций через flatMap/bind
suspend fun processUser(id: Long): Either<UserError, String> = either {
    val user = findUser(id).bind()           // bind() извлекает Right или short-circuits
    val validated = validateEmail(user.email).bind()
    user.name
}
```

**Аккумулирование ВСЕХ ошибок: `Either.zipOrAccumulate`.** Раньше для этого использовали `Validated`/`ValidatedNel`, но этот тип объявлен deprecated в Arrow 1.2 и удалён в Arrow 2.0. Современный API копит ошибки прямо на `Either`. См. [миграцию Arrow](https://arrow-kt.io/learn/quickstart/migration/).

```kotlin
import arrow.core.Either
import arrow.core.NonEmptyList
import arrow.core.left
import arrow.core.right

data class RegistrationForm(val name: String, val email: String, val age: Int)

fun validateName(name: String): Either<String, String> =
    if (name.isNotBlank()) name.right()
    else "Name must not be blank".left()

fun validateEmail(email: String): Either<String, String> =
    if (email.contains("@")) email.right()
    else "Invalid email format".left()

fun validateAge(age: Int): Either<String, Int> =
    if (age >= 18) age.right()
    else "Must be 18+".left()

fun validateForm(form: RegistrationForm): Either<NonEmptyList<String>, RegistrationForm> =
    Either.zipOrAccumulate(
        validateName(form.name),
        validateEmail(form.email),
        validateAge(form.age)
    ) { name, email, age -> RegistrationForm(name, email, age) }

// Возвращает все ошибки сразу, а не только первую
validateForm(RegistrationForm("", "bad", 15))
// Left(NonEmptyList("Name must not be blank", "Invalid email format", "Must be 18+"))
```

Тот же приём доступен внутри `Raise` DSL (см. Q25): функция `zipOrAccumulate` из `arrow.core.raise` принимает блоки-валидаторы и копит поднятые ошибки в `NonEmptyList`, а для коллекций есть `mapOrAccumulate`. Это и есть современный ответ на вопрос «чем аккумулировать ошибки» — связка `Either`/`Raise` вместо удалённого `Validated`.

**Fail-fast vs аккумулирование:**
- `either { ... bind() ... }` — fail-fast: первая ошибка прерывает цепочку
- `zipOrAccumulate` — accumulating: независимые проверки выполняются все, ошибки собираются в `NonEmptyList`

Для форм и валидации входных данных — `zipOrAccumulate`. Для бизнес-логики с зависимыми шагами — fail-fast через `bind()`.

В последовательной цепочке результатом будет первый `Left(NameBlank)`, если первой запускается проверка имени. В показанной перегрузке для `Either` результат объединения имеет тип `Either<NonEmptyList<E>, A>` и содержит все три отказа. Аргументы `Either.zipOrAccumulate` вычисляются перед вызовом. Для варианта `Raise.zipOrAccumulate` передают независимые блоки. Непредусмотренное исключение не превращается в накопленную доменную ошибку. См. [валидацию Arrow](https://arrow-kt.io/learn/typed-errors/validation/).

<a id="q40"></a>

## Q40. Что делают `SupervisorJob` и `CoroutineExceptionHandler` при сбое прямого дочернего `launch`?

```text
kotlinx.coroutines 1.10.2. Контекст сервиса: SupervisorJob + CoroutineExceptionHandler.
Два прямых launch уже стартовали. Первый бросает IOException, второй ждёт сигнала,
затем должен записать результат. Внешней отмены нет. Какую роль выполняет каждый
элемент контекста и сможет ли второй ребёнок завершить работу?
```

`SupervisorJob` определяет распространение сбоя. Он остаётся активным, и второй ребёнок при получении сигнала сможет записать результат. `CoroutineExceptionHandler` получает необработанный сбой первого `launch`, например для журнала. Этот обработчик не возвращает выполнение в упавшую корутину и не обеспечивает изоляцию сам по себе.

```kotlin
// CoroutineExceptionHandler — срабатывает для launch в root scope
val handler = CoroutineExceptionHandler { context, exception ->
    logger.error("Unhandled exception in ${context[CoroutineName]}", exception)
    // Здесь можно: логировать, отправлять метрику, уведомлять
}

// SupervisorJob: ошибка дочерней не отменяет сестёр
val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO + handler)

scope.launch(CoroutineName("order-processor")) {
    throw RuntimeException("Order processing failed")
    // handler поймает это исключение
}

scope.launch(CoroutineName("payment-processor")) {
    // Продолжит работу несмотря на сбой order-processor
    processPayments()
}
```

**Важные правила взаимодействия:**

```kotlin
// Handler НЕ срабатывает для async (ошибка хранится в Deferred)
val deferred = scope.async { throw RuntimeException("async error") }
// handler не вызван — исключение придёт при deferred.await()

// coroutineScope сам пробрасывает причину. Если внешний launch её не ловит,
scope.launch {
    coroutineScope {
        launch { throw RuntimeException("inner error") }
        // Сбой выйдет из coroutineScope во внешний launch.
        // outer launch → handler
    }
}

// В supervisorScope прямой launch может использовать унаследованный handler.
scope.launch {
    supervisorScope {
        launch { throw RuntimeException("will be caught by handler") }
        launch { doWork() }  // продолжит работу
    }
}
```

**Типичная конфигурация для Android/Spring:**

```kotlin
// Spring-сервис с управляемым scope
@Service
class AsyncTaskService(
    private val taskRepo: TaskRepository
) : CoroutineScope {
    private val exceptionHandler = CoroutineExceptionHandler { _, ex ->
        log.error("Async task failed", ex)
        // Handler не приостанавливается. Запись статуса задачи требует отдельной логики.
    }

    override val coroutineContext =
        SupervisorJob() + Dispatchers.IO + exceptionHandler

    fun submitTask(task: Task) {
        launch(CoroutineName("task-${task.id}")) {
            taskRepo.save(task.copy(status = Status.PROCESSING))
            processTask(task)
            taskRepo.save(task.copy(status = Status.DONE))
        }
        // Ошибки обрабатывает handler, другие задачи продолжают работать
    }

    @PreDestroy
    fun shutdown() = coroutineContext[Job]!!.cancel()
}
```

В примере сервиса отмена scope в `shutdown()` посылает сигнал всем задачам. Если остановка требует дождаться завершения очистки, нужен отдельный управляемый протокол ожидания. Если приложение обязано сохранить статус `FAILED`, фиксируйте его с учётом отмены и сбоев хранилища в жизненном цикле задачи, а не только в журнале handler.

## See also

- [Основы Kotlin](kotlin-interview.md) — базовые конструкции языка, включая try как выражение
- [Корутины в Kotlin](kotlin-coroutines-interview.md) — CoroutineExceptionHandler, SupervisorJob, CancellationException
- [Kotlin/Java интероп](kotlin-interop-java-interview.md) — аннотация @Throws и checked exceptions на границе языков
- [Коллекции в Kotlin](kotlin-collections-interview.md) — безопасная работа с коллекциями, mapNotNull, filterNotNull
- [DSL в Kotlin](kotlin-dsl-interview.md) — обработка ошибок в DSL-блоках
- [Сериализация в Kotlin](kotlin-serialization-interview.md) — обработка ошибок при десериализации
- [Java Core](../java/java-core-interview.md) — checked vs unchecked exceptions в Java
- [Java Concurrency](../java/java-concurrency-interview.md) — обработка исключений в потоках

- [Kotlin Coroutines](kotlin-coroutines-interview.md)
- [DSL в Kotlin](kotlin-dsl-interview.md)
- [интероп Kotlin и Java](kotlin-interop-java-interview.md)
- [Kotlin](kotlin-interview.md)
- [сериализация в Kotlin](kotlin-serialization-interview.md)
