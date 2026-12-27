---
title: "Вопросы на собеседовании: Resilience4j"
description: "Resilience4j для отказоустойчивости микросервисов: CircuitBreaker, Retry, RateLimiter, Bulkhead, TimeLimiter — состояния, конфигурация, Spring Boot интеграция"
tags:
  - interview
  - spring
  - resilience4j-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Resilience4j"
  - "Resilience4j interview"
  - "Resilience4j собеседование"
prerequisites: []
next: []
updated: "2026-05-14"
---
# Вопросы на собеседовании: `Resilience4j`

`Resilience4j` — библиотека отказоустойчивости для JVM-приложений. Это замена Hystrix (официально deprecated), предоставляющая Circuit Breaker, Retry, Rate Limiter, Bulkhead и Time Limiter через единый API и Spring Boot auto-configuration.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Resilience4j Docs](https://resilience4j.readme.io/docs) — официальная документация
- [Baeldung: Resilience4j](https://www.baeldung.com/resilience4j) — практическое введение
- [Baeldung: Spring Boot + Resilience4j](https://www.baeldung.com/spring-boot-resilience4j) — интеграция со Spring Boot

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. (!) Что такое Resilience4j и чем отличается от Hystrix?](#q1--что-такое-resilience4j-и-чем-отличается-от-hystrix)
- [Q2. Какие модули входят в Resilience4j?](#q2-какие-модули-входят-в-resilience4j)

**Circuit Breaker**
- [Q3. (!) Как работает CircuitBreaker?](#q3--как-работает-circuitbreaker)
- [Q4. (!) Какие состояния у CircuitBreaker?](#q4--какие-состояния-у-circuitbreaker)
- [Q5. Что такое sliding window в CircuitBreaker?](#q5-что-такое-sliding-window-в-circuitbreaker)
- [Q6. Какие ключевые параметры конфигурации CircuitBreaker?](#q6-какие-ключевые-параметры-конфигурации-circuitbreaker)
- [Q7. Как настроить CircuitBreaker в Spring Boot?](#q7-как-настроить-circuitbreaker-в-spring-boot)

**Retry**
- [Q8. Чем Resilience4j Retry отличается от Spring Retry?](#q8-чем-resilience4j-retry-отличается-от-spring-retry)
- [Q9. Как настроить Retry в Spring Boot?](#q9-как-настроить-retry-в-spring-boot)

**Rate Limiter**
- [Q10. (!) Как работает RateLimiter?](#q10--как-работает-ratelimiter)
- [Q11. Как настроить RateLimiter в Spring Boot?](#q11-как-настроить-ratelimiter-в-spring-boot)

**Bulkhead**
- [Q12. (!) Что такое Bulkhead и когда его использовать?](#q12--что-такое-bulkhead-и-когда-его-использовать)
- [Q13. Какие типы Bulkhead поддерживает Resilience4j?](#q13-какие-типы-bulkhead-поддерживает-resilience4j)

**TimeLimiter и комбинирование**
- [Q14. Когда нужен TimeLimiter?](#q14-когда-нужен-timelimiter)
- [Q15. (!) Как комбинировать несколько аннотаций?](#q15--как-комбинировать-несколько-аннотаций)
- [Q16. Как работает fallback в Resilience4j?](#q16-как-работает-fallback-в-resilience4j)

**Мониторинг и Spring Boot**
- [Q17. Как настроить Actuator метрики для Resilience4j?](#q17-как-настроить-actuator-метрики-для-resilience4j)
- [Q18. Как работают события (Events) в Resilience4j?](#q18-как-работают-события-events-в-resilience4j)
- [Q19. Какие зависимости нужны для Spring Boot?](#q19-какие-зависимости-нужны-для-spring-boot)
- [Q20. Каковы ограничения аннотационного подхода?](#q20-каковы-ограничения-аннотационного-подхода)

## Q1. (!) Что такое Resilience4j и чем отличается от Hystrix?

```text
Сравниваются Hystrix 1.5.18 на JVM и модули Resilience4j 2.4.0.
```

`Resilience4j` — легковесная библиотека отказоустойчивости для Java/Kotlin. Она даёт набор готовых паттернов защиты межсервисных вызовов (Circuit Breaker, Retry, Rate Limiter, Bulkhead, Time Limiter) и пришла на смену Netflix Hystrix, который с 2018 года в maintenance-режиме и больше не развивается.

Ключевая идея — каждый паттерн это **декоратор** вокруг вашего вызова: вы оборачиваете обычный метод, а библиотека добавляет вокруг него логику повторов, ограничений и fast-fail. Подключать можно только нужные модули — лишнего в classpath не появится.

**Отличия от Hystrix:**

| Критерий | Hystrix | Resilience4j |
|---|---|---|
| Статус | Deprecated (2018) | Активно поддерживается |
| Зависимости | Много (RxJava, Archaius...) | Ядро 2.4.0 без Vavr, с `slf4j-api` |
| Потоковая модель | `HystrixCommand`: `THREAD`. `HystrixObservableCommand`: семафор | Семафор или выделенный пул задаёт Bulkhead |
| Rate Limiter | Нет | Есть |
| Reactive | Ограниченно | RxJava, Reactor поддержка |
| Spring Boot 3 | Не поддерживается | Полная поддержка |

Начиная с Resilience4j 2.0 нужен Java 17 или новее. В 2.0 из ядра убрали Vavr. В POM ядра 2.4.0 остаётся `slf4j-api`. [POM ядра 2.4.0](https://central.sonatype.com/artifact/io.github.resilience4j/resilience4j-core/2.4.0)

В Hystrix 1.5.18 у `HystrixCommand` по умолчанию стратегия `THREAD`. Команды с одним ключом пула разделяют пул и могут переиспользовать его потоки. `HystrixObservableCommand` по умолчанию использует семафор. В Resilience4j синхронный семафорный Bulkhead ограничивает одновременность в вызывающем потоке, а ThreadPoolBulkhead выделяет свои потоки. CircuitBreaker сам не добавляет Bulkhead и не устанавливает дедлайн вызова. [Стратегии Hystrix](https://github.com/Netflix/Hystrix/wiki/Configuration#executionisolationstrategy)

Spring Cloud Circuit Breaker предоставляет адаптер для Resilience4j.

## Q2. Какие модули входят в Resilience4j?

```text
Resilience4j 2.4.0. Сравниваются обычное JVM-приложение и приложение на Spring Boot 3.5.
```

Библиотека модульная: каждый паттерн — отдельный артефакт, который можно подключить независимо. Ядро (`resilience4j-circuitbreaker` и др.) не зависит от Spring и работает в любом JVM-приложении; Spring-интеграция — отдельный модуль поверх.

| Модуль | Назначение |
|---|---|
| `resilience4j-circuitbreaker` | Circuit Breaker — защита от каскадных сбоев |
| `resilience4j-retry` | Автоматический повтор операций |
| `resilience4j-ratelimiter` | Ограничение частоты вызовов |
| `resilience4j-bulkhead` | Ограничение конкурентных вызовов |
| `resilience4j-timelimiter` | Timeout для асинхронных операций |
| `resilience4j-cache` | Кэширование результатов (JSR-107) |
| `resilience4j-spring-boot3` | Spring Boot auto-configuration |
| `resilience4j-micrometer` | Метрики через Micrometer |

Для Spring Boot 3 зависимость `resilience4j-spring-boot3` приносит через `resilience4j-spring6` модули защиты, а также мост `resilience4j-micrometer`. Для перехвата аннотаций нужен Spring AOP и вызов через прокси. Для HTTP-метрик добавьте Actuator, доступный `MeterRegistry` и настройте доступ к `metrics` (Q17 и Q19). В приложении без Spring можно подключить нужные модули по отдельности. [Подключение к Boot 3](https://resilience4j.readme.io/docs/getting-started-3#setup)

## Q3. (!) Как работает CircuitBreaker?

```mermaid
flowchart TD
    A["Resilience4j 2.4.0. Новый CLOSED, окно COUNT_BASED"]
    B["Размер окна 4, минимум 4 учтённых вызова<br/>Порог ошибок 50% от всех учтённых вызовов окна"]
    C["Вызовы завершаются по очереди<br/>1: успех, 2: учитываемый отказ<br/>3: успех, 4: учитываемый отказ<br/>Игнорируемых и медленных вызовов нет"]
    D["Пауза OPEN: 10 с<br/>Старт вызова 5 через 1 мс после завершения вызова 4"]
    A --> B --> C --> D
```

`CircuitBreaker` защищает систему от каскадных сбоев: когда downstream-сервис нестабилен, он «размыкает цепь» и сразу возвращает ошибку или fallback, не тратя поток на заведомо обречённый вызов и не ожидая таймаута.

Принцип взят из электрики — предохранитель отключает цепь при перегрузке. Логика работает так:

- Брейкер ведёт **статистику последних вызовов** в скользящем окне (sliding window, см. Q5).
- Пока доля отказов ниже порога — он в состоянии `CLOSED` и пропускает всё как есть.
- Как только набрана минимальная выборка и доля отказов достигает порога (`failureRateThreshold`) — переходит в `OPEN` и **мгновенно** отклоняет вызовы с `CallNotPermittedException`, давая упавшему сервису время восстановиться.
- По умолчанию переход в `HALF_OPEN` инициирует первый запрос на допуск после `waitDurationInOpenState`. При `automaticTransitionFromOpenToHalfOpenEnabled=true` переход планируется таймером и возможен без нового запроса. Брейкер допускает ограниченное число тестовых вызовов (`HALF_OPEN`) и по их результату решает, вернуться в `CLOSED` или снова в `OPEN`.

**Зачем это нужно.** Без брейкера каждый вызов к зависшему сервису висит до таймаута, занимая поток. Под нагрузкой потоки кончаются — и падает уже ваш сервис, тянет за собой соседей. Брейкер обрывает эту цепочку: лучше быстро вернуть деградированный ответ, чем медленно умереть всем вместе.

После четвёртого вызова в окне четыре учтённых исхода. Два отказа из четырёх дают ровно 50%. Сравнение с порогом включает равенство. Брейкер открывается, и пятый вызов в пределах периода ожидания получает `CallNotPermittedException`. [CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker)

## Q4. (!) Какие состояния у CircuitBreaker?

Три основных состояния образуют цикл `CLOSED → OPEN → HALF_OPEN → CLOSED`, плюс три специальных состояния. Названия — из аналогии с электрической цепью: `CLOSED` = цепь замкнута, ток (запросы) идёт; `OPEN` = цепь разорвана, запросы не проходят.

| Состояние | Описание | Переход |
|---|---|---|
| `CLOSED` | Нормальная работа, запросы проходят | → OPEN при достижении любого из двух порогов после набора минимальной выборки |
| `OPEN` | Все запросы отклоняются сразу | → HALF_OPEN по запросу после паузы или по таймеру при включённом автоматическом переходе |
| `HALF_OPEN` | Пропускается `permittedCalls` запросов для теста | → CLOSED или OPEN по результату теста |
| `METRICS_ONLY` | Пропускает вызовы и ведёт статистику без автоматического открытия | Явный переход |
| `DISABLED` | CircuitBreaker выключен, всё проходит | Ручной переход |
| `FORCED_OPEN` | Принудительно разомкнут | Ручной переход |

Логика переходов:

- **CLOSED → OPEN** — доля отказов (или медленных вызовов) в окне достигла порога после набора минимальной выборки. Запросы перестают доходить до сервиса.
- После паузы `OPEN → HALF_OPEN` произойдёт при следующем запросе на разрешение. При `automaticTransitionFromOpenToHalfOpenEnabled=true` таймер запускает переход без запроса. Пробные вызовы в обоих режимах приходят от клиентов.
- **HALF_OPEN → CLOSED** — обе доли в тестовой выборке ниже своих порогов, нагрузка возвращается полностью.
- **HALF_OPEN → OPEN** — хотя бы одна доля в тестовой выборке достигла своего порога, начинается новый период ожидания.

**DISABLED и FORCED_OPEN** — это «ручной» режим (maintenance, отладка): автоматические переходы выключены. `DISABLED` пропускает всё мимо логики брейкера, `FORCED_OPEN` всё отклоняет. Статистика вызовов в этих состояниях не записывается. События переходов публикуются. [CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker)

Если разрешены три пробы и одна зависла, двух завершений может не хватить для оценки. При `maxWaitDurationInHalfOpenState=0` отдельного предела пребывания в `HALF_OPEN` нет. В 2.4.0 положительная длительность задаёт таймер перехода, по умолчанию обратно в `OPEN`, если состояние к тому времени сохранилось. В программном API 2.4.0 цель таймера можно изменить на `CLOSED` через `transitionToStateAfterWaitDuration`. Таймер меняет состояние брейкера. Дедлайн зависшей операции задаётся отдельно. [Автомат 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-circuitbreaker/src/main/java/io/github/resilience4j/circuitbreaker/internal/CircuitBreakerStateMachine.java)

## Q5. Что такое sliding window в CircuitBreaker?

`Sliding window` (скользящее окно) — это набор последних вызовов, по которому брейкер считает долю отказов и медленных вызовов. Именно окно определяет, на основе какой выборки принимается решение размыкать цепь. Есть два способа задать «последние»:

| Тип | Описание | Когда использовать |
|---|---|---|
| `COUNT_BASED` | Последние N вызовов | Стабильный трафик |
| `TIME_BASED` | Вызовы за последние N секунд | Переменный трафик |

Разница принципиальна при неравномерной нагрузке. `COUNT_BASED` с окном на 10 вызовов при редком трафике может «помнить» сбои многоминутной давности — решение запаздывает. `TIME_BASED` всегда смотрит на свежий интервал, поэтому лучше реагирует на меняющийся поток запросов.

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentByCount:
        sliding-window-type: COUNT_BASED
        sliding-window-size: 10
        minimum-number-of-calls: 5
      paymentByTime:
        sliding-window-type: TIME_BASED
        sliding-window-size: 10
        minimum-number-of-calls: 5
```

**Важно:** `minimum-number-of-calls` задаёт минимум вызовов в текущем окне, прежде чем доли доступны для проверки порогов. Для каждой доли знаменатель одинаковый: число учтённых завершённых вызовов в окне. При меньшей выборке метрика доли недоступна (`-1` в API 2.4.0). При минимуме в один вызов первый учитываемый сбой может достичь порога.

## Q6. Какие ключевые параметры конфигурации CircuitBreaker?

Параметры делятся на три группы: **пороги** срабатывания (`failure-rate-threshold`, `slow-call-*`), **тайминги** окна и восстановления (`wait-duration-*`, `sliding-window-*`, `minimum-number-of-calls`) и **классификация исключений** (`record-exceptions` / `ignore-exceptions`).

Запомнить нужно эти:

- `failure-rate-threshold` — при какой доле отказов (%) цепь размыкается.
- `slow-call-rate-threshold` + `slow-call-duration-threshold` — порог длительности и доли медленных вызовов. Успешный вызов может одновременно учитываться как медленный. Доли отказов и медленных вызовов сравниваются со своими порогами отдельно.
- `minimum-number-of-calls` — минимум вызовов в окне, прежде чем брейкер вообще начнёт считать долю отказов. При значении 1 пороги можно проверить уже после первого учитываемого вызова.
- `wait-duration-in-open-state` — сколько держать `OPEN`, прежде чем пробовать `HALF_OPEN`.
- `record-exceptions` задаёт классы, которые считаются сбоями. При явно заданном списке исключение вне списка учитывается как успех, если его не игнорируют. `ignore-exceptions` исключает исход из обеих долей и имеет приоритет в показанной конфигурации. Классификация для статистики сама по себе не меняет исключение, которое получит вызывающий код.

```yaml
resilience4j:
  circuitbreaker:
    instances:
      myService:
        failure-rate-threshold: 50
        slow-call-rate-threshold: 100
        slow-call-duration-threshold: 2s
        wait-duration-in-open-state: 10s
        permitted-number-of-calls-in-half-open-state: 3
        minimum-number-of-calls: 5
        sliding-window-size: 10
        sliding-window-type: COUNT_BASED
        automatic-transition-from-open-to-half-open-enabled: true
        record-exceptions:
          - java.io.IOException
          - java.util.concurrent.TimeoutException
        ignore-exceptions:
          - com.example.BusinessException
```

Пример для этого YAML. После четырёх быстрых успехов `BusinessException` оставит четыре учтённых вызова, поэтому пороги ещё не проверяются. Если убрать `BusinessException` из `ignore-exceptions`, она по-прежнему вне `record-exceptions` и даст пятый учтённый вызов как успех. В обоих запусках без fallback исключение дойдёт до вызывающего. [Классификация CircuitBreaker 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-circuitbreaker/src/main/java/io/github/resilience4j/circuitbreaker/internal/CircuitBreakerStateMachine.java#L202)

## Q7. Как настроить CircuitBreaker в Spring Boot?

```java
// Spring Boot 3.5, Resilience4j 2.4.0, Spring AOP включён.
// Используются прокси классов CGLIB.
// Сравниваются вызовы из другого бина на внедрённом PaymentService
// и на экземпляре того же класса, созданном вручную вне Spring.
@Service
public class PaymentService {
    // Имя инстанса в application.yml: paymentService
    public PaymentResult processPayment(Payment payment) {
        return externalPaymentApi.process(payment);
    }
}
```

Два шага: объявить инстанс в `application.yml` (параметры из Q6) и повесить аннотацию `@CircuitBreaker` на метод, указав то же имя инстанса. Spring AOP перехватывает внешний вызов `service.processPayment(payment)`, если `service` получен из контейнера как CGLIB-прокси. У экземпляра `new PaymentService(...)`, созданного вручную вне контейнера, такого прокси нет. В обоих случаях синтаксис вызова одинаковый. [Spring AOP и прокси](https://docs.spring.io/spring-framework/reference/core/aop/proxying.html)

В аннотации при необходимости задают `fallbackMethod` — метод того же класса, который вернёт деградированный ответ, когда вызов не прошёл или цепь разомкнута:

```java
@Service
public class PaymentService {

    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public PaymentResult processPayment(Payment payment) {
        return externalPaymentApi.process(payment);
    }

    // Fallback — принимает тот же набор аргументов + Exception
    public PaymentResult paymentFallback(Payment payment, Exception ex) {
        log.warn("Payment service down, using fallback: {}", ex.getMessage());
        return PaymentResult.pending(payment.getId());
    }
}
```

Если fallback не задан, при разомкнутой цепи наружу полетит `CallNotPermittedException`. На уровне REST-контроллера его удобно отдавать как HTTP 503 (Service Unavailable):

```java
@ExceptionHandler(CallNotPermittedException.class)
@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public ErrorResponse handleCircuitOpen(CallNotPermittedException ex) {
    return new ErrorResponse("Service temporarily unavailable");
}
```

## Q8. Чем Resilience4j Retry отличается от Spring Retry?

```text
Spring Retry 2.0.8 и Resilience4j 2.4.0. В приложении есть Micrometer MeterRegistry.
```

Оба делают одно и то же — повторяют упавший вызов с настраиваемым backoff. Функционально они близки, и для простого ретрая разница невелика. Выбор обычно диктует остальной стек: если в проекте уже стоит Resilience4j ради Circuit Breaker, логично взять и его Retry — тогда оба паттерна комбинируются одной цепочкой и метрики единообразны.

| Критерий | Spring Retry | Resilience4j Retry |
|---|---|---|
| Подключение | `@EnableRetry` + AOP | `resilience4j-spring-boot3` |
| Аннотация | `@Retryable` | `@Retry` |
| Backoff | `@Backoff(multiplier=2)` | `wait-duration` + `exponential-backoff-multiplier` |
| Интеграция с CB | Нет | `@CircuitBreaker(name)` + `@Retry(name)` |
| Метрики | `MetricsRetryListener` с 2.0.8, нужна регистрация | Micrometer при подключённой интеграции |
| Реактивный стек | Нет | RxJava / Reactor |

Главные плюсы Resilience4j Retry на собеседовании: **из коробки комбинируется с CircuitBreaker** (по умолчанию `Retry` - внешний аспект, поэтому каждая retry-попытка проходит через брейкер и учитывается им как отдельный вызов; агрессивные ретраи могут сами разомкнуть цепь - см. Q15), **публикует свои Micrometer-метрики через подключённую интеграцию** и **работает с реактивным стеком** (Reactor/RxJava). Spring Retry проще, если в проекте больше ничего из Resilience4j нет.

В Spring Retry 2.0.8+ для программного `RetryTemplate template` с настроенным `MeterRegistry meterRegistry` достаточно вызова `template.registerListener(new MetricsRetryListener(meterRegistry))`. Класс listener находится в `org.springframework.retry.support`.

Listener записывает таймер `spring.retry` на всю операцию от начала до её итогового результата, включая повторы. [Javadoc MetricsRetryListener](https://docs.spring.io/spring-retry/docs/current/apidocs/spring.retry/org/springframework/retry/support/MetricsRetryListener.html)

## Q9. Как настроить Retry в Spring Boot?

Инстанс описывается в `application.yml`, метод помечается `@Retry(name = ...)`. Ключевые параметры: `max-attempts` (сколько всего попыток, **включая** первую), `wait-duration` (пауза между ними) и `exponential-backoff-multiplier` (растущая задержка, чтобы не добивать и без того перегруженный сервис).

В `retry-exceptions` и `ignore-exceptions` задавайте классы ошибок по контракту клиента и операции. Здесь повторяем чтение через `RestTemplate` при `ResourceAccessException` и HTTP 503, который стандартный обработчик Spring Framework 6.2 отдаёт как `HttpServerErrorException.ServiceUnavailable`. Прочие HTTP-статусы не входят в эту политику.

```yaml
# Spring Boot 3.5, Resilience4j 2.4.0, вызов чтения через Spring-прокси.
# RestTemplate со стандартным обработчиком ошибок получает HTTP 503
# на каждую попытку. Длительностью HTTP-обмена пренебрегаем.
resilience4j:
  retry:
    instances:
      orderService:
        max-attempts: 3
        wait-duration: 500ms
        enable-exponential-backoff: true
        exponential-backoff-multiplier: 2
        retry-exceptions:
          - org.springframework.web.client.ResourceAccessException
          - org.springframework.web.client.HttpServerErrorException$ServiceUnavailable
        ignore-exceptions:
          - com.example.ValidationException
```

```java
@Service
public class OrderService {

    @Retry(name = "orderService", fallbackMethod = "orderFallback")
    public Order fetchOrder(Long id) {
        return restTemplate.getForObject("/orders/{id}", Order.class, id);
    }

    public Order orderFallback(Long id, HttpServerErrorException.ServiceUnavailable ex) {
        return Order.empty(id);
    }
}
```

`RestTemplate` здесь настроен с базовым URL. При трёх ответах 503 старты идут в моменты 0, 500 и 1500 мс. После последнего 503 типизированный fallback вернёт `Order.empty(id)`. Если исчерпаны попытки из-за `ResourceAccessException` или возникла `ValidationException`, подходящего fallback в этом примере нет и вызывающий получит исключение.

Для записи сетевой сбой оставляет неизвестным исход первой попытки. Например, сервер мог создать заказ до разрыва соединения. Повтор записи безопасен только при гарантиях идемпотентности операции, например при повторной отправке с тем же ключом и дедупликации на сервере. [Конфигурация Retry](https://resilience4j.readme.io/docs/getting-started-3#configuration)

[Обработчик статусов RestTemplate 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-web/src/main/java/org/springframework/web/client/DefaultResponseErrorHandler.java)

## Q10. (!) Как работает RateLimiter?

`RateLimiter` ограничивает число вызовов за единицу времени. Две типичные задачи: защитить downstream от перегрузки (своё throttling) и не превысить квоту внешнего API, который сам вернёт 429, если слать слишком часто.

В синхронном `AtomicRateLimiter` 2.4.0 время делится на фиксированные циклы `limitRefreshPeriod`. В каждом цикле доступно `limitForPeriod` разрешений за вычетом ранее сделанных резервирований. Разрешение списывается при допуске. Завершение вызова его не возвращает.

Отсюда два режима поведения, которые задаёт `timeoutDuration`:

- `0` — режим fast-fail: лишний вызов отклоняется сразу, не блокируя поток.
- `> 0` — мягкий режим: вызов ждёт слот (сглаживает короткие всплески, но держит поток занятым).

**Отличие от Bulkhead:** RateLimiter ограничивает частоту (вызовов в секунду), Bulkhead — одновременность (сколько вызовов выполняется параллельно). Это разные оси, их часто комбинируют.

```yaml
# Resilience4j 2.4.0, синхронный AtomicRateLimiter.
# Одна попытка списывает одно разрешение. Других потребителей нет.
# В цикле [0, 1 с) 9 попыток уже допущены. Ещё две начинаются
# в 0,999 с и 1,001 с от начала этого цикла.
resilience4j:
  ratelimiter:
    instances:
      externalApi:
        limit-for-period: 10
        limit-refresh-period: 1s
        timeout-duration: 0
```

Обе попытки получают разрешение. Первая тратит десятое разрешение текущего цикла, вторая получает первое разрешение следующего. Возле границы два полных цикла могут дать до 20 допусков внутри одного скользящего секундного интервала. Для внешней квоты, которая считается по скользящей секунде, нужна соответствующая модель ограничения. [AtomicRateLimiter 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-ratelimiter/src/main/java/io/github/resilience4j/ratelimiter/internal/AtomicRateLimiter.java)

```java
@RateLimiter(name = "externalApi", fallbackMethod = "rateLimitFallback")
public String callExternalApi() {
    return externalClient.fetch();
}

public String rateLimitFallback(RequestNotPermitted ex) {
    return "Rate limit exceeded, try later";
}
```

В первом варианте при отказе в допуске аспект вызывает `rateLimitFallback`. Контроллер получает строку вместо исключения. Например, если он возвращает строку как тело обычного ответа, клиент получит 200.

Для отдельного HTTP-варианта вызовите через Spring-прокси метод `callExternalApiForHttp` без fallback. Тогда `RequestNotPermitted` доходит до обработчика контроллера или `@RestControllerAdvice`.

```java
// Метод бина, вызываемый контроллером
@RateLimiter(name = "externalApi")
public String callExternalApiForHttp() {
    return externalClient.fetch();
}

// Метод контроллера или @RestControllerAdvice
@ExceptionHandler(RequestNotPermitted.class)
@ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)  // 429
public void handleRateLimit() {}
```

Этот путь возвращает HTTP 429 при локальном отказе в допуске. Upstream в таком случае не вызывается. [RateLimiterAspect 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/ratelimiter/configure/RateLimiterAspect.java)

## Q11. Как настроить RateLimiter в Spring Boot?

Базовые параметры лимитера разобраны в Q10. Здесь `timeout-duration` задаёт бюджет ожидания допуска, а `event-consumer-buffer-size` задаёт размер кольцевого буфера событий. Лимит в 5 разрешений за 60 секунд задают `limit-for-period: 5` и `limit-refresh-period: 60s`.

```yaml
# Resilience4j 2.4.0, синхронный AtomicRateLimiter.
# Все 5 разрешений текущего цикла использованы, резервирований нет.
# До следующего цикла 2 с. Поток не прерывается.
# Вызов через прокси, fallback не задан.
resilience4j:
  ratelimiter:
    instances:
      myService:
        limit-for-period: 5
        limit-refresh-period: 60s
        timeout-duration: 500ms
        event-consumer-buffer-size: 50
```

**Программный опыт с теми же параметрами допуска:**

```java
RateLimiterConfig config = RateLimiterConfig.custom()
    .limitForPeriod(5)
    .limitRefreshPeriod(Duration.ofSeconds(60))
    .timeoutDuration(Duration.ofMillis(500))
    .build();
RateLimiter limiter = RateLimiter.of("myService", config);
Supplier<String> call = RateLimiter.decorateSupplier(limiter, upstream::fetch);
```

Для каждого прогона создайте свежий лимитер и сразу израсходуйте пять разрешений через `limiter.acquirePermission()`. Вызовите `call.get()` за 2 с до границы первого цикла. Для второго прогона измените только момент вызова: 300 мс до границы. Отсчитывайте время монотонными часами от создания лимитера. Замерьте длительность `call.get()`, число обращений к заглушке `upstream.fetch()` и число свободных разрешений после границы цикла. В обоих прогонах поток не прерывается и других потребителей нет.

- **До границы 2 с.** Следующее разрешение за пределами бюджета. `AtomicRateLimiter` ничего не резервирует, ждёт около 500 мс и завершает вызов с `RequestNotPermitted`. Заглушка получает 0 обращений. После обновления доступны все 5 разрешений.
- **До границы 300 мс.** Следующее разрешение укладывается в бюджет. Лимитер резервирует его из следующего цикла, ждёт около 300 мс и пропускает одно обращение к заглушке. В обновлённом цикле остаётся 4 разрешения.

Числа 500 и 300 мс описывают ожидание допуска. При замере успешного `call.get()` в длительность также входит выполнение заглушки, а фактическое время зависит от планирования потока. Буфер на 50 событий относится к диагностике Spring-интеграции. Он не входит в `RateLimiterConfig` и не влияет на допуск. [AtomicRateLimiter 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-ratelimiter/src/main/java/io/github/resilience4j/ratelimiter/internal/AtomicRateLimiter.java#L297)

## Q12. (!) Что такое Bulkhead и когда его использовать?

```text
Синхронные вызовы API-A, API-B и API-C занимают потоки одного пула Tomcat.
В пуле 200 потоков. API-C зависает. Семафор для API-C допускает 20
одновременных вызовов, max-wait-duration: 0. Отклонённые запросы
сразу завершаются. Других причин удержания потоков в этом сценарии нет.
```

`Bulkhead` (переборка) — паттерн изоляции ресурсов: каждому downstream выделяется ограниченный «бюджет» одновременных вызовов (семафор или отдельный пул потоков), чтобы один зависший сервис не выел все потоки и не утопил весь ваш сервис.

**Аналогия** — отсеки корабля: переборки не дают воде из одной пробоины затопить всё судно. Так же Bulkhead локализует «пробоину» в одном downstream.

**Проблема, которую он решает** — исчерпание общего пула потоков. Без изоляции все вызовы делят один пул (например, потоки Tomcat), и достаточно одного медленного соседа, чтобы положить всё.

**Сценарий без Bulkhead:**
- Сервис вызывает 3 downstream API
- API-C завис, все 200 потоков Tomcat заняты его ожиданием
- API-A и API-B недоступны, хотя они здоровы

**С Bulkhead:**
- API-C — максимум 20 concurrent вызовов
- При переполнении → `BulkheadFullException` сразу
- API-C удерживает не более 20 потоков на время обращения к нему. До 180 потоков остаются доступны для API-A и API-B.

При положительном ожидании разрешения 20 потоков могут работать с API-C, а остальные 180 временно ждать семафор. Защита общего пула в примере зависит от нулевого ожидания и быстрого завершения отклонённых запросов.

**Чем отличается от CircuitBreaker:** брейкер реагирует на долю отказов *постфактум* и отключает сервис целиком; Bulkhead *превентивно* ограничивает одновременность, не позволяя одному медленному downstream забрать больше выделенной квоты. Их часто ставят вместе.

## Q13. Какие типы Bulkhead поддерживает Resilience4j?

```java
// Spring Boot 3.5, Resilience4j 2.4.0, вызовы извне через прокси.
// asyncService: отдельный пул Bulkhead, есть место для обоих вызовов.
// ioExecutor: отдельный исполнитель, не пул Bulkhead.
// В обоих методах fetch() выполняет блокирующий I/O.
@Bulkhead(name = "asyncService", type = Bulkhead.Type.THREADPOOL)
public CompletableFuture<String> direct() {
    return CompletableFuture.completedFuture(externalClient.fetch());
}

@Bulkhead(name = "asyncService", type = Bulkhead.Type.THREADPOOL)
public CompletableFuture<String> delegated() {
    return CompletableFuture.supplyAsync(() -> externalClient.fetch(), ioExecutor);
}
```

Два типа, отличаются механизмом изоляции:

| Тип | Механизм | Использование |
|---|---|---|
| `SEMAPHORE` (default) | `java.util.concurrent.Semaphore` | Синхронные вызовы |
| `THREADPOOL` | Dedicated `ExecutorService` | Асинхронные (`CompletableFuture`) |

В чём разница:

- **SEMAPHORE** требует меньше ресурсов. Вызов выполняется в **том же потоке**, что и вызывающий код, семафор лишь считает число одновременных входов. Не нужен отдельный пул. Вызывающий поток занят до завершения операции и может ждать допуск перед ней, если настроено положительное ожидание. Подходит для синхронных вызовов.
- **THREADPOOL** выполняет вызов в отдельном пуле с очередью. Вызывающий поток освобождается сразу (возвращается `CompletableFuture`), при насыщении аспект 2.4.0 возвращает future, завершённый с `BulkheadFullException`. Отдельный пул и очередь требуют ресурсов, зато изолируют исполнение от вызывающего потока.

**SEMAPHORE:**
```yaml
resilience4j:
  bulkhead:
    instances:
      inventoryService:
        max-concurrent-calls: 20
        max-wait-duration: 100ms   # ждать слот 100ms, иначе BulkheadFullException
```

```java
@Bulkhead(name = "inventoryService", type = Bulkhead.Type.SEMAPHORE)
public InventoryStatus checkInventory(Long productId) {
    return inventoryApi.check(productId);
}
```

**THREADPOOL:**
```yaml
resilience4j:
  thread-pool-bulkhead:
    instances:
      asyncService:
        max-thread-pool-size: 10
        core-thread-pool-size: 5
        queue-capacity: 50
```

```java
@Bulkhead(name = "asyncService", type = Bulkhead.Type.THREADPOOL)
public CompletableFuture<String> asyncCall() {
    return CompletableFuture.completedFuture(externalClient.fetch());
}
```

Аспект запускает тело метода в пуле Bulkhead, поэтому и `fetch()` выполняется там. В `delegated()` сам `fetch()` выполняет `ioExecutor`. Рабочий поток Bulkhead в Spring-аспекте 2.4.0 ждёт результат вложенного future через `get()`. Вариант `supplyAsync()` без явно указанного executor также передаст I/O исполнителю `CompletableFuture`. [BulkheadAspect 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/bulkhead/configure/BulkheadAspect.java)

## Q14. Когда нужен TimeLimiter?

```java
// Resilience4j 2.4.0. Вызов через Spring-прокси.
// slowService: timeout-duration = 2s, cancel-running-future = true.
// fetch() уже начался и вернёт результат через 5 секунд.
@TimeLimiter(name = "slowService")
public CompletableFuture<String> fetchSlowData() {
    return CompletableFuture.supplyAsync(() -> slowExternalService.fetch(), ioExecutor);
}
```

Что получает вызывающий код через две секунды и что происходит с уже запущенным `fetch()`?

В ветке `CompletionStage` TimeLimiter завершает future исключением `TimeoutException`, если результат ещё не получен. При вызове `join()` оно будет причиной `CompletionException`. Работа в `ioExecutor` может продолжиться и выполнить побочные эффекты. Прерывание ввода-вывода зависит от настроек и механизма отмены самого клиента.

`cancel-running-future` влияет на отдельную ветку программного API с блокирующим `Future.get(timeout, unit)`, где по таймауту вызывается `Future.cancel(true)`. Даже прямой вызов `CompletableFuture.cancel(true)` меняет состояние future без прерывания выполняющейся задачи. Для `Mono` и `Flux` с подключённым модулем Reactor применяется реактивная ветка с отменой подписки. CircuitBreaker может учесть длительный вызов как медленный после его завершения. [TimeLimiterImpl 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-timelimiter/src/main/java/io/github/resilience4j/timelimiter/internal/TimeLimiterImpl.java) · [CompletableFuture.cancel](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html#cancel(boolean))

```yaml
resilience4j:
  timelimiter:
    instances:
      slowService:
        timeout-duration: 2s
        cancel-running-future: true
```

При необходимости задайте `fallbackMethod` с совместимым возвращаемым типом, например `CompletableFuture<String> timeoutFallback(TimeoutException ex)`. Он может вернуть запасной ответ. HTTP-статус при отсутствии fallback задаёт обработчик ошибок приложения. Для шлюза, который не дождался upstream, подходит 504.

## Q15. (!) Как комбинировать несколько аннотаций?

```java
// Resilience4j 2.4.0, внешний вызов через Spring-прокси, без fallback.
// Порядок аспектов не переопределён. Retry допускает три попытки.
// API: IOException, TimeoutException, успех. Retry повторяет обе ошибки.
// CircuitBreaker записывает обе как отказы, а его пороги
// и минимум выборки оставляют его CLOSED во всём сценарии.
// Лимитер: 10 свободных разрешений. Все старты в одном цикле,
// один допуск на старт, других потребителей нет.
@CircuitBreaker(name = "paymentCB")
@RateLimiter(name = "paymentRL")
@Retry(name = "paymentRetry")
public PaymentResult processPayment(Payment payment) throws IOException, TimeoutException {
    return paymentApi.process(payment);
}
```

На один метод можно повесить сразу несколько аннотаций — Resilience4j оборачивает вызов в цепочку декораторов. Частый вопрос на собеседовании: порядок применения не зависит от того, в какой последовательности аннотации написаны в коде, — его задаёт библиотека (а переопределяют — свойствами аспектов, см. ниже).

**Официальный порядок по умолчанию (внешний → внутренний):** `Retry( CircuitBreaker( RateLimiter( TimeLimiter( Bulkhead( метод )))))`. То есть `Retry` — самый внешний декоратор, а `Bulkhead` — ближе всех к методу.

**Главное следствие:** раз `Retry` снаружи, каждая retry-попытка заново проходит через `CircuitBreaker` и учитывается им как **отдельный** вызов. Серия отказов может разомкнуть цепь. Вызов, отклонённый открытым брейкером, увеличивает счётчик отклонений и не расходует разрешение внутреннего RateLimiter. Для вызова, который брейкер пропустил, проверяются внутренние RateLimiter и Bulkhead.

В статьях и конспектах часто встречается перевёрнутая схема:
```
TimeLimiter → CircuitBreaker → RateLimiter → Bulkhead → Retry → Method
```

Подводный камень: эта схема **неверна**. Она ставит `Retry` внутрь `CircuitBreaker` — как будто брейкер видит все попытки одного логического вызова как один результат. В реальном Resilience4j всё наоборот: внешний именно `Retry`, и брейкер считает каждую попытку отдельно.


**Читать как:** `Retry` запускает попытку → попытка проходит `CircuitBreaker` (цепь разомкнута — сразу `CallNotPermittedException`) и `RateLimiter` → вызывается метод. Попытка упала — брейкер записал failure, `Retry` выждал backoff и пошёл на следующий круг. Серия неудачных попыток может разомкнуть цепь ещё до исчерпания `max-attempts`.

**Как поменять порядок без программного API.** У каждого модуля есть свойство `resilience4j.<module>.<module>AspectOrder` — например, `resilience4j.retry.retryAspectOrder` и `resilience4j.circuitbreaker.circuitBreakerAspectOrder`. Если задать `retryAspectOrder` больше, чем `circuitBreakerAspectOrder`, то `CircuitBreaker` окажется снаружи `Retry` — и увидит все попытки одного логического вызова как один результат.

**Два опыта с одинаковыми настройками.** Для аннотационного опыта оставьте зависимости Boot 3.5 из Q19, вызовите показанный метод через внедрённый прокси и используйте такие инстансы:

```yaml
resilience4j:
  retry:
    instances:
      paymentRetry:
        max-attempts: 3
        wait-duration: 10ms
        retry-exceptions:
          - java.io.IOException
          - java.util.concurrent.TimeoutException
  circuitbreaker:
    instances:
      paymentCB:
        sliding-window-type: COUNT_BASED
        sliding-window-size: 10
        minimum-number-of-calls: 4
        record-exceptions:
          - java.io.IOException
          - java.util.concurrent.TimeoutException
  ratelimiter:
    instances:
      paymentRL:
        limit-for-period: 10
        limit-refresh-period: 60s
        timeout-duration: 0ms
```

Для каждого опыта начните с пустого окна закрытого брейкера, 10 свободных разрешений в свежем цикле и новой заглушки `paymentApi`. На первом вызове заглушка выбрасывает `IOException`, на втором `TimeoutException`, на третьем возвращает `PaymentResult`. Вызов и снятие метрик должны уместиться в один цикл. Других потребителей этих инстансов нет.

Для программного опыта подключите `io.github.resilience4j:resilience4j-all:2.4.0`, которому принадлежит `io.github.resilience4j.decorators.Decorators`. Возьмите одноимённые инстансы из реестров в отдельном прогоне с тем же YAML. Внутри лямбды вызовите клиент напрямую, минуя аннотированный метод. Граница метода может пробросить checked-исключения клиента:

```java
public PaymentResult processExplicitly(Payment payment)
        throws IOException, TimeoutException {
    CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("paymentCB");
    Retry retry = retryRegistry.retry("paymentRetry");
    RateLimiter rateLimiter = rateLimiterRegistry.rateLimiter("paymentRL");
    try {
        return Decorators.ofCheckedSupplier(() -> paymentApi.process(payment))
            .withCircuitBreaker(circuitBreaker)
            .withRetry(retry)
            .withRateLimiter(rateLimiter)
            .get();
    } catch (IOException | TimeoutException e) {
        throw e;
    } catch (RuntimeException | Error e) {
        throw e;
    } catch (Throwable e) {
        throw new IllegalStateException("Unexpected payment error", e);
    }
}
```

`ofCheckedSupplier` принимает лямбду, которая объявляет checked-исключения, а `get()` декоратора допускает `Throwable`. Сопоставление с контрактом метода делается на внешней границе, после цепочки, чтобы Retry и CircuitBreaker видели исходные типы исключений. Каждый следующий `with*` оборачивает уже построенную цепочку. Если нужен один результат CircuitBreaker на всю серию Retry, ставьте `withCircuitBreaker` после `withRetry`. [Decorators 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-all/src/main/java/io/github/resilience4j/decorators/Decorators.java)

После вызова прочитайте счётчик заглушки, `getNumberOfFailedCalls()` и `getNumberOfSuccessfulCalls()` из метрик CircuitBreaker и `getAvailablePermissions()` из метрик RateLimiter.

| Опыт | Обращения к API | Записи CircuitBreaker | Списано / осталось разрешений |
|---|---:|---|---:|
| Аннотации, `Retry(CB(RL(call)))` | 3 | 2 отказа и 1 успех | 3 / 7 |
| Программный порядок, `RL(Retry(CB(call)))` | 3 | 2 отказа и 1 успех | 1 / 9 |

Оба вызова возвращают результат третьей попытки. Во втором опыте внешний лимитер допускает всю операцию один раз. Внутренний брейкер по-прежнему видит каждую попытку. Если внутренний fallback вернёт результат вместо проброса ошибки, внешний Retry получит результат. При политике, повторяющей только по исключению, следующей попытки в этом случае не будет. [Порядок аспектов и fallback](https://resilience4j.readme.io/docs/getting-started-3#aspect-order)

Если после первого отказа цепь открылась, вторая попытка может получить `CallNotPermittedException`. Если политика Retry повторяет только `IOException` и `TimeoutException`, на этом повторение прекратится. Если политика специально включает `CallNotPermittedException`, попытки Retry могут исчерпаться без новых запросов к API. Отказ внутреннего `RateLimiter` устроен иначе. Внешний CircuitBreaker уже допустил вызов, поэтому `RequestNotPermitted` может попасть в статистику отказов брейкера, если его политика так классифицирует ошибку. В обоих случаях upstream не вызывается. [Запись исходов в CircuitBreaker 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-circuitbreaker/src/main/java/io/github/resilience4j/circuitbreaker/internal/CircuitBreakerStateMachine.java#L185)

## Q16. Как работает fallback в Resilience4j?

В Resilience4j 2.4.0 `fallbackMethod` задаёт имя обработчика в иерархии целевого класса. На него можно направить ошибку паттерна (`CallNotPermittedException`, `BulkheadFullException`, `RequestNotPermitted` или `TimeoutException`) либо ошибку самого вызова. Обработчик может вернуть кэш или запасной результат.

**Правила:**
- Полная форма повторяет типы исходных параметров в том же порядке и заканчивается параметром `Throwable` или его подтипа. Допустима короткая форма только с параметром ошибки.
- Тип результата должен быть совместим с типом результата защищённого метода. Можно объявить перегрузки с разными типами ошибки.
- Если запасной ответ строит отдельный бин, делегируйте ему из подходящего метода целевого класса.

**Как выбирается перегрузка:** Resilience4j ищет fallback с **наиболее специфичным** типом исключения, подходящим под фактически переданный объект ошибки. Поэтому метод с `CallNotPermittedException` сработает именно на разомкнутую цепь, а общий с `Exception` - на остальные совместимые исключения.

```java
// Spring Boot 3.5, Resilience4j 2.4.0.
// Внешний вызов getUser(42L) через Spring-прокси.
// Брейкер userService в OPEN и отклоняет допуск.
@CircuitBreaker(name = "userService", fallbackMethod = "userFallback")
public User getUser(Long id) {
    return userApi.findById(id);
}
public User userFallback(Long id, Exception ex) {
    return User.anonymous();
}
public User userFallback(Long id, CallNotPermittedException ex) {
    return User.cached(id);
}
```

Для `getUser(42L)` при отказе брейкера выбирается перегрузка с `CallNotPermittedException`, и она обращается к кэшу. Если фактическая ошибка имеет тип `IOException`, подходит `Exception`. Ошибка типа `Error` с таким параметром несовместима. [Правила FallbackMethod 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/fallback/FallbackMethod.java#L99)

## Q17. Как настроить Actuator метрики для Resilience4j?

Для метрик нужны Actuator, интеграция `resilience4j-micrometer` (входит в `resilience4j-spring-boot3`) и настроенный `MeterRegistry`. Для вывода CircuitBreaker в health отдельно включите регистрацию индикатора через `management.health.circuitbreakers.enabled` и участие нужного инстанса через `register-health-indicator`. HTTP exposure управляет доступностью маршрута по HTTP. Допуск клиента задаётся конфигурацией безопасности.

```yaml
# Spring Boot 3.5, Resilience4j 2.4.0, Actuator и MeterRegistry подключены.
# svc сейчас в OPEN. У клиента есть доступ к указанным endpoint.
management:
  endpoints:
    web:
      exposure:
        include: health,metrics,circuitbreakers,retries
  endpoint:
    health:
      show-components: when_authorized
      show-details: when_authorized
  health:
    circuitbreakers:
      enabled: true
  metrics:
    tags:
      application: ${spring.application.name}

resilience4j:
  circuitbreaker:
    instances:
      svc:
        register-health-indicator: true
        allow-health-indicator-to-fail: false
```

**Доступные эндпоинты:**
- `GET /actuator/health` возвращает сводный статус, компоненты и детали по правилам health и доступу клиента
- `GET /actuator/circuitbreakers` — список зарегистрированных инстансов CircuitBreaker
- `GET /actuator/retries` — список retry instances
- `GET /actuator/metrics/resilience4j.circuitbreaker.state` возвращает значения Micrometer для выбранной метрики

**Ключевые Micrometer метрики:**
```
resilience4j.circuitbreaker.state{name="svc", state="open"}
resilience4j.circuitbreaker.calls{name="svc", kind="successful"}
resilience4j.circuitbreaker.calls{name="svc", kind="failed"}
resilience4j.circuitbreaker.failure.rate{name="svc"}
resilience4j.retry.calls{name="svc", kind="successful_without_retry"}
resilience4j.retry.calls{name="svc", kind="failed_with_retry"}
```

Метрика `state` представляет отдельный gauge для каждого состояния и инстанса. Текущее состояние получает значение 1, остальные 0. В этом примере `/actuator/metrics/resilience4j.circuitbreaker.state?tag=name:svc&tag=state:open` вернёт `VALUE=1`. Фильтры выбирают один gauge. [Эндпоинты и метрики](https://resilience4j.readme.io/docs/getting-started-3#metrics-endpoint) · [Health indicator 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-spring-boot3/src/main/java/io/github/resilience4j/springboot3/circuitbreaker/monitoring/health/CircuitBreakersHealthIndicator.java) · [Реализация метрик 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-micrometer/src/main/java/io/github/resilience4j/micrometer/tagged/AbstractCircuitBreakerMetrics.java)

Health оценивается отдельно. При `OPEN` индикатор 2.4.0 кладёт в детали экземпляра статус `CIRCUIT_OPEN` по умолчанию. С `allow-health-indicator-to-fail: true` этот статус будет `DOWN`. На верхнеуровневый статус влияют `StatusAggregator` и состав выбранной health group. Видимость компонентов и вложенных деталей регулируется `show-components`, `show-details` и авторизацией. Используйте отдельную health group для брейкера, если её статус нужен для диагностики и не должен определять готовность приложения.

## Q18. Как работают события (Events) в Resilience4j?

Каждый компонент (CircuitBreaker, Retry, RateLimiter и т.д.) ведёт собственный `EventPublisher`, на который можно подписаться лямбдами. Это **внутренний** механизм самой библиотеки — отдельный от Spring `ApplicationEvent`. Через него удобно логировать переходы состояний, слать алерты в мониторинг или строить кастомные метрики.

Типичные события CircuitBreaker: `onStateTransition` (смена состояния), `onFailureRateExceeded` (порог отказов пробит), `onCallNotPermitted` (вызов отклонён разомкнутой цепью), `onError`/`onSuccess`.

```java
// Spring Boot 3.5, Resilience4j 2.4.0.
// Показаны обе регистрации. myService переходит из CLOSED в OPEN.
// Отдельный Spring-бин регистрирует обработчик через @EventListener:
// @EventListener
// public void onSpringEvent(CircuitBreakerOnStateTransitionEvent event) { ... }
// В приложении нет других настроек передачи событий между этими регистрациями.
CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("myService");
circuitBreaker.getEventPublisher()
    .onStateTransition(event -> 
        log.info("CB state: {} → {}", event.getStateTransition().getFromState(),
                                      event.getStateTransition().getToState()))
    .onFailureRateExceeded(event ->
        log.warn("Failure rate: {}", event.getFailureRate()))
    .onCallNotPermitted(event ->
        log.warn("Call not permitted"));
```

**В Spring Boot** автоконфигурация подписывает буфер событий на издателя инстанса. Этот буфер читает `/actuator/circuitbreakerevents`. Для HTTP-доступа добавьте `circuitbreakerevents` к `management.endpoints.web.exposure.include` из Q17 и разрешите доступ нужному клиенту. `/actuator/circuitbreakers` перечисляет инстансы. Для обработки в `@EventListener` приложение может явно подписаться на издателя инстанса и опубликовать нужное событие через Spring `ApplicationEventPublisher`. [CircuitBreakerConfiguration 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/circuitbreaker/configure/CircuitBreakerConfiguration.java)

При показанной регистрации переход увидит обработчик `onStateTransition`. Он вызывается синхронно. Если нужен удалённый мониторинг, складывайте события в ограниченный буфер для фоновой отправки. Ожидание ответа системы мониторинга в обработчике увеличит время защищённого вызова. [Events endpoint 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-spring-boot3/src/main/java/io/github/resilience4j/springboot3/circuitbreaker/monitoring/endpoint/CircuitBreakerEventsEndpoint.java) · [EventProcessor 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/resilience4j-core/src/main/java/io/github/resilience4j/core/EventProcessor.java#L56)

## Q19. Какие зависимости нужны для Spring Boot?

```text
Spring Boot 3.5, Java 17+. Версии Boot-зависимостей управляются Boot BOM.
В проекте подключены только указанные стартеры:
  spring-boot-starter-web
  resilience4j-spring-boot3:2.4.0

Нужны аннотации @CircuitBreaker и @Retry, а также метрики Actuator.
```

В этом проекте добавьте `spring-boot-starter-aop` для перехвата `@CircuitBreaker` и `@Retry` и `spring-boot-starter-actuator` для метрик и health. Метод вызывайте через Spring-прокси. HTTP-доступ к `metrics` настраивается отдельно (Q17).

**Spring Boot 3.5 с Boot BOM:**
```xml
<dependency>
    <groupId>io.github.resilience4j</groupId>
    <artifactId>resilience4j-spring-boot3</artifactId>
    <version>2.4.0</version>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-aop</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

**Исторический пример для Spring Boot 2:**
```xml
<dependency>
    <groupId>io.github.resilience4j</groupId>
    <artifactId>resilience4j-spring-boot2</artifactId>
    <version>2.3.0</version>
</dependency>
```

`resilience4j-spring-boot3` включает: `resilience4j-circuitbreaker`, `resilience4j-retry`, `resilience4j-ratelimiter`, `resilience4j-bulkhead`, `resilience4j-timelimiter`, `resilience4j-micrometer`.

Для исторической сборки на Boot 2 также нужны Java 17 для Resilience4j 2.3.0, `spring-boot-starter-aop` и `spring-boot-starter-actuator` из линии Boot 2. Артефакт `resilience4j-spring-boot2` исключён из 2.4.0. [POM Boot 2 для 2.3.0](https://central.sonatype.com/artifact/io.github.resilience4j/resilience4j-spring-boot2/2.3.0) · [Модули 2.4.0](https://github.com/resilience4j/resilience4j/blob/v2.4.0/settings.gradle)

Для Boot 4.0 используйте отдельную линию, `io.github.resilience4j:resilience4j-spring-boot4:2.4.0`, `org.springframework.boot:spring-boot-starter-aspectj` и `org.springframework.boot:spring-boot-starter-actuator` с версиями Boot 4.0. [POM Boot 4 для 2.4.0](https://central.sonatype.com/artifact/io.github.resilience4j/resilience4j-spring-boot4/2.4.0) · [Руководство по переходу на Boot 4.0](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Migration-Guide)

## Q20. Каковы ограничения аннотационного подхода?

```java
// Spring Boot 3.5, Resilience4j 2.4.0, прокси Spring AOP без AspectJ weaving.
// Контроллер вызывает placeOrder на внедрённом Spring-бине OrderService.
@Service
public class OrderService {
    public void placeOrder(Order order) {
        this.processWithCircuitBreaker(order);
    }

    @CircuitBreaker(name = "orderService")
    public void processWithCircuitBreaker(Order order) {
        externalApi.create(order);
    }
}
```

Аннотации Resilience4j реализованы через аспекты Spring AOP. Суть в том, что аннотация срабатывает, только если вызов проходит **через прокси-объект**; всё, что обходит прокси, остаётся незащищённым.

1. **Self-invocation не работает:** если метод вызывает другой аннотированный метод того же бина напрямую (`this.method()`), вызов идёт мимо прокси — аннотация игнорируется.
2. **Методы и тип прокси:** JDK-прокси перехватывает вызовы через интерфейс, в том числе при `final`-реализации. CGLIB может перехватить доступный переопределяемый `protected`-метод. Прямой самовызов обходит оба типа прокси.
3. **Финальные классы и методы:** CGLIB-прокси наследует класс, поэтому `final`-класс или `final`-метод обернуть нельзя.
4. **Порядок декораторов задан по умолчанию** (`Retry` внешний — см. Q15): сами аннотации его не меняют, но его можно переопределить свойствами `resilience4j.<module>.<module>AspectOrder` (например, `resilience4j.retry.retryAspectOrder`) или взять программный API (`Decorators`) для полного контроля.

Вынесите `processWithCircuitBreaker` в отдельный Spring-бин и вызовите его через внедрённую зависимость. Тогда вызов пройдёт через прокси. [Spring AOP](https://docs.spring.io/spring-framework/reference/6.2/core/aop/proxying.html)

**Итог:** для сложных комбинаций или fine-grained control используй программный API через `CircuitBreakerRegistry`, `RetryRegistry` и `Decorators`.

## See also

- [Resilience Patterns](../../architecture/resilience-patterns-interview.md) — теоретические паттерны отказоустойчивости (Circuit Breaker, Retry, Bulkhead)
- [Spring Retry](spring-retry-interview.md) — @Retryable/@Recover в Spring, альтернатива Resilience4j Retry
- [Spring Boot](spring-boot-interview.md) — auto-configuration, starters
- [Spring AOP](spring-aop-interview.md) — механизм работы аннотаций Resilience4j через proxy
- [Microservices](../../architecture/microservices-interview.md) — context применения: защита межсервисных вызовов
- [Spring Cloud](spring-cloud-interview.md) — Spring Cloud Circuit Breaker, Resilience4j как реализация
- [Micrometer](../../monitoring/micrometer-interview.md) — метрики Resilience4j через Micrometer
- [Spring WebFlux](spring-webflux-interview.md) — Resilience4j с реактивным стеком (Mono/Flux)
- [Spring Boot Actuator](spring-boot-actuator-interview.md) — health indicators для Circuit Breaker
- [Distributed Systems](../../architecture/distributed-systems-interview.md) — теория: cascade failures, fault isolation
