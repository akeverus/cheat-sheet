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

> [!quiz-input]
> ```text
> Java 21. Приложение импортирует org.slf4j.Logger и зависит от slf4j-api 2.0.17. В разных сборках доступны logback-classic, log4j-slf4j2-impl с log4j-core или slf4j-jdk14. В каждой сборке подключён один провайдер.
> ```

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
    SLF4J --> |slf4j-api| BIND{Provider}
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

Код, который использует только API SLF4J, сохраняет свои импорты при смене провайдера. Конфигурацию, расширения и зависимости бэкенда нужно согласовать отдельно.

## Q2. Из каких частей состоит система журналирования `Log4j`?

> [!quiz-input]
> ```text
> Log4j Core. События одного класса нужно направить и в консоль, и в файл. Для каждого приёмника можно задать представление, часть событий исключается по маркеру. Какая роль у каждого компонента?
> ```

В Log4j Core логгер принимает вызов. Уровни и фильтры определяют, пройдёт ли событие дальше. Конкретный вывод зависит от appender. Схема показывает один путь, где appender использует layout для формирования представления.

```mermaid
flowchart LR
    LOGGER["Logger"] --> CONSOLE["Console appender"]
    LOGGER --> FILE["File appender с фильтром"]
    CONSOLE --> CONSOLE_LAYOUT["Свой PatternLayout"]
    FILE --> FILE_LAYOUT["Свой JsonLayout"]
    CONSOLE_LAYOUT --> STDOUT["stdout"]
    FILE_LAYOUT --> DISK["Файл"]
```

1. **`Logger`** принимает вызов и связывает его с именованной категорией, обычно FQCN класса. Настройки образуют иерархию. Например, уровень можно задать для пакета `com.example`.
2. **`Appender`** доставляет событие в своё назначение, например в консоль, файл, сеть или БД. Один логгер может направлять события в несколько appenders.
3. **`Layout`** в Log4j Core сериализует событие для конкретного appender. Например, консоль может использовать `PatternLayout`, а файл `JsonLayout`. В Logback сопоставимую роль при записи байтов выполняет `Encoder`, например `LogstashEncoder` для JSON.
4. **`Filter`** участвует в принятии решения по уровню, маркеру или другим атрибутам. Фильтр конкретного файлового appender может отсеять запись только из файлового маршрута. Отдельный аудит рассмотрен в Q21.

Layout нужен при выводе в выбранном представлении. Например, Log4j Core AsyncAppender передаёт события вложенным appenders и сам layout не использует. Фильтры в Log4j Core можно ставить на нескольких этапах. [AsyncAppender](https://logging.apache.org/log4j/2.x/manual/appenders/delegating.html#AsyncAppender).

## Q3. Что такое `Logger` и как его создать?

> [!quiz-input]
> ```text
> Класс com.example.service.UserService пользуется SLF4J. Конфигурация задаёт DEBUG для com.example.service и INFO для ROOT. Нужно получить именованный логгер для вызова из этого класса.
> ```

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

> [!quiz-input]
> ```text
> Logback Classic. Для одного потока событий нужны три маршрута: stdout, архивируемый файл и ограниченная очередь перед медленным приёмником.
> ```

`Appender` отвечает за то, **куда** уходит лог-запись (консоль, файл, сокет), тогда как `Encoder` решает, **как** она выглядит. Один логгер может писать сразу в несколько аппендеров. Основные типы:

| Appender | Назначение | Когда использовать |
|----------|-----------|-------------------|
| `ConsoleAppender` | stdout/stderr | Dev, контейнеры (Docker) |
| `FileAppender` | Один файл | Простые приложения |
| `RollingFileAppender` | Файлы с ротацией | Prod (по размеру или дате) |
| `AsyncAppender` | Обёртка, пишет асинхронно | Высокая нагрузка |
| `SocketAppender` Logback | Сериализованные события Logback по TCP | Совместимый принимающий компонент Logback |
| `LogstashTcpSocketAppender` | JSON по TCP с соответствующим encoder | Сетевой приёмник с согласованным форматом |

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

> [!quiz-input]
> ```text
> Logback Classic. Консольный вывод должен содержать уровень, сообщение и перевод строки. Для настройки доступны PatternLayout и PatternLayoutEncoder.
> ```

Это компонент, задающий **формат** строки лога. Терминология зависит от фреймворка: в `Log4j`/`Log4j2` он называется `Layout`, в Logback `PatternLayoutEncoder` применяет `PatternLayout` и кодирует текст в байты. Формат описывают шаблоном (pattern) из спецификаторов.

Основные спецификаторы `PatternLayout`:

| Спецификатор | Значение | Пример вывода |
|-------------|----------|---------------|
| `%d{ISO8601}` | Дата и время | `2026-04-11 14:30:00,123` |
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

Для Logback 1.5.34 с явной зоной UTC шаблон `%d{ISO8601,UTC} %level %msg%n` выдаёт строку `2026-04-11 14:30:00,123 INFO Order accepted` для события с указанным временем. `%n` завершает строку системным переводом строки.

## Q6. (!) Перечислите уровни журналирования и когда какой использовать?

> [!quiz-input]
> ```text
> В штатном режиме сервиса DEBUG и TRACE выключены.
> Каждое успешное создание заказа должно быть видно при пороге INFO.
> Временный сбой платёжного шлюза запускает повтор и должен быть виден
> оператору при пороге WARN. Окончательная недоступность шлюза означает,
> что операция завершилась неуспешно.
> Логирование настраивается через SLF4J, оповещения настраиваются отдельно.
> ```

Уровни задают **важность** записи и работают как порог: если у логгера выставлен `INFO`, всё, что ниже (`DEBUG`, `TRACE`), молча отбрасывается ещё до форматирования. Ключевой навык – выбрать правильный уровень: он определяет, попадёт ли запись в prod и какие события сможет увидеть отдельное правило оповещения. Уровни от наименее к наиболее критичному:

| Уровень | Когда использовать | Пример |
|---------|-------------------|--------|
| `TRACE` | Максимальная детализация, пошаговая отладка | Вход/выход из метода, значения переменных |
| `DEBUG` | Отладочная информация для разработки | Длительность вызова, код HTTP-ответа, диагностические счётчики |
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
            log.error("Payment failed: orderId={}", payment.getOrderId(), e);
            throw e;
        }
    }
}
```

**Рекомендации по уровням:**
- **`DEBUG` отключён в prod** -- иначе объём логов взрывается
- **`INFO`** -- основной рабочий уровень в prod; логировать бизнес-события, не технические детали
- **`WARN`** -- ситуации, которые можно переждать, но надо мониторить
- **`ERROR`** отмечает существенный сбой. Событие может не иметь исключения. При наличии исключения глубину вывода задаёт конфигурация. Алерт требует отдельного правила.

В примере метод является выбранной точкой записи отказа. Вызывающая сторона обрабатывает проброшенный сбой без повторной диагностической записи того же отказа.

## Q7. Какие существуют способы конфигурирования логирования?

> [!quiz-input]
> ```text
> Boot с Logback. В dev и prod нужны разные уровни одного пакета. Для одного логгера ещё нужны два приёмника с разными правилами вывода.
> ```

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

> [!quiz-input]
> ```text
> Java-библиотека вызывает только org.slf4j.Logger. Сервис A использует Logback, сервис B планирует Log4j 2. Библиотеки и сервисы выпускаются отдельно.
> ```

`SLF4J` — фасад (API) поверх реализаций логирования: код зависит только от абстракции, а конкретный бэкенд (`Logback`, `Log4j2`) подключается через classpath. Это та же идея, что `JDBC` для баз данных — единый интерфейс, сменный драйвер.

Зачем это нужно на практике: в реальном приложении десятки библиотек тянут разные логгеры. `SLF4J` через мосты (`jul-to-slf4j`, `log4j-over-slf4j`) сводит их все к одному бэкенду — и весь вывод идёт в единый формат через одну конфигурацию.

**Преимущества:**
1. **Независимость от реализации** -- можно переключить `Logback` на `Log4j2` без изменения кода
2. **Единый API для всех зависимостей** -- все библиотеки используют один фасад
3. **Параметризованные вызовы** -- экономия CPU при отключённом уровне

В обычном приложении с SLF4J 2 для Logback подключают `logback-classic`. Для Log4j 2 подключают `log4j-slf4j2-impl` и бэкенд `log4j-core` одной версии Log4j. Оставляют один провайдер SLF4J. В Spring Boot можно исключить `spring-boot-starter-logging` из всех путей зависимостей и добавить `spring-boot-starter-log4j2`.

`log4j-slf4j2-impl` направляет SLF4J в Log4j 2. `log4j-to-slf4j` направляет Log4j API в SLF4J. Одновременная установка обоих создаёт цикл. `jul-to-slf4j` переводит события JUL в SLF4J при установке соответствующего handler. [Подключение Log4j 2](https://logging.apache.org/log4j/2.x/manual/installation.html).

## Q9. (!) Что такое `MDC` и как его использовать?

> [!quiz-input]
> ```text
> Один worker последовательно обрабатывает запросы A и B. Внутри каждого запроса сообщения должны содержать его requestId. До входа на потоке уже может быть другой контекст.
> ```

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

> [!quiz-input]
> ```text
> В stdout есть записи заказов. Сборщику нужно сравнивать числовой orderId, фильтровать по traceId и группировать по имени сервиса, даже если формулировка сообщения поменяется.
> ```

Структурированное логирование — вывод логов в виде `JSON` с фиксированными именованными полями вместо плоской строки. Главная цель — машинная обработка: по полю `orderId=42` можно искать и агрегировать точно, тогда как в текстовой строке тот же `42` теряется среди прочих чисел и требует хрупких regex/grok-парсеров.

В контейнерах и Kubernetes это де-факто стандарт: приложение пишет JSON в stdout, агент (`Filebeat`, `Fluent Bit`) разбирает оболочку контейнера и декодирует прикладной JSON. Именованные поля не приходится восстанавливать регулярными выражениями.

**Обычный лог (текстовый):**
```
2026-04-11 14:30:00.123 INFO [http-nio-8080-exec-1] c.e.OrderService - Order processed: orderId=42 traceId=4bf92f3577b34da6a3ce929d0e0e4736 service=order-service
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
  "traceId": "4bf92f3577b34da6a3ce929d0e0e4736",
  "spanId": "00f067aa0ba902b7",
  "service": "order-service",
  "env": "prod"
}
```

**Настройка `Logback` с `LogstashEncoder`:**

Зависимость:
```groovy
implementation 'net.logstash.logback:logstash-logback-encoder:8.1'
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
                <fieldNames><logger>logger</logger></fieldNames>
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

Человекочитаемая строка и JSON выше иллюстрируют запись одной операции. В JSON показана проекция полей, которые здесь нужны для поиска. В конфигурации JSON-поля traceId и spanId появляются, когда источник контекста записал их в MDC.

## Q11. Как настроить ротацию лог-файлов (`RollingFileAppender`)?

> [!quiz-input]
> ```text
> Logback Classic, активный файл logs/app.log. Нужно отделять архивы по календарным дням, дробить большие дневные объёмы на части и удалять архивы старше 30 периодов с бюджетом 5 GB.
> ```

`RollingFileAppender` нужен, чтобы лог не разросся в один бесконечный файл и не забил диск. Он автоматически «прокатывает» (rolls over) лог в новый файл по времени и/или размеру, архивирует старые и удаляет самые древние по заданным лимитам. `SizeAndTimeBasedRollingPolicy` комбинирует оба триггера — новый файл и по дате, и при превышении размера.

```xml
<appender name="ROLLING" class="ch.qos.logback.core.rolling.RollingFileAppender">
    <file>logs/app.log</file>
    
    <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
        <!-- Новый файл каждый день -->
        <fileNamePattern>logs/app.%d{yyyy-MM-dd}.%i.log.gz</fileNamePattern>
        <!-- Целевой порог ротации части -->
        <maxFileSize>100MB</maxFileSize>
        <!-- Хранить 30 дней -->
        <maxHistory>30</maxHistory>
        <!-- Бюджет архивов при очистке -->
        <totalSizeCap>5GB</totalSizeCap>
    </rollingPolicy>
    
    <encoder>
        <pattern>%d{ISO8601} %-5level [%thread] %logger{36} - %msg%n</pattern>
    </encoder>
</appender>
```

**Ключевые параметры:**
- `maxFileSize` -- при достижении создаётся новый файл (индекс `%i`)
- `maxHistory` -- количество календарных периодов хранения. При дневном шаблоне несколько частей с разными %i относятся к одному дню
- `totalSizeCap` -- бюджет архивов при очистке. Активный файл и время до следующей очистки требуют отдельного запаса диска
- `.gz` в `fileNamePattern` -- автоматическое сжатие архивных файлов

## Q12. (!) Почему параметризованные вызовы логгера предпочтительнее конкатенации?

> [!quiz-input]
> ```java
> // SLF4J 2.0.17 с Logback Classic. DEBUG выключен.
> // id уже вычислен. describe(order) создаёт дорогое строковое описание.
> log.debug("Order " + id);
> log.debug("Order {}", id);
> log.debug("Details: {}", describe(order));
> log.atDebug().addArgument(() -> describe(order)).log("Details: {}");
> ```

Java вычисляет выражения аргументов до вызова метода. Поэтому конкатенация и прямой вызов `describe(order)` выполняются даже при отключённом DEBUG. В шаблоне с готовым объектом логгер может пропустить подстановку и преобразование объекта в строку, когда уровень отключён.

Для дорогого вычисления SLF4J 2.0.17 принимает `Supplier` через `addArgument`. Вызов `log("Details: {}", () -> describe(order))` не компилируется: перегрузки `log` принимают аргументы как `Object`, который не задаёт лямбде функциональный тип.

```java
void logDetails(org.slf4j.Logger log, Order order) {
    log.atDebug().addArgument(() -> describe(order)).log("Details: {}");
}

void logDetailsWithGuard(org.slf4j.Logger log, Order order) {
    if (log.isDebugEnabled()) {
        log.debug("Details: {}", describe(order));
    }
}
```

Это альтернативные реализации. Если DEBUG выключен, обе пропускают `describe`. При включённом уровне каждая вычисляет описание один раз на вызов. [LoggingEventBuilder](https://www.slf4j.org/apidocs/org/slf4j/spi/LoggingEventBuilder.html).

## Q13. Что такое асинхронный аппендер и когда его использовать?

> [!quiz-input]
> ```text
> Logback Classic 1.5.34. Queue size 1024, discardingThreshold=20, neverBlock=false, maxFlushTime=1000 мс. ROOT=INFO. Вложенный appender удерживает worker. Рассмотрите независимо попытку INFO и попытку ERROR при 20, 19 и 0 свободных местах. Другие потоки очередь в этот момент не меняют.
> ```

У Logback Classic вызывающий поток передаёт событие в ограниченную очередь `AsyncAppender`. Рабочий поток забирает события и вызывает вложенный аппендер. Пока очередь успевает освобождаться, задержка записи в файл почти не влияет на время вызова логгера.

```xml
<appender name="ASYNC" class="ch.qos.logback.classic.AsyncAppender">
    <queueSize>1024</queueSize>
    <discardingThreshold>20</discardingThreshold>
    <neverBlock>false</neverBlock>
    <maxFlushTime>1000</maxFlushTime>
    <appender-ref ref="FILE"/>
</appender>
<root level="INFO">
    <appender-ref ref="ASYNC"/>
</root>
```

Порог измеряется числом **свободных мест**. При 20 свободных местах событие INFO ещё может попасть в очередь. При 19 оно отбрасывается до постановки. Такое раннее отбрасывание распространяется на TRACE, DEBUG и INFO. WARN и ERROR проходят к операции постановки. Когда свободных мест нет, при показанной настройке вызывающий поток ждёт. При `neverBlock=true` он продолжает работу и может потерять даже ERROR.

`discardingThreshold=0` отключает раннее отбрасывание. Это помогает сохранить сообщения при кратком пике, если допустимо ожидание места. Длительное превышение скорости записи всё равно заполнит буфер. Аварийное завершение JVM уничтожит события, оставшиеся в памяти. Если запись аудита должна сохраниться вместе с заказом, один из вариантов состоит в записи события в таблицу в той же транзакции с последующей доставкой и обработкой повторов. [Очередь Logback](https://logback.qos.ch/xref/ch/qos/logback/core/AsyncAppenderBase.html), [уровни отбрасываемых событий](https://logback.qos.ch/xref/ch/qos/logback/classic/AsyncAppender.html).

При штатной остановке контекста `maxFlushTime=1000` задаёт ожидание рабочего потока до одной секунды. Если приёмник остаётся заблокированным, завершение в пределах этого ожидания не подтверждено. Нулевое значение ждёт окончания работы без срока. Аварийная остановка процесса этот путь обходит.

## Q14. (!) Как связать логи с распределённой трассировкой?

> [!quiz-input]
> ```text
> Boot 3.4.13, Micrometer Tracing и W3C. Заказы вызывают оплату через HTTP. Нужно найти записи обоих сервисов и восстановить отношение клиентского и серверного участков. Для независимой корреляции приложение может переносить свой X-Correlation-Id.
> ```

В трассе общий `traceId` и собственный `spanId` каждого участка. Например, исходящий HTTP-вызов сервиса заказов создаёт клиентский span. Принимающий сервис продолжает трассу своим серверным span. Если приложение пишет лог в активной области span, интеграция может передать его идентификаторы в MDC, откуда их берёт encoder.

```mermaid
graph LR
    A["Order: исходящий span S1"] -->|"traceparent: trace T, parent S1"| B["Payment: входящий span S2"]
    A --> LA["Лог: T / S1"]
    B --> LB["Лог: T / S2"]
    LA --> SEARCH["Поиск по traceId = T"]
    LB --> SEARCH
```

В Spring Boot 3.4.13 на обоих сервисах подключите `spring-boot-starter-actuator` и `io.micrometer:micrometer-tracing-bridge-brave`. Для примера используется W3C propagation на обеих сторонах. Чтобы отбирать все трассы в локальной проверке, задайте `management.tracing.sampling.probability=1.0`. Для отправки spans в хранилище задайте совместимый reporter и адрес приёмника. Выборка и передача заголовков сами по себе не сохраняют трассу.

```java
@Bean
RestTemplate paymentClient(RestTemplateBuilder builder) {
    return builder.build();
}
```

Boot настраивает этот builder для Observations. Вызывайте клиент внутри активного контекста. У клиента из `new RestTemplate()` такой настройки по умолчанию нет. Аналогично используют настроенные `RestClient.Builder` и `WebClient.Builder`.

В клиентском span S1 и серверном span S2 значения `traceId` одинаковы, `spanId` различаются. Запись до исходящего вызова обычно находится в другом активном span сервиса заказов. Отдельный `X-Correlation-Id` помогает искать связанные логи, а данные родителя и флаги tracer получает из `traceparent`. [Трассировка Spring Boot 3.4](https://docs.spring.io/spring-boot/3.4/reference/actuator/tracing.html), [W3C Trace Context](https://www.w3.org/TR/trace-context/#traceparent-header).

## Q15. Как не логировать чувствительные данные?

> [!quiz-input]
> ```text
> В событие могут попасть поля запроса, аргументы, MDC и причина исключения. Консоль и файл используют разные encoder. В тесте доступны синтетические маркеры для проверки каждого пути.
> ```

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

> [!quiz-input]
> ```text
> Два Java 21 приложения вызывают SLF4J 2. Одно использует Logback Classic, другое Log4j Core. Приёмник, admission и формат сравниваются на одном потоке входных событий.
> ```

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

> [!quiz-input]
> ```text
> Hibernate ORM 6.x в Boot. Приложению нужен INFO, org.hibernate задан WARN, а для org.hibernate.orm.jdbc.bind остался явный TRACE. Нужно прекратить подробную диагностику параметров.
> ```

Сторонние библиотеки (`Spring`, `Hibernate`, `Kafka`, `Hikari`) на уровне `DEBUG`/`INFO` создают основной шум в логах. Решение опирается на иерархию логгеров: поднимаем порог для корневого пакета библиотеки – и этот порог наследуют потомки без собственного уровня. Задаём уровень по имени пакета:

```xml
<!-- logback-spring.xml -->
<logger name="org.springframework" level="WARN"/>
<logger name="org.hibernate" level="WARN"/>
<logger name="com.zaxxer.hikari" level="WARN"/>
<logger name="org.apache.kafka" level="WARN"/>

<!-- SQL-запросы только в dev -->
<springProfile name="dev">
    <logger name="org.hibernate.SQL" level="DEBUG"/>
    <!-- Hibernate ORM 6.x, только для безопасных тестовых данных -->
    <logger name="org.hibernate.orm.jdbc.bind" level="TRACE"/>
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

Для Hibernate ORM 5.3 bind/extract-диагностика относится к `org.hibernate.type.descriptor.sql`. В ORM 6.x bind использует `org.hibernate.orm.jdbc.bind`. Уровень родителя не отменяет явный уровень дочернего логгера. Additivity отвечает за передачу уже допущенного события appenders предков. [Hibernate 5.3](https://docs.hibernate.org/orm/5.3/topical/html_single/logging/Logging.html), [Hibernate 6.5](https://docs.hibernate.org/orm/6.5/logging/logging.html).

## Q18. (!) Что такое `correlation id` и как его использовать в микросервисах?

> [!quiz-input]
> ```text
> WebFlux Boot 3.4.13. Оформление заказа проходит через HTTP и повторную доставку сообщения, которая может начать новый trace. Нужно искать все записи одной прикладной операции. Цепочка переключает scheduler.
> ```

`correlationId` обозначает прикладную операцию. Например, оформление заказа может продолжаться через повторное сообщение и новый trace. Идентификатор операции остаётся прежним. Повтор можно различить по отдельному идентификатору сообщения или номеру попытки.

В примере WebFlux сервис сам назначает ID на внешней границе. Между доверенными сервисами он передаётся в `X-Correlation-Id` и в метаданных сообщения. Входящие значения на доверенном маршруте проверяются по формату и длине. Для SLF4J 2 поле события называется `correlationId`. Grafana или Kibana ищут по тому же имени, если encoder и индекс сохранили поле.

```java
// На внешней границе WebFlux, без доверия к внешнему заголовку.
return chain.filter(exchange)
    .contextWrite(ctx -> ctx.put("correlationId", UUID.randomUUID().toString()));
```

```java
@Bean
WebClient inventoryClient(WebClient.Builder builder) {
    return builder.filter((request, next) -> Mono.deferContextual(ctx -> {
        String id = ctx.get("correlationId");
        ClientRequest outgoing = ClientRequest.from(request)
            .headers(headers -> headers.set("X-Correlation-Id", id))
            .build();
        log.atInfo().addKeyValue("correlationId", id).log("Inventory request");
        return next.exchange(outgoing);
    })).build();
}
```

Этот клиент обслуживает цепочки, для которых фильтр или обработчик сообщения уже установил ID. `deferContextual` читает значение подписки после переключений scheduler. Пример использует Boot 3.4.13 и Reactor 3.7.x. Стандартный LogstashEncoder 8.1 пишет пары SLF4J 2 в JSON. Тот же клиент может отдельно переносить трассу через настроенный Boot builder и tracing bridge (Q14). [Reactor Context](https://projectreactor.io/docs/core/release/reference/advanced-contextPropagation.html).

## Q19. Как логировать исключения правильно?

> [!quiz-input]
> ```java
> // SLF4J 2.0.17. e имеет тип PaymentGatewayException.
> // orderId безопасен для записи. Выбранный слой отвечает за исход отказа.
> log.error("Payment failed: orderId={}", orderId, e);
> log.error(e.getMessage());
> ```

Записывайте неожиданный сбой в точке обработки, где известны его последствия. Добавляйте разрешённые идентификаторы операции и передавайте `Throwable` отдельно. В SLF4J 2 `setCause` явно задаёт причину. В параметризованном вызове SLF4J последний `Throwable` обрабатывается отдельно от аргументов сообщения.

```java
try {
    service.process(orderId);
} catch (PaymentGatewayException e) {
    log.error("Payment failed: orderId={}", orderId, e);
    return PaymentResult.temporarilyUnavailable();
}
```

Бэкенд может вывести стек, имя исключения и цепочку причин, если их включает encoder или layout. В безопасном контуре проверьте также сообщения вложенных причин. Вызов `log.error(e.getMessage())` передаёт строку, стека у такого события нет.

Если слой переводит исключение в доменное, сохраните причину: `throw new OrderProcessingException("Payment unavailable", e)`. Запишите сбой на выбранной верхней границе. Локальная запись оправдана, когда этот слой сам отвечает за исход, а верхняя точка не дублирует тот же отказ.

## Q20. (!) Как интегрировать логи с `ELK`?

> [!quiz-input]
> ```text
> Kubernetes с CRI. Filebeat 9.2.3 читает файлы контейнеров. Приложение пишет одну JSON-строку на событие. Elasticsearch и Kibana версии 9.2.x. Поиск по полям должен работать и после декодирования оболочки runtime.
> ```

`ELK` (`Elasticsearch` + `Logstash` + `Kibana`) — классический стек централизованного логирования, где каждая буква отвечает за свой этап: `Logstash` принимает и обрабатывает логи, `Elasticsearch` хранит и индексирует их для полнотекстового поиска, `Kibana` даёт UI с поиском и дашбордами. На практике добавляют четвёртый компонент — лёгкий агент `Filebeat`, который собирает логи с хостов и отдаёт их дальше.

В этом примере приложение пишет одну строку JSON на событие. ELK также принимает текст: при необходимости Logstash выделяет поля с помощью grok или dissect.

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

**Прямой путь Filebeat 9.2.3 → Elasticsearch 9.2.x для CRI:**

```yaml
filebeat.inputs:
  - type: filestream
    id: orders-cri
    paths: ["/var/log/containers/orders-*.log"]
    prospector.scanner.symlinks: true
    parsers:
      - container:
          format: cri
          stream: all
      - ndjson:
          target: app
          add_error_key: true

setup.ilm.enabled: false
setup.template.name: "app-logs"
setup.template.pattern: "app-logs"
output.elasticsearch:
  hosts: ["https://elasticsearch:9200"]
  api_key: "${ES_API_KEY}"
  ssl.certificate_authorities: ["/etc/filebeat/certs/ca.crt"]
  index: "app-logs"
```

На узле агенту нужны ссылки из `/var/log/containers` и их целевые CRI-файлы в `/var/log/pods`. Parser `container` снимает оболочку, затем `ndjson` декодирует сообщение в `app`. Ключ Elasticsearch и CA подаются при развёртывании.

На чистом учебном кластере выполните настройку учётной записью с разрешениями на установку шаблона и создание потока. Агенту для публикации событий можно выдать отдельные учётные данные с соответствующими правами.

```sh
filebeat setup --index-management -c filebeat.yml
```

В Filebeat 9.2.3 встроенный шаблон включает `data_stream`. При первой установке загрузчик создаёт поток по имени шаблона. Здесь имя шаблона, его pattern и имя выхода совпадают. В Elasticsearch запрос `GET /_resolve/index/app-logs` должен показать `app-logs` в `data_streams`, а `GET /_data_stream/app-logs` позволяет проверить поток и его backing indices. Создание потока требует подходящего composable template с `data_stream`. При уже установленном шаблоне проверьте его содержимое и наличие потока отдельно.

```text
2026-04-11T14:30:00.123Z stdout F {"traceId":"t7","level":"INFO"}
```

В тестовом CRI-файле оставьте одну строку с `t7` и добавьте строки с другими ID до общего размера хотя бы 1024 байта. При стандартной длине fingerprint Filebeat 9.2.3 начинает читать файл после достижения этого размера. Запустите агент с этим конфигом и дождитесь индексации. Поиск `GET /app-logs/_search?q=app.traceId:t7` должен вернуть документ с `app.traceId="t7"` и `app.level="INFO"`. В Kibana для этого примера используйте data view `app-logs` и поле времени `@timestamp`. Срок хранения потока задайте отдельно, например через Data Stream Lifecycle. Отключение ILM в Filebeat оставляет тип цели зависимым от шаблона. Для обычных индексов нужен подходящий шаблон без `data_stream` и отключённая автоматическая установка встроенного шаблона. Если выбран путь через Logstash, настройте цель в его Elasticsearch output и сохраните единственную стадию декодирования прикладного JSON. [Загрузчик шаблона Filebeat 9.2.3](https://github.com/elastic/beats/blob/v9.2.3/libbeat/template/load.go#L95), [создание data stream](https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-indices-create-data-stream), [Data Stream Lifecycle](https://www.elastic.co/docs/manage-data/lifecycle/data-stream).

**Альтернативы ELK:**
- Grafana Loki с Grafana Alloy. Loki индексирует метки. Promtail достиг EOL. [Статус Promtail](https://grafana.com/docs/loki/latest/send-data/promtail/).
- `Splunk` -- enterprise решение
- Cloud-native: AWS CloudWatch, GCP Cloud Logging, Azure Monitor

Подробнее о `Elasticsearch` -- в [вопросах по Elasticsearch](../databases/elasticsearch-interview.md).

## Q21. Что такое `Markers` в `SLF4J`/`Logback` и когда их использовать?

> [!quiz-input]
> ```text
> Logback Classic. Аудиторское событие вызывают как log.info(AUDIT, "Order approved"). У логгера эффективный WARN. TurboFilter не настроены. На файловом appender настроен фильтр, пропускающий AUDIT.
> ```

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

При эффективном WARN вызов `log.info(AUDIT, ...)` отсекается до фильтра appender. Можно выделить логгер `audit.events` с уровнем INFO, `additivity=false` и ссылкой на `AUDIT_FILE`. Другой вариант в Logback состоит в настройке `MarkerFilter` как `TurboFilter` с ACCEPT для AUDIT и NEUTRAL при несовпадении, после чего нужен appender, который получает эти события. Маршрут в отдельный файл сам по себе не гарантирует долговременную сохранность.

## Q22. Как настроить уровни логирования по окружению (`dev`/`prod`)?

> [!quiz-input]
> ```text
> Spring Boot с Logback. В dev нужен DEBUG для com.example, в prod INFO. Во время инцидента оператор временно меняет уровень того же пакета через защищённый Actuator.
> ```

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

Для временного изменения используйте защищённый endpoint с включённым `loggers` и правами оператора. Перед POST запомните `configuredLevel` из GET. После диагностики отправьте прежнее значение, а для восстановления наследования отправьте пустой JSON-объект `{}`. Повторный GET показывает `configuredLevel` и `effectiveLevel` отдельно.

## Q23. Что такое `log sampling` и когда его применять?

> [!quiz-input]
> ```text
> Поток всех входных запросов сервиса за пять минут. Нужно сохранить диагностику примерно для 1% запросов, и для каждого выбранного запроса нужны все его этапы. Обязательные события записываются в отдельном потоке.
> ```

Выборка ограничивает объём однотипных диагностических сообщений. Сначала определите единицу отбора. Для разбора пути запроса удобно один раз принять решение по его идентификатору и сохранить его на все этапы обработки.

```java
// requestId создаётся на входе и передаётся на следующие этапы.
boolean sampled = Math.floorMod(requestId.hashCode(), 100) == 0;
if (sampled) {
    log.info("Request processed: type={}", requestType);
}
```

Один и тот же идентификатор всегда попадёт в ту же корзину. При равномерном распределении хешей в выборку войдёт примерно один процент запросов. Измеренная доля равна числу отобранных запросов среди всех входных запросов в том же окне. При отсутствии запросов доля не определена. Ноль при ненулевом знаменателе означает, что ни один наблюдавшийся запрос не отобран. При повторном использовании одного ID выборка может оказаться смещённой. Счётчик каждого сотого события даст другую картину: решение будет зависеть от порядка вызовов, и часть этапов одного запроса исчезнет.

Если команда обязалась сохранять каждое событие аудита, направьте его в отдельный канал до фильтра выборки. Маркер AUDIT в сообщении уровня INFO сам по себе такого исключения не создаёт. Сохранность при отказе приёмника требует отдельного механизма доставки (Q41).

## Q24. Как логировать в многопоточном и асинхронном коде?

> [!quiz-input]
> ```text
> SLF4J 2.0.17, Logback Classic 1.5.34 и один worker. Задача A передана с requestId=A, затем задача B приходит из пустого MDC. До выполнения у рабочего потока может быть собственная карта. Задача A может завершиться исключением.
> ```

В сервисе с SLF4J 2.0.17 и Logback Classic 1.5.34 поток, который выполняет задачу, имеет собственную карту MDC. Если запрос A передал работу в пул, простой вызов `runAsync(task, executor)` не связывает карту рабочего потока с запросом A. Снимок нужно получить при передаче задачи.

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

Проверка на одном worker: отправьте задачу из запроса A, затем задачу без ID. Снимок A видит только первая. Если она выбросит исключение, `finally` всё равно вернёт сохранённую карту исполнителя. При выполнении задачи в вызывающем потоке механизм сохраняет и его контекст.

## Q25. Что такое `Fluent API` в `Log4j2`?

> [!quiz-input]
> ```text
> Логгер имеет тип org.apache.logging.log4j.Logger. Для одной записи об отказе заказа нужно передать уровень, orderId и Throwable. В проекте доступен Log4j 2 LogBuilder.
> ```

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

> [!quiz-input]
> ```text
> Растёт объём логов. На batch сейчас пишется событие для каждой строки, а при отказе одного upstream одни и те же детали повторяются. Сквозной учёт отказов и обязательный аудит должны сохраниться.
> ```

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
private final RateLimiter logRateLimiter = RateLimiter.create(1.0);
if (logRateLimiter.tryAcquire()) {
    log.error("Connection failed: host={}", host, e);
}

// 5. Не логировать большие объекты
log.debug("Response: size={}, status={}", response.length(), response.getStatus());
// а не log.debug("Response: {}", response.getBody());
```

**Операционные метрики:** мониторить `ingestion lag` в системе сбора и стоимость хранения. Первыми под нож идут шумные `INFO`, а не `ERROR`.

В примере `RateLimiter` из Guava хранится один раз на компонент и ограничивает среднюю частоту детальных записей повторяющегося сбоя. Накопленные разрешения могут дать короткий всплеск. Отдельный счётчик увеличивается при каждом отказе, включая отфильтрованные. Не применяйте этот лимит к обязательному аудиту.

## Q27. Как интегрировать логи с метриками (`Micrometer`, `Prometheus`)?

> [!quiz-input]
> ```text
> Logback Classic, Micrometer LogbackMetrics 1.14.13, эффективный уровень INFO. Кроме фильтра binder, других TurboFilter нет. Ряд ERROR измеряется до фильтров appender и включает повторные вызовы ERROR. За пять минут нужны общая частота измеренных ERROR со всех экземпляров order-service и отдельно доля окончательно неуспешных платежей среди всех завершённых платежей сервиса за то же окно. Завершение каждого платежа учитывается один раз.
> ```

В Spring Boot с Actuator метрики событий Logback регистрирует интеграция с Micrometer. Чтобы Prometheus мог их читать, включите в зависимости `micrometer-registry-prometheus`, откройте endpoint для сборщика и настройте сбор с `/actuator/prometheus`. [Руководство Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/metrics.html#actuator.metrics.supported.logger)

```properties
management.endpoints.web.exposure.include=health,prometheus
management.metrics.tags.application=order-service
```

Если на endpoint опубликован счётчик `logback_events_total`, запрос покажет среднюю частоту учтённых binder вызовов ERROR в секунду за пять минут по всем экземплярам приложения:

```promql
sum(rate(logback_events_total{application="order-service",level="error"}[5m]))
```

Один сбой может породить несколько записей ERROR, например при повторных попытках. Для доли неуспешных платежей учитывайте исход каждой операции в точке её завершения. В метке оставьте ограниченный набор исходов, а идентификатор конкретного платежа сохраняйте в логе.

В `LogbackMetrics` 1.14.13 binder сам добавляет `TurboFilter`. Цепочка Logback останавливается на первом `ACCEPT` или `DENY`. Когда управление доходит до binder, тот проверяет наличие строки формата и сравнивает уровень вызова с эффективным уровнем логгера. Ответ binder равен `NEUTRAL`, поэтому последующие фильтры всё ещё могут изменить допуск.

В каждом из этих независимых прогонов сделайте один вызов `log.error(MARKER, "Payment attempt failed")` и измерьте дельту ряда и число событий у одного подключённого appender.

| Условия прогона | Дельта ряда ERROR | События у appender |
| --- | ---: | ---: |
| Уровень INFO, других фильтров нет | 1 | 1 |
| Уровень INFO, DENY в фильтре appender | 1 | 0 |
| Уровень INFO, DENY по маркеру сразу после binder | 1 | 0 |
| Уровень OFF, ACCEPT по маркеру сразу после binder | 0 | 1 |

При решающем фильтре перед binder вызов до него вообще не доходит. Счётчик измеряет попытки, прошедшие собственную проверку binder. Конечный допуск события и приём appender проверяются отдельно. [LogbackMetrics 1.14.13](https://github.com/micrometer-metrics/micrometer/blob/v1.14.13/micrometer-core/src/main/java/io/micrometer/core/instrument/binder/logging/LogbackMetrics.java), [порядок фильтров Logback](https://logback.qos.ch/manual/filters.html).

Для бизнес-доли за те же пять минут разделите число окончательно неуспешных платежей на число всех завершённых платежей сервиса в этом окне. Сначала суммируйте числитель и знаменатель по экземплярам, затем делите. Например, 8 неуспешных платежей из 200 завершённых дают 4%, даже если binder насчитал 29 вызовов ERROR. Повторы внутри платежа не добавляют завершений. Нулевой знаменатель означает отсутствие наблюдений для доли. Нулевой числитель при положительном знаменателе даёт 0%.

## Q28. Что такое `log aggregation` и зачем он нужен?

> [!quiz-input]
> ```text
> Order, Payment и Inventory развёрнуты в нескольких pod. Идентификатор запроса присутствует в событиях. Во время расследования источники могут перезапуститься. Нужен поиск по операциям и источникам из одной точки.
> ```

`Log aggregation` — централизованный сбор логов со всех узлов в одно хранилище с единым поиском. Нужен потому, что в [распределённой системе](../architecture/distributed-systems-interview.md) логи одного запроса размазаны по десяткам подов; ходить `ssh` по каждой машине и читать локальные файлы нереально, тем более что поды в Kubernetes эфемерны — упал под, и его логи исчезли вместе с ним. Конвейер один и тот же: агент собирает → транспорт обогащает → хранилище индексирует → UI ищет, а `traceId` сшивает записи одного запроса.

```mermaid
graph TB
    subgraph Kubernetes Cluster
        POD1["Pod: order-svc<br/>stdout JSON"] --> AGENT1["DaemonSet:<br/>Filebeat/Alloy"]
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
- **Агенты сбора:** `Filebeat`, `Fluentd`, `Grafana Alloy`, `Vector`
- **Транспорт/обогащение:** `Logstash`, `Fluentd`
- **Хранилище:** `Elasticsearch`, `Loki`, `Splunk`
- **UI:** `Kibana`, `Grafana`
- **Корреляция:** `traceId` / `correlation id` для связи записей одного запроса

Храните источник и согласованный идентификатор запроса. Для цепочки из нескольких traces полезен отдельный прикладной идентификатор операции (Q18).

## Q29. Как обеспечить консистентность формата логов в микросервисах?

> [!quiz-input]
> ```text
> Общие запросы для нескольких сервисов ожидают service, env, logger и level одного типа. traceId нужен для записи внутри активной трассы. Есть фоновые события. Сервисы обновляются независимо.
> ```

Зафиксируйте имена, типы, обязательность и смысл полей. Например, все сервисы пишут `@timestamp`, `level`, `logger`, `message`, `service`, `env`. Записи с активной трассой также содержат `traceId` и `spanId`. Для фонового события вне трассы эти поля отсутствуют. Версию схемы согласуют с владельцами запросов и индексных шаблонов.

В Spring Boot 3.4 с LogstashEncoder 8.1 общий JAR может содержать ресурс `company-logging/base.xml`. Ниже отдельная настройка сервиса. `springProperty` подставляет имя из активного `Environment`. Значения настроек в этом примере ограничены буквами, цифрами и дефисами.

```xml
<configuration>
    <springProperty name="SERVICE" source="spring.application.name" defaultValue="orders"/>
    <springProperty name="ENV" source="app.environment" defaultValue="dev"/>
    <include resource="company-logging/base.xml"/>
    <root level="INFO"><appender-ref ref="JSON"/></root>
</configuration>
```

```xml
<included>
    <appender name="JSON" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="net.logstash.logback.encoder.LogstashEncoder">
            <fieldNames>
                <logger>logger</logger>
                <version>[ignore]</version>
            </fieldNames>
            <includeMdcKeyName>traceId</includeMdcKeyName>
            <includeMdcKeyName>spanId</includeMdcKeyName>
            <customFields>{"service":"${SERVICE}","env":"${ENV}"}</customFields>
        </encoder>
    </appender>
</included>
```

Для `spring.application.name=order-service` и `app.environment=prod` проекции двух закодированных строк имеют вид:

```json
{"level":"INFO","logger":"orders.Worker","message":"Order accepted","traceId":"4bf92f3577b34da6a3ce929d0e0e4736","spanId":"00f067aa0ba902b7","service":"order-service","env":"prod"}
{"level":"INFO","logger":"orders.Worker","message":"Worker ready","service":"order-service","env":"prod"}
```

Encoder читает уже установленные MDC-значения. Если в том же JAR нужна конфигурация бинов, например фильтр прикладного ID, Boot 3 обнаруживает класс с `@AutoConfiguration` через `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` с полным именем класса на строке. Логирование инициализируется до такой автоконфигурации. XML должен работать самостоятельно. В CI разбирайте реальные строки целиком, проверяйте типы и условные поля. [LogstashEncoder](https://github.com/logfellow/logstash-logback-encoder/tree/logstash-logback-encoder-8.1#standard-fields), [Boot Auto-configuration Candidates](https://docs.spring.io/spring-boot/3.4/reference/features/developing-auto-configuration.html).

## Q30. Как логировать в реактивных стеках (`WebFlux`, `Project Reactor`)?

> [!quiz-input]
> ```text
> WebFlux и Reactor. Запросы A и B проходят по одному scheduler, а цепочка может переключать потоки. Запись должна получить ID именно текущей подписки. Часть существующего кода читает MDC.
> ```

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

> [!quiz-input]
> ```text
> Kubernetes, containerd/CRI, Fluent Bit 4.2.3 и Elasticsearch 9.2.x. Каждый узел хранит файлы контейнеров; stdout приложения содержит JSON-строки. Kibana должна видеть поля приложения и метаданные pod.
> ```

EFK объединяет Fluent Bit для сбора, Elasticsearch для индексации и Kibana для поиска. В Kubernetes агент обычно развёрнут как DaemonSet и читает файлы контейнеров на своём узле. Приложение пишет JSON-строки в stdout, например через encoder Q10.

```
[Java App] → stdout/stderr → [Fluent Bit DaemonSet] → [Elasticsearch] → [Kibana]
```

Пример для containerd/CRI, Fluent Bit 4.2.3 и Elasticsearch 9.2.x. DaemonSet монтирует `/var/log/containers` и `/var/log/pods` из узла с сохранением путей, сертификат CA в `/etc/fluent-bit/certs` и доступный на запись каталог состояния `/var/lib/fluent-bit`. Сервисному аккаунту требуются права на чтение нужных метаданных pod. Учётные данные ES приходят из Secret как `ES_USER` и `ES_PASSWORD`.

```ini
[SERVICE]
    Flush             5
    storage.path      /var/lib/fluent-bit/buffer

[INPUT]
    Name              tail
    Path              /var/log/containers/orders-*.log
    Tag               kube.*
    multiline.parser  cri
    DB                /var/lib/fluent-bit/tail.db
    storage.type      filesystem

[FILTER]
    Name              kubernetes
    Match             kube.*
    Kube_Tag_Prefix   kube.var.log.containers.
    Merge_Log         On
    Merge_Log_Key     app
    Keep_Log          Off

[OUTPUT]
    Name              es
    Match             kube.*
    Host              elasticsearch
    Port              9200
    Logstash_Format   On
    Logstash_Prefix   app-logs
    Suppress_Type_Name On
    HTTP_User         ${ES_USER}
    HTTP_Passwd       ${ES_PASSWORD}
    tls               On
    tls.verify        On
    tls.ca_file       /etc/fluent-bit/certs/ca.crt
```

В Elasticsearch установите шаблон для `app-logs-*` с согласованными типами, например `keyword` для `app.traceId`. В Kibana выберите data view `app-logs-*` с временем `@timestamp`. Пример поиска: `app.traceId: "4bf92f3577b34da6a3ce929d0e0e4736" AND app.level: "ERROR"`. Для узлов с контейнерной оболочкой Docker нужен соответствующий parser. Пиковая пропускная способность зависит от размеров событий, буферов, фильтров и скорости приёмника, поэтому сравнивайте агенты на одном наборе входов. [Fluent Bit Kubernetes](https://docs.fluentbit.io/manual/installation/downloads/kubernetes), [выход Elasticsearch](https://docs.fluentbit.io/manual/data-pipeline/outputs/elasticsearch).

## Q32. Как правильно использовать MDC в многопоточном коде с thread pools?

> [!quiz-input]
> ```text
> Spring, SLF4J 2 и Logback. @Async("orderExecutor") вызывается через прокси. Часть задач отправляется через CompletableFuture.runAsync(task) без второго аргумента. Декоратор зарегистрирован только в orderExecutor.
> ```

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

`CompletableFuture.runAsync(withMdc(task), executor)` использует указанный исполнитель. Перегрузка без executor использует стандартный исполнитель CompletableFuture, обычно common pool. Декоратор бина `orderExecutor` на него не распространяется. Очередь appender работает с уже созданным событием и не переносит контекст на поток прикладной задачи.

## Q33. Какие best practices по уровням логирования в production?

> [!quiz-input]
> ```text
> Production, Hibernate ORM 6.x. Неожиданный отказ требует расследования, а один ожидаемый отказ обрабатывается штатно. На короткое окно нужно больше деталей без тела запроса, заголовков и значений bind.
> ```

Уровни в prod — это баланс: слишком много (`DEBUG` включён) — перегрузка диска, Kibana и счёта за хранение; слишком мало — нечем расследовать инцидент. Базовая раскладка: `root=WARN`, ваш код на `INFO`, шумные библиотеки на `WARN`, SQL и `DEBUG` выключены. Плюс типичные ошибки выбора уровня (ожидаемая ситуация под `ERROR`, дорогая конкатенация в `DEBUG`) и динамическая смена уровня через Actuator — чтобы поднять `DEBUG` на время инцидента без редеплоя.

**Эталонная таблица:**

| Уровень | Когда использовать | Пример |
|---------|-------------------|--------|
| `ERROR` | Необработанная ошибка, требует вмешательства | Exception в бизнес-логике, недоступен DB |
| `WARN` | Ожидаемая проблема, система деградирует | Retry #3, circuit breaker open, SLA на грани |
| `INFO` | Ключевые бизнес-события | Заказ создан, платёж подтверждён, сервис запущен |
| `DEBUG` | Техническая отладка (off в prod) | Имя операции, код ответа, длительность, размер |
| `TRACE` | Детальный flow (off всегда в prod) | Выбор этапа обработки на тестовых данных |

**Конфигурация по окружениям:**
```yaml
# application-prod.yml
logging:
  level:
    root: WARN
    com.company.app: INFO
    com.company.app.security: WARN
    org.springframework: WARN
    org.hibernate.SQL: OFF
    org.hibernate.orm.jdbc.bind: OFF

# application-dev.yml
logging:
  level:
    root: INFO
    com.company.app: DEBUG
    org.hibernate.SQL: DEBUG
    org.hibernate.orm.jdbc.bind: TRACE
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
log.debug("Response metadata: " + describeResponse(status, size));

// ХОРОШО: параметры из разрешённого набора
log.debug("Response metadata: status={}, bytes={}", status, size);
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

YAML рассчитан на Hibernate 6.x. Для Hibernate 5.3 используйте `org.hibernate.type.descriptor.sql` согласно Q17. TRACE для bind-параметров допустим на безопасных тестовых данных. В production даже временный DEBUG использует отобранные метаданные. После окна расследования верните прежнее явное значение или наследуемый уровень по Q22.

## Q34. (!) Чем Log4j2 async loggers отличаются от Logback AsyncAppender?

> [!quiz-input]
> ```text
> Сравните Log4j 2 async logger и Logback AsyncAppender на одинаковом медленном файле. Оба paths ограничены памятью. За короткий всплеск очередь может заполниться, а после него приёмник должен дочитать накопленное.
> ```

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

```mermaid
flowchart LR
    A["Поток приложения Log4j 2"] --> B["Disruptor: async logger"]
    B --> C["Appender"]
    D["Поток приложения Logback"] --> E["Очередь AsyncAppender"]
    E --> F["Вложенный appender"]
```

Для осмысленного сравнения используйте один тип приёмника и одинаковый формат. На полной очереди отдельно проверяйте ожидание, синхронный маршрут или потерю согласно политике каждого бэкенда. У Logback раннее отбрасывание Q13 может начаться до заполнения.

## Q35. Как работает Spring Boot Logging Auto-configuration?

> [!quiz-input]
> ```text
> Boot 3.4.13 с Logback. На classpath есть logback.xml и logback-spring.xml с разными console patterns. В Environment активен профиль prod, задан logging.level.com.example, logging.config отсутствует.
> ```

В Boot 3.4.13 логирование запускается до создания `ApplicationContext`. На `ApplicationStartingEvent` listener выбирает `LoggingSystem` и подготавливает бэкенд. К `ApplicationEnvironmentPreparedEvent` конфигурационные данные и активные профили уже доступны через `Environment`.

```mermaid
flowchart TD
    A["ApplicationStartingEvent: выбор LoggingSystem"] --> E["ApplicationEnvironmentPreparedEvent: профили доступны"]
    E --> C{"Задан logging.config?"}
    C -->|Да| D["Явно указанный файл"]
    C -->|Нет| S{"Есть стандартный файл Logback?"}
    S -->|Да| F["Обычная конфигурация Logback"]
    S -->|Нет| P{"Есть файл с суффиксом -spring?"}
    P -->|Да| G["Spring-конфигурация с активными профилями"]
    P -->|Нет| H["Дефолты Boot"]
    D --> L["Уровни logging.level"]
    F --> L
    G --> L
    H --> L
```

При явном `logging.config` конвенции поиска обходятся. Иначе Boot сначала учитывает обычную конфигурацию Logback. Если она уже применена и нет отдельного `LogFile`, Boot переинициализирует её. Только при отсутствии обычного файла Boot ищет вариант `-spring`. Если оба файла на classpath, сам по себе суффикс `-spring` не даёт приоритета. Используйте единственный `logback-spring.xml`, когда нужны `springProfile` или `springProperty`. [AbstractLoggingSystem 3.4.13](https://github.com/spring-projects/spring-boot/blob/v3.4.13/spring-boot-project/spring-boot/src/main/java/org/springframework/boot/logging/AbstractLoggingSystem.java), [LoggingApplicationListener 3.4.13](https://github.com/spring-projects/spring-boot/blob/v3.4.13/spring-boot-project/spring-boot/src/main/java/org/springframework/boot/context/logging/LoggingApplicationListener.java).

`logging.level.*` меняет уровни указанных логгеров. `logging.file.*`, `logging.pattern.*`, `logging.charset.*` и `logging.structured.format.*` задают значения для стандартных конфигураций и для кастомных компонентов, которые явно используют соответствующие свойства. Они не переписывают произвольный appender.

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

## Q36. Что такое ECS Layout и зачем он нужен?

> [!quiz-input]
> ```text
> В Elasticsearch требуется поиск по log.level и service.name сразу по нескольким приложениям. В одном событии есть активная трасса, второе создано при старте вне трассы. ECS encoder и хранилище трасс настраиваются отдельно.
> ```

ECS определяет имена и смысл полей, например `log.level`, `service.name` и `trace.id`. Для Logback ниже выбран `co.elastic.logging:logback-ecs-encoder:1.6.0`. Пример запускается с Logback 1.5.34. Дополнительные MDC-поля появляются под своими именами, поэтому для ECS имя задаёт инструментирование или явно согласованное преобразование на входе.

```xml
<configuration>
    <appender name="ECS" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="co.elastic.logging.logback.EcsEncoder">
            <serviceName>order-service</serviceName>
            <serviceVersion>1.2.3</serviceVersion>
            <serviceEnvironment>prod</serviceEnvironment>
            <includeOrigin>false</includeOrigin>
        </encoder>
    </appender>
    <root level="INFO"><appender-ref ref="ECS"/></root>
</configuration>
```

Проекции выходных документов для записи с MDC `trace.id` и записи без трассы:

```json
{"log.level":"INFO","log.logger":"orders.Worker","message":"Order accepted","service.name":"order-service","trace.id":"4bf92f3577b34da6a3ce929d0e0e4736"}
{"log.level":"INFO","log.logger":"orders.Worker","message":"Worker ready","service.name":"order-service"}
```

Если Micrometer отдаёт ключ `traceId`, согласуйте преобразование `traceId` → `trace.id` отдельно. Аналогично для `spanId` и `span.id`. В примере ключ с точкой уже установлен источником. Автоматическое сопоставление в Elastic требует индексированного лога с нужным mapping, сохранённой трассы с тем же ID и доступных представлений. При unsampled trace поиск по логам ещё возможен, даже если соответствующего span в хранилище нет. [Elastic APM log correlation](https://www.elastic.co/docs/reference/apm/agents/java/logs).

## Q37. Как тестировать логирование с MemoryAppender в unit-тестах?

> [!quiz-input]
> ```text
> Java 21, Logback Classic. Тест должен проверить одну запись на уровне INFO. Дополнительно есть требование, чтобы синтетический маркер чувствительного поля отсутствовал в реальном выводе. У класса до теста может быть унаследованный уровень.
> ```

Логи – такая же часть поведения, как возвращаемое значение, и их стоит проверять тестами: что критичное событие залогировано на нужном уровне (Q33) и что чувствительные данные туда **не** попали (Q15). Приём – подцепить к логгеру in-memory аппендер (`MemoryAppender` на базе `ListAppender`), который копит события в список, и затем ассертить их содержимое. В unit-тесте проверяйте свойства события. Для свойств закодированного вывода нужна отдельная проверка с активной конфигурацией.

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

        assertThat(memoryAppender.list.stream()
            .filter(event -> event.getFormattedMessage().contains("Payment processed"))
            .toList())
            .singleElement()
            .satisfies(event -> assertThat(event.getLevel()).isEqualTo(Level.INFO));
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

**Проверка реального вывода.** `ListAppender` проверяет объект события. Для теста JSON включите ту же конфигурацию encoder и те же правила фильтрации полей, что в проверяемом окружении. Например, тестовый профиль Boot 3.4.13 активирует ConsoleAppender с LogstashEncoder 8.1 из Q29 и пишет в stdout. Синтетический маркер подставьте в проверяемое чувствительное входное поле.

```java
@SpringBootTest
@ActiveProfiles("json-test")
@ExtendWith(OutputCaptureExtension.class)
class OrderServiceIntegrationLoggingTest {
    @Autowired OrderService orderService;
    private final ObjectMapper json = new ObjectMapper();

    @Test
    void emitsOneSafeOrderEvent(CapturedOutput output) throws Exception {
        String testSecret = "synthetic-sensitive-227";
        orderService.createOrder(new OrderRequest("order-fixture-17", testSecret));

        List<JsonNode> matching = new ArrayList<>();
        for (String line : output.getOut().lines().toList()) {
            if (line.stripLeading().startsWith("{")) {
                JsonNode event = json.readTree(line);
                if ("order-fixture-17".equals(event.path("orderId").asText())) {
                    matching.add(event);
                }
            }
        }
        assertThat(matching).hasSize(1);
        JsonNode event = matching.getFirst();
        assertThat(event.path("level").asText()).isEqualTo("INFO");
        assertThat(event.path("message").asText()).isEqualTo("Order created");
        assertThat(event.toString()).doesNotContain(testSecret);
        assertThat(output.getAll()).doesNotContain(testSecret);
    }
}
```

Фикстура Java 21 предполагает, что сервис добавляет `orderId` в событие как отдельное поле. Профиль включает синхронный console appender. Асинхронному выводу перед проверкой нужен наблюдаемый сигнал записи. Аналогичный тест ветки отказа подставляет отдельные маркеры в MDC, дополнительные поля и причину исключения, если эти каналы участвуют в записи. При нескольких приёмниках проверяйте каждый фактически закодированный выход. В unit-тесте `getLevel()` может вернуть `null`: его восстановление возвращает наследование. [ListAppender](https://logback.qos.ch/apidocs/ch.qos.logback.core/ch/qos/logback/core/read/ListAppender.html), [OutputCaptureExtension](https://docs.spring.io/spring-boot/3.4/api/java/org/springframework/boot/test/system/OutputCaptureExtension.html).

## Q38. Как использовать StructuredArguments для обогащения JSON-логов?

> [!quiz-input]
> ```java
> // Java 21. LogstashEncoder 8.1 со стандартными провайдерами; INFO включён.
> // value(...) и keyValue(...) из StructuredArguments, append(...) из Markers.
> log.info("Order {}", value("orderId", 12345));
> log.info("Order {}", keyValue("orderId", 12345));
> log.info(append("orderId", 12345), "Order created");
> // Сравните JSON-поле orderId и строку message для каждого вызова.
> ```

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

> [!quiz-input]
> ```text
> Log4j Core обслуживает интенсивный поток. Сравниваются одинаковые layout, appender и нагрузка. В одном вызове два готовых String, в другом вызов order.toJson() стоит в аргументе логгера.
> ```

При интенсивной записи логов временные объекты могут увеличить нагрузку на GC. В установившемся режиме Log4j Core переиспользует объекты через `ThreadLocal`, а совместимый layout может кодировать событие прямо в буфер appender. Эффект зависит от всей цепочки, включая код вызывающей стороны.

```java
// userId и orderId уже существуют и имеют тип String.
logger.info("User {} placed order {}", userId, orderId);
```

В Log4j API есть перегрузка для двух аргументов, поэтому этот вызов сам по себе не требует массива varargs. Если вместо готового идентификатора передать `order.toJson()`, сериализация выполнится до входа в логгер. Переиспользование буфера внутри Log4j эту работу не устраняет.

Для отдельного JVM-процесса параметры задают на старте, например `-Dlog4j2.enableThreadlocals=true -Dlog4j2.garbagefreeThreadContextMap=true`. В servlet-контейнере учитывают жизненный цикл приложения: поток контейнера может удерживать объекты старого загрузчика классов после повторного развёртывания. Поэтому в web-app mode переиспользование через thread-local по умолчанию отключено.

Чтобы оценить выигрыш, сравните профили аллокаций на одинаковой нагрузке после прогрева. Сохраните тот же layout, набор полей и приёмник. Для RollingFileAppender отдельно измерьте интервал ротации: у архивирования другой профиль аллокаций. [Руководство Log4j по garbage-free logging](https://logging.apache.org/log4j/2.x/manual/garbagefree.html)

## Q40. Как настроить Graylog / GELF для приёма логов из Java?

> [!quiz-input]
> ```text
> Java с logback-gelf 6.0.1. На Graylog доступен GELF UDP input на 12201. Нужно согласовать транспорт и проверить обязательные поля и время события. Перед сетевым appender есть очередь в памяти.
> ```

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

    <encoder class="de.siegmar.logbackgelf.GelfEncoder">
        <includeRawMessage>false</includeRawMessage>
        <includeLevelName>true</includeLevelName>
        <includeMdcData>false</includeMdcData>
        <staticField>service:${APP_NAME:-orders}</staticField>
    </encoder>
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

UDP подходит для потока, где допустимы потери датаграмм. TCP уменьшает потери на транспортном участке при работающем соединении. Он не подтверждает успешную индексацию. При `neverBlock=true` полная очередь перед любым транспортом может потерять событие. Аварийное завершение также уничтожает очередь в памяти. Для чувствительных данных ограничьте поля ещё до encoder. [logback-gelf 6.0.1](https://repo.maven.apache.org/maven2/de/siegmar/logback-gelf/6.0.1/logback-gelf-6.0.1-sources.jar).

## Q41. Что такое Log Appender для Kafka и когда его применять?

> [!quiz-input]
> ```text
> Индексация и аналитика читают один топик в независимых группах. RF=3, min.insync.replicas=2, producer acks=all. Рассмотрите сбой отправки и восстановление отстающего потребителя в пределах retention.
> ```

Kafka appender публикует событие в топик. Группа индексации и группа аналитики могут читать один поток независимо. Отставший потребитель догонит поток, пока нужные записи хранятся на брокере.

```mermaid
graph LR
    APP[Java application] --> TOPIC[Kafka topic]
    TOPIC --> INDEX[Search indexer]
    TOPIC --> ANALYTICS[Analytics consumer]
```

Предположим, producer отправил запись и сразу потерял соединение. При `acks=0` он не ждёт ответа брокера. С `acks=1` достаточно подтверждения лидера, который может выйти из строя до репликации. С `acks=all` лидер ждёт подтверждения от текущих синхронных реплик. Например, при факторе репликации 3 и `min.insync.replicas=2` запись с `acks=all` получит ошибку, если в ISR останется только одна реплика. В Log4j 2 Kafka Appender `syncSend=true` ждёт результата отправки в пределах настроек. При исчерпании времени ожидания appender получает ошибку, а её видимость для вызывающего кода зависит от `ignoreExceptions` и окружающих appenders. При `syncSend=false` финальный сбой видит callback транспорта и фиксирует через Status Logger. Успешный возврат из вызова логирования не подтверждает публикацию. Настройте отдельное наблюдение за ошибками транспорта и исключите записи Kafka-клиента из маршрута в тот же Kafka appender. [Kafka producer configs](https://kafka.apache.org/41/configuration/producer-configs/#producerconfigs_acks)

В Log4j Core 2.25.3 `LoggerConfig` вызывает appenders последовательно. Рассмотрим принятый логгером вызов и синхронный `KafkaAppender`, который первым получает событие и завершает ожидание с ошибкой тайм-аута. Файловый appender подключён к тому же `LoggerConfig`, его фильтры пропускают событие и запись файла исправна.

- При `ignoreExceptions=true` у Kafka appender ошибка обрабатывается внутри маршрута логирования. Цикл доходит до файла, и тот записывает событие.
- При `ignoreExceptions=false` проброшенное исключение прерывает этот цикл. Файл, следующий за Kafka, не вызывается.
- Если файл в этом прогоне успешно отработал первым, последующий сбой Kafka не отменяет файловый вывод. При асинхронной отправке поздний сбой Kafka обрабатывается callback уже после передачи отправки producer и сам по себе не прерывает обход appenders.

Проверьте фактический порядок вызовов и настройки на своей конфигурации. Для восстановления из файла нужен процесс, который дочитывает сохранённые события и учитывает повторы. Ошибка ожидания подтверждения может оставить неопределённость о записи в Kafka, поэтому при восстановлении та же запись может встретиться в обоих источниках. [KafkaManager 2.25.3](https://github.com/apache/logging-log4j2/blob/rel/2.25.3/log4j-core/src/main/java/org/apache/logging/log4j/core/appender/mom/kafka/KafkaManager.java), [LoggerConfig 2.25.3](https://github.com/apache/logging-log4j2/blob/rel/2.25.3/log4j-core/src/main/java/org/apache/logging/log4j/core/config/LoggerConfig.java), [AppenderControl 2.25.3](https://github.com/apache/logging-log4j2/blob/rel/2.25.3/log4j-core/src/main/java/org/apache/logging/log4j/core/config/AppenderControl.java).

Если успешный платёж обязательно должен оставить аудиторскую запись, между фиксацией платежа в БД и вызовом логгера процесс может завершиться. Один способ закрыть этот разрыв состоит в записи платежа и события outbox в одной транзакции БД. Отдельный отправитель повторяет публикацию неподтверждённых событий, а потребитель учитывает повтор по идентификатору события.

---

[Log4j Kafka Appender](https://logging.apache.org/log4j/2.x/manual/appenders/message-queue.html#KafkaAppender).

## Q42. (!) Что такое нативное структурированное логирование в Spring Boot 3.4 (`logging.structured.format`)?

> [!quiz-input]
> ```text
> Spring Boot 3.4.13 со стандартной настройкой Logback. Нужен ECS в консоли и файле. Изначально путь файла не задан. Рассмотрите отдельно вариант со своим XML.
> ```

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

Свойство `logging.structured.json.add.corpname=mycorp` в примере дописывает строковое поле `"corpname":"mycorp"` в JSON стандартного форматтера. Для ECS имя сервиса берётся из отдельного свойства `logging.structured.ecs.service.name`. MDC добавляется под исходными именами; для `trace.id` вместо `traceId` настройте переименование или соответствующий источник.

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
