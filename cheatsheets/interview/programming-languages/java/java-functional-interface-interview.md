---
title: "Вопросы на собеседовании: Функциональные интерфейсы Java"
description: "Функциональные интерфейсы Java 8+: @FunctionalInterface, Function, Predicate, Consumer, Supplier, method references, compose/andThen"
tags:
  - interview
  - programming-languages
  - java-functional-interface-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Functional Interfaces"
prerequisites: []
next: []
updated: 2026-11-08
---
# Вопросы на собеседовании: Функциональные интерфейсы Java

Функциональные интерфейсы — основа лямбда-выражений и Stream API в Java 8+. Функциональный интерфейс задаёт единый абстрактный контракт (SAM); правила подсчёта методов и ограничения разобраны в Q1. На собеседованиях проверяют знание встроенных интерфейсов, method references, compose/andThen и разницы между похожими типами.

Дата последнего обновления: 2026-11-08

## Полезные ссылки

### Официальная документация

- [java.util.function Package](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/function/package-summary.html) — основные стандартные функциональные интерфейсы
- [Baeldung: Functional Interfaces](https://www.baeldung.com/java-8-functional-interfaces) — руководство с примерами

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. (!) Что такое функциональный интерфейс?](#q1--что-такое-функциональный-интерфейс)
- [Q2. Зачем нужна аннотация @FunctionalInterface?](#q2-зачем-нужна-аннотация-functionalinterface)
- [Q3. Чем лямбда отличается от анонимного класса?](#q3-чем-лямбда-отличается-от-анонимного-класса)

**Встроенные интерфейсы**
- [Q4. (!) Какие основные функциональные интерфейсы есть в java.util.function?](#q4--какие-основные-функциональные-интерфейсы-есть-в-javautilfunction)
- [Q5. Чем Consumer отличается от Supplier?](#q5-чем-consumer-отличается-от-supplier)
- [Q6. Чем Function отличается от UnaryOperator?](#q6-чем-function-отличается-от-unaryoperator)
- [Q7. Чем Runnable отличается от Callable и Supplier?](#q7-чем-runnable-отличается-от-callable-и-supplier)

**Method References**
- [Q8. (!) Какие 4 вида method references существуют?](#q8--какие-4-вида-method-references-существуют)

**Композиция**
- [Q9. (!) Как работают compose() и andThen() в Function?](#q9--как-работают-compose-и-andthen-в-function)
- [Q10. Как работают and(), or(), negate() в Predicate?](#q10-как-работают-and-or-negate-в-predicate)

**Дополнительно**
- [Q11. Что такое примитивные специализации функциональных интерфейсов?](#q11-что-такое-примитивные-специализации-функциональных-интерфейсов)
- [Q12. Что значит effectively final для переменных в лямбде?](#q12-что-значит-effectively-final-для-переменных-в-лямбде)
- [Q13. Можно ли выбросить checked exception из лямбды?](#q13-можно-ли-выбросить-checked-exception-из-лямбды)
- [Q14. Как создать собственный функциональный интерфейс?](#q14-как-создать-собственный-функциональный-интерфейс)

---

## Q1. (!) Что такое функциональный интерфейс?

**Функциональный интерфейс** задаёт единый абстрактный контракт (Single Abstract Method, SAM). В Java SE 21 такой интерфейс не должен быть объявлен `sealed`. Обычно контракт представлен одним абстрактным методом. Несколько унаследованных объявлений тоже могут образовать один контракт, если их сигнатуры и возвращаемые типы совместимы по правилам JLS §9.8.

Лямбда реализует этот контракт, когда её параметры и результат совместимы с целевым функциональным типом. Отдельное ограничение: обобщённый метод вида `<T> T transform(T value)` нельзя реализовать лямбдой. Это отличается от метода `T transform(T value)` в интерфейсе `Transformer<T>`: во втором случае параметризован интерфейс, а не сам метод.

При этом интерфейс может содержать сколько угодно `default` и `static` методов — у них есть реализация, поэтому абстрактными они не считаются и контракт не нарушают.

```java
@FunctionalInterface
public interface Transformer<T> {
    T transform(T input);

    default Transformer<T> andThen(Transformer<T> after) {
        return t -> after.transform(this.transform(t));
    }
}
```

Функциональный интерфейс можно реализовать лямбдой:
```java
Transformer<String> toUpper = s -> s.toUpperCase();
Transformer<String> ref = String::toUpperCase;  // method reference
```

**Граничный случай:** методы, переопределяющие публичные методы `Object` (`equals`, `hashCode`, `toString`), для SAM-проверки за абстрактные не считаются — их можно объявлять в интерфейсе, не теряя функциональности. Поэтому, например, `Comparator<T>` остаётся функциональным, хотя объявляет `equals`.

---

## Q2. Зачем нужна аннотация @FunctionalInterface?

`@FunctionalInterface` документирует намерение автора и заставляет компилятор проверить, что интерфейс функциональный. При нарушении SAM-контракта ошибка компиляции возникает на объявлении интерфейса, даже если его ещё не используют с лямбдой. Правила подсчёта методов с учётом наследования и методов `Object` разобраны в Q1.

```java
@FunctionalInterface
public interface TwoActions {
    void first();
    void second();
}
```

В `TwoActions` компилятор отклонит аннотированное объявление: `first()` и `second()` задают два разных абстрактных контракта.

**Зачем она нужна:**
- **Защищает от случайной поломки.** Кто-то добавит второй абстрактный метод — и сборка упадёт сразу на интерфейсе. Без аннотации ошибка всплыла бы позже и в чужом коде: «лямбда больше не подходит».
- **Документирует контракт.** Явно говорит читателю и IDE, что интерфейс рассчитан на лямбды и method references.
- Инструменты разработки могут использовать аннотацию для подсказок; конкретное поведение зависит от IDE.

**Важно:** технически аннотация не обязательна — интерфейс с одним абстрактным методом работает как функциональный и без неё (так, `Runnable` существовал задолго до Java 8). Но для собственных SAM-интерфейсов её полезно ставить, чтобы компилятор сразу сообщал о нарушении контракта.

---

## Q3. Чем лямбда отличается от анонимного класса?

Лямбда и анонимный класс различаются прежде всего правилами языка, а не размером записи. Лямбда реализует функциональный тип и сохраняет смысл `this` из окружающего контекста. В методах анонимного класса `this` указывает на созданный анонимный объект.

| Свойство | Лямбда | Анонимный класс |
|---|---|---|
| `this` | Тот же смысл, что в окружающем коде | Анонимный объект |
| Собственные поля | Не объявляются | Могут объявляться |
| Целевой тип | Функциональный тип | Допустимый для анонимного наследования класс или интерфейс |
| Объект при вычислении выражения | Возможен новый или уже существующий объект | Выражение `new` создаёт новый объект |

В статическом контексте `this` недоступен, в том числе внутри лямбды. В экземплярном методе различие видно так:

```java
class Outer {
    void demo() {
        Runnable anonymous = new Runnable() {
            @Override
            public void run() {
                System.out.println(this);
            }
        };
        Runnable lambda = () -> System.out.println(this);

        anonymous.run();
        lambda.run();
    }

    public static void main(String[] args) {
        new Outer().demo();
    }
}
```

Первый `println` получает анонимный объект, второй получает экземпляр `Outer`. С унаследованным `Object.toString()` вывод начинается с `Outer$1@` и `Outer@` соответственно при компиляции `javac`. Часть после `@` зависит от экземпляра.

JLS §15.27.4 не обещает ни отдельный объект при каждом вычислении лямбды, ни обязательное переиспользование объекта без захвата. Поэтому на результат сравнения объектов лямбд через `==` полагаться нельзя. Наличие `invokedynamic` и отдельных `.class`-файлов относится к способу трансляции конкретного компилятора, а не к определению лямбды в языке.

---

## Q4. (!) Какие основные функциональные интерфейсы есть в java.util.function?

Основные интерфейсы `java.util.function` проще запомнить не списком, а по четырём «архетипам» — что они делают со входом и выходом:

- **`Function`** — есть вход, есть выход (преобразование).
- **`Predicate`** — есть вход, выход всегда `boolean` (проверка условия).
- **`Consumer`** — есть вход, выхода нет (побочный эффект).
- **`Supplier`** — входа нет, есть выход (фабрика, ленивое значение).

Дальше идут вариации: префикс `Bi` — два аргумента вместо одного; `UnaryOperator<T>` расширяет `Function<T,T>`, а `BinaryOperator<T>` — `BiFunction<T,T,T>`. `Runnable` и `Callable` приведены после основной таблицы как близкие по форме SAM-интерфейсы из `java.lang` и `java.util.concurrent`, а не как члены `java.util.function`.

| Интерфейс | Сигнатура | Назначение |
|---|---|---|
| `Function<T,R>` | `R apply(T t)` | Преобразование T → R |
| `BiFunction<T,U,R>` | `R apply(T t, U u)` | Два входа → результат |
| `UnaryOperator<T>` | `T apply(T t)` | T → T (специализация Function) |
| `BinaryOperator<T>` | `T apply(T t1, T t2)` | T, T → T |
| `Predicate<T>` | `boolean test(T t)` | Условие/фильтр |
| `BiPredicate<T,U>` | `boolean test(T t, U u)` | Условие с двумя входами |
| `Consumer<T>` | `void accept(T t)` | Побочный эффект, нет возврата |
| `BiConsumer<T,U>` | `void accept(T t, U u)` | Два входа, нет возврата |
| `Supplier<T>` | `T get()` | Нет входов → результат |

Для сравнения, вне пакета `java.util.function`:

| Интерфейс | Сигнатура | Назначение |
|---|---|---|
| `java.lang.Runnable` | `void run()` | Нет входов, нет возврата |
| `java.util.concurrent.Callable<T>` | `T call() throws Exception` | Нет входов → T (с исключением) |

```java
Function<String, Integer> length = String::length;
Predicate<String> isEmpty = String::isEmpty;
Consumer<String> print = System.out::println;
Supplier<List<String>> newList = ArrayList::new;
```

---

## Q5. Чем Consumer отличается от Supplier?

Они зеркальны: `Consumer` **берёт** значение и ничего не возвращает, `Supplier` ничего не берёт и **отдаёт** значение. Consumer — про побочный эффект (вход есть, выхода нет), Supplier — про производство значения (входа нет, выход есть).

| | `Consumer<T>` | `Supplier<T>` |
|---|---|---|
| Входные данные | Есть (тип T) | Нет |
| Возвращаемое | `void` | Значение типа T |
| Назначение | Потребление/side effects | Производство значения |
| Пример | `forEach`, логирование | Фабрика, lazy init |

```java
Consumer<String> logger = msg -> log.info("Event: {}", msg);
List.of("a", "b").forEach(logger);

Supplier<LocalDate> today = LocalDate::now;
Optional.<LocalDate>empty().orElseGet(today);
```

Вызов `forEach` передаёт логгеру сначала `"a"`, затем `"b"`. У пустого `Optional` метод `orElseGet(today)` вызывает `today.get()` и получает дату. У заполненного `Optional` он возвращает уже имеющееся значение без вызова поставщика.

Сигнатура `Supplier` не запрещает побочные эффекты и не требует создавать новый объект при каждом вызове. Основное отличие от `Consumer` — входные аргументы и возвращаемый тип, а не чистота реализации.

---

## Q6. Чем Function отличается от UnaryOperator?

`UnaryOperator<T>` — это `Function<T, T>`, у которого вход и выход одного типа; интерфейс прямо объявляет `extends Function<T, T>`. Это отдельный тип, специализирующий общий контракт для частого случая «преобразование внутри одного типа». Общий T означает совместимость с объявленным типом, а не обязательное совпадение фактических классов входного и выходного объектов.

Зачем тогда отдельный интерфейс? Чтобы API мог требовать именно «T → T». Метод `List.replaceAll` принимает `UnaryOperator<E>`, а не `Function<E, R>` — так на уровне типов гарантируется, что элемент заменяется значением того же типа, а не превращается в другой.

```java
Function<String, Integer> parser = Integer::parseInt;
UnaryOperator<String> trim = String::trim;

List<String> names = new ArrayList<>(List.of("  Alice  ", " Bob "));
names.replaceAll(String::trim);
```

Аналогично: `BinaryOperator<T>` — частный случай `BiFunction<T, T, T>` (оба аргумента и результат одного типа); используется, например, в `Stream.reduce`.

---

## Q7. Чем Runnable отличается от Callable и Supplier?

Все три не принимают аргументов, а отличаются по двум осям: **что возвращают** и **могут ли бросать checked exception**. `Runnable` — ничего не возвращает; `Callable` и `Supplier` возвращают `T`, но только `Callable` объявляет `throws Exception`.

| | `Runnable` | `Callable<T>` | `Supplier<T>` |
|---|---|---|---|
| Возврат | `void` | `T` | `T` |
| Checked-исключения в сигнатуре | Не объявлены | `throws Exception` | Не объявлены |
| Пакет | `java.lang` | `java.util.concurrent` | `java.util.function` |
| Использование | Thread, Executor | Future, ExecutorService | Optional, lazy evaluation |

```java
Runnable r = () -> System.out.println("fire and forget");

Callable<Integer> c = () -> {
    Thread.sleep(100);
    return 42;
};
Future<Integer> future = executor.submit(c);

Supplier<String> s = () -> "lazy value";
```

**Как выбирать:**
- Нужно просто что-то выполнить без результата (задача в `Thread`/`Executor`) — `Runnable`.
- Нужен результат из фонового кода, который может бросить checked-исключение (через `Future`) — `Callable`.
- Нужно лениво «достать значение» в обычном коде (`Optional.orElseGet`, ленивая инициализация) — `Supplier`.

**Ключевая разница Callable vs Supplier:** оба возвращают `T`, но `Callable` объявляет `throws Exception`, поэтому годится для кода с checked-исключениями; `Supplier` — нет, и checked-исключения, возникающие в теле его лямбды, нужно обработать внутри. Unchecked-исключения возможны у всех трёх интерфейсов.

---

## Q8. (!) Какие 4 вида method references существуют?

Method reference позволяет передать вызов метода, создание объекта или массива как реализацию функционального интерфейса. Четыре формы в примере различаются тем, как выбирается метод или конструктор и откуда берётся получатель вызова.

| Вид | Синтаксис | Упрощённая форма вызова |
|---|---|---|
| Статический метод | `ClassName::staticMethod` | `x -> ClassName.staticMethod(x)` |
| Метод экземпляра на объекте | `instance::method` | `x -> instance.method(x)` |
| Метод экземпляра на типе | `ClassName::instanceMethod` | `x -> x.method()` |
| Конструктор | `ClassName::new` | Лямбда с параметрами, соответствующими выбранному конструктору, например `x -> new ClassName(x)` |

Самый неочевидный — **третий** (`ClassName::instanceMethod`). Здесь получателем становится первый аргумент лямбды, а не зафиксированный объект. Поэтому `String::toUpperCase` — это `s -> s.toUpperCase()`, а `String::compareTo` превращается в двухаргументную лямбду `(s1, s2) -> s1.compareTo(s2)`: первый параметр — получатель, остальные — аргументы метода.

Для связанной ссылки `instance::method` выражение слева от `::` вычисляется сразу при создании ссылки. Запись `x -> instance.method(x)` показывает форму вызова, но при изменяемой переменной или `null` может отличаться моментом получения объекта и ошибки.

```java
Function<String, Integer> parser = Integer::parseInt;

String prefix = "Hello: ";
Function<String, String> greet = prefix::concat;

Function<String, String> upper = String::toUpperCase;

Comparator<String> comp = String::compareTo;

Supplier<ArrayList<String>> factory = ArrayList::new;
Function<Integer, ArrayList<String>> withCap = ArrayList::new;
```


В примере `Integer::parseInt` соответствует `s -> Integer.parseInt(s)`, а `prefix::concat` вызывает `concat` на выбранной строке `prefix`.

В показанных ссылках `ArrayList::new` целевой тип выбирает конструктор: `Supplier` вызывает `new ArrayList<>()`, а `Function<Integer, ArrayList<String>>` передаёт начальную ёмкость. У `IntFunction<int[]> f = int[]::new` выражение `f.apply(3)` создаёт массив из трёх `int`. Конструктор класса при этом не вызывается.

```java
class Holder {
    String prefix = "A: ";
}
Holder holder = new Holder();
Function<String, String> bound = holder.prefix::concat;
Function<String, String> readField = s -> holder.prefix.concat(s);
holder.prefix = "B: ";

System.out.println(bound.apply("x"));      // A: x
System.out.println(readField.apply("x"));  // B: x
```

Связанная ссылка сохранила строку `"A: "` при создании. Лямбда читает поле при каждом вызове. Если поле уже равно `null` при построении связанной ссылки, `NullPointerException` возникает сразу. В лямбде обращение к `null` произойдёт при вызове, если к тому моменту поле всё ещё равно `null`. [JLS §15.13](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.13)

---

## Q9. (!) Как работают compose() и andThen() в Function?

Оба склеивают две функции в одну, но **в противоположном порядке**. Разница только в том, какая из двух функций выполняется первой; результат первой подаётся на вход второй.

- `f.andThen(g)` — сначала `f`, **затем** `g`. Читается как в тексте: «f, and then g».
- `f.compose(g)` — сначала `g`, потом `f`. Как в математике `f ∘ g` (x): сначала вычисляется внутреннее `g`, его результат уходит в `f`.

```java
Function<Integer, Integer> times2 = x -> x * 2;
Function<Integer, Integer> plus3 = x -> x + 3;

Function<Integer, Integer> a = times2.andThen(plus3);
Function<Integer, Integer> b = times2.compose(plus3);
int resultA = a.apply(5);
int resultB = b.apply(5);
```

Для `a.apply(5)` сначала получается `5 * 2 = 10`, затем `10 + 3 = 13`. Для `b.apply(5)` сначала получается `5 + 3 = 8`, затем `8 * 2 = 16`.

Вызовы `compose` и `andThen` строят составную функцию; тела исходных функций выполняются при её `apply`. Для отдельных пар функций результаты двух порядков могут совпадать, но это не общее правило.

**Сравнение с Consumer:** в его API есть `andThen`, но нет `compose`. `Consumer.andThen` выполняет оба действия над одним исходным аргументом: результат первого потребителя не передаётся второму, поскольку возвращаемый тип — `void`. При необходимости поменять действия местами можно составить их в обратном порядке через `andThen`.

---

## Q10. Как работают and(), or(), negate() в Predicate?

Это `default`-методы `Predicate`, которые комбинируют условия по правилам булевой логики и возвращают предикат с составным условием — исходные при этом не меняются. Так из простых проверок собирается сложное условие. Методы and и or используют короткое замыкание: and не вызывает второй предикат после false первого, or — после true первого.

```java
Predicate<String> notEmpty = s -> !s.isEmpty();
Predicate<String> startsWithA = s -> s.startsWith("A");
List<String> lengthChecks = new ArrayList<>();
Predicate<String> longEnough = s -> {
    lengthChecks.add(s);
    return s.length() > 5;
};

Predicate<String> valid = notEmpty.and(startsWithA);
boolean alice = valid.test("Alice");
boolean bob = valid.test("Bob");

Predicate<String> either = startsWithA.or(longEnough);
boolean andrew = either.test("Andrew");
boolean robert = either.test("Robert");

Predicate<String> empty = notEmpty.negate();
boolean emptyInput = empty.test("");
System.out.println(lengthChecks);
```

Для `valid` получаются `true` на `"Alice"` и `false` на `"Bob"`. Оба вызова `either` возвращают `true`, но список `lengthChecks` содержит только `"Robert"`. Для `"Andrew"` первый предикат уже вернул `true`. Инверсия `notEmpty` возвращает `true` для пустой строки.

В Stream можно объединять проверки в одном фильтре:

```java
List<String> result = names.stream()
    .filter(notEmpty.and(startsWithA).and(s -> s.length() > 5))
    .collect(Collectors.toList());
```

`Predicate.not()` (Java 11+) — статический метод для инверсии. Удобен, когда инвертировать нужно method reference: на нём нельзя вызвать `.negate()` напрямую, а `Predicate.not(String::isEmpty)` читается чище, чем лямбда `s -> !s.isEmpty()`.
```java
List<String> nonEmpty = list.stream()
    .filter(Predicate.not(String::isEmpty))
    .collect(Collectors.toList());
```

---

## Q11. Что такое примитивные специализации функциональных интерфейсов?

В Java SE 21 аргументы обобщённых типов не могут быть примитивными: `Function<Integer,Integer>` использует ссылочные типы. **Примитивные специализации** используют `int`, `long`, `double` или, в отдельных интерфейсах, `boolean` в параметрах или результате функционального метода. Они избегают boxing/unboxing в соответствующих позициях сигнатуры.

Упаковка не обязательно создаёт новый объект при каждом вызове: возможно повторное использование обёрток. Влияние выбора интерфейса на производительность зависит от исполнения и требует измерения; специализация не обещает фиксированного ускорения.

| Паттерн | Пример |
|---|---|
| `XxxFunction<R>` | `IntFunction<R>`, `LongFunction<R>` — примитивный вход, объектный выход |
| `ToXxxFunction<T>` | `ToIntFunction<T>`, `ToDoubleFunction<T>` — объектный вход, примитивный выход |
| `XxxToYyyFunction` | `IntToDoubleFunction`, `LongToIntFunction` — примитивный → примитивный |
| `XxxPredicate` | `IntPredicate`, `LongPredicate`, `DoublePredicate` |
| `XxxConsumer` | `IntConsumer`, `LongConsumer`, `DoubleConsumer` |
| `XxxSupplier` | `IntSupplier`, `LongSupplier`, `DoubleSupplier`, `BooleanSupplier` |
| `XxxUnaryOperator` | `IntUnaryOperator`, `LongUnaryOperator`, `DoubleUnaryOperator` |
| `XxxBinaryOperator` | `IntBinaryOperator`, `LongBinaryOperator` |

```java
Function<Integer, Integer> square = x -> x * x;

IntUnaryOperator squareInt = x -> x * x;
IntStream.range(0, 1000).map(squareInt).sum();
```

---

## Q12. Что значит effectively final для переменных в лямбде?

Локальная переменная или параметр, используемые из лямбды, должны быть `final` или **effectively final**: удовлетворять правилам неизменности без написанного модификатора `final`. У локальной переменной с инициализатором не должно быть последующих присваиваний, `++` или `--`, в том числе до создания лямбды. Даже присваивание прежнего значения нарушает это правило.

У локальной переменной без инициализатора допустимы присваивания на разных ветвях, если перед каждым из них она точно не присвоена. Перед использованием в лямбде значение должно быть точно присвоено. Например, `int x; if (flag) x = 1; else x = 2;` допускает последующий захват `x`, если других присваиваний нет.

```java
String prefix = "Hello";
Consumer<String> greeter = name -> System.out.println(prefix + name);

String mutable = "Start";
mutable = "Changed";
Consumer<String> afterChange = name -> System.out.println(mutable + name);
```

Захват `prefix` компилируется. Захват `mutable` отклоняется из-за повторного присваивания, хотя оно произошло до объявления `afterChange`.

Правило задаётся языком и не зависит от конкретного размещения переменных в памяти. Захвачено значение локальной переменной; для ссылочного типа это ссылка на объект, а не копия его состояния. Неизменность ссылки не запрещает менять объект.

Поля объекта не обязаны быть effectively final: лямбда может обращаться к ним через объект. Это не гарантирует видимость изменений между потоками или атомарность операций — синхронизация остаётся отдельной задачей.

**Обходной приём для изменяемого состояния** — спрятать его за неизменной ссылкой. Сама ссылка на массив остаётся effectively final, а меняется его содержимое:
```java
int[] counter = {0};  // массив — effectively final ссылка
list.forEach(x -> counter[0]++);  // изменяем элемент, а не ссылку
// Не потокобезопасно: для общего счётчика между потоками нужен подходящий механизм синхронизации.
```

---

## Q13. Можно ли выбросить checked exception из лямбды?

Checked-исключение может выйти из тела лямбды, если оно совместимо с `throws` её функционального метода. Объявленный тип исключения покрывает также его подтипы. Внутри тела можно бросить и перехватить checked-исключение независимо от `throws`; ограничение относится к исключениям, которые остаются неперехваченными.

У `Function`, `Predicate`, `Consumer` и `Supplier` из `java.util.function` checked-исключения в сигнатурах не объявлены. В других пакетах есть подходящие функциональные интерфейсы с `throws`, например `Callable<T>` с методом `T call() throws Exception`.

```java
interface ThrowingFunction<T, R> {
    R apply(T value) throws IOException;
}

Function<Path, byte[]> first = path -> Files.readAllBytes(path);
ThrowingFunction<Path, byte[]> second = path -> Files.readAllBytes(path);
```

Рассмотрите два присваивания по отдельности. Компилятор отклоняет `first`, поскольку `Function.apply` не объявляет `IOException`. У `second` тип исключения входит в контракт `apply`. Для этого же контракта подходит ссылка `Files::readAllBytes`. [JLS §11.2.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html#jls-11.2.3)

**Передать checked-исключение вызывающему коду.**

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class CheckedRead {
    @FunctionalInterface
    interface ThrowingFunction<T, R> {
        R apply(T value) throws IOException;
    }

    public static void main(String[] args) {
        ThrowingFunction<Path, byte[]> checkedReader = Files::readAllBytes;
        try {
            byte[] bytes = checkedReader.apply(Path.of(args[0]));
            System.out.println(bytes.length);
        } catch (IOException e) {
            System.out.println(e.getClass().getSimpleName());
        }
    }
}
```

**Сохранить тип `Function` и исходную причину сбоя.** Перехват внутри лямбды позволяет обернуть `IOException` в `UncheckedIOException`. Вызывающий код может обработать обёртку и получить исходную причину через `getCause()`.

```java
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;

class WrappedRead {
    public static void main(String[] args) {
        Function<Path, byte[]> wrappedReader = path -> {
            try {
                return Files.readAllBytes(path);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        };

        try {
            byte[] bytes = wrappedReader.apply(Path.of(args[0]));
            System.out.println(bytes.length);
        } catch (UncheckedIOException e) {
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getCause().getClass().getSimpleName());
        }
    }
}
```

Передайте каждому классу путь к существующему файлу, чтобы вывести длину в байтах. Для отсутствующего файла в обычной локальной файловой системе первый пример выведет `NoSuchFileException`, второй выведет `UncheckedIOException` и затем `NoSuchFileException`.

Можно обработать checked-исключение внутри тела, при необходимости обернуть его в unchecked, выбрать существующий подходящий тип с `throws` или объявить собственный SAM-интерфейс. Внешний `try/catch` вокруг вызова не меняет контракт целевого функционального метода.

---

## Q14. Как создать собственный функциональный интерфейс?

В простом случае объявите обычный интерфейс с **одним** абстрактным методом. Необязательная аннотация `@FunctionalInterface` включает проверку SAM-контракта компилятором. Такой тип можно реализовать подходящей лямбдой; ограничения наследования, `sealed` и обобщённого метода разобраны в Q1. Дальше по желанию добавляете `default`-методы для удобной композиции, как это сделано в стандартных `Predicate`/`Function`.

```java
Validator<String> notEmpty = s -> !s.isEmpty();
Validator<String> notTooLong = s -> s.length() <= 100;
Validator<String> emailValid = s -> s.contains("@");

Validator<String> allValid = notEmpty.and(notTooLong).and(emailValid);
allValid.validate("user@example.com");
Validator<String> emptyOrInvalid = notEmpty.negate().or(emailValid.negate());
```

Один из вариантов реализации:

```java
import java.util.Objects;

@FunctionalInterface
public interface Validator<T> {
    boolean validate(T value);

    default Validator<T> and(Validator<T> other) {
        Objects.requireNonNull(other);
        return value -> this.validate(value) && other.validate(value);
    }

    default Validator<T> or(Validator<T> other) {
        Objects.requireNonNull(other);
        return value -> this.validate(value) || other.validate(value);
    }

    default Validator<T> negate() {
        return value -> !this.validate(value);
    }
}
```

Проверка `allValid.validate("user@example.com")` возвращает `true`. Композиции `and` и `or` сохраняют короткое замыкание благодаря `&&` и `||`. Вызовы `and(null)` и `or(null)` выбрасывают `NullPointerException` сразу при построении композиции, как у стандартного `Predicate`. [Java SE 21, Predicate](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/function/Predicate.html)

**Когда создавать кастомный интерфейс:**
- Нужна семантическая ясность (например, `Validator` или `Transformer` точнее описывает роль в конкретном домене)
- Нужен `throws`
- Нужны вспомогательные `default` методы специфичные для домена

---

## See also

- [Java 8](java-8-interview.md) — лямбды, Stream API, Optional как нововведения Java 8
- [Java Stream API](java-stream-interview.md) — Function, Predicate, Consumer в Stream
- [Java Optional](java-optional-interview.md) — Supplier в orElseGet, Consumer в ifPresent
- [Java Concurrency](java-concurrency-interview.md) — Callable, Runnable в многопоточности
- [Java Core](java-core-interview.md) — интерфейсы, default методы Java 8
- [Java Generics](java-generics-interview.md) — типизация функциональных интерфейсов
- [Java 17-21](java-17-21-interview.md) — новые возможности, records с функциональными интерфейсами
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — Strategy pattern через функциональные интерфейсы
