---
title: "Вопросы на собеседовании: MapStruct"
description: "MapStruct – compile-time маппинг Java Bean: @Mapper, @Mapping, nested, collections, @MappingTarget, Spring, Lombok, тестирование"
tags:
  - interview
  - java
  - java-mapstruct-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "MapStruct"
  - "MapStruct interview"
  - "MapStruct собеседование"
prerequisites:
  - "[[java-mapstruct]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `MapStruct`

`MapStruct` генерирует реализации маппинга JavaBean на этапе компиляции. Сгенерированный код вызывает методы доступа напрямую. Ошибки известных свойств и методов видны при сборке. Поведение собственных правил проверяют тестами.

## Полезные ссылки

### Официальная документация

- [MapStruct Reference Guide](https://mapstruct.org/documentation/1.6/reference/html/) – полная документация
- [MapStruct GitHub](https://github.com/mapstruct/mapstruct) – исходный код и примеры

### Baeldung tutorials

- [Quick Guide to MapStruct](https://www.baeldung.com/mapstruct) – основы
- [Custom Mapper with MapStruct](https://www.baeldung.com/mapstruct-custom-mapper)
- [Nested Mapping](https://www.baeldung.com/java-mapstruct-nested-mapping)
- [Mapping Collections](https://www.baeldung.com/java-mapstruct-mapping-collections)
- [MapStruct reference: Lombok integration](https://mapstruct.org/documentation/1.6/reference/html/#lombok)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое `MapStruct` и как он работает?](#q1)
- [Q2. Как подключить `MapStruct` к Maven/Gradle-проекту?](#q2)
- [Q3. Чем `MapStruct` отличается от `ModelMapper` и `Dozer`?](#q3)
- [Q4. Что такое `@Mapper` и какие параметры он принимает?](#q4)
- [Q5. Что такое `componentModel` в `@Mapper`?](#q5)

**Маппинг полей**
- [Q6. Как маппить поля с разными именами?](#q6)
- [Q7. Как игнорировать поле при маппинге?](#q7)
- [Q8. Как задать константу или значение по умолчанию?](#q8)
- [Q9. Как использовать Java-выражение в маппинге?](#q9)
- [Q10. Как замаппить вложенные объекты (nested mapping)?](#q10)

**Коллекции и enum**
- [Q11. Как маппить коллекции (`List`, `Set`, `Map`)?](#q11)
- [Q12. Что такое `@IterableMapping` и когда он нужен?](#q12)
- [Q13. Как маппить enum?](#q13)

**Продвинутые возможности**
- [Q14. Как маппить несколько source-объектов в один target?](#q14)
- [Q15. Что такое `@MappingTarget` и зачем он нужен?](#q15)
- [Q16. Что такое `@InheritConfiguration` и `@InheritInverseConfiguration`?](#q16)
- [Q17. Как использовать `@BeforeMapping` и `@AfterMapping`?](#q17)
- [Q18. Что такое `@BeanMapping` и `NullValuePropertyMappingStrategy`?](#q18)
- [Q19. Как подключить внешний / custom mapper через `uses`?](#q19)
- [Q20. Что такое `@Qualifier` и `@Named` в `MapStruct`?](#q20)
- [Q21. Что такое Decorator-паттерн в `MapStruct`?](#q21)
- [Q22. Как работает маппинг в абстрактном классе вместо интерфейса?](#q22)

**Интеграция и инфраструктура**
- [Q23. Как интегрировать `MapStruct` со Spring?](#q23)
- [Q24. Какие проблемы возникают при использовании `MapStruct` вместе с `Lombok`?](#q24)
- [Q25. Как `MapStruct` поддерживает Lombok `@Builder`?](#q25)
- [Q26. Как тестировать `MapStruct`-маппер?](#q26)
- [Q27. Какие стратегии обработки `null` есть в `MapStruct`?](#q27)
- [Q28. Как настроить маппинг с условием (conditional mapping)?](#q28)

---

<a id="q1"></a>

## Q1. Что такое `MapStruct` и как он работает?

```java
// JDK 21, MapStruct 1.6.3, процессор явно подключён к javac.
// User имеет getName() и getEmail(), UserDto имеет одноимённые сеттеры.
@Mapper
interface UserMapper { UserDto toDto(User user); }
// Вход: User("Аня", "anya@example.test").
```

MapStruct работает как процессор аннотаций JSR 269. Процессор генерирует Java-исходник во время компиляции. В примере вызов `toDto` возвращает DTO с `name = "Аня"` и `email = "anya@example.test"`; эти значения попадают в DTO через прямые вызовы методов.

Разработчик объявляет интерфейс-маппер с нужными методами, а процессор MapStruct, подключённый к `javac` через `-processorpath`, создаёт реализацию – файл в каталоге сгенерированных исходников, например в `target/generated-sources/annotations` при сборке Maven, который компилируется вместе с остальным кодом.

**Механизм работы:**

```
Разработчик пишет интерфейс → javac вызывает процессор → MapStruct генерирует реализацию
```

```java
@Mapper
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto dto);
}

// Фрагмент сгенерированной реализации метода toDto. Метод toEntity здесь опущен.
public class UserMapperImpl implements UserMapper {
    @Override
    public UserDto toDto(User user) {
        if (user == null) return null;
        UserDto dto = new UserDto();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
```

**Почему это удобно:**
- Сгенерированный код использует прямые вызовы; выигрыш по времени проверяют на конкретной нагрузке.
- Ошибки известных свойств и отсутствие нужного метода видны при компиляции; корректность бизнес-преобразования проверяют тестами.
- Сгенерированный код – обычный читаемый Java: его можно открыть, прочитать и поставить точку останова.
- Полная поддержка IDE: автодополнение, навигация, рефакторинг работают как с любым кодом.

Фабрика `Mappers.getMapper` может использовать рефлексию, чтобы найти и создать реализацию. Само преобразование выполняет сгенерированный класс. [Фабрика MapStruct 1.6.3](https://github.com/mapstruct/mapstruct/blob/1.6.3/core/src/main/java/org/mapstruct/factory/Mappers.java)

<a id="q2"></a>

## Q2. Как подключить `MapStruct` к Maven/Gradle-проекту?

```text
JDK 23, обычный Java-проект без module-info.java.
Вариант сборки A: Maven 3, Maven Compiler Plugin 3.14.1.
Вариант сборки B: Gradle 8.14.3, плагин java.
Оба артефакта MapStruct имеют версию 1.6.3.
Нужно скомпилировать @Mapper и получить его реализацию при чистой сборке.
```

Артефакт `mapstruct` предоставляет аннотации и API на compile classpath, а `mapstruct-processor` добавляют на путь процессоров. Начиная с JDK 23 обнаружения процессора только на обычном classpath недостаточно для запуска обработки аннотаций по умолчанию. Примеры ниже явно задают путь процессора через Maven Compiler Plugin 3.14.1 или конфигурацию `annotationProcessor` плагина Java в Gradle.

**Maven:**

```xml
<dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct</artifactId>
    <version>1.6.3</version>
</dependency>

<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>3.14.1</version>
    <configuration>
        <annotationProcessorPaths>
            <path>
                <groupId>org.mapstruct</groupId>
                <artifactId>mapstruct-processor</artifactId>
                <version>1.6.3</version>
            </path>
        </annotationProcessorPaths>
    </configuration>
</plugin>
```

**Gradle (Kotlin DSL):**

```kotlin
dependencies {
    implementation("org.mapstruct:mapstruct:1.6.3")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")
}
```

Процессор нужен только компилятору. При использовании `Mappers.getMapper()` оставьте API MapStruct среди зависимостей времени выполнения.

[Документация javac 23](https://docs.oracle.com/en/java/javase/23/docs/specs/man/javac.html) · [Maven Compiler Plugin 3.14.1](https://maven.apache.org/plugins-archives/maven-compiler-plugin-3.14.1/compile-mojo.html#annotationProcessorPaths) · [Плагин Java в Gradle](https://docs.gradle.org/current/userguide/java_plugin.html)

<a id="q3"></a>

## Q3. Чем `MapStruct` отличается от `ModelMapper` и `Dozer`?

```text
User.getName() возвращает "Ира". UserDto.setName(String) принимает это значение.
В MapStruct 1.6.3 объявлен метод UserDto toDto(User user).
В ModelMapper и Dozer сравниваем типичную конфигурацию по свойствам JavaBean.
Сравниваем этап подготовки реализации и диагностику конфигурации, без замера скорости.
```

Главное различие в моменте работы: MapStruct генерирует код при компиляции, а ModelMapper и Dozer выполняют маппинг в рантайме через рефлексию. Отсюда вытекает всё остальное – скорость, момент обнаружения ошибок и прозрачность.

| Критерий | MapStruct | ModelMapper | Dozer |
|---|---|---|---|
| Как работает | Compile-time codegen | Runtime рефлексия | Runtime рефлексия |
| Производительность | Прямые вызовы в сгенерированном коде | Зависит от конфигурации и нагрузки | Зависит от конфигурации и нагрузки |
| Обнаружение ошибок | Ошибки известных свойств и методов видны при компиляции | Ошибки правил маппинга обычно видны при выполнении | Ошибки правил маппинга обычно видны при выполнении |
| Прозрачность | Сгенерированный код читаем | TypeMap, настройки и конвертеры | Конфигурация правил, в том числе XML |
| Зависимости | API-библиотека и процессор при компиляции, сгенерированный класс при выполнении | Библиотека при выполнении | Библиотека при выполнении |
| Кастомизация | Аннотации, `uses` | Converter, PropertyMap | XML / код |
| Поддержка Lombok | Через настройку совместной обработки аннотаций | Проверяют по конкретной конфигурации | Проверяют по конкретной конфигурации |

**Вывод:** MapStruct удобен, когда важны проверяемый при сборке код и предсказуемый путь преобразования. Сравнение скорости с динамическими мапперами проверяют на конкретных объектах и настройках.

ModelMapper умеет явно проверять подготовленные правила вызовом `validate()`. Это отдельная проверка во время выполнения JVM. [ModelMapper Validation](https://modelmapper.org/user-manual/validation/)

<a id="q4"></a>

## Q4. Что такое `@Mapper` и какие параметры он принимает?

```text
MapStruct 1.6.3. Один OrderMapper содержит два метода преобразования.
Оба предназначены для Spring. В обоих может понадобиться AddressMapper.
После добавления незаполняемого свойства OrderDto сборка должна завершаться ошибкой.
Настройка нужна на уровне OrderMapper.
```

`@Mapper` помечает интерфейс или абстрактный класс как маппер: процессор генерирует реализацию для такого типа. Параметры аннотации задают общие правила маппера.

Основные параметры:

```java
@Mapper(
    componentModel = "spring",          // как создавать экземпляр: "default", "spring", "cdi", "jakarta"
    uses = {AddressMapper.class},       // вспомогательные маппинг-классы
    imports = {UUID.class},             // импорты для expression/defaultExpression
    unmappedTargetPolicy = ReportingPolicy.ERROR,  // что делать с незамапленными target-полями
    unmappedSourcePolicy = ReportingPolicy.WARN,   // что делать с незамапленными source-полями
    nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT
)
public interface OrderMapper {
    OrderDto toDto(Order order);
}
```

**Рекомендация:** ставьте `unmappedTargetPolicy = ERROR`. Тогда компиляция упадёт, если в target-объекте останется поле, которое никуда не замаппилось. Это защищает от «тихих» потерь данных – самой коварной ошибки в маппинге, когда новое поле в DTO добавили, а заполнить его забыли, и оно молча приходит `null`.

`ERROR` относится к незаполненным свойствам, известным процессору. Он проверяет конфигурацию при сборке, но не доказывает, что конкретный вызов вернёт все значения ненулевыми. Явное `ignore = true` исключает свойство из такой диагностики.

<a id="q5"></a>

## Q5. Что такое `componentModel` в `@Mapper`?

```text
MapStruct 1.6.3, JDK 21. Требуется получить UserMapper на стороне вызывающего кода.
Рассмотрите standalone Java без DI, Spring Framework 6.2 и среду с Jakarta Inject.
Для Spring пакет с реализацией попадает в компонентное сканирование.
Выбор модели делается при компиляции.
```

`componentModel` определяет, как создаётся экземпляр маппера и как его потом получить в коде. Модель определяет, какую инфраструктуру доступа и внедрения добавляет процессор.

| Значение | Как получить маппер |
|---|---|
| `"default"` | Вручную: `Mappers.getMapper(MyMapper.class)` или синглтон `INSTANCE` |
| `"spring"` | Генерирует `@Component`-бин – инжектится через `@Autowired` / конструктор |
| `"cdi"` | Генерирует `@ApplicationScoped`-бин для CDI |
| `"jakarta"` | Jakarta Inject (`@Named`/`@Singleton`); для Jakarta CDI есть `"jakarta-cdi"` |

```java
// с componentModel = "spring"
@Mapper(componentModel = "spring")
public interface UserMapper { ... }

// использование в Spring-сервисе
@Service
public class UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
}
```

Чтобы не повторять `componentModel = "spring"` в каждом маппере, задайте его глобально в опциях компилятора: `-Amapstruct.defaultComponentModel=spring`. Опция задаёт модель по умолчанию в текущей компиляции. Явный `componentModel` в `@Mapper` имеет приоритет. Значение `"jakarta"` означает Jakarta Inject, а `"jakarta-cdi"` выбирает Jakarta CDI.

<a id="q6"></a>

## Q6. Как маппить поля с разными именами?

```text
MapStruct 1.6.3. Доступны обычные геттеры и сеттеры по именам.
Person: firstName = "Аня", birthDate = 2000-02-03 (LocalDate), email = "a@example.test".
PersonDto: name (String), dob (LocalDate), email (String).
Даты хранятся в одном типе. Других преобразований или конфигурации нет.
```

Аннотацией `@Mapping(source = "...", target = "...")` на методе маппера – она явно связывает поле источника с полем результата:

```java
@Mapper
public interface PersonMapper {

    @Mapping(source = "firstName", target = "name")
    @Mapping(source = "birthDate", target = "dob")
    PersonDto toDto(Person person);
}
```

`@Mapping` нужен только для расхождений. Поля с одинаковыми именами MapStruct связывает сам (имена сравниваются с учётом регистра). Если типы разные, но конвертация очевидна (`int`→`long`, `String`→`int`) – он тоже справится автоматически. А вот для неочевидных преобразований придётся подсказать ему через `expression` или подключённый маппер в `uses`.

В результате `name = "Аня"`, `dob = 2000-02-03`, а `email` копируется по совпадению имени. Неявная конверсия `String` в `int` может выбросить исключение на строке, которая не представляет число.

<a id="q7"></a>

## Q7. Как игнорировать поле при маппинге?

```text
MapStruct 1.6.3, создающий маппинг со строгим unmappedTargetPolicy = ERROR.
Person содержит name = "Аня", email = "a@example.test", internalId = "legacy-7".
PersonDto имеет сеттеры для name, email, internalId и createdAt.
Служебные свойства internalId и createdAt обслуживает другой слой.
```

Атрибутом `ignore = true` в `@Mapping` по конкретному target-полю:

```java
@Mapping(target = "internalId", ignore = true)
@Mapping(target = "createdAt", ignore = true)
PersonDto toDto(Person person);
```

**Сценарий применения:** в target есть служебные поля (`id`, `version`, `createdAt`), которые заполняются не из source, а где-то ещё (БД, аудит). `unmappedTargetPolicy = ERROR` диагностирует целевые свойства, для которых не найден маппинг. В этом примере без правила для `createdAt` компиляция завершится ошибкой. Если исключить только `createdAt`, процессор успешно скопирует `internalId = "legacy-7"` по совпадению имён. Чтобы оставить служебный идентификатор в исходном состоянии DTO, установите для него `ignore = true`.

Когда игнорировать нужно почти всё, а маппить – пару полей, удобнее обратный подход: `@BeanMapping(ignoreByDefault = true)` отключает автомаппинг, и вы перечисляете только нужные поля.

```java
@BeanMapping(ignoreByDefault = true)
@Mapping(source = "name", target = "name")
@Mapping(source = "email", target = "email")
PersonDto toDtoPartial(Person person);
```

В первом примере процессор заполняет `name` и `email`, но оставляет `internalId` и `createdAt` в состоянии, заданном при создании DTO. В частичном маппинге `ignoreByDefault = true` также отключает предупреждения о других целевых свойствах.

<a id="q8"></a>

## Q8. Как задать константу или значение по умолчанию?

```text
MapStruct 1.6.3, создающий маппинг, Person существует, hasRole() и условий нет.
Person: type = "GUEST", active = false, role = null (String), score = null (Integer).
PersonDto: type = "USER" и active = true для любого такого источника.
При заполненных role и score их надо копировать. При null нужны "READER" и вычисляемая заглушка 0.
```

Через атрибуты `@Mapping`: `constant` (жёсткое значение), `defaultValue` или `defaultExpression` (значение-заглушка на случай `null`). Важно различать «всегда» и «только если пусто»:

```java
@Mapping(target = "type", constant = "USER")
@Mapping(target = "active", constant = "true")
@Mapping(target = "role", defaultValue = "READER")
@Mapping(target = "score", defaultExpression = "java(0)")
PersonDto toDto(Person person);
```

- `constant` – задаёт целевое значение без чтения исходного свойства, когда метод создаёт или заполняет результат.
- `defaultValue` – берёт значение source, но если оно `null`, подставляет указанное (строковый литерал).
- `defaultExpression` – то же, что `defaultValue`, но дефолт вычисляется Java-выражением (когда литерала недостаточно).

Для указанного входа DTO получает `type = "USER"`, `active = true`, `role = "READER"`, `score = 0`. При обычном `RETURN_NULL` вызов `toDto(null)` вернёт `null`. При `RETURN_DEFAULT` для bean срабатывают `constant` и `expression`. Выражение должно учитывать, что аргумент может быть `null`. [MapStruct 1.6.3](https://mapstruct.org/documentation/1.6/reference/html/#controlling-mapping-result-for-null-arguments)

<a id="q9"></a>

## Q9. Как использовать Java-выражение в маппинге?

```text
MapStruct 1.6.3, JDK 21. Order и Person в вызове не равны null.
Person.getFirstName() даёт "Аня", Person.getLastName() даёт "Иванова".
OrderDto.fullName нужно получить вычислением. Для id и createdAt используют UUID и Instant.
Имена UUID и Instant в строке аннотации записаны без имён пакетов.
```

Атрибут `expression = "java(...)"` вставляет произвольный Java-код прямо в сгенерированный маппер – внутри скобок пишется любое валидное выражение, которое и станет значением target-поля:

```java
@Mapper(imports = {UUID.class, Instant.class})
public interface OrderMapper {

    @Mapping(target = "id", expression = "java(UUID.randomUUID().toString())")
    @Mapping(target = "createdAt", expression = "java(Instant.now())")
    @Mapping(target = "fullName", expression = "java(person.getFirstName() + ' ' + person.getLastName())")
    OrderDto toDto(Order order, Person person);
}
```

Для коротких имён `UUID` и `Instant` явно укажите `@Mapper(imports = {...})`. Можно сразу написать полные имена классов внутри выражений.

**Подводный камень:** выражение – это просто строка, MapStruct вставляет строку в реализацию. Типы и синтаксис проверяет `javac` при компиляции сгенерированного класса. Поэтому держите выражения короткими, а сложную логику выносите в обычные `default`-методы или классы в `uses`.

У DTO `fullName = "Аня Иванова"`, а `id` и `createdAt` получают значения в момент вызова. Если у метода два источника и только `person` равен `null`, выражение с `person.getFirstName()` способно выбросить `NullPointerException`. Для такого входа нужен явный guard или метод с контрактом на `null`.

<a id="q10"></a>

## Q10. Как замаппить вложенные объекты (nested mapping)?

```text
MapStruct 1.6.3. User.getAddress() возвращает Address("Казань", "420000").
У Address есть getCity() и getZip(), у AddressDto есть свойства city и zip.
Вложенный UserDto.addressDto должен получаться вызовом существующего
AddressMapper.toDto(Address). Помощник сохраняет город и форматирует
индекс "420000" как "420 000". Для null он возвращает null.
В плоском UserFlatDto нужны city и postalCode. Индекс здесь берётся
из Address.zip в исходном виде ("420000").
При ненулевом User с address == null нужны addressDto == null и два null в плоском DTO.
```

Для вложенного DTO явно свяжите `address` с `addressDto` и подключите существующий `AddressMapper` через `uses`. В плоском DTO укажите пути к свойствам исходного адреса через точку. Оба метода можно объявить в одном маппере.

```java
@Mapper(uses = AddressMapper.class)
public interface UserMapper {
    @Mapping(source = "address", target = "addressDto")
    UserDto toDto(User user);

    @Mapping(source = "address.city", target = "city")
    @Mapping(source = "address.zip", target = "postalCode")
    UserFlatDto toFlatDto(User user);
}
```

Вложенный DTO получает город `"Казань"` и индекс `"420 000"` от помощника. Плоский DTO получает тот же город и исходный индекс `"420000"`. При `address == null` помощник возвращает `null`, а сгенерированный код для плоского DTO проверяет промежуточный адрес и оставляет оба поля равными `null`.

Если указать помощника только в `imports`, его методы не становятся кандидатами для маппинга. В этой модели MapStruct может сгенерировать собственный метод для `Address → AddressDto` и скопировать индекс как `"420000"`. `imports` позволяет использовать короткое имя класса в Java-выражениях. [MapStruct 1.6.3, вложенный маппинг](https://mapstruct.org/documentation/1.6/reference/html/#object-references)

Свой метод преобразования можно объявить в самом маппере, если задача допускает отдельное правило. Например, при прямом переносе города и индекса метод в абстрактном маппере может выглядеть так.

```java
@Mapper
public abstract class DirectUserMapper {
    @Mapping(source = "address", target = "addressDto")
    public abstract UserDto toDto(User user);

    protected AddressDto toAddressDto(Address address) {
        return address == null ? null : new AddressDto(address.getCity(), address.getZip());
    }
}
```

Здесь поведение при `null` определяет метод `toAddressDto`, а индекс переносится без форматирования. В примере предполагается конструктор `AddressDto(String city, String zip)`.

<a id="q11"></a>

## Q11. Как маппить коллекции (`List`, `Set`, `Map`)?

```java
// MapStruct 1.6.3. Order и OrderDto имеют свойство number типа String.
// Входы: список номеров ["A", "B"], множество с номером "A", карта {"first": Order("A")}.
@Mapper
interface OrderMapper {
    OrderDto toDto(Order order);
    List<OrderDto> toDtoList(List<Order> orders);
    Set<OrderDto> toDtoSet(Set<Order> orders);
    Map<String, OrderDto> toDtoMap(Map<String, Order> orders);
}
```

Достаточно объявить метод с коллекцией в сигнатуре – MapStruct сгенерирует его сам, если уже знает, как маппить один элемент:

```java
@Mapper
public interface OrderMapper {
    OrderDto toDto(Order order);
    List<OrderDto> toDtoList(List<Order> orders);  // генерируется автоматически
    Set<OrderDto> toDtoSet(Set<Order> orders);
}
```

Под капотом он создаёт подходящую целевую коллекцию, проходит по элементам и вызывает для каждого `toDto()` – без ручного цикла в маппере.

Для `Map` он маппит отдельно ключи и значения:

```java
Map<String, OrderDto> toDtoMap(Map<String, Order> map);
```

**Подводный камень:** если ключ – пользовательский тип, проверьте, нашёл ли MapStruct нужное преобразование. При неоднозначности или особой логике добавьте явный метод конверсии ключа.

Результаты для примера содержат DTO с номерами `["A", "B"]`, DTO с номером `"A"` в множестве и запись `"first" → OrderDto("A")` в карте. Если разные исходные ключи преобразуются в один целевой, обычный `put` в сгенерированном цикле оставит значение последней обработанной записи.

<a id="q12"></a>

## Q12. Что такое `@IterableMapping` и когда он нужен?

```java
// MapStruct 1.6.3. Вход List.of("Ab", "cD"), обе конверсии помечены org.mapstruct.Named.
@Named("upper")
default String upper(String value) { return value.toUpperCase(Locale.ROOT); }

@Named("lower")
default String lower(String value) { return value.toLowerCase(Locale.ROOT); }

// Для этого метода требуется получить элементы в верхнем регистре.
List<String> convert(List<String> input);
```

`@IterableMapping` управляет тем, как именно маппится элемент коллекции. Он нужен, когда для одного типа элемента есть несколько подходящих методов и MapStruct не может выбрать сам – тогда вы указываете нужный квалификатором `qualifiedByName`:

```java
@Mapper
public interface StringMapper {

    @Named("toUpperCase")
    default String toUpperCase(String s) { return s.toUpperCase(Locale.ROOT); }

    @Named("toLowerCase")
    default String toLowerCase(String s) { return s.toLowerCase(Locale.ROOT); }

    @IterableMapping(qualifiedByName = "toUpperCase")
    List<String> toUpperCaseList(List<String> input);

    @IterableMapping(qualifiedByName = "toLowerCase")
    List<String> toLowerCaseList(List<String> input);
}
```

С указанными квалификаторами вызовы возвращают `["AB", "CD"]` и `["ab", "cd"]`. Без выбора квалификатора оба метода с `@Named` исключаются из обычного поиска. В этом примере MapStruct может скопировать строки напрямую. Если два таких же метода доступны без квалификаторов, процессор может сообщить о неоднозначности. `@IterableMapping` задаёт также формат элементов и стратегию для `null` всего iterable. [FAQ MapStruct](https://mapstruct.org/faq/#how-to-avoid-mapstruct-selecting-a-method)

<a id="q13"></a>

## Q13. Как маппить enum?

```java
// MapStruct 1.6.3. Сравните оба catch-all для одного и того же явного правила.
enum OrderStatus { CREATED, CANCELLED, ARCHIVED }
enum OrderStatusDto { CREATED, REJECTED, UNKNOWN }
// Явное правило: CANCELLED сопоставлен с REJECTED.
// Для остальных проверяем ANY_REMAINING и ANY_UNMAPPED с target UNKNOWN.
// Явного правила для null нет.
```

По умолчанию MapStruct связывает константы двух enum по совпадению имён. Пример без правил компилируется, когда в целевом enum есть одноимённая константа для каждой исходной.

```java
enum SimpleStatus { CREATED, PAID }
enum SimpleStatusDto { CREATED, PAID }

@Mapper
interface SimpleStatusMapper {
    SimpleStatusDto toDto(SimpleStatus status);
}
```

В паре из условия одного метода без правил недостаточно. Процессор сообщит, что `CANCELLED` и `ARCHIVED` не имеют соответствий. Для них можно задать отдельные правила или использовать catch-all вместе с явным маппингом `CANCELLED`.

```java
@Mapper
public interface StatusMapper {

    @ValueMappings({
        @ValueMapping(source = "CANCELLED", target = "REJECTED"),
        @ValueMapping(source = MappingConstants.ANY_REMAINING, target = "UNKNOWN")
    })
    OrderStatusDto toDto(OrderStatus status);
}
```

Специальные источники для «catch-all»-правил:
- `MappingConstants.ANY_REMAINING` – сначала сохраняет сопоставление по одинаковым именам, затем отправляет остальные значения в указанный target.
- `MappingConstants.ANY_UNMAPPED` – все значения без явного правила отправляет в указанный target, не пытаясь сопоставить их по имени.
- `MappingConstants.NULL` – позволяет задать, во что превращается `null`.

В обоих режимах `CANCELLED → REJECTED` и `ARCHIVED → UNKNOWN`. В режиме `ANY_REMAINING` сохраняется `CREATED → CREATED`. При `ANY_UNMAPPED` получается `CREATED → UNKNOWN`. В отсутствие явного `@ValueMapping` для `NULL` вызов с `null` возвращает `null`. Без catch-all и без явного правила для `ARCHIVED` у приведённой пары enum процессор сообщит об ошибке.

<a id="q14"></a>

## Q14. Как маппить несколько source-объектов в один target?

```text
MapStruct 1.6.3, bean mapping с RETURN_NULL.
Order: id = 7, name = "Заказ 7". Customer: name = "Аня". Address: city = "Казань".
В DeliveryDto нужны orderId, city и name покупателя. Как меняется результат,
если Address равен null или если все три аргумента равны null?
```

Объявите метод с несколькими source-параметрами, и MapStruct соберёт результат из всех них. Чтобы он понял, какое поле из какого параметра брать, в `source` указывается имя параметра через точку (`order.id`, `address.city`):

```java
@Mapper
public interface DeliveryMapper {

    @Mapping(source = "order.id", target = "orderId")
    @Mapping(source = "address.city", target = "city")
    @Mapping(source = "customer.name", target = "name")
    DeliveryDto toDto(Order order, Address address, Customer customer);
}
```

**Подводный камень:** если в разных параметрах есть одноимённые поля (`order.name` и `customer.name`), MapStruct не знает, какое из них взять, и падает с ошибкой компиляции. Лечится явным указанием полного пути в `source` для каждого спорного target-поля.

Для свойства `name` настройте путь `customer.name`. При полном входе получатся `orderId = 7`, `city = "Казань"`, `name = "Аня"`. При `address == null` результат содержит `orderId = 7`, `name = "Аня"` и `city = null`. При `RETURN_NULL` результат равен `null`, если все исходные параметры равны `null`. [Несколько параметров в MapStruct 1.6.3](https://mapstruct.org/documentation/1.6/reference/html/#mapping-methods-with-several-source-parameters)

<a id="q15"></a>

## Q15. Что такое `@MappingTarget` и зачем он нужен?

```java
// MapStruct 1.6.3. Обычные геттеры/сеттеры, presence checker и условий нет.
// До вызова user: name = "Ира", email = "old@example.test".
// Patch передан: name = "Аня", email = null. По контракту запроса null означает отсутствие значения.
@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
void partialUpdate(UserPatch patch, @MappingTarget User user);
```

`@MappingTarget` помечает параметр как уже существующий объект, в который нужно записать данные – то есть метод **обновляет** переданный экземпляр, а не создаёт и возвращает новый. Такой метод обычно объявляют `void`:

```java
@Mapper
public interface UserMapper {

    // Обновляет существующий userDto из user
    void updateDto(User user, @MappingTarget UserDto dto);

    // Обновляет существующий entity из dto (patch-операции)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void partialUpdate(UserUpdateRequest request, @MappingTarget User user);
}
```

**Сценарий применения:** `partialUpdate` со стратегией `IGNORE` подходит, если в DTO значение `null` означает «поле не передано». Тогда эти поля не меняют существующую сущность. Если API различает явный `null` и отсутствие поля, одного `IGNORE` недостаточно: это различие нужно сохранить в модели запроса.

В переданном экземпляре останется прежний `email`, а `name` станет `"Аня"`. Параметр с `@MappingTarget` должен быть ненулевым. Метод может возвращать этот же target, если в сигнатуре указан подходящий тип результата.

<a id="q16"></a>

## Q16. Что такое `@InheritConfiguration` и `@InheritInverseConfiguration`?

```java
// MapStruct 1.6.3. Все нужные аксессоры и конструкторы доступны.
@Mapping(source = "name", target = "title")
@Mapping(source = "categoryId", target = "category.id")
ProductDto toDto(Product source);

// Один метод получает ProductDto и возвращает Product, другой обновляет ProductDto.
Product toEntity(ProductDto dto);
void updateFromProduct(Product source, @MappingTarget ProductDto target);
```

Обе аннотации переиспользуют набор `@Mapping` из другого метода, чтобы не копировать их вручную. `@InheritConfiguration` берёт настройки как есть (для родственного метода в ту же сторону), а `@InheritInverseConfiguration` разворачивает их `source` и `target` местами – для обратного маппинга.

```java
@Mapper
public interface ProductMapper {

    @Mapping(source = "name", target = "title")
    @Mapping(source = "categoryId", target = "category.id")
    ProductDto toDto(Product product);

    // Наследует настройки toDto(), применяя их в обратную сторону
    @InheritInverseConfiguration(name = "toDto")
    Product toEntity(ProductDto dto);

    // Обновление через @MappingTarget с теми же маппингами
    @InheritConfiguration(name = "toDto")
    void updateFromProduct(Product source, @MappingTarget ProductDto target);
}
```

**Сценарий применения:** двунаправленный маппинг Entity ↔ DTO. Описываете правила один раз в `toDto()`, а `toEntity()` получает их автоматически в обратную сторону – меньше дублирования и ниже риск рассинхронизации правил.

Обратное наследование переносит пары `title → name` и `category.id → categoryId`. `expression`, `defaultExpression`, `defaultValue` и `constant` в обратный метод автоматически не переносятся. Кандидата для наследования выбирают по типам и при необходимости по имени. Метод маппера, подключённого через `uses`, кандидатом не становится. [Наследование конфигурации](https://mapstruct.org/documentation/1.6/reference/html/#reusing-mapping-configurations)

<a id="q17"></a>

## Q17. Как использовать `@BeforeMapping` и `@AfterMapping`?

```java
// MapStruct 1.6.3, создающий маппинг JavaBean, RETURN_NULL.
// Нет builder, все три void-хука объявлены в том же интерфейсе.
@BeforeMapping default void validate(User user) { /* валидация */ }
@BeforeMapping default void prepare(@MappingTarget UserDto dto) { /* подготовка */ }
@AfterMapping default void mark(@MappingTarget UserDto dto) { /* постобработка */ }

UserDto toDto(User user);
// Сравните вызовы для user == null и для User с заполненным email.
```

Это хуки жизненного цикла: метод с `@BeforeMapping` вызывается до основного маппинга, с `@AfterMapping` – сразу после. MapStruct встраивает их вызовы в сгенерированный код. Удобно для валидации входа и пост-обработки результата:

```java
@Mapper
public abstract class UserMapper {

    @BeforeMapping
    protected void validate(User user) {
        if (user != null && user.getEmail() == null) {
            throw new IllegalArgumentException("email required");
        }
    }

    @AfterMapping
    protected void setAuditFields(@MappingTarget UserDto dto) {
        dto.setMappedAt(Instant.now());
    }

    public abstract UserDto toDto(User user);
}
```

Хуки можно реализовать в `default`-методах интерфейса, в абстрактном классе-маппере или в отдельном классе из `@Mapper(uses = ...)`. Время вызова `@BeforeMapping` зависит от параметров хука: метод без `@MappingTarget` может запускаться ещё до проверки source на `null`, а метод с `@MappingTarget` – после создания target.

Параметр `@MappingTarget` в `@AfterMapping` даёт доступ к уже заполненному результату. Если состояние для хука предоставляет вызывающий код, добавьте параметр `@Context` к методу маппинга. MapStruct передаст его совместимому параметру хука и сможет вызвать подходящие хуки на самом объекте контекста. [Передача контекста в MapStruct 1.6.3](https://mapstruct.org/documentation/1.6/reference/html/#passing-context)

Для `null` вызывается `validate(null)`, затем метод возвращает `null`. Для обычного User порядок такой: `validate` → создание DTO → `prepare` → перенос свойств → `mark` → возврат. В случае builder итоговую настройку строящегося объекта обычно делают с `@MappingTarget` типа builder перед вызовом `build()`. [Хуки MapStruct 1.6.3](https://mapstruct.org/documentation/1.6/reference/html/#mapping-customization-with-before-mapping-and-after-mapping-methods)

<a id="q18"></a>

## Q18. Что такое `@BeanMapping` и `NullValuePropertyMappingStrategy`?

```text
MapStruct 1.6.3. Обновление JavaBean через @MappingTarget. У name и email тип String и обычные сеттеры.
Target до вызова: name = "Ира", email = "old@example.test", role = "ADMIN".
Source существует: name = "Аня", email = null, role = "VIEWER".
ignoreByDefault = true, явно сопоставлены name и email. hasEmail() и @Condition отсутствуют.
Сравните IGNORE, SET_TO_NULL и SET_TO_DEFAULT для email.
```

`@BeanMapping` настраивает поведение одного конкретного метода маппинга целиком (тогда как `@Mapping` работает на уровне отдельного поля). Через неё задают стратегии обработки `null`, отключают автомаппинг и выбирают builder:

```java
@BeanMapping(
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE, // null поле → не трогать
    ignoreByDefault = true  // не маппить никакие поля без явного @Mapping
)
@Mapping(target = "name", source = "name")
@Mapping(target = "email", source = "email")
void partialUpdate(UserPatchRequest request, @MappingTarget User user);
```

**Стратегии `NullValuePropertyMappingStrategy`** (что делать, если отдельное source-поле равно `null`):

| Значение | Поведение |
|---|---|
| `SET_TO_NULL` (default) | Записать `null` в target: `target.setField(null)` |
| `IGNORE` | Не трогать target-поле – сохранить его прежнее значение |
| `SET_TO_DEFAULT` | Поставить значение по умолчанию (`0`, `""`, пустую коллекцию) |

Во всех трёх случаях `name` станет `"Аня"`, `role` останется `"ADMIN"`. Для `email` результат зависит от настройки: старый адрес при `IGNORE`, `null` при `SET_TO_NULL`, пустая строка при `SET_TO_DEFAULT`. Стратегия свойства применяется в update-методе и учитывает отсутствие, которое обнаружил presence checker. Для коллекции или Map, доступных через getter/adder целевого объекта, процессор использует особую ветку с проверкой входного свойства. Здесь мы сравнивали обычные сеттеры. [Контракт стратегии](https://mapstruct.org/documentation/1.6/api/org/mapstruct/NullValuePropertyMappingStrategy.html)

<a id="q19"></a>

## Q19. Как подключить внешний / custom mapper через `uses`?

```text
MapStruct 1.6.3, componentModel = "default".
Order.address имеет тип Address, Order.total имеет тип String и значение "12.30".
OrderDto.address имеет тип AddressDto, OrderDto.total имеет тип BigDecimal.
Доступны AddressMapper.toDto(Address) и MoneyConverter.fromString(String).
MoneyConverter имеет открытый конструктор без аргументов. Конкурирующих методов нет.
```

Параметр `uses` в `@Mapper` подключает другие мапперы или обычные классы-конвертеры. Подключённые методы становятся кандидатами при разрешении преобразования свойства. Подходящий пользовательский метод может примениться даже для одинаковых типов источника и цели:

```java
// Кастомный конвертер
public class MoneyConverter {
    public BigDecimal fromString(String s) { return new BigDecimal(s); }
    public String toString(BigDecimal d) { return d.toPlainString(); }
}

// Mapper-зависимость
@Mapper
public interface AddressMapper {
    AddressDto toDto(Address address);
}

// Использование обоих
@Mapper(uses = {AddressMapper.class, MoneyConverter.class})
public interface OrderMapper {
    OrderDto toDto(Order order); // автоматически использует AddressMapper для address → addressDto
}
```

Выбор метода идёт по сигнатуре – типу параметра и типу возвращаемого значения. Поэтому никаких аннотаций на сам конвертер вешать не нужно: достаточно, чтобы метод принимал нужный source-тип и возвращал нужный target-тип.

В примере `address` преобразует `AddressMapper`, а `total` станет `new BigDecimal("12.30")`. При standalone-модели процессор может создать экземпляр обычного конвертера через доступный конструктор без аргументов. При модели Spring для используемого экземпляра нужен бин. Статический метод может вызываться напрямую.

<a id="q20"></a>

## Q20. Что такое `@Qualifier` и `@Named` в `MapStruct`?

```java
// MapStruct 1.6.3. org.mapstruct.Named, BigDecimal basePrice = 10.00.
@Named("withTax")
default BigDecimal withTax(BigDecimal price) { return price.multiply(new BigDecimal("1.2")); }

@Named("withoutTax")
default BigDecimal withoutTax(BigDecimal price) { return price; }

// Поле displayPrice должно содержать цену с налогом.
PriceDto toDto(Product product);
```

Это механизм разрешения неоднозначности. Если один и тот же тип можно преобразовать несколькими методами, MapStruct не угадает нужный – вы помечаете методы именами (`@Named("...")`) и в `@Mapping` указываете, какой брать, через `qualifiedByName`:

```java
@Mapper
public interface PriceMapper {

    @Named("withTax")
    default BigDecimal convertWithTax(BigDecimal price) {
        return price.multiply(new BigDecimal("1.2"));
    }

    @Named("withoutTax")
    default BigDecimal convertWithoutTax(BigDecimal price) {
        return price;
    }

    @Mapping(source = "basePrice", target = "displayPrice", qualifiedByName = "withTax")
    PriceDto toDto(Product product);
}
```

`@Named` – это готовый квалификатор по строковому имени. Если хочется типобезопасности вместо строк, можно объявить собственную аннотацию, помеченную `@Qualifier`, и ссылаться на неё через `qualifiedBy`:

```java
@Qualifier
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.CLASS)
public @interface WithTax {}
```

В примере умножение `new BigDecimal("10.00")` на `new BigDecimal("1.2")` даёт `12.000` со `scale() == 3`. С `new BigDecimal("12.00")` метод `equals` вернёт `false`, а `compareTo` вернёт `0`. Если контракт проверяет только численное значение, используйте `compareTo`. [BigDecimal в Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html) Для типизированного варианта пометьте метод `@WithTax` и укажите `qualifiedBy = WithTax.class`. Здесь `@Named` и `@Qualifier` берутся из `org.mapstruct`. Spring-квалификатор решает выбор бина во время DI. При сочетании `qualifiedByName` и `defaultValue` строковый дефолт тоже должен пройти подходящее квалифицированное преобразование. [Квалификаторы и дефолты](https://mapstruct.org/documentation/1.6/reference/html/#combining-qualifiers-with-defaults)

<a id="q21"></a>

## Q21. Что такое Decorator-паттерн в `MapStruct`?

```java
// MapStruct 1.6.3, Spring Framework 6.2. Пакет мапперов сканируется.
@Mapper(componentModel = "spring")
@DecoratedWith(UserMapperDecorator.class)
interface UserMapper { UserDto toDto(User user); }

// UserMapperDecorator реализует UserMapper, вызывает оригинал и добавляет avatarUrl.
// В декоратор нужен оригинал. В сервис внедряем UserMapper без квалификатора.
// Других бинов UserMapper в контексте нет.
```

Это способ обернуть сгенерированный маппер своим классом и дописать логику, не вмешиваясь в генерацию. Аннотация `@DecoratedWith` указывает класс-декоратор, который вызывает оригинальный маппер через делегат, а вокруг этого вызова добавляет нужное поведение:

```java
@Mapper(componentModel = "spring")
@DecoratedWith(UserMapperDecorator.class)
public interface UserMapper {
    UserDto toDto(User user);
}

public abstract class UserMapperDecorator implements UserMapper {
    @Autowired
    @Qualifier("delegate") // исходная сгенерированная реализация
    private UserMapper delegate;

    @Override
    public UserDto toDto(User user) {
        UserDto dto = delegate.toDto(user);
        if (dto != null) {
            dto.setAvatarUrl("/avatars/" + user.getId());
        }
        return dto;
    }
}
```

**Сценарий применения:** обогащение результата данными из сторонних сервисов (например, собрать URL аватара по id), когда такую логику не выразить декларативными `@Mapping`. Простой маппинг полей остаётся в чистом интерфейсе и генерируется автоматически, а вся обогащение результата сосредоточено в декораторе.

Для Spring исходная реализация получает `org.springframework.beans.factory.annotation.Qualifier("delegate")`. Сгенерированный подкласс декоратора помечен `@Primary` и достаётся обычной инъекцией в сервис. Например, для `id = 7` декорированный DTO дополнительно получит `avatarUrl = "/avatars/7"`. Для модели `default` делегат можно принять через конструктор декоратора. [Декораторы Spring](https://mapstruct.org/documentation/1.6/reference/html/#decorators-with-the-spring-component-model)

<a id="q22"></a>

## Q22. Как работает маппинг в абстрактном классе вместо интерфейса?

```java
// MapStruct 1.6.3, Spring Framework 6.2, пакет маппера сканируется.
// Бин RoleService по id=7 возвращает List.of("EDITOR").
@Mapper(componentModel = "spring")
abstract class UserMapper {
    @Autowired private RoleService roleService;
    abstract UserDto toDto(User user);
    @AfterMapping
    void enrich(User user, @MappingTarget UserDto dto) {
        dto.setRoles(roleService.findRolesForUser(user.getId()));
    }
}
// Вход: User с id=7 и name="Аня", DTO имеет сеттеры name и roles.
```

Если объявить маппер как `abstract class`, у него появляются возможности обычного класса: поля-состояние, внедрённые зависимости и собственные методы с произвольной логикой. Абстрактные методы MapStruct реализует сам, а остальное вы пишете руками:

```java
@Mapper(componentModel = "spring")
public abstract class UserMapper {

    @Autowired
    private RoleService roleService;  // Spring-зависимость

    public abstract UserDto toDto(User user);

    @AfterMapping
    protected void enrichWithRoles(User user, @MappingTarget UserDto dto) {
        dto.setRoles(roleService.findRolesForUser(user.getId()));
    }
}
```

**Когда нужен абстрактный класс:** если собственная логика маппера хранит поля или использует внедрённую зависимость, его реализация удобнее интерфейса. MapStruct генерирует подкласс, а при `componentModel = "spring"` Spring регистрирует его как бин. Для отдельных преобразований можно оставить интерфейс и подключить отдельный mapper через `uses`.

Для указанного входа DTO получит `name = "Аня"` и `roles = ["EDITOR"]`. Сгенерированный подкласс вызывает унаследованный хук. Зависимость `RoleService` внедряет Spring; экземпляр вне контейнера потребовал бы явно предоставленной зависимости.

<a id="q23"></a>

## Q23. Как интегрировать `MapStruct` со Spring?

```text
MapStruct 1.6.3, JDK 21, Spring Framework 6.2.
javac запускает mapstruct-processor. Spring сканирует пакет маппера и сервиса.
ProductService требуется ProductMapper, а тому нужен экземпляр CategoryMapper через uses.
Зависимость реально вызывается при преобразовании. Нужна конструкторная инъекция.
```

Достаточно сказать MapStruct, чтобы он сделал маппер Spring-бином, и дальше он живёт в контейнере как любой другой компонент. Три шага:

1. Указать `componentModel = "spring"` в `@Mapper`.
2. MapStruct пометит сгенерированную реализацию аннотацией `@Component` – она попадёт в контекст при компонентном сканировании.
3. Внедрять маппер как обычный бин – через конструктор (предпочтительно) или `@Autowired`.

```java
@Mapper(componentModel = "spring")
interface CategoryMapper {
    CategoryDto toDto(Category category);
}

@Mapper(
    componentModel = "spring",
    uses = CategoryMapper.class,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface ProductMapper {
    ProductDto toDto(Product product);
}

@Service
class ProductService {
    private final ProductMapper mapper;

    ProductService(ProductMapper mapper) {
        this.mapper = mapper;
    }

    ProductDto toDto(Product product) {
        return mapper.toDto(product);
    }
}
```

**Глобальная конфигурация** (Gradle/Maven): `-Amapstruct.defaultComponentModel=spring` – задаёт модель для мапперов без явного `componentModel`. При показанной настройке процессор генерирует конструктор `ProductMapperImpl(CategoryMapper categoryMapper)`, а сервис получает `ProductMapperImpl` по типу интерфейса. Spring 6.2 поддерживает внедрение через единственный конструктор без `@Autowired`.

<a id="q24"></a>

## Q24. Какие проблемы возникают при использовании `MapStruct` вместе с `Lombok`?

```java
// JDK 21, MapStruct 1.6.3, Lombok 1.18.48. Оба процессора подключены.
// В одной компиляции MapStruct сообщает, что source-свойство code отсутствует.
@lombok.Getter
class Product { private String code; }

@Mapper
interface ProductMapper {
    @Mapping(source = "code", target = "sku")
    ProductDto toDto(Product p);
}
// У ProductDto есть setSku(String). Отдельный адаптер процессоров не подключён.
```

MapStruct должен увидеть свойства, которые Lombok создаёт во время обработки аннотаций. Без согласования двух процессоров MapStruct может не распознать геттеры, сеттеры или builder и отклонить маппинг. Порядок строк с процессорами в конфигурации сам по себе не задаёт надёжный порядок их работы.

**Симптом:** ошибка вида `No property named "fieldName" exists in source parameter...`, хотя на классе честно стоят `@Getter`/`@Setter`.

**Решение (Maven):** подключить оба процессора и `lombok-mapstruct-binding` в `annotationProcessorPaths`:

```xml
<annotationProcessorPaths>
    <path>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <version>${lombok.version}</version>
    </path>
    <path>
        <groupId>org.mapstruct</groupId>
        <artifactId>mapstruct-processor</artifactId>
        <version>${mapstruct.version}</version>
    </path>
    <path>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok-mapstruct-binding</artifactId>
        <version>0.2.0</version>
    </path>
</annotationProcessorPaths>
```

**Решение (Gradle):**

```kotlin
annotationProcessor("org.projectlombok:lombok:${lombokVersion}")
annotationProcessor("org.mapstruct:mapstruct-processor:${mapstructVersion}")
annotationProcessor("org.projectlombok:lombok-mapstruct-binding:0.2.0")
```

Для Lombok 1.18.16+ официальный справочник MapStruct прямо требует `lombok-mapstruct-binding`. Версии и обработку аннотаций нужно проверить на сборке проекта.

В примере закрепите `lombok.version = 1.18.48`, `mapstruct.version = 1.6.3` и binding `0.2.0`. На classpath компиляции также нужны Lombok, обычно `provided` / `compileOnly`, и MapStruct API. При корректной обработке `ProductDto.sku` получает значение из сгенерированного `Product.getCode()`. [Интеграция Lombok](https://mapstruct.org/documentation/1.6/reference/html/#lombok)

<a id="q25"></a>

## Q25. Как `MapStruct` поддерживает Lombok `@Builder`?

```java
// JDK 21, MapStruct 1.6.3, Lombok 1.18.48, binding 0.2.0 на processor path.
// BuilderProvider стандартный; builder не отключён.
@lombok.Value
@lombok.Builder
class UserDto { String name; String email; }

@Mapper
interface UserMapper { UserDto toDto(User user); }
// User имеет геттеры: name="Аня", email="a@example.test".
```

Начиная с версии 1.3, MapStruct поддерживает builder. Если стандартный провайдер распознал builder целевого типа и его выбор разрешён, процессор использует builder для заполнения объекта. Это и нужно для immutable-DTO (`@Value` + `@Builder`), у которых сеттеров нет вовсе:

```java
@Value  // Lombok: immutable + @Builder
@Builder
public class UserDto {
    String name;
    String email;
}

// Фрагмент сгенерированного метода toDto для ненулевого user:
// UserDto.UserDtoBuilder dto = UserDto.builder();
// dto.name(user.getName());
// dto.email(user.getEmail());
// return dto.build();
```

Для выбора завершающего метода `create()` можно явно задать его имя в конфигурации MapStruct.

```java
@BeanMapping(builder = @org.mapstruct.Builder(buildMethod = "create"))
UserDto toDto(User user);
```

**Граничный случай:** для `@SuperBuilder` и нестандартных builder API проверьте сгенерированный код. При необходимости настройте `org.mapstruct.Builder(buildMethod = ...)`, отключите builder для метода или используйте расширение `BuilderProvider`; необходимость собственного провайдера не следует из одного лишь `@SuperBuilder`.

Цепочка для указанного входа создаёт `UserDto(name=Аня, email=a@example.test)`. При стандартном `BuilderProvider` нужен доступный публичный статический фабричный метод без аргументов и подходящий публичный завершающий метод. Если Lombok генерирует единственный завершающий метод `create()`, MapStruct может выбрать его автоматически. Явная настройка `buildMethod` полезна, когда подходящих методов несколько. `@SuperBuilder` задаётся на всех классах Lombok-иерархии. Выбор builder при маппинге проверяйте на фактически видимом Java API. [MapStruct BuilderProvider](https://mapstruct.org/documentation/1.6/reference/html/#mapping-with-builders)

<a id="q26"></a>

## Q26. Как тестировать `MapStruct`-маппер?

```text
MapStruct 1.6.3. Нужно проверить две вещи.
A: у standalone-маппера без DI User("Аня", "a@example.test") превращается в DTO,
а null при RETURN_NULL остаётся null.
B: Spring Framework 6.2 внедряет сгенерированный маппер с зависимостью из uses
и выполняет преобразование через её бин.
```

Для A достаточно обычного unit-теста над сгенерированной реализацией. Для B поднимите небольшой Spring TestContext с реализацией маппера и бином каждой реально внедряемой зависимости. Пользовательский конвертер, декоратор или хук может обращаться к внешним зависимостям, поэтому детерминированность определяется конкретным маппером.

**Вариант 1 – plain unit test (без Spring):**

```java
class UserMapperTest {

    private final UserMapper mapper = Mappers.getMapper(UserMapper.class);

    @Test
    void toDto_mapsAllFields() {
        User user = new User(1L, "Alice", "alice@mail.com");
        UserDto dto = mapper.toDto(user);

        assertThat(dto.getName()).isEqualTo("Alice");
        assertThat(dto.getEmail()).isEqualTo("alice@mail.com");
    }

    @Test
    void toDto_nullInput_returnsNull() {
        assertThat(mapper.toDto(null)).isNull();
    }
}
```

`Mappers.getMapper()` поднимает экземпляр напрямую, минуя Spring-контекст, – отсюда и скорость.

**Вариант 2. Тест Spring с минимальным составом бинов**

```java
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {UserMapperImpl.class, UserMapperSpringTest.Helpers.class})
class UserMapperSpringTest {
    @Autowired UserMapper mapper;

    @Test
    void usesInjectedAddressMapper() {
        UserDto dto = mapper.toDto(new User(new Address("Казань", "420000")));

        assertThat(dto.addressDto().zip()).isEqualTo("test-420000");
    }

    @Configuration(proxyBeanMethods = false)
    static class Helpers {
        @Bean
        AddressMapper addressMapper() {
            return address -> new AddressDto(address.getCity(), "test-" + address.getZip());
        }
    }
}
```

**Что тестировать:**
- маппинг каждого поля
- обработка `null` (на уровне метода и полей)
- кастомные конверсии
- partial update (PATCH-сценарии)

В этом тесте `UserMapper` объявлен с `componentModel = "spring"` и `uses = AddressMapper.class`. Для вложенного свойства задана пара `address → addressDto` из Q10. `AddressMapper` здесь интерфейс с одним методом, а `UserDto` и `AddressDto` оформлены как record. Тестовый бин добавляет к индексу префикс `test-`. Проверка индекса выявит автоматическое копирование `"420000"` вместо вызова бина.

<a id="q27"></a>

## Q27. Какие стратегии обработки `null` есть в `MapStruct`?

```text
MapStruct 1.6.3, простые JavaBean и доступные сеттеры. Presence checker, условий и @ObjectFactory нет.
A: create(null) возвращает UserDto, у метода RETURN_DEFAULT, есть constant для origin.
B: update(patch, target), patch существует, patch.email = null, target.email = "old@example.test",
для update задан IGNORE.
C: create(source) с источником, у которого email = null, и настройкой NullValueCheckStrategy.ALWAYS.
```

Есть три независимых рычага, и важно их не путать: один отвечает за `null` всего объекта, второй – за `null` отдельного поля, третий – за то, добавлять ли null-проверку перед конверсией.

**`NullValueMappingStrategy`** – что делать, если весь source-объект равен `null`:

| Значение | Поведение |
|---|---|
| `RETURN_NULL` (default) | вернуть `null` |
| `RETURN_DEFAULT` | для Bean создать объект по умолчанию, для коллекции или Map – пустой результат |

**`NullValuePropertyMappingStrategy`** – что делать, если `null` у отдельного поля source при обновлении существующего target через `@MappingTarget`:

| Значение | Поведение |
|---|---|
| `SET_TO_NULL` (default) | target.setField(null) |
| `IGNORE` | не трогать target-поле |
| `SET_TO_DEFAULT` | установить значение по умолчанию (`0`, `""`, новую пустую коллекцию) |

**`NullValueCheckStrategy`** – когда проверять null перед конверсией:

| Значение | Поведение |
|---|---|
| `ON_IMPLICIT_CONVERSION` (default) | проверка перед определёнными конверсиями и, например, при присваивании из ссылочного типа в примитив |
| `ALWAYS` | запрашивать проверку null для свойства, кроме случаев с отдельным presence checker |

В A будет создан DTO и заполнена константа `origin`. В B остаётся старый email. В C setter не вызывается, поэтому сохранится значение, заданное при создании DTO. `hasEmail()`, если он найден, проверяет присутствие свойства и заменяет обычную проверку `null`. Ручной метод преобразования может сам отвечать за `null`, а коллекции с getter/adder имеют отдельные правила. [Стратегии и source presence](https://mapstruct.org/documentation/1.6/reference/html/#controlling-checking-result-for-null-properties-in-bean-mapping)

<a id="q28"></a>

## Q28. Как настроить маппинг с условием (conditional mapping)?

```java
// MapStruct 1.6.3, JDK 21. У поля phone обычные геттер и сеттер.
@Condition
default boolean usable(String v) { return v != null && !v.isBlank(); }

@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
void patch(UserPatch source, @MappingTarget User target);
// source не null, source.phone = "  ", hasPhone() возвращает true.
// target.phone до вызова = "123". Других String-свойств и условий нет.
```

Условный маппинг – это «маппить поле только если выполнено условие». Начиная с MapStruct 1.5 для этого есть аннотация `@Condition`: помечаете ей метод-предикат, и MapStruct вставляет его проверку перед записью соответствующих полей:

```java
@Mapper
public interface UserMapper {

    @Condition
    default boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }

    // поля типа String будут замаппены только если isNotBlank(source) == true
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromRequest(UserUpdateRequest request, @MappingTarget User user);
}
```

Альтернатива в MapStruct 1.5+ – `conditionExpression`: условие прописывают строкой прямо в `@Mapping` для конкретного поля:

```java
@Mapping(
    target = "phone",
    source = "phone",
    conditionExpression = "java(user.getPhone() != null && !user.getPhone().isBlank())"
)
UserDto toDto(User user);
```

Метод с `@Condition` переиспользуется и проверяется компилятором как Java-код; `conditionExpression` задаёт условие для конкретного поля, а его содержимое проверяется при компиляции сгенерированного маппера. Выбор зависит от того, нужно ли одно правило для нескольких свойств.

Условия для свойства через `@Condition` и `conditionExpression` доступны с 1.5. В 1.6 добавлены условия на весь исходный параметр через `@SourceParameterCondition` либо `@Condition(appliesTo = ConditionStrategy.SOURCE_PARAMETERS)`. В показанном update применимый `@Condition` имеет приоритет над `hasPhone()`. Для пробелов проверка возвращает `false`: с `IGNORE` телефон останется `"123"`, а с `SET_TO_NULL` для обычного сеттера очистится. Если применимы несколько предикатов, выберите их через `conditionQualifiedBy` или `conditionQualifiedByName`. [Conditional mapping 1.6.3](https://mapstruct.org/documentation/1.6/reference/html/#conditional-mapping) · [Mapping API 1.5](https://mapstruct.org/documentation/1.5/api/org/mapstruct/Mapping.html#conditionExpression())

## See also

- [Java Generics](java-generics-interview.md) – обобщённые типы в сигнатурах мапперов
- [Java Core](java-core-interview.md) – основы Bean-паттерна: геттеры/сеттеры, equals/hashCode
- [Jackson](java-jackson-interview.md) – альтернативный подход к DTO-маппингу через сериализацию
- [Java Initialization](java-initialization-interview.md) – инициализация, static fields, Builder-паттерн
- [Spring Data JPA](../../frameworks/spring/spring-data-jpa-interview.md) – маппинг Entity→DTO через MapStruct в persistence-слое
- [Spring MVC](../../frameworks/spring/spring-mvc-interview.md) – типичный use case: контроллер получает DTO, сервис использует mapper
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) – интеграция MapStruct как Spring-компонента, автоконфигурация
- [Design Patterns](../../design-patterns/design-patterns-interview.md) – Decorator-паттерн в `@DecoratedWith`, Builder-паттерн
- [Unit Testing](../../testing/unit-testing-interview.md) – тестирование маппинг-логики через `Mappers.getMapper()`
- [Шпаргалка: MapStruct: Маппинг объектов в Java](../../../libraries/java/java-mapstruct.md) – теория
