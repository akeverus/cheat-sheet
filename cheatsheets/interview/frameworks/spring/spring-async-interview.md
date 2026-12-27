---
title: "Вопросы на собеседовании: Spring @Async"
description: "Spring @Async для асинхронного выполнения: @EnableAsync, TaskExecutor, CompletableFuture возврат, обработка исключений, ограничения proxy-подхода"
tags:
  - interview
  - spring
  - spring-async-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring @Async"
  - "Spring Async interview"
  - "Spring @Async собеседование"
prerequisites: []
next: []
updated: 2026-05-31
---
# Вопросы на собеседовании: `Spring @Async`

`Spring @Async` передаёт подходящий вызов исполнителю. В режиме `PROXY` это делает перехватчик Spring AOP. Возможность продолжить работу до завершения задачи зависит от исполнителя и способа ожидания результата.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Spring Framework: Async](https://docs.spring.io/spring-framework/docs/current/reference/html/integration.html#scheduling-annotation-support-async), официальная документация
- [Baeldung: Spring Async](https://www.baeldung.com/spring-async), практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. (!) Что такое @Async и как его включить?](#q1--что-такое-async-и-как-его-включить)
- [Q2. (!) Какие типы возврата поддерживает @Async?](#q2--какие-типы-возврата-поддерживает-async)
- [Q3. Как работает @Async под капотом?](#q3-как-работает-async-под-капотом)

**Конфигурация TaskExecutor**
- [Q4. (!) Какой executor используется по умолчанию?](#q4--какой-executor-используется-по-умолчанию)
- [Q5. Как сконфигурировать кастомный TaskExecutor?](#q5-как-сконфигурировать-кастомный-taskexecutor)
- [Q6. Что такое AsyncConfigurer?](#q6-что-такое-asyncconfigurer)

**Обработка ошибок**
- [Q7. (!) Как обрабатывать исключения в @Async методах?](#q7--как-обрабатывать-исключения-в-async-методах)
- [Q8. Что такое AsyncUncaughtExceptionHandler?](#q8-что-такое-asyncuncaughtexceptionhandler)

**Ограничения и подводные камни**
- [Q9. (!) Почему @Async не работает при self-invocation?](#q9--почему-async-не-работает-при-self-invocation)
- [Q10. (!) Как @Async взаимодействует с @Transactional?](#q10--как-async-взаимодействует-с-transactional)
- [Q11. Какие есть требования к @Async методам?](#q11-какие-есть-требования-к-async-методам)

**Использование**
- [Q12. Как комбинировать несколько @Async вызовов?](#q12-как-комбинировать-несколько-async-вызовов)
- [Q13. Как передать контекст (SecurityContext, MDC) в @Async?](#q13-как-передать-контекст-securitycontext-mdc-в-async)
- [Q14. Как тестировать @Async методы?](#q14-как-тестировать-async-методы)
- [Q15. Чем @Async отличается от CompletableFuture.supplyAsync?](#q15-чем-async-отличается-от-completablefuturesupplyasync)

## Q1. (!) Что такое @Async и как его включить?

```text
Spring Framework 6.2.19, режим PROXY без AspectJ weaving.
Контейнер управляет двумя бинами. Один вызывает доступный метод второго
с @Async. Исполнитель с отдельными рабочими потоками уже настроен.
В конфигурации пока не включена обработка этих аннотаций.
```

Включите обработку `@Async` аннотацией `@EnableAsync` на конфигурации. При внешнем вызове через прокси Spring передаёт исполнителю работу, которую остаётся выполнить. Допустимость вызова зависит от вида прокси (см. Q11).

```java
@Configuration
@EnableAsync
public class AsyncConfig {}
```

```java
@Service
public class NotificationService {
    @Async
    public void sendEmail(String to, String subject) {
        emailClient.send(to, subject);
    }
}

// В другом бине с внедрённым NotificationService
notificationService.sendEmail("user@example.com", "Hello");
```

При успешной отправке в пул вызывающий может продолжить до окончания отправки письма. Синхронный исполнитель или перегруженный пул с `CallerRunsPolicy` могут выполнить задачу в вызывающем потоке. Даже при отдельном рабочем потоке вызов `get()` сразу после `@Async` заставит вызывающего ждать результат. `void` подходит для запуска без возвращаемого результата. Для отслеживания завершения используйте future (см. Q2 и Q7).

## Q2. (!) Какие типы возврата поддерживает @Async?

```text
Spring Framework 6.2.19. Внешние вызовы проходят через async-прокси,
настроенный пул принимает задачи. Сравниваем объявленные типы методов
в Java. Тела реализованы соответственно своим сигнатурам.
```

Метод может либо ничего не возвращать (`void`), либо возвращать «обещание» результата, `Future`-подобный тип, через который вызывающий код потом заберёт значение. Третьего не дано: начиная со Spring Framework 6.0 проверка активная, и на любом другом типе возврата вызов падает с `IllegalArgumentException: Invalid return type for async method (only Future and void supported)`. В 5.3.39 для неподдерживаемого ссылочного типа перехватчик подавал задачу исполнителю и возвращал `null` при успешной подаче. В 6.2.19 исключение о типе возникает до постановки задачи и тело не выполняется.

| Тип возврата | Поведение | Рекомендация |
|---|---|---|
| `void` | Fire-and-forget | Ошибки тела передаются настроенному обработчику (см. Q8) |
| `Future<T>` | Доступ к результату через `get()` | Когда хватает ожидания и отмены |
| `CompletableFuture<T>` | Рекомендуется (Java 8+) | **Предпочтительно** |
| `ListenableFuture<T>` | Spring-специфичный; deprecated с 6.0, удалён в 7.0 | Не использовать |
| Любой другой | `IllegalArgumentException` при вызове | Ошибка разработчика |

`CompletableFuture<T>` позволяет строить цепочки преобразований (`thenApply`, `thenCompose`), комбинировать (`allOf`) и обрабатывать ошибки (`exceptionally`). `void` берут для чистого fire-and-forget, но тогда исключения попадут в обработчик необработанных исключений (см. Q7).

**Пример с двумя future:**
```java
@Async
public CompletableFuture<User> findUserAsync(Long id) {
    User user = userRepository.findById(id).orElseThrow();
    return CompletableFuture.completedFuture(user);
}

// Использование
userService.findUserAsync(1L)
    .thenApply(User::getName)
    .thenAccept(name -> log.info("Got: {}", name));
```

Тело выполняет поиск и возвращает промежуточную future в соответствии с объявленным типом. `completedFuture(user)` подходит для уже вычисленного результата. Прокси возвращает отдельную future задачи и переносит в неё результат промежуточной future. Одна лишь декларация `CompletionStage<T>` не удовлетворяет проверке типа, даже если тело возвращает `CompletableFuture<T>`.

## Q3. Как работает @Async под капотом?

В приложении включён режим `PROXY`. Один Spring-бин вызывает метод другого бина. Метод помечен `@Async` и возвращает `CompletableFuture`.

```mermaid
sequenceDiagram
    participant Caller as Вызывающий бин
    participant Service as Сервис
    participant Executor as TaskExecutor

    Note over Caller,Executor: Spring Framework 6.2.19, режим PROXY<br/>Внешний вызов, у пула есть свободный рабочий поток
    Caller->>Service: asyncMethod()
    Note right of Service: Тип возврата метода<br/>CompletableFuture<br/>Результат типа Data
```

При `@EnableAsync` постпроцессор `AsyncAnnotationBeanPostProcessor` добавляет async-перехватчик к существующему прокси или создаёт прокси для подходящего бина. Вызов через прокси попадает в этот перехватчик. Он передаёт оставшуюся часть цепочки исполнителю. При работе с пулом тело метода исполняется в рабочем потоке, а вызывающий получает `CompletableFuture`, по которому можно дождаться результата или узнать об ошибке. Перехватчик ждёт результат промежуточной future внутри задачи на исполнителе. Он возвращает future отправленной задачи вызывающему без ожидания тела. К моменту возврата она уже может завершиться, если тело успело отработать. Для метода с типом возврата `void` вызывающий не получает future. При `SyncTaskExecutor` задача вместе с этим ожиданием выполняется прямо в вызывающем потоке.

Для JDK-прокси вызов должен проходить через метод интерфейса. Прокси на основе подкласса перехватывает доступные переопределяемые методы. Прямой вызов `this.asyncMethod()` обходит перехватчик (см. Q9). Для асинхронного запуска при инициализации используйте отдельный Spring-бин, который из своего lifecycle-метода вызывает async-метод через прокси.

## Q4. (!) Какой executor используется по умолчанию?

```yaml
# Spring Boot 3.5.16, платформенные потоки. Обычный режим автоконфигурации.
# Нет Executor-бинов приложения и AsyncConfigurer. Сравниваем с Framework
# 6.2.19 без Boot и без бинов исполнителя. Вызов @Async без имени.
spring:
  task:
    execution:
      pool:
        core-size: 8
        max-size: 50
        queue-capacity: 100
        keep-alive: 60s
      thread-name-prefix: app-async-
```

В чистом Spring Framework 6.2.19 неименованный `@Async` использует executor из `AsyncConfigurer`, если тот его предоставил. Иначе Spring пытается разрешить `TaskExecutor` по типу и при отсутствии подходящего кандидата ищет `Executor` с именем `taskExecutor`. Если подходящего бина нет, перехватчик создаёт `SimpleAsyncTaskExecutor`. Такой исполнитель создаёт поток на задачу и не переиспользует потоки.

Для Spring Boot 3.5.16 в условиях примера автоконфигурация создаёт `applicationTaskExecutor`. Здесь свойства настраивают именно этот `ThreadPoolTaskExecutor`. Без свойств базовый размер платформенного пула равен восьми, а максимум и ёмкость очереди равны `Integer.MAX_VALUE`. Пул начинает расти сверх базового размера после заполнения очереди, поэтому с очередью такой ёмкости даже заметный всплеск обычно увеличивает ожидание в очереди.

В обычном режиме бин типа `Executor`, зарегистрированный как кандидат по умолчанию, отключает автоконфигурацию этого исполнителя. Это ещё не гарантирует выбор пользовательского бина для `@Async`: в Framework действуют правила типа и имени. В режиме `spring.task.execution.mode=force` Boot создаёт `applicationTaskExecutor` и выбирает его для неименованного `@Async` даже при наличии другого `@Primary Executor`. Явный `AsyncConfigurer` сохраняет приоритет. Квалификатор `@Async("имя")` выбирает исполнитель для конкретного метода (см. Q5).

С `spring.threads.virtual.enabled=true` на Java 21+ Boot автоконфигурирует `SimpleAsyncTaskExecutor` с виртуальными потоками. Настройки `pool` из примера к нему не применяются. Размер очереди и число платформенных либо виртуальных потоков сами по себе не ограничивают число обращений к внешней системе.

## Q5. Как сконфигурировать кастомный TaskExecutor?

```text
Пул для SMTP в Spring Framework 6.2.19 запущен. Основной размер 5,
максимум 10, очередь на 100 задач. Рабочие потоки не запущены заранее.
Подаём задачи в пустой пул без пауз. Каждая занятая задача удерживает
поток до конца опыта. Задана политика CallerRunsPolicy.
```

Объявите бин `ThreadPoolTaskExecutor` и настройте размеры пула и очередь. Дав бину имя, можно держать несколько изолированных пулов (например, отдельный для email и отдельный для отчётов) и выбирать их через `@Async("имя")`.

Про `initialize()`: у бина его вызывать не обязательно, `ThreadPoolTaskExecutor` реализует `InitializingBean`, и контейнер сам дёргает `afterPropertiesSet()`, который и создаёт внутренний `ThreadPoolExecutor`. Явный вызов нужен там, где объект бином не становится: например внутри `AsyncConfigurer.getAsyncExecutor()` без `@Bean` (см. Q6).

```java
@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "emailExecutor")
    public ThreadPoolTaskExecutor emailExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("email-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return executor;
    }
}
```

**Использование именованного executor:**
```java
@Async("emailExecutor")
public void sendEmail(...) { ... }
```

**Важные параметры `ThreadPoolTaskExecutor`:**
- `corePoolSize` задаёт основной размер. По умолчанию эти потоки создаются по мере поступления задач. Если включить таймаут основных потоков, они могут завершаться при простое.
- `maxPoolSize` ограничивает число рабочих потоков пула. При штатной работе пул растёт сверх `corePoolSize`, когда вставить задачу в очередь не удалось.
- Положительный `queueCapacity` задаёт ёмкость `LinkedBlockingQueue`. При нулевой ёмкости `SynchronousQueue` передаёт задачу непосредственно свободному worker и не хранит ожидающие задачи.
- `RejectedExecutionHandler`, что делать, когда переполнены и пул, и очередь: `AbortPolicy` (по умолчанию, бросить исключение), `CallerRunsPolicy` (выполнить в потоке вызывающего, естественный backpressure), `DiscardPolicy` (молча отбросить).

Когда все основные потоки заняты, задачи сначала заполняют очередь. Если поставить очередную задачу в очередь не удалось, пул может вырасти до `maxPoolSize`.

В примере задачи 1–5 занимают основные потоки, 6–105 заполняют очередь, 106–110 добавляют ещё пять рабочих потоков. Следующая подача из HTTP-потока выполнит отправку прямо в нём, пока пул работает. Два таких отправителя могут вместе с десятью worker выполнить двенадцать SMTP-вызовов параллельно. Жёсткий предел обеспечит ограничитель на самом вызове SMTP либо отказ от inline-исполнения с явным отклонением при насыщении и обработкой на границе (см. Q7).

После shutdown `CallerRunsPolicy` отбрасывает задачу. Как и при `DiscardPolicy`, при молчаливом отбрасывании future отправленного вызова может остаться незавершённой. `AbortPolicy` делает отказ подачи наблюдаемым.

## Q6. Что такое AsyncConfigurer?

```text
Spring Framework 6.2.19, режим PROXY. Для методов @Async без имени
нужен общий пул, а для экспорта свой именованный исполнитель.
О сбое в теле фонового void-метода нужна запись в журнале.
Все исполнители создаются и закрываются вместе с контекстом.
```

`AsyncConfigurer` задаёт **executor по умолчанию** для `@Async` без имени и **обработчик необработанных исключений** для `void`-методов. Реализуйте его в `@Configuration`-классе и переопределите два метода.

```java
@Configuration
@EnableAsync
public class AsyncConfig implements AsyncConfigurer {

    @Bean
    @Override
    public ThreadPoolTaskExecutor getAsyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(10);
        executor.setMaxPoolSize(50);
        executor.setQueueCapacity(200);
        executor.setThreadNamePrefix("app-async-");
        return executor;
    }

    @Override
    public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
        return (throwable, method, params) ->
            log.error("Async error in {}", method.getName(), throwable);
    }
}
```

**Разница с `@Bean` (когда что):**
- `AsyncConfigurer` задаёт **executor по умолчанию**. Его получают все `@Async` без аргумента. Удобно, когда нужен один общий пул на приложение.
- Именованный `@Bean` (см. Q5) даёт **несколько executor'ов** на выбор через `@Async("name")`, если разным задачам нужны отдельные пулы.

Их можно комбинировать: `getAsyncExecutor()` возвращает бин общего пула, а для экспорта можно выбрать именованный бин. Здесь `@Bean` делает пул управляемым: Spring инициализирует его и инициирует shutdown при закрытии контекста. Для экземпляра, созданного вручную вне контейнера, нужно отдельно обеспечить `initialize()` и `shutdown()`. При необходимости дождаться поставленных задач настройте политику завершения и ограничение ожидания.

## Q7. (!) Как обрабатывать исключения в @Async методах?

```java
// Spring Framework 6.2.19, @Async включён в режиме PROXY.
// Вызывающий бин использует внедрённый DataService. Пул принимает обе задачи.
// Ниже методы DataService. externalApi.call() бросает IllegalStateException в обоих вызовах.
@Async("apiExecutor")
public CompletableFuture<Data> fetchData() {
    return CompletableFuture.completedFuture(externalApi.call());
}

@Async("apiExecutor")
public void refreshData() {
    externalApi.call();
}
```

`externalApi.call()` выполняется в задаче, уже отправленной Spring в `apiExecutor`. `completedFuture` нужна для успешного результата, который тело вычислило перед её созданием. Ошибка в `fetchData()` завершает future, возвращённую прокси, с исключением. Сбой `refreshData()` уходит обработчику `AsyncUncaughtExceptionHandler` (см. Q8).

```java
// Клиент вызывает внедрённый Spring-бин DataService через прокси.
CompletableFuture<Data> result;
try {
    result = dataService.fetchData();
} catch (TaskRejectedException rejected) {
    log.warn("Data request rejected by apiExecutor", rejected);
    return;
}

result.exceptionally(ex -> {
    log.error("Data request failed", ex);
    return Data.empty();
}).thenAccept(this::processData);
```

`try/catch` вокруг вызова полезен для синхронного отказа принять задачу. Например, управляемый `ThreadPoolTaskExecutor` с `AbortPolicy` выбрасывает `TaskRejectedException` при насыщении пула и очереди. Сбой внутри уже принятой задачи перехватывает async-инфраструктура, даже когда исполнитель запускает задачу в вызывающем потоке. `get()` на завершившейся с ошибкой future выбрасывает `ExecutionException`, а `join()` обычно выбрасывает `CompletionException`. Для `void` без пользовательского обработчика Spring записывает ошибку стандартным обработчиком.

В Framework 6.2.19 перехватчик вызывает `get()` на внутренней future, которую вернуло тело. Если внутри `@Async` запустить блокирующий API-вызов через одноаргументный `supplyAsync`, Spring worker будет ждать задачу на исполнителе JDK. При этом к самому вызову API декораторы Spring-пула не применятся. Прямой вызов в теле использует один исполнитель и один переход.

## Q8. Что такое AsyncUncaughtExceptionHandler?

```text
Spring Framework 6.2.19, @Async работает через прокси.
Пул принял вызов void sendDigest("job-42"). Тело выбросило исключение.
Команде нужно записать ошибку, связать её с методом и заданием.
job-42 является разрешённым для журналирования идентификатором.
```

`AsyncUncaughtExceptionHandler` вызывается, если из тела `void @Async` вышло исключение. Spring передаёт исключение, объект `Method` и исходные аргументы. В примере подключение сделано через `AsyncConfigurer`. Для журналирования используем только разрешённый идентификатор задания из известного метода и объект исключения со стеком.

```java
@Configuration
@EnableAsync
public class DigestAsyncConfig implements AsyncConfigurer {
    private static final Logger log = LoggerFactory.getLogger(DigestAsyncConfig.class);

    @Override
    public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
        return (error, method, args) -> {
            if (method.getDeclaringClass() == DigestService.class
                    && method.getName().equals("sendDigest")
                    && args.length == 1 && args[0] instanceof String jobId
                    && jobId.matches("job-[0-9]+")) {
                log.error("Async method {} failed for {}", method.getName(), jobId, error);
            } else {
                log.error("Async method {} failed", method.getName(), error);
            }
        };
    }
}
```

Учитывайте состав сообщений исключений при записи стека. Сами аргументы могут содержать чувствительные данные. `@Component` на обработчике без регистрации через `AsyncConfigurer` не заменяет стандартный обработчик. Сбой future наблюдается через future, а отказ принять задачу с выбрасывающей политикой получает вызывающий (см. Q7).

## Q9. (!) Почему @Async не работает при self-invocation?

**Исходный вызов в режиме `PROXY`**
```java
// Spring Framework 6.2.19. @Async включён в режиме PROXY.
// Другой бин вызывает processOrder через внедрённый прокси.
@Service
public class OrderService {

    public void processOrder(Order order) {
        validateOrder(order);
        this.sendEmailAsync(order);
    }

    @Async
    public void sendEmailAsync(Order order) {
        emailClient.send(order);
    }
}
```

В режиме `PROXY` перехватчик находится на прокси. Другой бин может вызвать метод через внедрённый прокси и тем самым передать работу в пул. Когда метод того же класса зовёт `@Async`-метод как `this.method()`, вызов идёт напрямую к объекту `this`, минуя прокси. Тогда async-логика не подключается, и метод выполняется синхронно в текущем потоке.

То есть проблема не в `@Async` как таковом, а в общем свойстве Spring AOP: любые прокси-аннотации (`@Async`, `@Transactional`, `@Cacheable`) не работают при self-invocation по той же причине.

Оба способа проводят вызов через прокси.

1. **Вынести метод в отдельный bean (рекомендуется):** вызов проходит через внедрённый прокси, если метод доступен этому виду прокси. Это самый чистый вариант и заодно лучше разделяет ответственность.
```java
@Service
public class EmailService {
    @Async
    public void sendEmailAsync(Order order) { ... }
}

@Service
public class OrderService {
    @Autowired
    private EmailService emailService;

    public void processOrder(Order order) {
        emailService.sendEmailAsync(order); // через proxy
    }
}
```

2. **Self-injection через `@Lazy`:** внедрить в бин ссылку на собственный прокси и звать метод через неё. `@Lazy` откладывает разрешение зависимости при создании бина. Ниже внедрение класса предполагает прокси на основе подкласса. Если используется JDK-прокси, внедряйте реализованный сервисом интерфейс, в котором объявлен `sendEmailAsync`.
```java
@Service
public class OrderService {
    @Autowired @Lazy
    private OrderService self;

    public void processOrder(Order order) {
        self.sendEmailAsync(order); // через proxy
    }

    @Async
    public void sendEmailAsync(Order order) {
        emailClient.send(order);
    }
}
```

Ограничение относится и к `@Transactional`. См. [Spring AOP](spring-aop-interview.md).

## Q10. (!) Как @Async взаимодействует с @Transactional?

В примере включены `@Async` и управление императивными транзакциями в режиме `PROXY`. Внешний вызов `processOrder` проходит через прокси, а исполнитель для async-задач использует отдельные рабочие потоки. Действуют стандартный порядок перехватчиков и настройки `@Transactional`.

```java
// Spring Framework 6.2.19. Обе инфраструктуры включены в режиме PROXY:
// @EnableAsync и @EnableTransactionManagement. Менеджер императивный.
// Опущены объявления репозиториев. Вызовы обоих сервисов проходят через прокси.
// При старте задачи в worker активной транзакции на нём нет.
// Async-исполнитель использует отдельные рабочие потоки.
// Порядок перехватчиков и propagation оставлены по умолчанию.
@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private NotificationService notificationService;

    @Transactional
    public void processOrder(Order order) {
        orderRepository.save(order);
        notificationService.sendNotification(order);
    }
}

@Service
public class NotificationService {
    @Autowired
    private NotificationRepository notificationRepository;

    @Async
    @Transactional
    public void sendNotification(Order order) {
        notificationRepository.save(new Notification(order));
    }
}
```

Spring привязывает императивную транзакцию вызывающего к его потоку. При стандартном порядке перехватчиков async-перехватчик передаёт работу исполнителю до входа в транзакционный перехватчик `sendNotification`. В рабочем потоке транзакция вызывающего недоступна. При стандартном `REQUIRED` и отсутствии активной транзакции в этом потоке Spring открывает отдельную транзакцию. Откат в `processOrder` сам по себе её не отменит.

До фиксации заказа асинхронная операция может попытаться прочитать ещё не видимые ей данные. Если обработку нужно запускать только после успешного коммита, опубликуйте событие внутри транзакции заказа и привяжите слушателя к фазе `AFTER_COMMIT`. Передайте ID заказа. В примере async-слушатель работает на отдельном worker и вызывает другой транзакционный бин через прокси. Этот бин перечитывает заказ в собственной транзакции. Если уведомление должно пережить остановку процесса между коммитом и запуском обработчика, сохраните задание в outbox в транзакции заказа и обрабатывайте его отдельно.

```java
@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
@Async
public void onOrderPlaced(OrderPlacedEvent event) {
    notificationWriter.sendForOrder(event.getOrderId()); // внедрённый отдельный бин
}

@Service
class NotificationWriter {
    @Transactional
    public void sendForOrder(long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        notificationRepository.save(new Notification(order));
    }
}
```

## Q11. Какие есть требования к @Async методам?

```java
// Spring Framework 6.2.19, @Async включён в режиме PROXY.
// Другой бин вызывает process() через внедрённый DataProcessor.
@Service
public class DataProcessor {
    @Async
    private void processInternal() {
        reportStore.refresh();
    }

    public void process() {
        processInternal();
    }
}
```

В примере приватный метод недоступен прокси. Даже если сделать его публичным, вызов из `process()` на том же экземпляре обойдёт async-перехватчик. Один рабочий вариант: вынести `processInternal()` в отдельный бин, сделать метод доступным для его прокси и вызвать через внедрённую ссылку (см. Q9).

Вид прокси определяет, какие методы можно перехватить.

- JDK-прокси выставляет контракт интерфейса. Вызывайте публичный метод через этот интерфейс. `final` у реализации сам по себе не мешает перехвату: JDK-прокси делегирует вызов целевому объекту.
- Прокси на основе подкласса должен иметь возможность переопределить метод. Подойдёт публичный или доступный переопределяемый `protected`-метод. Приватные и `final`-методы он переопределить не может. `final`-класс нельзя проксировать таким способом.
- Оба вида перехватывают вызовы экземпляра, поэтому статический метод не подходит. Объект, созданный через `new` вне Spring, не получает прокси контейнера.

## Q12. Как комбинировать несколько @Async вызовов?

Сервис собирает профиль, заказы и основные данные пользователя из трёх независимых источников. В примере `userLookup` внедрён как отдельный Spring-бин. Обработка `@Async` включена в режиме `PROXY`.

```java
// Spring Framework 6.2.19. @Async включён в режиме PROXY.
// UserAggregateService получает прокси UserLookup через конструктор.
// У исполнителя @Async три свободных рабочих потока.
// Вызовы независимы и завершаются успешно за 200, 400 и 600 мс соответственно.
// Накладными расходами подачи задач можно пренебречь.
void requestParts(Long id) {
    CompletableFuture<User> user = userLookup.fetchUser(id);
    CompletableFuture<List<Order>> orders = userLookup.fetchOrders(id);
    CompletableFuture<Profile> profile = userLookup.fetchProfile(id);
}
```

Объедините три future через `CompletableFuture.allOf(...)`. При доступных рабочих потоках операции могут перекрываться по времени. В этом примере суммарное ожидание при пренебрежимо малых накладных расходах близко к 600 мс. Если ждать результат каждого вызова перед подачей следующего, это займёт около 1200 мс. Реальное время зависит от запуска задач и доступности внешних ресурсов.

`allOf` возвращает `CompletableFuture<Void>` и завершается после всех переданных future. Если хотя бы одна завершается с ошибкой, общая стадия также завершается с ошибкой. После успешного завершения `thenApply` забирает готовые результаты через `join()`. Внешний `join()` нужен, если метод должен вернуть сам агрегат и вызывающий готов ждать. Для дальнейшей асинхронной обработки можно вернуть объединённую future.

```java
@Service
public class UserLookup {
    @Autowired
    private UserApi userApi;
    @Autowired
    private OrderApi orderApi;
    @Autowired
    private ProfileApi profileApi;

    @Async
    public CompletableFuture<User> fetchUser(Long id) {
        return CompletableFuture.completedFuture(userApi.get(id));
    }

    @Async
    public CompletableFuture<List<Order>> fetchOrders(Long id) {
        return CompletableFuture.completedFuture(orderApi.getByUser(id));
    }

    @Async
    public CompletableFuture<Profile> fetchProfile(Long id) {
        return CompletableFuture.completedFuture(profileApi.get(id));
    }
}

@Service
public class UserAggregateService {
    private final UserLookup userLookup;

    public UserAggregateService(UserLookup userLookup) {
        this.userLookup = userLookup;
    }

    public UserAggregate aggregate(Long id) {
        CompletableFuture<User> user = userLookup.fetchUser(id);
        CompletableFuture<List<Order>> orders = userLookup.fetchOrders(id);
        CompletableFuture<Profile> profile = userLookup.fetchProfile(id);

        return CompletableFuture.allOf(user, orders, profile)
            .thenApply(ignored -> new UserAggregate(user.join(), orders.join(), profile.join()))
            .join();
    }
}
```

Подробнее в [Java CompletableFuture](../../programming-languages/java/java-completable-future-interview.md).

## Q13. Как передать контекст (SecurityContext, MDC) в @Async?

```text
Spring Framework 6.2.19, Spring Security 6.5.11 и Logback 1.5.18.
Два запроса подают задачи в один пул. При подаче первой задачи в контексте
безопасности alice, а вся карта MDC состоит из записи traceId=ab12.
При подаче второй задачи контекст безопасности анонимный, карта MDC
полностью пуста: в ней нет ни traceId, ни других записей.
Worker может быть переиспользован.
При насыщении работающего пула задача может выполняться в вызывающем потоке.
При таком запуске исходный контекст безопасности и вся карта MDC
вызывающего должны сохраниться даже после сбоя задачи.
```

При стандартной стратегии `SecurityContextHolder` и MDC Logback контекст связан с потоком. Переиспользуемый worker не получает значения текущего запроса автоматически. Снимок MDC берём на каждой подаче. На потоке исполнения сохраняем прежнюю карту, устанавливаем карту задачи или очищаем MDC, а в `finally` восстанавливаем прежнее состояние. Это важно и для пула, и при исполнении в потоке вызывающего.

```java
@Configuration
@EnableAsync
public class ContextAsyncConfig {

    @Bean
    public ThreadPoolTaskExecutor contextPool() {
        ThreadPoolTaskExecutor pool = new ThreadPoolTaskExecutor();
        pool.setCorePoolSize(2);
        pool.setMaxPoolSize(2);
        pool.setQueueCapacity(16);
        pool.setThreadNamePrefix("ctx-async-");
        pool.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        pool.setTaskDecorator(ContextAsyncConfig::withMdc);
        return pool;
    }

    @Bean("contextExecutor")
    public AsyncTaskExecutor contextExecutor(
            @Qualifier("contextPool") ThreadPoolTaskExecutor pool) {
        return new DelegatingSecurityContextAsyncTaskExecutor(pool);
    }

    static Runnable withMdc(Runnable task) {
        Map<String, String> submitted = MDC.getCopyOfContextMap();
        return () -> {
            Map<String, String> previous = MDC.getCopyOfContextMap();
            try {
                replaceMdc(submitted);
                task.run();
            } finally {
                replaceMdc(previous);
            }
        };
    }

    private static void replaceMdc(Map<String, String> context) {
        if (context == null || context.isEmpty()) {
            MDC.clear();
        } else {
            MDC.setContextMap(context);
        }
    }
}
```

```java
// Метод Spring-бина. Другой бин вызывает его через прокси.
@Async("contextExecutor")
public void writeAuditEvent(long eventId) {
    auditSink.write(eventId,
        SecurityContextHolder.getContext().getAuthentication(),
        MDC.get("traceId"));
}
```

Квалификатор выбирает обёртку `contextExecutor`. Она включает `SecurityContext` текущего запроса в задачу, делегирует её управляемому `contextPool` и восстанавливает прежний security-контекст после исполнения. Это перенос текущего контекста, а не глубокая копия `SecurityContext` и находящейся в нём аутентификации. Карта MDC копируется при подаче. Если worker уже содержит `traceId`, задача без снимка всё равно увидит пустой MDC. При возврате восстанавливается прежняя карта потока, включая сценарий, где задача отработала inline и изменила `traceId` или завершилась с ошибкой. Как и в Q5, `CallerRunsPolicy` выполняет задачи inline только пока executor работает.

Проверим полную карту на одном переиспользуемом worker. Перед каждым запуском в его MDC есть локальная запись `traceId=worker-local`.

| MDC отправителя при подаче | MDC внутри тела | MDC worker после обёртки |
|---|---|---|
| `{traceId=ab12}`, отправитель alice | `{traceId=ab12}` | `{traceId=worker-local}` |
| `{}`, анонимный отправитель | `{}` | `{traceId=worker-local}` |
| `{requestId=req-2}`, тот же анонимный отправитель в отдельном опыте | `{requestId=req-2}` | `{traceId=worker-local}` |

В обоих анонимных запусках `MDC.get("traceId")` возвращает `null`. В последнем запуске чтение `requestId` возвращает `req-2`, потому что декоратор переносит всю карту отправителя.

Для отдельной проверки inline удержите оба потока пула защёлкой и заполните все 16 мест очереди. Подайте ещё одну задачу из потока с MDC `{traceId=ab12}`. Проверьте, что тело выполняется в этом же потоке. Пусть оно заменит карту на `{traceId=task-only}` и выбросит исключение. Когда обёртка выйдет, карта вызывающего снова будет `{traceId=ab12}`. Если задачу отправили через API с future, сбой тела проверяйте через эту future (см. Q7).

## Q14. Как тестировать @Async методы?

```text
Spring Framework 6.2.19. Тест получает AsyncService через Spring-прокси.
Один тест проверяет только запись в мок репозитория. Другой должен доказать,
что тело исполнилось в потоке пула. Ожидание в тесте должно иметь таймаут.
В приложении выбор неименованного исполнителя закреплён в AsyncConfigurer.
```

Для проверки бизнес-логики используйте `SyncTaskExecutor` в минимальном тестовом контексте. В нём загружен только тестовый `AsyncConfigurer`, который возвращает этот исполнитель для неименованного `@Async`. `AsyncService.asyncMethod()` помечен `@Async` без квалификатора и вызывает `repository.save(...)`. Тест внедряет его прокси и объявляет подмену репозитория.

```java
@SpringJUnitConfig({AsyncService.class, AsyncServiceTest.SyncConfig.class})
class AsyncServiceTest {
    @Autowired AsyncService service;
    @MockitoBean DataRepository repository;

    @Configuration
    @EnableAsync
    static class SyncConfig implements AsyncConfigurer {
        @Override
        public Executor getAsyncExecutor() {
            return new SyncTaskExecutor();
        }
    }

    @Test
    void shouldSaveData() {
        service.asyncMethod();
        verify(repository).save(any());
    }
}
```

Если приложение сохраняет свой `AsyncConfigurer` в тестовом контексте, один бин `@Primary` не меняет возвращённый конфигуратором executor. Замените исполнитель в фактической точке выбора. Для `@Async("imports")` используйте тестовый бин под именем `imports`, а для выбора через `AsyncConfigurer` подключите тестовую конфигурацию вместо боевой.

Для проверки смены потока создайте отдельный тестовый контекст с пулом и префиксом `test-async-`. Пусть `AsyncConfigurer` того контекста возвращает управляемый пул с `AbortPolicy`. Фиксируем поток внутри вызова репозитория, то есть в теле задачи. Один `verify` успешной записи прошёл бы и при обходе прокси.

```java
@Test
void shouldSaveOnWorker() {
    String caller = Thread.currentThread().getName();
    AtomicReference<String> worker = new AtomicReference<>();
    doAnswer(invocation -> {
        worker.set(Thread.currentThread().getName());
        return invocation.getArgument(0);
    }).when(repository).save(any());

    service.asyncMethod();
    await().atMost(5, SECONDS).untilAsserted(() -> {
        verify(repository).save(any());
        assertThat(worker.get()).startsWith("test-async-").isNotEqualTo(caller);
    });
}
```

Для метода с результатом ждите future с ограничением времени и проверяйте значение. Для ошибки используйте `get` с таймаутом и проверьте причину `ExecutionException`.

```java
@Test
void shouldReturnResult() throws Exception {
    CompletableFuture<Data> future = service.fetchAsync();
    Data result = future.get(5, SECONDS);
    assertThat(result).isNotNull();
}
```

## Q15. Чем @Async отличается от CompletableFuture.supplyAsync?

```text
Spring Framework 6.2.19 в режиме PROXY и Java 26.
В одном случае вызывается метод другого Spring-бина с @Async,
в другом вызывается supplyAsync с supplier. Сравниваем выбор исполнителя
у перегрузок с явным executor и без него, а также условия вызова.
```

`@Async` поручает Spring отправить подходящий вызов метода исполнителю. `CompletableFuture.supplyAsync` отправляет переданный `Supplier` через API JDK даже без контейнера Spring. Оба могут выполнить задачу в вызывающем потоке, если исполнитель выполняет задачи inline.

| Критерий | `@Async` | `CompletableFuture.supplyAsync` |
|---|---|---|
| Способ | Декларативный (аннотация) | Программный (API) |
| Executor | Из конфигурации Spring или по квалификатору `@Async` | Исполнитель JDK по умолчанию либо явно переданный `Executor` |
| Перенос SecurityContext и MDC | Выбранный executor с обёрткой и декоратором из Q13 | Тот же настроенный executor можно явно передать в `supplyAsync` |
| Ошибка тела | Через future или `AsyncUncaughtExceptionHandler` для `void` | Завершение возвращённой future с исключением |
| Ограничения AOP | Self-invocation, proxy | Нет |

Перегрузка `supplyAsync(supplier)` в Java 26 использует `ForkJoinPool.commonPool()`. В Java 21, если common pool не поддерживает параллелизм хотя бы два, эта перегрузка запускает отдельный поток на задачу. Выбор JDK не учитывает настройки Spring.

**Когда что (эмпирическое правило):**
- `@Async` подходит для метода сервиса, который нужно отправлять на настроенный исполнитель Spring при каждом подходящем внешнем вызове.
- `CompletableFuture.supplyAsync` подходит, если нужно отправить конкретную часть метода исполнителю и добавить её результат в цепочку преобразований.

`@Async`-метод может вернуть `CompletableFuture` для композиции по Q12. В программном варианте ниже `contextExecutor` внедрён с квалификатором и настроен по Q13. При отправке в тот же ограниченный пул второй задачи из уже исполняемой первой ожидание вложенной задачи может зависнуть, если все рабочие потоки ждут, а дочерние задачи остались в очереди.

```java
// @Async, декларативно
@Async("contextExecutor")
public CompletableFuture<Order> fetchOrder(Long id) {
    return CompletableFuture.completedFuture(orderRepo.findById(id).orElseThrow());
}

// CompletableFuture, программно
public CompletableFuture<Order> fetchOrderProgrammatic(Long id) {
    return CompletableFuture.supplyAsync(
        () -> orderRepo.findById(id).orElseThrow(),
        contextExecutor
    );
}
```

---

## See also

- [Java CompletableFuture](../../programming-languages/java/java-completable-future-interview.md), API для асинхронной композиции, thenApply/thenCompose/allOf
- [Spring Scheduling](spring-scheduling-interview.md), @Scheduled, часто используется вместе с @Async
- [Spring AOP](spring-aop-interview.md), механизм proxy, self-invocation, ограничения
- [Spring @Transactional](spring-transaction-interview.md), граница транзакции в worker при вызове через транзакционный прокси
- [Spring Events](spring-events-interview.md), @TransactionalEventListener + @Async комбинация
- [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md), ThreadPoolExecutor, основа для TaskExecutor
- [Spring Testing](spring-testing-interview.md), тестирование @Async с SyncTaskExecutor и Awaitility
- [Virtual Threads](../../programming-languages/java/java-virtual-threads-interview.md), Virtual Threads как альтернатива TaskExecutor для IO-bound задач
- [Spring WebFlux](spring-webflux-interview.md), реактивный стек как альтернатива @Async
