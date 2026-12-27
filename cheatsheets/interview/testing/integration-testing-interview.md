---
title: "Вопросы на собеседовании: Интеграционное тестирование"
description: "Интеграционное тестирование в Spring Boot: @SpringBootTest, Testcontainers, MockMvc, WebTestClient, WireMock, contract testing, test slices и best practices."
tags:
  - interview
  - testing
  - integration-testing-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Integration Testing"
  - "Integration Testing interview"
  - "Интеграционное тестирование"
prerequisites: []
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: Интеграционное тестирование

Интеграционное тестирование проверяет взаимодействие компонентов приложения с реальной инфраструктурой (`DB`, очереди, внешние `API`). Этот файл покрывает `Spring Boot Testing`, `Testcontainers`, `MockMvc`, `WebTestClient`, `WireMock`, контрактное тестирование и организацию тестов в `CI/CD`.

**Интеграционное тестирование** занимает среднюю часть тестовой пирамиды: проверяет реальные связки между модулями и инфраструктурой, но при этом не требует полного развёртывания всей системы.

Примеры рассчитаны на Java 21 и Spring Boot 3.5 / Spring Framework 6.2, если у вопроса не указана другая версия. Фрагменты предметной области предполагают показанные в условиях сущности, контроллеры, настройки и фикстуры.

## Полезные ссылки

### Официальная документация

- [Spring Boot Testing](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.testing) – официальная документация по тестированию
- [Testcontainers](https://www.testcontainers.org/) – документация Testcontainers
- [WireMock](https://wiremock.org/docs/) – мокирование HTTP-сервисов
- [Testing Pyramid](https://martinfowler.com/articles/practical-test-pyramid.html) – практическая тестовая пирамида
- [Contract Testing – Pact](https://docs.pact.io/) – контрактное тестирование
- [Baeldung: Integration Testing in Spring](https://www.baeldung.com/integration-testing-in-spring) – подробный гайд
- [Baeldung: Spring Boot Testcontainers](https://www.baeldung.com/spring-boot-testcontainers-integration-test) – Testcontainers + Spring Boot
- [Baeldung: Built-in Testcontainers Support](https://www.baeldung.com/spring-boot-built-in-testcontainers) – Spring Boot 3.1+ поддержка

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы интеграционного тестирования**
- [Q1. (!) Что такое интеграционное тестирование и чем оно отличается от `unit`-тестирования?](#q1--что-такое-интеграционное-тестирование-и-чем-оно-отличается-от-unit-тестирования)
- [Q2. Какие типы интеграционного тестирования существуют?](#q2-какие-типы-интеграционного-тестирования-существуют)
- [Q3. (!) Как работает `@SpringBootTest` и когда его использовать?](#q3--как-работает-springboottest-и-когда-его-использовать)
- [Q4. (!) Что такое `Test Slices` и какие бывают?](#q4--что-такое-test-slices-и-какие-бывают)

**`MockMvc` и `WebTestClient`**
- [Q5. (!) Как тестировать REST-контроллеры через `MockMvc`?](#q5--как-тестировать-rest-контроллеры-через-mockmvc)
- [Q6. В чём разница между `MockMvc` с `@WebMvcTest` и `@SpringBootTest`?](#q6-в-чём-разница-между-mockmvc-с-webmvctest-и-springboottest)
- [Q7. Как использовать `WebTestClient` для реактивных и блокирующих приложений?](#q7-как-использовать-webtestclient-для-реактивных-и-блокирующих-приложений)
- [Q8. Как тестировать REST API через `TestRestTemplate`?](#q8-как-тестировать-rest-api-через-testresttemplate)

**`Testcontainers`**
- [Q9. (!) Что такое `Testcontainers` и зачем он нужен?](#q9--что-такое-testcontainers-и-зачем-он-нужен)
- [Q10. Как подключить `Testcontainers` через `@DynamicPropertySource`?](#q10-как-подключить-testcontainers-через-dynamicpropertysource)
- [Q11. (!) Что такое `@ServiceConnection` в Spring Boot 3.1+?](#q11--что-такое-serviceconnection-в-spring-boot-31)
- [Q12. Как переиспользовать контейнеры между тестовыми классами?](#q12-как-переиспользовать-контейнеры-между-тестовыми-классами)
- [Q13. Как тестировать с несколькими контейнерами одновременно?](#q13-как-тестировать-с-несколькими-контейнерами-одновременно)

**Тестирование с базами данных**
- [Q14. (!) Как тестировать с реальной базой данных?](#q14--как-тестировать-с-реальной-базой-данных)
- [Q15. Как тестировать транзакции в интеграционных тестах?](#q15-как-тестировать-транзакции-в-интеграционных-тестах)
- [Q16. Как управлять тестовыми данными через `@Sql` и `Flyway`?](#q16-как-управлять-тестовыми-данными-через-sql-и-flyway)
- [Q17. В чём опасность `@Transactional` на интеграционных тестах?](#q17-в-чём-опасность-transactional-на-интеграционных-тестах)

**Мокирование внешних сервисов**
- [Q18. (!) Как использовать `WireMock` для мокирования HTTP-сервисов?](#q18--как-использовать-wiremock-для-мокирования-http-сервисов)
- [Q19. В чём разница между `@MockBean` и `@SpyBean`?](#q19-в-чём-разница-между-mockbean-и-spybean)
- [Q20. Как тестировать с `WireMock`: сценарии ошибок и задержки?](#q20-как-тестировать-с-wiremock-сценарии-ошибок-и-задержки)

**Contract Testing и микросервисы**
- [Q21. (!) Что такое контрактное тестирование?](#q21--что-такое-контрактное-тестирование)
- [Q22. Как работает Consumer-Driven Contract Testing с `Pact`?](#q22-как-работает-consumer-driven-contract-testing-с-pact)
- [Q23. Как использовать `Spring Cloud Contract`?](#q23-как-использовать-spring-cloud-contract)
- [Q24. Как тестировать микросервисы в изоляции?](#q24-как-тестировать-микросервисы-в-изоляции)

**Kafka, асинхронность и messaging**
- [Q25. (!) Как тестировать `Kafka` с `Testcontainers`?](#q25--как-тестировать-kafka-с-testcontainers)
- [Q26. Как тестировать асинхронные операции?](#q26-как-тестировать-асинхронные-операции)
- [Q27. Как тестировать `message-driven` архитектуру?](#q27-как-тестировать-message-driven-архитектуру)

**Организация и CI/CD**
- [Q28. Как организовать интеграционные тесты в `CI/CD`?](#q28-как-организовать-интеграционные-тесты-в-cicd)
- [Q29. Как ускорить интеграционные тесты?](#q29-как-ускорить-интеграционные-тесты)
- [Q30. Как организовать параллельное выполнение тестов?](#q30-как-организовать-параллельное-выполнение-тестов)

**Стабильность и Best Practices**
- [Q31. (!) Как бороться с flaky-тестами?](#q31--как-бороться-с-flaky-тестами)
- [Q32. Что такое Test Fixtures и как их организовать?](#q32-что-такое-test-fixtures-и-как-их-организовать)
- [Q33. Как тестировать кеширование?](#q33-как-тестировать-кеширование)
- [Q34. Что такое `Smoke Testing` после деплоя?](#q34-что-такое-smoke-testing-после-деплоя)
- [Q35. (!) Какие best practices для интеграционного тестирования?](#q35--какие-best-practices-для-интеграционного-тестирования)

**Продвинутые техники**
- [Q36. (!) Как использовать `@DataJpaTest` для тестирования репозиториев?](#q36--как-использовать-datajpatest-для-тестирования-репозиториев)
- [Q37. Как тестировать JSON-сериализацию с `@JsonTest`?](#q37-как-тестировать-json-сериализацию-с-jsontest)
- [Q38. (!) Как использовать `RestAssured` для интеграционных API-тестов?](#q38--как-использовать-restassured-для-интеграционных-api-тестов)
- [Q39. Как тестировать `Spring Security` в интеграционных тестах?](#q39-как-тестировать-spring-security-в-интеграционных-тестах)
- [Q40. Как использовать `@RestClientTest` для тестирования HTTP-клиентов?](#q40-как-использовать-restclienttest-для-тестирования-http-клиентов)

---

## Q1. (!) Что такое интеграционное тестирование и чем оно отличается от `unit`-тестирования?

```text
OrderService рассчитывает скидку 15% от исходной цены 100 для PREMIUM. При сохранении заказа production использует PostgreSQL 16. Нужно отдельно проверить итоговую сумму и то, что запись проходит ограничения и читается после сохранения. Как разделить проверки?
```

**Интеграционное тестирование** проверяет совместную работу нескольких компонентов через выбранные границы. Unit-тест проверяет небольшую единицу поведения. Ему могут хватить обычные объекты и данные, а при необходимости он заменяет отдельную зависимость двойником.

В интеграционном тесте оставляют реальными компоненты, на стыке которых ищут дефект. Например, проверка SQL включает репозиторий и БД, а внешнюю отправку писем можно заменить. Такой тест способен поймать ошибки схемы, конфигурации, SQL и сериализации, которые проверка одного объекта пропустит.

### Отличия от `unit testing`

| Аспект | `Unit Testing` | `Integration Testing` |
|--------|---------------|----------------------|
| Scope | Небольшая единица поведения | Группа компонентов + инфраструктура |
| Зависимости | Обычные объекты или тестовые двойники | Реальные компоненты на проверяемом стыке |
| Скорость | Миллисекунды | Секунды-минуты |
| Изоляция | Полная | Частичная |
| Настройка | Минимальная | `Docker`, конфигурация, данные |
| Стабильность | Высокая | Может быть flaky |
| Цель | Логика, алгоритмы | Интеграция, контракты, SQL |

```mermaid
graph LR
    A["Цена 100 и скидка 15%"] --> B["Расчёт цены"]
    B --> C["Запись заказа"] --> D["PostgreSQL 16"]
```

```mermaid
graph TB
    subgraph "Тестовая пирамида"
        E2E["E2E Tests<br/>мало, медленные"]
        INT["Integration Tests<br/>средне, секунды"]
        UNIT["Unit Tests<br/>много, быстрые"]
    end

    E2E --- INT --- UNIT

    subgraph "Integration Testing покрывает"
        DB["База данных"]
        MQ["Очереди сообщений"]
        HTTP["HTTP-сервисы"]
        CACHE["Кеш"]
    end

    INT --> DB
    INT --> MQ
    INT --> HTTP
    INT --> CACHE
```

### Пример: `unit` vs `integration`

```java
// Unit-тест – тестируем только бизнес-логику
@Test
void shouldCalculateDiscount() {
    DiscountService service = new DiscountService();

    BigDecimal discount = service.calculateDiscount(
        BigDecimal.valueOf(100), UserType.PREMIUM);

    assertEquals(0, new BigDecimal("85.00").compareTo(BigDecimal.valueOf(100).subtract(discount)));
}

// Integration-тест – тестируем взаимодействие с БД
@SpringBootTest
@Testcontainers
class OrderIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void shouldSaveOrderWithDiscount() {
        // Фикстуры: PREMIUM-клиент и товар ценой 100.
        Order order = orderService.createOrder(userId, productId, 1);
        Order saved = orderRepository.findById(order.getId()).orElseThrow();

        assertNotNull(order.getId());
        assertEquals(0, new BigDecimal("85").compareTo(saved.getTotalPrice()));
        assertEquals(OrderStatus.CONFIRMED, saved.getStatus());
    }
}
```

**Когда нужен именно интеграционный тест.** Если проверяемое поведение зависит от чего-то внешнего по отношению к классу, мок этого «внешнего» сделает тест бессмысленным:

- взаимодействие с БД – SQL-запросы, маппинг сущностей, ограничения схемы;
- HTTP-клиент к внешнему сервису – корректность запроса и разбора ответа;
- конфигурация `Spring` – собирается ли контекст, верно ли связаны бины;
- транзакционная логика – коммит при успехе, rollback при ошибке.

Бизнес-логику без внешних зависимостей (расчёт скидки, валидация) тестировать интеграционно не нужно – это работа unit-тестов, они в разы быстрее.

## Q2. Какие типы интеграционного тестирования существуют?

```text
Контроллер принимает заказ, сервис рассчитывает сумму, репозиторий пишет в PostgreSQL. БД и репозиторий готовы, сервис и контроллер будут готовы позже. Нужно начать с того, что уже работает, и подключать верхние слои по мере готовности. Как организовать этапы и что будет играть роль вызывающего кода?
```

Классические подходы отличаются **порядком**, в котором компоненты собираются вместе. Выбор порядка влияет на то, насколько легко локализовать ошибку и сколько заглушек (`stub`) придётся написать.

### 1. Big Bang

Все компоненты интегрируются разом. Реализовать просто (ничего не надо мокировать), но при падении непонятно, какой из узлов сломался – ошибку трудно локализовать.

### 2. Top-Down

Идём сверху вниз: от верхних слоёв (`API`/`UI`) к нижним, заменяя ещё не готовые нижние уровни на `stub`. Плюс – рано проверяем пользовательские сценарии; минус – нужно писать заглушки.

### 3. Bottom-Up

Идём снизу вверх: от `Repository` и `Service` к контроллерам. Нижние слои проверяют первыми. Пока верхний слой отсутствует, тестовый код вызывает нижний как драйвер. Сквозной сценарий станет доступен после подключения верхнего слоя.

### 4. Sandwich / Hybrid

Комбинация top-down и bottom-up: верх и низ тестируют параллельно, встречаясь в середине. Быстрее по времени, но дороже в организации.

### 5. Component Integration (рекомендуемый для Spring)

Группу связанных компонентов тестируют как единый блок. Именно так строят тесты в `Spring Boot`: `@SpringBootTest` поднимает весь контекст, а test slices (`@WebMvcTest`, `@DataJpaTest`) – только нужный срез.

```mermaid
graph TD
    A["Контроллер (позже)"] --> B["Сервис (позже)"]
    B --> C["Репозиторий (готов)"] --> D["PostgreSQL (готов)"]
```

```mermaid
graph LR
    subgraph "Component Integration Test"
        C[Controller] --> S[Service]
        S --> R[Repository]
        R --> DB[(PostgreSQL<br/>Testcontainers)]
    end

    subgraph "Mocked"
        EXT[Внешний API<br/>WireMock]
    end

    S --> EXT
```

На собеседовании обычно спрашивают не о классификации, а о практическом подходе: какие слои тестируете вместе, какие мокируете, и почему.

## Q3. (!) Как работает `@SpringBootTest` и когда его использовать?

```text
Spring Boot 3.5, Spring MVC, встроенный Tomcat. Порт вручную через server.port не задают. В обоих тестах нужна полная конфигурация приложения с контроллером, сервисом и репозиторием. Первый выполняет запрос по TCP, свободный порт должна выбрать ОС при запуске. Во втором нужно проверить MVC без запуска слушающего сервера. Как настроить каждый тест?
```

`@SpringBootTest` загружает конфигурацию приложения через `SpringApplication`. Реальный состав бинов зависит от профилей, источника конфигурации, автоконфигурации и тестовых подмен. В Boot 3.5 режим `MOCK` по умолчанию не открывает HTTP-порт. Для MVC можно добавить `@AutoConfigureMockMvc`, чтобы отправлять запросы в памяти.

Цена за достоверность – скорость: контекст со всеми бинами стартует секунды, поэтому `@SpringBootTest` берут только когда реально нужна полная сборка. Для проверки одного слоя есть более лёгкие test slices (см. ниже).

### Режимы `webEnvironment`

Параметр `webEnvironment` определяет, запускается ли HTTP-сервер. Клиент выбирают отдельно. Даже при работающем сервере можно подключить MockMvc, но его запросы не проходят через сокет.

| Режим | Что делает | Когда использовать |
|-------|-----------|-------------------|
| `MOCK` (default) | Mock web-окружение при наличии web-стека, без HTTP-сервера | MVC с `@AutoConfigureMockMvc` или WebFlux с привязкой к контексту |
| `RANDOM_PORT` | Запуск реального HTTP-сервера | Тесты через `TestRestTemplate`/`WebTestClient` |
| `DEFINED_PORT` | Реальный сервер с настроенным портом или 8080 по умолчанию | Проверка окружения с заранее выбранным портом |
| `NONE` | Без web-окружения | Тесты сервисного слоя |

```java
// Полный контекст с реальным сервером
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class FullIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldCreateUser() {
        var request = new UserRequest("john@example.com", "secret");

        ResponseEntity<UserResponse> response = restTemplate
            .postForEntity("/api/users", request, UserResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().getId());
    }
}
```

### Когда НЕ использовать `@SpringBootTest`

Правило простое: не поднимайте весь контекст ради одного слоя.

- тестируете **только** контроллер – `@WebMvcTest`;
- тестируете **только** репозиторий – `@DataJpaTest`;
- тестируете бизнес-логику без Spring – обычный `unit`-тест без аннотаций.

Каждый лишний `@SpringBootTest` замедляет сборку, поэтому держите его для сквозных сценариев. Подробнее о test slices – в [вопросах по unit-тестированию](unit-testing-interview.md).

HTTP-клиент и сервер при `RANDOM_PORT` работают в разных потоках. Откат транзакции теста не откатывает работу сервера. См. Q17. [Spring Boot 3.5, режимы запуска](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html#testing.spring-boot-applications.with-running-server).

## Q4. (!) Что такое `Test Slices` и какие бывают?

```text
Spring Boot 3.5. Три независимые проверки: POST с невалидным JSON и реальным MVC advice, JPQL-выборка репозитория, формат поля даты в DTO. Для каждой нужен минимальный Spring-контекст. Какие части приложения должны участвовать?
```

**Test Slices** – аннотации Spring Boot, которые поднимают **только нужный срез** контекста, а не всё приложение. Например, `@WebMvcTest` загружает контроллеры и web-инфраструктуру, но не поднимает обычные сервисы и репозитории. Меньший контекст обычно ускоряет тест, но конкретное время зависит от конфигурации и окружения.

### Основные test slices

| Аннотация | Что поднимает | Для чего |
|-----------|--------------|---------|
| `@WebMvcTest` | Контроллеры, `MockMvc`, фильтры | REST-контроллеры |
| `@DataJpaTest` | `JPA`, `EntityManager`, `Repositories` | Репозитории, SQL |
| `@DataJdbcTest` | `JDBC`, `JdbcTemplate` | JDBC-репозитории |
| `@JdbcTest` | `DataSource`, `JdbcTemplate` | Чистый JDBC |
| `@DataMongoTest` | MongoDB repositories | MongoDB |
| `@DataRedisTest` | Redis repositories | Redis |
| `@JsonTest` | `ObjectMapper`, `JacksonTester` | JSON сериализация |
| `@RestClientTest` | `RestTemplateBuilder` / `RestClient.Builder`, `MockRestServiceServer` | REST-клиенты |
| `@WebFluxTest` | `WebFlux` контроллеры, `WebTestClient` | Reactive endpoints |

```java
// Spring Boot 3.5/4.1: Testcontainers DataSource распознаётся как тестовый
@DataJpaTest
@Testcontainers
class UserRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldFindByEmail() {
        entityManager.persistAndFlush(
            new User("john@example.com", "password"));

        Optional<User> found = userRepository.findByEmail("john@example.com");

        assertTrue(found.isPresent());
        assertEquals("john@example.com", found.get().getEmail());
    }
}
```

**Замена DataSource.** Начиная с Boot 3.4 значение по умолчанию `NON_TEST` сохраняет автонастроенный DataSource, распознанный как тестовый. Это относится к `@ServiceConnection` с метаданными образа, `spring.datasource.url` из `@DynamicPropertySource` и URL `jdbc:tc:`. При обычном автонастроенном URL и доступной embedded-БД возможна замена. Если нужно явно запретить замену, задайте `NONE`. [Spring Boot 3.5, Replace](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/autoconfigure/jdbc/AutoConfigureTestDatabase.Replace.html).

## Q5. (!) Как тестировать REST-контроллеры через `MockMvc`?

```text
Spring Boot 3.5, MVC. GET /api/users/1 должен вернуть имя John из UserService. GET /api/users/99 получает UserNotFoundException и обрабатывается ControllerAdvice. POST с {"name":"","email":"not-an-email"} должен проверить Bean Validation. Security для этого API в примере не настроена. Как проверить маршруты и ответы без TCP и настоящего UserService?
```

`MockMvc` передаёт запрос `DispatcherServlet` без HTTP-сервера и TCP. Проверяется MVC-обработка, включая зарегистрированные фильтры, конвертеры, Bean Validation и advice. В примере приложение не подключает Spring Security, POST принимает `@Valid` DTO, а advice формирует JSON с полями `message` и `errors` для показанных ошибок.

```java
@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void shouldReturnUser() throws Exception {
        when(userService.findById(1L))
            .thenReturn(new UserDto(1L, "John", "john@example.com"));

        mockMvc.perform(get("/api/users/1")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("John"))
            .andExpect(jsonPath("$.email").value("john@example.com"));
    }

    @Test
    void shouldReturn404WhenUserNotFound() throws Exception {
        when(userService.findById(99L))
            .thenThrow(new UserNotFoundException(99L));

        mockMvc.perform(get("/api/users/99"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").value("User not found: 99"));
    }

    @Test
    void shouldValidateInput() throws Exception {
        String invalidJson = """
            {"name": "", "email": "not-an-email"}
            """;

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors").isArray());
    }
}
```

`@WebMvcTest` ограничивает сканирование MVC-компонентами. Обычный `@Service` в срез не попадёт. Зависимость контроллера можно заменить через `@MockitoBean` или явно импортировать нужную реализацию. Если в тесте участвует Spring Security, подготовьте аутентификацию и CSRF по фактическим правилам цепочки фильтров. [Spring Boot 3.5, MVC tests](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html#testing.spring-boot-applications.spring-mvc-tests).

## Q6. В чём разница между `MockMvc` с `@WebMvcTest` и `@SpringBootTest`?

```text
Spring Boot 3.5. Тест A загружает только UserController и управляемую замену UserService. Тест B загружает приложение с настоящим UserService и PostgreSQL 16. Оба вызывают один маршрут POST /api/users через MockMvc. Что проверяет каждый тест и участвует ли TCP?
```

| Аспект | `@WebMvcTest` + `MockMvc` | `@SpringBootTest` + `MockMvc` |
|--------|--------------------------|-------------------------------|
| Контекст | Только web-слой | Полный `ApplicationContext` |
| Сервисы | В примере `@MockitoBean` | В примере реальные бины |
| БД | Не нужна в этом сценарии | PostgreSQL через Testcontainers в примере |
| Цель | MVC-обработка | MVC, сервис и БД в одном процессе |
| Сетевой HTTP | Нет | Нет |

```java
// Полная конфигурация приложения, запросы в памяти
@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class UserApiIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateAndRetrieveUser() throws Exception {
        // Create
        String json = """
            {"name": "John", "email": "john@example.com"}
            """;

        String location = mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andReturn().getResponse().getHeader("Location");

        // Retrieve – реальный сервис + реальная БД
        mockMvc.perform(get(location))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("John"));
    }
}
```

В обоих случаях `MockMvc` выполняет запрос в памяти. В первом тесте сервисная замена позволяет проверить HTTP-контракт контроллера. Во втором `@AutoConfigureMockMvc` пропускает запрос через реальную цепочку компонентов из тестового контекста. База определяется конфигурацией, а в этом тесте подключена PostgreSQL. Чтобы отдельно проверить TCP и настройки реального сервера, нужен `RANDOM_PORT` с сетевым клиентом.

## Q7. Как использовать `WebTestClient` для реактивных и блокирующих приложений?

```text
Spring Boot 3.5 / Spring Framework 6.2, WebTestClient и транспорт WebClient доступны. Для одного MVC-теста нет слушающего порта, для другого реактивный сервер уже слушает случайный порт. Оба возвращают GET /api/users с JSON. Как привязать клиент в каждом случае?
```

`WebTestClient` предоставляет один API проверок для mock-окружения и настоящего HTTP. Для Boot 3.5 со Spring Framework 6.2 к WebFlux без сокета его привязывают через `WebTestClient.bindToApplicationContext(context)`, к MVC через `MockMvcWebTestClient.bindToApplicationContext(context)`. Для реального сервера можно явно использовать `WebTestClient.bindToServer().baseUrl("http://localhost:" + port).build()`. Во всех случаях на classpath нужны компоненты клиента WebFlux.

```java
// Boot 3.5 с WebFlux на classpath, реальный сервер RANDOM_PORT
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class UserApiWebTestClientTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void shouldCreateUser() {
        webTestClient.post().uri("/api/users")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(new UserRequest("John", "john@example.com"))
            .exchange()
            .expectStatus().isCreated()
            .expectBody()
            .jsonPath("$.id").isNotEmpty()
            .jsonPath("$.name").isEqualTo("John");
    }

    @Test
    void shouldReturnUserList() {
        // В отдельном тесте подготовлены три пользователя, включая John.
        webTestClient.get().uri("/api/users")
            .exchange()
            .expectStatus().isOk()
            .expectBodyList(UserResponse.class)
            .hasSize(3)
            .value(users -> {
                assertTrue(users.stream()
                    .anyMatch(u -> u.getEmail().equals("john@example.com")));
            });
    }
}
```

Для streaming-ответа `returnResult` возвращает поток для отдельной проверки элементов через `StepVerifier`. Для конечного JSON достаточно `expectBody`. [Spring Framework 6.2, WebTestClient](https://docs.spring.io/spring-framework/reference/6.2/testing/webtestclient.html). Подробнее о реактивном тестировании см. в [вопросах по Spring WebFlux](../frameworks/spring/spring-webflux-interview.md).

## Q8. Как тестировать REST API через `TestRestTemplate`?

```text
Spring Boot 3.5, RANDOM_PORT, внедрённый TestRestTemplate со стандартными настройками. Сервер отвечает HTTP 404 на GET /api/users/999, а другая попытка не может установить соединение. Как клиент сообщит о каждом исходе?
```

`TestRestTemplate` выполняет реальные HTTP-запросы. В Boot 3.5 с `RANDOM_PORT` или `DEFINED_PORT` внедрённый клиент знает базовый URL сервера и принимает относительный путь. Basic Auth из примера предполагает соответствующий механизм на сервере.

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserApiTemplateTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldCreateUser() {
        UserRequest request = new UserRequest("john@example.com", "secret");

        ResponseEntity<UserResponse> response = restTemplate
            .postForEntity("/api/users", request, UserResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().getId());
    }

    @Test
    void shouldHandleAuthentication() {
        // TestRestTemplate с Basic Auth
        ResponseEntity<UserResponse> response = restTemplate
            .withBasicAuth("admin", "password")
            .getForEntity("/api/admin/users/1", UserResponse.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void shouldHandleErrors() {
        ResponseEntity<ErrorResponse> response = restTemplate
            .getForEntity("/api/users/999", ErrorResponse.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
```

При стандартной настройке `TestRestTemplate` возвращает `ResponseEntity` и для 4xx/5xx. Сбой соединения или ошибка десериализации по-прежнему могут дать исключение. В Boot 3.5 с запущенным сервером можно внедрить готовый клиент; в Boot 4.1 для аналогичного сценария требуется `@AutoConfigureTestRestTemplate` и соответствующие тестовые зависимости. [Spring Boot 4.1, TestRestTemplate](https://docs.spring.io/spring-boot/4.1/reference/testing/test-utilities.html#testing.utilities.test-rest-template).

## Q9. (!) Что такое `Testcontainers` и зачем он нужен?

```text
В production PostgreSQL 16, а репозиторий использует колонку jsonb и оператор @>. У CI есть совместимый Docker API. Нужно увидеть поведение запроса и миграции на тестовых данных. Какое окружение понадобится и чем его результат будет ограничен?
```

`Testcontainers` запускает нужные сервисы через Docker-совместимый runtime. Тест может использовать тот же движок, что в production, например PostgreSQL 16 с `jsonb`. Сходство зависит от версии образа, расширений, схемы и настроек. Жизненный цикл задаёт выбранный режим: например, JUnit-расширение останавливает свой статический контейнер после класса, Spring Boot управляет контейнерами-бинами вместе с контекстом.

```mermaid
graph LR
    A["CI: Docker API доступен"] --> B["Тест репозитория"]
    B --> C["Фильтр attributes @> JSONB"]
    D["Production: PostgreSQL 16"] --- C
```

```mermaid
graph TB
    subgraph "JUnit Test"
        TEST[Тестовый класс]
    end

    subgraph "Testcontainers управляет"
        TC[Testcontainers Library]
        TC --> PG[(PostgreSQL)]
        TC --> RD[(Redis)]
        TC --> KF[(Kafka)]
    end

    subgraph "Docker"
        PG
        RD
        KF
    end

    TEST --> TC
    TEST -- "@DynamicPropertySource" --> PG
    TEST -- "@DynamicPropertySource" --> RD

    style TC fill:#4a9,stroke:#333
```

### Преимущества перед `H2` / embedded

| Аспект | `H2` (embedded) | `Testcontainers` |
|--------|-----------------|-------------------|
| SQL-совместимость | Диалект и поведение H2 | Поведение выбранной версии и конфигурации PostgreSQL |
| Специфичные фичи | Свои типы и режимы совместимости | Можно проверить PostgreSQL-оператор `@>` для `jsonb` |
| Настройка | Зависимость в `pom.xml` | Нужен `Docker` |
| Скорость | Старт встроенного движка | Зависит от образа, загрузки и готовности сервиса |
| Надёжность результата | Может пропустить баг | Ловит реальные проблемы |

```java
@SpringBootTest
@Testcontainers
class ProductRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldUsePostgresJsonb() {
        // Тестируем PostgreSQL-специфичный JSONB
        Product product = new Product("Laptop", Map.of(
            "cpu", "Intel i7",
            "ram", "16GB"
        ));
        productRepository.save(product);

        List<Product> found = productRepository
            .findByAttributesJson("{\"cpu\":\"Intel i7\"}");
        assertEquals(1, found.size());
    }
}
```

В примере `findByAttributesJson` использует нативный предикат `attributes @> CAST(:filter AS jsonb)`. На пустой таблице после вставки результат содержит один `Laptop`. [PostgreSQL 16, операторы JSON](https://www.postgresql.org/docs/16/functions-json.html).

## Q10. Как подключить `Testcontainers` через `@DynamicPropertySource`?

```text
Spring Boot 3.5 / Spring Framework 6.2. Тестовая JVM работает на хосте вне сети контейнеров. Статические контейнеры PostgreSQL и Redis запускает JUnit-расширение до обращения к параметрам подключения. Внутренний порт Redis 6379 назначен на случайный порт хоста. Как передать JDBC URL, учётные данные и внешний адрес Redis в Environment?
```

Хост и проброшенный порт определяются инфраструктурой запуска. Метод `@DynamicPropertySource` регистрирует `Supplier` для каждого Spring-свойства. Значение вычисляется при разрешении свойства. К этому моменту контейнер должен уже работать. Для Redis с одним открытым портом `getFirstMappedPort()` указывает на него, а общий вариант для конкретного порта использует `getMappedPort(6379)`.

```java
@SpringBootTest
@Testcontainers
class MultiContainerTest {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Container
    static GenericContainer<?> redis =
        new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        // PostgreSQL
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);

        // Redis
        registry.add("spring.data.redis.host", redis::getHost);
        registry.add("spring.data.redis.port", redis::getFirstMappedPort);
    }

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Test
    void shouldWorkWithBothServices() {
        // PostgreSQL
        User user = userRepository.save(new User("john@example.com"));
        assertNotNull(user.getId());

        // Redis
        redisTemplate.opsForValue().set("user:" + user.getId(), "cached");
        assertEquals("cached",
            redisTemplate.opsForValue().get("user:" + user.getId()));
    }
}
```

**Правила, без которых не заработает:**

- Spring при подготовке контекста вызывает статический метод с одним параметром `DynamicPropertyRegistry`. Поставщики вычисляют значения при разрешении свойств. Порядок создания экземпляра теста для этого контракта несущественен.
- `@DynamicPropertySource` ничего не запускает. В показанном варианте за статические поля отвечает расширение Testcontainers. Если адрес из унаследованного метода меняется между классами, нельзя использовать старый контекст с устаревшими параметрами. Выберите стабильный ресурс на время жизни кеша либо пересоздавайте контекст. [Spring Framework 6.2, dynamic properties](https://docs.spring.io/spring-framework/reference/6.2/testing/testcontext-framework/ctx-management/dynamic-property-sources.html).

## Q11. (!) Что такое `@ServiceConnection` в Spring Boot 3.1+?

```text
Spring Boot 3.5, spring-boot-testcontainers доступен. Boot должен автонастроить JDBC из статического PostgreSQLContainer; в application-test.yml уже есть другой spring.datasource.url. Ещё нужен Redis из @Bean с объявленным типом GenericContainer. Как Boot узнает адреса и что определит приоритет?
```

В Boot 3.1+ с `spring-boot-testcontainers` фабрика создаёт подходящие `ConnectionDetails`. Автоконфигурация использует их раньше обычных настроек подключения. Например, JDBC берёт параметры контейнера через `JdbcConnectionDetails` вместо `spring.datasource.url`. Для собственного `DataSource`, который читает свойство напрямую, это поведение нужно обеспечить отдельно.

```java
// Ручная конфигурация, в том числе для Boot до 3.1
@Container
static PostgreSQLContainer<?> postgres =
    new PostgreSQLContainer<>("postgres:16");

@DynamicPropertySource
static void props(DynamicPropertyRegistry r) {
    r.add("spring.datasource.url", postgres::getJdbcUrl);
    r.add("spring.datasource.username", postgres::getUsername);
    r.add("spring.datasource.password", postgres::getPassword);
}

// Spring Boot 3.1+ – автоматическая конфигурация
@Container
@ServiceConnection
static PostgreSQLContainer<?> postgres =
    new PostgreSQLContainer<>("postgres:16");
// Предполагается автоконфигурация DataSource
```

### Поддерживаемые контейнеры

Магия работает через SPI `ConnectionDetails`: для каждого известного образа есть свой провайдер, который и достаёт параметры подключения. Из коробки поддержаны `PostgreSQL`, `MySQL`, `MariaDB`, `MongoDB`, `Redis`, `Kafka`, `RabbitMQ`, `Elasticsearch`, `Cassandra` и ещё ряд сервисов. Для контейнера, которого в списке нет, всё так же остаётся `@DynamicPropertySource`.

```java
@SpringBootTest
@Testcontainers
class ModernTestcontainersTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Container
    @ServiceConnection
    static GenericContainer<?> redis =
        new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldAutoConfigureConnections() {
        // Никакого @DynamicPropertySource!
        User user = userRepository.save(new User("john@example.com"));
        assertNotNull(user.getId());
    }
}
```

### Testcontainers для DevServices (Spring Boot 3.1+)

Ту же `@ServiceConnection` можно вынести в отдельный `@TestConfiguration` и переиспользовать двумя способами: подключать к тестам через `@Import`, а ещё – поднимать инфраструктуру **при локальном запуске** приложения через `./gradlew bootTestRun`. Тогда не нужно держать запущенный `docker compose` для локальной разработки – контейнеры стартуют вместе с приложением:

```java
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfig {

    @Bean
    @ServiceConnection
    PostgreSQLContainer<?> postgresContainer() {
        return new PostgreSQLContainer<>("postgres:16");
    }

    @Bean
    @ServiceConnection(name = "redis")
    GenericContainer<?> redisContainer() {
        return new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);
    }
}

// Использование: ./gradlew bootTestRun
// или в тестах:
@SpringBootTest
@Import(TestcontainersConfig.class)
class MyTest { ... }
```

Для статического поля Boot может прочитать имя образа. Для `@Bean` он выбирает фабрику по объявленному типу, чтобы ради анализа не создавать бин раньше времени. У общего типа `GenericContainer<?>` укажите `@ServiceConnection(name = "redis")`. Для разработки с `bootTestRun` импортируйте конфигурацию в тестовый `main` приложения. [Spring Boot 3.5, Testcontainers и имена сервисов](https://docs.spring.io/spring-boot/3.5/reference/testing/testcontainers.html).

## Q12. Как переиспользовать контейнеры между тестовыми классами?

```text
Testcontainers Java 1.21.x, два последовательных класса в одной JVM и с одним загрузчиком классов. Класс B может получить из кеша Spring контекст класса A с адресом того же PostgreSQL. Дополнительно разработчик хочет ускорить повторный локальный запуск JVM. Какие границы жизни ресурсов нужны в каждом случае?
```

По умолчанию JUnit поднимает контейнер для каждого класса с `@Container` заново, а после класса гасит его. На большом наборе тестов старт контейнера повторяется десятки раз и становится главным тормозом. Два способа поднять контейнер один раз:

### 1. Singleton-паттерн (абстрактный базовый класс)

Контейнер запускают вручную в инициализаторе общего базового класса. Инициализация выполняется один раз для этого класса в его загрузчике. Наследники делят контейнер в той же JVM. При штатной конфигурации Ryuk удаляет обычные контейнеры при завершении сеанса. Если расширение JUnit останавливает унаследованный `@Container` после первого класса, второй класс может получить кешированный Spring-контекст с уже закрытым адресом.

```java
// Базовый класс – контейнер запускается один раз на все тесты
public abstract class AbstractIntegrationTest {

    static final PostgreSQLContainer<?> POSTGRES;

    static {
        POSTGRES = new PostgreSQLContainer<>("postgres:16")
            .withDatabaseName("testdb");
        POSTGRES.start(); // Запуск один раз
    }

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        r.add("spring.datasource.username", POSTGRES::getUsername);
        r.add("spring.datasource.password", POSTGRES::getPassword);
    }
}

// Тесты наследуют базовый класс
@SpringBootTest
class UserServiceTest extends AbstractIntegrationTest {

    @Autowired
    private UserService userService;

    @Test
    void shouldCreateUser() {
        User user = userService.create("john@example.com");
        assertNotNull(user.getId());
    }
}
```

### 2. Reusable Containers (экспериментально в Testcontainers 1.21.x)

В домашнем каталоге пользователя добавьте в `~/.testcontainers.properties` отдельную строку.

```properties
testcontainers.reuse.enable=true
```

```java
static final PostgreSQLContainer<?> postgres =
    new PostgreSQLContainer<>("postgres:16").withReuse(true);

static {
    postgres.start();
}
// Экспериментальный локальный режим: не вызывать stop()
// и не передавать этот контейнер JUnit-расширению через @Container.
```

`withReuse(true)` идёт дальше singleton: контейнер не удаляется даже после завершения JVM и подхватывается при следующем запуске тестов. На локальной машине это экономит секунды старта при каждом прогоне.

**Когда НЕ применять.** В CI reuse вреден: контейнер живёт между прогонами, в нём остаются данные прошлого запуска, и тесты начинают зависеть от грязного состояния. В CI всегда нужен чистый контейнер, поэтому reuse оставляют только для локальной разработки.

Singleton и reuse оставляют состояние БД между тестами. Изоляцию строк или схем задаёт тестовый набор. Повторное использование между процессами зависит от совпадения конфигурации и локального opt-in. [Testcontainers, lifecycle](https://java.testcontainers.org/test_framework_integration/junit_5/), [experimental reuse](https://java.testcontainers.org/features/reuse/).

## Q13. Как тестировать с несколькими контейнерами одновременно?

```text
Spring Boot 3.5, Testcontainers 1.21.x. Приложение в JVM на хосте обращается к PostgreSQL, Kafka и Redis. Операция создаёт заказ, затем публикует событие и заполняет кеш. Какие подключения и какие три наблюдения нужны, чтобы проверить именно эту связку?
```

В классе можно объявить несколько контейнеров и смешать способы подключения. В Testcontainers 1.21.x `@Testcontainers` по умолчанию запускает контейнеры последовательно; для независимых контейнеров есть `parallel = true`. Параллельный старт контейнеров относится к подготовке одного набора зависимостей, а не к поддержке параллельного выполнения тестов расширением.

```java
@SpringBootTest
@Testcontainers
class MultiServiceIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Container
    @ServiceConnection
    static ConfluentKafkaContainer kafka = new ConfluentKafkaContainer(
        DockerImageName.parse("confluentinc/cp-kafka:7.5.0"));

    @Container
    static GenericContainer<?> redis =
        new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    @DynamicPropertySource
    static void redisProps(DynamicPropertyRegistry r) {
        r.add("spring.data.redis.host", redis::getHost);
        r.add("spring.data.redis.port", redis::getFirstMappedPort);
    }

    @Autowired
    private OrderService orderService;

    @Test
    void shouldProcessOrderWithAllServices() {
        // Использует PostgreSQL для хранения,
        // Kafka для событий, Redis для кеша
        Order order = orderService.createOrder(userId, productId, 1);

        assertNotNull(order.getId());
        assertEquals(OrderStatus.PROCESSING, order.getStatus());
        assertTrue(orderRepository.existsById(order.getId()));
        await().atMost(Duration.ofSeconds(10)).untilAsserted(() -> {
            var published = publishedOrders.findByOrderId(order.getId());
            assertNotNull(published);
            assertEquals(order.getId(), published.orderId());
            assertEquals("PROCESSING", redisTemplate.opsForValue().get("order:" + order.getId()));
        });
    }
}
```

**Эмпирическое правило.** `@ServiceConnection` – для всего, что библиотека умеет настраивать сама; `@DynamicPropertySource` – только для контейнеров без автоматической поддержки. Так в тесте остаётся минимум шаблонного кода.

`publishedOrders` здесь тестовый читатель Kafka, заранее подписанный на тестовый топик. Он сохраняет прочитанные сообщения по ID, поэтому повторный опрос смотрит один накопленный журнал. Если контейнеры общаются друг с другом внутри Docker, потребуется общая сеть с алиасами и внутренними портами. JVM снаружи использует хост и mapped port. [Testcontainers, Kafka](https://java.testcontainers.org/modules/kafka/).

## Q14. (!) Как тестировать с реальной базой данных?

```text
PostgreSQL 16, Spring Boot 3.5. На пустой базе нужно проверить две вещи в одном прогоне. Сначала должны примениться исходные миграции Flyway из релиза. На созданной ими таблице orders(id bigint, attributes jsonb) нужно выполнить запрос репозитория без изменения SQL. Полная сборка приложения не требуется.
SELECT id FROM orders WHERE attributes @> CAST(? AS jsonb)
Параметр {"tier":"premium"}. Данные 17 → {"tier":"premium"}, 18 → {"tier":"basic"}. Как организовать тест и проверить весь результат?
```

Если Hibernate создаст таблицу сам, запрос может пройти даже при ошибке в миграции. Подключите Flyway с теми же файлами и настройками схемы, что у релиза. В примере в classpath есть поддержка PostgreSQL для Flyway, тестовые миграции и другие источники DDL отключены. Проверка маппинга Hibernate выполняется после миграций.

### Стратегия выбора

| Подход | Когда использовать |
|--------|-------------------|
| `H2` in-memory | Быстрые тесты, простой SQL без DB-специфики |
| `Testcontainers` | Интеграционные тесты, DB-специфичные фичи |
| `@DataJpaTest` + `H2` | Интеграция репозитория со встроенной БД |
| `@DataJpaTest` + `Testcontainers` | Интеграционные тесты репозитория |
| `@SpringBootTest` + `Testcontainers` | Полный сквозной тест |

### Пример с `@DataJpaTest` и `Testcontainers`

```java
@DataJpaTest(properties = {
    "spring.flyway.enabled=true",
    "spring.flyway.locations=classpath:db/migration",
    "spring.jpa.hibernate.ddl-auto=validate",
    "spring.sql.init.mode=never"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
@Import(OrderSearchRepository.class)
class OrderRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Autowired
    JdbcTemplate jdbc;
    @Autowired
    OrderSearchRepository orders;

    @Test
    void filtersByTierOnReleaseSchema() {
        jdbc.update("INSERT INTO orders(id, attributes) VALUES (?, CAST(? AS jsonb))",
            17L, "{\"tier\":\"premium\"}");
        jdbc.update("INSERT INTO orders(id, attributes) VALUES (?, CAST(? AS jsonb))",
            18L, "{\"tier\":\"basic\"}");
        assertThat(orders.matching("{\"tier\":\"premium\"}")).containsExactly(17L);
    }
}

@Repository
class OrderSearchRepository {
    private final JdbcTemplate jdbc;

    OrderSearchRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    List<Long> matching(String filter) {
        return jdbc.queryForList(
            "SELECT id FROM orders WHERE attributes @> CAST(? AS jsonb)",
            Long.class, filter);
    }
}
```

Подробнее о работе с `JPA` и `Hibernate` -- в [вопросах по Hibernate](../databases/hibernate-interview.md) и [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md).

`@>` проверяет включение документа. Без предиката в результат попадёт и 18, а при слишком строгом фильтре потеряется 17. JDBC отправляет вставки сразу. При подготовке через JPA перед JDBC-чтением нужен `flush()`. Чистый старт не проверяет обновление старой схемы с накопленными данными. Для него нужен отдельный прогон с предыдущей версии. В Boot 3.4+ для распознанного тестового подключения автонастройки достаточно `NON_TEST`, здесь `NONE` явно запрещает замену. [PostgreSQL 16, JSON](https://www.postgresql.org/docs/16/functions-json.html)

## Q15. Как тестировать транзакции в интеграционных тестах?

```text
Spring Framework 6.2. Вызов идёт через транзакционный прокси сервиса с @Transactional(propagation = REQUIRED, rollbackFor = PaymentException.class). Других правил отката нет. Вставка использует эту же транзакцию. Сервис вставляет заказ и при отказе оплаты выбрасывает наружу PaymentException (RuntimeException). Сбой гарантированно возникает после отправки INSERT. Два клиента используют разные тестовые ID; тест должен проверить состояние БД и после отказа, и после успеха. Как исключить влияние тестовой транзакции?
```

```java
@SpringBootTest
@Testcontainers
class TransactionIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldRollbackOnFailure() {
        // Arrange
        User user = userRepository.save(new User("john@example.com"));

        // Act – orderService.createWithPayment() помечен @Transactional
        assertThrows(PaymentException.class, () -> {
            orderService.createWithPayment(user.getId(),
                productId, invalidCard);
        });

        // Читаем после выхода из транзакции сервиса.
        assertEquals(0, orderRepository.countByUserId(user.getId()));
    }

    @Test
    void shouldCommitOnSuccess() {
        User user = userRepository.save(new User("jane@example.com"));

        Order order = orderService.createWithPayment(
            user.getId(), productId, validCard);

        // Данные сохранены (commit)
        assertTrue(orderRepository.findById(order.getId()).isPresent());
    }
}
```

Без внешней транзакции REQUIRED открывает транзакцию на вызов. При отказе исключение выходит из проксированного метода, и отдельное чтение видит ноль строк. При успехе отдельное чтение видит заказ. Для проверки реального rollback важно, чтобы до ошибки запись уже ушла в БД, например через `saveAndFlush`. `flush` отправляет SQL, а окончательный commit или rollback остаётся обязанностью транзакции. В этом тесте собственная транзакция метода теста отсутствует. Для checked-исключения настройте правило отката, если оно отличается от применимого по умолчанию. [Spring Framework 6.2, test-managed transactions](https://docs.spring.io/spring-framework/reference/6.2/testing/testcontext-framework/tx.html).

## Q16. Как управлять тестовыми данными через `@Sql` и `Flyway`?

```text
Spring Boot 3.5. Тест обращается к реальному HTTP-серверу на RANDOM_PORT. Production-миграции создают users. Перед одним тестом нужны три PREMIUM-записи с известными ID, после него эти строки должны исчезнуть, а сервер должен видеть их во время запроса. Где создать схему и в какой транзакции выполнить setup/cleanup?
```

### `@Sql` -- декларативная загрузка данных

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class DataDrivenTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Test
    @Sql(scripts = "/test-data/users.sql",
         executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD,
         config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED))
    @Sql(scripts = "/test-data/cleanup.sql",
         executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD,
         config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED))
    void shouldFindPremiumUsers() {
        var response = restTemplate.getForEntity(
            "/api/users?type=PREMIUM", UserResponse[].class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertArrayEquals(new long[] {301, 302, 303},
            Arrays.stream(response.getBody())
                .mapToLong(UserResponse::getId).sorted().toArray());
    }
}
```

### `Flyway` в тестах

```java
@SpringBootTest
@Testcontainers
@TestPropertySource(properties = {
    "spring.flyway.locations=classpath:db/migration,classpath:db/testdata"
})
class FlywayIntegrationTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Test
    void shouldApplyMigrations() {
        // Flyway применяет миграции автоматически при старте
        // В тестовой локации миграция вставляет строку с id=399.
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE id = ?", Integer.class, 399L);
        assertEquals(1, count);
    }
}
```

**Как разделить ответственность.** У инструментов разные роли: `Flyway` отвечает за **схему** (та же, что в production – миграции прогоняются при старте контекста), а `@Sql` – за **данные конкретного теста** (декларативно, до и после метода). Не кладите тестовые INSERT-ы в production-миграции: они уедут на прод вместе со схемой. Тестовые данные держите отдельно – в `@Sql`-скриптах или отдельной Flyway-локации, как `classpath:db/testdata` выше.

В первом листинге `users.sql` вставляет три PREMIUM-строки с ID 301–303, `cleanup.sql` удаляет их по ID. Маршрут фильтрует по типу и возвращает JSON-массив, других PREMIUM-строк в схеме нет. `ISOLATED` выполняет скрипт в отдельной транзакции с коммитом. Это нужно, когда подготовленные данные читает другой поток или HTTP-сервер. Если проверка идёт в одном потоке и использует rollback для изоляции, допустима подготовка в общей тестовой транзакции. Cleanup должен удалять только ID, принадлежащие тесту. [Spring Framework 6.2, @Sql](https://docs.spring.io/spring-framework/reference/6.2/testing/testcontext-framework/executing-sql.html).

## Q17. В чём опасность `@Transactional` на интеграционных тестах?

```text
Spring Framework 6.2, Hibernate, OSIV выключен, загрузка вне сессии запрещена. Два отдельных теста с @Transactional и стандартным откатом. Один JpaTransactionManager и одна persistence unit.
В первом случае тест вызывает сервис через транзакционный прокси REQUIRED в потоке теста. Сервис записывает изменение и возвращает управляемого User с неинициализированной LAZY-коллекцией orders. Тест читает её после возврата. В обычном вызове внешней транзакции нет.
Во втором тесте POST по TCP на RANDOM_PORT выполняется в другом потоке и успешно фиксирует заказ до ответа. Состояние БД читают независимо после завершения каждого теста. Что откатится и какую ошибку может скрыть первая проверка?
```

Тестовая транзакция в стандартной конфигурации Spring Test привязана к потоку теста и откатывается после метода. В ней может участвовать вызов сервиса с `REQUIRED` из того же потока. Запрос по TCP при `RANDOM_PORT` обрабатывает сервер в своём потоке, поэтому его коммит требует отдельной очистки.

1. **Lazy loading.** Внутри теста ленивые коллекции догружаются - сессия ещё открыта. Если persistence context к моменту обращения в production уже закрыт (например, OSIV выключен) и коллекция не инициализирована, чтение её элементов вызывает `LazyInitializationException`.
2. **Отложенный flush.** Hibernate сбрасывает изменения в БД лениво. Если транзакция откатывается без `flush`, SQL до базы не доходит – нарушения ограничений и ошибки запросов просто не проявятся.
3. **Транзакционные границы.** Проксированный `REQUIRES_NEW` использует независимую транзакцию. Её commit переживает тестовый rollback, а незакоммиченные фикстуры внешней транзакции могут быть ей невидимы.

```java
// Одна и та же заранее сохранённая фикстура с заказом.
@Test
@Transactional
void readsInTestTransaction() {
    User user = userService.updateAndLoad(userId);
    assertFalse(Hibernate.isInitialized(user.getOrders()));
    assertFalse(user.getOrders().isEmpty());
}

@Test
void readsAfterServiceTransaction() {
    User user = userService.updateAndLoad(userId);
    assertFalse(Hibernate.isInitialized(user.getOrders()));
    assertThrows(LazyInitializationException.class, () -> user.getOrders().size());
}
```

Второй метод воспроизводит границу обычного вызова. Если контракт требует доступных заказов, исправьте загрузку в сервисе и проверьте содержимое после возврата. Для HTTP-сценария запомните ID созданного заказа. После завершения тестовой транзакции прочитайте его через отдельную транзакцию и удалите только этот заказ и принадлежащие тесту фикстуры в зафиксированной транзакции. В Spring Test для этого подходит `@AfterTransaction`. Для метода без тестовой транзакции очистите свои записи в `@AfterEach`.

Используйте rollback для изоляции, например в JPA-срезе, когда проверяете запрос и явно вызываете `flush` перед проверкой SQL. Проверки настоящего коммита, отдельных потоков и границ сервиса выполняйте без общей тестовой транзакции. Для них подготовьте зафиксированные данные и очищайте их по принадлежащим тесту ключам.

## Q18. (!) Как использовать `WireMock` для мокирования HTTP-сервисов?

```text
Клиент PaymentClient делает POST /api/charge, передаёт JSON с числовым amount 100.00 и должен прочитать transactionId txn_123. Нужен реальный локальный HTTP-обмен, внешний сервис недоступен. Как проверить URL, тело запроса и разбор ответа, используя свободный порт?
```

`WireMock` поднимает настоящий HTTP-сервер, который отвечает заранее заданными заглушками (`stub`). Это нужно, чтобы протестировать **свой** HTTP-клиент, не дёргая реальный внешний сервис: вы описываете, на какой запрос какой ответ вернуть, и проверяете, что клиент правильно его формирует и разбирает. В отличие от `@MockBean` на клиенте, здесь тестируется и сам сетевой слой – сериализация, заголовки, обработка статусов. Модуль Spring Cloud Contract даёт аннотацию `@AutoConfigureWireMock`, которая поднимает сервер автоматически.

```java
@SpringBootTest
@AutoConfigureWireMock(port = 0) // Рандомный порт
@TestPropertySource(properties = {
    "payment.service.url=http://localhost:${wiremock.server.port}"
})
class PaymentClientTest {

    @Autowired
    private PaymentClient paymentClient;

    @Test
    void shouldProcessPayment() {
        stubFor(post(urlEqualTo("/api/charge"))
            .withRequestBody(equalToJson("""
                {"amount":100.00,"card":"test-card"}
                """))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("""
                    {
                        "transactionId": "txn_123",
                        "status": "SUCCESS"
                    }
                    """)));

        PaymentResult result = paymentClient.charge(
            new BigDecimal("100.00"), "test-card");

        assertEquals("txn_123", result.getTransactionId());
        assertEquals(PaymentStatus.SUCCESS, result.getStatus());

        // Проверяем, что запрос был отправлен
        verify(postRequestedFor(urlEqualTo("/api/charge"))
            .withHeader("Content-Type",
                equalTo("application/json")));
    }
}
```

```mermaid
graph LR
    TEST[Тест] --> SVC[PaymentClient]
    SVC --> WM[WireMock<br/>localhost:random_port]
    WM -- "stub response" --> SVC

    style WM fill:#f96,stroke:#333
```

В примере JSON клиента содержит ровно `amount` и `card`. Стаб задаёт контракт запроса и ответа, а `verify` читает журнал WireMock. Тест не проверяет совместимость с фактически развёрнутым внешним сервисом. [WireMock, request matching](https://wiremock.org/docs/request-matching/).

## Q19. В чём разница между `@MockBean` и `@SpyBean`?

```text
Spring Boot 3.5 / Framework 6.2. В контексте по одному существующему бину EmailService и AuditService. Во время теста EmailService не должен отправлять письма, а AuditService должен синхронно записать USER_CREATED с уникальным ID операции в той же транзакции, что и создание пользователя. Оба вызова надо проверить, как и наличие записи аудита после commit. Тест вне транзакции, вызов UserService через прокси возвращается после commit, база доступна через отдельное соединение. Во втором классе планируется та же конфигурация. Чем задать обе подмены и что влияет на общий кеш?
```

`@MockBean` в Spring Boot заменяет бин мок-объектом Mockito. Ненастроенные методы используют стандартные ответы Mockito, например `null`, примитивный ноль или пустую коллекцию в зависимости от типа. `@SpyBean` оборачивает реальный объект, поэтому вызов обычно исполняет настоящий код. Для изменения ответа spy без вызова реального метода при настройке применяют `doReturn(...).when(spy)...`.

| Аспект | `@MockBean` | `@SpyBean` |
|--------|------------|-----------|
| Поведение | Полная замена бина | Оборачивает реальный бин |
| По умолчанию | Возвращает `null`/`0`/`false` | Вызывает реальный метод |
| Когда использовать | Нужна полная изоляция от зависимости | Нужно перехватить часть вызовов |

В примере `UserService.createUser(email, operationId)` открывает транзакцию, а `AuditService.log(eventType, operationId)` пишет в `audit_log(operation_id, event_type)`. Оба сервиса и проверочный `JdbcTemplate` используют одну тестовую БД. У каждого прогона свой ID операции и email. Данные можно удалить по этим идентификаторам после прогона или сбросить вместе с изолированной БД.

```java
@SpringBootTest
class NotificationTest {

    @MockBean
    private EmailService emailService;

    @SpyBean
    private AuditService auditService;

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void shouldNotifyAndCommitAudit() {
        UUID operationId = UUID.randomUUID();
        String address = operationId + "@example.com";
        when(emailService.send(any())).thenReturn(true);

        userService.createUser(address, operationId);

        verify(emailService).send(argThat(email -> address.equals(email.getTo())));
        verify(auditService).log("USER_CREATED", operationId);
        Long auditRows = jdbc.queryForObject("""
            SELECT count(*)
            FROM audit_log
            WHERE operation_id = ? AND event_type = ?
            """, Long.class, operationId, "USER_CREATED");
        assertEquals(1L, auditRows.longValue());
    }
}
```

Проверки Mockito фиксируют два вызова. Зафиксированную строку подтверждает SQL по ID операции и типу события. Тест не помечен `@Transactional`, поэтому после возврата прокси проверочный запрос получает соединение вне транзакции записи. Если оставить `AuditService.log` с пустым телом, обе проверки вызовов пройдут и пользователь сохранится, а запрос к `audit_log` вернёт 0. Так тест обнаруживает именно потерю аудита. [Spring Framework 6.2.19, привязка JDBC к транзакции](https://docs.spring.io/spring-framework/docs/6.2.19/javadoc-api/org/springframework/jdbc/datasource/DataSourceTransactionManager.html).

**Ключ кеша.** Spring переиспользует контекст при совпадении ключа в одном процессе. Тестовые подмены входят в ключ наряду с профилями, свойствами и конфигурацией. При `@MockitoBean` имя поля служит запасным квалификатором, поэтому для одинаковых подмен в нескольких классах задавайте согласованные имена.

В Boot 3.4+ `@MockBean`/`@SpyBean` устарели в пользу `@MockitoBean`/`@MockitoSpyBean` из Framework 6.2. В примере на Boot 3.5 ещё работают старые аннотации. Для миграции учитывайте, что `@MockitoSpyBean` оборачивает ровно один существующий бин-кандидат. [Spring Framework 6.2, Mockito bean overrides](https://docs.spring.io/spring-framework/reference/6.2/testing/annotations/integration-spring/annotation-mockitobean.html), [Boot 3.5, MockBean](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/mock/mockito/MockBean.html).

## Q20. Как тестировать с `WireMock`: сценарии ошибок и задержки?

```text
WireMock 3.x. У клиента read timeout 250 мс. В независимых тестах сервер задерживает ответ на 1 с, сразу возвращает 500 или выдаёт 503 и затем 200. Клиент синхронный, фоновых попыток нет. При возврате результата или исключения клиент закончил все попытки этой операции. Сервер может зарегистрировать ранее отправленный POST позже. После первого 503 он должен повторить POST /api/charge один раз с прежним Idempotency-Key. Другие исходы повторять нельзя. Журнал запросов включён и очищается перед тестом. Какие результаты и число запросов нужно проверить?
```

Главная ценность `WireMock` – воспроизводить «плохое» поведение внешнего сервиса, которое в обычном тесте не получишь: таймаут, ответ 5xx, нестабильность с восстановлением. Именно на таких сценариях проверяется устойчивость клиента – отрабатывают ли таймауты, маппинг ошибок и retry-логика.

- **Задержка** – `withFixedDelay(ms)` заставляет проверять таймаут клиента.
- **Ошибка сервера** – `withStatus(500)` проверяет, превращается ли 5xx в нужное исключение.
- **Stateful-сценарий** – через `inScenario(...)` и состояния первый запрос отвечает 503, следующий 200, что проверяет retry.

Пример использует Spring Framework 6.2, Apache HttpClient 5.5 и WireMock 3.13.1. Тест создаёт настоящий `PaymentClient` с выделенным `RestClient`. Все попытки, которые планирует политика `PaymentClient`, проходят через этот `RestClient`. В Apache HttpClient отключены автоматические повторы и перенаправления. JUnit создаёт экземпляр класса для каждого тестового метода, поэтому сетевой клиент, стаб и счётчик у каждого прогона свои. `card` берётся из тестовой фикстуры.

```java
class PaymentErrorScenariosTest {

    private final WireMockServer wireMock = new WireMockServer(
        wireMockConfig().bindAddress("127.0.0.1").dynamicPort());
    private final AtomicInteger chargeAttempts = new AtomicInteger();
    private CloseableHttpClient httpClient;
    private PaymentClient paymentClient;

    @BeforeEach
    void setUp() {
        wireMock.start();
        httpClient = HttpClients.custom()
            .disableAutomaticRetries()
            .disableRedirectHandling()
            .build();
        var factory = new HttpComponentsClientHttpRequestFactory(httpClient);
        factory.setReadTimeout(Duration.ofMillis(250));
        RestClient restClient = RestClient.builder()
            .baseUrl(wireMock.baseUrl())
            .requestFactory(factory)
            .requestInterceptor((request, body, execution) -> {
                if (request.getMethod() == HttpMethod.POST
                    && request.getURI().getPath().equals("/api/charge")) {
                    chargeAttempts.incrementAndGet();
                }
                return execution.execute(request, body);
            })
            .build();
        paymentClient = new PaymentClient(restClient);
    }

    @AfterEach
    void tearDown() throws IOException {
        try {
            if (httpClient != null) {
                httpClient.close();
            }
        } finally {
            wireMock.stop();
        }
    }

    @Test
    void shouldHandleTimeout() {
        wireMock.stubFor(post(urlEqualTo("/api/charge"))
            .willReturn(aResponse()
                .withFixedDelay(1000)
                .withStatus(200)));

        assertThrows(PaymentTimeoutException.class, () ->
            paymentClient.charge(BigDecimal.TEN, card, "order-17"));
        assertEquals(1, chargeAttempts.get());
    }

    @Test
    void shouldHandleServerError() {
        wireMock.stubFor(post(urlEqualTo("/api/charge"))
            .willReturn(aResponse()
                .withStatus(500)
                .withBody("Internal Server Error")));

        assertThrows(PaymentServiceException.class, () ->
            paymentClient.charge(BigDecimal.TEN, card, "order-17"));
        assertEquals(1, chargeAttempts.get());
    }

    @Test
    void shouldRetryOnTransientError() {
        wireMock.stubFor(post(urlEqualTo("/api/charge"))
            .inScenario("Retry")
            .whenScenarioStateIs(STARTED)
            .willReturn(aResponse().withStatus(503))
            .willSetStateTo("RECOVERED"));

        wireMock.stubFor(post(urlEqualTo("/api/charge"))
            .inScenario("Retry")
            .whenScenarioStateIs("RECOVERED")
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("""
                    {"transactionId": "txn_456", "status": "SUCCESS"}
                    """)));

        PaymentResult result = paymentClient.charge(
            BigDecimal.TEN, card, "order-17");

        assertEquals(PaymentStatus.SUCCESS, result.getStatus());
        assertEquals(2, chargeAttempts.get());
        wireMock.verify(2, postRequestedFor(urlEqualTo("/api/charge"))
            .withHeader("Idempotency-Key", equalTo("order-17")));
        wireMock.verify(2, postRequestedFor(urlEqualTo("/api/charge")));
    }
}
```

**Как работают Scenarios.** Обычный stub отвечает на каждый запрос одинаково. Scenario добавляет состояние: stub срабатывает только в нужном состоянии (`whenScenarioStateIs`) и переводит сценарий в следующее (`willSetStateTo`). Так и моделируется «упал, потом восстановился» – то, без чего не проверить retry и circuit breaker.

Счётчик увеличивается перед передачей каждого POST HTTP-транспорту, включая попытку, завершившуюся таймаутом. Проверяем его после возврата синхронного клиента или выхода исключения, когда новых попыток этой операции уже не будет. Это число передач транспорту, а доставку на сервер подтверждает журнал WireMock. В сценарии 503 → 200 проверяем оба зарегистрированных POST и ключ каждого из них. Если приложение задаёт `payment.service.read-timeout` через конфигурацию, проверьте, что свойство попадает в фабрику, которую использует клиент. [Spring Framework 6.2.19, перехватчик](https://docs.spring.io/spring-framework/docs/6.2.19/javadoc-api/org/springframework/http/client/ClientHttpRequestInterceptor.html), [Apache HttpClient 5.5, настройки клиента](https://github.com/apache/httpcomponents-client/blob/rel/v5.5/httpclient5/src/main/java/org/apache/hc/client5/http/impl/classic/HttpClientBuilder.java), [WireMock, задержки](https://wiremock.org/docs/simulating-faults/), [сценарии](https://wiremock.org/docs/stateful-behaviour/).

**Проверка на лишний повтор.** Временно разрешите одну повторную попытку после read timeout. При двух задержанных ответах тип исключения сохранится, а счётчик после завершения покажет 2 и проверка упадёт. Если удержать обработку второго POST до записи в журнал, в этот момент WireMock может показывать 1. После освобождения обработки журнал покажет 2. Обычная задержка ответа `withFixedDelay` сама по себе такой барьер не создаёт. WireMock регистрирует запрос перед отправкой ответа. [WireMock 3.13.1, запись запроса](https://github.com/wiremock/wiremock/blob/3.13.1/src/main/java/com/github/tomakehurst/wiremock/http/StubRequestHandler.java#L75).

## Q21. (!) Что такое контрактное тестирование?

```text
OrderService читает email как строку из GET /api/users/123. UserService предлагает удалить email; HTTP 200 и тесты обоих сервисов по отдельности пока зелёные. Общего стенда нет. Какие проверки обнаружат несовместимость до выпуска и чего они не проверят?
```

**Контрактное тестирование** проверяет, что два сервиса по-прежнему «понимают» друг друга, не поднимая их вместе. Consumer (вызывающий) фиксирует свои ожидания к API – какие поля и форматы ему нужны, – а Provider (поставщик) автоматически проверяет, что его реальный ответ этим ожиданиям соответствует.

Контракт обнаруживает несовместимость, если consumer-тест выполняет реальный код клиента, ожидание входит в договор, а provider-верификация запускается на кандидатной версии и её результат учитывает release gate. Зелёный контракт распространяется на проверенные взаимодействия и состояния. Инфраструктуру, недоступность сети и сквозной бизнес-процесс проверяют отдельно.

```mermaid
graph LR
    C["OrderService читает email"] -->|"GET /api/users/123"| P["UserService отвечает 200"]
    P --- N["Кандидат на выпуск удаляет email"]
```

```mermaid
graph LR
    subgraph "Consumer (OrderService)"
        CT[Consumer Test]
        CT -- "генерирует" --> PACT[Pact-файл]
    end

    subgraph "Provider (UserService)"
        PT[Provider Test]
        PACT -- "верифицирует" --> PT
    end

    subgraph "Pact Broker"
        PB[Pact Broker]
    end

    PACT --> PB
    PB --> PT
```

### Зачем нужно

- **Раннее обнаружение** breaking changes до деплоя
- **Независимость** команд: не нужен общий staging для проверки интеграции
- **Документация**: контракт фиксирует проверенные ожидания клиента
- **Скорость**: быстрее E2E-тестов

### Два основных инструмента

1. **Pact** -- language-agnostic, consumer-driven, JSON-based
2. **Spring Cloud Contract** -- Spring-экосистема, Groovy/YAML DSL, генерация тестов

Подробнее о микросервисной архитектуре -- в [вопросах по микросервисам](../architecture/microservices-interview.md).

## Q22. Как работает Consumer-Driven Contract Testing с `Pact`?

```text
Pact JVM 4.6.x, JUnit Jupiter. UserClient должен прочитать id как число и email как строку из ответа UserService. В provider-тесте сервер работает на случайном порту, а запись 123 отсутствует до подготовки сценария. Как отдельно проверить обе стороны и связать результаты с версиями?
```

Подход называется consumer-driven, потому что контракт диктует потребитель. Цикл из двух шагов:

1. **Consumer** в своём тесте описывает ожидаемый ответ, гоняет клиент против встроенного mock-сервера Pact и при успехе генерирует pact-файл (JSON с примерами запросов/ответов).
2. **Provider** берёт этот файл и проигрывает каждое взаимодействие против реального API, предварительно подготовив нужное состояние через `@State`.

### Consumer side

```java
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "UserService", pactVersion = PactSpecVersion.V3)
class OrderServiceConsumerTest {

    @Pact(consumer = "OrderService")
    public RequestResponsePact getUserPact(PactDslWithProvider builder) {
        return builder
            .given("User with ID 123 exists")
            .uponReceiving("A request for user details")
            .path("/api/users/123")
            .method("GET")
            .willRespondWith()
            .status(200)
            .body(new PactDslJsonBody()
                .numberType("id", 123)
                .stringType("name", "John Doe")
                .stringType("email", "john@example.com"))
            .headers(Map.of("Content-Type", "application/json"))
            .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "getUserPact")
    void shouldGetUserDetails(MockServer mockServer) {
        UserClient client = new UserClient(mockServer.getUrl());

        User user = client.getUser(123L);

        assertEquals(123L, user.getId());
        assertEquals("John Doe", user.getName());
        assertEquals("john@example.com", user.getEmail());
    }
}
```

### Provider side

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Provider("UserService")
@PactFolder("pacts")
class UserServiceProviderTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void target(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port));
    }

    @Autowired
    private UserRepository userRepository;

    @State("User with ID 123 exists")
    public void userExists() {
        // Детерминированные тестовые данные в отдельном хранилище.
        userRepository.save(new User(123L, "John Doe", "john@example.com"));
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void pactVerificationTestTemplate(PactVerificationContext context) {
        context.verifyInteraction();
    }
}
```

Связующее звено – **Pact Broker**: consumer публикует туда pact-файлы, provider их оттуда забирает для верификации. Broker заодно хранит историю версий и показывает матрицу совместимости (какая версия consumer'а работает с какой версией provider'а). Для простых случаев файлы можно держать прямо в репозитории (`@PactFolder`).

Пример Pact JVM 4.6.x использует пакеты `consumer.junit5` и `provider.junit5` с `PactVerificationInvocationContextProvider`. Состояние должно быть зафиксировано до сетевого запроса, поэтому тест провайдера не оборачивает подготовку в откатываемую тестовую транзакцию. Для Broker публикуйте verification result с версией проверенного provider; перед деплоем проверяйте совместимость нужных версий и окружения. [Pact JVM, consumer JUnit 5](https://docs.pact.io/implementation_guides/jvm/consumer/junit5), [provider JUnit 5](https://docs.pact.io/implementation_guides/jvm/provider/junit5).

## Q23. Как использовать `Spring Cloud Contract`?

```text
Spring Cloud Contract 4.3, Spring Boot 3.5. GET /api/users/123 должен вернуть JSON с id=123. Producer использует настоящий MVC-контроллер с подготовленными данными. Consumer имеет только test-репозиторий Maven и UserClient. Что нужно сгенерировать и как consumer узнает URL стаба версии 1.4.2?
```

Spring Cloud Contract 4.3 с Boot 3.5 генерирует provider-тесты и WireMock-стабы из одной спецификации Groovy или YAML. Producer собирает и публикует артефакт стабов. Само ожидание может предложить consumer. Типичный процесс:

1. провайдер описывает контракт – пару «запрос → ответ»;
2. плагин генерирует из контракта тест, который проверяет реальный контроллер провайдера;
3. тот же контракт публикуется как артефакт со стабами (WireMock), который потребитель скачивает и гоняет против своего клиента.

### 1. Определение контракта (Groovy DSL)

```groovy
// src/test/resources/contracts/shouldReturnUser.groovy
import org.springframework.cloud.contract.spec.Contract

Contract.make {
    request {
        method 'GET'
        url '/api/users/123'
    }
    response {
        status 200
        body(
            id: 123,
            name: "John Doe",
            email: "john@example.com"
        )
        headers {
            contentType(applicationJson())
        }
    }
}
```

### 2. Автоматически сгенерированный тест (Provider)

Плагин генерирует тест на основе контракта. Базовый тестовый класс настраивает доступ к настоящему MVC-контроллеру и подготавливает пользователя 123. Если сгенерированный тест сравнивает ответ с контрактом, смена типа `id` с числа на строку ломает проверку.

### 3. Stub на стороне Consumer

```java
@SpringBootTest
@AutoConfigureStubRunner(
    ids = "com.example:user-service:1.4.2:stubs",
    stubsMode = StubRunnerProperties.StubsMode.LOCAL)
class OrderServiceContractTest {

    @StubRunnerPort("user-service")
    private int stubPort;

    @Test
    void shouldGetUserFromStub() {
        var userClient = new UserClient("http://localhost:" + stubPort);
        User user = userClient.getUser(123L);

        assertEquals(123L, user.getId());
        assertEquals("John Doe", user.getName());
    }
}
```

В примере `LOCAL` ищет артефакт `com.example:user-service:1.4.2:stubs` в локальном Maven-репозитории. Для удалённого репозитория нужен `REMOTE` с его адресом. Pact фиксирует ожидания в тесте потребителя, а здесь ожидание зафиксировано в DSL и опубликовано производителем как стаб. В обоих подходах тест потребителя должен вызывать настоящий клиент. [Spring Cloud Contract 4.3, Stub Runner](https://docs.spring.io/spring-cloud-contract/reference/4.3/project-features-stubrunner/stub-runner-core.html), [вопросы по Spring Cloud](../frameworks/spring/spring-cloud-interview.md).

## Q24. Как тестировать микросервисы в изоляции?

```text
Регистрация пользователя должна пройти через реальный HTTP и сохранить строку PostgreSQL. Для e-mail запрещена отправка в сеть, но нужно увидеть адрес получателя. Разбор внешнего HTTP-протокола e-mail в этом тесте не требуется. Где провести границу компонента и что проверить?
```

Изолированно – значит проверять **один** сервис целиком, но без поднятия всей экосистемы. Реальной оставляют собственную инфраструктуру сервиса (его БД через `Testcontainers`), а соседние сервисы заменяют моками или контрактными стабами. Так тест остаётся быстрым и стабильным: падение соседнего сервиса или общего стенда на него не влияет.

### Component Testing -- тестирование одного сервиса

```java
@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = {
        "eureka.client.enabled=false",
        "spring.cloud.config.enabled=false"
    })
@Testcontainers
class UserServiceComponentTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @MockitoBean
    private EmailService emailService; // Мок внешнего сервиса

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldCreateUser() {
        when(emailService.sendWelcomeEmail(anyString()))
            .thenReturn(true);

        var request = new UserRequest("john@example.com", "secret");
        ResponseEntity<UserResponse> response = restTemplate
            .postForEntity("/api/users", request, UserResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertTrue(userRepository.findByEmail("john@example.com").isPresent());
        verify(emailService).sendWelcomeEmail("john@example.com");
    }
}
```

**Пирамида для микросервисов** – от быстрых и многочисленных к медленным и редким:

1. **Unit-тесты** – бизнес-логика без Spring; их большинство.
2. **Component tests** – один сервис + его БД, соседи замоканы; проверяют сервис целиком.
3. **Contract tests** – стыки между сервисами вместо дорогих интеграций (см. Q21–Q23).
4. **E2E** – реальная связка нескольких сервисов; только критичные пути, минимум штук, потому что медленны и хрупки.

## Q25. (!) Как тестировать `Kafka` с `Testcontainers`?

```text
Spring Kafka 3.3, Testcontainers 1.21.x. Созданы пустые order-events и order-events.DLT с одной партицией каждый. Producer использует StringSerializer и acks=all, заголовков типа нет. Новая группа читает с earliest. Listener ожидает OrderEvent, ошибки разбора направляются в DLT с исходными байтами и заголовками причины и позиции.
Для e-17 отправляем {"eventId":"e-17","orderId":17,"type":"CREATED","amount":100}, для bad-18 отправляем {bad-json. Строк обработки ещё нет. Как отличить подтверждение брокера от обработки e-17 и сбоя разбора bad-18?
```

`KafkaContainer` поднимает настоящий брокер в Docker, а `@ServiceConnection` предоставляет `KafkaConnectionDetails` для автонастройки адреса брокера. Дальше тест работает как обычное приложение: `KafkaTemplate` шлёт событие, реальный `@KafkaListener` его обрабатывает.

Главная тонкость - **асинхронность**. Между `send()` и обработкой консьюмером проходит время, поэтому проверять результат сразу нельзя. `Awaitility` может опрашивать наблюдаемый эффект до готовности или таймаута. Фиксированная задержка перед проверкой не подтверждает завершение обработки.

В конфигурации потребителя указываем тип события, поскольку строковый producer не передаёт Java-тип. В примере ключи строковые, `com.example.orders.OrderEvent` доступен listener. Свойства относятся к тестовому профилю Boot 3.5.

```properties
spring.kafka.producer.acks=all
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.ErrorHandlingDeserializer
spring.kafka.consumer.properties[spring.deserializer.value.delegate.class]=org.springframework.kafka.support.serializer.JsonDeserializer
spring.kafka.consumer.properties[spring.json.value.default.type]=com.example.orders.OrderEvent
spring.kafka.consumer.properties[spring.json.trusted.packages]=com.example.orders
```

У фабрики record-listener установлен следующий обработчик через `factory.setCommonErrorHandler(errorHandler(bytes))`. В метод errorHandler передаём отдельный шаблон публикации ошибок с `StringSerializer` для ключа и `ByteArraySerializer` для значения. Здесь обрабатываем сбой десериализации значения. Если туда же направляются ошибки бизнес-кода с объектом события, понадобится сериализатор и для этого типа.

```java
DefaultErrorHandler errorHandler(KafkaTemplate<String, byte[]> bytes) {
    var recoverer = new DeadLetterPublishingRecoverer(bytes,
        (record, error) -> new TopicPartition("order-events.DLT", 0));
    return new DefaultErrorHandler(recoverer, new FixedBackOff(0L, 0L));
}
```

```java
@SpringBootTest
@Testcontainers
class KafkaIntegrationTest {
    @Container
    @ServiceConnection
    static ConfluentKafkaContainer kafka = new ConfluentKafkaContainer(
        DockerImageName.parse("confluentinc/cp-kafka:7.5.0"));

    @Autowired
    KafkaTemplate<String, String> rawProducer;

    @Autowired
    ProcessedOrderRepository processedOrders;

    @Autowired
    DltReader dltReader;

    @Test
    void shouldProduceAndConsumeEvent() throws Exception {
        var sent = rawProducer.send("order-events", "e-17",
                """
                {"eventId":"e-17","orderId":17,"type":"CREATED","amount":100}
                """)
            .get(5, TimeUnit.SECONDS).getRecordMetadata();
        assertEquals("order-events", sent.topic());
        assertTrue(sent.offset() >= 0);

        await().atMost(Duration.ofSeconds(10)).untilAsserted(() ->
            assertTrue(processedOrders.existsByEventId("e-17")));
    }

    @Test
    void shouldRouteMalformedJsonToDlt() throws Exception {
        var sent = rawProducer.send("order-events", "bad-18", "{bad-json")
            .get(5, TimeUnit.SECONDS).getRecordMetadata();
        assertEquals("order-events", sent.topic());
        assertTrue(sent.offset() >= 0);

        ConsumerRecord<String, byte[]> dlt =
            dltReader.awaitKey("bad-18", Duration.ofSeconds(10));
        assertEquals("order-events.DLT", dlt.topic());
        assertEquals("bad-18", dlt.key());
        assertArrayEquals("{bad-json".getBytes(UTF_8), dlt.value());
        var h = dlt.headers();
        assertEquals(sent.topic(), new String(
            h.lastHeader(KafkaHeaders.DLT_ORIGINAL_TOPIC).value(), UTF_8));
        assertEquals(sent.partition(), ByteBuffer.wrap(
            h.lastHeader(KafkaHeaders.DLT_ORIGINAL_PARTITION).value()).getInt());
        assertEquals(sent.offset(), ByteBuffer.wrap(
            h.lastHeader(KafkaHeaders.DLT_ORIGINAL_OFFSET).value()).getLong());
        String trace = new String(
            h.lastHeader(KafkaHeaders.DLT_EXCEPTION_STACKTRACE).value(), UTF_8);
        assertTrue(trace.contains("DeserializationException"));
        assertTrue(trace.contains("JsonParseException"));
    }
}
```

`DltReader` здесь обозначает тестовую обёртку над независимым consumer с `StringDeserializer` и `ByteArrayDeserializer`. До отправки он назначает себе партицию 0 DLT через `assign` и устанавливает `seek(partition, 0L)`. Метод `awaitKey` опрашивает её до общего дедлайна. Для этого входа Jackson 2 сообщает `JsonParseException`. Проверка причины предполагает стандартный заголовок стека Spring Kafka. При иной политике заголовков запишите причину в recoverer и сопоставьте её с той же позицией. Один ключ в общем DLT не различает ошибки разбора и обработки.

Альтернатива без Docker с теми же настройками producer и отдельным топиком для проверки отправки:

```java
@SpringBootTest
@EmbeddedKafka(
    partitions = 1,
    topics = {"producer-probe"})
class EmbeddedKafkaTest {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Test
    void shouldSendMessage() throws Exception {
        var sent = kafkaTemplate.send("producer-probe", "test-message")
            .get(5, TimeUnit.SECONDS);
        assertEquals("producer-probe", sent.getRecordMetadata().topic());
        assertTrue(sent.getRecordMetadata().offset() >= 0);
    }
}
```

**Что выбрать.** `@EmbeddedKafka` – это in-JVM брокер: не нужен Docker, старт быстрее, удобно в CI без Docker. Но он не идентичен production-брокеру и может разойтись в поведении. `Testcontainers` гоняет настоящий образ Kafka – медленнее, зато достовернее. Эмпирическое правило: `@EmbeddedKafka` для быстрых тестов логики продюсера/консьюмера, `Testcontainers` – когда важна точность интеграции. Подробнее – в [вопросах по Kafka](../messaging/kafka-interview.md).

При `acks=all` успешное завершение отправки с назначенным offset подтверждает запись в пределах гарантий текущего набора синхронных реплик. На одном брокере это не проверяет репликацию между узлами. При `acks=0` future может вернуть имя топика с offset −1 без подтверждения брокера. Обработку доказывает отдельное чтение строки по `eventId`. Значение `null` в compacted topic может обозначать tombstone и не заменяет битый JSON. [Spring Kafka 3.3, ошибки и DLT](https://docs.spring.io/spring-kafka/reference/3.3/kafka/annotation-error-handling.html).

## Q26. Как тестировать асинхронные операции?

```text
Awaitility 4.x и Java 21. После создания заказа worker в другой транзакции должен создать уведомление ORDER_CREATED с тем же ID заказа. Есть и отдельный метод, который возвращает CompletableFuture. Состояние может появиться через 100 мс или 3 с. Проверяем первое появление уведомления и результат future. Как ограничить время ожидания каждого результата?
```

Проблема асинхронного теста: результат появляется не в момент вызова, а «когда-нибудь потом» – после обработки в другом потоке. Проверять сразу после вызова рано (данных ещё нет), а ставить фиксированный `Thread.sleep` плохо вдвойне: на медленной машине не дождётся (флак), на быстрой – впустую потратит время.

Правильный приём – **активное ожидание условия**: опрашивать систему до тех пор, пока ожидаемое не наступит, но не дольше таймаута.

### `Awaitility` -- стандарт для ожидания асинхронных результатов

`await().atMost(timeout).untilAsserted(...)` периодически выполняет блок assert'ов и считает тест успешным при первом прохождении; если за `atMost` условие не выполнилось – падает. Так тест завершается сразу по готовности, а не по таймеру.

```java
@SpringBootTest
class AsyncIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private PaymentService paymentService;

    @Test
    void shouldSendNotificationAsync() {
        // Act – создание заказа запускает асинхронную отправку
        Order order = orderService.createOrder(userId, productId, 1);

        // Assert – ждём, пока async-обработчик создаст уведомление
        await()
            .atMost(Duration.ofSeconds(10))
            .pollInterval(Duration.ofMillis(500))
            .untilAsserted(() -> {
                List<Notification> notifications =
                    notificationRepository.findByOrderId(order.getId());
                assertTrue(notifications.stream().anyMatch(n ->
                    "ORDER_CREATED".equals(n.getType())));
            });
    }

    @Test
    void shouldCompleteCompletableFuture() throws Exception {
        CompletableFuture<PaymentResult> future =
            paymentService.processAsync(orderId, card);

        PaymentResult result = future.get(5, TimeUnit.SECONDS);

        assertEquals(PaymentStatus.SUCCESS, result.getStatus());
    }
}
```

Следующая попытка worker может записать дубль уже после успешной проверки. Условие проверяет конкретный ID, результат должен быть виден из новой транзакции. Если нужна гарантия «ровно один эффект для двух доставок», сначала подтвердите обработку обеих доставок, затем проверяйте счётчик (Q27). `get(timeout)` ограничивает ожидание вызывающего потока, а задача может продолжить выполнение. Обычный JUnit `assertTimeout` измеряет время после возврата вызова и не прерывает зависший `get()`. [Awaitility, usage](https://github.com/awaitility/awaitility/wiki/Usage), [Java 21, Future.get](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Future.html#get(long,java.util.concurrent.TimeUnit)).

## Q27. Как тестировать `message-driven` архитектуру?

```text
Брокер может повторно доставить OrderCreated с eventId=e-17. Обработчик создаёт запись начисления; повтор не должен создавать вторую. Как распределить проверки producer, consumer, сквозной доставки и дубля? Как установить, что обе доставки действительно состоялись?
```

В message-driven системе продюсер и консьюмер развязаны через брокер и не вызывают друг друга напрямую. Поэтому их тестируют по отдельности – продюсера и консьюмера – и лишь часть сценариев гоняют сквозь реальный брокер. Отдельно проверяют то, что свойственно именно очередям: идемпотентность (дубль сообщения) и обработку «ядовитых» сообщений (DLQ).

### Стратегия тестирования

```mermaid
graph LR
    P["OrderCreated e-17"] --> B["Брокер"]
    B -->|"первая доставка e-17"| C["Consumer"]
    B -->|"повторная доставка e-17"| C
    C --> D["Реестр начислений"]
```

```mermaid
graph LR
    subgraph "Producer Test"
        P[Producer] -- "отправляет" --> T1[Topic]
        T1 -- "проверяем" --> ASSERT1[Assert: сообщение<br/>отправлено]
    end

    subgraph "Consumer Test"
        T2[Topic] -- "подаём" --> C[Consumer]
        C -- "обрабатывает" --> DB[(DB)]
        DB -- "проверяем" --> ASSERT2[Assert: данные<br/>сохранены]
    end

    subgraph "E2E Test"
        P2[Producer] --> T3[Topic] --> C2[Consumer] --> DB2[(DB)]
    end
```

1. **Тест продюсера**: отправляем сообщение, проверяем, что оно попало в топик
2. **Тест консьюмера**: кладём сообщение в топик, проверяем обработку (данные в БД, вызов сервиса)
3. **E2E**: полная цепочка через реальный брокер
4. **Тест идемпотентности**: отправляем одно сообщение дважды, проверяем, что обработано один раз
5. **Тест DLQ**: отправляем невалидное сообщение, проверяем, что попало в dead letter queue

Пример для дубля: публикуем две записи с одним `eventId` и разными offset. Дожидаемся сигнала, что обработчик завершил обе доставки (или группа продвинула подтверждённый offset за обе записи при коммите эффекта до ack). Затем проверяем, что у `e-17` одна проводка. Проверка «увидели одну проводку» сразу после первой доставки ничего не говорит о второй.

## Q28. Как организовать интеграционные тесты в `CI/CD`?

```text
Gradle 8.14, JUnit 5, GitHub Actions. Unit занимает 2 мин, DB 8 мин, contract 3 мин, E2E 15 мин. Ошибка unit должна исключить запуск остальных проверок. DB и contract не используют результаты друг друга и не должны ждать друг друга. Для E2E нужны обе проверки. Доступны два свободных runner, для DB есть Docker. Как разделить задачи и задать зависимости?
```

Ключевая идея - **fail fast**: дешёвые и быстрые тесты идут первыми, и пайплайн обрывается на первом же провале, не тратя время на дорогие стадии. Вариант для этого сценария: сначала unit, затем независимые проверки контракта и БД по зависимостям, после обязательных проверок дорогой E2E. Порядок интеграционных и контрактных стадий зависит от их стоимости и входных артефактов.

### Разделение тестов по стадиям

```mermaid
graph LR
    subgraph tasks["Состав проверок и длительность"]
        U["Unit 2 мин"]
        I["DB 8 мин"]
        C["Contract 3 мин"]
        E["E2E 15 мин"]
    end
```

```mermaid
graph LR
    U["Unit"] --> D["DB"]
    U --> C["Contract"]
    D --> E["E2E"]
    C --> E
```

### Gradle конфигурация

```groovy
// build.gradle: sourceSets.integrationTest уже объявлен;
// unit-задача не включает этот source set.
tasks.register('integrationTest', Test) {
    description = 'Runs integration tests'
    group = 'verification'

    testClassesDirs = sourceSets.integrationTest.output.classesDirs
    classpath = sourceSets.integrationTest.runtimeClasspath

    useJUnitPlatform {
        includeTags 'integration'
    }

    shouldRunAfter test
}

check.dependsOn integrationTest
```

### GitHub Actions

В проекте настроены Gradle Wrapper, Java 21 и отдельные задачи `contractTest` и `e2eTest`. Каждый job получает свой checkout. В примере runner предоставляет JDK 21 по переменной `JAVA_HOME_21_X64`.

```yaml
name: Integration Tests
on: [push, pull_request]
jobs:
  unit:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: JAVA_HOME="$JAVA_HOME_21_X64" ./gradlew test
  db:
    needs: unit
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: JAVA_HOME="$JAVA_HOME_21_X64" ./gradlew integrationTest
  contract:
    needs: unit
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: JAVA_HOME="$JAVA_HOME_21_X64" ./gradlew contractTest
  e2e:
    needs: [db, contract]
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: JAVA_HOME="$JAVA_HOME_21_X64" ./gradlew e2eTest
```

При падении unit GitHub Actions пропускает DB и contract, а вслед за ними E2E. Если падает только contract, уже запущенная DB может завершиться. E2E не стартует. При успехе без накладных расходов путь через DB занимает 2 + 8 + 15 = 25 минут. Testcontainers запускает зависимости в DB job через доступный Docker API. [GitHub Actions, needs](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax#jobsjob_idneeds)

`shouldRunAfter test` задаёт предпочтительный порядок при совместном запуске, но не добавляет зависимость и не запускает `test` из `./gradlew integrationTest`. Для обязательного раннего gate задайте зависимость jobs (например `needs: unit`) либо отдельный последовательный шаг в CI. Проверяйте доступность Docker на выбранном runner. [Gradle 8.14, task ordering](https://docs.gradle.org/8.14.3/userguide/controlling_task_execution.html#sec:ordering_tasks).

## Q29. Как ускорить интеграционные тесты?

```text
В одном прогоне 40 классов в одной JVM Spring TestContext зарегистрировал 36 промахов кеша. Общее число обращений к этому кешу за прогон, включая попадания и промахи, неизвестно. Контейнеры стартовали 20 раз. Классы отличаются настройками и наборами подмен, хотя часть тестов проверяет только MVC. Как найти основной расход и сократить его, сохранив границы проверок?
```

Число классов не задаёт число обращений к кешу. Доля промахов за прогон равна `miss / (hit + miss)` для одного кеша в этой JVM. При отсутствии обращений наблюдений нет. Ноль при положительном знаменателе означает, что все обращения попали в кеш.

Два возможных источника задержек – пересоздание `ApplicationContext` и повторный старт контейнеров. Поэтому самые крупные выигрыши дают приёмы, которые делают и то и другое **один раз**.

### 1. Переиспользование `ApplicationContext`

Spring TestContext держит кеш в процессе JVM. Совпадение ключа конфигурации, включая профили, свойства, dynamic property methods и bean overrides, даёт cache hit. Другой fork кеш не разделяет. `@DirtiesContext` удаляет контекст из кеша, а при заполнении работает вытеснение LRU (размер по умолчанию 32). Включите DEBUG для `org.springframework.test.context.cache`, чтобы подтвердить эффект. [Spring Framework 6.2, context cache](https://docs.spring.io/spring-framework/reference/6.2/testing/testcontext-framework/ctx-management/caching.html).

### 2. Singleton-контейнеры

```java
// Один контейнер на все тесты (см. Q12)
public abstract class AbstractIntegrationTest {
    static final PostgreSQLContainer<?> POSTGRES;
    static {
        POSTGRES = new PostgreSQLContainer<>("postgres:16");
        POSTGRES.start();
    }
}
```

### 3. Parallel execution

```properties
# junit-platform.properties
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=concurrent
junit.jupiter.execution.parallel.mode.classes.default=concurrent
```

### 4. Test slices вместо `@SpringBootTest`

Используйте `@WebMvcTest`, `@DataJpaTest` где возможно -- они поднимают меньше бинов.

### 5. Lazy initialization в тестовом профиле

```yaml
# application-test.yml
spring:
  main:
    lazy-initialization: true
```

### Метрики

Сравнивайте время всего набора, число cache hit/miss и длительность подготовки контейнеров на одинаковом runner. Lazy initialization может перенести ошибку сборки бина на первый вызов, поэтому для теста старта приложения оставьте eager initialization. Включайте параллельность после проверки изоляции и доступных CPU, памяти и подключений.

## Q30. Как организовать параллельное выполнение тестов?

```text
JUnit Jupiter 5.x должен параллельно выполнять классы, но последовательно методы внутри класса. Два класса используют одну схему PostgreSQL и сейчас очищают таблицу целиком в @AfterEach. Что изменить в настройках и в работе с данными, чтобы классы не удаляли чужие строки?
```

Параллелизм ускоряет прогон, но безопасен только при одном условии: тесты не делят изменяемое состояние. Поэтому задача из двух частей – включить параллельность в JUnit 5 и обеспечить изоляцию данных, чтобы тесты не мешали друг другу в общей БД.

### JUnit 5 параллельность

JUnit 5 управляет параллелизмом через `junit-platform.properties`: `parallel.enabled=true` включает его, а `classes.default=concurrent` гоняет классы одновременно. Стратегия `fixed` с `parallelism=N` задаёт целевой параллелизм. Если нужен предел числа потоков пула, в JUnit Jupiter 5.13 задайте также `junit.jupiter.execution.parallel.config.fixed.max-pool-size`. [JUnit 5.13.4, parallel execution](https://docs.junit.org/5.13.4/user-guide/#writing-tests-parallel-execution).

```properties
# src/test/resources/junit-platform.properties
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=same_thread
junit.jupiter.execution.parallel.mode.classes.default=concurrent
junit.jupiter.execution.parallel.config.strategy=fixed
junit.jupiter.execution.parallel.config.fixed.parallelism=4
```

### Изоляция данных при параллельности

```java
@SpringBootTest
class ParallelSafeTest extends AbstractIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldIsolateData() {
        // Уникальные данные для каждого теста
        String uniqueEmail = "user-" + UUID.randomUUID() + "@test.com";
        User user = userRepository.save(new User(uniqueEmail));
        try {
            User found = userRepository.findByEmail(uniqueEmail).orElseThrow();
            assertEquals(uniqueEmail, found.getEmail());
        } finally {
            userRepository.deleteById(user.getId());
        }
    }
}
```

Главное правило: тесты при параллельном выполнении не должны зависеть от общего состояния. Каждый тест создаёт свои данные с уникальными идентификаторами.

Параллельный запуск классов с JUnit-расширением Testcontainers выходит за пределы документированной поддержки расширения. Для примера с параллельными классами используйте вручную управляемый singleton из Q12 или другой ресурс с подходящим жизненным циклом. Для общей таблицы ограничивайте и чтение, и очистку ключами теста. `@ResourceLock` помогает сериализовать конкретный общий ресурс внутри запуска JUnit, но не синхронизирует отдельные JVM. [Testcontainers, JUnit 5](https://java.testcontainers.org/test_framework_integration/junit_5/).

## Q31. (!) Как бороться с flaky-тестами?

```text
Дата окончания подписки вычисляется как LocalDate.now(clock).plusMonths(1) в UTC. Контрольные даты активации 15 и 31 января 2026 года. Тест ждёт 200 мс перед проверкой уведомления, использует сегодняшний день и фиксированный порт. В CI ошибки появляются на медленных раннерах и в начале суток. Как отдельно убрать каждый источник нестабильности?
```

**Flaky-тест** – тест, который то проходит, то падает на одном и том же коде. Он опаснее честно красного: команда привыкает «перезапустить, авось позеленеет», и в итоге перестаёт верить CI вообще. Почти всегда корень – недетерминизм: общее состояние, зависимость от времени или порядка, гонки. Лечение – не «перезапускать», а убирать сам источник недетерминизма.

Основные причины и решения:

| Причина | Решение |
|---------|---------|
| Зависимость от порядка выполнения | Изоляция данных, очистка в `@AfterEach` |
| Поздняя готовность зависимости | Дождаться readiness с конечным дедлайном и снять диагностику при таймауте |
| Зависимость от времени | Инжектить `Clock`, мокировать время |
| Порт уже занят | `RANDOM_PORT`, динамические порты |
| Shared state | Уникальные данные (UUID), отдельные схемы |
| Гонка в тестовых данных | Изолировать состояние или синхронизировать доступ. Для легитимной асинхронности ждать наблюдаемый эффект |

```java
@SpringBootTest
class StableTest {

    @Autowired
    private SubscriptionService subscriptionService;

    @TestBean
    private Clock clock;

    static Clock clock() {
        return Clock.fixed(Instant.parse("2026-01-15T10:00:00Z"), ZoneOffset.UTC);
    }

    @Test
    void shouldNotDependOnCurrentTime() {
        Subscription sub = subscriptionService.create(userId);

        // Всегда одинаковый результат
        assertEquals(LocalDate.of(2026, 2, 15),
            sub.getExpiresAt());
    }
}
```

Для активации 31 января подставьте `2026-01-31T10:00:00Z` в фабрику часов и ожидайте `2026-02-28`. Метод `plusMonths` выбирает последний допустимый день, если в целевом месяце исходного числа нет. Для 15 января результат 15 февраля, поэтому формула «всегда конец следующего месяца» неверна.

Сохраняйте историю исходов теста на одинаковой версии, длительности, seed и диагностические логи. Повтор помогает воспроизвести сбой, а проход при повторе не устраняет исходную причину. В примере Framework 6.2 `@TestBean` подставляет фиксированные часы приложения. [Spring Framework 6.2, @TestBean](https://docs.spring.io/spring-framework/reference/6.2/testing/annotations/integration-spring/annotation-testbean.html).

## Q32. Что такое Test Fixtures и как их организовать?

```text
Методы одного класса последовательно проверяют пользователей REGULAR и PREMIUM. У них девять одинаковых полей, но разные email и тарифы. PostgreSQL должен стартовать ровно один раз на класс. Каждый тест сохраняет свои строки. В месте создания пользователя должны быть видны только различия, включая оба тарифа, без повторения общих полей. Как организовать фикстуры?
```

**Test Fixtures** – заранее подготовленное окружение и данные, на которых выполняется тест. Чем больше тестов, тем важнее их организация: если каждый тест собирает объекты руками, любое изменение модели ломает десятки тестов сразу. Цель фикстур – собрать создание тестовых данных в одном месте и сделать его читаемым.

### Паттерны

Два классических способа убрать дублирование при создании объектов:

```java
// 1. Builder – гибкое создание тестовых объектов
class TestUserBuilder {
    private String email = "default@test.com";
    private String name = "Test User";
    private UserType type = UserType.REGULAR;

    public TestUserBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public TestUserBuilder premium() {
        this.type = UserType.PREMIUM;
        return this;
    }

    public User build() {
        return new User(email, name, type);
    }
}

// 2. Object Mother – фабрика типовых объектов
class TestData {
    public static User regularUser(String email) {
        return new TestUserBuilder().withEmail(email).build();
    }

    public static User premiumUser(String email) {
        return new TestUserBuilder()
            .withEmail(email)
            .premium()
            .build();
    }

    public static Order paidOrder(User user) {
        return new Order(user, BigDecimal.valueOf(100),
            OrderStatus.PAID);
    }
}

// В классе теста с изолированными строками и товаром ценой 100
@Test
void shouldKeepRegularPrice() {
    User user = userRepository.save(TestData.regularUser(
        "regular-" + UUID.randomUUID() + "@example.test"));
    Order order = orderService.create(user.getId(), productId);
    assertEquals(0, BigDecimal.valueOf(100).compareTo(order.getTotal()));
}

@Test
void shouldApplyPremiumDiscount() {
    User user = userRepository.save(TestData.premiumUser(
        "premium-" + UUID.randomUUID() + "@example.test"));
    Order order = orderService.create(user.getId(), productId);
    assertEquals(0, BigDecimal.valueOf(85).compareTo(order.getTotal()));
}
```

### Где что готовить

Распределение по жизненному циклу – главный принцип: дорогое делаем один раз, изолирующее – на каждый тест.

- `@BeforeAll` – дорогая инициализация один раз на класс (запуск контейнеров);
- `@BeforeEach` – то, что нужно изолировать между тестами: seed данных, очистка;
- базовый класс (`AbstractIntegrationTest`) – общие контейнеры и конфигурация для всех наследников;
- `@Sql` – декларативная загрузка SQL-данных под конкретный тест.

Для последовательных методов используйте одно статическое поле `@Container` под управлением `@Testcontainers`. Отдельный контейнер на метод изолирует данные, но нарушает ограничение на число стартов. В сокращённом Builder из общих полей показано только имя. Builder позволяет явно переопределить существенные для теста поля, Object Mother задаёт типовые комбинации. В интеграционном тесте transient-объект сначала сохраняют, чтобы получить ID. Отдельно удаляют строки теста или откатывают подходящую тестовую транзакцию.

## Q33. Как тестировать кеширование?

```text
Spring Boot 3.5, Redis 7, кеш products, стандартный строковый ключ products::42. Только тест меняет данные. В начале ключа нет, в БД цена 100. Дважды читаем товар 42 через прокси, меняем цену на 200 и после коммита читаем ещё раз. Обновление должно инвалидировать ключ. Обновление синхронное, других причин удаления ключа нет. В этом сценарии TTL отключён, доступен spy реального репозитория.
В отдельном прогоне без обновлений TTL равен 2 с. Ключ может исчезнуть только по истечении срока. Дедлайн проверки 5 с. Как подтвердить загрузку, попадание, инвалидацию и истечение срока?
```

Проверяйте возвращаемое значение и обращения к источнику по одному ключу. Одинаковые ответы сами по себе не позволяют различить попадание в кеш и два чтения из БД. Для проверки всей связки с Redis нужен эффективный `RedisCacheManager`, вызов сервиса через Spring proxy и чистый ключ на старте. Предполагается, что конфигурация приложения включает кэширование, а сериализатор Redis умеет записать и прочитать возвращаемый Product.

```java
@SpringBootTest(properties = "spring.cache.type=redis")
@Testcontainers
class CacheIntegrationTest extends AbstractIntegrationTest {

    @Container
    @ServiceConnection(name = "redis")
    static GenericContainer<?> redis =
        new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    @Autowired
    private ProductService productService;

    @MockitoSpyBean
    private ProductRepository productRepository;

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    StringRedisTemplate redisKeys;

    private final Long productId = 42L;

    @BeforeEach
    void prepareProduct() {
        // Фикстура с ID 42 и ценой 100 уже зафиксирована для каждого метода.
        cacheManager.getCache("products").evict(productId);
        clearInvocations(productRepository);
    }

    @AfterEach
    void cleanup() {
        cacheManager.getCache("products").evict(productId);
        // Строку 42 удаляет SQL-фикстура после каждого метода.
    }

    @Test
    void shouldCacheProductLookup() {

        // Первый вызов – идёт в БД
        Product first = productService.findById(productId);
        verify(productRepository, times(1)).findById(productId);

        // Второй вызов – из кеша, БД не вызывается
        Product second = productService.findById(productId);
        verify(productRepository, times(1)).findById(productId); // всё ещё 1

        assertEquals(first.getName(), second.getName());
    }

    @Test
    void shouldEvictCacheOnUpdate() {

        String key = "products::" + productId;
        assertEquals(0, BigDecimal.valueOf(100).compareTo(
            productService.findById(productId).getPrice()));
        assertEquals(0, BigDecimal.valueOf(100).compareTo(
            productService.findById(productId).getPrice()));
        verify(productRepository, times(1)).findById(productId);
        assertTrue(redisKeys.hasKey(key));
        assertEquals(-1L, redisKeys.getExpire(key, TimeUnit.MILLISECONDS).longValue());
        productService.updatePrice(productId, BigDecimal.valueOf(200));
        assertFalse(redisKeys.hasKey(key));
        // Метод обновления сам может читать репозиторий.
        clearInvocations(productRepository);

        // Следующий вызов снова идёт в БД
        Product updated = productService.findById(productId);
        verify(productRepository, times(1)).findById(productId);
        assertEquals(0, new BigDecimal("200").compareTo(updated.getPrice()));
    }
}
```

Метод обновления завершает транзакцию и синхронную инвалидацию до возврата. Если оставить короткий TTL, ключ может исчезнуть сам и тест ошибочно примет это за результат обновления. Spy считает вызовы метода репозитория. Для подсчёта физических запросов нужна отдельная запись SQL на уровне JDBC.

В отдельном контексте Boot с автонастроенным RedisCacheManager задайте `spring.cache.redis.time-to-live=2s`. Используйте ту же чистую фикстуру. Во время ожидания проверяйте ключ напрямую, чтобы не заполнить кеш заново.

```java
@Test
void expiresWithoutUpdate() {
    String key = "products::42";
    productService.findById(42L);
    assertTrue(redisKeys.hasKey(key));
    long ttl = redisKeys.getExpire(key, TimeUnit.MILLISECONDS);
    assertTrue(ttl > 0 && ttl <= 2000);
    await().atMost(Duration.ofSeconds(5)).untilAsserted(() ->
        assertFalse(redisKeys.hasKey(key)));
}
```

По умолчанию RedisCacheConfiguration не ограничивает срок. Фиксированный Java `Clock` не управляет временем Redis. [Spring Data Redis 3.5, TTL](https://docs.spring.io/spring-data/redis/reference/3.5/redis/redis-cache.html).

## Q34. Что такое `Smoke Testing` после деплоя?

```text
После выкладки версии v18 адрес https://staging.example.test на время проверки закреплён за одной новой репликой. Общий дедлайн 15 с. При провале продвижение запрещено. Нужен быстрый сигнал по readiness и одному безопасному прикладному GET, который должен ответить 200 и сообщить версию. Как проверить именно развёрнутый экземпляр и что делать при провале?
```

**Smoke test после выкладки** обращается к развёрнутой сборке в целевом окружении. Он проверяет несколько критичных признаков, например readiness и безопасный прикладной GET. Наличие БД в проверке зависит от состава readiness-группы и поведения маршрута. Локальный `@SpringBootTest(RANDOM_PORT)` полезен как предварительная проверка сборки, но обслуживается другим процессом и не проверяет целевой ingress или окружение.

```java
@Timeout(value = 15, unit = TimeUnit.SECONDS)
@Tag("smoke")
class DeploymentSmokeTest {
    @Test
    void deployedVersionServesTraffic() {
        String target = Objects.requireNonNull(System.getenv("SMOKE_BASE_URL"));
        String version = Objects.requireNonNull(System.getenv("EXPECTED_VERSION"));

        given().baseUri(target)
            .when().get("/actuator/health/readiness")
            .then().statusCode(200).body("status", equalTo("UP"));

        // Прикладной безопасный маршрут из контракта этого сервиса.
        given().baseUri(target)
            .when().get("/api/version")
            .then().statusCode(200).body("version", equalTo(version));
    }
}
```

Установите в HTTP-клиенте таймауты подключения и чтения, например по 2 с. На уровне CI ограничьте запуск теста общим дедлайном 15 с с принудительной остановкой процесса. Аннотация JUnit сама по себе не гарантирует прерывание сетевого ввода. При ошибке или истечении срока остановите продвижение и сообщите дежурному. На общем ingress две проверки могли бы попасть на разные реплики. Тогда результат говорит только о маршруте. Подробнее о стратегиях деплоя в [вопросах по стратегиям деплоя](../cicd/deployment-strategies-interview.md).

## Q35. (!) Какие best practices для интеграционного тестирования?

```text
Приложение принимает POST, вычисляет скидку и сохраняет через PostgreSQL-специфичный SQL. Расчёт уже покрыт unit-тестами; баг произошёл при коммите реального HTTP-запроса. Как выбрать границу интеграционной проверки, данные и способ очистки?
```

Большинство правил сводятся к двум целям: тесты должны быть **достоверными** (ловить настоящие баги) и **быстрыми** (давать обратную связь, а не тормозить разработку).

### 1. Проверяйте поведение на нужном движке БД

Реальная БД ловит реальные баги. `H2` расходится с `PostgreSQL` в поведении SQL и операторов `jsonb` - тест на `H2` может зеленеть там, где прод падает.

### 2. Выбирайте границы транзакции по сценарию

Откат полезен для изоляции JPA-среза. Проверка коммита HTTP-запроса должна наблюдать эффект отдельно от тестового потока. См. Q15 и Q17.

### 3. Изолируйте тесты

Каждый тест должен работать независимо. Очищайте данные в `@AfterEach` или используйте уникальные данные.

### 4. Согласуйте конфигурацию подмен бинов

Разные наборы подмен могут формировать разные ключи кеша. Если две проверки требуют одинакового контекста, согласуйте подмены, профили и свойства. См. Q19 и Q29.

### 5. Используйте test slices

`@WebMvcTest`, `@DataJpaTest` быстрее `@SpringBootTest`. Используйте полный контекст только когда нужен.

### 6. Организуйте тесты по уровням

```
src/test/java/          – unit-тесты
src/integrationTest/    – интеграционные тесты
```

### 7. Не дублируйте unit-покрытие

Интеграционные тесты проверяют **взаимодействие** (SQL, контракты, конфигурацию), а не ветвления бизнес-логики. Все варианты алгоритма гоняйте дешёвыми unit-тестами, а в интеграционных оставляйте показательные сквозные пути и ошибки, которые проявляются на границе, например нарушение ограничения после flush.

### 8. Мониторьте flaky-тесты

Нестабильные тесты подрывают доверие к CI. Чините или удаляйте.

### 9. Быстрая обратная связь

Разделяйте тесты по скорости: fast (unit) запускаются на каждый коммит, slow (integration) -- на PR.

### 10. Читаемость: `Given-When-Then`

```java
@Test
void shouldRejectOrderForBlockedUser() {
    // Given
    User blockedUser = userRepository.save(
        TestData.blockedUser());

    // When / Then
    assertThrows(UserBlockedException.class, () ->
        orderService.createOrder(blockedUser.getId(), productId));
}
```

Подробнее о стратегиях тестирования -- в [вопросах по стратегиям тестирования](test-strategies-interview.md).

Для сбоя из условия полезен тест POST через реальный порт с отдельным чтением PostgreSQL после ответа. Подготовьте уникальный ключ заказа, проверьте ожидаемый результат коммита в БД и удаляйте по этому ключу. Матрицу граничных скидок продолжает проверять быстрый unit-набор.

## Q36. (!) Как использовать `@DataJpaTest` для тестирования репозиториев?

```text
Spring Boot 4.1 (те же условия замены в 3.5), @DataJpaTest, H2 на classpath, автонастроенный DataSource с PostgreSQL Testcontainers URL из @DynamicPropertySource. replace явно не задан. Нужно записать Alice и прочитать её репозиторием; при этом важно проверить SQL, а не только состояние persistence context. Что произойдёт с БД, контекстом и транзакцией?
```

`@DataJpaTest` - test slice для слоя персистентности: он поднимает `EntityManager`, репозитории Spring Data и применимую автоконфигурацию миграций Flyway/Liquibase, если она есть в проекте; обычные контроллеры и сервисы не загружаются. Каждый тест по умолчанию выполняется в транзакции с rollback. `flush` отправляет SQL, `clear` отсоединяет сущности из persistence context, а проверка реального коммита требует отдельной транзакционной границы (Q17). [Spring Boot 4.1.1, `@DataJpaTest`](https://docs.spring.io/spring-boot/4.1/api/java/org/springframework/boot/data/jpa/test/autoconfigure/DataJpaTest.html); [test slices](https://docs.spring.io/spring-boot/appendix/test-auto-configuration/slices.html).

```java
@DataJpaTest
@Testcontainers
class UserRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;  // обёртка над EntityManager для тестов

    @Test
    void shouldFindUserByEmail() {
        // Given
        User user = new User("alice@example.com", "Alice");
        entityManager.persistAndFlush(user);   // отправляем накопленный SQL
        entityManager.clear();                 // очищаем first-level cache

        // When
        Optional<User> found = userRepository.findByEmail("alice@example.com");

        // Then
        assertThat(found).isPresent()
            .get()
            .extracting(User::getName)
            .isEqualTo("Alice");
    }

    @Test
    void shouldReturnEmptyWhenUserNotFound() {
        Optional<User> found = userRepository.findByEmail("nonexistent@example.com");
        assertThat(found).isEmpty();
    }

    @Test
    void shouldFindAllActiveUsers() {
        // Given
        entityManager.persist(new User("alice@example.com", "Alice", true));
        entityManager.persist(new User("bob@example.com", "Bob", false));
        entityManager.flush();

        // When
        List<User> activeUsers = userRepository.findAllByActiveTrue();

        // Then
        assertThat(activeUsers).hasSize(1)
            .extracting(User::getEmail)
            .containsExactly("alice@example.com");
    }
}
```

### Отличие `@DataJpaTest` от других слайсов

| Слайс | Загружает | Не загружает |
|-------|-----------|-------------|
| `@DataJpaTest` | JPA, репозитории, EntityManager, Flyway | Контроллеры, сервисы, `@Service` бины |
| `@WebMvcTest` | MVC контроллеры, `@ControllerAdvice`, Security | Сервисы, репозитории, БД |
| `@JsonTest` | Jackson ObjectMapper, `@JsonComponent` | Контроллеры, сервисы, репозитории |
| `@SpringBootTest` | Весь контекст | – |

**Проверьте, какой `DataSource` запущен.** В Spring Boot 3.5/4.1 `replace = NON_TEST` задан по умолчанию: автонастроенный Testcontainers `DataSource` с URL из `@DynamicPropertySource` не подменяется embedded-БД. Для явного запрета замены в другой конфигурации можно поставить `replace = NONE`. `entityManager.clear()` в примере убирает управляемые сущности из first-level cache перед повторным чтением; это помогает проверять фактический запрос, но не заменяет проверку SQL и состояния БД. [Spring Boot 3.5, `Replace.NON_TEST`](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/autoconfigure/jdbc/AutoConfigureTestDatabase.Replace.html).

## Q37. Как тестировать JSON-сериализацию с `@JsonTest`?

```text
Spring Boot 3.5, Jackson 2. По API id числовой, createdAt имеет формат yyyy-MM-dd'T'HH:mm:ss, internalField отсутствует, а customerName при null остаётся явным JSON null. Как проверить сериализацию и обратный разбор без запуска MVC?
```

`@JsonTest` поднимает только конфигурацию маппинга JSON (Jackson, или Gson/JSON-B) - без web-слоя, сервисов и БД. Зачем отдельный слайс: формат ответа API часто важен сам по себе (имена полей, формат дат, какие поля скрыты), и проверять его через полный `@WebMvcTest` избыточно. Для Jackson в Boot 3.5 доступен `JacksonTester`, который сериализует и десериализует объект и сверяет результат по JSON-path.

```java
@JsonTest
class OrderDtoJsonTest {

    record OrderDto(long id, @JsonInclude(JsonInclude.Include.ALWAYS) String customerName,
                    BigDecimal amount, OrderStatus status,
                    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime createdAt,
                    @JsonIgnore String internalField) {}

    enum OrderStatus { PENDING }

    @Autowired
    private JacksonTester<OrderDto> json;

    @Test
    void shouldSerializeOrderDto() throws Exception {
        OrderDto order = new OrderDto(
            1L,
            "Alice",
            BigDecimal.valueOf(99.99),
            OrderStatus.PENDING,
            LocalDateTime.of(2026, 4, 13, 12, 0),
            "internal"
        );

        // Сериализация в JSON
        JsonContent<OrderDto> result = json.write(order);

        assertThat(result).extractingJsonPathNumberValue("$.id").isEqualTo(1);
        assertThat(result).extractingJsonPathStringValue("$.customerName").isEqualTo("Alice");
        assertThat(result).extractingJsonPathNumberValue("$.amount").isEqualTo(99.99);
        assertThat(result).extractingJsonPathStringValue("$.status").isEqualTo("PENDING");
        // Проверяем формат даты
        assertThat(result).extractingJsonPathStringValue("$.createdAt")
            .isEqualTo("2026-04-13T12:00:00");
        // Убеждаемся, что поле отсутствует (игнорируется)
        assertThat(result).doesNotHaveJsonPath("$.internalField");
    }

    @Test
    void shouldDeserializeOrderDto() throws Exception {
        String json = """
            {
              "id": 1,
              "customerName": "Alice",
              "amount": 99.99,
              "status": "PENDING",
              "createdAt": "2026-04-13T12:34:56"
            }
            """;

        // Десериализация из JSON
        ObjectContent<OrderDto> result = this.json.parse(json);

        assertThat(result.getObject()).isEqualTo(
            new OrderDto(1L, "Alice", new BigDecimal("99.99"), OrderStatus.PENDING,
                LocalDateTime.of(2026, 4, 13, 12, 34, 56), null));
    }

    @Test
    void shouldHandleNullFields() throws Exception {
        OrderDto order = new OrderDto(1L, null, null, OrderStatus.PENDING, null, null);
        JsonContent<OrderDto> result = json.write(order);

        // Контракт требует сохранить customerName при null.
        assertThat(result).hasJsonPath("$.customerName");
        assertThat(result).doesNotHaveJsonPathValue("$.customerName");
        // или исключаются при @JsonInclude(NON_NULL)
    }
}
```

**Что обычно проверяют:** точные имена полей контракта, формат даты/времени, что внутренние поля не утекают наружу (`doesNotHaveJsonPath`), и поведение при `null` (включается поле или скрывается через `@JsonInclude(NON_NULL)`). Это ловит случайные breaking changes в контракте API задолго до интеграционных тестов.

У `hasJsonPathStringValue` и `hasJsonPathNumberValue` аргументы после выражения форматируют путь. Для сравнения самого значения используйте `extractingJsonPathStringValue` / `extractingJsonPathNumberValue`. Наличие пути с `null` и отсутствие пути требуют разных проверок. [Spring Boot 3.5, JsonContentAssert](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/json/JsonContentAssert.html).

## Q38. (!) Как использовать `RestAssured` для интеграционных API-тестов?

```text
REST Assured 5.x, Spring Boot 3.5. Два параллельных класса используют разные контексты с отдельными PostgreSQL и серверами на случайных портах. Методы внутри класса выполняются последовательно. POST /api/v1/orders с productId=42 и quantity=2 должен вернуть 201, Location и JSON со статусом PENDING. Товар уже подготовлен. Как привязать запросы к своим серверам и какие свойства ответа проверить?
```

`REST Assured` – библиотека для тестирования REST API с выразительным DSL в стиле `given-when-then` (задаём запрос → шлём → проверяем ответ). Ключевое отличие от `MockMvc`: запросы идут по **настоящей** сети к поднятому серверу (`RANDOM_PORT`), поэтому проходят весь стек – фильтры, сервлеты, сериализацию, реальные HTTP-статусы. Это делает её естественным выбором для E2E-тестов API.

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = "fixture.suite=orders-a")
@Import(OrderApiRestAssuredTest.Database.class)
class OrderApiRestAssuredTest {

    @LocalServerPort
    private int port;

    @TestConfiguration(proxyBeanMethods = false)
    static class Database {
        @Bean
        @ServiceConnection
        PostgreSQLContainer<?> postgres() {
            return new PostgreSQLContainer<>("postgres:16-alpine");
        }
    }

    private RequestSpecification request() {
        return given().baseUri("http://localhost").port(port).basePath("/api/v1");
    }

    @Test
    void shouldCreateOrder() {
        String requestBody = """
            {
              "customerId": 1,
              "items": [{"productId": 42, "quantity": 2}]
            }
            """;

        request()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/orders")
        .then()
            .statusCode(201)
            .header("Location", containsString("/api/v1/orders/"))
            .body("status", equalTo("PENDING"))
            .body("customerId", equalTo(1))
            .body("id", notNullValue());
    }

    @Test
    void shouldReturn404ForUnknownOrder() {
        request()
            .pathParam("id", 99999)
        .when()
            .get("/orders/{id}")
        .then()
            .statusCode(404)
            .body("error", equalTo("Order not found"))
            .body("timestamp", notNullValue());
    }

    @Test
    void shouldReturnOrdersList() {
        // Фикстуры этого сценария: PENDING id=73 и PAID id=74.
        request()
            .queryParam("status", "PENDING")
            .queryParam("page", 0)
            .queryParam("size", 10)
        .when()
            .get("/orders")
        .then()
            .statusCode(200)
            .body("content.id", contains(73))
            .body("content.status", contains("PENDING"))
            .body("page.size", equalTo(10));
    }
}
```

### `RestAssured` vs `MockMvc`

| Критерий | `RestAssured` | `MockMvc` |
|----------|---------------|-----------|
| Реальный HTTP | Да (`RANDOM_PORT`) | Нет (in-process) |
| Скорость | Медленнее | Быстрее |
| Настройка | Проще для API-тестов | Требует `MockMvcRequestBuilders` |
| Обработка запроса | Контейнер сервлетов и его сеть | DispatcherServlet и настроенные фильтры в памяти |
| Подходит для | E2E API-тестов | Слайс-тестов контроллеров |

Во втором классе импортируйте ту же конфигурацию и задайте `fixture.suite=orders-b`. Разные тестовые свойства разделяют ключи кеша TestContext. Жизненным циклом бина контейнера управляет каждый контекст Boot. Расширение JUnit 5 Testcontainers не поддерживает параллельный запуск. Перед каждым методом подготовьте только его данные, после завершения удалите их по ID, иначе заказ после POST изменит результат пагинации.

Настройка через `request()` оставляет порт и путь в спецификации запроса. Глобальные `RestAssured.port` и `basePath` могут конфликтовать между классами в одной JVM. В примере формат списка использует Spring Data page DTO с метаданными `page.size`, а форма 404 задана advice приложения. [REST Assured, usage](https://github.com/rest-assured/rest-assured/wiki/Usage).

## Q39. Как тестировать `Spring Security` в интеграционных тестах?

```text
Spring Security 6.5, MVC и реальный SecurityFilterChain в срезе. REST entry point возвращает 401. GET /api/v1/orders доступен после аутентификации, DELETE /api/v1/orders/1 требует ROLE_ADMIN; CSRF включён. Как отдельно проверить отсутствие аутентификации, роль USER и роль ADMIN, сохранив диагностируемую причину отказа?
```

В Spring Security 6.5 тест использует настоящую цепочку фильтров приложения. Для REST entry point из условия запрос без аутентификации даёт 401. При form login возможен редирект, поэтому код ответа определяется конфигурацией. В этом MVC-срезе подключены правила для GET и DELETE, на DELETE включён CSRF.

```java
@WebMvcTest(OrderController.class)
@Import(OrderSecurityConfig.class)
class OrderControllerSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Test
    void shouldReturn401WhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/api/v1/orders"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "alice", roles = {"USER"})
    void shouldReturn200ForAuthenticatedUser() throws Exception {
        when(orderService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/orders"))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "alice", roles = {"USER"})
    void shouldReturn403WhenUserLacksAdminRole() throws Exception {
        mockMvc.perform(delete("/api/v1/orders/1").with(csrf()))
            .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void shouldAllowAdminToDeleteOrder() throws Exception {
        mockMvc.perform(delete("/api/v1/orders/1").with(csrf()))
            .andExpect(status().isNoContent());
        verify(orderService).delete(1L);
    }
}
```

Отдельный пример для конфигурации Resource Server, где GET требует `SCOPE_orders:read`.

```java
// Кастомный SecurityContext для JWT-аутентификации
@Retention(RetentionPolicy.RUNTIME)
@WithSecurityContext(factory = WithMockJwtTokenFactory.class)
public @interface WithMockJwtToken {
    String subject() default "user";
    String[] scopes() default {"read"};
}

class WithMockJwtTokenFactory implements WithSecurityContextFactory<WithMockJwtToken> {
    @Override
    public SecurityContext createSecurityContext(WithMockJwtToken annotation) {
        Jwt jwt = Jwt.withTokenValue("mock-token")
            .header("alg", "RS256")
            .claim("sub", annotation.subject())
            .claim("scope", String.join(" ", annotation.scopes()))
            .build();
        var authorities = Arrays.stream(annotation.scopes())
            .map(scope -> new SimpleGrantedAuthority("SCOPE_" + scope))
            .toList();
        JwtAuthenticationToken auth = new JwtAuthenticationToken(jwt, authorities);
        SecurityContext ctx = SecurityContextHolder.createEmptyContext();
        ctx.setAuthentication(auth);
        return ctx;
    }
}

// Использование кастомной аннотации
@Test
@WithMockJwtToken(subject = "user-123", scopes = {"orders:read"})
void shouldAllowJwtUserToReadOrders() throws Exception {
    mockMvc.perform(get("/api/v1/orders"))
        .andExpect(status().isOk());
}
```

JWT-фабрика относится к отдельной конфигурации Resource Server. Она задаёт Authentication и проверяет авторизацию. Для компактного сценария MockMvc используйте `with(jwt().authorities(...))`. Для проверки декодера отправляйте bearer-токен по реальному пути фильтров с тестовой конфигурацией валидации. `@WithMockUser` привязывает контекст к тестовому потоку и не авторизует отдельный сетевой запрос. [Spring Security 6.5, MockMvc OAuth2](https://docs.spring.io/spring-security/reference/6.5/servlet/test/mockmvc/oauth2.html), [CSRF](https://docs.spring.io/spring-security/reference/6.5/servlet/test/mockmvc/csrf.html).

## Q40. Как использовать `@RestClientTest` для тестирования HTTP-клиентов?

```text
Spring Boot 3.5, PaymentGatewayClient получает автонастроенный RestTemplateBuilder и base URL https://gateway.example.test. Нужно проверить исходящий POST /charge, JSON с amount=99.99, разбор transactionId и реакцию на 500. Реальные сокеты в этом тесте не нужны. Как собрать проверку?
```

`@RestClientTest` – это слайс для **исходящих** HTTP-вызовов: он поднимает только инфраструктуру HTTP-клиентов (`RestTemplateBuilder`/`RestClient`) и подставляет `MockRestServiceServer`. Этот mock-сервер перехватывает запросы клиента «на лету» – без реального сетевого соединения и без поднятия отдельного сервера (как у WireMock). На нём задают ожидаемый запрос и ответ, а затем проверяют, что клиент верно сформировал запрос и разобрал ответ.

```java
// Тестируемый HTTP-клиент
@Component
public class PaymentGatewayClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public PaymentGatewayClient(RestTemplateBuilder builder,
                                 @Value("${payment.gateway.url}") String baseUrl) {
        this.restTemplate = builder.build();
        this.baseUrl = baseUrl;
    }

    public PaymentResult charge(ChargeRequest request) {
        return restTemplate.postForObject(
            baseUrl + "/charge", request, PaymentResult.class);
    }
}

// Тест с @RestClientTest
@RestClientTest(PaymentGatewayClient.class)
@TestPropertySource(properties = "payment.gateway.url=https://gateway.example.test")
class PaymentGatewayClientTest {

    @Autowired
    private PaymentGatewayClient client;

    @Autowired
    private MockRestServiceServer mockServer;  // автоматически создаётся

    @Value("${payment.gateway.url}")
    private String gatewayUrl;

    @Test
    void shouldChargeSuccessfully() throws Exception {
        mockServer.expect(requestTo(gatewayUrl + "/charge"))
            .andExpect(method(HttpMethod.POST))
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.amount").value(99.99))
            .andRespond(withSuccess("""
                {"transactionId": "txn-123", "status": "SUCCESS"}
                """, MediaType.APPLICATION_JSON));

        PaymentResult result = client.charge(new ChargeRequest("card-456", 99.99));

        assertThat(result.getTransactionId()).isEqualTo("txn-123");
        assertThat(result.getStatus()).isEqualTo("SUCCESS");
        mockServer.verify();  // убеждаемся, что все ожидания выполнены
    }

    @Test
    void shouldHandlePaymentGatewayError() {
        mockServer.expect(requestTo(gatewayUrl + "/charge"))
            .andExpect(method(HttpMethod.POST))
            .andRespond(withServerError());

        assertThatThrownBy(() -> client.charge(new ChargeRequest("card-456", 99.99)))
            .isInstanceOf(HttpServerErrorException.InternalServerError.class);
        mockServer.verify();
    }
}
```

`@RestClientTest` связывает `MockRestServiceServer` с клиентом, построенным на автонастроенном builder. Он может вернуть 500 и проверить клиентское преобразование статуса без сети. Для реального сетевого I/O, задержек и проверки таймаута выбирайте локальный HTTP-стаб, например WireMock. [Spring Boot 3.5, REST client tests](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html#testing.spring-boot-applications.rest-client).

---

## See also

- [Chaos Engineering](chaos-engineering-interview.md)
- [Contract Testing](contract-testing-interview.md)
- [Load Testing](load-testing-interview.md)
- [Mockito](mockito-interview.md)
- [Mutation Testing](mutation-testing-interview.md)
- [Property-based Testing](property-based-testing-interview.md)
- [Unit Testing](unit-testing-interview.md) – изолированные тесты без внешних зависимостей
- [Стратегии тестирования](test-strategies-interview.md) – пирамида тестов, выбор уровня
- [Test Automation](test-automation-interview.md) – автоматизация и запуск в pipeline
- [Testcontainers](testcontainers-interview.md) – подробная шпаргалка по Docker-контейнерам для тестов
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) – тестирование слоя репозиториев с `@DataJpaTest`
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) – конфигурация, профили, auto-configuration
- [Docker](../devops/docker-interview.md) – контейнеризация, на которой построен Testcontainers
- [Kafka](../messaging/kafka-interview.md) – тестирование event-driven архитектуры
- [Cucumber и BDD](cucumber-bdd-interview.md) – приёмочные тесты в стиле BDD с `@CucumberContextConfiguration`
