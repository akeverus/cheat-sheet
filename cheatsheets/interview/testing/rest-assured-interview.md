---
title: "Вопросы на собеседовании: REST Assured"
description: "REST Assured для тестирования REST API: BDD-синтаксис given/when/then, JsonPath, валидация JSON Schema, аутентификация, спецификации, интеграция с JUnit"
tags:
  - interview
  - testing
  - rest-assured-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "REST Assured"
  - "REST Assured interview"
  - "REST Assured собеседование"
prerequisites:
  - "[[rest-assured]]"
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: `REST Assured`

`REST Assured` — Java DSL для тестирования HTTP API с цепочкой `given().when().then()`. Он работает с JUnit, поддерживает проверки JSON и XML, а через отдельный модуль может запускать запросы к Spring MVC без сервера.

В примерах используются Java 17+, REST Assured 6.3.0 и JUnit Jupiter. HTTP-запросы адресованы собственной тестовой фикстуре. Если в листинге адрес опущен, задайте его в настройке запроса для этого теста. Примеры объектного JSON предполагают Jackson 2 в classpath.

В REST Assured 6.0 появилась поддержка Jackson 3, минимальная версия Java поднялась до 17. В 6.3.0 основной артефакт включает GPath-модули. В 7.x основной артефакт использует HTTP-клиент JDK, а для примеров GPath отдельно подключают `json-path-gpath` и `xml-path-gpath`. [REST Assured 6.0](https://rest-assured.io/release-notes/6-0/), [REST Assured 6.3](https://rest-assured.io/release-notes/6-3/), [Модули REST Assured 7](https://rest-assured.io/docs/modules/).

## Полезные ссылки

### Официальная документация

- [REST Assured Docs](https://rest-assured.io/) — официальная документация
- [REST Assured GitHub](https://github.com/rest-assured/rest-assured) — репозиторий с примерами
- [Baeldung: REST Assured](https://www.baeldung.com/rest-assured-tutorial) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [Q1. Что такое REST Assured и для чего он используется?](#q1)
- [Q2. Какой BDD-синтаксис используется?](#q2)
- [Q3. Как отправить POST-запрос с JSON-телом?](#q3)
- [Q4. Как извлекать значения из ответа?](#q4)
- [Q5. Что такое JsonPath и как он используется в REST Assured?](#q5)
- [Q6. Как реализовать аутентификацию?](#q6)
- [Q7. Что такое RequestSpecification и когда его использовать?](#q7)
- [Q8. Как использовать ResponseSpecification?](#q8)
- [Q9. Как обрабатывать query parameters и path variables?](#q9)
- [Q10. Как интегрировать REST Assured со Spring Boot Test?](#q10)
- [Q11. Как валидировать XML-ответы?](#q11)
- [Q12. Как протестировать WebSocket или SSE?](#q12)
- [Q13. Как организовать тестовые данные?](#q13)
- [Q14. Какие проблемы могут возникнуть при использовании REST Assured?](#q14)
- [Q15. Чем REST Assured отличается от WebTestClient и TestRestTemplate?](#q15)
- [See also](#see-also)

<a id="q1"></a>

## Q1. Что такое REST Assured и для чего он используется?

```text
REST Assured 6.3.0, Java 17+. Тест проверяет уже запущенный HTTP-сервис вне Spring.
GET /users/1 должен вернуть HTTP 200, JSON с именем Alice и email в домене example.com.
Какую часть этой проверки выполняет базовая библиотека REST Assured?
```

**REST Assured** — Java-библиотека (DSL) для тестирования REST API: одной цепочкой методов вы отправляете HTTP-запрос и проверяете ответ, не возясь вручную с HTTP-клиентом и парсингом JSON.

Главная ценность — читаемость. Тест строится в стиле **Given-When-Then** и читается почти как обычный текст: «дано — такой запрос, когда — отправляем GET, тогда — статус 200 и поле name равно Alice». Под капотом REST Assured сам выполняет HTTP-вызов, разбирает тело ответа и сверяет значения с Hamcrest-матчерами.

```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>6.3.0</version>
    <scope>test</scope>
</dependency>
```

```java
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Test
void getUserById() {
    given()
        .baseUri("http://localhost:8080")
        .accept(ContentType.JSON)
    .when()
        .get("/users/1")
    .then()
        .statusCode(200)
        .body("name", equalTo("Alice"))
        .body("email", endsWith("@example.com"))
        .body("age", greaterThanOrEqualTo(18));
}
```

**Сценарии применения:**

- интеграционные тесты REST API (основной кейс);
- contract testing — частично, как проверка, что ответ совпадает с ожидаемым контрактом;
- smoke-тесты в CI/CD — быстрая проверка, что развёрнутый сервис отвечает.

<a id="q2"></a>

## Q2. Какой BDD-синтаксис используется?

```text
POST /users принимает JSON {"name":"Alice","email":"alice@example.com"}.
Ожидаются HTTP 201, непустой id в JSON и заголовок Location с адресом нового пользователя.
Как разложить настройку, отправку и проверки по цепочке REST Assured?
В какой момент происходит HTTP-вызов?
```

Обычный стиль REST Assured — **Given-When-Then**:

- `given()` — **Arrange**: всё, что настраивает запрос (базовый URL, заголовки, авторизация, тело).
- `when()` — переход к **Act**: после него обычно указывают HTTP-метод и путь. Запрос отправляет вызов `get`, `post` и т. п., а не само `when()`.
- `then()` — **Assert**: проверки ответа (статус, поля тела, заголовки, время).

```java
String token = "fixture-token";

given()                           // Arrange — настройка запроса
    .baseUri("http://127.0.0.1:8080")
    .header("Authorization", "Bearer " + token)
    .contentType(ContentType.JSON)
    .body(Map.of("name", "Alice", "email", "alice@example.com"))
.when()                            // далее — HTTP-вызов
    .post("/users")
.then()                            // Assert — проверки
    .statusCode(201)
    .body("id", notNullValue())
    .header("Location", containsString("/users/"))
    .time(lessThan(2000L));        // проверка времени ответа
```

Это соглашение о читаемости, а не запрет API: `when()` возвращает `RequestSpecification`, поэтому до `get()` можно добавить, например, `header(...)`. Есть и стиль `given().expect().statusCode(200).when().get("/users/1")`: ожидания описываются заранее, но проверяются на полученном ответе. Длительность в `time(...)` относится к клиентскому запросу, а не только к работе серверного обработчика.

<a id="q3"></a>

## Q3. Как отправить POST-запрос с JSON-телом?

```text
REST Assured 6.3.0, Java 17+, Jackson 2 доступен в classpath.
POST /users ожидает Content-Type: application/json.
Один и тот же вход представлен тремя способами:
String: {"name":"Alice","email":"alice@example.com"}
Map<String, String>: name=Alice, email=alice@example.com
CreateUserRequest(String name, String email): Alice, alice@example.com
Какие входы можно передать в body(...) и для каких нужен маппер?
```

Тело запроса в `.body(...)` можно задать тремя способами — выбор зависит от того, что под рукой и насколько важна типобезопасность:

- **строкой** — когда нужно полностью контролировать JSON (например, проверить заведомо «битое» тело);
- **Java-объектом** — REST Assured сериализует его по `contentType`, если на classpath есть подходящий маппер, например Jackson или Gson;
- **`Map`** — для небольшого тела без отдельного DTO. Как и для POJO, для JSON-сериализации нужен доступный или явно заданный object mapper. Готовая JSON-строка сериализации уже не требует.

```java
record CreateUserRequest(String name, String email) {}

// Вариант 1: JSON как строка
@Test
void createUser() {
    String body = """
        {
            "name": "Alice",
            "email": "alice@example.com"
        }
        """;

    given()
        .contentType(ContentType.JSON)
        .body(body)
    .when()
        .post("/users")
    .then()
        .statusCode(201);
}

// Вариант 2 — объект Java (авто-сериализация)
@Test
void createUserFromObject() {
    CreateUserRequest request = new CreateUserRequest("Alice", "alice@example.com");

    given()
        .contentType(ContentType.JSON)
        .body(request)  // auto-serialized to JSON
    .when()
        .post("/users")
    .then()
        .statusCode(201);
}

// Вариант 3 — Map
@Test
void createUserFromMap() {
    Map<String, Object> body = Map.of(
        "name", "Alice",
        "email", "alice@example.com"
    );

    given()
        .contentType(ContentType.JSON)
        .body(body)
    .when()
        .post("/users")
    .then()
        .statusCode(201);
}
```

<a id="q4"></a>

## Q4. Как извлекать значения из ответа?

```text
REST Assured 6.3.0. POST /users вернул HTTP 201, Content-Type: application/json
и тело {"id":42,"name":"Alice"}. Нужно проверить статус, получить числовой id
из того же ответа и подставить его в отдельный GET /users/{id}. Как это сделать?
```

Когда мало проверить ответ — нужно достать из него значение и использовать дальше (например, ID созданной сущности для следующего запроса), — цепочку завершают вызовом `.extract()`. После него доступны три уровня детализации:

- **`extract().jsonPath().getLong("id")`** — вытащить конкретное поле по JsonPath.
- **`extract().response()`** — получить весь объект `Response` и дальше разбирать его как угодно.
- **`extract().as(User.class)`** — десериализовать всё тело в POJO.

```java
// extract() — один из способов получить значение
@Test
void extractValues() {
    Long userId = given()
        .contentType(ContentType.JSON)
        .body(Map.of("name", "Alice"))
    .when()
        .post("/users")
    .then()
        .statusCode(201)
    .extract()
        .jsonPath()
        .getLong("id");

    // Использование извлечённого ID
    given()
    .when()
        .get("/users/" + userId)
    .then()
        .statusCode(200);
}

// Извлечение всего ответа
@Test
void extractResponse() {
    Response response = given()
    .when()
        .get("/users")
    .then()
        .statusCode(200)
    .extract()
        .response();

    int userCount = response.jsonPath().getList("users").size();
    String firstName = response.jsonPath().getString("users[0].name");
}

// Для ответа {"id":42,"name":"Alice"} с Content-Type: application/json
record User(long id, String name) {}

@Test
void extractAsObject() {
    User user = given()
    .when()
        .get("/users/42")
    .then()
        .statusCode(200)
    .extract()
        .as(User.class);

    assertEquals("Alice", user.name());
}
```

<a id="q5"></a>

## Q5. Что такое JsonPath и как он используется в REST Assured?

```text
REST Assured 6.3.0, io.restassured.path.json.JsonPath.
GET /users: {"users":[{"id":1,"name":"Alice","age":30},{"id":2,"name":"Bob","age":25}],"total":2}
ID уникальны, порядок в массиве контрактом не задан.
Как выразить проверку имени для id=2 прямо в пути к данным?
```

**JsonPath** — язык навигации по структуре JSON, аналог XPath для XML. В REST Assured это первый аргумент в `.body("...", matcher)`: вы указываете путь к полю, а матчер проверяет его значение.

Важная деталь: JsonPath в REST Assured основан на **Groovy GPath**, а не на «классическом» JsonPath с `$.` и `[?(...)]`. Отсюда поддержка Groovy-замыканий (`find`, `findAll`, `collect`) прямо в строке пути.

```json
{
  "users": [
    {"id": 1, "name": "Alice", "age": 30},
    {"id": 2, "name": "Bob", "age": 25}
  ],
  "total": 2
}
```

```java
@Test
void jsonPathExamples() {
    given()
    .when()
        .get("/users")
    .then()
        // Простой доступ
        .body("total", equalTo(2))
        .body("users[0].name", equalTo("Alice"))
        .body("users[1].age", equalTo(25))

        // Wildcards
        .body("users.name", hasItems("Alice", "Bob"))
        .body("users.age", everyItem(greaterThan(20)))

        // Filter — найти имя пользователя с id=2
        .body("users.find { it.id == 2 }.name", equalTo("Bob"))

        // FindAll — все имена пользователей старше 28
        .body("users.findAll { it.age > 28 }.name", hasItem("Alice"))

        // Collect
        .body("users.collect { it.name }", hasSize(2));
}
```

Что доступно для работы с массивами:

- **`find { ... }`** — первый элемент, удовлетворяющий условию (`it` — текущий элемент).
- **`findAll { ... }`** — все подходящие элементы.
- **`collect { ... }`** — преобразовать каждый элемент (например, собрать одно поле из всех).
- **`hasItems` / `everyItem` / `hasSize`** — Hamcrest-матчеры для проверки коллекций целиком.

В примере `find` возвращает объект с `id=2`, поэтому обращение к `.name` даёт `Bob` при обоих порядках массива. `hasItem("Alice")` подтверждает наличие имени в результате `findAll`. Для проверки точного множества имён подходит `containsInAnyOrder(...)`, для фиксированного порядка подходит `contains(...)`. [Движки путей REST Assured](https://rest-assured.io/docs/usage/setup/).

**Выбор адресации:** если контракт не фиксирует порядок, конкретную сущность ищут через `find` по уникальному полю. Для проверки сортировки или фиксированной позиции нужен индекс (`users[0]`); поиск по ID такую проверку не заменяет (см. Q14).

<a id="q6"></a>

## Q6. Как реализовать аутентификацию?

```text
REST Assured 6.3.0, стандартный HTTP-клиент и новая фикстура.
GET /api/protected возвращает 401 без WWW-Authenticate, если в запросе
нет Authorization. С корректными тестовыми учётными данными Basic ответ 200.
Нет перенаправлений, ранее согласованной аутентификации и общего заголовка.
Как отличаются исходящий запрос и итоговый статус в двух режимах Basic?
```

REST Assured даёт встроенные методы под каждую распространённую схему авторизации, так что вручную собирать заголовки приходится редко:

- **`auth().basic(user, pass)`** — HTTP Basic.
- **`auth().digest(user, pass)`** — HTTP Digest.
- **`auth().oauth2(token)`** — добавляет `Authorization: Bearer <token>` (универсальный способ для bearer-токенов).
- **ручной `header("Authorization", ...)`** — когда нужна нестандартная схема или полный контроль над заголовком.

При `auth().basic(user, pass)` исходный запрос к новой фикстуре уходит без Basic-заголовка. Повтор с учётными данными возможен после `401` с подходящим `WWW-Authenticate: Basic …`. В условии challenge отсутствует, поэтому запрос получает `401`. `auth().preemptive().basic(user, pass)` отправляет заголовок сразу и в этой фикстуре получает `200`. `oauth2(token)` передаёт уже выданный токен. Получение и обновление токена требуют отдельной обвязки. [Аутентификация REST Assured](https://rest-assured.io/docs/usage/authentication/).

Типичный паттерн в интеграционных тестах — сначала залогиниться (получить токен из ответа через `extract()`), затем подставить его в защищённые запросы.

```java
// Фикстура возвращает 401 без challenge
@Test
void basicAuth() {
    given()
        .auth().basic("fixture-user", "fixture-password")
    .when()
        .get("/api/protected")
    .then()
        .statusCode(401);
}

@Test
void preemptiveBasicAuth() {
    given()
        .auth().preemptive().basic("fixture-user", "fixture-password")
    .when()
        .get("/api/protected")
    .then()
        .statusCode(200);
}

// OAuth 2.0
@Test
void oauth2() {
    given()
        .auth().oauth2("access-token-here")
    .when()
        .get("/api/bearer-protected")
    .then()
        .statusCode(200);
}

// Bearer token (ручной способ)
@Test
void bearerToken() {
    given()
        .header("Authorization", "Bearer " + token)
    .when()
        .get("/api/bearer-protected")
    .then()
        .statusCode(200);
}

// Digest Auth
@Test
void digestAuth() {
    given()
        .auth().digest("user", "password")
    .when()
        .get("/api/digest-protected")
    .then()
        .statusCode(200);
}

// Получение токена и использование в следующем запросе
@Test
void loginAndUseToken() {
    String token = given()
        .contentType(ContentType.JSON)
        .body(Map.of("username", "alice", "password", "secret"))
    .when()
        .post("/auth/login")
    .then()
        .statusCode(200)
    .extract()
        .path("token");

    given()
        .auth().oauth2(token)
    .when()
        .get("/users/me")
    .then()
        .body("username", equalTo("alice"));
}
```

<a id="q7"></a>

## Q7. Что такое RequestSpecification и когда его использовать?

```text
REST Assured 6.3.0. Тесты /v1/users и /v1/orders ходят в одну локальную
фикстуру и передают одинаковые Accept: application/json и Bearer-токен.
Путь и query-параметры этих запросов разные.
Как убрать повтор общей настройки, сохранив параметры каждого запроса?
```

**RequestSpecification** — собранная заранее конфигурация запроса (базовый URL, путь, заголовки, авторизация, логирование), которую можно переиспользовать во всех тестах через `.spec(specification)`.

Зачем это нужно: без спецификации каждый тест повторяет один и тот же boilerplate — `baseUri`, `contentType`, токен. Это дублирование, и при смене, например, базового URL пришлось бы править десятки тестов. `RequestSpecification` выносит общую настройку в одно место (обычно в базовый класс или `@BeforeEach`), а тесты оставляют только то, что специфично для каждого случая.

```java
abstract class ApiTestBase {
    protected abstract String getToken();

    protected RequestSpecification specification;

    @BeforeEach
    void setUp() {
        specification = new RequestSpecBuilder()
            .setBaseUri("http://127.0.0.1:8080")
            .setBasePath("/v1")
            .setContentType(ContentType.JSON)
            .setAccept("application/json")
            .addHeader("X-Request-Id", UUID.randomUUID().toString())
            .setAuth(RestAssured.oauth2(getToken()))
            .build();
    }
}

class UserApiTest extends ApiTestBase {
    @Override
    protected String getToken() {
        return "fixture-token";
    }

    @Test
    void getUser() {
        given()
            .spec(specification)              // используем общую спецификацию
        .when()
            .get("/users/1")
        .then()
            .statusCode(200);
    }
}
```

Для отдельного запроса можно дополнить настройки, например `given().spec(specification).queryParam("page", 2)`. Идентификатор из настройки `@BeforeEach` создаётся на один тест. Если серверу нужен отдельный идентификатор на каждый HTTP-запрос, задавайте его при формировании запроса. Общий изменяемый объект спецификации держите вне конкурентных изменений. [Переиспользование спецификаций](https://rest-assured.io/docs/usage/specification-reuse/).

<a id="q8"></a>

## Q8. Как использовать ResponseSpecification?

```text
REST Assured 6.3.0. Все три GET-эндпоинта должны вернуть 200,
application/json и непустой заголовок X-Rate-Limit-Remaining.
Ограничение длительности одинаково. Только GET /users/1 должен вернуть name=Alice.
Как применить общие ожидания и проверку имени к одному ответу?
```

**ResponseSpecification** хранит повторяемые ожидания ответа: статус, content type, заголовки, тело и время. Её можно подключить через `.then().spec(responseSpec)` и добавить проверки конкретного ответа.

В примере спецификация — поле класса: локальная переменная из `setUp()` недоступна в `fetchUser()`. Предполагается, что тестовый сервер на `localhost:8080` для этого запроса возвращает JSON, статус 200 и указанный заголовок.

```java
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class UserApiResponseTest {
    private ResponseSpecification responseSpec;

    @BeforeEach
    void setUp() {
        responseSpec = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .expectContentType(ContentType.JSON)
            .expectHeader("X-Rate-Limit-Remaining", not(isEmptyOrNullString()))
            .expectResponseTime(lessThan(2000L))
            .build();
    }

    @Test
    void fetchUser() {
        given().baseUri("http://localhost:8080")
        .when().get("/users/1")
        .then().spec(responseSpec)
            .body("name", equalTo("Alice"));
    }
}
```

`build()` создаёт описание ожиданий; для проверки нужен реальный ответ: запрос с подключённой спецификацией либо `responseSpec.validate(response)`. Ожидания разрешено задать и до HTTP-вызова через `expect().spec(responseSpec).when().get(...)`.

При слиянии спецификаций нельзя рассчитывать на логическое AND любых конфликтующих настроек: в REST Assured 6.3.0 переданная спецификация может перезаписать status code, status line, content type и root path; ожидания тела, заголовков и cookies объединяются. Учитывайте порядок подключения. [Контракт `ResponseSpecification.spec()`](https://github.com/rest-assured/rest-assured/blob/rest-assured-6.3.0/rest-assured/src/main/java/io/restassured/specification/ResponseSpecification.java).

<a id="q9"></a>

## Q9. Как обрабатывать query parameters и path variables?

```text
REST Assured 6.3.0, URL-кодирование по умолчанию.
Для GET /users/{userId}/orders идентификатор 123 входит в путь,
а исходное значение q равно "красный шар". Сервер должен получить его без изменений после декодирования.
Другие запросы отправляют поля urlencoded-формы и локальный файл как multipart.
Какие методы подходят каждому месту передачи данных?
```

REST Assured разделяет виды параметров по отдельным методам. Автоматическое URL-кодирование включено по умолчанию; `urlEncodingEnabled(false)` его отключает. Обычно передают исходные значения: предварительное percent-encoding без учёта настройки может привести к повторному кодированию.

- **`queryParam(name, value)`** — параметры строки запроса: `?page=0&size=20`.
- **`pathParam(name, value)`** — подстановка в шаблон пути `{userId}`; путь остаётся читаемым, а значения подставляются по имени.
- **`formParam(name, value)`** — поля формы `application/x-www-form-urlencoded` (классические HTML-формы, логин).
- **`multiPart(...)`** — `multipart/form-data` для загрузки файлов вместе с другими полями.

```java
// Query Parameters
@Test
void queryParams() {
    given()
        .queryParam("page", 0)
        .queryParam("size", 20)
        .queryParam("q", "красный шар")
    .when()
        .get("/users")
    .then()
        .statusCode(200);
}

// Path Parameters
@Test
void pathParams() {
    given()
        .pathParam("userId", 123)
        .pathParam("orderId", 456)
    .when()
        .get("/users/{userId}/orders/{orderId}")  // подставит 123 и 456
    .then()
        .statusCode(200);
}

// Form Parameters (application/x-www-form-urlencoded)
@Test
void formParams() {
    given()
        .contentType(ContentType.URLENC)
        .formParam("username", "alice")
        .formParam("password", "secret")
    .when()
        .post("/auth/login")
    .then()
        .statusCode(200);
}

// Multipart file upload
@Test
void fileUpload() {
    given()
        .multiPart("file", new File("test.pdf"), "application/pdf")
        .multiPart("description", "Test file")
    .when()
        .post("/documents")
    .then()
        .statusCode(201);
}
```

<a id="q10"></a>

## Q10. Как интегрировать REST Assured со Spring Boot Test?

```text
Spring Boot 3.5, Spring MVC, REST Assured 6.3.0.
В одном тесте нужен реальный HTTP-запрос к встроенному серверу с портом,
выделенным при старте. В другом нужны MVC-контроллер и фильтр, явно
зарегистрированный в MockMvc. Сервер для второго теста не запускается.
Какой клиент и какую настройку выбрать для каждого теста?
```

Есть два режима интеграции, и выбор между ними — это компромисс «реалистичность против скорости»:

- **Полный старт сервера** — `@SpringBootTest(webEnvironment = RANDOM_PORT)`: Spring поднимает встроенный сервер на случайном порту, его номер берётся через `@LocalServerPort` и задаётся локально через `given().port(port)`. Запросы идут по реальному HTTP через весь стек (фильтры, сериализация, сеть) — максимально близко к продакшену, но медленнее.
- **Без сервера** — `RestAssuredMockMvc` поверх `MockMvc`: запросы проходят через Spring MVC без сети и без поднятия сервера. Зарегистрированные в `MockMvc` servlet-фильтры при этом могут выполняться; поведение самого servlet-контейнера этим режимом не проверяется.

Для сетевой проверки в Boot 3.5 используйте `org.springframework.boot.test.web.server.LocalServerPort`. Для MVC-среза `@WebMvcTest` импортируется из `org.springframework.boot.test.autoconfigure.web.servlet`. В Boot 4.0 MVC-тестовая инфраструктура вынесена в отдельный модуль, а пакет аннотации меняется на `org.springframework.boot.webmvc.test.autoconfigure`. Для среза предоставьте зависимости контроллера и нужные настройки фильтров. [Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html), [Spring Boot 4.0](https://docs.spring.io/spring-boot/4.0/reference/testing/spring-boot-applications.html), [Адаптер REST Assured для MockMvc](https://rest-assured.io/docs/spring/mock-mvc/).

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserApiIntegrationTest {

    @LocalServerPort
    private int port;

    @Test
    void shouldCreateUser() {
        given()
            .baseUri("http://127.0.0.1")
            .port(port)
            .contentType(ContentType.JSON)
            .body(new CreateUserRequest("Alice", "alice@example.com"))
        .when()
            .post("/api/users")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("name", equalTo("Alice"));
    }
}
```

```java
// Альтернатива — RestAssuredMockMvc для MVC тестов без старта сервера
@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnUser() {
        RestAssuredMockMvc.given()
            .mockMvc(mockMvc)
            .contentType(ContentType.JSON)
        .when()
            .get("/api/users/1")
        .then()
            .statusCode(200);
    }
}
```

<a id="q11"></a>

## Q11. Как валидировать XML-ответы?

```text
REST Assured 6.3.0. GET /users отдаёт application/xml.
<users><user id="1"><name>Alice</name><email>alice@example.com</email></user></users>
Нужно отдельно проверить id и name первого элемента и соответствие users.xsd.
Схема доступна в classpath. XML без пространства имён.
Какие проверки выражают каждое из требований?
```

REST Assured работает не только с JSON: для XML вместо JsonPath применяется **XPath-подобный GPath**, а тело сверяется теми же Hamcrest-матчерами. Два уровня проверки:

- **по содержимому** - навигация по дереву (`users.user[0].name`) и обращение к атрибутам через `@` (`users.user[0].@id`);
- **по структуре** — `matchesXsdInClasspath("users.xsd")` валидирует весь ответ против XSD-схемы, проверяя не отдельные поля, а соответствие документа контракту.

```java
// Пример XML ответа
/*
<users>
    <user id="1">
        <name>Alice</name>
        <email>alice@example.com</email>
    </user>
</users>
*/

@Test
void validateXml() {
    given()
        .accept(ContentType.XML)
    .when()
        .get("/users")
    .then()
        .statusCode(200)
        .contentType(ContentType.XML)
        // GPath: элементы и атрибуты
        .body("users.user[0].name", equalTo("Alice"))
        .body("users.user[0].@id", equalTo("1"));
}

// Статический импорт: io.restassured.matcher.RestAssuredMatchers.matchesXsdInClasspath
@Test
void validateAgainstSchema() {
    given()
        .accept(ContentType.XML)
    .when()
        .get("/users")
    .then()
        .body(matchesXsdInClasspath("users.xsd"));
}
```

Аналогичная структурная проверка есть и для JSON — через отдельный модуль `io.rest-assured:json-schema-validator`. Он даёт статический матчер `matchesJsonSchemaInClasspath("user-schema.json")`, который подставляется в `body(...)` точно так же, как `matchesXsdInClasspath`. Файл схемы лежит в classpath (обычно `src/test/resources`). Матчер проверяет выраженные в схеме ограничения: отсутствие JSON-поля обнаружится, если оно обязательно, например через `required`; неподходящий тип — при заданном `type`. Одного `properties` недостаточно, чтобы требовать присутствия поля. Схема может ограничивать и значения, например через `enum`, но не подтверждает автоматически все бизнес-правила или совместимость API. [JSON Schema: обязательные свойства](https://json-schema.org/understanding-json-schema/reference/object#requiredproperties).

<a id="q12"></a>

## Q12. Как протестировать WebSocket или SSE?

```text
REST Assured 6.3.0.
GET /events/finite возвращает text/event-stream и завершает HTTP-ответ после двух событий.
GET /events/live продолжает передавать события, пока клиент не отменит чтение.
Для /chat нужно отправить WebSocket-сообщение и проверить ответное сообщение.
Как выбрать инструмент для каждого из трёх тестов?
```

REST Assured рассчитан на HTTP-запрос и ответ. Для непрерывного SSE и обмена WebSocket нужен клиент, который умеет читать поток или сообщения по мере поступления.

- **SSE (Server-Sent Events)** — короткий поток, который сервер завершает, можно получить обычным GET и проверить как строку через `extract().asString()`. Если ответ не заканчивается, такой тест будет ждать завершения вместо последовательной обработки событий.
- **WebSocket** требует клиента для открытия сессии и обмена сообщениями. Подойдут `java.net.http.WebSocket` (JDK 11+) и Spring `StandardWebSocketClient`.
- **Непрерывный SSE** можно проверять через `WebTestClient` с `returnResult(...).getResponseBody()` и Reactor `StepVerifier`. Проверьте ожидаемые события, задайте предел ожидания и отмените подписку после проверенной порции. [Потоковые ответы в WebTestClient](https://docs.spring.io/spring-framework/reference/testing/webtestclient.html#webtestclient-stream), [WebSocket в JDK 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.net.http/java/net/http/WebSocket.html).

```java
// Для Server-Sent Events — можно получить стрим как text
@Test
void testSSE() {
    String events = given()
        .accept("text/event-stream")
    .when()
        .get("/events/finite") // тестовый endpoint завершает поток
    .then()
        .statusCode(200)
        .contentType("text/event-stream")
    .extract()
        .asString();

    assertThat(events).contains("event: order-created");
}

// Для WebSocket — использовать отдельную библиотеку, например:
// - Spring StandardWebSocketClient
// - java.net.http.WebSocket
// - okhttp3.WebSocket
```

<a id="q13"></a>

## Q13. Как организовать тестовые данные?

```text
Тесты POST /users используют большой эталонный JSON и несколько типовых
пользователей. Для email нужно отдельно проверить валидное и невалидное
значение, JSON null, пустую строку и отсутствие поля.
REST Assured 6.3.0, JUnit Jupiter 5.10.3, стандартный Jackson 2.
Как организовать данные так, чтобы сценарии оставались различимыми?
```

Цель — чтобы данные не дублировались по тестам и были читаемыми. Три приёма, которые хорошо комбинируются:

- **JSON-фикстуры в файлах** - тело запроса хранится в `src/test/resources/*.json` и читается из classpath как ресурс. Удобно для крупных/реалистичных payload'ов, которые неудобно держать в коде.
- **Builder-методы** — статические фабрики (`validUser()`, `userWithRole(...)`) возвращают готовые объекты. Тест читается по смыслу, а изменение схемы данных правится в одном месте.
- **`@ParameterizedTest`** — один тест прогоняется на наборе входов (валидный/невалидный email и ожидаемый статус). Устраняет копипасту почти одинаковых тестов и заставляет явно перечислить граничные случаи.

```java
// 1. Test fixtures через JSON файлы
@Test
void fromJsonFile() throws IOException {
    try (var input = Objects.requireNonNull(getClass().getResourceAsStream("/user.json"))) {
        given()
            .contentType(ContentType.JSON)
            .body(input.readAllBytes())
        .when()
            .post("/users")
        .then()
            .statusCode(201);
    }
}

// 2. Builder pattern для тестовых данных
record UserFixture(String name, String email, int age, String role) {}

class TestDataBuilder {
    public static UserFixture validUser() {
        return new UserFixture("Alice", "alice@example.com", 30, "viewer");
    }

    public static UserFixture userWithRole(String role) {
        return new UserFixture("Bob", "bob@example.com", 25, role);
    }
}

// 3. @ParameterizedTest для разных сценариев
@ParameterizedTest
@CsvSource({
    "true, invalid-email, 400",
    "true, alice@example.com, 201",
    "true, , 400",      // JSON null
    "true, '', 400",    // пустая строка
    "false, , 400"      // ключ отсутствует
})
void validateUserCreation(boolean includeEmail, String email, int expectedStatus) {
    Map<String, Object> payload = new HashMap<>();
    payload.put("name", "Test");
    if (includeEmail) {
        payload.put("email", email);
    }

    given()
        .contentType(ContentType.JSON)
        .body(payload)
    .when()
        .post("/users")
    .then()
        .statusCode(expectedStatus);
}
```

Это пример контракта API: создание с валидным email даёт 201, с невалидным, отсутствующим, `null` или пустым email получается 400. Случаи имеют одинаковый статус при разных телах запроса. Реальный сервис может иметь другие правила. Импорты для параметризации - `org.junit.jupiter.params.ParameterizedTest` и `org.junit.jupiter.params.provider.CsvSource`, коллекции - `java.util.Map` и `java.util.HashMap`.

В JUnit 5.10.3 незаполненная CSV-ячейка даёт `null`, а `''` — пустую строку. `Map.of` не допускает `null` и оборвал бы третий случай до HTTP-вызова. Для JSON `null` здесь используется допускающая его `HashMap`; настройка mapper должна сохранять null-значения (например, стандартный `ObjectMapper` Jackson 2). Отсутствующее поле — отдельный вход: ключ `email` вообще не добавляют. Для точного JSON можно передать готовую строку, исключив влияние настроек сериализации. [Семантика `CsvSource`](https://docs.junit.org/5.10.3/api/org.junit.jupiter.params/org/junit/jupiter/params/provider/CsvSource.html).

<a id="q14"></a>

## Q14. Какие проблемы могут возникнуть при использовании REST Assured?

```text
Два параллельных теста REST Assured 6.3.0 используют разные локальные фикстуры.
A записывает адрес первой фикстуры в RestAssured.baseURI и подаёт сигнал B.
B дожидается сигнала, записывает адрес второй фикстуры в то же поле и сигнализирует A.
A дожидается ответа и только затем вызывает given(). Для каждого сигнала свой CountDownLatch.
Глобальных настроек запроса, кроме baseURI, нет.
Что произойдёт с адресом запроса A и как устранить зависимость от порядка?
```

В сценарии выше `given()` теста A создаёт спецификацию с адресом B. Два сигнала через `CountDownLatch` задают порядок обеих записей и чтения. Передавайте адрес в `given().baseUri(fixtureUri)` для каждого теста и уберите параллельные записи глобального поля.

**Другие подводные камни:**

1. **Groovy внутри строк-путей.** Java-компилятор не проверяет корректность GPath внутри строкового литерала. Подсветка и inspections IDE зависят от её поддержки и настроек; путь нужно проверять исполняемым тестом.

```java
.body("users.find { it.id == 2 }.name", equalTo("Bob"))  // это Groovy, не Java
```

2. **Медленные тесты из-за реального HTTP.** Каждый запрос идёт по сети через весь стек. Для проверки логики одного контроллера дешевле MockMvc (см. Q10).

3. **Flaky-тесты из-за порядка в массивах.** Если контракт не фиксирует порядок, проверка по индексу может сломаться при перестановке элементов. Для поиска сущности используйте уникальное поле; если проверяется сама сортировка, индексы уместны:

```java
// ПЛОХО — порядок может измениться
.body("users[0].name", equalTo("Alice"))

// ХОРОШО — явный фильтр
.body("users.find { it.id == 1 }.name", equalTo("Alice"))
```

4. **Зависимость от внешнего сервиса.** Тест, ходящий в живой сторонний API, нестабилен и непредсказуем — изолируйтесь через WireMock или MockServer.

5. **Раздувание логов.** `LogDetail.ALL` включает полное тело у соответствующего request/response logger. Обычный `RequestLoggingFilter` печатает запрос при каждом проходе; сам по себе он не задаёт условие. Для вывода при провале валидации используйте `.log().ifValidationFails()` на нужной стороне; собственный фильтр требует явной политики. Ограничьте содержимое журнала и маскируйте заголовки с учётными данными. `RequestLoggingFilter` описывает состояние спецификации к моменту работы фильтра. Фактически переданные HTTP-клиентом заголовки могут отличаться. [Логирование REST Assured](https://rest-assured.io/docs/usage/logging/).

6. **Отсутствие thread-safety.** Параллельная запись глобальных статических настроек `RestAssured` создаёт гонки: тесты могут перебивать конфигурацию друг друга. Создавайте отдельную спецификацию для теста или запроса. Локальное имя переменной не делает общий изменяемый `RequestSpecification` безопасным для конкурентной модификации.

<a id="q15"></a>

## Q15. Чем REST Assured отличается от WebTestClient и TestRestTemplate?

```text
REST Assured 6.3.0, Spring Framework 6.2, Spring Boot 3.5.
Нужно проверить три пути: реальный HTTP к сервису вне Spring, вызов MVC
без открытого порта и реальный HTTP к запущенному Spring Boot-приложению.
Сравните базовый REST Assured, его MVC-модуль, WebTestClient и TestRestTemplate
по типу привязки и участию сервера.
```

Все три инструмента могут проверять HTTP API. REST Assured даёт цепочку `given/when/then` и не требует Spring. `WebTestClient` поддерживает Spring MVC и WebFlux как с работающим сервером, так и в mock-режиме. `TestRestTemplate` — синхронный клиент Spring Boot Test для запросов к запущенному серверу.

| Критерий | REST Assured | WebTestClient | TestRestTemplate |
|----------|--------------|---------------|------------------|
| Стиль | BDD (given-when-then) | Fluent API поверх WebClient | Синхронный |
| Платформа | Java, Spring не обязателен | Spring MVC или WebFlux | Spring Boot Test |
| Без сервера | отдельный модуль `spring-mock-mvc` для MVC | mock-привязка к MVC или WebFlux | нет |
| С сервером | обычный HTTP-клиент | `bindToServer()` | обычный HTTP-клиент |
| Типичный выбор | DSL и проверки ответа | единый клиент для mock и live проверок Spring | синхронные проверки запущенного Boot-приложения |

**Когда что выбирать:**

- **REST Assured** — нужен BDD-стиль и универсальность: проект не на Spring или хочется единый инструмент для разных сервисов.
- **WebTestClient** — нужен клиент Spring с одинаковым стилем проверок для mock-режима и живого сервера. Для WebFlux есть `bindToController()` и `bindToApplicationContext()`; для MVC используют `MockMvcWebTestClient`. `bindToServer()` подключается к работающему серверу по HTTP.
- **TestRestTemplate** — нужны синхронные запросы к запущенному Spring Boot-приложению без DSL REST Assured.

В Boot 3.5 `TestRestTemplate` находится в пакете `org.springframework.boot.test.web.client` и доступен для внедрения в тест с запущенным сервером. В Boot 4.0 пакет меняется на `org.springframework.boot.resttestclient`. Для автоконфигурации используйте `@AutoConfigureTestRestTemplate` и тестовый модуль `spring-boot-resttestclient` с `spring-boot-restclient`. [Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html), [Spring Boot 4.0](https://docs.spring.io/spring-boot/4.0/reference/testing/spring-boot-applications.html), [WebTestClient и способы привязки](https://docs.spring.io/spring-framework/reference/testing/webtestclient.html).

## See also

- [Spring Testing](../frameworks/spring/spring-testing-interview.md) — MockMvc, WebTestClient, Spring Test context
- [JUnit 5](junit-interview.md) — JUnit как test runner для REST Assured
- [Contract Testing](contract-testing-interview.md) — Pact, Spring Cloud Contract
- [Testcontainers](testcontainers-interview.md) — реальные БД/брокеры в интеграционных тестах
- [Integration Testing](integration-testing-interview.md) — стратегии интеграционного тестирования
- [HTTP & REST](../api/http-rest-interview.md) — REST principles для тестирования
- [OpenAPI](../api/openapi-swagger-interview.md) — спецификации как источник тестов
- [Mockito](mockito-interview.md) — mocking зависимостей тестируемого контроллера
- [Test Automation](test-automation-interview.md) — CI/CD integration
- [Unit Testing](unit-testing-interview.md) — различия с юнит-тестированием
- [Selenium WebDriver](selenium-interview.md) — локаторы (By), ожидания (implicit/explicit/fluent), Page Object Model,…
- [Cucumber и BDD](cucumber-bdd-interview.md) — REST Assured как проверка API внутри step definitions BDD-сценариев; общий словарь given/when/then
