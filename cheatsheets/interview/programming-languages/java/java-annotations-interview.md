---
title: "Вопросы на собеседовании: Аннотации Java"
description: "Комплексное руководство по вопросам собеседования на тему Java Annotations: создание, мета-аннотации, Retention, Annotation Processing, рефлексия, Spring, Bean Validation"
tags:
  - interview
  - programming-languages
  - java-annotations-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Annotations"
  - "Java Annotations interview"
  - "Java Annotations собеседование"
prerequisites: []
next: []
updated: "2026-11-07"
---
# Вопросы на собеседовании: Аннотации Java

Комплексное руководство по вопросам собеседования на тему `Java Annotations` для `Senior Java Developer`. Включает
детальные объяснения концепций, практические примеры на `Java` + `Spring`, best practices и troubleshooting.

## Полезные ссылки

### Официальная документация

- [Java Annotations Documentation](https://docs.oracle.com/javase/tutorial/java/annotations/) — официальное руководство Oracle
- [Annotation API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/annotation/package-summary.html) — API пакета java.lang.annotation
- [Reflection API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/reflect/package-summary.html) — рефлексия для работы с аннотациями

### Baeldung

- [Java Annotation Processing and Creating a Builder — Baeldung](https://www.baeldung.com/java-annotation-processing-builder) — annotation processing и генерация кода
- [Creating a Custom Annotation in Java — Baeldung](https://www.baeldung.com/java-custom-annotation) — создание кастомных аннотаций
- [Scanning Java Annotations at Runtime — Baeldung](https://www.baeldung.com/java-scan-annotations-runtime) — сканирование аннотаций через рефлексию
- [Overview of Java Built-in Annotations — Baeldung](https://www.baeldung.com/java-default-annotations) — встроенные аннотации Java (@Override, @Deprecated, @SuppressWarnings)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы аннотаций**
- [Q1. (!) Что такое `Annotation` в Java?](#q1--что-такое-annotation-в-java)
- [Q2. (!) Какие стандартные аннотации есть в Java?](#q2--какие-стандартные-аннотации-есть-в-java)
- [Q3. (!) Как создать собственную аннотацию?](#q3--как-создать-собственную-аннотацию)
- [Q4. (!) Какие типы допустимы для элементов аннотации?](#q4--какие-типы-допустимы-для-элементов-аннотации)
- [Q5. Какие элементы программы могут быть аннотированы?](#q5-какие-элементы-программы-могут-быть-аннотированы)
- [Q6. Что такое `value()` и `default` в аннотациях?](#q6-что-такое-value-и-default-в-аннотациях)

**Мета-аннотации и `RetentionPolicy`**
- [Q7. (!) Что такое мета-аннотации?](#q7--что-такое-мета-аннотации)
- [Q8. (!) Что такое `RetentionPolicy` и как выбрать нужную?](#q8--что-такое-retentionpolicy-и-как-выбрать-нужную)
- [Q9. Что такое `@Target` и `ElementType`?](#q9-что-такое-target-и-elementtype)
- [Q10. Что такое `@Documented` и `@Inherited`?](#q10-что-такое-documented-и-inherited)
- [Q11. Как `@Inherited` работает с интерфейсами и методами?](#q11-как-inherited-работает-с-интерфейсами-и-методами)
- [Q12. Что такое `TYPE_USE` и `TYPE_PARAMETER` (`Java 8`)?](#q12-что-такое-type_use-и-type_parameter-java-8)

**Повторяемые и составные аннотации**
- [Q13. (!) Что такое повторяемые аннотации (`@Repeatable`)?](#q13--что-такое-повторяемые-аннотации-repeatable)
- [Q14. Что такое составные (composed) аннотации?](#q14-что-такое-составные-composed-аннотации)
- [Q15. Можно ли наследовать аннотации через `extends`?](#q15-можно-ли-наследовать-аннотации-через-extends)

**Рефлексия и обработка аннотаций в `Runtime`**
- [Q16. (!) Как получить аннотации через `Reflection`?](#q16--как-получить-аннотации-через-reflection)
- [Q17. В чём разница между `getAnnotation()` и `getDeclaredAnnotation()`?](#q17-в-чём-разница-между-getannotation-и-getdeclaredannotation)
- [Q18. Как сканировать аннотации по пакету в runtime?](#q18-как-сканировать-аннотации-по-пакету-в-runtime)
- [Q19. Как получить аннотации параметров метода?](#q19-как-получить-аннотации-параметров-метода)
- [Q20. Как работает `AnnotatedElement` API?](#q20-как-работает-annotatedelement-api)

**`Annotation Processing` (compile-time)**
- [Q21. (!) Что такое `Annotation Processor` и как он работает?](#q21--что-такое-annotation-processor-и-как-он-работает)
- [Q22. (!) Как написать собственный `Annotation Processor`?](#q22--как-написать-собственный-annotation-processor)
- [Q23. Что такое раунды обработки (`processing rounds`)?](#q23-что-такое-раунды-обработки-processing-rounds)
- [Q24. Как зарегистрировать `Annotation Processor`?](#q24-как-зарегистрировать-annotation-processor)
- [Q25. Какие ограничения есть у `Annotation Processing API`?](#q25-какие-ограничения-есть-у-annotation-processing-api)
- [Q26. Какие фреймворки используют `Annotation Processing`?](#q26-какие-фреймворки-используют-annotation-processing)

**Аннотации в `Spring` и `Bean Validation`**
- [Q27. (!) Как аннотации используются в `Spring`?](#q27--как-аннотации-используются-в-spring)
- [Q28. Как `Spring AOP` использует аннотации и прокси?](#q28-как-spring-aop-использует-аннотации-и-прокси)
- [Q29. (!) Как создать собственную аннотацию для `Spring AOP`?](#q29--как-создать-собственную-аннотацию-для-spring-aop)
- [Q30. (!) Как аннотации используются в `Bean Validation`?](#q30--как-аннотации-используются-в-bean-validation)
- [Q31. Как создать кастомный валидатор с `@Constraint`?](#q31-как-создать-кастомный-валидатор-с-constraint)

**Аннотации в `Jackson`, `JPA` и других библиотеках**
- [Q32. Как аннотации используются в `Jackson`?](#q32-как-аннотации-используются-в-jackson)
- [Q33. Как аннотации используются в `JPA`/`Hibernate`?](#q33-как-аннотации-используются-в-jpahibernate)

**Специальные случаи и best practices**
- [Q34. Что такое `@SafeVarargs` и `@FunctionalInterface`?](#q34-что-такое-safevarargs-и-functionalinterface)
- [Q35. Будет ли компилироваться аннотация с дубликатами в `@Target`?](#q35-будет-ли-компилироваться-аннотация-с-дубликатами-в-target)
- [Q36. (!) Best practices при создании кастомных аннотаций?](#q36--best-practices-при-создании-кастомных-аннотаций)
- [Q37. Как аннотации влияют на производительность?](#q37-как-аннотации-влияют-на-производительность)

**APT, Lombok, MapStruct, KSP и новые темы**
- [Q38. Как работает APT (Annotation Processing Tool) и каковы фазы javac?](#q38-как-работает-apt-annotation-processing-tool-и-каковы-фазы-javac)
- [Q39. Как Lombok использует APT и какие подводные камни при работе с Kotlin?](#q39-как-lombok-использует-apt-и-какие-подводные-камни-при-работе-с-kotlin)
- [Q40. Как MapStruct генерирует маппинги через APT?](#q40-как-mapstruct-генерирует-маппинги-через-apt)
- [Q41. Что такое KSP (Kotlin Symbol Processing) и чем лучше KAPT?](#q41-что-такое-ksp-kotlin-symbol-processing-и-чем-лучше-kapt)
- [Q42. Что такое Repeatable аннотации (@Repeatable) и container annotation?](#q42-что-такое-repeatable-аннотации-repeatable-и-container-annotation)
- [Q43. Как TYPE_USE и Checker Framework помогают проверять @NonNull?](#q43-как-type_use-и-checker-framework-помогают-проверять-nonnull)

## Q1. (!) Что такое `Annotation` в Java?

**Аннотация** -- это метка-метаданные на элементе кода (классе, методе, поле, параметре), которая сама по себе ничего не делает: она лишь несёт информацию для того, кто её прочитает. Сам код от аннотации не меняется -- меняется поведение инструментов, которые её видят. Это форма метапрограммирования, введённая в `Java 5` (JSR 175) и ставшая фундаментом современной разработки, особенно в [Java Core](java-core-interview.md) и фреймворках вроде `Spring`.

Кто и когда читает аннотацию -- зависит от того, на каком этапе она «живёт» (см. `RetentionPolicy`, Q8):
- **Компилятор** -- `@Override` заставляет проверить, что метод действительно переопределяет метод суперкласса (иначе ошибка компиляции).
- **Инструменты этапа компиляции** -- `Lombok` по аннотации генерирует геттеры/сеттеры, `MapStruct` -- код мапперов.
- **Runtime-фреймворки** -- `Spring` читает метаданные классов при поиске компонентов, а при создании бинов и вызовах использует аннотации для настройки внедрения зависимостей и прокси.

```mermaid
graph TD
    A["Аннотация в исходном коде"] --> B{"RetentionPolicy?"}
    B -->|SOURCE| C["Только компиляция<br/>Override, Lombok"]
    B -->|CLASS| D["Сохранена в .class<br/>Bytecode-инструментация"]
    B -->|RUNTIME| E["Доступна через Reflection<br/>Spring, JPA, Jackson"]
    C --> F["Удалена после компиляции"]
    D --> G["Не видна через Reflection API"]
    E --> H["Читается в runtime"]
```

Пример использования аннотаций в реальном приложении:

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false)
    @NotNull
    @Size(min = 3, max = 50)
    private String username;

    @Override
    public String toString() {
        return "User{id=" + id + "}";
    }
}

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @PreAuthorize("hasRole('ADMIN')")
    public User createUser(@Valid @RequestBody User user) {
        return userRepository.save(user);
    }
}
```

## Q2. (!) Какие стандартные аннотации есть в Java?

Большинство «стандартных» аннотаций живут в `java.lang` (применяются к коду) и `java.lang.annotation` (мета-аннотации, см. Q7). Самые ходовые на собеседовании -- три «компиляторные» (`@Override`, `@Deprecated`, `@SuppressWarnings`):

| Аннотация | Назначение | `RetentionPolicy` |
|-----------|-----------|-------------------|
| `@Override` | Переопределение метода суперкласса | `SOURCE` |
| `@Deprecated` | Пометка устаревшего элемента | `RUNTIME` |
| `@SuppressWarnings` | Подавление предупреждений компилятора | `SOURCE` |
| `@FunctionalInterface` | Функциональный интерфейс (`Java 8`) | `RUNTIME` |
| `@SafeVarargs` | Безопасные varargs с дженериками | `RUNTIME` |
| `@Repeatable` | Повторяемая аннотация (`Java 8`) | `RUNTIME` |
| `@Native` | Поле доступно из нативного кода (`Java 8`) | `SOURCE` |

Обратите внимание на колонку `RetentionPolicy`: `@Override` и `@SuppressWarnings` -- чисто компиляторные (`SOURCE`), их в байт-коде уже нет. А `@Deprecated` -- `RUNTIME`, потому что IDE и инструменты анализа должны видеть пометку об устаревании и в скомпилированных зависимостях.

Начиная с `Java 9` у `@Deprecated` появились атрибуты `since` (с какой версии устарело) и `forRemoval` (помечено ли к удалению -- усиливает предупреждение):

```java
@Deprecated(since = "11", forRemoval = true)
public void oldMethod() {
    // Будет удалён в будущей версии
}

@SuppressWarnings({"unchecked", "deprecation"})
List<String> list = (List<String>) getRawList();

@FunctionalInterface
public interface Calculator {
    int calculate(int a, int b);
    // default и static методы не нарушают контракт
    default int add(int a, int b) { return a + b; }
}
```

## Q3. (!) Как создать собственную аннотацию?

Аннотация объявляется ключевым словом `@interface`. Элементы аннотации выглядят как методы без параметров и могут иметь значения по умолчанию через `default`.

```java
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
@Documented
public @interface Auditable {
    String action();
    String description() default "";
    AuditLevel level() default AuditLevel.INFO;

    enum AuditLevel { DEBUG, INFO, WARN, ERROR }
}
```

Применение:

```java
@Auditable(action = "CREATE_USER", level = Auditable.AuditLevel.WARN)
public User createUser(User user) {
    return repository.save(user);
}
```

Ключевые правила:
- Элементы не могут принимать параметры
- Элементы не могут бросать исключения
- Имя `value()` позволяет опускать имя при использовании: `@MyAnnotation("text")`
- Если все элементы имеют `default`, аннотацию можно применять без скобок: `@MyAnnotation`

## Q4. (!) Какие типы допустимы для элементов аннотации?

> [!quiz-input]
>
> ~~~java
> /* javac 21. Проверяем каждый из следующих элементов отдельно
>    в одном и том же объявлении @interface Rule. */
> int count();
> Integer count();
> String[] items();
> java.util.List<String> items();
> ~~~

Тип элемента аннотации строго ограничен набором **константных типов**. Причина -- значения элементов компилятор «зашивает» в байт-код как константы, поэтому произвольные объекты сюда не подходят. Допустимы только:

- Примитивные типы (`int`, `long`, `boolean` и т.д.)
- `String`
- `Class` (можно с wildcards: `Class<? extends Serializable>`)
- `Enum`
- Другая аннотация
- Одномерный массив любого из перечисленных выше типов

```java
enum Priority { LOW, MEDIUM, HIGH }

public @interface ComplexAnnotation {
    int count();                          // примитив
    String value();                       // String
    Class<? extends Runnable> runner();   // Class
    Priority priority();                  // enum
    Deprecated deprecation();             // аннотация
    String[] tags() default {};           // массив
}
```

**НЕ допустимы** (даже близкие к разрешённым): `Object`, `Map`, `List`, обёртки примитивов (`Integer`, `Boolean` -- нужны именно примитивы), произвольные пользовательские классы. Частая ловушка -- попытаться использовать `Integer` вместо `int`:

```java
public @interface InvalidAnnotation {
    Object value();     // ОШИБКА компиляции
    List<String> items(); // ОШИБКА компиляции
    Integer count();      // ОШИБКА компиляции
}
```

## Q5. Какие элементы программы могут быть аннотированы?

> [!quiz-input]
>
> ~~~java
> // Метка уже объявлена в другом файле и разрешена на ElementType.PACKAGE.
> // Нужно пометить пакет com.example.orders, сохранив класс Order без метки.
> // Сравните размещение метки перед package и перед class Order.
> ~~~

Аннотации применяются к классам, конструкторам, полям, методам, параметрам, локальным переменным, пакетам (через `package-info.java`) и другим аннотациям.

```java
// Файл com/example/orders/package-info.java.
@com.example.PackageMarker
package com.example.orders;
```

Если `PackageMarker` объявлена с `@Retention(RUNTIME)` и `@Target(PACKAGE)`, то `Order.class.getPackage().getAnnotation(PackageMarker.class)` читает её с пакета. Перенос метки на сам `Order` нарушит цель `PACKAGE`.

Начиная с [Java 8](java-8-interview.md), добавлены `TYPE_USE` и `TYPE_PARAMETER`:

```java
// TYPE_USE -- аннотация на использовании типа
@Target(ElementType.TYPE_USE)
@Retention(RetentionPolicy.RUNTIME)
public @interface NonNull {}

// Примеры TYPE_USE:
@NonNull String name;                                    // поле
List<@NonNull String> items;                             // параметр типа
String text = (@NonNull String) obj;                     // приведение
void process() throws @NonNull IOException {}            // исключение
new @NonNull ArrayList<>();                              // создание объекта

// TYPE_PARAMETER -- аннотация на объявлении параметра типа
@Target(ElementType.TYPE_PARAMETER)
public @interface Covariant {}

public class Box<@Covariant T> {}                        // параметр типа
```

## Q6. Что такое `value()` и `default` в аннотациях?

> [!quiz-input]
>
> ~~~java
> public @interface Tag {
>     String value();
>     int priority() default 0;
> }
>
> // Рассмотрите применения независимо.
> @Tag("important") class Important {}
> @Tag(priority = 5) class Urgent {}
> @Tag(value = "low", priority = 5) class Low {}
> ~~~

Это два разных механизма, оба про удобство записи. `value()` -- элемент с особым именем: если при использовании задаётся только он, имя можно опустить и писать `@Tag("important")` вместо `@Tag(value = "important")`. `default` задаёт значение по умолчанию, чтобы элемент можно было не указывать вовсе.

Элемент `value()` -- единственное имя, которое разрешено опускать:

```java
public @interface Tag {
    String value();
    int priority() default 0;
}

@Tag("important")               // value = "important", priority = 0
@Tag(value = "low", priority = 5) // явное указание обоих
```

`default` позволяет не указывать элемент при применении. Если все элементы имеют `default`, допустима маркерная форма записи без скобок. Тип при этом может иметь элементы. Маркерный тип, например `@Override`, элементов не объявляет:

```java
public @interface Cacheable {
    String cacheName() default "default";
    int ttlSeconds() default 300;
    boolean enabled() default true;
}

@Cacheable  // все по умолчанию
@Cacheable(cacheName = "users", ttlSeconds = 600)
```

Если уже скомпилированный клиент не записал значение элемента, при чтении используется default из загруженного определения аннотации. При замене совместимой версии определения клиент может получить другой default без перекомпиляции. [JLS 21, значения по умолчанию](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.6.2)

## Q7. (!) Что такое мета-аннотации?

**Мета-аннотация** -- это аннотация над аннотацией: она навешивается не на обычный код, а на объявление другой аннотации и настраивает её поведение (где можно применять, до какого этапа доживает, наследуется ли). Стандартный набор в `Java` -- пять штук:

| Мета-аннотация | Назначение |
|----------------|-----------|
| `@Retention` | Когда аннотация доступна (SOURCE / CLASS / RUNTIME) |
| `@Target` | К каким элементам применима |
| `@Documented` | Включать ли в Javadoc |
| `@Inherited` | Наследуется ли подклассами |
| `@Repeatable` | Можно ли применять несколько раз (`Java 8`) |

```java
// Определение аннотации с полным набором мета-аннотаций
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@Documented
@Inherited
public @interface Trackable {
    String value() default "";
}
```

Все аннотации, не имеющие `@Target` или с `@Target(ANNOTATION_TYPE)`, могут использоваться как мета-аннотации.

## Q8. (!) Что такое `RetentionPolicy` и как выбрать нужную?

`RetentionPolicy` (задаётся через `@Retention`) определяет, **до какого этапа доживает аннотация**: остаётся только в исходнике, попадает в `.class`, или ещё и видна в runtime через рефлексию. Это ключевой выбор: если поставить не ту политику, фреймворк просто не увидит вашу аннотацию.

```mermaid
flowchart LR
    S["Один исходник с @Marker"] --> C["Компиляция javac"]
    C --> A["Читатель class-файла"]
    C --> B["Class.getAnnotation(Marker.class)"]
```

```mermaid
graph LR
    subgraph "SOURCE"
        S1["Исходный код"] -->|"javac"| S2["Удалена"]
    end
    subgraph "CLASS"
        C1["Исходный код"] -->|"javac"| C2[".class файл"]
        C2 --> C3["Недоступна стандартной рефлексии"]
    end
    subgraph "RUNTIME"
        R1["Исходный код"] -->|"javac"| R2[".class файл"]
        R2 -->|"JVM загрузка"| R3["Доступна через Reflection"]
    end
```

| `RetentionPolicy` | Где доступна | Примеры использования |
|-------------------|-------------|----------------------|
| `SOURCE` | Только исходный код | `@Override`, `@SuppressWarnings`, аннотации `Lombok` |
| `CLASS` | Исходный код + `.class` файл | `MapStruct @Mapper`, анализ байт-кода |
| `RUNTIME` | Исходный код + `.class` + JVM | `Spring`, `JPA`, `Jackson`, `Bean Validation` |

**Как выбрать** (по принципу «минимально необходимая retention»):
- **`SOURCE`** -- аннотация нужна только компилятору или `Annotation Processor` для генерации кода и проверок; в байт-коде её быть не должно. Самый «лёгкий» вариант.
- **`CLASS`** (значение по умолчанию, если `@Retention` не указан) -- аннотация сохраняется в `.class` и доступна инструментам, читающим байт-код, но не стандартной runtime-рефлексии. Такую политику использует, например, `MapStruct @Mapper`.
- **`RUNTIME`** -- политика для чтения аннотации стандартной рефлексией. Сканер class-файлов может работать и с `CLASS` во время выполнения, если это поддерживает его API.

```java
// Выполните три независимые сборки, меняя только RetentionPolicy:
// SOURCE, CLASS и RUNTIME. В каждом прогоне Marker и Service собираются заново.
@Retention(RetentionPolicy.CLASS)
@Target(ElementType.TYPE)
@interface Marker {}

@Marker class Service {}

// Сравните присутствие Marker в Service.class и результат
// Service.class.getAnnotation(Marker.class).
```

```java
@Retention(RetentionPolicy.SOURCE)
public @interface Generated {
    // Удаляется после компиляции, не нагружает runtime
}

@Retention(RetentionPolicy.RUNTIME)
public @interface Transactional {
    // Spring читает через рефлексию при создании прокси
}
```

## Q9. Что такое `@Target` и `ElementType`?

`@Target` -- мета-аннотация, которая задаёт **белый список** мест, куда можно ставить вашу аннотацию. Применить её к чему-то вне этого списка -- ошибка компиляции (а не молчаливое игнорирование). Список мест задаётся константами enum `ElementType`:

| `ElementType` | Применяется к |
|---------------|---------------|
| `TYPE` | Класс, интерфейс, enum, record |
| `FIELD` | Поле (включая enum-константы) |
| `METHOD` | Метод |
| `PARAMETER` | Параметр метода |
| `CONSTRUCTOR` | Конструктор |
| `LOCAL_VARIABLE` | Локальная переменная |
| `ANNOTATION_TYPE` | Другая аннотация (мета-аннотация) |
| `PACKAGE` | Пакет (через `package-info.java`) |
| `TYPE_PARAMETER` | Параметр типа (`Java 8`) |
| `TYPE_USE` | Использование типа, а также объявления типов и параметров типов (`Java 8`) |
| `MODULE` | Модуль (`Java 9`) |
| `RECORD_COMPONENT` | Компонент record (`Java 16`) |

```java
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Inject {}

// @Target({}) -- аннотация ни к чему не применима,
// используется как тип-член в составных аннотациях
```

Без `@Target` JLS 8 разрешает аннотацию во всех контекстах объявлений, кроме объявления параметра типа. JLS 17 уже включает все контексты объявлений. Реализацию `javac` привели к этому правилу в JDK 21. Употребление типа по-прежнему требует подходящей цели.

```java
@interface Tag {}
class Box<@Tag T> {}
class Use {
    java.util.List<@Tag String> values;
}
```

Проверьте строки независимо. `javac` 20 отклоняет обе, а `javac` 21 принимает `Box` и отклоняет аргумент типа в `Use`. У основной метки `Inject` область применения задана явно. [JLS 8](https://docs.oracle.com/javase/specs/jls/se8/html/jls-9.html#jls-9.6.4.1), [JLS 17](https://docs.oracle.com/javase/specs/jls/se17/html/jls-9.html#jls-9.6.4.1), [примечания к JDK 21](https://www.oracle.com/java/technologies/javase/21-relnote-issues.html)

## Q10. Что такое `@Documented` и `@Inherited`?

Обе -- мета-аннотации без атрибутов (маркеры), но решают разные задачи.

`@Documented` указывает, что аннотацию надо показывать в `Javadoc` сгенерированной документации. Без неё аннотация в Javadoc не попадёт. Ставится на аннотации, которые являются частью публичного контракта API.

`@Inherited` делает так, что аннотация, поставленная на класс, **видна и на его подклассах** при чтении через рефлексию -- как будто подкласс тоже ею помечен:

```java
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Audited {}

@Audited
public class BaseService {}

public class UserService extends BaseService {
    // UserService.class.getAnnotation(Audited.class) != null
    // Аннотация унаследована от BaseService
}
```

При генерации Javadoc для публичного API с видимыми объявлениями проверьте представление помеченного члена. Если убрать только `@Documented` у метки, стандартный doclet перестанет показывать её применение. Результат отражения на потомке по-прежнему определяется `@Inherited` и `RUNTIME`.

## Q11. Как `@Inherited` работает с интерфейсами и методами?

`@Inherited` работает **только** для аннотаций на классе и только по цепочке `extends`. Это узкое и часто неожиданное правило -- именно на нём ловят кандидатов. Что НЕ покрывается:
- Аннотации на **интерфейсах** не наследуются реализующими классами.
- Аннотации на **методах** не наследуются переопределяющими методами.
- Аннотации на **полях** не наследуются.

```java
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface Tracked {}

@Tracked
public interface Processable {}

public class Processor implements Processable {}

public class Base {
    @Tracked
    public void execute() {}
}

public class Child extends Base {
    @Override
    public void execute() {}
}

class Example {
    static void inspect() throws NoSuchMethodException {
        var classAnnotation = Processor.class.getAnnotation(Tracked.class);
        var methodAnnotation = Child.class.getDeclaredMethod("execute").getAnnotation(Tracked.class);
    }
}
```

Оба вызова возвращают `null`. В первом случае `@Tracked` объявлена на интерфейсе `Processable`. Во втором рефлексия проверяет объявление `Child.execute()`, где аннотации нет.

`Spring` решает это через `AnnotatedElementUtils.findMergedAnnotation()`, который обходит иерархию типов вручную.

## Q12. Что такое `TYPE_USE` и `TYPE_PARAMETER` (`Java 8`)?

Это две новые цели `@Target` из `Java 8`, расширившие места, куда можно ставить аннотации, -- они открыли дорогу инструментам проверки типов вроде `Checker Framework` и `NullAway`.

`TYPE_USE` разрешает ставить аннотацию на **любое упоминание типа**, а не только на объявление переменной: на аргумент дженерика, элемент массива, тип в `cast` и в `throws`:

```java
@Target(ElementType.TYPE_USE)
@Retention(RetentionPolicy.RUNTIME)
public @interface NonNull {}

class Box<@NonNull T> {}                      // объявление параметра типа

// Аннотация на типе в разных контекстах:
@NonNull String name;                         // тип поля
List<@NonNull String> items;                  // аргумент типа
Map<@NonNull String, @NonNull Integer> map;   // ключ и значение
@NonNull String @NonNull [] array;            // тип массива и элемента
```

`TYPE_PARAMETER` аннотирует **объявление** параметра типа, подробнее в [вопросах по дженерикам](java-generics-interview.md):

```java
@Target(ElementType.TYPE_PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface Immutable {}

public class Container<@Immutable T> {
    // Инструменты статического анализа могут проверить,
    // что T используется только для immutable-типов
}
```

Цель `TYPE_USE` также допускает объявления типов и параметров типов. Если у метки заменить `TYPE_USE` на `TYPE_PARAMETER`, строка `class Box<@NonNull T>` по-прежнему допустима, а `List<@NonNull String>` отклоняется. Само имя `NonNull` остаётся метаданными. Семантику задаёт подключённый анализатор. [JLS 21, цели аннотаций](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.6.4.1)

## Q13. (!) Что такое повторяемые аннотации (`@Repeatable`)?

**Повторяемая аннотация** (`Java 8+`) -- это аннотация, которую разрешено применить к одному элементу несколько раз (`@Schedule(...)` дважды подряд). До `Java 8` это было запрещено. Под капотом ничего магического: компилятор просто **сворачивает** несколько одинаковых аннотаций в один массив внутри аннотации-контейнера. Поэтому нужны два объявления -- сама повторяемая аннотация (помечается `@Repeatable`) и контейнер, хранящий их массив:

```java
@Repeatable(Schedules.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Schedule {
    String cron();
    String zone() default "UTC";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Schedules {
    Schedule[] value(); // обязательно value() типа массива
}
```

Применение и чтение:

```java
@Schedule(cron = "0 0 8 * * MON-FRI")
@Schedule(cron = "0 0 12 * * SAT", zone = "Europe/Moscow")
public void sendReport() {}

// Чтение через Reflection:
Method method = MyClass.class.getMethod("sendReport");

// Вариант 1: getAnnotationsByType (рекомендуется)
Schedule[] schedules = method.getAnnotationsByType(Schedule.class);

// Вариант 2: через контейнер
Schedules container = method.getAnnotation(Schedules.class);
Schedule[] all = container.value();
```

У контейнера должна быть как минимум та же длительность хранения, что у повторяемой метки. Если в примере оставить у `Schedule` политику `RUNTIME` и заменить её на `CLASS` только у `Schedules`, компилятор отклонит объявление. [JLS 21, повторяемые аннотации](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.6.3)

## Q14. Что такое составные (composed) аннотации?

> [!quiz-input]
>
> ~~~java
> // Spring Framework 6.2.19, метка RestController из Spring Web.
> @RestController
> class OrdersController {}
>
> var javaLookup = OrdersController.class.getAnnotation(Controller.class);
> var springLookup = AnnotatedElementUtils.findMergedAnnotation(
>     OrdersController.class, Controller.class);
> ~~~

**Составная (composed) аннотация** -- это своя аннотация, на которую навешаны другие аннотации; она объединяет их смысл под одним именем, чтобы не повторять набор каждый раз. Аналог наследования, которого у аннотаций нет (см. Q15). `Spring` построен на этом паттерне:

```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Controller
@ResponseBody
public @interface RestController {}

// Собственная составная аннотация:
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Service
@Transactional(readOnly = true)
public @interface ReadOnlyService {}

@ReadOnlyService
public class ReportService {
    public List<Report> findAll() { ... }
}
```

`Spring` использует `AnnotatedElementUtils` для поиска аннотаций с учётом мета-аннотаций. При `Component Scan` составная аннотация с `@Component` (или его подтипом) регистрирует бин.

В показанном сценарии Java lookup возвращает `null`, а Spring находит `@Controller` как мета-аннотацию. Объявление `RestController` выше схематично. В Spring у него также есть `value()` с `@AliasFor`. При активной инфраструктуре MVC метка `@ResponseBody` влияет на обработку результата контроллера. [Spring 6.2.19, RestController](https://docs.spring.io/spring-framework/docs/6.2.19/javadoc-api/org/springframework/web/bind/annotation/RestController.html)

## Q15. Можно ли наследовать аннотации через `extends`?

Нет, наследование аннотаций невозможно. Каждая аннотация уже неявно расширяет `java.lang.annotation.Annotation`, и явное `extends` в объявлении -- ошибка компиляции. То есть нельзя сказать «моя аннотация наследует все элементы другой».

Вместо наследования используют один из обходных приёмов:
1. **Композиция** -- одна аннотация включает другую как элемент
2. **Мета-аннотации** -- общая мета-аннотация объединяет семейство
3. **Составные аннотации** (Spring-стиль) -- мета-аннотирование с обходом через `AnnotatedElementUtils`

```java
// Композиция аннотаций:
public @interface Validation {
    String message() default "";
}

public @interface FieldCheck {
    Validation validation() default @Validation;  // включение
    int maxLength() default 255;
}

@FieldCheck(validation = @Validation(message = "Invalid"), maxLength = 100)
private String name;
```

## Q16. (!) Как получить аннотации через `Reflection`?

Через `Reflection API` -- вызовом методов вроде `getAnnotation()` / `isAnnotationPresent()` на `Class`, `Method` или `Field`. Эти типы реализуют `AnnotatedElement`. Аннотация должна иметь `@Retention(RetentionPolicy.RUNTIME)`: `SOURCE` не попадает в `.class`, а `CLASS` может в нём храниться, но через обычную рефлексию не читается. Основные методы:

```java
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
public @interface Info {
    String value();
}

@Info("user entity")
public class User {
    @Info("user name")
    private String name;

    @Info("display")
    public String toString() { return name; }
}

// Чтение аннотации класса:
Info classInfo = User.class.getAnnotation(Info.class);
System.out.println(classInfo.value()); // "user entity"

// Чтение аннотации поля:
Field field = User.class.getDeclaredField("name");
Info fieldInfo = field.getAnnotation(Info.class);

// Чтение аннотации метода:
Method method = User.class.getMethod("toString");
boolean hasInfo = method.isAnnotationPresent(Info.class);

// Все аннотации элемента:
Annotation[] all = User.class.getAnnotations();          // включая @Inherited
Annotation[] declared = User.class.getDeclaredAnnotations(); // только свои
```

## Q17. В чём разница между `getAnnotation()` и `getDeclaredAnnotation()`?

Методы с `Declared` смотрят **только на собственные аннотации элемента**. Для классов методы без `Declared` могут найти аннотацию суперкласса, если её тип помечен `@Inherited`. Аннотации методов и полей так не наследуются. Сводно:

| Метод | Учитывает `@Inherited` | Повторяемые |
|-------|----------------------|-------------|
| `getAnnotation(Class)` | Да | Не раскрывает контейнер |
| `getDeclaredAnnotation(Class)` | Нет | Не раскрывает контейнер |
| `getAnnotations()` | Да | Все (включая контейнеры) |
| `getDeclaredAnnotations()` | Нет | Все (только собственные) |
| `getAnnotationsByType(Class)` | Да, если нет локальных совпадений | Да, раскрывает контейнер |
| `getDeclaredAnnotationsByType(Class)` | Нет | Да |

```java
@Inherited
@Retention(RetentionPolicy.RUNTIME)
public @interface Label { String value(); }

@Label("base")
public class Base {}
public class Child extends Base {}

Child.class.getAnnotation(Label.class);
Child.class.getDeclaredAnnotation(Label.class);
```

`getAnnotation(Label.class)` возвращает `@Label("base")` из `Base`. `getDeclaredAnnotation(Label.class)` возвращает `null`, поскольку на `Child` нет собственного объявления `@Label`.

Одиночный запрос `getAnnotation(Role.class)` может вернуть только `Role` или `null`. Контейнер запрашивают отдельно по `Roles.class`. Если у обеих меток есть `@Inherited` и `RUNTIME`, при одной `@Role("base")` на родителе и двух локальных ролях на потомке одиночный поиск на потомке вернёт `base`, `getDeclaredAnnotation(Role.class)` вернёт `null`, а `getAnnotationsByType(Role.class)` найдёт две локальные роли. [AnnotatedElement](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/reflect/AnnotatedElement.html)

## Q18. Как сканировать аннотации по пакету в runtime?

Готового API в JDK для этого **нет**: рефлексия умеет читать аннотации только у уже загруженного класса, а перебрать «все классы пакета» стандартными средствами нельзя -- classloader не обязан знать полный список своих классов. Поэтому используют сторонние сканеры, которые сами обходят classpath (jar-файлы и каталоги) и читают байт-код:

**`Spring` -- `ClassPathScanningCandidateComponentProvider`:**

```java
// Spring Framework 6.2.19. Пакет com.example.jobs доступен через loader.
// У @Job и @ScheduledJob задана @Retention(RetentionPolicy.RUNTIME).
// DirectJob имеет прямую @Job, ComposedJob имеет @ScheduledJob.
// @ScheduledJob помечена @Job. Оба класса конкретные и независимые.
// Интерфейс JobContract тоже помечен @Job. У @Job нет @Inherited.
var scanner = new ClassPathScanningCandidateComponentProvider(false);
scanner.setResourceLoader(new PathMatchingResourcePatternResolver(loader));
scanner.addIncludeFilter(new AnnotationTypeFilter(Job.class, true, false));

for (BeanDefinition bd : scanner.findCandidateComponents("com.example.jobs")) {
    Class<?> type = Class.forName(bd.getBeanClassName(), false, loader);
    Job marker = type.getAnnotation(Job.class);
    // Запишите имя кандидата и marker. Затем повторите с false вместо true.
}
```

В первом прогоне фильтр учитывает мета-аннотации. Он находит `DirectJob` и `ComposedJob`. Одиночный Java lookup даёт метку только на `DirectJob`. Для чтения составной метки подходит `AnnotatedElementUtils.findMergedAnnotation(type, Job.class)`. Если бизнес-правило требует только прямую метку, передайте `false` во второй аргумент фильтра и читайте `getDeclaredAnnotation(Job.class)`. Провайдер отбирает компоненты. В этом примере интерфейс не попадает в результат. Параметр `false` в `Class.forName` убирает инициализацию при этой загрузке, а общий загрузчик связывает отбор с чтением. [Spring 6.2.19, AnnotationTypeFilter](https://docs.spring.io/spring-framework/docs/6.2.19/javadoc-api/org/springframework/core/type/filter/AnnotationTypeFilter.html), [кандидаты компонентов](https://docs.spring.io/spring-framework/docs/6.2.19/javadoc-api/org/springframework/context/annotation/ClassPathScanningCandidateComponentProvider.html)

**Проверка с одной сменой условия.** Замените retention только у `@ScheduledJob` на `CLASS` и пересоберите классы. Перед запуском предскажите набор кандидатов при обоих значениях второго аргумента фильтра. В обоих прогонах останется только `DirectJob`, и Java lookup по-прежнему вернёт его прямую метку `@Job`. Составная метка остаётся в class-файле, но Spring 6.2.19 при таком сканировании пропускает аннотации, которые не видны в runtime. [Spring 6.2.19, MergedAnnotationReadingVisitor](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-core/src/main/java/org/springframework/core/type/classreading/MergedAnnotationReadingVisitor.java)

**`Reflections` (библиотека):**

```java
Reflections reflections = new Reflections("com.example");
Set<Class<?>> annotated = reflections.getTypesAnnotatedWith(MyAnnotation.class);
```

**`ClassGraph` (более современная альтернатива):**

```java
try (ScanResult result = new ClassGraph()
        .acceptPackages("com.example")
        .enableAnnotationInfo()
        .scan()) {
    ClassInfoList classes = result.getClassesWithAnnotation(MyAnnotation.class);
}
```

## Q19. Как получить аннотации параметров метода?

Двумя способами. Современный (с [Java 8](java-8-interview.md)) -- через объекты `Parameter`: `method.getParameters()` и затем `param.getAnnotation(...)`. Старый -- через двумерный массив `method.getParameterAnnotations()`, где внешний индекс соответствует номеру параметра.

Отдельный нюанс: **имена** параметров (`param.getName()`) доступны только если класс скомпилирован с флагом `-parameters` -- иначе вернутся синтетические `arg0`, `arg1`. Флаг `-parameters` не меняет доступность runtime-аннотаций объявлений параметров через `Parameter`. Для аннотации употребления типа смотрите `getAnnotatedType()`.

```java
public void process(@NotNull @Valid User user,
                    @RequestParam("q") String query) {}

Method method = getClass().getMethod("process", User.class, String.class);
Parameter[] params = method.getParameters();

for (Parameter param : params) {
    System.out.println(param.getName()); // "user", "query" (с -parameters)
    Annotation[] annotations = param.getAnnotations();
    NotNull nn = param.getAnnotation(NotNull.class);
}

// Альтернативный способ (до Java 8):
Annotation[][] paramAnnotations = method.getParameterAnnotations();
// paramAnnotations[0] -- аннотации первого параметра
// paramAnnotations[1] -- аннотации второго параметра
```

## Q20. Как работает `AnnotatedElement` API?

`AnnotatedElement` -- общий интерфейс «над всем, что можно аннотировать»: его реализуют `Class`, `Method`, `Field`, `Constructor`, `Parameter`, `Package`. Благодаря этому методы чтения аннотаций (`getAnnotation`, `isAnnotationPresent`, `getAnnotationsByType`) у всех этих типов одинаковые, и можно написать один обработчик, принимающий `AnnotatedElement`, не зная конкретно, класс это или метод.

```mermaid
graph TD
    AE["AnnotatedElement<br/>(interface)"] --> CL["Class"]
    AE --> ME["Method"]
    AE --> FI["Field"]
    AE --> CO["Constructor"]
    AE --> PA["Parameter"]
    AE --> PK["Package"]
    AE --> AM["AccessibleObject"]
```

Ключевые методы:

```java
import java.lang.annotation.*;
import java.lang.reflect.AnnotatedElement;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Roles.class)
@interface Role { String value(); }

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Roles { Role[] value(); }

@Role("read") class Single {}
@Role("read") @Role("write") class Repeated {}

class RoleLookup {
    static void inspect(AnnotatedElement element) {
        boolean present = element.isAnnotationPresent(Role.class);
        Role single = element.getAnnotation(Role.class);
        Role[] roles = element.getAnnotationsByType(Role.class);
        System.out.printf("%s: %s, %s, %s%n", element,
            present, single == null ? null : single.value(),
            java.util.Arrays.stream(roles).map(Role::value).toList());
    }

    public static void main(String[] args) {
        inspect(Single.class);
        inspect(Repeated.class);
    }
}
```

У `Single` получаем `true`, `read` и `[read]`. У `Repeated` получаем `false`, `null` и `[read, write]`. Обе метки в строке для `Repeated` упакованы в `Roles`. Предикат `isAnnotationPresent(Role.class)` отвечает на тот же вопрос о присутствии, что одиночный lookup. Если им оградить вызов `getAnnotationsByType`, две локальные роли потеряются. Поэтому чтение массива вызывают самостоятельно. Этот приём работает с любым подходящим `AnnotatedElement`, а сам тип метки определяет допустимые места. Сравнение с явным контейнером в Q42. [AnnotatedElement](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/reflect/AnnotatedElement.html)

## Q21. (!) Что такое `Annotation Processor` и как он работает?

`Annotation Processor` -- ваш код, который `javac` вызывает **прямо во время компиляции**. Компилятор находит аннотации в исходниках и передаёт их зарегистрированным процессорам, объявившим, что поддерживают эти аннотации. Процессор может **сгенерировать новый код**, **создать файлы** (ресурсы, метаданные) и **сообщить об ошибке компиляции**. В отличие от runtime-рефлексии (Q16), вся работа происходит до запуска программы -- поэтому нет накладных расходов в runtime, а ошибки ловятся на этапе сборки.

```mermaid
flowchart LR
    A["Order.java"] --> B["javac 21: полная компиляция"]
    P["Явно подключённый процессор"] --> B
    B --> T["Первый вызов записывает OrderAdapter.java через Filer"]
    T --> W["Writer закрыт"]
```

```mermaid
graph LR
    A["Исходный код<br/>с аннотациями"] --> B["javac"]
    B --> C{"Annotation<br/>Processors"}
    C -->|"Раунд 1"| D["Генерация<br/>новых файлов"]
    D -->|"Новые файлы<br/>тоже компилируются"| C
    C -->|"Раунд N<br/>(нет новых файлов)"| E["Финальный<br/>раунд"]
    E --> F[".class файлы"]
```

Ключевые компоненты API (пакет `javax.annotation.processing`):

| Компонент | Назначение |
|-----------|-----------|
| `AbstractProcessor` | Базовый класс для процессоров |
| `RoundEnvironment` | Доступ к элементам текущего раунда |
| `ProcessingEnvironment` | Утилиты: `Filer`, `Messager`, `Elements`, `Types` |
| `Filer` | Создание новых файлов (исходный код, ресурсы) |
| `Messager` | Сообщения компиляции (ошибки, предупреждения) |

## Q22. (!) Как написать собственный `Annotation Processor`?

Процессор -- это класс, наследующий `AbstractProcessor` и переопределяющий метод `process()`; в нём через `RoundEnvironment` вы получаете аннотированные элементы, а через `Filer` пишете сгенерированные файлы. Ниже каркас процессора для `@GenerateBuilder`. Метод `generateBuilderCode` относится к отдельной задаче генерации исходника и в каркасе опущен.

Шаг 1 -- объявить аннотацию. Ей достаточно `SOURCE` retention: после генерации кода она не нужна:

```java
@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface GenerateBuilder {}
```

Шаг 2 -- реализовать процессор:

```java
@SupportedAnnotationTypes("com.example.GenerateBuilder")
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class BuilderProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations,
                           RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(GenerateBuilder.class)) {
            if (element.getKind() != ElementKind.CLASS) {
                processingEnv.getMessager().printMessage(
                    Diagnostic.Kind.ERROR,
                    "@GenerateBuilder applicable only to classes",
                    element
                );
                continue;
            }

            TypeElement typeElement = (TypeElement) element;
            String className = typeElement.getSimpleName() + "Builder";
            String packageName = processingEnv.getElementUtils()
                .getPackageOf(typeElement).getQualifiedName().toString();

            String qualifiedName = packageName.isEmpty()
                ? className : packageName + "." + className;
            try {
                JavaFileObject file = processingEnv.getFiler()
                    .createSourceFile(qualifiedName, typeElement);
                try (Writer writer = file.openWriter()) {
                    writer.write(generateBuilderCode(typeElement, className, packageName));
                }
            } catch (FilerException e) {
                processingEnv.getMessager().printMessage(
                    Diagnostic.Kind.ERROR, "Коллизия имени: " + qualifiedName, element);
            } catch (IOException e) {
                processingEnv.getMessager().printMessage(
                    Diagnostic.Kind.ERROR, e.getMessage(), element);
            }
        }
        return true; // Процессор забирает переданные типы меток в этом раунде
    }
}
```

Для входа `demo.User` ожидается файл `demo/UserBuilder.java` с объявлением `package demo;`. Для неназванного пакета строку `package` опускают. В сборке с процессором проверьте, что сгенерированное имя разрешается и что два источника с одним выходным именем дают диагностику. [JDK 21, Filer](https://docs.oracle.com/en/java/javase/21/docs/api/java.compiler/javax/annotation/processing/Filer.html)

## Q23. Что такое раунды обработки (`processing rounds`)?

**Раунд** -- один проход обработки аннотаций. Раунды нужны потому, что процессор может сгенерировать новые исходники, а в них тоже могут быть аннотации, которые надо обработать. Поэтому компилятор повторяет проходы, пока не перестанут появляться новые файлы. Каждый раунд:
1. Компилятор находит аннотации в исходных файлах
2. Вызывает подходящие процессоры
3. Если процессоры сгенерировали **новые** файлы -- начинается новый раунд
4. Финальный раунд наступает, когда новых файлов не создано

```java
@Override
public boolean process(Set<? extends TypeElement> annotations,
                       RoundEnvironment roundEnv) {
    if (roundEnv.processingOver()) {
        // Финальный раунд -- очистка, финализация
        return false;
    }

    if (roundEnv.errorRaised()) {
        // В предыдущем раунде были ошибки
        return false;
    }

    // Обработка элементов текущего раунда
    Set<? extends Element> elements =
        roundEnv.getElementsAnnotatedWith(MyAnnotation.class);

    // Генерация файлов (запустит новый раунд)
    for (Element element : elements) {
        generateCode(element);
    }

    return true;
}
```

## Q24. Как зарегистрировать `Annotation Processor`?

> [!quiz-input]
>
> ~~~text
> JDK 23. Обрабатываем Order.java через javac.
> JAR содержит demo.OrderProcessor и SPI-запись
> META-INF/services/javax.annotation.processing.Processor.
> Сравните JAR только в обычном classpath и тот же JAR на processor path.
> ~~~

Процессор можно указать явно через `-processor` или зарегистрировать через SPI. Файл сервисов можно создать вручную либо сгенерировать с помощью `@AutoService`. Начиная с JDK 23 одного присутствия процессора в classpath недостаточно: обработку аннотаций нужно явно включить в настройках компиляции.

**Способ 1 -- файл `META-INF/services` (стандартный SPI, вручную):**

Создать файл `META-INF/services/javax.annotation.processing.Processor` с полным именем класса процессора:

```
com.example.processor.BuilderProcessor
com.example.processor.ValidatorProcessor
```

**Способ 2 -- `@AutoService` от Google (рекомендуется):**

```java
@AutoService(Processor.class)
@SupportedAnnotationTypes("com.example.GenerateBuilder")
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class BuilderProcessor extends AbstractProcessor {
    // ...
}
```

`@AutoService` сам генерирует файл `META-INF/services` через собственный `Annotation Processor`.

**В Gradle:**

```groovy
dependencies {
    annotationProcessor 'com.example:my-processor:1.0'
    // или для Kotlin:
    kapt 'com.example:my-processor:1.0'
}
```

## Q25. Какие ограничения есть у `Annotation Processing API`?

> [!quiz-input]
>
> ~~~text
> В полном запуске javac есть входной файл demo/User.java.
> Процессор хочет сообщить о неверной метке, создать demo.UserAdapter
> через Filer и добавить метод в существующее объявление User.
> Отдельный прогон дважды запрашивает один и тот же выход UserAdapter.
> ~~~

Главное ограничение: API **только добавляет, но не правит**. Процессор может создавать новые файлы, но не имеет права трогать уже написанные исходники -- именно поэтому, например, Lombok вынужден идти в обход (см. ниже). Полный список:

1. **Нельзя перезаписать входные исходники через Filer.** При первом создании выходного файла в этом запуске Filer может заменить старый выход от предыдущей сборки. Повторное создание того же пути в одном запуске и попытка создать файл входного типа приводят к `FilerException`.
2. **Нельзя удалять файлы** -- только создавать
3. `Lombok` обходит это ограничение, напрямую манипулируя AST через internal API (`com.sun.tools.javac`), что делает его "хаком"
4. Код самого процессора компилируется отдельно и не может прямо ссылаться на классы, которые появятся лишь в сборке потребителя
5. Порядок вызова процессоров не гарантирован

```java
// Процессор может:
processingEnv.getFiler().createSourceFile("com.example.Generated");   // OK
processingEnv.getFiler().createResource(                              // OK
    StandardLocation.CLASS_OUTPUT, "", "META-INF/config.properties");
processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, "!");  // OK

// Процессор НЕ может:
// - Изменить User.java (исходный файл)
// - Добавить метод в существующий класс
// - Удалить сгенерированный файл
```

Входные исходники и классы считаются созданными в нулевом раунде. Правило относится к контракту `Filer`. Появление старого файла в каталоге выходов само по себе не запрещает первую запись в новом запуске. [JDK 21, Filer](https://docs.oracle.com/en/java/javase/21/docs/api/java.compiler/javax/annotation/processing/Filer.html)

## Q26. Какие фреймворки используют `Annotation Processing`?

Очень многие -- везде, где код выгоднее сгенерировать при сборке, чем строить через рефлексию в runtime. Самые известные:

| Фреймворк | Аннотация | Что генерирует |
|-----------|-----------|----------------|
| `Lombok` | `@Getter`, `@Setter`, `@Builder` | Геттеры, сеттеры, билдеры (через AST-хак) |
| `MapStruct` | `@Mapper` | Реализации мапперов |
| `Dagger 2` | `@Inject`, `@Component` | DI-контейнер |
| `AutoValue` (Google) | `@AutoValue` | Immutable value-классы |
| `Immutables` | `@Value.Immutable` | Immutable-объекты с билдерами |
| `QueryDSL` | JPA-аннотации | Q-классы для типобезопасных запросов |
| `Micronaut` | `@Controller`, `@Inject` | DI и маршрутизация без рефлексии |
| `JPA Metamodel` | `@Entity` | Метамодель для `Criteria API` |

`Micronaut` использует обработку аннотаций при компиляции. `Quarkus` переносит значительную часть подготовки приложения на этап сборки через свой механизм build-time augmentation. Эти механизмы не следует отождествлять с одним и тем же Java Annotation Processing API.

## Q27. (!) Как аннотации используются в `Spring`?

Аннотации в `Spring` задают конфигурацию контейнера на классах и методах. При сканировании classpath Spring может читать метаданные `.class` без загрузки каждого класса. Для действий во время выполнения, например настройки бинов и прокси, используются аннотации с `RetentionPolicy.RUNTIME`; конкретную политику нужно проверять у типа аннотации.

```mermaid
graph TD
    A["Сканирование или явная конфигурация"] --> D["Определение бина"]
    D --> E["Выбрать конструктор и разрешить аргументы"]
    E --> F["Создать экземпляр"]
    F --> G["Настроить свойства и выполнить инициализацию"]
    G --> H{"Подходит активный advisor?"}
    H -->|Да| I["В этом сценарии создать прокси"]
    I --> J["Бин готов"]
    H -->|Нет| J
```

Основные категории аннотаций в `Spring`:

```java
// Стереотипы (регистрация бинов):
@Component, @Service, @Repository, @Controller, @RestController, @Configuration

// Инъекция зависимостей:
@Autowired, @Value, @Qualifier, @Primary, @Lazy

// Веб:
@RequestMapping, @GetMapping, @PostMapping, @PathVariable, @RequestParam

// AOP и декларативное поведение:
@Transactional, @Cacheable, @Async, @Scheduled, @EventListener

// Конфигурация:
@Bean, @Scope, @Profile, @Conditional, @EnableAutoConfiguration
```

В обычном сценарии создания бина единственный конструктор может получить зависимости без `@Autowired`. Пригодность для AOP определяется активной инфраструктурой и правилами advisor. Показанная схема относится к стандартному пути создания бина без ранней ссылки при циклической зависимости. [Spring 6.2, инъекция через конструктор](https://docs.spring.io/spring-framework/reference/6.2/core/beans/annotation-config/autowired.html)

## Q28. Как `Spring AOP` использует аннотации и прокси?

`Spring AOP` реализует декларативное поведение через **прокси**: при включённой инфраструктуре подходящий бин получает обёртку-прокси. Каждая функция требует своей настройки. Вызов метода идёт сначала в прокси -- тот выполняет «обвязку» (открыть транзакцию, проверить кэш и т.д.), а затем делегирует реальному методу. Сам ваш код об этом ничего не знает.

```java
// Spring 6.2, OrderService зарегистрирован как бин. Есть один
// PlatformTransactionManager. Фреймворк получает cfg при старте контекста.
@Configuration
@EnableTransactionManagement
class TxConfig {}

@Service
class OrderService {
    @Transactional
    public boolean save() {
        return TransactionSynchronizationManager.isActualTransactionActive();
    }

    public boolean saveInternally() {
        return this.save();
    }
}

// Два независимых вызова. У клиента исходно нет транзакции.
var direct = context.getBean(OrderService.class).save();
var internal = context.getBean(OrderService.class).saveInternally();
```

Важные нюансы:
- `Spring` использует **JDK Dynamic Proxy** (для интерфейсов) или **CGLIB** (для классов)
- **Self-invocation** через `this` обходит транзакционный перехватчик данного вызова. В примере первый вызов даёт `true`, второй даёт `false`. Если внешняя транзакция уже активна, внутренний код может выполнять работу в ней, при этом собственные правила аннотированного метода всё ещё не применяются
- Аннотации должны иметь `RUNTIME` retention
- `@Transactional` на `private` методе игнорируется (CGLIB не может перехватить)

В режиме proxy внешний вход в метод с `REQUIRED` создаёт транзакцию при её отсутствии или присоединяется к существующей. Стандартное правило откатывает транзакцию при `RuntimeException` и `Error`. Checked exception по умолчанию не требует отката, если его тип не задан в `rollbackFor` и транзакция не помечена для отката другим участником. [Spring 6.2, декларативные транзакции](https://docs.spring.io/spring-framework/reference/6.2/data-access/transaction/declarative/annotations.html)

## Q29. (!) Как создать собственную аннотацию для `Spring AOP`?

> [!quiz-input]
>
> ~~~text
> Spring 6.2, включён @EnableAspectJAutoProxy, присутствует AspectJ Weaver.
> ReportService и LogExecutionTimeAspect зарегистрированы как бины.
> У public generate() есть @LogExecutionTime с RUNTIME и целью METHOD.
> Аспект объявляет @Around("@annotation(logExecutionTime)").
> Сравните вызов generate() из клиента через инъецированный ReportService
> и this.generate() внутри другого метода того же бина.
> ~~~

Паттерн всегда один: своя `RUNTIME`-аннотация-маркер плюс аспект, который её «ловит» через pointcut `@annotation(...)`. Разберём на примере аннотации для логирования времени выполнения метода:

```java
// Шаг 1: Объявить аннотацию
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface LogExecutionTime {
    String label() default "";
}

// Шаг 2: Реализовать аспект
@Aspect
@Component
public class LogExecutionTimeAspect {

    private static final Logger log = LoggerFactory.getLogger(LogExecutionTimeAspect.class);

    @Around("@annotation(logExecutionTime)")
    public Object logTime(ProceedingJoinPoint joinPoint,
                          LogExecutionTime logExecutionTime) throws Throwable {
        String label = logExecutionTime.label().isEmpty()
            ? joinPoint.getSignature().getName()
            : logExecutionTime.label();

        long start = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsed = System.nanoTime() - start;
            log.info("{} executed in {} ns", label, elapsed);
        }
    }
}

// Шаг 3: Использовать
@Service
public class ReportService {
    @LogExecutionTime(label = "generate-report")
    public Report generate(ReportRequest request) {
        // бизнес-логика
    }
}
```

Внешний вызов в показанном контексте проходит через advice. Самовызов остаётся внутри целевого объекта. Для измерения интервала используется разность значений `nanoTime()`: ручная коррекция часов не превратит измеренную длительность в скачок настенного времени. [Spring 6.2, поддержка @AspectJ](https://docs.spring.io/spring-framework/reference/6.2/core/aop/ataspectj/ataspectj-support.html), [JDK 21, System.nanoTime](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/System.html#nanoTime())

## Q30. (!) Как аннотации используются в `Bean Validation`?

`Bean Validation` (JSR 380, эталонная реализация -- `Hibernate Validator`) позволяет описывать правила проверки прямо на полях класса аннотациями, а сам процесс валидации выносит в отдельный движок `Validator`. Вместо ручных `if (name == null) throw ...` вы пишете `@NotNull`, и нарушения собираются в список `ConstraintViolation`. Все аннотации валидации имеют `RUNTIME` retention -- иначе движок их не прочитал бы.

Стандартные аннотации:

| Аннотация | Проверяет |
|-----------|----------|
| `@NotNull` | Не null |
| `@NotEmpty` | Не null и не пустой |
| `@NotBlank` | Не null, не пустой, не пробелы |
| `@Size(min, max)` | Размер коллекции/строки |
| `@Min`, `@Max` | Числовые границы |
| `@Email` | Формат email |
| `@Pattern(regexp)` | Соответствие регулярному выражению |
| `@Past`, `@Future` | Дата в прошлом / будущем |
| `@Valid` | Каскадная валидация вложенных объектов |

```java
public class CreateUserRequest {
    @NotBlank(message = "Имя обязательно")
    @Size(min = 2, max = 50, message = "Имя от 2 до 50 символов")
    private String name;

    @Email(message = "Некорректный email")
    private String email;

    @Min(value = 18, message = "Минимальный возраст 18")
    private int age;

    @Valid  // каскадная валидация
    @NotNull
    private Address address;
}
```

Для отдельной пробы вызовите `validator.validate(request)` с активным провайдером Jakarta Validation и полем `customer`, помеченным только `@Valid`. При `null` нарушения по этому полю нет. Если добавить `@NotNull` и оставить `null`, путь нарушения будет `customer`. Если передать объект с `@Email` на поле `email` и значением `"not-an-email"`, путь каскадного нарушения будет `customer.email`. [Jakarta Validation 3.1](https://jakarta.ee/specifications/bean-validation/3.1/jakarta-validation-spec-3.1.html)

## Q31. Как создать кастомный валидатор с `@Constraint`?

Нужны две вещи -- аннотация-«ярлык» и класс с самой логикой проверки, связанные через `@Constraint`:
1. Объявить аннотацию, помеченную `@Constraint(validatedBy = ВашВалидатор.class)`. Она обязана иметь элементы `message()`, `groups()`, `payload()` -- этого требует контракт Bean Validation.
2. Реализовать `ConstraintValidator<A, T>`, где `A` -- ваша аннотация, `T` -- тип проверяемого значения; вся проверка живёт в методе `isValid()`.

```java
// Аннотация:
@Constraint(validatedBy = PhoneNumberValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ValidPhone {
    String message() default "Некорректный номер телефона";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String region() default "RU";
}

// Валидатор:
public class PhoneNumberValidator implements ConstraintValidator<ValidPhone, String> {

    private String region;

    @Override
    public void initialize(ValidPhone annotation) {
        this.region = annotation.region();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true; // null проверяется через @NotNull
        return switch (region) {
            case "RU" -> value.matches("\\+7\\d{10}");
            case "US" -> value.matches("\\+1\\d{10}");
            default -> false;
        };
    }
}

// Использование:
public class ContactForm {
    @ValidPhone(region = "RU")
    private String phone;
}
```

Обязательные элементы аннотации для `Bean Validation`: `message()`, `groups()`, `payload()`.

Для `"+79991234567"` правило примера принимает `RU` и отклоняет `US`. Регион задаёт конкретное правило валидатора, `groups()` выбирает набор ограничений при вызове проверки, а `@NotNull` отвечает за обязательность. Регулярное выражение проверяет только форму строки.

## Q32. Как аннотации используются в `Jackson`?

> [!quiz-input]
>
> ~~~text
> Jackson 2.20.0. ObjectMapper зарегистрировал JavaTimeModule.
> UserDto принимает user_id и name через @JsonCreator. Закрытое
> поле объявлено как private String middleName; и привязано
> к middle_name через @JsonProperty. Для него задано NON_NULL.
> У поля нет инициализатора. Конструктор присваивает только id и name.
> birthDate имеет формат yyyy-MM-dd, internalCode помечено @JsonIgnore.
> Сравните сериализацию после чтения двух входов с одинаковыми полями
> { "user_id": 7, "name": "Ada", "birth_date": "1990-02-03" }.
> У второго входа дополнительно есть "middle_name": "M".
> ~~~

Аннотации `Jackson` -- это способ настроить маппинг между Java-объектом и JSON, не выходя в код сериализатора: переименовать поле, скрыть его, задать формат даты, указать конструктор для десериализации. Без них `Jackson` маппит «как есть» (по именам полей/геттеров), аннотации лишь корректируют это поведение:

```java
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class UserDto {

    @JsonProperty("user_id")
    private Long id;

    @JsonProperty("middle_name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String middleName;

    @JsonProperty
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    @JsonProperty
    private String name;

    @JsonIgnore
    private String internalCode;

    @JsonCreator
    public UserDto(@JsonProperty("user_id") Long id,
                   @JsonProperty("name") String name) {
        this.id = id;
        this.name = name;
    }
}
```

Ключевые аннотации `Jackson`:

| Аннотация | Назначение |
|-----------|-----------|
| `@JsonProperty` | Имя поля в JSON |
| `@JsonIgnore` | Исключить поле |
| `@JsonIgnoreProperties` | Игнорировать неизвестные поля |
| `@JsonFormat` | Формат даты/числа |
| `@JsonCreator` | Конструктор для десериализации |
| `@JsonInclude` | Условие включения поля |
| `@JsonNaming` | Стратегия именования |
| `@JsonSerialize` / `@JsonDeserialize` | Кастомные сериализаторы |

В Jackson 2.20.0 подключите `new ObjectMapper().registerModule(new JavaTimeModule())`. В первом случае дерево сериализации имеет свойства `user_id=7`, `name="Ada"` и `birth_date="1990-02-03"`. Во втором появляется `middle_name="M"`. Порядок свойств здесь не проверяется. `@JsonInclude` задаёт включение свойства, которое доступно мапперу. Явный `@JsonProperty` на закрытом поле позволяет обнаружить его для чтения и записи. [Jackson 2.20.0, JavaTimeModule](https://github.com/FasterXML/jackson-modules-java8/tree/jackson-modules-java8-2.20.0/datetime)

**Проверка с одной сменой условия.** Замените объявление поля на `private String middleName = "fallback";`, сохранив аннотации, конструктор и оба входа. Без `middle_name` во входе Jackson оставит значение инициализатора, поэтому на выходе появится `"middle_name":"fallback"`. Во втором прогоне Jackson присвоит полю `middleName` значение `"M"`, и на выходе будет `"middle_name":"M"`. Сравните деревья JSON. Условие `NON_NULL` применяется при записи к текущему значению свойства объекта. [Jackson Annotations 2.20, JsonInclude](https://github.com/FasterXML/jackson-annotations/blob/jackson-annotations-2.20/src/main/java/com/fasterxml/jackson/annotation/JsonInclude.java)

## Q33. Как аннотации используются в `JPA`/`Hibernate`?

Аннотации `JPA` -- это объектно-реляционный маппинг, заданный декларативно: вы помечаете класс `@Entity`, поля -- `@Column`/`@Id`/`@ManyToOne`, и провайдер `JPA` понимает, как сохранять объект в таблицу и читать обратно. `Hibernate` -- самая распространённая реализация `JPA` -- поддерживает стандартные аннотации и добавляет свои (`@CreationTimestamp` и др.):

```java
@Entity
@Table(name = "orders", indexes = {
    @Index(name = "idx_order_status", columnList = "status"),
    @Index(name = "idx_order_date", columnList = "created_at")
})
@NamedQuery(name = "Order.findByStatus",
            query = "SELECT o FROM Order o WHERE o.status = :status")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Version  // Optimistic locking
    private Long version;
}
```

Все `JPA` аннотации имеют `RUNTIME` retention -- `Hibernate` читает их при старте `EntityManagerFactory` через рефлексию.

`@Id` на поле задаёт field access при отсутствии явного переопределения. Включение схемы через миграции и режим проверки схемы сохраняют DDL за миграциями. `@Index` описывает индекс для генерации схемы, поэтому при таком режиме востребованный индекс создаёт миграция. При обычном обновлении управляемой сущности `@Version` обнаруживает устаревшую версию: если два контекста загрузили одну версию и первый уже обновил строку, второй получит конфликт при записи изменений. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)

## Q34. Что такое `@SafeVarargs` и `@FunctionalInterface`?

> [!quiz-input]
>
> ~~~text
> На javac 21 компилируем с -Xlint:unchecked.
> @SafeVarargs
> static <T> java.util.List<T> listOf(T... elements) {
>     return java.util.Arrays.asList(elements);
> }
>
> @FunctionalInterface
> interface Writer {
>     void write(String text);
> }
>
> По отдельности уберите @SafeVarargs и добавьте в Writer один метод:
> void flush(), default void flush() {} или boolean equals(Object other).
> ~~~

Обе -- стандартные аннотации-обещания компилятору, но про разные вещи.

`@SafeVarargs` -- обещание автора, что тело метода или конструктора не выполняет небезопасных операций с varargs-параметром нереифицируемого типа (см. [дженерики](java-generics-interview.md)). Компилятор подавляет связанные предупреждения. Аннотация допустима на конструкторах, а среди методов -- на `static`, `final` и, начиная с Java 9, `private`:

```java
@SafeVarargs
public static <T> List<T> listOf(T... elements) {
    return Arrays.asList(elements);
}

// Без @SafeVarargs компилятор выдаст предупреждение:
// "Possible heap pollution from parameterized vararg type"
```

`@FunctionalInterface` -- обещание, что интерфейс пригоден для лямбды: компилятор проверяет наличие одного функционального контракта (подробнее в [вопросах по Java 8](java-8-interview.md)). При проверке исключаются сигнатуры публичных методов `Object`, а совместимые унаследованные сигнатуры могут образовывать один контракт. Сюда не входят `default`- и `static`-методы. `sealed`-интерфейс не считается функциональным даже с одним абстрактным методом.

```java
@FunctionalInterface
public interface Transformer<T, R> {
    R transform(T input);

    // default и static методы не нарушают контракт:
    default <V> Transformer<T, V> andThen(Transformer<R, V> after) {
        return input -> after.transform(this.transform(input));
    }

    static <T> Transformer<T, T> identity() {
        return input -> input;
    }

    // void flush(); добавил бы отдельный абстрактный контракт
}
```

У `Writer` только добавление абстрактного `flush()` нарушает контракт. Добавление `equals(Object)` допустимо и встречается, например, у `Comparator`. Удаление `@SafeVarargs` из указанного generic varargs примера даёт предупреждение о возможном heap pollution при `-Xlint:unchecked`. [JLS 21, функциональные интерфейсы](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.8)

## Q35. Будет ли компилироваться аннотация с дубликатами в `@Target`?

Нет. Дублирование константы `ElementType` в `@Target` вызывает ошибку компиляции:

```java
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.FIELD})
public @interface Marker {}
```

Компилятор отклонит объявление из-за повторного `ElementType.FIELD`. Чтобы сохранить обе области применения, укажите каждую константу один раз.

```java
@Target({ElementType.FIELD, ElementType.TYPE})
public @interface Marker {}
```

## Q36. (!) Best practices при создании кастомных аннотаций?

1. **Всегда указывайте `@Retention`** -- по умолчанию `CLASS`, что обычно не то, что нужно
2. **Всегда указывайте `@Target`** -- ограничивает область применения и улучшает ошибки компиляции
3. **Добавляйте `@Documented`** для публичных API-аннотаций
4. **Используйте `value()`** для основного атрибута -- позволяет краткую запись
5. **Задавайте `default`** для необязательных атрибутов
6. **Именование**: существительное или прилагательное (`@Transactional`, `@Cacheable`, `@Audited`)
7. **Не дублируйте** стандартные или фреймворковые аннотации
8. **Группируйте** связанные аннотации через составные (composed) аннотации
9. **Валидируйте** значения атрибутов в процессоре или при чтении через рефлексию
10. **Документируйте** семантику и контракт в Javadoc

```java
/**
 * Кэширует результат метода на указанное время.
 * Применяется к public-методам бинов Spring.
 * Self-invocation не поддерживается (вызов через this обходит прокси).
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface CacheResult {
    /** Имя кэша */
    String value();
    /** Время жизни в секундах */
    int ttl() default 300;
    /** Кэшировать ли null-результаты */
    boolean cacheNull() default false;
}
```

## Q37. Как аннотации влияют на производительность?

Сама аннотация не добавляет вызовов в программу. `SOURCE` исчезает после компиляции; `CLASS` остаётся в файле класса и доступна инструментам, читающим байт-код; `RUNTIME` доступна также через рефлексию. Поэтому стоимость зависит от того, как конкретный инструмент обрабатывает аннотацию: обработка при компиляции увеличивает время сборки, сканирование classpath и создание метаданных могут увеличить время запуска, а повторная рефлексия в горячем пути — время выполнения.

Spring при поиске компонентов может читать метаданные `.class` без загрузки каждого класса. Spring, JPA и Jackson обычно подготавливают и кешируют результаты анализа метаданных, но конкретную стоимость нужно измерять в приложении. Если свой код часто ищет аннотацию через рефлексию, результат можно кешировать; при этом отсутствие аннотации надо хранить явно, поскольку `ConcurrentHashMap.computeIfAbsent` не сохраняет `null`.

Для прогона по одному непомеченному методу храните результат в `ConcurrentMap<Method, Optional<Marker>>` через `computeIfAbsent(method, m -> Optional.ofNullable(m.getAnnotation(Marker.class)))`. При двух последовательных запросах и сохранённой записи отражение вызывается один раз, а оба чтения возвращают `Optional.empty()`.


---

## Q38. Как работает APT (Annotation Processing Tool) и каковы фазы javac?

> [!quiz-input]
>
> ~~~text
> JDK 21, вход demo.Order с @MyAnnotation, javac -processor явно включает
> MyAnnotationProcessor. Первый вызов обработчика создаёт корректный
> demo.GeneratedOrder.java и закрывает файл. У порождённого типа метки нет.
> Сборка полная, без -proc:only. Определите, в каком раунде появится тип
> и на каком этапе искать GeneratedOrder.class.
> ~~~

**APT** (Annotation Processing Tool) — встроенный в `javac` механизм, который во время компиляции запускает ваш код: процессоры читают аннотации в исходниках и могут генерировать новые исходники/ресурсы или выдавать ошибки. Ключевое -- понимать, *куда* в конвейере javac встроен APT: он работает после построения AST, но до финальной генерации байт-кода, и повторяется раундами, пока появляются новые файлы.

**Фазы компиляции javac с APT:**

```
1. Парсинг .java → AST (Abstract Syntax Tree)
2. Annotation Processing Round 1:
   - Процессоры получают RoundEnvironment
   - Анализируют аннотированные элементы
   - Генерируют новые .java или .class файлы
3. Если сгенерированы новые файлы → Round 2 (повторить)
4. Завершающий раунд: `roundEnv.processingOver()` возвращает `true`; новые исходники уже не обрабатываются
5. Финальная компиляция всех исходников (в т.ч. сгенерированных)
```

**Реализация AbstractProcessor:**
```java
// MyAnnotation объявлена в com.example с @Target(ElementType.TYPE).
@SupportedAnnotationTypes("com.example.MyAnnotation")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
@AutoService(Processor.class)  // google/auto для авторегистрации
public class MyAnnotationProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations,
                           RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(MyAnnotation.class)) {
            if (!(element instanceof TypeElement typeElement)
                    || element.getKind() != ElementKind.CLASS) {
                processingEnv.getMessager().printMessage(
                    Diagnostic.Kind.ERROR, "Требуется объявление класса", element);
                continue;
            }
            String className = "Generated" + typeElement.getSimpleName();
            String packageName = processingEnv.getElementUtils()
                .getPackageOf(typeElement).getQualifiedName().toString();
            String qualifiedName = packageName.isEmpty()
                ? className : packageName + "." + className;

            // Генерация нового файла
            try {
                JavaFileObject file = processingEnv.getFiler()
                    .createSourceFile(qualifiedName, typeElement);
                try (PrintWriter writer = new PrintWriter(file.openWriter())) {
                    if (!packageName.isEmpty()) {
                        writer.println("package " + packageName + ";");
                    }
                    writer.println("public class " + className + " {}");
                    if (writer.checkError()) {
                        throw new IOException("Не удалось записать " + qualifiedName);
                    }
                }
            } catch (FilerException e) {
                processingEnv.getMessager().printMessage(
                    Diagnostic.Kind.ERROR, "Коллизия имени: " + qualifiedName, element);
            } catch (IOException e) {
                processingEnv.getMessager()
                    .printMessage(Diagnostic.Kind.ERROR, e.getMessage(), element);
            }
        }
        return true; // Процессор забирает переданные типы меток в этом раунде
    }
}
```

**Ключевые API:**
- `ProcessingEnvironment` — доступ к `Filer` (генерация файлов), `Messager` (диагностика), `Elements`/`Types` (модель типов)
- `RoundEnvironment` — элементы, помеченные аннотациями в текущем раунде
- `Element` — абстракция исходного кода (классы, методы, поля, пакеты)
- `TypeMirror` — представление типа на этапе компиляции

**Регистрация процессора:**
```
resources/META-INF/services/javax.annotation.processing.Processor
→ com.example.MyAnnotationProcessor
```

Новый `GeneratedOrder` виден среди корневых элементов следующего раунда. Поскольку на нём нет метки, обработчик не порождает ещё один класс из него. После завершающего раунда полная успешная компиляция выпускает `GeneratedOrder.class`. Для диагностики используйте `-XprintRounds`.


---

## Q39. Как Lombok использует APT и какие подводные камни при работе с Kotlin?

> [!quiz-input]
>
> ~~~text
> Один и тот же Java-класс User объявляет поле name с Lombok @Getter.
> Потребитель на Kotlin вызывает user.getName().
> Сравните Kotlin 2.2.21 с готовым Java JAR, где сборка запускала Lombok,
> и Kotlin 2.2.21 в смешанном модуле, где getName ещё нет в исходнике.
> Объясните, какую дополнительную настройку проверить во втором случае.
> ~~~

**Lombok** регистрируется как annotation processor, но делает то, что обычному процессору запрещено: вместо генерации новых файлов он **правит уже существующий класс** -- дописывает в него геттеры, сеттеры, `toString` и т.д. Достигается это вмешательством в AST (дерево синтаксического разбора) javac во время компиляции.

**Как Lombok обходит ограничения APT:**

Стандартный APT не позволяет модифицировать существующий AST (только создавать новые файлы). Lombok использует **хак через `com.sun.tools.javac` internal API** — он напрямую изменяет AST javac:

```java
// Lombok делает примерно это внутри:
// 1. Получает JCTree (AST) для класса
// 2. Добавляет синтетические методы (getters, setters, toString, etc.)
// 3. AST модифицирован → javac продолжает компиляцию с новым содержимым
```

**Работа с Kotlin:**

Kotlin-компилятор не применяет Lombok-аннотации к Kotlin-классам. Для самих Kotlin-классов используют средства языка, например `data class`. В смешанном модуле Kotlin может обращаться к членам Java-классов, которые генерирует Lombok; для этого существует Kotlin Lombok compiler plugin. Если одновременно нужен `kapt`, конфигурацию Java-процессоров нужно проверять отдельно: плагин Kotlin не заменяет `javac`-процессор Lombok. KSP предоставляет Kotlin-процессорам модель символов, но не выполняет преобразования Java AST вместо Lombok.

Для проверки используйте Java-класс `User` с `@Getter` на поле `name` и Kotlin-вызов `user.getName()`. При потреблении уже собранного Java JAR Kotlin видит обычный публичный метод из байт-кода. При совместной компиляции Java/Kotlin в одном модуле нужна согласованная версия Kotlin Lombok plugin и Java annotation processor Lombok. Например, настройте плагин Kotlin версии 2.2.21 вместе с остальными Kotlin-плагинами 2.2.21. При совместном использовании kapt проверьте параметр `keepJavacAnnotationProcessors = true`. [Kotlin, Lombok compiler plugin](https://kotlinlang.org/docs/lombok.html)


---

## Q40. Как MapStruct генерирует маппинги через APT?

**MapStruct** на этапе компиляции читает интерфейс-маппер с аннотациями `@Mapper`/`@Mapping` и **генерирует обычный Java-класс**-реализацию с прямыми вызовами геттеров и сеттеров -- без рефлексии в runtime. Вы описываете «что во что мапить», APT пишет рутинный код преобразования за вас.

**Аннотации MapStruct:**

```java
// Интерфейс-маппер
@Mapper(componentModel = "spring", imports = LocalDateTime.class)
public interface UserMapper {

    @Mapping(source = "firstName", target = "name")
    @Mapping(source = "address.city", target = "city")
    @Mapping(target = "createdAt", expression = "java(LocalDateTime.now())")
    @Mapping(target = "passwordHash", ignore = true)
    UserDto toDto(User user);

    @InheritInverseConfiguration(name = "toDto")
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(UserDto dto);

    List<UserDto> toDtoList(List<User> users);
}
```

**Что генерирует APT:**

```java
// Схематичный фрагмент сгенерированного toDto:
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDto toDto(User user) {
        if (user == null) return null;

        UserDto dto = new UserDto();
        dto.setName(user.getFirstName());            // @Mapping source→target
        if (user.getAddress() != null) {
            dto.setCity(user.getAddress().getCity()); // упрощённый пример проверки nested source
        }
        dto.setCreatedAt(LocalDateTime.now());        // expression
        // passwordHash — ignore
        return dto;
    }

    // toEntity и toDtoList здесь опущены.
}
```

**Полезные аннотации:**
- `@Mapper(uses = {OtherMapper.class})` связывает мапперы
- `@BeanMapping(nullValuePropertyMappingStrategy = IGNORE)` — пропускать null при patch
- `@MappingTarget` — обновить существующий объект (для PATCH)
- `@AfterMapping` / `@BeforeMapping` — хуки для кастомной логики

```java
@AfterMapping
default void setDefaults(@MappingTarget UserDto dto) {
    if (dto.getRole() == null) dto.setRole("USER");
}
```

MapStruct 1.6.3 переносит подходящие правила `source` и `target` в обратную сторону. `expression` не наследуется. Односторонний `ignore` без `source` не защищает одноимённое свойство в обратном направлении. В примере два явных `ignore` для полей сущности оставляют их незаполненными при `toEntity`. Импорт `LocalDateTime` нужен в генерируемом классе для выражения `now()`. Если адрес в обратном маппинге создаётся по `city`, модель должна разрешать создание `Address` и запись `city`. [MapStruct 1.6.3, обратная конфигурация](https://mapstruct.org/documentation/1.6/reference/html/#inverse-mappings), [выражения](https://mapstruct.org/documentation/1.6/reference/html/#expressions)

Для частичного обновления существующего объекта задайте политику у update-метода. В примере передача `name=null` сохраняет прежнее `firstName`, а `name="Ada"` меняет его на `"Ada"`.

```java
@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
@Mapping(source = "name", target = "firstName")
@Mapping(target = "address", ignore = true)
@Mapping(target = "createdAt", ignore = true)
@Mapping(target = "passwordHash", ignore = true)
void update(UserDto patch, @MappingTarget User user);
```

Генерируемое Java-тело позволяет увидеть проверку `null` и вызов сеттера. При использовании MapStruct 1.6.3 и Lombok 1.18.16+ добавьте `lombok-mapstruct-binding` вместе с обоими процессорами на processor path. Так маппер увидит аксессоры, созданные Lombok. Проверяйте результат в сгенерированном классе. [MapStruct 1.6.3, Lombok](https://mapstruct.org/documentation/1.6/reference/html/#lombok), [политика null при обновлении](https://mapstruct.org/documentation/1.6/reference/html/#controlling-mapping-result-for-null-properties-in-bean-mappings)

---

## Q41. Что такое KSP (Kotlin Symbol Processing) и чем лучше KAPT?

> [!quiz-input]
>
> ~~~text
> Вход Kotlin-модуля: com.example.Order с меткой @MyAnnotation.
> Исходник использует свойство val и тип String?, а потребитель из
> другого пакета импортирует com.example.GeneratedOrder.
> Библиотека предоставляет две отдельные интеграции, Java APT и KSP.
> Сравните модель входа, доступную каждой интеграции при сборке.
> ~~~

**KSP** (Kotlin Symbol Processing) предоставляет процессорам модель символов Kotlin без генерации Java-заглушек. `kapt` создаёт Java-заглушки и запускает обычные Java annotation processors. KSP может сократить работу при сборке, но результат зависит от проекта и поддержки KSP конкретной библиотекой; Java-процессор нельзя просто подключить как KSP-процессор.

```text
Kotlin → kapt → Java-заглушки → Java annotation processor
Kotlin → KSP → модель символов → KSP-процессор
```

**API KSP:**
```kotlin
// Фрагмент KSP-процессора. Нужны API KSP и import com.google.devtools.ksp.validate.
class MyProcessor(private val codeGenerator: CodeGenerator) : SymbolProcessor {
    private val generated = mutableSetOf<String>()

    override fun process(resolver: Resolver): List<KSAnnotated> {
        val symbols = resolver.getSymbolsWithAnnotation("com.example.MyAnnotation")
            .filterIsInstance<KSClassDeclaration>()
            .toList()
        val (ready, deferred) = symbols.partition { it.validate() }

        for (declaration in ready) {
            val sourceFile = declaration.containingFile ?: continue
            val packageName = declaration.packageName.asString()
            val generatedName = "Generated${declaration.simpleName.asString()}"
            val qualifiedName = if (packageName.isEmpty()) generatedName
                else "$packageName.$generatedName"
            if (qualifiedName in generated) continue

            codeGenerator.createNewFile(
                Dependencies(false, sourceFile), packageName, generatedName
            ).writer().use { writer ->
                if (packageName.isNotEmpty()) writer.appendLine("package $packageName")
                writer.appendLine("class $generatedName")
            }
            generated.add(qualifiedName)
        }
        return deferred
    }
}
```

**Выбор процессора:** проверьте документацию конкретной библиотеки и её версии. Если доступен KSP-процессор, он может работать с Kotlin-символами без Java-заглушек. Если библиотека предоставляет только Java annotation processor, используйте `kapt` либо обработку Java-исходников через `javac`.

В этом примере процессор рассчитан на помеченные исходные классы верхнего уровня с обычными именами. Для `com.example.Order` он пишет `GeneratedOrder.kt` с `package com.example`. Путь файла сам по себе не помещает тип в пакет. Вызывающая сторона проверяет импорт из другого пакета. Отложенные символы зависят от появления недостающей информации в следующем раунде. [Документация KSP, раунды](https://kotlinlang.org/docs/ksp-multi-round.html)


---

## Q42. Что такое Repeatable аннотации (@Repeatable) и container annotation?

До **Java 8** одну и ту же аннотацию нельзя было поставить на элемент дважды. `@Repeatable` снимает запрет: вы помечаете аннотацию как повторяемую и указываете для неё **container annotation** -- скрытую аннотацию-обёртку, в массив которой компилятор складывает все повторения.

**Определение повторяемой аннотации:**

```java
import java.lang.annotation.*;
import java.lang.reflect.AnnotatedElement;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Roles.class)
@interface Role { String value(); }

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Roles { Role[] value(); }

@Role("read") class Single {}
@Role("read") @Role("write") class Repeated {}

@Roles({@Role("read"), @Role("write")}) class Explicit {}

class RoleLookup {
    static void inspect(Class<?> type) {
        Role one = type.getAnnotation(Role.class);
        Role[] many = type.getAnnotationsByType(Role.class);
        System.out.printf("%s: %s, %s%n", type,
            one == null ? null : one.value(),
            java.util.Arrays.stream(many).map(Role::value).toList());
    }

    public static void main(String[] args) {
        inspect(Single.class);
        inspect(Repeated.class);
        inspect(Explicit.class);
    }
}
```

**Другая раскладка тех же меток, фрагмент:**
```java
@Role("USER")
@Role("ADMIN")
@Role("MODERATOR")
public class AdminController { ... }

// Компилятор преобразует это в:
@Roles({
    @Role("USER"),
    @Role("ADMIN"),
    @Role("MODERATOR")
})
public class AdminController { ... }
```

**Чтение через рефлексию:**
```java
// Получить все повторения
Role[] roles = AdminController.class.getAnnotationsByType(Role.class);
// → [@Role("USER"), @Role("ADMIN"), @Role("MODERATOR")]

// Получить container (если аннотация была применена 2+ раз)
Roles container = AdminController.class.getAnnotation(Roles.class);

// Если аннотация применена один раз:
Role singleRole = Single.class.getDeclaredAnnotation(Role.class);
// → @Role("read")
```

**Реальные примеры из Spring:**
```java
// @ComponentScans содержит несколько @ComponentScan
@ComponentScan("com.example.users")
@ComponentScan("com.example.orders")
public class AppConfig { ... }

// @Schedules / @Scheduled
@Scheduled(cron = "0 0 9 * * MON-FRI")
@Scheduled(cron = "0 0 18 * * MON-FRI")
public void sendReport() { ... }
```

В этой пробе у `Role` и `Roles` нет `@Inherited`.

| Класс | `getAnnotation(Role.class)` | Значения `getAnnotationsByType(Role.class)` |
|---|---|---|
| `Single` | `read` | `[read]` |
| `Repeated` | `null` | `[read, write]` |
| `Explicit` | `null` | `[read, write]` |

Одиночный вызов с `Role.class` не распаковывает контейнер. Для обоих входов с двумя ролями `getAnnotation(Roles.class)` возвращает контейнер. Если у пары меток есть `@Inherited`, одиночный вызов может найти прямую метку на родителе, даже когда у ребёнка есть собственный контейнер. `getAnnotationsByType` в этом случае берёт локальные роли и не сливает их с родительским набором. См. Q17 и правила `AnnotatedElement`. [AnnotatedElement](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/reflect/AnnotatedElement.html)

---

## Q43. Как TYPE_USE и Checker Framework помогают проверять @NonNull?

`TYPE_USE` (`ElementType.TYPE_USE`, Java 8+) -- цель `@Target`, разрешающая ставить аннотацию на **любое упоминание типа**, а не только на объявление переменной: на аргумент дженерика, элемент массива, тип в `cast` и в `throws`. Это нужно прежде всего инструментам проверки nullability (`Checker Framework`, `NullAway`), которые на основе таких аннотаций ловят NPE ещё на этапе компиляции.

**Применение TYPE_USE:**

```java
import java.util.List;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

// javac с активным org.checkerframework.checker.nullness.NullnessChecker.
class NullnessDemo {
    static int size(List<@Nullable String> values) {
        return values.get(0).length();
    }

    static void arrays(@Nullable String @NonNull [] nullableItems,
                       @NonNull String @Nullable [] nullableArray) {}
}
```

**Checker Framework:**

Checker Framework использует `TYPE_USE` аннотации для **статического анализа** nullability прямо в javac:

```java
// Checker Framework аннотации
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

public class UserService {
    private @Nullable User currentUser;  // может быть null

    public @NonNull User getOrCreate(@NonNull String username) {
        // Checker знает: username не null, метод обязан вернуть не-null
        return userRepo.findByUsername(username)
            .orElseGet(() -> createUser(username));
    }

    public void setUser(@NonNull User user) {
        this.currentUser = user;  // OK: user @NonNull → поле @Nullable принимает
    }
}
```

**Различие контрактов:**

`jakarta.validation.constraints.NotNull` проверяется Bean Validation при вызове `Validator` или при настроенной интеграции с фреймворком. `org.checkerframework.checker.nullness.qual.NonNull` участвует в статической проверке, когда запущен соответствующий Checker Framework checker. Само по себе объявление пользовательской аннотации с целью `TYPE_USE` не подключает проверку. Одноимённые аннотации Spring и Lombok имеют собственные цели и механизмы; их нельзя считать взаимозаменяемыми без проверки конкретного пакета и подключённого инструмента.

У `nullableItems` ссылка на массив обязательна, а элементы могут быть `null`. У `nullableArray` ссылка на массив может быть `null`, а строковые элементы у ненулевого массива имеют `@NonNull`. Квалификатор перед `[]` относится к этому измерению массива. Отсутствие квалификатора на `String` оставляет политику по умолчанию анализатора, поэтому `String @NonNull []` не выражает явно разрешённый `null` у элементов.

В `size` работающий Nullness Checker выдаёт диагностику при обращении к `length()`. Для сравнения сохраните результат `String value = values.get(0)` в локальной переменной и проверьте `value == null` перед вызовом `length()`. Проверка границ списка при этом остаётся отдельным условием. [Checker Framework, Nullness Checker](https://checkerframework.com/manual/manual-Nullness-Checker.html)


---

## See also

- [Java Core](java-core-interview.md) — базовые концепции: рефлексия, `Class<?>`, метаданные классов — основа работы с аннотациями
- [Java 8](java-8-interview.md) — лямбды и функциональные интерфейсы, часто аннотируются `@FunctionalInterface`
- [Java Generics](java-generics-interview.md) — дженерики в аннотациях (`@Qualifier`, `@Bean`), типобезопасность элементов
- [Java OOP](java-oop-interview.md) — наследование аннотаций через `@Inherited`, применение в иерархиях классов
- [JVM](../../jvm/jvm-interview.md) — `RetentionPolicy.RUNTIME` и Metaspace, overhead рефлексии аннотаций
- [Java Modules](java-modules-interview.md) — Annotation Processors в модульном контексте, `opens` для доступа к аннотациям
- [Spring Framework](../../frameworks/spring/spring-framework-interview.md) — аннотации как основа Spring IoC: `@Component`, `@Autowired`, `@Transactional`

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
- [Java Core](java-core-interview.md)
