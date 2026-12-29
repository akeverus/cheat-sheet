---
title: "Вопросы на собеседовании: Java 8"
description: "Комплексное руководство по вопросам собеседования на тему Java 8: лямбды, функциональные интерфейсы, Stream API, Optional, default-методы, Date API, CompletableFuture."
tags:
  - interview
  - programming-languages
  - java-8-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java 8"
  - "Java 8 interview"
  - "Java 8 собеседование"
prerequisites: []
next: []
updated: "2026-05-20"
---
# Вопросы на собеседовании: `Java 8`

Комплексное руководство по вопросам собеседования на тему `Java 8` для `Senior Java Developer`. Включает детальные объяснения концепций, практические примеры кода, диаграммы и best practices.

**`Java 8`** — одна из самых значимых версий платформы, которая принесла функциональное программирование в мир `Java`. Основные нововведения: лямбда-выражения, `Stream API`, `Optional`, default-методы в интерфейсах, новый `Date/Time API` и `CompletableFuture`. Эти темы — обязательная часть любого Java-собеседования.

## Полезные ссылки

### Официальная документация

- [Java 8 Documentation](https://docs.oracle.com/javase/8/docs/) — официальная документация Oracle
- [Lambda Expressions Tutorial](https://docs.oracle.com/javase/tutorial/java/javaOO/lambdaexpressions.html) — туториал по лямбдам
- [Stream API JavaDoc](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/Stream.html) — API-документация Stream
- [java.time Package](https://docs.oracle.com/javase/8/docs/api/java/time/package-summary.html) — новый Date/Time API

- [Java SE 8 Stream](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html)
- [JLS 8. Интерфейсы](https://docs.oracle.com/javase/specs/jls/se8/html/jls-9.html)
- [JLS 8. Порядок вычисления, ссылки на методы и лямбды](https://docs.oracle.com/javase/specs/jls/se8/html/jls-15.html)
- [JLS 8. Effectively final](https://docs.oracle.com/javase/specs/jls/se8/html/jls-4.html#jls-4.12.4)
- [Javadoc 8. Optional](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html)
- [Javadoc 8. CompletableFuture](https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/CompletableFuture.html)
- [Javadoc 8. Collector](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Collector.html) и [Collectors](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Collectors.html)
- [Javadoc 8. ZonedDateTime](https://docs.oracle.com/javase/8/docs/api/java/time/ZonedDateTime.html) и [Period](https://docs.oracle.com/javase/8/docs/api/java/time/Period.html)
- [Изменения языка по выпускам](https://docs.oracle.com/en/java/javase/21/language/java-language-changes-release.html)
- [JEP 372. Удаление Nashorn в Java 15](https://openjdk.org/jeps/372)
- [JEP 431. Sequenced Collections](https://openjdk.org/jeps/431) и [JEP 444. Virtual Threads](https://openjdk.org/jeps/444)

### Baeldung

- [Java 8 Interview Questions — Baeldung](https://www.baeldung.com/java-8-interview-questions) — подборка вопросов с ответами
- [New Features in Java 8 — Baeldung](https://www.baeldung.com/java-8-new-features) — обзор всех нововведений
- [Guide To Java Optional — Baeldung](https://www.baeldung.com/java-optional) — полное руководство по Optional
- [Functional Interfaces in Java — Baeldung](https://www.baeldung.com/java-8-functional-interfaces) — Predicate, Function, Consumer, Supplier и другие

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Обзор Java 8**
- [Q1. (!) Какие ключевые нововведения появились в `Java 8`?](#q1--какие-ключевые-нововведения-появились-в-java-8)
- [Q2. Какие важные изменения появились в `Java 9–21`?](#q2-какие-важные-изменения-появились-в-java-921)

**Функциональные интерфейсы и лямбды**
- [Q3. (!) Что такое функциональный интерфейс?](#q3--что-такое-функциональный-интерфейс)
- [Q4. (!) Какие стандартные функциональные интерфейсы есть в `java.util.function`?](#q4--какие-стандартные-функциональные-интерфейсы-есть-в-javautilfunction)
- [Q5. (!) Что такое лямбда-выражение и какой у него синтаксис?](#q5--что-такое-лямбда-выражение-и-какой-у-него-синтаксис)
- [Q6. Что такое аннотация `@FunctionalInterface`?](#q6-что-такое-аннотация-functionalinterface)
- [Q7. Что такое `effectively final` и зачем это ограничение в лямбдах?](#q7-что-такое-effectively-final-и-зачем-это-ограничение-в-лямбдах)
- [Q8. (!) Какие существуют типы ссылок на методы (`Method Reference`)?](#q8--какие-существуют-типы-ссылок-на-методы-method-reference)
- [Q9. Будет ли компилироваться интерфейс с `default`-методом и одним абстрактным?](#q9-будет-ли-компилироваться-интерфейс-с-default-методом-и-одним-абстрактным)
- [Q10. Чем лямбда-выражение отличается от анонимного класса?](#q10-чем-лямбда-выражение-отличается-от-анонимного-класса)

**Optional**
- [Q11. (!) Что такое `Optional` и зачем он нужен?](#q11--что-такое-optional-и-зачем-он-нужен)
- [Q12. В чём разница между `orElse` и `orElseGet`?](#q12-в-чём-разница-между-orelse-и-orelseget)
- [Q13. Что такое `Optional.flatMap` и когда использовать?](#q13-что-такое-optionalflatmap-и-когда-использовать)
- [Q14. Какие антипаттерны использования `Optional` вы знаете?](#q14-какие-антипаттерны-использования-optional-вы-знаете)

**Default-методы в интерфейсах**
- [Q15. Что такое `default`-метод в интерфейсе и зачем он нужен?](#q15-что-такое-default-метод-в-интерфейсе-и-зачем-он-нужен)
- [Q16. (!) Как разрешаются конфликты при наследовании нескольких `default`-методов?](#q16--как-разрешаются-конфликты-при-наследовании-нескольких-default-методов)
- [Q17. Можно ли объявить `static`-метод в интерфейсе?](#q17-можно-ли-объявить-static-метод-в-интерфейсе)

**Stream API**
- [Q18. (!) Что такое `Stream` и чем он отличается от коллекции?](#q18--что-такое-stream-и-чем-он-отличается-от-коллекции)
- [Q19. (!) В чём разница между промежуточными и терминальными операциями?](#q19--в-чём-разница-между-промежуточными-и-терминальными-операциями)
- [Q20. Что такое `Stream Pipeline`?](#q20-что-такое-stream-pipeline)
- [Q21. (!) В чём разница между `map()` и `flatMap()`?](#q21--в-чём-разница-между-map-и-flatmap)
- [Q22. Что такое `reduce()` и как его использовать?](#q22-что-такое-reduce-и-как-его-использовать)
- [Q23. В чём разница между `findFirst()` и `findAny()`?](#q23-в-чём-разница-между-findfirst-и-findany)
- [Q24. (!) Какие основные `Collectors` вы знаете?](#q24--какие-основные-collectors-вы-знаете)
- [Q25. Что такое `Stream.peek()` и когда его использовать?](#q25-что-такое-streampeek-и-когда-его-использовать)
- [Q26. Как группировать элементы с помощью `Collectors.groupingBy`?](#q26-как-группировать-элементы-с-помощью-collectorsgroupingby)
- [Q27. Что такое примитивные стримы `IntStream`, `LongStream`, `DoubleStream`?](#q27-что-такое-примитивные-стримы-intstream-longstream-doublestream)
- [Q28. (!) Что такое parallel `stream` и когда его применять?](#q28--что-такое-parallel-stream-и-когда-его-применять)
- [Q29. Можно ли повторно использовать `Stream`?](#q29-можно-ли-повторно-использовать-stream)
- [Q30. Как создать `Stream` из различных источников?](#q30-как-создать-stream-из-различных-источников)

**Date/Time API**
- [Q31. (!) Какие ключевые классы входят в новый `Date/Time API`?](#q31--какие-ключевые-классы-входят-в-новый-datetime-api)
- [Q32. В чём разница между `LocalDateTime` и `ZonedDateTime`?](#q32-в-чём-разница-между-localdatetime-и-zoneddatetime)
- [Q33. Чем `Duration` отличается от `Period`?](#q33-чем-duration-отличается-от-period)

**CompletableFuture и асинхронность**
- [Q34. (!) Что такое `CompletableFuture` и чем он лучше `Future`?](#q34--что-такое-completablefuture-и-чем-он-лучше-future)
- [Q35. Как комбинировать несколько `CompletableFuture`?](#q35-как-комбинировать-несколько-completablefuture)
- [Q36. Как обрабатывать исключения в `CompletableFuture`?](#q36-как-обрабатывать-исключения-в-completablefuture)

**Обработка исключений и практические паттерны**
- [Q37. Как обработать `checked`-исключения в лямбдах и `Stream`?](#q37-как-обработать-checked-исключения-в-лямбдах-и-stream)
- [Q38. Какие типичные ошибки допускают при работе со `Stream API`?](#q38-какие-типичные-ошибки-допускают-при-работе-со-stream-api)

**Продвинутые темы Java 8**
- [Q39. (!) Как написать собственный `Collector`?](#q39--как-написать-собственный-collector)
- [Q40. Какие типы `Method Reference` существуют и чем отличаются?](#q40-какие-типы-method-reference-существуют-и-чем-отличаются)
- [Q41. Как правильно использовать `Optional` и каких антипаттернов избегать?](#q41-как-правильно-использовать-optional-и-каких-антипаттернов-избегать)
- [Q42. Когда выполняются операции Stream и как работает досрочная остановка?](#q42-когда-выполняются-операции-stream-и-как-работает-досрочная-остановка)

---

## Q1. (!) Какие ключевые нововведения появились в `Java 8`?

```text
Проект переходит с Java 7 на Java 8 без сторонних библиотек.
Разработчику нужны компактная передача поведения, обработка коллекций,
явное отсутствие результата, операции с датами и композиция фоновых задач.
Какие возможности даёт именно целевая версия платформы?
```

```mermaid
flowchart LR
    OLD["База Java 7"] --> TARGET["Цель Java 8"]
    TASK["Обработка данных, даты, фоновые задачи"] --> TARGET
```

`Java 8` (март 2014) — переломная версия: она принесла в язык элементы функционального программирования и изменила сам стиль кода на Java. Ключевые нововведения:

| Фича | Описание |
|-------|----------|
| **Лямбда-выражения** | Компактный синтаксис анонимных функций |
| **Функциональные интерфейсы** | Целевые типы лямбд и ссылок на методы (`SAM`), см. Q3 |
| **Method References** | Ссылки на методы (`Class::method`) |
| **`Stream API`** | Конвейеры обработки данных из коллекций и других источников |
| **`Optional`** | Контейнер с ненулевым значением или без значения |
| **Default-методы** | Методы с реализацией в интерфейсах |
| **`Date/Time API`** | Новый пакет `java.time` (замена `Date`/`Calendar`) |
| **`CompletableFuture`** | Асинхронное программирование с цепочками |
| **`Nashorn`** | JavaScript-движок (удалён в Java 15) |

```mermaid
graph LR
    J8[Java 8] --> LAMBDA[Lambda & FI]
    J8 --> STREAM[Stream API]
    J8 --> OPT[Optional]
    J8 --> DEF[Default Methods]
    J8 --> DATE[Date/Time API]
    J8 --> CF[CompletableFuture]
    LAMBDA --> STREAM
    LAMBDA --> CF
    STREAM --> OPT
```

На собеседовании важно не просто перечислить фичи, а показать, как они связаны: лямбды — основа для `Stream API` и `CompletableFuture`; `Optional` — естественный результат терминальных операций стримов.

## Q2. Какие важные изменения появились в `Java 9–21`?

```text
Команда выбирает минимальную версию JDK без preview-флагов.
Нужны фабрики List.of / Map.of, вывод типа через var, стандартный HttpClient,
record, Stream.toList(), sealed-иерархии и виртуальные потоки.
Какие из этих возможностей доступны на Java 8, 9, 10, 11, 16, 17 и 21?
```

Краткий обзор эволюции после `Java 8`:

| Версия | Ключевые фичи |
|--------|---------------|
| **Java 9** | `List.of()`, `Set.of()`, `Map.of()`, `Optional.or()`/`stream()`/`ifPresentOrElse()`, `Stream.takeWhile()`/`dropWhile()`, `CompletableFuture.orTimeout()`, модули (JPMS) |
| **Java 10** | `var` для локальных переменных, `List.copyOf()`, `Collectors.toUnmodifiableList()`, `Optional.orElseThrow()` без аргументов |
| **Java 11** | `String.isBlank()`/`strip()`/`lines()`, `Optional.isEmpty()`, `String.repeat(int)`, стандартный `HttpClient` |
| **Java 14** | `switch`-выражения, `instanceof` pattern matching (preview) |
| **Java 16** | `record`, `Stream.toList()` и `Stream.mapMulti()`, pattern matching for `instanceof` |
| **Java 17** | `sealed` классы |
| **Java 21** | Виртуальные потоки, `SequencedCollection`, record patterns и pattern matching для `switch` в стабильном статусе |

```java
// Java 9: фабрики немодифицируемых коллекций
List<String> list = List.of("a", "b", "c");

// Java 10: var
var names = List.of("Alice", "Bob");

// Java 16: Stream.toList() возвращает немодифицируемый список
List<String> filtered = names.stream()
    .filter(n -> n.startsWith("A"))
    .toList();
```

На собеседовании достаточно знать основные фичи каждой LTS-версии (8, 11, 17, 21) и уметь объяснить практическую пользу.

В Java 8 для собранного списка используют `collect(Collectors.toList())`. Его контракт не гарантирует конкретный класс или модифицируемость. В Java 16+ `Stream.toList()` гарантирует немодифицируемый результат и сохраняет encounter order, если он задан. `List.of()` из Java 9 отклоняет `null`, а `Stream.toList()` допускает его. В Q9 и остальных примерах Java 8 используется синтаксис, доступный на этой версии.

## Q3. (!) Что такое функциональный интерфейс?

```java
// Java 8. Подходит ли Converter как целевой тип ссылки на метод?
interface Converter<F, T> {
    T convert(F value);
    boolean equals(Object other);
    default boolean acceptsNull() { return false; }
}
Converter<String, Integer> parse = Integer::valueOf;
```

```mermaid
flowchart LR
    INPUT["Строка 123"] --> TARGET["Converter&lt;String, Integer&gt;"]
    REF["Integer::valueOf"] -.-> TARGET
    TARGET --> OUT["Результат типа Integer"]
```

**Функциональный интерфейс** задаёт один абстрактный контракт (`SAM`). По JLS 8 §9.8 при его определении исключают методы, соответствующие публичным методам экземпляра `Object`, поэтому `equals(Object)` во вводной не мешает. Несколько унаследованных деклараций могут задавать один контракт, если выполняются требования к сигнатурам и возвращаемым типам. `default` и `static` в этот набор не входят.

Почему это важно: ровно один абстрактный метод даёт компилятору однозначную цель. Когда вы пишете лямбду или ссылку на метод, компилятор «примеряет» её сигнатуру к единственному абстрактному методу интерфейса. Поэтому функциональный интерфейс — это **целевой тип** (target type) для лямбд и ссылок на методы: без него лямбде некуда «приземлиться».

```java
@FunctionalInterface
public interface Converter<F, T> {
    T convert(F from);

    // default-метод — не нарушает SAM
    default <R> Converter<F, R> andThen(Converter<? super T, ? extends R> after) {
        return f -> after.convert(convert(f));
    }
}

// Использование через ссылку на метод
Converter<String, Integer> toInt = Integer::valueOf;
Integer result = toInt.convert("123"); // 123
```

```mermaid
graph TD
    FI["@FunctionalInterface"] --> PRED["Predicate&lt;T&gt;<br/>test(T) → boolean"]
    FI --> FUNC["Function&lt;T,R&gt;<br/>apply(T) → R"]
    FI --> CONS["Consumer&lt;T&gt;<br/>accept(T) → void"]
    FI --> SUPP["Supplier&lt;T&gt;<br/>get() → T"]
    FI --> UOPER["UnaryOperator&lt;T&gt;<br/>apply(T) → T"]
    FI --> BIOP["BinaryOperator&lt;T&gt;<br/>apply(T,T) → T"]
    FUNC --> UOPER
    FUNC --> BIOP
```

Подробнее о коллекциях, использующих функциональные интерфейсы — в [вопросах по Java Collections](java-collections-interview.md).

## Q4. (!) Какие стандартные функциональные интерфейсы есть в `java.util.function`?

```text
Java 8. Подберите целевые типы из java.util.function.
Вход String, выход boolean: проверить s.length() > 3.
Вход String, выход примитивный int: получить длину без упаковки результата.
Вход String, выход void: вывести значение. Без входа: создать список строк.
Отдельно нужен оператор, принимающий два int и возвращающий int.
```

Пакет `java.util.function` содержит стандартные целевые типы для функций разных форм. Их легко запомнить по простому принципу: что метод **принимает** и что **возвращает**.

- принимает аргумент, возвращает `boolean` → `Predicate` (проверка);
- принимает аргумент, возвращает другой тип → `Function` (преобразование);
- принимает аргумент, ничего не возвращает → `Consumer` (побочный эффект);
- ничего не принимает, возвращает значение → `Supplier` (поставщик).

Интерфейсы `Bi*` принимают два аргумента. `UnaryOperator<T>` расширяет `Function<T,T>`, а `BinaryOperator<T>` расширяет `BiFunction<T,T,T>`. В обоих операторах тип результата совпадает с типом каждого аргумента.

| Интерфейс | Метод | Описание |
|-----------|-------|----------|
| `Predicate<T>` | `test(T) → boolean` | Проверка условия |
| `Function<T,R>` | `apply(T) → R` | Преобразование T в R |
| `Consumer<T>` | `accept(T) → void` | Потребление значения |
| `Supplier<T>` | `get() → T` | Поставка значения |
| `UnaryOperator<T>` | `apply(T) → T` | Функция T → T |
| `BinaryOperator<T>` | `apply(T,T) → T` | Функция (T,T) → T |
| `BiFunction<T,U,R>` | `apply(T,U) → R` | Два аргумента → R |
| `BiPredicate<T,U>` | `test(T,U) → boolean` | Два аргумента → boolean |
| `BiConsumer<T,U>` | `accept(T,U) → void` | Два аргумента → void |

```java
// Predicate — фильтрация
Predicate<String> isLong = s -> s.length() > 5;
Predicate<String> startsWithJ = s -> s.startsWith("J");
Predicate<String> combined = isLong.and(startsWithJ);

// Function — преобразование и композиция
Function<String, Integer> toLength = String::length;
Function<Integer, String> toStr = i -> "len=" + i;
Function<String, String> composed = toLength.andThen(toStr);
// composed.apply("Hello") → "len=5"

// Consumer — побочные эффекты
Consumer<String> printer = System.out::println;
List<String> seen = new ArrayList<>();
Consumer<String> both = printer.andThen(seen::add);
both.accept("java"); // печатает java и добавляет его в seen

// Supplier — отложенное создание
Supplier<List<String>> listFactory = ArrayList::new;
```

**Примитивные специализации.** Для `int`/`long`/`double` есть отдельные версии – `IntPredicate`, `LongFunction<R>`, `ToIntFunction<T>`, `IntConsumer`, `IntSupplier`, `IntUnaryOperator`, `IntBinaryOperator` и аналогичные. Зачем они нужны: обычный `Function<Integer, Integer>` работает со ссылочным типом `Integer`, поэтому на границах с `int` возможны упаковка и распаковка. Упаковка не всегда означает новую аллокацию. Примитивные интерфейсы работают напрямую с `int`/`long`/`double` и боксинга не создают.

Для примеров из вводной подходят `Predicate<String>`, `ToIntFunction<String>`, `Consumer<String>`, `Supplier<List<String>>` и `IntBinaryOperator`. Целевой тип в каждом случае задаёт арность, тип входа и тип результата.

## Q5. (!) Что такое лямбда-выражение и какой у него синтаксис?

```java
// Java 8. Какие параметры и форма тела совместимы с целевыми типами?
IntBinaryOperator add = (a, b) -> a + b;
ToIntFunction<String> length = s -> { return s.length(); };
Supplier<String> tag = () -> "ready";
System.out.println(add.applyAsInt(2, 3));
System.out.println(length.applyAsInt("java"));
System.out.println(tag.get());
```

**Лямбда-выражение** — компактная запись анонимной функции: блок кода, который можно передать как значение (в метод, в переменную) и выполнить позже. Лямбда не существует сама по себе — она всегда реализует абстрактный метод какого-то функционального интерфейса (целевого типа), который компилятор выводит из контекста.

Синтаксис состоит из трёх частей: список параметров → стрелка `->` → тело.

```text
// Полная форма
(Type1 param1, Type2 param2) -> { statements; return result; }

// Сокращённые формы
(a, b) -> a + b          // типы выводятся, одно выражение
a -> a.length()           // один параметр — скобки не нужны
() -> System.out.println("Hi")  // без параметров
```

Практические примеры:

```java
// Сортировка списка
List<String> names = Arrays.asList("Charlie", "Alice", "Bob");
names.sort((a, b) -> a.compareTo(b));
// или через method reference:
names.sort(String::compareTo);

// Runnable
Runnable task = () -> System.out.println("Running in " + Thread.currentThread().getName());
new Thread(task).start();

// Обработка коллекций
Map<String, List<String>> grouped = names.stream()
    .collect(Collectors.groupingBy(name -> name.substring(0, 1)));
```

**Под капотом.** Компилятор `javac` обычно связывает лямбду через `invokedynamic` и `LambdaMetafactory`. Это стратегия реализации. JLS 8 §15.27.4 допускает создание или повторное использование объекта, поэтому на его идентичность и фиксированную аллокацию полагаться нельзя. Во вводной вызовы выводят `5`, `4` и `ready`.

## Q6. Что такое аннотация `@FunctionalInterface`?

```java
// Java 8. Что изменится, если добавить describe() и пересобрать
// интерфейс отдельно, при отсутствии всех его клиентов?
@FunctionalInterface
interface Validator<T> {
    boolean isValid(T value);
    default boolean acceptsNull() { return false; }
    // String describe();
}
```

`@FunctionalInterface` – аннотация-контракт: она просит компилятор проверить, что декларация удовлетворяет правилам функционального интерфейса, и выдать ошибку компиляции, если это не так. По сути это страховка от случайной поломки SAM-контракта.

```java
@FunctionalInterface
public interface Validator<T> {
    boolean isValid(T value);

    // OK: default-метод
    default Validator<T> negate() {
        return t -> !isValid(t);
    }

    // OK: static-метод
    static <T> Validator<T> alwaysTrue() {
        return t -> true;
    }

    // ОШИБКА КОМПИЛЯЦИИ: второй абстрактный метод
    // String describe();
}
```

**Главное на собеседовании:** аннотация **не обязательна** для работы лямбд – целевым типом может быть любой интерфейс с одним абстрактным методом, помечен он или нет. Аннотация ничего не «включает», она лишь ловит ошибку на этапе компиляции: если кто-то добавит второй абстрактный метод в публичный интерфейс, который уже используется как лямбда по всему коду, без аннотации поломка вскроется только в местах вызова. Примеры помеченных интерфейсов JDK: `Runnable`, `Callable`, `Comparator`, `Consumer`.

После добавления независимого абстрактного `describe()` аннотация заставит компилятор отклонить сам `Validator`. Без аннотации декларация интерфейса в этом сценарии допустима, но он уже не подойдёт как целевой тип лямбды.

## Q7. Что такое `effectively final` и зачем это ограничение в лямбдах?

```java
// Java 8. Блок находится внутри метода. Сравните компиляцию
// с закомментированным и раскомментированным присваиванием.
String prefix = "Hello";
Function<String, String> greet = name -> prefix + ", " + name;
// prefix = "Hi";
System.out.println(greet.apply("Ada"));
```

Переменная **effectively final** — это локальная переменная, которую вы не пометили как `final`, но фактически ни разу не присваиваете повторно после инициализации. Компилятор сам видит, что её можно было бы объявить `final` без ошибок.

Правило: в лямбдах и анонимных классах можно захватывать **только** effectively final (или явно `final`) локальные переменные.

```java
String prefix = "Hello"; // effectively final

// OK — prefix не изменяется
Function<String, String> greeter = name -> prefix + ", " + name;

// ОШИБКА КОМПИЛЯЦИИ — prefix модифицируется
// prefix = "Hi";
// Function<String, String> greeter2 = name -> prefix + ", " + name;
```

**Что захватывается.** Лямбда использует значение локальной переменной. Для ссылочного типа это значение ссылки. При захвате локальная переменная должна быть определённо присвоена, а повторное присваивание `prefix` во вводной исключает effectively final даже после объявления лямбды. Инициализация один раз в каждой из взаимоисключающих ветвей допустима, если выполнены правила definite assignment из JLS 8 §4.12.4 и §15.27.2.

**Изменяемое состояние.** Через захваченную ссылку можно менять объект. Потокобезопасность регулируется самим объектом и способом доступа. Ниже массив используется только в последовательном обходе.

```java
// AtomicInteger для счётчика
AtomicInteger counter = new AtomicInteger(0);
list.forEach(item -> counter.incrementAndGet());

// Массив из одного элемента
int[] sum = {0};
list.forEach(item -> sum[0] += item.length());
```

## Q8. (!) Какие существуют типы ссылок на методы (`Method Reference`)?

```java
// Java 8. Определите, откуда берётся receiver в каждой строке.
String prefix = "Mr. ";
Function<String, Integer> parse = Integer::parseInt;
Function<String, String> greet = prefix::concat;
BiPredicate<String, String> starts = String::startsWith;
Supplier<ArrayList<String>> create = ArrayList::new;
```

Ссылка на метод (`Method Reference`) – ещё более короткая форма лямбды для случая, когда лямбда не делает ничего, кроме вызова уже существующего метода. Если лямбда выглядит как `x -> obj.method(x)`, при подходящем целевом типе её часто можно заменить ссылкой. У bound-ссылки выражение получателя вычисляется при создании ссылки. Если оно даёт `null`, исключение возникает сразу, даже до вызова функционального метода.

Четыре типа — различаются тем, *откуда* берётся объект, у которого вызывается метод:

| Тип | Синтаксис | Эквивалент лямбды |
|-----|-----------|-------------------|
| Статический метод | `ClassName::staticMethod` | `(args) -> ClassName.staticMethod(args)` |
| Метод экземпляра (конкретного) | `object::instanceMethod` | `(args) -> object.instanceMethod(args)` при стабильном ненулевом получателе |
| Метод экземпляра (произвольного) | `ClassName::instanceMethod` | `(obj, args) -> obj.instanceMethod(args)` |
| Конструктор | `ClassName::new` | `(args) -> new ClassName(args)` |

```java
// 1. Статический метод
Function<String, Integer> parser = Integer::parseInt;

// 2. Метод конкретного экземпляра
String prefix = "Mr. ";
Function<String, String> addPrefix = prefix::concat;

// 3. Метод произвольного экземпляра — первый аргумент = объект
Function<String, String> toUpper = String::toUpperCase;
BiPredicate<String, String> checker = String::startsWith;

// 4. Конструктор
Supplier<ArrayList<String>> listFactory = ArrayList::new;
IntFunction<String[]> arrayFactory = String[]::new;
```

**Тип 2 vs тип 3 — главная ловушка.** Синтаксис похож, но смысл разный. В типе 2 (`object::method`) объект *уже зафиксирован* — это конкретная переменная из внешнего кода. В типе 3 (`ClassName::method`) объекта ещё нет: им становится **первый параметр** функционального интерфейса. Поэтому `String::toUpperCase` — это `s -> s.toUpperCase()`: строка, переданная в `apply`, и есть тот объект, у которого вызовется метод.

Во вводной `parse.apply("12")` даёт `12`, `greet.apply("Fox")` даёт `Mr. Fox`, а `starts.test("java", "ja")` даёт `true`. Вызов `create.get()` создаёт новый пустой список.

## Q9. Будет ли компилироваться интерфейс с `default`-методом и одним абстрактным?

```java
// Java 8. Function2.java. Компилируется ли интерфейс?
@FunctionalInterface
public interface Function2<T, U, V> {
    V apply(T t, U u);

    default void count() {}
}
```

```java
@FunctionalInterface
public interface Function2<T, U, V> {
    V apply(T t, U u);

    default void count() {
        // реализация по умолчанию
    }
}
```

**Да**, код скомпилируется. В этом интерфейсе `apply()` объявлен абстрактным, а `count()` имеет декларацию `default` и тело. Здесь абстрактный метод ровно один – `apply()`, и это удовлетворяет контракту `@FunctionalInterface`. Метод `count()` снабжён реализацией (`default`), реализовывать его в классе не нужно, поэтому в подсчёт SAM он не входит. Default-методов можно добавить сколько угодно – интерфейс останется функциональным.

Такой интерфейс можно использовать как целевой тип лямбды:

```java
Function2<String, Integer, String> appendNumber = (s, n) -> s + n;
String result = appendNumber.apply("order-", 3); // order-3
```

## Q10. Чем лямбда-выражение отличается от анонимного класса?

```java
// Java 8. Какой текст выведут два вызова в указанном порядке?
class Example {
    private String name = "outer";

    void demo() {
        Runnable lambda = () -> System.out.println(this.name);
        Runnable anonymous = new Runnable() {
            private String name = "inner";
            @Override
            public void run() {
                System.out.println(this.name);
            }
        };
        lambda.run();
        anonymous.run();
    }
}
```

Внешне обе конструкции «передают поведение как объект», но это не одно и то же: лямбда – не синтаксический сахар над анонимным классом, а самостоятельный механизм. Для выбора конструкции важны семантика `this`, целевой тип и возможность объявить поля.

| Критерий | Лямбда | Анонимный класс |
|----------|--------|-----------------|
| Целевой тип | Только функциональный интерфейс | Интерфейс или допустимый для наследования класс с доступным конструктором |
| `this` | Ссылается на внешний класс | Ссылается на сам анонимный класс |
| Типичная компиляция `javac` | `invokedynamic` | Отдельный `.class`-файл |
| Идентичность объекта | Допускается повторное использование экземпляра | `new` создаёт новый экземпляр |
| Состояние (поля) | Нет собственных полей | Может иметь поля |
| Shadowing | Параметры и локальные переменные не могут заново объявить имя локальной переменной из охватывающей области | Внутри объявления класса действуют правила новой области видимости |

```java
public class Example {
    private String name = "outer";

    void demo() {
        // Лямбда — this = Example
        Runnable lambda = () -> System.out.println(this.name); // "outer"

        // Анонимный класс — this = экземпляр анонимного класса
        Runnable anon = new Runnable() {
            private String name = "inner";
            @Override
            public void run() {
                System.out.println(this.name); // "inner"
            }
        };
        lambda.run();
        anon.run();
    }
}
```

Разница в `this` — самый частый вопрос на собеседовании. Лямбда не создаёт новой области видимости для `this`: внутри неё `this` означает экземпляр внешнего класса. У анонимного класса `this` указывает на сам анонимный объект, поэтому он может иметь собственные поля и при необходимости их затенять (shadowing).

## Q11. (!) Что такое `Optional` и зачем он нужен?

```java
// Java 8. В кэше у двух ключей разные результаты поиска.
Map<String, String> cache = Collections.singletonMap("a", "hello");
Optional<String> first = Optional.ofNullable(cache.get("a"));
Optional<String> second = Optional.ofNullable(cache.get("b"));
// Что содержат first и second и что сообщает их тип вызывающему?
```

`Optional<T>` – контейнер-обёртка, в которой либо лежит ненулевое значение типа `T`, либо ничего. Его цель – сделать возможное отсутствие значения **частью типа метода**, видимой в сигнатуре. Метод, возвращающий `Optional<User>`, прямо говорит вызывающему: «пользователя может не быть, обработай этот случай». Метод, возвращающий `User`, такого сигнала не даёт – и `null` оттуда становится миной, которая взрывается `NullPointerException` далеко от места, где значение потерялось.

```java
// Создание
Optional<String> present = Optional.of("hello");
Optional<String> empty = Optional.empty();
String possiblyNull = null;
Optional<String> nullable = Optional.ofNullable(possiblyNull);

// Основные операции
String value = present
    .filter(s -> s.length() > 3)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .orElse("default");
// "HELLO"

// Цепочка Optional в бизнес-логике
Optional<String> city = findUser(userId)
    .flatMap(User::getAddress)
    .map(Address::getCity);
```

**Ключевые методы:**

| Метод | Описание |
|-------|----------|
| `of(value)` | Создаёт `Optional`; бросает `NPE` если `null` |
| `ofNullable(value)` | Создаёт `Optional`; пустой если `null` |
| `isPresent()` | `true`, если значение есть |
| `isEmpty()` (с Java 11) | `true`, если значения нет |
| `ifPresent(Consumer)` | Выполнить действие если есть значение |
| `map(Function)` | Преобразование значения |
| `flatMap(Function)` | Преобразование в другой `Optional` |
| `filter(Predicate)` | Фильтрация значения |
| `orElse(T)` | Значение по умолчанию |
| `orElseGet(Supplier)` | Ленивое значение по умолчанию |
| `orElseThrow(Supplier)` | Бросить предоставленное исключение при пустом значении (перегрузка без аргументов с Java 10) |

**Важно**: `Optional` не реализует `Serializable`. Для DTO со стандартной Java-сериализацией это ограничение важно для нетранзиентных полей. Основной сценарий `Optional` в API состоит в том, чтобы явно выразить отсутствие результата.

Подробнее о работе с `null`-безопасными коллекциями — в [вопросах по Collections](java-collections-interview.md).

## Q12. В чём разница между `orElse` и `orElseGet`?

```java
// Java 8. fallback добавляет "fallback" в calls и возвращает "default".
List<String> calls = new ArrayList<>();
Supplier<String> fallback = () -> {
    calls.add("fallback");
    return "default";
};
Optional<String> opt = Optional.of("value");
String a = opt.orElse(fallback.get());
String b = opt.orElseGet(fallback);
// Каковы a, b и содержимое calls после обеих строк?
```

Разница в **моменте вычисления** значения по умолчанию. `orElse(value)` принимает готовое значение – а значит, выражение для него вычисляется **всегда**, ещё до того как `Optional` проверят на пустоту (это обычные правила Java: аргумент считается до вызова метода). `orElseGet(Supplier)` принимает функцию-поставщик и вызывает её **только если `Optional` пуст**. Во вводной оба результата равны `value`, а в `calls` одна запись `fallback`. Если вычисление аргумента `orElse` бросит исключение, вызов `orElse` не начнётся даже при непустом контейнере.

```java
// orElse — аргумент ВСЕГДА вычисляется
Optional<String> opt = Optional.of("value");
String result1 = opt.orElse(expensiveCall());     // expensiveCall() вызван!

// orElseGet — Supplier вызывается ТОЛЬКО при пустом Optional
String result2 = opt.orElseGet(() -> expensiveCall()); // НЕ вызван
```

Практическое правило:
- **`orElse(value)`** — когда значение по умолчанию уже готово (литерал, константа)
- **`orElseGet(Supplier)`** — когда вычисление дорогое (запрос в БД, создание объекта, HTTP-вызов)
- **`orElseThrow(Supplier)` в Java 8** – когда отсутствие значения = ошибка

```java
// Типичная ошибка — побочный эффект в orElse
Optional<User> user = findById(id);
User result = user.orElse(createDefaultUser()); // создаст пользователя ВСЕГДА!
User correct = user.orElseGet(() -> createDefaultUser()); // создаст только если user пуст
```

## Q13. Что такое `Optional.flatMap` и когда использовать?

```java
// Java 8. Как различаются типы и содержимое двух результатов?
// Предположите, что вызывающий хочет хранить ровно один уровень Optional.
Optional<String> key = Optional.of("missing");
Function<String, Optional<Integer>> find = k -> Optional.empty();
key.map(find);
key.flatMap(find);
```

`flatMap` принимает преобразователь со своим результатом `Optional` и возвращает этот результат для присутствующего значения. При пустом входе преобразователь не вызывается. Используйте его, когда функция-преобразование сама возвращает `Optional`: `flatMap` «разворачивает» результат на один уровень, и вы получаете плоский `Optional<T>` вместо `Optional<Optional<T>>`.

```java
// Без flatMap — получим Optional<Optional<Address>>
Optional<Optional<Address>> nested = user.map(User::getAddress);

// С flatMap — получим Optional<Address>
Optional<Address> address = user.flatMap(User::getAddress);

// Цепочка flatMap для глубокой навигации
Optional<String> zipCode = findUser(userId)
    .flatMap(User::getAddress)       // User → Optional<Address>
    .flatMap(Address::getZipCode);   // Address → Optional<String>
```

**Правило**: `map` — когда функция возвращает обычное значение; `flatMap` — когда функция возвращает `Optional`.

Во вводной `map` создаёт присутствующий внешний контейнер с пустым внутренним, а `flatMap` возвращает пустой контейнер. Для присутствующего входа `map` трактует результат преобразования `null` как отсутствие. `flatMap` требует ненулевой `Optional` от mapper и бросает `NullPointerException` при `null`.

## Q14. Какие антипаттерны использования `Optional` вы знаете?

```text
Java 8. DTO должен сериализоваться стандартным ObjectOutputStream.
Поле middleName содержит строку либо null; отсутствие имени допустимо.
В публичном методе чтения нужно явно выразить отсутствие значения.
Оцените Optional в сериализуемом поле, во входном параметре и в результате.
```

Обычно `Optional` используют как возвращаемый тип. В параметрах, полях и коллекциях такой тип может быть оправдан контрактом, например если нужно сохранять пустые позиции. Ссылка самого типа `Optional` по соглашению должна быть ненулевой. Для стандартной сериализации нетранзиентное поле со значением `Optional` приводит к `NotSerializableException`.

```java
// ❌ Антипаттерн 1: Optional как параметр метода
void process(Optional<String> name) { ... }
// ✅ Вместо этого — перегрузка или @Nullable

// ❌ Антипаттерн 2: Optional как поле класса
class User {
    private Optional<String> middleName; // не Serializable!
}
// ✅ Вместо этого — nullable поле + Optional-getter

// ❌ Антипаттерн 3: isPresent() + get()
if (opt.isPresent()) {
    return opt.get();
}
// ✅ Вместо этого — orElse / map / ifPresent

// ❌ Антипаттерн 4: Optional.of(null) — бросит NPE
Optional.of(null);
// ✅ Вместо этого — Optional.ofNullable(value)

// ❌ Антипаттерн 5: Optional в коллекциях
List<Optional<String>> list;
// Убирать пустые позиции можно, только если они не несут смысла.
```

## Q15. Что такое `default`-метод в интерфейсе и зачем он нужен?

```java
// Java 8. У интерфейса уже есть клиенты. Во всех реализациях
// доступен size(), совпадающих методов isEmpty() или конфликтов нет.
interface Sized {
    int size();
}
class EmptyBox implements Sized {
    public int size() { return 0; }
}
// Как добавить общий isEmpty() в интерфейс без правки EmptyBox?
```

Default-метод – метод интерфейса с готовой реализацией, помеченный ключевым словом `default`. Классы-реализаторы получают его «из коробки» и могут переопределить, но не обязаны. До Java 8 методы интерфейсов объявляли без реализации. Добавление абстрактного метода требует реализации при повторной компиляции конкретного класса, если подходящий метод не унаследован.

```java
public interface Sized {
    // абстрактный метод
    int size();

    // default-метод — добавлен в Java 8
    default boolean isEmpty() {
        return size() == 0;
    }

}
```

**Зачем нужен**: позволяет дать существующим реализациям общий метод. В сценарии `new EmptyBox().isEmpty()` вернёт `true`. При эволюции интерфейса нужно проверить конфликты сигнатур и других `default`-методов у реализаций. Именно так были добавлены `forEach()`, `stream()`, `sort()`, `removeIf()` и другие методы в стандартные интерфейсы коллекций.

Подробнее о методах коллекций — в [вопросах по Collections](java-collections-interview.md).

## Q16. (!) Как разрешаются конфликты при наследовании нескольких `default`-методов?

```java
// Java 8. A и B независимы. У класса нет суперкласса
// с greet(). Требуется сохранить оба интерфейса и использовать A.
interface A { default String greet() { return "A"; } }
interface B { default String greet() { return "B"; } }
class Both implements A, B {}
// Компилируется ли Both и какую правку требует конфликт?
```

Это «ромбовидная проблема» (diamond problem) для поведения. При двух независимых унаследованных `default`-методах с одинаковой сигнатурой компилятор **не выбирает** реализацию за вас: возникает ошибка компиляции, и класс обязан переопределить метод явно. При этом из переопределения можно дотянуться до конкретной версии через синтаксис `Имя_интерфейса.super.метод()`.

```java
interface A {
    default String greet() { return "Hello from A"; }
}

interface B {
    default String greet() { return "Hello from B"; }
}

// Переопределение устраняет конфликт
class C implements A, B {
    @Override
    public String greet() {
        // Явный выбор реализации
        return A.super.greet();
    }
}
```

**Правила разрешения (компилятор применяет их по порядку):**
1. **Класс важнее интерфейса.** Подходящий конкретный метод класса имеет приоритет. Унаследованный абстрактный метод суперкласса также может подавить выбор `default`, оставив конкретному потомку обязанность реализовать метод.
2. **Более специфичный интерфейс важнее.** Если один интерфейс наследует другой и переопределяет тот же метод, выигрывает потомок (он «ближе» к классу в иерархии).
3. **Иначе — конфликт.** Если ни одно из правил не делает выбор однозначным (как с двумя независимыми интерфейсами `A` и `B`), компилятор требует явного переопределения в классе.

С исходным `class Both implements A, B {}` компиляция завершится ошибкой. Вариант с явным `public String greet() { return A.super.greet(); }` даст `A`, поскольку `A` указан как прямой и допустимый суперинтерфейс класса.

## Q17. Можно ли объявить `static`-метод в интерфейсе?

```java
// Java 8. Вне интерфейса и без static import.
// У TextImpl нет собственного empty(). Какие обращения допустимы?
interface Text {
    static boolean empty(String s) { return s.isEmpty(); }
}
class TextImpl implements Text {}
// Text.empty(""); TextImpl.empty(""); new TextImpl().empty("");
```

Да, с `Java 8` интерфейсы могут содержать `static`-методы. В отличие от default-методов, они **не наследуются** реализующими классами:

```java
public interface StringUtils {
    static boolean isNullOrEmpty(String s) {
        return s == null || s.isEmpty();
    }

    static String defaultIfEmpty(String s, String defaultValue) {
        return isNullOrEmpty(s) ? defaultValue : s;
    }
}

// Вызов — только через имя интерфейса
boolean empty = StringUtils.isNullOrEmpty("");
```

Разница с default-методом принципиальна: default-метод – это поведение экземпляра (его наследуют и могут переопределить реализации), а static-метод принадлежит самому интерфейсу и из внешнего кода вызывается как `Интерфейс.метод()` или по простому имени после `import static`. Это позволяет держать утилитные функции рядом с интерфейсом, не заводя отдельный класс вроде `StringUtils` с приватным конструктором.

Во вводной компилируется `Text.empty("")`. Обращения через `TextImpl` и его экземпляр отклоняются. Имена методов также можно использовать без квалификации внутри самого интерфейса.

## Q18. (!) Что такое `Stream` и чем он отличается от коллекции?

```java
// Java 8. Последовательный обход списка в порядке вставки.
List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie"));
Stream<String> pipeline = names.stream().filter(n -> n.length() > 3);
List<String> result = pipeline.collect(Collectors.toList());
// Что хранит каждый объект? Что можно обойти повторно?
```

```mermaid
flowchart LR
    LIST["List: Alice, Bob, Charlie"] --> PIPE["pipeline"]
    PIPE --> TERM["collect"]
    TERM --> OUT["result"]
    PIPE -. "повторный обход?" .-> AGAIN["второй терминальный вызов"]
```

`Stream` – это **не** структура данных и не хранилище. Это конвейер обработки: последовательность элементов, к которой применяют цепочку операций (фильтрация, преобразование, свёртка). Коллекция отвечает на вопрос «что и где хранится», стрим – «что и как с этими данными сделать». Поэтому стрим не владеет данными, не модифицирует источник и одноразовый: после терминальной операции конвейер потреблён. Закрытие ресурса через `close()` является отдельной операцией.

| Критерий | `Collection` | `Stream` |
|----------|-------------|----------|
| Хранит данные | Да | Нет (вычисляет лениво) |
| Модификация | Зависит от реализации | Не модифицирует источник |
| Повторное использование | Многократно | Одноразовый |
| Ленивость | Нет | Да (промежуточные операции) |
| Параллелизм | Вручную | Встроенный (`parallelStream()`) |
| Размер | Конечный | Может быть бесконечным |

```java
// Stream не модифицирует источник
List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie"));
List<String> filtered = names.stream()
    .filter(n -> n.length() > 3)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .sorted()
    .collect(Collectors.toList());

// names — не изменился: ["Alice", "Bob", "Charlie"]
// filtered: ["ALICE", "CHARLIE"]
```

```mermaid
graph LR
    SRC["Источник<br/>(Collection, Array, I/O)"] --> INT1["filter()"]
    INT1 --> INT2["map()"]
    INT2 --> INT3["sorted()"]
    INT3 --> TERM["collect()<br/>Терминальная операция"]
    style SRC fill:#e1f5fe
    style TERM fill:#c8e6c9
    style INT1 fill:#fff9c4
    style INT2 fill:#fff9c4
    style INT3 fill:#fff9c4
```

Подробнее — в [отдельном файле по Stream API](java-stream-interview.md).

Во вводной исходный список остаётся `[Alice, Bob, Charlie]`, а результат равен `[Alice, Charlie]`. Можно снова обойти исходную коллекцию или открыть из неё новый поток. Объект `pipeline` уже потреблён.

## Q19. (!) В чём разница между промежуточными и терминальными операциями?

```java
// OpenJDK 8, последовательный обход. Строка журнала
// пишется при вызове предиката. Сравните моменты A и B.
Stream<String> pipeline = Arrays.asList("Ada", "Grace").stream()
    .filter(s -> { System.out.println(s); return s.length() > 3; });
// A
long matches = pipeline.count();
// B
```

Обычные промежуточные операции возвращают поток, терминальные завершают конвейер. Тип результата сам по себе не универсальный тест. Например, `isParallel()` сообщает режим без обхода, `close()` закрывает ресурс, а терминальные `iterator()` и `spliterator()` отдают управление обходом вызывающему коду.

**Промежуточные** (intermediate) ленивы и возвращают `Stream`, лишь «записывают» намерение:
- `filter()`, `map()`, `flatMap()`, `sorted()`, `distinct()`, `peek()`, `limit()`, `skip()`

**Терминальные** (terminal) запускают вычисление конвейера и возвращают результат или `void`:
- `collect()`, `forEach()`, `reduce()`, `count()`, `findFirst()`, `findAny()`, `anyMatch()`, `allMatch()`, `noneMatch()`, `toArray()`, `min()`, `max()`

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

// Построение цепочки без обхода
Stream<String> lazy = names.stream()
    .filter(n -> {
        System.out.println("filtering: " + n);
        return n.length() > 3;
    });

// Выполнение начнётся только при вызове терминальной операции
long count = lazy.count(); // Теперь выполнится
```

**Ключевой момент**: без терминальной операции промежуточные не выполняются вообще. Это и есть **ленивость** стримов.

На последовательном OpenJDK 8 в момент A журнал пуст, к моменту B в нём строки `Ada` и `Grace` в этом порядке. Проверяемый результат API равен `1`. Здесь подсчёт зависит от фильтра. Начиная с Java 9 документация `count()` явно разрешает пропустить обход, если размер результата уже известен. Сравните подсчёт с поиском в [Q42](#q42-когда-выполняются-операции-stream-и-как-работает-досрочная-остановка).

## Q20. Что такое `Stream Pipeline`?

```java
// Java 8. Источник конечный, порядок списка сохраняется
// до sorted(). Какие стадии и в каком порядке обрабатывают данные?
List<String> items = Arrays.asList("z", "bb", "aa");
List<String> result = items.stream()
    .filter(s -> s.length() > 1)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .sorted()
    .collect(Collectors.toList());
```

**Pipeline (конвейер)** — это собранная из трёх частей цепочка: источник → 0..N промежуточных операций → ровно одна терминальная операция. Промежуточные операции лишь описывают, что нужно сделать; реальная работа начинается, когда добавлена терминальная.

```java
// Pipeline = source → filter → map → sorted → collect
List<String> result = employees.stream()          // источник
    .filter(e -> e.getSalary() > 50_000)          // промежуточная
    .map(Employee::getName)                        // промежуточная
    .sorted()                                      // промежуточная
    .collect(Collectors.toList());                 // терминальная
```

**Как это выполняется.** У stateless-операций вроде `filter` и `map` элементы могут проходить цепочку по одному. Stateful-операции вроде `sorted` могут накапливать элементы перед выдачей результата:

- **Loop fusion** — stateless-операции могут обрабатывать элемент в одном проходе без отдельной коллекции после каждого шага. `sorted` обычно читает и упорядочивает вход перед выдачей первого результата.
- **Short-circuiting** (досрочный выход) — `limit()`, `findFirst()` и `anyMatch()` могут остановить обход до конца источника. Stateful-шаги перед ними могут потребовать прочитать больше элементов.

Результат во вводной равен `[AA, BB]`. `filter` и `map` могут работать в одном проходе, а сортировка определяет порядок перед сборкой. Отдельный запуск промежуточной стадии и материализация списка после каждого вызова не требуются.

## Q21. (!) В чём разница между `map()` и `flatMap()`?

```java
// Java 8. Упорядоченный список групп, обход последовательный.
// Как получить List<String> со всеми строками в исходном порядке групп?
List<List<String>> groups = Arrays.asList(
    Arrays.asList("a", "b"), Collections.emptyList(), Arrays.asList("c")
);
// Функция Collection::stream создаёт свежий Stream<String> для каждой группы.
```

```mermaid
flowchart LR
    IN["Группы"] --> A["a, b"]
    IN --> B["пустая группа"]
    IN --> C["c"]
    A --> OUT["Целевой тип List&lt;String&gt;"]
    B --> OUT
    C --> OUT
```

`map()` — преобразует каждый элемент 1:1.
`flatMap()` преобразует каждый элемент во вложенный `Stream` и объединяет результаты. На один вход может прийтись ноль, один или несколько выходных элементов. `Stream.flatMap` закрывает каждый отображённый поток после использования его содержимого.

```java
// map: String → Integer (1:1)
List<String> words = Arrays.asList("Hello", "World");
List<Integer> lengths = words.stream()
    .map(String::length)
    .collect(Collectors.toList()); // [5, 5]

// flatMap: List<String> → Stream<String> (1:N, "разворачивание")
List<List<String>> nested = Arrays.asList(
    Arrays.asList("a", "b"),
    Arrays.asList("c", "d"),
    Arrays.asList("e")
);
List<String> flat = nested.stream()
    .flatMap(Collection::stream)
    .collect(Collectors.toList()); // ["a", "b", "c", "d", "e"]

// Практический пример: извлечение тегов из статей
List<String> allTags = articles.stream()
    .flatMap(article -> article.getTags().stream())
    .distinct()
    .sorted()
    .collect(Collectors.toList());
```

```mermaid
graph LR
    subgraph "map()"
        A1["[1,2]"] -->|"map(x→x*2)"| B1["[2,4]"]
    end
    subgraph "flatMap()"
        A2["[[1,2],[3]]"] -->|"flatMap(List::stream)"| B2["[1,2,3]"]
    end
```

## Q22. Что такое `reduce()` и как его использовать?

```java
// Java 8. Упорядоченный parallel stream, элементы [1, 2, 3, 4].
// Требуется получить сумму. Сравните identity и роль combiner.
List<Integer> values = Arrays.asList(1, 2, 3, 4);
int a = values.parallelStream().reduce(0, Integer::sum, Integer::sum);
int b = values.parallelStream().reduce(10, Integer::sum, Integer::sum);
// Можно ли по контракту ожидать сумму плюс 10 в варианте b?
```

`reduce()` – терминальная операция свёртки: она «схлопывает» весь поток в одно значение, применяя функцию редукции к элементам и, в параллельном режиме, к частичным результатам. Сумма, произведение, конкатенация, максимум – всё это частные случаи свёртки. У `reduce` три перегрузки, которые различаются наличием нейтрального значения и возможностью задать отдельный тип результата и combiner.

```java
// Три формы reduce:

// 1. С identity — всегда возвращает результат
int sum = Arrays.asList(1, 2, 3, 4, 5).stream()
    .reduce(0, Integer::sum); // 15

// 2. Без identity — возвращает Optional (поток может быть пустым)
Optional<Integer> max = Arrays.asList(1, 2, 3).stream()
    .reduce(Integer::max); // Optional[3]

// 3. Отдельные accumulator и combiner, тип результата может отличаться
String concatenated = Arrays.asList("a", "b", "c").parallelStream()
    .reduce("",
        (partial, element) -> partial + element,  // accumulator
        (left, right) -> left + right);            // combiner
// "abc"
```

**Когда использовать**: для кастомных агрегаций, когда нет готового коллектора. Для простых случаев предпочтительнее `sum()`, `min()`, `max()`, `count()`.

Для двухаргументной формы с `identity` оно должно быть нейтральным для аккумулятора, для трёхаргументной оно нейтрально для combiner. Операции должны быть ассоциативными, stateless и non-interfering. В трёхаргументной форме `combiner(u, accumulator(identity, t))` должен давать `accumulator(u, t)`. `10` из вводной не удовлетворяет контракту для суммы. Для изменяемого аккумулятора с отдельными контейнерами используют `collect`.

## Q23. В чём разница между `findFirst()` и `findAny()`?

```java
// Java 8. Два свежих параллельных потока одного List.
// Encounter order сохраняется. null во входе нет.
List<String> names = Arrays.asList("Bob", "Ada", "Ann");
Optional<String> a = names.parallelStream().filter(n -> n.startsWith("A")).findFirst();
Optional<String> b = names.parallelStream().filter(n -> n.startsWith("A")).findAny();
// Какие значения допускает контракт для a и b?
```

Оба возвращают `Optional` с одним элементом из потока, но дают разную гарантию порядка. `findFirst()` обязан вернуть **первый по encounter order** элемент результата, когда этот порядок задан. Без порядка допустим любой элемент. `findAny()` свободен вернуть **любой** – и в этом смысл: в параллельном стриме не нужно ждать самого первого, можно отдать тот, что нашёлся быстрее на любом из потоков. Даже в последовательном режиме `findAny()` не гарантирует первый элемент. Ускорение зависит от источника и обработки.

| | `findFirst()` | `findAny()` |
|---|---|---|
| Гарантия порядка | Первый при наличии encounter order | Нет – любой элемент |
| В sequential stream | Первый при наличии порядка | Любой |
| В parallel stream | Первый при наличии порядка | Любой |
| Возвращает | `Optional<T>` | `Optional<T>` |

```java
// findAny подходит, когда достаточно любого совпадения
Optional<String> any = names.parallelStream()
    .filter(n -> n.startsWith("A"))
    .findAny(); // может завершиться до обработки всех элементов

// findFirst — когда нужен именно первый
Optional<String> first = names.stream()
    .filter(n -> n.startsWith("A"))
    .findFirst();
```

Во вводной `a` содержит `Ada`, а `b` может содержать `Ada` или `Ann`. Для проверки `b` достаточно принадлежности этому множеству. Например, один прогон может дать `Ada` в обоих случаях. Досрочная остановка позволяет сократить обход. Число вызовов предиката контрактом не задано. Если фильтр исключит все элементы, оба результата пусты. Для обоих методов выбранный элемент `null` приводит к `NullPointerException`.

## Q24. (!) Какие основные `Collectors` вы знаете?

```java
// Java 8. Для отчётов обход последователен, порядок списка известен.
List<String> names = Arrays.asList("Ada", "Bob", "Ada");
// Нужны строка через запятую с повторами, набор уникальных имён
// и Map<String, Long> с числом появлений каждого имени.
// Если требуется Map<String, Integer> с длиной имени, ключи могут повторяться.
```

`Collectors` – фабрика готовых стратегий для терминальной операции `collect()`: они описывают, как накопить элементы потока в итоговую структуру. Условно их три группы: собрать в коллекцию (`toList`, `toSet`, `toMap`), склеить в строку (`joining`), сгруппировать или агрегировать (`groupingBy`, `partitioningBy`, `counting`, `summarizing*`). Ключевая сила – комбинирование: во второй аргумент `groupingBy` можно вложить совместимый downstream-коллектор и так строить многоуровневые отчёты.

```java
List<Employee> employees = getEmployees();

// toList / toSet / toMap
List<String> names = employees.stream().map(Employee::getName).collect(Collectors.toList());
Map<Long, Employee> byId = employees.stream().collect(Collectors.toMap(Employee::getId, e -> e));

// joining — конкатенация строк
String csv = employees.stream().map(Employee::getName).collect(Collectors.joining(", "));

// groupingBy — группировка
Map<Department, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));

// groupingBy с downstream-коллектором
Map<Department, Long> countByDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

// partitioningBy — разбиение на true/false
Map<Boolean, List<Employee>> partitioned = employees.stream()
    .collect(Collectors.partitioningBy(e -> e.getSalary() > 100_000));

// summarizingInt — статистика
IntSummaryStatistics stats = employees.stream()
    .collect(Collectors.summarizingInt(Employee::getAge));
// stats.getAverage(), stats.getMax(), stats.getCount()

// toUnmodifiableList() доступен с Java 10.
```

Для списка из вводной `joining(", ")` даст `Ada, Bob, Ada`, `toSet()` соберёт два уникальных имени без гарантии порядка, а `groupingBy(Function.identity(), counting())` даст `Ada=2` и `Bob=1`. У двухаргументного `toMap` совпадающие ключи приводят к `IllegalStateException`. Для карты длин явная merge-функция может оставить одно из равных значений.

## Q25. Что такое `Stream.peek()` и когда его использовать?

```java
// Сравните исходное поведение OpenJDK 8 и разрешённую API
// оптимизацию с Java 9. Источник имеет известный размер.
List<String> names = Arrays.asList("Ada", "Bob");
long count = names.stream().peek(System.out::println).count();
// Что гарантировано для count? Обязателен ли вывод в каждом случае?
```

`peek(Consumer)` возвращает поток с теми же элементами и позволяет наблюдать те из них, которые дошли до этой стадии. Типичный сценарий состоит в отладке промежуточных значений.

```java
// Основное применение — отладка pipeline
List<String> result = Stream.of("one", "two", "three", "four")
    .filter(e -> e.length() > 3)
    .peek(e -> System.out.println("After filter: " + e))
    .map(String::toUpperCase)
    .peek(e -> System.out.println("After map: " + e))
    .collect(Collectors.toList());
```

**Предостережения:**
- `peek` ленивый — без терминальной операции не выполнится
- В parallel stream порядок вызовов не гарантирован
- Не полагаться на `peek` для обязательных эффектов. Мутация источника во время обхода нарушает non-interference для обычного неконкурентного источника
- При short-circuit часть элементов не доходит до `peek`. С Java 9 документация отдельно допускает оптимизацию `count()` без обхода, когда размер известен и стадии его сохраняют.

Во вводной `count` равен `2` в обеих версиях. Исходная реализация OpenJDK 8 вычисляет `count()` обходом и напечатает обе строки. В OpenJDK 9 добавили вычисление известного размера без обхода. Современный контракт допускает пропуск `peek` в этом случае, поэтому обязательный лог или запись должны выполняться отдельным явным действием. [Код OpenJDK 8](https://github.com/openjdk/jdk8u/blob/master/jdk/src/share/classes/java/util/stream/ReferencePipeline.java#L526) · [Изменение JDK-8067969](https://bugs.openjdk.org/browse/JDK-8067969) · [Документация count](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/Stream.html#count())

## Q26. Как группировать элементы с помощью `Collectors.groupingBy`?

```java
// Java 8. Последовательный обход списка в порядке записи.
List<String> names = Arrays.asList("Ann", "Ben", "Ada");
// Нужна Map<Character, Long> с количеством имён на каждую первую букву.
// Требований к порядку ключей нет. Какую роль сыграют classifier и downstream?
```

`groupingBy` строит `Map`, где ключ — результат classifier-функции, а значение — элементы с этим ключом. В простой форме значение это `List`, но второй аргумент (downstream-коллектор) меняет то, *что* собирается в каждой группе: можно посчитать (`counting`), просуммировать (`summingDouble`) или вложить ещё один `groupingBy` для двухуровневой группировки. Это аналог `GROUP BY` из SQL, но с произвольной агрегацией.

```java
List<Transaction> transactions = getTransactions();

// Простая группировка
Map<String, List<Transaction>> byCategory = transactions.stream()
    .collect(Collectors.groupingBy(Transaction::getCategory));

// Группировка с подсчётом
Map<String, Long> countByCategory = transactions.stream()
    .collect(Collectors.groupingBy(Transaction::getCategory, Collectors.counting()));

// Группировка с суммированием
Map<String, Double> totalByCategory = transactions.stream()
    .collect(Collectors.groupingBy(
        Transaction::getCategory,
        Collectors.summingDouble(Transaction::getAmount)));

// Многоуровневая группировка
Map<String, Map<Integer, List<Transaction>>> byCategoryAndYear = transactions.stream()
    .collect(Collectors.groupingBy(
        Transaction::getCategory,
        Collectors.groupingBy(t -> t.getDate().getYear())));

// partitioningBy создаёт разделы true и false
Map<Boolean, List<Transaction>> expensive = transactions.stream()
    .collect(Collectors.partitioningBy(t -> t.getAmount() > 1000));
```

Если downstream суммирует `String.length()`, он считает кодовые единицы UTF-16. Например, `"😀".length()` равно 2 при одной кодовой точке.

Для вводной используйте classifier `s -> s.charAt(0)` и downstream `Collectors.counting()`. Получатся `A=2` и `B=1` без требования к порядку ключей. Если важен конкретный тип карты, у перегрузки `groupingBy` есть отдельный аргумент mapFactory. `partitioningBy` содержит обе булевы группы даже при отсутствии элементов в одной из них.

## Q27. Что такое примитивные стримы `IntStream`, `LongStream`, `DoubleStream`?

```java
// Java 8. Какие значения входят в расчёт и в каком типе результат?
int a = IntStream.range(1, 4).sum();
int b = IntStream.rangeClosed(1, 4).sum();
OptionalDouble c = IntStream.empty().average();
// В другом расчёте List<Integer> содержит только ненулевые значения.
// Требуется перейти к суммированию примитивных int.
```

Специализированные потоки хранят элементы как `int`, `long` или `double` между примитивными стадиями. На границе с `Stream<Integer>` распаковка всё равно нужна, а `boxed()` выполняет обратное преобразование.

```java
// Создание
IntStream range = IntStream.range(1, 10);       // 1..9
IntStream closed = IntStream.rangeClosed(1, 10); // 1..10
IntStream of = IntStream.of(1, 2, 3);

// Преобразование из Stream<Integer>
IntStream intStream = Stream.of(1, 2, 3).mapToInt(Integer::intValue);

// Специальные методы
int sum = IntStream.rangeClosed(1, 100).sum();                    // 5050
OptionalDouble avg = IntStream.of(1, 2, 3).average();             // 2.0
OptionalInt max = IntStream.of(1, 2, 3).max();                    // 3
IntSummaryStatistics stats = IntStream.of(1, 2, 3).summaryStatistics();

// Обратно к объектному стриму
Stream<Integer> boxed = IntStream.of(1, 2, 3).boxed();

// Генерация случайных чисел
IntStream random = new Random().ints(10, 1, 100); // 10 чисел от 1 до 99
```

**Когда использовать**: при работе с числовыми данными для повышения производительности и доступа к агрегатным методам (`sum`, `average`, `min`, `max`).

Во вводной `a = 6`, `b = 10`, `c` пуст. У `max()` и `min()` результат имеет тип `OptionalInt` и пуст на пустом потоке. У `IntStream.sum()` результат имеет тип `int` и может переполниться. Для суммы с более широким диапазоном используют `asLongStream().sum()`, если `long` покрывает ожидаемые значения.

## Q28. (!) Что такое parallel `stream` и когда его применять?

```text
Java 8. Сравните два независимых сценария.
A: int[] на миллион элементов, CPU-вычисление без общего состояния,
ассоциативное суммирование, свободные ядра. B: 20 URL и синхронное
сетевое ожидание, общий пул занят другими задачами. Как выбрать режим
и что измерить перед переключением? Ускорение заранее не измерялось.
```

`parallelStream()` разбивает источник на части (через `Spliterator`), позволяет обрабатывать части независимо и сводить результаты воедино. OpenJDK обычно использует Fork/Join и общий пул при вызове из обычного потока. API `Stream` не закрепляет конкретный executor, число потоков или ядер. По API это тот же стрим – реализация получает возможность параллельного исполнения. Но параллелизм бесплатным не бывает: на разбиение, синхронизацию и сборку тратятся ресурсы, поэтому он окупается далеко не всегда.

```java
// Создание
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
Stream<String> parallel = names.parallelStream();
// или: names.stream().parallel()

// CPU-вычисление без общего изменяемого состояния
int[] samples = {1, 2, 3, 4};
long sumOfSquares = Arrays.stream(samples).parallel()
    .mapToLong(n -> (long) n * n)
    .sum(); // 30
```

**Когда применять:**
- Объём работы перекрывает накладные расходы, что подтверждено измерением
- Тяжёлые вычисления на каждый элемент
- Нет общего изменяемого состояния
- Требования к порядку совместимы с выбранной терминальной операцией. `collect(toList())` сохраняет encounter order упорядоченного источника, `forEach()` в parallel его не гарантирует.

**Когда НЕ применять:**
- Мало элементов (накладные расходы > выигрыш)
- Операции с побочными эффектами (race condition)
- `LinkedList` как источник (плохо разбивается)
- Блокирующее I/O на общем пуле или дефицит CPU. Контейнер сам по себе параллелизм не запрещает.

```java
// ❌ Опасно — мутация общей коллекции
List<String> shared = new ArrayList<>();
names.parallelStream().forEach(shared::add); // race condition!

// ✅ Безопасно — collect
List<String> safe = names.parallelStream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

Подробнее о проблемах параллелизма — в [вопросах по Java Concurrency](java-concurrency-interview.md).

Сценарий A подходит для сравнения sequential и parallel на одинаковых входах и условиях. В сценарии B блокирование занимает потоки. Предел параллельных запросов, таймауты и выделенный исполнитель вводят явно, если конкурентное I/O действительно нужно.

## Q29. Можно ли повторно использовать `Stream`?

```java
// Java 8. Один список, один объект Stream, последовательный режим.
// Вызов close() не записан. Можно ли так сделать два обхода?
Stream<String> stream = Arrays.asList("a", "b", "c").stream();
long count = stream.count();
Optional<String> first = stream.findFirst();
```

**Нет.** После терминальной операции стрим считается потреблённым и не предназначен для повторного обхода. Терминальная операция сама по себе не вызывает close(); поток с I/O-источником закрывают явно:

```java
Stream<String> stream = Arrays.asList("a", "b", "c").stream();

stream.forEach(System.out::println); // OK — первый раз

// Повторный обход нарушает контракт Stream; реализация может бросить IllegalStateException.
stream.forEach(System.out::println);
```

**Решение** — создавать стрим заново при каждом использовании:

```java
Supplier<Stream<String>> streamFactory = () -> Arrays.asList("a", "b", "c").stream();

long count = streamFactory.get().count();
List<String> upper = streamFactory.get().map(String::toUpperCase).collect(Collectors.toList());
```

Повторная терминальная операция во вводной приводит к `IllegalStateException` в OpenJDK для этого конвейера. API формулирует диагностику условно: реализация вправе бросить исключение, если обнаружит повторное использование. Даже без исключения повторный обход нарушает контракт.

## Q30. Как создать `Stream` из различных источников?

```text
Java 8. Даны List<String>, String[], конечный Map<String, Integer>,
локальный UTF-8 файл с двумя строками и начальное число 0.
Нужно создать потоки из этих источников и получить числа 0, 2, 4.
Для файла требуется освободить ресурс и при исключении в обработке.
```

```java
// Из коллекции
Stream<String> s1 = list.stream();

// Из массива
Stream<String> s2 = Arrays.stream(array);
Stream<String> s3 = Stream.of("a", "b", "c");

// Из значений
Stream<String> s4 = Stream.of("one", "two");
Stream<String> s5 = Stream.empty();

// Генерация
Stream<Double> s6 = Stream.generate(Math::random).limit(10);
Stream<Integer> s7 = Stream.iterate(0, n -> n + 2).limit(3); // 0, 2, 4


// Из локального UTF-8 файла, в методе с throws IOException
try (Stream<String> lines = Files.lines(Paths.get("data.txt"), StandardCharsets.UTF_8)) {
    lines.forEachOrdered(System.out::println);
}

// Из строки: chars() даёт кодовые единицы UTF-16
IntStream chars = "hello".chars();
// codePoints() объединяет корректные суррогатные пары
IntStream points = "hello".codePoints();

// Из Map
Stream<Map.Entry<String, Integer>> entries = map.entrySet().stream();

// Optional.stream() добавили только в Java 9.
```

В Java 9 появилась перегрузка с условием продолжения. Она проверяет и начальное значение. Если условие ложно для seed, поток пуст.

```java
// Java 9+
Stream<Integer> finite = Stream.iterate(0, n -> n < 6, n -> n + 2); // 0, 2, 4
```

## Q31. (!) Какие ключевые классы входят в новый `Date/Time API`?

```text
Java 8. Нужно представить день рождения 1990-03-15, ежедневное время
напоминания 12:00 без даты, старт звонка ровно в 12:00Z 12.04.2026,
таймаут 30 секунд и срок в 1 календарный месяц. Для будущих звонков
также нужно хранить Europe/Moscow и местное время. Как выбрать типы?
```

`Java 8` представила пакет `java.time` (JSR 310) – замену устаревших `java.util.Date` и `Calendar`. Старый API критиковали за три вещи: классы изменяемые (а значит, небезопасны в многопоточности), `Date` представляет момент, а старые методы разбирают его на календарные компоненты с историческими соглашениями, в том числе нулевым номером января. В новом API эти проблемы решены: основные типы значений из таблицы и `DateTimeFormatter` неизменяемы и потокобезопасны, а ответственность разделена между специализированными типами – отдельно дата, отдельно время, отдельно зона.

| Класс | Описание | Пример |
|-------|----------|--------|
| `LocalDate` | Дата без времени | `2026-04-12` |
| `LocalTime` | Время без даты | `14:30:15` |
| `LocalDateTime` | Дата + время (без зоны) | `2026-04-12T14:30:15` |
| `ZonedDateTime` | Дата + время + временная зона | `2026-04-12T14:30+03:00[Europe/Moscow]` |
| `OffsetDateTime` | Дата + время + смещение UTC | `2026-04-12T14:30+03:00` |
| `Instant` | Момент на timeline (UTC) | Timestamp |
| `Duration` | Промежуток (часы, минуты, секунды) | `PT2H30M` |
| `Period` | Промежуток (годы, месяцы, дни) | `P1Y2M3D` |
| `DateTimeFormatter` | Форматирование/парсинг | `dd.MM.yyyy` |
| `ZoneId` | Временная зона | `Europe/Moscow` |

```java
// Создание
LocalDate today = LocalDate.of(2026, 4, 12);
LocalDate birthday = LocalDate.of(1990, Month.MARCH, 15);
LocalTime noon = LocalTime.of(12, 0);
LocalDateTime meeting = LocalDateTime.of(today, noon);
ZonedDateTime zoned = meeting.atZone(ZoneId.of("Europe/Moscow"));
Instant instant = zoned.toInstant();

// Операции (неизменяемые — возвращают новый объект)
LocalDate nextWeek = today.plusWeeks(1);
LocalDate lastMonth = today.minusMonths(1);
Period age = Period.between(birthday, today);
long daysBetween = ChronoUnit.DAYS.between(birthday, today);

// Форматирование
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm", Locale.ROOT);
String formatted = meeting.format(formatter); // "12.04.2026 12:00"
LocalDateTime parsed = LocalDateTime.parse("12.04.2026 12:00", formatter);

// Конвертация из legacy
Instant fromDate = new Date(0).toInstant();
LocalDateTime fromLegacy = LocalDateTime.ofInstant(fromDate, ZoneOffset.UTC);
```

Для звонка, заданного как момент, подойдёт `Instant.parse("2026-04-12T12:00:00Z")`. Для расписания будущих звонков важно хранить местное время и правила зоны, а при расчёте отдельных запусков определять дату и смещение. `Duration.ofSeconds(30)` задаёт таймаут, `Period.ofMonths(1)` задаёт календарный срок.

## Q32. В чём разница между `LocalDateTime` и `ZonedDateTime`?

```java
// Java 8. Правила зон на 2026-04-12: Москва +03:00, Токио +09:00.
// Сравните конвертацию зоны и повторное применение тех же местных часов.
LocalDateTime local = LocalDateTime.of(2026, 4, 12, 15, 0);
ZonedDateTime moscow = local.atZone(ZoneId.of("Europe/Moscow"));
ZonedDateTime converted = moscow.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
ZonedDateTime attached = local.atZone(ZoneId.of("Asia/Tokyo"));
```

Разница в одном – знает ли объект о временной зоне. `LocalDateTime` хранит «стенные часы» («15:00 12 апреля») без привязки к зоне: это значение неоднозначно во времени, потому что 15:00 в Москве и 15:00 в Токио – разные моменты. `ZonedDateTime` хранит `ZoneId` и выбранное смещение `ZoneOffset`, поэтому однозначно задаёт точку на мировой шкале времени, корректно учитывает переходы на летнее время и позволяет пересчитывать одно и то же мгновение между зонами.

| | `LocalDateTime` | `ZonedDateTime` |
|---|---|---|
| Временная зона | Нет | Есть (`ZoneId`) |
| Использование | Локальные расписания и значения без зоны | Моменты с правилами зоны, конвертация зон |
| Сравнение | По местной дате и времени | По моменту через `isEqual()` или `toInstant()` |

```java
// LocalDateTime — не знает о зоне
LocalDateTime local = LocalDateTime.of(2026, 4, 12, 15, 0);

// ZonedDateTime — привязан к зоне
ZonedDateTime moscow = local.atZone(ZoneId.of("Europe/Moscow"));
ZonedDateTime tokyo = moscow.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
// moscow: 2026-04-12T15:00+03:00[Europe/Moscow]
// tokyo:  2026-04-12T21:00+09:00[Asia/Tokyo]

// Instant — для хранения в БД и передачи по API
Instant instant = moscow.toInstant(); // UTC момент
```

**Правило**: тип выбирают по смыслу данных. Для однозначного момента подходят `Instant` и значения с зоной или смещением. `LocalDateTime` подходит для локального расписания и данных, где зона задана отдельным контрактом; сам по себе он не задаёт момент на временной шкале.

Во вводной `converted` показывает `21:00+09:00` и сохраняет момент Москвы. `attached` показывает `15:00+09:00` и задаёт другой момент. При DST-разрыве `atZone` сдвигает местное время вперёд на длину разрыва. При перекрытии он по умолчанию использует более раннее смещение. Если правила продукта требуют иной политики, задайте её явно, например через `withLaterOffsetAtOverlap()` для второго вхождения.

## Q33. Чем `Duration` отличается от `Period`?

```java
// Java 8. В Europe/Berlin 29.03.2026 часы переходят
// с 02:00 (+01:00) на 03:00 (+02:00). Старт: 28.03 в 12:00.
ZonedDateTime start = ZonedDateTime.of(2026, 3, 28, 12, 0, 0, 0,
    ZoneId.of("Europe/Berlin"));
ZonedDateTime a = start.plus(Period.ofDays(1));
ZonedDateTime b = start.plus(Duration.ofDays(1));
// Сравните местное время и часы между start и каждым результатом.
```

Оба представляют промежуток, но в разных «единицах мышления». `Duration` – это машинное время: точное количество секунд и наносекунд, длительность на временной шкале можно получить между двумя `Instant`. `Period` – это календарное время: годы, месяцы, дни, работает с `LocalDate`. Разница не косметическая: в `Period` «1 месяц» может быть 28, 30 или 31 днём, а из-за перехода на летнее время сутки бывают не ровно 24 часа. Поэтому для измерения «сколько прошло» берут `Duration`, а для «сколько календарных дней/лет» – `Period`.

| | `Duration` | `Period` |
|---|---|---|
| Единицы | Секунды + наносекунды | Годы + месяцы + дни |
| Точность | Точная (абсолютная длительность) | Календарная (относительная) |
| Применение | Длительности и таймауты | Возраст и календарные сроки |

```java
// Измерение времени работы через монотонный счётчик
long start = System.nanoTime();
doWork();
Duration elapsed = Duration.ofNanos(System.nanoTime() - start);
System.out.println("Выполнено за: " + elapsed.toMillis() + " мс");

// Period — для календарных промежутков
LocalDate birth = LocalDate.of(1990, 3, 15);
Period age = Period.between(birth, LocalDate.of(2026, 4, 12));
System.out.println("Возраст: " + age.getYears() + " лет, " + age.getMonths() + " мес.");

// Duration: можно создать из часов, минут
Duration timeout = Duration.ofSeconds(30);
Duration longRun = Duration.ofHours(2).plusMinutes(30);
```

Во вводной `Period.ofDays(1)` приводит к `2026-03-29T12:00+02:00`, на шкале времени прошло 23 часа. `Duration.ofDays(1)` прибавляет ровно 24 часа и даёт `2026-03-29T13:00+02:00`. Для измерения времени выполнения подойдёт разность `System.nanoTime()`, поскольку она не зависит от корректировки календарных часов.

## Q34. (!) Что такое `CompletableFuture` и чем он лучше `Future`?

```java
// Java 8. source ещё не завершён; ниже нет get() и join().
// main регистрирует действие, затем сам завершает source успешно.
CompletableFuture<Integer> source = new CompletableFuture<>();
CompletableFuture<Integer> derived = source.thenApply(n -> n * 2);
source.complete(21);
// Обязателен ли отдельный executor? В чём отличие от Future.get()?
```

У `Future.get()` ожидание блокирует вызвавший поток, пока задача не завершится. `CompletableFuture<T>` реализует и `Future<T>`, и `CompletionStage<T>`. Он позволяет зарегистрировать зависимое действие и продолжить работу, а `get()` и `join()` при необходимости всё ещё ждут результат.

Что он добавляет к `Future`:
- **Неблокирующие цепочки** — `thenApply`, `thenCompose`, `thenAccept` навешивают следующий шаг на готовность предыдущего;
- **Комбинирование нескольких стадий.** Статические `allOf` и `anyOf` принимают `CompletableFuture`. `thenCombine` принимает второй вход типа `CompletionStage`. Обычный `FutureTask` сам по себе этим контрактам не соответствует. `allOf` даёт барьер с типом `Void`. Сбор значений показан в [Q35](#q35-как-комбинировать-несколько-completablefuture).
- **Обработку ошибок прямо в цепочке** — `exceptionally`, `handle` вместо `try/catch` вокруг `get()`;
- **Ручное завершение** — `complete`, `completeExceptionally` позволяют закрыть future извне (полезно для адаптации callback-API).

| | `Future` | `CompletableFuture` |
|---|---|---|
| Получение результата | `get()` ждёт незавершённую задачу | `get()`/`join()` ждут, стадии регистрируют продолжения |
| Цепочки | Нет | Да |
| Комбинирование | Нет | `allOf`, `anyOf`, `thenCombine` |
| Обработка ошибок | `try/catch` на `get()` | `exceptionally`, `handle` |
| Ручное завершение | Нет | `complete()` |

```java
// Асинхронная локальная задача на executor вызывающего кода
ExecutorService worker = Executors.newSingleThreadExecutor();
try {
    CompletableFuture<String> future = CompletableFuture
        .supplyAsync(() -> " Ada ", worker)
        .thenApply(String::trim);
    System.out.println(future.join()); // Ada
} finally {
    worker.shutdown();
}

// Комбинирование двух future
CompletableFuture<String> nameFuture = fetchNameAsync(userId);
CompletableFuture<String> emailFuture = fetchEmailAsync(userId);

CompletableFuture<UserInfo> combined = nameFuture
    .thenCombine(emailFuture, (name, email) -> new UserInfo(name, email));

// Ожидание всех
CompletableFuture<Void> all = CompletableFuture.allOf(
    task1, task2, task3
);
all.thenRun(() -> System.out.println("Все задачи завершились успешно"));
```

Подробнее об асинхронности — в [вопросах по Java Concurrency](java-concurrency-interview.md).

Во вводной `thenApply` регистрируется без ожидания, отдельный executor не нужен. Зависимое действие без суффикса Async может выполниться в потоке, завершающем исходную стадию, либо в другом потоке, участвующем в завершении. Для Async-перегрузок можно передать `Executor`. Методы без явного executor в Java 8 используют `ForkJoinPool.commonPool()`, а при параллелизме меньше двух создают отдельный поток на задачу.

## Q35. Как комбинировать несколько `CompletableFuture`?

```text
Java 8. findUser(id) возвращает CompletableFuture<User>.
Только после успешного поиска можно получить user.id и запустить
findOrders(user.id), возвращающий CompletableFuture<List<Order>>.
Цепочка заказов должна вернуть CompletableFuture<List<Order>>.
Цена и скидка уже запущены независимо, для расчёта нужны оба значения.
Оба зеркала ещё не завершены при регистрации гонки. Одно завершится
после регистрации, пока второе ещё ждёт. Нужен первый наблюдённый
исход, включая ошибку. Как скомпоновать стадии?
```

Выбор метода зависит от того, как связаны задачи. Если вторая задача **зависит** от результата первой (нужно сначала найти пользователя, потом его заказы) – это последовательная цепочка через `thenCompose`. Если задачи **независимы** и нужно дождаться обеих и объединить результаты – это `thenCombine` (для двух) или `allOf` (для многих). В гонке на ещё незавершённых входах `anyOf` переносит исход первого завершения, которое получил агрегат. Ошибка тоже считается завершением.

```java
// Запрос заказов начинается после успешного поиска пользователя
CompletableFuture<List<Order>> ordersFuture = findUser(userId)
    .thenCompose(user -> findOrders(user.getId()));

// thenCombine объединяет результаты двух уже запущенных задач
CompletableFuture<Double> priceFuture = getPrice(productId);
CompletableFuture<Double> discountFuture = getDiscount(userId);
CompletableFuture<Double> finalPrice = priceFuture
    .thenCombine(discountFuture, (price, discount) -> price * (1 - discount));

// allOf — ждать завершения всех
List<CompletableFuture<String>> futures = urls.stream()
    .map(url -> CompletableFuture.supplyAsync(() -> fetch(url)))
    .collect(Collectors.toList());

CompletableFuture<List<String>> allResults = CompletableFuture
    .allOf(futures.toArray(new CompletableFuture[0]))
    .thenApply(v -> futures.stream()
        .map(CompletableFuture::join)
        .collect(Collectors.toList()));

// Регистрация на двух незавершённых зеркалах
CompletableFuture<String> late = new CompletableFuture<>();
CompletableFuture<String> early = new CompletableFuture<>();
CompletableFuture<Object> first = CompletableFuture.anyOf(late, early);

early.completeExceptionally(new IllegalStateException("early"));
assert first.isCompletedExceptionally();
assert !late.isDone();

late.complete("late");
try {
    first.join();
    throw new AssertionError("Expected mirror failure");
} catch (CompletionException e) {
    assert e.getCause() instanceof IllegalStateException;
    assert "early".equals(e.getCause().getMessage());
}
```

**Разница `thenApply` vs `thenCompose`:**
- `thenApply(Function<T, U>)` — аналог `map`: T → U
- `thenCompose(Function<T, CompletionStage<U>>)` – аналог `flatMap`: T → CF<U>

`thenCompose` запускает функцию для успешного результата и связывает итог с возвращённой стадией. `thenCombine` ждёт успеха обоих входов и сам не запускает их. `allOf` завершается после всех входов с типом `Void`, а при ошибке хотя бы одного входа завершается ошибочно. Значения берут из исходных стадий после успешного барьера. `anyOf` переносит первый наблюдённый исход с типом `Object`, без автоматической отмены остальных и без гарантии первого успеха.

В примере ошибка завершает агрегат ещё до успеха второго зеркала. Включите `-ea`, чтобы проверить причину и состояние обеих стадий. При одновременном завершении наблюдаемый исход определяет гонка доставки. Для контрпримера перенесите только регистрацию `anyOf(late, early)` за оба вызова завершения и уберите проверки раннего состояния. На OpenJDK 8u для двух уже готовых входов в этом порядке `join()` вернёт `"late"`, хотя ошибка произошла раньше. Исторический порядок требует отдельно фиксировать исходы при завершении стадий.

## Q36. Как обрабатывать исключения в `CompletableFuture`?

```java
// Java 8. Успех с null допустим. В рассмотренном запуске
// исходная стадия завершается указанным исключением.
CompletableFuture<String> original = new CompletableFuture<>();
CompletableFuture<String> logged = original.whenComplete((value, error) -> {
    if (error != null) System.out.println(error.getMessage());
});
CompletableFuture<String> recovered = original.exceptionally(error -> "fallback");
original.completeExceptionally(new IllegalStateException("offline"));
// Каков исход каждой из трёх стадий?
```

Исключение внутри уже запущенной стадии приводит к её ошибочному завершению. Его видят зависимые стадии и явные обработчики. При чтении `get()` обычно оборачивает ошибку в `ExecutionException`, а `join()` в `CompletionException`. Отмена имеет собственный исход с `CancellationException`.

- `exceptionally` — перехватывает **только** ошибку и подставляет fallback-значение; при успехе не вызывается. Аналог `catch`.
- `handle` – вызывается **всегда** и получает пару `(результат, ошибка)`, при успешном результате `null` оба аргумента равны `null`; признак ошибки проверяют через `ex != null`; может вернуть новое значение. Аналог `try/catch/finally` с возвратом.
- `whenComplete` – вызывается при успехе и ошибке; предназначен для побочного эффекта. При нормальном завершении обработчика исход сохраняется, но исключение из обработчика после успеха превращает зависимую стадию в ошибочную. Если исходная стадия уже ошибочна и обработчик тоже бросает исключение, сохраняется исходная ошибка.

```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> riskyOperation())

    // exceptionally — обработка только ошибок
    .exceptionally(ex -> {
        log.error("Ошибка: {}", ex.getMessage());
        return "fallback";
    });

// handle — обработка и результата, и ошибки
CompletableFuture<String> handled = CompletableFuture
    .supplyAsync(() -> riskyOperation())
    .handle((result, ex) -> {
        if (ex != null) {
            return "error: " + ex.getMessage();
        }
        return "success: " + result;
    });

// whenComplete наблюдает исход и сохраняет его, если callback завершился нормально
CompletableFuture<String> logged = CompletableFuture
    .supplyAsync(() -> riskyOperation())
    .whenComplete((result, ex) -> {
        if (ex != null) {
            log.error("Failed", ex);
        } else {
            log.info("Result: {}", result);
        }
    });
```

| Метод | Меняет результат | Получает ошибку | Получает результат |
|-------|-----------------|-----------------|-------------------|
| `exceptionally` | Да (при ошибке) | Да | Нет |
| `handle` | Да | Да | Да |
| `whenComplete` | Не подменяет исход при нормальном завершении callback | Да | Да |

Во вводной `original` и `logged` завершаются ошибочно с исходной причиной `offline`. `recovered` завершается успешно со значением `fallback`. Сообщение `offline` выводится из `whenComplete` один раз. Порядок исполнения двух независимых continuation выбирать по порядку их регистрации нельзя.

## Q37. Как обработать `checked`-исключения в лямбдах и `Stream`?

```java
// Java 8. URL::new может бросить MalformedURLException.
// Нужно либо вернуть все разобранные URL, либо остановить сбор
// с исходной причиной ошибки. Сетевых обращений нет.
List<String> paths = Arrays.asList("https://example.invalid", "not-a-url");
List<URL> urls = paths.stream().map(URL::new).collect(Collectors.toList());
// Скомпилируется ли эта форма для целевого типа Function?
```

Корень проблемы: методы стандартных интерфейсов (`Function.apply`, `Consumer.accept` и т.д.) в сигнатуре **не объявляют** `throws`. Поэтому лямбда, тело которой бросает checked-исключение (`new URL()` → `MalformedURLException`), не компилируется – её сигнатура не совпадает с целевым типом. Для требования из вводной можно поймать исключение и передать причину через `UncheckedIOException`. Другие контракты допускают явное значение ошибки или заранее выполненное преобразование вне `Stream`. `MalformedURLException` уже является `IOException`.

```java
// Подход 1: try-catch внутри лямбды
List<URL> urls = paths.stream()
    .map(path -> {
        try {
            return new URL(path);
        } catch (MalformedURLException e) {
            throw new UncheckedIOException(e);
        }
    })
    .collect(Collectors.toList());

// Подход 2: вспомогательный метод-обёртка
@FunctionalInterface
interface ThrowingFunction<T, R> {
    R apply(T t) throws IOException;
}

static <T, R> Function<T, R> unchecked(ThrowingFunction<T, R> f) {
    return t -> {
        try {
            return f.apply(t);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    };
}

// Использование
List<URL> urls = paths.stream()
    .map(unchecked(URL::new))
    .collect(Collectors.toList());

// Подход 3: Vavr Try для другого контракта, где ошибки пропускают
List<URL> urls = paths.stream()
    .map(path -> Try.of(() -> new URL(path)))
    .filter(Try::isSuccess)
    .map(Try::get)
    .collect(Collectors.toList());
```

Нужный для вводной вариант прерывает терминальную сборку на строке `not-a-url`, сохранив `MalformedURLException` как причину `UncheckedIOException`. Фильтрация неуспешных `Try` меняет контракт и подходит, только если частичный результат и пропуск ошибок допустимы.

## Q38. Какие типичные ошибки допускают при работе со `Stream API`?

```java
// Java 8. Конечный ordered List, параллельный режим.
// Требуются все преобразованные строки в encounter order.
List<String> names = Arrays.asList("Ada", "Bob", "Cara");
List<String> out = new ArrayList<>();
names.parallelStream()
    .map(s -> s.toUpperCase(Locale.ROOT))
    .forEach(out::add);
// Какие гарантии отсутствуют и как их получить?
```

Почти все ошибки растут из непонимания природы стрима: промежуточные операции ленивы, экземпляр потока одноразовый, а функции внутри должны соблюдать non-interference и обычно быть stateless. Самые частые промахи:

**1. Повторное использование стрима:**
```java
Stream<String> stream = list.stream();
stream.forEach(System.out::println);
stream.count(); // IllegalStateException!
```

**2. Мутация внешнего состояния:**
```java
// ❌ Не потокобезопасно
List<String> result = new ArrayList<>();
names.parallelStream().forEach(result::add);

// ✅ Использовать collect
List<String> collected = names.parallelStream().collect(Collectors.toList());
```

**3. Бесконечный стрим без limit:**
```java
// ❌ Зависнет
// Stream.generate(Math::random).forEach(System.out::println);

// ✅ Ограничить
Stream.generate(Math::random).limit(10).forEach(System.out::println);
```

**4. Побочные эффекты в промежуточных операциях:**
```java
// ❌ peek для бизнес-логики
stream.peek(item -> sendToKafka(item)).collect(toList());

// ✅ forEach для побочных эффектов
list.forEach(item -> sendToKafka(item));
```

**5. Упрощение при гарантированно непустом списке и ненулевом первом элементе:**
```java
// ❌ Излишне для одного элемента
Optional<String> first = Arrays.asList("one").stream().findFirst();

// ✅ Проще
String firstValue = list.get(0);
```

Подробнее о типичных ошибках и best practices — в [вопросах по Stream API](java-stream-interview.md).

Во вводной есть два независимых риска: гонка при добавлении в общий `ArrayList` и отсутствие гарантии encounter order у параллельного `forEach`. `collect(Collectors.toList())` собирает значения по правилам ordered reduction и не требует общего внешнего списка.

## Q39. (!) Как написать собственный `Collector`?

```text
Java 8. В ordered parallel stream записи идут как (b, 2), (a, 1),
(b, 3), (c, 4). Нужна Map<String, Integer> с порядком первого появления
ключей и последним значением для повторов. Изменения через результат
запрещены, аккумуляторы по разделам независимы. Как построить Collector?
```

Свой коллектор нужен редко — сначала проверьте, не решается ли задача комбинацией готовых `Collectors`. Но если нужен, `Collector<T, A, R>` описывается тремя типами (`T` — элемент стрима, `A` — промежуточный аккумулятор, `R` — итоговый результат) и четырьмя функциями: **supplier** создаёт пустой аккумулятор, **accumulator** добавляет в него элемент, **combiner** сливает два аккумулятора (нужен для параллельных стримов), **finisher** превращает аккумулятор в результат. Проще всего собрать его через `Collector.of()`.

```java
// Результат: немодифицируемое представление приватного LinkedHashMap
Collector<Map.Entry<String, Integer>, LinkedHashMap<String, Integer>, Map<String, Integer>>
    toLinkedMap = Collector.of(
        LinkedHashMap::new,                          // supplier — создаём аккумулятор
        (map, e) -> map.put(e.getKey(), e.getValue()), // accumulator — добавляем элемент
        (left, right) -> { left.putAll(right); return left; }, // combiner — merge (parallel)
        Collections::unmodifiableMap                 // finisher возвращает обёртку
    );

// Использование
Map<String, Integer> result = Stream.<Map.Entry<String, Integer>>of(
    new AbstractMap.SimpleImmutableEntry<>("b", 2),
    new AbstractMap.SimpleImmutableEntry<>("a", 1),
    new AbstractMap.SimpleImmutableEntry<>("b", 3),
    new AbstractMap.SimpleImmutableEntry<>("c", 4)
).parallel().collect(toLinkedMap);
// При обходе записей: b=3, a=1, c=4

// Практичный пример: статистика по словам
class WordStat {
    final String word;
    final long count;
    final double avgLength;
    WordStat(String word, long count, double avgLength) {
        this.word = word;
        this.count = count;
        this.avgLength = avgLength;
    }
}

Collector<String, ?, WordStat> wordStatCollector = Collector.of(
    () -> new long[]{0L, 0L}, // [count, totalLength]
    (acc, s)  -> { acc[0]++; acc[1] += s.length(); },
    (a, b)    -> new long[]{a[0] + b[0], a[1] + b[1]},
    acc       -> new WordStat("result", acc[0], acc[0] > 0 ? (double) acc[1] / acc[0] : 0)
);

WordStat stat = Stream.of("hello", "world", "java").collect(wordStatCollector);
// stat.count == 3; stat.avgLength — средняя длина
```

**Характеристики `Collector`** — подсказки для оптимизации, особенно в параллельном режиме:
- `CONCURRENT` – один аккумулятор потокобезопасен и может наполняться несколькими потоками сразу при подходящем порядке потока; корректный combiner всё равно входит в контракт;
- `UNORDERED` — порядок элементов в результате не важен, что снимает ограничения при параллельной сборке;
- `IDENTITY_FINISH` указывает, что finisher тождественный и может быть пропущен. С `Collections::unmodifiableMap` эту характеристику указывать нельзя.

```java
// Простой вариант: через существующие коллекторы
Collector<String, ?, Map<Integer, List<String>>> byLength =
    Collectors.groupingBy(String::length, Collectors.toList());

// Downstream collector — вложенная агрегация
Map<Integer, Long> countByLength = words.stream()
    .collect(Collectors.groupingBy(String::length, Collectors.counting()));
```

Пустой аккумулятор должен быть нейтральным для combiner, а разные способы разбиения входа должны давать эквивалентный результат. Во вводной левый раздел предшествует правому в encounter order. `putAll` выбирает значение из правого раздела при конфликте, а существующая позиция ключа в обычном insertion-order `LinkedHashMap` остаётся прежней. Finisher создаёт немодифицируемое представление приватного аккумулятора. Его нельзя безопасно публиковать как снимок, если где-то сохраняется право изменять исходную карту.

## Q40. Какие типы `Method Reference` существуют и чем отличаются?

```java
// Java 8. Сравните момент, когда выбирается получатель concat,
// и два целевых типа для одной записи ArrayList::new.
String prefix = "Hi, ";
Function<String, String> bound = prefix::concat;
BiFunction<String, String, String> unbound = String::concat;
Supplier<ArrayList<String>> empty = ArrayList::new;
Function<Integer, ArrayList<String>> sized = ArrayList::new;
```

Ссылка на метод — сокращённый синтаксис лямбды, когда лямбда лишь вызывает существующий метод. Четыре типа:

```java
// Тип 1: Ссылка на статический метод (ClassName::staticMethod)
Function<String, Integer> parseInt = Integer::parseInt;
// эквивалент: s -> Integer.parseInt(s)
List<Integer> nums = Stream.of("1", "2", "3").map(Integer::parseInt).collect(Collectors.toList());

// Тип 2: Ссылка на метод экземпляра конкретного объекта (object::instanceMethod)
String prefix = "Hello, ";
Function<String, String> greet = prefix::concat;
// эквивалент: s -> prefix.concat(s)
List<String> names = Arrays.asList("Ada", "Bob");
List<String> greetings = names.stream().map(prefix::concat).collect(Collectors.toList());

// Тип 3: Ссылка на метод экземпляра произвольного объекта (ClassName::instanceMethod)
Function<String, String> lower = String::toLowerCase;
// эквивалент: s -> s.toLowerCase()
// Первый параметр лямбды становится receiver-объектом
Comparator<String> byLength = Comparator.comparing(String::length);

// Тип 4: Ссылка на конструктор (ClassName::new)
Supplier<ArrayList<String>> listFactory = ArrayList::new;
// эквивалент: () -> new ArrayList<>()
Function<Integer, ArrayList<String>> sized = ArrayList::new;
// эквивалент: n -> new ArrayList<>(n)
```

**Таблица соответствия:**

| Тип | Синтаксис | Эквивалентная лямбда | Пример |
|---|---|---|---|
| Статический метод | `Class::method` | `(args) -> Class.method(args)` | `Integer::parseInt` |
| Метод объекта (bound) | `obj::method` | `(args) -> obj.method(args)` при стабильном ненулевом получателе | `System.out::println` |
| Метод объекта (unbound) | `Class::method` | `(obj, args) -> obj.method(args)` | `String::toLowerCase` |
| Конструктор | `Class::new` | `(args) -> new Class(args)` | `ArrayList::new` |

У `System.out::println` получатель фиксируется при создании ссылки. Лямбда `s -> System.out.println(s)` читает поле при каждом вызове. Если между созданием и вызовом заменить `System.out` через `System.setOut`, строки попадут в разные потоки вывода. При `prefix == null` ссылка `prefix::concat` бросает `NullPointerException` при создании, а лямбда `s -> prefix.concat(s)` бросает его при вызове.

**Выбор между ссылкой на метод и лямбдой**
```java
// ✅ Method reference — лаконичнее, когда параметры просто пробрасываются
Stream.of(" a ", " ").map(String::trim).filter(String::isEmpty);

// ✅ Лямбда — нужна дополнительная логика
Stream.of(" JAVA ").map(s -> s.trim().toLowerCase(Locale.ROOT))
    .filter(s -> s.length() > 3);
```

Во вводной `bound.apply("Ada")` и `unbound.apply("Hi, ", "Ada")` возвращают `Hi, Ada`. В `bound` получатель известен при создании ссылки, в `unbound` приходит первым аргументом. Целевой тип `Supplier` выбирает конструктор без аргументов, а `Function<Integer, ...>` выбирает конструктор с начальной ёмкостью.

## Q41. Как правильно использовать `Optional` и каких антипаттернов избегать?

```text
Java 8. findUser(id) возвращает Optional<User>; user.getEmail() возвращает
String или null, адрес должен содержать @. Если адрес отсутствует или
не проходит фильтр, вызвать генерацию резерва ровно один раз. Если адрес
годится, генератор не должен запускаться. Как собрать цепочку?
```

`Optional<T>` (Java 8) – контейнер, который явно выражает возможное отсутствие значения. Основной сценарий применения заключается в **возвращаемых значениях методов**. Формат хранения и входные параметры выбирают по отдельному контракту.

```java
// ✅ Правильное использование — цепочка трансформаций
Optional<String> email = userRepo.findById(userId)    // Optional<User>
    .map(User::getEmail)                               // Optional<String>
    .filter(e -> e.contains("@"))                     // фильтрация
    .map(e -> e.toLowerCase(Locale.ROOT));             // если контракт разрешает

// ✅ Безопасное извлечение с дефолтом
String emailStr = email.orElse("unknown@example.com");

// ✅ orElseGet — вычисляется только при отсутствии (ленивый)
String computed = email.orElseGet(() -> generateDefaultEmail(userId));

// ✅ orElseThrow — бросить исключение если пусто
String required = email.orElseThrow(() -> new UserNotFoundException(userId));

// ✅ flatMap — когда метод сам возвращает Optional
Optional<Address> address = userRepo.findById(userId)
    .flatMap(User::getAddress); // User::getAddress возвращает Optional<Address>

// Optional.ifPresentOrElse() и Optional.or() появились в Java 9.
```

**Антипаттерны:**

```java
// Допустимая ветка, когда вместе с отправкой выполняются другие действия
if (email.isPresent()) {
    sendEmail(email.get());
}
// Для одного действия короче email.ifPresent(this::sendEmail).

// ObjectOutputStream завершится ошибкой при достижении ненулевого Optional
class User implements Serializable { Optional<String> email; }

// Учитывайте контракт метода, если параметр имеет тип Optional
void sendEmail(Optional<String> email) {} // лучше два метода или nullable

// ❌ Optional.get() без проверки — NoSuchElementException
String e = email.get(); // если пусто — исключение

// ❌ orElse с дорогим вычислением
String s = email.orElse(expensiveDefault()); // вычисляется ВСЕГДА
// ✅ Правильно:
String s = email.orElseGet(() -> expensiveDefault()); // только при отсутствии

// ❌ Optional<Optional<T>>
Optional<Optional<User>> nested = ...; // используй flatMap
```

Для вводной достаточно `findUser(id).map(User::getEmail).filter(e -> e.contains("@")).orElseGet(() -> generateDefaultEmail(id))`. `map` превращает возвращённый `null` в пустой контейнер. Приведение регистра допустимо только при таком контракте нормализации адреса.

## Q42. Когда выполняются операции Stream и как работает досрочная остановка?

```java
// OpenJDK 8, последовательный обход упорядоченного конечного списка.
// Сравните журнал до и после findFirst() и мысленно добавьте sorted()
// между filter и findFirst(). Входной список ещё не отсортирован.
Stream<String> pipeline = Arrays.asList("Bob", "Zoe", "Ada", "Al").stream()
    .filter(s -> { System.out.println(s); return s.length() == 3; });
Optional<String> first = pipeline.findFirst();
```

Вызов промежуточной операции, например `filter` или `map`, только строит следующий шаг цепочки. Обработка элементов начинается при терминальной операции. Досрочная операция может остановить обход раньше конца источника. Если после `filter` нужно отсортировать несортированный вход, `sorted` читает все оставшиеся элементы, прежде чем определить первый по новому порядку.

```java
// Демонстрация ленивости. Исходный список упорядочен.
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

Stream<String> pipeline = names.stream()
    .filter(s -> { System.out.println("filter: " + s); return s.length() > 3; })
    .map(s -> { System.out.println("map: " + s); return s.toUpperCase(Locale.ROOT); });

System.out.println("Pipeline создан — ещё ничего не выполнялось");
// filter и map ещё ничего не напечатали

String first = pipeline.findFirst().orElse(""); // ТЕПЕРЬ запускается
// Вывод:
// filter: Alice → map: Alice → findFirst вернёт ALICE
// В этой последовательной трассе OpenJDK Bob не проверяется
```

**Классификация операций:**

| Категория | Примеры | Характеристики |
|---|---|---|
| Промежуточные stateless | `filter`, `map`, `peek`, `flatMap` | Элементы независимы |
| Промежуточные stateful | `sorted`, `distinct`, `limit`, `skip` | Хранят состояние; `sorted` буферизует набор, а `limit` может остановиться досрочно |
| Терминальные | `collect`, `forEach`, `reduce`, `count`, `findFirst`, `anyMatch` | Запускают pipeline |

```java
// Short-circuit может завершить обход досрочно
boolean hasAdmin = users.stream()
    .filter(User::isActive)
    .anyMatch(User::isAdmin); // в последовательном обходе достаточно первого совпадения

long count = Stream.iterate(0, i -> i + 1) // бесконечный стрим
    .filter(i -> i % 2 == 0)
    .limit(1000)        // ограничивает число подходящих элементов для count
    .count();           // 1000

// Если предикат зависит только от длины, а преобразование длину сохраняет,
// ранний filter уменьшит число преобразований. Ниже строки только ASCII.
names.stream().map(s -> s.toUpperCase(Locale.ROOT))
    .filter(s -> s.length() > 3).collect(Collectors.toList());
names.stream().filter(s -> s.length() > 3)
    .map(s -> s.toUpperCase(Locale.ROOT)).collect(Collectors.toList());
```

В последовательной трассе OpenJDK 8 без сортировки журнал содержит только `Bob`. Если на свежем потоке поставить `sorted()` между `filter` и `findFirst`, журнал содержит `Bob`, `Zoe`, `Ada`, `Al`. Для проверки API сопоставьте результаты с порядком элементов на выходе фильтра и сортировки. Без сортировки первое подходящее имя равно `Bob`, с сортировкой равно `Ada`.

Encounter order определяет выбор `findFirst()`. Число вызовов предиката не входит в этот контракт. В параллельном потоке другие задачи могут начать обработку до досрочного завершения. У бесконечного источника нужно отдельно проверить, достижимо ли требуемое число совпадений.

---

## See also

- [Java Stream API](java-stream-interview.md) — углублённые вопросы по `Stream API`, `Collectors`, параллельные стримы
- [Java Collections](java-collections-interview.md) — коллекции и их взаимодействие со стримами
- [Java Concurrency](java-concurrency-interview.md) — многопоточность, `CompletableFuture`, `ForkJoinPool`
- [Java Core](java-core-interview.md) — базовые вопросы по Java, `Optional`, `Records`
- [Java Generics](java-generics-interview.md) — обобщения и `type inference` в Java 8+
- [OOP & Java](java-oop-interview.md) — функциональные интерфейсы как развитие ООП
- [Java 17-21](java-17-21-interview.md) — продолжение эволюции: `records`, `sealed`, `pattern matching`
- [Система типов Java](java-types-interview.md) — примитивы vs обёртки в стримах
- [Java String](java-string-interview.md) — работа со строками в `Stream API`
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — паттерны функционального программирования
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — `Spring WebFlux`, реактивное программирование как развитие идей Java 8
