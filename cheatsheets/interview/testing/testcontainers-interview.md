---
title: "Вопросы на собеседовании: Testcontainers"
description: "Testcontainers в Java: GenericContainer, контейнеры баз данных, Kafka, Redis, жизненный цикл, @Testcontainers/@Container, Spring Boot интеграция (@ServiceConnection, @DynamicPropertySource), singleton-паттерн, WaitStrategy, сети, docker-compose, CI/CD."
tags:
  - interview
  - testing
  - testcontainers-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Testcontainers"
  - "Testcontainers interview"
  - "Testcontainers собеседование"
prerequisites:
  - "[[testcontainers]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Testcontainers`

`Testcontainers` – Java-библиотека, которая позволяет поднимать Docker-контейнеры прямо из тестового кода. Это даёт возможность писать интеграционные тесты против реальных баз данных, брокеров сообщений, кэшей и любых других сервисов вместо in-memory заглушек. Этот файл покрывает архитектуру библиотеки, контейнеры для различных технологий, интеграцию со `Spring Boot 3.1+`, паттерны управления жизненным циклом и оптимизацию для `CI/CD`.

**`Testcontainers`** стал де-факто стандартом интеграционного тестирования в Java-экосистеме. Библиотека решает ключевую проблему: тесты на in-memory заменителях (вроде `H2`) часто не ловят реальные баги, а настройка полноценной инфраструктуры для тестов – сложна и ненадёжна.

Базовая версия примеров: JDK 21, Testcontainers Java 2.0.5 и, где есть Spring, Spring Boot 4.1.1. `@ServiceConnection` и локальный запуск с контейнерами появились в Boot 3.1. Для Boot 3.x сверяйте его Testcontainers BOM: примеры импортов и типов здесь рассчитаны на Java-библиотеку 2.0.5.

## Полезные ссылки

### Официальная документация

- [Testcontainers for Java](https://java.testcontainers.org/) – официальная документация
- [Testcontainers Guides](https://testcontainers.com/guides/) – практические гайды
- [Spring Boot: Testcontainers](https://docs.spring.io/spring-boot/reference/testing/testcontainers.html) – встроенная поддержка в Spring Boot
- [Baeldung: Docker Test Containers](https://www.baeldung.com/docker-test-containers) – базовый гайд по Testcontainers
- [Baeldung: Spring Boot + Testcontainers](https://www.baeldung.com/spring-boot-testcontainers-integration-test) – интеграция со Spring Boot
- [Baeldung: Built-in Testcontainers Support](https://www.baeldung.com/spring-boot-built-in-testcontainers) – `@ServiceConnection` в Spring Boot 3.1+
- [Baeldung: Reuse Testcontainers](https://www.baeldung.com/java-reuse-testcontainers) – переиспользование контейнеров
- [Baeldung: Testcontainers JDBC Support](https://www.baeldung.com/testcontainers-jdbc-support) – JDBC-интеграция

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы `Testcontainers`**
- [Q1. (!) Что такое `Testcontainers` и какую проблему решает библиотека?](#q1--что-такое-testcontainers-и-какую-проблему-решает-библиотека)
- [Q2. Какие предварительные требования нужны для работы `Testcontainers`?](#q2-какие-предварительные-требования-нужны-для-работы-testcontainers)
- [Q3. (!) Как устроена архитектура `Testcontainers`?](#q3--как-устроена-архитектура-testcontainers)
- [Q4. Что такое `GenericContainer` и когда его использовать?](#q4-что-такое-genericcontainer-и-когда-его-использовать)

**Контейнеры баз данных**
- [Q5. (!) Как использовать `PostgreSQLContainer` в тестах?](#q5--как-использовать-postgresqlcontainer-в-тестах)
- [Q6. Какие контейнеры баз данных поддерживает `Testcontainers`?](#q6-какие-контейнеры-баз-данных-поддерживает-testcontainers)
- [Q7. Как работает JDBC-поддержка `Testcontainers`?](#q7-как-работает-jdbc-поддержка-testcontainers)
- [Q8. (!) В чём преимущество `Testcontainers` перед `H2` и другими in-memory базами?](#q8--в-чём-преимущество-testcontainers-перед-h2-и-другими-in-memory-базами)

**Контейнеры для `Kafka`, `Redis`, `MongoDB`**
- [Q9. Как поднять `Kafka`-контейнер для тестов?](#q9-как-поднять-kafka-контейнер-для-тестов)
- [Q10. Как тестировать приложение с `Redis` через `Testcontainers`?](#q10-как-тестировать-приложение-с-redis-через-testcontainers)
- [Q11. Как использовать `MongoDB`-контейнер?](#q11-как-использовать-mongodb-контейнер)

**Жизненный цикл и аннотации**
- [Q12. (!) Как работают аннотации `@Testcontainers` и `@Container`?](#q12--как-работают-аннотации-testcontainers-и-container)
- [Q13. В чём разница между `static` и instance-полями с `@Container`?](#q13-в-чём-разница-между-static-и-instance-полями-с-container)
- [Q14. Как управлять жизненным циклом контейнера вручную?](#q14-как-управлять-жизненным-циклом-контейнера-вручную)

**Интеграция со `Spring Boot`**
- [Q15. (!) Как подключить `Testcontainers` через `@DynamicPropertySource`?](#q15--как-подключить-testcontainers-через-dynamicpropertysource)
- [Q16. (!) Что такое `@ServiceConnection` в Spring Boot 3.1+ и чем лучше `@DynamicPropertySource`?](#q16--что-такое-serviceconnection-в-spring-boot-31-и-чем-лучше-dynamicpropertysource)
- [Q17. Как использовать `@TestConfiguration` с `Testcontainers` в Spring Boot 3.1+?](#q17-как-использовать-testconfiguration-с-testcontainers-в-spring-boot-31)
- [Q18. Как запустить Spring Boot приложение с `Testcontainers` для локальной разработки?](#q18-как-запустить-spring-boot-приложение-с-testcontainers-для-локальной-разработки)

**Паттерны и оптимизация**
- [Q19. (!) Что такое Singleton Containers паттерн и зачем он нужен?](#q19--что-такое-singleton-containers-паттерн-и-зачем-он-нужен)
- [Q20. Как переиспользовать контейнеры между запусками тестов (`reusable containers`)?](#q20-как-переиспользовать-контейнеры-между-запусками-тестов-reusable-containers)
- [Q21. Как запускать тесты с `Testcontainers` параллельно?](#q21-как-запускать-тесты-с-testcontainers-параллельно)

**`WaitStrategy` и конфигурация**
- [Q22. (!) Что такое `WaitStrategy` и какие стратегии ожидания доступны?](#q22--что-такое-waitstrategy-и-какие-стратегии-ожидания-доступны)
- [Q23. Как настроить сеть между контейнерами?](#q23-как-настроить-сеть-между-контейнерами)
- [Q24. Как использовать модуль `docker-compose`?](#q24-как-использовать-модуль-docker-compose)

**`CI/CD` и production-практики**
- [Q25. (!) Как интегрировать `Testcontainers` в `CI/CD` pipeline?](#q25--как-интегрировать-testcontainers-в-cicd-pipeline)
- [Q26. Какие есть способы ускорить тесты с `Testcontainers`?](#q26-какие-есть-способы-ускорить-тесты-с-testcontainers)
- [Q27. Какие ограничения и подводные камни есть у `Testcontainers`?](#q27-какие-ограничения-и-подводные-камни-есть-у-testcontainers)

**Дополнительные контейнеры и сценарии**
- [Q28. Как использовать `ElasticsearchContainer` в тестах?](#q28-как-использовать-elasticsearchcontainer-в-тестах)
- [Q29. Как тестировать отказоустойчивость с `Toxiproxy`?](#q29-как-тестировать-отказоустойчивость-с-toxiproxy)
- [Q30. (!) Как использовать `LocalStack` для тестирования `AWS`-сервисов?](#q30--как-использовать-localstack-для-тестирования-aws-сервисов)
- [Q31. Как тестировать с несколькими версиями одного сервиса?](#q31-как-тестировать-с-несколькими-версиями-одного-сервиса)
- [Q32. Как организовать базовый класс для интеграционных тестов с `Testcontainers`?](#q32-как-организовать-базовый-класс-для-интеграционных-тестов-с-testcontainers)

**Продвинутые темы**
- [Q33. Что такое Ryuk и как он управляет cleanup контейнеров?](#q33-что-такое-ryuk-и-как-он-управляет-cleanup-контейнеров)
- [Q34. Как использовать `WireMock` как Testcontainer для моков внешних HTTP API?](#q34-как-использовать-wiremock-как-testcontainer-для-моков-внешних-http-api)
- [Q35. Что такое `Testcontainers Cloud` и когда его использовать?](#q35-что-такое-testcontainers-cloud-и-когда-его-использовать)
- [Q36. Как использовать `DockerComposeContainer` – плюсы и минусы?](#q36-как-использовать-dockercomposecontainer--плюсы-и-минусы)
- [Q37. Как запускать `Testcontainers`-тесты параллельно без конфликтов?](#q37-как-запускать-testcontainers-тесты-параллельно-без-конфликтов)
- [Q38. Как Testcontainers используется в Kotlin-проектах – DSL и особенности?](#q38-как-testcontainers-используется-в-kotlin-проектах--dsl-и-особенности)
- [Q39. Что такое `@ServiceConnection` в Spring Boot 3.1+ и как он работает?](#q39-что-такое-serviceconnection-в-spring-boot-31-и-как-он-работает)
- [Q40. Как `LocalStack` используется для тестирования AWS-сервисов локально?](#q40-как-localstack-используется-для-тестирования-aws-сервисов-локально)

---

## Q1. (!) Что такое `Testcontainers` и какую проблему решает библиотека?

```text
В production используется PostgreSQL 16. Репозиторий фильтрует JSONB через @>. Unit-тесты проверяют
бизнес-логику, а текущий интеграционный прогон на H2 использует другой запрос. Как покрыть именно
production-запрос на CI без общей тестовой БД?
```

```mermaid
flowchart LR
    R[Репозиторий] --> Q[Запрос с JSONB]
    T[Тестовый прогон] -.-> Q
```

**`Testcontainers`** – Java-библиотека, которая поднимает легковесные одноразовые Docker-контейнеры прямо из тестового кода. Тест запускает реальную `PostgreSQL`, `Kafka` или `Redis`, прогоняет код против неё и гасит контейнер по завершении – без ручной установки инфраструктуры.

**Главная проблема, которую она решает:** интеграционные тесты против заглушек (`H2`, моки) дают ложную уверенность – они зелёные, но реальный движок ведёт себя иначе. `Testcontainers` тестирует против того же движка, что стоит в production, и при этом не требует ни заранее поднятой тестовой среды, ни «общей» базы, которую делят все разработчики.

**Что именно решается:**

| Проблема | Как решает Testcontainers |
|----------|---------------------------|
| In-memory базы (H2) не поддерживают все SQL-диалекты | Тест работает с реальной `PostgreSQL`/`MySQL`/`Oracle` |
| Ручная настройка инфраструктуры для тестов | Контейнер стартует автоматически, конфигурация – в коде |
| «У меня локально работает» | Одинаковое окружение для всех разработчиков и CI |
| Конфликты между параллельными запусками | Изоляция зависит от области жизни контейнера и подготовки данных |
| Зависимость от shared test-сред | Контейнер одноразовый, состояние не протекает между запусками |

**На собеседовании** важно подчеркнуть: `Testcontainers` не заменяет unit-тесты, а дополняет их на уровне интеграции. Unit-тесты проверяют бизнес-логику в изоляции и должны быть быстрыми; `Testcontainers` берёт на себя проверку тех мест, где код реально общается с инфраструктурой (SQL-запросы, сериализация в Kafka, TTL в Redis).

## Q2. Какие предварительные требования нужны для работы `Testcontainers`?

```text
JDK 21, JUnit Jupiter, Testcontainers Java 2.0.5. Тест импортирует PostgreSQLContainer. На машине есть
Docker CLI, но ни локальный, ни удалённый Docker API не отвечает. Какие зависимости и условия нужны для
запуска?
```

Нужны три вещи:

1. **Совместимый контейнерный рантайм** – Docker Engine/Desktop, Testcontainers Cloud либо Docker API-совместимая альтернатива. Для `Colima`, `Podman` и `Rancher Desktop` могут понадобиться дополнительные настройки; доступность отдельных возможностей следует проверять в выбранной среде.
2. **JDK 8+ для библиотек Testcontainers Java 2.0.5** – опубликованный код компилируется с `--release 8`; для сборки самой библиотеки используется JDK 17. Требования конкретного проекта и тестового фреймворка проверяют отдельно.
3. **Зависимости Gradle/Maven** – ядро, интеграция с JUnit Jupiter и модуль под конкретную технологию. В линейке 2.x артефакты модулей получили префикс `testcontainers-`.

```groovy
// build.gradle
dependencies {
    // Основная библиотека
    testImplementation 'org.testcontainers:testcontainers:2.0.5'
    // JUnit 5 интеграция
    testImplementation 'org.testcontainers:testcontainers-junit-jupiter:2.0.5'
    // Модуль для конкретной технологии
    testImplementation 'org.testcontainers:testcontainers-postgresql:2.0.5'
}
```

**Как библиотека находит рантайм.** При локальном Docker `Testcontainers` общается с ним через Docker API – часто по Unix-сокету `/var/run/docker.sock`; адрес можно задавать через `DOCKER_HOST`. Для уборки ресурсов обычно используется служебный контейнер Ryuk, но его запуск зависит от конфигурации среды (подробнее в [Q33](#q33-что-такое-ryuk-и-как-он-управляет-cleanup-контейнеров)).

**Если совместимый рантайм недоступен**, контейнерные тесты не запустятся. В CI можно предоставить Docker API либо использовать поддерживаемую удалённую среду; настройку и ограничения выбранного варианта проверяют до запуска тестов. [Testcontainers, runtime requirements](https://java.testcontainers.org/supported_docker_environment/); [Testcontainers 2.0 release](https://github.com/testcontainers/testcontainers-java/releases/tag/2.0.0); [JUnit 5 quickstart](https://java.testcontainers.org/quickstart/junit_5_quickstart/).

## Q3. (!) Как устроена архитектура `Testcontainers`?

```text
JUnit Jupiter запускает Java-тест с PostgreSQL 16. Образ есть локально. Как проходит запрос на создание
контейнера и кто завершает его жизненный цикл? Тестовая JVM и процесс PostgreSQL находятся по разные
стороны сети Docker.
```

```mermaid
flowchart LR
    J[Тестовая JVM] --- D[Docker host]
    D --- P[Процесс PostgreSQL]
```

`Testcontainers` – это тонкая прослойка между тестовым кодом и Docker-демоном. Тест работает с Java-объектами контейнеров, а библиотека транслирует вызовы в команды Docker API. Слои выстроены сверху вниз:

**Основные компоненты:**

- **`GenericContainer`** – базовый класс для любого Docker-образа
- **Специализированные контейнеры** – `PostgreSQLContainer`, `KafkaContainer`, `MongoDBContainer` и др. – наследники `GenericContainer` с преконфигурированными настройками
- **`Ryuk` (Resource Reaper)** – sidecar-контейнер, который убирает ресурсы по зарегистрированным фильтрам после разрыва клиентской сессии, пока служебный контейнер сохраняет доступ к Docker API
- **Docker Client** – обёртка вокруг `docker-java`, общается с Docker API
- **JUnit 5 Extension** (`@Testcontainers`) – управляет жизненным циклом контейнеров в соответствии с жизненным циклом тестов

**Порт-маппинг – ключевая деталь.** Контейнер слушает свой фиксированный порт внутри (например, 5432 у PostgreSQL), но наружу Docker пробрасывает его на случайный свободный порт хоста. Поэтому в тесте порт нельзя хардкодить – его берут через `getMappedPort(5432)`. Именно случайные порты позволяют гонять несколько контейнеров и параллельных тестов без конфликтов «порт уже занят».

## Q4. Что такое `GenericContainer` и когда его использовать?

```text
У команды есть тестовый образ billing-fixture:1.2. Он читает MODE, слушает 8080 и отвечает GET /ready
статусом 200 после загрузки фикстур. Специализированного модуля нет. Клиент работает в JVM вне Docker.
Как запустить сервис и подключить клиент?
```

`GenericContainer` – базовый класс, который запускает произвольный совместимый Docker-образ в тесте. Это «универсальный» контейнер: он не знает специфики конкретного сервиса, поэтому всё (порты, переменные окружения, проверку готовности) настраиваешь сам. Берут его, когда специализированного модуля под нужный сервис нет.

```java
@Testcontainers
class CustomServiceTest {

    @Container
    static GenericContainer<?> redis = new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379)
            .waitingFor(Wait.forListeningPort());

    @Test
    void shouldConnectToRedis() {
        String host = redis.getHost();
        int port = redis.getMappedPort(6379);
        // Подключение к Redis по host:port
    }
}
```

**Ключевые методы `GenericContainer`:**

| Метод | Назначение |
|-------|-----------|
| `withExposedPorts(int...)` | Пробросить порты из контейнера |
| `withEnv(key, value)` | Задать переменную окружения |
| `withCommand(String...)` | Переопределить команду запуска |
| `withFileSystemBind(hostPath, containerPath)` | Смонтировать файл/каталог |
| `waitingFor(WaitStrategy)` | Задать стратегию ожидания готовности |
| `withNetwork(Network)` | Подключить к Docker-сети |
| `getHost()` | Получить хост (обычно `localhost`) |
| `getMappedPort(int)` | Получить маппированный порт на хосте |

**Когда применять:** `GenericContainer` – правильный выбор для нестандартного сервиса (собственный микросервис, `Minio` и т.п.). Обратная сторона универсальности – нет готовых методов вроде `getJdbcUrl()` и для проверки готовности приложения может понадобиться своя стратегия сверх ожидания опубликованного TCP-порта по умолчанию. Если же специализированный модуль существует (`PostgreSQLContainer`, `KafkaContainer`), используй его – он уже знает правильную стратегию ожидания и удобные методы подключения.

## Q5. (!) Как использовать `PostgreSQLContainer` в тестах?

```text
Spring Boot 4.1.1, JDK 21, Testcontainers 2.0.5, @DataJpaTest с H2 в classpath. Нужен автонастроенный
JDBC DataSource к postgres:16-alpine; адрес доступен только после старта. init.sql лежит в test
resources. Как подключить БД и когда выполнится скрипт?
```

`PostgreSQLContainer` – специализированный контейнер, который знает всё о `PostgreSQL`: порт по умолчанию, как дождаться готовности, как создать БД и пользователя. Тебе остаётся только указать образ и реквизиты, а URL для подключения он соберёт сам.

```java
@Testcontainers
@DataJpaTest
class UserRepositoryTest {

    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test")
            .withInitScript("init.sql"); // опционально

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAndFindUser() {
        User user = new User("John", "john@example.com");
        userRepository.save(user);

        Optional<User> found = userRepository.findByEmail("john@example.com");
        assertThat(found).isPresent();
    }
}
```

Здесь `@DynamicPropertySource` передаёт URL и реквизиты контейнера, известные только после запуска. В Spring Boot 3.1+ для поддерживаемого контейнера можно вместо него использовать `@ServiceConnection` при наличии тестовой зависимости `spring-boot-testcontainers` (см. [Q16](#q16--что-такое-serviceconnection-в-spring-boot-31-и-чем-лучше-dynamicpropertysource)); эти два способа подключения альтернативны. [Spring Boot, Testcontainers](https://docs.spring.io/spring-boot/reference/testing/testcontainers.html).

**Что даёт специализированный контейнер по сравнению с `GenericContainer`:**
- **Ожидает сигнал PostgreSQL в логах** – `WaitStrategy` подобрана правильно из коробки. Это снимает флаки-тесты, где соединение приходит раньше, чем PostgreSQL успел принять запросы.
- **Методы `getJdbcUrl()`, `getUsername()`, `getPassword()`** – URL не нужно собирать руками и легко ошибиться.
- **`withInitScript()`** – выполнить SQL (создать схему, насыпать справочные данные) сразу при старте.

**Слайс-тесты и версии Boot.** `@DataJpaTest` может заменить обычный `DataSource` на доступную embedded-БД. Начиная со Spring Boot 3.4, значение по умолчанию `replace = NON_TEST` сохраняет автонастроенное тестовое подключение через `@DynamicPropertySource`, `@ServiceConnection` или `jdbc:tc:`. Для такого контейнера `replace = NONE` не обязателен; его можно задать явно для иной конфигурации или прежней версии Boot. Проверьте фактическое подключение теста, особенно при собственном `DataSource` bean. [Spring Boot 3.5, `Replace.NON_TEST`](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/autoconfigure/jdbc/AutoConfigureTestDatabase.Replace.html); [Spring Boot 4.1.1, `@DataJpaTest`](https://docs.spring.io/spring-boot/api/java/org/springframework/boot/data/jpa/test/autoconfigure/DataJpaTest.html).

В 2.0.5 класс `org.testcontainers.postgresql.PostgreSQLContainer` не параметризован. Встроенное ожидание ищет две строки готовности в логах образа PostgreSQL. `withInitScript` выполняет SQL через JDBC при старте этого контейнера. JDBC-драйвер PostgreSQL должен быть на test runtime classpath. [PostgreSQLContainer 2.0.5](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/modules/postgresql/src/main/java/org/testcontainers/postgresql/PostgreSQLContainer.java).

## Q6. Какие контейнеры баз данных поддерживает `Testcontainers`?

```text
После перехода с Testcontainers 1.21.x на 2.0.5 тестам нужны два движка: PostgreSQL 16 с JDBC и MongoDB 7
с MongoClient. Какие артефакты, классы и параметры подключения нужны этим двум тестам?
```

`Testcontainers` предоставляет специализированные модули для реляционных, документных и графовых БД. Ниже координаты **Testcontainers Java 2.0.5**; в 1.x использовались короткие имена артефактов, например `org.testcontainers:postgresql`. При обновлении на 2.x также меняются пакеты классов: `PostgreSQLContainer` находится в `org.testcontainers.postgresql`. [Изменения 2.0](https://github.com/testcontainers/testcontainers-java/releases/tag/2.0.0); [каталог модулей](https://java.testcontainers.org/modules/databases/).

| Модуль | Класс контейнера | Артефакт Gradle |
|--------|------------------|-----------------|
| `PostgreSQL` | `PostgreSQLContainer` | `org.testcontainers:testcontainers-postgresql` |
| `MySQL` | `MySQLContainer` | `org.testcontainers:testcontainers-mysql` |
| `MariaDB` | `MariaDBContainer` | `org.testcontainers:testcontainers-mariadb` |
| `Oracle XE` | `OracleContainer` | `org.testcontainers:testcontainers-oracle-xe` |
| `MS SQL Server` | `MSSQLServerContainer` | `org.testcontainers:testcontainers-mssqlserver` |
| `MongoDB` | `MongoDBContainer` | `org.testcontainers:testcontainers-mongodb` |
| `Cassandra` | `CassandraContainer` | `org.testcontainers:testcontainers-cassandra` |
| `ClickHouse` | `ClickHouseContainer` | `org.testcontainers:testcontainers-clickhouse` |
| `CockroachDB` | `CockroachContainer` | `org.testcontainers:testcontainers-cockroachdb` |
| `Neo4j` | `Neo4jContainer` | `org.testcontainers:testcontainers-neo4j` |

Реляционные контейнеры наследуют `JdbcDatabaseContainer` – у них есть общие методы `getJdbcUrl()` и `withInitScript()`. Контейнеры других типов предоставляют способы подключения для своего протокола, например MongoDB replica set URL или Neo4j Bolt URL. Модуль не добавляет JDBC-драйвер БД автоматически: его зависимость нужна отдельно, если тест обращается к БД по JDBC. [PostgreSQL module](https://java.testcontainers.org/modules/databases/postgres/); [Neo4j module](https://java.testcontainers.org/modules/databases/neo4j/).

## Q7. Как работает JDBC-поддержка `Testcontainers`?

```text
Есть JDBC-драйвер PostgreSQL и модуль testcontainers-postgresql 2.0.5. В конфигурации указан
jdbc:tc:postgresql:16-alpine:///testdb?TC_INITSCRIPT=init.sql. Код не создаёт контейнер. Что произойдёт
на первом getConnection и после закрытия последнего соединения без TC_DAEMON и TC_REUSABLE?
```

`Testcontainers` даёт специальный JDBC-драйвер: достаточно прописать особую строку подключения – и контейнер поднимется сам, без единой строки Java-кода. Магия в префиксе `tc` и драйвере `ContainerDatabaseDriver`: когда пул соединений впервые запрашивает соединение по такому URL, драйвер перехватывает запрос, стартует контейнер и подменяет URL на реальный.

```yaml
# application-test.yml
spring:
  datasource:
    url: jdbc:tc:postgresql:16-alpine:///testdb
    driver-class-name: org.testcontainers.jdbc.ContainerDatabaseDriver
```

**Формат URL**: `jdbc:tc:<engine>:<tag>:///<database>`. Для показанного PostgreSQL в Testcontainers 2.0.5 имя после тройного слеша передаётся в `withDatabaseName` и задаёт БД создаваемого контейнера. Драйвер подключается по JDBC URL, полученному от этого контейнера.

- `jdbc:tc:postgresql:16-alpine:///mydb` – PostgreSQL 16
- `jdbc:tc:mysql:8.0:///mydb` – MySQL 8
- `jdbc:tc:mariadb:10.6:///mydb` – MariaDB 10.6

**Дополнительные параметры в URL:**
- `?TC_INITSCRIPT=init.sql` – выполнить скрипт при старте
- `?TC_INITFUNCTION=com.example.Init::setup` – вызвать Java-метод
- `?TC_DAEMON=true` – не останавливать контейнер после закрытия последнего отслеживаемого соединения

**Когда применять.** JDBC-режим хорош для быстрого старта и простых случаев. Но контролировать жизненный цикл (когда стартовать, когда гасить, как переиспользовать) и тонкую конфигурацию через него сложнее – поэтому для серьёзного тестового кода лучше создавать контейнер явно через `PostgreSQLContainer`.

Пул может держать физические соединения открытыми после возврата логического соединения клиентом. После закрытия последнего физического соединения драйвер по умолчанию останавливает контейнер, если не включён daemon или reuse. [JDBC support](https://java.testcontainers.org/modules/databases/jdbc/).

## Q8. (!) В чём преимущество `Testcontainers` перед `H2` и другими in-memory базами?

```sql
-- Репозиторий посылает приведённый SQL через JDBC. В production PostgreSQL 16; в текущем тесте H2 в
-- режиме PostgreSQL. Требуется проверить тот же запрос без переписывания SQL под тест. Какие гарантии
-- даёт выбор движка?

CREATE TEMP TABLE users (id int, metadata jsonb);
INSERT INTO users VALUES (1, '{"role":"admin","active":true}'),
                         (2, '{"role":"user"}');
SELECT id FROM users WHERE metadata @> '{"role":"admin"}'::jsonb;
```

H2 является самостоятельной БД. Режим совместимости меняет часть синтаксиса и поведения, но сохраняет движок H2. Тест с `postgres:16-alpine` выполняет PostgreSQL SQL, включая оператор `@>` для `jsonb`.

Запрос из условия возвращает только ID `1` на PostgreSQL 16. Замена условия на строковый поиск ради H2 проверила бы другую семантику. Расширения надо установить в выбранном образе и включить в БД. Планы, задержки и конкуренция в production зависят также от данных, настроек, ресурсов и топологии.

H2 полезен для быстрых проверок, которым достаточно поддерживаемого SQL. Реальный движок важен для миграций, типов, расширений, индексов, блокировок и уровней изоляции. Цена включает Docker API, запуск и ресурсы. [H2, compatibility modes](https://h2database.com/html/features.html#compatibility).

## Q9. Как поднять `Kafka`-контейнер для тестов?

```text
Testcontainers 2.0.5, образ confluentinc/cp-kafka:7.6.0. Kafka producer и consumer работают в тестовой
JVM вне Docker. Брокер один, адрес Docker host может быть удалённым. Как выбрать класс контейнера и
задать клиентам адрес подключения?
```

В Testcontainers Java 2.0.5 модуль `org.testcontainers:testcontainers-kafka` предоставляет `org.testcontainers.kafka.ConfluentKafkaContainer` для образа `confluentinc/cp-kafka` (7.4.0+) и `org.testcontainers.kafka.KafkaContainer` для `apache/kafka`/`apache/kafka-native`. Старый `org.testcontainers.containers.KafkaContainer` deprecated; класс выбирают по образу. [Testcontainers, Kafka module](https://java.testcontainers.org/modules/kafka/).

```java
@Testcontainers
@SpringBootTest
class OrderEventProducerTest {

    @Container
    static ConfluentKafkaContainer kafka = new ConfluentKafkaContainer(
            DockerImageName.parse("confluentinc/cp-kafka:7.6.0")
    );

    @DynamicPropertySource
    static void kafkaProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.kafka.bootstrap-servers", kafka::getBootstrapServers);
    }

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @TestConfiguration(proxyBeanMethods = false)
    static class Topics {
        @Bean
        NewTopic orders() {
            return TopicBuilder.name("orders").partitions(1).replicas(1).build();
        }
    }

    @Test
    void shouldSendAndReceiveEvent() throws Exception {
        TopicPartition partition = new TopicPartition("orders", 0);
        Properties properties = new Properties();
        properties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafka.getBootstrapServers());
        try (var consumer = new KafkaConsumer<>(properties,
                new StringDeserializer(), new StringDeserializer())) {
            consumer.assign(List.of(partition));
            consumer.seekToBeginning(List.of(partition));
            kafkaTemplate.send("orders", 0, "order-123", "CREATED")
                .get(10, TimeUnit.SECONDS);
            var records = new ArrayList<ConsumerRecord<String, String>>();
            long deadline = System.nanoTime() + Duration.ofSeconds(10).toNanos();
            do {
                consumer.poll(Duration.ofMillis(200)).forEach(records::add);
            } while (records.isEmpty() && System.nanoTime() < deadline);
            assertThat(records).singleElement().satisfies(record -> {
                assertThat(record.key()).isEqualTo("order-123");
                assertThat(record.value()).isEqualTo("CREATED");
            });
        }
    }
}
```

**Особенности специализированного контейнера:**
- **Поднимает один готовый брокер** с нужными listener и KRaft-настройками для показанного Confluent-образа; отдельный ZooKeeper не нужен.
- **`getBootstrapServers()`** – возвращает `host:port` с уже маппированным портом, который и нужно отдать продюсеру/консьюмеру.
- **`withKraft()`** относится к deprecated `org.testcontainers.containers.KafkaContainer`; переносить этот вызов в показанный 2.x `ConfluentKafkaContainer` не нужно.
- **Несколько брокеров** требуют отдельной топологии и настройки listeners; пример выше проверяет один брокер.

**Подводный камень:** консьюмер подключается асинхронно и при новой группе с `auto.offset.reset=latest` может пропустить ранее отправленное сообщение. Поэтому проверять получение надо не сразу, а с ожиданием – через ограниченный по времени poll после назначения партиции до отправки, либо с новой группой, `earliest` и уникальной темой, а не голым `assertEquals` сразу после `send()`.

## Q10. Как тестировать приложение с `Redis` через `Testcontainers`?

```text
Spring Boot 4.1.1, Lettuce из автонастройки, Testcontainers 2.0.5. Redis 7 слушает 6379 в контейнере;
порт хоста назначается при старте. JVM вне Docker. Нужны два свойства spring.data.redis.* через
DynamicPropertySource. Откуда взять их значения?
```

У `Redis` нет специализированного контейнера в основной поставке, поэтому его поднимают через `GenericContainer`: указываешь образ, пробрасываешь порт 6379 и регистрируешь host/port для Spring. Для этой фикстуры можно оставить проверку TCP по умолчанию. Если нужна готовность команд Redis, добавьте отдельную пробу, например `redis-cli ping`.

```java
@Testcontainers
@SpringBootTest
class CacheServiceTest {

    @Container
    static GenericContainer<?> redis = new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    @DynamicPropertySource
    static void redisProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.redis.host", redis::getHost);
        registry.add("spring.data.redis.port", () -> redis.getMappedPort(6379));
    }

    @Autowired
    private CacheService cacheService;

    @Test
    void shouldCacheAndRetrieveValue() {
        cacheService.put("key1", "value1");
        assertThat(cacheService.get("key1")).isEqualTo("value1");
    }
}
```

В **Spring Boot 3.1+** с `@ServiceConnection` код ещё проще – см. [Q16](#q16--что-такое-serviceconnection-в-spring-boot-31-и-чем-лучше-dynamicpropertysource).

## Q11. Как использовать `MongoDB`-контейнер?

```text
В MongoDB 7 нужно проверить откат записи в две коллекции в одной транзакции. Spring Boot 4.1.1 и
Testcontainers 2.0.5, MongoClient в JVM, свежий контейнер без внешнего кластера. Как подготовить
топологию и URI?
```

В Testcontainers Java 2.0.5 модуль `org.testcontainers:testcontainers-mongodb` содержит `org.testcontainers.mongodb.MongoDBContainer`. Для теста транзакций включают одновузловой replica set через `withReplicaSet()`; без этого вызова контейнер сам его не создаёт. [Testcontainers, MongoDB module](https://java.testcontainers.org/modules/databases/mongodb/).

```java
@Testcontainers
@SpringBootTest
class ProductRepositoryTest {

    @Container
    static MongoDBContainer mongo = new MongoDBContainer("mongo:7.0")
            .withReplicaSet();

    @DynamicPropertySource
    static void mongoProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.mongodb.uri", mongo::getReplicaSetUrl);
    }

    @Autowired
    private MongoClient client;

    @Test
    void abortsBothWrites() {
        MongoDatabase db = client.getDatabase("test");
        MongoCollection<Document> products = db.getCollection("products");
        MongoCollection<Document> audit = db.getCollection("audit");
        String id = UUID.randomUUID().toString();
        Document row = new Document("_id", id);

        try (ClientSession session = client.startSession()) {
            session.startTransaction();
            products.insertOne(session, row);
            audit.insertOne(session, row);
            session.abortTransaction();
        }

        assertThat(products.find(eq("_id", id)).first()).isNull();
        assertThat(audit.find(eq("_id", id)).first()).isNull();
    }
}
```

**Ключевые особенности `MongoDBContainer`:**
- **`withReplicaSet()`** – включает и инициализирует replica set из одного узла. MongoDB не поддерживает многодокументные транзакции на standalone-инстансе; change streams тоже требуют replica set или шардированный кластер. Одного узла достаточно для проверки API, но не для проверки отказоустойчивости. [MongoDB, transactions](https://www.mongodb.com/docs/v8.0/data-modeling/enforce-consistency/transactions/); [MongoDB, change streams](https://www.mongodb.com/docs/manual/changestreams/).
- **`getReplicaSetUrl()`** – после запуска возвращает URI вида `mongodb://host:port/test` с именем БД; вопреки названию, не добавляет параметр `replicaSet` и не включает replica set сам. Его можно передать в `spring.mongodb.uri`.
- **`getConnectionString()`** – возвращает базовый URI `mongodb://host:port` без имени БД. Инициализацию тестовых данных/индексов задают отдельно; сам контейнер не загружает произвольные JavaScript-скрипты автоматически. [Исходный код MongoDBContainer 2.0.5](https://raw.githubusercontent.com/testcontainers/testcontainers-java/2.0.5/modules/mongodb/src/main/java/org/testcontainers/mongodb/MongoDBContainer.java).

В Boot 4.1 URI задаёт `spring.mongodb.uri`. В Boot 3.5 использовалось `spring.data.mongodb.uri`. Для декларативного отката многодокументной операции также настройте менеджер транзакций MongoDB или используйте явную сессию драйвера. [Свойства Boot 4.1](https://docs.spring.io/spring-boot/4.1/reference/appendix/application-properties/index.html).

## Q12. (!) Как работают аннотации `@Testcontainers` и `@Container`?

```text
JUnit Jupiter выполняет один тестовый класс последовательно. В нём поле PostgreSQL помечено @Container,
ручных start и stop нет. Какое расширение должно владеть жизненным циклом и какая роль у каждой
аннотации?
```

```mermaid
flowchart LR
    J[JUnit Jupiter] --- T[Один тестовый класс]
    T --- F[Поле с Container]
```

`@Testcontainers` и `@Container` работают в паре: первая включает JUnit 5 Extension на классе, вторая помечает поля-контейнеры, которыми этот Extension будет управлять. В сумме они избавляют от ручных вызовов `start()`/`stop()` – контейнер сам поднимается перед тестами и гасится после.

```java
@Testcontainers  // (1) Активирует расширение
class DatabaseTest {

    @Container // (2) Помечает контейнер для управления
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    @Test
    void testQuery() {
        assertTrue(postgres.isRunning());
    }
}
```

**Как это работает по шагам:**
1. `@Testcontainers` регистрирует `TestcontainersExtension` для JUnit 5.
2. Extension через reflection находит все поля, помеченные `@Container`.
3. Перед тестами вызывает `container.start()` – и момент старта зависит от `static`: для `static`-поля это `@BeforeAll` (один раз на класс), для instance-поля – `@BeforeEach` (перед каждым тестом). Разницу разбираем в [Q13](#q13-в-чём-разница-между-static-и-instance-полями-с-container).
4. После тестов вызывает `container.stop()` – соответственно в `@AfterAll` или `@AfterEach`.

**Важно**: без зарегистрированного расширения метка `@Container` сама жизненным циклом не управляет – контейнер не будет ни запущен, ни остановлен автоматически.

## Q13. В чём разница между `static` и instance-полями с `@Container`?

```java
// JUnit Jupiter, стандартный режим PER_METHOD. Два теста выполняются последовательно.
// Внешних томов нет. Тесты не вызывают start() и stop() вручную.
// Сколько раз запустится каждый сервис и какие данные сможет увидеть следующий метод?

@Testcontainers
class LifecycleExample {
    @Container static PostgreSQLContainer db = new PostgreSQLContainer("postgres:16-alpine");
    @Container GenericContainer<?> redis = new GenericContainer<>("redis:7-alpine")
        .withExposedPorts(6379);
    @Test void first() {}
    @Test void second() {}
}
```

Один маленький модификатор `static` на поле с `@Container` определяет, как часто пересоздаётся контейнер, – а значит, и сколько секунд тратится впустую:

| Тип поля | Жизненный цикл | Когда использовать |
|----------|----------------|-------------------|
| `static` | Один контейнер на весь класс (`@BeforeAll` / `@AfterAll`) | Дорогие контейнеры (БД, Kafka) – чтобы не перезапускать |
| Instance | Новый контейнер для каждого теста (`@BeforeEach` / `@AfterEach`) | Нужна полная изоляция между тестами |

```java
@Testcontainers
class LifecycleExample {

    // Стартует ОДИН раз для всех тестов в классе
    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    // Стартует ЗАНОВО для каждого теста
    @Container
    GenericContainer<?> redis = new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);
}
```

В этом классе PostgreSQL стартует один раз, Redis дважды. Если первый метод зафиксирует строку в общей БД, второй сможет её прочитать. Ключ из первого Redis во втором контейнере не появится. Для общей БД выбирайте способ изоляции по границе транзакции. Spring откатит изменения внутри откатываемой тестовой транзакции. Записи, которые сервер зафиксировал отдельно при обработке HTTP-запроса, нужно очистить или разделить по тестовым данным.

Расширение запускает и останавливает instance-контейнер на каждый метод. При `PER_CLASS` тот же Java-объект поля может использоваться повторно. Новый контейнер также не изолирует внешний том или общее состояние сервиса. [Интеграция с Jupiter](https://java.testcontainers.org/test_framework_integration/junit_5/).

## Q14. Как управлять жизненным циклом контейнера вручную?

```text
Для одного класса JUnit Jupiter БД нужна обоим тестам. Сразу после запуска надо выполнить отдельную
подготовку, а после класса освободить контейнер. Контейнером владеет тестовый код, расширение
Testcontainers не зарегистрировано. Где расположить действия?
```

Иногда аннотации не подходят – например, при Singleton-паттерне или в не-JUnit фреймворках. Тогда контейнер поднимают и гасят явно: создаёшь поле, вызываешь `start()` в `@BeforeAll` и `stop()` в `@AfterAll`.

```java
class ManualLifecycleTest {

    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    @BeforeAll
    static void startContainer() throws SQLException {
        postgres.start();
        try (var db = DriverManager.getConnection(postgres.getJdbcUrl(),
                 postgres.getUsername(), postgres.getPassword());
             var sql = db.createStatement()) {
            sql.execute("CREATE TABLE orders (id bigint PRIMARY KEY)");
        }
    }

    @AfterAll
    static void stopContainer() {
        postgres.stop();
    }

    @Test
    void ordersStartEmpty() throws SQLException {
        assertEquals(0, countOrders());
    }

    @Test
    void insertCanBeRolledBack() throws SQLException {
        try (var db = DriverManager.getConnection(postgres.getJdbcUrl(),
                 postgres.getUsername(), postgres.getPassword());
             var sql = db.createStatement()) {
            db.setAutoCommit(false);
            assertEquals(1, sql.executeUpdate("INSERT INTO orders VALUES (42)"));
            db.rollback();
        }
        assertEquals(0, countOrders());
    }

    static int countOrders() throws SQLException {
        try (var db = DriverManager.getConnection(postgres.getJdbcUrl(),
                 postgres.getUsername(), postgres.getPassword());
             var sql = db.createStatement();
             var rows = sql.executeQuery("SELECT count(*) FROM orders")) {
            rows.next();
            return rows.getInt(1);
        }
    }
}
```

**Когда нужен ручной контроль:**
- Singleton-паттерн (контейнер на весь тестовый набор)
- Условный запуск (пропустить, если Docker недоступен)
- Кастомная инициализация (выполнить SQL/скрипт между `start()` и тестами)
- Использование с TestNG или другими фреймворками

**Назначьте одного владельца.** При зарегистрированном расширении поле `@Container` попадает под его управление. Если тест остановит общую БД раньше времени, следующий метод потеряет доступ. В [GenericContainer 2.0.5](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/core/src/main/java/org/testcontainers/containers/GenericContainer.java#L585-L616) повторный `stop()` при отсутствии ID просто возвращает управление. Опасен момент первой остановки.

## Q15. (!) Как подключить `Testcontainers` через `@DynamicPropertySource`?

```text
Spring Boot 4.1.1. PostgreSQL и Confluent Kafka запускает расширение JUnit Jupiter как static-контейнеры
до разрешения свойств. DataSource и KafkaTemplate создаёт Boot. Готовые адреса заранее неизвестны. Как
зарегистрировать значения для обоих клиентов?
```

`@DynamicPropertySource` – аннотация Spring Framework TestContext для регистрации динамических свойств до создания зависимых бинов в `ApplicationContext`. Статический метод получает `DynamicPropertyRegistry` и добавляет пары «ключ → `Supplier`»; поставщик вызывается при разрешении свойства. Механизм создавался для Testcontainers, но подходит и для других внешних ресурсов. [Spring Framework, dynamic property sources](https://docs.spring.io/spring-framework/reference/testing/testcontext-framework/ctx-management/dynamic-property-sources.html).

```java
@Testcontainers
@SpringBootTest
class OrderServiceTest {

    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    @Container
    static ConfluentKafkaContainer kafka = new ConfluentKafkaContainer(
            DockerImageName.parse("confluentinc/cp-kafka:7.6.0"));

    @DynamicPropertySource
    static void registerProperties(DynamicPropertyRegistry registry) {
        // PostgreSQL
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        // Kafka
        registry.add("spring.kafka.bootstrap-servers", kafka::getBootstrapServers);
    }
}
```

**Почему именно динамические свойства, а не `@TestPropertySource`?**
Контейнер стартует на случайном порту, поэтому JDBC URL известен только в рантайме. Прописать его статически – в `application.yml` или `@TestPropertySource` – нельзя: адрес появляется во время запуска контейнера. Обратите внимание, что в реестр кладут не готовые строки, а ссылки на методы (`postgres::getJdbcUrl`) – `Supplier`, который Spring вызовет при разрешении свойства; к этому моменту контейнер должен работать.

**Порядок выполнения:** метод регистрирует поставщиков свойств при подготовке тестового контекста; сами значения читаются при разрешении properties. Контейнер должен быть запущен к моменту вызова поставщика – в показанном варианте его жизненным циклом управляет JUnit Extension. Метод не следует описывать как безусловно вызываемый «после старта контейнера».

## Q16. (!) Что такое `@ServiceConnection` в Spring Boot 3.1+ и чем лучше `@DynamicPropertySource`?

```text
Spring Boot 4.1.1 и spring-boot-testcontainers, Testcontainers 2.0.5. Static PostgreSQLContainer ведёт
JUnit, клиент JDBC из автонастройки Boot. application-test.yml содержит старый JDBC URL. Как
автоматически связать клиента с контейнером и какой источник данных подключения получит приоритет?
```

`@ServiceConnection` появилась в Spring Boot 3.1 и регистрирует типизированные сведения о подключении через подходящую фабрику `ConnectionDetails`. Вместо десятка строк `registry.add(...)` – одна аннотация над полем.

**Вариант с `@DynamicPropertySource` в Boot 4.1:**

```java
@Container
static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

@DynamicPropertySource
static void props(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
    registry.add("spring.datasource.driver-class-name", postgres::getDriverClassName);
}
```

**С Spring Boot 3.1+ (`@ServiceConnection`):**

```java
@Container
@ServiceConnection
static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

// Всё! Никакого @DynamicPropertySource
```

**Как это работает.** За аннотацией стоит абстракция `ConnectionDetails` – type-safe замена строковым properties. Spring Boot смотрит на тип поля (`PostgreSQLContainer`, `KafkaContainer` и т.д.), находит подходящую фабрику и создаёт нужный `ConnectionDetails`-бин (`JdbcConnectionDetails`, `KafkaConnectionDetails`…). Дальше auto-configuration строит `DataSource`/`KafkaTemplate` уже из этого бина, минуя обычные `spring.*`-properties.

**Поддерживаемые контейнеры** (неполный список):

| Контейнер | Создаёт `ConnectionDetails` для |
|-----------|-------------------------------|
| `PostgreSQLContainer` | `JdbcConnectionDetails`, `R2dbcConnectionDetails` при наличии соответствующих типов и условий |
| `MySQLContainer` | `JdbcConnectionDetails` |
| `MongoDBContainer` | `MongoConnectionDetails` |
| `KafkaContainer` / `ConfluentKafkaContainer` | `KafkaConnectionDetails` |
| `GenericContainer` (Redis) | `DataRedisConnectionDetails` |
| `RabbitMQContainer` | `RabbitConnectionDetails` |
| `ElasticsearchContainer` | `ElasticsearchConnectionDetails` |

**Чем лучше `@DynamicPropertySource`:**
- **Меньше шаблонного кода** – одна аннотация вместо блока `registry.add(...)`.
- **Не нужно помнить имена properties** – `spring.datasource.url` или `spring.r2dbc.url`? `@ServiceConnection` подставит правильные сама.
- **Меньше шанс ошибиться** – опечатка в строковом ключе раньше молча ломала тест, теперь ключей просто нет.
- **Type-safe** – связь «контейнер → настройки» проверяется через `ConnectionDetails`, а не через строки.

**Когда `@DynamicPropertySource` всё ещё нужен:** нестандартный контейнер без готовой фабрики (`GenericContainer` под собственный сервис) или для дополнительных свойств приложения. Автонастройка отдаёт приоритет `ConnectionDetails` перед свойствами подключения. Для иной настройки измените детали либо выберите регистрацию свойств вместо service connection.

Аннотация требует тестовой зависимости `spring-boot-testcontainers` и поддерживаемой автонастройки. Жизненным циклом поля `@Container` в примере владеет расширение JUnit. Собственноручно созданный JDBC-клиент читает параметры из источника, который определяет его код. [Service Connections, Boot 4.1](https://docs.spring.io/spring-boot/4.1/reference/testing/testcontainers.html).

## Q17. Как использовать `@TestConfiguration` с `Testcontainers` в Spring Boot 3.1+?

```text
Два последовательных SpringBootTest в одной JVM импортируют одну конфигурацию бинов PostgreSQL и
Confluent Kafka. Ключ TestContext одинаков, контекст остаётся в кэше. Используются автонастроенные JDBC и
Kafka клиенты. Кто должен запускать и останавливать контейнеры?
```

Идея в том, чтобы описать контейнеры один раз как Spring-бины в `@TestConfiguration` и подключать этот класс в любой тест через `@Import`. Контейнеры становятся обычными бинами с `@ServiceConnection`, поэтому настройка подключения происходит автоматически, а дублировать объявления в каждом тесте больше не нужно.

```java
@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfig {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer("postgres:16-alpine");
    }

    @Bean
    @ServiceConnection
    ConfluentKafkaContainer kafkaContainer() {
        return new ConfluentKafkaContainer(DockerImageName.parse("confluentinc/cp-kafka:7.6.0"));
    }
}
```

**Использование в тестах:**

```java
@SpringBootTest
@Import(TestcontainersConfig.class)
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    void shouldCreateOrder() {
        // PostgreSQL и Kafka уже запущены и подключены
    }
}
```

**Использование для локальной разработки** (Spring Boot 3.1+):

```java
public class TestApplication {

    public static void main(String[] args) {
        SpringApplication.from(Application::main)
                .with(TestcontainersConfig.class)
                .run(args);
    }
}
```

Тот же `@TestConfiguration` переиспользуется и для локального запуска: `SpringApplication.from(...).with(...)` поднимает приложение с реальными контейнерами вместо локально установленных баз. Подробнее этот сценарий разобран в [Q18](#q18-как-запустить-spring-boot-приложение-с-testcontainers-для-локальной-разработки).

Boot запускает контейнеры-бины до зависимых бинов, а останавливает после их уничтожения. Пока контекст остаётся в кэше TestContext, контейнеры этого контекста работают. Другой ключ контекста, закрытие или отдельный JVM-процесс меняют границу переиспользования. [Lifecycle of managed containers](https://docs.spring.io/spring-boot/4.1/reference/testing/testcontainers.html).

## Q18. Как запустить Spring Boot приложение с `Testcontainers` для локальной разработки?

```text
Spring Boot 4.1.1, JDK 21, DevTools включён. Обычный production main менять нельзя. Локально нужно
запускать приложение с PostgreSQL из test classpath и сохранять данные при DevTools restart в той же JVM.
Что разместить в src/test/java?
```

Начиная со Spring Boot 3.1, `Testcontainers` пригоден не только для тестов, но и для **локальной разработки**. Идея: вместо того чтобы ставить PostgreSQL/Kafka/Redis на машину, кладёшь в `src/test/java` класс-запускатор, который стартует основное приложение, но подмешивает к нему конфигурацию контейнеров. Запускаешь – и получаешь полностью рабочее окружение из Docker, без локальных установок.

```java
// src/test/java/com/example/TestApplication.java
public class TestApplication {

    public static void main(String[] args) {
        SpringApplication.from(Application::main)
                .with(ContainersConfig.class)
                .run(args);
    }
}

@TestConfiguration(proxyBeanMethods = false)
class ContainersConfig {

    @Bean
    @ServiceConnection
    @RestartScope  // контейнер переживёт DevTools restart
    PostgreSQLContainer postgres() {
        return new PostgreSQLContainer("postgres:16-alpine");
    }
}
```

**Запуск**: `./gradlew bootTestRun` (Gradle) или `mvn spring-boot:test-run` (Maven).

**Зачем это нужно:**
- **Не ставить инфраструктуру руками** – `PostgreSQL`, `Redis`, `Kafka` поднимутся сами в Docker.
- **Одинаковое окружение у всей команды** – версии БД зашиты в код, а не «у кого что установлено».
- **`@RestartScope`** – контейнер переживает горячий рестарт `DevTools`. Без него DevTools restart пересоздаёт контейнерный бин вместе с контекстом, поэтому данные без внешнего тома теряются; с ним приложение перезапускается, а контейнер остаётся живым.
- **Инфраструктура описана в коде**, рядом с приложением, и эволюционирует вместе с ним.

[Development-time services, Boot 4.1](https://docs.spring.io/spring-boot/4.1/reference/features/dev-services.html).

## Q19. (!) Что такое Singleton Containers паттерн и зачем он нужен?

```text
Два последовательных SpringBootTest выполняются в одной JVM и одном classloader. Они используют один и
тот же закэшированный DataSource. PostgreSQL должен иметь стабильный endpoint до конца JVM. Что
произойдёт, если общий контейнер остановить после первого класса?
```

```mermaid
flowchart LR
    A[Первый SpringBootTest] --> C[Один кэшированный DataSource]
    B[Второй SpringBootTest] --> C
```

**Singleton Containers** – паттерн, при котором один контейнер поднимается на весь тестовый прогон и разделяется всеми тестовыми классами. Контейнер объявляют в базовом классе и стартуют в `static`-блоке; конкретные тесты наследуются от него и получают уже работающую инфраструктуру.

**Зачем он нужен.** `static @Container` экономит старты в пределах одного класса, но `@AfterAll` всё равно гасит контейнер – и следующий тестовый класс поднимает его заново. На большом наборе из десятков классов это десятки лишних стартов БД. Singleton решает это радикально: контейнер стартует один раз на инициализацию класса в данном classloader и живёт до её завершения, поэтому платишь за старт ровно один раз.

```java
// Базовый класс – контейнер стартует один раз
public abstract class AbstractIntegrationTest {

    static final PostgreSQLContainer POSTGRES;
    static final ConfluentKafkaContainer KAFKA;

    static {
        POSTGRES = new PostgreSQLContainer("postgres:16-alpine");
        KAFKA = new ConfluentKafkaContainer(DockerImageName.parse("confluentinc/cp-kafka:7.6.0"));

        // Старт всех контейнеров параллельно
        Startables.deepStart(POSTGRES, KAFKA).join();
    }

    @DynamicPropertySource
    static void registerProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.kafka.bootstrap-servers", KAFKA::getBootstrapServers);
    }
}
```

```java
// Конкретный тест наследует базовый класс
@SpringBootTest
class OrderServiceTest extends AbstractIntegrationTest {

    @Test
    void shouldCreateOrder() {
        // POSTGRES и KAFKA уже запущены
    }
}
```

**Критическая ошибка**: НЕ навешивайте `@Testcontainers` + `@Container` на singleton. Смысл паттерна – чтобы контейнер жил до конца JVM, а Extension как раз будет гасить его в `@AfterAll` после каждого класса. Первый же класс остановит общий контейнер, и все последующие упадут. Поэтому singleton стартуют вручную в `static`-блоке и не останавливают вовсе – за финальную уборку отвечает Ryuk.

**Когда использовать:**
- Много тестовых классов, все используют одну БД
- Старт контейнеров занимает значительное время
- Изоляция данных зависит от границ транзакций и параллельности. Общий `TRUNCATE` подходит для последовательных тестов; при параллельных записях используйте отдельные схемы или БД

**Бонус для Spring-тестов – кэш `ApplicationContext`.** Пересоздание Spring-контекста часто дороже старта самого контейнера. Общий базовый класс с единственным набором `@DynamicPropertySource` (см. Q15) даёт общий источник свойств. Spring переиспользует контекст при совпадении полного ключа кэша, пока запись не вытеснена или не закрыта. Если же каждый класс регистрирует свойства по-своему, кэш ломается и контекст пересобирается заново (подробнее об ускорении – в Q26).

## Q20. Как переиспользовать контейнеры между запусками тестов (`reusable containers`)?

```text
Два последовательных локальных запуска Java-тестов в разных JVM используют один Docker daemon.
Конфигурация PostgreSQL одинакова. Порт и состояние базы могут сохраниться; очистка данных и удаление
контейнера контролируются разработчиком. Как включается экспериментальный reuse?
```

**Reusable Containers** идут на шаг дальше singleton: контейнер переживает не только класс, но и весь прогон тестов. После завершения JVM он остаётся работать, а при следующем запуске тесты могут подключиться без нового старта. Это убирает старт контейнера из цикла «правка → тест» при локальной разработке.

**Шаг 1**: включить в `~/.testcontainers.properties`:

```properties
testcontainers.reuse.enable=true
```

**Шаг 2**: пометить контейнер:

```java
PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine")
        .withReuse(true);
postgres.start();
```

**Как это работает:**
1. При первом запуске контейнер стартует как обычно
2. После завершения тестов контейнер **не останавливается**
3. При следующем запуске `Testcontainers` находит уже работающий контейнер по хешу конфигурации
4. Тесты подключаются к уже запущенному контейнеру

**Ограничения и подводные камни:**
- **Данные сохраняются между запусками** – это плата за скорость. Тесты должны сами чистить состояние (`TRUNCATE`, откат транзакций), иначе прошлый прогон протечёт в текущий.
- **Несовместимо с `@Container`** – Extension всё равно остановит контейнер, и переиспользовать будет нечего. Reuse-контейнеры стартуют вручную.
Reuse экспериментален и не предназначен для CI. В той же JVM Ryuk продолжает убирать обычные зарегистрированные ресурсы. Для подходящего к переиспользованию контейнера обычная автоматическая уборка не применяется. Разработчик отвечает за очистку данных и удаление контейнера. Подключение без нового старта всё равно требует поиска контейнера и readiness-проверок. [Reusable Containers](https://java.testcontainers.org/features/reuse/).

## Q21. Как запускать тесты с `Testcontainers` параллельно?

```text
JUnit Jupiter выполняет два класса одновременно в одной JVM. У них один вручную запущенный PostgreSQL,
одинаковые ID и коммиты через HTTP. Добавить второй контейнер нельзя; обе проверки должны идти
параллельно. Как изолировать данные, если один класс сейчас очищает общую таблицу?
```

JUnit Jupiter умеет параллельно выполнять классы. Интеграция Testcontainers с Jupiter официально проверена для последовательного выполнения. Здесь один общий PostgreSQL поднимает код тестового набора до параллельной работы, без `@Container` на нём. Ограничьте число воркеров по ресурсам.

```properties
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=same_thread
junit.jupiter.execution.parallel.mode.classes.default=concurrent
```

Для двух одновременных HTTP-тестов выделите схемы `orders_a` и `orders_b`, настройте разные подключения приложения и примените одинаковую миграцию к обеим схемам. Если приложение держит один пул с общей схемой, одних схем на сервере мало. Заведите отдельный пул или контекст для каждой конфигурации либо изолируйте данные уникальными ключами, если весь путь обращения поддерживает такой контракт.

`TRUNCATE` общей таблицы перед тестом A не изолирует его от B. B может очистить таблицу после того, как A записал строку. `@Transactional` на тесте не откатывает HTTP-запрос, выполненный приложением в другой транзакции.

Контейнер на тест или воркер изолирует данные ценой CPU и RAM. Один контейнер с несколькими схемами экономит запуск, но сохраняет общие ресурсы сервера. Перед остановкой фикстуры дождитесь обоих классов. [JUnit Jupiter integration](https://java.testcontainers.org/test_framework_integration/junit_5/).

## Q22. (!) Что такое `WaitStrategy` и какие стратегии ожидания доступны?

```text
HTTP-фикстура слушает порт 8080 с 1-й секунды. GET /ready через опубликованный порт отвечает 503 до
загрузки справочника и 200 с 8-й секунды. Процесс остаётся running. Тестовая JVM может ждать до 30
секунд. По какому наблюдаемому событию разрешить запросы?
```

Startup check обычно подтверждает, что процесс работает. `WaitStrategy` определяет, когда клиент может начать работу. В Testcontainers 2.0.5 стандартная [HostPortWaitStrategy](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/core/src/main/java/org/testcontainers/containers/wait/strategy/HostPortWaitStrategy.java#L27-L58) проверяет набор портов, выбранный для проверки доступности. Если этот набор пуст, стандартное ожидание сразу завершается. Здесь в наборе только порт 8080. Успех TCP-соединения совместим с ответом HTTP 503.

**Доступные стратегии:**

| Стратегия | Описание | Когда использовать |
|-----------|----------|-------------------|
| `Wait.forListeningPort()` | Ждёт открытия TCP-порта | Простые сервисы (Redis, Memcached) |
| `Wait.forHttp("/health")` | Ждёт HTTP 200 на endpoint | Web-приложения, API |
| `Wait.forLogMessage(regex, times)` | Ждёт строку в логах контейнера | Сервисы без healthcheck |
| `Wait.forHealthcheck()` | Использует Docker `HEALTHCHECK` | Образы с встроенным healthcheck |
| `Wait.forSuccessfulCommand(cmd)` | Выполняет команду в контейнере | Кастомная проверка готовности |

**Примеры использования:**

```java
// HTTP healthcheck
new GenericContainer<>("billing-fixture:1.2")
    .withExposedPorts(8080)
    .waitingFor(Wait.forHttp("/ready")
        .forStatusCode(200)
        .withStartupTimeout(Duration.ofSeconds(30)));

// Ожидание строки в логах
new GenericContainer<>("elasticsearch:8.12.0")
    .waitingFor(Wait.forLogMessage(".*started.*\\n", 1));

// Комбинирование стратегий
new GenericContainer<>("billing-fixture:1.2")
    .withExposedPorts(8080)
    .waitingFor(new WaitAllStrategy()
        .withStrategy(Wait.forListeningPort())
        .withStrategy(Wait.forHttp("/ready").forStatusCode(200)));
```

**Типичная ошибка** – `Wait.forListeningPort()` для базы данных. Открытый порт ещё не значит, что БД готова: PostgreSQL может слушать сокет, пока внутри идёт recovery или инициализация, и первый же запрос упадёт. Для БД нужна проверка именно готовности принимать запросы. Хорошая новость: специализированные контейнеры (`PostgreSQLContainer`, `MySQLContainer`) уже подобрали правильную стратегию за вас – ручная настройка нужна в основном для `GenericContainer`.

В примере `Wait.forHttp("/ready").forStatusCode(200)` отпустит тест после HTTP 200. TCP-стратегия могла бы пропустить запросы уже на первой секунде. Для одноразовой миграции с ожидаемым завершением процесса используют one-shot startup check. [Startup checks and wait strategies](https://java.testcontainers.org/features/startup_and_waits/).

## Q23. Как настроить сеть между контейнерами?

```text
У приложения и PostgreSQL одна пользовательская Docker-сеть. Сетевой алиас БД db, внутренний порт 5432.
HTTP приложения слушает 8080, Docker host docker.example выделил порт 49152. Какой адрес используют
приложение и HTTP-клиент тестовой JVM?
```

```mermaid
flowchart LR
    J[Тестовая JVM] --- APP[Приложение]
    APP --- DB[PostgreSQL]
    N[Общая сеть] --- APP
    N --- DB
```

Тестовая JVM обращается к опубликованному порту через адрес Docker host. Контейнеры в общей пользовательской сети могут пользоваться DNS-алиасами и внутренними портами. Если приложение в одном контейнере должно ходить в базу в другом, их объединяют общей `Network` – тогда они оказываются в одной Docker-сети и общаются напрямую по DNS-именам.

```java
@Testcontainers
class MultiContainerNetworkTest {

    static Network network = Network.newNetwork();

    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine")
            .withNetwork(network)
            .withNetworkAliases("db");

    @Container
    static GenericContainer<?> app = new GenericContainer<>("my-app:latest")
            .withNetwork(network)
            .withNetworkAliases("app")
            .withExposedPorts(8080)
            .withEnv("DB_URL", "jdbc:postgresql://db:5432/test")
            .withEnv("DB_USER", postgres.getUsername())
            .withEnv("DB_PASSWORD", postgres.getPassword())
            .dependsOn(postgres);
}
```

**Ключевые моменты:**
- **`withNetworkAliases("db")`** – DNS-имя контейнера внутри сети. Соседи обращаются к нему по этому имени, а не по IP.
- **Внутри сети – оригинальные порты, не маппированные.** Это частая путаница: из теста идёшь на `getMappedPort()`, а контейнер-контейнеру – на родной порт (5432), потому что они в одной сети и проброс на хост им не нужен.
- **`dependsOn(container)`** – задаёт порядок старта, чтобы зависимый контейнер не поднялся раньше базы.
- **`Network.SHARED`** – готовая общая сеть для простых случаев, когда заводить свою `Network.newNetwork()` избыточно.

В примере адрес приложения из JVM равен `http://docker.example:49152`, а JDBC из приложения использует `jdbc:postgresql://db:5432/test`. В коде первый берут как `app.getHost()` плюс `app.getMappedPort(8080)`. Закрывайте созданную сеть после остановки обоих контейнеров либо оставьте зарегистрированную сеть штатной уборке при завершении сессии. [Networking](https://java.testcontainers.org/features/networking/).

## Q24. Как использовать модуль `docker-compose`?

```yaml
# Testcontainers 2.0.5, Compose V2. В файле два сервиса postgres и redis по одной реплике. Оба слушают
# стандартные порты внутри сети, ports в YAML отсутствует. JVM теста вне Compose. Как сделать доступным
# только PostgreSQL и получить его адрес после старта?

services:
  postgres:
    image: postgres:16-alpine
    environment:
      POSTGRES_DB: testdb
      POSTGRES_USER: test
      POSTGRES_PASSWORD: test
  redis:
    image: redis:7-alpine
```

`ComposeContainer` в Testcontainers 2.0.5 запускает стек через Compose V2. Внутри проекта сервисы видят друг друга по именам и внутренним портам. Для JVM снаружи `withExposedService` поднимает ambassador, который публикует выбранный порт. Секция `ports` в Compose-файле для этого не нужна.

```yaml
services:
  postgres:
    image: postgres:16-alpine
    environment:
      POSTGRES_DB: testdb
      POSTGRES_USER: test
      POSTGRES_PASSWORD: test
  redis:
    image: redis:7-alpine
```

```java
try (ComposeContainer stack = new ComposeContainer(
        DockerImageName.parse("docker:25.0.5"),
        new File("src/test/resources/compose-test.yml"))
        .withExposedService("postgres-1", 5432,
            Wait.forSuccessfulCommand(
                "pg_isready -h 127.0.0.1 -U test -d testdb"))) {
    stack.start();
    String url = "jdbc:postgresql://%s:%d/testdb".formatted(
        stack.getServiceHost("postgres-1", 5432),
        stack.getServicePort("postgres-1", 5432));
    try (var db = DriverManager.getConnection(url, "test", "test");
         var stmt = db.createStatement();
         var rows = stmt.executeQuery("SELECT 1")) {
        assertTrue(rows.next());
        assertEquals(1, rows.getInt(1));
    }
}
```

`postgres-1` идентифицирует первую реплику для API Testcontainers V2. Redis участвует в стеке, но этот пример его не публикует. При закрытии `stack` Testcontainers останавливает поднятый проект. Портовая готовность и готовность запроса могут отличаться. В примере проба ждёт PostgreSQL по TCP внутри контейнера, а JDBC-запрос дополнительно подтверждает доступ из JVM.

[Docker Compose Module](https://java.testcontainers.org/modules/docker_compose/).

## Q25. (!) Как интегрировать `Testcontainers` в `CI/CD` pipeline?

```text
Job на JDK 21 выполняется либо в GitHub Actions Ubuntu VM с Docker, либо в контейнере GitLab Kubernetes
runner. Во втором случае доступен отдельный Docker API с TLS и явно маршрутизируемый адрес published
ports; общего локального сокета нет. Кто создаёт контейнеры и кто отвечает за уборку?
```

Runner должен иметь доступ к Docker API и к опубликованным портам запускаемых сервисов. Уборка ресурсов зависит от того, кому принадлежит рантайм.

**Как даётся доступ к Docker в разных CI:**

| CI/CD система | Решение |
|---------------|---------|
| GitHub Actions | Docker доступен по умолчанию |
| GitLab CI | `docker:dind` service или socket mount |
| Jenkins | Docker agent или Docker socket mount |
| TeamCity | Docker build agents |

**GitHub Actions пример:**

```yaml
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          java-version: '21'
          distribution: 'temurin'
      - name: Run tests
        run: ./gradlew test
        # Docker доступен в ubuntu-latest из коробки
```

**GitLab CI с отдельным Docker API.** Runner передаёт `DOCKER_HOST=tcp://docker-ci.example:2376`, `DOCKER_TLS_VERIFY=1` и `DOCKER_CERT_PATH` с выделенными клиентскими сертификатами. Адрес, по которому JVM читает опубликованные порты, тоже должен быть доступен. Если он отличается от адреса, определённого библиотекой, задают `TESTCONTAINERS_HOST_OVERRIDE`. Если вместо выделенного API используется DinD, доступность сервиса, его права и жизненный цикл задаёт runner. Монтировать общий сокет имеет смысл только на изолированных доверенных исполнителях.

**Оптимизация для CI:**
- **Кэш Docker-образов** – registry mirror или pre-pull. В CI образ часто качается заново на каждом прогоне, и именно pull, а не сам тест, съедает минуты.
- **Testcontainers Cloud** – выносит Docker-демон в облако: образы качаются туда, а не на runner, и проблема Docker-in-Docker отпадает (см. [Q35](#q35-что-такое-testcontainers-cloud-и-когда-его-использовать)).
- **`TESTCONTAINERS_RYUK_DISABLED=true`** – уместно только при подтверждённой уборке ресурсов владельцем раннера. Удаление пода или job само по себе не удаляет контейнеры на внешнем Docker daemon.
- **Singleton-паттерн** – один контейнер на прогон вместо перезапуска под каждый тест-класс.

**Корпоративный registry и зеркалированные образы.** Если CI качает образы не с Docker Hub, а из внутреннего registry, специализированные контейнеры начнут отвергать «незнакомый» образ: `PostgreSQLContainer` проверяет, что образ совместим с `postgres`. Решение – `DockerImageName.parse("registry.company.com/mirror/postgres:16-alpine").asCompatibleSubstituteFor("postgres")`: ты явно декларируешь, что зеркалированный образ – тот же PostgreSQL. Приём работает для любого модуля и пригодится также при тестировании нескольких версий одного сервиса (см. Q31).

Подробнее о CI/CD pipeline в [Test Automation](test-automation-interview.md).

Для диагностики разделяйте доступ к Docker API, pull образа и связь из JVM с опубликованным сервисом. Это три разных проверки. [Docker, GitLab CI](https://www.docker.com/blog/running-testcontainers-tests-on-gitlab-ci/).

## Q26. Какие есть способы ускорить тесты с `Testcontainers`?

```text
В одной JVM классы идут последовательно с одинаковым ключом TestContext. Сейчас после каждого класса
контекст принудительно сбрасывают. Данные изолированы, общий контекст допустим, адреса обоих сервисов
постоянны до закрытия всех клиентов. Независимые старты занимают 8 и 12 с, CPU и RAM хватает на оба.
Холодный pull занимает ещё 35 с. Образы можно заранее разместить на том же daemon без повторной загрузки.
Как сократить время от начала тестовой стадии до её завершения?
```

Разделите замер на получение образов, запуск сервисов и создание клиентов. У каждой части свой способ ускорения.

**1. Singleton Containers** – один контейнер на весь тестовый набор:

```java
abstract class BaseIT {
    static final PostgreSQLContainer PG;
    static {
        PG = new PostgreSQLContainer("postgres:16-alpine");
        PG.start();
    }
}
```

**2. Параллельный старт контейнеров:**

```java
static {
    Startables.deepStart(postgres, kafka, redis).join();
}
```

**3. Лёгкие образы** – использовать `-alpine` варианты:

```java
// Сравните размер и совместимость с postgres:16 на своей архитектуре
new PostgreSQLContainer("postgres:16-alpine");
```

**4. Reusable Containers** – для локальной разработки:

```java
container.withReuse(true);
```

**5. Разделение тестов по уровням:**

```groovy
// build.gradle
tasks.named('test', Test) {
    useJUnitPlatform { excludeTags 'integration' }
}
tasks.register('integrationTest', Test) {
    testClassesDirs = sourceSets.test.output.classesDirs
    classpath = sourceSets.test.runtimeClasspath
    useJUnitPlatform { includeTags 'integration' }
}
```

**6. tmpfs для баз данных** – хранить данные в RAM:

```java
new PostgreSQLContainer("postgres:16-alpine")
    .withTmpFs(Map.of("/var/lib/postgresql/data", "rw"));
```

**Пример замера.** Последовательная подготовка занимает `35 + 8 + 12 = 55` с без учёта Spring. При тёплом кэше образов на том же daemon и параллельном старте ориентир составляет `max(8, 12) = 12` с плюс накладные расходы. Если те же 35 с на загрузку просто перенести в предыдущую последовательную стадию job, они останутся на критическом пути.

**7. Переиспользовать контекст Spring.** В условиях задачи можно убрать принудительный сброс. Один общий владелец из Q19 сохраняет оба сервиса до закрытия клиентов. Другой вариант показан в Q17, где контейнеры живут вместе с контекстом. При совпадении ключа, сохранении записи в кэше и работе в одной JVM следующий класс получит уже созданные бины. Разные свойства или наборы `@MockitoBean` могут изменить ключ. Если порт меняется, старый пул уже непригоден даже при том же ключе (Q32).

`tmpfs` расходует память, теряет данные при остановке и может использовать swap в зависимости от среды. Это уместно для одноразовой фикстуры, но не для проверки долговечности. В этом Gradle-примере `test` и `integrationTest` используют один test source set и делятся по тегу `integration`. Чтобы интеграционные проверки входили в `check`, добавьте зависимость между задачами. [Spring TestContext cache](https://docs.spring.io/spring-framework/reference/testing/testcontext-framework/ctx-management/caching.html).

## Q27. Какие ограничения и подводные камни есть у `Testcontainers`?

```text
Отдельный запуск CI упал ещё при pull образа. В другом запуске контейнеры стартовали, но второй метод
увидел строку первого в общей БД. Тесты идут последовательно, строки были закоммичены. Как различить
причины и какие настройки проверять?
```

Главный компромисс `Testcontainers` честный: за реализм платишь скоростью и зависимостью от Docker. Конкретно это проявляется так.

**Технические ограничения:**

1. **Docker обязателен** – без Docker или совместимой среды тесты не запустятся в принципе. В части корпоративных и managed-сред Docker запрещён или недоступен.
2. **Время старта** – цена зависит от образа, pull и readiness. На паре контейнеров незаметно, на десятках тест-классов без singleton – ощутимо.
3. **Потребление ресурсов** – RAM и CPU на каждый контейнер. На CI-runner'е с жёсткими лимитами это упирается в OOM или замедление всего прогона.
4. **Нестабильность в CI** – pull образов по сети, таймауты Docker. Тест может «моргнуть» не из-за кода, а из-за инфраструктуры, и это бьёт по доверию к красно-зелёному статусу.

**Подводные камни:**

| Проблема | Решение |
|----------|---------|
| Порт уже занят | Всегда используйте рандомные порты (`getMappedPort`) |
| Данные протекают между тестами | Удаляйте закоммиченные строки перед следующим методом или разделяйте данные. Откат помогает только в пределах тестовой транзакции |
| `@Container` + Singleton = контейнер остановлен | Не смешивайте паттерны (см. [Q19](#q19--что-такое-singleton-containers-паттерн-и-зачем-он-нужен)) |
| Образ не найден / pull timeout | Используйте `ImagePullPolicy` или зеркало registry |
| Ryuk удаляет контейнеры преждевременно | Сверьте сессию, состояние Ryuk и доступ к Docker API. Отключайте его при наличии внешней уборки |
| Тесты зависят от порядка выполнения | Каждый тест должен быть самодостаточным |

**Когда НЕ использовать `Testcontainers`:**
- Быстрые unit-тесты бизнес-логики – используйте моки
- Простые CRUD без специфики SQL-диалекта – `H2` может быть достаточно
- Среда без Docker (некоторые CI, корпоративные ограничения)
- Smoke-тесты в production – используйте реальную инфраструктуру

## Q28. Как использовать `ElasticsearchContainer` в тестах?

```text
Spring Boot 4.1.1, Java-клиент и сервер Elasticsearch 9.4.5, Testcontainers 2.0.5. В изолированной
HTTP-фикстуре security отключена. JVM вне Docker, порт назначен при запуске. В свежем индексе
save(product, RefreshPolicy.NONE) завершился успешно. До первого поиска refresh не происходил.
Запрос по точной категории документа вернул пустой список. Как задать URI и обеспечить видимость
записи к моменту проверки, если периодическое обновление индекса включено?
```

`ElasticsearchContainer` (модуль `org.testcontainers:testcontainers-elasticsearch` в Testcontainers Java 2.0.5, класс `org.testcontainers.elasticsearch.ElasticsearchContainer`) поднимает настоящий Elasticsearch-узел. Это позволяет проверять анализаторы, маппинги и запросы на нужной версии движка. Статический `@Container` подключают к Spring через `@DynamicPropertySource` (`spring.elasticsearch.uris`) либо `@ServiceConnection`. В 1.x модуль назывался `org.testcontainers:elasticsearch`. [Testcontainers, Elasticsearch module](https://java.testcontainers.org/modules/elasticsearch/); [переход на 2.0](https://github.com/testcontainers/testcontainers-java/releases/tag/2.0.0).

В Elasticsearch 8+ security и HTTPS включены по умолчанию. Если конкретный HTTP-тест сознательно не проверяет безопасность, их можно отключить в тестовом контейнере; для проверки защищённого подключения настройте клиент с учётными данными и CA контейнера. `ElasticsearchContainer` сам задаёт `discovery.type=single-node`, повторять это в тесте не требуется. Адрес формируйте через `getHttpHostAddress()`, который учитывает фактический хост и проброшенный порт. [Документация модуля](https://java.testcontainers.org/modules/elasticsearch/); [исходный код 2.0.5](https://raw.githubusercontent.com/testcontainers/testcontainers-java/2.0.5/modules/elasticsearch/src/main/java/org/testcontainers/elasticsearch/ElasticsearchContainer.java).

В [Boot 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/platform/spring-boot-dependencies/build.gradle#L401) клиент версии 9.4.5. Для теста выбран такой же сервер. Ошибка совместимости REST API проявилась бы уже при обращении к серверу. Здесь запись подтверждена, но поиск пока видит предыдущую версию индекса.

`ProductSearchRepository` расширяет `ElasticsearchRepository<ProductDocument, String>`. В [SimpleElasticsearchRepository 6.1.1](https://github.com/spring-projects/spring-data-elasticsearch/blob/6.1.1/src/main/java/org/springframework/data/elasticsearch/repository/support/SimpleElasticsearchRepository.java) обычный `save(product)` при незаданной политике шаблона сам вызывает обновление индекса. В перегрузке с `RefreshPolicy.NONE` этого шага нет. После записи можно явно вызвать `refresh()` для нужного индекса. Другой путь при включённом периодическом обновлении состоит в том, чтобы сразу записывать с `RefreshPolicy.WAIT_UNTIL` и дождаться видимости в рамках вызова. [Параметр refresh](https://www.elastic.co/docs/reference/elasticsearch/rest-apis/refresh-parameter), [видимость при поиске](https://www.elastic.co/docs/manage-data/data-store/near-real-time-search).

```java
@SpringBootTest
@Testcontainers
class ProductSearchRepositoryTest {

    @Container
    static ElasticsearchContainer elasticsearch =
        new ElasticsearchContainer(
            DockerImageName.parse("docker.elastic.co/elasticsearch/elasticsearch:9.4.5"))
        .withEnv("xpack.security.enabled", "false")
        .withEnv("xpack.security.transport.ssl.enabled", "false")
        .withEnv("xpack.security.http.ssl.enabled", "false");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.elasticsearch.uris",
            () -> "http://" + elasticsearch.getHttpHostAddress());
    }

    @Autowired
    private ProductSearchRepository searchRepository;

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    @BeforeEach
    void setUp() {
        // Создаём индекс перед каждым тестом
        IndexOperations indexOps = elasticsearchOperations.indexOps(ProductDocument.class);
        if (!indexOps.exists()) {
            indexOps.createWithMapping();
        }
    }

    @AfterEach
    void tearDown() {
        // Очищаем данные
        elasticsearchOperations.indexOps(ProductDocument.class).delete();
    }

    @Test
    void shouldIndexAndSearchProducts() {
        // Given
        ProductDocument product = new ProductDocument("1", "Spring Boot in Action", "programming");
        searchRepository.save(product, RefreshPolicy.NONE);

        // Делаем запись видимой до поиска
        elasticsearchOperations.indexOps(ProductDocument.class).refresh();

        // When
        List<ProductDocument> results = searchRepository.findByNameContaining("Spring");

        // Then
        assertThat(results).hasSize(1)
            .extracting(ProductDocument::getName)
            .containsExactly("Spring Boot in Action");
    }

    @Test
    void shouldSearchByCategory() {
        searchRepository.saveAll(List.of(
            new ProductDocument("1", "Spring Boot", "programming"),
            new ProductDocument("2", "Clean Code", "programming"),
            new ProductDocument("3", "Design Thinking", "management")
        ), RefreshPolicy.WAIT_UNTIL);

        List<ProductDocument> results = searchRepository.findByCategory("programming");

        assertThat(results).hasSize(2);
    }
}
```

### Spring Boot 3.1+ через `@ServiceConnection`

```java
@Container
@ServiceConnection
static ElasticsearchContainer elasticsearch =
    new ElasticsearchContainer("docker.elastic.co/elasticsearch/elasticsearch:9.4.5")
    .withEnv("xpack.security.enabled", "false")
    .withEnv("xpack.security.transport.ssl.enabled", "false")
    .withEnv("xpack.security.http.ssl.enabled", "false");
// Spring Boot создаёт ElasticsearchConnectionDetails для клиента
```

В HTTP-фикстуре `getHttpHostAddress()` возвращает `host:port`. В варианте с динамическими свойствами схема `http://` добавляется в URI. Вариант с `@ServiceConnection` заменяет регистрацию свойств в том же классе с `@Testcontainers`. Методы выполняются последовательно, так как создают и удаляют общий индекс. Первый тест обновляет индекс явно, второй ждёт обновления при записи всей партии.

## Q29. Как тестировать отказоустойчивость с `Toxiproxy`?

```text
Тест сам запускает и закрывает изолированную фикстуру. JVM обращается к PostgreSQL через отдельный TCP-
прокси, оба контейнера в общей сети. После успешного SELECT 1 нужно задержать ответы БД на 500 мс. Read
timeout клиента 2 с. Как поставить и снять задержку и какой сигнал измерить?
```

Toxiproxy изменяет трафик только для клиентов, подключённых через прокси. Для Testcontainers Java 2.0.5 используйте модуль `testcontainers-toxiproxy` и класс `org.testcontainers.toxiproxy.ToxiproxyContainer`. Управляющий порт нужен тестовой JVM для вызова `ToxiproxyClient`, а отдельный опубликованный порт передаёт JDBC-трафик. В 1.x был другой API (`getProxy` и `ContainerProxy`).

В примере прокси слушает `8666` в своей сети и направляет трафик на `db:5432`. JVM получает адрес и маппинг порта прокси. До добавления задержки `SELECT 1` должен успешно пройти через этот маршрут. Следующий запрос с задержкой ответов на 500 мс и JDBC `socketTimeout=2` тоже ожидаемо возвращает `1`. Снимите задержку в `finally`, а число попыток, факт восстановления и время запроса проверяйте как отдельные наблюдения.

```java
try (Network net = Network.newNetwork();
     PostgreSQLContainer db = new PostgreSQLContainer("postgres:16-alpine")
         .withNetwork(net).withNetworkAliases("db");
     ToxiproxyContainer tox = new ToxiproxyContainer(
         "ghcr.io/shopify/toxiproxy:2.5.0").withNetwork(net)) {
    db.start();
    tox.start();
    Proxy proxy = new ToxiproxyClient(tox.getHost(), tox.getControlPort())
        .createProxy("postgres", "0.0.0.0:8666", "db:5432");
    String url = "jdbc:postgresql://%s:%d/%s?socketTimeout=2".formatted(
        tox.getHost(), tox.getMappedPort(8666), db.getDatabaseName());
    try (var connection = DriverManager.getConnection(
             url, db.getUsername(), db.getPassword());
         var statement = connection.createStatement()) {
        long start = System.nanoTime();
        try (var baseline = statement.executeQuery("SELECT 1")) {
            assertTrue(baseline.next());
            assertEquals(1, baseline.getInt(1));
        }
        long normal = System.nanoTime() - start;
        Toxic delay = proxy.toxics().latency("response-delay", ToxicDirection.DOWNSTREAM, 500);
        try {
            start = System.nanoTime();
            try (var result = statement.executeQuery("SELECT 1")) {
                assertTrue(result.next());
                assertEquals(1, result.getInt(1));
            }
            long slow = System.nanoTime() - start;
            assertTrue(slow - normal >= Duration.ofMillis(400).toNanos());
        } finally {
            delay.remove();
        }
    }
}
```

Оба замера идут по одному соединению. Создание правила в интервал не входит. Фикстура допускает разброс разности до 100 мс вниз от заданной задержки. Если задержка вовсе не действует и оба запроса занимают по 10 мс, проверка значения пройдёт, а проверка разности упадёт. На шумном runner прогрейте соединение и сравните медианы нескольких повторов. Таймаут чтения 2 с оставляет запас для ответа с задержкой 500 мс. Отдельно проверяют таймаут при более долгой задержке, число повторов и восстановление после снятия правила.

[Testcontainers, Toxiproxy](https://java.testcontainers.org/modules/toxiproxy/).

## Q30. (!) Как использовать `LocalStack` для тестирования `AWS`-сервисов?

```text
Spring Boot 4.1.1. Сервис создаёт AWS SDK v2 клиенты S3 и SQS из собственных свойств aws.*. В тесте
LocalStack 4.12.0 и Testcontainers 2.0.5, доступ к AWS исключён. Как направить оба клиента в фикстуру и
что проверить после записи файла и публикации?
```

LocalStack поднимает реализации AWS API внутри тестовой среды. В этой фикстуре Spring Boot создаёт сервис через AWS SDK v2, а `@DynamicPropertySource` передаёт его собственной конфигурации endpoint, регион и тестовые реквизиты. Для Testcontainers Java 2.0.5 используйте `org.testcontainers:testcontainers-localstack` и `org.testcontainers.localstack.LocalStackContainer`.

```java
@Container
static final LocalStackContainer aws =
    new LocalStackContainer("localstack/localstack:4.12.0")
        .withServices("s3", "sqs");

@DynamicPropertySource
static void awsProperties(DynamicPropertyRegistry registry) {
    registry.add("aws.region", aws::getRegion);
    registry.add("aws.accessKey", aws::getAccessKey);
    registry.add("aws.secretKey", aws::getSecretKey);
    registry.add("aws.s3.endpoint", () -> aws.getEndpoint().toString());
    registry.add("aws.sqs.endpoint", () -> aws.getEndpoint().toString());
}
```

Эти ключи принадлежат приложению из условия. Его фабрика должна явно ставить `endpointOverride`, `StaticCredentialsProvider` и `region` для обоих клиентов. Для S3 по адресу без DNS для bucket-поддоменов включите path-style, как в Q40. Фикстура создаёт бакет `test-bucket` и очередь `orders` до вызова приложения, передаёт ему имя бакета и URL очереди, возвращённый `createQueue`. URL очереди должен быть достижим из JVM при выбранных настройках LocalStack. При асинхронной публикации ждите сообщение ограниченное время, проверьте его ключ и удалите по receipt handle. Созданные самим тестом SDK-клиенты закрываются владельцем.

После `uploadAndNotify` сравните скачанные байты с исходными и убедитесь, что в SQS пришло событие о том же ключе. Это проверка схемы интеграции приложения с эмулятором. IAM, квоты, региональные свойства и доставка в реальном AWS требуют отдельных проверок.

[Testcontainers, LocalStack](https://java.testcontainers.org/modules/localstack/) и [Spring Cloud AWS, закрепление LocalStack 4.12.0](https://docs.awspring.io/spring-cloud-aws/docs/4.1.1/reference/html/index.html#testing).

## Q31. Как тестировать с несколькими версиями одного сервиса?

```text
На JDK 21 и Testcontainers 2.0.5 нужно прогнать тот же набор SQL-миграций и проверку JSONB на PostgreSQL
13 и 16. Выбранная версия Flyway с модулем PostgreSQL поддерживает обе версии. В runner хватает памяти
только на одну БД. Для каждой версии нужна чистая база без общих томов. После миграций таблица
users(id int, metadata jsonb) пуста. В неё вставляют (1, {"role":"admin","active":true}) и
(2, {"role":"user"}). Как на каждой версии проверить SELECT id FROM users WHERE metadata @>
'{"role":"admin"}'::jsonb и изолировать запуски?
```

Иногда надо доказать, что код работает на нескольких версиях БД – например, при миграции с PostgreSQL 13 на 16 или когда библиотека/сервис должны поддерживать целый диапазон. Приём: параметризованный тест, где версия образа – это параметр, а контейнер создаётся прямо в `try-with-resources`, чтобы каждая версия поднималась и гасилась изолированно.

```java
@Execution(ExecutionMode.SAME_THREAD)
@ParameterizedTest
@MethodSource("postgresVersions")
void shouldWorkWithAllSupportedPostgresVersions(String version) throws Exception {
    try (PostgreSQLContainer postgres = new PostgreSQLContainer(
            DockerImageName.parse("postgres:" + version))) {
        postgres.start();

        // Создаём DataSource для конкретной версии
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(postgres.getJdbcUrl());
        config.setUsername(postgres.getUsername());
        config.setPassword(postgres.getPassword());

        try (HikariDataSource dataSource = new HikariDataSource(config)) {
            // Запускаем Flyway миграции
            Flyway.configure()
                .dataSource(dataSource)
                .load()
                .migrate();

            try (Connection conn = dataSource.getConnection();
                 Statement sql = conn.createStatement()) {
                try (ResultSet rs = sql.executeQuery("SELECT version()")) {
                    assertTrue(rs.next());
                    assertTrue(rs.getString(1).startsWith(
                        "PostgreSQL " + version.split("-")[0] + "."));
                }
                sql.executeUpdate("""
                    INSERT INTO users (id, metadata) VALUES
                      (1, '{"role":"admin","active":true}'),
                      (2, '{"role":"user"}')
                    """);
                try (ResultSet ids = sql.executeQuery("""
                    SELECT id FROM users WHERE metadata @> '{"role":"admin"}'::jsonb
                    """)) {
                    assertTrue(ids.next());
                    assertEquals(1, ids.getInt(1));
                    assertFalse(ids.next());
                }
            }
        }
    }
}

static Stream<String> postgresVersions() {
    return Stream.of("13-alpine", "16-alpine");
}
```

`SELECT version()` проверяет выбор движка. В запросе `@>` проверяет включение объекта. Дополнительное поле `active` у первой строки не мешает совпадению. Равенство JSONB вместо включения дало бы пустой результат. Последний `assertFalse` исключает лишние строки. В каждой итерации сначала закрываются JDBC-ресурсы и пул, затем контейнер. `SAME_THREAD` сериализует итерации этого метода. Для общего лимита памяти выделите матрице отдельную задачу без конкурирующих тестов и параллельных JVM. Для Flyway 10+ подключите `flyway-database-postgresql` и проверьте поддержку обеих версий.

## Q32. Как организовать базовый класс для интеграционных тестов с `Testcontainers`?

```java
// Spring Boot 4.1.1, Jupiter PER_METHOD, Testcontainers 2.0.5. В одной JVM два наследника
// идут последовательно с одним ключом TestContext. Расширение запустило БД на порту хоста
// 49152, Spring создал JDBC-пул. После первого класса расширение остановило БД.
// Контекст остался в кэше. Для второго класса расширение запустило БД на порту 49177.
// Какой адрес использует пул во втором классе и как согласовать сроки жизни ресурсов?

@SpringBootTest
@Testcontainers
abstract class BaseIT {
    @Container
    static PostgreSQLContainer db = new PostgreSQLContainer("postgres:16-alpine");

    @DynamicPropertySource
    static void database(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", db::getJdbcUrl);
        registry.add("spring.datasource.username", db::getUsername);
        registry.add("spring.datasource.password", db::getPassword);
    }
}
```

При первом создании пула Spring запросил URL у поставщика и настроил пул на порт `49152`. Повторное использование контекста возвращает тот же пул. Даже если новый вызов `db.getJdbcUrl()` уже показывает `49177`, существующий пул продолжает открывать соединения на `49152`. Новое значение свойства само по себе не перенастраивает созданный клиент.

Можно удалить контекст из кэша после класса, как в примере ниже. Если создание контекста дорого, передайте контейнеры самому Spring (Q17) или сохраните адреса до закрытия клиентов через общего владельца (Q19). В этих вариантах расширение не должно останавливать общую БД между классами.

```java
// Абстрактный базовый класс
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
@Testcontainers
public abstract class BaseIntegrationTest {

    // static @Container: один контейнер на тест-класс;
    // Extension остановит его после каждого класса
    @Container
    protected static PostgreSQLContainer postgres =
        new PostgreSQLContainer("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Container
    protected static ConfluentKafkaContainer kafka =
        new ConfluentKafkaContainer(DockerImageName.parse("confluentinc/cp-kafka:7.4.0"));

    @Container
    protected static GenericContainer<?> redis =
        new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    // Регистрация свойств один раз
    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);

        registry.add("spring.kafka.bootstrap-servers", kafka::getBootstrapServers);

        registry.add("spring.data.redis.host", redis::getHost);
        registry.add("spring.data.redis.port",
            () -> redis.getMappedPort(6379));
    }

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    // Хелпер для выполнения аутентифицированных запросов
    protected MockHttpServletRequestBuilder authenticatedGet(String url) {
        return get(url).header("Authorization", "Bearer " + getTestToken());
    }

    protected MockHttpServletRequestBuilder authenticatedPost(String url, Object body)
            throws JsonProcessingException {
        return post(url)
            .header("Authorization", "Bearer " + getTestToken())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(body));
    }

    @Autowired
    protected TestTokenFixture tokenFixture;

    private String getTestToken() {
        // Возвращаем JWT-токен для тестов
        return tokenFixture.issueFor("test-user");
    }
}

// Конкретные тесты наследуют базовый класс
class OrderControllerTest extends BaseIntegrationTest {

    @Test
    void shouldCreateOrder() throws Exception {
        CreateOrderRequest request = new CreateOrderRequest(1L, BigDecimal.TEN);

        mockMvc.perform(authenticatedPost("/api/v1/orders", request))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.status").value("PENDING"));
    }
}

class ProductControllerTest extends BaseIntegrationTest {

    @Test
    void shouldGetProduct() throws Exception {
        mockMvc.perform(authenticatedGet("/api/v1/products/1"))
            .andExpect(status().isOk());
    }
}
```

Такой вариант с `@Container` – это НЕ полноценный Singleton Containers: контейнеры живут в пределах одного тест-класса и пересоздаются для каждого подкласса. При этом Spring может переиспользовать `ApplicationContext` между подклассами со старым адресом контейнера. Если динамические свойства меняются между подклассами, [Spring рекомендует `@DirtiesContext` на базовом классе](https://docs.spring.io/spring-framework/reference/testing/testcontext-framework/ctx-management/dynamic-property-sources.html), чтобы каждый подкласс получил новый контекст; это увеличит время тестов. Если нужен один контейнер на весь прогон, убери `@Testcontainers`/`@Container` и стартуй его вручную в `static`-блоке – тогда он переживёт все классы до конца JVM. Подробный разбор – см. Q19.

**На собеседовании** стоит показать, что вы понимаете trade-off: `Testcontainers` даёт уверенность в интеграции ценой скорости и инфраструктурных требований. Хороший инженер знает, где провести границу между unit и интеграционными тестами (подробнее в [Стратегии тестирования](test-strategies-interview.md)).

---

Пример использует `MockMvc` и тестовый `TestTokenFixture`, соответствующий конфигурации безопасности приложения. `@DirtiesContext(AFTER_CLASS)` показан намеренно: второй класс строит новый `DataSource` под новый порт. При стабильном общем endpoint из Q19 или контейнерах-бинах из Q17 этот сброс может не понадобиться.

## Q33. Что такое Ryuk и как он управляет cleanup контейнеров?

```text
Один Docker daemon обслуживает две JVM с разными идентификаторами сессии Testcontainers. Ryuk включён,
Docker API и служебный контейнер остаются доступны. Первая JVM аварийно завершилась. Какие ресурсы может
удалить Ryuk и почему вторая сессия продолжает работать?
```

Ryuk работает в Docker рядом с тестовыми ресурсами. Testcontainers регистрирует фильтры уборки через служебное TCP-соединение. В Java 2.0.5 фильтр по умолчанию включает общий label библиотеки и `org.testcontainers.sessionId` текущей сессии. Для отдельных ресурсов могут регистрироваться дополнительные фильтры.

Если первая JVM аварийно завершилась, Ryuk после обнаружения потери клиента и своего периода ожидания убирает подходящие ресурсы через Docker API. Контейнеры другой JVM с другим session ID под этот фильтр не попадают. Явный `stop()`, shutdown hook и Ryuk решают разные задачи. Ryuk помогает при гибели JVM, пока сам работает, видит Docker API и получил фильтры. Одновременная потеря Ryuk или недоступность Docker API оставляет уборку инфраструктуре.

В 2.0.5 для отключения используют переменную окружения `TESTCONTAINERS_RYUK_DISABLED=true`, если другой владелец гарантирует cleanup. `ryuk.disabled=true` в пользовательском файле и Java system property не заменяют её. Обычно контейнер и образ подбираются самой библиотекой; для зеркалирования используйте настройки подстановки имён образов. Для диагностики проверьте логи Ryuk, связность с JVM, разрешения Docker API и метки ресурсов.

[Конфигурация Testcontainers](https://java.testcontainers.org/features/configuration/#disabling-ryuk), [ResourceReaper 2.0.5](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/core/src/main/java/org/testcontainers/utility/ResourceReaper.java), [RyukResourceReaper 2.0.5](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/core/src/main/java/org/testcontainers/utility/RyukResourceReaper.java).

## Q34. Как использовать `WireMock` как Testcontainer для моков внешних HTTP API?

```text
Тестовая JVM вызывает PaymentClient.charge(42) один раз. Клиент сам сериализует запрос.
В новом WireMock с пустым журналом единственный стаб отвечает HTTP 200 и {"transactionId":"tx-123"}
только на POST /charge с JSON {"orderId":42}. К моменту проверки клиент завершил все попытки.
Как направить клиента на фикстуру и проверить ответ, тело и ровно один POST на этот путь?
```

WireMock в контейнере принимает реальные HTTP-запросы и отвечает по заданному сценарию. Это позволяет проверить кодирование запроса, заголовки, настройки клиента и обработку таймаутов. Поведение настоящего внешнего сервиса такой тест не подтверждает.

Ниже обычный `GenericContainer` в Testcontainers 2.0.5 и Java-клиент WireMock 3.13.1. Отдельный модуль `org.wiremock.integrations.testcontainers:wiremock-testcontainers-module` также существует. Если он используется, сверяйте версию модуля и методы `getBaseUrl()` и загрузки mappings. В изолированном тесте платёжный клиент направлен только на фикстуру.

```java
try (GenericContainer<?> mock = new GenericContainer<>("wiremock/wiremock:3.13.1")
        .withExposedPorts(8080)
        .waitingFor(Wait.forHttp("/__admin/mappings").forStatusCode(200))) {
    mock.start();
    String host = mock.getHost();
    int port = mock.getMappedPort(8080);
    WireMock admin = new WireMock(host, port);
    admin.register(post(urlEqualTo("/charge"))
        .withRequestBody(equalToJson("{\"orderId\":42}"))
        .willReturn(okJson("{\"transactionId\":\"tx-123\"}")));

    URI baseUrl = URI.create("http://%s:%d".formatted(host, port));
    PaymentClient client = new PaymentClient(baseUrl);
    var charge = client.charge(42);

    assertEquals("tx-123", charge.transactionId());
    admin.verifyThat(1, postRequestedFor(urlPathEqualTo("/charge")));
    admin.verifyThat(1, postRequestedFor(urlEqualTo("/charge"))
        .withRequestBody(equalToJson("{\"orderId\":42}")));
}
```

У учебного `PaymentClient` конструктор принимает базовый URI, а `charge` возвращает разобранный ответ и требует HTTP 200. Строгий стаб подтверждает совпадение хотя бы одного запроса. Если клиент сначала отправил неправильное тело, а затем повторил вызов с правильным, проверка по телу найдёт одно совпадение. Проверка всех POST по пути обнаружит оба вызова. Порядок полей JSON здесь несущественен.

Стаб можно загрузить из JSON в `/home/wiremock/mappings/` образа. При общем сервере изолируйте журнал и mappings. Для отдельного теста повторов можно задать [сценарий WireMock](https://wiremock.org/docs/stateful-behaviour/) с первым ответом 503 и последующим 200 и проверить число попыток по контракту клиента.

[WireMock Docker](https://wiremock.org/docs/standalone/docker/), [WireMock и Testcontainers](https://wiremock.org/docs/solutions/testcontainers/).

## Q35. Что такое `Testcontainers Cloud` и когда его использовать?

```text
На CI запрещён локальный Docker, но разрешено установить Cloud Agent и обращаться к Testcontainers Cloud.
Тестовая JVM остаётся в job и использует динамические адреса контейнеров. Какие компоненты выполняются на
разных сторонах и что требуется для запуска?
```

**Testcontainers Cloud** – managed-сервис, который выносит сам Docker-демон в облако: контейнеры крутятся на удалённых мощностях, а не на твоей машине или CI-агенте. Прелесть в прозрачности – код тестов не меняется ни на строку, библиотека просто направляет вызовы Docker API в облако вместо локального сокета. Для теста контейнер выглядит как обычный, хотя физически живёт где-то ещё.

**Архитектура:**

```
CI-агент (без Docker!)          Testcontainers Cloud
┌─────────────────────┐         ┌───────────────────────┐
│  JVM-тест           │ ←────→  │  Docker daemon         │
│  Testcontainers API │  TCP    │  PostgreSQL container  │
│  (без docker.sock)  │         │  Kafka container       │
└─────────────────────┘         └───────────────────────┘
```

**Настройка.** CI запускает Cloud Agent до тестов. Токен service account передают из хранилища секретов в `TC_CLOUD_TOKEN`. Агент настраивает подключение Testcontainers. JVM исполняет тесты в job, удалённая среда поднимает контейнеры и предоставляет доступ к их опубликованным портам через агент. При миграции проверьте доступность образов из удалённой среды, файловые монтирования и лимит параллельных окружений.

```java
// Код тестов не меняется! Прозрачная замена
@Container
static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16");
// Работает и локально (docker), и в TC Cloud (remote)
```

**Когда использовать:**
- CI-агенты без Docker (GitHub Actions с ограничениями, serverless runners)
- Docker-in-Docker вызывает проблемы (Kubernetes CI, GitLab Shared Runners)
- Нужно масштабировать параллельные тесты на много агентов
- Корпоративные ограничения на Docker на рабочих машинах

**Когда НЕ нужен:**
- Локальная разработка с установленным Docker
- CI с полным доступом к Docker daemon
- Проекты с небольшим числом контейнерных тестов (overhead не оправдан)

[Testcontainers Cloud, агент и настройки CI](https://testcontainers.com/cloud/docs/).

---

## Q36. Как использовать `DockerComposeContainer` – плюсы и минусы?

```text
Старый suite Testcontainers 2.0.5 использует DockerComposeContainer. Внутренний Compose V1 больше
недоступен, но в CI есть Docker CLI с Compose V2. Файл описывает общую топологию PostgreSQL и Redis. Как
сохранить файл и переключить способ запуска?
```

`DockerComposeContainer` использует Compose V1. Если файл уже содержит нужную топологию, оставьте его и перейдите на `ComposeContainer` с Compose V2. В 2.0.5 конструктор `ComposeContainer(File...)` использует локальный Docker CLI с подкомандой `compose`. Перегрузка с `DockerImageName` запускает Compose из контейнерного образа. `.withLocalCompose(true)` относится к старому классу, которому в локальном режиме нужен бинарник `docker-compose`.

```java
try (ComposeContainer stack = new ComposeContainer(
        new File("src/test/resources/compose-test.yml"))
        .withPull(false)
        .withExposedService("postgres-1", 5432)
        .withExposedService("redis-1", 6379,
            Wait.forSuccessfulCommand("redis-cli ping"))) {
    stack.start();
    String redisHost = stack.getServiceHost("redis-1", 6379);
    int redisPort = stack.getServicePort("redis-1", 6379);
    // JVM использует redisHost и redisPort для Redis-клиента.
}
```

В примере `withPull(false)` пропускает отдельный этап предварительного pull Testcontainers. Доступность образов для самого Compose остаётся обязательной.

Переиспользование Compose-файла уменьшает дублирование топологии. Цена: строковые имена сервисов, отдельная настройка readiness и меньше готовых аксессоров. При миграции проверьте доступ к файлам, профили и имена реплик: для примера V2 используется `redis-1`, а у V1 типичное имя `redis_1`. Сравните запуск и диагностику на своём стеке. Если тесту нужна одна БД или важно получить типизированные настройки сервиса, отдельный специализированный контейнер проще.

[Docker Compose Module](https://java.testcontainers.org/modules/docker_compose/), [ComposeContainer 2.0.5](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/core/src/main/java/org/testcontainers/containers/ComposeContainer.java).

## Q37. Как запускать `Testcontainers`-тесты параллельно без конфликтов?

```text
JUnit Jupiter запускает классы параллельно в одной JVM. Два теста используют один внешний ресурс с
фиксированным именем account-fixture, переименовать его пока нельзя. Остальные тесты независимы. Как
убрать конфликт, сохранив параллельность остального набора?
```

`@ResourceLock` позволяет двум классам объявить один и тот же конфликтный ресурс. Jupiter сериализует тесты, которые требуют эксклюзивный доступ к одинаковому ключу, включая их lifecycle callbacks. Независимые классы могут выполняться параллельно.

```java
@ResourceLock(value = "account-fixture", mode = ResourceAccessMode.READ_WRITE)
class AccountAIntegrationTest {
    // Тест пишет в account-fixture.
}

@ResourceLock(value = "account-fixture", mode = ResourceAccessMode.READ_WRITE)
class AccountBIntegrationTest {
    // Тест пишет в тот же account-fixture.
}
```

Для устойчивого лимита ресурсов задайте `fixed` и `fixed.max-pool-size` в конфигурации параллельности Jupiter. `dynamic.factor` определяет целевую параллельность от числа доступных процессоров. Он не является глобальным лимитом Docker-контейнеров для нескольких JVM. `@ResourceLock` действует в пределах выполнения Jupiter, не синхронизирует Java-процессы Gradle или разные CI jobs. Для нескольких процессов выделяйте отдельные имена, базы или workers.

У отдельного контейнера на класс поле `static @Container`, а instance-поле перезапускается вокруг каждого метода. При конкурентном выполнении не полагайтесь на Jupiter extension Testcontainers как на официально поддерживаемый режим. В параллельном сценарии lifecycle можно отдать тестовому набору или изолированному worker. Случайные опубликованные порты снимают обычный конфликт за порт, но не разделяют данные.

[JUnit Jupiter, parallel execution](https://docs.junit.org/5.13.4/user-guide/#writing-tests-parallel-execution), [Testcontainers Jupiter](https://java.testcontainers.org/test_framework_integration/junit_5/).

## Q38. Как Testcontainers используется в Kotlin-проектах – DSL и особенности?

```text
Kotlin/JVM 2.1, JDK 21, Testcontainers 2.0.5, JUnit Jupiter. Нужен Postgres на один класс, поле объявлено
в companion object. Spring читает DynamicPropertySource. Какие JVM-члены должна увидеть рефлексия для
контейнера и метода регистрации?
```

Kotlin/JVM использует те же Java-модули. `apply` настраивает объект, `also` подходит для дополнительных действий. В Testcontainers 2.0.5 `org.testcontainers.postgresql.PostgreSQLContainer` уже не параметризован. Для self-type `GenericContainer` можно объявить конкретный Kotlin-подтип; `Nothing` встречается в старых примерах с рекурсивным параметром, а `*` является Kotlin star projection для ссылки на уже созданный объект.

```kotlin
@SpringBootTest
@Testcontainers
class RepositoryTest {
    companion object {
        @field:Container
        val postgres = PostgreSQLContainer("postgres:16-alpine").apply {
            withDatabaseName("orders")
        }

        @JvmStatic
        @DynamicPropertySource
        fun database(registry: DynamicPropertyRegistry) {
            registry.add("spring.datasource.url", postgres::getJdbcUrl)
            registry.add("spring.datasource.username", postgres::getUsername)
            registry.add("spring.datasource.password", postgres::getPassword)
        }
    }
}
```

Jupiter ищет поле с аннотацией. Обычное свойство `val` с backing field в `companion object` уже имеет статическое поле в содержащем классе. `@field:Container` явно помещает аннотацию на это поле, и публичность поля не требуется. `@JvmField` можно использовать для экспорта поля без обычного getter, но для показанного поиска обязательным условием служит аннотированное статическое поле. Свойство только с вычисляемым getter не даёт backing field. Для Spring метод `@DynamicPropertySource` должен быть статическим, поэтому здесь нужен `@JvmStatic`. Расширение Jupiter владеет стартом и остановкой поля.

Для корутин обычное `runTest` не переносит ожидание реального сетевого I/O в виртуальное время. Клиент надо закрывать по его контракту, а `getHost()` и маппинг читать после старта.

[Kotlin, static fields and methods](https://kotlinlang.org/docs/java-to-kotlin-interop.html#static-fields), [TestcontainersExtension 2.0.5](https://github.com/testcontainers/testcontainers-java/blob/2.0.5/modules/junit-jupiter/src/main/java/org/testcontainers/junit/jupiter/TestcontainersExtension.java).

## Q39. Что такое `@ServiceConnection` в Spring Boot 3.1+ и как он работает?

```java
// Spring Boot 4.1.1, spring-boot-testcontainers. Метод @Bean возвращает GenericContainer с
// redis:7-alpine, наружу выводится 6379. Boot не вызывает метод при определении типа подключения. Как
// указать нужную фабрику для автонастроенного RedisConnectionFactory?

@Bean
GenericContainer<?> redis() {
    return new GenericContainer<>("redis:7-alpine").withExposedPorts(6379);
}
```

Spring Boot 4.1.1 выбирает подходящую фабрику `ConnectionDetails` по доступным метаданным контейнера. Для `@Bean` он смотрит на тип возвращаемого значения и не вызывает метод ради имени образа. Для `GenericContainer<?>` типа недостаточно, поэтому имя сервиса указывают явно.

```java
@TestConfiguration(proxyBeanMethods = false)
class RedisFixture {
    @Bean
    @ServiceConnection(name = "redis")
    GenericContainer<?> redis() {
        return new GenericContainer<>("redis:7-alpine").withExposedPorts(6379);
    }
}

@SpringBootTest
@Import(RedisFixture.class)
class CacheTest {
}
```

Фабрика создаёт `DataRedisConnectionDetails`, которые использует автонастройка Redis. Контейнер-бин живёт в контексте, как в Q17. Для типизированного `PostgreSQLContainer` Boot может сопоставить поддерживаемые фабрики по возвращаемому типу. Для static-поля Boot может получить экземпляр и прочитать имя образа. Имя полезно и для образов из зеркала, если из репозитория нельзя вывести сервис.

У собственного протокола может не быть фабрики. Используйте `@DynamicPropertySource` или создайте и зарегистрируйте `ContainerConnectionDetailsFactory` с подходящим `ConnectionDetails`, который реально потребляет ваша автонастройка. Аннотация сама не создаёт произвольный клиент.

[Service Connections, Boot 4.1](https://docs.spring.io/spring-boot/4.1/reference/testing/testcontainers.html), [ContainerConnectionDetailsFactory](https://docs.spring.io/spring-boot/4.1/api/java/org/springframework/boot/testcontainers/service/connection/ContainerConnectionDetailsFactory.html).

## Q40. Как `LocalStack` используется для тестирования AWS-сервисов локально?

```text
В тесте без Spring JVM работает с AWS SDK v2 и LocalStack 4.12.0 через Testcontainers 2.0.5. Нужно
записать и прочитать конкретные байты из S3. Адрес Docker host может быть IP, DNS для bucket поддоменов
нет. Как настроить SDK и какие гарантии останутся за пределами эмулятора?
```

В тесте без Spring клиент AWS SDK v2 надо собрать явно. Для образа `localstack/localstack:4.12.0` и Testcontainers Java 2.0.5 `getEndpoint()` возвращает gateway, доступный из JVM. В S3 включаем path-style, чтобы имя бакета шло в пути и не превращалось в часть имени хоста.

```java
try (LocalStackContainer aws = new LocalStackContainer("localstack/localstack:4.12.0")
        .withServices("s3")) {
    aws.start();
    try (S3Client s3 = S3Client.builder()
            .endpointOverride(aws.getEndpoint())
            .region(Region.of(aws.getRegion()))
            .credentialsProvider(StaticCredentialsProvider.create(
                AwsBasicCredentials.create(aws.getAccessKey(), aws.getSecretKey())))
            .forcePathStyle(true)
            .build()) {
        byte[] original = "Hello, LocalStack!".getBytes(StandardCharsets.UTF_8);
        s3.createBucket(b -> b.bucket("test-bucket"));
        s3.putObject(b -> b.bucket("test-bucket").key("test.txt"),
            RequestBody.fromBytes(original));
        byte[] downloaded = s3.getObjectAsBytes(
            b -> b.bucket("test-bucket").key("test.txt")).asByteArray();
        assertArrayEquals(original, downloaded);
    }
}
```

Для SQS тот же gateway и тестовые реквизиты передают в `SqsClient`. Последовательность состоит из `createQueue`, `sendMessage` и `receiveMessage` по возвращённому queue URL. Включите `sqs` при старте, проверьте достижимость queue URL и используйте ограниченное ожидание доставки. Для DynamoDB включается `dynamodb` и создаётся таблица под контракт теста.

Базовый Spring Boot не настраивает клиентов AWS через `@ServiceConnection` только от наличия `LocalStackContainer`. Для интеграции со Spring Cloud AWS используйте его `spring-cloud-aws-testcontainers` и автонастроенные клиенты совместимых версий. Поддержка сервисов эмулятора зависит от версии и плана. Закреплённый образ 4.12.0 выбран для этих примеров: новые образы и `latest` могут требовать `LOCALSTACK_AUTH_TOKEN`. Успешное сравнение байтов подтверждает round-trip в фикстуре. Оно не проверяет IAM, региональную доступность и лимиты AWS.

[AWS SDK v2, endpoint configuration](https://docs.aws.amazon.com/sdk-for-java/latest/developer-guide/endpoint-config.html), [LocalStack module](https://java.testcontainers.org/modules/localstack/), [Spring Cloud AWS, Testing](https://docs.awspring.io/spring-cloud-aws/docs/4.1.1/reference/html/index.html#testing).

---

## See also

- [Integration Testing](integration-testing-interview.md) – интеграционное тестирование в Spring Boot: `@SpringBootTest`, test slices
- [Unit Testing](unit-testing-interview.md) – модульные тесты и моки: когда Testcontainers не нужен
- [Стратегии тестирования](test-strategies-interview.md) – пирамида тестов и место Testcontainers в ней
- [Test Automation](test-automation-interview.md) – автоматизация и запуск тестов с контейнерами в CI/CD
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) – тестирование репозиториев с `@DataJpaTest` + Testcontainers
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) – конфигурация, auto-configuration, профили
- [Docker](../devops/docker-interview.md) – контейнеризация: образы, сети, volumes, которые использует Testcontainers
- [Kubernetes](../devops/kubernetes-interview.md) – запуск тестов с Testcontainers в Kubernetes CI runner'ах
