---
title: "Вопросы на собеседовании: Java 17-21"
description: "Комплексное руководство по вопросам собеседования на тему Modern Java (17-21): records, sealed classes, pattern matching, virtual threads, structured concurrency, sequenced collections, FFM API."
tags:
  - interview
  - programming-languages
  - java-17-21-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java 17-21"
  - "Java 17-21 interview"
  - "Java 17 21 собеседование"
prerequisites: []
next: []
updated: "2026-05-14"
---
# Вопросы на собеседовании: `Java 17-21`

Комплексное руководство по вопросам собеседования на тему современных возможностей `Java 17-21` для `Senior Java Developer`. Включает детальные объяснения концепций, практические примеры кода, диаграммы и best practices.

**`Java 17`** и **`Java 21`** — две LTS-версии платформы, важные для этой темы; после них вышла Java 25. Они принесли заметные изменения: `records`, `sealed classes`, `pattern matching`, `virtual threads`, `structured concurrency`, `sequenced collections` и многое другое. Статус каждой возможности зависит от версии: часть API в Java 21 остаётся preview, а String Templates из последующих релизов убраны.

Основной диапазон темы: JDK 17–21. Для возможностей, появившихся раньше, указана
первая стабильная версия. Примеры с preview относятся к JDK 21, если рядом
явно не указана другая версия. Собирайте такие примеры командой
`javac --enable-preview --release 21 Example.java` на JDK 21 и запускайте
`java --enable-preview Example` на JDK 21. Для запуска исходного файла
подходит `java --enable-preview --source 21 Example.java`. У preview нет
гарантии совместимости между выпусками. Версии после 21 упоминаются только
для обозначения дальнейшей судьбы возможностей. [JEP 12](https://openjdk.org/jeps/12).

## Полезные ссылки

### Официальная документация

- [JDK 17 Release Notes](https://openjdk.org/projects/jdk/17/) — обзор всех JEP в Java 17
- [JDK 21 Release Notes](https://openjdk.org/projects/jdk/21/) — обзор всех JEP в Java 21
- [New Features in Java 17 (Baeldung)](https://www.baeldung.com/java-17-new-features) — обзор нововведений Java 17
- [New Features in Java 21 (Baeldung)](https://www.baeldung.com/java-lts-21-new-features) — обзор нововведений Java 21
- [Sealed Classes and Interfaces (Baeldung)](https://www.baeldung.com/java-sealed-classes-interfaces) — sealed-классы
- [Pattern Matching for Switch (Baeldung)](https://www.baeldung.com/java-switch-pattern-matching) — pattern matching в switch
- [Virtual Threads (Baeldung)](https://www.baeldung.com/java-virtual-thread-vs-thread) — виртуальные потоки
- [Structured Concurrency (Baeldung)](https://www.baeldung.com/java-structured-concurrency) — структурированная конкурентность
- [Sequenced Collections (Baeldung)](https://www.baeldung.com/java-21-sequenced-collections) — упорядоченные коллекции
- [Record Patterns (Baeldung)](https://www.baeldung.com/java-19-record-patterns) — паттерны записей

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Records**
- [Q1. Что такое record в Java и какую проблему они решают?](#q1-что-такое-record-в-java-и-какую-проблему-они-решают)
- [Q2. Какие ограничения есть у record?](#q2-какие-ограничения-есть-у-record)
- [Q3. Можно ли кастомизировать конструктор record?](#q3-можно-ли-кастомизировать-конструктор-record)
- [Q4. Чем record отличается от обычного класса и от Lombok @Value?](#q4-чем-record-отличается-от-обычного-класса-и-от-lombok-value)

**Sealed Classes**
- [Q5. (!) Что такое sealed-классы и интерфейсы?](#q5--что-такое-sealed-классы-и-интерфейсы)
- [Q6. Какие модификаторы должны использовать подклассы sealed-класса?](#q6-какие-модификаторы-должны-использовать-подклассы-sealed-класса)
- [Q7. Как sealed-классы работают с pattern matching?](#q7-как-sealed-классы-работают-с-pattern-matching)

**Pattern Matching**
- [Q8. Что такое pattern matching для instanceof?](#q8-что-такое-pattern-matching-для-instanceof)
- [Q9. (!) Что такое pattern matching для switch?](#q9--что-такое-pattern-matching-для-switch)
- [Q10. Что такое guarded patterns (when clause)?](#q10-что-такое-guarded-patterns-when-clause)
- [Q11. (!) Что такое record patterns и деконструкция записей?](#q11--что-такое-record-patterns-и-деконструкция-записей)
- [Q12. Что такое unnamed patterns и unnamed variables?](#q12-что-такое-unnamed-patterns-и-unnamed-variables)

**Text Blocks и Switch Expressions**
- [Q13. Что такое text blocks?](#q13-что-такое-text-blocks)
- [Q14. Что такое switch expressions и чем они отличаются от switch statement?](#q14-что-такое-switch-expressions-и-чем-они-отличаются-от-switch-statement)

**Virtual Threads (Project Loom)**
- [Q15. (!) Что такое виртуальные потоки и какую проблему они решают?](#q15--что-такое-виртуальные-потоки-и-какую-проблему-они-решают)
- [Q16. Как создать и запустить виртуальный поток?](#q16-как-создать-и-запустить-виртуальный-поток)
- [Q17. В чём архитектурное отличие виртуальных потоков от платформенных?](#q17-в-чём-архитектурное-отличие-виртуальных-потоков-от-платформенных)
- [Q18. (!) Когда НЕ стоит использовать виртуальные потоки?](#q18--когда-не-стоит-использовать-виртуальные-потоки)
- [Q19. Что такое pinning виртуального потока?](#q19-что-такое-pinning-виртуального-потока)
- [Q20. Как виртуальные потоки работают с Spring Boot?](#q20-как-виртуальные-потоки-работают-с-spring-boot)

**Structured Concurrency**
- [Q21. (!) Что такое structured concurrency?](#q21--что-такое-structured-concurrency)
- [Q22. Как использовать StructuredTaskScope?](#q22-как-использовать-structuredtaskscope)
- [Q23. Какие стратегии завершения есть в StructuredTaskScope?](#q23-какие-стратегии-завершения-есть-в-structuredtaskscope)

**Scoped Values**
- [Q24. Что такое Scoped Values и чем они лучше ThreadLocal?](#q24-что-такое-scoped-values-и-чем-они-лучше-threadlocal)

**Sequenced Collections**
- [Q25. (!) Что такое Sequenced Collections?](#q25--что-такое-sequenced-collections)
- [Q26. Какие методы добавляет интерфейс SequencedCollection?](#q26-какие-методы-добавляет-интерфейс-sequencedcollection)

**String Templates**
- [Q27. Что такое String Templates?](#q27-что-такое-string-templates)

**Foreign Function & Memory API**
- [Q28. Что такое Foreign Function & Memory API?](#q28-что-такое-foreign-function--memory-api)

**Прочие улучшения**
- [Q29. Какие улучшения появились в API коллекций и утилитах?](#q29-какие-улучшения-появились-в-api-коллекций-и-утилитах)
- [Q30. Что такое сильная инкапсуляция внутренних API JDK?](#q30-что-такое-сильная-инкапсуляция-внутренних-api-jdk)
- [Q31. (!) Какова стратегия миграции с Java 8/11 на Java 17/21?](#q31--какова-стратегия-миграции-с-java-811-на-java-1721)
- [Q32. Что такое новый Random Generator API?](#q32-что-такое-новый-random-generator-api)
- [Q33. Какие улучшения получил NullPointerException?](#q33-какие-улучшения-получил-nullpointerexception)
- [Q34. Что такое Compact Number Formatting?](#q34-что-такое-compact-number-formatting)
- [Q35. (!) Какие ключевые отличия между Java 17 и Java 21?](#q35--какие-ключевые-отличия-между-java-17-и-java-21)

**Java 21: детали и новые preview-фичи**
- [Q36. Virtual Threads: детали реализации, Continuation и Carrier Threads](#q36-virtual-threads-детали-реализации-continuation-и-carrier-threads)
- [Q37. (!) Scoped Values: альтернатива ThreadLocal в мире Virtual Threads](#q37--scoped-values-альтернатива-threadlocal-в-мире-virtual-threads)
- [Q38. Sequenced Collections: SequencedCollection и SequencedMap](#q38-sequenced-collections-sequencedcollection-и-sequencedmap)
- [Q39. Pattern Matching for switch: guards и exhaustiveness (Java 21)](#q39-pattern-matching-for-switch-guards-и-exhaustiveness-java-21)
- [Q40. (!) Record Patterns: деконструкция в switch и instanceof](#q40--record-patterns-деконструкция-в-switch-и-instanceof)
- [Q41. Как работали String Templates (preview) и процессор `STR`?](#q41-как-работали-string-templates-preview-и-процессор-str)
- [Q42. Что позволяли Unnamed Classes и Instance Main Methods в Java 21 и как включить этот preview-синтаксис?](#q42-что-позволяли-unnamed-classes-и-instance-main-methods-в-java-21-и-как-включить-этот-preview-синтаксис)

---

## Q1. Что такое record в Java и какую проблему они решают?

```text
В Java 17 объявлен тип record UserDto(String name, int age) {}. Код создаёт два экземпляра с
одинаковыми аргументами. Что компилятор объявит для этого типа и что произойдёт при
сравнении экземпляров?
```

**`Record`** (JEP 395, Java 16, стабильная в Java 17) — это компактный синтаксис для класса-носителя данных с `final`-компонентами. Вы объявляете только список компонентов в заголовке, а компилятор сам генерирует конструктор, `equals()`, `hashCode()`, `toString()` и методы доступа.

**Какую проблему решает.** До records data-класс (POJO/DTO) требовал десятки строк рукописного или сгенерированного кода: поля, конструктор, геттеры, три переопределённых метода. Этот boilerplate легко рассинхронизировать — добавил поле, забыл про `equals()` — и получил тонкий баг. Record устраняет проблему в корне: единственный источник правды — список компонентов, всё остальное выводится из него.

```java
// До records — типичный DTO
final class LegacyUserDto {
    private final String name;
    private final int age;

    public LegacyUserDto(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public boolean equals(Object o) {
        return o instanceof LegacyUserDto other
            && java.util.Objects.equals(name, other.name) && age == other.age;
    }

    @Override
    public int hashCode() { return java.util.Objects.hash(name, age); }

    @Override
    public String toString() { return name + " (" + age + ")"; }
}

// Отдельный тип с теми же данными
record UserDto(String name, int age) {}
```

**Что генерируется автоматически:**
- Канонический конструктор для всех компонентов, если он не объявлен явно
- `private final` поля для каждого компонента
- Методы доступа (без префикса `get`): `name()`, `age()`
- `equals()` — сравнение всех компонентов
- `hashCode()` — на основе всех компонентов
- `toString()` — с именами и значениями всех компонентов

> На собеседовании важно подчеркнуть: record — это не просто «Lombok без аннотаций», а **семантический контракт**. Объявляя record, вы заявляете: этот класс — прозрачный носитель данных, его состояние полностью описывается компонентами. Именно поэтому компилятор вправе вывести `equals`/`hashCode`/`toString` за вас, а pattern matching умеет деконструировать record по компонентам.

У `new UserDto("Ann", 20).equals(new UserDto("Ann", 20))` результат `true`. Поля компонентов содержат значения или ссылки. `final` у ссылки сохраняет саму ссылку, а объект по ней может меняться. [JEP 395](https://openjdk.org/jeps/395).

---

## Q2. Какие ограничения есть у record?

```text
На Java 17 рассматривают record с компонентом List<String>. Нужно реализовать интерфейс,
добавить отдельное поле экземпляра и понять, что произойдёт после изменения исходного
списка. Какие требования совместимы с таким объявлением?
```

Ограничения record связаны с его ролью прозрачного носителя данных:

1. **Нельзя наследовать** — record неявно `final` и уже наследует `java.lang.Record`, поэтому свой `extends` запрещён. Это гарантирует, что подкласс не подменит сгенерированный `equals`.
2. **Нельзя объявлять instance-поля** — разрешены только компоненты в заголовке. Иначе появилось бы скрытое состояние, не участвующее в `equals`/`hashCode`, и контракт «состояние = компоненты» сломался бы.
3. **Компоненты неизменяемы** — все поля `private final`, сеттеров нет. Это поверхностная неизменяемость: объект по `final`-ссылке может меняться, что важно для потокобезопасности и ключей `Map`/`Set`.
4. **Не может быть абстрактным** — record всегда конкретный класс.
5. **Может реализовывать интерфейсы** — поскольку наследование закрыто, интерфейсы остаются единственным каналом полиморфизма (и связкой с sealed-иерархиями).

```java
// Record может реализовывать интерфейс
sealed interface Shape permits Circle, Rectangle {}

record Circle(double radius) implements Shape {}
record Rectangle(double width, double height) implements Shape {}

// Record может иметь static поля и методы
record Point(double x, double y) {
    public static final Point ORIGIN = new Point(0, 0);

    public double distanceTo(Point other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }
}
```

Подробнее об ограничениях наследования — в [вопросах по Java OOP](java-oop-interview.md).

---

## Q3. Можно ли кастомизировать конструктор record?

```text
Java 17. Компонент Email.value должен хранить строку без крайних пробелов. Нужно сохранить
вызовы new Email(" A ") и добавить перегрузку без аргументов. Где можно провести
нормализацию и как связаны конструкторы?
```

Да. Сгенерированный канонический конструктор можно дополнить или заменить — есть три варианта, от самого частого к самому редкому.

### Компактный конструктор (compact constructor)

Самый частый случай: добавить валидацию или нормализацию входных данных, не переписывая присваивания. Параметры в скобках не указываются, а компилятор вставляет присваивания полям после нормального окончания тела. В компактном конструкторе можно менять параметры, например `value = value.strip()`. Явное присваивание полю компонента в этой форме запрещено.

```java
public record Range(int start, int end) {
    // Компактный конструктор — без параметров в скобках
    public Range {
        if (start > end) {
            throw new IllegalArgumentException(
                "start (%d) must be <= end (%d)".formatted(start, end));
        }
        // Присваивание this.start = start и this.end = end выполняется автоматически
    }
}
```

### Полный канонический конструктор

В полной форме можно явно задать присваивания полям. Нормализовать параметр можно и в компактном конструкторе до неявного присваивания; полная форма нужна, когда важен явный контроль записи. Сигнатура полного канонического конструктора повторяет компоненты.

```java
public record Email(String value) {
    public Email(String value) {
        this.value = value.strip().toLowerCase(java.util.Locale.ROOT);
    }
}
```

### Дополнительные конструкторы

Можно добавить перегрузки с другим набором параметров (например, со значениями по умолчанию), но первой строкой каждая обязана начать с `this(...)`. Цепочка делегирования заканчивается каноническим конструктором. Так гарантируется, что вся валидация из канонического конструктора отработает при любом способе создания.

```java
public record UserDto(String name, int age) {
    public UserDto(String name) {
        this(name, 0); // делегирование каноническому
    }
}
```

В сценарии с `Email` компактный конструктор может выполнить `value = value.strip()`, а перегрузка без аргументов вызвать `this("")`, если пустое значение допустимо по контракту. [JLS 21, конструкторы record](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.4).

---

## Q4. Чем record отличается от обычного класса и от Lombok @Value?

```text
В Java 21 сравнивают обычный класс, класс с Lombok @Value и record. Все три хранят String
name и int age. Какие различия увидит код, использующий рефлексию и деконструкцию?
```

| Критерий | Обычный класс | Lombok `@Value` | `record` |
|----------|--------------|----------------|----------|
| Boilerplate | Максимальный | Генерируется при компиляции | Минимальный |
| Наследование | Да | Нет (`final`) | Нет (`final`, от `Record`) |
| Instance-поля | Любые | Любые `final` | Только компоненты |
| Аксессоры | `getX()` | `getX()` / `x()` | `x()` (без `get`) |
| Зависимость | Нет | Lombok в classpath | Нет (часть языка) |
| Рефлексия | Обычная | Обычная | `RecordComponent` API |
| Type patterns | Да | Да | Да |
| Record patterns (Java 21) | Нет | Нет | Да |
| Java Serialization | При реализации `Serializable` | При реализации `Serializable` | При реализации `Serializable`, десериализация через канонический конструктор |
| Семантика | Произвольная | Носитель данных | Носитель данных (контракт) |

**Главное отличие одной фразой.** Lombok дописывает методы на этапе компиляции внешним инструментом. Для языка это обычный класс. Record входит в спецификацию языка, и его можно деконструировать с помощью record pattern. Проверка полноты `switch` по sealed-иерархии применима и к обычным классам-подтипам. При десериализации сериализуемого record вызывается канонический конструктор. [JEP 395](https://openjdk.org/jeps/395), [JEP 440](https://openjdk.org/jeps/440).

---

## Q5. (!) Что такое sealed-классы и интерфейсы?

```text
В Java 17 есть sealed interface Shape permits Circle, Rectangle. Circle и Rectangle уже
объявлены в том же модуле. Что произойдёт при добавлении класса Polygon, который напрямую
implements Shape?
```

```mermaid
graph TD
    S["Shape"] --> C["Circle"]
    S --> R["Rectangle"]
    P["Polygon"] -.->|предложенная связь| S
```

**`Sealed classes`** (JEP 409, Java 17) позволяют объявлять классы и интерфейсы, которые ограничивают набор прямых подтипов. `permits` перечисляет их явно. Если все прямые подтипы объявлены в той же единице компиляции, список можно вывести из объявлений. Непрямые подтипы возможны через ветвь `non-sealed`. Это контролируемое наследование: автор типа берёт под контроль, кто вправе его расширять.

```java
// Только Circle, Rectangle и Triangle могут наследовать Shape
sealed interface Shape
    permits Circle, Rectangle, Triangle {}

record Circle(double radius) implements Shape {}
record Rectangle(double w, double h) implements Shape {}
final class Triangle implements Shape {
    // ...
}
```

**Зачем нужны sealed-классы:**
1. **Моделирование закрытых доменных типов** — когда набор подтипов фиксирован по смыслу задачи (фигура — это круг, прямоугольник или треугольник; платёж — карта, перевод или крипта). `permits` фиксирует это правило в коде, а не в комментарии.
2. **Exhaustiveness в pattern switch (финал в Java 21).** Компилятор проверяет покрытие подтипов. Если после добавления подтипа switch без `default` перестал быть полным, это обнаружится при повторной компиляции.
3. **Алгебраические типы данных** — в связке с records образуют sum types (закрытое «ИЛИ» вариантов), аналог `enum` Rust или `sealed trait` Scala.

```mermaid
graph TD
    A["sealed interface Shape"] --> B["record Circle"]
    A --> C["record Rectangle"]
    A --> D["final class Triangle"]
    style A fill:#f9f,stroke:#333
    style B fill:#bbf,stroke:#333
    style C fill:#bbf,stroke:#333
    style D fill:#bfb,stroke:#333
```

**Правила размещения:** подклассы sealed-класса должны находиться в том же модуле (для модульного проекта) или в том же пакете (для немодульного). Подробнее о модулях — в [вопросах по Java Modules](java-modules-interview.md).

В видимой задаче `Polygon implements Shape` отклоняется при компиляции, пока `Polygon` отсутствует в `permits`. [JEP 409](https://openjdk.org/jeps/409), [JEP 441](https://openjdk.org/jeps/441).

---

## Q6. Какие модификаторы должны использовать подклассы sealed-класса?

```text
Java 17. Три прямых подтипа sealed-интерфейса Payment объявляют как обычные классы.
CreditCard должен быть листом, BankTransfer разрешает только DomesticTransfer и
InternationalTransfer, а Crypto допускает новых наследников. Как оформить эти ветки?
```

Для прямого подтипа sealed-типа компилятор проверяет, как продолжится наследование. Обычный класс выбирает `final`, `sealed` или `non-sealed`. Для интерфейса доступны `sealed` и `non-sealed`. У record и enum нужное ограничение задаёт язык.

| Модификатор | Значение |
|-------------|----------|
| `final` | Запрещает дальнейшее наследование — лист иерархии |
| `sealed` | Продолжает закрытую цепочку: сам задаёт `permits` для своих потомков |
| `non-sealed` | Снимает ограничение `sealed` с этой ветви. Доступ к типу и конструктору проверяется по обычным правилам |

```java
sealed interface Payment permits CreditCard, BankTransfer, Crypto {}

// final — нельзя наследовать дальше
final class CreditCard implements Payment { /* ... */ }

// sealed — продолжает ограничение
sealed class BankTransfer implements Payment
    permits DomesticTransfer, InternationalTransfer {}
final class DomesticTransfer extends BankTransfer { /* ... */ }
final class InternationalTransfer extends BankTransfer { /* ... */ }

// non-sealed — открывает иерархию
non-sealed class Crypto implements Payment { /* ... */ }
// Bitcoin находится в том же пакете
class Bitcoin extends Crypto { /* ... */ }
```

В этом примере `Crypto` доступен внутри пакета. Для наследования из другого пакета объявите класс `public` в `Crypto.java` и предусмотрите доступный конструктор, например `protected Crypto() {}`. Если клиент находится в другом именованном модуле, ему также нужны читаемость модуля и экспорт пакета. [JLS 17 §6.6.1](https://docs.oracle.com/javase/specs/jls/se17/html/jls-6.html#jls-6.6.1).

> **Важно для собеседования:** record неявно `final`. Enum без констант с собственным телом тоже неявно `final`, а enum с такими константами неявно `sealed`. [JLS 17, enum](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html#jls-8.9).

---

## Q7. Как sealed-классы работают с pattern matching?

```text
Java 21 без preview. Sealed-интерфейс Shape разрешает три record-типа: Circle, Rectangle
и Triangle. Выражение switch по Shape содержит только case Circle c, case Rectangle r
и case Triangle t без when и default. В permits добавляют Polygon, отдельный record,
который напрямую реализует Shape. Скомпилируется ли прежний switch после пересборки?
```

Связка работает так: `permits` сообщает компилятору полный набор подтипов, и тот может проверить **полноту (exhaustiveness)** `switch`. Если покрыты возможные типы селектора, Java 21 допускает switch без `default`. Например, `case Crypto c` покрывает и подтипы `Crypto`, даже если эта ветвь `non-sealed`.

```java
sealed interface Shape permits Circle, Rectangle, Triangle {}
record Circle(double radius) implements Shape {}
record Rectangle(double w, double h) implements Shape {}
record Triangle(double a, double b, double c) implements Shape {}

// Компилятор знает все подтипы — default не нужен
public double area(Shape shape) {
    return switch (shape) {
        case Circle c    -> Math.PI * c.radius() * c.radius();
        case Rectangle r -> r.w() * r.h();
        case Triangle t  -> {
            double s = (t.a() + t.b() + t.c()) / 2;
            yield Math.sqrt(s * (s - t.a()) * (s - t.b()) * (s - t.c()));
        }
    };
}
```

Изначально три метки покрывают все разрешённые типы. После добавления `record Polygon(int sides) implements Shape {}` ни одна из них не принимает `Polygon`. Повторная компиляция прежнего выражения завершится ошибкой полноты. Явная ветвь для `Polygon` восстанавливает полноту. С `default` выражение продолжило бы компилироваться, а новый тип попал бы в общую ветвь. Такая проверка помогает при развитии **алгебраических типов данных (ADT)**.

При раздельной компиляции старый бинарник сохраняет прежние ветви. Если его switch получает экземпляр нового непокрытого типа, он бросает `MatchException`. Селектор `null` без `case null` даёт `NullPointerException`. [JLS 21 §14.11.1.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1), [JEP 441](https://openjdk.org/jeps/441).

---

## Q8. Что такое pattern matching для instanceof?

```text
На Java 17 значение obj имеет статический тип Object. Сравните условия obj instanceof String
s && s.length() > 5 и obj instanceof String s || s.length() > 5. Где компилятор разрешит
обратиться к s?
```

**Pattern matching для `instanceof`** (JEP 394, Java 16, стабильная в Java 17) объединяет проверку типа и приведение в одной конструкции: если `obj instanceof String s` истинно, переменная `s` уже объявлена и хранит `obj`, приведённый к `String`. Классическая тройка «проверил → привёл → присвоил» схлопывается в одну строку, а заодно исчезает риск рассинхронизации проверки и приведения.

```java
// До Java 16 — явное приведение
if (obj instanceof String) {
    String s = (String) obj;
    System.out.println(s.length());
}

// Java 16+ — pattern variable
if (obj instanceof String s) {
    System.out.println(s.length());
}

// Можно использовать в составных выражениях
if (obj instanceof String s && s.length() > 5) {
    System.out.println("Long string: " + s);
}
```

**Flow scoping — где видна pattern-переменная.** Её область видимости определяется не фигурными скобками, а потоком управления: компилятор пускает переменную туда, куда выполнение доходит только при успешном совпадении паттерна.

- В правой части `&&` — да: до неё дойдём, лишь если левая проверка `instanceof` уже прошла.
- В правой части `||` — нет: туда мы попадаем как раз когда `instanceof` дал `false`, то есть переменная не определена.
- После `if`, завершающегося `return`/`throw` при несовпадении (ранний выход) — да: в коде ниже остаются только случаи, где паттерн совпал.

```java
// Это НЕ скомпилируется — s не гарантированно определена
if (obj instanceof String s || s.isEmpty()) { // Ошибка!
    // ...
}

// А это работает — flow scoping
if (!(obj instanceof String s)) {
    return;
}
// Здесь s доступна благодаря flow scoping
System.out.println(s.toUpperCase());
```

В видимом условии компилируется форма с `&&`. Правая часть `||` достигается, когда левый паттерн не совпал. [JEP 394](https://openjdk.org/jeps/394).

---

## Q9. (!) Что такое pattern matching для switch?

```text
Java 21 без preview. В switch по Object имеются ветки для Integer и Number. Нужно обработать
null отдельно. На что повлияет порядок меток и что произойдёт с null, если специальную ветку
убрать?
```

**Pattern matching для `switch`** (JEP 441, Java 21) разрешает писать в `case` не только константы, но и паттерны типов. Один `switch` заменяет цепочку `if (obj instanceof A a) ... else if (obj instanceof B b) ...`, выбирая ветку по типу значения и сразу связывая типизированную переменную:

```java
public String describe(Object obj) {
    return switch (obj) {
        case Integer i    -> "Целое число: " + i;
        case Long l       -> "Длинное целое: " + l;
        case Double d     -> "Дробное число: " + d;
        case String s     -> "Строка длины " + s.length();
        case int[] arr    -> "Массив int длины " + arr.length;
        case null         -> "null";
        default           -> "Неизвестный тип: " + obj.getClass().getName();
    };
}
```

**Ключевые особенности:**
1. **Явная обработка `null`** — `case null` ловит `null` прямо в switch. Раньше `null` гарантированно бросал NPE на входе в switch, и его приходилось отсеивать заранее.
2. **Порядок `case` важен** — ветки проверяются сверху вниз, поэтому более конкретные паттерны должны идти раньше общих. Если общий паттерн «перекрывает» (dominates) последующий конкретный, это ошибка компиляции, а не молчаливый пропуск.
3. **Exhaustiveness.** Компилятор проверяет покрытие типов. Полноту можно обеспечить подходящими ветками, безусловным паттерном для типа селектора или `default`. `default` сам по себе не перехватывает `null`.
4. **Условия через `when`** — guarded patterns добавляют к паттерну булеву проверку (см. Q10).

```java
// Порядок важен — компилятор проверяет dominance
return switch (obj) {
    case String s when s.isEmpty() -> "Пустая строка";
    case String s                  -> "Строка: " + s;
    // case String s -> ...  // Ошибка: dominated by предыдущим case
    default -> "Не строка";
};
```

Pattern switch был preview в JDK 17–20 и стал стабильным в Java 21. Синтаксис preview менялся, поэтому примеры ниже рассчитаны на JDK 21. [JEP 441](https://openjdk.org/jeps/441).

---

## Q10. Что такое guarded patterns (when clause)?

```text
Java 21. Ветки для Circle расположены так: radius > 100, radius > 10, затем ветка без
условия. Что выберет switch для radius = 150 и как перестановка веток повлияет на компиляцию
или результат?
```

**Guarded patterns** (условные паттерны) добавляют к паттерну в `case` булево условие через ключевое слово `when`. Ветка срабатывает, только если совпал и тип, и условие. Это позволяет разветвлять логику не просто по типу, а по типу плюс значению полей — прямо в `switch`:

```java
public String classify(Shape shape) {
    return switch (shape) {
        case Circle c when c.radius() > 100    -> "Большой круг";
        case Circle c when c.radius() > 10     -> "Средний круг";
        case Circle c                           -> "Маленький круг";
        case Rectangle r when r.w() == r.h()   -> "Квадрат";
        case Rectangle r                        -> "Прямоугольник";
        case Triangle t                         -> "Треугольник";
    };
}
```

**Важные правила:**
- `when` — это контекстное ключевое слово (не зарезервированное), оно заменило синтаксис `&&` из ранних preview-версий.
- Условия проверяются сверху вниз, выигрывает первый совпавший `case` — поэтому порядок задаёт приоритет: сначала самые узкие условия (`radius > 100`), потом более широкие (`radius > 10`), в конце безусловная ветка того же типа.
- Безусловный `case` для типа должен идти после всех его guarded-веток — иначе он перекроет их и компилятор выдаст ошибку «label dominated».

> До Java 21 ту же логику писали вложенными `if-else` внутри `switch` — больше отступов, проще ошибиться в ветвлении. `when` делает условие частью самой метки.

Для `radius = 150` срабатывает первая ветка. Перестановка двух guards меняет выбор, а безусловная ветка `case Circle c` перед ними делает их доминируемыми. Компилятор не сравнивает произвольные условия. Guard с константой `true` учитывается как безусловный при проверке доминирования. [JEP 441](https://openjdk.org/jeps/441).

---

## Q11. (!) Что такое record patterns и деконструкция записей?

```text
Java 21 без preview. Даны record Point(double x, double y) и record Line(Point start, Point
end). Метод получает Object. Как проверить, что это Line, и связать четыре координаты
непосредственно в проверке?
```

**Record patterns** (JEP 440, Java 21) — это деконструкция: вместо того чтобы сначала сматчить record по типу, а потом руками вызывать аксессоры (`p.x()`, `p.y()`), вы прямо в паттерне разбираете его на компоненты и сразу получаете их как локальные переменные. Работает и в `instanceof`, и в `switch`:

```java
record Point(double x, double y) {}
record Line(Point start, Point end) {}

// Деконструкция record в instanceof
if (obj instanceof Point(double x, double y)) {
    System.out.println("Координаты: (" + x + ", " + y + ")");
}

// Вложенная деконструкция (nested patterns)
if (obj instanceof Line(Point(var x1, var y1), Point(var x2, var y2))) {
    double length = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    System.out.println("Длина линии: " + length);
}
```

**Record patterns в switch:**

```java
sealed interface Expr permits Num, Add, Mul {}
record Num(int value) implements Expr {}
record Add(Expr left, Expr right) implements Expr {}
record Mul(Expr left, Expr right) implements Expr {}

// Рекурсивная деконструкция
public int eval(Expr expr) {
    return switch (expr) {
        case Num(int v)            -> v;
        case Add(var left, var right) -> eval(left) + eval(right);
        case Mul(var left, var right) -> eval(left) * eval(right);
    };
}
```

Обратите внимание на пример `eval`: рекурсивный обход дерева выражений умещается в три `case` без единого приведения типа и без `default` — sealed-иерархия `Expr` гарантирует полноту.

> **Для собеседования:** record patterns + sealed interfaces дают полноценные алгебраические типы данных (ADT) и сопоставление по структуре — аналог `match` в Scala/Kotlin. Каскады `instanceof` и visitor-классы заменяются одним выразительным `switch`; это меняет сам подход к моделированию доменов.

Record patterns были preview в JDK 19 и 20. В Java 21 они финальные. Вложенный record pattern требует ненулевой record на соответствующем уровне. [JEP 440](https://openjdk.org/jeps/440).

---

## Q12. Что такое unnamed patterns и unnamed variables?

```text
В проекте JDK 21 включён preview. Код обрабатывает Point(var x, var y), но использует только
x. В обработчике catch исключение нужно поймать, но его объект не нужен. Где допустим символ
_ и можно ли потом прочитать такое значение?
```

**Unnamed patterns и unnamed variables** (JEP 443 — preview в Java 21; JEP 456 — финал в Java 22) — это символ `_` (underscore) на месте переменной, которая нужна синтаксически, но не используется. Имя не придумываешь, и читатель сразу видит: значение здесь намеренно отбрасывается, а не забыто по ошибке.

```java
// Безымянный паттерн для компонента записи
if (obj instanceof Point(var x, _)) {
    // Нам нужна только x-координата
    System.out.println("x = " + x);
}

// Unnamed variable в обычном коде
try {
    int value = Integer.parseInt(input);
} catch (NumberFormatException _) {
    // Переменная исключения не нужна
    System.out.println("Невалидное число");
}

// В enhanced for
for (var _ : collection) {
    count++;
}

// В switch с record patterns
double result = switch (shape) {
    case Circle(var radius)  -> computeCircle(radius);
    case Rectangle(var w, _) -> computeWidth(w);
    default -> 0;
};
```

Применяют `_` там, где переменная обязательна по синтаксису, но не нужна по смыслу: пойманное, но не анализируемое исключение; элемент цикла, когда важен лишь сам факт итерации; компонент record-паттерна, который не участвует в логике. `_` не вводит имя, поэтому прочитать это значение через `_` нельзя. Безымянная переменная допустима только в предусмотренных местах, например в локальном объявлении с инициализатором, `catch`, параметре лямбды или цикле. Параметр обычного метода так объявить нельзя. [JEP 443](https://openjdk.org/jeps/443), [JEP 456](https://openjdk.org/jeps/456).

---

## Q13. Что такое text blocks?

```text
В JDK 17 текстовый блок содержит JSON с обычными двойными кавычками. Нужно сохранить
значимый пробел в конце строки. Что Java сделает с отступами и какие правила экранирования
действуют?
```

**Text blocks** (JEP 378, Java 15, доступны в Java 17) — многострочные строковые литералы в тройных кавычках `"""`. Обычные двойные кавычки внутри часто не требуют экранирования, но правила escape-последовательностей сохраняются. Это убирает «частокол» из `\"` и конкатенаций, в котором тонет читаемость встроенных JSON, SQL и HTML.

```java
// До text blocks
String legacyJson = "{\n" +
    "  \"name\": \"John\",\n" +
    "  \"age\": 30\n" +
    "}";

// С text blocks
String json = """
        {
          "name": "John",
          "age": 30
        }
        """;

// SQL-запрос
String sql = """
        SELECT u.name, u.email
        FROM users u
        JOIN orders o ON u.id = o.user_id
        WHERE o.status = 'ACTIVE'
        ORDER BY u.name
        """;
```

**Особенности:**
- **Лишние отступы убираются автоматически (incidental whitespace).** Срезается общий отступ, вычисленный по непустым строкам содержимого и по строке закрывающих кавычек, если она содержит до кавычек только пробелы. Так из результата убирается часть отступа исходного кода. Поэтому отступ закрывающих кавычек влияет на результат.
- **`\` в конце строки** подавляет перенос — длинную логическую строку можно разбить на несколько физических, не вставляя `\n`.
- **`\s`** — явный пробел, который не срезается при удалении хвостовых пробелов; нужен, когда значимый пробел стоит в конце строки.
- Работают как обычные строки: можно вызвать `String.formatted()` или передать в `String.format`.

В примере имя задано константой внутри приложения. Для внешних данных используйте шаблонизатор с экранированием для текстового контекста HTML. `formatted()` подставляет значение как строку. [OWASP, кодирование вывода](https://cheatsheetseries.owasp.org/cheatsheets/Cross_Site_Scripting_Prevention_Cheat_Sheet.html#output-encoding).

```java
String userName = "Alice";
String html = """
        <html>
            <body>
                <p>Hello, %s!</p>
            </body>
        </html>
        """.formatted(userName);
```

Подробнее о строках — в [вопросах по Java String](java-string-interview.md).

Порядок обработки включает нормализацию переводов строк, удаление случайных отступов и обработку escape-последовательностей. Закрывающие кавычки на отдельной строке в показанном примере оставляют завершающий перевод строки. [JEP 378](https://openjdk.org/jeps/378).

---

## Q14. Что такое switch expressions и чем они отличаются от switch statement?

```text
На Java 17 одну форму switch используют для обновления переменной, другую присваивают
переменной как результат. В одной ветке надо выполнить вычисление в нескольких строках. Как
форма влияет на выход из ветки и проверку полноты?
```

**Switch expressions** (JEP 361, Java 14, стабильная в Java 17) превращают `switch` из инструкции (statement) в выражение (expression), которое возвращает значение и его можно присвоить переменной. Стрелочный синтаксис `case X -> ...` доступен и для statement; он исключает проваливание между ветками:

```java
// Switch statement (классический)
String statementResult;
switch (day) {
    case MONDAY:
    case FRIDAY:
        statementResult = "Рабочий день";
        break;
    case SATURDAY:
    case SUNDAY:
        statementResult = "Выходной";
        break;
    default:
        statementResult = "Середина недели";
}

// Switch expression (Java 14+)
String expressionResult = switch (day) {
    case MONDAY, FRIDAY       -> "Рабочий день";
    case SATURDAY, SUNDAY     -> "Выходной";
    default                   -> "Середина недели";
};
```

| Аспект | Switch statement | Switch expression |
|--------|-----------------|-------------------|
| Возвращает значение | Нет | Да |
| Fall-through | Возможен между группами с двоеточием. `break` завершает switch | Возможен между группами с двоеточием. `yield` завершает выражение со значением |
| Несколько констант | `case A, B, C:` или `case A, B, C ->` | `case A, B, C:` или `case A, B, C ->` |
| Многострочная стрелочная ветвь | Блок в фигурных скобках. Переход к следующей ветви исключён | Блок в фигурных скобках. При нормальном исходе значение задаёт `yield` |
| Exhaustiveness | Классическая форма в Java 17 обычно не требует полноты. Pattern switch в Java 21 требует полноты | Проверяется компилятором |

В switch с двоеточиями исполнение может перейти к следующей группе меток. Стрелочная форма исключает такой переход. Для switch expression компилятор требует покрыть все возможные случаи. При нормальном завершении выбранной ветки выражение даёт значение. Ветка также может завершиться исключением.

Когда тело ветки многострочное, значение из блока возвращают через `yield` (ветка со стрелкой может содержать выражение, блок или `throw`):

```java
// yield — для многострочных блоков в switch expression
int numLetters = switch (day) {
    case MONDAY, FRIDAY, SUNDAY -> 6;
    case TUESDAY                -> 7;
    default -> {
        String s = day.toString();
        yield s.length();
    }
};
```

Видимый сценарий с многострочной веткой выражения использует `yield`. Стрелки работают и в statement. [JLS 17 §14.11.1](https://docs.oracle.com/javase/specs/jls/se17/html/jls-14.html#jls-14.11.1), [JEP 361](https://openjdk.org/jeps/361).

---

## Q15. (!) Что такое виртуальные потоки и какую проблему они решают?

```text
JDK 21, сервис выделяет поток на запрос и большую часть времени ждёт ответа по сети. CPU
свободен, но число платформенных потоков стало ограничением. Что изменится при переходе на
виртуальные потоки и какие ограничения сохранятся?
```

```mermaid
sequenceDiagram
    participant U as Клиенты
    participant S as Сервис
    participant D as Удалённое API
    U->>S: Много одновременных запросов
    S->>D: Блокирующие вызовы
    Note over S,D: Ответы приходят с задержкой
```

**Виртуальные потоки** (Virtual Threads, JEP 444, Java 21) — лёгкие потоки, которые планирует сама JVM поверх небольшого пула платформенных (OS) потоков. Это ключевой результат **Project Loom**: тот же знакомый блокирующий код может обслуживать гораздо больше ожидающих задач, пока хватает памяти и внешних ресурсов.

**Какую проблему решают.** Привычная и простая модель «поток на запрос» (thread-per-request) упирается в стоимость платформенного потока:
- Платформенный поток потребляет ресурсы ОС; размер его стека зависит от JVM и настроек.
- Число одновременно доступных потоков ОС ограничено памятью и конфигурацией.
- При большом числе ожидающих запросов стоимость отдельных потоков может стать ограничением модели thread-per-request.

Виртуальные потоки позволяют сохранить блокирующий стиль для большого числа ожидающих задач. Их число всё равно ограничивают память, соединения и внешние сервисы.

```mermaid
graph TD
    subgraph "Платформенные потоки (OS Threads)"
        PT1[Platform Thread 1<br/>стек ОС] --> OS1[OS Thread 1]
        PT2[Platform Thread 2<br/>стек ОС] --> OS2[OS Thread 2]
        PT3[Platform Thread N<br/>стек ОС] --> OS3[OS Thread N]
    end

    subgraph "Виртуальные потоки (Virtual Threads)"
        VT1[Virtual Thread 1] --> CT1[Carrier Thread 1]
        VT2[Virtual Thread 2] --> CT1
        VT3[Virtual Thread 3] --> CT2[Carrier Thread 2]
        VT4[Virtual Thread N] --> CT2
        CT1 --> OST1[OS Thread 1]
        CT2 --> OST2[OS Thread 2]
    end
```

**Что делает их дешёвыми:**
- JVM планирует virtual threads на carrier-потоках; точная стоимость переключения зависит от реализации.
- При приостановке стековые кадры могут храниться в куче; фиксированного объёма на каждый virtual thread API не обещает.
- На поддержанных JDK блокирующих операциях virtual thread может **открепиться** от carrier и освободить его для других задач. Не каждый вызов I/O даёт такой результат.

Подробнее о потоках и конкурентности — в [вопросах по Java Concurrency](java-concurrency-interview.md).

---

## Q16. Как создать и запустить виртуальный поток?

```text
Java 21 без preview. Требуются три способа запуска: один Runnable сразу, именованный поток и
выполнение множества независимых Callable с ожиданием при закрытии исполнителя. Какие API
подходят?
```

На Java 21 для виртуальных потоков используют `Thread` и `ExecutorService`. Способов четыре, под разные задачи: разовый запуск, именованный поток, исполнитель с новым потоком на задачу для массовых вызовов и фабрика для интеграции с существующим кодом.

```java
// 1. Thread.startVirtualThread() — запуск сразу
Thread immediate = Thread.startVirtualThread(() -> {
    System.out.println("Hello from virtual thread!");
});

// 2. Thread.ofVirtual() — builder API
Thread named = Thread.ofVirtual()
    .name("my-vthread")
    .start(() -> {
        System.out.println("Named virtual thread");
    });

// 3. ExecutorService с отдельным виртуальным потоком на задачу
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    // Каждая задача получает свой виртуальный поток
    IntStream.range(0, 10_000).forEach(i ->
        executor.submit(() -> {
            Thread.sleep(Duration.ofSeconds(1));
            return i;
        })
    );
} // executor автоматически закрывается и ожидает завершения

// 4. Thread.ofVirtual().factory() — для ThreadFactory
ThreadFactory factory = Thread.ofVirtual()
    .name("worker-", 0)
    .factory();
Thread t = factory.newThread(() -> doWork());
t.start();
```

**Проверка типа потока:**

```java
Thread.currentThread().isVirtual(); // true для виртуального потока
```

Виртуальные потоки являются daemon. Для запуска из короткой утилиты вызовите `immediate.join()` и `named.join()`, если основной поток должен дождаться результата. `newThread` создаёт незапущенный поток, а `start` запускает его. [Thread, JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html), [JEP 444](https://openjdk.org/jeps/444).

---

## Q17. В чём архитектурное отличие виртуальных потоков от платформенных?

```text
JDK 21. Один виртуальный поток ждёт готовности сокета на поддержанной операции JDK вне
монитора и нативного кадра. Второй готов исполнять Java-код. Кто планирует потоки и может ли
второй использовать тот же системный поток?
```

```mermaid
sequenceDiagram
    participant A as Виртуальный поток A
    participant B as Виртуальный поток B
    participant S as Сокет
    A->>S: Чтение
    Note over A,S: Данных пока нет
    Note over A,B: B готов исполняться
```

| Характеристика | Платформенный поток | Виртуальный поток |
|---------------|---------------------|-------------------|
| Управление | OS scheduler | JVM scheduler (ForkJoinPool) |
| Память (стек) | Ресурсы стека ОС, размер зависит от конфигурации | Кадры хранятся в растущих сегментах стека в куче |
| Стоимость создания | Создание платформенного потока и ресурсов ОС | Обычно ниже, измеряется на целевой нагрузке |
| Блокирующий I/O | Занимает платформенный поток на время ожидания | Поддержанная операция может освободить carrier. В Java 21 важны ограничения pinning |
| `ThreadLocal` | Расход зависит от числа потоков и объектов | Расход зависит от числа потоков и объектов |
| Пулинг | Часто используют для повторного использования и ограничения параллелизма | Один виртуальный поток на задачу. Внешние ресурсы ограничивают отдельно |
| Приоритет | Можно задать, эффект зависит от платформы | Фиксированный `NORM_PRIORITY` |
| Daemon | Настраивается | Всегда daemon |

В сценарии с сокетом первый виртуальный поток может демонтироваться, и JVM может запустить второй на освободившемся carrier. Когда I/O готово, первый может продолжить на другом carrier. Число потоков и затраты на создание зависят от нагрузки и реализации. [JEP 444](https://openjdk.org/jeps/444).

Сам цикл «mount → блокировка → unmount → mount» выглядит так:

```mermaid
sequenceDiagram
    participant VT as Virtual Thread
    participant CT as Carrier Thread (OS)
    participant IO as Средства ожидания I/O в JVM

    VT->>CT: mount (выполнение кода)
    VT->>IO: Чтение из сокета
    Note over VT,CT: unmount при ожидании
    Note over CT: Carrier доступен другим потокам
    IO-->>VT: Сокет готов, поток снова планируется
    Note over VT: Продолжение после mount на доступный carrier
```

> **Ключевой принцип:** не пулируйте виртуальные потоки. Они настолько дешёвые, что правильный подход — создавать новый поток для каждой задачи. Антипаттерн: `Executors.newFixedThreadPool()` с виртуальными потоками.

---

## Q18. (!) Когда НЕ стоит использовать виртуальные потоки?

```text
На JDK 21 сравнивают CPU-bound расчёт, ожидание сети вне монитора и ожидание сети внутри
synchronized. При большом числе запросов каждый поток также хранит крупный объект в
ThreadLocal. Где ожидается выигрыш и что измерять?
```

Виртуальные потоки снижают стоимость ожидания. На выигрыш влияют профиль нагрузки, pinning и стоимость контекста каждого потока.

1. **CPU-bound задач.** Выигрыш виртуального потока — в дешёвом откреплении на время ожидания. У чисто вычислительной задачи ожидания нет: несущий поток всё равно занят счётом, и количество параллельных вычислений упирается в число ядер. Миллион виртуальных потоков на CPU-задачах не ускорит расчёт, а только добавит накладных расходов.
2. **Блокирующего I/O внутри `synchronized` в Java 21.** Это может удерживать carrier (см. Q19). При подтверждённой проблеме сократите критическую секцию или рассмотрите `ReentrantLock`, сохранив протокол синхронизации; в JDK 24 поведение изменилось.
3. **Больших объектов в `ThreadLocal` при множестве задач.** Каждая привязка расходует память. Для неизменяемого контекста рассмотрите `ScopedValue` (preview в Java 21; Q24/Q37).
4. **Задач, где нужны приоритеты потоков.** Виртуальные потоки приоритеты игнорируют; если приложению нужен строгий порядок выполнения задач, задайте его политикой очереди исполнителя.

```java
// ПЛОХО — CPU-bound, нет выигрыша от виртуальных потоков
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> computeFibonacci(1_000_000)); // CPU-bound
}

// Java 21: synchronized + blocking I/O может удерживать carrier
synchronized (lock) {
    connection.read(); // Виртуальный поток прикрепляется к carrier
}

// Java 21: возможная замена после проверки проблемы
private final ReentrantLock lock = new ReentrantLock();
lock.lock();
try {
    connection.read(); // Виртуальный поток может открепиться
} finally {
    lock.unlock();
}
```

> **На собеседовании:** виртуальные потоки идеальны для I/O-bound задач с thread-per-request моделью (веб-серверы, микросервисы). Для CPU-bound задач используйте платформенные потоки или `ForkJoinPool`.

---

## Q19. Что такое pinning виртуального потока?

```text
Два виртуальных потока на JDK 21 выполняют Thread.sleep(1000). Первый вызов находится внутри
synchronized, второй вне монитора и нативного кадра. Как различается использование carrier
во время ожидания?
```

**Pinning** (закрепление) — ситуация, когда виртуальный поток на время блокирующей операции **не может** открепиться от несущего потока и удерживает его заблокированным. Это сводит на нет главное преимущество виртуальных потоков: дефицитный OS-поток простаивает в ожидании вместо того, чтобы обслуживать другие задачи. При массовом pinning несущих потоков перестаёт хватать, и пропускная способность падает.

**Причины pinning в Java 21:**
1. **`synchronized`-блок или метод**, внутри которого происходит блокирующая операция. JVM не умеет откреплять поток, находящийся под монитором объекта.
2. **Native-метод или вызов через FFM/JNI** — пока выполнение находится в нативном коде, открепление невозможно.

```java
// Вызывает pinning
synchronized (this) {
    Thread.sleep(1000); // Carrier thread заблокирован!
}

// Решение — использовать ReentrantLock
private final ReentrantLock lock = new ReentrantLock();

lock.lock();
try {
    Thread.sleep(1000); // Carrier thread освобождается
} finally {
    lock.unlock();
}
```

**Диагностика в Java 21.** В JFR событие `jdk.VirtualThreadPinned` помогает найти длительные закреплённые ожидания. Для приведённого `Thread.sleep` под монитором пригодны и параметры трассировки:

```bash
# JVM-флаг для обнаружения pinning
-Djdk.tracePinnedThreads=full   # полный стектрейс
-Djdk.tracePinnedThreads=short  # краткий вывод
```

> **Важно:** в Java 24 pinning от `synchronized` устранён (JEP 491). На Java 21 измеряйте закреплённое ожидание в горячих путях. Если оно существенно, сократите область монитора или рассмотрите `ReentrantLock` с сохранением гарантий синхронизации. Нативные ограничения сохраняются. [JEP 444](https://openjdk.org/jeps/444), [JEP 491](https://openjdk.org/jeps/491).

---

## Q20. Как виртуальные потоки работают с Spring Boot?

```text
Spring Boot 3.2, JDK 21, Spring MVC и встроенный Tomcat. Приложение использует штатную
автоконфигурацию, собственный Executor для части работы и JDBC-пул из 20 соединений. На
какие участки влияет включение виртуальных потоков?
```

В Spring Boot 3.2 на Java 21 свойство включает виртуальные потоки в поддерживаемых автоконфигурациях. Контроллеры Spring MVC могут сохранить блокирующий стиль.

```yaml
# application.yml — одна строка для включения
spring:
  threads:
    virtual:
      enabled: true
```

Свойство влияет на поддерживаемые автоконфигурации Spring Boot; пользовательские executors и серверные настройки проверяют отдельно:
- **Tomcat** при соответствующей автоконфигурации может обрабатывать HTTP-запросы в виртуальных потоках.
- **Spring MVC** сохраняет привычный блокирующий код; фактический исполнитель зависит от выбранного сервера и конфигурации.
- **`@Async`** и планировщик используют виртуальные потоки в автоконфигурированных исполнителях; собственные бины могут изменить это поведение.

Блокирующий стек Spring MVC + JDBC можно сохранить. Масштабирование ограничивают соединения БД, память, удалённые сервисы и фактическая конфигурация сервера.

Проверьте обработчик HTTP-запроса и `@Async` по отдельности, например через `Thread.currentThread().isVirtual()`. Если встроенный Tomcat и исполнитель приложения используют штатную конфигурацию, они могут работать на виртуальных потоках. Свойство не заменяет вручную созданный executor. При JDBC-пуле на 20 соединений остальные операции всё равно ждут свободного соединения. Для приложения, чья работа держится только на daemon-потоках, настройка `spring.main.keep-alive=true` помогает сохранить процесс запущенным. [Spring Boot 3.2.12](https://docs.spring.io/spring-boot/docs/3.2.12/reference/html/features.html#features.spring-application.virtual-threads).

> **Практический совет:** на Java 21 проверяйте pinning в блокирующих интеграциях через JFR; наличие `synchronized` само по себе не доказывает проблему.

---

## Q21. (!) Что такое structured concurrency?

```text
JDK 21: компиляция с --enable-preview --release 21, запуск с --enable-preview.
В try-with-resources владелец StructuredTaskScope.ShutdownOnFailure запускает fetchUser
и fetchOrder, затем вызывает join(). Обе подзадачи успели начаться. Оба результата нужны.
fetchOrder падает, пока fetchUser ждёт. Что произойдёт с fetchUser и когда вернутся
join() и close()?
```

```mermaid
graph LR
    R["Родительский запрос"] --> U["fetchUser: ожидает к моменту ошибки"]
    R --> O["fetchOrder: ошибка"]
```

**Structured concurrency** (JEP 453 — preview в Java 21; JEP 462 — следующий preview в Java 22) переносит на конкурентность принцип блочной структуры: подзадачи, запущенные в пределах блока, не могут пережить этот блок. Их время жизни ограничено scope родительской задачи — `close()` ждёт завершения подзадач. Запрос остановки прерывает их, но код, игнорирующий прерывание, может задержать выход.

**Проблема** неструктурированной конкурентности — связь «родитель ↔ подзадачи» теряется, как только задачи отправлены в `ExecutorService`:

```java
// executor принадлежит приложению; метод не закрывает его при выходе
ExecutorService executor = Executors.newFixedThreadPool(2);
Future<User> userFuture = executor.submit(() -> fetchUser(id));
Future<Order> orderFuture = executor.submit(() -> fetchOrder(id));

User user = userFuture.get();
Order order = orderFuture.get();
```

Итог неструктурированного подхода: если `fetchOrder` падает, пока родитель ждёт `userFuture.get()`, этот порядок откладывает обработку ошибки. Прерывание родительского ожидания само по себе не отменяет задачи в executor. Реакцию на ошибку и прерывание нужно реализовать явно.

**Structured concurrency — безопасный подход.** `try`-блок становится границей: `fork` запускает подзадачи внутри, `join` ждёт их, а закрытие scope дожидается завершения незавершённых подзадач; `ShutdownOnFailure` запрашивает их остановку при первой ошибке:

```java
// Structured concurrency — подзадачи привязаны к scope
try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    Subtask<User> userTask = scope.fork(() -> fetchUser(id));
    Subtask<Order> orderTask = scope.fork(() -> fetchOrder(id));

    scope.join();            // До завершения задач либо запроса shutdown
    scope.throwIfFailed();   // Пробрасываем исключение, если была ошибка

    // Обе задачи успешно завершились
    return new UserOrder(userTask.get(), orderTask.get());
} // close ждёт завершения запущенных потоков
```

```mermaid
graph TD
    A["Родитель запускает обе подзадачи"] --> B{"Как завершилось ожидание?"}
    B -->|Обе успешно завершились| C["join возвращается, результаты доступны"]
    B -->|Ошибка подзадачи| D["Политика вызывает shutdown"]
    D --> E["Прерывание незавершённой задачи и возврат из join"]
    E --> F["throwIfFailed сообщает ошибку"]
    C --> G["close дожидается выхода запущенных потоков"]
    F --> G
```

В сценарии с ошибкой `fetchOrder` политика запрашивает `shutdown()`, который прерывает незавершённую `fetchUser` и будит ожидающий `join()`. Владелец может получить ошибку через `throwIfFailed()` до выхода `fetchUser`. При выходе из блока `close()` дождётся фактического завершения её потока, даже если задача реагирует на прерывание с задержкой.

У базового `new StructuredTaskScope<>()` другая семантика. Ошибка одной подзадачи сама по себе не вызывает `shutdown()`. Если scope никто отдельно не останавливает и ожидание владельца не прервано, `join()` дождётся обеих задач. [JEP 453](https://openjdk.org/jeps/453), [StructuredTaskScope, JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/StructuredTaskScope.html).

---

## Q22. Как использовать StructuredTaskScope?

```text
JDK 21 с preview при сборке и запуске. В try-with-resources используется
StructuredTaskScope.ShutdownOnFailure. Для страницы нужны товар, отзывы и цена.
В первом запуске все ответы успешны, во втором запрос цены падает. В какой
последовательности работать с scope, ошибкой и результатами?
```

`StructuredTaskScope` в JDK 21 доступен в preview. Типичный сценарий: собрать страницу из нескольких независимых вызовов (товар, отзывы, цена), запустив их параллельно, дождавшись всех и аккуратно обработав ошибку любого:

```java
// Пример: параллельный запрос к нескольким сервисам
public record ProductPage(Product product, List<Review> reviews, Price price) {}

public ProductPage loadProductPage(String productId) throws Exception {
    try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
        Subtask<Product> productTask = scope.fork(() ->
            productService.getProduct(productId));
        Subtask<List<Review>> reviewsTask = scope.fork(() ->
            reviewService.getReviews(productId));
        Subtask<Price> priceTask = scope.fork(() ->
            pricingService.getPrice(productId));

        scope.join();
        scope.throwIfFailed();

        return new ProductPage(
            productTask.get(),
            reviewsTask.get(),
            priceTask.get()
        );
    }
}
```

**Порядок вызовов для этого сценария**

1. Владелец вызывает `fork()` для трёх запросов. По умолчанию фабрика создаёт виртуальные потоки. После `shutdown()` новый поток уже не запускается.
2. `join()` ожидает завершения задач либо возвращается после `shutdown()` выбранной политикой.
3. `throwIfFailed()` бросает `ExecutionException` с причиной первой зарегистрированной ошибки. В этом случае шаг чтения результатов пропускается.
4. На успешном пути владелец читает три результата внутри блока. `subtask.get()` возвращает уже доступный результат. Вызов для состояния, отличного от `SUCCESS`, бросает `IllegalStateException`.
5. При выходе из блока `close()` закрывает scope на обоих путях и ждёт завершения запущенных потоков. При необходимости закрытие само запрашивает `shutdown()`.

[JDK 21, ShutdownOnFailure](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/StructuredTaskScope.ShutdownOnFailure.html), [JDK 21, Subtask](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/StructuredTaskScope.Subtask.html).

---

## Q23. Какие стратегии завершения есть в StructuredTaskScope?

```text
JDK 21 с preview. В одном запросе нужны цена и остаток, во втором достаточно первого
пригодного ответа от любой из реплик. Какую политику выбрать для каждого и что происходит с
остальными подзадачами?
```

В preview API JDK 21 политика задаёт момент запроса `shutdown()`. Доступны два готовых варианта и возможность переопределить `handleComplete`.

### ShutdownOnFailure — «нужны все, любая ошибка фатальна»

При первой ошибке запрашивает остановку оставшихся подзадач через прерывание и пробуждает ожидающий `join`; `close()` затем ждёт фактического завершения:

```java
try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    var task1 = scope.fork(() -> callServiceA());
    var task2 = scope.fork(() -> callServiceB());

    scope.join();
    scope.throwIfFailed(); // Бросает исключение первой упавшей задачи

    return combine(task1.get(), task2.get());
}
```

### ShutdownOnSuccess — «достаточно любого одного»

При первом нормальном возврате подзадачи политика запрашивает прерывание остальных. Проверку пригодности нужно выполнить внутри подзадачи. В примере ответ годится, пока его срок действия позже момента проверки. Просроченный ответ кэша считается ошибкой подзадачи.

```java
record Reply(String body, Instant expiresAt) {}

static String requireFresh(Reply reply) throws IOException {
    if (!reply.expiresAt().isAfter(Instant.now())) {
        throw new IOException("Ответ просрочен");
    }
    return reply.body();
}

String fetchFirstUsable() throws InterruptedException, ExecutionException {
    try (var scope = new StructuredTaskScope.ShutdownOnSuccess<String>()) {
        scope.fork(() -> requireFresh(fetchFromPrimaryDC()));
        scope.fork(() -> requireFresh(fetchFromSecondaryDC()));
        scope.fork(() -> requireFresh(fetchFromCache()));

        scope.join();
        return scope.result();
    }
}
```

| Стратегия | Поведение | Сценарий применения |
|-----------|----------|----------|
| `ShutdownOnFailure` | Прерывает незавершённые задачи при первой ошибке | Нужны результаты всех подзадач (fan-out + join) |
| `ShutdownOnSuccess` | Прерывает незавершённые задачи при первом успехе | Достаточно любого ответа («кто быстрее», racing) |

Если все запущенные подзадачи завершились ошибкой, `ShutdownOnSuccess.result()` бросает `ExecutionException`. При обеих политиках прерывание кооперативное, поэтому `close()` может ждать дольше `join()`. [JDK 21, ShutdownOnSuccess](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/StructuredTaskScope.ShutdownOnSuccess.html).

---

## Q24. Что такое Scoped Values и чем они лучше ThreadLocal?

```text
В Java 21 с preview обработчик должен передать request-id нескольким уровням вызовов.
Вложенная операция временно использует другую метку. Какие значения увидят внутренний и
внешний код, в том числе после исключения?
```

**Scoped Values** появились в preview Java 21 (JEP 446), следующий preview вышел в Java 22 (JEP 464). API передаёт контекст вниз по стеку в пределах вызова, например request-id. Привязка доступна только для чтения. Свойства объекта по ссылке зависят от его типа.

**Чем `ThreadLocal` плох в этом мире:**
- **Память.** Значение привязано к потоку. При большом числе потоков объекты, сохранённые через `ThreadLocal`, могут заметно увеличить расход памяти.
- **Жизненный цикл.** Привязку можно сменить через `set()`. На живом переиспользуемом потоке её обычно убирают через `remove()` в `finally`. Иначе следующий запрос на том же потоке может увидеть старое значение.
- **Наследование.** `InheritableThreadLocal` передаёт начальное значение дочернему потоку; сам объект по умолчанию не копируется глубоко.

```java
// ThreadLocal — мутабельный, без scope
private static final ThreadLocal<User> LOCAL_USER = new ThreadLocal<>();

LOCAL_USER.set(user);
try {
    doWork(); // LOCAL_USER доступен
} finally {
    LOCAL_USER.remove();
}

// ScopedValue — иммутабельный, привязан к scope
private static final ScopedValue<User> CURRENT_USER = ScopedValue.newInstance();

ScopedValue.where(CURRENT_USER, user).run(() -> {
    doWork(); // CURRENT_USER доступен
    // Автоматически очищается при выходе из scope
});

// Чтение значения
User current = CURRENT_USER.get(); // Бросает NoSuchElementException, если не установлен
boolean bound = CURRENT_USER.isBound(); // Проверка наличия
```

| Критерий | `ThreadLocal` | `ScopedValue` |
|----------|--------------|---------------|
| Изменение привязки | `set()` / `remove()` | Динамический scope вызова. Возможна вложенная перепривязка |
| Scope | Срок жизни привязки в потоке | Привязан к `run()`/`call()` |
| Передача дочерним задачам | `InheritableThreadLocal`, если наследование включено | `StructuredTaskScope` захватывает привязки при создании |
| Память | Зависит от числа привязок и объектов | Зависит от вложенности и срока жизни scope |
| Очистка | Ручная (`remove()`) | Автоматическая |

При выходе из вложенного `where(...).run(...)` восстанавливается предыдущая привязка, в том числе при исключении. При отсутствии привязки `get()` бросает `NoSuchElementException`. [JEP 446](https://openjdk.org/jeps/446), [ScopedValue, JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ScopedValue.html).

---

## Q25. (!) Что такое Sequenced Collections?

```text
На Java 21 один метод должен принимать List и LinkedHashSet, другой принимает
SortedMap и LinkedHashMap. Обоим нужен доступ с концов и обратный обход.
Какой наиболее общий интерфейс подойдёт каждому методу без требований
индексации или сортировки?
```

```mermaid
graph LR
    L["Значения: a, b, c"] --> X["Запрос к началу, концу и обратному порядку"]
    M["Записи: a=1, b=2, c=3"] --> X
```

**Sequenced Collections** (JEP 431, Java 21) — три новых интерфейса в `java.util` (`SequencedCollection`, `SequencedSet`, `SequencedMap`), которые задают единый API для всех коллекций с определённым порядком элементов: единообразный доступ к первому и последнему элементу и к перевёрнутому представлению:

```mermaid
graph TD
    C[Collection] --> SC[SequencedCollection]
    M[Map] --> SM[SequencedMap]
    SC --> SS[SequencedSet]
    SC --> List
    SC --> Deque
    SS --> LinkedHashSet
    SS --> SortedSet
    SM --> LinkedHashMap
    SM --> SortedMap
    style SC fill:#f9f,stroke:#333
    style SM fill:#f9f,stroke:#333
    style SS fill:#f9f,stroke:#333
```

В сценарии с двумя методами `SequencedCollection` принимает и `List`, и `LinkedHashSet`, а `SequencedMap` принимает и `SortedMap`, и `LinkedHashMap`. Эти контракты дают доступ к краям и обратное представление по порядку обхода конкретной реализации.

**Проблема до Java 21.** Для разных типов с порядком обхода использовались разные методы. У `LinkedHashSet` своего метода доступа к последнему элементу не было, поэтому в примере последний элемент находят обходом:

```java
// До Java 21 — разные API для одной задачи
List<String> list = List.of("a", "b", "c");
list.get(0);                          // первый элемент
list.get(list.size() - 1);            // последний элемент

SortedSet<String> sortedSet = new TreeSet<>(list);
sortedSet.first();                    // первый
sortedSet.last();                     // последний

LinkedHashSet<String> linkedSet = new LinkedHashSet<>(list);
linkedSet.iterator().next();          // первый, если множество непустое
// Для последнего можно пройти итератор до конца.
```

```java
// Java 21+ — единый API через SequencedCollection
SequencedCollection<String> seq = new LinkedHashSet<>(List.of("a", "b", "c"));
seq.getFirst();     // первый элемент
seq.getLast();      // последний элемент
seq.reversed();     // обратный вид коллекции
```

Подробнее о коллекциях — в [вопросах по Java Collections](java-collections-interview.md).

Связи на схеме направлены от общего типа к более конкретному. `SequencedMap` расширяет `Map`, а `SequencedSet` объединяет `Set` и `SequencedCollection`. [JEP 431](https://openjdk.org/jeps/431).

---

## Q26. Какие методы добавляет интерфейс SequencedCollection?

```text
На Java 21 вызывающий код получает SequencedCollection и хочет прочитать, добавить и удалить
элементы с обоих краёв. Реализацией может быть изменяемый List, List.of(...) или SortedSet.
Какие операции доступны через интерфейс и что зависит от реализации?
```

Интерфейс закрывает три операции с краями коллекции — чтение, добавление и удаление первого/последнего элемента — плюс перевёрнутое представление. Важно: существующие коллекции получили это бесплатно — `List`, `Deque`, `LinkedHashSet`, `SortedSet` уже реализуют `SequencedCollection`, ничего подключать не нужно.

### SequencedCollection<E>

Сокращённый список сигнатур. Часть методов имеет реализацию по умолчанию.

```java
public interface SequencedCollection<E> extends Collection<E> {
    SequencedCollection<E> reversed();  // обратный вид
    void addFirst(E e);                 // добавить в начало
    void addLast(E e);                  // добавить в конец
    E getFirst();                       // получить первый
    E getLast();                        // получить последний
    E removeFirst();                    // удалить первый
    E removeLast();                     // удалить последний
}
```

### SequencedSet<E>

Добавляет лишь ковариантное переопределение `reversed()` (возвращает `SequencedSet`, а не общий `SequencedCollection`) — чтобы для множества вернуть множество:

```java
public interface SequencedSet<E> extends Set<E>, SequencedCollection<E> {
    SequencedSet<E> reversed(); // ковариантный override
}
```

### SequencedMap<K,V>

```java
public interface SequencedMap<K,V> extends Map<K,V> {
    SequencedMap<K,V> reversed();
    Map.Entry<K,V> firstEntry();
    Map.Entry<K,V> lastEntry();
    Map.Entry<K,V> pollFirstEntry();
    Map.Entry<K,V> pollLastEntry();
    V putFirst(K key, V value);
    V putLast(K key, V value);
    SequencedSet<K> sequencedKeySet();
    SequencedCollection<V> sequencedValues();
    SequencedSet<Map.Entry<K,V>> sequencedEntrySet();
}
```

**Пример использования:**

```java
var map = new LinkedHashMap<String, Integer>();
map.put("a", 1);
map.put("b", 2);
map.put("c", 3);

map.firstEntry();     // a=1
map.lastEntry();      // c=3
map.reversed().forEach((k, v) ->
    System.out.println(k + "=" + v)); // c=3, b=2, a=1

map.putFirst("z", 0); // z=0 в начало
map.pollLastEntry();   // удалить c=3
```

Интерфейс допускает необязательные операции. `List.of(...)` не поддерживает мутации, а у сортированных множеств и карт порядок задаёт компаратор, поэтому `addFirst`/`addLast` или `putFirst`/`putLast` бросают `UnsupportedOperationException`. На пустой коллекции чтение или удаление с края бросает `NoSuchElementException`. У `SequencedMap` методы `firstEntry`, `lastEntry` и `poll...Entry` возвращают `null` для пустой карты. [SequencedCollection](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/SequencedCollection.html), [SequencedMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/SequencedMap.html).

---

## Q27. Что такое String Templates?

```text
Сравните JDK 21 и JDK 23 для кода, который собирает сообщение с подстановкой выражения и
числовым форматированием. Что было доступно в preview и какую роль играли процессоры?
```

**String Templates** (JEP 430 — preview в Java 21; JEP 459 — второй preview в Java 22; отсутствуют с Java 23) — preview-механизм интерполяции строк: подстановка значений выражений прямо в литерал через `\{...}` с обязательным процессором (`STR`, `FMT`, `RAW`) перед строкой. Процессор получает фрагменты и значения. `STR` интерполирует их без защиты от SQL-инъекций или XSS; защиту должен реализовать подходящий пользовательский процессор либо API параметризованных запросов.

```java
// String Templates (preview в Java 21-22, убраны в Java 23)
String name = "World";
String greeting = STR."Hello, \{name}!";

// С выражениями
int x = 10, y = 20;
String result = STR."\{x} + \{y} = \{x + y}";

// FMT — с форматированием
double balance = 12.5;
String formatted = FMT."Balance: %10.2f\{balance}";

// RAW — получение StringTemplate объекта
StringTemplate template = RAW."Hello, \{name}!";
List<String> fragments = template.fragments();
List<Object> values = template.values();
```

> **Важно для собеседования:** String Templates не вошли в Java 23 после двух preview-раундов. Статус следующих версий нужно проверять отдельно. На данный момент для интерполяции используйте `String.formatted()` или `"text %s".formatted(value)`.

```java
// Рекомендуемые альтернативы (Java 17+)
String greeting = "Hello, %s! Age: %d".formatted(name, age);
// Для JSON используйте сериализатор: formatted() не экранирует значения по правилам JSON.
```

Для этого фрагмента на JDK 21 объявите `import java.lang.StringTemplate;`, `import java.util.List;`, `import static java.lang.StringTemplate.RAW;` и `import static java.util.FormatProcessor.FMT;`. `STR` доступен через неявный импорт preview. `String.formatted` доступен с Java 15. [JEP 430](https://openjdk.org/jeps/430), [JEP 459](https://openjdk.org/jeps/459), [JEP 465, отозванный третий preview](https://openjdk.org/jeps/465).

---

## Q28. Что такое Foreign Function & Memory API?

```text
JDK 21 с preview. Нужен вызов функции из системной библиотеки на Linux x86-64. Она читает
C-строку из памяти, выделенной в Java, и возвращает size_t. Какие части API отвечают за
сигнатуру вызова и за срок жизни памяти?
```

**Foreign Function & Memory (FFM) API** позволяет вызывать нативные функции и работать с off-heap памятью. Для показанного вызова достаточно Java API. FFM был preview в Java 19–21 и стал финальным в Java 22 (JEP 454). В JDK 17 предшественник был инкубаторным модулем (JEP 412), в JDK 21 это третий preview (JEP 442).

**Проблемы JNI**, которые решает FFM API:
- **Обвязка.** При прямом использовании JNI вызов сторонней C-функции обычно требует нативного моста. FFM позволяет описать такой вызов в Java.
- **Безопасность памяти.** FFM проверяет доступ к `MemorySegment` и связывает выделенную память с `Arena`. Вызов ошибочной нативной функции всё ещё способен повредить процесс.
- **Сложность и хрупкость.** JNI многословен и легко ошибиться; FFM выражает вызов декларативно — через `MethodHandle` и `FunctionDescriptor`.

```java
// FFM API — вызов нативной функции strlen из libc
// JDK 21 с preview, ABI с 64-битным size_t: Linux x86-64 или macOS arm64
import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;

// Получаем линкер и lookup для стандартных библиотек
Linker linker = Linker.nativeLinker();
SymbolLookup stdlib = linker.defaultLookup();

// Находим функцию strlen
MethodHandle strlen = linker.downcallHandle(
    stdlib.find("strlen").orElseThrow(),
    FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.ADDRESS)
);

// Выделяем off-heap память и вызываем strlen
try (Arena arena = Arena.ofConfined()) {
    MemorySegment str = arena.allocateUtf8String("Hello, FFM!");
    long len = (long) strlen.invoke(str);
    System.out.println("Length: " + len); // 11
} // Память автоматически освобождается
```

**Ключевые компоненты FFM API:**

| Компонент | Назначение |
|-----------|-----------|
| `Arena` | Управление жизненным циклом off-heap памяти |
| `MemorySegment` | Область памяти (on-heap или off-heap) |
| `MemoryLayout` | Описание структуры данных в памяти |
| `Linker` | Связывание с нативными функциями |
| `SymbolLookup` | Поиск нативных символов |
| `FunctionDescriptor` | Описание сигнатуры нативной функции |

> **Для собеседования:** FFM API охватывает нативные вызовы и управление foreign memory. Его производительность и безопасность зависят от конкретного вызова и соблюдения контракта нативной библиотеки.

Пример использует ABI с 64-битным `size_t` и доступом к `strlen` через `defaultLookup()`. Для JDK 21 строку выделяет `allocateUtf8String`. В финальном API JDK 22 для неё используют `allocateFrom`. Для запуска класса из classpath на JDK 21 включите `--enable-preview --enable-native-access=ALL-UNNAMED`. При использовании именованного модуля укажите его имя. [JEP 412](https://openjdk.org/jeps/412), [JEP 442](https://openjdk.org/jeps/442), [JEP 454](https://openjdk.org/jeps/454).

---

## Q29. Какие улучшения появились в API коллекций и утилитах?

```text
Команда переносит код с Java 17 на 21. Один участок собирает Stream в список, другой заранее
знает примерное число элементов для HashMap. Какие стандартные API подходят и в каких
версиях они появились?
```

Ниже методы стандартной библиотеки, доступные в Java 17 или добавленные к Java 21. Версия зависит от метода.

### Stream API (Java 16+)

```java
// Stream.toList() — немодифицируемый список (Java 16)
List<String> list = stream.toList();
// toList() допускает null-элементы, toUnmodifiableList() отклоняет их.

// Stream.mapMulti() — альтернатива flatMap (Java 16)
stream.<String>mapMulti((obj, consumer) -> {
    if (obj instanceof String s) {
        consumer.accept(s.toUpperCase());
    }
});
```

### Collections (Java 19 и 21)

```java
// Java 21
// Collections.unmodifiableSequencedCollection()
// Collections.unmodifiableSequencedSet()
// Collections.unmodifiableSequencedMap()

// Java 19: ожидаемое число отображений учитывается при выборе ёмкости
var map = HashMap.newHashMap(100); // Начальная ёмкость рассчитана на ожидаемые 100 элементов

// LinkedHashMap.newLinkedHashMap(int expectedSize)  // Java 19
// HashSet.newHashSet(int expectedSize)              // Java 19
// LinkedHashSet.newLinkedHashSet(int expectedSize)  // Java 19
```

### Math (Java 18+)

```java
// Math.ceilDiv(), Math.ceilMod() — деление с округлением вверх (Java 18)
int pages = Math.ceilDiv(totalItems, pageSize);
// Вместо (totalItems + pageSize - 1) / pageSize
```

### String improvements (Java 15)

```java
// String.stripIndent() — удаление отступов (для text blocks)
// String.translateEscapes() — обработка escape-последовательностей
// String.formatted() — форматирование (Java 15)
"Hello, %s!".formatted("World");
```

Подробнее о стримах — в [вопросах по Java Stream API](java-stream-interview.md).

`HashMap.newHashMap(n)` подбирает начальную ёмкость под ожидаемые `n` записей с коэффициентом загрузки по умолчанию. При росте карты сверх расчётного размера возможна перестройка. [HashMap, Java 19](https://docs.oracle.com/en/java/javase/19/docs/api/java.base/java/util/HashMap.html#newHashMap(int)), [Stream, Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/Stream.html#toList()).

---

## Q30. Что такое сильная инкапсуляция внутренних API JDK?

```text
На Java 17 библиотека из classpath вызывает setAccessible(true) для закрытого поля
java.lang. На Java 11 запускали её с --illegal-access=permit. Как диагностировать отказ и
какой вид доступа нужен этой библиотеке?
```

**Strong encapsulation of JDK internals** (JEP 403, Java 17) — финальный шаг многолетней инкапсуляции внутренних API JDK, начатой в Java 9 вместе с [модульной системой](java-modules-interview.md). Большинство внутренних пакетов с Java 17 закрыты для прежнего неявного доступа.

**Что изменилось:**
- Большинство внутренних пакетов, включая `jdk.internal.*`, закрыто для рефлексии по умолчанию; критические API вроде `sun.misc.Unsafe` остаются доступны из экспортируемых и открытых пакетов `jdk.unsupported`.
- `--illegal-access=permit` в Java 17 устарел и больше не открывает пакеты; запуск с ним лишь выдаёт предупреждение.
- Для глубокой рефлексии конкретный пакет открывают через `--add-opens`; для обычного доступа к типам при необходимости используют `--add-exports`.

```bash
# До Java 17 — можно было использовать
java --illegal-access=permit -jar myapp.jar

# Java 17+ — только явное открытие модулей
java --add-opens java.base/java.lang=ALL-UNNAMED \
     --add-opens java.base/sun.nio.ch=ALL-UNNAMED \
     -jar myapp.jar
```

**Распространённые проблемы при миграции:**
1. `sun.misc.Unsafe` остаётся доступным исключением, но для новых решений ищите поддерживаемый API, например `VarHandle` или FFM по задаче
2. `sun.reflect.ReflectionFactory` также остаётся в `jdk.unsupported`. Для прикладного кода предпочтительны поддерживаемые API.
3. Сторонние библиотеки (Hibernate, Spring) — обновите до версий с поддержкой Java 17

> **Для собеседования:** инкапсуляция — это не "сломали обратную совместимость", а завершение многолетнего перехода к модульной архитектуре JDK. Большинство библиотек уже адаптированы.

Для показанного доступа из classpath временный адресный параметр `--add-opens java.base/java.lang=ALL-UNNAMED` позволяет глубокой рефлексии обратиться к пакету. Для именованного модуля укажите модуль-получатель. [JEP 403](https://openjdk.org/jeps/403), [jdk.unsupported, JDK 17](https://docs.oracle.com/en/java/javase/17/docs/api/jdk.unsupported/module-summary.html).

---

## Q31. (!) Какова стратегия миграции с Java 8/11 на Java 17/21?

```text
Сервис на Java 11 с устаревшими зависимостями и глубокой рефлексией переносится на Java 21.
После запуска команда хочет испытать virtual threads. Как разнести проверку совместимости и
изменения модели выполнения?
```

```mermaid
graph LR
    A["Сервис на Java 11"] --- B["Целевой запуск на Java 21"]
    A --- C["Библиотека с глубокой рефлексией"]
    B --- D["Эксперимент с виртуальными потоками"]
```

Главная мысль для собеседования: миграция идёт **в два захода**. Сначала запустить и проверить приложение на целевой JDK: обновить зависимости, устранить несовместимости API и рефлексии, а временные `--add-opens` зафиксировать адресно. И только потом, отдельно и постепенно, внедрять новые фичи (records, sealed, pattern matching, virtual threads). Смешивать «поднять версию» и «переписать код под новые фичи» в один шаг — частая причина затяжной миграции.

### Пошаговый план миграции

```mermaid
graph LR
    A[Java 8/11] --> B[Обновить зависимости]
    B -->|Если нужен промежуточный этап| C[Проверка на Java 17]
    B --> D[Проверка на Java 21 с прежней моделью потоков]
    C --> D
    D --> E[Отдельные эксперименты с новыми возможностями]
    E --> F[Проверка виртуальных потоков под нагрузкой]
```

### Ключевые шаги

1. **Обновите зависимости** до версий, которые поддерживают вашу целевую JDK. Переход на Spring Boot 3 и Hibernate 6 проверяйте отдельно как смену платформы и зависимостей.
2. **Замените устаревшие API:**
   - При переходе на Spring Boot 3 замените API Java EE, перешедшие в Jakarta EE. Пакеты Java SE вроде `javax.sql` остаются.
   - `sun.misc.Unsafe` → `VarHandle`
   - `new Integer(5)` → `Integer.valueOf(5)` (deprecated constructors)
3. **Обновите библиотеку с несовместимой рефлексией.** Если нужна временная мера, добавьте адресный `--add-opens` и зафиксируйте, зачем он нужен.
4. **Адаптируйте CI/CD** — обновите JDK в Docker-образах и пайплайнах
5. **Постепенно внедряйте новые фичи:**
   - Records для DTO/value objects
   - Sealed classes для доменных иерархий
   - Pattern matching для упрощения кода
   - Virtual threads для I/O-heavy сервисов

### Частые проблемы при миграции

| Проблема | Решение |
|----------|---------|
| При переходе на Spring Boot 3 отсутствует `javax.servlet` | Обновить зависимость Servlet API и импорты до `jakarta.servlet`. `javax.sql` остаётся в модуле `java.sql` |
| `InaccessibleObjectException` | `--add-opens` или обновить библиотеку |
| Удалённые компоненты | Найти замену для используемого компонента, например Nashorn или RMI Activation. Основной API RMI остаётся |
| Security Manager | В Java 17 помечен к удалению, в Java 21 ещё доступен с ограничениями. Постоянно отключён с Java 24 |
| `finalize()` deprecated for removal | Использовать `Cleaner` API |

Пройти через JDK 17 можно как через промежуточную контрольную точку. Для сценария с целевой JDK 21 обязательна проверка на 21, а промежуточное обновление зависит от проекта. [Spring Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide), [Java SE 21, javax.sql](https://docs.oracle.com/en/java/javase/21/docs/api/java.sql/javax/sql/package-summary.html), [JDK 21 Migration Guide](https://docs.oracle.com/en/java/javase/21/migrate/), [JEP 411](https://openjdk.org/jeps/411), [JEP 486](https://openjdk.org/jeps/486).

---

## Q32. Что такое новый Random Generator API?

```text
На Java 17 одна программа подбирает воспроизводимый ГПСЧ для симуляции, другая генерирует
секретный токен. Можно ли использовать один интерфейс и одинаковый алгоритм? Как выбирают
реализацию?
```

**Enhanced Pseudo-Random Number Generators** из JEP 356 добавляет в Java 17 общий интерфейс `RandomGenerator` для разных алгоритмов ГПСЧ. До этого в JDK были, например, `Random`, `SplittableRandom`, `ThreadLocalRandom` и `SecureRandom` с разными API и назначением. Разделяемый экземпляр `Random` может создавать конкуренцию между потоками. Алгоритм можно выбрать по имени и работать с ним через общий интерфейс.

```java
// Новый интерфейс RandomGenerator — общий тип для всех генераторов
RandomGenerator rng = RandomGenerator.getDefault();

// Выбор конкретного алгоритма
RandomGenerator xoshiro = RandomGenerator.of("Xoshiro256PlusPlus");

// Jumpable — для параллельных стримов
RandomGenerator.JumpableGenerator jumpable =
    RandomGenerator.JumpableGenerator.of("Xoshiro256PlusPlus");

// Фабрика — перечисление всех доступных алгоритмов
RandomGeneratorFactory.all()
    .map(f -> f.name() + " (jumpable: " + f.isJumpable() + ")")
    .forEach(System.out::println);
```

**Иерархия интерфейсов:**

| Интерфейс | Возможности |
|-----------|------------|
| `RandomGenerator` | Базовый — `nextInt()`, `nextLong()`, `nextDouble()` |
| `StreamableGenerator` | Создание стримов генераторов |
| `JumpableGenerator` | "Прыжок" вперёд на большое расстояние |
| `LeapableGenerator` | Ещё больший прыжок |
| `SplittableGenerator` | Разделение на независимые генераторы |

> Старый класс `java.util.Random` теперь реализует `RandomGenerator`, обеспечивая обратную совместимость.

В симуляции фиксируйте алгоритм и seed через `RandomGeneratorFactory`, если нужен воспроизводимый сценарий. Для секрета выбирайте `SecureRandom`, обычные именованные ГПСЧ для этого не предназначены. [JEP 356](https://openjdk.org/jeps/356).

---

## Q33. Какие улучшения получил NullPointerException?

```text
OpenJDK 17 с включённым ShowCodeDetailsInExceptionMessages (настройка по умолчанию).
Объект user существует, а user.getAddress() возвращает null. Сравните исключение при
user.getAddress().getCity() и при явном throw new NullPointerException(). Что можно узнать
из сообщения?
```

**Helpful NullPointerExceptions** из JEP 358 появились в Java 14 и включены по умолчанию с JDK 15. Сообщение JVM уточняет, какое значение оказалось `null`. В цепочке вызовов вроде `a.getB().getC()` старый NPE не подсказывал, какое из звеньев пустое; новый указывает конкретную переменную или выражение:

```java
var user = new User("John", null);
user.getAddress().getCity().toUpperCase();
// Java 8-13:
// java.lang.NullPointerException

// Java 17+:
// java.lang.NullPointerException: Cannot invoke "Address.getCity()"
//   because the return value of "User.getAddress()" is null
```

**Примеры улучшенных сообщений:**

```java
a.b.c.d = 5;
// Cannot read field "c" because "a.b" is null

a[i][j] = 5;
// Cannot store to int array because "a[i]" is null

a.method(b.getValue());
// Cannot invoke "B.getValue()" because "b" is null
```

> Эта функция особенно полезна при отладке цепочек вызовов и длинных выражений. Рекомендуется использовать вместе с [правильной обработкой исключений](java-exceptions-interview.md).

Подробность формирует JVM для созданного ею NPE. Явный `new NullPointerException()` без сообщения такой подробности не добавляет. [JEP 358](https://openjdk.org/jeps/358), [JDK-8247371](https://bugs.openjdk.org/browse/JDK-8247371).

---

## Q34. Что такое Compact Number Formatting?

```text
На JDK 17 нужно показать 1 500 и 1 000 000 в компактном виде для английской и русской
локалей. Как выбрать формат и откуда берутся дробная часть и суффикс?
```

**Compact Number Formatting** доступно в `NumberFormat` с Java 12. Оно выдаёт сокращённые формы вроде «1.5K», «1M» и «1 млн». Удобно для UI: вместо «1 000 000» на кнопке или в счётчике показывается «1M». Формат зависит от локали и поставщика данных.

```java
NumberFormat fmt = NumberFormat.getCompactNumberInstance(
    Locale.US, NumberFormat.Style.SHORT);
fmt.setMaximumFractionDigits(1);

System.out.println(fmt.format(1_000));       // "1K"
System.out.println(fmt.format(1_500));       // "1.5K"
System.out.println(fmt.format(1_000_000));   // "1M"
System.out.println(fmt.format(1_000_000_000)); // "1B"

// Для русской локали
NumberFormat ruFmt = NumberFormat.getCompactNumberInstance(
    Locale.forLanguageTag("ru"), NumberFormat.Style.SHORT);
System.out.println(ruFmt.format(1_000_000)); // "1 млн"
```

Этот пример использует API, доступный в Java 17. Конкретный суффикс и пробелы зависят от локали и данных поставщика. `setMaximumFractionDigits(1)` разрешает один дробный знак. [NumberFormat, Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/text/NumberFormat.html#getCompactNumberInstance(java.util.Locale,java.text.NumberFormat.Style)).

---

## Q35. (!) Какие ключевые отличия между Java 17 и Java 21?

```text
Команда оценивает два релиза, Java 17 и Java 21. В списке требований sealed-иерархия, switch
с type patterns, виртуальные потоки и StructuredTaskScope. Какие возможности доступны в
каждом релизе без preview?
```

Java 17 и Java 21 относятся к LTS-релизам. Java 17 включает финальные records и `instanceof`-паттерны из Java 16 и финализирует sealed-классы. Java 21 финализирует pattern switch, record patterns и виртуальные потоки.

| Область | Java 17 (LTS) | Java 21 (LTS) |
|---------|---------------|---------------|
| **Records** | Стабильные (JEP 395) | + Record Patterns (JEP 440) |
| **Sealed Classes** | Стабильные (JEP 409) | Без изменений |
| **Pattern Matching** | `instanceof` финальный, pattern switch первый preview (JEP 406) | Pattern switch финальный (JEP 441) |
| **Switch** | Expressions финальные с 14 (JEP 361) | Финальный pattern switch с `when` |
| **Конкурентность** | Платформенные потоки | + Virtual Threads (JEP 444) |
| **Structured Concurrency** | Нет | Preview (JEP 453) |
| **Scoped Values** | Нет | Preview (JEP 446) |
| **Collections** | Без изменений | + Sequenced Collections (JEP 431) |
| **String Templates** | Нет | Первый preview (JEP 430), начиная с JDK 23 синтаксис отсутствует |
| **Unnamed patterns / variables** | Нет | Preview (JEP 443) |
| **Unnamed classes / instance main** | Нет | Preview (JEP 445) |
| **FFM API** | Incubator | Third preview (JEP 442) |
| **JDK Internals** | Сильная инкапсуляция | Без изменений |
| **Random** | Новый API (JEP 356) | Без изменений |

[Список возможностей JDK 17](https://openjdk.org/projects/jdk/17/), [список возможностей JDK 21](https://openjdk.org/projects/jdk/21/), [JEP 406](https://openjdk.org/jeps/406).

**Версия для нового проекта.** Выбор зависит от поддержки JDK в зависимостях и инфраструктуре:
- **Java 21** — если нужна LTS с virtual threads и завершённым pattern matching
- **Java 17** — если платформа и зависимости пока рассчитаны на неё
- **Java 25** — более новая LTS; каждую нужную preview-функцию проверяйте по документации этой версии

---

## Q36. Virtual Threads: детали реализации, Continuation и Carrier Threads

```text
На OpenJDK 21 виртуальный поток начинает вычисление, затем вызывает Thread.sleep вне
монитора и нативного кода, а после таймера продолжает. Где хранятся его кадры во время
ожидания и к какому carrier он может вернуться?
```

**Virtual Threads** (JEP 444, Java 21) в OpenJDK используют `Continuation` и планировщик. `Continuation` хранит приостановленный стек вызовов в куче, а шедулер монтирует виртуальный поток на несущий (carrier) платформенный поток, чтобы тот исполнялся, и может демонтировать при поддержанной блокирующей операции. Тогда ожидание освобождает carrier. В Java 21 это зависит от операции и отсутствия pinning.

**Внутренняя архитектура:**

```
Carrier Thread (Platform Thread, из ForkJoinPool)
    │
    └── Virtual Thread (монтируется на carrier)
            │
            └── Continuation (стек вызовов VT сохранён в heap)
```

**Continuation** в OpenJDK 21 хранит состояние вычисления для его приостановки и продолжения. На поддержанной операции, например `Thread.sleep` вне монитора и нативного кадра, виртуальный поток может быть приостановлен. Типичная последовательность:
```java
// Концептуально (не публичный API):
// При блокирующей операции VT выполняет:
// 1. Сохраняет стек в Continuation объект (в heap)
// 2. Демонтируется с carrier thread (unmount)
// 3. Carrier thread свободен для другого VT
// 4. Когда IO готово → Continuation восстанавливается
// 5. VT монтируется обратно на (возможно другой) carrier thread
```

**Пример для понимания:**
```java
// Пример большого числа ожидающих задач; предел зависит от ресурсов
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    IntStream.range(0, 10_000).forEach(i ->
        executor.submit(() -> {
            // Thread.sleep вызывает демонтирование VT, а не блокирование OS thread!
            Thread.sleep(Duration.ofSeconds(1));
            return i;
        })
    );
} // ждём завершения всех задач
// Число carrier threads и расход памяти зависят от реализации и нагрузки
```

**Carrier Threads и ForkJoinPool.** Несущие потоки — это небольшой выделенный `ForkJoinPool`. В OpenJDK 21 целевой parallelism по умолчанию связан с `Runtime.availableProcessors()`; фактическое число carrier threads может отличаться, например при компенсации блокировок. Параметры планировщика при необходимости задают при запуске JVM, до создания виртуальных потоков:
```bash
java -Djdk.virtualThreadScheduler.parallelism=8 \
     -Djdk.virtualThreadScheduler.maxPoolSize=256 -jar app.jar

# Мониторинг virtual threads:
jcmd <pid> Thread.dump_to_file -format=json threads.json
```

**Pinning — когда VT не может демонтироваться:**
```java
// Pinning происходит при:
// 1. synchronized блоки/методы
synchronized (lock) {
    Thread.sleep(1000); // VT PINNED! carrier thread заблокирован
}

// 2. Native методы (JNI)

// Решение: использовать ReentrantLock вместо synchronized
ReentrantLock lock = new ReentrantLock();
lock.lock();
try {
    Thread.sleep(1000); // VT может демонтироваться
} finally {
    lock.unlock();
}
```

**Structured Concurrency и VT:**
```java
// StructuredTaskScope — жизненный цикл VT ограничен scope-ом
try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    Subtask<String> user = scope.fork(() -> fetchUser(id));
    Subtask<List<Order>> orders = scope.fork(() -> fetchOrders(id));
    scope.join().throwIfFailed(); // до завершения задач или shutdown
    return new UserProfile(user.get(), orders.get());
}
// close запрашивает shutdown при необходимости и ждёт выхода запущенных потоков
```

После ожидания виртуальный поток может смонтироваться на том же или другом carrier. При некоторых операциях, которые удерживают carrier без pinning, OpenJDK 21 может временно увеличить число carrier. При pinning такой компенсации нет. `StructuredTaskScope` в последнем примере требует preview. [JEP 444](https://openjdk.org/jeps/444), [JEP 453](https://openjdk.org/jeps/453).

---

## Q37. (!) Scoped Values: альтернатива ThreadLocal в мире Virtual Threads

```text
Java 21 с preview. Привязка CURRENT_USER установлена при создании StructuredTaskScope.
Внутри запускают его подзадачу и отдельно обычный Thread.startVirtualThread. Какой запуск
получает привязку и можно ли перепривязать её во вложенном вызове?
```

**Scoped Values** в preview Java 21 (JEP 446) ограничивают привязку контекста длительностью вызова. Значение привязывается к scope (`where(...).run(...)`), доступно любому коду внутри этого scope через `get()` и автоматически исчезает на выходе. Такой API упрощает управление временем жизни контекста в virtual threads и structured concurrency. Сам объект, на который ссылается значение, может оставаться изменяемым.

**Проблемы ThreadLocal с Virtual Threads:**
```java
// ThreadLocal — проблемы:
// 1. Данные не наследуются child tasks автоматически (нужен InheritableThreadLocal)
// 2. Переиспользуемый поток сохраняет привязку, пока её не заменить или не снять.
// 3. С VT — тысячи VT × размер ThreadLocal = потенциально много памяти
// 4. Код с доступом к ключу может заменить привязку в своём потоке.
ThreadLocal<User> currentUser = new ThreadLocal<>();
currentUser.set(user); // привязка в текущем потоке
```

**Привязка контекста в пределах вызова:**
```java
// Объявление (статическое)
public static final ScopedValue<User> CURRENT_USER = ScopedValue.newInstance();
public static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();

// Привязка значения к scope
ScopedValue.where(CURRENT_USER, user)
           .where(REQUEST_ID, requestId)
           .run(() -> {
               // В этом scope — значения доступны
               processRequest(); // вызывает любой код ниже
           });
// После выхода восстанавливается предыдущая привязка. Без неё get() бросает исключение.

// Чтение
public void processRequest() {
    User user = CURRENT_USER.get(); // всегда корректно внутри scope
    log.info("Processing for {}", user.getName());
}
```

**Преимущества над ThreadLocal:**
```java
// 1. Автоматическое наследование в child tasks (StructuredTaskScope)
ScopedValue.where(CURRENT_USER, user).call(() -> {
    try (var scope = new StructuredTaskScope<>()) {
        // Child tasks АВТОМАТИЧЕСКИ видят CURRENT_USER
        scope.fork(() -> {
            User u = CURRENT_USER.get(); // работает!
            return fetchData(u);
        });
        scope.join();
    }
    return null;
});

// 2. Привязка доступна только для чтения
// CURRENT_USER.set(other) — не существует такого метода!

// 3. Вложенные scope — можно временно переопределить
ScopedValue.where(CURRENT_USER, adminUser).run(() -> {
    // В этом sub-scope CURRENT_USER = adminUser
    doAdminAction();
}); // вышли — снова предыдущее значение
```

**Сравнение ThreadLocal vs ScopedValue:**

| Характеристика | ThreadLocal | ScopedValue |
|----------------|-------------|-------------|
| Изменение привязки | `set()` / `remove()` | Динамический scope вызова. Возможна вложенная перепривязка |
| Область видимости | Срок жизни привязки в потоке | Динамический scope вызова |
| Передача дочерним задачам | `InheritableThreadLocal` | Через `StructuredTaskScope` |
| Очистка привязки | При переиспользовании потока нужна явная очистка | Привязка заканчивается при выходе из scope |
| С Virtual Threads | Расход зависит от числа привязок | Расход зависит от срока жизни scope и значения |
| API | `get()`/`set()`/`remove()` | `where(...).run(...)` / `get()` |

В JDK 21 `StructuredTaskScope` захватывает привязки при создании. В видимом сценарии подзадача этого scope видит `CURRENT_USER`, отдельный поток из `Thread.startVirtualThread` эту привязку не получает. Создавайте scope и вызывайте `fork` с теми же привязками. Для примера с `call` вызывающий метод должен обработать или объявить проверяемое исключение. [ScopedValue, JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ScopedValue.html), [JEP 446](https://openjdk.org/jeps/446).

---

## Q38. Sequenced Collections: SequencedCollection и SequencedMap

```text
Java 21. Исходный LinkedHashMap содержит a=1, b=2, c=3 в порядке вставки. Программа
сохраняет обратное представление, потом добавляет d=4 в исходную карту. Что увидит чтение
первого элемента сохранённого представления?
```

**Sequenced Collections** (JEP 431, Java 21) — новая прослойка интерфейсов (`SequencedCollection`, `SequencedSet`, `SequencedMap`), встроенная в существующую иерархию коллекций и дающая единый API для работы с краями упорядоченной коллекции.

**Проблема до Java 21:** у каждой упорядоченной коллекции был свой способ добраться до первого и последнего элемента — общего API не существовало:

```java
// До Java 21 — разный API для разных коллекций:
List<String> list = List.of("a", "b", "c");
list.get(0);                    // первый
list.get(list.size() - 1);     // последний

Deque<String> deque = new ArrayDeque<>();
deque.add("a");
deque.getFirst();               // первый
deque.getLast();                // последний

SortedSet<String> set = new TreeSet<>();
set.add("a");
set.first();                    // первый
set.last();                     // последний
```

**Новая иерархия интерфейсов:**

```
SequencedCollection<E>
    ├── List<E>
    ├── Deque<E>
    └── SequencedSet<E>
            └── SortedSet<E>

SequencedMap<K,V>
    └── SortedMap<K,V>
            └── NavigableMap<K,V>
```

**SequencedCollection — новые методы:**
```java
SequencedCollection<String> sc = new ArrayList<>(List.of("a", "b", "c"));

// Единый API для первого/последнего элемента
sc.getFirst();  // "a"
sc.getLast();   // "c"

// Добавление в начало/конец
sc.addFirst("z");  // ["z", "a", "b", "c"]
sc.addLast("x");   // ["z", "a", "b", "c", "x"]

// Удаление первого/последнего
sc.removeFirst();  // удаляет "z"
sc.removeLast();   // удаляет "x"

// Перевёрнутый view (не копия!)
SequencedCollection<String> reversed = sc.reversed();
// В этом примере reversed.getFirst().equals(sc.getLast())
```

**SequencedMap — новые методы:**
```java
SequencedMap<String, Integer> map = new LinkedHashMap<>();
map.put("one", 1);
map.put("two", 2);
map.put("three", 3);

map.firstEntry();  // Map.Entry("one", 1)
map.lastEntry();   // Map.Entry("three", 3)

map.pollFirstEntry();  // удаляет и возвращает первый
map.pollLastEntry();   // удаляет и возвращает последний

// Перевёрнутый view
SequencedMap<String, Integer> reversed = map.reversed();
```

**Практическое применение:**
```java
// Вместо list.get(list.size() - 1):
String last = list.getLast(); // на пустом списке бросает NoSuchElementException

// Работа с LinkedHashMap как с OrderedMap:
LinkedHashMap<String, Product> lruCache = new LinkedHashMap<>(16, 0.75f, true);
// Oldest entry (для LRU eviction):
Map.Entry<String, Product> oldest = lruCache.firstEntry();
```

В показанном сценарии `reversed().firstEntry()` у сохранённого представления вернёт `d=4`. Контракт представления и поддержка мутаций зависят от реализации. Методы `firstKey()` и `lastKey()` есть у `SortedMap`, а у переменной типа `SequencedMap` ключ можно получить из ненулевого `firstEntry()` или `lastEntry()`. [SequencedMap, JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/SequencedMap.html), [LinkedHashMap, JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedHashMap.html#reversed()).

---

## Q39. Pattern Matching for switch: guards и exhaustiveness (Java 21)

```text
Java 21 без preview. Выражение switch по Object содержит в указанном порядке
case Number n, case Integer i when i > 0, case null и default.
Допустим ли этот порядок? Что произойдёт с null после перестановки первых двух меток,
с case null и без него? Нужен ли default в другом выражении switch по sealed-типу,
где метки уже покрывают все прямые ветви?
```

**Pattern Matching for switch** стал финальным в Java 21 (JEP 441). Помимо самих type patterns в `case`, он добавляет три механизма, которые делают `switch` по-настоящему мощным: **guards** (условие `when` на паттерне), **exhaustiveness** (компилятор требует покрыть все случаи) и **обработку `null`** прямо в switch.

**Guards (`when`) — условия на паттернах:**
```java
// switch с type patterns и guards
Object obj = getShape();
String description = switch (obj) {
    case Integer i when i < 0 -> "отрицательное число: " + i;
    case Integer i when i == 0 -> "ноль";
    case Integer i -> "положительное: " + i;
    case String s when s.isEmpty() -> "пустая строка";
    case String s -> "строка: " + s;
    case null -> "null";
    default -> "неизвестный тип: " + obj.getClass().getSimpleName();
};
```

**Exhaustiveness (полнота) — компилятор требует покрыть все случаи:**
```java
sealed interface Shape permits Circle, Rectangle, Triangle {}
record Circle(double radius) implements Shape {}
record Rectangle(double w, double h) implements Shape {}
record Triangle(double base, double height) implements Shape {}

// Компилятор проверяет: все подтипы покрыты
double area = switch (shape) {
    case Circle c -> Math.PI * c.radius() * c.radius();
    case Rectangle r -> r.w() * r.h();
    case Triangle t -> 0.5 * t.base() * t.height();
    // default не нужен: sealed hierarchy полностью покрыта
};
// После добавления непокрытого подтипа повторная компиляция даст ошибку.
```

**Dominance (доминирование) — порядок паттернов имеет значение.** Ветки проверяются сверху вниз, поэтому более общий паттерн, стоящий выше, «перехватит» (доминирует) всё, что предназначалось более конкретному ниже. Компилятор это видит и не даёт собрать недостижимую ветку — частая ошибка вроде «`Number` раньше `Integer`» ловится сразу:
```java
// ОШИБКА КОМПИЛЯЦИИ: более общий паттерн раньше специфичного
String invalid = switch (obj) {
    case Number n -> "Number";
    case Integer i when i > 0 -> "положительное целое";
    case null -> "null";
    default -> "не число";
};

// ПРАВИЛЬНО: специфичный раньше
String valid = switch (obj) {
    case Integer i when i > 0 -> "положительное целое";
    case Number n -> "другое число";
    case null -> "null";
    default -> "не число";
};
```

**Обработка null в финальном pattern switch Java 21:**
```java
// Java 21 без preview: явная обработка null
switch (str) {
    case null -> System.out.println("null строка");
    case "" -> System.out.println("пустая строка");
    case String s when s.length() < 5 -> System.out.println("короткая");
    default -> System.out.println("длинная: " + str);
}
```

`case Number n` перед `case Integer i when i > 0` доминирует над вторым паттерном. `case null` перехватывает `null`. Без этой метки показанный switch бросает NPE, даже если имеет `default`. [JEP 441](https://openjdk.org/jeps/441).

---

## Q40. (!) Record Patterns: деконструкция в switch и instanceof

```text
Java 21 без preview. Запись ColoredPoint содержит Point и String color. Сравните
сопоставление вложенного паттерна с экземплярами new ColoredPoint(new Point(3, 4), "red") и
new ColoredPoint(null, "red"). Какие переменные доступны при совпадении?
```

**Record Patterns** (JEP 440, финальный в Java 21) **деконструируют** record прямо в паттерне: сматчили по типу — и тут же разобрали на компоненты, получив их как локальные переменные. Это убирает промежуточный шаг «привести → вызвать аксессоры» и читается как сопоставление по структуре, а не по типу.

**Базовый record pattern с instanceof:**
```java
record Point(int x, int y) {}
record ColoredPoint(Point point, String color) {}

Object obj = new ColoredPoint(new Point(3, 4), "red");

// До Java 21:
if (obj instanceof ColoredPoint cp) {
    Point p = cp.point();
    int x = p.x();
    String color = cp.color();
    System.out.println(x + ", " + color);
}

// Java 21 — record pattern деконструкция:
if (obj instanceof ColoredPoint(Point(int x, int y), String color)) {
    System.out.println(x + ", " + color);  // x, y, color — прямо в scope!
}
```

**Record Patterns в switch:**
```java
sealed interface Expr permits Num, Add, Mul {}
record Num(int value) implements Expr {}
record Add(Expr left, Expr right) implements Expr {}
record Mul(Expr left, Expr right) implements Expr {}

// Рекурсивный eval через switch + record patterns
int eval(Expr expr) {
    return switch (expr) {
        case Num(int v) -> v;
        case Add(Expr l, Expr r) -> eval(l) + eval(r);
        case Mul(Expr l, Expr r) -> eval(l) * eval(r);
    };
}

// Использование:
Expr e = new Add(new Mul(new Num(2), new Num(3)), new Num(4));
System.out.println(eval(e)); // 10
```

**Вложенная деконструкция с безымянным паттерном (preview в JDK 21, финал в 22):**
```java
record Address(String city, String country) {}
record User(String name, Address address) {}

// Глубокая деконструкция:
if (user instanceof User(String name, Address(String city, _))) {
    // Символ _ здесь требует JDK 21 с включённым preview.
    System.out.println(name + " из " + city);
}
```

**Guards с record patterns:**
```java
List<Object> shapes = List.of(
    new Circle(5.0),
    new Rectangle(3.0, 4.0),
    "not a shape"
);

for (Object obj : shapes) {
    String desc = switch (obj) {
        case Circle(double r) when r > 10 -> "большой круг, r=" + r;
        case Circle(double r) -> "маленький круг, r=" + r;
        case Rectangle(double w, double h) when w == h -> "квадрат " + w;
        case Rectangle(double w, double h) -> "прямоугольник " + w + "×" + h;
        default -> "не фигура";
    };
    System.out.println(desc);
}
```

**Применение финальных record patterns:**
- **Domain models**: разбор ADT (Algebraic Data Types) без instanceof-каскадов
- **JSON/API parsing**: деконструкция DTO в switch без промежуточных переменных
- **Compiler/interpreter**: реализация visitor pattern без boilerplate

В первом примере совпадение даёт `x = 3`, `y = 4` и `color = "red"`. Если вложенный `point` равен `null`, паттерн `Point(int x, int y)` не совпадёт. [JEP 440](https://openjdk.org/jeps/440), [JEP 443](https://openjdk.org/jeps/443).

---

## Q41. Как работали String Templates (preview) и процессор `STR`?

```text
В JDK 21 с preview строку, введённую пользователем, подставляют через STR в сообщение и в
текст SQL-запроса. Что именно делает процессор и от чего зависит безопасность каждого
использования?
```

**String Templates** (JEP 430, preview в Java 21; второй preview в Java 22; отсутствуют с Java 23) передавали фрагменты и вычисленные значения процессору. `STR` только интерполировал их в строку и сам не защищал от SQL injection или XSS. Пользовательский процессор мог реализовать контекстную защиту, например привязку параметров SQL.

Интерполяция подходит для обычного текстового сообщения. Для SQL значения передают через параметры запроса, а для HTML применяют экранирование для конкретного контекста вывода.

**String Templates — синтаксис:**
```java
// STR template processor — простая интерполяция
String name = "Alice";
int count = 5;

String greeting = STR."Hello, \{name}! You have \{count} messages.";
// → "Hello, Alice! You have 5 messages."

// Выражения в \{...}
String result = STR."2 + 2 = \{2 + 2}";
// → "2 + 2 = 4"

String info = STR."Thread: \{Thread.currentThread().getName()}";
```

**FMT processor — форматирование чисел:**
```java
double pi = Math.PI;
// Требуется import static java.util.FormatProcessor.FMT;
String s = FMT."Pi ≈ %.4f\{pi}";
// → "Pi ≈ 3.1416"
```

**Кастомный процессор с параметрами SQL:**

В примере фрагменты SQL заданы в исходном коде. Выражение шаблона стоит в позиции значения, допустимой для параметра JDBC. Имена таблиц и столбцов требуют отдельной проверки. Процессор читает данные и освобождает оператор и результат запроса внутри `try` с ресурсами. Сбой в `setObject()` уже находится внутри этой границы.

```java
StringTemplate.Processor<Optional<String>, SQLException> FIND_NAME =
    template -> {
        String sql = String.join("?", template.fragments());
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            List<Object> values = template.values();
            for (int i = 0; i < values.size(); i++) {
                statement.setObject(i + 1, values.get(i));
            }
            try (ResultSet rows = statement.executeQuery()) {
                return rows.next() ? Optional.of(rows.getString(1)) : Optional.empty();
            }
        }
    };

long userId = 42L;
Optional<String> name = FIND_NAME."SELECT name FROM users WHERE id = \{userId}";
```

Здесь `connection` открыт вызывающим кодом, `users.id` является первичным ключом, а `name` объявлен как `NOT NULL`. При наличии строки с `id = 42` процессор возвращает её имя. При отсутствии строки возвращает пустой `Optional`. Если привязка выбросит `SQLException`, оператор закроется, а возможная ошибка закрытия добавится к исходной как suppressed. [JLS 21 §14.20.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.20.3).

**Статус.** String Templates были preview в Java 21 и 22. В Java 23 синтаксис не вошёл. `STR` подходит для простой интерполяции. Для SQL пользовательское значение привязывают отдельно от текста запроса. [JEP 430](https://openjdk.org/jeps/430), [JEP 459](https://openjdk.org/jeps/459), [JEP 465](https://openjdk.org/jeps/465).

---

## Q42. Что позволяли Unnamed Classes и Instance Main Methods в Java 21 и как включить этот preview-синтаксис?

```text
Файл HelloWorld.java содержит только void main() { System.out.println("Hello"); }. Требуется
запустить его на JDK 21 в режиме исходного файла и отдельно собрать .class. Когда допустим
такой main и какие параметры нужны каждой команде?
```

**Unnamed Classes and Instance Main Methods** из JEP 445 в preview Java 21 позволяют опустить явное объявление класса и использовать нестатический `main`, в том числе без `String[] args`. Простую программу или скрипт можно написать в несколько строк.

**Проблема:** в традиционном «Hello World» новичок раньше времени сталкивается с `public class`, `static`, `String[] args` — концепциями, которые ему пока нечем объяснить:
```java
// Традиционный Hello World — пугает новичков
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

**Unnamed Classes — класс без объявления:**
```java
// Java 21 (preview) — файл HelloWorld.java:
void main() {
    System.out.println("Hello, World!");
}
// Члены файла относятся к неявно объявленному классу.
// Нет public class, нет static, нет String[] args
```

**Instance Main Method — метод может быть нестатическим:**
```java
// Поддерживается несколько форм main-метода (в порядке приоритета):
// 1. static void main(String[] args)  — классическая
// 2. static void main()               — без аргументов
// 3. void main(String[] args)         — instance, с аргументами
// 4. void main()                      — instance, без аргументов

// Для instance main нужен доступный конструктор без параметров.
// Пример instance main:
class MyApp {
    private final String name = "MyApp";

    void main() {
        System.out.println("Starting " + name);
        // Можно использовать this, поля экземпляра
    }
}
```

**Практическое применение (не только для новичков):**

```java
// Быстрые скрипты и утилиты — без лишнего кода:
// Файл: CheckPort.java
import java.net.Socket;

void main() {
    String host = "localhost";
    int port = 8080;
    try (var socket = new Socket(host, port)) {
        System.out.println("Port " + port + " is open");
    } catch (java.io.IOException e) {
        System.out.println("Connection failed: " + e.getMessage());
    }
}
// Запуск: java --enable-preview --source 21 CheckPort.java
```

**Связь с JEP 330 (Launch Single-File Programs, Java 11):**
```bash
# Java 11+: запуск .java файла напрямую (без компиляции)
java ClassicHello.java

# Java 21 (preview) + unnamed class:
# файл hello.java содержит только:
# void main() { System.out.println("Hello"); }
java --enable-preview --source 21 hello.java

# Компиляция и запуск класса в JDK 21:
javac --enable-preview --release 21 HelloWorld.java
java --enable-preview HelloWorld
```

**Статус.** Возможность прошла preview в JDK 21–24, с изменениями между выпусками. В Java 25 она финализирована как Compact Source Files and Instance Main Methods. Приведённые формы и порядок выбора относятся к JDK 21. [JEP 445](https://openjdk.org/jeps/445), [JEP 512](https://openjdk.org/jeps/512).

---

## See also

- [Java Core](java-core-interview.md) — базовые вопросы по Java: `Object`, `equals/hashCode`, `Comparable`
- [Java Concurrency](java-concurrency-interview.md) — многопоточность и виртуальные потоки (`Virtual Threads`, `StructuredTaskScope`)
- [Java 8](java-8-interview.md) — лямбды, стримы, `Optional` — фундамент для понимания современных Java-фич
- [Java Stream API](java-stream-interview.md) — `Gatherers` API (Java 22+), параллельные стримы, `Collectors`
- [Java Collections](java-collections-interview.md) — `SequencedCollection`, `SequencedMap` появились в Java 21
- [Java Modules](java-modules-interview.md) — модульная система `JPMS` (Java 9+), `jlink`, `ServiceLoader`
- [Java Types](java-types-interview.md) — `records`, `sealed classes`, `var` — ключевые нововведения Java 16-21
- [Java Generics](java-generics-interview.md) — обобщения и `type inference`, взаимодействие с `records`
- [JVM](../../jvm/jvm-interview.md) — устройство JVM, влияние `Virtual Threads` на планировщик, `GC` и `Project Loom`
- [Java 22–25](java-22-25-interview.md) — что нового после LTS 21: FFM, gatherers, scoped values, generational ZGC, PQC.
