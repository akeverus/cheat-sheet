---
title: "Вопросы на собеседовании: Stream API в Java"
description: "Комплексное руководство по Java Stream API: pipeline, lazy evaluation, collectors, parallel streams, reduce, flatMap, Optional, Gatherers и best practices"
tags:
  - interview
  - programming-languages
  - java-stream-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Stream API"
  - "Java Stream interview"
  - "Java Stream собеседование"
prerequisites: []
next: []
updated: "2026-05-20"
---
# Вопросы на собеседовании: Stream API в Java

Комплексное руководство по вопросам собеседования на тему `Java Stream API` — от базовых концепций pipeline и lazy evaluation до продвинутых `Collectors`, `parallel streams`, `Gatherers` (Java 22+) и типичных ловушек.

## Полезные ссылки

### Официальная документация

- [Java Stream API (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/Stream.html) — основной Javadoc
- [Package java.util.stream](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/package-summary.html) — обзор пакета и гайд по stream operations
- [Collectors (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/Collectors.html) — все встроенные коллекторы
- [JEP 461: Stream Gatherers](https://openjdk.org/jeps/461) — Gatherers API (preview Java 22, finalized Java 24)

- [JEP 485 и история Gatherers](https://openjdk.org/jeps/485)
- [Gatherers (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Gatherers.html)
- [Collector (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Collector.html)
- [ForkJoinPool (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/ForkJoinPool.html)

### Baeldung

- [The Java Stream API Tutorial — Baeldung](https://www.baeldung.com/java-8-streams) — полное руководство по Stream API
- [Functional Programming in Java — Baeldung](https://www.baeldung.com/java-functional-programming) — функциональное программирование в Java
- [Functional Interfaces in Java — Baeldung](https://www.baeldung.com/java-8-functional-interfaces) — функциональные интерфейсы Java 8
- [Lambda Expressions and Best Practices — Baeldung](https://www.baeldung.com/java-8-lambda-expressions-tips) — советы и лучшие практики лямбд

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Stream API**
- [Q1. Что такое `Stream API` и чем он отличается от `Collections`?](#q1)
- [Q2. Что такое stream pipeline и из каких частей он состоит?](#q2)
- [Q3. Что такое lazy evaluation в `Stream` и почему она важна?](#q3)
- [Q4. Какие способы создания `Stream` существуют?](#q4)

**Промежуточные операции**
- [Q5. В чём разница между intermediate и terminal операциями?](#q5)
- [Q6. Чем отличаются stateless и stateful промежуточные операции?](#q6)
- [Q7. Когда использовать `map`, `flatMap` и `filter`?](#q7)
- [Q8. Как работает `flatMap` и чем он отличается от `map`?](#q8)
- [Q9. В чём разница между `sorted`, `distinct`, `limit` и `skip`?](#q9)
- [Q10. Что такое short-circuit операции и зачем они нужны?](#q10)

**Терминальные операции и Collectors**
- [Q11. Как работает `collect` и зачем нужны `Collectors`?](#q11)
- [Q12. Как работают `groupingBy`, `partitioningBy` и `toMap`?](#q12)
- [Q13. Как использовать `Collectors.joining` и `Collectors.teeing`?](#q13)
- [Q14. В чём разница между `reduce` и `collect`?](#q14)
- [Q15. Как написать собственный `Collector`?](#q15)
- [Q16. Что такое `Optional` в контексте `Stream` и как его правильно использовать?](#q16)
- [Q17. Как работает `forEach` и в чём его ограничения?](#q17)

**Примитивные стримы**
- [Q18. Когда использовать `IntStream`, `LongStream`, `DoubleStream`?](#q18)
- [Q19. Как создать диапазон чисел и получить статистику?](#q19)

**Parallel Streams**
- [Q20. Когда стоит переходить на `parallelStream`?](#q20)
- [Q21. Какие риски и анти-паттерны есть у parallel streams?](#q21)
- [Q22. Как работает `ForkJoinPool` и можно ли использовать свой пул?](#q22)
- [Q23. Как encounter order влияет на parallel streams?](#q23)

**Stream ordering и характеристики**
- [Q24. Что такое encounter order и как он сохраняется в pipeline?](#q24)
- [Q25. Что такое `Spliterator` и какие характеристики у `Stream`?](#q25)

**Продвинутые паттерны**
- [Q26. Как использовать `Stream.iterate` и `Stream.generate`?](#q26)
- [Q27. Как комбинировать `Stream` с `Optional`?](#q27)
- [Q28. Как работает `mapMulti` (Java 16+)?](#q28)
- [Q29. Что такое `Gatherers` (Java 22+) и зачем они нужны?](#q29)
- [Q30. Какие встроенные `Gatherers` доступны?](#q30)

**Производительность и best practices**
- [Q31. Как избежать лишних аллокаций в `Stream`-цепочках?](#q31)
- [Q32. Как дебажить сложные `Stream`-пайплайны?](#q32)
- [Q33. Когда лучше отказаться от `Stream` в пользу обычного цикла?](#q33)
- [Q34. Как писать читабельный `Stream`-код в production?](#q34)
- [Q35. Какие типичные ошибки допускают при работе со `Stream`?](#q35)

**Современные возможности и детали**
- [Q36. Что даёт `Stream.gather()` и Gatherers API (Java 22+)?](#q36)
- [Q37. Как работает `Collectors.teeing()` (двойной сборщик)?](#q37)
- [Q38. В чём разница между `flatMap` и `mapMulti` (Java 16) и что с производительностью?](#q38)
- [Q39. Что такое `ForkJoinPool.commonPool()` и как использовать custom pool для параллельных стримов?](#q39)
- [Q40. Когда `peek()` уместен при отладке Stream, а когда нет?](#q40)
- [Q41. Как работают `Stream.takeWhile()` и `dropWhile()` (Java 9)?](#q41)
- [Q42. Что важно знать про primitive streams: `IntStream.range()`, `summaryStatistics()` и boxing overhead?](#q42)

---

<a id="q1"></a>

## Q1. Что такое `Stream API` и чем он отличается от `Collections`?

```java
// Java 16+. Два независимых варианта работы с одним списком.
var names = new ArrayList<>(List.of("ana", "maria", "leo"));
var pipeline = names.stream().filter(n -> n.length() > 3);
var result = pipeline.toList();
// Что останется в names? Можно ли повторить обход каждого объекта?
```

Список сохранит все три имени, а result будет содержать только `maria`. Из списка можно создать следующий поток, но использованный pipeline повторно обходить нельзя.

`Stream API` (Java 8+) – это декларативный способ обработки последовательностей данных через pipeline операций. Главное отличие от `Collections`: коллекция – это **структура хранения** данных, а `Stream` – это **описание вычислений** над ними. `Stream` передаёт элементы из источника по мере выполнения вычисления. Отдельные операции, например `sorted`, могут буферизовать данные. Фильтрация через Stream сама по себе не удаляет элементы из исходного списка.

Проще говоря: коллекция отвечает на вопрос «какие данные у меня есть», а стрим — «что я хочу с ними сделать».

Ключевые различия:

| Характеристика | `Collection` | `Stream` |
|---|---|---|
| Хранит данные | Да | Нет — вычисляет по требованию |
| Модифицирует источник | Зависит от коллекции и её API | Операции Stream не меняют источник сами по себе |
| Повторное использование | Сколько угодно | Только один раз |
| Итерация | Возможна внешняя (`for`, `iterator`) | Обычно внутренняя. `iterator()` и `spliterator()` позволяют управлять обходом вручную |
| Ленивость | Нет | Да — intermediate ops ленивые |
| Бесконечные данные | Нет | Да (`iterate`, `generate`) |

```java
// Collection — императивный подход
List<String> result = new ArrayList<>();
for (String name : names) {
    if (name.length() > 3) {
        result.add(name.toUpperCase());
    }
}

// Stream — декларативный подход
List<String> result = names.stream()
    .filter(name -> name.length() > 3)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .toList(); // Java 16+
```

<a id="q2"></a>

## Q2. Что такое stream pipeline и из каких частей он состоит?

```java
// Java 16+. Последовательный обход списка в порядке его элементов.
var result = List.of("alice", "bob", "charlie", "dave").stream()
    .filter(s -> s.length() > 3)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .limit(2)
    .toList();
// Какие роли у частей цепочки, что попадёт в result?
// Требует ли контракт Stream полной материализации между стадиями?
```

Stream pipeline включает **source** (источник), ноль или больше **intermediate operations** (промежуточных операций) и завершается одной **terminal operation** (терминальной операцией). Источник поставляет элементы, промежуточные шаги задают обработку, а терминальный запускает её и выдаёт результат.

```mermaid
flowchart LR
    A["List.of(alice, bob, charlie, dave)"] --> B["filter, map, limit"]
    B --> C["toList()"]
    style A fill:#e1f5fe
    style B fill:#fff3e0
    style C fill:#e8f5e9
```

Три правила, которые часто проверяют на собеседовании:
- Intermediate-операции **ленивые** — не выполняются до вызова terminal-операции. Без terminal-операции pipeline вообще не запустится.
- Terminal-операция потребляет Stream, поэтому повторно использовать его нельзя. Ресурсный Stream, например `Files.lines`, закрывают отдельно.
- По контракту результат содержит `ALICE` и `CHARLIE` в этом порядке. Контракт оставляет реализации выбор стратегии буферизации. В показанном последовательном примере OpenJDK совмещает обход со стадиями `filter` и `map`. `limit` позволяет остановиться досрочно. Между stateful-стадиями вроде `sorted` может потребоваться накопление входа, а в параллельном режиме части источника обрабатываются отдельно.

```java
// Трасса последовательного обхода в OpenJDK 26
List<String> result = List.of("alice", "bob", "charlie", "dave")
    .stream()
    .filter(s -> s.length() > 3)   // alice -> да, bob -> нет, charlie -> да
    .map(s -> s.toUpperCase(Locale.ROOT))       // alice -> ALICE, charlie -> CHARLIE
    .limit(2)                       // ALICE, CHARLIE — после 2-го элемента стоп
    .toList();
// Результат: ["ALICE", "CHARLIE"]
// "dave" вообще не обрабатывался — limit прервал pipeline
```

<a id="q3"></a>

## Q3. Что такое lazy evaluation в `Stream` и почему она важна?

```java
// Java 16+. Последовательный поток из упорядоченного списка.
var stream = List.of("ana", "maria").stream()
    .filter(name -> {
        System.out.println(name);
        return name.length() > 3;
    });
System.out.println("между шагами");
var result = stream.toList();
// Что гарантирует Stream API о вызовах предиката до toList()
// и о содержимом result после успешного завершения?
```

При построении цепочки предикат ещё не вызывается. После успешного `toList()` список `result` содержит только `maria`. В последовательном OpenJDK 26 этот пример печатает «между шагами», затем `ana` и `maria`. Трасса относится к показанной реализации. Контракт Stream разрешает пропускать вызовы промежуточных функций, когда реализация может доказать, что итоговый результат сохранится.

**Lazy evaluation** (ленивое вычисление) означает, что промежуточные операции `Stream` не выполняются сразу — вызов `filter` или `map` лишь записывает в pipeline «что нужно сделать», но не делает этого. Реальная работа начинается только при вызове терминальной операции, которая «протягивает» элементы через всю цепочку.

Зачем это нужно — три практических следствия:
- **Меньше лишней работы**: многие stateless-шаги выполняются поэлементно без промежуточных коллекций. Работа зависит от порядка операций: дорогой `map` до `filter` может выполниться и для элемента, который позже будет отброшен.
- **Short-circuit**: `findFirst`, `limit` и `anyMatch` могут прекратить обход до конца источника. При параллельной обработке другие задачи могут уже выполнять работу. Число и порядок вызовов промежуточных функций из результата не следуют.
- **Бесконечные стримы**: `Stream.iterate` / `Stream.generate` порождают бесконечную последовательность, а ленивость позволяет работать с ней — берём столько, сколько нужно, через `limit`.

```java
// Без терминальной операции — НИЧЕГО не выполнится
Stream<String> lazy = names.stream()
    .filter(n -> {
        System.out.println("filter: " + n); // Диагностический вывод при вызове предиката.
        return n.length() > 3;
    })
    .map(s -> s.toUpperCase(Locale.ROOT));
// pipeline создан, но ни один элемент не обработан

// Терминальная операция запускает выполнение
List<String> result = lazy.toList(); // Терминал вычисляет результат.
```

<a id="q4"></a>

## Q4. Какие способы создания `Stream` существуют?

```java
// Java 9+. data.txt существует и содержит строки OK, ERROR, OK.
int[] values = {4, 7, 9};
IntStream numbers = Arrays.stream(values, 1, 3);
Stream<Integer> sequence = Stream.iterate(1, n -> n < 8, n -> n * 2);
// Как получить поток строк файла и кто должен закрыть ресурс?
```

Источников много, но на практике почти всё сводится к четырём группам: из коллекции/массива, из фиксированного набора (`Stream.of`), генераторы бесконечных стримов (`iterate`, `generate`) и числовые диапазоны (`IntStream.range`). Остальное — частные случаи для строк, файлов и регулярных выражений.

| Способ | Пример | Особенности |
|---|---|---|
| Из коллекции | `list.stream()` | Самый частый вариант |
| Из массива | `Arrays.stream(arr)` | Поддерживает подмассив `(arr, from, to)` |
| Фабричный метод | `Stream.of("a", "b", "c")` | Для фиксированного набора |
| Пустой | `Stream.empty()` | Для null-safe возвратов |
| `iterate` | `Stream.iterate(0, n -> n + 2)` | Бесконечный, с seed |
| `iterate` (Java 9+) | `Stream.iterate(0, n -> n < 100, n -> n + 2)` | С предикатом завершения |
| `generate` | `Stream.generate(Math::random)` | Бесконечный, без seed |
| `IntStream.range` | `IntStream.range(0, 10)` | `[0, 10)` — не включая конец |
| `IntStream.rangeClosed` | `IntStream.rangeClosed(1, 10)` | `[1, 10]` — включая конец |
| Из строки | `"hello".chars()` | `IntStream` кодовых единиц UTF-16. Для кодовых точек есть `codePoints()` |
| Из файла | `Files.lines(path)` | Ленивое чтение по строкам |
| `Pattern.splitAsStream` | `pattern.splitAsStream(input)` | Ленивый split |
| Builder | `Stream.builder().add(x).build()` | Императивное создание |

```java
// Java 9+. Предикат задаёт границу независимо от числа шагов.
Stream.iterate(1, n -> n <= 100, n -> n * 2)
    .forEach(System.out::println); // 1, 2, 4, 8, 16, 32, 64

// Files.lines — ленивое чтение (try-with-resources обязательно!)
try (Stream<String> lines = Files.lines(Path.of("data.csv"))) {
    long errorCount = lines
        .filter(line -> line.contains("ERROR"))
        .count();
}
```

<a id="q5"></a>

## Q5. В чём разница между intermediate и terminal операциями?

```java
// Java 16+. Оба вызова работают с одной цепочкой.
var stream = List.of("a", "", "b").stream().filter(s -> !s.isEmpty());
long count = stream.count();
var result = stream.toList();
// Какие вызовы строят цепочку и что произойдёт со вторым терминалом?
```

Промежуточные операции преобразуют pipeline, терминальные потребляют его. Тип результата полезен как подсказка для `map` и `count`. Методы конфигурации вроде `parallel()` могут вернуть тот же поток, а терминальные `iterator()` и `spliterator()` передают обход вызывающему коду.

**Intermediate** (промежуточные) — возвращают новый `Stream`, поэтому их можно сцеплять. Они ленивые: ничего не вычисляют, пока не вызвана terminal-операция, — только описывают будущую работу.

**Terminal** (терминальные) – запускают выполнение всего pipeline и возвращают результат или дают побочный эффект. После terminal-операции `Stream` считается «использованным»: повторный обход запрещён. OpenJDK обнаруживает повтор в этом примере и бросает `IllegalStateException`. По контракту обнаружение повторного использования в общем случае может быть невозможным. Для второго обхода создайте новый Stream.

| Тип | Операции | Возвращает |
|---|---|---|
| Intermediate (stateless) | `filter`, `map`, `flatMap`, `peek`, `mapMulti` | `Stream<T>` |
| Intermediate (stateful) | `sorted`, `distinct`, `limit`, `skip` | `Stream<T>` |
| Terminal | `collect`, `toList`, `forEach`, `reduce`, `count` | Результат |
| Terminal (short-circuit) | `findFirst`, `findAny`, `anyMatch`, `allMatch`, `noneMatch` | Результат |

```java
Stream<String> stream = List.of("a", "b", "c").stream();

// Можно использовать только ОДНУ терминальную операцию
long count = stream.filter(s -> !s.isEmpty()).count();

// Повторное использование — IllegalStateException!
// stream.forEach(System.out::println); // Ошибка!
```

<a id="q6"></a>

## Q6. Чем отличаются stateless и stateful промежуточные операции?

```java
// Java 16+. Два независимых последовательных потока из генератора.
var a = Stream.generate(() -> 7).sorted().limit(5);
var b = Stream.generate(() -> 7).limit(5).sorted();
// Что произойдёт при вызове toList() отдельно для a и b?
```

В OpenJDK 26 первый сценарий не получит результата при терминальном обходе: сортировке неоткуда узнать, что вход закончился. Ресурсы могут исчерпаться. Во втором сценарии будут пять значений 7.

Разница в том, нужна ли операции «память» о других элементах.

**Stateless** операции (`filter`, `map`, `flatMap`) не хранят состояние предыдущих элементов. Их стоимость и польза от распараллеливания зависят от функции и источника.

**Stateful** операции (`sorted`, `distinct`, `limit`, `skip`) учитывают уже увиденные элементы или позицию. Когда вход ещё требуется отсортировать, `sorted` должен получить его целиком до выдачи результата. Последовательный `distinct` может выдавать новые значения по мере обхода и хранить сведения об уже увиденных. Их стоимость особенно важна для больших и бесконечных источников.

```java
// sorted — stateful: буферизирует ВСЕ элементы, потом сортирует
// Модель первого сценария. Вызов терминала ждёт окончания источника.
var unboundedSort = Stream.generate(Math::random).sorted().limit(5);

// Второй сценарий: ограничиваем число элементов перед сортировкой.
Stream.generate(Math::random)
    .limit(5)
    .sorted()
    .forEach(System.out::println);
```

<a id="q7"></a>

## Q7. Когда использовать `map`, `flatMap` и `filter`?

```java
// Java 16+. На входе список групп в заданном порядке.
List<List<String>> groups = List.of(List.of("Ada", "Bo"), List.of(), List.of("Eve"));
// Нужно получить длины имён из всех групп для имён длиннее двух букв.
// Какие операции нужны и в каком порядке?
```

Сначала разверните вложенные списки через `flatMap`, затем примените `filter` к строкам и `map` к их длинам. В примере получатся две длины 3.

Выбор зависит от того, как меняется количество элементов на выходе:

- **`filter(Predicate)`** — отсев: элементов становится меньше или столько же, тип не меняется. Берёте, когда нужно убрать ненужное.
- **`map(Function)`** – преобразование один-к-одному: количество элементов то же, тип может измениться. Берёте, когда нужно превратить каждый элемент в другой.
- **`flatMap(Function)`** — преобразование один-ко-многим: каждый элемент разворачивается в `Stream`, и все результаты «сплющиваются» в один поток. Берёте, когда из одного элемента рождается несколько (или ноль) — например, развернуть вложенные коллекции.

```mermaid
flowchart LR
    A["Две непустые группы имён и одна пустая"] --> B["Нужны длины имён больше двух букв"]
    B --> C["Как составить pipeline?"]
```

```java
// Типичная цепочка: filter → map → collect
List<String> activeUserEmails = users.stream()
    .filter(User::isActive)           // отбор
    .map(User::getEmail)              // преобразование
    .filter(email -> email.contains("@company.com"))
    .toList();
```

<a id="q8"></a>

## Q8. Как работает `flatMap` и чем он отличается от `map`?

```java
// Java 16+. Внешний и внутренние списки обходятся по порядку.
List<List<String>> nested = List.of(List.of("Java", "Kotlin"), List.of(), List.of("Go"));
var mapped = nested.stream().map(Collection::stream);
var flattened = nested.stream().flatMap(Collection::stream);
// Какие типы и формы результата у двух цепочек?
```

Тип `mapped` в примере равен `Stream<Stream<String>>`. Тип `flattened` равен `Stream<String>`. При сборке второго потока получатся Java, Kotlin и Go.

Короткий ответ: `map` даёт по одному элементу на вход, `flatMap` — по целому стриму, который затем склеивается с остальными в один плоский поток.

Формально: функция в `map` возвращает значение `R`, и получается `Stream<R>`. Функция в `flatMap` возвращает `Stream<R>`, и если бы их просто собирали, вышел бы неудобный `Stream<Stream<R>>` – но `flatMap` сразу разворачивает вложенные стримы и выдаёт плоский `Stream<R>`. Каждый внутренний Stream потребляется и закрывается. Если mapper вернул `null`, `flatMap` трактует его как пустой поток. Пустой внутренний поток также ничего не выдаёт.

```java
// map — вложенная структура остаётся
List<List<String>> nested = List.of(
    List.of("Java", "Kotlin"),
    List.of("Python", "Go")
);
Stream<Stream<String>> mapped = nested.stream().map(Collection::stream);
// flatMap «разворачивает» вложенные стримы
List<String> flat = nested.stream()
    .flatMap(Collection::stream)  // каждый List -> Stream, затем склейка
    .toList();
// ["Java", "Kotlin", "Python", "Go"]

// Практический пример: все заказы всех клиентов
List<Order> allOrders = customers.stream()
    .flatMap(customer -> customer.getOrders().stream())
    .filter(order -> order.getTotal() > 1000)
    .toList();
```

<a id="q9"></a>

## Q9. В чём разница между `sorted`, `distinct`, `limit` и `skip`?

```java
// Java 16+. Списки упорядочены, строки сравниваются естественным порядком.
var values = List.of("b", "a", "b", "c", "a");
var a = values.stream().distinct().sorted().skip(1).limit(2).toList();
var b = values.stream().limit(2).distinct().sorted().skip(1).toList();
```

В видимом примере `a` даёт `[b, c]`, а `b` даёт `[b]`.

Все четыре – stateful-операции, но ведут себя по-разному. На упорядоченном входе `distinct` сохраняет первое вхождение по `equals`, а `sorted` стабилен для элементов, равных по компаратору. `skip` и `limit` отсчитывают позиции в потоке на своём участке pipeline. Перестановка стадий может изменить и стоимость, и результат.

| Операция | Тип | Описание | Стоимость |
|---|---|---|---|
| `sorted()` | stateful | Сортирует весь поток (естественный порядок или `Comparator`) | Типично требует буфера и сортировки, если вход ещё не отсортирован |
| `distinct()` | stateful | Убирает равные по `equals` элементы | Хранит сведения об уже увиденных значениях |
| `limit(n)` | short-circuit stateful | Оставляет первые N элементов | Упорядоченный parallel может потребовать координации |
| `skip(n)` | stateful | Пропускает первые N элементов | Упорядоченный parallel может потребовать координации |

```java
// Пагинация (не для production — неэффективно на больших данных)
List<User> page = users.stream()
    .sorted(Comparator.comparing(User::getName))
    .skip((long) pageNumber * pageSize)
    .limit(pageSize)
    .toList();

// distinct + sorted — порядок важен!
// distinct перед sorted — экономит сортировку дубликатов
List<String> unique = names.stream()
    .distinct()
    .sorted()
    .toList();
```

<a id="q10"></a>

## Q10. Что такое short-circuit операции и зачем они нужны?

```java
// Java 16+. Все вызовы создают собственный источник.
var a = Stream.iterate(1, n -> n + 1).anyMatch(n -> n == 3);
var b = Stream.iterate(1, n -> n + 1).limit(3).toList();
// Выражение c анализируется отдельно: Stream.generate(() -> 1).anyMatch(n -> n == 3).
// Какие выражения завершатся и что меняется при parallel()?
```

Short-circuit (короткое замыкание) — это операции, которые могут завершить обработку потока, **не дойдя до конца источника**, потому что ответ уже известен. Без них нельзя было бы работать с бесконечными стримами, а на больших данных они экономят массу лишней работы.

Их два вида:

**Intermediate short-circuit**: `limit(n)` берёт префикс длиной до N у упорядоченного потока. `takeWhile` (Java 9+) тоже short-circuit. Допускается обработка лишних элементов в параллельном pipeline. Завершение одной задачи не означает прерывания уже запущенных callback через interrupt.

**Terminal short-circuit**: `findFirst`, `findAny`, `anyMatch`, `allMatch`, `noneMatch` могут завершить обход досрочно, когда ответ известен. Если подходящего элемента нет, даже короткозамыкающая операция над бесконечным источником может не закончиться. В видимой вводной `a` возвращает `true`, `b` возвращает `[1, 2, 3]`, а `c` не получит ответа.

```java
// anyMatch завершается на первом true
boolean hasAdmin = users.stream()
    .anyMatch(u -> u.getRole() == Role.ADMIN);
// Если первый user — ADMIN, остальные не проверяются

// allMatch завершается на первом false
boolean allActive = users.stream()
    .allMatch(User::isActive);

// findFirst завершится, если подходящий элемент встретится
Optional<Integer> firstEvenSquare = Stream.iterate(1, n -> n + 1)
    .map(n -> n * n)
    .filter(n -> n % 2 == 0)
    .findFirst(); // Optional[4]
```

<a id="q11"></a>

## Q11. Как работает `collect` и зачем нужны `Collectors`?

```java
// Java 16+. Результат нужен в порядке исходного списка.
var names = List.of("Ada", "Bo");
var a = names.parallelStream().collect(Collectors.toList());
var b = names.parallelStream().collect(Collectors.toCollection(ArrayList::new));
var c = names.parallelStream().toList();
// Как накапливаются результаты и где контракт разрешает добавление?
```

Оба коллектора накапливают элементы в контейнерах и при необходимости объединяют части. В видимом примере добавление гарантированно поддерживает `b`. Список `c` отклонит `add`, а изменяемость `a` контрактом не оговорена.

`collect` – самая гибкая терминальная операция: она выполняет **мутабельную свёртку**, то есть накапливает элементы в изменяемый контейнер. Под капотом – три функции: `supplier` создаёт пустой контейнер, `accumulator` добавляет в него очередной элемент, `combiner` сливает контейнеры при параллельной обработке. Писать эти три функции руками почти никогда не нужно: класс `Collectors` уже содержит готовые сборщики под типовые задачи (в список, в map, в строку, с группировкой). У перегрузки с `Collector` есть также `finisher` и характеристики. `Collectors.toList()` сохраняет encounter order, но не обещает изменяемость. Если добавление элементов требуется по контракту, задайте `Collectors.toCollection(ArrayList::new)`. `Stream.toList()` с Java 16 возвращает немодифицируемый список.

```java
// Базовые коллекторы
List<String> list = names.stream().collect(Collectors.toList());
List<String> unmodifiable = names.stream().toList(); // Java 16+, немодифицируемый
Set<String> set = names.stream().collect(Collectors.toSet());

// toMap — ключ-значение
Map<Long, User> byId = users.stream()
    .collect(Collectors.toMap(User::getId, Function.identity()));

// toMap с обработкой дубликатов
Map<String, User> byName = users.stream()
    .collect(Collectors.toMap(
        User::getName,
        Function.identity(),
        (existing, replacement) -> existing // при дубликате — оставить первый
    ));

// toUnmodifiableMap (Java 10+)
Map<Long, String> idToName = users.stream()
    .collect(Collectors.toUnmodifiableMap(User::getId, User::getName));
```

<a id="q12"></a>

## Q12. Как работают `groupingBy`, `partitioningBy` и `toMap`?

```java
// Java 16+. Ключом служит длина, значения различаются.
var words = List.of("Ada", "Eve", "Max");
var a = words.stream().collect(Collectors.groupingBy(String::length));
var b = words.stream().collect(Collectors.partitioningBy(s -> s.length() == 3));
var c = words.stream().collect(Collectors.toMap(String::length, s -> s));
```

В видимом примере `a` содержит три строки по ключу 3. У `b` есть обе группы, и группа `false` пуста. Сборка `c` выбрасывает `IllegalStateException` при повторном ключе 3.

Это три ключевых коллектора для создания `Map` из `Stream`. Разница в том, какой ключ получается: `groupingBy` – произвольный ключ и **список** значений в каждой группе; `partitioningBy` – частный случай с булевым ключом (всего две группы `true`/`false`); `toMap` – один ключ на одно значение (тип значения задаёт mapper).

**`groupingBy`** — группирует элементы по ключу, который вычисляет функция-классификатор. По умолчанию значения каждой группы собираются в `List`, но вторым аргументом можно подставить downstream-коллектор и собрать что угодно: посчитать (`counting`), усреднить (`averagingDouble`), вложить ещё одну группировку:

```java
// Простая группировка
Map<Department, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));

// Группировка + downstream collector (подсчёт)
Map<Department, Long> countByDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

// Группировка + вычисление среднего
Map<Department, Double> avgSalary = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingDouble(Employee::getSalary)
    ));

// Многоуровневая группировка
Map<Department, Map<String, List<Employee>>> byDeptAndCity = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.groupingBy(Employee::getCity)
    ));
```

**`partitioningBy`** – разделяет элементы строго на две группы по предикату. В отличие от `groupingBy`, возвращаемая map **всегда** содержит оба ключа `true` и `false`, даже если одна из групп пуста, поэтому `get(false)` не вернёт `null`:

```java
Map<Boolean, List<Employee>> partitioned = employees.stream()
    .collect(Collectors.partitioningBy(e -> e.getSalary() > 100_000));

List<Employee> highPaid = partitioned.get(true);
List<Employee> lowPaid = partitioned.get(false);
```

**`toMap`** — см. Q11. Важная ловушка: без merge function дубликаты ключей бросают `IllegalStateException`.

<a id="q13"></a>

## Q13. Как использовать `Collectors.joining` и `Collectors.teeing`?

```java
// Java 16+. Два независимых обхода упорядоченного списка.
var names = List.of("Ada", "Bo", "Eve");
var joined = names.stream().collect(Collectors.joining(", ", "[", "]"));
var stats = names.stream().collect(Collectors.teeing(
    Collectors.counting(), Collectors.summingInt(String::length), Map::entry));
// Как получаются оба результата?
```

В видимом примере `joined` равно `[Ada, Bo, Eve]`, а `stats` содержит количество 3 и сумму длин 8.

Оба коллектора решают частые задачи в один проход. `joining` склеивает строки, `teeing` применяет сразу два коллектора к одному потоку.

**`joining`** – конкатенация строк с разделителем, и опционально префиксом и суффиксом. Результат сохраняет encounter order. Для имён произвольного формата пример с кавычками требует JSON-сериализатора, который экранирует значения.

```java
String displayNames = employees.stream()
    .map(Employee::getName)
    .collect(Collectors.joining(", "));
// "Alice, Bob, Charlie"

String quotedNames = employees.stream()
    .map(e -> "\"" + e.getName() + "\"")
    .collect(Collectors.joining(", ", "[", "]"));
// ["Alice", "Bob", "Charlie"]
```

**`teeing`** (Java 12+) передаёт каждый элемент двум коллекторам за **один проход** и сводит их результаты функцией слияния. Это не означает обязательное выполнение двух коллекторов в разных потоках. Метод удобен, когда нужны два агрегата сразу, а данные нежелательно читать дважды:

```java
// Вход employees непустой. Получаем минимум и максимум.
var minMax = employees.stream()
    .collect(Collectors.teeing(
        Collectors.minBy(Comparator.comparingDouble(Employee::getSalary)),
        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
        (min, max) -> Map.entry(min.orElseThrow(), max.orElseThrow())
    ));

// Одновременно считаем количество и сумму
var stats = orders.stream()
    .collect(Collectors.teeing(
        Collectors.counting(),
        Collectors.summingDouble(Order::getTotal),
        (count, sum) -> "Orders: %d, Total: %.2f".formatted(count, sum)
    ));
```

<a id="q14"></a>

## Q14. В чём разница между `reduce` и `collect`?

```java
// Java 16+. Части упорядоченного списка могут обрабатываться параллельно.
var words = List.of("ab", "cd", "ef");
int count = words.parallelStream().reduce(0, (n, s) -> n + s.length(), Integer::sum);
var text = words.parallelStream().collect(
    StringBuilder::new, StringBuilder::append, StringBuilder::append);
// Что должно выполняться для identity и combiner?
```

Оба сворачивают поток в одно значение, но различаются природой результата.

**`reduce`** сворачивает значения ассоциативной операцией без мутации общего аккумулятора. Он подходит для суммы, произведения и других скалярных результатов. При конкатенации строк через `reduce` повторное создание строк может стоить дорого; для изменяемого контейнера используют `collect`.

**`collect`** накапливает элементы в изменяемых контейнерах (`ArrayList`, `StringBuilder`, `HashMap`) и объединяет частичные результаты при параллельном выполнении. Для сборки коллекций и строк обычно подходят готовые `Collectors`.

В видимой вводной `reduce` возвращает 6, а изменяемые контейнеры `collect` сливаются в `StringBuilder` с текстом `abcdef`. `collect` подходит и для скалярных результатов, если они вычисляются через изменяемый накопитель.

```java
// reduce — ПЛОХО для конкатенации строк (O(n²) из-за создания новых String)
String bad = strings.stream()
    .reduce("", (a, b) -> a + b); // каждый шаг — новый String

// joining предназначен для сборки строк из элементов
String good = strings.stream()
    .collect(Collectors.joining());

// reduce — хорошо для числовых операций
int sum = numbers.stream()
    .reduce(0, Integer::sum);

// Три формы reduce:
Optional<T> reduce(BinaryOperator<T> accumulator);           // без identity
T           reduce(T identity, BinaryOperator<T> accumulator); // с identity
<U> U       reduce(U identity, BiFunction<U,T,U> accumulator,
                    BinaryOperator<U> combiner);               // с отдельным типом результата и combiner
```

Для трёхаргументного `reduce` identity нейтрален для combiner, combiner ассоциативен и совместим с accumulator. Для `u` и `t` требуется эквивалентность `combine(u, accumulate(identity, t))` и `accumulate(u, t)`. Ассоциативность допускает перегруппировку слагаемых без перестановки элементов.

> Для сборки списка обычно используют `collect`: это операция для изменяемого накопления. Передача общего изменяемого списка в `reduce` нарушает требования к функции свёртки, особенно при параллельном выполнении.

<a id="q15"></a>

## Q15. Как написать собственный `Collector`?

```java
// Java 16+. Части упорядоченного потока могут обрабатываться параллельно.
var collector = Collector.<String, ArrayList<String>, List<String>>of(
    ArrayList::new, ArrayList::add,
    (left, right) -> { left.addAll(right); return left; },
    List::copyOf);
var result = List.of("a", "b", "c").parallelStream().collect(collector);
// Какие роли у функций? Каков порядок и допускает ли результат add?
```

В видимом примере левый контейнер дополняется элементами правого. После объединения `List.copyOf` выдаёт немодифицируемый список `[a, b, c]`. Законы коллектора требуют эквивалентности слияния с пустым контейнером и результата при разных допустимых разбиениях.

Свой `Collector<T, A, R>` нужен редко — почти всё закрыто готовыми `Collectors.*`. Но если типовой сборки не хватает (например, нужно собрать в `ImmutableList` из Guava), пишут собственный через `Collector.of`, задав четыре функции. Тип читается так: `T` — тип элементов потока, `A` — тип промежуточного контейнера-накопителя, `R` — тип финального результата.

```java
// Кастомный Collector: собирает в ImmutableList (Guava)
Collector<String, ImmutableList.Builder<String>, ImmutableList<String>> toImmutableList =
    Collector.of(
        ImmutableList::builder,                    // supplier
        ImmutableList.Builder::add,                // accumulator
        (b1, b2) -> b1.addAll(b2.build()),        // combiner (для parallel)
        ImmutableList.Builder::build               // finisher
    );

ImmutableList<String> result = Stream.of("a", "b").parallel().collect(toImmutableList);
```

```mermaid
flowchart LR
    A["Первый контейнер: a, b"] --> C["Объединение частей"]
    B["Второй контейнер: c"] --> C
    C --> D["Как получить итоговый List?"]
```

Характеристики (`Collector.Characteristics`):
- `CONCURRENT` сообщает, что несколько потоков могут вызывать accumulator на одном контейнере. Параллельная конкурентная свёртка допустима при отсутствии encounter order у потока или при `UNORDERED` у коллектора. Для неконкурентного коллектора части изолируются до combiner
- `UNORDERED` — порядок элементов неважен
- `IDENTITY_FINISH` позволяет пропустить finisher, поскольку преобразование тождественное и приведение контейнера к типу результата допустимо

<a id="q16"></a>

## Q16. Что такое `Optional` в контексте `Stream` и как его правильно использовать?

```java
// Java 16+. Упорядоченный список содержит только ненулевые строки.
var names = List.of("Ada", "Eve");
var hit = names.stream().filter(n -> n.length() > 3).findFirst();
var name = hit.map(s -> s.toUpperCase(Locale.ROOT)).orElse("Unknown");
// Каков тип hit и как изменится поведение, если findFirst выберет null?
```

В примере `hit` имеет тип `Optional<String>` и пуст, поэтому `name` равно `Unknown`.

Терминальные операции, которые могут не найти результат (`findFirst`, `findAny`, `min`, `max`, `reduce` без identity), возвращают `Optional<T>` вместо `null`. Вызывающий код может явно обработать случай отсутствия значения. `findFirst`, `findAny`, `min`, `max` и форма `reduce` без identity выбрасывают `NullPointerException`, если результатом операции окажется `null`. Правильная работа с `Optional` – не `if (isPresent) get()`, а декларативная цепочка `map` / `filter` / `orElse`:

```java
// Правильное использование
Optional<User> user = users.stream()
    .filter(u -> u.getId() == targetId)
    .findFirst();

String name = user
    .map(User::getName)
    .orElse("Unknown");

// Optional.stream() (Java 9+) — интеграция Optional и Stream
List<String> emails = users.stream()
    .map(User::getEmail)         // Stream<Optional<String>> если getEmail возвращает Optional
    .flatMap(Optional::stream)   // отбрасывает пустые Optional
    .toList();

// Анти-паттерны
user.get();                        // NoSuchElementException — никогда без проверки
user.isPresent() ? user.get() : x; // Используйте orElse
Optional.of(nullableValue);        // NullPointerException — используйте ofNullable
```

<a id="q17"></a>

## Q17. Как работает `forEach` и в чём его ограничения?

```java
// Java 16+. Источник упорядочен, оба обхода независимы.
var names = List.of("Ada", "Bo", "Eve");
names.parallelStream().forEach(System.out::println);
names.parallelStream().forEachOrdered(System.out::println);
// Что гарантировано о порядке действий в каждом обходе?
```

У `forEachOrdered` выполнение действия для одного элемента happens-before выполнением действия для следующего. Поток исполнения отдельных действий может меняться.

`forEach` — терминальная операция, которая выполняет побочный эффект (печать, отправка, лог) для каждого элемента и ничего не возвращает. Главная ловушка: на `parallelStream` порядок вызовов **не гарантируется**, потому что элементы обрабатываются разными потоками. Если нужно сохранить порядок действий на упорядоченном потоке, используйте `forEachOrdered`; это может ограничить параллелизм.

```java
// forEach — порядок не гарантируется при parallel
List.of("Ada", "Bo", "Eve").parallelStream().forEach(System.out::println);       // непредсказуемый порядок
List.of("Ada", "Bo", "Eve").parallelStream().forEachOrdered(System.out::println); // исходный порядок

// Анти-паттерн: мутация внешней коллекции через forEach
List<String> result = new ArrayList<>();
List.of("Ada", "Bo", "Eve").parallelStream().forEach(result::add);
// Правильно:
List<String> collected = List.of("Ada", "Bo", "Eve").parallelStream()
    .collect(Collectors.toList());
```

Ограничения `forEach`, из-за которых обычный `for` иногда уместнее:
- Нет `break`/`continue` для управления циклом. `return` из лямбды лишь пропускает текущий элемент (как `continue`), а прервать обход нельзя.
- Стандартный `Consumer.accept` не объявляет checked-исключений. Их можно обработать внутри лямбды. Если ошибку нужно передать наружу через этот интерфейс, её можно обернуть в подходящее unchecked-исключение.
- Не возвращает значение — это тупик pipeline, годный только для побочных эффектов. Для накопления результата используйте `collect`, а не `forEach` с добавлением во внешнюю коллекцию (см. пример выше — это небезопасно при parallel).

<a id="q18"></a>

## Q18. Когда использовать `IntStream`, `LongStream`, `DoubleStream`?

```java
// Java 8+. Вход состоит из примитивных int, дубликатов нет.
int[] values = {1, 2, 3};
IntStream ints = Arrays.stream(values);
Stream<Integer> boxed = Arrays.stream(values).boxed();
// Где понадобятся Integer и какие агрегаты доступны до и после boxed()?
```

`IntStream`, `LongStream` и `DoubleStream` представляют примитивные числа и предоставляют специализированные агрегаты. `min` и `max` есть и у объектного Stream, где они принимают компаратор. Они дают два преимущества перед `Stream<Integer>`: убирают **autoboxing overhead** (постоянную упаковку/распаковку `int` ↔ `Integer`, которая может увеличить число объектов и нагрузку на GC) и добавляют специализированные числовые операции (`sum`, `average`, `summaryStatistics`), которых у объектного стрима просто нет.

```java
// Stream<Integer> — каждый элемент боксится
int sum1 = numbers.stream()
    .mapToInt(Integer::intValue)  // распаковка
    .sum();

// IntStream — без боксинга
long sum2 = IntStream.rangeClosed(1, 1_000_000).asLongStream().sum(); // 500000500000

// Специализированные операции
IntSummaryStatistics stats = employees.stream()
    .mapToInt(Employee::getAge)
    .summaryStatistics();
// stats.getCount(), stats.getSum(), stats.getMin(), stats.getMax(), stats.getAverage()

// Конвертация обратно в объектный стрим
Stream<Integer> boxed = IntStream.range(0, 10).boxed();
```

Используйте примитивные стримы когда:
- Работаете с числовыми данными и важна производительность
- Нужны агрегатные операции (`sum`, `average`, `summaryStatistics`)
- Генерируете диапазоны чисел (`range`, `rangeClosed`)

<a id="q19"></a>

## Q19. Как создать диапазон чисел и получить статистику?

```java
// Java 8+. Каждый диапазон обходится отдельным потоком.
IntSummaryStatistics a = IntStream.range(0, 5).summaryStatistics();
IntSummaryStatistics b = IntStream.rangeClosed(0, 5).summaryStatistics();
// Сравните count, sum, min, max и average.
```

Для `a` статистика равна `count=5, sum=10, min=0, max=4, average=2.0`. Для `b` получим `count=6, sum=15, min=0, max=5, average=2.5`.

Для диапазонов есть два метода: `range` исключает верхнюю границу (`[start, end)` — удобно для индексов массива), `rangeClosed` включает её (`[start, end]`). Для статистики не нужно делать несколько проходов: `summaryStatistics` за один проход возвращает count, sum, min, max и average разом.

```java
// range — [start, end)
IntStream.range(0, 5).forEach(System.out::print); // 01234

// rangeClosed — [start, end]
IntStream.rangeClosed(0, 5).forEach(System.out::print); // 012345

// summaryStatistics — все метрики за один проход
DoubleSummaryStatistics salaryStats = employees.stream()
    .mapToDouble(Employee::getSalary)
    .summaryStatistics();

System.out.printf("Count: %d, Avg: %.2f, Min: %.2f, Max: %.2f%n",
    salaryStats.getCount(),
    salaryStats.getAverage(),
    salaryStats.getMin(),
    salaryStats.getMax());

// Объединение статистик (полезно для parallel или пакетной обработки)
DoubleSummaryStatistics combined = new DoubleSummaryStatistics();
combined.combine(stats1);
combined.combine(stats2);
```

<a id="q20"></a>

## Q20. Когда стоит переходить на `parallelStream`?

```text
Java 21. Сервис считает один независимый CPU-bound результат на элемент массива double[].
Размер массива и стоимость вычисления меняются от запроса к запросу.
Порядок результата должен совпасть с массивом. I/O и общих мутаций нет.
Какие условия и измерения нужны перед переходом на parallel?
```

Параллельное выполнение имеет издержки деления источника и объединения результатов. Оно полезно на части вычислительных задач с достаточным объёмом работы; корректность и выигрыш проверяют для конкретного pipeline:

1. **Большой объём данных** — на маленьких коллекциях накладные расходы на разбиение и слияние съедают весь выигрыш.
2. **CPU-bound операции** — тяжёлые вычисления без блокирующего I/O. Блокирующие операции в parallel — антипаттерн (см. Q21).
3. **Независимые элементы** — нет общего изменяемого состояния, иначе будет гонка данных.
4. **Подходящий Spliterator** — источник должен достаточно дёшево делиться на части. Массивы и `ArrayList` обычно делятся эффективно; другие источники и операции оценивают на конкретной нагрузке.
5. **Ассоциативная операция свёртки** – результат должен сохраняться при изменении группировки частичных результатов. Упорядоченная свёртка может зависеть от исходной последовательности, например при конкатенации.

```java
// largeArray имеет тип double[], expensiveCalculation принимает и возвращает double.
double[] result = Arrays.stream(largeArray).parallel()
    .map(this::expensiveCalculation)
    .toArray();

// Плохой кейс: простая фильтрация небольшого списка
List<String> filtered = smallList.parallelStream()  // возможны издержки без выигрыша
    .filter(s -> s.startsWith("A"))
    .toList();
```

> Начинайте с понятной последовательной версии. Если параллелизм нужен ради скорости, измерьте его на представительной нагрузке; JMH полезен для микробенчмарка, но не заменяет проверку в приложении.

<a id="q21"></a>

## Q21. Какие риски и анти-паттерны есть у parallel streams?

```java
// Java 16+. Источник упорядочен, буфер доступен всем вызовам add.
var names = List.of("Ada", "Bo", "Eve");
var target = new ArrayList<String>(names.size());
names.parallelStream().forEach(target::add);
// Гарантированы ли полнота и порядок? Как выразить сборку результата?
```

Четыре главные ловушки, на которых ломаются parallel streams:

**1. Race condition на общем изменяемом состоянии.** Несколько потоков пишут в один не-потокобезопасный контейнер — данные теряются или летит исключение. Решение: не накапливать вручную, а отдать сборку `collect`, который сам корректно сливает частичные результаты:
```java
// ОПАСНО — race condition!
List<String> result = new ArrayList<>(); // не потокобезопасный
stream.parallel().forEach(result::add);  // гонка данных

// Правильно
List<String> collected = names.parallelStream().collect(Collectors.toList());
```

**2. Блокирующие операции в ForkJoinPool.** При запуске терминальной операции parallel Stream из `main` в OpenJDK 26 фоновые fork-задачи используют общий пул. Блокирующий I/O может занять его работников и задержать другие задачи этого пула:
```java
// Типичный риск при вызове из main в OpenJDK
users.parallelStream()
    .map(u -> httpClient.fetch(u.getUrl()))  // блокирующий I/O
    .toList();
// Снижает доступность работников commonPool для других задач.
```

**3. Неассоциативная свёртка.** При параллельной обработке элементы могут делиться на части и сворачиваться с разной расстановкой скобок, поэтому операция должна быть ассоциативной. Вычитание – нет, и результат становится непредсказуемым:
```java
// НЕКОРРЕКТНО при parallel — вычитание не ассоциативно
int wrong = IntStream.rangeClosed(1, 4)
    .parallel()
    .reduce(0, (a, b) -> a - b); // результат непредсказуем
```

**4. Лямбды с состоянием и порядком.** Лямбда, которая зависит от порядка обработки или ведёт внешний счётчик, в parallel даст недетерминированный результат – `AtomicInteger` делает отдельный инкремент атомарным, но не связывает его с позицией элемента:
```java
// ПЛОХО — AtomicInteger как счётчик внутри parallel stream
AtomicInteger counter = new AtomicInteger();
stream.parallel()
    .map(e -> Map.entry(counter.getAndIncrement(), e))
    .toList();
```

<a id="q22"></a>

## Q22. Как работает `ForkJoinPool` и можно ли использовать свой пул?

```java
// OpenJDK 26. Один запуск из main, другой внутри задачи собственного пула.
var values = List.of(1, 2, 3, 4);
var first = values.parallelStream().mapToInt(Integer::intValue).sum();
try (var pool = new ForkJoinPool(2)) {
    int second = pool.submit(() ->
        values.parallelStream().mapToInt(Integer::intValue).sum()).join();
}
// Что известно о пуле из контракта Stream и из поведения OpenJDK?
```

Потоки `ForkJoinPool` могут забирать задачи из очередей других работников. Параллелизм общего пула настраивается и может отличаться от `availableProcessors() - 1`. Контракт Stream не закрепляет выбор пула.

В OpenJDK 26 обычный вызов из `main` использует общий пул для фоновых fork-задач. Вызывающий поток также может выполнить часть работы. Если терминал вызывается работником собственного `ForkJoinPool`, fork-задачи попадают в его пул. Параллелизм пула задаёт целевой уровень, а не точное число потоков или жёсткий предел вызовов внешнего сервиса.

```java
ForkJoinPool customPool = new ForkJoinPool(4);
try {
    List<String> result = customPool.submit(() ->
        largeList.parallelStream()
            .map(this::expensiveOperation)
            .toList()
    ).get(); // блокируемся до завершения
} finally {
    customPool.shutdown();
}
```

> При смене JDK или реализации это поведение нужно проверять заново. Для I/O-задач сначала выбирают подходящую модель конкурентности, а не только пул Stream.

<a id="q23"></a>

## Q23. Как encounter order влияет на parallel streams?

```java
// Java 16+. Порядок источника задан списком, значения различимы.
var names = List.of("Ada", "Bo", "Eve", "Max");
var a = names.parallelStream().limit(2).toList();
var b = names.parallelStream().unordered().limit(2).toList();
// Что гарантировано в каждом случае? Обязан ли b отличаться от a?
```

`a` обязательно содержит `[Ada, Bo]`. У `b` гарантированы два элемента исходного списка, а их выбор и порядок могут совпасть с `a`.

Сохранение encounter order может удорожить некоторые параллельные операции, особенно `limit`, `distinct` и `findFirst`. Если порядок не нужен, `unordered()` позволяет реализации выбрать менее строгую стратегию; выигрыш зависит от pipeline и требует измерения.

```java
// С порядком — parallel должен собирать результаты в правильном порядке
List<String> ordered = list.parallelStream()    // ArrayList — ordered
    .filter(s -> s.length() > 3)
    .toList();                                   // порядок сохранён

// Без гарантии порядка
Set<String> unordered = set.parallelStream()    // HashSet — unordered
    .filter(s -> s.length() > 3)
    .collect(Collectors.toSet());               // порядок неважен

// Явный сброс порядка
list.parallelStream()
    .unordered()                                // разрешаем не поддерживать порядок
    .limit(100)                                 // limit может взять любые 100 элементов
    .toList();
```

Операции, чувствительные к порядку: `limit`, `skip`, `findFirst`, `forEachOrdered`. Если порядок неважен – снимайте его: `unordered()` для всего pipeline и `findAny` вместо `findFirst`. `unordered()` снимает обязательство соблюдать исходный порядок. Оно не перемешивает элементы и не обязано менять результат.

<a id="q24"></a>

## Q24. Что такое encounter order и как он сохраняется в pipeline?

```java
// Java 16+. HashSet из тех же строк не обещает encounter order.
var names = List.of("c", "a", "b");
var set = new HashSet<>(names);
var a = names.parallelStream().toList();
var b = set.parallelStream().sorted().toList();
var c = set.parallelStream().toList();
// Какой порядок гарантирован для каждого результата?
```

В примере `a` равно `[c, a, b]`, `b` равно `[a, b, c]`, а `c` содержит те же строки без гарантии порядка.

**Encounter order** — это порядок, в котором источник выдаёт элементы стриму. Он есть не у всех источников: `List` и массив упорядочены, а `HashSet` и `HashMap` — нет (их порядок не определён). Дальше по pipeline порядок наследуется или меняется в зависимости от операций.

| Источник | Упорядочен? |
|---|---|
| `List`, массив | Да |
| `LinkedHashSet`, `LinkedHashMap` | Да |
| `HashSet`, `HashMap` | Нет |
| `TreeSet`, `TreeMap` | Да (по ключу) |
| `Stream.generate` | Нет |
| `Stream.iterate` | Да |

Промежуточные операции и порядок:
- `sorted` — **устанавливает** порядок
- `unordered` — **снимает** гарантию порядка
- `filter`, `map`, `flatMap` — **сохраняют** порядок источника
- `distinct` — сохраняет порядок первого вхождения (для ordered sources)

```java
// HashSet не задаёт encounter order.
new HashSet<>(List.of("c", "a", "b")).stream()
    .forEach(System.out::print); // Порядок не определён

// sorted устанавливает порядок
Set.of("c", "a", "b").stream()
    .sorted()
    .forEachOrdered(System.out::print); // abc
```

<a id="q25"></a>

## Q25. Что такое `Spliterator` и какие характеристики у `Stream`?

```java
// Java 16+. Источник ArrayList не меняется во время деления и обхода.
var list = new ArrayList<>(List.of("a", "b", "c", "d"));
var remainder = list.spliterator();
var prefix = remainder.trySplit();
// Что значат ORDERED, SIZED и SUBSIZED для этих частей?
```

`Spliterator` (splitable iterator — «делимый итератор») — это фундамент, на котором держится параллелизм Stream. Обычный `Iterator` умеет только перебирать, а `Spliterator` дополнительно умеет **делиться на части**, что и позволяет раздавать куски данных разным потокам. Он умеет три вещи:
- Перебирать элементы (`tryAdvance`, `forEachRemaining`).
- Делить себя на части (`trySplit`) — возвращает часть элементов для отдельной обработки; равное деление пополам не гарантировано.
- Сообщать о себе: характеристики и примерный размер (`estimateSize`). От характеристик зависит, какие оптимизации применит pipeline.

Характеристики `Spliterator`:

| Характеристика | Значение | Пример |
|---|---|---|
| `ORDERED` | Порядок элементов определён | `List` |
| `DISTINCT` | Все элементы уникальны | `Set` |
| `SORTED` | Элементы отсортированы | `TreeSet` |
| `SIZED` | Известно точное количество | `ArrayList` |
| `SUBSIZED` | Все полученные через `trySplit()` части имеют `SIZED` и `SUBSIZED` | `ArrayList` |
| `NONNULL` | Элементы не null | — |
| `IMMUTABLE` | Изменение источника при обходе не поддерживается | Зависит от конкретного Spliterator |
| `CONCURRENT` | Безопасна конкурентная модификация | `ConcurrentHashMap` |

Для `ORDERED` успешный `trySplit()` отдаёт строгий префикс оставшейся последовательности. `SIZED` обещает точный размер до обхода или деления при отсутствии структурных изменений. `getExactSizeIfKnown()` возвращает оценку при `SIZED` и `-1` без этого флага.

```java
Spliterator<String> spliterator = list.spliterator();
System.out.println(spliterator.estimateSize());        // примерное количество
System.out.println(spliterator.characteristics());     // битовая маска характеристик
System.out.println(spliterator.hasCharacteristics(Spliterator.ORDERED)); // true для List
```

<a id="q26"></a>

## Q26. Как использовать `Stream.iterate` и `Stream.generate`?

```java
// Java 9+. Источники создаются заново для каждого терминала.
Stream<Integer> a = Stream.iterate(1, n -> n < 10, n -> n * 2);
Stream<Integer> b = Stream.generate(() -> 2).limit(4);
// Какие последовательности получатся при a.toArray() и b.toArray()?
```

В видимом примере `a` даёт `[1, 2, 4, 8]`, а `b` даёт четыре двойки. Предикат `iterate` проверяется и для seed.

Двухаргументный `iterate` и `generate` создают потенциально бесконечные потоки. Перегрузка `iterate(seed, hasNext, next)` с Java 9 может завершиться по предикату.

**`Stream.iterate`** — генерирует каждый элемент из предыдущего: задаёте seed (стартовое значение) и функцию перехода. Подходит для последовательностей, где есть зависимость от предыдущего шага (степени двойки, Фибоначчи). С Java 9 есть перегрузка с предикатом-условием остановки — это компактная замена связки `iterate` + `limit`/`takeWhile`:

```java
// Бесконечный итеративный стрим
Stream.iterate(1, n -> n * 2)
    .limit(10)
    .forEach(System.out::println); // 1, 2, 4, 8, 16, ...

// С предикатом (Java 9+) — замена iterate + limit
Stream.iterate(1, n -> n <= 1000, n -> n * 2)
    .toList(); // [1, 2, 4, 8, 16, 32, 64, 128, 256, 512]

// Генерация последовательности Фибоначчи
Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
    .limit(10)
    .mapToLong(f -> f[0])
    .forEach(System.out::println); // 0, 1, 1, 2, 3, 5, 8, 13, 21, 34
```

**`Stream.generate`** — генерирует независимые элементы через `Supplier`, не глядя на предыдущие. Подходит, когда каждый элемент самостоятелен: случайные числа, UUID, константы. Для терминальной операции, которая обходит весь поток, такой источник нужно ограничить. Короткое замыкание может завершиться и без `limit`:

```java
// Бесконечный стрим случайных чисел
Stream.generate(Math::random)
    .limit(5)
    .forEach(System.out::println);

// Генерация UUID
List<String> ids = Stream.generate(() -> UUID.randomUUID().toString())
    .limit(100)
    .toList();
```

Обе фабрики возвращают поток в последовательном режиме. `iterate` задаёт encounter order и зависимость генерации от предыдущего шага. `generate` не задаёт encounter order и вызывает Supplier без аргументов. После `parallel()` Supplier должен быть пригоден к конкурентному вызову. Выигрыш определяется источником и последующими стадиями.

<a id="q27"></a>

## Q27. Как комбинировать `Stream` с `Optional`?

```java
// Java 16+. Optional в списке ненулевые. Порядок источника задан.
List<Optional<String>> phones = List.of(Optional.of("101"),
    Optional.empty(), Optional.of("202"));
var result = phones.stream().flatMap(Optional::stream).toList();
// Как обрабатывается каждый Optional и какие строки останутся?
```

Ключевой приём — `Optional.stream()` (Java 9+): он превращает `Optional` в стрим из 0 или 1 элемента. Это позволяет в `flatMap` одним шагом и развернуть `Optional`, и отбросить пустые — вместо неуклюжей пары `filter(isPresent).map(get)`:

```java
// До Java 9 — неуклюже
List<String> phones = users.stream()
    .map(User::getPhone)                    // Optional<String>
    .filter(Optional::isPresent)
    .map(Optional::get)
    .collect(Collectors.toList());

// Java 9+ — чисто через flatMap + Optional.stream()
List<String> phones = users.stream()
    .map(User::getPhone)                    // Optional<String>
    .flatMap(Optional::stream)              // пустые Optional исчезают
    .collect(Collectors.toList());

// Optional.or() (Java 9+) — цепочка fallback-ов
Optional<User> user = findInCache(id)
    .or(() -> findInDatabase(id))
    .or(() -> findInExternalService(id));

// Optional.ifPresentOrElse() (Java 9+)
findUser(id).ifPresentOrElse(
    user -> log.info("Found: {}", user),
    () -> log.warn("User {} not found", id)
);
```

<a id="q28"></a>

## Q28. Как работает `mapMulti` (Java 16+)?

```java
// Java 16+. Список упорядочен. Нужно выдать n и 2*n только для чётных n.
var numbers = List.of(1, 2, 3, 4);
var result = numbers.stream().<Integer>mapMulti((n, out) -> {
    if (n % 2 == 0) {
        out.accept(n);
        out.accept(n * 2);
    }
}).toList();
// Какие элементы выдаст операция и можно ли отложить вызов out.accept?
```

В видимом примере результат равен `[2, 4, 4, 8]`. Повторное значение 4 остаётся.

`mapMulti` (Java 16+) получает элемент и `Consumer`, которому функция передаёт ноль или больше результатов. Это бывает удобнее `flatMap` при малом числе результатов. Документация описывает реализацию по умолчанию через буфер и `flatMap`, поэтому отсутствие промежуточных объектов и выигрыш по GC не гарантированы:

```java
// flatMap — создаёт промежуточный Stream для каждого элемента
List<Integer> flatMapped = numbers.stream()
    .flatMap(n -> n % 2 == 0 ? Stream.of(n, n * 2) : Stream.empty())
    .toList();

// Пользовательская функция mapMulti не создаёт Stream; внутренняя реализация зависит от JDK
List<Integer> multiMapped = numbers.stream()
    .<Integer>mapMulti((n, consumer) -> {
        if (n % 2 == 0) {
            consumer.accept(n);
            consumer.accept(n * 2);
        }
    })
    .toList();
```

Переданный Consumer действует только во время вызова mapper. Хранить его для поздней или асинхронной выдачи нельзя. OpenJDK 26 у обычного объектного pipeline передаёт элементы напрямую вниз по цепочке, а default-метод интерфейса использует буфер.

Когда предпочтителен `mapMulti`:
- Элемент преобразуется в небольшое количество результатов — возможен выигрыш по аллокациям, который проверяют измерением
- Нужна **императивная** логика с условиями
- Комбинация `filter` + `map` в одном шаге

<a id="q29"></a>

## Q29. Что такое `Gatherers` (Java 22+) и зачем они нужны?

```java
// Java 24+, без preview. Список упорядочен, последний блок неполный.
var windows = List.of(1, 2, 3, 4, 5).stream()
    .gather(Gatherers.windowFixed(2))
    .filter(w -> w.getFirst() % 2 != 0)
    .toList();
// Как gather включается в pipeline и какие окна доходят до терминала?
```

В видимом примере `gather` выдаёт три окна `[1, 2]`, `[3, 4]` и `[5]`. Все три удовлетворяют фильтру.

`Gatherers` — фабрики промежуточных операций для окон, накопления и ограниченного конкурентного преобразования. Они не заменяют терминальные `Collectors` и не сводятся к `parallelStream`: обычные `map` и `filter` сами по себе не хранят состояние между соседними элементами. Собственный `Gatherer` расширяет промежуточную обработку, как `Collector` расширяет терминальную сборку. Для такой логики раньше нередко требовался собственный `Spliterator` или обработка вне Stream. `Gatherer` может хранить состояние, выдавать ноль или несколько элементов на входящий элемент и досрочно завершать обработку. После preview в Java 22–23 API стал постоянным в Java 24.

```java
// Gatherer — промежуточная операция через stream.gather(gatherer)
Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9)
    .gather(Gatherers.windowFixed(3))     // группировка по 3 элемента
    .toList();
// [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

`Gatherer<T, A, R>` определяет четыре компонента (аналогично `Collector`):
- **initializer** — создание состояния
- **integrator** — обработка элемента (может emit 0..N результатов, может остановить pipeline)
- **combiner** — опционально, для параллелизма
- **finisher** выполняет завершающее действие, например выдаёт неполное окно. При остановке обработки следует учитывать отказ downstream принимать новые значения

```mermaid
flowchart LR
    A["Упорядоченный вход: 1, 2, 3, 4, 5"] --> B["windowFixed(2)"]
    B --> C["filter по первому элементу окна"]
    C --> D["toList()"]
    style B fill:#fff3e0
```

<a id="q30"></a>

## Q30. Какие встроенные `Gatherers` доступны?

```java
// Java 24+, без preview. Каждый вызов создаёт последовательный поток.
var values = List.of(1, 2, 3, 4, 5);
var fixed = values.stream().gather(Gatherers.windowFixed(3)).toList();
var sliding = values.stream().gather(Gatherers.windowSliding(3)).toList();
var scan = values.stream().gather(Gatherers.scan(() -> 0, Integer::sum)).toList();
// Как различаются результаты?
```

В видимом примере получатся `[[1, 2, 3], [4, 5]]`, `[[1, 2, 3], [2, 3, 4], [3, 4, 5]]` и `[1, 3, 6, 10, 15]` соответственно.

Готовые Gatherers лежат в классе `java.util.stream.Gatherers`. Они закрывают операции, которых раньше в Stream API не было: разбиение на окна, накопительные свёртки и контролируемый параллельный map.

```java
// windowFixed — окна фиксированного размера
Stream.of(1, 2, 3, 4, 5)
    .gather(Gatherers.windowFixed(2))
    .toList(); // [[1, 2], [3, 4], [5]]

// windowSliding — скользящее окно
Stream.of(1, 2, 3, 4, 5)
    .gather(Gatherers.windowSliding(3))
    .toList(); // [[1, 2, 3], [2, 3, 4], [3, 4, 5]]

// fold — stateful редукция как промежуточная операция
Stream.of(1, 2, 3, 4)
    .gather(Gatherers.fold(() -> 0, Integer::sum))
    .toList(); // [10]

// scan — кумулятивная операция (все промежуточные результаты)
Stream.of(1, 2, 3, 4)
    .gather(Gatherers.scan(() -> 0, Integer::sum))
    .toList(); // [1, 3, 6, 10]

// mapConcurrent — параллельная обработка с ограничением конкурентности
Stream.of(url1, url2, url3)
    .gather(Gatherers.mapConcurrent(4, this::fetchUrl))
    .toList();
```

`mapConcurrent` выполняет преобразование с ограничением числа одновременных вызовов и использует виртуальные потоки. Он может быть удобен для I/O-задач; величина `n` задаёт верхнюю границу конкурентности mapper. Результаты идут в encounter order, хотя задания могут завершаться в другом порядке.

`windowFixed` выдаёт последнее неполное окно, если оно есть. `windowSliding` для непустого источника короче ширины выдаёт одно неполное окно. Если было хотя бы одно полное скользящее окно, отдельного неполного хвоста нет. Окна немодифицируемы.

<a id="q31"></a>

## Q31. Как избежать лишних аллокаций в `Stream`-цепочках?

```java
// Java 16+. Упорядоченный список. Предикат и ключ сортировки чистые.
var values = List.of(7, 2, 8, 4, 5);
var a = values.stream().sorted().filter(n -> n % 2 == 0).limit(2).toList();
var b = values.stream().filter(n -> n % 2 == 0).sorted().limit(2).toList();
// Можно ли уменьшить объём сортировки, сохранив результат?
```

В видимом примере обе цепочки дают `[2, 4]`. При перестановке фильтра для сортировки остаётся три значения вместо пяти. Сохранение результата здесь опирается на фильтр по одному элементу и чистый ключ сортировки.

Лишние аллокации в стримах рождаются в двух местах: боксинг чисел и неудачный порядок операций (когда дорогой шаг обрабатывает больше данных, чем нужно). Основные техники:

**1. Примитивные стримы вместо боксинга:**
```java
// Объектный Stream<Integer> может требовать упаковки чисел
int boxedSum = items.stream().map(Item::getValue).reduce(0, Integer::sum);

// Примитивный IntStream позволяет считать сумму без упаковки каждого элемента
int primitiveSum = items.stream().mapToInt(Item::getValue).sum();
```

**2. Порядок операций:**
```java
// Плохо — сортировка ДО фильтрации
list.stream()
    .sorted(Comparator.comparing(User::getName))  // сортируем 10_000
    .filter(User::isActive)                         // фильтруем — поздно
    .limit(10)
    .toList();

// Хорошо — фильтрация ДО сортировки
list.stream()
    .filter(User::isActive)                         // фильтруем до 500
    .sorted(Comparator.comparing(User::getName))    // сортируем 500
    .limit(10)
    .toList();
```

**3. Выбирайте способ сборки по контракту результата:** `Stream.toList()` даёт немодифицируемый список, а `collect` принимает коллектор; сравнение аллокаций требует измерения.
```java
// Stream.toList() возвращает немодифицируемый список; выигрыш по аллокациям не гарантирован
var result = stream.toList();
```

**4. Избегайте peek в production:**
```java
// peek добавляет overhead — используйте только для отладки
stream.peek(System.out::println).toList(); // уберите после дебага
```

<a id="q32"></a>

## Q32. Как дебажить сложные `Stream`-пайплайны?

```java
// OpenJDK 26. Список упорядочен, изменения источника отсутствуют.
var names = List.of("Ada", "Bo", "Eve");
var stream = names.stream()
    .filter(n -> n.length() > 2)
    .map(s -> s.toUpperCase(Locale.ROOT));
// Нужно увидеть значения после filter и перед сборкой. Где смотреть в отладчике?
```

Точку останова можно поставить внутри лямбды. Она сработает при её фактическом вызове. Для диагностики проверьте терминальную операцию, размер источника и возможное короткое замыкание. При `count()` над потоком известного размера реализация может пропустить стадии, которые не меняют число элементов.

**1. `peek` для временного логирования** — посмотреть, что приходит на вход и выход каждой операции:
```java
List<String> result = users.stream()
    .peek(u -> log.debug("Before filter: {}", u))
    .filter(User::isActive)
    .peek(u -> log.debug("After filter: {}", u))
    .map(User::getName)
    .toList();
```

**2. Разбиение цепочки на переменные:**
```java
// Вместо одной длинной цепочки
Stream<User> activeUsers = users.stream().filter(User::isActive);
Stream<String> names = activeUsers.map(User::getName);
List<String> result = names.sorted().toList();
```

**3. Breakpoints в IDE:** IntelliJ IDEA поддерживает breakpoints внутри лямбд — ставьте breakpoint на строку с лямбдой, а не на всю цепочку.

**4. IntelliJ Stream Debugger:** `Trace Current Stream Chain` показывает состояние данных после каждой операции в виде таблицы. Доступен через иконку в debugger panel.

**5. Не оставляйте `peek` в production** — это отладочный инструмент, не часть бизнес-логики.

<a id="q33"></a>

## Q33. Когда лучше отказаться от `Stream` в пользу обычного цикла?

```text
// Java 16+. Требование: пропускать пустые строки, остановиться на STOP.
// Обработчик очередной строки объявляет checked IOException.
var rows = List.of("Ada", "", "Bo", "STOP", "Eve");
// Как выразить управление обходом и передать IOException вызывающему коду?
```

На заданном списке цикл обработает `Ada` и `Bo`. Пустую строку пропустит `continue`, а `break` на `STOP` оставит `Eve` необработанной. Если обработчик бросит `IOException`, метод может объявить её через `throws`.

Stream удобен для линейных преобразований «отфильтровать → преобразовать → собрать». Обычный цикл может яснее выразить сложное управление потоком и изменение нескольких структур. На горячем пути производительность сравнивают измерением. Цикл предпочтителен, когда:

**1. Сложный control flow** – `break`, `continue`, множественные условия выхода. Внутри лямбды `forEach` нельзя выполнить `break` терминального обхода. Для простой проверки существования или отсечения префикса есть специальные short-circuit операции.
```java
// Stream не поддерживает break из середины pipeline
// Цикл — яснее
for (User user : users) {
    if (user.isBlocked()) continue;
    if (user.isSuperAdmin()) break;
    process(user);
}
```

**2. Мутация нескольких структур:**
```java
// Цикл — понятнее, когда нужно обновлять несколько Map/List
Map<String, Integer> counts = new HashMap<>();
List<String> errors = new ArrayList<>();
for (Record r : records) {
    if (r.isValid()) {
        counts.merge(r.getCategory(), 1, Integer::sum);
    } else {
        errors.add(r.getError());
    }
}
```

**3. Checked exceptions.** Стандартные интерфейсы `Predicate`, `Function` и `Consumer` не объявляют checked exceptions. Обычный цикл позволяет передать такое исключение вызывающему коду.

**4. Performance-critical hot path** — минимальная абстракция, предсказуемое поведение.

**5. Один элемент** — `if`/`else` читабельнее, чем `Stream.of(x).filter(...).map(...).findFirst()`.

<a id="q34"></a>

## Q34. Как писать читабельный `Stream`-код в production?

```java
// Java 16+. Правило допуска повторяется в нескольких обработчиках.
record User(int age, boolean active, boolean bot) {}
var users = List.of(new User(20, true, false), new User(18, true, false));
var eligible = users.stream()
    .filter(u -> u.age() > 18 && u.active() && !u.bot())
    .toList();
// Как выразить правило в коде, сохранив фильтрацию и порядок?
```

Главный принцип: цепочка должна читаться как описание намерения, а не как головоломка. Несколько правил, которые этого добиваются.

**1. Именованные предикаты и маперы** — вынесите сложное условие в переменную или метод с говорящим именем, чтобы из цепочки было видно «что», а не «как»:
```java
// Плохо — сложная инлайн-лямбда
users.stream()
    .filter(u -> u.getAge() > 18 && u.isActive() && u.getRole() != Role.BOT)
    .toList();

// Хорошо — читаемый предикат
Predicate<User> isEligible = u -> u.getAge() > 18
    && u.isActive()
    && u.getRole() != Role.BOT;
users.stream().filter(isEligible).toList();

// Ещё лучше — метод
users.stream().filter(this::isEligible).toList();
```

**2. Одна операция — одна строка:**
```java
List<OrderDto> result = orders.stream()
    .filter(Order::isPaid)
    .sorted(Comparator.comparing(Order::getCreatedAt).reversed())
    .map(orderMapper::toDto)
    .limit(50)
    .toList();
```

**3. Следите за сложностью цепочки.** Выносите шаги в методы, когда это проясняет бизнес-логику; универсального предела по числу операций нет.

**4. Комментируйте нетривиальную бизнес-логику**, а не механику Stream API.

<a id="q35"></a>

## Q35. Какие типичные ошибки допускают при работе со `Stream`?

```java
// OpenJDK 26. Источник конечный, переменная stream одна.
var stream = List.of("Ada", "Eve").stream().filter(n -> n.length() == 3);
long count = stream.count();
var byLength = stream.collect(Collectors.toMap(String::length, s -> s));
// Какая проблема возникает первой? Что обнаружится со свежим Stream?
```

В видимой вводной OpenJDK сначала обнаружит повторное использование Stream. Свежий поток дойдёт до сборки и обнаружит отдельную ошибку, повтор ключа 3.

Большинство ошибок со стримами — следствие непонимания двух свойств: стрим одноразовый и ленивый. Отсюда же типовые грабли.

**1. Повторное использование Stream** — после терминальной операции поток потреблён, повторная операция запрещена:
```java
Stream<String> stream = list.stream().filter(s -> !s.isEmpty());
long count = stream.count();
List<String> result = stream.toList(); // IllegalStateException!
```

**2. Бесконечный стрим без limit:**
```java
// Если вызвать toList у этого pipeline, sorted будет ждать конца входа.
var pipeline = Stream.iterate(0, n -> n + 1).sorted().limit(5);
```

**3. Забытая терминальная операция** — без неё ленивый pipeline не запустится, и побочные эффекты в промежуточных операциях не сработают:
```java
// Ничего не произойдёт! peek — промежуточная, нет terminal op
users.stream()
    .filter(User::isActive)
    .peek(u -> emailService.send(u)); // побочный эффект не выполнится
```

**4. toMap без merge function:**
```java
// IllegalStateException при дубликатах ключей
Map<String, User> byName = users.stream()
    .collect(Collectors.toMap(User::getName, Function.identity()));
// Два пользователя с одинаковым именем — исключение!
```

**5. Модификация источника во время Stream:**
```java
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
list.stream()
    .filter(s -> !s.equals("b"))
    .forEach(s -> list.remove(s));  // нарушение контракта non-interference
```

Для неконкурентного источника изменение во время обхода нарушает контракт. Конкретное исключение и состояние списка после него не гарантированы. Для удаления по предикату из этого списка подходит `removeIf` как отдельная операция.

**6. forEach вместо collect для накопления результата** — см. Q17.

---

<a id="q36"></a>

## Q36. Что даёт `Stream.gather()` и Gatherers API (Java 22+)?

```java
// Java 24+, без preview. Список задан в encounter order.
var values = List.of(1, 2, 3, 4, 5);
var result = values.stream()
    .gather(Gatherers.windowSliding(3))
    .map(w -> w.get(0) + w.get(2))
    .limit(2)
    .toList();
// Какие результаты даёт композиция и можно ли продолжить после gather?
```

В сценарии с пятью элементами все скользящие окна имеют размер 3. Последующий `map` вычисляет суммы крайних значений, а `limit` оставляет `[4, 6]`. Если вход непустой и короче трёх элементов, `windowSliding(3)` выдаст одно неполное окно. Перед `get(2)` для входа неизвестной длины нужна проверка размера окна или явный отбор только полных окон.

**Gatherers API** (preview в Java 22–23, постоянный API с Java 24) позволяет писать **собственные промежуточные операции**. `Collector` расширяет терминальную сборку, а `Gatherer` — промежуточную обработку. Раньше для окон и накопления между элементами обычно требовался собственный `Spliterator`, внешняя библиотека или сложная логика вне Stream.

До Java 22 в стандартном API не было готовой промежуточной операции скользящего окна. Для Java 22 и 23 нужны соответственно JDK 22 или 23 и флаг `--enable-preview` при компиляции и запуске. Начиная с Java 24 флаг для Gatherers не нужен.

**`Stream.gather(Gatherer<T,A,R>)` — новая промежуточная операция:**

```java
import java.util.stream.Gatherers;

List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);

// Встроенный Gatherer: скользящее окно
List<List<Integer>> windows = numbers.stream()
    .gather(Gatherers.windowSliding(3))
    .toList();
// [[1,2,3], [2,3,4], [3,4,5], [4,5,6], [5,6,7], [6,7,8]]

// Фиксированное окно (без перекрытий)
List<List<Integer>> fixed = numbers.stream()
    .gather(Gatherers.windowFixed(3))
    .toList();
// [[1,2,3], [4,5,6], [7,8]]

// scan — running total (накопленный результат)
List<Integer> runningSum = numbers.stream()
    .gather(Gatherers.scan(() -> 0, Integer::sum))
    .toList();
// [1, 3, 6, 10, 15, 21, 28, 36]

// fold выдаёт итоговое накопленное значение; scan выдаёт промежуточные значения

// mapConcurrent — параллельный map с ограничением concurrency
List<String> results = urls.stream()
    .gather(Gatherers.mapConcurrent(4, url -> fetch(url)))
    .toList();
// Выполняет fetch параллельно, но максимум 4 одновременно
```

**Кастомный Gatherer — группировка по последовательным элементам:**
```java
// Gatherer для группировки соседних одинаковых элементов (run-length encoding)
Gatherer<Integer, List<Integer>, List<Integer>> groupConsecutive =
    Gatherer.ofSequential(
        ArrayList::new, // initializer
        (state, element, downstream) -> { // integrator
            if (!state.isEmpty() && state.get(state.size()-1).equals(element)) {
                state.add(element);
            } else {
                if (!state.isEmpty() && !downstream.push(new ArrayList<>(state))) {
                    return false;
                }
                state.clear();
                state.add(element);
            }
            return true;
        },
        (state, downstream) -> { // finisher
            if (!state.isEmpty() && !downstream.isRejecting()) {
                downstream.push(List.copyOf(state));
            }
        }
    );

List.of(1,1,2,2,2,3,1,1).stream()
    .gather(groupConsecutive)
    .toList();
// [[1,1], [2,2,2], [3], [1,1]]
```

**Встроенные Gatherers (Java 24):**

| Gatherer | Описание |
|----------|----------|
| `windowFixed(n)` | Фиксированные окна по n элементов |
| `windowSliding(n)` | Скользящее окно шириной n |
| `scan(init, fn)` | Running accumulation (prefix scan) |
| `fold(init, fn)` | Свёртка с итоговым значением |
| `mapConcurrent(n, fn)` | Параллельный map, ≤n одновременно |

---

<a id="q37"></a>

## Q37. Как работает `Collectors.teeing()` (двойной сборщик)?

```java
// Java 16+. Вход конечный и непустой. Оба downstream дают Optional<Integer>.
var values = List.of(5, 3, 8, 1, 9, 2, 7);
var result = values.stream().collect(Collectors.teeing(
    Collectors.minBy(Integer::compareTo),
    Collectors.maxBy(Integer::compareTo),
    (min, max) -> Map.entry(min.orElseThrow(), max.orElseThrow())));
// Где вызывается merger и сколько обходов источника нужно?
```

В видимом примере запись `Map.entry` содержит минимум 1 и максимум 9. Merger получает оба `Optional` после накопления и завершения downstream.

**`Collectors.teeing()`** (Java 12) передаёт каждый элемент двум коллекторам и сводит их результаты функцией слияния. Главная ценность – один проход по данным вместо двух. Merger получает результаты downstream после их finisher. Композит сохраняет `CONCURRENT` и `UNORDERED` только при наличии соответствующей характеристики у обоих downstream. `IDENTITY_FINISH` у него отсутствует. Для бесконечного источника такой терминальный сборщик сам по себе не завершится.

**Сигнатура:**
```java
static <T, R1, R2, R> Collector<T, ?, R> teeing(
    Collector<? super T, ?, R1> downstream1,
    Collector<? super T, ?, R2> downstream2,
    BiFunction<? super R1, ? super R2, R> merger
)
```

**Пример: min и max за один проход:**
```java
List<Integer> numbers = List.of(5, 3, 8, 1, 9, 2, 7);

record MinMax(int min, int max) {}

MinMax minMax = numbers.stream()
    .collect(Collectors.teeing(
        Collectors.minBy(Integer::compareTo),
        Collectors.maxBy(Integer::compareTo),
        (min, max) -> new MinMax(min.orElseThrow(), max.orElseThrow())
    ));
// MinMax[min=1, max=9]
```

**Пример: среднее и количество одновременно:**
```java
record Stats(double avg, long count) {}

List<Double> values = List.of(1.0, 2.0, 3.0, 4.0, 5.0);

Stats stats = values.stream()
    .collect(Collectors.teeing(
        Collectors.averagingDouble(Double::doubleValue),
        Collectors.counting(),
        Stats::new
    ));
// Stats[avg=3.0, count=5]
```

**Пример: разбить на два списка по условию за один проход:**
```java
record Partitioned<T>(List<T> matched, List<T> rest) {}

List<String> words = List.of("apple", "banana", "apricot", "cherry", "avocado");

Partitioned<String> result = words.stream()
    .collect(Collectors.teeing(
        Collectors.filtering(s -> s.startsWith("a"), Collectors.toList()),
        Collectors.filtering(s -> !s.startsWith("a"), Collectors.toList()),
        Partitioned::new
    ));
// matched: [apple, apricot, avocado], rest: [banana, cherry]
```

**Вложенный teeing:**
```java
// Java 16+. Два уровня teeing, один обход источника.
record CountAndAverage(long count, double average) {}
record Summary(int sum, long count, double average) {}

var summary = List.of(5, 3, 8, 1, 9, 2, 7).stream()
    .collect(Collectors.teeing(
        Collectors.summingInt(Integer::intValue),
        Collectors.teeing(
            Collectors.counting(),
            Collectors.averagingInt(Integer::intValue),
            CountAndAverage::new
        ),
        (sum, stats) -> new Summary(sum, stats.count(), stats.average())
    ));
// Summary[sum=35, count=7, average=5.0]
```

**Когда использовать `teeing`:**
- Нужно два агрегата за один проход по данным
- Источник ленивый или одноразовый; бесконечный поток сначала нужно ограничить
- Производительность критична: избегаем двойной материализации коллекции

---

<a id="q38"></a>

## Q38. В чём разница между `flatMap` и `mapMulti` (Java 16) и что с производительностью?

```java
// OpenJDK 26. Обе цепочки читают один и тот же упорядоченный список.
var values = List.of(1, 2, 3);
var a = values.stream().flatMap(n -> Stream.of(n, n * 10)).toList();
var b = values.stream().<Integer>mapMulti((n, out) -> {
    out.accept(n);
    out.accept(n * 10);
}).toList();
// Что совпадает в результатах и что известно об аллокациях?
```

Обе цепочки из вводной дают `[1, 10, 2, 20, 3, 30]`. В обычном объектном pipeline OpenJDK 26 переопределяет `mapMulti` и передаёт элементы downstream напрямую. Сколько объектов останется после оптимизаций JVM, определяют профилированием.

Обе операции решают задачу «один элемент → несколько результатов». `flatMap` получает поток результатов, `mapMulti` передаёт их в `Consumer`. Для `mapMulti` возможен выигрыш по аллокациям, но его реализация по умолчанию сама использует буфер и `flatMap`; выбор проверяют профилированием.

**flatMap — классический подход:**
```java
// flatMap: для каждого элемента создаётся промежуточный Stream
List<Integer> result = List.of(1, 2, 3).stream()
    .flatMap(n -> Stream.of(n, n * 10))
    .toList();
// [1, 10, 2, 20, 3, 30]

// Для каждого n создаётся Stream.of(n, n*10) — дополнительные аллокации
```

**mapMulti в OpenJDK 26:**
```java
// mapMulti: Consumer<R> downstream — элементы передаются напрямую
List<Integer> result = List.of(1, 2, 3).stream()
    .<Integer>mapMulti((n, consumer) -> {
        consumer.accept(n);
        consumer.accept(n * 10);
    })
    .toList();
// [1, 10, 2, 20, 3, 30]
// В этом mapper нет внутренних Stream. Аллокации pipeline зависят от реализации.
```

**Где удобно использовать mapMulti:**
```java
// 1. Когда количество элементов на выходе мало или непредсказуемо
List<String> words = List.of("hello world", "foo", "bar baz qux");
List<String> longWords = words.stream()
    .<String>mapMulti((sentence, consumer) -> {
        for (String word : sentence.split(" ")) {
            if (word.length() > 3) consumer.accept(word);  // условная передача
        }
    })
    .toList();

// 2. При раскрытии дерева/вложенных структур
record Node(String value, List<Node> children) {}

void flatten(Node node, Consumer<String> consumer) {
    consumer.accept(node.value());
    for (Node child : node.children()) {
        flatten(child, consumer); // рекурсия без Stream
    }
}

List<String> allValues = List.of(root).stream()
    .<String>mapMulti(this::flatten)
    .toList();
```

**Сравнение производительности:**

| Критерий | flatMap | mapMulti |
|----------|---------|----------|
| Аллокации | Поток результатов для каждого элемента | Зависят от реализации; default использует буфер и flatMap |
| Форма mapper | Возвращает Stream результатов | Передаёт результаты в Consumer в ходе вызова |
| Ленивость | Полная | Полная |
| Производительность | Зависит от входа и реализации | Зависит от входа и реализации |
| Когда использовать | Обычно | Горячие пути, много элементов |

**Практическое правило:**
- **flatMap** — по умолчанию: читабельнее, производительность обычно достаточна
- **mapMulti** — когда профилировщик показывает, что flatMap создаёт GC pressure

---

<a id="q39"></a>

## Q39. Что такое `ForkJoinPool.commonPool()` и как использовать custom pool для параллельных стримов?

```text
OpenJDK 26. Из main обрабатывают упорядоченный список из 100 URL одним обходом.
Каждый вызов mapper выполняет ровно один синхронный fetch и ждёт его завершения.
Ожидание в fetch может использовать ForkJoinPool.managedBlock.
В рамках этого обхода одновременно разрешено не более четырёх вызовов fetch.
На выходе нужен список результатов в порядке URL. Другие задачи используют commonPool.
Сравните ограничение конкурентности, выбор пула и порядок результатов.
```

В OpenJDK 26 при запуске parallel Stream из `main` фоновые fork-задачи обычно используют `ForkJoinPool.commonPool()`. Вызывающий поток тоже может обрабатывать элементы. Блокирующая работа может занять его потоки и задержать другие задачи. Вложенный запуск в собственном пуле изолирует его fork-задачи в OpenJDK. Stream API не закрепляет этот механизм, а целевой параллелизм пула не задаёт максимума одновременных вызовов `fetch` в одном обходе. Например, четыре mapper могут одновременно ждать внутри `ForkJoinPool.managedBlock`. Пул может подключить дополнительного работника для компенсации блокировки, и тогда пятый mapper того же обхода начнёт `fetch` до завершения первых четырёх.

**ForkJoinPool.commonPool() — особенности:**
```java
// Параллелизм зависит от числа доступных процессоров и настроек JVM
System.out.println(ForkJoinPool.commonPool().getParallelism());
// При необходимости свойство java.util.concurrent.ForkJoinPool.common.parallelism
// задают при запуске JVM, до инициализации общего пула.
```

**Проблема "пула по умолчанию":**
```java
// ПЛОХО: блокирующие операции в parallel stream → исчерпывают commonPool
List<String> results = urls.parallelStream()
    .map(url -> httpClient.get(url)) // блокирует поток!
    .toList();
// Другие задачи в общем пуле могут получить меньше доступных работников
```

**Custom ForkJoinPool — изоляция параллельных задач:**
```java
// Запускаем parallel stream в отдельном пуле
ForkJoinPool customPool = new ForkJoinPool(4);

try {
    List<String> results = customPool.submit(() ->
        urls.parallelStream()
            .map(this::fetchUrl)
            .toList()
    ).get();
} finally {
    customPool.shutdown();
}
```

**Ограничение конкурентности через Gatherers (Java 24+ без preview):**
```java
// mapConcurrent задаёт верхнюю границу одновременно выполняемых mapper.
List<String> results = urls.stream()
    .gather(Gatherers.mapConcurrent(4, this::fetchUrl))
    .toList();
// Не больше четырёх одновременных вызовов mapper в этом обходе.
// Результаты сохраняют encounter order источника.
```

При одном синхронном `fetchUrl` на mapper этот предел распространяется на незавершённые вызовы `fetchUrl` данного обхода. Если несколько обходов делят один общий лимит, им нужен общий ограничитель. Если mapper запускает фоновые запросы и возвращается до их окончания, такие запросы требуют отдельного ограничения.

**Virtual Threads + Stream для I/O (Java 21+):**

В примере создаётся по задаче на URL. Если у сервиса есть лимит одновременных запросов, его нужно задать отдельно.
```java
// Один из вариантов для I/O-bound параллелизма
try (ExecutorService vte = Executors.newVirtualThreadPerTaskExecutor()) {
    List<CompletableFuture<String>> futures = urls.stream()
        .map(url -> CompletableFuture.supplyAsync(() -> fetchUrl(url), vte))
        .toList();

    List<String> results = futures.stream()
        .map(CompletableFuture::join)
        .toList();
}

```

**Выбор подхода:**

| Задача | Подход |
|--------|--------|
| CPU-bound, малые данные | Обычно последовательная обработка; измерить издержки parallel |
| CPU-bound, изоляция | Custom ForkJoinPool |
| IO-bound | Виртуальные потоки или `Gatherers.mapConcurrent` на Java 24+ |
| Ограниченная concurrency | `Gatherers.mapConcurrent(n, fn)` |

---

<a id="q40"></a>

## Q40. Когда `peek()` уместен при отладке Stream, а когда нет?

```java
// OpenJDK 26. Источник ArrayList, размер известен. Между peek и count
// нет стадий, меняющих число элементов. Второй обход создаётся отдельно.
var values = new ArrayList<>(List.of("Ada", "Bo", "Eve"));
long a = values.stream().peek(System.out::println).count();
var b = values.stream().peek(System.out::println).limit(1).toList();
// Что гарантировано о результатах и наблюдаемых вызовах peek?
```

В примере OpenJDK 26 возвращает `a = 3` без вывода из первого `peek`. Второй обход возвращает `[Ada]` и выводит `Ada`. Точный журнал относится к этому запуску и реализации.

**`peek()`** — промежуточная операция с `Consumer<T>`, предназначенная прежде всего для отладки. Её действие может не вызываться для всех элементов из-за короткого замыкания и оптимизаций, поэтому критичную бизнес-логику в неё не помещают.

Почему `peek()` опасен для бизнес-логики:
- Он промежуточный и ленивый: без терминальной операции тело `peek` вообще не выполнится.
- Порядок и факт вызова не гарантированы – особенно на parallel streams, где элементы идут вразнобой по потокам. Stream API позволяет реализации пропускать стадии, когда это не меняет терминальный результат. Например, OpenJDK вычисляет `count` по размеру ArrayList, если промежуточные шаги не меняют число элементов.

**Правильное использование peek() — логирование:**
```java
// ХОРОШО: логирование промежуточных значений при отладке
List<String> result = names.stream()
    .filter(s -> s.length() > 3)
    .peek(s -> log.debug("After filter: {}", s))
    .map(String::toUpperCase)
    .peek(s -> log.debug("After map: {}", s))
    .toList();
```

**Распространённые ошибки с peek():**

```java
// ОШИБКА 1: peek() без терминальной операции — ничего не выполнится!
users.stream()
    .filter(User::isActive)
    .peek(u -> emailService.send(u)); // side effect НЕ выполнится!
// Нет terminal operation → lazy evaluation → ноль итераций

// ОШИБКА 2: модификация объектов через peek()
// Технически работает, но антипаттерн
orders.stream()
    .peek(order -> order.setStatus("PROCESSED")) // мутация!
    .collect(Collectors.toList());
// Лучше использовать map() и возвращать новый объект

// Обязательное сохранение выполняется после подготовки результата.
List<Item> ready = stream.toList();
ready.forEach(database::save);
// List.forEach обходит готовый список в его порядке.
```

**Почему peek() плохо для side effects:**
```java
// peek() на parallel stream — порядок не определён
List.of(1, 2, 3, 4, 5).parallelStream()
    .peek(n -> System.out.println("Thread: " + Thread.currentThread().getName() + ", n=" + n))
    .toList();
// Порядок сообщений не гарантирован. Результат toList упорядочен.
```

**Альтернативы peek() для production-кода:**
```java
// Для трансформации map строит новые значения через Order.withStatus.
List<Order> processed = orders.stream()
    .map(order -> order.withStatus("PROCESSED"))
    .toList();

// Если нужна мутация существующих объектов, выполните её отдельным шагом.
// Это самостоятельный сценарий с изменяемым Order.
orders.forEach(order -> order.setStatus("PROCESSED"));

// map вычисляет результат. Его побочный эффект также может быть пропущен.
List<String> result = names.stream()
    .filter(s -> s.length() > 3)
    .map(s -> {
        if (log.isDebugEnabled()) log.debug("Processing: {}", s);
        return s.toUpperCase();
    })
    .toList();
```

**Правило:** используйте `peek()` для наблюдения за pipeline, а обязательные эффекты выполняйте отдельным шагом. Когда важен порядок действий по encounter order, используйте последовательный цикл или `forEachOrdered` на упорядоченном Stream. При отладке учитывайте, что даже терминальная операция не гарантирует вызов `peek()` для каждого элемента.

---

<a id="q41"></a>

## Q41. Как работают `Stream.takeWhile()` и `dropWhile()` (Java 9)?

```java
// Java 16+. Здесь предикат снова истинен после первого нарушения.
var values = List.of(1, 2, 5, 3, 6);
var a = values.stream().takeWhile(n -> n < 5).toList();
var b = values.stream().dropWhile(n -> n < 5).toList();
var c = values.stream().filter(n -> n < 5).toList();
// Как изменятся гарантии a и b при unordered()?
```

У упорядоченного источника результаты из вводной равны `[1, 2]`, `[5, 3, 6]` и `[1, 2, 3]`. Классификация short-circuit относится к самой операции. Потребление всего источника зависит и от последующих стадий.

**`takeWhile()`** и **`dropWhile()`** (Java 9) отрезают часть упорядоченного потока по условию: `takeWhile` берёт элементы с начала, **пока** предикат истинен, и останавливается на первом ложном; `dropWhile` симметрично выбрасывает начало, пока предикат истинен, и отдаёт всё после.

На упорядоченном потоке `takeWhile` берёт начальный префикс до первого нарушения и может завершить обход досрочно. `dropWhile` пропускает такой префикс, затем отдаёт остаток. `filter` отбирает подходящие элементы независимо от их позиции.

**takeWhile() — брать элементы, пока условие выполняется:**
```java
// Берём числа, пока они < 5 (останавливаемся при первом нарушении)
List<Integer> result = Stream.of(1, 2, 3, 4, 5, 6, 7)
    .takeWhile(n -> n < 5)
    .toList();
// [1, 2, 3, 4]  — останавливается на 5, дальше не смотрит

// Отличие от filter():
Stream.of(1, 2, 3, 4, 5, 6, 7)
    .filter(n -> n < 5)
    .toList();
// На этом входе результат совпадает. В видимой вводной filter вернёт ещё и 3.

// Важно: если первый элемент не удовлетворяет условию — результат пустой
Stream.of(5, 1, 2, 3)
    .takeWhile(n -> n < 5)
    .toList();
// []  — 5 не < 5, остановились сразу
```

**dropWhile() — пропускать элементы, пока условие выполняется:**
```java
// Пропускаем, пока < 5, затем берём всё остальное
List<Integer> result = Stream.of(1, 2, 3, 4, 5, 6, 7)
    .dropWhile(n -> n < 5)
    .toList();
// [5, 6, 7]

// Если условие ни разу не выполнилось — возвращает всё
Stream.of(5, 6, 7)
    .dropWhile(n -> n < 5)
    .toList();
// [5, 6, 7]
```

**Практические примеры:**

Encounter order списка может отражать порядок поступления логов. Для времён `[5, 15, 25, 18]` и интервала `[10, 20)` цепочка с префиксами вернёт `[15]`, поскольку остановится на `25`. Проверка интервала через `filter` сохранит обе записи в порядке поступления, `[15, 18]`.

```java
// 1. Интервал [startDate, endDate) при обходе логов
// в порядке неубывания timestamp. Равные значения допустимы.
List<LogEntry> recentLogs = allLogs.stream()
    .dropWhile(log -> log.getTimestamp().isBefore(startDate))
    .takeWhile(log -> log.getTimestamp().isBefore(endDate))
    .toList();

// При произвольном порядке поступления проверяем каждую запись.
List<LogEntry> matchingLogs = allLogs.stream()
    .filter(log -> !log.getTimestamp().isBefore(startDate)
        && log.getTimestamp().isBefore(endDate))
    .toList();

// 2. Парсинг CSV: пропустить заголовки
List<String> dataRows = lines.stream()
    .dropWhile(line -> line.startsWith("#") || line.startsWith("//"))
    .toList();

// 3. Числа Фибоначчи до 100:
Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
    .mapToInt(f -> f[0])
    .takeWhile(n -> n <= 100)
    .forEach(System.out::println);
// 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89
```

**Поведение на потоке без encounter order:**
```java
// На неупорядоченном parallel stream поведение непредсказуемо!
Set<Integer> set = Set.of(1, 2, 3, 4, 5, 6);
set.parallelStream()
    .takeWhile(n -> n < 4)
    .toList();
// Результат непредсказуем: Set не имеет гарантированного порядка

// При смешанном входе возможны любые подмножества подходящих элементов.
```

Если источник неупорядочен и подходит лишь часть элементов, `takeWhile` может взять любое подмножество подходящих элементов, включая пустое, а `dropWhile` может удалить такое подмножество. Если подходят все или не подходит ни один, результат однозначен. `dropWhile` сам по себе не завершает поток досрочно.

| Операция | Проходит все элементы? | Короткое замыкание? |
|----------|----------------------|---------------------|
| `filter()` | Да при полном потреблении результата | Нет |
| `takeWhile()` | Нет (stop при false) | Да |
| `dropWhile()` | Отбрасывает совпадающий префикс, затем передаёт остаток | Нет |
| `limit(n)` | Нет | Да |

---

<a id="q42"></a>

## Q42. Что важно знать про primitive streams: `IntStream.range()`, `summaryStatistics()` и boxing overhead?

```java
// Java 8+. Сравните диапазоны с одинаковыми границами и типы сумм.
IntSummaryStatistics a = IntStream.range(0, 5).summaryStatistics();
IntSummaryStatistics b = IntStream.rangeClosed(0, 5).summaryStatistics();
int sum = IntStream.rangeClosed(1, 1_000_000).sum();
long total = LongStream.rangeClosed(1, 1_000_000).sum();
// Какие значения сохраняются без переполнения и где происходит boxing?
```

**Primitive Streams** (`IntStream`, `LongStream`, `DoubleStream`) обрабатывают примитивные значения без обязательной упаковки каждого элемента. Числовые формы `sum`, `average` и `summaryStatistics` отсутствуют у `Stream<Integer>`, а объектные `min` и `max` требуют компаратор. Реальный выигрыш по времени и памяти зависит от данных и реализации JVM.

**IntStream.range() и rangeClosed():**
```java
// range: [startInclusive, endExclusive)
IntStream.range(0, 5).toArray();       // [0, 1, 2, 3, 4]
IntStream.rangeClosed(0, 5).toArray(); // [0, 1, 2, 3, 4, 5]

// Практические применения:
// 1. Вместо for-loop
IntStream.range(0, list.size())
    .forEach(i -> process(list.get(i), i)); // с индексом!

// 2. Генерация данных
List<String> ids = IntStream.rangeClosed(1, 100)
    .mapToObj(i -> "ID-" + i)
    .toList();

// 3. Параллельная обработка индексов
IntStream.range(0, array.length)
    .parallel()
    .forEach(i -> array[i] = compute(i));
```

**summaryStatistics() — агрегация за один проход:**
```java
// Получаем count, sum, min, max, average одновременно!
IntSummaryStatistics stats = IntStream.of(3, 1, 4, 1, 5, 9, 2, 6)
    .summaryStatistics();

System.out.println(stats.getCount());   // 8
System.out.println(stats.getSum());     // 31
System.out.println(stats.getMin());     // 1
System.out.println(stats.getMax());     // 9
System.out.println(stats.getAverage()); // 3.875

// То же для double:
DoubleSummaryStatistics dStats = prices.stream()
    .mapToDouble(Product::getPrice)
    .summaryStatistics();
```

У `IntStream.sum()` результат типа `int`. В видимом примере после переполнения получается 1 784 293 664, а `LongStream.sum()` возвращает 500 000 500 000. Для суммы до миллиона подходит `LongStream.sum()` или `IntSummaryStatistics.getSum()` с результатом `long`.

**Стоимость boxing:**
```java
// Объектный поток: значения представлены Integer.
Stream<Integer> boxed = Stream.of(1, 2, 3, 4, 5);
int boxedSum = boxed.reduce(0, Integer::sum); // операции с Integer могут требовать boxing

// IntStream обрабатывает примитивные int.
int primitiveSum = IntStream.of(1, 2, 3, 4, 5).sum();

// Разница на больших данных:
// У Stream<Integer> нет метода sum(); для числовой суммы используют mapToInt или reduce

// Приблизительное среднее, когда преобразование BigDecimal в double допустимо.
List<Employee> employees = getEmployees();
OptionalDouble avgSalary = employees.stream()
    .mapToDouble(e -> e.getSalary().doubleValue())
    .average();
```

Для денежных расчётов с заданной точностью сохраняйте `BigDecimal` при суммировании и явно задавайте масштаб и режим округления при делении. Отдельно обработайте пустой набор.

**Конвертация между Stream<T> и IntStream:**
```java
// Stream<Integer> → IntStream (unbox)
IntStream intStream = Stream.of(1, 2, 3).mapToInt(Integer::intValue);

// IntStream → Stream<Integer> (box)
Stream<Integer> boxedStream = IntStream.of(1, 2, 3).boxed();

// IntStream → LongStream (расширение)
LongStream longStream = IntStream.of(1, 2, 3).asLongStream();
```

**Специализированные методы IntStream:**
```java
// sum, average, min, max — без collect()
int sum = IntStream.range(1, 101).sum();      // 5050
OptionalDouble avg = IntStream.of(1,2,3).average(); // OptionalDouble[2.0]
OptionalInt max = IntStream.of(5,3,8,1).max();      // OptionalInt[8]

// Собрать в массив — эффективно
int[] arr = IntStream.range(0, 10).toArray();

// toList() через boxed (Java 16+)
List<Integer> list = IntStream.range(0, 10).boxed().toList();
```

---

## See also

- [Java 8](java-8-interview.md) — лямбды, `FunctionalInterface`, `Optional` — основа для Stream API
- [Java Collections](java-collections-interview.md) — коллекции как источники стримов, `Spliterator`, `Iterable`
- [Java Concurrency](java-concurrency-interview.md) — `parallel streams`, `ForkJoinPool`, потокобезопасность в стримах
- [Java Core](java-core-interview.md) — базовые концепции: методы-ссылки, `Comparable`, `Comparator`
- [Java Generics](java-generics-interview.md) — дженерики в `Collector<T,A,R>`, `Function<T,R>`, type inference
- [Java 17-21](java-17-21-interview.md) — `Gatherers` API (Java 22+), `SequencedCollection` в Java 21
- [Java IO / NIO](java-io-nio-interview.md) — `Files.lines()`, `Files.walk()` возвращают `Stream<String>`/`Stream<Path>`
