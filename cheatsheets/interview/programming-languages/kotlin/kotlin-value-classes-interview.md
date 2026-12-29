---
title: "Вопросы на собеседовании: Value-классы Kotlin"
description: "Kotlin @JvmInline value classes: доменные типы, JVM-представление, boxing, интеграция с библиотеками"
tags:
  - interview
  - kotlin
  - kotlin-value-classes-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Kotlin Value Classes"
  - "Kotlin Value Classes interview"
  - "Value Classes собеседование"
prerequisites:
  - "[[kotlin-value-classes]]"
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: Value-классы Kotlin

Примеры относятся к однопольным `@JvmInline value class`. Если в примере не задана другая версия, используется Kotlin/JVM 2.4.10. В Kotlin 2.5.0 появился отдельный [экспериментальный режим full value classes](https://kotlinlang.org/docs/whatsnew25.html#full-value-classes) с `-Xfull-value-classes`. Выводы о JVM-представлении ниже относятся к показанным сигнатурам и настройкам компилятора.

Дата последнего обновления: 2026-12-13

## Полезные ссылки

### Официальная документация

- [Kotlin Inline Value Classes](https://kotlinlang.org/docs/inline-classes.html) — официальная документация
- [Baeldung: Kotlin Inline Classes](https://www.baeldung.com/kotlin/inline-classes) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что даёт однопольный @JvmInline value class на JVM?

```kotlin
// Kotlin/JVM 2.4.10. Рассмотрите два вызова независимо.
@JvmInline value class UserId(val value: String)
@JvmInline value class OrderId(val value: String)

fun loadUser(id: UserId): String = id.value

fun probe() {
    loadUser(UserId("17"))   // A
    loadUser(OrderId("17"))  // B
}
```

`UserId` и `OrderId` различаются в системе типов. A возвращает `"17"`, B не проходит проверку типов. Для прямого параметра `loadUser` компилятор Kotlin/JVM использует `String` и манглированное имя метода. Строка остаётся объектом JVM. Отдельная обёртка `UserId` на этом вызове не нужна. Wrapper-класс всё равно генерируется и используется на границах, где требуется boxing.

`@JvmInline value class` подходит для идентификатора, суммы в минимальных денежных единицах или строки с проверяемым инвариантом. `init` запускается при обычном конструировании даже при передаче результата без обёртки. Например, `require(address.contains("@"))` проверяет наличие символа `@`. Для реального адреса почты потребуются правила конкретной системы. Inline-классы стали стабильными в [Kotlin 1.5](https://kotlinlang.org/docs/whatsnew15.html#inline-classes).

## Q2. Чем однопольный @JvmInline value class отличается от data class?

```kotlin
// Kotlin/JVM 2.4.10. Сравните сгенерированный API и параметры JVM.
data class DataUserId(val value: String)
@JvmInline value class UserId(val value: String)

fun data(id: DataUserId) = id.value
fun inlineId(id: UserId) = id.value
```

Оба типа по умолчанию получают `equals`, `hashCode` и `toString`. Для `data class` в них участвуют свойства первичного конструктора. Он также получает `copy()` и `componentN()`. Например, `DataUserId("17").copy(value = "18")` создаёт экземпляр со значением `"18"`. Такой же вызов `copy` для `UserId` потребовал бы собственного метода.

У `data` параметр JVM имеет тип `DataUserId`. У `inlineId` параметр имеет тип `String`, а имя манглировано. `DataUserId("17") == DataUserId("17")` даёт `true`, хотя это два разных экземпляра по семантике языка. В отдельных случаях JIT может устранить выделение обычного объекта. Для равных `UserId` структурное сравнение тоже даёт `true`, а сравнение двух операндов типа `UserId` через `===` компилятор отклоняет.

Для нескольких компонентов в Kotlin 2.4 подходит обычный класс или `data class`. `data class` может расширять подходящий класс и реализовывать интерфейсы. Однопольный inline value class финален и может реализовывать интерфейсы. См. [Data classes](https://kotlinlang.org/docs/data-classes.html) и [Inline value classes](https://kotlinlang.org/docs/inline-classes.html).

## Q3. Как value class представлен в JVM байт-коде?

```kotlin
// Kotlin/JVM 2.4.10, обычный backend. Какие параметры увидит javap?
@JvmInline value class Celsius(val value: Double)
@JvmInline value class UserId(val value: String)
@JvmInline value class Nickname(val value: String?)
@JvmInline value class Key<T>(val value: T)

fun read(x: Celsius) = x.value
fun read(x: Double) = x
fun maybeTemp(x: Celsius?) = x?.value
fun maybeUser(x: UserId?) = x?.value
fun maybeNick(x: Nickname?) = x?.let { it.value ?: "(скрыт)" }
fun key(x: Key<Int>) = x.value
fun <T> pass(x: T) = x
```

В Kotlin/JVM 2.4.10 `read(Celsius)` принимает `double`, как и `read(Double)`. Компилятор добавляет хеш к имени перегрузки с `Celsius`. Так JVM различает методы с одинаковым дескриптором параметров. Суффикс можно увидеть через `javap -s -p`.

| Параметр Kotlin | Параметр JVM в примере | Причина |
|---|---|---|
| `Celsius` | `double` | Прямое использование |
| `Celsius?` | `Celsius` | Нужен способ представить `null` |
| `UserId?` | `String` | `null` в ссылке обозначает отсутствие `UserId` |
| `Nickname?` | `Nickname` | У `Nickname(null)` и отсутствующего `Nickname` разные значения |
| `Key<Int>` | `Object` | Тип поля `T` стирается до верхней границы `Any?` |
| `pass(UserId("17"))` | `Object` с обёрткой `UserId` | Значение передаётся как `T` |

`maybeNick(null)` возвращает `null`, а `maybeNick(Nickname(null))` возвращает `"(скрыт)"`. Ненулевой `Nickname` сам может передаваться как `String` с допустимым `null`. У `Key<Int>` прямой вызов может обойтись без `Key`, хотя `Int` в `Object` передаётся как `Integer`. Если верхняя граница `T` задана, используется её JVM-представление. При вызове `pass(Key(42))` нужно представить уже сам `Key` как аргумент `T`. Аналогично `List<UserId>` хранит ссылки на `UserId`.

Для Java можно дать отдельный метод с понятным именем и JVM-типами. `@JvmName` меняет имя, оставляя выбранное компилятором представление. `@JvmExposeBoxed` с Kotlin 2.2 позволяет явно открыть boxed API и требует opt-in через `ExperimentalStdlibApi`. См. [правила отображения типов в KEEP](https://github.com/Kotlin/KEEP/blob/main/proposals/KEEP-0104-inline-classes.md) и [документацию Java interop](https://kotlinlang.org/docs/java-to-kotlin-interop.html#inline-value-classes).

Следующий пример показывает два способа вызова из Java на Kotlin/JVM 2.4.10.

```kotlin
@JvmInline value class Port(val value: Int) {
    init { require(value in 1..65535) }
}

@JvmName("readPort")
fun readPort(port: Port): Int = port.value

fun readPortFromJava(raw: Int): Int = readPort(Port(raw))
```

Если файл называется `Ports.kt`, в Java виден метод `PortsKt.readPort(int)`. Вызов `PortsKt.readPort(0)` вернёт `0`, поскольку эта JVM-сигнатура принимает `int` и сама функция не конструирует `Port`. Вариант `PortsKt.readPortFromJava(0)` вызовет конструктор `Port` и отклонит ввод. Когда Java-клиенту нужна гарантия инварианта, публикуйте проверяющий адаптер или boxed API с проверенным путём создания значения.

## Q4. Какие ограничения у однопольного @JvmInline value class?

```kotlin
// Kotlin/JVM 2.4.10. Проверяйте A, B, C и D в отдельных файлах.
@JvmInline value class A(val x: Double, val y: Double)
@JvmInline value class B(var count: Int)
@JvmInline value class C(val raw: String) {
    val size = raw.length
}
@JvmInline value class D(val raw: String) {
    val size: Int get() = raw.length
    init { require(raw.isNotEmpty()) }
}
```

Компилируется D. У однопольного inline value class ровно одно свойство `val` в первичном конструкторе. A добавляет второе, B объявляет `var`, а C создаёт дополнительное поле хранения. У D `size` вычисляется из `raw`. `D("abc").size` даёт `3`, а `D("")` выбрасывает `IllegalArgumentException`.

Тип финален и может реализовывать интерфейсы. Его нельзя унаследовать от обычного класса. Сравнение двух выражений такого типа через `===` запрещено. Приведение к `Any` позволяет сравнить ссылки уже на boxed объекты, но результат описывает конкретные обёртки.

В `init` допустимы побочные эффекты, синтаксис их разрешает. Для доменной обёртки обычно достаточно проверки входа. Boxing существующего значения сам по себе повторно `init` не выполняет. Блоки `init` появились в Kotlin 1.4.30, вторичные конструкторы с телом стали доступны по умолчанию в 1.9. [История ограничений](https://kotlinlang.org/docs/whatsnew19.html#support-for-secondary-constructors-with-bodies-in-inline-value-classes)

## Q5. Как value class работает с интерфейсами?

```kotlin
// Kotlin/JVM 2.4.10. Сравните два параметра и оба вызова.
interface Identifier { val id: String }
@JvmInline value class UserId(override val id: String) : Identifier

fun direct(value: UserId) = value.id
fun describe(value: Identifier) = value.id

fun probe() {
    val uid = UserId("user-1")
    println(direct(uid))
    println(describe(uid))
}
```

Оба вызова печатают `user-1`. `direct` получает `String`. Для `describe` нужен объект, реализующий `Identifier`. Kotlin передаёт ссылку на boxed `UserId` и вызывает `Identifier.getId()` через интерфейс. Это видно в байт-коде вызывающего метода как `UserId.box-impl` перед `describe`.

Прямой вызов метода у `UserId` сам по себе не требует перехода к интерфейсному типу. Причина boxing в этом примере связана с типом параметра. На горячем пути измеряйте аллокации отдельно, поскольку реальные выделения зависят и от оптимизаций JVM.

## Q6. В чём разница между @JvmInline value class и обычным typealias?

```text
Два независимых варианта для Kotlin/JVM 2.4.10.

A
typealias UserId = String
typealias OrderId = String

B
@JvmInline value class UserId(val value: String)
@JvmInline value class OrderId(val value: String)

В обоих файлах объявлен fun load(id: UserId): Unit = Unit.
В A переменная order имеет тип OrderId и значение "o17".
В B переменная order содержит OrderId("o17").
Что произойдёт при вызове load(order) в каждом файле?
```

В A вызов компилируется. Оба псевдонима раскрываются в тип `String`. В B компилятор требует `UserId`. Одинаковый тип поля не создаёт неявного преобразования между обёртками.

Явное `UserId(order.value)` технически возможно, но для реальной связи заказа и пользователя часто нужен поиск по заказу. Псевдоним подходит для сокращения длинного типа вроде `ConsumerRecord<String, String>`. Value class подходит, когда граница API должна различать типы. [Kotlin type aliases](https://kotlinlang.org/docs/type-aliases.html)

## Q7. Что проверить при использовании @JvmInline value class с JPA и Jackson?

```text
Два независимых сценария с одинаковым исходным объявлением
@JvmInline value class CustomerId(val value: Long).

ORM: Kotlin/JVM 2.4.10, Jakarta Persistence 3.2, FIELD access.
У Order отдельный @Id: Long. Для обычного persistent-свойства
customerId: CustomerId JVM-поле имеет тип long, колонка числовая.
Предложен AttributeConverter<CustomerId, Long>. Провайдер видит
JVM-поля и работает без расширений для Kotlin.

JSON: отдельный модуль на Kotlin/JVM 2.1.21 с kotlin-stdlib и
kotlin-reflect 2.1.21. DTO имеет форму OrderDto(val customerId: CustomerId).
Jackson 2.19.0 с зарегистрированным KotlinModule 2.19.0.
На запись передаётся OrderDto(CustomerId(17)), на чтение подаётся
{"customerId":17}. Контракт поля в JSON требует целое число.
Как проверить маппинг БД, запись JSON и восстановление DTO?
```

Проверяйте тип, который действительно видит ORM. При `FIELD` доступе `long` уже представляет число. Конвертер `AttributeConverter<CustomerId, Long>` ожидает на входе `CustomerId`, поэтому он не подходит к такому полю. Для переносимого маппинга удобно хранить `Long` в сущности и создавать доменный тип при чтении.

```kotlin
import jakarta.persistence.Access
import jakarta.persistence.AccessType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id

@JvmInline value class CustomerId(val value: Long)

@Entity
@Access(AccessType.FIELD)
open class Order protected constructor() {
    @field:Id
    private var id: Long = 0

    @field:Column(name = "customer_id", nullable = false)
    private var customerId: Long = 0

    constructor(id: Long, customerId: CustomerId) : this() {
        this.id = id
        this.customerId = customerId.value
    }

    open fun customer(): CustomerId = CustomerId(customerId)
}
```

Если фактический persistent-атрибут имеет подходящий ссылочный тип, `AttributeConverter<X, Y>` может переводить его в базовый тип колонки и обратно. Jakarta Persistence 3.2 не даёт переносимой гарантии для конвертации `@Id`, `@Version` и связей. Проверьте также выбранный тип доступа, конструктор сущности и контракт null. [Jakarta Persistence 3.2, преобразование типов](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#a2019)

Поддержка десериализации inline value classes появилась в Jackson Kotlin module 2.17. Для DTO используйте Kotlin/JVM 2.1.21 с `kotlin-stdlib` и `kotlin-reflect` той же версии. Ветка Kotlin 2.1 входит в матрицу Jackson Kotlin module 2.19.0. При записи `customerId` становится JSON-числом `17`. При чтении фиксированного JSON восстанавливается `OrderDto(CustomerId(17))`. Проверьте оба направления независимо. [Матрица Jackson Kotlin module 2.19.0](https://github.com/FasterXML/jackson-module-kotlin/blob/jackson-module-kotlin-2.19.0/README.md#kotlin), [работа с value classes](https://github.com/FasterXML/jackson-module-kotlin/blob/jackson-module-kotlin-2.19.0/docs/value-class-support.md#basic-handling-of-value-class)

```kotlin
// Kotlin/JVM, kotlin-stdlib и kotlin-reflect 2.1.21.
// Jackson core, annotations, databind и jackson-module-kotlin 2.19.0.
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue

@JvmInline value class CustomerId(val value: Long)
data class OrderDto(val customerId: CustomerId)

fun main() {
    val mapper = jacksonObjectMapper()
    val dto = OrderDto(CustomerId(17))
    val expectedJson = """{"customerId":17}"""
    check(mapper.writeValueAsString(dto) == expectedJson)
    check(mapper.readValue<OrderDto>(expectedJson) == dto)
}
```

Другие объявления, например nullable underlying-тип, и контракт в виде вложенного объекта стоит проверять отдельными тестами. Для параметра пути Spring MVC можно оставить `@PathVariable id: Long` и вызвать `OrderId(id)` явно. Привязка параметра пути и десериализация JSON-тела используют разные механизмы. [Jackson 2.17 release notes](https://github.com/FasterXML/jackson/wiki/Jackson-Release-2.17)

## Q8. Какие типичные применения value class?

```text
В Kotlin/JVM 2.4.10 у сервиса два идентификатора на базе String.
Исходные расстояние и время заданы как Double. Обычный позиционный
вызов расчёта тарифа с переставленными расстоянием и временем должен
отклоняться при компиляции.
Платёж в одной валюте хранится в минимальных единицах Long.
Размер скидки задан целым процентом от цены позиции до скидки,
допустимы значения от 0 до 100 включительно. Проверка диапазона нужна
при создании скидки из любого входа, включая будущие пути создания.
Вызывающий код не дублирует проверку.
Каким значениям нужен отдельный тип и какую ошибку он должен ловить?
```

`UserId` и `OrderId` позволяют компилятору отличить два идентификатора. `Meters` и `Seconds` защищают от перестановки аргументов. `Percentage` проверяет диапазон при создании. В том же духе можно отличать `IpAddress`, `Hostname` и `ApiKey`. Для проверки формата у каждого из них нужны свои правила.

```kotlin
@JvmInline value class Meters(val value: Double)
@JvmInline value class Seconds(val value: Double)

fun speed(distance: Meters, time: Seconds): Double {
    require(time.value.isFinite() && time.value > 0)
    return distance.value / time.value
}

@JvmInline value class Percentage(val value: Int) {
    init { require(value in 0..100) }
}

@JvmInline value class Cents(val value: Long) {
    operator fun plus(other: Cents) = Cents(Math.addExact(value, other.value))
    operator fun minus(other: Cents) = Cents(Math.subtractExact(value, other.value))
}

fun main() {
    println(speed(Meters(100.0), Seconds(20.0)))
    println(Percentage(20).value)
    println((Cents(120) + Cents(30)).value)
}
```

Вывод по строкам `5.0`, `20` и `150`. Позиционный вызов `speed(Seconds(20.0), Meters(100.0))` компилятор отклоняет по обоим аргументам. При обычном создании `Percentage(0)` и `Percentage(100)` допустимы, а `Percentage(-1)` и `Percentage(101)` выбрасывают `IllegalArgumentException`. На внешних границах передавайте исходное значение в проверяемый путь создания, как в примере с JSON в Q15. Целые единицы позволяют точно складывать суммы одной валюты, а `Math.addExact` явно обнаруживает переполнение. Для смешанных валют нужна отдельная модель, которая хранит валюту вместе с суммой и проверяет допустимость операции.

## Q9. Чем однопольный @JvmInline value class Kotlin отличается от record Java 16+?

```text
Сравните два независимых API. Java 16+ и Kotlin/JVM 2.4.10.

Java:
record UserId(long value) {}
static long read(UserId id) { return id.value(); } // метод в другом классе

Kotlin:
@JvmInline value class UserId(val value: Long)
fun read(id: UserId): Long = id.value

Что увидит JVM в параметре read и что язык обещает об идентичности?
```

У Java `read` принимает экземпляр `record UserId`. Два выражения `new UserId(17)` создают структурно равные по `equals` значения с разной ссылочной идентичностью. У Kotlin прямой `read` принимает `long`. Сравнение двух `UserId` через `===` запрещено. В ссылочных позициях компилятор может использовать boxed `UserId`. JVM также вправе оптимизировать конкретные аллокации record.

Java record может иметь несколько компонентов или ни одного. Он финален, наследует `java.lang.Record` и может реализовывать интерфейсы. Record и inline-класс дают поверхностную неизменяемость: нельзя переназначить компонент или underlying-свойство, но содержимое переданного изменяемого объекта остаётся изменяемым. В Java 21 record pattern позволяет извлекать компоненты. В Kotlin 2.4 однопольный inline-класс сам по себе `componentN()` не получает. Для компактного носителя данных в Kotlin чаще подходит `data class`. [JLS 21, `8.10](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10)

## Q10. Как value class взаимодействует с коллекциями?

```kotlin
// Kotlin/JVM 2.4.10. Сравните JVM-хранилище и тип на границе API.
@JvmInline value class Count(val value: Int)

val list = listOf(Count(1), Count(2))
val array = arrayOf(Count(1), Count(2))
val raw = intArrayOf(1, 2)

fun firstFromList(): Count = list[0]
fun firstFromArray(): Count = array[0]
fun firstFromRaw(): Count = Count(raw[0])
```

`List<Count>` хранит ссылки на boxed `Count`. `Array<Count>` тоже хранит ссылки, а его JVM-тип массива знает класс компонента `Count`. `IntArray` представлен `int[]`. В последнем случае обёртку можно оставить на уровне типов публичного API: `firstFromRaw()` возвращает underlying-значение `int` в байт-коде, Kotlin-клиент видит `Count`.

Этот приём подходит и для ссылочного underlying-типа. Например, `UserIdBuffer` может держать закрытый `Array<String>` и возвращать `UserId(values[index])` из `get`. Массив всё равно хранит ссылки на строки. Ссылок на отдельные обёртки `UserId` в нём нет. Для коллекций, где нужен готовый API `List`, `Set` или `Map`, сохраняйте простую структуру, пока измерения не укажут на значимую стоимость boxing. [Kotlin arrays](https://kotlinlang.org/docs/arrays.html#primitive-type-arrays)

## Q11. Зачем однопольному value class на JVM нужна @JvmInline?

```kotlin
// Kotlin 2.4.10, JVM backend. Соберите объявления независимо.
value class A(val raw: String)
@JvmInline value class B(val raw: String)
```

На JVM компилируется B. `@JvmInline` требуется для этого объявления и связано с его JVM ABI. Одиночное `value class` без аннотации JVM-компилятор в указанном режиме отклоняет. Проверять совместимость бинарных клиентов нужно при добавлении или снятии аннотации у опубликованного типа. В Kotlin 2.4 у JS и Native нет JVM-требования `@JvmInline`. В общем исходнике multiplatform аннотация доступна как optional expectation и действует для JVM.

Kotlin 2.5.0 отдельно вводит экспериментальные [full value classes](https://kotlinlang.org/docs/whatsnew25.html#full-value-classes) с `-Xfull-value-classes`. Это другой режим, в котором возможны несколько свойств. См. также [API JvmInline](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-inline/).

## Q12. Как передаётся прямой параметр @JvmInline value class простого suspend-метода на JVM?

```kotlin
// Kotlin/JVM 2.4.10, kotlinx-coroutines-core 1.10.2.
import kotlinx.coroutines.delay

@JvmInline value class UserId(val value: String)

suspend fun fetchUser(id: UserId): String {
    delay(1)
    return id.value
}
```

В Kotlin/JVM 2.4.10 `javap -s -p` показывает манглированное имя и JVM-дескриптор `(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;`. Первый аргумент передаётся как `String`. CPS-преобразование добавляет `Continuation`. JVM-результат имеет тип `Object`: вызов либо завершается с результатом, либо возвращает специальный маркер приостановки. `runBlocking { fetchUser(UserId("17")) }` возвращает `"17"`.

Этот вывод относится к прямому параметру и конкретной сигнатуре. Можно отдельно проверить поля сгенерированной машины состояний, если значение живёт через точку приостановки. При передаче `List<UserId>` элементы коллекции остаются boxed. Для результата типа inline value class важны объявленный тип и путь передачи, например прямое завершение или передача через generic `Continuation`. Из дескриптора параметра вывод о представлении результата сделать нельзя. [Kotlin specification, CPS](https://kotlinlang.org/spec/asynchronous-programming-with-coroutines.html#continuation-passing-style)

## Q13. Как тестировать value class?

```kotlin
@JvmInline
value class Age(val years: Int) {
    init { require(years in 0..150) }

    fun nextBirthday(): Age = Age(years + 1)
}

// Для тестов доступны значения -1, 0, 149, 150 и 151.
```

Выберите примеры, которые проверяют бизнес-правило на обеих границах. `Age(0)` и `Age(150)` должны создаваться, `Age(-1)` и `Age(151)` должны завершаться `IllegalArgumentException`. Для метода `nextBirthday()` важны обычное увеличение и достижение границы. В этой реализации после `Age(150)` конструирование нового значения приводит к исключению.

```kotlin
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class AgeTest {
    @Test
    fun boundaries() {
        assertEquals(0, Age(0).years)
        assertEquals(150, Age(150).years)
        assertFailsWith<IllegalArgumentException> { Age(-1) }
        assertFailsWith<IllegalArgumentException> { Age(151) }
    }

    @Test
    fun birthday() {
        assertEquals(150, Age(149).nextBirthday().years)
        assertFailsWith<IllegalArgumentException> { Age(150).nextBirthday() }
    }
}
```

Проверка сгенерированных `equals` и `hashCode` сама по себе мало говорит об инварианте. Если важна семантика равенства в прикладном контракте, тестируйте её на границе, например на ключах кеша или после десериализации.

## Q14. Когда однопольный @JvmInline value class не подходит для модели?

```text
Kotlin/JVM 2.4.10. Три независимых задачи.

A. Цена хранит сумму и ISO-код валюты как два самостоятельных компонента.
B. Название TaskHandler сокращает (Task) -> Unit. Все такие функции
   по контракту взаимозаменяемы.
C. OrderId и UserId различаются при вызове API. Библиотека принимает эти
   идентификаторы через общий интерфейс, а каталог хранит List<OrderId>.
Какая модель подходит в каждом случае и что меняет представление JVM?
```

Для A подойдёт обычный класс или `data class` с суммой и валютой. Однопольный inline-класс может завернуть существующий составной класс. Сам составной объект при этом сохраняет своё представление.

Для B достаточно `typealias TaskHandler = (Task) -> Unit`. Псевдоним сокращает запись типа. Обёртка добавила бы ограничение на взаимозаменяемость, которого здесь нет.

В C функция `describe(id: Identifier)` принимает оба типа, если `OrderId` и `UserId` реализуют `Identifier`. На этой границе компилятор проверяет принадлежность общему интерфейсу. Вызов `loadOrder(id: OrderId)` и добавление элемента в `MutableList<OrderId>` отклоняют `UserId`. Интерфейсный параметр и элементы `List<OrderId>` используют boxed-представление. Решение о производительности опирается на измерения. На границе с JPA для переносимого маппинга `@Id` используйте поддерживаемый стандартом тип. При отладке JVM учитывайте суффиксы методов и то, что значение в стеке может выглядеть как underlying-тип.

## Q15. Какие best practices при работе с value class?

```text
Kotlin/JVM 2.4.10. Доменный API получает порт и email-токен из HTTP.
Порт допустим в диапазоне 1..65535. Для учебного формата email-токена
принимается одна строка вида local@domain. Краевые пробелы убираются,
нижний регистр нужен только домену. Некорректный токен отклоняется.
Для денег в одной валюте требуется сложение с обнаружением переполнения.
Какие инварианты и контракты стоит закрепить в типах и на границе API?
```

Привязывайте обёртку к конкретному различию в модели. `Port` проверяет диапазон при обычном конструировании. Фабрика `Email.of` нормализует вход и возвращает `null` для неподходящего формата. Правило ниже описывает учебный токен и оставляет регистр локальной части без изменения.

```kotlin
@JvmInline value class Port(val value: Int) {
    init { require(value in 1..65535) }
}

@JvmInline value class Email private constructor(val value: String) {
    companion object {
        private val token = Regex("""([^@\s]+)@([^@\s]+)""")

        fun of(raw: String): Email? {
            val match = token.matchEntire(raw.trim()) ?: return null
            val (local, domain) = match.destructured
            return Email("$local@${domain.lowercase()}")
        }
    }
}

@JvmInline value class Money(val cents: Long) {
    operator fun plus(other: Money) = Money(Math.addExact(cents, other.cents))
    operator fun times(multiplier: Int) = Money(Math.multiplyExact(cents, multiplier.toLong()))
    operator fun compareTo(other: Money) = cents.compareTo(other.cents)
}
```

`Email.of(" Alice@EXAMPLE.ORG ")` даёт `Alice@example.org`, а `Email.of("Alice")` возвращает `null`. `Port(65536)` отклоняется. `Money(Long.MAX_VALUE) + Money(1)` выбрасывает `ArithmeticException`.

На входе HTTP явно вызовите фабрику и переведите отказ в ошибку запроса. Для JSON закрепите форму и проверьте round-trip. С kotlinx.serialization используйте `@Serializable` вместе с плагином компилятора и проверьте запись и чтение выбранной версией библиотеки. Если инвариант задан только фабрикой, проверьте, что фактический путь десериализации проходит через эту проверку. При необходимости переводите DTO в доменный тип явно. [Поддержка value classes в kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization/blob/v1.9.0/docs/value-classes.md)

Ниже отдельная проверка JSON-границы. Для неё добавьте `@Serializable` к объявленному выше `Port` и включите плагин kotlinx.serialization для Kotlin 2.4.10. Пример использует `kotlinx-serialization-json` 1.9.0. `Email` остаётся доменным типом, а адаптер читает JSON-строку и передаёт её той же фабрике, которая проверяет обычный ввод.

```kotlin
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// В этом примере замените предыдущее объявление Port на это.
@Serializable
@JvmInline value class Port(val value: Int) {
    init { require(value in 1..65535) }
}

fun readPortJson(raw: String): Port =
    Json.decodeFromString(Port.serializer(), raw)

fun readEmailJson(raw: String): Email =
    requireNotNull(Email.of(Json.decodeFromString<String>(raw)))

fun main() {
    check(Json.encodeToString(Port.serializer(), Port(443)) == "443")
    check(readPortJson("443") == Port(443))
    check(runCatching { readPortJson("0") }.exceptionOrNull() is IllegalArgumentException)
    check(runCatching { readPortJson("65536") }.exceptionOrNull() is IllegalArgumentException)

    check(readEmailJson("""" Alice@EXAMPLE.ORG """").value == "Alice@example.org")
    check(runCatching { readEmailJson(""""Alice"""") }.exceptionOrNull() is IllegalArgumentException)
}
```

## See also

- [Kotlin](kotlin-interview.md) — основы языка, classes, data classes
- [Kotlin Sealed Classes](kotlin-sealed-classes-interview.md) — sealed + value classes для ADT
- [Java Records](../java/java-records-interview.md) (объектные носители данных Java)
- [Kotlin Serialization](kotlin-serialization-interview.md) — сериализация value classes
- [Kotlin/Java Interop](kotlin-interop-java-interview.md) — как value classes выглядят из Java
- [Kotlin Collections](kotlin-collections-interview.md) — value classes в коллекциях (boxing penalty)
- [Kotlin Coroutines](kotlin-coroutines-interview.md) (suspend-функции и корутины)
- [Kotlin + Spring](kotlin-spring-interview.md) — value classes как request/response DTO
- [Domain-Driven Design](../../architecture/ddd-interview.md) — value objects паттерн
- [Java Generics](../java/java-generics-interview.md) — boxing при generic params
