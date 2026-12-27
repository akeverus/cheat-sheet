---
title: "Вопросы на собеседовании: Тестирование на Kotlin (MockK, Kotest)"
description: "Мокинг через MockK, спецификации и matchers Kotest, property-based и data-driven тесты, тестирование корутин и Flow, JUnit 5 и Testcontainers для Kotlin"
tags:
  - interview
  - programming-languages
  - kotlin-testing
type: "interview"
difficulty: "intermediate"
aliases:
  - "Тестирование на Kotlin (MockK, Kotest) interview"
  - "Тестирование на Kotlin (MockK, Kotest) собеседование"
  - "Тестирование на Kotlin (MockK, Kotest) вопросы"
related:
  - "[[kotlin-testing]]"
updated: "2026-12-13"
---

# Вопросы на собеседовании: `Тестирование на Kotlin (MockK, Kotest)`

Тестовый стек Kotlin учитывает классы `final` по умолчанию, корутины, `suspend`-функции, top-level и extension-функции. MockK предлагает для них отдельный Kotlin API, а Kotest — стили спецификаций, matchers и property-based тесты. Mockito 5 тоже умеет мокать `final`-классы; выбор инструмента зависит от нужных операций и состава проекта.

Дата последнего обновления: 2026-12-13

## Полезные ссылки

### Официальная документация

- [MockK](https://mockk.io/) — официальный сайт и справочник по API мокинга
- [Mockito](https://github.com/mockito/mockito/blob/main/README.md) и [Mockito-Kotlin](https://github.com/mockito/mockito-kotlin) — inline mock maker и Kotlin API
- [Kotest](https://kotest.io/) — документация фреймворка: стили, matchers, property testing
- [kotlinx-coroutines-test](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/) — `runTest`, `TestDispatcher`, виртуальное время
- [Turbine](https://github.com/cashapp/turbine) — библиотека для тестирования `Flow`
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/) — `@TestInstance`, жизненный цикл, расширения
- [Testcontainers JUnit 5](https://java.testcontainers.org/test_framework_integration/junit_5/) — static и instance контейнеры
- [Baeldung: Тестирование на Kotlin (MockK, Kotest)](https://www.baeldung.com/kotlin/mockk) — туториал

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**MockK: основы мокинга**
- [Q1. (!) Чем API MockK удобен для Kotlin и что уже умеет Mockito 5](#q1--чем-api-mockk-удобен-для-kotlin-и-что-уже-умеет-mockito-5)
- [Q2. Как работают every / returns / verify в MockK](#q2-как-работают-every--returns--verify-в-mockk)
- [Q3. Что такое relaxed mock и когда он нужен](#q3-что-такое-relaxed-mock-и-когда-он-нужен)
- [Q4. Что делает spyk и чем спай отличается от мока](#q4-что-делает-spyk-и-чем-спай-отличается-от-мока)
- [Q5. (!) Как захватывать аргументы через slot и capture](#q5--как-захватывать-аргументы-через-slot-и-capture)

**MockK: продвинутое**
- [Q6. (!) Как мокать suspend-функции через coEvery и coVerify](#q6--как-мокать-suspend-функции-через-coevery-и-coverify)
- [Q7. Как подключить MockKExtension в JUnit 5](#q7-как-подключить-mockkextension-в-junit-5)
- [Q8. (!) Почему MockK и Mockito 5 могут мокать final-классы Kotlin](#q8--почему-mockk-и-mockito-5-могут-мокать-final-классы-kotlin)
- [Q9. Как мокать top-level, module-wide extension и Java static функции на JVM](#q9-как-мокать-top-level-module-wide-extension-и-java-static-функции-на-jvm)
- [Q10. В чём разница clearAllMocks, unmockkAll и confirmVerified](#q10-в-чём-разница-clearallmocks-unmockkall-и-confirmverified)

**Kotest: спецификации и matchers**
- [Q11. (!) Какие стили спецификаций есть в Kotest и чем они различаются](#q11--какие-стили-спецификаций-есть-в-kotest-и-чем-они-различаются)
- [Q12. Как устроены matchers Kotest (shouldBe, shouldThrow)](#q12-как-устроены-matchers-kotest-shouldbe-shouldthrow)
- [Q13. (!) Что такое property-based testing и как его делать через checkAll и Arb](#q13--что-такое-property-based-testing-и-как-его-делать-через-checkall-и-arb)
- [Q14. Как писать data-driven тесты через withData](#q14-как-писать-data-driven-тесты-через-withdata)
- [Q15. Какие lifecycle hooks есть в Kotest](#q15-какие-lifecycle-hooks-есть-в-kotest)
- [Q16. Какие возможности Kotest добавляет поверх запуска через JUnit Platform](#q16-какие-возможности-kotest-добавляет-поверх-запуска-через-junit-platform)

**JUnit 5 и тестирование асинхронного кода**
- [Q17. Что даёт kotlin.test и assertFailsWith](#q17-что-даёт-kotlintest-и-assertfailswith)
- [Q18. (!) Как тестировать корутины через runTest и TestDispatcher](#q18--как-тестировать-корутины-через-runtest-и-testdispatcher)
- [Q19. (!) Как тестировать Flow с помощью Turbine](#q19--как-тестировать-flow-с-помощью-turbine)
- [Q20. Как использовать Testcontainers в Kotlin-тестах](#q20-как-использовать-testcontainers-в-kotlin-тестах)

## Q1. (!) Чем API MockK удобен для Kotlin и что уже умеет Mockito 5

```text
JVM, MockK 1.14.6 и Mockito 5 с inline mock maker.
Сервис вызывает suspend-метод репозитория, Kotlin object и функцию уровня файла.
Сравните, чем можно подменить эти зависимости и обычный final-класс.
```

`MockK` даёт отдельные операции для Kotlin-кода: `coEvery` и `coVerify` для `suspend`-методов, `mockkObject` для `object`, `mockkStatic` для top-level и module-wide extension-функций. Его DSL использует `every { } returns` и `verify { }`.

Mockito 5 по умолчанию использует inline mock maker и умеет мокать `final`-классы. Mockito также поддерживает статические моки через `mockStatic`; Kotlin-обёртка Mockito-Kotlin поддерживает сценарии с `suspend`-методами. Поэтому сравнивать библиотеки стоит по нужному API, а не по прежнему ограничению на `final`.

```kotlin
data class User(val id: Int, val name: String)
interface UserRepository {
    fun findById(id: Int): User
}
class UserService(private val repo: UserRepository) {
    fun getName(id: Int) = repo.findById(id).name
}

val repo = mockk<UserRepository>()
every { repo.findById(1) } returns User(1, "Алиса")

val service = UserService(repo)
assertEquals("Алиса", service.getName(1))

verify { repo.findById(1) }
```

| Критерий | MockK | Mockito |
|----------|-------|---------|
| `final`-классы | поддерживаются | поддерживаются с inline mock maker по умолчанию в v5 |
| `suspend`-функции | отдельный API `coEvery` / `coVerify` | возможны через Mockito-Kotlin |
| top-level / module-wide extension | `mockkStatic` | статические методы можно мокать через `mockStatic` |
| `object` (синглтоны) | `mockkObject` | отдельного одноимённого API нет |
| DSL | `every { } returns` | API Mockito-Kotlin, в Java API `when` требует бэктиков |

**Итог:** MockK удобен специализированным Kotlin API. Mockito 5 уже поддерживает `final`-классы и статические моки, а Mockito-Kotlin — сценарии с корутинами.

## Q2. Как работают every / returns / verify в MockK

```text
MockK 1.14.6. calc.add(2, 3) возвращает 5, calc.divide с нулём бросает исключение.
Тестируемый код один раз вызывает calc.add(2, 3) и ни разу calc.reset().
Как задать ответы и проверить именно эти два факта о вызовах?
```

`MockK` строит работу вокруг двух фаз: настройка заглушек (stubbing) и проверка вызовов (verification).

- `every { ... }` открывает блок настройки поведения. Внутри лямбды вызывается мокаемый метод.
- `returns` / `returnsMany` / `throws` / `answers` задают, что вернуть. `returnsMany` отдаёт значения по очереди, `answers` вычисляет ответ динамически.
- `verify { ... }` проверяет, что метод действительно вызывался. Можно ограничить кратность.

```kotlin
interface Calculator {
    fun add(a: Int, b: Int): Int
    fun divide(a: Int, b: Int): Int
    fun next(): Int
    fun reset()
}

val calc = mockk<Calculator>()

every { calc.add(2, 3) } returns 5
every { calc.divide(any(), 0) } throws ArithmeticException()
every { calc.next() } returnsMany listOf(1, 2, 3)

check(calc.add(2, 3) == 5)
check(listOf(calc.next(), calc.next()) == listOf(1, 2))

// проверки
verify { calc.add(2, 3) }                 // хотя бы раз
verify(exactly = 1) { calc.add(2, 3) }    // ровно один раз
verify(exactly = 0) { calc.reset() }      // не вызывался
verify(atLeast = 2) { calc.next() }       // минимум два раза
verifyOrder { calc.add(2, 3); calc.next() } // в этом порядке
```

Матчеры аргументов: `any()`, `eq(value)`, `range(...)`, `match { it > 0 }`. MockK разрешает смешивать обычные аргументы и матчеры в одном вызове: обычное значение сопоставляется через `eq()`. Например, `calc.divide(any(), 0)` в примере выше — допустимый вызов.

**Подвох:** для не-relaxed мока вызов метода, у которого нет `every`, бросит исключение `MockKException: no answer found`. Это намеренно: тест падает, если код пошёл неожиданным путём.

## Q3. Что такое relaxed mock и когда он нужен

```text
MockK 1.14.6. У зависимости есть record(key): Unit и count(key): Int.
Ни один метод заранее не настроен. Сервис сначала вызывает record("load"),
затем count("load"). Сравните relaxed = true и relaxUnitFun = true.
```

Relaxed mock не требует описывать поведение каждого метода. На незастабленные вызовы он возвращает значения по умолчанию; для подходящих объектных типов может создать вложенный мок. Для generic-методов возможны ограничения и `ClassCastException`, поэтому нужное поведение лучше стабить явно.

Создание:

```kotlin
val repo = mockk<UserRepository>(relaxed = true)
// нужные возвращаемые значения лучше стабить явно

// relaxUnitFun — мягкий вариант: дефолты только для Unit-функций
val logger = mockk<Logger>(relaxUnitFun = true)
logger.info("сообщение") // ок, метод возвращает Unit
```

Когда применять:

- Когда у зависимости много методов, а вас интересует поведение лишь пары из них — лишний `every` зашумляет тест.
- `relaxUnitFun = true` хорош для логгеров и прочих `Unit`-сайд-эффектов: их не надо стабить, но возвращающие значения методы по-прежнему требуют явного `every`.

**Trade-off:** полный `relaxed = true` снижает строгость теста. Если код вызовет «забытый» метод, тест не упадёт, а молча получит дефолт — баг можно проглядеть. Поэтому строгие моки (без `relaxed`) предпочтительнее, а `relaxUnitFun` — разумный компромисс.

## Q4. Что делает spyk и чем спай отличается от мока

```kotlin
class Counter(var value: Int) {
    fun next(): Int = ++value
    fun label(): String = "value=$value"
}
val original = Counter(10)
val spy = spyk(original)
// MockK 1.14.6. Что изменится после spy.next(), если стаба для next нет?
// Можно ли отдельно подменить label() и что покажет original.value?
```

`spyk(original)` в MockK 1.14.6 создаёт копию переданного объекта.
Незастабленный вызов использует реальную реализацию на спае.
Поля при копировании могут продолжать ссылаться на общие изменяемые объекты.

```kotlin
class Counter(var value: Int) {
    fun next(): Int = ++value
    fun label(): String = "value=$value"
}

val original = Counter(10)
val spy = spyk(original)
check(spy.next() == 11)
check(original.value == 10)

every { spy.label() } returns "fixed"
check(spy.label() == "fixed")
verify(exactly = 1) { spy.label() }
```

Обычный строгий `mockk<Counter>()` требует явного ответа. Стаб
`answers { callOriginal() }` вызывает оригинал при обращении к
настроенному методу. Вызов незастабленного метода спая тоже может
выполнить настоящий побочный эффект. Для `suspend`-методов спая
у MockK есть известное ограничение.
[MockK 1.14.6, spy](https://github.com/mockk/mockk/blob/1.14.6/README.md#spy)

## Q5. (!) Как захватывать аргументы через slot и capture

```text
MockK 1.14.6. register дважды вызывает save(user: User) с новыми объектами.
У первого User email = "a@example.org", у второго "b@example.org".
Нужно отдельно проверить поля последнего вызова и восстановить порядок обоих.
```

`slot` и `capture` нужны, когда надо проверить не сам факт вызова, а именно те аргументы, с которыми метод вызвали — особенно если аргумент собирается внутри тестируемого кода.

```kotlin
val repo = mockk<UserRepository>(relaxed = true)
val service = UserService(repo)

val slot = slot<User>() // слот для одного захваченного значения
every { repo.save(capture(slot)) } returns Unit

service.register("Алиса", "alice@example.com")

// проверяем, что собрал тестируемый код
assertEquals("Алиса", slot.captured.name)
assertTrue(slot.captured.email.contains("@"))
```

Для нескольких вызовов используют `mutableListOf` и `capture(list)`:

```kotlin
val events = mutableListOf<Event>()
every { publisher.publish(capture(events)) } returns Unit

service.process()

assertEquals(3, events.size)
assertEquals("created", events.first().type)
```

Нюансы:

- `slot.captured` хранит значение последнего захваченного вызова; для истории берите список.
- `capture` работает и внутри `coEvery` для `suspend`-функций.
- Альтернатива захвату — матчер `match { it.name == "Алиса" }` прямо в `verify`. Слот удобнее, когда нужно несколько ассертов по одному аргументу.

**Итог:** слот превращает мок из «проверки факта вызова» в «проверку содержимого аргумента» — это мост между mock-стилем и assertion-стилем.

`captureNullable` позволяет захватить nullable-аргумент. Захват сохраняет ссылку. Для проверки состояния изменяемого объекта на момент вызова сделайте копию прямо в `answers`.

## Q6. (!) Как мокать suspend-функции через coEvery и coVerify

```text
MockK 1.14.6. У репозитория suspend fun fetchUser(id: Int): User.
У сервиса suspend fun loadName(id: Int): String.
Тест напрямую вызывает service.loadName(1). Сервис один раз обращается к fetchUser(1).
Как настроить имя "Алиса" и проверить ровно один suspend-вызов?
```

`suspend`-функции нельзя вызывать вне корутины, поэтому обычные `every` / `verify` для них не годятся. MockK даёт co-префиксные аналоги, которые открывают корутинный контекст внутри блока.

```kotlin
data class User(val id: Int, val name: String)
interface UserRepository {
    suspend fun fetchUser(id: Int): User
    suspend fun fetchAll(): List<User>
}
class UserService(private val repo: UserRepository) {
    suspend fun loadName(id: Int) = repo.fetchUser(id).name
}

val repo = mockk<UserRepository>()

coEvery { repo.fetchUser(1) } returns User(1, "Алиса")
coEvery { repo.fetchAll() } throws IOException("сеть недоступна")

runTest {
    val service = UserService(repo)
    val name = service.loadName(1) // внутри вызывает suspend fetchUser

    assertEquals("Алиса", name)
    val error = kotlin.test.assertFailsWith<IOException> { repo.fetchAll() }
    assertEquals("сеть недоступна", error.message)
}

coVerify { repo.fetchUser(1) }
coVerify(exactly = 1) { repo.fetchAll() }
```

Соответствие функций:

| Обычная | Для `suspend` |
|---------|---------------|
| `every` | `coEvery` |
| `verify` | `coVerify` |
| `verifyOrder` | `coVerifyOrder` |
| `answers` | `coAnswers` |

Обычные `every` / `verify` не предоставляют suspend-контекст для прямой записи такого вызова. `coEvery` задаёт ответ мока, а `runTest` управляет исполнением теста. Проверка `fetchAll` здесь обращается прямо к зависимости. Чтобы проверить обработку ошибки в SUT, вызовите его публичный метод.

## Q7. Как подключить MockKExtension в JUnit 5

```text
JUnit Jupiter, MockK 1.14.6. В классе два теста и lateinit-поле с @MockK.
Сравните обычный PER_METHOD и явно заданный PER_CLASS. Подмены глобальные,
тесты последовательные, KeepMocks и RequireParallelTesting выключены.
Как инициализировать поле и когда расширение вызовет очистку?
```

`MockKExtension` инициализирует моки по аннотациям при подготовке экземпляра теста. Время очистки зависит от жизненного цикла экземпляра и версии расширения.

```kotlin
@ExtendWith(MockKExtension::class)
class UserServiceTest {

    @MockK
    lateinit var repo: UserRepository       // строгий мок

    @RelaxedMockK
    lateinit var logger: Logger             // relaxed-мок

    @MockK(relaxUnitFun = true)
    lateinit var metrics: Metrics           // дефолты только для Unit-функций

    @InjectMockKs
    lateinit var service: UserService       // моки внедряются в SUT

    @Test
    fun `возвращает имя пользователя`() {
        every { repo.findById(1) } returns User(1, "Алиса")
        assertEquals("Алиса", service.getName(1))
    }
}
```

Что даёт расширение:

- Аннотации `@MockK`, `@RelaxedMockK`, `@SpyK`, `@InjectMockKs` вместо ручного `mockk<>()` в `@BeforeEach`.
- Моки можно объявлять и как параметры тест-функций.
- В MockK 1.14.6 с `PER_METHOD` расширение вызывает `unmockkAll` и `clearAllMocks` в `afterEach`. При `PER_CLASS` это происходит в `afterAll`.
- `@MockKExtension.KeepMocks` и `@MockKExtension.RequireParallelTesting` в этой версии выключают оба автоматических глобальных сброса. Для параллельных тестов всё равно нужно исключить одновременную подмену одного владельца.

`MockKAnnotations.init(this)` может заменить автоматическую инициализацию. Тогда очистку глобальных подмен организует тест.
[Исходник MockKExtension 1.14.6](https://github.com/mockk/mockk/blob/1.14.6/modules/mockk/src/jvmMain/kotlin/io/mockk/junit5/MockKExtension.kt)

## Q8. (!) Почему MockK и Mockito 5 могут мокать final-классы Kotlin

```text
Kotlin/JVM. class PaymentGateway { fun charge(amount: Int): Boolean = amount > 0 }
Класс и метод объявлены без open. JVM разрешает агента, в Mockito 5 настройки
mock maker не переопределены. Как MockK и Mockito могут подменить charge?
```

В Kotlin классы и методы по умолчанию `final` — чтобы сделать класс наследуемым, нужно явно писать `open`. Это сознательное решение языка (предпочтение композиции наследованию), но оно ломает классический мокинг.

Mockito исторически мокал через генерацию подкласса в рантайме. Подкласс нельзя создать от `final`-класса, поэтому в Mockito 4.x требовалось отдельно включить inline mock maker, например через `mockito-inline`. Начиная с Mockito 5 inline mock maker используется в `mockito-core` по умолчанию.

В JVM-сценарии MockK использует инструментацию. Обычный пользовательский `final`-класс можно мокать без `open`, если тестовая JVM разрешает агента. У Mockito 5 это делает встроенный inline mock maker. При явном выборе subclass mock maker ограничение на `final` сохраняется.

```kotlin
class PaymentGateway {            // final по умолчанию
    fun charge(amount: Int): Boolean = TODO()
}

val gateway = mockk<PaymentGateway>()        // MockK — ок
every { gateway.charge(100) } returns true   // работает без open
```

В Mockito 4.x для такого класса требовалось включить inline mock maker. Mockito 5 использует его по умолчанию, поэтому тоже может мокать `PaymentGateway` без `open`.

**Итог:** оба инструмента могут мокать финальные классы с помощью инструментации байткода; в Mockito 5 inline mock maker включён по умолчанию.

## Q9. Как мокать top-level, module-wide extension и Java static функции на JVM?

```kotlin
// Kotlin/JVM, MockK 1.14.6. Labels.kt:
@file:JvmName("Labels")
package demo

fun banner() = "prod"
fun String.decorate() = "[$this]"
// В том же тесте нужен также статический JavaClock.now().
// Все вызовы обычные, без inline. Как подменить их, сохранить оба стаба из
// Labels.kt и восстановить реализации даже при падении теста?
```

Top-level функции и extension уровня файла компилируются в статические
методы на JVM. Extension передаёт объект-получатель обычным аргументом.
Владелец метода зависит от файла, `@file:JvmName` и организации multifile-класса.
Если inline-вызов уже развёрнут в вызывающем коде, статического вызова
для перехвата в этом месте нет.

```kotlin
@file:JvmName("Labels")
package demo

fun banner() = "prod"
fun String.decorate() = "[$this]"
```

```kotlin
mockkStatic("demo.Labels") {
    every { banner() } returns "test"
    every { "x".decorate() } returns "{x}"
    check(banner() == "test")
    check("x".decorate() == "{x}")
}
check(banner() == "prod")
check("x".decorate() == "[x]")
```

Вместо имени класса можно дать ссылку `::banner` или `String::decorate`.
Граница подмены проходит по классу. Повторный `mockkStatic` для того же
владельца очищает предыдущие стабы в этом классе. Отдельный вызов для
`String::decorate` поэтому может сбросить `banner`.

Extension-член вызывает метод владельца. Создайте мок нужного экземпляра
класса и настройте вызов в его области, например `with(ext) { every {
"x".decorate() } returns "{x}" }`. Для extension-члена синглтона
`object Ext` сначала вызовите `mockkObject(Ext)`.

Для статического Java-метода укажите класс-владелец. Здесь исходный
`JavaClock.now()` возвращает `10L`.

```kotlin
mockkStatic(JavaClock::class) {
    every { JavaClock.now() } returns 20L
    check(JavaClock.now() == 20L)
}
check(JavaClock.now() == 10L)
```

Scoped-блок снимает подмену и при исключении. Он ограничивает время жизни
подмены, но параллельный тест на той же JVM всё ещё может её увидеть.
Mockito `mockStatic` действует в потоке, где был создан, и требует закрыть
`MockedStatic`. Такой мок не переносится автоматически с корутиной на другой поток.
[MockK 1.14.6, extension-функции](https://github.com/mockk/mockk/blob/1.14.6/README.md#extension-functions) и
[Mockito 5.12.0, MockedStatic](https://github.com/mockito/mockito/blob/v5.12.0/src/main/java/org/mockito/MockedStatic.java).

## Q10. В чём разница clearAllMocks, unmockkAll и confirmVerified

```text
MockK 1.14.6. repo.load(7) застаблен, затем после load был вызван invalidate(7).
Тест проверил только load. Отдельно установлен статический мок функции banner.
Что проверит пропущенный вызов, что очистит стабы и что снимет саму подмену?
```

Три функции с похожими именами решают разные задачи — на собеседовании любят про это спросить.

| Функция | Что делает |
|---------|-----------|
| `clearAllMocks()` | сбрасывает у моков застабленное поведение и историю вызовов, но объект остаётся моком |
| `unmockkAll()` | снимает глобальные моки (`mockkStatic`, `mockkObject`), возвращая настоящие реализации |
| `confirmVerified(mock)` | проверяет, что все вызовы мока были покрыты `verify` (нет «забытых») |

```kotlin
interface Repository {
    fun load(id: Int): String
    fun invalidate(id: Int)
}

val repo = mockk<Repository>(relaxUnitFun = true)
every { repo.load(7) } returns "cached"
check(repo.load(7) == "cached")
repo.invalidate(7)

verify(exactly = 1) { repo.load(7) }
check(runCatching { confirmVerified(repo) }.exceptionOrNull() is AssertionError)
verify(exactly = 1) { repo.invalidate(7) }
confirmVerified(repo, clear = true)
verify(exactly = 0) { repo.load(7) }
check(repo.load(7) == "cached")
```

Ключевое различие: `clearAllMocks` работает с *состоянием* моков (поведение/история), а `unmockkAll` — с *самим фактом* подмены глобальных функций и объектов. После `mockkStatic`/`mockkObject` нужен именно `unmockkAll` (или точечный `unmockk*`), потому что `clearAllMocks` глобальную подмену не снимет.

`confirmVerified` усиливает строгость: вместе с `verify` он гарантирует, что тест описал *все* взаимодействия с моком, а не только удобные.

Вызов `unmockkAll()` охватывает также подмену конструкторов.
`clearAllMocks(currentThreadOnly = true)` с 1.13.12 ограничивает очистку
моками, созданными в текущем потоке. Это фильтр очистки и он не изолирует
глобальные подмены. С 1.14.6 `confirmVerified(repo, clear = true)` после
успешной проверки очищает историю и отметки верификации, сохраняя стабы.
[MockK 1.14.6](https://github.com/mockk/mockk/blob/1.14.6/README.md#verification-confirmation)

## Q11. (!) Какие стили спецификаций есть в Kotest и чем они различаются

```text
Kotest 6.0. Для проверки калькулятора одному проекту нужен плоский список
коротких тестов, другому нужны вложенные группы, третьему сценарии
«дано / когда / тогда». Как язык объявления тестов отвечает этим требованиям?
```

В Kotest 6.0 стили используют общий движок и matchers. DSL различаются по способу объявления тестов и вложенных контейнеров. Например, `StringSpec` даёт плоский список, а `FunSpec` позволяет группировать тесты через `context`. `BehaviorSpec` задаёт структуру `given / when / then`.

```kotlin
// StringSpec — минимум синтаксиса: строка + лямбда
class CalcStringSpec : StringSpec({
    "1 + 2 должно быть 3" { (1 + 2) shouldBe 3 }
})

// FunSpec — тесты через функцию test("...")
class CalcFunSpec : FunSpec({
    test("сложение") { (1 + 2) shouldBe 3 }
    context("группа") { test("ещё один") { true shouldBe true } }
})

// ShouldSpec — как FunSpec, но ключевое слово should
class CalcShouldSpec : ShouldSpec({
    should("складывать числа") { (1 + 2) shouldBe 3 }
})

// BehaviorSpec — BDD: given / when / then
class CalcBehaviorSpec : BehaviorSpec({
    given("калькулятор") {
        `when`("складываем 1 и 2") {
            then("получаем 3") { (1 + 2) shouldBe 3 }
        }
    }
})

// DescribeSpec — BDD в стиле describe / it / context (как Jest/RSpec)
class CalcDescribeSpec : DescribeSpec({
    describe("сложение") {
        it("даёт 3 для 1 и 2") { (1 + 2) shouldBe 3 }
    }
})
```

Краткий ориентир по выбору:

| Стиль | Когда удобен |
|-------|--------------|
| `StringSpec` | простые unit-тесты, минимум церемоний |
| `FunSpec` | привычно тем, кто шёл от JUnit/ScalaTest |
| `ShouldSpec` | читаемые «should …» формулировки |
| `BehaviorSpec` | BDD given/when/then, общение с аналитиками |
| `DescribeSpec` | команды с опытом Jest/RSpec/Mocha |

**Итог:** стиль выбирают под культуру команды; внутри проекта лучше держаться одного, чтобы тесты выглядели единообразно.

## Q12. Как устроены matchers Kotest (shouldBe, shouldThrow)

```text
Kotest 6.0. parseAge("-5") бросает IllegalArgumentException с сообщением
"Возраст не может быть отрицательным". parseAge("18") возвращает число 18.
Нужно проверить и обычный результат, и тип и сообщение ошибки.
```

`Kotest` поставляет богатую библиотеку matchers — это инфикс-функции и расширения, читаемые как естественный язык. Их можно использовать даже без фреймворка Kotest, отдельно от JUnit.

```kotlin
// равенство и базовые проверки
result shouldBe 42
result shouldNotBe null
name.shouldStartWith("Ал")
list shouldHaveSize 3
list shouldContain "Алиса"
value.shouldBeInstanceOf<User>()

// числа, диапазоны
score shouldBeGreaterThan 0
ratio.shouldBeBetween(0.0, 1.0, 0.001)

// исключения — shouldThrow возвращает само исключение
val ex = shouldThrow<IllegalArgumentException> {
    parseAge("-5")
}
ex.message shouldBe "Возраст не может быть отрицательным"

// shouldThrowAny — любое исключение; shouldNotThrowAny — что код не падает
shouldNotThrowAny { service.healthCheck() }
```

Особенности:

- Matchers составляются цепочками и группируются через `assertSoftly { ... }` — тогда тест собирает все провалившиеся проверки сразу, а не падает на первой.
- Сообщения об ошибках информативны: показывают expected/actual в человекочитаемом виде.
- Есть тематические модули matchers: для коллекций, строк, дат, JSON и т.д.

`shouldThrow<T>` лучше try/catch: он одновременно проверяет тип исключения и возвращает объект для дальнейших ассертов по сообщению или полям.

В Kotest 6.0 `shouldThrow<T>` допускает подтип `T`. Для точного класса есть `shouldThrowExactly<T>`. [Исключения в Kotest 6.0](https://kotest.io/docs/6.0/framework/exceptions.html)

## Q13. (!) Что такое property-based testing и как его делать через checkAll и Arb

```text
Kotest 6.0. Проверяем разворот списка: повторный разворот должен дать исходный.
Нужны списки разной длины со случайными значениями и воспроизводимый
контрпример при провале. Как задать входы и что делает раннер после сбоя?
```

Property-based testing (PBT) проверяет не отдельные примеры, а *свойства*, которые должны выполняться для множества случайно сгенерированных входов. Вместо «для 2 и 3 функция вернёт 5» формулируется «для любых a и b сложение коммутативно».

В Kotest этим занимаются `forAll` (свойство возвращает `Boolean`) и `checkAll` (внутри обычные ассерты), а данные поставляют генераторы `Arb` (arbitrary).

```kotlin
class AdditionSpec : StringSpec({

    "сложение коммутативно" {
        checkAll(Arb.int(), Arb.int()) { a, b ->
            (a + b) shouldBe (b + a)
        }
    }

    "длина конкатенации = сумме длин" {
        checkAll(Arb.string(), Arb.string()) { s1, s2 ->
            (s1 + s2).length shouldBe (s1.length + s2.length)
        }
    }

    // forAll возвращает Boolean
    "абсолют неотрицателен" {
        forAll(Arb.int()) { n -> abs(n.toLong()) >= 0 }
    }
})
```

Что важно знать:

- По умолчанию каждый property-тест прогоняется на 1000 сгенерированных примеров.
- `Arb` имеет фабрики: `Arb.int(2..10)`, `Arb.string()`, `Arb.list(Arb.int())`, `Arb.enum<Color>()`, плюс комбинаторы `map`, `filter`, `bind`.
- При провале Kotest пробует уменьшать вход с помощью shrinker генератора, сохраняя нарушение свойства. Цель состоит в более простом контрпримере. Глобальный минимум не гарантируется. Для повторного прогона полезны seed, контрпример и та же конфигурация генераторов.

**Trade-off:** PBT хорош для алгоритмов, парсеров, сериализации (round-trip), инвариантов. Он не заменяет example-based тесты для конкретных бизнес-кейсов и сложнее в отладке флака из-за случайности (для воспроизводимости фиксируют seed).

Для `abs(n) >= 0` на всех `Int` контрпримером служит `Int.MIN_VALUE`. Его модуль не помещается в `Int`. Пример с `n.toLong()` расширяет число до вычисления модуля.

## Q14. Как писать data-driven тесты через withData

```text
Kotest 6.0. У одной проверки три строки: ("a@b", true), ("ab", false),
("", false). Требуется отдельное имя и результат каждой строки в отчёте,
даже если в первой строке проверка упала. Как зарегистрировать сценарии?
```

Data-driven (table-driven) тесты прогоняют один и тот же сценарий на наборе фиксированных входных данных. В Kotest это `withData` — каждый элемент превращается в отдельный тест с собственным результатом в отчёте.

```kotlin
class IsEvenSpec : FunSpec({

    context("чётность чисел") {
        withData(2, 4, 6, 100) { n ->
            (n % 2 == 0) shouldBe true
        }
    }

    // с явными именами кейсов через map
    context("валидация email") {
        withData(
            mapOf(
                "обычный"        to ("a@b.com" to true),
                "без собаки"     to ("ab.com" to false),
                "пустой"         to ("" to false),
            )
        ) { (email, expected) ->
            email.contains('@') shouldBe expected
        }
    }
})
```

Отличия от обычного цикла `forEach` внутри одного теста:

- Каждый кейс — отдельный узел в отчёте: видно, какой именно вход упал, остальные продолжают выполняться.
- Имена кейсов берутся из ключей `map` или из data-класса (можно настроить через `withData(nameFn = ...)`).
- Аналог JUnit 5 `@ParameterizedTest`, но без аннотаций и провайдеров аргументов — всё в коде теста.

**Итог:** `withData` устраняет копипасту похожих тестов и даёт гранулярную отчётность, в отличие от `forEach`, который падает на первом же неверном кейсе и скрывает остальные.

`withData` регистрируют на уровне спеки или контейнера. Второй пример проверяет учебный предикат с символом `@`. Полноценная проверка email требует отдельного контракта. В `FunSpecContainerScope` Kotest 6.0.0 строки этого `withData` представлены
отдельными узлами `context`. Хуки листовых `test` для них не вызываются.
[Реализация withData для FunSpec 6.0.0](https://github.com/kotest/kotest/blob/v6.0.0/kotest-framework/kotest-framework-engine/src/commonMain/kotlin/io/kotest/datatest/funSpecContainerScope.kt) и
[документация data-driven тестов](https://kotest.io/docs/6.0/framework/datatesting/data-driven-testing.html).

## Q15. Какие lifecycle hooks есть в Kotest

```text
Kotest 6.0.0, FunSpec, SingleInstance, последовательный запуск. В спеке два
корневых context. В первом два активных test, во втором один. Все три листа
обычные, без withData. Оба контейнера и все листья должны видеть один общий
открытый ресурс. Открытие и закрытие считают на экземпляр спеки, сброс
состояния нужен перед телом каждого листа. Журнал регистрирует вход каждого
контейнера и листа. Какие хуки отвечают за эти действия?

Отдельно рассмотрите один лист с единственным checkAll. В успешном прогоне
проверено три набора данных. Метки A обрамляют проверку каждого набора. Ресурс B
должен оставаться открытым от начала checkAll до его завершения, включая
выход при ошибке. Где привязать действия A и ресурс B?
```

Хуки Kotest охватывают экземпляр спеки, контейнеры и листовые тесты. В `SingleInstance` `beforeSpec` и `afterSpec` открывают и закрывают общий ресурс один раз для этой спеки. `beforeEach` и `afterEach` работают на каждом выполненном листе, `beforeContainer` и `afterContainer` работают на каждом выполненном контейнере. `beforeTest` и `beforeAny` видят оба типа узлов. Парные хуки `afterTest` и `afterAny` также получают результат выполнения узла. Отключённые узлы эти хуки пропускают. При `InstancePerRoot` пара `beforeSpec` и `afterSpec` относится к каждому выполняемому экземпляру отдельно. [Хуки Kotest 6.0](https://kotest.io/docs/6.0/framework/lifecycle-hooks.html)

```kotlin
import io.kotest.core.spec.style.FunSpec

class RepoSpec : FunSpec({
    val journal = mutableListOf<String>()

    beforeSpec { journal += "open" }
    beforeEach { journal += "reset" }
    beforeTest { journal += "enter:${it.name.name}" }
    afterTest { (testCase, result) ->
        println("${testCase.name.name}: $result")
    }
    afterSpec {
        journal += "close"
        check(journal == listOf(
            "open", "enter:first", "reset", "enter:two", "reset", "enter:three",
            "enter:second", "reset", "enter:four", "close"
        ))
    }

    context("first") {
        test("two") {}
        test("three") {}
    }
    context("second") {
        test("four") {}
    }
})
```

На этой трассе получаем одно открытие, три сброса, пять записей о входе и одно закрытие. Если перенести открытие в `beforeContainer`, оно произойдёт два раза. В Kotest 6.0.0 `beforeEach` выполняется раньше `beforeTest` для того же листа. Как и в Q14, строки `withData(Map)` внутри `FunSpecContainerScope` в этой версии образуют дочерние контейнеры. Их увидит `beforeTest`, а листовой `beforeEach` для них не запустится. Переиспользуемые хуки можно оформить как слушатели и расширения. [Диспетчеризация хуков в Kotest 6.0.0](https://github.com/kotest/kotest/blob/v6.0.0/kotest-framework/kotest-framework-engine/src/commonMain/kotlin/io/kotest/engine/test/TestExtensions.kt#L53-L105)

Внутри одного листа `checkAll` оценивает свойство на нескольких наборах. Вокруг успешных итераций можно регистрировать действия через `PropTestListener.beforeTest()` и `afterTest()`, передав слушатель в `PropTestConfig`. Эти методы относятся к property-циклу. Одноимённые хуки `FunSpec` относятся к узлам дерева тестов. В Kotest 6.0.0 `beforeProperty { … }` и `afterProperty { … }` недоступны как хуки DSL `FunSpec`. Для ресурса на весь `checkAll` открываем его перед вызовом и освобождаем в `finally`. [PropTestListener в Kotest 6.0](https://kotest.io/docs/6.0/proptest/property-test-config.html#proptestlistener) · [Конфигурация 6.0.0](https://github.com/kotest/kotest/blob/v6.0.0/kotest-property/src/commonMain/kotlin/io/kotest/property/config.kt#L112-L140)

```kotlin
import io.kotest.common.ExperimentalKotest
import io.kotest.property.Arb
import io.kotest.property.PropTestConfig
import io.kotest.property.PropTestListener
import io.kotest.property.arbitrary.int
import io.kotest.property.checkAll

@OptIn(ExperimentalKotest::class)
suspend fun propertyTrace(): List<String> {
    val journal = mutableListOf<String>()
    val listener = object : PropTestListener {
        override suspend fun beforeTest() {
            journal += "A:open"
        }
        override suspend fun afterTest() {
            journal += "A:close"
        }
    }

    journal += "B:open"
    try {
        val config = PropTestConfig(iterations = 3, listeners = listOf(listener))
        checkAll(config, Arb.int(1..100)) { value ->
            journal += "check"
            check(value in 1..100)
        }
    } finally {
        journal += "B:close"
    }
    return journal
}
```

Журнал начинается с `B:open`, затем трижды записывает `A:open → check → A:close` и завершается `B:close`. В примере A только помечает границы итерации. Если A действительно выделяет ресурс, который нужно освободить даже при сбое проверки, открывайте его в теле свойства и закрывайте там же через `try/finally`. В Kotest 6.0.0 `afterTest()` слушателя вызывается после возврата из внутренней проверки. Если ошибка вышла из неё, этот вызов можно пропустить. Локальный `finally` в теле свойства также охватывает вызовы этого тела при shrinking. [Цикл проверки в Kotest 6.0.0](https://github.com/kotest/kotest/blob/v6.0.0/kotest-property/src/commonMain/kotlin/io/kotest/property/internal/proptest.kt#L31-L68)

## Q16. Какие возможности Kotest добавляет поверх запуска через JUnit Platform

```text
Gradle JVM, useJUnitPlatform(). В одном модуле есть @Test Jupiter
и FunSpec Kotest 6.0. Оба должны запускаться одной задачей test.
Кто обнаруживает каждый вид теста и какие возможности даёт сам Kotest?
```

На JVM JUnit Platform обнаруживает и запускает тесты через реализации
`TestEngine`. JUnit Jupiter и Kotest регистрируют разные движки. Один запуск
Gradle через `useJUnitPlatform()` может выполнить `@Test` Jupiter и
`FunSpec` Kotest, если оба движка присутствуют на runtime classpath.

| Возможность | Kotest 6.0 | JUnit Jupiter 5.13 |
|---|---|---|
| Описание тестов | `FunSpec`, `StringSpec`, BDD и другие DSL | `@Test`, `@Nested`, `@TestFactory` |
| Ассерты | `shouldBe`, `shouldThrow` из модуля assertions | `Assertions` либо сторонние matchers |
| Входные данные | `withData` и отдельный модуль property | `@ParameterizedTest`, источники аргументов |
| Корутины | Тело теста допускает `suspend`-вызовы | Обычный метод может запускать `runTest` |

В Gradle JVM для этого сценария подключите
`io.kotest:kotest-runner-junit5:6.0.0` и
`org.junit.jupiter:junit-jupiter:5.13.4` как тестовые зависимости. В тесте
Jupiter можно использовать `kotest-assertions-core` или независимый
`kotest-property`. Если тесты написаны только на Jupiter, подключать
движок Kotest лишь для `shouldBe` не требуется. Запуск `FunSpec` требует
движка Kotest.
[Kotest 6.0, настройка JVM](https://kotest.io/docs/6.0/framework/project-setup.html) и
[JUnit 5.13.4, архитектура](https://docs.junit.org/5.13.4/user-guide/#overview).

## Q17. Что даёт kotlin.test и assertFailsWith

```text
Один набор Kotlin-ассертов нужен в commonTest, JVM-тесты запускает JUnit Jupiter.
parseAge("-5") бросает IllegalArgumentException. Нужно проверить тип и поле
message, при нормальном возврате тест должен упасть. Что даёт kotlin.test?
```

`kotlin.test` даёт общие ассерты и тестовые аннотации для поддерживаемых платформ. На JVM с Jupiter используют `kotlin-test-junit5` и движок Jupiter. JS и Native используют собственную интеграцию. Наличие ассертов само по себе не запускает тесты.

```kotlin
import kotlin.test.*

@Test
fun testAdd() {
    assertEquals(5, add(2, 3))
    assertTrue(isValid("a@b.com"))
    assertNotNull(repo.findById(1))
    assertContains(listOf(1, 2, 3), 2)
}
```

`assertFailsWith` — идиоматичный способ проверить исключение: он утверждает, что блок бросит указанный тип, и возвращает само исключение для дальнейших проверок.

```kotlin
@Test
fun testNegativeAge() {
    val ex = assertFailsWith<IllegalArgumentException> {
        require("-5".toInt() >= 0) { "Возраст не может быть отрицательным" }
    }
    assertEquals("Возраст не может быть отрицательным", ex.message)
}
```

Это Kotlin-аналог JUnit 5 `assertThrows` и Kotest `shouldThrow`. Преимущество над try/catch очевидно: тест не пройдёт молча, если исключение *не* бросилось, и читается линейно.

**Когда брать:** `kotlin.test` уместен для лёгких или KMP-проектов, где не нужен богатый DSL Kotest, но хочется кроссплатформенные ассерты поверх любого раннера.

`assertFailsWith` принимает также подтип ожидаемого исключения. Если блок вернулся нормально или бросил несовместимый тип, проверка падает. [API kotlin.test](https://kotlinlang.org/api/core/kotlin-test/kotlin.test/assert-fails-with.html)

## Q18. (!) Как тестировать корутины через runTest и TestDispatcher

```kotlin
// kotlinx-coroutines-test 1.10.2, внутри runTest
val worker = StandardTestDispatcher(testScheduler)
val events = mutableListOf<String>()
launch(worker) {
    events += "start"
    delay(1_000)
    events += "done"
}
// Что в events сразу после launch, после advanceTimeBy(1_000)
// и после runCurrent()? Что изменится при переходе worker на Dispatchers.IO?
```

`runTest` запускает тест в `TestScope`. Задачи на тестовых диспетчерах с
одним `TestCoroutineScheduler` используют общую виртуальную шкалу.
`delay` на `Dispatchers.IO` или `Default` не обслуживается этой шкалой.
Если сервис переключает контекст, передайте диспетчер через конструктор
и в тесте создайте `StandardTestDispatcher(testScheduler)`.

```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
@Test
fun timing() = runTest {
    val worker = StandardTestDispatcher(testScheduler)
    val events = mutableListOf<String>()
    launch(worker) {
        events += "start"
        delay(1_000)
        events += "done"
    }

    check(events.isEmpty())
    advanceTimeBy(1_000)
    check(currentTime == 1_000L)
    check(events == listOf("start"))
    runCurrent()
    check(events == listOf("start", "done"))
}
```

`advanceTimeBy` выполняет задачи до целевой отметки, исключая задачи ровно
на ней. `runCurrent` выполняет задачи на текущей отметке. Под
`StandardTestDispatcher` дочерний `launch` ставится в очередь. Его можно
дать выполнить при приостановке теста, например через `join`, или
запустить через планировщик.

При `runTest(UnconfinedTestDispatcher())` верхнеуровневый `launch` входит
в тело сразу, до первой приостановки. Общий порядок
возобновления нескольких корутин за пределами этой гарантии не задан.

`advanceUntilIdle()` дренирует запланированную работу, пока остаются задачи
обычной тестовой области. Бесконечную задачу поместите в `backgroundScope`,
если она должна жить до конца теста. Область автоматически отменится
при выходе. `advanceUntilIdle()` останавливается, когда в очереди остаются
только её задачи. Бесконечный обычный ребёнок помешает тесту завершиться.
Например, здесь `advanceUntilIdle()` не меняет отметку `0`, когда остаётся
только опрос в фоновой области.

```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
@Test
fun backgroundPolling() = runTest {
    var polls = 0
    backgroundScope.launch {
        while (true) {
            polls++
            delay(100)
        }
    }
    runCurrent()
    advanceUntilIdle()
    check(currentTime == 0L && polls == 1)
    advanceTimeBy(100)
    runCurrent()
    check(polls == 2)
}
```

Старые `runBlockingTest` и `TestCoroutineDispatcher` заменяют на `runTest`
и тестовые диспетчеры начиная с coroutines 1.6.
[kotlinx-coroutines-test 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-test/README.md) и
[граница advanceTimeBy](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/kotlinx.coroutines.test/advance-time-by.html).

## Q19. (!) Как тестировать Flow с помощью Turbine

```kotlin
// Turbine 1.2.1 и kotlinx-coroutines-test 1.10.2
val finite = flowOf("один", "два")
val state = MutableStateFlow(0)
// В одном тесте проверяем два значения finite и его нормальный конец.
// В другом после подписки и чтения первого значения меняем state.value на 1.
// Какие события проверять и как завершить каждый тест?
```

Turbine собирает `Flow` в отдельной корутине и позволяет тесту читать события
из очереди. `awaitItem()` ждёт следующее значение, `awaitComplete()` ждёт
нормальное завершение, `awaitError()` возвращает ошибку потока. Эти
операции проверяют вид очередного события. Сам источник при этом может
уже эмитировать следующее значение.

```kotlin
@Test
fun finiteFlow() = runTest {
    flowOf("один", "два").test {
        assertEquals("один", awaitItem())
        assertEquals("два", awaitItem())
        awaitComplete()
    }
}
```

```kotlin
@Test
fun counterState() = runTest {
    val state = MutableStateFlow(0)
    state.test {
        assertEquals(0, awaitItem())
        state.value = 1
        assertEquals(1, awaitItem())
        cancelAndIgnoreRemainingEvents()
    }
}
```

`StateFlow` и `SharedFlow` штатно не завершаются. Для них проверяют нужные
эмиссии и прекращают сбор. `take(n).toList()` подходит, если ожидаются
ровно `n` доступных для сбора значений и дальнейшая подписка не нужна.
`StateFlow` объединяет равные значения и может пропускать промежуточные
состояния у медленного подписчика. В примере начальное значение
прочитано до обновления.

`test { }` отменяет сбор при выходе и проверяет непрочитанные события,
если тест их явно не проигнорировал. Для `testIn` используйте `turbineScope`.
Передайте `backgroundScope` или завершайте сбор сами. Для `SharedFlow(replay = 0)` подпишитесь до действия,
которое эмитирует событие. `expectNoEvents()` проверяет очередь в текущий
момент, включая завершение и ошибки. Чтобы проверить отсутствие события за интервал, сначала
прокрутите соответствующую работу тестового планировщика.

У `awaitItem()` и родственных операций Turbine 1.2.1 таймаут по реальному
времени, по умолчанию три секунды. `runTest` отдельно управляет
виртуальными задержками самого потока на тестовых диспетчерах.
[Turbine 1.2.1](https://github.com/cashapp/turbine/blob/1.2.1/README.md) и
[StateFlow](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.flow/-state-flow/).

## Q20. Как использовать Testcontainers в Kotlin-тестах

```text
Kotlin/JVM, Testcontainers 1.21.0 и JUnit Jupiter. Два теста одного класса
выполняются последовательно. Требуется один запуск PostgreSQL на класс.
После тестов контейнер должен остановиться, данные тестов изолированы.
Где объявить @Container и что в Kotlin становится доступным полем JVM?
```

Testcontainers запускает настоящую БД через Docker-совместимый runtime.
В примере используются JUnit Jupiter 5.13.4, Testcontainers 1.21.0
(модули `junit-jupiter` и `postgresql`), PostgreSQL JDBC и образ
`postgres:16-alpine`. Для Testcontainers 2.x координаты модулей и import
`PostgreSQLContainer` отличаются. [Изменения Testcontainers 2.0](https://github.com/testcontainers/testcontainers-java/releases/tag/2.0.0)

```kotlin
import java.sql.DriverManager
import org.junit.jupiter.api.Test
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers

@Testcontainers
class UserRepositoryIT {
    companion object {
        @Container
        @JvmField
        val postgres = PostgreSQLContainer<Nothing>("postgres:16-alpine")
    }

    @Test
    fun storesUser() {
        DriverManager.getConnection(
            postgres.jdbcUrl, postgres.username, postgres.password
        ).use { conn ->
            conn.createStatement().use { sql ->
                sql.execute("CREATE TEMP TABLE users (id INT PRIMARY KEY, name TEXT)")
                sql.executeUpdate("INSERT INTO users VALUES (1, 'Алиса')")
                sql.executeQuery("SELECT name FROM users WHERE id = 1").use { rows ->
                    check(rows.next() && rows.getString(1) == "Алиса")
                }
            }
        }
    }
}
```

- Расширение стартует контейнер со статическим `@Container` перед тестами
  класса и останавливает после них. `@JvmField` выставляет доступное
  статическое поле. `@JvmStatic` на свойстве добавляет статический
  аксессор. Расширение ищет аннотированное поле. Backing field свойства
  `companion object` сам может уже быть статическим и доступным через
  reflection, поэтому `@JvmField` здесь служит явным способом объявления,
  а не универсальным условием обнаружения.
- Поле `@Container` экземпляра участвует в запуске и остановке на каждом
  тестовом методе. Статическое поле экономит запуски, а состояние БД
  остаётся между методами. В примере временная таблица живёт до закрытия
  соединения. Для общей схемы нужны транзакции с откатом или сброс данных.
  Параллельное исполнение с JUnit-расширением Testcontainers не поддерживается.
- Для общего контейнера на несколько классов можно управлять запуском
  отдельно от JUnit-расширения. Не назначайте приложению и расширению
  конкурирующие обязанности по остановке. Иначе расширение завершит
  контейнер после класса, а кэшированный контекст другого класса сохранит
  старый JDBC URL. Драйверный вариант `jdbc:tc:postgresql:16-alpine:///dbname`
  управляет жизненным циклом сам по своим правилам.

[Жизненный цикл Jupiter](https://java.testcontainers.org/test_framework_integration/junit_5/),
[контейнер на несколько классов](https://java.testcontainers.org/test_framework_integration/manual_lifecycle_control/)
и [JDBC URL](https://java.testcontainers.org/modules/databases/jdbc/).

---

## See also

- [Kotlin: вопросы на собеседовании](kotlin-interview.md) — базовый язык, null-safety, классы, функции
- [Корутины Kotlin](kotlin-coroutines-interview.md) — `suspend`, `launch`/`async`, диспетчеры, structured concurrency
- [Flow в Kotlin](kotlin-flow-interview.md) — холодные/горячие потоки, операторы, `StateFlow`/`SharedFlow`
- [JUnit: вопросы на собеседовании](../../testing/junit-interview.md) — жизненный цикл, аннотации, параметризованные тесты
- [Mockito: вопросы на собеседовании](../../testing/mockito-interview.md) — мокинг в Java, спаи, `ArgumentCaptor`
- [Testcontainers: вопросы на собеседовании](../../testing/testcontainers-interview.md) — контейнеры для интеграционных тестов
- [Unit-тестирование](../../testing/unit-testing-interview.md) — принципы, пирамида тестирования, изоляция
