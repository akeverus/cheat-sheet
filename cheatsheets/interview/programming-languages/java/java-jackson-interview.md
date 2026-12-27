---
title: "Вопросы на собеседовании: Jackson (JSON)"
description: "Jackson на собеседовании: ObjectMapper, аннотации, custom сериализаторы/десериализаторы, полиморфизм, дженерики, даты, streaming API, интеграция со Spring, производительность."
tags:
  - interview
  - programming-languages
  - java-jackson-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Jackson"
  - "JSON"
  - "Jackson interview"
prerequisites:
  - "[[java-jackson]]"
next: []
updated: "2026-11-07"
---
# Вопросы на собеседовании: `Jackson`

`Jackson` — де-факто стандартная библиотека JSON в экосистеме Java. На backend-собеседованиях спрашивают о `ObjectMapper`, ключевых аннотациях, кастомных сериализаторах, полиморфизме и нюансах интеграции со `Spring Boot`.

## Полезные ссылки

### Официальная документация
- [Jackson GitHub](https://github.com/FasterXML/jackson)
- [Jackson Databind Javadoc](https://fasterxml.github.io/jackson-databind/javadoc/2.15/)
- [Jackson Annotations Wiki](https://github.com/FasterXML/jackson-annotations/wiki)
- [Jackson 3 Migration Guide](https://github.com/FasterXML/jackson/blob/main/jackson3/MIGRATING_TO_JACKSON_3.md) — официальный разбор несовместимостей 2 → 3
- [Spring Boot 4.1: JSON](https://docs.spring.io/spring-boot/4.1/reference/features/json.html). Jackson 3 по умолчанию и временная поддержка Jackson 2

### Baeldung
- [Jackson Annotation Examples](https://www.baeldung.com/jackson-annotations)
- [Intro to the Jackson ObjectMapper](https://www.baeldung.com/jackson-object-mapper-tutorial)
- [Jackson — Custom Serializer](https://www.baeldung.com/jackson-custom-serialization)
- [Getting Started with Deserialization in Jackson](https://www.baeldung.com/jackson-deserialization)
- [Spring Boot: Customize the Jackson ObjectMapper](https://www.baeldung.com/spring-boot-customize-jackson-objectmapper)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое `Jackson` и из каких модулей он состоит?](#q1)
- [Q2. Что такое `ObjectMapper` и как его использовать?](#q2)
- [Q3. Нужно ли создавать новый `ObjectMapper` на каждый запрос?](#q3)
- [Q4. Какие у `Jackson` три API для работы с JSON?](#q4)
- [Q5. Как прочитать JSON в `Map` или `List`?](#q5)

**Конфигурация ObjectMapper**
- [Q6. Как настроить `Jackson`, чтобы он не падал на unknown properties?](#q6)
- [Q7. Какие флаги `SerializationFeature` / `DeserializationFeature` важны?](#q7)
- [Q8. Как включить pretty-print?](#q8)
- [Q9. Как настроить стратегию именования полей (`snake_case`)?](#q9)

**Ключевые аннотации**
- [Q10. Что делают `@JsonProperty`, `@JsonIgnore` и `@JsonIgnoreProperties`?](#q10)
- [Q11. Зачем нужны `@JsonCreator` и `@JsonValue`?](#q11)
- [Q12. Что делает `@JsonInclude`?](#q12)
- [Q13. Что такое `@JsonFormat` и для чего нужен?](#q13)
- [Q14. В чём разница между `@JsonSetter` и `@JsonGetter`?](#q14)
- [Q15. Что делает `@JsonAlias`?](#q15)

**Дженерики и TypeReference**
- [Q16. Как десериализовать `List<Foo>` или сложный generic-тип?](#q16)
- [Q17. Что произойдёт при чтении через `readValue(json, List.class)`?](#q17)

**Кастомные сериализаторы**
- [Q18. Как написать кастомный сериализатор?](#q18)
- [Q19. Как написать кастомный десериализатор?](#q19)
- [Q20. Как вызвать default-сериализатор из кастомного?](#q20)
- [Q21. Что такое `Module` / `SimpleModule` в `Jackson`?](#q21)

**Полиморфизм**
- [Q22. Как сериализовать полиморфную иерархию классов?](#q22)
- [Q23. Что такое Default Typing и почему он опасен?](#q23)

**Даты и специальные типы**
- [Q24. Почему `LocalDateTime` сериализуется как массив и как это исправить?](#q24)
- [Q25. Как работать с `BigDecimal` в JSON?](#q25)

**Streaming и Tree API**
- [Q26. Когда использовать Streaming API (`JsonParser`/`JsonGenerator`)?](#q26)
- [Q27. Что такое Tree Model (`JsonNode`)?](#q27)

**Spring и JSON Views**
- [Q28. Как настроить `ObjectMapper` в Spring Boot?](#q28)
- [Q29. Что такое `@JsonView` и когда его использовать?](#q29)

**Производительность и ошибки**
- [Q30. Частые ошибки `Jackson` и как их диагностировать?](#q30)
- [Q31. Насколько `Jackson` быстр и когда использовать альтернативы?](#q31)
- [Q32. Что проверить при миграции Jackson 2 → 3 и Spring Boot 3 → 4?](#q32)

<a id="q1"></a>
## Q1. Что такое `Jackson` и из каких модулей он состоит?

```text
Сервис на Java 21 использует Jackson. Один модуль читает и пишет токены JSON,
другой описывает метаданные на Java-классах, третий связывает JSON с DTO.
Контракт также содержит Instant. Сравните Jackson 2.18 и Jackson 3.1.
```

В `Jackson` входит набор Java-библиотек для (де)сериализации JSON (а также XML, YAML, CBOR, Smile). Spring Boot использует Jackson как стандартный JSON-mapper при подходящих зависимостях и автонастройке.

Ключевая идея архитектуры — **разделение на слои**. Низкоуровневое потоковое ядро (`jackson-core`) ничего не знает про аннотации и POJO; поверх него `jackson-databind` строит привязку объектов, а отдельные datatype-модули добавляют поддержку конкретных типов (`java.time`, `Optional`, Kotlin). Поэтому Jackson легко расширять, не трогая ядро.

Основные модули:

| Модуль | Что делает |
|---|---|
| `jackson-core` | потоковое чтение/запись (`JsonParser`, `JsonGenerator`) |
| `jackson-annotations` | аннотации (`@JsonProperty`, `@JsonIgnore`, ...) |
| `jackson-databind` | `ObjectMapper`, POJO ↔ JSON |
| `jackson-datatype-jsr310` | поддержка `java.time` (`LocalDateTime`, `Instant`) |
| `jackson-datatype-jdk8` | `Optional` и его примитивные варианты, запись `Stream` |
| `jackson-module-parameter-names` | имена параметров конструктора без `@JsonProperty` |
| `jackson-module-kotlin` | поддержка Kotlin data class |

Строки про `jsr310`, `jdk8` и `parameter-names` описывают модули Jackson 2. В Jackson 3 они вошли в databind. Поддержка Kotlin остаётся отдельным модулем. Boot 3 с `spring-boot-starter-json` готовит mapper на Jackson 2, а Boot 4 по умолчанию использует Jackson 3. Проверьте classpath для дополнительных модулей. [Модули Java 8](https://github.com/FasterXML/jackson-modules-java8)

<a id="q2"></a>
## Q2. Что такое `ObjectMapper` и как его использовать?

```java
// Java 21, Jackson 2.18, standalone, стандартные настройки.
record User(long id, String name) {}
User original = new User(7, "Ada");
String input = "{\"id\":7,\"name\":\"Ada\"}";
// Нужны JSON-строка из original и объект User из input.
```

`ObjectMapper` служит центральным классом data binding: он превращает POJO в JSON (`writeValue*`) и JSON в POJO (`readValue`). По сути это фасад над всем механизмом сериализации, хранящий конфигурацию (фичи, модули, naming strategy) и кэши сериализаторов и десериализаторов.

```java
ObjectMapper mapper = new ObjectMapper();
User original = new User(7, "Ada");

// сериализация
String json = mapper.writeValueAsString(original);          // POJO → String
mapper.writeValue(new File("user.json"), original);         // → File
byte[] bytes = mapper.writeValueAsBytes(original);          // → byte[]

// десериализация
User user = mapper.readValue(json, User.class);         // String → POJO
User user2 = mapper.readValue(new File("user.json"), User.class);
User user3 = mapper.readValue(inputStream, User.class);
```

Строка содержит объект с ключами `id` и `name`. При чтении получим `new User(7, "Ada")`.

**Потокобезопасность Jackson 2.** `ObjectMapper` безопасно вызывать из многих потоков **только после** того, как конфигурация завершена. Настройте mapper один раз при старте и переиспользуйте его как singleton. Одновременные вызовы `configure` или `registerModule` во время обработки запросов нарушают этот контракт. В Jackson 3 конфигурация mapper неизменяема после сборки через builder.

<a id="q3"></a>
## Q3. Нужно ли создавать новый `ObjectMapper` на каждый запрос?

```text
Jackson 2.18, один набор модулей и настроек для всех HTTP-запросов.
Потоки многократно читают и пишут одни и те же типы. В режиме диагностики
лишь одному ответу нужны отступы. Конфигурацию можно завершить до первого запроса.
```

Нет. При первой (де)сериализации типа `ObjectMapper` анализирует его структуру и кэширует нужные обработчики. Новый mapper на каждый запрос не использует прогретый кэш и добавляет работу на горячем пути. Размер потерь зависит от типов и нагрузки, его проверяют измерением.

Переиспользуйте mapper для каждого стабильного набора настроек. Пример отдельного bean для Jackson 2:

```java
@Configuration
public class JacksonConfig {
    @Bean
    public ObjectMapper objectMapper() {
        return JsonMapper.builder()
                .addModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .build();
    }
}
```

Если нужны разные настройки для отдельных вызовов, используй неизменяемые `ObjectReader` и `ObjectWriter`. Для другой конфигурации mapper можно создать отдельно или через `mapper.copy()` в Jackson 2. Копия стоит примерно как новый mapper и не является дешёвым способом получить варианты на каждый запрос.

<a id="q4"></a>
## Q4. Какие у `Jackson` три API для работы с JSON?

```text
A. Вход: поток с большим JSON-массивом. Обрабатываем элементы по одному.
B. Вход: небольшой JSON переменной структуры. Нужен повторный доступ к узлам
   по разным путям без повторного чтения входного потока.
C. Вход: JSON известной схемы. На выходе нужен типизированный Java DTO.
```

Это три уровня абстракции — от управления токенами до привязки Java-объектов. Выбор зависит от структуры данных, потребления памяти и нужного контроля над обработкой.

1. **Streaming API** (`jackson-core`) — низкий уровень, чтение/запись токен за токеном через `JsonParser` / `JsonGenerator`. Позволяет обрабатывать документ постепенно, если приложение само не накапливает его целиком.
2. **Tree Model** (`JsonNode`) — весь JSON загружается в дерево узлов (`JsonNode`, `ObjectNode`, `ArrayNode`). Гибко, не требует заранее известного класса, но нет типизации — лазаешь по узлам вручную.
3. **Data Binding** (`ObjectMapper`) — автоматическое POJO ↔ JSON поверх потокового ядра. Подходит, когда структура известна и нужен готовый Java-объект.

```java
// Три независимых примера; для tree и binding json = "{\"name\":\"Ada\"}".
// streaming
JsonFactory f = new JsonFactory();
try (JsonParser p = f.createParser(json)) {
    while (p.nextToken() != null) { /* ... */ }
}

// tree
JsonNode root = mapper.readTree(json);
String name = root.path("name").asText();

// databind
User u = mapper.readValue(json, User.class);
```

У потокового парсера есть метод `readValueAs(User.class)`. Созданный через `mapper.getFactory()` парсер делегирует этот вызов установленному codec. У `new JsonFactory()` без codec этот вызов завершится `IllegalStateException`.

Для обычной модели удобно data binding; tree полезен при динамичной структуре; streaming — при постепенной обработке крупных данных.

<a id="q5"></a>
## Q5. Как прочитать JSON в `Map` или `List`?

```java
// Jackson 2.18, обычный mapper без модулей и особых правил чтения.
String object = "{\"id\":7}";
String array = "[{\"id\":7}]";
// Для object достаточно Map. Для array нужна полная сигнатура List<Map<String, Object>>.
```

Когда структура заранее неизвестна, JSON удобно разобрать в `Map`/`List` обобщённых типов:

```java
Map<?, ?> m = mapper.readValue(object, Map.class);
List<Map<String, Object>> list = mapper.readValue(array, new TypeReference<>() {});
```

Разница в том, насколько Jackson знает тип элементов. `Map.class` теряет generic-параметры из-за type erasure, но может содержать вложенные `Map` и `List` с нетипизированными значениями. Если нужен конкретный вложенный generic-тип (`List<Map<String, Object>>`), его передают через `TypeReference` — анонимный подкласс сохраняет полную сигнатуру.

<a id="q6"></a>
## Q6. Как настроить `Jackson`, чтобы он не падал на unknown properties?

```java
// Jackson 2.18, новый ObjectMapper без Spring, модулей и аннотаций.
record User(long id) {}
String input = "{\"id\":7,\"nickname\":\"Ada\"}";
// Для User допустимы nickname и любые будущие неизвестные ключи,
// например timezone. Остальные DTO должны остаться строгими.
```

Для этого DTO достаточно `@JsonIgnoreProperties(ignoreUnknown = true)`. Чтение даст `User(7)`, а остальные классы сохранят строгую настройку. У чистого Jackson 2 `FAIL_ON_UNKNOWN_PROPERTIES` включён по умолчанию: неизвестное поле вызывает `UnrecognizedPropertyException`. В Jackson 3 этот флаг по умолчанию выключен; Spring Boot также может задать своё значение. Проверь настройку конкретного mapper. Для потребителя расширяемого внешнего API неизвестные поля можно игнорировать, если это допускает контракт.

Глобально:

```java
mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
```

Для конкретного класса:

```java
@JsonIgnoreProperties(ignoreUnknown = true)
public class User { /* ... */ }
```

В Spring Boot — через `application.yml`:

```yaml
spring:
  jackson:
    deserialization:
      fail-on-unknown-properties: false
```

В строгом контракте включённая проверка помогает поймать опечатки. В расширяемом внешнем API её часто отключают после оценки совместимости.

<a id="q7"></a>
## Q7. Какие флаги `SerializationFeature` / `DeserializationFeature` важны?

```java
// Jackson 2.18, standalone. Меняем только правило чтения null для примитивов.
record Item(int count) {}
String input = "{\"count\":null}";
ObjectMapper mapper = new ObjectMapper();
// Первый запуск со стандартной конфигурацией. Второй должен отклонить этот вход.
```

Это два enum-набора булевых переключателей, которыми тонко настраивают поведение mapper-а: `SerializationFeature` влияет на запись (POJO → JSON), `DeserializationFeature` — на чтение (JSON → POJO). Знать наизусть весь список не нужно, но несколько флагов реально решают типовые проблемы прода.

**SerializationFeature:**

| Флаг | Значение |
|---|---|
| `WRITE_DATES_AS_TIMESTAMPS` | формат дат как timestamp или строка; для `LocalDateTime` с `JavaTimeModule` возможен массив |
| `INDENT_OUTPUT` | pretty-print |
| `FAIL_ON_EMPTY_BEANS` | сообщать об ошибке, если стандартный сериализатор не нашёл пригодных для записи свойств и нет явного описания сериализации |
| `WRITE_NULL_MAP_VALUES` | устаревший флаг Jackson 2 для null-значений в `Map`. В новом коде задают включение содержимого через `JsonInclude` |

**DeserializationFeature:**

| Флаг | Значение |
|---|---|
| `FAIL_ON_UNKNOWN_PROPERTIES` | падать на неизвестных полях; дефолт различается между Jackson 2 и 3 |
| `FAIL_ON_NULL_FOR_PRIMITIVES` | ошибка на null для примитива; в чистом Jackson 2 выключен, в Jackson 3 включён |
| `ACCEPT_SINGLE_VALUE_AS_ARRAY` | `"tags": "one"` → `List.of("one")` |
| `READ_UNKNOWN_ENUM_VALUES_AS_NULL` | неизвестный enum → null |

В условии чистый Jackson 2 прочитает `Item(0)`. Если включить
`DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` до первого чтения, тот же
`null` даст ошибку привязки. В Jackson 3 этот флаг уже включён по умолчанию,
а настройка записи дат переехала в `DateTimeFeature`.
[Изменения умолчаний Jackson 3](https://github.com/FasterXML/jackson/blob/main/jackson3/MIGRATING_TO_JACKSON_3.md#5-default-config-setting-changes)

<a id="q8"></a>
## Q8. Как включить pretty-print?

```text
Jackson 2.18. Общий mapper уже работает в нескольких потоках.
Обычный ответ для {"id":7,"name":"Ada, Jr."} должен оставаться компактным.
Только одно диагностическое представление нужно записать с переносами и отступами.
После разбора оба представления должны давать одинаковое JSON-дерево.
```

Есть два способа — точечный (на один вызов) и глобальный (на весь mapper):

```java
String pretty = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);

// Jackson 2, глобально, до первого использования mapper
mapper.enable(SerializationFeature.INDENT_OUTPUT);
```

Точечный writer запишет те же поля с отступами и переносами, а общий mapper сохранит компактный вывод. Вставка отступа после каждой запятой затронет и значение `"Ada, Jr."`. Pretty printer форматирует границы JSON-токенов и сохраняет строку. Отступы увеличивают размер представления до сжатия.

<a id="q9"></a>
## Q9. Как настроить стратегию именования полей (`snake_case`)?

```java
// Jackson 2.18, standalone. Обычная видимость свойств, без @JsonProperty.
record User(String firstName) {}
User user = new User("Ada");
String input = "{\"first_name\":\"Ada\"}";
// Один контракт требует snake_case в обе стороны. Имена остальных DTO сохраняются.
```

В Java поля принято писать в camelCase, а многие JSON-API ожидают snake_case. `PropertyNamingStrategy` автоматически переименовывает свойства в обе стороны, чтобы не расставлять `@JsonProperty` на каждом поле. Задать её можно на трёх уровнях: глобально, через Spring-конфиг или локально аннотацией.

Глобально на mapper-е:

```java
mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
// или
mapper.setPropertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE);
```

Spring Boot `application.yml`:

```yaml
spring:
  jackson:
    property-naming-strategy: SNAKE_CASE
```

Запись `User("Ada")` даёт `{"first_name":"Ada"}`. Чтение такого объекта возвращает `User("Ada")`.

Локально — через аннотацию:

```java
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record User(String firstName) {}
```

<a id="q10"></a>
## Q10. Что делают `@JsonProperty`, `@JsonIgnore` и `@JsonIgnoreProperties`?

```text
Jackson 2.18, стандартный mapper. User имеет доступные для чтения и записи
username и passwordHash. Вход и выход используют ключ user_name для username.
passwordHash исключён из обоих направлений. Вход может иметь незнакомый ключ,
который должен игнорироваться только для User.
```

Все три управляют тем, какие поля и под какими именами попадают в JSON, но отличаются уровнем и направлением действия:

- `@JsonProperty("name")` — переопределяет имя JSON-поля для свойства. На параметре конструктора может явно задать имя, если Jackson не получает его из метаданных Java; для record это не универсальное требование.
- `@JsonIgnore` обычно исключает логическое свойство в обе стороны. Явный `@JsonProperty` на другом accessor может сделать свойство однонаправленным.
- `@JsonIgnoreProperties({"password"})` задаёт игнорирование по именам на уровне класса. Параметры `allowGetters` и `allowSetters` позволяют отдельно сохранить одно направление.
- `@JsonIgnoreProperties(ignoreUnknown = true)` — другой смысл того же аннотатора: не падать на лишних полях во входящем JSON (локальный аналог `FAIL_ON_UNKNOWN_PROPERTIES = false`).

```java
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    @JsonProperty("user_name")
    private String username;

    @JsonIgnore
    private String passwordHash;
}
```

**Рекомендация для чувствительных данных (PII, пароли):** надёжнее не прятать поля аннотациями в доменной модели, а отдавать наружу отдельный DTO, где этих полей просто нет — так секрет не утечёт даже при случайной сериализации.

<a id="q11"></a>
## Q11. Зачем нужны `@JsonCreator` и `@JsonValue`?

```java
// Jackson 2.18, standalone. В API значение статуса является JSON-строкой.
record Status(String code) {
    // Допустимые коды: A и I. Любой другой код конструктор отклоняет.
    Status {
        if (!"A".equals(code) && !"I".equals(code)) throw new IllegalArgumentException(code);
    }
}
Status status = new Status("A");
String input = "\"I\"";
// Требуется round trip скаляра, без стороннего модуля.
```

Эти аннотации помогают задать скалярное представление value object или enum. `@JsonValue` выбирает значение для записи; `@JsonCreator` может указать конструктор или фабрику для чтения. Для обычного POJO с таким представлением обратный путь часто требует creator. Для enum Jackson также может использовать значение `@JsonValue` при десериализации без отдельного `@JsonCreator`.

`@JsonValue` помечает метод или поле, значение которого пойдёт в JSON вместо всего объекта:

```java
public enum Status {
    ACTIVE("A"), INACTIVE("I");
    private final String code;
    Status(String code) { this.code = code; }

    @JsonValue
    public String getCode() { return code; }        // сериализуется как "A"
}
```

`@JsonCreator` помечает фабричный метод или конструктор, через который Jackson восстанавливает объект из этого скалярного значения:

```java
// Внутри enum Status
@JsonCreator(mode = JsonCreator.Mode.DELEGATING)
public static Status from(String code) {
    for (Status s : values()) if (s.code.equals(code)) return s;
    throw new IllegalArgumentException(code);
}
```

Для record из условия аннотируйте canonical constructor как делегирующий creator, а accessor `code()` как `@JsonValue`. Тогда запись `new Status("A")` даёт JSON-строку `"A"`, а чтение `"I"` даёт `new Status("I")`. Режим `DELEGATING` передаёт creator всё входное значение.

Типичное применение: value objects (`Email`, `Money`), enum с кодами, wrapper-типы UUID.

<a id="q12"></a>
## Q12. Что делает `@JsonInclude`?

```java
// Jackson 2.18, стандартный mapper, без фильтров и других аннотаций.
@JsonInclude(JsonInclude.Include.NON_NULL)
record User(String name, String city, Integer age) {}
User user = new User(null, "", 0);
// Какие свойства появятся при записи user?
```

Определяет, какие «пустые» значения **исключать** из выходного JSON. Это и про размер ответа (не гнать клиенту десятки `null`-полей), и про чистоту контракта. Действует только при сериализации.

```java
@JsonInclude(JsonInclude.Include.NON_NULL)
public class User {
    public String name;       // null → поле пропускается
    public Integer age;
}
```

Значения:

| Значение | Что пропускается |
|---|---|
| `ALWAYS` | всегда сериализовать |
| `NON_NULL` | null |
| `NON_ABSENT` | null, пустой `Optional` |
| `NON_EMPTY` | null, пустая `Collection`/`Map`/`String` |
| `NON_DEFAULT` | значения по умолчанию класса |

В условии результат содержит `city: ""` и `age: 0`. Пропускается только `name`. Для property-level и глобального `NON_DEFAULT` набор исключаемых значений может отличаться от сравнения с экземпляром класса по умолчанию. Для глобального `NON_NULL` в Jackson 2 вызовите `mapper.setSerializationInclusion(Include.NON_NULL);`.

<a id="q13"></a>
## Q13. Что такое `@JsonFormat` и для чего нужен?

```java
// Jackson 2.18, JavaTimeModule, без других аннотаций и модулей.
record Event(@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
             LocalDateTime startedAt) {}
Event event = new Event(LocalDateTime.of(2026, 4, 20, 12, 0, 6));
String input = "{\"startedAt\":\"2026-04-20 12:00:06\"}";
// Как работает локальный формат при записи event и чтении input?
```

Задаёт форму и формат конкретного значения при (де)сериализации, переопределяя глобальные настройки mapper-а локально. Чаще всего нужен для дат, но `shape` управляет представлением и других типов — например, enum можно записать числом (ordinal).

```java
public class Event {
    @JsonFormat(shape = JsonFormat.Shape.STRING,
                pattern = "yyyy-MM-dd HH:mm:ss")
    public LocalDateTime startedAt;

    @JsonFormat(shape = JsonFormat.Shape.NUMBER_INT)
    public Color color;       // enum как ordinal
}
```

Для `Event` из условия запись даёт `{"startedAt":"2026-04-20 12:00:06"}`. Чтение восстанавливает то же локальное время. Конкретные значения `shape` зависят от обработчика типа. `shape` выбирает категорию (STRING / NUMBER / ARRAY / OBJECT). `pattern` задаёт формат значения. У `LocalDateTime` нет часового пояса: параметр `timezone` не превращает его в момент времени UTC. Для зонного контракта выбирают подходящий тип, например `OffsetDateTime` или `Instant`.

<a id="q14"></a>
## Q14. В чём разница между `@JsonSetter` и `@JsonGetter`?

```text
Jackson 2.18, стандартный mapper. У Temperature приватное поле kelvin.
Вход {"celsius":0} должен вызвать setFromCelsius(double c), который сохраняет c + 273.15.
Выход берёт значение из getKelvin() под ключом kelvin. Других доступных свойств нет.
Как задать разные имена входа и выхода?
```

Это однонаправленные версии `@JsonProperty`. Обычный `@JsonProperty` задаёт имя сразу для чтения и записи; здесь же направление разделено:

- `@JsonGetter("name")` — действует только при сериализации (вешается на getter).
- `@JsonSetter("name")` — действует только при десериализации (вешается на setter).

Это нужно в редком, но реальном случае, когда имя поля в JSON для чтения и для записи должно различаться, либо когда логика входа и выхода разная:

```java
public class Temperature {
    private double kelvin;
    @JsonSetter("celsius")
    public void setFromCelsius(double c) { this.kelvin = c + 273.15; }

    @JsonGetter("kelvin")
    public double getKelvin() { return kelvin; }
}
```

Чтение `{"celsius":0}` и последующая запись дают `{"kelvin":273.15}`.

<a id="q15"></a>
## Q15. Что делает `@JsonAlias`?

```java
// Jackson 2.18, без стратегии переименования и других аннотаций.
record User(@JsonAlias({"firstName", "first_name", "fn"}) String name) {}
String oldInput = "{\"first_name\":\"Ada\"}";
String newInput = "{\"name\":\"Ada\"}";
// Читаем каждый вход отдельно как User и снова сериализуем.
```

Разрешает принимать поле под несколькими именами **только при десериализации**:

```java
public record User(@JsonAlias({"firstName", "first_name", "fn"}) String name) {}
```

Оба входа из условия дают `new User("Ada")`, повторная запись даёт `{"name":"Ada"}`. `@JsonAlias` позволяет принимать прежние имена при миграции API. При записи остается каноническое имя `name`.

<a id="q16"></a>
## Q16. Как десериализовать `List<Foo>` или сложный generic-тип?

```java
// Jackson 2.18, Java 21. Стандартное чтение, без кастомных десериализаторов.
record User(String name) {}
String input = "[{\"name\":\"Ada\"}]";
// Элементы результата должны иметь тип User. Как передать полный тип List<User>?
```

Из-за type erasure в рантайме от `List<User>` остаётся просто `List` — параметр `User` стирается. Чтобы донести его до Jackson, используют `TypeReference`: это анонимный подкласс, и информация о типе-параметре сохраняется в его суперклассе через рефлексию (`getGenericSuperclass`). Поэтому важны и фигурные скобки `{}` — без них анонимного класса не возникнет.

```java
List<User> users = mapper.readValue(input, new TypeReference<List<User>>() {});
// Для отдельного входа ordersJson = "{\"open\":[{\"id\":1}]}" и record Order(int id).
Map<String, List<Order>> map =
    mapper.readValue(ordersJson, new TypeReference<>() {});
```

Альтернатива — собрать тип программно через `TypeFactory` (удобно, когда тип элемента известен только в рантайме):

```java
JavaType type = mapper.getTypeFactory()
        .constructCollectionType(List.class, User.class);
List<User> users = mapper.readValue(input, type);
```

<a id="q17"></a>
## Q17. Что произойдёт при чтении через `readValue(json, List.class)`?

```java
// Jackson 2.18, стандартный mapper, без кастомного связывания типов.
record User(String name) {}
String input = "[{\"name\":\"Ada\"}]";
List<?> values = new ObjectMapper().readValue(input, List.class);
// Определите тип values.get(0) и результат приведения к User.
```

```java
List<?> list = mapper.readValue(input, List.class);
User first = (User) list.get(0); // ClassCastException
```

Причина та же — type erasure: из `List.class` Jackson видит только «это список», но не знает, во что разбирать его элементы. Когда целевой тип элемента неизвестен, Jackson по умолчанию разбирает каждый JSON-объект в `LinkedHashMap` (порядок ключей сохраняется). Снаружи код компилируется, а вот `ClassCastException` прилетит позже — когда ты обратишься к элементу как к `User`.

**Фикс:** всегда передавать полный тип — через `TypeReference` или `constructCollectionType`.

<a id="q18"></a>
## Q18. Как написать кастомный сериализатор?

```java
// Jackson 2.18, Java 21. Прежний тип Money менять необязательно.
record Money(BigDecimal amount, Currency currency) {}
Money money = new Money(new BigDecimal("19.90"), Currency.getInstance("USD"));
// Требование контракта: {"amount":"19.90","currency":"USD"}.
// amount передаётся строкой со всеми десятичными знаками.
```

Когда стандартного отображения «поле → JSON-ключ» недостаточно (нестандартное представление типа, агрегация нескольких полей), наследуешь `StdSerializer<T>` и в методе `serialize` вручную выписываешь нужный JSON через `JsonGenerator`:

```java
public class MoneySerializer extends StdSerializer<Money> {
    public MoneySerializer() { super(Money.class); }

    @Override
    public void serialize(Money value, JsonGenerator gen, SerializerProvider sp) throws IOException {
        gen.writeStartObject();
        gen.writeStringField("amount", value.amount().toPlainString());
        gen.writeStringField("currency", value.currency().getCurrencyCode());
        gen.writeEndObject();
    }
}
```

Запись `money` даёт `{"amount":"19.90","currency":"USD"}`. Зарегистрировать сериализатор можно двумя путями. Аннотация подходит для своего класса. Модуль позволяет подключать сериализатор стороннего типа в выбранных mapper.

```java
// вариант 1: аннотацией на классе
@JsonSerialize(using = MoneySerializer.class)
public record Money(BigDecimal amount, Currency currency) {}

// вариант 2: через модуль
SimpleModule module = new SimpleModule();
module.addSerializer(Money.class, new MoneySerializer());
mapper.registerModule(module);
```

<a id="q19"></a>
## Q19. Как написать кастомный десериализатор?

```java
// Jackson 2.18, Java 21. Внешний контракт передаёт сумму строкой.
record Money(BigDecimal amount, Currency currency) {}
String input = "{\"amount\":\"19.90\",\"currency\":\"USD\"}";
// Известно, что оба поля присутствуют, amount десятичный, currency валидный.
// Нужно сохранить scale суммы и получить объект Money.
```

Зеркально сериализатору: наследуешь `StdDeserializer<T>` и в `deserialize` сам собираешь объект из входного JSON. Здесь два стиля — либо читать JSON в дерево (`readTree`) и доставать узлы, как ниже (проще, но загружает фрагмент в память), либо идти по токенам через `JsonParser` (быстрее для крупных объектов).

```java
public class MoneyDeserializer extends StdDeserializer<Money> {
    public MoneyDeserializer() { super(Money.class); }

    @Override
    public Money deserialize(JsonParser p, DeserializationContext ctx) throws IOException {
        JsonNode node = p.getCodec().readTree(p);
        BigDecimal amount = new BigDecimal(node.get("amount").asText());
        Currency currency = Currency.getInstance(node.get("currency").asText());
        return new Money(amount, currency);
    }
}
```

Для заданного корректного JSON результат содержит `new BigDecimal("19.90")` со scale 2 и `Currency.getInstance("USD")`. Пример рассчитан на указанную схему. На границе API проверяйте наличие и тип узлов и переводите ошибочные значения в диагностику входа. Регистрация через `@JsonDeserialize(using = ...)` или `SimpleModule.addDeserializer(...)`.

<a id="q20"></a>
## Q20. Как вызвать default-сериализатор из кастомного?

```text
Jackson 2.18.2, standalone, стандартное включение свойств, без аннотаций
и контекстных настроек. Корневой объект задан как record User(int id, String name) {}
со значением new User(7, null). Стандартный bean-сериализатор пишет объект целиком.

В первом сценарии нужно зарегистрировать обёртку для метрики успешной записи.
На первом writeValueAsString у нового mapper кэш сериализаторов пуст.
Обёртка должна сохранить стандартный жизненный цикл исходного сериализатора
и тот же JSON, включая ключ name со значением JSON null.
Во втором, отдельном сценарии нужно добавить поле schema на уровне полей User,
сохранив остальные поля. Как различаются решения?
```

Если нужен свой сериализатор с сохранением стандартной записи объекта, получи исходный сериализатор через `BeanSerializerModifier.modifySerializer` и передай его в обёртку. Подготовленный делегат при вызове `serialize(value, gen, provider)` запишет стандартный JSON для объекта. Нельзя безусловно вызвать `gen.writeStringField` после этого вызова: делегат уже закрыл объект.

```java
record User(int id, String name) {}
User user = new User(7, null);
ObjectMapper mapper = new ObjectMapper();
SimpleModule module = new SimpleModule();
module.setSerializerModifier(new BeanSerializerModifier() {
    @Override
    public JsonSerializer<?> modifySerializer(SerializationConfig config,
            BeanDescription type, JsonSerializer<?> original) {
        if (type.getBeanClass() != User.class) return original;
        return new UserSerializer(original);
    }
});
mapper.registerModule(module);
String json = mapper.writeValueAsString(user);
// Для сравнения запиши тот же user через отдельный новый ObjectMapper без модуля.

// Для корневого User без @JsonTypeInfo и без контекстных настроек свойства.
final class UserSerializer extends JsonSerializer<User> implements ResolvableSerializer {
    private final JsonSerializer<Object> delegate;

    @SuppressWarnings("unchecked")
    UserSerializer(JsonSerializer<?> original) {
        this.delegate = (JsonSerializer<Object>) original;
    }

    @Override
    public void resolve(SerializerProvider provider) throws JsonMappingException {
        if (delegate instanceof ResolvableSerializer resolvable) {
            resolvable.resolve(provider);
        }
    }
    @Override
    public void serialize(User value, JsonGenerator gen,
            SerializerProvider provider) throws IOException {
        delegate.serialize(value, gen, provider);
        // Здесь можно обновить метрику успешной записи.
    }
}
```

Обычный mapper и mapper с этой обёрткой пишут `{"id":7,"name":null}`. Если оставить только делегирование `serialize` и убрать поддержку `ResolvableSerializer`, первый вызов с новым mapper запишет `{"id":7}`. Обе обёртки могут обновить метрику после успешной записи, но во втором случае теряется ключ `name`.

При добавлении обработчика в кэш Jackson 2.18.2 вызывает `resolve` у зарегистрированного сериализатора, если тот реализует `ResolvableSerializer`. Стандартный bean-сериализатор при этом назначает обработчик `null` для свойства, которое нужно включить. Обёртка, передающая только `serialize`, пропускает этот шаг. На `new User(7, "Ada")` разницы в JSON можно не увидеть: обработчик ненулевого значения может быть найден при записи. Повторный lookup корневого `User` через provider из самой обёртки снова найдёт зарегистрированный обработчик. Для общей обёртки отдельно учитывай контекстную настройку и запись с идентификатором типа. [Кэш сериализаторов Jackson 2.18.2](https://github.com/FasterXML/jackson-databind/blob/jackson-databind-2.18.2/src/main/java/com/fasterxml/jackson/databind/ser/SerializerCache.java) · [Подготовка обработчиков свойств](https://github.com/FasterXML/jackson-databind/blob/jackson-databind-2.18.2/src/main/java/com/fasterxml/jackson/databind/ser/std/BeanSerializerBase.java)

Если нужно добавить поле в тот же JSON-объект, настрой виртуальное свойство через `@JsonAppend` или изменяй список `BeanPropertyWriter` в `BeanSerializerModifier.changeProperties`. Одна лишь обёртка вокруг готового сериализатора не даёт безопасно дописать поле после закрывающей скобки. Для этой отдельной ветки можно объявить виртуальное свойство через атрибут writer. Здесь `User` берётся из примера выше.

```java
@JsonAppend(attrs = @JsonAppend.Attr("schema"))
abstract class UserWithSchema {}

ObjectMapper schemaMapper = new ObjectMapper().addMixIn(User.class, UserWithSchema.class);
String jsonWithSchema = schemaMapper.writer()
        .withAttribute("schema", "v1")
        .writeValueAsString(new User(7, null));
```

В результате поля `id`, `name` и `schema` лежат на одном уровне. Значения соответственно равны `7`, JSON `null` и строке `"v1"`.

<a id="q21"></a>
## Q21. Что такое `Module` / `SimpleModule` в `Jackson`?

```text
Jackson 2.18.2, два новых ObjectMapper. Настройки применяются до первого вызова.
record Money(BigDecimal amount, Currency currency) {}
interface Shape {}
record Circle(int radius) implements Shape {}

У Money и Shape нет аннотаций и общей настройки. Первый mapper работает
с внешней схемой Money для USD. Домен примера ограничен суммами со scale 2,
которые в центах помещаются в long. Поле minorUnits содержит целое число
центов как JSON-число, поле ccy содержит строку "USD". Сумма 19.90 USD
соответствует документу {"minorUnits":1990,"ccy":"USD"} в обоих направлениях.
После чтения нужен равный Money, включая scale 2. Этот же mapper должен
читать {"radius":5} в объявленный Shape и получать Circle(5) без маркера типа.
Второй mapper сохраняет штатное чтение и запись Money и штатное поведение Shape.
Как сгруппировать настройки первого mapper?
```

`Module` объединяет расширения, которые регистрируются на конкретном mapper. `SimpleModule` в Jackson 2 позволяет задать обработчики чтения и записи по отдельности и связать абстрактный тип с конкретной реализацией. [API SimpleModule 2.18.2](https://javadoc.io/static/com.fasterxml.jackson.core/jackson-databind/2.18.2/com/fasterxml/jackson/databind/module/SimpleModule.html)

Следующий пример использует объявления из условия. Обработчики относятся к внешней схеме Q21. В Q18 и Q19 у суммы другая схема, со строковым полем `amount`.

```java
JsonSerializer<Money> centsWriter = new StdSerializer<Money>(Money.class) {
    @Override
    public void serialize(Money value, JsonGenerator gen, SerializerProvider provider)
            throws IOException {
        long cents = value.amount().movePointRight(2).longValueExact();
        gen.writeStartObject();
        gen.writeNumberField("minorUnits", cents);
        gen.writeStringField("ccy", value.currency().getCurrencyCode());
        gen.writeEndObject();
    }
};
JsonDeserializer<Money> centsReader = new StdDeserializer<Money>(Money.class) {
    @Override
    public Money deserialize(JsonParser parser, DeserializationContext context)
            throws IOException {
        JsonNode node = parser.readValueAsTree();
        JsonNode cents = node.path("minorUnits");
        if (!cents.isIntegralNumber() || !cents.canConvertToLong()
                || !"USD".equals(node.path("ccy").textValue())) {
            return context.reportInputMismatch(Money.class, "Expected long minorUnits and ccy USD");
        }
        return new Money(BigDecimal.valueOf(cents.longValue(), 2), Currency.getInstance("USD"));
    }
};
SimpleModule externalMoney = new SimpleModule("external-money");
externalMoney.addSerializer(Money.class, centsWriter);
externalMoney.addDeserializer(Money.class, centsReader);
externalMoney.addAbstractTypeMapping(Shape.class, Circle.class);

ObjectMapper first = new ObjectMapper().registerModule(externalMoney);
ObjectMapper second = new ObjectMapper();
Money original = new Money(new BigDecimal("19.90"), Currency.getInstance("USD"));
String external = first.writeValueAsString(original);
Money restored = first.readValue(external, Money.class);
Shape shape = first.readValue("{\"radius\":5}", Shape.class);
String standard = second.writeValueAsString(original);
```

У `first` документ содержит числовое `minorUnits: 1990` и строковое `ccy: "USD"`. `restored.equals(original)` возвращает `true`, а `restored.amount().scale()` равен 2. Параметр `2` в `BigDecimal.valueOf` восстанавливает scale независимо от числа завершающих нулей. Связь абстрактных типов позволяет получить `Circle(5)` без маркера типа. У `second` документ имеет штатную форму `{"amount":19.90,"currency":"USD"}`. Mapper читает эту форму обратно, а при чтении объекта с `radius` как `Shape` сообщает, что абстрактный тип создать нельзя.

Для контроля оставь у нового mapper тот же `centsWriter` и ту же связь Shape с Circle, но убери регистрацию `centsReader`. Запись Money и чтение Circle сохранятся. Чтение внешней схемы Money со штатными настройками даст `UnrecognizedPropertyException` на `minorUnits`, потому что стандартный reader ожидает компоненты record `amount` и `currency`. На схеме Q18–Q19 штатный reader, напротив, уже умеет преобразовать строку `"19.90"` в объявленный `BigDecimal` со scale 2. Потребность в отдельном reader определяется входным форматом.

В Jackson 2 доступны готовые `JavaTimeModule`, `Jdk8Module`, `ParameterNamesModule` и `KotlinModule`; `findAndRegisterModules()` ищет через `ServiceLoader` доступные модули, которые объявили себя провайдерами. В Jackson 3 поддержка основных типов Java 8 встроена, поэтому зависимости и регистрацию этих модулей при миграции пересматривают. Для своих расширений в Jackson 3 используют `JacksonModule` и `JsonMapper.builder().addModule(...)`.

<a id="q22"></a>
## Q22. Как сериализовать полиморфную иерархию классов?

```text
Jackson 2.18. API читает и пишет поле с объявленным типом Shape в DTO.
Ровно два известных подтипа: Circle(int radius) и Rectangle(int w, int h).
Входы используют {"type":"circle","radius":5} и {"type":"rect","w":10,"h":20}.
Неизвестный маркер должен отклоняться. Default Typing выключен, сторонних подтипов нет.
```

Проблема: при десериализации поля типа `Shape` Jackson по самому JSON не знает, какой конкретный подкласс создавать — `Circle` или `Rectangle`. Решение — записать в JSON дискриминатор (type-маркер) и заранее перечислить допустимые подтипы. За это отвечают две аннотации на базовом классе: `@JsonTypeInfo` задаёт, как и где хранить маркер, а `@JsonSubTypes` — белый список «имя ↔ класс»:

```java
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    property = "type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Circle.class,    name = "circle"),
    @JsonSubTypes.Type(value = Rectangle.class, name = "rect")
})
public sealed interface Shape permits Circle, Rectangle {}
public record Circle(int radius) implements Shape {}
public record Rectangle(int w, int h) implements Shape {}
public record Drawing(Shape shape) {}
```

Чтение первого объекта как `Shape` даёт `Circle(5)`. Для `Drawing(new Circle(5))` запись даёт `{"shape":{"type":"circle","radius":5}}`. Без fallback и дополнительных регистраций неизвестный маркер отклоняется, если включён стандартный для Jackson 2.18 `FAIL_ON_INVALID_SUBTYPE`. Примеры самих значений:

```json
{"type": "circle", "radius": 5}
{"type": "rect",   "w": 10, "h": 20}
```

Варианты `JsonTypeInfo.Id`:

| Id | Что пишется |
|---|---|
| `NAME` | логическое имя явно разрешённого подтипа. Его можно задать через `@JsonSubTypes` или явную регистрацию |
| `CLASS` | полное имя Java-класса. Связывает wire-формат с реализацией, для внешнего API выбирайте логические имена |
| `MINIMAL_CLASS` | сокращённый FQN |
| `CUSTOM` | свой резолвер |

`As.PROPERTY` (default) — отдельное поле, `As.WRAPPER_OBJECT` — обёртка `{"circle": {...}}`, `As.EXISTING_PROPERTY` — тип уже есть в payload.

<a id="q23"></a>
## Q23. Что такое Default Typing и почему он опасен?

```text
Jackson 2.18. Внешний JSON поступает в API с полиморфным полем Shape.
Контракт допускает ровно DTO Circle и Rectangle. Клиент вправе выбрать одну
из этих форм, но не произвольный Java-тип. Как ограничить разрешение типов?
```

Для внешнего API оставьте Default Typing выключенным и задайте явное отображение
`circle → Circle` и `rect → Rectangle` через `JsonTypeInfo.Id.NAME` и
`@JsonSubTypes` из Q22. Не добавляйте fallback на неизвестный маркер.
Проверяйте контракт на разрешённых DTO и на неизвестном логическом имени.

Default Typing применяется к значениям, которые охватывает выбранный режим.
В типичной конфигурации он переносит сведения о Java-типе в данные и расширяет
область, где mapper выбирает конкретный класс при чтении. При работе с внешним
входом важно ограничить именно разрешение подтипов. Проверка синтаксиса JSON
и отключение неизвестных полей эту задачу не решают.

Если старый внутренний контракт требует Default Typing, используйте отдельный
mapper и строгий `PolymorphicTypeValidator` с явным перечнем конкретных DTO.
Проверьте, что базовый тип сам по себе не разрешает сразу все его подтипы.
[FasterXML о выборе полиморфных типов](https://github.com/FasterXML/jackson-docs/wiki/JacksonPolymorphicDeserialization)

<a id="q24"></a>
## Q24. Почему `LocalDateTime` сериализуется как массив и как это исправить?

```java
// Jackson 2.18, standalone, без @JsonFormat и кастомного сериализатора.
var value = LocalDateTime.of(2026, 4, 20, 12, 0, 6);
var mapper = JsonMapper.builder().addModule(new JavaTimeModule())
        .enable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS).build();
// Сравните результат записи value с результатом при выключенном флаге.
```

В **Jackson 2** массив вида `[2026,4,20,12,0,6]` выдаёт сериализатор `LocalDateTime` из `JavaTimeModule`, когда включён `SerializationFeature.WRITE_DATES_AS_TIMESTAMPS`. `LocalDateTime` не имеет часового пояса, поэтому модуль представляет его компоненты массивом, а не одним числом timestamp. Без модуля современные Jackson 2 обычно сообщают, что тип `java.time` не поддерживается; отсутствие модуля **не является причиной массива**.

Для Jackson 2 зарегистрируйте модуль, если его нет, и отключите запись дат в timestamp-формате:

```java
mapper.registerModule(new JavaTimeModule());
mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
```

Для входа из условия при выключенном флаге результатом будет JSON-строка `"2026-04-20T12:00:06"`. В массиве компоненты секунд и долей секунды могут опускаться при нулевых значениях.

Spring Boot 3 обычно регистрирует `JavaTimeModule` из `jackson-datatype-jsr310` и настраивает даты как ISO-строки. В **Jackson 3** поддержка `java.time` встроена, а `DateTimeFeature.WRITE_DATES_AS_TIMESTAMPS` по умолчанию выключен. Если массив появился после своей настройки, проверьте именно этот флаг и локальный `@JsonFormat`; отдельный `JavaTimeModule` для Jackson 3 не нужен.

Для custom-форматов:

```java
@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy HH:mm")
private LocalDateTime startedAt;
```

<a id="q25"></a>
## Q25. Как работать с `BigDecimal` в JSON?

```java
// Jackson 2.18, стандартный mapper без модулей.
record Invoice(BigDecimal amount) {}
String input = "{\"amount\":1234567890.12345678901234567890}";
// Сравните чтение Invoice и Map<String, Object>.
// Контракт требует числовой JSON и точное десятичное значение.
```

По умолчанию `BigDecimal` сериализуется как JSON-число. При чтении прямо в поле `BigDecimal` Jackson сохраняет десятичное значение. Риск возникает, когда число сначала читают в нетипизированный `Object`, `Map<String, Object>` или `double`: дробь может пройти через двоичное представление и потерять точность.

Для нетипизированного чтения можно указать `BigDecimal` как тип дробных значений:

```java
mapper.enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);
```

Либо хранить как строку:

```java
@JsonFormat(shape = JsonFormat.Shape.STRING)
private BigDecimal amount;        // "19.99" вместо 19.99
```

В условии DTO сохраняет точное значение `1234567890.12345678901234567890`. В обычной нетипизированной карте будет `Double` с округлением. С указанным флагом в карте будет `BigDecimal`; записанное значение остаётся числом.

Для денежных значений сохраняй тип `BigDecimal` на всём пути обработки. Строковое представление допустимо, если его требует JSON-контракт; само по себе оно не исправит последующее преобразование в `double` у получателя.

<a id="q26"></a>
## Q26. Когда использовать Streaming API (`JsonParser`/`JsonGenerator`)?

```text
Jackson 2.18. InputStream содержит один большой JSON-массив объектов User.
Первые элементы выглядят как [{"id":7},{"id":8},...]. Каждый элемент мал.
В памяти нужно держать только очередной User. Обработчик сразу потребляет
элемент и не сохраняет его. Оборванный вход нужно считать ошибкой.
```

Используйте Streaming API для большого JSON-массива или потока записей, например NDJSON. Чтение в `List<User>` материализует весь список. При потоковом чтении рабочая память не зависит от числа элементов, если размер отдельного элемента ограничен и результаты сразу потребляются.

Типичный паттерн — пройти по массиву токенами, а каждый элемент всё же десериализовать через databind, чтобы не разбирать поля руками:

```java
try (JsonParser p = mapper.getFactory().createParser(input)) {
    if (p.nextToken() != JsonToken.START_ARRAY) {
        throw new IOException("Expected a JSON array");
    }
    ObjectReader reader = mapper.readerFor(User.class)
            .without(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
    for (JsonToken token; (token = p.nextToken()) != JsonToken.END_ARRAY; ) {
        if (token != JsonToken.START_OBJECT) {
            throw new IOException("Expected a User object inside the array");
        }
        User user = reader.readValue(p);
        process(user);
    }
    if (p.nextToken() != null) {
        throw new IOException("Unexpected content after the array");
    }
}
```

Для двух элементов из условия обработчик получит `User(7)`, затем `User(8)`. После `START_ARRAY` цикл читает первый объект и вызывает `process` для 7, затем повторяет шаг для 8. Только после `END_ARRAY` и проверки конца входа документ принят. Если поток оборвётся сразу после первого объекта, `process` для 7 уже выполнен, а чтение следующего токена завершится ошибкой. Внутри массива reader читает лишь один объект, поэтому следующий элемент или `END_ARRAY` допустимы. Оборванный JSON даёт ошибку. Уже обработанные элементы требуют отдельного контракта на повтор или откат.

<a id="q27"></a>
## Q27. Что такое Tree Model (`JsonNode`)?

```java
// Jackson 2.18, стандартный mapper.
String input = "{\"user\":{},\"tags\":[\"java\",\"json\"]}";
JsonNode root = new ObjectMapper().readTree(input);
// Сравните get("name") и path("name") на узле user.
// Как получить запасное имя и пройти по tags без DTO?
```

Tree Model представляет JSON в виде дерева `JsonNode`. Оно подходит для динамической структуры и выборки отдельных полей из документа, который помещается в память. Для выборочного чтения большого потока подходит Q26. Дерево можно как читать (`readTree`), так и строить с нуля (`createObjectNode`):

```java
JsonNode root = mapper.readTree(json);
String name = root.path("user").path("name").asText("unknown");
root.path("tags").forEach(n -> System.out.println(n.asText()));

ObjectNode obj = mapper.createObjectNode()
        .put("status", "ok")
        .put("count", 42);
obj.putArray("items").add(1).add(2).add(3);
```

Для отсутствующего `name` вызов `get` возвращает Java `null`, а `path` возвращает `MissingNode`. В примере `name` будет `"unknown"`; цикл напечатает `java` и `json`. При явном JSON `null` оба вызова возвращают `NullNode`. Если добавить только `"name":null` в объект `user`, то `root.path("user").path("name").isNull()` станет `true`, а `asText("unknown")` по-прежнему вернёт `"unknown"`.

<a id="q28"></a>
## Q28. Как настроить `ObjectMapper` в Spring Boot?

```text
Spring Boot 3.5 / Jackson 2 и Spring Boot 4.1 / Jackson 3.
В обоих вариантах MVC использует стандартный JSON-конвертер и mapper из Boot.
В приложении нет собственного bean mapper или builder. Нужно включить отступы
и сохранить существующую автонастройку. Какой путь подходит для каждой версии?
```

В **Spring Boot 3 с Jackson 2** Boot создаёт и настраивает `ObjectMapper`, поэтому обычно достаточно скорректировать его. Три способа — по нарастанию инвазивности: декларативно в `application.yml`, точечно через customizer и замена своим bean-ом. Примеры ниже относятся именно к этой связке версий.

**1. Через `application.yml`:**

```yaml
spring:
  jackson:
    serialization:
      write-dates-as-timestamps: false
      indent-output: false
    deserialization:
      fail-on-unknown-properties: false
    default-property-inclusion: non_null
    time-zone: UTC
    date-format: yyyy-MM-dd'T'HH:mm:ss.SSSXXX
```

**2. Через `Jackson2ObjectMapperBuilderCustomizer`:**

```java
@Bean
Jackson2ObjectMapperBuilderCustomizer jacksonCustomizer() {
    return builder -> builder
        .serializationInclusion(JsonInclude.Include.NON_NULL)
        .featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
}
```

**3. Полная замена — объявить свой `@Bean ObjectMapper`:**

```java
@Bean
@Primary
public ObjectMapper objectMapper() {
    return JsonMapper.builder()
            .addModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .build();
}
```

Для включения отступов через настройки в обоих вариантах используйте `spring.jackson.serialization.indent-output: true`. В примере YAML выше по умолчанию выбран компактный формат. `date-format` задаёт формат для типов, работающих через `DateFormat`; для `LocalDateTime` применяйте настройки Java Time или `@JsonFormat`.

**Для Boot 3.5:** `Jackson2ObjectMapperBuilderCustomizer` дополняет builder автонастроенного mapper без полной замены bean. При собственном `@Bean ObjectMapper` Boot отступает от создания своего mapper, и его настройки/регистрацию модулей нужно проверить отдельно.

**Для Spring Boot 4 с Jackson 3:** по умолчанию автоконфигурируется `JsonMapper`; для точечной донастройки используется `JsonMapperBuilderCustomizer`. Старый `Jackson2ObjectMapperBuilderCustomizer` относится к временной поддержке Jackson 2 и помечен deprecated. Порядок проверок при миграции приведён в Q32. Один и тот же вариант настройки отступов через Java имеет такой вид в каждом стеке.

```java
// Boot 3.5, SerializationFeature из com.fasterxml.jackson.databind
@Bean
Jackson2ObjectMapperBuilderCustomizer indentJackson2() {
    return builder -> builder.featuresToEnable(SerializationFeature.INDENT_OUTPUT);
}
```

```java
// Boot 4.1, SerializationFeature из tools.jackson.databind
@Bean
JsonMapperBuilderCustomizer indentJackson3() {
    return builder -> builder.enable(SerializationFeature.INDENT_OUTPUT);
}
```

Поправка проверяется по телу ответа реального MVC-конвертера. Оба callback настраивают builder соответствующего стека. [Boot 3.5](https://docs.spring.io/spring-boot/3.5/how-to/spring-mvc.html#howto.spring-mvc.customize-jackson-objectmapper) · [Boot 4.1](https://docs.spring.io/spring-boot/4.1/how-to/spring-mvc.html)

<a id="q29"></a>
## Q29. Что такое `@JsonView` и когда его использовать?

```java
// Jackson 2.18, DEFAULT_VIEW_INCLUSION явно выключен, без других фильтров.
interface Public {}
interface Internal extends Public {}
record User(@JsonView(Public.class) long id,
            @JsonView(Internal.class) String email,
            String locale) {}
var user = new User(7, "ada@example.test", "ru");
String input = "{\"id\":7,\"email\":\"ada@example.test\",\"locale\":\"ru\"}";
// Пишем через writerWithView(Public.class), затем через writerWithView(Internal.class).
// Читаем input как User через readerWithView(Public.class).
```

`@JsonView` позволяет из одного класса отдавать **разные наборы полей** в разных эндпоинтах, не заводя под каждый отдельный DTO. Поля помечаются маркер-интерфейсами («views»), а эндпоинт указывает активное представление. Аннотация может также ограничивать чтение входного JSON при активном view; её не следует считать валидацией запроса. Наследование интерфейсов выстраивает иерархию: `Internal extends Public` означает «внутреннее представление = публичные поля плюс внутренние».

```java
public class Views {
    public interface Public {}
    public interface Internal extends Public {}
}

public class User {
    @JsonView(Views.Public.class)   public Long id;
    @JsonView(Views.Public.class)   public String name;
    @JsonView(Views.Internal.class) public String email;
    @JsonView(Views.Internal.class) public String phone;
}
```

В Spring-контроллере:

```java
@GetMapping("/public/users/{id}")
@JsonView(Views.Public.class)
public User publicView(@PathVariable Long id) { /* ... */ }

@GetMapping("/internal/users/{id}")
@JsonView(Views.Internal.class)
public User internalView(@PathVariable Long id) { /* ... */ }
```

В условии `Public` даёт `{"id":7}`, а `Internal` даёт `{"id":7,"email":"ada@example.test"}`. Поле `locale` в обоих случаях скрыто, поскольку `DEFAULT_VIEW_INCLUSION` выключен. При чтении данного JSON с активным `Public` mapper создаёт `User(7, null, null)`. При включённом `DEFAULT_VIEW_INCLUSION` поле `locale` видно в обоих представлениях. Для чистого Jackson 2.18 флаг включён по умолчанию, в автонастроенном Boot 3.5 и чистом Jackson 3.1 он выключен. Без активного view маркировка полей сама по себе фильтрацию не включает. [Spring MVC JSON Views](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-methods/jackson.html#spring-mvc-jackson-jsonview)

Если наборы полей начинают жить по разным контрактам, удобнее отдельные DTO с [валидацией](../../../frameworks/java-frameworks/spring/spring-validation.md) и [маппингом](java-annotations-interview.md).

<a id="q30"></a>
## Q30. Частые ошибки `Jackson` и как их диагностировать?

```java
// Jackson 2.18, стандартный mapper, без аннотаций и сторонних модулей.
enum Status { OPEN, CLOSED }
record Order(Status status) {}
String input = "{\"status\":\"PAUSED\"}";
// JSON синтаксически корректен; ключ status известен.
// Контракт закрытый: вход с неизвестным статусом необходимо отклонить.
```

В примере `InvalidFormatException` указывает на значение `PAUSED` по пути `Order["status"]`. Ключ распознан, но значение не входит в `Status`. Для закрытого контракта сохраните отказ и верните клиенту ошибку входных данных. При других симптомах проверьте тип исключения, путь к полю и конфигурацию конкретного mapper.

| Симптом | Что проверить | Что делать |
|---|---|---|
| `UnrecognizedPropertyException` | входной ключ отсутствует в схеме DTO | В закрытом контракте исправь вход и сохрани отказ. В расширяемом контракте допускай незнакомые ключи в согласованной области, например через `@JsonIgnoreProperties(ignoreUnknown = true)` на конкретном DTO. |
| `InvalidDefinitionException: Cannot construct instance ... no Creators` | mapper не нашёл подходящий способ создать DTO из данного JSON | Проверь форму токена, видимость конструктора и имена параметров. Для изменяемого bean может подойти доступный конструктор без аргументов, для неизменяемого DTO можно явно описать creator. |
| `InvalidDefinitionException: Java 8 date/time type ... not supported` (Jackson 2) | отсутствует `JavaTimeModule` | зарегистрировать модуль |
| `LocalDateTime` записался массивом | модуль есть, включён `WRITE_DATES_AS_TIMESTAMPS` | выключить режим timestamps или задать формат поля |
| Рекурсия при записи: `StackOverflowError` или ошибка превышения глубины, например `JsonMappingException` с причиной `StreamConstraintsException` | Проверь путь в исключении и граф объектов на повтор той же ссылки, например `Parent.child → Child.parent`. Ошибка глубины сама по себе возможна и у глубокого ациклического графа. | Задай форму JSON: исключи обратную ссылку парой `@JsonManagedReference` и `@JsonBackReference` либо передавай повторные ссылки через идентификаторы с `@JsonIdentityInfo`. |
| `InvalidFormatException: not a valid ... representation` | значение не входит в известный набор enum | В закрытом контракте исправь вход и сохрани отказ. В расширяемом контракте согласуй fallback: `READ_UNKNOWN_ENUM_VALUES_AS_NULL` при допустимом `null` либо `@JsonEnumDefaultValue` вместе с `READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE`. |
| `Could not resolve type id ...` | неизвестный discriminator в полиморфизме | сопоставить маркер с явным списком `@JsonSubTypes`, отклонять неизвестный тип |

В Jackson 2.18.2 предел вложенности при записи по умолчанию равен 1000. В цикле `Parent.child → Child.parent` сериализация может упереться в него, даже если исходных объектов всего два. Не повышай лимит до выяснения причины. [StreamWriteConstraints в Jackson 2.18.2](https://github.com/FasterXML/jackson-core/blob/jackson-core-2.18.2/src/main/java/com/fasterxml/jackson/core/StreamWriteConstraints.java)

<a id="q31"></a>
## Q31. Насколько `Jackson` быстр и когда использовать альтернативы?

```text
REST-сервис меняет JSON-библиотеку. Модель и wire-формат менять нельзя.
Текущие измерения показывают лишь задержку HTTP целиком. Измерений аллокаций
и времени сериализации пока нет. У сравниваемых конфигураций одна схема,
одинаковый формат и одни входные данные.
```

Jackson применяют во многих Java-сервисах. Скорость зависит от модели, размера JSON, настроек, прогрева JIT и способа измерения. Если сериализация влияет на задержку, проверь это профилировщиком и измерь свой сценарий.

В условии начните с профилирования, чтобы выделить время JSON-обработки. Затем сравните кандидатов на репрезентативных payload и одинаковой семантике. Для Java-микробенчмарка подойдёт JMH с прогревом и несколькими запусками JVM. Отдельно проверяйте пропускную способность, задержку и аллокации. [OpenJDK JMH](https://github.com/openjdk/jmh)

| Библиотека | Когда |
|---|---|
| `Gson` | JSON-альтернатива, если устраивают API и набор адаптеров |
| `fastjson2` | JSON-альтернатива для сравнительного теста на собственных данных и настройках |
| `DSL-JSON` | кандидат для сравнения на известной схеме и своей нагрузке |
| `protobuf` / `flatbuffers` | другой wire-формат. Нужна возможность изменить протокол у обеих сторон |
| `json-iter`, `moshi` | альтернативные JSON API. Moshi применяют в том числе в Android |

Альтернативу выбирают по конкретному требованию к формату, платформе или производительности после измерений на своих данных.

<a id="q32"></a>
## Q32. Что проверить при миграции Jackson 2 → 3 и Spring Boot 3 → 4?

```text
Spring Boot 4.1, HTTP-ответ действительно пишет Jackson 3 JsonMapper.
На classpath остался databind Jackson 2, поэтому старый импорт компилируется.
Свойство отмечено com.fasterxml.jackson.databind.annotation.JsonSerialize.
Обычное имя поля задано через com.fasterxml.jackson.annotation.JsonProperty.
Кастомный формат перестал применяться. Как проверить и исправить миграцию?
```

Миграция — это изменение API **и поведения JSON**, а не только номера зависимости. Jackson 3 требует Java 17 и переносит основные Maven group ID и Java-пакеты с `com.fasterxml.jackson` на `tools.jackson`. Исключение — `jackson-annotations`: его пакет `com.fasterxml.jackson.annotation` остаётся; аннотации из `jackson-databind`, например `@JsonSerialize`, переезжают вместе с databind. Версии модулей согласуют через BOM или управление зависимостями Spring Boot.

Проверять стоит четыре слоя:

1. **Код и зависимости.** Удалённые deprecated API и переименованные типы потребуют правок. Для JSON Jackson 3 предпочитает `JsonMapper.builder()`: mapper после создания неизменяем, его настраивают builder-ом или создают новую версию через `rebuild()`. Модули для `java.time`, `Optional` и имён параметров встроены; прежнюю ручную регистрацию и зависимости пересматривают. `JsonProcessingException` заменён на `JacksonException`, исключения Jackson стали unchecked — проверить `catch` и обработчики ошибок.
2. **JSON-контракт.** Среди изменившихся умолчаний — сортировка свойств по имени, запись дат как ISO-строк вместо timestamp, включённый `FAIL_ON_TRAILING_TOKENS`, выключенный `FAIL_ON_UNKNOWN_PROPERTIES` и включённый `FAIL_ON_NULL_FOR_PRIMITIVES`. Сравнить эталонные JSON-ответы, чтение старых payload и сохранённых документов. Отдельно проверить кастомные сериализаторы, полиморфизм и код, полагающийся на порядок полей.
3. **Spring Boot.** В Boot 4.1 Jackson 3 и `JsonMapper` — default. Для настроек остаются `spring.jackson.*` и `JsonMapperBuilderCustomizer`; старый `Jackson2ObjectMapperBuilderCustomizer` применяется к deprecated-поддержке Jackson 2. `spring.jackson.use-jackson2-defaults=true` помогает временно приблизить умолчания, но не исправляет несовместимые API. Если оба поколения на classpath, проверить выбранный JSON mapper для MVC/WebFlux и сторонних библиотек; переходный Jackson 2 использует `spring-boot-jackson2` и `spring.jackson2.*`.
4. **Приёмка.** Прогнать контрактные тесты сериализации/десериализации, тесты HTTP-ответов и чтение реальных старых данных. Исправлять конкретные отличия через настройки builder-а; не отключать новые проверки формата вслепую ради зелёных тестов.

Например, в Boot 4.1 настройку `JsonMapper` можно добавить, сохранив автонастройку:

```java
@Bean
JsonMapperBuilderCustomizer jacksonCustomizer() {
    return builder -> builder.enable(SerializationFeature.INDENT_OUTPUT);
}
```

**Сценарий со смешанным classpath.** После перехода на Jackson 3 контрактный тест показывает, что поле стало сериализоваться обычным способом. Проверьте импорт `@JsonSerialize`: если Jackson 2 остался транзитивной зависимостью, старый импорт `com.fasterxml.jackson.databind.annotation.JsonSerialize` по-прежнему компилируется, но mapper Jackson 3 эту аннотацию игнорирует. Для Jackson 3 замените её на `tools.jackson.databind.annotation.JsonSerialize` и обновите сам сериализатор под API 3.x. Импорт `@JsonProperty` из `com.fasterxml.jackson.annotation` сохраняется. Повторите тест через тот mapper, которым приложение формирует HTTP-ответ. [Руководство Jackson 3 по миграции](https://github.com/FasterXML/jackson/blob/main/jackson3/MIGRATING_TO_JACKSON_3.md#java-package-name-change)

После миграции сравните результаты на тех же входах через реальный HTTP-конвертер. Например, для `record Item(int count) {}` bare Jackson 2.18 прочитает `{"count":null}` как `Item(0)`, а bare Jackson 3.1 отклонит его. Настройки Boot нужно проверить отдельно от умолчаний чистой библиотеки. [Настройка mapper в Boot 4.1](https://docs.spring.io/spring-boot/4.1/how-to/spring-mvc.html)

## See also

- [spring-webflux-interview](../../frameworks/spring/spring-webflux-interview.md) — реактивная (де)сериализация через Jackson в WebFlux
- [spring-boot-interview](../../frameworks/spring/spring-boot-interview.md) — `spring.jackson.*` настройки и auto-configuration
- [java-serialization-interview](java-serialization-interview.md) — `Serializable`, разница с JSON-сериализацией
- [java-annotations-interview](java-annotations-interview.md) — механика аннотаций, которую использует Jackson
- [java-generics-interview](java-generics-interview.md) — type erasure и `TypeReference`
- [java-17-21-interview](java-17-21-interview.md) — `record` и Jackson (canonical constructor, `ParameterNamesModule`)
- [http-rest-interview](../../api/http-rest-interview.md) — JSON как формат REST-ответов
- [openapi-swagger-interview](../../api/openapi-swagger-interview.md) — описание типов в OpenAPI vs Jackson-аннотации
- [application-security-interview](../../security/application-security-interview.md) — Jackson-CVE через Default Typing, safe deserialization
- [Шпаргалка: Jackson: JSON-сериализация в Java](../../../libraries/java/java-jackson.md) — теория
