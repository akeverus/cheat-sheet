---
title: "Вопросы на собеседовании: Micronaut"
description: "JVM-фреймворк Micronaut с compile-time DI, AOP без рефлексии, native image, low memory. Сравнение со Spring Boot и Quarkus, Micronaut Data, HTTP-клиенты, GraalVM"
tags:
  - interview
  - frameworks
  - micronaut-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Micronaut"
  - "Micronaut interview"
  - "Micronaut собеседование"
prerequisites:
  - "[[micronaut-basics]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Micronaut`

Micronaut использует генерацию кода при сборке JVM-приложений. Ниже разобраны внедрение зависимостей, HTTP, доступ к данным, тестирование и поставка native image.

Примеры относятся к [Micronaut Platform 5.2.10](https://micronaut.io/2026/12/09/micronaut-framework-5-2-10/) с Micronaut Core 5.2.30. Для Micronaut 5 нужна Java 25. При переносе сервиса с 4.x сначала проверьте JDK в сборке, тестах и целевом окружении. [Объявления о релизах](https://micronaut.io/category/release-announcements/) · [Требования Micronaut 5](https://micronaut.io/2026/05/20/micronaut-framework-5-0-0-released/)

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Micronaut Official Documentation](https://docs.micronaut.io/latest/guide/)
- [Micronaut GitHub](https://github.com/micronaut-projects)
- [Micronaut Guides](https://guides.micronaut.io/)
- [Micronaut vs Spring Boot, Baeldung](https://www.baeldung.com/micronaut-vs-spring-boot)
- [Micronaut Data, Baeldung](https://www.baeldung.com/micronaut-data)
- [GraalVM and Micronaut](https://docs.micronaut.io/latest/guide/#graal)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Micronaut?](#q1--что-такое-micronaut)
- [Q2. (!) Чем Micronaut отличается от Spring Boot?](#q2--чем-micronaut-отличается-от-spring-boot)
- [Q3. (!) Чем Micronaut отличается от Quarkus?](#q3--чем-micronaut-отличается-от-quarkus)
- [Q4. (!) Что такое compile-time DI в Micronaut?](#q4--что-такое-compile-time-di-в-micronaut)

**Архитектура**
- [Q5. (!) Как Micronaut обрабатывает аннотации в compile time?](#q5--как-micronaut-обрабатывает-аннотации-в-compile-time)
- [Q6. (!) Как Micronaut реализует AOP без рефлексии?](#q6--как-micronaut-реализует-aop-без-рефлексии)
- [Q7. Что такое BeanIntrospection?](#q7-что-такое-beanintrospection)

**REST**
- [Q8. (!) Как создать REST-эндпойнт?](#q8--как-создать-rest-эндпойнт)
- [Q9. (!) Как устроены валидация и обработка ошибок?](#q9--как-устроены-валидация-и-обработка-ошибок)

**HTTP клиенты**
- [Q10. (!) Что такое декларативные HTTP-клиенты?](#q10--что-такое-декларативные-http-клиенты)
- [Q11. Чем отличаются реактивные и блокирующие клиенты?](#q11-чем-отличаются-реактивные-и-блокирующие-клиенты)

**Конфигурация**
- [Q12. (!) Как организовать конфигурацию?](#q12--как-организовать-конфигурацию)
- [Q13. Как делать конфиги под разные окружения (dev/prod/test)?](#q13-как-делать-конфиги-под-разные-окружения-devprodtest)

**Persistence**
- [Q14. (!) Что такое Micronaut Data?](#q14--что-такое-micronaut-data)
- [Q15. Чем различаются JDBC-, JPA- и R2DBC-репозитории?](#q15-чем-различаются-jdbc--jpa--и-r2dbc-репозитории)

**Native Image**
- [Q16. (!) Как Micronaut поддерживает GraalVM Native Image?](#q16--как-micronaut-поддерживает-graalvm-native-image)
- [Q17. Какие подводные камни у native image?](#q17-какие-подводные-камни-у-native-image)

**Тестирование**
- [Q18. (!) Что умеет @MicronautTest?](#q18--что-умеет-micronauttest)

**Cloud и микросервисы**
- [Q19. (!) Как устроены service discovery и управление конфигурацией?](#q19--как-устроены-service-discovery-и-управление-конфигурацией)
- [Q20. Как Micronaut поддерживает serverless (AWS Lambda, GCP Functions)?](#q20-как-micronaut-поддерживает-serverless-aws-lambda-gcp-functions)
- [Q21. Как настроить distributed tracing и метрики?](#q21-как-настроить-distributed-tracing-и-метрики)

**Реактивный стек**
- [Q22. Как устроена реактивная поддержка (Reactor, RxJava)?](#q22-как-устроена-реактивная-поддержка-reactor-rxjava)

**Production и сравнения**
- [Q23. (!) Когда стоит выбирать Micronaut?](#q23--когда-стоит-выбирать-micronaut)
- [Q24. (!) Какие минусы у Micronaut?](#q24--какие-минусы-у-micronaut)
- [Q25. Как Micronaut, Quarkus и Spring Boot соотносятся по производительности?](#q25-как-micronaut-quarkus-и-spring-boot-соотносятся-по-производительности)
- [Q26. (!) Какие компании используют Micronaut в production?](#q26--какие-компании-используют-micronaut-в-production)

## Q1. (!) Что такое Micronaut?

```text
Java 25, Micronaut 5.2.10, обычный JAR для JVM, процессор DI включён.
@Controller("/orders") class OrdersController {
    OrdersController(OrderService service) {}
}
Что процессор подготовит для этого конструктора в JAR?
```

Micronaut помогает писать JVM-приложения с HTTP-сервером, клиентами и внедрением зависимостей. При компиляции модуля процессоры генерируют определения бинов и классы для перехвата вызовов. При запуске контейнер читает эти определения и создаёт нужные объекты.

Например, для контроллера заказов фреймворк заранее знает тип сервиса в конструкторе. Открытие соединения с базой и загрузка настроек всё равно занимают время при работе приложения. Поэтому для функции AWS Lambda или сервиса с масштабированием от нуля измеряют весь интервал до первого успешного запроса.

## Q2. (!) Чем Micronaut отличается от Spring Boot?

```text
Оба сервиса работают на JVM.
Spring Boot сканирует компоненты, AOT отключён.
Micronaut собран с процессором DI.
Когда каждый контейнер получает описание компонентов?
```

В Micronaut сгенерированные определения бинов используются и при обычном запуске на JVM. В типичном Spring Boot без AOT контекст обрабатывает классы конфигурации и результаты сканирования при запуске. Современный Spring Boot также поддерживает AOT: на этапе сборки Spring может подготовить код и подсказки для GraalVM. [Spring Boot и AOT](https://docs.spring.io/spring-boot/reference/packaging/native-image/introducing-graalvm-native-images.html)

Например, при переносе Spring-сервиса с автоконфигурацией проверьте, как будет выбираться реализация клиента для каждого окружения. Сходство аннотаций контроллера не переносит автоматически условия регистрации бинов, перехватчики и настройки клиента. Сравнение времени старта требует одинакового сценария и способа упаковки.

## Q3. (!) Чем Micronaut отличается от Quarkus?

```text
Расширение библиотеки shipping для Quarkus добавляет бин тарификации
через ArC при сборке. Приложению на Micronaut нужен такой же бин
с теми же зависимостями. Что проверить при переносе?
```

Оба фреймворка переносят часть работы контейнера на сборку. Micronaut генерирует определения бинов при обработке исходного кода. В Quarkus контейнер ArC обрабатывает модель CDI на этапе сборки приложения, а расширения могут добавить бины и настроить их регистрацию. [Интеграция CDI в Quarkus](https://quarkus.io/guides/cdi-integration)

Если библиотека использует CDI, проверьте, какие её точки расширения поддерживает выбранный контейнер. Если приложение зависит от Hibernate и PostgreSQL, сравните работу реальных запросов, миграций и тестовой БД. Для разработки у Quarkus есть Dev Services, у Micronaut есть Test Resources. Для реактивных цепочек часто используют Mutiny в Quarkus и интеграцию Reactor в Micronaut.

## Q4. (!) Что такое compile-time DI в Micronaut?

```java
interface Gateway {}
@Singleton
@Requires(property = "payments.enabled", value = "true")
class Bank implements Gateway {}
@Singleton
class Checkout {
    Checkout(Gateway gateway) {}
}

// Bank единственный Gateway. Checkout ленивый, других потребителей нет.
// В prod payments.enabled=false. Других ошибок конфигурации нет.
class Probe {
    static void check() {
        try (var context = ApplicationContext.builder().environments("prod").build()) {
            context.start();
            context.getBean(Checkout.class);
        }
    }
}
// На каком этапе обнаружится проблема при сборке и запуске?
```

При сборке процессор создаёт определения бинов. Для сервиса с конструктором `Checkout(Gateway gateway)` определение хранит тип требуемой зависимости и способ вызвать конструктор. При создании экземпляра контейнер выбирает доступный `Gateway` с учётом окружения, условий и квалификатора.

Сборка проходит, а `start()` ещё не создаёт ленивый `Checkout`. Вызов `getBean(Checkout.class)` впервые требует `Gateway`. Условие `@Requires` исключает `Bank`, поэтому контейнер сообщает об ошибке разрешения зависимости. Если бы бин с немедленной инициализацией требовал `Checkout`, та же ошибка проявилась бы уже в `start()`. Чтобы поймать это до выпуска, запустите контекст с конфигурацией конкретного окружения и запросите сервис. Для ленивого singleton одного старта контекста может быть недостаточно.

## Q5. (!) Как Micronaut обрабатывает аннотации в compile time?

```text
В модуле Java-библиотеки объявлен @Singleton class Mailer {}.
Процессор DI там выключен. Для Mailer в JAR есть только Mailer.class.
Приложение получает готовый JAR. Как исправить выпуск библиотеки,
чтобы новый артефакт предоставлял бин Mailer?
```

В Java процессоры аннотаций получают от компилятора модель типов и методов. Например, для `@Singleton class Mailer` процессор DI создаёт определение бина. Для типа с `@Introspected` другой результат обработки описывает доступные свойства. Это два разных назначения метаданных.

При многомодульной сборке запускайте процессор для исходников модуля, который объявляет бин. Если библиотеку собрали без него, наличие `Mailer.class` в её JAR само по себе не даёт потребителю определения бина. Проверьте конфигурацию annotation processor в библиотеке, пересоберите JAR и запросите бин из контекста приложения с этим артефактом.

## Q6. (!) Как Micronaut реализует AOP без рефлексии?

```text
Публичный PaymentService.pay() имеет действующий транзакционный advice.
Внешней транзакции нет, сам метод её не открывает.
Тест 1: new PaymentService(repo).pay()
Тест 2: context.getBean(PaymentService.class).pay()
Какой вызов охватывает транзакцией весь метод сервиса?
```

При сборке Micronaut создаёт прокси для методов с AOP advice. Во время вызова через такой бин цепочка перехватчиков выполняет дополнительную работу. Например, транзакционный перехватчик открывает или присоединяет транзакцию, передаёт управление методу и завершает транзакцию с учётом результата.

Для проверки получите сервис через контейнер и вызовите его публичный перехватываемый метод. Экземпляр, созданный через `new PaymentService(repo)`, обходит контейнерный прокси. Отдельные операции репозитория при этом могут иметь собственные транзакции. При проксировании наследованием класс и метод должны допускать переопределение. В Kotlin это учитывают при настройке all-open или явно открывают нужный класс и метод.

## Q7. Что такое BeanIntrospection?

```java
@Introspected record City(String name) {}
// На входе city = new City("Тула").
// Библиотеке переданы City.class, city и строка "name".
// Как прочитать значение по имени через сгенерированные метаданные?
```

Micronaut может сгенерировать метаданные доступных свойств и способ создать экземпляр класса. Например, для `@Introspected record City(String name) {}` вызов `BeanIntrospection.getIntrospection(City.class).instantiate("Тула")` создаёт объект через сгенерированный код.

Это удобно библиотеке, которая получает тип и работает с его свойствами по именам. Для JSON у Micronaut Serialization есть собственный контракт. Пометьте свой DTO `@Serdeable` и подключите процессор сериализации. Для внешнего типа применяют `@SerdeImport`, когда этот тип поддерживает выбранный способ создания объекта. Отдельно проверьте чтение и запись реального JSON через используемый приложением сериализатор.

Для готового объекта получите описание свойства и прочитайте его значение.

```java
var property = BeanIntrospection.getIntrospection(City.class)
    .getRequiredProperty("name", String.class);
String name = property.get(city);
```

Результат равен `"Тула"`. У компонента record есть метод чтения, но нет сеттера для изменения этого экземпляра.

## Q8. (!) Как создать REST-эндпойнт?

```text
GET /users/7
service.findById(7L) возвращает Optional.empty().
Какое значение получит сервис и какой статус увидит клиент?

@Controller("/users")
class UserController {
    private final UserService service;
    UserController(UserService service) { this.service = service; }
    @Get("/{id}")
    public HttpResponse<User> getById(@PathVariable Long id) {
        return service.findById(id)
            .map(HttpResponse::ok)
            .orElseGet(HttpResponse::notFound);
    }
}
```

Путь контроллера задаёт `@Controller("/users")`. Аннотации методов связывают HTTP-метод и шаблон пути с обработчиком. В примере сервис передаётся через конструктор, а `@Body` связывает тело POST-запроса с аргументом.

```java
@Controller("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @Get
    public List<User> list() {
        return service.findAll();
    }

    @Get("/{id}")
    public HttpResponse<User> getById(@PathVariable Long id) {
        return service.findById(id)
            .map(HttpResponse::ok)
            .orElseGet(HttpResponse::notFound);
    }

    @Post
    @Status(HttpStatus.CREATED)
    public User create(@Body User user) {
        return service.save(user);
    }

    @Delete("/{id}")
    @Status(HttpStatus.NO_CONTENT)
    public void delete(Long id) {
        service.delete(id);
    }
}
```

Для GET /users/7 сервер связывает сегмент пути с аргументом id. Если сервис возвращает пустой Optional, обработчик явно отвечает 404. С найденной записью сработает `ok` и вернётся 200. Для `/users/abc` привязка к `Long` даст ошибку до вызова сервиса. В POST и DELETE аннотация `@Status` задаёт статус успешного ответа. При блокирующем доступе к данным выберите executor для обработчика, как в Q22.

## Q9. (!) Как устроены валидация и обработка ошибок?

```text
Micronaut Serialization и Validation настроены, процессоры включены.
@Serdeable record CreateUser(@NotBlank String name) {}
@Validated @Controller("/users")
class Users {
    @Post public void create(@Body @Valid CreateUser request) {}
}

Два POST /users с Content-Type: application/json по порядку.
1. {"name":}
2. {"name":"   "}
На каком этапе отклонят каждый запрос?
```

Контроллер с `@Validated` принимает `@Body @Valid CreateUser request`. Десериализатор читает JSON, затем валидатор проверяет ограничения объекта. Строка из пробелов нарушает `@NotBlank`. Некорректный синтаксис JSON даёт ошибку на более раннем этапе.

Локальный метод `@Error` позволяет преобразовать доменную ошибку конкретного контроллера в HTTP-ответ. Для общего формата ошибок приложения подойдёт глобальный обработчик. В HTTP-тесте передайте по отдельности повреждённый JSON, корректный JSON с пробелами и допустимое имя. Проверьте статус и тело ответа согласно контракту каждого случая.

## Q10. (!) Что такое декларативные HTTP-клиенты?

```text
@Client("https://api.example.com")
interface UserApiClient {
    @Get("/users/{id}") User findById(@PathVariable Long id);
}
Клиент вызывает findById(7L). Поставщик заменил GET /users/{id}
на GET /v2/users/{id} и удалил прежний маршрут.
Как до выпуска проверить совместимость HTTP-запроса?
```

Интерфейс с `@Client` описывает адрес, методы и типы сообщений HTTP-клиента. Интерфейс можно передать в конструктор сервиса как обычный бин.

```java
@Client(id = "users")
public interface UserApiClient {
    @Get("/users/{id}")
    User findById(@PathVariable Long id);

    @Post("/users")
    User create(@Body User user);

    @Get("/users")
    Flux<User> stream();
}

// Клиент передаётся в конструктор сервиса.
@Singleton
class UserService {
    private final UserApiClient client;

    UserService(UserApiClient client) { this.client = client; }
}
```

При сборке Micronaut генерирует прокси интерфейса с помощью introduction advice. При вызове HTTP-клиент подставляет параметры, отправляет запрос и декодирует ответ. Проверьте контракт на тестовом HTTP-сервере: сборка интерфейса не обнаружит, что поставщик изменил имя поля или теперь возвращает 404.

В учебном примере `users` связывает тот же интерфейс с адресом поставщика через конфигурацию. В тесте поднимите HTTP-фикстуру на `127.0.0.1` со свободным портом. Пусть она записывает метод и путь каждого запроса, возвращает `200` с `Content-Type: application/json` и телом `{"name":"Ada"}` только для `GET /v2/users/7`, а для остальных путей возвращает `404`. Если используется Micronaut Serialization, объявите учебный DTO как `@Serdeable record User(String name) {}`.

Передайте адрес уже запущенной фикстуры до запуска контекста и получите реальный бин `UserApiClient`. Здесь `fixturePort` содержит фактический порт фикстуры.

```java
var properties = Map.<String, Object>of(
    "micronaut.http.services.users.urls[0]", "http://127.0.0.1:" + fixturePort
);
try (var context = ApplicationContext.run(properties)) {
    var client = context.getBean(UserApiClient.class);
    // Вызов проверяется по правилам соответствующего прогона.
}
```

- **Первый прогон.** Оставьте `@Get("/users/{id}")`. Проверьте, что фикстура получила `GET /users/7` и отправила `404`. Для блокирующей сигнатуры с результатом `User` декларативный клиент Micronaut 5.2 преобразует этот ответ в `null`. Проверьте и результат вызова `client.findById(7L)`, и запись на стороне фикстуры. [Обработка HTTP-ошибок Micronaut](https://github.com/micronaut-projects/micronaut-core/blob/v5.2.30/http-client-core/src/main/java/io/micronaut/http/client/interceptor/HttpClientIntroductionAdvice.java#L632-L640)
- **Второй прогон.** Измените только маршрут `findById` на `@Get("/v2/users/{id}")`. Пересоберите клиент, снова запустите контекст с той же настройкой и очистите журнал перед вызовом. Теперь фикстура должна записать `GET /v2/users/7`, а клиент вернуть декодированный `User` с именем `Ada`.

Сопоставьте записанный запрос с исходом клиента. Так тест отличит ответ `404` от сбоя соединения и проверит новый маршрут вместе с декодированием тела. [Конфигурация HTTP-сервисов Micronaut](https://docs.micronaut.io/5.2.x/http/)

## Q11. Чем отличаются реактивные и блокирующие клиенты?

```text
Неблокирующий HTTP-клиент: Mono<User> get(long id)
Модель: record User(String name) {}
Обработчик Netty выполняется на event loop и должен вернуть Mono<String>.
Как получить имя, освободив поток на время сетевого ожидания?
```

Для синхронного метода клиента `User get(long id)` вызывающий поток ждёт ответ. Для метода `Mono<User> get(long id)` обработчик может вернуть цепочку операторов и освободить поток на время сетевого ожидания. При использовании `CompletableFuture<User>` продолжение можно присоединить через `thenApply`.

В Netty-обработчике вызов `client.get(id).block()` снова заставляет текущий поток ждать. Если следующая операция использует блокирующую библиотеку, предусмотрите отдельный исполнитель для этого участка. Для реактивного ответа задайте обработку тайм-аута и ошибки до передачи цепочки серверу.

Верните `client.get(id).map(User::name)`. Сервер подпишется на результат, и преобразование выполнится при получении пользователя. Для `CompletableFuture` вызов `get()` вместо присоединения продолжения снова заставит поток ждать, если ответ ещё не пришёл.

## Q12. (!) Как организовать конфигурацию?

```properties
# application.properties
shipping.timeout=2s
shipping.region=ru
# Как передать нескольким сервисам один объект настроек
# с полями Duration timeout и String region?
```

Аннотация `@ConfigurationProperties` связывает группу свойств с одним бином. Для одного значения подойдёт `@Value("${shipping.region}")`. Внедрите следующий класс через конструкторы сервисов.

```java
@ConfigurationProperties("shipping")
public class ShippingConfig {
    private Duration timeout;
    private String region;

    public Duration getTimeout() { return timeout; }
    public void setTimeout(Duration timeout) { this.timeout = timeout; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
}
```

В тесте получите `ShippingConfig` из контекста и сравните значения с `Duration.ofSeconds(2)` и `"ru"`. Привязка проверяет и префикс, и преобразование времени.

Micronaut Core 5.2.x читает `application.properties` и `application.json` из коробки. Для YAML нужен `org.yaml:snakeyaml`, для Groovy нужен `io.micronaut.groovy:micronaut-runtime-groovy`, для TOML нужен `io.micronaut.toml:micronaut-toml`. Системные свойства и переменные окружения могут менять итоговые значения. [Форматы конфигурации](https://docs.micronaut.io/5.2.x/core/#config)

В отдельном примере YAML имя пользователя по умолчанию равно `admin`. Пароль требуется передать через `DB_PASSWORD`.

```yaml
# application.yml
micronaut:
  application:
    name: my-service
  server:
    port: 8080

datasources:
  default:
    url: jdbc:postgresql://localhost:5432/mydb
    driverClassName: org.postgresql.Driver
    username: ${DB_USER:admin}
    password: ${DB_PASSWORD}
```

## Q13. Как делать конфиги под разные окружения (dev/prod/test)?

```text
В JAR два файла, YAML поддерживается.
application.yml       содержит shipping: {timeout: 2s}
application-prod.yml  содержит shipping: {timeout: 5s}
Других активных окружений и внешних переопределений ключа нет.
Как при запуске выбрать prod и проверить timeout в ShippingConfig?
```

В `application.yml` хранят общие настройки, а в `application-{env}.yml` задают отличия окружения. Для выбора используют системное свойство `micronaut.environments` или переменную `MICRONAUT_ENVIRONMENTS`. Несколько имён можно перечислить через запятую.

Например, в проекте могут быть такие файлы.

```
application.yml          ← общий
application-dev.yml      ← dev
application-prod.yml     ← prod
application-test.yml     ← test (автоматически в @MicronautTest)
```

Выберите один из двух способов активации prod.

```bash
java -Dmicronaut.environments=prod -jar app.jar
# или
MICRONAUT_ENVIRONMENTS=prod java -jar app.jar
```

При таком запуске `getTimeout()` у внедрённого `ShippingConfig` вернёт `Duration.ofSeconds(5)`. Без активации prod останется базовое значение в две секунды. Если активны сразу несколько окружений с пересекающимися ключами, проверьте итоговое значение через Environment с теми же источниками и способом запуска, что в поставке.

## Q14. (!) Что такое Micronaut Data?

```java
@MappedEntity record Book(@Id Long id, String authorName) {}
@JdbcRepository(dialect = Dialect.POSTGRES)
interface BookRepository extends CrudRepository<Book, Long> {
    List<Book> findByAuthor(String author);
}
// Включён процессор Micronaut Data, @Query нет.
// Что он может обнаружить при сборке этого репозитория?
```

Процессор Micronaut Data анализирует интерфейс репозитория и модель сущности. Например, для JDBC-репозитория PostgreSQL метод `List<Book> findByAuthor(String author)` задаёт отбор по свойству `author`. Если модель содержит только `authorName`, построение такого производного запроса выявит несоответствие при сборке.

Во время вызова параметры связываются с запросом, а СУБД выполняет его на реальной схеме. Процессор не применяет миграции и не подтверждает, что колонка уже есть в production. Для написанного вручную SQL в `@Query` проверяйте диалект, имена колонок и результат на тестовой базе с миграциями приложения. [Micronaut Data](https://micronaut-projects.github.io/micronaut-data/latest/guide/)

Переименуйте метод в `findByAuthorName` и повторите сборку. Затем сохраните книги двух авторов и проверьте, что запрос возвращает книги только выбранного автора.

## Q15. Чем различаются JDBC-, JPA- и R2DBC-репозитории?

```text
PostgreSQL, исходный репозиторий:
@JdbcRepository(dialect = Dialect.POSTGRES)
interface BookRepository extends CrudRepository<Book, Long> {
    List<Book> findByAuthorName(String author);
}
Драйвер можно заменить. На время ожидания ответа БД нужно
освободить поток вплоть до уровня драйвера. Как изменить путь чтения?
```

Micronaut Data поддерживает несколько способов работы с хранилищем. Аннотация репозитория и выбранный драйвер определяют, как выполняются запросы.

JDBC выполняет блокирующие обращения к драйверу. При обычном JPA с Hibernate поверх JDBC работа с сущностями добавляет контекст персистентности и отслеживание изменений. Для MongoDB существуют синхронные и асинхронные клиенты.

Если вынести JDBC в отдельный пул, освободится поток HTTP-сервера, но на время запроса будет занят рабочий поток. Для неблокирующего ожидания используйте драйвер R2DBC для PostgreSQL и передайте результат без `block()` до HTTP-обработчика.

```java
@R2dbcRepository(dialect = Dialect.POSTGRES)
public interface ReactiveBookRepository extends ReactorCrudRepository<Book, Long> {
    Flux<Book> findByAuthorName(String author);
}
```

Для простой модели JDBC позволяет обойтись без контекста Hibernate, его кэша первого уровня и проверки изменений сущностей. Насколько это изменит расход памяти и время запуска, измерьте на одинаковых запросах и данных.

## Q16. (!) Как Micronaut поддерживает GraalVM Native Image?

```text
Поставка: исполняемый файл GraalVM Native Image для Linux arm64.
Сборка Gradle с GraalVM Native Build Tools. В тестовой БД один заказ №7.
Как проверить, что GET /orders в этой поставке вернёт 200 и заказ №7?
```

GraalVM Native Image анализирует приложение и зависимости, затем собирает исполняемый файл для выбранных ОС и архитектуры. Сгенерированные определения бинов дают анализатору явные пути к коду приложения. Для проекта с настроенным GraalVM Native Build Tools в Gradle используется `./gradlew nativeCompile`.

Например, для поставки в Linux-контейнер соберите артефакт в совместимом окружении. Запустите бинарник, обратитесь к HTTP-маршруту и проверьте сериализацию ответа и соединение с внешним сервисом. Успешный запуск JVM-версии проверяет другой артефакт.

## Q17. Какие подводные камни у native image?

```text
Плагин в обеих сборках найден по имени, конструктор отработал.
Путь вычисляется во время запроса: "templates/" + kind + ".html".
При kind="invoice" загрузчик класса читает templates/invoice.html
через getResourceAsStream. Из JAR на JVM получен поток, в native image
получен null. Что проверить для формирования счёта?
```

Native Image анализирует достижимый код при сборке. Если плагин загружает класс по имени из пользовательской конфигурации, анализатор может пропустить нужный конструктор. Подключите метаданные достижимости библиотеки либо опишите конкретный динамический доступ и вызовите плагин в тесте собранного бинарника.

Ресурсы тоже требуют проверки. Класс может быть доступен, а шаблон, который он читает по вычисляемому пути, отсутствовать в образе. Проверьте этот путь на том же артефакте. Для JSON проверьте выбранный сериализатор и типы из реального HTTP-контракта. Время сборки, потребление памяти и пропускную способность измеряйте отдельно на целевой платформе. [GraalVM Reachability Metadata](https://www.graalvm.org/latest/reference-manual/native-image/metadata/)

Для GraalVM JDK 25 в `META-INF/native-image/example/billing/reachability-metadata.json` можно указать ресурс явно.

```json
{"resources":[{"glob":"templates/invoice.html"}]}
```

Пересоберите бинарник и сформируйте счёт с известным номером. Проверьте, что в HTML есть этот номер и текст из шаблона. При статически распознаваемом пути Native Image может включить ресурс автоматически.

## Q18. (!) Что умеет @MicronautTest?

```text
@MicronautTest, встроенный сервер и общая постоянная БД.
1. Тест отправляет настоящий POST /users с уникальным ID 7.
2. Обработчик сохраняет пользователя и делает COMMIT в своей транзакции.
3. Тестовая транзакция завершается ROLLBACK.
Следующий тест использует ту же БД. Как обеспечить независимость тестов?
```

В JUnit аннотация `@MicronautTest` запускает контекст приложения и позволяет получить бин через DI. При тестировании HTTP можно обратиться к встроенному серверу через `@Client("/")`. Для замены зависимости используют `@MockBean`, а для запуска тестовых PostgreSQL или Kafka можно подключить Test Resources.

```java
@MicronautTest
class UserControllerTest {
    @Inject @Client("/")
    HttpClient client;

    @Test
    void testList() {
        HttpResponse<List<User>> response = client.toBlocking()
            .exchange(HttpRequest.GET("/users"), Argument.listOf(User.class));
        assertEquals(HttpStatus.OK, response.getStatus());
        assertFalse(response.body().isEmpty());
    }
}

// Mocking
@MicronautTest
class ServiceTest {
    @Inject UserService service;
    @MockBean(UserRepository.class)
    UserRepository mockRepo() { return mock(UserRepository.class); }
}
```

Откат тестовой транзакции охватывает операции, которые участвовали в ней. При POST через настоящий HTTP-сервер обработчик может закоммитить запись в собственной транзакции. Для такого теста используйте изолированное хранилище либо очистку записей после запроса. [Micronaut Test](https://micronaut-projects.github.io/micronaut-test/latest/guide/)

**Test Resources** при подходящей конфигурации автоматически поднимают Postgres, Kafka и т.п. в контейнерах на время тестов, чтобы не настраивать инфраструктуру вручную.

Например, после HTTP-ответа удалите созданную запись по ID в отдельной транзакции и подтвердите удаление. В новой транзакции проверьте, что `findById(7L)` возвращает пустой результат. Параллельным тестам выделяйте разные ID. Перезапуск контекста очистит данные лишь при соответствующем жизненном цикле хранилища, например если каждый тест получает новую пустую БД.

## Q19. (!) Как устроены service discovery и управление конфигурацией?

```text
@Client(id="stock") находит здоровый экземпляр через Consul.
В Consul KV для приложения задан shipping.timeout=5s.
После запуска ShippingConfig показывает локальное значение 2s.
Других переопределений нет. Как локализовать причину расхождения?
```

Service discovery отвечает на вопрос, по какому адресу доступен сервис. Например, при подключённом клиенте Consul интерфейс с `@Client(id = "stock")` может разрешать имя через реестр, куда экземпляры stock зарегистрированы под этим идентификатором. В Kubernetes для многих сценариев достаточно DNS-имени Service.

Распределённая конфигурация доставляет приложению свойства, например тайм-аут запроса. Для чтения из Consul KV подключают и настраивают соответствующую интеграцию, задают адрес и права чтения. Возможность найти healthy-экземпляр stock не подтверждает, что конфигурация прочитана. Проверяйте эти операции отдельно, включая поведение при недоступности источника.

Для локального стенда с [Discovery Client, поддерживающим импорт Consul](https://micronaut-projects.github.io/micronaut-discovery-client/latest/guide/), разделите две настройки.

```properties
consul.client.enabled=true
micronaut.config.import=consul://localhost:8500/config/application
```

Проверьте содержимое префикса `config/application` от имени приложения. Затем прочитайте `getTimeout()` у внедрённого `ShippingConfig` и сравните с `Duration.ofSeconds(5)`. В режиме bootstrap с `ConfigurationClient` проверяют его собственные настройки загрузки.

## Q20. Как Micronaut поддерживает serverless (AWS Lambda, GCP Functions)?

```text
AWS Lambda on-demand без SnapStart и предварительно выделенных экземпляров.
API Gateway принимает HTTP-запрос и передаёт событие функции Micronaut.
Нужна задержка от отправки запроса клиентом до успешного бизнес-ответа
на новом экземпляре с инициализацией во время вызова. Как её измерить?
```

Для AWS Lambda адаптер Micronaut связывает формат события платформы с обработчиком. Для события очереди проверяют структуру сообщения и результат обработки партии. Для HTTP через API Gateway проверяют преобразование метода, пути, заголовков и статуса ответа. У Google Cloud Functions свой контракт точки входа и свой адаптер.

Контекст приложения и клиенты можно повторно использовать, пока платформа сохраняет экземпляр. Новый экземпляр проходит инициализацию заново. Сравните JVM и native при одинаковых лимитах и одном событии, отдельно измерьте холодные и повторные вызовы. Сетевой запрос к БД при первом обращении может определять задержку даже при быстром старте процесса.

В [Micronaut Launch](https://guides.micronaut.io/latest/mn-application-aws-lambda-java-runtime-gradle-java.html) выберите приложение с `aws-lambda` и `amazon-api-gateway`. Для формата события API Gateway 1.0 в примере используется `io.micronaut.function.aws.proxy.payload1.ApiGatewayProxyRequestEventFunction`. Проверьте событие с известным путём и тело ответа адаптера.

На клиенте измерьте время до получения ответа и проверьте его содержимое. Свяжите запрос с вызовом Lambda по идентификаторам в логах шлюза и функции. Для холодной выборки подтвердите инициализацию в этом вызове по телеметрии AWS. Отдельно учитывайте прогретые вызовы и [повторную инициализацию после отказа](https://docs.aws.amazon.com/lambda/latest/dg/lambda-runtime-environment.html).

## Q21. Как настроить distributed tracing и метрики?

```text
Один HTTP-вызов A → B. Оба сервиса используют W3C Trace Context.
Один коллектор получил клиентский спан A и серверный спан B
с разными trace ID. Новую трассу намеренно не начинали.
Как найти участок, на котором потерялась родительская связь?
```

Для трассировки HTTP-вызова подключите совместимую инструментацию OpenTelemetry для сервера и клиента и настройте экспорт спанов в коллектор. На стенде вызовите сервис A, который обращается к B. В сохранённой трассе проверьте общий trace ID и родительскую связь спанов. Если оба сервиса отправляют спаны, но у них разные trace ID, проверьте передачу контекста через HTTP-заголовки и промежуточный прокси.

Для метрик подключите Micrometer с реестром Prometheus, настройте точку сбора и опрос со стороны Prometheus. Для частоты ошибок используйте счётчики запросов с ограниченным набором меток, например шаблоном маршрута и классом HTTP-статуса. ID заказа в метке создаст новый временной ряд для каждого заказа. Такой идентификатор удобнее искать по конкретному запросу в логах или трассировке.

Сравните `traceparent` при отправке из A и при получении в B. Если заголовок сохранился, проверьте извлечение контекста в B до создания серверного спана. При прямом вызове без промежуточных спанов его родителем должен быть клиентский спан A. В активный спан можно добавить бизнес-признак `Span.current().setAttribute("shipping.mode", "pickup")`.

## Q22. Как устроена реактивная поддержка (Reactor, RxJava)?

```java
// Обработчик и подписка выполняются на event loop Netty.
// Драйвер JDBC нужно сохранить. Как освободить event loop
// на время ожидания БД? Тип результата можно изменить.
@Get("/{id}")
Mono<Optional<Order>> find(long id) {
    return Mono.just(jdbcRepo.findById(id));
}
```

Reactor представляет результат из нуля или одного элемента через `Mono<T>`, а последовательность через `Flux<T>`. Для типов Reactor или RxJava подключите соответствующую интеграцию. То, где выполняется работа, зависит от источника данных и планировщика.

Например, в `Mono.just(jdbcRepo.findById(id))` Java вызывает репозиторий до создания `Mono`. Если обработчик запущен на event loop Netty, JDBC занимает поток до ответа базы. Для существующего JDBC-репозитория удобно оставить синхронный обработчик и явно назначить executor.

```java
@Get("/{id}")
@ExecuteOn(TaskExecutors.BLOCKING)
Optional<Order> find(long id) {
    return jdbcRepo.findById(id);
}
```

Если нужно сохранить реактивный тип, верните `Mono.fromCallable(() -> jdbcRepo.findById(id)).subscribeOn(Schedulers.boundedElastic())`. `fromCallable` откладывает вызов до подписки, а `subscribeOn` переносит его на другой исполнитель. Один `publishOn` после `Mono.just` не переносит уже выполненный вызов. [Пример Reactor](https://projectreactor.io/docs/core/release/reference/faq.html#faq.wrap-blocking)

Запишите имя потока внутри репозитория и убедитесь, что запрос ушёл с event loop. Сопоставьте число параллельных запросов с размером пула соединений JDBC.

С R2DBC обработчик может вернуть publisher драйвера. Выигрыш сохраняется, пока остальная цепочка тоже позволяет освободить поток на время ожидания. При потоковой выдаче большого списка проверьте, как источник обрабатывает запрос следующей порции и отмену подписки клиентом. [HTTP в Micronaut](https://docs.micronaut.io/5.0.x/http/)

## Q23. (!) Когда стоит выбирать Micronaut?

```text
Сервис Spring Boot масштабируется от нуля. Рассматриваем Micronaut.
Лимит экземпляра 1 vCPU. От отправки первого заказа до подтверждения
его сохранения должно пройти не более 2 с. Какие данные нужны для выбора?
```

Micronaut стоит рассмотреть для JVM-сервиса, который часто запускает новые экземпляры и имеет жёсткий бюджет памяти. Опишите критерий до эксперимента: например, экземпляр должен принять первый заказ за две секунды при заданном лимите CPU. Включите в сценарий чтение конфигурации, обращение к хранилищу и обязательные интеграции.

Если сервис уже работает на Spring Boot, измерьте его при той же нагрузке и сравните стоимость переноса автоконфигурации, тестов и эксплуатации. При редких перезапусках большую ценность может дать сокращение задержки обращения к БД. Выбор зависит от того, какое ограничение наблюдается в самом сервисе.

## Q24. (!) Какие минусы у Micronaut?

```text
Платёжный сервис поставляется как native image. Обязательный SDK
(та же версия, что в релизе) выбирает обработчик возврата по имени класса
из конфигурации. Обычная оплата этот обработчик не вызывает.
Как оценить совместимость именно этой версии SDK и объём доработок?
```

Стоимость внедрения зависит от обязательных интеграций и инструментов команды. Если библиотека платежей ищет плагины через reflection, проверьте нужные операции в native image. Если общий модуль поставляет бины, включите annotation processing при сборке самого модуля и проверьте разрешение зависимостей из его опубликованного JAR.

Перед миграцией выберите один сквозной сценарий, например приём JSON, запись в БД и вызов платёжного клиента. Измерьте время чистой и инкрементальной сборки. Запустите сценарий с теми же версиями драйверов и тем же способом упаковки, которые понадобятся в эксплуатации.

В тестовом контуре выполните возврат по заранее созданной оплате и проверьте статус возврата в SDK. Зафиксируйте версию библиотеки, настройки загрузчика и метаданные, без которых сценарий не проходил. Повторите проверку при обновлении SDK.

## Q25. Как Micronaut, Quarkus и Spring Boot соотносятся по производительности?

```text
Micronaut, Quarkus и Spring Boot на JVM. Контракт и ресурсы одинаковы.
Сравниваем устойчивый RPS после прогрева на ступенях по 100 с.
На каждой ступени учитываем все отправленные запросы до исхода.
p99 времени до исхода по этим запросам ≤ 100 мс.
Ошибки и тайм-ауты вместе ≤ 0,1% всех запросов ступени.
Как выбрать результат для каждого сервиса?
```

Результат зависит от приложения, JDK, сборки и нагрузки. Для сравнения реализуйте один HTTP-контракт с одинаковыми данными и внешними вызовами. Зафиксируйте лимиты CPU и памяти, число соединений и критерий готовности.

Для cold start запустите несколько новых процессов и измерьте время до первого успешного бизнес-запроса. Для steady state прогрейте каждую JVM, затем сравните пропускную способность при одинаковом пределе p99 и доле ошибок. Для памяти снимите RSS под той же нагрузкой. Сравнивайте JVM и native как отдельные варианты поставки. Короткий старт процесса сам по себе ничего не говорит о времени первого запроса к базе.

Для каждой реализации выберите максимальную устойчивую измеренную ступень, которая проходит оба ограничения. Считайте каждый запрос один раз, включая тайм-ауты.

| Запросов за 100 с | Ошибок с учётом тайм-аутов | p99 | Решение |
|---|---|---|---|
| 70 000 | 35 | 80 мс | 700 RPS, ошибки 0,05% |
| 80 000 | 80 | 95 мс | 800 RPS, ошибки ровно 0,1% |
| 90 000 | 45 | 120 мс | 900 RPS исключаем по p99 |

Из этих трёх устойчивых ступеней подходит максимум 800 RPS. Если запросов не было, доля ошибок и p99 не определены. Нулевая доля ошибок возможна при ненулевом числе запросов без ошибок.

## Q26. (!) Какие компании используют Micronaut в production?

```text
Kestra описывает применение Micronaut для REST API, HTTP-клиентов
и потоковой выдачи логов. Новый сервис должен продолжать выдачу
после обрыва связи. Какие выводы можно перенести из опыта Kestra?
```

**Kestra** использует Micronaut для REST API, HTTP-клиентов и потоковой выдачи логов. **Samsung SmartThings** описывает переход от монолита к микросервисам на Micronaut. **Agorapulse** применяет его при постепенной миграции приложений с Grails, в том числе для функций AWS Lambda. [Опубликованные истории проектов](https://micronaut.io/micronaut-success-stories/)

На собеседовании назовите конкретную систему и задачу. В [истории Kestra](https://micronaut.io/micronaut-success-stories/micronaut-framework-at-kestra/) логи поступают в интерфейс через Server-Sent Events (SSE). Для своего сервиса задайте срок хранения событий и правило возобновления. Например, после разрыва на событии 42 клиент передаёт `Last-Event-ID: 42`. Если контракт обещает продолжение со следующего номера и история доступна, проверьте, что первым придёт событие 43. Для прогноза задержки собственного сервиса понадобятся измерения с его драйверами, конфигурацией и нагрузкой.

---

## See also

- [Spring Boot](../spring/spring-boot-interview.md), главный конкурент
- [Quarkus](quarkus-interview.md), другой Cloud-native JVM фреймворк
- [Ktor](ktor-interview.md), Kotlin-first альтернатива
- [Vert.x](vertx-interview.md), event-driven JVM
- [Spring Framework](../spring/spring-framework-interview.md), runtime DI vs compile-time
- [Spring Cloud](../spring/spring-cloud-interview.md), vs встроенный cloud в Micronaut
- [Spring Data JPA](../spring/spring-data-jpa-interview.md), vs Micronaut Data
- [Spring WebFlux](../spring/spring-webflux-interview.md), reactive аналог
- [Микросервисы](../../architecture/microservices-interview.md), основное применение
- [Kubernetes](../../devops/kubernetes-interview.md), нативная интеграция
- [JVM](../../jvm/jvm-interview.md), JIT vs AOT компиляция
- [Memory Management](../../performance/memory-management-interview.md), почему меньше памяти

