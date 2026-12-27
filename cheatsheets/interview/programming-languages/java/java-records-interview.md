---
title: "Вопросы на собеседовании: Рекорды Java"
description: "Java Records (JEP 395, Java 16+): canonical/compact constructor, валидация, сериализация, pattern matching, интеграция со Spring, algebraic data types"
tags:
  - interview
  - java
  - java-records-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Records"
  - "Java Records interview"
  - "Java Records собеседование"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Рекорды Java

Records задают структуру данных через компоненты и дают поверхностную неизменяемость. Компилятор объявляет поля, аксессоры, канонический конструктор и методы `equals`, `hashCode` и `toString` по правилам языка. Базовая версия примеров Java 21 без preview. Records были preview в Java 14 и 15, а в Java 16 стали стабильной возможностью языка. [JEP 395](https://openjdk.org/jeps/395)

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [JEP 395: Records](https://openjdk.org/jeps/395) — JEP с описанием records
- [Oracle Records Tutorial](https://docs.oracle.com/en/java/javase/21/language/records.html) — официальный туториал
- [Baeldung: Java Records](https://www.baeldung.com/java-record-keyword) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое record в Java и зачем он нужен?

```text
Java 21. Дан тип record Point(int x, int y) {}.
Вызвавший код создаёт два экземпляра через new Point(1, 2).
Какие члены получит Point и что гарантируется для его состояния и равенства?
```

В заголовке record перечислены его компоненты. Для `Point` компилятор объявляет закрытые `final`-поля `x` и `y`. При пустом теле он также добавляет канонический конструктор `Point(int x, int y)`, публичные аксессоры `x()` и `y()`, методы `equals`, `hashCode` и `toString`. Поэтому оба экземпляра `new Point(1, 2)` равны и имеют одинаковый хеш. `toString` показывает имя записи и компоненты, например `Point[x=1, y=2]`. Его представление может меняться, поэтому оно не подходит для машинного разбора. [JLS 21 §8.10.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.3), [Java SE 21, Record](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Record.html)

```java
record Point(int x, int y) {}

class PointExample {
    public static void main(String[] args) {
        var p = new Point(1, 2);
        System.out.println(p.x());                      // 1
        System.out.println(p.equals(new Point(1, 2)));  // true
    }
}
```

Неизменяемость поверхностная. Если компонент хранит ссылку на изменяемый список, его можно менять и после создания record. Для списка строк подходит `List.copyOf` в каноническом конструкторе. Операция сохраняет элементы, защищает структуру списка от изменений и отвергает `null`. Для карты аналогичную задачу решает `Map.copyOf`. Изменяемые элементы внутри коллекции при необходимости копируют отдельно. Для массива копирование на входе и на выходе защищает содержимое, но для равенства по содержимому понадобится отдельное решение (Q11).

Records подходят для DTO, небольших объектов-значений, возврата нескольких связанных значений и ключей с устойчивым равенством.

## Q2. Чем record отличается от обычного класса с Lombok @Value?

```text
Java 21, стандартная конфигурация Lombok 1.18.42.
Сравните record Point(int x, int y) {} и класс LombokPoint
с аннотацией @lombok.Value и полями int x, int y.
Какие различия увидят вызывающий код, рефлексия и сборка?
```

В обоих случаях можно избавиться от рукописных конструкторов, аксессоров и методов равенства. Record объявляется средствами Java. У такого типа `Class.isRecord()` возвращает `true`, а `getRecordComponents()` даёт метаданные компонентов. Обработка `@Value` требует Lombok при компиляции. В стандартной конфигурации он создаёт обычный `final`-класс с закрытыми `final`-полями и геттерами `getX()`, `getY()` для показанных полей. У record эти методы называются `x()` и `y()`.

Для компилятора Java 21 оба типа подходят для проверки типа через `instanceof`. Шаблон `Point(int x, int y)` дополнительно извлекает компоненты record. У класса `LombokPoint` такой формы извлечения нет. Если IDE требует интеграции с Lombok, она настраивается отдельно от компиляции; Java поддерживает синтаксис records без стороннего обработчика.

При выборе учитывайте требуемую версию Java, соглашения о геттерах и совместимость существующих клиентов. `@Value` удобно оставить, если публичный API уже обещает `getX()` или нужна генерация `@Builder` совместно с Lombok. Замена класса на record меняет контракт и может изменить Java-сериализацию (Q12). Оба варианта требуют отдельного решения для изменяемых компонентов. [Project Lombok, @Value](https://projectlombok.org/features/Value), [JEP 440](https://openjdk.org/jeps/440)

## Q3. Что такое Canonical Constructor и Compact Constructor?

```text
Java 21. Компилируется следующий тип:

record Code(String value) {
    Code {
        value = value.strip();
        if (value.isEmpty()) throw new IllegalArgumentException("empty code");
    }
}

Сравните new Code("  EU  ").value() и new Code("   ").
Как устроена эта форма конструктора и что изменится при явном объявлении Code(String value)?
```

Канонический конструктор принимает компоненты в порядке заголовка. При отсутствии объявления компилятор создаёт его с доступностью record. Явный канонический конструктор можно записать с полным набором параметров или в компактной форме. Обе записи объявляют один конструктор, поэтому в одном типе выбирают одну из них. Уровень доступа канонического конструктора должен быть как минимум таким же, как у record.

В компактном теле `value` означает параметр. Присваивание `value = value.strip()` нормализует его. При нормальном завершении тела компилятор присваивает финальные значения параметров соответствующим полям. `new Code("  EU  ").value()` возвращает `"EU"`, а `new Code("   ")` выбрасывает `IllegalArgumentException`. Явное присваивание полю компонента в компактном теле запрещено. Прямое чтение `this.value` до инициализации также не проходит проверку definite assignment.

Обычная форма канонического конструктора делает присваивание явно. Следующий тип можно скомпилировать независимо от `Code`.

```java
record ExplicitCode(String value) {
    ExplicitCode(String value) {
        value = value.strip();
        if (value.isEmpty()) throw new IllegalArgumentException("empty code");
        this.value = value;
    }
}
```

Валидацию и нормализацию удобно держать в каноническом конструкторе. Например, можно проверить возраст или удалить краевые пробелы из адреса. Правила нормализации выбираются по контракту значения. Для регистронезависимых технических кодов подойдёт `Locale.ROOT`. [JLS 21 §8.10.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.4)

## Q4. Можно ли в record добавить методы и дополнительные конструкторы?

```text
Java 21. Есть record Rectangle(double width, double height) {}.
Нужно добавить Rectangle(double side), area(), статическую константу UNIT
и закрытое поле экземпляра cachedArea, которого нет в заголовке.
Какие из этих членов допустимы и что должен делать конструктор с одним аргументом?
```

Record допускает методы экземпляра, статические члены и дополнительные конструкторы. В Java 21 дополнительный конструктор начинает тело с делегирования через `this(...)`. Оно приводит к каноническому конструктору напрямую или через другой перегруженный конструктор.

```java
record Rectangle(double width, double height) {
    Rectangle(double side) {
        this(side, side);
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }

    public static final Rectangle UNIT = new Rectangle(1);

    static Rectangle square(double side) {
        return new Rectangle(side);
    }
}
```

У `Rectangle.square(3).area()` результат `9.0`, а у `Rectangle.UNIT.perimeter()` результат `4.0`. `cachedArea` в виде собственного поля экземпляра объявить нельзя. Если расчёт площади дешёвый, достаточно метода. Можно явно реализовать аксессоры, `equals`, `hashCode` и `toString` с соблюдением их контрактов. Собственные блоки инициализации экземпляра и `native`-методы запрещены.

С Java 25 в дополнительном конструкторе может быть допустимый пролог перед `this(...)`. Требование делегировать другому конструктору той же записи сохраняется. [JLS 21 §8.10.2–4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.2), [JEP 513](https://openjdk.org/jeps/513)

## Q5. Можно ли наследоваться от record?

```text
Java 21. Даны обычный class Base {} и record Circle(double radius) {}.
Есть также interface Shape { double area(); }.
Рассмотрите отдельно три изменения: класс наследует Circle, Circle наследует Base,
Circle реализует Shape и определяет area(). Какие объявления допустимы?
```

Record неявно `final`. Поэтому `class ColoredCircle extends Circle` не компилируется даже с пустым телом. Его непосредственный суперкласс, заданный языком, это `java.lang.Record`. В заголовке record нельзя объявить `extends Base`.

Интерфейсы реализовывать можно. Например, у `Circle` и `Square` есть общий контракт `area()`:

```java
sealed interface Shape permits Circle, Square {
    double area();
}

record Circle(double radius) implements Shape {
    public double area() {
        return Math.PI * radius * radius;
    }
}

record Square(double side) implements Shape {
    public double area() {
        return side * side;
    }
}
```

Обе реализации конечные, поскольку records неявно `final`. Можно хранить их под типом `Shape` или исчерпывающе разобрать в `switch` на Java 21 (Q8, Q13). Для переиспользования состояния подходит композиция, например `record ColoredCircle(Circle circle, String color) {}`. Records финализированы в Java 16, sealed-типы в Java 17. [JLS 21 §8.10](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10), [JEP 409](https://openjdk.org/jeps/409)

## Q6. Как сериализовать records с Jackson?

```text
Java 21, Jackson Databind 2.19.0, new ObjectMapper() без модулей и mix-in.
Тип Quantity и входы для mapper.readValue(json, Quantity.class):

record Quantity(int units) {
    Quantity {
        if (units < 1) throw new IllegalArgumentException("units must be positive");
    }
}

1. {"units":2}
2. {"units":0}

Что произойдёт при чтении каждого JSON и как сериализуется успешно созданный объект?
```

Jackson Databind 2.12 добавил встроенную поддержку records. Для обычного record, как в условии, Jackson 2.19 читает JSON-объект по именам компонентов и создаёт значение через канонический конструктор. Первый вход даёт `Quantity[units=2]`. Второй не создаёт объект, а `readValue` сообщает об ошибке создания `ValueInstantiationException` с исходным `IllegalArgumentException` в цепочке причин.

```java
import com.fasterxml.jackson.databind.ObjectMapper;

class JacksonExample {
    record Quantity(int units) {
        Quantity {
            if (units < 1) throw new IllegalArgumentException("units must be positive");
        }
    }

    public static void main(String[] args) throws Exception {
        var mapper = new ObjectMapper();
        var quantity = mapper.readValue("{\"units\":2}", Quantity.class);
        System.out.println(mapper.writeValueAsString(quantity)); // {"units":2}
    }
}
```

Даже у record с одним компонентом по умолчанию ожидается JSON-объект. Для значения верхнего уровня `2` нужна другая стратегия создания, например явный `@JsonCreator(mode = JsonCreator.Mode.DELEGATING)` у одноаргументного конструктора. `@JsonProperty("user_name")` на компоненте позволяет согласовать имя в JSON. Для скрытия свойства при записи есть `@JsonIgnore`. Когда секрет нужен только на входе, можно задать `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` или взять отдельный тип запроса. При этом сгенерированный `toString` всё равно включает значения компонентов.

У аннотаций компонента есть несколько мест применения. `@Target(FIELD)` допускает перенос на поле, `METHOD` на неявный аксессор, `PARAMETER` на параметр неявного или компактного канонического конструктора. Явный аксессор и параметры обычного явно объявленного конструктора получают собственные аннотации из их объявлений. Для чтения аннотации непосредственно через `RecordComponent` нужны `RECORD_COMPONENT` и `RetentionPolicy.RUNTIME`. Целевой элемент выбирают по тому, где библиотека ищет метаданные. [Jackson 2.12, поддержка records](https://github.com/FasterXML/jackson/wiki/Jackson-Release-2.12#1-field-record-types), [JLS 21 §8.10.3–4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.3)

## Q7. Как использовать records в Spring?

```text
Java 21. Spring MVC 6.2 с Jackson 2.19 и настроенной Jakarta Validation 3.0.
Слой данных использует Spring Data JPA 3.5 и Hibernate ORM 6.6.
Есть POST /orders с @Valid @RequestBody, запрос сводки заказа с id и total
и управляемая @Entity Order. Её атрибут Money без собственной идентичности
отображается обычным @Embedded без собственного EmbeddableInstantiator.
Где можно выбрать record и кто создаёт экземпляры?
```

В Spring MVC запрос десериализует Jackson. При наличии настроенного валидатора `@Valid @RequestBody` запускает валидацию полученного DTO. Record подходит и для ответа, когда приложение выбирает поля, которые отдаёт клиенту. Например, вход запроса и его обработчик могут выглядеть так:

```java
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

@RestController
class OrderController {
    record CreateOrderRequest(@NotBlank String customerId) {}
    record OrderResponse(String customerId, String status) {}

    @PostMapping("/orders")
    OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        return new OrderResponse(request.customerId(), "accepted");
    }
}
```

В запросах Spring Data JPA record подходит для DTO-проекции. Например, при свойствах `id`, `total` и `status` у сущности `Order` можно объявить в её репозитории:

```java
record OrderInfo(String id, java.math.BigDecimal total) {}

java.util.List<OrderInfo> findByStatus(OrderStatus status);
```

Для производного запроса Spring Data выбирает свойства по параметрам конструктора DTO. Другой вариант для той же задачи, интерфейсная проекция с `getId()` и `getTotal()`, использует прокси. [Spring MVC 6.2, RequestBody](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webmvc/mvc-controller/ann-methods/requestbody.adoc), [Spring Data JPA 3.5, проекции](https://docs.spring.io/spring-data/jpa/reference/3.5/repositories/projections.html)

Управляемая `@Entity Order` остаётся обычным классом. Jakarta Persistence 3.2 прямо запрещает record как сущность. Среди требований к классу сущности есть нефинальность и доступный провайдеру конструктор без аргументов. Объявление такого конструктора у record путём делегирования не делает его допустимой сущностью.

У `Money` отдельный контракт. Это значение внутри сущности, для которого можно объявить `@Embeddable record Money(long minorUnits, String currency) {}`, а на атрибуте сущности использовать `@Embedded`. Hibernate ORM поддерживает такое отображение обычного встраиваемого значения без собственного instantiator начиная с 6.2. В стеке из условия ORM 6.6 реализует Jakarta Persistence 3.1 и предоставляет это отображение как расширение. Переносимый контракт для embeddable records появился в Jakarta Persistence 3.2. В Hibernate ORM 6.2 этот пример не переносится автоматически на `@EmbeddedId`. [Hibernate ORM 6.2, embeddables](https://docs.hibernate.org/orm/6.2/introduction/html_single/#embeddable-objects), [Hibernate ORM 6.6, совместимость](https://hibernate.org/orm/releases/6.6/), [Jakarta Persistence 3.2, §§2.1 и 2.7](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)

## Q8. Поддерживают ли records pattern matching?

```text
Java 21 без preview. Дано:

record Address(String city, String country) {}
record Customer(String name, Address address) {}
record Order(Customer customer) {}

Два входа: new Order(new Customer("Ada", new Address("Oslo", "NO")))
и new Order(new Customer("Ada", null)).
Нужно извлечь city одним вложенным шаблоном, когда адрес есть.
Можно ли это сделать и как поведёт себя шаблон для второго входа?
```

Record patterns финализированы в Java 21 (JEP 440). Они проверяют тип и извлекают компоненты через аксессоры. Обычный класс можно проверить шаблоном типа, а вызвать его геттеры нужно отдельно. Вложенный шаблон позволяет проверить весь путь до города. Его удобно сначала выполнить в `instanceof`, который возвращает `false` и для `null` вместо `Order`, и для `null` на месте вложенного `Address(...)`.

```java
record Address(String city, String country) {}
record Customer(String name, Address address) {}
record Order(Customer customer) {}

class Delivery {
    static String cityOrUnknown(Order order) {
        if (order instanceof Order(Customer(var name, Address(String city, var country)))) {
            return city;
        }
        return "unknown";
    }
}
```

Для входов из условия результат `"Oslo"` и `"unknown"` соответственно. `var name` и `var country` здесь связывают компоненты, которые метод не использует. В Java 22 вместо них можно поставить `_`. Records как классы доступны с Java 16. Record patterns были preview в Java 19 и 20. [JEP 440](https://openjdk.org/jeps/440), [JEP 456](https://openjdk.org/jeps/456)

Тот же паттерн можно использовать в `switch`. Если `null` допустим для всего селектора, его отдельно обрабатывает `case null`. Для `null` внутри `Order` нужна подходящая ветка, например `case Order o` после вложенного паттерна. Статическая полнота `switch` не обещает соответствие вложенному паттерну для любого значения. Если при выполнении ненулевой селектор не подошёл ни к одной ветке исчерпывающего `switch` с record pattern, возможен `MatchException`. Для sealed-иерархии можно перечислить все конечные варианты без `default` (Q13). [JLS 21 §§14.11.1.1, 14.30.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.30.2), [§15.28.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28.2)

## Q9. Могут ли records быть generic?

```text
Java 21. Дан record Pair<A, B>(A first, B second) {}.
Исходное значение: Pair<String, Integer> initial = new Pair<>("age", 30);
Две независимые операции над initial: поменять компоненты местами через swap()
и заменить второй компонент без изменения первого через withSecond(...).
Клиенты вызывают initial.withSecond(true) и initial.withSecond("unknown").
Эти два вызова должны работать с одной сигнатурой, которая сохраняет
точный тип произвольного нового второго аргумента в результате.
Какие типы имеют результаты трёх вызовов и где объявить параметры типов?
```

Параметры типа record объявляются после его имени. Обычный метод может использовать их в сигнатуре и вводить собственный параметр типа. В `swap()` результат использует два уже известных типа в другом порядке. `withSecond(...)` вводит новый параметр `C`, потому что тип второго значения определяется аргументом конкретного вызова.

```java
record Pair<A, B>(A first, B second) {
    Pair<B, A> swap() {
        return new Pair<>(second, first);
    }

    <C> Pair<A, C> withSecond(C newSecond) {
        return new Pair<>(first, newSecond);
    }
}

record Triple<A, B, C>(A first, B second, C third) {}

class PairExample {
    public static void main(String[] args) {
        Pair<String, Integer> initial = new Pair<>("age", 30);
        Pair<Integer, String> swapped = initial.swap();
        Pair<String, Boolean> flag = initial.withSecond(true);
        Pair<String, String> label = initial.withSecond("unknown");
        System.out.println(swapped); // Pair[first=30, second=age]
        System.out.println(flag); // Pair[first=age, second=true]
        System.out.println(label); // Pair[first=age, second=unknown]
    }
}
```

Значения `int` и `boolean` упаковываются в `Integer` и `Boolean` при использовании как аргументов типов. Ограничение вроде `<C extends Number>` сужает допустимые типы, но само по себе допускает `null`. Если значение обязательно, проверьте его при создании объекта или задайте контракт nullability, который проверяет анализатор. [JLS 21 §4.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.1)

В прикладном коде именованные компоненты часто лучше передают смысл, чем универсальные `first` и `second`. Например, `record Lookup<K, V>(K key, V value) {}` описывает пару из ключа и значения. Для замены `Map.Entry` проверьте, требуются ли клиентам методы его интерфейса. [JLS 21 §§8.1.2, 8.4.4, 8.10](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10)

## Q10. Как сделать record с валидацией через Bean Validation?

```text
Java 21, Jakarta Validation 3.0 и Spring MVC 6.2 с настроенным Validator.
Дано record Registration(@NotBlank String username, @Min(18) int age) {}.
Конструктор с собственной проверкой отсутствует. Вход: username = "", age = 17.
Сравните прямой new, validator.validate(...) для созданного объекта и POST
с телом application/json {"username":"","age":17} и параметром
@Valid @RequestBody Registration.
Оба пути валидации используют группу Default и собирают все нарушения без fail-fast.
У метода контроллера только этот параметр, обработка ошибок Spring MVC штатная.
Когда обнаружатся нарушения, сколько их вернёт validate(...) и вызовется ли контроллер?
```

В условии вызов `new Registration("", 17)` создаёт объект. Аннотации ограничений сами по себе не запускают проверку при обычном `new`. Для созданного объекта `validator.validate(registration)` вернёт два нарушения: пустое имя и возраст ниже 18. При успешно прочитанном JSON с теми же данными Spring MVC запускает валидацию тела до входа в контроллер. Без соседнего `Errors` или `BindingResult` Spring выбрасывает `MethodArgumentNotValidException` до вызова метода. Штатный обработчик Spring MVC возвращает HTTP `400`.

Число элементов в наборе, возвращённом `validate(...)`, и решение отклонить запрос определяются отдельно. Например, при включённом `failFast(true)` в Hibernate Validator 8 программная проверка этого объекта возвращает одно нарушение без гарантии, какое именно. MVC с тем же валидатором всё равно отклонит запрос. Число элементов в теле HTTP-ответа зависит от формата обработки ошибок. [Hibernate Validator 8, fail-fast](https://docs.hibernate.org/validator/8.0/reference/en-US/html_single/#section-fail-fast)

Следующий пример запускает проверку вне Spring с дополнительными ограничениями. Для `buildDefaultValidatorFactory()` нужны API Jakarta Validation 3.0, реализация Hibernate Validator 8 и реализация Jakarta EL для штатной интерполяции сообщений, например Expressly 5. Вызов `validate` использует группу `Default` без fail-fast.

```java
import jakarta.validation.Validation;
import jakarta.validation.constraints.*;

class ValidationExample {
    record Registration(
        @NotBlank @Size(min = 3, max = 20) String username,
        @NotBlank @Email String email,
        @Min(18) @Max(120) int age,
        @Pattern(regexp = "^[A-Z].*") String name
    ) {}

    public static void main(String[] args) {
        var request = new Registration("", "ada@example.com", 17, "Ada");
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            var violations = factory.getValidator().validate(request);
            long properties = violations.stream()
                .map(v -> v.getPropertyPath().toString()).distinct().count();
            System.out.println(violations.size()); // 3 нарушения
            System.out.println(properties); // 2 свойства, username и age
        }
    }
}
```

Для пустого `username` в примере нарушены `@NotBlank` и `@Size`, для `age` нарушено `@Min`. Несколько нарушений могут относиться к одному свойству.

Ограничения с подходящими целями переносятся на члены record по правилам Q6. Для проверки параметров конструктора существует отдельный API `ExecutableValidator.validateConstructorParameters(...)`. Его вызов или соответствующая интеграция нужны явно. Если инвариант обязан выполняться при любом обычном создании record, обеспечьте его в каноническом конструкторе. Для веб-границы учитывайте контракт ошибки: исключение при десериализации и нарушения после `@Valid` обрабатываются на разных этапах. [Jakarta Validation 3.0](https://jakarta.ee/specifications/bean-validation/3.0/jakarta-bean-validation-spec-3.0.html), [Spring MVC 6.2, RequestBody](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webmvc/mvc-controller/ann-methods/requestbody.adoc)

## Q11. Что такое equals/hashCode в records?

```text
Java 21. Дан record Key(String id, int[] samples) {} без явных equals/hashCode.
int[] a = {1, 2};
Key p = new Key("k", a);
Key q = new Key("k", new int[]{1, 2});
Key r = new Key("k", a);
Key s = new Key("other", a);

Какие из q, r и s равны p? Каким из них можно достать значение
из HashMap, куда положили p в качестве ключа?
```

Сгенерированный `equals` проверяет класс записи и сравнивает значения всех компонентов. Ссылочные компоненты сравниваются как через `Objects.equals`. Для примитивных типов используется эквивалент сравнения через `compare` соответствующей обёртки. В частности, для `double` это даёт равенство `NaN` с `NaN` и различает `+0.0` и `-0.0`.

В примере `p.equals(q)` даёт `false`, потому что у массивов используется равенство по ссылке. `p.equals(r)` даёт `true`, поскольку совпадают оба компонента, а `p.equals(s)` даёт `false` из-за отличающегося `id`. Из `q`, `r` и `s` только `r` находит значение по ключу `p`.

Равным объектам соответствует одинаковый хеш. Коллизии допустимы, поэтому разные записи могут иметь одинаковый хеш. Если равенство компонента зависит от содержимого (например, у `List`), изменение содержимого после вставки ставит под угрозу поиск в `HashMap`. Для значений с равенством по содержимому подходит защищённая копия списка.

```java
import java.util.List;

record Samples(List<Integer> values) {
    Samples {
        values = List.copyOf(values);
    }
}
```

Если API требует массив, можно явно реализовать оба метода через `Arrays.equals` и `Arrays.hashCode`. Защитные копии на входе и на выходе сохранят стабильность данных. При этом стоит проверять контракт копии из значений аксессоров: `new R(r.c1(), ...)` должен быть равен `r`. Защитный аксессор для массива вместе с равенством по ссылке этот контракт нарушит. [Java SE 21, Record.equals/hashCode](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Record.html)

## Q12. Как record взаимодействует с serialization?

```text
Java 21. Используются ObjectOutputStream и ObjectInputStream.
Record Event(String type) implements Serializable уже записан в поток.
У Event есть компактный конструктор с проверкой type и приватные методы
writeObject(ObjectOutputStream) и readObject(ObjectInputStream).
Нет writeReplace и readResolve. Что будет вызвано при записи и чтении?
```

В стандартной Java-сериализации record может участвовать, если реализует `Serializable`. При записи сериализуются значения компонентов, а `writeObject` игнорируется. При чтении поток сопоставляет сохранённые значения с компонентами и передаёт их каноническому конструктору, поэтому он снова выполнит проверку `type`. `readObject` игнорируется. Если конструктор бросит исключение, чтение не восстановит экземпляр и сообщит об `InvalidObjectException`.

Ниже методы `writeObject` и `readObject` специально бросают исключения, чтобы вызов любого из них стал заметен. При штатном чтении метка из конструктора появится дважды, при создании и при восстановлении.

```java
import java.io.*;

class SerializationExample {
    record Event(String type) implements Serializable {
        Event {
            if (type == null || type.isBlank()) throw new IllegalArgumentException("type");
            System.out.println("construct: " + type);
        }

        private void writeObject(ObjectOutputStream stream) {
            throw new AssertionError("writeObject");
        }

        private void readObject(ObjectInputStream stream) {
            throw new AssertionError("readObject");
        }
    }

    public static void main(String[] args) throws Exception {
        var bytes = new ByteArrayOutputStream();
        try (var out = new ObjectOutputStream(bytes)) {
            out.writeObject(new Event("paid"));
        }
        try (var in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            System.out.println(in.readObject()); // Event[type=paid]
        }
    }
}
```

У `writeReplace` и `readResolve` сохраняется возможность подменить объект. Если имени компонента нет в потоке, конструктор получит значение по умолчанию для его типа, например `null` или `0`. Это стоит учитывать при изменении состава компонентов. Для межсервисного обмена выбирайте формат с явно согласованной схемой. Jackson, Kryo, Protobuf и Avro имеют собственные правила преобразования объектов и эволюции данных. Вызов канонического конструктора сам по себе не делает безопасным чтение недоверенного Java-потока. [Java Object Serialization Specification §§1.13, 3.1](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-records)

## Q13. Как использовать records для Algebraic Data Types?

```text
Java 21 без preview. У платежа два исхода: либо успех с номером чека
и суммой в копейках, либо отказ с кодом и сообщением.
Четыре поля обязательны в своих вариантах. Прежнее выражение для result
статического типа PaymentResult содержит ровно две ветки без when:

switch (result) {
    case Success(var receipt, var amount) -> receipt + ": " + amount;
    case Failure(var code, var message) -> code + ": " + message;
}

После добавления допустимого исхода Pending прежнее выражение оставят
без изменений и перекомпилируют вместе с моделью. Как представить набор
исходов и данные каждого исхода? Что покажет перекомпиляция?
```

Каждый исход имеет собственный набор компонентов. `Success` содержит номер чека **и** сумму, поэтому его тип представляет произведение. `Failure` аналогично содержит код **и** сообщение. Тип `PaymentResult` представляет сумму: экземпляр относится к одному из двух исходов. Если поля обязательны, проверка ненулевых ссылочных значений остаётся задачей конструктора, как в примере.

```java
import java.util.Objects;

sealed interface PaymentResult {
    record Success(String receipt, long minorUnits) implements PaymentResult {
        public Success {
            Objects.requireNonNull(receipt);
        }
    }

    record Failure(String code, String message) implements PaymentResult {
        public Failure {
            Objects.requireNonNull(code);
            Objects.requireNonNull(message);
        }
    }

    static String describe(PaymentResult result) {
        return switch (result) {
            case Success(var receipt, var amount) -> receipt + ": " + amount;
            case Failure(var code, var message) -> code + ": " + message;
        };
    }
}
```

Компилятор выводит разрешённые прямые реализации из одного файла. С явным `permits` новый вариант нужно также добавить туда. Если в эту иерархию добавить `record Pending(String id) implements PaymentResult {}` и перекомпилировать код, оставшийся без новой ветки `switch` не пройдёт проверку полноты. Выражение с общей веткой `case PaymentResult other -> ...` или с `default` уже покрывало бы `Pending` и компилировалось бы дальше. Если селектор может быть `null`, добавьте отдельную ветку `case null` для обработки этого значения. В показанном выражении `null` приводит к `NullPointerException`. [JLS 21 §§14.11.1.1–2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1)

Есть и обобщённые, и рекурсивные ADT. Например:

```java
import java.util.List;
import java.util.Map;

sealed interface Result<T> permits Result.Success, Result.Failure {
    record Success<T>(T value) implements Result<T> {}
    record Failure<T>(String error) implements Result<T> {}
}

sealed interface JsonValue {
    record JsonNull() implements JsonValue {}
    record JsonBool(boolean value) implements JsonValue {}
    record JsonNumber(double value) implements JsonValue {}
    record JsonString(String value) implements JsonValue {}

    record JsonArray(List<JsonValue> items) implements JsonValue {
        public JsonArray {
            items = List.copyOf(items);
        }
    }

    record JsonObject(Map<String, JsonValue> fields) implements JsonValue {
        public JsonObject {
            fields = Map.copyOf(fields);
        }
    }
}
```

У `Result<T>` обе разновидности сохраняют параметр типа. В модели `JsonValue` массивы и объекты могут вкладывать другие значения. Та же конструкция подходит для состояний заказа и узлов AST. Закрытая иерархия требует согласовывать новые варианты с её владельцем, поэтому для внешних подключаемых расширений может быть удобнее обычный интерфейс. [JEP 409](https://openjdk.org/jeps/409), [JEP 441](https://openjdk.org/jeps/441)

## Q14. Когда НЕ стоит использовать records?

```text
Java 21, Jakarta Persistence 3.2. Заказ хранится как управляемая сущность.
В домене нужны методы, меняющие состав заказа, и явная идентичность заказа.
Для ответа API нужен снимок id и списка позиций с равенством по содержимому,
который не меняется при следующих правках заказа.
Где уместен record, а где обычный класс?
```

Управляемый заказ моделируют обычным классом. Он хранит состояние, предоставляет операции изменения через методы и удовлетворяет контракту `@Entity` (Q7). Record подходит для снимка. Список снимка нужно защитить от последующих изменений, а у самих позиций должен быть подходящий контракт равенства и неизменяемости.

```java
import java.util.ArrayList;
import java.util.List;

record ItemDto(String sku, int quantity) {}

record OrderSnapshot(String id, List<ItemDto> items) {
    OrderSnapshot {
        items = List.copyOf(items);
    }
}

class SnapshotExample {
    public static void main(String[] args) {
        var items = new ArrayList<>(List.of(new ItemDto("book", 1)));
        var snapshot = new OrderSnapshot("o1", items);
        items.add(new ItemDto("pen", 2));
        System.out.println(snapshot.items().size()); // 1
    }
}
```

`final`-поле не позволяет заменить ссылку, но метод экземпляра может вызвать `add` на изменяемом списке внутри record. Такой код может компилироваться. Он плохо подходит для снимка и способен менять хеш объекта после вставки в коллекцию. Богатые вычисления над неизменяемыми компонентами при этом допустимы.

Обычный класс также подходит, когда необходимо расширять существующий класс, скрывать представление за стабильным API или выражать идентичность независимо от открытого набора компонентов. У record технически можно явно реализовать `equals` и `hashCode`, но равенство только по ссылке нарушает ожидаемый контракт копии из компонентов. Для проекта без preview stable-синтаксис records требует Java 16 или новее. [JLS 21 §8.10](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10), [Java SE 21, Record](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Record.html)

## Q15. Какие best practices при работе с records?

```text
Java 21. Нужен Config(String name, int timeout, List<String> tags).
Таймаут хранится в секундах и должен быть положительным при любом создании.
Должна быть фабрика с таймаутом в минутах. Изменение переданного списка
после создания не должно менять Config, а замена таймаута должна оставить
старый экземпляр как есть. Как реализовать эти требования?
```

За проверку положительного таймаута и за создание защищённой копии списка отвечает канонический конструктор. Именованная фабрика преобразует минуты в секунды с проверкой переполнения. Метод `withTimeout` строит новое значение и проходит ту же проверку.

```java
import java.util.List;
import java.util.Objects;

record Config(String name, int timeout, List<String> tags) {
    Config {
        Objects.requireNonNull(name, "name");
        if (timeout <= 0) throw new IllegalArgumentException("timeout must be positive");
        tags = List.copyOf(tags);
    }

    static Config ofMinutes(String name, int minutes, List<String> tags) {
        return new Config(name, Math.multiplyExact(minutes, 60), tags);
    }

    Config withTimeout(int newTimeout) {
        return new Config(name, newTimeout, tags);
    }
}
```

Для `Config.ofMinutes("worker", 2, tags)` таймаут равен `120`. У результата `withTimeout(30)` он равен `30`, а прежнее значение сохраняется. Изменение переданного списка не отражается в обоих объектах. Фабрика проверяет переполнение при смене единиц, а канонический конструктор действует для всех этих путей, включая прямой `new Config(...)`. У публичного record фабрика не скрывает канонический конструктор, который должен быть как минимум той же доступности.

При проверке чисел с плавающей точкой учитывайте специальные значения. Если допустим только конечный процент от 0 до 100, условие `!Double.isFinite(value) || value < 0 || value > 100` отвергнет и `NaN`, который прошёл бы две отдельные проверки границ. Для целых наборов данных выбирайте представление с нужным контрактом равенства (Q11). Когда нужна закрытая сумма вариантов, сочетайте records с sealed-типом (Q13). [JLS 21 §8.10.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.10.4), [Java SE 21, List.copyOf](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection))

## See also

- [Java 17-21](java-17-21-interview.md) — все новшества Java 17-21, sealed classes
- [Java Pattern Matching](java-pattern-matching-interview.md) — record patterns, deconstruction
- [Java OOP](java-oop-interview.md) — классы и объекты, наследование
- [Java Serialization](java-serialization-interview.md) — сериализация records
- [Java Generics](java-generics-interview.md) — generic records
- [Java Lombok](java-lombok-interview.md) — сравнение records и Lombok @Value
- [Java Core](java-core-interview.md) — основы Java
- [Java Jackson](java-jackson-interview.md) — serialization/deserialization records
- [Java Stream](java-stream-interview.md) — работа records в Stream API
- [Kotlin](../kotlin/kotlin-interview.md) — сравнение с Kotlin data classes
