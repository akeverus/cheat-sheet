---
title: "Вопросы на собеседовании: Spring Boot"
description: "Глубокие ответы по Spring Boot: автоконфигурация, стартеры, Actuator, встроенные серверы, профили, externalized config, Docker, мониторинг."
tags:
  - interview
  - frameworks
  - spring-boot-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Boot"
  - "Spring Boot interview"
  - "Spring Boot собеседование"
prerequisites:
  - "[[spring-boot]]"
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: `Spring Boot`

Глубокие ответы по `Spring Boot`: автоконфигурация, стартеры, `Actuator`, встроенные серверы, профили, externalized config, `Docker`, мониторинг.

**`Spring Boot`** — стандарт де-факто для быстрого создания production-ready `Java`-приложений на базе `Spring`. Вопросы по автоконфигурации, стартерам, `Actuator`, профилям и развёртыванию — обязательная часть собеседований на позиции `Java / Senior Developer`. Файл охватывает как базовые, так и продвинутые темы, включая архитектуру встроенных серверов, иерархию конфигурации и интеграцию с [Docker](../../devops/docker-interview.md) и [Kubernetes](../../devops/kubernetes-interview.md).

## Полезные ссылки

### Официальная документация

- [Spring Boot Reference](https://docs.spring.io/spring-boot/reference/) — актуальная документация
- [Spring Boot Guides](https://spring.io/guides) — пошаговые руководства
- [Spring Boot Auto-configuration](https://docs.spring.io/spring-boot/reference/using/auto-configuration.html) — механизм автоконфигурации
- [Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/) — мониторинг и управление

### Baeldung

- [Spring Boot Tutorial](https://www.baeldung.com/spring-boot) — обзорный туториал по Spring Boot
- [A Custom Auto-Configuration with Spring Boot](https://www.baeldung.com/spring-boot-custom-auto-configuration) — создание собственной автоконфигурации
- [Creating a Custom Starter with Spring Boot](https://www.baeldung.com/spring-boot-custom-starter) — разработка кастомного стартера
- [Display Auto-Configuration Report in Spring Boot](https://www.baeldung.com/spring-boot-auto-configuration-report) — анализ отчёта автоконфигурации
- [Difference Between @ComponentScan and @EnableAutoConfiguration](https://www.baeldung.com/spring-componentscan-vs-enableautoconfiguration) — сравнение аннотаций
- [Spring Boot Security Auto-Configuration](https://www.baeldung.com/spring-boot-security-autoconfiguration) — автоконфигурация безопасности
- [Order of Configuration in Spring Boot](https://www.baeldung.com/spring-boot-configuration-order) — порядок применения конфигурации

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Spring Boot**
- [Q1. (!) Что такое `Spring Boot` и какие проблемы он решает?](#q1--что-такое-spring-boot-и-какие-проблемы-он-решает)
- [Q2. (!) В чём разница между `Spring` и `Spring Boot`?](#q2--в-чём-разница-между-spring-и-spring-boot)
- [Q3. Что делает аннотация `@SpringBootApplication`?](#q3-что-делает-аннотация-springbootapplication)
- [Q4. Как настроить `Spring Boot` с помощью `Maven` / `Gradle`?](#q4-как-настроить-spring-boot-с-помощью-maven--gradle)
- [Q5. Что такое `Spring Initializr`?](#q5-что-такое-spring-initializr)

**Starters и механизм стартеров**
- [Q6. (!) Что такое `Starters` и как они устроены?](#q6--что-такое-starters-и-как-они-устроены)
- [Q7. (!) Какие наиболее популярные `Starters`?](#q7--какие-наиболее-популярные-starters)
- [Q8. (!) Как создать свой `Starter`?](#q8--как-создать-свой-starter)

**Автоконфигурация**
- [Q9. (!) Как работает auto-configuration — полный поток?](#q9--как-работает-auto-configuration--полный-поток)
- [Q10. (!) Какие `@Conditional`-аннотации существуют?](#q10--какие-conditional-аннотации-существуют)
- [Q11. Как отключить конкретную автоконфигурацию?](#q11-как-отключить-конкретную-автоконфигурацию)
- [Q12. (!) Как зарегистрировать пользовательскую автоконфигурацию?](#q12--как-зарегистрировать-пользовательскую-автоконфигурацию)

**Встроенные серверы**
- [Q13. (!) Какие встроенные серверы поддерживает `Spring Boot`?](#q13--какие-встроенные-серверы-поддерживает-spring-boot)
- [Q14. (!) Архитектура встроенного сервера — как `Spring Boot` запускает `Tomcat`?](#q14--архитектура-встроенного-сервера--как-spring-boot-запускает-tomcat)

**Конфигурация и профили**
- [Q15. (!) Иерархия внешней конфигурации (`Externalized Configuration`)](#q15--иерархия-внешней-конфигурации-externalized-configuration)
- [Q16. Что такое `application.properties` и `application.yml`?](#q16-что-такое-applicationproperties-и-applicationyml)
- [Q17. (!) Как использовать профили (`profiles`)?](#q17--как-использовать-профили-profiles)
- [Q18. (!) Как использовать `@ConfigurationProperties`?](#q18--как-использовать-configurationproperties)
- [Q19. Как изменить порт по умолчанию?](#q19-как-изменить-порт-по-умолчанию)

**Actuator и мониторинг**
- [Q20. (!) Что такое `Spring Boot Actuator`?](#q20--что-такое-spring-boot-actuator)
- [Q21. (!) Какие эндпоинты Actuator дают дамп потоков, дамп кучи и управление уровнями логирования?](#q21--какие-эндпоинты-actuator-дают-дамп-потоков-дамп-кучи-и-управление-уровнями-логирования)
- [Q22. Как создать custom `Actuator` endpoint?](#q22-как-создать-custom-actuator-endpoint)
- [Q23. (!) Как настроить мониторинг и метрики (`Micrometer`)?](#q23--как-настроить-мониторинг-и-метрики-micrometer)
- [Q24. Как настроить health check для `Kubernetes`?](#q24-как-настроить-health-check-для-kubernetes)

**Развёртывание и DevTools**
- [Q25. (!) Что такое executable `JAR` и как он устроен?](#q25--что-такое-executable-jar-и-как-он-устроен)
- [Q26. Как развернуть `Spring Boot` в виде `JAR` и `WAR`?](#q26-как-развернуть-spring-boot-в-виде-jar-и-war)
- [Q27. Как упаковать `Spring Boot` в `Docker` образ?](#q27-как-упаковать-spring-boot-в-docker-образ)
- [Q28. Что такое `Spring Boot DevTools`?](#q28-что-такое-spring-boot-devtools)

**Тестирование**
- [Q29. (!) Как отключить автоконфигурацию для тестов?](#q29--как-отключить-автоконфигурацию-для-тестов)
- [Q30. Какие основные аннотации `Spring Boot` предлагает?](#q30-какие-основные-аннотации-spring-boot-предлагает)
- [Q36. (!) Что такое тестовые срезы (`@WebMvcTest`, `@DataJpaTest`)?](#q36--что-такое-тестовые-срезы-webmvctest-datajpatest)
- [Q37. (!) Как работает `@SpringBootTest` и какие режимы запуска контекста существуют?](#q37--как-работает-springboottest-и-какие-режимы-запуска-контекста-существуют)

**Продвинутые темы**
- [Q31. Как использовать `Spring Boot` как приложение командной строки?](#q31-как-использовать-spring-boot-как-приложение-командной-строки)
- [Q32. Как настроить логирование?](#q32-как-настроить-логирование)
- [Q33. Как мигрировать с `Spring` на `Spring Boot`?](#q33-как-мигрировать-с-spring-на-spring-boot)
- [Q34. (!) Что такое `GraalVM Native Image` в `Spring Boot`?](#q34--что-такое-graalvm-native-image-в-spring-boot)
- [Q35. (!) Жизненный цикл `Spring Boot` приложения](#q35--жизненный-цикл-spring-boot-приложения)
- [Q38. (!) Как устроены `@ConditionalOnProperty`, `@ConditionalOnMissingBean` и другие условные аннотации?](#q38--как-устроены-conditionalonproperty-conditionalonmissingbean-и-другие-условные-аннотации)
- [Q39. (!) Что такое AOT-обработка в Spring Boot 3.x?](#q39--что-такое-aot-обработка-в-spring-boot-3x)
- [Q40. (!) Как настроить кастомный `HealthIndicator` для Actuator?](#q40--как-настроить-кастомный-healthindicator-для-actuator)
- [Q41. (!) Как работает Spring Boot с несколькими профилями одновременно?](#q41--как-работает-spring-boot-с-несколькими-профилями-одновременно)
- [Q42. Как ограничить экспозицию Actuator endpoints в production?](#q42-как-ограничить-экспозицию-actuator-endpoints-в-production)
- [Q43. (!) Что такое SSL Bundles в Spring Boot и зачем они нужны?](#q43--что-такое-ssl-bundles-в-spring-boot-и-зачем-они-нужны)

---

## Q1. (!) Что такое `Spring Boot` и какие проблемы он решает?

`Spring Boot` — фреймворк поверх `Spring Framework`, который устраняет три ключевые проблемы классического `Spring`:

1. **Автоконфигурация** — регистрирует бины при выполнении условий по classpath, настройкам и определениям бинов.
2. **Зависимости** — стартеры добавляют транзитивные зависимости для нужного стека, а BOM управляет их версиями.
3. **Развёртывание** — встроенный сервер (`Tomcat` / `Jetty` / `Undertow`) позволяет запускать приложение как обычный `JAR` без внешнего сервера приложений.

Примеры ориентированы на Spring Boot 3.5, если версия не указана отдельно.

Точка входа — класс с `@SpringBootApplication` и `SpringApplication.run()`:

```java
@SpringBootApplication
public class MyApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```

Ключевые возможности: умные значения по умолчанию (opinionated defaults), встроенные серверы, `Actuator` для мониторинга, удобное тестирование с `@SpringBootTest` и тестовыми срезами.

> **На собеседовании:** важно подчеркнуть, что `Spring Boot` **не заменяет** `Spring`, а упрощает его использование. Под капотом — тот же `Spring Context`, `DI`, `AOP`.

## Q2. (!) В чём разница между `Spring` и `Spring Boot`?

| Аспект | `Spring Framework` | `Spring Boot` |
|--------|-------------------|---------------|
| Конфигурация | Явная (XML, `@Configuration`) | Автоконфигурация по classpath |
| Зависимости | Зависимости можно объявлять напрямую | Стартеры собирают зависимости, BOM управляет версиями |
| Сервер | Внешний (`Tomcat`, `WildFly`) | Встроенный (`Tomcat` / `Jetty` / `Undertow`) |
| Запуск | WAR на сервер | `java -jar app.jar` |
| Мониторинг | Ручная настройка | `Actuator` из коробки |
| Профили | `@Profile` + XML | `application-{profile}.yml` |

Spring Boot добавляет к Spring Framework условную автоконфигурацию, стартеры и инфраструктуру запуска приложений, включая встроенный сервер для веб-стека.

DI, AOP, транзакции и MVC остаются механизмами Spring Framework. При миграции проверяют, как автоконфигурация взаимодействует с существующими определениями и настройками.

## Q3. Что делает аннотация `@SpringBootApplication`?

```java
package com.example.orders;

/*
com.example
├── orders
│   ├── OrdersApplication
│   └── service.OrderService (@Service)
└── audit.AuditService (@Service)
*/
@SpringBootApplication
class OrdersApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrdersApplication.class, args);
    }
}
```

`@SpringBootApplication` объединяет три аннотации.

Что делает каждая из трёх:
- **`@SpringBootConfiguration`** — помечает класс как источник определений бинов (это специализация `@Configuration`).
- **`@EnableAutoConfiguration`** — включает автоконфигурацию: `Spring Boot` сам создаёт бины по тому, что есть в classpath.
- **`@ComponentScan`** — ищет `@Component` / `@Service` / `@Repository` и регистрирует их как бины.

**Важный нюанс с `@ComponentScan`:** сканирование начинается с пакета, в котором лежит сам класс, и идёт вниз по вложенным пакетам. Поэтому главный класс размещают в корневом пакете проекта — иначе часть компонентов просто не попадёт в контекст.

Полезные атрибуты:
- `exclude` — отключить ненужную автоконфигурацию: `@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)`
- `scanBasePackages` — задать другой корень сканирования, если структура пакетов нестандартная

В примере стандартное сканирование охватывает `OrderService`. Соседний пакет `com.example.audit` находится вне этого дерева. [Аннотация SpringBootApplication](https://docs.spring.io/spring-boot/3.5/reference/using/using-the-springbootapplication-annotation.html).

## Q4. Как настроить `Spring Boot` с помощью `Maven` / `Gradle`?

```text
Один модуль собирается Maven с обязательным корпоративным parent POM.
Другой модуль собирается Gradle. Оба используют Spring Boot 3.3.0
и должны получать согласованные версии зависимостей без версии у каждого стартера.
```

Ключевая ценность здесь — управление версиями. `Spring Boot` поставляет BOM (Bill of Materials), который держит согласованные версии сотен библиотек, поэтому в проекте версии у стартеров можно не указывать вообще.

**Maven** — обычно наследуются от `spring-boot-starter-parent`, который и подключает этот BOM:

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.3.0</version>
</parent>
```

Если наследование невозможно (корпоративный parent POM), используют BOM через `dependencyManagement`:

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>3.3.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

**Gradle**:

```groovy
plugins {
    id 'org.springframework.boot' version '3.3.0'
    id 'io.spring.dependency-management' version '1.1.5'
    id 'java'
}
```

С Gradle можно также импортировать BOM как платформу, например `implementation(platform('org.springframework.boot:spring-boot-dependencies:3.3.0'))`. Версия плагина сборки сама по себе не добавляет ограничений версий библиотек. [Gradle plugin Spring Boot 3.3](https://docs.spring.io/spring-boot/3.3/gradle-plugin/managing-dependencies.html).

## Q5. Что такое `Spring Initializr`?

[Spring Initializr](https://start.spring.io) — веб-инструмент, который генерирует готовый каркас проекта `Spring Boot`, чтобы не собирать `pom.xml`/`build.gradle` и структуру каталогов вручную. На сайте выбирают систему сборки (`Maven` / `Gradle`), язык (`Java` / `Kotlin` / `Groovy`), версию `Spring Boot` и нужные стартеры — на выходе скачивается `ZIP`-архив с настроенным проектом.

Тот же сервис доступен и без браузера: IDE (`IntelliJ IDEA`, `VS Code` с расширением Spring) дёргают `Initializr` API под капотом, а в терминале работает CLI: `spring init --dependencies=web,data-jpa my-project`.

---

## Q6. (!) Что такое `Starters` и как они устроены?

```mermaid
flowchart LR
    A["Команда добавляет HTTP API"]
    B["Нужны MVC и JSON"]
    C["Нужен встроенный сервер"]
    D["Зависимости объявлены в одном проекте"]
```

Стартер даёт одну зависимость для подключения набора библиотек. BOM `spring-boot-dependencies` задаёт управляемые версии, а автоконфигурация регистрирует бины, когда выполняются её условия. Подключение стартера может добавить классы, которые удовлетворяют условиям, но само по себе не гарантирует регистрацию всех бинов.

```mermaid
graph LR
    A["spring-boot-starter-web"] --> B["spring-web<br/>spring-webmvc"]
    A --> C["spring-boot-starter-tomcat"]
    A --> D["spring-boot-starter-json"]
    C --> E["tomcat-embed-core"]
    D --> F["jackson-databind"]
    B -.->|"классы учитываются условиями"| G["WebMvcAutoConfiguration"]
```

Соглашение по именованию:
- **Официальные:** `spring-boot-starter-{name}` (web, data-jpa, security)
- **Сторонние:** `{name}-spring-boot-starter` (mybatis-spring-boot-starter)

Стартер и BOM можно использовать независимо. BOM управляет версиями и сам не добавляет библиотеки. [Creating Your Own Auto-configuration](https://docs.spring.io/spring-boot/3.5/reference/features/developing-auto-configuration.html).

## Q7. (!) Какие наиболее популярные `Starters`?

```text
Spring Boot 3.5. Сравните стандартные транзитивные зависимости
spring-boot-starter-web и spring-boot-starter-data-jpa.
В проекте нет исключений, замен зависимостей и дополнительных стартеров.
```

В таблице зависимости стартеров Spring Boot 3.5.

| Starter | Что включает |
|---------|-------------|
| `spring-boot-starter-web` | `Spring MVC`, встроенный `Tomcat`, `Jackson` |
| `spring-boot-starter-data-jpa` | `Spring Data JPA`, `Hibernate`, пул соединений |
| `spring-boot-starter-security` | `Spring Security`, фильтры аутентификации |
| `spring-boot-starter-test` | JUnit Jupiter, Mockito, AssertJ и инфраструктура Spring Test |
| `spring-boot-starter-actuator` | Эндпоинты мониторинга, `Micrometer` |
| `spring-boot-starter-validation` | `Hibernate Validator`, `Jakarta Validation` |
| `spring-boot-starter-webflux` | Spring WebFlux, сервер Reactor Netty по умолчанию |
| `spring-boot-starter-data-redis` | `Lettuce`, `Spring Data Redis` |
| `spring-boot-starter-cache` | Абстракция кэширования |
| `spring-boot-starter-amqp` | `RabbitMQ`, `Spring AMQP` |

Подробнее о реактивном стеке — в [Spring WebFlux](spring-webflux-interview.md), о работе с данными — в [Spring Data JPA](spring-data-jpa-interview.md).

## Q8. (!) Как создать свой `Starter`?

```text
Spring Boot 3.5. Команды подключают my-library одной зависимостью.
Класс MyService доступен. Библиотечному сервису нужны URL и timeout
из настроек приложения. В одном запуске своих MyService нет.
В другом приложение заранее объявляет один @Bean с возвращаемым типом
MyService и обычными признаками кандидата: autowireCandidate=true,
defaultCandidate=true. Других поставщиков MyService и родительского
контекста нет. Как собрать стартер, чтобы в каждом запуске был один сервис,
а при наличии пользовательского сохранялся именно он?
```

Стартер и автоконфигурацию удобно держать в двух модулях, если конфигурацию нужно подключать независимо. Для небольшой библиотеки допустим один модуль.

**1. Модуль автоконфигурации** (`my-spring-boot-autoconfigure`):

```java
@AutoConfiguration
@ConditionalOnClass(MyService.class)
@EnableConfigurationProperties(MyProperties.class)
public class MyAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public MyService myService(MyProperties props) {
        return new MyService(props.getUrl(), props.getTimeout());
    }
}
```

У метода без параметров аннотации `@ConditionalOnMissingBean` Boot берёт проверяемый тип из возвращаемого типа метода. Условие видит уже обработанные определения. Возвращаемый тип пользовательского `@Bean` должен позволять определить его как `MyService`. В Boot 3.5 проверка по типу пропускает определения, у которых `autowireCandidate=false` или `defaultCandidate=false`. Например, `@Bean(defaultCandidate=false) MyService privateClient()` может сосуществовать с библиотечным сервисом. Для уникальности среди всех определений нужно отдельно обеспечить такой контракт их регистрации. [ConditionalOnMissingBean 3.5.16](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/autoconfigure/condition/ConditionalOnMissingBean.html).

```java
@ConfigurationProperties(prefix = "my.service")
public class MyProperties {
    private String url = "http://localhost:8080";
    private Duration timeout = Duration.ofSeconds(30);
    // getters/setters
}
```

**2. Регистрация** — файл `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`:

```
com.example.MyAutoConfiguration
```

Spring Boot 2.7 уже поддерживает `AutoConfiguration.imports`. В 3.x ключ `EnableAutoConfiguration` в `spring.factories` больше не регистрирует кандидатов автоконфигурации. [Spring Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide).

**3. Зависимости стартера.** Если модули разделены, `my-spring-boot-starter` подтягивает модуль автоконфигурации и библиотеки.

Стартер объявляет зависимости от `my-library` и `my-spring-boot-autoconfigure`. Модуль автоконфигурации использует `spring-boot-autoconfigure` и проверяет наличие библиотечного класса через `@ConditionalOnClass`. [Создание автоконфигурации и стартера](https://docs.spring.io/spring-boot/3.5/reference/features/developing-auto-configuration.html).

---

## Q9. (!) Как работает auto-configuration — полный поток?

```text
Spring Boot 3.5. Три кандидата автоконфигурации из подключённых библиотек.
CacheAutoConfiguration требует CacheClient. Класс есть в classpath,
но конфигурация указана в списке исключений.
MailAutoConfiguration требует MailClient. Этого класса в classpath нет.
В spring-autoconfigure-metadata.properties у MailAutoConfiguration
есть запись ConditionalOnClass с полным именем MailClient.
ClockAutoConfiguration объявляет бин Clock только при его отсутствии.
Пользовательская конфигурация не регистрирует Clock.
Как Boot обработает этих кандидатов?
```

Spring Boot 3.5 загружает кандидатов автоконфигурации из `AutoConfiguration.imports`. Условия отбора могут зависеть от classpath, свойств, зарегистрированных определений и типа приложения.

Вызов `SpringApplication.run()` создаёт контекст. При разборе конфигурации `@EnableAutoConfiguration` подключает `AutoConfigurationImportSelector`, который отбирает кандидатов для импорта. В этом примере `CacheAutoConfiguration` исключена, `MailAutoConfiguration` не проходит условие по классу, а `ClockAutoConfiguration` может зарегистрировать `Clock` при выполнении заданного условия.

В примере метаданные позволяют `OnClassCondition` снять `MailAutoConfiguration` ещё в фильтре импорта. Без записи в `spring-autoconfigure-metadata.properties` кандидат может пройти ранний фильтр. Условие на классе будет проверено при разборе конфигурации. Бины Mail не появятся в обоих случаях. [OnClassCondition 3.5.16](https://raw.githubusercontent.com/spring-projects/spring-boot/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/condition/OnClassCondition.java#L184).

Ключевые этапы:

1. `AutoConfigurationImportSelector` получает список кандидатов. В Spring Boot 2.7 доступны оба формата регистрации, а в 3.x используется `.imports`.
2. Обрабатываются исключения, фильтры импорта и порядок конфигураций.
3. Условия проверяются в соответствующих точках обработки конфигураций и определений бинов. Регистрация определения и создание экземпляра — разные этапы. [Creating Your Own Auto-configuration](https://docs.spring.io/spring-boot/3.5/reference/features/developing-auto-configuration.html).

**Отладка:** запуск с `--debug` или `debug=true` выводит отчёт `CONDITIONS EVALUATION REPORT` — какие автоконфигурации включены/пропущены и почему.

## Q10. (!) Какие `@Conditional`-аннотации существуют?

```text
Spring Boot 3.5. Библиотека может предоставить DataSource, если класс
доступен, в настройках есть spring.datasource.url и нет заранее объявленного
кандидата DataSource с подходящим типом. Конфигурация развёртывания
либо пропускает URL, либо поставляет пригодный JDBC URL PostgreSQL.
Драйвер PostgreSQL и HikariCP установлены. Из других фабрик доступна
штатная автоконфигурация Boot, обрабатываемая после библиотечной.
Какие условия нужны на классе конфигурации и на фабричном методе?
```

| Аннотация | Условие |
|-----------|---------|
| `@ConditionalOnClass` | Класс присутствует в classpath |
| `@ConditionalOnMissingClass` | Класс отсутствует в classpath |
| `@ConditionalOnBean` | Бин уже зарегистрирован в контексте |
| `@ConditionalOnMissingBean` | Бин **не** зарегистрирован — самая частая |
| `@ConditionalOnProperty` | Свойство имеет определённое значение |
| `@ConditionalOnResource` | Ресурс доступен в classpath |
| `@ConditionalOnWebApplication` | Приложение — веб (Servlet или Reactive) |
| `@ConditionalOnNotWebApplication` | Приложение — не веб |
| `@ConditionalOnExpression` | SpEL-выражение возвращает `true` |
| `@ConditionalOnJava` | Определённая версия Java |
| `@ConditionalOnCloudPlatform` | Определённая облачная платформа |

Пример комбинации:

```java
@AutoConfiguration(before = DataSourceAutoConfiguration.class)
@EnableConfigurationProperties(DataSourceProperties.class)
@ConditionalOnClass(DataSource.class)
@ConditionalOnProperty(prefix = "spring.datasource", name = "url")
public class CustomDataSourceAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public DataSource dataSource(DataSourceProperties props) {
        return props.initializeDataSourceBuilder().build();
    }
}
```

При установленных драйвере PostgreSQL и HikariCP фабрика использует указанный URL и пул HikariCP. Обычное `@ConditionalOnProperty` без `havingValue` проверяет наличие свойства и отклоняет значение `false` без учёта регистра. Пустая строка проходит условие, а `DataSourceProperties` при наличии, например, H2 может подобрать встроенную БД. В примере допустимость URL обеспечивает конфигурация развёртывания. Если этот контракт отсутствует, валидируйте URL при связывании настроек для выбранной фабрики либо напишите отдельное условие с явным правилом допуска. [OnPropertyCondition 3.5.16](https://raw.githubusercontent.com/spring-projects/spring-boot/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/condition/OnPropertyCondition.java#L140).

`@ConditionalOnMissingBean` учитывает определения, обработанные к моменту проверки. При зависимости от другой автоконфигурации важен порядок обработки. Общего порядка для всех видов условий нет (Q38). [Creating Your Own Auto-configuration](https://docs.spring.io/spring-boot/3.5/reference/features/developing-auto-configuration.html).

## Q11. Как отключить конкретную автоконфигурацию?

```java
// Spring Boot 3.5. Нужно отключить только DataSourceAutoConfiguration.
@SpringBootApplication
class MyApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```

Иногда автоконфигурация мешает: например, в classpath есть стартер JDBC, но приложение запускается без БД. Если нет настроенного подключения и встроенной БД, попытка автоконфигурации `DataSource` может привести к ошибке запуска. На этот случай есть три способа точечно выключить конкретную конфигурацию.

**1. Через аннотацию:**

```java
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class MyApplication { }
```

**2. Через свойства:**

```properties
spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
```

**3. Через `@EnableAutoConfiguration`:**

```java
@EnableAutoConfiguration(exclude = {DataSourceAutoConfiguration.class, SecurityAutoConfiguration.class})
public class MyConfiguration { }
```

> `exclude` принимает массив — можно отключить сразу несколько автоконфигураций.

## Q12. (!) Как зарегистрировать пользовательскую автоконфигурацию?

```text
Spring Boot 3.5. В JAR библиотеки уже есть классы
com.example.MyAutoConfiguration и com.example.AnotherAutoConfiguration.
Пакет библиотеки находится вне component scan приложения.
Как сделать эти классы кандидатами на автоконфигурацию?
```

Чтобы `Spring Boot` подхватил вашу автоконфигурацию автоматически (как библиотечную), её мало пометить аннотацией — класс нужно зарегистрировать в специальном файле. `Spring Boot` читает этот файл на старте и добавляет перечисленные классы в список кандидатов автоконфигурации, после чего к ним применяются `@Conditional`-проверки.

**Spring Boot 2.7 и 3.x:** создать файл `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` с полным именем класса (по одному на строку):

```
com.example.MyAutoConfiguration
com.example.AnotherAutoConfiguration
```

**Исторический формат до 2.7.** Ключ `EnableAutoConfiguration` в `META-INF/spring.factories`. Boot 2.7 поддерживал оба формата, а Boot 3.x для этой регистрации читает только `AutoConfiguration.imports`:

```properties
org.springframework.boot.autoconfigure.EnableAutoConfiguration=\
  com.example.MyAutoConfiguration,\
  com.example.AnotherAutoConfiguration
```

`@AutoConfiguration` доступна с Boot 2.7 и позволяет задать порядок относительно других автоконфигураций. [Spring Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide).

---

## Q13. (!) Какие встроенные серверы поддерживает `Spring Boot`?

```groovy
// Spring Boot 3.5, Servlet-приложение. Нужно перейти на Undertow.
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
}
```

В Spring Boot 3.5 Servlet-стартер по умолчанию подключает Tomcat, а WebFlux-стартер подключает Reactor Netty. В Boot 3.5 доступны альтернативы, среди которых Jetty и Undertow для Servlet и WebFlux. В Boot 4.0 поддержку Undertow убрали. [Серверы Boot 3.5](https://docs.spring.io/spring-boot/3.5/how-to/webserver.html) · [Руководство по миграции на Boot 4.0](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Migration-Guide#undertow).

| Сервер | Starter | Когда выбирать |
|--------|---------|-------------|
| **Tomcat** | `spring-boot-starter-tomcat` (по умолчанию в `starter-web`) | Дефолт. Самый зрелый, широкое комьюнити, NIO-коннектор — берите, если нет причин не брать |
| **Jetty** | `spring-boot-starter-jetty` | HTTP/2 из коробки, хорош для WebSocket |
| **Undertow** | `spring-boot-starter-undertow` | Альтернатива Tomcat в Boot 3.5 |
| **Reactor Netty** | `spring-boot-starter-reactor-netty` (по умолчанию в `starter-webflux`) | Неблокирующий runtime для WebFlux |

`Tomcat` идёт по умолчанию вместе с `starter-web`, поэтому отдельно его подключать не нужно. Чтобы сменить сервер, исключают `Tomcat` и добавляют альтернативу:

```groovy
implementation('org.springframework.boot:spring-boot-starter-web') {
    exclude group: 'org.springframework.boot', module: 'spring-boot-starter-tomcat'
}
implementation 'org.springframework.boot:spring-boot-starter-undertow'
```

Программная настройка:

```java
@Bean
public WebServerFactoryCustomizer<TomcatServletWebServerFactory> customizer() {
    return factory -> {
        factory.setPort(8080);
        factory.addConnectorCustomizers(connector -> {
            connector.setProperty("maxThreads", "200");
            connector.setProperty("acceptCount", "100");
        });
    };
}
```

## Q14. (!) Архитектура встроенного сервера — как `Spring Boot` запускает `Tomcat`?

```text
Spring Boot 3.5. Servlet-приложение запускается через java -jar.
В classpath есть spring-boot-starter-web и встроенный Tomcat.
В приложении есть MVC-контроллер, пользовательская фабрика сервера не объявлена.
Какие компоненты создадут сервер и подключат к нему обработку MVC-запросов?
```

Процесс запуска Tomcat в Servlet-приложении Spring Boot 3.5:

1. `SpringApplication.run()` определяет тип приложения. Для `SERVLET` Boot создаёт `ServletWebServerApplicationContext`.
2. В ходе `refresh()` контекст получает бин `ServletWebServerFactory`. В заданной конфигурации это `TomcatServletWebServerFactory`. Контекст вызывает `getWebServer(...)` с инициализаторами Servlet-контейнера.
3. Boot создаёт сервер и выполняет регистрации Servlet-компонентов, включая `DispatcherServlet`. При завершении обновления контекста lifecycle-компонент запускает web server, и тот начинает слушать порт.

Ключевые классы:

1. **`ServletWebServerFactory`** — интерфейс фабрики сервера. Реализации: `TomcatServletWebServerFactory`, `JettyServletWebServerFactory`, `UndertowServletWebServerFactory`.
2. **`ServletWebServerFactoryAutoConfiguration`** — выбирает подходящую фабрику по условиям, включая наличие классов, веб-стек и определения бинов.
3. **`WebServerFactoryCustomizer`** — интерфейс для настройки фабрики до создания сервера (порт, SSL, потоки).
4. **`DispatcherServletAutoConfiguration`** — регистрирует `DispatcherServlet` в созданном сервере.

> **На собеседовании:** `Spring Boot` не использует `Tomcat` как внешний контейнер — он **встраивает** `Tomcat` как обычную Java-библиотеку. `Tomcat` создаётся программно, `DispatcherServlet` регистрируется в его контексте, и сервер стартует в том же JVM-процессе.

---

## Q15. (!) Иерархия внешней конфигурации (`Externalized Configuration`)

```text
Spring Boot 3.5. Обычный запуск с включённой обработкой аргументов CLI.
application.yml: server.port: 8081
Переменная окружения: SERVER_PORT=8082
Команда: java -jar app.jar --server.port=8083
Какой порт выберет приложение?
```

Spring Boot читает настройки из упорядоченных источников. Для обычного запуска без дополнительных тестовых источников и глобальных настроек DevTools порядок от более высокого приоритета к низкому выглядит так.

1. Аргументы командной строки.
2. `SPRING_APPLICATION_JSON`.
3. Инициализационные параметры `ServletConfig`, затем `ServletContext`.
4. JNDI-атрибуты из `java:comp/env`.
5. Системные свойства JVM.
6. Переменные окружения ОС.
7. `RandomValuePropertySource` для `random.*`.
8. Внешние профильные файлы, затем обычные внешние файлы.
9. Профильные файлы внутри JAR, затем обычные файлы внутри JAR.
10. `@PropertySource` на классе конфигурации.
11. Значения, заданные через `SpringApplication.setDefaultProperties()`.

В приведённом запуске аргумент `--server.port=8083` имеет приоритет над переменной окружения и YAML. Сервер использует порт `8083`.

**Правило:** источник с более высоким приоритетом перезаписывает значение того же свойства из источника с более низким. То есть значение из `application.yml` — это лишь дефолт, который любой более приоритетный источник может переопределить.

**Что это даёт на практике:**
- Переменные окружения **перезаписывают** `application.yml` — поэтому один и тот же образ контейнера настраивается через env без пересборки.
- При обычном запуске аргументы командной строки имеют приоритет над источниками на схеме, если их обработка включена. Тестовые свойства и глобальные настройки DevTools могут иметь больший приоритет. [Externalized Configuration](https://docs.spring.io/spring-boot/3.5/reference/features/external-config.html).
- Profile-specific файлы вне JAR приоритетнее файлов внутри JAR — внешний `application-prod.yml` рядом с jar перекрывает запакованный.
- Маппинг имён: `spring.datasource.url` → `SPRING_DATASOURCE_URL` (точки → подчёркивания, верхний регистр) — так свойство из yml задаётся переменной окружения.

Секреты не хранить в Git — использовать переменные окружения, [Spring Cloud Config](spring-cloud-interview.md), `Vault`. В `Kubernetes` — `ConfigMap` для несекретных настроек, `Secrets` для паролей.

## Q16. Что такое `application.properties` и `application.yml`?

```text
Одни и те же настройки нужно записать в двух поддерживаемых форматах:
HTTP-порт 8080, контекст /api, URL jdbc:postgresql://localhost/app
и имя пользователя из DB_USER со значением admin при отсутствии переменной.
Как каждый формат представляет вложенные свойства?
```

Это два основных файла конфигурации `Spring Boot` в `src/main/resources`, где задаются настройки приложения — порт, БД, логирование и т.д. Форматы взаимозаменяемы: выбор между ними — вопрос вкуса. `.properties` плоский и привычный, `.yml` иерархический и компактнее для вложенных свойств. Если оба формата лежат в одной локации, `.properties` имеет приоритет над YAML. При сравнении файлов из разных локаций учитывайте их порядок и группы.

**YAML** — иерархическая структура, удобнее для вложенных свойств:

```yaml
server:
  port: 8080
  servlet:
    context-path: /api
spring:
  datasource:
    url: jdbc:postgresql://localhost/app
    username: ${DB_USER:admin}
  profiles:
    active: ${SPRING_PROFILES_ACTIVE:dev}
```

**Properties** — плоская структура:

```properties
server.port=8080
server.servlet.context-path=/api
spring.datasource.url=jdbc:postgresql://localhost/app
spring.datasource.username=${DB_USER:admin}
spring.profiles.active=${SPRING_PROFILES_ACTIVE:dev}
```

Подстановка `${имя:значение}` разрешает имя через `Environment` и использует указанное значение по умолчанию, если свойство отсутствует. В примере `DB_USER` можно передать через переменную окружения.

## Q17. (!) Как использовать профили (`profiles`)?

```text
Один JAR Spring Boot 3.5 запускается в окружениях dev и prod.
При выборе dev нужны настройки разработки и devtools.
Здесь devtools обозначает профиль прикладной диагностики.
При выборе prod нужны настройки production, мониторинг и security.
Оба окружения используют общую настройку db. Как описать эти наборы?
```

**Профили** — это именованные наборы настроек и бинов, которые включаются по окружению. Одна сборка, разное поведение: в `dev` — in-memory БД и debug-логи, в `prod` — внешняя БД и security. Код при этом не меняется — переключается только активный профиль.

**Активация:**
- `application.yml`: `spring.profiles.active: dev`
- Командная строка: `--spring.profiles.active=prod`
- Переменная окружения: `SPRING_PROFILES_ACTIVE=prod`
- Тесты: `@ActiveProfiles("test")`

**Profile-specific файлы:** `application-dev.yml`, `application-prod.yml` — загружаются при активном профиле.

**Группы профилей** (Spring Boot 2.4+):

```yaml
spring:
  profiles:
    group:
      prod: db,monitoring,security
      dev: db,devtools
```

Группы объявляют в общем документе. Профиль с именем `devtools` включает прикладные настройки и бины. У модуля Spring Boot DevTools отдельные правила подключения и запуска. Автоматический restart по умолчанию выключен в полностью упакованном приложении (Q28). [Профили](https://docs.spring.io/spring-boot/3.5/reference/features/profiles.html) · [DevTools](https://docs.spring.io/spring-boot/3.5/reference/using/devtools.html).

**Условные бины:**

```java
@Configuration
@Profile("prod")
public class ProdCacheConfig {
    @Bean
    public CacheManager cacheManager(RedisConnectionFactory factory) {
        return RedisCacheManager.builder(factory).build();
    }
}
```

**Рекомендации:**
- `application.yml` — общие настройки по умолчанию (то, что одинаково везде)
- `application-dev.yml` — `DEBUG`-логирование, in-memory БД
- `application-prod.yml` — `INFO`-логирование, внешняя БД, security
- Не хранить секреты в profile-файлах — выносить их в env-переменные (файлы попадают в Git)

## Q18. (!) Как использовать `@ConfigurationProperties`?

```text
Spring Boot 3.5, подключён spring-boot-starter-validation.
Приложение читает настройки почты с префиксом app.mail.
Нужны непустой host, числовой port, timeout типа Duration
и вложенные retry.max-attempts (минимум 1) и retry.delay.
Как связать эти свойства с классом и проверить их при запуске?
```

`@ConfigurationProperties` типобезопасно привязывает группу свойств из `Environment` к классу. Например, свойства из `application.yml` с префиксом `app.mail` можно привязать к `MailProperties` с полями типов `int`, `Duration` и вложенным объектом. Через `@Validated` можно проверить значения на старте. `@Value("${...}")` обычно используют для отдельных значений.

```java
@ConfigurationProperties(prefix = "app.mail")
@Validated
public class MailProperties {
    @NotBlank
    private String host;
    private int port = 587;
    @DurationUnit(ChronoUnit.SECONDS)
    private Duration timeout = Duration.ofSeconds(30);
    @Valid
    private final Retry retry = new Retry();

    public static class Retry {
        @Min(1)
        private int maxAttempts = 3;
        private Duration delay = Duration.ofMillis(500);
        // getters/setters
    }
    // getters/setters
}
```

```yaml
app:
  mail:
    host: smtp.example.com
    port: 465
    timeout: 60s
    retry:
      max-attempts: 5
      delay: 1s
```

Для примера импортируйте `jakarta.validation.Valid` и ограничения из `jakarta.validation.constraints`. `@Valid` передаёт проверку во вложенный объект. Если в этом YAML заменить `max-attempts: 5` на `max-attempts: 0`, связывание бина завершится ошибкой валидации и контекст не стартует. [Валидация ConfigurationProperties](https://docs.spring.io/spring-boot/3.5/reference/features/external-config.html#features.external-config.typesafe-configuration-properties.validation).

Регистрация:
- `@EnableConfigurationProperties(MailProperties.class)` на конфигурации
- Или `@ConfigurationPropertiesScan` — сканирует пакеты автоматически

**`spring-boot-configuration-processor`** — аннотационный процессор, генерирует `META-INF/spring-configuration-metadata.json` для автодополнения в IDE.

## Q19. Как изменить порт по умолчанию?

```text
Встроенный сервер Spring Boot 3.5 слушает 8080. В проекте нужен порт 9090.
Порт берётся из стандартных настроек Boot, обработка CLI включена,
пользовательский код порт фабрики не меняет.
Один раз то же приложение нужно запустить на 9191 без пересборки.
Как задать постоянный порт и разово выбрать другой при запуске?
```

Для постоянного порта запишите `server.port: 9090` в `application.yml`. Для разового запуска передайте `java -jar app.jar --server.port=9191`. Аргумент перекрывает файл (Q15). Системное свойство передают до `-jar`, например `java -Dserver.port=9191 -jar app.jar`.

**Отдельный сценарий программной настройки.** Если приложение должно само назначать порт фабрики, можно использовать customizer:

```java
@Bean
public WebServerFactoryCustomizer<ConfigurableWebServerFactory> customizer() {
    return factory -> factory.setPort(9090);
}
```

При обычном порядке штатный customizer Boot с порядком `0` применяет `server.port` раньше обычного пользовательского customizer без заданного порядка. В таком случае код с `setPort(9090)` переопределит даже порт `9191` из CLI. [ServletWebServerFactoryCustomizer 3.5.16](https://raw.githubusercontent.com/spring-projects/spring-boot/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/web/servlet/ServletWebServerFactoryCustomizer.java#L67).

`server.port=0` — случайный свободный порт (полезно для тестов и микросервисов с service discovery).

---

## Q20. (!) Что такое `Spring Boot Actuator`?

```mermaid
flowchart LR
    A["Kubernetes проверяет состояние приложения"]
    B["Оператор исследует отдельное измерение"]
    C["Prometheus регулярно собирает метрики"]
    D["Grafana показывает временные ряды"]
    E["Оператор меняет уровень логирования"]
```

```text
Spring Boot 3.5 с Actuator и Prometheus registry.
Нужные HTTP-эндпоинты и группы здоровья экспонированы, используются
стандартный базовый путь и отдельные права Kubernetes, оператора
и сборщика. Сопоставьте задачи на схеме с маршрутами и потребителями.
```

Actuator добавляет инфраструктуру диагностики и управления. Наличие эндпоинта зависит от необходимых компонентов и разрешённых операций (`management.endpoint.<id>.access`). Экспозиция определяет, доступен ли он по HTTP или JMX. Авторизация определяет, кто может его вызвать.

Подключение:

    implementation 'org.springframework.boot:spring-boot-starter-actuator'

Основные возможности:
- **Health checks** — состояние приложения и зависимостей (например, БД и Redis при подходящей автоконфигурации)
- **Метрики** — через `Micrometer` (JVM, HTTP, кастомные)
- **Информация об окружении** — конфигурация, переменные, бины
- **Управление** — изменение уровня логирования, thread dump, heap dump

При стандартном HTTP-префиксе `/actuator` задачи распределяются по разным маршрутам:

- `/actuator/health` показывает состояние приложения и зарегистрированных проверок. Для Kubernetes используют группы `/actuator/health/liveness` и `/actuator/health/readiness`, если группы доступны (Q24).
- `/actuator/metrics` перечисляет имена метрик Micrometer. Через `/actuator/metrics/{name}` оператор читает измерения выбранной метрики для диагностики (Q21).
- `/actuator/prometheus` отдаёт данные в формате для scrape. Нужны реестр Prometheus, разрешённый endpoint, HTTP-экспозиция и доступ для сборщика. Prometheus опрашивает экземпляры приложения, а Grafana может читать собранные данные из Prometheus (Q23).

```mermaid
flowchart LR
    K["Kubernetes"] --> H["/actuator/health/{group}"]
    O["Оператор"] --> M["/actuator/metrics"]
    P["Prometheus"] -->|scrape| S["/actuator/prometheus"]
    G["Grafana"] -->|запросы к источнику данных| P
```

Информацию о приложении и окружении, дампы и настройки логгеров предоставляют отдельные эндпоинты (Q21). [Метрики Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/actuator/metrics.html#actuator.metrics.export.prometheus).

Spring Boot 3.5 по HTTP по умолчанию экспонирует только `health`. Для остальных эндпоинтов список задают в `management.endpoints.web.exposure.include`. Для одновременных проверок, диагностики `jvm.memory.used`, scrape и работы с логгерами экспонируйте `health,metrics,prometheus,loggers`. Включите используемые группы здоровья (Q24), выделите сборщику чтение метрик Prometheus, а оператору диагностику и разрешённые операции с логгерами (Q21, Q42). Разграничение доступа настраивают отдельно. [Actuator Endpoints](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html).

## Q21. (!) Какие эндпоинты Actuator дают дамп потоков, дамп кучи и управление уровнями логирования?

```text
Spring Boot 3.5. Нужные Actuator-эндпоинты доступны по HTTP,
и у инженера есть права на чтение и изменение уровней логирования.
Доступ на запись разрешён настройками Actuator. Запрос изменения
удовлетворяет HTTP-политике, включая CSRF, если она применяется.
Нужно снять дамп потоков и дамп кучи, затем изменить уровень логирования
одного логгера без перезапуска приложения.
```

В Boot 3.5 по HTTP по умолчанию экспонируется только `health`. Остальные строки таблицы показывают возможные эндпоинты. Для доступа могут понадобиться дополнительные бины или зависимости, разрешение операций, экспозиция и подходящее правило авторизации.

| Категория | Endpoint | Описание |
|-----------|----------|----------|
| **Health** | `/actuator/health` | Состояние приложения (UP/DOWN) |
| | `/actuator/health/liveness` | Liveness probe для K8s |
| | `/actuator/health/readiness` | Readiness probe для K8s |
| **Метрики** | `/actuator/metrics` | Список всех метрик |
| | `/actuator/metrics/{name}` | Значение конкретной метрики |
| | `/actuator/prometheus` | Метрики в формате Prometheus |
| **Информация** | `/actuator/info` | Информация о приложении |
| | `/actuator/env` | Свойства окружения |
| | `/actuator/configprops` | Все `@ConfigurationProperties` |
| | `/actuator/beans` | Все бины в контексте |
| | `/actuator/mappings` | Все HTTP-маппинги |
| | `/actuator/conditions` | Отчёт автоконфигурации |
| **Диагностика** | `/actuator/threaddump` | Дамп потоков |
| | `/actuator/heapdump` | Дамп кучи (бинарный файл) |
| | `/actuator/loggers` | Управление уровнями логирования |
| | `/actuator/caches` | Кэши приложения |
| **Управление** | `/actuator/shutdown` | Graceful shutdown (отключён по умолчанию) |
| | `/actuator/refresh` | Обновление конфигурации (Spring Cloud) |

**Настройка экспозиции:**

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,threaddump,heapdump,loggers
  endpoint:
    health:
      show-details: when-authorized
    shutdown:
      access: none
```

Дампы получают через `GET /actuator/threaddump` и `GET /actuator/heapdump`. Уровень меняют через `POST /actuator/loggers/{logger.name}` (Q32). Выделите операторам права на эти маршруты отдельно. При включённой CSRF-защите запрос изменения уровня должен пройти и её проверку. [Actuator и CSRF](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.security.csrf).

## Q22. Как создать custom `Actuator` endpoint?

```text
Spring Boot 3.5, Actuator, доступен DataSource. Проверка схемы orders
должна дополнять общий ответ о здоровье базы, доступность подключения
уже проверяется штатно. Отдельный management-ресурс должен читать
и менять флаги в памяти экземпляра. До изменения darkMode выключен.
У оператора есть права, запрос записи удовлетворяет HTTP-политике.
Как расширить Actuator для каждой задачи?
```

Actuator расширяется двумя способами в зависимости от задачи: если нужно добавить свою проверку в `/health` — реализуют `HealthIndicator`; если нужен совершенно новый endpoint со своими данными и операциями — пишут класс с `@Endpoint`.

Если достаточно проверки подключения, используйте штатный индикатор `db`. Добавляйте свой `HealthIndicator`, когда нужно проверить конкретный контракт приложения, например доступ к схеме `orders`. Ниже пример для PostgreSQL, где учётная запись должна видеть эту схему. [DataSource Health](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.health.datasource).

```java
@Component
public class OrdersSchemaHealthIndicator implements HealthIndicator {
    private final DataSource dataSource;

    public OrdersSchemaHealthIndicator(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Health health() {
        try (Connection conn = dataSource.getConnection();
             ResultSet schemas = conn.getMetaData().getSchemas(null, "orders")) {
            return schemas.next() ? Health.up().build() : Health.down().build();
        } catch (SQLException e) {
            return Health.down().build();
        }
    }
}
```

**Полностью кастомный endpoint:**

```java
@Component
@Endpoint(id = "features")
public class FeaturesEndpoint {

    private final Map<String, Boolean> flags = new ConcurrentHashMap<>(
        Map.of("newUI", true, "darkMode", false));

    @ReadOperation
    public Map<String, Boolean> features() {
        return Map.copyOf(flags);
    }

    @WriteOperation
    public void toggleFeature(@Selector String name, boolean enabled) {
        flags.put(name, enabled);
    }
}
```

Скомпилируйте класс с `-parameters`. Добавьте `features` к `management.endpoints.web.exposure.include`, например `health,features`. При разрешённом доступе на запись и выполненной HTTP-политике отправьте `POST /actuator/features/darkMode` с JSON `{"enabled":true}` и `Content-Type: application/json`. Ответ `204` означает успешный вызов операции. Следующий `GET /actuator/features` с разрешением на чтение покажет `"darkMode":true` вместо `false`, если между вызовами не было другой записи и ответ чтения не кэшируется. В примере карта допускает добавление новых имён. Данные живут в одном процессе до перезапуска. [Actuator Endpoints](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html).

## Q23. (!) Как настроить мониторинг и метрики (`Micrometer`)?

```text
Spring Boot 3.5 с Actuator. Prometheus ещё не собирает метрики приложения.
Нужен периодический сбор JVM-метрик и два измерения для вызовов
создания заказа: их число и суммарная длительность. Знаменатель среднего
за интервал: число измеренных вызовов создания заказа в этом интервале
для той же группы тегов. При нуле вызовов среднего нет.
Что настроить в приложении и у сборщика?
```

`Micrometer` — фасад для метрик (аналог SLF4J для логирования). `Spring Boot Actuator` интегрирует `Micrometer` автоматически.

**Подключение Prometheus:**

```groovy
implementation 'io.micrometer:micrometer-registry-prometheus'
```

```yaml
management:
  endpoints:
    web:
      exposure:
        include: prometheus,health,metrics
  metrics:
    tags:
      application: ${spring.application.name}
```

В `prometheus.yml` укажите `metrics_path: /actuator/prometheus` и адрес каждого экземпляра или настройте обнаружение экземпляров. Сборщик должен иметь сетевой доступ и права на этот эндпоинт. В примере выше также экспонированы `health` для проверок состояния и `metrics` для диагностики отдельных измерений. Они обслуживают другие задачи (Q20–Q21). [Prometheus в Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/actuator/metrics.html#actuator.metrics.export.prometheus).

**Типы метрик:**

| Тип | Использование | Пример |
|-----|--------------|--------|
| `Counter` | Монотонно растущий счётчик | Количество запросов |
| `Gauge` | Текущее значение | Размер очереди |
| `Timer` | Длительность + счётчик | Время обработки HTTP |
| `DistributionSummary` | Распределение значений | Размер ответов |

Одна накопленная длительность не позволяет различить один вызов на 300 мс и три по 100 мс. `Timer` регистрирует число и суммарное время измеренных вызовов отдельно. Среднее за интервал получают делением прироста суммарного времени на прирост числа вызовов того же сервиса и набора тегов. Если новых вызовов не было, среднее за интервал отсутствует. [Micrometer Timer](https://docs.micrometer.io/micrometer/reference/1.15/concepts/timers.html).

**Кастомные метрики:**

```java
@Service
@RequiredArgsConstructor
public class OrderService {
    private final MeterRegistry registry;

    public Order createOrder(OrderRequest request) {
        return registry.timer("orders.create", "type", request.getType())
            .record(() -> doCreateOrder(request));
    }
}
```

**JVM-метрики** регистрируются автоматически, как только подключён Actuator: `jvm.memory.used`, `jvm.gc.pause`, `jvm.threads.live`, `system.cpu.usage` — то есть базовый мониторинг рантайма не требует ни строчки кода.

> **Подводный камень:** держите под контролем кардинальность тегов. Каждое уникальное сочетание значений тегов — это отдельный временной ряд в хранилище. Тег `userId` при миллионах пользователей породит миллионы рядов и положит мониторинг-систему. Подробнее — в [Метрики и трейсинг](../../monitoring/metrics-tracing-interview.md) и [Observability](../../monitoring/observability-interview.md).

## Q24. Как настроить health check для `Kubernetes`?

```text
Spring Boot 3.5 в Kubernetes Deployment, Service маршрутизирует
обычный трафик только в готовые Pod. Группы Actuator доступны kubelet
без учётных данных на основном порту 8080. При холодном запуске порт
может не отвечать до двух минут. Kubernetes должен различать
ожидание старта, временную неготовность принимать трафик и сбой,
после которого нужно перезапустить контейнер. Какие проверки настроить?
```

Actuator предоставляет health-группы `liveness` и `readiness`. Kubernetes может использовать путь liveness и для `startupProbe`. Ниже настройка Spring Boot 3.5:

```yaml
management:
  endpoint:
    health:
      probes:
        enabled: true
  health:
    livenessState:
      enabled: true
    readinessState:
      enabled: true
```

**Kubernetes Deployment:**

```yaml
readinessProbe:
  httpGet:
    path: /actuator/health/readiness
    port: 8080
  initialDelaySeconds: 30
  periodSeconds: 10
  failureThreshold: 3
livenessProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
  initialDelaySeconds: 60
  periodSeconds: 15
  failureThreshold: 3
startupProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
  initialDelaySeconds: 10
  periodSeconds: 5
  failureThreshold: 30
```

| Probe | Назначение | При провале |
|-------|-----------|-------------|
| **Readiness** | Готово ли принимать трафик? | Pod перестаёт считаться готовой целью для обычного трафика Service |
| **Liveness** | Живо ли приложение? | kubelet завершает контейнер, затем применяется политика перезапуска |
| **Startup** | Завершился ли старт? | kubelet откладывает liveness и readiness до успеха startup-проверки |

Пока `startupProbe` не прошла, kubelet откладывает liveness и readiness. После исчерпания порога ошибок startup-проверки kubelet завершает контейнер, после чего применяется политика перезапуска. В Deployment действует `restartPolicy: Always`. При холодном старте HTTP-проверка на основном порту сначала не может соединиться. В данном примере проверка раз в 5 секунд с порогом 30 последовательных неудач даёт запас на двухминутный старт. После открытия порта и перехода liveness в `CORRECT` startup по liveness может пройти, пока readiness ещё возвращает 503 из-за работающего runner (Q35). [Kubernetes Probes](https://kubernetes.io/docs/concepts/configuration/liveness-readiness-startup-probes/).

---

## Q25. (!) Что такое executable `JAR` и как он устроен?

**Executable JAR** (fat JAR, uber-JAR) — один самодостаточный файл, в который упакованы и код приложения, и все зависимости, и встроенный сервер. Запускается простым `java -jar app.jar` — ни classpath собирать, ни отдельный `Tomcat` ставить не нужно. Это и делает `Spring Boot` удобным для контейнеров и микросервисов.

Тонкость в том, что обычный JAR не умеет грузить классы из вложенных JAR — спецификация Java этого не предусматривает. Поэтому `Spring Boot` использует свою структуру и собственный загрузчик (`JarLauncher`):

```text
Spring Boot 3.5, запуск: java -jar my-app.jar

my-app.jar
├── META-INF/
│   └── MANIFEST.MF
├── org/springframework/boot/loader/launch/
│   └── JarLauncher.class
└── BOOT-INF/
    ├── classes/
    ├── lib/
    ├── classpath.idx
    └── layers.idx
```

При запуске `java -jar` JVM берёт точку входа из `Main-Class`. В манифесте executable JAR Boot 3.5 это `org.springframework.boot.loader.launch.JarLauncher`. Он настраивает загрузчик классов для `BOOT-INF/classes/` и вложенных зависимостей из `BOOT-INF/lib/`, затем вызывает `main()` класса из `Start-Class`. В типичном приложении этот метод вызывает `SpringApplication.run()`. Файл `classpath.idx` задаёт порядок добавления вложенных JAR в classpath, а `layers.idx` описывает слои, если слоение включено. [Запуск executable JAR](https://docs.spring.io/spring-boot/3.5/specification/executable-jar/launching.html).

**Layers** (для оптимизации Docker-образов):

| Слой | Содержимое | Частота изменений |
|------|-----------|-------------------|
| `dependencies` | Внешние библиотеки | Редко |
| `spring-boot-loader` | Loader-классы | Почти никогда |
| `snapshot-dependencies` | SNAPSHOT-зависимости | Иногда |
| `application` | Код приложения | Часто |

Порядок слоёв от стабильных к изменчивым позволяет `Docker` кэшировать нижние слои.

## Q26. Как развернуть `Spring Boot` в виде `JAR` и `WAR`?

```text
Spring Boot 3.5. Один экземпляр Servlet-приложения запускается самостоятельно
из архива. Второй нужно установить во внешний совместимый Tomcat.
Как различаются упаковка, запускающий компонент и зависимости?
```

**JAR (рекомендуется)** — встроенный сервер, запуск через `java -jar`:

```xml
<packaging>jar</packaging>
```

```groovy
// Gradle — по умолчанию jar
tasks.named('bootJar') {
    archiveFileName = 'app.jar'
}
```

**WAR** — для деплоя на внешний сервер (`Tomcat`, `WildFly`):

```java
@SpringBootApplication
public class MyApplication extends SpringBootServletInitializer {
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(MyApplication.class);
    }
}
```

```groovy
plugins {
    id 'war'
}
dependencies {
    providedRuntime 'org.springframework.boot:spring-boot-starter-tomcat'
}
```

В исполняемом Boot WAR зависимости с `providedRuntime` находятся в `WEB-INF/lib-provided`. Внешний Servlet-контейнер пользуется собственным серверным стеком. При автономном `java -jar app.war` загрузчик Boot также подключает `WEB-INF/lib-provided`. [Traditional Deployment](https://docs.spring.io/spring-boot/3.5/how-to/deployment/traditional-deployment.html).

> **На собеседовании:** JAR с встроенным сервером — стандарт для микросервисов и контейнеров. WAR нужен, когда корпоративная инфраструктура требует деплой на общий сервер приложений.

## Q27. Как упаковать `Spring Boot` в `Docker` образ?

```text
Spring Boot 3.5, Java 21. На входе исходники и Gradle Wrapper.
Нужно собрать executable JAR при сборке Docker-образа.
В итоговом образе нужны Java runtime и приложение.
В итоговом образе не должно быть Gradle, компилятора или исходников.
Финальная стадия начинается с JRE-образа, пользователь которого
по умолчанию имеет UID 0. Оркестратор не переопределяет пользователя.
Итоговый образ должен сам назначить непривилегированного пользователя.
```

**Multi-stage Dockerfile.** Для обоих вариантов имя `bootJar` задано как `app.jar` по рецепту Gradle из Q26. `COPY` берёт именно его, даже если задача `jar` дополнительно создала plain JAR.

В итоговой стадии `USER` задаёт, от чьего имени запустится `ENTRYPOINT`. Без этой инструкции действуют настройки финального базового образа. В условии это UID 0. Если у другой финальной базы уже задан непривилегированный UID, приложение может унаследовать его без собственной инструкции `USER`. [Dockerfile USER](https://docs.docker.com/reference/dockerfile/#user).

```dockerfile
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY gradlew build.gradle settings.gradle ./
COPY gradle ./gradle
RUN ./gradlew dependencies --no-daemon
COPY src ./src
RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D appuser
COPY --from=build /app/build/libs/app.jar app.jar
USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Оптимизация с layers.** Ниже вариант, который использует стадию `build` из первого примера и добавляет отдельную стадию извлечения. [Spring Boot Dockerfiles](https://docs.spring.io/spring-boot/3.5/reference/packaging/container-images/dockerfiles.html).

```dockerfile
FROM eclipse-temurin:21-jre-alpine AS extract
WORKDIR /app
COPY --from=build /app/build/libs/app.jar app.jar
RUN java -Djarmode=tools -jar app.jar extract --layers --destination extracted

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D appuser
COPY --from=extract /app/extracted/dependencies/ ./
COPY --from=extract /app/extracted/spring-boot-loader/ ./
COPY --from=extract /app/extracted/snapshot-dependencies/ ./
COPY --from=extract /app/extracted/application/ ./
USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Buildpacks** (без Dockerfile):

```bash
./gradlew bootBuildImage --imageName=myapp:latest
```

Лучшие практики:
- Не запускать от root (`USER appuser`)
- Использовать `-jre` вместо `-jdk` в production
- Для настройки heap можно использовать `-XX:MaxRAMPercentage`. Процент отсчитывается от доступной JVM памяти, определяемой с учётом лимита контейнера. Оставьте запас для памяти вне heap.
- Передавать конфигурацию через env-переменные

Подробнее — в [Docker](../../devops/docker-interview.md).

## Q28. Что такое `Spring Boot DevTools`?

```text
Разработчик запускает Spring Boot локально из IDE.
После изменения и компиляции класса хочется быстрее увидеть результат.
В развёрнутом приложении автоматический перезапуск из-за изменений файлов не нужен.
```

`DevTools` — модуль, который сокращает цикл «изменил код → увидел результат» при локальной разработке. Главная фишка — автоматический перезапуск контекста при изменении классов, который заметно быстрее полного рестарта приложения.

```groovy
developmentOnly 'org.springframework.boot:spring-boot-devtools'
```

Возможности:

| Функция | Описание |
|---------|----------|
| **Automatic Restart** | Перезапуск при изменении классов (два ClassLoader: base + restart) |
| **LiveReload** | Автоматическое обновление браузера при изменении ресурсов |
| **Property Defaults** | Отключение кэширования поддерживаемых шаблонизаторов и дополнительные настройки для разработки |
| **Remote DevTools** | Удалённое обновление приложения в среде разработки |

**Почему рестарт быстрый.** `DevTools` делит загрузку на два ClassLoader: `base` держит сторонние зависимости (они в сессии не меняются), а `restart` — ваш код. При правке пересоздаётся только `restart`-ClassLoader, библиотеки не перечитываются с диска — отсюда выигрыш по сравнению с полным перезапуском JVM.

**Отключение:**
```properties
spring.devtools.restart.enabled=false
```

> DevTools по умолчанию отключается в полностью упакованном приложении, например при запуске через `java -jar`. Активация одноимённого Spring-профиля (Q17) этого правила не меняет. [DevTools](https://docs.spring.io/spring-boot/3.5/reference/using/devtools.html).

---

## Q29. (!) Как отключить автоконфигурацию для тестов?

```java
// Spring Boot 3.5, Servlet-приложение. Сохраняем полный контекст теста.
// Из автоимпорта надо исключить ровно два класса:
// org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
// org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration
// Остальные бины могут запуститься без этих двух конфигураций.
// Как точечно задать исключения для этого теста?
@SpringBootTest
class MyIntegrationTest {
    @Test
    void contextLoads() {
    }
}
```

Поднимать полный контекст в каждом тесте дорого и часто бессмысленно. Чтобы не тащить лишнюю автоконфигурацию, есть два подхода: использовать **тестовый срез** с ограниченной конфигурацией либо точечно исключить ненужные автоконфигурации в `@SpringBootTest`.

**Тестовые срезы** ограничивают сканирование и подключают набор автоконфигураций для выбранного слоя.

| Аннотация | Что загружает |
|-----------|--------------|
| `@WebMvcTest` | Только MVC-контроллеры, без сервиса и БД |
| `@DataJpaTest` | JPA-срез. Подключение и замена DataSource зависят от версии, настроек и наличия встроенной БД |
| `@WebFluxTest` | Только WebFlux-контроллеры |
| `@JsonTest` | Только JSON-сериализация |
| `@RestClientTest` | Только REST-клиенты |

**Исключение автоконфигурации в `@SpringBootTest`:**

```java
@SpringBootTest(properties = {
    "spring.autoconfigure.exclude="
        + "org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,"
        + "org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration"
})
class MyIntegrationTest { }
```

Свойство исключает указанные классы автоконфигурации из контекста теста. Если приложение объявляет собственные бины `DataSource` или `SecurityFilterChain`, они по-прежнему обрабатываются как пользовательская конфигурация. Пример предполагает, что оставшиеся бины могут запуститься без исключённых настроек. `UserDetailsServiceAutoConfiguration` и `ManagementWebSecurityAutoConfiguration` (при наличии Actuator) остаются отдельными кандидатами и оценивают свои условия самостоятельно. [UserDetailsServiceAutoConfiguration](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/autoconfigure/security/servlet/UserDetailsServiceAutoConfiguration.html) · [ManagementWebSecurityAutoConfiguration](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/actuate/autoconfigure/security/servlet/ManagementWebSecurityAutoConfiguration.html). [Исключение автоконфигурации](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/autoconfigure/EnableAutoConfiguration.html).

В Boot 3.5 для подмены бина используйте `@MockitoBean` из Spring Framework 6.2. Прежняя `@MockBean` устарела с Boot 3.4. `@TestPropertySource` меняет свойства тестового контекста.

Подробнее о тестировании — в [Интеграционное тестирование](../../testing/integration-testing-interview.md) и [Юнит-тестирование](../../testing/unit-testing-interview.md).

## Q30. Какие основные аннотации `Spring Boot` предлагает?

```text
Spring Boot 3.5. В одном модуле нужно связать группу свойств с типизированной
моделью, в библиотеке описать конфигурацию для автоимпорта, а в тесте
загрузить только слой Spring MVC. Какая аннотация отвечает за каждую задачу?
```

| Аннотация | Назначение |
|-----------|-----------|
| `@SpringBootApplication` | Точка входа = `@Configuration` + `@EnableAutoConfiguration` + `@ComponentScan` |
| `@EnableAutoConfiguration` | Включить автоконфигурацию |
| `@ConfigurationProperties` | Типобезопасная привязка свойств |
| `@ConditionalOnClass` | Условная регистрация бина |
| `@ConditionalOnMissingBean` | Условие отсутствия подходящего определения бина на момент проверки |
| `@ConditionalOnProperty` | Бин по значению свойства |
| `@AutoConfiguration` | Класс автоконфигурации (Spring Boot 3.x) |
| `@SpringBootTest` | Интеграционный тест с полным контекстом |
| `@WebMvcTest` | Тестовый срез для MVC |
| `@DataJpaTest` | Тестовый срез для JPA |

Подробнее об аннотациях `Spring` — в [Spring Framework](spring-framework-interview.md).

---

## Q31. Как использовать `Spring Boot` как приложение командной строки?

```text
Java 21, Spring Boot 3.5. Команда java -jar batch.jar --days=7 input.csv
передаёт один целочисленный параметр days и один путь. Есть Spring-бин
CsvProcessor с синхронным process(int days, Path input), который закрывает
открытые им файлы. Другие ресурсы и пулы принадлежат контексту.
При его закрытии они завершаются. В приложении есть Servlet-зависимости.
Как передать параметры обработчику, запуститься без HTTP и завершить процесс?
```

Для разовой CLI-задачи Boot вызывает runner после обновления контекста. `ApplicationRunner` получает `ApplicationArguments` с разобранными опциями и позиционными аргументами. `CommandLineRunner` получает исходный массив строк.

```java
@SpringBootApplication
public class BatchApp {

    @Bean
    ApplicationRunner importCsv(CsvProcessor processor) {
        return args -> {
            List<String> days = args.getOptionValues("days");
            List<String> paths = args.getNonOptionArgs();
            if (days == null || days.size() != 1 || paths.size() != 1) {
                throw new IllegalArgumentException("Expected --days=N input.csv");
            }
            processor.process(Integer.parseInt(days.get(0)),
                Path.of(paths.get(0)));
        };
    }

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(BatchApp.class);
        app.setWebApplicationType(WebApplicationType.NONE);
        try (ConfigurableApplicationContext context = app.run(args)) {
            // При успешном возврате из run задача уже завершилась.
        }
    }
}
```

С командой из условия вызов будет `processor.process(7, Path.of("input.csv"))`. После завершения синхронной работы `app.run(args)` возвращает контекст, а `try` закрывает его и освобождает управляемые ресурсы. Без оставшихся non-daemon потоков JVM завершится штатно. Для собственного кода выхода можно вызвать `SpringApplication.exit(context)` для успешного запуска со своим `ExitCodeGenerator`, закрыть контекст и передать полученный код в `System.exit(code)`. [Runners и выход](https://docs.spring.io/spring-boot/3.5/reference/features/spring-application.html#features.spring-application.application-exit).

То же значение веб-режима можно задать свойством `spring.main.web-application-type=none`. Оно управляет типом контекста. Пул, созданный вне контекста, нужно завершать явно.

## Q32. Как настроить логирование?

```text
Spring Boot 3.5 со штатным стартером логирования и Actuator.
Нужно оставить общий уровень INFO, включить DEBUG для com.example,
сохранить логи в logs/app.log и предусмотреть возможность временно
изменить уровень одного логгера без перезапуска приложения.
```

`Spring Boot` из коробки настраивает `Logback` как реализацию через SLF4J, поэтому в простых случаях достаточно задать уровни и формат прямо в `application.yml` — отдельный `logback.xml` не нужен:

```yaml
logging:
  level:
    root: INFO
    com.example: DEBUG
    org.springframework.web: WARN
    org.hibernate.SQL: DEBUG
  file:
    name: logs/app.log
  pattern:
    console: "%d{ISO8601} [%thread] %-5level %logger{36} - %msg%n"
  logback:
    rollingpolicy:
      max-file-size: 100MB
      max-history: 30
```

**Замена на Log4j2:**
```groovy
implementation('org.springframework.boot:spring-boot-starter-web') {
    exclude group: 'org.springframework.boot', module: 'spring-boot-starter-logging'
}
implementation 'org.springframework.boot:spring-boot-starter-log4j2'
```

**Временное изменение уровня.** До первого запроса приложение уже создало логгер `com.example.orders`, например вызовом `LoggerFactory.getLogger("com.example.orders")`. У логгера нет собственного уровня, поэтому он наследует `DEBUG` от `com.example`. `loggers` экспонирован для чтения и записи только на защищённом management-маршруте. Переменные ниже заданы авторизованным оператором для одной HTTPS-сессии, а заголовок `X-CSRF-TOKEN` соответствует настройке этой сессии.

```bash
loggers_url="$MANAGEMENT_URL/actuator/loggers/com.example.orders"
curl -fsS -b "$SESSION_COOKIES" "$loggers_url"
curl -fsS -b "$SESSION_COOKIES" -X POST "$loggers_url" \
  -H "X-CSRF-TOKEN: $CSRF_TOKEN" -H 'Content-Type: application/json' \
  -d '{"configuredLevel":"TRACE"}'
curl -fsS -b "$SESSION_COOKIES" "$loggers_url"
curl -fsS -b "$SESSION_COOKIES" -X POST "$loggers_url" \
  -H "X-CSRF-TOKEN: $CSRF_TOKEN" -H 'Content-Type: application/json' \
  -d '{}'
curl -fsS -b "$SESSION_COOKIES" "$loggers_url"
```

Поле `effectiveLevel` последовательно покажет `DEBUG`, `TRACE` и снова `DEBUG`. Пустой объект очищает уровень логгера, после чего снова срабатывает наследование. [Loggers API](https://docs.spring.io/spring-boot/3.5/api/rest/actuator/loggers.html) · [Actuator и CSRF](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.security.csrf).

В `Kubernetes` — логи в stdout, сбор через `DaemonSet` (`Fluentd`, `Filebeat`). Подробнее — в [Логирование](../../logging/logging-interview.md).

## Q33. Как мигрировать с `Spring` на `Spring Boot`?

Миграция возможна именно потому, что `Spring Boot` не меняет ядро `Spring` — суть в том, чтобы заменить ручную конфигурацию на автоконфигурацию и стартеры, а не переписывать бизнес-логику. Пошаговый план:

1. **BOM/Parent** — подключить `spring-boot-dependencies` или `spring-boot-starter-parent`
2. **Зависимости** — заменить ручные зависимости на `spring-boot-starter-*`
3. **Конфигурация.** Вынести значения настроек в `application.yml`. Существующие определения бинов и маршрутизацию оставить в Java-конфигурации или подключить XML через `@ImportResource`. После запуска заменить подходящие части автоконфигурацией по одной, проверяя поведение.
4. **Главный класс** — создать `@SpringBootApplication` с `SpringApplication.run()`
5. **Встроенный сервер** — убрать зависимость от внешнего сервера, использовать embedded `Tomcat`
6. **Тесты** — мигрировать на `@SpringBootTest`
7. **Конфликты** — отключить лишнюю автоконфигурацию через `exclude`

Миграция по модулям; тесты и регрессии на каждом шаге. Типичные проблемы: конфликты версий библиотек, дублирование конфигурации бинов (авто + ручная).

## Q34. (!) Что такое `GraalVM Native Image` в `Spring Boot`?

GraalVM Native Image компилирует приложение в нативный исполняемый файл для целевой платформы. Он не требует отдельной JVM для запуска. Возможные преимущества — быстрый старт и меньшее потребление памяти. Эффект проверяют на своём приложении, включая время до готовности, RSS и пропускную способность после старта.

```bash
# При подключённом GraalVM Native Build Tools и настроенном toolchain
./gradlew nativeCompile
```

Spring AOT анализирует конфигурацию и подготавливает код, ресурсы и hints. Полученные артефакты можно использовать на JVM. При сборке Native Image они также служат входом для GraalVM, который отдельно создаёт бинарник.

Нативная сборка требует времени и ограничивает динамическое использование классов согласно модели закрытого мира. Рефлексия, ресурсы, сериализация и прокси могут требовать reachability metadata. [GraalVM Native Images в Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/packaging/native-image/introducing-graalvm-native-images.html).

## Q35. (!) Жизненный цикл `Spring Boot` приложения

```text
Spring Boot 3.5. Servlet-приложение с встроенным Tomcat.
ApplicationRunner выполняет инициализацию в течение 30 секунд.
Группа readiness Actuator экспонирована на основном HTTP-порту,
запрос kubelet разрешён, маппинг статусов штатный. Других задержек,
проверок в группе и ошибок нет.
Во время работы runner проверьте, слушает ли сервер порт, опубликовано ли
ApplicationReadyEvent и какое состояние readiness видит проверка.
```

Понимание жизненного цикла нужно, чтобы знать, в какой момент срабатывают ваши хуки: где читать конфигурацию, когда контекст уже готов, а когда приложение начинает принимать трафик. Этапы запуска и остановки важны для выбора подходящего хука.

`SpringApplication.run()` подготавливает `Environment`, создаёт контекст и загружает определения бинов. При обновлении контекста создаются необходимые бины и запускается встроенный сервер. Затем Boot публикует `ApplicationStartedEvent` и вызывает `ApplicationRunner` и `CommandLineRunner`. После них следует `ApplicationReadyEvent`, а за ним состояние readiness меняется на `ACCEPTING_TRAFFIC`.

В заданном сценарии сервер уже слушает порт, пока runner выполняется. Событие `ApplicationReadyEvent` ещё не опубликовано, а readiness остаётся в состоянии `REFUSING_TRAFFIC`. Группа `readiness` возвращает `OUT_OF_SERVICE` с HTTP 503. Если `startupProbe` проверяет liveness на этом же порту, она уже может пройти, пока readiness удерживает трафик (Q24). [Группы Actuator и жизненный цикл](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.kubernetes-probes). При `SIGTERM` срабатывает штатное закрытие контекста с остановкой его lifecycle-компонентов.

**Ключевые события (listeners):**

| Событие | Когда |
|---------|-------|
| `ApplicationStartingEvent` | До всего, сразу после `run()` |
| `ApplicationEnvironmentPreparedEvent` | Environment готов, контекст не создан |
| `ApplicationContextInitializedEvent` | Контекст создан, бины не загружены |
| `ApplicationPreparedEvent` | Бины загружены, контекст не обновлён |
| `ApplicationStartedEvent` | Контекст обновлён, runners не вызваны |
| `ApplicationReadyEvent` | После завершения runners. Встроенный сервер запускается раньше |
| `ApplicationFailedEvent` | Ошибка при запуске |

**Graceful Shutdown** (Spring Boot 2.3+):

```yaml
server:
  shutdown: graceful
spring:
  lifecycle:
    timeout-per-shutdown-phase: 30s
```

При штатном закрытии контекста graceful shutdown выполняется в ходе остановки его lifecycle-компонентов. Сервер отводит существующим запросам время на завершение. Реакция на новые запросы зависит от сервера. Например, Tomcat прекращает принимать новые запросы на сетевом уровне, а Undertow может отвечать 503. [Graceful Shutdown](https://docs.spring.io/spring-boot/3.5/reference/web/graceful-shutdown.html) · [SpringApplication](https://docs.spring.io/spring-boot/3.5/reference/features/spring-application.html).

## Q36. (!) Что такое тестовые срезы (`@WebMvcTest`, `@DataJpaTest`)?

```text
Нужно проверить GET /users/1 на уровне MVC, подставив ответ
UserService. Отдельно нужно проверить метод репозитория findByEmail
с сохранённой записью. Полный контекст приложения для этих тестов не требуется.
```

Тестовые срезы — специализированные аннотации Spring Boot Test, которые загружают **только часть** контекста приложения, необходимую для тестирования конкретного слоя. Это ускоряет тесты и снижает связанность.

| Аннотация | Что загружает | Что можно подменить |
|-----------|---------------|----------------|
| `@WebMvcTest` | MVC-слой: контроллеры, фильтры, `DispatcherServlet` | Сервисы (`@MockitoBean`) |
| `@DataJpaTest` | JPA: сущности, репозитории, `EntityManager`, тестовая настройка DataSource | Сервисный слой обычно вне среза |
| `@DataMongoTest` | MongoDB репозитории | — |
| `@WebFluxTest` | WebFlux: контроллеры на реактивном стеке | Сервисы |
| `@JsonTest` | JSON-сериализация (`@JsonComponent`, Jackson) | — |
| `@RestClientTest` | `RestTemplate` / `RestClient` + mock server | — |

**Пример `@WebMvcTest`.** Предполагается, что запрос `GET /users/1` разрешён действующими фильтрами. Зависимость контроллера можно подменить через `@MockitoBean` или добавить нужную конфигурацию через `@Import`. [Тестирование Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html).

```java
@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;          // мокируем зависимость

    @Test
    void getUser_returnsOk() throws Exception {
        given(userService.findById(1L))
            .willReturn(new UserDto(1L, "Alice"));

        mockMvc.perform(get("/users/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Alice"));
    }
}
```

**Пример `@DataJpaTest`:**

```java
@DataJpaTest
// В Boot 3.5 замена DataSource зависит от политики и наличия встроенной БД
// и применяет @Transactional — каждый тест откатывается
class UserRepositoryTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByEmail_returnsUser() {
        User user = em.persistFlushFind(new User("alice@example.com", "Alice"));

        Optional<User> found = userRepository.findByEmail("alice@example.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Alice");
    }
}
```

Для тестирования с реальной БД используется `@AutoConfigureTestDatabase(replace = NONE)` в сочетании с `Testcontainers`.

В Boot 3.5 политика `NON_TEST` сохраняет распознанные автоконфигурированные тестовые подключения. Для явного запрета замены используйте `@AutoConfigureTestDatabase(replace = NONE)`. Если выбирается встроенная БД, движок зависит от classpath. [AutoConfigureTestDatabase](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/autoconfigure/jdbc/AutoConfigureTestDatabase.html).

## Q37. (!) Как работает `@SpringBootTest` и какие режимы запуска контекста существуют?

```text
Spring Boot 3.5, тестируется обычное Servlet-приложение со встроенным
сервером. Нужны четыре теста: MVC без сетевого сервера, настоящий
HTTP на порту от ОС, настоящий HTTP на заданном server.port=9191
и контекст без веб-окружения. Пользовательских customizer порта
и конфликтующих настроек нет. Какие режимы SpringBootTest подходят?
```

`@SpringBootTest` загружает контекст выбранной конфигурации с учётом профилей, условий и тестовых подмен. Параметр `webEnvironment` определяет веб-окружение:

| Режим | Описание |
|-------|----------|
| `MOCK` (по умолчанию) | Без запуска сервера. В зависимости от classpath загружает MVC, реактивный или обычный невеб-контекст |
| `RANDOM_PORT` | Запускает реальный встроенный сервер. Режим задаёт `server.port=0`, чтобы порт выделила ОС |
| `DEFINED_PORT` | Запускает сервер. Сам режим не задаёт `server.port`, поэтому порт берётся из конфигурации или значения по умолчанию |
| `NONE` | Загружает `ApplicationContext` без веб-окружения |

С `DEFINED_PORT` и `server.port=0` порт тоже выделит ОС. Разница в том, кто задаёт `server.port=0`. В настоящем HTTP-тесте клиент и сервер работают в разных потоках. Транзакция тестового метода не откатывает изменения из отдельной транзакции серверного запроса. [WebEnvironment 3.5.16](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/context/SpringBootTest.WebEnvironment.html) · [Spring Boot Testing](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html).

**Пример интеграционного теста с реальным портом:**

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderApiIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void createOrder_returns201() {
        var response = restTemplate.postForEntity(
            "http://localhost:" + port + "/orders",
            new CreateOrderRequest("ITEM-1", 2),
            OrderDto.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    }
}
```

Spring TestContext переиспользует живой контекст с тем же ключом в одном JVM-процессе. Набор подмен бинов входит в ключ. Отличающиеся overrides могут привести к созданию отдельного контекста. [Context Caching](https://docs.spring.io/spring-framework/reference/testing/testcontext-framework/ctx-management/caching.html).

```java
// Базовый класс для переиспользования контекста
@SpringBootTest(webEnvironment = RANDOM_PORT)
@ActiveProfiles("test")
abstract class BaseIntegrationTest {
    // общие @MockitoBean здесь
}
```

## Q38. (!) Как устроены `@ConditionalOnProperty`, `@ConditionalOnMissingBean` и другие условные аннотации?

```text
Spring Boot 3.5. RedisConnectionFactory и RedisCacheManager есть в classpath,
app.cache.enabled=true. Штатная RedisAutoConfiguration уже объявила
единственного кандидата RedisConnectionFactory. Сравните два запуска:
пользовательского CacheManager нет, либо приложение до автоимпорта
объявило @Bean с возвращаемым типом CacheManager, autowireCandidate=true
и defaultCandidate=true. Других поставщиков CacheManager, включая
штатную CacheAutoConfiguration, в этой конфигурации нет.
Как выразить условия регистрации менеджера библиотеки?
```

Условные аннотации — механизм тонкой настройки автоконфигурации. Каждая реализует `Condition` и вычисляется во время загрузки контекста.

| Аннотация | Условие регистрации бина |
|-----------|------------------------|
| `@ConditionalOnProperty` | Свойство задано и/или имеет нужное значение |
| `@ConditionalOnMissingBean` | Среди уже обработанных определений нет подходящего кандидата |
| `@ConditionalOnBean` | Бин данного типа уже зарегистрирован |
| `@ConditionalOnClass` | Класс присутствует в classpath |
| `@ConditionalOnMissingClass` | Класс отсутствует в classpath |
| `@ConditionalOnWebApplication` | Контекст является веб-приложением |
| `@ConditionalOnExpression` | SpEL-выражение возвращает `true` |
| `@ConditionalOnResource` | Ресурс (файл) присутствует |
| `@ConditionalOnJava` | Версия JVM соответствует условию |

**Пример кастомной автоконфигурации:**

```java
@AutoConfiguration
@AutoConfigureAfter(org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration.class)
@ConditionalOnClass({RedisConnectionFactory.class, RedisCacheManager.class})
@ConditionalOnProperty(
    prefix = "app.cache",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = false                        // по умолчанию НЕ активен
)
public class RedisCacheAutoConfiguration {

    @Bean
    @ConditionalOnSingleCandidate(RedisConnectionFactory.class)
    @ConditionalOnMissingBean(CacheManager.class)
    public CacheManager cacheManager(RedisConnectionFactory factory) {
        return RedisCacheManager.builder(factory).build();
    }
}
```

Условия применяются в разных точках обработки конфигурации. `@ConditionalOnMissingBean` проверяет определения, обработанные к этому моменту. Если конфигурация зависит от бина другой автоконфигурации, задайте порядок через `@AutoConfigureAfter` и проверьте наличие подходящего кандидата. В Boot 3.5 при проверке по типу определения с `autowireCandidate=false` или `defaultCandidate=false` пропускаются (Q8). При `@EnableCaching` штатная `CacheAutoConfiguration` тоже может поставить менеджер, если выполнены её условия. Если библиотечный Redis-менеджер должен иметь приоритет над этим дефолтом, поместите свою конфигурацию после `RedisAutoConfiguration` и перед `CacheAutoConfiguration`. [CacheAutoConfiguration 3.5.16](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/autoconfigure/cache/CacheAutoConfiguration.html). [Creating Your Own Auto-configuration](https://docs.spring.io/spring-boot/3.5/reference/features/developing-auto-configuration.html).

## Q39. (!) Что такое AOT-обработка в Spring Boot 3.x?

```text
Собирается приложение Spring Boot 3.5 для двух вариантов запуска:
на JVM и как нативный бинарник. Библиотека использует рефлексию,
а профили влияют на набор бинов. Что Spring может подготовить
заранее и что дополнительно требуется для нативного бинарника?
```

Spring AOT анализирует определения бинов при сборке и генерирует код регистрации и создания бинов, ресурсы и runtime hints. Это сокращает часть работы при запуске. Сгенерированные артефакты можно использовать на JVM, а при нативной сборке их использует GraalVM Native Image (Q34).

**Запуск на JVM с AOT.** В существующем Gradle-проекте с Boot 3.5.16 и плагином `java` примените `org.springframework.boot.aot`. Настройте имя архива, чтобы команда запуска соответствовала результату сборки.

```groovy
apply plugin: 'org.springframework.boot.aot'

tasks.named('bootJar') {
    archiveFileName = 'app.jar'
}
```

```bash
./gradlew bootJar
java -Dspring.aot.enabled=true -jar build/libs/app.jar
```

В этой конфигурации `bootJar` включает результат `processAot`. При обычном запуске без флага JVM приложение по умолчанию не использует сгенерированный инициализатор. [AOT на JVM](https://docs.spring.io/spring-boot/3.5/reference/packaging/aot.html).

**Нативный бинарник.** Подключите `org.graalvm.buildtools.native` версии `0.10.6` и настройте GraalVM с `native-image`. В этой ветке Gradle-плагин Boot применяет AOT автоматически. `./gradlew nativeCompile` собирает нативный бинарник. [Gradle AOT](https://docs.spring.io/spring-boot/3.5/gradle-plugin/aot.html).

Смысл сгенерированного instance supplier виден на упрощённом фрагменте. Для фабричного метода или конструктора с параметрами Spring генерирует дополнительный код.

```java
RootBeanDefinition definition = new RootBeanDefinition(ReportService.class);
definition.setInstanceSupplier(ReportService::new);
beanFactory.registerBeanDefinition("reportService", definition);
```

Если код вызывает геттеры `ReportRow` через рефлексию и Spring не может вывести это требование, добавьте подсказку. `ReportRow` здесь уже объявленный прикладной тип. Класс регистратора подключите аннотацией `@ImportRuntimeHints(ReportHints.class)` на конфигурации.

```java
public final class ReportHints implements RuntimeHintsRegistrar {
    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        hints.reflection().registerType(
            ReportRow.class, MemberCategory.INVOKE_PUBLIC_METHODS);
    }
}
```

На JVM такой динамический вызов работает и без подсказки. В Native Image при отсутствии нужных метаданных операция может завершиться ошибкой, даже если код AOT-инициализации бинов собрался. [Spring Framework Runtime Hints](https://docs.spring.io/spring-framework/reference/core/aot.html).

Условия и профили, влияющие на состав бинов, учитываются во время AOT-анализа. Обычные настройки значения свойств могут оставаться внешними, если они не меняют подготовленный состав бинов. Hints описывают динамические операции, например рефлексию и загрузку ресурсов в Native Image. Они не позволяют произвольно менять набор бинов на запуске. [Spring AOT](https://docs.spring.io/spring-framework/reference/core/aot.html).

## Q40. (!) Как настроить кастомный `HealthIndicator` для Actuator?

```java
interface ExternalApiClient {
    // true: API откликнулся, false: не откликнулся.
    // При сбое запроса возможен RuntimeException.
    boolean ping();
}

// Boot 3.5. Группа health экспонирована и разрешено видеть компоненты.
// В /actuator/health нужен компонент externalApi,
// отражающий доступность API по результату ping().
```

Интерфейс `HealthIndicator` позволяет добавить собственную проверку в `/actuator/health`. Spring Boot включает бины этого типа в реестр проверок. В примере успешный `ping()` означает `UP`, а `false` или исключение означают `DOWN`. Имя бина `externalApiHealthIndicator` даёт идентификатор `externalApi`. [Пользовательские HealthIndicator](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.health.writing-custom-health-indicators).

**Простой HealthIndicator:**

```java
@Component
public class ExternalApiHealthIndicator implements HealthIndicator {

    private final ExternalApiClient client;

    public ExternalApiHealthIndicator(ExternalApiClient client) {
        this.client = client;
    }

    @Override
    public Health health() {
        try {
            return client.ping() ? Health.up().build() : Health.down().build();
        } catch (RuntimeException ex) {
            return Health.down().build();
        }
    }
}
```

В `ExternalApiClient` задайте таймаут запроса. Пример ответа `/actuator/health` при успешном `ping()`, если остальные компоненты в состоянии `UP` и политика разрешает показывать компоненты.

```json
{
  "status": "UP",
  "components": {
    "externalApi": {
      "status": "UP"
    }
  }
}
```

Подробности вроде внутреннего URL и текста исключения включайте только после проверки политики доступа к диагностике.

**Асинхронный / реактивный вариант (WebFlux):**

```java
@Component
public class ReactiveDbHealthIndicator implements ReactiveHealthIndicator {

    private final ConnectionFactory factory;

    public ReactiveDbHealthIndicator(ConnectionFactory factory) {
        this.factory = factory;
    }

    @Override
    public Mono<Health> health() {
        return Mono.usingWhen(
                Mono.defer(() -> Mono.from(factory.create()))
                    .switchIfEmpty(Mono.error(new IllegalStateException("No connection"))),
                connection -> Mono.from(connection.validate(ValidationDepth.REMOTE))
                    .map(valid -> valid ? Health.up().build() : Health.down().build())
                    .defaultIfEmpty(Health.down().build()),
                connection -> Mono.from(connection.close()))
            .timeout(Duration.ofSeconds(2))
            .onErrorReturn(Health.down().withDetail("r2dbc", "unavailable").build());
    }
}
```

`ConnectionFactory.create()` возвращает Publisher. `Mono.usingWhen` подписывается на него и закрывает полученное соединение при завершении, ошибке или отмене. Группировка проверок настраивается через `management.endpoint.health.group.*`. [R2DBC ConnectionFactory](https://r2dbc.io/spec/1.0.0.RELEASE/api/io/r2dbc/spi/ConnectionFactory.html).

## Q41. (!) Как работает Spring Boot с несколькими профилями одновременно?

```text
Обычный запуск Boot 3.5. В одной локации находятся application.yml,
application-dev.yml и application-metrics.yml. Во всех трёх файлах
задано app.sample-rate: 10, 20 и 30 соответственно.
Оба профиля должны быть активны в порядке dev, metrics.
Как активировать этот набор и какое значение будет действовать?
```

Spring Boot поддерживает **активацию нескольких профилей** одновременно. Каждый профиль добавляет/переопределяет конфигурацию поверх базовой.

**Активация нескольких профилей:**

```yaml
# application.yml (базовая конфигурация)
spring:
  profiles:
    active: dev,metrics   # несколько через запятую
```

```bash
# Через системное свойство
java -Dspring.profiles.active=prod,metrics -jar app.jar

# Через переменную окружения
SPRING_PROFILES_ACTIVE=prod,metrics java -jar app.jar
```

**Profile Groups (Spring Boot 2.4+):**

```yaml
# application.yml
spring:
  profiles:
    group:
      production:          # псевдоним для набора профилей
        - prod-db
        - prod-metrics
        - prod-security
      development:
        - dev-db
        - dev-logging
```

При активации `production` автоматически включаются `prod-db`, `prod-metrics`, `prod-security`.

**Порядок применения конфигурации.** В пределах одной группы локаций для конфликтующих профильных файлов действует правило последнего профиля. Между группами учитывается их порядок, поэтому один список активных профилей не определяет полный приоритет всех файлов. [Externalized Configuration](https://docs.spring.io/spring-boot/3.5/reference/features/external-config.html).

```
application.yml                      # базовая
application-{profile1}.yml           # первый профиль
application-{profile2}.yml           # второй (перекрывает первый)
```

**`@Profile` на бинах:**

```java
@Configuration
@Profile("!prod")          // активен на всех профилях, кроме prod
public class MockEmailConfig {
    @Bean
    public EmailService emailService() {
        return new MockEmailService();
    }
}

@Configuration
@Profile("prod & metrics") // AND-условие (Spring 5.1+)
public class ProdMetricsConfig { ... }
```

**`@ActiveProfiles` в тестах:**

```java
@SpringBootTest
@ActiveProfiles({"test", "h2"})
class ServiceTest { ... }
```

## Q42. Как ограничить экспозицию Actuator endpoints в production?

```text
Spring Boot 3.5, Spring Security и Prometheus registry подключены.
Публичный health check должен работать без учётных данных и показывать только статус.
Prometheus работает во внутренней сети и использует отдельную учётную запись.
Доступ к диагностике нужен только операторам. /actuator/env должен отсутствовать
в HTTP-экспозиции, в том числе внутри сети.
Какие настройки экспозиции, маршрутизации и авторизации выполнят эти требования?
```

В Spring Boot 3.5 по HTTP по умолчанию экспонируется только `health`. На доступ влияют наличие эндпоинта, список экспозиции и авторизация. `/env` чувствителен даже при маскировании значений по умолчанию. В этом сценарии `env` исключён из HTTP-экспозиции, поэтому и во внутренней сети для него нет Actuator-маршрута. [Actuator Endpoints](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html).

**Конфигурация экспозиции:**

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,prometheus,metrics,threaddump
  endpoint:
    health:
      show-details: never
      show-components: never
    shutdown:
      access: none
  server:
    port: 9090
```

**Защита через Spring Security:**

```java
@Configuration
@EnableWebSecurity
public class ActuatorSecurityConfig {

    @Bean
    @Order(1)
    public SecurityFilterChain actuatorSecurity(HttpSecurity http) throws Exception {
        return http
            .securityMatcher(EndpointRequest.toAnyEndpoint())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(EndpointRequest.to(HealthEndpoint.class))
                    .permitAll()
                .requestMatchers(EndpointRequest.to("prometheus"))
                    .hasRole("METRICS_SCRAPER")
                .anyRequest().hasRole("ACTUATOR_ADMIN")
            )
            .httpBasic(Customizer.withDefaults())
            .build();
    }
}
```

**Маршрутизация.** На внешнем прокси направьте только `/actuator/health` на management-порт. Prometheus и операторы обращаются к нему по внутренней сети с назначенными им ролями. Сам по себе отдельный порт не ограничивает сетевой доступ. Если объявлена своя цепочка только для Actuator, настройте отдельную цепочку для остальных URL приложения с более низким приоритетом, например `@Order(2)`.

---

## Q43. (!) Что такое SSL Bundles в Spring Boot и зачем они нужны?

```text
Spring Boot 3.5, встроенный Tomcat. Есть согласованная пара
PEM-сертификата и закрытого ключа во внешних файлах.
Нужно применить именованный набор к серверу и обновлять пару
без перезапуска. Как настроить это и на каком соединении
проверить, что сервер применил новый сертификат?
```

SSL Bundles (`Spring Boot 3.1+`) — способ сгруппировать связанные TLS-материалы (keystore, truststore, сертификат, ключ) в именованный «бандл» и переиспользовать его и на сервере, и в клиентах, не дублируя конфигурацию.

```yaml
spring:
  ssl:
    bundle:
      pem:
        myservice:
          keystore:
            certificate: "classpath:cert.pem"
            private-key: "classpath:key.pem"
```

Бандл применяется по имени:

- встроенный сервер — `server.ssl.bundle=myservice`;
- Для `RestClient` примените `restClientSsl.fromBundle("myservice")` через Boot `RestClientSsl`. У других потребителей свой способ настройки: единого свойства `*.ssl.bundle` для всех клиентов нет. [Spring Boot REST Clients](https://docs.spring.io/spring-boot/3.5/reference/io/rest-client.html).

За бандлом стоит абстракция `SslBundle`, которая сама строит `KeyStore`/`KeyManager`/`SSLContext` — руками их создавать не нужно.

В Boot 3.5 ротация требует `reload-on-update: true`, отслеживаемых файлов сертификата и ключа и поддержки обновления со стороны потребителя. Например, документация описывает поддержку для Tomcat и Netty. Ресурсы, упакованные в JAR, не подходят для обновления через замену файлов. [Spring Boot SSL Bundles](https://docs.spring.io/spring-boot/3.5/reference/features/ssl.html).

**Ротация на встроенном Tomcat.** Для того же имени бандла используйте внешние файлы и включите `spring.ssl.bundle.pem.myservice.reload-on-update`:

```properties
spring.ssl.bundle.pem.myservice.reload-on-update=true
spring.ssl.bundle.pem.myservice.keystore.certificate=file:/etc/orders/tls/cert.pem
spring.ssl.bundle.pem.myservice.keystore.private-key=file:/etc/orders/tls/key.pem
server.ssl.bundle=myservice
```

Обновите согласованную пару файлов и дождитесь её применения сервером. Проверьте сертификат при новом полном TLS-рукопожатии без возобновления сессии. Уже открытое соединение новый handshake не выполняет. Клиентский SSL-контекст и доверенные сертификаты на стороне клиента обновляются по правилам самого клиента.

Для JKS и PKCS12 используется `spring.ssl.bundle.jks.*`, для PEM — `spring.ssl.bundle.pem.*`. Проверяйте возможности выбранного потребителя при подключении и ротации.

---

## See also

- [Spring Framework](spring-framework-interview.md) — IoC-контейнер и DI, лежащие в основе Boot
- [Spring MVC](spring-mvc-interview.md) — веб-слой, автоконфигурируемый Boot-ом
- [Spring WebFlux](spring-webflux-interview.md) — реактивный стек, поддерживаемый Boot-ом
- [Spring Security](spring-security-interview.md) — автоконфигурация Security в Spring Boot
- [Spring Data JPA](spring-data-jpa-interview.md) — автоконфигурация datasource и репозиториев
- [Spring Cloud](spring-cloud-interview.md) — экосистема микросервисов поверх Spring Boot
- [Spring Boot Actuator](spring-boot-actuator-interview.md) — production-ready мониторинг и management
- [Spring Batch](spring-batch-interview.md) — пакетная обработка, интегрированная в Boot
- [Микросервисы](../../architecture/microservices-interview.md) — Spring Boot как основа для микросервисов
- [Docker](../../devops/docker-interview.md) — контейнеризация Spring Boot приложений

- [Spring AOP](spring-aop-interview.md)
- [Spring Batch](spring-batch-interview.md)
- [Spring Boot Actuator](spring-boot-actuator-interview.md)
- [Spring Cloud](spring-cloud-interview.md)
- [Spring Data JPA](spring-data-jpa-interview.md)
- [Spring Framework](spring-framework-interview.md)
- [Шпаргалка: Spring Boot — Полное руководство](../../../frameworks/spring/spring-boot.md) — теория
- [Spring Boot 3 Migration](spring-boot-3-migration-interview.md) — Java 17 baseline, javax→jakarta, GraalVM Native, AOT, HTTP Interface Clients,…
- [Spring for GraphQL](spring-graphql-interview.md) — @QueryMapping, @MutationMapping, @SchemaMapping, DataLoader для N+1,…
- [Spring Session](spring-session-interview.md) — Redis/JDBC/MongoDB store, sticky sessions, кластеризация, интеграция со…
- [Spring Validation](spring-validation-interview.md) — Bean Validation (JSR 380), @Valid vs @Validated, кастомные…
