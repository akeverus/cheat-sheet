---
title: "Вопросы на собеседовании: Паттерн-матчинг в Java"
description: "Pattern Matching в Java (JEP 441, 440): instanceof patterns, switch expressions, record patterns, guarded patterns, sealed types, exhaustiveness checking"
tags:
  - interview
  - java
  - java-pattern-matching-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Pattern Matching"
  - "Pattern Matching собеседование"
  - "Java 21 pattern matching"
prerequisites: []
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: Паттерн-матчинг в Java

Основные примеры рассчитаны на Java 21 без preview. Шаблоны расширяют `instanceof` и `switch`: позволяют связать значение с переменной нужного типа, разобрать компоненты record и проверить полноту веток по sealed-иерархии.

Дата последнего обновления: 2026-11-05

## Полезные ссылки

### Официальная документация

- [Oracle: Pattern Matching for switch](https://docs.oracle.com/en/java/javase/21/language/pattern-matching-switch.html) — ветки, guards и полнота.
- [Oracle: Record Patterns](https://docs.oracle.com/en/java/javase/21/language/record-patterns.html) — деконструкция и вывод аргументов типа.
- [Oracle: Unnamed Variables and Patterns](https://docs.oracle.com/en/java/javase/22/language/unnamed-variables-and-patterns.html) — `_` в Java 22.

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое Pattern Matching в Java и какие формы он принимает?

```text
Сравните три операции Java 21 без preview. Значение value объявлено как Object.
1. Узнать длину строки, если value содержит String.
2. Для String и Integer выполнить разные ветки и получить строку результата.
3. Если value содержит record Point(int x, int y), использовать обе координаты.
Какие средства языка подходят для каждого случая и когда они стали финальными?
```

**Pattern matching** проверяет значение по шаблону и связывает переменные, когда шаблон подходит. Например, `obj instanceof String s` даёт переменную `s` типа `String`. Ручная проверка с последующим cast повторяет тип в двух местах, где его легко изменить несогласованно.

- **Java 14**: [switch expressions](https://openjdk.org/jeps/361) и стрелочные ветки вышли в финальном виде. Switch по шаблонам появился позже.
- **Java 16**: [type patterns для `instanceof`](https://openjdk.org/jeps/394) вышли из preview Java 14–15.
- **Java 17**: [sealed-классы и интерфейсы](https://openjdk.org/jeps/409) вышли из preview Java 15–16.
- **Java 21**: [record patterns](https://openjdk.org/jeps/440) стали финальными после preview в Java 19–20, а [pattern matching для `switch`](https://openjdk.org/jeps/441) после preview в Java 17–20.
- **Java 22**: [безымянные переменные и шаблоны `_`](https://openjdk.org/jeps/456) стали финальными после preview в Java 21.
- **Java 23–27**: расширение для примитивов в шаблонах, `instanceof` и `switch` проходит отдельные preview. Первый описан в [JEP 455](https://openjdk.org/jeps/455), пятый в [JEP 532](https://openjdk.org/jeps/532). Правила основного примера относятся к Java 21.

```java
Object obj = "java";
// Проверка типа и явное приведение
if (obj instanceof String) {
    String s = (String) obj;
    System.out.println(s.length());
}

// С pattern matching (Java 16+)
if (obj instanceof String s) {
    System.out.println(s.length());
}

// В switch (Java 21+)
String result = switch (obj) {
    case String s -> "String: " + s;
    case Integer i -> "Int: " + i;
    case null -> "null";
    default -> "Unknown";
};
```

## Q2. Что нового в `instanceof` pattern matching и что такое flow scoping?

```text
Java 21. Рассматривайте методы независимо. В каких местах компилятор позволит
обратиться к s и что меняется, если в условии and заменить && на ||?

static int and(Object o) {
    if (o instanceof String s && s.length() > 2) return s.length();
    return 0;
}
static int early(Object o) {
    if (!(o instanceof String s)) return -1;
    return s.length();
}
```

В `instanceof` появился **type pattern** — `obj instanceof Type var`. Если проверка проходит, компилятор сам приводит значение и кладёт его в переменную `var` уже нужного типа. Cast и отдельное объявление переменной больше не пишутся вручную.

**Flow scoping** — компилятор анализирует поток управления и делает binding variable видимой ровно там, где её тип гарантированно подтверждён, а не строго в `if`-блоке.

```java
Object obj = "flow";

// Type test + binding variable
if (obj instanceof Integer i) {
    System.out.println(i + 1);   // i уже Integer, auto-unboxing
}

// Сужение в && — s доступен уже во второй части условия
if (obj instanceof String s && !s.isEmpty()) {
    System.out.println(s.length());
}

// Ранний выход из метода при несовпадении
static int viaEarlyReturn(Object obj) {
    if (!(obj instanceof String s)) {
        return -1;               // s здесь недоступен
    }
    return s.length();           // ЗДЕСЬ s доступен (flow scoping)
}

// То же самое через throw
static void viaThrow(Object obj) {
    if (!(obj instanceof String t)) {
        throw new IllegalArgumentException();
    }
    System.out.println(t.length());
}
```

Ключевые свойства:

- **Сужение в `&&`:** в `obj instanceof String s && !s.isEmpty()` переменная `s` уже доступна во второй части условия — к моменту её проверки тип уже подтверждён.
- **Расширение через early return/throw:** после `if (!(obj instanceof String s)) return ...;` компилятор знает, что на этом пути шаблон сматчился, поэтому `s` видна в остальном коде метода. Тип самого `obj` при этом не сужается: `obj.length()` не скомпилируется («cannot find symbol»), а `obj` можно даже переприсвоить — `s` от этого не пострадает.
- **Полярность решает в `||`:** переменная видна там, где шаблон доказан. В `a || b` правая часть выполняется, когда левая ложна, поэтому после `obj instanceof String s || ...` переменная `s` во второй части недоступна (`cannot find symbol`), а после `!(obj instanceof String s) || s.isEmpty()` — доступна.

Переменную шаблона можно переприсвоить, если она объявлена без `final`. При захвате в лямбду действует обычное требование `final` или effectively final. [JLS 21, §6.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.3)

## Q3. Что такое switch expressions и как они связаны с pattern matching?

```text
Сравните фрагменты внутри метода. day имеет тип Day (enum из двух значений A и B),
o имеет тип Object. На каких финальных версиях доступны сами конструкции и какие
из фрагментов вычисляются в значение?

switch (day) { case A -> System.out.println(1); case B -> System.out.println(2); }
int n = switch (day) { case A: yield 1; case B: yield 2; };
String s = switch (o) { case Integer i -> i.toString(); default -> "other"; };
```

**Switch expression** (Java 14, JEP 361) — это `switch`, который вычисляется в значение. Записать его можно двумя формами: стрелочной `case L -> ...` (без проваливания и без `break`) и двоеточной, где значение отдаёт `yield`. Шаблоны в `case` разрешены в обеих формах, но на практике их пишут в стрелочной: в `case` теперь допустимы не только константы (`case Integer i ->`).

Java 14 финализировала выражение `switch`, стрелочную форму и `yield`. Стрелка подходит и для оператора, например `case A -> doSomething();`. Java 21 финализировала шаблоны в `case` в обеих формах и для обоих видов `switch`. В карточке первый фрагмент выполняет действие, второй вычисляет число, третий вычисляет строку и требует поддержки шаблонов. [JEP 361](https://openjdk.org/jeps/361), [JEP 441](https://openjdk.org/jeps/441)

На Java 21 двоеточная форма также принимает шаблоны. Например, `switch (obj) { case Integer i: System.out.println(i); break; default: break; }`. Один `case Integer i:` не покрывает селектор `Object`. Проваливание в группу с меткой, объявляющей переменную шаблона, запрещено. Иначе в теле можно было бы обратиться к переменной, которую это прохождение не связало. [JLS 21, §14.11.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1)

```java
// Старый switch statement — нужен break, иначе проваливание вниз
switch (day) {
    case MONDAY:
    case FRIDAY:
    case SUNDAY:
        System.out.println(6);
        break;
    case TUESDAY:
        System.out.println(7);
        break;
    default:
        System.out.println(0);
}

// Java 14+ switch expression — стрелки, нет падения, возвращает значение.
// default не нужен, потому что перечислены все константы enum: switch
// expression обязан быть исчерпывающим
int letters = switch (day) {
    case MONDAY, FRIDAY, SUNDAY -> 6;
    case TUESDAY -> 7;
    case THURSDAY, SATURDAY -> 8;
    case WEDNESDAY -> 9;
};

// Java 21+ pattern matching в switch
String format(Object obj) {
    return switch (obj) {
        case Integer i -> "int %d".formatted(i);
        case Long l -> "long %d".formatted(l);
        case Double d -> "double %f".formatted(d);
        case String s -> "String %s".formatted(s);
        case null, default -> "Unknown";
    };
}
```

## Q4. Что такое Record Patterns (JEP 440) и зачем они нужны?

```text
Java 21 без preview.
record Point(int x, int y) {}
record Rectangle(Point topLeft, Point bottomRight) {}

Через переменную типа Object приходят Rectangle(Point(1, 2), Point(4, 6))
и Rectangle(Point(1, 2), null). Как получить четыре координаты внутри
одного условия и для каких входов оно сработает?
```

**Record pattern** (Java 21, JEP 440) — шаблон, который проверяет тип record и сразу деконструирует его на компоненты: `Point(int x, int y)` за один шаг проверяет, что значение — `Point`, и связывает `x` и `y` с его полями. Не нужно после `instanceof` вручную вызывать аксессоры `p.x()`, `p.y()`.

**Зачем нужны:** records описывают данные как набор именованных компонентов, а record pattern даёт обратную операцию — разобрать значение по этим же компонентам. Главная сила — **вложенность**: один шаблон рекурсивно разбирает дерево records на любую глубину (`Rectangle(Point(int x1, int y1), ...)`), вытаскивая нужные поля без промежуточных переменных.

```java
record Point(int x, int y) {}
record Rectangle(Point topLeft, Point bottomRight) {}

// Деконструкция в instanceof
Object obj = new Point(3, 5);
if (obj instanceof Point(int x, int y)) {
    System.out.println("x=" + x + ", y=" + y);
}

// В switch
int area(Object shape) {
    return switch (shape) {
        case Point(int x, int y) -> 0;  // точка имеет нулевую площадь
        case Rectangle(Point(int x1, int y1), Point(int x2, int y2)) ->
            Math.abs((x2 - x1) * (y2 - y1));
        default -> -1;
    };
}

// Вложенная деконструкция
record Pair<A, B>(A first, B second) {}
record Triple<A, B, C>(A a, B b, C c) {}

Object nested = new Triple<>(1, new Pair<>("a", "b"), 3.0);

if (nested instanceof Triple(Integer i, Pair(String s1, String s2), Double d)) {
    System.out.println(i + ", " + s1 + s2 + ", " + d);
}
```

В карточке условие `value instanceof Rectangle(Point(int x1, int y1), Point(int x2, int y2))` связывает `1, 2, 4, 6` для первого входа. Для второго вложенный `Point(...)` не совпадает с `null`. При этом безусловный типовой шаблон компонента, например `Rectangle(Point p, Point q)`, может связать `q = null`: он применён непосредственно к компоненту типа `Point`.

Компилятор использует аксессоры компонентов. Если пользовательский аксессор бросает исключение, сопоставление бросает `MatchException` с исходным исключением в `getCause()`. [JLS 21, §14.30.1–2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.30.2)

## Q5. Что такое Sealed Classes и как они связаны с pattern matching?

```text
Java 21 без preview. Объявления показаны из одного файла.

sealed interface Shape permits Circle, Square {}
record Circle(double radius) implements Shape {}
record Square(double side) implements Shape {}

static double area(Shape shape) {
    return switch (shape) {
        case Circle c -> Math.PI * c.radius() * c.radius();
        case Square s -> s.side() * s.side();
    };
}

Нужен ли default для показанного switch? Добавьте
record Oval(double width, double height) implements Shape {}
и укажите Oval в permits у Shape. Что произойдёт при пересборке,
если оставить area без изменений?
```

**Sealed-классы и -интерфейсы** (Java 17, JEP 409) перечисляют наследников через `permits`; если клауза опущена, списком становятся наследники, объявленные в том же файле. Каждый разрешённый подтип обязан сам объявить, что делает дальше. Класс — `final`, `sealed` или `non-sealed`. Record — всегда неявно `final`, и оба других модификатора на нём нелегальны. Подтип-интерфейс — только `sealed` или `non-sealed`: `final interface` не собирается («illegal combination of modifiers»), а без модификатора компилятор ответит «sealed or non-sealed modifiers expected». Поэтому в примере ниже все три наследника — record'ы, и модификаторов им не нужно. Это превращает открытую иерархию в закрытый, известный компилятору набор вариантов — фактически алгебраический тип-сумму (ADT).

**Связь с pattern matching:** раз компилятор знает все возможные подтипы, он может проверить **exhaustiveness** — что `switch` покрывает их все. Если покрыты — `default` не нужен. Это и есть главная выгода связки: добавили новый подтип в `permits`, забыли обработать его в `switch` — при пересборке этого switch получили ошибку компиляции, а не тихий баг. Если после обновления иерархии вызвать старый бинарник `area` со значением `Oval`, непокрытое значение даст `MatchException` на JDK 21. Если изначально добавить, например, `default -> 0.0`, пересборка пройдёт и `Oval` даст `0.0` как после пересборки, так и в старом бинарнике с этой веткой. Для открытой иерархии остаток можно закрыть веткой `default` или общим типовым шаблоном. [JLS 21, §14.11.1.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1), [§15.28.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.2).

```java
public sealed interface Shape permits Circle, Square, Triangle {}
record Circle(double radius) implements Shape {}
record Square(double side) implements Shape {}
record Triangle(double base, double height) implements Shape {}

// Exhaustive switch — компилятор знает ВСЕ возможные подклассы
double area(Shape shape) {
    return switch (shape) {
        case Circle c -> Math.PI * c.radius() * c.radius();
        case Square s -> s.side() * s.side();
        case Triangle t -> 0.5 * t.base() * t.height();
        // default НЕ нужен — exhaustiveness доказан
    };
}

// При добавлении новой формы правок две, и обе обязательны:
// 1) sealed interface Shape permits Circle, Square, Triangle, Oval
// 2) record Oval(double width, double height) implements Shape {}
// Без второй — «cannot find symbol: class Oval» и «invalid permits clause»,
// без первой — «class is not allowed to extend sealed class: Shape».
// После обеих area() больше не exhaustive → нужно добавить case
```

`permits` ограничивает **прямых** подтипов. В именованном модуле они должны находиться в том же модуле, в безымянном модуле ещё и в том же пакете. При пропуске `permits` компилятор выводит прямые подтипы из той же единицы компиляции. Ветка по `non-sealed`-подтипу покрывает и его открытое поддерево. [JEP 409](https://openjdk.org/jeps/409)

## Q6. Что такое Guarded Patterns (`when` clause) и почему порядок case критичен?

```text
Java 21 без preview. Проверьте два порядка веток: как в коде и после перестановки
первых двух строк case. Для компилируемого порядка рассмотрите входы 0, 7 и "0".

static String classify(Object o) {
    return switch (o) {
        case Integer i -> "number";
        case Integer i when i == 0 -> "zero";
        default -> "other";
    };
}
```

**Guarded pattern** — это шаблон плюс дополнительное булево условие после ключевого слова `when`: `case Integer i when i < 0`. Ветка срабатывает, только если совпал тип И выполнилось условие. Это позволяет различать значения одного типа по их содержимому, а не только по классу.

**Почему порядок критичен.** В switch с pattern matching ветки проверяются сверху вниз, и побеждает первая подходящая. Если поставить общий шаблон без guard (`case Integer i`) выше специфичных с guard, он перехватит все значения, и компилятор отметит нижние ветки как **недостижимые** (dominance) — это ошибка компиляции. Правило: располагай ветки от частного к общему, шаблон без guard ставь последним как fallback.

```java
String categorize(Object obj) {
    return switch (obj) {
        // Guard с when (Java 21+)
        case Integer i when i < 0 -> "Negative int";
        case Integer i when i == 0 -> "Zero";
        case Integer i when i > 100 -> "Large int";
        case Integer i -> "Small positive int";
        case String s when s.length() > 10 -> "Long string";
        case String s -> "Short string";
        default -> "Unknown";
    };
}
```

**Эмпирическое правило:** ветки с `when` для одного типа — сверху, безусловный шаблон того же типа — снизу.

```java
// Правильно: от специфичного к общему
case Integer i when i == 0 -> "zero";
case Integer i when i < 0 -> "negative";
case Integer i -> "positive";  // fallback

// НЕПРАВИЛЬНО: общий case "съест" специфичные
case Integer i -> "positive";   // всегда matches
case Integer i when i == 0 -> ...;  // недостижим!
```

В карточке исходный порядок не компилируется. После перестановки `0` даёт `"zero"`, `7` даёт `"number"`, строка `"0"` даёт `"other"`.

Компилятор не сравнивает обычные предикаты вроде `i < 100` и `i < 10` на включение друг в друга. Если оба guard истинны, сработает первая подходящая ветка. Guard с константным `true` учитывается как безусловный для доминирования и полноты, а константный `false` запрещён. Константные метки для совместимого селектора обычно размещают перед шаблонами. [JLS 21, §14.11.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1)

## Q7. Как обрабатывать `null` в pattern matching switch (Java 21+)?

```text
Java 21 без preview. Что произойдёт для "a", числа 7 и null? Как задать одинаковый
результат для 7 и null внутри одного switch?

static String label(Object o) {
    return switch (o) {
        case String s -> "text";
        default -> "other";
    };
}
```

Исторически `switch` бросал `NullPointerException`, если значение оказывалось `null` — приходилось проверять на `null` отдельным `if` перед switch. В Java 21 появился **`case null`**: можно обработать `null` прямо как одну из веток switch.

Правила:

- **Без `case null`** поведение прежнее: `null` на входе → `NullPointerException`. Это сделано намеренно, для обратной совместимости.
- **`case null`** ловит `null` явной веткой.
- **`case null, default`** — объединяет: `null` и всё непокрытое идут в одну ветку. Удобно, когда `null` и «неизвестный тип» обрабатываются одинаково.

```java
// ДО Java 21 — switch по строке или enum падал на null
String key = null;
switch (key) {          // NullPointerException на входе в switch
    case "a" -> handleA();
    default -> handleOther();
}

// Java 21+ — явная обработка null
String handle(Object obj) {
    return switch (obj) {
        case null -> "null value";              // явно
        case String s -> "String: " + s;
        case Integer i -> "Int: " + i;
        default -> "Unknown";
    };
}

// Комбинация null с default
String handle2(Object obj) {
    return switch (obj) {
        case Integer i -> "Int";
        case null, default -> "null or unknown";  // null OR default
    };
}
```

В видимом примере `"a"` возвращает `"text"`, `7` возвращает `"other"`, а `null` приводит к `NullPointerException`. Если заменить последнюю ветку на `case null, default -> "other";`, то `7` и `null` дадут одинаковый результат. Типовая ветка `case Object value` также не перехватывает `null` в роли селектора. [JLS 21, §14.11.1.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.2)

## Q8. Как pattern matching заменяет Visitor-паттерн?

```text
Java 21 без preview. Иерархию контролирует одна команда.
sealed interface Shape permits Circle, Square, Triangle {}
record Circle(double radius) implements Shape {}
record Square(double side) implements Shape {}
record Triangle(double base, double height) implements Shape {}

Уже есть внешняя операция area, теперь нужна scaled. Позднее может появиться Oval.
Сравните объём правок для новой операции и нового подтипа в классическом Visitor
с отдельными visit для всех подтипов и в варианте с pattern matching.
```

Visitor-паттерн исторически решал задачу «добавить операцию над иерархией типов, не трогая сами типы»: иерархия объявляет метод `accept(visitor)`, а каждая новая операция — это новый класс-visitor с методом `visit` на каждый подтип. Цена — много бойлерплейта: интерфейс visitor, метод `accept` в каждом типе, double dispatch.

Pattern matching по sealed-иерархии решает ту же задачу проще: операция — это обычный метод со `switch`, который матчит подтипы напрямую. Никаких `accept`/`visit`, dispatch выражен декларативно.

```java
// Фрагмент реализации Visitor для Circle. Square и Triangle делегируют так же.
interface ShapeVisitor<R> {
    R visit(Circle c);
    R visit(Square s);
    R visit(Triangle t);
}

interface VisitableShape {
    <R> R accept(ShapeVisitor<R> visitor);
}
// и каждый тип иерархии дописывает accept:
record Circle(double radius) implements Shape, VisitableShape {
    public <R> R accept(ShapeVisitor<R> v) { return v.visit(this); }
}
```

Для варианта с `switch` используются исходные `Shape`, `Circle`, `Square` и `Triangle` из условия. Обе операции можно добавить без правок этих объявлений.

```java
double area(Shape shape) {
    return switch (shape) {
        case Circle(double r) -> Math.PI * r * r;
        case Square(double s) -> s * s;
        case Triangle(double b, double h) -> 0.5 * b * h;
    };
}

// вторая операция над той же иерархией — ещё один метод, типы не трогаем
Shape scaled(Shape shape, double k) {
    return switch (shape) {
        case Circle(double r) -> new Circle(r * k);
        case Square(double s) -> new Square(s * k);
        case Triangle(double b, double h) -> {
            double scaledBase = b * k;
            yield new Triangle(scaledBase, h * k);
        }
    };
}
```

Новая операция `scaled` в варианте со `switch` требует одного метода. В классическом Visitor для неё нужна новая реализация `ShapeVisitor`, а существующие `accept` остаются прежними. Visitor сохраняет операцию как объект, который можно передать и подменить.

Добавление `Oval` к закрытой модели требует обновить список разрешённых типов и обработчики со строгим покрытием. Для Visitor с отдельными `visit` нужно также расширить интерфейс и обновить его реализации. Если допустим общий способ обработки сторонних типов, можно выделить `non-sealed`-ветку или предусмотреть общий метод Visitor. Если каждому плагину нужно собственное поведение, его можно делегировать виртуальному методу самого подтипа.

## Q9. Что такое `yield` в switch expression и когда он нужен?

```text
Java 21 без preview. Как закончить блочную ветку, чтобы next(1) вернул 11,
а next(0) вернул 10? Что произойдёт, если на месте комментария поставить return n?

static int next(int x) {
    int result = switch (x) {
        case 0 -> 0;
        default -> {
            int n = x * x;
            /* здесь завершите ветку */
        }
    };
    return result + 10;
}
```

`yield` передаёт значение из ветки в switch expression. В форме `case L -> выражение` значение берётся прямо из выражения после стрелки. Если ветка вычисляет значение за несколько шагов, их можно записать в блоке и передать результат через `yield`.

`return` не может передать управление изнутри switch expression наружу. Попытка подставить `return n;` в карточке даёт ошибку `attempt to return out of a switch expression`. С `yield n;` выражение получает `1`, затем `return result + 10;` возвращает `11`. Для `next(0)` стрелочная ветка даёт `0`, а метод возвращает `10`.

Стрелочный блок внутри switch expression не может завершиться нормально. Если выполнение может дойти до закрывающей скобки, компилятор отклонит ветку. Блок может передать значение через `yield`, бросить исключение или продолжаться бесконечно. Например, если сохранить `case 0 -> 0` и заменить блок `default` на `{ while (true) {} }`, выражение компилируется. По-прежнему требуется хотя бы одно результирующее выражение во всём `switch`. Внутри оператора `switch` выход из метода через `return` допустим. Целью `yield` может быть только switch expression. [JLS 21, §15.28.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.1), [§14.22](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.22).

```java
int process(int x) {
    return switch (x) {
        case 0 -> 0;  // простое выражение
        case 1 -> {
            System.out.println("Processing 1");
            int result = x * x;
            yield result + 1;  // возврат из блока
        }
        default -> -1;
    };
}

// В pattern matching
String describe(Object obj) {
    return switch (obj) {
        case Integer i -> {
            int squared = i * i;
            yield "Int " + i + " squared = " + squared;
        }
        case String s -> "String: " + s;
        default -> "Other";
    };
}
```

В двоеточной форме значение также передаётся через `yield`. Например, группа меток `case 1: case 2: yield 12;` отдаёт 12 для обоих входов.

Ограничение `return` относится к выходу за пределы switch expression. Вложенная лямбда внутри ветки вправе выполнить `return` из собственного тела. [JLS 21, §14.17 и §14.21](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.21)

## Q10. Что такое Exhaustiveness Check и когда требуется `default`?

```text
Java 21 без preview. Пункты 1 и 2 независимы. Пункт 3 продолжает сценарий 1.
1. В switch expression по enum Color { RED, BLUE } ровно две ветки,
   case RED и case BLUE. Ветки default нет.
2. В switch expression по Object ровно две ветки, case String s и case Integer i,
   обе без when. Ветки default нет.
3. Собрали обработчик из пункта 1 под Java 21. Добавили константу GREEN
   и заменили только Color.class. Бинарник обработчика остался прежним.

Где нужно дополнить набор веток? Что произойдёт при вызове обработчика
из пункта 3 со значением GREEN на JDK 21?
```

**Exhaustiveness** означает, что покрытие типов ветками достаточно по правилам компилятора. Оно обязательно для switch expression и для расширенного оператора `switch`, например с шаблоном или `case null`. Обычный оператор `switch` по константам enum может остаться неполным. Наличие покрытия само по себе не обещает результат для каждого вызова: `null` без явной ветки даёт NPE, а непокрытое значение при раздельной компиляции может дать `MatchException`.

**Когда `default` не нужен** (покрытие доказуемо полное):

- **Sealed-тип:** компилятор знает весь список наследников из явного или выведенного `permits` и проверяет покрытие применимых вариантов. Статический тип селектора с аргументами типа может исключить часть подтипов.
- **Enum:** все константы перечислены явно.

**Когда покрытие приходится замыкать вручную.** Для открытого типа вроде `Object` несколько веток по конкретным подтипам оставляют непокрытые значения. Остаток можно покрыть веткой `default` или шаблоном `case Object o`. Можно выбрать один из этих способов. Совместное объявление `case Object o` для селектора `Object` и отдельного `default` запрещено как две метки, покрывающие весь остаток. Для `null` требуется `case null`.

**Раздельная компиляция.** Полноту проверяют относительно объявления enum или sealed-типа на момент сборки. После обновления модели старый switch expression может получить новое значение, для которого нет подходящей ветки. На JDK 21 такой вызов бросит `MatchException`. При пересборке с расширенной моделью компилятор обнаружит неполноту в исходнике. Если исходный обработчик из пункта 1 уже содержал бы `default -> "other"`, его старый бинарник вернул бы `"other"` на `GREEN`, а пересборка прошла бы без новой ветки.

```java
// Exhaustive для sealed type
sealed interface Result permits Success, Failure {}
record Success(String value) implements Result {}
record Failure(String error) implements Result {}

String handle(Result r) {
    return switch (r) {
        case Success s -> s.value();
        case Failure f -> "ERR: " + f.error();
        // компилятор ДОКАЗАЛ exhaustiveness
    };
}

// Для Object нужно закрыть остаток: default или тотальный шаблон
String handleAny(Object value) {
    return switch (value) {
        case Integer i -> "int";
        case String s -> "string";
        default -> "other";  // один из способов закрыть открытый тип Object
    };
}

// Для enum без default — exhaustive если все constants
enum Color { RED, GREEN, BLUE }

String colorName(Color c) {
    return switch (c) {
        case RED -> "Red";
        case GREEN -> "Green";
        case BLUE -> "Blue";
        // exhaustive — все варианты enum покрыты
    };
}
```

В карточке первый вариант полон на момент компиляции, во втором нужен способ закрыть остаток. Для третьего старый switch, собранный под Java 21, бросает `MatchException` на `GREEN`. После пересборки с новым enum нужно обработать и `GREEN` либо закрыть остаток. [JLS 21, §14.11.1.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1), [§15.28.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.2)

## Q11. Как pattern matching работает с generic types и type erasure?

```text
Java 21 без preview. Рассматривайте условия A, B и C независимо.

record Box<T>(T value) {}
Box<String> box = new Box<>("hello");
Object obj = box;

A: box instanceof Box<String>(String value)
B: obj instanceof Box<String>(String value)
C: obj instanceof Box<?>(Object value)

Какие проверки допустимы и что именно можно выяснить о значении в рантайме?
```

Из-за стирания типов объект `Box` не несёт проверяемой в рантайме метки `Box<String>` или `Box<Integer>`. Компилятор отдельно проверяет допустимость самого record pattern по статическому типу селектора и применимость вложенного шаблона к типу компонента.

- **A компилируется.** Селектор уже имеет тип `Box<String>`, поэтому `String value` применим к компоненту типа `String`. Можно написать `Box(var value)` и дать компилятору вывести аргумент типа и тип компонента.
- **B не компилируется.** Для селектора `Object` проверка на `Box<String>` потребовала бы unchecked-приведения, даже если фактическое значение получено из переменной `box`.
- **C компилируется.** `Box<?>` допускает любой аргумент типа, а компонент в этом фрагменте связывается как `Object`. Вложенный шаблон `String value` допустим и проверяет фактическое значение компонента. Например, `new Box<Object>("hi")` совпадёт с таким вложенным шаблоном и сохранит исходный параметр `Object` на уровне исходного кода.

Формальное условие применимости основано на проверяемом приведении типов. Оно шире, чем совпадение объявленных типов селектора и шаблона. [JLS 21, §14.30.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.30.3), [JEP 440](https://openjdk.org/jeps/440)

```java
// Деконструкция generic record
record Box<T>(T value) {}

Object obj = new Box<String>("hello");

// Проверяемый wildcard
if (obj instanceof Box<?>(Object value)) {
    System.out.println(value);  // Object
}

// Статический тип селектора уже Box<String>
Box<String> box = new Box<>("hello");
if (box instanceof Box<String>(String value)) {
    System.out.println(value.toUpperCase());  // String methods
}
// if (obj instanceof Box<String>(String value))  // ОШИБКА КОМПИЛЯЦИИ:
// Object cannot be safely cast to Box<String> — это потребовало бы unchecked-приведения

// В switch
String describe(Box<?> box) {
    return switch (box) {
        case Box(Integer i) -> "Integer value: " + i;
        case Box(String s) -> "String value: " + s;
        case Box(Object value) -> "Other value: " + value;
    };
}
```

Здесь `describe(new Box<Object>("hi"))` возвращает `"String value: hi"`, а `describe(new Box<String>(null))` возвращает `"Other value: null"`. В последней ветке `Object value` подходит для любого значения компонента `Box<?>`, в том числе `null`. Сам `null` в роли селектора потребовал бы отдельной метки.

## Q12. Какие практические применения pattern matching в production-коде?

```text
Java 21 без preview. Один сервис владеет всеми вариантами двух моделей.
1. JSON-дерево содержит строки, числа, логические значения, null, массивы и объекты. Массивы и объекты
   хранят дочерние значения. Нужно обойти всё дерево.
2. События заказа бывают OrderCreated, OrderCancelled и PaymentReceived. Для каждого
   нужно вызвать отдельный обработчик. Добавление варианта должно выявлять пропуски
   при пересборке обработчиков. Как организовать модель и обход в обоих случаях?
```

Когда сервис владеет закрытым набором вариантов, sealed-интерфейс задаёт модель, а switch с record patterns разбирает каждый вариант. В дереве JSON операция рекурсивно обходит дочерние значения. В обработчике событий такой switch передаёт поля обработчикам. Добавление нового варианта обнаруживает пропущенные ветки при пересборке, если они не покрыты общим шаблоном или `default`.

```java
// Обход уже построенного дерева. Коллекции дочерних узлов заданы моделью.
sealed interface JsonValue {}
record JsonNull() implements JsonValue {}
record JsonBoolean(boolean value) implements JsonValue {}
record JsonNumber(double value) implements JsonValue {}
record JsonString(String value) implements JsonValue {}
record JsonArray(java.util.List<JsonValue> items) implements JsonValue {}
record JsonObject(java.util.Map<String, JsonValue> fields) implements JsonValue {}

static long countNodes(JsonValue json) {
    return switch (json) {
        case JsonNull n -> 1;
        case JsonBoolean(boolean v) -> 1;
        case JsonNumber(double v) -> 1;
        case JsonString(String s) -> 1;
        case JsonArray(var items) ->
            1 + items.stream().mapToLong(v -> countNodes(v)).sum();
        case JsonObject(var fields) ->
            1 + fields.values().stream().mapToLong(v -> countNodes(v)).sum();
    };
}
```

Для массива с двумя примитивными значениями получается три узла: один массив и два значения. Обход предполагает конечное дерево без Java `null` в дочерних узлах. JSON-значение `null` представлено объектом `JsonNull`. Для рендера можно использовать тот же обход и передавать строки и ключи JSON-библиотеке, которая экранирует кавычки, обратную косую черту и управляющие символы.

```java
sealed interface DomainEvent {}
record OrderCreated(String orderId, String customerId) implements DomainEvent {}
record OrderCancelled(String orderId, String reason) implements DomainEvent {}
record PaymentReceived(String orderId, java.math.BigDecimal amount) implements DomainEvent {}

// Методы обработчиков определены в сервисе.
void handle(DomainEvent event) {
    switch (event) {
        case OrderCreated(var id, var customer) -> sendConfirmationEmail(customer, id);
        case OrderCancelled(var id, var reason) -> logCancellation(id, reason);
        case PaymentReceived(var id, var amount) -> applyPayment(id, amount);
    }
}
```

Внешнее событие сначала декодируют и проверяют. Неизвестный тип на входе обрабатывает эта граница, а внутренний `switch` работает с уже построенной моделью. В примере `applyPayment` получает фактическую сумму события, по которой доменная логика рассчитывает состояние заказа.

## Q13. В чём отличие Pattern Matching в Java от Scala/Kotlin?

```text
Сравните Java 21 без preview, Scala 3 и Kotlin 2.2.
Задача A: в одной ветке разобрать Point с целыми компонентами x и y и проверить x > 0.
Задача B: сопоставить список, у которого есть хотя бы два элемента, с шаблоном,
связывающим первые два элемента и допускающим произвольный хвост.
Какие конструкции подходят в каждом языке?
```

В Java 21 шаблон `case Point(int x, int y) when x > 0` связывает компоненты record и проверяет условие в той же ветке. Scala 3 умеет сопоставлять case classes и последовательности. Для case class `Point` можно написать `case Point(x, y) if x > 0 => ...`, для списка с хвостом `case List(a, b, rest*) => ...`.

В Kotlin 2.2 у `when` с селектором есть guard `is Point if p.x > 0`. В такой ветке тип `p` уточняется через smart cast. Компоненты data class можно связать отдельно через `val (x, y) = p`. Декларация `val (a, b) = xs` для списка берёт компоненты после отдельной проверки размера. Она не проверяет совпадение с шаблоном последовательности и не связывает хвост. В Java 21 для такого списка тоже нужны отдельная проверка длины и чтение элементов.

| Критерий | Java 21 без preview | Scala 3 | Kotlin 2.2 |
|----------|---------------------|---------|------------|
| Основная конструкция | `instanceof`, `switch` | `match` | `when` |
| Декомпозиция в метке | Record pattern | Case class pattern или extractor | Smart cast, затем отдельный destructuring |
| Guard | `case Point(int x, int y) when x > 0` | `case Point(x, y) if x > 0` | `is Point if p.x > 0` при `when (p)` |
| Полнота по закрытой иерархии | `switch` по sealed-типу | `match` по sealed-типу | `when` по sealed-типу |
| Шаблон последовательности | Нет | `case List(a, b, rest*)` | Нет |

[Scala 3, match expressions](https://docs.scala-lang.org/scala3/book/control-structures.html#match-expressions), [Scala 3, vararg patterns](https://docs.scala-lang.org/scala3/reference/changed-features/vararg-splices.html), [Kotlin 2.2, guards в when](https://kotlinlang.org/docs/whatsnew22.html#guard-conditions-in-when-with-a-subject), [декомпозиция в Kotlin](https://kotlinlang.org/docs/destructuring-declarations.html).

## Q14. Как pattern matching взаимодействует с unboxing в Java 21 без preview?

```text
Java 21 без preview. Рассматривайте условия A, B и C независимо.

record Box(int value) {}
record BoxI(Integer value) {}
Object o = Integer.valueOf(42);
Box b = new Box(42);
BoxI bi = new BoxI(null);

A: o instanceof Integer i, затем в ветке вычисляется i + 1
B: b instanceof Box(int v), затем в ветке вычисляется v + 1
C: bi instanceof BoxI(int v), затем в ветке вычисляется v + 1

Что компилируется и где происходит распаковка? Что меняет BoxI(Integer v) в C?
```

Сам шаблон в Java 21 ничего не распаковывает. Тип, написанный в шаблоне, обязан быть **применим к объявленному типу компонента**: для примитивного шаблона нужен тот же примитивный тип. Для ссылочного требуется проверяемое приведение. Распаковка в показанном коде происходит при использовании связанной переменной в арифметике.

Ключевые случаи:

- **`instanceof Integer i`** → `i` имеет тип `Integer`; распаковка происходит уже в арифметике (`i + 1`) — это обычный auto-unboxing.
- **Деконструкция `Box(int v)`**, где компонент объявлен как `int`, — `v` сразу примитив, потому что компонент и есть примитив; распаковывать нечего.
- **Примитивный шаблон к обёртке не применить:** у `record BoxI(Integer value)` шаблон `BoxI(int v)` даёт `pattern of type int is not applicable at Integer`. Дженерики тут ни при чём — ошибка та же и без параметров типа, а примитивный компонент внутри параметризованной записи (`Pair<Integer>(Integer v, int n)`) связывается нормально.
- **За пределами компонентов record:** `o instanceof int i` недопустим на Java 21. Расширение для примитивов в `instanceof`, `switch` и шаблонах появилось как preview в Java 23. [JEP 455](https://openjdk.org/jeps/455)

```java
// Ссылочная переменная шаблона участвует в арифметике
Object obj = Integer.valueOf(42);
if (obj instanceof Integer i) {
    int j = i + 1;  // auto-unboxing
}

// Примитивный компонент связывается без распаковки
record Box(int value) {}  // int primitive
Box b = new Box(42);
if (b instanceof Box(int v)) {  // v — int, не Integer
    int doubled = v * 2;
}

// Граница — объявленный тип компонента, а не дженерик
record BoxI(Integer value) {}
BoxI bi = new BoxI(42);
// if (bi instanceof BoxI(int v))          // ОШИБКА: pattern of type int is not applicable at Integer
if (bi instanceof BoxI(Integer v)) { int j = v + 1; }   // распаковка происходит в v + 1

record Pair<T>(T value, int n) {}
Pair<Integer> p = new Pair<>(5, 10);
if (p instanceof Pair<Integer>(Integer v, int n)) {
    System.out.println(v + n);
}
// Из Object проверка на Pair<Integer> потребовала бы unchecked-приведения.
```

В карточке A даёт `43` с распаковкой `i` в сложении, B даёт `43` с примитивной `v`, C отклоняет компилятор. Замена на `BoxI(Integer v)` позволяет сопоставить record и связать `v = null`. Следующее `v + 1` бросает `NullPointerException` при unboxing. [JLS 21, §14.30.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.30.3), [§5.1.8](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.8)

## Q15. Когда стоит / не стоит использовать pattern matching?

```text
Java 21 без preview. Сравните два независимых сценария.
1. Перечень типов узлов AST контролирует одна команда. Внешние операции печати,
   обхода и анализа добавляются чаще, чем новые виды узлов.
2. Подключаемые обработчики платежа поставляют разные команды. Каждый обработчик
   знает, как выполнить pay, а вызывающий код не должен меняться при регистрации
   нового обработчика. Где подходит switch по типам, а где виртуальный метод?
```

Смотри, что чаще меняется и кто владеет расширением. Для закрытого AST с новыми внешними операциями удобен `switch` по структуре узлов. В системе плагинов увеличение числа реализаций без правки диспетчера поддерживает виртуальный метод `pay` в общем интерфейсе.

**Стоит использовать:**

- Работа с sealed-иерархией, где важна exhaustiveness (компилятор ловит забытые подтипы).
- Обработка иерархии с разной структурой данных (ADT).
- Замена длинных цепочек `if (x instanceof Y)` — короче и безопаснее.
- Интенсивная работа с records (деконструкция).
- Visitor-подобные задачи (см. Q8).

**Не стоит использовать:**

- **Тяжёлая бизнес-логика прямо в ветках** — если в `case` много кода, выноси в отдельные методы, в switch оставляй только dispatch.
- **OOP-иерархии с полиморфным поведением** — когда логику естественно держать в самих типах через виртуальные методы; switch по типам тогда нарушает OCP (новый подтип требует править все switch):

```java
// Вариант с внешней операцией для закрытой модели
sealed interface Shape permits Circle, Square {}
record Circle(double radius) implements Shape {}
record Square(double side) implements Shape {}

double area(Shape shape) {
    return switch (shape) {
        case Circle c -> Math.PI * c.radius() * c.radius();
        case Square s -> s.side() * s.side();
    };
}

// Отдельный вариант с открытым интерфейсом для реализаций оплаты
record Payment(String orderId, long amountInCents) {}
interface PaymentHandler {
    void pay(Payment payment);
}

static void dispatch(Payment payment, PaymentHandler handler) {
    handler.pay(payment);
}
```

- **Много вложенных guards** — switch становится трудночитаемым; выноси условия в именованные методы-предикаты.

Если состав моделей и операций меняется, можно совместить подходы. Например, виртуальный метод плагина принимает закрытую модель команды и внутри использует `switch` для разбора её полей.

## See also

- [Java 17-21](java-17-21-interview.md) — все новшества Java 17-21
- [Java Records](java-records-interview.md) — records + pattern matching (record patterns)
- [Java OOP](java-oop-interview.md) — sealed classes, иерархии типов
- [Java Types](java-types-interview.md) — типы и приведение, instanceof
- [Java Conditional](java-conditional-statements-interview.md) — if/switch, evolution через pattern matching
- [Java Generics](java-generics-interview.md) — generic patterns
- [Java Exceptions](java-exceptions-interview.md) — sealed exceptions
- [Kotlin](../kotlin/kotlin-interview.md) — сравнение с Kotlin when expression и sealed classes
- [Scala](../scala/scala-interview.md) — оригинальный pattern matching, откуда позаимствовано
- [Java Core](java-core-interview.md) — базовые концепции
- [Java 22–25](java-22-25-interview.md) — что нового после LTS 21: FFM, gatherers, scoped values, generational ZGC, PQC.
