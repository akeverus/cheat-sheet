---
title: "Вопросы на собеседовании: Валидация в Spring"
description: "Bean Validation (JSR 380), @Valid vs @Validated, кастомные ConstraintValidator, группы валидации, кросс-field валидация, обработка ошибок"
tags:
  - interview
  - spring
  - spring-validation-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Validation"
  - "Spring Validation interview"
  - "Bean Validation interview"
prerequisites:
  - "[[spring-validation]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Валидация в Spring

`Spring Validation` сочетает два подхода: **Bean Validation** (JSR 380 / Jakarta Validation) — декларативная валидация через аннотации, и **Spring Validator interface** — программная валидация. Большинство вопросов на собеседованиях касаются Bean Validation в контексте Spring Boot.

## Полезные ссылки

### Официальная документация

- [Jakarta Validation Spec](https://jakarta.ee/specifications/bean-validation/3.0/) — спецификация
- [Hibernate Validator Reference](https://docs.jboss.org/hibernate/stable/validator/reference/en-US/html_single/) — reference implementation
- [Spring Validation Reference](https://docs.spring.io/spring-framework/reference/core/validation.html) — Spring docs

### Baeldung tutorials

- [Validation in Spring Boot](https://www.baeldung.com/spring-boot-bean-validation) — основы
- [@Valid vs @Validated](https://www.baeldung.com/spring-valid-vs-validated) — ключевое отличие
- [Custom Validator](https://www.baeldung.com/spring-mvc-custom-validator)
- [Constraint Composition](https://www.baeldung.com/java-bean-validation-constraint-composition)
- [Method Constraints](https://www.baeldung.com/javax-validation-method-constraints)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое Bean Validation и как подключить в Spring Boot?](#q1-что-такое-bean-validation-и-как-подключить-в-spring-boot)
- [Q2. Какие стандартные constraint-аннотации есть в Bean Validation?](#q2-какие-стандартные-constraint-аннотации-есть-в-bean-validation)
- [Q3. Чем `@Valid` отличается от `@Validated`?](#q3-чем-valid-отличается-от-validated)
- [Q4. Как обработать ошибки валидации в контроллере?](#q4-как-обработать-ошибки-валидации-в-контроллере)

**Продвинутые техники**
- [Q5. Как работает каскадная валидация вложенных объектов?](#q5-как-работает-каскадная-валидация-вложенных-объектов)
- [Q6. Что такое группы валидации и зачем они нужны?](#q6-что-такое-группы-валидации-и-зачем-они-нужны)
- [Q7. Как создать кастомную constraint-аннотацию?](#q7-как-создать-кастомную-constraint-аннотацию)
- [Q8. Как реализовать кросс-field валидацию?](#q8-как-реализовать-кросс-field-валидацию)
- [Q9. Как создать stateful validator с инъекцией Spring-бинов?](#q9-как-создать-stateful-validator-с-инъекцией-spring-бинов)
- [Q10. Как работает композиция constraints?](#q10-как-работает-композиция-constraints)

**Валидация на сервисном уровне**
- [Q11. Как включить валидацию на уровне сервиса (не только контроллера)?](#q11-как-включить-валидацию-на-уровне-сервиса-не-только-контроллера)
- [Q12. Чем отличается валидация в Spring MVC от валидации на сервисном уровне?](#q12-чем-отличается-валидация-в-spring-mvc-от-валидации-на-сервисном-уровне)

**Сообщения и i18n**
- [Q13. Как кастомизировать сообщения об ошибках валидации?](#q13-как-кастомизировать-сообщения-об-ошибках-валидации)

**Spring Validator interface**
- [Q14. Что такое Spring Validator interface и когда его использовать?](#q14-что-такое-spring-validator-interface-и-когда-его-использовать)

**Практика**
- [Q15. Как валидировать элементы коллекции в контроллере?](#q15-как-валидировать-элементы-коллекции-в-контроллере)
- [Q16. Типичные ошибки при работе с Bean Validation?](#q16-типичные-ошибки-при-работе-с-bean-validation)

---

## Q1. Что такое Bean Validation и как подключить в Spring Boot?

**Jakarta Validation** (прежнее имя — Bean Validation; JSR 380 — это версия 2.0 с пакетом `javax.validation`, а в Spring Boot 3.x работает Jakarta Validation 3.x с пакетом `jakarta.validation`) — стандарт, который описывает правила валидации прямо в модели через аннотации: вешаешь `@NotBlank`, `@Email`, `@Min` на поля DTO — и сам объект знает, что значит «корректный». Это декларативный подход: правила лежат рядом с данными, а не разбросаны по if-проверкам в коде. Стандарт описывает только API; конкретную проверку выполняет реализация — **Hibernate Validator** (референсная реализация).

**Подключение в Spring Boot 3.5.16** с управляемыми версиями Spring Framework 6.2.19, Hibernate Validator 8.0.3.Final и Tomcat Embed EL 10.1.55:

```xml
<!-- Maven: Spring Boot 3.5.16, зависимости управляются BOM Boot. -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

```kotlin
// Gradle
implementation("org.springframework.boot:spring-boot-starter-validation")
```

Этот стартер тянет за собой всё необходимое для самих проверок:
- `hibernate-validator` — реализация Bean Validation, которая фактически проверяет ограничения
- `jakarta.validation:jakarta.validation-api` — сам API (аннотации, интерфейсы), приезжает транзитивно
- `tomcat-embed-el` — реализация Jakarta EL: саму интерполяцию (подстановку `{min}`, чтение `ValidationMessages.properties`) делает Hibernate Validator, а EL нужен ему, чтобы вычислять выражения вида `${validatedValue}` внутри шаблона сообщения

Саму привязку к MVC (запуск валидации, когда на аргументе контроллера стоит `@Valid`/`@Validated`) приносит `spring-boot-starter-web`, а автоконфигурация поднимает бин `Validator` (`LocalValidatorFactoryBean`). Без реализации на classpath аннотации на полях остаются просто метаданными: проверять их некому.

**Базовый пример:**

```java
public record CreateUserRequest(
    @NotBlank String name,
    @Email @NotNull String email,
    @Min(18) int age
) {}

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> create(@Valid @RequestBody CreateUserRequest req) {
        return ResponseEntity.ok(userService.create(req));
    }
}
```

При нарушении ограничения на `@Valid @RequestBody` Spring бросает `MethodArgumentNotValidException`, стандартный обработчик отдаёт `400 Bad Request`, и тело метода не выполняется - проверки идут «на входе», до бизнес-логики. Две оговорки: если сразу после валидируемого аргумента объявить `BindingResult`, метод всё-таки вызовется и разбирать ошибки придётся самому (см. Q4). Для проверки метода сервиса действует свой контракт исключений, а HTTP-статус определяется на веб-границе (см. Q11). Если приложение явно запускает Jakarta Validation через `Validation.buildDefaultValidatorFactory()` и провайдера нет, bootstrap завершается с `NoProviderFoundException`.

## Q2. Какие стандартные constraint-аннотации есть в Bean Validation?

В отдельном примере сравниваются только три ограничения. Как изменится результат, если подставить значения из комментариев?

```java
// Строковые значения: null, "", " ", "x".
// Значения списка: null, List.of(), List.of("x").
record RequiredText(@NotNull String value) {}
record NonEmptyText(@NotEmpty String value) {}
record NonBlankText(@NotBlank String value) {}
record RequiredList(@NotNull List<String> value) {}
record NonEmptyList(@NotEmpty List<String> value) {}
```

**Разбор.** Стандарт предоставляет готовый набор ограничений на все частые случаи - в большинстве проектов своих валидаторов писать не приходится. Удобно держать их в голове сгруппированными по назначению.

**Null/empty проверки** (главная путаница на собеседовании — разница между тремя):

| Аннотация | Проходит | Не проходит |
|---|---|---|
| `@NotNull` | любой не-null | `null` |
| `@NotEmpty` | "text", [1] | `null`, "", [] |
| `@NotBlank` | "text" | `null`, "", " " |

Логика по нарастанию строгости: `@NotNull` - только не-`null`; `@NotEmpty` - ещё и непустая (длина > 0), работает со строками, коллекциями, массивами, мапами; `@NotBlank` принимает `CharSequence` и требует хотя бы один непробельный символ. Для обычного ASCII-пробела результат одинаков в Hibernate Validator 8.0.3.Final, 8.0.6.Final и 9.2.0.Final. Для одного `U+2003` результат различается: 8.0.6.Final использует `trim()` и пропускает строку, а 9.2.0.Final использует `isBlank()` и отклоняет её. Ограничение на строку нельзя применять к списку.

**Числовые:**

| Аннотация | Описание |
|---|---|
| `@Min(value)` | >= value |
| `@Max(value)` | <= value |
| `@Positive` | > 0 |
| `@PositiveOrZero` | >= 0 |
| `@Negative` | < 0 |
| `@Digits(integer, fraction)` | ограничение на цифры |
| `@DecimalMin / @DecimalMax` | граница задаётся строкой, поэтому допускает дробную часть; работает с `BigDecimal`, `BigInteger`, строкой и целочисленными типами, `inclusive = false` делает сравнение строгим |

**Строковые:**

| Аннотация | Описание |
|---|---|
| `@Size(min, max)` | длина строки, размер коллекции |
| `@Pattern(regexp)` | regex |
| `@Email` | email формат |

**Даты:**

| Аннотация | Описание |
|---|---|
| `@Past` | дата в прошлом |
| `@PastOrPresent` | в прошлом или сейчас |
| `@Future` | в будущем |
| `@FutureOrPresent` | в будущем или сейчас |

```java
public class EventRequest {
    @NotBlank
    private String title;

    @Size(max = 500)
    private String description;

    @Future
    private LocalDateTime startTime;

    @Positive
    private int maxParticipants;

    @Pattern(regexp = "^[A-Z]{2}-\\d{4}$", message = "Код должен быть вида 'AB-1234'")
    private String code;
}
```

## Q3. Чем `@Valid` отличается от `@Validated`?

Что проверяется в каждом из трёх фрагментов и какую роль играют аннотации?

```java
public class OrderRequest {
    @Valid
    @NotNull
    private Address address;
}

@PutMapping("/{id}")
public ResponseEntity<User> update(
        @Validated(UpdateGroup.class) @RequestBody UserRequest req) { ... }

@Service
@Validated
public class UserService {
    public User create(@Valid @NotNull UserRequest req) { ... }
}
```

**Разбор.** Коротко: `@Valid` — из стандарта Jakarta, умеет **каскадную** валидацию (заходит внутрь вложенных объектов), но не знает про группы. `@Validated` — Spring-аннотация, умеет **группы** и включает валидацию методов на бине, который Spring может проксировать (нужен `MethodValidationPostProcessor`, вызов снаружи бина и не-final метод), но сама каскад не запускает. Это не конкуренты, а инструменты для разных задач, их часто используют вместе.

| Параметр | `@Valid` (`jakarta.validation`) | `@Validated` (Spring) |
|---|---|---|
| Источник | Jakarta Validation API | Spring Framework |
| Группы валидации | Нет | Да — `@Validated(Group.class)` |
| Каскадная валидация | Да | Нет (только маркер) |
| Применимость | Поля, параметры, методы | Класс, параметры, методы |
| Использование в MVC | Для request body, параметров | Для request body + группы |

При вызове `update` Spring передаёт провайдеру `UpdateGroup` как группу проверки объекта. Например, каскад может дать путь `address.city`, а ограничение на идентификаторе запроса в выбранной группе даст путь `id`.

**Эмпирическое правило:** `@Valid` — когда надо провалидировать вложенные объекты, `@Validated` — когда нужны группы или валидация методов сервиса. На request body в контроллере чаще ставят `@Valid`; `@Validated(Group.class)` подключают, как только появляются разные правила для create/update.

## Q4. Как обработать ошибки валидации в контроллере?

```java
// Spring Boot 3.5.16, Spring MVC 6.2.19, Jakarta Validator подключён.
// Контроллер без @Validated на классе. Во всех HTTP-запросах JSON читается.
// 1. POST /users: {"name":" "}.
// 2. POST /users/local: {"name":" "}.
//    При errors.hasErrors() метод createLocal возвращает HTTP 400.
// 3. POST /users/batch?batchSize=0: {"name":"Ada"}.
// 4. POST /users: {"name":"Ada"}. Вызванный через прокси сервис возвращает null
//    из метода с @NotNull на результате. По контракту API нарушение проверки
//    результата сервиса отображается в HTTP 500 с нейтральным сообщением.
// Сравните место сбоя и реакцию HTTP во всех четырёх ветках.
record UserRequest(@NotBlank String name) {}

@PostMapping("/users")
User create(@Valid @RequestBody UserRequest req) { return service.create(req); }

@PostMapping("/users/local")
ResponseEntity<?> createLocal(@Valid @RequestBody UserRequest req, BindingResult errors) { ... }

@PostMapping("/users/batch")
ResponseEntity<?> createBatch(@Valid @RequestBody UserRequest req, BindingResult errors,
                              @RequestParam @Positive int batchSize) { ... }
```

**Разбор.** При проверке отдельного `@RequestBody` (также `@RequestPart` или `@ModelAttribute`) ошибки доступны в соседнем `BindingResult`. Без него первая сигнатура даёт `MethodArgumentNotValidException` и 400 до вызова контроллера. Вторая позволяет самому методу вернуть 400. `MethodArgumentNotValidException` наследуется от `BindException`, который встречается в старом коде с `@ModelAttribute`.

Прямое ограничение `@Positive` в третьей сигнатуре включает встроенную проверку метода. Соседний `BindingResult` принимает ошибки DTO, но ошибка `batchSize` ему не принадлежит. Spring выдаёт `HandlerMethodValidationException` до вызова контроллера. Начиная со Spring Framework 6.1 встроенная проверка использует статус 400 для входа и 500 для результата. Класс контроллера с `@Validated` вместо неё использует AOP, если настроена прокси-валидация.

В четвёртом случае тело сервиса уже выполнилось. Нарушение контракта результата прокси по умолчанию поднимает как `ConstraintViolationException`. Это внутренняя ошибка, для которой внешний ответ содержит только нейтральный код 500. Если сервис сообщает об известной ошибке входа, сопоставляйте с 4xx именно это доменное событие на границе API.

**Формат HTTP-ответа.** В DTO ошибки копируются только известные публичные имена полей, стабильные коды и сообщения из фиксированного каталога. Ошибка объекта остаётся в списке с областью `object`. Если поле не входит в публичный контракт, используется та же область. Не сериализуйте исходные `FieldError` или `ConstraintViolation`: они содержат отвергнутое значение, а интерполированное сообщение тоже может содержать данные запроса.

```java
@RestControllerAdvice
class ValidationAdvice {
    record Issue(String scope, String field, String code, String message) {}
    record ValidationErrorResponse(List<Issue> errors) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ValidationErrorResponse> invalidBody(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body(safeErrors(ex.getBindingResult()));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    ResponseEntity<ValidationErrorResponse> invalidMethod(HandlerMethodValidationException ex) {
        var issue = ex.isForReturnValue()
            ? new Issue("server", null, "internal_error", "Внутренняя ошибка")
            : new Issue("request", null, "invalid_request", "Проверьте параметры запроса");
        return ResponseEntity.status(ex.getStatusCode())
            .body(new ValidationErrorResponse(List.of(issue)));
    }

    // В этом API сервисное исключение означает нарушение внутреннего контракта.
    @ExceptionHandler(ConstraintViolationException.class)
    ResponseEntity<ValidationErrorResponse> internalViolation(ConstraintViolationException ex) {
        var issue = new Issue("server", null, "internal_error", "Внутренняя ошибка");
        return ResponseEntity.internalServerError()
            .body(new ValidationErrorResponse(List.of(issue)));
    }

    static ValidationErrorResponse safeErrors(Errors errors) {
        return new ValidationErrorResponse(errors.getAllErrors().stream()
            .map(error -> {
                if (error instanceof FieldError field && "name".equals(field.getField())) {
                    return new Issue("field", "name", "invalid_name", "Проверьте имя");
                }
                return new Issue("object", null, "invalid_object", "Проверьте данные");
            })
            .toList());
    }
}
```

Локальная обработка использует тот же формат. Для детальных ошибок встроенной проверки метода можно пройти результаты по параметрам через `HandlerMethodValidationException.visitResults(...)` и сопоставить их с публичным каталогом.

```java
@PostMapping("/users/local")
ResponseEntity<?> createLocal(@Valid @RequestBody UserRequest req, BindingResult errors) {
    if (errors.hasErrors()) {
        return ResponseEntity.badRequest().body(ValidationAdvice.safeErrors(errors));
    }
    return ResponseEntity.ok(service.create(req));
}
```

## Q5. Как работает каскадная валидация вложенных объектов?

По умолчанию валидатор проверяет только поля самого объекта и **не заходит внутрь** вложенных. Чтобы он спустился глубже и проверил ограничения на полях вложенного объекта, на это поле вешают `@Valid` — это явное разрешение «провалидируй и его тоже».

```java
// Опыт A: orderRef="ORD-17", shippingAddress.zip="12", остальные поля валидны.
// Проверьте A дважды: с @Valid на shippingAddress и после её удаления.
// Опыт B: адрес корректен, items=[null]. Считайте, что проверяется Default.
public class OrderRequest {
    @NotNull
    private String orderRef;

    @Valid
    @NotNull
    private Address shippingAddress;

    @Valid
    @NotEmpty
    private List<OrderItemRequest> items;
}

public class Address {
    @NotBlank private String street;
    @NotBlank private String city;
    @Pattern(regexp = "\\d{6}") private String zip;
}
```

В этом примере `@NotEmpty` отклоняет пустой список и `null` вместо списка. Каскад проверяет ненулевые элементы. Список из одного `null` проходит обе проверки, если на типе элемента нет `@NotNull`. Для запрета таких элементов подойдёт `@NotEmpty List<@NotNull @Valid OrderItemRequest>`. Наличие адреса и содержимое его полей проверяются разными ограничениями. Порядок независимых проверок в одной группе по умолчанию не гарантирован.

**Подводный камень:** без `@Valid` на `shippingAddress` валидатор проверит лишь `shippingAddress != null` (из-за `@NotNull`), но кривой `zip` или пустой `city` внутри `Address` пройдут незамеченными. Это классическая «дыра» — объект формально не `null`, но внутри мусор.

**Глубокая вложенность:** `@Valid` работает рекурсивно. Если `Address` сам содержит поле с `@Valid`, валидатор спустится и туда — каскад идёт на любую глубину, пока проставлены `@Valid`.

## Q6. Что такое группы валидации и зачем они нужны?

Группы позволяют включать **разные наборы ограничений на одном и том же DTO** в зависимости от контекста. Классический случай — один и тот же `UserRequest` используется и при создании, и при обновлении, но правила разные: при создании `id` должен быть пустым (его выдаёт сервер), а при обновлении — обязателен. Без групп пришлось бы заводить два почти одинаковых DTO; с группами хватает одного.

Группа — это просто маркерный интерфейс (без методов). У ограничения указываешь `groups = ...`, а в контроллере через `@Validated(Группа.class)` выбираешь, какой набор активировать:

```java
// Сравните create и update для id=null, name="Ada", password=" ".
// Отдельно сравните вызовы для id=7, name="Ada", password="ok".
public interface OnCreate {}
public interface OnUpdate {}

public class UserRequest {
    @Null(groups = OnCreate.class)       // при создании id должен быть null
    @NotNull(groups = OnUpdate.class)    // при обновлении id обязателен
    private Long id;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class})
    private String name;

    @NotBlank(groups = OnCreate.class)   // только при создании
    private String password;
}

// Контроллер
@PostMapping
public ResponseEntity<?> create(
        @Validated(OnCreate.class) @RequestBody UserRequest req) { ... }

@PutMapping("/{id}")
public ResponseEntity<?> update(
        @Validated(OnUpdate.class) @RequestBody UserRequest req) { ... }
```

**Важный нюанс:** ограничение без явного `groups` попадает в группу `Default.class`. Поэтому `@Validated(OnCreate.class)` проверит только ограничения с `OnCreate`, но **не** проверит те, что без группы - они в `Default` и в выборку не попадут. Если нужны оба набора, указывают обе группы: `@Validated({Default.class, OnCreate.class})` или объявляют `OnCreate extends Default`, если наследование нужно во всех её применениях. Для первого входа из листинга create отклонит пароль, update отклонит отсутствие id. Для второго create отклонит наличие id, update пройдёт проверку. Если полезная нагрузка и жизненный цикл операций существенно различаются, отдельные DTO выражают их контракт проще.

`@GroupSequence` задаёт **порядок** проверки групп: следующая группа проверяется только если предыдущая прошла без ошибок. Это позволяет делать дешёвые проверки раньше дорогих — например, сначала формат поля, и только потом обращение к БД на уникальность:

```java
public interface ExpensiveChecks {}       // уникальность e-mail проверяется запросом в БД

@GroupSequence({Default.class, ExpensiveChecks.class})
public interface OrderedChecks {}
```

Смешивать в одной последовательности взаимоисключающие контекстные группы (`OnCreate` и `OnUpdate` из примера выше) нельзя: их ограничения на `id` противоречат друг другу, и такая последовательность не пройдёт никогда.

## Q7. Как создать кастомную constraint-аннотацию?

Когда стандартных ограничений не хватает (своя бизнес-логика, особый формат), пишут собственное. Обычно это **два артефакта**: сама аннотация (объявляет ограничение и его параметры) и класс-валидатор `ConstraintValidator`, который содержит логику проверки. Исключение — композитные ограничения из Q10: там пишут `@Constraint(validatedBy = {})`, а работу делают навешенные сверху готовые ограничения. Аннотация связывается с валидатором через `@Constraint(validatedBy = ...)`.

**Шаг 1 — объявить аннотацию.** Три элемента (`message`, `groups`, `payload`) обязательны по спецификации. Компилятору они безразличны — код соберётся и без них, но при первой же валидации Hibernate Validator бросит `ConstraintDefinitionException`. Свои параметры (вроде `regexp`) добавляются по необходимости:

```java
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PhoneValidator.class)
@Documented
public @interface Phone {
    String message() default "Неверный формат телефона";
    Class<?>[] groups() default {};         // обязательный элемент
    Class<? extends Payload>[] payload() default {};  // обязательный элемент

    String regexp() default "^\\+7\\d{10}$";
}
```

**Шаг 2 - реализовать `ConstraintValidator<A, T>`** (`A` - аннотация, `T` - тип проверяемого поля). Метод `initialize()` читает параметры аннотации до первой проверки этим экземпляром, `isValid()` - собственно проверка для каждого значения:

```java
public class PhoneValidator implements ConstraintValidator<Phone, String> {

    private Pattern pattern;

    @Override
    public void initialize(Phone annotation) {
        this.pattern = Pattern.compile(annotation.regexp());
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;  // null проверяет @NotNull отдельно
        return pattern.matcher(value).matches();
    }
}
```

**Использование:**

```java
public class UserRequest {
    @Phone
    private String phone;

    @Phone(regexp = "^\\d{7}$", message = "Городской телефон — 7 цифр")
    private String cityPhone;
}
```

**Эмпирическое правило:** для форматных ограничений в `isValid()` не проверять `null` - за обязательность поля отвечает отдельный `@NotNull`, поэтому на `null` возвращают `true`. Ограничения обязательности вроде `@NotNull` и `@NotEmpty` отклоняют `null`. В этом примере отсутствующий телефон проходит, а `""` не соответствует шаблону. Номер `1234567` проходит для `cityPhone`, где регулярное выражение переопределено, и отклоняется для `phone`. `initialize()` выполняется до первого использования конкретного экземпляра, а провайдер может использовать уже инициализированный экземпляр повторно.

## Q8. Как реализовать кросс-field валидацию?

```java
// password="alice-123", confirmPassword="alice-321".
// При несовпадении клиент должен получить ошибку на confirmPassword.
// Входные значения не должны попадать в публичное сообщение.
record RegisterRequest(@NotBlank String password, @NotBlank String confirmPassword) {}
```

**Разбор.** Проверка сравнивает два свойства одного объекта. Ограничение уровня класса получает DTO целиком. Для одного типа используйте типизированный валидатор.

```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordMatchValidator.class)
public @interface PasswordMatch {
    String message() default "Пароли не совпадают";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

@PasswordMatch
record RegisterRequest(@NotBlank String password, @NotBlank String confirmPassword) {}

public class PasswordMatchValidator
        implements ConstraintValidator<PasswordMatch, RegisterRequest> {
    @Override
    public boolean isValid(RegisterRequest request, ConstraintValidatorContext context) {
        if (request == null || Objects.equals(request.password(), request.confirmPassword())) {
            return true;
        }
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
            .addPropertyNode("confirmPassword")
            .addConstraintViolation();
        return false;
    }
}
```

Без `addPropertyNode("confirmPassword")` нарушение привязалось бы к объекту. Вызов `addConstraintViolation()` регистрирует путь на поле. Обязательность обоих значений проверяет `@NotBlank`.

Если аннотация действительно нужна для разных DTO, имена свойств можно передавать как параметры и получать значения через `BeanWrapperImpl`. Такой вариант требует читаемых JavaBean-свойств и проверки конфигурации. Опечатка в имени свойства или исключение геттера означают ошибку приложения. Сообщение «Пароли не совпадают» относится только к результату сравнения.

## Q9. Как создать stateful validator с инъекцией Spring-бинов?

```java
// Spring Boot 3.5.16. Сравните два вызова validate() для email="used@example.org".
// В первом используется бин jakarta.validation.Validator из контекста.
// Во втором Validator получен через Validation.buildDefaultValidatorFactory().
// UserRepository зарегистрирован как Spring-бин, existsByEmail(...) возвращает true.
record Registration(@UniqueEmail String email) {}

public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {
    private final UserRepository users;

    public UniqueEmailValidator(UserRepository users) {
        this.users = users;
    }

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        return email == null || !users.existsByEmail(email);
    }
}
```

**Разбор.** В Boot `LocalValidatorFactoryBean` с контекстом использует `SpringConstraintValidatorFactory`. Фабрика создаёт экземпляр через `AutowireCapableBeanFactory.createBean()`, поэтому работает внедрение через конструктор без `@Component` у валидатора. Стандартный bootstrap с фабрикой провайдера не знает о Spring-бинах. В этом примере нет конструктора без аргументов, и провайдер не сможет создать валидатор. Если оставить конструктор без аргументов и поле `@Autowired`, ошибка проявится при обращении к невнедрённому полю. Даже `""` вызывает репозиторий, поскольку это значение отличается от `null`.

```java
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UniqueEmailValidator.class)
public @interface UniqueEmail {
    String message() default "Email уже зарегистрирован";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
```

Провайдер может повторно использовать экземпляр и вызывать `isValid()` из нескольких потоков. Храните в экземпляре зависимости и параметры ограничения. Данные текущего запроса держите в локальных переменных.

Проверка доступности email помогает рано сообщить о конфликте. Два конкурентных запроса могут получить свободный email до первой записи. Окончательно уникальность обеспечивает `UNIQUE` в БД. Приложение обрабатывает конфликт при записи или фиксации транзакции.

## Q10. Как работает композиция constraints?

Два поля имени должны соблюдать одинаковые правила. Как собрать эти ограничения в одну переиспользуемую аннотацию и управлять тем, какие нарушения получит клиент?

```java
// firstName="7", lastName="Ada"; остальные ограничения отсутствуют.
// Сравните число нарушений для firstName с одной общей ошибкой
// композиции и с отдельной ошибкой каждого нарушенного ограничения.
public class UserRequest {
    @NotNull
    @NotBlank
    @Size(min = 2, max = 50)
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ ]+$")
    private String firstName;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 50)
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ ]+$")
    private String lastName;
}
```

**Разбор.** Композиция — это способ собрать несколько готовых ограничений в одну переиспользуемую аннотацию. Если один и тот же набор проверок (`@NotBlank + @Size + @Pattern`) повторяется на многих полях, вместо копипасты создают мета-аннотацию `@PersonName` и вешают только её. Своего валидатора у неё нет (`validatedBy = {}`) — она лишь «разворачивается» в составляющие ограничения.

```java
@NotNull
@NotBlank
@Size(min = 2, max = 50)
@Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ ]+$")
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {})
@ReportAsSingleViolation
public @interface PersonName {
    String message() default "Некорректное имя";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

// Использование:
public class UserRequest {
    @PersonName
    private String firstName;

    @PersonName
    private String lastName;
}
```

**Роль `@ReportAsSingleViolation`** — определяет детализацию ошибок:
- **без него** — каждое нарушенное вложенное ограничение даёт свою ошибку (клиент увидит и «слишком короткое», и «недопустимый символ» по отдельности);
- **с ним** — проверка составляющих ограничений останавливается при первом нарушении. Возвращается нарушение составного ограничения `@PersonName` с его сообщением («Некорректное имя»). Отдельные нарушения составляющих в результат не попадают.

Для `firstName="7"` нарушены `@Size` и `@Pattern`. Без свёртки будет два нарушения, со свёрткой одно. Порядок проверки составляющих не гарантирован. Выбор зависит от того, что удобнее пользователю: точные подсказки по каждому правилу или единый лаконичный вердикт.

## Q11. Как включить валидацию на уровне сервиса (не только контроллера)?

```java
// Boot 3.5.16, Hibernate Validator присутствует, используется прокси класса.
// Spring управляет сервисом и UserRepository из Q9. В репозитории уже есть used@example.org.
// Через полученный из контекста бин вызовите create(new CreateUserRequest("used@example.org"))
// и findById(0L). Отдельно вызовите createInternally с тем же DTO.
// Сравните автоконфигурацию Boot и замену постпроцессора на экземпляр без настроек.
record CreateUserRequest(@UniqueEmail String email) {}

@Service
@Validated
class UserService {
    public User create(@Valid @NotNull CreateUserRequest req) { return store(req); }
    public User findById(@Positive Long id) { return load(id); }
    public User createInternally(CreateUserRequest req) { return this.create(req); }
}
```

**Разбор.** В Boot при наличии провайдера и без пользовательского `MethodValidationPostProcessor` автоконфигурация поставляет постпроцессор и связывает его с доступным Spring Validator через `setValidatorProvider`. Достаточно пометить бин `@Validated` и вызвать перехватываемый метод через прокси. Для прокси класса класс и метод должны допускать наследование и переопределение. Для JDK-прокси вызов идёт через интерфейс. Прямой вызов обычного объекта, `new UserService(...)` или `this.create(...)` внутри бина эту проверку не запускает.

В обоих внешних вызовах с автоконфигурацией возникает `ConstraintViolationException` до исполнения тела. В первом случае каскад доходит до `@UniqueEmail` и провайдер получает валидатор с репозиторием. Во втором срабатывает `@Positive`. Внутренний вызов проходит в `store`; его собственные проверки или ограничение БД могут сработать позже. При `setAdaptConstraintViolations(true)` прокси вместо обычного `ConstraintViolationException` сообщает о нарушениях через `MethodValidationException`.

Вручную объявленный постпроцессор отключает соответствующую автоконфигурацию Boot. У экземпляра без настройки используется Jakarta bootstrap. Такой валидатор сможет проверить `@Positive`, но фабрика по умолчанию не сможет создать `UniqueEmailValidator` с обязательным конструктором из Q9. MVC при этом может по-прежнему использовать Spring Validator.

Для ручной конфигурации передайте провайдер бина `LocalValidatorFactoryBean`, настроенного в том же Spring-контексте. В примере он единственный Jakarta Validator. Если их несколько, укажите нужный бин через `@Qualifier` или сделайте его основным. Статический фабричный метод позволяет зарегистрировать постпроцессор на ранней фазе, а `ObjectProvider` откладывает запрос валидатора:

```java
@Configuration(proxyBeanMethods = false)
class ValidationConfig {
    @Bean
    static MethodValidationPostProcessor methodValidationPostProcessor(
            ObjectProvider<jakarta.validation.Validator> springValidator) {
        var processor = new MethodValidationPostProcessor();
        processor.setValidatorProvider(springValidator);
        processor.setProxyTargetClass(true);
        return processor;
    }
}
```

В обычном Spring без Boot отдельно объявите бин `LocalValidatorFactoryBean`. Вместо отложенной поставки можно явно вызвать `setValidator(...)` с уже настроенным экземпляром. Результат и статус HTTP разделяйте так же, как в Q4. У проверок `@ConfigurationProperties` и JPA свои точки запуска.

## Q12. Чем отличается валидация в Spring MVC от валидации на сервисном уровне?

```java
// Spring Boot 3.5.16, Spring MVC 6.2.19, Jakarta Validator подключён.
// MVC: POST /validate с читаемым JSON {"name":" "}.
// На классе контроллера нет @Validated, у метода нет BindingResult.
record Dto(@NotBlank String name) {}

@PostMapping("/validate")
void validate(@Valid @RequestBody Dto dto) { /* обработка */ }

// Сервис зарегистрирован как Spring-бин. Для него действует AOP-прокси
// с проверкой методов (MethodValidationPostProcessor, группа Default).
@Validated
class UserService {
    public void save(@NotNull @Valid Dto dto) { /* запись */ }

    public void importBatch() {
        this.save(null); // без собственной проверки аргумента
    }
}

// Два независимых вызова. proxy получен из контекста Spring.
proxy.save(null);
proxy.importBatch(); // внутри вызывается this.save(null)
// Сравните, что запускает проверку и в каких случаях выполняется тело метода.
```

Это два разных механизма: в контроллере валидацию запускает MVC при разборе запроса, на сервисном уровне — AOP-прокси при вызове метода. Отсюда тянутся все различия — разный тип исключения, доступность `BindingResult` и важное ограничение AOP с self-invocation.

| Аспект | Spring MVC (@Valid в контроллере) | Сервисный уровень (@Validated + MethodValidation) |
|---|---|---|
| Механизм | `HandlerMethodArgumentResolver` | AOP proxy (`MethodValidationPostProcessor`) |
| Исключение | `MethodArgumentNotValidException` для `@RequestBody` и `@ModelAttribute` (наследник `BindException`), `HandlerMethodValidationException` для параметров (Boot 3.2+, если на классе нет `@Validated`) | `ConstraintViolationException` |
| `BindingResult` | Можно перехватить в методе | Недоступен |
| Применимость | Аргументы методов-обработчиков; тот же резолверный механизм работает и для `@Payload @Valid` в слушателях сообщений | Любой проксируемый Spring-бин |
| Self-invocation | N/A | Не работает (AOP проблема) |

В HTTP-сценарии резолвер проверяет DTO после чтения JSON. Из-за пробела в `name` возникает `MethodArgumentNotValidException` до тела обработчика. При внешнем `proxy.save(null)` прокси проверяет `@NotNull` на параметре. В стандартном режиме он выбрасывает `ConstraintViolationException` до тела `save`. Вызов `proxy.importBatch()` входит в тело `importBatch`, а внутренний `this.save(null)` доходит до тела `save`.

Если убрать `@NotNull`, оставив только `@Valid`, внешний `proxy.save(null)` тоже дойдёт до тела. Каскадная проверка пропускает `null` и проверяет поля переданного объекта только при его наличии.

**Про self-invocation:** валидация на сервисном уровне идёт через прокси, поэтому вызов одного метода бина из другого метода **этого же** бина (`this.method()`) проходит мимо прокси — и не валидируется. Это та же ловушка, что у `@Transactional`.

**Рекомендация:** держать валидацию входных данных на контроллере (fail fast — отсекаем мусор на границе системы), а `@Validated` на сервисах применять точечно — как страховочный контракт для бинов, которые вызываются в обход HTTP-слоя (фоновые задачи, обработчики событий).

## Q13. Как кастомизировать сообщения об ошибках валидации?

```java
// Hibernate Validator 8.0.3.Final, штатный интерполятор и Jakarta EL доступны.
// Шаблон задан в message самой аннотации. Проверяем значение name = "x".
// Сравните роль каждого токена, порядок подстановки и итоговый текст.
record UserRequest(@Size(min = 2,
    message = "min={min}, cost=${min}, name=${validatedValue}, literal={validatedValue}")
    String name) {}
```

**Разбор.** Сообщения задают тремя способами по нарастанию гибкости: текст прямо в аннотации (проще всего), ссылка на ключ в `.properties` (даёт i18n и переиспользование), плюс интерполяция плейсхолдеров внутри текста. Выбор зависит от того, нужна ли локализация и повторное использование формулировок.

**1. Текст прямо в `message`** — годится для простых случаев и быстрых прототипов:

```java
@NotBlank(message = "Имя обязательно для заполнения")
@Size(min = 2, max = 50, message = "Имя должно быть от {min} до {max} символов")
private String name;
```

**2. Ключ из `ValidationMessages.properties`** (`src/main/resources/ValidationMessages.properties`) — выносит текст из кода. Один ключ переиспользуется на многих полях, а для локализации заводят файлы с суффиксом локали (`ValidationMessages_en.properties`). В `message` подставляют ключ в фигурных скобках:

```properties
user.name.required=Имя пользователя обязательно
user.name.size=Имя должно быть от {min} до {max} символов
user.email.invalid=Некорректный email
```

```java
@NotBlank(message = "{user.name.required}")
@Size(min = 2, max = 50, message = "{user.name.size}")
private String name;
```

**Spring-специфика:** сам стандарт отдаёт `ValidationMessages.properties` реализации - их читает Hibernate Validator. Spring Boot поверх этого пропускает сообщения через `MessageSource` приложения: ключ вида `{user.name.required}` разрешается через общий `messages.properties` по текущей локали, а уже потом отрабатывает стандартный интерполятор. Для автоконфигурации `MessageSource` в Boot нужен базовый `src/main/resources/messages.properties`; одного `messages_ru.properties` недостаточно. В чистом Spring без Boot такой связки нет - там у `LocalValidatorFactoryBean` явно задают `setValidationMessageSource(messageSource)`.

**3. Интерполяция плейсхолдеров** внутри текста сообщения — чтобы вставить параметры ограничения или само проверяемое значение:
- `{min}`, `{max}`, `{value}` — атрибуты аннотации (например, границы `@Size`);
- `${validatedValue}` — проверяемое значение, через выражение EL;
- `${formatter.format('%1$.2f', validatedValue)}` — форматирование значения через EL.

Атрибуты ограничения подставляются раньше выражений EL. Поэтому сообщение из видимого примера будет `min=2, cost=$2, name=x, literal={validatedValue}`. `${min}` сперва содержит совпадение с параметром `{min}`, а у `{validatedValue}` нет одноимённого атрибута или ключа. Для числового значения, например суммы `1.5` при минимуме `2`, `${formatter.format('%1$.2f', validatedValue)}` даст `1.50` при английской локали.

`ParameterMessageInterpolator` подставляет параметры, но оставляет EL без вычисления. В Hibernate Validator 8 EL для пользовательского нарушения, созданного через `ConstraintValidatorContext`, по умолчанию отключён даже со штатным интерполятором. Для публичного ответа используйте сообщения из каталога и избегайте подстановки персональных данных, секретов и иных входных значений.

## Q14. Что такое Spring Validator interface и когда его использовать?

```java
// Один контроллер принимает разные цели привязки, order и customer.
// OrderValidator проверяет только Order. Для items=[] правило запрещает создание.
// Остальные поля корректны. Customer должен проверяться по собственным правилам.
// Где подключить OrderValidator, чтобы правило заказа действовало для order
// и не мешало привязке и валидации customer?
@PostMapping("/orders")
ResponseEntity<?> create(@Valid @ModelAttribute("order") Order order,
                         BindingResult errors) { ... }

@PostMapping("/customers")
ResponseEntity<?> createCustomer(@Valid @ModelAttribute("customer") Customer customer,
                                 BindingResult errors) { ... }
```

**Разбор.** `org.springframework.validation.Validator` - программная альтернатива декларативной Bean Validation: вместо аннотаций на полях логику пишут кодом в отдельном классе. Интерфейс задаёт два метода: `supports()` сообщает, какие типы умеет проверять этот валидатор, а `validate()` содержит сами проверки и складывает найденные проблемы в `Errors` через `rejectValue()`. Подход выигрывает там, где правила сложные, ветвящиеся и опираются на несколько полей сразу - описывать такое аннотациями неудобно.

```java
@Component
public class OrderValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Order.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Order order = (Order) target;

        if (order.getItems() == null || order.getItems().isEmpty()) {
            errors.rejectValue("items", "order.items.empty", "Заказ должен содержать товары");
        }

        if (order.getDeliveryDate() != null &&
            order.getDeliveryDate().isBefore(LocalDate.now().plusDays(1))) {
            errors.rejectValue("deliveryDate", "order.delivery.too-soon",
                "Дата доставки должна быть минимум завтра");
        }
    }
}
```

Чтобы валидатор сработал для запросов конкретного контроллера, его регистрируют в `WebDataBinder` через `@InitBinder`:

```java
@RestController
class OrderController {
    private final OrderValidator orderValidator;

    OrderController(OrderValidator orderValidator) {
        this.orderValidator = orderValidator;
    }

    @InitBinder("order")
    void initOrderBinder(WebDataBinder binder) {
        binder.addValidators(orderValidator);
    }

    @PostMapping("/orders")
    ResponseEntity<?> create(@Valid @ModelAttribute("order") Order order,
                             BindingResult errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.badRequest().body("invalid_order");
        }
        return ResponseEntity.noContent().build();
    }
}
```

Здесь `@InitBinder("order")` совпадает с именем цели, указанным на аргументе. `@Valid` запускает проверку, а `errors.getFieldError("items").getCode()` возвращает `order.items.empty` для заказа без товаров. Если добавлять `OrderValidator` для любой цели, при `Customer` проверка `supports()` на регистрации приведёт к `IllegalStateException`. Другой способ сузить регистрацию заключается в проверке типа `binder.getTarget()`.

**Сценарии применения:**
- ветвящиеся правила, охватывающие объект целиком, а не отдельное поле;
- когда нужен прямой доступ к `BindingResult`/`Errors` и кодам сообщений;
- легаси-проекты, написанные до распространения Bean Validation.

Отдельные зависимости и обращения к БД сами по себе поводом не являются: их закрывает кастомный `ConstraintValidator` со Spring DI (см. Q9).

**Что выбрать:** в новых проектах по умолчанию — Bean Validation, а зависимости и состояние решаются кастомными валидаторами через Spring DI (см. Q9). Spring Validator оставляют для действительно сложной, ветвящейся бизнес-логики, где декларативные аннотации становятся громоздкими.

## Q15. Как валидировать элементы коллекции в контроллере?

```java
// Boot 3.5.16, Spring MVC 6.2.19, Jakarta Validator подключён.
// Все методы в контроллере без @Validated на классе и без BindingResult.
// A: POST /bulk/wrapped {"users":[{"email":"bad"}]}.
// B: POST /bulk/direct [{"email":"bad"}]. Отдельно повторите B с [].
// C: GET /search?tags=java&tags=%20. Элементы tags после привязки: ["java"," "].
// Сравните уровень проверки и место нарушения, видимые вызывающему.
record CreateUserRequest(@NotBlank @Email String email) {}
record BulkRequest(@NotEmpty List<@Valid CreateUserRequest> users) {}

@PostMapping("/bulk/wrapped")
void wrapped(@Valid @RequestBody BulkRequest request) {}

@PostMapping("/bulk/direct")
void direct(@RequestBody List<@Valid CreateUserRequest> users) {}

@GetMapping("/search")
void search(@RequestParam("tags") List<@NotBlank String> tags) {}
```

**Разбор.** В A резолвер аргумента проверяет DTO-обёртку. Некорректный email даёт `MethodArgumentNotValidException` с путём поля `users[0].email`. `@NotEmpty` на свойстве проверяет также размер списка. Каскад на типе элемента проверяет содержимое ненулевых элементов. При требовании исключить `null` добавьте `@NotNull` к типу элемента.

В B и C Spring MVC 6.2.19 распознаёт аннотации на аргументе типа `List` и запускает встроенную проверку метода. Невалидный элемент даёт `HandlerMethodValidationException` с результатом для соответствующего параметра и индексом элемента. В B без `@NotEmpty` пустой список проходит. Ошибки тела и query в этих сценариях имеют HTTP-статус 400.

```java
// Чтобы изменить правила для коллекции целиком, добавьте ограничения на параметр.
@PostMapping("/bulk/direct")
void direct(@RequestBody @NotEmpty List<@Valid CreateUserRequest> users) {}

@GetMapping("/search")
void search(@RequestParam("tags") @NotEmpty @Size(max = 100) List<@NotBlank String> tags) {}
```

В 6.1.0 обнаружение встроенной проверки учитывало прямое ограничение и `@Valid` на самом параметре типа `List`. Одной аннотации внутри `List<...>` было недостаточно для запуска. В 6.1.21 и 6.2.19 такая аннотация учитывается. Поддержка ограничений типа в провайдере появилась ещё в Bean Validation 2.0 и сама по себе не гарантирует запуска проверки при HTTP-вызове.

Если класс контроллера помечен `@Validated` и подключён AOP-постпроцессор, проверка метода идёт через прокси. По умолчанию он сообщает о нарушении через `ConstraintViolationException` с путём Jakarta Validation. Это отличается от `BindingResult` DTO и от структурированного результата встроенного MVC. Для собственного формата и статуса применяйте политику Q4.

## Q16. Типичные ошибки при работе с Bean Validation?

Почти все «валидация не работает» сводятся к одному из сценариев ниже. Общий корень — валидация чаще всего запускается там, где её явно попросили (`@Valid`/`@Validated`) и где вызов прошёл через нужный механизм (MVC-resolver или AOP-прокси). Отдельные интеграции вроде JPA-валидации перед сохранением работают и без этих аннотаций.

| Симптом | Причина | Решение |
|---|---|---|
| Валидация не срабатывает | Забыли `@Valid`/`@Validated` | В контроллере — на параметр; для сервиса — `@Validated` на классе, иначе прокси не создастся |
| Вложенные объекты не валидируются | Нет `@Valid` на поле | Добавить `@Valid` на поле вложенного объекта |
| Нарушение из прокси сервиса | Параметр или результат не соответствует контракту сервиса | Определить на границе API, является ли событие известной ошибкой клиента. Нарушение результата обычно означает 500, детали значения в ответе скрыты |
| Кастомный validator не получает DI | Валидатор создан не Spring-фабрикой — например, через `Validation.buildDefaultValidatorFactory()` | Валидировать через Spring-бин `Validator` (`LocalValidatorFactoryBean`) — тогда зависимости внедряются, `@Component` для этого не требуется |
| Self-invocation не валидируется | AOP проблема | Вынести в отдельный бин или inject self |
| Groups не работают | Используется `@Valid` вместо `@Validated` | Для групп нужен `@Validated(Group.class)` |
| `null` не проходит `@NotBlank` | `@NotBlank` включает проверку null | Нормальное поведение; `@NotBlank` отклоняет `null`, пустую строку и строку из одних пробельных символов |

В JPA при `jakarta.persistence.validation.mode=AUTO` и наличии провайдера жизненный цикл по умолчанию проверяет группу `Default` на pre-persist и pre-update. Например, `entityManager.persist(new Customer(""))` для сущности с `@NotBlank String name` приводит к нарушению Bean Validation на событии сохранения. При обновлении существующего объекта до фиксации можно явно вызвать `flush()`, чтобы наблюдать проверку записи. Без провайдера в режиме AUTO автоматической проверки нет.

При автоматической проверке Jakarta Persistence 3.2 обход ассоциаций с другими сущностями запрещён. Для вложенного `@Embeddable` ставьте `@Valid` там, где нужен каскад. Связанная сущность проверяется на собственном событии жизненного цикла или при явном вызове подходящего валидатора. Флаг каскада операции JPA и обход Bean Validation решают разные задачи.


---

## See also

- [Spring MVC](spring-mvc-interview.md) — `@Valid` в контроллерах, `BindingResult`, обработка ошибок
- [Spring Boot](spring-boot-interview.md) — `spring-boot-starter-validation`, автоконфигурация `ValidationAutoConfiguration`
- [Spring Framework](spring-framework-interview.md) — `@Validated` как AOP-триггер, `MethodValidationPostProcessor`
- [Spring AOP](spring-aop-interview.md) — `@Validated` работает через AOP-прокси; self-invocation проблема
- [Spring Security](spring-security-interview.md) — `@PreAuthorize` рядом с `@Validated` — порядок применения
- [Java Annotations](../../programming-languages/java/java-annotations-interview.md) — `@Constraint`, `@Target`, `@Retention` для кастомных constraints
- [Java Exceptions](../../programming-languages/java/java-exceptions-interview.md) — `ConstraintViolationException`, `MethodArgumentNotValidException`
- [HTTP & REST](../../api/http-rest-interview.md) — возврат `400 Bad Request` с деталями ошибок, Problem Details (RFC 9457, ранее RFC 7807)
- [Spring Data JPA](spring-data-jpa-interview.md) — валидация Entity перед persist через `@PrePersist`/Hibernate Validator
- [Unit Testing](../../testing/unit-testing-interview.md) — тестирование валидационных ограничений через `ValidatorFactory`
- [Шпаргалка: Spring Validation: Полное руководство по](../../../frameworks/java-frameworks/spring/spring-validation.md) — теория
