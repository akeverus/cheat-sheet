---
title: "Вопросы на собеседовании: Java Types"
description: "Система типов Java: примитивы, обёртки, autoboxing, ссылочные типы, record, sealed, var, enum, generics, pattern matching, 38 вопросов с примерами кода"
tags:
  - interview
  - programming-languages
  - java-types-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Types"
  - "Java Types interview"
  - "Java типы собеседование"
prerequisites: []
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: `Java Types`

Система типов `Java` — фундаментальная тема на собеседованиях. Она охватывает примитивные и ссылочные типы, механизмы `autoboxing`/`unboxing`, классы-обёртки, современные конструкции (`record`, `sealed`, `var`) и правила приведения типов. Понимание этих концепций критично для написания корректного и производительного кода.

Примеры рассчитаны на Java 21 без preview. Более ранние минимальные версии указаны там, где они влияют на применимость.

## Полезные ссылки

### Официальная документация

- [Java Tutorial — Primitive Data Types](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html) — официальное руководство по примитивам
- [Java Language Specification, Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html), спецификация системы типов
- [Wrapper Classes in Java — Baeldung](https://www.baeldung.com/java-wrapper-classes) — обёртки и autoboxing
- [Java Primitives vs Objects — Baeldung](https://www.baeldung.com/java-primitives-vs-objects) — сравнение примитивов и объектов
- [Sealed Classes and Interfaces — Baeldung](https://www.baeldung.com/java-sealed-classes-interfaces) — sealed-классы
- [Java Type System Interview Questions — Baeldung](https://www.baeldung.com/java-type-system-interview-questions) — вопросы по системе типов с ответами

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Иерархия типов и `Object`**
- [Q1. (!) Опишите иерархию типов в Java. Какое место занимает `Object`?](#q1--опишите-иерархию-типов-в-java-какое-место-занимает-object)
- [Q2. В чём разница между примитивными и ссылочными типами?](#q2-в-чём-разница-между-примитивными-и-ссылочными-типами)
- [Q3. (!) Какие есть примитивные типы и каковы их характеристики?](#q3--какие-есть-примитивные-типы-и-каковы-их-характеристики)
- [Q4. В чём разница между `equals()` и `==`?](#q4-в-чём-разница-между-equals-и-)

**Классы-обёртки и `autoboxing`**
- [Q5. (!) Что такое классы-обёртки? Что такое `autoboxing` и `unboxing`?](#q5--что-такое-классы-обёртки-что-такое-autoboxing-и-unboxing)
- [Q6. (!) Что такое `Integer Cache` и как он влияет на сравнение?](#q6--что-такое-integer-cache-и-как-он-влияет-на-сравнение)
- [Q7. Какие подводные камни у `autoboxing`/`unboxing`?](#q7-какие-подводные-камни-у-autoboxingunboxing)
- [Q8. Примитивы vs обёртки: когда что использовать?](#q8-примитивы-vs-обёртки-когда-что-использовать)

**Классы, интерфейсы и наследование**
- [Q9. (!) В чём разница между `abstract class` и `interface`?](#q9--в-чём-разница-между-abstract-class-и-interface)
- [Q10. Каковы ограничения для членов типа `interface`?](#q10-каковы-ограничения-для-членов-типа-interface)
- [Q11. (!) В чём разница между `inner class` и `static nested class`?](#q11--в-чём-разница-между-inner-class-и-static-nested-class)
- [Q12. Есть ли множественное наследование в Java?](#q12-есть-ли-множественное-наследование-в-java)
- [Q13. Что такое анонимный класс?](#q13-что-такое-анонимный-класс)

**Проверка типа и приведение**
- [Q14. (!) Как проверить тип объекта во время выполнения?](#q14--как-проверить-тип-объекта-во-время-выполнения)
- [Q15. Что такое приведение типов (`casting`) и какие исключения оно вызывает?](#q15-что-такое-приведение-типов-casting-и-какие-исключения-оно-вызывает)

**Современные возможности: `record`, `sealed`, `var`**
- [Q16. (!) Что такое `record` и чем он отличается от обычного класса?](#q16--что-такое-record-и-чем-он-отличается-от-обычного-класса)
- [Q17. (!) Что такое `sealed class` и зачем он нужен?](#q17--что-такое-sealed-class-и-зачем-он-нужен)
- [Q18. В чём разница между `var` и явным типом?](#q18-в-чём-разница-между-var-и-явным-типом)
- [Q19. В чём разница между `final` классом и `sealed` классом?](#q19-в-чём-разница-между-final-классом-и-sealed-классом)

**`Enum`**
- [Q20. (!) Что такое `enum` и как он устроен внутри?](#q20--что-такое-enum-и-как-он-устроен-внутри)

**`Generics` и вариантность**
- [Q21. Что такое `type erasure` в `generics`?](#q21-что-такое-type-erasure-в-generics)
- [Q22. Что такое `wildcard` в `generics` и что такое `PECS`?](#q22-что-такое-wildcard-в-generics-и-что-такое-pecs)
- [Q23. Что такое ковариантность и контравариантность в контексте типов?](#q23-что-такое-ковариантность-и-контравариантность-в-контексте-типов)

**Массивы, `Optional`, сериализация**
- [Q24. В чём разница между примитивным массивом и ссылочным массивом?](#q24-в-чём-разница-между-примитивным-массивом-и-ссылочным-массивом)
- [Q25. Что такое `Optional` и когда его использовать?](#q25-что-такое-optional-и-когда-его-использовать)
- [Q26. Как типы влияют на сериализацию?](#q26-как-типы-влияют-на-сериализацию)

**Дополнительные темы**
- [Q27. Что такое `value-based` классы?](#q27-что-такое-value-based-классы)
- [Q28. Как типы связаны с перегрузкой методов?](#q28-как-типы-связаны-с-перегрузкой-методов)
- [Q29. Что такое локальный класс и когда его применять?](#q29-что-такое-локальный-класс-и-когда-его-применять)
- [Q30. Когда использовать абстрактный класс, а когда интерфейс?](#q30-когда-использовать-абстрактный-класс-а-когда-интерфейс)

**Современные возможности: расширенные темы**
- [Q31. (!) Как работает pattern matching в `switch` (Java 21)?](#q31--как-работает-pattern-matching-в-switch-java-21)
- [Q32. (!) Что такое `text blocks` и как они обрабатывают отступы?](#q32--что-такое-text-blocks-и-как-они-обрабатывают-отступы)
- [Q33. (!) Какие производительностные различия между примитивами и обёртками?](#q33--какие-производительностные-различия-между-примитивами-и-обёртками)
- [Q34. Какие подводные камни у `var` при выводе типов?](#q34-какие-подводные-камни-у-var-при-выводе-типов)
- [Q35. (!) `EnumSet` и `EnumMap` — зачем нужны и как устроены?](#q35--enumset-и-enummap--зачем-нужны-и-как-устроены)
- [Q36. Как `sealed class` работает с `permits` в разных файлах?](#q36-как-sealed-class-работает-с-permits-в-разных-файлах)
- [Q37. Что такое компактный конструктор `record` и каноническая форма?](#q37-что-такое-компактный-конструктор-record-и-каноническая-форма)
- [Q38. Что вернут два поиска в `Map` с ключом типа `record`, содержащим массив?](#q38-почему-record-с-массивом-не-находится-в-map-по-новому-ключу-с-теми-же-элементами)

## Q1. (!) Опишите иерархию типов в Java. Какое место занимает `Object`?

```text
В Java 21 для каждой строки отдельно определите, примет ли её компилятор и что
окажется в переменной при успехе.
Object a = new int[] {42};
Object b = 42;
Object c = () -> System.out.println("hello");
Object d = (Runnable) () -> System.out.println("hello");
```

```mermaid
flowchart LR
    A["new int[] {42}"] --> O["Переменная типа Object"]
    B["42"] --> O
    C["Лямбда без приведения"] --> O
    D["Лямбда с приведением к Runnable"] --> O
```

`a` и `b` компилируются. У `a` ссылка на массив `int[]`. Для `b` значение `42` сначала упаковывается в `Integer`, затем ссылка расширяется до `Object`. У `c` нет подходящего целевого функционального интерфейса. В `d` его задаёт приведение к `Runnable`. Поэтому сам элемент массива тоже можно передать в метод с параметром `Object`: применится boxing. [JLS §4.1–4.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.1), [§5.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.3), [§15.27.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.27.3)

`java.lang.Object` является корнем иерархии классов. Любой другой класс прямо или косвенно наследует от него. Ссылку на любой объект можно сохранить в переменной типа `Object`.

Массивы тоже объекты — даже массив примитивов. У них есть поле `length`, методы `Object` (`equals`, `hashCode`, `toString`), и любой массив можно присвоить переменной типа `Object`.

Граница проходит по **8 примитивным типам** (`boolean`, `byte`, `short`, `char`, `int`, `float`, `long`, `double`): они **не наследуются от `Object`**, потому что спецификация языка относит их к отдельной категории значений. При присваивании примитива переменной `Object` компилятор выполняет autoboxing: `Object value = 42` хранит ссылку на `Integer`. Параметром `List<int>` примитив быть не может; для элементов коллекции используют обёртку (см. Q5).

```mermaid
graph TD
    Object["java.lang.Object"]
    Object --> String["String"]
    Object --> Number["Number"]
    Object --> Boolean["Boolean"]
    Object --> Character["Character"]
    Object --> Enum["Enum&lt;E&gt;"]
    Object --> Array["Arrays (int[], String[])"]
    Number --> Integer["Integer"]
    Number --> Long["Long"]
    Number --> Double["Double"]
    Number --> Float["Float"]
    Number --> Short["Short"]
    Number --> Byte["Byte"]

    Primitives["Примитивы: int, long, double..."]
    style Primitives fill:#f96,stroke:#333
    style Object fill:#6af,stroke:#333
```

**Лямбда — особый случай.** Хотя в итоге это объект, присвоить её переменной типа `Object` напрямую нельзя: у лямбды нет собственного типа, её тип выводится из target type — функционального интерфейса. `Object` функциональным интерфейсом не является, поэтому компилятор не знает, какой интерфейс реализовать. Достаточно дать ему цель — и всё работает:

```java
// Ошибка компиляции: Object — не функциональный интерфейс
// Object obj = () -> System.out.println("hello");

// Рабочие варианты
Runnable r = () -> System.out.println("hello");
Object obj = r;  // upcast к Object
Object obj2 = (Runnable) () -> System.out.println("hello");  // cast + assign
```

## Q2. В чём разница между примитивными и ссылочными типами?

```text
В Java 21 создают new Counters(). Два выражения проверяют независимо друг от друга.
class Counters { int total; Integer pending; }
Counters c = new Counters();
int a = c.total + 1;
int b = c.pending + 1;
Что произойдёт при вычислении каждого выражения?
```

`a` получает `1`, поскольку значение поля `total` по умолчанию равно `0`. В `b` числовая операция пытается распаковать `pending`, где по умолчанию `null`. Это даёт `NullPointerException`. Правило значений по умолчанию относится к полям и элементам массива. Локальную переменную надо определённо присвоить до чтения. [JLS §4.12.5](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.5), [§5.1.8](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.8)

Коротко: **переменная примитивного типа содержит значение, а ссылочная переменная — ссылку на объект.** Отсюда вытекают все остальные различия — копирование, `null`, поведение в коллекциях и накладные расходы памяти.

| Характеристика | Примитивный тип | Ссылочный тип |
|---|---|---|
| Присваивание в `Object` | Boxing и расширение ссылки | Расширение ссылки, если оно требуется |
| Значение по умолчанию для поля/элемента массива | `0`, `false`, `\u0000` | `null` |
| Хранение | Значение хранится непосредственно в переменной или элементе массива | Переменная или элемент массива хранит ссылку; размещение объекта зависит от реализации JVM |
| Передача | По значению (копия) | Ссылка по значению (копия ссылки) |
| `null` | Не может быть `null` | Может быть `null` |
| Коллекции | Не могут храниться в `List`, `Map` | Могут храниться в коллекциях |
| Накладные расходы | Само значение не требует отдельного объекта | Отдельный объект обычно требует памяти сверх значения |

```java
// Примитив — значение копируется
int a = 10;
int b = a;   // b = 10, независимая копия
b = 20;      // a по-прежнему 10

// Копируется значение ссылки, объект общий
int[] arr1 = {1, 2, 3};
int[] arr2 = arr1;  // arr2 ссылается на тот же массив
arr2[0] = 99;       // arr1[0] тоже стал 99
```

**Ключевой нюанс:** Java всегда передаёт аргументы **по значению**. Для ссылочного типа по значению копируется сама ссылка — оба имени указывают на один объект, поэтому изменение его полей видно через обе переменные, но переприсваивание (`arr2 = new int[]{...}`) внутри метода исходную переменную не затрагивает.

Подробнее о хранении объектов в памяти — в [вопросах по JVM](../../jvm/jvm-interview.md).

## Q3. (!) Какие есть примитивные типы и каковы их характеристики?

```text
В Java 21 задают byte b = (byte) 0xFF; и char c = '\u00FF';
Какие числа окажутся в int x = b; и int y = c; и почему?
```

При сужении `0xFF` до `byte` остаются восемь единичных битов. Это `-1`, и расширение до `int` сохраняет знак. `char` хранит беззнаковое значение `255`, поэтому при расширении до `int` добавляются нулевые старшие биты. [JLS §4.2.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.1), [§5.1.2–5.1.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.2)

В Java **8 примитивных типов**. Спецификация фиксирует диапазоны целочисленных значений и форматы чисел с плавающей точкой. Фактическое размещение данных зависит от реализации JVM.

Целочисленные типы (`byte`, `short`, `int`, `long`) — **знаковые** (есть отрицательные значения). Единственное исключение — `char`: он беззнаковый и хранит одну кодовую единицу UTF-16 (0..65 535). Символ за пределами BMP представлен парой `char`.

| Тип | Размер | Диапазон | Значение по умолчанию | Обёртка |
|---|---|---|---|---|
| `boolean` | Размер не задан JLS* | `true`/`false` | `false` | `Boolean` |
| `byte` | 8 бит | -128 .. 127 | `0` | `Byte` |
| `short` | 16 бит | -32 768 .. 32 767 | `0` | `Short` |
| `char` | 16 бит | 0 .. 65 535 (кодовая единица UTF-16) | `'\u0000'` | `Character` |
| `int` | 32 бит | ≈ ±2.1 млрд | `0` | `Integer` |
| `long` | 64 бит | ≈ ±9.2 × 10¹⁸ | `0L` | `Long` |
| `float` | 32 бит | IEEE 754 | `0.0f` | `Float` |
| `double` | 64 бит | IEEE 754 | `0.0d` | `Double` |

*\* Размер хранения `boolean` спецификация языка не задаёт; он зависит от реализации JVM и способа хранения.*

```java
// Литералы
int decimal = 42;
int hex = 0x2A;          // 42 в шестнадцатеричной
int binary = 0b101010;   // 42 в двоичной
long big = 3_000_000_000L; // _ для читаемости, L — long
float f = 3.14f;         // f обязательна для float
double d = 3.14;         // double по умолчанию
char c = 'A';            // или '\u0041'
```

## Q4. В чём разница между `equals()` и `==`?

```text
Класс Key переопределяет equals() по id и наследует hashCode() из Object.
На OpenJDK 21 для двух разных экземпляров с id=7 получили:
a.equals(b) == true, a.hashCode() == 11, b.hashCode() == 22.
Что произойдёт при последовательных add(a) и add(b) в пустой HashSet<Key>?
```

В показанном `HashSet` оба добавления вернут `true`. Реализация OpenJDK 21 ищет совпадение по хешу и затем сравнивает равенство при совпадении хешей. В условии хеши различаются, хотя `equals()` возвращает `true`. Класс нарушает контракт `Object.hashCode()`: для равных объектов он должен возвращать одинаковое значение. Переопределение обоих методов по `id` возвращает корректное поведение: второе добавление возвращает `false`. [Java SE 21, Object.hashCode](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#hashCode()), [OpenJDK 21, HashSet](https://github.com/openjdk/jdk21u/blob/jdk-21.0.10-ga/src/java.base/share/classes/java/util/HashSet.java), [HashMap](https://github.com/openjdk/jdk21u/blob/jdk-21.0.10-ga/src/java.base/share/classes/java/util/HashMap.java)

Для двух ссылок `==` проверяет идентичность. Семантику `equals()` задаёт класс.

**`==`** — это оператор, его поведение зависит от типа операндов:
- Для примитивов сравнивает **значения** (`5 == 5` → `true`).
- Для ссылочных типов проверяет, обозначают ли операнды один объект или оба равны `null`. При числовом сравнении обёртки с примитивом возможен unboxing (Q7).

**`equals()`** — метод из `Object`. По умолчанию (унаследованная реализация) он делает ровно то же, что `==` — сравнивает ссылки. Поэтому осмысленное сравнение по содержимому работает только в классах, где `equals()` **переопределён** (`String`, обёртки, `record` и т.д.).

```java
String s1 = new String("hello");
String s2 = new String("hello");

s1 == s2;       // false — разные объекты в куче
s1.equals(s2);  // true — одинаковое содержимое

// Строковый пул (string interning)
String s3 = "hello";
String s4 = "hello";
s3 == s4;       // true — один объект из пула

// Integer cache: значения -128..127 кэшируются
Integer i1 = 127;
Integer i2 = 127;
i1 == i2;       // true — один объект из кэша

Integer i3 = 128;
Integer i4 = 128;
i3 == i4;       // результат зависит от расширения кэша; так не сравнивают значения
i3.equals(i4);  // true
```

> Для сравнения значений используйте корректно переопределённый `equals()` и согласованный с ним `hashCode()`; для проверки идентичности и сравнения с `null` подходит `==`. Вызывайте `equals()` у заведомо ненулевой ссылки или используйте `Objects.equals(a, b)`.

## Q5. (!) Что такое классы-обёртки? Что такое `autoboxing` и `unboxing`?

```text
В Java 21 map объявлена как Map<String, Integer> и содержит только пару ("a", 42).
Что произойдёт в каждой строке, если выполнить их независимо?
Integer a = map.get("a");
int b = map.get("a");
int c = map.get("missing");
```

```mermaid
flowchart LR
    M["Map: a → 42"] --> A["get(a) → Integer a"]
    M --> B["get(a) → int b"]
    M --> C["get(missing) → int c"]
```

`a` получает ссылку на `Integer`, `b` получает примитивное значение `42`. Для отсутствующего ключа `Map.get` возвращает `null`. В `c` ошибка возникает на unboxing при присваивании: `NullPointerException`. [JLS §5.1.7–5.1.8](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.7), [Java SE 21, Map.get](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html#get(java.lang.Object))

**Классы-обёртки** (`Wrapper classes`) — объектные аналоги примитивных типов: каждому примитиву соответствует свой класс (`int` → `Integer`, `boolean` → `Boolean` и т.д.). Они нужны там, где требуется именно объект, а не значение: generic-коллекции, `Optional<T>`, рефлексия, `null` как «нет значения».

`Autoboxing` преобразует примитив в обёртку. `Unboxing` выполняет обратное преобразование. Для `int` в JDK 21 `javac` использует вызовы `Integer.valueOf(...)` и `intValue()`. Фабрика может вернуть существующий экземпляр. Ошибки и возможные затраты рассмотрены в Q7.

```java
// Autoboxing: int → Integer (компилятор вставляет Integer.valueOf(42))
Integer boxed = 42;

// Unboxing: Integer → int (компилятор вставляет boxed.intValue())
int unboxed = boxed;

// Autoboxing в коллекциях — примитивы нельзя положить напрямую
List<Integer> list = new ArrayList<>();
list.add(10);         // autoboxing: 10 → Integer.valueOf(10)
int value = list.get(0); // unboxing: Integer → int
```

```mermaid
graph LR
    P["Примитив (int)"] -->|"autoboxing<br>Integer.valueOf()"| W["Обёртка (Integer)"]
    W -->|"unboxing<br>intValue()"| P
    style P fill:#ffa,stroke:#333
    style W fill:#adf,stroke:#333
```

Подробнее о влиянии обёрток на коллекции — в [вопросах по коллекциям](java-collections-interview.md).

## Q6. (!) Что такое `Integer Cache` и как он влияет на сравнение?

```text
Java 21, свежий процесс HotSpot со стандартными настройками кэша.
Integer a = 127, b = 127, c = 128, d = 128;
Что покажут a == b, c == d и c.equals(d)?
На какие результаты можно полагаться при переносе на другую JVM?
```

На указанном HotSpot результаты `true`, `false`, `true`. Для boxing литерала `127` совпадение ссылок гарантирует язык. Для `128` оно может зависеть от реализации и параметров процесса. Отдельно от boxing контракт `Integer.valueOf(int)` гарантирует переиспользование в диапазоне от `-128` до `127` и для вычисленных аргументов. [JLS §5.1.7](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.7), [Java SE 21, Integer.valueOf](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Integer.html#valueOf(int))

`Integer.valueOf(int)` кэширует готовые объекты для значений от **-128 до 127** (минимальная гарантия API) и для них всегда возвращает **один и тот же экземпляр**. Кэш существует ради экономии: маленькие целые встречаются на каждом шагу (счётчики, индексы, размеры), и нет смысла плодить тысячи одинаковых `Integer`.

Побочный эффект кэша — то, ради чего этот вопрос и задают на собеседовании: для значений из диапазона кэша `==` возвращает `true` (один объект), а за его пределами кэш **может** быть расширен. Поэтому `==` вне гарантированного диапазона зависит от реализации и настроек JVM; значения сравнивают через `equals()`.

```java
Integer a = 127;   // Integer.valueOf(127) — из кэша
Integer b = 127;   // тот же объект из кэша
System.out.println(a == b);      // true (один объект)
System.out.println(a.equals(b)); // true

Integer c = 128;   // вне гарантированного диапазона кэша
Integer d = 128;
System.out.println(c == d);      // не полагайтесь на результат
System.out.println(c.equals(d)); // true
```

**Важные детали:**
- В HotSpot верхнюю границу кэша можно увеличить через `-XX:AutoBoxCacheMax=N`; это настройка реализации
- JLS гарантирует идентичность результатов boxing одного и того же значения константного выражения типов `byte`, `short`, `int` и `long` в диапазоне от `-128` до `127`, `char` от `0` до `127` и обоих значений `boolean`.
- В OpenJDK 21 фабрики `Byte.valueOf`, `Short.valueOf` и `Long.valueOf` используют кэш от `-128` до `127`, `Character.valueOf` от `0` до `127`. У отдельных фабрик свои гарантии API. `Boolean.valueOf` возвращает `Boolean.TRUE` или `Boolean.FALSE`.
- Для `Float.valueOf()` и `Double.valueOf()` идентичность равных значений не гарантируется.

> **Для собеседования**: этот вопрос — классическая ловушка. Всегда используйте `equals()` для сравнения обёрток, а не `==`.

## Q7. Какие подводные камни у `autoboxing`/`unboxing`?

```text
На HotSpot 21 два вызова Integer.valueOf(200) вернули разные объекты x и y.
Integer missing = null;
Проверьте независимо: x == 200, x == y, missing == 0.
Как типы операндов меняют результат?
```

`x == 200` даёт `true` после unboxing. У `x == y` оба операнда ссылочные, а в условии объекты разные, поэтому результат `false`. `missing == 0` приводит к `NullPointerException`, поскольку для числового сравнения нужна распаковка. [JLS §15.21](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21)

Все ловушки происходят из одного факта: компилятор молча вставляет преобразования, и в коде они не видны. Поэтому легко не заметить ни `NPE` при разворачивании `null`, ни лишние аллокации, ни подмену `equals`-сравнения на сравнение ссылок.

**1. `NullPointerException` при `unboxing` `null`:**

```java
Integer nullValue = null;
int primitive = nullValue; // NPE! unboxing вызывает nullValue.intValue()
```

**2. Лишние аллокации в циклах:**

```java
// Возможны лишние объекты Long: результат зависит от оптимизации JIT
Long sum = 0L;
for (long i = 0; i < 1_000_000; i++) {
    sum += i;  // unboxing sum → long, сложение, autoboxing → Long
}

// Хорошо: используем примитив
long sum = 0L;
for (long i = 0; i < 1_000_000; i++) {
    sum += i;  // операция с примитивами, без боксинга
}
```

**3. Неожиданное поведение `==`:**

```java
Integer x = 100;
Integer y = 100;
System.out.println(x == y);  // true (кэш)

Integer a = 200;
Integer b = 200;
System.out.println(a == b);  // может быть false; сравнивайте через equals
```

**4. Autoboxing в тернарном операторе:**

```java
Integer a = null;
Integer b = 2;
// Выбирается только ветка a; присваивание int распаковывает null → NPE
int result = true ? a : b; // NPE при распаковке выбранного a
```

Смешение примитива и обёртки в ветках может вызвать unboxing ещё при вычислении условного выражения. Например, `Integer result = true ? a : 0;` с `a == null` выбросит `NullPointerException`, хотя тип переменной результата ссылочный. С двумя ветками `Integer` и ссылочным приёмником выбранный `null` можно присвоить. [JLS §15.25](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.25)

## Q8. Примитивы vs обёртки: когда что использовать?

```text
В Java 21 поле измерения обязательно. Миллион записей хранится в памяти.
Для второго поля нужно различать «ещё не измерили» и числовой 0.
Как выбрать тип обоих полей? Что изменится, если каждое обязательное значение
хранить в своём отдельном объекте Integer?
```

Для обязательного целого подходит `int`, а для различения `null` и `0` подходит `Integer` при явно оговорённой обработке отсутствия. В сценарии с отдельной живой обёрткой на каждую запись к ссылке в поле добавляется память объекта. При переиспользовании обёрток оценка меняется. Точный прирост зависит от представления ссылок, заголовков и выравнивания JVM. [JVMS SE 21 §2.7](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.7)

Примитив подходит для обязательного числового значения. Обёртка нужна, если API принимает ссылочные значения, например в generic-коллекции, или должен представлять отсутствие через `null`. При boxing возможна аллокация, а unboxing `null` даёт `NullPointerException`.

| Когда | Используйте |
|---|---|
| Локальные переменные, счётчики, вычисления | Примитивы (`int`, `long`, `double`) |
| Коллекции (`List`, `Map`, `Set`) | Обёртки (`Integer`, `Long`) |
| Nullable-поля в БД (через [Hibernate](../../databases/hibernate-interview.md)) | Обёртки (`null` = отсутствие значения) |
| Поля `record` / `DTO` | Зависит: примитивы для обязательных, обёртки для nullable |
| `generics` (`Comparable<T>`, `Optional<T>`) | Обёртки (примитивы не параметризуют `generics`) |
| Горячие участки (hot path) | Примитивы (нет overhead на объект) |

> **Для `Stream API`** используйте специализированные стримы: `IntStream`, `LongStream`, `DoubleStream` — они работают без боксинга. Подробнее в [вопросах по Stream API](java-stream-interview.md).

## Q9. (!) В чём разница между `abstract class` и `interface`?

```text
Два независимых класса уже наследуют разные базовые классы.
Обоим нужен контракт next() и отдельный счётчик на каждый экземпляр.
Какие части задачи можно выразить интерфейсом Java 21 и где держать счётчик?
```

Один интерфейс может задать общий метод `next()` для обоих классов. Счётчик хранится в каждом экземпляре реализации или в отдельном объекте, который ему принадлежит. Абстрактный базовый класс подходит для общей реализации с полем и конструктором, если оба класса могут наследовать именно от него. [JLS §8.1.4–8.1.5](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.4), [§9.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.3)

Концептуально: **`abstract class` отвечает на вопрос «что это такое» (общая природа, состояние, частичная реализация), а `interface` — «что это умеет» (контракт-способность).** Отсюда главное практическое различие: класс можно наследовать только один, а интерфейсов реализовать сколько угодно. После Java 8 интерфейсы получили `default`-методы и сильно сблизились с абстрактными классами, но остались без состояния экземпляра и без конструктора.

| Критерий | `abstract class` | `interface` |
|---|---|---|
| Наследование | Один класс (`extends`) | Несколько (`implements`) |
| Поля | Любые (в т.ч. mutable) | Только `public static final` |
| Конструктор | Да | Нет |
| Методы | Любые (abstract, concrete, static) | `abstract`, `default`, `static`, `private` (с Java 9) |
| Состояние | Может хранить состояние | Нет состояния экземпляра |
| Совмещение нескольких контрактов | Класс может реализовать интерфейсы | Интерфейс может расширять несколько интерфейсов |

```java
// Абстрактный класс: общее состояние и шаблон
abstract class Shape {
    protected final String color;
    
    protected Shape(String color) { this.color = color; }
    
    public abstract double area();
    
    public String describe() { return color + " shape, area=" + area(); }
}

// Интерфейс: контракт без состояния
interface Drawable {
    void draw();
    
    default void drawWithBorder() {
        draw();
        System.out.println("border drawn");
    }
}

// Класс наследует Shape и реализует Drawable
public class Circle extends Shape implements Drawable {
    private final double radius;
    
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }
    
    @Override public double area() { return Math.PI * radius * radius; }
    @Override public void draw() { System.out.println("Drawing circle"); }
}
```

Подробнее о наследовании — в [вопросах по ООП](java-oop-interview.md).

## Q10. Каковы ограничения для членов типа `interface`?

```text
Компиляция Java 21. Нужно оставить normalize доступным только из Codec.
interface Codec {
    int LIMIT = 10;
    default String encode(String s) { return normalize(s); }
    default String normalize(String s) { return s.strip(); }
}
class PlainCodec implements Codec {}
Что сейчас доступно вызывающему коду и как ограничить вызов normalize?
```

В Java 21 `LIMIT` имеет модификаторы `public static final`. Оба показанных `default`-метода публичны, и `PlainCodec` наследует их. Чтобы оставить вспомогательный метод внутри интерфейса, можно объявить его как `private String normalize(String s)` с телом, без `default`. Приватные методы интерфейсов доступны с Java 9, `default` и `static` с Java 8. [JLS §9.3–9.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.3), [Java SE 9, JLS §9.4](https://docs.oracle.com/javase/specs/jls/se9/html/jls-9.html#jls-9.4)

У интерфейса нет полей экземпляра. Его `default`-методы могут обращаться к получателю вызова, например вызвать его реализацию абстрактного метода.

**Поля** интерфейса неявно `public static final` и должны иметь инициализатор. Ссылочное поле может указывать на изменяемый объект. Нельзя объявить `private` или нестатическое поле:

```java
public interface Constants {
    int MAX_SIZE = 100;  // неявно public static final
    // private int x = 5;  // ошибка компиляции
}
```

**Методы** интерфейса:
- `public abstract` (по умолчанию) — контракт без реализации
- `default` (Java 8+) — реализация по умолчанию, наследуется
- `static` (Java 8+) — статический метод, вызывается через имя интерфейса
- `private` и `private static` (Java 9+) — общий код для методов интерфейса

```java
public interface Validator<T> {
    boolean isValid(T value);            // abstract
    
    default boolean isInvalid(T value) { // default
        return !isValid(value);
    }
    
    static <T> Validator<T> not(Validator<T> v) { // static
        return value -> !v.isValid(value);
    }
    
    private void log(String msg) {       // private (Java 9+)
        System.out.println("[Validator] " + msg);
    }
}
```

## Q11. (!) В чём разница между `inner class` и `static nested class`?

```text
В Java 21 есть class Outer { private int value = 42;
    class Listener { int read() { return Outer.this.value; } }
    static class Nested { int read(Outer o) { return o.value; } }
}
Долгоживущий реестр держит созданный outer.new Listener().
Что ещё останется достижимым? Как создать Nested и чем он отличается?
```

Экземпляр показанного `Listener` связан с `Outer`. Вызов `read()` использует эту связь, поэтому реестр через слушателя удерживает и внешний объект. `Nested` создаётся как `new Outer.Nested()`. Ему можно явно передать `Outer` для чтения поля, а удержание зависит от того, сохранит ли он эту ссылку. [JLS §8.1.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.3), [§15.9.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.9.2)

| Критерий | `Inner class` | `Static nested class` |
|---|---|---|
| Ключевое слово | Без `static` | С `static` |
| Доступ к внешнему классу | Неявный доступ к членам внешнего экземпляра, включая `private` | Неявный доступ только к `static`; через явную ссылку `Outer` доступны и его instance-члены |
| Создание | `outer.new Inner()` | `new Outer.Nested()` |
| Связь с внешним экземпляром | У класса-члена `Inner` есть внешний экземпляр | Внешний экземпляр для создания не требуется |

```java
public class Outer {
    private int value = 42;
    
    // Inner class — имеет неявную ссылку на Outer.this
    class Inner {
        int getValue() { return value; } // доступ к private полю
    }
    
    // Static nested class — независим от экземпляра Outer
    static class Nested {
        // int getValue() { return value; }  // ошибка: нет доступа к instance полям
        static String greet() { return "Hello from Nested"; }
    }
}

// Создание
Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();      // нужен экземпляр Outer
Outer.Nested nested = new Outer.Nested();   // не нужен экземпляр Outer
```

> **На практике**: предпочитайте `static nested class`, если не нужен доступ к полям внешнего класса. Это предотвращает утечки памяти и упрощает сериализацию.

Связь на уровне языка и поле в байткоде различаются. Например, `javac` JDK 21 может не генерировать поле внешнего экземпляра у внутреннего класса, который к этому экземпляру не обращается. У слушателя из условия `Outer.this.value` используется. [OpenJDK JDK-8271623](https://bugs.openjdk.org/browse/JDK-8271623)

## Q12. Есть ли множественное наследование в Java?

```text
В Java 21 интерфейсы A и B не связаны наследованием. В каждом есть
default String label() с телом, возвращающим соответственно "A" и "B".
class Report implements A, B {}  // собственного label() нет
Скомпилируется ли Report и как при необходимости выбрать реализацию A?
```

```mermaid
flowchart TD
    A["A: default label()"] --> R["Report implements A, B"]
    B["B: default label()"] --> R
```

Ответ зависит от того, о наследовании чего речь. **Множественного наследования классов в Java нет** — наследоваться можно только от одного класса (`extends`). Причина — **diamond problem** (ромбовидное наследование): если два родителя приносят одноимённое поле или метод с реализацией, неясно, какой из них достанется потомку.

Зато класс может реализовать **сколько угодно интерфейсов** (`implements`) — это множественное наследование **типов**, а с появлением `default`-методов (Java 8) ещё и **поведения**. С состоянием конфликта не возникает, потому что у интерфейсов нет полей экземпляра; а прямой конфликт `default`-методов компилятор заставляет разрешить вручную (см. ниже).

```mermaid
graph TD
    A["interface Flyable<br>default fly()"] 
    B["interface Swimmable<br>default swim()"]
    C["class Duck implements Flyable, Swimmable"]
    A --> C
    B --> C
    style C fill:#afa,stroke:#333
```

При конфликте `default`-методов из несвязанных интерфейсов класс **обязан** переопределить метод:

```java
interface A { default void hello() { System.out.println("A"); } }
interface B { default void hello() { System.out.println("B"); } }

class C implements A, B {
    @Override
    public void hello() {
        A.super.hello(); // явный выбор реализации
    }
}
```

`Report` из условия не компилируется. Решение из разбора переносится на `label()`: переопределение возвращает `A.super.label()`. Для наследуемого конкретного метода суперкласса действует другой приоритет (Q30). Если один интерфейс уточняет другой и переопределяет его метод, применяются правила наиболее специфичного интерфейса. [JLS §8.4.8.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8.4)

## Q13. Что такое анонимный класс?

```text
В Java 21 есть abstract class Job {
    final String name;
    Job(String name) { this.name = name; }
    abstract void run();
}
Нужен один экземпляр с именем "import" и своей реализацией run().
Что можно передать в new Job(...) { ... } и какие члены объявить внутри?
```

Анонимный класс — класс без имени, который объявляется и сразу инстанцируется «на месте», в одном выражении, чтобы расширить класс или реализовать интерфейс. Применяется, когда реализация нужна ровно один раз и заводить отдельный именованный класс избыточно.

```java
// Реализация интерфейса
Comparator<String> comp = new Comparator<String>() {
    @Override
    public int compare(String a, String b) {
        return a.length() - b.length();
    }
};

// С Java 8 для функциональных интерфейсов лучше использовать лямбду
Comparator<String> comp2 = (a, b) -> a.length() - b.length();
```

**Особенности:**
- Имеет доступ к `final` и `effectively final` переменным внешнего `scope`
- Может обращаться к полям внешнего класса (аналогично `inner class`)
- Не может иметь явный конструктор (используется блок инициализации `{}`)
- В отличие от лямбды, вводит собственный `this` и может объявлять дополнительные члены

В `new Job("import") { ... }` аргумент уходит в доступный конструктор `Job(String)`. Компилятор определяет неявный конструктор анонимного класса. Именованный конструктор в теле анонимного класса объявить нельзя. В блоке экземпляра можно подготовить собственное поле анонимного класса. [JLS §15.9.5–15.9.5.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.9.5)

```java
Job job = new Job("import") {
    private final String message;

    { message = "job: " + name; }

    @Override
    void run() {
        System.out.println(message);
    }
};
job.run(); // job: import
```

## Q14. (!) Как проверить тип объекта во время выполнения?

```text
В Java 21 тип переменной event указан как Object.
По отдельности подставьте new StringBuilder("x") и null.
Сравните event instanceof CharSequence, CharSequence.class.isInstance(event)
и проверку event.getClass() == StringBuilder.class.
```

Для `new StringBuilder("x")` все три выражения дают `true`. Для `null` `instanceof` и `isInstance()` дают `false`, а вызов `getClass()` завершается `NullPointerException`. [JLS §15.20.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.20.2), [JEP 394](https://openjdk.org/jeps/394), [Java SE 21, Class.isInstance](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Class.html#isInstance(java.lang.Object))

`instanceof` и `isInstance()` отвечают на вопрос «является ли объект экземпляром типа **или его подтипа**». Сравнение `getClass() ==` проверяет точный класс. Если проверяемый тип известен в коде и нужен доступ к его членам, подойдёт pattern matching для `instanceof`, доступный без preview с Java 16.

**1. `instanceof`** — проверяет тип с учётом наследования:
```java
Object obj = "hello";
if (obj instanceof String) { /* true */ }
if (obj instanceof CharSequence) { /* true — String implements CharSequence */ }
```

**2. Pattern matching для `instanceof`** (Java 16+) — проверка + приведение в одно выражение:
```java
// До Java 16
if (obj instanceof String) {
    String s = (String) obj;
    System.out.println(s.toUpperCase());
}

// Java 16+: переменная s сразу доступна
if (obj instanceof String s) {
    System.out.println(s.toUpperCase());
}
```

**3. `getClass()`** — возвращает **точный** класс (без учёта наследования):
```java
obj.getClass() == String.class;        // true только для String
obj.getClass() == CharSequence.class;  // false! CharSequence — интерфейс
```

**4. `Class.isInstance()`** — динамическая проверка через объект `Class`:
```java
Class<?> clazz = String.class;
clazz.isInstance(obj);  // true — аналог instanceof, но тип определяется в runtime
```

| Способ | Учитывает наследование | Работает с `null` |
|---|---|---|
| `instanceof` | Да | `null instanceof X` → `false` |
| `getClass() ==` | Нет (точное совпадение) | `NPE` если `null` |
| `isInstance()` | Да | `false` если `null` |

## Q15. Что такое приведение типов (`casting`) и какие исключения оно вызывает?

```text
Java 21. long count = 2_147_483_648L; Object payload = "42";
Проверьте отдельно int n = (int) count; и Integer id = (Integer) payload;
Какой результат или исключение даёт каждое приведение?
```

```mermaid
flowchart LR
    A["long count = 2147483648"] --> B["(int) count"]
    C["Object payload = строка 42"] --> D["(Integer) payload"]
```

После `(int) count` остаются младшие 32 бита `0x80000000`, то есть `Integer.MIN_VALUE`. Исключения при числовом сужении нет. `(Integer) payload` проходит компиляцию, но фактический объект имеет тип `String`, поэтому проверка завершается `ClassCastException`. Приведение ссылки `null` к `Integer` вернуло бы `null`. [JLS §5.1.3 и §5.1.6](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.3)

Приведение типов — это указание компилятору трактовать значение как другой тип. Делится на два класса по безопасности: **расширение** происходит неявно, но не всякое числовое расширение сохраняет точность, **сужение** требует явного `(Type)` и может либо потерять данные (для примитивов), либо упасть с `ClassCastException` (для ссылок).

**Расширение** (widening) — неявное приведение к более широкому типу. `int → long` сохраняет значение, а `long → double` и `int → float` могут потерять точность:
```java
int i = 42;
long l = i;      // int → long — автоматически
double d = l;    // long → double — автоматически
Object obj = "hello"; // String → Object — upcast
```

**Сужение** (narrowing) — требует явного приведения, может потерять данные:
```java
long l = 1_000_000_000_000L;
int i = (int) l;   // остаются младшие 32 бита

double d = 3.99;
int truncated = (int) d;  // 3 — дробная часть отбрасывается

Object obj = "hello";
String s = (String) obj;       // downcast — OK
Integer n = (Integer) obj;     // ClassCastException!
```

```mermaid
graph LR
    byte --> short --> int --> long --> float --> double
    char --> int
    style byte fill:#ffa
    style double fill:#adf
```

*Стрелки — направление неявного расширения примитивов.*

Для представимой целой константы возможна и неявная сужающая конверсия при присваивании, например `byte b = 42;`. При приведении `double` к `int` дробная часть отбрасывается к нулю, `NaN` даёт `0`, а слишком большие значения ограничиваются границами `int`.

## Q16. (!) Что такое `record` и чем он отличается от обычного класса?

```text
В Java 21 объявлен record Order(java.util.List<String> items) {}.
var items = new java.util.ArrayList<>(java.util.List.of("A"));
var order = new Order(items);
items.add("B");
Какие члены появятся у Order и что вернёт order.items() после add?
```

У `Order` есть закрытое финальное поле `items`, метод `items()`, канонический конструктор и автоматически объявленные `equals()`, `hashCode()` и `toString()`. После `add` аксессор возвращает тот же список с `["A", "B"]`. Для неизменяемого списка строк можно присвоить параметру `items = List.copyOf(items)` в компактном конструкторе. Копирование списка выполняется поверхностно и требует ненулевых элементов. [JEP 395](https://openjdk.org/jeps/395), [JLS §8.10.3–8.10.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.3)

`record`, доступный без preview с Java 16 после preview в Java 14 и 15, сокращает объявления типов с фиксированным набором компонентов (DTO, ключи, value-объекты). Для компонентов генерируются аксессоры с их именами, например `name()`. При отсутствии пользовательской реализации компилятор объявляет канонический конструктор и методы `equals()`, `hashCode()` и `toString()`.

```java
// Обычный класс
class UserClass {
    private final String name;
    private final int age;
    public UserClass(String name, int age) { this.name = name; this.age = age; }
    public String getName() { return name; }
    public int getAge() { return age; }
    // + equals(), hashCode(), toString()
}

// Record — одна строка
record UserDto(String name, int age) {}

// Использование
var user = new UserDto("Alice", 30);
user.name();  // "Alice" — метод, не поле
user.age();   // 30
```

**Ограничения `record`:**
- Поля компонентов `private final`, но содержимое ссылочных компонентов может быть изменяемым: `record` даёт только поверхностную неизменяемость
- Нельзя наследовать (`extends`) от другого класса (неявно `extends Record`)
- Может реализовывать интерфейсы
- Может иметь `compact constructor` для валидации:

```java
public record Email(String value) {
    public Email {  // compact constructor — без скобок
        if (!value.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + value);
        }
        value = value.toLowerCase(java.util.Locale.ROOT); // нормализация
    }
}
```

## Q17. (!) Что такое `sealed class` и зачем он нужен?

```text
Java 21, без preview. Интерфейс Shape допускает два прямых подтипа:
record Circle(double radius) implements Shape {} и
non-sealed class Polygon implements Shape {}.
switch по Shape имеет ветви case Circle c и case Polygon p, без default.
Добавили class Hexagon extends Polygon {}. Что изменится при перекомпиляции
и какую ветвь выберет switch для new Hexagon()?
```

```mermaid
flowchart TD
    S["sealed Shape"] --> C["Circle"]
    S --> P["non-sealed Polygon"]
    P -.-> H["Новый Hexagon"]
```

Добавление `Hexagon extends Polygon` сохраняет полноту `switch`. Его принимает паттерн `case Polygon p`. Если добавить независимый прямой подтип `Shape`, который доступен для типа селектора и не покрыт существующим паттерном, при перекомпиляции понадобится ещё одна ветвь. `sealed` стал финальной возможностью в Java 17 после preview в 15 и 16. [JEP 409](https://openjdk.org/jeps/409), [JLS §14.11.1.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1)

`sealed` (Java 17) ограничивает иерархию наследования: расширять `sealed`-класс или реализовывать `sealed`-интерфейс могут только его разрешённые прямые подтипы. Их перечисляют в `permits` или выводят по объявлениям в той же единице компиляции (Q36). Это золотая середина между `final` (вообще нельзя наследовать) и открытым классом (наследует кто угодно): автор фиксирует набор прямых подтипов. Ветвь `non-sealed` допускает произвольные дальнейшие подтипы в пределах обычных правил доступа.

```java
sealed interface Shape permits Circle, Rectangle, Triangle {}

record Circle(double radius) implements Shape {}
record Rectangle(double w, double h) implements Shape {}
record Triangle(double base, double height) implements Shape {}
```

**Зачем это нужно.** При pattern matching в `switch` (без preview с Java 21) достаточно покрыть все применимые ветви. Паттерн открытой ветви покрывает и её подтипы. Если после добавления разрешённого типа такой `switch` перестанет быть полным, перекомпиляция выявит ошибку. Так `sealed` + `record` дают в Java алгебраические типы данных (ADT).

```java
double area = switch (shape) {
    case Circle c    -> Math.PI * c.radius() * c.radius();
    case Rectangle r -> r.w() * r.h();
    case Triangle t  -> 0.5 * t.base() * t.height();
    // нет default — компилятор знает, что все варианты покрыты
};
```

```mermaid
graph TD
    S["sealed interface Shape<br>permits Circle, Rectangle, Triangle"]
    C["record Circle"]
    R["record Rectangle"]
    T["record Triangle"]
    S --> C
    S --> R
    S --> T
    X["class Hexagon"] -.->|"❌ запрещено"| S
    style S fill:#adf,stroke:#333
    style X fill:#faa,stroke:#333
```

**Подтипы `sealed` класса обязаны быть:**
- `final` — закрытая ветка
- `sealed` — продолжение ограниченной иерархии
- `non-sealed` — открытая ветка (любой может наследовать)

## Q18. В чём разница между `var` и явным типом?

```text
Java 21. Сравните статические типы двух переменных и допустимые вызовы.
var a = new java.util.ArrayList<>();
java.util.List<String> b = new java.util.ArrayList<>();
Можно ли добавить 42 в a и b? Каков статический тип a.get(0) и b.get(0)?
```

У `a` тип `ArrayList<Object>`: пустой diamond в инициализаторе `var` не получает целевого типа. `a.add(42)` компилируется с boxing, а `a.get(0)` имеет тип `Object`. При явном `List<String>` diamond получает цель. `b.add(42)` отвергается, а `b.get(0)` имеет тип `String`. [JEP 286](https://openjdk.org/jeps/286), [JLS §14.4.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.4.1)

`var` (Java 10) — вывод типа локальной переменной компилятором. Важно понимать, что это **не динамическая типизация**: компилятор выводит конкретный тип из инициализатора прямо при компиляции и навсегда его фиксирует. `var x = 1;` — это ровно тот же `int x = 1;`, просто тип не написан явно; переприсвоить `x` строкой нельзя. `var` сокращает шумные объявления, но не меняет систему типов.

```java
var list = new ArrayList<String>(); // тип: ArrayList<String>
var stream = list.stream();         // тип: Stream<String>
var entry = Map.entry("key", 1);    // тип: Map.Entry<String, Integer>
```

**Ограничения `var`:**
- Для локальных объявлений обычно нужен инициализатор. Отдельные правила действуют для enhanced `for` и объявления ресурса в `try`.
- В полях, параметрах методов и возвращаемых типах `var` недопустим. С Java 11 его можно использовать для параметров лямбды (Q34).
- Нельзя `var x = null;` (тип не выводится)
- Нельзя `var x = {1, 2, 3};` (array initializer)
- Нельзя для лямбд без target type: `var f = (x) -> x;` (ошибка)

**Когда использовать:**
```java
// Хорошо: тип очевиден из правой части
var users = userRepository.findAll();
var config = new HashMap<String, List<Integer>>();

// Плохо: тип неочевиден, ухудшает читаемость
var result = process(data); // что возвращает process?
```

## Q19. В чём разница между `final` классом и `sealed` классом?

```text
Java 21, classpath, оба класса в пакете demo. Сначала оба в Base.java:
sealed class Base {}
final class Leaf extends Base {}
В первой проверке Leaf переносят в Leaf.java, Base.java сохраняют без изменений.
Во второй проверке у исходного Base заменяют sealed на final.
Какие ограничения видны в этих двух проверках?
```

При переносе `Leaf` в отдельную единицу компиляции `Base` больше не выводит его как разрешённый подтип. В одном пакете на classpath можно явным образом добавить `permits Leaf`. У `final Base` подклассов быть не может даже в том же файле. [JLS §8.1.1.2 и §8.1.6](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.6)

Оба ограничивают наследование, но на разном уровне жёсткости. **`final` запрещает наследование полностью** (ноль подклассов), **`sealed` его разрешает — но только заранее названному списку** (`permits`). По сути это «спектр закрытости»: `final` (никто) → `sealed` (известные) → обычный класс (любой).

| Критерий | `final` | `sealed` |
|---|---|---|
| Наследование | Полностью запрещено | Разрешено только для `permits`-типов |
| Подклассы | 0 | Ограниченное число |
| Покрытие паттерном | Паттерн типа покрывает экземпляры этого класса | Полноту можно проверить по разрешённым ветвям |
| Пример | `String`, `Integer` | Алгебраические типы данных |

```java
// final — никаких наследников
public final class ImmutablePoint {
    private final int x, y;
    public ImmutablePoint(int x, int y) { this.x = x; this.y = y; }
}

// sealed — контролируемая иерархия
public sealed interface Result<T> permits Success, Failure {}
record Success<T>(T value) implements Result<T> {}
record Failure<T>(String error) implements Result<T> {}
```

## Q20. (!) Что такое `enum` и как он устроен внутри?

```text
В Java 21 разработчик хочет собрать индекс прямо в конструкторе enum:
enum Status {
    NEW, DONE;
    private static final java.util.Map<String, Status> INDEX =
        new java.util.HashMap<>();
    Status() { INDEX.put(name(), this); }
}
Что произойдёт при компиляции? Когда можно построить индекс по Status.values()?
```

Прямая ссылка `INDEX` в конструкторе `Status` запрещена при компиляции. Исключение из правила действует только для константных переменных, а `static final Map` к ним не относится. Причина ограничения в порядке инициализации: константы enum создаются до обычных статических полей. Индекс можно построить в статическом блоке после инициализации карты, обходя `values()`. [JLS §8.9.2–8.9.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.9.2)

`enum` — тип с фиксированным набором именованных экземпляров (например, статусы заказа). В отличие от C, где enum — это просто набор `int`-констант, в Java `enum` — полноценный **класс**, неявно наследующий `java.lang.Enum<E>`. Каждая константа — это `public static final`-объект этого класса, созданный единожды (singleton), поэтому константы можно безопасно сравнивать через `==`, наделять полями и методами.

```java
public enum OrderStatus {
    NEW("Новый"),
    PROCESSING("В обработке"),
    SHIPPED("Отправлен"),
    DELIVERED("Доставлен");
    
    private final String displayName;
    
    OrderStatus(String displayName) { // конструктор всегда private
        this.displayName = displayName;
    }
    
    public String getDisplayName() { return displayName; }
}

// Использование
OrderStatus status = OrderStatus.NEW;
String name = status.name();          // "NEW"
int ordinal = status.ordinal();       // 0
OrderStatus[] all = OrderStatus.values();
OrderStatus parsed = OrderStatus.valueOf("NEW");
```

**Внутреннее устройство:** enum без тел у констант неявно `final`; если у константы есть собственное тело, enum неявно `sealed`, а это тело задаёт её подкласс. Каждая константа — единственный экземпляр своего варианта.

**`enum` с абстрактными методами** (strategy pattern):
```java
public enum Operation {
    ADD  { public int apply(int a, int b) { return a + b; } },
    SUB  { public int apply(int a, int b) { return a - b; } },
    MUL  { public int apply(int a, int b) { return a * b; } };
    
    public abstract int apply(int a, int b);
}
```

`enum` реализует `Comparable` (по `ordinal`) и `Serializable`; безопасен для использования в `switch`, `EnumSet`, `EnumMap`.

Если спрятать обращение к `INDEX` в статический метод и вызвать его из конструктора, проверка непосредственной ссылки уже не сработает. При создании константы индекс ещё равен `null`. Вызов `put` тогда приводит к `NullPointerException`, а первая попытка инициализации класса завершается `ExceptionInInitializerError`. `ordinal()` показывает позицию в текущем объявлении. Для долговременного хранения нужен стабильный идентификатор (Q35). [JLS §12.4.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.4.2)

## Q21. Что такое `type erasure` в `generics`?

```text
Java 21. Object payload = java.util.List.of(42);
Независимо оцените три строки:
boolean a = payload instanceof java.util.List<String>;
boolean b = payload instanceof java.util.List<?>;
String c = ((java.util.List<String>) payload).get(0);
Отдельно отметьте ошибки компиляции, предупреждения и ошибки выполнения.
```

`a` не компилируется. `b` даёт `true`. В `c` приведение к `List<String>` компилируется с предупреждением об unchecked cast и проверяет только `List`. Исключение `ClassCastException` возникает позже, когда вставленная компилятором проверка пытается трактовать результат `get(0)` как `String`. Если список пуст, тот же `get(0)` сначала выбросит `IndexOutOfBoundsException`. [JLS §4.6–4.7](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.6), [§15.20.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.20.2)

`Type erasure` означает стирание информации о generic-параметрах при компиляции. Для проверок и вызовов в runtime `List<String>` имеет стёртый тип `List`, а параметр `T` заменяется на `Object` (или на стирание самой левой границы, если она есть: `<T extends Number>` → `Number`). При этом метаданные generic-объявлений могут сохраняться в атрибуте `Signature` и читаться через reflection. Проверка типа элемента конкретного `List` в runtime не восстанавливается. Стирание позволило развивать API с обобщениями, сохраняя совместимость со старым кодом. Объекты списков одной реализации имеют один runtime-класс независимо от аргумента обобщённого типа.

```java
// Исходный код
public class Box<T> {
    private T value;
    public T get() { return value; }
}

// После erasure (в байт-коде)
public class Box {
    private Object value;
    public Object get() { return value; }
}
```

**Последствия:**
- Нельзя `new T()` или `new T[]` — тип неизвестен в runtime
- Для `Object payload` проверка `payload instanceof List<String>` недоступна: JVM не проверяет элементы списка на `String`. С Java 16 некоторые проверки параметризованного типа допускаются, если приведение из статического типа проверяемое, например `List<Integer> xs` и `xs instanceof ArrayList<Integer>`.
- Перегрузки `process(List<String>)` и `process(List<Integer>)` конфликтуют, потому что после стирания обе имеют сигнатуру `process(List)`.

**Создание массива с известным типом компонента.** Передайте токен ссылочного типа. Литерал `int.class` имеет тип `Class<Integer>`, поэтому параметр `Class<T>` сам по себе допускает его. `Array.newInstance(int.class, ...)` создаёт `int[]`, который нельзя привести к стёртому `Object[]`. Проверка токена даёт понятную ошибку до создания массива. [JLS §15.8.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.8.2), [Java SE 21, Array.newInstance](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/reflect/Array.html#newInstance(java.lang.Class,int))

```java
static <T> T[] toArray(java.util.List<T> list, Class<T> componentType) {
    if (componentType.isPrimitive()) {
        throw new IllegalArgumentException("Expected a reference component type");
    }
    @SuppressWarnings("unchecked")
    T[] result = (T[]) java.lang.reflect.Array.newInstance(componentType, list.size());
    return list.toArray(result);
}
```

Вызов `toArray(List.of(42), Integer.class)` создаёт `Integer[]` с элементом `42`.

Подробнее — в [вопросах по Generics](java-generics-interview.md).

## Q22. Что такое `wildcard` в `generics` и что такое `PECS`?

```text
Java 21. Есть изменяемые List<Integer> source и List<Number> target.
В copy(source, target) надо брать элементы как Integer и добавлять их в target.
Как объявить типы параметров, чтобы также принимать List<Object> на входе target?
Если List<? extends Number> view = source, скомпилируется ли view.add(1)?
```

Сигнатура может быть `void copy(List<? extends Integer> source, List<? super Integer> target)`. Через `source` удобно читать `Integer`, через `target` можно добавлять `Integer` и читать как `Object`. `List<Integer>` также достаточен для первого параметра конкретно в этой задаче: у `Integer` нет подтипов. Для повторного использования можно обобщить операцию по `T`. Через `List<? extends Number> view` вызов `view.add(1)` отвергается: неизвестный тип элемента может оказаться, например, `Double`. Метод `clear()` доступен и через `List<? extends T>`, если список изменяем. Wildcard сам по себе не делает коллекцию неизменяемой. [JLS §4.5.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.5.1), [§5.1.10](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.10)

`Wildcard` (`?`) обозначает неизвестный аргумент обобщённого типа. Он нужен, чтобы сделать API гибче: параметр `List<? extends Number>` допускает `List<Integer>`, который нельзя передать туда, где ожидается `List<Number>` (Q23). Верхняя граница задаёт тип чтения, нижняя разрешает добавление значений соответствующего типа.

| Форма | Значение | Можно читать как | Можно записывать |
|---|---|---|---|
| `<?>` | Любой тип | `Object` | Ничего (кроме `null`) |
| `<? extends T>` | T или подтип | `T` | Только `null`, если реализация его принимает |
| `<? super T>` | T или супертип | `Object` | `T`, подтипы T и допустимый для реализации `null` |

**PECS** — мнемоника для выбора wildcard: **P**roducer **E**xtends, **C**onsumer **S**uper. Если коллекция **отдаёт** вам значения (источник, producer) — `? extends T`; если **принимает** ваши значения (приёмник, consumer) — `? super T`.

```java
// Producer (читаем из коллекции) → extends
public static double sum(List<? extends Number> numbers) {
    double sum = 0;
    for (Number n : numbers) { // читаем как Number
        sum += n.doubleValue();
    }
    return sum;
}
sum(List.of(1, 2, 3));       // List<Integer> — OK
sum(List.of(1.5, 2.5));      // List<Double> — OK

// Consumer (пишем в коллекцию) → super
public static void addIntegers(List<? super Integer> list) {
    list.add(1);   // записываем Integer
    list.add(2);
}
addIntegers(new ArrayList<Number>());  // OK
addIntegers(new ArrayList<Object>());  // OK
```

## Q23. Что такое ковариантность и контравариантность в контексте типов?

```text
Java 21. Оба фрагмента проверяют независимо.
Object[] a = new String[1]; a[0] = 42;
java.util.List<Object> b = new java.util.ArrayList<String>(); b.add(42);
Где несовместимость обнаружится компилятором и где при выполнении?
```

`String[]` приводится к `Object[]` неявно. При записи упакованного `Integer` JVM проверяет фактический тип компонентов `String` и выбрасывает `ArrayStoreException`. Для списков компилятор запрещает присваивание `ArrayList<String>` в `List<Object>`. [JLS §4.10.2–4.10.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.10.2), [§10.5](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html#jls-10.5)

Вариантность отвечает на вопрос: если `A` — подтип `B`, то как соотносятся «обёртки» над ними — `F(A)` и `F(B)` (где `F` — массив, `List` и т.п.)?

- **Ковариантность** — связь сохраняется: `F(A)` остаётся подтипом `F(B)` (как `String` ⊂ `Object`, так и `String[]` ⊂ `Object[]`).
- **Контравариантность** — связь обращается: `F(B)` становится подтипом `F(A)`.
- **Инвариантность** — никакой связи нет (это случай generic-коллекций).

| Конструкция | Вариантность | Пример |
|---|---|---|
| Массивы | Ковариантные | `String[]` подтип `Object[]` |
| `List<T>` | Инвариантный | `List<String>` **не** подтип `List<Object>` |
| `List<? extends T>` | Ковариантный (чтение) | `List<? extends Number>` принимает `List<Integer>` |
| `List<? super T>` | Контравариантный (запись) | `List<? super Integer>` принимает `List<Number>` |
| Возвращаемый тип метода | Ковариантный | Override может сузить возвращаемый тип |

Ковариантность позволяет передать массив в API с более общим ссылочным типом компонента. При записи JVM проверяет фактический тип компонента массива. В случае `List<T>` инвариантность позволяет отклонить присваивание уже при компиляции.

```java
// Ковариантность массивов — опасна!
Object[] array = new String[3]; // компилятор разрешает
array[0] = 42;                  // ArrayStoreException в runtime!

// Generic-коллекции инвариантны — безопаснее
// List<Object> list = new ArrayList<String>(); // ошибка компиляции
```

## Q24. В чём разница между примитивным массивом и ссылочным массивом?

```text
Java 21. int[] nums = new int[2]; Integer[] boxes = new Integer[2];
Какие значения лежат в слотах? Какие массивы можно присвоить Object,
а какие Object[]? Можно ли завести List<int[]>?
```

У `nums` два нуля, у `boxes` два `null`. Оба массива являются объектами. К `Object[]` можно присвоить только `boxes` из этих двух, так как `int` не является ссылочным типом. `int[]` сам является ссылочным типом, поэтому подходит как параметр `List<int[]>`. [JLS §4.10.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.10.3), [§10.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html#jls-10.1)

Слот `int[]` содержит целое значение. Слот ссылочного массива содержит ссылку совместимого типа либо `null`. В типичном HotSpot обход плоского `int[]` часто выгоднее обхода `Integer[]` с разыменованием обёрток. Конкретный эффект зависит от размещения, повторного использования объектов, способа обхода и JVM.

| Критерий | Примитивный (`int[]`) | Ссылочный (`String[]`) |
|---|---|---|
| Хранение | Значения подряд в памяти | Ссылки на объекты либо `null` |
| Значение по умолчанию | `0`, `false` | `null` |
| Доступ к значению | Чтение элемента | Чтение ссылки и при необходимости разыменование |
| Ковариантность | Нет (нет наследования примитивов) | Да (`String[]` → `Object[]`) |
| Использование в `generics` | `List<int[]>` допустим | `List<String[]>` допустим |

```java
int[] prims = new int[3];       // [0, 0, 0] — инициализировано нулями
String[] refs = new String[3];  // [null, null, null]

// Ковариантность ссылочных массивов
Object[] objArr = refs;         // OK — String[] подтип Object[]
// Object[] objArr = prims;     // ошибка компиляции — int[] не подтип Object[]

// Но int[] сам является объектом
Object obj = prims;             // OK — массив → Object
```

## Q25. Что такое `Optional` и когда его использовать?

```text
Java 21. Optional<String> value = Optional.of("ready");
fallback() печатает "called" и возвращает "default".
Выполните независимо value.orElse(fallback()) и value.orElseGet(() -> fallback()).
Какие строки возвращаются и когда появится "called"?
```

Обе строки возвращают `"ready"`. При `orElse(fallback())` аргумент вычисляется до входа в метод и печатает `"called"`. При `orElseGet(() -> fallback())` тело лямбды выполняется только для пустого `Optional`. [Java SE 21, Optional](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Optional.html#orElseGet(java.util.function.Supplier)), [JLS §15.7.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.7.4)

`Optional<T>` — контейнер-обёртка, которая либо содержит значение типа `T`, либо пуста. Его задача — сделать **возможное отсутствие результата частью типа метода**: сигнатура `Optional<User> findById(...)` явно говорит вызывающему «может ничего не вернуться», тогда как `User findById(...)` об этом молчит и провоцирует `NullPointerException`. Плюс `Optional` даёт цепочку безопасных операций (`map`, `filter`, `orElse`) вместо ручных проверок на `null`.

```java
// Создание
Optional<String> present = Optional.of("hello");
Optional<String> empty = Optional.empty();
Optional<String> nullable = Optional.ofNullable(getValue()); // null → empty

// Использование
String result = present
    .filter(s -> s.length() > 3)
    .map(String::toUpperCase)
    .orElse("default");

// Не рекомендуемые паттерны
present.get();               // "hello"; для пустого Optional был бы NoSuchElementException
```

**Когда использовать:**
- Чаще всего — для результата метода, где отсутствие значения является нормальным исходом.
- Для полей и параметров учитывайте договорённости API, сериализацию и поддержку фреймворка. Для пустой коллекции обычно достаточно пустого `List` без дополнительного `Optional`.

**Специализированные версии** для примитивов (без боксинга): `OptionalInt`, `OptionalLong`, `OptionalDouble`.

Подробнее — в [вопросах по Java 8+](java-8-interview.md).

## Q26. Как типы влияют на сериализацию?

```text
Java 21. Обычная Java Object Serialization, без пользовательских хуков.
class Base { int marker; Base() { marker = 7; } }
class User extends Base implements java.io.Serializable {
    int age = 30;
    transient String session = "local";
}
User user = new User();
user.marker = 99;
user.age = 41;
Сразу после этих присваиваний приложение записывает user и читает его из полученных
байтов в той же версии программы. Какие значения имеют marker, age и session
у восстановленного объекта сразу после чтения?
```

После чтения `marker == 7`, `age == 41`, `session == null`. При восстановлении обычного `Serializable`-класса выполняется конструктор первого несериализуемого суперкласса `Base`. Конструктор и инициализаторы полей `User` пропускаются. В потоке хранится значение `age` на момент записи. Если повторить опыт со свежим `User` и не присваивать `age = 41`, из потока прочитается `30`. Поле `session` остаётся со значением по умолчанию в обоих опытах. У сериализуемого `record` другой контракт: при чтении вызывается канонический конструктор. [Спецификация сериализации Java SE 21, чтение потока](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/input.html), [сериализация record](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-records)

Тип объекта определяет, можно ли его вообще сериализовать и какие поля попадут в поток. Для стандартной Java-сериализации класс должен реализовать **маркерный** интерфейс `Serializable` (без методов — он лишь «разрешает» сериализацию). Дальше судьбу каждого поля решают его тип и модификаторы:

```java
public class User implements Serializable {
    private static final long serialVersionUID = 1L; // версия класса
    
    private String name;          // сериализуется
    private transient String password; // НЕ сериализуется
    private static int counter;   // НЕ сериализуется (static)
    private int age;              // примитив — сериализуется
}
```

**Ключевые правила:**
- Примитивные нестатические и нетранзиентные поля входят в сериализуемое состояние
- Для ненулевого ссылочного поля важен фактический класс объекта: он должен поддерживать сериализацию, иначе возникнет `NotSerializableException`
- `transient` поля пропускаются
- `static` поля не сериализуются (принадлежат классу, а не объекту)
- Если родитель не `Serializable`, при десериализации вызывается доступный конструктор без аргументов первого несериализуемого суперкласса
- `serialVersionUID` участвует в проверке совместимости обычных сериализуемых классов. Совпадения UID недостаточно, если формат состояния изменился несовместимо.

Подробнее — в [вопросах по сериализации](java-serialization-interview.md).

## Q27. Что такое `value-based` классы?

```text
HotSpot Java 21, диагностика синхронизации на value-based объектах выключена.
Код компилируют javac, предупреждения не превращают в ошибки.
Два потока работают с одним ресурсом. Каждый получает Integer.valueOf(200)
и входит в synchronized на полученной ссылке. В одном прогоне ссылки совпали,
в другом различались. Что можно заключить о взаимном исключении в каждом
прогоне? Как выбрать монитор для этого ресурса независимо от кэша обёрток?
```

В прогоне с общей ссылкой оба потока конкурируют за один монитор. С разными ссылками эти блоки допускают одновременный вход. Для проектной гарантии все обращения к ресурсу должны брать один выделенный монитор. Например, объявите `private final Object lock = new Object();` у единственного владельца ресурса и используйте его во всех путях доступа. Закрытое поле без утечки ссылки исключает зависимость от кэша и от кода, который блокирует такую же обёртку. С JDK 16 `javac` предупреждает о `synchronized`, когда статический тип операнда распознан как value-based. В диагностическом режиме HotSpot может завершить процесс уже при попытке взять такой монитор. [JEP 390](https://openjdk.org/jeps/390), [Oracle JDK 16 Release Notes](https://www.oracle.com/java/technologies/javase/16all-relnotes.html), [Java SE 21, Value-based Classes](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/doc-files/ValueBased.html)

`Value-based` классы — классы, для которых важно **значение, а не идентичность объекта**. Документация JDK предупреждает, что идентичность их экземпляров не следует считать значимой (например, выдавать один объект из кэша вместо двух одинаковых), поэтому полагаться на `==`, `synchronized` или `System.identityHashCode()` для них нельзя — две «логически равные» величины могут оказаться как одним, так и разными объектами. Поведение, связанное с идентичностью, может измениться в будущих выпусках Java.

**Признаки класса, который документация JDK обозначает как value-based:**
- `final`, с final-полями; ссылочные поля могут указывать на изменяемые объекты
- `equals()`/`hashCode()` определяются по значению полей
- Фабричные методы не обещают новую идентичность при каждом вызове. У обёрток публичные конструкторы в Java 21 устарели и помечены для удаления.
- Не следует использовать `==`, `synchronized`, `identityHashCode`

**Примеры JDK:** `Integer`, `Long`, `Double`, `LocalDate`, `LocalTime`, `Optional`. Произвольный `record` не становится value-based автоматически.

```java
// Синхронизация допустима синтаксически, но ненадёжна и вызывает предупреждение
Integer lock = 42;
synchronized (lock) { /* warning: synchronization on value-based class */ }

// record здесь сравнивается по значениям компонентов; это не делает его value-based по контракту JDK
record Point(int x, int y) {}
var p1 = new Point(1, 2);
var p2 = new Point(1, 2);
p1.equals(p2); // true — по значению полей
```

> Ориентируйтесь на контракт конкретного класса JDK: не используйте value-based экземпляр как монитор или ключ, зависящий от идентичности.

## Q28. Как типы связаны с перегрузкой методов?

```text
Java 21. var xs = new java.util.ArrayList<>(java.util.List.of(10, 20, 1));
Проверьте независимо xs.remove(1) и xs.remove(Integer.valueOf(1))
на новом списке с указанными данными. Как различаются перегрузки и результат?
```

`xs.remove(1)` выбирает `remove(int index)` в строгой фазе. Возвращается `20`, список становится `[10, 1]`. Для `Integer.valueOf(1)` строгая фаза допускает расширение ссылки до `Object`. Поэтому выбирается `remove(Object)`, возвращается `true`, список становится `[10, 20]`. До фазы с unboxing компилятор в этом вызове не доходит. [JLS §15.12.2.2–15.12.2.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2.2), [Java SE 21, List](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html)

Перегрузка (`overloading`) — это несколько методов с одним именем, но разными параметрами. Какой из них вызвать, компилятор решает **статически, на этапе компиляции**, по объявленным типам аргументов (в отличие от переопределения/override, которое разрешается динамически по фактическому типу объекта в рантайме).

Компилятор проверяет применимость перегрузок по фазам.

1. Строгая применимость проверяет вызов с фиксированной арностью. Допускаются точное совпадение и расширение типов без boxing и unboxing.
2. Свободная применимость тоже проверяет вызов с фиксированной арностью и разрешает boxing и unboxing.
3. До вызова с переменной арностью компилятор доходит, если предыдущие фазы не нашли применимого объявления.

Метод, объявленный с `...`, может подойти в первых двух фазах с параметром-массивом. Например, при перегрузках `call(Object)` и `call(String...)` вызов `call(new String[]{"x"})` выбирает вторую уже в строгой фазе. `String[]` подходит обоим объявлениям, а параметр `String[]` специфичнее `Object`. В первой непустой фазе компилятор применяет правила выбора наиболее специфичного метода. Если правила не позволяют выбрать метод, вызов неоднозначен. [JLS §15.12.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2)

```java
public class Overload {
    void process(int x)     { System.out.println("int"); }
    void process(long x)    { System.out.println("long"); }
    void process(Integer x) { System.out.println("Integer"); }
    void process(int... x)  { System.out.println("varargs"); }
}

var o = new Overload();
o.process(42);    // "int"     — точное совпадение
o.process(42L);   // "long"    — точное совпадение
// Если убрать process(int): o.process(42) → "long" (расширение, не autoboxing!)
```

**Ловушка на собеседовании:**

```java
void test(Object obj) { System.out.println("Object"); }
void test(String str) { System.out.println("String"); }

test(null); // "String" — наиболее специфичный из этих двух; две несвязанные перегрузки могут быть неоднозначны
```

## Q29. Что такое локальный класс и когда его применять?

```text
Java 21. В методе экземпляра Outer.register(String prefix) объявлен
class Task implements Runnable {
    public void run() { System.out.println(prefix + Outer.this.largeState.length); }
}
Долгоживущий реестр хранит new Task(). Что удерживает Task?
Что меняется при переприсваивании параметра prefix внутри register?
```

`Task` обращается к `Outer.this` и захватывает значение `prefix`. Реестр удерживает оба объекта, пока хранит `Task`. Присваивание параметру `prefix` сделает его не effectively final, поэтому использование из `Task` перестанет компилироваться. Сам объект, доступный по захваченной ссылке, может быть изменяемым. [JLS §8.1.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.3), [§14.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.3)

Локальный класс объявляют по имени внутри блока, например в теле метода. Виден только в пределах этого блока и захватывает его `final`/effectively final переменные. Имя позволяет использовать тип в нескольких объявлениях и создавать экземпляры через один и тот же именованный конструктор.

```java
public List<String> filterAndFormat(List<String> items, String prefix) {
    
    class Formatter { // локальный класс — виден только в этом методе
        String format(String item) {
            return prefix + ": " + item.toUpperCase(); // доступ к effectively final prefix
        }
    }
    
    var formatter = new Formatter();
    return items.stream()
        .filter(item -> item.startsWith(prefix))
        .map(formatter::format)
        .toList();
}
```

Локальный класс удобен, когда в одном блоке нужен именованный тип со своим состоянием или конструктором. В показанном примере `Stream.toList()` доступен с Java 16.

## Q30. Когда использовать абстрактный класс, а когда интерфейс?

```text
В Java 21 класс Child наследует Base и реализует Named.
У Base есть public String name() с результатом "base",
у Named есть default String name() с результатом "interface".
У Child нет собственного name(). Что вернёт вызов через ссылку Named?
Если Child уже связан с Base, чем выразить общий контракт для другого класса?
```

Вызов через `Named` вернёт `"base"`. Применяется унаследованный конкретный публичный метод `Base.name()`. Интерфейс `Named` задаёт тот же контракт для классов с другими суперклассами. Сами классы могут поддерживать общий алгоритм через композицию, если наследование общей реализации неудобно. [JLS §8.4.8](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8)

Решающий критерий — нужно ли **общее состояние и конструктор**. Если подклассам нужны общие поля или шаблонный метод с управляемым жизненным циклом — берите `abstract class`. Если нужен только контракт (особенно для несвязанных по природе классов) или множественное наследование поведения — `interface`. Современный совет: начинайте с интерфейса и переходите к абстрактному классу только когда состояние действительно понадобится.

| Ситуация | Выбор |
|---|---|
| Нужен общий контракт для несвязанных классов | `interface` |
| Нужно общее состояние (поля) для подклассов | `abstract class` |
| Шаблонный метод (Template Method pattern) | `abstract class` |
| Множественное наследование поведения | `interface` с `default`-методами |
| Моделирование закрытой иерархии (ADT) | `sealed interface` + `record` |
| Маркер для фреймворка | `interface` (напр. `Serializable`) |

```java
// Абстрактный класс: общий шаблон с состоянием
public abstract class AbstractRepository<T> {
    protected final DataSource ds;
    
    protected AbstractRepository(DataSource ds) { this.ds = ds; }
    
    public final T findById(long id) {  // Template Method
        var sql = buildSelectQuery(id);
        return executeQuery(sql);
    }
    
    protected abstract String buildSelectQuery(long id);
    protected abstract T executeQuery(String sql);
}

// Интерфейс: контракт без состояния
public interface Auditable {
    Instant createdAt();
    Instant updatedAt();
    
    default Duration age() {
        return Duration.between(createdAt(), Instant.now());
    }
}
```

> **Совет на собеседовании**: начинайте с интерфейса. Переходите к абстрактному классу только когда реально нужны общие поля или конструктор. Подробнее — в [вопросах по паттернам проектирования](../../design-patterns/design-patterns-interview.md).

## Q31. (!) Как работает pattern matching в `switch` (Java 21)?

```text
Java 21 без preview. В библиотеке v1 есть sealed interface Shape
permits Circle, Rectangle. Оба типа являются record и реализуют Shape напрямую.
Отдельно с v1 скомпилировали клиента с методом:
static int kind(Shape s) {
    return switch (s) {
        case Circle c -> 1;
        case Rectangle r -> 2;
    };
}
В v2 библиотека добавляет прямой record Triangle implements Shape и вносит
его в permits. Остальные типы и их сигнатуры сохранены. Сравните два опыта.
1. Собирают тот же исходник клиента, используя только библиотеку v2.
2. Запускают старый class-файл клиента без пересборки. В classpath только
   библиотека v2 и старый клиент. Вызывают kind с ненулевым Triangle из v2.
Что произойдёт в каждом опыте?
```

Пересборка клиента с новой библиотекой обнаружит неполное покрытие. Старый клиент с новым `Triangle` при отсутствии совпавшего паттерна получит `MatchException`. С `null` и без `case null` возникнет `NullPointerException`. [JLS §14.11.1.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1), [§15.28.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.2)

Если в отдельном опыте у клиента с самого выпуска v1 вместо `case Rectangle r` стоит `case Shape other -> 2`, ненулевой `Triangle` попадёт в эту общую ветвь. Такой клиент сохраняет полноту при пересборке и возвращает `2` при запуске старого байткода с v2. Полноту определяют паттерны и покрываемые ими типы.

Java 21 сделал **pattern matching в `switch`** стабильной фичей (JEP 441). До стабилизации этой возможности обычные метки `case` задавали константы. В Java 21 метка может содержать паттерн типа, а селектор может иметь любой ссылочный тип. Метка вида `case Circle c` одновременно проверяет тип и связывает переменную `c` уже приведённого типа, а `when` добавляет произвольное условие.

```java
sealed interface Shape permits Circle, Rectangle, Triangle {}
record Circle(double radius) implements Shape {}
record Rectangle(double w, double h) implements Shape {}
record Triangle(double base, double height) implements Shape {}

// Pattern matching в switch
double area = switch (shape) {
    case Circle c    -> Math.PI * c.radius() * c.radius();
    case Rectangle r -> r.w() * r.h();
    case Triangle t  -> 0.5 * t.base() * t.height();
    // default не нужен — компилятор видит sealed-иерархию
};
```

**Guarded patterns** (охраняемые паттерны) — условие `when` после паттерна:

```java
String describe(Object obj) {
    return switch (obj) {
        case Integer i when i < 0  -> "отрицательное: " + i;
        case Integer i when i == 0 -> "ноль";
        case Integer i             -> "положительное: " + i;
        case String s when s.isEmpty() -> "пустая строка";
        case String s  -> "строка: " + s;
        case null      -> "null";
        default        -> "другой тип: " + obj.getClass().getSimpleName();
    };
}
```

**Паттерн деконструкции record** (Java 21+):

```java
// Без деконструкции
if (shape instanceof Circle c) {
    System.out.println(c.radius());
}

// С деконструкцией в switch
switch (shape) {
    case Circle(double r) -> System.out.println("Радиус: " + r);
    case Rectangle(double w, double h) -> System.out.println(w + "x" + h);
    case Triangle t -> System.out.println(t.base() + "x" + t.height());
}
```

**Полнота и порядок.** Более широкий паттерн без guard может сделать последующий более узкий паттерн недостижимым, что приводит к ошибке компиляции. `default` не покрывает `null`. Для обработки `null` добавьте `case null`. Guard на несовпавшем паттерне не вычисляется. Record patterns также стали финальной возможностью в Java 21 (JEP 440). [JEP 440](https://openjdk.org/jeps/440), [JEP 441](https://openjdk.org/jeps/441)

## Q32. (!) Что такое `text blocks` и как они обрабатывают отступы?

```text
Java 21. Оцените строки a и b, используя · для пробела и \n для перевода строки.
Внутри литералов только обычные пробелы, без табуляции.
String a = """
           hello
           """;
String b = """
           hello
    """;
Отличаются ли строки, если каждый блок целиком сдвинуть ещё на два пробела?
```

`a` равно `hello\n`, а `b` равно `·······hello\n`. В `b` общий отступ равен четырём пробелам по строке с закрывающим разделителем. При сдвиге всего литерала вправо на два пробела общий минимум тоже вырастет на два. Обе строки сохранят значения. Text blocks были preview в Java 13 и 14, финальная возможность появилась в Java 15. [JEP 378](https://openjdk.org/jeps/378), [JLS §3.10.6](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.10.6)

`Text blocks` позволяют записать строку с обычными переводами строк и одиночными двойными кавычками в исходнике. Открываются тройной кавычкой `"""` плюс обязательный перевод строки, закрываются `"""`. Из общего отступа строк вычисляется часть, которую компилятор удалит. Это позволяет выровнять вложенный JSON, SQL или HTML относительно окружающего Java-кода.

```java
// Обычная строка с JSON — неудобно
String json = "{\n  \"name\": \"Alice\",\n  \"age\": 30\n}";

// Эквивалентный text block
String block = """
        {
          "name": "Alice",
          "age": 30
        }""";
System.out.println(json.equals(block)); // true
```

Компилятор нормализует переводы строк до LF, затем удаляет случайные отступы по правилам `stripIndent()` и только после этого обрабатывает escape-последовательности. В общий минимум входят непустые строки и последняя строка, если она состоит из пробелов перед закрывающим разделителем. Пробелы в конце строк также удаляются. Если закрывающий разделитель стоит сразу после текста, строка заканчивается этим текстом без завершающего `\n`.

```java
// Закрывающий """ влияет на отступ!
String a = """
           hello
           """;    // удалит 11 пробелов → "hello\n"

String b = """
           hello
    """;           // удалит только 4 пробела → "       hello\n"
```

**Специальные escape-последовательности:**

| Последовательность | Значение |
|--------------------|----------|
| `\n` | Перевод строки (обычный) |
| `\` в конце строки | Продолжение строки без `\n` |
| `\s` | Пробел (защищает концевые пробелы от удаления) |

```java
String noNewline = """
        Hello, \
        World!
        """;  // → "Hello, World!\n"

String keepSpaces = """
        "name": "Alice",\s
        """;  // \s добавляет пробел после удаления случайных пробелов
```

**Кавычки** внутри text block не нужно экранировать (кроме `"""`):

```java
String html = """
        <a href="https://example.com">link</a>
        """; // кавычки без экранирования
```

## Q33. (!) Какие производительностные различия между примитивами и обёртками?

```text
Java 21. Один цикл суммирует диапазон long через Long sum = 0L,
другой через long sum = 0L. В обоих циклах выполняется sum += i.
Что выполняет компилятор и что можно заключить об аллокациях без замеров?
Отдельно сравните только что созданные int[100] и Integer[100].
```

В цикле с `Long` компилятор реализует распаковку, сложение `long` и обратную упаковку. У цикла с `long` двух преобразований нет. Из этого нельзя вывести число аллокаций: значение может быть кэшировано, а JIT иногда устраняет объект, если тот не покидает оптимизируемый участок. `new Integer[100]` создаёт массив из ста слотов `null`, без ста обёрток. Можно проверять выделения и время на своей нагрузке, например с JMH и профилем GC. [JLS §15.26.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.26.2), [OpenJDK JMH](https://openjdk.org/projects/code-tools/jmh/)

Разница между `int` и `Integer` критична для высоконагруженных приложений и сводится к двум вещам: **отдельные объекты-обёртки обычно требуют больше памяти**, чем массив примитивов, а **боксинг может создавать лишние объекты**, нагружая аллокатор и сборщик мусора. На больших массивах и в горячих циклах разницу стоит измерять для конкретной JVM и нагрузки.

**Память:** элемент `int[]` содержит 32-битное значение; элемент `Integer[]` содержит ссылку, а сами объекты `Integer` при наличии требуют дополнительной памяти. Точный размер зависит от JVM и её настроек.

```java
// int[] — значения размещены вместе; к ним добавляются накладные расходы массива
int[] ints = new int[100];

// Integer[] после создания содержит 100 null-ссылок, но ни одного Integer
Integer[] integers = new Integer[100];
```

**Производительность boxing/unboxing:**

```java
// Сумма через Long
Long sum = 0L;
for (long i = 0; i < 1_000_000; i++) {
    sum += i; // unbox Long, add, box Long; фактические аллокации зависят от JIT
}

// Сумма через long
long primitiveSum = 0L;
for (long i = 0; i < 1_000_000; i++) {
    primitiveSum += i; // никакого boxing
}
```

**Integer Cache:** `Integer.valueOf()` гарантированно возвращает кэшированные объекты для -128..127; вне диапазона гарантии нет:

```java
Integer a = 127, b = 127; // a == b → true (кэш)
Integer c = 128, d = 128; // c == d вне гарантированного диапазона не определяет равенство значений
```

**Когда обёртки оправданы:**
- Коллекции (`List<Integer>`, `Map<String, Long>`)
- `null`-значение как сигнал отсутствия
- Рефлексия, дженерики
- `Optional<Integer>` вместо `OptionalInt` (когда нужна цепочка map)

**Когда обычно выбирают примитивы:**
- Математические вычисления, циклы
- Массивы для числовых данных
- Поля в domain-классах без `null`

## Q34. Какие подводные камни у `var` при выводе типов?

```text
Java 21. Рассмотрите два объявления:
var values = new java.util.ArrayList<>();
var object = new Object() { String greet() { return "hello"; } };
Какие типы выводятся и допустимы ли values.add("x"), values.add(42)
и object.greet()? Что изменится при явном Object вместо var у object?
```

У `values` тип `ArrayList<Object>`, принимаются оба `add`. У `object` выведен тип анонимного класса, поэтому `greet()` доступен. Явное объявление `Object object` скрывает этот член от статического разрешения. В параметрах лямбды с Java 11 действует отдельное правило: если выбран `var`, он применяется ко всем параметрам списка. [JLS §14.4.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.4.1), [JEP 323](https://openjdk.org/jeps/323)

Для `var` компилятор рассматривает инициализатор как самостоятельное выражение, без целевого типа переменной. Затем выполняет восходящую проекцию служебных переменных типов. Выведенный статический тип фиксируется в объявлении.

**1. Тип выводится как конкретный, а не как интерфейс:**

```java
// Тип переменной — ArrayList<String>, а не List<String>!
var list = new ArrayList<String>();
list.trimToSize(); // метод ArrayList, недоступный через List

// Лучше явно:
List<String> list = new ArrayList<>();
```

**2. Анонимные классы расширяют возможности `var`:**

```java
// var захватывает анонимный тип с дополнительным методом!
var obj = new Object() {
    String greet() { return "hello"; }
};
obj.greet(); // работает — тип виден компилятору в локальном scope
```

**3. Инициализатор определяет тип — изменить нельзя:**

```java
var x = 42;    // тип int, не Integer
var y = 42L;   // тип long
var z = 42.0;  // тип double
// x = "hello"; // ошибка компиляции — тип уже зафиксирован
```

**4. Границы wildcard сохраняются:**

```java
List<? extends Number> source = List.of(1, 2);
var numbers = source;
Number n = numbers.get(0);
// numbers.add(3); // тип фактического элемента не известен
```

Тип `numbers` выражает верхнюю границу `Number`. Временная переменная capture не становится частью типа, доступного в следующих операторах.

**5. `var` в lambda и method reference — нельзя:**

```java
// Ошибка: нет target type для вывода
// var fn = (x) -> x * 2;

// Нужно явно:
Function<Integer, Integer> fn = (x) -> x * 2;

// Но в Java 11 var можно в параметрах лямбды (для аннотаций):
java.util.function.BinaryOperator<Integer> add = (var x, var y) -> x + y;
```

## Q35. (!) `EnumSet` и `EnumMap` — зачем нужны и как устроены?

```text
Java 21. enum Permission { READ, WRITE, EXECUTE }
Нужны набор разрешений и карта подписей к ним. Приложение само сохранило
маску 0b010, где бит задан через ordinal(). Новая версия должна вставить
REVIEW перед WRITE. Что станет означать старая маска?
Какие API подходят для коллекций и какой формат подойдёт для их хранения?
```

Для набора подходит `EnumSet<Permission>`, для карты `EnumMap<Permission, String>`. В собственной сохранённой маске приложения бит 1 был `WRITE`, а после вставки соответствует `REVIEW`. При записи долговечного формата храните стабильные идентификаторы констант и задайте правила миграции. Например, можно использовать имена с контрактом сохранения имён либо отдельные неизменяемые коды. Пример с маской описывает формат приложения. Стандартная сериализация enum-константы пишет имя, а стандартная сериализация `EnumSet` в OpenJDK 21 сохраняет элементы через proxy. [EnumSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/EnumSet.html), [EnumMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/EnumMap.html), [OpenJDK 21, EnumSet](https://github.com/openjdk/jdk21u/blob/jdk-21.0.10-ga/src/java.base/share/classes/java/util/EnumSet.java), [спецификация сериализации](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-enum-constants)

`EnumSet` и `EnumMap` — специализированные коллекции для enum-элементов и enum-ключей. Обычно они экономны и дают быстрые операции, потому что используют главную особенность enum: у каждой константы есть фиксированный порядковый номер `ordinal()`. Это позволяет хранить данные не в хэш-таблице, а в битовой маске или плотном массиве — без хэширования, коллизий и упаковки в bucket-ы.

`EnumSet` реализует `Set` для констант одного enum-типа. OpenJDK 21 хранит присутствие констант в одном `long` у `RegularEnumSet` для перечислений до 64 констант включительно и в массиве `long[]` у `JumboEnumSet` для остальных. Для массовых операций над двумя такими наборами используется обработка битов. Стоимость зависит от числа слов в представлении.

```java
public enum Permission { READ, WRITE, EXECUTE, DELETE }

// Создание
EnumSet<Permission> readOnly = EnumSet.of(Permission.READ);
EnumSet<Permission> all      = EnumSet.allOf(Permission.class);
EnumSet<Permission> none     = EnumSet.noneOf(Permission.class);
EnumSet<Permission> writeOps = EnumSet.of(Permission.WRITE, Permission.DELETE);

// Complement — дополнение
EnumSet<Permission> noWrite  = EnumSet.complementOf(writeOps);

// Проверка и добавление выполняются быстро; сложность массовых операций зависит от размера enum
readOnly.add(Permission.EXECUTE);
readOnly.contains(Permission.WRITE); // false

// Пересечение, объединение
EnumSet<Permission> intersection = EnumSet.copyOf(readOnly);
intersection.retainAll(all);
```

**`EnumMap`** — реализация `Map`, где ключами служат `enum`-константы. Внутри — обычный массив значений, индексированный по `ordinal()` ключа: получение значения сводится к доступу по индексу (никакого хэша), а итерация всегда идёт **в порядке объявления констант**:

```java
EnumMap<Permission, String> descriptions = new EnumMap<>(Permission.class);
descriptions.put(Permission.READ,    "Чтение файлов");
descriptions.put(Permission.WRITE,   "Запись файлов");
descriptions.put(Permission.EXECUTE, "Выполнение");
descriptions.put(Permission.DELETE,  "Удаление");

// Итерация в порядке объявления enum-констант (гарантировано!)
descriptions.forEach((perm, desc) -> System.out.println(perm + ": " + desc));
```

**Сравнение с `HashSet`/`HashMap`:**

| | `EnumSet` | `HashSet` | `EnumMap` | `HashMap` |
|--|-----------|-----------|-----------|-----------|
| Память | Зависит от числа enum-констант; битовое представление | Зависит от числа элементов и таблицы | Массив по числу enum-констант | Зависит от числа элементов и таблицы |
| Базовые операции | O(1) для одного элемента | Ожидаемое O(1) при хорошем распределении хешей | O(1) для одного ключа | Ожидаемое O(1) при хорошем распределении хешей |
| Порядок | По `ordinal()` | Не гарантирован | По `ordinal()` | Не гарантирован |
| `null` элемент/ключ | Нет | Да | Нет; `null` как значение допустим | Да |

**Когда использовать:** если множество или ключи карты ограничены одним enum-типом, рассмотрите `EnumSet` и `EnumMap`. Они сохраняют порядок констант и обычно экономны; проверяйте требования к `null` и интерфейсному контракту.

## Q36. Как `sealed class` работает с `permits` в разных файлах?

```text
Java 21. public sealed interface Shape permits Circle объявлен в пакете api
именованного модуля shapes. Circle является public record и реализует Shape.
Сравните два переноса Circle с соответствующим обновлением имён и импортов:
в другой пакет того же модуля и в другой именованный модуль.
Какое ограничение действует для кода на classpath?
```

Прямой подтип может перейти в другой пакет того же именованного модуля при соблюдении доступности. Перенос в другой именованный модуль нарушает правило `permits`. При компиляции кода в безымянном модуле прямые подтипы должны оставаться в том же пакете. [JLS §9.1.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1.4), [§8.1.6](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.6)

Разрешённые прямые подтипы могут быть в разных файлах. В именованном модуле они остаются в том же модуле, а на classpath должны принадлежать тому же пакету. При переносе в другой пакет проверьте доступность типов и обновите импорты или полные имена.

```java
// Shape.java
public sealed interface Shape permits Circle, Rectangle, Triangle {}

// Circle.java
public record Circle(double radius) implements Shape {}

// Rectangle.java
public record Rectangle(double w, double h) implements Shape {}

// Triangle.java — non-sealed, открыта для наследования
public non-sealed class Triangle implements Shape {
    private double base, height;
    // ...
}
```

**Ключевые правила:**
- `permits` можно опустить, если все разрешённые прямые подтипы объявлены в **той же единице компиляции** (компилятор выводит их автоматически)
- Для именованного модуля разрешённые подтипы должны быть в том же модуле; без именованного модуля — в том же пакете. Это правило действует с появления sealed-типов в Java 17.
- Каждый перечисленный тип должен непосредственно наследовать или реализовывать sealed-тип

**Три варианта для подкласса:**

```java
// Самостоятельная альтернатива предыдущему примеру, одна единица компиляции
sealed interface Shape permits Circle, Polygon, FreeShape {}

record Circle(double radius) implements Shape {}
sealed interface Polygon extends Shape permits Triangle {}
record Triangle(double base, double height) implements Polygon {}
non-sealed class FreeShape implements Shape {}
```

## Q37. Что такое компактный конструктор `record` и каноническая форма?

```text
Java 21, record Range(int min, int max). Контракт требует min >= 0 и min <= max.
Компактное тело сначала проверяет if (min > max) throw new IllegalArgumentException();
затем выполняет min = Math.max(min, 0);.
Что вернёт accessor min() после new Range(-2, 1)?
Выполнится ли контракт после new Range(-3, -1)? Как изменить порядок?
```

При исходном порядке `new Range(-2, 1).min()` даёт `0`: запись поля в компактном конструкторе использует изменённый параметр. Для `new Range(-3, -1)` исходная проверка проходит, а после нормализации получается недопустимое состояние `(0, -1)`. Сначала нормализуйте параметры, затем проверьте инвариант. В компактном теле нельзя писать в поля компонентов явно. [JLS §8.10.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.4)

`record` (Java 16) всегда имеет **канонический конструктор** — тот, что принимает все компоненты в порядке объявления; по умолчанию он сгенерирован неявно. Если нужна валидация или нормализация входных данных, его переопределяют — в одной из двух форм.

**Компактный конструктор** (compact constructor) — короткая форма: пишется `public Range {...}` без списка параметров и без присваиваний `this.x = x`. Параметры доступны как обычные переменные, а присваивание полям компилятор дописывает сам **в конце**. Внутри удобно валидировать и менять параметры — изменённые значения и попадут в поля. Это идиоматичное место для всех проверок record:

```java
public record Range(int min, int max) {
    // Компактный конструктор — только валидация и нормализация
    public Range {
        min = Math.max(min, 0);
        if (min > max) throw new IllegalArgumentException("min > max");
    }
    // Компилятор добавит: this.min = min; this.max = max;
}
```

Если вычислить `int normalizedMin = Math.max(min, 0);`, проверить `normalizedMin > max` и оставить параметр `min` без присваивания, исходный минимум попадёт в поле. У `new Range(-2, 1)` тогда `min()` вернёт `-2`, хотя проверка нормализованного локала прошла.

**Явный канонический конструктор** — полная форма с параметрами и присваиванием:

```java
public record Point(int x, int y) {
    public Point(int x, int y) {
        this.x = x; // здесь присваиваем сами
        this.y = y;
    }
}
```

**Дополнительные конструкторы** в Java 21 начинаются с `this(...)` и напрямую или через другой конструктор доходят до канонического.

```java
public record Point(int x, int y) {
    // Дополнительный конструктор
    public Point(int coord) {
        this(coord, coord); // ОБЯЗАТЕЛЬНО делегировать this(...)
    }
}
```

**Ограничения record:**
- Все компоненты неявно `private final`
- Нет `extends` (только `implements`)
- Не может быть `abstract`
- Вложенный или локальный `record` неявно `static`
- Нельзя объявлять поля экземпляра, только статические

## Q38. Что вернут два поиска в `Map` с ключом типа `record`, содержащим массив?

<a id="q38-почему-record-с-массивом-не-находится-в-map-по-новому-ключу-с-теми-же-элементами"></a>

```text
Java 21, record Key(int[] ids) {}, без переопределённых методов.
var map = new java.util.HashMap<Key, String>();
int[] ids = {1, 2};
map.put(new Key(ids), "found");
Сравните map.get(new Key(ids)) и map.get(new Key(new int[] {1, 2})).
Какие свойства должен иметь ключ, если требуется равенство по содержимому?
```

Новый `Key(ids)` с той же ссылкой на массив находит `"found"`. С отдельным массивом `new int[] {1, 2}` результат `null`: стандартный `equals()` у записи считает эти компоненты различными. Для неравенства достаточно различия ссылок, даже если хеши случайно совпали. [JLS §8.10.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.3), [Java SE 21, Record.equals](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Record.html#equals(java.lang.Object))

`record` генерирует `equals()` и `hashCode()` из своих компонентов. Для ссылочного компонента сравнение эквивалентно `Objects.equals()`. У массива метод `equals()` не сравнивает элементы, а наследует сравнение по ссылке из `Object`. Поэтому два отдельных массива с одинаковыми элементами дают разные ключи.

```java
record Key(int[] ids) {}

Map<Key, String> values = new HashMap<>();
values.put(new Key(new int[]{1, 2}), "найдено");
System.out.println(values.get(new Key(new int[]{1, 2}))); // null
```

Для ключа с семантикой содержимого лучше выбрать действительно неизменяемое значение компонента. Если массив необходим, явно реализуйте `equals()` через `Arrays.equals()` и `hashCode()` через `Arrays.hashCode()`, а также защищайте состояние от изменения копированием массива при создании и возврате из accessor-метода. Одно лишь копирование не меняет стандартное сравнение массивов по ссылке.

Один вариант ключа для массива примитивов:

```java
record ContentKey(int[] ids) {
    ContentKey { ids = ids.clone(); }

    @Override public int[] ids() { return ids.clone(); }

    @Override public boolean equals(Object other) {
        return other instanceof ContentKey key
            && java.util.Arrays.equals(ids, key.ids);
    }

    @Override public int hashCode() {
        return java.util.Arrays.hashCode(ids);
    }
}
```

Здесь параметр должен быть ненулевым. Копии защищают ключ от изменения как через переданный массив, так и через аксессор. Для массива ссылок дополнительно учитывайте изменяемость элементов.

---

## See also

- [Java Generics](java-generics-interview.md) — дженерики, `type erasure`, `wildcard` — обобщённые типы как расширение системы типов Java
- [OOP & Java](java-oop-interview.md) — наследование, полиморфизм, инкапсуляция — как типы взаимодействуют через объектную модель
- [Java Collections](java-collections-interview.md) — коллекции и их связь с типами: `List<Integer>` vs `int[]`, boxing overhead
- [Java Core](java-core-interview.md) — основы языка: `Object` как корень иерархии, `equals`/`hashCode` и boxing
- [Java 8+](java-8-interview.md) — лямбды, `Stream API`, `Optional` — функциональные типы и `var` в Java 10+
- [JVM](../../jvm/jvm-interview.md) — представление типов в байт-коде, `checkcast`, `instanceof` на уровне JVM, boxing в памяти
- [Java 17-21](java-17-21-interview.md) — `record`, `sealed classes`, pattern matching — новые конструкции системы типов
