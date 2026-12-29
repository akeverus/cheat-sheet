---
title: "Вопросы на собеседовании: Стратегии логирования"
description: "Комплексное руководство по вопросам собеседования на тему стратегий логирования для Senior Java Developer."
tags:
  - interview
  - monitoring
  - logging-strategies-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Стратегии логирования"
  - "Logging strategies interview"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Стратегии логирования

Комплексное руководство по вопросам собеседования на тему стратегий логирования для `Senior Java Developer`.

## Полезные ссылки

### Официальная документация

- [SLF4J](https://www.slf4j.org/)
- [Logback Documentation](https://logback.qos.ch/documentation.html)
- [Spring Boot Logging Reference](https://docs.spring.io/spring-boot/reference/features/logging.html)
- [Logstash Logback Encoder](https://github.com/logfellow/logstash-logback-encoder)
- [OpenTelemetry Java](https://opentelemetry.io/docs/languages/java/)
- [Очередь Logback](https://logback.qos.ch/manual/appenders.html#AsyncAppender)
- [Контекст Reactor и MDC](https://projectreactor.io/docs/core/release/reference/faq.html#faq.mdc)
- [Корреляция в Spring Boot](https://docs.spring.io/spring-boot/reference/actuator/tracing.html)
- [Уровни через Actuator](https://docs.spring.io/spring-boot/api/rest/actuator/loggers.html)
- [Сбор в Kubernetes](https://kubernetes.io/docs/concepts/cluster-administration/logging/)
- [Хранение в Loki](https://grafana.com/docs/loki/latest/operations/storage/retention/)
- [Introduction to Java Logging](https://www.baeldung.com/java-logging-intro) — обзор фреймворков логирования в Java
- [Send the Logs of a Java App to the Elastic Stack (ELK)](https://www.baeldung.com/java-application-logs-to-elastic-stack) — отправка логов в ELK
- [Structured Logging in Spring Boot](https://www.baeldung.com/spring-boot-structured-logging) — структурированные логи в Spring Boot
- [An Introduction to ELK Stack](https://www.baeldung.com/ops/elk) — введение в ELK Stack

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [Роль документа в связке interview](#роль-документа-в-связке-interview)
- [See also](#see-also)

**Основы стратегий логирования**
- [Q1. (!) Что такое стратегия логирования и из чего она состоит?](#q1--что-такое-стратегия-логирования-и-из-чего-она-состоит)
- [Q2. Как выбрать уровни логирования по окружению (dev vs prod)?](#q2-как-выбрать-уровни-логирования-по-окружению-dev-vs-prod)
- [Q19. Как настроить логирование по компонентам (пакетам)?](#q19-как-настроить-логирование-по-компонентам-пакетам)
- [Q25. (!) Как выбрать стратегию логирования для нового микросервиса?](#q25--как-выбрать-стратегию-логирования-для-нового-микросервиса)

**Структурированное логирование и формат**
- [Q3. (!) Что такое структурированное логирование (JSON) и когда его применять?](#q3--что-такое-структурированное-логирование-json-и-когда-его-применять)
- [Q11. Как обеспечить консистентность формата логов в микросервисах?](#q11-как-обеспечить-консистентность-формата-логов-в-микросервисах)
- [Q17. Как логировать исключения правильно (stack trace, контекст)?](#q17-как-логировать-исключения-правильно-stack-trace-контекст)
- [Q18. Что такое Markers в SLF4J/Logback и когда их использовать?](#q18-что-такое-markers-в-slf4jlogback-и-когда-их-использовать)
- [Q26. Что такое структурированное логирование и зачем JSON?](#q26-что-такое-структурированное-логирование-и-зачем-json)

**Correlation ID и трассировка**
- [Q5. (!) Что такое correlation id и как его использовать в микросервисах?](#q5--что-такое-correlation-id-и-как-его-использовать-в-микросервисах)
- [Q6. Как связать логи с распределённой трассировкой (traceId, spanId)?](#q6-как-связать-логи-с-распределённой-трассировкой-traceid-spanid)
- [Q7. (!) Что такое MDC и как его применять в многопоточном коде?](#q7--что-такое-mdc-и-как-его-применять-в-многопоточном-коде)
- [Q29. Что такое correlation ID и зачем он в логах?](#q29-что-такое-correlation-id-и-зачем-он-в-логах)
- [Q30. Как связать логи с метриками и трейсами для расследования?](#q30-как-связать-логи-с-метриками-и-трейсами-для-расследования)

**Ротация, хранение и агрегация**
- [Q4. Как организовать ротацию и хранение лог-файлов?](#q4-как-организовать-ротацию-и-хранение-лог-файлов)
- [Q12. (!) Что такое log aggregation и зачем он нужен?](#q12--что-такое-log-aggregation-и-зачем-он-нужен)
- [Q13. (!) Как интегрировать логи с ELK (Elasticsearch, Logstash, Kibana)?](#q13--как-интегрировать-логи-с-elk-elasticsearch-logstash-kibana)
- [Q16. Что такое retention политика для логов и как её задать?](#q16-что-такое-retention-политика-для-логов-и-как-её-задать)
- [Q24. Что такое централизованное логирование и какие риски?](#q24-что-такое-централизованное-логирование-и-какие-риски)
- [Q27. Как организовать ротацию и хранение логов?](#q27-как-организовать-ротацию-и-хранение-логов)

**Безопасность и оптимизация**
- [Q8. Как не логировать чувствительные данные (пароли, токены)?](#q8-как-не-логировать-чувствительные-данные-пароли-токены)
- [Q9. Что такое log sampling и когда его применять?](#q9-что-такое-log-sampling-и-когда-его-применять)
- [Q10. Как уменьшить объём логов от сторонних библиотек?](#q10-как-уменьшить-объём-логов-от-сторонних-библиотек)
- [Q20. Как не раздувать логи при высокой нагрузке?](#q20-как-не-раздувать-логи-при-высокой-нагрузке)
- [Q28. Как не логировать чувствительные данные (PII, пароли)?](#q28-как-не-логировать-чувствительные-данные-pii-пароли)

**Асинхронность, реактивность и интеграция**
- [Q14. Что такое асинхронный аппендер и когда его использовать?](#q14-что-такое-асинхронный-аппендер-и-когда-его-использовать)
- [Q15. Как логировать в реактивных стеках (WebFlux, Project Reactor)?](#q15-как-логировать-в-реактивных-стеках-webflux-project-reactor)
- [Q21. Что такое audit log и чем он отличается от application log?](#q21-что-такое-audit-log-и-чем-он-отличается-от-application-log)
- [Q22. Как логировать в многопоточном и асинхронном коде?](#q22-как-логировать-в-многопоточном-и-асинхронном-коде)
- [Q23. Как интегрировать логи с метриками (Micrometer, Prometheus)?](#q23-как-интегрировать-логи-с-метриками-micrometer-prometheus)

**Kubernetes, Loki и продвинутые темы**
- [Q31. Как собирать логи в Kubernetes с Fluentd / Fluent Bit?](#q31-как-собирать-логи-в-kubernetes-с-fluentd--fluent-bit)
- [Q32. Что такое Grafana Loki и чем он отличается от ELK?](#q32-что-такое-grafana-loki-и-чем-он-отличается-от-elk)
- [Q33. Как динамически менять уровень логирования без рестарта (Actuator, JMX)?](#q33-как-динамически-менять-уровень-логирования-без-рестарта-actuator-jmx)
- [Q34. Как реализовать rate-limiting логов при шторме ошибок?](#q34-как-реализовать-rate-limiting-логов-при-шторме-ошибок)
- [Q35. Как связать distributed tracing с логами через traceId в OpenTelemetry?](#q35-как-связать-distributed-tracing-с-логами-через-traceid-в-opentelemetry)
- [Q36. Как логировать производительность (performance logging) без деградации?](#q36-как-логировать-производительность-performance-logging-без-деградации)
- [Q37. Как соблюдать GDPR при логировании (PII, маскирование, аудит)?](#q37-как-соблюдать-gdpr-при-логировании-pii-маскирование-аудит)
- [Q38. Как тестировать стратегию логирования в Spring Boot?](#q38-как-тестировать-стратегию-логирования-в-spring-boot)

## Роль документа в связке interview

Этот файл фокусируется на стратегии: как выбирать формат логов, политику хранения, sampling, безопасность и стоимость.
Для инструментальных вопросов и быстрых «как настроить» используйте [файл по логированию](../logging/logging-interview.md).
Для связи логов с метриками и трейсами смотрите [Метрики и трейсинг](metrics-tracing-interview.md) и [Observability](observability-interview.md).

## Как отвечать на вопросы про logging strategy

Хороший ответ обычно состоит из трёх частей: **когда применять**, **какой trade-off**, **как проверять в проде**.
Для проверки называйте конкретику: p95 latency сервиса, объём логов/день, доля потерянных логов, время расследования инцидента.

## Стратегии и уровни

## Q1. (!) Что такое стратегия логирования и из чего она состоит?

> [!quiz-input]
> ```text
> Новая команда запускает три сервиса. Нужны поиск связанного запроса в проде,
> предсказуемый объём, общие поля и исключение секретов из журналов.
> Какие решения надо зафиксировать общей политикой?
> ```

Стратегия логирования — это набор осознанных решений о том, **что, как и куда** писать в логи, чтобы они помогали в проде, а не превращались в шум и статью расходов. Не «как настроить аппендер», а «по каким правилам команда логирует во всех сервисах».

Стратегия отвечает на шесть вопросов:

- **Уровни (что логировать)** — какие события и на каком уровне (`DEBUG`, `INFO`, `WARN`, `ERROR`), по-разному в dev и prod.
- **Формат** — человекочитаемый текст для разработки, `JSON` для prod (чтобы агрегатор парсил поля).
- **Назначение (куда писать)** — консоль, файл, stdout, централизованное хранилище (`ELK`, `Loki`).
- **Контекст** — `MDC`, `correlationId`, `traceId`: чтобы по одному запросу можно было собрать логи всех сервисов.
- **Хранение** — ротация, retention по окружениям, sampling при высокой нагрузке.
- **Безопасность** — маскирование PII, паролей, токенов.

Почему это важно сформулировать явно: без стратегии каждый сервис логирует по-своему, поля называются по-разному, в prod утекают пароли, а объём логов растёт неконтролируемо. Единые правила превращают логи в инструмент расследования инцидентов.

```mermaid
graph TD
    A[Стратегия логирования] --> B[Уровни]
    A --> C[Формат]
    A --> D[Назначение]
    A --> E[Контекст]
    A --> F[Безопасность]
    A --> G[Retention]
    B --> B1[DEBUG / INFO / WARN / ERROR]
    C --> C1[Text — dev]
    C --> C2[JSON — prod]
    D --> D1[Console / File / ELK / Loki]
    E --> E1[MDC / Correlation ID / TraceId]
    F --> F1[Маскирование PII]
    G --> G1[Ротация / Архив / Удаление]
```

**Рекомендация.** Зафиксировать стратегию в `README` или отдельном документе: уровни по умолчанию для prod (`INFO / WARN`), формат (`JSON` в prod), список обязательных полей структурированного лога (service, `traceId`, timestamp, level, message), правила маскирования (пароли, токены), retention по окружениям. При онбординге разработчик получает готовый конфиг `Logback` и соглашения по именованию сообщений — а не изобретает свои.

## Q2. Как выбрать уровни логирования по окружению (dev vs prod)?

> [!quiz-input]
> ```text
> Spring Boot, два профиля. Других переопределений уровней и фильтров нет.
> В dev базовый вывод должен включать DEBUG и все более высокие уровни.
> В prod общий вывод должен включать INFO и выше, но для org.vendor
> нужно подавить INFO и оставить WARN и ERROR. Какие уровни задать?
> ```

Принцип простой: **в dev — подробно и читаемо, в prod — лаконично и машиночитаемо**. Уровень в проде поднимают не из лени, а потому что лишние логи стоят денег (хранилище, ingestion) и маскируют важные события шумом.

- **dev** — `DEBUG`/`INFO` для детальной отладки, вывод в консоль, человекочитаемый текстовый формат.
- **prod** — `INFO`/`WARN` по умолчанию, `JSON` для парсинга агрегатором; объём минимизируем ради снижения затрат и шума. `DEBUG` включают точечно по пакету и только на время расследования (см. Q33).

Конфигурация `Spring Boot` через `application.yml`:

```yaml
# application-dev.yml
logging:
  level:
    root: DEBUG
  pattern:
    console: "%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n"

# application-prod.yml
logging:
  level:
    root: INFO
    org.vendor: WARN
```

В `logback-spring.xml` — разделение по профилю:

```xml
<configuration>
    <springProfile name="dev">
        <root level="DEBUG">
            <appender-ref ref="CONSOLE" />
        </root>
    </springProfile>

    <springProfile name="prod">
        <root level="INFO">
            <appender-ref ref="JSON_FILE" />
        </root>
        <logger name="org.vendor" level="WARN" />
    </springProfile>
</configuration>
```

В [Spring Boot](../frameworks/spring/spring-boot-interview.md) профили активируются через `spring.profiles.active` или переменную окружения `SPRING_PROFILES_ACTIVE`.

В dev общий уровень DEBUG пропускает DEBUG приложения. В prod `com.myapp` наследует INFO, поэтому DEBUG приложения отбрасывается, а INFO остаётся. У `org.vendor` INFO отбрасывается, WARN проходит. Для варианта с XML объявите аппендеры `CONSOLE` и `JSON_FILE` и отдельно задайте правила приложения, если корневой уровень отличается от нужного.

## Q3. (!) Что такое структурированное логирование (JSON) и когда его применять?

> [!quiz-input]
> ```text
> 2026-04-11T10:15:32Z order-service, previousStatus=500, currentStatus=201
> 2026-04-11T10:16:13Z order-service, previousStatus=201, currentStatus=503
> Окно поиска: 10:15–10:20 UTC. Нужен диапазон 500–599 только для текущего
> статуса, без совпадений по предыдущему. Как представить события?
> ```

Структурированное логирование — это запись лога как набора именованных полей (`JSON`), а не как одной текстовой строки, которую потом надо разбирать регулярками. Каждое значимое значение (`orderId`, `userId`, `traceId`) становится отдельным полем.

Зачем это нужно: в Elasticsearch заданный числовой mapping позволяет индексировать `currentStatus` и использовать range query. Loki сначала отбирает потоки по времени и меткам, а затем разбирает JSON в выбранных строках. Отсюда плюсы:

- **Точный поиск и фильтрация** по любому полю, а не по подстроке.
- **Агрегация** — графики и алерты по значениям полей.
- **Связь с метриками и трейсами** через общие поля (`traceId`, `service`).

Пример неструктурированного лога:

```
2026-04-11 10:15:32 INFO  OrderService - Order created: orderId=12345, userId=67890
```

Тот же лог в структурированном `JSON` формате:

```json
{
  "@timestamp": "2026-04-11T10:15:32.456Z",
  "level": "INFO",
  "logger": "com.myapp.service.OrderService",
  "message": "Order created",
  "service": "order-service",
  "traceId": "abc123def456",
  "spanId": "789xyz",
  "orderId": 12345,
  "userId": 67890,
  "env": "prod"
}
```

Настройка в `logback-spring.xml` с `LogstashEncoder`:

```xml
<configuration>
    <appender name="JSON_CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="net.logstash.logback.encoder.LogstashEncoder">
            <customFields>
                {"service":"order-service","env":"${SPRING_PROFILES_ACTIVE}"}
            </customFields>
            <includeMdcKeyName>traceId</includeMdcKeyName>
            <includeMdcKeyName>spanId</includeMdcKeyName>
            <includeMdcKeyName>correlationId</includeMdcKeyName>
        </encoder>
    </appender>

    <springProfile name="prod">
        <root level="INFO">
            <appender-ref ref="JSON_CONSOLE" />
        </root>
    </springProfile>
</configuration>
```

В Spring Boot с версии 3.4 для штатной консоли достаточно `logging.structured.format.console=logstash`. Для своего XML выше подключите `net.logstash.logback:logstash-logback-encoder` в версии, совместимой с вашими JDK, Jackson и Logback.

**Когда применять.** В prod при централизованном сборе логов — это основной сценарий. В dev обычно оставляют текстовый формат: глазами `JSON` читать неудобно, а локально агрегатор не нужен.

Для сценария сохраните `currentStatus` и `previousStatus` как разные числовые поля. Диапазон 500–599 по `currentStatus` в указанном окне найдёт только второе событие.

## Q4. Как организовать ротацию и хранение лог-файлов?

> [!quiz-input]
> ```text
> Локальный Logback, maxHistory=30, totalSizeCap=3GB.
> Перед очередной очисткой после ротации архивы занимают 5 GiB:
> 1 GiB позавчера, 2 GiB вчера, 2 GiB сегодня. Архивы по 64 MiB.
> Все ещё в пределах maxHistory. После очистки пропало 2 GiB,
> включая часть вчерашних. Центральное хранение настраивается отдельно.
> Почему исчезли архивы за вчера?
> ```

Ротация — это автоматическая смена лог-файла по достижении лимита (по размеру или по времени), чтобы один файл не рос бесконечно и не забил диск. В `Logback` за это отвечает `RollingFileAppender`: старые файлы архивируются (`.gz`), а самые древние удаляются по политике хранения.

Конфигурация `logback-spring.xml` с ротацией:

```xml
<appender name="ROLLING_FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
    <file>/var/log/myapp/application.log</file>

    <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
        <!-- Ротация по дате и размеру -->
        <fileNamePattern>/var/log/myapp/application.%d{yyyy-MM-dd}.%i.log.gz</fileNamePattern>
        <!-- Максимальный размер одного файла -->
        <maxFileSize>100MB</maxFileSize>
        <!-- Сколько дней хранить -->
        <maxHistory>30</maxHistory>
        <!-- Общий лимит на все файлы -->
        <totalSizeCap>3GB</totalSizeCap>
    </rollingPolicy>

    <encoder class="net.logstash.logback.encoder.LogstashEncoder" />
</appender>
```

**Где хранятся логи.** На диске узла файл — это лишь временный буфер с ограничением по месту. Основное хранилище — центральный агрегатор (`ELK`, `Loki`, облако), куда логи отправляются и где удаляются по своей политике. Важно: `maxHistory`/`totalSizeCap` в `Logback` управляют только локальными файлами; retention в агрегаторе задаётся отдельно (индексы `Elasticsearch` через ILM, политики в `Loki`).

**В контейнерах ротацией файлов заниматься не нужно.** В [Docker](../devops/docker-interview.md) и [Kubernetes](../devops/kubernetes-interview.md) приложение пишет в stdout, а контейнерные файлы ротирует Docker log driver либо kubelet, а агент (например, Fluent Bit или Filebeat в DaemonSet) читает их и доставляет записи. `RollingFileAppender` актуален в основном для классического деплоя на VM.

В примере архивы старше вчерашнего дают 1 GiB. После их удаления остаётся 4 GiB, поэтому лимит удаляет ещё 1 GiB вчерашних архивов. Итого остаётся 3 GiB. Это предел для архивов, а не жёсткая квота для активного файла. `maxHistory` задаёт число периодов, а `totalSizeCap` может удалить архивы раньше.

## Q5. (!) Что такое correlation id и как его использовать в микросервисах?

> [!quiz-input]
> ```text
> API принимает запрос с X-Correlation-Id: req-42. Сервис заказа вызывает оплату
> и затем публикует сообщение в очередь, его читает отдельный worker.
> Нужно находить все три записи по одному ID. Один ID относится к одному
> входному запросу. Как пронести его через эти границы?
> ```

`Correlation ID` — уникальный идентификатор запроса, который генерируется один раз (обычно на шлюзе) и передаётся дальше по всей цепочке вызовов. Каждый сервис кладёт этот id в `MDC` и пишет в свои логи, поэтому в агрегаторе одним фильтром по `correlationId` собираются логи всех сервисов, участвовавших в обработке одного запроса.

Проблема, которую он решает: в монолите stack trace показывает весь путь запроса, а в микросервисах запрос проходит через 5-10 сервисов и в каждом — свои разрозненные логи. Без сквозного id связать их невозможно. Correlation ID — это «нить», которая прошивает распределённый запрос.

Ключевые моменты реализации:

- **Генерация** — если входящий запрос принёс заголовок `X-Correlation-Id`, переиспользуем его; если нет — генерируем `UUID`.
- **Хранение** — кладём в `MDC`, чтобы id автоматически попадал в каждую запись лога.
- **Проброс.** При HTTP-вызове и отправке сообщения передаём тот же ID в заголовке. Получатель сообщения устанавливает его на время обработки и восстанавливает прежнее значение.
- **Восстановление.** В `finally` возвращаем прежнее значение `MDC`, а если его не было, удаляем ключ. Это сохраняет внешнюю область и не переносит ID в следующий запрос.

```mermaid
sequenceDiagram
    participant Client
    participant Gateway
    participant ServiceA
    participant ServiceB
    participant ServiceC

    Client->>Gateway: POST /order
    Gateway->>Gateway: correlationId = UUID.randomUUID()
    Gateway->>ServiceA: X-Correlation-Id: abc-123
    ServiceA->>ServiceA: MDC.put("correlationId", "abc-123")
    ServiceA->>ServiceB: X-Correlation-Id: abc-123
    ServiceB->>ServiceB: MDC.put("correlationId", "abc-123")
    ServiceA->>ServiceC: X-Correlation-Id: abc-123
    ServiceC->>ServiceC: MDC.put("correlationId", "abc-123")
```

Реализация фильтра для `Spring Boot`:

```java
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CorrelationIdFilter extends OncePerRequestFilter {

    private static final String CORRELATION_HEADER = "X-Correlation-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                     HttpServletResponse response,
                                     FilterChain chain) throws ServletException, IOException {
        String correlationId = request.getHeader(CORRELATION_HEADER);
        if (correlationId == null || !correlationId.matches("[a-zA-Z0-9_-]{1,64}")) {
            correlationId = UUID.randomUUID().toString();
        }

        String previous = MDC.get("correlationId");
        MDC.put("correlationId", correlationId);

        try {
            response.setHeader(CORRELATION_HEADER, correlationId);
            chain.doFilter(request, response);
        } finally {
            if (previous == null) MDC.remove("correlationId");
            else MDC.put("correlationId", previous);
        }
    }
}
```

Передача при вызове другого сервиса через `RestClient`:

```java
@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
            .requestInterceptor((request, body, execution) -> {
                String correlationId = MDC.get("correlationId");
                if (correlationId != null) {
                    request.getHeaders().set("X-Correlation-Id", correlationId);
                }
                return execution.execute(request, body);
            })
            .build();
    }
}
```

## Q6. Как связать логи с распределённой трассировкой (traceId, spanId)?

> [!quiz-input]
> ```text
> В хранилище трасс найден trace t42, span s1 у order и span s2 у payment.
> Тот же trace содержит несколько вызовов payment. Требуется найти логи
> именно span s2, затем при необходимости искать по всему trace.
> Какие данные нужны в отдельных событиях журналов?
> ```

В Spring Boot с настроенным Micrometer Tracing активный span даёт `traceId` и `spanId` в MDC. Шаблон или энкодер должен вывести эти ключи. Для Java-агента OpenTelemetry проверьте фактические имена полей и подключение инструментации. Наличие ID в логе ещё не подтверждает экспорт трейса.

Разница с correlation id из Q5: `traceId` обычно генерирует трассировочная библиотека и он связан с полноценными span'ами в трейс-системе (Jaeger, Tempo), тогда как `correlationId` – это «ручной» сквозной id. `traceId` подходит для связки внутри одной трассы. Для бизнес-операции, продолжающейся в нескольких трассах, нужен отдельный сквозной ключ, как в Q29.

Конфигурация `Spring Boot 3` + `Micrometer Tracing`:

```yaml
# application.yml
management:
  tracing:
    sampling:
      probability: 1.0  # 100% сэмплирование для dev, снизить в prod

logging:
  pattern:
    # traceId и spanId автоматически в MDC
    console: "%d{HH:mm:ss.SSS} [%thread] [%X{traceId:-},%X{spanId:-}] %-5level %logger{36} - %msg%n"
```

Зависимости в `build.gradle`:

```groovy
implementation 'io.micrometer:micrometer-tracing-bridge-otel'
implementation 'io.opentelemetry:opentelemetry-exporter-otlp'
```

Главная выгода: в `ELK` или `Grafana` один и тот же `traceId` связывает трейсы и логи — из проблемного span'а переходите к логам по `traceId` и наоборот. Это и есть «navigation» между двумя из трёх столпов observability. Подробнее о трассировке в [Метрики и трейсинг](metrics-tracing-interview.md).

Для данного расследования сохраните общий `traceId=t42` и локальный `spanId`: `s1` в событии заказа, `s2` в событии вызова оплаты. В метках фильтруйте сервис и окружение, в теле события сопоставляйте оба идентификатора. В примере t42, s1 и s2 обозначают сокращённые ID.

## Q7. (!) Что такое MDC и как его применять в многопоточном коде?

> [!quiz-input]
> ```text
> Внешняя область на потоке имеет MDC {correlationId=outer, service=orders}.
> Внутренний блок того же потока временно пишет correlationId=inner,
> а затем выбрасывает исключение. Внешний обработчик продолжит писать логи.
> Что он должен увидеть, и как исключить перенос inner в другие запросы?
> ```

`MDC` (`Mapped Diagnostic Context`) — это карта «ключ-значение», привязанная к текущему потоку (под капотом `ThreadLocal`). Вы кладёте туда контекст один раз (`correlationId`, `traceId`, `userId`), и он автоматически добавляется в каждую запись лога этого потока — не нужно передавать его параметром в каждый вызов `log.info(...)`.

Главный нюанс вынесен в название — context **привязан к потоку**. Из этого следуют две вещи, на которых валятся на собеседовании:

1. **Восстановление прежней карты.** Потоки в пуле переиспользуются. Если не восстановить `MDC` в `finally`, значения «протекут» в следующий запрос на том же потоке – и в логах появятся чужие `userId`/`correlationId`.
2. **Не копируется при смене потока.** При `@Async`, `CompletableFuture`, `ExecutorService` работа может уйти в другой поток со своей картой `MDC`. Решение – захватить контекст в исходном потоке и восстановить в рабочем (см. `TaskDecorator` ниже и Q22).

Базовое использование `MDC`:

```java
@Slf4j
public class OrderService {

    public void processOrder(String orderId, String userId) {
        var previous = MDC.getCopyOfContextMap();
        MDC.put("orderId", orderId);
        MDC.put("userId", userId);
        try {
            log.info("Processing order");        // orderId и userId попадут в лог
            validateOrder(orderId);
            log.info("Order validated");
        } finally {
            MDC.setContextMap(previous); // SLF4J 2.x допускает null
        }
    }
}
```

Как перенести `MDC` в другой поток через `TaskDecorator` (идея: снять копию контекста в вызывающем потоке, поставить её в рабочем):

```java
@Component
public class MdcTaskDecorator implements TaskDecorator {

    @Override
    public Runnable decorate(Runnable runnable) {
        // Захватываем MDC-контекст в вызывающем потоке
        Map<String, String> contextMap = MDC.getCopyOfContextMap();
        return () -> {
            var previous = MDC.getCopyOfContextMap();
            try {
                MDC.setContextMap(contextMap);
                runnable.run();
            } finally {
                MDC.setContextMap(previous);
            }
        };
    }
}

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean
    public Executor taskExecutor(MdcTaskDecorator decorator) {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setTaskDecorator(decorator);   // Применяем декоратор
        executor.initialize();
        return executor;
    }
}
```

В `logback-spring.xml` добавляем поля `MDC` в паттерн:

```xml
<pattern>%d{ISO8601} [%thread] [%X{correlationId}] [%X{userId}] %-5level %logger{36} - %msg%n</pattern>
```

С `LogstashEncoder` все ключи `MDC` попадают в `JSON` автоматически.

После выхода внутреннего блока внешний обработчик должен увидеть `correlationId=outer` и `service=orders`. Если карта перед входом была пуста, после выхода она снова пуста. Это относится и к выполнению задачи на вызывающем потоке.

## Q8. Как не логировать чувствительные данные (пароли, токены)?

> [!quiz-input]
> ```text
> Сервис сам формирует локальную запись и отправляет её в центральное хранилище.
> Запрещено хранить пароль и токен уже в первом локальном событии, в том числе
> в аргументах, MDC и исключении. На каком этапе применять контроль полей?
> ```

Главный принцип — **защита эшелонированная**: ни один механизм не ловит всё, поэтому их комбинируют. Самый надёжный уровень — вообще не пускать секрет в лог; маскирование — это страховка от человеческой ошибки.

1. **Не передавать секрет в лог вообще** (основной приём) — логировать факт, а не данные: «авторизация выполнена», а не пароль.
2. **Маскирование** — кастомный `Converter` в `Logback` режет секреты по паттернам, даже если кто-то их случайно залогировал.
3. **Структурированные поля** — в `JSON`-логе просто не включать чувствительные ключи.
4. **Код-ревью и линтеры** — ловить паттерны типа `log...password` до прода.

Кастомный `Converter` для маскирования в `Logback` (страховочный слой — режет номера карт и значения вида `token=...`):

```java
public class MaskingConverter extends ClassicConverter {

    private static final Pattern CARD_PATTERN =
        Pattern.compile("\\b(\\d{4})\\d{8,12}(\\d{4})\\b");
    private static final Pattern TOKEN_PATTERN =
        Pattern.compile("(token|password|secret|apiKey)=([^\\s,}]+)", Pattern.CASE_INSENSITIVE);

    @Override
    public String convert(ILoggingEvent event) {
        String message = event.getFormattedMessage();
        message = CARD_PATTERN.matcher(message).replaceAll("$1****$2");
        message = TOKEN_PATTERN.matcher(message).replaceAll("$1=***");
        return message;
    }
}
```

Подключение в `logback-spring.xml`:

```xml
<configuration>
    <conversionRule conversionWord="maskedMsg"
                    converterClass="com.myapp.logging.MaskingConverter" />

    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>%d{ISO8601} %-5level %logger{36} - %maskedMsg%n</pattern>
        </encoder>
    </appender>
    <root level="INFO"><appender-ref ref="CONSOLE"/></root>
</configuration>
```

Конвертер обрабатывает только форматированное сообщение выбранного паттерна. Показанный аппендер надо присоединить к нужному логгеру, например к root. Для MDC, исключений и структурированных атрибутов действуют отдельные ограничения вывода. Проверка по шаблону страхует только совпадения, поэтому безопасные поля формируют до вызова логгера.

## Q9. Что такое log sampling и когда его применять?

> [!quiz-input]
> ```text
> Один входной запрос с ID req-42 порождает INFO в orders и INFO в payments.
> Для каждого выбранного запроса нужны все его диагностические INFO в обоих
> сервисах. Цель отбора примерно 1% среди входных запросов при равномерных ID.
> Итог операции до её завершения неизвестен. WARN/ERROR имеют отдельный маршрут.
> Что должно быть общим для решений о записи двух INFO?
> ```

`Log sampling` — это запись только части однотипных сообщений (например, каждого 100-го `DEBUG` или 1% запросов) для снижения объёма при высокой нагрузке. Идея: для статистики и понимания поведения системы редко нужны *все* записи — достаточно репрезентативной выборки.

В примере WARN и ERROR проходят к остальным фильтрам. Решение о доставке зависит также от уровней и очередей. Для повторяющихся ошибок см. Q34.

Кастомный `TurboFilter` в `Logback` для сэмплирования:

```java
public class SamplingTurboFilter extends TurboFilter {

    private int sampleRate = 100;  // пропускать каждую N-ю проверку фильтра
    private final AtomicLong counter = new AtomicLong();

    @Override
    public FilterReply decide(Marker marker, Logger logger,
                               Level level, String format,
                               Object[] params, Throwable t) {
        // WARN и ERROR передаём дальше
        if (level.isGreaterOrEqual(Level.WARN)) {
            return FilterReply.NEUTRAL;
        }
        // DEBUG/INFO — сэмплируем
        if (counter.incrementAndGet() % sampleRate == 0) {
            return FilterReply.NEUTRAL;
        }
        return FilterReply.DENY;
    }

    public void setSampleRate(int sampleRate) {
        if (sampleRate < 1) {
            throw new IllegalArgumentException("sampleRate must be positive");
        }
        this.sampleRate = sampleRate;
    }
}
```

```xml
<configuration>
    <turboFilter class="com.myapp.logging.SamplingTurboFilter">
        <sampleRate>100</sampleRate>
    </turboFilter>
</configuration>
```

**Когда применять.** Отбор подходит для большого потока диагностических `DEBUG`/`INFO`, когда целостность каждой выбранной цепочки можно обеспечить отдельно.

Счётчик учитывает обращения к фильтру, включая проверки кандидатов ниже уровня логгера. С Logback Classic 1.5.21 активный fluent builder также может вызвать TurboFilter при `log()`. Поэтому значение 100 не означает ровно одну доставленную запись на 100 событий. Для сохранения связной истории выберите запрос на входе по стабильному хешу ID и применяйте решение ко всем его диагностическим событиям. Обязательный аудит ведите отдельно.

Отбор на входе применяется ко всем входным запросам, до появления результата операции. Например, отберите один из 100 бакетов устойчивого хеша `correlationId` и используйте один и тот же результат на каждом сервисе. При равномерном распределении ключей ожидаемая доля около 1% от всех входных запросов этой группы. Если запросов нет, доля не определена. WARN/ERROR и обязательный аудит идут по своей политике. Для отбора только успешных запросов по известному исходу нужен отдельный механизм, например буфер ранних событий.

## Q10. Как уменьшить объём логов от сторонних библиотек?

> [!quiz-input]
> ```text
> root=INFO. У com.myapp и org.vendor нет своих уровней или фильтров.
> Нужно сохранить INFO и выше у приложения. У org.vendor пропускать WARN и выше.
> INFO и DEBUG библиотеки нужно убрать, WARN терять нельзя.
> Как прицельно изменить уровни?
> ```

Сторонние библиотеки (Spring, Hibernate, Kafka, Netty) на `DEBUG`/`INFO` генерируют огромный шум, который перекрывает логи вашего бизнес-кода. Решение основано на том, что в `Logback`/`SLF4J` логгеры **иерархичны по имени пакета**: можно прицельно поднять порог для чужого пакета, не трогая свой код.

В `logback-spring.xml` задают уровень по имени пакета:

```xml
<configuration>
    <!-- Свой код — INFO (DEBUG при отладке) -->
    <logger name="com.myapp" level="INFO" />

    <!-- Spring Framework: WARN и ERROR -->
    <logger name="org.springframework" level="WARN" />
    <logger name="org.springframework.web" level="WARN" />

    <!-- Hibernate: WARN и ERROR; SQL DEBUG включается отдельно при отладке -->
    <logger name="org.hibernate" level="WARN" />
    <logger name="org.hibernate.SQL" level="WARN" />

    <!-- Apache HTTP Client -->
    <logger name="org.apache.http" level="WARN" />

    <!-- Netty -->
    <logger name="io.netty" level="WARN" />

    <!-- Kafka -->
    <logger name="org.apache.kafka" level="WARN" />

    <root level="INFO">
        <appender-ref ref="CONSOLE" />
    </root>
</configuration>
```

Эквивалент в `application.yml` для [Spring Boot](../frameworks/spring/spring-boot-interview.md):

```yaml
logging:
  level:
    root: INFO
    com.myapp: INFO
    org.springframework: WARN
    org.hibernate: WARN
    org.apache.kafka: WARN
    io.netty: WARN
```

В заданном сценарии оставьте `root=INFO` и установите `org.vendor=WARN`. Общий порог вывода WARN убрал бы и нужные INFO приложения.

**Эмпирическое правило.** В prod держать `WARN` для сторонних библиотек по умолчанию; опускать до `DEBUG` точечно (например, `org.hibernate.SQL` для отладки запросов) и только на время расследования.

## Q11. Как обеспечить консистентность формата логов в микросервисах?

> [!quiz-input]
> ```text
> orders:  {"operation":"charge","duration":"1.5"}  // секунды
> billing: {"operation":"charge","duration":1500}   // миллисекунды
> Нужны общий числовой диапазон и сравнение длительности для одного типа события.
> Какие имя, тип и единица поля должны быть общими в рабочем формате?
> ```

Зачем нужна консистентность: если в одном сервисе поле зовётся `traceId`, в другом `trace_id`, а в третьем `tid`, то единый запрос или дашборд по всем сервисам построить нельзя. Цель — одинаковые имена и типы полей везде. Достигается это не уговорами, а технически — общим конфигом, который сервисы не пишут руками.

Пример контракта обязательных полей для событий завершения операции:

```json
{
  "type": "object",
  "required": ["@timestamp", "level", "service", "operation", "duration_ms"],
  "properties": {
    "@timestamp": {"type": "string", "format": "date-time"},
    "level": {"enum": ["TRACE", "DEBUG", "INFO", "WARN", "ERROR"]},
    "service": {"type": "string", "minLength": 1},
    "operation": {"type": "string", "minLength": 1},
    "duration_ms": {"type": "number", "minimum": 0},
    "logger": {"type": "string"},
    "message": {"type": "string"},
    "version": {"type": "string"},
    "env": {"type": "string"},
    "traceId": {"type": "string"},
    "spanId": {"type": "string"},
    "correlationId": {"type": "string"},
    "stack_trace": {"type": "string"}
  }
}
```

Подходы к распространению конфига:

```mermaid
graph LR
    A[Общий logging-starter] --> B[Service A]
    A --> C[Service B]
    A --> D[Service C]
    E[Spring Cloud Config] --> B
    E --> C
    E --> D
    F[Документация] --> G[Code Review]
```

1. **Общий Spring Boot Starter** (самый надёжный) – версионированный артефакт с энкодером и общим фрагментом конфигурации. Сервис подключает его по соглашению проекта, задаёт своё имя и проверяет фактический вывод.
2. **Spring Cloud Config** — централизованная раздача конфига всем сервисам.
3. **Документированные соглашения** — имена полей и уровни для типовых событий, на которые опираются разработчики.
4. **Code Review** — последний рубеж: проверка соответствия стандарту вручную.

Обе исходные записи дают `duration_ms: 1500` после перевода единиц у источника. В контрактном тесте распарсите строку, которую реально записал энкодер. Проверьте обязательные поля, числовой тип `duration_ms` и равенство значения для обеих исходных величин. Строка `"1500"` должна провалить проверку.

## Q12. (!) Что такое log aggregation и зачем он нужен?

> [!quiz-input]
> ```text
> Вчера запрос прошёл через заказы и оплату. Под сервиса заказов удалён,
> оплата уже работает на другом узле. Время и traceId запроса известны.
> Нужно одним поиском найти сохранённые вчера записи обоих сервисов.
> Как организовать сбор и поиск?
> ```

`Log aggregation` — это сбор логов со всех узлов и сервисов в единое хранилище, где их можно искать, анализировать и строить алерты централизованно.

Зачем: в распределённой системе логи разбросаны по десяткам подов на разных узлах, поды эфемерны (умер под – пропали его файлы), а инцидент почти всегда задевает несколько сервисов. Заходить по SSH на каждый узел и грепать файлы невозможно. Агрегатор решает это: один интерфейс, один запрос по `traceId` показывает всю картину, уже доставленные данные доступны после удаления пода.

```mermaid
graph LR
    subgraph Applications
        A1[Service A] -->|stdout/file| AG1[Agent]
        A2[Service B] -->|stdout/file| AG2[Agent]
        A3[Service C] -->|stdout/file| AG3[Agent]
    end

    subgraph Collection
        AG1 -->|ship| P[Logstash / Fluentd]
        AG2 -->|ship| P
        AG3 -->|ship| P
    end

    subgraph Storage & UI
        P -->|index| ES[Elasticsearch / Loki]
        ES --> K[Kibana / Grafana]
    end
```

Основные стеки:

- **ELK** (`Elasticsearch` + `Logstash` + `Kibana`) — классика, мощный полнотекстовый поиск, но дороже по хранилищу.
- **Loki и Grafana** с агентом Grafana Alloy. Loki индексирует метки потоков.
- **Облачные** (`CloudWatch`, `Datadog`, `Splunk`) — managed-решения без своей инфраструктуры, но за деньги.

Агент на узле читает файлы или вывод контейнеров и передаёт записи в агрегатор. Проверьте задержку доставки и сохранение позиции чтения.

## Q13. (!) Как интегрировать логи с ELK (Elasticsearch, Logstash, Kibana)?

> [!quiz-input]
> ```text
> Приложение в Kubernetes пишет по одному JSON-объекту на строку stdout.
> Агент читает CRI-строки, а промежуточный обработчик должен нормализовать
> service из " Order-Service " в "order-service". В Elasticsearch нужен
> точный фильтр по нормализованному имени. Как разделить обязанности?
> ```

Пайплайн собирает записи, приводит прикладные поля к общему контракту и индексирует результат. В этой конфигурации Filebeat 9.x извлекает полезную нагрузку из CRI-обёртки, Logstash 9.x единожды разбирает прикладной JSON и нормализует имя сервиса, Elasticsearch индексирует поле, Kibana выполняет поиск.

```mermaid
graph LR
    App[Spring Boot stdout] --> CRI[CRI log files]
    CRI --> FB[Filebeat]
    FB --> LS[Logstash]
    LS --> ES[Elasticsearch]
    ES --> KB[Kibana]
```

`filebeat.yml` для узла с containerd. Монтируются каталог ссылок и их цели. При стандартной fingerprint-идентификации Filebeat 9.x не начинает чтение короткого файла, пока тот не достигнет настроенной длины отпечатка (по умолчанию 1024 байта). Для обычного файла с готовым JSON на VM нужен отдельный вход `filestream` со своим ID и без CRI-парсера.

```yaml
filebeat.inputs:
  - type: filestream
    id: kube-cri-stdout
    prospector.scanner.symlinks: true
    paths:
      - /var/log/containers/*.log
    parsers:
      - container:
          format: cri
          stream: all

output.logstash:
  hosts: ["logstash:5044"]
```

На Logstash выделяем подконтрольную область `app` для полей приложения. Тогда поля агента не перезаписываются. `_invalid_app_json` и `_invalid_service` помогают отделить ошибки входного контракта.

```ruby
input {
  beats {
    port => 5044
  }
}

filter {
  json {
    source => "message"
    target => "app"
    tag_on_failure => ["_invalid_app_json"]
  }
  if "_invalid_app_json" not in [tags] {
    mutate {
      strip => ["[app][service]"]
      lowercase => ["[app][service]"]
    }
    if ![app][service] or [app][service] !~ /^[a-z][a-z0-9-]*$/ {
      mutate { add_tag => ["_invalid_service"] }
    }
  }
}

output {
  if "_invalid_app_json" not in [tags] and "_invalid_service" not in [tags] {
    elasticsearch {
      hosts => ["http://elasticsearch:9200"]
      index => "logs-training-%{+yyyy.MM.dd}"
      ilm_enabled => false
    }
  }
}
```

Это конфигурация изолированной учебной сети. Для рабочего подключения задайте TLS, аутентификацию и отдельный мониторинг отбракованных событий. В данном выходе они не индексируются. Если нужен разбор причин, направьте только разрешённые диагностические поля в ограниченный поток без исходных чувствительных сообщений.

Сначала задайте mapping для `logs-training-*`. В Elasticsearch Dev Tools:

```http
PUT _index_template/logs-training
{
  "index_patterns": ["logs-training-*"],
  "template": {
    "mappings": {
      "properties": {
        "app": {
          "properties": {
            "service": { "type": "keyword" }
          }
        }
      }
    }
  }
}
```

Например, Filebeat превращает строку `2026-04-11T10:00:00.000000000Z stdout F {"service":" Order-Service ","event":"order_created"}` в сообщение с прикладным JSON. Logstash получает `app.service="order-service"` и `app.event="order_created"`. В Kibana для data view `logs-training-*` фильтр `app.service: "order-service"` находит запись по точному значению. [Filebeat filestream](https://www.elastic.co/docs/reference/beats/filebeat/filebeat-input-filestream) · [Logstash JSON filter](https://www.elastic.co/docs/reference/logstash/plugins/plugins-filters-json) · [Elasticsearch keyword](https://www.elastic.co/docs/reference/elasticsearch/mapping-reference/keyword)

Для Loki аналогичную роль агента может выполнить Grafana Alloy. [Поддержка Promtail завершилась 2 марта 2026 года](https://grafana.com/docs/loki/latest/send-data/promtail/). Файлы направляют через `loki.source.file` и `loki.process` в `loki.write`. Сервис и окружение подходят для меток, а `traceId` остаётся в JSON.

## Q14. Что такое асинхронный аппендер и когда его использовать?

> [!quiz-input]
> ```text
> Logback AsyncAppender: queueSize=1024, discardingThreshold=0, neverBlock=true.
> Очередь заполнена именно в момент попытки offer для нового события ERROR.
> Что происходит с этим событием и вызывающим потоком?
> ```

`AsyncAppender` передаёт запись фоновому потоку через ограниченную очередь. Пока есть место, бизнес-поток обычно не ждёт завершения записи на диск. При устойчивой перегрузке придётся ждать или терять события.

Ключевые параметры (в таблице ниже) определяют поведение при переполнении очереди — это и есть главный компромисс async-логирования.

```xml
<configuration>
    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>/var/log/myapp/application.log</file>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <fileNamePattern>/var/log/myapp/application.%d{yyyy-MM-dd}.log.gz</fileNamePattern>
            <maxHistory>7</maxHistory>
        </rollingPolicy>
        <encoder class="net.logstash.logback.encoder.LogstashEncoder" />
    </appender>

    <appender name="ASYNC_FILE" class="ch.qos.logback.classic.AsyncAppender">
        <!-- Размер очереди (по умолчанию 256) -->
        <queueSize>1024</queueSize>
        <!-- 0 отключает раннее отбрасывание по уровню -->
        <discardingThreshold>0</discardingThreshold>
        <!-- Не блокировать при полной очереди -->
        <neverBlock>true</neverBlock>
        <!-- Включить caller data (дороже, но полезно для отладки) -->
        <includeCallerData>false</includeCallerData>
        <appender-ref ref="FILE" />
    </appender>

    <root level="INFO">
        <appender-ref ref="ASYNC_FILE" />
    </root>
</configuration>
```

`queueSize` задаёт ёмкость в событиях. `includeCallerData` добавляет стоимость сбора места вызова. `discardingThreshold=0` отключает раннее отбрасывание малозначимых событий. При полной очереди `neverBlock=true` допускает потерю даже ERROR. При `false` отправитель может ждать освобождения места.

Падение JVM уничтожает остаток очереди. Если запись аудита обязательна вместе с изменением данных, сохраните событие в той же транзакции, например через outbox, и контролируйте повторную доставку.

В заданный момент `offer` на заполненной очереди возвращает `false`. Новый ERROR теряется, отправитель не ждёт освобождения места. Если место освободилось до попытки, результат может быть другим. Контролируемая остановка JVM также имеет предел времени на дренирование очереди.

## Q15. Как логировать в реактивных стеках (WebFlux, Project Reactor)?

> [!quiz-input]
> ```text
> WebFlux, Reactor. Correlation ID находится в Reactor Context подписки.
> Перед записью есть publishOn, запись возможна на другом worker.
> Автоматический перенос контекста в ThreadLocal отключён. Backend поддерживает
> структурированные поля SLF4J 2. Как добавить ID к событию без побочного MDC?
> ```

Корень проблемы: `MDC` работает через `ThreadLocal`, а в реактивном стеке (`WebFlux`, `Project Reactor`) обработка одного запроса свободно перескакивает между потоками event-loop. Кладёшь значение в `MDC` на одном потоке — на следующем операторе оно уже потеряно.

Решение: хранить контекст не в `ThreadLocal`, а в `Reactor Context` (`contextWrite`), который путешествует вместе с реактивной цепочкой независимо от потоков. А в момент самого логирования временно переносить значения из контекста в `MDC` (`doOnEach`), если выбранный энкодер читает контекст только из MDC. Для поддерживаемых пар SLF4J 2 можно передать поле событию напрямую.

В примере `contextWrite` расположен ниже читателя, поскольку контекст доступен операторам выше по цепочке. Для одного поля можно обойтись без изменения MDC.

```java
return orderService.findById(id)
    .publishOn(logScheduler)
    .doOnEach(signal -> {
        if (signal.isOnNext()) {
            String cid = signal.getContextView().get("correlationId");
            log.atInfo().addKeyValue("correlationId", cid).log("Order found");
        }
    })
    .contextWrite(ctx -> ctx.put("correlationId", correlationId));
```

Здесь `correlationId` получен на входе. Нужен энкодер с поддержкой пар ключ-значение SLF4J 2. Если шаблон читает только MDC, установите поле на время обработки сигнала и восстановите предыдущую карту в `finally`, как в Q7.

Подробнее о реактивном программировании в [Spring WebFlux](../frameworks/spring/spring-webflux-interview.md).

## Q16. Что такое retention политика для логов и как её задать?

> [!quiz-input]
> ```text
> На VM локальные архивы приложения хранятся 2 дня.
> Индекс orders-000042 подключён к политике ILM. После rollover его возраст
> для последующих фаз отсчитывается от rollover. Delete настроен на 30 дней.
> Что произойдёт с копиями логов на узле и в Elasticsearch?
> ```

`Retention` — политика того, **как долго хранить логи**, прежде чем их автоматически удалить. Это всегда баланс трёх сил: расследование инцидентов (хочется хранить дольше), стоимость хранилища (логи дороги в объёме) и регуляторные требования (часть данных обязаны хранить N лет, часть — наоборот, нельзя долго).

Важно понимать, что retention задаётся **на нескольких уровнях независимо** — локальный файл, индекс агрегатора, облако. Чаще всего реальная политика живёт в агрегаторе, а локальный файл — лишь короткий буфер:

| Уровень | Механизм | Пример |
|---|---|---|
| Локально (узел) | `Logback maxHistory`, `totalSizeCap` | 7 дней, 3 GB макс |
| `Elasticsearch` | `ILM` (Index Lifecycle Management) | hot → warm → cold → delete |
| `Loki` | `retention_period` | 30 дней |
| Облако | Политики сервиса | `CloudWatch` retention |

Пример `Elasticsearch ILM` политики:

```json
{
  "policy": {
    "phases": {
      "hot": {
        "actions": {
          "rollover": {
            "max_size": "50gb",
            "max_age": "1d"
          }
        }
      },
      "warm": {
        "min_age": "7d",
        "actions": {
          "shrink": { "number_of_shards": 1 },
          "forcemerge": { "max_num_segments": 1 }
        }
      },
      "delete": {
        "min_age": "30d",
        "actions": {
          "delete": {}
        }
      }
    }
  }
}
```

**Эмпирическое правило.** Разделяйте логи по типу: технические — дни/недели (нужны для свежей отладки), audit и compliance-логи — месяцы/годы (регуляторные требования). Подход `hot → warm → cold → delete` в ILM (как в примере) позволяет хранить долго дёшево: свежие данные на быстрых дисках, старые — на холодных, потом удаление.

Локальный архив в примере удаляется по двухдневной политике, что не удаляет уже доставленную копию. Фаза `delete` индекса `orders-000042` становится доступной через 30 дней после его rollover. Фактическое выполнение зависит от работы ILM и завершения предыдущих действий. Политику привязывают через шаблон индекса, а для rollover по alias настраивают write index и `index.lifecycle.rollover_alias`.

## Q17. Как логировать исключения правильно (stack trace, контекст)?

> [!quiz-input]
> ```text
> Ошибка шлюза поднимается на границу HTTP-запроса. Стек нужно записать
> в одном событии с безопасным кодом операции и correlationId. Глобальный
> обработчик ошибок уже отвечает клиенту. Как избежать двойной регистрации
> и сохранить цепочку причин исключения?
> ```

Главное правило одно: **передавайте исключение последним аргументом в `log.error(...)`**, а не вклеивайте `e.getMessage()` в строку. `SLF4J` распознаёт `Throwable` в хвосте и печатает полный stack trace со всеми вложенными причинами (`caused by`). Проверьте, что диагностируемое исключение и безопасный контекст допустимы к выводу. Если же вы пишете только `getMessage()`, теряется тип исключения, причина и место – а это и есть самое ценное для отладки.

Сравнение правильного и двух типичных ошибочных подходов:

```java
// Единственная регистрация на границе обработки запроса
log.error("Failed to process order orderId={}", orderId, exception);

// Только строка сообщения
log.error("Failed: " + exception.getMessage());

// Сообщение и отдельная запись в stderr
log.error("Failed to process order");
exception.printStackTrace();
```

Добавление контекста через `MDC` перед логированием:

```java
@Slf4j
public class PaymentService {

    public void processPayment(PaymentRequest request) {
        var previous = MDC.getCopyOfContextMap();
        MDC.put("orderId", request.getOrderId());
        try {
            gateway.charge(request);
        } catch (PaymentGatewayException e) {
            // Контекст из MDC автоматически попадёт в JSON лог
            log.error("Payment failed for gateway={}", request.getGateway(), e);
            throw e;
        } finally {
            MDC.setContextMap(previous);
        }
    }
}
```

**Плюс структурированного формата.** `LogstashEncoder` кладёт stack trace в отдельное поле `stack_trace`, а не размазывает по многим строкам. Благодаря этому в `Kibana` одна ошибка — это одна запись с полным трейсом внутри, по которой удобно искать и фильтровать (многострочный текстовый stack trace, наоборот, ломает парсинг — см. третий «неправильный» пример выше).

Если сервис пробрасывает исключение, договоритесь, кто единожды записывает стек. В примере запись в catch допустима, если глобальный обработчик только формирует ответ и не повторяет этот стек. Иначе оставьте регистрацию обработчику и перенесите безопасный контекст к его границе.

## Q18. Что такое Markers в SLF4J/Logback и когда их использовать?

> [!quiz-input]
> ```text
> Один логгер order обрабатывает два события INFO: обычная запись о заказе
> и запись для аудита. Имя логгера и уровень менять нельзя. Нужно отличить
> их независимо от текста сообщения, чтобы направить второе отдельно.
> Как передать признак категории?
> ```

`Markers` — это именованные метки, которые навешиваются на отдельную запись лога, чтобы потом её можно было выделить из общего потока. Маркер не зависит от уровня и логгера: запись `INFO` с маркером `AUDIT` можно отправить в отдельный файл или индекс, не меняя её уровень.

Главный сценарий — маршрутизация. Например, audit-события надо хранить год в отдельном файле, security-события — слать в SIEM. Логировать их через отдельные классы-логгеры неудобно, а маркер позволяет пометить запись прямо на месте и развести потоки на уровне конфигурации `Logback` (фильтр `OnMarkerEvaluator`) или запросом в `ELK`.

```java
@Slf4j
public class AuditService {

    private static final Marker AUDIT = MarkerFactory.getMarker("AUDIT");
    private static final Marker SECURITY = MarkerFactory.getMarker("SECURITY");

    public void logUserLogin(String userId, String ip) {
        log.info(AUDIT, "User login userId={} ip={}", userId, ip);
    }

    public void logAccessDenied(String userId, String resource) {
        log.info(SECURITY, "Access denied userId={} resource={}", userId, resource);
    }
}
```

Маршрутизация по маркеру в `logback-spring.xml`:

```xml
<configuration>
    <appender name="AUDIT_FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>/var/log/myapp/audit.log</file>
        <!-- Фильтр: только записи с маркером AUDIT -->
        <filter class="ch.qos.logback.core.filter.EvaluatorFilter">
            <evaluator class="ch.qos.logback.classic.boolex.OnMarkerEvaluator">
                <marker>AUDIT</marker>
            </evaluator>
            <onMatch>ACCEPT</onMatch>
            <onMismatch>DENY</onMismatch>
        </filter>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <fileNamePattern>/var/log/myapp/audit.%d{yyyy-MM-dd}.log</fileNamePattern>
            <maxHistory>365</maxHistory>
        </rollingPolicy>
        <encoder class="net.logstash.logback.encoder.LogstashEncoder" />
    </appender>

    <root level="INFO">
        <appender-ref ref="CONSOLE" />
        <appender-ref ref="AUDIT_FILE" />
    </root>
</configuration>
```

Trade-off: чем больше маркеров, тем выше сложность конфигов; начинайте с 2-3 категорий (`AUDIT`, `SECURITY`, `BUSINESS`).

Фильтр на `AUDIT_FILE` принимает только событие с маркером AUDIT. Событие того же INFO без маркера в этот файл не попадёт. Маркер сам не делает запись атомарной с бизнес-операцией и не ограничивает другие аппендеры, куда та же запись также может попасть.

## Q19. Как настроить логирование по компонентам (пакетам)?

> [!quiz-input]
> ```xml
> <configuration>
>     <!-- Собственных уровней у com.shop.pay.Client и com.shop.cart.Cart нет.
>          Общий порог у CONSOLE и дополнительные фильтры отсутствуют.
>          Проверить: com.shop.pay.Client INFO и com.shop.cart.Cart DEBUG. -->
>     <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
>         <encoder><pattern>%level %logger - %msg%n</pattern></encoder>
>     </appender>
>     <logger name="com.shop" level="DEBUG"/>
>     <logger name="com.shop.pay" level="WARN"/>
>     <root level="INFO"><appender-ref ref="CONSOLE"/></root>
> </configuration>
> ```

В `Logback` уровень задаётся не на весь сервис, а на конкретный логгер — обычно это имя пакета или класса. Работает это благодаря иерархии: логгеры образуют дерево по точкам в имени, и дочерний пакет наследует уровень родителя, если для него не задано своё значение.

Что это даёт на практике: можно поднять детализацию точечно — `DEBUG` на один проблемный класс `com.myapp.service.PaymentService`, оставив остальное на `INFO`. Корневой логгер (`root`) задаёт уровень по умолчанию для всего, что не переопределено.

```xml
<configuration>
    <!-- Собственных уровней у com.shop.pay.Client и com.shop.cart.Cart нет.
         Общий порог у CONSOLE и дополнительные фильтры отсутствуют.
         Проверить: com.shop.pay.Client INFO и com.shop.cart.Cart DEBUG. -->
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder><pattern>%level %logger - %msg%n</pattern></encoder>
    </appender>
    <logger name="com.shop" level="DEBUG"/>
    <logger name="com.shop.pay" level="WARN"/>
    <root level="INFO"><appender-ref ref="CONSOLE"/></root>
</configuration>
```

Динамическая смена уровня в рантайме через `Spring Boot Actuator`:

```bash
# Просмотр текущего уровня
curl http://localhost:8080/actuator/loggers/com.myapp.service

# Установка DEBUG для конкретного пакета
curl -X POST http://localhost:8080/actuator/loggers/com.myapp.service \
  -H 'Content-Type: application/json' \
  -d '{"configuredLevel": "DEBUG"}'
```

**Подводный камень.** Включать `DEBUG` на корневом логгере в prod ради одной проблемы — антипаттерн: это лавина шума со всех библиотек, риск утечки данных и перегруз хранилища. Всегда опускайте уровень точечно по пакету, который реально расследуете, и через `Actuator` (Q33), а не правкой конфига с рестартом.

У `com.shop.pay.Client` ближайший заданный предок `com.shop.pay` с WARN, поэтому INFO отбрасывается. `com.shop.cart.Cart` наследует DEBUG от `com.shop`, DEBUG проходит. Уровень root INFO не повторяет проверку для унаследованного аппендера. Порог самого аппендера мог бы дать второй фильтр, но в примере его нет.

## Q20. Как не раздувать логи при высокой нагрузке?

> [!quiz-input]
> ```text
> SLF4J 2.x, DEBUG для логгера отключён. safeSummary(payload) требует
> дорогого обхода структуры и возвращает уже безопасное описание.
> При включении DEBUG описание должно появляться в сообщении.
> Как сформировать вызов так, чтобы при отключённом DEBUG обхода не было?
> ```

Объём логов под нагрузкой бьёт по двум фронтам: по latency приложения (каждый лог — это работа на hot path) и по стоимости хранилища. Меры ниже даны по приоритету — от «бесплатных и всегда» до ситуативных.

Самая частая ошибка джуниоров — конкатенация строк: `log.debug("..." + obj)` собирает строку и вызывает `toString()` **всегда**, даже когда `DEBUG` выключен и запись никуда не пойдёт. Параметризованный вызов `log.debug("...", obj)` откладывает форматирование до момента, когда уровень реально активен.

```java
// 1. Параметризованные вызовы — НЕ конкатенация
log.debug("User {} ordered {}", userId, orderId);        // правильно
log.debug("User " + userId + " ordered " + orderId);     // неправильно — строка создаётся всегда

// 2. Guard-условие для дорогих вычислений
if (log.isDebugEnabled()) {
    log.debug("Summary: {}", safeSummary(payload));
}

// 3. Rate-limited логирование для повторяющихся ошибок
private final RateLimiter logLimiter = RateLimiter.create(1.0);  // 1 раз/сек

public void handleEvent(Event event) {
    try {
        process(event);
    } catch (Exception e) {
        if (logLimiter.tryAcquire()) {
            log.error("Processing failed eventType={}", event.getType(), e);
        }
        throw e;
    }
}
```

| Мера | Эффект | Когда применять |
|---|---|---|
| Параметризация | Избежать аллокации строк | Всегда |
| Sampling | Снизить объём в N раз | Высокая нагрузка, `DEBUG`/`INFO` |
| Async appender | Не блокировать бизнес-поток | Запись в файл/сеть |
| Уровни библиотек | Убрать шум | Всегда в prod |
| Rate limiting | Не заливать при шторме ошибок | Error storms |

Операционный критерий: контролируйте расход хранилища и `ingestion lag` до и после включения sampling/async.

В SLF4J 2 при отключённом DEBUG fluent builder не вызывает `Supplier`:

```java
log.atDebug().addArgument(() -> safeSummary(payload)).log("Summary {}");
```

Если обычный `safeSummary` стоит 2 мс, то 500 вызовов в секунду вычисляют примерно 1000 мс работы на секунду даже при выключенном DEBUG. Guard `isDebugEnabled()` или fluent supplier с отключённым уровнем убирают это вычисление. При включённом DEBUG более поздний отказ аппендера не гарантирует, что Supplier остался невыполненным.

## Q21. Что такое audit log и чем он отличается от application log?

> [!quiz-input]
> ```text
> Администратор меняет роль. Запись аудита должна пережить падение
> после commit изменения роли, но до отправки в центральное хранилище.
> На повторной доставке одного изменения получатель не должен создавать дубль.
> Как связать запись события с изменением роли?
> ```

Audit log фиксирует существенные действия: кто изменил роль, какой объект затронут, когда это случилось и каков исход. Application log помогает диагностировать выполнение. У аудита отдельно определяют схему, доступ, срок хранения и правила удаления. Записи защищают от изменений в пределах установленного периода. Срок зависит от цели и применимых требований.

| Аспект | Application log | Audit log |
|---|---|---|
| Цель | Диагностика работы | Восстановление действий и изменений |
| Состав | Разрешённый диагностический контекст | Actor, действие, объект, итог, время, eventId |
| Хранение | По эксплуатационной цели | По цели аудита и применимым правилам |
| Доступ | Команда сопровождения | Уполномоченные роли по политике |

Для смены роли фиксируем изменение и намерение доставить событие одной транзакцией:

```java
@Transactional
public void changeRole(RoleChange change, Actor actor) {
    roleRepository.updateRole(change.subjectId(), change.newRole());
    auditOutbox.insert(new AuditEvent(
        UUID.randomUUID(), actor.id(), change.subjectId(), "ROLE_CHANGED", clock.instant()));
}
```

После commit отдельный отправитель читает запись outbox, отправляет её и отмечает доставленной после устойчивого подтверждения приёмника. При падении до ACK запись остаётся кандидатом на повтор. Если приёмник сохранил событие, но ACK потерялся, повтор имеет тот же `eventId`. На приёмнике уникальный `eventId` и запись аудита фиксируются атомарно. Если транзакция смены роли откатилась, события успешного изменения нет. Отказ или попытку можно фиксировать отдельной операцией, если это требует политика.

Отдельный именованный логгер полезен для поиска и маршрутизации, а маркер добавляется только при явном вызове с `Marker` (см. Q18). Обычный `info` после commit не заменяет outbox для заданной гарантии.

## Q22. Как логировать в многопоточном и асинхронном коде?

> [!quiz-input]
> ```text
> При отправке задачи MDC вызывающего потока содержит correlationId=A.
> Worker может уже иметь correlationId=worker и component=reports. Исполнитель
> также может выполнить задачу на вызывающем потоке. Задача меняет MDC и падает.
> Что должно быть видно в задаче и после неё на том же выполнявшем потоке?
> ```

Проблема та же, что в Q7: `MDC` живёт в `ThreadLocal`, поэтому при передаче работы в другой поток (`@Async`, `CompletableFuture`, `ExecutorService`) контекст в новом потоке пуст — `correlationId` и `traceId` пропадают из логов асинхронной части.

Принцип решения везде одинаков: **снять копию `MDC` при передаче задачи, установить её на выполняющем потоке и в `finally` вернуть его прежнюю карту**. Различается только то, куда вставить эту обёртку. Три уровня – от самого автоматического к самому ручному:

- **`TaskDecorator`** — для `@Async` и Spring-исполнителей, прозрачно для бизнес-кода (см. Q7).
- **Ручная передача** — для разовых `CompletableFuture`, где декоратора нет.
- **Обёртка `Executor`** — когда хотите один раз обернуть пул и забыть.

```java
// 1. TaskDecorator для @Async (см. Q7)

// 2. CompletableFuture — ручная передача MDC
public CompletableFuture<Result> processAsync(Request request) {
    Map<String, String> mdcContext = MDC.getCopyOfContextMap();
    return CompletableFuture.supplyAsync(() -> {
        var previous = MDC.getCopyOfContextMap();
        try {
            MDC.setContextMap(mdcContext);
            return doProcess(request);
        } finally {
            MDC.setContextMap(previous);
        }
    }, executor);
}

// 3. Обёртка для ExecutorService
public class MdcAwareExecutor implements Executor {
    private final Executor delegate;

    public MdcAwareExecutor(Executor delegate) {
        this.delegate = delegate;
    }

    @Override
    public void execute(Runnable command) {
        Map<String, String> ctx = MDC.getCopyOfContextMap();
        delegate.execute(() -> {
            var previous = MDC.getCopyOfContextMap();
            try {
                MDC.setContextMap(ctx);
                command.run();
            } finally {
                MDC.setContextMap(previous);
            }
        });
    }
}
```

Критично для надёжности: любое решение по `MDC` в async-коде должно сопровождаться тестом на потерю контекста.

В задаче виден A. После неё worker получает обратно `correlationId=worker` и `component=reports`. Если исполнитель вызвал задачу синхронно, сработает то же правило и карта вызывающего потока сохранится. Для цепочки futures применяйте перенос в каждой точке смены исполнителя.

## Q23. Как интегрировать логи с метриками (Micrometer, Prometheus)?

> [!quiz-input]
> ```text
> Prometheus получает накопительный counter log_events_total.
> Метки: service, instance, level. Для service="order-service" есть две реплики.
> Нужно одно число: суммарное среднее количество событий ERROR в секунду
> по всем репликам этого сервиса за последние 5 минут.
> Реплики перезапускаются независимо, поэтому отдельные счётчики сбрасываются.
> Какой запрос нужен?
> ```

Логи описывают отдельные факты, а метрики показывают их частоту в заданной группе. `service` и время помогают открыть соседний поток логов. Для перехода к одному запросу нужна ссылка на trace, например exemplar с `traceId` у измерения при поддержке реестром и форматом экспорта. Добавлять traceId в метки обычного счётчика не следует.

Для заданного результата Prometheus сначала вычисляет `rate` отдельно у каждой серии, учитывая сбросы счётчика. Затем складывает скорости всех реплик:

```promql
sum by (service) (rate(log_events_total{level="ERROR", service="order-service"}[5m]))
```

Единица результата: события ERROR в секунду по сервису. Если скорости реплик после учёта сброса равны 2 и 3, сервис выдаёт 5 событий/с. `increase` на том же окне оценивает число событий за пять минут. `avg` по репликам даёт среднюю скорость одной наблюдаемой реплики. При отсутствии годных рядов результата запроса нет. Ноль означает, что на наблюдаемых рядах прироста не было. [Prometheus rate](https://prometheus.io/docs/prometheus/latest/querying/functions/#rate)

Пример для Spring Boot 3.5, Logback 1.5 и Micrometer. Настройка присоединяет один аппендер к root и снимает его при закрытии контекста:

```java
@Component
public class LogEventCounters {
    private final ch.qos.logback.classic.Logger root;
    private final AppenderBase<ILoggingEvent> appender;

    public LogEventCounters(MeterRegistry registry,
            @Value("${spring.application.name}") String service) {
        var errors = Counter.builder("log.events")
            .tags("service", service, "level", "ERROR").register(registry);
        var warnings = Counter.builder("log.events")
            .tags("service", service, "level", "WARN").register(registry);

        var context = (LoggerContext) LoggerFactory.getILoggerFactory();
        root = context.getLogger(org.slf4j.Logger.ROOT_LOGGER_NAME);
        appender = new AppenderBase<>() {
            @Override
            protected void append(ILoggingEvent event) {
                if (event.getLevel() == Level.ERROR) errors.increment();
                if (event.getLevel() == Level.WARN) warnings.increment();
            }
        };
        appender.setContext(context);
        appender.setName("LOG_EVENT_COUNTERS");
    }

    @PostConstruct
    public void start() {
        appender.start();
        root.addAppender(appender);
    }

    @PreDestroy
    public void stop() {
        root.detachAppender(appender);
        appender.stop();
    }
}
```

Счётчик относится к событиям, дошедшим до этого аппендера. Для логгера с `additivity=false` потребуется явная настройка маршрута. Метку `instance` в примере проставляет Prometheus при scrape. Как готовую альтернативу используйте `LogbackMetrics` Micrometer, сверив его имена метрик и метки, например `logback.events` и `level`. Бизнес-счётчик отказов лучше повышать в месте операции независимо от правил логирования.

```logql
{service="order-service"} | json | level="ERROR" | traceId != ""
```

Запрос LogQL выше помогает найти логи за тот же интервал. Само появление непустого `traceId` у найденной строки не привязывает строку к конкретной точке метрики. [Micrometer Logback](https://docs.micrometer.io/micrometer/reference/reference/logging.html)

## Q24. Что такое централизованное логирование и какие риски?

> [!quiz-input]
> ```text
> Центральный приёмник недоступен 20 минут. Один агент читает поток
> до 2 MB/с (десятичные MB), в этот интервал агент может перезапуститься.
> Запросы приложения блокировать нельзя. После восстановления нужно
> доставить события. Источник ротирует файлы и не хранит их бесконечно.
> Как организовать сохранение и повторное чтение или отправку?
> ```

Централизованное логирование — это сбор логов со всех узлов в одно общее хранилище (`ELK`, `Loki`). Это необходимость для микросервисов (см. Q12), но «одно хранилище для всего» создаёт новые риски, про которые и спрашивают на собеседовании.

Четыре главных риска и меры против каждого:

- **Сетевые потери** – при разрыве связи логи не доезжают. Для повторной доставки нужны устойчивое состояние позиции и доступные исходные данные либо уже сохранённая дисковая очередь.
- **Стоимость хранения** — единый поток со всех сервисов растёт лавинообразно. Лечится retention + sampling.
- **SPOF (точка отказа)** — упал агрегатор, и наблюдаемость пропала у всех сразу. Лечится HA-кластером с репликами.
- **Безопасность** — в одном месте собраны логи всех систем, включая чувствительные. Лечится шифрованием (in transit + at rest) и RBAC.

```mermaid
graph TD
    subgraph Risks[Риски централизованного логирования]
        R1[Сетевые потери]
        R2[Стоимость хранения]
        R3[SPOF агрегатора]
        R4[Безопасность данных]
    end

    subgraph Mitigations[Меры]
        R1 --> M1[Буфер на агенте]
        R2 --> M2[Retention + Sampling]
        R3 --> M3[HA кластер + реплики]
        R4 --> M4[Шифрование + RBAC]
    end
```

Эти же меры в развёрнутом виде:

1. **Буферизация на агенте.** Окно 20 мин при 2 MB/с даёт 2400 MB, то есть 2,4 GB полезной нагрузки. Диск должен вместить этот объём плюс метаданные, запас и другие записи на том же носителе. Храните очередь и registry на переживающем рестарт томе, а исходные файлы удерживайте до чтения и устойчивой передачи. Позицию возобновления привязывайте к сохранению или подтверждению, чтобы не пропустить непринятые записи.
2. **Retention политики** — автоматическое удаление старых данных (см. Q16).
3. **High Availability** — кластер `Elasticsearch` с репликами, чтобы падение одного узла не останавливало приём логов.
4. **Контроль доступа** — `RBAC` в `Kibana`, шифрование in transit и at rest.

**Эмпирическое правило.** Заранее решите, что делает система при недоступности агрегатора: буферизует на диск (надёжно, но ест место), деградирует молча или теряет логи. Это проектное решение, а не то, что вы хотите обнаружить во время инцидента.

В Filebeat настройка может выглядеть так:

```yaml
queue.disk:
  path: "${path.data}/diskqueue"
  max_size: 4GB
```

4 GB в примере включают запас, достаточность которого проверяется на живом потоке. Если очередь заполнена, чтение может остановиться, а ротация способна уничтожить ещё не считанные строки. Утверждение о доставке относится к ограниченному окну, достаточному диску и сохранённым исходникам до устойчивого чтения. REST-запрос приложения не ждёт удалённого приёмника, но локальный sink и лимиты диска требуют своей политики.

После перезапуска агент восстанавливает свой registry и дисковую очередь. Если приёмник принял batch, но ACK потерялся, возможен повтор. Идентификатор события нужен для дедупликации там, где повтор недопустим. ACK от промежуточного Logstash означает подтверждение на границе его входа, а не доказательство индексации в Elasticsearch. [Filebeat delivery](https://www.elastic.co/docs/reference/beats/filebeat/how-filebeat-works) · [Filebeat queue.disk](https://www.elastic.co/docs/reference/beats/filebeat/configuring-internal-queue#queue-disk)

## Q25. (!) Как выбрать стратегию логирования для нового микросервиса?

> [!quiz-input]
> ```text
> Новый Spring Boot-сервис работает в Kubernetes. На узлах уже есть агент,
> он читает stdout/stderr. Централизованный поиск требует traceId отдельным
> JSON-полем. Технические INFO могут теряться при перегрузе, аудит обязателен.
> Какие формат, маршрут и правила задать для этих двух потоков?
> ```

Это синтезирующий вопрос: интервьюер проверяет, сложилась ли у вас целостная картина из отдельных тем. Сильный ответ — это короткий чеклист, который вы проходите при заведении любого сервиса, а не импровизация.

Чеклист стартует с главного вопроса — **есть ли общий logging-starter** (Q11)? Если да — подключаете и почти всё работает из коробки; если нет — заводите `logback-spring.xml` по образцу. Дальше по шагам: имя сервиса → `JSON` в prod → `MDC` с `traceId`+`correlationId` → уровни (`INFO` prod / `DEBUG` dev) → маскирование PII → async appender в prod → интеграция с агрегатором.

```mermaid
graph TD
    A[Новый микросервис] --> B{Есть общий starter?}
    B -->|Да| C[Подключить logging-starter]
    B -->|Нет| D[Создать logback-spring.xml]

    C --> E[Настроить service name]
    D --> E

    E --> F[Формат: JSON в prod]
    F --> G[MDC: traceId + correlationId]
    G --> H[Уровни: INFO prod / DEBUG dev]
    H --> I[Маскирование PII]
    I --> J[Async appender для prod]
    J --> K[Интеграция с агрегатором]
```

Пример полного `logback-spring.xml` для нового сервиса:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <springProperty scope="context" name="APP_NAME" source="spring.application.name" />
    <springProperty scope="context" name="APP_ENV" source="spring.profiles.active" defaultValue="dev" />

    <!-- Консольный аппендер для dev -->
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>%d{HH:mm:ss.SSS} [%thread] [%X{traceId:-}] [%X{correlationId:-}] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>

    <!-- JSON аппендер для prod -->
    <appender name="JSON_CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="net.logstash.logback.encoder.LogstashEncoder">
            <customFields>{"service":"${APP_NAME}","env":"${APP_ENV}"}</customFields>
            <fieldNames>
                <timestamp>@timestamp</timestamp>
                <version>[ignore]</version>
            </fieldNames>
        </encoder>
    </appender>

    <!-- Async обёртка -->
    <appender name="ASYNC_JSON" class="ch.qos.logback.classic.AsyncAppender">
        <queueSize>2048</queueSize>
        <discardingThreshold>0</discardingThreshold>
        <neverBlock>true</neverBlock>
        <appender-ref ref="JSON_CONSOLE" />
    </appender>

    <!-- Dev профиль -->
    <springProfile name="dev">
        <root level="INFO">
            <appender-ref ref="CONSOLE" />
        </root>
        <logger name="com.myapp" level="DEBUG" />
    </springProfile>

    <!-- Prod профиль -->
    <springProfile name="prod">
        <root level="INFO">
            <appender-ref ref="ASYNC_JSON" />
        </root>
        <logger name="org.springframework" level="WARN" />
        <logger name="org.hibernate" level="WARN" />
        <logger name="org.apache.kafka" level="WARN" />
    </springProfile>
</configuration>
```

Практический выбор стратегии подтверждают метриками: объём логов/день, latency сервиса и MTTR по инцидентам.

Проверьте, что сборщик stdout извлекает `traceId` отдельным полем. Если для технических событий включён `neverBlock=true`, замерьте потери при полной очереди (Q14). Обязательный аудит сохраняйте устойчиво в транзакции операции и доставляйте с повтором (Q21).

## Q26. Что такое структурированное логирование и зачем JSON?

> [!quiz-input]
> ```text
> Приложение сейчас выводит сообщение об ошибке и затем несколько строк
> stack trace. Сборщик принимает ровно один физический ряд на событие.
> Нужны отдельные поля для кода операции, correlationId и стека, чтобы
> агрегатор мог парсить и сопоставлять записи. Что поменять в выводе?
> ```

Базовое определение — в Q3; здесь акцент на **внедрении в существующий ландшафт**. Ключевая мысль: `JSON` ценен не сам по себе, а как носитель управляемой схемы полей между сервисами — одинаковые ключи, одинаковые типы, и как следствие предсказуемые дашборды и алерты, которые работают для всех сервисов сразу.

Переводить весь зоопарк сервисов на `JSON` разом рискованно (можно сломать парсинг и дашборды), поэтому делают поэтапно — пилот, стандарт, масштабирование:

```mermaid
graph LR
    A[Этап 1: Пилот] --> B[Этап 2: Критичные сервисы]
    B --> C[Этап 3: Все сервисы]

    A1[1 сервис + JSON + Kibana] --> A
    B1[Стандарт полей + Starter] --> B
    C1[Линтер + Мониторинг] --> C
```

1. **Пилот** — один сервис переводим на `JSON`, проверяем парсинг в `Kibana`/`Grafana`
2. **Стандарт** — фиксируем обязательные поля (`service`, `traceId`, `env`, `version`), создаём starter
3. **Масштабирование** — все сервисы, мониторинг доли непарсимых событий

Пример добавления кастомных бизнес-полей через `StructuredArgument`:

```java
import static net.logstash.logback.argument.StructuredArguments.*;

log.info("Order created {}  {} {}",
    keyValue("orderId", orderId),
    keyValue("amount", amount),
    keyValue("currency", "RUB"));
```

Результат в `JSON`:

```json
{
  "message": "Order created orderId=12345 amount=999.99 currency=RUB",
  "orderId": "12345",
  "amount": 999.99,
  "currency": "RUB"
}
```

В рабочем выводе стек хранится как JSON-строка с экранированными `\n`. Один сериализованный JSON-объект занимает один физический ряд. При миграции проверяйте долю непарсимых рядов среди всех строк, прочитанных агентом для пилотного сервиса за интервал. Если строк не было, доля не определена; ноль при непустом входе означает, что ошибок разбора не было.

## Q27. Как организовать ротацию и хранение логов?

> [!quiz-input]
> ```text
> Приложение пишет stdout в Docker. На узле есть жёсткий бюджет диска
> под файлы контейнера. Доставленные записи в Loki нужны 30 дней независимо
> от того, когда удалится локальный файл. Где задать оба ограничения?
> ```

Где именно ротировать — зависит от способа деплоя, и это главное, что надо сказать. На классическом узле (VM) ротацией файла занимается само приложение через `Logback` `RollingFileAppender`. В контейнерах приложение **не** пишет в файл — оно пишет в stdout, а ротацией лог-файла контейнера управляет платформа (`Docker` log driver или `Kubernetes`). Смешивать эти подходы не нужно.

Конфигурация ротации на уровне `Docker` (демон сам режет json-file по размеру):

```json
{
  "log-driver": "json-file",
  "log-opts": {
    "max-size": "100m",
    "max-file": "5"
  }
}
```

Конфигурация `Loki` retention:

```yaml
# loki-config.yml
compactor:
  working_directory: /var/lib/loki/compactor
  retention_enabled: true
  delete_request_store: s3

limits_config:
  retention_period: 720h  # 30 дней

schema_config:
  configs:
    - from: 2024-01-01
      store: tsdb
      object_store: s3
      schema: v13
      index:
        prefix: loki_index_
        period: 24h
```

**Итог.** Локальная ротация (файл/контейнер) защищает диск узла от переполнения; retention в агрегаторе (`Loki retention_period`, ILM в `Elasticsearch`) управляет долгосрочным хранением и стоимостью. Дополнительно объём снижают sampling (Q9) и понижение уровня детализации для старых данных.

Каталог `working_directory` разместите на устойчивом томе Compactor, чтобы маркеры удаления пережили рестарт. Чанки удаляются асинхронно с `retention_delete_delay`, поэтому физическое удаление может завершиться позже настроенного срока хранения.

На VM вместо Docker используйте `RollingFileAppender` с отдельным пределом архивов и сроком, как в Q4. Локальный бюджет не заменяет retention в Loki. [Loki retention](https://grafana.com/docs/loki/latest/operations/storage/retention/) · [Docker json-file](https://docs.docker.com/engine/logging/drivers/json-file/)

## Q28. Как не логировать чувствительные данные (PII, пароли)?

> [!quiz-input]
> ```text
> DTO уже исключает password из toString и JSON-сериализации. Контроллер
> отдельно пишет сырое тело запроса в message и кладёт Authorization в MDC.
> Эти данные должны отсутствовать уже у источника. Какие пути вывода
> нужно изменить и как проверить фактическое событие?
> ```

Дополняет Q8 на уровне структурированных логов. Базовый принцип тот же — лучшая защита в том, чтобы секрет вообще не попал в сообщение. Но в `JSON`-логах есть удобный второй рубеж: маскировать значения по имени поля прямо в энкодере, так что даже случайно залогированный `password` уедет как `***`.

Исправьте оба вызова у источника. Вместо сырого тела передавайте разрешённые поля события, а Authorization удалите из MDC. Настройка ниже относится к Logstash Logback Encoder 8.1 с Jackson 2 и Logback 1.5 (например, Boot 3.5 с проверенными версиями зависимостей). `pathMask` выбирает значение по пути. `valueMask` заменяет совпавший фрагмент строки, поэтому страхует только форму `password=значение`. Для Encoder 9.0 на Jackson 3 конфигурацию сверяйте с документацией его линии.

Маскирование с `LogstashEncoder` через `MaskingJsonGeneratorDecorator` (режет по имени ключа и по пути в `JSON`):

```xml
<encoder class="net.logstash.logback.encoder.LogstashEncoder">
    <includeMdcKeyName>traceId</includeMdcKeyName>
    <includeMdcKeyName>correlationId</includeMdcKeyName>
    <jsonGeneratorDecorator class="net.logstash.logback.mask.MaskingJsonGeneratorDecorator">
        <pathMask>
            <path>password</path>
            <mask>***</mask>
        </pathMask>
        <valueMask>
            <value>(?i)password=[^\s,;]+</value>
            <mask>password=***</mask>
        </valueMask>
    </jsonGeneratorDecorator>
</encoder>
```

Аннотация `@ToString.Exclude` для Lombok:

```java
@Data
public class UserRequest {
    private String username;

    @ToString.Exclude  // Исключено только из сгенерированного toString()
    private String password;

    @ToString.Exclude
    private String creditCard;
}
```

Политика и обучение команды обязательны — технические меры не заменяют осознанного подхода к тому, что писать в лог.

Для проверки отправьте синтетический маркер в отдельном поле `password`, в `message` как `password=маркер` и в непредусмотренном ключе MDC `Authorization`. После сериализации первое поле и совпадение в тексте замаскированы, а ключ MDC исключён allowlist. Произвольный текст `message`, не совпавший с шаблоном, маскер не распознаёт. Проверяйте каналы вывода и исключения отдельно. [Encoder 8.1 Masking](https://github.com/logfellow/logstash-logback-encoder/blob/logstash-logback-encoder-8.1/README.md#masking)

## Q29. Что такое correlation ID и зачем он в логах?

> [!quiz-input]
> ```text
> Бизнес-операция create-42 выполняется повторно после ошибки.
> Первая попытка: trace t01, вторая: trace t02. Внутри каждой свой набор span.
> Нужен поиск всех событий обеих попыток и отдельно трассы каждой попытки.
> Какие идентификаторы должны остаться в журналах?
> ```

Суть та же, что в Q5: сквозной идентификатор запроса, по которому собираются логи всех сервисов. Здесь акцент на главном практическом выводе: `traceId` связывает события одной трассы. Micrometer Tracing при корректной инструментации создаёт этот ID и передаёт контекст между сервисами. Для объединения нескольких трасс одной бизнес-операции сохраняйте отдельный разрешённый ключ операции.

Настройка `Spring Boot 3` с `Micrometer Tracing` (`traceId` уже в `MDC`, остаётся вывести его в лог):

```yaml
# application.yml
spring:
  application:
    name: order-service

management:
  tracing:
    sampling:
      probability: 1.0

logging:
  pattern:
    level: "%5p [${spring.application.name},%X{traceId:-},%X{spanId:-}]"
```

Результат в логах:

```
2026-04-11 10:15:32  INFO [order-service,abc123def456,789xyz] OrderService - Order created
2026-04-11 10:15:32  INFO [order-service,abc123def456,111aaa] PaymentService - Payment processed
```

Для кастомного `Correlation ID` (если `traceId` не подходит) — см. фильтр в Q5.

В обоих запусках записывайте `operationId=create-42`. `traceId=t01` и `traceId=t02` разделяют попытки, а `spanId` разделяет операции внутри конкретной трассы. Если нужно восстановить порядок повторов, сохраняйте номер попытки отдельно. Не заменяйте `traceId` бизнес-ключом.

## Q30. Как связать логи с метриками и трейсами для расследования?

> [!quiz-input]
> ```text
> У точки на графике есть exemplar, её trace уже записан в Tempo.
> В этом trace несколько span одного сервиса. Требуется открыть логи
> точного проблемного span за соответствующий интервал времени.
> Какие связи и поля нужны для маршрута расследования?
> ```

Связующее звено — один и тот же `traceId`, который присутствует в логах, в трейсах и (через exemplars) в метриках. Именно общий идентификатор превращает три отдельных инструмента в единую систему расследования: из любого можно «перепрыгнуть» в другой по одному клику.

Логика расследования всегда идёт **от общего к частному**: метрики замечают, что что-то не так (аномалия), трейсы показывают, *где* в цепочке вызовов проблема, логи объясняют, *что именно* произошло. Зная этот маршрут, on-call инженер доходит от алерта до корневой причины за минуты.

```mermaid
graph LR
    A[Метрики<br>Prometheus/VictoriaMetrics] -->|exemplar с traceId| B[Трейсы<br>Jaeger/Tempo]
    B -->|traceId| C[Логи<br>Loki/Elasticsearch]
    C -->|timestamp + service| A

    style A fill:#e1f5fe
    style B fill:#f3e5f5
    style C fill:#e8f5e9
```

Последовательность расследования инцидента:

1. **Метрики** показывают аномалию (рост p99 latency, увеличение error rate)
2. **Трейсы** за аномальный период — находим проблемный трейс
3. **Логи** по `traceId` — видим полную картину по всем сервисам

Пример в `Grafana` — `LogQL` запрос по `traceId` из трейса:

```logql
{service="order-service"} | json | traceId="abc123def456"
```

Exemplars в `Micrometer` для связи метрик с трейсами:

```java
@Bean
public TimedAspect timedAspect(MeterRegistry registry) {
    return new TimedAspect(registry);
}

@Timed(value = "order.processing.time", extraTags = {"type", "create"})
public Order createOrder(OrderRequest request) {
    // Таймер регистрируется при настроенном TimedAspect
    return orderRepository.save(mapToEntity(request));
}
```

Финальная проверка стратегии: переход «метрика -> трейс -> лог» должен занимать минуты и быть воспроизводимым для on-call. Подробнее о полной [наблюдаемости систем](observability-interview.md).

`@Timed` сам по себе не добавляет exemplar. Нужны активный контекст, подходящий реестр Prometheus, поддержка exemplars в формате экспорта и в сборщике, а также реально сохранённая трасса. В заданном сценарии trace уже найден: возьмите `traceId` и `spanId` нужного span, ограничьте логи его сервисом и временем и проверьте совпадение обоих полей в одной записи. [Spring Boot exemplars](https://docs.spring.io/spring-boot/3.5/reference/actuator/metrics.html#actuator.metrics.export.prometheus)

## Q31. Как собирать логи в Kubernetes с Fluentd / Fluent Bit?

> [!quiz-input]
> ```text
> Кластер Kubernetes, containerd, журналы контейнеров на узлах в формате CRI.
> Нужно собирать stdout/stderr всех локальных контейнеров без изменений
> манифестов приложений. На каждом подходящем узле нужен ровно один агент,
> включая новые узлы. Агенту нужны namespace и pod name.
> Как развернуть сбор и соединить входные файлы с метаданными?
> ```

В Kubernetes приложение пишет в stdout и stderr. Container runtime сохраняет записи на узле. Обычно `/var/log/containers/*.log` содержит ссылки на файлы в `/var/log/pods`. Kubelet управляет ротацией контейнерных журналов; агент читает файлы, обогащает записи метаданными и отправляет их. В постановке задачи нужен один агент на каждый подходящий узел, включая узлы, появившиеся позднее. Это соответствует DaemonSet с согласованными селекторами и tolerations.

```mermaid
graph LR
    subgraph Node[Узел Kubernetes]
        A[Pod A stdout] --> CRI[Файлы CRI]
        B[Pod B stderr] --> CRI
        CRI --> F[Агент узла]
    end
    F --> S[Хранилище]
```

| Паттерн | Когда | Пример |
|---------|-------|--------|
| `DaemonSet` | Один агент на каждый подходящий узел, сбор стандартных контейнерных файлов | Fluent Bit, Fluentd |
| `Sidecar` | У отдельного pod специальный файловый источник или конфигурация | Агент с общим томом pod |
| Прямая отправка | Приложение управляет своим транспортом и отказами доставки | Прямой TCP-вывод в Logstash |

Пример `fluent-bit.conf` для Fluent Bit 4.x, Kubernetes и containerd:

```ini
[SERVICE]
    Flush         1
    storage.path  /var/lib/fluent-bit/buffer

[INPUT]
    Name              tail
    Path              /var/log/containers/*.log
    Tag               kube.*
    multiline.parser  cri
    DB                /var/lib/fluent-bit/tail-containers.db
    storage.type      filesystem

[FILTER]
    Name              kubernetes
    Match             kube.*
    Kube_URL          https://kubernetes.default.svc:443
    Kube_Tag_Prefix   kube.var.log.containers.
    Merge_Log         On
    Merge_Log_Key     app
    Keep_Log          Off
    K8S-Logging.Exclude Off

[OUTPUT]
    Name              loki
    Match             kube.*
    Host              loki.monitoring.svc
    Port              3100
    Labels            job=fluentbit
```

Tail раскрывает `*` в теге по пути файла с точками вместо разделителей. Для `/var/log/containers/orders-0_prod_api-<container-id>.log` получается тег `kube.var.log.containers.orders-0_prod_api-<container-id>.log`. После снятия префикса штатный обработчик имени получает pod `orders-0`, namespace `prod` и контейнер `api`. Kubernetes filter обращается за метаданными и помещает их в `kubernetes.namespace_name` и `kubernetes.pod_name`. Для корректного JSON `Merge_Log_Key app` помещает прикладные поля под `app`; при неуспешном разборе исходное поле log сохраняется.

В манифесте DaemonSet смонтируйте `/var/log/containers` и `/var/log/pods` как read-only с теми же путями, чтобы ссылки разрешались. На узлах с другой раскладкой смонтируйте фактические цели ссылок. Предоставьте ServiceAccount с разрешениями чтения метаданных pod и namespace (`get/list/watch` по политике оператора), доступом к API и служебным CA. `/var/lib/fluent-bit` должен быть доступным на запись томом узла, переживающим рестарт pod агента. База Tail хранит позиции, а буфер хранит уже прочитанные записи. Перенос на новый узел, потеря тома и удаление ротированных исходников выходят за эту гарантию. Выход для рабочего кластера требует настроенного TLS и аутентификации по политике хранилища.

Для Docker JSON-формата выберите парсер `docker`, а не `cri`. Выше используется фиксированная метка `job`, метаданные остаются в записи. `K8S-Logging.Exclude Off` сохраняет требование собирать все местные контейнеры. [Fluent Bit Tail](https://docs.fluentbit.io/manual/data-pipeline/inputs/tail) · [Kubernetes filter](https://docs.fluentbit.io/manual/data-pipeline/filters/kubernetes) · [Kubernetes Logging](https://kubernetes.io/docs/concepts/cluster-administration/logging/)

## Q32. Что такое Grafana Loki и чем он отличается от ELK?

> [!quiz-input]
> ```text
> Потоки Loki уже размечены service="order-service" и env="prod".
> В JSON события есть traceId. Нужно точно найти один ID t42 внутри
> этих потоков. Каждый запрос имеет свой ID, новых меток с ID создавать
> нельзя. Какой подход к поиску выбрать?
> ```

`Grafana Loki` — это система хранения логов с принципиально иной архитектурой, чем `Elasticsearch`: она индексирует **только метки** (`labels` — `service`, `level`, namespace), а само содержимое логов хранит сжатыми чанками без полнотекстового индекса. Слоган разработчиков — «как Prometheus, но для логов».

Логи отбирают по времени и меткам, затем проверяют содержимое подходящих чанков. При выборе хранилища измеряйте объём чтения и стоимость своих запросов. Уникальный traceId в метках создаёт множество мелких потоков.

```mermaid
graph LR
    subgraph ELK
        FB1[Filebeat] --> LS[Logstash]
        LS --> ES[Elasticsearch<br/>полнотекстовый индекс]
        ES --> KB[Kibana]
    end

    subgraph GrafanaStack
        PT[Alloy] --> LK[Loki<br/>индексирует метки]
        LK --> GF[Grafana]
    end
```

Для поиска по тексту Elasticsearch может использовать инвертированный индекс по полям типа `text`. В Loki сначала сузьте поток по меткам. Оба источника можно подключить к Grafana.

Фрагмент конфигурации Loki с объектным хранилищем S3 и индексом TSDB

```yaml
# loki-config.yml
compactor:
  retention_enabled: true
  delete_request_store: s3

limits_config:
  retention_period: 720h   # 30 дней по умолчанию
  # Дольше для audit-логов — задаётся per-stream через stream selectors

schema_config:
  configs:
    - from: 2024-01-01
      store: tsdb
      object_store: s3
      schema: v13
      index:
        prefix: loki_index_
        period: 24h
```

`LogQL` запросы в `Grafana`:

```logql
# Все ERROR за последний час с traceId
{service="order-service", env="prod"} |= "ERROR" | json | traceId != ""

# Rate ошибок по сервису
rate({env="prod"} |= "ERROR" [5m])
```

Выбор: `ELK` — если нужен полнотекстовый поиск по payload и сложные агрегации; `Loki` — если приоритет cost-эффективность и интеграция с `Grafana`/`Prometheus`.

В заданном сценарии запрос `{service="order-service", env="prod"} | json | traceId="t42"` сначала ограничивает набор потоков, затем сравнивает разобранное поле с точным ID. Выбор диапазона времени остаётся частью запроса. Trace ID в метках увеличил бы число потоков пропорционально числу комбинаций меток и уникальных запросов.

## Q33. Как динамически менять уровень логирования без рестарта (Actuator, JMX)?

> [!quiz-input]
> ```text
> На затронутой JVM исходный GET /actuator/loggers/com.myapp.service
> показывает configuredLevel=null, effectiveLevel=INFO. Временно нужен DEBUG
> только для этого логгера. После расследования он снова должен наследовать
> уровень родителя, даже если родитель к тому времени изменится. Что сделать?
> ```

Зачем это вообще нужно: уровень логирования в `Logback` обычно фиксируется в конфиге на старте, но в prod перезапускать сервис ради включения `DEBUG` для разовой отладки — недопустимо (теряем трафик, рестарт может скрыть саму проблему). Поэтому уровень меняют в рантайме. Три способа, от рекомендуемого к крайнему:

**1. Spring Boot Actuator (рекомендуется):**

```bash
# Просмотр текущего уровня пакета
curl http://localhost:8080/actuator/loggers/com.myapp.service

# Установка DEBUG без рестарта
curl -X POST http://localhost:8080/actuator/loggers/com.myapp.service \
  -H 'Content-Type: application/json' \
  -d '{"configuredLevel": "DEBUG"}'

# Удаление явного уровня пакета для перехода к наследованию
curl -X POST http://localhost:8080/actuator/loggers/com.myapp.service \
  -H 'Content-Type: application/json' \
  -d '{"configuredLevel": null}'
```

Настройка ниже разрешает изменение уровня. Ограничьте доступ на уровне авторизации и сети. Публикация endpoint сама по себе не проверяет права пользователя.

```yaml
management:
  endpoints:
    web:
      exposure:
        include: loggers
  endpoint:
    loggers:
      access: unrestricted
```

**2. JMX (для не-HTTP приложений):**

В Spring Boot включите JMX и экспорт `loggers` через `management.endpoints.jmx.exposure.include`. Проверьте зарегистрированный MBean и ограничьте доступ администраторами.

**3. Программное изменение.** Внутри административной операции можно вызвать `loggingSystem.setLogLevel(name, LogLevel.DEBUG)`. Для любого способа сохраните исходный `configuredLevel` и верните его после диагностики. Если он отсутствовал, снимите переопределение. Проверьте `effectiveLevel` на каждой затронутой реплике.

Сначала запомните `configuredLevel=null`, затем задайте DEBUG на этой JVM. По окончании снимите явную настройку POST с `{"configuredLevel":null}` в Boot 3.5; REST API также документирует пустой объект `{}`. Повторным GET проверьте, что `configuredLevel` снова отсутствует, а эффективный уровень соответствует текущему родителю. Установка явного INFO дала бы другой контракт наследования. [Spring Boot 3.5 Loggers](https://docs.spring.io/spring-boot/3.5/reference/actuator/loggers.html) · [Loggers REST API](https://docs.spring.io/spring-boot/api/rest/actuator/loggers.html)

## Q34. Как реализовать rate-limiting логов при шторме ошибок?

> [!quiz-input]
> ```text
> Два одновременных сбоя одной зависимости в одной JVM, ключ (dependency,errorCode)
> одинаков. На первые 30 с для этого ключа допустим только один вызов регистрации
> стека. Запись кеша за это время не вытесняется. Счётчик должен учесть оба сбоя,
> даже если разрешённая попытка записи затем отфильтрована аппендером.
> Как организовать допуск и счётчик?
> ```

Error storm — это когда одна сбойная зависимость (упал внешний API, отвалилась БД) порождает сотни тысяч **одинаковых** `ERROR` в секунду. Парадокс: логи, которые должны помочь, делают хуже — забивают хранилище, раздувают счёт и прячут другие, действительно новые ошибки в потоке дублей.

Ключевая идея всех приёмов — **не терять информацию, а схлопывать повторы**: первое вхождение ошибки логируем полностью со stack trace, остальные за окно времени либо считаем счётчиком, либо превращаем в метрику. Подходы от простого к надёжному:

**1. `RateLimiter` из Guava (простой счётчик):**

```java
@Slf4j
@Service
public class ExternalApiClient {
    private final Counter failures;

    ExternalApiClient(Counter failures) { this.failures = failures; }

    // Средняя скорость на экземпляр клиента
    private final RateLimiter errorLogLimiter = RateLimiter.create(1.0);

    public Response callApi(Request req) {
        try {
            return httpClient.send(req);
        } catch (IOException e) {
            failures.increment(); // внедрённый Counter для этой зависимости
            if (errorLogLimiter.tryAcquire()) {
                log.error("External API unavailable: host={}", req.getHost(), e);
            }
            throw new ServiceUnavailableException(e);
        }
    }
}
```

**2. Одна попытка записи на ключ в окне:**

```java
record FailureKey(String dependency, String errorCode) {}

private final Cache<FailureKey, Boolean> recentFailures = Caffeine.newBuilder()
    .expireAfterWrite(Duration.ofSeconds(30))
    .maximumSize(1000)
    .build();

void onFailure(FailureKey key, IOException failure) {
    failures.increment();
    if (recentFailures.asMap().putIfAbsent(key, Boolean.TRUE) == null) {
        log.error("Dependency={} errorCode={}", key.dependency(), key.errorCode(), failure);
    }
}
```

Ключи берутся из ограниченного набора зависимостей и кодов. Атомарная вставка разрешает один вызов логгера до истечения окна при отсутствии вытеснения. Обе ошибки увеличивают счётчик. Если аппендер подавил единственную разрешённую попытку, стеков на выходе будет ноль, а счётчик всё равно равен 2. При отдельной JVM действует её собственное окно. В отличие от глобального TurboFilter здесь допуск привязан к контролируемому вызову, а не к проверке уровня или к нескольким обращениям fluent API.

**3. Метрика вместо лога для высокочастотных событий:**

```java
// Не логируем каждую ошибку — считаем метрику
meterRegistry.counter("api.errors", "host", host).increment();
// Раз в минуту — один агрегированный лог
```

Ключ выбирают по предметной причине, поскольку один шаблон сообщения может соответствовать разным сбоям. Для диагностики отдельных зависимостей ограничивайте повторы по коду ошибки и имени зависимости из фиксированного набора. Учитывайте вытеснение из кеша и независимые лимиты реплик.

## Q35. Как связать distributed tracing с логами через traceId в OpenTelemetry?

> [!quiz-input]
> ```text
> В A активен span. A и B настроены на W3C. В захваченном исходящем HTTP
> из A нет traceparent. B принимает вызов и начинает новый trace, хотя
> локальные логи обоих сервисов содержат свои traceId.
> Где восстановить передачу контекста, чтобы B продолжал trace A?
> ```

Инструментированный клиент внедряет контекст активного span в `traceparent`. Сервер извлекает контекст и продолжает trace новым span. Для связки нужны также вывод ID в логах и настройка перехода из Tempo в Loki. Выборка трейсов и доставка логов независимы.

В Spring Boot 4 для OTLP есть `org.springframework.boot:spring-boot-starter-opentelemetry`. В примере ниже для Boot 3 предполагается установленный Actuator. В обоих случаях используйте настроенные Boot строители HTTP-клиентов.

```mermaid
graph LR
    A[Service A] -->|W3C traceparent| B[Service B]
    A -->|OTLP traces| C[OTel Collector]
    B -->|OTLP traces| C
    C --> T[Tempo]
    A -->|JSON stdout| L[Log agent]
    B -->|JSON stdout| L
    L --> K[Loki]
    T -->|Поиск по traceId| K
```

Настройка `Spring Boot 3` + `Micrometer Tracing` + `OpenTelemetry`:

```groovy
// build.gradle
implementation 'io.micrometer:micrometer-tracing-bridge-otel'
implementation 'io.opentelemetry:opentelemetry-exporter-otlp'
```

```yaml
# application.yml
management:
  tracing:
    propagation:
      consume: [w3c]
      produce: [w3c]

spring:
  application:
    name: order-service

logging:
  pattern:
    # traceId и spanId автоматически в MDC через Micrometer
    level: "%5p [${spring.application.name:},%X{traceId:-},%X{spanId:-}]"
```

`traceId` в MDC автоматически попадает в `JSON`-лог через `LogstashEncoder`:

```json
{
  "@timestamp": "2026-04-13T12:00:00Z",
  "level": "INFO",
  "message": "Order created",
  "traceId": "4bf92f3577b34da6a3ce929d0e0e4736",
  "spanId": "00f067aa0ba902b7",
  "service": "order-service"
}
```

В `Grafana`: переход от трейса к логам — через кнопку «Logs» в `Tempo`, запрос `{service="order-service"} | json | traceId="4bf92f3577b34da6a3ce929d0e0e4736"`.

Заголовки propagation:
- `W3C Trace Context` (`traceparent`, `tracestate`) — современный стандарт
- `B3` (`X-B3-TraceId`, `X-B3-SpanId`) — исторический формат `Zipkin`/`Sleuth`

В заданном случае проверьте создание исходящего клиента в A. Используйте внедрённый `RestClient.Builder` или `WebClient.Builder` от Boot для отправки внутри активного span. Снимите исходящий заголовок, затем сопоставьте traceId в B с traceId A и проверьте новый серверный span B. Вывод `LogstashEncoder` отправляется в stdout. Для Loki его собирает отдельный агент или отдельно настроенный экспорт логов, независимо от OTLP-экспорта трасс. [Spring Boot 3.5 Tracing](https://docs.spring.io/spring-boot/3.5/reference/actuator/tracing.html#actuator.micrometer-tracing.propagating-traces)

## Q36. Как логировать производительность (performance logging) без деградации?

> [!quiz-input]
> ```text
> Нужен общий p99 задержки операции по всем репликам и всем завершениям,
> включая ошибки. В журнал подробности попадают только при длительности
> строго больше 500 мс. Длительность измеряется без влияния перевода часов.
> Что регистрировать для каждого завершения и когда писать лог?
> ```

Таймер регистрирует все завершения операции в заданной группе, включая исключения. Подробное событие пишется только при превышении порога. Для длительности используйте монотонные часы:

```java
private final Timer timer = Timer.builder("payment.process")
    .tag("service", "billing")
    .publishPercentileHistogram()
    .register(registry);

public <T> T execute(Supplier<T> action) {
    long start = System.nanoTime();
    try {
        return action.get();
    } finally {
        long elapsed = System.nanoTime() - start;
        timer.record(elapsed, TimeUnit.NANOSECONDS);
        if (elapsed > Duration.ofMillis(500).toNanos()) {
            log.warn("Slow payment processing: elapsedMs={}",
                TimeUnit.NANOSECONDS.toMillis(elapsed));
        }
    }
}
```

В этом примере `service="billing"` задаётся при регистрации таймера. При экспорте через `PrometheusMeterRegistry` этот тег становится меткой ряда. Например, после трёх завершений на одной реплике бакет `+Inf` содержит все три наблюдения:

```text
payment_process_seconds_bucket{service="billing",le="+Inf"} 3
```

Для общего p99 используйте одинаковые границы бакетов на репликах и суммируйте их скорости до вычисления квантиля. Пример для классической гистограммы Prometheus, один сервис, окно пять минут:

```promql
histogram_quantile(
  0.99,
  sum by (le) (rate(payment_process_seconds_bucket{service="billing"}[5m]))
)
```

Это оценка 99-го процентиля для всех наблюдаемых завершений этой операции на репликах сервиса за окно. Если за окно ни одна наблюдаемая реплика не зарегистрировала завершений, числовой оценки p99 нет. Если включить `@Timed`, нужен `TimedAspect` и выход через прокси; `percentiles={0.99}` создаёт клиентский перцентиль одной реплики, который нельзя складывать или усреднять для глобального p99. При использовании aspect и ручного таймера не учитывайте одно завершение дважды.

Batch logging позволяет отдельно выводить число и суммарную длительность за один интервал. Фиксируйте обе величины на одном снимке и при нуле наблюдений не выдавайте среднее как нулевую задержку. Сравните результат под одинаковой нагрузкой с включённым и выключенным выводом и при замедлении приёмника. [Micrometer histogram quantiles](https://docs.micrometer.io/micrometer/reference/concepts/histogram-quantiles.html)

## Q37. Как соблюдать GDPR при логировании (PII, маскирование, аудит)?

> [!quiz-input]
> ```text
> Журнал отказов входа должен позволять найти события одного запроса,
> не сохраняя пароль, email и постоянный идентификатор пользователя.
> Иногда ключ можно связать с человеком через другие журналы. Как задать
> поля, защиту при форматировании и срок хранения?
> ```

`GDPR` (General Data Protection Regulation) рассматривает логи как обычное хранилище персональных данных (PII) — имена, email, IP, номера карт. Из этого следуют три практических требования к логированию: **минимизация** (не писать PII без явной необходимости), **защита** (маскировать то, что всё же попало), **управляемое хранение и удаление** (retention + право на стирание). Грубо: чем меньше PII в логах, тем меньше юридических рисков.

Стратегии по этим требованиям:

**1. Allowlist полей для структурированных логов:**

```java
// Краткоживущий ключ запроса назначен на входе и проверен по формату.
log.atWarn()
    .addKeyValue("event", "login_failed")
    .addKeyValue("correlationId", requestKey)
    .addKeyValue("reasonCode", "INVALID_CREDENTIALS")
    .log("Login failed");
```

**2. `@ToString.Exclude` и `@JsonIgnore` для защиты на уровне класса:**

```java
@Data
@Builder
public class UserProfile {
    private Long id;
    private String username;

    @ToString.Exclude
    @JsonIgnore
    private String email;

    @ToString.Exclude
    @JsonIgnore
    private String phoneNumber;
}
```

**3. Маскирование через `MaskingJsonGeneratorDecorator` (logstash-logback-encoder):**

```xml
<encoder class="net.logstash.logback.encoder.LogstashEncoder">
    <includeMdcKeyName>traceId</includeMdcKeyName>
    <includeMdcKeyName>correlationId</includeMdcKeyName>
    <jsonGeneratorDecorator class="net.logstash.logback.mask.MaskingJsonGeneratorDecorator">
        <pathMask>
            <path>password</path>
            <mask>***</mask>
        </pathMask>
        <valueMask>
            <value>(?i)password=[^\s,;]+</value>
            <mask>password=***</mask>
        </valueMask>
    </jsonGeneratorDecorator>
</encoder>
```
**4. Retention и право на удаление**

[GDPR, статьи 5, 6, 17 и 32](https://eur-lex.europa.eu/eli/reg/2016/679/oj/eng/) требует определить цель и основание обработки, минимизировать данные, ограничить срок и обеспечить защиту. Единый срок для журналов регламент не устанавливает. Проверьте применимость исключений из права на удаление, например при обязанности хранить сведения по закону. Учтите копии и резервные архивы. Псевдоним может по-прежнему позволять идентификацию.

Этот набор полей не предполагает безусловной безопасности внутренних ключей. Краткоживущий ID может оставаться связуемым с человеком по другим источникам. Оцените цель корреляции, доступ, срок и обработку копий. XML относится к Encoder 8.1 с Jackson 2; он дополняет выбор разрешённых полей у источника, как в Q28.

## Q38. Как тестировать стратегию логирования в Spring Boot?

> [!quiz-input]
> ```text
> В тесте выполняется один отказ входа с correlationId=r-42 и вымышленным
> контрольным паролем. Вывод синхронный. Нужен один JSON-объект stdout
> с event=login_failed и correlationId=r-42 в той же записи. Маркер пароля
> должен отсутствовать во всём stdout и stderr. Как проверить контракт?
> ```

Логи воспринимают как «не код», который не нужно тестировать, — и зря. Для двух классов событий логирование является **частью контракта сервиса** и должно покрываться тестами: критичные события (создание заказа, платёж, вход) обязаны логироваться, а чувствительные данные (пароли, номера карт, email) — гарантированно НЕ попадать в логи. Тест ловит регресс, когда кто-то случайно добавил `log.info("...", user)` с PII внутри.

Инструменты — от unit к интеграционному:

- **`MemoryAppender`** (`ListAppender`) — перехватывает события конкретного логгера в памяти, удобно для unit-тестов: проверяем, что нужное сообщение записано, а карта/пароль — нет.
- **`OutputCaptureExtension`** — захватывает реальный stdout в `@SpringBootTest`, проверяет сквозные сценарии (например, что `traceId` действительно доезжает до лога).

**1. `MemoryAppender` для unit-тестов:**

```java
public class MemoryAppender extends ListAppender<ILoggingEvent> {

    public void reset() {
        this.list.clear();
    }

    public boolean contains(String string, Level level) {
        return this.list.stream()
            .anyMatch(event -> event.getFormattedMessage().contains(string)
                && event.getLevel().equals(level));
    }

    public int countEventsForLogger(String loggerName) {
        return (int) this.list.stream()
            .filter(event -> event.getLoggerName().contains(loggerName))
            .count();
    }
}

@ExtendWith(MockitoExtension.class)
class OrderServiceLoggingTest {

    private MemoryAppender memoryAppender;

    private Level originalLevel;
    private final Logger logger = (Logger) LoggerFactory.getLogger(OrderService.class);

    @AfterEach
    void tearDown() {
        logger.detachAppender(memoryAppender);
        memoryAppender.stop();
        logger.setLevel(originalLevel);
    }
    @BeforeEach
    void setUp() {
        memoryAppender = new MemoryAppender();
        memoryAppender.setContext(logger.getLoggerContext());
        memoryAppender.start();
        originalLevel = logger.getLevel();
        logger.addAppender(memoryAppender);
        logger.setLevel(Level.DEBUG);
    }

    @Test
    void shouldLogOrderCreation() {
        orderService.createOrder(new OrderRequest("user-123", 99.99));
        assertThat(memoryAppender.contains("Order created", Level.INFO)).isTrue();
    }

    @Test
    void shouldNotLogSensitiveData() {
        orderService.processPayment(new PaymentRequest("user-123", "4111111111111111"));
        boolean cardInLogs = memoryAppender.list.stream()
            .anyMatch(e -> e.getFormattedMessage().contains("4111111111111111"));
        assertThat(cardInLogs).isFalse();
    }
}
```

**2. Сквозная проверка фактического вывода**

Ниже тест приложения с настроенными JSON-энкодером, синхронным ConsoleAppender и endpoint `POST /login`. Контроллер возвращает 401 на неверные credentials и пишет `event=login_failed` с ID из входного фильтра. `@AutoConfigureMockMvc` подключает обычные фильтры; для сессионного log in передаётся тестовый CSRF-токен, чтобы запрос дошёл до проверки credentials.

```java
@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class LoginLoggingIntegrationTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    @Test
    void rejectedLoginWritesOneSafeEvent(CapturedOutput output) throws Exception {
        String marker = "fixture-secret-38";
        String cid = "r-42";
        mvc.perform(post("/login")
                .with(csrf())
                .header("X-Correlation-Id", cid)
                .param("username", "fixture-user")
                .param("password", marker))
            .andExpect(status().isUnauthorized());

        List<JsonNode> failures = new ArrayList<>();
        for (String line : output.getOut().lines().toList()) {
            if (line.stripLeading().startsWith("{")) {
                JsonNode entry = json.readTree(line);
                if ("login_failed".equals(entry.path("event").asText())) {
                    failures.add(entry);
                }
            }
        }

        assertThat(failures).singleElement().satisfies(entry ->
            assertThat(entry.path("correlationId").asText()).isEqualTo(cid));
        assertThat(output.getAll()).doesNotContain(marker);
    }
}
```

Для этого тестового профиля изолируйте запрос от параллельных сценариев входа, чтобы за время захвата ожидалось ровно одно событие `login_failed`. Проверка падает, если событие отсутствует, если ID находится только в посторонней строке или если контрольное значение появилось в любом из двух потоков. Unit-тест выше видит событие одного логгера до энкодера и проверяет форматированное сообщение. Отдельно проверьте MDC, структурированные поля и исключения полным выводом. [Spring Boot OutputCaptureExtension](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/system/OutputCaptureExtension.html)

## See also

- [Logging](../logging/logging-interview.md) — инструментальные вопросы: `SLF4J`, `Logback`, `MDC`, настройка аппендеров и энкодеров
- [Метрики и трейсинг](metrics-tracing-interview.md) — как метрики и трейсы дополняют логи в полной observability-картине
- [Observability](observability-interview.md) — три столпа (логи, метрики, трейсы), `SLI`/`SLO`/`SLA`, алертинг
- [Распределённые системы](../architecture/distributed-systems-interview.md) — correlation ID, fault tolerance, сценарии потери сообщений
- [Микросервисы](../architecture/microservices-interview.md) — где централизованное логирование обязательно и как его организовать
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — конфигурация `logback-spring.xml`, профили, `spring-boot-starter-logging`
- [Kubernetes](../devops/kubernetes-interview.md) — `stdout`/`stderr` стратегия, Fluentd/Fluent Bit, агрегация логов в кластере

- [Jaeger и Zipkin](jaeger-zipkin-interview.md)
- [Loki и Grafana](loki-grafana-interview.md)
- [Метрики и трейсинг](metrics-tracing-interview.md)
- [Observability](observability-interview.md)
- [OpenTelemetry](opentelemetry-interview.md)
