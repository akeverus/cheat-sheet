---
title: "Вопросы на собеседовании: Наблюдаемость"
description: "Практичные вопросы и ответы по observability для Senior Java Developer: три столпа, OpenTelemetry, Prometheus, Grafana, distributed tracing, structured logging, SLI/SLO/SLA, алертинг, cardinality, ELK/EFK, RED/USE методы."
tags:
  - interview
  - monitoring
  - observability-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Observability"
  - "Наблюдаемость систем"
  - "Observability interview"
prerequisites: []
next: []
updated: "2026-05-15"
---
# Вопросы на собеседовании: Наблюдаемость

Практичные вопросы и ответы по observability для `Senior Java Developer`: три столпа (логи, метрики, трейсы), `OpenTelemetry`, `Prometheus`, `Grafana`, distributed tracing, structured logging, `SLI`/`SLO`/`SLA`, алертинг и работа в production.

## Полезные ссылки

### Официальная документация

- [OpenTelemetry](https://opentelemetry.io/docs/) – спецификация и SDK для телеметрии
- [OpenTelemetry Java](https://opentelemetry.io/docs/languages/java/) – Java SDK и auto-instrumentation
- [Prometheus](https://prometheus.io/docs/introduction/overview/) – система мониторинга и TSDB
- [Grafana](https://grafana.com/docs/) – визуализация и дашборды
- [Micrometer](https://micrometer.io/docs) – фасад метрик для JVM-приложений
- [Elastic Stack (ELK)](https://www.elastic.co/guide/index.html) – агрегация и поиск логов
- [Jaeger](https://www.jaegertracing.io/docs/) – distributed tracing backend
- [Grafana Loki](https://grafana.com/docs/loki/latest/) – лёгкая система агрегации логов
- [Grafana Tempo](https://grafana.com/docs/tempo/latest/) – backend для трейсов
- [Observability With Spring Boot](https://www.baeldung.com/spring-boot-3-observability) – observability в Spring Boot 3 через Micrometer
- [OpenTelemetry Setup in Spring Boot Application](https://www.baeldung.com/spring-boot-opentelemetry-setup) – настройка OpenTelemetry в Spring Boot
- [Observability in Distributed Systems](https://www.baeldung.com/distributed-systems-observability) – концепции observability для микросервисов
- [Working With OpenTelemetry Collector](https://www.baeldung.com/java-opentelemetry-collector) – работа с OpenTelemetry Collector

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и философия**
- [Q1. (!) Как коротко объяснить observability и отличие от мониторинга?](#q1--как-коротко-объяснить-observability-и-отличие-от-мониторинга)
- [Q2. Как построить сильный ответ на вопрос по observability?](#q2-как-построить-сильный-ответ-на-вопрос-по-observability)
- [Q3. (!) Как связаны три столпа observability?](#q3--как-связаны-три-столпа-observability)

**Метрики и Prometheus**
- [Q4. (!) Какие метрики критичны для backend-сервиса?](#q4--какие-метрики-критичны-для-backend-сервиса)
- [Q5. (!) Что такое RED и USE методы и когда какой применять?](#q5--что-такое-red-и-use-методы-и-когда-какой-применять)
- [Q6. Как устроен Prometheus и его модель данных?](#q6-как-устроен-prometheus-и-его-модель-данных)
- [Q7. Какие типы метрик есть в Prometheus и когда какой использовать?](#q7-какие-типы-метрик-есть-в-prometheus-и-когда-какой-использовать)
- [Q8. (!) Что такое cardinality и почему она опасна?](#q8--что-такое-cardinality-и-почему-она-опасна)
- [Q9. Как подключить Prometheus-метрики в Spring Boot приложении?](#q9-как-подключить-prometheus-метрики-в-spring-boot-приложении)

**Логи и агрегация**
- [Q10. (!) Что такое structured logging и зачем он нужен?](#q10--что-такое-structured-logging-и-зачем-он-нужен)
- [Q11. Как устроен ELK-стек и чем отличается EFK?](#q11-как-устроен-elk-стек-и-чем-отличается-efk)
- [Q12. Как настроить structured logging в Spring Boot?](#q12-как-настроить-structured-logging-в-spring-boot)

**Distributed Tracing**
- [Q13. (!) Как работает distributed tracing и из чего состоит трейс?](#q13--как-работает-distributed-tracing-и-из-чего-состоит-трейс)
- [Q14. Чем отличаются Jaeger и Zipkin?](#q14-чем-отличаются-jaeger-и-zipkin)
- [Q15. Как организовать связку traceId между логами и трейсами?](#q15-как-организовать-связку-traceid-между-логами-и-трейсами)
- [Q16. Что такое exemplars и когда они реально полезны?](#q16-что-такое-exemplars-и-когда-они-реально-полезны)

**OpenTelemetry**
- [Q17. (!) Что такое OpenTelemetry и почему это стандарт де-факто?](#q17--что-такое-opentelemetry-и-почему-это-стандарт-де-факто)
- [Q18. Как устроена архитектура OpenTelemetry?](#q18-как-устроена-архитектура-opentelemetry)
- [Q19. Как инструментировать Java-приложение с помощью OpenTelemetry?](#q19-как-инструментировать-java-приложение-с-помощью-opentelemetry)
- [Q20. Что такое OpenTelemetry Collector и зачем он нужен?](#q20-что-такое-opentelemetry-collector-и-зачем-он-нужен)

**Grafana и визуализация**
- [Q21. Как устроен стек Grafana и что входит в LGTM?](#q21-как-устроен-стек-grafana-и-что-входит-в-lgtm)
- [Q22. Как проектировать эффективные дашборды?](#q22-как-проектировать-эффективные-дашборды)

**SLO/SLI/SLA и алертинг**
- [Q23. (!) Как объяснить SLI, SLO, SLA и error budget на практике?](#q23--как-объяснить-sli-slo-sla-и-error-budget-на-практике)
- [Q24. (!) Как проектировать алертинг без alert fatigue?](#q24--как-проектировать-алертинг-без-alert-fatigue)
- [Q25. Что такое burn rate alerting и чем оно лучше threshold-алертов?](#q25-что-такое-burn-rate-alerting-и-чем-оно-лучше-threshold-алертов)

**Sampling и стоимость**
- [Q26. Какие стратегии sampling существуют для трейсов?](#q26-какие-стратегии-sampling-существуют-для-трейсов)
- [Q27. Как управлять стоимостью логов и трейсов?](#q27-как-управлять-стоимостью-логов-и-трейсов)

**Production и операционные практики**
- [Q28. Как запускать observability в production без перегруза системы?](#q28-как-запускать-observability-в-production-без-перегруза-системы)
- [Q29. Как выбрать стек observability под команду и бюджет?](#q29-как-выбрать-стек-observability-под-команду-и-бюджет)
- [Q30. Как observability помогает в инциденте и постмортеме?](#q30-как-observability-помогает-в-инциденте-и-постмортеме)
- [Q31. Как внедрять observability в CI/CD и релизный процесс?](#q31-как-внедрять-observability-в-cicd-и-релизный-процесс)

**Anti-patterns и зрелость**
- [Q32. (!) Какие anti-patterns в observability встречаются чаще всего?](#q32--какие-anti-patterns-в-observability-встречаются-чаще-всего)
- [Q33. Как оценить зрелость observability в команде?](#q33-как-оценить-зрелость-observability-в-команде)

**OpenTelemetry Collector и профилирование**
- [Q34. OpenTelemetry Collector: архитектура, pipeline и processors?](#q34-opentelemetry-collector-архитектура-pipeline-и-processors)
- [Q35. Что такое Continuous Profiling и как его делают (Pyroscope, Grafana Phlare, eBPF)?](#q35-что-такое-continuous-profiling-и-как-его-делают-pyroscope-grafana-phlare-ebpf)

**Chaos Engineering и Alert Fatigue**
- [Q36. Chaos Engineering и Observability: как связаны?](#q36-chaos-engineering-и-observability-как-связаны)
- [Q37. Alert Fatigue: причины, как бороться, стратегии silencing?](#q37-alert-fatigue-причины-как-бороться-стратегии-silencing)

**Runbook и FinOps**
- [Q38. Что включать в Runbook для автоматизации реакции на инцидент?](#q38-что-включать-в-runbook-для-автоматизации-реакции-на-инцидент)
- [Q39. FinOps и Observability: стоимость телеметрии и sampling для снижения затрат?](#q39-finops-и-observability-стоимость-телеметрии-и-sampling-для-снижения-затрат)
- [Q40. Synthetic Monitoring: что это и когда нужно?](#q40-synthetic-monitoring-что-это-и-когда-нужно)

**Micrometer Observation API**
- [Q41. (!) Что такое Micrometer Observation API и какую проблему он решает?](#q41--что-такое-micrometer-observation-api-и-какую-проблему-он-решает)
- [Q42. Как работают ObservationRegistry и ObservationHandler?](#q42-как-работают-observationregistry-и-observationhandler)

## Q1. (!) Как коротко объяснить observability и отличие от мониторинга?

> [!quiz-input]
>
> ~~~text
> Алерт уже сообщил о росте задержки. Деградировали запросы с ранее не исследованной комбинацией версии и региона. Команда может фильтровать записанную телеметрию по обоим полям без повторного развёртывания. Какую способность системы это проверяет?
> ~~~

Главное отличие – в типе вопросов, на которые система может ответить. `Monitoring` отвечает на заранее известные вопросы («вышли ли мы за порог?»), а `observability` позволяет расследовать сценарии, которые вы не предусмотрели заранее («почему именно этот поток запросов деградировал?»).

Короткая формула для собеседования:
- мониторинг = detection (заметили проблему),
- observability = detection + diagnosis (заметили **и** можем докопаться до причины).

Мониторинг тоже может поддерживать исследовательские запросы. Это различие целей: мониторинг проверяет ожидаемые состояния, наблюдаемость характеризует, насколько по доступным данным можно объяснить поведение системы.

Ключевое свойство observable-системы – возможность задавать произвольные вопросы о её внутреннем состоянии, не деплоя новый код под каждую новую гипотезу. Именно это отличает observability от набора заранее заведённых дашбордов: вы не угадывали заранее, какой разрез данных понадобится.

Сам термин пришёл из теории управления: система observable, если по её внешним выходам можно восстановить внутреннее состояние. В ПО это способность проверять гипотезы по уже собранной телеметрии. Доступность данных, детализация и отбор ограничивают круг вопросов, на которые можно ответить.

~~~mermaid
graph LR
    subgraph Monitoring
        A[Заранее определённые метрики] --> B[Пороговые алерты]
        B --> C["Известные проблемы ✓"]
    end
    subgraph Observability
        D[Метрики + Логи + Трейсы] --> E[Ad-hoc запросы]
        E --> F["Неизвестные проблемы ✓"]
    end
    C -.-> |"Недостаточно для"| F
~~~

## Q2. Как построить сильный ответ на вопрос по observability?

```text
Кейс для собеседования. Метрики до и после исправления измеряли на сопоставимой нагрузке в одинаковых 30-минутных окнах. p99 вырос до 900 мс, доля 5xx до 2,8%. В trace видно ожидание повторов HTTP, в логах есть их причины. После изменения политики повторов получены 280 мс и 0,4%. Как построить ответ, объясняющий вклад и проверку результата?
```

Рабочий шаблон на 40-60 секунд:
1. **Симптом:** "растёт p99 latency и error rate".
2. **Путь диагностики:** "дашборд RED -> trace -> логи по traceId".
3. **Решение:** "изменили лимит и таймаут повторов HTTP на проверенном пути".
4. **Валидация:** "p99 с 900ms до 280ms, 5xx с 2.8% до 0.4%".

При сопоставимой нагрузке сравните одинаковые окна и определение ошибки. Уточните, что вы измерили и изменили лично. Падение 5xx с 2,8% до 0,4% составляет 2,4 процентного пункта.

## Q3. (!) Как связаны три столпа observability?

> [!quiz-input]
>
> ~~~text
> У сервиса заказов растёт p99. В дашборде есть метрики по маршруту и версии, в Tempo сохранены трейсы, в логах есть поле traceId. У метрик нет постоянного лейбла traceId. Как сузить область поиска и сопоставить два отдельных события?
> ~~~

Три столпа – это три взаимодополняющих сигнала телеметрии, каждый отвечает на свой класс вопросов. По отдельности они дают неполную картину, ценность появляется именно на стыке.

| Столп | Отвечает на вопрос | Примеры |
|-------|-------------------|---------|
| **Метрики** | «Что происходит массово?» (агрегаты, тренды) | `request_rate`, `error_rate`, `cpu_usage` |
| **Трейсы** | «Где в цепочке задержка?» (путь запроса) | `Span`, `TraceId`, waterfall |
| **Логи** | «Почему это произошло?» (детали события) | stack trace, бизнес-события |

Логика разделения: метрики дёшевы и показывают проблему статистически, но не говорят, какой конкретно запрос виноват; трейсы показывают путь, длительности, атрибуты и события записанных span; логи содержат детали (исключение, параметры), но в них утонешь без точки входа. Поэтому сигналы используют по цепочке.

**Типичный путь диагностики:** метрика-алерт даёт сигнал, что что-то не так и в каком сервисе → trace показывает, в каком именно span ушло время → логи по `traceId` объясняют root cause.

~~~mermaid
graph TD
    Alert["🔔 Алерт: p99 > 500ms"] --> Metrics["📊 Метрики: RED дашборд"]
    Metrics --> |"Какой endpoint?"| Traces["🔗 Трейсы: waterfall view"]
    Traces --> |"Какой span медленный?"| Logs["📝 Логи: фильтр по traceId"]
    Logs --> |"Root cause"| Fix["🔧 Исправление"]

    style Alert fill:#f66,color:#fff
    style Fix fill:#6c6,color:#fff
~~~

Для перехода между трейсом и конкретной записью нужен общий идентификатор (`traceId`). Метрики обычно связывают со следами по времени, сервису, маршруту и версии либо через exemplar (Q16). Постоянный лейбл с уникальным trace ID создавал бы лишние серии.

## Q4. (!) Какие метрики критичны для backend-сервиса?

```text
Оплата проходит через HTTP и внутренний пул. Требуется заметить рост задержки для клиентов, очередь в пуле и падение доли оплаченных заказов. Ошибка платежа иногда возвращается как бизнес-отказ с HTTP 200. Какие данные нужны на каждом уровне?
```

Критичные метрики backend-сервиса делятся на три слоя – от «что видит пользователь» до «почему ресурсам плохо» и «что это значит для бизнеса». Минимальный набор:

- **`RED` (что видит пользователь):** `request_rate`, `error_rate`, `request_duration` (p50/p95/p99) – здоровье сервиса с точки зрения входящего трафика.
- **Saturation (ожидание ресурса):** queue depth, время ожидания свободного соединения и очередь планировщика. Занятость пула, CPU и память показывают использование ресурсов. Растущая saturation предсказывает деградацию RED ещё до того, как пользователи её заметят.
- **Бизнес-метрики (что это значит):** успешные оплаты, конверсия, отказ транзакций – переводят технические числа в реальный impact.

```java
// Пример кастомной бизнес-метрики с Micrometer
@Component
public class PaymentMetrics {
    private final Counter successfulPayments;
    private final Counter failedPayments;
    private final Timer paymentDuration;

    public PaymentMetrics(MeterRegistry registry) {
        this.successfulPayments = Counter.builder("payments.success")
            .description("Number of successful payments")
            .tag("currency", "RUB")
            .register(registry);
        this.failedPayments = Counter.builder("payments.failed")
            .description("Number of failed payments")
            .tag("reason", "unknown")
            .register(registry);
        this.paymentDuration = Timer.builder("payments.duration")
            .description("Payment processing time")
            .publishPercentileHistogram()
            .register(registry);
    }

    public void recordSuccess(Duration duration) {
        successfulPayments.increment();
        paymentDuration.record(duration);
    }

    public void recordFailure() {
        failedPayments.increment();
    }
}
```

**Подводный камень:** только технические метрики без бизнес-контекста. CPU может быть в норме, а оплаты при этом не проходят – без бизнес-метрики такой инцидент остаётся незамеченным, пока не придёт жалоба от пользователей.

В этом фрагменте `paymentDuration` измеряет успешные оплаты. Для длительности всех попыток фиксируйте длительность и при отказе. Результат платежа учитывайте по бизнес-исходу, включая отказ с HTTP 200. Для общего p95 агрегируйте совместимые бакеты, см. Q7.

## Q5. (!) Что такое RED и USE методы и когда какой применять?

```text
За 5 минут endpoint обработал 6000 запросов, из них 120 завершились 5xx. Есть распределение задержки этого endpoint. В том же окне пул подключений занят на 90%, очередь выросла с 0 до 20, зарегистрированы 3 ошибки открытия соединений. Как разложить данные по сервису и ресурсу?
```

Это два дополняющих друг друга фреймворка «минимально достаточного набора метрик». Различаются объектом наблюдения: **RED смотрит на сервис глазами клиента, USE – на ресурс глазами инженера**. На практике их применяют вместе.

**RED** (Tom Wilkie, Weaveworks) – для сервисов, обрабатывающих запросы:
- **R**ate – количество запросов в секунду
- **E**rrors – количество/доля ошибок
- **D**uration – распределение latency (гистограмма)

**USE** (Brendan Gregg) – для инфраструктурных ресурсов (CPU, память, диск, сеть):
- **U**tilization – процент использования ресурса
- **S**aturation – очередь ожидающих (queue depth)
- **E**rrors – ошибки ресурса (disk I/O errors, packet drops)

| Метод | Когда применять | Пример |
|-------|----------------|--------|
| `RED` | Application-level мониторинг | HTTP endpoints, gRPC сервисы |
| `USE` | Infrastructure-level мониторинг | CPU, memory, connection pools |

Практический совет: начинайте с `RED` для сервисов, добавляйте `USE` для ресурсов, подключайте бизнес-метрики для product-контекста.

```java
// RED-метрики автоматически через Spring Boot Actuator + Micrometer
// application.yml
// management:
//   endpoints:
//     web:
//       exposure:
//         include: prometheus,health,info
//   metrics:
//     distribution:
//       percentiles-histogram:
//         http.server.requests: true    # гистограмма latency
//       slo:
//         http.server.requests: 50ms,100ms,200ms,500ms
```

Для кейса RED: 20 запросов/с, 2% ошибок и распределение длительности. Для USE: занятость пула 90%, очередь до 20 и три ошибки открытия. Занятость и длина очереди описывают разные свойства. Оценка опирается на динамику и фактическое ожидание. [Метод RED](https://grafana.com/blog/the-red-method-how-to-instrument-your-services/) · [Метод USE](https://www.brendangregg.com/usemethod.html)

## Q6. Как устроен Prometheus и его модель данных?

```text
Prometheus опрашивает два target каждые 15 с. Они публикуют одинаковые имя http_requests_total и лейблы method=GET и status=200. Оба входят в job=orders, instance различается и сохраняется. Как эти два потока отобразятся в TSDB?
```

`Prometheus` – это pull-based система мониторинга со встроенной TSDB (time-series database). «Pull-based» значит, что сервер сам периодически ходит на endpoint каждого приложения и забирает (scrape) метрики по HTTP, а не приложения шлют их сами. Это даёт встроенный health-check (при неудачной попытке scrape для target выставляется `up=0`) и упрощает control: лимиты и фильтры применяются централизованно на сервере.

Ключевые компоненты:
- **Prometheus Server** – скрейпит метрики по HTTP, хранит в TSDB, выполняет `PromQL`-запросы
- **Exporters** – адаптеры для систем без нативной поддержки метрик (JMX exporter, node_exporter): переводят их состояние в формат Prometheus
- **Alertmanager** – маршрутизация, дедупликация и группировка алертов
- **Push Gateway** – мост для short-lived jobs (batch, cron), которые завершаются раньше очередного scrape. Pushgateway хранит опубликованные группы до удаления; план очистки зависит от жизненного цикла batch job

~~~mermaid
graph LR
    App1["Spring Boot /actuator/prometheus"] -->|pull| Prom[Prometheus Server]
    App2["Node Exporter"] -->|pull| Prom
    App3["JMX Exporter"] -->|pull| Prom
    Batch["Batch Job"] -->|push| PGW[Push Gateway]
    PGW -->|pull| Prom
    Prom --> AM[Alertmanager]
    Prom --> Grafana[Grafana]
    AM --> PD[PagerDuty/Slack]
~~~

Модель данных: каждая time series – это уникальная комбинация имени метрики и набора лейблов:

```
http_requests_total{method="GET", handler="/api/users", status="200"} 12345
```

Пример конфигурации `prometheus.yml`:

```yaml
global:
  scrape_interval: 15s
  evaluation_interval: 15s

rule_files:
  - "alerts/*.yml"

alerting:
  alertmanagers:
    - static_configs:
        - targets: ['alertmanager:9093']

scrape_configs:
  - job_name: 'spring-boot-app'
    metrics_path: '/actuator/prometheus'
    scrape_interval: 10s
    static_configs:
      - targets: ['app1:8080', 'app2:8080']
    # В Kubernetes – используйте kubernetes_sd_configs
```

В примере будут две серии, поскольку `instance` различается. `up=1` означает успешный scrape, даже если бизнес-операция в сервисе в этот момент не работает. [Модель данных Prometheus](https://prometheus.io/docs/concepts/data_model/) · [Pushgateway](https://prometheus.io/docs/practices/pushing/)

## Q7. Какие типы метрик есть в Prometheus и когда какой использовать?

```text
Два инстанса обслуживают разный объём трафика. Нужен единый p95 времени HTTP-запросов за последние 5 мин. Доступны клиентские p95 каждого инстанса и classic histogram с одинаковыми границами бакетов в секундах. Как получить показатель по всему сервису?
```

Четыре основных типа инструментов описывают разные свойства измерения. `rate()` предназначен для счётчиков и учитывает сбросы. Текущее значение очереди или занятой памяти моделируют gauge.

| Тип | Описание | Когда использовать | Пример |
|-----|----------|-------------------|--------|
| `Counter` | Монотонно растущее значение (только вверх, сброс при рестарте) | Количество запросов, ошибок | `http_requests_total` |
| `Gauge` | Значение, которое может расти и падать | Температура, текущие соединения | `jvm_memory_used_bytes` |
| `Histogram` | Распределение значений по бакетам | Latency, размер ответа | `http_request_duration_seconds` |
| `Summary` | Квантили, посчитанные на стороне клиента | Когда нужны оценки квантилей для одного инстанса | `rpc_duration_seconds` |

**`Histogram` vs `Summary`** – частый вопрос на собеседовании. Суть в том, **кто и когда считает квантили**: histogram отдаёт сырые бакеты, и квантиль вычисляет сервер при запросе; summary считает квантиль на клиенте заранее.

| Аспект | `Histogram` | `Summary` |
|--------|------------|-----------|
| Агрегация | Можно агрегировать между инстансами | Нельзя агрегировать квантили |
| Вычисление | Квантили считает сервер (PromQL) | Квантили считает клиент |
| Точность | Зависит от выбора бакетов | Зависит от настройки погрешности по рангу |
| Рекомендация | **Предпочтительнее** в большинстве случаев | Редко нужен |

Для общего p99 распределённого сервиса удобен `Histogram` с агрегируемыми бакетами. Среднее от квантилей двух инстансов не даёт квантиль общей выборки, даже если взвесить их по числу запросов. Summary может быть полезен, когда интересует оценка одного потока на одном инстансе.

```java
// Histogram в Micrometer – автоматически создаёт бакеты
Timer.builder("order.processing.time")
    .publishPercentileHistogram()          // Prometheus histogram
    .minimumExpectedValue(Duration.ofMillis(1))
    .maximumExpectedValue(Duration.ofSeconds(10))
    .register(registry);
```

```promql
histogram_quantile(0.95,
  sum by (le) (rate(http_server_requests_seconds_bucket{job="orders"}[5m]))
)
```

Результат выражен в секундах. `rate` применяется к каждой серии до суммирования. Сохраняем `le`, чтобы квантиль считался по общему распределению. Native histograms стали стабильными в 3.8. В 3.9+ для scrape задают `scrape_native_histograms: true` явно. [Prometheus: histograms and summaries](https://prometheus.io/docs/practices/histograms/) · [Native histograms](https://prometheus.io/docs/specs/native_histograms/)

## Q8. (!) Что такое cardinality и почему она опасна?

```text
Prometheus 3.x. За один scrape target отдаёт 10 001 sample после metric relabeling. sample_limit установлен в 10 000. В метрике присутствует user_id, число разных значений меняется от scrape к scrape. Что произойдёт с этим scrape и что определяет число серий за период?
```

**Cardinality** – это количество уникальных комбинаций лейблов для метрики. Опасна она потому, что каждая уникальная комбинация лейблов – это **отдельная time series** в TSDB со своим индексом и буфером в памяти. Один неудачный лейбл умножает число серий и может положить Prometheus.

Пример взрыва cardinality:

```
# Безопасно: ~20 уникальных time series
http_requests_total{method="GET", status="200", handler="/api/users"}

# ОПАСНО: миллионы time series!
http_requests_total{method="GET", status="200", user_id="12345678"}
```

Почему это критично:
- Число активных серий и скорость их появления влияют на память, размер индекса и стоимость запросов
- Запросы по метрикам с высокой cardinality тормозят или OOM-ят сервер
- Бюджет серий определяют нагрузочным измерением, с учётом частоты scrape, churn и ресурсов

Корень проблемы – лейблы с неограниченным множеством значений. `status` принимает горстку значений (`200`, `404`, `500`) – это безопасно. `user_id` принимает миллионы – это бомба: новые комбинации создают новые серии, которые затем устаревают и удаляются по правилам хранения.

Правила контроля cardinality:
1. **Никогда** не используйте в лейблах поля с неограниченным набором значений: `userId`, `requestId`, `sessionId`, `email`, `IP`
2. Проверяйте cardinality заранее: `count by (__name__)({__name__=~".+"})` в PromQL
3. Для отбора полученных метрик используйте `metric_relabel_configs`. `relabel_configs` меняет метки target до scrape. Перед удалением лейбла проверьте, что разные серии не сольются
4. Установите `sample_limit` в `scrape_configs`

```yaml
# prometheus.yml – защита от cardinality explosion
scrape_configs:
  - job_name: 'app'
    sample_limit: 10000   # предел samples после metric relabeling за scrape
    metric_relabel_configs:
      - source_labels: [__name__]
        regex: 'go_.*'    # дропаем ненужные go-метрики
        action: drop
    static_configs:
      - targets: ['127.0.0.1:8080']
```

Высокий churn бывает и без отдельной метки с ID. Если в `handler` записывать фактический путь `/orders/471`, каждый новый номер заказа добавит значение. Шаблон маршрута `/orders/{id}` сохраняет полезный срез без роста числа значений вместе с числом заказов. Даже два успешных scrape по 9000 разных непересекающихся серий дадут 18 000 серий за период.

При 10 001 sample весь scrape помечается неудачным. Лимит одного scrape не ограничивает число разных серий между scrape. Диагностический ID можно оставить полем лога или атрибутом span с подходящей политикой доступа, объёма и индексации. [Конфигурация Prometheus](https://prometheus.io/docs/prometheus/latest/configuration/configuration/)

## Q9. Как подключить Prometheus-метрики в Spring Boot приложении?

```text
Приложение на Spring Boot 3.5.16 использует Spring MVC и Actuator. Prometheus отдельно опрашивает HTTP endpoint. Нужны технические HTTP-метрики и classic histogram для общей оценки задержек по репликам. В текущей конфигурации нет Prometheus registry и открытого endpoint prometheus. Какие изменения нужны?
```

Подключение сводится к трём шагам: добавить зависимости, открыть endpoint, при необходимости – описать кастомные метрики. Базовый набор RED- и JVM-метрик появляется автоматически, без единой строки кода.

```groovy
// build.gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-actuator'
    implementation 'io.micrometer:micrometer-registry-prometheus'
}
```

```yaml
# application.yml
management:
  endpoints:
    web:
      exposure:
        include: prometheus,health,info,metrics
  metrics:
    tags:
      application: ${spring.application.name}  # общий лейбл для всех метрик
    distribution:
      percentiles-histogram:
        http.server.requests: true
      slo:
        http.server.requests: 50ms,100ms,250ms,500ms,1s
```

Что получаете автоматически (out of the box):
- `http_server_requests_seconds_count` и `_sum` после измеренных запросов. При включённой classic histogram появляются `_bucket`. Долю ошибок вычисляют по статусам согласно принятому SLI
- `jvm_memory_*`, `jvm_gc_*` – JVM метрики
- `hikaricp_*` – метрики connection pool
- `spring_data_repository_*` – метрики репозиториев (при наличии инструментируемых Spring Data repositories)

Кастомные метрики добавляются через `MeterRegistry`:

```java
@Service
@RequiredArgsConstructor
public class OrderService {
    private final MeterRegistry meterRegistry;

    public Order createOrder(OrderRequest request) {
        return meterRegistry.timer("orders.create",
                "type", request.getType().name())
            .record(() -> doCreateOrder(request));
    }
}
```

Scrape направьте на `/actuator/prometheus` при стандартном base path. Чтобы вычислять rate по всему сервису, сначала получите скорости по репликам, затем сложите. Доступ к Actuator ограничьте сетью и авторизацией. [Spring Boot 3.5: метрики](https://docs.spring.io/spring-boot/3.5/reference/actuator/metrics.html)

## Q10. (!) Что такое structured logging и зачем он нужен?

```text
Одинаковое событие приходит от двух сервисов с разными формулировками сообщения. Требуется фильтр по event, error_code и duration_ms > 500 с числовым сравнением. В логах нет идентифицирующих пользователя данных. Как организовать запись события и поиск?
```

**Structured logging** – это запись логов в машиночитаемом формате (обычно `JSON`) с явными полями, вместо произвольной текстовой строки. Нужен он потому, что в распределённой системе логи не читают глазами построчно – их грузят в систему агрегации (`Elasticsearch`, `Loki`) и ищут по полям. Стабильная схема позволяет искать по полям и проверять числовые границы без разбора формулировки сообщения.

Сравнение:

```
# Неструктурированный лог – требуется разбор строки
2026-04-11 10:15:32 ERROR OrderService - Failed to create order on route /orders: timeout

# Структурированный лог – легко искать, фильтровать, агрегировать
{
  "timestamp": "2026-04-11T10:15:32.456Z",
  "level": "ERROR",
  "logger": "com.app.OrderService",
  "message": "Failed to create order",
  "event": "order_create_failed",
  "orderId": "fixture-789",
  "error_code": "timeout",
  "traceId": "4bf92f3577b34da6a3ce929d0e0e4736",
  "spanId": "00f067aa0ba902b7",
  "service": "order-service",
  "duration_ms": 5023
}
```

Преимущества structured logging:
- **Поиск и фильтрация** в `Elasticsearch`/`Loki` по конкретным полям
- **Корреляция** с трейсами через `traceId`/`spanId`
- **Агрегация** – COUNT по `error_code`
- **Алертинг** на конкретные паттерны

Ключевые правила:
1. При наличии активного span включайте `traceId` и `spanId` в лог-контекст
2. Не логируйте PII (Personal Identifiable Information) в открытом виде
3. Используйте фиксированное сообщение + поля, а не string interpolation
4. Уровни: `ERROR` – требует действия, `WARN` – внимание, `INFO` – бизнес-события, `DEBUG` – точечно и ограниченно по времени

## Q11. Как устроен ELK-стек и чем отличается EFK?

> [!quiz-input]
>
> ~~~text
> Локальный кластер: приложения пишут JSON в stdout. Агент читает контейнерные логи на узлах, обрабатывает их и отправляет в Elasticsearch. Поиск ведётся через Kibana. Меняется только компонент сбора и обработки. Что характеризует варианты ELK и EFK?
> ~~~

Это два варианта одного конвейера «сбор → хранение → просмотр логов», различаются только средним звеном – агентом сбора. **ELK** = `Elasticsearch` (хранение и поиск) + `Logstash` (сбор и обработка) + `Kibana` (UI). **EFK** заменяет `Logstash` на `Fluentd`/`Fluent Bit`. Хранилище (`Elasticsearch`) и UI (`Kibana`) общие.

**ELK** = `Elasticsearch` + `Logstash` + `Kibana`:

~~~mermaid
graph LR
    App1[Приложение 1] -->|stdout/file| Logstash
    App2[Приложение 2] -->|stdout/file| Logstash
    Logstash -->|index| ES[Elasticsearch]
    ES --> Kibana
~~~

**EFK** = `Elasticsearch` + `Fluentd`/`Fluent Bit` + `Kibana`:

У Logstash, Fluentd и Fluent Bit различаются модель плагинов и требования к ресурсам. Измеряйте CPU, память и устойчивость очереди при своей скорости, фильтрах и размерах записей. В Kubernetes сбор на узле часто выполняет Fluent Bit. Logstash также может работать отдельным агрегатором.

Loki индексирует метки потока. Текст и structured metadata доступны при обработке запроса через LogQL. Выбор backend проверяйте на реальных запросах и retention, фиксированного отношения цен между Loki и Elasticsearch нет. [Модель Loki](https://grafana.com/docs/loki/latest/get-started/architecture/) · [Elastic Stack](https://www.elastic.co/docs/get-started/the-stack)

Когда что выбирать:
- `ELK` – нужен полнотекстовый поиск по логам, большие объёмы аналитики
- `Loki` – бюджет ограничен, логи нужны для troubleshooting, а не аналитики
- `EFK` – `Kubernetes`-native окружение, нужен лёгкий агент

## Q12. Как настроить structured logging в Spring Boot?

```text
Spring Boot 3.5.16, стандартная конфигурация Logback, stdout, сборщик ожидает ECS JSON. Micrometer Tracing уже записал traceId и spanId в MDC. Внешний синхронный вызов также установил orderType=pickup. Вложенная операция должна писать в лог orderType=online. После её выхода, в том числе по исключению, внешний вызов продолжает с orderType=pickup и теми же traceId и spanId. Как настроить формат и организовать этот контекст?
```

Начиная со `Spring Boot 3.4` есть встроенная поддержка structured logging:

```yaml
# application.yml (Spring Boot 3.4+)
logging:
  structured:
    format:
      console: ecs   # Elastic Common Schema
    # Альтернативы: logstash, gelf
```

Для более ранних версий – через `Logback` + `logstash-logback-encoder`:

```xml
<!-- logback-spring.xml -->
<configuration>
    <appender name="JSON" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="net.logstash.logback.encoder.LogstashEncoder">
            <includeMdcKeyName>traceId</includeMdcKeyName>
            <includeMdcKeyName>spanId</includeMdcKeyName>
            <includeMdcKeyName>orderType</includeMdcKeyName>
            <customFields>
                {"service":"order-service","env":"${ENV:-dev}"}
            </customFields>
        </encoder>
    </appender>

    <root level="INFO">
        <appender-ref ref="JSON"/>
    </root>
</configuration>
```

Добавление контекста через `MDC` (Mapped Diagnostic Context):

```java
import java.util.function.Supplier;
import org.slf4j.MDC;

static <T> T withOrderType(String orderType, Supplier<T> action) {
    String previousOrderType = MDC.get("orderType");
    MDC.put("orderType", orderType);
    try {
        return action.get();
    } finally {
        if (previousOrderType == null) {
            MDC.remove("orderType");
        } else {
            MDC.put("orderType", previousOrderType);
        }
    }
}

// Внутри внешнего вызова с orderType=pickup:
return withOrderType("online", () -> {
    log.info("Creating order");
    return orderService.create(request);
});
```

В логе вложенного вызова виден `online`, после выхода снова виден `pickup`. Если исходно ключа не было, после выхода он снова отсутствует. `MDC.remove("orderType")` без сохранения прежнего значения корректен только для второго случая. Остальные ключи этот helper не меняет. Разбор касается одного потока.

Для стандартного Logback в Boot 3.5 ECS формат включает MDC. Micrometer Tracing использует `traceId` и `spanId`. Для OTel Java agent с инструментированием Logback действуют другие имена, см. Q15. [Spring Boot 3.5: structured logging](https://docs.spring.io/spring-boot/3.5/reference/features/logging.html#features.logging.structured)

## Q13. (!) Как работает distributed tracing и из чего состоит трейс?

```text
HTTP-клиент передал W3C Trace Context:
traceparent: 00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01
На принимающей стороне работает совместимый propagator и создаётся server span. Какие идентификаторы связывают вызовы и что получит собственное значение?
```

**Distributed tracing** отслеживает путь одного запроса через множество сервисов и собирает его в единую картину. Решает главную боль микросервисов: «запрос медленный, но в каком из десяти сервисов он застрял?». Работает за счёт сквозного идентификатора (`traceId`), который передаётся вместе с запросом и связывает все вызванные операции в одно дерево.

Основные понятия:
- **Trace** – записанная часть пути запроса. Родительские связи образуют дерево, а links могут связывать операции дополнительно
- **Span** – единица работы в одном сервисе (HTTP-вызов, запрос к БД, обращение к кэшу)
- **TraceId** – уникальный идентификатор трейса (128 бит в W3C формате), общий для всех span'ов запроса
- **SpanId** – уникальный идентификатор span'а
- **Parent SpanId** – ссылка на родительский span; именно она выстраивает span'ы в дерево
- **Baggage** – отдельно распространяемые пары ключ–значение. Их не переносят автоматически в атрибуты span и не используют для доверенной авторизации

~~~mermaid
gantt
    title Distributed Trace: POST /api/orders
    dateFormat x
    axisFormat %L ms
    tickInterval 50millisecond
    todayMarker off

    section API Gateway
    gateway.request           :0, 350

    section Order Service
    order.createOrder         :20, 320
    order.validateRequest     :30, 80

    section Payment Service
    payment.charge            :90, 240

    section Database
    db.insertOrder            :250, 320
~~~

Формат контекста `W3C Trace Context` (стандарт):

```
traceparent: 00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01
              |  |                                |                  |
              v  v                                v                  v
           version  trace-id (128 bit)        parent-id (64 bit)   flags
```

При совместимой инструментации propagator извлекает контекст из входного носителя и внедряет в исходящий контекст. Новый server span сохраняет trace ID, получает свой span ID и указывает входящий parent ID. W3C задаёт 32 шестнадцатеричных символа для trace ID и 16 для parent ID в версии 00. [W3C Trace Context](https://www.w3.org/TR/trace-context/)

## Q14. Чем отличаются Jaeger и Zipkin?

```text
Сравниваются Jaeger 2.23 и стандартный сервер Zipkin 3.x. Java SDK экспортирует только OTLP и его настройки менять нельзя. Дополнительного преобразователя протоколов в схеме нет. Что следует проверить при выборе backend?
```

Оба backend принимают, хранят и визуализируют spans. В примере Jaeger 2.23 принимает OTLP при включённом receiver, а штатный Zipkin 3.x принимает Zipkin spans на `/api/v2/spans`. Можно сменить экспортёр или использовать преобразование через Collector, если архитектура допускает такую замену.

| Аспект | Jaeger 2.23 | Zipkin 3.x |
|--------|-------------|------------|
| Происхождение | Uber / CNCF | Twitter / OpenZipkin |
| Язык реализации | Go | Java |
| Хранение | Например, Elasticsearch, Cassandra, Badger или in-memory для локального режима | Например, Elasticsearch, Cassandra, MySQL или in-memory |
| Sampling | Есть адаптивные стратегии при соответствующей настройке клиента и сервера | Sampling на стороне инструментации, по возможностям её SDK |
| Интерфейс | Просмотр trace и его span | Просмотр trace и его span |

В схеме Jaeger с Kafka очередь разделяет приём и запись в основное хранилище. [Jaeger 2.23](https://www.jaegertracing.io/docs/2.23/architecture/) · [Zipkin](https://zipkin.io/pages/architecture.html)

Tempo подходит, когда нужен Grafana datasource с TraceQL и хранилищем в object storage. Сравните режимы приёма, скорость поиска, схему отказов и стоимость под собственную нагрузку.

## Q15. Как организовать связку traceId между логами и трейсами?

```text
У сервиса только OpenTelemetry Java agent 2.x с инструментированием Logback MDC, Micrometer Tracing отсутствует. Для синхронного вызова с активным span JSON-энкодер умеет выводить ключи MDC. В Grafana уже есть Loki и Tempo, trace сэмплирован и сохранён. Как связать запись с trace?
```

Цель связки – переходить от «вижу медленный span в трейсе» к «вижу конкретное исключение в логе» за один клик, без ручного перебора логов по времени. Для этого общий `traceId` должен пронизывать оба сигнала. Что нужно сделать:

1. Включить `OpenTelemetry` auto/manual instrumentation – она и генерирует контекст трейса
2. Пробрасывать контекст между сервисами и async-цепочками (иначе в фоновом потоке `traceId` теряется)
3. Выводить идентификаторы в JSON (часто через `MDC`), используя имена полей выбранной инструментации
4. В UI (`Grafana`/`Kibana`) настроить переход лог ↔ trace по этому полю

```java
// OTel Java Agent 2.x, Logback MDC instrumentation.
// JSON encoder configured to include these MDC keys:
// {"trace_id":"4bf92f3577b34da6a3ce929d0e0e4736","span_id":"00f067aa0ba902b7"}
```

Micrometer Tracing в Spring Boot 3.5 использует `traceId` и `spanId`. При ручной записи проверьте валидность `Span.current().getSpanContext()` и восстановите прежние значения MDC после вызова, как в Q12. Асинхронное продолжение требует переноса контекста. [OTel Java agent: Logback MDC](https://opentelemetry.io/docs/zero-code/java/agent/supported-libraries/) · [Spring Boot 3.5: трассировка](https://docs.spring.io/spring-boot/3.5/reference/actuator/tracing.html)

В `Grafana` настраивается переход Logs → Traces через derived fields:

```
# В datasource Loki → Derived Fields:
Name: trace_id
Regex: "trace_id"\s*:\s*"([a-f0-9]{32})"
Internal link: включён
Data source: существующий Tempo datasource
URL/query: ${__value.raw}
```

Проверьте переход по сохранённому trace ID. Лог может содержать валидный ID без доступного трейса, например при sampling или истечении retention. [Grafana: derived fields](https://grafana.com/docs/grafana/latest/datasources/loki/configure/#configure-derived-fields)

## Q16. Что такое exemplars и когда они реально полезны?

```text
График Grafana показывает агрегированный p99 для обычной Prometheus histogram. Prometheus сохраняет exemplars, а datasource сопоставляет trace_id с Tempo. В бакете есть exemplar с этим полем, но не все трейсы попадают в Tempo. Что даёт переход с графика и от чего зависит его результат?
```

Exemplar связывает отдельное наблюдение, например вход в бакет histogram, с контекстом записанного trace. Это выборочный пример измерения. Агрегированный p99 вычисляется по распределению и не идентифицирует конкретный запрос.

```text
# Строка OpenMetrics, один sample и привязанный к нему exemplar
http_server_requests_seconds_bucket{uri="/api/orders",le="0.5"} 1234 # {trace_id="4bf92f3577b34da6a3ce929d0e0e4736"} 0.487
```

Spring Boot 3.5 с `micrometer-registry-prometheus` поддерживает exemplars при наличии `SpanContext` (автонастройка при Micrometer Tracing). Нужны формат с поддержкой exemplars, например OpenMetrics, и включённое сохранение exemplars на стороне Prometheus. Переход из Grafana сработает, если совпадает имя поля и trace сохранён и доступен в backend. [Spring Boot 3.5: Prometheus](https://docs.spring.io/spring-boot/3.5/reference/actuator/metrics.html#actuator.metrics.export.prometheus) · [Prometheus: exemplar storage](https://prometheus.io/docs/prometheus/latest/feature_flags/#exemplars-storage)

Когда польза максимальна:
- Есть гистограммы latency
- Есть трассировка с достаточным sampling
- Команда реально расследует инциденты через метрики
- Используете `Grafana` 9+ с поддержкой exemplars на графиках

В `Grafana` exemplars отображаются как кликабельные точки на графике – клик открывает трейс в `Tempo`/`Jaeger`.

## Q17. (!) Что такое OpenTelemetry и почему это стандарт де-факто?

> [!quiz-input]
>
> ~~~text
> Одна Java-библиотека используется в двух командах с разными tracing backend. Оба backend принимают данные через доступные экспортёры, а приложение контролирует runtime-конфигурацию. Что можно оставить общим в библиотеке и где настраивается путь передачи данных?
> ~~~

`OpenTelemetry` (`OTel`) – это vendor-neutral фреймворк для сбора, обработки и экспорта телеметрии (метрики, логи, трейсы). Стандартом де-факто он стал потому, что решил главную боль рынка – vendor lock-in: раньше переход с одного APM на другой означал переинструментировать весь код, теперь инструментация едина, а замену backend часто можно выполнить на границе экспорта. Запросы, дашборды и схемы индексации при миграции проверяют отдельно. Сам OTel – результат слияния `OpenTracing` и `OpenCensus` под эгидой `CNCF`, то есть консолидация двух конкурировавших стандартов в один.

Почему это стандарт:
- **Vendor-neutral**: библиотека создаёт spans через OTel API. Приложение настраивает SDK, head sampling и экспорт. Collector при наличии в тракте может обработать и направить дальше только полученные данные.
- **Единый контекст** – trace context связывает логи и spans. Метрики могут ссылаться на trace выборочно через exemplars
- **Автоинструментация** – Java agent без изменения кода
- **CNCF Graduated** с 11 мая 2026 года. Совместимость backend зависит от сигналов, экспортёра, семантических соглашений и настроек. [Карточка CNCF](https://www.cncf.io/projects/opentelemetry/)
- **W3C Trace Context** – стандартизированный формат передачи контекста

Библиотека остаётся общей при смене транспорта или backend. Если она сама открывает транспорт для spans, выбор приёмника и политика отправки становятся частью её runtime-контракта. Смена экспортёра приложения не заменит этот транспорт. [OTel Trace SDK](https://opentelemetry.io/docs/specs/otel/trace/sdk/#sampling) · [Конфигурация Collector](https://opentelemetry.io/docs/collector/configuration/)

~~~mermaid
graph TB
    subgraph "Приложение (Java)"
        SDK["OTel SDK / Java Agent"]
        Auto["Auto-instrumentation"]
        Manual["Manual instrumentation"]
        Auto --> SDK
        Manual --> SDK
    end

    SDK -->|OTLP| Collector["OTel Collector"]

    Collector -->|метрики через scrape endpoint| Prometheus
    Collector -->|traces| Tempo["Grafana Tempo"]
    Collector -->|logs| Loki["Grafana Loki"]

    Prometheus --> Grafana
    Tempo --> Grafana
    Loki --> Grafana
~~~

## Q18. Как устроена архитектура OpenTelemetry?

```text
Библиотека создаёт span через OTel API. У приложения A включён SDK с SpanProcessor и OTLP exporter. В приложении B только API и no-op провайдер. Как изменится поведение одного и того же вызова библиотеки?
```

Архитектура построена вокруг разделения **API и SDK** – ключевой приём OTel. Код приложения (и библиотек) зависит только от лёгкого стабильного API; вся «тяжёлая» логика – экспорт, sampling, батчинг – живёт в SDK и подключается на старте. Благодаря этому библиотека может быть инструментирована, но если приложение не подключило SDK, инструментация просто обычно использует no-op реализацию API и не экспортирует телеметрию.

**API** – стабильный интерфейс для инструментации кода:
- `Tracer` – создание span'ов
- `Meter` – создание метрик
- `Logger` – вход для LogRecord, обычно через мост из существующего логгера. [Спецификация логов OTel](https://opentelemetry.io/docs/specs/otel/logs/)

**SDK** – реализация API с конфигурацией экспорта, sampling, обработки:
- `SpanProcessor` – батчинг и отправка span'ов
- `SpanExporter` – куда отправлять (OTLP, Jaeger, Zipkin)
- `Sampler` – какой процент трейсов сохранять

**Auto-instrumentation** – Java agent, который инструментирует:
- HTTP-клиенты (`HttpClient`, `OkHttp`, `RestTemplate`, `WebClient`)
- JDBC-драйверы
- Kafka producer/consumer
- gRPC, Redis, MongoDB и другие
- Servlet/Spring MVC контроллеры

**Протокол `OTLP`** (OpenTelemetry Protocol) – протокол экспорта. Возможны OTLP/gRPC и OTLP/HTTP, для HTTP предусмотрены protobuf и JSON-кодирование в спецификации. Проверяйте поддержку выбранным SDK и receiver.

## Q19. Как инструментировать Java-приложение с помощью OpenTelemetry?

```text
Java agent OpenTelemetry 2.x, настройки протокола и отдельных сигналов не переопределены. Локальный Collector открыл только OTLP/gRPC на 4317. Общий endpoint агента указан как http://127.0.0.1:4317. SDK создаёт spans, но Collector их не получает. Что нужно согласовать?
```

Есть три способа, от «ноль изменений в коде» до полного ручного контроля. На практике их комбинируют: agent даёт базовое покрытие фреймворков «из коробки», а ручные span'ы добавляют для важной бизнес-логики, которую agent не видит.

**Вариант 1: Java Agent (zero-code)** – agent на старте через bytecode-инструментацию оборачивает популярные библиотеки (HTTP, JDBC, Kafka). Код не трогаем вообще.

```bash
# Локальный OTLP/gRPC receiver на 4317, агент из закреплённого релиза 2.x
java -javaagent:opentelemetry-javaagent.jar \
  -Dotel.service.name=order-service \
  -Dotel.exporter.otlp.protocol=grpc \
  -Dotel.exporter.otlp.endpoint=http://127.0.0.1:4317 \
  -Dotel.traces.exporter=otlp \
  -jar app.jar
```

В OTel Java agent и Spring Boot starter 2.0+ протокол по умолчанию `http/protobuf`. Выберите gRPC явно либо согласуйте HTTP receiver и endpoint, обычно порт 4318. URL сам по себе не меняет протокол. [Конфигурация Java agent](https://opentelemetry.io/docs/zero-code/java/agent/configuration/#sdk-configuration)

**Вариант 2: Spring Boot Starter (конфигурация через application.yml)**

```groovy
// build.gradle: версия закреплена через OTel instrumentation BOM ветки 2.x
dependencies {
    implementation 'io.opentelemetry.instrumentation:opentelemetry-spring-boot-starter'
}
```

```yaml
# application.yml
otel:
  service:
    name: order-service
  exporter:
    otlp:
      protocol: http/protobuf
      endpoint: http://127.0.0.1:4318
```

**Вариант 3: Manual instrumentation (для кастомных span'ов)**. В примере приложение или агент уже подключили SDK к GlobalOpenTelemetry.

```java
import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.context.Scope;

@Service
public class OrderService {
    private final Tracer tracer = GlobalOpenTelemetry.getTracer("order-service");

    public Order processOrder(OrderRequest request) {
        Span span = tracer.spanBuilder("processOrder")
            .setAttribute("order.type", request.getType().name())
            .setAttribute("order.items.count", request.getItems().size())
            .startSpan();

        try (Scope scope = span.makeCurrent()) {
            Order order = validateAndCreate(request);
            span.setAttribute("order.id", order.getId());
            return order;
        } catch (RuntimeException e) {
            span.setStatus(StatusCode.ERROR);
            span.recordException(e);
            throw e;
        } finally {
            span.end();
        }
    }
}
```

С `@WithSpan` аннотацией (требует поддержки аннотации агентом либо настроенного AOP в OTel Spring Boot starter, сам API аннотаций не инструментирует вызов):

```java
@Service
public class PaymentService {

    @WithSpan("chargePayment")
    public PaymentResult charge(
            @SpanAttribute("payment.amount") BigDecimal amount,
            @SpanAttribute("payment.currency") String currency) {
        // span создаётся автоматически
        return gateway.charge(amount, currency);
    }
}
```

## Q20. Что такое OpenTelemetry Collector и зачем он нужен?

> [!quiz-input]
>
> ~~~text
> Три сервиса отправляют OTLP. Требуется применить политику фильтрации в одном месте и независимо направлять сигналы. При сбое backend локальная очередь Collector ограничена, процесс может быть перезапущен. Какую роль играет Collector и какие гарантии зависят от настроек?
> ~~~

`OTel Collector` – это прокси/агрегатор телеметрии между приложениями и backend'ами. Идея в том, чтобы вынести всю логику обработки и маршрутизации телеметрии из приложений в отдельный процесс. SDK отправляет данные в Collector по OTLP с собственными таймаутами, очередью и политикой повторов; куда, как и сколько отправлять дальше – забота Collector. Это развязывает приложение и инфраструктуру наблюдаемости.

~~~mermaid
graph LR
    App1[Service A] -->|OTLP| R
    App2[Service B] -->|OTLP| R
    App3[Service C] -->|OTLP| R

    subgraph "OTel Collector"
        R[Receivers] --> P[Processors]
        P --> E[Exporters]
    end

    E -->|scrape endpoint| Prometheus
    E -->|OTLP| Tempo
    E -->|OTLP| Loki
    E -->|отдельный маршрут| Other[Другой backend]
~~~

Пайплайн Collector: **Receivers → Processors → Exporters**

Пример конфигурации:

```yaml
# Collector Contrib 0.153.0, локальная изолированная фикстура.
# Loki 3.x со structured metadata и схемой v13. Tempo слушает gRPC на 14317.
receivers:
  otlp:
    protocols:
      grpc:
        endpoint: 127.0.0.1:4317
      http:
        endpoint: 127.0.0.1:4318

processors:
  batch:
    timeout: 5s
    send_batch_size: 1024
  memory_limiter:
    check_interval: 1s
    limit_mib: 512
  attributes:
    actions:
      - key: environment
        value: local-fixture
        action: upsert

exporters:
  otlp_grpc/tempo:
    endpoint: 127.0.0.1:14317
    tls:
      insecure: true
  prometheus:
    endpoint: 127.0.0.1:8889
  otlp_http/loki:
    endpoint: http://127.0.0.1:3100/otlp

service:
  pipelines:
    traces:
      receivers: [otlp]
      processors: [memory_limiter, batch]
      exporters: [otlp_grpc/tempo]
    metrics:
      receivers: [otlp]
      processors: [memory_limiter, batch]
      exporters: [prometheus]
    logs:
      receivers: [otlp]
      processors: [memory_limiter, attributes, batch]
      exporters: [otlp_http/loki]
```

Зачем Collector, а не прямой экспорт:
- **Буферизация** сглаживает краткие сбои при включённых очередях и повторах. Потери возможны при заполнении очереди, истечении повторов или перезапуске процесса с очередью в памяти
  Например, если в момент аварийного завершения Collector 200 элементов находятся только в очереди в памяти, ещё не доставлены и отправитель их не повторяет, эти 200 элементов после рестарта потеряны.
- **Обработка** – фильтрация, добавление атрибутов, tail-based sampling
- **Роутинг** – одна точка для отправки в несколько backends
- **Изоляция** – смена backend не требует передеплоя приложений

В примере Prometheus опрашивает exporter на порту 8889. Loki получает logs через OTLP/HTTP по пути `/otlp/v1/logs` после добавления пути сигнала экспортёром. В Collector 0.153.0 типы OTLP-экспортёров называются `otlp_grpc` и `otlp_http`. Здесь `otlp` остаётся именем receiver. Для межузловой передачи задают учётные данные, TLS и лимиты. [Collector configuration](https://opentelemetry.io/docs/collector/configuration/) · [Loki: OTLP](https://grafana.com/docs/loki/latest/send-data/otel/)

## Q21. Как устроен стек Grafana и что входит в LGTM?

> [!quiz-input]
>
> ~~~text
> На одном экране дежурному нужно связать LogQL-запрос по логам, TraceQL-поиск трейсов и PromQL-график по долговременным метрикам. Сигналы хранятся в трёх отдельных источниках данных. Сопоставьте каждый запрос с одним из компонентов LGTM и укажите, в каком компоненте дежурный увидит результаты.
> ~~~

**LGTM** – это open-source observability stack от `Grafana Labs`, закрывающий все три столпа одним связным набором инструментов с общим UI. Аббревиатура – это четыре продукта по столпам: метрики, логи, трейсы плюс единая визуализация.

| Компонент | Назначение | Язык запросов |
|-----------|-----------|---------------|
| **L**oki | Агрегация логов | `LogQL` |
| **G**rafana | Визуализация и дашборды | – |
| **T**empo | Хранение трейсов | `TraceQL` |
| **M**imir | Long-term storage метрик (Prometheus-совместимый) | `PromQL` |

~~~mermaid
graph TB
    subgraph "LGTM Stack"
        Mimir["Mimir (Метрики)"]
        Loki["Loki (Логи)"]
        Tempo["Tempo (Трейсы)"]
        Grafana["Grafana (UI)"]
    end

    OTel["OTel Collector"] --> Mimir
    OTel --> Loki
    OTel --> Tempo

    Mimir --> Grafana
    Loki --> Grafana
    Tempo --> Grafana

    Grafana --> Alert["Alerting"]
    Grafana --> Dash["Dashboards"]
~~~

Grafana запрашивает данные у отдельных backend. Корреляцию настраивают по общим полям и ссылкам datasource. Loki индексирует метки потока, Tempo хранит блоки трейсов и поддерживает поиск TraceQL. Сравнивайте расходы на одинаковой нагрузке. [Grafana: LGTM для локальной разработки](https://grafana.com/docs/opentelemetry/docker-lgtm/)

## Q22. Как проектировать эффективные дашборды?

```text
Цель дашборда дежурного: за две минуты определить затронутый маршрут и версию, оценить SLO и перейти к диагностике. На одном экране помещается шесть панелей. Состояние пулов и heap нужны при расследовании конкретного сервиса. Как распределить данные по уровням?
```

Главный принцип: дашборд – инструмент для ответа на конкретный вопрос во время инцидента, а не витрина всех доступных метрик. Поэтому его проектируют сверху вниз – от «всё ли в порядке в целом» к деталям, и каждый уровень отвечает своей аудитории и стадии расследования (по Brad Buehler / Grafana Labs).

**Уровни дашбордов:**
1. **Overview / Service Map** – общая здоровье системы, SLO compliance
2. **Service-level** – RED-метрики конкретного сервиса
3. **Debug** – детальные метрики для расследования

**Правила:**
- Каждый дашборд отвечает на один вопрос
- Первый ряд – ключевые SLI (зелёный/красный статус)
- Окно по умолчанию соответствует сценарию дежурного. Для связи с релизом и SLO показывайте время изменения и окно расчёта SLI
- Используйте template variables (`$service`, `$environment`)
- Добавляйте ссылки на runbook и связанные дашборды

**Типичная структура service-дашборда:**

```
┌─────────────────────────────────────────────┐
│  SLO Status: 99.95% ✓    Error Budget: 72%  │
├──────────────┬──────────────┬───────────────┤
│ Request Rate │  Error Rate  │   Latency     │
│   (R.E.D.)   │              │  p50/p95/p99  │
├──────────────┴──────────────┴───────────────┤
│         Saturation: CPU / Memory / Pools    │
├─────────────────────────────────────────────┤
│         Business Metrics: Orders / Revenue  │
└─────────────────────────────────────────────┘
```

## Q23. (!) Как объяснить SLI, SLO, SLA и error budget на практике?

```text
За скользящие 30 суток было 2 000 000 допустимых HTTP-запросов, из них 1200 плохих по принятому критерию. SLO: 99,9% хороших запросов. Внешнее SLA отдельно задаёт 99,5% по тому же SLI. Как вычислить SLI, бюджет в запросах и остаток?
```

Эти три понятия выстроены в цепочку «измеряю → ставлю цель → обещаю клиенту»: SLI – то, что меряем; SLO – цель, которую ставим себе по этому SLI; SLA – соглашение с потребителем об уровне сервиса и последствиях нарушения. Error budget – производная от SLO: сколько деградации мы можем себе позволить, оставаясь в цели.

| Термин | Определение | Пример |
|--------|------------|--------|
| `SLI` (Service Level Indicator) | Измеритель качества сервиса (число) | Доля успешных запросов (2xx/3xx) |
| `SLO` (Service Level Objective) | Внутренняя цель по SLI | 99.9% успешности за 30 дней |
| `SLA` (Service Level Agreement) | Контракт с клиентом (юридический) | 99.5% uptime, иначе кредиты |
| `Error budget` | Допустимая доля деградации (= 100% − SLO) | 0,1% допустимых запросов |

Ключевая разница `SLO` vs `SLA`:
- `SLO` задаёт целевой уровень. При одинаковых способе измерения и окне внутренний SLO можно сделать строже SLA
- `SLA` – внешний контракт с финансовыми последствиями
- Типично: `SLO` = 99.9%, `SLA` = 99.5%

Практический смысл error budget – он превращает надёжность в управляемый ресурс и снимает вечный спор «фичи против стабильности». Пока бюджет есть, можно рисковать и катить фичи быстро; когда исчерпан – команда замораживает risky-релизы и переключается на работу над надёжностью. Решение принимается по числу, а не по интуиции.

Типичные `SLI` для backend-сервиса:
- **Availability** – доля успешных запросов
- **Latency** – доля допустимых запросов с длительностью ≤ 500 мс
- **Correctness** – доля запросов с корректным результатом
- **Freshness** – данные не старше N секунд

```
# PromQL: SLI – доля успешных запросов за 30 дней
sum(increase(http_requests_total{status=~"2..|3.."}[30d]))
/
sum(increase(http_requests_total[30d]))
```

В кейсе SLI = 99,94%. Бюджет = 2 000 плохих запросов, израсходовано 1 200, осталось 800 (40%). Для другого SLO, который измеряется долей времени доступности, 0,1% за ровно 30 дней равны 43,2 мин. Для request-based SLI перевод требует модели потока и доли отказов. В PromQL выше предполагаются все допустимые запросы и успех по 2xx/3xx. Отсутствие трафика обрабатывают отдельно. [Google SRE: SLO](https://sre.google/workbook/implementing-slos/)

## Q24. (!) Как проектировать алертинг без alert fatigue?

```text
Дежурный получает page на CPU > 80%, хотя пользовательские SLI остаются в норме и немедленного действия нет. При реальной деградации 15 экземпляров создают похожие уведомления. Цель: оставить срочную реакцию на влияние на пользователя и одну группу уведомлений на сервис. Что изменить?
```

Alert fatigue – это когда дежурный перестаёт верить алертам из-за их количества и шума, и в итоге пропускает настоящий инцидент. Срочные алерты должны указывать на пользовательские симптомы или на состояние, требующее немедленного вмешательства, чтобы их предотвратить. Принципы:

- Алертить по **пользовательскому impact**, а не по шумным низкоуровневым метрикам (высокий CPU сам по себе – не проблема, пока пользователи не страдают)
- Разделять severity: `page` (разбудить) / `ticket` (рабочий день) / `info` (FYI)
- Добавлять **runbook** к каждому алерту – чтобы разбуженный дежурный знал, что делать
- Делать **dedup** и **suppression** (группировать связанные алерты, чтобы один инцидент не порождал лавину уведомлений)

**Правило: каждый page-алерт должен требовать немедленного человеческого действия.** Если на алерт можно не реагировать – это не page.

Структура хорошего алерта:
```yaml
# Prometheus alerting rule
groups:
  - name: slo-alerts
    rules:
      - alert: HighErrorRate
        expr: |
          sum by (service) (rate(http_requests_total{status=~"5.."}[5m]))
          /
          sum by (service) (rate(http_requests_total[5m])) > 0.01
        for: 5m
        labels:
          severity: page
          team: backend
        annotations:
          summary: "Error rate > 1% для {{ $labels.service }}"
          description: "Текущий error rate: {{ $value | humanizePercentage }}"
          runbook: "https://wiki.example.com/runbooks/high-error-rate"
          dashboard: "https://grafana.example.com/d/svc-overview"
```

Anti-pattern: сотни алертов "на всякий случай", которые никто не обслуживает. Каждый неработающий алерт снижает доверие ко всему алертингу.

Правило предполагает, что 5xx образуют все плохие события в этом SLI, метрики имеют лейбл `service` и есть достаточно трафика. При малом трафике задайте отдельную политику минимального объёма или synthetic-проверку. `for: 5m` требует непрерывно истинного выражения в последовательных вычислениях.

## Q25. Что такое burn rate alerting и чем оно лучше threshold-алертов?

```text
SLO 99,9% хороших запросов за 30 суток (720 ч). Поток допустимых запросов постоянен. Доля плохих запросов 2% за последние 1 ч и 0,5% за последние 5 мин. Page требует burn rate > 14,4 в обоих окнах. Какой бюджет потрачен за час и будет ли page?
```

Burn rate равен наблюдаемой доле плохих событий, делённой на допустимую долю (1 − SLO). При SLO 99,9% знаменатель равен 0,001. При постоянном потоке burn rate 1 расходует за период ровно весь бюджет. Для реального переменного потока доля потраченного бюджета равна числу плохих запросов в коротком интервале, делённому на бюджет в запросах за полный период. Эквивалентная формула: burn rate × доля всех запросов периода, которые пришли в этом интервале.

В задаче часовой burn rate равен 20, пятиминутный равен 5. При постоянном потоке каждый час несёт 1/720 всех запросов. За час израсходовано 20/720 ≈ 2,78% полного бюджета. Page не срабатывает: превышение есть только в длинном окне.

| Порог | Длинное и короткое окно | Маршрут | Доля бюджета за длинное окно на пороге при постоянном RPS |
|-------|-------------------------|---------|-----------------------------------------------------------|
| 14,4× | 1 ч и 5 мин | Page | 2% |
| 6× | 6 ч и 30 мин | Page | 5% |
| 1× | 3 сут и 6 ч | Ticket | 10% |

```promql
# http_requests_total учитывает все допустимые запросы.
# Лейбл outcome=bad отмечает плохое событие.
(
  sum(rate(http_requests_total{outcome="bad"}[1h]))
  / sum(rate(http_requests_total[1h])) / 0.001 > 14.4
)
and
(
  sum(rate(http_requests_total{outcome="bad"}[5m]))
  / sum(rate(http_requests_total[5m])) / 0.001 > 14.4
)
```

Алерт реализован двумя порогами доли ошибок, нормированными к SLO. Короткое окно проверяет, продолжается ли высокий расход, а длинное снижает чувствительность к кратким скачкам. При нулевом трафике или отсутствующих сериях задайте отдельную политику. Если расход 14,4× продолжится при постоянном RPS и бюджет до начала был целым, его хватит на 50 часов. [Google SRE: multiwindow, multi-burn-rate alerts](https://sre.google/workbook/alerting-on-slos/#6-multiwindow-multi-burn-rate-alerts)

## Q26. Какие стратегии sampling существуют для трейсов?

```text
Все SDK отправляют записанные spans без предварительного отбора. Spans одного trace маршрутизируются в один Collector Contrib 0.153.0 и приходят до решения. Политика должна сохранять trace с хотя бы одним span со статусом ERROR или длительностью trace от 1 с, плюс около 10% обычных. Где можно принять решение?
```

Sampling снижает объём записей, переносимых и хранимых системой. Стоимость и допустимая потеря диагностических случаев зависят от потока и задачи. Head sampling выбирает до результата операции, tail sampling принимает решение по уже полученным spans.

| Стратегия | Описание | Плюсы | Минусы |
|-----------|----------|-------|--------|
| **Head-based** | Решение на входе (вероятностный %), до того как ясен исход | Простота, предсказуемость, не нужна буферизация | Может выбросить интересные трейсы – на входе ещё неизвестно, что запрос упадёт |
| **Tail-based** | Решение по накопленным spans в пределах окна ожидания | Сохраняет именно ошибки и медленные | Требует буферизации всех span'ов трейса – дорого по памяти |
| **Rate limiting** | N трейсов в секунду | Предсказуемый объём | Теряет данные при всплесках |
| **Adaptive** | Динамический % на основе нагрузки | Балансирует стоимость и покрытие | Сложность настройки |

Для кейса применяйте tail sampling к span-ам, которые дошли до одной реплики. В обычной конфигурации любая из показанных политик может выбрать trace. ERROR здесь означает статус span OpenTelemetry, возможна отдельная политика для нужных атрибутов HTTP. Если SDK отбрасывает часть трейсов на входе, Collector работает только с оставшимися.

```yaml
# OTel Collector – tail-based sampling
processors:
  tail_sampling:
    decision_wait: 10s
    policies:
      - name: errors
        type: status_code
        status_code: {status_codes: [ERROR]}
      - name: slow-requests
        type: latency
        latency: {threshold_ms: 1000}
      - name: probabilistic
        type: probabilistic
        probabilistic: {sampling_percentage: 10}
```

В Collector Contrib 0.153.0 `decision_wait` ограничивает ожидание после первого полученного span в стандартном режиме. Полнота зависит от маршрутизации, запаздывания, ёмкости и потерь. Для нескольких реплик нужен стабильный маршрут по trace ID. Если буфер достигает лимита `num_traces`, Collector может вытеснить старый trace до решения. Поздний ERROR также может не повлиять на уже принятое решение.

В контрольном опыте три trace полностью доступны до решения. У первого есть ERROR, второй имеет длительность ровно 1000 мс, третий имеет длительность 999 мс без ERROR и не проходит вероятностный отбор. При этих условиях сохраняются первый и второй. [Tail sampling processor 0.153.0](https://github.com/open-telemetry/opentelemetry-collector-contrib/blob/v0.153.0/processor/tailsamplingprocessor/README.md) · [Граница latency в коде 0.153.0](https://github.com/open-telemetry/opentelemetry-collector-contrib/blob/v0.153.0/processor/tailsamplingprocessor/internal/sampling/latency.go)

## Q27. Как управлять стоимостью логов и трейсов?

```text
Большая часть объёма приходится на здоровые health-check логи. Аудитные записи нужно хранить 365 дней без пропуска, горячий поиск по обычным логам нужен 7 дней, затем доступ по запросу. Биллинг учитывает отдельно входящий объём и хранение. Какие меры влияют на каждую статью?
```

Стоимость observability растёт быстрее трафика, и без управления она легко съедает заметную долю инфра-бюджета. Главная идея экономии – платить за свежесть и детальность только там, где это реально нужно, и резать объём как можно раньше (на агенте, до отправки в хранилище). Рабочие рычаги:

1. **Tiered retention** – горячее/тёплое/холодное хранение (свежие данные нужны быстро и часто, старые – редко и можно медленно):
   - Hot (SSD): последние 3-7 дней – быстрый поиск
   - Warm (HDD): 30 дней – медленнее, дешевле
   - Cold (S3/GCS): 90-365 дней – архив, compliance

2. **Фильтрация на уровне агента**:
   - Drop health-check логов (`/actuator/health`, `/healthz`)
   - Не собирать `DEBUG`/`TRACE` в production
   - Фильтрация по severity в `OTel Collector`

3. **Sampling стратегии** (см. Q26)

4. **Оптимизация индексации**:
   - `Loki`: индексирует только лейблы, не содержимое
   - `Elasticsearch`: используйте `ILM` (Index Lifecycle Management)

5. **Отчётность**: стоимость наблюдаемости должна быть видна рядом с SLA/SLO, иначе оптимизация не приоритизируется.

В кейсе фильтрация успешных health-check записей до биллинговой границы уменьшает ingestion и объём хранения. Retention и tiers отдельно уменьшают расходы на хранение. Сохраните ошибки health-check и аудитные записи, для архива проверьте восстановление и стоимость запросов.

## Q28. Как запускать observability в production без перегруза системы?

```text
Spring Boot 3.5.16. Явный уровень логгера отсутствует, эффективный INFO наследуется от root. Оператор временно включает DEBUG для класса. Экспорт телеметрии идёт через ограниченную очередь, backend иногда недоступен. Как завершить диагностику и избежать роста нагрузки?
```

Сама телеметрия потребляет CPU, память и сеть, поэтому плохо настроенная observability способна уронить тот сервис, который призвана наблюдать. Базовое правило – сбор телеметрии не должен влиять на основной поток обработки запросов: отправка асинхронна, изолирована по ресурсам и деградирует мягко при проблемах с backend. Ключевые практики:

- **Sampling** для трейсов (выбор стратегии по требованию к сохранению ошибок, см. Q26)
- **Разумные уровни логирования**: `INFO`/`WARN` по умолчанию, `DEBUG` – точечно через dynamic log level в runtime
- **Контроль cardinality** меток (см. Q8)
- **Асинхронная отправка** с ограниченной очередью и неблокирующим для запросов поведением при переполнении. Измеряйте drops и ресурсы экспортёра
- **Отдельный пул потоков** для экспорта телеметрии (изоляция от основного пула)
- **Circuit breaker** на отправку: при недоступности backend телеметрия дропается, а не копится в памяти до OOM

```java
// Пример: динамическое изменение уровня логирования через Actuator
// POST /actuator/loggers/com.app.OrderService
// {"configuredLevel": "DEBUG"}

// Через 30 минут вернуть обратно:
// POST /actuator/loggers/com.app.OrderService
// {} // очистить явный уровень и восстановить наследование
```

Нужен баланс: слишком мало данных ломает расследования, слишком много данных ломает бюджет и latency.

Перед правкой сохраните фактический `configuredLevel`. Если он был задан, восстановите именно его. Заранее задайте таймер или процедуру возврата, поскольку запрос к Actuator сам по себе TTL не устанавливает. [Spring Boot: Loggers API](https://docs.spring.io/spring-boot/3.5/api/rest/actuator/loggers.html)

## Q29. Как выбрать стек observability под команду и бюджет?

```text
Команда сравнивает два предложения при одинаковом измеренном объёме. Self-hosted стоит 3000 в месяц плюс 40 часов сопровождения по 100 за час. Managed стоит 5200 плюс 10 часов по той же ставке. Retention, доступ и регион удовлетворяют требованиям в обоих вариантах. Как сравнить полный месячный расход?
```

Главный компромисс при выборе – **self-hosted против managed**: первый дешевле по лицензиям, но требует людей на эксплуатацию; второй дороже, зато снимает операционную нагрузку. Поэтому выбор определяется не «лучшим» инструментом, а размером команды, бюджетом и тем, есть ли кому поддерживать стек.

| Сценарий | Рекомендация |
|----------|-------------|
| Small team, low budget | Сравнить managed и минимальный self-hosted набор с учётом часов сопровождения |
| Enterprise, multi-team | Managed: `Datadog`, `New Relic`, `Dynatrace` |
| Гибрид | Метрики self-hosted (`Prometheus`/`Mimir`), логи/трейсы managed |
| Kubernetes-native | `LGTM` + `OTel Collector` + `Grafana Alloy` |
| Legacy + Cloud | `ELK` для логов + `Prometheus` для метрик |

Критерии выбора:
- **Стоимость владения** (TCO): self-hosted требует FTE на поддержку
- **Зрелость команды**: managed снижает нагрузку на сопровождение, сумма зависит от тарифа и объёма
- **Интеграции**: `OTel`-совместимость – обязательна
- **Vendor lock-in**: `OpenTelemetry` минимизирует зависимость от backend
- **Требования по хранению**: compliance, retention period

В кейсе self-hosted стоит 7 000, managed 6 200 в месяц. Разница 800 при одинаковых требованиях. Часы on-call, перенос данных и рост трафика могут изменить решение, если они не вошли в расчёт.

## Q30. Как observability помогает в инциденте и постмортеме?

```text
10:15 UTC выросла доля 5xx на заказах. Span payment.charge завершился ошибкой. Лог с тем же traceId сообщает TLS certificate expired, а проверка подтверждает истёкший сертификат на том же endpoint. После замены сертификата 5xx вернулись к базовому уровню. Какие факты попадут в таймлайн и как проверить восстановление?
```

Observability может сократить два ключевых времени: MTTD (как быстро заметили) и MTTR (как быстро починили). Во время инцидента она ведёт инженера от симптома к причине по тем же трём столпам; в постмортеме – даёт фактический таймлайн вместо догадок «по памяти». Разберём оба этапа.

**Во время инцидента:**
1. Фиксируем impact по SLI/бизнес-метрикам – «сколько пользователей затронуто»
2. Локализуем деградацию по trace/service map – "какой сервис виноват"
3. Подтверждаем причину логами – "конкретная ошибка"
4. Проверяем корреляцию с деплоем/изменением конфигурации

**В постмортеме:**
- Формируем **timeline** инцидента по данным observability
- Добавляем контрольные метрики и алерты, чтобы ловить проблему раньше
- Закрываем пробелы в runbook
- Фиксируем preventative actions с дедлайнами

Формат timeline:
```
10:15 UTC: Алерт: error rate > 1% (order-service)
10:17 UTC: Дашборд: p99 latency 2.3s (обычно 200ms)
10:19 UTC: span payment.charge завершился ошибкой
10:22 UTC: связанный лог содержит TLS certificate expired
10:25 UTC: срок действия сертификата на том же endpoint проверен
10:28 UTC: Fix: обновлён сертификат, restart
10:32 UTC: Recovery: error rate < 0.1%, p99 = 180ms
```

## Q31. Как внедрять observability в CI/CD и релизный процесс?

> [!quiz-input]
>
> ~~~text
> Canary и stable маркируются раздельно. Для новой версии за каждое 5-минутное окно проверяют долю ответов 5xx среди всех учтённых ответов этой же версии. Успех требует долю строго меньше 1% и оценку объёма не ниже 100 ответов. Сразу после запуска canary запрос Prometheus вернул пустой вектор. Успешная проверка обязательна для promotion. Как обработать этот результат?
> ~~~

Идея – превратить телеметрию из «послеаварийного» инструмента в часть контура релиза: пусть данные observability сами решают, безопасен ли деплой, и откатывают его без человека. Тогда плохой релиз ловится за минуты автоматикой, а не за часы по жалобам. Что для этого делают:

- На **pre-prod** проверять, что новые endpoints вообще отдают обязательные метрики/логи/трейсы
- При **canary** сравнивать SLI новой и старой версии при сопоставимом трафике или проверять абсолютный guardrail с минимальной выборкой
- **Rollback** по guardrail-метрикам (error rate, latency) – без ручного вмешательства
- Хранить связь release → dashboard → trace samples, чтобы по каждому релизу был быстрый доступ к его телеметрии

~~~mermaid
graph LR
    Deploy["Deploy (Canary 5%)"] --> Compare["Сравнить SLI"]
    Compare -->|"SLI OK"| Promote["Promote → 100%"]
    Compare -->|"SLI вне порога при достаточном объёме"| Rollback["Откат по политике"]
    Compare -->|"Пустой результат или недостаточный объём"| Pause["Пауза: текущая проверка Inconclusive"]

    Promote --> Validate["Post-deploy validation"]
    Validate -->|"30 min OK"| Done["✓ Release complete"]
    Validate -->|"Degradation"| Rollback
~~~

Пример guardrail-проверки:

```yaml
# Argo Rollouts: локальная фикстура, аргументы передаёт Rollout.
apiVersion: argoproj.io/v1alpha1
kind: AnalysisTemplate
metadata:
  name: canary-error-rate
spec:
  args:
    - name: service
    - name: version
  metrics:
    - name: error-rate
      provider:
        prometheus:
          address: http://prometheus:9090
          query: |
            (
              sum(increase(http_requests_total{outcome="bad",app="{{args.service}}",version="{{args.version}}"}[5m]))
            )
            /
            (sum(increase(http_requests_total{app="{{args.service}}",version="{{args.version}}"}[5m])) >= 100)
      successCondition: len(result) == 1 && !isNaN(result[0]) && result[0] < 0.01
      failureCondition: len(result) == 1 && !isNaN(result[0]) && result[0] >= 0.01
      failureLimit: 0
      inconclusiveLimit: 0
      interval: 60s
      count: 5
```

Фикстура считает каждый ответ ровно один раз. `outcome="bad"` обозначает только 5xx, серия этого исхода инициализируется нулём на каждом canary target. Сумма по всем исходам даёт знаменатель для той же версии и сервиса. Пример предполагает достаточное покрытие scrape всех этих target. Если пропала лишь часть target, одной проверки суммарного объёма мало, нужна отдельная проверка покрытия.

`increase` экстраполирует прирост к границам окна. Например, при 270 с между крайними samples и 91 фактическом ответе между ними оценка может составить примерно 101,1 за 300 с. Если 100 ответов являются жёстким минимумом, используйте источник точного количества событий в окне. [Prometheus: increase](https://prometheus.io/docs/prometheus/latest/querying/functions/#increase)

Если знаменатель ниже порога, отсутствует либо отсутствует вся серия числителя, результат пуст. При ненулевом достаточном знаменателе и нулевом приросте bad-счётчика результат равен 0. В inline analysis с `inconclusiveLimit: 0` первая неопределённая оценка завершает этот AnalysisRun как Inconclusive и приостанавливает продвижение. После прогрева нужна отдельная проверка в новом прогоне или согласованная процедура возобновления. Статус Failed при выходе SLI за порог ведёт к прерыванию rollout. [Argo Rollouts: Prometheus](https://argo-rollouts.readthedocs.io/en/stable/analysis/prometheus/) · [Argo Rollouts: Inconclusive](https://argo-rollouts.readthedocs.io/en/stable/features/analysis/#inconclusive-runs)

Так observability становится частью качества релиза, а не "послерелизной задачей".

## Q32. (!) Какие anti-patterns в observability встречаются чаще всего?

```text
Два соседних scrape одного процесса разделены 15 с, перезапусков нет. Между ними 30 операций завершились успешно. В момент обоих scrape активных операций нет. Требуется измерить средний темп успешных завершений по этому процессу в этом интервале. Какая инструментация сохранит нужные события и какой темп получится?
```

Большинство провалов observability сводятся к двум корневым ошибкам: собирать данные без цели (отсюда расходы и шум) и собирать их без контекста для корреляции (отсюда невозможность диагностики). Ниже – самые частые антипаттерны и как их закрывать.

| Anti-pattern | Проблема | Решение |
|-------------|----------|---------|
| «Собираем всё подряд» | Огромные расходы, шум | Определить SLI, собирать целенаправленно |
| Логи без структуры | Невозможно искать и фильтровать | Structured logging (JSON) |
| Логи без `traceId` | Нет корреляции с трейсами | `OpenTelemetry` + MDC |
| High cardinality лейблы | OOM Prometheus, медленные запросы | Никогда `userId`/`requestId` в лейблах |
| Алертинг без runbook | Инцидент = паника, долгий MTTR | Runbook обязателен для page-алертов |
| Нет бизнес-метрик | Непонятен impact на пользователей | Добавить: конверсия, оплаты, отказы |
| Copy-paste дашборды | Дрифт, никто не поддерживает | Dashboard-as-code (Grafonnet, Terraform) |
| `DEBUG` в production | Огромный объём логов, деградация I/O | Dynamic log levels через Actuator |
| Все метрики – `Gauge` | Пропуск завершённых операций, если gauge показывает только число активных | Использовать `Counter` для rate-метрик |

Увеличивайте Counter один раз при каждом успешном завершении. В заданном процессе разность двух показаний равна 30, средний темп за измеренные 15 с составляет `30 / 15 = 2` успешных завершения/с. Если в том же интервале добавятся 15 завершений с ошибкой, успехов по-прежнему 2/с. Для общего темпа отдельный счётчик всех исходов или сумма их приростов даст `45 / 15 = 3` завершения/с.

Gauge активных задач равен 0 в обеих точках. Эти наблюдения совместимы и с отсутствием работы, и с 45 завершениями между scrape. Для рабочего ряда Prometheus применяют `rate()` к счётчику на окне с достаточным числом samples. `rate()` учитывает сбросы и экстраполирует границы окна, тогда как расчёт выше использует ровно два заданных показания и фактический интервал между ними. [Prometheus: rate](https://prometheus.io/docs/prometheus/latest/querying/functions/#rate)

## Q33. Как оценить зрелость observability в команде?

```text
Команда определила SLO, страницы содержат runbook, но дежурный вручную ищет связанные события между системами. В трёх сравнимых инцидентах больше всего времени ушло на поиск версии и затронутой зависимости. Что проверить в следующем упражнении, чтобы измерить улучшение способности команды?
```

Зрелость измеряют не количеством дашбордов, а тем, насколько быстро и уверенно команда отвечает на вопрос «что сейчас сломалось и почему». Учебная шкала ниже описывает путь от пассивных графиков к проактивному предотвращению проблем – каждый уровень добавляет новую способность поверх предыдущего.

| Уровень | Описание | Признаки |
|---------|----------|----------|
| **L1** | Базовый мониторинг | Есть графики, нет actionable алертов |
| **L2** | SLO-driven | Определены SLI/SLO, есть runbooks |
| **L3** | Корреляция | Кросс-функциональная диагностика метрики+логи+трейсы |
| **L4** | Встроенная | Observability в SDLC, CI/CD guardrails, auto-rollback |
| **L5** | Проактивная | Anomaly detection, capacity planning, chaos engineering |

Практический критерий зрелости: **MTTD** (Mean Time to Detect) и **MTTR** (Mean Time to Resolve) снижаются, а не растут вместе с масштабом системы.

Чек-лист для самооценки:
- [ ] Все сервисы экспортируют RED-метрики
- [ ] Structured logging с `traceId` во всех сервисах
- [ ] Distributed tracing покрывает все inter-service вызовы
- [ ] SLO определены для критичных сервисов
- [ ] Алерты имеют runbooks и severity levels
- [ ] Дашборды организованы по уровням (overview → service → debug)
- [ ] Observability проверяется в CI/CD pipeline
- [ ] Команда проводит регулярные "observability reviews"

---

---

В кейсе повторите упражнение со сквозной привязкой к версии и зависимости. Измеряйте время до локализации от начала инцидента и от первого сигнала отдельно. Сопоставляйте инциденты по тяжести и характеру. среднее само по себе не показывает, что изменилось.

## Q34. OpenTelemetry Collector: архитектура, pipeline и processors?

```text
Collector Contrib 0.153.0 получает 3 spans одного trace: два имеют статус UNSET, один ERROR. Требуется либо убрать отдельные ошибочные spans из потока, либо сохранить целиком только трейсы, в которых есть ERROR. Все три spans доступны на одном экземпляре до решения. Чем отличаются эти задачи?
```

**OpenTelemetry Collector** – независимый компонент для получения, обработки и экспорта телеметрии (метрики, логи, трейсы). Избавляет от необходимости конфигурировать каждый SDK для каждого backend.

**Архитектура Collector:**

```
[Receivers]  →  [Processors]  →  [Exporters]
    ↑                                 ↓
OTLP, Jaeger,              Prometheus, Jaeger,
Prometheus,                OTLP, Loki, Tempo,
Fluent Bit, ...            Elasticsearch, ...
```

**Pipeline в конфигурации:**

```yaml
# Collector Contrib 0.153.0, локальная изолированная фикстура.
# Loki 3.x со structured metadata и схемой v13. Tempo слушает gRPC на 14317.
receivers:
  otlp:
    protocols:
      grpc:
        endpoint: 127.0.0.1:4317
      http:
        endpoint: 127.0.0.1:4318
  prometheus:
    config:
      scrape_configs:
        - job_name: 'myapp'
          static_configs:
            - targets: ['localhost:8080']

processors:
  batch:              # Буферизация для снижения нагрузки на backend
    timeout: 5s
    send_batch_size: 1000
  memory_limiter:     # Ограничение памяти Collector
    check_interval: 1s
    limit_mib: 512
  filter/errors:      # Удалить отдельные ERROR spans
    error_mode: ignore
    trace_conditions:
      - 'span.status.code == STATUS_CODE_ERROR'
  resource:           # Добавление атрибутов ко всем данным
    attributes:
      - key: environment
        value: local-fixture
        action: insert

exporters:
  otlp_grpc:
    endpoint: 127.0.0.1:14317  # Grafana Tempo
    tls:
      insecure: true          # только локальная фикстура
  prometheus:
    endpoint: "127.0.0.1:8889"
  otlp_http/loki:
    endpoint: http://127.0.0.1:3100/otlp

service:
  pipelines:
    traces:
      receivers: [otlp]
      processors: [memory_limiter, filter/errors, batch]
      exporters: [otlp_grpc]
    metrics:
      receivers: [otlp, prometheus]
      processors: [memory_limiter, resource, batch]
      exporters: [prometheus]
    logs:
      receivers: [otlp]
      processors: [memory_limiter, batch]
      exporters: [otlp_http/loki]
```

**Режимы деплоя.** Ключевой выбор – где запускать Collector. Для полноценного tail sampling соберите все нужные spans одного trace на одном экземпляре до решения. В распределённой системе это обычно выделенный gateway или несколько реплик с маршрутизацией по trace ID. Агент отдельного сервиса обычно видит только часть trace.

| Режим | Описание | Когда использовать |
|-------|---------|-------------------|
| **Agent** (sidecar) | Рядом с каждым сервисом | Низкая задержка, изоляция |
| **Gateway** (централизованный) | Центральный слой Collector | Упрощение конфигурации, tail-sampling |
| **Комбинированный** | Agent → Gateway | Production с тысячами сервисов |

**Ключевые processors:**
- `batch` – группировка сигналов для экспорта
- `memory_limiter` – контроль использования памяти и обратное давление, с учётом риска потери данных
- `tail_sampling` – решение по spans, полученным в окне ожидания
- `probabilistic_sampler` – вероятностный отбор по доступным данным
- `filter` – удаление ненужных данных

---

В показанном pipeline filter удалит ERROR span, сохранив два UNSET. Для отбора целых трейсов по наличию ERROR настройте `tail_sampling` как в Q26. Это сохранит три spans при соблюдении условий задачи. Если перед единственной политикой отбора по ERROR поставить этот filter, sampler получит два UNSET и не экспортирует ни одного span данного trace. [Filter processor 0.153.0](https://github.com/open-telemetry/opentelemetry-collector-contrib/blob/v0.153.0/processor/filterprocessor/README.md)

## Q35. Что такое Continuous Profiling и как его делают (Pyroscope, Grafana Phlare, eBPF)?

```text
После релиза CPU сервиса вырос на 20% при том же RPS и сопоставимом типе запросов. Метрики показывают процесс, а sample трейсов не указывает горячий метод. Доступны сравнимые по длительности CPU-профили Java на Linux. Как интерпретировать профиль и выбрать способ сбора?
```

**Continuous Profiling** – постоянный, низконакладной сбор профилей производительности прямо в production, в отличие от разового профилирования, которое запускают вручную уже после того, как проблема случилась. Часто называют четвёртым столпом observability: метрики/логи/трейсы доводят расследование до конкретного медленного сервиса, а профиль показывает, **в какой именно функции и строке кода** тратятся CPU и память.

**Что даёт:**
- Видит, где CPU/memory тратится на уровне функций и строк кода
- Сэмплирует стеки процессов отдельно от отбора трейсов. Профиль показывает распределение измеряемого ресурса, без перечисления всех вызовов
- Позволяет сравнивать профили между релизами (regression detection)

**Pyroscope** принимает профили от разных источников. Пример CPU-профиля через Java agent Pyroscope под Linux:

```bash
PYROSCOPE_APPLICATION_NAME=orders-fixture \
PYROSCOPE_SERVER_ADDRESS=http://127.0.0.1:4040 \
PYROSCOPE_FORMAT=jfr \
PYROSCOPE_PROFILER_EVENT=cpu \
java -javaagent:pyroscope.jar -jar app.jar
```

**Типы профилей:**

| Тип | Что показывает |
|-----|---------------|
| CPU | Горячие методы, где тратится время CPU |
| Heap Allocation | Объекты, создаваемые в памяти (источник GC-давления) |
| Lock Contention | Конкуренция за мьютексы и monitors |
| Wall Clock | Время, включая ожидание IO |

**eBPF** позволяет собирать стеки снаружи процесса на Linux, например через Alloy `pyroscope.ebpf`. Покрытие зависит от возможностей ядра, прав и раскрутки стека выбранной среды. Для JVM языковой агент даёт профили, включая allocation или lock, при отдельной настройке. Grafana Beyla ориентирована на автоинструментацию запросов и HTTP-сигналы.

**Grafana Phlare** вошла в объединённый проект Grafana Pyroscope. Связка Tempo → Pyroscope настраивается отдельно. Переход к профилю конкретного span требует поддержки корреляции источником и настройки datasource. CPU flame graph показывает долю CPU-сэмплов в стеках, поэтому сравнивайте его с абсолютным CPU и нагрузкой. Он не доказывает сам по себе причину ожидания I/O или длительность GC-паузы. [Java agent Pyroscope](https://grafana.com/docs/pyroscope/latest/configure-client/language-sdks/java/) · [Объединение Phlare и Pyroscope](https://grafana.com/blog/grafana-pyroscope-1-0-release-continuous-profiling/)

**Практические use cases:**
- «Latency spike каждые 10 минут» → проверить GC-события и сопоставить профиль с метриками пауз
- «Deploy увеличил CPU на 20%» → сравнение профилей before/after

---

## Q36. Chaos Engineering и Observability: как связаны?

```text
В локальной фикстуре модель БД возвращает ошибку для 30% вызовов. Гипотеза: за 5 мин успешность клиентских запросов останется ≥ 99%, p95 ≤ 400 мс. При нарушении любого порога эксперимент останавливается. Что измерять, чтобы отличить открытие circuit breaker от эффективного fallback?
```

**Chaos Engineering** – намеренное внесение контролируемых сбоев в систему, чтобы проверить её устойчивость и найти слабые места раньше, чем они проявятся в реальном инциденте.

**Связь с Observability:**

Связь прямая: chaos-эксперимент – это проверка гипотезы, а observability – измерительный прибор для этой проверки. Без неё внесение сбоя превращается в «стрельбу вслепую»: вы сломали что-то, но не видите, как система отреагировала, и не можете подтвердить гипотезу данными.

```
Chaos Experiment:
  1. Гипотеза: при 30% ошибок локальной модели БД пользовательский SLI
     успешности останется ≥ 99%, p95 ≤ 400 мс за 5 мин

  2. Observability во время эксперимента:
     - Метрики: error rate, latency, circuit breaker state
     - Трейсы: видим конкретные падающие запросы
     - Логи: сообщения circuit breaker, fallback

  3. Результат: подтверждаем или опровергаем гипотезу данными
```

**Chaos → обнаружение gaps в observability:**

Типичный результат chaos experiment – «мы не можем объяснить, что произошло, потому что нет метрик/логов для этого компонента». Chaos Engineering показывает слепые зоны observability.

**Инструменты:**

| Инструмент | Тип chaos |
|-----------|-----------|
| Chaos Monkey (Netflix) | Random instance termination |
| Gremlin | Latency injection, CPU stress, network |
| LitmusChaos (k8s) | Pod kill, node drain, network partition |
| Toxiproxy | Сетевые сбои для тестирования |

**Цикл Chaos Engineering + Observability:**
```
Observe → Hypothesize → Experiment → Observe results → Fix gaps → Repeat
```

**Принципы безопасного проведения:**
- Используйте изолированную фикстуру с синтетическим трафиком
- Определи blast radius (максимальный ущерб)
- Останови эксперимент, если метрики выходят за границы
- Фиксируй все гипотезы и результаты (в runbook)

---

Статус breaker подтверждает защитное отключение вызовов, а счётчики попыток и результатов fallback показывают, спасает ли он запросы. Критерий успеха проверяется по пользовательскому SLI. Зафиксируйте baseline, пороги останова и возврат фикстуры в нормальный режим. [Principles of Chaos Engineering](https://principlesofchaos.org/)

## Q37. Alert Fatigue: причины, как бороться, стратегии silencing?

```text
Alertmanager. Форма алерта содержит cluster и service. При подтверждённом недоступном primary БД требуется временно скрыть зависимые предупреждения только в том же кластере. Для планового обслуживания задано отдельное окно с началом и концом. Чем отличаются группировка, inhibition и silence?
```

**Alert Fatigue** – состояние, при котором дежурный перестаёт реагировать на алерты из-за их количества, ложных срабатываний или нерелевантности.

**Причины:**

| Причина | Пример |
|---------|--------|
| Threshold без контекста | «CPU > 80%» – всегда срабатывает, но не влияет на пользователей |
| Слишком низкий порог | Алерт на 1 ошибку из 10000 запросов |
| Дублирование алертов | Один инцидент → 15 алертов из разных систем |
| Нет routing | Алерты о БД приходят фронтенд-разработчику |
| Алерты без runbook | «Что мне делать?» – нет ответа |

**Как бороться.** Общая стратегия – сократить число алертов, добившись, чтобы каждый оставшийся означал реальную проблему и нёс инструкцию к действию. Конкретные приёмы:

1. **SLO-based alerting вместо threshold** – алертить на сгорание бюджета, а не на абсолютный порог метрики:
```yaml
# Алерт на burn rate (сгорание error budget) – более сигнальный
- alert: ErrorBudgetBurnTooFast
  expr: |
    (sum(rate(http_requests_total{status=~"5.."}[1h])) /
     sum(rate(http_requests_total[1h]))) > 14.4 * (1 - 0.999)
  # 14.4x израсходует 2% 30-дневного бюджета за 1 ч при постоянном RPS.
  # Для page добавьте короткое окно по Q25.
```

2. **Severity levels с чёткими определениями:**

| Severity | Требует действия | Время ответа |
|----------|-----------------|-------------|
| P1 (Critical) | Немедленно, звонок | < 5 мин |
| P2 (High) | В течение часа | < 1 часа |
| P3 (Medium) | В рабочее время | < 8 часов |
| P4 (Low) | В бэклог | Следующий спринт |

3. **Дедупликация и группировка** (Alertmanager):
```yaml
# alertmanager.yml
route:
  receiver: fixture-oncall
  group_by: ['alertname', 'cluster', 'service']
  group_wait: 30s      # Подождать, агрегировать связанные алерты
  group_interval: 5m
  repeat_interval: 4h
receivers:
  - name: fixture-oncall
```

4. **Управление уведомлениями.** Alertmanager grouping объединяет алерты по выбранным меткам. Inhibition подавляет уведомление о зависимом алерте при активном исходном алерте. Для кейса задайте равенство `cluster` и требуйте эту метку с обеих сторон. Silence подавляет уведомления по matchers на заданный срок. Для регулярного расписания применяют настройки времени маршрута. Проверьте, что независимый пользовательский page остаётся активным. [Alertmanager](https://prometheus.io/docs/alerting/latest/alertmanager/)

5. **Регулярный audit:** подсчитай алерты за месяц – те, на которые никто не реагирует, удалить или понизить severity.

---

## Q38. Что включать в Runbook для автоматизации реакции на инцидент?

```text
Фикстура: рост 5xx после релиза совпал с миграцией. Дежурный имеет read-only доступ, изменение требует подтверждения владельца. Предыдущая версия совместима со схемой только до завершения миграции. Что должно быть в автоматизируемом runbook до любой попытки отката?
```

**Runbook** – документ с инструкциями по реагированию на конкретный алерт или инцидент. Цель: дежурный без знания системы может следовать runbook и решить проблему.

**Структура учебного Runbook для OrderService:**

```markdown
# OrderService: рост 5xx
Алерт: OrderServiceErrorRateHigh. Владелец: team-orders.
Сигнал: доля 5xx на POST /api/v1/orders выше 5% за 5 мин.
Сначала оценить объём запросов, затронутые версии и регионы.
Из временной шкалы релиза и логов миграции проверить состояние схемы.
Сопоставить ошибки с traceId, длительностью БД, пулом и состоянием очереди.
Подготовить план отката только после проверки совместимости схемы и версии.
Изменение выполняет уполномоченный оператор с подтверждением владельца.
Если совместимости нет, эскалировать владельцу и остановить rollout.
Проверить возврат 5xx к базовому уровню при реальном трафике.
Эскалация владельцу и on-call SRE при нерешённом инциденте через 15 мин.
Записать время, действия, проверку восстановления и ссылку на постмортем.
```

**Ключевые принципы хорошего Runbook:**
- Конкретные команды, не абстрактные инструкции
- Ссылки на дашборды, логи, инструменты
- Указание времени до эскалации
- Признаки успешного разрешения
- Дата последнего обновления и ответственный

**Runbook Automation:** в зрелых командах runbook частично автоматизируется (PagerDuty Runbook Automation, AWS SSM Automation) – сценарий выполняет безопасные диагностические шаги с ограниченным доступом. Изменяющие операции проверяют предусловия, полномочия, повторяемость и признаки остановки.

---

## Q39. FinOps и Observability: стоимость телеметрии и sampling для снижения затрат?

```text
Поток 1 000 000 запросов/с, по одному trace на запрос, средний export payload 10 kB на trace. Используем десятичные единицы, без сжатия и репликации. Без sampling учитываем 1 час; при tail sampling сохраняется 1% объёма после Collector. Что получат отдельно канал до Collector и хранилище?
```

При заданном потоке 1 000 000 × 10 000 B = 10 GB/с, или 36 000 GB (36 TB) за час. Отбор 1% после Collector оставит 360 GB за час на пути хранения без учёта сжатия и репликации. Канал SDK → Collector по-прежнему передаёт около 36 TB за час. Тариф может учитывать записи, объём приёма, индекс, срок хранения, запросы и сетевой трафик отдельно.

**Стратегии снижения стоимости:**

**1. Head-based sampling** (решение на входе):
```bash
# OpenTelemetry SDK autoconfiguration
export OTEL_TRACES_SAMPLER=parentbased_traceidratio
export OTEL_TRACES_SAMPLER_ARG=0.1
```
Для новых корней ожидается около 10%. Для дочерних операций учитывается решение родителя. Ошибки могут обнаружиться уже после отбора. [OTel: переменные SDK](https://opentelemetry.io/docs/specs/otel/configuration/sdk-environment-variables/)

**2. Tail-based sampling** (решение после получения трейса):
```yaml
# OTel Collector: tail_sampling processor
processors:
  tail_sampling:
    decision_wait: 10s
    policies:
      - name: errors-policy
        type: status_code
        status_code: {status_codes: [ERROR]}  # trace со span ERROR, если он доступен к решению
      - name: slow-policy
        type: latency
        latency: {threshold_ms: 1000}         # trace длительностью от 1000 мс по полученным spans
      - name: sample-otherwise
        type: probabilistic
        probabilistic: {sampling_percentage: 5} # около 5% по вероятностной политике
```

При нескольких политиках базового отбора объединяется результат выбора. Trace, подошедший под ERROR и latency, записывается один раз. Окно ожидания, маршрутизация и объём буфера указаны в Q26.

**3. Метрики vs трейсы:** агрегированные метрики дешевле, чем трейсы:
- Для SLO достаточно counter/histogram метрик
- Трейсы – для диагностики конкретных запросов

**4. Log sampling:**
```java
// Логировать DEBUG только 1% запросов
if (ThreadLocalRandom.current().nextInt(100) == 0) {
    log.debug("Request processed: {}", details);
}
```

**5. Cardinality management:**
```java
// BAD: уникальные userId в label – миллионы time series
Counter.builder("http.requests")
    .tag("user_id", userId)  // Exploding cardinality!

// GOOD: только предсказуемые метки
Counter.builder("http.requests")
    .tag("method", method)
    .tag("status", String.valueOf(status))
```

**FinOps чеклист для observability:**
- [ ] Выбор sampling после оценки, на каком участке возникает основная стоимость
- [ ] Retention policy: горячие данные (7 дней) в дорогом, архив в S3
- [ ] Cardinality ограничена (нет userId/sessionId в метриках)
- [ ] Log levels правильные (DEBUG не в production)
- [ ] Дашборд стоимости телеметрии per service

---

## Q40. Synthetic Monitoring: что это и когда нужно?

```text
В 03:00 у учебного магазина нет реальных визитов. Требуется проверить DNS/TLS, доступность HTTPS и завершение тестового checkout без реального платежа. Есть зонд из двух сетей и RUM с реальных посещений. Какие проверки дают сведения в этом окне и чего они не заменяют?
```

**Synthetic Monitoring** – активная проверка работоспособности системы с помощью искусственно созданных запросов (синтетических транзакций), имитирующих поведение пользователя.

**Отличие от Real User Monitoring (RUM):**

| Аспект | Synthetic | RUM |
|--------|-----------|-----|
| Источник данных | Скрипты, запускаемые по расписанию | Реальные пользователи |
| Доступность в 3:00 ночи | Видит (нет пользователей, но мониторинг работает) | Не видит |
| Консистентность | Всегда один и тот же сценарий | Разное поведение |
| Зависимость от трафика | Не зависит | Нет пользователей – нет данных |

**Когда нужно:**

1. **Uptime monitoring** – знать, что сайт доступен 24/7, даже в ночное время:
```yaml
# Blackbox Exporter (Prometheus)
modules:
  http_2xx:
    prober: http
    http:
      valid_status_codes: [200]
      fail_if_not_ssl: true
```

2. **Critical path monitoring** – проверить конкретный бизнес-сценарий:
```javascript
// Playwright Test, отдельный прогон в локальной checkout-фикстуре
// После успешной тестовой оплаты сервер возвращает ID нового тестового заказа.
await page.goto('https://shop.fixture.test/');
await page.fill('#email', 'test@example.com');
await page.click('#checkout');
await expect(page).toHaveURL(/\/confirmation$/);
const confirmation = page.getByTestId("test-order-confirmation");
await expect(confirmation).toBeVisible();
await expect(confirmation).toHaveText(/^Тестовый заказ TEST-[0-9]+ подтверждён$/);
```

3. **Географический мониторинг** – из разных регионов:
- Datadog Synthetics, Grafana Synthetic Monitoring, Checkly, Pingdom
- Обнаруживает CDN-проблемы (работает в Москве, не работает в Лондоне)

4. **SLO baseline без реального трафика** – в staging/canary среде

**Ограничения:**
- Не обнаруживает проблемы, специфичные для конкретных данных или пользователей
- Может измерять задержку и этапы заранее выбранного сценария. RUM показывает распределения для реальных сессий
- Требует поддержки скриптов при изменении UI/API

Фикстура создаёт этот DOM-блок только по подтверждённому результату текущего checkout. При ошибке тестовой оплаты URL может совпасть, но подтверждения с ID заказа не будет.

В кейсе HTTPS probe проверяет доступность из точки запуска, а сценарий checkout проверяет путь до тестового подтверждения. В Blackbox Exporter смотрите `probe_success`. Успешный HTTP-ответ самого exporter ещё не подтверждает успех пробы. Частоту, географию и критичность задают по SLO и сценарию. [Blackbox Exporter](https://github.com/prometheus/blackbox_exporter/blob/master/CONFIGURATION.md)

## Q41. (!) Что такое Micrometer Observation API и какую проблему он решает?

```text
Micrometer Observation 1.15.12. Есть DefaultMeterObservationHandler и tracing handler, рассматриваем записанный span. Операция order.process получает поле type=online и уникальный синтетический orderId=fixture-42. Нужно ограничить число серий и сохранить возможность разбора запроса. Как назначить поля каждому сигналу?
```

`Observation API` (`Micrometer 1.10+`) – единая абстракция инструментации: вы описываете «наблюдение» ОДИН раз, а зарегистрированные handlers могут создать метрики, spans или связанные записи жизненного цикла. До него метрики (`Micrometer`) и трейсинг (`Spring Cloud Sleuth`/`OpenTelemetry`) инструментировались отдельно, дублируя один и тот же код вокруг операции.

```java
Observation.createNotStarted("order.process", registry)
    .lowCardinalityKeyValue("type", orderType)   // тег метрики + атрибут спана
    .highCardinalityKeyValue("orderId", id)      // только атрибут спана
    .observe(() -> processOrder());
```

Ключевое различие тегов:

- **low cardinality** (`lowCardinalityKeyValue`) → попадает и в теги метрик, и в атрибуты спанов.
- **high cardinality** (`highCardinalityKeyValue`) → доступны tracing handler. `DefaultMeterObservationHandler` берёт low-cardinality ключи. Пользовательские обработчики определяют свои правила. Доступность атрибута в backend зависит от отбора и экспорта.

`Spring Boot 3` использует Observation для встроенной инструментации. Для `@Observed` в Boot 3.5 требуется включить `management.observations.annotations.enabled` и иметь AOP на classpath. [Spring Boot 3.5: Observability](https://docs.spring.io/spring-boot/3.5/reference/actuator/observability.html)

В кейсе Timer получает type=online. Оба ключа доступны tracing handler для записи атрибутов. `Observation API` позволяет обернуть вызов один раз и подключить несколько обработчиков.

## Q42. Как работают ObservationRegistry и ObservationHandler?

```text
Micrometer Observation 1.15.12. В новом registry зарегистрирован только DefaultMeterObservationHandler с новым SimpleMeterRegistry. Используются настройки обработчика по умолчанию. Predicate разрешает наблюдение, выполнение заканчивается успешно.

Observation.createNotStarted("order.process", registry)
    .lowCardinalityKeyValue("type", "online")
    .observe(() -> { });

Какой сигнал можно проверить после завершения и что нужно для появления другого?
```

- `ObservationRegistry` – точка входа: через неё создаются `Observation` и к ней подключаются обработчики.
- `ObservationHandler` – реагирует на события жизненного цикла наблюдения (`onStart`/`onStop`/`onError`/scope). Именно хендлеры превращают наблюдение в конкретные сигналы: один хендлер пишет метрики в `MeterRegistry`, другой строит спаны в трейсинге.

То есть набор подключённых хендлеров определяет, **какие сигналы** рождаются из наблюдения. Дополнительно есть `ObservationPredicate` (решает, будет ли создано рабочее наблюдение или no-op) и `ObservationFilter` (изменяет Context перед `onStop` у обработчиков).

Для тестов есть `TestObservationRegistry`:

```java
TestObservationRegistry registry = TestObservationRegistry.create();
Observation.createNotStarted("order.process", registry)
    .lowCardinalityKeyValue("type", "online")
    .observe(() -> { });
assertThat(registry)
    .hasObservationWithNameEqualTo("order.process")
    .that().hasLowCardinalityKeyValue("type", "online");
```

**Итог:** хендлеры – это «куда уходит наблюдение». Добавив новый `ObservationHandler`, вы получаете новый сигнал (метрику, спан, лог) из той же инструментации, не трогая бизнес-код.

В чистой фикстуре на 1.15.12 обычный `Timer` `order.process` получает одну запись. Во время вызова `LongTaskTimer` `order.process.active` показывает одну активную задачу. После stop он остаётся в реестре и показывает 0 активных задач. Обычный Timer продолжит записывать длительность завершений, если отключить только long-task meter:

```java
registry.observationConfig().observationHandler(new DefaultMeterObservationHandler(
    meterRegistry, DefaultMeterObservationHandler.IgnoredMeters.LONG_TASK_TIMER));
```

Для span необходим tracing handler и его инфраструктура. `TestObservationRegistry` проверяет факт наблюдения и ключи. Проверка экспорта требует настроенного exporter и приёмника. [Micrometer: Observation components](https://docs.micrometer.io/micrometer/reference/1.15/observation/components.html)

## See also

- [Метрики и трейсинг](metrics-tracing-interview.md) – детальные вопросы по `Prometheus`, `Micrometer`, `OpenTelemetry` и distributed tracing
- [Стратегии логирования](logging-strategies-interview.md) – архитектурные решения: sampling, retention, централизованное логирование, стоимость хранения
- [Logging](../logging/logging-interview.md) – инструментальные вопросы: `SLF4J`, `Logback`, `MDC`, `ELK`, structured logging на практике
- [Распределённые системы](../architecture/distributed-systems-interview.md) – контекст, в котором observability особенно критична: CAP, консистентность, failure modes
- [Микросервисы](../architecture/microservices-interview.md) – архитектурные паттерны, где трассировка и correlation ID обязательны
- [Kubernetes](../devops/kubernetes-interview.md) – сбор метрик и логов в кластере: `kube-state-metrics`, Fluentd, Prometheus Operator

- [ELK Stack](elk-stack-interview.md)
- [Jaeger и Zipkin](jaeger-zipkin-interview.md)
- [Стратегии логирования](logging-strategies-interview.md)
- [Loki и Grafana](loki-grafana-interview.md)
- [Метрики и трейсинг](metrics-tracing-interview.md)
- [OpenTelemetry](opentelemetry-interview.md)
