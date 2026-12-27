---
title: "Вопросы на собеседовании: Интероп Kotlin и Java"
description: "Вопросы и ответы по взаимодействию Kotlin и Java: platform types, nullability, аннотации @JvmStatic/@JvmField/@JvmOverloads/@JvmName, SAM-конверсии, коллекции, generics variance, inline-классы, suspend-функции из Java."
tags:
  - interview
  - programming-languages
  - kotlin-interop-java-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "интероп Kotlin и Java"
  - "Kotlin Java interop interview"
  - "Kotlin Java взаимодействие"
prerequisites:
  - "[[kotlin-interop-java]]"
next: []
updated: "2026-05-15"
---
# Вопросы на собеседовании: интероп `Kotlin` и `Java`

Вопросы и ответы по взаимодействию `Kotlin` и `Java`: `platform types`, nullability-аннотации, `@JvmStatic`/`@JvmField`/`@JvmOverloads`/`@JvmName`, SAM-конверсии, коллекции, generics variance (`in`/`out` vs wildcards), `inline`-классы и вызов `suspend`-функций из `Java`.

## Введение

Kotlin/JVM и Java используют общий формат class file, поэтому можно вызывать `Java`-код из `Kotlin` и наоборот. Это одно из ключевых преимуществ `Kotlin` – возможность постепенной миграции с `Java` без переписывания всего проекта. На собеседованиях по этой теме проверяют понимание нюансов: как `Kotlin`-конструкции отображаются в байткоде, какие аннотации нужны для удобного вызова из `Java`, как работают `platform types`, generics и коллекции на границе двух языков.

В примерах по умолчанию используются Kotlin/JVM 2.4.10 и Java 21. Когда существенны режим компиляции, JVM target или версия библиотеки, они указаны рядом с примером.

## Полезные ссылки

### Официальная документация

- [Calling Java from Kotlin](https://kotlinlang.org/docs/java-interop.html) – работа с `Java`-кодом из `Kotlin`
- [Calling Kotlin from Java](https://kotlinlang.org/docs/java-to-kotlin-interop.html) – вызов `Kotlin`-кода из `Java`
- [SAM conversions](https://kotlinlang.org/docs/fun-interfaces.html) – функциональные интерфейсы и SAM-конверсии
- [Generics: in, out, where](https://kotlinlang.org/docs/generics.html) – система дженериков `Kotlin`
- [Inline value classes](https://kotlinlang.org/docs/inline-classes.html) – `value class` и `@JvmInline`
- [Исключения в Java, JLS 21 §11.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html#jls-11.2)
- [Java records в Kotlin](https://kotlinlang.org/docs/jvm-records.html)
- [Плагин Kotlin Lombok](https://kotlinlang.org/docs/lombok.html)
- [Компиляция смешанного Gradle-проекта](https://kotlinlang.org/docs/gradle-configure-project.html)
- [Nullability репозиториев Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/repositories/null-handling.html)

### Baeldung

- [Kotlin Java Interoperability – Baeldung](https://www.baeldung.com/kotlin/java-interoperability) – полное руководство по интеропу Kotlin и Java
- [Guide to JVM Platform Annotations in Kotlin – Baeldung](https://www.baeldung.com/kotlin/jvm-annotations) – @JvmStatic, @JvmField, @JvmOverloads и другие JVM-аннотации
- [SAM Conversions in Kotlin – Baeldung](https://www.baeldung.com/kotlin/sam-conversions) – SAM-конверсии и функциональные интерфейсы
- [A Guide to @Throws in Kotlin – Baeldung](https://www.baeldung.com/kotlin/throws-annotation) – аннотация @Throws для корректного интеропа

## Содержание

- [Введение](#введение)
- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы интеропа и байткод**
- [Q1. Как Java вызывает top-level функцию `f()` из файла `Utils.kt` без аннотаций?](#q1)
- [Q2. Как `@JvmStatic`, `@JvmOverloads` и `@JvmField` меняют Java-доступ к Kotlin API?](#q2)
- [Q3. Как Java получает метод и поля из Kotlin `companion object` с `@JvmStatic` и `@JvmField`?](#q3)
- [Q4. Как из `Java` вызывать функции `Kotlin` с default-параметрами?](#q4)
- [Q5. Как из `Java` вызвать extension-функцию `Kotlin`?](#q5)

**Nullability и platform types**
- [Q6. Что такое `platform types` и как с ними работать?](#q6)
- [Q7. Что меняет `-Xjsr305=strict` для nullability Java API?](#q7)
- [Q8. Как в `Kotlin` объявить API, чтобы из `Java` были видны корректные nullability-контракты?](#q8)

**Аннотации `@JvmName`, `@JvmSynthetic`, `@Throws`**
- [Q9. Для чего нужна аннотация `@JvmName` и когда её использовать?](#q9)
- [Q10. Зачем нужна аннотация `@JvmSynthetic`?](#q10)
- [Q11. Что даёт `@Throws(IOException::class)` Java-клиенту Kotlin-функции?](#q11)

**SAM-конверсии и функциональные интерфейсы**
- [Q12. Что такое SAM-conversion при интеропе `Kotlin` и `Java`?](#q12)
- [Q13. Чем отличается `fun interface` в `Kotlin` от `Java` SAM-интерфейса?](#q13)

**Generics: variance, wildcards**
- [Q14. Как связаны `out`/`in` Kotlin и `? extends`/`? super` Java?](#q14)
- [Q15. Когда нужны аннотации `@JvmSuppressWildcards` и `@JvmWildcard`?](#q15)

**Коллекции и потоки**
- [Q16. Как работает интероп коллекций между `Kotlin` и `Java`?](#q16)
- [Q17. Чем `Stream` и `Sequence` отличаются по повторному обходу и параллелизму?](#q17)

**Свойства и доступ к полям**
- [Q18. Какие Java-методы дают обычные Kotlin-свойства `val`, `var` и Boolean `isActive`?](#q18)

**Top-level функции и `object`**
- [Q19. Как Java вызывает top-level Kotlin-функцию без аннотаций и с `@file:JvmName`?](#q19)

**`inline`-классы и `Java`**
- [Q20. Как открыть Java-клиенту API с Kotlin `value class` в современных версиях?](#q20)

**Корутины и `suspend`-функции**
- [Q21. Как предоставить Java-клиенту удобный вызов Kotlin `suspend`-функции?](#q21)

**Перегрузка и разрешение методов**
- [Q22. Как Kotlin выбирает перегрузку Java-метода и что будет при `process(null)` для `String` и `Integer`?](#q22)

**Checked exceptions**
- [Q23. Как `Kotlin` работает с checked exceptions из `Java`?](#q23)

**Kotlin-специфичные конструкции из `Java`**
- [Q24. Как Java 21 разбирает Kotlin `sealed interface`, скомпилированный с JVM target 17?](#q24)
- [Q25. Как из `Java` использовать `data class` из `Kotlin`? В частности, как создать копию, изменив одно поле?](#q25)

**Смешанные проекты: best practices**
- [Q26. Какие практики делают `Kotlin` API удобным для `Java`-клиентов (fluent API без знания про `Companion`)?](#q26)
- [Q27. Как Gradle собирает смешанный Kotlin/Java модуль и нужны ли Java stubs для `javac`?](#q27)
- [Q28. Как из Kotlin прочитать `x` у Java record `Point(int x, int y)`?](#q28)
- [Q29. Куда ставить `@Column` в Kotlin JPA entity с field access через `@field:Id`?](#q29)

**Platform types, `inline`, sealed и null safety**
- [Q30. Как безопаснее читать nullable значение из неаннотированного Java API?](#q30)
- [Q31. Почему Java не может вызвать Kotlin `inline`-функцию с `reified T` и как дать замену?](#q31)
- [Q32. Как JVM target влияет на `PermittedSubclasses` у Kotlin `sealed`?](#q32)
- [Q33. Как превратить Java `Optional<String>` в Kotlin `String?` для дальнейшей обработки?](#q33)

**Lombok, companion object и generics**
- [Q34. Почему Kotlin-код в смешанном модуле может не видеть Lombok `builder()` и как исправить?](#q34)
- [Q35. Как работает `companion object` с `@JvmStatic` из `Java`? Как из Java получить `val DEFAULT_TIMEOUT = Duration.ofSeconds(30)` и `const val MAX_ITEMS = 100`?](#q35)
- [Q36. Как extension-функции `Kotlin` выглядят в байткоде? Что вернёт `Java`-вызов `AnimalExtKt.speak(new Dog())` при `fun Animal.speak() = "generic"` и `fun Dog.speak() = "woof"`?](#q36)
- [Q37. Что означает `User?` в методе Kotlin Spring Data репозитория по сравнению с `Optional<User>`?](#q37)
- [Q38. Почему Java видит `List<? extends Handler>` в Kotlin-конструкторе и как получить `List<Handler>`?](#q38)

---

<a id="q1"></a>

## Q1. Как Java вызывает top-level функцию `f()` из файла `Utils.kt` без аннотаций?
1
```kotlin
// Utils.kt, пакет demo. Функция публичная, файловых аннотаций нет.
package demo
fun f(): Int = 42
// Какой вызов использует Java-клиент из пакета demo?
```

Публичную top-level функцию можно вызвать из Java статическим методом файлового фасада. В примере пакет совпадает у Kotlin-файла и Java-клиента, поэтому вызов выглядит как `UtilsKt.f()` и возвращает `42`.

```mermaid
graph TD
    A["Kotlin source<br/>Utils.kt"] --> B["Kotlin compiler<br/>kotlinc"]
    B --> C["JVM bytecode<br/>результат компиляции Kotlin"]
    D["Java source<br/>Main.java"] --> E["Java compiler<br/>javac"]
    E --> F["JVM bytecode<br/>Main.class"]
    C --> G["JVM Runtime"]
    F --> G
    style C fill:#e8f5e9
    style F fill:#e3f2fd
```

| Конструкция `Kotlin` | Как выглядит из `Java` |
|---|---|
| Класс `MyClass` | Обычный класс `MyClass` |
| Top-level функции в `Utils.kt` | Статические методы `UtilsKt.funcName()` |
| `object MySingleton` | `MySingleton.INSTANCE.method()` |
| `companion object` | `MyClass.Companion.method()` |
| Свойство `val name: String` | Геттер `getName()` |
| Свойство `var count: Int` | `getCount()` + `setCount()` |
| Top-level extension-функция | Статический метод файлового фасада с extension receiver как первым параметром |

**Ключевая мысль:** без специальных аннотаций код всё равно вызывается – просто синтаксис на стороне `Java` получается громоздким (`Companion.method()`, `INSTANCE.method()`, `getName()`). Аннотации `@JvmStatic`, `@JvmOverloads`, `@JvmField` и `@JvmName` позволяют спроектировать нужную форму Java API.

<a id="q2"></a>

## Q2. Как `@JvmStatic`, `@JvmOverloads` и `@JvmField` меняют Java-доступ к Kotlin API?
2
```kotlin
class Client {
    companion object {
        @JvmStatic fun create(): Client = Client()
        @JvmField val MAX_RETRIES = 3
    }

    @JvmOverloads
    fun get(path: String, timeout: Int = 30): String = "$path:$timeout"
}
// Какие члены сможет вызвать или прочитать Java-клиент?
```

`@JvmStatic` добавляет статическую точку вызова, `@JvmOverloads` создаёт Java-доступные перегрузки с подстановкой значений по умолчанию, `@JvmField` открывает доступ к полю. В примере Java может вызвать `Client.create()`, прочитать `Client.MAX_RETRIES` и вызвать `client.get("/status")`, получив `"/status:30"`.

**`@JvmStatic`** – генерирует в содержащем классе статический метод для функции или статический accessor для свойства. У companion остаётся метод экземпляра, поэтому обе формы вызова работают. Для обычного `object` с `@JvmStatic` статический метод находится в классе самого объекта:

```kotlin
class ConnectionPool {
    companion object {
        @JvmStatic
        fun create(size: Int): ConnectionPool = ConnectionPool()
    }
}
```

```java
// Без @JvmStatic:
ConnectionPool.Companion.create(10);
// С @JvmStatic:
ConnectionPool.create(10);  // идиоматичный Java-вызов
```

**`@JvmOverloads`** – для функции с default-параметрами генерирует набор перегрузок, пропуская параметры со значениями по умолчанию справа налево (см. Q4). `Java` не умеет default-значения, поэтому без этой аннотации пришлось бы всегда передавать все параметры:

```kotlin
class HttpClient {
    @JvmOverloads
    fun get(
        url: String,
        timeout: Int = 30,
        headers: Map<String, String> = emptyMap()
    ): String = "GET $url, timeout=$timeout, headers=${headers.size}"
}
```

```java
// Java: три перегрузки
client.get("https://api.example.com");
client.get("https://api.example.com", 60);
client.get("https://api.example.com", 60, headers);
```

**`@JvmField`** – превращает свойство в обычное публичное поле без геттера/сеттера, чтобы из `Java` к нему обращались напрямую, а не через `getX()`/`setX()`:

```kotlin
class Config {
    companion object {
        @JvmField
        val MAX_RETRIES = 3
    }
    @JvmField
    var debugMode = false
}
```

```java
int retries = Config.MAX_RETRIES;  // поле, не getMAX_RETRIES()
config.debugMode = true;           // поле, не setDebugMode()
```

> **Что подчеркнуть на собеседовании:** аннотации меняют JVM API. Добавление или удаление аннотации в опубликованной библиотеке оценивайте по сигнатурам, которые используют уже скомпилированные клиенты.

<a id="q3"></a>

## Q3. Как Java получает метод и поля из Kotlin `companion object` с `@JvmStatic` и `@JvmField`?
3
```kotlin
class UserRepository {
    companion object {
        const val TABLE_NAME = "users"
        @JvmStatic fun findById(id: Long): String? = if (id == 1L) "Ada" else null
        fun count(): Int = 1
        @JvmField val DEFAULT_PAGE_SIZE = 20
    }
}
```

`companion object` компилируется во вложенный класс-синглтон `Companion`, поэтому по умолчанию из `Java` к его членам обращаются через `MyClass.Companion.method()`. Из Java наружу видны статический метод `UserRepository.findById(long)`, метод экземпляра `UserRepository.Companion.count()` и два поля в `UserRepository`. В примере `findById(1L)` возвращает `"Ada"`, а `count()` возвращает `1`.


```java
// Публичная const val видна как статическое поле
String table = UserRepository.TABLE_NAME;

// @JvmStatic – статический метод
String user = UserRepository.findById(1L);

// Без @JvmStatic – через Companion
int count = UserRepository.Companion.count();

// @JvmField – статическое поле
int pageSize = UserRepository.DEFAULT_PAGE_SIZE;
```

Для обычного `object` (не companion) сам синглтон доступен через статическое поле `INSTANCE`:

```java
// object MyRegistry в Kotlin:
MyRegistry.INSTANCE.getItems();
// С @JvmStatic на getItems():
MyRegistry.getItems();
```

**Когда что выбрать для константы:**

- `const val` – только для примитивов и `String`, значение подставляется по месту использования в compile-time (как `static final` в `Java`). Публичную константу Java читает напрямую. Перекомпилируйте потребителя, если изменилось встроенное значение.
- `@JvmField val` – подходит, например, для свойства с backing field типа `Set` или `Duration`. Для подходящего `val` генерируется поле `static final`, которое клиент читает во время выполнения. `final` запрещает переприсвоение ссылки, а изменяемость объекта определяется отдельно.

<a id="q4"></a>

## Q4. Как из `Java` вызывать функции `Kotlin` с default-параметрами?
4
```kotlin
// Network.kt. Сравните две сборки, с @JvmOverloads и без неё.
@JvmOverloads
fun connect(host: String = "localhost", port: Int, ssl: Boolean = false): String =
    "$host:$port:$ssl"
// Какие перегрузки будут доступны из Java в каждой сборке?
```

Из Java можно передать все аргументы. В примере с `@JvmOverloads` дополнительно доступны `NetworkKt.connect(String, int)` и `NetworkKt.connect(int)`. Обязательный `port` остаётся в каждой сигнатуре. `connect(5432)` возвращает `"localhost:5432:false"`.

`@JvmOverloads` решает это, заставляя компилятор сгенерировать дополнительные перегрузки – каждая исключает очередной параметр со значением по умолчанию, начиная с последнего такого параметра:

```kotlin
@JvmOverloads
fun connect(
    host: String = "localhost",
    port: Int = 8080,
    ssl: Boolean = false
): String = "$host:$port:$ssl"
```

Для альтернативного объявления с тремя необязательными параметрами генерируются четыре перегрузки, включая полную сигнатуру:

```java
connect("db.local", 5432, true);  // все параметры
connect("db.local", 5432);       // ssl = false
connect("db.local");             // port = 8080, ssl = false
connect();                       // все default
```

Перегрузки не образуют все комбинации необязательных параметров. Для примера во вводной нет `connect(int, boolean)`, поскольку `ssl` исключается раньше `host`. Служебный `connect$default` может присутствовать в class file и используется компилятором Kotlin. Обычному Java-исходнику эта синтетическая точка вызова недоступна. Для обычного публичного класса, у которого все параметры primary constructor имеют значения по умолчанию, Kotlin генерирует конструктор без аргументов и без `@JvmOverloads`.

**Конструкторы** тоже поддерживают `@JvmOverloads`:

```kotlin
class HttpRequest @JvmOverloads constructor(
    val url: String,
    val method: String = "GET",
    val body: String? = null
)
```

<a id="q5"></a>

## Q5. Как из `Java` вызвать extension-функцию `Kotlin`?
5
```kotlin
// StringUtils.kt, top-level объявление без файловых аннотаций.
// Java передаёт "Hello World!".
package com.example
fun String.toSlug(): String =
    lowercase().replace(" ", "-").replace(Regex("[^a-z0-9-]"), "")
```

Top-level extension компилируется в статический метод файлового фасада. У `String.toSlug()` первый параметр JVM-метода содержит extension receiver типа `String`. Само объявление оставляет класс `String` прежним.

```kotlin
// файл StringUtils.kt
package com.example

fun String.toSlug(): String =
    lowercase().replace(" ", "-").replace(Regex("[^a-z0-9-]"), "")
```

```java
// Java: статический вызов, receiver передаётся первым аргументом
String slug = StringUtilsKt.toSlug("Hello World!");
```

Имя класса-обёртки по умолчанию – `<FileName>Kt`. Изменить его можно аннотацией `@file:JvmName`:

```kotlin
@file:JvmName("Strings")
package com.example

fun String.toSlug(): String =
    lowercase().replace(" ", "-").replace(Regex("[^a-z0-9-]"), "")
```

```java
String slug = Strings.toSlug("Hello World!");
```

Если несколько файлов используют одно `@JvmName`, нужно добавить `@file:JvmMultifileClass` – тогда все функции объединяются в один фасадный класс.

У member extension появляется ещё один получатель. Это экземпляр класса-владельца, или dispatch receiver. Обычная member extension компилируется в экземплярный метод этого класса, а extension receiver передаётся аргументом.

```kotlin
// Extensions.kt
class Receiver

fun Receiver.probe() = "top"

class Owner {
    fun Receiver.probe() = "member"
}
```

```java
Receiver receiver = new Receiver();
ExtensionsKt.probe(receiver);  // "top"
new Owner().probe(receiver);   // "member"
```

При переопределении member extension виртуальная диспетчеризация идёт по классу владельца. Перегрузка по extension receiver выбирается по его статическому типу. [Member extensions в Kotlin](https://kotlinlang.org/docs/extensions.html#declaring-extensions-as-members).

<a id="q6"></a>

## Q6. Что такое `platform types` и как с ними работать?
6
```text
// Java, без аннотаций и default-квалификаторов
public static String getName() { return null; }

// Kotlin/JVM 2.4.10, обычные настройки. Варианты проверяются отдельно.
val required: String = Users.getName()
val optional: String? = Users.getName()
```

`String!` обозначает платформенное представление ссылочного типа из Java с неизвестной nullability. Его можно использовать как `String` или `String?`. При штатных настройках в первом варианте примера Kotlin проверяет результат на границе присваивания, а во втором допускает `null`.

```mermaid
graph LR
    A["Java Users.getName()<br/>аннотаций нет"] --> B["Kotlin val required: String"]
    A --> C["Kotlin val optional: String?"]
```

Главное свойство platform type: его можно присвоить и в `String` (non-null), и в `String?` – компилятор не возражает. Если вы выбрали non-null, а значение оказалось `null`, `NullPointerException` прилетит при выполнении первого присваивания из вводной. Это и плюс (ошибка ближе к причине), и риск (никто не предупредил).

**Рекомендации:**

1. **Явно указывайте тип** при работе с `Java`-API:
```kotlin
// Плохо – тип выведен как platform type
val inferred = Users.getName()

// Для обязательного значения проверка выполняется при присваивании.
val required: String = Users.getName()

// Если отсутствие допускается, обработайте его явно.
val optional: String? = Users.getName()
```

2. **Используйте safe calls** при сомнениях: `javaObject.getName()?.uppercase()`

3. **Аннотируйте `Java`-код** аннотациями `@Nullable`/`@NotNull` – тогда `Kotlin`-компилятор увидит точный тип вместо platform type.

Подробнее о nullability – в [вопросах по основам Kotlin](kotlin-interview.md).

<a id="q7"></a>

## Q7. Что меняет `-Xjsr305=strict` для nullability Java API?
7
```java
// Kotlin/JVM 2.4.10, JSR-305 в classpath, без индивидуальных overrides.
@javax.annotation.ParametersAreNonnullByDefault
public class Directory {
    public void find(String key) {}
    public String nickname() { return null; }
}
// Сравните вызов Directory().find(null) в Kotlin при warn и strict.
// На nickname() нет аннотаций или default для возвращаемого типа.
```

Эти аннотации – способ убрать platform types: если `Java`-элемент помечен `@Nullable`/`@NotNull`, `Kotlin` перестаёт «угадывать» и видит точный тип (`String?` или `String`) если распознаёт применимый квалификатор и его режим задаёт строгую семантику. Компилятор понимает аннотации из множества библиотек:

| Библиотека | Аннотации |
|---|---|
| JetBrains | `org.jetbrains.annotations.@Nullable`, `@NotNull` |
| JSR-305 | `javax.annotation.@Nullable`, `@Nonnull` |
| Android | `androidx.annotation.@Nullable`, `@NonNull` |
| Spring | `org.springframework.lang.@Nullable`, `@NonNull` |
| Eclipse | `org.eclipse.jdt.annotation.@Nullable`, `@NonNull` |
| Lombok | `lombok.@NonNull` |

**Из `Java` в `Kotlin`:**

```java
// Java
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class UserService {
    @NotNull
    public String getName() { return "Alice"; }

    @Nullable
    public String getMiddleName() { return null; }

    public String getNickname() { return "bob"; } // без аннотации
}
```

```kotlin
// Kotlin
val name: String = userService.name           // OK, компилятор знает – non-null
val middle: String? = userService.middleName  // OK, компилятор знает – nullable
val nick = userService.nickname               // String! – platform type
```

**Из `Kotlin` в `Java`:** обратное направление работает автоматически – компилятор Kotlin отражает nullability обычных публичных ссылочных параметров и возвращаемых значений JVM-аннотациями. Поэтому `Java`-IDE (IntelliJ, Eclipse) подсвечивают передачу `null` в `Kotlin`-метод с non-null параметром ещё до запуска.

**Строгий режим (`-Xjsr305=strict`).** В примере `Directory().find(null)` даёт предупреждение при `warn` и ошибку при `strict`. `@ParametersAreNonnullByDefault` охватывает параметры, поэтому `nickname()` остаётся платформенным. Встроенные `javax.annotation.Nonnull`, `Nullable` и `CheckForNull` действуют независимо от этого флага. Для миграционных и отдельно настроенных аннотаций действуют их режимы. JSpecify регулируется отдельно.

<a id="q8"></a>

## Q8. Как в `Kotlin` объявить API, чтобы из `Java` были видны корректные nullability-контракты?
8
```kotlin
// User.kt, Kotlin/JVM 2.4.10, проверки параметров включены.
fun process(name: String): String = name.uppercase()
fun normalize(name: String?): String? = name?.trim()
// Обычный javac без анализатора nullability. Java вызывает UserKt.process(null).
```

Хорошая новость: специально делать почти ничего не нужно – `Kotlin`-компилятор сам кодирует контракт nullability в байткоде из обычных типов `Kotlin`:

- Параметр `name: String` → `@NotNull String name` в байткоде
- Параметр `name: String?` → `@Nullable String name` в байткоде
- Возвращаемый тип `String` → `@NotNull String`. Аннотация сама по себе не проверяет результат в JVM.

Контракт не только декларативный, но и защищён в runtime: если `Java`-код передаст `null` в non-null параметр, `Kotlin` выбросит `NullPointerException` **прямо на входе в метод**, а не отложенно при первом разыменовании (до Kotlin 1.4 бросался `IllegalArgumentException`). Для публичного метода из примера проверка вставляется при обычной компиляции Kotlin/JVM. Обычный `javac` пропускает такой вызов, а анализатор nullability может предупредить ещё до запуска.


```java
// Java – при вызове process(null) немедленно выбросит:
// NullPointerException: Parameter specified as non-null is null
UserKt.process(null);
```

**Рекомендация:** для публичных `Kotlin`-библиотек контракт nullability всё равно стоит документировать словами – старые или нестандартные `Java`-IDE могут не показать предупреждение по байткодной аннотации, и `Java`-клиент узнает о non-null только в виде падения в runtime.

<a id="q9"></a>

## Q9. Для чего нужна аннотация `@JvmName` и когда её использовать?
9
```kotlin
// Filters.kt. Нужно сохранить имя filter в Kotlin
// и предоставить Java-клиенту два различимых статических метода.
fun filter(list: List<String>): List<String> = list
fun filter(list: List<Int>): List<Int> = list
```

`@JvmName` переопределяет имя, под которым элемент попадает в байткод (а значит – видится из `Java`), не меняя его имени в `Kotlin`. Применяется в четырёх типовых ситуациях: дать читаемое имя классу-обёртке, развести конфликт после type erasure, поправить имя геттера и собрать функции из разных файлов в один класс.

**1. Переименование файлового класса** – для top-level функций (по умолчанию был бы `DatesKt`):

```kotlin
@file:JvmName("Dates")
package com.example

import java.time.LocalDate

fun parseDate(s: String): LocalDate = LocalDate.parse(s)
```

```java
LocalDate d = Dates.parseDate("2026-01-01"); // вместо DatesKt
```

**2. Разрешение конфликтов** – type erasure стирает дженерик-параметры, и `filter(List<String>)` и `filter(List<Int>)` превращаются в одинаковую сигнатуру `filter(List)`. `@JvmName` даёт им разные имена в байткоде:

```kotlin
// Без @JvmName оба объявления претендуют на filter(List) после стирания.
@JvmName("filterStrings")
fun filter(list: List<String>): List<String> = list.filter { it.isNotEmpty() }

@JvmName("filterInts")
fun filter(list: List<Int>): List<Int> = list.filter { it > 0 }
```

**3. Переименование accessor.** Например, Java API уже ждёт метод `isReady()`, а Kotlin-свойство называется `ready`:

```kotlin
@get:JvmName("isReady")
val ready: Boolean = true
// По умолчанию геттер назывался бы getReady().
```

**4. `@file:JvmMultifileClass`** – объединение top-level функций из разных файлов в один `Java`-класс:

```kotlin
// file1.kt
@file:JvmName("Utils")
@file:JvmMultifileClass

fun foo() {}

// file2.kt
@file:JvmName("Utils")
@file:JvmMultifileClass

fun bar() {}
```

```java
Utils.foo(); // оба метода в одном классе
Utils.bar();
```

<a id="q10"></a>

## Q10. Зачем нужна аннотация `@JvmSynthetic`?
10
```kotlin
// Сравните вызов KotlinDsl().configure {} из Kotlin
// и new KotlinDsl().configure(() -> kotlin.Unit.INSTANCE) из Java.
class KotlinDsl {
    @JvmSynthetic
    fun configure(block: () -> Unit) = block()
}
```

`@JvmSynthetic` ставит флаг `ACC_SYNTHETIC` на выбранном JVM-элементе. Обычный Java-исходник не видит `configure`, а Kotlin может вызвать функцию с лямбдой. Метод остаётся в class file. Уже скомпилированные клиенты по-прежнему могут его вызвать при сохранённом JVM-дескрипторе.

Основные случаи использования:

1. **Скрытие служебных API** – когда функция имеет смысл только для `Kotlin`-потребителей:

```kotlin
class KotlinDsl {
    @JvmSynthetic
    fun configure(block: () -> Unit) = block()
}
```

2. **DSL-builders** – чтобы `Java`-разработчики не видели extension-функции и лямбда-ориентированные методы, которые не имеют смысла без `Kotlin`-синтаксиса.

3. **Предотвращение случайного использования** служебных методов, сгенерированных для `inline`-классов или `operator`-функций.

> **Чем отличается от `internal`:** `internal` ограничивает доступ на уровне Kotlin-модуля. На JVM некоторые такие члены остаются публичными с изменённым именем. Это зависит от вида объявления. `@JvmSynthetic` скрывает элемент от обычного вызова в Java-исходнике; в байткоде он остаётся и может быть виден через reflection.

<a id="q11"></a>

## Q11. Что даёт `@Throws(IOException::class)` Java-клиенту Kotlin-функции?
11
```text
// Config.kt, Kotlin/JVM. Сравните компиляцию с @Throws и без неё.
@Throws(java.io.IOException::class)
fun readConfig(): String = throw java.io.IOException("fixture")

// Java 21, в try только указанный вызов.
try {
    ConfigKt.readConfig();
} catch (java.io.IOException e) {
    System.out.println(e.getMessage());
}
```

`@Throws(IOException::class)` добавляет `IOException` в атрибут `Exceptions` сгенерированного JVM-метода. С аннотацией Java-клиент ловит исключение из вводной и печатает `fixture`. Без неё `javac` отвергает именно этот `catch`, поскольку вызов внутри `try` не объявляет `IOException` и иных источников такого исключения в блоке нет.

```kotlin
@Throws(IOException::class)
fun readConfig(path: String): Config {
    val file = File(path)
    if (!file.exists()) throw IOException("File not found: $path")
    return parseConfig(file.readText())
}
```

```java
// Java: обработка IOException в вызывающем коде
try {
    Config config = ConfigKt.readConfig("/etc/app.conf");
} catch (IOException e) {
    log.error("Failed to read config", e);
}
```

Без аннотации само исключение всё равно выходит из Kotlin-метода. Java может поймать его более широким `catch (Exception e)`, либо через Java-адаптер с явным `throws IOException`. Подробнее об обработке ошибок – в [вопросах по исключениям Kotlin](kotlin-exceptions-interview.md).

<a id="q12"></a>

## Q12. Что такое SAM-conversion при интеропе `Kotlin` и `Java`?
12
```text
// Java, единственная перегрузка.
public static void runTask(Runnable task) { task.run(); }

// Kotlin вызывает этот Java-метод и передаёт лямбду.
Tasks.runTask { println("task") }
```

При SAM-конверсии Kotlin использует ожидаемый функциональный интерфейс как целевой тип лямбды. В примере целевой тип `Runnable`, тело лямбды реализует `run()`, вызов печатает `task`.

```kotlin
// Вместо анонимного объекта:
executor.submit(object : Runnable {
    override fun run() {
        println("Running")
    }
})

// SAM-conversion – лямбда:
executor.execute { println("Running") }

// Ещё примеры:
list.sortWith(Comparator { a, b -> a.length - b.length })
button.setOnClickListener { view -> handleClick(view) }
```

```mermaid
graph LR
    A["Kotlin: передаётся лямбда"] --> B["Java: runTask(Runnable task)"]
    B --> C["Тело Java-метода: task.run()"]
```

**Важные нюансы:**

1. Исторически SAM-conversion работал только для **`Java`-интерфейсов**. Для `Kotlin`-интерфейса (до `Kotlin` 1.4) лямбду подставить было нельзя – приходилось писать `object : Interface { }`.

2. С `Kotlin` 1.4 SAM-conversion работает и для `Kotlin`-интерфейса, но только если тот объявлен как `fun interface` (см. Q13).

3. Если перегрузки неоднозначны (несколько SAM-типов подходят), укажите тип явно, обернув лямбду в имя интерфейса:
```kotlin
// Явный SAM-тип при неоднозначности
executor.submit(Runnable { println("task") })
```

4. **Подводный камень:** два отдельно записанных лямбда-выражения не гарантируют одну и ту же ссылку на SAM-объект. Для `addListener`/`removeListener` сохраните переданный экземпляр и используйте его повторно. Не делайте вывод о числе аллокаций без проверки конкретной реализации.

<a id="q13"></a>

## Q13. Чем отличается `fun interface` в `Kotlin` от `Java` SAM-интерфейса?
13
```kotlin
// Kotlin 1.4+. В обоих интерфейсах ровно один метод.
fun interface Transformer { fun apply(input: String): String }
interface PlainTransformer { fun apply(input: String): String }
// Как меняется возможность передать лямбду из Kotlin и из Java 21?
```

`fun interface` – это `Kotlin`-способ явно объявить SAM-интерфейс (один абстрактный метод), для которого разрешена SAM-conversion. Появился в `Kotlin` 1.4. Ключевое отличие от `Java`: Java сама определяет, является ли интерфейс функциональным. `@FunctionalInterface` позволяет проверить намерение компилятором, а в `Kotlin` это надо включить вручную словом `fun`:

```kotlin
// Kotlin: fun interface
fun interface Transformer<T, R> {
    fun transform(input: T): R
}

// SAM-conversion работает:
val upper: Transformer<String, String> = Transformer { it.uppercase() }
```

| Аспект | Java SAM-интерфейс | Kotlin `fun interface` |
|---|---|---|
| Лямбда в Kotlin | Поддерживается для Java SAM | Поддерживается начиная с Kotlin 1.4 |
| Лямбда в Java | Поддерживается для Java SAM | Поддерживается, если сгенерированный JVM-интерфейс функционален по правилам Java |
| Объявление интерфейса | `@FunctionalInterface` просит компилятор проверить контракт | Ключевое слово `fun` включает SAM-конверсию в Kotlin |
| Несколько независимых абстрактных контрактов | Интерфейс перестаёт быть функциональным | Компилятор Kotlin отклоняет такой `fun interface` |

В примере Kotlin может создать `Transformer` лямбдой. Для `PlainTransformer` в Kotlin нужен, например, `object : PlainTransformer { override fun apply(input: String) = input.uppercase() }`. Java видит оба интерфейса с одним абстрактным методом и принимает лямбду для обоих.

По JLS §9.8 Java исключает `sealed`-интерфейсы и отбрасывает при проверке абстрактные методы с той же сигнатурой, что у публичного экземплярного метода `Object`. Среди оставшихся абстрактных методов должен быть метод, чья сигнатура является подсигнатурой сигнатур всех этих методов и чей тип результата подставим вместо их типов результата. Поэтому декларации одного контракта, унаследованные от нескольких интерфейсов, могут вместе образовать SAM. Например, интерфейс Java с `void run()` и `boolean equals(Object other)` подходит для лямбды, поскольку `equals` исключается из проверки.

Проверь отдельно, как на Java-клиента влияет реализация метода в Kotlin. Скомпилируй этот интерфейс в двух каталогах Kotlin/JVM 2.4.10 с `-jvm-target 17`. В первом прогони `-jvm-default=enable`, во втором `-jvm-default=disable`.

```kotlin
fun interface WithDefault {
    fun run(): String
    fun label(): String = "task"
}
```

Для каждого каталога посмотри `javap` и попробуй собрать Java-клиента с `javac --release 21`.

```java
class Client {
    WithDefault task = () -> "ok";
}
```

С `enable` метод `label()` имеет JVM-реализацию по умолчанию, и Java-лямбда компилируется. С `disable` реализация попадает в `WithDefault.DefaultImpls`, а сам `label()` остаётся абстрактным методом интерфейса. У Java-клиента тогда два независимых абстрактных контракта, и та же лямбда отвергается.

[JLS 21 §9.8](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.8) · [Генерация JVM default-методов в Kotlin](https://kotlinlang.org/docs/interfaces.html#jvm-default-method-generation-for-interface-functions)

<a id="q14"></a>

## Q14. Как связаны `out`/`in` Kotlin и `? extends`/`? super` Java?
14
```kotlin
open class Animal
class Dog : Animal()
interface Source<out T> { fun read(): T }
interface Sink<in T> { fun write(value: T) }
fun connect(source: Source<Animal>, sink: Sink<Animal>) {}
// Java-клиент имеет Source<Dog> и Sink<Object>. Подойдут ли они для connect?
```

`out T` разрешает отдавать `T` (producer), а `in T` – принимать `T` (consumer). По смыслу это соответствует Java `? extends T` и `? super T`. Kotlin задаёт вариантность при объявлении типа и поддерживает проекции в месте использования; Java wildcard указывает в месте использования.

Это соответствие описывает безопасность типов, а не обещает буквальный wildcard в каждой JVM-сигнатуре. Компилятор учитывает позицию типа и может убрать избыточный wildcard для конкретного `final`-типа. Для Java API проверяйте сгенерированную сигнатуру, особенно если её читает DI или reflection. В примере `javap` показывает `connect(Source<? extends Animal>, Sink<? super Animal>)`. Оба аргумента допустимы. Источник выдаёт `Dog`, который можно читать как `Animal`, а приёмник `Object` умеет принимать `Animal`. `@JvmSuppressWildcards` и `@JvmWildcard` управляют представлением сигнатур (Q15).

Star projection позволяет работать с неизвестным аргументом типа в пределах безопасных операций. У `Source<*>` можно прочитать значение как `Any?`. У `Sink<*>` вход проецируется в `Nothing`, поэтому вызвать `write` с конкретным значением, включая `null`, нельзя. Обе функции ниже принимают в Java типы с `?`, что проверено по сигнатурам именно этого примера.

```kotlin
fun peek(source: Source<*>): Any? = source.read()
fun inspect(sink: Sink<*>): String = sink.toString()
```

[Star projections в Kotlin](https://kotlinlang.org/docs/generics.html#star-projections).

<a id="q15"></a>

## Q15. Когда нужны аннотации `@JvmSuppressWildcards` и `@JvmWildcard`?
15
```kotlin
// Kotlin/JVM 2.4.10, без дополнительных настроек wildcard.
interface Handler
class Dispatcher(private val handlers: List<Handler>)
fun available(): List<Handler> = emptyList()
// Java-клиенту нужен List<Handler> в конструкторе.
// Отдельно нужно объявить возвращаемый тип available с wildcard.
```

Для Kotlin/JVM 2.4.10 пример по умолчанию даёт конструктор с `List<? extends Handler>` и метод с результатом `List<Handler>`. На аргументе типа используйте `List<@JvmSuppressWildcards Handler>`, чтобы получить точный тип конструктора, и `List<@JvmWildcard Handler>` в возвращаемом типе, чтобы получить `List<? extends Handler>`.

**`@JvmSuppressWildcards`** – убирает автоматический wildcard, оставляя точный тип:

```kotlin
// Kotlin: обработчики приходят параметром конструктора
class DefaultDispatcher(private val handlers: List<Handler>)

// Java видит конструктор: DefaultDispatcher(List<? extends Handler> handlers) – лишний wildcard
// С аннотацией:
class Dispatcher(private val handlers: List<@JvmSuppressWildcards Handler>)
// Java видит: Dispatcher(List<Handler> handlers) – точный тип
```

Когда это спасает:
- в DI-контейнере, который использует точное совпадение ключей, `List<? extends Foo>` и `List<Foo>` могут быть разными ключами
- библиотечные API, где один wildcard тянет за собой каскад wildcards по всему `Java`-коду клиента

**`@JvmWildcard`** – обратная аннотация: добавляет wildcard там, где `Kotlin` по умолчанию его не ставит:

```kotlin
fun available(): List<@JvmWildcard Handler> = emptyList()
// Java видит: List<? extends Handler> available()
```

Используется реже – в основном для совместимости с `Java`-API, ожидающими wildcard-типы.

У `suspend` исходный тип результата оказывается внутри параметра `Continuation`. Внешний wildcard описывает аргумент `Continuation`. Внутренний описывает аргумент `List`. Позиция аннотации определяет, какой из них меняется.

```kotlin
suspend fun normal(): List<Handler> = emptyList()
suspend fun exactElement(): List<@JvmSuppressWildcards Handler> = emptyList()

@JvmSuppressWildcards
suspend fun exactContinuation(): List<Handler> = emptyList()
```

```java
Object normal(Continuation<? super List<? extends Handler>> completion);
Object exactElement(Continuation<? super List<Handler>> completion);
Object exactContinuation(Continuation<List<Handler>> completion);
```

Retrofit 3.0.0 при определении типа ответа берёт нижнюю границу внешнего `? super` или использует точный аргумент `Continuation`. В первом объявлении до следующего этапа дойдёт `List<? extends Handler>`. Во втором и третьем дойдёт `List<Handler>`. Если конкретный адаптер или конвертер отвергает вложенный wildcard, проверяйте именно его требования и фактическую JVM-сигнатуру метода. [Retrofit 3.0.0, извлечение типа ответа](https://github.com/square/retrofit/blob/3.0.0/retrofit/src/main/java/retrofit2/HttpServiceMethod.java#L42-L49). [Реализация getParameterLowerBound](https://github.com/square/retrofit/blob/3.0.0/retrofit/src/main/java/retrofit2/Utils.java#L315-L321).

<a id="q16"></a>

## Q16. Как работает интероп коллекций между `Kotlin` и `Java`?
16
```text
// Kotlin, файл Names.kt. Обе функции возвращают одну и ту же коллекцию.
private val backing = arrayListOf("Ada")
fun readOnly(): List<String> = backing
fun mutable(): MutableList<String> = backing

// Java
NamesKt.readOnly().add("Lin");
System.out.println(NamesKt.mutable());
```

В исходнике Kotlin `List<T>` задаёт API для чтения, а `MutableList<T>` добавляет операции изменения. На JVM оба типа отображаются на `java.util.List`, поэтому Java видит у обеих функций из вводной возвращаемый тип `List<String>`. Для `Set` и `Map` действует такое же отображение соответствующих пар типов на интерфейсы `java.util`.

```mermaid
graph TD
    A["readOnly()"] --> C["Общая коллекция backing"]
    B["mutable()"] --> C
    style A fill:#e8f5e9
    style B fill:#ffebee
    style C fill:#e3f2fd
```

В примере из вводной оба метода возвращают один `ArrayList`. Поэтому добавление через Java работает, а второй вызов показывает `[Ada, Lin]`.

**Из `Java` в `Kotlin`:**

- `java.util.List` → `(Mutable)List<T!>!` – platform type, `Kotlin` не знает, mutable она или нет
- Разработчик сам решает: принять как `List<String>` (read-only) или `MutableList<String>`
- Если принять изменяемую Java-коллекцию как `List`, другая ссылка всё ещё может изменить её содержимое

**Из `Kotlin` в `Java`:**

- `listOf(1, 2, 3)` возвращает read-only API, но из `Java` это `java.util.List`; результат мутации зависит от конкретной реализации, неизменяемость этим типом не гарантируется
- `mutableListOf(1, 2, 3)` – из `Java` мутация работает нормально

```kotlin
// Kotlin. java.util.List.of требует Java 9+.
fun getNames(): List<String> = java.util.List.of("Alice", "Bob")
fun getMutableNames(): MutableList<String> = mutableListOf("Alice", "Bob")
```

```java
// Java, функции объявлены в My.kt
List<String> names = MyKt.getNames();
names.add("Charlie");        // UnsupportedOperationException!

List<String> mutable = MyKt.getMutableNames();
mutable.add("Charlie");      // OK
```

Проверка `is MutableList<*>` в Kotlin/JVM учитывает тип объекта и маркерные интерфейсы Kotlin. Она определяет возможность приведения к этому типу. Поддержка конкретной операции, например `add`, зависит от реализации списка. На Kotlin/JVM 2.4.10 и JDK 21 это видно в трёх наблюдениях.

```kotlin
fun main() {
    val kotlinEmpty: Any = emptyList<String>()
    val javaNames = java.util.List.of("Ada")
    val javaValue: Any = javaNames

    println(kotlinEmpty is MutableList<*>) // false
    println(javaValue is MutableList<*>)   // true
    javaNames.add("Lin")                   // UnsupportedOperationException
}
```

> **Частая ошибка на собеседованиях.** Тип `List<T>` в Kotlin ограничивает операции через конкретную ссылку. Другие ссылки на тот же объект могут менять его, как в примере с `backing`. Положительная проверка `is MutableList<*>` сама по себе ничего не обещает о результате `add`. Подробнее в [вопросах по коллекциям Kotlin](kotlin-collections-interview.md).

[Отображение Java-типов в Kotlin](https://kotlinlang.org/docs/java-interop.html#mapped-types) · [Проверка Kotlin/JVM 2.4.10](https://github.com/JetBrains/kotlin/blob/v2.4.10/libraries/stdlib/jvm/runtime/kotlin/jvm/internal/TypeIntrinsics.java) · [Контракт Java 21 List.of](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#unmodifiable)

<a id="q17"></a>

## Q17. Чем `Stream` и `Sequence` отличаются по повторному обходу и параллелизму?
17
```kotlin
// Java 21 и Kotlin/JVM. Для каждой пары вызовов используется тот же объект.
val values = listOf(1, 2, 3)
val sequence = values.asSequence().map { it * it }
val stream = values.stream().map { it * it }
// Что будет при двух toList() на каждом объекте?
```

Поток Java рассчитан на одно потребление. На OpenJDK 21 второй `toList()` на том же потоке из примера выбрасывает `IllegalStateException`. Последовательность из списка допускает повторный обход, поэтому оба её вызова возвращают `[1, 4, 9]`. Источник с одним проходом, например `iterator.asSequence()`, меняет этот вывод.

| Аспект | `Java Streams` | `Kotlin Sequences` |
|---|---|---|
| Повторное использование | Контракт допускает только одно потребление | Обычно да; отдельные Sequence ограничены одним проходом |
| Параллелизм | `parallelStream()` из коробки | Нет встроенного параллелизма |
| API | `filter`, `map`, `reduce`, `collect` | `filter`, `map`, `fold`, `toList` |
| Null-элементы | Зависит от источника и операции, например `findFirst()` не возвращает выбранный `null` | Допускает |
| Интеграция с коллекциями | `stream()` / `collect(Collectors...)` | `asSequence()` / `toList()` |
| Примитивные специализации | `IntStream`, `LongStream`, `DoubleStream` | Нет (автобоксинг) |

```kotlin
// Kotlin Sequence
val result = listOf(1, 2, 3, 4, 5)
    .asSequence()
    .filter { it > 2 }
    .map { it * it }
    .toList()

// Java Stream из Kotlin
val result2 = listOf(1, 2, 3, 4, 5)
    .stream()
    .filter { it > 2 }
    .map { it * it }
    .collect(Collectors.toList())
```

**Когда использовать что:**
- В чисто `Kotlin`-коде: `Sequence` – идиоматичен для ленивой обработки; возможность повторного обхода зависит от источника
- Параллельная обработка больших данных: `Java Streams` с `parallelStream()`
- Взаимодействие с `Java`-API, ожидающим `Stream`: `collection.stream()`
- `Kotlin`-коллекции уже имеют `filter`/`map`/`flatMap` напрямую (eager); `Sequence` может избежать промежуточных коллекций, а полезность зависит от цепочки и источника

<a id="q18"></a>

## Q18. Какие Java-методы дают обычные Kotlin-свойства `val`, `var` и Boolean `isActive`?
18
```kotlin
// Обычные свойства с backing field, без JVM-аннотаций.
class User {
    val name: String = "Alice"
    var age: Int = 30
    val isActive: Boolean = true
    var isVerified: Boolean = false
}
```

Обычные публичные свойства из примера дают `getName()`, `getAge()`, `setAge(int)`, `isActive()`, `isVerified()` и `setVerified(boolean)`. Правило префикса `is` на стороне Kotlin/JVM действует для любого типа свойства. Интерпретация JavaBeans или конкретного фреймворка может быть уже.


```java
User u = new User();
u.getName();          // "Alice"
u.getAge();           // 30
u.setAge(31);
u.isActive();         // true – не getIsActive()!
u.isVerified();       // false до вызова setVerified(true)
u.setVerified(true);  // не setIsVerified()!
```

**Модификаторы и аннотации, влияющие на видимость:**

| Аннотация / модификатор | Эффект в `Java` |
|---|---|
| `@JvmField` | Публичное поле, без геттера/сеттера |
| `const val` (companion) | `static final` поле, compile-time constant |
| `private` | Публичного accessor нет. Детали генерации зависят от объявления. |
| `internal` | Для члена возможны `public` и изменённое JVM-имя. |
| Публичное `lateinit var` с публичным сеттером | Публичное поле и accessor-методы |

> **Нюанс с `lateinit`:** у `class Profile { lateinit var nickname: String }` Java может прочитать `profile.nickname` напрямую. До инициализации там `null`, а вызов `profile.getNickname()` выбросит `UninitializedPropertyAccessException`. Видимость поля соответствует видимости сеттера.

<a id="q19"></a>

## Q19. Как Java вызывает top-level Kotlin-функцию без аннотаций и с `@file:JvmName`?
19
```kotlin
// MathUtils.kt, пакет com.example. Сравните сборки с этой строкой и без неё.
@file:JvmName("MathUtils")
package com.example
fun factorial(n: Int): Long = if (n <= 1) 1L else n * factorial(n - 1)
```

У `JVM` нет «функций вне класса», поэтому Kotlin создаёт файловый фасад для top-level функций и связанного с top-level свойствами JVM API. Имя класса по умолчанию – имя файла плюс суффикс `Kt` (`MathUtils.kt` → `MathUtilsKt`). Свойства превращаются в статические геттеры:

```kotlin
// файл MathUtils.kt
package com.example

fun factorial(n: Int): Long = if (n <= 1) 1 else n * factorial(n - 1)

val PI_APPROX = 3.14159
```

```java
// Java
long f = com.example.MathUtilsKt.factorial(5);     // 120
double pi = com.example.MathUtilsKt.getPI_APPROX(); // 3.14159
```

Управление именем класса:

```kotlin
@file:JvmName("MathUtils")   // MathUtils.factorial()
```

Объединение из нескольких файлов:

```kotlin
// algebra.kt
@file:JvmName("MathUtils")
@file:JvmMultifileClass
fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

// geometry.kt
@file:JvmName("MathUtils")
@file:JvmMultifileClass
fun areaOfCircle(r: Double): Double = Math.PI * r * r
```

```java
// Один фасадный класс
MathUtils.gcd(12, 8);
MathUtils.areaOfCircle(5.0);
```

<a id="q20"></a>

## Q20. Как открыть Java-клиенту API с Kotlin `value class` в современных версиях?
20
```kotlin
// Kotlin/JVM 2.4.10, без -Xjvm-expose-boxed.
@JvmInline value class UserId(val value: Long)
fun describe(id: UserId): String = "user-${id.value}"
// Java-клиенту нужен вызов с аргументом UserId и публичный конструктор UserId(long).
```

`@JvmInline value class` обычно передаётся на JVM как underlying-тип. Функции с таким параметром получают mangled-имя, чтобы не столкнуться с перегрузкой, принимающей underlying-тип. Поэтому обычный Java-исходник не получает привычный конструктор и метод с простым именем автоматически.

Для Java API есть три осознанных пути: объявить фасад с обычным `Long`/`String`, дать unboxed-методу читаемое имя через `@JvmName` или в Kotlin 2.2+ использовать экспериментальную `@JvmExposeBoxed` с opt-in. В примере пометьте и тип `UserId`, и функцию `describe`. Аннотация на типе открывает boxed-конструктор, на функции добавляет boxed-сигнатуру. Для модуля целиком аналогичный эффект даёт `-Xjvm-expose-boxed`.

```kotlin
@OptIn(ExperimentalStdlibApi::class)
@JvmExposeBoxed
@JvmInline
value class UserId(val value: Long)

@OptIn(ExperimentalStdlibApi::class)
@JvmExposeBoxed
fun describe(id: UserId): String = "user-${id.value}"

fun describeRaw(id: Long): String = describe(UserId(id))
```

Java теперь может вызвать `IdsKt.describe(new UserId(42L))` (если файл называется `Ids.kt`) или `IdsKt.describeRaw(42L)`. Оба вызова возвращают `"user-42"`.

Боксинг возможен и без этих аннотаций, например для nullable, generic или интерфейсной позиции, но это не делает весь API автоматически удобным из Java. Выбирайте Java-представление явно и проверяйте сгенерированную сигнатуру.

<a id="q21"></a>

## Q21. Как предоставить Java-клиенту удобный вызов Kotlin `suspend`-функции?
21
```kotlin
// Kotlin/JVM 2.4.10, kotlinx.coroutines 1.10.2.
// Владелец передаёт CoroutineScope с активным родительским Job и Dispatchers.Default.
// Вызов приходит с обычного Java-потока вне пула этого dispatcher.
// Операция должна оставаться дочерней у этого Job и выполняться на dispatcher scope.
// Верните CompletableFuture<User> без ожидания результата в потоке Java.
// Момент завершения future относительно возврата из адаптера не задан.
data class User(val id: Long)
suspend fun fetchUser(id: Long): User = User(id)
```

Для заданного контракта используйте `scope.future` с настройками по умолчанию и сразу верните `CompletableFuture<User>`. Низкоуровневая Java-сигнатура функции из примера возвращает `Object` и принимает `long` и `Continuation<? super User>`. Результат может прийти напрямую или позже через continuation, если компиляторный протокол вернул маркер `COROUTINE_SUSPENDED`.

```mermaid
graph LR
    A["Java-клиент ожидает CompletableFuture&lt;User&gt;"] --- B["Kotlin: suspend fun fetchUser(id: Long): User"]
    C["Владелец операции передаёт CoroutineScope"] --- B
```

**Способы вызова из `Java`:**

**1. Обёртка с `CompletableFuture`** (если Java API ожидает future):

В `kotlinx.coroutines` 1.7+ `future` доступен в JVM-артефакте `kotlinx-coroutines-core`. В старых версиях для него требовался `kotlinx-coroutines-jdk8`. Для scope из вводной билдер использует его `Job` как родителя и наследует `Dispatchers.Default`. Отмена родителя отменяет дочернюю операцию. Отмена возвращённого future отменяет корутину. Выполнение блокирующего кода внутри неё при этом прерывается только при поддержке отмены этим кодом или адаптером.

```kotlin
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.future.future
import java.util.concurrent.CompletableFuture

// fetchUser и User объявлены как во вводной.

// Адаптер для Java
fun fetchUserAsync(id: Long, scope: CoroutineScope): CompletableFuture<User> =
    scope.future { fetchUser(id) }  // вызывающий соблюдает контракт scope из вводной
```

```java
// Java
// scope передан вызывающему коду владельцем жизненного цикла корутин
CompletableFuture<User> future = UserServiceKt.fetchUserAsync(42L, scope);
future.thenAccept(user -> System.out.println(user.getId()));
```

Сам `CoroutineScope` в сигнатуре не гарантирует ни родительский `Job`, ни нужную диспетчеризацию. Пользовательская реализация scope с `EmptyCoroutineContext` может выполнить операцию без управляемого родителя. С `Dispatchers.Unconfined` синхронная часть тела до первой приостановки может пройти прямо в Java-потоке. Если адаптер сам задаёт dispatcher через `scope.future(Dispatchers.Default)`, передача этого элемента контекста сохраняет исходного родителя. Передавать другой `Job` в контекст билдера для этой задачи нельзя.

Даже при диспетчеризации операция может завершиться до возврата future. Вызовы `get()` и `join()` в Java ждут незавершённый результат. Если внутри адаптера добавится блокирующий I/O, ему нужен рассчитанный на такую работу dispatcher. [Контракт future](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.future/future.html). [Dispatchers.Unconfined](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/-dispatchers/-unconfined.html).

**2. Обёртка с `runBlocking`** (блокирует поток; допустима лишь при явно синхронном контракте):

```kotlin
fun fetchUserBlocking(id: Long): User = runBlocking {
    fetchUser(id)
}
```

**3. Reactor / RxJava адаптеры** (для реактивных проектов):

```kotlin
// kotlinx-coroutines-reactor
fun fetchUserMono(id: Long): Mono<User> = mono {
    fetchUser(id)
}
```

> **Рекомендация:** держать `suspend`-функции внутри `Kotlin`-слоя, а для `Java`-потребителей публиковать адаптеры: `CompletableFuture`, `Mono` или синхронные обёртки. Подробнее – в [вопросах по корутинам Kotlin](kotlin-coroutines-interview.md).

<a id="q22"></a>

## Q22. Как Kotlin выбирает перегрузку Java-метода и что будет при `process(null)` для `String` и `Integer`?
22
```text
// Java, оба ссылочных параметра не аннотированы, default-квалификаторов нет.
public class Api {
    public static String process(String value) { return "String"; }
    public static String process(Integer value) { return "Integer"; }
}

// Kotlin 2.4.10. Что произойдёт при компиляции?
val result = Api.process(null)
```

Kotlin вызывает перегруженные Java-методы по статическим типам аргументов. Если Java объявляет `process(String)` и `process(Integer)`, литерал `null` подходит обоим несвязанным ссылочным типам, поэтому `process(null)` неоднозначен. Выбор можно задать типом выражения, например `Api.process(null as String?)`. В примере это даст `"String"`. С `null as Int?` выбирается `Integer`, поскольку nullable `Int` на JVM представлен ссылочным типом..

Иная ситуация с `process(String)` и `process(Object)`: `String` специфичнее `Object`, так что один только nullable-тип не создаёт неоднозначность. Не советуйте безусловный `as String` для значения, которое может быть `null`: такое приведение само может упасть.

<a id="q23"></a>

## Q23. Как `Kotlin` работает с checked exceptions из `Java`?
23
```text
// Java, FileReader.java
public class FileReader {
    public static String read() throws java.io.IOException {
        throw new java.io.IOException("fixture");
    }
}

// Kotlin, без try/catch. Что произойдёт при компиляции и запуске?
fun readFromKotlin(): String = FileReader.read()
```

Kotlin компилирует вызов `FileReader.read()` без `try/catch`. При запуске `IOException` выходит из `readFromKotlin`, потому что в Java-фикстуре он выбрасывается безусловно. Kotlin сохраняет обработку исключений во время выполнения и не требует объявлять или ловить checked exceptions при компиляции.

```java
// Java
public class FileReader {
    public String read(String path) throws java.io.IOException {
        return java.nio.file.Files.readString(java.nio.file.Path.of(path));
    }
}
```

```kotlin
// Kotlin – IOException не обязательно ловить
val content = fileReader.read("/tmp/data.txt") // OK, компилируется

// Но можно:
try {
    val content = fileReader.read("/tmp/data.txt")
} catch (e: IOException) {
    logger.error("Failed to read", e)
}
```

**В обратную сторону**: `Kotlin`-функции по умолчанию не объявляют `throws` в байткоде. Чтобы `Java`-код мог ловить конкретные checked exceptions, используйте `@Throws` (см. Q11).

Подробнее об обработке ошибок – в [вопросах по исключениям Kotlin](kotlin-exceptions-interview.md).

<a id="q24"></a>

## Q24. Как Java 21 разбирает Kotlin `sealed interface`, скомпилированный с JVM target 17?
24
```text
// Kotlin/JVM 2.4.10, target 17
sealed interface Result {
    data class Success(val value: String) : Result
    data class Failure(val message: String) : Result
}

// javac --release 21, preview выключен, result != null
static String render(Result result) {
    return switch (result) {
        case Result.Success s -> s.getValue();
        case Result.Failure f -> f.getMessage();
    };
}
```

Представление Kotlin `sealed` зависит от целевой JVM. При JVM target 17 Kotlin 2.4.10 записывает в class file `PermittedSubclasses`, поэтому Java 21 видит закрытую иерархию. `javac --release 21` принимает `switch` с обеими ветками без `default`. При `result == null` такой `switch` выбросит `NullPointerException`, если не добавить `case null`.


```java
// Result.Success("ok") проходит по ветке Success и даёт "ok".
// Result.Failure("missing") проходит по ветке Failure и даёт "missing".
```

При JVM target 8 Kotlin по-прежнему проверяет исчерпываемость собственного `when`, хотя Java sealed-атрибут отсутствует. Для Java pattern switch без preview ориентируйтесь на Java 21. Проверяйте сочетание версии Kotlin, `jvmTarget` и версии `javac` перед обещанием exhaustive `switch`.

<a id="q25"></a>

## Q25. Как из `Java` использовать `data class` из `Kotlin`? В частности, как создать копию, изменив одно поле?
25
```kotlin
// Публичный primary constructor. Java-клиент создал new User("Alice", 30)
// и хочет получить новый объект с именем "Bob" и прежним возрастом.
data class User(val name: String, val age: Int)
```

В примере Java вызывает `user.copy("Bob", user.getAge())`. Исходный объект сохраняет имя `"Alice"`. Сгенерированный `copy` принимает оба параметра primary constructor, а аргументы по умолчанию для него доступны на стороне Kotlin.


```java
// Java: доступны все сгенерированные методы
User user = new User("Alice", 30);
user.getName();           // геттер
user.getAge();
user.component1();        // "Alice" – для destructuring
user.component2();        // 30
user.copy("Bob", 30);     // копия с изменённым name
user.toString();          // "User(name=Alice, age=30)"
user.hashCode();
user.equals(new User("Alice", 30));
```

**Подводный камень с `copy()`:** удобство `copy(age = 31)` – это named/default-параметры `Kotlin`, которых в `Java` нет. А `@JvmOverloads` к сгенерированному `copy()` повесить нельзя, поэтому из `Java` приходится передавать **все** параметры primary constructor вручную, повторяя неизменяемые значения:

```java
// Java: нужно передать все параметры
User updated = user.copy("Bob", user.getAge()); // нельзя пропустить age
```

Чтобы упростить, можно добавить builder-паттерн или фабричные методы вручную для `Java`-потребителей.

Копирование поверхностное. Ссылочное свойство из primary constructor по умолчанию остаётся ссылкой на тот же объект. Свойства в теле класса не входят в параметры `copy`.

При добавлении `val city: String = ""` в primary constructor метод `copy(String, int)` сменится на `copy(String, int, String)`. Старый Java-байткод, вызывающий прежний метод, получит `NoSuchMethodError`. Если клиент уже использует отдельный top-level адаптер `withName`, обновлённая библиотека может сохранить именно его JVM-сигнатуру.

```kotlin
// User.kt. Компилируется с обеими версиями User.
fun User.withName(name: String): User = copy(name = name)
```

```java
// Получили User через существующий API, который также сохраняет свой контракт.
User renamed = UserKt.withName(user, "Bob");
```

Совместимость адаптера относится к его вызову. Если Java-клиент напрямую вызывает старый конструктор `User(String, int)`, эту сигнатуру нужно сохранить отдельно.

<a id="q26"></a>

## Q26. Какие практики делают `Kotlin` API удобным для `Java`-клиентов (fluent API без знания про `Companion`)?
26
```kotlin
// Java-клиенту нужна цепочка Client.create().timeout(30).build().
// У Client есть обычный публичный вложенный Builder с timeout(Int) и build().
class Client private constructor() {
    companion object {
        fun create(): Builder = Builder()
    }

    class Builder {
        fun timeout(seconds: Int): Builder {
            require(seconds > 0)
            return this
        }
        fun build(): Client = Client()
    }
}
```

Добавьте `@JvmStatic` к `create()` в `companion object`. Получится вызов `Client.create()`. `timeout(int)` и `build()` остаются обычными методами экземпляра `Builder`, поэтому их можно вызвать цепочкой.

```mermaid
graph LR
    A["Получить Client.Builder"] --> B["Вызвать timeout(30)"]
    B --> C["Вызвать build() и получить Client"]
```

В учебном коде `timeout` проверяет положительность и возвращает текущий builder. Для реальной настройки builder должен сохранить значение и передать его в создаваемый клиент.

**Чек-лист для `Java`-friendly API:**

1. **`@JvmStatic`** на factory-методах и утилитах в `companion object`
2. **`@JvmOverloads`** на функциях и конструкторах с default-параметрами
3. **`@JvmField`** или `const val` для констант
4. **`@JvmName`** для осмысленных имён файловых классов и разрешения конфликтов
5. **`@Throws`** для функций, бросающих checked exceptions
6. **Дать обычный JVM-метод для `reified` API**. Обычная `inline`-функция может быть доступна из Java без инлайнинга.
7. **Избегать `value class` без `Java`-адаптеров** – name mangling делает вызов невозможным
8. **Подбирать типы под контракт Java**. Обычный возврат `Unit` компилируется в `void`, а `Unit` внутри функционального или generic-типа требует отдельной проверки. Для `Pair` и `Result` рассмотрите привычные Java DTO или адаптер.
9. **Документировать nullability** – даже если `Kotlin`-компилятор добавляет аннотации автоматически
10. **Принцип "Kotlin inside, Java-friendly edge"** – внутри модуля писать идиоматичный `Kotlin`, на границе – адаптировать для `Java`

<a id="q27"></a>

## Q27. Как Gradle собирает смешанный Kotlin/Java модуль и нужны ли Java stubs для `javac`?
27
```text
Один Gradle-подпроект с kotlin("jvm") 2.4.10. Оба файла в main.
src/main/kotlin/Names.kt: fun label(): String = Defaults.VALUE
src/main/java/Defaults.java: public class Defaults {
    public static final String VALUE = "fixture";
    public static String label() { return NamesKt.label(); }
}
JPMS и процессоры аннотаций выключены, JVM target согласован.
```

В обычном смешанном JVM-модуле есть отдельные задачи `compileKotlin` и `compileJava`. Kotlin-компилятор может анализировать Java-исходники того же source set. В примере `compileKotlin` использует Java-объявление `Defaults`, а `compileJava` видит уже созданный `NamesKt.class`. Вызов `Defaults.label()` возвращает `"fixture"`. Специальные Java stubs Kotlin-классов для `javac` не нужны. Не путайте это со stubs, которые `kapt` создаёт для Java annotation processors над Kotlin-кодом.

Размещайте Java-исходники в `src/main/java`, Kotlin-исходники в `src/main/kotlin` и согласуйте JVM target связанных задач. Kotlin Gradle plugin проверяет несовпадение их целевых версий. Если включён JPMS, для доступа `javac` к Kotlin output может понадобиться описанный в документации `--patch-module`.

<a id="q28"></a>

## Q28. Как из Kotlin прочитать `x` у Java record `Point(int x, int y)`?
28
```text
// Point.java, Java 17
public record Point(int x, int y) {}

// Kotlin/JVM 2.4.10, target 17
val point = Point(10, 20)
// Как в Kotlin обратиться к компоненту x?
```

Java record стал стабильным в Java 16. Его JVM-accessor называется `x()`, и Kotlin позволяет читать компонент как свойство `point.x`. В обратном направлении `@JvmRecord` формирует из подходящего `data class` Java record. Ссылочный компонент может содержать изменяемый объект.

**Вызов Java `record` из Kotlin:**

```kotlin
// Point объявлен в Point.java, как во вводной.
val point = Point(10, 20)
println(point.x)    // 10 – Kotlin property-синтаксис вызывает x()
println(point.y)    // 20
println(point)      // Point[x=10, y=20] – toString из record
```

**Создание `@JvmRecord` в Kotlin:**

```kotlin
@JvmRecord
data class Coordinates(val latitude: Double, val longitude: Double)

// Компилируется в Java record:
// record Coordinates(double latitude, double longitude) {}

// Из Java:
// Coordinates c = new Coordinates(55.7, 37.6);
// c.latitude()    // accessor без get-префикса
// c.longitude()
```

Класс с `@JvmRecord` наследуется от `java.lang.Record` и получает record-accessors. Сгенерированные для Kotlin `data class` методы остаются. Например, у `Coordinates` есть `latitude()`, `component1()` и `copy(double, double)`. [Java records в Kotlin](https://kotlinlang.org/docs/jvm-records.html).

**Ограничения `@JvmRecord`:**
- Требует JVM target 16+
- Класс должен быть `data class`
- Не может быть `open`, `abstract`, `sealed`
- Все свойства с backing field соответствуют параметрам primary constructor и неизменяемы. Вычисляемые свойства без backing field допустимы.

```kotlin
// build.gradle.kts
kotlin {
    jvmToolchain(17)
}

// Kotlin data class (без @JvmRecord) – не record, геттеры с get-префиксом
data class PlainUserDto(val name: String)  // Java видит: getName()

// С @JvmRecord – настоящий record
@JvmRecord
data class RecordUserDto(val name: String)  // Java видит: name()
```

**Когда использовать `@JvmRecord`:**
- Публичный API, используемый из `Java`-кода, который ожидает `record` (паттерн-матчинг Java 21+)
- Интеграция с фреймворками, работающими специфично с `record` (некоторые JSON-библиотеки)
- В чисто Kotlin-проектах предпочтителен обычный `data class`

<a id="q29"></a>

## Q29. Куда ставить `@Column` в Kotlin JPA entity с field access через `@field:Id`?
29
```kotlin
// Jakarta Persistence 3.2. Нет @Access или унаследованных настроек.
// Требуется связать name со столбцом product_name.
@Entity
open class ProductEntity {
    @field:Id
    open var id: Long = 0
    open var name: String = ""
}
```

JPA выводит default access по размещению mapping-аннотаций в иерархии. В изолированной entity из примера `@field:Id` задаёт field access. Явный `@Access` может переопределить стратегию для класса или отдельного атрибута. Для field access размещайте `@Column` на backing field явно: `@field:Column`. При property access нужна аннотация на геттере.

```kotlin
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id

@Entity
open class ProductEntity {
    @field:Id
    open var id: Long = 0

    @field:Column(name = "product_name")
    open var name: String = ""
}
```

Kotlin-свойство может соответствовать полю, геттеру и параметру конструктора. Use-site target фиксирует нужный JVM-элемент независимо от правил вывода target. Требования JPA к конструктору, классу и сохраняемым членам проверяются отдельно.

<a id="q30"></a>

## Q30. Как безопаснее читать nullable значение из неаннотированного Java API?
30
```text
// Java, нет аннотаций и default-квалификаторов.
public static String getName(long id) { return id == 1 ? "Ada" : null; }

// Kotlin должен вернуть имя в верхнем регистре или "UNKNOWN".
// Для id=2 отсутствие имени является штатным результатом.
```

Примите результат как `String?` и обработайте отсутствие через `?.` и `?:`. Тогда компилятор требует учесть `null` в последующем Kotlin-коде. Так, `val name: String? = Users.getName(id)` и `name?.uppercase() ?: "UNKNOWN"` дают `"ADA"` и `"UNKNOWN"` для `id` 1 и 2 соответственно.

**Типичные ловушки:**

```kotlin
// Java API без аннотаций nullability
val service: UserService = getUserService() // Java-выражение имеет тип UserService!, переменная имеет тип UserService

// Опасно: переменная выведена как platform type
val inferred = service.getName() // платформенный тип, null допускается

// Опасно: platform type в цепочке вызовов
val uncheckedUpper = service.getName().uppercase() // NPE если getName() == null
```

```kotlin
// Альтернатива для того же service: явное присваивание nullable
val name: String? = service.getName()
val upper = name?.uppercase() ?: "UNKNOWN"
```

**Как избежать:**

| Стратегия | Как применять |
|-----------|---------------|
| **Явные типы** | Принять результат как `T?`, если отсутствие допустимо, или явно проверить обязательное значение |
| **Аннотировать Java-код** | Добавить `@NotNull`/`@Nullable` в Java-источник |
| **JSR-305 strict mode** | `-Xjsr305=strict` в kotlinc – нарушения JSR-305-аннотаций (включая default-квалификаторы вроде `@ParametersAreNonnullByDefault`) становятся ошибками компиляции, а не warnings. Типы без аннотаций остаются platform types |
| **Defensive programming** | `requireNotNull()`, `checkNotNull()` на границе Java/Kotlin |
| **Обёртки** | Создавать Kotlin-обёртки над Java API с явными nullability-контрактами |

```kotlin
// -Xjsr305=strict в build.gradle.kts
kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xjsr305=strict")
    }
}

// Для применимых default-квалификаторов включён строгий режим (см. Q7).
// Если пакет помечен @ParametersAreNonnullByDefault, передача null станет ошибкой.
// Но типы без аннотаций по-прежнему platform types:
val name = service.getName() // String! – как и без флага
```

**Рекомендация для фасадного слоя:**

```kotlin
// Kotlin-обёртка над Java API с явными контрактами
class UserServiceAdapter(private val javaService: JavaUserService) {
    fun getName(id: Long): String = // явно non-null
        requireNotNull(javaService.getName(id)) { "Name cannot be null for id=$id" }

    fun getMiddleName(id: Long): String? = // явно nullable
        javaService.getMiddleName(id)
}
```

<a id="q31"></a>

## Q31. Почему Java не может вызвать Kotlin `inline`-функцию с `reified T` и как дать замену?
31
```kotlin
// Types.kt, Kotlin/JVM 2.4.10
inline fun <reified T : Any> accepts(value: Any): Boolean = value is T

// Java должен проверить, является ли значение строкой.
// Нужен API, которому Java-клиент может передать String.class.
```

Обычная `inline`-функция может оставить вызываемый JVM-метод, но Java-вызов не получает инлайнинг. `reified T` требует подстановки конкретного типа в Kotlin call-site, которой Java-исходник не выполняет. Локальный Kotlin/JVM 2.4.10 оставил у такой функции метод в class file с флагом `ACC_SYNTHETIC`; утверждение «inline-метода нет в байткоде» неверно.

Для Java-клиента публикуют обычную функцию с `Class<T>`. В примере `TypesKt.accepts("Ada", String.class)` возвращает `true`, а `TypesKt.accepts(42, String.class)` возвращает `false`:

```kotlin
inline fun <reified T : Any> accepts(value: Any): Boolean = accepts(value, T::class.javaObjectType)
fun <T : Any> accepts(value: Any, type: Class<T>): Boolean = type.isInstance(value)
```

`Class<T>` представляет JVM-класс. Например, `List::class.java` не хранит тип элементов списка. Доступность и имя JVM-метода полезно сверить после компиляции, если API уже опубликован.

<a id="q32"></a>

## Q32. Как JVM target влияет на `PermittedSubclasses` у Kotlin `sealed`?
32
```kotlin
// Одна и та же иерархия, две сборки Kotlin/JVM 2.4.10.
sealed interface Result
class Ok : Result
class Failed : Result
// Сравните JVM target 8 и 17 по javap -v и Class.isSealed() на Java 21.
```

Java sealed-механизм представлен атрибутом `PermittedSubclasses` в class file версии 61 (Java 17). Локальный Kotlin/JVM 2.4.10 при `-jvm-target 17` создал этот атрибут для `sealed interface`; `javap -v` показал `major version: 61` и `PermittedSubclasses`. При target 8 class file имеет major 52, а Java 17-атрибут отсутствует. На Java 21 `Result.class.isSealed()` возвращает `true` для первой сборки и `false` для второй.

Поэтому утверждение «Kotlin sealed всегда выглядит для Java как обычный открытый тип» неверно. Возможность Java проверить `switch` зависит от фактического байткода и версии Java. Обратное направление тоже зависит от версии Kotlin: локальный Kotlin 2.4.10 принял исчерпывающий `when` по Java sealed interface с двумя наследниками без `else`. Для конкретного проекта проверяйте настроенный `jvmTarget` и компилятор.

<a id="q33"></a>

## Q33. Как превратить Java `Optional<String>` в Kotlin `String?` для дальнейшей обработки?
33
```text
// Java API гарантирует ненулевой Optional, но имя для id=2 отсутствует.
public static Optional<String> findName(long id) { return Optional.empty(); }

// Kotlin 1.8+. Нужно получить String?, сохранив отсутствие до последующей обработки.
```

Если Java гарантирует ненулевой `Optional`, используйте `optional.orElse(null)` или `getOrNull()` из `kotlin.jvm.optionals` (Kotlin 1.8+). Пустой `Optional` во вводной становится `null` типа `String?`. Дальше можно применить, например, `name?.trim()`.

**Сравнение подходов:**

| Аспект | `Java Optional<T>` | `Kotlin T?` |
|--------|-------------------|-------------|
| Механизм | Контейнер наличия значения | Nullable-тип и ссылка, которая может быть `null` |
| Представление | Объект. Фактические аллокации зависят от реализации и оптимизации. | Для `String?` отдельный контейнер не нужен. Nullable-примитивы обычно требуют boxing. |
| Вложенность | `Optional<Optional<T>>` – анти-паттерн | Повторный `?` избыточен. `T??` означает тот же nullable-тип, что и `T?`. Kotlin/JVM 2.4.10 принимает запись с предупреждением. |
| Проверка | В runtime (`.isPresent()`) | В compile-time |
| Необработанное отсутствие | `get()` для пустого контейнера бросает `NoSuchElementException` | Прямое разыменование `String?` требует проверки или явной операции вроде `!!` |
| Сериализация | `java.util.Optional` не реализует `Serializable` | Зависит от формата, сериализатора и типа значения |

**Взаимодействие на границе Kotlin/Java:**

```kotlin
// Kotlin получает Optional из Java API
val optional: Optional<String> = javaService.findName(id)

// Способ 1: orElse/orElseGet
val withDefault: String = optional.orElse("default")

// Способ 2: getOrNull() – расширение из kotlin-stdlib (Kotlin 1.8+),
// import kotlin.jvm.optionals.getOrNull
val name: String? = optional.getOrNull()
// или вручную:
val manual: String? = if (optional.isPresent) optional.get() else null

// Способ 3: свой extension, если Kotlin старее 1.8
fun <T> Optional<T>.orNull(): T? = orElse(null)
```

```kotlin
// Kotlin отдаёт в Java API значение, которое может быть null
// Если Java ожидает Optional, нужна обёртка:
fun findUser(id: Long): Optional<User> =
    Optional.ofNullable(repository.findById(id)) // Kotlin nullable → Optional
```

**Рекомендация:** в Kotlin-коде не использовать `Optional` – только nullable типы. На границе с Java предоставлять адаптер:

```kotlin
// Kotlin-внутренности
internal fun findUser(id: Long): User? = repository.findById(id)

// Java-friendly публичный API
// Top-level в Users.kt: UsersKt.findUserOptional(id)
fun findUserOptional(id: Long): Optional<User> =
    Optional.ofNullable(findUser(id))
```

<a id="q34"></a>

## Q34. Почему Kotlin-код в смешанном модуле может не видеть Lombok `builder()` и как исправить?
34
```text
// Java-исходник в том же Gradle source set main.
@lombok.Builder
public class UserRequest {
    private final String email;
}

// Kotlin 2.4.10 в этом же модуле
fun request(): UserRequest = UserRequest.builder().email("ada@example.test").build()
// Lombok настроен для javac. kotlin("plugin.lombok") пока отсутствует.
```

Lombok создаёт члены Java-класса во время Java-компиляции. Если Kotlin-код того же модуля анализируется раньше, вызов `UserRequest.builder()` может быть недоступен компилятору. Один лишь `kapt` не заменяет поддержку Lombok-членов Java-исходника.

Официальный Kotlin Lombok compiler plugin позволяет Kotlin-коду использовать Lombok-декларации Java из того же смешанного модуля. В Gradle подключают `kotlin("plugin.lombok")` и отдельно сохраняют обычную настройку самого Lombok для Java-компиляции. При совместном использовании с `kapt` включите `keepJavacAnnotationProcessors = true`, чтобы Java-процессор Lombok продолжал работать. Плагин поддерживает, в частности, `@Builder`, `@Data`, геттеры и конструкторные аннотации; его поддержка зависит от версии. Если Java-класс уже скомпилирован в отдельном модуле, потребителю Kotlin обычно не нужен этот plugin.

Замена `kapt` на KSP сама по себе проблему Lombok не решает. Не связывайте её с MapStruct автоматически: у процессоров и сгенерированных классов могут быть иные пути компиляции.

<a id="q35"></a>

## Q35. Как работает `companion object` с `@JvmStatic` из `Java`? Как из Java получить `val DEFAULT_TIMEOUT = Duration.ofSeconds(30)` и `const val MAX_ITEMS = 100`?
35
```kotlin
import java.time.Duration

class Order {
    companion object {
        val DEFAULT_TIMEOUT = Duration.ofSeconds(30)
        const val MAX_ITEMS = 100
        @JvmStatic fun create(): Order = Order()
    }
}
```

Java вызывает `Order.create()` через статический метод. `Order.Companion.getDEFAULT_TIMEOUT()` возвращает `Duration` в 30 секунд, а `Order.MAX_ITEMS` даёт публичную константу `100`.

**Подробная механика:**

```kotlin
class Order {
    companion object {
        const val MAX_ITEMS = 100               // всегда static final в Java
        val DEFAULT_TIMEOUT = Duration.ofSeconds(30) // НЕ const → только через Companion

        @JvmField
        val ALLOWED_STATUSES = setOf("PENDING", "CONFIRMED") // статическое поле

        @JvmStatic
        fun create(): Order = Order() // статический метод

        fun validate(order: Order): Boolean = order.javaClass == Order::class.java
    }
}
```

```java
// Java-вызовы:
int max = Order.MAX_ITEMS;                    // const val → static final, всегда
Duration timeout = Order.Companion.getDEFAULT_TIMEOUT(); // без @JvmField
Set<String> statuses = Order.ALLOWED_STATUSES; // @JvmField → статическое поле
Order svc = Order.create();             // @JvmStatic → статический метод
boolean ok = Order.Companion.validate(svc);  // без @JvmStatic
```

`@JvmStatic` на обычном `val` добавляет статический геттер, а не статическое поле. Для поля нужен `@JvmField` (если применим).

**Подводные камни:**

1. **`const val` vs `@JvmField val`**: `const` только для примитивов и `String`, подставляется в compile-time. `@JvmField` открывает backing field подходящего свойства. Например, поле с `Duration` читается во время выполнения.

2. **`internal` в companion**: в JVM у члена может остаться публичный доступ с изменённым именем. Фиксируйте необходимое Java API отдельным публичным объявлением.

3. **Именованный `companion object`**: имя влияет на доступ из `Java`:
```kotlin
class Config {
    companion object Defaults {
        @JvmStatic fun timeout() = 30
    }
}
// Java: Config.Defaults.timeout() (без @JvmStatic)
// Java: Config.timeout() (с @JvmStatic)
```

4. **Наследование**: `companion object` нельзя переопределить в подклассе – только скрыть. Для полиморфного поведения используйте интерфейсы.

<a id="q36"></a>

## Q36. Как extension-функции `Kotlin` выглядят в байткоде? Что вернёт `Java`-вызов `AnimalExtKt.speak(new Dog())` при `fun Animal.speak() = "generic"` и `fun Dog.speak() = "woof"`?
36
```text
// AnimalExt.kt, top-level объявления. У Animal и Dog нет методов speak.
open class Animal
class Dog : Animal()
fun Animal.speak() = "generic"
fun Dog.speak() = "woof"

// Java
Animal animal = new Dog();
AnimalExtKt.speak(new Dog());
AnimalExtKt.speak(animal);
```

Top-level extension-функции из вводной компилируются в статические методы файлового фасада `AnimalExtKt`. Extension receiver становится первым параметром каждой перегрузки: `speak(Animal)` и `speak(Dog)`. Обычная member extension принадлежит классу-владельцу и вызывается через его экземпляр, как в Q5.


Java разрешает статическую перегрузку по compile-time типу выражения. У `new Dog()` тип `Dog`, поэтому `AnimalExtKt.speak(new Dog())` вызовет `speak(Dog)` и вернёт `"woof"`. Если аргумент – переменная `Animal animal = new Dog()`, выберется `speak(Animal)` и вернётся `"generic"`. То же правило статического выбора важно при вызове extension из Kotlin через переменную базового типа.

<a id="q37"></a>

## Q37. Что означает `User?` в методе Kotlin Spring Data репозитория по сравнению с `Optional<User>`?
37
```kotlin
// Spring Data JPA 4.x, kotlin-reflect в classpath.
// Запросы производные, в таблице нет подходящей строки.
interface UserRepository : JpaRepository<User, Long> {
    fun findByEmail(email: String): User?
    fun findByLogin(login: String): java.util.Optional<User>
}
```

Для запроса без совпадений Spring Data JPA возвращает `null` из `findByEmail` и `Optional.empty()` из `findByLogin`. Оба контракта передают отсутствие одной записи. В Kotlin `User?` позволяет использовать `?.` напрямую, а `Optional<User>` нужно распаковать.

```kotlin
// Repository возвращает Optional<User>
interface UserRepository : JpaRepository<User, Long>

// Kotlin-сервис: несколько стилей работы с Optional
@Service
class UserService(private val repo: UserRepository) {

    // Стиль 1: orElseThrow – явное исключение
    fun getUser(id: Long): User =
        repo.findById(id).orElseThrow { EntityNotFoundException("User $id not found") }

    // Стиль 2: orElse с nullable
    fun findUser(id: Long): User? = repo.findById(id).orElse(null)

    // Стиль 3: Kotlin-идиоматичный findById – getOrNull() из kotlin-stdlib (1.8+),
    // import kotlin.jvm.optionals.getOrNull
    fun findUserKotlin(id: Long): User? = repo.findById(id).getOrNull()
}

// До Kotlin 1.8 такого хелпера в stdlib не было – писали свой extension:
fun <T> Optional<T>.orNull(): T? = orElse(null)
```

**`Spring Data` + Kotlin null safety:** Spring Data поддерживает Kotlin nullable-возвращаемые типы в query methods; для runtime-интроспекции Kotlin nullability используется `kotlin-reflect`. Унаследованный `findById` сохраняет Java-сигнатуру с `Optional<User>`. В Kotlin его также можно адаптировать через `findByIdOrNull` из Spring Data Commons:

```kotlin
interface UserRepository : JpaRepository<User, Long> {
    // Kotlin nullable вместо Optional
    fun findByEmail(email: String): User?  // Spring Data понимает Kotlin nullable!

    // Аналогично:
    fun findByName(name: String): User?
}

// Теперь в сервисе:
fun findByEmail(email: String): User? = repo.findByEmail(email)
// Никаких Optional – идиоматичный Kotlin!
```

<a id="q38"></a>

## Q38. Почему Java видит `List<? extends Handler>` в Kotlin-конструкторе и как получить `List<Handler>`?
38
```kotlin
// Kotlin/JVM 2.4.10. DI сравнивает generic-типы буквально.
interface Handler
class Service(val handlers: List<Handler>)
// В контейнере зарегистрирован List<Handler>.
// Требуется сохранить прямой параметр конструктора List<Handler> в Kotlin.
// Java должна видеть в этом параметре точный List<Handler>.
```

`List` в Kotlin ковариантен. Если `Handler` – интерфейс, Kotlin/JVM 2.4.10 для `class Service(val handlers: List<Handler>)` сгенерировал Java-конструктор с `List<? extends Handler>`. DI-инструмент, сопоставляющий generic-типы буквально, может не приравнять его к `List<Handler>`.

```kotlin
interface Handler
class Service(val handlers: List<@JvmSuppressWildcards Handler>)
```

В локальной проверке `javap` показал для такого конструктора `List<Handler>`. Для `final`-типа элемента компилятор может убрать wildcard и без аннотации. Поэтому сначала проверьте реальную JVM-сигнатуру, а затем ставьте `@JvmSuppressWildcards` там, где действительно нужен точный тип. Для пары из вводной wildcard находится на параметре конструктора. У обычного возвращаемого `List<Handler>` правило генерации другое (Q15). Форма зависимости влияет на то, где компилятор ставит wildcard. Сравните отдельный пример на Kotlin/JVM 2.4.10 и `javax.inject:javax.inject:1`:

```kotlin
import javax.inject.Inject
import javax.inject.Provider

interface Handler
class Direct @Inject constructor(val handlers: List<Handler>)
class Wrapped @Inject constructor(val handlers: Provider<List<Handler>>)
class Exact @Inject constructor(val handlers: List<@JvmSuppressWildcards Handler>)
```

```text
Direct(java.util.List<? extends Handler>)
Wrapped(javax.inject.Provider<java.util.List<Handler>>)
Exact(java.util.List<Handler>)
```

Это три JVM-сигнатуры, которые показал `javap`. Для Dagger внешний `Provider<T>` в параметре инъекции разворачивается при вычислении ключа зависимости. При том же qualifier `Wrapped` запрашивает ключ `List<Handler>`, но клиент получает провайдер для отложенного получения списка через `get()`. По условию нужен прямой параметр списка. Его сохраняет `Exact`. [Правила ключей Dagger](https://dagger.dev/semantics/#signatures). [Вариантность Kotlin/JVM](https://kotlinlang.org/docs/java-to-kotlin-interop.html#variant-generics).

## See also

- [Kotlin](kotlin-interview.md)
- [Kotlin Collections](kotlin-collections-interview.md)
- [Kotlin Exceptions](kotlin-exceptions-interview.md)
- [Kotlin Value Classes](kotlin-value-classes-interview.md)
