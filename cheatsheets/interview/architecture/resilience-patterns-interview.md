---
title: "Вопросы на собеседовании: Паттерны отказоустойчивости"
description: "Ответы по паттернам отказоустойчивости: Circuit Breaker, Retry, Bulkhead, Rate Limiter, Time Limiter, Fallback, Resilience4j, Spring Cloud Circuit Breaker, Hystrix, комбинирование паттернов, метрики, тестирование, chaos engineering."
tags:
  - interview
  - architecture
  - resilience-patterns-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Паттерны отказоустойчивости"
  - "Resilience patterns interview"
  - "Circuit Breaker interview"
prerequisites:
  - "[[resilience-patterns]]"
next: []
updated: "2026-05-05"
---
# Вопросы на собеседовании: `Паттерны отказоустойчивости`

Паттерны отказоустойчивости (`Circuit Breaker`, `Retry`, `Bulkhead`, `Rate Limiter`, `Time Limiter`, `Fallback`) -- ключевые инструменты для построения надёжных распределённых систем. На собеседованиях спрашивают про состояния и переходы `Circuit Breaker`, стратегии повторных попыток, изоляцию ресурсов, ограничение нагрузки, библиотеку `Resilience4j`, комбинирование паттернов, метрики и chaos engineering.

Примеры интеграции используют Java 17, Resilience4j 2.3.0 и Spring Boot 3.5, если в вопросе не указана другая версия. Примеры с Kubernetes относятся к 1.37. Числа во вступлениях описывают учебные сценарии.

## Полезные ссылки

### Официальная документация

- [Resilience4j Documentation](https://resilience4j.readme.io/docs) -- официальная документация `Resilience4j`
- [Spring Cloud Circuit Breaker](https://docs.spring.io/spring-cloud-circuitbreaker/reference/index.html) -- абстракция Spring Cloud над circuit breaker реализациями
- [Resilience4j GitHub](https://github.com/resilience4j/resilience4j) -- исходный код и примеры
- [Guide to Resilience4j (Baeldung)](https://www.baeldung.com/resilience4j) -- подробное руководство по всем модулям
- [Resilience4j with Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-resilience4j) -- интеграция с Spring Boot
- [Better Retries with Exponential Backoff and Jitter (Baeldung)](https://www.baeldung.com/resilience4j-backoff-jitter) -- стратегии повторных попыток
- [Circuit Breaker vs Retry in Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-circuit-breaker-vs-retry) -- сравнение Circuit Breaker и Retry
- [Quick Guide to Spring Cloud Circuit Breaker (Baeldung)](https://www.baeldung.com/spring-cloud-circuit-breaker) -- абстракция Spring Cloud над circuit breaker
- [Guide to Spring Retry (Baeldung)](https://www.baeldung.com/spring-retry) -- декларативный retry в Spring

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы отказоустойчивости**
- [Q1. (!) Что такое отказоустойчивость и зачем нужны паттерны отказоустойчивости?](#q1--что-такое-отказоустойчивость-и-зачем-нужны-паттерны-отказоустойчивости)
- [Q2. Какие основные паттерны отказоустойчивости существуют?](#q2-какие-основные-паттерны-отказоустойчивости-существуют)
- [Q3. Чем отличается fault tolerance от fault avoidance?](#q3-чем-отличается-fault-tolerance-от-fault-avoidance)

**Circuit Breaker**
- [Q4. (!) Что такое паттерн Circuit Breaker и какую проблему он решает?](#q4--что-такое-паттерн-circuit-breaker-и-какую-проблему-он-решает)
- [Q5. (!) Какие состояния у Circuit Breaker и как происходят переходы между ними?](#q5--какие-состояния-у-circuit-breaker-и-как-происходят-переходы-между-ними)
- [Q6. Чем отличается count-based sliding window от time-based?](#q6-чем-отличается-count-based-sliding-window-от-time-based)
- [Q7. Какие основные параметры конфигурации Circuit Breaker?](#q7-какие-основные-параметры-конфигурации-circuit-breaker)
- [Q8. Что такое специальные состояния Circuit Breaker: DISABLED, FORCED_OPEN, METRICS_ONLY?](#q8-что-такое-специальные-состояния-circuit-breaker-disabled-forced_open-metrics_only)
- [Q9. (!) Как реализовать Circuit Breaker с помощью Resilience4j?](#q9--как-реализовать-circuit-breaker-с-помощью-resilience4j)

**Retry**
- [Q10. (!) Что такое паттерн Retry и когда его применять?](#q10--что-такое-паттерн-retry-и-когда-его-применять)
- [Q11. (!) Какие стратегии backoff существуют для повторных попыток?](#q11--какие-стратегии-backoff-существуют-для-повторных-попыток)
- [Q12. Что такое jitter и зачем он нужен в стратегии retry?](#q12-что-такое-jitter-и-зачем-он-нужен-в-стратегии-retry)
- [Q13. Как настроить Retry в Resilience4j?](#q13-как-настроить-retry-в-resilience4j)

**Bulkhead**
- [Q14. (!) Что такое паттерн Bulkhead и какую проблему он решает?](#q14--что-такое-паттерн-bulkhead-и-какую-проблему-он-решает)
- [Q15. (!) Чем отличается Thread Pool Bulkhead от Semaphore Bulkhead?](#q15--чем-отличается-thread-pool-bulkhead-от-semaphore-bulkhead)
- [Q16. Как настроить Bulkhead в Resilience4j?](#q16-как-настроить-bulkhead-в-resilience4j)

**Rate Limiter**
- [Q17. (!) Что такое Rate Limiter и какие алгоритмы используются?](#q17--что-такое-rate-limiter-и-какие-алгоритмы-используются)
- [Q18. Как настроить Rate Limiter в Resilience4j?](#q18-как-настроить-rate-limiter-в-resilience4j)

**Time Limiter и Fallback**
- [Q19. Что такое Time Limiter и зачем он нужен?](#q19-что-такое-time-limiter-и-зачем-он-нужен)
- [Q20. (!) Что такое Fallback и как его правильно реализовать?](#q20--что-такое-fallback-и-как-его-правильно-реализовать)

**Resilience4j**
- [Q21. (!) Что такое Resilience4j и чем он лучше Netflix Hystrix?](#q21--что-такое-resilience4j-и-чем-он-лучше-netflix-hystrix)
- [Q22. Какие модули входят в Resilience4j?](#q22-какие-модули-входят-в-resilience4j)
- [Q23. Как интегрировать Resilience4j со Spring Boot?](#q23-как-интегрировать-resilience4j-со-spring-boot)

**Комбинирование паттернов**
- [Q24. (!) В каком порядке применяются паттерны отказоустойчивости?](#q24--в-каком-порядке-применяются-паттерны-отказоустойчивости)
- [Q25. Как комбинировать Circuit Breaker и Retry?](#q25-как-комбинировать-circuit-breaker-и-retry)
- [Q26. Как комбинировать несколько паттернов с помощью аннотаций Resilience4j?](#q26-как-комбинировать-несколько-паттернов-с-помощью-аннотаций-resilience4j)

**Spring Cloud Circuit Breaker и Hystrix**
- [Q27. Что такое Spring Cloud Circuit Breaker?](#q27-что-такое-spring-cloud-circuit-breaker)
- [Q28. Почему Netflix Hystrix считается устаревшим?](#q28-почему-netflix-hystrix-считается-устаревшим)

**Метрики, мониторинг и тестирование**
- [Q29. (!) Как мониторить паттерны отказоустойчивости?](#q29--как-мониторить-паттерны-отказоустойчивости)
- [Q30. Как тестировать паттерны отказоустойчивости?](#q30-как-тестировать-паттерны-отказоустойчивости)

**Отказоустойчивость в распределённых системах**
- [Q31. Что такое graceful degradation?](#q31-что-такое-graceful-degradation)
- [Q32. (!) Что такое chaos engineering и зачем он нужен?](#q32--что-такое-chaos-engineering-и-зачем-он-нужен)
- [Q33. Как проектировать идемпотентные retry-операции?](#q33-как-проектировать-идемпотентные-retry-операции)

**Продвинутые темы**
- [Q34. (!) Как организовать health checks для Kubernetes liveness/readiness проб?](#q34--как-организовать-health-checks-для-kubernetes-livenessreadiness-проб)
- [Q35. Что такое graceful shutdown и как его реализовать в Spring Boot?](#q35-что-такое-graceful-shutdown-и-как-его-реализовать-в-spring-boot)
- [Q36. (!) Что такое Hedged Request и когда его применять?](#q36--что-такое-hedged-request-и-когда-его-применять)

**TimeLimiter, Bulkhead-детали и деградация**
- [Q37. Как настроить TimeLimiter в Resilience4j и чем он отличается от таймаута WebClient?](#q37-как-настроить-timelimiter-в-resilience4j-и-чем-он-отличается-от-таймаута-webclient)
- [Q38. ThreadPoolBulkhead vs SemaphoreBulkhead — когда что выбрать на практике?](#q38-threadpoolbulkhead-vs-semaphorebulkhead--когда-что-выбрать-на-практике)
- [Q39. Какие стратегии Fallback существуют и как выбрать подходящую?](#q39-какие-стратегии-fallback-существуют-и-как-выбрать-подходящую)
- [Q40. Что такое Load Shedding и как реализовать приоритизацию запросов?](#q40-что-такое-load-shedding-и-как-реализовать-приоритизацию-запросов)
- [Q41. Как интегрировать Circuit Breaker с Spring Boot Actuator Health?](#q41-как-интегрировать-circuit-breaker-с-spring-boot-actuator-health)
- [Q42. Какие инструменты Chaos Engineering применяются для Spring Boot?](#q42-какие-инструменты-chaos-engineering-применяются-для-spring-boot)
- [Q43. Как реализовать graceful degradation с помощью Feature Flags?](#q43-как-реализовать-graceful-degradation-с-помощью-feature-flags)

---

## Q1. (!) Что такое отказоустойчивость и зачем нужны паттерны отказоустойчивости?

**Условие**

```text
У приложения 40 общих рабочих потоков. Внешний сервис не отвечает, и 40 запросов ждут его по 30 с. В тот же пул поступают запросы локального каталога, которому этот сервис не нужен.
```

```mermaid
flowchart LR
    A[Клиенты] --> B[Общий пул • 40 потоков]
    B --> C[Downstream • нет ответа 30 с]
    B --> D[Локальный каталог]
```

**Отказоустойчивость** (fault tolerance) -- способность системы продолжать корректно работать, даже когда отдельные её компоненты отказали.

Паттерны отказоустойчивости нужны потому, что в распределённой системе сбои -- не исключение, а норма: сеть ненадёжна, сервисы перегружаются, базы данных тормозят. Главная опасность -- не сам по себе единичный отказ, а **каскадный сбой** (cascading failure): отказ одного компонента "заваливает" все зависимые сервисы по цепочке, и падает вся система целиком, хотя сломалось лишь одно звено.

```mermaid
graph LR
    A[Клиент] --> B[API Gateway]
    B --> C[Сервис A]
    C --> D[Сервис B ❌]
    C -.->|Таймаут, потоки заняты| E[Сбой сервиса A]
    E -.->|Каскадный эффект| F[Сбой Gateway]
```

Каждый паттерн закрывает свой класс проблем, а вместе они решают три ключевые задачи:

1. **Предотвращение каскадных сбоев** -- `Circuit Breaker` отсекает новые вызовы после срабатывания. Таймауты и изоляция ресурсов ограничивают ущерб во время заполнения окна и для уже начатых обращений.
2. **Восстановление при временных ошибках** -- `Retry` повторяет операцию при транзиентных сбоях, которые проходят сами (моргнула сеть, сервис на секунду перегрузился).
3. **Защита ресурсов** -- `Bulkhead` и `Rate Limiter` не дают одному потребителю или одной медленной зависимости исчерпать все потоки и соединения приложения.

**Разбор сценария.** При 40 блокирующих ожиданиях локальный каталог теряет свой рабочий пул, хотя входные данные и его собственная зависимость исправны. Реплики, использующие тот же шаблон вызова, могут повторить это поведение. Отдельный бюджет занятых ресурсов сохраняет возможность обслуживать каталог, а быстрый отказ ограничивает новые обращения после обнаружения сбоя.

## Q2. Какие основные паттерны отказоустойчивости существуют?

**Условие**

```text
Заказы вызывают склад. Нужны отдельные меры для частоты запросов, количества одновременно занятых соединений, ожидания ответа, временного сетевого сбоя и недоступной зависимости.
```

| Паттерн | Назначение | Аналогия |
|---------|-----------|----------|
| `Circuit Breaker` | Прерывает вызовы к неработающему сервису | Автомат в электрощитке |
| `Retry` | Повторяет неудавшуюся операцию | Перезвонить, если абонент не ответил |
| `Bulkhead` | Изолирует ресурсы между потребителями | Водонепроницаемые отсеки корабля |
| `Rate Limiter` | Ограничивает частоту запросов | Турникет в метро |
| `Time Limiter` | Ограничивает ожидание завершения операции | Таймер на экзамене |
| `Fallback` | Предоставляет альтернативный ответ при сбое | Запасной выход |
| `Cache` | Возвращает кешированный результат при сбое | Копия документа |

Подробнее про каждый паттерн можно прочитать в [вопросах по распределённым системам](distributed-systems-interview.md).

**Разбор сценария.** Для склада отдельно задают число разрешений за период и число одновременно выполняющихся вызовов. Срок ожидания ограничивает клиентский таймер. Повтор нужен только для временного сбоя и безопасного вызова. При устойчивом отказе breaker закрывает допуск к зависимости, а продуктовый контракт определяет допустимый ответ пользователю.

## Q3. Чем отличается fault tolerance от fault avoidance?

**Условие**

```text
Команда добавила проверку схемы в CI. Во время работы независимый поставщик всё равно вернул 503, а карточка товара осталась доступной без дополнительных рекомендаций.
```

Это два дополняющих друг друга подхода к надёжности. **Fault avoidance** старается не допустить ошибок вообще (качественный код, тесты, ревью). **Fault tolerance** исходит из того, что сбои всё равно случатся, и заранее проектирует систему так, чтобы пережить их с минимальными последствиями.

| Характеристика | Fault Tolerance | Fault Avoidance |
|---------------|----------------|-----------------|
| **Подход** | Допускаем сбои, но минимизируем их последствия | Стараемся предотвратить сбои |
| **Философия** | "Сбои неизбежны" (Design for Failure) | "Пишем идеальный код" |
| **Инструменты** | `Circuit Breaker`, `Retry`, `Bulkhead` | Code review, тестирование, статический анализ |
| **Применимость** | Обязательно в распределённых системах | Везде, но недостаточно для распределённых систем |

В [микросервисной архитектуре](microservices-interview.md) одного `fault avoidance` недостаточно: количество точек отказа растёт вместе с числом сервисов и связей между ними, и какая-то из них рано или поздно откажет. Поэтому `fault tolerance` здесь не опция, а обязательное требование.

**Разбор сценария.** Проверка в CI снижает вероятность отправить дефектную схему. Показ карточки без рекомендаций сохраняет основную функцию уже после отказа другого компонента.

## Q4. (!) Что такое паттерн Circuit Breaker и какую проблему он решает?

**Условие**

```text
Клиент опрашивает один downstream. Таймаут попытки 2 с. После заполнения окна ошибок требуется перестать начинать новые обращения на 10 с и затем проверить восстановление.
```

**Circuit Breaker** (предохранитель) -- паттерн, который предотвращает каскадные сбои: после серии ошибок он "размыкает цепь" и перестаёт обращаться к неработающему сервису, давая ему время восстановиться.

**Проблема без `Circuit Breaker`** -- упавшая зависимость тянет за собой и вызывающую сторону:
- Сервис B не отвечает (упал или перегружен).
- Сервис A продолжает слать запросы и ждать таймаут (например, 30 сек).
- Потоки сервиса A блокируются ожиданием ответа.
- Пул потоков исчерпывается -- сервис A тоже перестаёт отвечать.
- Каскадный эффект распространяется по всей цепочке вызовов.

Корень проблемы в том, что слать запросы заведомо нерабочему сервису бессмысленно: они всё равно упадут по таймауту, но успеют занять ресурсы.

**С `Circuit Breaker`** -- бессмысленные вызовы отсекаются на стороне клиента:
- После достижения минимального числа учтённых результатов автомат открывается, если доля ошибок или медленных вызовов достигла порога. Уже выполняющиеся вызовы продолжают работу.
- Последующие вызовы **мгновенно завершаются с ошибкой** (fail fast), не обращаясь к сервису B и не занимая поток на ожидание.
- Через заданное время пропускается несколько "пробных" запросов, чтобы проверить, восстановился ли сервис.
- Если пробные запросы успешны -- circuit закрывается, и работа возобновляется.

Паттерн назван по аналогии с электрическим автоматом: при коротком замыкании автомат размыкает цепь, предотвращая пожар. Здесь точно так же -- размыкание цепи вызовов защищает систему от "возгорания".

**Разбор сценария.** Порог breaker решает, выдавать ли новое разрешение. Клиентский таймаут управляет ожиданием отдельного обращения, в том числе того, которое стартовало до открытия.

## Q5. (!) Какие состояния у Circuit Breaker и как происходят переходы между ними?

**Условие**

```text
Resilience4j 2.3.0. Начальное состояние CLOSED. COUNT_BASED: размер 6, минимум 4. Порог ошибок 50%, все вызовы быстрые. Первые четыре результата: ошибка, успех, ошибка, успех.
Пауза OPEN 10 с, автоматический переход выключен. В HALF_OPEN допускаются 2 пробы, таймер HALF_OPEN выключен. После паузы приходят три запроса. Первые два остаются незавершёнными до поступления третьего, затем обе пробы успешно завершаются.
```

```mermaid
flowchart LR
    A[Начало • CLOSED] --> B[Ошибка / успех / ошибка / успех]
    B --> C[Пауза 10 с]
    C --> D[Три запроса, первые два ещё выполняются]
```

`Circuit Breaker` -- это конечный автомат с тремя основными состояниями. Логика проста: пока всё хорошо -- пропускаем трафик; когда ошибок стало слишком много -- блокируем его на время; затем осторожно проверяем, не пора ли вернуться к нормальной работе.

```mermaid
stateDiagram-v2
    [*] --> CLOSED
    CLOSED --> OPEN: Достигнут порог ошибок или медленных вызовов
    OPEN --> HALF_OPEN: Истекла пауза, по запросу или автоматически
    HALF_OPEN --> CLOSED: Обе доли ниже порогов
    HALF_OPEN --> OPEN: Достигнут порог или истёк лимит HALF_OPEN
```

### Состояния:

**`CLOSED`** (замкнут -- нормальная работа): трафик идёт сквозь предохранитель к сервису.
- Все запросы проходят к целевому сервису.
- Результаты (успех/ошибка) записываются в скользящее окно (sliding window).
- Когда доля ошибок или медленных вызовов в окне достигает настроенного порога после `minimumNumberOfCalls` -- переход в `OPEN`.

**`OPEN`** (разомкнут -- защита): цепь разорвана, сервис изолирован.
- Все запросы **немедленно отклоняются** с исключением `CallNotPermittedException` -- реальный вызов не выполняется.
- Это и даёт эффект fail fast: клиент мгновенно получает ошибку вместо ожидания таймаута, а перегруженный сервис -- передышку.
- После `waitDurationInOpenState` (по умолчанию 60 с) следующий запрос пытается перевести автомат в `HALF_OPEN`. При `automaticTransitionFromOpenToHalfOpenEnabled=true` переход планируется без входящего вызова.

**`HALF_OPEN`** (полуоткрыт -- разведка боем): осторожная проверка, ожил ли сервис.
- Пропускается ограниченное число пробных запросов (`permittedNumberOfCallsInHalfOpenState`).
- После сбора результатов проб автомат закрывается, если обе доли ниже порогов. Равенство порогу ведёт к `OPEN`. Когда разрешения заняты, лишняя проба отклоняется. При `maxWaitDurationInHalfOpenState=0` принудительного возврата по времени нет.

**Разбор сценария.** После 4-го результата 2/4 = 50%, поэтому автомат открывается. После 10 с первый запрос переводит его в HALF_OPEN и занимает разрешение. Второй тоже стартует, третий получает CallNotPermittedException. Когда обе пробы завершились, доли равны нулю и автомат закрывается. [Resilience4j, CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker)

## Q6. Чем отличается count-based sliding window от time-based?

**Условие**

```text
Resilience4j 2.3.0, два независимых breaker в CLOSED. У A COUNT_BASED на 6 вызовов, у B TIME_BASED на 10 секунд. Минимум 4, порог ошибок 50%. В t=0,1,2,3 с прошли четыре успеха, в t=20,21 с два вызова завершились ошибкой. Медленных вызовов нет.
```

`Circuit Breaker` считает процент ошибок не по всей истории, а по **скользящему окну** последних вызовов. Разница между двумя типами окна -- в том, чем измеряется его размер: количеством вызовов или временем.

- **Count-based** -- "последние N вызовов". Окно сдвигается по мере учёта завершившихся вызовов. Подходит, когда нагрузка стабильна: N вызовов набираются за предсказуемое время.
- **Time-based** -- "вызовы за последние N секунд". Окно сдвигается по часам, независимо от трафика. Подходит при переменной нагрузке: даже редкие вызовы не "застревают" в окне надолго.

| Характеристика | Count-based | Time-based |
|---------------|-------------|------------|
| **Что считает** | Последние N вызовов | Вызовы за последние N секунд |
| **Параметр** | `slidingWindowSize` = число вызовов | `slidingWindowSize` = секунды |
| **Структура данных** | Кольцевой буфер (ring buffer) | Кольцевой буфер из N partial aggregation buckets |
| **Когда подходит** | Стабильная нагрузка | Переменная нагрузка |
| **Пример** | "Последние 100 вызовов" | "Вызовы за последние 60 секунд" |

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentByCount:
        slidingWindowType: COUNT_BASED
        slidingWindowSize: 100
        minimumNumberOfCalls: 20
        failureRateThreshold: 50
      paymentByTime:
        slidingWindowType: TIME_BASED
        slidingWindowSize: 60
        minimumNumberOfCalls: 20
        failureRateThreshold: 50
```

**Подводный камень**: `Circuit Breaker` не начнёт вычислять процент ошибок, пока не наберётся минимальное число вызовов (`minimumNumberOfCalls`, по умолчанию 100). Без этого порога одна-единственная ошибка при двух запросах дала бы 50% и сразу открыла предохранитель -- защита от таких ложных срабатываний на малом трафике и есть смысл параметра.

**Разбор сценария.** У A в окне все шесть результатов, 2/6 ошибок ниже порога. У B остались две ошибки. Они составили бы 100%, но двух учтённых вызовов недостаточно для сравнения с порогом, поэтому оба остаются CLOSED.

## Q7. Какие основные параметры конфигурации Circuit Breaker?

**Условие**

```text
Resilience4j 2.3.0. COUNT_BASED: размер 10, минимум 5. failureRateThreshold=50%, slowCallRateThreshold=80%, slowCallDurationThreshold=2s. Первые пять учтённых ответов успешны и заняли 2, 3, 4, 4 и 5 с. Как трактовать метрику и переход?
```

Параметры делятся на три смысловые группы: **когда открывать** (`failureRateThreshold`, `slowCallRateThreshold`, `slowCallDurationThreshold`), **на чём считать** (`slidingWindow*`, `minimumNumberOfCalls`) и **как восстанавливаться** (`waitDurationInOpenState`, `permittedNumberOfCallsInHalfOpenState`). Отдельно стоят `recordExceptions`/`ignoreExceptions` -- они определяют, какие исключения вообще считаются "ошибкой".

| Параметр | По умолчанию | Описание |
|----------|-------------|----------|
| `failureRateThreshold` | 50 (%) | Порог ошибок для перехода в `OPEN` |
| `slowCallRateThreshold` | 100 (%) | Порог медленных вызовов для перехода в `OPEN` |
| `slowCallDurationThreshold` | 60000 мс | Время, после которого вызов считается медленным |
| `slidingWindowType` | `COUNT_BASED` | Тип скользящего окна |
| `slidingWindowSize` | 100 | Размер окна (вызовы или секунды) |
| `minimumNumberOfCalls` | 100 | Мин. количество вызовов до расчёта процента |
| `waitDurationInOpenState` | 60000 мс | Время ожидания в `OPEN` перед переходом в `HALF_OPEN` |
| `permittedNumberOfCallsInHalfOpenState` | 10 | Число пробных вызовов в `HALF_OPEN` |
| `automaticTransitionFromOpenToHalfOpenEnabled` | false | Автоматический переход `OPEN` -> `HALF_OPEN` |
| `recordExceptions` | все исключения учитываются как ошибки | С явным списком совпавшие типы и их подтипы считаются ошибками, остальные учитываются как успех, если они не проигнорированы |
| `ignoreExceptions` | пусто | Совпавшие типы исключаются из обоих счётчиков даже при совпадении с `recordExceptions` |
| `maxWaitDurationInHalfOpenState` | `0` | Максимальное время в `HALF_OPEN`. Ноль отключает этот таймер |

```java
CircuitBreakerConfig config = CircuitBreakerConfig.custom()
    .failureRateThreshold(50)
    .slowCallRateThreshold(80)
    .slowCallDurationThreshold(Duration.ofSeconds(2))
    .waitDurationInOpenState(Duration.ofSeconds(30))
    .slidingWindowType(SlidingWindowType.COUNT_BASED)
    .slidingWindowSize(10)
    .minimumNumberOfCalls(5)
    .permittedNumberOfCallsInHalfOpenState(3)
    .recordExceptions(IOException.class, TimeoutException.class)
    .ignoreExceptions(BusinessException.class)
    .build();

CircuitBreaker circuitBreaker = CircuitBreaker.of("paymentService", config);
```

**Разбор сценария.** Медленными стали четыре вызова из пяти: ровно 2 с ещё не превышают slowCallDurationThreshold. Доля 80% достигает порога, поэтому breaker открывается при нулевой доле ошибок. Этот порог классифицирует завершившиеся вызовы и сам по себе не ограничивает ожидание.

## Q8. Что такое специальные состояния Circuit Breaker: DISABLED, FORCED_OPEN, METRICS_ONLY?

**Условие**

```text
Resilience4j 2.3.0. Для одного breaker оператор сравнивает DISABLED, FORCED_OPEN и METRICS_ONLY. В каждом режиме посылает одинаковую серию вызовов с ошибками выше порога и проверяет допуск, статистику и состояние.
```

Помимо трёх основных состояний (`CLOSED`/`OPEN`/`HALF_OPEN`), которыми автомат управляет сам, `Resilience4j` `CircuitBreaker` поддерживает три специальных -- их включают **вручную** для отладки, эксплуатации или поэтапного внедрения. В этих состояниях автоматические переходы по порогам не работают. При `DISABLED` и `FORCED_OPEN` обычные события вызовов и статистика исходов подавляются. Переходы состояния по-прежнему наблюдаемы.

| Состояние | Поведение | Применение |
|-----------|----------|------------|
| `DISABLED` | Все вызовы проходят, метрики не записываются | Отключение CB для отладки |
| `FORCED_OPEN` | Все вызовы отклоняются | Ручное отключение сервиса |
| `METRICS_ONLY` | Все вызовы проходят, метрики записываются, но CB никогда не открывается | Наблюдение перед включением |

`METRICS_ONLY` особенно полезен при внедрении `Circuit Breaker` на продакшне: можно сначала включить его в режиме наблюдения, собрать метрики, подобрать пороги, и только потом переключить в рабочий режим.

```java
// Принудительный переход в специальное состояние
circuitBreaker.transitionToDisabledState();
circuitBreaker.transitionToForcedOpenState();
circuitBreaker.transitionToMetricsOnlyState();
```

**Разбор сценария.** В DISABLED функция вызывается без учёта исходов. В FORCED_OPEN вызов отклоняется, состояние сохраняется. В METRICS_ONLY сервис получает все обращения, окно и события отражают сбой, автомат остаётся в этом режиме.

## Q9. (!) Как реализовать Circuit Breaker с помощью Resilience4j?

**Условие**

```text
В Java 17 есть Supplier<String> для чтения каталога. Вне Spring нужно повторно использовать один breaker. В Spring Boot 3.5 метод того же назначения вызывает другой бин. Настройки должны управлять экземпляром с именем catalog. Resilience4j 2.3.0.
```

Есть два пути. **Программный API** -- ручное создание `CircuitBreaker` и декорирование вызова; даёт полный контроль, нужен вне Spring или для нестандартной логики. **Аннотации Spring Boot** (`@CircuitBreaker`) -- декларативный путь: конфигурация выносится в `application.yml`, а fallback задаётся методом. При программном вызове переиспользуют один экземпляр на область защиты, например из `CircuitBreakerRegistry`. Создание нового breaker на каждый запрос обнулит окно.

### Программный API:

```java
// 1. Создаём CircuitBreaker с конфигурацией
CircuitBreakerConfig config = CircuitBreakerConfig.custom()
    .failureRateThreshold(50)
    .waitDurationInOpenState(Duration.ofSeconds(30))
    .slidingWindowSize(10)
    .minimumNumberOfCalls(5)
    .build();

CircuitBreaker circuitBreaker = CircuitBreaker.of("paymentService", config);

// 2. Декорируем вызов
Supplier<PaymentResponse> decoratedSupplier = CircuitBreaker
    .decorateSupplier(circuitBreaker, () -> paymentClient.processPayment(request));

// 3. Выполняем с fallback
PaymentResponse result;
try {
    result = decoratedSupplier.get();
} catch (CallNotPermittedException ex) {
    result = PaymentResponse.unavailable();
}
```

### Аннотации Spring Boot:

```java
@Service
public class PaymentService {

    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public PaymentResponse processPayment(PaymentRequest request) {
        return paymentClient.call(request);
    }

    private PaymentResponse paymentFallback(PaymentRequest request, Exception ex) {
        log.warn("Circuit breaker fallback for payment: {}", ex.getMessage());
        return PaymentResponse.unavailable();
    }
}
```

### Конфигурация в `application.yml`:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentService:
        slidingWindowSize: 10
        minimumNumberOfCalls: 5
        failureRateThreshold: 50
        waitDurationInOpenState: 30s
        permittedNumberOfCallsInHalfOpenState: 3
        automaticTransitionFromOpenToHalfOpenEnabled: true
```

**Разбор сценария.** Вне Spring создают экземпляр один раз и декорируют им Supplier. В Spring аннотация и YAML должны ссылаться на один и тот же name. Встроенная AOP-интеграция применяет аннотацию при вызове через прокси; внутренний вызов проверяется отдельно.

## Q10. (!) Что такое паттерн Retry и когда его применять?

**Условие**

```text
У чтения остатков общий дедлайн 250 мс. Первый вызов вернул 503 через 80 мс. Пауза 50 мс, лимит следующей попытки 100 мс. В отдельном случае POST заказа завершился таймаутом после отправки, ключа операции нет. Есть также ответ 422 на неверный артикул.
```

**Retry** -- паттерн, который автоматически повторяет неудавшуюся операцию заданное число раз. Ключевая идея: применять его только к **транзиентным ошибкам** -- кратковременным сбоям, которые проходят сами, поэтому повтор имеет шанс на успех.

**Когда применять** (ошибка временная -- повтор скорее всего пройдёт):
- Сетевые таймауты.
- HTTP 503 (Service Unavailable).
- HTTP 429 (Too Many Requests).
- Временная недоступность базы данных.
- Блокировки (deadlock) при конкурентном доступе.

**Когда НЕ применять** (повтор бесполезен или вреден -- причина не временная):
- Ошибки бизнес-логики и валидации (400 Bad Request, 422) -- те же входные данные дадут тот же отказ.
- Ошибки аутентификации/авторизации (401, 403) -- повтор не добавит прав.
- Длительные аварии -- здесь повторы только добивают лежащий сервис; нужен `Circuit Breaker`.

Эмпирическое правило: повторять стоит только то, что имеет шанс выполниться при следующей попытке. Если ответ детерминированно "нет" -- повтор лишь множит нагрузку.

```java
@Retry(name = "inventoryService", fallbackMethod = "inventoryFallback")
public InventoryResponse checkInventory(String sku) {
    return inventoryClient.getStock(sku);
}
```

**Важно**: после неоднозначного сбоя повторяют только операцию с безопасным повтором по контракту. Для мутации это может быть серверная дедупликация с тем же ключом; при доказанном откате можно начать новую транзакцию (подробнее в [вопросах по распределённым системам](distributed-systems-interview.md)).

**Разбор сценария.** Чтение можно повторить: 80 + 50 + 100 = 230 мс. Остаётся 20 мс на прочие расходы, поэтому бюджет измеряют по факту и ограничивают таймаут повторной попытки остатком. Для POST с неизвестным результатом требуется подтверждение исхода или безопасная серверная дедупликация. Неизменный запрос с 422 повторять бессмысленно. При 429/503 учитывайте допустимый Retry-After, если он есть и помещается в оставшийся бюджет. [AWS Builders Library](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/)

## Q11. (!) Какие стратегии backoff существуют для повторных попыток?

**Условие**

```text
Идемпотентное чтение ограничено 4 попытками по 40 мс и общим бюджетом 950 мс. Планировщик и сеть укладываются в эти оценки, дополнительные накладные расходы опущены. Начальная пауза 100 мс. Сравните постоянную паузу, прибавление 100 мс, удвоение и случайное отклонение.
```

**Backoff** -- это правило, по которому растёт пауза между повторами. Смысл паузы: дать перегруженному сервису время восстановиться, а не долбить его повторами вплотную. Чем агрессивнее растёт пауза, тем бережнее retry относится к сервису. На практике стандарт -- экспоненциальный backoff с jitter (пункт 3 ниже).

### 1. Fixed interval (фиксированный интервал)

Одинаковая задержка между попытками. Просто, но при массовом сбое все клиенты повторяют синхронно и держат сервис под постоянным давлением.

```
Попытка 1 → [1 сек] → Попытка 2 → [1 сек] → Попытка 3
```

### 2. Exponential backoff (экспоненциальная задержка)

Интервал растёт экспоненциально: `initialInterval * multiplier^(attempt-1)`. С каждой попыткой давление на сервис падает -- это даёт ему всё больше времени прийти в себя.

```
Попытка 1 → [1 сек] → Попытка 2 → [2 сек] → Попытка 3 → [4 сек] → Попытка 4
```

### 3. Exponential backoff with jitter (с рандомизацией)

К экспоненциальной задержке добавляется случайное отклонение, чтобы избежать "стадного эффекта" (thundering herd).

```
Попытка 1 → [1.2 сек] → Попытка 2 → [2.7 сек] → Попытка 3 → [3.9 сек]
```

### 4. Linear backoff (линейный рост)

Интервал растёт линейно.

```
Попытка 1 → [1 сек] → Попытка 2 → [2 сек] → Попытка 3 → [3 сек]
```

```java
// Resilience4j: экспоненциальная задержка с потолком
RetryConfig config = RetryConfig.custom()
    .maxAttempts(4)
    .intervalFunction(IntervalFunction.ofExponentialBackoff(
        Duration.ofMillis(500),  // initialInterval
        2.0,                      // multiplier
        Duration.ofSeconds(30)    // maxInterval
    ))
    .retryExceptions(IOException.class, TimeoutException.class)
    .ignoreExceptions(BusinessException.class)
    .build();

// С jitter (рандомизация)
RetryConfig configWithJitter = RetryConfig.custom()
    .maxAttempts(4)
    .intervalFunction(IntervalFunction.ofExponentialRandomBackoff(
        500,   // initialIntervalMillis
        2.0,   // multiplier
        0.5    // randomizationFactor
    ))
    .build();
```

**Разбор сценария.** На четыре попытки уходит до 160 мс выполнения и три паузы. При постоянной паузе максимум 460 мс, при линейной 760 мс, при удвоении 860 мс. С jitter проверяют верхние границы пауз: например, множитель до 1,5 может увеличить экспоненциальный сценарий до 1210 мс. MaxAttempts не контролирует общий дедлайн.

## Q12. Что такое jitter и зачем он нужен в стратегии retry?

**Условие**

```text
Тысяча клиентов одновременно получили временный 503 и собираются повторить безопасное чтение. Каждый планирует первую паузу 1 с. Сервис выдерживает тот же средний поток, но не одновременную волну из тысячи вызовов.
```

**Jitter** -- добавление случайного отклонения к задержке между повторными попытками. Нужен, чтобы повторы разных клиентов не синхронизировались и не били по сервису волнами.

### Проблема без jitter (thundering herd, "стадный эффект"):

Сам по себе exponential backoff не спасает, если клиенты стартовали синхронно. Допустим, 1000 клиентов одновременно получили ошибку и используют одинаковый backoff:
- Через 1 сек -- все 1000 клиентов повторяют запрос одновременно.
- Ещё через 2 с приходит вторая волна, то есть на третьей секунде от начала.
- Каждая волна снова перегружает сервис ровно в тот момент, когда он пытается встать -- восстановление не наступает.

### С jitter:

Запросы "размазываются" по времени, что даёт сервису возможность восстановиться:

```
Клиент A: 0.8 сек → 2.1 сек → 4.5 сек
Клиент B: 1.2 сек → 1.9 сек → 3.8 сек  
Клиент C: 0.9 сек → 2.5 сек → 4.1 сек
```

Формула с jitter: `delay = baseDelay * multiplier^(retryNumber - 1) * (1 + random(-factor, +factor))`

В `Resilience4j` jitter реализуется через `IntervalFunction.ofExponentialRandomBackoff()`:

```yaml
resilience4j:
  retry:
    instances:
      paymentService:
        maxAttempts: 3
        waitDuration: 500ms
        enableExponentialBackoff: true
        exponentialBackoffMultiplier: 2
        enableRandomizedWait: true
        randomizedWaitFactor: 0.5
```

**Разбор сценария.** Если каждому клиенту независимо выбрать коэффициент в диапазоне 0,5–1,5, первая пауза разойдётся по интервалу 0,5–1,5 с. Число запланированных повторов само по себе не меняется. Глобальный бюджет повторов ограничивает их объём отдельно. [Resilience4j 2.3.0, настройка интервалов](https://github.com/resilience4j/resilience4j/blob/v2.3.0/resilience4j-framework-common/src/main/java/io/github/resilience4j/common/retry/configuration/CommonRetryConfigurationProperties.java)

## Q13. Как настроить Retry в Resilience4j?

**Условие**

```text
Resilience4j 2.3.0. Для идемпотентного чтения maxAttempts=3, waitDuration=50ms. Сетевое IOException разрешено повторять; BusinessValidationException исключено. Каждая попытка занимает не более 40 мс, общий дедлайн 250 мс. Заглушка даёт IOException, IOException, затем успех.
```

Ключевые настройки: `maxAttempts` (сколько всего попыток, включая первую), `waitDuration` и стратегия backoff, а также фильтры исключений (`retryExceptions`/`ignoreExceptions`) и условие по результату (`retryOnResult`). Как и `Circuit Breaker`, `Retry` конфигурируется программно или через аннотацию `@Retry` + `application.yml`.

### Программный API:

```java
RetryConfig config = RetryConfig.<PaymentResponse>custom()
    .maxAttempts(3)
    .waitDuration(Duration.ofMillis(500))
    .retryOnResult(response -> response.getStatus() == 503)
    .retryExceptions(IOException.class, TimeoutException.class)
    .ignoreExceptions(BusinessValidationException.class)
    .failAfterMaxAttempts(true)
    .build();

Retry retry = Retry.of("paymentService", config);

// Декорирование вызова
CheckedSupplier<PaymentResponse> decoratedSupplier = Retry.decorateCheckedSupplier(
    retry, () -> paymentClient.processPayment(request)
);

PaymentResponse result = decoratedSupplier.get(); // вызывающий код обрабатывает Throwable по контракту CheckedSupplier
```

### Аннотации Spring Boot:

```java
@Service
public class PaymentService {

    @Retry(name = "paymentService", fallbackMethod = "retryFallback")
    public PaymentResponse processPayment(PaymentRequest request) {
        return paymentClient.call(request);
    }

    private PaymentResponse retryFallback(PaymentRequest request, Exception ex) {
        log.warn("Payment lookup failed: {}", ex.getClass().getSimpleName());
        return PaymentResponse.error("Service temporarily unavailable");
    }
}
```

### Конфигурация в `application.yml`:

```yaml
resilience4j:
  retry:
    instances:
      paymentService:
        maxAttempts: 3
        waitDuration: 500ms
        enableExponentialBackoff: true
        exponentialBackoffMultiplier: 2
        retryExceptions:
          - java.io.IOException
          - java.util.concurrent.TimeoutException
        ignoreExceptions:
          - com.example.BusinessException
```

**Разбор сценария.** В примере будет ровно три фактические попытки и две паузы, максимум 220 мс. Ошибка валидации завершается после первого вызова. failAfterMaxAttempts относится к исчерпанию попыток по неудовлетворительному результату предиката, тогда библиотека выдаёт MaxRetriesExceededException. Если попытки исчерпаны исключениями, наружу уходит последнее исключение. В Spring YAML условие результата можно задать классом retryOnResultPredicate.

## Q14. (!) Что такое паттерн Bulkhead и какую проблему он решает?

**Условие**

```text
У сервиса 60 потоков на два независимых клиентских пути. Склад удерживает поток до 2 с при сбое. По требованиям склад может занимать не более 20 потоков, каталог должен продолжить обработку. В оба пути поступают запросы одновременно.
```

```mermaid
flowchart LR
    A[Вход] --> B[Общий пул • 60 потоков]
    B --> C[Склад • ожидание до 2 с]
    B --> D[Каталог • независимый путь]
```

**Bulkhead** (переборка) -- паттерн изоляции ресурсов: он ограничивает число одновременных вызовов к каждой зависимости, чтобы одна медленная зависимость не выела все потоки приложения и не утянула за собой остальных.

Название пришло из кораблестроения: корпус разделён на **водонепроницаемые отсеки** (bulkheads), и пробоина в одном отсеке не топит весь корабль. Здесь та же идея -- каждый сервис получает свой "отсек" ресурсов, и затопление одного не распространяется на другие.

Проблема, которую он решает: по умолчанию все исходящие вызовы делят один общий пул потоков. Стоит одной зависимости начать отвечать по 30 секунд -- и все потоки уходят на ожидание именно её, а вызовы ко всем остальным (исправным) сервисам встают в очередь и тоже начинают падать.

```mermaid
graph TB
    subgraph "Без Bulkhead"
        A1[Все запросы] --> P1[Общий пул потоков 200]
        P1 --> S1[Сервис A]
        P1 --> S2[Сервис B ❌ медленный]
        P1 -.->|Все 200 потоков заняты<br>ожиданием Сервиса B| S3[Сервис C недоступен]
    end

    subgraph "С Bulkhead"
        A2[Все запросы] --> P2[Пул A: 50 потоков]
        A2 --> P3[Пул B: 50 потоков]
        A2 --> P4[Пул C: 50 потоков]
        P2 --> S4[Сервис A ✅]
        P3 --> S5[Сервис B ❌]
        P4 --> S6[Сервис C ✅]
    end
```

Без `Bulkhead`: медленный Сервис B может занять все потоки, и сервисы A и C тоже станут недоступны. С `Bulkhead`: каждый сервис получает свою "квоту" ресурсов, а влияние сбоя ограничено выделенным ресурсом. Общие ресурсы, например база или входной пул, по-прежнему требуют контроля.

**Разбор сценария.** Ограничение пути склада до 20 разрешений оставляет до 40 потоков общему входу для каталога при условии немедленного отказа сверх лимита и отсутствия других потребителей. Длительное ожидание семафора в том же входном пуле способно израсходовать этот запас.

## Q15. (!) Чем отличается Thread Pool Bulkhead от Semaphore Bulkhead?

**Условие**

```text
Resilience4j 2.3.0. Семафор допускает 2 вызова, ожидание 0 мс. У альтернативы отдельный пул core=2, max=3, очередь 1. Пять задач подаются последовательно, ни одна ещё не завершилась. Исходный вызов приходит с потока http-1.
```

`Resilience4j` предлагает две реализации `Bulkhead`, и различие у них принципиальное -- в том, **в каком потоке выполняется вызов**.

- **Semaphore Bulkhead** -- просто счётчик (семафор) разрешений. Вызов идёт в потоке вызывающего кода; семафор лишь не пускает больше N параллельных вызовов. Дёшево, без переключения потоков -- но изоляции потоков нет.
- **Thread Pool Bulkhead** -- выделяет зависимости отдельный пул потоков. Вызов уходит в этот пул, поэтому медленная зависимость "съедает" только свои потоки и не может занять чужие. Цена -- overhead на переключение потоков и асинхронный результат.

| Характеристика | Semaphore Bulkhead | Thread Pool Bulkhead |
|---------------|-------------------|---------------------|
| **Механизм** | Ограничивает число параллельных вызовов через семафор | Выделяет отдельный пул потоков |
| **Изоляция** | Вызовы выполняются в потоке вызывающего кода | Вызовы выполняются в отдельном пуле |
| **Overhead** | Минимальный (без переключения потоков) | Есть overhead на context switch |
| **Возврат** | Исходный тип вызова. Для `CompletionStage` есть отдельная обёртка | API возвращает `CompletionStage`; Spring-аспект `THREADPOOL` ожидает тип, совместимый с `CompletionStage` |
| **Очередь ожидания** | `maxWaitDuration` -- сколько ждать разрешения | `queueCapacity` -- размер очереди задач |
| **Когда использовать** | Реактивные/неблокирующие вызовы | Блокирующие вызовы (JDBC, HTTP) |

### Semaphore Bulkhead:

```java
BulkheadConfig config = BulkheadConfig.custom()
    .maxConcurrentCalls(25)
    .maxWaitDuration(Duration.ofMillis(500))
    .build();

Bulkhead bulkhead = Bulkhead.of("paymentService", config);
```

### Thread Pool Bulkhead:

```java
ThreadPoolBulkheadConfig config = ThreadPoolBulkheadConfig.custom()
    .maxThreadPoolSize(10)
    .coreThreadPoolSize(5)
    .queueCapacity(20)
    .keepAliveDuration(Duration.ofMillis(100))
    .build();

ThreadPoolBulkhead bulkhead = ThreadPoolBulkhead.of("paymentService", config);
```

Семафор отклоняет вызов при истечении ожидания разрешения. Пул отклоняет задачу, когда она не помещается в очередь и предельное число рабочих потоков уже достигнуто. При вызове через Spring `THREADPOOL` проверяйте исключительное завершение возвращённого этапа, если ошибка представлена им.

**Разбор сценария.** Семафор пропускает два вызова в потоках, которые их подали, остальные три получают отказ. У пула задачи 1 и 2 создают основные worker, 3-я попадает в очередь, 4-я занимает дополнительный worker при полной очереди. 5-я отклоняется. Возвращаемый асинхронный результат не означает, что работа ушла в common pool. [Resilience4j, Bulkhead](https://resilience4j.readme.io/docs/bulkhead)

## Q16. Как настроить Bulkhead в Resilience4j?

**Условие**

```text
Spring Boot 3.5, Resilience4j 2.3.0. Для синхронного catalog нужен семафор на 25 вызовов с ожиданием 0 мс. Для legacy нужна отдельная очередь 20 и пул core=5, max=10; его метод может возвращать CompletionStage. Оба метода вызываются через Spring-прокси.
```

Тип задаётся параметром `type` аннотации (`SEMAPHORE` или `THREADPOOL`), а параметры -- в `application.yml`, причём для каждого типа свой раздел: `bulkhead` для семафорного и `thread-pool-bulkhead` для пулового.

### Аннотация:

```java
@Bulkhead(name = "paymentService", fallbackMethod = "bulkheadFallback",
          type = Bulkhead.Type.SEMAPHORE)
public PaymentResponse processPayment(PaymentRequest request) {
    return paymentClient.call(request);
}

private PaymentResponse bulkheadFallback(PaymentRequest request, BulkheadFullException ex) {
    return PaymentResponse.tooManyRequests();
}
```

### Конфигурация в `application.yml`:

```yaml
resilience4j:
  bulkhead:
    instances:
      paymentService:
        maxConcurrentCalls: 25
        maxWaitDuration: 0ms
  thread-pool-bulkhead:
    instances:
      paymentService:
        maxThreadPoolSize: 10
        coreThreadPoolSize: 5
        queueCapacity: 20
        keepAliveDuration: 100ms
```

**Разбор сценария.** Аннотация с SEMAPHORE применяет лимит к исходному методу, THREADPOOL переносит его исполнение в выделенный executor и требует совместимого возвращаемого типа. Для второго метода можно вернуть completedFuture уже после выполнения работы внутри выделенного потока; запуск ещё одного планировщика не нужен.

## Q17. (!) Что такое Rate Limiter и какие алгоритмы используются?

**Условие**

```text
На входе лимит 100 запросов на календарную секунду. В 0,990 с поступает 100 запросов, в 1,010 с ещё 100. Сравните фиксированное и точное скользящее окно; для token bucket известны ёмкость 100 и пополнение 100 токенов/с.
```

**Rate Limiter** -- паттерн, ограничивающий количество запросов за единицу времени. Важно не путать его с `Bulkhead`: `Bulkhead` ограничивает число **одновременных** вызовов (сколько "в полёте" прямо сейчас), а `Rate Limiter` -- **частоту** вызовов (сколько штук за период), независимо от того, завершились ли предыдущие.

### Основные алгоритмы:

Алгоритмы отличаются тем, как они "нарезают" время и как относятся к всплескам (burst):

**1. Fixed Window (фиксированное окно)**
- Делит время на фиксированные интервалы (например, 1 минута)
- Считает запросы в текущем окне
- Минус: скачок на границе окон (100 запросов в конце одного окна и 100 в начале следующего дают 200 за 20 мс в сценарии)

**2. Sliding Window (скользящее окно)**
- Использует скользящее окно для более точного подсчёта
- Устраняет проблему границ фиксированного окна
- Более ресурсоёмкий

**3. Token Bucket**
- Токены добавляются в "ведро" с фиксированной скоростью
- Каждый запрос потребляет один токен
- Если токенов нет -- запрос отклоняется или ждёт
- Позволяет "всплески" (burst) при накопленных токенах

**4. Leaky Bucket**
- Запросы добавляются в очередь фиксированного размера
- Обрабатываются с постоянной скоростью
- Сглаживает всплески нагрузки

`Resilience4j` `RateLimiter` использует вариант **fixed window** для локального экземпляра. Разрешения обновляются по циклам; ожидание допуска ограничено `timeoutDuration`. Это не глобальная квота для нескольких реплик.

**Разбор сценария.** Фиксированное окно допускает оба всплеска, точное скользящее окно оставляет предыдущие 100 запросов в своей истории, поэтому второй всплеск отклоняется. Полное ведро допускает первые 100, а за 20 мс при непрерывной модели пополнения восстановятся два токена. Реализации с дискретным пополнением могут отличаться на границе.

## Q18. Как настроить Rate Limiter в Resilience4j?

**Условие**

```text
Resilience4j 2.3.0, локальный AtomicRateLimiter: 10 разрешений за цикл 1 с, timeoutDuration=500ms. Десять разрешений текущего цикла заняты. В независимых прогонах одиночный 11-й вызов приходит за 200 или за 800 мс до следующего цикла. Других потребителей нет.
```

### Программный API:

```java
RateLimiterConfig config = RateLimiterConfig.custom()
    .limitForPeriod(10)              // макс. 10 вызовов за период
    .limitRefreshPeriod(Duration.ofSeconds(1))  // период обновления
    .timeoutDuration(Duration.ofMillis(500))     // сколько ждать разрешения
    .build();

RateLimiter rateLimiter = RateLimiter.of("apiService", config);

Supplier<Response> decoratedSupplier = RateLimiter
    .decorateSupplier(rateLimiter, () -> apiClient.call());
```

### Аннотация:

```java
@RateLimiter(name = "apiService", fallbackMethod = "rateLimitFallback")
public Response callExternalApi(Request request) {
    return apiClient.call(request);
}

private Response rateLimitFallback(Request request, RequestNotPermitted ex) {
    return Response.tooManyRequests("Rate limit exceeded, try again later");
}
```

### Конфигурация в `application.yml`:

```yaml
resilience4j:
  ratelimiter:
    instances:
      apiService:
        limitForPeriod: 10
        limitRefreshPeriod: 1s
        timeoutDuration: 500ms
        registerHealthIndicator: true
        eventConsumerBufferSize: 50
```

При превышении лимита выбрасывается `RequestNotPermitted`.

**Разбор сценария.** При 200 мс одиночный вызов может дождаться зарезервированного разрешения; при 800 мс ожидание выходит за бюджет и вызов отклоняется с RequestNotPermitted. timeoutDuration относится к получению допуска, а не к длительности работы после допуска. [Resilience4j, RateLimiter](https://resilience4j.readme.io/docs/ratelimiter)

## Q19. Что такое Time Limiter и зачем он нужен?

**Условие**

```text
Resilience4j 2.3.0, Java 17. Клиент начал удалённую операцию и ждёт CompletableFuture через decorateCompletionStage. timeoutDuration=100ms, cancelRunningFuture=true. Через 100 мс результата нет. У downstream нет протокола явной отмены.
```

**Time Limiter** ограничивает время ожидания результата `Future` или `CompletionStage`. По истечении срока вызывающий код получает таймаут; отмена `Future` зависит от настройки и не гарантирует прекращения внешней работы. Транспортные таймауты клиента нужны отдельно.

**Зачем он нужен, если есть таймауты HTTP-клиента** -- `Time Limiter` работает на уровне бизнес-операции, а не транспорта:
- Единая политика таймаутов на уровне операции, а не на каждый HTTP-клиент по отдельности.
- Применим к Future/CompletionStage для работы с БД, очередью или расчётом, если вызов обёрнут в поддерживаемый асинхронный контракт.
- Естественно комбинируется с другими паттернами `Resilience4j` и даёт метрики/события.

```java
TimeLimiterConfig config = TimeLimiterConfig.custom()
    .timeoutDuration(Duration.ofSeconds(3))
    .cancelRunningFuture(true)  // политика блокирующего API для Future
    .build();

TimeLimiter timeLimiter = TimeLimiter.of("paymentService", config);
```

### Аннотация:

```java
@TimeLimiter(name = "paymentService", fallbackMethod = "timeoutFallback")
public CompletableFuture<PaymentResponse> processPayment(PaymentRequest request) {
    return paymentAsyncClient.call(request);
}

private CompletableFuture<PaymentResponse> timeoutFallback(
        PaymentRequest request, TimeoutException ex) {
    return CompletableFuture.completedFuture(PaymentResponse.timeout());
}
```

```yaml
resilience4j:
  timelimiter:
    instances:
      paymentService:
        timeoutDuration: 3s
        cancelRunningFuture: true
```

В Spring 6-аспекте Resilience4j 2.3.0 `@TimeLimiter` поддерживает `CompletionStage`, включая `CompletableFuture`. Для `Mono` и `Flux` нужен `resilience4j-reactor`. Синхронный метод можно ограничить средствами его клиента, а при выносе в executor нужно отдельно определить ёмкость и отмену.

**Разбор сценария.** В блокирующем API decorateFutureSupplier библиотека ждёт через Future.get(timeout) и при указанной настройке вызывает cancel(true) по таймауту. У FutureTask это запрос на прерывание, обработчик должен на него отреагировать. В ветке CompletionStage 2.3.0 таймер завершает CompletableFuture с TimeoutException и не вызывает cancel(true). Поток и удалённая операция могут продолжить работу. Сам CompletableFuture также не умеет таким флагом прерывать породившее его вычисление. [Resilience4j 2.3.0, TimeLimiterImpl](https://github.com/resilience4j/resilience4j/blob/v2.3.0/resilience4j-timelimiter/src/main/java/io/github/resilience4j/timelimiter/internal/TimeLimiterImpl.java)

## Q20. (!) Что такое Fallback и как его правильно реализовать?

**Условие**

```text
Чтение каталога временно завершилось таймаутом. В кеше цена товара на 3 минуты старше текущего времени; карточка допускает возраст до 5 минут с отметкой времени. В отдельном запросе таймаут оплаты произошёл после отправки команды, результат неизвестен.
```

**Fallback** -- запасной ответ, который возвращается при сбое основного вызова вместо проброса ошибки наверх. Это ключевой элемент graceful degradation: вместо "всё сломалось" пользователь получает упрощённый, но рабочий результат.

Главный вопрос при проектировании fallback -- **что отдать вместо реального ответа**. Варианты ранжируются по тому, насколько они близки к настоящим данным.

### Типы fallback:

**1. Явное представление недоступных полей:**
```java
private ProductResponse productFallback(String id, Exception ex) {
    return ProductResponse.builder()
        .id(id)
        .name("Товар временно недоступен")
        .price(null) // контракт DTO: цена неизвестна
        .available(false)
        .build();
}
```

**2. Кэшированное значение:**
```java
private ProductResponse cachedFallback(String id, Exception ex) {
    var snapshot = productCache.getIfPresent(id);
    if (snapshot == null || snapshot.age().compareTo(Duration.ofMinutes(5)) > 0) {
        return ProductResponse.unavailable(id);
    }
    return ProductResponse.fromSnapshot(snapshot);
}
```

**3. Вызов альтернативного сервиса:**
```java
private ProductResponse alternativeServiceFallback(String id, Exception ex) {
    return backupProductService.getProduct(id);
}
```

**4. Пустой ответ (для некритичных данных):**
```java
private List<Recommendation> recommendationsFallback(String userId, Exception ex) {
    return Collections.emptyList(); // страница отобразится без рекомендаций
}
```

### Правила реализации fallback в Resilience4j:

- Fallback-метод должен иметь **ту же сигнатуру** плюс `Exception` (или конкретный тип исключения) как последний параметр
- Метод ищут в типе целевого бина с учётом иерархии; имя указывает на метод цели, а не на другой Spring-бин
- Может быть несколько fallback-ов для разных типов исключений

```java
@CircuitBreaker(name = "payment", fallbackMethod = "paymentFallback")
public PaymentResponse pay(PaymentRequest req) { ... }

// Специфичный fallback для таймаутов
private PaymentResponse paymentFallback(PaymentRequest req, TimeoutException ex) {
    return PaymentResponse.timeout();
}

// Общий fallback для остальных ошибок
private PaymentResponse paymentFallback(PaymentRequest req, Exception ex) {
    return PaymentResponse.unavailable();
}
```

**Разбор сценария.** Карточка может показать цену из снимка с меткой времени. Для оплаты нужна явная неопределённость результата и проверка статуса операции, пока не установлено, выполнена ли команда. Маппинг исключений в мягкий ответ должен сохранять эти различия.

## Q21. (!) Что такое Resilience4j и чем он лучше Netflix Hystrix?

**Условие**

```text
Команда переносит Java 17 / Spring Boot 3.5 приложение с Hystrix. Старый клиент использует HystrixCommand, таймаут и выделенный пул. В новом стеке доступен Resilience4j 2.3.0; требуется сохранить изоляцию и наблюдаемость.
```

**Resilience4j** -- легковесная библиотека отказоустойчивости для Java в функциональном стиле (паттерны навешиваются декораторами, без наследования). Пришла на замену `Netflix Hystrix`, который перешёл в maintenance mode в 2018 году.

Отдельные модули позволяют подключать нужные паттерны; есть интеграции со Spring Boot, Micrometer и Reactor. В Resilience4j 2.x обязательной зависимости от Vavr нет. Hystrix остаётся в режиме сопровождения и использует другую модель API. Выбор зависит от версии Java и проекта.

| Характеристика | Resilience4j | Netflix Hystrix |
|---------------|-------------|-----------------|
| **Статус** | Активно развивается | Maintenance mode с 2018 |
| **Зависимости** | Vavr не обязателен в 2.x | Зависимости и API семейства Hystrix |
| **Подход** | Функциональный (декораторы) | Наследование (`HystrixCommand`) |
| **Модульность** | Отдельные модули (бери только нужное) | Монолит |
| **Spring Boot** | Нативная поддержка (стартер) | Через Spring Cloud Netflix |
| **Конфигурация** | `application.yml` + Java Config | Archaius properties |
| **Метрики** | Micrometer (Prometheus, Grafana) | Hystrix Dashboard |
| **Изоляция** | Semaphore и Thread Pool bulkhead | Thread Pool и Semaphore isolation |
| **Reactive** | Поддержка `Reactor`, `RxJava2/3` | Только `RxJava 1` |
| **Java version** | Java 17+ (v2.x) | Java 8 |

Spring Cloud Netflix Hystrix был удалён из Spring Cloud 2020.x, и `Resilience4j` стал рекомендуемой заменой.

**Разбор сценария.** В этом стеке декораторы заменяют классы команд. Срок, очередь, место исполнения и метрики сравнивают явно. При переходе на Resilience4j 3.x отдельно проверяют JDK: эта ветка требует Java 21. [Resilience4j, версии](https://github.com/resilience4j/resilience4j/releases)

## Q22. Какие модули входят в Resilience4j?

**Условие**

```text
Java 17, Resilience4j 2.3.0. Библиотека без Spring использует только breaker и повтор; WebFlux-сервис применяет те же паттерны к Mono и экспортирует метрики через Micrometer. Какие группы зависимостей понадобятся каждому?
```

Главная идея модульности: каждый паттерн -- отдельный артефакт, и тянуть всю библиотеку не нужно. Условно модули делятся на **сами паттерны** (CircuitBreaker, Retry, Bulkhead, RateLimiter, TimeLimiter, Cache), **интеграции со Spring/метриками** (Spring Boot Starter, Micrometer) и **поддержку реактивных стеков** (Reactor, RxJava3).

| Модуль | Артефакт | Назначение |
|--------|---------|-----------|
| `CircuitBreaker` | `resilience4j-circuitbreaker` | Предохранитель |
| `Retry` | `resilience4j-retry` | Повторные попытки |
| `Bulkhead` | `resilience4j-bulkhead` | Изоляция ресурсов |
| `RateLimiter` | `resilience4j-ratelimiter` | Ограничение частоты |
| `TimeLimiter` | `resilience4j-timelimiter` | Ограничение по времени |
| `Cache` | `resilience4j-cache` | Кэширование результатов |
| `Spring Boot Starter` | `resilience4j-spring-boot3` | Автоконфигурация для Spring Boot 3 |
| `Micrometer` | `resilience4j-micrometer` | Интеграция с Micrometer для метрик |
| `Reactor` | `resilience4j-reactor` | Поддержка Project Reactor |
| `RxJava3` | `resilience4j-rxjava3` | Поддержка RxJava 3 |

Модули можно подключать независимо -- нет необходимости тянуть всю библиотеку:

```groovy
// build.gradle
dependencies {
    implementation 'io.github.resilience4j:resilience4j-circuitbreaker:2.3.0'
    implementation 'io.github.resilience4j:resilience4j-retry:2.3.0'
}
```

**Разбор сценария.** Минимальный клиент может подключить только circuitbreaker и retry. Для реактивных операторов добавляют reactor, для метрик micrometer. Стартер Boot 3 подтягивает интеграцию Micrometer транзитивно в 2.3.0, поэтому проверьте граф зависимостей перед добавлением дубликатов.

## Q23. Как интегрировать Resilience4j со Spring Boot?

**Условие**

```text
Spring Boot 3.5, Resilience4j 2.3.0. Метод вызывается как из другого бина через прокси, так и через this из того же класса. В YAML задан именованный breaker paymentService. Требуются аннотация и метрики в Actuator.
```

Интеграция в четыре шага: подключить стартер (и обязательно `spring-boot-starter-aop` -- без него аннотации не работают), описать инстансы в `application.yml`, навесить аннотации на методы и при желании смотреть состояние через Actuator-эндпоинты.

### 1. Подключить зависимость:

```groovy
// build.gradle (Spring Boot 3.5)
dependencies {
    implementation 'io.github.resilience4j:resilience4j-spring-boot3:2.3.0'
    implementation 'org.springframework.boot:spring-boot-starter-aop' // обязательно для аннотаций
    implementation 'org.springframework.boot:spring-boot-starter-actuator' // для метрик
}
```

### 2. Настроить в `application.yml`:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentService:
        slidingWindowSize: 10
        failureRateThreshold: 50
        waitDurationInOpenState: 30s
  retry:
    instances:
      paymentService:
        maxAttempts: 3
        waitDuration: 500ms
        retryExceptions:
          - com.example.TransientPaymentReadException
  bulkhead:
    instances:
      paymentService:
        maxConcurrentCalls: 25
```

### 3. Использовать аннотации:

```java
@Service
@Slf4j
public class PaymentService {

    @Retry(name = "paymentService", fallbackMethod = "fallback")
    @CircuitBreaker(name = "paymentService")
    @Bulkhead(name = "paymentService")
    public PaymentResponse getPayment(PaymentRequest request) {
        return paymentClient.getStatus(request);
    }

    private PaymentResponse fallback(PaymentRequest request, Exception ex) {
        log.warn("Fallback triggered: {}", ex.getMessage());
        return PaymentResponse.unavailable();
    }
}
```

### 4. Actuator endpoints:

```
GET /actuator/circuitbreakers      -- состояния всех CB
GET /actuator/circuitbreakerevents -- события CB
GET /actuator/retries              -- состояния retry
GET /actuator/retryevents          -- события retry
GET /actuator/bulkheads            -- состояния bulkhead
GET /actuator/ratelimiters         -- состояния rate limiter
```

**Разбор сценария.** Для применения аспектов нужен AOP и вызов через прокси. Вызов this обходит прокси, поэтому такой путь не использует правила аннотации. Для метрик понадобятся Actuator либо явно настроенный реестр и, для Prometheus, соответствующий экспортёр. [Resilience4j, Spring Boot](https://resilience4j.readme.io/docs/getting-started-3)

## Q24. (!) В каком порядке применяются паттерны отказоустойчивости?

**Условие**

```text
Resilience4j 2.3.0, Spring Boot 3.5. Один проксируемый метод с Retry, CircuitBreaker, RateLimiter, TimeLimiter и Bulkhead возвращает CompletionStage. Порядок аспектов не переопределён, fallback отсутствует. Первая попытка дала временную ошибку, подходящую фильтру Retry; лимит попыток 2.
```

```mermaid
flowchart LR
    A[Другой Spring-бин] --> B[Прокси • пять аспектов]
    B --> C[CompletionStage • временная ошибка первой попытки]
```

Когда на одном методе висит несколько аннотаций, важно, в какой последовательности они оборачивают вызов. В `Resilience4j` порядок аспектов по умолчанию следующий (от внешнего слоя к внутреннему); пользовательский порядок задают свойствами доступных аспектов или явной композицией. В 2.3.0 порядок аспекта Bulkhead фиксирован в конфигурационном классе.

```
Retry → CircuitBreaker → RateLimiter → TimeLimiter → Bulkhead → Function
```

Читать цепочку нужно "снаружи внутрь": `Retry` оборачивает всё остальное, а `Bulkhead` стоит ближе всех к самому вызову. Если смотреть от функции наружу, слои применяются так:
1. **`Bulkhead`** -- ближе всех к вызову: проверяет, есть ли свободный слот; если лимит исчерпан, дальше внутрь не идём.
2. **`TimeLimiter`** -- ограничивает ожидание результата вложенной цепочки на одну попытку.
3. **`RateLimiter`** -- ограничивает частоту вызовов.
4. **`CircuitBreaker`** -- проверяет, не открыт ли circuit, и записывает результат в окно.
5. **`Retry`** -- самый внешний слой: оборачивает всю цепочку и при ошибке повторяет её целиком.

```mermaid
graph LR
    R[Retry] --> CB[CircuitBreaker]
    CB --> RL[RateLimiter]
    RL --> TL[TimeLimiter]
    TL --> BH[Bulkhead]
    BH --> F[Функция]
```

**Почему такой порядок важен:**
- `Retry` снаружи `CircuitBreaker` -- повторная попытка может увидеть, что circuit уже открыт, и сразу получить `CallNotPermittedException`
- `Bulkhead` внутри -- каждая retry-попытка проверяет наличие свободных ресурсов
- Если нужен другой порядок, используйте программный API с явным декорированием или настройте порядок аспектов

```java
// Кастомный порядок через программный API
Supplier<Response> decorated = Decorators.ofSupplier(() -> service.call())
    .withBulkhead(bulkhead)
    .withCircuitBreaker(circuitBreaker)
    .withRetry(retry)
    .decorate();
```

**Разбор сценария.** Внешний Retry повторяет вход во всю цепочку. Если обе попытки допущены, каждая получает свои разрешения rate limiter и bulkhead и собственный срок ожидания. Если breaker открылся после первой попытки, вторая остановится у него. Общий срок серии ограничивают отдельно. [Resilience4j 2.3.0, аспекты Spring 6](https://github.com/resilience4j/resilience4j/tree/v2.3.0/resilience4j-spring6/src/main/java/io/github/resilience4j/spring6)

## Q25. Как комбинировать Circuit Breaker и Retry?

**Условие**

```text
Чтение идемпотентно. Retry допускает 3 попытки для IOException, пауза 50 мс, общий бюджет 300 мс. Breaker в CLOSED, COUNT_BASED 2, минимум 2, порог ошибок 50%, в окне один успех. Первый вызов даёт IOException; из OPEN нет выхода в пределах бюджета. Сравните оба порядка.
```

```mermaid
flowchart LR
    A[Окно • один успех] --> B[Первый вызов • IOException]
    B --> C[Следующая попытка • после 50 мс]
    C --> D[Если допущена • downstream вернёт успех]
```

Комбинация `Circuit Breaker` + `Retry` -- самая распространённая, и на собеседовании любят спрашивать про их взаимодействие. Связка работает так: `Retry` повторяет вызов, а `Circuit Breaker` следит, не пора ли вообще прекратить попытки. При внешнем Retry каждая попытка запрашивает разрешение у breaker. Учёт результата зависит от допуска и классификации исхода.

```mermaid
sequenceDiagram
    participant Client
    participant Retry
    participant CircuitBreaker
    participant Service

    Client->>Retry: Запрос
    Retry->>CircuitBreaker: Попытка 1
    CircuitBreaker->>Service: Вызов (CB CLOSED)
    Service-->>CircuitBreaker: Ошибка 500
    CircuitBreaker-->>Retry: IOException

    Retry->>CircuitBreaker: Попытка 2 (после backoff)
    CircuitBreaker->>Service: Вызов (CB CLOSED)
    Service-->>CircuitBreaker: OK 200
    CircuitBreaker-->>Retry: Успех
    Retry-->>Client: Результат
```

**Ключевые моменты:**

1. Каждая разрешённая попытка может дать результат для окна. Если CB открылся на попытке 2, следующий запрос разрешения получит `CallNotPermittedException`. Это отказ в допуске, а не ошибка вызова downstream
2. `Retry` **не должен** повторять при `CallNotPermittedException` -- circuit открыт не просто так:

```java
RetryConfig retryConfig = RetryConfig.custom()
    .maxAttempts(3)
    .waitDuration(Duration.ofMillis(500))
    .ignoreExceptions(CallNotPermittedException.class) // не повторять, если CB открыт
    .retryExceptions(IOException.class, TimeoutException.class)
    .build();
```

3. Суммарная нагрузка: если `maxAttempts=3` и таких клиентов много, то число обращений к зависимости может вырасти до трёх на исходный запрос. `CircuitBreaker` отсекает вызовы после открытия. До этого нагрузку ограничивает собственный бюджет повторов.

**Разбор сценария.** При Retry(CircuitBreaker(call)) одна ошибка дополняет окно до 1/2 и открывает breaker. Следующая попытка получает отказ в разрешении без HTTP-вызова. При CircuitBreaker(Retry(call)) breaker даёт серии одно разрешение и учитывает её конечный результат. Например, успех второй попытки записывается как один успех, при этом downstream получил два вызова. Политика отказа в допуске и правила учёта исключений настраиваются отдельно.

## Q26. Как комбинировать несколько паттернов с помощью аннотаций Resilience4j?

**Условие**

```text
Spring Boot 3.5, Resilience4j 2.3.0, аспекты в штатном порядке. Метод с @Retry, @CircuitBreaker, @RateLimiter и @Bulkhead вызывается через прокси. Первый вызов отклонён лимитером. RequestNotPermitted исключён из Retry. Сравните размещение fallback на Retry и RateLimiter.
```

Несколько аннотаций просто навешиваются на один метод -- они применяются в порядке аспектов из Q24, который можно настроить. Тонкость в едином fallback: внешний fallback получает исключение, которое дошло до него после обработки внутренних слоёв, поэтому внутри полезно разветвлять ответ по типу исключения (`CallNotPermittedException` -- circuit открыт, `RequestNotPermitted` -- сработал rate limiter, `BulkheadFullException` -- кончились слоты).

```java
@Service
public class OrderService {

    @Retry(name = "orderService", fallbackMethod = "orderFallback")
    @CircuitBreaker(name = "orderService")
    @RateLimiter(name = "orderService")
    @Bulkhead(name = "orderService", type = Bulkhead.Type.SEMAPHORE)
    public OrderResponse createOrder(OrderRequest request) {
        return orderClient.create(request);
    }

    private OrderResponse orderFallback(OrderRequest request, Exception ex) {
        if (ex instanceof CallNotPermittedException) {
            return OrderResponse.serviceUnavailable();
        }
        if (ex instanceof RequestNotPermitted) {
            return OrderResponse.tooManyRequests();
        }
        if (ex instanceof BulkheadFullException) {
            return OrderResponse.systemOverloaded();
        }
        return OrderResponse.serviceUnavailable();
    }
}
```

Для команды заказа настройка ниже предполагает атомарную дедупликацию на принимающей стороне. Один ключ идёт с каждой повторной попыткой.

### Конфигурация для всех паттернов

```yaml
resilience4j:
  circuitbreaker:
    instances:
      orderService:
        slidingWindowSize: 10
        failureRateThreshold: 50
        waitDurationInOpenState: 30s
        ignoreExceptions:
          - io.github.resilience4j.ratelimiter.RequestNotPermitted
          - io.github.resilience4j.bulkhead.BulkheadFullException
  retry:
    instances:
      orderService:
        maxAttempts: 3
        waitDuration: 500ms
        retryExceptions:
          - com.example.TransientOrderException
        ignoreExceptions:
          - io.github.resilience4j.circuitbreaker.CallNotPermittedException
          - io.github.resilience4j.ratelimiter.RequestNotPermitted
          - io.github.resilience4j.bulkhead.BulkheadFullException
  ratelimiter:
    instances:
      orderService:
        limitForPeriod: 50
        limitRefreshPeriod: 1s
        timeoutDuration: 0ms
  bulkhead:
    instances:
      orderService:
        maxConcurrentCalls: 20
        maxWaitDuration: 0ms
```

**Разбор сценария.** Внешний fallback у Retry видит RequestNotPermitted после быстрого выхода из повтора. Fallback у внутреннего RateLimiter, вернувший обычное значение, меняет то, что увидят внешний breaker и Retry. Если он нужен для всей цепочки, держите по одному месту преобразования ошибки и явно определяйте фильтры записи и повтора.

## Q27. Что такое Spring Cloud Circuit Breaker?

**Условие**

```text
Spring Boot 3.5 и Spring Cloud Circuit Breaker 3.3. Приложение должно вызывать зависимость через единый factory API. Сейчас используется Resilience4j. Команда рассматривает переход на другой backend и хочет понять, что придётся проверить заново.
```

**Spring Cloud Circuit Breaker** предоставляет единый API для выполнения вызова через выбранную реализацию. Это уменьшает привязку прикладного кода к конкретной библиотеке, но смена реализации всё равно требует проверки конфигурации и поведения.

В Spring Cloud Circuit Breaker 3.3 доступны Resilience4j и Spring Retry. Линейка 5.1 также документирует backend Spring Framework Retry. Пример ниже относится к 3.3 с Resilience4j.

```java
// Spring Cloud Circuit Breaker API
@Service
public class PaymentService {

    private final CircuitBreakerFactory circuitBreakerFactory;

    public PaymentResponse processPayment(PaymentRequest request) {
        return circuitBreakerFactory.create("paymentService")
            .run(
                () -> paymentClient.call(request),           // основной вызов
                throwable -> PaymentResponse.unavailable()    // fallback
            );
    }
}
```

### Настройка с Resilience4j backend:

```java
@Configuration
public class CircuitBreakerConfiguration {

    @Bean
    public Customizer<Resilience4JCircuitBreakerFactory> defaultCustomizer() {
        return factory -> factory.configureDefault(id ->
            new Resilience4JConfigBuilder(id)
                .circuitBreakerConfig(CircuitBreakerConfig.custom()
                    .slidingWindowSize(10)
                    .failureRateThreshold(50)
                    .build())
                .timeLimiterConfig(TimeLimiterConfig.custom()
                    .timeoutDuration(Duration.ofSeconds(3))
                    .build())
                .build()
        );
    }
}
```

**Когда использовать Spring Cloud CB vs Resilience4j напрямую:**
- `Spring Cloud CB` -- если нужен общий API в приложении Spring Cloud
- `Resilience4j` напрямую -- если нужен полный набор паттернов (`Retry`, `Bulkhead`, `RateLimiter`), которые не представлены как общий контракт factory API. Resilience4j backend Spring Cloud CB отдельно поддерживает интеграцию Bulkhead при наличии нужного модуля

**Разбор сценария.** Основной run остаётся вызовом общего интерфейса. Типы конфигурации, исключения, таймауты и изоляция зависят от backend; их сверяют при замене реализации. Готовый factory использует имена экземпляров из настроек выбранного backend. [Spring Cloud Circuit Breaker 3.3](https://docs.spring.io/spring-cloud-circuitbreaker/reference/3.3/index.html)

## Q28. Почему Netflix Hystrix считается устаревшим?

**Условие**

```text
Приложение переезжает со Spring Cloud Hoxton и Hystrix на Spring Cloud 2020.0. Сейчас важны таймаут, режим изоляции и кэш команды. Какие гарантии нужно перенести явно?
```

`Netflix Hystrix` был пионером `Circuit Breaker` в Java, но в ноябре 2018 года Netflix перевёл его в **maintenance mode** -- новых фич не будет, только критические правки. Решение о сопровождении относится к библиотеке Hystrix. Паттерны ограничений, изоляции и пробного допуска применяются и в новых стеках.

**Причины перехода:**
1. **Netflix перешёл на адаптивный подход** -- вместо статических порогов используется adaptive concurrency limits
2. **Модель API** -- `HystrixCommand` обычно использует наследование; миграция на декораторы и аннотации требует адаптации кода
3. **Зависимость от Archaius** -- тяжёлая библиотека конфигурации
4. **Изоляция** -- Hystrix поддерживает и Thread Pool, и Semaphore isolation; их настройки и семантика отличаются от Resilience4j
5. **RxJava 1** -- устаревшая версия реактивных расширений

**Путь миграции:**
- `HystrixCommand` -> аннотации `@CircuitBreaker` / `@Retry` / `@Bulkhead` `Resilience4j`
- `HystrixDashboard` -> Micrometer + Prometheus + Grafana
- `HystrixRequestCache` -> заново определить область жизни ключа и кэша. Общий кэш не сохраняет семантику request-scoped кэширования автоматически
- `Hystrix Thread Pool` -> `ThreadPoolBulkhead` или `Semaphore Bulkhead`

Spring Cloud Netflix Hystrix был **удалён** из Spring Cloud начиная с версии `2020.0` (Ilford).

**Разбор сценария.** При миграции тестируют обнаружение порога и восстановление, таймаут и отмену, заполнение пула, доступность fallback и срок жизни кэша. Историческое удаление модуля из линейки Spring Cloud не означает, что в старом приложении выключился уже подключённый Hystrix. [Netflix, Hystrix](https://github.com/Netflix/Hystrix)

## Q29. (!) Как мониторить паттерны отказоустойчивости?

**Условие**

```text
У одного локального breaker серия state=open равна 1, rate отклонённых вызовов 35/с, rate выполненных 2/с. В соседнем окне bulkhead занят полностью. Нужно отличить отказ в допуске от ошибок реальных исходящих попыток.
```

Мониторинг строится на двух источниках: **метрики** (`Resilience4j` отдаёт их через Micrometer в Prometheus -- для дашбордов и алертов) и **Actuator-эндпоинты** (для просмотра текущего состояния и событий в реальном времени). Главное, за чем следить, -- состояние circuit breaker'ов, доля ошибок и заполненность bulkhead'ов.

### Метрики Resilience4j через Micrometer:

```groovy
dependencies {
    implementation 'io.github.resilience4j:resilience4j-micrometer' // версия из BOM проекта
    implementation 'io.micrometer:micrometer-registry-prometheus'
}
```

### Ключевые метрики Circuit Breaker:

| Метрика | Описание |
|---------|----------|
| `resilience4j_circuitbreaker_state` | Отдельная серия с тегом `state`; 1 — это состояние активно, 0 — нет |
| `resilience4j_circuitbreaker_calls_seconds_count` | Количество вызовов |
| `resilience4j_circuitbreaker_calls_seconds_sum` | Суммарное время вызовов |
| `resilience4j_circuitbreaker_failure_rate` | Текущий процент ошибок |
| `resilience4j_circuitbreaker_calls_total{kind="not_permitted"}` | Отклонённые вызовы в примере экспорта Prometheus |

### Ключевые метрики Retry, Bulkhead, Rate Limiter:

| Метрика | Описание |
|---------|----------|
| `resilience4j_retry_calls` | Вызовы по тегу `kind`; имя с суффиксом зависит от типа метрики и экспорта |
| `resilience4j_bulkhead_available_concurrent_calls` | Свободные слоты в Bulkhead |
| `resilience4j_ratelimiter_available_permissions` | Доступные разрешения Rate Limiter |

### Пример Grafana dashboard:

Настройте алерты на:
- `resilience4j_circuitbreaker_state{state="open"} == 1` -- circuit breaker открыт
- `resilience4j_circuitbreaker_failure_rate > 30` -- растёт процент ошибок
- `resilience4j_bulkhead_available_concurrent_calls == 0` -- bulkhead заполнен
- серия retry с тегом `kind="failed.with.retry"` растёт -- ретраи не помогают

### Spring Boot Actuator endpoints:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: circuitbreakers, circuitbreakerevents, retries, retryevents,
                 bulkheads, ratelimiters, health, prometheus
  health:
    circuitbreakers:
      enabled: true
```

**Разбор сценария.** Серия состояния показывает OPEN у конкретного имени и реплики. Отказы допуска считаются отдельно, поскольку эти попытки не получили ответ downstream. Для алерта нужны продолжительность, знаменатель, доля ошибок клиентского пути и SLO. Суффиксы и теги экспорта сверяйте по scrape конкретного реестра.

## Q30. Как тестировать паттерны отказоустойчивости?

**Условие**

```text
На изолированной HTTP-заглушке GET возвращает 500, 500, 200. Retry ограничен тремя попытками, breaker в CLOSED с минимумом 5, fallback срабатывает после Retry. Сравните такой интеграционный тест с тестом декорированного Supplier без Spring.
```

Тестирование идёт на трёх уровнях. **Unit-тесты** проверяют логику самого паттерна на маленьких порогах (например, что circuit открывается после N ошибок). **Интеграционные тесты** с WireMock эмулируют поведение реальной зависимости -- ошибки, медленные ответы -- и проверяют, что retry и fallback срабатывают на полном Spring-стеке. Отдельно стоит проверка **порядка** срабатывания паттернов.

### Unit-тесты Circuit Breaker:

```java
@Test
void shouldOpenCircuitAfterFailures() {
    CircuitBreakerConfig config = CircuitBreakerConfig.custom()
        .slidingWindowSize(5)
        .minimumNumberOfCalls(5)
        .failureRateThreshold(50)
        .waitDurationInOpenState(Duration.ofSeconds(10))
        .build();

    CircuitBreaker circuitBreaker = CircuitBreaker.of("test", config);

    // Декорируем функцию, которая всегда бросает исключение
    Supplier<String> failingSupplier = CircuitBreaker.decorateSupplier(
        circuitBreaker, () -> { throw new RuntimeException("Fail"); }
    );

    // Генерируем 5 ошибок
    for (int i = 0; i < 5; i++) {
        assertThatThrownBy(failingSupplier::get)
            .isInstanceOf(RuntimeException.class)
            .hasMessage("Fail");
    }

    // Circuit должен открыться
    assertThat(circuitBreaker.getState()).isEqualTo(CircuitBreaker.State.OPEN);

    // Следующий вызов должен быть отклонён
    assertThatThrownBy(failingSupplier::get)
        .isInstanceOf(CallNotPermittedException.class);
}
```

### Интеграционные тесты с WireMock

URL клиента указывает на тестовый порт. HTTP 500 преобразуется в повторяемое исключение, `maxAttempts=3`. Для проверки двух сценариев журнал WireMock сбрасывается между тестами.

```java
@SpringBootTest
@AutoConfigureWireMock(port = 0)
class PaymentServiceResilienceTest {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private CircuitBreakerRegistry circuitBreakerRegistry;

    @BeforeEach
    void resetBreaker() {
        circuitBreakerRegistry.circuitBreaker("paymentService").reset();
    }

    @Test
    void shouldRetryOnServerError() {
        // Первые 2 вызова -- 500, третий -- 200
        stubFor(get("/api/payment/123")
            .inScenario("retry")
            .whenScenarioStateIs(STARTED)
            .willReturn(serverError())
            .willSetStateTo("SECOND_CALL"));

        stubFor(get("/api/payment/123")
            .inScenario("retry")
            .whenScenarioStateIs("SECOND_CALL")
            .willReturn(serverError())
            .willSetStateTo("THIRD_CALL"));

        stubFor(get("/api/payment/123")
            .inScenario("retry")
            .whenScenarioStateIs("THIRD_CALL")
            .willReturn(okJson("{\"status\":\"OK\"}")));

        PaymentResponse response = paymentService.getPayment("123");

        assertThat(response.getStatus()).isEqualTo("OK");
        verify(3, getRequestedFor(urlEqualTo("/api/payment/123")));
    }

    @Test
    void shouldUseFallbackWhenCircuitOpen() {
        // Принудительно открываем circuit
        circuitBreakerRegistry.circuitBreaker("paymentService")
            .transitionToForcedOpenState();

        PaymentResponse response = paymentService.getPayment("123");

        assertThat(response.getStatus()).isEqualTo("UNAVAILABLE");
        verify(0, getRequestedFor(urlEqualTo("/api/payment/123")));
    }
}
```

### Тестирование порядка паттернов:

Сопоставляйте события и реальное число обращений к заглушке. При необходимости используйте `@MockitoSpyBean` из Spring Framework 6.2 для наблюдения за отдельным бином. Для тестов, меняющих настройки или состояние, создавайте свежий registry либо сбрасывайте общий breaker и журнал запросов между тестами.

**Разбор сценария.** Интеграционная проверка подтверждает три HTTP-вызова и отсутствие fallback после успешного третьего ответа. При FORCED_OPEN отдельный тест проверяет ноль обращений. Тест Supplier доказывает работу порогов и допуска библиотеки, но не проверяет AOP, декодирование HTTP 500 и WireMock-трассу.

## Q31. Что такое graceful degradation?

**Условие**

```text
Страница товара обязана показывать цену и возможность заказа. Рекомендации необязательны; при сбое персонализации продукт допускает популярные позиции из локального снимка. Цены и данные заказа по-прежнему доступны.
```

**Graceful degradation** (плавная деградация) -- подход, при котором система продолжает работать с пониженной функциональностью, а не падает целиком из-за отказа одной её части. Идея: пользователь скорее простит отсутствие рекомендаций, чем недоступность всего сайта.

### Примеры:

| Сервис | Полная функциональность | Деградированный режим |
|--------|------------------------|-----------------------|
| Рекомендации | Персональные рекомендации ML | Популярные товары из кэша |
| Поиск | Полнотекстовый с фасетами | Поиск по названию из базы |
| Оплата | Онлайн-оплата | "Оплата при получении" |
| Рейтинги | Актуальные рейтинги | Рейтинги из последнего снапшота |
| Корзина | Персистентная корзина | Корзина в сессии/localStorage |

### Реализация с Resilience4j:

```java
@CircuitBreaker(name = "recommendations", fallbackMethod = "degradedRecommendations")
public List<Product> getRecommendations(String userId) {
    return mlRecommendationService.getPersonalized(userId);
}

private List<Product> degradedRecommendations(String userId, Exception ex) {
    log.warn("ML recommendations unavailable, falling back to popular items");
    return popularProductsCache.getTopProducts(10);
}
```

Graceful degradation -- это не только технический паттерн, но и **продуктовое решение**: нужно заранее определить, какие части системы критичны, а какие можно временно упростить. Подробнее о проектировании отказоустойчивых систем в [вопросах по распределённым системам](distributed-systems-interview.md).

**Разбор сценария.** Страница продолжает обслуживаться с общим списком. Изменение ограничено необязательной функцией; цену и подтверждение заказа по-прежнему получают из источника с обычными гарантиями.

## Q32. (!) Что такое chaos engineering и зачем он нужен?

**Условие**

```text
Изолированный стенд с синтетическим трафиком 20 запросов/с. Базовые p99 карточки 120 мс, ошибки 0,1%. Требование при задержке необязательной зависимости: p99 ≤ 300 мс и ошибки ≤ 1%. Изменять можно только одну заглушку на срок до 60 с.
```

**Chaos engineering** -- дисциплина, в которой сбои вносят в систему **намеренно и контролируемо**, чтобы найти скрытые слабые места раньше, чем их найдёт реальная авария. Логика парадоксальна, но верна: чтобы быть уверенным в устойчивости, надо регулярно ломать систему самому. Термин популяризирован Netflix (инструмент `Chaos Monkey`).

### Принципы chaos engineering:

1. **Определите "нормальное поведение"** -- базовые метрики (latency, error rate, throughput)
2. **Сформулируйте гипотезу** -- "если упадёт сервис X, fallback вернёт кэшированные данные"
3. **Внедрите сбой** на изолированной заглушке, например задержку ответа
4. **Сравните с гипотезой** -- система повела себя как ожидалось?
5. **Минимизируйте blast radius** -- начинайте с минимального воздействия

### Инструменты:

| Инструмент | Уровень | Описание |
|-----------|---------|----------|
| `Chaos Monkey for Spring Boot` | Приложение | Латентность, исключения в Spring-бинах |
| `Litmus Chaos` | Kubernetes | Удаление подов, сетевые разрывы |
| `Gremlin` | Инфраструктура | Коммерческое решение, широкий спектр сбоев |
| `Toxiproxy` | Сеть | Эмуляция задержек и разрывов TCP |

Настройка задержки Spring-бина приведена в [Q42](#q42-какие-инструменты-chaos-engineering-применяются-для-spring-boot).

**Разбор сценария.** На стенде ведут контрольную серию без задержки и серию с фиксированной задержкой только у заглушки рекомендаций. Гипотеза проверяется по p99 и доле ошибок карточки при том же потоке. После 60 с либо при первом нарушении заданных порогов задержку автоматически снимают и проверяют возврат метрик к базе. Одновременно измеряют обращения к заглушке, чтобы отличить сработавшую деградацию от прекращения тестового трафика. [Principles of Chaos Engineering](https://principlesofchaos.org/)

## Q33. Как проектировать идемпотентные retry-операции?

**Условие**

```text
В транзакции создания заказа зафиксированы ключ k7, хеш нормализованной команды и заказ 123. Ответ потерян. Поступают два повтора от того же клиента: с k7 и тем же телом, затем с k7 и другой суммой. Другие записи с k7 запрещены уникальным ограничением.
```

**Идемпотентность** -- свойство операции, при котором несколько одинаковых запросов имеют тот же ожидаемый эффект, что и один. Ответы могут отличаться. Возврат прежнего результата по ключу является дополнительной гарантией API. Без неё `Retry` опасен: он может превратить один успешный заказ в два.

### Проблема:

Коварство в том, что retry не отличает "не выполнилось" от "выполнилось, но ответ потерялся". Первый вызов мог **успешно отработать на сервере**, а сбой произошёл уже при передаче ответа клиенту. Клиент видит ошибку, повторяет запрос -- и создаёт дубликат.

```
Клиент → Сервер: "Создай заказ"
Сервер: создаёт заказ #123 ✅
Сервер → Клиент: ответ "OK" ❌ (сетевой сбой)
Клиент → Сервер: Retry "Создай заказ"
Сервер: создаёт заказ #124 ← ДУБЛИКАТ!
```

### Решения:

**1. Idempotency Key:**

Сервер атомарно резервирует ключ операции и сверяет его с параметрами запроса. Результат первой обработки сохраняют вместе с ключом; повтор получает тот же результат или статус ещё выполняющейся операции. Ограничение уникальности в хранилище и транзакция закрывают гонку между параллельными запросами. Простая пара «найти ключ, затем создать заказ» без атомарности этого не гарантирует.

**2. Используйте идемпотентные HTTP-методы** где возможно:
- `GET`, `PUT`, `DELETE` -- идемпотентны по спецификации
- `POST` не идемпотентен по умолчанию. Безопасный повтор требует явной гарантии приложения, например дедупликации по `Idempotency-Key`

**3. Проверяй-и-записывай (Check-and-Set):**
```sql
UPDATE accounts
SET balance = balance - 100, version = version + 1
WHERE id = ? AND version = ?
```

**4. Естественные идемпотентные операции:**
- `SET status = 'PAID'` -- идемпотентно (повтор ничего не меняет)
- `INCREMENT counter` -- НЕ идемпотентно (повтор увеличит дважды)

В примере с версией повтор использует прежнюю ожидаемую версию. Если она уже сменилась, обновятся ноль строк. Это не показывает, была ли применена именно первая попытка. Для возврата её результата нужна запись операции.

Подробнее об идемпотентности в [вопросах по распределённым системам](distributed-systems-interview.md).

**Разбор сценария.** Тот же ключ и та же команда возвращают заказ 123. При несовпадении хеша сервер отклоняет повтор как конфликт контракта. Для параллельных повторов нужная граница атомарности включает и бизнес-запись, и ключ. Если эффект удалённый, нужна дедупликация на принимающей стороне или способ надёжно установить итог; локальная запись сама по себе не закрывает разрыв. [RFC 9110, Идемпотентность](https://www.rfc-editor.org/rfc/rfc9110#section-9.2.2)

## Q34. (!) Как организовать health checks для Kubernetes liveness/readiness проб?

**Условие**

```text
Kubernetes 1.37, Spring Boot 3.5; Deployment обслуживается через обычный Service. Запуск занимает 90 с. После старта Pod может временно утратить готовность; отдельный дефект вызывает невосстановимое зависание JVM. Общая БД может отказать сразу у всех реплик. Рассмотрите три пробы и последствия.
```

```mermaid
flowchart LR
    A[Запуск • 90 с] --> B[Процесс начал работу]
    B --> C[Возможна потеря готовности]
    B --> D[Отдельный сценарий • JVM зависла]
```

**Health checks** -- механизм, которым приложение сообщает Kubernetes о своём состоянии, чтобы оркестратор знал, что с подом делать. Ключевое -- понимать разницу между пробами: каждая отвечает на свой вопрос и провоцирует своё действие.

- **Liveness probe** (`/actuator/health/liveness`) -- жив ли процесс? Провал → kubelet перезапускает контейнер в Deployment после достижения `failureThreshold` (лечение через рестарт).
- **Readiness probe** (`/actuator/health/readiness`) -- готов ли принимать трафик? Провал → под исключается из балансировки, но **не** перезапускается (временно недоступен, скоро вернётся).
- **Startup probe** -- приложение ещё стартует? До её успеха kubelet не запускает liveness и readiness. Достижение порога ошибок startup у Deployment приводит к перезапуску контейнера.

Главное не перепутать liveness и readiness: рестарт не лечит отвалившуюся БД, а исключение из балансировки бесполезно при deadlock внутри процесса.

**Spring Boot Actuator + Kubernetes:**

```yaml
# application.yml
management:
  health:
    livenessState:
      enabled: true
    readinessState:
      enabled: true
  endpoint:
    health:
      probes:
        enabled: true
```

```yaml
# Kubernetes deployment.yaml
livenessProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
  initialDelaySeconds: 30
  periodSeconds: 10
  failureThreshold: 3

readinessProbe:
  httpGet:
    path: /actuator/health/readiness
    port: 8080
  initialDelaySeconds: 10
  periodSeconds: 5
  failureThreshold: 3

startupProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
  failureThreshold: 30    # 30 * 10s = 300s для slow startup
  periodSeconds: 10
```

**Кастомная проверка:** дополнительный `HealthIndicator` добавляют в нужную группу только после решения, какой отказ должен исключать экземпляр из трафика. Проверку общей БД нельзя автоматически включать в liveness или readiness всех pod.

**Разница liveness vs readiness:**

```mermaid
stateDiagram-v2
    [*] --> Starting: Pod started
    Starting --> NotReady: Startup probe OK
    Ready --> NotReady: Readiness fails
    NotReady --> Ready: Readiness succeeds
    Ready --> Restarting: Liveness fails\n(deadlock detected)
    Restarting --> Starting: Container restart
    note right of NotReady: Трафик не идёт,\nпод не убивают
    note right of Restarting: Kubernetes\nперезапускает контейнер
```

**Правило:** liveness не должна падать из-за общей внешней зависимости. Readiness показывает способность экземпляра обслуживать трафик; включать в неё БД и downstream нужно осознанно. Если общая зависимость недоступна всем pod, их одновременное исключение может ухудшить ситуацию.

**Разбор сценария.** Startup даёт приложению бюджет старта. Затем readiness управляет допуском в штатный трафик Service, а liveness лечит локальное зависание рестартом контейнера. Общий отказ БД не лечится рестартом. Если часть функций остаётся доступной, общую БД не добавляют в readiness без осознанного решения отключить этот трафик. [Kubernetes 1.37, жизненный цикл Pod](https://v1-37.docs.kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle/)

## Q35. Что такое graceful shutdown и как его реализовать в Spring Boot?

**Условие**

```text
Spring Boot 3.5 с embedded Tomcat, shutdown=graceful. Kubernetes 1.37, общий grace 45 с, preStop занимает 5 с; измеренная задержка отвода новых запросов до 4 с. После TERM веб-фаза до 25 с, остальные фазы и выход процесса суммарно до 10 с. Сигнал доставлен JVM. Что укладывается в бюджет?
```

```mermaid
sequenceDiagram
    participant K as Kubernetes
    participant P as Контейнер
    K->>P: Запрошено завершение, бюджет 45 с
    Note over K,P: preStop 5 с, отвод трафика до 4 с
    Note over P: Веб-фаза до 25 с, прочие фазы и выход до 10 с
```

**Graceful shutdown** -- завершение приложения, при котором оно сначала дорабатывает текущие запросы и аккуратно закрывает соединения, а не обрывается на полуслове. Особенно важно при деплое и масштабировании, когда поды перезапускаются постоянно.

**Проблема при остановке** -- обновление маршрутов и завершение процесса происходят не мгновенно. Без достаточного времени на обработку текущих запросов часть клиентов может получить ошибку.

**Встроенная поддержка Spring Boot.** В линейках 3.4 и 3.5 graceful shutdown включён по умолчанию для поддерживаемых встроенных серверов. В 3.3 для включения его задают явно.

```yaml
# application.yml
server:
  shutdown: graceful

spring:
  lifecycle:
    timeout-per-shutdown-phase: 25s  # бюджет каждой фазы Spring lifecycle
```

**Kubernetes:** Сначала настройте достаточный `terminationGracePeriodSeconds`. `preStop` с задержкой нужен только после проверки конкретного маршрута трафика и задержки обновления endpoints; он расходует общий grace period.

```yaml
# Фрагмент spec.template.spec
terminationGracePeriodSeconds: 45
containers:
  - name: app
    image: example.invalid/demo/app:1.0
    lifecycle:
      preStop:
        exec:
          command: ["sh", "-c", "sleep 5"]
```

**Последовательность graceful shutdown в Spring Boot:**

```mermaid
sequenceDiagram
    participant K8s as Kubernetes
    participant App as Spring Boot App
    participant LB as Load Balancer

    par Обновление маршрута
        K8s->>LB: Pod terminating
    and Завершение контейнера
        K8s->>App: preStop hook, если настроен
        K8s->>App: SIGTERM после preStop
        App->>App: Reject new requests
        App->>App: Wait for in-flight requests (phase up to 25s)
        App->>App: Close DB connections, consumers
        App->>K8s: Process exited
    end
```

Kafka-потребители и другие фоновые задачи требуют отдельной проверки времени остановки. Если их жизненный цикл уже управляется Spring-контейнером, дополнительный обработчик закрытия может дублировать штатную остановку.

**Разбор сценария.** Общий бюджет расходуется с начала завершения. В примере 5 + 25 + 10 = 40 с, запас 5 с. Отвод трафика и локальное завершение идут параллельно, а TERM следует после preStop. Таймаут Spring применяется к фазе, поэтому число и длительность остальных фаз важны. Медленные запросы за границей веб-фазы и процесс за границей Kubernetes grace не гарантированно завершатся штатно. [Spring Boot 3.5, Graceful Shutdown](https://docs.spring.io/spring-boot/3.5/reference/web/graceful-shutdown.html)

## Q36. (!) Что такое Hedged Request и когда его применять?

**Условие**

```text
Безопасное чтение идёт на A в t=0. Порог hedge 60 мс, общий дедлайн 200 мс. Лимит: одна дополнительная попытка на независимую реплику B; токен доступен. A ответит в t=160 мс, B отвечает за 40 мс. При штатной нагрузке порога достигают 3% чтений, есть запас 5%.
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant A as Реплика A
    participant B as Реплика B
    C->>A: Чтение, t=0
    Note over C,B: Порог 60 мс, безопасный повтор, токен доступен
    Note over A,B: A отвечает в t=160 мс, B отвечает за 40 мс от старта
```

**Hedged Request** (застрахованный запрос) -- паттерн борьбы с хвостовыми задержками (tail latency). Идея: не ждать медленный инстанс до конца, а подстраховаться -- если ответа нет за пороговое время, отправить такой же запрос на другой инстанс и взять тот ответ, что придёт первым. После выбора подходящего ответа клиент прекращает ожидание остальных попыток; отмена обработки на сервере не гарантирована.

**Проблема, которую он решает** -- редкие, но болезненные "хвосты": p99-латентность заметно выше медианы из-за GC-пауз, перегрузки отдельных инстансов, сетевых флуктуаций. Большинству запросов быстро, но невезучим -- очень медленно, и именно они портят SLA. Hedged request "страхует" клиента от попадания на конкретный затормозивший инстанс.

```mermaid
sequenceDiagram
    participant Client
    participant S1 as Service Instance 1 (slow)
    participant S2 as Service Instance 2

    Client->>S1: Request
    Note over Client,S1: Ждём выбранный hedge delay...
    Client->>S2: Hedged Request (если S1 не ответил)
    S2-->>Client: Подходящий ответ ← победитель
    Client->>S1: Cancel (если S1 ещё обрабатывает)
```

**Реализация:** клиент запускает вторую попытку после выбранного порога на независимом инстансе, если первая ещё не дала подходящий ответ. Завершение одной попытки с ошибкой не должно автоматически проиграть второй успешной. После выбора ответа клиент отменяет ненужное ожидание и учитывает, что удалённая работа могла продолжиться. Для этого нужны ограничение параллелизма и бюджет на дополнительные запросы.

**Когда применять:**

| Условие | Хедж нужен | Хедж не нужен |
|---------|-----------|---------------|
| p99 >> p50 (хвостовые задержки) | Да | — |
| Запрос идемпотентный (GET, read-only) | Да | — |
| Запрос создаёт побочные эффекты | — | Нет (риск дублирования) |
| Нагрузка близка к пределу | | Обычно нет. Дополнительные попытки расходуют остаток ёмкости |
| Нужна предсказуемая задержка | Да | — |

Порог запуска второй попытки выбирают по распределению задержек и допустимой дополнительной нагрузке. Отмена проигравшего запроса не гарантирует, что сервер прекратил обработку.

**Разбор сценария.** B стартует в 60 мс и возвращает подходящий ответ в 100 мс; клиент прекращает ожидание A. При одной дополнительной попытке у 3% чтений отправляется до трёх дополнительных запросов на 100 исходных; этот расчёт не гарантирует запас у каждого backend. Учитывают общие причины задержки, бюджет повторов и то, что отменённая клиентом попытка может всё ещё потреблять серверный ресурс. [Google Research, The Tail at Scale](https://research.google/pubs/the-tail-at-scale/)

---

## Q37. Как настроить TimeLimiter в Resilience4j и чем он отличается от таймаута WebClient?

**Условие**

```text
Resilience4j 2.3.0, Spring Boot 3.5, Reactor Netty 1.2. HTTP responseTimeout=80ms. Первый ответ и каждый следующий кусок приходят через 40 мс; тело и последующий расчёт вместе занимают 260 мс, если их не ограничить. TimeLimiter охватывает весь CompletableFuture, timeoutDuration=200ms.
```

**`TimeLimiter`** ограничивает ожидание `Future` или `CompletionStage` по `timeoutDuration`. Отмена выполняющейся задачи зависит от типа Future и настройки; удалённая операция не обязана остановиться.

Кажется, что таймаут `WebClient` делает то же самое, но это разные уровни: `WebClient` ограничивает HTTP-транспорт, а `TimeLimiter` -- логическую операцию целиком, давая при этом метрики, события и fallback.

### Отличие от таймаута WebClient:

| Характеристика | TimeLimiter (Resilience4j) | WebClient timeout |
|---|---|---|
| **Область применения** | `Future` или `CompletionStage`, а с Reactor-интеграцией также `Mono` / `Flux` | HTTP-транспорт при настройке коннектора |
| **Метрики** | События и метрики TimeLimiter при подключении интеграции | Клиент и транспорт могут иметь собственные метрики |
| **Fallback** | Поддерживает через `@TimeLimiter(fallbackMethod)` | Нужен `onErrorResume` |
| **События** | `onSuccess`, `onError`, `onTimeout` | Нет |
| **Комбинирование** | Легко с CB / Retry | Отдельный pipe |

У `WebClient` конкретный механизм зависит от коннектора. `HttpClient.responseTimeout` в Reactor Netty 1.2 ограничивает интервал между сетевыми чтениями ответа. TimeLimiter ограничивает ожидание результата операции. Для блокирующего клиента задавайте его собственные таймауты; дополнительный TimeLimiter применяйте только при подходящей асинхронной обёртке. Ни один клиентский таймаут сам по себе не гарантирует остановку серверной обработки.

### Конфигурация:

```java
@TimeLimiter(name = "externalService", fallbackMethod = "timeoutFallback")
@CircuitBreaker(name = "externalService")
public CompletableFuture<Response> callExternalService(Request request) {
    return asyncClient.callAndCompute(request);
}

private CompletableFuture<Response> timeoutFallback(Request request, TimeoutException ex) {
    return CompletableFuture.completedFuture(Response.cached());
}
```

```yaml
resilience4j:
  timelimiter:
    instances:
      externalService:
        timeoutDuration: 200ms
```

**Важно:** `@TimeLimiter` поддерживает `CompletionStage`, а с `resilience4j-reactor` также `Mono` и `Flux`. Блокирующий вызов для такого API нужно вынести из вызывающего потока и ограничить его собственным транспортным таймаутом.

**Разбор сценария.** Разрывы в 40 мс не достигают HTTP responseTimeout в 80 мс. По условию клиент прекращает ожидание всей операции в 200 мс от начала ожидания этапа. В 2.3.0 это исключительное завершение CompletionStage, а прекращение удалённой операции требует отдельного механизма. Настройки подключения, ожидания соединения из пула и responseTimeout различаются. [Reactor Netty 1.2.12, HttpClient](https://github.com/reactor/reactor-netty/blob/v1.2.12/reactor-netty-http/src/main/java/reactor/netty/http/client/HttpClient.java)

---

## Q38. ThreadPoolBulkhead vs SemaphoreBulkhead — когда что выбрать на практике?

**Условие**

```text
Spring Boot 3.5, Resilience4j 2.3.0. WebFlux-каталог уже выполняет неблокирующий HTTP и должен иметь 25 одновременных подписок без ожидания. Legacy-клиент блокирует поток; разрешено ровно 4 worker и очередь 8. Общий event loop блокировать нельзя.
```

Если Q15 объяснял механику различий, то здесь -- практический критерий выбора. Выбор зависит от модели выполнения и требуемой изоляции. `SemaphoreBulkhead` ограничивает конкурентность без смены потока и подходит многим синхронным и реактивным вызовам. `ThreadPoolBulkhead` выделяет пул и очередь, что полезно для изоляции блокирующего вызова, но добавляет переключение потоков и требует настройки ёмкости.

### Используйте SemaphoreBulkhead когда:
- Приложение реактивное (WebFlux, Reactor) — переключение потоков дорого
- Вызовы **неблокирующие** (асинхронный HTTP, неблокирующий I/O)
- Нужен минимальный overhead
- Метод возвращает тот же тип (`String`, `Mono<T>`)

```java
@Bulkhead(name = "catalogService", type = Bulkhead.Type.SEMAPHORE)
public Mono<Product> getProduct(Long id) {
    return webClient.get().uri("/products/" + id).retrieve().bodyToMono(Product.class);
}
```

### Используйте ThreadPoolBulkhead, если нужен отдельный пул:
- Вызовы **блокирующие** — JDBC, legacy REST-клиенты (RestTemplate, Feign), файловый I/O
- Нужно отделить рабочие потоки этой зависимости от других путей
- Хотите ограничить ресурсы конкретного внешнего сервиса выделенным пулом

```java
@Bulkhead(name = "paymentService", type = Bulkhead.Type.THREADPOOL)
public CompletableFuture<PaymentResult> processPayment(PaymentRequest req) {
    PaymentResult result = legacyPaymentClient.process(req);
    return CompletableFuture.completedFuture(result);
}
```

```yaml
resilience4j:
  thread-pool-bulkhead:
    instances:
      paymentService:
        maxThreadPoolSize: 4
        coreThreadPoolSize: 4
        queueCapacity: 8
        keepAliveDuration: 20ms
        writableStackTraceEnabled: true
```

Блокирующая строка выполняется в потоке Bulkhead. Вложенный `supplyAsync` без указанного executor перенаправил бы её в общий пул и убрал бы нужную изоляцию.

**Правило:** для реактивного пути обычно выбирают семафор без лишнего переключения потоков; для блокирующего пути оценивают, нужна ли отдельная очередь и пул. Сам по себе синхронный вызов не делает ThreadPoolBulkhead обязательным.

**Разбор сценария.** Каталог ограничивает конкурентность семафором без ожидания на event loop. Для блокирующего legacy нужен executor с четырьмя worker и восемью местами ожидания. Внутри метода THREADPOOL блокирующий вызов выполняется непосредственно, а completedFuture представляет уже полученный результат. Это сохраняет рабочую нагрузку внутри заданной ёмкости. [Resilience4j 2.3.0, BulkheadAspect](https://github.com/resilience4j/resilience4j/blob/v2.3.0/resilience4j-spring6/src/main/java/io/github/resilience4j/spring6/bulkhead/configure/BulkheadAspect.java)

---

## Q39. Какие стратегии Fallback существуют и как выбрать подходящую?

**Условие**

```text
При отказе каталога есть запись возрастом 3 минуты при допустимых 5. Поиск может перейти на локальный индекс без фасетов. Для заказа после потерянного ответа результат записи неизвестен, а очереди с устойчивым приёмом команд нет.
```

**Fallback** -- реакция системы на недоступность зависимости. Универсальной стратегии нет: выбор диктуется тем, насколько критичны данные и допустима ли их подмена. Для некритичного контента может подойти пустой ответ, для редко меняющихся данных -- кэш. Для мутаций нельзя сообщать об успехе без подтверждения результата; отложенная обработка допустима только как отдельный явно объявленный контракт с устойчивой записью и идемпотентностью.

| Стратегия | Описание | Когда применять |
|---|---|---|
| **Статический ответ** | Возврат заранее заданного значения | Некритичные данные (баннеры, рекомендации) |
| **Кэшированный ответ** | Последнее известное значение из кэша | Данные меняются редко (каталог, конфиг) |
| **Деградация функциональности** | Упрощённая версия функции без зависимости | Поиск по ограниченному набору полей, если это допустимо пользователю |
| **Принятие к отложенной обработке** | Устойчивая запись команды и отдельный статус ожидания | Мутации, для которых продукт явно допускает асинхронный результат |
| **Ошибка с подсказкой** | Понятное сообщение об ошибке | Когда деградация невозможна |

### Примеры реализации:

```java
// 1. Статический fallback
@CircuitBreaker(name = "recommendationService", fallbackMethod = "staticFallback")
public List<Product> getRecommendations(Long userId) {
    return recommendationClient.get(userId);
}
private List<Product> staticFallback(Long userId, Exception e) {
    return Collections.emptyList();  // Пустой список — корректно для UI
}

// 2. Кэшированный fallback
@CircuitBreaker(name = "catalogService", fallbackMethod = "cachedFallback")
public Product getProduct(Long id) {
    return catalogClient.get(id);
}
private Product cachedFallback(Long id, Exception e) {
    var snapshot = productCache.getIfPresent(id);
    if (snapshot == null || snapshot.age().compareTo(Duration.ofMinutes(5)) > 0) {
        throw new CatalogUnavailableException(e);
    }
    return snapshot.product(); // DTO хранит отметку времени снимка
}

// 3. Деградация — поиск без внешнего индекса
@CircuitBreaker(name = "searchService", fallbackMethod = "degradedSearch")
public List<Product> search(SearchQuery query) {
    return elasticsearchClient.search(query);
}
private List<Product> degradedSearch(SearchQuery query, Exception e) {
    // Поиск только по локальной БД без полнотекстового индекса
    return productRepository.findByNameContaining(query.getText());
}
```

Для запасной зависимости задают отдельный малый бюджет времени и нагрузки. Проверьте её общие ресурсы с основным путём и поведение при промахе кэша или повторном отказе.

**Разбор сценария.** Для каталога подходит помеченный снимок, для поиска понятный режим без фасетов. Заказ остаётся с неизвестным исходом до проверки его статуса. Ответ о принятии к отложенной обработке мог бы быть честным только после устойчивой записи команды и при наличии такого контракта.

---

## Q40. Что такое Load Shedding и как реализовать приоритизацию запросов?

**Условие**

```text
Один экземпляр выдерживает 100 запросов в работе одновременно. Бюджеты разделены: 80 слотов заказам и 20 отчётам, без заимствования и ожидания. Сейчас занято 79 и 20. Почти одновременно приходят два заказа и один отчёт. До решения никому слот не освобождается.
```

**Load Shedding** (сброс нагрузки) -- намеренный отказ части запросов при перегрузке, чтобы остальные обслужить нормально. Логика: при перегрузке часть запросов лучше отклонить быстро, сохранив ресурс для остальных: приняв запросов больше, чем способен переварить, сервис деградирует для всех -- честнее отсечь лишнее на входе.

**Когда применять:** когда ёмкость сервиса ограничена и нужна **приоритизация** -- сбрасывать в первую очередь дешёвое (статистику, отчёты), сохраняя критичное (платежи, заказы).

### Стратегии приоритизации:

```
Priority 1 (критичные):  /api/payments/**, /api/orders/**
Priority 2 (важные):     /api/products/**, /api/users/**
Priority 3 (фоновые):    /api/reports/**, /api/analytics/**
```

### Реализация допуска запросов

На входе нужен атомарный учёт занятых слотов и отдельные бюджеты для приоритетов. Решение о допуске должно приниматься до начала дорогой работы, а слот освобождаться после завершения запроса даже при исключении. При перегрузке низкоприоритетный трафик отклоняют раньше; критичный тоже отклоняют, если исчерпан его собственный бюджет. Порог и долю резервирования выбирают по нагрузочным измерениям, а не по универсальным «80%».

### Интеграция с Resilience4j Bulkhead:

```yaml
resilience4j:
  bulkhead:
    instances:
      critical:
        maxConcurrentCalls: 80
        maxWaitDuration: 0ms
      background:
        maxConcurrentCalls: 20
        maxWaitDuration: 0ms  # Немедленный отказ
```

**Важно:** для временной перегрузки HTTP 503 часто подходит; `Retry-After` указывают, когда можно обоснованно сообщить время повторной попытки. Порог отказа определяют по измеренной ёмкости, а критичные запросы тоже могут быть отклонены при исчерпании ресурса.

**Разбор сценария.** Получит допуск один заказ. Второй заказ и отчёт быстро отклоняются. В HTTP-примере временное исчерпание общей ёмкости обозначено 503; 429 подходит для исчерпания квоты конкретного клиента. Фоновый отчёт повторяют только в согласованном окне, а мутацию заказа с неизвестным исходом повторяют только с гарантиями безопасного повтора. Однозначный отказ контроллера до начала работы позволяет клиенту повторить позднее по контракту. [Google SRE, Handling Overload](https://sre.google/sre-book/handling-overload/)

---

## Q41. Как интегрировать Circuit Breaker с Spring Boot Actuator Health?

**Условие**

```text
Spring Boot 3.5, Resilience4j 2.3.0. Actuator доступен. У общего сервиса рекомендаций отказ, breaker OPEN у всех реплик, а каталог и корзина работают. Нужно видеть breaker в health и сохранить доступность основных путей через Service.
```

При наличии Actuator, `resilience4j-spring-boot3`, `management.health.circuitbreakers.enabled=true` и `registerHealthIndicator=true` состояние Circuit Breaker можно вывести в `/actuator/health` через библиотечный индикатор. Это позволяет видеть здоровье предохранителей рядом со здоровьем самого приложения, но требует осторожности: открытый CB не всегда повод считать приложение нездоровым (см. практику ниже).

### Конфигурация:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentService:
        registerHealthIndicator: true
        allowHealthIndicatorToFail: false
        slidingWindowSize: 10
        minimumNumberOfCalls: 5
        failureRateThreshold: 50
management:
  health:
    circuitbreakers:
      enabled: true
```

### Снимок после пяти успешных вызовов в `/actuator/health` при доступных деталях

```json
{
  "status": "UP",
  "components": {
    "circuitBreakers": {
      "status": "UP",
      "details": {
        "paymentService": {
          "status": "UP",
          "details": {
            "failureRate": "0.0%",
            "failureRateThreshold": "50.0%",
            "slowCallRate": "0.0%",
            "slowCallRateThreshold": "100.0%",
            "bufferedCalls": 5,
            "failedCalls": 0,
            "notPermittedCalls": 0,
            "state": "CLOSED"
          }
        }
      }
    }
  }
}
```

### Кастомный HealthIndicator с агрегацией:

```java
@Component
public class CircuitBreakerHealthAggregator implements HealthIndicator {

    private final CircuitBreakerRegistry registry;

    public CircuitBreakerHealthAggregator(CircuitBreakerRegistry registry) {
        this.registry = registry;
    }

    @Override
    public Health health() {
        List<String> openBreakers = registry.getAllCircuitBreakers()
            .stream()
            .filter(cb -> cb.getState() == CircuitBreaker.State.OPEN)
            .map(CircuitBreaker::getName)
            .toList();

        if (openBreakers.isEmpty()) {
            return Health.up()
                .withDetail("circuitBreakers", "no OPEN breaker")
                .build();
        }
        return Health.down()
            .withDetail("openCircuitBreakers", openBreakers)
            .withDetail("message", "Some dependencies are unavailable")
            .build();
    }
}
```

Кастомный компонент может влиять на корневой агрегат. Пробы направлены на явные группы. Диагностическую группу проверяют отдельно.

**Практика:** отслеживать открытые CB отдельно от liveness. Добавлять их в readiness только тогда, когда экземпляр действительно не может обслуживать запросы; общий сбой downstream может сделать неготовыми все pod:

```yaml
management:
  endpoint:
    health:
      group:
        liveness:
          include: livenessState
        readiness:
          include: readinessState
        breakers:
          include: circuitBreakers,circuitBreakerHealthAggregator
          show-details: when-authorized
```

**Разбор сценария.** Состояние выводят через Actuator и метрики. Группы liveness и readiness оставляют на собственных индикаторах состояния приложения, поскольку общий отказ рекомендаций не лишил поды способности обслуживать основные запросы. В 2.3.0 OPEN даёт DOWN при allowHealthIndicatorToFail=true, иначе статус компонента CIRCUIT_OPEN. Проверьте агрегацию и HTTP-маппинг пользовательского статуса отдельно. [Resilience4j 2.3.0, Actuator Health](https://github.com/resilience4j/resilience4j/blob/v2.3.0/resilience4j-spring-boot3/src/main/java/io/github/resilience4j/springboot3/circuitbreaker/monitoring/health/CircuitBreakersHealthIndicator.java)

---

## Q42. Какие инструменты Chaos Engineering применяются для Spring Boot?

**Условие**

```text
На учебном стенде три независимых эксперимента: задержка одного Spring-бина, сетевой обрыв между приложением и тестовой зависимостью и потеря одного тестового Pod. Для каждого есть синтетический трафик, срок до 60 с и остановка при нарушении порога ошибок.
```

Инструменты выбирают по **уровню**, на котором вносится сбой: внутри JVM (бины приложения), в Kubernetes (поды, сеть) или в инфраструктуре в целом. Для Spring Boot самый близкий и удобный вариант -- `Chaos Monkey for Spring Boot`, потому что он бьёт прямо по бинам без изменения окружения.

### Chaos Monkey for Spring Boot

Пример относится к версии 4.0.0, собранной со Spring Boot 4.0.2. Он предназначен для изолированного окружения с профилем `chaos-monkey`.

Библиотека, портированная на Spring Boot из подхода Netflix. Внедряет сбои (задержки, исключения) через AOP прямо в Spring-бины.

```xml
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>chaos-monkey-spring-boot</artifactId>
    <version>4.0.0</version>
</dependency>
```

```yaml
chaos:
  monkey:
    enabled: false
    watcher:
      service: true
      rest-controller: false
    assaults:
      level: 5
      deterministic: false
      latency-active: true
      latency-range-start: 100
      latency-range-end: 100
      exceptions-active: false
      kill-application-active: false
      watched-custom-services:
        - com.example.lab.StubRecommendationService
management:
  server:
    address: 127.0.0.1
    port: 9081
  endpoints:
    web:
      exposure:
        include: health, chaosmonkey
```

В учебном профиле наблюдается только бин заглушки. При `deterministic: false` значение `level: 5` задаёт вероятность 1/5 для подходящего вызова. Для каждого пятого вызова включают `deterministic: true`. В примере управляющий endpoint доступен на loopback, а окно ограничено внешним тестовым контроллером. Число ошибок и восстановление после отключения проверяют на синтетическом клиенте.

**Управление через Actuator**

```bash
# На время контролируемого прогона локального стенда
curl --fail -X POST http://127.0.0.1:9081/actuator/chaosmonkey/enable
# По окончании прогона или при нарушении порога
curl --fail -X POST http://127.0.0.1:9081/actuator/chaosmonkey/disable
```

### Simian Army (Netflix) и аналоги:

| Инструмент | Уровень | Описание |
|---|---|---|
| **Chaos Monkey for Spring Boot** | JVM / Bean | Latency, exception, kill |
| **Simian Army** (устарел) | AWS / EC2 | Termination instances |
| **Chaos Mesh** | Kubernetes | Network, pod failures |
| **Gremlin** | Infrastructure | Коммерческий, широкий спектр |
| **Toxiproxy** | Network | Proxy с имитацией сетевых проблем |

### Паттерн проведения эксперимента:

1. **Определить "steady state"** — метрики нормальной работы (p99 latency, error rate)
2. **Сформулировать гипотезу** — "CB сработает раньше, чем error rate превысит 1%"
3. **Внести сбой** — включить Chaos Monkey с задержками
4. **Наблюдать** — сравнить с steady state
5. **Исправить** — если гипотеза не подтвердилась

**Разбор сценария.** Для бина можно выбрать Chaos Monkey for Spring Boot, для тестового TCP-маршрута Toxiproxy, для тестового Pod инструмент уровня Kubernetes. Селектор ограничивают одним целевым объектом. Автоматическая остановка возвращает стенд в исходное состояние при превышении порога ошибок или истечении 60 с. [Chaos Monkey for Spring Boot 4.0.0](https://codecentric.github.io/chaos-monkey-spring-boot/latest/)

---

## Q43. Как реализовать graceful degradation с помощью Feature Flags?

**Условие**

```text
Решение о флаге читается в обработчике каждого запроса. В 12:00 оператор выключает персонализацию без рестарта. Локальный список популярных товаров доступен. Часть реплик может до 5 с видеть прежнее значение; персонализация вызвана через отдельный Spring-бин.
```

**Feature flags** дают деградацию, которой управляют **вручную и заранее**: ненадёжную или дорогую функциональность можно отключить на лету, без передеплоя, ещё до того как зависимость окончательно упала. Это дополняет `Circuit Breaker`, который реагирует уже постфактум -- только после серии ошибок.

### Проверка динамического флага в обработчике

```java
@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final FeatureFlagService flags;
    private final PersonalizedRecommendationClient client;
    private final PopularProductsSnapshot snapshot;

    public List<Product> getRecommendations(Long userId) {
        if (!flags.isEnabled("recommendations.enabled")) {
            return snapshot.topSellers(10);
        }
        return client.getPersonalized(userId);
    }
}
```

Для автоматической реакции на ошибки клиента применяют Circuit Breaker и осмысленный fallback отдельно. Если аннотация стоит на методе того же Spring-бина, внутренний вызов через `this` обойдёт AOP-прокси; защищаемый вызов размещают в отдельном бине либо используют программный API. Сам флаг проверяют при каждом вызове; возможность переключения без рестарта зависит от реализации хранилища флагов.

### Стратегии деградации в порядке приоритета:

```
1. Полная функциональность (ML-рекомендации, персонализация)
2. Частичная (рекомендации по категории, без персонализации)
3. Кэшированный ответ (последний известный топ продаж)
4. Статический ответ (пустой список или дефолтные товары)
5. Явная ошибка с понятным сообщением пользователю
```

`@ConditionalOnProperty` выбирает бины при создании контекста и сам по себе не переключает работающий сервис на лету. Для динамической деградации проверяйте состояние флага при вызове. Флаг можно выключить **превентивно** — до того как зависимость упала, например во время планового обслуживания или при повышенной нагрузке в пиковое время.

**Разбор сценария.** Реплика, увидевшая новый флаг, отдаёт локальный список и не зовёт персонализацию. В первые 5 секунд часть реплик может ещё пойти по старому пути. Breaker защищает фактический вызов там, где он выполняется. Проверяйте долю запросов к персонализации и время распространения флага. [Spring Framework 6.2, AOP-прокси](https://docs.spring.io/spring-framework/reference/6.2/core/aop/proxying.html)

---

## See also

- [Микросервисы](microservices-interview.md) — паттерны отказоустойчивости как обязательная часть межсервисного взаимодействия
- [Распределённые системы](distributed-systems-interview.md) — каскадные отказы, partial failures, CAP и устойчивость
- [API Gateway](api-gateway-interview.md) — Circuit Breaker и Rate Limiter на уровне шлюза (Spring Cloud Gateway)
- [Spring Cloud](../frameworks/spring/spring-cloud-interview.md) — Spring Cloud Circuit Breaker, Resilience4j интеграция
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — `@CircuitBreaker`, `@Retry` аннотации Resilience4j в Spring Boot
- [Балансировка нагрузки](load-balancing-interview.md) — взаимодействие балансировки и Circuit Breaker при недоступности инстанса
- [Стратегии кэширования](caching-strategies-interview.md) — кэш как Fallback при недоступности upstream сервиса
- [Kubernetes](../devops/kubernetes-interview.md) — liveness/readiness пробы как механизм отказоустойчивости на уровне оркестратора

- [BFF Pattern](bff-pattern-interview.md)
- [Стратегии кэширования](caching-strategies-interview.md)
- [CAP-теорема](cap-theorem-interview.md)
- [Clean Architecture](clean-architecture-interview.md)
- [Паттерны согласованности](consistency-patterns-interview.md)
