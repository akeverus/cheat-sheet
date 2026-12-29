---
title: "Вопросы на собеседовании: Sealed-классы Kotlin"
description: "Kotlin Sealed Classes и Sealed Interfaces: ограниченные иерархии типов, exhaustive when, Algebraic Data Types, сравнение с enum и Java sealed classes"
tags:
  - interview
  - kotlin
  - kotlin-sealed-classes-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Kotlin Sealed Classes"
  - "Kotlin Sealed собеседование"
  - "Sealed Classes вопросы"
prerequisites:
  - "[[kotlin-sealed-classes]]"
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: Sealed-классы Kotlin

`sealed class` и `sealed interface` ограничивают набор прямых подтипов. Это помогает моделировать алгебраические типы данных (ADT) и проверять полноту `when`. Основная версия примеров: Kotlin/JVM 2.4.10.

Дата последнего обновления: 2026-12-13

## Полезные ссылки

### Официальная документация

- [Kotlin Sealed Classes](https://kotlinlang.org/docs/sealed-classes.html) — официальная документация
- [Baeldung: Kotlin Sealed Classes](https://www.baeldung.com/kotlin/sealed-classes) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое sealed class и какую проблему он решает?

```kotlin
// Kotlin/JVM 2.4.10. Все объявления находятся в одном файле.
sealed class LoadResult
class Data(val value: String) : LoadResult()
object Loading : LoadResult()

fun label(result: LoadResult) = when (result) {
    is Data -> result.value
    Loading -> "loading"
}
// Что изменится при замене sealed на abstract?
```

`sealed class` неявно абстрактен и ограничивает набор прямых подтипов. В карточке `label` компилируется с `sealed` и перестаёт компилироваться после замены на `abstract`: компилятор больше не может доказать, что двух веток достаточно. С `else` обе модели допустимы, но новый вариант может попасть в общую ветку.

```kotlin
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}
```

В `Result<T>` вариант `Success` хранит значение, `Error` хранит сообщение, а `Loading` представляет состояние без данных. При полной пересборке добавление новой непокрытой ветви даёт ошибку там, где компилятор требует исчерпывающий `when`. Граница для `when`-инструкций разобрана в Q3.

Прямые наследники объявляются в том же модуле и пакете и имеют полные имена. До Kotlin 1.5 действовало правило одного файла. Открытая прямая ветвь может иметь косвенных потомков в других модулях, если доступна. Проверка `is` по этой ветви покрывает и их. [Правила sealed-иерархий](https://kotlinlang.org/docs/sealed-classes.html)

## Q2. Чем sealed class отличается от enum?

```text
Kotlin/JVM 2.4.10. У заказа ровно три вида состояния.
Pending не содержит данных. Для Confirmed нужен момент подтверждения,
для Cancelled нужны причина и сумма возврата. В один момент в системе
могут существовать два Confirmed с разными датами.
Как сравнить модели enum и sealed для этого контракта?
```

Ключевое отличие: `enum` — это фиксированный набор **значений** одного и того же типа с одинаковой структурой, а `sealed class` — фиксированный набор **прямых наследников**, каждый со своей структурой и своим числом экземпляров.

| Критерий | enum class | sealed class |
|----------|------------|--------------|
| Количество экземпляров | Фиксированное (один на constant) | Зависит от подтипа: у подтипа-класса сколько угодно (`Confirmed`, `Cancelled`), у подтипа-`object` ровно один (`Pending`) |
| Данные | Общий для всех констант набор полей, видимый через тип enum (тело отдельной константы может добавить члены, но снаружи они не видны) | Разные поля для каждого подкласса |
| Иерархия | Плоская на уровне типа: константа с телом — анонимный подкласс, наружу не видимый | Произвольная (sealed может содержать вложенный sealed) |
| Наследование | Снаружи не наследуется, класс не наследует, интерфейсы реализовать может | Подтипы наследуют сам sealed-тип и лежат в том же пакете и модуле; база может наследовать класс. Закрыт набор прямых наследников — не-final (`open`) подтип расширяем дальше |
| Применение | Простые перечисления (статусы, типы) | Алгебраические типы данных (ADT) |

**Практический критерий выбора.** `enum` подходит для словаря статусов, если данные конкретного заказа хранятся отдельно. В примере `Confirmed` и `Cancelled` сами несут данные конкретного заказа, а два подтверждения бывают сделаны в разные моменты. Для такого контракта подтипы позволяют дать каждому состоянию свой конструктор и обойтись без nullable-полей для чужих вариантов.

```kotlin
import java.math.BigDecimal
import java.time.Instant

// Словарь статусов
enum class OrderStatus { PENDING, CONFIRMED, CANCELLED }

// Состояния с данными конкретного заказа
sealed class OrderState {
    data object Pending : OrderState()
    data class Confirmed(val confirmedAt: Instant) : OrderState()
    data class Cancelled(val reason: String, val refund: BigDecimal) : OrderState()
}
```

## Q3. Что такое exhaustive when и как его добиться?

```kotlin
// Kotlin/JVM 2.4.10. Проверяем компиляцию двух функций независимо.
sealed interface Shape
class Circle : Shape
sealed interface Polygon : Shape
class Square : Polygon
class Triangle : Polygon

fun label(shape: Shape?): String = when (shape) {
    is Circle -> "circle"
    is Polygon -> "polygon"
}

fun log(shape: Shape) {
    when (shape) {
        is Circle -> println("circle")
        is Polygon -> println("polygon")
    }
}
```

Исчерпывающий `when` покрывает все значения статического типа subject. В карточке `log` компилируется: `is Polygon` покрывает `Square` и `Triangle`. В `label` нужен ещё случай `null`. Вместо одной проверки `is Polygon` можно покрыть оба подтипа отдельно. Ветка `else` тоже делает `when` исчерпывающим, но позволяет новым вариантам попасть в общий исход. [Спецификация Kotlin](https://kotlinlang.org/spec/expressions.html#exhaustive-when-expressions)

Следующий пример вычисляет площадь. При добавлении `Rectangle` пересборка потребует пересмотреть `area`.

```kotlin
import kotlin.math.PI

sealed class Shape {
    data class Circle(val radius: Double) : Shape()
    data class Square(val side: Double) : Shape()
    data class Triangle(val base: Double, val height: Double) : Shape()
}

fun area(shape: Shape): Double = when (shape) {  // все подтипы перечислены → when полон
    is Shape.Circle -> PI * shape.radius * shape.radius
    is Shape.Square -> shape.side * shape.side
    is Shape.Triangle -> 0.5 * shape.base * shape.height
    // else НЕ нужен — компилятор знает, что всё покрыто
}

// Если добавить в тело Shape новый подкласс → ошибка компиляции
// data class Rectangle(val width: Double, val height: Double) : Shape()
// area больше не компилируется. kotlinc 2.x:
// 'when' expression must be exhaustive. Add the 'is Rectangle' branch or an 'else' branch.
```

Начиная с Kotlin 1.7 полнота обязательна для `when`-инструкций с subject типа sealed, enum или `Boolean`. В Kotlin 1.6 обычный режим выдавал предупреждение, а progressive mode считал это ошибкой. До 1.6 такая инструкция могла быть неполной без диагностики. Поэтому в старом коде встречаются `.also { }`, `.let { }` и свойство `.exhaustive`: они заставляли использовать `when` как выражение. Для `when`-выражения, результат которого нужен вызывающему коду, полнота требуется и на других типах, например на `String`.

[Граница изменения для when-statement в Kotlin 1.7](https://kotlinlang.org/docs/compatibility-guide-17.html#make-when-statements-with-enum-sealed-and-boolean-subjects-exhaustive-by-default)

## Q4. Чем sealed interface отличается от sealed class?

```kotlin
// Kotlin/JVM 2.4.10. Все объявления в одном пакете и модуле.
sealed interface IOError
sealed interface NetworkError
data class TimeoutError(val seconds: Int) : NetworkError, IOError

fun handle(error: Any): String = when (error) {
    is IOError -> "IO"
    is NetworkError -> "network"
    else -> "other"
}
fun main() = println(handle(TimeoutError(5)))
// Сравните с двумя sealed-базами, объявленными как class.
```

**Sealed interface** (Kotlin 1.5+) — интерфейс с закрытым набором прямых реализаций (компилятор знает непосредственных наследников; если сам наследник объявлен open, его ветка снаружи уже не закрыта): даёт ту же exhaustive-проверку в `when`, что и sealed class, но снимает ограничение одиночного наследования. Отличия от sealed class:

- **Множественная реализация.** Класс может реализовать несколько sealed-интерфейсов сразу — то есть один тип способен принадлежать нескольким закрытым иерархиям одновременно. С sealed class так нельзя: наследоваться можно только от одного класса.
- **Нет состояния.** Как у любого интерфейса, у sealed interface не может быть полей-конструктора и backing field: объявить общее свойство (`val code: Int`) он умеет, а хранить его — нет, хранение ложится на каждую реализацию. Нужны общие поля в базе — берите sealed class.

Карточка печатает `IO`: `TimeoutError` удовлетворяет обеим проверкам, и `when` выполняет первую подошедшую ветку. Оба sealed-интерфейса можно реализовать одновременно. Наследовать два класса Kotlin не разрешает. В расширенном примере с общей базой `AppError` специальная ветка для таймаута стоит первой.

```kotlin
sealed interface AppError
sealed interface IOError : AppError
sealed interface NetworkError : AppError

data class FileNotFound(val path: String) : IOError
data class TimeoutError(val seconds: Int) : NetworkError, IOError  // оба
data class ConnectionRefused(val host: String) : NetworkError
```

```kotlin
// Применение: пересекающийся тип разбирают ПЕРВЫМ
fun handle(error: AppError): String = when (error) {
    is TimeoutError -> "Timeout"          // входит и в IOError, и в NetworkError
    is IOError -> "IO problem"
    is NetworkError -> "Network problem"
    // exhaustive: у AppError ровно два прямых наследника — IOError и NetworkError, оба покрыты
}

// Так — не надо: TimeoutError уйдёт в первую подходящую ветку,
// и сетевой таймаут отчитается как "IO problem"
// when (error) { is IOError -> "IO problem"; is NetworkError -> "Network problem" }

fun handleIO(error: IOError): String = when (error) {
    is FileNotFound -> "Missing: ${error.path}"
    is TimeoutError -> "Timeout: ${error.seconds}s"
}
```

Интерфейс может содержать готовую реализацию метода или свойства с вычисляемым `get()`. Базовый класс нужен, если сама база должна владеть хранимым состоянием или инициализировать его конструктором.

## Q5. Как реализовать паттерн Result с sealed class?

```text
Kotlin/JVM 2.4.10. Репозиторий вернул User("Ada") или ошибку NotFound("u1").
Клиент хочет преобразовать успех в длину имени, а при NotFound передать
причину выше. Переданная в map функция увеличивает счётчик вызовов.
Как устроить результат, и что получит клиент в каждом случае?
```

В паттерне `Result` два варианта: `Success` хранит значение, `Failure` хранит типизированную ошибку. `map` запускает преобразование только для успеха. Для карточки это `Success(3)` и один вызов функции либо исходный `Failure(NotFound("u1"))` и ноль вызовов. `flatMap` продолжает операцией, которая сама возвращает результат. `onSuccess` и `onFailure` выполняют побочное действие и возвращают прежний результат.

Операции реализованы как extension-функции. `inline` позволяет встроить их тела и лямбды в место вызова. Выделения зависят и от тела операции, например `map` над успехом создаёт новый `Success`. Исключения из преобразования выходят наружу, если API отдельно их не перехватывает. Имя `Result` может перекрывать автоматически импортируемый `kotlin.Result`, который представляет отказ через `Throwable`.

Адаптер `fetchUser` переводит ожидаемое исключение источника в доменную ошибку `NotFound(id)`. Другие исключения продолжают распространяться. У клиента `map` работает с результатом уже после этой границы.

```kotlin
sealed class Result<out T, out E> {
    data class Success<out T>(val value: T) : Result<T, Nothing>()
    data class Failure<out E>(val error: E) : Result<Nothing, E>()
}

inline fun <T, E, R> Result<T, E>.map(transform: (T) -> R): Result<R, E> =
    when (this) {
        is Result.Success -> Result.Success(transform(value))
        is Result.Failure -> this
    }

inline fun <T, E, R> Result<T, E>.flatMap(
    transform: (T) -> Result<R, E>
): Result<R, E> = when (this) {
    is Result.Success -> transform(value)
    is Result.Failure -> this
}

inline fun <T, E> Result<T, E>.onSuccess(action: (T) -> Unit): Result<T, E> = apply {
    if (this is Result.Success) action(value)
}

inline fun <T, E> Result<T, E>.onFailure(action: (E) -> Unit): Result<T, E> = apply {
    if (this is Result.Failure) action(error)
}
```

```kotlin
data class User(val name: String)
data class NotFound(val id: String)
class NotFoundException : RuntimeException()

fun loadUser(id: String): User =
    if (id == "u1") throw NotFoundException()
    else User("Ada")

fun fetchUser(id: String): Result<User, NotFound> = try {
    Result.Success(loadUser(id))
} catch (_: NotFoundException) {
    Result.Failure(NotFound(id))
}

fun main() {
    for (id in listOf("u0", "u1")) {
        var calls = 0
        val result = fetchUser(id)
            .map { calls++; it.name.length }
            .onSuccess { println("Length: $it") }
            .onFailure { println("Missing: ${it.id}") }
        val message = when (result) {
            is Result.Success -> "ok"
            is Result.Failure -> "missing"
        }
        println("$message: calls=$calls")
    }
}
```

## Q6. Что такое ADT (Algebraic Data Types) и как sealed class их реализует?

```text
Kotlin/JVM 2.4.10. Обозначим дерево JSON одним типом JsonValue.
Каждый узел имеет одну форму: null, boolean, число, строка, массив или объект.
Члены объекта представлены записями: у каждой есть имя и значение.
Значения членов и элементы массива могут сами быть объектами или массивами.
Где в этой модели нужны выбор варианта, сочетание полей и рекурсия?
```

Алгебраические типы данных строятся из выбора варианта и сочетания полей. Для непересекающихся вариантов число значений складывается, а для независимых полей умножается. Например, у `Point(val x: Boolean, val y: Boolean)` четыре комбинации. У выбора из `Absent` и `Present(val value: Boolean)` три значения. Для модели суммы удобно делать конечные варианты непересекающимися. Сам модификатор `sealed` не запрещает классу реализовать два sealed-интерфейса, как в Q4.

В примере `JsonValue` задаёт выбор формы, `Member` объединяет ключ со значением, а `Arr` и `Obj` рекурсивно содержат узлы того же дерева. Модель ниже считает узлы. Для вывода JSON с экранированием ключей и строк используйте JSON-кодек.

```kotlin
sealed interface JsonValue {
    object Null : JsonValue
    data class Bool(val value: Boolean) : JsonValue
    data class Num(val value: Double) : JsonValue
    data class Str(val value: String) : JsonValue
    data class Arr(val items: List<JsonValue>) : JsonValue
    data class Obj(val members: List<Member>) : JsonValue
}

data class Member(val name: String, val value: JsonValue)

fun nodeCount(value: JsonValue): Int = when (value) {
    JsonValue.Null, is JsonValue.Bool, is JsonValue.Num, is JsonValue.Str -> 1
    is JsonValue.Arr -> 1 + value.items.sumOf(::nodeCount)
    is JsonValue.Obj -> 1 + value.members.sumOf { nodeCount(it.value) }
}

fun main() {
    val tree = JsonValue.Obj(listOf(
        Member("flags", JsonValue.Arr(listOf(JsonValue.Bool(true), JsonValue.Null)))
    ))
    println(nodeCount(tree))
}
```

**Контекст.** ADT — фундамент функционального программирования: на них держится моделирование данных в Haskell, Scala, Rust. Kotlin sealed classes — прямой аналог sum types из Scala и Haskell, поэтому те же приёмы (моделировать домен типами, а не флагами) переносятся в Kotlin почти один в один.

Пример печатает `4`. Объект, массив, boolean и null дают по одному узлу. Запись `Member` связывает имя поля с узлом значения и в этот подсчёт не входит. [Формы JSON в RFC 8259, §3](https://www.rfc-editor.org/rfc/rfc8259.html#section-3)

## Q7. Когда использовать sealed class vs interface?

```text
Kotlin/JVM 2.4.10. Два независимых требования к моделям.
Animal должен сам хранить name и age в базовом типе, а варианты передают
их в конструктор. User и Team имеют свою модель данных и должны входить
в два закрытых семейства Jsonable и Ranked. Как объявить базовые типы?
```

У `Animal` базовый класс владеет полями и принимает их в конструкторе. Для `Jsonable` и `Ranked` подходят sealed-интерфейсы: реализация может входить в оба семейства. Интерфейс может объявить свойство и вычисляемый getter. Хранилище для значения обеспечивает реализация.

```kotlin
import kotlinx.serialization.json.JsonPrimitive

// Общие хранимые поля Animal
sealed class Animal(val name: String, val age: Int) {
    abstract fun makeSound(): String
    fun description() = "$name is $age years old"
}

class Dog(name: String, age: Int) : Animal(name, age) {
    override fun makeSound() = "Woof"
}

// Sealed interface — когда общего состояния нет, а тип нужен сразу в нескольких ролях.
// Имена свои, доменные: стандартные java.io.Serializable и kotlin.Comparable здесь ни при чём
sealed interface Jsonable {
    fun toJson(): String
}

sealed interface Ranked {
    fun rank(): Int
}

// Класс может реализовать несколько sealed-интерфейсов
data class User(val name: String) : Jsonable, Ranked {
    override fun toJson() = "{\"name\":${JsonPrimitive(name)}}"
    override fun rank() = name.length
}

data class Team(val title: String) : Jsonable, Ranked {
    override fun toJson() = "{\"title\":${JsonPrimitive(title)}}"
    override fun rank() = title.length
}

// Ради чего sealed: набор реализаций закрыт (тот же модуль и пакет), when без else
fun label(item: Ranked): String = when (item) {
    is User -> "пользователь, ранг ${item.rank()}"
    is Team -> "команда, ранг ${item.rank()}"
}
```

Листинг использует `kotlinx.serialization-json 1.9.0` для экранирования строк через `JsonPrimitive`. Само наследование от `Animal` и реализация обеих ролей от этой библиотеки не зависят.

## Q8. Какие ограничения у прямых наследников sealed class в Kotlin 1.5+?

```text
Kotlin/JVM 2.4.10. Модуль domain, пакет example.domain:
в Base.kt объявлен public sealed class Base с конструктором по умолчанию.
В Child.kt того же пакета объявляют open class Child : Base().
Модуль app зависит от domain. Проверяйте каждое добавление независимо:
1. В app и example.domain объявить class Direct : Base().
2. В domain и example.other объявить class Direct : Base().
3. В app и example.other объявить class Indirect : Child().
4. В функции из domain и example.domain создать object : Base() {}.
Какие объявления допустимы?
```

`Child` допустим: отдельный файл в том же пакете и модуле разрешён начиная с Kotlin 1.5. Из четырёх добавлений в карточке компилируется только объявление `Indirect`. У него прямой родитель `Child`, который объявлен `open` и доступен. Для `when` по `Base` его покрывает ветка `is Child`. Два объявления `Direct` нарушают соответственно границу модуля и пакета. У анонимного класса нет полного имени. Именованный top-level или вложенный тип подходит при соблюдении остальных условий. [Kotlin 1.5](https://kotlinlang.org/docs/whatsnew15.html#package-wide-sealed-class-hierarchies)

Конструктор sealed-класса может быть `protected` (по умолчанию) или `private`. Даже в допустимом пакете и модуле для вызова `private` конструктора нужна соответствующая видимость. От sealed-класса можно унаследовать другой sealed-класс. Enum может реализовать sealed-интерфейс в тех же границах, а его базовый класс уже задан языком.

Для обычного sealed-типа в multiplatform-проекте есть также ограничение source set. Если база объявлена как `expect` и имеет `actual`, прямые подтипы могут быть в source set обеих деклараций и между ними в иерархической конфигурации. В общем коде `when` по `expect` sealed-типу требует `else`: platform-specific подтипы ещё неизвестны. [Мультиплатформенные ограничения](https://kotlinlang.org/docs/sealed-classes.html#inheritance-in-multiplatform-projects)

```kotlin
// domain, Base.kt
package example.domain

sealed class Base
```

```kotlin
// domain, Child.kt
package example.domain

open class Child : Base()
```

```kotlin
// app, Indirect.kt
package example.other

import example.domain.Child

class Indirect : Child()
```

```kotlin
// domain, Direct.kt. Отдельная попытка компиляции.
package example.other

import example.domain.Base

class Direct : Base()
```

## Q9. Как использовать sealed class в Kotlin DSL?

```kotlin
// Kotlin/JVM 2.4.10. Весь вызов validate возвращает единый результат.
// Нарушения правил корневого объекта и всех вложенных объектов
// накапливаются в этом результате.
// Сообщения создаются только для неуспешных проверок.
data class Address(val city: String)
data class User(val age: Int, val email: String, val address: Address)

val user = User(17, "ada@example.org", Address(""))
val result = validate(user) {
    require(target.age >= 18) { "Must be adult" }
    require(target.email.contains("@")) { "Invalid email" }
    validate(target.address) {
        require(target.city.isNotBlank()) { "City required" }
    }
}
// Какой тип результата даёт один контракт для успеха и списка ошибок?
```

Билдер возвращает типизированный результат `Validation`. Вариант `Valid` хранит значение, `Invalid` хранит список ошибок.

В примере связка из трёх частей: sealed-тип `Validation` как результат, класс-билдер `ValidationBuilder` с методами `require` (условие плюс ленивое сообщение `() -> String`) и `validate` (вложенный блок с receiver'ом-билдером) и входная функция `validate(target) { ... }`, которая запускает блок и вызывает `build()`. Каждый вложенный вызов создаёт билдер для своего объекта. Когда вложенный блок завершается, внешний билдер добавляет `nested.errors` в свой список. При нескольких уровнях ошибки так поднимаются до корневого результата.

```kotlin
sealed class Validation<out T> {
    data class Valid<T>(val value: T) : Validation<T>()
    data class Invalid(val errors: List<String>) : Validation<Nothing>()
}

// DSL для валидации
class ValidationBuilder<T>(val target: T) {
    private val errors = mutableListOf<String>()

    fun require(condition: Boolean, message: () -> String) {
        if (!condition) errors += message()
    }

    fun <V> validate(value: V, block: ValidationBuilder<V>.() -> Unit) {
        val nested = ValidationBuilder(value)
        nested.block()
        errors.addAll(nested.errors)
    }

    fun build(): Validation<T> = if (errors.isEmpty())
        Validation.Valid(target) else Validation.Invalid(errors.toList())
}

fun <T> validate(target: T, block: ValidationBuilder<T>.() -> Unit): Validation<T> =
    ValidationBuilder(target).apply(block).build()

data class Address(val city: String)
data class User(val age: Int, val email: String, val address: Address)

val user = User(17, "ada@example.org", Address(""))
val result = validate(user) {
    require(target.age >= 18) { "Must be adult" }
    require(target.email.contains("@")) { "Invalid email" }
    validate(target.address) {
        require(target.city.isNotBlank()) { "City required" }
    }
}
```

Результат карточки имеет тип `Validation<User>` и значение `Invalid([Must be adult, City required])`. Ковариантность позволяет вернуть `Validation<Nothing>` как `Validation<User>`. Сообщение про email не вычисляется. `toList()` отделяет список результата от последующих правок билдером.

## Q10. Как сериализовать sealed class с kotlinx.serialization?

```kotlin
// Kotlin/JVM 2.4.10 с плагином serialization, JSON 1.9.0, настройки Json.Default.
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
sealed class Event {
    @Serializable
    @SerialName("user_created")
    data class UserCreated(val userId: String, val name: String) : Event()
}

fun main() {
    val concrete = Event.UserCreated("u-1", "Alice")
    val event: Event = concrete
    println(Json.encodeToString(event))
    println(Json.encodeToString(concrete))
}
// Какие поля получатся и какой JSON можно прочитать как Event?
```

При `Json.Default` полиморфный сериализатор sealed-базы добавляет дискриминатор, а сериализатор конкретного подтипа пишет его собственные поля. В карточке первая строка содержит `"type":"user_created"`, `userId` и `name`. Во второй остаются `userId` и `name`. При чтении первой как `Event` восстанавливается `UserCreated`. У второй для такого чтения отсутствует дискриминатор. Её можно прочитать как `Event.UserCreated`.

В обычной закрытой иерархии с плагином `org.jetbrains.kotlin.plugin.serialization` и `@Serializable` на базе и конкретных вариантах отдельная регистрация не нужна. Если ветвь оставлена открытой через обычный абстрактный подкласс, его дальнейшие конкретные подтипы нужно зарегистрировать для полиморфной сериализации через базу. [Полиморфизм kotlinx.serialization 1.9.0](https://github.com/Kotlin/kotlinx.serialization/blob/v1.9.0/docs/polymorphism.md)

`@SerialName` задаёт значение метки. Без него библиотека использует имя сериализуемого класса, обычно с пакетом и вложенностью. Явная метка позволяет сохранить этот элемент формата при переименовании класса. Совместимость самих полей проверяется отдельно.

```kotlin
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
sealed class Event {
    @Serializable
    @SerialName("user_created")
    data class UserCreated(val userId: String, val name: String) : Event()

    @Serializable
    @SerialName("user_deleted")
    data class UserDeleted(val userId: String) : Event()

    @Serializable
    @SerialName("error")
    data class Error(val message: String) : Event()
}

// Использование
val event: Event = Event.UserCreated("u-1", "Alice")
val json = Json.encodeToString(event)
// {"type":"user_created","userId":"u-1","name":"Alice"}

val restored = Json.decodeFromString<Event>(json)
val concreteJson = Json.encodeToString(Event.UserCreated("u-1", "Alice"))
val concrete = Json.decodeFromString<Event.UserCreated>(concreteJson)
```

Само *имя* поля-дискриминатора (по умолчанию `type`) тоже настраивается — через `Json { classDiscriminator = "_type" }`. Это удобно, когда формат на той стороне ожидает другое имя ключа.

## Q11. Как моделировать состояния UI с sealed class?

```text
Kotlin/JVM 2.4.10, Android ViewModel и Compose. Происходит одна загрузка.
Пока она идёт, экран показывает индикатор без старого списка.
Пустой и непустой успешные ответы должны быть отдельными состояниями в модели экрана.
При пустом ответе экран показывает заглушку, при непустом показывает список.
При сбое нужен текст ошибки. Отмена загрузки при закрытии экрана не должна
становиться ошибкой UI.
Что хранить в StateFlow и как отображать эти состояния?
```

Экран в каждый момент находится ровно в одном состоянии: грузится, показывает данные, пуст или в ошибке. Sealed-тип `UiState` делает эти состояния **взаимоисключающими по типу**. В примере один экран показывает один из четырёх вариантов. Если интерфейс должен одновременно показывать прежние данные и индикатор обновления, это отдельное допустимое состояние модели. Параллельные загрузки требуют своей политики отмены или проверки поколения запроса.

ViewModel публикует состояние через `StateFlow<UiState<List<Order>>>`. Compose собирает поток с учётом жизненного цикла и выбирает компонент по текущему состоянию в исчерпывающем `when`. У `Loading` и `Empty` нет полезной нагрузки, поэтому подходят синглтоны `data object`. `Success` содержит заказы, а `Error` содержит сообщение. Экран предлагает повтор при любой показанной ошибке в этом сценарии.

Если контракт требует только различать отображение, можно хранить оба исхода в одном `Success` и проверять пустоту списка при отрисовке. В задании требуется различать их и в модели состояния. При очистке ViewModel отменяется её `viewModelScope`. Если репозиторий сообщает об отмене через `CancellationException`, ViewModel пробрасывает его дальше и не публикует `Error`. [Корутины и жизненный цикл AndroidX](https://developer.android.com/topic/libraries/architecture/coroutines)

```kotlin
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class Order(val id: String)

interface OrderRepository {
    suspend fun getOrders(): List<Order>
}

sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
    data object Empty : UiState<Nothing>()
}

class OrdersViewModel(private val repo: OrderRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<Order>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Order>>> = _state.asStateFlow()

    fun loadOrders() = viewModelScope.launch {
        _state.value = UiState.Loading
        _state.value = try {
            val orders = repo.getOrders()
            if (orders.isEmpty()) UiState.Empty
            else UiState.Success(orders)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            UiState.Error(e.message ?: "Unknown")
        }
    }
}

@Composable
fun OrdersScreen(viewModel: OrdersViewModel) {
    when (val state = viewModel.state.collectAsStateWithLifecycle().value) {
        UiState.Loading -> LoadingSpinner()
        UiState.Empty -> EmptyPlaceholder()
        is UiState.Success -> OrdersList(state.data)
        is UiState.Error -> ErrorScreen(state.message, onRetry = { viewModel.loadOrders() })
    }
}
```

`LoadingSpinner`, `EmptyPlaceholder`, `OrdersList` и `ErrorScreen` обозначают компоненты приложения. В Android UI `collectAsStateWithLifecycle` доступна из `androidx.lifecycle:lifecycle-runtime-compose`. Для примера подходит AndroidX Lifecycle 2.8.7. `data object` стабилен с Kotlin 1.9. Компилятор генерирует `toString` с именем объекта, а также `equals` и `hashCode`. Даже если рефлексия создаст второй экземпляр того же типа, `==` считает их равными. [AndroidX Lifecycle](https://developer.android.com/develop/ui/compose/state#other-supported-types), [data object в Kotlin 1.9](https://kotlinlang.org/docs/whatsnew19.html#stable-data-objects-for-symmetry-with-data-classes)

## Q12. Как sealed class помогает избежать null и "Stringly typed" код?

```kotlin
// Kotlin/JVM 2.4.10. Так выглядит текущая внутренняя сигнатура:
interface Payments {
    fun pay(kind: String, cardToken: String? = null, email: String? = null)
}

fun sample(payments: Payments) {
    payments.pay("crad", cardToken = "tok_123")
    payments.pay("card", email = "ada@example.org")
}
// Внутри домена разрешены только Card с токеном и PayPal с email.
// Вход внешнего API по-прежнему приходит строкой. Что менять и где проверять?
```

Строковый тег и отдельные nullable-параметры дают выразить обе ошибки карточки: опечатку в теге и несовместимость тега с набором данных. В доменной модели каждый вариант получает собственные обязательные поля. После разбора входа `Card` хранит токен, `PayPal` хранит email. Внешний тег всё ещё может оказаться неизвестным. Проверка тега и полей происходит на границе API. Внутренний `when` проверяет покрытие доменных вариантов.

```kotlin
sealed interface PaymentMethod {
    data class Card(val token: String) : PaymentMethod
    data class PayPal(val email: String) : PaymentMethod
    data class Crypto(val address: String, val currency: String) : PaymentMethod
}

fun cardOrPayPal(kind: String, cardToken: String?, email: String?): PaymentMethod =
    when (kind) {
        "card" -> {
            require(email == null)
            PaymentMethod.Card(requireNotNull(cardToken))
        }
        "paypal" -> {
            require(cardToken == null)
            PaymentMethod.PayPal(requireNotNull(email))
        }
        else -> throw IllegalArgumentException("Unknown payment kind: $kind")
    }

fun paymentRoute(method: PaymentMethod): String = when (method) {
    is PaymentMethod.Card -> "card"
    is PaymentMethod.PayPal -> "paypal"
    is PaymentMethod.Crypto -> "crypto"
}
```

`Crypto` показывает дальнейшее расширение внутренней модели. Показанный парсер принимает только два варианта из контракта карточки. Проверка формата токена или email остаётся отдельной задачей. Отсутствие `else` в `paymentRoute` позволяет компилятору увидеть пропущенный вариант при пересборке.

## Q13. Как реализовать State Machine через sealed class?

```text
Kotlin/JVM 2.4.10. Начальное состояние заказа Pending.
Confirm переводит Pending в Confirmed. Ship переводит Confirmed в Shipped.
Deliver переводит Shipped в Delivered. Cancel(reason) допустим только
из Pending и Confirmed. Из Delivered и Cancelled переходов нет.
Недопустимый переход должен завершаться IllegalStateException.
Как моделировать переходы и что дадут Pending → Confirm → Ship → Cancel?
```

State machine — это набор состояний и разрешённых переходов между ними по событиям. Sealed class моделирует обе оси: `OrderState` — закрытый набор состояний, `OrderEvent` — закрытый набор событий.

**Приём в примере.** Каждое состояние само знает свои переходы: у нетерминальных состояний `next(event)` — это `when` по событию, который возвращает следующее состояние, а на недопустимое бросает `IllegalStateException`. Так логика переходов живёт рядом с состоянием. Её также можно вынести во внешнюю функцию с `when` по sealed-состоянию: это другой допустимый способ организации, если он лучше подходит размеру иерархии. Само объявление двух sealed-иерархий переходы не создаёт. Терминальные состояния (`Delivered`, `Cancelled`) не имеют валидных переходов: их `next` — сразу `throw`, без `when`. Минус подхода — некорректный переход ловится в рантайме (через `throw`), а не компилятором. Ветка `else` в каждом состоянии здесь намеренна, но новый тип события тоже попадёт в неё без ошибки сборки; список допустимых переходов нужно пересмотреть при расширении `OrderEvent`.

```kotlin
import java.time.Instant

sealed class OrderEvent {
    object Confirm : OrderEvent()
    object Ship : OrderEvent()
    object Deliver : OrderEvent()
    data class Cancel(val reason: String) : OrderEvent()
}

sealed class OrderState {
    abstract fun next(event: OrderEvent): OrderState

    object Pending : OrderState() {
        override fun next(event: OrderEvent): OrderState = when (event) {
            OrderEvent.Confirm -> Confirmed(Instant.now())
            is OrderEvent.Cancel -> Cancelled(event.reason)
            else -> throw IllegalStateException("Invalid transition from Pending")
        }
    }

    data class Confirmed(val confirmedAt: Instant) : OrderState() {
        override fun next(event: OrderEvent): OrderState = when (event) {
            OrderEvent.Ship -> Shipped(Instant.now())
            is OrderEvent.Cancel -> Cancelled(event.reason)
            else -> throw IllegalStateException("Invalid transition from Confirmed")
        }
    }

    data class Shipped(val shippedAt: Instant) : OrderState() {
        override fun next(event: OrderEvent): OrderState = when (event) {
            OrderEvent.Deliver -> Delivered(Instant.now())
            else -> throw IllegalStateException("Invalid transition from Shipped")
        }
    }

    data class Delivered(val deliveredAt: Instant) : OrderState() {
        override fun next(event: OrderEvent): OrderState =
            throw IllegalStateException("Order already delivered")
    }

    data class Cancelled(val reason: String) : OrderState() {
        override fun next(event: OrderEvent): OrderState =
            throw IllegalStateException("Order already cancelled")
    }
}
```

`Pending.next(Confirm).next(Ship)` даёт `Shipped`. Попытка `next(Cancel("changed mind"))` из `Shipped` бросает `IllegalStateException`. Свободный порядок вызовов выражен сигнатурой `next(OrderEvent)`, поэтому эта конкретная модель проверяет допустимость пары во время выполнения.

## Q14. Что такое variance в sealed class (in/out)?

```kotlin
// Kotlin/JVM 2.4.10. Оба T сейчас инвариантны.
sealed interface Result<T> {
    fun value(): T
}
sealed interface Consumer<T> {
    fun consume(value: T)
}

fun widened(result: Result<Int>): Result<Any> = result
fun narrowed(consumer: Consumer<Any>): Consumer<Int> = consumer
// Какие модификаторы нужны для обеих функций?
```

Variance отвечает на вопрос: если `Int` — подтип `Any`, то будет ли `Result<Int>` подтипом `Result<Any>`? Ответ зависит от того, как тип-параметр используется внутри, и задаётся модификаторами `out` (ковариантность) и `in` (контравариантность).

- **`out T` (ковариантность).** В примере `value()` использует `T` в выходной позиции. `Result<Int>` можно использовать как `Result<Any>`. Ковариантность также позволяет вернуть `object Empty : Result<Nothing>()` в позиции `Result<T>` для любого `T`, поскольку `Nothing` является подтипом всех типов.
- **`in T` (контравариантность).** В примере `consume(value: T)` использует `T` во входной позиции. Тогда направление подтипирования переворачивается: `Consumer<Any>` можно использовать как `Consumer<Int>` (потребитель «чего угодно» справится и с `Int`).

```kotlin
// Covariant (out) — подтипы T можно использовать везде, где ожидается T
sealed class Result<out T> {
    data class Success<T>(val value: T) : Result<T>()
    object Empty : Result<Nothing>()  // Nothing — subtype of ANY T
}

val intResult: Result<Int> = Result.Success(42)
val anyResult: Result<Any> = intResult  // ОК благодаря out

// Contravariant (in) — T используется только как параметр
sealed class Consumer<in T> {
    abstract fun consume(value: T)

    // наследник sealed-типа обязан быть именованным: анонимный object так не унаследуешь
    object Printing : Consumer<Any>() {
        override fun consume(value: Any) { println(value) }
    }
}

val anyConsumer: Consumer<Any> = Consumer.Printing
val intConsumer: Consumer<Int> = anyConsumer  // ОК благодаря in
```

`out` подходит производителю значений, `in` подходит потребителю. На JVM `kotlin.Comparator` является псевдонимом инвариантного `java.util.Comparator`. Для него контравариантность можно задать проекцией в месте использования, например в сигнатуре `Iterable<T>.sortedWith(comparator: Comparator<in T>)`. В `Function1<in P1, out R>` вариативность задана на объявлении обоих параметров.

В карточке нужны `Result<out T>` и `Consumer<in T>`. Позиция зависит от типа целиком: `fun visit(action: (T) -> Unit)` допустима для `out T`, потому что вход функции принимает callback, у которого `T` тоже на входе. Эта двойная смена направления сохраняет выходную позицию. [Variance в Kotlin](https://kotlinlang.org/docs/generics.html#declaration-site-variance)

## Q15. Какие типичные ошибки при работе с sealed class?

```kotlin
// Kotlin/JVM 2.4.10. Сравните две функции после добавления object Loading : Status.
sealed interface Status
object Ready : Status
object Failed : Status

fun a(status: Status) = when (status) {
    Ready -> "ready"
    else -> "failed"
}

fun b(status: Status) = when (status) {
    Ready -> "ready"
    Failed -> "failed"
}
// Что произойдёт при полной пересборке каждой функции?
```

Решение о типе и форме веток влияет на то, какие изменения компилятор заметит при следующей пересборке.

1. **Слишком широкая ветка.** При полной пересборке функция `a` из карточки остаётся исчерпывающей: `Loading` попадает в `else` и возвращает `"failed"`. Функции `b` не хватает покрытия `Loading`. Широкая типовая ветка может дать такой же эффект, если новый вариант входит в неё. Ветка `else` уместна, когда общий результат выбран намеренно. Граница для `when`-инструкций: ошибка с Kotlin 1.7, предупреждение в обычном режиме Kotlin 1.6.

```kotlin
// Этот вариант используют вместе с Status из условия после добавления Loading.
fun label(status: Status) = when (status) {
    Ready -> "ready"
    Failed -> "failed"
    Loading -> "loading"
}
```

2. **Создавать экземпляры там, где нужна одна метка.** Для такого состояния подходит `object`. С Kotlin 1.9 можно выбрать `data object` с предсказуемыми `toString()`, `equals` и `hashCode`. Обычный класс без полей тоже допустим, если экземпляры имеют собственную идентичность.

```kotlin
class LoadingRequest
object LoadingMarker
data object LoadingState

fun main() {
    println(LoadingRequest() == LoadingRequest())
    println(LoadingMarker === LoadingMarker)
    println(LoadingState)
}
```

Листинг печатает `false`, `true` и `LoadingState`. Здесь обычный класс сравнивает экземпляры по идентичности, обычный объект используется как синглтон, а `data object` даёт стабильное отображаемое имя.

3. **Сложная модель для простого словаря.** Для фиксированного списка меток `enum` даёт перебор значений и поиск по имени. Объявлять отдельные подклассы имеет смысл, когда варианты используют собственные данные, реализуют разные контракты или образуют вложенные семейства.

4. **Смешивать закрытую базу и открытую ветвь.** Модификаторы `sealed` и `open` нельзя применить к одной декларации. Можно сделать одну прямую ветвь `open`. Внешние расширения тогда относятся к этой ветви, для которой остаётся один случай в `when`. Если плагины должны объявлять новые прямые варианты, базовый контракт должен разрешать прямое расширение.

## See also

- [Kotlin](kotlin-interview.md) — основы языка, классы, объекты
- [Kotlin Serialization](kotlin-serialization-interview.md) — сериализация sealed иерархий
- [Kotlin DSL](kotlin-dsl-interview.md) — DSL с использованием sealed classes
- [Kotlin Value Classes](kotlin-value-classes-interview.md) — inline value classes
- [Kotlin Coroutines](kotlin-coroutines-interview.md) — Result как sealed result wrapper
- [Kotlin Exceptions](kotlin-exceptions-interview.md) — sealed classes как альтернатива исключениям
- [Kotlin Flow](kotlin-flow-interview.md) — Flow events как sealed типы
- [Java Pattern Matching](../java/java-pattern-matching-interview.md) — Java аналог через sealed + pattern matching
- [Java Records](../java/java-records-interview.md) — records + sealed для ADT в Java
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — sealed classes vs visitor pattern
