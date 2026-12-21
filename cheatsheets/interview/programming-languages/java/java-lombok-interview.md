---
title: "Вопросы на собеседовании: Lombok"
description: "Аннотационный процессор Project Lombok: @Data, @Builder, @Value, @Slf4j, конфигурация, интеграция с JPA и MapStruct"
tags:
  - interview
  - java
  - java-lombok-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Lombok"
  - "Lombok interview"
  - "Lombok собеседование"
prerequisites:
  - "[[java-lombok]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Lombok`

`Project Lombok` дополняет Java-классы аксессорами, конструкторами, методами равенства и билдерами при компиляции. В примерах используется Lombok 1.18.48 с javac. Версия JDK оговорена отдельно там, где влияет на результат.

## Полезные ссылки

### Официальная документация

- [Project Lombok Official](https://projectlombok.org/) · полная документация по всем аннотациям
- [Lombok Feature List](https://projectlombok.org/features/) · список возможностей

### Baeldung tutorials

- [Introduction to Project Lombok](https://www.baeldung.com/intro-to-project-lombok) · основы
- [Lombok @Builder](https://www.baeldung.com/lombok-builder) · builder pattern
- [Lombok Constructor Annotations](https://www.baeldung.com/java-lombok-constructor-annotations-comparison)
- [Lombok @With](https://www.baeldung.com/lombok-with-annotations)
- [Lombok Configuration System](https://www.baeldung.com/lombok-configuration-system)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое `Lombok` и как он работает на этапе компиляции?](#q1)
- [Q2. Как подключить `Lombok` к проекту на Maven и Gradle?](#q2)
- [Q3. Что генерируют `@Getter` и `@Setter` и как управлять видимостью?](#q3)
- [Q4. Что делает `@ToString` и как настроить вывод полей?](#q4)
- [Q5. Что генерирует `@EqualsAndHashCode` и какие у него риски?](#q5)

**Конструкторы**
- [Q6. Чем отличаются `@NoArgsConstructor`, `@RequiredArgsConstructor` и `@AllArgsConstructor`?](#q6)
- [Q7. Что делает `@NonNull` в `Lombok` и где он применяется?](#q7)

**Комплексные аннотации**
- [Q8. Что именно генерирует комбинированная аннотация `@Data`?](#q8)
- [Q9. Чем `@Value` отличается от `@Data`?](#q9)
- [Q10. Что такое `@Accessors` и зачем он нужен?](#q10)

**Builder**
- [Q11. Как работает `@Builder` и что он генерирует?](#q11)
- [Q12. Что такое `@Builder.Default` и зачем он нужен?](#q12)
- [Q13. Что такое `@Singular` в `@Builder`?](#q13)
- [Q14. Что такое `@SuperBuilder` и зачем он нужен?](#q14)
- [Q15. Что такое `@With` и какую задачу он решает?](#q15)

**Логирование и утилиты**
- [Q16. Какие аннотации логирования есть в `Lombok` и что они генерируют?](#q16)
- [Q17. Что делает `@Cleanup` и нужен ли он в современной Java?](#q17)
- [Q18. Что делает `@SneakyThrows` и когда его стоит и не стоит использовать?](#q18)
- [Q19. Что такое `@Delegate` и как он работает?](#q19)
- [Q20. Что такое `@FieldNameConstants` и где он полезен?](#q20)

**Конфигурация и интеграция**
- [Q21. Что такое `lombok.config` и как его использовать?](#q21)
- [Q22. Какие проблемы возникают у `Lombok` с JPA-сущностями?](#q22)
- [Q23. Как `Lombok` интегрируется с `MapStruct` и в чём подвох?](#q23)
- [Q24. Что такое `delombok` и зачем он нужен?](#q24)
- [Q25. Каковы основная критика и ограничения `Lombok`?](#q25)
- [Q26. Как работают `@EqualsAndHashCode.Include` / `@EqualsAndHashCode.Exclude`?](#q26)
- [Q27. Как `Lombok` обрабатывает наследование в `@EqualsAndHashCode` и `@ToString`?](#q27)

---

<a id="q1"></a>

## Q1. Что такое `Lombok` и как он работает на этапе компиляции?

```java
// javac 21, Lombok 1.18.48 на classpath и processor path.
// Скомпилируйте оба класса, затем запустите Main без lombok.jar.
import lombok.Getter;

class Item {
    @Getter private final int count = 3;
}

class Main {
    public static void main(String[] args) {
        System.out.println(new Item().getCount());
    }
}
```

В javac Lombok запускается через механизм annotation processing (JSR 269). Его обработчики используют внутренние API javac и дополняют AST существующего класса. Затем javac создаёт обычный байткод с методом `Item.getCount()`. Отдельный Java-файл с геттером при такой сборке не появляется. Программа печатает `3`, хотя Lombok отсутствует в runtime classpath.

Стандартный интерфейс процессора позволяет создавать новые файлы через `Filer`. Изменение AST существующего класса опирается на внутренние API, поэтому при обновлении JDK нужно сверить совместимость Lombok. Для Eclipse/ECJ у Lombok другой путь интеграции. Поддержка методов в редакторе и запуск процессора в сборке проверяются отдельно. [Lombok Execution Path](https://projectlombok.org/contributing/lombok-execution-path)

<a id="q2"></a>

## Q2. Как подключить `Lombok` к проекту на Maven и Gradle?

```text
Один немодульный Java-модуль без module-info.java, javac 23, Lombok 1.18.48.
Используется Maven 3 с Compiler Plugin 3.14.1 либо Gradle Java plugin с toolchain 23.
В исходниках есть @Getter и вызов сгенерированного геттера. В runtime jar Lombok не нужен.
Нет -proc:none, -proc:full, ручного -processor и дополнительных плагинов обработки.
```

Сборка должна видеть типы аннотаций при компиляции и предоставить javac путь для поиска процессора. С JDK 23 одного присутствия Lombok на обычном classpath для запуска обработки недостаточно. В конфигурации ниже Gradle задаёт обе роли явными зависимостями.

```kotlin
dependencies {
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    // Если тестовые исходники сами используют аннотации Lombok.
    testCompileOnly("org.projectlombok:lombok:1.18.48")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.48")
}
```

В Maven 3 зависимость с `provided` доступна компилятору, а `annotationProcessorPaths` задаёт путь процессоров. `optional` влияет на транзитивность и сам по себе не заменяет `provided`.

```xml
<dependencies>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <version>1.18.48</version>
        <scope>provided</scope>
    </dependency>
</dependencies>
<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <version>3.14.1</version>
            <configuration>
                <annotationProcessorPaths>
                    <path>
                        <groupId>org.projectlombok</groupId>
                        <artifactId>lombok</artifactId>
                        <version>1.18.48</version>
                    </path>
                </annotationProcessorPaths>
            </configuration>
        </plugin>
    </plugins>
</build>
```

В немодульной сборке на JDK 21 обнаружение через обычный classpath ещё возможно без отдельного пути. Для модульной Maven-сборки Lombok документирует явный путь процессора также на более ранних JDK. [JDK 23 Release Notes](https://www.oracle.com/java/technologies/javase/23-relnote-issues.html), [Lombok Maven](https://projectlombok.org/setup/maven), [Lombok Gradle](https://projectlombok.org/setup/gradle)

<a id="q3"></a>

## Q3. Что генерируют `@Getter` и `@Setter` и как управлять видимостью?

```java
// Lombok 1.18.48, стандартные настройки, собственных аксессоров нет.
@Getter
@Setter
class User {
    private boolean active;
    private Boolean archived;
    @Setter(AccessLevel.NONE) private String id;
    @Getter(AccessLevel.PROTECTED) private final int version = 1;
}
```

Для `active` генерируются `public boolean isActive()` и `public void setActive(boolean active)`. Для обёртки `Boolean` геттер называется `getArchived()`. У `id` будет только публичный геттер. У `version` будет защищённый геттер. Сеттер для `final` от аннотации на классе не создаётся.

На классе `@Getter` и `@Setter` применяются к подходящим нестатическим полям. Аннотация на поле уточняет доступ (`PUBLIC`, `PROTECTED`, `PACKAGE`, `PRIVATE`) либо выключает генерацию этого аксессора через `NONE`. [Getter/Setter](https://projectlombok.org/features/GetterSetter)

<a id="q4"></a>

## Q4. Что делает `@ToString` и как настроить вывод полей?

```java
// Lombok 1.18.48. Включение имён полей и остальные настройки стандартные.
class Account {
    @Override public String toString() { return "Account(team=blue)"; }
}

@ToString(callSuper = true, onlyExplicitlyIncluded = true)
class User extends Account {
    @ToString.Include String name = "Ana";
    @ToString.Include(rank = 1) String role = "editor";
    String internalNote = "draft";
}
```

`new User().toString()` возвращает `User(super=Account(team=blue), role=editor, name=Ana)`. `callSuper` добавляет результат родительского метода. `rank` ставит `role` перед `name`, а `onlyExplicitlyIncluded` оставляет только явно включённые члены класса.

В стандартном режиме участвуют подходящие нестатические поля. Для исключения одного поля используют `@ToString.Exclude`, например на `internalCost` в классе `Order` с `@ToString`. Старые атрибуты `exclude` и `of` относятся к отдельному способу выбора. Их следует использовать отдельно от `Include` и `Exclude`. Для DTO, который попадает в журнал, явный список помогает удержать внутренние данные за пределами вывода. [ToString](https://projectlombok.org/features/ToString)

<a id="q5"></a>

## Q5. Что генерирует `@EqualsAndHashCode` и какие у него риски?

```java
// JDK 21, Lombok 1.18.48, стандартные настройки. Product напрямую наследует Object.
@EqualsAndHashCode
class Product {
    int sku = 1;
    transient String label;
    static int catalogue;
}
// Два новых Product различаются только label.
// Затем первый добавляют в HashSet<Product> и меняют его sku с 1 на 2.
```

По умолчанию участвуют подходящие нестатические поля без `transient`. В этом примере сравнивается только `sku`. Оба экземпляра с `sku = 1` равны. Изменение `sku` меняет хеш, так что в `HashSet` из JDK 21 поиск по изменённому ключу вернёт `false`. Общий контракт коллекций требует не менять состояние, через которое ключ участвует в равенстве.

Существенный фрагмент delombok, без служебных аннотаций.

```java
public boolean equals(Object o) {
    if (o == this) return true;
    if (!(o instanceof Product)) return false;
    Product other = (Product) o;
    if (!other.canEqual(this)) return false;
    if (this.sku != other.sku) return false;
    return true;
}

protected boolean canEqual(Object other) {
    return other instanceof Product;
}

public int hashCode() {
    final int PRIME = 59;
    int result = 1;
    result = result * PRIME + this.sku;
    return result;
}
```

Числа в реализации хеша относятся к этой генерации. При наследовании нужно согласовать контракт родителя и `callSuper` (Q27). У JPA-сущности с генерируемым идентификатором поле равенства может измениться при присвоении ключа (Q22). [EqualsAndHashCode](https://projectlombok.org/features/EqualsAndHashCode)

<a id="q6"></a>

## Q6. Чем отличаются `@NoArgsConstructor`, `@RequiredArgsConstructor` и `@AllArgsConstructor`?

```java
// Lombok 1.18.48. Сравните аннотации по одной на этом классе.
// Для @NoArgsConstructor сначала проверяется вариант без force.
class OrderService {
    private final String repository;
    @NonNull private String publisher;
    private final int batchSize = 10;
    private String prefix = "ORD";
    private static int total;
}
```

- `@NoArgsConstructor` просит конструктор без параметров. Он не компилируется, пока `repository` остаётся `final` без инициализации. `force = true` присвоит этому полю `null`. Проверка `@NonNull` при таком создании не добавляется.
- `@RequiredArgsConstructor` получает `repository` и `publisher` в порядке объявления. Для `publisher` появляется проверка на `null`.
- `@AllArgsConstructor` получает `repository`, `publisher` и `prefix`. Инициализированный `final batchSize` сохраняет значение 10. `static total` пропускается во всех вариантах.

`@RequiredArgsConstructor` подходит для Spring DI, когда зависимости хранятся в неинициализированных `final`-полях. Конструктор без параметров нужен переносимой JPA-сущности. Jackson допускает и другие способы создания объекта. [Constructor annotations](https://projectlombok.org/features/constructor)

<a id="q7"></a>

## Q7. Что делает `@NonNull` в `Lombok` и где он применяется?

```java
// Lombok 1.18.48. lombok.nonNull.exceptionType не задан.
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
class UserService {
    @NonNull private final String namespace;

    String create(@NonNull String name) {
        return namespace + "/" + name;
    }
}
// Сравните new UserService(null) и new UserService("demo").create(null).
```

Оба вызова завершаются `NullPointerException` с именем соответствующего параметра. В первом случае проверка находится в сгенерированном конструкторе, во втором Lombok вставляет её в написанный вручную метод перед вычислением результата. Аналогичная проверка поля возможна в сгенерированном сеттере.

Аннотация на поле сама по себе не перехватывает произвольную запись в это поле. Некоторые сторонние nullability-аннотации учитываются при генерации членов. Для вставки проверки непосредственно в написанный вручную метод здесь используется именно `lombok.NonNull`. Тип проверок настраивается через `lombok.nonNull.exceptionType`. [NonNull](https://projectlombok.org/features/NonNull)

<a id="q8"></a>

## Q8. Что именно генерирует комбинированная аннотация `@Data`?

```java
// Lombok 1.18.48, без дополнительных настроек и объявленных конструкторов.
@Data
class Address {
    @NonNull private final String street;
    private String city;
}
```

`@Data` объединяет генерацию геттеров, сеттеров, конструктора для обязательных полей, `toString`, `equals` и `hashCode`. У `Address` будут `getStreet()`, `getCity()`, `setCity(String)` и `Address(String street)` с проверкой на `null`. Сеттера для `street` нет.

Явно написанный конструктор отключает генерацию конструктора со стороны `@Data`. Для настройки `callSuper` и состава полей можно добавить отдельные `@ToString` или `@EqualsAndHashCode`. С изменяемым DTO это удобный набор методов. Для JPA-сущности контракт равенства и обход связей требуют отдельной проверки (Q22). [Data](https://projectlombok.org/features/Data)

<a id="q9"></a>

## Q9. Чем `@Value` отличается от `@Data`?

```java
// Lombok 1.18.48. Нет другого конструктора и дополнительных аннотаций.
@Value
class Basket {
    List<String> items;
}
// List<String> input = new ArrayList<>(List.of("tea"));
// Basket basket = new Basket(input);
// input.add("cake");
// Что изменится, если применить @Data вместо @Value?
```

`@Value` делает класс `final`, а поле по умолчанию `private final`. Создаёт геттер, конструктор по полям и методы `equals`, `hashCode`, `toString`. `basket.getItems()` после изменения входного списка содержит `[tea, cake]`: конструктор сохранил ссылку. Чтобы владеть неизменяемым снимком списка, можно явно применить `List.copyOf` в конструкторе.

При замене на `@Data` поле в данном исходнике остаётся изменяемым с исходной видимостью. Появляется сеттер, а конструктор по обязательным полям становится конструктором без аргументов. Вызов `new Basket(input)` тогда не компилируется. Java `record` финализирован в Java 16 и тоже требует отдельного решения для копирования изменяемых компонентов. [Value](https://projectlombok.org/features/Value), [JEP 395](https://openjdk.org/jeps/395)

<a id="q10"></a>

## Q10. Что такое `@Accessors` и зачем он нужен?

```java
// Lombok 1.18.48. Настроек lombok.accessors.* и собственных методов нет.
@Getter @Setter @Accessors(chain = true)
class ChainConfig { private int port; }

@Getter @Setter @Accessors(fluent = true, prefix = "m_")
class FluentConfig { private int m_port; }

// Сравните имена аксессоров и возвращаемые типы сеттеров.
```

У `ChainConfig` появятся `int getPort()` и `ChainConfig setPort(int)`. У `FluentConfig` появятся `int port()` и `FluentConfig port(int)`. При `fluent = true` режим `chain` по умолчанию тоже включается, но можно явно указать `chain = false`. Поле, не совпавшее с заданными префиксами, будет пропущено при генерации аксессоров.

Fluent-имена важны для интеграций, которые ищут JavaBeans-методы. Например, приватное поле Jackson может увидеть по явному `@JsonProperty` или через настройки видимости. Lombok добавил поддержку сочетания `@Jacksonized` и `@Accessors(fluent = true)` на классе в 1.18.40. Для JPA имеет значение выбранный способ доступа: `FIELD` читает поля, `PROPERTY` опирается на методы. [Accessors](https://projectlombok.org/features/experimental/Accessors), [Changelog](https://projectlombok.org/changelog), [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)

<a id="q11"></a>

## Q11. Как работает `@Builder` и что он генерирует?

```java
// Lombok 1.18.48. @Builder стоит на классе. Других конструкторов,
// своего билдера и настроек генерации нет.
@Builder
class Order {
    String id;
    int quantity;
}
// Order order = Order.builder().id("ORD-001").quantity(2).build();
```

`builder()` создаёт статический вложенный `OrderBuilder`. Вызовы `id` и `quantity` сохраняют значения в билдере и возвращают его, а `build()` передаёт их в сгенерированный package-private конструктор. Фрагмент delombok без служебных аннотаций и `toString()` билдера.

```java
class Order {
    String id;
    int quantity;

    Order(String id, int quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    public static class OrderBuilder {
        private String id;
        private int quantity;
        OrderBuilder() {}

        public OrderBuilder id(String id) {
            this.id = id;
            return this;
        }

        public OrderBuilder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Order build() {
            return new Order(this.id, this.quantity);
        }
    }

    public static OrderBuilder builder() {
        return new OrderBuilder();
    }
}
```

Когда `@Builder` стоит на конструкторе или методе, `build()` вызывает эту цель. Это позволяет, например, явно принять значение поля родителя в конструкторе подкласса. `toBuilder()` появляется при `toBuilder = true` для поддерживаемой цели. В сочетании с `@Value` package-private конструктор `@Builder` имеет приоритет над конструктором `@Value`. [Builder](https://projectlombok.org/features/Builder)

<a id="q12"></a>

## Q12. Что такое `@Builder.Default` и зачем он нужен?

```java
// Lombok 1.18.48. @Builder стоит на классе, конструкторов в исходнике нет.
@Builder
class Config {
    int legacyTimeout = 30;
    @Builder.Default int timeout = 30;
    @Builder.Default List<String> hosts = new ArrayList<>();
    final int retries = 2;
}
// Сравните поля Config.builder().build()
// и Config.builder().timeout(0).hosts(null).build().
```

Первый вызов даёт `legacyTimeout = 0`, `timeout = 30`, новый пустой список `hosts` и `retries = 2`. Второй сохраняет переданные `timeout = 0` и `hosts = null`. Инициализированный `final retries` без `@Builder.Default` остаётся обычным полем с инициализатором и не имеет метода в билдере. Для изменяемого `legacyTimeout` javac с Lombok предупреждает об игнорировании инициализатора при генерации билдера.

В delombok Lombok выносит инициализаторы `@Builder.Default` в статические методы и отмечает вызов метода билдера отдельным флагом. Существенные части генерации для `timeout` и вызова конструктора.

```java
private static int $default$timeout() { return 30; }

// Члены ConfigBuilder.
private boolean timeout$set;
private int timeout$value;

public ConfigBuilder timeout(int timeout) {
    this.timeout$value = timeout;
    this.timeout$set = true;
    return this;
}

public Config build() {
    int timeout$value = this.timeout$value;
    if (!this.timeout$set) timeout$value = Config.$default$timeout();
    List<String> hosts$value = this.hosts$value;
    if (!this.hosts$set) hosts$value = Config.$default$hosts();
    return new Config(this.legacyTimeout, timeout$value, hosts$value);
}
```

Сгенерированный `@NoArgsConstructor` может воспользоваться default-методом. Написанный вручную конструктор должен сам задать нужное значение или делегировать конструктору, который его задаёт. Конструктор, принимающий значение как аргумент, использует переданное значение. [Builder.Default](https://projectlombok.org/features/Builder#builderdefault)

<a id="q13"></a>

## Q13. Что такое `@Singular` в `@Builder`?

```java
// Lombok 1.18.48, обычный java.util.List, без Guava и дополнительных настроек.
@Builder
class Report {
    @Singular List<String> errors;
}
// var builder = Report.builder().error("missing").errors(List.of("format"));
// Report first = builder.build();
// Report second = builder.clearErrors().error("duplicate").build();
// Что содержат first.errors и second.errors? Что сделает first.errors.add("other")?
```

`error` накапливает один элемент, `errors` добавляет переданную коллекцию целиком, `clearErrors` сбрасывает накопленное. `first.errors` содержит `[missing, format]`, `second.errors` содержит `[duplicate]`. Попытка добавления в первый список бросает `UnsupportedOperationException`. Сборка создаёт отдельный неизменяемый снимок структуры коллекции. Сами элементы могут быть изменяемыми.

Для `Set<Metric> metrics` имя одиночного метода можно задать через `@Singular("metric")`. Для поддерживаемого `Map` одиночный метод принимает ключ и значение. Конкретная реализация коллекции зависит от типа, размера и настроек. [Builder и Singular](https://projectlombok.org/features/Builder)

<a id="q14"></a>

## Q14. Что такое `@SuperBuilder` и зачем он нужен?

```java
// Lombok 1.18.48: import lombok.SuperBuilder. Стандартные настройки.
@SuperBuilder
class Animal {
    String name;
    @Builder.Default int age = 3;
}
@SuperBuilder
class Dog extends Animal {
    String breed;
}
// Dog dog = Dog.builder().name("Rex").breed("Husky").build();
```

У `dog` будут `name = "Rex"`, `age = 3` и `breed = "Husky"`. Билдер `Dog` наследует API `AnimalBuilder`. Параметр `B` и метод `self()` позволяют вызову `name` сохранить тип билдера потомка, чтобы после него был доступен `breed`. При создании объекта `super(b)` передаёт родителю тот же билдер.

Существенные декларации и тела из delombok. Служебные аннотации, имена с полными квалификаторами и часть методов опущены.

```java
// В Animal
public static abstract class AnimalBuilder<C extends Animal, B extends AnimalBuilder<C, B>> {
    private String name;
    public B name(String name) {
        this.name = name;
        return self();
    }
    protected abstract B self();
    public abstract C build();
}

// В Dog
public static abstract class DogBuilder<C extends Dog, B extends DogBuilder<C, B>>
        extends Animal.AnimalBuilder<C, B> {
    private String breed;
    public B breed(String breed) {
        this.breed = breed;
        return self();
    }
}

private static final class DogBuilderImpl extends DogBuilder<Dog, DogBuilderImpl> {
    protected DogBuilderImpl self() { return this; }
    public Dog build() { return new Dog(this); }
}

protected Dog(DogBuilder<?, ?> b) {
    super(b);
    this.breed = b.breed;
}

public static DogBuilder<?, ?> builder() { return new DogBuilderImpl(); }
```

Нужна согласованная цепочка `@SuperBuilder` на пользовательских классах предков. Обычный `@Builder` не заменяет родительский super-builder. При `toBuilder = true` этот режим нужно включить и на предках. В Lombok 1.18.48 аннотация переехала в `lombok.SuperBuilder`, прежний импорт `lombok.experimental.SuperBuilder` ещё принимается. [SuperBuilder](https://projectlombok.org/features/SuperBuilder), [Changelog](https://projectlombok.org/changelog)

<a id="q15"></a>

## Q15. Что такое `@With` и какую задачу он решает?

```java
// Lombok 1.18.48, стандартная конфигурация.
@Value
@With
class User {
    String name;
    boolean active;
}
// String name = new String("Ana");
// User alice = new User(name, true);
// Сравните alice == alice.withName(name),
// alice == alice.withName(new String("Ana")) и alice.isActive() после alice.withActive(false).
```

Для ссылочного поля `withName` сравнивает ссылки через `==`. В первом сравнении результат `true`, во втором `false`. Метод `withActive(false)` возвращает экземпляр с новым значением, а `alice.isActive()` остаётся `true`.

Фрагмент delombok без служебных аннотаций.

```java
public User withName(String name) {
    return this.name == name ? this : new User(name, this.active);
}

public User withActive(boolean active) {
    return this.active == active ? this : new User(this.name, active);
}
```

Генерация опирается на подходящий конструктор с параметрами для участвующих полей в порядке объявления. Остальные значения передаются как есть. Глубокой копии вложенных объектов здесь нет. Такой API удобен для value objects и пошаговых преобразований. У `record` методы `withX` при необходимости пишут явно. [With](https://projectlombok.org/features/With)

<a id="q16"></a>

## Q16. Какие аннотации логирования есть в `Lombok` и что они генерируют?

```java
// Lombok 1.18.48, SLF4J API доступен при компиляции.
// Нет своего поля log, topic, модификатора access и ключей lombok.log.*.
@Slf4j
class OrderService {
    void process(String id) {
        log.info("Processing order: {}", id);
    }
}
```

`@Slf4j` генерирует поле с API SLF4J. Фрагмент delombok без служебных аннотаций.

```java
private static final org.slf4j.Logger log =
    org.slf4j.LoggerFactory.getLogger(OrderService.class);
```

Для одного класса выбирают одну подходящую аннотацию. `@Log4j2` использует API Log4j 2, `@Log` использует JUL, `@CommonsLog` использует Commons Logging, `@JBossLog` использует JBoss Logging, `@Flogger` использует Google Flogger. SLF4J служит фасадом. Конкретный провайдер и поведение вывода зависят от runtime-конфигурации.

Имя поля и статичность настраиваются ключами `lombok.log.fieldName` и `lombok.log.fieldIsStatic`. Начиная с Lombok 1.18.42 модификатор доступа у аннотаций логирования можно изменить через `access`. [Log](https://projectlombok.org/features/log), [Changelog](https://projectlombok.org/changelog)

<a id="q17"></a>

## Q17. Что делает `@Cleanup` и нужен ли он в современной Java?

```java
// JDK 21, Lombok 1.18.48. Создание R завершается успешно.
// Для сравнения замените объявление r и следующий throw на try (R r = new R()) { ... }.
class CleanupCase {
    static class R implements AutoCloseable {
        public void close() { throw new IllegalStateException("close"); }
    }

    static void use() {
        @Cleanup R r = new R();
        throw new IllegalArgumentException("body");
    }
}
```

`@Cleanup` генерирует `finally` для остатка области видимости после успешной инициализации локальной переменной. По умолчанию для ненулевого значения вызывается метод `close()`. Имя метода можно задать явно. В примере наружу выходит `IllegalStateException("close")`: исключение из `finally` перекрывает исключение из тела.

С `try-with-resources` исключение `IllegalArgumentException("body")` остаётся основным, а `IllegalStateException("close")` доступно через `getSuppressed()`. Оба механизма вызывают освобождение, но само закрытие может завершиться ошибкой. [Cleanup](https://projectlombok.org/features/Cleanup), [JLS 21, try-with-resources](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.20.3)

<a id="q18"></a>

## Q18. Что делает `@SneakyThrows` и когда его стоит и не стоит использовать?

```java
// javac 21, Lombok 1.18.48. Вызывающий код видит только сигнатуру read().
class ReadCase {
    @SneakyThrows(java.io.IOException.class)
    static void read() {
        throw new java.io.IOException("fixture");
    }
}
// Можно ли обернуть только вызов ReadCase.read() в catch (IOException e)?
// Какой объект исключения получит вызывающий код в catch (Exception e)?
```

`@SneakyThrows` сохраняет исходный объект `IOException`, а в сигнатуре `read()` нет `throws IOException`. Lombok генерирует перехват и проброс оригинального исключения. В коде delombok это выражено через `Lombok.sneakyThrow(e)`, который использует стирание типов. При обычной компиляции javac Lombok убирает вспомогательный вызов из байткода, чтобы не требовать `lombok.jar` при таком пробросе. Для JDK 26 соответствующий регрессионный дефект исправлен в Lombok 1.18.48.

Для `try`, где единственный вызов имеет такую сигнатуру, отдельный `catch (IOException e)` javac отклоняет. `catch (Exception e)` получит исходный `IOException("fixture")`. Аннотация предназначена для методов и конструкторов. В лямбде можно вызвать отдельно аннотированный метод. В публичном API явный `throws` или документированная обёртка делают границу обработки видимой. [SneakyThrows](https://projectlombok.org/features/SneakyThrows), [Changelog](https://projectlombok.org/changelog)

<a id="q19"></a>

## Q19. Что такое `@Delegate` и как он работает?

```java
// Lombok 1.18.48: import lombok.experimental.Delegate.
interface UserRepository {
    String findById(long id);
    void save(String user);
}

class UserService {
    @Delegate private final UserRepository repository;

    UserService(UserRepository repository) {
        this.repository = repository;
    }
}
```

Lombok создаёт публичные методы-обёртки из публичных методов типа поля, кроме методов `Object`. Например, `findById(long id)` возвращает `this.repository.findById(id)`, а `save(String user)` вызывает `this.repository.save(user)`. Объект продолжает хранить исходную ссылку. Само объявление класса не получает `implements UserRepository` от аннотации.

Через `types` можно сузить источник методов, а через `excludes` убрать сигнатуры. `@Delegate` также применим к методу без аргументов с подходящим возвращаемым типом. Для экспериментальной аннотации особенно важно проверить сгенерированные сигнатуры при перегрузках и стирании generics. [Delegate](https://projectlombok.org/features/experimental/Delegate)

<a id="q20"></a>

## Q20. Что такое `@FieldNameConstants` и где он полезен?

```java
// Lombok 1.18.48: import lombok.experimental.FieldNameConstants.
// Стандартные настройки имени и регистра, своего вложенного типа нет.
@FieldNameConstants
class User {
    private String name;
    private transient String draft;
    private static int total;
}
// Сравните обычный режим и @FieldNameConstants(asEnum = true).
```

В обычном режиме появится `public static final class Fields` со строковыми константами `name = "name"` и `draft = "draft"`. В режиме `asEnum = true` появится enum `Fields` с элементами `name` и `draft`. Статическое поле `total` пропускается. В javac-обработчике Lombok 1.18.48 модификатор `transient` сам по себе поле не исключает, хотя страница справки описывает другое поведение. Для исключения `draft` укажите `@FieldNameConstants.Exclude`. `innerTypeName` настраивает имя вложенного типа, а `level` его видимость.

В JPA Criteria API вызов `root.get(User.Fields.name)` передаёт строковое имя атрибута. При переименовании поля со старой ссылкой на константу ошибка обнаружится при повторной компиляции. Генератор не проверяет совпадение с проекцией внешнего API или именем столбца. [FieldNameConstants](https://projectlombok.org/features/experimental/FieldNameConstants), [обработчик javac 1.18.48](https://github.com/projectlombok/lombok/blob/v1.18.48/src/core/lombok/javac/handlers/HandleFieldNameConstants.java#L74-L84)

<a id="q21"></a>

## Q21. Что такое `lombok.config` и как его использовать?

```text
Lombok 1.18.48. Для /repo/src/main/java/demo/Example.java с @Slf4j других настроек нет.
/repo/lombok.config: lombok.log.fieldName = logger
/repo/src/main/lombok.config: config.stopBubbling = true
/repo/src/main/java/demo/lombok.config: lombok.log.fieldIsStatic = false
Определите имя поля и будет ли оно статическим.
```

Lombok ищет настройки от каталога исходного файла вверх по дереву. Для `Example.java` он применяет `lombok.log.fieldIsStatic = false`, а на уровне `src/main` прекращает подъём. Настройка из `/repo` не участвует, поэтому поле называется `log` и является полем экземпляра. Для скалярного ключа ближайшая настройка переопределяет более далёкую. Для ключей-списков действуют предусмотренные операции добавления и удаления.

```properties
config.stopBubbling = true
lombok.data.flagUsage = error
lombok.sneakyThrows.flagUsage = warning
lombok.log.fieldName = logger
lombok.addLombokGeneratedAnnotation = true
lombok.addSuppressWarnings = false
```

`flagUsage` позволяет сообщать о применении аннотации на этапе компиляции. `@lombok.Generated` добавляется по умолчанию с 1.18.34. Инструмент покрытия, который фильтрует эту аннотацию на сгенерированных методах, может исключать их из отчёта. [Configuration](https://projectlombok.org/features/configuration), [Changelog](https://projectlombok.org/changelog)

<a id="q22"></a>

## Q22. Какие проблемы возникают у `Lombok` с JPA-сущностями?

```java
// Lombok 1.18.48, Jakarta Persistence 3.2, доступ FIELD.
// a и b: два новых Order с id == null. Позже провайдер присвоит a.id.
// В рассматриваемом графе a.items содержит item, у которого item.order == a.
// Обе стороны связи уже доступны в памяти, свои equals/hashCode/toString отсутствуют.
@Entity @Getter @Setter @ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
class Order {
    @Id @GeneratedValue @EqualsAndHashCode.Include Long id;
    @OneToMany(mappedBy = "order") List<OrderItem> items = new ArrayList<>();
    protected Order() {}
}
@Entity @Getter @Setter @ToString
class OrderItem {
    @Id @GeneratedValue Long id;
    @ManyToOne Order order;
    protected OrderItem() {}
}
```

В равенстве двух `Order` участвует только `id`. Поэтому `a.equals(b)` вернёт `true`, а при добавлении обоих в `HashSet` сохранится один элемент. Когда провайдер присвоит идентификатор, хеш `a` может измениться. Момент присвоения зависит от стратегии генерации и провайдера, поэтому привязывать изменение хеша к выходу из `persist()` в общем случае нельзя.

В показанном графе `a.toString()` проходит через список к `item.toString()`, который снова вызывает `a.toString()`. Цикл заканчивается `StackOverflowError`. Связь можно исключить через `@ToString.Exclude` или использовать явный список скалярных полей. В реальном JPA ещё нужно учитывать, когда обращение к связи инициирует lazy-загрузку. `@Data` добавляет и равенство, и строковое представление, поэтому требует особого внимания к обеим проблемам.

В переносимой модели Jakarta Persistence 3.2 сущности нужен `public` или `protected` конструктор без аргументов, а персистентные поля должны быть non-final. `@NoArgsConstructor(access = AccessLevel.PROTECTED)` подходит при допустимых полях. `force = true` только инициализирует незаданные `final`-поля значениями по умолчанию. Он не восстанавливает инварианты и не отменяет ограничения спецификации. Для равенства выбирают стабильную бизнес-идентичность, если она есть, либо задают собственный контракт с учётом жизненного цикла и прокси. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)

<a id="q23"></a>

## Q23. Как `Lombok` интегрируется с `MapStruct` и в чём подвох?

```java
// javac 21. В одном модуле Lombok 1.18.48 и MapStruct 1.6.3.
// javac запускает MapStruct прежде Lombok. Оба процессора на processor path.
// Сравните сборки без binding и с lombok-mapstruct-binding 0.2.0 на том же пути.
// Нет вручную написанного getName() и отдельной компиляции Source.
@Getter
class Source { private String name; }

record Target(String name) {}

@Mapper
interface UserMapper {
    @Mapping(source = "name", target = "name")
    Target map(Source source);
}
```

MapStruct должен увидеть свойства после того, как Lombok дополнит AST. Для Lombok 1.18.16+ официальный рецепт совместной компиляции добавляет `lombok-mapstruct-binding` в путь процессоров. Binding подключает SPI MapStruct, который помогает отложить анализ изменяемого типа. В заданном порядке без binding компиляция завершается ошибкой о свойстве `name`: MapStruct ещё не видит геттер. С binding MapStruct дожидается появления метода и генерирует вызов `source.getName()`. При другом порядке сборка может пройти и без binding, но полагаться на перестановку зависимостей вместо механизма координации не стоит.

```kotlin
dependencies {
    compileOnly("org.projectlombok:lombok:1.18.48")
    implementation("org.mapstruct:mapstruct:1.6.3")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok-mapstruct-binding:0.2.0")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")
}
```

Для Maven 3 те же три артефакта размещаются в `annotationProcessorPaths`. API MapStruct и аннотации Lombok остаются зависимостями исходного кода. При раздельной компиляции модель может уже содержать геттеры в готовом байткоде. [MapStruct 1.6.3, Lombok](https://mapstruct.org/documentation/stable/reference/html/#lombok)

<a id="q24"></a>

## Q24. Что такое `delombok` и зачем он нужен?

```bash
# JDK 21. lombok.jar содержит Lombok 1.18.48.
# src содержит Item.java с @Getter на int count, сторонних типов нет.
# Каталог src-delombok находится вне src.
java -jar lombok.jar delombok src/ -d src-delombok/
```

`delombok` выводит Java-исходники с развёрнутыми членами. Для `Item` в новом исходнике будет метод `getCount()`. Для сборки отдельного снимка могут понадобиться зависимости исходного кода, а в выводе могут сохраниться служебные аннотации Lombok, например `@lombok.Generated`.

Такой снимок используют для анализа сгенерированного API, миграции, ревью или передачи Javadoc и анализаторам, которые не учитывают Lombok. Для проектов с зависимостями их classpath задают отдельно. [Delombok](https://projectlombok.org/features/delombok)

<a id="q25"></a>

## Q25. Каковы основная критика и ограничения `Lombok`?

```text
Немодульная сборка javac переходит с JDK 25 на JDK 26.
Lombok остаётся на версии 1.18.42. Путь процессора настроен, IDE показывает аксессоры.
Релиз требует воспроизводимой компиляции в CI и проверки публичного API после обновления.
```

Успех подсветки в IDE не подтверждает совместимость Lombok с новым javac. В changelog поддержка JDK 25 появляется в 1.18.40, а поддержка JDK 26 в 1.18.46. Для этого перехода нужно выбрать совместимый релиз Lombok и проверить сборку на целевом JDK. Публичные сигнатуры после обновления удобно проверять по delombok или байткоду.

Кодогенерация экономит шаблонные строки, но часть поведения скрыта за аннотациями и `lombok.config`. Для ревью важны конкретные контракты: поля в равенстве, методы доступа, вызов конструктора, работа с lazy-связями. С `record` (Java 16) простые классы данных могут обойтись стандартными средствами языка. Sealed-классы (Java 17) решают задачу ограничения иерархии. В проекте с Lombok отдельно проверяются IDE, сборка и инструменты анализа. [Changelog](https://projectlombok.org/changelog), [JEP 395](https://openjdk.org/jeps/395), [JEP 409](https://openjdk.org/jeps/409)

<a id="q26"></a>

## Q26. Как работают `@EqualsAndHashCode.Include` / `@EqualsAndHashCode.Exclude`?

```java
// Lombok 1.18.48. Стандартные настройки. Каждый объект имеет name != null.
@EqualsAndHashCode
class Product {
    String name;
    @EqualsAndHashCode.Exclude String description;

    @EqualsAndHashCode.Include(replaces = "name")
    String normalizedName() {
        return name.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
// Первый Product: name = " ANA ", description = "first".
// Второй Product: name = "ana", description = "second".
```

Два экземпляра равны и имеют одинаковый хеш. `description` исключено, а результат `normalizedName()` используется вместо поля `name` через `replaces`. Без `replaces = "name"` метод с другим именем добавился бы к выборке, сохранив сравнение исходных значений `name`.

С `onlyExplicitlyIncluded = true` участвуют только поля и методы, помеченные `@EqualsAndHashCode.Include`. Например, можно включить только стабильный `sku` и оставить остальные поля без аннотаций. Включённый метод должен быть без параметров и возвращать значение, согласованное с контрактом равенства. [EqualsAndHashCode](https://projectlombok.org/features/EqualsAndHashCode)

<a id="q27"></a>

## Q27. Как `Lombok` обрабатывает наследование в `@EqualsAndHashCode` и `@ToString`?

```java
// Lombok 1.18.48. Нет переопределений и lombok.*.callSuper в lombok.config.
@EqualsAndHashCode @ToString
class BaseEntity {
    int id;
    BaseEntity(int id) { this.id = id; }
}

@EqualsAndHashCode @ToString
class Shipment extends BaseEntity {
    String ref;
    Shipment(int id, String ref) { super(id); this.ref = ref; }
}
// a = new Shipment(1, "X"), b = new Shipment(2, "X").
// Сравните a.equals(b) и a.toString() как есть, затем после установки
// callSuper = true у обеих аннотаций Shipment.
```

В исходном варианте `a.equals(b)` возвращает `true`, а `a.toString()` возвращает `Shipment(ref=X)`. С настройкой `callSuper = true` у обеих аннотаций значения становятся `false` и `Shipment(super=BaseEntity(id=1), ref=X)`.

Существенные фрагменты delombok для второго варианта.

```java
public boolean equals(Object o) {
    if (o == this) return true;
    if (!(o instanceof Shipment)) return false;
    Shipment other = (Shipment) o;
    if (!other.canEqual(this)) return false;
    if (!super.equals(o)) return false;
    Object left = this.ref;
    Object right = other.ref;
    if (left == null ? right != null : !left.equals(right)) return false;
    return true;
}

protected boolean canEqual(Object other) {
    return other instanceof Shipment;
}

public int hashCode() {
    final int PRIME = 59;
    int result = super.hashCode();
    Object ref = this.ref;
    result = result * PRIME + (ref == null ? 43 : ref.hashCode());
    return result;
}

public String toString() {
    return "Shipment(super=" + super.toString() + ", ref=" + this.ref + ")";
}
```

`callSuper` вызывает реализации родителя. В этом примере они уже учитывают `id`. Если родитель оставил равенство по идентичности объекта, `super.equals` сохранит эту особенность. Правило для равенства и правило для вывода задаются независимо. При стандартной конфигурации `@EqualsAndHashCode` на классе с предком, отличным от `Object`, выдаёт предупреждение, пока решение не указано явно. Явное `callSuper = false` подавляет предупреждение и сохраняет сравнение только по собственным полям. [EqualsAndHashCode](https://projectlombok.org/features/EqualsAndHashCode), [ToString](https://projectlombok.org/features/ToString)

## See also

- [Java Annotations](java-annotations-interview.md) · Lombok реализован через JSR 269 annotation processing, AST трансформация
- [Java Initialization](java-initialization-interview.md) · конструкторы, init-блоки, final поля · всё это затрагивает @Builder, @Value
- [MapStruct](java-mapstruct-interview.md) · интеграция совместная обработка и binding
- [Jackson](java-jackson-interview.md) · обнаружение fluent-аксессоров и @JsonProperty
- [Java Core](java-core-interview.md) · equals/hashCode контракт, который Lombok реализует
- [Java OOP](java-oop-interview.md) · наследование, @SuperBuilder, callSuper в @EqualsAndHashCode
- [Spring Data JPA](../../frameworks/spring/spring-data-jpa-interview.md) · проблемы @Data/@EqualsAndHashCode на JPA-сущностях
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) · @RequiredArgsConstructor + final fields = рекомендованный Spring DI
- [Unit Testing](../../testing/unit-testing-interview.md) · lombok.addLombokGeneratedAnnotation для исключения из JaCoCo
- [Design Patterns](../../design-patterns/design-patterns-interview.md) · Builder (Q11-Q14), Delegate (@Delegate), Value Object (@Value)
- [Шпаргалка: Lombok: автоматизация шаблонного кода](../../../libraries/java/java-lombok.md) · теория
