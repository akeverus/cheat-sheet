---
title: "Вопросы на собеседовании: Дженерики Java"
description: "Комплексное руководство по вопросам собеседования на тему Java Generics: type erasure, wildcards, PECS, bounded types, bridge methods, generic methods и best practices."
tags:
  - interview
  - programming-languages
  - java-generics-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Generics"
  - "Java Generics interview"
  - "Java Generics собеседование"
prerequisites: []
next: []
updated: "2026-05-20"
---
# Вопросы на собеседовании: Дженерики Java

Комплексное руководство по вопросам собеседования на тему `Java Generics` для `Senior Java Developer`. Охватывает `Type Erasure`, `Wildcards`, `PECS`, `Bounded Types`, `Bridge Methods`, generic-методы, ограничения дженериков и best practices.

## Полезные ссылки

### Официальная документация

- [Java Generics Tutorial](https://docs.oracle.com/javase/tutorial/java/generics/) — официальный туториал Oracle
- [Type Erasure](https://docs.oracle.com/javase/tutorial/java/generics/erasure.html) — стирание типов
- [Wildcards](https://docs.oracle.com/javase/tutorial/java/generics/wildcards.html) — подстановочные знаки
- [Java Generics Interview Questions — Baeldung](https://www.baeldung.com/java-generics-interview-questions) — вопросы с ответами
- [Type Erasure in Java Explained — Baeldung](https://www.baeldung.com/java-type-erasure) — подробно о стирании типов
- [Java Generics PECS — Baeldung](https://www.baeldung.com/java-generics-pecs) — принцип PECS

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы дженериков**
- [Q1. (!) Что такое `Generic Type Parameter` и зачем нужны дженерики?](#q1--что-такое-generic-type-parameter-и-зачем-нужны-дженерики)
- [Q2. (!) Каковы преимущества использования `Generics`?](#q2--каковы-преимущества-использования-generics)
- [Q3. Чем `Generic Method` отличается от `Generic Type`?](#q3-чем-generic-method-отличается-от-generic-type)
- [Q4. (!) Что такое `Type Inference` (вывод типов)?](#q4--что-такое-type-inference-вывод-типов)
- [Q5. Какие соглашения об именовании параметров типа?](#q5-какие-соглашения-об-именовании-параметров-типа)

**Type Erasure (стирание типов)**
- [Q6. (!) Что такое `Type Erasure` и зачем оно нужно?](#q6--что-такое-type-erasure-и-зачем-оно-нужно)
- [Q7. (!) Как `Type Erasure` преобразует generic-код?](#q7--как-type-erasure-преобразует-generic-код)
- [Q8. (!) Доступна ли информация о generic-типе во время выполнения?](#q8--доступна-ли-информация-о-generic-типе-во-время-выполнения)
- [Q9. Что такое `Reifiable` и `Non-Reifiable` типы?](#q9-что-такое-reifiable-и-non-reifiable-типы)

**Bounded Types (ограниченные типы)**
- [Q10. (!) Что такое `Bounded Type Parameter` (ограниченный параметр типа)?](#q10--что-такое-bounded-type-parameter-ограниченный-параметр-типа)
- [Q11. (!) Что такое `Multiple Bounds` (`T extends A & B`)?](#q11--что-такое-multiple-bounds-t-extends-a--b)
- [Q12. Что такое `Recursive Type Bound` (`T extends Comparable<T>`)?](#q12-что-такое-recursive-type-bound-t-extends-comparablet)

**Wildcards (подстановочные знаки)**
- [Q13. (!) Что такое `Wildcard Type` и какие виды бывают?](#q13--что-такое-wildcard-type-и-какие-виды-бывают)
- [Q14. (!) Что такое `Upper Bounded Wildcard` (`? extends T`)?](#q14--что-такое-upper-bounded-wildcard--extends-t)
- [Q15. (!) Что такое `Lower Bounded Wildcard` (`? super T`)?](#q15--что-такое-lower-bounded-wildcard--super-t)
- [Q16. Что такое `Unbounded Wildcard` (`?`)?](#q16-что-такое-unbounded-wildcard-)
- [Q17. В чём разница между `<T>` и `<?>`?](#q17-в-чём-разница-между-t-и-)

**PECS и вариантность**
- [Q18. (!) Как объявить источник и назначение при переносе элементов?](#q18--что-такое-pecs-producer-extends-consumer-super)
- [Q19. (!) Как дженерики работают с наследованием (инвариантность)?](#q19--как-дженерики-работают-с-наследованием-инвариантность)
- [Q20. Что такое ковариантность, контравариантность и инвариантность?](#q20-что-такое-ковариантность-контравариантность-и-инвариантность)

**Raw Types и обратная совместимость**
- [Q21. (!) Что такое `Raw Type` и зачем избегать?](#q21--что-такое-raw-type-и-зачем-избегать)
- [Q22. Если при создании объекта не указан generic-тип, скомпилируется ли код?](#q22-если-при-создании-объекта-не-указан-generic-тип-скомпилируется-ли-код)

**Bridge Methods и компиляция**
- [Q23. (!) Что такое `Bridge Methods` и зачем они в дженериках?](#q23--что-такое-bridge-methods-и-зачем-они-в-дженериках)
- [Q24. Что такое `Heap Pollution`?](#q24-что-такое-heap-pollution)

**Generic-методы, varargs и статика**
- [Q25. Как работают дженерики с `varargs` (`T... args`)?](#q25-как-работают-дженерики-с-varargs-t-args)
- [Q26. Как дженерики работают в статических методах и полях?](#q26-как-дженерики-работают-в-статических-методах-и-полях)

**Ограничения и практика**
- [Q27. (!) Можно ли использовать примитивы как generic-тип?](#q27--можно-ли-использовать-примитивы-как-generic-тип)
- [Q28. Можно ли создать массив generic-типа (`new T[]`)?](#q28-можно-ли-создать-массив-generic-типа-new-t)
- [Q29. Почему нельзя создать `List<String>[]`?](#q29-почему-нельзя-создать-liststring)
- [Q30. Как получить `Class<T>` для generic-типа в runtime?](#q30-как-получить-classt-для-generic-типа-в-runtime)
- [Q31. Что такое `@SuppressWarnings("unchecked")` и когда использовать?](#q31-что-такое-suppresswarningsunchecked-и-когда-использовать)
- [Q32. Как записать и прочитать `Wrapper<User>`, восстановив тип поля `data`?](#q32-как-сериализовать-объекты-с-generic-полями)
- [Q33. (!) Что такое `Super Type Token` и как это используется?](#q33--что-такое-super-type-token-и-как-это-используется)
- [Q34. Дженерики и `instanceof` — какие проверки допустимы?](#q34-дженерики-и-instanceof--какие-проверки-допустимы)
- [Q35. Как `var` с Java 10 влияет на типы дженериков?](#q35-как-var-с-java-10-влияет-на-типы-дженериков)

**Wildcards, Type Erasure, Comparable**
- [Q36. (!) В чём разница между `? extends T` и `? super T`? Когда что выбирать?](#q36--в-чём-разница-между--extends-t-и--super-t-когда-что-выбирать)
- [Q37. (!) Как работает `Type Erasure` на практике и какие проблемы создаёт?](#q37--как-работает-type-erasure-на-практике-и-какие-проблемы-создаёт)
- [Q38. Что такое generic-методы и как компилятор выводит тип?](#q38-что-такое-generic-методы-и-как-компилятор-выводит-тип)
- [Q39. Что такое `Comparable<T>` vs `Comparator<T>` с точки зрения дженериков?](#q39-что-такое-comparablet-vs-comparatort-с-точки-зрения-дженериков)
- [Q40. Что такое wildcards (`?`) и когда использовать unbounded `<?>`?](#q40-что-такое-wildcards--и-когда-использовать-unbounded-)

---

## Q1. (!) Что такое `Generic Type Parameter` и зачем нужны дженерики?

**Параметр generic-типа** — это «переменная для типа»: имя вроде `T`, которое в объявлении класса, интерфейса или метода стоит на месте конкретного типа, а реальный тип подставляется при использовании. Дженерики появились в Java 5 и дают **типобезопасность на этапе компиляции**, не заставляя писать отдельный класс под каждый тип данных.

Без дженериков:

```java
public interface Consumer {
    void consume(String parameter); // жёстко привязано к String
}
```

С дженериками:

```java
public interface Consumer<T> {
    void consume(T parameter); // T — параметр типа
}

// Конкретная реализация
public class IntegerConsumer implements Consumer<Integer> {
    @Override
    public void consume(Integer parameter) {
        System.out.println("Consumed: " + parameter);
    }
}
```

Дженерики решают три ключевые проблемы:
1. **Типобезопасность** — ошибки типов ловятся на этапе компиляции, а не падают как `ClassCastException` в runtime.
2. **Устранение кастов** — компилятор знает тип элементов, поэтому ручное приведение `Object` к конкретному типу не требуется.
3. **Переиспользование кода** — один алгоритм или контейнер работает с разными типами без копипасты.

## Q2. (!) Каковы преимущества использования `Generics`?

Коротко: дженерики переносят проверку типов с runtime на компиляцию, убирают ручные касты и позволяют писать обобщённые алгоритмы. Разберём по пунктам.

**1. Типобезопасность на этапе компиляции** — ошибки типов обнаруживаются до запуска программы:

```java
List list = new ArrayList();
list.add("hello");
list.add(42);
Integer value = (Integer) list.get(0);

// Независимый фрагмент для проверки компиляции.
List<String> typedList = new ArrayList<>();
typedList.add("hello");
typedList.add(42);
```

Raw-список допускает обе вставки с предупреждениями. Приведение первого элемента к `Integer` при выполнении выбросит `ClassCastException`. В отдельном фрагменте с `List<String>` вставку `42` отвергнет компилятор.


**2. Устранение явного приведения типов:**

```java
// Без дженериков
Object obj = list.get(0);
String s = (String) obj; // нужен каст

// С дженериками
String s = typedList.get(0); // каст не нужен
```

**3. Возможность писать обобщённые алгоритмы:**

```java
public static <T extends Comparable<? super T>> T max(List<T> list) {
    return list.stream().max(Comparator.naturalOrder()).orElseThrow();
}
// Принимает непустые списки Integer, String и LocalDate.
// На пустом списке orElseThrow() выбрасывает NoSuchElementException.
```

## Q3. Чем `Generic Method` отличается от `Generic Type`?

Разница — в области видимости параметра типа.

- **Generic-тип** – параметр объявлен на уровне класса/интерфейса (`class Box<T>`) и доступен во всех нестатических методах. При обращении через ссылку `Box<String>` члены, использующие параметр класса, имеют статический тип с подстановкой `String`.
- **Generic-метод** — параметр объявлен перед возвращаемым типом (`static <T> T first(...)`) и живёт только внутри метода. Тип выводится заново на каждом вызове.

```java
public class Box<T> {
    private T value;
    public T getValue() { return value; }
}

public class Utils {
    public static <T> T firstOrNull(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }
}
```

Вызов generic-метода — тип обычно выводится автоматически:

```java
String first = Utils.firstOrNull(List.of("a", "b")); // T = String
// Явное указание типа (редко нужно):
String explicit = Utils.<String>firstOrNull(List.of("a", "b"));
```

**Ключевое следствие:** generic-метод может быть как в generic-классе, так и в обычном, и может быть статическим. Параметр типа класса (`T` из `Box<T>`) в статическом контексте недоступен. Поэтому статические утилиты (`Collections.max`, `Arrays.asList`) объявляют собственный параметр типа.

## Q4. (!) Что такое `Type Inference` (вывод типов)?

**Type Inference** (вывод типов) — способность компилятора сам определить параметр типа из контекста, чтобы его не приходилось писать руками. Компилятор смотрит на типы аргументов метода и на целевой тип (тип переменной слева, ожидаемый тип параметра) и подставляет подходящий `T`.

```java
static <T> T identity(T value) {
    return value;
}

Integer result = identity(42);
String text = identity("hello");

List<String> names = new ArrayList<>();
names.addAll(List.of("Ana", "Bo"));
names.sort(Comparator.comparing(String::length));
```

Diamond `<>` появился в Java 7 и выводит аргументы создаваемого класса. У generic-конструктора могут быть собственные параметры типа. Java 8 расширила использование целевого типа, в том числе при вложенных вызовах и выводе типов параметров лямбд. Подробнее об этом в [вопросах по Java 8](java-8-interview.md).

## Q5. Какие соглашения об именовании параметров типа?

По конвенции параметры типа называют однобуквенными заглавными именами — так их сразу видно среди обычных классов:

| Параметр | Значение | Пример |
|----------|----------|--------|
| `T` | Type (тип) | `class Box<T>` |
| `E` | Element (элемент коллекции) | `interface List<E>` |
| `K` | Key (ключ) | `interface Map<K, V>` |
| `V` | Value (значение) | `interface Map<K, V>` |
| `N` | Number (число) | `class Matrix<N extends Number>` |
| `S, U` | Дополнительные типы | `class Pair<S, U>` |
| `R` | Result (результат) | `Function<T, R>` |

Соглашения необязательны синтаксически — компилятор примет и `class Box<Foo>`, — но их соблюдение делает код узнаваемым: увидев `Map<K, V>`, любой java-разработчик сразу читает «ключ и значение».

## Q6. (!) Что такое `Type Erasure` и зачем оно нужно?

**Type Erasure** (стирание типов) задаёт, как Java отображает типы исходника в типы JVM. Например, дескриптор поля типа `List<String>` содержит `List`, а метаданные объявления могут хранить `List<String>` (Q8). Выбор стирания позволил постепенно переводить старый код и библиотеки на дженерики с сохранением совместимости.

```mermaid
flowchart LR
    A["List&lt;String&gt;"] -->|"создан через"| B["new ArrayList&lt;String&gt;()"]
    C["List&lt;Integer&gt;"] -->|"создан через"| D["new ArrayList&lt;Integer&gt;()"]
    B --> E["Сравните результаты getClass()"]
    D --> E
```

Оба экземпляра `ArrayList` дают один и тот же `Class`. Для `LinkedList<Integer>` получится другой класс. Результат `getClass()` определяется реализацией экземпляра.

    List<String> strings = new ArrayList<>();
    List<Integer> integers = new ArrayList<>();
    List<Integer> linked = new LinkedList<>();
    System.out.println(strings.getClass() == integers.getClass()); // true
    System.out.println(strings.getClass() == linked.getClass());   // false

## Q7. (!) Как `Type Erasure` преобразует generic-код?

Компилятор заменяет параметр типа его первой границей и при необходимости вставляет приведения. Для сохранения полиморфизма могут понадобиться bridge-методы, как в Q23.

**1. Неограниченный тип заменяется на `Object`:**

```java
class Box<T> {
    private final T value;

    Box(T value) { this.value = value; }
    T get() { return value; }
}

Box<String> box = new Box<>("hello");
String value = box.get();
```

После стирания поле `value` и возвращаемое значение `get()` имеют тип `Object`. Компилятор при необходимости добавляет приведение в месте вызова.


**2. Ограниченный тип заменяется на первую границу:**

```java
// До стирания
public class NumberBox<T extends Number> {
    private T value;
}

// После стирания — T заменяется на Number
public class NumberBox {
    private Number value;
}
```

**3. Компилятор вставляет приведения типов (checkcast):**

```java
// Исходный код
List<String> list = List.of("hello");
String s = list.get(0);

// Что генерирует компилятор (упрощённо)
List list = List.of("hello");
String s = (String) list.get(0); // вставленный каст
```

С `javap -c -s` у вызывающего метода видны вызов `Box.get:()Ljava/lang/Object;` и `checkcast java/lang/String`. Метаданные generic-объявления можно посмотреть отдельно через `javap -v`.

## Q8. (!) Доступна ли информация о generic-типе во время выполнения?

У экземпляра `ArrayList` вызов `getClass()` возвращает класс реализации без аргумента типа этой ссылки. У объявления класса, поля или метода может быть атрибут `Signature`. Он хранит generic-интерфейсы и суперкласс, тип поля, аргументы и возвращаемый тип метода. Объявленный generic-тип доступен через рефлексию. [JVMS §4.7.9](https://docs.oracle.com/javase/specs/jvms/se26/html/jvms-4.html#jvms-4.7.9)

```java
interface Cage<T> {}
class Cat {}
class CatCage implements Cage<Cat> {}
```

Для этого класса `CatCage.class.getGenericSuperclass()` возвращает `Object.class`. Приведение этого результата к `ParameterizedType` выбросит `ClassCastException`. Объявление `Cage<Cat>` находится среди непосредственно реализованных интерфейсов. [Class.getGenericInterfaces](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/Class.html#getGenericInterfaces())

    ParameterizedType cage =
        (ParameterizedType) CatCage.class.getGenericInterfaces()[0];
    Type argument = cage.getActualTypeArguments()[0]; // Cat.class


Полный пример получения generic-типа:

```java
public abstract class TypeReference<T> {
    private final Type type;

    protected TypeReference() {
        ParameterizedType pt = (ParameterizedType) getClass().getGenericSuperclass();
        this.type = pt.getActualTypeArguments()[0];
    }

    public Type getType() { return type; }
}

// Использование — анонимный подкласс фиксирует тип
TypeReference<List<String>> ref = new TypeReference<>() {};
System.out.println(ref.getType()); // java.util.List<java.lang.String>
```

Этот приём называется **Super Type Token** и активно используется в Jackson, Spring и других фреймворках. Подробнее в Q33.

У поля и метода generic-тип доступен независимо от наследования.

```java
class Names {
    List<String> names = new ArrayList<>();

    List<String> copy(List<String> source) {
        return new ArrayList<>(source);
    }
}

var field = Names.class.getDeclaredField("names");
var method = Names.class.getDeclaredMethod("copy", List.class);
System.out.println(field.getType());                // interface java.util.List
System.out.println(field.getGenericType());         // java.util.List<java.lang.String>
System.out.println(method.getGenericReturnType());  // java.util.List<java.lang.String>
System.out.println(method.getGenericParameterTypes()[0]);
System.out.println(new Names().names.getClass());   // class java.util.ArrayList
```

## Q9. Что такое `Reifiable` и `Non-Reifiable` типы?

Разница в том, доживает ли полная информация о типе до runtime. **Reifiable** («овеществляемый») — тип, который JVM знает полностью; **non-reifiable** — тип, часть информации о котором стёрта. Тип элемента при создании массива должен быть реифицируемым. Для `instanceof` с Java 16 допускаются и нереифицируемые типы, если статический тип операнда позволяет проверяемое приведение без unchecked conversion. Тип аргумента в рантайме при этом не проверяется. [JLS §15.20.2](https://docs.oracle.com/javase/specs/jls/se26/html/jls-15.html#jls-15.20.2)

**Reifiable** тип — полностью доступен в runtime:
- Примитивы: `int`, `double`
- Non-generic классы: `String`, `Object`
- Raw types: `List`, `Map`
- Unbounded wildcards: `List<?>`, `Map<?, ?>` (стирать нечего — конкретного аргумента и так нет)
- Массивы reifiable типов: `String[]`, `int[]`

**Non-reifiable** тип — информация теряется после стирания, поэтому в runtime его не отличить от raw-типа:
- `List<String>`, `Map<String, Integer>` — становятся `List`, `Map`
- `List<? extends Number>` — становится `List`

```java
Object obj = new ArrayList<String>();
boolean a = obj instanceof List<?>;
boolean b = obj instanceof List<String>;

String[] strings = new String[10];
List<String>[] lists = new List<String>[10];
```

Проверка `a` допустима. Для `b` компилятор не может подтвердить аргумент `String` у ссылки типа `Object`. Массив `String[]` создать можно. Выражение `new List<String>[10]` запрещено.

## Q10. (!) Что такое `Bounded Type Parameter` (ограниченный параметр типа)?

**Bounded Type Parameter** – параметр типа с верхней границей, заданной через `extends`: `<T extends Number>` принимает только `Number` и его подтипы. Граница даёт две вещи сразу: сужает допустимые аргументы и позволяет вызывать методы граничного типа внутри generic-кода по статическим правилам для границ (см. Q11).

```java
public class MathBox<T extends Number> {
    private final T value;

    MathBox(T value) { this.value = value; }

    public double doubleValue() {
        return value.doubleValue();
    }
}

MathBox<Integer> intBox = new MathBox<>(42);
MathBox<Double> dblBox = new MathBox<>(2.5);
System.out.println(intBox.doubleValue());
System.out.println(dblBox.doubleValue());

// Независимая проверка компиляции:
// MathBox<String> strBox = new MathBox<>("x");
```

Ограничение типа в generic-методе:

```java
public static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```

После стирания типов `T extends Number` заменяется на `Number`, а `T extends Comparable<T>` — на `Comparable`.

## Q11. (!) Что такое `Multiple Bounds` (`T extends A & B`)?

Параметр типа может требовать сразу нескольких границ, разделённых `&` — тогда аргумент должен удовлетворять всем им одновременно. Класс (если есть) идёт первым, далее — интерфейсы. Зачем: чтобы внутри метода были доступны методы всех заявленных типов (например, и `Comparable`, и собственные методы класса).

```java
class Animal {}

final class Cat extends Animal implements Serializable, Comparable<Cat> {
    private final int age;

    Cat(int age) { this.age = age; }

    @Override
    public int compareTo(Cat other) {
        return Integer.compare(age, other.age);
    }
}

class SmartCage<T extends Animal & Serializable & Comparable<T>> {
    private final List<T> animals;

    SmartCage(List<T> animals) { this.animals = List.copyOf(animals); }

    T getOldest() { return Collections.max(animals); }
}

// Запуск на непустом списке:
Cat older = new Cat(8);
Cat oldest = new SmartCage<>(List.of(new Cat(2), older)).getOldest();
```

Правила (причина — после стирания первая граница становится фактическим типом `T`, а у класса может быть только один суперкласс):
- Максимум **один класс** в bounds, и он должен идти **первым**.
- Можно указать несколько интерфейсов. Стирания границ должны быть попарно различны. Тип не может быть подтипом двух разных параметризаций одного generic-интерфейса. Члены пересечения должны быть совместимы.
- `T extends Serializable & Comparable<T>` — OK (только интерфейсы).
- `T extends Object & Comparable<T>` — OK (`Object` как класс стоит первым).
- `T extends Comparable<T> & Animal` — **ошибка**, если `Animal` — класс: класс обязан быть первым.

В первом листинге `oldest == older`. Здесь `Cat` задаёт свой естественный порядок через `Comparable<Cat>`.

В отдельном примере естественный порядок по возрасту задан в `Animal`. Класс `Cat` наследует `Comparable<Animal>` и добавляет `Serializable`. Поэтому для клетки достаточно границы `T extends Animal & Serializable`. Метод `Collections.max` принимает естественный порядок, объявленный для самого `T` или его супертипа. Для `T = Cat` таким супертипом служит `Animal`. [Java SE 26, Collections.max](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/Collections.html#max(java.util.Collection))

Сохрани этот пример отдельно как `InheritedOrderDemo.java`.

```java
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

class Animal implements Comparable<Animal> {
    private final int age;

    Animal(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Animal other) {
        return Integer.compare(age, other.age);
    }
}

final class Cat extends Animal implements Serializable {
    Cat(int age) {
        super(age);
    }
}

class SmartCage<T extends Animal & Serializable> {
    private final List<T> animals;

    SmartCage(List<T> animals) {
        this.animals = List.copyOf(animals);
    }

    T getOldest() {
        return Collections.max(animals);
    }
}

class InheritedOrderDemo {
    public static void main(String[] args) {
        Cat older = new Cat(8);
        Cat oldest = new SmartCage<>(List.of(new Cat(2), older)).getOldest();
        System.out.println(oldest == older); // true
    }
}
```

Если добавить к границе клетки `& Comparable<? super T>`, компилятор отклонит саму декларацию `SmartCage`: `T` получит `Comparable<Animal>` через `Animal` и вторую параметризацию `Comparable<? super T>` через явную границу. Чтобы сохранить унаследованный порядок, убери добавленную границу и оставь `T extends Animal & Serializable`. По той же причине объявление `implements Comparable<Cat>` у этого `Cat` конфликтовало бы с уже унаследованным `Comparable<Animal>`. Гибкая граница `<T extends Comparable<? super T>>` подходит для отдельного алгоритма, который не задаёт одновременно сравнимый суперкласс, как в Q12 и Q39. [JLS 26 §4.4](https://docs.oracle.com/javase/specs/jls/se26/html/jls-4.html#jls-4.4) · [JLS 26 §8.1.5](https://docs.oracle.com/javase/specs/jls/se26/html/jls-8.html#jls-8.1.5)

## Q12. Что такое `Recursive Type Bound` (`T extends Comparable<T>`)?

**Recursive Type Bound** — граница параметра типа ссылается на сам параметр (`T extends Comparable<T>`). Читается как «`T` — это тип, который умеет сравниваться с объектами того же типа `T`». Так выражают требование «элемент сопоставим сам с собой», не теряя точности типа. Самый известный пример — `Comparable`:

```java
public static <T extends Comparable<T>> T max(List<T> list) {
    // Контракт вызова: непустой список без null.
    T result = list.get(0);
    for (T item : list) {
        if (item.compareTo(result) > 0) {
            result = item;
        }
    }
    return result;
}
```

На пустом списке `get(0)` выбрасывает `IndexOutOfBoundsException`. Если допустимо сравнение с супертипом, используйте `Comparable<? super T>`, как в Q39.

Другой классический пример — `Enum`:

```java
// Определение в JDK
public abstract class Enum<E extends Enum<E>> implements Comparable<E> {
    public final int compareTo(E o) { ... }
}

// Конкретный enum: компилятор НЕЯВНО подставляет Enum<Color>,
// поэтому писать "extends Enum<Color>" руками нельзя — это ошибка компиляции
public enum Color { RED, GREEN, BLUE }
```

Паттерн используется в Builder-ах, чтобы метод базового билдера возвращал тип наследника, а не базового класса (тогда цепочка `.withName(...).withAge(...)` сохраняет конкретный тип):

```java
abstract class Builder<T extends Builder<T>> {
    protected String name;
    public T withName(String name) {
        this.name = name;
        return self();
    }
    protected abstract T self();
}

final class PersonBuilder extends Builder<PersonBuilder> {
    private int age;

    PersonBuilder withAge(int age) {
        this.age = age;
        return this;
    }

    Person build() { return new Person(name, age); }

    @Override
    protected PersonBuilder self() { return this; }
}

record Person(String name, int age) {}
Person person = new PersonBuilder().withName("Ana").withAge(30).build();
```

Граница задаёт тип результата `self()`. Возврат текущего объекта обеспечен реализацией `return this` в `PersonBuilder`.

## Q13. (!) Что такое `Wildcard Type` и какие виды бывают?

**Wildcard** (`?`) — подстановочный знак для неизвестного типа. Нужен там, где конкретный тип не важен или его нельзя выразить параметром типа, но при этом важно сохранить гибкость по аргументу (принять `List<Cat>` и `List<Dog>` одним методом). По сути wildcard добавляет дженерикам вариантность, которой у них нет по умолчанию (см. Q19).

Три вида wildcards:

```mermaid
flowchart LR
    A["Списки Integer, Number и Object"] -->|"передаём списки"| B["Клиентский метод"]
    B --> C["С каким типом читается элемент?"]
    B --> D["В какой список можно добавить Integer?"]
```

| Вид | Синтаксис | Чтение | Добавление нового значения | Пример |
|-----|-----------|--------|--------|--------|
| `Upper Bounded` | `? extends T` | Как `T` | Нельзя добавить произвольное ненулевое значение | `List<? extends Number>` |
| `Unbounded` | `?` | Как `Object` | Нельзя добавить произвольное ненулевое значение | `List<?>` |
| `Lower Bounded` | `? super T` | Как `Object` | Можно `T` и подтипы | `List<? super Integer>` |

Совместимость записи с типами Java и поддержка операции коллекцией проверяются отдельно. Допустимость `null` на уровне типа не означает, что реализация списка его принимает. Захват одного неизвестного типа позволяет переставлять элементы списка (Q18).

## Q14. (!) Что такое `Upper Bounded Wildcard` (`? extends T`)?

`? extends T` означает «какой-то один неизвестный тип, который является `T` или его подтипом». Применяется, когда коллекция выступает источником данных – мы из неё **читаем** (producer). Элемент можно прочитать как `T`, а добавить произвольное ненулевое значение нельзя, поскольку конкретный подтип неизвестен.

```java
interface Animal {}
record Cat(String name) implements Animal {}

class Farm {
    private List<Animal> animals = new ArrayList<>();


    public void addAnimals(Collection<? extends Animal> newAnimals) {
        animals.addAll(newAnimals);
    }
}

Farm farm = new Farm();
List<Cat> cats = List.of(new Cat("Мурка"), new Cat("Барсик"));
farm.addAnimals(cats);
```

**Подводный камень:** в `List<? extends Animal>` нельзя передать произвольный ненулевой элемент в `add`. За `? extends Animal` может скрываться `List<Cat>`, и добавить туда `Dog` было бы небезопасно – поэтому компилятор отклоняет и передачу произвольного `Animal`. Операции вроде `clear()` и перестановка с захватом типа возможны при поддержке соответствующей операции (см. Q18):

```java
List<? extends Number> numbers = new ArrayList<Integer>();
// numbers.add(42); // отдельная проверка: ошибка компиляции
numbers.add(null);  // OK — null допустим для любого типа
Number n = numbers.get(0); // OK — читать как Number можно
```

## Q15. (!) Что такое `Lower Bounded Wildcard` (`? super T`)?

`? super T` означает «какой-то неизвестный тип, который является `T` или его супертипом». Применяется, когда коллекция — приёмник данных, в который мы **пишем** (consumer). Логика зеркальна upper bounded: чему бы ни был равен неизвестный супертип, объект типа `T` в него заведомо влезает, поэтому `add(T)` безопасен. А вот читать удаётся только как `Object` — точный тип элементов неизвестен.

```java
public static void addIntegers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
    list.add(3);
}

List<Number> numbers = new ArrayList<>();
addIntegers(numbers);

List<Object> objects = new ArrayList<>();
addIntegers(objects);

List<Double> doubles = new ArrayList<>();
addIntegers(doubles);
```

**Подводный камень при чтении:** из `List<? super Integer>` элементы читаются только как `Object`. Компилятор не знает, что это — `List<Integer>`, `List<Number>` или `List<Object>`, а общий супертип для всех вариантов один — `Object`:

```java
List<? super Integer> list = new ArrayList<Number>();
list.add(42);              // OK — пишем Integer
Object obj = list.get(0);  // OK — читаем как Object
Integer i = list.get(0);   // Compilation error!
```

## Q16. Что такое `Unbounded Wildcard` (`?`)?

`?` — неограниченный подстановочный знак: «список чего угодно». Сигнализирует, что метод не зависит от конкретного типа элементов. Применяется, когда:
- метод работает с элементами только как с `Object` (печать, подсчёт);
- метод трогает лишь API самого контейнера (`size()`, `clear()`, `isEmpty()`), не заглядывая внутрь элементов.

```java
public static void printList(List<?> list) {
    for (Object item : list) {
        System.out.println(item);
    }
}

printList(List.of("a", "b"));
printList(List.of(1, 2, 3));
```

**Важное отличие** — `List<?>` и `List<Object>` — это **не одно и то же**:

```java
List<?> wildcardList = new ArrayList<String>();       // OK
List<Object> objectList = new ArrayList<String>();    // Compilation error!
```

`List<Object>` требует именно `List<Object>`, а `List<?>` принимает список любого типа.

`List<?>.add` не принимает произвольное ненулевое значение. При поддержке изменения списка можно удалить элементы или выполнить перестановку через захват одного неизвестного типа (Q18).

## Q17. В чём разница между `<T>` и `<?>`?

Главное различие: `<T>` даёт типу **имя**, на которое можно ссылаться (и тем самым связать вход с выходом метода), а `<?>` — анонимный тип, на который сослаться нельзя.

| Аспект | `<T>` (параметр типа) | `<?>` (wildcard) |
|--------|----------------------|------------------|
| Где используется | Объявление класса/метода | Аргумент типа |
| Можно ссылаться на тип | Да (`T value = ...`) | Нет |
| Ограничения | `extends`, `&` | `extends`, `super` |
| Связь между параметрами | Да | Нет |

**Эмпирическое правило:** если тип нужно использовать дважды (например, вернуть то же, что приняли), берите `<T>`; если тип нужен только чтобы «пропустить» значение, хватит `<?>`.

```java
public static <T> T firstElement(List<T> list) {
    return list.get(0);
}

public static void printAll(List<?> list) {
}
```

Подробный анализ выбора между `<T>` и `<?>` описан в статье [Type Parameter vs Wildcard — Baeldung](https://www.baeldung.com/java-generics-type-parameter-vs-wildcard).

Компилятор может дать неизвестному типу временное имя при вызове generic-helper. Это полезно при переносе существующих элементов внутри одного `List<?>`. Независимые `List<?>` по-прежнему не гарантируют одинаковый аргумент типа (Q18).

## Q18. (!) Как объявить источник и назначение при переносе элементов?

<a id="q18--что-такое-pecs-producer-extends-consumer-super"></a>

**PECS** (Producer Extends, Consumer Super) — мнемоника, которая отвечает на вопрос «какой wildcard выбрать». Смотрите на роль коллекции относительно вашего метода:
- **Producer Extends** — коллекция **отдаёт** вам элементы (вы из неё читаете) → `? extends T`.
- **Consumer Super** — коллекция **принимает** ваши элементы (вы в неё пишете) → `? super T`.

Из `? extends T` можно читать как `T`. Добавление произвольного ненулевого значения компилятор отвергает. В `? super T` можно передать значение типа `T`, а прочитанный элемент имеет статический тип `Object`.

```mermaid
flowchart LR
    A["List&lt;Integer&gt;: источник"] -->|"читаем элементы по порядку"| B["Один generic-метод с двумя параметрами"]
    B -->|"добавляем элементы через add"| C["Изменяемый List&lt;Number&gt;: назначение"]
```

Примеры из JDK, следующие принципу PECS:


    // Collections.copy — src производит (extends), dest потребляет (super)
    public static <T> void copy(List<? super T> dest, List<? extends T> src) { ... }

    // Collection.addAll — параметр производит элементы
    boolean addAll(Collection<? extends E> c);

    // Collections.sort — Comparator потребляет элементы для сравнения
    public static <T> void sort(List<T> list, Comparator<? super T> c) { ... }

    // Stream.forEach — Consumer потребляет элементы
    void forEach(Consumer<? super T> action);


Практический пример:


    public static <T> void transfer(
            List<? extends T> source,   // Producer — читаем из неё
            List<? super T> destination // Consumer — пишем в неё
    ) {
        for (T item : source) {
            destination.add(item);
        }
    }

    // Назначение поддерживает add.
    List<Integer> ints = List.of(1, 2, 3);
    List<Number> nums = new ArrayList<>();
    transfer(ints, nums); // Integer extends Number, Number super Integer


Существующие элементы одного `List<?>` можно и читать, и переставлять. Например, `Collections.reverse` принимает `List<?>`. В helper компилятор связывает чтение и запись с одним захваченным типом.

    static void swapEnds(List<?> list) {
        swapCaptured(list);
    }

    private static <E> void swapCaptured(List<E> list) {
        if (list.size() < 2) return;
        int last = list.size() - 1;
        E first = list.get(0);
        list.set(0, list.get(last));
        list.set(last, first);
    }

    List<Integer> values = new ArrayList<>(List.of(1, 2, 3));
    swapEnds(values); // [3, 2, 1]

Для перестановки список должен поддерживать `set`. При добавлении нового `T` извне аргумент назначения должен принимать `T`, как в `List<? super T>`. Если API и возвращает элементы как `T`, и принимает произвольный входной `T` в тот же список, обе операции можно связать через `List<T>`. [JLS §5.1.10](https://docs.oracle.com/javase/specs/jls/se26/html/jls-5.html#jls-5.1.10)

## Q19. (!) Как дженерики работают с наследованием (инвариантность)?

Дженерики в Java **инвариантны**: `List<String>` **не является** подтипом `List<Object>`, хотя `String` — подтип `Object`. Иными словами, наследование элементов не переносится на коллекции.

```java
List<String> strings = new ArrayList<>();
List<Object> objects = strings;
```

**Почему это запрещено?** Если бы присваивание прошло, можно было бы испортить типобезопасность: через ссылку `List<Object>` положить в список `Integer`, а потом получить `ClassCastException` при чтении через исходную ссылку `List<String>`. Покажем эту дыру:

```java
List<String> strings = new ArrayList<>();
List<Object> objects = strings;    // если бы было можно...
objects.add(42);                   // добавили Integer в List<String>!
String s = strings.get(0);        // ClassCastException!
```

Для гибкости используются **wildcards** (см. [Java Collections](java-collections-interview.md)):

```java
List<String> strings = List.of("a", "b");

List<? extends Object> covariant = strings;     // OK — ковариантность
List<? super String> contravariant = strings;    // OK — контравариантность
```

## Q20. Что такое ковариантность, контравариантность и инвариантность?

Вариантность отвечает на вопрос: если `A` — подтип `B`, как соотносятся обёртки `F<A>` и `F<B>`? (Запись `A <: B` читается «`A` — подтип `B`».) Возможны три варианта:

| Свойство | Описание | Java Generics | Java Arrays |
|----------|----------|---------------|-------------|
| **Ковариантность** | Если `A <: B`, то `F<A> <: F<B>` (направление сохраняется) | `? extends T` | `String[] <: Object[]` |
| **Контравариантность** | Если `A <: B`, то `F<B> <: F<A>` (направление переворачивается) | `? super T` | Нет |
| **Инвариантность** | `F<A>` и `F<B>` не связаны вообще | `List<T>` | — |

```mermaid
flowchart TB
    A["Даны ссылки на списки Integers и Numbers"] --> B["Integer является подтипом Number"]
    B --> C["List&lt;Integer&gt; и List&lt;Number&gt;"]
    B --> D["List&lt;? extends Integer&gt; и List&lt;? extends Number&gt;"]
    B --> E["List&lt;? super Integer&gt; и List&lt;? super Number&gt;"]
    C --> F["В каком направлении допустимо присваивание в каждой паре?"]
    D --> F
    E --> F
```

**Массивы.** Ковариантность разрешает использовать `String[]` через ссылку `Object[]`. При записи JVM проверяет фактический тип элемента массива. В следующем примере запись выбрасывает `ArrayStoreException`:


    Object[] array = new String[3]; // OK — массивы ковариантны
    array[0] = 42; // Компилируется, но ArrayStoreException в runtime!

Между точными `List<Integer>` и `List<Number>` присваивание запрещено в обе стороны. Ссылку `List<? extends Integer>` можно присвоить переменной `List<? extends Number>`. Для нижних границ направление обратное: `List<? super Number>` можно присвоить переменной `List<? super Integer>`. Если список принимает любой `Number`, он принимает и `Integer`. [JLS §4.5.1](https://docs.oracle.com/javase/specs/jls/se26/html/jls-4.html#jls-4.5.1)

## Q21. (!) Что такое `Raw Type` и зачем избегать?

**Raw Type** – generic-класс, использованный без аргумента типа: `List` вместо `List<String>`. Это не то же самое, что `List<Object>` – через raw-ссылку исчезает гарантия о типе элементов, а некоторые операции сопровождаются unchecked-предупреждениями. Существует только ради совместимости с кодом, написанным до Java 5.

```java
List rawList = new ArrayList();
rawList.add("hello");
rawList.add(42);
String s = (String) rawList.get(1);

// Независимый фрагмент для проверки компиляции.
List<String> typedList = new ArrayList<>();
typedList.add("hello");
typedList.add(42);
```

В raw-примере второй элемент имеет тип `Integer`, поэтому приведение к `String` выбросит `ClassCastException`. В отдельном примере с `List<String>` ошибка обнаруживается уже при компиляции.


**Почему избегать raw types:**
1. Теряется типобезопасность — ошибки обнаруживаются только в runtime
2. Компилятор выдаёт предупреждения `unchecked`
3. Присваивание `List<String> list = rawList;` даёт unchecked conversion. Добавление `list.add(42)` через типизированную ссылку компилятор отвергнет. Старый raw-алиас всё ещё может изменить тот же список.

**Правило:** если тип не важен, используйте `<?>` вместо raw type: `List<?>` вместо `List`.

## Q22. Если при создании объекта не указан generic-тип, скомпилируется ли код?

Да, скомпилируется — но с **предупреждениями** (unchecked warnings), а не ошибками. Компилятор сознательно не запрещает raw types ради обратной совместимости с кодом до Java 5; предупреждение — его способ сказать «так делать нежелательно»:

```java
// javac -Xlint:unchecked, без -Werror.
List list = new ArrayList();
list.add("text");

List<String> typed = list;
String s = typed.get(0);
// При отдельном повторе: list.set(0, 42) перед чтением.
```

Присваивание raw-ссылки переменной `List<String>` даёт unchecked-предупреждение. В показанном запуске первый элемент действительно строка, поэтому чтение проходит.


Хотя обратная совместимость и стирание типов позволяют опускать параметры типа, это **плохая практика**. Всегда указывайте параметр типа или хотя бы `<?>`.

При замене первого элемента на `42` через raw-ссылку чтение как `String` выбросит `ClassCastException`. `-Xlint:unchecked` показывает детали unchecked-вызова и преобразования. `-Xlint:rawtypes` отдельно диагностирует использование raw-типа. `-Werror` прерывает сборку при выданных предупреждениях.

## Q23. (!) Что такое `Bridge Methods` и зачем они в дженериках?

**Bridge method** компилятор генерирует для диспетчеризации по стёртому дескриптору. В исходнике `@Override` корректен: после подстановки `MyDate` в `Comparable<MyDate>` параметр `compareTo` имеет тип `MyDate`. В JVM интерфейсный вызов использует дескриптор с `Object`.

```java
record MyDate(long epochDay) implements Comparable<MyDate> {
    @Override
    public int compareTo(MyDate other) {
        return Long.compare(epochDay, other.epochDay);
    }
}

Comparable<MyDate> earlier = new MyDate(10);
int result = earlier.compareTo(new MyDate(20));
```

После стирания `Comparable<T>` становится `Comparable` с методом `compareTo(Object)`. Но `MyDate` имеет `compareTo(MyDate)` — другая сигнатура! Компилятор генерирует **bridge-метод**:

```java
// Сгенерированный bridge method (synthetic)
public int compareTo(Object other) {
    return compareTo((MyDate) other); // делегирует к реальному методу
}
```

Вызов через интерфейс возвращает `-1`. `javap -c -v` показывает `invokeinterface Comparable.compareTo:(Ljava/lang/Object;)I` у вызывающего кода и `ACC_BRIDGE, ACC_SYNTHETIC` у моста. Тот же метод можно найти через рефлексию. Сравнивайте имя, тип параметра и `isBridge()`:

```java
for (Method m : MyDate.class.getDeclaredMethods()) {
    if (m.isBridge()) {
        System.out.println("Bridge: " + m);
        // Bridge: public int MyDate.compareTo(java.lang.Object)
    }
}
```

## Q24. Что такое `Heap Pollution`?

**Heap Pollution** (загрязнение кучи) — ситуация, когда переменная параметризованного типа ссылается на объект, который этому типу не соответствует: например, в `List<String>` реально лежит `Integer`. Из-за стирания JVM этого не замечает, и ошибка «всплывает» позже — `ClassCastException` при чтении, причём в месте, далёком от настоящей причины. Возникает при смешивании raw types и generic types.

```java
List<String> strings = new ArrayList<>();
List rawList = strings;
rawList.add(42);

String s = strings.get(0);
```

Загрязнение возможно и через массив varargs. Сначала сравним его с отдельным примером представления массива через `Arrays.asList`:

Представление массива само по себе не демонстрирует загрязнение. Изменения видны через обе ссылки.

```java
String[] names = {"Ana"};
List<String> aliases = Arrays.asList(names);
aliases.set(0, "Bo");
System.out.println(names[0]); // Bo
names[0] = "Cy";
System.out.println(aliases.get(0)); // Cy

Number[] numbers = new Integer[]{1};
List<Number> backed = Arrays.asList(numbers);
backed.set(0, 2.5); // ArrayStoreException: фактический массив имеет тип Integer[]
```

Загрязнение из Q25 устроено иначе. Фактический компонент `List[]` допускает запись `List.of(42)` через `Object[]`, а чтение элемента как `String` падает позднее. `@SafeVarargs` не меняет проверки JVM. Для передачи наружу представления массива нужно отдельно учитывать алиасы и контракт записи.

## Q25. Как работают дженерики с `varargs` (`T... args`)?

Varargs передаёт аргументы в массиве. Для нереифицируемого типа элемента компилятор не всегда может проверить безопасность массива, поэтому выдаёт предупреждение. Реальный компонент массива зависит от вызова и стирания границы `T`: это не обязательно `Object[]`.

```java
static <T> List<T> listOf(T... elements) {
    List<T> list = new ArrayList<>();
    for (T e : elements) {
        list.add(e);
    }
    return list;
}
```

**Когда безопасно** — `@SafeVarargs` подавляет предупреждение, если автор проверил, что метод не выполняет опасных операций с массивом:

```java
@SafeVarargs
static <T> List<T> safeListOf(T... elements) {
    return List.of(elements); // массив не утекает наружу
}
```

**Когда опасно** — массив с параметризованными элементами доступен через `Object[]`, и туда можно подложить список другого типа:

```java
static void unsafe(List<String>... lists) {
    Object[] array = lists;
    array[0] = List.of(42);
    String value = lists[0].get(0); // ClassCastException
}

unsafe(List.of("ok")); // падает на чтении значения как String
```

При вызове в fixed arity передаётся готовый массив. При varargs-вызове компилятор создаёт массив, и его компонент зависит от типа элемента, выведенного в этом месте. `@SafeVarargs` допустима на varargs-конструкторах, `static` и `final` varargs-методах, а с Java 9 и на `private` varargs-методах.

```java
static <T> T[] collect(T... values) {
    return values;
}

static <T> T[] wrap(T value) {
    return collect(value);
}

String[] direct = collect("a", "b"); // массив String[]
String[] indirect = wrap("a");       // отдельный запуск: ClassCastException
```

Внутри показанного `wrap` компилятор создаёт `Object[]`, поскольку у его `T` нет явной границы. Тип результата внешнего вызова выводится как `String[]`, поэтому исключение возникает на внешнем `checkcast`. При прямом вызове с двумя строками создаётся `String[]`. [JLS §15.12.4.2](https://docs.oracle.com/javase/specs/jls/se26/html/jls-15.html#jls-15.12.4.2)

## Q26. Как дженерики работают в статических методах и полях?

Параметр типа объявлен у класса и применяется при статической параметризации ссылки. В статическом контексте класса параметр этого класса использовать нельзя. Например, у `Box<String>` и `Box<Integer>` было бы одно общее статическое поле:

```java
public class Box<T> {
    private static T value;
    private static List<T> list;
}
```

**Статический метод**, наоборот, может быть generic — но он объявляет собственный параметр типа, не связанный с параметром класса. Этот `T` выводится заново на каждом вызове, поэтому проблемы «одно поле — разные типы» не возникает:

```java
public class Utils {
    // Свой параметр типа T, не связанный с классом
    public static <T> T firstElement(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }
}
```

## Q27. (!) Можно ли использовать примитивы как generic-тип?

В Java 26 аргумент типа должен быть ссылочным типом или wildcard. Примитивы `int` и `double` использовать на этой позиции нельзя. Поэтому вместо примитивов используют **классы-обёртки** (`Integer`, `Double`), а Java автоматически конвертирует туда-обратно (autoboxing):

```java
List<int> primitiveInts = new ArrayList<>();
List<Integer> ints = new ArrayList<>();

Map<String, double> primitiveMap = new HashMap<>();
Map<String, Double> map = new HashMap<>();
```

**Стоимость boxing.** boxing может добавлять аллокации, но создание новой обёртки на каждую операцию не гарантируется. Для boxing константных `int` из диапазона от −128 до 127 гарантирована идентичность объектов для одного значения. Фактическую стоимость проверяют на рабочей нагрузке. [JLS §5.1.7](https://docs.oracle.com/javase/specs/jls/se26/html/jls-5.html#jls-5.1.7) Для таких сценариев используйте специализированные API без боксинга:

```java
// JDK — примитивные стримы без боксинга
System.out.println(IntStream.range(0, 1000).sum()); // 499500
System.out.println(LongStream.of(1L, 2L, 3L).average().orElseThrow()); // 2.0

// Eclipse Collections, Trove — примитивные коллекции
// IntArrayList, LongHashSet и т.д.
```

Подробнее о примитивах и обёртках — в [вопросах по системе типов Java](java-types-interview.md).

У Project Valhalla есть отдельная работа по расширению дженериков. В Java SE 26 прямой аргумент-примитив в `List<int>` по-прежнему запрещён. [JLS §4.5.1](https://docs.oracle.com/javase/specs/jls/se26/html/jls-4.html#jls-4.5.1)

## Q28. Можно ли создать массив generic-типа (`new T[]`)?

**Нельзя:** `new T[]` не компилируется. Массив в runtime обязан знать тип своих элементов (он проверяет его при каждой записи), а `T` к этому моменту уже стёрт – JVM просто не знает, массив чего создавать. Вот объявление для проверки:

```java
class Box<T> {
    private T[] items = new T[10];
}
```

**Разбор примера**

```java
static <T> T[] createArray(IntFunction<T[]> factory, int size) {
    return factory.apply(size);
}

String[] names = createArray(String[]::new, 10);
```

Переданный конструктор создаёт массив нужного класса. Если API принимает `Class<T>`, отдельно проверьте, что это токен ссылочного типа.

```java
static <T> T[] createArray(Class<T> type, int size) {
    if (type.isPrimitive()) {
        throw new IllegalArgumentException("Reference component type required");
    }
    // Array.newInstance использует именно переданный ссылочный компонент.
    @SuppressWarnings("unchecked")
    T[] result = (T[]) java.lang.reflect.Array.newInstance(type, size);
    return result;
}

String[] strings = createArray(String.class, 10);
// Отдельный вызов: createArray(int.class, 10) даёт IllegalArgumentException.
```

`int.class` имеет статический тип `Class<Integer>`. Без проверки рефлексия создала бы `int[]`, и приведение к стёртому `Object[]` упало бы внутри метода. Приведение `(T[]) new Object[n]` тоже не меняет фактический класс массива. При неограниченном `T` ошибка может возникнуть у клиента, получающего `String[]`. При `T extends Number` к `Number[]` приводят уже внутри реализации. Если массив не входит в контракт, достаточно `List<T>`.

## Q29. Почему нельзя создать `List<String>[]`?

Тут сталкиваются два несовместимых свойства. Массивы ковариантны и **проверяют** тип элемента в runtime (reifiable). А `List<String>` после стирания — просто `List` (non-reifiable), runtime-проверке его не подвергнуть. Разреши Java создавать `List<String>[]` — массив проверял бы лишь «это `List`?», пропуская подмену `List<Integer>`, и type-safety бы рухнула:

```java
List<String>[] stringLists = new List<String>[1];
Object[] objects = stringLists;
objects[0] = List.of(42);
String value = stringLists[0].get(0);
```

Первая строка запрещена. Если бы она была разрешена, ссылка `Object[]` позволила бы записать `List<Integer>` в массив с ожидаемыми элементами `List<String>`. При чтении значения как `String` это привело бы к `ClassCastException`.


**Решение:** используйте `List<List<String>>` вместо массива списков:

```java
List<List<String>> listOfLists = new ArrayList<>(); // безопасно
```

Массив `List<?>[]` создать можно, поскольку тип элемента реифицируем. Разные параметризации допустимы, но общего обещания о типе содержимого нет.

```java
List<?>[] lists = new List<?>[2];
lists[0] = List.of("Ana");
lists[1] = List.of(42);
Object value = lists[1].get(0);
```

## Q30. Как получить `Class<T>` для generic-типа в runtime?

Выберите, какие сведения о типе передать репозиторию при создании, чтобы один и тот же код мог читать одиночный объект и список объектов. JSON не содержит имён Java-классов.

```java
record User(String name) {}

String oneJson = """
    {"name":"Ana"}
    """;
String manyJson = """
    [{"name":"Ana"},{"name":"Bo"}]
    """;
// Repository<T>.deserialize(String json) возвращает T.
// Какие данные о типе нужны для Repository<User> и Repository<List<User>>?
```

**Отдельный класс.** `Class<User>` можно передать обычным аргументом. В Jackson 2.20.0 вызов `readValue` для строки объявляет checked-исключение.

```java
record User(String name) {}

record Repository<T>(ObjectMapper mapper, Class<T> entityClass) {
    T deserialize(String json) throws JsonProcessingException {
        return mapper.readValue(json, entityClass);
    }
}

var mapper = new ObjectMapper();
var repo = new Repository<>(mapper, User.class);
User user = repo.deserialize("{\"name\":\"Ana\"}");
```

**Вложенный тип.** `List<User>` описывает `ParameterizedType`, который нельзя привести к `Class<List<User>>`. Jackson принимает `TypeReference<List<User>>`, а Spring для типизированного вызова принимает `ParameterizedTypeReference<List<User>>` (Q33).

```java
String manyJson = "[{\"name\":\"Ana\"},{\"name\":\"Bo\"}]";
var token = new TypeReference<List<User>>() {};
Type listType = token.getType();
System.out.println(listType instanceof ParameterizedType); // true
List<User> users = mapper.readValue(manyJson, token);

// RestTemplate: тип ответа передаётся явно
List<User> remoteUsers = restTemplate.exchange(url, HttpMethod.GET, null,
    new ParameterizedTypeReference<List<User>>() {}).getBody();
```

Метаданные класса `UserRepository extends AbstractRepository<User>` содержат `User.class` в первом аргументе прямого generic-суперкласса. Если `AuditedUserRepository extends UserRepository`, его прямой суперкласс представлен обычным `Class`. Если прямой аргумент равен `List<User>`, он представлен `ParameterizedType`. Алгоритм, который без проверки приводит прямой суперкласс к `ParameterizedType`, а его первый аргумент к `Class`, не обслуживает эти два случая. Явный токен снимает зависимость от формы иерархии.

## Q31. Что такое `@SuppressWarnings("unchecked")` и когда использовать?

`@SuppressWarnings("unchecked")` глушит предупреждение компилятора о приведении, корректность которого он проверить не может (из-за стирания типов). Аннотация не делает каст безопасным — она лишь говорит «я, автор, отвечаю за корректность здесь». Поэтому применять её нужно прицельно и с обоснованием.

```java
List<String> unsuppressed = (List<String>) someObject;

@SuppressWarnings("unchecked")
List<String> list = (List<String>) someObject;
```

Подавляйте предупреждение локально, когда инвариант можно сформулировать и проверить. Сам переход от raw API или сам вызов десериализатора о соблюдении инварианта ничего не говорит.

Если результат должен иметь один ссылочный runtime-класс, вызов `targetClass.cast(result)` проверяет его без unchecked cast. Для списка с известным типом элементов можно проверить вход и сформировать отдельную копию.

```java
static <T> List<T> copyChecked(List<?> source, Class<T> type) {
    List<T> result = new ArrayList<>(source.size());
    for (Object item : source) {
        result.add(type.cast(item)); // null сохраняется
    }
    return result;
}
```

Несовместимый ненулевой элемент приводит к `ClassCastException`. Изменение исходного списка через старый raw-алиас после копирования не подменяет элементы копии. Гарантия относится к классу каждого элемента, а не к вложенной параметризации, мутабельности самого элемента или конкурентному изменению списка при обходе. Пример локального подавления с проверкой фактического класса массива приведён в Q28.

## Q32. Как записать и прочитать `Wrapper<User>`, восстановив тип поля `data`?

<a id="q32-как-сериализовать-объекты-с-generic-полями"></a>

**Исходная модель и задача**

```java
class Wrapper<T> {
    public T data;
    public String metadata;
}

record User(String name) {}

Wrapper<User> original = new Wrapper<>();
original.data = new User("Ana");
original.metadata = "import";

// Запишите original как JSON и прочитайте его обратно.
// Десериализованное data должно быть экземпляром User.
// Jackson 2.20.0, стандартное отображение свойств, без имён Java-типов в JSON.
```

**Разбор примера**

У стандартного `ObjectMapper` для показанной модели `writeValueAsString` сериализует поля обёртки и фактический объект `User`. Получается JSON `{"data":{"name":"Ana"},"metadata":"import"}`, если показать свойства в порядке `data`, затем `metadata`. Выбор сериализатора зависит от модели и настройки mapper, например от явного статического типа или пользовательского сериализатора.

```java
var mapper = new ObjectMapper();
String json = mapper.writeValueAsString(original);
Wrapper<User> restored = mapper.readValue(json,
    new TypeReference<Wrapper<User>>() {});

System.out.println(restored.data.name()); // Ana
System.out.println(restored.metadata);    // import

Wrapper<?> raw = mapper.readValue(json, Wrapper.class);
System.out.println(raw.data.getClass());  // class java.util.LinkedHashMap
```

Фрагмент с Jackson выполняется в методе с `throws JsonProcessingException` или обработкой этого исключения. Тип локальной переменной слева не передаётся mapper. Один `Wrapper.class` оставляет параметр `T` без подстановки, а один `User.class` запросил бы объект пользователя в корне JSON. Для абстрактного `User` отдельно нужен контракт выбора конкретного подтипа.

**Gson 2.14.0.** Тот же сценарий с другим mapper.

```java
var gson = new Gson();
String gsonJson = gson.toJson(original);
Type type = new TypeToken<Wrapper<User>>() {}.getType();
Wrapper<User> gsonRestored = gson.fromJson(gsonJson, type);
System.out.println(gsonRestored.data.name()); // Ana
```

Обе библиотеки принимают описание полной параметризации через super type token (Q33). [Jackson ObjectMapper](https://github.com/FasterXML/jackson-databind/blob/jackson-databind-2.20.0/src/main/java/com/fasterxml/jackson/databind/ObjectMapper.java) · [Gson TypeToken](https://github.com/google/gson/blob/gson-parent-2.14.0/gson/src/main/java/com/google/gson/reflect/TypeToken.java)

## Q33. (!) Что такое `Super Type Token` и как это используется?

**Super Type Token** передаёт параметризованный тип в runtime через метаданные объявления. У анонимного подкласса `new TypeReference<Map<String, List<Integer>>>() {}` его generic-суперкласс содержит и тип ключей, и вложенный тип значений. Это один из способов сохранить необходимый `Type` (см. Q8 об объявлениях полей и методов).

```java
String json = "{\"group\":[1,2,3]}";
Map<String, List<Integer>> result;
// Jackson 2.20.0, стандартный ObjectMapper.
// Заполните result данными из json, сохранив тип элементов списка.
```

**Разбор примера**

```java
// Абстрактный Super Type Token
public abstract class TypeReference<T> {
    private final Type type;

    protected TypeReference() {
        Type superClass = getClass().getGenericSuperclass();
        this.type = ((ParameterizedType) superClass).getActualTypeArguments()[0];
    }

    public Type getType() { return type; }
}

// Использование — создаём анонимный подкласс (фиксирует тип)
TypeReference<Map<String, List<Integer>>> ref = new TypeReference<>() {};
System.out.println(ref.getType());
// java.util.Map<java.lang.String, java.util.List<java.lang.Integer>>
```

Минимальный учебный `TypeReference` выше рассчитан на прямой параметризованный подкласс. Для JSON используйте библиотечный токен. В Jackson 2.20.0 такой вызов в методе с `throws JsonProcessingException` восстанавливает и карту, и список чисел.

```java
var mapper = new ObjectMapper();
Map<String, List<Integer>> result = mapper.readValue(json,
    new com.fasterxml.jackson.core.type.TypeReference<Map<String, List<Integer>>>() {});
System.out.println(result.get("group").get(0).getClass()); // class java.lang.Integer
```

Если внутри generic-метода создать Jackson-токен `new TypeReference<List<T>>() {}`, его метаданные содержат переменную типа `T`, а не аргумент конкретного вызова. Gson 2.14.0 по умолчанию отклоняет такой `new TypeToken<List<T>>() {}` с `IllegalArgumentException`. Конкретный токен можно передать с места вызова, где известен `User`, или собрать тип из `User.class` через `TypeFactory.constructCollectionType` в Jackson либо `TypeToken.getParameterized` в Gson. [Jackson TypeReference](https://github.com/FasterXML/jackson-core/blob/jackson-core-2.20.0/src/main/java/com/fasterxml/jackson/core/type/TypeReference.java) · [Gson TypeToken](https://github.com/google/gson/blob/gson-parent-2.14.0/gson/src/main/java/com/google/gson/reflect/TypeToken.java)

**Где используется:**
- **Jackson:** `new TypeReference<List<User>>() {}` для десериализации
- **Spring:** `new ParameterizedTypeReference<List<User>>() {}` в `RestTemplate` и `WebClient`
- **Guava:** `TypeToken<List<String>>` для работы с generic-типами

Паттерн впервые описан Нилом Гафтером (Neal Gafter) и стал стандартным подходом в Java-экосистеме. Подробнее — [Super Type Tokens — Baeldung](https://www.baeldung.com/java-super-type-tokens).

## Q34. Дженерики и `instanceof` — какие проверки допустимы?

Для ссылки типа `Object` проверка `instanceof List<String>` запрещена: в runtime нельзя отличить `List<String>` от `List<Integer>`. Можно проверить реифицируемый тип, например `List<?>`, raw `List` или конкретный класс. Начиная с Java 16 проверка нереифицируемого типа допустима в отдельных случаях, когда статический тип выражения уже делает приведение безопасным; она не проверяет тип элементов в runtime.

```java
// Java 26. Каждую проверку оцениваем независимо.
Object obj = new ArrayList<String>();

if (obj instanceof List<String>) { }

if (obj instanceof List<?>) { }
if (obj instanceof List) { }
if (obj instanceof ArrayList<?>) { }

if (obj instanceof List<?> list) {
    System.out.println(list.size());
}

List<Integer> integers = new ArrayList<>();
boolean arrayList = integers instanceof ArrayList<Integer>;
```

Если нужно проверить тип самих элементов, обходите список явно. В этом примере любой несовместимый элемент или `null` отклоняет весь вход:

```java
public static <T> List<T> checkedList(List<?> raw, Class<T> type) {
    List<T> result = new ArrayList<>();
    for (Object item : raw) {
        if (!type.isInstance(item)) {
            throw new IllegalArgumentException("Unexpected element: " + item);
        }
        result.add(type.cast(item));
    }
    return result;
}
// checkedList(List.of("x", 42), String.class) выбрасывает IllegalArgumentException.
```

Проверка `integers instanceof ArrayList<Integer>` из первой вставки допустима с Java 16. У выражения уже есть статический тип `List<Integer>`, поэтому в рантайме достаточно проверить класс `ArrayList`. [JLS §15.20.2](https://docs.oracle.com/javase/specs/jls/se26/html/jls-15.html#jls-15.20.2)

`Collections.checkedList` проверяет новые записи через обёртку. Уже находящиеся в исходном списке значения она не проверяет. Записи по старому алиасу в обход обёртки также не проверяются.

## Q35. Как `var` с Java 10 влияет на типы дженериков?

`var` выводит статический тип локальной переменной из инициализатора. Он сохраняет параметры дженерика при проверке компилятором.

**Java 10 — `var` (вывод типа локальной переменной):**

```java
var list = new ArrayList<String>();
var map = Map.of("key", 1);
```

В первом объявлении тип переменной — `ArrayList<String>`, во втором — `Map<String, Integer>`. `var` фиксирует статический тип по выражению справа.


`var list = new ArrayList<>()` выводит `ArrayList<Object>`: у diamond здесь нет целевого типа вроде `List<String>`. Если у инициализатора есть захваченная переменная типа, как у `source` типа `List<? extends Number>` в `var alias = source`, правило для `var` применяет восходящую проекцию. В этом примере `alias` имеет тип `List<? extends Number>`. `var` применим к локальным переменным, а с Java 11 допускается в списке параметров лямбды, например `(var name) -> name.length()` в контексте `ToIntFunction<String>`. Для поля, параметра метода или возвращаемого типа `var` не подходит. [JLS §14.4.1](https://docs.oracle.com/javase/specs/jls/se26/html/jls-14.html#jls-14.4.1)

Отдельное изменение Java 17: sealed-иерархию можно сочетать с параметрами типов. `sealed` ограничивает набор реализаций, а `T` связывает успешный результат с типом значения.

```java
sealed interface Result<T> permits Success, Failure {}
record Success<T>(T value) implements Result<T> {}
record Failure<T>(String message) implements Result<T> {}

Result<String> result = new Success<>("Ana");
```

## Q36. (!) В чём разница между `? extends T` и `? super T`? Когда что выбирать?

`? extends T` (upper bounded) — «тип `T` или его подтип», из такой коллекции безопасно читать. `? super T` (lower bounded) — «тип `T` или его супертип», в такую коллекцию безопасно писать. Выбор между ними определяет принцип **PECS** (`Producer Extends, Consumer Super`): смотрите, чем коллекция является для вашего метода — источником (читаем → extends) или приёмником (пишем → super).

```java
// Назначение содержит три элемента и поддерживает замену через set.
List<Number> dest = new ArrayList<>(List.of(0, 0, 0));
List<Integer> src = List.of(1, 2, 3);
Collections.copy(dest, src);
```

В сигнатуре `copy(List<? super T> dest, List<? extends T> src)` источник выдаёт значения, а назначение принимает их. В примере `dest` уже содержит три элемента и поддерживает `set`, поэтому после вызова он содержит `[1, 2, 3]`. Если заменить его на `new ArrayList<Number>(3)` с ёмкостью 3 и размером 0, вызов по-прежнему скомпилируется, но выбросит `IndexOutOfBoundsException`. `copy` заменяет существующие элементы без расширения списка. Если задача состоит в дописывании, нужен `dest.addAll(src)` для назначения с поддержкой `addAll` либо цикл с `add` для назначения с поддержкой `add`. [Collections.copy](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/Collections.html#copy(java.util.List,java.util.List))

```java
// ? extends T — из этой коллекции ЧИТАЕМ (producer)
static double sumNumbers(List<? extends Number> list) {
    double sum = 0;
    for (Number n : list) sum += n.doubleValue(); // OK — читаем как Number
    // list.add(1.0); // ОШИБКА — нельзя добавить (неизвестен конкретный тип)
    return sum;
}
// Работает с List<Integer>, List<Double>, List<Number> и т.д.

// ? super T — в эту коллекцию ПИШЕМ (consumer)
static void addNumbers(List<? super Integer> list) {
    list.add(1);       // OK — Integer подходит для любого супертипа Integer
    list.add(2);       // OK
    // Integer n = list.get(0); // ОШИБКА — возвращает Object, не Integer
}
// Работает с List<Integer>, List<Number>, List<Object>
```

**Правило PECS на примере стека.** `ArrayDeque` в этой реализации не принимает `null`.

```java
class Stack<E> {
    private final Deque<E> elements = new ArrayDeque<>();

    void pushAll(Iterable<? extends E> source) {
        for (E element : source) {
            elements.push(element);
        }
    }

    void popAll(Collection<? super E> destination) {
        while (!elements.isEmpty()) {
            destination.add(elements.pop());
        }
    }
}

Stack<Number> stack = new Stack<>();
stack.pushAll(List.of(1, 2, 3));
Collection<Object> dest = new ArrayList<>();
stack.popAll(dest);
System.out.println(dest); // [3, 2, 1]
```

Назначение должно принимать все переданные элементы. При отказе `add` текущее значение уже удалено из стека вызовом `pop()`, а предыдущие добавления не откатываются.

## Q37. (!) Как работает `Type Erasure` на практике и какие проблемы создаёт?

При `Type Erasure` параметр типа отображается в стирание первой границы либо в `Object`, если явной границы нет. Generic-метаданные объявления могут сохраниться отдельно от дескриптора (Q8).

```java
public class Pair<A, B> {
    private A first;
    private B second;
    public Pair(A first, B second) { this.first = first; this.second = second; }
    public A getFirst() { return first; }
}
```

После стирания поля, параметры конструктора и результат `getFirst()` имеют тип `Object`. Если вызывающий код использует `Pair<String, Integer>`, компилятор добавляет приведение результата к `String` там, где это нужно.


**Практические последствия стирания:**

```java
// 1. Тип элементов нельзя проверить через instanceof в runtime
Object value = List.of("a");
if (value instanceof List<?>) { }      // OK: проверяется только List
// if (value instanceof List<String>) { } // Ошибка: тип элементов не проверяется

// 2. Перегрузка по generic не работает — обе сигнатуры одинаковы после стирания
void process(List<String> list) { }
void process(List<Integer> list) { } // ОШИБКА КОМПИЛЯЦИИ — erasure collision!

// 3. Нельзя создать массив generic-типа
T[] arr = new T[10]; // ОШИБКА — обходной путь через рефлексию

// 4. Исключения нельзя параметризовать
// Само объявление generic-подкласса Throwable запрещено.
// class MyException<T> extends Exception { }

// Получение типа в runtime — через Class<T>
class TypeSafeContainer<T> {
    private final Class<T> type;

    TypeSafeContainer(Class<T> type) { this.type = type; }

    T getValue(Object raw) {
        return type.cast(raw); // безопасный каст с проверкой
    }
}

TypeSafeContainer<String> c = new TypeSafeContainer<>(String.class);
System.out.println(c.getValue("Ana")); // Ana
// Отдельный вызов: c.getValue(42) сразу выбрасывает ClassCastException.
```

## Q38. Что такое generic-методы и как компилятор выводит тип?

Generic-метод объявляет собственные параметры типа (в `<>` перед возвращаемым типом), независимые от класса-контейнера. На каждом вызове компилятор выводит их заново через **type inference** — по типам аргументов и по целевому типу (тип переменной слева, ожидаемый тип параметра). Поэтому явно писать `<...>` почти никогда не нужно.

```java
class CollectionExamples {
    public static <T extends Comparable<? super T>> T max(List<T> list) {
        return list.stream().max(Comparator.naturalOrder()).orElseThrow();
    }

    public static <K, V> Map<V, K> invertMap(Map<K, V> original) {
        Map<V, K> result = new HashMap<>();
        original.forEach((k, v) -> result.put(v, k));
        return result;
    }
}

String maxStr = CollectionExamples.max(List.of("apple", "mango", "banana"));
Integer maxInt = CollectionExamples.max(List.of(3, 1, 4, 1, 5));

List<String> empty = Collections.<String>emptyList();
```

`max` ожидает непустой список без `null`. Для пустого потока `orElseThrow()` выбрасывает `NoSuchElementException`.

**Type inference (вывод типа):**
```java
// Diamond с типом назначения доступен с Java 7
List<String> list = new ArrayList<>(); // T выводится из List<String>

// Stream и вывод типов в цепочке доступны с Java 8; List.of требует Java 9+
Map<String, List<Integer>> complex = Stream.of("a", "b")
    .collect(Collectors.toMap(
        s -> s,
        s -> List.of(s.length()) // компилятор выводит List<Integer>
    ));

// Stream.toList() доступен с Java 16
List<Object> mixed = Stream.of("str", 42)
    .<Object>map(x -> x) // тип элемента следующего Stream теперь Object
    .toList();
```

Смешанные аргументы `Stream.of("str", 42)` сами по себе допустимы. Явный аргумент типа у `map` фиксирует `Stream<Object>` перед вызовом `toList()`, чтобы результат имел тип `List<Object>`.

## Q39. Что такое `Comparable<T>` vs `Comparator<T>` с точки зрения дженериков?

Оба задают порядок сравнения, но с разных сторон. `Comparable<T>` — «внутренний» естественный порядок: класс сам реализует его и знает, как сравнить себя с объектом допустимого типа (`compareTo`). `Comparator<T>` — «внешняя» сменная стратегия: отдельный объект, который сравнивает два чужих объекта (`compare`) и которых для одного типа может быть много. У `Comparable<T>` параметр `T` задаёт тип аргумента `compareTo`. Им может быть супертип класса-реализации. У `Comparator<T>` параметр задаёт тип обоих аргументов `compare`. [Comparable](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/Comparable.html)

```java
record Version(int major, int minor, int patch) {}

List<Version> versions = List.of(
    new Version(2, 1, 0), new Version(1, 5, 0), new Version(2, 0, 3)
);
// Два независимых запуска, каждый сортирует изменяемую копию versions.
// 1. Можно дополнить объявление Version. Задайте естественный порядок
//    по major, затем minor, затем patch. Все три ключа по возрастанию.
// 2. Version оставляем как показано. Только для отчёта сортируем
//    по major по возрастанию, при равенстве по minor по убыванию.
// Как задать оба порядка и какие последовательности получатся?
```

**Разбор примера**

В первом запуске дополните объявление `Version` естественным порядком. В этом запуске исходный список создаётся уже с дополненным типом.

```java
record Version(int major, int minor, int patch) implements Comparable<Version> {
    @Override
    public int compareTo(Version other) {
        return Comparator.comparingInt(Version::major)
            .thenComparingInt(Version::minor)
            .thenComparingInt(Version::patch)
            .compare(this, other);
    }
}

List<Version> versions = List.of(
    new Version(2, 1, 0), new Version(1, 5, 0), new Version(2, 0, 3)
);
List<Version> natural = new ArrayList<>(versions);
natural.sort(null);
```

Результат по возрастанию: `1.5.0, 2.0.3, 2.1.0`. Во втором запуске используйте исходный `record Version` и исходный список из условия.

```java
Comparator<Version> byMinorDescending =
    Comparator.comparingInt(Version::minor).reversed();
Comparator<Version> forReport =
    Comparator.comparingInt(Version::major).thenComparing(byMinorDescending);

List<Version> report = new ArrayList<>(versions);
report.sort(forReport);
```

`forReport` даёт `1.5.0, 2.1.0, 2.0.3`. При равных `major` и `minor` стабильная сортировка сохраняет порядок этих элементов из списка. Вызов `sort(null)` на изменяемой копии показанного списка с исходным `record` выбрасывает `ClassCastException`.

```java
static <T extends Comparable<T>> T min(T a, T b) {
    return a.compareTo(b) <= 0 ? a : b;
}

static <T extends Comparable<? super T>> void sortByNaturalOrder(List<T> list) {
    list.sort(Comparator.naturalOrder());
}

class Parent implements Comparable<Parent> {
    private final int rank;

    Parent(int rank) { this.rank = rank; }

    @Override
    public int compareTo(Parent other) {
        return Integer.compare(rank, other.rank);
    }
}

final class Child extends Parent {
    Child(int rank) { super(rank); }
}

List<Child> children = new ArrayList<>(List.of(new Child(2), new Child(1)));
sortByNaturalOrder(children);
```

`Child` наследует `Comparable<Parent>`. Граница `Comparable<? super T>` принимает такой тип, поскольку метод `compareTo(Parent)` принимает и `Child`. [List.sort](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/List.html#sort(java.util.Comparator))

**Ключевая разница с generic-точки зрения:**

| Аспект | `Comparable<T>` | `Comparator<T>` |
|---|---|---|
| Тип | Интерфейс в `java.lang` | Функциональный интерфейс в `java.util` |
| Параметр | `T` — тип аргумента `compareTo` | `T` — тип сравниваемых объектов |
| Метод | `int compareTo(T o)` | `int compare(T o1, T o2)` |
| Цепочки | Нет | `thenComparing`, `reversed`, `nullsFirst` |
| Лямбды | Да, один аргумент. Например, `Comparable<String> c = "x"::compareTo` | Да, два аргумента. Например, `Comparator<String> c = String::compareTo` |

## Q40. Что такое wildcards (`?`) и когда использовать unbounded `<?>`?

`Unbounded wildcard` `<?>` означает «список чего угодно» (формально — `? extends Object`). Берите его, когда тип элементов вам безразличен:
- метод работает с коллекцией любого типа;
- он трогает только API самого контейнера (`size`, `isEmpty`), а элементы читает максимум как `Object`.

Бонус по сравнению с `List<Object>`: `<?>` принимает `List<String>`, `List<Integer>` и любой другой, тогда как `List<Object>` из-за инвариантности (Q19) — только буквально `List<Object>`.

```java
static void printAll(List<?> list) {
    for (Object obj : list) {
        System.out.println(obj);
    }
}

printAll(List.of(1, 2, 3));
printAll(List.of("a", "b"));
printAll(List.of(1.0, 2.0));

// Пустой список даёт true, любое значение null даёт false.
// Иначе сравниваем точные runtime-классы всех элементов.
static boolean isHomogeneous(List<?> list) {
    if (list.isEmpty()) return true;
    Object first = list.get(0);
    if (first == null) return false;

    Class<?> type = first.getClass();
    return list.stream().allMatch(element -> element != null
        && element.getClass() == type);
}

List<Integer> ints = List.of(1, 2, 3);
List<?> wild = ints;

// Независимая строка для проверки компиляции:
// List<Object> objs = ints;
```

**Сравнение трёх форм wildcards:**

```java
// 1. <?> – unbounded: читать как Object, нельзя добавить произвольный ненулевой объект
void print(List<?> list) { list.forEach(System.out::println); }

// 2. <? extends T> – upper bounded: читать как T, нельзя добавить произвольное ненулевое значение
double sum(List<? extends Number> list) {
    return list.stream().mapToDouble(Number::doubleValue).sum();
}

// 3. <? super T> — lower bounded: добавлять T, читать только как Object (Consumer Super)
void fill(List<? super Integer> list, int count) {
    for (int i = 0; i < count; i++) list.add(i);
}
```

При поддержке изменения списка можно удалять элементы или переставлять их с захватом типа (Q18). `isHomogeneous` сравнивает runtime-классы элементов и не восстанавливает generic-аргумент списка.

---

## See also

- [Java Collections](java-collections-interview.md) — коллекции активно используют дженерики (`List<T>`, `Map<K,V>`)
- [OOP & Java](java-oop-interview.md) — полиморфизм и наследование в контексте дженериков, ковариантность
- [Java Core](java-core-interview.md) — основы Java, система типов, `Reflection API` и дженерики
- [Java 8+](java-8-interview.md) — улучшения вывода типов в Java 8, `var` в Java 10
- [Система типов Java](java-types-interview.md) — примитивы, обёртки, приведение типов
- [Java Concurrency](java-concurrency-interview.md) — `Future<T>`, `CompletableFuture<T>`, generic thread-safe типы
- [Java Stream API](java-stream-interview.md) — `Stream<T>`, `Collector<T,A,R>` как примеры generic API
- [Java Serialization](java-serialization-interview.md) — сериализация объектов с generic-полями
- [Java 17-21](java-17-21-interview.md) — `sealed interface Result<T>`, паттерн-матчинг с дженериками
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — Generic Factory, Repository<T>, паттерны с дженериками

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
