---
title: "Вопросы на собеседовании: Реактивные паттерны"
description: "Реактивные паттерны: circuit breaker, retry, timeout, bulkhead, scatter-gather, reactive saga, backpressure стратегии"
tags:
  - interview
  - reactive
  - reactive-patterns-interview
  - resilience
  - patterns
type: "interview"
difficulty: "advanced"
aliases:
  - "Вопросы на собеседовании"
  - "Reactive Patterns"
  - "Reactive Patterns interview"
  - "Reactive Patterns вопросы"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Реактивные паттерны

Гид по паттернам устойчивости и архитектурным паттернам в реактивных системах для `Senior Java Developer`. Охватывает `Circuit Breaker`, `Retry`, `Timeout`, `Bulkhead`, `Scatter-Gather`, `Reactive Saga`, а также стратегии backpressure и паттерны composability реактивных потоков.

**Реактивные паттерны** — набор архитектурных решений для построения устойчивых (resilient), масштабируемых и отзывчивых систем на основе реактивных потоков. Многие паттерны из классической отказоустойчивости (Circuit Breaker, Retry) имеют реактивную реализацию через операторы `Project Reactor` и `Resilience4j`.

## Полезные ссылки

### Официальная документация

- [Resilience4j + Reactor](https://resilience4j.readme.io/docs/getting-started-3) — интеграция с Project Reactor
- [Reactive Manifesto](https://www.reactivemanifesto.org/) — принципы реактивных систем
- [Project Reactor Operators](https://projectreactor.io/docs/core/release/reference/#which-operator) — справочник операторов

### Статьи

- [Resilience4j CircuitBreaker](https://www.baeldung.com/resilience4j) — Circuit Breaker на Baeldung
- [Bulkhead Pattern](https://www.baeldung.com/resilience4j-bulkhead) — паттерн Bulkhead
- [Scatter-Gather Pattern](https://www.enterpriseintegrationpatterns.com/patterns/messaging/BroadcastAggregate.html) — Scatter-Gather EIP

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Circuit Breaker**
- [Q1. Что такое Circuit Breaker и зачем он нужен в реактивной системе?](#q1-что-такое-circuit-breaker-и-зачем-он-нужен-в-реактивной-системе)
- [Q2. Какие состояния есть у Circuit Breaker?](#q2-какие-состояния-есть-у-circuit-breaker)
- [Q3. Как интегрировать Resilience4j Circuit Breaker с Project Reactor?](#q3-как-интегрировать-resilience4j-circuit-breaker-с-project-reactor)
- [Q4. Как настроить fallback при открытом Circuit Breaker?](#q4-как-настроить-fallback-при-открытом-circuit-breaker)

**Retry**
- [Q5. Как реализовать retry с экспоненциальным backoff?](#q5-как-реализовать-retry-с-экспоненциальным-backoff)
- [Q6. Чем retryWhen отличается от retry?](#q6-чем-retrywhen-отличается-от-retry)
- [Q7. Как ограничить retry по типу исключения?](#q7-как-ограничить-retry-по-типу-исключения)

**Timeout**
- [Q8. Как задать таймаут на реактивную операцию?](#q8-как-задать-таймаут-на-реактивную-операцию)
- [Q9. Чем timeout() отличается от delaySubscription()?](#q9-чем-timeout-отличается-от-delaysubscription)

**Bulkhead**
- [Q10. Что такое паттерн Bulkhead?](#q10-что-такое-паттерн-bulkhead)
- [Q11. Как реализовать Bulkhead через Resilience4j?](#q11-как-реализовать-bulkhead-через-resilience4j)
- [Q12. Как ограничить конкурентность через flatMap concurrency?](#q12-как-ограничить-конкурентность-через-flatmap-concurrency)

**Scatter-Gather**
- [Q13. Что такое паттерн Scatter-Gather?](#q13-что-такое-паттерн-scatter-gather)
- [Q14. Как реализовать Scatter-Gather через Mono.zip?](#q14-как-реализовать-scatter-gather-через-monozip)
- [Q15. Как обработать частичные отказы в Scatter-Gather?](#q15-как-обработать-частичные-отказы-в-scatter-gather)

**Reactive Saga**
- [Q16. Что такое Saga Pattern и при чём тут реактивность?](#q16-что-такое-saga-pattern-и-при-чём-тут-реактивность)
- [Q17. Как реализовать хореографическую сагу через события?](#q17-как-реализовать-хореографическую-сагу-через-события)
- [Q18. Как реализовать компенсирующую транзакцию в реактивной саге?](#q18-как-реализовать-компенсирующую-транзакцию-в-реактивной-саге)

**Backpressure стратегии**
- [Q19. Какие стратегии backpressure есть в Project Reactor?](#q19-какие-стратегии-backpressure-есть-в-project-reactor)
- [Q20. Что делает onBackpressureBuffer?](#q20-что-делает-onbackpressurebuffer)
- [Q21. Что делает onBackpressureDrop и когда его использовать?](#q21-что-делает-onbackpressuredrop-и-когда-его-использовать)

**Паттерны компоновки**
- [Q22. Что такое паттерн Cache-Aside в реактивном контексте?](#q22-что-такое-паттерн-cache-aside-в-реактивном-контексте)
- [Q23. Как реализовать паттерн Fallback Chain?](#q23-как-реализовать-паттерн-fallback-chain)
- [Q24. Как реализовать паттерн Hedging (дублирующие запросы)?](#q24-как-реализовать-паттерн-hedging-дублирующие-запросы)
- [Q25. Что такое паттерн Request Coalescing?](#q25-что-такое-паттерн-request-coalescing)
- [Q26. Как реализовать паттерн Debounce/Throttle в Reactor?](#q26-как-реализовать-паттерн-debouncethrottle-в-reactor)

---

## Q1. Что такое Circuit Breaker и зачем он нужен в реактивной системе?

```text
Клиент вызывает inventory по неблокирующему HTTP. Зависимость массово завершает вызовы по
таймауту. При этом пул соединений исчерпывается. Что делать с новыми вызовами после серии
отказов и как проверить, что зависимость восстановилась?
```

Circuit Breaker решает, допускать ли новый вызов к зависимости, по недавним исходам. Пока цепь разомкнута, новые вызовы отклоняются быстро. Ограниченные пробные вызовы позволяют оценить восстановление. Как у электрического предохранителя, разрыв цепи останавливает дальнейшие вызовы.

Пока идёт неблокирующее ожидание ответа, соединения, память и слоты остаются занятыми, хотя отдельный поток каждому вызову не нужен. Breaker не отменяет их при открытии. Таймаут ограничивает ожидание отдельной операции, а Bulkhead ограничивает число активных обращений. Блокирующий код на event loop способен задержать другие цепочки независимо от состояния breaker. [Resilience4j CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker)

## Q2. Какие состояния есть у Circuit Breaker?

```text
Resilience4j 2.3.0. Окно и минимум наблюдений: 10 вызовов, порог ошибок 50%. Учитываются
только успехи и ошибки, порог медленных вызовов не достигнут. OPEN: 30 с, переход по таймеру
выключен. Пробных вызовов: 3. Из первых 10 вызовов 5 дали ошибку. Новый вызов приходит на 20-й
секунде, следующий на 31-й. Две из трёх разрешённых проб успешны. Как меняется состояние?
```

Три обычных состояния Resilience4j:

- **CLOSED.** Пропускает вызовы и обновляет скользящее окно. Когда набран минимум наблюдений, доля ошибок или медленных вызовов на пороге либо выше него переводит breaker в OPEN.
- **OPEN.** Отказывает новым вызовам с `CallNotPermittedException`. При выключенном автоматическом переходе первый запрос после периода ожидания инициирует переход в HALF_OPEN и может стать пробным.
- **HALF_OPEN.** Допускает настроенное число проб. После оценки исходов закрывает цепь, если оба показателя ниже порогов. Иначе снова открывает её. Дополнительный предел ожидания в HALF_OPEN может прервать затянувшуюся проверку.

В сценарии `5/10 = 50%`, порог достигнут. На 20-й секунде вызов отклонён, на 31-й допускается первая проба. После трёх проб с одной ошибкой доля `1/3` ниже порога, breaker закрывается. Специальные состояния Resilience4j: `METRICS_ONLY`, `DISABLED` и `FORCED_OPEN`. [Состояния и параметры](https://resilience4j.readme.io/docs/circuitbreaker)

## Q3. Как интегрировать Resilience4j Circuit Breaker с Project Reactor?

```text
Reactor 3.7.18, Resilience4j 2.3.0. На весь UserService есть один breaker из
CircuitBreakerRegistry. WebClient возвращает холодный Mono, HTTP начинается при подписке. Два
клиента подписываются на один собранный publisher. Где проверять разрешение, чтобы подписки
учитывались отдельно?
```

Модуль `resilience4j-reactor` даёт оператор `CircuitBreakerOperator`, который оборачивает любой `Mono`/`Flux`. Типовая форма `transformDeferred(CircuitBreakerOperator.of(circuitBreaker))` применяет преобразование при каждой подписке. Сам оператор проверяет разрешение при подписке и при заранее выполненном `transform`. Общий экземпляр breaker учитывает обе допущенные попытки в одном окне. [Операторы resilience4j-reactor](https://resilience4j.readme.io/docs/examples-1)

Конфигурация breaker'а из примера читается так: открыться при 50% ошибок (`failureRateThreshold`) в окне из 10 вызовов (`slidingWindowSize`), держать OPEN 30 секунд (`waitDurationInOpenState`), затем в HALF_OPEN пропустить 3 пробных вызова (`permittedNumberOfCallsInHalfOpenState`).

```java
// Зависимость: io.github.resilience4j:resilience4j-reactor

@Service
public class UserService {

    private final CircuitBreaker circuitBreaker;
    private final WebClient webClient;

    public UserService(CircuitBreakerRegistry registry, WebClient webClient) {
        this.circuitBreaker = registry.circuitBreaker("userService",
                CircuitBreakerConfig.custom()
                        .failureRateThreshold(50)           // открыть при 50% ошибок
                        .waitDurationInOpenState(Duration.ofSeconds(30))
                        .minimumNumberOfCalls(10)
                        .slidingWindowSize(10)
                        .permittedNumberOfCallsInHalfOpenState(3)
                        .build());
        this.webClient = webClient;
    }

    public Mono<UserDto> findById(Long id) {
        return webClient.get()
                .uri("/users/{id}", id)
                .retrieve()
                .bodyToMono(UserDto.class)
                .transformDeferred(CircuitBreakerOperator.of(circuitBreaker));
    }
}
```

## Q4. Как настроить fallback при открытом Circuit Breaker?

```text
Resilience4j 2.3.0. Breaker находится в OPEN и ещё не допускает пробу. Требуется выдать запись
из кэша при отказе в допуске. При допущенном вызове HTTP 404 должен сохраниться как ошибка,
даже если кэш содержит запись. Как обработать два случая?
```

Отказ в разрешении приходит как `onError(CallNotPermittedException)`. Обработчик после декоратора ловит именно этот тип. HTTP 404 проходит подписчику, потому что это ошибка допущенного HTTP-вызова. Кэшовый промах в примере завершает Mono пустым, сбой кэша сигнализируется как ошибка. Если продукт требует другой исход, для него нужна отдельная ветка.

```java
public Mono<UserDto> findById(Long id) {
    return webClient.get()
            .uri("/users/{id}", id)
            .retrieve()
            .bodyToMono(UserDto.class)
            .transformDeferred(CircuitBreakerOperator.of(circuitBreaker))
            .onErrorResume(CallNotPermittedException.class,
                    ex -> redisTemplate.opsForValue().get("user:" + id));
}
```

## Q5. Как реализовать retry с экспоненциальным backoff?

```text
Reactor 3.7.18. Холодное идемпотентное чтение может временно сбоить. Бюджет: до трёх повторов
после первого вызова. До добавления случайного разброса нужны интервалы 500 мс, 1 с и 2 с,
задержка ограничена 5 с. Клиенты могли получить ошибку одновременно. Как задать интервалы и
избежать синхронных повторов?
```

Через `retryWhen(Retry.backoff(...))` – встроенную в Reactor 3.7.18 спецификацию повторов. Экспоненциальный backoff означает, что базовая задержка растёт по экспоненте (500 мс, 1 с, 2 с) – так не добивают восстанавливающийся сервис частыми повторами.

При массовых сбоях к backoff добавляют **jitter** (случайный разброс задержки). Без него все клиенты, упавшие в одну секунду, повторят запрос синхронно и создадут «thundering herd» – волну одновременной нагрузки. Jitter размазывает повторы во времени.

```java
Mono<OrderDto> orderWithRetry = Mono.defer(() -> orderService.findById(id))
        .retryWhen(Retry.backoff(3, Duration.ofMillis(500))
                .maxBackoff(Duration.ofSeconds(5))
                .jitter(0.5)  // разброс для снижения синхронности
                .doBeforeRetry(signal ->
                        log.warn("Retry attempt {}: {}",
                                signal.totalRetries() + 1,
                                signal.failure().getMessage())));
```

**Параметры:**
- `3` – максимум повторов после первой неудачи (то есть всего до 4 попыток)
- `Duration.ofMillis(500)` – начальная задержка перед первым повтором, дальше удваивается
- `maxBackoff` – потолок задержки, чтобы экспонента не разрасталась до минут
- `jitter(0.5)` – коэффициент разброса. Эффективный интервал остаётся в пределах min/max backoff. Ряд 500 мс, 1 с, 2 с получается при `jitter(0)`

Повтор создаёт новую подписку. Для записи нужен контракт идемпотентности: при таймауте результат первой попытки может быть неизвестен. [Reactor RetryBackoffSpec](https://projectreactor.io/docs/core/3.7.18/api/reactor/util/retry/RetryBackoffSpec.html)

## Q6. Чем retryWhen отличается от retry?

```text
Reactor 3.7.18. Холодный Mono заново делает HTTP-вызов при каждой подписке. Для 503 нужны до
трёх повторов с интервалом 2 с, для ошибки проверки входа повтор запрещён. Достаточно ли
задать только число повторов?
```

Оба оператора повторно подписываются на источник после ошибки. `retry(n)` ограничивает число повторов, `retryWhen(Retry)` использует правила стратегии.

- `retry(n)` – повторяет N раз немедленно, без паузы, на **любую** ошибку. В продакшене опасен: при недоступном сервисе он мгновенно выстрелит N запросов подряд и только усилит нагрузку на падающую зависимость.
- `retryWhen(Retry)` – принимает спецификацию, где можно задать задержку и backoff, фильтр по типу ошибки (повторять только transient-сбои), jitter и callback'и. Это рабочий вариант для прода.

```java
// retry – простое повторение (не рекомендуется для продакшена)
request.retry(3);

// retryWhen – полный контроль
request.retryWhen(
    Retry.fixedDelay(3, Duration.ofSeconds(2))
         .filter(ex -> ex instanceof ServiceUnavailableException)
         .onRetryExhaustedThrow((spec, signal) ->
             new MaxRetriesExceededException(signal.failure()))
);
```

У пользовательского companion в `Retry.from` очередной элемент запускает повтор, ошибка завершает цепочку ошибкой, а пустое завершение companion подавляет последнюю ошибку. Для `Flux` уже переданные значения при новой подписке могут появиться ещё раз.

## Q7. Как ограничить retry по типу исключения?

```text
Reactor 3.7.18. Чтение идемпотентно. Стратегия получает нормализованные
SocketTimeoutException, ServiceUnavailableException (HTTP 503) или ValidationException. Первые
две ошибки допускают повтор, третья запрещает. Где выразить это правило, сохранив счётчик и
задержки повторов?
```

Через `.filter(predicate)` на `RetrySpec` или `RetryBackoffSpec` – повтор срабатывает, только если предикат вернул `true`.

Это важная гигиена retry: повторять имеет смысл лишь **transient-ошибки**, которые могут исчезнуть сами (таймауты, временная недоступность, 503). Повторять детерминированные ошибки бессмысленно и вредно – `ValidationException` или 4xx (неверный запрос) при повторе провалятся точно так же, только зря потратят попытки и нагрузят сервис.

```java
flux.retryWhen(
    Retry.backoff(3, Duration.ofSeconds(1))
         .filter(ex ->
             ex instanceof SocketTimeoutException ||
             ex instanceof ServiceUnavailableException
             // НЕ повторять при ValidationException, 4xx и т.д.
         )
);
```

Фильтр работает по реальному исключению, полученному от источника. Если клиент оборачивает сетевой сбой, проверяйте документированную оболочку или заранее преобразуйте её в доменное исключение.

## Q8. Как задать таймаут на реактивную операцию?

```text
Reactor 3.7.18. Холодный Mono стартует в t=0. Если к t=3 с источник продолжает молчать, нужен
запасной Mono. В первом прогоне источник молчит до t=4 с, во втором завершается пустым в t=1
с. Что произойдёт в обоих прогонах?
```

Оператор `.timeout(Duration)`. Для `Mono` отсчёт идёт с подписки, пока источник не выдаст значение или не завершится. Ошибка или пустое завершение до таймера проходят как есть. Для `Flux` перегрузка с `Duration` ограничивает паузу до первого элемента и между элементами. При срабатывании оператор отменяет подписку на источник и выдаёт `TimeoutException` или подписывается на запасной источник. Отмена не подтверждает остановку работы на удалённом сервере.

Дальше с таймаутом обычно делают одно из двух:
- **Переименовать ошибку** через `onErrorMap` – обернуть низкоуровневый `TimeoutException` в доменное исключение с понятным сообщением.
- **Подставить fallback** – у `timeout` есть перегрузка с запасным `Mono`, который отдаётся вместо ошибки при срабатывании дедлайна.

```java
Mono<UserDto> userWithTimeout = userService.findById(id)
        .timeout(Duration.ofSeconds(3))
        .onErrorMap(TimeoutException.class,
                ex -> new ServiceTimeoutException("User service timeout after 3s", ex));

// timeout с fallback
Mono<UserDto> withFallback = userService.findById(id)
        .timeout(Duration.ofSeconds(3),
                 Mono.just(UserDto.unknown(id)));  // fallback при таймауте
```

В первом прогоне запасной источник стартует в t=3 с, при пустом завершении в t=1 с он не запускается. Для `Mono` таймаут перед `retryWhen` действует на отдельную попытку, а таймаут после него покрывает попытки вместе с паузами.

## Q9. Чем timeout() отличается от delaySubscription()?

```java
// Reactor 3.7.18. Каждый прогон подписывается отдельно в t=0.
import java.time.Duration;
import reactor.core.publisher.Mono;

Mono<String> source = Mono.delay(Duration.ofSeconds(4)).thenReturn("OK");
Mono<String> a = source.timeout(Duration.ofSeconds(3));
Mono<String> b = source.delaySubscription(Duration.ofSeconds(3));
// Когда в каждом прогоне начнётся подписка на source и какой будет сигнал?
```

Это операторы про разные концы жизненного цикла подписки, и путать их легко по названию.

- `timeout(Duration)` – **дедлайн**. Подписка уже идёт; если результат не пришёл за время `T`, операция отменяется с ошибкой. Контролирует, как долго мы ждём ответа.
- `delaySubscription(Duration)` – **ленивый старт**. Откладывает сам момент подписки на время `T`: запрос не уйдёт раньше, чем пройдёт `T`. Контролирует, когда мы начинаем.

То есть один ограничивает ожидание сверху, другой сдвигает старт вперёд. В паттерне Hedging (Q24) `delaySubscription` как раз используют, чтобы запасной запрос стартовал чуть позже основного.

```java
// timeout – установить дедлайн
Mono<String> response = externalService.call()
        .timeout(Duration.ofSeconds(5)); // отменить если не ответил за 5 сек

// delaySubscription – ленивый старт (например, после прогрева)
Mono<String> delayed = externalService.call()
        .delaySubscription(Duration.ofSeconds(2)); // подождать 2 сек перед первым запросом
```

В сценарии `timeout` подписывается на источник в t=0 и в t=3 с выдаёт ошибку. `delaySubscription` подписывается в t=3 с и выдаёт строку в t=7 с. Если вызов уже начался при сборке publisher, задержка подписки его не отложит.

## Q10. Что такое паттерн Bulkhead?

```text
Два неблокирующих клиента делят ресурсы процесса. Медленный каталог накопил 90 активных
вызовов, хотя ему можно выделить только 10. Запросы к оплате должны сохранить собственную
квоту. Как ограничить одновременную работу каталога во всех подписках?
```

`Bulkhead` (буквально «переборка») – ограничение числа одновременных вызовов к ресурсу, чтобы один деградирующий сервис не съел все ресурсы системы и не утянул за собой остальных.

**Аналогия – откуда название.** В корпусе корабля делают водонепроницаемые переборки: пробоина затапливает один отсек, но не весь трюм. Так же и здесь: «отсек» каждого сервиса ограничен квотой вызовов, и его захлёбывание не топит всю систему.

**Два вида реализации:**
- **Semaphore-based** – счётчик-семафор ограничивает число конкурентных вызовов. При нулевом времени ожидания запрос сверх квоты сразу получает отказ. Положительное время ожидания семафора Resilience4j может блокировать вызывающий поток.
- **Thread pool-based** – каждому сервису выдаётся отдельный пул потоков, и его исчерпание изолирует проблему внутри этого пула.

**Применимость в реактивном мире.** Thread pool bulkhead тут менее уместен: реактивный код по природе не привязывает вызов к выделенному потоку. Общий `SemaphoreBulkhead` защищает квоту по зависимости (Q11). `flatMap` ограничивает внутренние подписки одной цепочки (Q12). Полная изоляция ресурсов требует согласовать лимиты с пулами соединений, очередями и таймаутами. [Resilience4j Bulkhead](https://resilience4j.readme.io/docs/bulkhead)

## Q11. Как реализовать Bulkhead через Resilience4j?

```text
Reactor 3.7.18, Resilience4j 2.3.0. Все подписки к HTTP-клиенту делят квоту из 10 вызовов.
Десять Mono уже выполняются. Одиннадцатый должен получить ошибку сразу, без ожидания на event
loop. Двенадцатый приходит после отмены одной из допущенных подписок. Как обеспечить такое
поведение?
```

Через `BulkheadOperator`, который вешают на цепочку тем же `transformDeferred`, что и Circuit Breaker. Семафорный bulkhead держит счётчик активных вызовов: `maxConcurrentCalls(10)` пропускает максимум 10 параллельно, а `maxWaitDuration(Duration.ZERO)` означает «не ждать освобождения слота – сразу отказать».

При переполнении bulkhead бросает `BulkheadFullException`. Оператор передаёт её как сигнал ошибки без подписки на HTTP-источник. При завершении или отмене допущенной подписки слот освобождается, поэтому в сценарии двенадцатый вызов может пройти. Удалённая сторона при отмене может ещё выполнять работу.

```java
@Service
public class ExternalApiService {

    private final Bulkhead bulkhead;
    private final WebClient webClient;

    public ExternalApiService(BulkheadRegistry registry, WebClient webClient) {
        this.bulkhead = registry.bulkhead("externalApi",
                BulkheadConfig.custom()
                        .maxConcurrentCalls(10)       // максимум 10 параллельных вызовов
                        .maxWaitDuration(Duration.ZERO) // не ждать, сразу отказать
                        .build());
        this.webClient = webClient;
    }

    public Mono<ApiResponse> callApi(String request) {
        return webClient.post()
                .uri("/api/process")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ApiResponse.class)
                .transformDeferred(BulkheadOperator.of(bulkhead))
                .onErrorMap(BulkheadFullException.class,
                        ex -> new ServiceOverloadedException("Too many requests"));
    }
}
```

## Q12. Как ограничить конкурентность через flatMap concurrency?

```text
Reactor 3.7.18. Flux выдаёт 12 идентификаторов. На каждый приходится холодный Mono с одним
удалённым вызовом. Можно держать до пяти вызовов на подписку, порядок результатов не важен.
Какой предел получится для двух одновременных подписок?
```

Вторым аргументом `flatMap(mapper, concurrency)`. Этот параметр ограничивает активные внутренние подписки и влияет на первоначальный запрос upstream. В Reactor 3.7.18 перегрузка без явной конкурентности использует `Queues.SMALL_BUFFER_SIZE`: обычно 256, настраивается свойством `reactor.bufferSize.small`. При двух внешних подписках с `concurrency=5` возможно до десяти активных Mono всего.

Выбор оператора зависит от порядка выдачи и единицы работы:
- `flatMap(mapper, N)` – результаты внутренних источников могут перемешиваться.
- `flatMapSequential(mapper, N)` – та же конкурентность, но результаты отдаются в исходном порядке.
- `buffer(M).flatMap(..., N)` – обрабатывать батчами по `M` элементов, не больше `N` батчей разом.

```java
// Обработать список ID, максимум 5 параллельных вызовов
Flux<UserDto> users = Flux.fromIterable(ids)
        .flatMap(id -> userService.findById(id), 5); // concurrency = 5

// Аналогично с flatMapSequential (сохраняет порядок)
Flux<UserDto> orderedUsers = Flux.fromIterable(ids)
        .flatMapSequential(id -> userService.findById(id), 5);

// Обработка батчей
Flux<Void> processed = Flux.fromIterable(events)
        .buffer(100)   // батчи по 100
        .flatMap(batch -> processor.processBatch(batch), 3); // 3 батча параллельно
```

[Значение SMALL_BUFFER_SIZE в Reactor 3.7.18](https://github.com/reactor/reactor-core/blob/v3.7.18/reactor-core/src/main/java/reactor/util/concurrent/Queues.java#L82-L86)

## Q13. Что такое паттерн Scatter-Gather?

```text
Три независимых неблокирующих источника нужны для одного ответа: профиль (40 мс), заказы (120
мс) и отзывы (80 мс). Время дано от запуска каждого вызова. Все ответы успешны, стоимость
сборки мала. Как организовать вызовы и чему близка общая задержка?
```

`Scatter-Gather` – разослать запрос нескольким получателям параллельно (`scatter`) и собрать их ответы в один результат (`gather`). При независимом асинхронном запуске и ожидании всех веток задержка близка к максимуму. Здесь это около 120 мс плюс сборка, при последовательном запуске получилось бы около 240 мс. Лимит конкурентности или общий дедлайн может изменить результат.

**Сценарии применения:**
- **Сборка составного ответа** – одновременно дёрнуть несколько микросервисов и склеить из них один DTO (профиль = пользователь + заказы + отзывы).
- **Fan-out в поиске** – разослать запрос по разным индексам/шардам и слить результаты.
- **Сравнение источников** – собрать котировки от нескольких провайдеров и выбрать лучшую.

В Reactor для фиксированного набора источников это `Mono.zip` (Q14), а граничный вопрос – что делать, если один источник упал (Q15).

## Q14. Как реализовать Scatter-Gather через Mono.zip?

```text
Reactor 3.7.18. Для профиля нужны по одному значению из трёх холодных Mono. В штатном случае
User, Orders и Reviews приходят через 40, 120 и 80 мс после подписки. В отдельном прогоне User
синхронно завершается пустым. Как собрать DTO и какой сигнал получит подписчик во втором
прогоне?
```

`Mono.zip(a, b, c)` ждёт по значению из каждой ветки и собирает `Tuple` в порядке аргументов. `.map` превращает кортеж в DTO. Независимые неблокирующие вызовы могут перекрываться, сам `zip` не выделяет потоки. Ошибка или пустое завершение прерывает сборку, остальные активные ветки отменяются. При синхронном пустом результате нельзя полагаться на то, что все вложенные источники успели подписаться. Если отсутствие значения надо агрегировать, передавайте его как значение через `singleOptional()`.

Два варианта под разные задачи:
- **Фиксированный набор источников** – перечислить их в `Mono.zip(...)` и разобрать `Tuple` по `getT1()/getT2()/...`.
- **Переменное число источников** – собрать `List<Mono<...>>` и передать в `Mono.zip(list, combinator)`. Здесь удобен `Mono.zipDelayError`: он дожидается остальных веток и затем сигнализирует ошибку. Если ошибок нет, но ветка пуста, общий результат пуст. Частичный DTO оператор сам не соберёт.

```java
// Три независимых неблокирующих вызова для одного профиля
public Mono<UserProfileDto> getUserProfile(Long userId) {
    Mono<UserDto> user = userService.findById(userId);
    Mono<List<OrderDto>> orders = orderService.findByUserId(userId)
            .collectList();
    Mono<List<ReviewDto>> reviews = reviewService.findByUserId(userId)
            .collectList();

    return Mono.zip(user, orders, reviews)
            .map(tuple -> UserProfileDto.builder()
                    .user(tuple.getT1())
                    .orders(tuple.getT2())
                    .reviews(tuple.getT3())
                    .build());
}

// Для переменного числа источников – Mono.zipDelayError
public Mono<AggregatedPriceDto> getPrices(String sku) {
    List<Mono<PriceDto>> priceSources = priceProviders.stream()
            .map(provider -> provider.getPrice(sku))
            .toList();

    return Mono.zipDelayError(priceSources, prices ->
            Arrays.stream(prices)
                  .map(p -> (PriceDto) p)
                  .min(Comparator.comparing(PriceDto::amount))
                  .orElseThrow());
}
```

## Q15. Как обработать частичные отказы в Scatter-Gather?

```text
Reactor 3.7.18. Профиль обязателен, заказы и подписка необязательны. При недоступности заказов
ответ должен содержать пустой список. Сервис подписки может завершиться без значения, при этом
профиль всё равно нужен. Ошибка обязательного источника должна остаться ошибкой всего запроса.
```

Чтобы собрать DTO, `Mono.zip` требует значение от каждой ветки. Ошибка любой ветки останавливает сборку. Пустое завершение также оставит подписчика без DTO. Часто это неоправданно: профиль можно показать и без блока заказов.

Решение – навесить `.onErrorResume` на **каждый необязательный источник по отдельности**, ещё до того как он попадёт в `zip`. Тогда сбой такого источника превращается в безопасное значение по умолчанию (пустой список, `Optional.empty()`), и `zip` спокойно собирает итог. Обязательные источники (например, сам пользователь) fallback'ом не оборачивают – если упал он, провалиться должен весь запрос.

**Эмпирическое правило:** разделите источники на критичные и опциональные. Критичные пусть роняют zip, опциональным дайте дефолт.

```java
public Mono<UserProfileDto> getUserProfileWithFallbacks(Long userId) {
    Mono<UserDto> user = userService.findById(userId); // обязательно

    Mono<List<OrderDto>> orders = orderService.findByUserId(userId)
            .collectList()
            .onErrorResume(ServiceUnavailableException.class, ex -> {
                log.warn("Orders service failed", ex);
                return Mono.just(List.of()); // пустой список как fallback
            });

    Mono<Optional<SubscriptionDto>> subscription = subscriptionService
            .findByUserId(userId)
            .singleOptional()
            .onErrorReturn(ServiceUnavailableException.class, Optional.empty());

    return Mono.zip(user, orders, subscription)
            .map(tuple -> UserProfileDto.builder()
                    .user(tuple.getT1())
                    .orders(tuple.getT2())
                    .subscription(tuple.getT3().orElse(null))
                    .build());
}
```

При `collectList()` отсутствие заказов уже превращается в пустой список. У подписки эту роль играет `singleOptional()`. Если клиенту важно отличить отсутствие данных от деградации, передайте статус ветки вместе с её значением.

## Q16. Что такое Saga Pattern и при чём тут реактивность?

```text
Заказ, склад и платёж используют отдельные базы. Заказ уже сохранён, склад подтвердил резерв,
платёж окончательно отклонён. Откат одной общей транзакцией недоступен. Как согласовать итог,
если процесс может перезапуститься до освобождения резерва?
```

Saga разбивает бизнес-операцию на локальные транзакции. После окончательного отказа следующим действием могут стать компенсации уже подтверждённых шагов. В заказе закрывают резерв и отменяют заказ. Если оплата состоялась, возврат денег был бы новой операцией с собственным результатом. Уведомление уже нельзя отозвать, его можно отправлять после подтверждения заказа.

Локальные результаты видны по мере выполнения. Согласованность достигается после успешного завершения прямых шагов либо зарегистрированных компенсаций. Их порядок зависит от бизнес-зависимостей. `flatMap` и `onErrorResume` помогают связать локальные асинхронные операции, но сами не сохраняют прогресс при падении процесса. Для восстановления нужна долговечная запись шагов, повторов и исходов. [Saga orchestration](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/saga-orchestration.html)

## Q17. Как реализовать хореографическую сагу через события?

```text
Три сервиса с отдельными хранилищами: заказ, склад и платёж. Обмен только через брокер с
возможной повторной доставкой. Заказ создан, резерв подтверждён, платёж отклонён. Как
участники доводят операцию до согласованного состояния без центрального компонента, который
вызывает все шаги?
```

У саги два стиля координации, и важно их различать:

- **Хореография** – единого дирижёра нет. Каждый сервис подписан на события и в ответ публикует свои. Связность низкая, но общий ход саги «размазан» по сервисам, и его сложно отследить.
- **Оркестрация** – есть центральный оркестратор, который явно вызывает шаги по порядку и сам разруливает компенсацию. Поток саги виден в одном месте.

**Хореографическая реализация – пошагово.** Шиной служит брокер событий (Kafka или RabbitMQ), каждый сервис соблюдает контракт событий, которые принимает и публикует:

1. `OrderService` создаёт заказ в статусе `PENDING` и публикует событие `OrderCreated`.
2. `StockService` подписан на `OrderCreated`: пытается зарезервировать склад и публикует `StockReserved` (успех) или `StockRejected` (отказ).
3. `PaymentService` подписан на `StockReserved`: проводит оплату и публикует `PaymentCompleted` или `PaymentFailed`.
4. `OrderService` подписан на исходы: по `PaymentCompleted` переводит заказ в `CONFIRMED`, по `StockRejected` или `PaymentFailed` – в `CANCELLED`.

`StockService` реагирует на `PaymentFailed` и снимает резерв. Чтобы состояние `CANCELLED` означало, что резерв уже снят, `OrderService` сначала переходит в `CANCELLING`, а окончательный статус устанавливает по `StockReleased`. Если склад отклонил резерв изначально, освобождать нечего. Компенсацию определяет подтверждённый эффект, поэтому число обратных шагов может отличаться от числа прямых.

Сервис фиксирует изменение состояния и запись outbox одной локальной транзакцией. Повтор доставки события допускается, поэтому обработчик проверяет устойчивый идентификатор события или перехода и применяет эффект идемпотентно. Подтверждение входного события дают после долговечной записи результата. Идентификатор саги связывает события в диагностике. Если обработчик вызывает внешний платёжный API, уникальная строка в локальной БД не устраняет окно между оплатой и фиксацией её результата: нужен ключ идемпотентности на стороне API и сверка исхода.

Реактивный потребитель может обрабатывать входной `Flux` и публиковать результат через outbox. Для сравнения, в оркестрации есть центральный исполнитель: он последовательно запрашивает создание заказа, резерв и оплату, а при подтверждённом отказе направляет команды освобождения и отмены. [Saga choreography](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/saga-choreography.html) · [Transactional outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html)

## Q18. Как реализовать компенсирующую транзакцию в реактивной саге?

```text
Создание заказа и резерв подтверждены. Попытка оплаты завершилась окончательным отказом, а
первый запрос на освобождение резерва получил таймаут с неизвестным результатом. Как сохранить
первопричину и довести компенсацию до конца после перезапуска?
```

Компенсируйте только подтверждённые эффекты. В сценарии отказ оплаты окончательный, поэтому требуется освободить резерв и отменить заказ. Таймаут освобождения сам по себе оставляет исход неизвестным. Проверьте состояние резерва или повторите освобождение с тем же ключом, если склад обеспечивает идемпотентность эффекта. Повторы ограничивают по бюджету, нерешённый случай эскалируют.

Обработчик сначала сохраняет причину отказа, идентификатор резерва и требуемые компенсации в долговечном состоянии. Исполнитель читает это состояние, освобождает резерв и отмечает подтверждённый результат. Если ответ потерян или процесс упал до отметки, после перезапуска тот же ключ защищает от повторного эффекта. Ошибка компенсации дополняет диагноз, а состояние саги остаётся незавершённым до подтверждения результата.

Схематичный фрагмент обработки уже подтверждённого отказа. `scheduleCompensation` записывает причину и команду освобождения одной локальной транзакцией, исполнитель выполняет её отдельно.

```java
Mono<OrderResult> handlePaymentDecline(Order order, PaymentDeclined cause) {
    return sagaStore.scheduleCompensation(
            order.id(), order.reservationId(), cause.getMessage())
            .then(Mono.error(cause));
}
```

Если запись команды сама упала, обработчик сигнализирует сбой сохранения и оставляет входное сообщение доступным для повтора. Один `onErrorResume` с логированием ошибки освобождения удобен для диагностики, но не гарантирует возобновление работы. [Saga orchestration](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/saga-orchestration.html)

## Q19. Какие стратегии backpressure есть в Project Reactor?

```text
Reactor 3.7.18. Подписчик пока не запросил элементы, адаптер событий получил значения 1, 2, 3.
Сравните требования: нужны все элементы, допустима потеря, нужен свежий снимок, перегрузку
нужно сигнализировать. Что меняется, если источник умеет соблюдать спрос?
```

В Reactive Streams подписчик объявляет спрос через `request(n)`. Источник может выдать меньше элементов и завершиться, но выдавать downstream больше запрошенного нельзя. Горячий или холодный жизненный цикл источника и умение замедлить производителя описывают разные свойства. Например, `Flux.interval` запускает отдельный таймер на подписку и при тике без спроса выдаёт ошибку переполнения. Адаптер внешних событий может получать вход независимо от спроса и должен сам выбрать политику передачи.

`limitRate(n)` дробит запросы upstream, а `onBackpressure*` запрашивают у upstream неограниченно и применяют политику на границе с downstream. Они помогают обработать дефицит спроса, но не заставляют внешний источник снизить скорость.

| Политика | Оператор | Результат при нулевом спросе |
|---|---|---|
| Копить | `onBackpressureBuffer(maxSize)` | Значения ждут в очереди, при переполнении нужна явная политика |
| Сбрасывать | `onBackpressureDrop()` | Пришедшее значение отбрасывается |
| Хранить последнее | `onBackpressureLatest()` | После 1, 2, 3 остаётся 3 |
| Сигнализировать перегрузку | `onBackpressureError()` | Переполнение завершает поток ошибкой |

Если недопустимы потери при длительной перегрузке, ограничьте приём на стороне источника или используйте долговечную очередь с понятной границей приёма. [Reactor Flux](https://projectreactor.io/docs/core/3.7.18/api/reactor/core/publisher/Flux.html)

## Q20. Что делает onBackpressureBuffer?

```text
Reactor 3.7.18. Downstream ещё ничего не запросил. Приходят 10, 11 и 12 в указанном порядке.
Буфер вмещает два элемента. Затем downstream запрашивает два. Какие значения останутся при
разных политиках переполнения?
```

Складывает в очередь элементы, которые producer выдал быстрее, чем consumer их забирает, – consumer разгребает их в своём темпе. При коротком всплеске буфер позволяет переждать нехватку спроса, если всплеск укладывается в его ёмкость.

Главная опасность – **неограниченный буфер**: если producer стабильно быстрее consumer, очередь растёт без предела и может привести к `OutOfMemoryError`. Поэтому в проде задают границу и поведение при её достижении:
- `onBackpressureBuffer(maxSize)` – ограничить размер очереди.
- callback на сброшенный элемент – для учёта потерь.
- `BufferOverflowStrategy` – что делать при полном буфере: `DROP_OLDEST` (выкинуть самый старый), `DROP_LATEST` (отбросить новое значение, не меняя очередь) или `ERROR`.

```java
Flux.interval(Duration.ofMillis(1))    // очень быстрый producer
        .onBackpressureBuffer(1000,         // буфер на 1000 элементов
                dropped -> log.warn("Dropped: {}", dropped),  // callback при переполнении
                BufferOverflowStrategy.DROP_OLDEST)           // стратегия при полном буфере
        .flatMap(i -> processSlowly(i), 1) // медленный consumer
        .subscribe();
```

В сценарии `DROP_OLDEST` отдаст `11, 12`, а `DROP_LATEST` отдаст `10, 11`. В перегрузке с явным `BufferOverflowStrategy.ERROR` вход отменяется при переполнении, накопленные `10, 11` выдаются по спросу, затем приходит ошибка. Оператор запрашивает upstream неограниченно, граница размера относится к его очереди. [Реализация Reactor 3.7.18](https://github.com/reactor/reactor-core/blob/v3.7.18/reactor-core/src/main/java/reactor/core/publisher/FluxOnBackpressureBufferStrategy.java)

## Q21. Что делает onBackpressureDrop и когда его использовать?

```text
Reactor 3.7.18. Downstream пока не запросил ничего; приходят замеры 7, 8, 9. Затем downstream
запрашивает один элемент, до следующего замера источник молчит. Потеря отдельных замеров
допустима. Что получит подписчик при сбросе и при хранении последнего значения?
```

`onBackpressureDrop()` просто выбрасывает элементы, пришедшие в момент нулевого спроса. Сам оператор не накапливает очередь, хотя другие звенья цепочки могут буферизовать. Это противоположность `onBackpressureBuffer`: там данные берегут ценой памяти, здесь экономят память ценой данных.

Подходит, когда **актуальность важнее полноты** и потеря отдельных значений не ломает логику:
- **Метрики и мониторинг** – пропуск одного замера среди тысяч некритичен.
- **Live-стриминг** – буферить устаревшие кадры бессмысленно, нужны свежие.

Опциональный callback на сброшенный элемент полезен, чтобы хотя бы считать потери в метрике. Близкий родственник – `onBackpressureLatest()`: при нехватке спроса он удерживает последнее ещё не доставленное значение (идеально для котировок и датчиков, где важно только текущее состояние).

```java
Flux.interval(Duration.ofMillis(10))
        .onBackpressureDrop(dropped ->
                metrics.incrementCounter("events.dropped")) // учёт потерь
        .flatMap(i -> heavyProcessing(i), 2)
        .subscribe();

// onBackpressureLatest – хранить только последнее значение (для котировок, датчиков)
sensorFlux
        .onBackpressureLatest()
        .flatMap(reading -> store(reading), 1)
        .subscribe();
```

При нулевом спросе `drop` сбрасывает все три замера, и новый запрос сам по себе ничего не выдаст. `latest` на этот запрос отдаст `9`. Для актуального значения может быть важна именно вторая политика, а для выборки метрик подойдёт первая.

## Q22. Что такое паттерн Cache-Aside в реактивном контексте?

```text
Reactor 3.7.18. Redis GET возвращает Mono<UserDto>, на промахе он пуст. Репозиторий при
наличии пользователя возвращает одно значение. Запись в Redis имеет TTL 10 минут. У базы есть
счётчик подписок. Как вести себя при попадании, промахе и повторном чтении того же ключа?
```

`Cache-Aside` (он же `Lazy Loading`) – кэшем управляет само приложение, а не библиотека прозрачно за кулисами. Логика всегда одна и та же из трёх шагов: проверить кэш → при промахе загрузить из источника → положить загруженное в кэш на будущее. Данные попадают в кэш лениво, по первому запросу.

В реактивном коде эти три шага складываются в естественную цепочку: `get(key)` отдаёт `Mono`, пустой результат подхватывает `switchIfEmpty` (это и есть промах кэша), внутри которого идёт загрузка из БД и запись обратно через `flatMap(... .thenReturn(value))`.

**Подводный камень:** при cache-miss под высокой нагрузкой сотни запросов одновременно промахнутся и одновременно ударят в БД (cache stampede). Смягчают это паттерном Request Coalescing (Q25).

```java
@Service
public class CachedUserService {

    private final ReactiveRedisTemplate<String, UserDto> redis;
    private final UserRepository userRepository;

    public Mono<UserDto> findById(Long id) {
        String key = "user:" + id;
        return redis.opsForValue().get(key)      // 1. Проверить кэш
                .switchIfEmpty(
                    Mono.defer(() -> userRepository.findById(id)) // загрузить при промахе
                        .flatMap(user ->
                            redis.opsForValue()
                                .set(key, user, Duration.ofMinutes(10)) // 3. Сохранить в кэш
                                .thenReturn(user)
                        )
                );
    }
}
```

В штатном сценарии попадание не подписывается на БД. Промах запускает одно чтение, при наличии строки заполняет Redis, а повторный запрос до истечения TTL получает это значение. Пустой результат БД сохраняется пустым. В показанной цепочке ошибка GET или SET завершает запрос ошибкой. Если кэш вспомогательный, отдельно определите обработку отказа и проверку результата записи. Cache-aside сам по себе не гарантирует согласованность с изменяемой БД. [Azure Architecture Center](https://learn.microsoft.com/en-us/azure/architecture/patterns/cache-aside)

## Q23. Как реализовать паттерн Fallback Chain?

```text
Reactor 3.7.18. Основной каталог выдаёт ServiceUnavailableException, резервный тоже
недоступен, локальный кэш завершается пустым при промахе. Только в этом случае разрешена
заглушка. Если основной каталог успешно вернул пустой результат (товара нет), этот результат
надо сохранить.
```

В этой цепочке резерв и кэш вступают только при ожидаемой ошибке доступности. Пустой результат основного или резервного каталога означает «товара нет» и остаётся пустым. Промах уже выбранного кэша означает другое: здесь допустима заглушка. Ветку `switchIfEmpty` размещают в пределах чтения кэша, чтобы она не подменяла смысл остальных пустых результатов.

```java
public Mono<ProductDto> findProduct(String sku) {
    return Mono.defer(() -> primaryCatalogService.findBySku(sku))
            .onErrorResume(ServiceUnavailableException.class,
                    ex -> secondaryCatalogService.findBySku(sku))
            .onErrorResume(ServiceUnavailableException.class,
                    ex -> localCacheService.findBySku(sku)
                            .switchIfEmpty(Mono.fromSupplier(
                                    () -> ProductDto.placeholder(sku))));
}
```

В первом прогоне выполняются оба каталога, затем кэш, затем создаётся заглушка. При успешном пустом результате основного каталога остальные источники не запускаются. Неожиданные ошибки и ошибка самого кэша проходят вниз. Если нужно ограничить общее время fallback chain, задайте таймаут снаружи цепочки и согласуйте его с бюджетами отдельных звеньев.

## Q24. Как реализовать паттерн Hedging (дублирующие запросы)?

```text
Reactor 3.7.18. Идемпотентное чтение. Основной холодный Mono в одном прогоне выдаёт ответ на
30-й мс, в другом падает на 20-й. Запасной можно запустить не раньше 50-й мс; он выдаёт
значение через 20 мс после старта. Какой результат и сколько вызовов будет в каждом прогоне?
```

`Hedging` – отправить один и тот же запрос нескольким серверам и взять первый пришедший успешный ответ. Идея в том, что медленный отдельный узел не задержит весь запрос: если основной завис, ответит другой.

Главная польза – **снижение хвостовых задержек** (p99, p999). Изменение средней и хвостовой задержки зависит от порога запуска, корреляции задержек и дополнительной нагрузки.

В Reactor это `Mono.firstWithValue(...)` – он выбирает первое значение. Ранняя ошибка или пустое завершение одной ветки не выигрывают гонку. При двух источниках без значения итогом будет `NoSuchElementException` с причинами, при молчащей ветке нужен отдельный общий дедлайн. После победы проигравшие подписки отменяются, но отправленный запрос может уже выполняться на сервере. Чтобы не удваивать нагрузку зря, запасной запрос обычно откладывают через `delaySubscription`. Если основной успел выдать значение до задержки, отправлять второй запрос не потребуется.

**Компромисс:** hedging увеличивает суммарный объём запросов к бэкенду, поэтому применять его стоит к идемпотентным чтениям и с разумной задержкой запасного запроса.

```java
public Mono<UserDto> findUserWithHedging(Long id) {
    Mono<UserDto> primary = primaryService.findById(id);
    Mono<UserDto> secondary = Mono.defer(() -> secondaryService.findById(id))
            .delaySubscription(Duration.ofMillis(50)); // запустить через 50ms если primary медленный

    return Mono.firstWithValue(primary, secondary); // взять первый успешный
}

// Mono.firstWithValue принимает и несколько источников (varargs или Iterable)
public Mono<SearchResult> hedgedSearch(String query) {
    return Mono.firstWithValue(
            searchNode1.search(query),
            searchNode2.search(query),
            searchNode3.search(query)
    );
}
```

В первом прогоне основной ответ приходит в 30 мс, запасной HTTP-вызов не стартует. Во втором ошибка в 20 мс оставляет таймер включённым: запасной стартует в 50 мс и выигрывает в 70 мс, всего два вызова. Для сравнения, `firstWithSignal` позволил бы первой ошибке завершить гонку. [Reactor Mono](https://projectreactor.io/docs/core/3.7.18/api/reactor/core/publisher/Mono.html) · [The Tail at Scale](https://research.google/pubs/the-tail-at-scale/)

## Q25. Что такое паттерн Request Coalescing?

```text
Reactor 3.7.18. В одном процессе A и B одновременно читают один ключ после промаха кэша. A
отписывается, пока чтение из БД ещё идёт. C приходит после отмены A, но до ответа БД.
Требуется один вызов БД для всех троих. Запрос после завершения может запустить новое чтение.
```

Request Coalescing объединяет пересекающиеся запросы с одним ключом на время работы. Все ожидающие разделяют значение, пустое завершение или ошибку одной операции. Для примера ключ состоит из ID только при одинаковом контексте доступа и одинаковом представлении данных для всех подписчиков. Иначе включите в ключ tenant, область доступа и параметры представления.

```java
private final ConcurrentHashMap<Long, Mono<UserDto>> inFlight =
        new ConcurrentHashMap<>();

public Mono<UserDto> findById(Long id) {
    return Mono.defer(() -> inFlight.computeIfAbsent(id, key ->
            Mono.defer(() -> userRepository.findById(key))
                    .timeout(Duration.ofSeconds(2))
                    .doOnTerminate(() -> inFlight.remove(key))
                    .cache()));
}
```

Внешний `defer` ищет или создаёт запись при подписке. `cache()` запускает общую подписку один раз и не отменяет её из-за ухода отдельного клиента. Очистка стоит перед `cache()`, поэтому на отмене A не срабатывает. B и C получают исход первой работы, а после освобождения записи новый запрос может начать новое чтение. Вариант с `doFinally` после `cache()` чистил бы карту на отмене A и позволял C запустить вторую работу.

Таймаут ограничивает жизнь записи в карте, даже если БД не ответит. Пример действует внутри одного процесса и только на время активной работы. Если появится принудительная замена записи, очистку надо привязать к её конкретному экземпляру через `remove(key, entry)`. Если нужна совместная обработка промахов и заполнение кэша, включите проверку и запись кэша в разделяемую операцию. [Reactor Mono.cache](https://projectreactor.io/docs/core/3.7.18/api/reactor/core/publisher/Mono.html#cache--)

## Q26. Как реализовать паттерн Debounce/Throttle в Reactor?

```text
Reactor 3.7.18. Подписка в t=0. События A, B и C приходят в 10, 70 и 240 мс. Поток не
завершается, спрос есть, окно 100 мс. Сравните требования: взять первое событие после открытия
ворот, взять последний элемент за каждый период и выдать событие после паузы во вводе.
```

Все три оператора прореживают слишком частый поток событий, но по разной логике – и выбор зависит от того, какой именно элемент периода вам нужен:

- `sampleTimeout(...)` – ждёт **тишины**: эмитит элемент, если companion подал сигнал до следующего значения. Успешное завершение исходного потока также может выпустить ожидающий элемент до истечения паузы. Идеален для поиска по вводу – запрос уходит, когда пользователь перестал печатать, а не на каждое нажатие. Принимает не `Duration`, а функцию-компаньон (`sampleTimeout(v -> Mono.delay(d))`) – окно тишины можно вычислять для каждого элемента своё.
- `sampleFirst(Duration)` – пропускает **первый** элемент и закрывает ворота на заданное время после него. Подходит для защиты от дабл-кликов и частых кнопок.
- `sample(Duration)` – берёт **последний** элемент за период. Хорош для метрик и котировок, где нужен свежий снимок раз в N секунд, а не каждое изменение.

Коротко: sampleTimeout – «дождаться паузы», sampleFirst – «первый в окне», sample – «последний в окне». Важный нюанс именования: привычные `debounce` и `throttleFirst` – это операторы RxJava, в Project Reactor их просто нет; соответствие имён – debounce → `sampleTimeout`, throttleFirst → `sampleFirst`.

```java
// Debounce – поиск по вводу (не запускать пока пользователь набирает)
Flux<String> searchResults = searchInput
        .sampleTimeout(q -> Mono.delay(Duration.ofMillis(300))) // подождать 300ms тишины
        .distinctUntilChanged()                   // не запрашивать тот же текст
        .switchMap(query -> searchService.search(query));

// Throttle – ограничить частоту кликов
Flux<ClickEvent> buttonClicks = clickEvents
        .sampleFirst(Duration.ofSeconds(1));      // максимум 1 клик в секунду

// Sample – взять последнее значение каждые N секунд (для метрик, котировок)
Flux<BigDecimal> sampledPrices = priceStream
        .sample(Duration.ofSeconds(5));           // снять значение каждые 5 сек
```

В сценарии `sampleFirst` выдаёт A в 10 мс и C в 240 мс. `sample` выдаёт B в 100 мс и C в 300 мс, пустой период без события не выдаёт ничего. `sampleTimeout` выдаёт B в 170 мс и C в 340 мс. В примере поиска `switchMap` отменяет предыдущую подписку при новом допущенном поисковом запросе, чтобы поздний ответ устаревшего запроса не заменил новый результат. [Reactor Flux](https://projectreactor.io/docs/core/3.7.18/api/reactor/core/publisher/Flux.html)

## See also

- [Project Reactor](project-reactor-interview.md)
- [Reactive Streams](reactive-streams-interview.md)
- [RxJava](rxjava-interview.md)
- [Spring WebFlux](../frameworks/spring/spring-webflux-interview.md)
- [Spring Framework](../frameworks/spring/spring-framework-interview.md)
- [Тестирование реактивного кода](reactive-testing-interview.md)
- [Распределённые системы](../architecture/distributed-systems-interview.md)
