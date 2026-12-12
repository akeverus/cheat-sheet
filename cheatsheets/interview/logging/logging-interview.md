---
title: "Вопросы на собеседовании: Логирование"
description: "Подробные ответы по логированию: SLF4J, Logback, MDC, структурированные логи, ELK, трассировка, безопасность."
tags:
  - interview
  - logging
  - logging-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Logging"
  - "Logging interview"
  - "Логирование собеседование"
prerequisites:
  - "[[logging-basics]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Логирование

Подробные ответы по логированию: `SLF4J`, `Logback`, `MDC`, структурированные логи, `ELK`, трассировка, безопасность.

## Полезные ссылки

### Официальная документация

- [Java Logging (java.util.logging)](https://docs.oracle.com/en/java/javase/17/docs/api/java.logging/java/util/logging/package-summary.html)
- [SLF4J Manual](https://www.slf4j.org/manual.html)
- [Logback Documentation](https://logback.qos.ch/manual/)
- [Log4j2 Documentation](https://logging.apache.org/log4j/2.x/)
- [Logstash Logback Encoder](https://github.com/logfellow/logstash-logback-encoder)
- [Spring Boot Logging](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.logging)
- [A Guide To Logback](https://www.baeldung.com/logback) — полное руководство по Logback
- [Introduction to SLF4J](https://www.baeldung.com/slf4j-with-log4j2-logback) — SLF4J с Log4j2 и Logback
- [Java Logging with Mapped Diagnostic Context (MDC)](https://www.baeldung.com/mdc-in-log4j-2-logback) — MDC для обогащения логов
- [Structured Logging in Spring Boot](https://www.baeldung.com/spring-boot-structured-logging) — структурированные логи в Spring Boot

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и типы логов**
- [Q1. (!) Какие существуют фреймворки логирования в `Java`?](#q1--какие-существуют-фреймворки-логирования-в-java)
- [Q2. Из каких частей состоит система журналирования `Log4j`?](#q2-из-каких-частей-состоит-система-журналирования-log4j)
- [Q3. Что такое `Logger` и как его создать?](#q3-что-такое-logger-и-как-его-создать)
- [Q4. Что такое `Appender` и какие типы существуют?](#q4-что-такое-appender-и-какие-типы-существуют)
- [Q5. Что такое `Layout` / `Encoder` и как настроить формат?](#q5-что-такое-layout--encoder-и-как-настроить-формат)
- [Q6. (!) Перечислите уровни журналирования и когда какой использовать?](#q6--перечислите-уровни-журналирования-и-когда-какой-использовать)
- [Q7. Какие существуют способы конфигурирования логирования?](#q7-какие-существуют-способы-конфигурирования-логирования)

**SLF4J, MDC, структурирование**
- [Q8. (!) Зачем использовать `SLF4J` вместо прямого вызова `Log4j` или `Logback`?](#q8--зачем-использовать-slf4j-вместо-прямого-вызова-log4j-или-logback)
- [Q9. (!) Что такое `MDC` и как его использовать?](#q9--что-такое-mdc-и-как-его-использовать)
- [Q10. (!) Что такое структурированное логирование (`JSON`)?](#q10--что-такое-структурированное-логирование-json)
- [Q11. Как настроить ротацию лог-файлов (`RollingFileAppender`)?](#q11-как-настроить-ротацию-лог-файлов-rollingfileappender)
- [Q12. (!) Почему параметризованные вызовы логгера предпочтительнее конкатенации?](#q12--почему-параметризованные-вызовы-логгера-предпочтительнее-конкатенации)
- [Q13. Что такое асинхронный аппендер и когда его использовать?](#q13-что-такое-асинхронный-аппендер-и-когда-его-использовать)

**Трассировка, безопасность, интеграция**
- [Q14. (!) Как связать логи с распределённой трассировкой?](#q14--как-связать-логи-с-распределённой-трассировкой)
- [Q15. Как не логировать чувствительные данные?](#q15-как-не-логировать-чувствительные-данные)
- [Q16. Чем `Logback` отличается от `Log4j2`?](#q16-чем-logback-отличается-от-log4j2)
- [Q17. Как уменьшить объём логов от сторонних библиотек?](#q17-как-уменьшить-объём-логов-от-сторонних-библиотек)
- [Q18. (!) Что такое `correlation id` и как его использовать в микросервисах?](#q18--что-такое-correlation-id-и-как-его-использовать-в-микросервисах)
- [Q19. Как логировать исключения правильно?](#q19-как-логировать-исключения-правильно)
- [Q20. (!) Как интегрировать логи с `ELK`?](#q20--как-интегрировать-логи-с-elk)
- [Q21. Что такое `Markers` в `SLF4J`/`Logback` и когда их использовать?](#q21-что-такое-markers-в-slf4jlogback-и-когда-их-использовать)
- [Q22. Как настроить уровни логирования по окружению (`dev`/`prod`)?](#q22-как-настроить-уровни-логирования-по-окружению-devprod)
- [Q23. Что такое `log sampling` и когда его применять?](#q23-что-такое-log-sampling-и-когда-его-применять)
- [Q24. Как логировать в многопоточном и асинхронном коде?](#q24-как-логировать-в-многопоточном-и-асинхронном-коде)
- [Q25. Что такое `Fluent API` в `Log4j2`?](#q25-что-такое-fluent-api-в-log4j2)
- [Q26. Как не раздувать логи при высокой нагрузке?](#q26-как-не-раздувать-логи-при-высокой-нагрузке)
- [Q27. Как интегрировать логи с метриками (`Micrometer`, `Prometheus`)?](#q27-как-интегрировать-логи-с-метриками-micrometer-prometheus)
- [Q28. Что такое `log aggregation` и зачем он нужен?](#q28-что-такое-log-aggregation-и-зачем-он-нужен)
- [Q29. Как обеспечить консистентность формата логов в микросервисах?](#q29-как-обеспечить-консистентность-формата-логов-в-микросервисах)
- [Q30. Как логировать в реактивных стеках (`WebFlux`, `Project Reactor`)?](#q30-как-логировать-в-реактивных-стеках-webflux-project-reactor)

**EFK, MDC в thread pools, уровни логирования**
- [Q31. (!) Как настроить EFK-стек (Elasticsearch, Fluent Bit, Kibana)?](#q31--как-настроить-efk-стек-elasticsearch-fluent-bit-kibana)
- [Q32. Как правильно использовать MDC в многопоточном коде с thread pools?](#q32-как-правильно-использовать-mdc-в-многопоточном-коде-с-thread-pools)
- [Q33. Какие best practices по уровням логирования в production?](#q33-какие-best-practices-по-уровням-логирования-в-production)

**Log4j2 async, Spring Boot auto-config, тестирование**
- [Q34. (!) Чем Log4j2 async loggers отличаются от Logback AsyncAppender?](#q34--чем-log4j2-async-loggers-отличаются-от-logback-asyncappender)
- [Q35. Как работает Spring Boot Logging Auto-configuration?](#q35-как-работает-spring-boot-logging-auto-configuration)
- [Q36. Что такое ECS Layout и зачем он нужен?](#q36-что-такое-ecs-layout-и-зачем-он-нужен)
- [Q37. Как тестировать логирование с MemoryAppender в unit-тестах?](#q37-как-тестировать-логирование-с-memoryappender-в-unit-тестах)
- [Q38. Как использовать StructuredArguments для обогащения JSON-логов?](#q38-как-использовать-structuredarguments-для-обогащения-json-логов)
- [Q39. Как работает Log4j2 garbage-free logging?](#q39-как-работает-log4j2-garbage-free-logging)
- [Q40. Как настроить Graylog / GELF для приёма логов из Java?](#q40-как-настроить-graylog--gelf-для-приёма-логов-из-java)
- [Q41. Что такое Log Appender для Kafka и когда его применять?](#q41-что-такое-log-appender-для-kafka-и-когда-его-применять)
- [Q42. (!) Что такое нативное структурированное логирование в Spring Boot 3.4 (`logging.structured.format`)?](#q42--что-такое-нативное-структурированное-логирование-в-spring-boot-34-loggingstructuredformat)

## Q1. (!) Какие существуют фреймворки логирования в `Java`?

В экосистеме `Java` логирование разделено на два слоя: **фасад** (API, к которому обращается ваш код) и **реализация** (бэкенд, который пишет логи). Это ключевая идея — код пишут против фасада, а реализацию подключают через classpath. Основные игроки:

| Фреймворк | Роль | Особенности |
|-----------|------|-------------|
| `java.util.logging` (JUL) | Стандартный в JDK | Базовый, без внешних зависимостей, слабая гибкость |
| `Log4j 1.x` | Историческая библиотека | Устарела, EOL с 2015 года |
| `Log4j2` | Современная замена `Log4j` | Async loggers, plugin-архитектура, поддержка `YAML`/`JSON` конфигов |
| `Logback` | Преемник `Log4j 1.x` | Нативная реализация `SLF4J`, дефолт в `Spring Boot` |
| `SLF4J` | Фасад (API) | Абстракция над реализациями, позволяет переключать бэкенд без смены кода |

```mermaid
graph TD
    APP["Код приложения"] --> SLF4J["SLF4J API"]
    SLF4J --> |slf4j-api| BIND{Binding}
    BIND --> |logback-classic| LB["Logback"]
    BIND --> |log4j-slf4j2-impl| L4J2["Log4j2"]
    BIND --> |slf4j-jdk14| JUL["java.util.logging"]
    
    style SLF4J fill:#4CAF50,color:#fff
    style APP fill:#2196F3,color:#fff
```

Пример подключения `SLF4J` + `Logback` в `Spring Boot` (зависимости уже включены в `spring-boot-starter`):

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderService {
    // Каноничный способ создания логгера
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    public void processOrder(Long orderId) {
        log.info("Processing order id={}", orderId);
    }
}
```

**Главный тезис для собеседования:** в коде всегда импортируем `SLF4J` API (`org.slf4j.Logger`) и никогда — классы конкретной реализации (`ch.qos.logback`, `org.apache.logging.log4j`). Тогда смена бэкенда сводится к замене зависимости, а код не меняется вообще.

## Q2. Из каких частей состоит система журналирования `Log4j`?

Любая система логирования (`Log4j`, `Log4j2`, `Logback`) построена из одних и тех же кирпичиков. Запись проходит конвейер: `Logger` создаёт событие → `Filter` решает, пропускать ли его → `Appender` доставляет в назначение → `Layout`/`Encoder` форматирует вывод. Три из них (`Logger`, `Appender`, `Layout`) обязательны, `Filter` опционален.

```mermaid
graph LR
    CODE["Код приложения"] --> LOGGER["Logger"]
    LOGGER --> FILTER["Filter"]
    FILTER --> APPENDER["Appender"]
    APPENDER --> LAYOUT["Layout / Encoder"]
    LAYOUT --> OUT1["Console"]
    LAYOUT --> OUT2["File"]
    LAYOUT --> OUT3["Network"]
    
    style LOGGER fill:#FF9800,color:#fff
    style APPENDER fill:#2196F3,color:#fff
    style LAYOUT fill:#4CAF50,color:#fff
```

1. **`Logger`** — создаёт лог-записи. Привязан к имени (обычно FQCN класса) и уровню. Образует иерархию: `com.example.service` наследует настройки от `com.example`, затем от `ROOT` — поэтому уровень можно задать для целого пакета сразу.

2. **`Appender`** — доставляет записи в назначение: консоль, файл, сеть, БД. К одному логгеру привязывают несколько аппендеров (например, и консоль, и файл одновременно).

3. **`Layout` / `Encoder`** — форматирует запись перед выводом: `PatternLayout` (текст), `JsonLayout`/`LogstashEncoder` (структурированный JSON).

4. **`Filter`** — отбраковывает записи по уровню, маркеру или содержимому ещё до записи. Опционален, но удобен для тонкой маршрутизации (например, аудит в отдельный файл — см. Q21).

## Q3. Что такое `Logger` и как его создать?

`Logger` — точка входа, через которую код создаёт лог-записи. Логгер именуют полным именем класса (передавая `MyClass.class` в фабрику) не случайно: имя задаёт позицию логгера в иерархии и позволяет управлять уровнем по пакетам через конфиг. Поле делают `static final` — один логгер на класс, без накладных расходов на создание.

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {
    // Вариант 1: явное указание класса (рекомендуется)
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    // Вариант 2: через Lombok
    // @Slf4j  -- генерирует поле log автоматически

    public User findById(Long id) {
        log.debug("Looking up user id={}", id);
        User user = repository.findById(id).orElse(null);
        if (user == null) {
            log.warn("User not found: id={}", id);
        }
        return user;
    }
}
```

**Иерархия логгеров.** `com.example.service.UserService` наследует уровень от `com.example.service`, затем от `com.example`, затем от `ROOT`. Логгер использует ближайший явно заданный уровень вверх по дереву. Практическая выгода: ставим `ROOT=INFO` для всего приложения, а отлаживаемому пакету точечно даём `DEBUG` — без правки кода, одной строкой в конфиге.

## Q4. Что такое `Appender` и какие типы существуют?

`Appender` отвечает за то, **куда** уходит лог-запись (консоль, файл, сокет), тогда как `Encoder` решает, **как** она выглядит. Один логгер может писать сразу в несколько аппендеров. Основные типы:

| Appender | Назначение | Когда использовать |
|----------|-----------|-------------------|
| `ConsoleAppender` | stdout/stderr | Dev, контейнеры (Docker) |
| `FileAppender` | Один файл | Простые приложения |
| `RollingFileAppender` | Файлы с ротацией | Prod (по размеру или дате) |
| `AsyncAppender` | Обёртка, пишет асинхронно | Высокая нагрузка |
| `SocketAppender` | TCP/UDP | Прямая отправка в `Logstash` |

Пример конфигурации нескольких аппендеров в `logback-spring.xml`:

```xml
<configuration>
    <!-- Console для dev -->
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>

    <!-- Файл с ротацией для prod -->
    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>logs/app.log</file>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <fileNamePattern>logs/app.%d{yyyy-MM-dd}.log</fileNamePattern>
            <maxHistory>30</maxHistory>
            <totalSizeCap>1GB</totalSizeCap>
        </rollingPolicy>
        <encoder>
            <pattern>%d{ISO8601} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>

    <root level="INFO">
        <appender-ref ref="CONSOLE"/>
        <appender-ref ref="FILE"/>
    </root>
</configuration>
```

## Q5. Что такое `Layout` / `Encoder` и как настроить формат?

Это компонент, задающий **формат** строки лога. Терминология зависит от фреймворка: в `Log4j`/`Log4j2` он называется `Layout`, в `Logback` — `Encoder` (он не только форматирует, но и превращает событие в байты, что эффективнее). Формат описывают шаблоном (pattern) из спецификаторов.

Основные спецификаторы `PatternLayout`:

| Спецификатор | Значение | Пример вывода |
|-------------|----------|---------------|
| `%d{ISO8601}` | Дата и время | `2026-04-11T14:30:00.123` |
| `%level` / `%-5level` | Уровень (с паддингом) | `INFO ` |
| `%thread` | Имя потока | `http-nio-8080-exec-1` |
| `%logger{36}` | Имя логгера (сокращённое) | `c.e.s.UserService` |
| `%msg` | Сообщение | `Processing order id=42` |
| `%X{traceId}` | Поле из MDC | `abc-123-def` |
| `%n` | Перенос строки | |
| `%ex` | Stack trace | |

```xml
<!-- Формат для dev: читаемый -->
<pattern>%d{HH:mm:ss.SSS} %highlight(%-5level) [%thread] %cyan(%logger{36}) - %msg%n</pattern>

<!-- Формат для prod: с MDC полями -->
<pattern>%d{ISO8601} %-5level [%thread] [traceId=%X{traceId}] %logger{36} - %msg%n</pattern>
```

## Q6. (!) Перечислите уровни журналирования и когда какой использовать?

Уровни задают **важность** записи и работают как порог: если у логгера выставлен `INFO`, всё, что ниже (`DEBUG`, `TRACE`), молча отбрасывается ещё до форматирования. Ключевой навык — выбрать правильный уровень: он определяет, попадёт ли запись в prod и поднимет ли алерт. Уровни от наименее к наиболее критичному:

| Уровень | Когда использовать | Пример |
|---------|-------------------|--------|
| `TRACE` | Максимальная детализация, пошаговая отладка | Вход/выход из метода, значения переменных |
| `DEBUG` | Отладочная информация для разработки | SQL-запросы, HTTP-ответы, промежуточные данные |
| `INFO` | Значимые бизнес-события | Старт приложения, обработка заказа, логин пользователя |
| `WARN` | Потенциальные проблемы, не ошибки | Fallback на дефолт, устаревший API, retry |
| `ERROR` | Ошибки, требующие внимания | Недоступность внешнего сервиса, невалидные данные |
| `FATAL` | Критическое, приложение не может работать | Только в `Log4j2`; в `SLF4J` нет `FATAL` |

```java
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public PaymentResult process(Payment payment) {
        log.debug("Processing payment: amount={}, currency={}", 
                  payment.getAmount(), payment.getCurrency());

        try {
            PaymentResult result = gateway.charge(payment);
            log.info("Payment processed: orderId={}, status={}", 
                     payment.getOrderId(), result.getStatus());
            return result;
        } catch (PaymentGatewayException e) {
            log.error("Payment failed: orderId={}, reason={}", 
                      payment.getOrderId(), e.getMessage(), e);
            throw e;
        }
    }
}
```

**Рекомендации по уровням:**
- **`DEBUG` отключён в prod** -- иначе объём логов взрывается
- **`INFO`** -- основной рабочий уровень в prod; логировать бизнес-события, не технические детали
- **`WARN`** -- ситуации, которые можно переждать, но надо мониторить
- **`ERROR`** -- всегда с полным стек-трейсом; должен триггерить алерт

## Q7. Какие существуют способы конфигурирования логирования?

Логирование настраивают на двух уровнях: простые случаи (уровни по пакетам) — через `application.yml`, сложные (несколько аппендеров, фильтры, профили) — через XML-файл `Logback`. Спринговые расширения (`<springProfile>`, `<springProperty>`) работают только в `logback-spring.xml`, а не в обычном `logback.xml` — поэтому в Spring Boot предпочитают первый.

| Способ | Файл | Когда использовать |
|--------|------|--------------------|
| `logback.xml` | Classpath | Базовая конфигурация `Logback` |
| `logback-spring.xml` | Classpath | `Spring Boot` -- поддержка `<springProfile>` |
| `application.yml` | Classpath | Быстрая настройка уровней через `logging.level.*` |
| Программно | Java-код | Динамическое изменение уровней в runtime |
| Системные свойства | JVM args | `-Dlogging.level.root=DEBUG` |

```yaml
# application.yml -- быстрая настройка уровней
logging:
  level:
    root: INFO
    com.example.myapp: DEBUG
    org.hibernate.SQL: WARN
    org.springframework: WARN
  file:
    name: logs/app.log
  pattern:
    console: "%d{HH:mm:ss} %-5level [%thread] %logger{36} - %msg%n"
```

Для продвинутой конфигурации (несколько аппендеров, фильтры, профили) используют `logback-spring.xml`. Подробнее о конфигурации по окружениям -- см. Q22.

## Q8. (!) Зачем использовать `SLF4J` вместо прямого вызова `Log4j` или `Logback`?

`SLF4J` — фасад (API) поверх реализаций логирования: код зависит только от абстракции, а конкретный бэкенд (`Logback`, `Log4j2`) подключается через classpath. Это та же идея, что `JDBC` для баз данных — единый интерфейс, сменный драйвер.

Зачем это нужно на практике: в реальном приложении десятки библиотек тянут разные логгеры. `SLF4J` через мосты (`jul-to-slf4j`, `log4j-over-slf4j`) сводит их все к одному бэкенду — и весь вывод идёт в единый формат через одну конфигурацию.

**Преимущества:**
1. **Независимость от реализации** -- можно переключить `Logback` на `Log4j2` без изменения кода
2. **Единый API для всех зависимостей** -- все библиотеки используют один фасад
3. **Параметризованные вызовы** -- экономия CPU при отключённом уровне

```java
// ПРАВИЛЬНО: SLF4J API
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

private static final Logger log = LoggerFactory.getLogger(MyService.class);
log.info("User {} logged in from {}", username, ipAddress);

// НЕПРАВИЛЬНО: прямая зависимость на реализацию
import org.apache.logging.log4j.LogManager;  // привязка к Log4j2
import ch.qos.logback.classic.Logger;        // привязка к Logback
```

Переключение реализации -- только изменение зависимостей в `build.gradle`:

```groovy
// Logback (дефолт в Spring Boot)
implementation 'ch.qos.logback:logback-classic'

// Переключение на Log4j2
implementation 'org.apache.logging.log4j:log4j-slf4j2-impl'
```

## Q9. (!) Что такое `MDC` и как его использовать?

MDC хранит строковые поля текущего потока. Например, фильтр кладёт в карту `requestId`, а Logback выводит его через `%X{requestId}` в каждой записи синхронного обработчика. Так по одному значению можно найти сообщения нескольких классов.

Фрагмент servlet-фильтра создаёт локальный идентификатор запроса. Внешний фильтр мог уже установить свой идентификатор и другие поля.

```java
String previous = MDC.get("requestId");
MDC.put("requestId", UUID.randomUUID().toString());
try {
    chain.doFilter(request, response);
} finally {
    if (previous == null) {
        MDC.remove("requestId");
    } else {
        MDC.put("requestId", previous);
    }
}
```

```xml
<pattern>%d{ISO8601} %-5level [%thread] [requestId=%X{requestId}] %logger{36} - %msg%n</pattern>
```

При повторном использовании потока следующий запрос получает собственный идентификатор. Поля внешнего фильтра сохраняются. Если трассировка уже настроена, `traceId` берут из активного span. Для перехода в пул нужен отдельный перенос контекста (Q24 и Q32). [API MDC](https://www.slf4j.org/apidocs/org/slf4j/MDC.html).

## Q10. (!) Что такое структурированное логирование (`JSON`)?

Структурированное логирование — вывод логов в виде `JSON` с фиксированными именованными полями вместо плоской строки. Главная цель — машинная обработка: по полю `orderId=42` можно искать и агрегировать точно, тогда как в текстовой строке тот же `42` теряется среди прочих чисел и требует хрупких regex/grok-парсеров.

В контейнерах и Kubernetes это де-факто стандарт: приложение пишет JSON в stdout, агент (`Filebeat`, `Fluent Bit`) подбирает его без парсинга и кладёт в `ELK`/`Loki`/`Splunk` готовыми полями.

**Обычный лог (текстовый):**
```
2026-04-11 14:30:00.123 INFO [http-nio-8080-exec-1] c.e.OrderService - Order processed: orderId=42
```

**Структурированный лог (JSON):**
```json
{
  "@timestamp": "2026-04-11T14:30:00.123Z",
  "level": "INFO",
  "thread": "http-nio-8080-exec-1",
  "logger": "com.example.OrderService",
  "message": "Order processed",
  "orderId": 42,
  "traceId": "abc-123-def",
  "spanId": "span-456",
  "service": "order-service",
  "env": "prod"
}
```

**Настройка `Logback` с `LogstashEncoder`:**

Зависимость:
```groovy
implementation 'net.logstash.logback:logstash-logback-encoder:7.4'
```

Конфигурация `logback-spring.xml`:
```xml
<configuration>
    <!-- Dev: читаемый формат в консоль -->
    <springProfile name="dev">
        <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
            <encoder>
                <pattern>%d{HH:mm:ss.SSS} %highlight(%-5level) [%thread] %cyan(%logger{36}) - %msg%n</pattern>
            </encoder>
        </appender>
        <root level="DEBUG">
            <appender-ref ref="CONSOLE"/>
        </root>
    </springProfile>

    <!-- Prod: JSON для ELK -->
    <springProfile name="prod">
        <appender name="JSON" class="ch.qos.logback.core.ConsoleAppender">
            <encoder class="net.logstash.logback.encoder.LogstashEncoder">
                <includeMdcKeyName>traceId</includeMdcKeyName>
                <includeMdcKeyName>spanId</includeMdcKeyName>
                <includeMdcKeyName>userId</includeMdcKeyName>
                <customFields>{"service":"order-service","env":"prod"}</customFields>
            </encoder>
        </appender>
        <root level="INFO">
            <appender-ref ref="JSON"/>
        </root>
    </springProfile>
</configuration>
```

**Добавление кастомных полей в лог-запись:**

```java
import net.logstash.logback.argument.StructuredArguments;
import static net.logstash.logback.argument.StructuredArguments.*;

log.info("Order processed: {}, {}", 
         keyValue("orderId", 42), 
         keyValue("amount", 99.99));
// JSON: {"message":"Order processed: orderId=42, amount=99.99","orderId":42,"amount":99.99}
```

## Q11. Как настроить ротацию лог-файлов (`RollingFileAppender`)?

`RollingFileAppender` нужен, чтобы лог не разросся в один бесконечный файл и не забил диск. Он автоматически «прокатывает» (rolls over) лог в новый файл по времени и/или размеру, архивирует старые и удаляет самые древние по заданным лимитам. `SizeAndTimeBasedRollingPolicy` комбинирует оба триггера — новый файл и по дате, и при превышении размера.

```xml
<appender name="ROLLING" class="ch.qos.logback.core.rolling.RollingFileAppender">
    <file>logs/app.log</file>
    
    <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
        <!-- Новый файл каждый день -->
        <fileNamePattern>logs/app.%d{yyyy-MM-dd}.%i.log.gz</fileNamePattern>
        <!-- Максимум 100MB на файл -->
        <maxFileSize>100MB</maxFileSize>
        <!-- Хранить 30 дней -->
        <maxHistory>30</maxHistory>
        <!-- Общий лимит 5GB -->
        <totalSizeCap>5GB</totalSizeCap>
    </rollingPolicy>
    
    <encoder>
        <pattern>%d{ISO8601} %-5level [%thread] %logger{36} - %msg%n</pattern>
    </encoder>
</appender>
```

**Ключевые параметры:**
- `maxFileSize` -- при достижении создаётся новый файл (индекс `%i`)
- `maxHistory` -- число ротированных файлов/дней для хранения
- `totalSizeCap` -- общий лимит на все файлы; при превышении удаляются самые старые
- `.gz` в `fileNamePattern` -- автоматическое сжатие архивных файлов

## Q12. (!) Почему параметризованные вызовы логгера предпочтительнее конкатенации?

Короткий ответ: при конкатенации строка склеивается **до** вызова логгера и без всяких условий — даже если уровень отключён и запись будет выброшена. Параметризованный вызов передаёт логгеру отдельно шаблон и аргументы, поэтому форматирование (и дорогой `toString()`) происходит **только** если уровень реально включён.

```java
// ПЛОХО: конкатенация выполняется ВСЕГДА, даже если уровень DEBUG отключён
log.debug("User " + user.getName() + " performed action " + action);

// ХОРОШО: подстановка происходит ТОЛЬКО если DEBUG включён
log.debug("User {} performed action {}", user.getName(), action);

// ДЛЯ ТЯЖЁЛЫХ ОПЕРАЦИЙ: лямбда (Log4j2 или SLF4J 2.0+)
log.atDebug().log("Expensive data: {}", () -> expensiveToString(data));

// АЛЬТЕРНАТИВА: проверка уровня (SLF4J 1.x)
if (log.isDebugEnabled()) {
    log.debug("Expensive: {}", expensiveToString(data));
}
```

**Почему это важно:**
- Конкатенация вызывает `toString()` и выделяет память **каждый раз**
- При параметризации `SLF4J` проверяет уровень **до** форматирования
- В hot path экономия может быть существенной (тысячи вызовов/сек)

## Q13. Что такое асинхронный аппендер и когда его использовать?

У Logback Classic вызывающий поток передаёт событие в ограниченную очередь `AsyncAppender`. Рабочий поток забирает события и вызывает вложенный аппендер. Пока очередь успевает освобождаться, задержка записи в файл почти не влияет на время вызова логгера.

```xml
<appender name="ASYNC" class="ch.qos.logback.classic.AsyncAppender">
    <queueSize>1024</queueSize>
    <discardingThreshold>20</discardingThreshold>
    <neverBlock>false</neverBlock>
    <appender-ref ref="FILE"/>
</appender>
<root level="INFO">
    <appender-ref ref="ASYNC"/>
</root>
```

Порог измеряется числом **свободных мест**. При 20 свободных местах событие INFO ещё может попасть в очередь. При 19 оно отбрасывается до постановки. Такое раннее отбрасывание распространяется на TRACE, DEBUG и INFO. WARN и ERROR проходят к операции постановки. Когда свободных мест нет, при показанной настройке вызывающий поток ждёт. При `neverBlock=true` он продолжает работу и может потерять даже ERROR.

`discardingThreshold=0` отключает раннее отбрасывание. Это помогает сохранить сообщения при кратком пике, если допустимо ожидание места. Длительное превышение скорости записи всё равно заполнит буфер. Аварийное завершение JVM уничтожит события, оставшиеся в памяти. Если запись аудита должна сохраниться вместе с заказом, один из вариантов состоит в записи события в таблицу в той же транзакции с последующей доставкой и обработкой повторов. [Очередь Logback](https://logback.qos.ch/xref/ch/qos/logback/core/AsyncAppenderBase.html), [уровни отбрасываемых событий](https://logback.qos.ch/xref/ch/qos/logback/classic/AsyncAppender.html).

## Q14. (!) Как связать логи с распределённой трассировкой?

Идея: положить `traceId` и `spanId` в `MDC`, чтобы они попадали в каждую запись лога, и пробрасывать `traceId` между сервисами через HTTP-заголовки. Тогда по одному `traceId` в `Kibana` собирается весь путь запроса через все сервисы.

Разница двух идентификаторов: `traceId` — общий на весь запрос (один на всю цепочку сервисов), `spanId` — уникален для каждого участка (вызова отдельного сервиса/операции). Вместе они дают и сквозную корреляцию, и понимание, на каком шаге что произошло.

```mermaid
graph LR
    CLIENT["Client"] -->|"X-Trace-Id: abc-123"| GW["API Gateway"]
    GW -->|"X-Trace-Id: abc-123"| SVC_A["Order Service"]
    SVC_A -->|"X-Trace-Id: abc-123"| SVC_B["Payment Service"]
    SVC_A -->|"X-Trace-Id: abc-123"| SVC_C["Inventory Service"]
    
    SVC_A --> LOGS["ELK / Loki"]
    SVC_B --> LOGS
    SVC_C --> LOGS
    
    style LOGS fill:#FF5722,color:#fff
    style GW fill:#4CAF50,color:#fff
```

**Реализация с `Spring Boot` + `Micrometer Tracing`:**

```yaml
# application.yml
management:
  tracing:
    sampling:
      probability: 1.0  # 100% трассировки (для dev)
```

```java
// traceId и spanId автоматически попадают в MDC
// через Micrometer Tracing (бывший Spring Cloud Sleuth)
log.info("Payment processed for order={}", orderId);
// Вывод: 2026-04-11 INFO [traceId=abc-123, spanId=def-456] Payment processed for order=42
```

**Ручная передача в `RestTemplate` / `WebClient`:**

```java
@Bean
public RestTemplate restTemplate(RestTemplateBuilder builder) {
    return builder
        .additionalInterceptors((request, body, execution) -> {
            String traceId = MDC.get("traceId");
            if (traceId != null) {
                request.getHeaders().set("X-Trace-Id", traceId);
            }
            return execution.execute(request, body);
        })
        .build();
}
```

Стандарты заголовков: W3C `traceparent`, B3 (`X-B3-TraceId`, `X-B3-SpanId`). Подробнее в [вопросах по наблюдаемости](../monitoring/observability-interview.md).

## Q15. Как не логировать чувствительные данные?

Для каждого события выберите поля, которые нужны при расследовании. Например, для отказа во входе достаточно типа события, внутреннего идентификатора запроса и кода причины. Пароль, заголовок Authorization и тело запроса останутся за пределами события.

```java
logger.atWarn()
    .addKeyValue("requestId", requestId)
    .addKeyValue("reason", "invalid_credentials")
    .log("Login rejected");
```

Если логировать DTO целиком, новые поля могут попасть в вывод через сериализацию или `toString()`. Для JSON передавайте явно выбранные поля. Маскирование в encoder защищает только тот приёмник и те поля, для которых настроено правило. Отдельно проверьте MDC, сообщение исключения и stack trace.

В тесте передайте различимые фиктивные значения пароля и токена, вызовите ошибочную ветку и проверьте весь закодированный вывод каждого используемого приёмника. Проверка должна также найти само событие и его диагностические поля, иначе молчащий appender даст ложный успех.

## Q16. Чем `Logback` отличается от `Log4j2`?

В приложении с обычным Spring Boot starter вызовы SLF4J по умолчанию обрабатывает Logback. Чтобы передать их Log4j Core, подключают starter для Log4j 2, который включает провайдер SLF4J. Приложение сохраняет вызовы через тот же фасад. [Документация Spring Boot](https://docs.spring.io/spring-boot/reference/features/logging.html)

Logback передаёт события фоновому потоку через AsyncAppender. В Log4j 2 можно использовать AsyncAppender или включить асинхронные логгеры на Disruptor (Q34). Сравнивать реализации стоит на одном потоке событий с одинаковыми форматом, приёмником и политикой заполнения очереди. Измеряют задержку вызова в приложении, число доставленных событий и потери при остановке.

**Переключение на `Log4j2` в `Spring Boot`:**

```groovy
// build.gradle
configurations.all {
    exclude group: 'org.springframework.boot', module: 'spring-boot-starter-logging'
}
implementation 'org.springframework.boot:spring-boot-starter-log4j2'
```

## Q17. Как уменьшить объём логов от сторонних библиотек?

Сторонние библиотеки (`Spring`, `Hibernate`, `Kafka`, `Hikari`) на уровне `DEBUG`/`INFO` создают основной шум в логах. Решение опирается на иерархию логгеров: поднимаем порог для корневого пакета библиотеки — и весь её вывод ниже этого уровня отсекается. Задаём уровень по имени пакета:

```xml
<!-- logback-spring.xml -->
<logger name="org.springframework" level="WARN"/>
<logger name="org.hibernate" level="WARN"/>
<logger name="com.zaxxer.hikari" level="WARN"/>
<logger name="org.apache.kafka" level="WARN"/>

<!-- SQL-запросы только в dev -->
<springProfile name="dev">
    <logger name="org.hibernate.SQL" level="DEBUG"/>
    <logger name="org.hibernate.type.descriptor.sql" level="TRACE"/>
</springProfile>
```

Эквивалент в `application.yml`:

```yaml
logging:
  level:
    org.springframework: WARN
    org.hibernate: WARN
    com.zaxxer.hikari: WARN
    org.apache.kafka: WARN
```

## Q18. (!) Что такое `correlation id` и как его использовать в микросервисах?

`Correlation id` — уникальный идентификатор одного пользовательского запроса, который генерируется на входе (gateway или первый сервис) и пробрасывается через все сервисы неизменным. Смысл — связать в одну цепочку записи, разбросанные по логам десятка сервисов: поиск по `correlationId:abc-123` в `Kibana` показывает полную историю запроса.

Механика стандартная: на входе кладём id в `MDC`, при исходящих вызовах прокидываем его HTTP-заголовком (`X-Trace-Id`, W3C `traceparent`), на принимающей стороне снова достаём из заголовка в `MDC`. По сути это тот же `traceId` из трассировки (Q14), но термин `correlation id` подчёркивает именно роль «сшивки» логов.

```mermaid
sequenceDiagram
    participant Client
    participant Gateway as API Gateway
    participant OrderSvc as Order Service
    participant PaySvc as Payment Service
    participant Kibana

    Client->>Gateway: POST /orders
    Gateway->>Gateway: Generate traceId=abc-123
    Gateway->>OrderSvc: X-Trace-Id: abc-123
    OrderSvc->>OrderSvc: MDC.put("traceId", "abc-123")
    OrderSvc->>PaySvc: X-Trace-Id: abc-123
    PaySvc->>PaySvc: MDC.put("traceId", "abc-123")
    PaySvc-->>OrderSvc: 200 OK
    OrderSvc-->>Gateway: 201 Created
    
    Note over Kibana: Поиск: traceId=abc-123<br/>показывает логи из ВСЕХ сервисов
```

**Реализация `WebClient` filter для проброса `traceId`:**

```java
@Bean
public WebClient webClient() {
    return WebClient.builder()
        .filter((request, next) -> {
            String traceId = MDC.get("traceId");
            if (traceId != null) {
                request = ClientRequest.from(request)
                    .header("X-Trace-Id", traceId)
                    .build();
            }
            return next.exchange(request);
        })
        .build();
}
```

## Q19. Как логировать исключения правильно?

Два правила. Первое: передавайте исключение **последним аргументом** (не `e.getMessage()` в строку) — `SLF4J` распознаёт его и печатает полный stack trace. Второе: логируйте исключение **один раз**, на том уровне, где оно реально обрабатывается; «лог + rethrow» на каждом слое раздувает логи дублями одного и того же стека.

```java
// ПРАВИЛЬНО: исключение как последний аргумент -- полный stack trace
log.error("Failed to process order id={}", orderId, exception);

// НЕПРАВИЛЬНО: теряется stack trace
log.error("Error: " + exception.getMessage());

// НЕПРАВИЛЬНО: дублирование -- лог + rethrow на каждом уровне
try {
    service.process(data);
} catch (Exception e) {
    log.error("Failed", e);  // логируем здесь...
    throw e;                  // ...и выше снова логируем -- дубль
}

// ПРАВИЛЬНО: логировать один раз на верхнем уровне
// Или: логировать на нижнем уровне и оборачивать в unchecked
```

**Паттерн для `@ControllerAdvice` -- единая точка логирования ошибок:**

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e, HttpServletRequest req) {
        String traceId = MDC.get("traceId");
        log.error("Unhandled exception: uri={}, traceId={}", req.getRequestURI(), traceId, e);
        
        return ResponseEntity.status(500)
            .body(new ErrorResponse("Internal error", traceId));
    }
}
```

## Q20. (!) Как интегрировать логи с `ELK`?

`ELK` (`Elasticsearch` + `Logstash` + `Kibana`) — классический стек централизованного логирования, где каждая буква отвечает за свой этап: `Logstash` принимает и обрабатывает логи, `Elasticsearch` хранит и индексирует их для полнотекстового поиска, `Kibana` даёт UI с поиском и дашбордами. На практике добавляют четвёртый компонент — лёгкий агент `Filebeat`, который собирает логи с хостов и отдаёт их дальше.

Ключевое условие интеграции: приложение должно писать логи в `JSON` (через `LogstashEncoder`) — иначе их пришлось бы парсить хрупкими grok-шаблонами в `Logstash`.

```mermaid
graph LR
    APP1["Service A<br/>JSON logs"] --> FB["Filebeat"]
    APP2["Service B<br/>JSON logs"] --> FB
    APP3["Service C<br/>JSON logs"] --> FB
    FB --> LS["Logstash<br/>(обогащение, фильтрация)"]
    LS --> ES["Elasticsearch<br/>(хранение, индексация)"]
    ES --> KB["Kibana<br/>(поиск, дашборды)"]
    
    style ES fill:#FFC107,color:#000
    style KB fill:#E91E63,color:#fff
    style LS fill:#9C27B0,color:#fff
    style FB fill:#4CAF50,color:#fff
```

**Полный pipeline:**

1. **Приложение** пишет `JSON`-логи (`LogstashEncoder`) в stdout или файл
2. **Filebeat** (агент) собирает логи и отправляет в `Logstash` или напрямую в `Elasticsearch`
3. **Logstash** (опционально) -- обогащение, фильтрация, трансформация
4. **Elasticsearch** -- индексирует и хранит
5. **Kibana** -- поиск по `traceId:abc-123`, `level:ERROR`, дашборды

**Конфигурация Filebeat:**

```yaml
# filebeat.yml
filebeat.inputs:
  - type: container
    paths:
      - /var/log/containers/*.log
    json.keys_under_root: true
    json.add_error_key: true

output.elasticsearch:
  hosts: ["http://elasticsearch:9200"]
  index: "app-logs-%{+yyyy.MM.dd}"
```

**Альтернативы ELK:**
- `Grafana Loki` + `Promtail` -- легковесный, label-based (не full-text индексация)
- `Splunk` -- enterprise решение
- Cloud-native: AWS CloudWatch, GCP Cloud Logging, Azure Monitor

Подробнее о `Elasticsearch` -- в [вопросах по Elasticsearch](../databases/elasticsearch-interview.md).

## Q21. Что такое `Markers` в `SLF4J`/`Logback` и когда их использовать?

`Marker` — именованная метка, навешиваемая на конкретную запись лога (первым аргументом). Это ортогональное уровню измерение: уровень говорит «насколько важно», маркер — «к какой категории относится» (AUDIT, SECURITY, PERFORMANCE). Главный сценарий — маршрутизация: по маркеру `AUDIT` отправить запись в отдельный файл с долгим сроком хранения, не трогая уровень.

```java
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public class AuditService {
    private static final Logger log = LoggerFactory.getLogger(AuditService.class);
    private static final Marker AUDIT = MarkerFactory.getMarker("AUDIT");
    private static final Marker SECURITY = MarkerFactory.getMarker("SECURITY");

    public void logUserAction(String userId, String action) {
        log.info(AUDIT, "User {} performed action: {}", userId, action);
    }

    public void logLoginAttempt(String userId, boolean success) {
        log.info(SECURITY, "Login attempt: userId={}, success={}", userId, success);
    }
}
```

**Фильтрация по маркеру -- аудит в отдельный файл:**

```xml
<appender name="AUDIT_FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
    <file>logs/audit.log</file>
    <filter class="ch.qos.logback.core.filter.EvaluatorFilter">
        <evaluator class="ch.qos.logback.classic.boolex.OnMarkerEvaluator">
            <marker>AUDIT</marker>
        </evaluator>
        <onMatch>ACCEPT</onMatch>
        <onMismatch>DENY</onMismatch>
    </filter>
    <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
        <fileNamePattern>logs/audit.%d{yyyy-MM-dd}.log</fileNamePattern>
        <maxHistory>365</maxHistory>
    </rollingPolicy>
    <encoder>
        <pattern>%d{ISO8601} %msg%n</pattern>
    </encoder>
</appender>
```

## Q22. Как настроить уровни логирования по окружению (`dev`/`prod`)?

Цель — разные настройки для разных сред: в `dev` подробный читаемый лог (`DEBUG`, SQL, цветная консоль), в `prod` — лаконичный JSON (`INFO`+, без SQL). Есть три способа: секции `<springProfile>` в `logback-spring.xml`, отдельные `application-{profile}.yml` или динамическая смена уровня через Actuator без рестарта.

Вариант 1 — `<springProfile>` в `logback-spring.xml`:

```xml
<configuration>
    <springProfile name="dev">
        <root level="DEBUG">
            <appender-ref ref="CONSOLE"/>
        </root>
        <logger name="org.hibernate.SQL" level="DEBUG"/>
        <logger name="com.example.myapp" level="DEBUG"/>
    </springProfile>

    <springProfile name="prod">
        <root level="INFO">
            <appender-ref ref="JSON"/>
        </root>
        <logger name="org.springframework" level="WARN"/>
        <logger name="org.hibernate" level="WARN"/>
    </springProfile>
</configuration>
```

Альтернатива через `application-{profile}.yml`:

```yaml
# application-dev.yml
logging:
  level:
    root: DEBUG
    com.example: DEBUG
    org.hibernate.SQL: DEBUG

# application-prod.yml
logging:
  level:
    root: INFO
    org.springframework: WARN
```

**Динамическое изменение уровня в runtime** через `Spring Boot Actuator`:

```bash
# Посмотреть текущий уровень
curl http://localhost:8080/actuator/loggers/com.example.myapp

# Изменить уровень без рестарта
curl -X POST http://localhost:8080/actuator/loggers/com.example.myapp \
  -H 'Content-Type: application/json' \
  -d '{"configuredLevel": "DEBUG"}'
```

## Q23. Что такое `log sampling` и когда его применять?

Выборка ограничивает объём однотипных диагностических сообщений. Сначала определите единицу отбора. Для разбора пути запроса удобно один раз принять решение по его идентификатору и сохранить его на все этапы обработки.

```java
// requestId создаётся на входе и передаётся на следующие этапы.
boolean sampled = Math.floorMod(requestId.hashCode(), 100) == 0;
if (sampled) {
    log.info("Request processed: type={}", requestType);
}
```

Один и тот же идентификатор всегда попадёт в ту же корзину. При равномерном распределении хешей в выборку войдёт примерно один процент запросов. При повторном использовании одного ID выборка может оказаться смещённой. Счётчик каждого сотого события даст другую картину: решение будет зависеть от порядка вызовов, и часть этапов одного запроса исчезнет.

Если команда обязалась сохранять каждое событие аудита, направьте его в отдельный канал до фильтра выборки. Маркер AUDIT в сообщении уровня INFO сам по себе такого исключения не создаёт. Сохранность при отказе приёмника требует отдельного механизма доставки (Q41).

## Q24. Как логировать в многопоточном и асинхронном коде?

В сервисе с Logback поток, который выполняет задачу, имеет собственную карту MDC. Если запрос A передал работу в пул, простой вызов `runAsync(task, executor)` не связывает карту рабочего потока с запросом A. Снимок нужно получить при передаче задачи.

```java
static Runnable withMdc(Runnable task) {
    Map<String, String> submitted = MDC.getCopyOfContextMap();
    return () -> {
        Map<String, String> previous = MDC.getCopyOfContextMap();
        try {
            MDC.setContextMap(submitted);
            task.run();
        } finally {
            MDC.setContextMap(previous);
        }
    };
}

CompletableFuture.runAsync(withMdc(() -> processOrder(orderId)), executor);
```

Пример использует SLF4J 2 и Logback. С версии 2.0 API допускает `null` в `setContextMap`. Для SLF4J 1.7 при пустом снимке вызывают `clear()` явно. Это важно и при входе: задача без идентификатора не должна увидеть старый идентификатор рабочего потока. Возврат прежней карты в `finally` сохраняет контекст и при исключении, и при выполнении вложенной задачи в вызывающем потоке. Оборачивать нужно каждую независимо отправляемую задачу или использовать настроенный декоратор пула (Q32). [Контракт MDC](https://www.slf4j.org/apidocs/org/slf4j/MDC.html).

## Q25. Что такое `Fluent API` в `Log4j2`?

Цепочка начинается с выбора уровня и заканчивается вызовом `log()`. В Log4j 2 метод `withThrowable` прикрепляет исключение к событию. Тогда параметр сообщения и причина ошибки видны по отдельности. [Log4j Fluent API](https://logging.apache.org/log4j/2.x/manual/logbuilder.html)

```java
org.apache.logging.log4j.Logger logger =
    org.apache.logging.log4j.LogManager.getLogger(OrderService.class);
logger.atError().withThrowable(exception).log("Order {} failed", orderId);
```

В SLF4J 2.x для исключения есть `setCause`, а для дорогого аргумента можно передать поставщик значения. При отключённом DEBUG тело лямбды в примере пропускается. Если вызвать `describe(order)` прямо в аргументе, Java вычислит описание ещё до входа в метод. [SLF4J manual](https://slf4j.org/manual.html#fluent)

```java
org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(OrderService.class);
logger.atDebug().addArgument(() -> describe(order)).log("Order state: {}");
logger.atError().setCause(exception).log("Order {} failed", orderId);
```

## Q26. Как не раздувать логи при высокой нагрузке?

Объём логов — это деньги (хранение в `Elasticsearch`/`Splunk`) и нагрузка на I/O. Под высокой нагрузкой главные источники раздувания — логи в горячих циклах, болтливые библиотеки и логирование целых объектов. Принцип: логировать **итоги, а не каждый шаг**, и ограничивать повторяющиеся сообщения rate-лимитом.

**Чеклист для контроля объёма логов:**

```java
// 1. Поднять уровень шумных пакетов
// logging.level.org.hibernate=WARN

// 2. Не логировать в горячих циклах
for (Item item : items) {
    // ПЛОХО: тысячи записей
    // log.debug("Processing item={}", item.getId());
    process(item);
}
// ХОРОШО: одна запись с итогом
log.info("Processed {} items", items.size());

// 3. Параметризованные вызовы (не конкатенация)
log.debug("Data: {}", data);  // а не "Data: " + data

// 4. Rate limiting для повторяющихся ошибок
private final RateLimiter logRateLimiter = RateLimiter.create(1.0); // 1 msg/sec
if (logRateLimiter.tryAcquire()) {
    log.error("Connection failed: host={}", host, e);
}

// 5. Не логировать большие объекты
log.debug("Response: size={}, status={}", response.length(), response.getStatus());
// а не log.debug("Response: {}", response.getBody());
```

**Операционные метрики:** мониторить `ingestion lag` в системе сбора и стоимость хранения. Первыми под нож идут шумные `INFO`, а не `ERROR`.

## Q27. Как интегрировать логи с метриками (`Micrometer`, `Prometheus`)?

В Spring Boot с Actuator метрики событий Logback регистрирует интеграция с Micrometer. Чтобы Prometheus мог их читать, включите в зависимости `micrometer-registry-prometheus`, откройте endpoint для сборщика и настройте сбор с `/actuator/prometheus`. [Руководство Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/metrics.html#actuator.metrics.supported.logger)

```properties
management.endpoints.web.exposure.include=health,prometheus
management.metrics.tags.application=order-service
```

Если на endpoint опубликован счётчик `logback_events_total`, запрос покажет среднюю частоту событий ERROR в секунду за пять минут по всем экземплярам приложения:

```promql
sum(rate(logback_events_total{application="order-service",level="error"}[5m]))
```

Один сбой может породить несколько записей ERROR, например при повторных попытках. Для доли неуспешных платежей учитывайте исход каждой операции в точке её завершения. В метке оставьте ограниченный набор исходов, а идентификатор конкретного платежа сохраняйте в логе.

## Q28. Что такое `log aggregation` и зачем он нужен?

`Log aggregation` — централизованный сбор логов со всех узлов в одно хранилище с единым поиском. Нужен потому, что в [распределённой системе](../architecture/distributed-systems-interview.md) логи одного запроса размазаны по десяткам подов; ходить `ssh` по каждой машине и читать локальные файлы нереально, тем более что поды в Kubernetes эфемерны — упал под, и его логи исчезли вместе с ним. Конвейер один и тот же: агент собирает → транспорт обогащает → хранилище индексирует → UI ищет, а `traceId` сшивает записи одного запроса.

```mermaid
graph TB
    subgraph Kubernetes Cluster
        POD1["Pod: order-svc<br/>stdout JSON"] --> AGENT1["DaemonSet:<br/>Filebeat/Promtail"]
        POD2["Pod: payment-svc<br/>stdout JSON"] --> AGENT1
        POD3["Pod: inventory-svc<br/>stdout JSON"] --> AGENT1
    end
    
    AGENT1 --> |"push"| STORAGE{{"Хранилище"}}
    
    STORAGE --> ES["Elasticsearch<br/>+ Kibana"]
    STORAGE --> LOKI["Grafana Loki<br/>+ Grafana"]
    
    style STORAGE fill:#FF9800,color:#fff
    style ES fill:#FFC107,color:#000
    style LOKI fill:#4CAF50,color:#fff
```

**Компоненты:**
- **Агенты сбора:** `Filebeat`, `Fluentd`, `Promtail`, `Vector`
- **Транспорт/обогащение:** `Logstash`, `Fluentd`
- **Хранилище:** `Elasticsearch`, `Loki`, `Splunk`
- **UI:** `Kibana`, `Grafana`
- **Корреляция:** `traceId` / `correlation id` для связи записей одного запроса

Без `traceId` расследование инцидента в распределённой системе остаётся крайне медленным -- это антипаттерн.

## Q29. Как обеспечить консистентность формата логов в микросервисах?

Зачем нужна консистентность: если десять сервисов пишут `traceId` под разными именами полей (`traceId`, `trace_id`, `tid`), единый поиск в `Kibana` ломается. Решение — вынести формат и набор обязательных полей в общий стартер (jar с автоконфигурацией и базовым `logback-base.xml`), который подключают все сервисы. Тогда формат задаётся в одном месте, а контракт полей можно версионировать и проверять в CI.

**Подход: shared-конфигурация через библиотеку:**

```java
// Общая библиотека logging-starter
@Configuration
public class LoggingAutoConfiguration {

    @Bean
    public Filter traceIdFilter() {
        return new TraceIdFilter();  // единый MDC фильтр
    }
}
```

```xml
<!-- shared logback-base.xml (include в каждом сервисе) -->
<included>
    <appender name="JSON" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="net.logstash.logback.encoder.LogstashEncoder">
            <includeMdcKeyName>traceId</includeMdcKeyName>
            <includeMdcKeyName>spanId</includeMdcKeyName>
            <includeMdcKeyName>userId</includeMdcKeyName>
            <customFields>{"env":"${ENV:-dev}"}</customFields>
            <!-- Единый набор обязательных полей -->
            <fieldNames>
                <timestamp>@timestamp</timestamp>
                <version>[ignore]</version>
            </fieldNames>
        </encoder>
    </appender>
</included>
```

```xml
<!-- logback-spring.xml в каждом сервисе -->
<configuration>
    <include resource="logback-base.xml"/>
    <root level="INFO">
        <appender-ref ref="JSON"/>
    </root>
</configuration>
```

**Обязательные поля контракта:** `@timestamp`, `level`, `logger`, `message`, `service`, `env`, `traceId`. Документировать контракт и версию формата; при изменении -- обратная совместимость.

**Проверка в CI:** валидировать JSON-схему логов и наличие обязательных полей.

## Q30. Как логировать в реактивных стеках (`WebFlux`, `Project Reactor`)?

В WebFlux один поток может последовательно обслуживать сигналы разных подписок. Идентификатор запроса удобно поместить в Reactor Context в фильтре и читать там, где создаётся запись.

```java
// В WebFilter
String id = UUID.randomUUID().toString();
return chain.filter(exchange).contextWrite(ctx -> ctx.put("requestId", id));
```

```java
// В вызываемом обработчике
return Mono.deferContextual(ctx -> {
    String id = ctx.get("requestId");
    log.atInfo().addKeyValue("requestId", id).log("Принят заказ");
    return processOrder(order);
});
```

При подписке значение из `contextWrite` доступно операторам выше по цепочке. Пример использует SLF4J 2. Для поиска по `requestId` энкодер должен сохранять пары ключ-значение.

Если существующий код читает MDC, для соответствующего ключа регистрируют `ThreadLocalAccessor` Micrometer с операциями чтения, установки и очистки. При наличии `io.micrometer:context-propagation` Reactor с 3.5.3 поддерживает автоматический режим через `Hooks.enableAutomaticContextPropagation()`. Его включают до создания подписок. Проверка на двух подписках с разными ID на одном scheduler выявит перенос чужого значения. Добавьте подписку без ID, чтобы проверить очистку. [Руководство Reactor](https://projectreactor.io/docs/core/release/reference/advanced-contextPropagation.html).

## Q31. (!) Как настроить EFK-стек (Elasticsearch, Fluent Bit, Kibana)?

**EFK** — это ELK, где тяжёлый `Logstash` (на JVM) заменён лёгким **`Fluent Bit`** (на C, ~1 MB RAM против сотен MB у Logstash). Буквы стека: **E**lasticsearch (хранение), **F**luent Bit (сбор), **K**ibana (UI). Именно за счёт минимального потребления ресурсов EFK стал стандартом в Kubernetes: `Fluent Bit` крутится как DaemonSet на каждой ноде и подбирает stdout всех подов.

**Архитектура EFK:**
```
[Java App] → stdout/stderr → [Fluent Bit DaemonSet] → [Elasticsearch] → [Kibana]
```

**Шаг 1: настройка приложения для JSON в stdout**

```xml
<!-- logback-spring.xml -->
<configuration>
    <appender name="STDOUT" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="net.logstash.logback.encoder.LogstashEncoder">
            <includeMdcKeyName>traceId</includeMdcKeyName>
            <includeMdcKeyName>spanId</includeMdcKeyName>
            <includeMdcKeyName>userId</includeMdcKeyName>
            <customFields>{"app":"order-service","env":"prod"}</customFields>
        </encoder>
    </appender>
    <root level="INFO">
        <appender-ref ref="STDOUT"/>
    </root>
</configuration>
```

**Шаг 2: Fluent Bit ConfigMap (Kubernetes)**

```yaml
apiVersion: v1
kind: ConfigMap
metadata:
  name: fluent-bit-config
data:
  fluent-bit.conf: |
    [SERVICE]
        Flush        5
        Daemon       Off
        Log_Level    warn
        Parsers_File parsers.conf

    [INPUT]
        Name             tail
        Path             /var/log/containers/*.log
        Parser           docker
        Tag              kube.*
        Refresh_Interval 5
        Mem_Buf_Limit    50MB
        Skip_Long_Lines  On

    [FILTER]
        Name                kubernetes
        Match               kube.*
        Kube_URL            https://kubernetes.default.svc:443
        Merge_Log           On
        Keep_Log            Off
        K8S-Logging.Parser  On
        K8S-Logging.Exclude On

    [OUTPUT]
        Name            es
        Match           *
        Host            elasticsearch
        Port            9200
        Logstash_Format On
        Logstash_Prefix app-logs
        Retry_Limit     False
        tls             Off
```

**Шаг 3: индексный шаблон в Kibana**

После запуска EFK в Kibana создают Index Pattern `app-logs-*`, затем ищут по полям:
```
traceId: "4bf92f3577b34da6a3ce929d0e0e4736" AND level: "ERROR"
```

**Преимущества EFK vs ELK:**
| Критерий | ELK (Logstash) | EFK (Fluent Bit) |
|----------|---------------|-----------------|
| RAM | ~500 MB | ~1-10 MB |
| CPU | высокий | низкий |
| Конфигурация | Grok patterns | Lua/SQL filters |
| K8s интеграция | требует агент | нативный DaemonSet |
| Throughput | до 10K/s | до 200K/s |

## Q32. Как правильно использовать MDC в многопоточном коде с thread pools?

В Spring для `@Async` можно назначить конкретный исполнитель по имени. Декоратор снимает карту MDC при постановке задачи и возвращает прежнюю карту рабочего потока при завершении (реализация `withMdc` для SLF4J 2 приведена в Q24).

```java
@Configuration
@EnableAsync
class AsyncConfig {
    @Bean("orderExecutor")
    ThreadPoolTaskExecutor orderExecutor() {
        var executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(100);
        executor.setTaskDecorator(task -> withMdc(task));
        return executor;
    }
}
```

Метод сервиса помечают `@Async("orderExecutor")` и вызывают через Spring-прокси. Вызов через `this` в обычном proxy-режиме обходит перехватчик. Для проверки ограничьте пул одним потоком, отправьте задачу с `requestId=A`, затем задачу из пустого контекста. Первая должна записать A, у второй поле должно отсутствовать.

**Контекст подписки в Reactor**

```java
processOrderReactive(order)
    .doOnEach(signal -> {
        if (signal.isOnNext()) {
            String id = signal.getContextView().get("requestId");
            log.atInfo().addKeyValue("requestId", id).log("Заказ обработан");
        }
    })
    .contextWrite(ctx -> ctx.put("requestId", requestId));
```

В Reactor 3.9 оператор выше по цепочке видит значение, которое подписчик передал через `contextWrite` ниже. Вызов SLF4J 2 добавляет поле к одному событию. Для поиска по полю нужен энкодер с поддержкой пар ключ-значение. При переходе между потоками значение остаётся в контексте подписки. [Примеры контекстного логирования в Reactor](https://projectreactor.io/docs/core/release/reference/faq.html).

## Q33. Какие best practices по уровням логирования в production?

Уровни в prod — это баланс: слишком много (`DEBUG` включён) — перегрузка диска, Kibana и счёта за хранение; слишком мало — нечем расследовать инцидент. Базовая раскладка: `root=WARN`, ваш код на `INFO`, шумные библиотеки на `WARN`, SQL и `DEBUG` выключены. Плюс типичные ошибки выбора уровня (ожидаемая ситуация под `ERROR`, дорогая конкатенация в `DEBUG`) и динамическая смена уровня через Actuator — чтобы поднять `DEBUG` на время инцидента без редеплоя.

**Эталонная таблица:**

| Уровень | Когда использовать | Пример |
|---------|-------------------|--------|
| `ERROR` | Необработанная ошибка, требует вмешательства | Exception в бизнес-логике, недоступен DB |
| `WARN` | Ожидаемая проблема, система деградирует | Retry #3, circuit breaker open, SLA на грани |
| `INFO` | Ключевые бизнес-события | Заказ создан, платёж подтверждён, сервис запущен |
| `DEBUG` | Техническая отладка (off в prod) | SQL-запросы, HTTP headers, входящие payload |
| `TRACE` | Детальный flow (off всегда в prod) | Каждая итерация цикла, байты сетевого пакета |

**Конфигурация по окружениям:**
```yaml
# application-prod.yml
logging:
  level:
    root: WARN
    com.company.app: INFO
    com.company.app.security: WARN
    org.springframework: WARN
    org.hibernate.SQL: ERROR        # не логировать SQL в prod
    org.hibernate.type: OFF

# application-dev.yml
logging:
  level:
    root: INFO
    com.company.app: DEBUG
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql: TRACE
```

**Типичные ошибки:**
```java
// ПЛОХО: ERROR на ожидаемую ситуацию
catch (EntityNotFoundException e) {
    log.error("Entity not found", e);   // это WARN или INFO
}

// ХОРОШО:
catch (EntityNotFoundException e) {
    log.warn("Entity not found: id={}", id);   // бизнес-ошибка → WARN
}

// ПЛОХО: DEBUG с дорогой строковой конкатенацией
log.debug("Request body: " + requestBody.toString());  // toString() вызывается всегда

// ХОРОШО: параметризованный вызов (toString() только если уровень активен)
log.debug("Request body: {}", requestBody);
```

**Динамическое изменение уровня в runtime (Spring Boot Actuator):**
```bash
# Изменить уровень без рестарта
curl -X POST http://localhost:8080/actuator/loggers/com.company.app \
  -H "Content-Type: application/json" \
  -d '{"configuredLevel": "DEBUG"}'

# Проверить текущий уровень
curl http://localhost:8080/actuator/loggers/com.company.app
```

Это мощный инструмент для расследования инцидентов в production без редеплоя.

## Q34. (!) Чем Log4j2 async loggers отличаются от Logback AsyncAppender?

Logback Classic ставит событие в ограниченную очередь `AsyncAppender`. Рабочий поток вызывает вложенный аппендер. В Log4j 2 асинхронный логгер передаёт событие через кольцевой буфер LMAX Disruptor. Для этого в runtime нужна совместимая версия библиотеки Disruptor.

В смешанном режиме сохраняют стандартный context selector. Например, следующий фрагмент направляет диагностические сообщения в асинхронный логгер, а остальные события обрабатывает синхронно. В конфигурации определён обычный файловый аппендер `FILE`.

```xml
<Loggers>
    <AsyncLogger name="orders.diagnostics" level="debug" additivity="false">
        <AppenderRef ref="FILE"/>
    </AsyncLogger>
    <Root level="info">
        <AppenderRef ref="FILE"/>
    </Root>
</Loggers>
```

Чтобы сделать асинхронными все логгеры, задайте при старте JVM `-Dlog4j2.contextSelector=org.apache.logging.log4j.core.async.AsyncLoggerContextSelector` и используйте в XML обычные `Logger` и `Root`. Комбинация этого селектора с `AsyncLogger` создаёт вторую очередь на пути события.

Буфер помогает пережить короткий всплеск. Если приложение длительно создаёт 12 тысяч событий в секунду, а файл принимает 10 тысяч, запас в 8 тысяч мест при пустом буфере исчерпается примерно за четыре секунды. Дальше результат зависит от политики переполнения. При сравнении реализаций измеряйте задержку вызова логгера, количество реально записанных событий и время опустошения очереди после нагрузки. [Режимы Log4j 2](https://logging.apache.org/log4j/2.x/manual/async.html), [производительность](https://logging.apache.org/log4j/2.x/manual/performance.html).

## Q35. Как работает Spring Boot Logging Auto-configuration?

При старте `Spring Boot` сам определяет, какой бэкенд лежит в classpath, и настраивает его — поэтому логирование «просто работает» без единой строки конфига. Делает это абстракция `LoggingSystem`: она детектит реализацию (`Logback`/`Log4j2`), находит её конфиг-файл и поверх него накатывает свойства из `application.yml` (`logging.level.*`, `logging.file.*`, `logging.pattern.*`). Знание этого порядка важно, чтобы понимать, что чего переопределяет.

```mermaid
graph TD
    START[SpringApplication.run] --> DETECT[LoggingSystem.detect]
    DETECT --> |logback-classic в classpath| LB[LogbackLoggingSystem]
    DETECT --> |log4j-core в classpath| L4J[Log4j2LoggingSystem]
    LB --> INIT[Инициализация logback-spring.xml<br/>или logback.xml]
    INIT --> PROPS[Применение application.yml<br/>logging.level.*, logging.file.*, logging.pattern.*]
    PROPS --> PROF[Активация springProfile секций]
```

Порядок поиска конфиг-файлов (`Logback`):
1. `logback-spring.xml` — **рекомендуется**: поддерживает `<springProfile>`, `<springProperty>`
2. `logback.xml` — стандартный, без Spring-расширений

Ключевые свойства `application.yml`:

```yaml
logging:
  # Уровни по пакетам
  level:
    root: INFO
    com.myapp: DEBUG
    org.hibernate.SQL: WARN

  # Файл лога
  file:
    name: /var/log/myapp/app.log
    # или path: /var/log/myapp/  → spring.log

  # Паттерны (override defaults)
  pattern:
    console: "%d{HH:mm:ss.SSS} %-5level [%thread] %logger{36} - %msg%n"
    file: "%d{ISO8601} %-5level [%thread] [%X{traceId}] %logger{36} - %msg%n"

  # Цвета в консоли (dev)
  charset:
    console: UTF-8

  # Structured logging (Spring Boot 3.4+)
  structured:
    format:
      console: ecs   # logstash, ecs, gelf
```

Structured logging из коробки (`Spring Boot 3.4+`):

```yaml
# Без доп. зависимостей — встроенный JSON
logging:
  structured:
    format:
      console: logstash
```

При старте `Spring Boot` выводит `[main]` логи до инициализации вашего конфига — это нормально; после загрузки `ApplicationContext` используется ваш конфиг.

## Q36. Что такое ECS Layout и зачем он нужен?

`ECS` (Elastic Common Schema) — это согласованный словарь имён полей от Elastic: `log.level`, `service.name`, `trace.id` и т.д. `ECS Layout` пишет логи сразу в этих именах. Зачем: при кастомном формате (`LogstashEncoder`) имена полей вы придумываете сами, и готовые дашборды Kibana с ними не работают. С `ECS` логи из коробки совместимы с `Kibana Discover` и, главное, `Elastic APM` автоматически связывает их с трейсами по общему `trace.id` — лог и трейс одного запроса оказываются рядом.

```json
{
  "@timestamp": "2026-04-13T12:00:00.123Z",
  "log.level": "ERROR",
  "log.logger": "com.myapp.service.OrderService",
  "message": "Order processing failed",
  "service.name": "order-service",
  "service.version": "1.2.3",
  "service.environment": "prod",
  "trace.id": "4bf92f3577b34da6a3ce929d0e0e4736",
  "span.id": "00f067aa0ba902b7",
  "error.type": "com.myapp.exception.PaymentException",
  "error.message": "Payment gateway timeout",
  "error.stack_trace": "..."
}
```

Настройка с `ecs-logging-java`:

```groovy
// build.gradle
implementation 'co.elastic.logging:logback-ecs-encoder:1.6.0'
```

```xml
<!-- logback-spring.xml -->
<appender name="ECS_CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
    <encoder class="co.elastic.logging.logback.EcsEncoder">
        <serviceName>${APP_NAME:-unknown}</serviceName>
        <serviceVersion>${APP_VERSION:-0.0.0}</serviceVersion>
        <serviceEnvironment>${SPRING_PROFILES_ACTIVE:-dev}</serviceEnvironment>
        <includeOrigin>false</includeOrigin>
    </encoder>
</appender>
```

Преимущества `ECS` перед кастомным `LogstashEncoder`:
- Автоматически совместим с готовыми `Kibana` дашбордами
- `Elastic APM` автоматически коррелирует логи с трейсами через `trace.id`
- Стандарт полей — меньше сюрпризов при смене сервисов

## Q37. Как тестировать логирование с MemoryAppender в unit-тестах?

Логи — такая же часть поведения, как возвращаемое значение, и их стоит проверять тестами: что критичное событие залогировано на нужном уровне (Q33) и что чувствительные данные туда **не** попали (Q15). Приём — подцепить к логгеру in-memory аппендер (`MemoryAppender` на базе `ListAppender`), который копит события в список, и затем ассертить их содержимое. Для unit-теста класса берут `MemoryAppender`, для интеграционного с проверкой реального формата — `OutputCaptureExtension`.

**Реализация `MemoryAppender`:**

```java
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import org.slf4j.LoggerFactory;

public class MemoryAppender extends ListAppender<ILoggingEvent> {

    public void reset() {
        this.list.clear();
    }

    public boolean contains(String substring, Level level) {
        return this.list.stream()
            .anyMatch(e -> e.getFormattedMessage().contains(substring)
                && e.getLevel().equals(level));
    }

    public boolean containsExactMessage(String message, Level level) {
        return this.list.stream()
            .anyMatch(e -> e.getFormattedMessage().equals(message)
                && e.getLevel().equals(level));
    }

    public long countByLevel(Level level) {
        return this.list.stream()
            .filter(e -> e.getLevel().equals(level))
            .count();
    }
}
```

**Использование в тестах:**

```java
@ExtendWith(MockitoExtension.class)
class PaymentServiceLoggingTest {

    private final Logger logger = (Logger) LoggerFactory.getLogger(PaymentService.class);
    private Level previousLevel;
    private MemoryAppender memoryAppender;

    @BeforeEach
    void setUp() {
        memoryAppender = new MemoryAppender();
        memoryAppender.start();

        previousLevel = logger.getLevel();
        logger.addAppender(memoryAppender);
        logger.setLevel(Level.DEBUG);
    }

    @AfterEach
    void tearDown() {
        logger.detachAppender(memoryAppender);
        memoryAppender.stop();
        logger.setLevel(previousLevel);
    }

    @Test
    void shouldLogPaymentSuccessAtInfoLevel() {
        paymentService.processPayment(validRequest());

        assertThat(memoryAppender.contains("Payment processed", Level.INFO)).isTrue();
    }

    @Test
    void shouldNotLogCreditCardNumber() {
        paymentService.processPayment(requestWithCard("4111111111111111"));

        boolean cardInLogs = memoryAppender.list.stream()
            .anyMatch(e -> e.getFormattedMessage().contains("4111111111111111"));
        assertThat(cardInLogs)
            .as("Credit card number should not appear in logs")
            .isFalse();
    }

    @Test
    void shouldLogErrorOnGatewayFailure() {
        doThrow(new GatewayException("timeout")).when(gateway).charge(any());

        assertThatThrownBy(() -> paymentService.processPayment(validRequest()))
            .isInstanceOf(GatewayException.class);

        assertThat(memoryAppender.contains("Payment failed", Level.ERROR)).isTrue();
    }
}
```

**Альтернатива: `@SpringBootTest` + `OutputCaptureExtension`:**

```java
@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class OrderServiceIntegrationLoggingTest {

    @Test
    void shouldWriteOrderCreatedAtInfo(CapturedOutput output) {
        orderService.createOrder(new OrderRequest("user-1", 99.99));

        // Проверяем два фрагмента консольного вывода
        assertThat(output.getOut())
            .contains("\"level\":\"INFO\"")
            .contains("\"message\":\"Order created\"");
    }
}
```

`MemoryAppender` — для unit-тестов отдельного класса; `OutputCaptureExtension` — для интеграционных тестов с проверкой реального формата вывода.

## Q38. Как использовать StructuredArguments для обогащения JSON-логов?

С помощью `StructuredArguments` из logstash-logback-encoder в отдельное событие можно добавить поля, по которым потом удобно искать и группировать записи. Для обычного `LogstashEncoder` оба вызова ниже добавляют JSON-поле `orderId` со значением `12345`. Различие видно в поле `message`. [Примеры StructuredArguments](https://github.com/logfellow/logstash-logback-encoder#event-specific-custom-fields)

```java
import static net.logstash.logback.argument.StructuredArguments.*;
import static net.logstash.logback.marker.Markers.append;

log.info("Order {}", value("orderId", 12345));
// {"message":"Order 12345","orderId":12345}
log.info("Order {}", keyValue("orderId", 12345));
// {"message":"Order orderId=12345","orderId":12345}
log.info(append("orderId", 12345), "Order created");
// {"message":"Order created","orderId":12345}
```

Примеры показывают только два интересующих нас поля. При наличии плейсхолдера `{}` аргумент участвует в форматировании сообщения. Вызов с маркером оставляет текст сообщения прежним. Для набора полей можно передать `entries(map)`. В составном encoder проверьте, что настроены провайдеры `arguments` для структурированных аргументов и `logstashMarkers` для маркеров. Чтобы проверить результат, разберите выходную строку как JSON и сравните отдельно поле и текст сообщения.

## Q39. Как работает Log4j2 garbage-free logging?

При интенсивной записи логов временные объекты могут увеличить нагрузку на GC. В установившемся режиме Log4j Core переиспользует объекты через `ThreadLocal`, а совместимый layout может кодировать событие прямо в буфер appender. Эффект зависит от всей цепочки, включая код вызывающей стороны.

```java
// userId и orderId уже существуют и имеют тип String.
logger.info("User {} placed order {}", userId, orderId);
```

В Log4j API есть перегрузка для двух аргументов, поэтому этот вызов сам по себе не требует массива varargs. Если вместо готового идентификатора передать `order.toJson()`, сериализация выполнится до входа в логгер. Переиспользование буфера внутри Log4j эту работу не устраняет.

Для отдельного JVM-процесса параметры задают на старте, например `-Dlog4j2.enableThreadlocals=true -Dlog4j2.garbagefreeThreadContextMap=true`. В servlet-контейнере учитывают жизненный цикл приложения: поток контейнера может удерживать объекты старого загрузчика классов после повторного развёртывания. Поэтому в web-app mode переиспользование через thread-local по умолчанию отключено.

Чтобы оценить выигрыш, сравните профили аллокаций на одинаковой нагрузке после прогрева. Сохраните тот же layout, набор полей и приёмник. Для RollingFileAppender отдельно измерьте интервал ротации: у архивирования другой профиль аллокаций. [Руководство Log4j по garbage-free logging](https://logging.apache.org/log4j/2.x/manual/garbagefree.html)

## Q40. Как настроить Graylog / GELF для приёма логов из Java?

`Graylog` — альтернатива ELK/EFK для централизованного логирования с поддержкой GELF. Спецификация GELF 1.1 требует поля `version`, `host` и `short_message`. Клиенту стоит передавать `timestamp` в секундах Unix с дробной частью. Без него Graylog подставляет время приёма. При задержке доставки на минуту это сдвинет событие на графике. [Спецификация GELF](https://go2docs.graylog.org/current/getting_in_log_data/gelf_format.html).

```mermaid
graph LR
    APP[Java App] -->|GELF UDP/TCP| GL[Graylog Server]
    GL --> ES2[Elasticsearch<br/>хранение]
    GL --> UI[Graylog Web UI]
```

Пример отправляет GELF по UDP. В Graylog создайте GELF UDP input на том же порту.

Настройка через `logback-gelf`:

```groovy
// build.gradle
implementation 'de.siegmar:logback-gelf:6.0.1'
```

```xml
<!-- logback-spring.xml -->
<appender name="GELF" class="de.siegmar.logbackgelf.GelfUdpAppender">
    <graylogHost>graylog.internal</graylogHost>
    <graylogPort>12201</graylogPort>

    <layout class="de.siegmar.logbackgelf.GelfLayout">
        <includeRawMessage>false</includeRawMessage>
        <includeLevelName>true</includeLevelName>
        <includeMdcData>true</includeMdcData>

        <!-- Статические поля -->
        <staticField class="de.siegmar.logbackgelf.PatternGelfMessageAssembler$StaticField">
            <name>service</name>
            <value>${APP_NAME:-unknown}</value>
        </staticField>
    </layout>
</appender>

<!-- Очередь в памяти ограничивает ожидание вызывающего потока. -->
<appender name="ASYNC_GELF" class="ch.qos.logback.classic.AsyncAppender">
    <queueSize>2048</queueSize>
    <neverBlock>true</neverBlock>
    <appender-ref ref="GELF"/>
</appender>

<springProfile name="prod">
    <root level="INFO">
        <appender-ref ref="ASYNC_GELF"/>
    </root>
</springProfile>
```

`GELF` vs `LogstashEncoder`:

| Критерий | `GELF` (Graylog) | `LogstashEncoder` (ELK) |
|----------|-----------------|------------------------|
| Формат | `GELF JSON` + chunking | `JSON` (кастомный) |
| Транспорт | UDP/TCP прямо на Graylog | Через Filebeat/Logstash |
| Потеря данных | Возможна при UDP | Буферизация на агенте |
| Настройка | Проще | Гибче |

Рекомендация для production: TCP `GELF` + async appender; UDP — только если потеря допустима.

## Q41. Что такое Log Appender для Kafka и когда его применять?

Kafka appender публикует событие в топик. Группа индексации и группа аналитики могут читать один поток независимо. Отставший потребитель догонит поток, пока нужные записи хранятся на брокере.

```mermaid
graph LR
    APP[Java application] --> TOPIC[Kafka topic]
    TOPIC --> INDEX[Search indexer]
    TOPIC --> ANALYTICS[Analytics consumer]
```

Предположим, producer отправил запись и сразу потерял соединение. При `acks=0` он не ждёт ответа брокера. С `acks=1` достаточно подтверждения лидера, который может выйти из строя до репликации. С `acks=all` лидер ждёт подтверждения от текущих синхронных реплик. Например, при факторе репликации 3 и `min.insync.replicas=2` запись с `acks=all` получит ошибку, если в ISR останется только одна реплика. Приложение должно обработать окончательную ошибку отправки, в том числе при асинхронной доставке. [Kafka producer configs](https://kafka.apache.org/41/configuration/producer-configs/#producerconfigs_acks)

Файловый appender, подключённый к корневому логгеру вместе с Kafka appender, пишет каждое принятое событие. Чтобы восстановить пропущенные записи из файла, нужен процесс, который дочитывает сохранённые данные и учитывает повторы.

Если успешный платёж обязательно должен оставить аудиторскую запись, между фиксацией платежа в БД и вызовом логгера процесс может завершиться. Один способ закрыть этот разрыв состоит в записи платежа и события outbox в одной транзакции БД. Отдельный отправитель повторяет публикацию неподтверждённых событий, а потребитель учитывает повтор по идентификатору события.

---

## Q42. (!) Что такое нативное структурированное логирование в Spring Boot 3.4 (`logging.structured.format`)?

`Spring Boot 3.4` встроил структурированное логирование прямо в фреймворк — без сторонних энкодеров вроде `LogstashEncoder` (см. Q10). Достаточно property:

```properties
logging.structured.format.console=ecs
logging.structured.format.file=ecs
```

Поддерживаемые форматы «из коробки»:

- `ecs` — Elastic Common Schema (для `Elasticsearch`/`ELK`).
- `logstash` — формат Logstash.
- `gelf` — Graylog Extended Log Format.

Свой формат подключается через интерфейс `StructuredLogFormatter` — реализация регистрируется по полному имени класса в том же property. Статические поля добавляются декларативно фиксированной строкой, а MDC-поля (`traceId`, `spanId` и т.п.) попадают в JSON автоматически:

```properties
logging.structured.ecs.service.name=orders
logging.structured.json.add.corpname=mycorp
```

При стандартной конфигурации Boot применяет выбранный формат к указанному приёмнику. Для записи в файл задайте также `logging.file.name` или `logging.file.path`. Если приложение определяет appenders в собственном XML, в них нужно подключить структурированный encoder или layout и передать соответствующий формат. Для собственного формата можно реализовать `StructuredLogFormatter`. [Руководство Spring Boot](https://docs.spring.io/spring-boot/reference/features/logging.html#features.logging.structured)

---

## See also

- [Стратегии логирования](../monitoring/logging-strategies-interview.md) — архитектурные решения: sampling, retention, централизованная агрегация, стоимость хранения логов
- [Метрики и трейсинг](../monitoring/metrics-tracing-interview.md) — `Prometheus`, `Micrometer`, `OpenTelemetry`: как метрики и трейсы дополняют логи
- [Observability](../monitoring/observability-interview.md) — три столпа наблюдаемости (логи, метрики, трейсы), `SLI`/`SLO`/`SLA`, `OpenTelemetry Collector`
- [Микросервисы](../architecture/microservices-interview.md) — паттерны, где structured logging и correlation ID критически важны для диагностики
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — `logback-spring.xml`, `spring.profiles`, `Logstash Logback Encoder`, `Actuator`
- [Elasticsearch](../databases/elasticsearch-interview.md) — хранение, индексирование и поиск по логам; mapping, ILM политики
- [Kubernetes](../devops/kubernetes-interview.md) — `stdout`/`stderr` стратегия в pod, Fluentd/Fluent Bit, агрегация логов в кластере

- [Embeddings](../ai-ml/embeddings-interview.md)
- [LLM Basics](../ai-ml/llm-basics-interview.md)
- [LLM Integration Patterns](../ai-ml/llm-integration-patterns-interview.md)
- [MLOps](../ai-ml/mlops-interview.md)
- [Model Serving](../ai-ml/model-serving-interview.md)
