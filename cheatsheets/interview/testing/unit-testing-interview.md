---
title: "Вопросы на собеседовании: Модульное тестирование"
description: "Полное покрытие unit-тестирования в Java: JUnit 5, Mockito, AssertJ, TDD, параметризованные тесты, test doubles, покрытие кода и best practices."
tags:
  - interview
  - testing
  - unit-testing-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Unit Testing"
  - "Unit Testing interview"
  - "Unit Testing собеседование"
prerequisites: []
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: Модульное тестирование

Краткие ответы по `Unit Testing`: изолированные проверки бизнес-логики, работа с `JUnit 5`, `Mockito`, `AssertJ`, `TDD` и поддерживаемая структура unit-тестов.

**Unit-тестирование** — фундамент пирамиды тестирования. Этот документ охватывает все аспекты написания быстрых и изолированных тестов без реальной инфраструктуры: от базовых `assertions` до продвинутых техник мокирования и параметризации.

Примеры ориентированы на Java 17, JUnit Jupiter 5.10.3, Mockito 5.11.0 и AssertJ 3.27.3. Для фрагментов с Spring используется ветка 6.2. Учебные листинги внутри ответов могут опускать импорты и детали доменных фикстур.

## Роль документа в связке testing

- Этот файл отвечает за **unit-уровень**: отдельные классы/методы, моки и контракт поведения компонента.
- За проверку интеграции с БД, брокерами и внешними API отвечают [Integration Testing](integration-testing-interview.md).
- За общую стратегию покрытия и приоритизацию тестов отвечает [Стратегии тестирования](test-strategies-interview.md).
- За масштабирование автотестов в CI/CD и поддержку framework отвечает [Test Automation](test-automation-interview.md).

## Полезные ссылки

### Официальная документация

- [JUnit 5 User Guide](https://docs.junit.org/5.10.3/user-guide/)
- [Mockito Documentation](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/Mockito.html)
- [AssertJ Documentation](https://assertj.github.io/doc/) — fluent assertions для Java
- [Baeldung: Best Practices for Unit Testing in Java](https://www.baeldung.com/java-unit-testing-best-practices) — практические рекомендации
- [Baeldung: Guide to JUnit 5 Parameterized Tests](https://www.baeldung.com/parameterized-tests-junit-5) — параметризованные тесты
- [Baeldung: Mockito and JUnit 5](https://www.baeldung.com/mockito-junit-5-extension) — интеграция Mockito с JUnit 5
- [Testing Pyramid (Martin Fowler)](https://martinfowler.com/articles/practical-test-pyramid.html) — пирамида тестирования
- [TDD (Martin Fowler)](https://martinfowler.com/bliki/TestDrivenDevelopment.html) — Test-Driven Development

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Unit Testing**
- [Q1. (!) Что такое `unit testing` и зачем он нужен?](#q1--что-такое-unit-testing-и-зачем-он-нужен)
- [Q2. (!) Какие основные принципы `unit testing` (`F.I.R.S.T`)?](#q2--какие-основные-принципы-unit-testing-first)
- [Q3. Что такое пирамида тестирования?](#q3-что-такое-пирамида-тестирования)
- [Q4. (!) Как работает `JUnit 5` и из чего он состоит?](#q4--как-работает-junit-5-и-из-чего-он-состоит)
- [Q5. Каков жизненный цикл теста в `JUnit 5`?](#q5-каков-жизненный-цикл-теста-в-junit-5)

**Assertions и проверки**
- [Q6. (!) Какие `assertions` доступны в `JUnit 5`?](#q6--какие-assertions-доступны-в-junit-5)
- [Q7. (!) Что такое `AssertJ` и чем он лучше стандартных `assertions`?](#q7--что-такое-assertj-и-чем-он-лучше-стандартных-assertions)
- [Q8. Что такое `AssertJ soft assertions`?](#q8-что-такое-assertj-soft-assertions)
- [Q9. Как тестировать исключения?](#q9-как-тестировать-исключения)

**Mocking и test doubles**
- [Q10. (!) Что такое `test doubles` (`mock`, `stub`, `spy`, `fake`)?](#q10--что-такое-test-doubles-mock-stub-spy-fake)
- [Q11. (!) Как использовать `Mockito`?](#q11--как-использовать-mockito)
- [Q12. Как работает `ArgumentCaptor` в `Mockito`?](#q12-как-работает-argumentcaptor-в-mockito)
- [Q13. Чем отличается `Mock` от `Spy` в `Mockito`?](#q13-чем-отличается-mock-от-spy-в-mockito)
- [Q14. Как тестировать статические методы?](#q14-как-тестировать-статические-методы)
- [Q15. Что такое `BDD`-стиль тестирования с `Mockito`?](#q15-что-такое-bdd-стиль-тестирования-с-mockito)
- [Q16. (!) Как правильно использовать `@InjectMocks`?](#q16--как-правильно-использовать-injectmocks)

**TDD и методологии**
- [Q17. (!) Что такое `TDD` (Test-Driven Development)?](#q17--что-такое-tdd-test-driven-development)
- [Q18. Чем `TDD` отличается от `BDD`?](#q18-чем-tdd-отличается-от-bdd)

**Параметризованные тесты**
- [Q19. (!) Что такое `parameterized tests`?](#q19--что-такое-parameterized-tests)
- [Q20. Как использовать `@MethodSource` и `@CsvSource`?](#q20-как-использовать-methodsource-и-csvsource)
- [Q21. Что такое `DynamicTest` и когда использовать `@TestFactory`?](#q21-что-такое-dynamictest-и-когда-использовать-testfactory)

**Структура и организация тестов**
- [Q22. (!) Как организовать структуру тестов?](#q22--как-организовать-структуру-тестов)
- [Q23. Что такое `@Nested` и зачем группировать тесты?](#q23-что-такое-nested-и-зачем-группировать-тесты)
- [Q24. Что такое `test fixtures` и `test data builders`?](#q24-что-такое-test-fixtures-и-test-data-builders)
- [Q25. Какие существуют конвенции именования тестов?](#q25-какие-существуют-конвенции-именования-тестов)
- [Q26. Как тестировать приватные методы?](#q26-как-тестировать-приватные-методы)

**Специальные сценарии**
- [Q27. Как тестировать асинхронный код (`CompletableFuture`)?](#q27-как-тестировать-асинхронный-код-completablefuture)
- [Q28. Как тестировать код с зависимостью от времени (`Clock`)?](#q28-как-тестировать-код-с-зависимостью-от-времени-clock)
- [Q29. Как тестировать `Stream API` и `Optional`?](#q29-как-тестировать-stream-api-и-optional)
- [Q30. Как тестировать многопоточный код?](#q30-как-тестировать-многопоточный-код)
- [Q31. Что такое `@TempDir` и зачем он нужен?](#q31-что-такое-tempdir-и-зачем-он-нужен)
- [Q32. Как тестировать логирование?](#q32-как-тестировать-логирование)
- [Q33. Как тестировать `equals`/`hashCode`/`toString`?](#q33-как-тестировать-equalshashcodetostring)

**Покрытие и качество**
- [Q34. (!) Как измерить покрытие кода (`JaCoCo`)?](#q34--как-измерить-покрытие-кода-jacoco)
- [Q35. Что такое `mutation testing`?](#q35-что-такое-mutation-testing)
- [Q36. Что такое `@Tag` и как фильтровать тесты?](#q36-что-такое-tag-и-как-фильтровать-тесты)
- [Q37. Что такое `@RepeatedTest` и `@Timeout`?](#q37-что-такое-repeatedtest-и-timeout)

**Продвинутые темы**
- [Q38. Как писать `JUnit 5 Extensions`?](#q38-как-писать-junit-5-extensions)
- [Q39. Как тестировать конструкторы и билдеры?](#q39-как-тестировать-конструкторы-и-билдеры)
- [Q40. (!) `Best practices` для unit-тестов?](#q40--best-practices-для-unit-тестов)

**Продвинутые возможности JUnit 5 и Mockito**
- [Q41. (!) Как работает `@ExtendWith` и когда писать собственный `Extension`?](#q41--как-работает-extendwith-и-когда-писать-собственный-extension)
- [Q42. (!) Что такое `Mockito.STRICT_STUBS` и зачем включать строгий режим?](#q42--что-такое-mockitostrict_stubs-и-зачем-включать-строгий-режим)
- [Q43. Как использовать `@EnumSource` и `@ArgumentsSource` в параметризованных тестах?](#q43-как-использовать-enumsource-и-argumentssource-в-параметризованных-тестах)
- [Q44. (!) Как выполнять рекурсивное сравнение объектов с `AssertJ`?](#q44--как-выполнять-рекурсивное-сравнение-объектов-с-assertj)
- [Q45. Как тестировать `Spring`-компоненты без поднятия контекста?](#q45-как-тестировать-spring-компоненты-без-поднятия-контекста)

## Q1. (!) Что такое `unit testing` и зачем он нужен?

```text
ItemService.findItemsByCategory("books") формирует ответ на основе ItemRepository.
Для категории books в репозитории нет записей. Нужно проверить контракт самого сервиса при таком входе.
```

`Unit testing` – это проверка отдельного модуля (`unit`) кода **в изоляции** от остальной системы. `Unit` – наименьший осмысленно тестируемый компонент: метод, класс или группа тесно связанных функций. Границу выбирают по проверяемому поведению. БД, сеть и прочие внешние эффекты можно подменить. Детерминированные объекты в памяти часто оставляют реальными: для расчёта цены подмена `BigDecimal` ничего не даёт.

### Зачем нужен `unit testing`?

| Цель | Как это работает |
|------|----------|
| Раннее обнаружение ошибок | Баг ловится на этапе разработки, а не интеграции — чем раньше, тем дешевле исправить |
| Упрощение рефакторинга | Зелёные тесты — страховка: меняешь реализацию, а контракт поведения остаётся проверенным |
| Документация поведения | Тест показывает на примере, **как** вызывать класс и **что** он возвращает — в отличие от устаревающих комментариев |
| Улучшение дизайна | Если класс трудно протестировать — это сигнал плохого дизайна (tight coupling, скрытые зависимости) |

```java
// Тест документирует поведение и защищает от регрессии
@Test
void shouldReturnEmptyListWhenNoItemsFound() {
    // Given
    ItemRepository repository = mock(ItemRepository.class);
    when(repository.findByCategory("books")).thenReturn(Collections.emptyList());
    ItemService service = new ItemService(repository);

    // When
    List<Item> items = service.findItemsByCategory("books");

    // Then
    assertThat(items).isEmpty();
}
```

**На собеседовании** стоит подчеркнуть, что unit-тесты — это **инвестиция**: начальная разработка идёт чуть медленнее, но затраты окупаются на отладке, рефакторинге и онбординге новых разработчиков.

## Q2. (!) Какие основные принципы `unit testing` (`F.I.R.S.T`)?

```text
Тест скидки иногда падает после полуночи и при запуске отдельно от другого теста.
Он создаёт пользователя, вызывает расчёт и печатает цену без автоматической проверки.
15 января 2026 года по UTC скидка для PREMIUM составляет 15% от 1000. Ожидаемая цена 850.
```

Акроним **F.I.R.S.T** описывает пять свойств, которыми должен обладать хороший unit-тест:

| Принцип | Что требует и зачем |
|---------|----------|
| **F**ast | Выполняется за миллисекунды — без I/O, сети и БД. Медленные тесты перестают запускать, и они теряют смысл |
| **I**ndependent | Не зависит от других тестов и порядка их выполнения — иначе падение одного маскирует или ломает остальные |
| **R**epeatable | Даёт один и тот же результат при каждом запуске в любой среде — без привязки к времени, случайным числам, текущей дате |
| **S**elf-validating | Сам выносит вердикт через `assert` (pass/fail), без ручного разбора логов |
| **T**horough (в этом варианте акронима) | Покрывает не только happy path, но и граничные случаи и ошибки |

### Паттерн `AAA` (`Arrange-Act-Assert`)

`F.I.R.S.T` описывает свойства теста. `AAA` задаёт его внутреннюю структуру. Каждый тест делится на три блока: подготовка данных, одно действие, проверка результата. Такое разделение делает тест читаемым с первого взгляда. Сервис принимает `Clock` через конструктор и получает дату акции через `LocalDate.now(clock)`. [Java 17, Clock.fixed](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Clock.html#fixed(java.time.Instant,java.time.ZoneId))

```java
@Test
void shouldApplyPremiumDiscount() {
    // Arrange — подготовка
    User premiumUser = new User("premium@example.com", UserType.PREMIUM);
    Product product = new Product("Laptop", 1000.0);
    Clock clock = Clock.fixed(Instant.parse("2026-01-15T12:00:00Z"), ZoneOffset.UTC);
    DiscountService service = new DiscountService(clock);

    // Act — действие
    double finalPrice = service.applyDiscount(product, premiumUser);

    // Assert — проверка
    assertThat(finalPrice).isCloseTo(850.0, within(0.01)); // 15% скидка
}
```

`Given-When-Then` также разделяет подготовку, действие и ожидаемый результат. В литературе встречается `T = Timely`: тест пишут одновременно с изменением или перед ним. В примере повторяемость обеспечивают контролируемые время и исходное состояние, а автоматический вердикт даёт сравнение с `850`.

## Q3. Что такое пирамида тестирования?

```text
В каталоге нужно проверить расчёт скидки, отображение данных из настоящей БД и покупку через браузер.
Запуск занимает соответственно 2 мс, 350 мс и 40 с. Команда хочет сохранить проверку каждой границы и быстрый feedback.
```

```mermaid
flowchart TB
    Catalog["Каталог"] --> A["A. Цена по правилам скидки"]
    Catalog --> B["B. Чтение каталога из БД"]
    Catalog --> C["C. Покупка через браузер"]
```

**Пирамида тестирования** (Testing Pyramid, описана Mike Cohn) — модель оптимального соотношения типов тестов: много дешёвых и быстрых внизу, мало дорогих и медленных наверху. Форма пирамиды отражает компромисс: чем выше уровень, тем ближе тест к реальному поведению пользователя, но тем он медленнее, дороже в поддержке и более хрупкий. Подробнее — в [вопросах по стратегиям тестирования](test-strategies-interview.md).

```mermaid
graph TB
    E2E["🔺 E2E / UI тесты<br/>Мало, медленные, хрупкие"]
    INT["🔶 Интеграционные тесты<br/>Умеренно, проверяют связи"]
    UNIT["🟩 Unit-тесты<br/>Много, быстрые, изолированные"]

    E2E --- INT
    INT --- UNIT

    style UNIT fill:#4CAF50,color:#fff
    style INT fill:#FF9800,color:#fff
    style E2E fill:#f44336,color:#fff
```

| Уровень | Количество | Скорость | Стоимость поддержки |
|---------|-----------|----------|---------------------|
| `Unit` | Много | Миллисекунды | Низкая |
| `Integration` | Меньше | Секунды | Средняя |
| `E2E` | Немного | Минуты | Высокая |

Проценты и длительность не нормированы. Границы зависят от архитектуры и времени исполнения. В примере браузер нужен для небольшой группы критичных сценариев, а реальная БД для проверок маппинга и запросов. Unit-тесты составляют основу пирамиды: их больше всего, они самые быстрые и дешёвые в поддержке. **Антипаттерны** – «мороженое» (перевёрнутая пирамида: основная масса E2E-тестов вместо unit) и «песочные часы» (много unit и E2E, провал в середине). Оба ведут к медленным и хрупким наборам тестов.

## Q4. (!) Как работает `JUnit 5` и из чего он состоит?

```text
JUnit 5.10.3. В проекте одновременно есть методы с org.junit.Test (JUnit 4.13.2)
и org.junit.jupiter.api.Test. IDE или Gradle запускает их через JUnit Platform. Какие части схемы обнаруживают и исполняют оба набора?
```

```mermaid
flowchart LR
    Runner["Gradle или IDE"] --> Platform["JUnit Platform"]
    Platform --> A["A"]
    Platform --> B["B"]
    A -.-> Tests1["Набор с org.junit.Test"]
    B -.-> Tests2["Набор с org.junit.jupiter.api.Test"]
```

`JUnit 5` – фреймворк для тестирования `Java`-приложений. В отличие от монолитного `JUnit 4`, это семейство компонентов. Platform даёт инфраструктуру обнаружения и запуска через `TestEngine`. Jupiter включает API и свой движок. Vintage нужен в runtime для запуска JUnit 3/4 через Platform, вместе с JUnit 4, поддерживаемая версия которого для Vintage 5.10.3 начинается с 4.12.

```mermaid
graph LR
    JP["JUnit Platform<br/>Запуск тестов в IDE, Gradle, Maven"]
    JJ["JUnit Jupiter<br/>API для написания тестов (JUnit 5)"]
    JV["JUnit Vintage<br/>Совместимость с JUnit 3/4"]

    JP --> JJ
    JP --> JV

    style JP fill:#2196F3,color:#fff
    style JJ fill:#4CAF50,color:#fff
    style JV fill:#9E9E9E,color:#fff
```

### Основные аннотации

```java
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeAll
    static void initAll() {
        // Один раз перед всеми тестами класса (метод static)
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator(); // Перед каждым тестом
    }

    @Test
    @DisplayName("Сложение двух положительных чисел")
    void shouldAddTwoNumbers() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    @Disabled("Функциональность не реализована")
    void shouldHandleLargeNumbers() {
        fail("Not implemented");
    }

    @AfterEach
    void tearDown() {
        calculator = null; // После каждого теста
    }

    @AfterAll
    static void tearDownAll() {
        // Один раз после всех тестов класса
    }
}
```

### Ключевые отличия `JUnit 5` от `JUnit 4`

| Аспект | `JUnit 4` | `JUnit 5` |
|--------|-----------|-----------|
| Аннотации | `@Before`, `@After` | `@BeforeEach`, `@AfterEach` |
| Расширения | `@RunWith`, `@Rule` | `@ExtendWith` |
| Assertions | `Assert.assertThat` (Hamcrest, deprecated в 4.13) | `assertAll`, `assertThrows` |
| Параметризация | `@RunWith(Parameterized.class)` | `@ParameterizedTest` |
| Видимость методов | `public` обязателен | Можно `package-private` |

[JUnit 5.10.3 User Guide](https://docs.junit.org/5.10.3/user-guide/#overview-what-is-junit-5)

## Q5. Каков жизненный цикл теста в `JUnit 5`?

```java
// Jupiter 5.10.3, жизненный цикл по умолчанию, последовательный запуск.
// Что запишут два теста? Что изменится при @TestInstance(PER_CLASS)?
int count;
@BeforeEach void prepare() { count++; }
@Test void a() { System.out.println(count); }
@Test void b() { System.out.println(count); }
```

```mermaid
flowchart LR
    Class["Тестовый класс: count = 0"] --> TestA["@Test A"]
    Class --> TestB["@Test B"]
    Setup["@BeforeEach: count++"] -.-> TestA
    Setup -.-> TestB
```

По умолчанию движок Jupiter создаёт **новый экземпляр** тестового класса для каждого вызова обычного или параметризованного теста (`PER_METHOD` при отсутствии переопределения). Так поля экземпляра не «протекают» между тестами: каждый стартует с чистого состояния – это помогает независимости тестов. Статические поля и общие внешние ресурсы сами по себе не сбрасываются. В примере `PER_METHOD` даёт `1, 1`, а `PER_CLASS` даёт `1, 2` при последовательном запуске.

```mermaid
graph TD
    BA["@BeforeAll (static)"] --> NI["Новый экземпляр класса"]
    NI --> BE["@BeforeEach"]
    BE --> TEST["@Test метод"]
    TEST --> AE["@AfterEach"]
    AE --> NI2["Новый экземпляр для следующего теста"]
    NI2 --> BE
    AE --> AA["@AfterAll (static)"]

    style TEST fill:#4CAF50,color:#fff
    style BA fill:#2196F3,color:#fff
    style AA fill:#2196F3,color:#fff
```

Режим `@TestInstance(Lifecycle.PER_CLASS)` создаёт один экземпляр на весь класс. Это разрешает нестатические `@BeforeAll`/`@AfterAll` (удобно, когда подготовка зависит от полей экземпляра) и даёт возможность разделять состояние между тестами — но осторожно: общее изменяемое состояние нарушает изоляцию и порождает flaky-тесты, зависящие от порядка.

```java
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SharedStateTest {

    private final List<String> log = new ArrayList<>();

    @BeforeAll
    void initAll() { // Нестатический!
        log.add("init");
    }

    @Test
    void firstTest() {
        log.add("first");
        assertThat(log).containsExactly("init", "first");
    }
}
```

[Jupiter 5.10.3, жизненный цикл экземпляра](https://docs.junit.org/5.10.3/user-guide/#writing-tests-test-instance-lifecycle)

## Q6. (!) Какие `assertions` доступны в `JUnit 5`?

```text
Jupiter 5.10.3. Профиль вернул имя Ana, email без @ и active=true.
Контракт требует имя Anna, email с @ и active=true. Нужно получить диагностику всех независимых расхождений за один запуск.
```

### Стандартные `JUnit 5 Assertions`

```java
import static org.junit.jupiter.api.Assertions.*;

@Test
void demonstrateAssertions() {
    // Базовые
    assertEquals(5, calculator.add(2, 3));
    assertNotEquals(6, calculator.add(2, 3));
    assertTrue(calculator.isPositive(5));
    assertFalse(calculator.isPositive(-1));
    assertNull(missingUser);
    assertNotNull(existingUser);

    // С сообщением об ошибке
    assertEquals(8, calculator.multiply(2, 4), "2 * 4 должно быть 8");

    // С дельтой для float/double
    assertEquals(3.14, calculator.getPi(), 0.01);

    // Группировка – выполняет ВСЕ проверки, при обычном провале assertion
    assertAll("Проверка пользователя",
        () -> assertEquals("John", user.getName()),
        () -> assertEquals("john@mail.com", user.getEmail()),
        () -> assertTrue(user.isActive())
    );

    // Проверка исключений
    var ex = assertThrows(IllegalArgumentException.class,
        () -> calculator.divide(10, 0));
    assertEquals("Division by zero", ex.getMessage());

    // Таймаут
    assertTimeout(Duration.ofMillis(100), () -> service.fastOperation());
}
```

`assertAll` – ключевое отличие от `JUnit 4`: выполняет все вложенные проверки и собирает **все** провалы в один отчёт, а не падает на первом. Это экономит итерации: один прогон показывает все обычные провалы. В видимом сценарии их два. При невосстановимой ошибке, например `OutOfMemoryError`, Jupiter прекращает выполнение группы. `assertTimeout` ждёт, пока тело закончит работу в текущем потоке. `assertTimeoutPreemptively` использует другой поток, что важно для `ThreadLocal` и транзакций.

[Jupiter 5.10.3, Assertions](https://docs.junit.org/5.10.3/api/org.junit.jupiter.api/org/junit/jupiter/api/Assertions.html)

## Q7. (!) Что такое `AssertJ` и чем он лучше стандартных `assertions`?

```text
Профиль вернул список заказов с полями customer, status и total.
Для COMPLETED требуется проверить пары (100.0, Alice) и (200.0, Bob) именно в этом порядке. В списке есть и незавершённые заказы.
```

`AssertJ` – библиотека fluent assertions: проверки строятся цепочкой `assertThat(actual).isXxx()...`, что даёт читаемый код, автодополнение в IDE и информативные сообщения об ошибках (с наглядным diff). Это распространённая альтернатива обычным JUnit assertions и Hamcrest. Для списка из условия сначала отберите `COMPLETED`, затем извлеките пары полей и сравните их по порядку.

```java
import static org.assertj.core.api.Assertions.*;

@Test
void shouldDemonstrateAssertJ() {
    // Строки
    assertThat(name)
        .isNotBlank()
        .startsWith("Jo")
        .hasSize(4);

    // Числа
    assertThat(price)
        .isPositive()
        .isGreaterThan(10.0)
        .isCloseTo(99.99, within(0.01));

    // Коллекции
    assertThat(users)
        .hasSize(3)
        .extracting(User::getName)
        .containsExactly("Alice", "Bob", "Charlie");

    // Optional
    assertThat(Optional.of("value"))
        .isPresent()
        .contains("value");

    // Исключения
    assertThatThrownBy(() -> service.process(null))
        .isInstanceOf(NullPointerException.class)
        .hasMessageContaining("must not be null");

    // Коллекция объектов — проверка по нескольким полям
    assertThat(orders)
        .filteredOn(Order::getStatus, OrderStatus.COMPLETED)
        .extracting(Order::getTotal, Order::getCustomer)
        .containsExactly(
            tuple(100.0, "Alice"),
            tuple(200.0, "Bob")
        );
}
```

### Преимущества `AssertJ` над стандартными `assertions`

| Аспект | `JUnit Assertions` | `AssertJ` |
|--------|---------------------|-----------|
| Синтаксис | `assertEquals(expected, actual)` | `assertThat(actual).isEqualTo(expected)` |
| IDE autocomplete | Подсказки для методов и перегрузок | Подсказки с учётом типа объекта на каждом шаге |
| Сообщения об ошибках | Базовые | Детальные (показывает diff) |
| Коллекции | `assertTrue(list.contains(x))` | `assertThat(list).contains(x).hasSize(3)` |
| Цепочки | Нет | Да — fluent API |

## Q8. Что такое `AssertJ soft assertions`?

```text
AssertJ 3.27.3. Профиль содержит имя Ann, email без @ и возраст 22.
Ожидаются имя Anna, email с @ и возраст от 18 до 65. Тест должен сообщить все расхождения. Что произойдёт при пропуске завершающего шага?
```

`SoftAssertions` — аналог `assertAll` из JUnit, но для AssertJ: собирает провалы всех проверок и выбрасывает их разом, вместо остановки на первой. Обычный `assertThat` падает на первом несоответствии и скрывает остальные; soft-вариант показывает полную картину.

```java
@Test
void shouldValidateUserFields() {
    User user = userService.findById(1L);

    // Вариант 1: явный объект
    SoftAssertions softly = new SoftAssertions();
    softly.assertThat(user.getName()).isEqualTo("John");
    softly.assertThat(user.getEmail()).contains("@");
    softly.assertThat(user.getAge()).isBetween(18, 65);
    softly.assertAll();

    // Вариант 2: статический метод (JUnit 5 + AssertJ)
    SoftAssertions.assertSoftly(soft -> {
        soft.assertThat(user.getName()).isEqualTo("John");
        soft.assertThat(user.getEmail()).contains("@");
        soft.assertThat(user.getAge()).isBetween(18, 65);
    });
}
```

При пропуске `assertAll()` накопленные провалы ручного экземпляра не будут предъявлены раннеру. В `assertSoftly` финальная проверка встроена при нормальном завершении блока. В исходных данных два расхождения, а возраст проходит. Исключение за пределами assertion, например при обращении к `null`, может оборвать блок.

**Сценарий применения** — проверка нескольких независимых полей DTO/entity: видно сразу **все** несоответствия, а не только первое. Для логически связанных проверок (когда вторая бессмысленна без первой, например `isPresent()` перед `.get()`) soft-режим не нужен.

[AssertJ 3.27.3, SoftAssertions](https://javadoc.io/static/org.assertj/assertj-core/3.27.3/org/assertj/core/api/SoftAssertions.html)

## Q9. Как тестировать исключения?

```java
// Jupiter 5.10.3. Нужен точный тип IllegalArgumentException
// и сообщение "Username cannot be empty" именно от createUser.
// Подготовка зависимости тоже может бросить IllegalArgumentException.
UserService service = prepareService();
service.createUser("", "password");
```

Исключение – это часть контракта метода, поэтому его проверяют так же тщательно, как и возвращаемое значение. Подход: выполнить действие внутри лямбды, перехватить исключение и проверить его тип и сообщение. В лямбду включайте только действие под проверкой. `assertThrows` принимает указанный класс или подкласс, `assertThrowsExactly` с Jupiter 5.8 проверяет точный тип. Сообщение исключения сверяют через возвращённый объект, если текст является контрактом.

### `JUnit 5`: `assertThrows`

```java
@Test
void shouldThrowWithCorrectMessage() {
    var ex = assertThrowsExactly(IllegalArgumentException.class,
        () -> userService.createUser("", "password"));

    assertEquals("Username cannot be empty", ex.getMessage());
}
```

### `AssertJ`: `assertThatThrownBy`

```java
@Test
void shouldThrowCustomException() {
    assertThatThrownBy(() -> validator.validateEmail("invalid"))
        .isInstanceOf(ValidationException.class)
        .hasFieldOrPropertyWithValue("errorCode", "INVALID_EMAIL")
        .hasMessageContaining("Email format");
}
```

### С `Mockito`: имитация исключений от зависимости

```java
@Test
void shouldRetryOnTransientException() throws TimeoutException {
    // externalService.call() объявляет throws TimeoutException
    when(externalService.call())
        .thenThrow(new TimeoutException("Temporary"))
        .thenReturn("success");

    String result = retryService.callWithRetry();

    assertEquals("success", result);
    verify(externalService, times(2)).call();
}
```

### `assertDoesNotThrow` — проверка отсутствия исключений

```java
@Test
void shouldHandleNullGracefully() {
    assertDoesNotThrow(() -> service.processOptionalData(null));
}
```

## Q10. (!) Что такое `test doubles` (`mock`, `stub`, `spy`, `fake`)?

```text
Определите роли дублёров по классификации Джерарда Месароша.
A возвращает фиксированный ответ findById. В B дублёру заранее задают ожидание одного вызова send.
В C дублёр только записывает аргументы, а тест читает историю после действия.
D хранит записи репозитория в Map. E передаётся как параметр и остаётся неиспользованным.
```

```mermaid
flowchart LR
    Tests["Проверки компонента"] --> A["A. Возвращает заданный результат"]
    Tests --> B["B. Ожидание задают заранее"]
    Tests --> C["C. Тест читает историю после действия"]
    Tests --> D["D. Хранит данные в Map"]
    Tests --> E["E. Параметр не используется"]
```

`Test doubles` («тестовые дублёры», по аналогии с дублёрами в кино) – объекты, подменяющие реальные зависимости в тестах ради скорости, детерминизма и изоляции. Общий термин для всех видов подмен ввёл Gerard Meszaros (xUnit Test Patterns); ниже – пять основных типов, различающихся ролью в тесте. В A используется stub, в B mock, в C spy в классификации Meszaros, в D fake, в E dummy. [Martin Fowler, классификация Meszaros](https://martinfowler.com/articles/mocksArentStubs.html#TheDifferenceBetweenMocksAndStubs)

```mermaid
graph LR
    TD["Test Double"] --> DUMMY["Dummy<br/>Заглушка, не используется"]
    TD --> STUB["Stub<br/>Возвращает фиксированные данные"]
    TD --> SPY["Spy<br/>Записывает вызовы"]
    TD --> MOCK["Mock<br/>Программируемое поведение + верификация"]
    TD --> FAKE["Fake<br/>Упрощённая реализация"]

    style MOCK fill:#4CAF50,color:#fff
    style STUB fill:#FF9800,color:#fff
    style SPY fill:#2196F3,color:#fff
```

| Тип | Описание | Пример | Когда использовать |
|-----|----------|--------|-------------------|
| **Dummy** | Передаётся, но не используется | `new Object()` как параметр | Заполнение обязательных параметров |
| **Stub** | Возвращает фиксированные данные | `when(repo.findAll()).thenReturn(list)` | Контроль входных данных |
| **Mock** | Поведение + верификация вызовов | `verify(service).sendEmail(...)` | Проверка взаимодействий |
| **Spy** | Записывает взаимодействия | Тестовый отправитель, сохраняющий адреса вызовов | Проверка записей после действия |
| **Fake** | Рабочая упрощённая реализация | `InMemoryRepository` вместо JDBC | Сложная логика без инфраструктуры |

**На собеседовании** часто спрашивают: «Когда `mock`, а когда `stub`?» Короткий ответ: `mock` – когда проверяешь **взаимодействие** (что и с какими аргументами вызвали), `stub` – когда нужно лишь **подсунуть данные** на вход тестируемого кода. То есть mock завязан на поведение, stub – на состояние. `spy()` в Mockito обозначает частичную подмену с вызовами реальных методов по умолчанию (Q13). Технически в Mockito и тот, и другой создаётся через `mock()`; разница не в API, а в роли объекта в тесте. Подробнее про мокирование – в [интеграционных тестах](integration-testing-interview.md).

## Q11. (!) Как использовать `Mockito`?

```text
Mockito 5.11.0, клиентские зависимости UserRepository и EmailService изолированы.
Сервис запрашивает запись с ID 1 и возвращает Optional<User>. Регистрация должна также вызвать отправку письма. Нужно различить настройку, проверку эффекта и проверку результата.
```

`Mockito` создаёт тестовые дублёры. `when(...).thenReturn(...)` задаёт ответ зависимости. `verify(...)` проверяет взаимодействие после действия, если оно входит в контракт. Утверждение о результате `findById` проверяет отдельный `assertThat`.

### Подключение к `JUnit 5`

Фрагменты ниже образуют один класс. Для него нужны `mockito-junit-jupiter` и доменные типы сервиса, репозитория и отправителя.

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private UserService userService;
```

### Stubbing — настройка возвращаемых значений

```java
    @Test
    void shouldReturnUserWhenFound() {
        User expected = new User("john@example.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(expected));

        Optional<User> result = userService.findById(1L);

        assertThat(result).isPresent().contains(expected);
    }
```

### Verification — проверка вызовов

```java
    @Test
    void shouldSaveAndSendWelcomeEmail() {
        User user = new User("john@example.com");
        when(userRepository.save(any(User.class))).thenReturn(user);

        userService.registerUser("john@example.com", "password");

        verify(userRepository).save(any(User.class));
        verify(emailService).sendWelcomeEmail("john@example.com");
        verify(emailService, never()).sendPasswordResetEmail(anyString());
    }
```

### Void-методы

Два следующих теста демонстрируют синтаксис Mockito. Первый напрямую вызывает `emailService`, второй обращается к `userRepository`. Они пройдут, даже если убрать из `UserService` вызовы этих зависимостей. Чтобы проверить поведение сервиса, вызовите его метод и проверьте результат или предусмотренный контрактом эффект, как в двух предыдущих тестах.

```java
    @Test
    void shouldHandleVoidMethodException() {
        doThrow(new RuntimeException("SMTP down"))
            .when(emailService).sendWelcomeEmail("problem@mail.com");

        assertThrows(RuntimeException.class,
            () -> emailService.sendWelcomeEmail("problem@mail.com"));
        // Ненастроенный void-метод обычного мока ничего не делает.
    }
```

### `Argument Matchers`

```java
    @Test
    void shouldUseMatchers() {
        when(userRepository.findByEmail(anyString()))
            .thenReturn(Optional.of(new User()));
        when(userRepository.findById(eq(1L)))
            .thenReturn(Optional.of(new User()));

        assertThat(userRepository.findByEmail("john@example.com")).isPresent();
        assertThat(userRepository.findById(1L)).isPresent();

        // Если используется matcher, все аргументы этого вызова задаются matchers
        // verify(repo).save(eq(user), anyString()); — OK
        // verify(repo).save(user, anyString()); — ошибка!
    }
}
```

## Q12. Как работает `ArgumentCaptor` в `Mockito`?

```text
Mockito 5.11.0. createUser("john@example.com", "pass") внутри создаёт User и вызывает save(user).
Новый объект наружу не возвращается. Контракт требует проверить email, статус ACTIVE и наличие createdAt у переданного в репозиторий объекта.
```

`ArgumentCaptor` **захватывает** аргумент, который тестируемый код передал в метод мока, чтобы потом его проверить. Главный сценарий – когда объект-аргумент создаётся **внутри** тестируемого метода и недоступен снаружи: captor позволяет прочитать поля объекта и дать отдельную диагностику. Альтернатива для проверки предиката аргумента при `verify` – `argThat`.

```java
@Test
void shouldCaptureCreatedUser() {
    ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

    userService.createUser("john@example.com", "password");

    verify(userRepository).save(captor.capture());

    User captured = captor.getValue();
    assertThat(captured.getEmail()).isEqualTo("john@example.com");
    assertThat(captured.getCreatedAt()).isNotNull();
    assertThat(captured.getStatus()).isEqualTo(UserStatus.ACTIVE);
}
```

Начиная с Mockito 4.6.0 `@Captor` поддерживает параметры. Для параметра тестового метода здесь нужен `MockitoExtension` из `mockito-junit-jupiter`.

```java
@Test
void shouldCapture(@Captor ArgumentCaptor<User> captor) {
    userService.createUser("john@example.com", "pass");
    verify(userRepository).save(captor.capture());
    assertThat(captor.getValue().getEmail()).isEqualTo("john@example.com");
}
```

**Подводный камень**: `ArgumentCaptor` предназначен для `verify()` (проверка постфактум). При stubbing captor ухудшает локализацию ошибки и лишён значения до совпавшего вызова: для матчинга аргументов в `when()` есть `ArgumentMatcher` (`any()`, `eq()`, `argThat()`).

[Mockito 5.11.0, Captor](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/Captor.html)

## Q13. Чем отличается `Mock` от `Spy` в `Mockito`?

```java
// Mockito 5.11.0, стандартные настройки.
// Рассмотрите настройку get(0) для A и B независимо.
List<String> a = mock(List.class);
List<String> b = spy(new ArrayList<>());
when(a.get(0)).thenReturn("A");
when(b.get(0)).thenReturn("B");
```

Ключевая разница – в поведении по умолчанию. При стандартном `RETURNS_DEFAULTS` вызовы мокируемых методов дают значения по умолчанию (например, null/0/false или пустые контейнеры). У `spy(instance)` мокируемые методы по умолчанию выполняют реальный код на spy. Mockito копирует состояние исходного экземпляра при создании spy. Для дальнейших действий используйте сам spy. Mock используют для полной подмены зависимости, spy – для частичного мокирования, когда большую часть реального поведения нужно сохранить.

| Аспект | `Mock` | `Spy` |
|--------|--------|-------|
| Создание | `mock(List.class)` | `spy(new ArrayList<>())` |
| Поведение по умолчанию | Мокируемые методы возвращают значения выбранного `Answer` | Мокируемые методы по умолчанию выполняют **реальный** код |
| Когда мокировать | `when(mock.method()).thenReturn(...)` | `doReturn(...).when(spy).method()` |
| Применение | Полная замена зависимости | Частичное мокирование |

```java
@Test
void shouldDemonstrateSpy() {
    List<String> spy = spy(new ArrayList<>());

    spy.add("one");
    spy.add("two");
    assertEquals(2, spy.size()); // Реальный метод

    doReturn(100).when(spy).size(); // Перехват одного метода
    assertEquals(100, spy.size()); // Замоканный результат

    verify(spy).add("one"); // Верификация работает
}
```

**Подводный камень со `Spy`**: при использовании `when(spy.method()).thenReturn(...)` реальный метод **вызывается** при настройке stubbing. На пустом `ArrayList` вызов `get(0)` упадёт при настройке spy, а аналогичная настройка обычного мока пройдёт. Для spy используйте `doReturn("A").when(spy).get(0)` там, где реальный вызов нежелателен.

[Mockito 5.11.0, Mockito](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/Mockito.html)

## Q14. Как тестировать статические методы?

```text
Mockito 5.11.0 с настройками по умолчанию. Legacy-код вызывает IdSource.next(), который возвращает "local".
В потоке теста требуется подставить "order-42", параллельно IdSource.next() вызывает отдельный worker.
Как ограничить подмену одним сценарием и что вернёт каждый вызов?
```

Статические вызовы трудно тестировать, потому что их нельзя подменить через инъекцию зависимостей. API `MockedStatic` появился в Mockito 3.4.0 и требует inline mock maker (в Mockito 3/4 его можно подключить через `mockito-inline`, начиная с Mockito 5 он выбран по умолчанию). Регистрация действует только в текущем потоке до `close()`. `try` с ресурсами снимает её даже при провале теста. Worker из условия продолжит вызывать исходный метод.

```java
@Test
void shouldMockStaticMethod() throws Exception {
    ExecutorService worker = Executors.newSingleThreadExecutor();
    try (MockedStatic<IdSource> ids = mockStatic(IdSource.class)) {
        ids.when(IdSource::next).thenReturn("order-42");
        assertEquals("order-42", IdSource.next());
        Future<String> fromWorker = worker.submit(IdSource::next);
        assertEquals("local", fromWorker.get(2, TimeUnit.SECONDS));
    } finally {
        worker.shutdownNow();
    }
    assertEquals("local", IdSource.next());
}

static class IdSource {
    static String next() { return "local"; }
}
```

### Рекомендуемые альтернативы мокированию статики

1. **Не мокировать** — если метод чистый и детерминированный (`Math.abs`, `Collections.unmodifiableList`)
2. **Рефакторинг** — обернуть статический вызов в инстанс-метод и мокировать его:

```java
// Вместо прямого вызова UUID.randomUUID()
public class UuidGenerator {
    public UUID generate() {
        return UUID.randomUUID();
    }
}
// Теперь можно замокировать обычным mock(UuidGenerator.class)
```

[Mockito 5.11.0, MockedStatic](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/MockedStatic.html)

## Q15. Что такое `BDD`-стиль тестирования с `Mockito`?

```text
Mockito 5.11.0. Для регистрации repo.save должен вернуть сохранённый объект.
После вызова сервиса проверяются email в результате и отправка письма. Команда описывает сценарий в формате Given, When, Then.
```

`BDD` (Behavior-Driven Development) описывает тест в терминах `Given-When-Then` вместо `Arrange-Act-Assert`. Стандартный `when()` в Mockito настраивает ответ в блоке Given. Вызов сервиса относится к When. `BDDMockito` даёт синонимы (`given().willReturn()`, `then().should()`), которые читаются на одном языке с комментариями Given/When/Then:

```java
import static org.mockito.BDDMockito.*;

@Test
void shouldCreateUserSuccessfully() {
    // Given
    User user = new User("john@example.com");
    given(userRepository.save(any(User.class))).willReturn(user);

    // When
    User created = userService.createUser("john@example.com", "password");

    // Then
    assertThat(created.getEmail()).isEqualTo("john@example.com");
    then(userRepository).should().save(any(User.class));
    then(emailService).should().sendWelcomeEmail("john@example.com");
    then(emailService).should(never()).sendPasswordResetEmail(anyString());
}
```

| Стандартный стиль | BDD-стиль |
|-------------------|-----------|
| `when(...).thenReturn(...)` | `given(...).willReturn(...)` |
| `verify(mock).method()` | `then(mock).should().method()` |
| `doThrow(...).when(mock)` | `willThrow(...).given(mock)` |

## Q16. (!) Как правильно использовать `@InjectMocks`?

```java
// Mockito 5.11.0, тест с MockitoExtension.
@Mock OrderRepository repository;
@Mock PaymentGateway gateway;
@Mock NotificationService notifier;
@InjectMocks OrderService service;

// Единственный конструктор: OrderService(OrderRepository repo, PaymentGateway gateway).
// Третья зависимость задаётся сеттером setNotifier(NotificationService notifier).
```

`@InjectMocks` пытается собрать **реальный** объект из доступных `@Mock`/`@Spy`. В Mockito 5.11 выбирается самый большой конструктор. Если объект успешно создан им, Mockito не продолжает инъекцию через сеттеры и поля. В заданном сценарии `repo` и `gateway` попадут в конструктор, а третий mock через сеттер автоматически не попадёт.

```java
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private PaymentGateway paymentGateway;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private OrderService orderService; // Здесь все три зависимости входят в единственный конструктор

    @Test
    void shouldProcessOrder() {
        when(paymentGateway.charge(any())).thenReturn(PaymentResult.SUCCESS);

        orderService.processOrder(new Order(100.0));

        verify(orderRepository).save(any(Order.class));
        verify(notificationService).sendConfirmation(any());
    }
}
```

### Подводные камни `@InjectMocks`

1. **Неоднозначность по типу** – Mockito сопоставляет моки по типу; при setter/field injection одинаковый тип может разрешаться по имени. Для однотипных аргументов конструктора на подбор по имени полагаться нельзя. Лучше явный конструктор
2. **Не инъектирует примитивы** – значения конфигурации удобно передать вручную. Отсутствующий кандидат для ссылочного параметра конструктора может дать `null`, Mockito не гарантирует полноту сборки
3. **Порядок стратегий** — Mockito пробует сначала constructor injection, затем setter, затем field injection. Знать это важно, чтобы понимать, куда именно попадут моки
4. **Не создаёт Spring context** — это чистый Mockito, а не `@MockBean`; никакого автовайринга и AOP. Для многих команд `@InjectMocks` считается «магией» — явный конструктор в тесте читается понятнее

[Mockito 5.11.0, InjectMocks](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/InjectMocks.html)

## Q17. (!) Что такое `TDD` (Test-Driven Development)?

```text
Новый контракт factorial(n) для целых n от 0 до 12 включает 0 → 1 и 4 → 24.
Метод уже объявлен и всегда возвращает 0. Как провести небольшое изменение от первого теста до доработки структуры кода?
```

```mermaid
flowchart LR
    Contract["Контракт factorial: 0 → 1, 4 → 24"] --> Initial["Текущий метод: возвращает 0"]
    Initial --> Task["Нужно реализовать контракт и улучшить структуру кода"]
```

`TDD` — методология, в которой тест пишется **перед** реализацией. Работа идёт короткими итерациями по циклу **Red-Green-Refactor**: сначала падающий тест фиксирует требование, затем минимальный код делает его зелёным, и только потом код приводят в порядок — под защитой уже зелёных тестов.

```mermaid
graph LR
    RED["🔴 RED<br/>Написать падающий тест"] --> GREEN["🟢 GREEN<br/>Минимальная реализация"]
    GREEN --> REFACTOR["🔵 REFACTOR<br/>Улучшить код"]
    REFACTOR --> RED

    style RED fill:#f44336,color:#fff
    style GREEN fill:#4CAF50,color:#fff
    style REFACTOR fill:#2196F3,color:#fff
```

### Пример цикла `TDD`

**1. RED** — написать тест для ещё не реализованной функциональности:

```java
@Test
void shouldCalculateFactorial() {
    Calculator calc = new Calculator();
    assertEquals(1, calc.factorial(0));
    assertEquals(1, calc.factorial(1));
    assertEquals(6, calc.factorial(3));
    assertEquals(24, calc.factorial(4));
}
```

**2. GREEN** — минимальный код для прохождения теста:

```java
public int factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}
```

**3. REFACTOR** — улучшить код, сохраняя зелёные тесты:

```java
public int factorial(int n) {
    int result = 1;
    for (int i = 2; i <= n; i++) {
        result *= i;
    }
    return result;
}
```

В пределах `0..12` обе реализации дают одинаковый результат. Валидация отрицательных чисел меняла бы контракт, поэтому для неё нужен новый падающий тест и отдельная итерация. За пределами диапазона `int` переполняется, начиная с `13!`.

### Преимущества `TDD`

- **Тестируемость by design** — раз тест пишется первым, код сразу проектируется с развязанными зависимостями (иначе тест не написать)
- **Высокое покрытие бизнес-логики** — каждая ветка кода появляется ради конкретного теста, мёртвого непротестированного кода почти не возникает
- **Тесты как живая документация** — набор тестов описывает все ожидаемые сценарии работы класса

### Когда `TDD` не подходит

- **Прототипы и исследовательский код** — требования меняются быстрее, чем окупаются тесты
- **UI-логика с частой сменой дизайна** — тесты ломаются при каждом редизайне
- **Код с тяжёлыми внешними зависимостями** — здесь полезнее интеграционные тесты, чем моки на каждый вызов

## Q18. Чем `TDD` отличается от `BDD`?

```text
Команда согласовала пример: покупатель PREMIUM платит 85 из исходных 100.
Разработчик завтра добавляет правило скидки, аналитик хочет обсуждать примеры до реализации. Как совместить подходы к формированию сценария и к циклу разработки?
```

Коротко: `BDD` – это эволюция `TDD`, сместившая фокус с «правильно ли реализован метод» на «правильно ли ведёт себя система с точки зрения бизнеса». TDD задаёт цикл реализации с тестом и рефакторингом. BDD помогает участникам сформулировать наблюдаемое поведение на общих примерах. Один доменный сценарий может стать тестом, ведущим разработку. Они не взаимоисключают друг друга – на практике часто сочетаются.

| Аспект | `TDD` | `BDD` |
|--------|-------|-------|
| Фокус | Цикл реализации вокруг проверяемого требования | Согласование поведения на примерах |
| Язык | Зависит от теста | Доменный, например Given-When-Then |
| Аудитория | Разработчики | Разработчики + бизнес-аналитики |
| Инструменты | `JUnit`, `Mockito` | `Cucumber`, `Spock`, `JBehave` |
| Гранулярность | Зависит от границы теста | Сценарий поведения |

```java
// TDD-стиль
@Test
void calculateDiscount_premiumUser_returns15Percent() {
    assertEquals(85.0, service.calculatePrice(100.0, UserType.PREMIUM), 0.01);
}

// BDD-стиль (с Mockito BDD)
@Test
void shouldApply15PercentDiscountForPremiumUsers() {
    // Given
    given(userService.getUserType(userId)).willReturn(UserType.PREMIUM);
    // When
    double price = pricingService.calculatePrice(100.0, userId);
    // Then
    assertThat(price).isEqualTo(85.0);
}
```

## Q19. (!) Что такое `parameterized tests`?

```text
Jupiter 5.10.3 с junit-jupiter-params. Один контракт валидатора применяется к null, "", " " и "\t".
Для каждого входа нужен отдельный результат в отчёте и обычный @BeforeEach перед вызовом.
```

`Parameterized tests` прогоняют один и тот же тестовый метод с **разными наборами входных данных** – вместо копирования метода ради каждого случая. Каждый набор даёт отдельный вызов со своим жизненным циклом, включая `@BeforeEach`. Четыре входа из условия дадут четыре вызова. Требуют зависимость `junit-jupiter-params`.

### `@ValueSource` — простые значения

```java
@ParameterizedTest
@ValueSource(ints = {1, 2, 3, 4, 5})
void shouldReturnTrueForPositiveNumbers(int number) {
    assertTrue(calculator.isPositive(number));
}

@ParameterizedTest
@ValueSource(strings = {"", " ", "\t", "\n"})
void shouldDetectBlankStrings(String input) {
    assertTrue(StringUtils.isBlank(input));
}

@ParameterizedTest
@NullAndEmptySource // null + пустая строка
@ValueSource(strings = {" ", "\t"})
void shouldRejectInvalidInput(String input) {
    assertFalse(validator.isValid(input));
}
```

### `@EnumSource` — перебор enum-значений

```java
@ParameterizedTest
@EnumSource(value = OrderStatus.class, names = {"PENDING", "PROCESSING"})
void shouldAllowCancellation(OrderStatus status) {
    Order order = new Order(status);
    assertTrue(order.canCancel());
}

@ParameterizedTest
@EnumSource(value = OrderStatus.class, mode = EnumSource.Mode.EXCLUDE,
            names = {"DELIVERED", "CANCELLED"})
void shouldAllowModification(OrderStatus status) {
    Order order = new Order(status);
    assertTrue(order.canModify());
}
```

## Q20. Как использовать `@MethodSource` и `@CsvSource`?

```text
Jupiter 5.10.3 и Java 17. Один набор содержит ("abc", 2, "abcabc"). Второй содержит (Order, boolean),
где Order создаётся в Java-коде. В классе жизненный цикл по умолчанию. Какие источники подходят каждому набору?
```

Это два источника данных для параметризованных тестов, закрывающих разные потребности. `@CsvSource` – для простых табличных данных, которые помещаются в аннотацию строкой. `@MethodSource` – когда параметры это сложные объекты, которые нельзя записать литералом: их можно строить в методе, например с результатом `Stream<Arguments>`. Фабрика в тестовом классе статическая при `PER_METHOD` и может быть нестатической при `PER_CLASS`. Внешняя фабрика статическая. `textBlock` здесь использует Java 17.

### `@MethodSource` — данные из метода

```java
@ParameterizedTest
@MethodSource("provideValidEmails")
void shouldAcceptValidEmails(String email, String domain) {
    assertThat(validator.isValidEmail(email)).isTrue();
    assertThat(validator.extractDomain(email)).isEqualTo(domain);
}

static Stream<Arguments> provideValidEmails() {
    return Stream.of(
        Arguments.of("user@example.com", "example.com"),
        Arguments.of("admin@company.org", "company.org"),
        Arguments.of("test+tag@gmail.com", "gmail.com")
    );
}
```

### `@CsvSource` — табличные данные

```java
@ParameterizedTest
@CsvSource(delimiter = '|', textBlock = """
    hello  | 3 | hellohellohello
    abc    | 2 | abcabc
    ''     | 5 | ''
    x      | 1 | x
    """)
void shouldRepeatString(String input, int times, String expected) {
    assertEquals(expected, StringUtils.repeat(input, times));
}
```

### `@CsvFileSource` — данные из файла

```java
@ParameterizedTest
@CsvFileSource(resources = "/test-data/users.csv", numLinesToSkip = 1)
void shouldValidateUserFromFile(String email, String password, boolean valid) {
    assertEquals(valid, validator.isValid(email, password));
}
```

[Jupiter 5.10.3, источники аргументов](https://docs.junit.org/5.10.3/user-guide/#writing-tests-parameterized-tests-sources)

## Q21. Что такое `DynamicTest` и когда использовать `@TestFactory`?

```text
Jupiter 5.10.3. Список кодов читается из локального файла во время прогона, сегодня там три строки.
Один метод с @TestFactory возвращает три DynamicTest. Сколько раз выполнится @BeforeEach и где создавать независимую изменяемую фикстуру?
```

`@Test` описывает один тест, `@ParameterizedTest` получает набор аргументов перед исполнением вызовов во время запуска. `@TestFactory` создаёт динамические узлы во время запуска: метод возвращает поток `DynamicTest`, число и содержимое которых определяются во время выполнения. Это нужно, когда набор проверок заранее неизвестен – например, данные приходят из внешнего источника (файл, БД, API):

```java
@TestFactory
Stream<DynamicTest> shouldValidateAllCountryCodes() {
    Map<String, String> countryCodes = Map.of(
        "RU", "Russia", "US", "United States", "DE", "Germany"
    );

    return countryCodes.entrySet().stream()
        .map(entry -> dynamicTest(
            "Код " + entry.getKey() + " → " + entry.getValue(),
            () -> {
                Country country = countryService.findByCode(entry.getKey());
                assertThat(country.getName()).isEqualTo(entry.getValue());
            }
        ));
}
```

**Отличие от `@ParameterizedTest`**: `@BeforeEach` и `@AfterEach` оборачивают вызов фабрики, по одному разу в примере с тремя потомками. Для каждого `DynamicTest` они отдельно не вызываются. Если состояние изменяемое, создайте его в лямбде конкретного теста. `DynamicContainer` позволяет добавить вложенную структуру.

[Jupiter 5.10.3, Dynamic Tests](https://docs.junit.org/5.10.3/user-guide/#writing-tests-dynamic-tests)

## Q22. (!) Как организовать структуру тестов?

```text
Обычный Gradle Java-проект без JPMS. UserService находится в src/main/java/com/example/service,
пакет com.example.service. У класса есть package-private метод. Где разместить тест и какое объявление package нужно?
```

Базовый принцип — тесты зеркалят структуру продуктового кода: тот же пакет, что и тестируемый класс, но в каталоге `src/test/java`. Это даёт доступ к `package-private` методам и однозначное соответствие «класс ↔ его тест».

### Структура проекта

```text
src/
├── main/java/com/example/
│   ├── domain/       User.java, Order.java
│   ├── service/      UserService.java, OrderService.java
│   └── repository/   UserRepository.java
└── test/java/com/example/
    ├── domain/        UserTest.java, OrderTest.java
    ├── service/       UserServiceTest.java, OrderServiceTest.java
    ├── repository/    UserRepositoryTest.java
    └── testutil/      TestUserBuilder.java, TestOrderFactory.java
```

### Правила организации

1. **Пакет теста = пакет продуктового кода** — доступ к `package-private` методам
2. **Один тестовый класс на один продуктовый класс** (обычно)
3. **Test utilities** — билдеры, фабрики, вспомогательные классы в отдельном пакете `testutil`
4. **Никакого production-кода в тестовой директории**

```java
// Использование @Nested для группировки внутри класса
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository repository;
    @InjectMocks UserService service;

    @Nested
    class CreateUser {
        @Test void shouldCreateWithValidData() { /* ... */ }
        @Test void shouldRejectDuplicateEmail() { /* ... */ }
    }

    @Nested
    class FindUser {
        @Test void shouldReturnUserById() { /* ... */ }
        @Test void shouldReturnEmptyForNonExistentId() { /* ... */ }
    }
}
```

## Q23. Что такое `@Nested` и зачем группировать тесты?

```text
Jupiter 5.10.3. Внешний класс в @BeforeEach создаёт Calculator, нестатический внутренний
класс Addition имеет собственный @BeforeEach и два @Test. Как получить общее состояние без зависимости между двумя тестами?
```

`@Nested` помечает вложенный тестовый класс в `JUnit 5` и служит для группировки тестов по логическим сценариям внутри одного файла. Каждый `@Nested` класс может иметь собственные `@BeforeEach`/`@AfterEach` для своей подготовки и обращается к полям внешнего экземпляра. Внешний `@BeforeEach` запускается перед внутренним `@BeforeEach` для каждого вложенного теста. Это порядок жизненного цикла, а не наследование Java.

```java
@DisplayName("Calculator")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Nested
    @DisplayName("Сложение")
    class Addition {
        @Test void shouldAddPositives() {
            assertEquals(5, calculator.add(2, 3));
        }

        @Test void shouldAddNegatives() {
            assertEquals(-5, calculator.add(-2, -3));
        }

        @Nested
        @DisplayName("С нулём")
        class WithZero {
            @Test void shouldReturnSameNumber() {
                assertEquals(5, calculator.add(5, 0));
            }
        }
    }

    @Nested
    @DisplayName("Деление")
    class Division {
        @Test void shouldDivide() {
            assertEquals(2.5, calculator.divide(5, 2));
        }

        @Test void shouldThrowOnDivisionByZero() {
            assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));
        }
    }
}
```

В IDE это даёт иерархическое дерево тестов (Calculator → Сложение → С нулём), которое читается как спецификация поведения класса — навигация и понимание структуры становятся проще.

[Jupiter 5.10.3, Nested Tests](https://docs.junit.org/5.10.3/user-guide/#writing-tests-nested)

## Q24. Что такое `test fixtures` и `test data builders`?

```text
Два теста проверяют переходы статуса пользователя. Для сценариев нужны разные email и status,
но остальные семь полей должны быть валидны. Данные изменяемые, запуск тестов в произвольном порядке.
```

**Test fixture** — это зафиксированное исходное состояние (объекты и зависимости), с которого стартует каждый тест. **Test data builder** — паттерн для удобного создания тестовых объектов с осмысленными значениями по умолчанию. Вместе они борются с дублированием и шумом в подготовке данных.

### `Test fixture` — подготовка состояния

`@BeforeEach` заново настраивает состояние перед каждым тестом. Билдер хранит шаблон, а `build()` в примере создаёт новый объект, поэтому тесты могут независимо менять статус.

```java
class OrderServiceTest {
    private OrderService service;
    private User testUser;

    @BeforeEach
    void setUp() {
        service = new OrderService(mock(OrderRepository.class));
        testUser = new User("test@mail.com", UserType.REGULAR);
    }
}
```

### `Test Data Builder` — паттерн для создания объектов

```java
public class TestUserBuilder {
    private String email = "default@example.com";
    private String name = "John Doe";
    private UserStatus status = UserStatus.ACTIVE;

    public TestUserBuilder email(String email) { this.email = email; return this; }
    public TestUserBuilder name(String name) { this.name = name; return this; }
    public TestUserBuilder inactive() { this.status = UserStatus.INACTIVE; return this; }

    public User build() {
        User user = new User(email, name);
        user.setStatus(status);
        return user;
    }

    public static TestUserBuilder aUser() { return new TestUserBuilder(); }
}

// Использование
@Test
void shouldDeactivateUser() {
    User user = aUser().email("john@mail.com").build();
    service.deactivate(user);
    assertThat(user.getStatus()).isEqualTo(UserStatus.INACTIVE);
}

@Test
void shouldActivateUser() {
    User user = aUser().email("alice@example.com").inactive().build();
    service.activate(user);
    assertThat(user.getStatus()).isEqualTo(UserStatus.ACTIVE);
}
```

Преимущество билдера — тест задаёт только те поля, что важны для проверяемого сценария (`aUser().inactive()`), а остальное берётся из дефолтов. Это делает намерение теста очевидным. **Альтернатива** — библиотеки `Instancio`, `EasyRandom` для автоматической генерации тестовых объектов, когда конкретные значения полей не важны.

## Q25. Какие существуют конвенции именования тестов?

```text
В отчёте CI упал test7. Он вызывает findById(99), когда записи нет, и ожидает Optional.empty().
Команда придерживается единого стиля имён. Как назвать сценарий, чтобы по названию было понятно, что проверяется?
```

Имя теста должно отвечать на вопрос «какое поведение проверяется», чтобы при падении было ясно, что сломалось, не открывая код. Жёсткого стандарта нет — есть несколько распространённых стилей:

| Стиль | Пример | Когда использовать |
|-------|--------|-------------------|
| `should...` | `shouldReturnEmptyList()` | Короткое описание результата |
| `Method_Condition_Result` | `findById_NonExistent_ReturnsEmpty()` | Чёткая привязка к методу |
| `given_when_then` | `givenInactiveUser_whenLogin_thenThrows()` | BDD-стиль |
| `@DisplayName` | `@DisplayName("Должен вернуть пустой список")` | Русскоязычные описания |

```java
class UserServiceTest {
    // Стиль should
    @Test void shouldCreateUserWithValidData() { }
    @Test void shouldThrowWhenEmailIsDuplicate() { }

    // Стиль Method_Condition_Result
    @Test void createUser_DuplicateEmail_ThrowsException() { }
    @Test void findById_ExistingId_ReturnsUser() { }

    // Стиль с @DisplayName
    @Test
    @DisplayName("Должен отклонить пользователя с невалидным email")
    void rejectInvalidEmail() { }
}
```

Главное — **единообразие** в пределах проекта. Имя теста должно описывать **поведение**, а не реализацию.

## Q26. Как тестировать приватные методы?

```text
Calculator.calculateTotal(100.00) вызывает private calculateTax внутри. Ставка 20%, результат имеет scale 2.
Требуется тест контракта суммы. Возможен рефакторинг внутреннего алгоритма.
```

Короткий ответ — обычно их не нужно тестировать напрямую. Приватный метод — деталь реализации, а тесты должны проверять **поведение через публичный API**: вызвав публичный метод, вы автоматически прогоняете и приватную логику внутри него. Если же приватный метод настолько сложен, что хочется тестировать его отдельно, — это сигнал, что он претендует на отдельный класс с собственным публичным контрактом.

### Рекомендуемые подходы (по приоритету)

**1. Тестирование через публичные методы** (предпочтительно):

```java
@Test
void shouldCalculateTotalIncludingTax() {
    // Приватный calculateTax() тестируется косвенно
    BigDecimal total = calculator.calculateTotal(new BigDecimal("100"));
    assertEquals(new BigDecimal("120.00"), total); // 100 + 20% tax
}
```

**2. Выделение в отдельный класс** (если логика сложная):

```java
// Приватную логику вынести в TaxCalculator с публичным API
public class TaxCalculator {
    public BigDecimal calculate(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.20"));
    }
}
```

**3. Package-private видимость** (компромисс):

```java
class Calculator {
    // Изменено с private на package-private для тестирования
    BigDecimal calculateTax(BigDecimal amount) { /* ... */ }
}
```

**4. Reflection** — крайний случай для legacy-кода, **не рекомендуется**.

## Q27. Как тестировать асинхронный код (`CompletableFuture`)?

```text
Java 17. processAsync возвращает CompletableFuture<String>. Отдельное обновление статуса запускается
после его завершения. По контракту тест должен проверить значение и статус с ограниченным временем ожидания.
```

Главная задача – дождаться завершения асинхронной операции, не полагаясь на «угаданную» задержку. Два подхода: для `CompletableFuture` можно ждать `get(timeout, unit)` с ограничением времени; для побочных эффектов, происходящих когда-то потом (обновление статуса в фоне), используют опрос условия через `Awaitility`.

### `CompletableFuture.join()` / `get()`

```java
@Test
void shouldProcessAsyncResult() throws Exception {
    CompletableFuture<String> future = service.processAsync("data");

    String result = future.get(1, TimeUnit.SECONDS);
    assertThat(result).isEqualTo("processed: data");
}

@Test
void shouldHandleAsyncTimeout() {
    CompletableFuture<String> future = new CompletableFuture<>();

    assertThrows(TimeoutException.class,
        () -> future.get(100, TimeUnit.MILLISECONDS));
}
```

`join()` ждёт без собственного лимита и оборачивает сбой в `CompletionException`. `get` с ограничением может бросить `TimeoutException`, а сбой операции оборачивает в `ExecutionException`. Таймаут ожидания сам по себе future не отменяет. Успех future не доказывает более поздний побочный эффект.

### `Awaitility` — ожидание условия

```java
@Test
void shouldUpdateStatusEventually() {
    service.startAsyncProcess(orderId);

    await()
        .atMost(5, TimeUnit.SECONDS)
        .pollInterval(100, TimeUnit.MILLISECONDS)
        .until(() -> orderRepository.findById(orderId).getStatus(),
               equalTo(OrderStatus.COMPLETED));
}
```

**Важно**: никогда не использовать `Thread.sleep()` в тестах — это flaky и медленно. Подробнее о тестировании асинхронного кода — в [Java Concurrency](../programming-languages/java/java-concurrency-interview.md).

[Java SE 17, CompletableFuture](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/CompletableFuture.html)

## Q28. Как тестировать код с зависимостью от времени (`Clock`)?

```java
// Java 17. Подписка истекает включительно в expiresAt.
// Нужны проверки за 1 нс до этой границы и точно на ней.
Instant expiresAt = Instant.parse("2026-04-12T10:00:00Z");
boolean expired = !expiresAt.isAfter(Instant.now());
```

Прямое чтение системных часов мешает воспроизводимо проверять пограничные моменты. Решение – инъекция `java.time.Clock`: продуктовый код берёт текущее время не у системы, а у переданного `Clock`. В тесте подсовывают `Clock.fixed(...)` с заранее известным моментом, и поведение становится воспроизводимым:

```java
// Production код
public class SubscriptionService {
    private final Clock clock;

    public SubscriptionService(Clock clock) {
        this.clock = clock;
    }

    public boolean isExpired(Subscription sub) {
        return !sub.getExpiresAt().isAfter(clock.instant());
    }
}

// Тест
@Test
void shouldDetectExpiredSubscription() {
    Clock fixedClock = Clock.fixed(
        Instant.parse("2026-04-12T10:00:00Z"),
        ZoneId.of("UTC")
    );
    var service = new SubscriptionService(fixedClock);

    Instant now = fixedClock.instant();
    assertThat(service.isExpired(new Subscription(now.plusNanos(1)))).isFalse();
    assertThat(service.isExpired(new Subscription(now))).isTrue();
}
```

Для тестируемых правил с абсолютными сроками удобно передавать `Clock` и упражнять обе стороны границы. `Instant` задаёт абсолютный момент. Для локального календарного правила дополнительно фиксируйте часовую зону. В Spring `Clock` можно передать как `@Bean`.

## Q29. Как тестировать `Stream API` и `Optional`?

```text
Java 17, AssertJ 3.27.3. service.activeNames(users) возвращает Stream<String>.
Во входном списке по порядку идут Alice (active), Bob (inactive), Charlie (active).
Контракт сохраняет порядок активных пользователей. Для поиска в репозитории есть
Alice с адресом alice@example.com, а unknown@example.com отсутствует.
Метод service.findByEmail(email) возвращает Optional<User>.
Как проверить порядок активных имён в результате service.activeNames(users)
и оба исхода service.findByEmail(email) для указанных адресов?
```

`Stream` представляет ленивый одноразовый конвейер, `Optional` представляет наличие или отсутствие значения. Для результата фильтра проверяйте содержимое и, если это часть контракта, порядок. Для `Stream` – один раз собрать фактический результат сервиса через `toList()` и сверить с ожидаемыми значениями. Для `Optional` в примере AssertJ проверяет содержимое через `hasValueSatisfying()`, а отсутствие через `isEmpty()`.

### `Stream` — собрать и проверить

```java
@Test
void shouldFilterActiveUsers() {
    List<User> users = List.of(
        aUser().name("Alice").build(),
        aUser().name("Bob").inactive().build(),
        aUser().name("Charlie").build()
    );

    List<String> activeNames = service.activeNames(users).toList();

    assertThat(activeNames).containsExactly("Alice", "Charlie");
}
```

### `Optional` — `AssertJ` API

```java
@Test
void shouldFindAliceAndReturnEmptyForUnknownAddress() {
    // service использует мок repository.
    User alice = aUser().name("Alice").email("alice@example.com").build();
    when(repository.findByEmail("alice@example.com")).thenReturn(Optional.of(alice));
    when(repository.findByEmail("unknown@example.com")).thenReturn(Optional.empty());

    Optional<User> found = service.findByEmail("alice@example.com");
    assertThat(found).hasValueSatisfying(user -> {
        assertThat(user.getName()).isEqualTo("Alice");
        assertThat(user.getEmail()).isEqualTo("alice@example.com");
    });

    Optional<User> notFound = service.findByEmail("unknown@example.com");
    assertThat(notFound).isEmpty();
}
```

## Q30. Как тестировать многопоточный код?

```text
Десять задач должны выполнить по одному increment() общего счётчика. Тест проверяет итог после завершения
всех задач и должен обнаружить зависание или исключение в worker. Планировщик не гарантирует одновременный старт.
```

Многопоточный код тестировать сложно: исход зависит от планировщика потоков, поэтому баг может проявляться раз в сотню запусков, а тест — давать ложную уверенность. Главная стратегия — по возможности **избегать** тестирования самого параллелизма и вынести чистую логику отдельно. Если concurrency проверять всё же нужно, синхронизируют потоки явно, а не через `sleep`. Рекомендуемые подходы:

### 1. Выделить логику из многопоточного контекста

```java
// Вместо тестирования потоков — тестируем чистую логику
@Test
void shouldProcessItemCorrectly() {
    // Тестируем processItem(), а не запуск в ExecutorService
    Result result = processor.processItem(item);
    assertThat(result.isSuccess()).isTrue();
}
```

### 2. `CountDownLatch` для синхронизации

```java
@Test
void shouldHandleConcurrentAccess() throws Exception {
    int threadCount = 10;
    CountDownLatch start = new CountDownLatch(1);
    AtomicInteger counter = new AtomicInteger();
    ExecutorService executor = Executors.newFixedThreadPool(threadCount);
    List<Future<Integer>> results = new ArrayList<>();
    try {
        for (int i = 0; i < threadCount; i++) {
            results.add(executor.submit(() -> {
                start.await();
                return counter.incrementAndGet();
            }));
        }
        start.countDown();
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
        for (Future<Integer> result : results) {
            result.get(deadline - System.nanoTime(), TimeUnit.NANOSECONDS);
        }
        assertEquals(threadCount, counter.get());
    } finally {
        executor.shutdownNow();
    }
}
```

Защёлка открывает общий стартовый шлюз. Она не гарантирует одновременное выполнение задач. `Future.get` ждёт в пределах общего бюджета и сообщает исключение задачи. Результат `10` подтверждает проверенный сценарий, успешный прогон не перечисляет все возможные чередования операций.

### 3. `Awaitility` для асинхронных проверок

```java
@Test
void shouldEventuallyComplete() {
    service.startBackgroundTask();

    await().atMost(Duration.ofSeconds(5))
           .until(service::isTaskComplete);
}
```

Подробнее о многопоточности — в [Java Concurrency](../programming-languages/java/java-concurrency-interview.md).

## Q31. Что такое `@TempDir` и зачем он нужен?

```text
Jupiter 5.10.3 с настройками очистки по умолчанию. Два теста записывают report.txt с разным содержимым.
Есть выбор между параметром Path у каждого теста и общим статическим Path. Что произойдёт с файлами?
```

`@TempDir` (`JUnit 5`) – аннотация для поля или параметра типа `Path`/`File`: JUnit создаёт каталог для области аннотированного параметра или поля и по умолчанию рекурсивно удаляет его в конце этой области (`ALWAYS`). Параметр тестового метода подходит для раздельных каталогов, статическое поле разделяет один каталог между методами класса. С Jupiter 5.9 режим очистки можно переопределить на `ON_SUCCESS` или `NEVER`. Это снимает рутину ручного создания и, главное, очистки файлов – забытый `delete()` в `@AfterEach` больше не оставляет мусор и не делает тесты зависимыми друг от друга:

```java
@Test
void shouldWriteAndReadFile(@TempDir Path tempDir) throws IOException {
    Path file = tempDir.resolve("test-output.txt");
    Files.writeString(file, "Hello, World!");

    String content = Files.readString(file);
    assertThat(content).isEqualTo("Hello, World!");
    // tempDir и все файлы в ней удалятся автоматически
}

// Статическое поле: общий каталог на класс
@TempDir
static Path sharedTempDir;

@Test
void shouldCreateLogFile() throws IOException {
    Path logFile = sharedTempDir.resolve("app.log");
    logger.writeToFile(logFile, "Entry 1");
    assertThat(Files.exists(logFile)).isTrue();
}
```

Используется для тестирования файловых операций (export, import, сериализация) без ручной очистки.

[Jupiter 5.10.3, TempDir](https://docs.junit.org/5.10.3/user-guide/#writing-tests-built-in-extensions-TempDirectory)

## Q32. Как тестировать логирование?

```text
Logback. По контракту первая попытка возвращает временный отказ и создаёт событие WARN с шаблоном
"Retry attempt {}" и аргументом 1. Тесту нужно проверить событие и не оставить слушателя после ошибки проверки.
```

Логи проверяют редко и только когда они — часть контракта (аудит, security-события). Техника: подключить к логгеру тестовый аппендер, который копит события в памяти, выполнить код и проверить накопленный список. Главный вопрос — не «как», а «нужно ли»: для большинства отладочных логов ответ отрицательный.

### Подход 1: `ListAppender` (Logback)

```java
@Test
void shouldLogWarningOnRetry() {
    Logger logger = (Logger) LoggerFactory.getLogger(RetryService.class);
    ListAppender<ILoggingEvent> appender = new ListAppender<>();
    appender.start();
    logger.addAppender(appender);

    try {
        retryService.callWithRetry();

        assertThat(appender.list)
            .extracting(ILoggingEvent::getMessage, ILoggingEvent::getLevel,
                        e -> e.getArgumentArray() == null ? null : e.getArgumentArray()[0])
            .contains(tuple("Retry attempt {}", Level.WARN, 1));
    } finally {
        logger.detachAppender(appender);
        appender.stop();
    }
}
```

Фикстура пишет только указанное параметризованное событие. `getMessage()` даёт шаблон, `getFormattedMessage()` даёт текст `Retry attempt 1`. Для общего логгера в параллельных тестах нужна изоляция или фильтрация событий.

### Подход 2: Не тестировать

Логирование — побочный эффект, а не бизнес-логика. Тестировать стоит только **критичные** логи (аудит, security events). Для остального — достаточно ручной проверки при разработке.

## Q33. Как тестировать `equals`/`hashCode`/`toString`?

```text
У Money равенство зависит от amount и currency. Технический traceId исключён из контракта.
У User строковое представление должно содержать имя и скрывать переданное тестовое значение credential.
```

Контракт `equals`/`hashCode` имеет много тонких требований (рефлексивность, симметричность, транзитивность, согласованность с `hashCode`), и проверять их вручную – долго и ненадёжно. Поэтому для `equals`/`hashCode` используют `EqualsVerifier`, который автоматически проверяет основные свойства контракта на сгенерированных примерах. Он дополняет тесты предметного равенства. Java задаёт общий контракт текстового представления `toString`, а точный прикладной формат определяется классом. Обычно его проверяют точечно – что в строку попали ключевые поля и не попали чувствительные.

### `EqualsVerifier` — автоматическая проверка контракта

```java
@Test
void shouldSatisfyEqualsContract() {
    EqualsVerifier.forClass(Money.class)
        .withOnlyTheseFields("amount", "currency") // Исключить id и т.д.
        .verify();
    // Проверяет: рефлексивность, симметричность, транзитивность,
    // null-обработку, consistency, hashCode consistency
}
```

### Ручная проверка `toString`

```java
@Test
void shouldContainKeyFieldsInToString() {
    String credential = "fixture-credential-42";
    User user = new User("john@mail.com", "John", credential);
    String str = user.toString();

    assertThat(str)
        .contains("john@mail.com")
        .contains("John")
        .doesNotContain(credential);
}
```

## Q34. (!) Как измерить покрытие кода (`JaCoCo`)?

```text
Gradle Java-проект, JaCoCo анализирует байт-код с номерами строк. На строке if выполнена одна ветвь.
Нужны HTML/XML и отдельный порог покрытия ветвей для CI. Что покажут разные счётчики и какая задача проверяет порог?
```

`JaCoCo` (Java Code Coverage) измеряет, какая доля продуктового кода была выполнена во время прогона тестов: строки, ветви, методы, классы. Работает через инструментацию байт-кода во время теста и формирует HTML/XML-отчёт. Интеграция с `Gradle`:

```groovy
plugins {
    id 'jacoco'
}

jacocoTestReport {
    dependsOn test
    reports {
        html.required = true
        xml.required = true  // Для SonarQube
    }
}

check.dependsOn jacocoTestCoverageVerification

jacocoTestCoverageVerification {
    dependsOn test
    violationRules {
        rule {
            limit {
                counter = 'LINE'
                minimum = 0.80 // 80% покрытие строк
            }
        }
        rule {
            limit {
                counter = 'BRANCH'
                minimum = 0.70 // 70% покрытие ветвей
            }
        }
    }
}
```

### Типы покрытия

| Метрика | Описание |
|---------|----------|
| Line coverage | Строка покрыта, если выполнена хотя бы одна связанная инструкция |
| Branch coverage | Доля пройденных ветвей `if` и `switch`, обработка исключений здесь не ветвь |
| Method coverage | Процент вызванных методов |
| Class coverage | Доля классов, в которых выполнен хотя бы один метод |

### Правильное отношение к покрытию

- **Не гнаться за 100%** — это приводит к бессмысленным тестам геттеров/сеттеров
- **Фокус на критичной логике** — бизнес-правила, валидация, расчёты
- **Покрытие ≠ качество** — 100% покрытия без осмысленных `assertions` бесполезно
- Порог выбирают по рискам компонента. В Gradle отчёт и проверка порога являются отдельными задачами, а подключение к `check` в примере делает порог частью CI. Строка с `if` может учитываться как покрытая при незакрытой ветви.

Для анализа покрытия в CI/CD часто используют [SonarQube интеграцию](../code-quality/code-review-interview.md).

[JaCoCo, счётчики](https://www.jacoco.org/jacoco/trunk/doc/counters.html) · [Gradle, JaCoCo Plugin](https://docs.gradle.org/current/userguide/jacoco_plugin.html)

## Q35. Что такое `mutation testing`?

```java
// Оба варианта проходят тесты на 90 (false) и 120 (true).
boolean qualifies(int amount) {
    return amount >= 100;
}
// Вариант PIT: amount > 100. Как проверить различие?
```

Покрытие показывает, какой код выполнился. Мутационное тестирование проверяет, заметят ли тесты небольшое изменение кода. Например, PIT заменяет `>=` на `>` и запускает подходящие тесты. Если мутант выжил, эти тесты не обнаружили различия. Прежде чем усиливать проверки, выясните, есть ли допустимый вход, на котором меняется наблюдаемый результат.

### Инструмент: `PIT` (Pitest)

```groovy
plugins {
    id 'java'
    id 'info.solidsoft.pitest' version '1.15.0'
}

pitest {
    targetClasses = ['com.example.service.*']
    targetTests = ['com.example.service.*Test']
    junit5PluginVersion = '1.2.1'
    pitestVersion = '1.15.3'
    mutators = ['DEFAULTS']
    outputFormats = ['HTML']
}
```

### Типы мутаций

| Мутация | Пример | Описание |
|---------|--------|----------|
| Conditionals | `>` → `>=` | Изменение условий |
| Math | `+` → `-` | Изменение операторов |
| Return values | `return true` → `return false` | Изменение возвращаемых значений |
| Void method calls | Удаление вызова | Удаление побочных эффектов |

На входах 90 и 120 обе реализации `qualifies` дают одинаковые ответы. Если 100 допустимо, проверьте, что `qualifies(100)` возвращает `true`. Мутант вернёт `false`, и тест упадёт. Если же контракт допускает только нечётные суммы, единственная различающая точка 100 исключена. На всей допустимой области условия эквивалентны.

PIT различает `SURVIVED`, когда тесты выполнились и не обнаружили различия, и `NO_COVERAGE`, когда ни один тест не покрывает изменённую строку. При разборе отчёта учитывайте риск изменения для пользователя и область допустимых данных.

[PIT, базовые понятия](https://pitest.org/quickstart/basic_concepts/) · [Адаптер JUnit 5](https://github.com/pitest/pitest-junit5-plugin)

## Q36. Что такое `@Tag` и как фильтровать тесты?

```text
Jupiter 5.10.3 через Gradle useJUnitPlatform. Метки трёх тестов: A=fast, B=fast+slow, C=integration.
Основной запуск включает fast и исключает slow. Нужен также отдельный запуск integration.
```

`@Tag` навешивает на тест или класс произвольную метку (`fast`, `slow`, `integration`), по которой потом можно включать или исключать тесты при запуске. Это позволяет разделить набор: например, быстрые unit-тесты гонять на каждый коммит, а медленные — реже. Применяется к методу или классу:

```java
@Tag("fast")
class CalculatorTest {
    @Test void shouldAdd() { /* ... */ }
}

@Tag("slow")
@Tag("integration")
class DatabaseTest {
    @Test void shouldSaveToDb() { /* ... */ }
}
```

### Фильтрация в `Gradle`

```groovy
test {
    useJUnitPlatform {
        includeTags 'fast'          // Только быстрые
        excludeTags 'slow'          // Без медленных
    }
}

// Отдельная задача для интеграционных
tasks.register('integrationTest', Test) {
    testClassesDirs = sourceSets.test.output.classesDirs
    classpath = sourceSets.test.runtimeClasspath
    useJUnitPlatform {
        includeTags 'integration'
    }
}
```

В примере основной запуск берёт только A, задача `integrationTest` берёт C из тех же скомпилированных классов. Для отдельного source set укажите его каталоги и classpath. Стратегия для CI/CD: быстрые тесты на каждый коммит, медленные – по расписанию или на merge request. Подробнее – в [Test Automation](test-automation-interview.md).

## Q37. Что такое `@RepeatedTest` и `@Timeout`?

```java
// Jupiter 5.10.3, последовательный запуск.
// Каждый из методов a и b выполняется 3 секунды.
@Timeout(5)
class LookupTest {
    @Test void a() { lookupA(); }
    @Test void b() { lookupB(); }
    @RepeatedTest(3) void c() { lookupC(); }
}
```

Обе аннотации управляют тем, **как** запускается тест. `@RepeatedTest` гоняет один и тот же тест несколько раз подряд — чтобы выловить нестабильность (flaky-тесты, race conditions), которая проявляется не на каждом прогоне. `@Timeout` ограничивает время выполнения и проваливает тест, если он не уложился — защита от зависаний и контроль производительности.

### `@RepeatedTest` — многократный запуск

```java
@RepeatedTest(value = 10, name = "Итерация {currentRepetition} из {totalRepetitions}")
void shouldBeStable(RepetitionInfo info) {
    Result result = service.processWithRandomSeed();
    assertThat(result).isNotNull();
    // Помогает выявить flaky тесты и race conditions
}
```

### `@Timeout` — ограничение времени выполнения

```java
@Test
@Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
void shouldRespondQuickly() {
    String result = service.fastLookup("key");
    assertThat(result).isNotNull();
}

@Timeout(5) // По 5 секунд на метод теста или отдельный повтор
class PerformanceSensitiveTest {
    @Test void operation1() { /* ... */ }
    @Test void operation2() { /* ... */ }
}
```

Тайм-аут класса применяется отдельно к каждому тестовому методу и повторению, включая методы фабрик и шаблонов, но не к методам жизненного цикла. В данном случае `a` и `b` могут пройти, хотя вместе заняли 6 секунд. `c` получает три независимых запуска при успехе. Начиная с Jupiter 5.10 `failureThreshold` может пропускать остаток повторов после заданного числа падений. Для такого подсчёта при включённом параллелизме задайте `@Execution(SAME_THREAD)`. При настройках по умолчанию `@Timeout` прерывает поток исполнения, но сам по себе не гарантирует немедленную остановку кода, игнорирующего прерывание.

[Jupiter 5.10.3, повторные тесты](https://docs.junit.org/5.10.3/user-guide/#writing-tests-repeated-tests) · [тайм-ауты](https://docs.junit.org/5.10.3/user-guide/#writing-tests-declarative-timeouts)

## Q38. Как писать `JUnit 5 Extensions`?

```text
Jupiter 5.10.3. В отчёте нужна длительность тела теста без @BeforeEach и @AfterEach.
Класс регистрирует один экземпляр TimingExtension. Параллельный запуск включён,
для тестов действует режим CONCURRENT, доступно несколько рабочих потоков и нет блокировок ресурсов.
Обычные тесты и отдельные вызовы параметризованных тестов могут пересекаться.
Для каждого вызова нужен собственный старт. Какие callbacks выбрать и где хранить старт?
```

`Extensions` — механизм расширения JUnit 5, заменяющий `@Rule` и `@RunWith` из JUnit 4. Используют lifecycle callbacks:

```java
// Extension для измерения времени тестов
public class TimingExtension implements BeforeTestExecutionCallback,
                                        AfterTestExecutionCallback {

    private static final Logger log = LoggerFactory.getLogger(TimingExtension.class);

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        getStore(context).put("start", System.nanoTime());
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        Long start = getStore(context).remove("start", Long.class);
        if (start == null) {
            return;
        }
        long duration = System.nanoTime() - start;
        log.info("{} took {} ns", context.getDisplayName(), duration);
    }

    private ExtensionContext.Store getStore(ExtensionContext context) {
        return context.getStore(ExtensionContext.Namespace.create(TimingExtension.class));
    }
}

// Использование
@ExtendWith(TimingExtension.class)
class MyServiceTest {
    @Test void shouldBefast() { /* ... */ }
}
```

### Типы Extension callbacks

| Callback | Когда вызывается |
|----------|-----------------|
| `BeforeAllCallback` | Перед всеми тестами |
| `BeforeEachCallback` | Перед каждым тестом |
| `BeforeTestExecutionCallback` | Непосредственно перед `@Test` |
| `AfterTestExecutionCallback` | Сразу после `@Test` |
| `AfterEachCallback` | После каждого теста |
| `AfterAllCallback` | После всех тестов |
| `ParameterResolver` | Инъекция параметров в тест |
| `TestWatcher` | Наблюдение за результатами |

`BeforeTestExecutionCallback` идёт после `@BeforeEach`, `AfterTestExecutionCallback` перед `@AfterEach`. По умолчанию Jupiter запускает тесты последовательно. Для пересечения из условия включают параллельный запуск и задают подходящий режим исполнения, например `@Execution(CONCURRENT)` на тестовом классе.

При порядке `before(1) → before(2) → after(1)` общее поле уже хранит старт второго вызова. Один и тот же ключ `"start"` можно использовать в каждом `Store` контекста конкретного вызова. Изоляцию обеспечивают разные контексты, даже когда у двух параметризованных вызовов один Java-метод и один namespace.

`System.nanoTime()` подходит для измерения прошедшего времени. В измерение входят тело теста и работа внутри границ выбранной пары callbacks.

[Jupiter 5.10.3, порядок callbacks](https://docs.junit.org/5.10.3/user-guide/#extensions-execution-order) · [Параллельный запуск](https://docs.junit.org/5.10.3/user-guide/#writing-tests-parallel-execution) · [Хранение состояния](https://docs.junit.org/5.10.3/user-guide/#extensions-keeping-state)

## Q39. Как тестировать конструкторы и билдеры?

```text
Пользователь создаётся с обязательным email. По контракту null отклоняется, builder без явно заданного
статуса ставит ACTIVE, а status(INACTIVE) должен переопределить это значение. Какие проверки фиксируют каждое правило?
```

Тестировать стоит не сам факт присваивания полей, а **логику** создания объекта: валидацию аргументов в конструкторе и значения по умолчанию в билдере. Простое «положил в поле — достал из геттера» тестировать бессмысленно.

### Конструктор — проверка полей и валидации

```java
@Test
void shouldCreateUserWithAllFields() {
    User user = new User("john@mail.com", "John", 25);

    assertThat(user.getEmail()).isEqualTo("john@mail.com");
    assertThat(user.getName()).isEqualTo("John");
    assertThat(user.getAge()).isEqualTo(25);
}

@Test
void shouldRejectNullEmail() {
    assertThatThrownBy(() -> new User(null, "John", 25))
        .isInstanceOf(NullPointerException.class)
        .hasMessageContaining("email");
}
```

### Builder — проверка дефолтов и цепочки

```java
@Test
void shouldApplyDefaultValues() {
    User user = User.builder().email("john@mail.com").build();

    assertThat(user.getStatus()).isEqualTo(UserStatus.ACTIVE); // default
    assertThat(user.getCreatedAt()).isNotNull();
}

@Test
void shouldOverrideDefaults() {
    User user = User.builder()
        .email("john@mail.com")
        .status(UserStatus.INACTIVE)
        .build();

    assertThat(user.getStatus()).isEqualTo(UserStatus.INACTIVE);
}
```

Не стоит тестировать тривиальные геттеры/сеттеры — фокус на **логике** в конструкторе и валидации.

В примере нужны три независимых исхода: ошибка для null, ACTIVE по умолчанию и INACTIVE при явном значении. Проверка `createdAt != null` уместна, если контракт требует его наличия. Если нужен конкретный момент создания, передайте тестовые часы.

## Q40. (!) `Best practices` для unit-тестов?

```text
processOrder возвращает статус PROCESSED и время обработки. Порядок валидации и логирования контрактом не задан.
За этот вызов processOrder у выделенного publisher должен быть ровно один вызов publish.
Аргумент события должен содержать ID заказа и статус PROCESSED. Какие проверки переживут перестановку внутренних вызовов?
```

### Золотые правила

1. **Один тест — одно поведение**. Не проверять несколько сценариев в одном тесте
2. **Тесты независимы**. Порядок выполнения не важен
3. **Быстрые**. Unit-тест выполняется за миллисекунды
4. **Читаемые**. `Given-When-Then` или `AAA`; ясные имена
5. **Не тестировать чужой код**. Фреймворки и библиотеки уже протестированы
6. **Мокировать зависимости**. Не поднимать Spring context для unit-теста
7. **Не дублировать production-логику в тестах**. Тест проверяет результат, а не переписывает алгоритм
8. **Рефакторить тесты** как production-код — убирать дублирование, выделять хелперы

### Антипаттерны

| Антипаттерн | Описание | Решение |
|-------------|----------|---------|
| **Flaky test** | Тест иногда падает случайно | Убрать зависимость от времени, порядка, внешних систем |
| **Slow test** | Тест выполняется секунды | Мокировать I/O, убрать `Thread.sleep` |
| **Brittle test** | Тест ломается при рефакторинге | Тестировать поведение, не реализацию |
| **Giant test** | 100+ строк в одном тесте | Разбить по сценариям |
| **Logic in test** | `if`/`for` в тесте | Тест должен быть линейным |
| **Testing implementation** | `verify` каждого внутреннего вызова | Проверять результат, не как он получен |

```java
// ❌ Антипаттерн: тест привязан к реализации
@Test
void shouldProcessOrder() {
    service.processOrder(order);
    verify(repo).save(any());
    verify(validator).validate(any());  // Ломается при рефакторинге
    verify(logger).log(any());
}

// ✅ Хорошо: тест проверяет поведение
@Test
void shouldReturnProcessedOrderAndPublishOneEvent() {
    Order result = service.processOrder(order);

    assertThat(result.getStatus()).isEqualTo(OrderStatus.PROCESSED);
    assertThat(result.getProcessedAt()).isNotNull();

    ArgumentCaptor<OrderProcessed> event = ArgumentCaptor.forClass(OrderProcessed.class);
    verify(publisher, times(1)).publish(event.capture());
    assertThat(event.getValue().orderId()).isEqualTo(order.getId());
    assertThat(event.getValue().status()).isEqualTo(OrderStatus.PROCESSED);
}
```

В примере `publisher` является свежим моком, а у него одна сигнатура `publish(OrderProcessed)`. Captor в `verify` считает все вызовы этой сигнатуры, затем проверки сверяют содержимое единственного аргумента. Если появится второй вызов с другим событием, проверка кратности упадёт. [Mockito 5.11.0, ArgumentCaptor](https://javadoc.io/doc/org.mockito/mockito-core/5.11.0/org/mockito/ArgumentCaptor.html) Проверки порядка логирования и шагов валидации привязали бы сценарий к текущей реализации.

## Q41. (!) Как работает `@ExtendWith` и когда писать собственный `Extension`?

```text
Jupiter 5.10.3 и Mockito 5.11.0. В трёх классах повторяется подготовка управляемой фикстуры.
Один класс уже регистрирует MockitoExtension. Каждый вызов теста должен получить собственную
фикстуру, которую нужно освободить даже при падении assertion.
```

`@ExtendWith` — механизм расширения JUnit 5, который позволяет подключать реализации `Extension` API для изменения поведения тестов: управления жизненным циклом, инъекции параметров, условного выполнения и т.д.

### Подключение готовых расширений

```java
// Подключение Mockito через @ExtendWith
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    OrderRepository repository;

    @InjectMocks
    OrderService service;

    @Test
    void shouldSaveOrder() { ... }
}

// Подключение Spring через @ExtendWith
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestConfig.class)
class ContextTest { /* тесты выбранной Spring-конфигурации */ }

// Spring Boot: @SpringBootTest уже регистрирует SpringExtension.
@SpringBootTest
class BootTest { /* интеграционные тесты приложения */ }

// Несколько расширений одновременно
@ExtendWith({MockitoExtension.class, TimingExtension.class})
class MultiExtensionTest { ... }
```

### Создание собственного Extension

`Extension` — это интерфейс-маркер; нужно реализовать один из callback-интерфейсов:

```java
// Расширение для логирования времени выполнения теста
public class TimingExtension implements BeforeTestExecutionCallback,
                                        AfterTestExecutionCallback {

    private static final String START_TIME_KEY = "start_time";

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        context.getStore(ExtensionContext.Namespace.create(TimingExtension.class)).put(START_TIME_KEY, System.nanoTime());
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        Long startTime = context.getStore(ExtensionContext.Namespace.create(TimingExtension.class))
            .remove(START_TIME_KEY, Long.class);
        if (startTime == null) {
            return;
        }
        long duration = System.nanoTime() - startTime;
        String testMethod = context.getRequiredTestMethod().getName();
        System.out.printf("[TIMING] %s took %d ns%n", testMethod, duration);
    }
}

// Программная регистрация через @RegisterExtension
class MyTest {
    @RegisterExtension
    static TimingExtension timing = new TimingExtension();

    @Test
    void shouldRunFast() { ... }
}
```

Для примера с JDBC каждый обычный `@Test` получает свой `DataSource`. Фикстура владеет пулом HikariCP 5.1.0 и использует отдельную базу H2 2.3.232 в памяти. Этот сценарий проверяет ресурс JDBC и относится к интеграционным тестам.

```java
public class DatabaseExtension implements ParameterResolver {
    private static final ExtensionContext.Namespace NAMESPACE =
        ExtensionContext.Namespace.create(DatabaseExtension.class);

    @Override
    public boolean supportsParameter(ParameterContext param, ExtensionContext ctx) {
        return param.getParameter().getType() == DataSource.class
            && ctx.getTestMethod()
                .filter(method -> method.isAnnotationPresent(Test.class))
                .filter(method -> method.equals(param.getDeclaringExecutable()))
                .isPresent();
    }

    @Override
    public Object resolveParameter(ParameterContext param, ExtensionContext ctx) {
        DatabaseFixture fixture = ctx.getStore(NAMESPACE).getOrComputeIfAbsent(
            "database", key -> new DatabaseFixture(), DatabaseFixture.class);
        return fixture.pool;
    }

    private static final class DatabaseFixture
            implements ExtensionContext.Store.CloseableResource {
        private final HikariDataSource pool = new HikariDataSource();

        DatabaseFixture() {
            pool.setJdbcUrl("jdbc:h2:mem:" + UUID.randomUUID());
        }

        @Override
        public void close() {
            pool.close();
        }
    }
}

@ExtendWith({MockitoExtension.class, DatabaseExtension.class})
class DatabaseTest {
    @Test
    void shouldOpenConnection(DataSource dataSource) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            assertTrue(connection.isValid(1));
        }
    }
}
```

При падении `assertTrue` блок `try` закрывает аренду `Connection`, а Jupiter при закрытии Store этого вызова вызывает `DatabaseFixture.close()`. Так закрывается и сам пул. Резолвер ограничен параметрами обычного метода `@Test`. [HikariCP 5.1.0, HikariDataSource](https://github.com/brettwooldridge/HikariCP/blob/HikariCP-5.1.0/src/main/java/com/zaxxer/hikari/HikariDataSource.java)

### Ключевые callback-интерфейсы

| Интерфейс | Назначение |
|-----------|-----------|
| `BeforeAllCallback` / `AfterAllCallback` | До/после всех тестов класса |
| `BeforeEachCallback` / `AfterEachCallback` | До/после каждого теста |
| `BeforeTestExecutionCallback` | Сразу перед вызовом метода теста |
| `ParameterResolver` | Инъекция параметров в методы теста |
| `TestInstancePostProcessor` | Постобработка экземпляра тестового класса |
| `ExecutionCondition` | Условное выполнение (`@DisabledOnOs`) |
| `TestWatcher` | Реакция на результат теста (pass/fail/abort) |

Использовать собственный `Extension` стоит, когда одна логика (подготовка данных, очистка ресурсов, логирование) нужна в нескольких тестовых классах.

Обычный helper подходит для явного вызова из одного сценария. Extension удобен для повторяемой настройки на стадиях Jupiter. В Jupiter 5.10.3 ресурс в `ExtensionContext.Store.CloseableResource`, помещённый в Store нужной области, закрывается вместе с этим Store. Для параметров с несколькими возможными резолверами ограничьте `supportsParameter` по типу и собственной аннотации, иначе конкурирующие резолверы приведут к ошибке.

[Jupiter 5.10.3, регистрация расширений](https://docs.junit.org/5.10.3/user-guide/#extensions-registration) · [Хранение ресурсов в Store](https://docs.junit.org/5.10.3/user-guide/#extensions-keeping-state)

## Q42. (!) Что такое `Mockito.STRICT_STUBS` и зачем включать строгий режим?

```text
Mockito 5.11.0, MockitoExtension с настройками по умолчанию. Тест A настраивает id=99 и вообще не вызывает мок.
Тест B настраивает id=99, а сервис в отдельном исходном файле вызывает этот метод с id=1. Чем отличаются диагностики?
```

`Strictness.STRICT_STUBS` в Mockito 5.11.0 помогает отличить лишнюю настройку от подозрительного вызова:

- Тест A завершится с `UnnecessaryStubbingException` при проверке неиспользованных стабов, если тест до этого прошёл.
- В тесте B вызов из другого исходного файла с `id=1` при настроенном `id=99` вызывает `PotentialStubbingProblem` во время выполнения. Диагностика несовпадения эвристическая. Одного факта, что аргумент отличается, недостаточно для обещания такого же исхода при любом размещении вызовов.
- Совпавшие вызовы считаются верифицированными для `verifyNoMoreInteractions`. Это не проверка количества вызовов, результата или всех взаимодействий.

```java
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock OrderRepository repository;

    @Test
    void readsRequestedOrder() {
        Order expected = new Order();
        when(repository.findById(1L)).thenReturn(Optional.of(expected));

        Optional<Order> actual = new OrderService(repository).getOrder(1L);

        assertThat(actual).contains(expected);
        verifyNoMoreInteractions(repository);
    }
}
```

В примере один вызов со стабом удовлетворяет `verifyNoMoreInteractions`. Чтобы закрепить кратность, отдельно вызовите `verify(repository, times(1)).findById(1L)`. `MockitoExtension` по умолчанию выбирает `STRICT_STUBS`. При ручном управлении сессией передайте исходную ошибку в `finishMocking(failure)`. Mockito 5.11.0 при таком завершении пропускает диагностику лишних стабов, чтобы она не заменила уже упавший assertion.

Тест ниже использует поле `@Mock OrderRepository repository` в классе без `MockitoExtension`. Расширение передаёт ошибку в сессию само.

```java
@Test
void detectsMissingOrder() throws Throwable {
    MockitoSession session = Mockito.mockitoSession()
        .initMocks(this)
        .strictness(Strictness.STRICT_STUBS)
        .startMocking();

    Throwable failure = null;
    try {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThat(new OrderService(repository).getOrder(99L)).isEmpty();
    } catch (Throwable error) {
        failure = error;
        throw error;
    } finally {
        session.finishMocking(failure);
    }
}
```

`WARN` диагностирует проблемы сообщениями, `LENIENT` отключает строгую диагностику. Для одной намеренно необязательной настройки можно применить `lenient().when(...)`, оставив общую проверку активной.

[Mockito 5.11.0, Strictness](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/quality/Strictness.html) · [PotentialStubbingProblem](https://javadoc.io/static/org.mockito/mockito-core/5.11.0/org/mockito/exceptions/misusing/PotentialStubbingProblem.html) · [MockitoSession](https://javadoc.io/doc/org.mockito/mockito-core/5.11.0/org/mockito/MockitoSession.html)

## Q43. Как использовать `@EnumSource` и `@ArgumentsSource` в параметризованных тестах?

```text
Jupiter 5.10.3. OrderStatus имеет пять значений, проверка отмены нужна только для PENDING и PROCESSING.
Другая проверка принимает Order и boolean, общая таблица из трёх строк используется в двух классах.
```

Это два специализированных источника параметров. `@EnumSource` автоматически прогоняет тест по значениям enum (всем, выбранным или за вычетом исключённых) – без фильтра новый статус также попадёт в прогон. При `names` с режимом INCLUDE новых имён в наборе не будет, с EXCLUDE новые имена попадут, если не исключены отдельно. `@ArgumentsSource` подключает кастомный класс-провайдер `ArgumentsProvider`, что удобно для сложной логики генерации данных и переиспользования одного набора аргументов в нескольких тестах.

### `@EnumSource` — параметры из enum

```java
enum OrderStatus { PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED }

@ParameterizedTest
@EnumSource(OrderStatus.class)                        // все значения enum
void shouldHandleAllStatuses(OrderStatus status) {
    assertThatNoException().isThrownBy(() ->
        orderService.processStatusChange(status));
}

@ParameterizedTest
@EnumSource(value = OrderStatus.class, names = {"PENDING", "PROCESSING"})
void shouldAllowCancellation(OrderStatus status) {
    assertThat(orderService.canCancel(status)).isTrue();
}

@ParameterizedTest
@EnumSource(
    value = OrderStatus.class,
    names = {"DELIVERED", "CANCELLED"},
    mode = EnumSource.Mode.EXCLUDE          // исключаем указанные
)
void shouldAllowModification(OrderStatus status) {
    assertThat(orderService.canModify(status)).isTrue();
}
```

### `@ArgumentsSource` — кастомный провайдер аргументов

```java
// Реализация провайдера
class ValidOrderArgumentsProvider implements ArgumentsProvider {
    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext ctx) {
        return Stream.of(
            Arguments.of(new Order(1L, "USD", BigDecimal.TEN), true),
            Arguments.of(new Order(2L, "EUR", BigDecimal.ZERO), false),
            Arguments.of(new Order(3L, "USD", BigDecimal.valueOf(-1)), false)
        );
    }
}

// Использование
@ParameterizedTest
@ArgumentsSource(ValidOrderArgumentsProvider.class)
void shouldValidateOrder(Order order, boolean expectedValid) {
    assertThat(orderValidator.isValid(order)).isEqualTo(expectedValid);
}
```

### Сравнение источников параметров

| Аннотация | Когда использовать |
|-----------|-------------------|
| `@ValueSource` | Один аргумент из литералов: например `int`, `String`, `Class` |
| `@CsvSource` / `@CsvFileSource` | Табличные данные, несколько параметров |
| `@MethodSource` | Сложные объекты из статического метода |
| `@EnumSource` | Перебор значений enum |
| `@ArgumentsSource` | Сложная логика генерации, переиспользование |
| `@NullAndEmptySource` | Граничные случаи: null и пустая строка |

## Q44. (!) Как выполнять рекурсивное сравнение объектов с `AssertJ`?

```java
// AssertJ 3.27.3. У Order нет equals по значению.
// Проверка должна игнорировать только id и обнаруживать изменение quantity.
Order expected = new Order(1L, "Alice", List.of(new Item("Book", 2)));
Order actual = new Order(8L, "Alice", List.of(new Item("Book", 2)));
```

`usingRecursiveComparison()` сравнивает поля `actual` с соответствующими полями `expected`. В AssertJ 3.27.3 для вложенных прикладных объектов по умолчанию используется рекурсия, а для типов Java сравнение останавливается на значениях этих типов. `usingOverriddenEquals()` включает использование переопределённого `equals` в подходящих вложенных объектах. Это решает две частые боли: проверку JPA-сущностей и DTO, у которых нет осмысленного `equals()`, и сравнение сложных графов объектов, где писать `equals` вручную дорого и опасно. Бонус – можно исключать несущественные поля (сгенерированные `id`, `createdAt`).

```java
// Базовое рекурсивное сравнение
Order expected = new Order(1L, "Alice", List.of(
    new OrderItem("Book", 2, BigDecimal.TEN)
));
Order actual = orderService.createOrder(createOrderRequest());

assertThat(actual)
    .usingRecursiveComparison()
    .isEqualTo(expected);

// Игнорирование отдельных полей (UUID, createdAt)
assertThat(actual)
    .usingRecursiveComparison()
    .ignoringFields("id", "createdAt", "updatedAt")
    .isEqualTo(expected);

// Игнорирование по типу
assertThat(actual)
    .usingRecursiveComparison()
    .ignoringFieldsOfTypes(UUID.class, LocalDateTime.class)
    .isEqualTo(expected);

// Сравнение коллекций с рекурсией (игнорируя порядок)
List<Order> actualOrders = orderService.findAll();
assertThat(actualOrders)
    .usingRecursiveFieldByFieldElementComparatorIgnoringFields("id", "createdAt")
    .containsExactlyInAnyOrderElementsOf(expectedOrders);

// Настройка сравнения чисел с допуском
assertThat(actual)
    .usingRecursiveComparison()
    .withEqualsForType(
        (a, b) -> a.subtract(b).abs().compareTo(BigDecimal.valueOf(0.01)) <= 0,
        BigDecimal.class
    )
    .isEqualTo(expected);

// Проверка только определённых полей
assertThat(actual)
    .usingRecursiveComparison()
    .comparingOnlyFields("status", "totalAmount")
    .isEqualTo(expected);
```

Для условия используйте одну конфигурацию с `ignoringFields("id")`. Изменение количества во вложенной позиции приведёт к провалу. Без специальной настройки порядок элементов списка учитывается. Игнорирование всех полей типа `UUID` может скрыть различие в идентификаторе, который входит в контракт.

### Рекурсивное сравнение vs `equals()`

| Ситуация | Рекомендация |
|----------|-------------|
| Простые value-объекты с `equals()` | Используйте `isEqualTo()` напрямую |
| JPA-сущности (без `equals()`) | `usingRecursiveComparison().ignoringFields("id")` |
| DTO с генерируемыми полями | `ignoringFields("createdAt", "uuid")` |
| Глубокие графы объектов | `usingRecursiveComparison()` |

[AssertJ 3.27.3, RecursiveComparisonAssert](https://javadoc.io/static/org.assertj/assertj-core/3.27.3/org/assertj/core/api/RecursiveComparisonAssert.html)

## Q45. Как тестировать `Spring`-компоненты без поднятия контекста?

```text
Spring Framework 6.2, Mockito 5.11.0. UserService имеет конструктор с репозиторием и отправителем.
register сохраняет пользователя и отправляет письмо. Метод помечен @Transactional, проверка транзакционной границы выделена отдельно.
```

Сервис `UserService` и обработчик событий `OrderEventHandler` представляют собой обычные Java-классы. Аннотации `@Service` и `@Component` ставят на классы, а `@EventListener` в этом примере помечает метод `onOrderCreated`. Для проверки логики создайте объект и передайте зависимости через конструктор. Mockito может создать дублёры. Прямой вызов `register` проверяет сохранение и отправку письма, а вызов `onOrderCreated` проверяет реакцию на переданное событие. Для проверки транзакционного прокси, доставки события контейнером и привязки свойств нужна соответствующая инфраструктура Spring.

```java
// Unit-тест Spring @Service без контекста
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // Mockito создаёт мок без Spring
    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @Test
    void shouldSaveUserAndSendWelcomeEmail() {
        UserService userService = new UserService(userRepository, emailService);

        // Given
        User user = new User("alice@example.com", "Alice");
        when(userRepository.save(user)).thenReturn(user);

        // When
        userService.register(user);

        // Then
        verify(userRepository).save(user);
        verify(emailService).sendWelcome(user.getEmail());
    }
}

// ✅ Тестирование @Component с конфигурационными свойствами
class OrderValidatorTest {

    private OrderValidator validator;

    @BeforeEach
    void setUp() {
        // Создаём вручную с нужной конфигурацией
        OrderProperties props = new OrderProperties();
        props.setMaxAmount(BigDecimal.valueOf(10_000));
        props.setAllowedCurrencies(Set.of("USD", "EUR"));
        validator = new OrderValidator(props);
    }

    @Test
    void shouldRejectOrderExceedingLimit() {
        Order order = new Order(BigDecimal.valueOf(15_000), "USD");
        assertThat(validator.validate(order)).isFalse();
    }
}

// ✅ Тестирование @EventListener без контекста
@ExtendWith(MockitoExtension.class)
class OrderEventHandlerTest {

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private OrderEventHandler handler;

    @Test
    void shouldNotifyOnOrderCreated() {
        OrderCreatedEvent event = new OrderCreatedEvent(new Order(1L));
        handler.onOrderCreated(event);  // вызываем напрямую
        verify(notificationService).notify(anyString());
    }
}
```

### Когда нужен Spring-контекст в unit-тесте?

Практически никогда. Spring-контекст (`@SpringBootTest`) – для **интеграционных** тестов. Для поведения контейнера выбирайте наименьший контекст, который включает нужную инфраструктуру. Для ручной инициализации Mockito вместо расширения сохраните `AutoCloseable` из `openMocks(this)` и закройте его после каждого теста.

| Ситуация | Решение |
|----------|---------|
| Зависимость от Spring `@Autowired` | Передавать через конструктор (constructor injection) |
| Зависимость от `@Value`-полей | Передавать через конструктор или сеттер |
| Зависимость от AOP (транзакции, кеш) | Оставить аннотацию в production. Прямой вызов проверяет логику, отдельный Spring-тест проверяет прокси. |
| Зависимость от Spring Events | Вызывать `@EventListener`-метод напрямую |

На собеседовании часто спрашивают: «Как вы решаете, что тестировать?» Ответ: **бизнес-логику и edge cases**. Не тестировать конфигурацию, маппинг без логики и тривиальные делегирования.

[Spring Framework 6.2, Unit Testing](https://docs.spring.io/spring-framework/reference/6.2/testing/unit.html)

---

## See also

- [Integration Testing](integration-testing-interview.md) — интеграционное тестирование с Testcontainers и Spring
- [Стратегии тестирования](test-strategies-interview.md) — пирамида тестов, приоритизация покрытия
- [Test Automation](test-automation-interview.md) — автоматизация тестирования в CI/CD
- [Testcontainers](testcontainers-interview.md) — Docker-контейнеры в интеграционных тестах вместо H2
- [Design Patterns](../design-patterns/design-patterns-interview.md) — паттерны Builder, Factory в тестовых фикстурах
- [Java Core](../programming-languages/java/java-core-interview.md) — основы Java, необходимые для написания качественных тестов
- [Code Review](../code-quality/code-review-interview.md) — связь качества тестов и ревью
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — тестирование Spring-приложений (`@SpringBootTest`, `@MockBean`)
- [Java Concurrency](../programming-languages/java/java-concurrency-interview.md) — тестирование многопоточного кода
- [Chaos Engineering](chaos-engineering-interview.md) — устойчивость системы под отказами зависимостей
- [Contract Testing](contract-testing-interview.md) — Pact-контракты между сервисами
- [Load Testing](load-testing-interview.md) — нагрузочное тестирование, JMeter/Gatling
- [Mockito](mockito-interview.md) — глубокое погружение в Mockito API
- [Mutation Testing](mutation-testing-interview.md) — PIT и оценка качества тестов
- [ArchUnit](archunit-interview.md) — юнит-тесты на архитектурные правила и границы слоёв
