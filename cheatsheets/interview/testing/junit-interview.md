---
title: "Вопросы на собеседовании: JUnit 5"
description: "JUnit 5 (Jupiter): аннотации, жизненный цикл PER_CLASS/PER_METHOD, параметризованные и динамические тесты, @Nested, Extensions, интеграция с Mockito и Spring"
tags:
  - interview
  - testing
  - junit-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "JUnit 5"
  - "JUnit 5 interview"
  - "JUnit собеседование"
prerequisites:
  - "[[junit]]"
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: `JUnit 5`

## Содержание

- [Q1. Что такое JUnit 5 и как он структурирован?](#q1)
- [Q2. Какие основные аннотации в JUnit 5?](#q2)
- [Q3. Как использовать параметризованные тесты?](#q3)
- [Q4. Что такое assertAll и когда его использовать?](#q4)
- [Q5. Как проверять исключения?](#q5)
- [Q6. Что такое @Nested и зачем оно нужно?](#q6)
- [Q7. Как JUnit 5 интегрируется с Mockito?](#q7)
- [Q8. Что такое Dynamic Tests?](#q8)
- [Q9. Что такое JUnit Extensions?](#q9)
- [Q10. Что такое Conditional Test Execution?](#q10)
- [Q11. Как работает AssertJ и чем он лучше встроенных assertions JUnit?](#q11)
- [Q12. Как параллельно выполнять тесты?](#q12)
- [Q13. Как Spring Boot интегрируется с JUnit 5?](#q13)
- [Q14. Что такое Test Lifecycle и PER_CLASS vs PER_METHOD?](#q14)
- [Q15. Какие типичные ошибки в юнит-тестах?](#q15)

<a id="q1"></a>
## Q1. Что такое JUnit 5 и как он структурирован?

```text
Сборка на JDK 17 переезжает с JUnit 4.13.2 на JUnit 5.14.5.
Старый класс использует org.junit.Test, новый использует org.junit.jupiter.api.Test.
IDE должна запускать оба класса через один интерфейс запуска.
Кто предоставляет этот интерфейс, API новых тестов и поддержку старых тестов?
```

**JUnit 5** состоит из трёх подпроектов. IDE и сборщики обращаются к Platform, а она делегирует обнаружение и исполнение подключённым движкам.

- **JUnit Platform** предоставляет `Launcher` для инструментов запуска и интерфейс `TestEngine` для реализации движков.
- **JUnit Jupiter** — новый API + движок для написания тестов (`@Test`, `@BeforeEach`, `assertThrows` и др.). Это то, что в обиходе и называют «JUnit 5».
- **JUnit Vintage** — движок-мост, позволяющий запускать старые тесты JUnit 3/4 на той же Platform. Нужен на время миграции.

В миграционном сценарии к `junit-jupiter` добавляют `junit-vintage-engine` и оставляют JUnit 4.13.2. Vintage требует JUnit 4.12 или новее. В JUnit 5.14.5 версии Platform, Jupiter и Vintage составляют 1.14.5, 5.14.5 и 5.14.5.

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>${junit.version}</version>
    <scope>test</scope>
</dependency>
```

Для показанного XML задайте собственное свойство `junit.version`. Если версия артефакта управляется импортированным BOM, явный элемент `<version>` обычно убирают: сам импорт BOM не обязан определять свойство с таким именем.

**Главные отличия от JUnit 4** (часто спрашивают на собеседовании):
- Аннотации жизненного цикла переименованы яснее: `@Before` → `@BeforeEach`, `@BeforeClass` → `@BeforeAll`.
- `@Ignore` → `@Disabled`, а громоздкий `@RunWith` заменён на композируемый `@ExtendWith` — расширений можно навесить несколько, в JUnit 4 раннер был один.
- Для запуска JUnit 5.14.5 нужен Java 8 или новее. JUnit 6.1.3 требует Java 17 или новее. В ветке 6 у Platform, Jupiter и Vintage единый номер версии, а Vintage объявлен устаревшим. Минимальная Java для отдельного примера также зависит от синтаксиса и библиотек в нём. [JUnit 5.14.5](https://docs.junit.org/5.14.5/overview.html) · [JUnit 6.1.3](https://docs.junit.org/6.1.3/overview.html)
- Выразительнее API ассертов: `assertThrows` возвращает само исключение для проверки сообщения, `assertAll` группирует проверки.

<a id="q2"></a>
## Q2. Какие основные аннотации в JUnit 5?

```java
// Jupiter 5.14.5, стандартный lifecycle, один последовательный запуск.
// Сколько раз выполнятся prepare() и reset()? Что попадёт в отчёт?
import org.junit.jupiter.api.*;

class LifecycleHooksTest {
    @BeforeAll static void prepare() { System.out.println("prepare"); }
    @BeforeEach void reset() { System.out.println("reset"); }

    @RepeatedTest(2)
    void create(RepetitionInfo info) {
        System.out.println(info.getCurrentRepetition());
    }

    @Test @Disabled("OPS-17")
    void cancel() { }
}
```

Базовый набор делится на три группы: **жизненный цикл** (когда выполнять код), **сам тест** (что считать тестом) и **управление выполнением** (пропуск, повтор, таймаут).

- `@Test` — помечает метод как тест. `@DisplayName` задаёт читаемое имя в отчёте вместо имени метода.
- `@BeforeAll` / `@AfterAll` — выполняются один раз на класс (по умолчанию должны быть `static`).
- `@BeforeEach` / `@AfterEach` — выполняются перед/после **каждого** теста; сюда выносят повторяющийся setup.
- `@Disabled` — временно отключает тест; в скобках указывают причину (видно в отчёте).
- `@Timeout` ограничивает время аннотированного метода. При `SAME_THREAD` Jupiter прерывает поток теста при превышении срока. Чтобы быстро остановиться, код должен реагировать на прерывание. Лимит на `@RepeatedTest` применяется к каждому повтору. [Таймауты](https://docs.junit.org/5.14.5/writing-tests/timeouts.html)
- `@RepeatedTest(n)` — запускает один тест n раз (полезно для нестабильных сценариев); `RepetitionInfo` даёт номер повтора.
- `@Nested` — группирует связанные тесты во вложенный класс (см. Q6).

Первая вставка выводит `prepare → reset → 1 → reset → 2`. Метод `cancel` пропущен с причиной `OPS-17`. Отключение метода исключает его тело и callbacks уровня метода, но по-прежнему допускает создание экземпляра класса. [Контракт `@Disabled`](https://docs.junit.org/5.14.5/api/org.junit.jupiter.api/org/junit/jupiter/api/Disabled.html)

```java
class OrderServiceTest {

    @BeforeAll
    static void initClass() {
        // один раз перед всеми тестами класса (static!)
    }

    @BeforeEach
    void setUp() {
        // перед каждым тестом
    }

    @Test
    @DisplayName("Заказ должен создаваться при валидных данных")
    void shouldCreateOrder() {
        // тест
    }

    @Test
    @Disabled("Нужна реализация в ticket-123")
    void shouldCancelOrder() { }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void shouldCompleteInFiveSeconds() { }

    @RepeatedTest(10)
    void shouldWorkRepeatedly(RepetitionInfo info) {
        System.out.printf("Repetition %d of %d%n", info.getCurrentRepetition(), info.getTotalRepetitions());
    }

    @Nested
    class OrderValidationTests {
        @Test void shouldRejectNegativeAmount() { }
    }

    @AfterEach
    void tearDown() { }

    @AfterAll
    static void cleanupClass() { }
}
```

<a id="q3"></a>
## Q3. Как использовать параметризованные тесты?

```text
Jupiter 5.14.5. Нужен один тест длины строки с отдельным результатом для каждой пары:
("hello", 5), ("world", 5), ("java", 4).
Другой тест должен проверить каждый OrderStatus, включая будущие константы.
Как объявить тесты и выбрать источники данных?
```

Параметризованный тест прогоняет **один** метод на наборе входных данных — вместо копипасты пяти почти одинаковых `@Test`. Метод помечают `@ParameterizedTest` (вместо `@Test`) и добавляют источник данных. Каждый набор аргументов — отдельный прогон в отчёте.

Какой источник выбрать:
- **`@ValueSource`** — один аргумент данных на вызов: поддерживаемый примитивный литерал, `String` или `Class`. Дополнительный служебный параметр вроде `TestInfo` может поступать через `ParameterResolver`, после аргументов источника.
- **`@CsvSource`** — несколько параметров в строке через запятую (прямо в коде).
- **`@CsvFileSource`** — те же CSV, но из ресурса; удобно для больших таблиц данных.
- **`@EnumSource`** — без фильтров перебирает все константы enum, включая добавленные. `names`/`mode` ограничивают набор, поэтому при фильтрации охват новых констант нужно проверять отдельно.
- **`@MethodSource`** — метод вычисляет аргументы во время запуска; `Stream<Arguments>` — частая, но не единственная форма. Поддерживаются также подходящие коллекции, массивы, `Iterable`, `Iterator` и примитивные streams. Источник внутри класса обычно `static`; при `PER_CLASS` допустим нестатический, внешний источник всегда `static`.

`@CsvSource` даст три отдельных вызова для пар, а `@EnumSource(OrderStatus.class)` без фильтра охватит все константы. Если записать все шесть значений в одну CSV-запись, при двух индексированных параметрах настройка по умолчанию даст один вызов с первой парой. Режим `argumentCountValidation = ArgumentCountValidationMode.STRICT` отклонит лишние аргументы. Для Maven нужен `junit-jupiter-params`, который входит в агрегат `junit-jupiter`. [Источники аргументов](https://docs.junit.org/5.14.5/writing-tests/parameterized-classes-and-tests.html)

```java
class ValidationTest {

    // @ValueSource — простые значения
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t"})
    void shouldRejectBlankStrings(String input) {
        assertThat(input.isBlank()).isTrue();
    }

    // @CsvSource — несколько параметров
    @ParameterizedTest
    @CsvSource({
        "'hello', 5",
        "'world', 5",
        "'java', 4"
    })
    void shouldComputeLength(String input, int expected) {
        assertThat(input.length()).isEqualTo(expected);
    }

    // @CsvFileSource — из файла
    @ParameterizedTest
    @CsvFileSource(resources = "/test-data.csv", numLinesToSkip = 1)
    void fromCsvFile(String name, int age) { }

    // @EnumSource — все значения enum
    @ParameterizedTest
    @EnumSource(OrderStatus.class)
    void shouldHandleAllStatuses(OrderStatus status) {
        Map<OrderStatus, Boolean> expected = Map.of(
            OrderStatus.PENDING, true,
            OrderStatus.CONFIRMED, true,
            OrderStatus.SHIPPED, false
        );
        assertTrue(expected.containsKey(status), () -> "Нет ожидания для " + status);
        assertEquals(expected.get(status).booleanValue(), statusPolicy.canCancel(status));
    }

    // @MethodSource — сложные объекты через метод
    @ParameterizedTest
    @MethodSource("orderProvider")
    void shouldProcessOrders(Order order, boolean expectedValid) {
        assertThat(validator.isValid(order)).isEqualTo(expectedValid);
    }

    static Stream<Arguments> orderProvider() {
        return Stream.of(
            Arguments.of(new Order("u-1", TEN), true),
            Arguments.of(new Order("u-1", ZERO), false),
            Arguments.of(new Order("", TEN), false)
        );
    }
}
```

В примере `statusPolicy` проверяет право отмены заказа. После добавления, например, `RETURNED` его вызов теста упадёт на проверке таблицы ожиданий, пока команда явно не задаст правило для нового статуса.

<a id="q4"></a>
## Q4. Что такое assertAll и когда его использовать?

```java
// Jupiter 5.14.5. Нужно видеть все независимые расхождения за один прогон.
// Сравните код с передачей каждой проверки отдельной лямбдой в assertAll.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserFieldsTest {
    @Test void fields() {
        String name = "bob";
        int age = 18;
        assertEquals("alice", name);
        assertEquals(25, age);
    }
}
```

`assertAll` выполняет переданные `Executable`, собирая обычные исключения и assertion failures в `MultipleFailuresError`: падение одной лямбды не отменяет соседние. Невосстановимая ошибка, например `OutOfMemoryError`, прерывает выполнение сразу. Обычные ассерты работают по принципу fail-fast: первый же `assertEquals` бросает исключение, и про остальные проверки вы не узнаете, пока не почините первую и не перезапустите тест.

В первой вставке последовательные ассерты сообщат только о несовпадении имени. С отдельными лямбдами в `assertAll` ошибка будет содержать оба несовпадения.

```java
@Test
void shouldCreateUser() {
    User user = userService.create("alice", "alice@example.com", 25);

    // С assertAll — независимые проверки выполняются и после обычного failure
    assertAll("user creation",
        () -> assertEquals("alice", user.getName()),
        () -> assertEquals("alice@example.com", user.getEmail()),
        () -> assertEquals(25, user.getAge()),
        () -> assertNotNull(user.getId()),
        () -> assertTrue(user.isActive())
    );
    // Если 2 ассерта упали — увидим оба в выводе
}
```

**Сценарий применения:** проверка нескольких независимых полей одного объекта, когда хочется за один прогон увидеть все расхождения.

**Подводный камень:** не оборачивайте в `assertAll` зависимые проверки. Если результат второй проверки имеет смысл только при пройденной первой (например, сначала `assertNotNull(list)`, потом `list.get(0)`), то на упавшем `null` вторая проверка кинет `NullPointerException`. Оставьте их последовательными либо поместите guard и зависимые шаги в одну лямбду: `() -> { assertNotNull(list); assertFalse(list.isEmpty()); assertEquals("Alice", list.get(0)); }`. Внутри этой лямбды первый failure остановит дальнейшие шаги, а другие независимые лямбды группы продолжатся.

<a id="q5"></a>
## Q5. Как проверять исключения?

```java
// Jupiter 5.14.5. Рассмотрите два теста по отдельности.
// Каков результат каждого? Как дополнительно проверить сообщение исключения?
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

class RegistrationTest {
    @Test
    void firstCheck() {
        assertThrows(IllegalArgumentException.class, () -> Registration.register(null));
    }

    @Test
    void secondCheck() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Registration.register(null));
    }
}

class Registration {
    static void register(String id) {
        if (id == null) throw new MissingIdException("id required");
    }

    static class MissingIdException extends IllegalArgumentException {
        MissingIdException(String message) { super(message); }
    }
}
```

В JUnit 5 исключение проверяют через `assertThrows`: он принимает ожидаемый тип и lambda с проверяемым кодом, **возвращает само исключение** и валит тест, если оно не выброшено. Это сразу решает две проблемы старого стиля `@Test(expected=...)`: можно проверить сообщение/поля исключения и ограничить ожидаемое исключение телом лямбды. Для проверки именно целевого вызова оставьте его единственной операцией внутри.

- **`assertThrows`** — выброшено исключение указанного типа **или его подкласса**.
- **`assertThrowsExactly`** — строго указанный тип; подкласс не пройдёт.
- **`assertDoesNotThrow`** — код отработал без исключений (полезно для регрессионных проверок).

В примере `assertThrows(IllegalArgumentException.class, ...)` вернёт `MissingIdException`. Вызов `assertEquals("id required", ex.getMessage())` проверит текст исключения. Третий аргумент `assertThrows` или `assertThrowsExactly` задаёт сообщение диагностики при падении ассерта. Строгая проверка на `IllegalArgumentException.class` упадёт, а на `MissingIdException.class` пройдёт. [JUnit Assertions](https://docs.junit.org/5.14.5/api/org.junit.jupiter.api/org/junit/jupiter/api/Assertions.html)

```java
// ПЛОХО (JUnit 4 стиль)
@Test(expected = IllegalArgumentException.class)
void shouldThrow() { service.doSomething(null); }

// ХОРОШО (JUnit 5)
@Test
void shouldThrowOnNull() {
    IllegalArgumentException ex = assertThrows(
        IllegalArgumentException.class,
        () -> service.doSomething(null)
    );
    assertEquals("Input cannot be null", ex.getMessage());
}

// Проверка, что исключение НЕ выброшено
@Test
void shouldNotThrow() {
    assertDoesNotThrow(() -> service.validInput());
}
```

Запустите следующие три теста вместе. `acceptsSubtype` и `acceptsExactType` пройдут. `rejectsSubtypeInExactCheck` намеренно упадёт, потому что ожидает точный тип `RuntimeException`. Проверки находятся в отдельных тестах, поэтому этот сбой не прерывает остальные.

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

class ExceptionTypeTest {
    @Test
    void acceptsSubtype() {
        assertThrows(RuntimeException.class, ExceptionTypeTest::someMethod);
    }

    @Test
    void rejectsSubtypeInExactCheck() {
        assertThrowsExactly(RuntimeException.class, ExceptionTypeTest::someMethod);
    }

    @Test
    void acceptsExactType() {
        assertThrowsExactly(NullPointerException.class, ExceptionTypeTest::someMethod);
    }

    private static void someMethod() {
        throw new NullPointerException("input required");
    }
}
```

<a id="q6"></a>
## Q6. Что такое @Nested и зачем оно нужно?

```java
// Jupiter 5.14.5. Выбран только тест reject(). Как будет выглядеть его запуск?
import org.junit.jupiter.api.*;

class NestedOrderTest {
    @BeforeEach void openOrder() { System.out.println("open"); }

    @Nested
    class InvalidOrder {
        @BeforeEach void setAmount() { System.out.println("amount"); }
        @Test void reject() { System.out.println("reject"); }
    }
}
```

`@Nested` помечает внутренний (нестатический) класс, тесты которого JUnit запускает как часть внешнего. Это способ сгруппировать тесты по контексту — например, «когда заказ валиден» и «когда невалиден» — внутри одного тест-класса, не разнося их по разным файлам.

В дереве запуска путь теста проходит через `NestedOrderTest` и `InvalidOrder`. Тест выводит `open`, `amount`, `reject` в таком порядке. [Вложенные тесты](https://docs.junit.org/5.14.5/writing-tests/nested-tests.html)

```java
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("OrderService")
class OrderServiceTest {
    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order(5_000);
    }

    @Nested
    @DisplayName("when order has a positive amount")
    class ValidOrder {
        @Test
        @DisplayName("should submit successfully")
        void shouldSubmit() {
            assertEquals(5_000, order.submit());
        }
    }

    @Nested
    @DisplayName("when order has a zero amount")
    class InvalidOrder {
        @BeforeEach
        void setZeroAmount() {
            order.amountInCents = 0;
        }

        @Test
        void shouldRejectZero() {
            assertThrows(IllegalArgumentException.class, order::submit);
        }
    }

    private static class Order {
        private int amountInCents;

        Order(int amountInCents) {
            this.amountInCents = amountInCents;
        }

        int submit() {
            if (amountInCents <= 0) {
                throw new IllegalArgumentException("amount must be positive");
            }
            return amountInCents;
        }
    }
}
```

**Зачем это нужно:**
- Разбивает длинный плоский тест-класс на смысловые секции.
- Внешний `@BeforeEach` создаёт заказ на 5 000 копеек для каждого теста. Хук `InvalidOrder` затем обнуляет сумму в этом же объекте, и `shouldRejectZero` проверяет отказ.
- В дереве запуска виден контекст `OrderService › when order has a positive amount › should submit successfully`. Формат отображения зависит от инструмента.

<a id="q7"></a>
## Q7. Как JUnit 5 интегрируется с Mockito?

```text
JDK 17, Jupiter 5.14.5, Mockito 5.11.0 (mockito-junit-jupiter).
OrderService имеет единственный конструктор с OrderRepository и EmailService.
Поля репозитория и рассылки помечены @Mock, поле сервиса помечено @InjectMocks.
Действует стандартный STRICT_STUBS. Обычная заглушка when(...).thenReturn(...)
не использована, локального lenient нет. Подготовка, тело и очистка теста
завершаются без ошибок. Как инициализировать поля и какой будет итог теста?
```

Интеграция идёт через расширение `@ExtendWith(MockitoExtension.class)`. Оно перед каждым тестом инициализирует поля с `@Mock`. `@InjectMocks` поручает Mockito подобрать зависимости для конструктора, сеттеров или полей. Ручной вызов `MockitoAnnotations.openMocks()` при подключённом расширении избыточен. Дальше работаете как обычно: `when(...).thenReturn(...)` задаёт поведение мока, `verify(...)` проверяет, что метод был (или не был) вызван.

Для обоих параметров конструктора в сценарии есть моки. В общем случае при выборе наибольшего конструктора Mockito может передать `null` для неразрешённого аргумента. `@InjectMocks` стоит использовать с понятным набором зависимостей. [Контракт `@InjectMocks` в Mockito 5.11.0](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/InjectMocks.html)

```java
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private OrderService service;  // автоматически внедрит mocks

    @Test
    void shouldSaveOrder() {
        Order order = new Order(...);
        when(repository.save(any())).thenReturn(order);

        service.create(order);

        verify(repository).save(order);
        verify(emailService).sendConfirmation(order.email());
    }

    @Test
    void shouldHandleSaveFailure() {
        when(repository.save(any())).thenThrow(new DataAccessResourceFailureException("DB error"));

        assertThrows(OrderCreationException.class,
            () -> service.create(new Order(...)));

        verify(emailService, never()).sendConfirmation(any());
    }
}
```

В этом сценарии `MockitoExtension` завершает сессию в `afterEach` и передаёт в неё известную ошибку выполнения, если она есть. При отсутствии такой ошибки лишняя строгая заглушка приводит к `UnnecessaryStubbingException`. Локальный `lenient().when(...)` исключает конкретную заглушку из этой проверки. [Завершение сессии Mockito 5.11.0](https://raw.githubusercontent.com/mockito/mockito/v5.11.0/subprojects/junit-jupiter/src/main/java/org/mockito/junit/jupiter/MockitoExtension.java#L158) [Настройки MockitoExtension 5.11.0](https://javadoc.io/static/org.mockito/mockito-junit-jupiter/5.11.0/org/mockito/junit/jupiter/MockitoSettings.html)

<a id="q8"></a>
## Q8. Что такое Dynamic Tests?

```java
// Jupiter 5.14.5, последовательный запуск. Сколько раз выполнится setup()
// и какие значения выведут дочерние тесты?
import java.util.List;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

class FactoryTest {
    int counter;

    @BeforeEach void setup() { counter = 0; }

    @TestFactory
    List<DynamicTest> cases() {
        return List.of(
            dynamicTest("first", () -> System.out.println(++counter)),
            dynamicTest("second", () -> System.out.println(++counter))
        );
    }
}
```

Динамические тесты генерируются **во время выполнения**. Метод помечают `@TestFactory`: он может вернуть один `DynamicNode` либо `Stream`, `Collection`, `Iterable`, `Iterator` или массив узлов. Узлы бывают `DynamicTest` с именем и выполняемым телом, а также `DynamicContainer` с дочерними узлами. JUnit прогоняет их как отдельные тесты.

У `@ParameterizedTest` одно тело метода вызывается с аргументами, которые тоже могут вычисляться во время запуска, например через `@MethodSource`. `@TestFactory` создаёт узлы с собственными именами и выполняемыми телами. Различие — в модели тестов, а не в наличии runtime-данных.

В первой вставке `setup()` выполняется один раз. Дочерние тесты печатают `1` и `2`, поскольку используют одно поле одного экземпляра. [Lifecycle динамических тестов](https://docs.junit.org/5.14.5/writing-tests/dynamic-tests.html)

```java
@TestFactory
Stream<DynamicTest> dynamicTestsFromStream() {
    return Stream.of("alice", "bob", "charlie")
        .map(name -> DynamicTest.dynamicTest(
            "Validate user: " + name,
            () -> assertTrue(userValidator.isValid(name))
        ));
}

@TestFactory
Collection<DynamicTest> dynamicTestsFromCollection() {
    return List.of(
        DynamicTest.dynamicTest("Add positive", () -> assertEquals(5, 2 + 3)),
        DynamicTest.dynamicTest("Add zero", () -> assertEquals(5, 5 + 0))
    );
}
```

**Сценарий применения:** нужно построить дерево проверок с отдельными телами и именами. Строки CSV и вычисляемые входы также подходят для параметризованных тестов — сами по себе они не требуют `@TestFactory`.

**Lifecycle:** в Jupiter 5.14.5 `@BeforeEach`/`@AfterEach` и соответствующие extension callbacks вызываются для фабрики, а не для каждого созданного `DynamicTest`. Захваченное состояние между дочерними проверками автоматически не сбрасывается. Для отдельного setup каждого случая его организуют внутри выполняемого тела либо выбирают параметризованный тест.

<a id="q9"></a>
## Q9. Что такое JUnit Extensions?

```text
Jupiter 5.14.5. В тесте нужен аргумент TestId, который фреймворк сам не создаёт.
Нужен диагностический замер вызова тестового метода. В интервал входят
разрешение аргументов этого метода и его выполнение. Пользовательские
@BeforeEach и @AfterEach остаются за пределами интервала.
Как передать аргумент и где поставить отметки времени?
```

Extensions — единый механизм, через который в жизненный цикл теста встраивают чужую логику: инициализацию моков, поднятие Spring-контекста, замер времени. В JUnit 4 для этого было два разных механизма (`@Rule` и `@RunWith`), причём раннер мог быть только один. В JUnit 5 эти роли выполняют расширения, и несколько расширений можно подключить через `@ExtendWith`.

Расширение реализует один или несколько callback-интерфейсов, и JUnit вызывает его в нужный момент:
- `BeforeAllCallback` / `BeforeEachCallback` — до всех тестов / до каждого.
- `ParameterResolver` — подставляет аргументы в тест-методы (так работает внедрение `TestInfo`, мок-объектов и т.п.).
- `TestExecutionExceptionHandler` — перехватывает исключения из теста.

Несколько совместимых расширений можно перечислить в `@ExtendWith`, например `@ExtendWith({MockitoExtension.class, TimingExtension.class})`.

Одно расширение может реализовать `ParameterResolver` для `TestId`, второе может измерять интервал между `BeforeTestExecutionCallback` и `AfterTestExecutionCallback`. При двух резолверах, поддерживающих один параметр, Jupiter сообщит о конфликте. [Регистрация и callbacks расширений](https://docs.junit.org/5.14.5/extensions.html)

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.api.extension.ExtensionContext.Namespace;

@ExtendWith(TimingExtension.class)
class TimingTest {
    @Test
    void example() { }
}

// Кастомное расширение для вывода времени
class TimingExtension implements BeforeTestExecutionCallback, AfterTestExecutionCallback {

    private static final Namespace NAMESPACE = Namespace.create(TimingExtension.class);
    private static final String START_TIME = "start time";

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        context.getStore(NAMESPACE).put(START_TIME, System.nanoTime());
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        Long start = context.getStore(NAMESPACE).remove(START_TIME, Long.class);
        if (start == null) {
            return;
        }
        long duration = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("%s took %dms%n", context.getRequiredTestMethod().getName(), duration);
    }
}
```

Отметка времени лежит в Store контекста конкретного тестового вызова, а namespace отделяет данные расширения от других расширений в этом контексте. `Namespace.GLOBAL` сам по себе не означает Store корневого контекста. Пользовательские `@BeforeEach` и `@AfterEach` находятся за пределами интервала. Jupiter разрешает аргументы тестового метода внутри измеряемого участка. Если резолвер занимает около 80 мс, а тело около 5 мс, замер покажет около 85 мс плюс накладные расходы. Другие callbacks и перехватчики могут добавить время в зависимости от порядка вызова. Для измерения строго внутри тела поставьте отметки `System.nanoTime()` в самом методе, при необходимости снимите вторую в `finally`. Такой замер подходит для диагностики. Динамические дети фабрики не получают отдельный такой интервал (см. Q8). [Вызов метода в Jupiter 5.14.5](https://raw.githubusercontent.com/junit-team/junit-framework/r5.14.5/junit-jupiter-engine/src/main/java/org/junit/jupiter/engine/execution/InterceptingExecutableInvoker.java#L72)

Если более ранний `BeforeTestExecutionCallback` завершится ошибкой, Jupiter может пропустить старт таймера и всё равно вызвать финишный callback. `Store.remove` вернёт `null` при отсутствии отметки. Таймер в таком случае пропускает измерение, и в отчёте остаётся исходная ошибка. [Порядок callbacks в Jupiter 5.14.5](https://raw.githubusercontent.com/junit-team/junit-framework/r5.14.5/junit-jupiter-engine/src/main/java/org/junit/jupiter/engine/descriptor/CallbackSupport.java#L23)

<a id="q10"></a>
## Q10. Что такое Conditional Test Execution?

```java
// Jupiter 5.14.5. В окружении CI="false". Других условий и ошибок нет.
// Будет ли вызван метод и каким будет статус?
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

class BuildConditionTest {
    @Test
    @EnabledIfEnvironmentVariable(named = "CI", matches = "true")
    void checksDatabaseContract() { throw new AssertionError("database unavailable"); }
}
```

Условные аннотации решают, запускать ли тест: встроенные условия учитывают ОС, JDK, переменные и системные свойства, а собственное `@EnabledIf`/`ExecutionCondition` может вычислять более общее условие. Это решение о запуске, не assertion результата. Штатно отключённый тест считается skipped; исключение при вычислении условия — ошибка, а не обычный пропуск.

Зачем это нужно вместо `@Disabled`: `@Disabled` глушит тест всегда, а условные аннотации включают его именно там, где он должен работать (например, тест с реальной БД — только в CI, где БД поднята).

В первой вставке `CI=false` не соответствует выражению `true`. Jupiter пометит метод пропущенным. В примере ниже локальная БД опциональна: метод условия превращает `SQLException` в `false`, и тест пропускается. Ошибку подключения к обязательной БД в CI нужно показать как сбой проверки окружения. [Условный запуск](https://docs.junit.org/5.14.5/writing-tests/conditional-test-execution.html)

```java
// Запускать только на Linux
@Test
@EnabledOnOs(OS.LINUX)
void onlyOnLinux() { }

// Запускать только на JDK 17+
@Test
@EnabledForJreRange(min = JRE.JAVA_17)
void requiresJava17() { }

// По переменной окружения
@Test
@EnabledIfEnvironmentVariable(named = "CI", matches = "true")
void runOnlyInCi() { }

// Пропустить тест при os.arch=aarch64 или значении с префиксом arm
@Test
@DisabledIfSystemProperty(named = "os.arch", matches = "aarch64|arm.*")
void skipOnArm() { }

// Опциональная локальная БД
@Test
@EnabledIf("isLocalDatabaseAvailable")
void withLocalDatabase() { }

static boolean isLocalDatabaseAvailable() {
    try (Connection c = DriverManager.getConnection(TEST_URL)) {
        return true;
    } catch (SQLException e) {
        return false;
    }
}
```

Для обязательного интеграционного набора включите тесты в CI и выполните проверку готовности в `@BeforeAll`. При ошибке подключения исключение выйдет из хука и запуск класса завершится ошибкой. В примере три константы берутся из конфигурации тестового окружения.

```java
@BeforeAll
static void checkRequiredDatabase() throws SQLException {
    try (Connection connection = DriverManager.getConnection(CI_URL, CI_USER, CI_PASSWORD)) {
        assertTrue(connection.isValid(5), "БД обязательна для интеграционных тестов");
    }
}
```

<a id="q11"></a>
## Q11. Как работает AssertJ и чем он лучше встроенных assertions JUnit?

```text
Jupiter 5.14.5, AssertJ Core 3.25.3. findRecent() вернул два заказа.
Контракт требует три заказа и заданный порядок статусов.
Сейчас тест использует assertTrue(orders.size() == 3).
Что изменится в форме проверки и диагностике при переходе на AssertJ?
```

AssertJ — сторонняя библиотека ассертов с fluent-API: одна точка входа `assertThat(actual)`, дальше цепочка проверок через автодополнение IDE. Она не заменяет JUnit, а дополняет — JUnit запускает тесты, AssertJ проверяет результат выразительнее, чем встроенные `assertEquals`/`assertTrue`.

Ключевая идея — читаемость и точные сообщения об ошибке: `assertThat(orders).hasSize(3)` при провале сам напишет, какой размер был на самом деле, тогда как `assertTrue(orders.size() == 3)` скажет лишь «expected true but was false».

```java
import static org.assertj.core.api.Assertions.*;

@Test
void assertjExample() {
    List<Order> orders = orderService.findRecent();

    // Одной строкой: not-null, size, contains, extracted field
    assertThat(orders)
        .isNotNull()
        .hasSize(3)
        .extracting(Order::status)
        .containsExactly(PENDING, CONFIRMED, SHIPPED);

    assertThat(orders.get(0))
        .isInstanceOf(PriorityOrder.class)
        .hasFieldOrPropertyWithValue("customerId", "c-1")
        .satisfies(o -> {
            assertThat(o.total()).isGreaterThan(BigDecimal.ZERO);
            assertThat(o.items()).hasSizeGreaterThanOrEqualTo(1);
        });

    assertThatThrownBy(() -> orderService.cancel(null))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Order ID cannot be null");
}
```

**Плюсы над встроенными ассертами:**
- Цепочки проверок на одном объекте без повтора `assertThat`.
- Понятные сообщения об ошибке «из коробки».
- Специализированные ассерты под типы: коллекции (`extracting`, `containsExactly`), даты, `Optional`, исключения (`assertThatThrownBy`). Для `BigDecimal` числовое равенство без учёта scale проверяет `isEqualByComparingTo`; при стандартном сравнении `isEqualTo` различает `1.0` и `1.00`. [AssertJ Core 3.25.3](https://javadoc.io/static/org.assertj/assertj-core/3.25.3/org/assertj/core/api/AbstractBigDecimalAssert.html)

У JUnit `assertEquals(expected, actual)` тоже есть expected/actual в диагностике. Преимущество `hasSize` в примере видно относительно `assertTrue(size == n)`, а не всех встроенных assertions.

<a id="q12"></a>
## Q12. Как параллельно выполнять тесты?

```text
Jupiter 5.14.5, одна JVM, один запуск через Platform. Настроек параллельности нет.
В двух независимых классах по тесту с @Execution(CONCURRENT).
Оба теста меняют один и тот же ресурс. Будут ли они выполняться параллельно?
Как разрешить параллелизм для остальных тестов и развести эти два изменения?
```

Параллельный запуск в JUnit 5 включается **флагом конфигурации**, а не аннотацией: по умолчанию он выключен. Параметр `junit.jupiter.execution.parallel.enabled=true` включает механизм, а execution modes отдельно разрешают конкурентное выполнение узлов. Параметры можно передать через `junit-platform.properties`, Launcher API или настройки JVM/сборщика. Пример ниже использует файл ресурсов; он не обязателен. `fixed` задаёт желаемый parallelism явно, `dynamic` вычисляет его по числу доступных процессоров.

Гранулярность управляется отдельно для методов и для классов, а на уровне конкретного теста/класса режим переопределяют аннотацией `@Execution`.

В исходном запуске обе аннотации сами по себе не включают параллелизм. После его включения оба писателя объявляют один ключ `@ResourceLock` с режимом `READ_WRITE`. Тогда они выполнятся по очереди относительно друг друга. [Параллельный запуск и блокировки ресурсов](https://docs.junit.org/5.14.5/writing-tests/parallel-execution.html)

```properties
# src/test/resources/junit-platform.properties
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=concurrent
junit.jupiter.execution.parallel.mode.classes.default=concurrent
junit.jupiter.execution.parallel.config.strategy=fixed
junit.jupiter.execution.parallel.config.fixed.parallelism=4
```

```java
// Аннотации для контроля параллельности
@Execution(ExecutionMode.CONCURRENT)  // тесты класса параллельно
class ParallelTest {

    @Test
    @ResourceLock(value = "database", mode = ResourceAccessMode.READ_WRITE)
    void updateSharedResource() { }  // конфликтует с READ/READ_WRITE того же ключа

    @Test
    @Execution(ExecutionMode.SAME_THREAD)
    void runOnParentThread() { }
}
```

**Общий ресурс:** все обращающиеся к нему тесты должны согласованно объявить одинаковый ключ `@ResourceLock`. `READ` совместим с другими читателями, `READ_WRITE` — исключительный доступ относительно объявивших этот ключ тестов Jupiter. Блокировка охватывает соответствующие `@BeforeEach`/`@AfterEach`, но не защищает от неаннотированного кода или внешних процессов. `SAME_THREAD` означает поток родительского узла, а не глобальную блокировку ресурса.

В Jupiter 5.14.5 `fixed.parallelism=4` задаёт желаемую параллельность, а не жёсткий предел потоков: ForkJoinPool может создавать дополнительные потоки при блокировках. Максимальный размер пула настраивается отдельно, например `junit.jupiter.execution.parallel.config.fixed.max-pool-size`; его значение должно быть не меньше parallelism. Классы с `PER_CLASS` или заданным `MethodOrderer` требуют отдельного внимания к `@Execution(CONCURRENT)` для конкурентного выполнения методов и безопасности состояния.

<a id="q13"></a>
## Q13. Как Spring Boot интегрируется с JUnit 5?

```text
Spring Boot 3.3.2, Jupiter из spring-boot-starter-test.
OrderController зависит от обычного @Service OrderService.
Первый тест проверяет маршрут и JSON через MockMvc с подменой сервиса.
Второй проверяет запись и повторное чтение поля заказа через JPA-репозиторий
на H2. Операции выполняются в одной тестовой транзакции с откатом после теста.
Как ограничить контексты и нужен ли явный SpringExtension?
```

`SpringExtension` связывает Jupiter со Spring TestContext Framework. Загрузку контекста и внедрение зависимостей выполняет Spring Test. Boot регистрирует расширение через метааннотацию `@ExtendWith` на `@SpringBootTest` и стандартных срезах.

Главное на собеседовании — понимать разницу между **полным контекстом и срезами (test slices)**. Срез ограничивает конфигурацию и обычно уменьшает стоимость старта; фактическое время зависит от состава контекста:
- **`@SpringBootTest`** — загружает конфигурацию приложения для проверки взаимодействия слоёв. По умолчанию `webEnvironment=MOCK`, реальный HTTP-сервер не запускается. Для HTTP-проверки нужен, например, `RANDOM_PORT`.
- **`@WebMvcTest`** — MVC-компоненты и `MockMvc`. Обычные `@Service`/`@Repository` не включаются сканированием среза. Нужную зависимость контроллера можно подменить через `@MockBean` в Boot 3.3.2 или осознанно добавить через `@Import`.
- **`@DataJpaTest`** — JPA-срез с репозиториями и `EntityManager`; тесты по умолчанию транзакционны и откатываются после выполнения. В Boot 3.3.2 по умолчанию применяется замена DataSource встроенной тестовой БД, для которой нужна зависимость, например H2. Это поведение можно изменить через `@AutoConfigureTestDatabase`; JPA-пример ниже предполагает JPA-зависимости, которых JDBC-код этого проекта не использует.

В первом тесте нужен MVC-срез с подменой зависимости, во втором JPA-срез. Spring Boot регистрирует `SpringExtension` в обеих аннотациях. [`@WebMvcTest` в Boot 3.3](https://docs.spring.io/spring-boot/3.3/api/java/org/springframework/boot/test/autoconfigure/web/servlet/WebMvcTest.html) · [`@DataJpaTest` в Boot 3.3](https://docs.spring.io/spring-boot/3.3/api/java/org/springframework/boot/test/autoconfigure/orm/jpa/DataJpaTest.html)

В примере маршрут `GET /orders/42` доступен без аутентификации, Spring Security в зависимостях нет. Контроллер сериализует заказ, который возвращает мок сервиса. Пример с H2 проверяет сохранение `customerCode`. Сущность `OrderEntity` имеет генерируемый ID, кэш сущностей второго уровня отключён.

```java
// Полный контекст Spring Boot
@SpringBootTest
class ApplicationIntegrationTest {
    @Autowired OrderService orderService;
}

// Только web-слой (без сервисов)
@WebMvcTest(OrderController.class)
class OrderControllerTest {
    @Autowired MockMvc mvc;
    @MockBean OrderService service;   // org.springframework.boot.test.mock.mockito

    @Test
    void returnsOrderJson() throws Exception {
        when(service.findById(42L)).thenReturn(new OrderDto(42L, "c-17"));

        mvc.perform(get("/orders/{id}", 42L))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.customerCode").value("c-17"));
    }
}

// Только JPA-слой; для встроенной БД нужна зависимость, например H2
@DataJpaTest(properties = "spring.jpa.properties.hibernate.cache.use_second_level_cache=false")
class OrderRepositoryTest {
    @Autowired OrderRepository repository;
    @Autowired TestEntityManager em;

    @Test
    void reloadsCustomerCode() {
        OrderEntity saved = repository.save(new OrderEntity("c-17"));
        em.flush();
        Long id = saved.getId();
        em.clear();

        OrderEntity reloaded = repository.findById(id).orElseThrow();
        assertEquals("c-17", reloaded.getCustomerCode());
    }
}

// Явно заданная конфигурация Spring Test; это ещё не автоматический Boot-срез
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestConfig.class)
class SliceTest { }
```

`flush()` синхронизирует изменения с БД внутри открытой транзакции, позволяя заметить ошибки записи до отката. Фиксации транзакции при этом нет. `clear()` отсоединяет управляемые сущности. В Spring Data JPA 3.3.2 обычный `findById` делегирует в `EntityManager.find`. С очищенным контекстом и отключённым кэшем второго уровня он прочитает строку из H2. Пример проверяет значение поля в пределах тестовой транзакции. Откат покрывает её операции. Проверка видимости после коммита требует отдельного сценария с фиксацией и чтением в другой транзакции. [Jakarta Persistence 3.1](https://jakarta.ee/specifications/persistence/3.1/jakarta-persistence-spec-3.1) · [SimpleJpaRepository 3.3.2](https://raw.githubusercontent.com/spring-projects/spring-data-jpa/3.3.2/spring-data-jpa/src/main/java/org/springframework/data/jpa/repository/support/SimpleJpaRepository.java#L289)

**Версия проекта:** здесь используется Spring Boot 3.3.2, поэтому пример применяет `@MockBean` из `spring-boot-test`. В Spring Boot 3.4 `@MockBean` объявили устаревшей в пользу `@MockitoBean` из Spring Framework 6.2. Boot 4 её удалил. При миграции также проверьте модули и пакеты тестовых срезов. [Руководство по переходу на Boot 4](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Migration-Guide)

**Кэш контекста:** переиспользование происходит внутри одного процесса при совпадении ключа конфигурации: классов/ресурсов контекста, профилей, свойств, context customizers (в том числе подмен бинов) и других параметров. Не любая новая аннотация означает новый контекст. `@DirtiesContext`, вытеснение из кэша и отдельные fork-процессы ограничивают переиспользование.

<a id="q14"></a>
## Q14. Что такое Test Lifecycle и PER_CLASS vs PER_METHOD?

```java
// Jupiter 5.14.5, последовательный запуск. Глобальный lifecycle не переопределён.
// Сравните этот класс с вариантом под @TestInstance(PER_CLASS).
// Статическое поле начинается с нуля в каждом запуске. Какие пары увидим?
import org.junit.jupiter.api.Test;

class CountersTest {
    int local;
    static int shared;

    @Test void first() { print(); }
    @Test void second() { print(); }

    void print() { System.out.printf("%d/%d%n", ++local, ++shared); }
}
```

Lifecycle определяет, **сколько экземпляров тест-класса** создаёт JUnit. Стандартный default — `PER_METHOD`: для каждого обычного тестового вызова создаётся новый экземпляр класса. Default можно изменить параметром `junit.jupiter.testinstance.lifecycle.default`; локальная `@TestInstance` задаёт режим явно. Новый экземпляр заново инициализирует его обычные поля, но не сбрасывает static, общие объекты по ссылкам, Spring singleton или внешнюю БД и не гарантирует независимости от порядка. Для dynamic tests действует lifecycle фабрики (Q8).

Режим `PER_CLASS` (`@TestInstance(Lifecycle.PER_CLASS)`) создаёт **один** экземпляр на весь класс. Поля становятся общими между тестами, зато `@BeforeAll`/`@AfterAll` больше не обязаны быть `static` — у них есть доступ к полям инстанса.

При `PER_METHOD` пары равны `1/1`, `1/2`. При `PER_CLASS` получим `1/1`, `2/2`. Какой метод печатает первым, в условии не задано. [Жизненный цикл экземпляра](https://docs.junit.org/5.14.5/writing-tests/test-instance-lifecycle.html)

```java
// PER_METHOD (default)
class MyTest {
    private int counter = 0;  // заново для каждого теста

    @Test void test1() { counter++; assertThat(counter).isEqualTo(1); }
    @Test void test2() { counter++; assertThat(counter).isEqualTo(1); }  // тоже 1!
}

// PER_CLASS — один инстанс класса на все тесты
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class PerClassTest {
    private int counter = 0;  // общий для всех тестов!

    @BeforeAll
    void setUp() {  // НЕ static благодаря PER_CLASS
        System.out.println("once for all tests");
    }

    @Test void test1() { counter++; }
    @Test void test2() { counter++; }  // counter = 2 если test1 был первым
}
```

**Когда брать PER_CLASS:** нужен нестатический `@BeforeAll`/`@AfterAll` или внутренний нестатический `@MethodSource`. Дорогой ресурс можно подготовить один раз и через статический `@BeforeAll` при `PER_METHOD`; сам по себе его размер или время старта не требуют `PER_CLASS`. В примере с default предполагается отсутствие глобального переопределения lifecycle.

**Компромисс:** общий state между тестами легко делает их зависимыми от порядка и нестабильными. Если выбираете `PER_CLASS`, явно сбрасывайте изменяемое состояние в `@BeforeEach` либо избегайте мутабельных полей.

<a id="q15"></a>
## Q15. Какие типичные ошибки в юнит-тестах?

```text
Корзина содержит два товара по 50.00. Публичный createOrder возвращает заказ на 100.00.
Тест через рефлексию вызывает calculateTotalInternal и проверяет ту же сумму.
Команда хочет вынести расчёт в отдельный класс, сохранив контракт createOrder.
Какой тест сохранит смысл при таком рефакторинге?
```

Одна из причин хрупкости — привязка теста к внутреннему устройству кода вместо наблюдаемого поведения. Такой тест ломается при рефакторинге, хотя поведение не изменилось. Есть и другие ошибки: нестабильные данные, общее изменяемое состояние и внешние зависимости в unit-тестах.

1. **Тестирование реализации, а не поведения** — проверяют приватные методы (часто через рефлексию). Тестируйте через публичный API: пока контракт цел, внутренности можно переписывать без правки тестов.

```java
// ПЛОХО — тест привязан к приватному методу
@Test void testInternalMethod() {
    BigDecimal total = ReflectionTestUtils.invokeMethod(orderService, "calculateTotalInternal");
    assertThat(total).isEqualByComparingTo("100.00");
}

// Проверка суммы через публичный API
@Test void shouldReturnCorrectTotal() {
    Cart cart = new Cart(List.of(new BigDecimal("50.00"), new BigDecimal("50.00")));
    Order order = orderService.createOrder(cart);
    assertThat(order.total()).isEqualByComparingTo("100.00");
}
```

2. **Слишком много mocks** — если для одного теста нужно 10 моков, это сигнал: либо у класса слишком много зависимостей (проблема дизайна), либо вы взяли не тот уровень теста и здесь уместнее integration test.

```java
// Если тест требует 10 моков — возможно нужен integration test
@ExtendWith(MockitoExtension.class)
class ServiceTest {
    @Mock Repo1 r1; @Mock Repo2 r2; @Mock Api1 a1; ... // смелл
}
```

3. **Проверка вызовов моков вместо результата.** Если контракт описывает сохранённый заказ, тест может проверить итоговое состояние или возвращённое значение. `verify` уместен, когда само взаимодействие входит в контракт, например при публикации события, отправке письма или требовании выполнить внешний вызов один раз.

Когда контракт обещает сохранить заказ, можно создать пустой репозиторий в памяти для одного теста и прочитать из него заказ по ID, полученному от `createOrder`. Проверка размера сама по себе пропустит сценарий, в котором единственная запись уже была в репозитории до вызова.

```java
@Test void savesCreatedOrder() {
    var repository = new InMemoryOrderRepository();
    var service = new OrderService(repository);
    var cart = new Cart(List.of(new BigDecimal("50.00"), new BigDecimal("50.00")));

    assertThat(repository.findAll()).isEmpty();
    Order created = service.createOrder(cart);

    Order stored = repository.findById(created.id()).orElseThrow();
    assertThat(repository.findAll()).hasSize(1);
    assertThat(stored.id()).isEqualTo(created.id());
    assertThat(stored.total()).isEqualByComparingTo("100.00");
}
```

Сравнение суммы через `isEqualByComparingTo` проверяет числовое равенство. Если контракт требует также два десятичных знака, проверьте `stored.total().scale()` отдельно.

4. **Flaky tests** — нестабильность из-за зависимости от текущего времени, порядка запуска или случайных данных. Лечится фиксированным `Clock`, отказом от общего state и сидами для генераторов.

5. **Нет структуры Arrange-Act-Assert** — подготовка, действие и проверка размазаны по методу, тест трудно читать. Держите три фазы визуально разделёнными.

6. **Поход в реальную БД/сеть из unit-теста** — это уже интеграционный тест: он медленный и нестабильный. Такие тесты выносят в отдельный набор/профиль и не смешивают с быстрыми unit-тестами.

## See also

- [Mockito](mockito-interview.md) — мокирование в unit-тестах
- [Unit Testing](unit-testing-interview.md) — best practices модульного тестирования
- [Testcontainers](testcontainers-interview.md) — интеграционные тесты с реальными БД/брокерами
- [Spring Testing](../frameworks/spring/spring-testing-interview.md) — тестирование Spring + JUnit integration
- [Integration Testing](integration-testing-interview.md) — стратегии интеграционных тестов
- [Test Strategies](test-strategies-interview.md) — пирамида тестирования
- [Mutation Testing](mutation-testing-interview.md) — проверка качества тестов (PIT)
- [Property-Based Testing](property-based-testing-interview.md) — jqwik как JUnit extension
- [REST Assured](rest-assured-interview.md) — тестирование REST API
- [Contract Testing](contract-testing-interview.md) — Pact + JUnit
