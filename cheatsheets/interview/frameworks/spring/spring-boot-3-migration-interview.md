---
title: "Вопросы на собеседовании: Миграция на Spring Boot 3"
description: "Миграция на Spring Boot 3: Java 17 baseline, javax→jakarta, GraalVM Native, AOT, HTTP Interface Clients, Problem Details RFC 9457, Virtual Threads, breaking changes"
tags:
  - interview
  - spring
  - spring-boot-3-migration-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Boot 3 Migration"
  - "Spring Boot 3 собеседование"
  - "Spring Boot migration вопросы"
prerequisites:
  - "[[spring-boot-3-migration]]"
next: []
updated: 2026-12-26
---
# Вопросы на собеседовании: Миграция на Spring Boot 3

`Spring Boot 3.0` (ноябрь 2022) — крупнейший релиз Spring Boot: Java 17 baseline, переход с `javax.*` на `jakarta.*`, поддержка GraalVM Native Image из коробки, новая Observability API. Часто спрашивается в интервью по актуальным Spring проектам.

Дата последнего обновления: 2026-12-26

## Полезные ссылки

### Официальная документация

- [Spring Boot 3 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide) — официальный гайд
- [Spring Framework 6 Migration](https://github.com/spring-projects/spring-framework/wiki/Upgrading-to-Spring-Framework-6.x) — гайд Spring Framework 6
- [Baeldung: Spring Boot 3](https://www.baeldung.com/spring-boot-3-migration) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [Q1. Какие ключевые изменения в Spring Boot 3?](#q1-какие-ключевые-изменения-в-spring-boot-3)
- [Q2. Что такое миграция с javax на jakarta и почему она нужна?](#q2-что-такое-миграция-с-javax-на-jakarta-и-почему-она-нужна)
- [Q3. Как выполнить миграцию с Spring Boot 2.7 на 3.x?](#q3-как-выполнить-миграцию-с-spring-boot-27-на-3x)
- [Q4. Какие javax-пакеты НЕ мигрировали на jakarta?](#q4-какие-javax-пакеты-не-мигрировали-на-jakarta)
- [Q5. Что такое HTTP Interface Clients в Spring 6?](#q5-что-такое-http-interface-clients-в-spring-6)
- [Q6. Что такое Problem Details (RFC 7807) в Spring Boot 3?](#q6-что-такое-problem-details-rfc-7807-в-spring-boot-3)
- [Q7. Что такое GraalVM Native Image и как Spring Boot 3 его поддерживает?](#q7-что-такое-graalvm-native-image-и-как-spring-boot-3-его-поддерживает)
- [Q8. Как работает AOT processing в Spring Boot 3?](#q8-как-работает-aot-processing-в-spring-boot-3)
- [Q9. Какие изменения в Observability?](#q9-какие-изменения-в-observability)
- [Q10. Что нужно знать о поддержке Virtual Threads в Spring Boot 3.2+?](#q10-что-нужно-знать-о-поддержке-virtual-threads-в-spring-boot-32)
- [Q11. Какие breaking changes в Spring Security 6?](#q11-какие-breaking-changes-в-spring-security-6)
- [Q12. Что такое RestClient и как он связан с HTTP Interface Clients?](#q12-что-такое-restclient-и-как-он-связан-с-http-interface-clients)
- [Q13. Какие изменения в auto-configuration?](#q13-какие-изменения-в-auto-configuration)
- [Q14. Что такое Configuration Properties Migrator?](#q14-что-такое-configuration-properties-migrator)
- [Q15. Какие проблемы часто возникают при миграции?](#q15-какие-проблемы-часто-возникают-при-миграции)
- [See also](#see-also)

## Q1. Какие ключевые изменения в Spring Boot 3?

Spring Boot 3.0 (ноябрь 2022) — крупнейший релиз за всю историю: он поднял минимальную планку JDK и сменил всю пакетную базу, поэтому миграция на него редко бывает «обновил версию — и поехали». Главные изменения:

1. **Java 17 baseline** — минимально требуемая версия JDK теперь 17 (до этого — Java 8). Это позволило использовать records, sealed-классы и текстовые блоки внутри самого фреймворка.
2. **Jakarta EE 10** — Boot 3.0 обновил управляемые им Jakarta EE спецификации до уровня EE 10. Затронутые API используют `jakarta.*`. Версию отдельной спецификации сверяют с выбранным контейнером и версией Boot (Q2).
3. **Spring Framework 6** — основа Spring Boot 3; добавил поддержку AOT, улучшил реактивность и Observability.
4. **GraalVM Native Image** — Spring AOT готовит код, ресурсы и hints, а GraalVM отдельно компилирует приложение в нативный образ. Сборка требует подходящих инструментов (Q7–Q8).
5. **Observability** — Micrometer Observation передаёт события наблюдения настроенным обработчикам метрик и трассировки. OpenTelemetry — один из вариантов tracing bridge (Q9).
6. **HTTP Interface Clients** — декларативный HTTP-клиент через `@HttpExchange` (альтернатива Feign).
7. **Problem Details (RFC 9457, бывший 7807)** — стандартный формат JSON-ответа для ошибок REST.

Последующие версии добавляли возможности постепенно: 3.1 (май 2023), 3.2 (ноябрь 2023, поддержка Virtual Threads и `RestClient`), 3.3, 3.4.

## Q2. Что такое миграция с javax на jakarta и почему она нужна?

В Jakarta EE 9 затронутые API перешли с `javax.*` на `jakarta.*`. После передачи Java EE фонду Eclipse соглашение отдельно ограничивало изменения в `javax.*` для развиваемых спецификаций и использование торговых марок Java. Пакеты Java SE, например `javax.sql`, сохраняют имена. [Eclipse Foundation: The Jakarta EE Future](https://www.eclipse.org/community/eclipse_newsletter/2019/may/jakartafuture.php).

Для прикладного кода это означает массовую замену импортов:

```java
// ДО Spring Boot 3
import javax.persistence.Entity;
import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotNull;

// ПОСЛЕ Spring Boot 3
import jakarta.persistence.Entity;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotNull;
```

Переход затронул, среди прочего, Persistence, Servlet, RESTful Web Services, Validation, Messaging и Mail. Boot 3.0 управлял соответствующими спецификациями уровня Jakarta EE 10, но поддержка отдельных версий зависит от контейнера. Например, Tomcat 10.1 реализует Servlet 6.0, а Jetty 11 — Servlet 5.0. [Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide).

**Подводный камень:** библиотека, которая передаёт типы `javax.servlet` через границу с Tomcat 10, должна перейти на совместимые `jakarta.servlet` типы. Ищите обновление библиотеки или замену, если она больше не поддерживается.

## Q3. Как выполнить миграцию с Spring Boot 2.7 на 3.x?

```text
Maven в CI работает на JDK 11, контейнер запускает приложение на Java 11.
Сейчас используется Spring Boot 2.7.x. Цель: миграция на Spring Boot 3.x.
Команда хочет отделить проверку смены Java от проверки перехода на Boot 3.
Какие этапы запланировать и что проверить на каждом?
```

Сначала перейдите на Java 17 и последнюю доступную версию 2.7.x, устраните предупреждения и проверьте тесты. Затем обновите Boot и совместимые зависимости вручную либо примените рецепт OpenRewrite и проверьте его diff.

```text
Последовательность:
1. Обновить JDK → Java 17+
2. Обновить зависимости до последних 2.7.x
3. Перейти на Boot 3.0 вручную или запустить настроенный рецепт
   org.openrewrite.java.spring.boot3.UpgradeSpringBoot_3_0
4. Проверить parent или BOM, версии зависимостей и импорты затронутых API Jakarta EE
5. Обновить несовместимые библиотеки и прогнать тесты
6. Отдельно перейти на выбранную более позднюю ветку 3.x
```

```xml
<!-- pom.xml для промежуточного этапа Boot 3.0.x -->
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.0.13</version>
</parent>

<properties>
    <java.version>17</java.version>
</properties>
```

На этапе смены Java проверьте `mvn -v` в CI, версию JVM в контейнере и запуск артефакта Boot 2.7.x. После смены Boot проверьте дерево зависимостей, запуск и интеграционные тесты на Java 17. Для следующего перехода на 3.2 или другую ветку 3.x возьмите отдельный набор шагов из её release notes.

Рецепт `UpgradeSpringBoot_3_0` уже обновляет версии Boot и может изменить Maven parent. Если он это сделал, повторять вручную тот же шаг не нужно. [OpenRewrite UpgradeSpringBoot_3_0](https://docs.openrewrite.org/recipes/java/spring/boot3/upgradespringboot_3_0-community-edition/).

## Q4. Какие javax-пакеты НЕ мигрировали на jakarta?

```java
// Импорты исходного приложения на Spring Boot 2.7.
// Какие показанные символы получили новые имена в спецификациях Jakarta EE?
import javax.sql.DataSource;
import javax.persistence.Entity;
import javax.crypto.Cipher;
import javax.servlet.http.HttpServletRequest;
import javax.net.ssl.SSLContext;
import javax.validation.Valid;
import javax.management.MBeanServer;
import javax.jms.Message;
import javax.naming.InitialContext;
import javax.mail.Session;
import javax.ws.rs.GET;
import javax.annotation.PostConstruct;
```

Переименовывают импорты затронутых API Jakarta EE. Пакеты Java SE из JDK, например JDBC и криптография, сохраняют прежние имена.

```text
ОСТАЛИСЬ javax.*:
- javax.sql.DataSource  (JDBC API — часть JDK)
- javax.crypto.*        (crypto — часть JDK)
- javax.net.*           (SSL/networking — часть JDK)
- javax.management.*    (JMX — часть JDK)
- javax.naming.*        (JNDI — часть JDK)

МИГРИРОВАЛИ на jakarta.*:
- jakarta.persistence.* (JPA)
- jakarta.servlet.*     (Servlet API)
- jakarta.ws.rs.*       (JAX-RS)
- jakarta.validation.*  (Bean Validation)
- jakarta.jms.*         (JMS)
- jakarta.mail.*        (Mail)
- jakarta.annotation.PostConstruct (Jakarta Annotations)
```

**Эмпирическое правило:** проверяйте происхождение конкретного типа. `javax.annotation.processing.Processor` входит в модуль `java.compiler` Java SE и сохраняет имя, хотя его пакет начинается с `javax.annotation`. Массовая замена префикса сломает этот импорт и `javax.sql.DataSource`.

Тип из спецификации называется `jakarta.annotation.PostConstruct`. Spring Framework 6 ещё распознаёт прежний `javax.annotation.PostConstruct` в управляемом бине, если старый API есть в classpath и включена обработка общих аннотаций. Поэтому смена имени в спецификации и возможность вызвать старую аннотацию в Spring 6 дают разные ответы. В Spring Framework 7 эту совместимость удалили. [CommonAnnotationBeanPostProcessor в 6.0.18](https://docs.spring.io/spring-framework/docs/6.0.18/javadoc-api/org/springframework/context/annotation/CommonAnnotationBeanPostProcessor.html) · [Spring Framework 7.0 Release Notes](https://github.com/spring-projects/spring-framework/wiki/Spring-Framework-7.0-Release-Notes).

## Q5. Что такое HTTP Interface Clients в Spring 6?

```java
// Spring Boot 3.0, Spring Framework 6.0, подключён spring-webflux.
// getWeather("Paris") запрашивает GET /api/weather/Paris.
// reportWeather(data) отправляет POST /api/weather с телом data.
// getForecast("Paris") запрашивает GET /api/forecast?city=Paris.
// Как связать этот интерфейс с настроенным HTTP-клиентом?
interface WeatherClient {

    @GetExchange("/api/weather/{city}")
    Weather getWeather(@PathVariable("city") String city);

    @PostExchange("/api/weather")
    WeatherReport reportWeather(@RequestBody WeatherData data);

    @GetExchange("/api/forecast")
    Flux<Forecast> getForecast(@RequestParam("city") String city);  // реактивный
}
```

HTTP Interface Clients появились в Spring Framework 6. Интерфейс с аннотациями описывает контракт внешнего HTTP API. Фабрика `HttpServiceProxyFactory` создаёт реализацию в виде прокси. Этот механизм покрывает сценарий декларативного клиента, для которого также используют Feign.

Метод объявляется аннотацией `@GetExchange`/`@PostExchange`, а параметры размечаются привычными `@PathVariable`, `@RequestBody`, `@RequestParam`. В примере `Weather` возвращается синхронно, а `Flux<Forecast>` отдаёт результаты реактивно.

Конфигурация для Framework 6.0 с доступным `WebClient.Builder`:

```java
@Configuration
class HttpClientsConfig {

    @Bean
    WeatherClient weatherClient(WebClient.Builder builder) {
        WebClient client = builder.baseUrl("https://weather.example.com").build();
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(client))
            .build();
        return factory.createClient(WeatherClient.class);
    }
}
```

Явные имена `city` работают и без флага компилятора `-parameters`. Адаптер связывает интерфейс с HTTP-клиентом. `WebClientAdapter` оборачивает реактивный `WebClient`. Начиная с Framework 6.1 (Boot 3.2) для него доступен вызов `builderFor(WebClientAdapter.create(client))`. Для блокирующего интерфейса с `RestClient` используйте `RestClientAdapter` из Framework 6.1:

```java
interface BlockingWeatherClient {
    @GetExchange("/api/weather/{city}")
    Weather getWeather(@PathVariable("city") String city);

    @GetExchange("/api/forecast")
    List<Forecast> getForecast(@RequestParam("city") String city);
}

RestClient client = RestClient.create("https://weather.example.com");
BlockingWeatherClient weatherClient = HttpServiceProxyFactory
    .builderFor(RestClientAdapter.create(client))
    .build()
    .createClient(BlockingWeatherClient.class);
```

[WebClientAdapter в 6.0.0](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.0.0/spring-webflux/src/main/java/org/springframework/web/reactive/function/client/support/WebClientAdapter.java) · [HttpServiceProxyFactory в 6.1.0](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.1.0/spring-web/src/main/java/org/springframework/web/service/invoker/HttpServiceProxyFactory.java).

## Q6. Что такое Problem Details (RFC 7807) в Spring Boot 3?

Это стандартизированный формат тела ответа об ошибке для REST API: изначально RFC 7807, с 2023 года — заменивший его RFC 9457 с тем же набором полей. Вместо самописной структуры JSON у каждого сервиса — единый набор полей, понятный клиентам и инструментам. Spring Boot 3 поддерживает его из коробки через тип `ProblemDetail`.

**Поля стандарта:** `type` (URI-идентификатор типа ошибки), `title` (краткое человекочитаемое название), `status` (необязательное справочное поле с HTTP-кодом), `detail` (подробности конкретного случая), `instance` (URI этого экземпляра ошибки).

```json
{
  "type": "https://example.com/errors/insufficient-funds",
  "title": "Insufficient Funds",
  "status": 402,
  "detail": "Your account balance is $10, but the purchase requires $100",
  "instance": "/orders/12345/purchases/789"
}
```

```yaml
# Включение Problem Details для MVC-ошибок — по умолчанию ВЫключено
spring:
  mvc:
    problemdetails:
      enabled: true   # для WebFlux — spring.webflux.problemdetails.enabled
```

```java
// Кастомизация ответа
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(InsufficientFundsException.class)
    public ProblemDetail handleInsufficientFunds(InsufficientFundsException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.PAYMENT_REQUIRED,
            ex.getMessage()
        );
        problem.setType(URI.create("https://example.com/errors/insufficient-funds"));
        problem.setTitle("Insufficient Funds");
        problem.setProperty("accountBalance", ex.getBalance());
        return problem;
    }
}
```

Кастомный обработчик строит `ProblemDetail` через `forStatusAndDetail`, а в `setProperty` можно положить любые доменные поля (`accountBalance`) сверх стандартных. Для JSON Spring MVC предпочитает медиатип `application/problem+json`. Представление зависит от `Accept` и доступных конвертеров. Если сервер включает поле `status`, его значение должно совпадать с HTTP-статусом. В тесте отправьте `Accept: application/problem+json` и проверьте код 402, медиатип и `accountBalance`. [RFC 9457, `3](https://www.rfc-editor.org/rfc/rfc9457.html#section-3) · [Spring MVC Error Responses](https://docs.spring.io/spring-framework/reference/6.2/web/webmvc/mvc-ann-rest-exceptions.html).

## Q7. Что такое GraalVM Native Image и как Spring Boot 3 его поддерживает?

```text
Сервис на Java 17 и Boot 3.0 собирается Maven. Цель: исполняемый файл
для Linux x86-64. При обработке заказа приложение связывает JSON с DTO,
тип которого выбирается из настроек. Нужно учесть эту динамическую операцию.
```

GraalVM Native Image создаёт бинарник для целевой платформы. Изменения времени старта, RSS и размера артефакта зависят от приложения и измеряются отдельно.

Spring AOT подготавливает код, ресурсы и hints. GraalVM затем компилирует образ в модели закрытого мира. Hints описывают динамические операции, например доступ к рефлексии и ресурсам. Они не снимают ограничения на динамическую загрузку классов.

В примере Maven использует `spring-boot-starter-parent:3.0.13`, его профиль `native` и GraalVM для Java 17 с Native Image и инструментами сборки под Linux x86-64. Добавьте оба плагина в `build/plugins`. Для другой ветки Boot проверьте её требования к GraalVM и Native Build Tools. [Spring Boot 3.0.13 Native Image](https://docs.spring.io/spring-boot/docs/3.0.13/reference/html/native-image.html) · [Spring Boot 3.5 Native Image Build](https://docs.spring.io/spring-boot/3.5/how-to/native-image/developing-your-first-application.html).

```xml
<plugin>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-maven-plugin</artifactId>
</plugin>
<plugin>
    <groupId>org.graalvm.buildtools</groupId>
    <artifactId>native-maven-plugin</artifactId>
</plugin>
```

```bash
# Сборка native image
./mvnw -Pnative native:compile

# Запуск, если artifactId равен myapp
./target/myapp
```

Для динамических операций, которые Spring не может вывести сам, зарегистрируйте нужные hints. Например, укажите операции рефлексии для DTO через `@RegisterReflectionForBinding` или `RuntimeHintsRegistrar`:

```java
// Класс находится в пакете, который сканирует приложение.
@Configuration(proxyBeanMethods = false)
@RegisterReflectionForBinding(MyDto.class)
class MyConfig { }
```

При ручной регистрации запрашивайте ровно те операции, которые выполняет код. Например, если приложение по рефлексии вызывает объявленные конструкторы и обращается к объявленным полям:

```java
@Configuration(proxyBeanMethods = false)
@ImportRuntimeHints(MyHints.class)
class MyConfig { }

public class MyHints implements RuntimeHintsRegistrar {
    @Override
    public void registerHints(RuntimeHints hints, ClassLoader loader) {
        hints.reflection().registerType(MyDto.class,
            MemberCategory.INVOKE_DECLARED_CONSTRUCTORS,
            MemberCategory.DECLARED_FIELDS);
    }
}
```

`@RegisterReflectionForBinding` доступна в Framework 6.0. Общая `@RegisterReflection` появилась в 6.2 (Boot 3.4). Для неё явно выбирают `memberCategories` под нужную операцию. [RegisterReflectionForBinding в 6.0.0](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.0.0/spring-core/src/main/java/org/springframework/aot/hint/annotation/RegisterReflectionForBinding.java) · [RegisterReflection в 6.2.16](https://docs.spring.io/spring-framework/docs/6.2.16/javadoc-api/org/springframework/aot/hint/annotation/RegisterReflection.html).

## Q8. Как работает AOT processing в Spring Boot 3?

```text
Boot 3.5, JAR с результатом AOT. При сборке профиль billing не активен.
Единственный бин типа BillingClient объявлен под @Profile("billing").
На JVM JAR запускают с spring.aot.enabled=true и профилем billing.
Код после запуска запрашивает BillingClient из контекста.
```

Spring AOT анализирует определения бинов при сборке и генерирует код инициализации, ресурсы и runtime hints. Эти артефакты используются при сборке Native Image или в отдельном JVM-режиме. Эффект на время запуска зависит от приложения.

```bash
# Maven со spring-boot-starter-parent и spring-boot-maven-plugin:
# профиль native запускает process-aot, package включает результат в JAR
./mvnw -Pnative package
java -Dspring.aot.enabled=true -jar target/myapp.jar
```

[Spring AOT](https://docs.spring.io/spring-framework/reference/core/aot.html) · [Spring Boot Native Image Build](https://docs.spring.io/spring-boot/3.5/how-to/native-image/developing-your-first-application.html).

При AOT-обработке профиль `billing` выключен, поэтому генерация пропускает определение `BillingClient`. Переключение профиля в JVM-режиме с AOT не добавит этот бин, и при запросе типа контекст выдаст `NoSuchBeanDefinitionException`, если другой бин этого типа не объявлен. Для сравнения, зарегистрированный при сборке бин может при запуске прочитать `billing.timeout` из `Environment` и получить значение из runtime-конфигурации. Это чтение свойства внутри существующего бина, состав контекста при этом сохраняется.

## Q9. Какие изменения в Observability?

```text
Boot 3.5, Actuator. Команда добавляет наблюдение для операции резервирования
заказа. Нужны длительность по типу заказа и span этой же операции в Zipkin
при включённой трассировке. Тип заказа берётся из фиксированного набора.
```

Micrometer Observation описывает одно наблюдение, которое могут обработать зарегистрированные `ObservationHandler`. Обработчик метрик может записать таймер, а обработчик трассировки — создать span. Для трассировки можно выбрать мост на OpenTelemetry или Brave.

Maven-проект на Boot 3.5 управляет версиями через parent или BOM. Actuator подключает автоконфигурацию, bridge связывает Micrometer Tracing с OpenTelemetry, а экспортёр отправляет spans в Zipkin:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
<dependency>
    <groupId>io.micrometer</groupId>
    <artifactId>micrometer-tracing-bridge-otel</artifactId>
</dependency>
<dependency>
    <groupId>io.opentelemetry</groupId>
    <artifactId>opentelemetry-exporter-zipkin</artifactId>
</dependency>
```

```java
// Observation API вместо Spring Cloud Sleuth
@Service
class OrderService {

    private final ObservationRegistry registry;

    OrderService(ObservationRegistry registry) {
        this.registry = registry;
    }

    public Order process(OrderCommand cmd) {
        return Observation.createNotStarted("order.process", registry)
            .contextualName("process-order")
            .lowCardinalityKeyValue("type", cmd.type().name())
            .observe(() -> doProcess(cmd));
    }
}
```

```yaml
management:
  tracing:
    sampling:
      probability: 1.0   # доля корневых трасс, создаваемых в этой проверке
  zipkin:
    tracing:
      endpoint: http://localhost:9411/api/v2/spans
```

`observe(...)` задаёт границы наблюдения. Метрики и spans зависят от подключённых handlers, а отправка span, от настроек трассировки и sampling. В этом фрагменте `doProcess(cmd)` выполняет резервирование, а `cmd.type()` возвращает enum, например `STANDARD` или `EXPRESS`. При настроенном обработчике метрик вызов для `STANDARD` увеличит счётчик измерений таймера `order.process` с тегом `type=STANDARD` на один. При настроенном обработчике трассировки, положительном решении sampling и доступном Zipkin найдите span `process-order` для того же вызова. В локальной проверке `probability: 1.0` выбирает каждую новую корневую трассу. Если обращений не было, наблюдений этой операции нет. ID заказа в теги метрик не добавляйте. [Spring Boot Tracing](https://docs.spring.io/spring-boot/3.5/reference/actuator/tracing.html).

Spring Cloud Sleuth не поддерживает Boot 3.x. При миграции используйте Micrometer Tracing, если приложению нужна распределённая трассировка.

## Q10. Что нужно знать о поддержке Virtual Threads в Spring Boot 3.2+?

Spring Boot 3.2 на Java 21+ включает виртуальные потоки для поддерживаемых автоконфигураций по настройке:

```yaml
spring:
  threads:
    virtual:
      enabled: true
  main:
    keep-alive: true
```

При стандартной автоконфигурации Boot 3.2 использует виртуальные потоки для подходящего встроенного сервера и создаёт `SimpleAsyncTaskExecutor` и `SimpleAsyncTaskScheduler` с виртуальными потоками. Собственный executor, scheduler или `AsyncConfigurer` может изменить выбор. Сам флаг не включает обработку аннотаций. Для `@Async` и `@Scheduled` обычно нужны `@EnableAsync` и `@EnableScheduling` соответственно.

Виртуальные потоки — daemon-потоки. `spring.main.keep-alive=true` полезно, если иначе не останется обычного потока, удерживающего JVM, например в приложении только с планировщиком. При блокирующем I/O оценивайте пропускную способность на своей нагрузке. Pinning зависит от JDK и операции. Например, блокировка внутри `synchronized` могла привязать виртуальный поток к несущему в Java 21, а JDK 24 устранил этот источник pinning. [Boot 3.2 Virtual Threads](https://docs.spring.io/spring-boot/docs/3.2.3/reference/html/features.html#features.spring-application.virtual-threads) · [Boot 3.2 Task Execution and Scheduling](https://docs.spring.io/spring-boot/docs/3.2.7/reference/html/features.html) · [JEP 491](https://openjdk.org/jeps/491).

Для отдельного участка блокирующего I/O можно явно выбрать executor в Java 21 и проверить, в каком потоке выполняется задача:

```java
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    boolean virtual = executor.submit(() -> Thread.currentThread().isVirtual()).get();
    assert virtual; // запуск с -ea
}
```

Executor создаёт виртуальный поток для каждой задачи. Если задачи используют JDBC, параллелизм доступа к БД по-прежнему ограничен размером пула соединений. Измеряйте время ожидания соединения вместе с задержкой запроса.

## Q11. Какие breaking changes в Spring Security 6?

```java
// Исходная конфигурация на Spring Security 5 и Spring Boot 2.7.
// Цель: Boot 3 и Security 6 при одном DispatcherServlet и одной цепочке.
// Сравниваются прямые GET (DispatcherType.REQUEST) на /public и /orders.
// Для анонимного клиента /public доступен, /orders требует входа через форму.
@EnableWebSecurity
class SecurityConfig extends WebSecurityConfigurerAdapter {
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
            .antMatchers("/public").permitAll()
            .anyRequest().authenticated()
            .and()
            .formLogin();
    }
}
```

В Spring Security 6 удалены `WebSecurityConfigurerAdapter` и прежние методы выбора matcher, включая `antMatchers` и `mvcMatchers`. Современный вариант задаёт `SecurityFilterChain` и использует `requestMatchers` с Lambda DSL.

Пример конфигурации на Spring Security 6:

```java
@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/public").permitAll()
                .anyRequest().authenticated())
            .formLogin(Customizer.withDefaults());
        return http.build();
    }
}
```

Ключевые изменения:
- `WebSecurityConfigurerAdapter` удалён → конфигурация через бин `SecurityFilterChain`.
- В Security 6 используйте `authorizeHttpRequests` для миграции с `authorizeRequests`.
- `antMatchers`/`mvcMatchers` → единый `requestMatchers`.
- Lambda DSL рекомендуется в Security 6 и обязателен в Security 7. В 7 удалены `.and()` и `authorizeRequests`. [Security 7.0 Changes](https://docs.spring.io/spring-security/reference/7.0/whats-new.html).

Почему так: переход с наследования на бин делает конфигурацию композируемой — можно объявить несколько `SecurityFilterChain` для разных URL и управлять их порядком, что с единственным `configure()`-методом было неудобно.

`securityMatcher` задаёт область всей цепочки, включая фильтры входа. Если ограничить единственную цепочку только путём `/public`, защищённый `/orders` и стандартный `/login` окажутся за её пределами. `requestMatchers` внутри `authorizeHttpRequests` выбирает правила для запросов, уже попавших в цепочку. `permitAll` относится к авторизации. Проверка CSRF работает отдельно, например для `POST`.

Проверьте `FORWARD` и `ERROR` отдельными тестами с реальным маршрутом. При `authorizeHttpRequests` вторичный dispatch может авторизоваться снова. Если публичный контроллер делает forward на защищённый путь, второй dispatch может потребовать вход. Настраивайте правила для нужных типов dispatch с учётом назначения маршрутов. [Spring Security 6.5, dispatcher types](https://docs.spring.io/spring-security/reference/6.5/servlet/authorization/authorize-http-requests.html#match-by-dispatcher-type).

## Q12. Что такое RestClient и как он связан с HTTP Interface Clients?

```text
Приложение на Spring Framework 6.1.21 отправляет GET /orders/123 и POST /orders.
Для вызова из сервиса нужен синхронный результат. Другой клиентский модуль
хочет описать те же HTTP-операции в Java-интерфейсе.
Какие API Spring подходят для каждого способа вызова и как они связаны?
```

В Spring Framework 6.1 появился `RestClient`, синхронный HTTP-клиент с fluent API. Spring Boot 3.2 добавил интеграцию, включая автоконфигурируемый builder. `@HttpExchange` описывает декларативный интерфейс, для которого `HttpServiceProxyFactory` создаёт прокси. Через `RestClientAdapter` этот прокси выполняет запросы с помощью `RestClient` (см. Q5). В ветке Framework 6.x также доступен более ранний блокирующий API `RestTemplate`.

Типичные операции читаются как одна цепочка вызовов — выбор метода, URI, тела и извлечение результата:

```java
// Создание
RestClient client = RestClient.create("https://api.example.com");

// GET
Order order = client.get()
    .uri("/orders/{id}", 123)
    .retrieve()
    .body(Order.class);

// POST. request содержит данные нового заказа.
OrderResponse response = client.post()
    .uri("/orders")
    .contentType(MediaType.APPLICATION_JSON)
    .body(request)
    .retrieve()
    .body(OrderResponse.class);

// Обработка ошибок
try {
    client.get().uri("/notfound").retrieve().body(Order.class);
} catch (HttpClientErrorException.NotFound ex) {
    log.error("Not found", ex);
}
```

`RestClient` выполняет блокирующие вызовы. Обёртка результата `exchange` в `Mono.just(...)` не переносит работу на другой поток и не делает I/O неблокирующим. Для неблокирующего HTTP-клиента используйте `WebClient`. [Spring Framework 6.2 REST Clients](https://docs.spring.io/spring-framework/reference/6.2/integration/rest-clients.html).

Время отправки запроса зависит от версии реализации. Для цепочки `client.get().uri("/missing").retrieve().body(String.class)` локальный сервер возвращает 404:

- Framework 6.1.21 отправляет GET на `retrieve()`. Транспортная ошибка возможна уже здесь. При успешной доставке 404 штатный обработчик статуса срабатывает при `body(...)`.
- Framework 6.2.0 создаёт `ResponseSpec` на `retrieve()`. GET отправляется при `body(...)`, там же проверяется статус ответа.

Для POST в 6.1.21 одиночный вызов `retrieve()` уже может выполнить операцию на сервере. Заканчивайте цепочку явным чтением либо `toBodilessEntity()`. При прямом `exchange(...)` обработчики статусов из `retrieve()` не применяются. Callback сам проверяет статус и решает, как обработать ответ. [DefaultRestClient 6.1.21](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.1.21/spring-web/src/main/java/org/springframework/web/client/DefaultRestClient.java) · [DefaultRestClient 6.2.0](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.0/spring-web/src/main/java/org/springframework/web/client/DefaultRestClient.java).

## Q13. Какие изменения в auto-configuration?

```properties
# META-INF/spring.factories в библиотеке для Spring Boot 2.7
# Приложение обновляют до Spring Boot 3.0. Библиотека подключена зависимостью.
# Её пакет вне component scan, явного импорта класса нет.
# Как Boot обнаружит этот класс в качестве кандидата автоконфигурации?
org.springframework.boot.autoconfigure.EnableAutoConfiguration=\
    com.example.MyAutoConfiguration
```

Boot 2.7 добавил `@AutoConfiguration` и регистрацию в `AutoConfiguration.imports`. Формат перечисляет по одному классу на строку.

`META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`:

```text
com.example.MyAutoConfiguration
```

Регистрация авто-конфигураций через `spring.factories` в Spring Boot 3.0 больше **не поддерживается** — работает только новый файл (переходный период был в 2.7, где принимались оба). Сам `spring.factories` жив для других ключей: listeners, initializers, environment post-processors. `@AutoConfiguration` помечает класс как автоконфигурацию и позволяет задать её порядок:

```java
// Также добавлено @AutoConfiguration — marker аннотация
@AutoConfiguration
@ConditionalOnClass(DataSource.class)
public class MyDataSourceAutoConfiguration { ... }
```

Компонентное сканирование или явный `@Import` могут зарегистрировать конфигурационный класс другим путём. Для проверки обнаружения используйте приложение без сканирования пакета библиотеки и без импорта. Даже обнаруженный кандидат может не активироваться: в примере для этого требуется `DataSource` в classpath. [Руководство Boot 3.0, файлы автоконфигурации](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide#auto-configuration-files).

## Q14. Что такое Configuration Properties Migrator?

```properties
# Boot 3.0 с Actuator и Prometheus registry. В application.properties
# осталась настройка Boot 2.7, а значение по новому ключу не задано.
management.metrics.export.prometheus.enabled=false
```

`spring-boot-properties-migrator` анализирует свойства при запуске, сообщает об устаревших именах и временно подставляет новые имена для поддерживаемых переименований. [Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide).

Подключается с `runtime`-областью:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-properties-migrator</artifactId>
    <scope>runtime</scope>
</dependency>
```

При запуске приложения в логах появятся предупреждения об устаревших или переименованных properties с указанием нового имени:

```text
The following properties have been renamed:
  management.metrics.export.prometheus.enabled →
  management.prometheus.metrics.export.enabled
```

С мигратором проверьте, что старый ключ из `application.properties` отключает Prometheus registry. Для наблюдаемого сравнения откройте endpoint `prometheus` через `management.endpoints.web.exposure.include=prometheus` в локальном тесте. С включённым registry он доступен, с отключённым отсутствует. Затем уберите мигратор, задайте `management.prometheus.metrics.export.enabled=false` и повторите проверку. Мигратор работает с ранними источниками окружения. Он может пропустить свойство из `@PropertySource`, которое добавляется при обработке конфигурации. Проверьте такие файлы отдельно. [Метаданные Boot 3.0.0](https://raw.githubusercontent.com/spring-projects/spring-boot/v3.0.0/spring-boot-project/spring-boot-actuator-autoconfigure/src/main/resources/META-INF/additional-spring-configuration-metadata.json).

## Q15. Какие проблемы часто возникают при миграции?

```text
Приложение перешло с Boot 2.7 на Boot 3.0 с Tomcat 10.1.
При запуске сторонний starter регистрирует фильтр в servlet-контейнере.
Сокращённый стек учебного примера:
java.lang.NoClassDefFoundError: javax/servlet/Filter
    at com.example.audit.AuditFilterRegistration.register(AuditFilterRegistration.java:28)
    at org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext.selfInitialize(ServletWebServerApplicationContext.java)
```

Частые сбои при переходе на Spring Boot 3 связаны с зависимостями и настройками. При диагностике проверьте следующие места.

1. **Несовместимость библиотек с Jakarta EE.** Проверьте стек и дерево зависимостей. Если библиотека скомпилирована под `javax.servlet`, обновите её до версии для Jakarta Servlet или замените. Если старый тип используется в коде самого приложения, обновите соответствующий импорт и пересоберите приложение с совместимыми зависимостями.

   В примере `mvn dependency:tree` помогает найти зависимость, которая принесла стартер. Конкретный класс ищите по кадру стека или по ссылкам на типы в байткоде. Если добавить старый Servlet API, legacy-класс может загрузиться, но фильтр с интерфейсом `javax.servlet.Filter` всё равно нельзя зарегистрировать как `jakarta.servlet.Filter` в Tomcat 10.1. После замены проверьте старт, регистрацию фильтра и HTTP-запрос на маршрут, где фильтр должен отработать.

2. **Устаревшие версии библиотек.** Многие требуют апгрейда вместе со Spring Boot, иногда с собственными breaking changes:
```text
- Hibernate 5.x → 6.x (breaking changes в HQL, SQL dialects)
- Spring Cloud Sleuth → Micrometer Tracing
- springfox-swagger → springdoc-openapi
- Lombok: поддержка JDK 17 появилась в 1.18.22
```

Для Lombok выбирайте поддерживаемый патч под фактическую версию JDK компилятора. [Lombok changelog, 1.18.22](https://projectlombok.org/changelog#v1-18-22).

3. **Spring Security 6.** Перенесите конфигурацию с удалённого `WebSecurityConfigurerAdapter` на `SecurityFilterChain` (Q11).

4. **Переименование свойств экспорта метрик.** Например, `management.metrics.export.prometheus.enabled` стало `management.prometheus.metrics.export.enabled` (Q14).
5. **MVC-маршрутизация.** Отдельно проверьте правила сопоставления путей. В Framework 6 по умолчанию отключено необязательное совпадение завершающего слэша. Правила выбора matcher Spring Security мигрируют отдельно (Q11). [Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide).

Разбейте миграцию на этапы (Q3). Сначала стабилизируйте Boot 2.7.x на Java 17, затем проверьте переход на 3.0 и отдельно на целевую ветку 3.x. Прогоняйте тесты после каждого этапа, чтобы определить, где возник сбой.

## See also

- [Spring Boot](spring-boot-interview.md) — основы Spring Boot, auto-configuration
- [Spring Framework](spring-framework-interview.md) — Spring Framework 6 changes
- [Spring Security](spring-security-interview.md) — breaking changes в Spring Security 6
- [Java Virtual Threads](../../programming-languages/java/java-virtual-threads-interview.md) — поддержка в Spring Boot 3.2+
- [Java 17-21](../../programming-languages/java/java-17-21-interview.md) — Java 17 baseline, records, sealed classes
- [GraalVM Native Image](../../jvm/graalvm-native-interview.md) — first-class native support в Spring Boot 3
- [Spring REST Client](spring-rest-client-interview.md), синхронный fluent API и адаптер для HTTP Interface Clients
- [Micrometer](../../monitoring/micrometer-interview.md) — новая Observation API в Spring 6
- [Spring Boot Actuator](spring-boot-actuator-interview.md) — изменения в Actuator endpoints
- [Spring WebFlux](spring-webflux-interview.md) — изменения в WebFlux 6
