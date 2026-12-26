---
title: "Вопросы на собеседовании: Spring Retry"
description: "Spring Retry для автоматического повтора операций: @Retryable, @Recover, RetryTemplate, backoff-стратегии, интеграция с транзакциями и Reactor"
tags:
  - interview
  - spring
  - spring-retry-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Retry"
  - "Spring Retry interview"
  - "Spring Retry собеседование"
prerequisites:
  - "[[spring-retry]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Spring Retry`

`Spring Retry` – библиотека автоматического повтора неудавшихся операций. Предоставляет аннотационный (`@Retryable`/`@Recover`) и программный (`RetryTemplate`) API. Основные примеры относятся к Spring Retry 2.0.12. Для подключения и тестов используется Spring Boot 3.5 / Spring Framework 6.2. Встроенный retry Spring Framework 7.0 рассматривается отдельно.

Дата последнего обновления: 2026-12-26

## Полезные ссылки

### Официальная документация

- [Spring Retry GitHub](https://github.com/spring-projects/spring-retry) – официальный репозиторий с документацией
- [Spring Retry 2.0.12 API](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/)
- [Resilience Features в Spring Framework 7.0](https://docs.spring.io/spring-framework/reference/7.0/core/resilience.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и аннотации**
- [Q1. (!) Что такое Spring Retry и для каких задач он предназначен?](#q1--что-такое-spring-retry-и-для-каких-задач-он-предназначен)
- [Q2. Как подключить Spring Retry?](#q2-как-подключить-spring-retry)
- [Q3. (!) Как работает @Retryable?](#q3--как-работает-retryable)
- [Q4. (!) Что такое @Recover и каковы требования к сигнатуре?](#q4--что-такое-recover-и-каковы-требования-к-сигнатуре)
- [Q5. Какие backoff-стратегии поддерживает Spring Retry?](#q5-какие-backoff-стратегии-поддерживает-spring-retry)

**RetryTemplate и политики**
- [Q6. Что такое RetryTemplate и когда его использовать?](#q6-что-такое-retrytemplate-и-когда-его-использовать)
- [Q7. Какие RetryPolicy реализации есть в Spring Retry?](#q7-какие-retrypolicy-реализации-есть-в-spring-retry)
- [Q8. Что такое CircuitBreakerRetryPolicy?](#q8-что-такое-circuitbreakerretrypolicy)

**Ограничения и интеграции**
- [Q9. (!) Как ведёт себя @Retryable при self-invocation?](#q9--как-ведёт-себя-retryable-при-self-invocation)
- [Q10. (!) Как правильно комбинировать @Retryable и @Transactional?](#q10--как-правильно-комбинировать-retryable-и-transactional)
- [Q11. Как @Retryable обрабатывает ошибки WebClient в Spring Retry 2.0.x и Framework 7.0?](#q11-как-retryable-обрабатывает-ошибки-webclient-в-spring-retry-20x-и-framework-70)
- [Q12. Что такое Stateful Retry и когда он нужен?](#q12-что-такое-stateful-retry-и-когда-он-нужен)

**Мониторинг и тестирование**
- [Q13. Как добавить метрики и логирование через RetryListener?](#q13-как-добавить-метрики-и-логирование-через-retrylistener)
- [Q14. Как настроить разные retry-политики для разных методов?](#q14-как-настроить-разные-retry-политики-для-разных-методов)
- [Q15. Что произойдёт, если @Recover выбросит исключение?](#q15-что-произойдёт-если-recover-выбросит-исключение)
- [Q16. Как протестировать логику retry в тестах?](#q16-как-протестировать-логику-retry-в-тестах)
- [Q17. Чем Spring Retry отличается от Resilience4j?](#q17-чем-spring-retry-отличается-от-resilience4j)

## Q1. (!) Что такое Spring Retry и для каких задач он предназначен?

```text
Есть время на один повтор после паузы. Клиент преобразует HTTP 503 в исключение.
A читает каталог через GET без побочных эффектов. Первый ответ 503, затем сервис доступен.
B каждый раз получает ошибку валидации для тех же данных.
C отправляет платёж и получает таймаут. Статус списания неизвестен.
Провайдер не гарантирует дедупликацию. Какую операцию можно автоматически повторить?
```

`Spring Retry` повторяет вызов при заданных исключениях с ограничением числа попыток и настраиваемой паузой. Может ли следующий вызов дать другой результат? Допустимо ли повторно выполнить операцию, если предыдущий вызов уже подействовал?

В A повторное чтение после восстановления каталога безопасно. В B нужно исправить входные данные. В C таймаут оставляет исход неизвестным. Сначала запросите статус платежа по идентификатору операции. Даже если статус пока недоступен, это ещё не подтверждает отсутствие списания. [RFC 9110, раздел 9.2.2](https://www.rfc-editor.org/rfc/rfc9110.html#section-9.2.2)

**Где это уместно** – когда ошибка с высокой вероятностью пропадёт при повторе:
- HTTP-обращения к нестабильным внешним API
- сетевые вызовы с временными ошибками (таймауты, 5xx)
- операции с БД при дедлоках или `OptimisticLockException`
- чтение из очередей (Kafka, JMS)

Для записи важен контракт сервера. Один и тот же ключ с теми же данными должен обозначать одну операцию на всём интервале повторов. Само наличие заголовка с ключом этого не гарантирует.

В Spring Retry есть также базовый circuit breaker (Q8). Для ограничения скорости и изоляции нагрузки см. [Resilience4j](resilience4j-interview.md).

## Q2. Как подключить Spring Retry?

```text
Spring Boot 3.5, Maven с BOM Boot. Нужно применить
org.springframework.retry.annotation.Retryable к методу Spring-бина.
Зависимости и обработка этой аннотации ещё не настроены.
```

```xml
<dependency>
    <groupId>org.springframework.retry</groupId>
    <artifactId>spring-retry</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-aop</artifactId>
</dependency>
```

Аннотационный подход требует `@EnableRetry` – именно эта аннотация включает AOP-инфраструктуру, которая обрабатывает `@Retryable`:
```java
@Configuration
@EnableRetry
public class AppConfig {}
```

В примере BOM Boot 3.5 управляет версиями зависимостей. Если библиотека уже пришла транзитивно, это обеспечивает наличие классов, а обработку аннотаций включает `@EnableRetry`. Программному `RetryTemplate` из Spring Retry эта AOP-конфигурация не нужна. [Координаты зависимостей Boot 3.5](https://docs.spring.io/spring-boot/3.5/appendix/dependency-versions/coordinates.html)

В Spring Framework 7.0 встроенная аннотация находится в пакете `org.springframework.resilience.annotation` и включается через `@EnableResilientMethods`. Аннотация библиотеки Spring Retry находится в `org.springframework.retry.annotation`. [Spring Framework 7.0](https://docs.spring.io/spring-framework/reference/7.0/core/resilience.html)

## Q3. (!) Как работает @Retryable?

```java
@Retryable(retryFor = IOException.class, maxAttempts = 3)
public Data readData() throws IOException {
    return gateway.read();
}

// Spring Retry 2.0.12, @EnableRetry, один вызов readData через прокси.
// gateway.read() только читает и каждый раз бросает новую IOException с номером вызова.
// Обработчика @Recover и внешнего повтора нет.
```

Прокси вызовет `readData` трижды. Клиент получит третью `IOException`. Параметр `maxAttempts` включает первый вызов, поэтому между попытками будет две паузы.

Для платежа нужна дополнительная гарантия. Неизменяемый `PaymentRequest` содержит уникальный ID операции, созданный до входа в прокси. Шлюз передаёт этот ID как ключ идемпотентности при каждом вызове. Провайдер атомарно исключает повторное списание по ключу с теми же данными, включая параллельные обращения, и хранит результат дольше всего периода повторов.

```java
@Retryable(
    retryFor = {IOException.class, TimeoutException.class},
    noRetryFor = {ValidationException.class},
    maxAttempts = 3,
    backoff = @Backoff(delay = 1000, multiplier = 2.0, maxDelay = 10000)
)
public PaymentResult processPayment(PaymentRequest req) throws IOException, TimeoutException {
    return gateway.charge(req); // ключ операции берётся из req.getId()
}
```

`@Retryable` – это AOP-обёртка: при вызове метода прокси ловит исключение, и если оно подходит под фильтр – вызывает метод заново, выдерживая паузу из `backoff`.

**Параметры:**
- `retryFor` – какие исключения повторять (бывший `value`); при непустом списке он ограничивает набор типов для повтора
- `noRetryFor` – типы, для которых повторы исключены (бывший `exclude`). При пересечении иерархий классификация учитывает конкретность типа
- `maxAttempts` – максимум попыток **включая первую** (по умолчанию 3). То есть `maxAttempts = 3` – это один обычный вызов плюс два повтора, а не три повтора
- `backoff` – пауза между попытками (см. Q5)

В обычном stateless-вызове без recovery вызывающий получает последнее исключение. При доступном `@Recover` результат может прийти из него. `noRetryFor` отключает повторы для типа, но разрешает recovery. `notRecoverable` исключает recovery для типа, а в сочетании с `noRetryFor` исключение уходит вызывающему после первой неудачной попытки. [Spring Retry @Retryable](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/org/springframework/retry/annotation/Retryable.html)

У встроенного `@Retryable` Spring Framework 7.0 `maxRetries = 3` означает до четырёх вызовов вместе с первым. Для отбора типов служат `includes` и `excludes`.

## Q4. (!) Что такое @Recover и каковы требования к сигнатуре?

```text
Spring Retry 2.0.12. Вызванный через прокси метод
PaymentResult processPayment(PaymentRequest req) throws IOException, TimeoutException
исчерпал попытки на IOException.
Провайдер дедуплицирует платёж по неизменному ID. Recovery для IOException разрешён.
У @Retryable параметр recover не задан. В том же классе ровно два @Recover:
PaymentResult recoverIo(IOException e, PaymentRequest req)
PaymentResult recoverGeneral(Exception e, PaymentRequest req)
```

`@Recover` позволяет вернуть запасной результат после исчерпания попыток. Здесь будет вызван `recoverIo`. При выборе без имени `IOException` совпадает с типом ошибки точно, а `Exception` находится на один уровень выше. Если явно задать `@Retryable(recover = "recoverGeneral")`, подойдёт указанный общий метод. [Выбор обработчика в 2.0.12](https://github.com/spring-attic/spring-retry/blob/v2.0.12/src/main/java/org/springframework/retry/annotation/RecoverAnnotationRecoveryHandler.java)

**Сигнатура обработчика в Spring Retry 2.0.x:**
- метод – в **том же классе**, что и `@Retryable`
- параметр исключения **необязателен**. Если он есть, он идёт первым и имеет тип `Throwable` или подходящий подтип
- **возвращаемый тип совпадает** с типом `@Retryable`-метода – иначе результат некуда вернуть
- аргументы исходного вызова идут в исходном порядке. Можно взять только начало списка. Например, при выборе без имени `@Recover PaymentResult fallback(PaymentRequest req)` служит запасным вариантом, если нет подходящего обработчика с исключением

```java
@Recover
public PaymentResult recoverIo(IOException e, PaymentRequest req) {
    return PaymentResult.pending(req.getId());
}

@Recover
public PaymentResult recoverGeneral(Exception e, PaymentRequest req) {
    return PaymentResult.needsReview(req.getId());
}
```

Оба обработчика сохраняют ID для сверки. В этом контракте `pending` означает, что статус нужно уточнить, а `needsReview` передаёт случай на ручную проверку. Потеря ответа не доказывает отказ платежа.

Если recovery-обработчик настроен, но подходящую сигнатуру выбрать не удалось, возможен `ExhaustedRetryException` с исходным исключением в качестве причины. Встроенный `@Retryable` Framework 7.0 не использует `@Recover` библиотеки Spring Retry. [Spring Retry @Recover](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/org/springframework/retry/annotation/Recover.html)

## Q5. Какие backoff-стратегии поддерживает Spring Retry?

```text
Spring Retry 2.0.x. Вызов каждый раз завершается ошибкой, допустимы шесть
повторов. Случайность отключена. @Backoff задан с delay = 1000,
multiplier = 2.0 и maxDelay = 10000. Какие паузы будут между попытками?
```

Backoff – это пауза между попытками. Главная задача – не повторять мгновенно: дать упавшему ресурсу время восстановиться и не усугубить его перегрузку шквалом ретраев. Все стратегии настраиваются через `@Backoff` в аннотационном API. В программном API задержку определяет `BackOffPolicy`.

```java
// Фиксированная задержка (1 сек)
@Backoff(delay = 1000)

// Экспоненциальная: 1s → 2s → 4s
@Backoff(delay = 1000, multiplier = 2.0)

// Экспоненциальная с потолком: 1s → 2s → 4s → 8s → 10s → 10s
@Backoff(delay = 1000, multiplier = 2.0, maxDelay = 10000)

// С джиттером (снижает риск thundering herd)
@Backoff(delay = 1000, multiplier = 2.0, random = true)
```

У `@Backoff` без параметров фиксированная пауза 1000 мс. `delay` вместе с большим `maxDelay` без множителя задаёт равномерно случайную паузу в этом диапазоне. При `multiplier > 1` задержка растёт экспоненциально до потолка. Это настройки аннотации. Самостоятельный `RetryTemplate` по умолчанию работает без пауз. [Spring Retry @Backoff](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/org/springframework/retry/annotation/Backoff.html)

**Подводный камень – thundering herd.** Если внешний сервис упал и сотни клиентов одновременно начали ретраить, их повторы выстроятся в синхронные волны и в момент восстановления добьют сервис согласованным всплеском нагрузки. **Джиттер** (`random = true`) добавляет к паузе случайный разброс – попытки размазываются по времени, и волна сглаживается. Для экспоненциальной политики `random = true` задаёт случайный множитель для расчёта паузы.

**Программный BackOffPolicy:**
```java
ExponentialBackOffPolicy backOff = new ExponentialBackOffPolicy();
backOff.setInitialInterval(1000);
backOff.setMultiplier(2.0);
backOff.setMaxInterval(10000);
```

**Проверка дедлайна.** Пусть каждая из семи попыток занимает ровно 2 с, других затрат нет. Успеет ли клиент за 30 с? Паузы суммарно занимают `1 + 2 + 4 + 8 + 10 + 10 = 35` с, весь цикл занимает 49 с. Пятая попытка заканчивается на 25-й секунде. Шестая началась бы на 35-й. Перед очередной паузой проверьте, хватит ли остатка на неё и сам вызов. `maxDelay` ограничивает одну паузу.

## Q6. Что такое RetryTemplate и когда его использовать?

```text
Spring Retry 2.0.12. Объект создан через new. externalApi.call(data) только читает данные.
Нужны до трёх попыток при IOException, возрастающие паузы
и fallbackResult(data) после исчерпания. Политика задаётся в вызывающем коде.
```

`RetryTemplate` – программный (императивный) API для retry, без аннотаций и без AOP. Ты сам оборачиваешь нужный код в `execute(...)`, а шаблон управляет попытками и backoff. Это даёт контроль там, где аннотации не работают или негибки.

**Когда брать `RetryTemplate` вместо `@Retryable`:**
- retry нужен **не в Spring bean** (utility-метод, лямбда, статический код) – туда AOP-прокси не дотянется
- политику надо **собирать динамически** в рантайме (число попыток/backoff из конфига)
- нужен **recover-callback прямо в коде**, а не отдельным `@Recover`-методом
- нужен **stateful retry** для транзакционных листенеров (Kafka, JMS) – см. Q12

```java
@Bean
public RetryTemplate retryTemplate() {
    return RetryTemplate.builder()
        .maxAttempts(3)
        .exponentialBackoff(1000, 2, 10000)
        .retryOn(IOException.class)
        .withListener(new CustomRetryListener())
        .build();
}

// Использование внедрённого экземпляра шаблона
retryTemplate.execute(
    ctx -> externalApi.call(data),      // операция
    ctx -> fallbackResult(data)         // recover callback
);
```

У одноимённого `org.springframework.core.retry.RetryTemplate` из Framework 7.0 другой контракт. Он запускает операцию через `invoke(...)` или `execute(...)` без `RecoveryCallback` Spring Retry. Для программной обработки исчерпания попыток у `execute` можно перехватить `RetryException`. [Программный retry Framework 7.0](https://docs.spring.io/spring-framework/reference/7.0/core/resilience.html)

## Q7. Какие RetryPolicy реализации есть в Spring Retry?

```text
Spring Retry 2.0.12. Три независимых запуска RetryTemplate без внешнего повтора.
В каждом запуске чтение всегда бросает исключение одного типа.
Для IOException допустимы три вызова вместе с первым,
для TimeoutException пять, для IllegalArgumentException только первый.
Тип исключения виден непосредственно, без обёртки.
```

`RetryPolicy` отвечает на один вопрос: **стоит ли делать ещё одну попытку?** Это точка расширения, по которой Spring Retry решает, продолжать или остановиться. По умолчанию используется `SimpleRetryPolicy`, но есть готовые альтернативы под разные стратегии:

| Политика | Когда продолжать повторы |
|---|---|
| `SimpleRetryPolicy` | пока не исчерпано фиксированное число попыток и исключение подходит по типу (дефолт) |
| `AlwaysRetryPolicy` | всегда, бесконечно – осторожно, легко словить вечный цикл |
| `NeverRetryPolicy` | после первой неудачной попытки повторов нет |
| `TimeoutRetryPolicy` | пока при проверке политики не истёк таймаут. Выполняющаяся попытка не прерывается |
| `ExceptionClassifierRetryPolicy` | по-разному в зависимости от типа исключения |
| `CircuitBreakerRetryPolicy` | как вложенная политика, но с «предохранителем» – см. Q8 |
| `CompositeRetryPolicy` | по комбинации нескольких политик (AND/OR-логика) |

`ExceptionClassifierRetryPolicy` особенно полезен, когда одни ошибки заслуживают больше попыток, чем другие, а часть – не заслуживают повтора вовсе:

```java
// ExceptionClassifierRetryPolicy
ExceptionClassifierRetryPolicy policy = new ExceptionClassifierRetryPolicy();
policy.setPolicyMap(Map.of(
    IOException.class, new SimpleRetryPolicy(3),
    TimeoutException.class, new SimpleRetryPolicy(5),
    IllegalArgumentException.class, new NeverRetryPolicy()
));
```

Три независимых запуска дадут 3, 5 и 1 вызов соответственно. Внутри одного запуска классификатор хранит контекст для каждого экземпляра политики. Если первые две попытки дают `IOException`, а все последующие дают `TimeoutException`, вторая политика получит первую ошибку на третьем вызове и пятую на седьмом. Общий лимит можно задать через `CompositeRetryPolicy` с классификатором и отдельной `SimpleRetryPolicy` в режиме AND. [Контексты политик в 2.0.12](https://github.com/spring-attic/spring-retry/blob/v2.0.12/src/main/java/org/springframework/retry/policy/ExceptionClassifierRetryPolicy.java)

## Q8. Что такое CircuitBreakerRetryPolicy?

```text
Spring Retry 2.0.12. Один RetryTemplate с неизменным кэшем, без recovery.
Каждое чтение использует DefaultRetryState("payment-status"). Вызовы последовательны.
CircuitBreakerRetryPolicy оборачивает SimpleRetryPolicy(3).
openTimeout = 5 с, resetTimeout = 20 с.
Три вызова завершились подходящей ошибкой за первые 3 с.
Что произойдёт с запросами через 1 с и 21 с после третьей ошибки?
```

`CircuitBreakerRetryPolicy` – это политика, добавляющая поверх обычного retry логику «предохранителя» (Circuit Breaker). Идея в том, что бесконечно ретраить заведомо упавший сервис вредно. `openTimeout` – окно детекции: если вложенная политика исчерпала попытки **быстрее**, чем за `openTimeout`, значит сервис падает стабильно – цепь **размыкается** (open). Пока цепь открыта, запросы не уходят вовсе: они быстро падают, не нагружая лежащий ресурс. После `resetTimeout` очередная проверка состояния может сбросить контекст и снова допустить вызов.

```java
CircuitBreakerRetryPolicy circuitBreakerPolicy = new CircuitBreakerRetryPolicy(
    new SimpleRetryPolicy(3)
);
circuitBreakerPolicy.setOpenTimeout(5000);    // исчерпались быстрее 5 сек → разомкнуть
circuitBreakerPolicy.setResetTimeout(20000);  // закрыть цепь снова через 20 сек

RetryTemplate template = new RetryTemplate();
template.setRetryPolicy(circuitBreakerPolicy);

// Выше однократная настройка. Далее при каждом обращении к общему template:
PaymentResult result = template.execute(
    ctx -> gateway.readPaymentStatus(paymentId),
    new DefaultRetryState("payment-status")
);
```

Через 1 с шаблон отклонит обращение до вызова шлюза. Контекст цепи помечен как глобальный (`state.global`), поэтому обработка исчерпания не удалит его из кэша. Через 21 с проверка обнаружит, что с размыкания прошло больше 20 с, создаст новый контекст вложенной политики и допустит чтение. Его успех зависит от шлюза.

Сброс происходит при обращении. Отдельной квоты пробных вызовов `HALF_OPEN` здесь нет. Для такой квоты см. [Resilience4j](resilience4j-interview.md). Обычный `execute(callback)` без ключа начинает каждый вызов с новым контекстом. [CircuitBreakerRetryPolicy](https://github.com/spring-attic/spring-retry/blob/v2.0.12/src/main/java/org/springframework/retry/policy/CircuitBreakerRetryPolicy.java) · [RetryTemplate](https://github.com/spring-attic/spring-retry/blob/v2.0.12/src/main/java/org/springframework/retry/support/RetryTemplate.java)

## Q9. (!) Как ведёт себя @Retryable при self-invocation?

```java
// Spring Retry 2.0.12, @EnableRetry, Spring AOP без weaving.
// Клиент один раз вызывает process через прокси. Внешнего повтора и @Recover нет.
// gateway.readStatus только читает и всегда выбрасывает IOException.
@Service
public class PaymentService {
    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) { this.gateway = gateway; }

    public PaymentStatus process(String id) throws IOException {
        return this.retryableMethod(id);
    }

    @Retryable(retryFor = IOException.class, maxAttempts = 3)
    public PaymentStatus retryableMethod(String id) throws IOException {
        return gateway.readStatus(id);
    }
}
```

Шлюз получит один вызов. Клиент войдёт через прокси в `process`, а внутри объекта `this.retryableMethod(id)` вызовет метод напрямую. Поэтому собственный retry advice внутреннего метода не запустится. Исключение выйдет из `process` и будет видно внешнему advice, если он установлен. Политика на самом `process` повторила бы весь его код. Такую же границу нужно учитывать у `@Transactional`. [Spring AOP](spring-aop-interview.md) · [Self-invocation](https://docs.spring.io/spring-framework/reference/core/aop/proxying.html#_understanding_aop_proxies)

Вынесите чтение в отдельный бин и внедрите его в вызывающий сервис. При той же последовательности ошибок получится три обращения к шлюзу.

```java
@Service
class PaymentReader {
    private final PaymentGateway gateway;

    PaymentReader(PaymentGateway gateway) { this.gateway = gateway; }

    @Retryable(retryFor = IOException.class, maxAttempts = 3)
    public PaymentStatus read(String id) throws IOException {
        return gateway.readStatus(id);
    }
}

@Service
class PaymentFacade {
    private final PaymentReader reader;

    PaymentFacade(PaymentReader reader) { this.reader = reader; }

    public PaymentStatus process(String id) throws IOException {
        return reader.read(id);
    }
}
```

В существующем классе можно внедрить ссылку на собственный прокси через `@Autowired @Lazy` и вызвать `self.retryableMethod(id)`. Так появляется зависимость бина от себя. Если нужна только локальная граница повтора, вызов `template.execute(ctx -> gateway.readStatus(id))` на настроенном экземпляре `RetryTemplate` позволяет обойтись без AOP.

## Q10. (!) Как правильно комбинировать @Retryable и @Transactional?

```text
Spring Retry 2.0.12. В одном Spring-бине метод помечен @Retryable и
@Transactional. Вызов идёт через прокси, порядок advice стандартный,
propagation = REQUIRED, внешней транзакции нет. На первом flush
Spring Data выбрасывает OptimisticLockingFailureException, включённый
в retryFor. В каждой попытке сущность читают заново в контексте JPA,
привязанном к транзакции. После чтения версии 7 конкурент записал 8.
Других изменений нет. При успешной записи версия растёт на единицу.
Какая транзакция используется на второй попытке?
```

Чтобы при каждой попытке заново пройти границу транзакции, retry-interceptor размещают снаружи transaction-interceptor. В Spring Retry 2.0.x порядок `@EnableRetry` по умолчанию равен `Ordered.LOWEST_PRECEDENCE - 1`, а стандартный transaction advice имеет `LOWEST_PRECEDENCE`. При таком порядке, отсутствии внешней транзакции и `REQUIRED` каждая попытка получает собственную транзакцию. Перестановка аннотаций над методом порядок advice не меняет. [Spring Retry @EnableRetry](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/org/springframework/retry/annotation/EnableRetry.html)

При уже активной транзакции `REQUIRED` присоединяется к ней. Ошибка может пометить общую транзакцию rollback-only. Вложенный порядок advice сам по себе проблему не решает. Если по требованиям попытки должны фиксироваться независимо от внешней транзакции, можно использовать `REQUIRES_NEW`. Успешный commit такой попытки переживёт откат внешней транзакции.

Разнесение между двумя бинами задаёт границы явно. Пример предполагает JPA, доступ через прокси для обоих вызовов, отсутствие транзакции у вызывающего и стандартные rollback-правила. Репозиторий в примере возвращает управляемую сущность.

```java
@Service
class RetryingUpdates {
    private final TransactionalUpdates updates;

    RetryingUpdates(TransactionalUpdates updates) {
        this.updates = updates;
    }

    @Retryable(
        retryFor = OptimisticLockingFailureException.class,
        maxAttempts = 3
    )
    public void rename(long id, String name) {
        updates.rename(id, name);
    }
}

@Service
class TransactionalUpdates {
    private final ItemRepository repository;

    TransactionalUpdates(ItemRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void rename(long id, String name) {
        Item item = repository.findById(id).orElseThrow();
        item.rename(name);
        repository.flush();
    }
}
```

После отката первой транзакции вторая читает версию 8. Если переименование по-прежнему допустимо и меняет имя, успешный commit оставит версию 9.

Здесь `ItemRepository` расширяет `JpaRepository<Item, Long>`. Правило повтора соответствует исключению, которое приложение получает после трансляции Spring Data. Загрузка по ID внутри попытки позволяет прочитать текущую версию вместо повторного сохранения того же устаревшего экземпляра. Если приложение получает исключение другого типа, фильтр повтора нужно согласовать с ним.

В штатной конфигурации Spring Framework 7.0 встроенный retry advice также оборачивает transaction advice. Это другой механизм. На него нельзя переносить настройку `@EnableRetry(order = ...)` из библиотеки Spring Retry. [Spring Framework 7.0: порядок advice](https://docs.spring.io/spring-framework/reference/7.0/core/resilience.html#_combining_retryable_with_other_proxy_based_features)

## Q11. Как @Retryable обрабатывает ошибки WebClient в Spring Retry 2.0.x и Framework 7.0?

```text
WebClient возвращает холодный Mono из метода, вызванного через Spring-прокси.
Сам метод возвращается успешно. Клиент подписывается один раз. Каждая подписка
на источник делает GET. Первый GET даёт ошибку HTTP 503, следующий вернул бы данные.
Разрешён один повтор сверх первого вызова, других механизмов повтора нет.
Сравните @Retryable из Spring Retry 2.0.x и из Spring Framework 7.0
при включённом соответствующем механизме и допустимом типе исключения.
```

Аннотация `org.springframework.retry.annotation.Retryable` видит исключение, выброшенное при вызове метода. Если метод вернул `Mono` успешно, а ошибка пришла сигналом при подписке, библиотека Spring Retry этот сигнал не перехватывает. Наличие отдельного потока для этого различия неважно. Поэтому в первом случае будет один GET и ошибка. В Framework 7.0 встроенная аннотация повторно подпишется на источник, и клиент получит данные после двух GET. Для отдельного примера с тремя повторами в Reactor используют `retryWhen`.

```java
webClient.get()
    .uri("/api/data")
    .retrieve()
    .bodyToMono(Data.class)
    .retryWhen(Retry.backoff(3, Duration.ofMillis(500))
        .filter(e -> e instanceof WebClientResponseException.ServiceUnavailable)
        .jitter(0.5)
        .onRetryExhaustedThrow((spec, signal) ->
            new IllegalStateException("All retries exhausted", signal.failure())));
```

Что здесь происходит:
- `Retry.backoff(3, ...)` задаёт до трёх повторных подписок сверх первой. Базовая пауза равна 500 мс и растёт экспоненциально
- **`.filter(...)`** – повторяем только нужные ошибки (здесь `503 Service Unavailable`), остальное пробрасываем сразу
- **`.jitter(0.5)`** – тот же джиттер против thundering herd, что и в Q5, но средствами Reactor
- **`.onRetryExhaustedThrow(...)`** – что пробросить, когда попытки кончились

Встроенный `org.springframework.resilience.annotation.Retryable` Spring Framework 7.0 умеет оборачивать реактивный результат средствами Reactor. Повтор подписки может повторить исходную операцию, поэтому выбор retry для вызовов с побочными эффектами зависит от идемпотентности. Для других политик WebClient можно применять декораторы из `resilience4j-reactor`. [Spring Framework 7.0](https://docs.spring.io/spring-framework/reference/7.0/core/resilience.html) · [Reactor RetryBackoffSpec](https://projectreactor.io/docs/core/release/api/reactor/util/retry/RetryBackoffSpec.html)

## Q12. Что такое Stateful Retry и когда он нужен?

```text
Spring Retry 2.0.12. Четыре последовательные доставки одной записи в один
экземпляр listener, ID записи не меняется. Каждая доставка открывает транзакцию.
processMessage всегда бросает IllegalStateException. Ошибка выходит наружу,
транзакция откатывается. Нужен общий предел в три вызова processMessage.
Доступен один RetryTemplate с SimpleRetryPolicy(3), локальный кэш без вытеснения,
стандартный DefaultRetryState, без recovery. Как связать попытки?
```

Разница между обычным (stateless) и stateful retry – в том, **где живёт счётчик попыток**. У обычного retry весь цикл попыток крутится внутри одного вызова: исключение ловится в том же стеке, и состояние держится в памяти. Stateful retry, наоборот, **сохраняет состояние между отдельными вызовами** – по ключу (`RetryState`), который идентифицирует конкретную единицу работы.

**Зачем это нужно – на примере транзакционного Kafka/JMS listener.** Здесь повтор устроен принципиально иначе: ошибка выходит из обработчика и транзакция откатывается. Повторная доставка зависит от брокера и конфигурации контейнера. Для Kafka контейнер может перечитать записи, например через `DefaultAfterRollbackProcessor`. Но это уже **новый, отдельный вызов** listener-а, а не продолжение предыдущего цикла – обычный stateless retry о прошлых попытках ничего не знает и каждый раз начинает счёт заново. Stateful retry решает проблему: по ключу сообщения он узнаёт, что эту единицу работы уже пытались обработать, и ведёт сквозной счётчик попыток поверх повторных доставок.

```java
// Контейнер повторно вызывает onMessage на одном экземпляре этого бина.
@Component
class RecordListener {
    private final RetryTemplate template = new RetryTemplate();
    private final RecordProcessor processor;

    RecordListener(RecordProcessor processor) {
        this.processor = processor;
        template.setRetryPolicy(new SimpleRetryPolicy(3));
    }

    public void onMessage(String deliveryId, String message) {
        template.execute(ctx -> {
            processor.processMessage(message);
            return null;
        }, new DefaultRetryState(deliveryId));
    }
}
```

На доставках 1, 2 и 3 вызывается `processMessage`. Каждая ошибка, включая третью, выходит из `execute`. На четвёртой доставке шаблон находит три ошибки по тому же ключу. До входа в обработчик он обнаруживает исчерпание, удаляет обычный контекст из кэша и без recovery выбрасывает `ExhaustedRetryException`. Это отличие от глобального контекста цепи в Q8.

Если контейнер продолжит доставку после удаления контекста, счёт начнётся заново. Для окончательной остановки настройте у контейнера обработку исчерпания, например передачу записи в отдельную очередь. Создание нового шаблона внутри `onMessage` теряло бы историю уже при второй доставке. [RetryTemplate 2.0.12](https://github.com/spring-attic/spring-retry/blob/v2.0.12/src/main/java/org/springframework/retry/support/RetryTemplate.java)

Используйте стабильный идентификатор единицы работы, например topic, partition и offset для Kafka. Kafka key обычно не уникален для записи. Локальный `RetryContextCache` сам по себе не переносит счётчик между процессами или через перезапуск. Для non-transactional контейнера Spring Kafka есть `DefaultErrorHandler` с `BackOff`. Для транзакционного сценария отдельно настраивают обработку после отката. [Spring Kafka 3.3: обработка ошибок](https://docs.spring.io/spring-kafka/reference/3.3/kafka/annotation-error-handling.html)

**Сравните с Q8.** Пусть после третьей ошибки обращения идут через 1 и 2 с от неё. В обоих сценариях ключ внутри серии постоянен, контейнер продолжает доставку, обработчик всегда завершается ошибкой. В Q8 оба обращения попадут на разомкнутую цепь, всего будет три вызова шлюза. Здесь четвёртая доставка удалит контекст, а пятая начнёт новую серию. Суммарно обработчик выполнится четыре раза.

## Q13. Как добавить метрики и логирование через RetryListener?

```text
Spring Retry 2.0.12, stateless RetryTemplate, maxAttempts = 3, без recovery.
На первом чтении externalApi выбрасывает IOException, на втором возвращает
данные. Требуется записать ошибку попытки и итог всей операции,
используя один постоянный тег и сохраняя существующую политику повтора.
```

`RetryListener` – это хук в жизненный цикл retry: он даёт перехватывать ключевые события, не засоряя бизнес-логику. Это штатное место для сквозных задач – метрик и логирования. Основные коллбэки:
- `open` – перед началом цикла попыток
- `onError` – на каждой неудачной попытке (здесь можно считать ошибки попыток, включая последнюю)
- `onSuccess` перед завершением успешного вызова, с доступом к результату
- `close` – после завершения цикла, успешного или нет (можно измерить длительность и зафиксировать итог)

Все коллбэки у `RetryListener` – default-методы (с spring-retry 2.0), поэтому анонимный класс реализует только нужные; старый базовый класс `RetryListenerSupport` помечен deprecated. Пример считает именно ошибки попыток. Имя контекста инициализируется в `open`, чтобы тег оставался стабильным и был доступен при программном вызове. Для измерения длительности Spring Retry также поставляет `MetricsRetryListener`. [Spring Retry RetryListener](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/org/springframework/retry/RetryListener.html)

```java
@Bean
public RetryTemplate retryTemplate(MeterRegistry meterRegistry) {
    RetryTemplate template = RetryTemplate.builder()
        .maxAttempts(3)
        .build();

    template.registerListener(new RetryListener() {
        @Override
        public <T, E extends Throwable> boolean open(
                RetryContext ctx, RetryCallback<T, E> cb) {
            ctx.setAttribute(RetryContext.NAME, "external-api");
            return true;
        }

        @Override
        public <T, E extends Throwable> void onError(
                RetryContext ctx, RetryCallback<T, E> cb, Throwable t) {
            String method = ctx.getAttribute(RetryContext.NAME).toString();
            meterRegistry.counter("retry.attempt.failures", "method", method).increment();
            log.warn("Retry attempt {} for {}: {}", ctx.getRetryCount(), method, t.getMessage());
        }

        @Override
        public <T, E extends Throwable> void close(
                RetryContext ctx, RetryCallback<T, E> cb, Throwable t) {
            String outcome = t == null ? "success" : "failure";
            log.info("Retry finished: method={}, outcome={}, failedAttempts={}",
                ctx.getAttribute(RetryContext.NAME), outcome, ctx.getRetryCount());
        }
    });
    return template;
}
```

После ошибки и успеха `onError` увеличит счётчик один раз, а `close` получит `t == null` и запишет `success` с одной ошибкой. Если политика остановится после одной ошибки, число ошибок будет таким же, но `close` получит исключение и запишет `failure`. При успешном `RecoveryCallback` проверяйте отдельно `RetryContext.RECOVERED`. В этом случае `t` может содержать ошибку последней попытки, хотя клиент получил запасной результат.

**Что считать в журнале?** В Q10 один клиентский вызов приводит к двум транзакциям, первая откатывается. В Q11 с Framework 7.0 одна внешняя подписка приводит к двум GET. Здесь последовательность `open → onError → onSuccess → close` описывает одну успешную операцию. Во всех трёх случаях счётчик ошибок отдельных попыток завысил бы число отказов, видимых клиенту.

## Q14. Как настроить разные retry-политики для разных методов?

```text
Java 21, Spring Retry 2.0.12, @EnableRetry. Два идемпотентных метода одного бина
вызываются по отдельности через прокси. Нет @Recover и внешних повторов.
Каждая попытка вызывает клиент один раз и передаёт исключение без обёртки.
syncData вызывает void sync() throws java.io.IOException.
Повтор только при IOException, всего до пяти попыток. Первая пауза 2000 мс,
каждая следующая в 1,5 раза длиннее предыдущей, без случайного разброса.
getQuote вызывает QuoteResponse quote(). ServiceUnavailableException в этом
примере наследует RuntimeException. Повтор только при ServiceUnavailableException,
всего до двух попыток с фиксированной паузой 500 мс. Лимиты включают первый вызов.
```

Задайте фильтр, число попыток и паузу на каждом методе. В этих фрагментах `client` передан сервису через конструктор. Метод `syncData` пробрасывает проверяемое исключение клиента. Поэтому в Java ему нужен `throws IOException`. Аннотация `retryFor` влияет на решение прокси после ошибки и не заменяет объявление исключения. [JLS 21, раздел 11.2.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html#jls-11.2.3)

```java
@Retryable(
    retryFor = IOException.class,
    maxAttempts = 5,
    backoff = @Backoff(delay = 2000, multiplier = 1.5)
)
public void syncData() throws IOException {
    client.sync();
}

@Retryable(
    retryFor = ServiceUnavailableException.class,
    maxAttempts = 2,
    backoff = @Backoff(delay = 500)
)
public QuoteResponse getQuote() {
    return client.quote();
}
```

При пяти `IOException` подряд клиент получит пять обращений с четырьмя паузами `[2000, 3000, 4500, 6750]` мс. После последнего отказа вызывающий сразу получит пятую ошибку. Для `getQuote` две последовательные `ServiceUnavailableException` дадут два обращения с одной паузой 500 мс. Если любой из методов сразу бросит `IllegalArgumentException` без причины, он завершится после одного обращения. Сам по себе `throws` не задаёт фильтр. Пара `delay` и большего `maxDelay` без множителя допускает случайное уменьшение следующей паузы. [Spring Retry 2.0.12, Backoff](https://docs.spring.io/spring-retry/docs/2.0.12/apidocs/org/springframework/retry/annotation/Backoff.html)

Общие настройки можно вынести на класс. Пусть у `DataClient` методы `fetchData` и `fetchCriticalData` возвращают `Data` и объявляют `throws IOException`.

```java
@Service
@Retryable(retryFor = IOException.class, maxAttempts = 3)
public class ExternalApiService {
    private final DataClient client;

    public ExternalApiService(DataClient client) {
        this.client = client;
    }

    public Data fetchData() throws IOException {
        return client.fetchData();
    }

    @Retryable(retryFor = IOException.class, maxAttempts = 5)
    public Data fetchCriticalData() throws IOException {
        return client.fetchCriticalData();
    }
}
```

При непрерывных `IOException` через прокси `fetchData` выполнится три раза, `fetchCriticalData` пять. Аннотация метода целиком заменяет политику класса. Если на методе оставить только `@Retryable(maxAttempts = 5)`, фильтр класса потеряется и повтор станет возможен также при `IllegalArgumentException`.

## Q15. Что произойдёт, если @Recover выбросит исключение?

```text
Spring Retry 2.0.12. Провайдер дедуплицирует платёж по постоянному ID.
processPayment вызван через прокси, retryFor = IOException.class, maxAttempts = 3.
Каждая попытка бросает IOException, recovery разрешён. Есть один подходящий @Recover. Вызванный из него
fallbackService.getFallbackResult выбрасывает IllegalStateException.
Внешней политики повтора нет.
```

После трёх вызовов processPayment и одного обращения к fallback клиент получит `IllegalStateException`. Восстановление выполняется после завершения цикла попыток, поэтому исходная retry-политика повторять его не будет.

```java
@Recover
public PaymentResult recoverPayment(IOException e, PaymentRequest req) {
    return fallbackService.getFallbackResult(req);
}
```

Checked-исключение из recovery может быть обёрнуто при рефлексивном вызове или на границе прокси. Внешняя политика retry, если она есть, оценивает этот вызов отдельно.

## Q16. Как протестировать логику retry в тестах?

```text
Spring Boot 3.5, Spring Retry 2.0.12, @EnableRetry. Тест вызывает внедрённый
PaymentService через прокси. retryFor = IOException.class, maxAttempts = 3.
Единственный @Recover для IOException возвращает PaymentResult.pending(req.getId()).
Мок gateway.charge всегда бросает IOException, реальных списаний нет.
ID заявки test-payment. Нужно проверить вызовы и результат без реальных пауз.
```

Главное, что проверяют на собеседовании: **retry живёт в прокси, поэтому бин нужно поднимать через Spring-контекст**. Создашь `new MyService()` – получишь голый объект без прокси, и `@Retryable` не отработает: повтора не будет, тест проверит совсем не то. Нужен `@SpringBootTest` (или `@SpringJUnitConfig` с включённым AOP), чтобы инжектировался именно прокси.

Типовой подход – замокать зависимость так, чтобы она стабильно падала, и проверить **число вызовов** (что попыток было ровно `maxAttempts`) и срабатывание `@Recover`:

```java
@SpringBootTest
@Import(PaymentServiceTest.NoSleepConfig.class)
class PaymentServiceTest {
    private final PaymentRequest request = new PaymentRequest("test-payment");

    @TestConfiguration
    static class NoSleepConfig {
        @Bean
        Sleeper testSleeper() {
            return millis -> {};
        }
    }


    @Autowired
    PaymentService paymentService;

    @MockitoBean  // бывший @MockBean: устарел с Boot 3.4, удалён в Boot 4
    PaymentGateway gateway;

    @Test
    void shouldMakeThreeAttemptsOnIOException() throws IOException, TimeoutException {
        when(gateway.charge(any())).thenThrow(new IOException("timeout"));

        paymentService.processPayment(request); // после 3 неудач управление уйдёт в @Recover

        verify(gateway, times(3)).charge(same(request)); // проверяем 3 попытки
    }

    @Test
    void shouldCallRecoverAfterExhaustion() throws IOException, TimeoutException {
        when(gateway.charge(any())).thenThrow(new IOException());

        PaymentResult result = paymentService.processPayment(request);

        assertThat(result).usingRecursiveComparison()
            .isEqualTo(PaymentResult.pending(request.getId()));
    }
}
```

Тест предполагает `@EnableRetry` в конфигурации приложения, `PaymentService` с политикой Q3, обработчик для `IOException` из Q4 и конструктор тестовой заявки по ID. Единственный тестовый бин `Sleeper` заменяет ожидание, сохраняя работу аннотационного advice. Для отдельного теста программной политики можно вызвать `RetryTemplate` без backoff. [Spring Retry RetryConfiguration 2.0.12](https://github.com/spring-attic/spring-retry/blob/v2.0.12/src/main/java/org/springframework/retry/annotation/RetryConfiguration.java)

**Проверка пауз из Q14.** В отдельном тестовом контексте заведите список `List<Long> pauses = new ArrayList<>()` и верните из единственного бина `Sleeper` ссылку `pauses::add`. Перед каждым опытом очистите список и заново настройте мок `sync()` на две `IOException` и успех. Сравните три отдельных запуска.

- Вызов `syncData` через прокси даст три обращения, паузы `[2000, 3000]` мс и успех.
- Вызов `this.syncData()` внутри метода без политики даст одно обращение, пустой список и первую `IOException`.
- Для явного цикла в том же объекте передайте запись пауз самой политике. Снова получится три обращения и `[2000, 3000]` мс.

```java
ExponentialBackOffPolicy backoff = new ExponentialBackOffPolicy();
backoff.setInitialInterval(2000);
backoff.setMultiplier(1.5);
backoff.setMaxInterval(30000);
backoff.setSleeper(pauses::add);
RetryTemplate template = RetryTemplate.builder()
    .maxAttempts(5)
    .retryOn(IOException.class)
    .customBackoff(backoff)
    .build();
template.execute(ctx -> {
    client.sync();
    return null;
});
```

**Проверка эффекта платежа.** В локальной модели провайдер записал платёж `P7`, но первый ответ потерялся. Без гарантии дедупликации сделайте одну отправку и запросите статус. В другом опыте провайдер атомарно сохраняет результат для того же ID и данных на весь срок повторов. Если второй ответ дошёл, проверьте две отправки `P7`, одно списание и отсутствие recovery. Если потеряны все три ответа, обработчик из Q4 вернёт `pending`. Клиенту по-прежнему нужна сверка, даже когда в журнале мока видно одно списание.

## Q17. Чем Spring Retry отличается от Resilience4j?

```text
Spring Retry 2.0.12 и Resilience4j 2.x. Нужно повторять временно неудачные вызовы, ограничивать частоту запросов
и изолировать работу внешнего сервиса. Дополнительно команда хочет
ограничить число пробных вызовов в полуоткрытом состоянии после размыкания цепи.
```

Коротко: **Spring Retry даёт повтор и базовый circuit breaker, а Resilience4j добавляет отдельные политики изоляции и ограничения нагрузки**. Если нужен лишь retry в простом приложении – хватит Spring Retry; если строишь устойчивые микросервисы с Circuit Breaker, rate limiting и метриками – берёшь Resilience4j.

| Критерий | Spring Retry | Resilience4j |
|---|---|---|
| Retry | Полноценный | Полноценный |
| Circuit Breaker | Базовый (без HALF_OPEN) | Полноценный (CLOSED/OPEN/HALF_OPEN) |
| Rate Limiter | Нет | Есть |
| Bulkhead | Нет | Есть (ThreadPool + Semaphore) |
| TimeLimiter | Нет | Есть |
| Реактивный стек | Нет | Reactor, RxJava |
| Метрики Micrometer | Через зарегистрированный listener, в том числе `MetricsRetryListener` | Интеграция с Micrometer при соответствующей настройке |
| Spring Boot auto-config | Нет (`@EnableRetry` вручную) | Полная (через starter) |

**Берём Spring Retry, когда:** нужен простой retry, приложение уже использует эту библиотеку, например через Spring Batch 5.x или Spring Integration 6.x, полноценный Circuit Breaker не требуется.

**Берём Resilience4j, когда:** это production-микросервисы, и нужен Circuit Breaker с HALF_OPEN, встроенные метрики и observability, а часто ещё и Rate Limiter с Bulkhead. Подробнее в [Resilience4j](resilience4j-interview.md).

Spring Batch 6.0 и Spring Integration 7.0 перевели встроенные механизмы повторов на API Spring Framework 7.0. При миграции сверяйте импорты, счётчик попыток и способ recovery. [Spring Batch 6.0 Retry](https://docs.spring.io/spring-batch/reference/6.0/retry.html) · [Миграция Spring Integration 7.0](https://docs.spring.io/spring-integration/reference/changes-6.5-7.0.html)

---

## See also

- [Resilience4j](resilience4j-interview.md) – полноценная fault tolerance: CB, RateLimiter, Bulkhead
- [Spring @Transactional](spring-transaction-interview.md) – совместное использование с @Retryable
- [Spring AOP](spring-aop-interview.md) – механизм proxy, self-invocation проблема
- [Spring WebFlux](spring-webflux-interview.md) – реактивный retry через Reactor
- [Spring Testing](spring-testing-interview.md) – тестирование @Retryable в @SpringBootTest
- [Spring Batch](spring-batch-interview.md) – повторы в step и их API в Batch 5 и 6
- [Micrometer](../../monitoring/micrometer-interview.md) – метрики retry через RetryListener + MeterRegistry
- [Distributed Systems](../../architecture/distributed-systems-interview.md) – теория: retry паттерны, idempotency
