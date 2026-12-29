---
title: "Вопросы на собеседовании: Сериализация в Kotlin"
description: "Подробный разбор kotlinx.serialization — @Serializable, Json, кастомные сериализаторы, полиморфизм, sealed class, контекстная сериализация, Protobuf/CBOR, интеграция с Ktor, мультиплатформа, сравнение с Gson/Jackson/Moshi"
tags:
  - interview
  - programming-languages
  - kotlin-serialization-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "сериализация в Kotlin"
  - "Kotlin serialization interview"
  - "Kotlin сериализация"
prerequisites: []
next: []
updated: "2026-11-06"
---
# Вопросы на собеседовании: сериализация в `Kotlin`

Подробный разбор `kotlinx.serialization` — `@Serializable`, настройка `Json`, кастомные сериализаторы (`KSerializer`), полиморфная и контекстная сериализация, `sealed class`, бинарные форматы (`Protobuf`, `CBOR`), интеграция с `Ktor`, мультиплатформенная поддержка, сравнение с `Gson`/`Jackson`/`Moshi`.

Примеры фиксируют Kotlin **2.4.10** и kotlinx.serialization **1.11.0**. Код с Java-типами выполняется на JVM. В остальных примерах используется общий API, если не указана другая платформа. Для экспериментальных API в фрагментах подразумевается opt-in в файле или модуле.

## Полезные ссылки

### Официальная документация

- [kotlinx.serialization на GitHub](https://github.com/Kotlin/kotlinx.serialization) — исходный код и документация
- [Kotlin Serialization Guide](https://kotlinlang.org/docs/serialization.html) — официальное руководство
- [JSON serialization guide](https://github.com/Kotlin/kotlinx.serialization/blob/v1.11.0/docs/json.md) – детали работы с JSON
- [Polymorphism guide](https://github.com/Kotlin/kotlinx.serialization/blob/v1.11.0/docs/polymorphism.md) – полиморфная сериализация
- [Custom serializers guide](https://github.com/Kotlin/kotlinx.serialization/blob/v1.11.0/docs/serializers.md) – кастомные сериализаторы

### Baeldung

- [An Introduction to kotlinx-serialization — Baeldung](https://www.baeldung.com/kotlin/kotlinx-serialization-project) — введение в kotlinx.serialization: @Serializable, Json, форматы
- [Class Inheritance with Kotlinx Serialization — Baeldung](https://www.baeldung.com/kotlin/kotlinx-serialization-inheritance) — полиморфная сериализация иерархий
- [Serialize/Deserialize Kotlin Sealed Class — Baeldung](https://www.baeldung.com/kotlin/sealed-class-serialization) — сериализация sealed-классов
- [Jackson Support for Kotlin — Baeldung](https://www.baeldung.com/kotlin/jackson-kotlin) — использование Jackson с Kotlin через jackson-module-kotlin

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и аннотация `@Serializable`**
- [Q1. Что такое `kotlinx.serialization` и зачем она нужна?](#q1)
- [Q2. Как подключить `kotlinx.serialization` к проекту?](#q2)
- [Q3. Как работает аннотация `@Serializable` и что генерирует компилятор?](#q3)
- [Q4. Какие типы поддерживаются из коробки без кастомных сериализаторов?](#q4)

**Настройка `Json`**
- [Q5. Какие параметры конфигурации `Json` существуют и когда их использовать?](#q5)
- [Q6. Что делает `namingStrategy` и как настроить автоматический snake_case?](#q6)
- [Q7. Как работают `explicitNulls` и `encodeDefaults` и в чём разница?](#q7)

**Аннотации полей**
- [Q8. Как переименовать поле в JSON с помощью `@SerialName`?](#q8)
- [Q9. Как исключить поле из сериализации с помощью `@Transient`?](#q9)
- [Q10. Что делает `@EncodeDefault` и чем отличается от `encodeDefaults` в конфиге?](#q10)
- [Q11. Как использовать `@SerialName` на уровне класса для полиморфизма и обратной совместимости?](#q11)

**Кастомные сериализаторы (`KSerializer`)**
- [Q12. Когда нужен кастомный сериализатор и как реализовать `KSerializer`?](#q12)
- [Q13. Как сериализовать даты, `UUID` и другие типы из `java.time`?](#q13)
- [Q14. Как написать делегирующий сериализатор (surrogate)?](#q14)

**Контекстная сериализация**
- [Q15. Что такое контекстная сериализация (`@Contextual`) и зачем она нужна?](#q15)
- [Q16. Как зарегистрировать контекстный сериализатор в `SerializersModule`?](#q16)

**Полиморфная сериализация и `sealed class`**
- [Q17. Как сериализовать `sealed class` и в чём преимущество перед open-полиморфизмом?](#q17)
- [Q18. Как настроить open-полиморфную сериализацию через `SerializersModule`?](#q18)
- [Q19. Как изменить имя и ключ дискриминатора (`classDiscriminator`)?](#q19)
- [Q20. Как обработать неизвестный подтип при десериализации (default polymorphic)?](#q20)

**`JsonElement` и работа с деревом JSON**
- [Q21. Как работает `JsonElement` и когда использовать `encodeToJsonElement`?](#q21)
- [Q22. Как построить `JsonElement` программно с помощью DSL?](#q22)

**Nullable-поля, optional и generic-классы**
- [Q23. Как сериализовать nullable-поля и optional-значения?](#q23)
- [Q24. Как сериализовать generic-классы (`List`, `Map`, собственные)?](#q24)

**Бинарные форматы: `Protobuf`, `CBOR`, `Properties`**
- [Q25. Какие форматы поддерживает `kotlinx.serialization` кроме `JSON`?](#q25)
- [Q26. Как использовать `Protobuf`-формат и задать номера полей (`@ProtoNumber`)?](#q26)
- [Q27. Как работает `CBOR`-формат и когда его выбирать?](#q27)

**Интеграция с `Ktor`**
- [Q28. Как `kotlinx.serialization` интегрируется с `Ktor`?](#q28)

**Мультиплатформенная сериализация**
- [Q29. Как `kotlinx.serialization` работает в Kotlin Multiplatform проектах?](#q29)

**Сравнение с другими библиотеками**
- [Q30. В чём разница между `kotlinx.serialization` и `Jackson`?](#q30)
- [Q31. Чем `kotlinx.serialization` отличается от `Gson`?](#q31)
- [Q32. Чем `kotlinx.serialization` отличается от `Moshi`?](#q32)
- [Q33. В чём разница между `kotlinx.serialization` и Java Serialization?](#q33)

**Обработка ошибок и лучшие практики**
- [Q34. Какие исключения выбрасывает `kotlinx.serialization` и как их обрабатывать?](#q34)
- [Q35. Какие лучшие практики при использовании `kotlinx.serialization` в продакшене?](#q35)
- [Q36. Что такое `JsonTransformingSerializer` и когда его использовать?](#q36)
- [Q37. Как использовать `kotlinx.serialization` со `Spring Boot`?](#q37)

**Продвинутые темы**
- [Q38. `kotlinx.serialization` vs `Jackson` в `Spring Boot` — настройка и совместимость?](#q38)
- [Q39. Как `@SerialName` используется для миграции схемы?](#q39)
- [Q40. Полиморфная сериализация — `@Polymorphic`, sealed-классы, discriminator?](#q40)
- [Q41. Как реализовать кастомный `KSerializer<T>`?](#q41)
- [Q42. Nullable и default значения при десериализации — поведение и подводные камни?](#q42)
- [Q43. `CBOR` и `Protobuf` форматы в `kotlinx.serialization` — когда применять?](#q43)

---

<a id="q1"></a>

## Q1. Что такое `kotlinx.serialization` и зачем она нужна?

> [!quiz-input]
> ```kotlin
> // Kotlin/JVM и Kotlin/JS, Kotlin 2.4.10, kotlinx.serialization 1.11.0.
> // Один DTO находится в commonMain. Плагин сериализации включён.
> @Serializable
> data class Reading(val value: Int)
>
> val input = Reading(17)
> // Приложения используют Json и Cbor. Кто описывает поля DTO,
> // а кто выбирает их представление в строке или байтах?
> ```

kotlinx.serialization использует встроенные, сгенерированные и явно подключённые сериализаторы. Для обычного класса с @Serializable и подключённым плагином компиляции генерируется реализация KSerializer. Конкретный формат задаётся в точке кодирования.

Именно от этого выбора растут все остальные свойства библиотеки:

- **Проверка модели при компиляции.** Плагин обнаруживает многие случаи отсутствующего сериализатора. Динамический поиск в модуле и проверка входных данных происходят во время выполнения.
- **Без рефлексии** — нет `Class.forName` и доступа к приватным полям через `setAccessible`. Поэтому код работает там, где Java Reflection недоступна: `Kotlin/Native` (iOS) и `Kotlin/JS` (браузер).
- **Нативное понимание Kotlin** — `data class`, `nullable`-типы, `default`-значения и `sealed class` поддержаны прямо в модели компилятора, а не через сторонний модуль-адаптер.
- **Повторное использование модели.** Тот же `@Serializable` сериализуется в `JSON`, `Protobuf`, `CBOR` при условии, что представление поддерживается каждым форматом.
- **Мультиплатформенность** — модели объявляются один раз и работают на `JVM`, `JS`, `Native`, `Wasm`.

Коротко: это инструмент, спроектированный «изнутри Kotlin», тогда как `Jackson`/`Gson` — Java-библиотеки, доученные понимать Kotlin.

```mermaid
graph LR
    A["@Serializable<br/>data class"] --> B["Kotlin Compiler<br/>Plugin"]
    B --> C["Сгенерированный<br/>Serializer"]
    C --> D["Json"]
    C --> E["ProtoBuf"]
    C --> F["CBOR"]
    D --> G["JSON строка"]
    E --> H["Binary protobuf"]
    F --> I["Binary CBOR"]
```

<a id="q2"></a>

## Q2. Как подключить `kotlinx.serialization` к проекту?

```kotlin
// Изолированный модуль Kotlin/JVM, Kotlin 2.4.10.
// Для работы с JSON выбрана версия kotlinx.serialization 1.11.0.
// В build.gradle.kts применён только kotlin("jvm") version "2.4.10".
// Зависимостей и плагинов сериализации из других модулей нет.
// В модели нужно использовать @Serializable, вызывать Reading.serializer()
// и записывать Reading через Json. Как дополнить сборку?
```

Подключение всегда состоит из двух частей, и это любимая ловушка: **плагин компилятора** (генерирует сериализаторы) плюс **runtime-зависимость** нужного формата (содержит сам `Json`/`ProtoBuf` и т.д.). Без плагина аннотация `@Serializable` ничего не сгенерирует; без runtime-артефакта нечем кодировать.

```kotlin
// build.gradle.kts
plugins {
    kotlin("jvm") version "2.4.10"
    kotlin("plugin.serialization") version "2.4.10"
}

dependencies {
    // JSON формат (самый популярный)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")
    
    // Опционально: бинарные форматы
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-protobuf:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-cbor:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-properties:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-hocon:1.11.0") // JVM only
}
```

Два частых промаха:

- **Забыли плагин** – явный вызов Foo.serializer() для обычного класса без плагина не скомпилируется. Через reified API вызов может скомпилироваться и завершиться ошибкой поиска сериализатора в рантайме. Поэтому проверяйте именно наличие строки `kotlin("plugin.serialization")`, а не только зависимость.
- **Рассинхрон версий** – версия плагина обязана совпадать с версией Kotlin (генератор кода – часть компилятора). Версия runtime-артефакта (`1.11.0`) – отдельная и может отличаться.

<a id="q3"></a>

## Q3. Как работает аннотация `@Serializable` и что генерирует компилятор?

`@Serializable` — это команда плагину компилятора: «сгенерируй для этого класса `KSerializer<T>`». Компилятор создаёт (или дополняет уже существующий) companion-объект с методом `serializer()`, который и возвращает этот сериализатор.

```kotlin
// Kotlin 2.4.10, plugin.serialization подключён. У User нет явно написанного companion object.

@Serializable
data class User(val id: Int, val name: String, val email: String? = null)


// Требуется получить сериализатор User и узнать имена его элементов.
```

Сгенерированный сериализатор состоит из двух частей: `SerialDescriptor` (статическое описание полей — имена, типы, аннотации) и методов `serialize`/`deserialize` (логика чтения и записи). Поскольку всё это известно уже при компиляции, получаем:

- **Проверку типов на этапе компиляции** — поле несериализуемого типа не даст собрать проект.
- **Работу без рефлексии** — никаких `Class.forName` и `Field.setAccessible`, поэтому код переносим на Native/JS.
- **Производительность.** Сгенерированный код обходит поля напрямую. Итоговое время зависит также от формата, данных и настроек.

**Где применима.** `@Serializable` вешается на `data class`, обычный `class`, `object`, `enum class`, `sealed class`. В сериализацию входят свойства с backing field, если их не исключили через @Transient. Для сериализуемых свойств нужен сериализатор: примитивы, `String`, другие `@Serializable`-классы или коллекции таких типов.

<a id="q4"></a>

## Q4. Какие типы поддерживаются из коробки без кастомных сериализаторов?

```text
// kotlinx.serialization 1.11.0, стандартный Json, пустой SerializersModule.
// Сравните сериализацию списка строк, nullable Int и java.util.UUID (JVM).
// Для UUID пользовательские и контекстные сериализаторы не подключены.
```

В Kotlin 2.4.10 с kotlinx.serialization 1.11.0 часть типов имеет встроенные сериализаторы, а для приложенческих классов плагин обычно генерирует их по @Serializable. Возможность получить сериализатор и представимость значения в конкретном формате проверяются отдельно.

| Категория | Типы |
|-----------|------|
| Примитивы | `Int`, `Long`, `Double`, `Float`, `Boolean`, `Byte`, `Short`, `Char` |
| Строки | `String` |
| Коллекции | `List<T>`, `Set<T>`, `Map<K, V>` (ограничения на JSON-ключи зависят от конфигурации) |
| Массивы | `ByteArray`, `IntArray` и другие примитивные массивы |
| Nullable | `T?` для любого сериализуемого `T` |
| Enum | `enum class` с `@Serializable` |
| Пары | `Pair<A, B>`, `Triple<A, B, C>` |
| Специальные | `Unit`, `Duration` (с Kotlin 1.7.20+) |

**Типы JVM.** В этой конфигурации для `java.time.*` (`LocalDate`, `Instant`), `java.util.UUID`, `java.util.Date`, `BigDecimal` и `BigInteger` понадобится собственная стратегия. Наличие встроенной поддержки проверяйте по API библиотеки для выбранного типа и платформы. Для JVM-типов можно подключить `KSerializer` или контекстную сериализацию (см. [Q12](#q12), [Q15](#q15)). Мультиплатформенная библиотека `kotlinx-datetime` поставляет готовые сериализаторы для своих типов дат и времени.

Для произвольного значения с объявленным типом `Any` нужно явно задать способ сериализации. У `Nothing` в 1.11.0 есть встроенная стратегия, которая полезна, например, в generic sealed-иерархии. У типа нет значений, поэтому прямое кодирование или декодирование `Nothing` завершится ошибкой. Поле `val value: Nothing? = null` может использовать nullable-стратегию для `null`.

<a id="q5"></a>

## Q5. Какие параметры конфигурации `Json` существуют и когда их использовать?

```kotlin
@Serializable enum class State { NEW, DONE }
@Serializable data class Task(val state: State = State.NEW, val owner: String)

val input = """{"state":"EXPIRED","owner":"Ada","trace":7}"""
val a = Json { ignoreUnknownKeys = true }
val b = Json { ignoreUnknownKeys = true; coerceInputValues = true }
val c = Json { coerceInputValues = true }

fun read(json: Json) = json.decodeFromString<Task>(input)
// Какие из read(a), read(b), read(c) вернут Task?
```

Только b вернёт Task(State.NEW, "Ada"). В a неизвестное значение enum вызывает ошибку. В c разбор завершится ошибкой из-за лишнего ключа trace.

Для JSON настройка неизвестных ключей, отсутствующих значений и значений неподходящего типа действует независимо. В примере токен EXPIRED отсутствует в enum, а trace отсутствует в DTO.

```kotlin
val json = Json {
    // Форматирование
    prettyPrint = true              // отступы и переносы строк
    prettyPrintIndent = "  "        // символ отступа (по умолчанию 4 пробела)
    
    // Обработка неизвестных полей
    ignoreUnknownKeys = true        // не бросать исключение на лишние ключи
    
    // Default-значения
    encodeDefaults = false          // не кодировать поля со значениями по умолчанию
    explicitNulls = true            // кодировать null-поля явно
    
    // Толерантность
    coerceInputValues = true        // ограниченная обработка неизвестного enum и null
    isLenient = true                // разрешить нестрогий JSON (без кавычек на ключах и т.д.)
    
    // Полиморфизм
    classDiscriminator = "type"     // имя поля-дискриминатора (по умолчанию "type")
    
    // Именование
    namingStrategy = JsonNamingStrategy.SnakeCase  // auto snake_case
    
    // Спецзначения
    allowSpecialFloatingPointValues = true  // NaN, Infinity
    allowStructuredMapKeys = true           // структурные ключи Map кодируются плоским массивом [k1,v1,...]
    
    // Enum
    decodeEnumsCaseInsensitive = true       // "success" == "SUCCESS"
    
    // Модуль сериализаторов
    serializersModule = myModule
}
```

**Четыре параметра, которые спрашивают чаще всего**, и зачем каждый:

- `ignoreUnknownKeys` — пережить добавление поля на стороне API без падения клиента (обратная совместимость).
- `encodeDefaults` — управлять размером payload: не гонять по сети поля, равные значениям по умолчанию.
- `coerceInputValues` – устойчивость к мусору во входных данных: явный null в non-null поле с default трактуется как отсутствие. Неизвестное значение enum тоже можно пропустить, если есть default или если тип enum nullable и explicitNulls = false. Для неподходящих значений вне этих правил сохраняется ошибка.
- `classDiscriminator` — имя поля-метки типа при полиморфной сериализации (см. [Q19](#q19)).

<a id="q6"></a>

## Q6. Что делает `namingStrategy` и как настроить автоматический snake_case?

Стратегия именования применяется при записи и чтении JSON. В версии 1.11.0 API JsonNamingStrategy отмечен ExperimentalSerializationApi. SnakeCase преобразует имена свойств по общему правилу.

```kotlin
@OptIn(ExperimentalSerializationApi::class)
fun write(): String {
    val json = Json { namingStrategy = JsonNamingStrategy.SnakeCase }
    return json.encodeToString(UserProfile("Alice", "Smith", "a@example.test"))
}

@Serializable
data class UserProfile(val firstName: String, @SerialName("familyName") val lastName: String,
                       val emailAddress: String)
// Какие ключи будут у write()?
```

Ключи результата write() составят first_name, family_name и email_address. Без стратегии основное имя второго поля осталось бы familyName.

**Совместное применение.** Стратегия преобразует и имя, заданное через `@SerialName`. Если нужен отдельный входной ключ без такого преобразования, проверьте `@JsonNames` и фактический JSON-контракт.

Стратегию можно написать свою — например, для `kebab-case`:

```kotlin
val kebabCase = JsonNamingStrategy { _, _, serialName ->
    serialName.replace(Regex("[A-Z]")) { "-${it.value.lowercase()}" }
}
```

<a id="q7"></a>

## Q7. Как работают `explicitNulls` и `encodeDefaults` и в чём разница?

encodeDefaults сравнивает свойство со значением по умолчанию при записи. explicitNulls управляет записью null и обработкой отсутствующего nullable-поля без default при чтении.

| Параметр | Что контролирует | По умолчанию |
|----------|-----------------|--------------|
| `encodeDefaults` | Поля, значение которых равно default из конструктора | `false` — не кодировать |
| `explicitNulls` | Поля с значением `null` | `true` — кодировать `null` явно |

```kotlin
@Serializable
data class Config(val name: String, val debug: Boolean = false, val tag: String? = null)

val input = Config("app")
val a = Json { encodeDefaults = false; explicitNulls = true }
val b = Json { encodeDefaults = true; explicitNulls = true }
val c = Json { encodeDefaults = true; explicitNulls = false }

// Какие ключи будут у a, b и c после encodeToString(input)?
```

a запишет только name. b запишет name, debug и tag со значением null. c запишет name и debug.

**Для PATCH** одного nullable-свойства недостаточно: после декодирования оно не различает отсутствие ключа и явный `null`. Нужна отдельная модель присутствия поля или разбор входного `JsonObject`. `explicitNulls = false` усиливает неразличимость, потому что опускает `null` при кодировании.

Для nullable-поля с ненулевым default отключение explicitNulls может нарушить round trip. Например, Flag(note = null) для модели Flag(val note: String? = "new") кодируется без note, а читается обратно как Flag(note = "new").

При чтении `explicitNulls = false` также позволяет отсутствующему nullable-полю **без default** стать `null`; если default объявлен, используется он.

<a id="q8"></a>

## Q8. Как переименовать поле в JSON с помощью `@SerialName`?

`@SerialName("имя")` развязывает имя свойства в Kotlin и имя ключа в JSON: на поле — задаёт ключ, на enum-константе — её строковое представление.

```kotlin
// kotlinx.serialization 1.11.0, стандартный Json без стратегии именования. Определите ключи output.

@Serializable
data class ApiResponse(
    @SerialName("status_code") val statusCode: Int,
    @SerialName("error_message") val errorMessage: String? = null,
    @SerialName("data") val payload: List<String> = emptyList()
)

val input = ApiResponse(200, payload = listOf("item1"))
val output = Json.encodeToString(input)
```

Результат содержит status_code и data. error_message опущен, поскольку значение совпало с default null.

Для `enum` — `@SerialName` на каждой константе задаёт представление в JSON:

```kotlin
@Serializable
enum class Status {
    @SerialName("active") ACTIVE,
    @SerialName("inactive") INACTIVE,
    @SerialName("pending_review") PENDING_REVIEW
}
// Сериализуется как "active", "inactive", "pending_review"
```

**Главная ценность** — явное имя в контракте при рефакторинге Kotlin-свойства. При глобальной `JsonNamingStrategy` проверьте итоговое имя: стратегия преобразует и `@SerialName`. Чтобы читать старый и новый JSON-ключ одновременно, добавьте `@JsonNames("old_key")`; запись идёт в основное имя (см. [Q39](#q39)).

<a id="q9"></a>

## Q9. Как исключить поле из сериализации с помощью `@Transient`?

`@Transient` (из пакета `kotlinx.serialization`) полностью убирает поле из сериализации и десериализации — оно перестаёт существовать для библиотеки. Поэтому поле **обязано иметь значение по умолчанию**: при десериализации его неоткуда взять, и компилятор требует fallback.

```kotlin
// kotlinx.serialization 1.11.0; User объявлен в Q3. Сравните Json и Json { ignoreUnknownKeys = true } при чтении ключа cachedUser.

@Serializable
data class Session(
    val id: String,
    val userId: String,
    @Transient val cachedUser: User? = null,
    @Transient val createdAt: Long = System.currentTimeMillis()
)
```

С точки зрения JSON cachedUser отсутствует в дескрипторе. При его появлении во входе строгий Json отклонит неизвестный ключ, а конфигурация ignoreUnknownKeys = true пропустит значение. Свойство получит default null.

**Подводный камень.** Не путайте с `java.beans.Transient` и `kotlin.jvm.Transient` — это другие аннотации из других пакетов; на `kotlinx.serialization` влияет только её собственная `@Transient`. Лишний неверный импорт — и поле всё равно окажется в JSON.

**Граничный случай.** `@Transient` действует в обе стороны сразу. Если нужно поле, которое только читается из JSON, но не пишется (или наоборот), `@Transient` не подойдёт — потребуется кастомный сериализатор.

<a id="q10"></a>

## Q10. Что делает `@EncodeDefault` и чем отличается от `encodeDefaults` в конфиге?

`encodeDefaults` в конфиге `Json` — это решение «по умолчанию для всех полей». `@EncodeDefault` — точечное исключение: аннотация на конкретном свойстве, которая переопределяет глобальную настройку именно для него.

```kotlin
@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class Project(
    val name: String,
    @EncodeDefault(EncodeDefault.Mode.ALWAYS) val version: String = "1.0.0",
    @EncodeDefault(EncodeDefault.Mode.NEVER) val debug: Boolean = false
)

val a = Json { encodeDefaults = true }.encodeToString(Project("app"))
val b = Json { encodeDefaults = false }.encodeToString(Project("app", debug = true))
```

a содержит name и version. b содержит все три ключа, поскольку debug = true отличается от default. Аннотация не меняет чтение. При explicitNulls = false JSON всё равно может опустить nullable-свойство со значением null.

Два режима — это две противоположные «силы»:

| Режим | Поведение |
|-------|-----------|
| `@EncodeDefault(EncodeDefault.Mode.ALWAYS)` | Поле передаётся кодировщику и при совпадении с default, даже при `encodeDefaults = false` |
| `@EncodeDefault(EncodeDefault.Mode.NEVER)` | Поле **никогда** не кодируется (если значение == default), даже при `encodeDefaults = true` |

**Сценарий применения.** В одном классе уживаются поля двух сортов: обязательные для контракта (версия схемы, тип события) и необязательные. Глобально ставят `encodeDefaults = false` ради экономии трафика, а контрактные поля помечают `@EncodeDefault(ALWAYS)` – чтобы в этом JSON они присутствовали и при совпадении с default.

<a id="q11"></a>

## Q11. Как использовать `@SerialName` на уровне класса для полиморфизма и обратной совместимости?

На поле `@SerialName` задаёт имя ключа, а на уровне класса — значение дискриминатора (метки типа) при полиморфной сериализации. Это та строка, по которой при десериализации выбирается конкретный подтип.

```kotlin
// kotlinx.serialization 1.11.0. Сравните encodeToString<Event>(event) и encodeToString(Event.UserCreated("u123")) при одном Json.

@Serializable
sealed class Event {
    @Serializable
    @SerialName("user.created")
    data class UserCreated(val userId: String) : Event()

    @Serializable
    @SerialName("order.placed")
    data class OrderPlaced(val orderId: String, val amount: Double) : Event()
}

val json = Json { classDiscriminator = "event_type" }
val event: Event = Event.UserCreated("u123")
val encoded = json.encodeToString(event)
```

При статическом типе Event результат содержит event_type со значением user.created. При статическом типе Event.UserCreated и стандартном режиме POLYMORPHIC объект содержит только userId.

**Почему это важно.** Без `@SerialName` дискриминатором становится полное имя класса (`com.example.Event.UserCreated`) — оно течёт во внешний контракт, ломается при любом переименовании или переезде пакета и выдаёт внутреннюю структуру кода наружу. Явная короткая метка (`"user.created"`) от этого защищает.

**Обратная совместимость.** При переименовании класса оставляем на нём старую метку `@SerialName("old_name")` — и ранее сохранённый JSON продолжает десериализоваться, хотя класс в коде уже называется иначе.

<a id="q12"></a>

## Q12. Когда нужен кастомный сериализатор и как реализовать `KSerializer`?

`KSerializer<T>` — это ручное описание, как тип превращается в данные и обратно. Берутся за него в трёх ситуациях:

- Тип не помечен `@Serializable` и не поддержан из коробки — например, `LocalDate`, `UUID`, `BigDecimal`.
- Нужно нестандартное представление: дата как `timestamp`-число, enum как число, value-обёртка как голый примитив.
- Нужна валидация при десериализации (проверить диапазон, формат) до создания объекта.

**Из чего состоит.** Интерфейс требует три члена: `descriptor` (как выглядит тип в выходе), `serialize` (объект → данные), `deserialize` (данные → объект).

```kotlin
// JVM, java.time.Instant. Контракт: целое число миллисекунд от эпохи UTC. Вход 1970-01-01T00:00:01.234567Z.

object InstantAsLongSerializer : KSerializer<Instant> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("Instant", PrimitiveKind.LONG)

    override fun serialize(encoder: Encoder, value: Instant) {
        encoder.encodeLong(value.toEpochMilli())
    }

    override fun deserialize(decoder: Decoder): Instant {
        return Instant.ofEpochMilli(decoder.decodeLong())
    }
}
```

Такой Instant запишется числом 1234. Обратное чтение восстановит 1970-01-01T00:00:01.234Z. Субмиллисекундная точность потеряна, а значения вне диапазона Long в миллисекундах не кодируются этим контрактом.

Подключение к полю:

```kotlin
@Serializable
data class Audit(
    val action: String,
    @Serializable(with = InstantAsLongSerializer::class)
    val timestamp: Instant
)
```

**Два способа подключения.** К одному полю — через `@Serializable(with = ...)` (как выше). Ко всем полям типа `Instant` в файле сразу — через файловую аннотацию `@file:UseSerializers(InstantAsLongSerializer::class)`, чтобы не повторять `with =` на каждом поле.

<a id="q13"></a>

## Q13. Как сериализовать даты, `UUID` и другие типы из `java.time`?

Коротко: пишете свой `KSerializer` (обычно через строку ISO-8601). `java.time` (`LocalDate`, `LocalDateTime`, `Instant`, `ZonedDateTime`) и `UUID` не поддержаны из коробки именно потому, что это JVM-only классы, а библиотека мультиплатформенная и не может на них опираться.

```kotlin
@file:UseSerializers(LocalDateSerializer::class, UUIDSerializer::class)

import java.time.LocalDate
import java.util.UUID
import kotlinx.serialization.*
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*
import kotlinx.serialization.json.Json

object LocalDateSerializer : KSerializer<LocalDate> {
    override val descriptor = PrimitiveSerialDescriptor("example.LocalDate", PrimitiveKind.STRING)
    override fun serialize(encoder: Encoder, value: LocalDate) = encoder.encodeString(value.toString())
    override fun deserialize(decoder: Decoder): LocalDate = LocalDate.parse(decoder.decodeString())
}

object UUIDSerializer : KSerializer<UUID> {
    override val descriptor = PrimitiveSerialDescriptor("example.JavaUuid", PrimitiveKind.STRING)
    override fun serialize(encoder: Encoder, value: UUID) = encoder.encodeString(value.toString())
    override fun deserialize(decoder: Decoder): UUID = UUID.fromString(decoder.decodeString())
}

@Serializable
data class Order(val id: UUID, val createdAt: LocalDate, val total: Double)

val input = """{"id":"00000000-0000-0000-0000-000000000001","createdAt":"2026-02-03","total":1.0}"""
val order = Json.decodeFromString<Order>(input)
```

order содержит java.util.UUID с фиксированным входным значением, дату 3 февраля 2026 года и сумму 1.0. При обратной записи id и createdAt остаются строками. Ошибки разбора Java-типов стоит привести к ошибке формата на границе, если контракт вызова этого требует.

**Альтернатива** — контекстная сериализация (`@Contextual`): сериализатор регистрируется один раз в `SerializersModule` и не привязан к файлу. Это удобнее, когда тип даты встречается во многих файлах или его формат должен зависеть от настроек приложения (см. [Q15](#q15)).

**Альтернатива без ручных сериализаторов** – `kotlinx-datetime`. В ветке kotlinx-datetime 0.6.x мультиплатформенные `kotlinx.datetime.Instant`/`LocalDate`/`LocalDateTime` из этой библиотеки идут с готовыми сериализаторами (ISO-8601 по умолчанию), их можно использовать в `@Serializable`-моделях напрямую. На актуальном Kotlin можно использовать kotlin.time.Instant. Для дат и локального времени в KMP часто выгоднее заменить `java.time` на `kotlinx-datetime`, чем поддерживать собственный набор `KSerializer`.

<a id="q14"></a>

## Q14. Как написать делегирующий сериализатор (surrogate)?

Делегирующий сериализатор (**surrogate**) экономит ручной труд: вместо того чтобы вручную описывать `descriptor` и поэлементно кодировать структуру, вы заводите промежуточный `@Serializable`-класс-двойник и сериализуете через него. Всё описание структуры библиотека сгенерирует для двойника сама. Это идеальный приём для сложных типов из чужих библиотек, которые нельзя пометить `@Serializable`:

```kotlin
// JVM, kotlinx.serialization 1.11.0. Свяжите исходные RGB-каналы Color(3, 7, 11) с ключами Json.encodeToString(ColorSerializer, input).

// Тип, который нельзя пометить @Serializable (из внешней библиотеки)
class Color(val red: Int, val green: Int, val blue: Int)

// Surrogate-класс
@Serializable
@SerialName("Color")
private data class ColorSurrogate(val r: Int, val g: Int, val b: Int)

object ColorSerializer : KSerializer<Color> {
    override val descriptor = ColorSurrogate.serializer().descriptor

    override fun serialize(encoder: Encoder, value: Color) {
        encoder.encodeSerializableValue(
            ColorSurrogate.serializer(),
            ColorSurrogate(value.red, value.green, value.blue)
        )
    }

    override fun deserialize(decoder: Decoder): Color {
        val surrogate = decoder.decodeSerializableValue(ColorSurrogate.serializer())
        return Color(surrogate.r, surrogate.g, surrogate.b)
    }
}
```

Для этих каналов стандартный Json запишет {"r":3,"g":7,"b":11}. Обратное чтение через тот же сериализатор восстановит все три канала.

**Плюс подхода.** Не нужно вручную писать `beginStructure`/`endStructure` и собирать `descriptor` по полям — вся структура наследуется от `@Serializable` surrogate-класса. Остаётся лишь два простых маппинга: оригинал → двойник и обратно.

<a id="q15"></a>

## Q15. Что такое контекстная сериализация (`@Contextual`) и зачем она нужна?

Свойство с @Contextual ищет сериализатор в модуле конкретного Encoder или Decoder при выполнении. Поиск идёт по статически объявленному типу. Если встроен fallback для сериализуемого статического типа, он используется при отсутствии записи в модуле.

```kotlin
// JVM, java.time.Instant и java.util.UUID. У Json из первого сервиса есть регистрации обоих типов, у Json.Default модуль пуст. DTO и вход одинаковы.

@Serializable
data class Event(
    val name: String,
    @Contextual val timestamp: Instant,
    @Contextual val id: UUID
)

val input = Event("login", Instant.ofEpochMilli(1234), UUID(0L, 1L))
// Сравните кодирование input с двумя описанными экземплярами Json.
```

Кодирование с зарегистрированными сериализаторами проходит, а Json.Default не находит сериализатор для первого из этих полей.

Зачем это нужно:

- **Разные форматы для разных контекстов** — в одном модуле дата как ISO-строка, в другом как timestamp
- **Библиотечные типы** — класс в shared-модуле не знает, какой формат даты выберет приложение
- **Тестирование** — в тестах можно подставить mock-сериализатор

Без `@Contextual` или явного `@Serializable(with = ...)` поле типа `Instant` вызовет ошибку компиляции, т.к. компилятор не найдёт сериализатор.

<a id="q16"></a>

## Q16. Как зарегистрировать контекстный сериализатор в `SerializersModule`?

`SerializersModule` — реестр сериализаторов, который вы собираете один раз и передаёте в конфиг формата. В нём уживаются два вида записей: `contextual(...)` для `@Contextual`-полей и `polymorphic(...)` для открытых иерархий.

```kotlin
// Kotlin/JVM 2.4.10 с плагином сериализации, kotlinx.serialization 1.11.0, JDK 21.
import java.time.Instant
import kotlinx.serialization.Contextual
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule

object InstantAsLongSerializer : KSerializer<Instant> {
    override val descriptor = PrimitiveSerialDescriptor("Instant", PrimitiveKind.LONG)

    override fun serialize(encoder: Encoder, value: Instant) {
        encoder.encodeLong(value.toEpochMilli())
    }

    override fun deserialize(decoder: Decoder): Instant =
        Instant.ofEpochMilli(decoder.decodeLong())
}

@Serializable
data class AuditRecord(@Contextual val at: Instant)

val module = SerializersModule {
    contextual(Instant::class, InstantAsLongSerializer)
}
val configured = Json { serializersModule = module }

val input = AuditRecord(Instant.parse("1970-01-01T00:00:01.234Z"))
val encoded = configured.encodeToString(input)
val decoded = configured.decodeFromString<AuditRecord>(encoded)
```

При записи и чтении поля с `@Contextual` экземпляр `Json` ищет регистрацию для `java.time.Instant` в своём модуле. Сериализатор из [Q12](#q12) передаёт формату `Long` в миллисекундах от эпохи. Поэтому `encoded` равен `{"at":1234}`, а `decoded` равен `input`. Для открытого полиморфизма в том же модуле используется отдельная регистрация `polymorphic` из [Q18](#q18).

**Композиция.** Непересекающиеся регистрации объединяют оператором `plus`:

```kotlin
val combinedModule = dateModule + uuidModule + polymorphicModule
```

Это и есть ключевой приём для многомодульных приложений: каждый Gradle-модуль отдаёт свой `SerializersModule` с тем, что знает только он, а в точке сборки приложения они объединяются в один. Конфликтующие регистрации требуют явного решения. Для намеренного переопределения используют overwriteWith.

<a id="q17"></a>

## Q17. Как сериализовать `sealed class` и в чём преимущество перед open-полиморфизмом?

В этой sealed-иерархии все конкретные прямые подтипы помечены @Serializable. Плагин включает их в сериализатор базы. Если у sealed-базы есть открытая промежуточная ветка, её конкретные потомки могут потребовать регистрации.

```kotlin
// Kotlin 2.4.10, kotlinx.serialization 1.11.0. Пустой модуль, статический тип ApiResult. Что делает кодирование и последующее чтение в ApiResult?

@Serializable
sealed class ApiResult {
    @Serializable
    @SerialName("success")
    data class Success(val data: String) : ApiResult()

    @Serializable
    @SerialName("error")
    data class Error(val code: Int, val message: String) : ApiResult()
    
    @Serializable
    @SerialName("loading")
    data object Loading : ApiResult()
}

val json = Json
val result: ApiResult = ApiResult.Success("OK")
val encoded = json.encodeToString(result)
```

Получится {"type":"success","data":"OK"}. Декодирование в ApiResult вызовет сериализатор Success. Ручная регистрация для этой иерархии не нужна.

```mermaid
graph TD
    A["sealed class ApiResult"] --> B["Success"]
    A --> C["Error"]
    A --> D["Loading"]
    
    E["Json.Default, статический тип ApiResult"] --> F["Выбранный сериализатор"]
    F -->|"success"| B
    F -->|"error"| C
    F -->|"loading"| D
```

**Преимущества sealed class перед open-полиморфизмом:**

| Sealed class | Open-полиморфизм |
|-------------|-----------------|
| Не нужен `SerializersModule` — подтипы известны компилятору | Нужна ручная регистрация в `SerializersModule` |
| Exhaustive `when` — компилятор проверяет все ветки | Нужна ветка `else` |
| Безопаснее — нельзя добавить подтип из другого модуля | Расширяемо — подтипы из разных модулей |

<a id="q18"></a>

## Q18. Как настроить open-полиморфную сериализацию через `SerializersModule`?

Для открытой иерархии используйте полиморфный сериализатор базы и зарегистрируйте допустимые конкретные подтипы для этой базы. Набор регистраций может собираться из нескольких модулей приложения.

```kotlin
// kotlinx.serialization 1.11.0. Тип в точке кодирования Message. Сравните этот модуль с пустым.

@Serializable
abstract class Message {
    abstract val text: String
}

@Serializable
@SerialName("text_message")
data class TextMessage(override val text: String) : Message()

@Serializable
@SerialName("image_message")
data class ImageMessage(override val text: String, val imageUrl: String) : Message()

val module = SerializersModule {
    polymorphic(Message::class) {
        subclass(TextMessage::class)
        subclass(ImageMessage::class)
    }
}

val json = Json { serializersModule = module }
val msg: Message = ImageMessage("Look!", "https://img.example.com/1.png")
val encoded = json.encodeToString(msg)
```

Зарегистрированный ImageMessage кодируется с type = "image_message". С пустым модулем кодирование через Message завершится ошибкой поиска зарегистрированного подтипа.

Если подтипы добавляются из разных Gradle-модулей, каждый модуль предоставляет свой `SerializersModule`, а в точке сборки они объединяются:

```kotlin
val appModule = coreModule + featureAModule + featureBModule
```

<a id="q19"></a>

## Q19. Как изменить имя и ключ дискриминатора (`classDiscriminator`)?

Дискриминатор — это поле в JSON, по которому при десериализации понимается, какой именно подтип перед нами. По умолчанию его имя — `"type"`. Поменять можно на двух уровнях.

**Глобально** в конфиге `Json` — для всех иерархий сразу:

```kotlin
@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonClassDiscriminator("event_kind")
sealed class DomainEvent {
    @Serializable
    @SerialName("order")
    data class OrderEvent(val orderId: String) : DomainEvent()
}

val json = Json { classDiscriminator = "#class" }
val event: DomainEvent = DomainEvent.OrderEvent("123")
val output = json.encodeToString(event)
// Какой ключ и какое значение метки будут в output?
```

Получится {"event_kind":"order","orderId":"123"}. Аннотация иерархии переопределяет глобальный ключ, а SerialName даёт значение метки.

**Локально** для одной иерархии – через `@JsonClassDiscriminator` (экспериментальна в 1.11.0). Удобно, когда разные семейства событий должны иметь разные имена метки:

```kotlin
@Serializable
@JsonClassDiscriminator("event_kind")
sealed class DomainEvent {
    @Serializable @SerialName("order")
    data class OrderEvent(val orderId: String) : DomainEvent()
}
// → {"event_kind":"order","orderId":"123"}
```

**Подводный камень.** Имя дискриминатора не должно совпадать с именем реального поля ни в одном подтипе – иначе одно и то же место в JSON будет претендовать и на метку типа, и на данные, что приводит к ошибке. Для явно зарегистрированных подтипов несогласованность может обнаружиться уже при создании Json (IllegalArgumentException).

<a id="q20"></a>

## Q20. Как обработать неизвестный подтип при десериализации (default polymorphic)?

По умолчанию неизвестное значение дискриминатора — это `SerializationException`: библиотека не знает, во что десериализовать. Для устойчивости (API завёл новый тип события, а клиент ещё не обновлён) регистрируют **default-сериализатор** — fallback на «неизвестный» подтип:

```kotlin
@Serializable abstract class Event
@Serializable @SerialName("known") data class KnownEvent(val id: Long) : Event()
@Serializable data object UnknownEvent : Event()

val base = SerializersModule {
    polymorphic(Event::class) { subclass(KnownEvent::class) }
}
val extended = base + SerializersModule {
    polymorphic(Event::class) { defaultDeserializer { UnknownEvent.serializer() } }
}
val a = Json { serializersModule = base; ignoreUnknownKeys = true }
val b = Json { serializersModule = extended; ignoreUnknownKeys = true }
val input = """{"type":"future","value":42}"""
// Сравните a.decodeFromString<Event>(input) и b.decodeFromString<Event>(input).
```

a завершится ошибкой неизвестного подтипа, хотя пропускает неизвестные свойства. b вернёт UnknownEvent. Регистрация defaultDeserializer выбирает стратегию чтения и сама по себе не добавляет стратегию записи.

Такой fallback теряет поля нового подтипа. Если их нужно сохранить, разберите вход как `JsonElement` и храните исходное дерево отдельно.

**Альтернатива без дискриминатора** — `JsonContentPolymorphicSerializer`. Он выбирает подтип не по полю-метке, а по самому содержимому JSON (по набору присутствующих ключей):

```kotlin
object EventSerializer : JsonContentPolymorphicSerializer<Event>(Event::class) {
    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<Event> {
        return when {
            "id" in element.jsonObject -> KnownEvent.serializer()
            else -> UnknownEvent.serializer()
        }
    }
}
```

Это полезно для API, которые не используют дискриминатор, а тип определяется по набору полей.

<a id="q21"></a>

## Q21. Как работает `JsonElement` и когда использовать `encodeToJsonElement`?

`JsonElement` — это JSON, разобранный в дерево объектов (аналог DOM для HTML), которым можно манипулировать в коде, не зная заранее его структуру и без `data class`. `encodeToJsonElement` даёт объект → дерево, а `parseToJsonElement` — строку → дерево. Иерархия узлов:

```mermaid
graph TD
    A["JsonElement"] --> B["JsonPrimitive"]
    A --> C["JsonObject"]
    A --> D["JsonArray"]
    B --> E["JsonNull"]
    B --> F["содержит: String, Int, Boolean..."]
    C --> G["Map&lt;String, JsonElement&gt;"]
    D --> H["List&lt;JsonElement&gt;"]
```

```kotlin
@Serializable data class User(val name: String, val age: Int)
val raw = """{"name":"Alice","age":30,"extra":true}"""
val user = User("Alice", 30)

val a = Json.parseToJsonElement(raw)
val b = Json.encodeToJsonElement(user)
val c = JsonObject(b.jsonObject + ("_version" to JsonPrimitive(2)))
// Какие ключи есть в каждом дереве?
```

a содержит name, age и extra. b содержит name и age. c добавляет _version к b. Исходное дерево b при этом не изменилось.

**Когда использовать:**

- Нужно добавить/удалить поля перед отправкой
- Нужно объединить несколько JSON-объектов
- API возвращает динамическую структуру, не описываемую одним типом
- Частичная десериализация: извлечь поддерево, затем десериализовать его в тип

<a id="q22"></a>

## Q22. Как построить `JsonElement` программно с помощью DSL?

Чтобы собрать `JsonElement` руками, не клея строки и не плодя `data class`, есть DSL-билдеры `buildJsonObject` и `buildJsonArray`. Это типобезопасно и читаемо: структура видна прямо в коде.

```kotlin
// kotlinx.serialization 1.11.0. Определите типы узлов roles и address и тип значения zip.

val element = buildJsonObject {
    put("name", "Alice")
    put("age", 30)
    put("active", true)
    putJsonArray("roles") {
        add("admin")
        add("editor")
    }
    putJsonObject("address") {
        put("city", "Moscow")
        put("zip", "101000")
    }
}
val output = Json { prettyPrint = true }.encodeToString(JsonElement.serializer(), element)
```

roles будет JsonArray, address будет JsonObject, а zip будет строковым JsonPrimitive. Ведущие цифры почтового индекса сохраняются.

Для массивов — `buildJsonArray`:

```kotlin
val array = buildJsonArray {
    add(JsonPrimitive(1))
    add(JsonPrimitive(2))
    addJsonObject {
        put("nested", true)
    }
}
```

**Сценарий применения.** Тела запросов в тестах, динамические ответы-обёртки, склейка частей JSON — всё, где заводить отдельный `data class` ради разовой структуры избыточно.

<a id="q23"></a>

## Q23. Как сериализовать nullable-поля и optional-значения?

Nullable и optional – это разные вещи: nullable отвечает на «может ли быть `null`», optional (default-значение) – на «обязателен ли ключ в JSON». У Profile свойство bio допускает null, а age допускает null и имеет default.

```kotlin
@Serializable
data class Profile(val name: String, val bio: String?, val age: Int? = 18)

val strict = Json
val implicit = Json { explicitNulls = false }
val a = """{"name":"Alice"}"""
val b = """{"name":"Alice","bio":null,"age":null}"""
// Что вернёт decodeFromString<Profile> для a и b в этих двух конфигурациях?
```

Для a строгий Json сообщит об отсутствии bio. implicit прочитает bio = null и age = 18. Для b обе конфигурации прочитают bio = null и age = null.

При десериализации:
- Отсутствующий ключ → используется default-значение (если есть)
- Ключ присутствует со значением `null` → `null` (если поле nullable)
- Ключ отсутствует, нет default → `MissingFieldException` при стандартном `explicitNulls = true`; при `false` nullable-поле может стать `null`

Для JSON Merge Patch проверяйте присутствие ключа в JsonObject до типизации. Отсутствие ключа, JsonNull и узел со значением образуют три состояния. Для отдельного API с явным флагом очистки подходит **стратегия PATCH** (отличить «не передано» от «передано null»):

```kotlin
@Serializable
data class PatchUser(
    val name: String? = null,    // null = "не менять"
    // Для "стереть" нужен явный маркер, например:
    val clearAvatar: Boolean = false
)
```

`kotlinx.serialization` не поддерживает `Optional<T>` из Java — для таких сценариев используют `JsonElement` или обёрточные sealed class.

<a id="q24"></a>

## Q24. Как сериализовать generic-классы (`List`, `Map`, собственные)?

Сериализатор generic-класса зависит от сериализаторов его параметров типа. В примере `Page` содержит `List<T>`, поэтому для сериализации списка нужен сериализатор его элементов.

```kotlin
// Kotlin/JVM 2.4.10 с плагином сериализации, kotlinx.serialization 1.11.0.
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class User(val id: Int, val name: String, val email: String? = null)

@Serializable
data class Page<T>(
    val items: List<T>,
    val total: Int,
    val page: Int
)

fun <T> encode(value: T, serializer: KSerializer<T>): String {
    return Json.encodeToString(serializer, value)
}

val page: Page<User> = Page(listOf(User(1, "Alice")), total = 100, page = 1)
val direct = Json.encodeToString(page)
val explicit = encode(page, Page.serializer(User.serializer()))

// Сравните вызовы. Что изменится, если тело encode заменить на
// return Json.encodeToString(value), оставив сигнатуру прежней?
```

У прямого вызова статический тип `Page<User>`. Перегрузка `encodeToString` с `reified`-параметром получает сериализатор для этого типа. Во втором вызове `Page.serializer(User.serializer())` создаёт сериализатор той же модели, а обычная функция `encode` передаёт его перегрузке с явной стратегией записи. Обе строки равны `{"items":[{"id":1,"name":"Alice"}],"total":100,"page":1}`. `Json` по умолчанию пропускает `email`, поскольку его значение совпадает со значением по умолчанию.

Замена тела `encode` на `Json.encodeToString(value)` приводит к ошибке компиляции. Внутри обычной функции статический тип `value` равен `T`, а `T` нельзя передать как `reified`-аргумент. Если обёртка должна сама разрешать сериализатор по типу вызова, её можно объявить как `inline fun <reified T>`. Оба способа подходят для стандартных коллекций и собственных сериализуемых классов, если доступны сериализаторы их конкретных параметров типа.

Для `Map<String, JsonElement>` — динамические поля:

```kotlin
@Serializable
data class FlexibleConfig(
    val name: String,
    val properties: Map<String, JsonElement> = emptyMap()
)
```

Для `Map<K, V>` со структурными ключами, например объектами, нужен `allowStructuredMapKeys = true`. Примитивные ключи поддерживаются без этого флага.

<a id="q25"></a>

## Q25. Какие форматы поддерживает `kotlinx.serialization` кроме `JSON`?

Библиотека поддерживает JSON, бинарные форматы и конфигурации с парами ключ–значение. Один `@Serializable`-класс можно использовать в нескольких форматах, если каждый из них поддерживает представление полей и все задействованные стратегии. Например, `JsonTransformingSerializer` из [Q36](#q36) зависит от JSON, поэтому одной замены `Json` на `Cbor` для такого DTO недостаточно.

| Формат | Артефакт | Статус | Применение |
|--------|----------|--------|------------|
| **JSON** | `kotlinx-serialization-json` | Stable | REST API, конфиги, логи |
| **Protobuf** | `kotlinx-serialization-protobuf` | Experimental | обмен по согласованной схеме |
| **CBOR** | `kotlinx-serialization-cbor` | Experimental | IoT, компактный бинарный формат |
| **Properties** | `kotlinx-serialization-properties` | Experimental | Flat key-value конфиги |
| **HOCON** | `kotlinx-serialization-hocon` | Experimental, JVM only | Typesafe Config, Play Framework |

```kotlin
// kotlinx.serialization 1.11.0, для каждого формата подключён его артефакт. Для Cbor и ProtoBuf включён opt-in. Сопоставьте типы результатов.

@Serializable
data class Sensor(val id: Int, val temperature: Double)

val sensor = Sensor(1, 23.5)

// JSON
val jsonStr = Json.encodeToString(sensor)

// Protobuf
val protobufBytes = ProtoBuf.encodeToByteArray(sensor)

// CBOR
val cborBytes = Cbor.encodeToByteArray(sensor)
```

jsonStr имеет тип String. protobufBytes и cborBytes имеют тип ByteArray, но содержат данные разных форматов.

**Выбор формата.** CBOR и Protobuf бинарные и обычно труднее читать при отладке. Сравнивайте размер и скорость на реальных сообщениях; для публичного API учитывайте поддержку формата клиентами.

<a id="q26"></a>

## Q26. Как использовать `Protobuf`-формат и задать номера полей (`@ProtoNumber`)?

`kotlinx-serialization-protobuf` кодирует данные в формат Protocol Buffers. В protobuf поле идентифицируется не именем, а номером — именно по номеру стороны находят друг друга. По умолчанию номера назначаются по порядку (1, 2, 3...), но как только нужна совместимость с `.proto`-схемой или обратная совместимость при эволюции модели — номера фиксируют явно через `@ProtoNumber`:

```kotlin
// kotlinx.serialization 1.11.0, ProtoBuf с opt-in. Во внешнем контракте закреплены поля id=1, name=2, email=5. Следующая версия хочет поменять порядок свойств.

@Serializable
data class User(
    @ProtoNumber(1) val id: Int,
    @ProtoNumber(2) val name: String,
    @ProtoNumber(5) val email: String = ""  // номер 5 — для совместимости со схемой
)

val bytes = ProtoBuf.encodeToByteArray(User(42, "Alice", "alice@example.com"))
val user = ProtoBuf.decodeFromByteArray<User>(bytes)
```

Декодирование bytes восстанавливает User(42, "Alice", "alice@example.com"). Перестановка свойств при тех же явных номерах и типах не меняет их сопоставление при чтении. Она может изменить порядок байтов в сообщении.

Типы полей отображаются на protobuf wire types:

| Kotlin | Protobuf |
|--------|----------|
| `Int`, `Boolean` | varint |
| `Long` | varint (64-bit) |
| `Double` | fixed64 |
| `String` | length-delimited |
| `ByteArray` | bytes |
| `List<T>` | repeated |

**Подводный камень совместимости.** Удалив поле, его `@ProtoNumber` **нельзя отдать другому полю** – старые сообщения с этим номером прочитаются в новое поле и дадут «кашу». Удалённый номер резервируют в общей схеме. Если старые данные ещё нужно читать как старое свойство, временно сохраняют его объявление с тем же номером. @Transient удаляет свойство из дескриптора и сам по себе номер не резервирует.

<a id="q27"></a>

## Q27. Как работает `CBOR`-формат и когда его выбирать?

**CBOR** (Concise Binary Object Representation, RFC 8949) — самоописываемый двоичный формат со структурой, близкой к JSON. Размер и скорость следует измерять на конкретных данных:

```kotlin
// kotlinx.serialization 1.11.0, Cbor с opt-in; получатель знает Measurement. Требуется обмен бинарными данными без отдельного .proto.

@Serializable
data class Measurement(val sensor: String, val value: Double, val unit: String)

val data = Measurement("temp-1", 22.5, "°C")
val bytes = Cbor.encodeToByteArray(data)     // компактный бинарный массив
val back = Cbor.decodeFromByteArray<Measurement>(bytes)
```

back содержит Measurement("temp-1", 22.5, "°C"). CBOR описывает типы элементов в байтовом потоке. Смысл ключей и правила совместимости модели стороны согласуют отдельно.

**Когда выбирать CBOR:**

- **IoT-устройства** — ограниченная пропускная способность, нужен компактный формат
- **WebSocket.** Бинарные сообщения уместны, если клиент и сервер согласовали формат
- **Кэширование.** При меньшем размере записи можно сократить объём кэша
- **Не нужна schema** — в отличие от Protobuf, CBOR самоописываемый (как JSON)

**CBOR против Protobuf.** CBOR самоописываем; ProtoBuf присваивает номера полям автоматически. Для опубликованного Protobuf-контракта номера следует закрепить через `@ProtoNumber` и соблюдать правила совместимости. Размер и скорость зависят от данных и реализации.

<a id="q28"></a>

## Q28. Как `kotlinx.serialization` интегрируется с `Ktor`?

В Ktor 3.4 ContentNegotiation использует выбранный JSON-конвертер. Сервер ориентируется на Content-Type тела запроса и Accept клиента для ответа. Клиентский ContentNegotiation устанавливают отдельно.

**Серверная часть (Ktor Server):**

```kotlin
// Ktor 3.4, server ContentNegotiation + ktor-serialization-kotlinx-json.
// POST /users с Content-Type: application/json, Accept: application/json.
// Тело: {"id":1,"name":"Alice","extra":true}
@Serializable data class User(val id: Int, val name: String)

fun Application.module() {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    routing {
        post("/users") {
            val user = call.receive<User>()
            call.respond(HttpStatusCode.Created, user)
        }
    }
}
```

Сервер прочитает User(1, "Alice") и вернёт 201 с JSON-представлением User. Ключ extra пропущен при чтении. В клиентском примере ниже POST предполагает ответ с JSON-телом User, как у этого обработчика.

**Клиентская часть (Ktor Client):**

```kotlin
val client = HttpClient(CIO) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

// Типизированные запросы
val users: List<User> = client.get("https://api.example.com/users").body()
val created: User = client.post("https://api.example.com/users") {
    contentType(ContentType.Application.Json)
    setBody(User(0, "Alice"))
}.body()
```

Зависимости: `io.ktor:ktor-serialization-kotlinx-json` и `io.ktor:ktor-server-content-negotiation` (или `ktor-client-content-negotiation`). Также поддерживаются `CBOR` и `Protobuf` через аналогичные плагины.

<a id="q29"></a>

## Q29. Как `kotlinx.serialization` работает в Kotlin Multiplatform проектах?

`kotlinx.serialization` — полностью мультиплатформенная: `@Serializable`-модели и конфиг `Json` объявляются один раз в `commonMain` и без изменений работают на JVM, JS, Native и Wasm. Это возможно как раз потому, что сериализаторы генерируются компилятором, а не строятся на Java Reflection (которой нет на Native и JS).

```kotlin
// Kotlin 2.4.10, kotlinx.serialization 1.11.0. Одинаковый Json.Default и UTF-8 JSON на JVM/JS. Вход {"id":1,"name":"Alice"}.

// commonMain/kotlin/model/User.kt
@Serializable
data class User(val id: Int, val name: String, val email: String? = null)

// commonMain/kotlin/api/ApiClient.kt
class ApiClient(private val json: Json) {
    fun parseUser(raw: String): User = json.decodeFromString(raw)
    fun serializeUser(user: User): String = json.encodeToString(user)
}
```

С одинаковой конфигурацией и сериализаторами на этих целях parseUser восстанавливает User(1, "Alice", null). Одна модель сама по себе не фиксирует настройки или платформенные регистрации.

```mermaid
graph TD
    A["commonMain<br/>@Serializable models<br/>Json config"] --> B["jvmMain<br/>Ktor Server"]
    A --> C["jsMain<br/>React frontend"]
    A --> D["iosMain<br/>Swift interop"]
    A --> E["wasmJsMain<br/>Browser WASM"]
```

**Ключевые преимущества для KMP:**

- **Shared models** – один `data class` используется на всех платформах, основа общего контракта при согласованных конфигурациях и версиях
- **Без рефлексии** — работает на `Kotlin/Native` (iOS) и `Kotlin/JS` (браузер), где Java Reflection недоступна
- **Expect/actual** — для платформо-специфичных типов можно использовать `@Contextual` и платформенные `SerializersModule`

Это главное конкурентное преимущество перед `Jackson`/`Gson`/`Moshi`, которые работают только на JVM.

<a id="q30"></a>

## Q30. В чём разница между `kotlinx.serialization` и `Jackson`?

```text
Контекст A: один DTO в commonMain, клиенты JVM и Native, формат JSON.
Контекст B: JVM-сервис, JSON обрабатывают потоком токенов и пишут XML.
Какие возможности библиотеки нужны в каждом контексте?
```

Для обычной Kotlin DTO kotlinx.serialization опирается на плагин компилятора или явный сериализатор. Jackson строит маппинг в рантайме и поддерживает Kotlin через отдельный модуль. Сравнивать нужно конкретные платформы, форматы и API чтения.

| Критерий | kotlinx.serialization | Jackson |
|----------|----------------------|---------|
| **Генерация кода** | Compile-time (плагин компилятора) | Runtime (рефлексия) |
| **Платформы** | JVM, JS, Native, Wasm | Только JVM |
| **Kotlin-поддержка** | Нативная (nullable, default, sealed) | Через `jackson-module-kotlin` |
| **Перформанс** | Сгенерированные пути обращения к свойствам | Runtime-маппинг; стоимость зависит от кешей, формата и конфигурации |
| **Форматы** | JSON, Protobuf, CBOR, Properties, HOCON | JSON, XML, YAML, CSV, CBOR, Smile, Ion и др. |
| **Экосистема** | Kotlin-first, интеграция с Ktor | Огромная экосистема, Spring Boot default |
| **Кастомизация** | `KSerializer`, `SerializersModule` | `@JsonDeserialize`, `ObjectMapper`, модули |
| **Аннотации** | `@Serializable`, `@SerialName`, `@Transient` | `@JsonProperty`, `@JsonIgnore`, `@JsonCreator` |
| **Стриминг** | Частичный: на JVM `decodeFromStream`/`encodeToStream`, `decodeToSequence` | Полный: `JsonParser`/`JsonGenerator` |

**Уточнение про стриминг.** «kotlinx не умеет стримить» — устаревшее утверждение: на JVM у `Json` есть расширения `decodeFromStream`/`encodeToStream` для работы с `InputStream`/`OutputStream`, а `decodeToSequence` лениво читает большой JSON-массив элемент за элементом, не поднимая весь файл в память. Но это JVM-only и экспериментальный API; низкоуровневой событийной модели уровня `JsonParser`/`JsonGenerator` у kotlinx нет — для токен-стриминга Jackson по-прежнему сильнее.

**Когда выбирать Jackson:** Spring Boot проект (Jackson по умолчанию), нужен XML/YAML, нужен низкоуровневый токен-стриминг больших файлов, legacy Java-код.

**Когда выбирать kotlinx.serialization:** Kotlin Multiplatform, Ktor, максимальная типобезопасность, отсутствие рефлексии, новый Kotlin-проект.

<a id="q31"></a>

## Q31. Чем `kotlinx.serialization` отличается от `Gson`?

Gson на JVM использует Java-представление класса. В 2.13.2 при отсутствии конструктора без аргументов и адаптера он может создать объект без вызова Kotlin-конструктора, если разрешён JDK Unsafe. Сгенерированный сериализатор Kotlin применяет default к отсутствующему свойству.

| Критерий | kotlinx.serialization | Gson |
|----------|----------------------|------|
| **Kotlin-поддержка** | Нативная | Минимальная (не знает о default values, nullable) |
| **Default values** | Уважает default из конструктора | Зависит от способа создания объекта и адаптера |
| **Data class** | Полная поддержка | Может обойти конструктор при допустимом fallback через Unsafe |
| **Nullable safety** | Проверяет nullable при десериализации | Может записать `null` в non-null поле |
| **Производительность** | Compile-time генерация | Runtime рефлексия |
| **Активная разработка** | Да (JetBrains) | Минимальная поддержка |

```kotlin
// JVM, Gson 2.13.2 со стандартными настройками (JDK Unsafe доступен).
// Пользовательские адаптеры отсутствуют. Kotlin 2.4.10 и kotlinx.serialization 1.11.0.
@Serializable
data class User(val name: String, val age: Int = 25)

val input = """{"name":"Alice"}"""
val a = Gson().fromJson(input, User::class.java)
val b = Json.decodeFromString<User>(input)
// Чему равны a.age и b.age?
```

При этих условиях a.age равен 0, b.age равен 25. Если Gson вызовет доступный конструктор без аргументов, то инициализаторы сработают. Зарегистрированный адаптер также может задать другое поведение.

Присутствие Kotlin default у одного параметра не даёт классу конструктор без аргументов. Ошибки отсутствующего или явного null во входном JSON проверяйте на DTO и адаптере, которые реально используются.

<a id="q32"></a>

## Q32. Чем `kotlinx.serialization` отличается от `Moshi`?

```text
У JVM/Android-клиента с Moshi 1.15.2 есть Kotlin DTO со значениями
по умолчанию, JSON и подключённый KotlinJsonAdapterFactory.
Затем тот же контракт потребуется в commonMain для iOS, включая CBOR.
Какие требования меняют выбор библиотеки или адаптера?
```

В Moshi 1.15.2 поддержка Kotlin-моделей доступна через KotlinJsonAdapterFactory или сгенерированный адаптер. Moshi работает с JSON на JVM/Android. kotlinx.serialization поддерживает общий Kotlin-код и несколько форматов.

| Критерий | kotlinx.serialization | Moshi |
|----------|----------------------|-------|
| **Генерация кода** | Compiler plugin | Codegen через KSP/kapt или рефлексия |
| **Платформы** | Multiplatform | Только JVM/Android |
| **Kotlin-интеграция** | Нативная (compiler level) | Хорошая через `moshi-kotlin-codegen` |
| **Nullable** | Runtime-проверка входного JSON по Kotlin-модели | Runtime проверки (бросает `JsonDataException`) |
| **Форматы** | JSON, Protobuf, CBOR и др. | Только JSON |
| **Популярность** | Растёт (стандарт для Kotlin) | Популярен в Android (Retrofit) |

**Когда что.** `Moshi` подходит JVM/Android-проектам с JSON. Для `commonMain` выбирают библиотеку, которая поддерживает нужные платформы; `kotlinx.serialization` — один из таких вариантов и штатно интегрируется с Ktor.

<a id="q33"></a>

## Q33. В чём разница между `kotlinx.serialization` и Java Serialization?

```text
Сервис принимает внешний JSON и декодирует его в конкретный DTO.
Старый внутренний модуль хранит доверенные снимки графа JVM-объектов
через ObjectOutputStream. Какие контракты и ограничения у этих двух подходов?
```

Java Object Serialization сохраняет граф объектов JVM в бинарном потоке по спецификации JDK. В kotlinx.serialization приложение выбирает целевой тип и формат обмена, а при open-полиморфизме задаёт допустимые регистрации.

| Критерий | kotlinx.serialization | Java Serialization |
|----------|----------------------|--------------------|
| **Формат** | JSON, Protobuf, CBOR (настраиваемый) | Бинарный, специфицированный JDK |
| **Читаемость** | JSON читаем, бинарные — нет | Нечитаем |
| **Безопасность** | Целевой тип и допустимые подтипы задаёт приложение | При чтении графа могут вызываться методы десериализации. Для унаследованных доверенных потоков ограничивают типы и ресурсы через ObjectInputFilter |
| **Версионирование** | `@SerialName`, default values, `ignoreUnknownKeys` | `serialVersionUID` (хрупкий) |
| **Платформы** | Multiplatform | Только JVM |
| **Kotlin-совместимость** | Нативная | Не знает о nullable, default values |
| **Производительность** | Compile-time генерация | Рефлексия + ObjectStream overhead |

Для внешнего обмена используйте DTO с ограниченным контрактом и проверяйте размер входа и допустимые значения. Подробнее о проблемах Java Serialization – в [вопросах по сериализации Java](../java/java-serialization-interview.md).

<a id="q34"></a>

## Q34. Какие исключения выбрасывает `kotlinx.serialization` и как их обрабатывать?

```kotlin
@Serializable
data class Task(val owner: String)

val json = Json
val missing = "{}"
val unknown = """{"owner":"Ada","extra":1}"""
// Сравните decodeFromString<Task> для двух входов при стандартных настройках.
```

Для `missing` выбрасывается `MissingFieldException`, для `unknown` в 1.11.0 выбрасывается `JsonDecodingException`. Общий обработчик может ловить `SerializationException`. Если нужны подробности JSON-ошибки, в этой версии доступны экспериментальные `JsonException`, `JsonDecodingException` и `JsonEncodingException` с opt-in.

При обработке внешних данных задайте `Json { exceptionsWithDebugInfo = false }`, если сообщения об ошибках могут попасть в логи. В 1.11.0 этот флаг отключает добавление входного JSON для диагностики. В коде ниже достаточно записать категорию ошибки без исходного тела.

Штатные ошибки формата и сериализатора относятся к `SerializationException`; ошибки произвольного пользовательского кода могут иметь и другой тип. Для внешнего JSON-ввода удобно ловить `SerializationException`, а конкретные подклассы сверять с версией библиотеки:

```mermaid
graph TD
    A["Json.Default, DTO Task с обязательным owner"] --> B["Вход A: пустой объект"]
    A --> C["Вход B: owner и лишний ключ extra"]
```

```kotlin
fun <T> safeDeserialize(
    json: Json,
    deserializer: DeserializationStrategy<T>,
    input: String
): Result<T> = runCatching {
    json.decodeFromString(deserializer, input)
}.onFailure { ex ->
    when (ex) {
        is MissingFieldException -> log.warn("Missing fields: ${ex.missingFields}")
        is SerializationException -> log.warn("Invalid JSON input")
    }
}
```

**Лучшие практики:**

- **`encodeToString`** — ошибки редки (ошибки в модели), обычно ловят на этапе разработки
- **`decodeFromString`** — невалидный внешний ввод превращают в понятную ошибку на границе приложения
- `ignoreUnknownKeys = true` и `coerceInputValues = true` делают десериализацию устойчивее
- В HTTP-эндпоинтах ошибки разбора клиентского тела обычно преобразуют в 400 Bad Request; не смешивайте их с ошибками сервера

<a id="q35"></a>

## Q35. Какие лучшие практики при использовании `kotlinx.serialization` в продакшене?

```kotlin
// Сервис читает ответы внешнего API. Новые поля допустимы,
// но обязательный идентификатор должен оставаться обязательным.
@Serializable data class UserDto(val id: Long, val name: String, val email: String? = null)

val older = """{"id":1,"name":"Alice"}"""
val newer = """{"id":1,"name":"Alice","newField":"value"}"""
val broken = """{"name":"Alice"}"""
// Как настроить переиспользуемый Json и какие исходы проверить?
```

Настройки Json привязывайте к входному контракту. Совместимый клиент может пропускать новые поля. Для контракта, где неизвестный ключ означает ошибку, сохраняйте строгий режим.

**1. Один экземпляр `Json` – переиспользуйте.** Повторное использование сохраняет настройки и кэши конкретного формата. В приложении может быть несколько экземпляров под разные контракты.

```kotlin
// Правильно: singleton
object JsonConfig {
    val default = Json {
        ignoreUnknownKeys = true
        encodeDefaults = false
        coerceInputValues = true
    }
}
```

**2. Отделяйте API-модели от доменных:**

```kotlin
// API layer
@Serializable
data class UserApiDto(
    @SerialName("user_id") val userId: String,
    @SerialName("full_name") val fullName: String
)

// Domain layer (не @Serializable)
data class User(val id: UserId, val name: FullName)
```

**3. Используйте `@EncodeDefault` для контрактных полей**, а `encodeDefaults = false` глобально — экономия трафика.

**4. Выбирайте ignoreUnknownKeys по контракту.** В этом кейсе его включают для совместимости с добавлением полей. Обязательный id при отсутствии всё равно вызовет MissingFieldException.

**5. Для дат и UUID** — определите сериализаторы один раз в `SerializersModule`, подключите через `@Contextual` (см. [Q15](#q15)).

**6. Тестируйте сериализацию:**

```kotlin
@Test
fun `should deserialize with missing optional fields`() {
    val json = """{"id":1,"name":"Alice"}"""
    val user = JsonConfig.default.decodeFromString<UserDto>(json)
    assertNull(user.email)
}

@Test
fun `should ignore unknown fields from API`() {
    val json = """{"id":1,"name":"Alice","newField":"value"}"""
    assertDoesNotThrow { JsonConfig.default.decodeFromString<UserDto>(json) }
}

@Test
fun `should reject missing required id`() {
    val json = """{"name":"Alice"}"""
    val error = assertThrows<MissingFieldException> {
        JsonConfig.default.decodeFromString<UserDto>(json)
    }
    assertEquals(listOf("id"), error.missingFields)
}
```

**7. В Kotlin Multiplatform** — все `@Serializable` модели в `commonMain`, платформенные сериализаторы через `@Contextual` + `expect`/`actual` `SerializersModule`.

<a id="q36"></a>

## Q36. Что такое `JsonTransformingSerializer` и когда его использовать?

```kotlin
@Serializable
data class User(val id: Long, val name: String)

object Envelope : JsonTransformingSerializer<User>(User.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        element.jsonObject.getValue("data")

    override fun transformSerialize(element: JsonElement): JsonElement =
        buildJsonObject { put("data", element) }
}

val input = """{"data":{"id":1,"name":"Alice"}}"""
val user = Json.decodeFromString(Envelope, input)
val output = Json.encodeToString(Envelope, user)
// Какое дерево получает делегат при чтении и какие ключи вернутся при записи?
```

Делегат при чтении получает объект с id и name. При записи он создаёт такой же объект, после чего transformSerialize добавляет внешний ключ data.

JsonTransformingSerializer меняет дерево JSON до вызова делегата при чтении и после вызова делегата при записи. Пример с конвертом позволяет увидеть обе границы трансформации.

```kotlin
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.*

// Старый API оборачивает количество в массив из одного элемента.
object SingleItemQuantitySerializer : JsonTransformingSerializer<Int>(Int.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement {
        if (element !is JsonArray) return element
        return element.singleOrNull()
            ?: throw SerializationException("Expected one quantity")
    }
}

@Serializable
data class Product(
    val name: String,
    @Serializable(with = SingleItemQuantitySerializer::class)
    val quantity: Int
)

val number = Json.decodeFromString<Product>("""{"name":"Item","quantity":5}""")
val array = Json.decodeFromString<Product>("""{"name":"Item","quantity":[5]}""")
check(number == array)
check(Json.encodeToString(array) == """{"name":"Item","quantity":5}""")
```

```kotlin
// Пример 2: API оборачивает данные в {"data": {...}} — разворачиваем
@Serializable
data class User(val id: Long, val name: String)

object UnwrapDataSerializer : JsonTransformingSerializer<User>(User.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement {
        return element.jsonObject["data"] ?: element
    }

    override fun transformSerialize(element: JsonElement): JsonElement {
        return buildJsonObject { put("data", element) }
    }
}

// {"data":{"id":1,"name":"Alice"}} → User(id=1, name="Alice")
// Трансформирующий сериализатор передаётся в точке вызова:
val user = Json.decodeFromString(UnwrapDataSerializer, """{"data":{"id":1,"name":"Alice"}}""")
```

Если поставить @Serializable(with = Envelope::class) на User, User.serializer() будет возвращать тот же кастомный сериализатор. Такой делегат циклический и может сломать уже инициализацию объекта. В примере оставьте generated serializer у User и передавайте Envelope в точке вызова. Для поля можно задать отдельный with, как в примере Product.

В 1.11.0 обычный сериализатор `Int` в `Json.Default` уже читает число `5` и строку `"5"`. Здесь трансформер решает другую задачу. Он разворачивает JSON-массив из одного элемента и отклоняет пустой массив или массив с несколькими элементами. При записи остаётся скаляр.

**Когда использовать:**
- Нормализация формы входных данных, например скаляра и массива из одного элемента
- Оборачивание/разворачивание в JSON-конверты (`{"data": ...}`, `{"result": ...}`)
- Переименование ключей без изменения Kotlin-модели
- Упрощённый кастомный маппинг без написания полного `KSerializer`

**Сравнение с `KSerializer`:**

| | `JsonTransformingSerializer` | `KSerializer` |
|---|---|---|
| Сложность | Простой — только JSON-трансформация | Полный контроль над кодированием |
| Возможности | Только для JSON-формата | Любой формат (Protobuf, CBOR, ...) |
| Когда | Преобразование структуры JSON | Полная кастомная логика |

<a id="q37"></a>

## Q37. Как использовать `kotlinx.serialization` со `Spring Boot`?

```kotlin
// Spring Boot 3.5.15, Spring Framework 6.2.19, Servlet MVC.
// Ручной MVC через @EnableWebMvc. MVC-автонастройка Boot не действует.
// JsonConfig здесь единственный WebMvcConfigurer.
// Плагин Kotlin Serialization и kotlinx-serialization-json 1.11.0 подключены.
@Serializable
data class Note(val id: Long)

@Configuration(proxyBeanMethods = false)
@EnableWebMvc
class JsonConfig : WebMvcConfigurer {
    // Подключите конвертер с Json { ignoreUnknownKeys = true }.
}

// @RequestBody Note, Content-Type: application/json, тело {"id":1,"extra":true}.
// Этот настроенный конвертер должен прочитать тело. Существующие стандартные
// конвертеры должны остаться доступны для остальных поддерживаемых тел.
```

В ручной конфигурации Framework 6.2.19 `configureMessageConverters` получает пустой список. Если туда добавить только один конвертер, Framework пропустит заполнение стандартным набором. Callback `extendMessageConverters` получает список после этого этапа. Вставка в начало даёт настроенному конвертеру первый шанс прочитать `Note` с `application/json`, сохраняя стандартные конвертеры.

```kotlin
import kotlinx.serialization.json.Json
import org.springframework.context.annotation.Configuration
import org.springframework.http.converter.HttpMessageConverter
import org.springframework.http.converter.json.KotlinSerializationJsonHttpMessageConverter
import org.springframework.web.servlet.config.annotation.EnableWebMvc
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration(proxyBeanMethods = false)
@EnableWebMvc
class JsonConfig : WebMvcConfigurer {
    override fun extendMessageConverters(converters: MutableList<HttpMessageConverter<*>>) {
        val json = Json { ignoreUnknownKeys = true }
        converters.add(0, KotlinSerializationJsonHttpMessageConverter(json))
    }
}
```

При активной MVC-автонастройке Boot 3.5.15 участвует дополнительный configurer Boot. Он добавляет свой набор `HttpMessageConverters` со стандартными конвертерами. В таком приложении ранний пользовательский configurer может вставить Kotlin-конвертер через `configureMessageConverters`, а Boot затем добавит стандартные. Наличие `@EnableWebMvc` в задаче исключает эту ветку. В Boot 4.0 автонастройка Kotlin Serialization поставляется в отдельном модуле `spring-boot-kotlinx-serialization-json`.

Аннотации `@JsonProperty` и `@JsonIgnore` относятся к Jackson. Для kotlinx используют `@SerialName` и `@Transient`. `@ModelAttribute` обслуживает привязка параметров MVC.

В отдельном приложении WebFlux на Framework 6.2.19 для JSON настраивают пару кодеков. При ручной настройке WebFlux эту конфигурацию можно зарегистрировать так.

```kotlin
import kotlinx.serialization.json.Json
import org.springframework.context.annotation.Configuration
import org.springframework.http.codec.ServerCodecConfigurer
import org.springframework.http.codec.json.KotlinSerializationJsonDecoder
import org.springframework.http.codec.json.KotlinSerializationJsonEncoder
import org.springframework.web.reactive.config.EnableWebFlux
import org.springframework.web.reactive.config.WebFluxConfigurer

@Configuration(proxyBeanMethods = false)
@EnableWebFlux
class KotlinJsonWebFluxConfig : WebFluxConfigurer {
    override fun configureHttpMessageCodecs(configurer: ServerCodecConfigurer) {
        val json = Json { ignoreUnknownKeys = true }
        configurer.defaultCodecs().kotlinSerializationJsonDecoder(KotlinSerializationJsonDecoder(json))
        configurer.defaultCodecs().kotlinSerializationJsonEncoder(KotlinSerializationJsonEncoder(json))
    }
}
```

<a id="q38"></a>

## Q38. `kotlinx.serialization` vs `Jackson` в `Spring Boot` — настройка и совместимость?

В Spring Boot 4.0 с Framework 7.0 для HTTP JSON могут сосуществовать Jackson и Kotlin Serialization. Порядок конвертеров учитывается после проверки типа и media type. Стандартный Kotlin-конвертер в Framework 7.0 ограничивает выбор типами с @Serializable на уровне класса или параметров generic.

```kotlin
// Spring MVC, Spring Boot 4.0 / Framework 7.0.
// В списке KotlinSerializationJsonHttpMessageConverter с предикатом по умолчанию
// стоит перед JacksonJsonHttpMessageConverter. Оба поддерживают application/json.
// Jackson может записать оба DTO. Контроллер возвращает их с указанными типами.
@Serializable
data class ProductDto(@SerialName("product_id") val id: Long, val name: String)

data class LegacyDto(val value: String)
// Кто запишет ProductDto(1, "Pen") и LegacyDto("old")?
```

ProductDto обработает Kotlin Serialization, и ключ будет product_id. LegacyDto обработает Jackson. Если поменять порядок или media type, выбор следует проверить снова.

`@SerialName` действует при выборе kotlinx, `@JsonProperty` — при выборе Jackson. Нельзя рассчитывать, что обе аннотации будут применены к одному ответу. Свойство `preferred-json-mapper` и его допустимые значения меняются между версиями Spring Boot; значение `kotlinx` для старого `spring.mvc.converters.preferred-json-mapper` не является универсальной заменой проверки и настройки конвертеров.

HTTP JSON-конвертер не управляет привязкой `@ModelAttribute` и не определяет поведение Spring Data.

<a id="q39"></a>

## Q39. Как `@SerialName` используется для миграции схемы?

```kotlin
@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class OrderDto(
    val id: Long,
    @SerialName("amount") @JsonNames("total_price") val totalPrice: Double
)

val json = Json { useAlternativeNames = true }
val a = """{"id":1,"total_price":12.5}"""
val b = """{"id":1,"amount":12.5}"""
// В каждом сообщении ровно один ключ суммы. Стратегия имён не настроена.
// Сравните чтение a и b и ключ при последующей записи.
```

a и b дают OrderDto(1, 12.5). При записи ключ суммы будет amount. Если старый потребитель читает только total_price, изменение исходящего имени для него требует отдельной миграции.

Основная роль `@SerialName` в одном: она разводит **имя поля в коде** и **имя в JSON/бинарном формате**. Благодаря этому Kotlin-модель можно свободно рефакторить (переименовывать свойства, чистить названия), не трогая внешний контракт и не ломая уже сохранённые данные.

**Базовое использование:**

```kotlin
@Serializable
data class UserDto(
    @SerialName("user_id")      // JSON ключ: "user_id", Kotlin поле: id
    val id: Long,

    @SerialName("full_name")    // JSON ключ: "full_name"
    val fullName: String,

    @SerialName("email_address")
    val email: String
)

// Сериализация:
// {"user_id": 1, "full_name": "Alice Smith", "email_address": "alice@example.com"}
```

**Миграция схемы — переименование поля:**

Когда поле в API переименовали, но нужна обратная совместимость:

```kotlin
@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class OrderDto(
    val id: Long,

    // Старое API использовало "total_price", новое — "amount".
    // @SerialName задаёт основное имя (для записи и чтения),
    // @JsonNames добавляет альтернативные имена — только для чтения
    @SerialName("amount")
    @JsonNames("total_price")
    val totalPrice: Double,  // Kotlin-имя может остаться старым

    val status: String
)
```

**Штатное решение для двух имён — `@JsonNames`.** Аннотация из `kotlinx.serialization.json` перечисляет альтернативные имена, которые принимаются **только при десериализации**; сериализация всегда идёт в основное имя (`@SerialName` или имя свойства). Поддержка альтернативных имён включена по умолчанию (`useAlternativeNames = true` в конфиге `Json`). Кастомный сериализатор ради простого переименования не нужен.

**`JsonTransformingSerializer` — только для сложных трансформаций.** Когда альтернативным именем не обойтись (старое поле имело другой формат, значение нужно склеить или разнести по нескольким ключам), подключают трансформирующий сериализатор:

```kotlin
// Пример сложного случая: переименование с дополнительной логикой
object FlexibleAmountSerializer : JsonTransformingSerializer<OrderDto>(OrderDto.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement {
        val obj = element.jsonObject.toMutableMap()
        val cents = obj.remove("total_price_cents")
        if (cents != null) {
            if ("amount" in obj) throw SerializationException("Conflicting amount fields")
            obj["amount"] = JsonPrimitive(cents.jsonPrimitive.long / 100.0)
        }
        return JsonObject(obj)
    }
}
```

В примере новое `amount` читается напрямую. Старое целое `total_price_cents` преобразуется из копеек. Если переданы оба ключа, трансформер явно отклоняет конфликт даже при `ignoreUnknownKeys = true`. Если суммы нет, обязательное поле проверит делегат.

**@SerialName на уровне класса для sealed class:**

```kotlin
@Serializable
sealed class Event {
    @Serializable
    @SerialName("user_registered")   // discriminator значение в JSON
    data class UserRegistered(val userId: Long) : Event()

    @Serializable
    @SerialName("order_placed")
    data class OrderPlaced(val orderId: Long, val amount: Double) : Event()
}

// JSON: {"type": "user_registered", "userId": 42}
```

**Практическая ценность:** `@SerialName` — основной инструмент для стабильных JSON-контрактов: даже если Kotlin-имя поля меняется при рефакторинге, JSON-схема остаётся неизменной. А `@JsonNames` закрывает переходный период миграции, когда во входящих данных встречаются и старое, и новое имя.

<a id="q40"></a>

## Q40. Полиморфная сериализация — `@Polymorphic`, sealed-классы, discriminator?

При стандартном режиме JSON POLYMORPHIC метка зависит от статического сериализатора в точке вызова. Для sealed-базы плагин знает конкретные сериализуемые ветки, а для открытой базы приложение перечисляет допустимые подтипы.

- **sealed class** — замкнутая иерархия, подтипы известны на этапе компиляции, регистрация автоматическая. Рекомендуемый вариант.
- **open polymorphism** – открытая иерархия (`abstract class`/`interface`), допустимые подтипы регистрируются вручную в `SerializersModule`.

**Sealed class — рекомендованный подход:**

```kotlin
// kotlinx.serialization 1.11.0, Json.Default. Сравните кодирование Shape и Shape.Circle для одного значения.

@Serializable
sealed class Shape {
    @Serializable
    @SerialName("circle")
    data class Circle(@SerialName("radius") val r: Double) : Shape()

    @Serializable
    data class Rectangle(val width: Double, val height: Double) : Shape()
}

val json = Json

// Сериализация:
val shape: Shape = Shape.Circle(5.0)
val jsonStr = json.encodeToString(shape)

// Десериализация:
val decoded: Shape = json.decodeFromString(jsonStr)
```

При кодировании через Shape JSON содержит type = "circle" и radius = 5.0. Через Shape.Circle он содержит только radius.

**Изменение имени discriminator:**

```kotlin
val json = Json {
    classDiscriminator = "kind"  // вместо "type" по умолчанию
}
// Для того же shape: {"kind":"circle","radius":5.0}
```

**@SerialName для краткого discriminator-значения:**

```kotlin
@Serializable
sealed class Notification {
    @Serializable
    @SerialName("push")   // вместо полного имени класса
    data class PushNotification(val title: String, val body: String) : Notification()

    @Serializable
    @SerialName("email")
    data class EmailNotification(val to: String, val subject: String) : Notification()
}
// {"type": "push", "title": "Hello", "body": "World"}
```

**Open polymorphism через SerializersModule:**

```kotlin
// Для открытых иерархий (abstract class / interface)
@Serializable
abstract class Vehicle

@Serializable
@SerialName("car")
class Car(val brand: String) : Vehicle()

@Serializable
@SerialName("truck")
class Truck(val payload: Int) : Vehicle()

val module = SerializersModule {
    polymorphic(Vehicle::class) {
        subclass(Car::class)
        subclass(Truck::class)
    }
}

val json = Json { serializersModule = module }
val vehicle: Vehicle = Car("Toyota")
println(json.encodeToString(vehicle))
// {"type": "car", "brand": "Toyota"}
```

**Обработка неизвестного подтипа:**

```kotlin
@Serializable
data object UnknownVehicle : Vehicle()

val acceptingFutureTypes = Json {
    ignoreUnknownKeys = true
    serializersModule = module + SerializersModule {
        polymorphicDefaultDeserializer(Vehicle::class) { UnknownVehicle.serializer() }
    }
}
val future = acceptingFutureTypes.decodeFromString<Vehicle>(
    """{"type":"future","extra":1}"""
)
```

future равен UnknownVehicle. Зарегистрированные car и truck по-прежнему читаются через собственные сериализаторы.

<a id="q41"></a>

## Q41. Как реализовать кастомный `KSerializer<T>`?

`KSerializer<T>` — интерфейс с тремя обязательными членами, дающий полный контроль над тем, как тип превращается в данные и обратно: `descriptor` описывает форму выхода, `serialize` пишет объект в `Encoder`, `deserialize` читает из `Decoder`. Для примитивного представления (одно значение) descriptor строят через `PrimitiveSerialDescriptor`, для структуры из нескольких полей — через `buildClassSerialDescriptor`.

**Простой случай — тип ↔ одна строка:**

```kotlin
// JVM, kotlinx.serialization 1.11.0. Каналы Color лежат в диапазоне 0..255. Протокол требует ровно #RRGGBB. Вход #03070B.

data class Color(val red: Int, val green: Int, val blue: Int)

class ColorSerializer : KSerializer<Color> {

    // Описание структуры в бинарном/JSON формате
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("Color", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: Color) {
        // Color → String "#RRGGBB"
        encoder.encodeString("#%02X%02X%02X".format(value.red, value.green, value.blue))
    }

    override fun deserialize(decoder: Decoder): Color {
        // "#RRGGBB" → Color
        val raw = decoder.decodeString()
        if (!Regex("#[0-9A-Fa-f]{6}").matches(raw)) {
            throw SerializationException("Expected #RRGGBB")
        }
        val hex = raw.drop(1)
        return Color(
            red   = hex.substring(0, 2).toInt(16),
            green = hex.substring(2, 4).toInt(16),
            blue  = hex.substring(4, 6).toInt(16)
        )
    }
}
```

Вход #03070B декодируется в Color(3, 7, 11). Запись даёт ту же строку. Идентификатор дескриптора выбирайте уникальным для этого представления.

**Применение сериализатора:**

```kotlin
// 1. На поле через @Serializable(with = ...)
@Serializable
data class Theme(
    @Serializable(with = ColorSerializer::class)
    val primaryColor: Color,
    val name: String
)

// 2. Для поля с @Contextual через SerializersModule конкретного формата
val module = SerializersModule {
    contextual(Color::class, ColorSerializer())
}

// 3. Аннотация @Serializer на companion object (устаревший стиль)
@Serializable(with = Color.Companion::class)
class Color(val red: Int, val green: Int, val blue: Int) {
    @Serializer(forClass = Color::class)
    companion object : KSerializer<Color> { ... }
}
```

**Сложный случай — структура из нескольких полей (`buildClassSerialDescriptor`):**

Здесь descriptor перечисляет элементы. Money предназначен для декодера с поэлементной выдачей индекса, например Json. Для формата, который поддерживает последовательное декодирование, при необходимости добавляют ветку decodeSequentially. Здесь поля обязательны. `serialize`/`deserialize` работают через `encodeStructure`/`decodeStructure`. Цикл `while` в `deserialize` – стандартный паттерн: порядок полей во входе не гарантирован, поэтому их читают по индексу, пока не придёт `DECODE_DONE`.

```kotlin
data class Money(val amountInCents: Long, val currency: java.util.Currency)

class MoneySerializer : KSerializer<Money> {

    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("Money") {
        element<Long>("amount")       // в минимальных единицах (копейки)
        element<String>("currency")
    }

    override fun serialize(encoder: Encoder, value: Money) {
        encoder.encodeStructure(descriptor) {
            encodeLongElement(descriptor, 0, value.amountInCents)
            encodeStringElement(descriptor, 1, value.currency.currencyCode)
        }
    }

    override fun deserialize(decoder: Decoder): Money {
        return decoder.decodeStructure(descriptor) {
            var amount: Long? = null
            var currency: String? = null
            while (true) {
                when (val index = decodeElementIndex(descriptor)) {
                    0 -> amount = decodeLongElement(descriptor, 0)
                    1 -> currency = decodeStringElement(descriptor, 1)
                    CompositeDecoder.DECODE_DONE -> break
                    else -> error("Unexpected index: $index")
                }
            }
            Money(
                amount ?: throw SerializationException("Missing amount"),
                java.util.Currency.getInstance(currency ?: throw SerializationException("Missing currency"))
            )
        }
    }
}
```

В стандартном Json вход {"currency":"RUB","amount":125} даёт Money(125, RUB). Без amount или currency этот сериализатор сообщает ошибку, сохраняя обязательность полей.

<a id="q42"></a>

## Q42. Nullable и default значения при десериализации — поведение и подводные камни?

Правила отсутствующего ключа зависят от default, nullable и настроек декодера. Явный null в nullable-поле представляет значение. Для non-nullable поля с default coerceInputValues может передать обработку случаю отсутствия ключа.

**Базовое поведение:**

```kotlin
@Serializable
data class Config(
    val host: String,
    val port: Int = 8080,
    val timeout: Int? = 30,
    val debug: Boolean = false
)

val a = """{"host":"localhost"}"""
val b = """{"host":"localhost","timeout":null}"""
val c = """{"host":"localhost","port":null}"""
val d = """{"host":null}"""
val strict = Json
val coerce = Json { coerceInputValues = true }
// Какие поля получатся при decodeFromString<Config>? Где будет ошибка?
```

В a timeout равен 30, в b он равен null. Строгий Json отклонит c и d. coerce прочитает c с port = 8080, а d также завершится ошибкой декодирования. Для обязательного non-null host без default библиотека не преобразует явный null в отсутствие. Вход {} даёт MissingFieldException. encodeDefaults на эти решения не влияет.

**Сценарии десериализации:**

```kotlin
// 1. Поле отсутствует в JSON — используется default:
Json.decodeFromString<Config>("""{"host": "localhost"}""")
// → Config(host="localhost", port=8080, timeout=30, debug=false) ✓

// 2. Поле явно null в JSON:
Json.decodeFromString<Config>("""{"host": "localhost", "timeout": null}""")
// → Config(host="localhost", port=8080, timeout=null, debug=false) ✓

// 3. Поле явно null для non-nullable:
Json.decodeFromString<Config>("""{"host": null}""")
// → ошибка декодирования JSON

// 4. coerceInputValues = true — null для non-nullable заменяется default:
val json = Json { coerceInputValues = true }
json.decodeFromString<Config>("""{"host": "localhost", "port": null}""")
// → Config(host="localhost", port=8080, ...) ✓ (null → default 8080)
```

**Критическая разница с Jackson:**

```kotlin
// Jackson: поведение отсутствующего поля и null зависит от настроек
// kotlinx.serialization: отсутствие использует default, если он есть; строгий режим отклоняет null для non-nullable

// Флаги конфигурации:
val json = Json {
    // Игнорировать неизвестные поля (как Jackson ignoreUnknownProperties)
    ignoreUnknownKeys = true

    // null для non-nullable поля заменяет дефолтным значением
    coerceInputValues = true

    // Не включать поля с дефолтными значениями при сериализации
    encodeDefaults = false  // по умолчанию false (здесь — для наглядности)

    // Явно включать null значения в JSON
    explicitNulls = true    // по умолчанию true
}
```

**Подводный камень — encodeDefaults и explicitNulls:**

```kotlin
@Serializable
data class Patch(val name: String? = null, val age: Int? = null)

val patch = Patch(name = "Alice")  // age остаётся null

// Дефолтный конфиг (encodeDefaults = false, explicitNulls = true):
Json.encodeToString(patch)  // {"name": "Alice"} — age опущен: равен default (null)
// Проблема: нельзя отличить "поле не передано" от "поле = null"

// encodeDefaults = true — default-поля кодируются, null пишется явно:
Json { encodeDefaults = true }.encodeToString(patch)  // {"name": "Alice", "age": null}

// Для PATCH нужна модель с тремя состояниями: ключ отсутствует, ключ есть с null, ключ есть со значением.
// Одних encodeDefaults и explicitNulls недостаточно, если DTO уже потерял признак присутствия.
```

**@EncodeDefault для тонкого управления:**

```kotlin
@Serializable
data class SmartConfig(
    @EncodeDefault(EncodeDefault.Mode.ALWAYS)   // всегда включать в JSON
    val version: Int = 1,

    @EncodeDefault(EncodeDefault.Mode.NEVER)    // не включать значение, равное default
    val internalId: String = "default",

    val name: String = "standard"  // наследует политику encodeDefaults
)
```

<a id="q43"></a>

## Q43. `CBOR` и `Protobuf` форматы в `kotlinx.serialization` — когда применять?

```kotlin
// kotlinx.serialization 1.11.0, Kotlin 2.4.10, opt-in включён.
// A: получатель проходит по типам и ключам бинарной карты без .proto.
// B: старая схема proto3 использует implicit presence для int32 id = 1
// и string name = 2. В старых сообщениях любой из этих тегов может отсутствовать.
// Примеры входов B в hex для проверки: 08 07 12 03 41 64 61, 12 03 41 64 61
// и сообщение из 0 байтов. Новый DTO объявляет name перед id.
// Он должен читать старые сообщения и при наличии обоих тегов, и при пропуске поля.
// Какой формат и какие свойства модели нужны в каждом случае?
```

Для A подходит CBOR при согласованной структуре карты. Для B нужен ProtoBuf со стабильными номерами, типами и значениями, которые соответствуют отсутствующим полям старой схемы. В proto3 с implicit presence это `0` для `int32` и пустая строка для `string`. Размер сравнивают на конкретных сообщениях.

Бинарные форматы подключаются отдельными артефактами. Один `@Serializable`-класс можно использовать для CBOR и ProtoBuf, если представление его полей поддерживается каждым форматом. CBOR самоописываем; ProtoBuf присваивает номера автоматически, но опубликованный контракт требует их стабильности.

**Подключение:**

```kotlin
// build.gradle.kts
implementation("org.jetbrains.kotlinx:kotlinx-serialization-cbor:1.11.0")
implementation("org.jetbrains.kotlinx:kotlinx-serialization-protobuf:1.11.0")
```

**CBOR (Concise Binary Object Representation):**

```kotlin
import kotlinx.serialization.cbor.Cbor

@Serializable
data class SensorReading(val deviceId: String, val temperature: Float, val timestamp: Long)

val reading = SensorReading("sensor-01", 23.5f, 1700000000L)

// Сериализация в CBOR (бинарный формат)
val bytes: ByteArray = Cbor.encodeToByteArray(reading)
// Размер сравнивают с JSON на реальных сообщениях

// Десериализация
val decoded: SensorReading = Cbor.decodeFromByteArray(bytes)

// Настройка:
val cbor = Cbor {
    ignoreUnknownKeys = true  // поддерживается
}
```

**Protobuf:**

```kotlin
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromByteArray
import kotlinx.serialization.encodeToByteArray
import kotlinx.serialization.protobuf.ProtoBuf
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
data class UserProto(
    @ProtoNumber(2) val name: String = "",
    @ProtoNumber(1) val id: Int = 0
)

val full = byteArrayOf(0x08, 0x07, 0x12, 0x03, 0x41, 0x64, 0x61)
val nameOnly = byteArrayOf(0x12, 0x03, 0x41, 0x64, 0x61)
val empty = byteArrayOf()

check(ProtoBuf.decodeFromByteArray<UserProto>(full) == UserProto("Ada", 7))
check(ProtoBuf.decodeFromByteArray<UserProto>(nameOnly) == UserProto("Ada", 0))
check(ProtoBuf.decodeFromByteArray<UserProto>(empty) == UserProto("", 0))

val protoBuf = ProtoBuf { encodeDefaults = false }
val bytes = protoBuf.encodeToByteArray(UserProto(name = "Ada"))
check(bytes.contentEquals(nameOnly))
```

`@ProtoNumber` сопоставляет встреченный тег со свойством. Kotlin-default заполняет свойство, если тег отсутствует. Без default сокращённое сообщение в этом примере приводит к `MissingFieldException`. Параметр `encodeDefaults` определяет, будут ли значения по умолчанию записаны новым отправителем. Он не меняет чтение старых сообщений. Если приложению нужно различать явно переданный ноль и отсутствие поля, схеме нужен отдельный контракт присутствия.

**Сравнение форматов:**

| Формат | Размер | Схема | Читаемость | Поддержка |
|--------|--------|-------|------------|-----------|
| JSON | Базовый | Не нужна | Да | Stable |
| CBOR | Зависит от данных | Не нужна | Нет | Experimental |
| Protobuf | Зависит от данных | Номера полей | Нет | Experimental |

**Когда что применять:**

- **JSON** — REST API, конфигурации, дебаггинг, совместимость с фронтом
- **CBOR** — IoT, мобильные приложения, внутренние API где схема не нужна, но важен размер
- **Protobuf** — обмен по согласованной Protobuf-схеме; для gRPC совместимость wire-формата и схемы проверяют отдельно

**Важно для Protobuf:** `@ProtoNumber` не обязателен для первого кодирования: без него номера назначаются автоматически. Для долговечного контракта номера фиксируют и не меняют; удалённые номера не переиспользуют.

## See also

- [Основы Kotlin](kotlin-interview.md) — sealed class, data class, value class как основа сериализации
- [Kotlin и Java interop](kotlin-interop-java-interview.md) — совместимость kotlinx.serialization с Jackson/Gson
- [Корутины Kotlin](kotlin-coroutines-interview.md) — асинхронная сериализация в Ktor с Flow
- [Коллекции в Kotlin](kotlin-collections-interview.md) — сериализация List, Set, Map
- [DSL в Kotlin](kotlin-dsl-interview.md) — JsonElement DSL для программного построения JSON
- [Исключения в Kotlin](kotlin-exceptions-interview.md) — SerializationException и обработка ошибок
- [Java Core](../java/java-core-interview.md) — сравнение с Java Serializable и Externalizable
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — интеграция kotlinx.serialization с Spring MVC/WebFlux

- [Kotlin Coroutines](kotlin-coroutines-interview.md)
- [DSL в Kotlin](kotlin-dsl-interview.md)
- [исключения в Kotlin](kotlin-exceptions-interview.md)
- [интероп Kotlin и Java](kotlin-interop-java-interview.md)
- [Kotlin](kotlin-interview.md)
