---
title: "Вопросы на собеседовании: OpenTelemetry"
description: "OpenTelemetry: vendor-neutral observability стандарт, traces/metrics/logs, SDKs, Collector, instrumentation (auto/manual), context propagation, sampling, exporters, integration с backends"
tags:
  - interview
  - monitoring
  - opentelemetry-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "OpenTelemetry"
  - "OpenTelemetry interview"
  - "OTel interview"
prerequisites:
  - "[[opentelemetry]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `OpenTelemetry`

OpenTelemetry (OTel) стандартизирует инструментирование, обработку и передачу телеметрии. В примерах ниже используются Java SDK 1.69.0, Java agent 2.34.0 и Collector contrib 0.167.0 там, где важны детали реализации. Спецификация OTel, OTLP и semantic conventions версионируются отдельно.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [OpenTelemetry Documentation](https://opentelemetry.io/docs/)
- [OpenTelemetry Specification](https://opentelemetry.io/docs/specs/otel/)
- [OpenTelemetry Java SDK](https://opentelemetry.io/docs/languages/java/)
- [OpenTelemetry Collector](https://opentelemetry.io/docs/collector/)
- [Semantic Conventions](https://opentelemetry.io/docs/specs/semconv/)
- [Awesome OpenTelemetry](https://github.com/magsther/awesome-opentelemetry)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое OpenTelemetry?](#q1--что-такое-opentelemetry)
- [Q2. (!) Зачем OTel вместо vendor SDK?](#q2--зачем-otel-вместо-vendor-sdk)
- [Q3. (!) Три столпа наблюдаемости: traces, metrics, logs?](#q3--три-столпа-наблюдаемости-traces-metrics-logs)
- [Q4. Откуда взялся OpenTelemetry (OpenTracing + OpenCensus)?](#q4-откуда-взялся-opentelemetry-opentracing--opencensus)

**Архитектура**
- [Q5. (!) Из чего состоит OTel: API, SDK, Collector?](#q5--из-чего-состоит-otel-api-sdk-collector)
- [Q6. (!) OTel Collector — что это и зачем нужен?](#q6--otel-collector--что-это-и-зачем-нужен)
- [Q7. Что такое Receiver, Processor, Exporter в Collector?](#q7-что-такое-receiver-processor-exporter-в-collector)
- [Q8. Чем отличаются Agent и Gateway deployment?](#q8-чем-отличаются-agent-и-gateway-deployment)

**Instrumentation**
- [Q9. (!) Чем отличается auto- от manual instrumentation?](#q9--чем-отличается-auto--от-manual-instrumentation)
- [Q10. (!) Как работает Java auto-instrumentation (javaagent)?](#q10--как-работает-java-auto-instrumentation-javaagent)
- [Q11. Как создать manual span (ручной спан)?](#q11-как-создать-manual-span-ручной-спан)
- [Q12. Чем отличаются span attributes от events?](#q12-чем-отличаются-span-attributes-от-events)

**Tracing**
- [Q13. (!) Что такое trace, span и span context?](#q13--что-такое-trace-span-и-span-context)
- [Q14. (!) Как работает context propagation (W3C Trace Context)?](#q14--как-работает-context-propagation-w3c-trace-context)
- [Q15. Чем отличается head- от tail-sampling?](#q15-чем-отличается-head--от-tail-sampling)

**Metrics**
- [Q16. (!) Какие бывают metric instruments (Counter, Gauge, Histogram)?](#q16--какие-бывают-metric-instruments-counter-gauge-histogram)
- [Q17. Что такое aggregation и чем push отличается от pull?](#q17-что-такое-aggregation-и-чем-push-отличается-от-pull)
- [Q18. Что такое exemplars и как они связывают метрики с трейсами?](#q18-что-такое-exemplars-и-как-они-связывают-метрики-с-трейсами)

**Logs**
- [Q19. (!) Каков статус OTel Logs?](#q19--каков-статус-otel-logs)
- [Q20. Как коррелировать логи с трейсами?](#q20-как-коррелировать-логи-с-трейсами)

**Backends и exporters**
- [Q21. (!) Какие бэкенды поддерживают OTel?](#q21--какие-бэкенды-поддерживают-otel)
- [Q22. Что такое OTLP и как устроен его wire protocol?](#q22-что-такое-otlp-и-как-устроен-его-wire-protocol)
- [Q23. (!) Можно ли сменить бэкенд без изменения кода?](#q23--можно-ли-сменить-бэкенд-без-изменения-кода)

**Best practices**
- [Q24. (!) Что такое semantic conventions?](#q24--что-такое-semantic-conventions)
- [Q25. Что такое resource attributes?](#q25-что-такое-resource-attributes)
- [Q26. Что включать в traces, чтобы избежать шума?](#q26-что-включать-в-traces-чтобы-избежать-шума)

**Production**
- [Q27. (!) Какие частые проблемы OTel в production?](#q27--какие-частые-проблемы-otel-в-production)
- [Q28. Как оптимизировать стоимость OTel?](#q28-как-оптимизировать-стоимость-otel)

## Q1. (!) Что такое OpenTelemetry?

```text
В Java-сервисе уже собраны spans, метрики и записи логов.
Команда меняет систему наблюдаемости. Ей нужны общий формат передачи,
отдельная настройка экспорта и возможность выбирать хранилище и UI.
```

OpenTelemetry (OTel) даёт единые модели телеметрии, API и SDK инструментирования, OTLP для передачи и Collector для промежуточной обработки. Инструментирование определяет, какие операции и величины измерять. Настройка SDK или Collector определяет, куда отправлять данные.

Jaeger, Tempo, Loki и другие системы могут хранить и показывать данные. Сам OpenTelemetry не предоставляет универсального хранилища, языка запросов или UI. Состав поддерживаемых сигналов и требуемый способ приёма проверяют у конкретного бэкенда. Тема охватывает traces, metrics и logs. Зрелость profiles оценивается отдельно. [Описание OpenTelemetry](https://opentelemetry.io/docs/what-is-opentelemetry/), [OTLP](https://opentelemetry.io/docs/specs/otlp/).

## Q2. (!) Зачем OTel вместо vendor SDK?

```text
Микросервисы на Java и Go уже инструментированы через OpenTelemetry.
Они отправляют OTLP в собственный Collector. Оба выбранных бэкенда
принимают нужные сигналы. Алерты и дашборды написаны для старого бэкенда.
Что из этой схемы можно перенести без правки приложений?
```

Общие модели сигналов и API с привычными идиомами каждого языка отделяют инструментирование от экспорта. При стабильной точке входа Collector можно переключить или добавить exporter, оставив код и конфигурацию приложений прежними. Параллельная отправка позволяет сравнить представление данных на двух сторонах.

Это уменьшает зависимость от конкретного SDK поставщика. Язык запросов, дашборды, алерты, схемы аутентификации, обработка атрибутов и правила приёма остаются частью миграции. Фирменные возможности SDK могут потребовать отдельных изменений. Если новый приёмник требует поле, которое приложение и Collector не формируют, смена exporter сама его не создаст. См. [роль Collector](https://opentelemetry.io/docs/collector/) и Q23.

## Q3. (!) Три столпа наблюдаемости: traces, metrics, logs?

```text
За 5 минут доля ответов 5xx выросла с 0,1% до 3%.
У запроса с ошибкой один из пяти участков занял 900 мс.
Сервис записал сообщение «истёк таймаут ожидания соединения».
Какой сигнал отвечает на каждый из трёх диагностических вопросов?
```

- **Metrics** показывают, как изменился агрегат по множеству запросов: доля ошибок, RPS, распределение задержек. Это удобный вход в диагностику и основа для алерта.
- **Traces** показывают путь отдельной операции и длительность её участков. В примере можно найти сервис и спан с задержкой 900 мс.
- **Logs** дают дискретные записи с временем, уровнем, телом и контекстом. Здесь запись уточняет, чего ждал сервис.

Сигналы дополняют друг друга, а идентификаторы и exemplars помогают между ними переходить. Наличие лога или медленного спана само по себе ещё не доказывает первопричину. Зрелость реализации зависит от языка и компонента (Q19). [Сигналы OpenTelemetry](https://opentelemetry.io/docs/concepts/signals/).

## Q4. Откуда взялся OpenTelemetry (OpenTracing + OpenCensus)?

```text
В архиве проекта есть две инициативы: переносимый API распределённой
трассировки и библиотека с реализациями трассировки и сбора метрик.
В 2019 году возникла общая инициатива. Объясните связь трёх проектов.
```

**OpenTracing** определял переносимый API трассировки с отдельными реализациями. **OpenCensus**, начатый в Google, предоставлял библиотеки инструментирования трассировки и метрик. В 2019 году сообщества объединили работу в **OpenTelemetry**, проект CNCF.

Общий проект развил собственные API, SDK, модели сигналов и протокол. OpenTracing и OpenCensus архивированы. Миграция со старых API может потребовать адаптера или переноса инструментирования. Старый API и новый SDK нельзя считать взаимозаменяемыми только из-за общего происхождения. [История объединения в CNCF](https://www.cncf.io/blog/2019/05/21/a-brief-history-of-opentelemetry-so-far/), [совместимость с OpenTracing](https://opentelemetry.io/docs/specs/otel/compatibility/opentracing/).

## Q5. (!) Из чего состоит OTel: API, SDK, Collector?

```text
Библиотека checkout вызывает tracer.spanBuilder("checkout").startSpan().
В одном приложении подключена настроенная реализация API, в другом
есть только API. Первое приложение отправляет данные через отдельный
процесс, который принимает OTLP и перенаправляет его в бэкенд.
Где выполняются инструментирование, отбор спанов и пересылка?
```

**API** даёт типы и методы для инструментирования. Библиотека может зависеть от API и использовать переданный Tracer без зависимости от конкретного SDK. При no-op реализации запись не попадёт в exporter, хотя API остаётся доступным.

**SDK** реализует API и настраивается приложением или агентом. Трассировочный SDK решает, записывать ли спан, и передаёт завершённые спаны через processor к exporter. У метрик и логов собственные компоненты SDK. **Collector** работает отдельным процессом, принимает данные, обрабатывает и отправляет дальше. Он опционален: SDK может отправлять прямо в совместимый приёмник. [OpenTelemetry Java](https://opentelemetry.io/docs/languages/java/intro/).

## Q6. (!) OTel Collector — что это и зачем нужен?

```text
Три приложения поставляют traces по OTLP/gRPC. Команда хочет оставить
один адрес назначения в приложениях, настроить очередь и фильтрацию
в общей точке и на время миграции отправлять результат в два бэкенда.
Оба бэкенда принимают OTLP/gRPC traces.
```

Collector служит посредником между источниками и бэкендами. Конфигурация связывает приём, обработку и экспорт. В трассировочном pipeline можно указать два exporter, чтобы направлять обработанные спаны в оба места. Для метрик и логов используют отдельные pipelines со входами и выходами, которые поддерживают эти сигналы.

~~~mermaid
graph LR
    A[App 1] --> C[OTel Collector]
    B[App 2] --> C
    D[App 3] --> C
    C --> J[Jaeger]
    C --> T[Tempo]
~~~

SDK по-прежнему тратит ресурсы на инструментирование и передачу данных до Collector. Батчи сокращают число отправок, а настроенные очереди и повторы помогают пережить временный сбой. Для сохранения очереди после перезапуска нужна поддерживаемая постоянная очередь, например с расширением file_storage. Лимиты очереди, повторы и потеря диска ограничивают эту гарантию. [Конфигурация Collector](https://opentelemetry.io/docs/collector/configuration/), [доставка и отказы](https://opentelemetry.io/docs/collector/resiliency/).

## Q7. Что такое Receiver, Processor, Exporter в Collector?

```yaml
# Collector contrib 0.167.0, локальная фикстура. Клиент шлёт traces по gRPC.
# На входе у спанов нет lab.env. Какой маршрут включён и добавит ли pipeline этот атрибут?
receivers:
  otlp:
    protocols:
      grpc:
        endpoint: 127.0.0.1:4317

processors:
  memory_limiter:
    check_interval: 1s
    limit_mib: 512
  attributes/lab:
    actions:
      - key: lab.env
        value: fixture
        action: insert
  batch:
    timeout: 1s

exporters:
  debug:
    verbosity: detailed

service:
  pipelines:
    traces:
      receivers: [otlp]
      processors: [memory_limiter, batch]
      exporters: [debug]
```

**Receiver** otlp принимает спаны. **Processors** выполняются в порядке pipeline: сначала memory_limiter, затем batch. **Exporter** debug пишет детали в вывод Collector. Pipeline не включает attributes/lab и не добавляет lab.env. Если клиент уже прислал этот атрибут, в показанной конфигурации он сохранится у спана, дошедшего до debug. Если добавить attributes/lab между memory_limiter и batch, он добавит lab.env там, где атрибут ещё отсутствует. Для примера нужен contrib или собственный дистрибутив с этим процессором. В Core 0.167.0 attributes отсутствует.

Receiver может принимать OTLP или сам опрашивать источники, как Prometheus receiver. Exporter может отправлять данные по сети, публиковать endpoint для scrape или писать диагностический вывод. Компонент можно указывать в нескольких pipelines, если он поддерживает каждый соответствующий сигнал. Для сетевого экспорта подставляют совместимые назначения, например OTLP traces в Jaeger. [Конфигурация](https://opentelemetry.io/docs/collector/configuration/), [манифест contrib 0.167.0](https://github.com/open-telemetry/opentelemetry-collector-releases/blob/v0.167.0/distributions/otelcol-contrib/manifest.yaml), [релиз 0.167.0](https://github.com/open-telemetry/opentelemetry-collector-releases/releases/tag/v0.167.0).

## Q8. Чем отличаются Agent и Gateway deployment?

```text
На каждом узле Kubernetes работает локальный Collector. Есть две
центральные реплики contrib 0.167.0, каждая со своим tail_sampling.
Один запрос прошёл через два узла. Его root и ERROR-span пришли к разным
локальным Collector с одним trace ID. Центральные реплики могут меняться
при масштабировании. Что требуется от маршрута перед tail_sampling?
```

**Agent** Collector работает рядом с источником, например как DaemonSet на каждом узле или sidecar. Sidecar и приложение в одном Pod могут использовать localhost. Приложение в отдельном Pod подключается к DaemonSet по настроенному адресу узла или сервиса, с соответствующей сетью и доступом. Agent может собирать локальные файлы и метрики хоста, сглаживать всплески очередью и передавать пакеты дальше.

**Gateway** Collector принимает данные от многих источников и централизует обработку и отправку. Один экземпляр может собрать все поступившие спаны сам. С несколькими репликами tail_sampling каждого экземпляра видит только собственный вход. Обычная балансировка по соединению не обеспечивает сбор спанов одного трейса в одном месте.

Для traces перед tail_sampling нужен маршрут по trace ID, например load_balancing exporter (routing_key: traceID) в contrib 0.167.0. Отправители должны согласованно видеть один набор downstream-реплик. Изменение набора, перезапуск, неодинаковое состояние resolver и поздние спаны могут нарушить полноту даже при таком маршруте. Agent + Gateway оправдан, если нужен локальный приём и центральная обработка. При простой топологии может хватить одного слоя. [Топология Agent → Gateway](https://opentelemetry.io/docs/collector/deploy/other/agent-to-gateway/), [load_balancing 0.167.0](https://github.com/open-telemetry/opentelemetry-collector-contrib/blob/v0.167.0/exporter/loadbalancingexporter/README.md).

## Q9. (!) Чем отличается auto- от manual instrumentation?

```text
Java 21, OTel Java agent 2.34.0. На тестовом запросе уже видны
входящий HTTP-спан и JDBC-спан. Между ними вызывается собственный
calculateDiscount(), который попадает в профиль задержки.
Нужен отдельный спан для расчёта внутри того же запроса.
```

**Auto-instrumentation** покрывает поддерживаемые точки: HTTP, JDBC, gRPC, очереди и другие интеграции. Java agent, Python opentelemetry-instrument и Node.js auto-instrumentation подключаются по-разному. Для каждого варианта нужны установленные пакеты и совместимые версии библиотек.

```bash
# Альтернативы для уже подготовленных приложений. Настройка экспорта отдельная.
java -javaagent:opentelemetry-javaagent-2.34.0.jar -jar app.jar
opentelemetry-instrument python app.py
node --require @opentelemetry/auto-instrumentations-node app.js
```

**Manual instrumentation** добавляет доменный спан calculate_discount через API. Запуск под текущим HTTP-контекстом даёт дочерний спан, если задача исполняется синхронно или контекст перенесён на worker. Существующие HTTP и JDBC спаны сохраняются. При переходе на ручное инструментирование той же системной границы проверяют, не появилось ли дублирование. Пример жизненного цикла в Q11. [Zero-code instrumentation](https://opentelemetry.io/docs/zero-code/), [поддерживаемые Java-библиотеки](https://opentelemetry.io/docs/zero-code/java/agent/supported-libraries/).

## Q10. (!) Как работает Java auto-instrumentation (javaagent)?

```bash
# Java 21 и Java agent 2.34.0. HTTP-клиент приложения поддерживается агентом.
# Локальный Collector слушает только OTLP/gRPC на 127.0.0.1:4317.
# Других настроек протокола, конечного адреса или SDK нет.
OTEL_SERVICE_NAME=checkout \
OTEL_TRACES_EXPORTER=otlp \
OTEL_METRICS_EXPORTER=none \
OTEL_LOGS_EXPORTER=none \
OTEL_EXPORTER_OTLP_ENDPOINT=http://127.0.0.1:4317 \
java -javaagent:opentelemetry-javaagent-2.34.0.jar -jar app.jar
```

JVM загружает агент через -javaagent до старта приложения. Агент регистрирует инструментацию Java и трансформирует байткод в поддерживаемых точках библиотек, например HTTP-клиента и JDBC. Его SDK обрабатывает и отправляет полученные спаны. Бизнес-операции вне известных точек расширяют вручную или явно настраивают инструментирование.

У Java agent 2.x и OTel Spring Boot starter 2.x протокол по умолчанию http/protobuf. Самостоятельная Java SDK autoconfiguration по умолчанию выбирает grpc. Поэтому в данном запуске спаны могут создаваться, но экспорт на gRPC-only порт не пройдёт: порт сам по себе не переключает протокол. Здесь нужно добавить OTEL_EXPORTER_OTLP_PROTOCOL=grpc. Для выбранного транспорта оба конца должны совпадать. Адрес с http используется для локального незашифрованного стенда. [Java agent configuration](https://opentelemetry.io/docs/zero-code/java/agent/configuration/), [Java SDK configuration](https://opentelemetry.io/docs/languages/java/configuration/).

## Q11. Как создать manual span (ручной спан)?

```java
// Java SDK 1.69.0. Перед входом в метод текущий спан называется outer.
// Tracer настроен для записи, операция синхронная, два запуска throwError=false/true.
// Что будет текущим у каждого println и когда завершится спан order?
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Scope;

final class OrderTracing {
    static void run(Tracer tracer, boolean throwError) {
        Span order = tracer.spanBuilder("process_order").startSpan();
        try (Scope scope = order.makeCurrent()) {
            System.out.println(Span.current().getSpanContext().getSpanId());
            if (throwError) {
                throw new IllegalStateException("fixture failure");
            }
        } catch (IllegalStateException error) {
            order.setStatus(StatusCode.ERROR);
            order.recordException(error);
            throw error;
        } finally {
            order.end();
            System.out.println(Span.current().getSpanContext().getSpanId());
        }
    }
}
```

startSpan берёт текущий Context как родительский по умолчанию и создаёт спан. makeCurrent делает его текущим в scope. Первый println выдаёт ID process_order. При выходе из try Scope.close восстанавливает outer. Спан process_order в обоих запусках завершается отдельным вызовом end() в finally, где второй println показывает ID outer.

В штатном запуске статус остаётся UNSET, этого достаточно для обычного успеха, если соглашения инструментации не требуют иного. Во втором запуске фиксируются статус ERROR и событие об исключении, которое дальше получает вызывающий код. Для реальных исключений проверь, что сообщение и stack trace допустимо отправлять в телеметрию. Для работы в другом потоке захвати и перенеси Context; один вызов makeCurrent в исходном потоке не делает его текущим на всех worker. [Tracing API](https://opentelemetry.io/docs/specs/otel/trace/api/), [Java API](https://opentelemetry.io/docs/languages/java/api/).

## Q12. Чем отличаются span attributes от events?

```text
HTTP SERVER-спан «GET /orders/{id}» выполнялся 100 мс. В начале известен
метод GET, на 20-й и 65-й миллисекундах сработал один и тот же cache miss.
В расследовании нужны метод всего запроса и обе отметки на шкале времени.
```

**Span attributes** описывают операцию целиком. У отдельной пары «ключ → значение» нет временной отметки. Для HTTP-метода здесь подходит http.request.method. Повторное присваивание одному ключу не превращает его в список событий.

**Span events** представляют отдельные моменты. У каждого есть имя, timestamp и при необходимости собственные атрибуты. Два вызова addEvent("cache.miss") дадут две отметки, если позволяет лимит событий и спан записывается. Если нужно измерить начало и конец отдельной работы, со своим контекстом и дочерними операциями, стоит рассмотреть дочерний спан. [Спецификация Span](https://opentelemetry.io/docs/specs/otel/trace/api/#span), [HTTP conventions](https://opentelemetry.io/docs/specs/semconv/http/http-spans/).

## Q13. (!) Что такое trace, span и span context?

```text
Наблюдения из сохранённых spans:
checkout: trace=T1, span=A, parent отсутствует
POST payments: trace=T1, span=B, parent=A
SQL: trace=T1, span=C, parent=B
ночная сверка: trace=T2, span=D, link → (T1,B), parent отсутствует
T1/T2 и A/B/C/D обозначают разные валидные ID. Какие операции в одном трейсе?
```

Trace объединяет спаны по TraceId. Спан имеет начало, конец, имя, контекст, атрибуты, события и, если есть, родителя. A, B и C составляют иерархию родительства, а D относится к T2. Ссылка D на B выражает зависимость без смены TraceId. Trace может отображаться частично, если спаны не пришли или были отброшены.

**SpanContext** содержит неизменяемые TraceId (16 байт), SpanId (8 байт), TraceFlags и TraceState. В API есть признак удалённого контекста после извлечения из carrier. Родительский ID, время выполнения и список событий относятся к самому спану. По сети распространяют переносимую информацию контекста. [Tracing API](https://opentelemetry.io/docs/specs/otel/trace/api/#spancontext), [W3C Trace Context](https://www.w3.org/TR/trace-context/).

## Q14. (!) Как работает context propagation (W3C Trace Context)?

```http
# Заголовки входящего HTTP-запроса в payments. Перед extract контекст пуст.
# Инструментация извлекает tracecontext,baggage и создаёт SERVER-спан
# с извлечённым контекстом как родительским, затем делает его текущим.
traceparent: 00-0123456789abcdef0123456789abcdef-0123456789abcdef-01
tracestate: vendor1=value1,vendor2=value2
baggage: test.region=eu
# Как связаны ID нового спана, исходный родитель и test.region?
```

W3C Trace Context передаёт traceparent с версией, TraceId, ParentId и флагами. В этом примере новый спан сохраняет полученный TraceId, использует входной ParentId как идентификатор родителя и получает собственный SpanId. При следующем inject поле parent-id в исходящем traceparent содержит SpanId из переданного в inject контекста. Если это контекст SERVER-спана, передаётся его SpanId. Если инструментирование успело создать и активировать исходящий CLIENT-спан и передаёт его контекст, в заголовке будет SpanId этого CLIENT-спана. tracestate опционален и несёт записи участников о состоянии трассировки. Флаг sampled сообщает о решении записи для данного контекста и не подтверждает наличие трейса в хранилище.

baggage отдельным propagator переносит test.region как прикладную пару. Она не превращается автоматически в span attribute, label метрики или полномочие. Через границы доверия ограничивают распространение baggage, исключают секреты и персональные данные. Поддерживаемая автоинструментация делает inject/extract на своих границах. В Kafka или RabbitMQ carrier обычно заголовки сообщения. Родительство или links у consumer выбираются по модели операции и conventions, например для одного сообщения или пакета. [Trace Context](https://www.w3.org/TR/trace-context/), [W3C Baggage](https://www.w3.org/TR/baggage/), [OTel propagators](https://opentelemetry.io/docs/specs/otel/context/api-propagators/).

## Q15. Чем отличается head- от tail-sampling?

```text
Два прогона одного синтетического запроса. Требуется сохранять трейсы
с ERROR, если спан с этим статусом доступен в момент решения.

1. Java SDK 1.69.0 использует ParentBased с выборкой 10% корневых спанов
   и стандартными делегатами для всех локальных и удалённых родителей.
   Корень этого запроса в выборку не попал. Во всех сервисах передаётся
   родительский контекст, новые корневые спаны не создаются.
2. Все SDK экспортируют все спаны одного TraceId. Collector contrib 0.167.0
   получает первый спан в t=0, спан со статусом ERROR в t=4 с, последний
   спан со статусом UNSET в t=18 с. Настройки tail_sampling:
   sampling_strategy: trace-complete
   decision_wait: 10s
   decision_wait_after_root_received: 0s
   Единственная политика: status_code со status_codes: [ERROR].
   Буфера хватает. Обработка таймера окна может задержаться менее чем
   на 2 с. До t=18 экземпляр не перезапускается, запись о решении по этому
   TraceId, если оно принято, остаётся доступной.

Какие спаны покинут SDK в первом прогоне? Когда tail_sampling передаст
спаны следующему компоненту pipeline во втором прогоне?
```

При **head sampling** SDK решает, записывать ли спан, при его создании. Стандартные делегаты ParentBased используют AlwaysOff для локального или удалённого родителя без флага sampled. Корень и его потомки в первом прогоне не экспортируются. Поздняя ошибка не меняет решения SDK. Такой отбор уменьшает объём передачи и часть работы приложения.

При **tail sampling** Collector оценивает полученные спаны одного TraceId. В режиме `trace-complete` он проверяет накопленные данные при обработке таймера. В этом прогоне таймер обрабатывается примерно в t=10 с, с учётом шага таймера и задержки обработки. К этому моменту есть ERROR, поэтому процессор передаёт накопленные спаны следующему компоненту. Тот же экземпляр в t=18 с применяет доступное решение к позднему спану и передаёт его отдельно. Батчинг, очередь, экспорт и приём бэкендом определяют фактическую доставку.

Если решение к t=18 с уже вытеснено, процессор рассматривает поздний спан как новый вход для этого TraceId. Один спан со статусом UNSET не удовлетворяет этой политике. При замене только `sampling_strategy` на `span-ingest` политика проверяет каждый входной батч. Первый спан остаётся в буфере, а батч с ERROR в t=4 с даёт окончательное решение и выпускает оба накопленных спана при обработке входа.

```yaml
# Фрагмент для contrib 0.167.0. Включается в service.pipelines.traces.processors.
# Опциональный кэш сохраняет решения для поздних спанов до вытеснения.
# Ниже включена только политика ERROR из условия.
processors:
  tail_sampling:
    sampling_strategy: trace-complete
    decision_wait: 10s
    decision_wait_after_root_received: 0s
    num_traces: 50000
    decision_cache:
      sampled_cache_size: 100000
    policies:
      - name: errors
        type: status_code
        status_code: {status_codes: [ERROR]}
```

Для другой задачи можно добавить политики `latency` с порогом 1000 мс и `probabilistic` с долей 10% трейсов. Три обычные политики сработают по OR: достаточно ERROR, длительности выше порога или попадания в вероятностную выборку. Ограничения включают память, число отслеживаемых трейсов, задержку передачи, перезапуск и распределение спанов по репликам. Для нескольких экземпляров важен маршрут из Q8. Head sampling перед Collector уменьшает объём на входе, но лишает tail sampler всей уже отброшенной части. [Trace SDK sampler](https://opentelemetry.io/docs/specs/otel/trace/sdk/#sampling), [tail_sampling 0.167.0](https://github.com/open-telemetry/opentelemetry-collector-contrib/blob/v0.167.0/processor/tailsamplingprocessor/README.md).

## Q16. (!) Какие бывают metric instruments (Counter, Gauge, Histogram)?

```text
Java SDK 1.69.0. Приложение получает четыре разных наблюдения:
1) +1 на каждый обработанный запрос;
2) +1 при открытии и -1 при закрытии соединения, доступны именно дельты;
3) текущее значение queue.size() при каждом сборе, дельт и суммы по инстансам нет;
4) задержки запросов 12, 24 и 700 мс, нужны бакеты распределения.
Какой инструмент подходит для каждого входа?
```

**Counter** принимает неотрицательные приращения, например requests.add(1). SDK суммирует их. Бэкенд может рассчитать скорость по cumulative данным с учётом сбросов. **UpDownCounter** принимает положительные и отрицательные приращения. Он подходит для активных соединений, если известны события открытия и закрытия.

**Gauge** записывает текущее измеренное значение. В примере уместен observable gauge: он считывает размер очереди в callback при сборе. Для аддитивного абсолютного наблюдения, которое нужно суммировать по источникам, также существует ObservableUpDownCounter. Если сценарий требует показать текущее значение одной очереди как снимок, gauge с Last Value естественно выражает этот смысл.

**Histogram** записывает значения отдельных наблюдений. SDK агрегирует их, например в explicit buckets с count и sum. По распределению бэкенд оценивает перцентили. Из бакетов без исходных наблюдений точный p99 обычно не восстановить.

```java
// meter: io.opentelemetry.api.metrics.Meter настроенного SDK.
// queue: потокобезопасная очередь. Callback следует зарегистрировать один раз.
var requests = meter.counterBuilder("checkout.requests").setUnit("{request}").build();
var connections = meter.upDownCounterBuilder("checkout.connections").build();
var queueSize = meter.gaugeBuilder("checkout.queue.size").ofLongs()
    .buildWithCallback(measurement -> measurement.record(queue.size()));
var duration = meter.histogramBuilder("checkout.duration").setUnit("ms").build();

requests.add(1);
connections.add(1);
connections.add(-1);
duration.record(12);
duration.record(24);
duration.record(700);
// При штатном снятии регистрации callback: queueSize.close().
```

При сборах SDK применит настроенные aggregation и temporality (Q17). Выбор инструмента определяется входными наблюдениями и правилами агрегации, а интервал передачи задаёт reader. [Metrics API](https://opentelemetry.io/docs/specs/otel/metrics/api/), [Metrics SDK](https://opentelemetry.io/docs/specs/otel/metrics/sdk/).

## Q17. Что такое aggregation и чем push отличается от pull?

```text
Два независимых запуска Java SDK 1.69.0. В каждом Histogram получает
12, 24 и 700 мс, одна комбинация атрибутов, первая точка при сборе.
Сохраняются explicit buckets с границами 20 и 100 мс, count и sum.
A: PeriodicMetricReader отправляет OTLP/HTTP каждые 60 с.
B: Java Prometheus exporter отдаёт /metrics на scrape каждые 15 с.
Какие значения содержит точка SDK до преобразования в формат скрейпа?
Кто инициирует передачу в каждом запуске?
```

Aggregation определяет, как отдельные измерения сворачиваются в точки. В обоих прогонах первая точка SDK до преобразования в формат скрейпа содержит count=3, sum=736 мс и по одному измерению в бакетах ≤20, (20, 100] и >100 мс. При преобразовании в классическую гистограмму Prometheus накопительные счётчики бакетов будут 1, 2 и 3 по соответствующим верхним границам. Их числовые подписи зависят от пересчёта единиц при экспорте. Настройки View могут менять набор атрибутов и aggregation. Delta описывает изменения за очередной интервал. Cumulative temporality накапливает данные с начала серии до сброса, в том числе при последующих сборах через Java Prometheus reader 1.69.0. Эта временная шкала независима от накопления счётчиков по верхним границам в одном скрейпе. [Java PrometheusMetricReader 1.69.0](https://github.com/open-telemetry/opentelemetry-java/blob/v1.69.0/exporters/prometheus/src/main/java/io/opentelemetry/exporter/prometheus/PrometheusMetricReader.java).

- **Push:** в A периодический reader инициирует экспорт OTLP. 60 секунд здесь явно заданы и соответствуют умолчанию Java SDK autoconfiguration для periodic reader. Короткоживущий процесс может завершиться раньше и требует корректного flush/shutdown.
- **Pull:** в B Prometheus инициирует HTTP scrape. Интервал задаёт Prometheus. Приложение отвечает на scrape, который запрашивает сбор текущих точек.

Участки могут сочетаться: приложение отправляет OTLP в Collector, а Prometheus скрейпит endpoint Collector. Это разные направления передачи. [Metrics SDK](https://opentelemetry.io/docs/specs/otel/metrics/sdk/), [Java readers и exporters](https://opentelemetry.io/docs/languages/java/configuration/).

## Q18. Что такое exemplars и как они связывают метрики с трейсами?

```text
Java SDK 1.69.0. Histogram checkout.duration записал 1500 мс в контексте
sampled-спана T/S. Фильтр TRACE_BASED, требуемый бакет есть, резервуар
выбрал измерение. Метрики по OTLP дошли до хранилища, которое сохранило
exemplar. Затем traces pipeline Collector отбросил T по tail sampling.
UI задан поиск трейса по trace ID. Что увидит оператор при переходе?
```

Exemplar хранит конкретное измерение, время и, если есть контекст, TraceId и SpanId. В примере оператор увидит образец 1500 мс, но переход не найдёт T, если он больше нигде не сохранён. SDK принимал решение о допустимости образца до решения tail sampler.

TRACE_BASED допускает измерения в контексте sampled-спана. Резервуар выбирает часть допустимых измерений, поэтому sampled-спан не гарантирует exemplar. ALWAYS_ON допускает и измерения без контекста, а ALWAYS_OFF их выключает. Для перехода нужны сохранённые идентификаторы, поддержка протокола и экспортера на всём пути, хранилище метрик с exemplars, доступный трейс в правильном tenant и настроенная связь в UI. Пример в бакете иллюстрирует случай запроса и не равен вычисленному p99. [Metrics SDK Exemplar](https://opentelemetry.io/docs/specs/otel/metrics/sdk/#exemplar), [Java exemplar filter](https://opentelemetry.io/docs/languages/java/configuration/#properties-metrics).

## Q19. (!) Каков статус OTel Logs?

```text
Команда оценивает logs для двух сервисов. Первый использует Java 21,
OTel Java SDK 1.69.0 и Logback. Второй использует JavaScript SDK.
Нужны OTLP Logs и мосты к существующим библиотекам. Достаточно ли
статуса OTLP, чтобы объявить все участки стабильными?
```

В спецификации OTel 1.63.0 Logs Data Model, базовые Logs API и SDK имеют стабильный статус с отдельными пометками для развивающихся элементов. В OTLP 1.12.0 протокол для traces, metrics и logs Stable. Эти статусы описывают разные контракты.

Таблица языковых реализаций отмечает Logs в Java как Stable, а в JavaScript как Development на момент сверки. Конкретный appender, агент, мост, semantic convention и компонент Collector имеют свой жизненный цикл. Статус SDK не наследуется ими автоматически. Для приложений типичная схема сохраняет Logback/Log4j или другую logging-библиотеку и передаёт её LogRecord через bridge. Другой вариант: Collector читает stdout или файлы соответствующим receiver. Возможность корреляции проверяют отдельно (Q20). [Logs Data Model](https://github.com/open-telemetry/opentelemetry-specification/blob/v1.63.0/specification/logs/data-model.md), [Logs API](https://github.com/open-telemetry/opentelemetry-specification/blob/v1.63.0/specification/logs/api.md), [Logs SDK](https://github.com/open-telemetry/opentelemetry-specification/blob/v1.63.0/specification/logs/sdk.md), [OTLP 1.12.0](https://opentelemetry.io/docs/specs/otlp/), [статусы по языкам](https://opentelemetry.io/docs/languages/#status-and-releases).

## Q20. Как коррелировать логи с трейсами?

```text
Локальная Java 21 фикстура: Logback пишет через активный OTel bridge,
который захватывает текущий OTel Context на месте вызова logger.info.
Запись A сделана внутри scope валидного спана.
Запись B сделана после закрытия scope на потоке без другого спана.
Трейс A уже сохранён и доступен UI в том же tenant. Где будет корреляция?
```

У A bridge может перенести идентификаторы текущего спана в поля OTLP LogRecord TraceId и SpanId и записать TraceFlags. У B валидного текущего контекста уже нет. Это допустимо: идентификаторы в Logs Data Model опциональны.

```text
A INFO trace_id=0123456789abcdef0123456789abcdef span_id=0123456789abcdef processing demo order
B INFO finished cleanup
```

Это схематичное представление записей. Если вместо bridge читаются обычные текстовые файлы, trace_id и span_id должны попасть в текст при записи, например через MDC и layout. Затем receiver или backend извлекает эти поля. Таймстамп и соседство строк сами по себе не восстанавливают ID. Переход по TraceId требует сохранённого трейса, прав и настроенного поиска. В async-коде важно переносить контекст на фактическое место записи. [Logs Data Model](https://opentelemetry.io/docs/specs/otel/logs/data-model/#trace-context-fields), [Trace Context в не-OTLP логах](https://opentelemetry.io/docs/specs/otel/compatibility/logging_trace_context/).

## Q21. (!) Какие бэкенды поддерживают OTel?

```text
Collector выводит три сигнала: traces, metrics, logs. Есть Jaeger 2.23
с включённым OTLP traces, Prometheus со включённым OTLP/HTTP receiver
для metrics и Loki с настроенным OTLP/HTTP ingestion для logs.
Назначения и доступы проверены. Как распределить сигналы?
```

В заданном стеке Jaeger принимает traces, Prometheus metrics, Loki logs. Название OTLP само по себе не говорит, какие сигналы разрешены у endpoint. Бэкенды могут использовать OTLP или отдельную интеграцию Collector:

- Traces: Jaeger или Tempo по OTLP при соответствующем приёмнике. Zipkin можно подключить через exporter с протоколом Zipkin.
- Metrics: Prometheus через scrape, OTLP/HTTP при включённом receiver или remote write с доступным приёмником. Mimir также нужно настраивать под выбранный вход.
- Logs: Loki принимает OTLP/HTTP в поддерживаемой конфигурации. Для OpenSearch или Elasticsearch подбирают совместимый способ доставки. Cassandra в роли хранилища одной из конфигураций Jaeger не становится OTLP endpoint для приложений.

У Datadog, New Relic, Honeycomb, Splunk, Dynatrace и облачных платформ проверяют доступный маршрут для каждого сигнала, регион, аутентификацию и ограничения. Например, AWS X-Ray можно подключать через AWS Distro for OpenTelemetry. [Jaeger APIs](https://www.jaegertracing.io/docs/2.23/architecture/apis/), [Prometheus OTLP](https://prometheus.io/docs/guides/opentelemetry/), [Loki OTLP](https://grafana.com/docs/loki/latest/send-data/otel/), [AWS Distro](https://aws-otel.github.io/).

## Q22. Что такое OTLP и как устроен его wire protocol?

```text
OTLP 1.12.0, локальный Collector слушает gRPC на 4317 и HTTP на 4318.
Клиент A отправляет traces через OTLP/gRPC. Клиент B отправляет те же
данные через OTLP/HTTP с бинарным Protobuf. B получает HTTP 200 с
заполненным partial_success и rejected_spans=3. Какие запросы делают
клиенты и должен ли B автоматически повторить этот экспорт?
```

**OTLP** задаёт схему Protocol Buffers и обмен запросами Export и ответами между источником, Collector и приёмником. gRPC использует unary Export RPC соответствующего сигнала, а не клиентский streaming RPC. Обычно это порт 4317. OTLP/HTTP использует POST на /v1/traces, /v1/metrics или /v1/logs, обычно на 4318. Протокол разрешает бинарное Protobuf-представление и JSON-представление Protobuf по HTTP. Поддержку конкретного кодирования проверяют у реализации.

В данном случае B отправляет POST /v1/traces с Content-Type application/x-protobuf. Заполненный partial_success сообщает, что часть спанов отклонена. Запрос целиком повторять нельзя по спецификации. Полный отказ обрабатывается по правилам retryable/non-retryable для соответствующего транспорта. Приём батча одним узлом ничего не гарантирует о его сохранности после всех последующих переходов. [OTLP 1.12.0](https://opentelemetry.io/docs/specs/otlp/).

## Q23. (!) Можно ли сменить бэкенд без изменения кода?

```text
Java-сервисы отправляют traces по OTLP/gRPC на collector.lab:4317.
Адрес, протокол и правила доступа к Collector сохраняются. Старый и
новый trace-бэкенды принимают OTLP/gRPC. Для нового уже подготовлены TLS,
учётные данные и проверка пригодности данных. Нужна параллельная отправка
на время сравнения без изменения приложений. Какую часть схемы обновить?
```

Добавляют новое назначение в traces pipeline Collector, оставляя прежнее на время сравнения. При совместимых контрактах приложения сохраняют текущий endpoint, настройки SDK и код. Конфигурация Collector должна вступить в силу, например после штатного rollout. Это также создаёт дополнительную нагрузку и дублирующее потребление в двух бэкендах.

```yaml
# Фрагмент для contrib 0.167.0; otlp receiver объявлен в конфигурации.
# Адреса фиктивные, оба назначения используют TLS с доверенными сертификатами.
exporters:
  otlp_grpc/old:
    endpoint: old-traces.lab:4317
  otlp_grpc/new:
    endpoint: new-traces.lab:4317
service:
  pipelines:
    traces:
      receivers: [otlp]
      exporters: [otlp_grpc/old, otlp_grpc/new]
```

Поддерживаемые credentials добавляют способом, требуемым конкретным получателем. Если назначение принимает собственный протокол, нужен подходящий exporter или адаптер. При прямом экспорте из приложения смена endpoint может потребовать его перенастройки. Отдельно проверяют алерты, запросы, кардинальность и соответствие меток. [Конфигурация Collector](https://opentelemetry.io/docs/collector/configuration/), [манифест contrib 0.167.0](https://github.com/open-telemetry/opentelemetry-collector-releases/blob/v0.167.0/distributions/otelcol-contrib/manifest.yaml).

## Q24. (!) Что такое semantic conventions?

```text
Два сервиса отправляют HTTP SERVER spans одной и той же операции.
В A метод и код ответа записаны как method и responseCode, в B под
другими кастомными ключами. Команда переходит на стабильные HTTP
conventions 1.45.0. Нужны общие запросы по методу, статусу и шаблону пути.
Какой контракт следует согласовать?
```

Semantic conventions задают имена, типы, смысл и требуемость атрибутов, а также соглашения для имён spans, метрик и других сущностей. Для HTTP SERVER span в выбранных conventions используют, например, http.request.method, http.response.status_code и http.route. http.route содержит малокардинальный шаблон, если фреймворк его знает. Для соответствующих HTTP CLIENT spans используется url.full с правилами редактирования чувствительных частей URL.

```yaml
http.request.method: GET
http.response.status_code: 200
http.route: /orders/{id}
```

Для DB CLIENT spans отдельные соглашения используют db.system.name (например, postgresql), db.operation.name и, при допустимом сборе, db.query.text. Текст запроса обрабатывают по правилам конфиденциальности. Поля service.name и service.version относятся к Resource (Q25).

Старый инструментированный сервис может продолжать выдавать http.method, http.status_code или db.system. Версию conventions и настройки перехода проверяют в конкретной библиотеке/агенте. Например, для миграции старой HTTP-инструментации правила описывают режимы http и http/dup через OTEL_SEMCONV_STABILITY_OPT_IN. Общие ключи дают основу для переносимых запросов, а распознавание отображаемых полей зависит от backend. [HTTP spans 1.45.0](https://github.com/open-telemetry/semantic-conventions/blob/v1.45.0/docs/http/http-spans.md), [Database spans 1.45.0](https://github.com/open-telemetry/semantic-conventions/blob/v1.45.0/docs/db/database-spans.md).

## Q25. Что такое resource attributes?

```text
Java сервис checkout запущен в двух pod. Версия и логическое имя
сервиса общие, идентификаторы экземпляра разные. Для каждого запроса
записывается свой HTTP route и результат. В трассах, метриках и логах
нужен общий фильтр по версии и окружению. Какие данные описывают источник?
```

**Resource** описывает сущность, создавшую данные: сервис, инстанс, процесс, контейнер или host. В SDK нужный Resource связывают с провайдерами сигналов. OTLP группирует данные по ресурсу, поэтому одинаковые поля не требуется дублировать отдельными атрибутами на каждом span. Атрибуты span описывают конкретную операцию.

```yaml
service.name: checkout
service.namespace: storefront
service.version: "1.0.0"
service.instance.id: checkout-fixture-01
deployment.environment.name: production
host.name: worker-fixture-01
k8s.cluster.name: shop-fixture
k8s.pod.name: checkout-fixture-01
```

deployment.environment.name задаёт среду, service.namespace группирует логические сервисы. Вторая реплика должна иметь своё значение service.instance.id. В Java имя можно задать через OTEL_SERVICE_NAME при autoconfiguration. Без явного имени применимое SDK может заполнить unknown_service с суффиксом имени процесса, если он доступен. Явный service.name сохраняет группировку в бэкенде предсказуемой.

Детекторы и k8sattributes processor добавляют только то, что могут определить из окружения, метаданных и настроенных правил ассоциации Pod. Для получения данных Kubernetes API нужны настройка и соответствующие права. Для метрик ресурсные атрибуты становятся labels только согласно отображению в конкретном экспортном пути, с последствиями для кардинальности. [Service resource](https://opentelemetry.io/docs/specs/semconv/resource/service/), [Deployment resource](https://opentelemetry.io/docs/specs/semconv/resource/deployment-environment/), [Kubernetes Attributes Processor](https://opentelemetry.io/docs/platforms/kubernetes/collector/components/#kubernetes-attributes-processor).

## Q26. Что включать в traces, чтобы избежать шума?

```text
В checkout нужны диагностика внешних таймаутов и длительность сверки
заказа. HTTP и JDBC уже порождают спаны. На один запрос есть 500 коротких
локальных операций в цикле, обычный cache miss редко заметен, но иногда
делает внешний запрос. У /readyz отдельные метрики и алерт.
Что оставить в трассах при ограниченном объёме?
```

Отражай границы, которые помогают понять длительность и отказ: входящий HTTP, JDBC, внешний API и ключевой доменный шаг сверки. Для cache miss иногда достаточно события или метрики. Если промах запускает самостоятельный сетевой вызов, полезен спан этого вызова.

Спан на каждую из 500 локальных операций затруднит чтение трейса и увеличит объём. Для поиска горячих функций скорее пригодится профилирование, для количества и распределений метрики, для отметок внутри спана события. Шумные /readyz можно исключить, если их диагностика уже покрыта наблюдением и SLO. Для высокочастотных, но ценных запросов оцени влияние sampling на ошибки и хвосты задержек. [Instrumentation](https://opentelemetry.io/docs/concepts/instrumentation/), [Sampling](https://opentelemetry.io/docs/concepts/sampling/).

## Q27. (!) Какие частые проблемы OTel в production?

```text
Синтетический инцидент, Collector contrib 0.167.0.
До запуска задачи есть валидный текущий спан. Внутри worker текущего
спана нет, дочерние операции видны с новыми TraceId. Экспорт Collector
успешен. Независимо от этого после добавления order.id в labels гистограммы
резко выросло число уникальных наборов labels. Какие два механизма проверить?
```

Проверь передачу Context при планировании и исполнении async-работы. Для Java явно захвати Context и подключи его при выполнении либо используй поддерживаемую инструментацию executors. На сетевой границе проверяй inject/extract и carrier (Q14). Из новых TraceId при успешном экспорте нельзя сделать вывод об очереди Collector.

Проверь кардинальность метрик отдельно. order.id почти уникален для каждого запроса. Удаление этого измерения через View или изменение инструментирования сокращает число рядов. Сами ID по необходимости и при допустимой политике остаются в трассах или логах. Строить trace ID как обычный label для корреляции тоже дорого. Для этого есть exemplars.

Пока лимит кардинальности Java SDK позволяет создавать агрегаты, разные комбинации оставленных атрибутов могут образовывать отдельные ряды. При исчерпании лимита новые комбинации попадают в общий агрегат с `otel.metric.overflow=true`. Проверяй набор атрибутов действующего View и наличие overflow. Одного отсутствия нового ряда недостаточно, чтобы подтвердить удаление `order.id`. [Лимиты кардинальности Metrics SDK](https://opentelemetry.io/docs/specs/otel/metrics/sdk/#cardinality-limits).

Для других симптомов проверяй точки потери: очередь и дропы в SDK, принятые и отказанные данные receiver, память и заполнение очереди Collector, ошибки отправки exporter и приём на бэкенде. При дублировании спанов проверь перекрывающиеся агенты и ручное инструментирование. Overhead измеряй на рабочем профиле нагрузки и закреплённых версиях. Батчинг меняет число запросов и задержку, а смена sampling влияет на состав наблюдений. [Внутренняя телеметрия Collector](https://opentelemetry.io/docs/collector/internal-telemetry/), [Collector resiliency](https://opentelemetry.io/docs/collector/resiliency/), [Metrics SDK View](https://opentelemetry.io/docs/specs/otel/metrics/sdk/#view).

## Q28. Как оптимизировать стоимость OTel?

```text
За сутки на вход Collector поступает 10 млн спанов. 1 млн относится к
трейсам с ERROR, 9 млн к остальным. Для fixture считаем, что сохранены
все ERROR-трейсы и выборка остальных содержит ровно 10% их спанов.
Лимиты буфера и ожидание соблюдены. Бэкенд берёт условные 2 у.е. за
миллион принятых спанов. Передача до Collector и его ресурсы оплачиваются
отдельно. Какая часть затрат и насколько изменится?
```

Бэкенд получит 1 млн спанов из ERROR-трейсов и 0,9 млн из остальных. При заданной линейной цене стоимость приёма упадёт с 20 до 3,8 у.е. в сутки. Это экономия 16,2 у.е. или 81% статьи приёма. Для процента полной экономии нужно поделить суммарную экономию на исходную сумму по всем статьям. Например, при расходах на приём 20 → 3,8, доставку 1 → 1 и Collector 9 → 0,9 общая сумма снизится с 30 до 5,7 у.е., тоже на 81%. В условии заданы числа только для приёма, поэтому общий процент определить нельзя. В реальной системе вероятность отбора трейса не обещает точный процент спанов: размер трейсов неодинаков, возможны окна неполноты и потери.

Мера зависит от места возникновения расходов:

- **CPU и передача до Collector:** убери ненужные точки инструментирования, оцени head sampling и работу приложения под нагрузкой. Отбор у источника уменьшает материал для постановки tail-условий.
- **Приём и хранение в бэкенде:** фильтруй рутинный шум, добавь целевой tail sampling, сократи число тяжёлых атрибутов и срок хранения там, где допустимо. Два назначения считают отдельно.
- **Кардинальность метрик:** оставь нужные измерения, сверяй View, границы бакетов и размер времени хранения. Дополнительное объединение рядов на промежуточном слое требует совместимых типов, temporality и правил слияния.
- **Сетевые расходы:** сжатие уменьшает передаваемые байты ценой CPU, batching уменьшает число запросов ценой ожидания. Оплата может зависеть от числа принятых записей или рядов, а не от сжатого размера.
- **Выбор бэкенда:** сравни цену SaaS с хранением, сетью, дежурствами и резервированием self-hosted. Учебный тариф выше иллюстрирует расчёт, без привязки к вендору.

[OpenTelemetry Sampling](https://opentelemetry.io/docs/concepts/sampling/), [OTLP transport compression](https://opentelemetry.io/docs/specs/otlp/#protocol-details), [Metrics SDK](https://opentelemetry.io/docs/specs/otel/metrics/sdk/).

---

## See also

- [Jaeger / Zipkin](jaeger-zipkin-interview.md). backend-ы для traces
- [ELK Stack](elk-stack-interview.md). backend для logs
- [Loki + Grafana](loki-grafana-interview.md). backend для logs
- [Prometheus + Grafana](prometheus-grafana-interview.md). backend для metrics
- [Observability](observability-interview.md). общая концепция
- [Метрики и трейсинг](metrics-tracing-interview.md). базовые понятия
- [Logging](../logging/logging-interview.md). управление логами
- [Стратегии логирования](logging-strategies-interview.md). лучшие практики
- [Микросервисы](../architecture/microservices-interview.md). где нужен OTel
- [Kubernetes](../devops/kubernetes-interview.md). Collector в K8s
- [Cloud-native Patterns](../cloud/cloud-native-patterns-interview.md). pillar observability
- [Application Profiling](../performance/application-profiling-interview.md). альтернатива для профилирования
- [Spring Boot Actuator](../frameworks/spring/spring-boot-actuator-interview.md). Actuator + OTel

- [Jaeger и Zipkin](jaeger-zipkin-interview.md)
- [Стратегии логирования](logging-strategies-interview.md)
- [Loki и Grafana](loki-grafana-interview.md)
- [Метрики и трейсинг](metrics-tracing-interview.md)
- [Observability](observability-interview.md)
- [Шпаргалка: OpenTelemetry](../../monitoring/tracing/opentelemetry.md). теория
