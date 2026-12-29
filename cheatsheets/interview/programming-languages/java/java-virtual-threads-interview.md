---
title: "Вопросы на собеседовании: Виртуальные потоки Java"
description: "Java Virtual Threads (Project Loom): carrier threads, pinning, Structured Concurrency, ScopedValue, интеграция с Spring Boot и JDBC"
tags:
  - interview
  - java
  - java-virtual-threads-interview
type: "interview"
difficulty: "advanced"
aliases:
  - "Вопросы на собеседовании"
  - "Java Virtual Threads"
  - "Virtual Threads interview"
  - "Virtual Threads собеседование"
prerequisites:
  - "[[java-virtual-threads]]"
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: Виртуальные потоки Java

`Virtual Threads` (Project Loom) — лёгкие потоки JVM, ставшие стандартом в Java 21. Помогают масштабировать последовательный код с блокирующим ожиданием без отдельного потока ОС на каждую задачу.

В примерах виртуальные потоки используются как стабильная возможность начиная с JDK 21. Поведение мониторов сравнивается на HotSpot JDK 21 и 25. Для Structured Concurrency отдельно указан preview API JDK 27.

Дата проверки: 2026-12-13

## Полезные ссылки

### Официальная документация

- [JEP 444: Virtual Threads](https://openjdk.org/jeps/444) — JEP, описывающий Virtual Threads
- [Oracle Java 27: Virtual Threads](https://docs.oracle.com/en/java/javase/27/core/virtual-threads.html) — поведение и диагностика
- [Oracle Java 27: Structured Concurrency](https://docs.oracle.com/en/java/javase/27/core/structured-concurrency.html) — актуальный preview API
- [Spring Boot: Task Execution and Scheduling](https://docs.spring.io/spring-boot/reference/features/task-execution-and-scheduling.html) — интеграция
- [Oracle JDK 24: значимые изменения](https://docs.oracle.com/en/java/javase/24/migrate/significant-changes-jdk-24.html) — JEP 491 и мониторы

- [JEP 491: Synchronize Virtual Threads without Pinning](https://openjdk.org/jeps/491)
- [JEP 506: Scoped Values](https://openjdk.org/jeps/506)
- [JEP 533: Structured Concurrency (Seventh Preview)](https://openjdk.org/jeps/533)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое виртуальные потоки (Virtual Threads) и зачем они нужны?](#q1-что-такое-виртуальные-потоки-virtual-threads-и-зачем-они-нужны)
- [Q2. Как создать виртуальный поток?](#q2-как-создать-виртуальный-поток)
- [Q3. Что такое carrier thread и как виртуальный поток с ним связан?](#q3-что-такое-carrier-thread-и-как-виртуальный-поток-с-ним-связан)
- [Q4. Что такое pinning и как его избежать?](#q4-что-такое-pinning-и-как-его-избежать)

**Применение**
- [Q5. Для каких задач Virtual Threads подходят, а для каких нет?](#q5-для-каких-задач-virtual-threads-подходят-а-для-каких-нет)
- [Q6. Как включить Virtual Threads в Spring Boot?](#q6-как-включить-virtual-threads-в-spring-boot)
- [Q7. Влияет ли использование ThreadLocal на Virtual Threads?](#q7-влияет-ли-использование-threadlocal-на-virtual-threads)

**Structured Concurrency**
- [Q8. Что такое Structured Concurrency?](#q8-что-такое-structured-concurrency)

**Сравнения**
- [Q9. Чем Virtual Threads отличаются от корутин Kotlin?](#q9-чем-virtual-threads-отличаются-от-корутин-kotlin)
- [Q10. Как виртуальные потоки взаимодействуют с JDBC?](#q10-как-виртуальные-потоки-взаимодействуют-с-jdbc)
- [Q14. Как виртуальные потоки соотносятся с Reactive Streams (WebFlux)?](#q14-как-виртуальные-потоки-соотносятся-с-reactive-streams-webflux)

**Диагностика и производительность**
- [Q11. Как отлаживать Virtual Threads?](#q11-как-отлаживать-virtual-threads)
- [Q12. Каков накладной расход создания виртуального потока?](#q12-каков-накладной-расход-создания-виртуального-потока)
- [Q13. Почему не нужен пул виртуальных потоков?](#q13-почему-не-нужен-пул-виртуальных-потоков)
- [Q15. Что такое Thread.sleep() в контексте VT и чем отличается от Platform Thread?](#q15-что-такое-threadsleep-в-контексте-vt-и-чем-отличается-от-platform-thread)

## Q1. Что такое виртуальные потоки (Virtual Threads) и зачем они нужны?

```text
Сервис работает на HotSpot JDK 21. Каждый из 2000 запросов после
короткой CPU-работы блокируется на чтении из штатного TCP-сокета JDK.
При чтении поток не держит монитор, отсутствуют native-кадры и другие
причины pinning. Пока один запрос ждёт, другие готовы к выполнению.
Что изменится при переходе с платформенного потока на запрос
на виртуальный и какая метрика может улучшиться?
```

Виртуальный поток — обычный `java.lang.Thread` с реализацией, которой управляет JVM. Во время поддерживаемого блокирующего ожидания JVM снимает его с платформенного потока-носителя и запускает на нём другую задачу. Так приложение может обслуживать много одновременных запросов в понятном последовательном стиле. Выигрыш возможен в пропускной способности при большом числе ожидающих задач; отдельная задача не исполняется быстрее. Виртуальные потоки стали постоянной возможностью Java 21.

В примере оба варианта кода ждут тот же сетевой ответ. Если узким местом было число потоков ОС для ожидающих запросов, виртуальные потоки могут увеличить число одновременно обслуживаемых запросов и пропускную способность. Задержку внешнего сервиса это само по себе не изменит.

На JDK 21 чтение внутри `synchronized` может удержать носитель даже при отдельном мониторе у каждого запроса. Если все носители так заблокированы, готовым виртуальным потокам придётся ждать. [Oracle JDK 21, планирование и pinning](https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html)

## Q2. Как создать виртуальный поток?

```text
JDK 21, обычное Java-приложение. Одну Runnable нужно запустить сразу
в отдельном именованном виртуальном потоке. Затем нужно выполнить
две задачи в одном исполнителе и из самих задач проверить,
на потоках какого типа они работают. Как это сделать?
```

`Thread.ofVirtual().start(task)` запускает отдельную задачу. `Executors.newVirtualThreadPerTaskExecutor()` создаёт новый виртуальный поток на каждую отправленную задачу и ждёт их завершения при закрытии исполнителя. `Thread.currentThread().isVirtual()` проверяет тип текущего потока, но сам поток не создаёт.

```java
// Фрагмент main. Нужны импорты Callable и Executors из java.util.concurrent.
Runnable task = () -> System.out.println(Thread.currentThread().isVirtual());
Thread thread = Thread.ofVirtual().name("request-1").start(task);
thread.join();

record Observation(Thread thread, boolean virtual) {}
Callable<Observation> observe = () -> {
    Thread current = Thread.currentThread();
    return new Observation(current, current.isVirtual());
};

try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    var first = executor.submit(observe);
    var second = executor.submit(observe);
    Observation a = first.get();
    Observation b = second.get();
    System.out.println(a.virtual() && b.virtual() && a.thread() != b.thread());
}
```

В обоих выводах будет `true`. `Thread.startVirtualThread(task)` тоже запускает один виртуальный поток. Для настройки имени или обработчика неперехваченного исключения удобен `Thread.ofVirtual()`. Виртуальные потоки относятся к daemon-потокам. Ожидание завершения в `join()` или закрытии исполнителя важно, если главный поток иначе завершится раньше задач. [Java SE 21, Thread](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html)

## Q3. Что такое carrier thread и как виртуальный поток с ним связан?

```text
HotSpot JDK 25. A, B и C являются виртуальными потоками на одном
планировщике. A блокируется на чтении из штатного TCP-сокета JDK без
условий pinning. B готов к выполнению, C вычисляет на другом носителе.
Может ли B занять поток ОС, который использовал A?
Должен ли A продолжить на том же потоке ОС?
```

Carrier — платформенный поток, на котором сейчас исполняется виртуальный. JVM монтирует на него готовый виртуальный поток и обычно демонтирует его при поддерживаемом блокирующем ожидании. Один carrier поочерёдно обслуживает много виртуальных потоков. Целевая параллельность планировщика по умолчанию связана с числом доступных процессоров, но это не жёсткое равенство числа carrier-потоков числу ядер. Планировщик не обещает вытеснять долгую вычислительную задачу по кванту времени; CPU-нагрузка всё равно ограничена ядрами.

Пока A ждёт сеть, B может занять освободившийся носитель. После получения данных A может возобновиться на любом носителе планировщика. `Thread.currentThread()` внутри задачи по-прежнему возвращает A. Для HotSpot свойство `jdk.virtualThreadScheduler.parallelism` задаёт целевую параллельность, `jdk.virtualThreadScheduler.maxPoolSize` ограничивает число носителей. Некоторые блокирующие операции, которые удерживают поток ОС, допускают временное расширение пула, а удержание из-за pinning под монитором в JDK 21 этим способом не компенсируется. [JEP 444, планирование](https://openjdk.org/jeps/444#Scheduling-virtual-threads)

## Q4. Что такое pinning и как его избежать?

```text
Код запускают на HotSpot JDK 21 и JDK 25. A и B являются виртуальными
потоками на одном планировщике. A выполняет Thread.sleep(1000) внутри
synchronized (lock). B готов к запуску, lock ему не нужен. Целевая
параллельность и максимум носителей равны 1. JNI, FFM, инициализации
классов и других причин pinning в этом пути нет.
Может ли B работать, пока A спит? Что меняет версия JDK?
```

Pinning возникает, когда JVM не может снять виртуальный поток с носителя. Само закрепление становится проблемой для пропускной способности, если в этот момент виртуальный поток надолго блокируется.

- **JDK 21–23.** Сон внутри `synchronized` удерживает носитель. При лимите в один носитель B в примере ждёт. Вход в уже занятый монитор и `Object.wait()` тоже могут удерживать носитель. Для `Object.wait()` планировщик допускает временное расширение пула в пределах его максимума.
- **С JDK 24.** JEP 491 позволяет снять поток с носителя при блокировке внутри `synchronized`, при ожидании входа в монитор и при `Object.wait()`. В примере B может выполняться, пока A спит. Освобождение носителя при сне не освобождает `lock`: задача, которой нужен тот же монитор, всё равно ждала бы выхода A из блока. `Object.wait()`, напротив, освобождает сам монитор на время ожидания и снова захватывает его перед возвратом.

На JDK 21–23 сначала измерьте частоту и длительность удержания. Если ожидание можно вынести из критической секции с сохранением инвариантов, сделайте это. Если блокировку требуется держать во время ожидания, для конкретного горячего участка подойдёт `ReentrantLock` с `unlock()` в `finally`. С JDK 24 выбирайте API блокировки по нужным свойствам, например по поддержке прерываемого захвата.

В тестовом процессе для сравнения можно задать `-Djdk.virtualThreadScheduler.parallelism=1` и `-Djdk.virtualThreadScheduler.maxPoolSize=1`. Поставьте B в очередь после входа A в сон. Если B наблюдает A в `TIMED_WAITING`, он получил носитель до пробуждения A. На JDK 25 это возможно, если планировщик успеет запустить B в этом интервале.

Длительная блокирующая работа непосредственно в JNI или FFM может занимать носитель. Отдельный случай pinning возникает, когда native-код вызывает обратно Java и этот код блокируется. Загрузка и инициализация класса тоже могут удерживать носитель. Ищите длительные `jdk.VirtualThreadPinned`, а нативное ожидание сопоставляйте со стеками и состоянием планировщика. Удержание потока ОС само по себе не гарантирует отдельного события JFR. [JEP 444](https://openjdk.org/jeps/444), [JEP 491](https://openjdk.org/jeps/491)

## Q5. Для каких задач Virtual Threads подходят, а для каких нет?

```text
На одном сервере сравнивают две нагрузки. Первая выполняет 5 мс
вычислений и затем ждёт 200 мс ответа по сокету JDK. Вторая выполняет
200 мс непрерывных вычислений на запрос. Сервер и квоты внешнего API
одинаковы. Где виртуальные потоки помогают и что измерять?
```

Они полезны для множества независимых задач с блокирующим ожиданием: серверных запросов, сетевых вызовов и работы с JDBC. При этом количество соединений с БД, лимиты внешних сервисов, память и CPU остаются конечными. Виртуальные потоки не ускоряют вычислительный код и обычно не добавляют выигрыша уже неблокирующему конвейеру. Решение проверяют нагрузочным тестом на своём стеке, особенно если драйвер выполняет длительный native-вызов или есть другие удержания carrier.

В первом сценарии есть возможность увеличить число запросов в работе без такого же роста числа потоков ОС. Во втором новые потоки делят ту же вычислительную мощность. Сравните пропускную способность, p95/p99, CPU, число запросов в работе и использование внешней квоты при одинаковой нагрузке.

## Q6. Как включить Virtual Threads в Spring Boot?

```text
Java 21, Spring Boot 3.5.16, стандартная автоконфигурация и встроенный
Tomcat без пользовательских настроек. Включены @EnableAsync и
@EnableScheduling. @Async и @Scheduled не указывают имя исполнителя
или планировщика, вызов @Async идёт через прокси из другого бина.
Нет своих Executor, TaskScheduler, AsyncConfigurer и SchedulingConfigurer.
Как включить виртуальные потоки для HTTP, @Async и @Scheduled?
Отдельный запуск: веб-сервера нет, расписание должно продолжать
работать, после возврата из main остались бы только daemon-потоки.
Какая настройка нужна для этого запуска?
```

В Spring Boot 3.2+ на Java 21+ включите `spring.threads.virtual.enabled=true`. В указанной конфигурации Boot 3.5.16 встроенный Tomcat обслуживает HTTP-запросы на виртуальных потоках. Для `@Async` автоконфигурация создаёт `SimpleAsyncTaskExecutor`, для расписания используется `SimpleAsyncTaskScheduler`. У последнего `fixedDelay` выполняется на единственном потоке планировщика, поэтому несколько таких задач могут задерживать друг друга. Проверьте `Thread.currentThread().isVirtual()` внутри каждого конкретного обработчика. [Spring Boot 3.5, исполнители и расписание](https://docs.spring.io/spring-boot/3.5/reference/features/task-execution-and-scheduling.html), [Spring Framework 6.2, SimpleAsyncTaskScheduler](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/scheduling/concurrent/SimpleAsyncTaskScheduler.html)

При штатном выборе исполнителей проверка внутри обычного HTTP-обработчика, проксированного async-метода и тела scheduled-задачи вернёт `true`. Для отдельного запуска без сервера используйте такой конфиг при тех же условиях автоконфигурации.

```yaml
spring:
  threads:
    virtual:
      enabled: true
  main:
    web-application-type: none
    keep-alive: true
```

Виртуальные потоки имеют статус daemon. В примере без сервера к моменту возврата из `main` без `keep-alive` оставались бы только daemon-потоки. `spring.main.keep-alive=true` сохраняет работу JVM и позволяет расписанию срабатывать после возврата. [Spring Boot 3.5.16, виртуальные потоки и keep-alive](https://docs.spring.io/spring-boot/3.5/reference/features/spring-application.html#features.spring-application.virtual-threads)

Выбор через `@Async("имя")`, `@Scheduled(scheduler = "имя")` или `SchedulingConfigurer` проверяют отдельно. Например, конфигуратор может передать платформенный `ScheduledExecutorService` напрямую в регистратор задач. Тогда тип потока и жизненный цикл определяются этим исполнителем. [Spring Framework 6.2, ScheduledTaskRegistrar](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/scheduling/config/ScheduledTaskRegistrar.html#setScheduler(java.lang.Object)) Настройки `spring.task.execution.pool.*` и `spring.task.scheduling.pool.*` не задают размер исполнителей на виртуальных потоках. Включение флага не переводит весь сторонний код или цикл событий Reactor Netty на виртуальные потоки.

## Q7. Влияет ли использование ThreadLocal на Virtual Threads?

```text
JDK 25. Каждый запрос получает отдельный виртуальный поток. Библиотека
кладёт в ThreadLocal отдельный буфер 256 KiB. Все 1000 запросов уже
выделили и одновременно удерживают по буферу. Идентификатор запроса
нужен только внутри одного вызова и его вложенных методов.
Сколько памяти занимают данные в буферах?
Как задать идентификатор на время этого вызова?
```

`ThreadLocal` работает и сохраняет значение для каждого виртуального потока. Контекст запроса допустим, но тяжёлый объект в каждом из множества потоков увеличивает расход памяти. Старый приём кешировать дорогой объект в `ThreadLocal` ради многократного использования одного pooled worker здесь теряет смысл.

Тысяча одновременно удерживаемых буферов по 256 KiB занимают 250 MiB только под данные. Если из 1000 запросов до выделения буфера дошли 600, их буферы занимают 150 MiB. Для идентификатора на JDK 25 подойдёт `ScopedValue.where(REQUEST_ID, id).run(() -> handle())`, где `REQUEST_ID` объявлен как `static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance()`. Вложенный код читает `REQUEST_ID.get()`, после нормального выхода или исключения прежняя привязка восстанавливается. Привязка сама по себе не делает изменяемое значение неизменяемым и не передаётся произвольной задаче другого исполнителя. В JDK 21 это первый preview API, в JDK 25 API окончательный. [JEP 446](https://openjdk.org/jeps/446), [JEP 506](https://openjdk.org/jeps/506)

## Q8. Что такое Structured Concurrency?

```text
JDK 27, preview включён. Для одного HTTP-ответа нужны оба результата:
профиль и заказы. Вторая подзадача ещё работает, когда первая падает.
Частичный ответ недопустим. Область открывают с политикой по умолчанию. Что увидит её владелец и что
нужно проверить перед выходом из области?
```

`StructuredTaskScope` объединяет связанные подзадачи в область с управляемым временем жизни, ожиданием результата и отменой. По умолчанию подзадачи запускаются в виртуальных потоках. При сбое с политикой по умолчанию `join()` бросает `ExecutionException` с исходной причиной. Область инициирует отмену незавершённых подзадач через прерывание. `close()` ждёт их фактического завершения, поэтому проигнорированное прерывание может задержать выход из `try`. Проверьте, реагирует ли операция на прерывание и есть ли у внешнего вызова собственный таймаут.

На JDK 27 это **седьмая preview-версия**, требующая `--enable-preview`. API менялся: пример с `new StructuredTaskScope.ShutdownOnFailure()` из JDK 21 нельзя выдавать за актуальный. В JDK 27 используют `StructuredTaskScope.open()` и `join()`. Порядок получения результатов и условия короткого завершения задаёт `Joiner`. Для примера нужны `javac --release 27 --enable-preview Profile.java` и `java --enable-preview Profile` на JDK 27. [JEP 453, JDK 21](https://openjdk.org/jeps/453), [JEP 533, JDK 27](https://openjdk.org/jeps/533)

```java
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;

class Profile {
    record UserProfile(String user, List<String> orders) {}

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        try (var scope = StructuredTaskScope.open()) {
            var user = scope.fork(() -> "u42");
            var orders = scope.fork(() -> List.of("o17"));
            scope.join();
            System.out.println(new UserProfile(user.get(), orders.get()));
        }
    }
}
```

При успехе выводится `UserProfile[user=u42, orders=[o17]]`. Область с политикой по умолчанию ждёт оба результата или сообщает об ошибке. Она не предоставляет частичный `UserProfile`.

В отдельном запуске на той же JDK воспроизведите отказ. Задание заказов подтверждает старт перед тем, как загрузка профиля выбрасывает исключение. Для наблюдения достаточно `CountDownLatch`, без привязки к длительности сна.

```java
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;

class ProfileFailure {
    public static void main(String[] args) throws InterruptedException {
        var ordersStarted = new CountDownLatch(1);
        var pendingOrders = new CountDownLatch(1);
        try (var scope = StructuredTaskScope.open()) {
            scope.fork(() -> {
                ordersStarted.await();
                throw new IllegalStateException("profile unavailable");
            });
            scope.fork(() -> {
                ordersStarted.countDown();
                try {
                    pendingOrders.await();
                } catch (InterruptedException e) {
                    System.out.println("orders interrupted");
                    throw e;
                }
                return null;
            });
            try {
                scope.join();
            } catch (ExecutionException e) {
                System.out.println("join: " + e.getCause().getMessage());
            }
        }
        System.out.println("scope closed");
    }
}
```

Первые две строки фиксируют прерывание и причину отказа `join()`. Они могут появиться в любом порядке. Строка `scope closed` появляется после обеих. Чтобы отделить сам сигнал прерывания от завершения задачи, в повторе можно удержать подзадачу на втором барьере уже после перехвата прерывания. Тогда `close()` завершится после освобождения барьера и выхода из подзадачи.

## Q9. Чем Virtual Threads отличаются от корутин Kotlin?

```text
Два сервиса на JVM используют один блокирующий JDBC-драйвер.
Первый вызывает его из виртуального потока Java 25. Второй вызывает
тот же метод из suspend-функции Kotlin на Dispatchers.Default.
Как ожидание повлияет на поток выполнения в каждом случае?
```

Виртуальный поток — `Thread` JVM; обычный блокирующий Java-вызов может приостанавливать его на поддерживаемом ожидании. Корутина Kotlin использует `suspend`-функции, преобразование компилятора и библиотеку `kotlinx.coroutines`. Работа с блокирующей библиотекой в корутине требует выбора подходящего dispatcher или адаптера. Оба подхода помогают обслуживать ожидающие задачи; сравнение скорости зависит от кода и окружения. Виртуальные потоки наблюдают через `jcmd` и JFR, корутины — через средства Kotlin и JVM.

Если JDBC-драйвер ждёт сокет через механизм JDK, виртуальный поток обычно освобождает носитель. Вызов того же блокирующего метода внутри `suspend`-функции занимает поток `Dispatchers.Default` на время ожидания. `withContext(Dispatchers.IO)` переносит блокировку в dispatcher для блокирующих операций. Неблокирующий клиент с поддержкой suspend может приостановить корутину. [Kotlin, Dispatchers.IO](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/-dispatchers/-i-o.html)

## Q10. Как виртуальные потоки взаимодействуют с JDBC?

```text
JDK 25. Сто виртуальных потоков выполняют по одному JDBC-запросу
в отдельных транзакциях. Каждая транзакция держит одно соединение.
У единственного пула есть 12 соединений, все запросы должны через него
пройти. Зачем здесь виртуальные потоки и сколько запросов может
одновременно работать с БД из этого процесса?
```

Обычный JDBC остаётся блокирующим API и может выполняться в виртуальном потоке. Когда поддерживаемая операция ожидания освобождает carrier, другие задачи продолжают работу. При этом пропускную способность запросов к БД ограничивают соединения, сама БД и драйвер. Пул соединений настраивают под БД и нагрузку, а не под количество виртуальных потоков. На JDK 21–23 полезно проверить удержание carrier в коде драйвера/пула под монитором; с JDK 24 этот вид pinning устранён, но другие длительные блокировки и native-вызовы остаются предметом измерения.

При 12 соединениях этому процессу доступно до 12 одновременных запросов к БД. Остальные ждут соединения либо получают ошибку по таймауту пула. Даже когда ожидание освобождает носитель, транзакция продолжает удерживать взятое соединение. Сравнивайте отдельно время получения соединения, время запроса и долю таймаутов.

## Q11. Как отлаживать Virtual Threads?

```text
HotSpot JDK 25 с настройками отслеживания потоков по умолчанию.
В дампе Thread.print нет виртуального потока, который ждёт ответа
по сокету. Отдельно подозревают редкие блокировки с удержанием
носителя. Какие данные собирать в каждом случае?
```

Снимите дамп потоков командой `jcmd <pid> Thread.dump_to_file -format=json /tmp/threads.json`. В JSON потоки сгруппированы по контейнерам. При разборе большого дампа это помогает искать ожидающую задачу среди потоков нужного исполнителя. Для обычного текста используйте `-format=plain` или опустите опцию. На HotSpot JDK 25 `Thread.print` может показать смонтированный виртуальный поток через стек носителя. Демонтированный поток, ожидающий сеть, ищите в `Thread.dump_to_file`. При `-Djdk.trackAllThreads=false` часть виртуальных потоков, созданных напрямую через билдер, может отсутствовать и в таком дампе. `Thread.getAllStackTraces()` возвращает стеки платформенных потоков. [Java SE 25, jcmd](https://docs.oracle.com/en/java/javase/25/docs/specs/man/jcmd.html), [Java SE 21, Thread](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html), [JEP 444](https://openjdk.org/jeps/444)

Для длительного pinning запишите JFR с событием `jdk.VirtualThreadPinned` и проверьте порог в конфигурации записи. В JDK 21 диагностическое `-Djdk.tracePinnedThreads=full` может дать стек при блокировке под монитором, но не показывает ожидание входа в монитор или `Object.wait()`. С JDK 24 свойство удалено. На JDK 25 доступна `jcmd <pid> Thread.vthread_scheduler` для просмотра размера и загрузки пула носителей. [JEP 491](https://openjdk.org/jeps/491), [Java SE 25, jcmd](https://docs.oracle.com/en/java/javase/25/docs/specs/man/jcmd.html)

Для своего тестового JVM-процесса запустите короткую запись перед воспроизведением задержки. В примере `$pid` содержит PID процесса, а `$recording` задаёт абсолютный путь к новому файлу записи.

```bash
jcmd "$pid" JFR.start name=vt-check duration=30s "filename=$recording" \
  'jdk.VirtualThreadPinned#enabled=true' 'jdk.VirtualThreadPinned#threshold=20ms' \
  'jdk.VirtualThreadStart#enabled=true' 'jdk.VirtualThreadEnd#enabled=true'
# После завершения записи
jfr print --events jdk.VirtualThreadPinned,jdk.VirtualThreadStart,jdk.VirtualThreadEnd "$recording"
```

Сопоставьте время и стеки событий pinning с задержкой приложения. События старта и завершения выключены по умолчанию. В короткой записи они помогают увидеть жизненный цикл задач, которые успели стартовать или завершиться за время записи. Отсутствие события pinning не исключает удержание носителя нативным кодом или ожидание короче порога. [Oracle JDK 25, события JFR](https://docs.oracle.com/en/java/javase/25/core/virtual-threads.html)

## Q12. Каков накладной расход создания виртуального потока?

```text
Два варианта сервиса создают новый поток для каждой задачи на одной
JDK. В пике одновременно живут 50 000 задач, часть хранит отдельный
буфер в ThreadLocal. Что можно утверждать об устройстве стеков
и какие цифры о расходе времени и памяти нужно измерить?
```

Создание и хранение виртуального потока обычно дешевле платформенного: не нужен отдельный поток ОС, а стек хранится в управляемой памяти и растёт по мере надобности. Универсального времени в микросекундах, коэффициента выигрыша или гарантии «миллион за секунду» нет. Много одновременно живущих потоков всё равно расходует память на стеки, задачи, очереди и `ThreadLocal`. Измеряйте создание и пиковую память на целевой JDK и типичной нагрузке.

Для замера разделите стоимость создания и запуска короткой задачи, пиковую живую кучу и память процесса при ожидающих задачах. Укажите версию JVM, параметры памяти, число живых потоков и содержимое `ThreadLocal`. Сравнивайте одинаковую работу после прогрева и учитывайте, что в запуск входят планирование и работа GC.

## Q13. Почему не нужен пул виртуальных потоков?

```text
JDK 25. Запрос обслуживается отдельной задачей. Есть 20 соединений
с БД. Для внешнего API разрешено не больше 8 вызовов одновременно.
Запросы могут идти только в БД, только в API или использовать оба.
Разрешение для вызова API можно ждать до 40 мс, но весь запрос имеет
общий дедлайн. Как распределить ограничения и учесть остаток времени?
```

Пул переиспользует дорогие платформенные потоки и часто ограничивает их число. Виртуальный поток дешевле, поэтому задача обычно получает свой поток через `newVirtualThreadPerTaskExecutor()`. Лимитировать стоит дефицитный ресурс: например, пул соединений или число одновременных вызовов внешнего сервиса через `Semaphore`. Это не разрешение безгранично принимать задачи: очередь, память и внешние лимиты тоже требуют защиты.

Исполнитель с отдельным виртуальным потоком на задачу может брать разрешение `Semaphore(8)` только вокруг вызова API. Для БД остаётся пул на 20 соединений. Взятие разрешения и соединения должно укладываться в бюджет запроса. Для семафора подойдёт `tryAcquire(timeout, unit)` с обработкой отказа и `release()` в `finally` после успешного захвата. По возможности освобождайте соединение до ожидания API. Ограничение на входе нужно отдельно, если тысячи запросов могут накопиться в ожидании. [JEP 444, отказ от пулов виртуальных потоков](https://openjdk.org/jeps/444#Do-not-pool-virtual-threads)

В примере один `apiPermits` с восемью разрешениями разделяют все запросы. При входе запроса вычисляют `deadlineNanos = System.nanoTime() + budgetNanos` для заданного короткого бюджета. `api.call` обозначает синхронный вызов с таймаутом на всю операцию, который принимает наносекунды. Для фрагмента нужны импорты `Semaphore`, `TimeUnit` и `TimeoutException` из `java.util.concurrent`.

```java
long remaining = deadlineNanos - System.nanoTime();
long waitNanos = Math.min(TimeUnit.MILLISECONDS.toNanos(40), remaining);
if (waitNanos <= 0 || !apiPermits.tryAcquire(waitNanos, TimeUnit.NANOSECONDS)) {
    throw new TimeoutException("No time or no API permit");
}
try {
    remaining = deadlineNanos - System.nanoTime();
    if (remaining <= 0) {
        throw new TimeoutException("Request deadline expired");
    }
    return api.call(remaining);
} finally {
    apiPermits.release();
}
```

При остатке 5 мс запрос передаёт в `tryAcquire` до 5 мс ожидания. Даже если разрешение получено, истёкший к моменту повторной проверки срок исключает вызов API. Прерывание ожидания передаётся вызывающему коду. Возврат по таймауту может задержаться из-за планирования. При реальной интеграции проверьте, охватывает ли таймаут клиента весь вызов, включая повторы. [Java SE 25, Semaphore](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/Semaphore.html#tryAcquire(long,java.util.concurrent.TimeUnit)), [Java SE 25, System.nanoTime](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/System.html#nanoTime())

## Q14. Как виртуальные потоки соотносятся с Reactive Streams (WebFlux)?

```text
Java 25. Один сервис использует блокирующие JDBC и HTTP-клиент
для ответов на обычные запросы. Другой обрабатывает поток событий
через WebFlux и неблокирующие клиенты. Получатели событий читают
с разной скоростью. Какие свойства каждой модели важны здесь?
```

Оба подхода могут обслуживать много задач, ожидающих I/O, но модель программы разная. Виртуальные потоки сохраняют последовательный блокирующий код. WebFlux использует неблокирующий конвейер и даёт операторы для потоков данных, отмены и backpressure. Универсального победителя по пропускной способности или удобству нет. Если система уже строится на реактивных API, включение виртуальных потоков само по себе мало что меняет; если нужен простой код поверх блокирующих API, их стоит измерить в своём сценарии.

Для первого сервиса последовательный обработчик может использовать блокирующие клиенты и по-прежнему обслуживать много ожидающих запросов. Для второго важен контракт спроса `request(n)` между издателем и подписчиком. Виртуальный поток сам по себе такого контракта не задаёт. Если WebFlux вызывает блокирующий драйвер, вызов нужно вынести с потока цикла событий независимо от выбранного способа исполнения. [Reactive Streams](https://www.reactive-streams.org/), [Spring Framework 6.2, модель исполнения WebFlux](https://docs.spring.io/spring-framework/reference/6.2/web/webflux/new-framework.html)

## Q15. Что такое Thread.sleep() в контексте VT и чем отличается от Platform Thread?

```text
HotSpot JDK 21. Два запуска с одинаковым Thread.sleep(1000).
В одном спит виртуальный поток без мониторов и native-кадров,
в другом спит платформенный поток. Есть другая готовая задача.
В каком случае тот же несущий поток доступен для другой задачи?
Что происходит с потоком ОС в случае платформенного потока?
```

`Thread.sleep()` приостанавливает виртуальный поток и обычно освобождает carrier для другой работы. Сон платформенного потока на время ожидания занимает принадлежащий ему поток ОС. ОС может планировать другие потоки на том же процессоре, а пул платформенных потоков не может назначить новую задачу именно на спящий worker. Само ожидание всё равно занимает память и время задачи. Если виртуальный поток уже pinned, carrier может остаться занят; поэтому нельзя переносить поведение `sleep` на любой код внутри native-вызова. На JDK 21–23 блокировка внутри `synchronized` могла pinning вызвать; с JDK 24 обычный монитор больше не закрепляет carrier. `Object.wait()` использует мониторный протокол и имеет отдельную границу поведения в JDK 24, см. Q4.

---

## See also

- [Java Concurrency](java-concurrency-interview.md) — основы многопоточности, synchronized, locks, Executor
- [Java 17-21](java-17-21-interview.md) — все новшества Java 17-21, records, sealed classes
- [Java CompletableFuture](java-completable-future-interview.md) — async composition на любых потоках (включая VT)
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — включение Virtual Threads через spring.threads.virtual.enabled
- [Spring @Async](../../frameworks/spring/spring-async-interview.md) — @Async работает с Virtual Threads в Spring Boot 3.2+
- [Spring WebFlux](../../frameworks/spring/spring-webflux-interview.md) — альтернативный реактивный подход (не-блокирующий)
- [Kotlin Coroutines](../kotlin/kotlin-coroutines-interview.md) — сравнение с корутинами Kotlin
- [Reactive Patterns](../../reactive/reactive-patterns-interview.md) — reactive streams как альтернатива VT
- [JVM Performance Tuning](../../performance/jvm-performance-tuning-interview.md) — настройка JVM при использовании VT
- [Thread Pools](java-concurrency-interview.md) — ThreadPoolExecutor концепции (почему не нужны для VT)
- [Java 22–25](java-22-25-interview.md) — что нового после LTS 21: FFM, gatherers, scoped values, generational ZGC, PQC.
