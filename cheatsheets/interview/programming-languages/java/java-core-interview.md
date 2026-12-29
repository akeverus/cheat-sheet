---
title: "Вопросы на собеседовании: Java Core"
description: "Комплексное руководство по вопросам собеседования на тему Java Core: ключевые слова, ООП-механизмы, контракт Object, иммутабельность, classloading, reflection, современные возможности Java 14-21."
tags:
  - interview
  - programming-languages
  - java-core-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Core"
  - "Java Core interview"
  - "Java Core собеседование"
prerequisites: []
next: []
updated: "2026-05-19"
---
# Вопросы на собеседовании: `Java Core`

Комплексное руководство по вопросам собеседования на тему `Java Core` для `Senior Java Developer`. Включает ключевые слова и модификаторы, контракт `Object`, иммутабельность, механизм загрузки классов, `Reflection API`, обработку `null`, и современные возможности `Java 14–25`.

## Полезные ссылки

### Официальная документация

- [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se17/html/)
- [Java Tutorial](https://docs.oracle.com/javase/tutorial/)
- [Java API Documentation](https://docs.oracle.com/en/java/javase/17/docs/api/)
- [Java Interview Questions — Baeldung](https://www.baeldung.com/java-interview-questions)
- [Java equals() and hashCode() Contracts — Baeldung](https://www.baeldung.com/java-equals-hashcode-contracts)
- [Class Loaders in Java — Baeldung](https://www.baeldung.com/java-classloaders)
- [Guide to Java Reflection — Baeldung](https://www.baeldung.com/java-reflection)

## Содержание

**Ключевые слова и модификаторы**
- [Q1. (!) Что такое ключевое слово `final`?](#q1--что-такое-ключевое-слово-final)
- [Q2. Что такое метод по умолчанию (`default method`) в интерфейсе?](#q2-что-такое-метод-по-умолчанию-default-method-в-интерфейсе)
- [Q3. Что такое статические члены класса (`static`-поля и методы)?](#q3-что-такое-статические-члены-класса-static-поля-и-методы)
- [Q4. Можно ли объявить класс `abstract` без единого `abstract`-метода и зачем это нужно?](#q4-можно-ли-объявить-класс-abstract-без-единого-abstract-метода-и-зачем-это-нужно)
- [Q5. Что такое `Constructor Chaining` (цепочка конструкторов)?](#q5-что-такое-constructor-chaining-цепочка-конструкторов)
- [Q6. (!) Что такое `Overriding` и `Overloading` методов?](#q6--что-такое-overriding-и-overloading-методов)
- [Q7. Можно ли переопределить `static`-метод в подклассе?](#q7-можно-ли-переопределить-static-метод-в-подклассе)
- [Q8. Что такое модификаторы доступа (`visibility modifiers`): `public`, `private`, `protected`, package-private?](#q8-что-такое-модификаторы-доступа-visibility-modifiers-public-private-protected-package-private)
- [Q9. Что такое `this` и `super` в `Java`?](#q9-что-такое-this-и-super-в-java)
- [Q10. Можно ли переопределить `private`-метод в подклассе?](#q10-можно-ли-переопределить-private-метод-в-подклассе)

**Контракт `Object`, `equals` и `hashCode`**
- [Q11. (!) Что такое `Object` и какие методы он определяет?](#q11--что-такое-object-и-какие-методы-он-определяет)
- [Q12. (!) В чём разница между `==` и `equals()`?](#q12--в-чём-разница-между--и-equals)
- [Q13. (!) Что такое контракт `equals()` и `hashCode()`?](#q13--что-такое-контракт-equals-и-hashcode)
- [Q14. Что такое метод `clone()` и как правильно клонировать объект?](#q14-что-такое-метод-clone-и-как-правильно-клонировать-объект)
- [Q15. В чём разница между `shallow copy` (поверхностной) и `deep copy` (глубокой) копией?](#q15-в-чём-разница-между-shallow-copy-поверхностной-и-deep-copy-глубокой-копией)

**Иммутабельность и перечисления**
- [Q16. (!) Что такое `Immutable` класс и как его создать?](#q16--что-такое-immutable-класс-и-как-его-создать)
- [Q17. Как правильно сравнивать два значения `Enum` и почему?](#q17-как-правильно-сравнивать-два-значения-enum-и-почему)
- [Q18. (!) Что такое `Marker Interface`?](#q18--что-такое-marker-interface)
- [Q19. Что такое `Var-args` (переменное число аргументов) и какие у них ограничения?](#q19-что-такое-var-args-переменное-число-аргументов-и-какие-у-них-ограничения)

**Инициализация и загрузка классов**
- [Q20. Что такое блоки инициализации (`instance` и `static`) и в каком порядке они выполняются?](#q20-что-такое-блоки-инициализации-instance-и-static-и-в-каком-порядке-они-выполняются)
- [Q21. (!) Как работает загрузка классов в JVM?](#q21--как-работает-загрузка-классов-в-jvm)
- [Q22. Что такое делегирование загрузки классов (`Delegation Model`)?](#q22-что-такое-делегирование-загрузки-классов-delegation-model)
- [Q23. Можно ли написать собственный `ClassLoader` и где это применяется?](#q23-можно-ли-написать-собственный-classloader-и-где-это-применяется)

**`Reflection API`**
- [Q24. (!) Что такое `Reflection` и зачем он нужен?](#q24--что-такое-reflection-и-зачем-он-нужен)
- [Q25. Как получить информацию о классе через `Reflection`?](#q25-как-получить-информацию-о-классе-через-reflection)
- [Q26. Какие недостатки и ограничения у `Reflection`?](#q26-какие-недостатки-и-ограничения-у-reflection)

**Пакеты, `package` и `import`**
- [Q27. Что такое `package` и `import` в `Java`?](#q27-что-такое-package-и-import-в-java)

**Типы данных и автоупаковка**
- [Q28. (!) Что такое автоупаковка и распаковка (`autoboxing`/`unboxing`)?](#q28--что-такое-автоупаковка-и-распаковка-autoboxingunboxing)
- [Q29. Что такое `String Pool` и как он работает?](#q29-что-такое-string-pool-и-как-он-работает)

**`null`, `Optional` и защитное программирование**
- [Q30. Что такое `null` и какие есть стратегии избежать `NullPointerException`?](#q30-что-такое-null-и-какие-есть-стратегии-избежать-nullpointerexception)
- [Q31. (!) Что такое `Optional` и когда его использовать?](#q31--что-такое-optional-и-когда-его-использовать)

**Современные возможности Java**
- [Q32. Что такое Records (Java 16; preview с Java 14) и для чего они нужны?](#q32-что-такое-records-java-16-preview-с-java-14-и-для-чего-они-нужны)
- [Q33. Что такое compact constructors (компактные конструкторы) в `Records`?](#q33-что-такое-compact-constructors-компактные-конструкторы-в-records)
- [Q34. (!) Что такое `Sealed` classes (`Java 17`)?](#q34--что-такое-sealed-classes-java-17)
- [Q35. Что такое `Pattern Matching` for `instanceof` (`Java 16`)?](#q35-что-такое-pattern-matching-for-instanceof-java-16)
- [Q36. Что такое `switch expression` (`Java 14+`)?](#q36-что-такое-switch-expression-java-14)
- [Q37. Что такое `Text Blocks` (`Java 15`)?](#q37-что-такое-text-blocks-java-15)
- [Q38. Что такое `Pattern Matching` for `switch` (`Java 21`)?](#q38-что-такое-pattern-matching-for-switch-java-21)
- [Q39. Что такое SequencedCollection (Java 21) и что возвращает reversed()?](#q39-что-такое-sequencedcollection-java-21-и-что-возвращает-reversed)
- [See also](#see-also)

---

## Q1. Что такое ключевое слово `final` в `Java` и к каким элементам оно применяется?

Ключевое слово `final` в `Java` ограничивает изменяемость и наследование. Применяется к следующим объявлениям:

| Элемент | Эффект `final` |
|---------|----------------|
| Класс | Нельзя наследовать (`String`, `Integer`) |
| Метод | Метод экземпляра нельзя переопределить. Статический метод нельзя скрыть в подклассе |
| Поле | Значение присваивается один раз. Пустое `final`-поле экземпляра можно инициализировать в конструкторе, статическое поле в статическом инициализаторе |
| Локальная переменная | Значение нельзя изменить после первого присваивания |
| Параметр | Значение, полученное при вызове, нельзя переприсвоить |

```java
public final class UtilityClass {
    private final String name = "MyApp";

    public final void process() { }

    public void demo() {
        final int max = 3;
        max = 5;
    }
}
```

**Главная ловушка:** `final` фиксирует только саму ссылку, а не объект, на который она указывает. Ссылку нельзя перенаправить на другой объект, но **сам объект остаётся изменяемым** – например, в `final List<String> list` по-прежнему можно добавлять и удалять элементы. `List.of(...)` создаёт список с неизменяемой структурой, а `List.copyOf(source)` даёт снимок структуры. `Collections.unmodifiableList(source)` запрещает правки через представление, но последующие изменения `source` через другие ссылки остаются видимыми. Во всех случаях изменяемые элементы могут сохранять своё поведение. [List.copyOf](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection)), [Collections.unmodifiableList](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collections.html#unmodifiableList(java.util.List)).

Присваивание `max = 5` вызывает ошибку компиляции. Остальное объявление корректно.

## Q2. Что такое метод по умолчанию (`default method`) в интерфейсе?

Метод по умолчанию (`default method`) — это метод с готовой реализацией прямо внутри интерфейса. Появился в `Java 8`, помечается ключевым словом `default`. Класс, реализующий интерфейс, может либо унаследовать эту реализацию как есть, либо переопределить её.

`default` позволяет добавить реализацию без правок каждого существующего класса, если у класса нет конфликта наследования. `Collection` объявляет `stream()`, а `forEach()` получает от `Iterable`. [Iterable.forEach](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Iterable.html#forEach(java.util.function.Consumer)).

```java
interface Loggable {
    void log(String message);

    default void logInfo(String message) {
        log("[INFO] " + message);
    }

    default void logError(String message) {
        log("[ERROR] " + message);
    }
}

class ConsoleLogger implements Loggable {
    @Override
    public void log(String message) {
        System.out.println(message);
    }
}
```

**Конфликт ромба (diamond problem):** если класс наследует два одноимённых `default` с одной сигнатурой от независимых интерфейсов и своего подходящего метода у него нет, компилятор требует явного переопределения. В нём можно вызвать реализацию прямого суперинтерфейса через `InterfaceName.super.method()`. Для уже собранного вызова добавление второго конфликтующего `default` может привести к `IncompatibleClassChangeError`, если квалифицирующий тип вызова является подынтерфейсом обоих, методы имеют одну сигнатуру и результат, а интерфейсы не наследуются друг от друга. [JLS §13.5.7](https://docs.oracle.com/javase/specs/jls/se25/html/jls-13.html#jls-13.5.7). Подробнее о `default`-методах и лямбдах – в [вопросах по Java 8](java-8-interview.md).

## Q3. Что такое статические члены класса (`static`-поля и методы)?

Статические члены принадлежат самому классу, а не его экземплярам — они существуют в единственном числе, независимо от того, создан хоть один объект или нет. Объявляются модификатором `static`.

**Статические поля** — одна общая ячейка на все экземпляры; их инициализаторы выполняются при инициализации класса, которая не обязана совпадать с загрузкой. Меняешь значение — видят все экземпляры.

**Статические методы** — вызываются прямо на классе (`ClassName.method()`), без создания экземпляра. Поэтому у них нет `this` и нет доступа к нестатическим полям и методам: на момент вызова конкретного объекта может попросту не быть.

```java
public class Counter {
    private static int count = 0;

    public Counter() { count++; }

    public static int getCount() {
        return count;
    }
}
```

**Подводные камни:** статическое поле по сути глобальное состояние. Из-за этого его одновременно меняют разные потоки (нужна синхронизация), а тесты становятся хрупкими — изменения протекают между тестами, а статический метод нельзя подменить заглушкой без `Mockito.mockStatic()`.

## Q4. Можно ли объявить класс `abstract` без единого `abstract`-метода и зачем это нужно?

Да, абстрактных методов не требуется. Сам модификатор `abstract` уже запрещает создавать объект напрямую (`new` не сработает) — получить экземпляр можно только через подкласс. Абстрактные методы — лишь один из инструментов абстрактного класса, но не обязательное условие.

Зачем такой класс нужен:
1. **Запрет на создание экземпляров** — когда класс осмыслен только как база, а самостоятельный объект был бы бессмыслицей.
2. **Группировка общей логики** — готовые (неабстрактные) методы и поля, которые наследники получают «бесплатно».
3. **Шаблон Template Method** — база задаёт скелет алгоритма в обычном методе, а подклассы переопределяют отдельные шаги.

```java
public abstract class AbstractRepository {
    public void save(Object entity) {
        validate(entity);
        persist(entity);
    }

    protected void validate(Object entity) { /* общая логика */ }
    protected void persist(Object entity) { /* общая логика */ }
}
```

## Q5. Что такое `Constructor Chaining` (цепочка конструкторов)?

Цепочка конструкторов — это вызов другого конструктора того же класса через `this(...)` или родителя через `super(...)`. До Java 25 в стандартном синтаксисе явный вызов должен был быть первым оператором. В Java 25 перед ним разрешён ограниченный пролог, например для проверки параметров. Цепочка помогает сосредоточить общую инициализацию в одном конструкторе.

```java
// Уровень языка Java 25, preview выключен.
public class Connection {
    private final String host;
    private final int port;
    private final int timeout;

    public Connection() {
        this("localhost");              // → Connection(String)
    }

    public Connection(String host) {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host");
        }
        this(host, 8080);              // → Connection(String, int)
    }

    public Connection(String host, int port) {
        this(host, port, 30_000);      // → Connection(String, int, int)
    }

    public Connection(String host, int port, int timeout) {
        this.host = host;
        this.port = port;
        this.timeout = timeout;
    }
}
```

**Правила:** в теле конструктора допускается не более одного явного вызова `this(...)` или `super(...)`. Если их нет, компилятор добавляет `super()` без аргументов; при отсутствии доступного конструктора родителя без параметров код не скомпилируется. В раннем контексте конструирования запрещено читать поля создаваемого объекта или вызывать его методы экземпляра. Допустимо простое присваивание собственному полю экземпляра без инициализатора, например `this.host = host;` перед явным `super(...)`. Для `final` действуют правила определённого присваивания. [JLS §8.8.7](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.8.7).

## Q6. В чём разница между `Overriding` (переопределением) и `Overloading` (перегрузкой) методов?

Это два разных механизма с похожими названиями — главное не путать.

**Переопределение (`overriding`)** – подкласс даёт методу родителя с подходящей **подсигнатурой** новую реализацию. Какую версию вызвать, JVM решает в **runtime** по фактическому типу объекта (динамическая диспетчеризация) – это и есть полиморфизм. Подсигнатура может совпадать с исходной сигнатурой либо с её стиранием, например при переопределении унаследованного generic-метода методом без собственных параметров типа. [JLS §8.4.2](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.2).

```java
class Animal {
    public String sound() { return "..."; }
}

class Cat extends Animal {
    @Override
    public String sound() { return "Мяу"; }
}
```

**Перегрузка (`overloading`)** — несколько методов с одним именем, но **разной сигнатурой** (разные типы или число аргументов). Какой из них вызвать, компилятор выбирает в **compile time** по типам аргументов. Возвращаемый тип в сигнатуру не входит — отличить методы только им нельзя.

```java
class MathUtils {
    public int add(int a, int b) { return a + b; }
    public double add(double a, double b) { return a + b; }
    public int add(int a, int b, int c) { return a + b + c; }
}
```

| Критерий | `Overriding` | `Overloading` |
|----------|-------------|---------------|
| Сигнатура | Подсигнатура | Разные сигнатуры без конфликта после стирания |
| Объявления | Метод предка и метод подтипа | Собственные и доступные унаследованные методы |
| Разрешение | Runtime | Compile time |
| Аннотация | `@Override` | Нет |
| Возвращаемый тип | Совместимый с методом предка, для ссылок допустим подтип | Может различаться, но сам по себе перегрузку не образует |

Подробнее о полиморфизме — в [вопросах по ООП](java-oop-interview.md).

## Q7. Можно ли переопределить `static`-метод в подклассе?

Нет — переопределить (`override`) нельзя, можно только **скрыть** (`hiding`). Статический метод привязан к классу, а не к объекту, поэтому динамической диспетчеризации для него нет. Если в подклассе объявить метод с той же сигнатурой, он не заменяет родительский, а прячет его: какой именно вызовется, определяется **типом ссылки на этапе компиляции**, а не реальным типом объекта.

```java
class Parent {
    public static void greet() { System.out.println("Parent"); }
}

class Child extends Parent {
    public static void greet() { System.out.println("Child"); }
}

Parent.greet();
Child.greet();
Parent ref = new Child();
ref.greet();
```

Это принципиальное отличие от `overriding`: нет динамической диспетчеризации, нет полиморфизма.

Порядок вывода — `Parent`, `Child`, `Parent`. Для последнего вызова важен объявленный тип `ref`.

## Q8. Что такое модификаторы доступа (`visibility modifiers`): `public`, `private`, `protected`, package-private?

Модификаторы доступа определяют, откуда виден член класса, и реализуют инкапсуляцию — скрывают внутренности, оставляя наружу только нужный интерфейс. От самого закрытого к самому открытому: `private` → package-private → `protected` → `public`.

| Модификатор | В объявляющем типе | В пакете | В подклассе другого пакета | В прочем клиентском коде |
|-------------|-------|-------|-------------------------|----------|
| `private` | Да | Нет | Нет | Нет |
| package-private (без модификатора) | Да | Да | Нет | Нет |
| `protected` | Да | Да | Да | Нет |
| `public` | Да | Да | Да | При доступном объявляющем типе |

Для обращения к публичному API из другого именованного модуля читающий модуль должен читать модуль объявления, а пакет должен экспортироваться этому клиенту. У `private` есть доступ из тела охватывающего типа верхнего уровня. Для `protected`-члена экземпляра вне пакета учитывается и тип квалифицирующего выражения: в подклассе доступ идёт через объект этого подкласса либо его подтипа. [JLS §6.6](https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.6).

**Эмпирическое правило — давать минимально достаточный доступ:**
- Поля — `private` (полная инкапсуляция, доступ только через методы).
- Методы публичного API — `public`.
- Методы-хуки для наследников — `protected`.
- Внутренняя логика пакета, не предназначенная наружу, — package-private (без модификатора).

## Q9. Что такое `this` и `super` в `Java`?

`this` — ссылка на текущий объект. Используется для:
- Различения полей и параметров (`this.name = name`)
- Вызова другого конструктора (`this(args)`)
- Передачи текущего объекта в метод (`callback.accept(this)`)

`super` входит в специальные формы доступа к членам суперкласса и вызова его конструктора. Получателем доступа к члену остаётся текущий объект. Примеры:
- Вызова конструктора суперкласса (`super(args)`)
- Вызова переопределённого метода суперкласса (`super.method()`)

`this(...)` и `super(...)` нельзя вызвать вместе в одном теле конструктора. В Java 25 перед явным вызовом допустим ограниченный пролог, как в Q5. [JLS §15.11.2](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.11.2).

## Q10. Можно ли переопределить `private`-метод в подклассе?

Нет. `private`-метод не наследуется и не переопределяется. Метод с такой же сигнатурой в подклассе – **отдельный независимый метод**, никак не связанный с родительским. Аннотация `@Override` на нём даст ошибку компиляции – это удобный способ убедиться, что переопределение действительно произошло.

```java
class Parent {
    private void doWork() { System.out.println("Parent"); }

    public void execute() { doWork(); }
}

class Child extends Parent {
    private void doWork() { System.out.println("Child"); }
}

new Child().execute();
```

Вложенный подкласс может вызвать закрытый метод на явно указанном объекте подходящего типа, если вызов находится внутри того же объявления верхнего уровня. Например, такой подкласс может выполнить `parent.doWork()` при `Parent parent`. Это доступ к закрытому члену, без динамического выбора переопределения. [JLS §6.6.1](https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.6.1).

Вызов `execute()` печатает `Parent`: тело метода обращается к закрытому `Parent.doWork()`.

## Q11. Что такое класс `Object` и какие ключевые методы он определяет?

`Object` — корень всей иерархии классов в `Java`: любой класс, прямо или транзитивно, наследуется от него (даже если `extends` не написан). Благодаря этому переменную любого типа можно положить в `Object`, а его методы доступны у каждого объекта.

Ключевые методы, которые `Object` отдаёт всем потомкам:

| Метод | Назначение |
|-------|-----------|
| `equals(Object)` | Логическое равенство |
| `hashCode()` | Хэш-код для хэш-коллекций |
| `toString()` | Строковое представление |
| `getClass()` | Класс объекта в runtime |
| `clone()` | Копирование объекта (shallow) |
| `finalize()` | **Deprecated** с `Java 9`; deprecated for removal с `Java 18` (JEP 421), но ещё не удалён |
| `wait()` / `notify()` / `notifyAll()` | Механизм ожидания/уведомления потоков |

На собеседовании ожидают знание контракта `equals()`/`hashCode()` (см. Q13) и понимание, почему `finalize()` — антипаттерн (непредсказуемое время вызова, проблемы с производительностью `GC`). Подробнее о потоках и `wait/notify` — в [вопросах по многопоточности](java-concurrency-interview.md).

## Q12. В чём разница между `==` и методом `equals()`?

Коротко: `==` сравнивает идентичность (та ли это ссылка), а `equals()` — смысловое равенство (одинаковое ли содержимое).

`==` для **примитивов** сравнивает сами значения, а для **ссылочных типов** — адреса: `true` только если обе ссылки указывают на один и тот же объект в памяти.

`equals()` — метод из `Object`; в базовой реализации он работает ровно как `==` (сравнивает ссылки). Чтобы сравнивать по содержимому, его переопределяют — именно поэтому у `String`, оберток и большинства value-объектов `equals()` сравнивает данные.

```java
String s1 = new String("hello");
String s2 = new String("hello");

System.out.println(s1 == s2);
System.out.println(s1.equals(s2));

String s3 = "hello";
String s4 = "hello";
System.out.println(s3 == s4);
```

Контракт `equals()` (пять свойств):
1. **Рефлексивность**: `x.equals(x)` → `true`
2. **Симметричность**: `x.equals(y)` → `y.equals(x)`
3. **Транзитивность**: `x.equals(y)` и `y.equals(z)` → `x.equals(z)`
4. **Консистентность**: многократные вызовы дают одинаковый результат
5. **Null-безопасность**: `x.equals(null)` → `false`

Результаты сравнений — `false`, `true`, `true`: два новых объекта, равное содержимое и один канонический объект для одинаковых литералов.

## Q13. Что такое контракт `equals()` и `hashCode()` и почему его важно соблюдать?

Контракт — это правило согласованности двух методов: переопределяя один, обязательно переопределяй и второй, иначе хеш-коллекции сломаются. Суть в трёх пунктах:

1. Если `a.equals(b) == true`, то `a.hashCode() == b.hashCode()` — **обязательно**. Равные объекты должны давать одинаковый хеш.
2. Как следствие: если `a.hashCode() != b.hashCode()`, то объекты заведомо не равны (`a.equals(b) == false`).
3. Обратное **не гарантируется**: одинаковый `hashCode` ещё не значит, что объекты равны — это допустимая коллизия, дальше решает `equals()`.

**Почему это важно.** В OpenJDK 25.0.2 метод `HashMap.get` для ненулевого ключа вычисляет внутренний хеш `h ^ (h >>> 16)`, где `h` берётся из `hashCode()`. Затем он выбирает бакет по индексу `(n - 1) & hash`, где `n` равно длине таблицы. Совпадение индекса лишь направляет поиск в один бакет. Для совпадения с узлом нужен тот же полный внутренний хеш, который хранится в узле. При совпадении хеша поиск проверяет идентичность ссылок и при необходимости вызывает `equals()`. Так, строки `"Aa"` и `"BB"` имеют одинаковый `hashCode()` (2112), а `equals()` различает их. [OpenJDK 25.0.2, HashMap](https://github.com/openjdk/jdk25u/blob/jdk-25.0.2-ga/src/java.base/share/classes/java/util/HashMap.java).

**Нарушение контракта** приводит к некорректной работе `HashMap`, `HashSet`, `Hashtable`:

```java
public class Employee {
    private final String name;
    private final int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee that = (Employee) o;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }
}
```

Для двух экземпляров `new Employee("Иван", 1)` равенство и хеш согласованы. Поиск по второму найдёт запись, добавленную по первому. Если переопределить только `equals()`, у равных ключей могут оказаться разные хеши. Следующий тип намеренно задаёт разные хеши для равных ключей.

```java
final class BrokenEmployeeKey {
    private final int id;
    private final int hash;

    BrokenEmployeeKey(int id, int hash) {
        this.id = id;
        this.hash = hash;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof BrokenEmployeeKey key && id == key.id;
    }

    @Override
    public int hashCode() {
        return hash;
    }
}

var stored = new BrokenEmployeeKey(1, 1);
var lookup = new BrokenEmployeeKey(1, 17);
Map<BrokenEmployeeKey, String> map = new HashMap<>(16);
map.put(stored, "отдел продаж");

System.out.println(lookup.equals(stored));
System.out.println(map.get(lookup));
System.out.println(map.get(new BrokenEmployeeKey(1, 1)));
```

Вывод по строкам: `true`, `null`, `отдел продаж`. После первой вставки длина таблицы равна 16. Для хешей 1 и 17 сдвиг на 16 бит даёт ноль, поэтому внутренние хеши остаются 1 и 17. Маска 15 даёт одинаковый индекс: `15 & 1 == 1` и `15 & 17 == 1`. При поиске с хешем 17 узел с сохранённым хешем 1 отбрасывается до вызова `equals()`. Контрольный поиск по другому экземпляру с хешем 1 доходит до проверки равенства и находит значение.

Формула индекса и порядок проверок описывают реализацию OpenJDK 25.0.2. Общий контракт Java требует, чтобы у равных ключей совпадали результаты `hashCode()`. Наблюдаемый промах в примере относится к ключу с нарушенным контрактом. [Object.hashCode()](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Object.html#hashCode()).

## Q14. Что такое метод `clone()` и как правильно клонировать объект?

`clone()` — `protected`-метод `Object`, создающий **поверхностную копию** (shallow copy) объекта. Чтобы он сработал, класс обязан реализовать маркерный интерфейс `Cloneable`, иначе — `CloneNotSupportedException`. Это один из самых критикуемых механизмов JDK.

**Почему `clone()` неудобен:**
- **Нарушает инкапсуляцию** — чтобы клонировать снаружи, метод приходится переопределять как `public`, а сам `Cloneable` даже не объявляет `clone()`.
- **Делает только shallow copy** — вложенные объекты остаются общими, их копирование надо дописывать вручную.
- **Соглашение при наследовании.** Вызов `super.clone()` по цепочке до `Object.clone()` сохраняет фактический тип копии. `Object.clone()` копирует значения полей без вызова конструктора. Ссылочные поля в такой копии по-прежнему указывают на те же объекты. [Object.clone](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Object.html#clone()).

**Современные альтернативы** (предпочтительнее):

```java
// 1. Копирующий конструктор
public class Address {
    private String city;
    private String street;

    public Address(String city, String street) {
        this.city = city;
        this.street = street;
    }

    public Address(Address other) {
        this.city = other.city;
        this.street = other.street;
    }

    // 2. Статический фабричный метод
    public static Address copyOf(Address original) {
        return new Address(original);
    }
}
```

Joshua Bloch в «Effective Java» рекомендует **избегать `clone()`** и использовать копирующие конструкторы или фабричные методы.

## Q15. В чём разница между `shallow copy` (поверхностной) и `deep copy` (глубокой) копией?

Разница в том, как глубоко копируются вложенные объекты.

**Shallow copy (поверхностная)** — поля переносятся «как есть»: примитивы дублируются по значению, а ссылки копируются как ссылки. В результате оригинал и копия **разделяют одни и те же вложенные объекты** — изменишь список в одном, изменится и в другом.

**Deep copy (глубокая)** — рекурсивно копируется и сам объект, и все вложенные объекты. Копия полностью независима: правки в ней никак не задевают оригинал.

```java
class Department {
    String name;
    List<String> employees;

    Department copyA() {
        Department copy = new Department();
        copy.name = this.name;
        copy.employees = this.employees;
        return copy;
    }

    Department copyB() {
        Department copy = new Department();
        copy.name = this.name;
        copy.employees = new ArrayList<>(this.employees);
        return copy;
    }
}
```

`Object.clone()` по умолчанию делает `shallow copy`. Для `deep copy` — ручная реализация, сериализация или библиотеки (`Apache Commons`, `Cloner`).

`copyA()` разделяет список с оригиналом. `copyB()` создаёт отдельный список. Сами элементы `String` можно переиспользовать благодаря их неизменяемости.

## Q16. Что такое иммутабельный (`Immutable`) класс и как его правильно создать?

> [!quiz-input]
>
> ~~~text
> Money принимает ArrayList<String> с одним тегом "gift". Сумма передаётся
> как обычный BigDecimal, без подклассов. После создания клиент добавляет тег
> в исходный список, а затем пытается очистить список, полученный из getTags().
> После обоих действий повторный getTags() должен по-прежнему содержать
> ровно один тег "gift". Выберите подход с этой гарантией.
> ~~~

Неизменяемый (immutable) класс — это класс, объект которого после создания нельзя изменить ни одним способом. Любая «модификация» возвращает новый объект, а исходный остаётся прежним. Примеры в JDK: `String`, обёртки (`Integer`), `LocalDate`.

Чтобы сохранить наблюдаемое состояние, ограничивают расширение типа, если оно может нарушить контракт, и контролируют ссылки на изменяемые данные. Типичный вариант для value-объекта использует закрытый для наследования класс и `private final` поля без сеттеров. Для изменяемой части делают снимок при приёме. Если внутри хранится изменяемый объект, при чтении можно вернуть независимую копию. Когда внутренняя структура и её элементы неизменяемы, допустимо переиспользовать её и в геттере.

В примере допускаются экземпляры непосредственно `BigDecimal`, без подклассов. Это проверяет конструктор: подкласс мог бы хранить меняющееся состояние и переопределить, например, `toString()`. Список строк фиксируется через `List.copyOf`, поэтому изменения исходного списка не влияют на содержимое `Money`. Геттер может отдавать сохранённый список. [BigDecimal](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/math/BigDecimal.html), [List.copyOf](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection)).

```java
public final class Money {
    private final BigDecimal amount;
    private final Currency currency;
    private final List<String> tags;

    public Money(BigDecimal amount, Currency currency, List<String> tags) {
        if (Objects.requireNonNull(amount, "amount").getClass() != BigDecimal.class) {
            throw new IllegalArgumentException("amount must be a BigDecimal");
        }
        this.amount = amount;
        this.currency = currency;
        this.tags = List.copyOf(tags);
    }

    public BigDecimal getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
    public List<String> getTags() { return tags; }
}
```

Снимок можно безопасно читать из нескольких потоков, если конструктор не публикует `this` до завершения и данные действительно неизменяемы. Это не устраняет гонки при обновлении общей ссылки на объект или при составных операциях держателя. Объект можно переиспользовать в кеше. Если поля, участвующие в `equals()` и `hashCode()`, стабильны, такой объект подходит и в качестве ключа `HashMap`. [JLS §17.5](https://docs.oracle.com/javase/specs/jls/se25/html/jls-17.html#jls-17.5).

С Java 16 для носителей данных удобно использовать `record` (см. Q32).

## Q17. Как правильно сравнивать два значения `Enum` и почему?

Константы одного enum-типа сравнивают через `==`: каждая константа представлена одним объектом в рамках её загрузчика класса. Такой код прямо проверяет идентичность и безопасен при `null`: `s == Status.ACTIVE` вернёт `false`, тогда как `s.equals(...)` бросит `NullPointerException`. Сравнение строк из `name()` не нужно и делает контракт более хрупким.

```java
enum Status { ACTIVE, INACTIVE, PENDING }

Status s = Status.ACTIVE;
if (s == Status.ACTIVE) {  }
if (s.equals(Status.ACTIVE)) {  }
```

## Q18. Что такое маркерный интерфейс (`Marker Interface`)?

Маркерный интерфейс — это интерфейс вообще без методов. Он ничего не добавляет к поведению, а служит «ярлыком» на уровне типа: сам факт `implements` помечает класс свойством, которое потом проверяют через `instanceof`. По сути это метаданные, встроенные в систему типов.

Примеры в JDK:
- `Serializable` — разрешает сериализацию через `ObjectOutputStream`
- `Cloneable` — разрешает `Object.clone()`
- `RandomAccess` — сигнал, что `List` поддерживает быстрый доступ по индексу (`ArrayList`, но не `LinkedList`)

```java
public class Config implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    // ...
}
```

В современном `Java` маркерные интерфейсы часто **заменяются аннотациями** (`@Entity`, `@Deprecated`), но `Serializable` и `Cloneable` остаются по историческим причинам. Преимущество маркерного интерфейса перед аннотацией — возможность использовать его как тип в сигнатуре метода: `void process(Serializable obj)`.

## Q19. Что такое `Var-args` (переменное число аргументов) и какие у них ограничения?

`Varargs` (variable arguments) — синтаксис, позволяющий передавать в метод произвольное число аргументов одного типа без ручного создания массива. Объявляется как `Type... name` и должен быть последним параметром. Под капотом компилятор всё равно собирает массив, поэтому внутри метода `name` — это обычный массив `Type[]`.

```java
public int sum(int... numbers) {
    int total = 0;
    for (int n : numbers) {
        total += n;
    }
    return total;
}

sum(1, 2, 3);
sum();
sum(new int[]{1, 2});
```

Ограничения:
1. `Varargs`-параметр должен быть **последним** в списке аргументов
2. Только **один** `varargs`-параметр на метод
3. При перегрузке может возникнуть неоднозначность (`ambiguity`) — компилятор выдаст ошибку

Вызовы возвращают `6`, `0` и `3`. Последний передаёт готовый массив.

## Q20. Что такое блоки инициализации (`instance` и `static`) и в каком порядке они выполняются?

Какие метки напечатает программа в новой JVM?

```java
class InitOrder {
    static {
        System.out.println("A");
    }

    {
        System.out.println("B");
    }

    InitOrder() {
        System.out.println("C");
    }

    public static void main(String[] args) {
        new InitOrder();
        new InitOrder();
    }
}
```

Вывод — `A, B, C, B, C`. Класс инициализируется перед запуском `main`. Загрузка создаёт представление класса в JVM и может произойти раньше. При инициализации класса статические инициализаторы и блоки выполняются в порядке объявления с учётом специальных правил для константных переменных.

При создании объекта инициализаторы полей экземпляра и блоки текущего класса выполняются в порядке объявления после возврата из конструктора суперкласса и перед оставшейся частью конструктора. Java 25 допускает ограниченный пролог до явного вызова конструктора, как в Q5. [JLS §12.4–12.5](https://docs.oracle.com/javase/specs/jls/se25/html/jls-12.html#jls-12.4).

## Q21. Как работает загрузка классов в JVM и какие ClassLoader'ы участвуют?

При загрузке по бинарному имени JVM получает представление типа, обычно из байткода. Загрузка может произойти до первого активного использования класса.

```text
Используется OpenJDK 25 со штатным набором модулей и стандартными загрузчиками.
Приложение запущено из classpath. com.example.Report есть только в его classpath.
Приложение обращается к java.lang.String, java.sql.Driver и com.example.Report.
Какие загрузчики определяют эти классы?
```

| Загрузчик | Примеры в OpenJDK 25 |
|-----------|----------------------|
| Bootstrap | Модули `java.base` и `java.xml` |
| Platform | Модули `java.sql` и `java.xml.crypto` |
| Application (System в стандартном запуске) | Классы из classpath и модули, назначенные этому загрузчику |

Из примера `String` определяет bootstrap, `Driver` определяет platform, а `Report` определяет application. Распределение системных модулей относится к указанной реализации. [Карта модулей OpenJDK 25](https://raw.githubusercontent.com/openjdk/jdk/jdk-25%2B36/make/conf/module-loader-map.conf).

1. **Loading.** JVM создаёт представление класса или интерфейса, доступное коду как объект `Class`.
2. **Linking.** JVM верифицирует байткод, подготавливает статические поля и разрешает символьные ссылки. Верификация и подготовка предшествуют инициализации. Разрешение ссылок может выполняться по мере обращения, в том числе после инициализации.
3. **Initialization.** При первом активном использовании, которое требует инициализации, JVM инициализирует класс. В частности, выполняются его статические инициализаторы с правилами специальной обработки константных переменных.

Сам факт получения объекта `Class` ничего не говорит о завершении инициализации или разрешении всех ссылок. Например, имя можно передать в `Class.forName(name, false, loader)` без запуска инициализации. [JVMS §5](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-5.html).

Подробнее об архитектуре JVM в [вопросах по JVM](../../jvm/jvm-interview.md).

## Q22. Что такое делегирование загрузки классов (`Delegation Model`)?

```text
У загрузчика приложения есть родительский загрузчик.
Оба могут найти байткод com.example.Report.
Приложение запрашивает класс через стандартный ClassLoader.loadClass.
Рассмотрите первый и повторный запросы.
```

Стандартная реализация `ClassLoader.loadClass(name, resolve)` сначала вызывает `findLoadedClass(name)`. Затем обращается к родителю или к bootstrap, если родителя нет. При промахе делегирования вызывается собственный `findClass(name)`. При `resolve=true` найденный класс связывается через `resolveClass`. В примере первый запрос получает класс от родителя, а повторный может вернуть класс, уже известный загрузчику.

Делегирование помогает нескольким загрузчикам использовать одни и те же типы общих API. Идентичность класса определяется парой «бинарное имя и определяющий загрузчик». Два загрузчика, которые самостоятельно определили `com.example.Report`, получают разные типы. Пользовательский загрузчик может реализовать другой порядок. [ClassLoader.loadClass](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ClassLoader.html#loadClass(java.lang.String,boolean)), [JVMS §5.3](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-5.html#jvms-5.3).

## Q23. Можно ли написать собственный `ClassLoader` и где это применяется?

Да. Наследуем `java.lang.ClassLoader` и переопределяем `findClass()` — именно его вызывает стандартный `loadClass()`, когда родители класс не нашли. Внутри читаем байты класса откуда угодно (файл, сеть, зашифрованный архив) и отдаём их в `defineClass()`, который превращает байтовый массив в объект `Class`:

```java
public class HotReloadClassLoader extends ClassLoader {

    private final Path classDir;

    public HotReloadClassLoader(Path classDir, ClassLoader parent) {
        super(parent);
        this.classDir = classDir;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        try {
            Path classFile = classDir.resolve(
                name.replace('.', '/') + ".class");
            byte[] bytes = Files.readAllBytes(classFile);
            return defineClass(name, bytes, 0, bytes.length);
        } catch (IOException e) {
            throw new ClassNotFoundException(name, e);
        }
    }
}
```

Реальные применения кастомных `ClassLoader`:
- **Hot-reload** в dev-режиме (Spring DevTools, JRebel)
- **Изоляция плагинов** (Tomcat загружает каждое веб-приложение отдельным `ClassLoader`)
- **Шифрование/обфускация** байткода
- OSGi-модульность

## Q24. Что такое `Reflection` и зачем он нужен?

`Reflection API` – это способ **исследовать объявления** и работать с существующими членами во время выполнения: узнавать классы, методы, поля и аннотации, создавать объекты, вызывать методы и читать поля, даже не зная типов на этапе компиляции. Точка входа – объект `Class`, а вокруг него работают `Method`, `Field`, `Constructor` из пакета `java.lang.reflect`. Эти операции сохраняют набор полей и методов загруженного класса.

```java
// OpenJDK 25. Код выполняется в именованном модуле app.inspect.
// Этот модуль читает app.model. Его загрузчик видит com.example.User.
// User и его конструктор без параметров объявлены public.
// app.model экспортирует и открывает com.example для app.inspect.
Class<?> clazz = Class.forName("com.example.User");

Object user = clazz.getDeclaredConstructor().newInstance();

Method method = clazz.getDeclaredMethod("secretMethod");
method.setAccessible(true);
Object result = method.invoke(user);

Field field = clazz.getDeclaredField("name");
field.setAccessible(true);
String name = (String) field.get(user);
```

Для этого примера достаточно следующих объявлений в отдельных файлах:

```java
// app.model/module-info.java
module app.model {
    exports com.example to app.inspect;
    opens com.example to app.inspect;
}
```

```java
// app.model/com/example/User.java
package com.example;

public class User {
    public User() {}

    private final String name = "Ada";

    private String secretMethod() {
        return "hello " + name;
    }
}
```

```java
// app.inspect/module-info.java
module app.inspect {
    requires app.model;
}
```

В стандартном запуске из module path оба модуля видны загрузчику приложения. `Class.forName(String)` использует определяющий загрузчик вызывающего класса. Публичный конструктор доступен через `exports` и вызывается без `setAccessible(true)`. Следующие два дескриптора находят закрытые члены. Квалифицированный `opens` позволяет `app.inspect` подавить проверку доступа к этим членам. Результат вызова метода равен `"hello Ada"`, значение поля равно `"Ada"`. [Class.forName](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Class.html#forName(java.lang.String)), [AccessibleObject](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/AccessibleObject.html#setAccessible(boolean)).

**Где используется:**
- **Spring/Hibernate** — DI, создание бинов, маппинг полей
- **JUnit** — поиск методов с `@Test`
- **Jackson/Gson** — сериализация/десериализация JSON
- **IDE** — автодополнение, рефакторинг

## Q25. Как получить информацию о классе через `Reflection`?

Три способа получить объект `Class<?>`:

```java
Class<?> c1 = Class.forName("java.util.ArrayList");

Class<?> c2 = ArrayList.class;

Class<?> c3 = new ArrayList<>().getClass();
```

Инспекция класса:

```java
Class<?> clazz = MyService.class;

// Все public-методы (включая унаследованные)
Method[] publicMethods = clazz.getMethods();

// Все методы (включая private, но без унаследованных)
Method[] allMethods = clazz.getDeclaredMethods();

// Поля, конструкторы, аннотации
Field[] fields = clazz.getDeclaredFields();
Constructor<?>[] constructors = clazz.getDeclaredConstructors();
Annotation[] annotations = clazz.getAnnotations();

// Иерархия
Class<?> superClass = clazz.getSuperclass();
Class<?>[] interfaces = clazz.getInterfaces();
```

Подробнее об аннотациях — в [вопросах по аннотациям](java-annotations-interview.md).

## Q26. Какие недостатки и ограничения у `Reflection`?

| Недостаток | Описание |
|-----------|----------|
| **Производительность** | Динамический поиск членов и проверки доступа могут стоить времени; реальную разницу измеряют на конкретном пути вызова |
| **Безопасность типов** | Ошибки поиска по имени, аргументов и части приведений проявляются при выполнении |
| **Инкапсуляция** | Поиск дескриптора через `getDeclaredMethod` ещё не даёт права вызвать закрытый метод |
| **Модульная система** | Для обычного доступа к публичному члену публичного типа пакет должен экспортироваться клиенту. Подавление доступа к закрытому члену из другого модуля требует открытия пакета клиенту, например через `opens … to …` или `--add-opens` |
| **Хрупкость** | Переименование члена ломает поиск по старому имени без ошибки компиляции |

Если в модуле из Q24 сохранить `exports` и убрать `opens`, публичный конструктор по-прежнему вызовется, а `setAccessible(true)` на закрытом методе завершится `InaccessibleObjectException`. Если в имени метода опечатка, `getDeclaredMethod` завершится `NoSuchMethodException` ещё на этапе поиска.

В JDK 18 реализацию core reflection перевели на method handles. Производительность конкретного пути проверяют измерением отдельно поиска дескриптора и повторных вызовов. Переход на `MethodHandle` или `VarHandle` сам по себе ничего не гарантирует. Если типы известны заранее, прямой вызов или генерация кода на этапе компиляции дают возможность проверить больше ошибок до запуска. [AccessibleObject](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/AccessibleObject.html#setAccessible(boolean)), [JEP 416](https://openjdk.org/jeps/416).

## Q27. Что такое `package` и `import` в `Java`?

`package` задаёт пространство имён для типов. В обычном проекте имя пакета отражают в структуре каталогов, но это соглашение организации исходников, а не смысл инструкции `package`. Два типа `User` могут сосуществовать в разных пакетах; полное имя включает пакет — `com.example.service.UserService`.

`import` — способ обращаться к классу из другого пакета по короткому имени, не выписывая полное каждый раз:
- `import java.util.List;` — конкретный класс
- `import java.util.*;` — все классы пакета (не рекомендуется — затрудняет чтение)
- `import static java.lang.Math.PI;` — статический импорт

Без `package` класс попадает в **безымянный пакет** (default package) — подходит только для обучения, в production недопустимо.

## Q28. Что такое автоупаковка и распаковка (`autoboxing`/`unboxing`) и какие у них ловушки?

`Autoboxing` — автоматическое преобразование примитива в обёртку (`int` → `Integer`), `unboxing` — обратное (`Integer` → `int`). Компилятор подставляет преобразования сам, например при `list.add(10)` или `int x = boxed`. Упаковка может использовать кешированный объект или создать новый; распаковка `null` вызывает `NullPointerException`.

```java
Integer boxed = 42;
int unboxed = boxed;

List<Integer> list = new ArrayList<>();
list.add(10);
int value = list.get(0);
```

**Ловушки:**

```java
// 1. Integer.valueOf гарантированно кеширует -128..127; вне диапазона кеш возможен
Integer a = 127;
Integer b = 127;
System.out.println(a == b);  // true — из кэша (Integer.valueOf())

Integer c = 128;
Integer d = 128;
System.out.println(c == d);  // на идентичность вне гарантированного диапазона полагаться нельзя

// 2. NPE при unboxing null
Integer nullable = null;
int x = nullable;            // NullPointerException!

// 3. Лишняя упаковка в горячем цикле
Long sum = 0L;
for (long i = 0; i < 1_000_000; i++) {
    sum += i;  // повторная упаковка и возможные выделения объектов
}
```

Подробнее о типах — в [вопросах по типам данных](java-types-interview.md).

## Q29. Что такое `String Pool` и как он работает?

Пул строк хранит канонические экземпляры `String` по содержимому. Строковые литералы и значения строковых константных выражений интернируются. В пул также попадают строки, переданные в `intern()`, если равной строки там ещё нет. В HotSpot начиная с JDK 7 интернированные строки размещаются в обычной куче. В более ранних версиях HotSpot их хранили в PermGen. [String.intern](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html#intern()), [JDK-6962931](https://bugs.openjdk.org/browse/JDK-6962931).

```java
String s1 = "hello";
String s2 = "hello";
String s3 = new String("hello");

System.out.println(s1 == s2);
System.out.println(s1 == s3);

String s4 = s3.intern();
System.out.println(s1 == s4);
```

Переиспользование канонического экземпляра может уменьшать число одинаковых объектов. Содержимое строк общего вида сравнивают через `equals()`. Подробнее в [вопросах по String](java-string-interview.md).

В примере сравнения дают `true`, `false` и `true`. Вызов `intern()` возвращает каноническую строку.

## Q30. Что такое `null` и какие есть стратегии избежать `NullPointerException`?

`null` означает отсутствие объекта по ссылке. Попытка вызвать через неё метод экземпляра, прочитать поле экземпляра или распаковать обёртку вызывает `NullPointerException`. Сравнение с `null` и доступ к статическому члену через переменную со значением `null` сами по себе исключения не вызывают. Пример статического вызова есть в Q7.

Для обязательных зависимостей и аргументов полезна явная проверка на границе. Когда отсутствие значения входит в контракт метода, вызывающий код должен видеть это в API.

```java
public UserService(UserRepository repo) {
    this.repo = Objects.requireNonNull(repo, "repo must not be null");
}

public Optional<User> findById(Long id) {
    return Optional.ofNullable(repo.find(id));
}

public int length(String input) {
    return Objects.requireNonNull(input, "input must not be null").length();
}
```

Для поиска без результата подходит `Optional`, для запроса списка без элементов обычно достаточно пустой коллекции. Проверка обязательного аргумента через `Objects.requireNonNull` даёт ошибку рядом с нарушенным контрактом и может назвать аргумент в сообщении.

## Q31. Что такое `Optional` и когда его использовать?

`Optional<T>` – это контейнер-обёртка, в которой либо лежит значение, либо она пуста. Появился в `Java 8`, чтобы метод честно сообщал в своей сигнатуре: «результата может не быть». Это явная и типобезопасная альтернатива возврату `null`, о котором вызывающий легко забывает. Главная польза не в самом хранении, а в цепочечном API (`map`, `filter`, `orElse`), который позволяет явно обработать «пустой» случай.

```java
// Создание
Optional<String> present = Optional.of("value");
Optional<String> empty = Optional.empty();
Optional<String> nullable = Optional.ofNullable(maybeNull);

// Использование (функциональный стиль)
String result = findUser(id)
    .map(User::getName)
    .filter(name -> name.length() > 3)
    .orElse("Anonymous");

// ifPresent — без получения значения
findUser(id).ifPresent(user -> sendEmail(user));

// orElseThrow — бросить исключение
User user = findUser(id)
    .orElseThrow(() -> new UserNotFoundException(id));
```

**Когда использовать:**
- Возвращаемое значение метода, где «нет результата» — **нормальный** случай (отсутствие БД записи, поиск без результата)

Для поля или параметра выбирают контракт по смыслу API. Для необязательного параметра иногда проще перегрузка. Для списка «ничего не найдено» обычно выражается пустой коллекцией, если отсутствие всей коллекции не несёт отдельного смысла. `java.util.Optional` не реализует `Serializable`, а поддержка в JSON зависит от маппера.

`get()` у пустого `Optional` бросает `NoSuchElementException`. Если отсутствие нужно обработать, используют `orElse`, `orElseGet` или `orElseThrow` в зависимости от нужного результата. Аргумент `orElse` вычисляется заранее. `orElseGet` вызывает поставщик только при пустом значении. [Optional](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html#get()).

Подробнее об `Optional` и `Stream API` — в [вопросах по Java 8](java-8-interview.md).

## Q32. Что такое Records (Java 16; preview с Java 14) и для чего они нужны?

`Record` (окончательно доступен с Java 16 после preview в Java 14–15) — компактный синтаксис для носителей данных. Компилятор генерирует `private final`-поля, канонический конструктор, аксессоры с именами компонентов, `equals()`, `hashCode()` и `toString()`. Для компонента `x` аксессор называется `x()`, а не JavaBean `getX()`. Ссылки на мутабельные компоненты остаются мутабельными: record не гарантирует глубокую неизменяемость.

```java
public record Point(int x, int y) { }

Point p = new Point(3, 4);
int x = p.x();
System.out.println(p);

Point p2 = new Point(3, 4);
System.out.println(p.equals(p2));
```

**Ограничения `Record`** (вытекают из его сути — нести данные неизменяемо):
- Нельзя наследовать: запись неявно `final` и уже расширяет `java.lang.Record`, поэтому `extends` недоступен.
- Нельзя добавлять дополнительные instance-поля — состояние полностью описывается списком компонентов.
- Все поля компонентов `final`; если компонент хранит ссылку на изменяемый объект, тот объект остаётся изменяемым.
- Зато можно: статические поля и методы, дополнительные методы экземпляра и реализацию интерфейсов.

**Сценарий применения:** `DTO`, ключи `Map`, value-объекты, ответы `API` — когда данные удобно описать фиксированным набором компонентов. Если компоненты изменяемы, продумайте защитные копии.

`p.x()` возвращает `3`, а сравнение двух экземпляров с одинаковыми компонентами даёт `true`.

## Q33. Что такое compact constructors (компактные конструкторы) в `Records`?

Компактный конструктор представляет собой канонический конструктор записи без явного списка параметров. Параметры соответствуют компонентам записи. В теле удобно валидировать и нормализовать входные значения.

В примере технический идентификатор после нормализации состоит из 3–16 символов ASCII, начинается с латинской буквы и дальше допускает буквы, цифры, `_` и `-`.

```java
import java.util.Locale;
import java.util.Objects;

public record Login(String value) {
    public Login {
        value = Objects.requireNonNull(value, "value").strip();
        if (!value.matches("[A-Za-z][A-Za-z0-9_-]{2,15}")) {
            throw new IllegalArgumentException("Invalid login: " + value);
        }
        value = value.toLowerCase(Locale.ROOT);
    }
}

// В клиентском коде:
Login login = new Login("  TEAM_User  ");
System.out.println(login.value());
```

При нормальном завершении тела компилятор присваивает полям компонентов итоговые значения одноимённых параметров. Пример печатает `team_user`. Явное `this.value = ...` в компактном конструкторе запрещено. [JLS §8.10.4.2](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.10.4.2).

## Q34. Что такое `Sealed` classes (`Java 17`) и зачем они нужны?

`sealed` ограничивает набор прямых подтипов. В примере их задаёт `permits`. Прямой подкласс либо закрывает ветвь через `final`, либо ограничивает её через `sealed`, либо открывает дальнейшее наследование через `non-sealed`. Записи уже неявно `final`. [JLS §8.1.1.2](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.1.1.2).

```java
public sealed interface Shape
    permits Circle, Rectangle, Triangle {
    double area();
}

public record Circle(double radius) implements Shape {
    public double area() { return Math.PI * radius * radius; }
}

public record Rectangle(double width, double height) implements Shape {
    public double area() { return width * height; }
}

public final class Triangle implements Shape {
    private final double base, height;
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    public double area() { return 0.5 * base * height; }
}
```

**Зачем нужны:**
- **Исчерпывающий `switch`** – компилятор знает разрешённые прямые ветви и проверяет их покрытие (с Java 21). Когда покрытие полное по правилам языка, можно опустить `default`.
- **Контроль прямых ветвей.** Внешний тип может расширить открытую ветвь через `non-sealed`-подтип. Если в примере объявить прямой подтип `Triangle` как `non-sealed` вместо `final`, негардированная ветка `case Triangle t` всё равно покроет и `Triangle`, и его потомков.
- **Идеальная пара с `Records` и `Pattern Matching`** — вместе они дают в Java аналог алгебраических типов из функциональных языков.

```java
// Java 21: exhaustive switch — все варианты покрыты
double area = switch (shape) {
    case Circle c    -> c.area();
    case Rectangle r -> r.area();
    case Triangle t  -> t.area();
    // нет default — компилятор знает, что все варианты обработаны
};
```

## Q35. Что такое `Pattern Matching` for `instanceof` (`Java 16`)?

> [!quiz-input]
>
> ~~~java
> // Java 16+. obj объявлен с типом Object.
> // Подставьте && или || вместо /* оператор */.
> // Какая подстановка разрешает обратиться к s в правом операнде?
> if (obj instanceof String s /* оператор */ s.length() > 5) {
>     System.out.println("long string");
> }
> ~~~

Паттерн-матчинг для `instanceof` объединяет проверку типа и приведение в одну конструкцию: если проверка прошла, переменная-биндинг сразу получает нужный тип, и явный cast не нужен. Это убирает классический шаблон «проверил `instanceof` → вручную скастовал → присвоил» и заодно исключает ошибку рассинхрона между проверяемым и приводимым типом.

```java
if (obj instanceof String) {
    String s = (String) obj;
    System.out.println(s.length());
}

if (obj instanceof String s) {
    System.out.println(s.length());
}

if (obj instanceof String s && s.length() > 5) {
    process(s);
}
```

Переменная-биндинг `s` видна только там, где компилятор уверен, что `instanceof` вернул `true`. Это называется **flow-scoping**: область видимости определяется не фигурными скобками, а потоком управления — компилятор анализирует, при каких условиях проверка гарантированно прошла.

```java
// Работает даже в отрицании
if (!(obj instanceof String s)) {
    return; // s НЕ доступна здесь
}
// s доступна здесь — мы знаем, что obj — String
process(s);
```

## Q36. Что такое `switch expression` (`Java 14+`)?

`Switch expression` — это `switch`, который вычисляет значение. Стрелочные ветки `->` не проваливаются в следующие ветки. Допустимы и ветки с двоеточием; для значения в блочной ветке используют `yield`, а при написании двоеточных веток учитывают возможность `fall-through`.

```java
String label = switch (day) {
    case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "Рабочий день";
    case SATURDAY, SUNDAY -> "Выходной";
};

int numericGrade = switch (grade) {
    case "A" -> 5;
    case "B" -> 4;
    case "C" -> 3;
    default -> {
        log.warn("Unknown grade: {}", grade);
        yield 0;
    }
};
```

**Преимущества перед классическим `switch`:**
- Стрелочная форма исключает `fall-through`. В группах с двоеточием переход к следующей группе возможен.
- Компилятор проверяет **исчерпываемость** по правилам типа селектора. При нормальном завершении выражение даёт значение. Ветка с `throw` может завершиться исключением.
- Несколько меток в одном `case` через запятую.

`switch expression` стандартизован в Java 14. Метка `case null` появилась в стандартном синтаксисе Java 21. В показанных выражениях такой ветки нет, поэтому `null` в селекторе приводит к `NullPointerException`. В блочной ветке `yield 0` задаёт значение выражения. [JLS Java 14 §15.28](https://docs.oracle.com/javase/specs/jls/se14/html/jls-15.html#jls-15.28), [JLS Java 21 §14.11](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11).

## Q37. Что такое `Text Blocks` (`Java 15`)?

`Text Blocks` — многострочные строковые литералы, ограниченные тройными кавычками `"""`. Внутри не нужно экранировать кавычки и склеивать строки через `\n` и `+` — текст пишется как есть. Это резко повышает читаемость встроенных SQL, JSON, HTML и XML.

```java
// До Java 15
String json = "{\n" +
    "    \"name\": \"Иван\",\n" +
    "    \"age\": 30\n" +
    "}";

```

Тот же JSON в примере для Java 15 и новее. Строки различаются последним символом: второй вариант заканчивается LF, потому что закрывающий разделитель стоит на отдельной строке после `}`.

```java
String json = """
        {
            "name": "Иван",
            "age": 30
        }
        """;

// SQL-запрос
String sql = """
        SELECT u.name, u.email
        FROM users u
        WHERE u.active = true
          AND u.role = 'ADMIN'
        ORDER BY u.name
        """;
```

**Особенности:**
- Сначала нормализуются окончания строк до LF, затем убираются служебные отступы и пробелы в конце строк. Общий отступ зависит от содержательных строк и позиции закрывающего разделителя, когда он стоит на отдельной строке. Escape-последовательности обрабатываются после удаления служебных пробелов.
- Поддерживает спецпоследовательности `\s` (сохранить концевой пробел) и `\` в конце строки (продолжение без переноса).
После открывающих тройных кавычек и допустимых пробельных символов нужен перевод строки. [JLS §3.10.6](https://docs.oracle.com/javase/specs/jls/se25/html/jls-3.html#jls-3.10.6).

```java
String greeting = """
        Hello, %s
        """.formatted(name);
```

## Q38. Что такое `Pattern Matching` for `switch` (`Java 21`)?

В `Java 21` паттерн-матчинг для `switch` стал стабильной фичей. Теперь `switch` умеет ветвиться **по типу объекта**, а не только по константам: каждая ветка `case Type t` одновременно проверяет тип и связывает переменную. Дополнительно через `when` можно навесить условие (guarded pattern), а `null` обработать отдельной веткой. Это превращает громоздкие цепочки `if (x instanceof ...)` в компактный и проверяемый компилятором `switch`:

```java
String describe(Object obj) {
    return switch (obj) {
        case Integer i when i > 0  -> "положительное число: " + i;
        case Integer i             -> "число: " + i;
        case String s when s.isEmpty() -> "пустая строка";
        case String s              -> "строка: " + s;
        case null                  -> "null";
        default                    -> "неизвестный тип";
    };
}

sealed interface Result permits Success, Failure {}
record Success(String data) implements Result {}
record Failure(String error) implements Result {}

String handle(Result result) {
    return switch (result) {
        case Success s -> "OK: " + s.data();
        case Failure f -> "Error: " + f.error();
    };
}
```

**Ключевые возможности:**
- `when`-guards — дополнительное условие к ветке (ранее в preview писалось через `&&`); порядок веток важен, более узкие условия идут раньше.
- Матчинг `null` отдельной веткой `case null` вместо неизбежного NPE.
- Исчерпывающий анализ с `sealed`-типами – компилятор проверяет покрытие ветвей, включая открытые подтипы, как в Q34. Для полностью покрытого выражения `default` можно опустить.
- Деконструкция `Record` — сразу разобрать на компоненты: `case Point(int x, int y)` (окончательно доступна в Java 21).

## Q39. Что такое SequencedCollection (Java 21) и что возвращает reversed()?

`SequencedCollection` и родственные интерфейсы решают давнюю проблему: у коллекций с понятным порядком элементов не было единого API для работы с «началом» и «концом». У `List`, включая `ArrayList` и `LinkedList`, первый элемент обычно брали через `get(0)`, у `Deque` — через `getFirst()`, а у `LinkedHashSet` доступа к концу не было вовсе. `Java 21` добавила в иерархию `Collections Framework` три унифицирующих интерфейса (см. [Java Collections](java-collections-interview.md)):

```java
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
List<String> reverse = list.reversed();
reverse.addFirst("d");
System.out.println(list);
System.out.println(reverse);
```

Вывод — `[a, b, c, d]` и `[d, c, b, a]`. В обратном представлении `ArrayList` добавление в начало соответствует добавлению в конец исходного списка.

```
SequencedCollection → List, Deque, LinkedHashSet
SequencedSet        → SortedSet, LinkedHashSet
SequencedMap        → SortedMap, LinkedHashMap
```

Новые методы для работы с первым/последним элементом:

```java
List<String> list = new ArrayList<>(List.of("a", "b", "c"));

// Доступ к первому и последнему
list.getFirst();   // "a" (бросает NoSuchElementException для пустого)
list.getLast();    // "c"

// Добавление
list.addFirst("z"); // ["z", "a", "b", "c"]
list.addLast("d");  // ["z", "a", "b", "c", "d"]

// Удаление
list.removeFirst(); // "z"
list.removeLast();  // "d"

// Обратный порядок (не копия — view!)
SequencedCollection<String> reversed = list.reversed();

// LinkedHashSet теперь поддерживает те же операции
LinkedHashSet<String> set = new LinkedHashSet<>(List.of("x", "y", "z"));
set.getFirst(); // элемент с наименьшим порядком вставки
```

Ключевые моменты:
- Методы `getFirst()`/`getLast()` унифицируют доступ — раньше нужны были `list.get(0)` и `list.get(list.size()-1)`
- `reversed()` возвращает представление в обратном порядке, а не независимую копию; видимость изменений исходной коллекции зависит от реализации
- `SequencedMap` добавляет `firstEntry()`, `lastEntry()`, `pollFirstEntry()`, `pollLastEntry()`, `reversed()`

---

## See also

- [ООП в Java](java-oop-interview.md) — наследование, полиморфизм, инкапсуляция, абстракция
- [Java 8](java-8-interview.md) — лямбды, `Stream API`, `Optional`, функциональные интерфейсы
- [Java Collections](java-collections-interview.md) — `List`, `Set`, `Map`, `HashMap` internals
- [Java Concurrency](java-concurrency-interview.md) — многопоточность, `synchronized`, `volatile`
- [JVM](../../jvm/jvm-interview.md) — устройство JVM, `GC`, память, `JIT`-компиляция
- [Generics](java-generics-interview.md) — дженерики, `type erasure`, `wildcards`
- [Java Exceptions](java-exceptions-interview.md) — обработка исключений, `checked` vs `unchecked`
- [Java String](java-string-interview.md) — строки, `String Pool`, иммутабельность строк
- [Система типов Java](java-types-interview.md) — примитивы, обёртки, `autoboxing`
- [Java Annotations](java-annotations-interview.md) — аннотации, `Retention`, `Target`, `APT`
- [Java 17-21](java-17-21-interview.md) — современные возможности: `sealed`, `records`, `pattern matching`
- [Java Serialization](java-serialization-interview.md) — `Serializable`, `Externalizable`, `transient`
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — паттерны проектирования, применяемые в Java
- [Профилирование приложений](../../performance/application-profiling-interview.md) — поиск узких мест, `heap dump`, `JFR`

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
- [Java Reflection](java-reflection-interview.md) — Class, Method, Field, Constructor, InvocationHandler, динамические прокси,…
