---
title: "Вопросы на собеседовании: Структура и инициализация классов Java"
description: "Конструкторы, static и instance init blocks, порядок инициализации, nested / inner / local / anonymous классы, final, static, наследование и вызов super()."
tags:
  - interview
  - programming-languages
  - java-initialization-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Class Initialization"
  - "Java initialization interview"
  - "Java конструкторы вопросы"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Структура и инициализация классов Java

Подробный разбор устройства классов и порядка инициализации в `Java`: конструкторы, `static` и instance-блоки, nested / inner / local / anonymous классы, `final`, `static`, правила наследования и вызов `super()`. Темы критичны для middle/senior собеседования: кандидата почти всегда спрашивают «что напечатается?» с вложенными классами и блоками.

## Полезные ссылки

### Официальная документация

- [Java Language Specification §12.4 — Class Initialization](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.4) — формальные правила инициализации
- [JLS §8.6 — Instance Initializers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.6)
- [JLS §8.7 — Static Initializers](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.7)
- [Oracle Tutorial — Nested Classes](https://docs.oracle.com/javase/tutorial/java/javaOO/nested.html)
- [Oracle Tutorial — Initializing Fields](https://docs.oracle.com/javase/tutorial/java/javaOO/initial.html)

- [JLS 21 §8.8.7. Тело конструктора до flexible constructor bodies](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7)
- [JLS 25 §8.8.7.1. Вызовы конструкторов и ранний контекст](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.8.7.1)
- [JEP 513. Flexible Constructor Bodies](https://openjdk.org/jeps/513) и [руководство JDK 25](https://docs.oracle.com/en/java/javase/25/language/flexible-constructor-bodies.html)
- [JLS 25 §12.3–12.5. Связывание, инициализация и создание экземпляра](https://docs.oracle.com/javase/specs/jls/se25/html/jls-12.html#jls-12.3)
- [JVMS 25 §5.3–5.5. Загрузчики, связывание и инициализация](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-5.html#jvms-5.3)
- [JLS 25 §13.4.9. Изменение констант и совместимость](https://docs.oracle.com/javase/specs/jls/se25/html/jls-13.html#jls-13.4.9)
- [JLS 16 §8.1.3. Inner-классы и enclosing instance](https://docs.oracle.com/javase/specs/jls/se16/html/jls-8.html#jls-8.1.3)
- [JLS 25 §8.9 и §8.10. Enum и record](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.9)

- [JEP 395. Records в Java 16](https://openjdk.org/jeps/395)
- [JEP 409. Sealed Classes в Java 17](https://openjdk.org/jeps/409)

### Baeldung

- [Java Structure and Initialization Interview Questions](https://www.baeldung.com/java-classes-initialization-questions)
- [A Guide to Java Initialization](https://www.baeldung.com/java-initialization)
- [Static vs. Instance Initializer Block in Java](https://www.baeldung.com/java-static-instance-initializer-blocks)
- [`<init>` and `<clinit>` Methods in the JVM](https://www.baeldung.com/jvm-init-clinit-methods)
- [Nested Classes in Java](https://www.baeldung.com/java-nested-classes)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Конструкторы**
- [Q1. Что такое конструктор и чем он отличается от обычного метода?](#q1)
- [Q2. Что такое конструктор по умолчанию (default constructor) и когда он создаётся компилятором?](#q2)
- [Q3. Что такое конструктор копирования (copy constructor) в Java?](#q3)
- [Q4. Для чего нужны `this()` и `super()` в конструкторе и какие к ним правила?](#q4)
- [Q5. Можно ли сделать конструктор `private`, `final`, `abstract` или `static`?](#q5)
- [Q6. Что такое конструктор `record` и какие виды конструкторов у записи бывают?](#q6)

**Блоки инициализации**
- [Q7. Что такое `static`-блок инициализации и когда он выполняется?](#q7)
- [Q8. Что такое instance-блок инициализации и когда он выполняется?](#q8)
- [Q9. Когда стоит использовать init-блоки вместо конструктора?](#q9)
- [Q10. Может ли `static`-блок бросать checked-исключение и что происходит при ошибке в нём?](#q10)

**Порядок инициализации**
- [Q11. Какой порядок инициализации класса и создания экземпляра в JVM (без наследования)?](#q11)
- [Q12. Какой порядок инициализации при наследовании (`new Child()`)?](#q12)
- [Q13. Что такое методы `<clinit>` и `<init>` в байт-коде?](#q13)
- [Q14. Когда именно класс загружается и когда инициализируется (запускается `<clinit>`)?](#q14)
- [Q15. Что напечатает классический пример с наследованием, static- и instance-блоками при двух `new B()`?](#q15)

**Final, Static, Immutable**
- [Q16. Какие отличия между `static`- и instance-полями?](#q16)
- [Q17. Что такое `final`-поле и какими способами оно инициализируется?](#q17)
- [Q18. В чём разница между `static final` и просто `final`?](#q18)
- [Q19. Что такое constant folding и как он связан с `static final`?](#q19)

**Nested / Inner / Local / Anonymous классы**
- [Q20. Какие виды вложенных классов есть в Java?](#q20)
- [Q21. В чём разница между `static nested`-классом и inner-классом?](#q21)
- [Q22. Что такое local-класс и где его используют?](#q22)
- [Q23. Что такое анонимный класс и чем он отличается от лямбды?](#q23)
- [Q24. Почему анонимный / local класс видит только `effectively final` переменные?](#q24)
- [Q25. Как inner-класс ссылается на outer-экземпляр?](#q25)

**Записи (records) и sealed**
- [Q26. Как инициализируется `record` и что такое compact constructor?](#q26)
- [Q27. Как устроена инициализация `enum`?](#q27)

<a id="q1"></a>

## Q1. Что такое конструктор и чем он отличается от обычного метода?

```java
class User {
    User() { System.out.println("create"); }
    void User() { System.out.println("call"); }

    public static void main(String[] args) {
        User u = new User();
        u.User();
    }
}
```

Два объявления имеют имя `User`. В `main` показаны оба места вызова.

**Конструктор** – особое объявление в теле класса. JVM выполняет код конструктора при создании объекта, чтобы перевести только что выделенную «сырую» память в валидное состояние: проинициализировать поля и установить инварианты. Для конструктора используются отдельные правила объявления и вызова.

Ключевые отличия от обычного метода:

| Свойство | Конструктор | Метод |
|---|---|---|
| Имя | простое имя класса | допустимый идентификатор, включая имя класса |
| Тип возврата | отсутствует (даже `void` нельзя писать) | обязателен |
| Вызов | создание через `new`, делегирование `this(...)` или `super(...)`, рефлексия и другие механизмы создания | вызов метода, например `obj.method()` или `ClassName.method()` |
| Наследование | не наследуется | зависит от объявления и правил доступа |
| Модификатор | модификатор доступа либо пакетный доступ | модификаторы метода по JLS §8.4.3 |

```java
public class User {
    private final String name;

    public User(String name) {   // конструктор
        this.name = name;
    }

    public String getName() {    // метод
        return name;
    }
}
```

В примере `new User()` печатает `create`, а `u.User()` печатает `call`. Объявление с `void` задаёт обычный метод.

<a id="q2"></a>

## Q2. Что такое конструктор по умолчанию (default constructor) и когда он создаётся компилятором?

```java
// Проверяем два вызова и объявление Child по отдельности на Java 21.
class Plain {}
class Param { Param(int n) {} }
class Child extends Param {}
class Main {
    void plain() { new Plain(); }
    void param() { new Param(); }
}
// При проверке вызовов в Main исключите объявление Child.
// Объявление Child проверяется отдельно, вместе с Param.
```

**Конструктор по умолчанию (default constructor)** компилятор неявно объявляет, когда у обычного класса нет ни одного явно объявленного конструктора. Любое явное объявление, включая `Foo() {}`, отключает добавление default-конструктора. Явный `Foo()` является no-args-конструктором.

```java
class Foo {}                // неявный Foo() с вызовом super()

class Bar {
    public Bar(int x) {}    // единственный объявленный конструктор
}

class Test { void run() { new Bar(); } } // ошибка компиляции
```

Default-конструктор получает тот же доступ, что и класс. У `Object` его тело пустое. В остальных обычных классах он вызывает конструктор непосредственного суперкласса без аргументов. Для нестатического класса-члена, не объявленного `private`, JLS задаёт неявный первый формальный параметр для непосредственно объемлющего экземпляра. У записей и перечислений свои правила. [JLS 21 §8.8.1 и §8.8.9](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8).

В вводной три проверки независимы:

1. `new Plain()` компилируется. У `Plain` появляется default-конструктор с пакетным доступом.
2. `new Param()` отклоняется. Единственный конструктор `Param(int)` требует один аргумент.
3. Объявление `Child` вместе с `Param` отклоняется даже без `new Child()`. Неявный вызов родителя из default-конструктора `Child` не может выбрать `Param(int)` для пустого списка аргументов.

Пустой список аргументов может подходить конструктору с параметром varargs. В отдельном примере вызов из `C()` выбирает `P(int... args)`. Компилятор передаёт пустой массив `int[]`. [JLS 21 §8.8.7.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.7.1), [§15.12.2.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2.4) и [§15.12.4.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.2).

```java
class P { P(int... args) {} }
class C extends P {}
```

В [JLS 21 §8.8.9](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.9) для default-конструктора указан доступный конструктор родителя, который можно вызвать без аргументов и у которого отсутствует клауза `throws`. В проверенном `javac` 21.0.10 этот пример компилируется и после добавления `throws RuntimeException` к `P(int...)`. После замены на `throws java.io.IOException` компиляция завершается ошибкой в default-конструкторе: он не объявляет проверяемое исключение. Для этого варианта можно явно объявить `C() throws java.io.IOException { super(); }`. [JLS 21 §11.2.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html#jls-11.2.3).

Потребность в no-args зависит от механизма создания объекта и его контракта. Например, у Java Object Serialization правила для `Serializable` и `Externalizable` различаются.

<a id="q3"></a>

## Q3. Что такое конструктор копирования (copy constructor) в Java?

```java
class Point {
    final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }
    Point(Point source) { this(source.x, source.y); }
    public static void main(String[] args) {
        Point p = new Point(3, 4);
        Point q = new Point(p);
        System.out.println(q.x + "," + q.y + "," + (q == p));
    }
}
```

В `main` создаются две точки. Сравните координаты и идентичность ссылок.

**Конструктор копирования** — это обычный конструктор, который принимает объект того же класса и создаёт его копию. В отличие от `C++`, в `Java` нет языковой поддержки copy-constructor — это просто соглашение, которое пишут руками:

```java
public class Point {
    private final int x, y;

    public Point(int x, int y) { this.x = x; this.y = y; }

    public Point(Point other) {          // конструктор копирования
        this(other.x, other.y);
    }
}
```

В примере вывод `3,4,false`. Для ссылочных полей глубину копирования задаёт реализация конструктора. Это явная альтернатива `clone()`. У `clone()` много подводных камней (нужен `Cloneable`, защищённый метод, нет вызова конструктора, поверхностная копия по умолчанию), а конструктор копирования прозрачен – глядя на тело, сразу видно, что и как копируется, и можно сделать глубокую копию там, где нужно.

<a id="q4"></a>

## Q4. Для чего нужны `this()` и `super()` в конструкторе и какие к ним правила?

```java
// Тот же файл на Java 21 и Java 25, в обоих случаях без preview.
class Parent {
    Parent(int n) { System.out.println("parent " + n); }
}
class Child extends Parent {
    Child() { this(2); System.out.println("no-args"); }
    Child(int n) {
        int doubled = n * 2;
        super(doubled);
        System.out.println("child");
    }
    public static void main(String[] args) { new Child(); }
}
```

Оба — это явные вызовы других конструкторов, которые делегируют часть инициализации:

- `this(args)` — вызывает **другой конструктор того же класса** (constructor chaining), чтобы не дублировать логику между перегрузками.
- `super(args)` — вызывает конструктор **родительского класса**, чтобы сначала проинициализировать унаследованную часть объекта.

Правила, которые любят спрашивать:

- В Java 21 явный вызов должен быть первым оператором тела. В Java 22, 23 и 24 гибкие тела конструкторов были preview ([JEP 447](https://openjdk.org/jeps/447), [JEP 482](https://openjdk.org/jeps/482), [JEP 492](https://openjdk.org/jeps/492)). Первое preview разрешило вычисления перед явным вызовом, а запись собственных полей добавили во втором. В Java 25 это штатная возможность без `--enable-preview`. В примере Java 21 отклоняет листинг, а Java 25 печатает `parent 4`, `child`, `no-args`.
- В теле допускается один явный вызов верхнего уровня. Поэтому `this(...)` и `super(...)` относятся к разным звеньям цепочки, а циклическое делегирование через `this(...)` запрещено.
- Если явного вызова нет, обычный класс кроме `Object` начинает с неявного `super()`. Остальные операторы в таком теле относятся к эпилогу, даже в Java 25.

```java
class Shape { Shape(String name) {} }

class Rectangle extends Shape {
    final int w, h;
    public Rectangle(int w, int h) {
        super("rectangle");     // вызов Shape(String)
        this.w = w; this.h = h;
    }

    public Rectangle() {
        this(10, 10);           // делегируем своему же конструктору
    }
}
```

В Java 25 пролог может проверять параметры, вычислять локальные значения и простым присваиванием записывать поле, объявленное в текущем классе без инициализатора. Чтение полей строящегося объекта, вызов его экземплярного метода и передача его `this` наружу запрещены в раннем контексте. Инициализаторы полей и instance-блоки выполняются после успешного вызова конструктора родителя, а пролог уже отработал.

<a id="q5"></a>

## Q5. Можно ли сделать конструктор `private`, `final`, `abstract` или `static`?

```java
class Holder {
    private Holder() {}
    static Holder create() { return new Holder(); }
}
// Рассмотрите отдельно замену private на final, abstract, static или
// synchronized. Сигнатура Holder() и пустое тело остаются прежними.
```

Из модификаторов доступа разрешены все, а вот специальные модификаторы методов к конструктору в основном неприменимы — потому что у конструктора другая семантика. Кратко по каждому:

| Модификатор | Можно? | Смысл |
|---|---|---|
| `private` | ✅ | Singleton, фабрики, утилитные классы |
| `public` / `protected` / package-private | ✅ | обычное использование |
| `final` | ❌ | конструктор и так не наследуется |
| `abstract` | ❌ | у конструктора нет тела без реализации, теряет смысл |
| `static` | ❌ | конструктор работает на экземпляре |
| `synchronized` | ❌ | этот модификатор не разрешён для конструктора |

```java
public class Holder {
    private Holder() {}                   // singleton
    public static final Holder INSTANCE = new Holder();
}
```

<a id="q6"></a>

## Q6. Что такое конструктор `record` и какие виды конструкторов у записи бывают?

```java
// Java 21 без preview. Point и Size объявлены в одном пакете.
record Point(int x, int y) {}
record Size(int n) {
    Size { n = Math.max(0, n); }
    Size() { this(-3); }
}
class Main {
    public static void main(String[] args) {
        System.out.println(new Point(3, 4));
        System.out.println(new Size().n());
    }
}
```

У `record` конструктор устроен особым образом: компилятор автоматически создаёт **canonical constructor** — конструктор, чьи параметры один-в-один совпадают с компонентами записи, и который присваивает все поля:

```java
public record Point(int x, int y) {
    // компилятор генерирует: public Point(int x, int y) { this.x = x; this.y = y; }
}
```

Записи стали штатными в Java 16. У каждой записи один canonical-конструктор. Он может быть неявным, обычным явным или компактным явным. В примере вывод `Point[x=3, y=4]` и затем `0`.

- **Обычный canonical** повторяет имена, типы и порядок компонентов. Явное объявление присваивает их поля и должно быть доступно как минимум настолько же, насколько доступна запись.
- **Compact** — пишется без списка параметров; нужен для валидации и нормализации входных данных. Присваивания полей компилятор дописывает сам **после** тела блока:
  ```java
  public record Age(int value) {
      public Age {
          if (value < 0) throw new IllegalArgumentException();
          // this.value = value — добавит компилятор
      }
  }
  ```
- **Дополнительный конструктор** (с другими параметрами) – допустим, но должен делегировать в другой конструктор записи через `this(...)`; цепочка в итоге достигает canonical-конструктора. С Java 25 перед `this(...)` допустим ограниченный пролог.

Подробнее в [java-17-21-interview](java-17-21-interview.md) и [java-oop-interview](java-oop-interview.md).

<a id="q7"></a>

## Q7. Что такое `static`-блок инициализации и когда он выполняется?

```java
// Java 21. Запуск Main в новой JVM. Config ещё не инициализирован.
class Config {
    static final int PORT = 8080;
    static int mode = log("field");
    static { log("block"); }
    static int log(String label) { System.out.println(label); return 7; }
}
class Main {
    public static void main(String[] args) {
        System.out.println(Config.PORT);
        System.out.println(Config.mode);
        System.out.println(Config.mode);
    }
}
```

**`static`-блок инициализации** — это блок `static { ... }` на уровне класса. JVM выполняет его один раз при инициализации этого класса, в текстовом порядке с инициализаторами `static`-полей. Чтение compile-time константы класса само по себе инициализацию не запускает.

```java
import java.util.HashMap;
import java.util.Map;

public class Config {
    static final Map<String, String> DEFAULTS;

    static {
        DEFAULTS = new HashMap<>();
        DEFAULTS.put("region", "ru");
        DEFAULTS.put("tz", "UTC");
    }
}
```

Свойства:

- В классе может быть несколько `static`-блоков; они и `static`-инициализаторы полей выполняются в порядке объявления, сверху вниз.
- Инициализация стартового класса предшествует его `main`. Другой уже загруженный класс может оставаться неинициализированным до активного использования. В сценарии `Config` вывод такой: `8080`, `field`, `block`, `7`, `7`.
- Удобен там, где присваивания мало: нужны try/catch, цикл, вычисление, reflection.

**Сценарий применения:** инициализация `static`-поля, которое нельзя задать одним выражением – например, поэтапное заполнение `Map` с последующим созданием неизменяемой копии или загрузка конфигурации с обработкой ошибок.

<a id="q8"></a>

## Q8. Что такое instance-блок инициализации и когда он выполняется?

```java
// Java 21. Обе перегрузки создают объекты в одном запуске.
class Cache {
    int capacity = 8;
    { System.out.println("block " + capacity); }
    Cache() { this(16); System.out.println("no-args"); }
    Cache(int n) { capacity = n; System.out.println("int " + capacity); }
    public static void main(String[] args) { new Cache(); new Cache(32); }
}
```

**Instance-блок инициализации** – это блок `{ ... }` без `static` на уровне класса. В отличие от `static`-блока, он выполняется один раз на объект при успешном прохождении цепочки конструкторов, после `super(...)` и перед эпилогом конструктора своего класса.

Для каждого нового объекта сначала завершается конструктор родителя. Затем instance-инициализаторы своего класса присваивают поля, и только после них выполняется тело его конструктора. Позднейшая запись поля в эпилоге заменяет значение, которое видел блок. В Java 25 ограниченный пролог может выполниться до `super(...)`.

```java
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cache {
    private final Map<String, Object> data;

    {
        data = new ConcurrentHashMap<>();
        System.out.println("instance block");
    }

    public Cache() {
        System.out.println("constructor");
    }
}
```

Механика: инициализаторы выполняются в исходном порядке в звене, которое вызывает `super(...)`. В звене с `this(...)` они повторно не выполняются. В примере вывод `block 8`, `int 16`, `no-args`, `block 8`, `int 32`. В обычном коде применяется редко – логику проще держать в конструкторе. Главный реальный сценарий – анонимные классы, у которых конструктор объявить нельзя:

```java
Map<String, Integer> m = new HashMap<>() {{
    put("a", 1);   // double brace initialization — instance-блок анонимного класса
    put("b", 2);
}};
```

**Подводный камень:** double-brace initialization создаёт анонимный подкласс, который усложняет чтение кода. Если он сохраняет ссылку на enclosing instance, долгоживущий объект может удерживать внешний объект в памяти. Для простой неизменяемой таблицы обычно достаточно `Map.of(...)`.

<a id="q9"></a>

## Q9. Когда стоит использовать init-блоки вместо конструктора?

```java
// Java 21. RULES строится циклом один раз на определение класса.
// register() вызывается один раз на объект до кода выбранной перегрузки.
// Обе перегрузки остаются самостоятельными, без взаимных вызовов.
// По условию цикла и register() не переносим во вспомогательные фабрики.
class Policy {
    static final java.util.Map<Integer, String> RULES;
    final int limit;
    void register() { System.out.println("register"); }
    Policy(int n) { limit = n; }
    Policy(String s) { limit = Integer.parseInt(s); }
}
// Где разместить цикл и вызов register(), чтобы выполнить эти условия?
```

Короткий ответ: почти никогда — init-блок оправдан только в узких случаях, когда у обычного присваивания или конструктора есть конкретное ограничение. Ориентир по ситуациям:

| Ситуация | Решение |
|---|---|
| Сложная инициализация `static` поля (loop, try/catch) | `static`-блок |
| Однажды-вычисляемая константа таблиц (`static final Map`) | `static`-блок |
| Одинаковый код в нескольких конструкторах | instance-блок или `this()` |
| Анонимный класс, которому нужен конструктор | instance-блок |
| Обычное присваивание поля | инициализатор поля `= ...` |

Выбор зависит от жизненного цикла состояния. Общую таблицу класса готовят при инициализации класса, а instance-блок выполняется для каждого объекта, включая первый. В таком блоке нет доступа к параметрам конструктора, поэтому настройку по аргументам делают в самом конструкторе. В примере `static`-блок присваивает `RULES`, instance-блок вызывает `register()`, а перегрузки присваивают `limit` из своих аргументов. Для простого присваивания поля блок не нужен.

Instance-блок подходит для общей последовательности до эпилога конструктора после вызова родителя. С делегированием через `this(...)` блок всё равно выполнится один раз на объект.

<a id="q10"></a>

## Q10. Может ли `static`-блок бросать checked-исключение и что происходит при ошибке в нём?

```java
// Java 21. Bad впервые используется в Main. Обе попытки в одной JVM.
class Bad {
    static { fail(); }
    static void fail() { throw new IllegalStateException("fixture"); }
}
class Main {
    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            try { new Bad(); }
            catch (LinkageError e) { System.out.println(e.getClass().getSimpleName()); }
        }
    }
}
```

**Checked-исключение нужно обработать внутри блока.** У `static`-блока нельзя объявить `throws`. Если инициализация завершается `Error`, JVM передаёт этот `Error` без обёртки; иное исключение оборачивает в `ExceptionInInitializerError`. Класс становится erroneous. Первая попытка в примере печатает `ExceptionInInitializerError`, вторая печатает `NoClassDefFoundError` для того же определения. Для первого исключения возможен особый случай: если JVM не сможет создать обёртку, она передаст `OutOfMemoryError`.

Поэтому типичный приём — поймать checked-исключение прямо в блоке и пробросить его уже завёрнутым в `ExceptionInInitializerError`:

```java
static {
    try {
        loadConfig();
    } catch (IOException e) {
        throw new ExceptionInInitializerError(e);
    }
}
```

**Вывод:** после сбоя данное определение класса не инициализируется повторно тем же загрузчиком. В `static`-блоках стоит избегать рискованной логики.

<a id="q11"></a>

## Q11. Какой порядок инициализации класса и создания экземпляра в JVM (без наследования)?

```java
// Java 21. Первый активный доступ к A происходит при new A() из Main.
class A {
    static { System.out.println(A.later + ":" + A.CONST); }
    static int later = log("static field");
    static final int CONST = 9;
    int value = log("instance field");
    { log("instance block"); }
    A() { log("constructor"); }
    static int log(String s) { System.out.println(s); return 7; }
}
class Main {
    public static void main(String[] args) { new A(); }
}
```

Инициализация делится на два независимых этапа: один раз готовится сам класс, и при каждом `new` — отдельный объект. Порядок такой:

**Подготовка и инициализация класса, без прикладного родителя:**

1. При подготовке, на этапе связывания, `static`-поля получают значения по умолчанию, например `0`, `null` и `false`.
2. Во время инициализации первыми устанавливаются значения статических constant variables.
3. Остальные `static`-инициализаторы полей и блоки выполняются **сверху вниз** в порядке объявления.
4. Класс помечен как initialized.

**Создание экземпляра:**

5. Instance-поля получают zero-значения.
6. Выполняется явный или неявный вызов конструктора родителя. У явного вызова на Java 25 может быть пролог, который уже отработал к этому моменту.
7. Instance-инициализаторы полей и блоки выполняются сверху вниз.
8. Выполняется эпилог конструктора. В примере первый вывод `0:9`: обычное поле ещё хранит значение подготовки, константное уже имеет значение 9. Затем печатаются `static field`, `instance field`, `instance block`, `constructor`.

```java
class A {
    static int s = init("static field");
    static { System.out.println("static block"); }
    int i = init("instance field");
    { System.out.println("instance block"); }
    A() { System.out.println("constructor"); }

    static int init(String name) { System.out.println(name); return 0; }
}

class Main { public static void main(String[] args) { new A(); } }
// static field
// static block
// instance field
// instance block
// constructor
```

<a id="q12"></a>

## Q12. Какой порядок инициализации при наследовании (`new Child()`)?

```java
// Java 21 без preview. Новый процесс, Parent и Child до main не инициализированы.
class Parent {
    static { System.out.println("P static"); }
    { System.out.println("P block"); }
    Parent() { read(); }
    void read() {}
}
class Child extends Parent {
    static { System.out.println("C static"); }
    String name = "child";
    { System.out.println("C block"); }
    Child() { System.out.println("C body"); }
    @Override void read() { System.out.println(name); }
}
class Main {
    public static void main(String[] args) { new Child(); }
}
```

```mermaid
flowchart LR
    Main[Main: new Child] --> Child[Child extends Parent]
    Child -->|extends| Parent[Parent]
    Parent -.-> Call[Parent constructor calls read]
```

В этом сценарии у `Child` нет пролога, а у классов нет супер-интерфейсов с default-методами. При каждом `new Child()` instance-части обоих классов выполняются снова, а static-инициализаторы не повторяются. Если `Child extends Parent`, порядок таков:

1. При необходимости инициализируется `Parent`: его `static`-поля и блоки.
2. Затем инициализируется `Child`: его `static`-поля и блоки.
3. Аллоцируется объект `Child`, все instance-поля обнуляются.
4. Вызывается `Parent` конструктор: `Parent` instance-поля + instance-блоки → тело конструктора.
5. Продолжается уже начатый конструктор `Child`: инициализаторы полей и instance-блоки, затем эпилог.

```mermaid
flowchart TD
    A[Parent static init] --> B[Child static init]
    B --> C[Allocate Child object]
    C --> D[Parent instance init + constructor]
    D --> E[Child instance init + constructor]
```

**Подводный камень:** если конструктор `Parent` вызывает переопределяемый метод, сработает версия из **Child** (виртуальная диспетчеризация работает с момента аллокации объекта). Но конструктор Child ещё не отработал – поле `name` ещё имеет значение по умолчанию. Первый пример печатает `P static`, `C static`, `P block`, `null`, `C block`, `C body`. Java 25 позволяет до `super(...)` записать собственное поле без инициализатора. Поэтому вывод `null` связан с данным листингом, а порядок вызова переопределённого метода сохраняется. Это классический ловушечный interview-вопрос.

```java
class Parent {
    Parent() { print(); }         // виртуальный вызов
    void print() { System.out.println("parent"); }
}
class Child extends Parent {
    String name = "child";
    void print() { System.out.println(name); }
}
class Main { public static void main(String[] args) { new Child(); } }
// null
```

**Вывод:** никогда не вызывай переопределяемые методы из конструктора.

<a id="q13"></a>

## Q13. Что такое методы `<clinit>` и `<init>` в байт-коде?

```java
// javac --release 21 Demo.java, затем javap -c -p Demo.
class Demo {
    static int shared = Integer.parseInt("2");
    int own = 4;
    Demo() { this(7); }
    Demo(int n) { own += n; }
}
class ConstantsOnly { static final int N = 5; }
```

Это два специальных метода, которые `javac` синтезирует в байт-коде — вы их не пишете руками, но именно они и реализуют весь порядок инициализации из Q11–Q12. Имена в угловых скобках выбраны намеренно невызываемыми из Java-кода:

- `<clinit>` (class initializer) — метод, в который компилятор помещает код `static`-инициализаторов и блоков, если такой код есть. Класс без него тоже инициализируется. JVM синхронизирует инициализацию класса: если два потока одновременно её запрашивают, один выполняет код, другой ждёт.
- `<init>` (instance initializer) – каждый конструктор компилируется в собственный `<init>`. В конструкторах, которые вызывают родительский конструктор, `javac` помещает свои instance-инициализаторы после `invokespecial` для родительского `<init>`. В перегрузке с `this(...)` они отдельно не дублируются.

Посмотреть можно через `javap -c -p ClassName`:

```text
static {};   // <clinit>
  Code: ...

public Foo(int);  // <init>
  Code:
    aload_0
    invokespecial Object.<init>
    ...
```

В примере `Demo` имеет два `<init>` и один `<clinit>`. У `ConstantsOnly` есть конструктор по умолчанию, а `N` представлено атрибутом `ConstantValue`, поэтому `javac` не генерирует для этого класса `<clinit>`.

<a id="q14"></a>

## Q14. Когда именно класс загружается и когда инициализируется (запускается `<clinit>`)?

```java
// Java 21. Обычные классы без default-методов и побочных активных
// обращений кроме тех, что показаны. Запускаем Main в новой JVM.
class Parent {
    static final int CONST = 5;
    static int value = 7;
    static { System.out.println("Parent"); }
}
class Child extends Parent {
    static { System.out.println("Child"); }
}
class Main {
    public static void main(String[] args) throws Exception {
        var loader = Main.class.getClassLoader();
        Class.forName("Child", false, loader);
        System.out.println(Child.class.getSimpleName());
        System.out.println(Child.CONST);
        System.out.println(Child.value);
        Class.forName("Child", true, loader);
    }
}
```

Порядок действий в `Main` фиксирован. `Parent` объявляет оба поля, а `Child` наследует их.

**Загрузка (load)** — получение представления класса из байт-кода или другого источника. Она может произойти раньше активного использования и сама по себе не запускает `static`-инициализацию.

**Связывание (link)** включает проверку и подготовку класса. Разрешение символических ссылок может выполняться лениво. При подготовке создаются статические поля со значениями по умолчанию.

**Инициализация (initialize)** — выполнение кода инициализации класса, если он есть. JVM откладывает её до **first active use**, когда состояние класса действительно понадобилось:

- Создание экземпляра (`new`).
- Обращение к `static` полю, **не являющемуся** `static final` константой compile-time.
- Вызов `static`-метода. Для унаследованных полей и методов инициализируется фактический объявляющий тип.
- Присваивание `static` поля.
- Отражение через `Class.forName("Foo")` (с `initialize=true`, по умолчанию).
- Перед выполнением обычных static-инициализаторов класса при необходимости инициализируются его суперкласс и супер-интерфейсы, объявляющие default-методы, включая синтетические.
- Обращение к `main()` как entry point.

**Не триггерит** инициализацию (это любимые ловушки на собеседовании):

- Обращение к `static final` compile-time константе примитива/`String` — её значение зашито прямо в вызывающий класс (constant folding, см. Q19), читать класс-владелец не нужно.
- Литерал `Foo.class` — только ссылка на метаданные, без запуска `<clinit>`.
- `ClassLoader.loadClass()` загружает класс без обязательной инициализации; `Class.forName(String)` запрашивает инициализацию.

В примере вывод `Child`, `5`, `Parent`, `7`, `Child`. Первая строка выводит простое имя, последняя исходит из static-блока. Два одноимённых класса, определённых разными загрузчиками, имеют независимые состояния инициализации. Если оба загрузчика делегировали определение одному родителю, состояние общее.

Инициализация интерфейса сама по себе не запускает инициализацию его родительских интерфейсов, даже если у них есть default-методы. Например, сначала читаем `C.N`, затем создаём `Impl`:

```java
interface P {
    int N = Init.log("P");
    default void ping() {}
}

interface C extends P {
    int N = Init.log("C");
}

class Impl implements C {}

class Init {
    static int log(String name) {
        System.out.println(name);
        return 7;
    }

    public static void main(String[] args) {
        System.out.println(C.N);
        new Impl();
    }
}
```

Чтение `C.N` печатает `C`, затем `7`. При создании `Impl` дополнительно печатается `P`, потому что инициализация класса `Impl` требует инициализации суперинтерфейса, объявляющего default-метод. [JLS 21 §12.4.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.4.1).

Подробнее о classloader в [jvm-interview](../../jvm/jvm-interview.md).

<a id="q15"></a>

## Q15. Что напечатает классический пример с наследованием, static- и instance-блоками при двух `new B()`?

Запускаем `Main` на Java 21 в новой JVM.

```java
// До первого new B() классы A и B не инициализированы.
class A {
    static { System.out.println("1"); }
    { System.out.println("2"); }
    A() { System.out.println("3"); }
}

class B extends A {
    static { System.out.println("4"); }
    { System.out.println("5"); }
    B() { System.out.println("6"); }
}

public class Main {
    public static void main(String[] args) {
        new B();
        new B();
    }
}
```

Вывод:

```text
1        ← A static
4        ← B static
2        ← A instance
3        ← A constructor
5        ← B instance
6        ← B constructor
2        ← A instance (второй new)
3
5
6
```

Обратите внимание: `1` и `4` (static-блоки) печатаются только при **первом** `new B()` — класс инициализируется один раз, поэтому при втором `new` повторяются лишь instance-части (`2 3 5 6`).

**Мнемоника:** «static parent → static child → (для каждого new) instance parent → ctor parent → instance child → ctor child».

<a id="q16"></a>

## Q16. Какие отличия между `static`- и instance-полями?

```java
// Два объекта одного определения Counter в одной JVM.
class Counter {
    static int total;
    int own;
    void tick() { total++; own++; }
    public static void main(String[] args) {
        Counter a = new Counter();
        Counter b = new Counter();
        a.tick(); a.tick(); b.tick();
        System.out.println(Counter.total + ":" + a.own + ":" + b.own);
    }
}
```

Создание нового объекта через `new` добавляет instance-поля, но не создаёт второе `static`-поле данного класса.

`static`-поле принадлежит определённому классу, а instance-поле – конкретному объекту. Пример печатает `3:2:1`. Расположение `static`-поля в памяти не задаётся спецификацией Java; утверждение о его обязательном хранении в Metaspace неверно.

| Свойство | `static` | instance |
|---|---|---|
| Принадлежит | определению класса | экземпляру класса |
| Экземпляров | одно на определение класса, включая его определяющий загрузчик | по одному на объект |
| Обращение | `ClassName.field` | `obj.field` |
| Доступ из `static`-метода | напрямую | через ссылку на объект |
| Инициализация | значения по умолчанию при подготовке, объявленные значения по правилам инициализации класса | значения по умолчанию при выделении объекта, далее instance-инициализаторы и конструкторы |
| Поля при сериализации `Serializable` по умолчанию | не включаются | включаются для сериализуемых классов, если поле не `transient` |

```java
class Counter {
    static int total;     // общий счётчик
    int id;               // персональный
}
```

<a id="q17"></a>

## Q17. Что такое `final`-поле и какими способами оно инициализируется?

```java
// Java 21. У C нет других конструкторов и инициализаторов.
class C {
    final String label;
    C(boolean enabled) {
        if (enabled) label = "ready";
    }
}
// Отдельно рассмотрите добавление else { label = null; }
// и вход в ветвь, которая завершает конструктор через throw.
```

В примере есть два исхода ветвления. Сравните нормальное завершение и выход через исключение.

**`final`-поле** допускает одно присваивание. Если в поле `final List` хранится ссылка на изменяемый список, список можно дополнить.

Пустое `final`-поле экземпляра нужно присвоить к нормальному завершению конструктора. Примеры записи `final`-поля:

- Инициализатор: `private final int x = 10;`
- Instance-блок: `{ this.x = computeX(); }`
- Конструктор. К нормальному выходу поле должно быть присвоено. Повторное присваивание запрещено.

```java
class Foo {
    final int x;
    final int y;
    final int z = 3;

    Foo(int a) {
        this.x = a;
        this.y = a * 2;
        // z уже инициализирован
    }
}
```

**Определённое присваивание (definite assignment):** компилятор статически доказывает, что к моменту нормального завершения конструктора пустое `final`-поле определённо присвоено, а перед каждой записью оно определённо не присвоено. В примере исходное объявление ошибочно. `else { label = null; }` и ветка `else { throw new IllegalArgumentException(); }` по отдельности удовлетворяют требованиям.

Наличие корректной перегрузки `C() { label = "ready"; }` не исправляет исходную `C(boolean)`: каждая перегрузка проверяется отдельно. Если `C(boolean)` делегирует в `C()` через `this()`, выбранный конструктор присваивает `label`, а в теле `C(boolean)` повторно присвоить поле нельзя. [JLS 21 §16.9](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html#jls-16.9).

Для `static final` пустого поля используются объявление или `static`-инициализатор. При корректном конструировании без утечки `this` правила JMM дают особую гарантию видимости значений `final`-полей после завершения конструктора. Она не делает весь объект глубоко неизменяемым и не заменяет безопасную публикацию для остальных изменяемых полей.

<a id="q18"></a>

## Q18. В чём разница между `static final` и просто `final`?

```java
// Java 21. Два объекта Box одного определения класса.
class Box {
    static final java.util.List<String> TAGS = new java.util.ArrayList<>();
    final int id;
    Box(int id) { this.id = id; }
    public static void main(String[] args) {
        Box a = new Box(2), b = new Box(3);
        a.TAGS.add("ready");
        System.out.println(a.id + ":" + b.id + ":" + b.TAGS.size());
    }
}
```

Оба запрещают переприсваивание. Поле `final` без `static` принадлежит объекту; `static final` принадлежит определению класса. Значение `static final` не обязательно является compile-time константой: ссылка на изменяемый объект тоже может быть `static final`.

| Характеристика | `final` | `static final` |
|---|---|---|
| Область | поле экземпляра | поле класса |
| Когда инициализируется | в конструкторе / инициализаторе | в `static`-блоке / инициализаторе, один раз |
| Может ли отличаться у объектов | да | нет, поле общее для данного определения класса |
| Где хранится | в состоянии объекта | реализация JVM не нормируется JLS |
| Используется для | неизменяемой ссылки или значения объекта | общего значения или ссылки |

```java
public static final int MAX = 100;   // константа
public final String id;              // значение отдельного объекта
```

В примере вывод `2:3:1`. Поле `id` присваивается для каждого объекта, а у обеих ссылок на `Box` доступ к одному изменяемому списку. Обычно статическое поле читают как `Box.TAGS`, чтобы явно показать его владельца.

<a id="q19"></a>

## Q19. Что такое constant folding и как он связан с `static final`?

```java
// Java 21. Сначала компилируем A и Client, затем меняем в A
// 100 на 200 в обеих строках, компилируем только A и запускаем
// старый Client в новой JVM с новым A.class на том же classpath.
class A {
    public static final int SIZE = 100;
    public static final int LIVE = Integer.parseInt("100");
    static { System.out.println("init A"); }
}
class Client {
    public static void main(String[] args) {
        System.out.println(A.SIZE);
        System.out.println(A.LIVE);
    }
}
```

Модификатор `volatile` не делает значение compile-time константой; совместить `volatile` и `final` в объявлении поля нельзя.

**Constant folding** вычисляет константное выражение при компиляции. Если `static final`-поле примитива или `String` инициализировано таким выражением, оно становится *constant variable*. Значение этой переменной компилятор встраивает в байт-код потребителя вместо чтения поля:

```java
// A.java
public class A {
    public static final int SIZE = 100;
}

// B.java
class B { int x = A.SIZE; } // в байт-коде B будет `bipush 100` у javac для этого примера
```

**Следствия:**

- Доступ к такой константе **не триггерит** инициализацию класса-владельца (см. Q14) — читать класс `A` уже не нужно, значение и так в `B`.
- Если в `A` потом поменять `SIZE = 200`, но **не перекомпилировать** `B`, то `B` продолжит использовать старое `100`. Это классический коварный баг многомодульных сборок: меняешь константу, а зависимые модули «не замечают».

В сценарии с повторной сборкой только `A` вывод старого клиента: `100`, `init A`, `200`. Второе поле читается в рантайме и запускает инициализацию.

Чтобы поле перестало быть compile-time константой и его значение не встраивалось в клиентский код, инициализируют его выражением, вычисляемым при запуске:

```java
public static final int SIZE = Integer.parseInt("100");   // уже не compile-time constant
```

<a id="q20"></a>

## Q20. Какие виды вложенных классов есть в Java?

```java
// Java 21. A, B, C и выражение new в make() рассматриваем отдельно.
class Outer {
    static class A {}
    class B {}
    static Runnable make() {
        class C {}
        return new Runnable() {
            public void run() {}
        };
    }
}
```

```mermaid
flowchart TD
    Outer[Outer] --> A[A]
    Outer --> B[B]
    Outer --> Make[static make]
    Make --> C[C]
    Make --> Run[new Runnable with class body]
```

В обычной классификации выделяют четыре формы вложенных классов. `static nested` не требует экземпляра внешнего класса. У нестатических форм связь с enclosing instance зависит от места объявления: например, local-класс внутри `static`-метода такой связи не имеет. Спецификация не требует конкретного скрытого поля для её реализации. В примере `A` является static nested, `B` является member inner, `C` является локальным классом, а выражение `new Runnable() { ... }` объявляет анонимный класс. В этом `static`-контексте у последних двух нет enclosing instance. Локальные `enum` и `record` неявно статические.

```mermaid
graph TD
    Nested[Nested Classes]
    Nested --> Static[Статические вложенные классы]
    Nested --> Inner[Inner class - non-static]
    Inner --> Member[Member inner]
    Inner --> Local[Обычный локальный класс]
    Static --> LocalStatic[Локальный enum или record]
    Inner --> Anonymous[Anonymous inner]
```

| Вид | Где объявлен | Связь с outer-экземпляром | Имя | `static`-члены |
|---|---|---|---|---|
| `static nested` | на уровне класса | нет | да | да |
| member inner | на уровне класса, без `static` | да (`Outer.this`) | да | допустимы с Java 16 |
| обычный local | внутри метода/блока | зависит от контекста | да | допустимы с Java 16 |
| local enum / record | внутри метода/блока | нет | да | да |
| anonymous | в выражении `new` | зависит от контекста | нет | допустимы с Java 16 |

```java
class Outer {
    static class StaticNested {}            // 1
    class Inner {}                          // 2

    void method() {
        class Local {}                      // 3
        Runnable r = new Runnable() {       // 4
            public void run() {}
        };
    }
}
```

<a id="q21"></a>

## Q21. В чём разница между `static nested`-классом и inner-классом?

```java
// Java 21. Создание происходит снаружи Outer, в том же пакете.
class Outer {
    private int x = 10;
    static class Nested { int read(Outer o) { return o.x; } }
    class Inner { int read() { return x; } }
}
class Main {
    Outer outer = new Outer();
    Outer.Nested a = new Outer.Nested();
    Outer.Inner b = outer.new Inner();
}
```

Экземпляр member inner-класса связан с enclosing instance, к которому можно обратиться через `Outer.this`. `static nested`-класс не требует внешнего объекта. Наличие, имя и сохранение синтетического поля зависят от компилятора и от того, использует ли код внешний объект.

| Характеристика | Статический класс-член | Нестатический класс-член (member inner) |
|---|---|---|
| Связь с outer | нет | есть enclosing instance |
| Создание | `new Outer.Nested()` | `outer.new Inner()` или `new Inner()` изнутри outer |
| Доступ к instance-членам outer | только через ссылку | напрямую, включая `private` |
| Может иметь `static` члены | да | до Java 16 разрешены только constant variables, с 16 разрешены обычные static-члены |
| Сериализация | зависит от полей класса | может затронуть outer, если компилятор сохранил ссылку |
| Удержание outer в памяти | не обусловлено вложенностью | возможно, когда реализация хранит ссылку |

Если вложенному классу не нужен экземпляр outer, объявление `static nested` ясно выражает независимость и упрощает создание экземпляра.

<a id="q22"></a>

## Q22. Что такое local-класс и где его используют?

```java
// Java 21. Рассмотрите область видимости Tally и доступ к start.
class Outer {
    static Runnable build(int start) {
        class Tally implements Runnable {
            private int n = start;
            public void run() { System.out.println(++n); }
        }
        return new Tally();
    }
    public static void main(String[] args) {
        Runnable next = build(4);
        next.run(); next.run();
    }
}
```

Local-класс можно объявить и в `static`-методе, и в методе экземпляра; связь с outer зависит от этого контекста.

**Local class** — это полноценный именованный класс, объявленный прямо внутри метода, конструктора или блока инициализации. Его область видимости ограничена окружающим блоком: снаружи на него сослаться нельзя. Как и анонимный класс, он захватывает effectively final локальные переменные окружения (см. Q24).

```java
public List<String> upper(List<String> items) {
    class Upper {
        String apply(String s) { return s.toUpperCase(java.util.Locale.ROOT); }
    }
    Upper u = new Upper();
    return items.stream().map(u::apply).toList();
}
```

В сценарии `Tally` два вызова печатают `5` и `6`. Вне метода доступен возвращённый `Runnable`, а объявленное внутри метода имя `Tally` недоступно. В примере со списком `Stream.toList()` требует Java 16 или новее.

**Когда применять.** В современном коде local-классы почти полностью вытеснены лямбдами и method reference. Они остаются оправданными в двух случаях:

- Нужен полноценный класс с несколькими методами и собственным состоянием — лямбда тут не подойдёт.
- На класс нужно ссылаться по имени, например для рекурсии внутри него.

<a id="q23"></a>

## Q23. Что такое анонимный класс и чем он отличается от лямбды?

```java
// Java 21. Сравните this в двух телах run и выполните demo на Outer.
class Outer {
    String id = "outer";
    void demo() {
        Runnable a = new Runnable() {
            String id = "anonymous";
            public void run() { System.out.println(this.id); }
        };
        Runnable b = () -> System.out.println(this.id);
        a.run(); b.run();
    }
}
```

**Анонимный класс** – это одноразовая реализация интерфейса или подкласс, объявленные без имени прямо в выражении `new`. Компилятор обрабатывает объявление класса. Каждое вычисление выражения `new` создаёт отдельный экземпляр.

```java
Runnable r = new Runnable() {
    @Override public void run() { System.out.println("hi"); }
};
```

В примере `demo()` печатает `anonymous` и затем `outer`.

Лямбда предназначена для функционального интерфейса (`functional interface`). У анонимного класса `this` обозначает его собственный объект, у лямбды сохраняет значение `this` окружающего контекста; в `static`-контексте такого `this` нет. Способ компиляции лямбды — деталь реализации, на имя или наличие отдельного `.class`-файла полагаться нельзя.

| Свойство | Анонимный класс | Лямбда |
|---|---|---|
| Генерация | класс создаётся компилятором | зависит от реализации JVM |
| `this` | анонимный экземпляр | `this` окружающего контекста, если он есть |
| Тип | расширяет класс или реализует интерфейс | функциональный интерфейс |
| Поля / объявленный конструктор | поля возможны, явный конструктор нет | собственные поля не объявляют |

Лямбда обычно короче для функции без собственного состояния. Анонимный класс нужен, когда требуется расширить класс, объявить поля или реализовать несколько методов.

<a id="q24"></a>

## Q24. Почему анонимный / local класс видит только `effectively final` переменные?

```java
// Java 21. Сравните код как показано и после добавления x++ перед return.
class Factory {
    static Runnable make() {
        int x = 10;
        class Task implements Runnable {
            public void run() { System.out.println(x); }
        }
        return new Task();
    }
    public static void main(String[] args) { make().run(); }
}
```

Объект может использовать захваченное значение после возврата из метода. Компилятор вправе хранить значение в синтетическом поле. Контракт языка требует, чтобы локальная переменная была `final` или effectively final и определённо присвоена в точке захвата. В примере задача печатает `10`, а добавление `x++` приводит к ошибке компиляции.

```java
void method() {
    int x = 10;
    Runnable r = () -> System.out.println(x);
    // x = 20;  ❌ тогда x перестанет быть effectively final — compile error
    r.run();
}
```

**Effectively final** — переменная, которая фактически не переприсваивается после инициализации, хотя и не помечена `final`. С Java 8 компилятор разрешает захватывать такие переменные без явного ключевого слова `final`.

Если изменяемость всё же нужна, оборачивают значение в объект (массив, `AtomicReference`): захватывается неизменная **ссылка**, а меняется содержимое по ней:

```java
int[] counter = {0};
Runnable r = () -> counter[0]++;
```

<a id="q25"></a>

## Q25. Как inner-класс ссылается на outer-экземпляр?

```java
// Java 21. Создаём Inner у конкретного экземпляра Outer.
class Base { int x = 7; }
class Outer {
    int x = 10;
    class Inner extends Base {
        int x = 20;
        void show() { System.out.println(x + ":" + super.x + ":" + Outer.this.x); }
    }
    public static void main(String[] args) { new Outer().new Inner().show(); }
}
```

В примере объявлены три поля с именем `x`. Вызов `show()` печатает `20:7:10`, по одному значению из `Inner`, его родителя и окружающего экземпляра `Outer`.

Экземпляр member inner-класса связан с конкретным экземпляром внешнего класса при создании. В исходном коде к нему обращаются через `Outer.this`. Компилятор вправе реализовать эту связь синтетическим полем, но имя `this$0` и наличие такого поля не входят в контракт языка.

```java
class Outer {
    int x = 10;
    class Inner {
        int read() { return x; }    // фактически: return Outer.this.x
    }
}
```

Один из возможных результатов компиляции класса, который действительно читает `Outer.this`:

```java
class Outer$Inner {
    final Outer this$0;
    Outer$Inner(Outer outer) { this$0 = outer; }
    int read() { return this$0.x; }
}
```

Явное обращение к outer — через `Outer.this` (нужно при конфликте имён):

```java
class Outer {
    int x;
    class Inner {
        int x;
        int readOuter() { return Outer.this.x; }
    }
}
```

Если реализация хранит ссылку на внешний объект, долгоживущий inner-экземпляр может удерживать его в памяти. Когда доступ к outer не нужен, обычно достаточно `static nested` (см. Q21).

<a id="q26"></a>

## Q26. Как инициализируется `record` и что такое compact constructor?

```java
// Java 21. В каждой попытке создаётся новая запись.
record Range(int from, int to) {
    Range {
        from = Math.max(0, from);
        System.out.println("checked " + from);
        if (from > to) throw new IllegalArgumentException();
    }
    public static void main(String[] args) {
        System.out.println(new Range(-3, 5).from());
        try { new Range(4, 2); }
        catch (IllegalArgumentException e) { System.out.println("bad range"); }
    }
}
```

**`record`** — класс с фиксированным набором компонентов и `final`-полями для их хранения. Он обеспечивает поверхностную неизменяемость: объект, на который указывает компонент, может оставаться изменяемым. Из объявления компонентов автоматически создаются:

- `private final` поля для каждого компонента.
- Canonical-конструктор, присваивающий все компоненты.
- `equals` / `hashCode` / `toString` на основе компонентов.
- Аксессоры без префикса `get` — `point.x()`, а не `point.getX()`.

Если компонент хранит список, в compact-конструкторе можно присвоить параметру результат `List.copyOf(items)`. Это фиксирует состав списка: последующие изменения входной коллекции в результате не отражаются. Элементы остаются общими, поэтому их собственное состояние может меняться. У возвращённого списка может быть та же ссылочная идентичность, например при передаче подходящего списка из `List.of(...)`. [Java 21 API: List.copyOf](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection)).

**Compact constructor** – это особый вид canonical-конструктора без списка параметров. Он нужен, чтобы валидировать или нормализовать входные данные, не переписывая вручную весь список параметров и присваивания: компилятор дописывает `this.from = from; this.to = to;` сам, после тела блока.

```java
public record Range(int from, int to) {
    public Range {                                    // compact
        if (from > to) throw new IllegalArgumentException();
        // присваивание this.from / this.to выполнит компилятор
    }
}
```

В видимом примере печатаются `checked 0`, `0`, `checked 4`, `bad range`. Вторая попытка прерывается до неявных присваиваний. В теле compact-конструктора можно менять параметры, а явные присваивания компонентным полям запрещены.

Обычный явный canonical-конструктор задаёт присваивания полей самостоятельно:

```java
public record Range(int from, int to) {
    public Range(int from, int to) {                  // canonical
        if (from > to) throw new IllegalArgumentException();
        this.from = from; this.to = to;
    }
}
```

Подробнее о `record` — в [java-17-21-interview](java-17-21-interview.md).

<a id="q27"></a>

## Q27. Как устроена инициализация `enum`?

```java
// Java 21. Первое активное обращение к Status в новом процессе.
enum Status {
    ACTIVE, INACTIVE {};
    Status() { System.out.println("ctor " + name()); }
    static { System.out.println("static"); }
}
class Main {
    public static void main(String[] args) {
        System.out.println(Status.INACTIVE.name());
        System.out.println(Status.ACTIVE.name());
    }
}
```

Перечисление `Status` неявно наследует `Enum<Status>`. В Java 17 и новее enum-класс без констант с собственным телом неявно `final`. При наличии такого тела enum-класс неявно `sealed`, а допустимые прямые подклассы соответствуют константам с телами. Каждой константе соответствует неявное поле `public static final` типа `Status`. Константы создаются в порядке объявления при инициализации enum-класса, перед его обычными статическими полями и блоками. [JLS 21 §8.9.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.9.3).

```java
public enum Status {
    ACTIVE,
    INACTIVE;

    private final String label;
    Status() { this.label = name().toLowerCase(java.util.Locale.ROOT); }
}
```

Особенности:

- Конструктор `enum` всегда фактически `private` (даже если модификатор не указан) — извне создать значение нельзя.
- Константы создаются один раз в рамках данного определения класса. JVM синхронизирует инициализацию класса. Поэтому `enum` удобен для синглтона (`INSTANCE`).
- Оператор `new` для `enum` запрещён — все возможные значения уже перечислены в объявлении.

```java
public enum Singleton {
    INSTANCE;

    public void doWork() { /* ... */ }
}
```

В первом примере вывод `ctor ACTIVE`, `ctor INACTIVE`, `static`, `INACTIVE`, `ACTIVE`. Хотя первым читается `INACTIVE`, порядок создания задаёт объявление. Из конструктора, instance-блока или инициализатора instance-поля запрещена ссылка на статическое поле этого enum, если оно не constant variable. Это защищает от чтения поля до его инициализации.

## See also

- [java-core-interview](java-core-interview.md) — основы Java, `Object`, `equals/hashCode`, final, ссылки
- [java-17-21-interview](java-17-21-interview.md) — `record`, `sealed`, pattern matching, Java 16+ новинки в nested классах
- [java-types-interview](java-types-interview.md) — примитивы, boxing/unboxing, autoboxing и инициализация
- [java-modules-interview](java-modules-interview.md) — JPMS, видимость пакетов и влияние на рефлексивный доступ к классам
- [java-concurrency-interview](java-concurrency-interview.md) — `final`-поля и JMM, безопасная публикация объектов
- [java-serialization-interview](java-serialization-interview.md) — `serialVersionUID`, `readObject`, инициализация при десериализации
- [jvm-interview](../../jvm/jvm-interview.md) — загрузка классов, `<clinit>`, `<init>`, ClassLoader, Metaspace
- [java-annotations-interview](java-annotations-interview.md) — `@PostConstruct` и порядок инициализации бинов в Spring
- [java-exceptions-interview](java-exceptions-interview.md) — `ExceptionInInitializerError`, ошибки в static-блоках
- [Java Reflection](java-reflection-interview.md) — Class, Method, Field, Constructor, InvocationHandler, динамические прокси,…
