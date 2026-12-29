---
title: "Вопросы на собеседовании: ООП в Java"
description: "Комплексное руководство по вопросам собеседования на тему ООП в Java: инкапсуляция, наследование, полиморфизм, абстракция, SOLID, композиция vs наследование, абстрактные классы vs интерфейсы."
tags:
  - interview
  - programming-languages
  - java-oop-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "OOP & Java"
  - "Java ООП собеседование"
  - "Java OOP interview"
prerequisites: []
next: []
updated: "2026-05-05"
---
# Вопросы на собеседовании: ООП в Java

Комплексное руководство по вопросам собеседования на тему `OOP` в `Java` для `Senior Java Developer`. Включает детальные объяснения принципов ООП, примеры кода, диаграммы, `SOLID`, паттерны проектирования и практические рекомендации.

## Полезные ссылки

### Официальная документация

- [Oracle Java Documentation](https://docs.oracle.com/en/java/)
- [Java Language Specification, Java SE 17](https://docs.oracle.com/javase/specs/jls/se17/html/)
- [Java Language Specification, Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/)
- [JVMS §2.5, области памяти во время выполнения](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5)
- [JEP 394, сопоставление с образцом для instanceof](https://openjdk.org/jeps/394)
- [JEP 395, records](https://openjdk.org/jeps/395)
- [JEP 409, sealed-типы](https://openjdk.org/jeps/409)
- [JEP 440, record patterns](https://openjdk.org/jeps/440)
- [JEP 441, сопоставление с образцом для switch](https://openjdk.org/jeps/441)
- [Java Tutorial - Object-Oriented Programming Concepts](https://docs.oracle.com/javase/tutorial/java/concepts/)
- [A Solid Guide to SOLID Principles — Baeldung](https://www.baeldung.com/solid-principles)
- [Polymorphism in Java — Baeldung](https://www.baeldung.com/java-polymorphism)
- [Inheritance and Composition in Java — Baeldung](https://www.baeldung.com/java-inheritance-composition)
- [Using an Interface vs. Abstract Class — Baeldung](https://www.baeldung.com/java-interface-vs-abstract-class)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы ООП**
- [Q1. (!) Что такое ООП и каковы его основные принципы?](#q1--что-такое-ооп-и-каковы-его-основные-принципы)
- [Q2. (!) Что такое инкапсуляция?](#q2--что-такое-инкапсуляция)
- [Q3. (!) Что такое наследование?](#q3--что-такое-наследование)
- [Q4. (!) Что такое полиморфизм?](#q4--что-такое-полиморфизм)
- [Q5. Что такое абстракция?](#q5-что-такое-абстракция)
- [Q6. Что такое класс, объект и интерфейс?](#q6-что-такое-класс-объект-и-интерфейс)
- [Q7. В чем преимущества и недостатки ООП?](#q7-в-чем-преимущества-и-недостатки-ооп)

**Наследование и типы отношений**
- [Q8. (!) В чём разница между композицией и агрегацией?](#q8--в-чём-разница-между-композицией-и-агрегацией)
- [Q9. Что означают отношения is-a и has-a?](#q9-что-означают-отношения-is-a-и-has-a)
- [Q10. (!) Почему композиция предпочтительнее наследования?](#q10--почему-композиция-предпочтительнее-наследования)
- [Q11. Что такое множественное наследование и почему в Java его нет?](#q11-что-такое-множественное-наследование-и-почему-в-java-его-нет)
- [Q12. (!) В чём разница между абстрактным классом и интерфейсом?](#q12--в-чём-разница-между-абстрактным-классом-и-интерфейсом)
- [Q13. Что такое `default`-методы в интерфейсах?](#q13-что-такое-default-методы-в-интерфейсах)
- [Q14. Что такое `sealed`-классы?](#q14-что-такое-sealed-классы)

**Полиморфизм и связывание**
- [Q15. (!) В чём разница между перегрузкой и переопределением методов?](#q15--в-чём-разница-между-перегрузкой-и-переопределением-методов)
- [Q16. Что такое статическое и динамическое связывание?](#q16-что-такое-статическое-и-динамическое-связывание)
- [Q17. (!) В чём разница между Downcasting и Upcasting?](#q17--в-чём-разница-между-downcasting-и-upcasting)
- [Q18. Что такое ковариантный возвращаемый тип?](#q18-что-такое-ковариантный-возвращаемый-тип)

**SOLID и принципы проектирования**
- [Q19. (!) Принцип единственной ответственности (`SRP`)](#q19--принцип-единственной-ответственности-srp)
- [Q20. (!) Принцип открытости/закрытости (`OCP`)](#q20--принцип-открытостизакрытости-ocp)
- [Q21. (!) Принцип подстановки Лисков (`LSP`)](#q21--принцип-подстановки-лисков-lsp)
- [Q22. (!) Принцип разделения интерфейса (`ISP`)](#q22--принцип-разделения-интерфейса-isp)
- [Q23. (!) Принцип инверсии зависимостей (`DIP`)](#q23--принцип-инверсии-зависимостей-dip)
- [Q24. Принцип `DRY`](#q24-принцип-dry)
- [Q25. Принцип `KISS`](#q25-принцип-kiss)
- [Q26. Принцип `YAGNI`](#q26-принцип-yagni)

**Классы, модификаторы, память**
- [Q27. Что такое модификаторы доступа в Java?](#q27-что-такое-модификаторы-доступа-в-java)
- [Q28. Какие ещё модификаторы есть в Java?](#q28-какие-ещё-модификаторы-есть-в-java)
- [Q29. (!) В чем разница между `Stack` и `Heap`?](#q29--в-чем-разница-между-stack-и-heap)
- [Q30. Как передаются данные в Java — по ссылке или по значению?](#q30-как-передаются-данные-в-java--по-ссылке-или-по-значению)
- [Q31. (!) Какие есть методы у класса `Object`?](#q31--какие-есть-методы-у-класса-object)
- [Q32. Почему `String` является `immutable`?](#q32-почему-string-является-immutable)

**Продвинутые темы ООП**
- [Q33. Что такое `Enum` и как его использовать в ООП?](#q33-что-такое-enum-и-как-его-использовать-в-ооп)
- [Q34. Что такое `Reflection`?](#q34-что-такое-reflection)
- [Q35. Какова цель интерфейса `Serializable`?](#q35-какова-цель-интерфейса-serializable)
- [Q36. Что такое immutable объекты и как их создавать?](#q36-что-такое-immutable-объекты-и-как-их-создавать)
- [Q37. Что такое анонимные классы и лямбда-выражения?](#q37-что-такое-анонимные-классы-и-лямбда-выражения)
- [Q38. В чём разница между `Comparable` и `Comparator`?](#q38-в-чём-разница-между-comparable-и-comparator)

**Современные фичи ООП в Java**
- [Q39. (!) Что такое `Records` и как они меняют подход к написанию DTO?](#q39--что-такое-records-и-как-они-меняют-подход-к-написанию-dto)
- [Q40. (!) Что такое `sealed`-классы и зачем они нужны?](#q40--что-такое-sealed-классы-и-зачем-они-нужны)
- [Q41. Что такое `pattern matching` для `instanceof` и как его использовать?](#q41-что-такое-pattern-matching-для-instanceof-и-как-его-использовать)
- [Q42. В чём ключевые отличия `abstract class` от `interface` в современной Java?](#q42-в-чём-ключевые-отличия-abstract-class-от-interface-в-современной-java)
- [Q43. Что такое `static`-методы в интерфейсах и чем они отличаются от `default`?](#q43-что-такое-static-методы-в-интерфейсах-и-чем-они-отличаются-от-default)

---

## Q1. (!) Что такое ООП и каковы его основные принципы?

```java
// Java 21. Сервис использует заказы и два способа возврата.
class Order {
    enum Status { NEW, SHIPPED, CANCELLED }
    private Status status;
    Order(Status status) { this.status = status; }

    public final boolean cancel() {
        if (status != Status.NEW) return false;
        status = Status.CANCELLED;
        return true;
    }
}
class ExpressOrder extends Order {
    ExpressOrder(Status status) { super(status); }
}

interface Payment { String refund(); }
class CardPayment implements Payment {
    public String refund() { return "на карту"; }
}
class BalancePayment implements Payment {
    public String refund() { return "на баланс"; }
}
class Checkout {
    String refund(Payment payment) { return payment.refund(); }
}
```

**Объектно-ориентированное программирование (ООП)** — парадигма программирования, основанная на концепции объектов, которые объединяют данные (поля) и поведение (методы).

Четыре основных принципа ООП:

| Принцип | Суть | Механизм в Java |
|---------|------|-----------------|
| **Инкапсуляция** | Скрытие внутренних деталей, доступ через публичный API | Скрытое состояние и осмысленный публичный API |
| **Наследование** | Создание новых классов на основе существующих | `extends` для класса, `implements` для интерфейса |
| **Полиморфизм** | Один контракт, разные реализации | Переопределение и выбор метода по получателю при вызове |
| **Абстракция** | Выделение существенного, сокрытие деталей | `abstract class`, `interface` |

```mermaid
classDiagram
    Order <|-- ExpressOrder
    Order : -Status status
    Order : +cancel() boolean
    Checkout ..> Payment : refund
    class Payment {
        <<interface>>
        +refund() String
    }
    Payment <|.. CardPayment
    Payment <|.. BalancePayment
```

`Order.cancel()` проверяет допустимость перехода и сам меняет закрытое поле. Это пример инкапсуляции. `ExpressOrder` получает поведение `Order` через наследование. `Checkout` вызывает `refund()` через абстракцию `Payment`. Тело вызова выбирается по фактическому объекту. Здесь реализации возвращают названия направлений, чтобы показать выбор метода без подключения платёжной системы.

Один механизм может служить нескольким принципам. Операция `cancel()` даёт клиенту предметную абстракцию отмены, а её реализация защищает состояние. Адаптер тоже может инкапсулировать детали провайдера. Различайте, какую роль выполняет конкретная граница API или операция.

## Q2. (!) Что такое инкапсуляция?

```text
Счёт открывается с балансом 100. Баланс не может стать отрицательным.
Пополнение и списание принимают только положительные суммы. Внешний код
пытается выполнить withdraw(120), затем отдельно проверяет withdraw(-10).
Все обращения к счёту выполняются последовательно. Нужно сохранить
инвариант для любого штатного вызова публичного API при таком доступе.
```

При каждом независимом вызове баланс остаётся 100. Списание 120 отклоняется из-за нехватки средств, а списание −10 из-за недопустимой суммы.

**Инкапсуляция** – принцип ООП, который объединяет данные и методы в единый объект и прячет внутреннюю реализацию от внешнего кода. Внешний код меняет данные через операции публичного API, которые проверяют инварианты. При совместном доступе из нескольких потоков проверка остатка и списание должны выполняться атомарно относительно других изменений счёта.

### Модификаторы доступа

| Модификатор | Класс | Пакет | Подкласс | Весь мир |
|------------|-------|-------|----------|----------|
| `private` | + | - | - | - |
| `package-private` | + | + | - | - |
| `protected` | + | + | + | - |
| `public` | + | + | + | + |

### Пример инкапсуляции с валидацией

```java
import java.math.BigDecimal;
import java.util.Objects;

public class BankAccount {
    private final String accountNumber;
    private BigDecimal balance;

    public BankAccount(String accountNumber, BigDecimal initialBalance) {
        this.accountNumber = Objects.requireNonNull(accountNumber);
        if (initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }
        this.balance = initialBalance;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        if (amount.compareTo(balance) > 0) {
            throw new IllegalStateException("Недостаточно средств");
        }
        this.balance = this.balance.subtract(amount);
    }

    public BigDecimal getBalance() {
        return balance; // нет setBalance() — баланс меняется только через операции
    }
}
```

Что важно проговорить на собеседовании:
- **Инкапсуляция помогает держать инварианты.** Общий сеттер для баланса позволил бы вызывающему коду обойти проверки списания и пополнения. Публичные операции счёта сохраняют его правила.
- **`setBalance()` в примере отсутствует намеренно.** Баланс нельзя присвоить напрямую — он меняется только через бизнес-операции `deposit()` и `withdraw()`, каждая из которых проверяет корректность.
- **Валидация внутри методов держит инвариант объекта** (баланс >= 0). Объект сам отвечает за свою целостность, а не полагается на дисциплину вызывающего кода.

## Q3. (!) Что такое наследование?

```java
// Java 21, отдельные классы верхнего уровня в одном пакете.
abstract class Animal {
    private final String name;
    Animal(String name) { this.name = name; }
    String getName() { return name; }
    abstract String sound();
}

class Dog extends Animal {
    Dog(String name) { super(name); }
    @Override String sound() { return "Гав"; }
}

// Какие члены Dog получает от Animal и как инициализируется name?
```

**Наследование** – механизм ООП, который позволяет строить новый класс на базе существующего, переиспользуя доступные унаследованные члены и поведение. Подкласс расширяет суперкласс через ключевое слово `extends` и моделирует отношение **is-a** («подкласс является частным случаем суперкласса»): `Dog` – это `Animal`. Главная цель – переиспользование общего кода и единый полиморфный интерфейс для семейства родственных типов.

```mermaid
classDiagram
    Animal <|-- Dog
    Animal : -String name
    Animal : ~getName() String
    Animal : ~sound() String*
    Dog : ~sound() String
```

```java
public abstract class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract String makeSound();

    public String getName() { return name; }
}

public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age); // вызов конструктора родителя
        this.breed = breed;
    }

    @Override
    public String makeSound() {
        return "Гав!";
    }

    public void fetch() {
        System.out.println(getName() + " приносит палку");
    }
}

public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String makeSound() {
        return "Мяу!";
    }
}
```

### Правила наследования в Java

- Класс может наследоваться только от **одного** класса (`extends` — single inheritance). Это сделано осознанно, чтобы избежать diamond problem (см. Q11).
- Класс может реализовывать **несколько** интерфейсов (`implements`) — так Java компенсирует отсутствие множественного наследования классов.
- Конструкторы **не наследуются**. В Java 21 с явного `super(...)` или `this(...)` начинается тело конструктора. Без явного вызова компилятор подставляет `super()`, если он доступен. `this(...)` делегирует другому конструктору того же класса, и цепочка в итоге инициализирует суперкласс. В Java 25 [JEP 513](https://openjdk.org/jeps/513) разрешил допустимый пролог перед явным вызовом.
- `private`-члены суперкласса не наследуются. В примере `Animal` инициализирует собственное поле `name`, а `Dog` получает обычный метод `getName()` из того же пакета. Член с пакетным доступом не наследуется подклассом в другом пакете.
- `final`-классы **нельзя** наследовать, а `final`-методы — переопределять: это способ зафиксировать поведение и защитить инвариант.

## Q4. (!) Что такое полиморфизм?

```java
// Java 21, вызовы в методе.
interface Shape { String describe(); }
class Circle implements Shape {
    public String describe() { return "circle"; }
}
class Rectangle implements Shape {
    public String describe() { return "rectangle"; }
}

for (Shape shape : java.util.List.of(new Circle(), new Rectangle())) {
    System.out.println(shape.describe());
}
```

Строки выводятся в порядке `circle`, `rectangle`. Тело `describe()` выбирается для каждого объекта, хотя тип переменной в цикле один.

**Полиморфизм** (буквально «много форм») — принцип ООП, при котором объекты разных типов отвечают на один и тот же вызов метода по-своему. Благодаря этому код можно писать в терминах общего типа (`Shape`), не зная конкретной реализации, — а нужное поведение JVM подберёт сама. В `Java` выделяют два вида:

### Полиморфизм времени компиляции (перегрузка, `overloading`)

Выбор метода происходит на этапе компиляции с учётом типа получателя, имени, компиляционных типов аргументов, применимых преобразований и выбора наиболее специфичного метода:

```java
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}
```

### Полиморфизм времени выполнения (переопределение, `overriding`)

Вызываемый метод определяется реальным типом объекта в рантайме:

```java
public interface Shape {
    double area();
    String describe();
}

public class Circle implements Shape {
    private final double radius;

    public Circle(double radius) { this.radius = radius; }

    @Override
    public double area() { return Math.PI * radius * radius; }

    @Override
    public String describe() { return "Круг с радиусом " + radius; }
}

public class Rectangle implements Shape {
    private final double width, height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() { return width * height; }

    @Override
    public String describe() { return "Прямоугольник " + width + "x" + height; }
}

// Полиморфный вызов — код не знает конкретный тип
public class ShapePrinter {
    public void printInfo(Shape shape) {
        System.out.println(shape.describe() + ", площадь = " + shape.area());
    }
}
```

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +describe() String
    }
    Shape <|.. Circle
    Shape <|.. Rectangle
    Circle : +describe() String
    Rectangle : +describe() String
```

**Частые вопросы на собеседовании:**
- «Можно ли переопределить `static`-метод?» — Нет. `static`-методы связываются статически, по типу ссылки, а не по реальному типу объекта. Если объявить такой же `static`-метод в подклассе, это *method hiding* (сокрытие), а не переопределение — настоящего полиморфизма здесь не будет.
- «Есть ли в `Java` перегрузка операторов?» – Нет (в отличие от C++ или Kotlin). Язык сам задаёт несколько значений для отдельных операторов. Например, `+` складывает числа или конкатенирует строки.

## Q5. Что такое абстракция?

```java
// Код оформления вызывает только process; тип клиента провайдера ему неизвестен.
interface PaymentProcessor {
    PaymentResult process(Payment payment);
    void refund(String transactionId);
}
// Две реализации используют разные протоколы провайдеров.
// Обе принимают одинаковый Payment и возвращают PaymentResult.
```

**Абстракция** — принцип ООП, позволяющий выделить существенные характеристики объекта и скрыть несущественные детали реализации. В `Java` абстракция реализуется через `abstract class` и `interface`.

```java
// Абстракция — контракт "что делать", без "как"
public interface PaymentProcessor {
    PaymentResult process(Payment payment);
    void refund(String transactionId);
}

// Конкретная реализация — "как именно"
public class StripePaymentProcessor implements PaymentProcessor {
    private final StripeClient client;

    public StripePaymentProcessor(StripeClient client) {
        this.client = client;
    }

    @Override
    public PaymentResult process(Payment payment) {
        // Детали взаимодействия со Stripe API скрыты
        return client.charge(payment.getAmount(), payment.getCurrency());
    }

    @Override
    public void refund(String transactionId) {
        client.refund(transactionId);
    }
}
```

Абстракция выделяет операции, нужные оформлению заказа. Инкапсуляция задаёт границу доступа к реализации, включая скрытый клиент провайдера и его состояние. Обе нужны, чтобы замена протокола оставалась локальным изменением.

## Q6. Что такое класс, объект и интерфейс?

```java
interface Drivable { void accelerate(int delta); }
class Car implements Drivable {
    private int speed;
    public void accelerate(int delta) { speed += delta; }
}
// В методе:
Drivable first = new Car();
Drivable second = new Car();
first.accelerate(20);
```

| Понятие | Определение | Аналогия |
|---------|-------------|----------|
| **Класс** | Шаблон (blueprint) для создания объектов | Чертёж дома |
| **Объект** | Конкретный экземпляр класса | Построенный дом |
| **Интерфейс** | Тип, задающий контракт и допускающий методы с реализацией | Стандарт розетки |

```java
// Интерфейс — контракт
public interface Drivable {
    void accelerate(int speed);
    void brake();
}

// Класс — шаблон, реализующий контракт
public class Car implements Drivable {
    private String model;
    private int currentSpeed;

    public Car(String model) {
        this.model = model;
    }

    @Override
    public void accelerate(int speed) {
        this.currentSpeed += speed;
    }

    @Override
    public void brake() {
        this.currentSpeed = 0;
    }
}

// Объект — экземпляр класса
Car myCar = new Car("Tesla Model 3");
myCar.accelerate(60);
```

Начиная с `Java 16` (`JEP 395`) для простых data-классов рекомендуется использовать `record` — см. [Java Core](java-core-interview.md):

```java
public record Point(double x, double y) {
    // Автоматически: конструктор, equals(), hashCode(), toString()
}
```

## Q7. В чем преимущества и недостатки ООП?

```text
В сервисе три способа доставки. Тест расчёта тарифа подставляет фиктивного
провайдера через общий контракт. Команда обсуждает ещё пять уровней наследования
для общего форматирования одного поля. Требований к задержке и замеров пока нет.
```

### Преимущества

- **Модульность** — код организован в классы с чёткими обязанностями
- **Повторное использование** — наследование и композиция позволяют переиспользовать код
- **Расширяемость** — новые классы добавляются без изменения существующего кода (OCP)
- **Понятность** — код моделирует реальные объекты предметной области
- **Тестируемость** — полиморфизм и DIP позволяют подменять зависимости моками

### Недостатки

- **Overhead** — дополнительные уровни абстракции увеличивают сложность и размер кода
- **Overengineering** — соблазн создать глубокую иерархию наследования там, где хватило бы функции
- **Производительность** зависит от профиля нагрузки. JIT может встроить виртуальный вызов и устранить часть аллокаций. В сценарии фиктивный провайдер упрощает тест, а стоимость дополнительных уровней пока не измерена.
- **Gorilla-banana problem** — при наследовании приходится тащить весь суперкласс, даже если нужна одна функция

На собеседовании полезно упомянуть альтернативные парадигмы: функциональное программирование (лямбды, `Stream API`), data-oriented design. Современная `Java` поддерживает гибридный подход.

## Q8. (!) В чём разница между композицией и агрегацией?

```text
Комната в этой модели принадлежит ровно одному дому и исчезает из модели
при удалении дома. Удаление университета из реестра не удаляет преподавателя,
который может одновременно работать в другом университете. Способ передачи
объектов и время работы сборщика мусора условием не заданы.
```

Оба отношения относятся к типу `has-a` (имеет), но отличаются семантикой владения. Диаграмма показывает связи предметной модели. В UML композицию изображают закрашенным ромбом, агрегацию незакрашенным. Достижимость объектов для GC определяется ссылками.:

| Критерий | Композиция | Агрегация |
|----------|-----------|-----------|
| Владение | Сильное — часть принадлежит целому | Слабое — часть независима |
| Жизненный цикл | Часть концептуально зависит от целого | Часть существует независимо |
| Создание | Способ создания не определяет связь сам по себе | Способ создания не определяет связь сам по себе |
| UML | Закрашенный ромб ◆ | Незакрашенный ромб ◇ |

```mermaid
graph LR
    House ---|"Один дом; удаляется вместе с домом в модели"| Room
    UniversityA --- Professor
    UniversityB --- Professor
```

```java
// По правилам этой модели Room принадлежит одному House.
public class House {
    private final List<Room> rooms;

    public House(int roomCount) {
        this.rooms = new ArrayList<>();
        for (int i = 0; i < roomCount; i++) {
            rooms.add(new Room(20 + i * 5)); // House создаёт Room
        }
    }
}

// Агрегация: Professor существует независимо от University
public class University {
    private final List<Professor> professors = new ArrayList<>();

    public void hire(Professor professor) {
        professors.add(professor); // Professor приходит извне
    }
}
```

## Q9. Что означают отношения is-a и has-a?

```java
class Animal { }
class Dog extends Animal { }
class Engine { }
class Car {
    private final Engine engine;
    Car(Engine engine) { this.engine = engine; }
}
// Код принимает Animal в одном месте, а Car использует Engine в другом.
```

- **is-a** (является) — отношение наследования. `Dog` *is-a* `Animal` → `class Dog extends Animal`
- **has-a** (имеет) — отношение композиции/агрегации. `Car` *has-a* `Engine` → `class Car { private Engine engine; }`

Принцип Лисков (`LSP`) – надёжный тест на корректность is-a: если подкласс нельзя подставить вместо суперкласса без нарушения контракта, наследование неуместно. Классический антипример: `Square extends Rectangle` нарушает LSP, если контракт изменяемого `Rectangle` обещает независимые размеры, а `setWidth()` у квадрата меняет и высоту. Для неизменяемого контракта, который требует только вычислить площадь, этот аргумент неприменим.

## Q10. (!) Почему композиция предпочтительнее наследования?

```java
// OpenJDK 21: унаследованный addAll вызывает add для каждого элемента.
class InstrumentedHashSet<E> extends java.util.HashSet<E> {
    int attempts;
    @Override public boolean add(E e) {
        attempts++;
        return super.add(e);
    }
    @Override public boolean addAll(java.util.Collection<? extends E> values) {
        attempts += values.size();
        return super.addAll(values);
    }
}
// Вызов в методе:
var set = new InstrumentedHashSet<String>();
set.addAll(java.util.List.of("a", "b", "c"));
System.out.println(set.attempts);
```

В этом вызове счётчик попыток равен 6, а размер множества равен 3. Обёртка ниже добавляет к счётчику 3 один раз, поскольку вызов внутри делегата не возвращается в её `add`. Контракт `Set` не гарантирует, что конкретная реализация `addAll` вызывает `add`.

Правило из книги *Effective Java* (Joshua Bloch, Item 18): **"Favor composition over inheritance"**.

### Проблемы наследования

1. **Нарушение инкапсуляции** — подкласс зависит от деталей реализации суперкласса
2. **Хрупкий базовый класс** — изменение суперкласса может сломать подклассы
3. **Жёсткая связь** — наследование определяется в compile-time и не меняется
4. **Единственное наследование** — в `Java` нельзя наследоваться от нескольких классов

### Композиция решает эти проблемы

```java
// Плохо: наследование ради переиспользования
public class InstrumentedHashSet<E> extends HashSet<E> {
    private int addCount = 0;

    @Override
    public boolean add(E e) {
        addCount++;
        return super.add(e); // Проблема: super.addAll() вызывает add()!
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        addCount += c.size();
        return super.addAll(c); // Двойной подсчёт!
    }
}

// Хорошо: композиция + делегирование
public class InstrumentedSet<E> implements Set<E> {
    private final Set<E> delegate;
    private int addCount = 0;

    public InstrumentedSet(Set<E> delegate) {
        this.delegate = delegate;
    }

    @Override
    public boolean add(E e) {
        addCount++;
        return delegate.add(e);
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        addCount += c.size();
        return delegate.addAll(c); // Нет двойного подсчёта
    }

    // Остальные методы делегируются...
}
```

```mermaid
graph LR
    Call["addAll(a, b, c)"] --> Instrumented["InstrumentedHashSet.addAll"]
    Instrumented --> Parent["super.addAll"]
    Parent --> Each["add для каждого элемента"]
```

Когда наследование уместно: если отношение is-a **действительно** выполняется и суперкласс спроектирован для наследования (см. `abstract class`). Подробнее — [Design Patterns](../../design-patterns/design-patterns-interview.md) (Strategy, Decorator).

## Q11. Что такое множественное наследование и почему в Java его нет?

```java
// Java 8+. Два независимых интерфейса, общего суперкласса с move() нет.
interface Flyable { default String move() { return "fly"; } }
interface Swimmable { default String move() { return "swim"; } }
class Duck implements Flyable, Swimmable {
    // Собственная реализация move() отсутствует.
}
```

Пример с пустым `Duck` не компилируется. После переопределения можно вызвать один из непосредственных интерфейсов через `Flyable.super.move()` или реализовать своё поведение.

**Множественное наследование** — возможность класса наследоваться сразу от нескольких классов (как в C++). В `Java` множественное наследование *классов* запрещено из-за **diamond problem** (проблемы ромбовидного наследования): если класс `D` наследует один и тот же метод от двух предков `B` и `C`, у которых разные реализации, компилятор не знает, какую из них выбрать. Запрет убирает эту неоднозначность ещё на уровне языка.

```mermaid
graph TD
    subgraph Diamond["Аналогия: ромб классов, отдельный пример"]
    A["class A<br>void doSomething()"]
    B["class B extends A<br>doSomething() { ... }"]
    C["class C extends A<br>doSomething() { ... }"]
    D["class D extends B, C<br>Какой doSomething()?"]
    A --> B
    A --> C
    B --> D
    C --> D
    style D fill:#f96
    end
```

Как Java закрывает потребность в множественном наследовании:
- **Реализация нескольких интерфейсов** (`implements A, B, C`) – класс может унаследовать контракты и поведение, но у интерфейсов нет полей экземпляра. Конфликт методов с реализацией возможен.
- **`default`-методы** (с `Java 8`) дают интерфейсам реализацию, но при их конфликте ответственность за выбор перекладывается на программиста.
- **При конфликте `default`-методов конкретный класс без подходящего метода суперкласса обязан предоставить свою реализацию** – компилятор не угадывает за вас, и неоднозначность снова исключена.

```java
public interface Flyable {
    default void move() { System.out.println("Летит"); }
}

public interface Swimmable {
    default void move() { System.out.println("Плывёт"); }
}

// Конфликт — нужно явно разрешить
public class Duck implements Flyable, Swimmable {
    @Override
    public void move() {
        Flyable.super.move(); // явный выбор
    }
}
```

## Q12. (!) В чём разница между абстрактным классом и интерфейсом?

```text
Java 21. Два родственных репозитория должны хранить собственный JdbcTemplate
и вызывать общий алгоритм с protected-точкой расширения. Независимым классам
Order и Document нужен общий контракт аудита. Один из них уже наследует базовый
класс. Сравниваются способы выразить эти две потребности.
```

Базовый класс подходит для общей реализации репозиториев с полем экземпляра. Интерфейс позволяет добавить общий контракт аудита обоим классам, сохранив их существующее наследование.

| Критерий | `abstract class` | `interface` |
|----------|-----------------|-------------|
| Наследование | Одиночное (`extends`) | Множественное (`implements`) |
| Конструктор | Есть | Нет |
| Поля | Любые (включая `private`, mutable) | Только `public static final` |
| Методы | Любые | `public abstract`, `default`, `static`, `private` (с Java 9) |
| Состояние | Может хранить поля экземпляра | Собственных полей экземпляра нет. Поле `static final` может ссылаться на изменяемый объект |
| Когда использовать | Общая реализация для связанных классов | Контракт для несвязанных классов |

```java
// Абстрактный класс — общая реализация для связанных классов
public abstract class AbstractRepository<T> {
    protected final JdbcTemplate jdbc;

    protected AbstractRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Шаблонный метод — общая логика
    public T findById(Long id) {
        return jdbc.queryForObject(getSelectSql(), getRowMapper(), id);
    }

    // Конкретные классы определяют детали
    protected abstract String getSelectSql();
    protected abstract RowMapper<T> getRowMapper();
}

// Интерфейс — контракт для несвязанных классов
public interface Auditable {
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
    String getCreatedBy();
}
```

**Правило выбора**: если нужно **разделить реализацию** между связанными классами — `abstract class`. Если нужно определить **контракт** (возможно для несвязанных классов) — `interface`. Предпочитайте интерфейсы: они дают бoльшую гибкость благодаря множественной реализации.

## Q13. Что такое `default`-методы в интерфейсах?

```java
// Java 8+. Код в одном пакете. Других объявлений label() нет.
interface Base { default String label() { return "base"; } }
interface Detailed extends Base {
    default String label() { return "detailed"; }
}
class Parent { public String label() { return "parent"; } }
class Child extends Parent implements Detailed { }

// В методе:
Detailed item = new Child();
System.out.println(item.label());
```

В примере печатается `parent`. Без метода класса победил бы `Detailed.label()`: этот интерфейс уточняет `Base`.

`default`-метод (с `Java 8`) – метод интерфейса с готовой реализацией прямо в теле интерфейса. Реализация по умолчанию позволяет добавить операцию без правок классов, которые могут её унаследовать. Конфликт с другим `default` или несовместимой одноимённой декларацией может потребовать изменений исходников. Именно так в `Collection` добавили `stream()`:

```java
public interface Collection<E> {
    // Метод стандартного Collection, добавленный в Java 8.
    default Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }
}
```

Правила разрешения конфликтов (когда метод приходит из нескольких мест):
- **Подходящий публичный экземплярный метод класса** имеет приоритет над `default`. Если суперкласс объявляет подходящий абстрактный метод, `default` его не заполняет: конкретному подклассу нужна реализация.
- **Более специфичный интерфейс побеждает менее специфичный** (подынтерфейс важнее своего родителя).
- **Если приоритет неоднозначен** (два независимых интерфейса с одинаковым `default`-методом) — класс обязан явно переопределить метод и при желании вызвать нужную версию через `Интерфейс.super.метод()`.

Подробнее о `Stream API` — [Java Stream API](java-stream-interview.md), о новых возможностях `Java 8` — [Java 8](java-8-interview.md).

## Q14. Что такое `sealed`-классы?

```java
// Java 17 без preview. Один пакет, безымянный модуль.
sealed interface Shape permits Circle, Rectangle {
    double area();
}
record Circle(double radius) implements Shape {
    public double area() { return Math.PI * radius * radius; }
}
record Rectangle(double width, double height) implements Shape {
    public double area() { return width * height; }
}
// Предлагается добавить ещё один верхнеуровневый тип, не меняя Shape.
final class Ellipse implements Shape {
    public double area() { return 0; }
}
```

`Ellipse` не компилируется: он напрямую реализует `Shape` и отсутствует в явном списке `permits`. Для именованного модуля прямой подтип должен быть в том же модуле. В безымянном модуле нужен тот же пакет. `non-sealed` открывает одну из разрешённых ветвей для дальнейших подтипов.

`sealed`-классы (с `Java 17`, `JEP 409`) ограничивают набор классов, которые могут наследоваться от данного класса:

```java
public sealed interface Shape
        permits Circle, Rectangle, Triangle {
    double area();
}

public record Circle(double radius) implements Shape {
    public double area() { return Math.PI * radius * radius; }
}

public record Rectangle(double w, double h) implements Shape {
    public double area() { return w * h; }
}

public final class Triangle implements Shape {
    private final double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    public double area() { return 0.5 * base * height; }
}
```

`sealed` ограничивает прямые подтипы. Начиная с Java 21 компилятор может проверить полноту pattern `switch` по закрытой иерархии и обойтись без `default`, если все варианты покрыты.

## Q15. (!) В чём разница между перегрузкой и переопределением методов?

```java
// Java 21. Код в одном пакете.
class Base {
    String format(Object v) { return "base object"; }
    String format(String v) { return "base string"; }
}
class Child extends Base {
    @Override String format(Object v) { return "child object"; }
    @Override String format(String v) { return "child string"; }
}
// В методе:
Base receiver = new Child();
Object argument = "abc";
System.out.println(receiver.format(argument));
System.out.println(receiver.format((String) argument));
```

Сначала выводится `child object`, затем `child string`. Компиляционный тип аргумента меняет выбор перегрузки, а объект `Child` определяет тело уже выбранного экземплярного метода.

| Критерий | Перегрузка (`overloading`) | Переопределение (`overriding`) |
|----------|--------------------------|-------------------------------|
| Когда | На компиляции выбирается объявление | Переопределение проверяется при компиляции; тело виртуального метода выбирается при вызове |
| Где | В одном типе или среди доступных унаследованных методов | В подтипе |
| Сигнатура | Разные списки параметров | Совпадающая сигнатура или подсигнатура по правилам Java |
| Возвращаемый тип | Может отличаться | Тот же или ковариантный |
| Аннотация | Не требуется | `@Override` (рекомендуется) |
| `static` методы | Могут перегружаться | Не переопределяются (hiding) |

```java
public class OverloadingExample {
    // Перегрузка — разные параметры, одно имя
    public String format(int value) {
        return String.valueOf(value);
    }

    public String format(double value) {
        return String.format("%.2f", value);
    }

    public String format(String value) {
        return "\"" + value + "\"";
    }
}

public class OverridingExample {
    static class Logger {
        public void log(String message) {
            System.out.println("[LOG] " + message);
        }
    }

    static class JsonLogger extends Logger {
        @Override
        public void log(String message) {
            // Переопределение — та же сигнатура, другое поведение
            System.out.println("{\"message\": \"" + message + "\"}");
        }
    }
}
```

Распространённая ошибка: путать перегрузку и переопределение при `equals()`. `public boolean equals(MyClass other)` — это **перегрузка** (другой тип параметра), а не переопределение `equals(Object)`. Всегда используйте `@Override` для проверки компилятором.

## Q16. Что такое статическое и динамическое связывание?

```java
// Java 21. В этом примере классы находятся в одном пакете.
class Animal {
    static String kind() { return "animal"; }
    String sound() { return "unknown"; }
}
class Dog extends Animal {
    static String kind() { return "dog"; }
    @Override String sound() { return "bark"; }
}
// В методе:
Animal animal = new Dog();
System.out.println(animal.kind());
System.out.println(animal.sound());
```

При компиляции определяется, какое объявление подходит для вызова. Для одноимённых `static`-методов классов выбор зависит от квалификатора, а не от фактического класса объекта. В примере `animal.kind()` печатает `animal`. Обычная форма записи для этого вызова: `Animal.kind()`.

При виртуальном вызове фактический класс получателя может дать другую реализацию уже выбранного экземплярного метода. Поэтому `animal.sound()` печатает `bark`. Перегрузка повторно в рантайме не разрешается.

Конструкторы, вызов через `super` и закрытые методы не участвуют в обычной диспетчеризации переопределений. `final` запрещает переопределение, но сам по себе не гарантирует конкретной JVM-инструкции. Таблицы виртуальных методов и девиртуализация относятся к реализации JVM. Правила вызова описаны в [JLS §15.12](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12).

## Q17. (!) В чём разница между Downcasting и Upcasting?

```java
// Java 16 без preview. Обе ветви проверяются независимо.
class Animal { }
class Dog extends Animal { void fetch() { } }
class Cat extends Animal { }
// В методе:
Animal pet = new Dog();
if (pet instanceof Dog d) {
    d.fetch();
}
Cat other = (Cat) pet;
```

Проверка с `instanceof` входит в ветку для `Dog`. Последующий каст к `Cat` завершится `ClassCastException`.

Это два направления приведения типа вдоль иерархии наследования:

- **Upcasting** — приведение от подкласса к суперклассу (вверх по иерархии: `Dog` → `Animal`). Делается **неявно** и **всегда безопасно**: любой `Dog` гарантированно является `Animal`, поэтому компилятору проверять нечего.
- **Downcasting** – приведение от суперкласса к подклассу (вниз: `Animal` → `Dog`). Требует **явного каста** и **потенциально опасно**: компилятор не может гарантировать, что внутри ссылки `Animal` лежит именно `Dog`. Если ненулевой объект несовместим с целевым типом, вызов завершится `ClassCastException`. Явное приведение `null` к ссылочному типу возвращает `null`, а `instanceof` даёт `false`.

```java
// Upcasting — неявное, всегда безопасное
Animal animal = new Dog("Бобик", 3, "Лабрадор"); // Dog → Animal

// Downcasting — явное, потенциально опасное
Dog dog = (Dog) animal;  // Тип объекта Dog

// Безопасный downcasting с instanceof
if (animal instanceof Dog d) {  // pattern matching (Java 16+)
    d.fetch();  // Переменная d имеет тип Dog
}

Cat cat = (Cat) animal;  // ClassCastException
```

```mermaid
classDiagram
    Animal <|-- Dog
    Animal <|-- Cat
```

**Совет**: если вы часто используете `instanceof` и downcasting — это code smell. Пересмотрите дизайн в пользу полиморфизма. Исключение — pattern matching в `switch` с `sealed`-классами.

## Q18. Что такое ковариантный возвращаемый тип?

```java
class Animal {
    Animal create() { return new Animal(); }
}
class Dog extends Animal {
    @Override Dog create() { return new Dog(); }
}
// В методе варианты присваивания проверяются отдельно:
Animal a = new Dog();
Dog d = new Dog();
// 1. Dog first = a.create();
// 2. Dog second = d.create();
```

Компилируется строка 2. В строке 1 компиляционный тип вызова `a.create()` равен `Animal`, хотя в рантайме реализация `Dog.create()` создаёт `Dog`.

С `Java 5` переопределённый метод может возвращать **более специфичный тип** (подтип возвращаемого типа родителя):

```java
public class Animal {
    public Animal create() {
        return new Animal();
    }
}

public class Dog extends Animal {
    @Override
    public Dog create() {  // Ковариантный возврат: Dog вместо Animal
        return new Dog();
    }
}
```

Это полезно в паттерне Builder и методах-фабриках — позволяет клиентскому коду работать с конкретным типом без явного приведения.

## Q19. (!) Принцип единственной ответственности (`SRP`)

```text
Бухгалтерия меняет формулу зарплаты, команда платформы меняет схему хранения,
а отдел коммуникаций меняет канал отчёта. Три изменения выпускаются независимо,
но сейчас каждое затрагивает Employee. Нужно один раз изменить способ
рассылки и оставить расчёт и сохранение без правок.
```

Выделение расчёта, хранения и уведомления по владельцам правил позволяет сменить доставку отчёта без правок формулы и схемы хранения.

**Single Responsibility Principle**: каждый класс должен иметь **одну причину для изменения** (одну зону ответственности).

```java
// Нарушение SRP: класс отвечает и за данные, и за сохранение, и за отправку
public class Employee {
    public void calculatePay() { /* бизнес-логика */ }
    public void saveToDatabase() { /* persistence */ }
    public void sendReport() { /* notification */ }
}

// Соблюдение SRP: каждый класс — одна ответственность
public class Employee {
    private String name;
    private BigDecimal salary;
    // Только данные и бизнес-логика домена
    public BigDecimal calculatePay() { return salary; }
}

public class EmployeeRepository {
    public void save(Employee employee) { /* persistence */ }
}

public class EmployeeNotificationService {
    public void sendReport(Employee employee) { /* notification */ }
}
```

На собеседовании обычно просят привести пример нарушения SRP из реальной практики. Типичный случай — god-class `UserService`, который содержит регистрацию, аутентификацию, профиль, уведомления и статистику.

## Q20. (!) Принцип открытости/закрытости (`OCP`)

```text
Regular и VIP уже работают, новый тариф Premium понадобится в следующем релизе.
Тариф выбирается по типу клиента. Состав приложения можно менять через реестр
стратегий. Требование состоит в добавлении тарифа без изменения алгоритма
оформления заказа и реализации прежних тарифов.
```

**Open/Closed Principle**: классы должны быть **открыты для расширения, но закрыты для модификации**. То есть добавление нового поведения должно сводиться к написанию *нового* кода, а не к правке уже работающего и оттестированного. Точка расширения локализует изменение по выбранной оси. В примере новый класс реализует `DiscountStrategy`, а в точке сборки появляется регистрация `Premium`. Алгоритм оформления и реализации прежних тарифов сохраняются. Тесты новых правил и маршрутизации по-прежнему нужны.

```java
// Нарушение OCP: добавление нового типа требует изменения существующего кода
public class DiscountCalculator {
    public double calculate(String customerType, double amount) {
        if ("regular".equals(customerType)) return amount * 0.95;
        if ("vip".equals(customerType)) return amount * 0.85;
        if ("premium".equals(customerType)) return amount * 0.80; // новый тип → меняем класс
        return amount;
    }
}

// Соблюдение OCP: расширение через новые классы, без изменения существующих
public interface DiscountStrategy {
    double apply(double amount);
}

public class RegularDiscount implements DiscountStrategy {
    public double apply(double amount) { return amount * 0.95; }
}

public class VipDiscount implements DiscountStrategy {
    public double apply(double amount) { return amount * 0.85; }
}

// Новый тариф.
public class PremiumDiscount implements DiscountStrategy {
    public double apply(double amount) { return amount * 0.80; }
}
```

В обоих выпусках заказ получает собранный реестр и выполняет один и тот же поиск по `customerType`. Меняется сборка реестра. В примере неизвестному типу положена исходная сумма.

```java
// Java 21. DiscountStrategy и классы тарифов объявлены выше.
import java.util.HashMap;
import java.util.Map;

record Checkout(Map<String, DiscountStrategy> discounts) {
    double total(String customerType, double amount) {
        return discounts.getOrDefault(customerType, value -> value).apply(amount);
    }
}

// В точке сборки, внутри метода.
Map<String, DiscountStrategy> tariffs = new HashMap<>(Map.of(
    "regular", new RegularDiscount(),
    "vip", new VipDiscount()
));
tariffs.put("premium", new PremiumDiscount());
var checkout = new Checkout(Map.copyOf(tariffs));
if (checkout.total("premium", 1000) != 800.0) {
    throw new AssertionError("Premium должен дать итог 800");
}
```

```mermaid
graph LR
    Order["Оформление заказа"] --> Rate["Расчёт тарифа"]
    Rate --> Regular["Regular"]
    Rate --> VIP["VIP"]
    New["Новый тариф Premium"]
```

OCP тесно связан с паттерном Strategy — см. [Design Patterns](../../design-patterns/design-patterns-interview.md).

## Q21. (!) Принцип подстановки Лисков (`LSP`)

```java
// Контракт Rectangle: setWidth меняет только ширину, setHeight только высоту.
class Rectangle {
    int width, height;
    void setWidth(int w) { width = w; }
    void setHeight(int h) { height = h; }
    int area() { return width * height; }
}
class Square extends Rectangle {
    @Override void setWidth(int w) { width = height = w; }
    @Override void setHeight(int h) { width = height = h; }
}
// В методе:
Rectangle r = new Square();
r.setWidth(5);
r.setHeight(10);
System.out.println(r.area());
```

Печатается 100. После второго вызова квадрат имеет стороны 10 и 10. Клиент по контракту `Rectangle` рассчитывал на 5 и 10, то есть на площадь 50. Нарушение связано с контрактом изменения размеров.

**Liskov Substitution Principle**: объект подтипа должен быть **взаимозаменяем** с объектом базового типа без нарушения корректности программы. Иными словами, подкласс обязан соблюдать контракт родителя: не усиливать предусловия, не ослаблять постусловия и не преподносить вызывающему коду неожиданных сюрпризов. Если это не так — наследование выбрано неправильно.

```java
// Классический пример нарушения LSP: квадрат — не прямоугольник
public class Rectangle {
    protected int width, height;

    public void setWidth(int w) { this.width = w; }
    public void setHeight(int h) { this.height = h; }
    public int area() { return width * height; }
}

public class Square extends Rectangle {
    @Override
    public void setWidth(int w) {
        this.width = w;
        this.height = w; // Нарушение LSP: неожиданный побочный эффект
    }

    @Override
    public void setHeight(int h) {
        this.width = h;
        this.height = h;
    }
}

// Метод клиента, рассчитанный на контракт Rectangle:
void resize(Rectangle r) {
    r.setWidth(5);
    r.setHeight(10);
    if (r.area() != 50) throw new IllegalStateException("Размеры изменились");
}
```

**Правило**: если `B extends A`, то везде, где используется `A`, можно подставить `B` без сюрпризов. Если подстановка ломает контракт, измените модель. Например, квадрат и прямоугольник могут реализовать общий контракт `Shape.area()` без обязательств по независимому изменению сторон.

## Q22. (!) Принцип разделения интерфейса (`ISP`)

```text
Планировщик вызывает только work(). Модуль ухода вызывает eat() и sleep()
для людей. Robot умеет работать, но его вынуждают реализовать все методы
Worker. Общий сценарий обслуживания, применённый к Robot, получает
UnsupportedOperationException на вызове eat().
```

Планировщику достаточно `Workable`, а модуль ухода может принимать `Feedable` и `Sleepable`. `Robot` больше не нужен фиктивный контракт обслуживания.

**Interface Segregation Principle**: клиенты не должны зависеть от методов, которые они не используют. Группируйте операции по потребностям клиентов. Например, `eat()` и `sleep()` могут составить один контракт, если модуль ухода всегда использует обе. Это правило применимо к любому клиентскому API, включая API абстрактного класса.

```java
// Нарушение ISP: "толстый" интерфейс
public interface Worker {
    void work();
    void eat();
    void sleep();
}

// Робот не ест и не спит — вынужден бросать исключения
public class Robot implements Worker {
    public void work() { /* OK */ }
    public void eat() { throw new UnsupportedOperationException(); }  // Проблема
    public void sleep() { throw new UnsupportedOperationException(); } // Проблема
}

// Соблюдение ISP: разделённые интерфейсы
public interface Workable { void work(); }
public interface Feedable { void eat(); }
public interface Sleepable { void sleep(); }

public class Human implements Workable, Feedable, Sleepable {
    public void work() { /* ... */ }
    public void eat() { /* ... */ }
    public void sleep() { /* ... */ }
}

public class Robot implements Workable {
    public void work() { /* ... */ }
    // Не нужно реализовывать ненужные методы
}
```

## Q23. (!) Принцип инверсии зависимостей (`DIP`)

```text
OrderService реализует бизнес-правило «созданный заказ нужно сохранить».
Сейчас сервис напрямую создаёт MySqlOrderRepository. Тест должен пройти
без подключения к MySQL, а смена хранилища не должна менять правило.
Сборку графа объектов можно вынести в отдельную точку запуска.
```

**Dependency Inversion Principle**: модули верхнего уровня не должны зависеть от модулей нижнего уровня. Оба должны зависеть от **абстракций**.

```java
// Нарушение DIP: бизнес-логика зависит от конкретной реализации
public class OrderService {
    private final MySqlOrderRepository repository = new MySqlOrderRepository(); // жёсткая зависимость

    public void createOrder(Order order) {
        repository.save(order);
    }
}

// Соблюдение DIP: зависимость от абстракции, инъекция через конструктор
public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(Long id);
}

public class OrderService {
    private final OrderRepository repository; // зависимость от абстракции

    public OrderService(OrderRepository repository) {
        this.repository = repository; // инъекция зависимости
    }

    public void createOrder(Order order) {
        repository.save(order);
    }
}
```

```mermaid
graph LR
    Order["OrderService"] --> MySQL["MySqlOrderRepository"]
    Test["Модульный тест"] --> Order
    Goal["Тест без подключения к MySQL"]
```

Порт `OrderRepository` выражает потребность приложения. Адаптер MySQL реализует этот порт, а точка сборки передаёт его сервису. В тесте можно передать реализацию в памяти. Конструкторная инъекция помогает собрать зависимости, но сама по себе не меняет их направление. Передача конкретного `MySqlOrderRepository` через конструктор оставила бы зависимость сервиса от инфраструктуры.

## Q24. Принцип `DRY`

```text
API и пакетный импорт проверяют один и тот же согласованный лимит заказа.
Недавно API обновили до 50 позиций, импорт остался на 40. Рядом есть численно
равный лимит размера каталога, который назначает другая команда и меняет
по собственному регламенту.
```

Лимит заказа должен использовать одно правило для API и импорта. Лимит каталога остаётся отдельным правилом, поскольку может меняться независимо.

**Don't Repeat Yourself** — каждый элемент знания должен иметь единственное, однозначное представление в системе.

Нарушение `DRY`:
- Копирование кода (copy-paste programming)
- Дублирование бизнес-правил в разных слоях
- Повторение конфигурации

Способы устранения:
- Выделение общего кода в метод, класс или утилиту
- Использование шаблонов (`Template Method`, `Strategy`)
- Вынесение конфигурации в единый источник (`application.yml`)
- `@ConfigurationProperties` в Spring для типобезопасной конфигурации

Важно: DRY — это про **знание**, а не про код. Два одинаковых фрагмента кода, представляющие разные бизнес-правила, **не являются** нарушением DRY.

## Q25. Принцип `KISS`

```text
Требуется отформатировать два поля в одном обработчике. Входной формат
фиксирован, расширения и подмена форматирования не нужны. Оба решения дают
одинаковый результат в тестах. Один вариант укладывается в один метод,
другой требует фабрику, реестр стратегий и абстрактный базовый класс.
```

При заданных требованиях одного метода достаточно. Фабрика и реестр потребуют сопровождать дополнительные связи без пользы для текущего поведения.

**Keep It Simple, Stupid** — простота решения важнее его "элегантности".

Признаки нарушения `KISS`:
- Абстракция ради абстракции (интерфейс с единственной реализацией "на будущее")
- Глубокие иерархии наследования (5+ уровней)
- Over-engineered паттерны: `AbstractSingletonProxyFactoryBean` (реальный класс в Spring!)
- Преждевременная оптимизация

Совет: начните с самого простого решения. Усложняйте только когда появится реальная необходимость.

## Q26. Принцип `YAGNI`

```text
Согласованный релиз поддерживает PostgreSQL. Переезд на другое хранилище
не запланирован, интеграции с другими СУБД нет. Предлагают сейчас реализовать
и сопровождать пять адаптеров, хотя в текущей поставке заработает только один.
```

Для текущего релиза нужен адаптер PostgreSQL. Остальные реализации пока добавят только расходы на разработку и проверки. Наличие небольшого порта можно оценить отдельно, например по пользе для тестирования.

**You Aren't Gonna Need It** — не добавляйте функциональность, пока она действительно не понадобится.

```java
// Нарушение YAGNI: написали поддержку 5 баз данных "на всякий случай"
public interface UserRepository {
    void save(User user);
}
public class MySqlUserRepository implements UserRepository { /* ... */ }
public class PostgresUserRepository implements UserRepository { /* ... */ }
public class MongoUserRepository implements UserRepository { /* ... */ }
public class CassandraUserRepository implements UserRepository { /* ... */ }
public class RedisUserRepository implements UserRepository { /* ... */ }
// В проекте используется только PostgreSQL...
```

YAGNI, KISS и DRY работают в связке: не дублируй, не усложняй, не делай лишнего.

## Q27. Что такое модификаторы доступа в Java?

```java
// Java 21, Base и Child в разных пакетах одного модуля.
// Base.java:
package base;
public class Base { protected int count; }
// Child.java:
package client;
class Child extends base.Base {
    int fromChild(Child child) { return child.count; }
    int fromBase(base.Base base) { return base.count; }
}
```

Компилируется `fromChild`. В другом пакете для обращения из подкласса к `protected`-члену экземпляра тип получателя должен быть самим подклассом или его подтипом. Получатель типа `Base` этому условию не соответствует.

Модификаторы доступа управляют **видимостью** класса, поля или метода — то есть тем, какой код имеет право к ним обращаться. Это основной инструмент инкапсуляции: чем уже доступ, тем меньше у внешнего кода возможностей завязаться на детали реализации. `Java` предоставляет четыре уровня, от самого закрытого к самому открытому:

| Модификатор | Область видимости |
|------------|-------------------|
| `private` | Код внутри охватывающего класса верхнего уровня, включая вложенные классы |
| `package-private` (по умолчанию) | В пределах пакета |
| `protected` | Пакет + подклассы |
| `public` | При доступности типа. Между именованными модулями учитываются читаемость модуля и экспорт пакета |

**Практическое правило — давать минимально необходимый доступ:**
- поля — почти всегда `private` (инкапсуляция);
- методы публичного API — `public`;
- вспомогательные методы — `private`;
- методы, предназначенные для переопределения в подклассах, — `protected`;
- утилитарные классы, нужные только внутри пакета, — `package-private`.

## Q28. Какие ещё модификаторы есть в Java?

```java
// Java 17. Оба потока используют один экземпляр Control.
class Control {
    static final int LIMIT = 100;
    volatile boolean stopped;
    final java.util.List<String> labels = new java.util.ArrayList<>();
    synchronized void stop() { stopped = true; }
}
// Один поток вызывает stop(), другой читает stopped без блока synchronized.
// Отдельно сравниваются labels.add("new") и присваивание нового списка в labels.
```

`final` фиксирует ссылку `labels`, поэтому добавление элемента допустимо, а переназначение поля нет. Запись в `stopped` публикуется читающему потоку через `volatile`. Метод `stop()` захватывает монитор текущего экземпляра.

| Модификатор | Применение | Смысл |
|------------|-----------|-------|
| `static` | Поля, методы, классы | Принадлежит классу, а не экземпляру |
| `final` | Переменные, методы, классы | Переменной нельзя присвоить новое значение после инициализации. Метод нельзя переопределить или скрыть, класс нельзя расширить |
| `abstract` | Классы, методы | Класс нельзя создать напрямую, при этом все его методы могут иметь тела. У абстрактного метода тела нет, а у конкретного подтипа должна быть совместимая реализация, своя или унаследованная |
| `synchronized` | Методы, блоки | Монопольный доступ потока (подробнее — [Java Concurrency](java-concurrency-interview.md)) |
| `volatile` | Поля | Запись предшествует последующим чтениям того же поля в порядке синхронизации. Составная операция вроде `count++` не становится атомарной |
| `transient` | Поля | Исключение из сериализации |
| `native` | Методы | Реализация на нативном языке (JNI) |
| `strictfp` | Классы, методы | С Java 17 все вычисления float/double уже строгие; модификатор не меняет поведение |

## Q29. (!) В чем разница между `Stack` и `Heap`?

```java
// Логическая модель JVMS. Физическое размещение после JIT не оценивается.
record User(String name, int age) { }
static User create() {
    int age = 30;
    User user = new User("Иван", age);
    return user;
}
// В вызывающем методе:
User saved = create();
System.out.println(saved.age());
```

При возврате из `create()` кадр вызова снимается. Ссылка `saved` удерживает доступ к возвращённому объекту, поэтому чтение `saved.age()` печатает 30. Модель памяти не требует физически размещать каждую локальную переменную в стеке.

Это две области памяти JVM с разным назначением. **Stack** — отдельный стек кадров вызовов каждого потока; кадры добавляются и снимаются при вызове и возврате методов. **Heap** — общая куча, где обычно размещаются объекты и массивы, управляемые сборщиком мусора. Физическое расположение каждого локального значения может меняться из-за оптимизаций JVM.

| Критерий | Stack | Heap |
|----------|-------|------|
| Что хранит | Кадры вызовов и их локальное состояние | Объекты и массивы в обычной модели исполнения |
| Размер | Задаётся для стека потока, например `-Xss` | Настраивается, например `-Xmx` |
| Управление памятью | Кадр освобождается при возврате | Объекты освобождает GC |
| Область видимости | Поток (каждый поток — свой стек) | Общая для всех потоков |
| Управление | Автоматическое (LIFO) | Сборщик мусора (GC) |
| Пример нехватки памяти | `StackOverflowError` при превышении допустимой глубины. В предусмотренных JVMS случаях выделение стека может дать `OutOfMemoryError` | `OutOfMemoryError` при невозможности разместить объект |

```java
public class MemoryExample {
    public static void main(String[] args) {     // кадр вызова — в стеке потока
        int x = 42;                               // локальное значение; JVM может его оптимизировать
        String name = "Java";                     // локальная ссылка
                                                  // "Java" (объект) → Heap (String pool)
        User user = new User("Иван", 30);         // локальная ссылка
                                                  // new User(...) → Heap
    }
}
```

```mermaid
graph LR
    Caller["Вызывающий метод"] --> Create["create(): age, user"]
    Create -->|"return user"| Caller
    Create --> New["Объект User с age = 30"]
```

## Q30. Как передаются данные в Java — по ссылке или по значению?

```java
static void modify(int count, java.util.List<String> list) {
    count++;
    list.add("b");
    list = new java.util.ArrayList<>();
    list.add("c");
}
// В вызывающем методе:
int count = 1;
var values = new java.util.ArrayList<>(java.util.List.of("a"));
modify(count, values);
System.out.println(count + " " + values);
```

Печатается `1 [a, b]`. Параметр `count` получает копию числа. `list.add("b")` меняет общий объект, а `list.add("c")` уже работает с другим списком после переназначения параметра.

`Java` **всегда** передаёт аргументы **по значению**:

- **Примитивы**: копируется значение → изменение копии не влияет на оригинал
- **Объекты**: копируется **ссылка** (не объект!) → можно изменить объект через копию ссылки, но нельзя заменить саму ссылку

```java
public void swap(int a, int b) {
    int temp = a; a = b; b = temp;
    // Не влияет на вызывающий код — a и b — копии
}

public void modify(List<String> list) {
    list.add("новый элемент"); // Изменяет оригинальный объект ✓
    list = new ArrayList<>();  // Не влияет на оригинальную ссылку ✗
}
```

На собеседовании часто путают "передачу ссылки по значению" с "передачей по ссылке". Ключевое отличие: в `Java` нельзя сделать `swap(a, b)` для объектов (как в C++ с `&`), потому что переназначение параметра внутри метода не затронет вызывающий код.

## Q31. (!) Какие есть методы у класса `Object`?

```java
// Java 21, обычное выполнение без конкурентных изменений.
record Key(int id) { }
Object a = new Key(7);
Object b = new Key(7);
System.out.println(a == b);
System.out.println(a.equals(b));
System.out.println(a.hashCode() == b.hashCode());
System.out.println(a.getClass().getSimpleName());
```

В порядке вызовов получаются `false`, `true`, `true` и `Key`. Переменные ссылаются на разные экземпляры, а сгенерированный `equals` сравнивает значение компонента.

В Java `Object` является корнем иерархии классов. У массива, как и у экземпляра класса, доступны методы `Object`. Его методы:

| Метод | Назначение |
|-------|-----------|
| `equals(Object)` | Логическое равенство объектов |
| `hashCode()` | Хеш-код (контракт с `equals`) |
| `toString()` | Строковое представление |
| `getClass()` | Метаданные класса (`Class<?>`) |
| `clone()` | Поверхностная копия (требует `Cloneable`) |
| `finalize()` | Устаревший метод финализации, вызов не гарантирован. Deprecated с Java 9, помечен к удалению начиная с Java 18 |
| `wait()` / `notify()` / `notifyAll()` | Ожидание и уведомление через монитор. Вызывающий поток должен владеть этим монитором |

Контракт `equals` + `hashCode`:
- Если `a.equals(b)`, то `a.hashCode() == b.hashCode()`
- Обратное **не гарантировано** (коллизии хешей допустимы)
- При переопределении `equals` **всегда** переопределяйте `hashCode`

Подробнее о `equals`/`hashCode` — [Java Core](java-core-interview.md).

## Q32. Почему `String` является `immutable`?

```java
String first = "Hello";
String second = first;
first.concat(" World");
System.out.println(first + "/" + second);

StringBuilder builder = new StringBuilder("Hello");
StringBuilder alias = builder;
builder.append(" World");
System.out.println(alias);
```

Печатаются `Hello/Hello` и `Hello World`. `concat` возвращает значение, которое здесь отбрасывается. `append` меняет объект, общий для двух ссылок.

`String` в `Java` неизменяем по дизайну — у него просто нет методов, меняющих внутренние данные. Это не случайность, а осознанное решение, у которого четыре практических причины:

1. **String pool** — JVM кеширует строковые литералы и переиспользует один объект на одинаковые значения. Если бы строки были мутабельны, изменение одной строки затронуло бы все ссылки на тот же объект в пуле.
2. **Безопасность хеш-кода** – Хеш строки зависит от её содержимого, поэтому остаётся стабильным при использовании строки как ключа `HashMap`. Кеширование хеша относится к реализации.
3. **Потокобезопасность** – после корректного создания неизменяемое содержимое можно читать из разных потоков. Синхронизация обновления переменной, которая хранит ссылку, остаётся отдельным вопросом.
4. **Безопасность** – проверенное строковое значение, например имя ресурса, остаётся тем же, пока используется этот объект. Состояние самого ресурса при этом может меняться.

```java
String s = "Hello";
s.concat(" World"); // НЕ меняет s — возвращает новый объект
System.out.println(s); // "Hello"

// Для мутабельных строк — StringBuilder (не thread-safe) или StringBuffer (thread-safe)
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World"); // Изменяет sb на месте
```

Подробнее — [Java String](java-string-interview.md).

## Q33. Что такое `Enum` и как его использовать в ООП?

```java
enum OrderStatus {
    NEW(true), SHIPPED(false);
    private final boolean cancellable;
    OrderStatus(boolean cancellable) { this.cancellable = cancellable; }
    boolean isCancellable() { return cancellable; }
}
// В методе; обе ссылки относятся к одному загруженному типу:
OrderStatus first = OrderStatus.NEW;
OrderStatus second = OrderStatus.valueOf("NEW");
System.out.println((first == second) + " " + second.isCancellable());
```

Пример выводит `true true`: `valueOf("NEW")` возвращает ту же константу, у которой `cancellable` равен `true`.

`Enum` — специальный тип класса для определения набора именованных констант. В отличие от примитивных констант, `enum` обеспечивает типобезопасность, может содержать поля, методы и реализовывать интерфейсы.

```java
public enum OrderStatus implements Displayable {
    NEW("Новый", true),
    PROCESSING("В обработке", true),
    SHIPPED("Отправлен", false),
    DELIVERED("Доставлен", false),
    CANCELLED("Отменён", false);

    private final String displayName;
    private final boolean cancellable;

    OrderStatus(String displayName, boolean cancellable) {
        this.displayName = displayName;
        this.cancellable = cancellable;
    }

    public boolean isCancellable() { return cancellable; }

    @Override
    public String getDisplayName() { return displayName; }
}
```

`OrderStatus.values()` возвращает массив всех констант в порядке объявления. `OrderStatus.valueOf("NEW")` ищет одну константу по точному имени. Для неизвестного имени он выбросит `IllegalArgumentException`.

```java
// Для полного OrderStatus из предыдущего примера.
String queue = switch (status) {
    case NEW, PROCESSING -> "fulfillment";
    case SHIPPED, DELIVERED, CANCELLED -> "archive";
};
```

Особенности, о которых стоит знать:
- от `enum` нельзя наследоваться в пользовательском коде; при наличии тел у констант он может иметь внутренние подклассы. Тип неявно `extends Enum<E>` — поэтому добавить ему ещё один суперкласс невозможно, но интерфейсы реализовывать можно.
- У каждого загруженного типа перечисления своя идентичность констант, которые создаются при инициализации класса. Ссылки на одну константу можно сравнить через `==`. Изменяемые поля константы требуют такой же координации между потоками, как поля обычного объекта.
- Поддерживает `abstract`-методы: можно задать своё поведение для каждой константы (strategy per constant), не плодя `if`/`switch`.
- Часто используется для State Machine и Strategy — подробнее в [Design Patterns](../../design-patterns/design-patterns-interview.md).

## Q34. Что такое `Reflection`?

```java
// Java 21 без Security Manager. Класс и вызывающий код в одном безымянном модуле.
class User {
    private int age = 20;
    public int getAge() { return age; }
}
// В методе, объявив throws ReflectiveOperationException:
User user = new User();
var getter = User.class.getDeclaredMethod("getAge");
var field = User.class.getDeclaredField("age");
if (field.trySetAccessible()) {
    field.set(user, 30);
}
System.out.println(getter.invoke(user));
```

Наличие метаданных о `age` само по себе не разрешает читать поле. В одном безымянном модуле `trySetAccessible()` вернёт `true`, а вызов через `getter` выведет `30`. Для закрытого пакета чужого именованного модуля попытка может вернуть `false`. Одного экспорта пакета для доступа к закрытому полю недостаточно.

**Reflection** — механизм Java для изучения типов и обращения к членам во время выполнения. Доступ к закрытым членам зависит от правил доступа и открытости модулей.

```java
Class<?> clazz = Class.forName("com.example.User");
Object user = clazz.getDeclaredConstructor(String.class).newInstance("Иван");

Method method = clazz.getDeclaredMethod("getName");
String name = (String) method.invoke(user);

Field field = clazz.getDeclaredField("age");
if (field.trySetAccessible()) { // Java 9+: проверяем, разрешено ли снять проверку доступа
    field.set(user, 30);
}
```

Где используется:
- `Spring` — DI, `@Autowired`, создание бинов
- `Hibernate`/JPA — маппинг полей на колонки
- `JUnit` — вызов тестовых методов
- Сериализация (`Jackson`, `Gson`)

Ограничения:
- Модульная система (`Java 9+`) ограничивает доступ к закрытым членам чужих модулей
- Стоимость reflection зависит от вызова и оптимизаций; в горячем коде её измеряют
- Нарушает инкапсуляцию — используйте только когда действительно необходимо

## Q35. Какова цель интерфейса `Serializable`?

```java
// Java 21. Стандартные ObjectOutputStream и ObjectInputStream.
// Локальный round trip, тот же класс, без пользовательских hooks.
class User implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    String name = "Иван";
    transient String sessionNote = "локальная заметка";
    int age = 30;
}
// В поток передаётся new User(). Какие значения прочитаются обратно?
```

Восстановленный объект содержит `name = "Иван"`, `age = 30`, `sessionNote = null`. Инициализатор `sessionNote` при чтении обычного сериализуемого класса не выполняется. Конструктор первого несериализуемого суперкласса выполняется.

`Serializable` – маркерный интерфейс, который стандартная объектная сериализация Java использует для проверки типа. В записываемом графе каждый сохраняемый объект должен удовлетворять правилам сериализации.

```java
public class User implements Serializable {
    private static final long serialVersionUID = 1L; // контроль версии

    private String name;
    private transient String sessionNote; // исключено из сериализации по умолчанию
    private int age;
}
```

Ключевые моменты:
- `serialVersionUID` — идентификатор версии класса; если не указан, генерируется автоматически и может сломать десериализацию при изменении класса
- Сериализация по умолчанию записывает нестатические поля без `transient`. Для `transient`-поля при чтении обычного `Serializable`-класса останется значение по умолчанию, если пользовательский код его не восстановил.
- Подклассы `Serializable`-класса тоже сериализуемы
- Для тонкой настройки — `Externalizable` или кастомные `writeObject`/`readObject`

В современных проектах `Java Serialization` часто заменяют на `JSON` (`Jackson`), `Protocol Buffers` или `Avro`. Подробнее — [Java Serialization](java-serialization-interview.md).

## Q36. Что такое immutable объекты и как их создавать?

```java
// Java 21. Элементы списка String неизменяемы, сам исходный список изменяемый.
record Profile(java.util.List<String> tags) { }
// В методе:
var source = new java.util.ArrayList<>(java.util.List.of("new"));
var profile = new Profile(source);
source.add("vip");
System.out.println(profile.tags());
// Сравнивается с вариантом, где в конструкторе применён List.copyOf(tags).
```

Простой `Profile` печатает `[new, vip]`: поле record хранит ту же ссылку. Если компактный конструктор делает `tags = List.copyOf(tags)`, результат `[new]`. Для списка строк достаточно неизменяемой копии контейнера. Элементы изменяемых типов потребовали бы собственной защиты.

**Immutable объект** – объект, состояние которого нельзя изменить после создания. Операция преобразования возвращает результат, иногда переиспользуя тот же объект, а исходный остаётся прежним (так устроены `String`, `Integer`, `BigDecimal`). Это упрощает совместное использование между потоками, если все наблюдаемые данные тоже неизменяемы.

### Правила создания immutable-класса

1. Запретить подклассам менять наблюдаемое состояние: часто для этого делают класс `final`
2. Поля состояния обычно делают `private final`
3. Не предоставлять операций, меняющих наблюдаемое состояние
4. Изменяемые данные защищать копированием при приёме и возврате

В двух реализациях `Money` принимается обычный `BigDecimal`. Класс допускает наследование, поэтому конструкторы явно отклоняют подтипы. Подтип может добавить изменяемое состояние и переопределить, например, `toString()`. Сохранение ссылки на такой объект сделало бы наблюдаемое представление денег изменяемым.

```java
public final class Money {
    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        if (Objects.requireNonNull(amount).getClass() != BigDecimal.class) {
            throw new IllegalArgumentException("Ожидается экземпляр BigDecimal");
        }
        this.amount = amount;
        this.currency = Objects.requireNonNull(currency);
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Разные валюты");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public BigDecimal getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
}

// С Java 16+ — record с неизменяемыми компонентами
public record Money(BigDecimal amount, Currency currency) {
    public Money {
        if (Objects.requireNonNull(amount).getClass() != BigDecimal.class) {
            throw new IllegalArgumentException("Ожидается экземпляр BigDecimal");
        }
        Objects.requireNonNull(currency);
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Разные валюты");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }
}
```

Преимущества immutable:
- Параллельное чтение корректно сконструированного неизменяемого состояния
- Безопасны как ключи в `HashMap`
- Отсутствие побочных эффектов → проще рассуждать о коде
- Можно свободно кешировать и разделять между потоками

## Q37. Что такое анонимные классы и лямбда-выражения?

```java
// Java 8+. Вызов Demo.run() выполняется один раз.
class Demo {
    String name = "outer";
    void run() {
        Runnable anonymous = new Runnable() {
            String name = "inner";
            @Override public void run() { System.out.println(this.name); }
        };
        Runnable lambda = () -> System.out.println(this.name);
        anonymous.run();
        lambda.run();
    }
}
```

Печатаются `inner`, затем `outer`. В анонимном классе `this` относится к его экземпляру. В лямбде значение `this` берётся из окружающего метода.

**Анонимный класс** — безымянная реализация интерфейса или подкласса, объявленная в месте использования:

```java
// Анонимный класс
Comparator<String> anonymousOrder = new Comparator<String>() {
    @Override
    public int compare(String s1, String s2) {
        return Integer.compare(s1.length(), s2.length());
    }
};

// Лямбда (Java 8+) — краткая форма для функциональных интерфейсов
Comparator<String> lambdaOrder = (s1, s2) -> Integer.compare(s1.length(), s2.length());

// Ссылка на метод
Comparator<String> comparator = Comparator.comparingInt(String::length);
```

Различия:

| Критерий | Анонимный класс | Лямбда |
|----------|----------------|--------|
| Тип | Может расширять класс или интерфейс | Только функциональный интерфейс |
| `this` | Ссылается на анонимный класс | Ссылается на внешний класс |
| Типичная трансляция `javac` | Отдельный `.class`-файл | Инструкция `invokedynamic` |
| Состояние и захват | Может объявлять поля. Внешние локальные переменные должны быть `final` или effectively final | Может обращаться к полям внешнего объекта. Захватываемые локальные переменные имеют те же ограничения |

Подробнее о лямбдах и `Stream API` — [Java 8](java-8-interview.md) и [Java Stream API](java-stream-interview.md).

## Q38. В чём разница между `Comparable` и `Comparator`?

```java
// Java 21. Employee сравнивает равенство по обоим компонентам record.
record Employee(String name, int salary) implements Comparable<Employee> {
    public int compareTo(Employee other) {
        return Integer.compare(salary, other.salary);
    }
}
// В методе:
var staff = new java.util.TreeSet<Employee>();
staff.add(new Employee("Анна", 100));
staff.add(new Employee("Борис", 100));
System.out.println(staff.size());
```

| Критерий | `Comparable<T>` | `Comparator<T>` |
|----------|----------------|----------------|
| Пакет | `java.lang` | `java.util` |
| Метод | `compareTo(T)` | `compare(T, T)` |
| Место реализации | В самом классе | Отдельно |
| Количество | Одна "естественная" сортировка | Сколько угодно стратегий |
| Использование | `Collections.sort(list)` | `Collections.sort(list, comparator)` |

```java
// Comparable — естественный порядок
public class Employee implements Comparable<Employee> {
    private String name;
    private int salary;

    public String getName() { return name; }
    public int getSalary() { return salary; }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.salary, other.salary); // по зарплате
    }
}

// Comparator — альтернативные стратегии сортировки
Comparator<Employee> byName = Comparator.comparing(Employee::getName);
Comparator<Employee> bySalaryDesc = Comparator.comparingInt(Employee::getSalary).reversed();
Comparator<Employee> byNameThenSalary = byName.thenComparingInt(Employee::getSalary);

employees.sort(byNameThenSalary);
```

Спецификация `Comparable` настоятельно рекомендует согласованность с `equals`: нулевому результату сравнения должно соответствовать равенство в обе стороны. `TreeSet` и `TreeMap` определяют совпадение элемента или ключа через сравнение. В примере размер множества равен 1, хотя два record различаются по `equals`. Если оба сотрудника нужны в этом множестве, можно добавить сравнение по имени после зарплаты. Для обычной сортировки списка равный результат сравнения сам по себе не удаляет элементы.

Если сравнение использует изменяемое поле, извлеките объект из дерева, пока действует старое значение. После изменения проверьте результат обратной вставки. `add` возвращает `false`, если другой элемент уже занимает ту же позицию по компаратору.

```java
// RankEntry.rank() читает ранг, setRank(int) меняет его.
// TreeSet<RankEntry> ranks упорядочен только по рангу.
// Доступ последовательный, дерево ещё упорядочено, entry не лежит в других индексах.
static boolean changeRank(TreeSet<RankEntry> ranks, RankEntry entry, int newRank) {
    int oldRank = entry.rank();
    if (ranks.ceiling(entry) != entry || !ranks.remove(entry)) {
        return false;
    }

    entry.setRank(newRank);
    if (ranks.add(entry)) {
        return true;
    }

    // Новый ранг занят. Восстанавливаем прежний элемент.
    entry.setRank(oldRank);
    if (!ranks.add(entry)) {
        throw new IllegalStateException("Не удалось восстановить исходный ранг");
    }
    return false;
}
```

Проверка ссылки нужна, поскольку поиск и удаление по компаратору могут найти другой объект с тем же рангом. При рангах 10, 20 и 30 замена 10 на 40 даёт обход 20, 30, 40. Если попытаться заменить 40 на занятый 20, исходный ранг восстанавливается. Операция предполагает обычный сеттер без побочных эффектов. Проще хранить неизменяемые ключи и заменять запись целиком.

Если поле уже изменили внутри дерева, поиск по новому рангу может пропустить элемент. Восстановите записи из корректного источника, явно разрешите совпадения рангов и соберите новое дерево вставкой по одному элементу. Копирование как готового отсортированного множества может принять повреждённый порядок за корректный.

## Q39. (!) Что такое `Records` и как они меняют подход к написанию DTO?

```java
// Java 16 без preview. Point не объявляет собственные equals, hashCode или x().
record Point(double x, double y) {
    Point {
        if (Double.isNaN(x) || Double.isNaN(y)) throw new IllegalArgumentException();
    }
}
// В методе:
Point first = new Point(3.0, 4.0);
Point second = new Point(3.0, 4.0);
System.out.println(first.x());
System.out.println(first.equals(second));
```

Печатаются `3.0` и `true`. Компактный конструктор проверяет параметры, а поля компонентов присваиваются автоматически при его нормальном завершении.

`record` (Java 16) — класс с фиксированным набором компонентов: компилятор создаёт канонический конструктор, методы доступа, `equals()`, `hashCode()` и `toString()`. Ссылки на компоненты нельзя переназначить, но объекты внутри них могут быть изменяемыми; глубокую неизменяемость обеспечивают отдельно.

```java
// Объявление record и его генерируемые элементы
public record Point(double x, double y) {
    // Компилятор генерирует:
    // - public Point(double x, double y) { this.x = x; this.y = y; }
    // - public double x() { return x; }
    // - public double y() { return y; }
    // - equals, hashCode, toString

    // Компактный конструктор для валидации
    public Point {
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Координаты не могут быть NaN");
        }
    }

    // Можно добавлять методы
    public double distanceTo(Point other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }

    // Можно добавлять статические фабричные методы
    public static Point origin() { return new Point(0, 0); }
}

// Использование
Point p1 = new Point(3.0, 4.0);
Point p2 = new Point(3.0, 4.0);
System.out.println(p1.x());          // 3.0 (геттер без get-префикса)
System.out.println(p1.equals(p2));   // true (структурное равенство)
System.out.println(p1);              // Текст с именем record и значениями компонентов

// Records в switch/pattern matching
Object obj = new Point(1.0, 2.0);
String desc = switch (obj) {
    case Point(var x, var y) when x == 0 -> "на оси Y";  // Java 21 record patterns
    case Point p -> "точка (" + p.x() + ", " + p.y() + ")";
    default -> "не точка";
};
```

**Ограничения Records:**
- Поля компонентов `private final`; изменяемые объекты в компонентах требуют защитного копирования
- Нельзя наследоваться от другого класса (неявно наследует `Record`)
- Дополнительные поля экземпляра запрещены, в том числе `final`. Статические поля разрешены.
- Можно реализовывать интерфейсы
- Аксессор компонента называется `x()`. Для инструмента, который ищет только JavaBean-методы вроде `getX()`, проверьте поддержку record или явно настройте отображение свойства

## Q40. (!) Что такое `sealed`-классы и зачем они нужны?

```java
// Java 21 без preview. Один пакет. Значение result ненулевое.
sealed interface Result<T> permits Success, Failure { }
record Success<T>(T value) implements Result<T> { }
record Failure<T>(String message) implements Result<T> { }

static String render(Result<String> result) {
    return switch (result) {
        case Success<String> s -> "OK: " + s.value();
        case Failure<String> f -> "Error: " + f.message();
    };
}
// В том же пакете добавляют совместимый с Result<String> вариант Pending<T>.
// В permits его внесли; render оставили без изменений.
```

До добавления `Pending` обе ветви покрывают допустимые ненулевые результаты. После добавления прямого варианта повторная компиляция `render` потребует покрыть новую ветвь. Record стал финальной возможностью языка в Java 16, sealed-типы в Java 17, а pattern `switch` в Java 21. Полнота по типам не обрабатывает `null`: для него нужна явная ветвь `case null` либо предусмотренная контрактом проверка.

`Sealed` классы (Java 17) ограничивают список допустимых подклассов. Используются для **алгебраических типов данных** (ADT) — когда набор вариантов закрытый и известен заранее.

```java
// Sealed hierarchy — все варианты известны компилятору
sealed interface Shape permits Circle, Rectangle, Triangle {}

record Circle(double radius) implements Shape {}
record Rectangle(double width, double height) implements Shape {}
final class Triangle implements Shape {
    private final double a, b, c;
    Triangle(double a, double b, double c) {
        this.a = a; this.b = b; this.c = c;
    }
    double area() {
        double half = (a + b + c) / 2;
        return Math.sqrt(half * (half - a) * (half - b) * (half - c));
    }
}

// Java 21 без preview: компилятор проверяет полноту switch.
double area(Shape shape) {
    return switch (shape) {
        case Circle c       -> Math.PI * c.radius() * c.radius();
        case Rectangle r    -> r.width() * r.height();
        case Triangle t     -> t.area();
        // default не нужен — компилятор знает все варианты!
    };
}

// Пример из реального кода: результат операции
sealed interface Result<T> permits Result.Success, Result.Failure {
    record Success<T>(T value) implements Result<T> {}
    record Failure<T>(String message, Exception cause) implements Result<T> {}
}

// Обработка без instanceof-цепочек
Result<String> result = callRemoteService();
String display = switch (result) {
    case Result.Success<String> s -> "OK: " + s.value();
    case Result.Failure<String> f -> "Error: " + f.message();
};
```

**Правила `sealed`:**
- Прямые разрешённые подтипы должны быть в том же именованном модуле; для безымянного модуля — в том же пакете
- Прямой подтип должен продолжить или закрыть ветвь. Класс выбирает `sealed`, `non-sealed` или `final`; класс record неявно `final`. Интерфейс выбирает `sealed` или `non-sealed`.
- `non-sealed` — открывает иерархию снова для дальнейшего наследования

## Q41. Что такое `pattern matching` для `instanceof` и как его использовать?

```java
// Java 16 без preview. В метод передаётся Object со значением "Java".
static int length(Object value) {
    if (!(value instanceof String text)) {
        return 0;
    }
    return text.length();
}
// Отдельно проверяется запись value instanceof String s && s.length() > 2.
```

Метод возвращает 4. Переменная `text` имеет тип `String` и доступна после проверки благодаря раннему выходу из ветки с несовпадением.

`Pattern matching` для `instanceof` (Java 16) устраняет явный каст после проверки типа.

```java
// До Java 16 — дублирование
Object obj = getObject();
if (obj instanceof String) {
    String s = (String) obj; // явный каст
    System.out.println(s.toLowerCase());
}

// Java 16+ — pattern variable
if (obj instanceof String s) {
    System.out.println(s.toLowerCase()); // s сразу String
}

// С дополнительным условием
if (obj instanceof String s && s.length() > 5) {
    System.out.println("Длинная строка: " + s);
}

// В switch (Java 21) — полный pattern matching
Object value = getValue();
String result = switch (value) {
    case Integer i when i < 0   -> "отрицательное: " + i;
    case Integer i              -> "неотрицательное: " + i;
    case String s when s.isEmpty() -> "пустая строка";
    case String s               -> "строка: " + s;
    case null                   -> "null";
    default                     -> "другой тип: " + value.getClass();
};

// Deconstruction patterns (Java 21) — с Records
if (obj instanceof Point(var x, var y) && x > 0) {
    System.out.println("Правая полуплоскость, y = " + y);
}
```

**Область видимости `pattern variable`:**
- Доступна по путям выполнения, на которых совпадение гарантировано. В видимом примере после раннего `return` отрицательная ветвь уже недостижима, поэтому `text` доступна.
- При `&&` видна правее: `obj instanceof String s && s.isEmpty()` — корректно
- В `obj instanceof String s || s.isEmpty()` правая часть выполняется при несовпадении, поэтому выражение не компилируется. В `!(obj instanceof String s) || s.isEmpty()` правая часть достижима при совпадении и допустима.

## Q42. В чём ключевые отличия `abstract class` от `interface` в современной Java?

```text
Java 21. Тип уже наследует BaseTask и должен получить метод с реализацией
по умолчанию. Нужна операция boolean invalid(String), которая использует
только другие операции общего контракта. В BaseTask и его предках нет
объявлений invalid с параметром String. Сам тип этот метод тоже не объявляет.
В другом семействе требуется хранить состояние экземпляра, переданное
в конструктор, и дать подклассам protected-хук внутри общего алгоритма.
```

Первому типу подходит интерфейс с `default`: можно добавить поведение и сохранить `BaseTask`. Для второго семейства абстрактный базовый класс может хранить состояние и управлять общим алгоритмом через `protected`-хук.

С появлением `default`-методов в Java 8 и `sealed`-классов в Java 17 граница между абстрактным классом и интерфейсом сблизилась, но принципиальные отличия остались.

```java
// Abstract class — частичная реализация с состоянием
abstract class AbstractTemplate {
    private final String name; // состояние (поля экземпляра)

    AbstractTemplate(String name) { this.name = name; } // конструктор

    // Шаблонный метод — задаёт алгоритм
    final void execute() {
        before();
        doWork();  // abstract — переопределяется подклассом
        after();
    }

    protected abstract void doWork();

    private void before() { System.out.println("[" + name + "] start"); }
    private void after()  { System.out.println("[" + name + "] end"); }
}

// Interface — контракт поведения (с Java 8 — c default-методами)
interface Validator<T> {
    boolean isValid(T value);  // абстрактный

    default boolean invalid(T value) { // Переопределяемый метод
        return !isValid(value);
    }

    static <T> Validator<T> of(java.util.function.Predicate<T> predicate) { // static-фабрика
        return predicate::test;
    }
}
```

При свободной сигнатуре `class Task extends BaseTask implements Validator<String>` может реализовать `isValid(String)` и получить `invalid(String)` по умолчанию. Если `BaseTask` уже предоставляет совместимый публичный экземплярный `boolean invalid(String)`, вызов пойдёт в метод класса согласно правилам Q13. Если у `BaseTask` публичный `int invalid(String)`, такой подкласс с `Validator<String>` не скомпилируется из-за несовместимого возвращаемого типа. Нужно изменить контракт или использовать адаптер.

**Сравнительная таблица (современная Java):**

| Характеристика | `abstract class` | `interface` |
|---|---|---|
| Поля экземпляра | Да | Нет; объявленные поля имеют модификаторы `public static final` |
| Конструктор | Да | Нет |
| Множественное наследование | Нет | Да (множественная реализация) |
| Экземплярные методы с телом | Обычные методы | Публичные `default` с Java 8, закрытые помощники с Java 9 |
| `static`-методы | Да | Да (с Java 8) |
| `private`-методы | Да | Да (с Java 9) |
| Управление доступом | Полное (`private`, `protected`) | `public`/`private` (методы) |
| Sealed иерархии | Да | Да |

**Когда выбирать что:**
- `abstract class`: нужно состояние, конструктор, шаблонный метод, `protected` API
- `interface`: контракт без состояния, множественная реализация, функциональный интерфейс

## Q43. Что такое `static`-методы в интерфейсах и чем они отличаются от `default`?

```java
// Java 8+. Каждый вызов компилируется отдельно.
interface Validator {
    boolean valid(String s);
    default boolean invalid(String s) { return !valid(s); }
    static Validator nonEmpty() { return s -> s != null && !s.isEmpty(); }
}
class BasicValidator implements Validator {
    public boolean valid(String s) { return s != null; }
}
// 1. Validator.nonEmpty()
// 2. BasicValidator.nonEmpty()
// 3. new BasicValidator().invalid("")
```

Вызов 1 возвращает валидатор. Вызов 2 не компилируется, поскольку статический метод интерфейса не наследуется. Вызов 3 возвращает `false`: `invalid` вызывает `valid` на экземпляре `BasicValidator`, а пустая строка здесь ненулевая.

`static`-методы в интерфейсах (Java 8) — вспомогательные методы, привязанные к интерфейсу, не наследуемые реализациями.

```java
interface StringValidator {
    boolean validate(String s);

    // default — переопределяется, доступен через объект
    default StringValidator and(StringValidator other) {
        return s -> this.validate(s) && other.validate(s);
    }

    default StringValidator or(StringValidator other) {
        return s -> this.validate(s) || other.validate(s);
    }

    // static — фабричный метод, НЕ наследуется
    static StringValidator nonEmpty() {
        return s -> isNullSafe(s) && !s.isEmpty();
    }

    static StringValidator maxLength(int max) {
        return s -> s != null && s.length() <= max;
    }

    // private — вспомогательный (Java 9+), не виден снаружи
    private static boolean isNullSafe(String s) {
        return s != null;
    }
}

// Использование
StringValidator validator = StringValidator.nonEmpty()  // static-метод через интерфейс
    .and(StringValidator.maxLength(100));               // default-метод через объект

validator.validate("hello"); // true

// static-метод НЕ наследуется — нельзя вызвать через реализацию
class MyValidator implements StringValidator {
    public boolean validate(String s) { return true; }
    // MyValidator.nonEmpty() — ошибка компиляции!
    // StringValidator.nonEmpty() — правильно
}
```

**Разница `default` vs `static`:**

| Характеристика | `default`-метод | `static`-метод |
|---|---|---|
| Наследуется | Да — в реализующих классах | Нет |
| Переопределяется | Да | Нет |
| Вызов | Через объект (`obj.method()`) | Через интерфейс (`Interface.method()`) |
| Доступ к `this` | Да | Нет |
| Цель | Предоставить реализацию по умолчанию при соблюдении правил наследования | Фабричные методы, утилиты |

---

## See also

- [Java Core](java-core-interview.md) — основы Java (`equals`/`hashCode`, `Records`, иммутабельность)
- [Java Concurrency](java-concurrency-interview.md) — многопоточность, потокобезопасность и SOLID
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — паттерны проектирования как практика ООП
- [Java Generics](java-generics-interview.md) — обобщённое программирование, ковариантность
- [Java Collections](java-collections-interview.md) — `Comparable`, `Comparator`, структуры данных
- [Java Exceptions](java-exceptions-interview.md) — иерархия исключений как пример ООП-дизайна
- [Java 8+](java-8-interview.md) — лямбды, функциональные интерфейсы, `default`-методы
- [Java 17-21](java-17-21-interview.md) — `sealed classes`, `records` как эволюция ООП в Java
- [Java Annotations](java-annotations-interview.md) — аннотации как метаданные ООП-компонентов
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — IoC, DI, как реализация принципа DIP
- [Java Serialization](java-serialization-interview.md) — `Serializable`, `marker interface` в ООП-контексте

- [Java Conditional Statements](java-conditional-statements-interview.md)
