---
title: "Вопросы на собеседовании: Многопоточность в Java"
description: "Комплексное руководство по вопросам собеседования на тему Java Concurrency: потоки, синхронизация, locks, atomic, ExecutorService, CompletableFuture, virtual threads, structured concurrency."
tags:
  - interview
  - programming-languages
  - java-concurrency-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Concurrency"
  - "Java Concurrency interview"
  - "Java потоки интервью"
prerequisites:
  - "[[java-concurrency-basics]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Многопоточность в Java

Комплексное руководство по вопросам собеседования на тему `Java Concurrency` для `Senior Java Developer`. Включает потоки, синхронизацию, `java.util.concurrent`, `CompletableFuture`, `Virtual Threads` и `Structured Concurrency`.

## Полезные ссылки

### Официальная документация

- [Java Concurrency Tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/) — базовое руководство Oracle
- [java.util.concurrent Package](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html) — Javadoc пакета
- [Java Memory Model (JLS 17)](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html) — спецификация JMM
- [JEP 444: Virtual Threads](https://openjdk.org/jeps/444) — спецификация виртуальных потоков
- [JEP 453: Structured Concurrency](https://openjdk.org/jeps/453) — спецификация структурированной конкурентности

### Baeldung

- [Java Concurrency Interview Questions — Baeldung](https://www.baeldung.com/java-concurrency-interview-questions) — вопросы с ответами по многопоточности
- [Java Concurrency Series — Baeldung](https://www.baeldung.com/java-concurrency) — серия статей по всем аспектам конкурентности
- [What Is Thread-Safety and How to Achieve It? — Baeldung](https://www.baeldung.com/java-thread-safety) — потокобезопасность и способы её достижения
- [Life Cycle of a Thread in Java — Baeldung](https://www.baeldung.com/java-thread-lifecycle) — жизненный цикл потока с диаграммами

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Потоки: создание, жизненный цикл, приоритеты**
- [Q1. (!) В чем разница между `Process` и `Thread`?](#q1--в-чем-разница-между-process-и-thread)
- [Q2. Как создать поток и запустить его?](#q2-как-создать-поток-и-запустить-его)
- [Q3. (!) Какие состояния есть у `Thread`?](#q3--какие-состояния-есть-у-thread)
- [Q4. Что такое `Thread Priority`?](#q4-что-такое-thread-priority)
- [Q5. (!) В чем разница между `Runnable` и `Callable`?](#q5--в-чем-разница-между-runnable-и-callable)
- [Q6. Что такое `Daemon Thread`?](#q6-что-такое-daemon-thread)
- [Q7. (!) Что такое `interrupt()`, `isInterrupted()`, `InterruptedException`?](#q7--что-такое-interrupt-isinterrupted-interruptedexception)
- [Q8. В чем разница между `yield()`, `join()` и `sleep()`?](#q8-в-чем-разница-между-yield-join-и-sleep)

**`Java Memory Model`, `volatile`, `final`**
- [Q9. (!) Что такое `Java Memory Model` (`JMM`)?](#q9--что-такое-java-memory-model-jmm)
- [Q10. (!) Что такое `volatile`? Что гарантирует `JMM` для `volatile` полей?](#q10--что-такое-volatile-что-гарантирует-jmm-для-volatile-полей)
- [Q11. Какие гарантии дает `JMM` для `final` полей?](#q11-какие-гарантии-дает-jmm-для-final-полей)
- [Q12. (!) Что такое `happens-before`?](#q12--что-такое-happens-before)

**Синхронизация: `synchronized`, `wait/notify`, потокобезопасность**
- [Q13. (!) Что такое `synchronized` блок и метод?](#q13--что-такое-synchronized-блок-и-метод)
- [Q14. В чем преимущество `synchronized` блока перед методом?](#q14-в-чем-преимущество-synchronized-блока-перед-методом)
- [Q15. (!) Разница между блокировкой на уровне класса и объекта](#q15--разница-между-блокировкой-на-уровне-класса-и-объекта)
- [Q16. Какова цель `wait()`, `notify()` и `notifyAll()`?](#q16-какова-цель-wait-notify-и-notifyall)
- [Q17. Что такое потокобезопасный класс?](#q17-что-такое-потокобезопасный-класс)

**Атомарные операции и классы**
- [Q18. (!) Что такое `Atomic` классы и `CAS`?](#q18--что-такое-atomic-классы-и-cas)
- [Q19. Чем `AtomicInteger` лучше `synchronized int`?](#q19-чем-atomicinteger-лучше-synchronized-int)

**Locks: `ReentrantLock`, `ReadWriteLock`, `StampedLock`**
- [Q20. (!) Что такое `ReentrantLock` и чем он лучше `synchronized`?](#q20--что-такое-reentrantlock-и-чем-он-лучше-synchronized)
- [Q21. (!) Что такое `ReadWriteLock` и `StampedLock`?](#q21--что-такое-readwritelock-и-stampedlock)
- [Q22. Что такое `Condition` в `java.util.concurrent.locks`?](#q22-что-такое-condition-в-javautilconcurrentlocks)

**Deadlock, Livelock, Starvation, Race Condition**
- [Q23. (!) Что такое `Deadlock`? Как предотвратить?](#q23--что-такое-deadlock-как-предотвратить)
- [Q24. В чем разница между `Deadlock`, `Livelock` и `Starvation`?](#q24-в-чем-разница-между-deadlock-livelock-и-starvation)
- [Q25. (!) Что такое `Race Condition`?](#q25--что-такое-race-condition)

**`ThreadLocal`**
- [Q26. Что такое `ThreadLocal`?](#q26-что-такое-threadlocal)
- [Q27. В чем разница между `ThreadLocal` и `InheritableThreadLocal`?](#q27-в-чем-разница-между-threadlocal-и-inheritablethreadlocal)

**`Executor`, пулы потоков**
- [Q28. (!) Что такое `Executor` и `ExecutorService`?](#q28--что-такое-executor-и-executorservice)
- [Q29. (!) Какие реализации `ExecutorService` есть в стандартной библиотеке?](#q29--какие-реализации-executorservice-есть-в-стандартной-библиотеке)
- [Q30. Разница между `shutdown()`, `shutdownNow()` и `awaitTermination()`](#q30-разница-между-shutdown-shutdownnow-и-awaittermination)
- [Q31. Разница между `submit()` и `execute()`](#q31-разница-между-submit-и-execute)
- [Q32. Что такое `ForkJoinPool` и work-stealing?](#q32-что-такое-forkjoinpool-и-work-stealing)

**`Future`, `CompletableFuture`**
- [Q33. (!) Что такое `Future` и `FutureTask`?](#q33--что-такое-future-и-futuretask)
- [Q34. (!) Что такое `CompletableFuture`?](#q34--что-такое-completablefuture)
- [Q35. (!) Разница между `thenApply()`, `thenCompose()` и `thenCombine()`](#q35--разница-между-thenapply-thencompose-и-thencombine)
- [Q36. Как обрабатывать исключения в `CompletableFuture`?](#q36-как-обрабатывать-исключения-в-completablefuture)
- [Q37. Как выполнить несколько `CompletableFuture` параллельно?](#q37-как-выполнить-несколько-completablefuture-параллельно)

**Синхронизаторы: `CountDownLatch`, `CyclicBarrier`, `Semaphore`, `Phaser`**
- [Q38. (!) Что такое `CountDownLatch` и `CyclicBarrier`?](#q38--что-такое-countdownlatch-и-cyclicbarrier)
- [Q39. Что такое `Semaphore`?](#q39-что-такое-semaphore)
- [Q40. Что такое `Phaser` и `Exchanger`?](#q40-что-такое-phaser-и-exchanger)

**Concurrent Collections**
- [Q41. (!) Что такое `Concurrent Collection Classes`?](#q41--что-такое-concurrent-collection-classes)
- [Q42. Как работает `ConcurrentHashMap`?](#q42-как-работает-concurrenthashmap)
- [Q43. Что такое `BlockingQueue`?](#q43-что-такое-blockingqueue)

**Практические задачи**
- [Q44. Как решить `Producer-Consumer` проблему?](#q44-как-решить-producer-consumer-проблему)
- [Q45. Что такое `Java Thread Dump` и как его получить?](#q45-что-такое-java-thread-dump-и-как-его-получить)

**Virtual Threads и Structured Concurrency (Java 21+)**
- [Q46. (!) Что такое `Virtual Threads` и чем они отличаются от platform threads?](#q46--что-такое-virtual-threads-и-чем-они-отличаются-от-platform-threads)
- [Q47. Когда использовать и когда НЕ использовать `Virtual Threads`?](#q47-когда-использовать-и-когда-не-использовать-virtual-threads)
- [Q48. (!) Что такое thread pinning в контексте `Virtual Threads`?](#q48--что-такое-thread-pinning-в-контексте-virtual-threads)
- [Q49. Что такое `Structured Concurrency`?](#q49-что-такое-structured-concurrency)
- [Q50. Что такое `Scoped Values` и чем они лучше `ThreadLocal`?](#q50-что-такое-scoped-values-и-чем-они-лучше-threadlocal)

**`ForkJoin`, `CompletableFuture` цепочки, синхронизаторы**
- [Q51. (!) Как работает `ForkJoinPool` и алгоритм work-stealing подробно?](#q51--как-работает-forkjoinpool-и-алгоритм-work-stealing-подробно)
- [Q52. (!) Как построить сложную цепочку `CompletableFuture` с обработкой ошибок?](#q52--как-построить-сложную-цепочку-completablefuture-с-обработкой-ошибок)
- [Q53. Что такое `StampedLock` и когда его использовать вместо `ReadWriteLock`?](#q53-что-такое-stampedlock-и-когда-его-использовать-вместо-readwritelock)
- [Q54. Что такое `Phaser` и чем он отличается от `CountDownLatch` и `CyclicBarrier`?](#q54-что-такое-phaser-и-чем-он-отличается-от-countdownlatch-и-cyclicbarrier)
- [Q55. Что такое `Exchanger` и в каких сценариях применяется?](#q55-что-такое-exchanger-и-в-каких-сценариях-применяется)
- [Q56. Как использовать `StructuredTaskScope` для параллельных запросов с отменой?](#q56-как-использовать-structuredtaskscope-для-параллельных-запросов-с-отменой)

---

## Q1. (!) В чем разница между `Process` и `Thread`?

**Процесс** — выполняющаяся программа с собственным адресным пространством и ресурсами ОС. **Поток** — последовательность исполнения внутри процесса. В Java объект `Process` управляет запущенным нативным процессом, например полученным через `ProcessBuilder.start()`; `Thread` представляет поток текущей JVM. Это разные API и разные уровни изоляции. См. [Process Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Process.html).

| Характеристика | Процесс | Поток JVM |
|---|---|---|
| Память | Свое адресное пространство; Java-куча другой JVM автоматически не разделяется | Общая куча текущей JVM; у каждого потока собственные стек и логический `pc` |
| Общие данные | Обмен через IPC: каналы, сокеты, явно организованную shared memory | Ссылки на общие объекты и поля `static` одной загруженной версии класса |
| Создание в Java | Например, `ProcessBuilder.start()` | Например, `Thread.start()` или `Thread.Builder` |
| Завершение | Меняет доступность самого процесса и может затронуть зависящие от него компоненты | Необработанное исключение обычно завершает этот поток, не обязательно всю JVM |

Общая память не означает автоматической потокобезопасности: локальная переменная может содержать ссылку на общий изменяемый объект. `static` не создаёт отдельную копию на каждый поток; при этом классы, загруженные разными class loaders, могут иметь разные статические поля. Разделение стека/кучи описывает [JVMS 21, §2.5](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5).

```java
public class ThreadFailureExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = Thread.ofPlatform().start(() -> {
            throw new IllegalStateException("worker failure");
        });
        worker.join();
        System.out.println("main continues");
    }
}
```

В примере стандартный обработчик печатает ошибку в stderr, но main продолжает работу после join. JVM может завершиться, когда закончились все non-daemon threads, по `System.exit()` или из-за других причин; отсутствие пользовательского `UncaughtExceptionHandler` само по себе не делает обычное исключение аварией процесса. См. [Thread Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html).

Из этого сравнения нельзя вывести универсальные микросекунды создания, обязательный сброс TLB при каждом переключении или фиксированное преимущество любого потока над любым процессом. Стоимость зависит от ОС, архитектуры, JVM и типа потока; в Java 21 `Thread` может быть platform или virtual. Базовая модель процессов/потоков — в [Oracle Concurrency Tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/procthread.html).


## Q2. Как создать поток и запустить его?

```java
Runnable task = () -> System.out.println(Thread.currentThread().getName());
Thread first = Thread.ofPlatform().name("first").unstarted(task);
Thread second = Thread.ofPlatform().name("second").unstarted(task);
first.run();
second.start();
second.join();
```

Поток создаётся объектом `Thread`, а запускается методом `start()`. Есть два способа задать его работу.

**1. Через `Runnable` (предпочтительный):**

```java
Thread thread = new Thread(() -> System.out.println("Hello from thread!"));
thread.start();
```

**2. Наследование от `Thread`:**

```java
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Hello from MyThread!");
    }
}
new MyThread().start();
```

**Почему предпочтителен `Runnable`.** Java не поддерживает множественное наследование классов: если унаследоваться от `Thread`, класс уже не сможет расширить ничего другого. Реализуя `Runnable`, вы отделяете задачу (что делать) от механизма запуска (поток) — класс остаётся свободным для наследования и легче тестируется.

**Подводный камень.** В показанном примере с platform threads прямой вызов `first.run()` выполняет задачу в вызывающем потоке. Вызов `second.start()` запускает её в потоке `second`.

## Q3. (!) Какие состояния есть у `Thread`?

У потока шесть состояний из перечисления `Thread.State`. Конкретный поток может посетить только часть состояний.

1. **`NEW`** — поток создан, но `start()` ещё не вызван
2. **`RUNNABLE`** — поток выполняется или готов к выполнению (ждёт, когда планировщик даст ему CPU). Java не различает «выполняется» и «готов» — оба попадают в `RUNNABLE`
3. **`BLOCKED`** — ждёт захвата монитора на входе в `synchronized` блок (монитор занят другим потоком)
4. **`WAITING`** — ждёт бессрочно, пока его не разбудят: `Object.wait()`, `Thread.join()`, `LockSupport.park()`
5. **`TIMED_WAITING`** — то же, но с таймаутом: `Thread.sleep(ms)`, `wait(ms)`, `join(ms)`
6. **`TERMINATED`** — поток завершил выполнение (вышел из `run()` или упал с исключением)

**Тонкость для собеседования.** Platform thread в нативном I/O может отображаться в JVM как `RUNNABLE`, пока ОС ждёт данные. Виртуальный поток при поддерживаемом ожидании может быть припаркован в `WAITING` или `TIMED_WAITING`. Состояние `BLOCKED` означает ожидание монитора, в том числе повторного входа после `Object.wait()`.

```text
Создали Thread → вызвали start() → поток вызвал wait() под монитором
Другой поток вызвал interrupt(), пока монитор ещё занят
Поток снова получил монитор → обработал исключение → вышел из run()
```

**Что происходит после прерывания.** Сам вызов `interrupt()` не завершает поток. При прерванном `Object.wait()` поток восстанавливает захват монитора, затем получает `InterruptedException`. Пока монитор занят, возможен `BLOCKED`. Состояние `TERMINATED` наступает после завершения выполнения. [JLS §17.2](https://docs.oracle.com/en/java/javase/26/docs/specs/jls/jls-17.html#jls-17.2)

## Q4. Что такое `Thread Priority`?

Приоритет — целое число от 1 до 10, которое планировщик использует как **подсказку**, кому чаще давать CPU. Потоки с большим приоритетом получают больше шансов на выполнение, но это **не гарантия**: реальное поведение определяет планировщик ОС и может полностью игнорировать приоритеты Java.

```java
Thread.MIN_PRIORITY  // 1
Thread.NORM_PRIORITY // 5 (нормальный уровень)
Thread.MAX_PRIORITY  // 10

Thread t = new Thread(task);
t.setPriority(Thread.MAX_PRIORITY);
```

В JDK 21 начальный приоритет platform thread, созданного через `new Thread`, равен приоритету создателя с учётом максимума группы нового потока. Например, поток с приоритетом 8 создаёт поток в группе с максимумом 6. Начальный приоритет нового потока равен 6. У virtual thread приоритет всегда равен `NORM_PRIORITY`, вызов `setPriority` его не меняет. [Thread в JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html)

**Эмпирическое правило.** Никогда не закладывайте корректность программы в приоритеты: они влияют только на статистику планирования, но не на порядок выполнения. Нужна гарантированная очерёдность — используйте явную синхронизацию (`wait/notify`, `Lock`, `CountDownLatch`), а не приоритеты.

## Q5. (!) В чем разница между `Runnable` и `Callable`?

Оба — функциональные интерфейсы для задачи, выполняемой в потоке. Главное различие: **`Callable` возвращает результат и может бросать checked-исключения, а `Runnable` — нет.** Поэтому `Runnable` подходит для «выстрелил и забыл», а `Callable` — когда нужен результат или контролируемая обработка ошибок.

| Характеристика | `Runnable` | `Callable<V>` |
|---|---|---|
| Метод | `void run()` | `V call() throws Exception` |
| Возвращаемое значение | Нет | Есть (`V`) |
| Checked exceptions | Не может бросить | Может бросить |
| Используется с | `Thread`, `ExecutorService` | `ExecutorService` |

`Thread` принимает только `Runnable`: чтобы запустить `Callable`, его отдают в `ExecutorService.submit()` и получают результат через `Future`.

```java
Runnable task = () -> System.out.println("Running");
new Thread(task).start();

Callable<Integer> callable = () -> {
    TimeUnit.SECONDS.sleep(1);
    return 42;
};
ExecutorService executor = Executors.newSingleThreadExecutor();
Future<Integer> future = executor.submit(callable);
Integer result = future.get();
executor.shutdown();
```

## Q6. Что такое `Daemon Thread`?

`Daemon Thread` — фоновый поток, который **не удерживает JVM от завершения**. JVM работает, пока жив хотя бы один не-daemon (пользовательский) поток; как только последний из них завершился, JVM резко останавливает все daemon-потоки (без гарантии доработки и без выполнения `finally`) и выходит.

```java
Thread daemon = new Thread(() -> {
    while (true) {
    }
});
daemon.setDaemon(true);
daemon.start();
```

Типичные примеры: сборщик мусора (`GC`), финализатор, потоки мониторинга — все они должны жить, пока работает приложение, и умирать вместе с ним.

**Подводные камни.**
- `setDaemon(true)` нужно вызвать **до** `start()`, иначе будет `IllegalThreadStateException`.
- В daemon-потоке нельзя выполнять работу, которую обязательно надо завершить (запись в файл, флаш буфера): JVM может убить его в любой момент, не дав доработать.

## Q7. (!) Что такое `interrupt()`, `isInterrupted()`, `InterruptedException`?

Прерывание в Java работает кооперативно: сигнал передаётся потоку, а код выбирает, как завершиться или передать его дальше. В JDK 21 вызов `Thread.stop()` уже бросает `UnsupportedOperationException`.

- **`interrupt()`** — выставляет флаг прерывания у целевого потока (просьба остановиться)
- **`isInterrupted()`** — проверяет флаг, **не сбрасывая** его
- **`Thread.interrupted()`** — статический метод: проверяет флаг текущего потока и **сбрасывает** его

Прерываемые `sleep()`, `wait()` и `join()` сообщают о прерывании через `InterruptedException` и сбрасывают флаг. Для `Object.wait()` получение исключения может задержаться до повторного захвата монитора. Если исключение обрабатывает текущий уровень, он решает, завершить работу или восстановить флаг для вызывающего кода:

```java
Thread worker = new Thread(() -> {
    while (!Thread.currentThread().isInterrupted()) {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            break;
        }
    }
    System.out.println("Поток корректно завершён");
});
worker.start();
worker.interrupt();
```

**Рекомендация.** В `catch (InterruptedException)` всегда либо восстанавливайте флаг (`Thread.currentThread().interrupt()`), либо пробрасывайте исключение выше. Молча «глотать» `InterruptedException` — антипаттерн: вышестоящий код потеряет сигнал об отмене и не сможет корректно завершиться.

## Q8. В чем разница между `yield()`, `join()` и `sleep()`?

Все три влияют на ход выполнения, но решают разные задачи. Все три сохраняют захваченные посторонние мониторы. Реализация `join()` для platform thread может ждать через `this.wait()` и отпускать монитор самого объекта `Thread` на время ожидания.

| Метод | Что делает | Освобождает монитор? | Бросает `InterruptedException`? |
|---|---|---|---|
| `yield()` | Подсказка планировщику уступить CPU | Нет | Нет |
| `sleep(ms)` | Приостанавливает поток на N мс | Нет | Да |
| `join()` | Ждёт завершения другого потока | Посторонние мониторы сохраняются | Да |

- **`yield()`** — лишь намёк планировщику «можешь дать поработать другим»; ОС вправе его проигнорировать. На практике почти не нужен.
- **`sleep(ms)`** — пауза на заданное время, поток переходит в `TIMED_WAITING`.
- **`join()`** — текущий поток ждёт, пока завершится другой; удобно для дожидания результата.

```java
Thread t = new Thread(() -> {
});
t.start();
t.join();
System.out.println("t завершён");
```

## Q9. (!) Что такое `Java Memory Model` (`JMM`)?

`JMM` (Java Memory Model) — спецификация (JLS Chapter 17), которая отвечает на главный вопрос многопоточности: **при каких условиях изменение, сделанное одним потоком, гарантированно видно другому**. Она задаёт правила видимости и определяет, какие переупорядочения операций JVM и процессор имеют право делать.

JMM оперирует четырьмя понятиями:

1. **Видимость** — когда запись одного потока становится видна чтению другого
2. **Упорядочение** — компилятор, JIT и CPU могут переставлять инструкции ради оптимизации, и без синхронизации другой поток может увидеть их в другом порядке
3. **Атомарность** – неделимость операции (например, JLS §17.7 допускает раздельный доступ к двум половинам обычного `long` или `double`; ограничение не привязано к разрядности платформы)
4. **`happens-before`** – базовое отношение: оно ограничивает, какие записи разрешено наблюдать чтению

**Почему это важно.** Без отношения happens-before между записью и чтением общей переменной цикл может так и не увидеть обновление. Для обмена состоянием нужен подходящий механизм синхронизации.

Подробнее о том, как `JMM` связана с устройством `JVM`, см. в [вопросах по JVM](../../jvm/jvm-interview.md).

## Q10. (!) Что такое `volatile`? Что гарантирует `JMM` для `volatile` полей?

`volatile` задаёт правила видимости и порядка операций. По JMM запись в volatile-поле happens-before каждого последующего чтения этого поля в порядке синхронизации. Через транзитивность действия перед записью упорядочены и перед действиями читателя после чтения. Составное обновление вроде `count++` по-прежнему состоит из чтения, вычисления и записи.

```java
public class VolatileFlag {
    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    public void work() {
        while (running) {
        }
    }
}
```

**Главное ограничение.** `volatile` **не обеспечивает атомарность** составных операций. `count++` — это три действия (прочитать, прибавить, записать), и между ними другой поток может вклиниться. Даже с `volatile` инкремент остаётся гонкой — для него нужны `Atomic`-классы или `synchronized`.

**Сценарий применения.** `volatile` идеален для флага-семафора (`boolean running`, `boolean initialized`), где один поток только пишет, а другие только читают. Для счётчиков и любых read-modify-write — нет.

## Q11. Какие гарантии дает `JMM` для `final` полей?

JMM даёт `final`-полям особую гарантию: значение, присвоенное `final`-полю в конструкторе, видно всем потокам **без какой-либо синхронизации** — но только если ссылка на объект не «утекла» наружу до завершения конструктора. То есть другой поток, получивший полностью сконструированный объект, гарантированно увидит проинициализированные `final`-поля, а не их значения по умолчанию (`0`/`null`).

```java
public class ImmutableHolder {
    private final int value;
    private final List<String> items;

    public ImmutableHolder(int value, List<String> items) {
        this.value = value;
        this.items = Collections.unmodifiableList(new ArrayList<>(items));
    }
}
```

**Почему это важно.** Гарантия относится к значениям `final` после того, как читатель получил корректно построенный объект. Если ссылка записана в обычное поле, другой поток может так и не увидеть её в цикле. Для предсказуемой передачи ссылки используйте, например, `volatile` или общий монитор. Без преждевременной публикации `this` гарантии охватывают и состояние объекта, на который указывает `final`-поле, на момент завершения конструктора. Последующим изменениям этого объекта нужна своя синхронизация. Подробнее о неизменяемости см. в [вопросах по паттернам](../../design-patterns/design-patterns-interview.md).

## Q12. (!) Что такое `happens-before`?

`happens-before` задаёт порядок действий, существенный для видимости по JMM. Если запись `x = 42` предшествует чтению по happens-before, читатель не может выбрать запись, вытесненную этой записью в данном порядке. Если между ней и чтением по happens-before записано `x = 43`, чтение увидит 43 при отсутствии иных записей. Data race возникает, когда два доступа конфликтуют: они обращаются к одной переменной, хотя бы один пишет и между ними нет happens-before ни в одном направлении.

Отношение `happens-before` создаётся не магически, а конкретными правилами:

1. **Program Order** — внутри одного потока предшествующий по коду оператор `hb` последующего
2. **Monitor Lock** — `unlock()` монитора `hb` последующего `lock()` того же монитора (так `synchronized` обеспечивает видимость)
3. **Volatile** — запись в `volatile`-поле `hb` его последующего чтения
4. **Thread Start** — `thread.start()` `hb` первой инструкции в `run()` (новый поток видит всё, что было до старта)
5. **Thread Join** – действия потока `hb` успешного возврата другого потока из `join()` после завершения первого
6. **Транзитивность** — если A `hb` B и B `hb` C, то A `hb` C; именно она связывает правила в цепочки

**Как этим пользоваться на собеседовании.** Для общей переменной найдите конфликтующие доступы, затем проверьте порядок всех записей и чтения. Цепочка от одной записи до чтения сама по себе не исключает других записей.

## Q13. (!) Что такое `synchronized` блок и метод?

`synchronized` — встроенный в язык механизм взаимного исключения: поток входит в защищённую секцию, только захватив **монитор** (intrinsic lock) объекта. Монитором владеет лишь один поток в момент времени, остальные ждут в состоянии `BLOCKED`. У каждого Java-объекта есть такой монитор.

```java
class MethodCounter {
    private int count;

    synchronized void increment() {
        count++;
    }
}

class BlockCounter {
    private final Object lock = new Object();
    private int count;

    void increment() {
        synchronized (lock) {
            count++;
        }
    }
}
```

`synchronized` решает сразу две задачи — взаимное исключение и видимость:

- **Взаимное исключение** — в критической секции одновременно лишь один поток
- **Видимость** — при входе в блок поток видит все изменения, сделанные предыдущим владельцем монитора (благодаря `happens-before` между `unlock` и `lock`)
- **Реентерабельность** — поток может повторно захватить монитор, который уже держит; без этого вложенные `synchronized`-вызовы того же объекта приводили бы к самоблокировке
- **`happens-before`** — `unlock` монитора `hb` последующего `lock` того же монитора

Именно поэтому `synchronized` достаточно для большинства задач: он закрывает и атомарность секции, и видимость её результатов одним механизмом.

## Q14. В чем преимущество `synchronized` блока перед методом?

```text
У счёта есть баланс и отдельная история наблюдений. Записи наблюдений служат телеметрией.
Чтение баланса должно продолжаться, пока другой поток пишет историю. Потеря записи телеметрии допустима.
Операции с каждым ресурсом требуют взаимного исключения. Как ограничить область блокировки?
```

Блок даёт более тонкий контроль, и всё это снижает конкуренцию (contention) за блокировку:

1. **Гранулярность** — синхронизируется только критическая секция, а не весь метод; чем короче секция под блокировкой, тем меньше потоки ждут друг друга
2. **Выбор монитора** — можно завести разные объекты-мониторы под разные ресурсы, чтобы независимые операции шли параллельно
3. **Защита от чужого монитора** — `synchronized`-метод блокирует на `this`, до которого может «дотянуться» внешний код; приватный объект-замок (`private final Object lock`) такую блокировку извне исключает

```java
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private final Object balanceLock = new Object();
    private final Object historyLock = new Object();
    private final List<String> observations = new ArrayList<>();
    private int balance;

    public int balance() {
        synchronized (balanceLock) {
            return balance;
        }
    }

    public void credit(int amount) {
        synchronized (balanceLock) {
            balance += amount;
        }
    }

    public void recordObservation(String message) {
        synchronized (historyLock) {
            observations.add(message);
        }
    }
}
```

Баланс и наблюдения защищены отдельными мониторами. Если запись обязательна как часть бухгалтерской операции, нужна совместная фиксация. Для долговечных данных обновление баланса и запись журнала проводят в одной транзакции. Один Java-монитор обеспечит взаимное исключение в процессе, но сам по себе не откатит частичное изменение.

## Q15. (!) Разница между блокировкой на уровне класса и объекта

Какие вызовы конкурируют за монитор, если два потока работают с `first` и `second`?

Различие сводится к тому, **какой монитор захватывается**. Экземплярная блокировка использует монитор конкретного объекта (`this`), классовая — единственный монитор `Class`-объекта, общий для всех экземпляров. Это два разных монитора, и они **не пересекаются**: поток в экземплярном `synchronized`-методе и поток в статическом `synchronized`-методе того же класса друг друга не блокируют.

| Тип блокировки | Монитор | Область действия |
|---|---|---|
| Уровень объекта | `this` | Только один экземпляр |
| Уровень класса | `ClassName.class` | Статические синхронизированные методы этого класса |

```java
class Counter {
    synchronized void instanceMethod() {}
    static synchronized void classMethod() {}
}

Counter first = new Counter();
Counter second = new Counter();
```

Если два потока вызывают `synchronized` экземплярный метод для **разных** объектов — они **не блокируют** друг друга. Для **статических** `synchronized` методов — конкурируют при одновременном захвате монитора одного и того же класса.

## Q16. Какова цель `wait()`, `notify()` и `notifyAll()`?

```text
Поток A должен ждать, пока общий флаг ready станет true.
Поток B меняет флаг, когда данные готовы. Оба используют один объект monitor.
Как организовать ожидание и уведомление?
```

Это три метода класса `Object` для межпоточной координации по схеме «жди условие — сигналь о его выполнении». Все они **обязаны вызываться внутри `synchronized` на том же мониторе**, иначе будет `IllegalMonitorStateException`.

- **`wait()`** — поток **освобождает монитор** (в этом ключевое отличие от `sleep()`) и засыпает в `WAITING`, давая другим войти в секцию и изменить состояние
- **`notify()`** — будит один произвольный поток, ожидающий на этом мониторе
- **`notifyAll()`** — будит все ожидающие потоки; они конкурируют за монитор и входят по очереди

```java
synchronized (sharedObject) {
    while (!condition) {
        sharedObject.wait(); // ВСЕГДА в цикле, не в if!
    }
    // condition выполнено — работаем
}

// Другой поток:
synchronized (sharedObject) {
    condition = true;
    sharedObject.notifyAll(); // предпочтительнее notify()
}
```

**Почему `while`, а не `if`.** `wait()` всегда оборачивают в цикл `while`, проверяющий условие, по двум причинам: во-первых, бывают **spurious wakeups** (ложные пробуждения без вызова `notify`); во-вторых, после `notifyAll()` несколько потоков просыпаются, но условие к моменту захвата монитора может уже не выполняться (другой поток успел его «забрать»). Цикл перепроверяет условие после пробуждения и при необходимости снова уходит в `wait()`. С `if` поток продолжил бы работу при ложном условии — это баг.

**Рекомендация.** Предпочитайте `notifyAll()` вместо `notify()`: `notify()` будит произвольный поток, и если он ждёт не того условия, нужный поток может остаться спать навсегда (lost wakeup).

## Q17. Что такое потокобезопасный класс?

Потокобезопасный класс — класс, который ведёт себя корректно при одновременном доступе из множества потоков **без дополнительной синхронизации со стороны вызывающего кода**. То есть клиенту не нужно оборачивать вызовы в свои блокировки — класс сам гарантирует консистентность своего состояния.

Потокобезопасность достигается одним из подходов (или их сочетанием):

1. **Иммутабельность** — `final` поля, нет сеттеров (см. [Java Core](java-core-interview.md))
2. **`synchronized`** — синхронизация критических секций
3. **`Atomic` классы** — lock-free атомарные операции
4. **`ThreadLocal`** — изолированные данные для каждого потока
5. **`Lock` API** — `ReentrantLock`, `ReadWriteLock`
6. **Concurrent collections** — `ConcurrentHashMap`, `CopyOnWriteArrayList`

Примеры из JDK: `StringBuffer`, `ConcurrentHashMap`, `AtomicInteger`, `Vector` (устаревший).

**Важная оговорка.** Потокобезопасность отдельных методов ещё не делает безопасной последовательность вызовов. Даже у `ConcurrentHashMap` связка «проверить, потом изменить» (`if (!map.containsKey(k)) map.put(...)`) — это гонка: между двумя вызовами вклинивается другой поток. Поэтому такие классы дают атомарные комбинированные операции (`putIfAbsent`, `computeIfAbsent`, `merge`).

## Q18. (!) Что такое `Atomic` классы и `CAS`?

Классы из `java.util.concurrent.atomic` предоставляют атомарные операции над отдельной переменной. Сравнение с ожидаемым значением позволяет обновить её условно без прикладного монитора:

```java
AtomicInteger counter = new AtomicInteger(0);
boolean first = counter.compareAndSet(0, 10);
int second = counter.compareAndExchange(0, 20);
int third = counter.compareAndExchange(10, 30);
```

**Как работает CAS.** Операция сравнивает текущее значение с ожидаемым и записывает новое при совпадении. Для своего условного обновления можно перечитывать значение и повторять CAS при конфликте. Сам `incrementAndGet()` по API выполняет атомарный read-modify-write. В OpenJDK 26 он вызывает `Unsafe.getAndAddInt` и прибавляет единицу к возвращённому старому значению. Контракт Java не предписывает конкретную аппаратную инструкцию. [OpenJDK 26 AtomicInteger](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/concurrent/atomic/AtomicInteger.java)

**Компромисс.** В CAS-цикле конкуренция увеличивает число повторов, а планировщик по-прежнему может вытеснить поток. Для горячих счётчиков полезно измерить вариант с `LongAdder`.

Основные классы:

| Класс | Назначение |
|---|---|
| `AtomicInteger`, `AtomicLong` | Атомарный int/long |
| `AtomicBoolean` | Атомарный boolean |
| `AtomicReference<V>` | Атомарная ссылка |
| `AtomicStampedReference<V>` | Ссылка + версия (решает ABA-проблему) |
| `LongAdder`, `LongAccumulator` | Высокопроизводительные счётчики (Java 8+) |

`AtomicStampedReference` решает **ABA-проблему**: при обычном CAS значение могло смениться с A на B и обратно на A — поток этого не заметит и решит, что ничего не менялось. Добавление версии (stamp) ловит такой случай.

`LongAdder` может увеличить пропускную способность обновлений при высокой конкуренции, потому что разбивает счётчик на несколько ячеек (striping): потоки пишут в разные ячейки и не конкурируют за одну переменную, а итог считается суммированием при чтении. Минус – нет атомарного «прочитать-и-обновить», поэтому он годится для счётчиков, но не как замена `AtomicLong` везде.

В примере `compareAndSet` возвращает `true` при успешной записи. `compareAndExchange` возвращает наблюдавшееся значение и записывает новое только при совпадении с ожидаемым. Поэтому `second == 10`, `third == 10`, итоговое значение счётчика равно 30.

## Q19. Чем `AtomicInteger` лучше `synchronized int`?

```java
class MonitorCounter {
    private int count;
    synchronized void increment() { count++; }
}

class AtomicCounter {
    private final AtomicInteger count = new AtomicInteger();
    void increment() { count.incrementAndGet(); }
}
```

Обе реализации корректно увеличивают один счётчик, если все обращения к полю соблюдают выбранный протокол. Монитор может защитить несколько взаимосвязанных действий. `incrementAndGet()` атомарно обновляет один `AtomicInteger` и возвращает новое значение без прикладного монитора. Способ выполнения и затраты зависят от JVM и нагрузки.

Для метрик с интенсивной записью можно сравнить с `LongAdder`. Его `sum()` во время обновлений не представляет атомарный снимок. Если результат инкремента нужен для выдачи последовательного номера или проверки порога, это существенное различие. Для инварианта нескольких полей нужна общая атомарная операция либо совместная блокировка. Измеряйте пропускную способность и задержку на собственной нагрузке. [LongAdder](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/atomic/LongAdder.html)

## Q20. (!) Что такое `ReentrantLock` и чем он лучше `synchronized`?

```text
Обновление общей структуры требует взаимного исключения.
Ожидание захвата должно прерываться. Если захват состоялся, освобождение обязательно и при исключении.
Какой механизм и какой порядок действий подойдут?
```

`ReentrantLock` — это явная блокировка из `java.util.concurrent.locks` с той же семантикой взаимного исключения, что и `synchronized` (тоже реентерабельная), но с гораздо большей гибкостью: блокировкой управляют руками через `lock()`/`unlock()`, а не через границы блока.

```java
private final ReentrantLock lock = new ReentrantLock();

public void update() throws InterruptedException {
    lock.lockInterruptibly();
    try {
        // критическая секция
    } finally {
        lock.unlock(); // Сюда попадаем только после успешного захвата.
    }
}
```

**Главная опасность** — обратная сторона гибкости: освобождение не автоматическое. `unlock()` обязан стоять в `finally`, иначе при исключении блокировка останется захваченной навсегда и все потоки зависнут.

Что даёт `ReentrantLock`, чего нет у `synchronized`:

| Возможность | `synchronized` | `ReentrantLock` |
|---|---|---|
| Попытка захвата (`tryLock`) | Нет | Да |
| Ожидание с таймаутом | Нет | `tryLock(time, unit)` |
| Прерываемое ожидание | Нет | `lockInterruptibly()` |
| Fairness (справедливость) | Нет | `new ReentrantLock(true)` |
| Множественные `Condition` | Один (`wait/notify`) | Несколько `newCondition()` |
| Автоматическое освобождение | Да (при выходе из блока) | Нет (нужен `finally`) |

- **`tryLock()`** позволяет не зависать на блокировке — это инструмент против deadlock (взял что смог, иначе отступил).
- **`lockInterruptibly()`** даёт прервать поток, ждущий блокировку, — с `synchronized` ожидание монитора не прерывается.
- **Fairness** выдаёт блокировку в порядке очереди (против starvation), но снижает пропускную способность.

**Эмпирическое правило.** По умолчанию берите `synchronized` — он проще и не забудешь освободить. Переходите на `ReentrantLock`, только когда реально нужны таймаут, прерываемость, fairness или несколько `Condition`.

## Q21. (!) Что такое `ReadWriteLock` и `StampedLock`?

```text
Несколько потоков читают один кеш, другой поток периодически обновляет записи.
Чтения могут выполняться параллельно. Как организовать чтение и запись?
Что нужно проверить, если чтение началось без захвата обычной блокировки чтения?
```

Оба решают одну задачу — ускорить сценарий «много чтений, мало записей», где обычный взаимоисключающий замок избыточно сериализует читателей.

**`ReadWriteLock`** разделяет блокировку на две: чтение и запись. Много читателей могут держать read-lock **одновременно** (они друг другу не мешают), а write-lock эксклюзивен и не уживается ни с читателями, ни с другими писателями:

```java
ReadWriteLock rwLock = new ReentrantReadWriteLock();

// Множество читателей одновременно
rwLock.readLock().lock();
try { return cache.get(key); }
finally { rwLock.readLock().unlock(); }

// Только один писатель
rwLock.writeLock().lock();
try { cache.put(key, value); }
finally { rwLock.writeLock().unlock(); }
```

**`StampedLock`** (Java 8) идёт дальше и добавляет **оптимистичное чтение** — самый быстрый режим, который вообще не блокирует. Идея: читатель не берёт замок, а просто запоминает «штамп» (версию), читает поля и в конце проверяет `validate(stamp)`. Если между чтением и проверкой никто не писал — данные консистентны, мы сэкономили на блокировке; если писали — откатываемся на обычный read-lock и перечитываем:

```java
StampedLock sl = new StampedLock();

// Оптимистичное чтение — без блокировки!
long stamp = sl.tryOptimisticRead();
double x = this.x, y = this.y;
if (!sl.validate(stamp)) {
    // Была запись — переходим на обычный read lock
    stamp = sl.readLock();
    try { x = this.x; y = this.y; }
    finally { sl.unlockRead(stamp); }
}
return Math.sqrt(x * x + y * y);
```

| Тип | Реентерабельный | Оптимистичное чтение | Upgrade read→write |
|---|---|---|---|
| `ReentrantReadWriteLock` | Да | Нет | Нет |
| `StampedLock` | Нет | Да | Да (`tryConvertToWriteLock`) |

**Компромисс.** Эффект оптимистичного чтения при редких записях нужно измерять. `StampedLock` не реентерабелен. Блокирующая попытка взять write lock при уже удерживаемом несовместимом режиме может привести к самоблокировке. `tryConvertToWriteLock` возвращает 0, если преобразование сейчас невозможно. При освобождении и новом захвате перепроверьте предикат под новым lock. Для реентерабельного захвата выбирайте `ReentrantReadWriteLock`.

## Q22. Что такое `Condition` в `java.util.concurrent.locks`?

```text
Кольцевой буфер ёмкостью 4. Отправители ждут свободного места, получатели ждут элемент.
Нужно отдельно уведомлять ожидающих в двух группах. Как организовать ожидание с одним Lock?
```

`Condition` — это `wait()`/`notify()` для `Lock`: `await()` усыпляет поток и отпускает замок, `signal()`/`signalAll()` будят ожидающих. Ключевое преимущество — на одном `Lock` можно завести **несколько** независимых очередей ожидания (по одной на каждое условие), тогда как `synchronized` даёт лишь одну на монитор:

```java
private final Lock lock = new ReentrantLock();
private final Condition notFull = lock.newCondition();
private final Condition notEmpty = lock.newCondition();

public void put(E item) throws InterruptedException {
    lock.lock();
    try {
        while (count == capacity) notFull.await();
        items[putIndex] = item;
        putIndex = (putIndex + 1) % capacity;
        count++;
        notEmpty.signal();
    } finally {
        lock.unlock();
    }
}

public E take() throws InterruptedException {
    lock.lock();
    try {
        while (count == 0) notEmpty.await();
        E item = items[takeIndex];
        items[takeIndex] = null;
        takeIndex = (takeIndex + 1) % capacity;
        count--;
        notFull.signal();
        return item;
    } finally {
        lock.unlock();
    }
}
```

**Почему это эффективнее.** В примере выше «не полна» и «не пуста» — разные условия. Раздельные `Condition` будят только нужных: `notEmpty.signal()` поднимает читателя, не трогая писателей. С `synchronized` пришлось бы звать `notifyAll()` и будить всех подряд, включая тех, чьё условие не выполнено — они зря проснутся, перепроверят и снова уснут. Как и `wait()`, `await()` вызывают в цикле `while`.

## Q23. (!) Что такое `Deadlock`? Как предотвратить?

`Deadlock` (взаимоблокировка) — два или более потока навсегда зависают, потому что каждый ждёт ресурс, удерживаемый другим, и никто не готов отпустить свой. Классический случай — два потока берут две блокировки в **противоположном порядке**:

```java
Object lock1 = new Object(), lock2 = new Object();

new Thread(() -> {
    synchronized (lock1) {
        synchronized (lock2) { /* ... */ }
    }
}).start();

new Thread(() -> {
    synchronized (lock2) {
        synchronized (lock1) { /* ... */ }
    }
}).start();
```

Deadlock возможен, только когда **одновременно** выполнены все четыре условия Коффмана — убери любое, и взаимоблокировки не будет:
1. **Mutual Exclusion** — ресурс используется эксклюзивно
2. **Hold and Wait** — поток держит один ресурс и ждёт другой, не отпуская первый
3. **No Preemption** — ресурс нельзя насильно отобрать
4. **Circular Wait** — есть цикл ожидания (A ждёт B, B ждёт A)

**Способы предотвращения** (каждый «ломает» одно из условий):
- **Единый порядок захвата блокировок** (lock ordering) — самый надёжный приём; если все берут A раньше B, цикл невозможен (ломает Circular Wait)
- **`tryLock()` с таймаутом** — взял не всё за отведённое время → отпустил захваченное и повторил (ломает Hold and Wait)
- Избегать вложенных `synchronized` — не держать одну блокировку, запрашивая другую
- Использовать готовые средства `java.util.concurrent` вместо ручной синхронизации

Если первый поток уже держит A, а второй держит B, каждый будет ждать освобождения монитора, который удерживает другой.

## Q24. В чем разница между `Deadlock`, `Livelock` и `Starvation`?

Все три проблемы мешают прогрессу, но по разным причинам.

| Проблема | Что происходит с участниками | Могут ли другие потоки работать? |
|---|---|---|
| **Deadlock** | Участники циклически ждут ресурсы, удерживаемые друг другом | Да, если не зависят от этого цикла |
| **Livelock** | Участники выполняют действия и реагируют друг на друга, но полезная работа не продвигается | Да |
| **Starvation** | Отдельный поток систематически не получает нужный ресурс, хотя другие продвигаются | Да |

- **Deadlock (взаимная блокировка).** Например, один поток удерживает lock A и ждёт B, а второй удерживает B и ждёт A. Отсутствие прогресса у этих потоков не означает простоя CPU или всей JVM.
- **Livelock.** Например, два участника одновременно освобождают захваченный ресурс после неудачного `tryLock()`, затем синхронно повторяют попытку и снова мешают друг другу. Аналогия — два человека в коридоре, которые всё время уступают друг другу в одну сторону.
- **Starvation (голодание).** Например, поток долго не получает блокировку, потому что другие постоянно его обходят. Причиной может быть политика выдачи ресурса или планирования; голодание не сводится к низкому приоритету потока. Определения приведены в [Oracle Concurrency Tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/starvelive.html).

**Границы fairness.** `new ReentrantLock(true)` при конкуренции отдаёт предпочтение дольше ожидающему эту блокировку потоку. Это не обещание справедливого планирования CPU и не универсальное устранение голодания. Кроме того, `tryLock()` **без тайм-аута** не соблюдает fairness и может захватить свободный lock перед уже ожидающими. Проверяйте, какой ресурс недоступен, и выбирайте решение для него; порядок захвата locks помогает против циклов ожидания, но не обеспечивает справедливого планирования. См. [Java 21: ReentrantLock](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/locks/ReentrantLock.html).


## Q25. (!) Что такое `Race Condition`?

В обоих запусках работают по два потока. Считайте, что оба участника первого запуска достигли барьера до таймаута и прерываний не было. Сравните значения счётчика после каждого запуска.

**Race condition** — нарушение корректности, зависящее от порядка конкурирующих действий. Типичные составные последовательности — **check-then-act** («проверить, затем действовать») и **read-modify-write** («прочитать, изменить, записать»). Даже если отдельные методы потокобезопасны, вся последовательность не становится атомарной.

Например, после `map.containsKey(key)` другой поток может удалить ключ до `map.get(key)`. У `ConcurrentHashMap` второй вызов вернёт `null`; сам `get()` не бросает NPE из-за отсутствия ключа. NPE возможен при последующей распаковке `Integer` в `int` или разыменовании null. Если нужен текущий результат, прочитайте `get()` один раз и обработайте отсутствие. `computeIfAbsent()` имеет **другой контракт** — вычислить и установить отсутствующее значение; это не универсальная замена «прочитать, если существует». Для подходящих составных обновлений есть `putIfAbsent`, `compute`, `merge`. См. [ConcurrentHashMap Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html).

Пример намеренно задаёт чередование двух потоков. Атомарность отдельных get/set не спасает составной инкремент:

```java
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

// В первом запуске оба worker успешно проходят await до таймаута.
// Ни один рабочий поток не прерывается.
public class RaceConditionExample {
    static void runTwo(Runnable task) throws InterruptedException {
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();
    }

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        CountDownLatch bothRead = new CountDownLatch(2);
        runTwo(() -> {
            int previous = counter.get();
            bothRead.countDown();
            try {
                if (!bothRead.await(5, TimeUnit.SECONDS)) throw new IllegalStateException("timeout");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            counter.set(previous + 1);
        });
        System.out.println(counter.get());

        counter.set(0);
        runTwo(counter::incrementAndGet);
        System.out.println(counter.get());
    }
}
```

Исправление выбирают по **инварианту**: одна атомарная операция, общий lock на всю последовательность или устранение общего изменяемого состояния. `volatile` задаёт видимость/порядок, но не превращает `i++` в единую операцию. Атомарная запись ссылки также не равна безопасной публикации объекта и не делает несколько действий транзакцией: ссылка записывается атомарно и без volatile. См. [JLS 17.4–17.7](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html) и [AtomicInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/atomic/AtomicInteger.html).

Термин **data race** в JMM имеет точное определение через конфликтующие доступы без happens-before; он не заменяет проверку бизнес-инвариантов составной операции. Для воспроизведения полезны управляемые interleavings и [OpenJDK jcstress](https://github.com/openjdk/jcstress), но успешный прогон не доказывает отсутствие всех гонок. JFR и статический анализ могут дать диагностические данные; не следует обещать, что они автоматически находят любую гонку.

В первом запуске оба потока читают 0 до любой записи и оба записывают 1. Во втором два атомарных инкремента дают 2. Операции над `AtomicInteger` соблюдают контракт атомика. Успешные `await()` гарантируют, что оба чтения уже прошли к первой записи. Проблема остаётся на уровне составного инкремента.

## Q26. Что такое `ThreadLocal`?

`ThreadLocal` даёт каждому потоку отдельную привязку значения. Если две привязки указывают на один изменяемый объект, этот объект остаётся общим и требует подходящего протокола доступа. Для `SimpleDateFormat` в примере инициализатор создаёт отдельный экземпляр в каждом потоке:

```java
private static final ThreadLocal<SimpleDateFormat> dateFormat =
    ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd"));

public String formatDate(Date date) {
    return dateFormat.get().format(date);
}
```

Типичные применения: `SimpleDateFormat`, `Connection` в пуле, контекст запроса (`MDC` в логировании, `RequestContextHolder` в `Spring`) — то, что должно «следовать» за потоком сквозь слои вызовов без передачи параметром.

**Главный подводный камень: время жизни привязки.** Следующая задача того же worker может увидеть контекст предыдущей. Удаляйте контекст запроса в `finally` или восстанавливайте предыдущую привязку, если контексты вложены. В `ThreadLocalMap` OpenJDK ключ хранится слабой ссылкой, а значение сильной. После сборки ключа значение может остаться достижимым через живой поток до очистки просроченной записи или завершения потока. Для контекста вызова подходит лексическая привязка `ScopedValue` (preview в JDK 21, стабильный API с JDK 25, см. Q50). Для произвольного per-thread кэша это другой контракт. [OpenJDK ThreadLocal](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/lang/ThreadLocal.java)

## Q27. В чем разница между `ThreadLocal` и `InheritableThreadLocal`?

Разница в одном: **передаётся ли значение дочернему потоку при его создании.** Обычный `ThreadLocal` видит только тот поток, что его выставил; `InheritableThreadLocal` инициализирует значение для нового потока при его создании, если наследование включено — удобно, чтобы протащить контекст (id запроса) в порождённые потоки.

| Характеристика | `ThreadLocal` | `InheritableThreadLocal` |
|---|---|---|
| Наследование | Нет | Новая привязка при создании дочернего потока |
| Область | Только текущий поток | Текущий + дочерние потоки |

```java
var ctx = new InheritableThreadLocal<String>();
ctx.set("before-creation");
Thread child = new Thread(() -> System.out.println(ctx.get()));
ctx.set("before-start");
child.start();
child.join();
```

В примере дочерний поток печатает `before-creation`. По умолчанию наследуется та же ссылка на значение. [InheritableThreadLocal](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/InheritableThreadLocal.html)

**Главное ограничение.** Переиспользованный worker не наследует новый контекст при каждой отправке задачи. Если пул лениво создаёт worker из текущего потока, первый worker может унаследовать его контекст при создании. Последующие задачи на том же worker могут увидеть унаследованное старое значение. Передавайте контекст с задачей явно. Для структурированных подзадач см. Q50.

## Q28. (!) Что такое `Executor` и `ExecutorService`?

```text
Клиент A передаёт задачу без результата с выбранной политикой исполнения.
Клиент B отправляет вычисление, получает результат позже и управляет завершением исполнителя.
Какие интерфейсы подходят этим клиентам?
```

`Executor` — базовый интерфейс с единственным методом `execute(Runnable)`. Его смысл — **отделить задачу (что выполнить) от механизма выполнения (как и где)**: код, отправляющий задачу, не знает, выполнится ли она в новом потоке, в пуле или синхронно. Это снимает с разработчика ручное управление `Thread`.

`ExecutorService` — расширение `Executor`, добавляющее то, чего не хватает для реальной работы: управление жизненным циклом (`shutdown`), получение результатов (`submit` → `Future`) и пакетные операции (`invokeAll`/`invokeAny`):

```java
Executor inline = Runnable::run;
inline.execute(() -> System.out.println(Thread.currentThread().getName()));

try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
    Future<Integer> result = pool.submit(() -> 42);
    System.out.println(result.get());
}
```

В первом вызове печать идёт в потоке отправителя. Во втором владелец executor получает результат через `Future` и закрывает исполнитель на выходе из блока (JDK 21).

## Q29. (!) Какие реализации `ExecutorService` есть в стандартной библиотеке?

Основные публичные реализации — `ThreadPoolExecutor`, `ScheduledThreadPoolExecutor` и `ForkJoinPool`. Фабрики `Executors` возвращают `ExecutorService`/`ScheduledExecutorService`; конкретный объект может быть обёрткой, а не доступным для перенастройки пулом.

| Фабрика Java 21 | Контракт и ограничения |
|---|---|
| `newFixedThreadPool(n)` | Не более `n` одновременно работающих задач; ожидающие задачи попадают в неограниченную очередь. Потоки создаются по мере необходимости |
| `newCachedThreadPool()` | Переиспользует свободные потоки и создаёт новые при необходимости; заданного небольшого предела параллелизма нет |
| `newSingleThreadExecutor()` | Последовательное выполнение, не более одной активной задачи; исполнитель нельзя перенастроить на несколько потоков |
| `newScheduledThreadPool(n)` | Отложенное и периодическое выполнение; `n` — `corePoolSize`, а очередь не ограничена |
| `newWorkStealingPool(p)` | Work-stealing с целевым параллелизмом `p`; порядок выполнения отправленных задач не гарантирован |
| `newVirtualThreadPerTaskExecutor()` | Отдельный virtual thread на задачу, Java 21; это не пул переиспользуемых virtual threads |
| `newThreadPerTaskExecutor(factory)` | Отдельный поток указанной фабрики на задачу; число создаваемых потоков не ограничено самим исполнителем |

Сигнатуры и гарантии — в [Executors Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executors.html). `newSingleThreadScheduledExecutor()` предоставляет однопоточное планирование. Планировщик использует относительные задержки и интервалы; это не API календарных cron-выражений.

**Детали OpenJDK 21+35.** Fixed/single используют `LinkedBlockingQueue`; cached — `SynchronousQueue`, максимум `Integer.MAX_VALUE` и keep-alive 60 секунд. `newWorkStealingPool()` без аргумента берёт число доступных процессоров как целевой параллелизм и создаёт `ForkJoinPool` с `asyncMode=true`; это отличается от `new ForkJoinPool()` с обычным режимом. См. [исходник Executors](https://github.com/openjdk/jdk/blob/jdk-21%2B35/src/java.base/share/classes/java/util/concurrent/Executors.java). Фабрики `newForkJoinPool`, `newDirectExecutor` и `newCachedScheduledThreadPool` в этом API отсутствуют.

Неограниченная очередь может накапливать backlog, а cached/per-task исполнители — создавать слишком много потоков для доступных ресурсов. Это **риски при перегрузке**, а не гарантия OOM при определённом числе задач. Если требуется ограничить очередь и активность, настройте `ThreadPoolExecutor` и политику отказа; ограниченная очередь сама по себе не заставляет отправителя ждать. См. [политики ThreadPoolExecutor](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html).

У `ScheduledThreadPoolExecutor` изменение `maximumPoolSize` практически не управляет параллелизмом: используется `corePoolSize` с неограниченной очередью. Ошибка одного периодического задания подавляет его следующие выполнения, а не останавливает весь планировщик. См. [ScheduledThreadPoolExecutor](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ScheduledThreadPoolExecutor.html).


## Q30. Разница между `shutdown()`, `shutdownNow()` и `awaitTermination()`

```text
В JDK 21 у ThreadPoolExecutor ровно один рабочий поток. Первая задача уже занимает его и ждёт на CountDownLatch без таймаута. Защёлку никто не открывает, задача выходит из ожидания только по прерыванию из shutdownNow().
Вторая задача принята через submit() и ждёт в очереди. Вызывающий поток делает shutdown(), получает false от awaitTermination(...) и затем вызывает shutdownNow(). Других действий с пулом и задачами в этом интервале нет.
Что гарантирует каждый вызов? Что произойдёт с Future второй задачи?
```

`shutdown()` прекращает приём новых задач и оставляет уже принятые задачи на выполнение. `awaitTermination()` ждёт остановки до заданного срока. `shutdownNow()` снимает ожидающие задачи с очереди и пытается прервать активные.

| Метод | Новые задачи | Текущие задачи | Ожидающие задачи |
|---|---|---|---|
| `shutdown()` | Отклоняет | Дорабатывает | Дорабатывает |
| `shutdownNow()` | Отклоняет | Пытается прервать | Возвращает снятые с очереди задачи |
| `awaitTermination()` | Без изменений | Ждёт завершения пула не дольше переданного интервала | Без изменений |

**Тонкость.** `shutdown()` возвращает управление сразу. `shutdownNow()` не обещает немедленной остановки активных задач, поскольку прерывание кооперативно. В `ThreadPoolExecutor` снятая из очереди обёртка `FutureTask` ещё не отменена автоматически. Её `get()` может ждать до явного завершения, например `cancel(false)`. Список содержит задачи, не начавшие выполнение.

**Две трассы после `awaitTermination() == false`.** В исходном сценарии первый рабочий поток занят до прерывания. `shutdownNow()` снимает вторую задачу с очереди и возвращает её `FutureTask`. Сразу после вызова `waiting.isDone()` возвращает `false`. В примере явный `cancel(false)` завершает эту обёртку отменой.

Для повтора откройте `hold` после таймаута и вызовите `waiting.get(5, TimeUnit.SECONDS)` перед `shutdownNow()`. Рабочий поток завершает первую задачу и берёт вторую, поскольку после `shutdown()` пул продолжает выполнять принятые задачи. Вторая `Future` возвращает `42`, а последующий `shutdownNow()` возвращает пустой список. Соседние вызовы сами по себе не фиксируют состояние очереди: рабочий поток может успеть выполнить вторую задачу, пока вызывающий поток не получил процессор. [ThreadPoolExecutor в JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html#shutdownNow())

```java
import java.util.List;
import java.util.concurrent.*;

public class ShutdownExample {
    static void cancelQueued(List<Runnable> queued) {
        for (Runnable task : queued) {
            if (task instanceof Future<?> future) future.cancel(false);
        }
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(1);
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch hold = new CountDownLatch(1);
        try {
            Future<?> running = pool.submit(() -> {
                started.countDown();
                hold.await();
                return null;
            });
            if (!started.await(5, TimeUnit.SECONDS)) throw new AssertionError("worker");
            Future<Integer> waiting = pool.submit(() -> 42);

            pool.shutdown();
            if (!pool.awaitTermination(20, TimeUnit.MILLISECONDS)) {
                List<Runnable> queued = pool.shutdownNow();
                System.out.println(queued.contains(waiting) + ":" + waiting.isDone());
                cancelQueued(queued);
                if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("pool still running");
                }
            }
            System.out.println(waiting.isCancelled());
            try {
                running.get();
            } catch (ExecutionException e) {
                System.out.println(e.getCause().getClass().getSimpleName());
            }
        } catch (InterruptedException e) {
            cancelQueued(pool.shutdownNow());
            Thread.currentThread().interrupt();
            throw e;
        } finally {
            hold.countDown();
            cancelQueued(pool.shutdownNow());
        }
    }
}
```

Пример выводит `true:false`, затем `true` и `InterruptedException`. Активная задача увидела прерывание. Ожидающая задача наблюдается как отменённая только после явной обработки снятой обёртки. [ExecutorService](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/ExecutorService.html)

## Q31. Разница между `submit()` и `execute()`

Различие на уровне API — тип задачи и возвращаемое значение. `execute()` объявлен в `Executor`, а перегрузки `submit()` — в `ExecutorService`.

| Метод | Принимает | Возвращает |
|---|---|---|
| `execute(Runnable)` | `Runnable` | `void` |
| `submit(Callable<T>)` | Задачу, возвращающую `T` | `Future<T>` |
| `submit(Runnable)` | Задачу без возвращаемого значения | `Future<?>`; `get()` при успехе возвращает `null` |
| `submit(Runnable, T)` | Задачу и заранее заданный результат | `Future<T>`; `get()` при успехе возвращает заданное значение |

`Future` позволяет наблюдать завершение, получить результат и запросить отмену. **Путь исключения зависит также от исполнителя и обёртки задачи.** В обычном `ThreadPoolExecutor` непойманное исключение простого `Runnable`, переданного через `execute()`, может дойти до `UncaughtExceptionHandler` рабочего потока. При `submit()` задача обычно обёрнута в `FutureTask`: ошибка сохраняется в `Future`, а `get()` сообщает о ней через `ExecutionException` с исходной причиной. Но `FutureTask` можно передать и через `execute()` — тогда ошибка тоже сохранится в этой обёртке. См. [ThreadPoolExecutor.afterExecute](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html#afterExecute(java.lang.Runnable,java.lang.Throwable)).

```java
import java.util.concurrent.*;

public class SubmissionExample {
    public static void main(String[] args) throws InterruptedException {
        Executor direct = Runnable::run;
        direct.execute(() -> System.out.println("direct"));

        try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
            Future<?> submitted = pool.submit(() -> {
                throw new IllegalStateException("submitted");
            });
            try {
                submitted.get();
            } catch (ExecutionException e) {
                System.out.println(e.getCause().getMessage());
            }

            FutureTask<Void> wrapped = new FutureTask<>(() -> {
                throw new IllegalStateException("wrapped");
            });
            pool.execute(wrapped);
            try {
                wrapped.get();
            } catch (ExecutionException e) {
                System.out.println(wrapped.exceptionNow().getMessage());
            }
        }
    }
}
```

`get()` — не единственный способ обнаружить ошибку: начиная с Java 19, `exceptionNow()` возвращает исключение **уже завершившейся с ошибкой** задачи; при другом состоянии он бросает `IllegalStateException`. Возможны также обработка внутри задачи и явно настроенное наблюдение пула. Без наблюдения ошибка может остаться незамеченной, но не исчезает из `Future`. См. [Future.exceptionNow](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Future.html#exceptionNow()).

Ни `execute()`, ни `submit()` сами по себе не обещают отдельного потока. Допустим и непосредственный запуск в вызывающем потоке; тогда исключение простого `Runnable` может вернуться вызывающему коду. Выбирайте `submit()`, когда нужен `Future`, а наблюдение ошибок задавайте отдельно. Сигнатуры и политика исполнения: [Executor](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executor.html), [ExecutorService](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ExecutorService.html).


## Q32. Что такое `ForkJoinPool` и work-stealing?

`ForkJoinPool` — реализация `ExecutorService` с **work-stealing**, удобная для вычислительных задач «разделяй и властвуй» (divide-and-conquer): задача делится на подзадачи (`fork`), затем получает их результаты (`join`). Пул принимает `ForkJoinTask` и `Runnable` через `execute()`, а через `submit()` — также `Callable`.

В OpenJDK у рабочих потоков есть локальные двусторонние очереди (deque). Поток без локальной работы ищет ещё не выполненные задачи в других очередях. В обычном режиме владелец обрабатывает локальные задачи в порядке **LIFO**, а другой поток забирает более старую задачу с противоположного конца. При `asyncMode=true` локальная политика — **FIFO** для задач, которые не ожидают через `join()`. Это балансировка доступной работы, а не гарантия одновременного выполнения всех подзадач. См. [ForkJoinPool Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ForkJoinPool.html) и [реализацию OpenJDK 21+35](https://github.com/openjdk/jdk/blob/jdk-21%2B35/src/java.base/share/classes/java/util/concurrent/ForkJoinPool.java).

```java
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.stream.IntStream;

public class ForkJoinSumExample {
    static class SumTask extends RecursiveTask<Long> {
        private final int[] arr;
        private final int from, to;
        private static final int THRESHOLD = 1000;

        SumTask(int[] arr, int from, int to) {
            this.arr = arr;
            this.from = from;
            this.to = to;
        }

        @Override
        protected Long compute() {
            if (to - from <= THRESHOLD) {
                long sum = 0;
                for (int i = from; i < to; i++) sum += arr[i];
                return sum;
            }
            int mid = from + (to - from) / 2;
            SumTask left = new SumTask(arr, from, mid);
            SumTask right = new SumTask(arr, mid, to);
            left.fork();
            long rightResult = right.compute();
            return left.join() + rightResult;
        }
    }

    public static void main(String[] args) {
        int[] array = IntStream.range(0, 10_000).toArray();
        try (ForkJoinPool pool = new ForkJoinPool()) {
            System.out.println(pool.invoke(new SumTask(array, 0, array.length)));
        } // 49995000
    }
}
```

`ForkJoinPool.commonPool()` — общий пул JVM. Его **целевой параллелизм** настраивается свойством `java.util.concurrent.ForkJoinPool.common.parallelism`; фактическое число рабочих потоков может отличаться от этого значения. В OpenJDK **21+35** без этого свойства начальное значение — `max(1, availableProcessors() - 1)`; у `new ForkJoinPool()` без аргументов другой default — число доступных процессоров. Это не универсальная формула для любой версии и конфигурации.

В JDK 21 стандартная политика async-методов без явного исполнителя использует common pool, а при параллелизме меньше двух создаёт поток на задачу. В JDK 26 стандартная политика указывает common pool без такого fallback. В исходниках OpenJDK 26 `defaultExecutor()` возвращает общий пул, полученный через `asyncCommonPool()`. Описание метода в Javadoc 26 ещё повторяет прежнее правило. [OpenJDK 26+35](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/concurrent/CompletableFuture.java) Для методов экземпляра подкласс может переопределить `defaultExecutor()`. Явно переданный executor определяет выполнение по своему контракту. [JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html), [JDK 26](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/CompletableFuture.html)

Блокирующий ввод-вывод и неуправляемая синхронизация могут надолго занять workers; пул не гарантирует компенсацию таких блокировок. `ManagedBlocker` позволяет сообщить о блокировке, но требует корректного использования. Для I/O отдельно выбирайте исполнитель, например virtual-thread executor в Java 21, и ограничивайте доступ к внешнему ресурсу при необходимости.


## Q33. (!) Что такое `Future` и `FutureTask`?

**`Future<V>`** — интерфейс доступа к результату вычисления: проверить состояние, дождаться завершения или запросить отмену. Сам объект `Future` не запускает вычисление. `submit()` возвращает его после передачи задачи исполнителю; выполнение может начаться до или после возврата метода.

| Метод | Поведение |
|---|---|
| `get()` / `get(timeout, unit)` | Ждёт при необходимости; для уже готового результата ожидание не нужно. Ошибка задачи — `ExecutionException`, отмена — `CancellationException` |
| `isDone()` | `true` после успеха, ошибки **или отмены**; не означает успешного результата |
| `state()` (Java 19+) | `RUNNING`, `SUCCESS`, `FAILED` или `CANCELLED` |
| `resultNow()` (Java 19+) | Возвращает результат уже успешной задачи без ожидания; иначе `IllegalStateException` |
| `exceptionNow()` (Java 19+) | Возвращает исключение уже неуспешной задачи без ожидания; иначе `IllegalStateException` |

Интерфейс `Future` сам не объявляет методов композиции и регистрации продолжений. Неблокирующее чтение готового результата не заменяет колбэк на будущее завершение; методы цепочек есть у `CompletionStage`/`CompletableFuture` (Q34). См. [Future Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Future.html).

**`FutureTask<V>`** реализует `RunnableFuture<V>` (`Runnable` + `Future`), оборачивает `Callable` или `Runnable` и хранит завершённый исход. Его можно передать `Executor.execute()` или запустить через `Thread`. Повторные `get()` не запускают задачу заново. Обычный `run()` завершённого `FutureTask` также не повторяет вычисление; защищённый `runAndReset()` предназначен для специальных реализаций.

```java
import java.util.concurrent.*;

public class FutureOutcomeExample {
    public static void main(String[] args) throws Exception {
        try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
            Future<String> future = pool.submit(() -> "result");
            System.out.println(future.get(5, TimeUnit.SECONDS));
            System.out.println(future.resultNow());
        }

        FutureTask<Integer> task = new FutureTask<>(() -> 42);
        new Thread(task).start();
        System.out.println(task.get());
    }
}
```

**Отмена — запрос, а не принудительная остановка.** Для `FutureTask` успешный `cancel(false)` до старта предотвращает запуск тела; если тело уже работает, отмена не прерывает его. `cancel(true)` допускает попытку прерывания выполняющего потока, но задача должна реагировать на interrupt. Состояние Future может стать отменённым раньше фактического окончания тела задачи. Проверять завершение реальной работы только по `isDone()` в таком случае недостаточно. См. [FutureTask](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/FutureTask.html). Конкретные реализации различаются: например, параметр `mayInterruptIfRunning` у `CompletableFuture.cancel()` не управляет исполняющим потоком.


## Q34. (!) Что такое `CompletableFuture`?

`CompletableFuture<T>` реализует **`Future<T>` и `CompletionStage<T>`**. Помимо чтения/ожидания результата, он позволяет явно завершить вычисление (`complete`, `completeExceptionally`) и связать продолжения. Это не наследник `FutureTask` и не реализация `Callable` или `CompletionService`.

| Категория | Примеры |
|---|---|
| Создание и завершение | `supplyAsync(Supplier)`, `runAsync(Runnable)`, `completedFuture`, `complete` |
| Преобразование и композиция | `thenApply`, `thenCompose`, `thenCombine` |
| Потребление | `thenAccept`, `thenRun` |
| Ошибки и наблюдение | `exceptionally`, `handle`, `whenComplete` |
| Ожидание группы | `allOf`, `anyOf` |
| Timeout, Java 9+ | `orTimeout`, `completeOnTimeout` |

`supplyAsync` принимает **`Supplier`**, а не переменную типа `Callable`; при необходимости адаптируйте вызов и обработку checked exceptions. Контракт стадий: [CompletionStage Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletionStage.html).

```java
import java.util.concurrent.*;

public class CompletableStageExample {
    public static void main(String[] args) {
        try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
            CompletableFuture<String> message = CompletableFuture
                .supplyAsync(() -> "user-7", pool)
                .thenApply(String::toUpperCase)
                .exceptionally(error -> "UNAVAILABLE");
            System.out.println(message.join());
        }
    }
}
```

Продолжения позволяют описать обработку без ожидания через `get/join` на каждом шаге. Это не гарантия, что их функции неблокирующие. Методы без `Async` **могут** выполняться в завершающем потоке или сразу в вызывающем коде для готового исхода. В JDK 21 стандартная политика async-методов без явного исполнителя использует common pool, а при параллелизме меньше двух создаёт поток на задачу. В JDK 26 стандартная политика указывает common pool без такого fallback. В исходниках OpenJDK 26 `defaultExecutor()` возвращает общий пул, полученный через `asyncCommonPool()`. Описание метода в Javadoc 26 ещё повторяет прежнее правило. [OpenJDK 26+35](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/concurrent/CompletableFuture.java) Для методов экземпляра подкласс может переопределить `defaultExecutor()`. Явно переданный executor определяет выполнение по своему контракту. [JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html), [JDK 26](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/CompletableFuture.html)

Исключение стадии сохраняется в цепочке: `join()` сообщает о нём через `CompletionException`, `get()` — через `ExecutionException`; отмена имеет отдельную семантику. Возврат обычного значения из `exceptionally/handle` превращает ошибку в успешный fallback. Планирование, обработку ошибок и остановку исходной работы нужно выбирать отдельно; подробнее в Q35–Q37 и Q52. Дополнительные примеры — в [вопросах по Java 8](java-8-interview.md).


## Q35. (!) Разница между `thenApply()`, `thenCompose()` и `thenCombine()`

Все три метода создают продолжение, но принимают разные функции. Для `CompletableFuture<T>`:

| Метод | Функция | Результат | Смысл |
|---|---|---|---|
| `thenApply(f)` | `T → U` | `CompletableFuture<U>` | Преобразовать значение, аналог `map` |
| `thenCompose(f)` | `T → CompletionStage<U>` | `CompletableFuture<U>` | Связать результат с возвращённой стадией, аналог `flatMap` |
| `thenCombine(other, f)` | `(T, U) → V` плюс вторая стадия | `CompletableFuture<V>` | Объединить два результата |

- **`thenApply`** вызывает функцию после нормального завершения исходной стадии. Если сама функция вернёт `CompletableFuture<U>`, получится вложенный `CompletableFuture<CompletableFuture<U>>`.
- **`thenCompose`** тоже ждёт нормального завершения исходной стадии, но функция возвращает следующую стадию. Её результат определяет результат цепочки без дополнительной вложенности. Возвращённая стадия может уже существовать или быть завершённой; метод не требует запуска новой задачи.
- **`thenCombine`** вызывает объединяющую функцию, когда **обе** входные стадии завершились нормально. Он не запускает исходные вычисления и не требует их независимости или параллельного завершения. Аналогия `map`/`flatMap` разобрана также в [Java Stream](java-stream-interview.md). Контракт методов: [CompletionStage Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletionStage.html).

```java
import java.util.concurrent.CompletableFuture;

public class StageCompositionExample {
    public static void main(String[] args) {
        CompletableFuture<Integer> id = CompletableFuture.completedFuture(7);
        CompletableFuture<String> name = id.thenApply(n -> "User-" + n);
        CompletableFuture<String> profile = id.thenCompose(n ->
            CompletableFuture.completedFuture("Profile-" + n));

        CompletableFuture<Integer> left = new CompletableFuture<>();
        CompletableFuture<Integer> right = new CompletableFuture<>();
        CompletableFuture<Integer> total = left.thenCombine(right, Integer::sum);
        left.complete(4);
        right.complete(5);

        System.out.println(name.join());
        System.out.println(profile.join());
        System.out.println(total.join());
    }
}
```

**Композиция и выбор потока — разные решения.** У `CompletableFuture` методы без `Async` могут выполнить продолжение в потоке, завершающем стадию; при уже готовом результате — непосредственно при регистрации продолжения. Для асинхронного исполнения есть `thenApplyAsync`, `thenComposeAsync`, `thenCombineAsync` и перегрузки с `Executor`; конкретный executor при этом может исполнять работу в вызывающем потоке. См. [политику исполнения CompletableFuture](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html).

При ошибке входной стадии результат зависимого продолжения тоже может завершиться с ошибкой; `thenCombine()` не отменяет вторую исходную стадию автоматически. Для нескольких входов можно строить цепочку `thenCombine()`; `allOf()` лишь отслеживает завершение и возвращает `CompletableFuture<Void>`, а значения нужно собирать отдельно.


## Q36. Как обрабатывать исключения в `CompletableFuture`?

Рассмотрите четыре независимых запуска с новым `source`: завершение со строкой `"ok"` и завершение с ошибкой. Для каждого определите исход `a`, `b` и `c`, если `observe` завершается штатно или выбрасывает исключение.

Исключение в любом этапе цепочки не пробрасывается сразу — оно «переносится» дальше по цепочке как «завершение с ошибкой», пока его не перехватит один из трёх методов. Выбор между ними зависит от того, нужен ли fallback и хотите ли вы менять результат:

```java
void run(boolean sourceFails, boolean observerFails) {
    CompletableFuture<String> source = new CompletableFuture<>();
    var a = source.exceptionally(ex -> "default");
    var b = source.handle((value, ex) -> ex == null ? value.toUpperCase(Locale.ROOT) : "error");
    var c = source.whenComplete((value, ex) -> {
        if (observerFails) throw new IllegalArgumentException("observer");
    });

    if (sourceFails) {
        source.completeExceptionally(new IllegalStateException("source"));
    } else {
        source.complete("ok");
    }
}

run(false, false);
run(true, false);
run(false, true);
run(true, true);
```

| Метод | Доступ к результату | Доступ к ошибке | Может изменить результат |
|---|---|---|---|
| `exceptionally()` | Нет | Да | Да (fallback) |
| `handle()` | Да | Да | Да |
| `whenComplete()` | Да | Да | Может завершить зависимую стадию ошибкой |

При успешном источнике исключение наблюдателя завершает `c` с ошибкой. При ошибке источника она имеет приоритет перед исключением наблюдателя. [CompletionStage](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/CompletionStage.html)

**Как выбрать.** Нужен только запасной результат при ошибке – `exceptionally()`. Нужно по-разному обработать успех и ошибку и вернуть значение – `handle()`. Для наблюдения за исходом подходит `whenComplete()`. Если логирование или метрика не должны превращать успех в ошибку, защитите этот побочный эффект от ожидаемых сбоев.

Чтобы проверить запуск, распечатайте `outcome(a)`, `outcome(b)`, `outcome(c)` в конце `run`:

```java
String outcome(CompletableFuture<String> stage) {
    try {
        return stage.join();
    } catch (CompletionException ex) {
        return ex.getCause().getMessage();
    }
}
```

Ожидаемые тройки для четырёх вызовов по порядку: `(ok, OK, ok)`, `(default, error, source)`, `(ok, OK, observer)`, `(default, error, source)`.

## Q37. Как выполнить несколько `CompletableFuture` параллельно?

Сначала отправьте независимые вычисления на исполнение, например через `supplyAsync(supplier, executor)`. Затем выберите, какие завершения нужны. `allOf()` и `anyOf()` **не запускают входные задачи**. Возможность одновременной работы зависит от исполнителя, доступных потоков и самих вычислений; вызовы `supplyAsync()` не гарантируют перекрытия во времени.

В примере [fixed thread pool](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executors.html#newFixedThreadPool(int)) допускает работу трёх задач; вместо сетевых вызовов использованы простые значения. При одном рабочем потоке такие же независимые задачи выполнялись бы последовательно.

```java
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;

public class MultiStageExample {
    public static void main(String[] args) {
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            CompletableFuture<String> a = CompletableFuture.supplyAsync(() -> "A", pool);
            CompletableFuture<String> b = CompletableFuture.supplyAsync(() -> "B", pool);
            CompletableFuture<String> c = CompletableFuture.supplyAsync(() -> "C", pool);

            CompletableFuture<List<String>> results = CompletableFuture.allOf(a, b, c)
                .thenApply(ignored -> List.of(a.join(), b.join(), c.join()));
            System.out.println(results.join());

            CompletableFuture<Object> first = CompletableFuture.anyOf(a, b, c);
            System.out.println(Set.of("A", "B", "C").contains(first.join()));
        }
    }
}
```

- **`allOf`** возвращает `CompletableFuture<Void>` после завершения всех входов; значения нужно собрать отдельно. При ошибке входа общий результат тоже завершается с ошибкой. Это не fail-fast отмена остальных: незавершённые входы продолжают работу, а при нескольких ошибках API не обещает выбрать хронологически первую. Продолжение `thenApply` выше вызывается только после нормального завершения барьера; поэтому его `join()` читает уже успешные результаты.
- **`anyOf`** возвращает `CompletableFuture<Object>` с результатом **или ошибкой** одного из завершившихся входов. Это не «первый успешный ответ» и не автоматическая отмена проигравших. Если входы уже завершены при вызове, не используйте результат для восстановления их хронологического порядка.
- Без входов `allOf()` уже успешно завершён значением `null`, а `anyOf()` остаётся незавершённым. См. [CompletableFuture Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html#allOf(java.util.concurrent.CompletableFuture...)).

Если нужно остановить проигравшие операции, проектируйте их отмену отдельно: `CompletableFuture.cancel(true)` сам по себе не прерывает supplier. Нормальное/исключительное продолжение определяет [контракт CompletionStage](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletionStage.html); поведение нескольких ошибок можно проверить в [OpenJDK 21+35](https://github.com/openjdk/jdk/blob/jdk-21%2B35/src/java.base/share/classes/java/util/concurrent/CompletableFuture.java).


## Q38. (!) Что такое `CountDownLatch` и `CyclicBarrier`?

В примере пул имеет три доступных рабочих потока. Сравните, кто ждёт в каждой части, если подготовка проходит успешно.

Оба координируют потоки через счётчик, но семантика «кто кого ждёт» у них разная. `CountDownLatch` — «один (или несколько) ждут, пока произойдёт N событий». `CyclicBarrier` — «N потоков ждут друг друга в общей точке встречи».

| Характеристика | `CountDownLatch` | `CyclicBarrier` |
|---|---|---|
| Переиспользование | Нет (одноразовый) | Да (циклический) |
| Семантика | «Жди пока N событий произойдёт» | «Все N потоков должны дойти до точки» |
| Кто считает | Любой поток вызывает `countDown()` | Каждый поток вызывает `await()` |
| Действие по завершении | Нет | Можно задать `Runnable` |

Два ключевых отличия для собеседования: **(1)** `CountDownLatch` одноразовый — после обнуления счётчик не сбросить; `CyclicBarrier` переиспользуется в цикле (отсюда «cyclic»). **(2)** В `CountDownLatch` уменьшают счётчик одни потоки, а ждут — другие (роли разделены); в `CyclicBarrier` каждый участник и считает, и ждёт через один `await()`.

```java
// У executor три доступных рабочих потока. Подготовка во всех задачах проходит успешно.
void run(ExecutorService executor) throws InterruptedException {
    var latch = new CountDownLatch(3);
    for (int i = 0; i < 3; i++) {
        executor.submit(() -> {
            try { doWork(); } finally { latch.countDown(); }
        });
    }
    latch.await();

    var barrier = new CyclicBarrier(3);
    for (int i = 0; i < 3; i++) {
        executor.submit(() -> {
            prepareData();
            barrier.await();
            processData();
            return null;
        });
    }
}
```

После достижения барьера порядок продолжения определяет планировщик. Если задано действие барьера, его выполняет последний прибывший поток до выпуска остальных. Исключения из задач `submit` видны через их `Future`. В учебной вставке выше подготовка успешна. Для пути отказа сохраните Future задач и задайте границу ожидания:

```java
// Пул обслуживает три участника одновременно. Владелец передаёт executor.
void runBarrier(ExecutorService executor) throws Exception {
    var barrier = new CyclicBarrier(3, () -> System.out.println("ready"));
    var tasks = new ArrayList<Future<Void>>();
    try {
        for (int i = 0; i < 3; i++) {
            tasks.add(executor.submit(() -> {
                prepareData();
                barrier.await(1, TimeUnit.SECONDS);
                processData();
                return null;
            }));
        }
        for (var task : tasks) task.get(2, TimeUnit.SECONDS);
    } finally {
        for (var task : tasks) task.cancel(true);
    }
}
```

Если подготовка одного участника завершится ошибкой до `await`, таймаут в барьере или отмена ожидающей задачи выпускает остальных с ошибкой. `Future.get` позволяет владельцу увидеть отказ, а отмена запрашивает прерывание. Реакция прикладного кода на сигнал остаётся кооперативной. [CyclicBarrier](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/CyclicBarrier.html)

## Q39. Что такое `Semaphore`?

`Semaphore` — счётчик разрешений (permits), ограничивающий, **сколько потоков одновременно** могут пользоваться ресурсом. `acquire()` забирает разрешение (или блокируется, если их нет), `release()` возвращает. По сути это «турникет» на N мест: пускаем не больше N потоков, остальные ждут освобождения. Типичное применение — ограничение параллелизма: пул соединений, лимит одновременных вызовов к внешнему API:

```java
private final Semaphore permits = new Semaphore(5);

void query() throws InterruptedException, SQLException {
    permits.acquire();
    try (Connection connection = dataSource.getConnection()) {
        readRows(connection);
    } finally {
        permits.release();
    }
}
```

При управляемом пулом `DataSource` закрытие полученного соединения возвращает его в пул. Разрешение удерживается от начала получения соединения до завершения его закрытия. [Semaphore](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/Semaphore.html)

**Отличие от `Lock`.** При `permits = 1` семафор работает как mutex, но с важным нюансом: у него **нет понятия владельца**. `Lock` обязан освобождать тот же поток, что захватил, а `release()` у `Semaphore` может вызвать любой поток. Это делает семафор удобным для сигнальных сценариев (один поток «выдаёт» разрешения другим), но снимает защиту от ошибочного двойного `release()`.

## Q40. Что такое `Phaser` и `Exchanger`?

Оба — менее известные синхронизаторы под специфические задачи.

**`Phaser`** – гибкая замена `CyclicBarrier` и `CountDownLatch`. Его два козыря, которых нет у тех: **динамическое число участников** (можно `register()`/`deregister()` на лету) и **работа с фазами**. `CyclicBarrier` тоже можно переиспользовать на последовательных этапах при фиксированном числе участников. Удобен, когда участники появляются и исчезают, а работа идёт волнами-фазами:

```java
// executor выделяет три одновременно доступных worker для этой группы.
Phaser phaser = new Phaser(3);

for (int i = 0; i < 3; i++) {
    executor.submit(() -> {
        doPhase0Work();
        phaser.arriveAndAwaitAdvance();

        doPhase1Work();
        phaser.arriveAndDeregister();
    });
}
```

**`Exchanger<V>`** — точка обмена данными ровно между **двумя** потоками. Каждый вызывает `exchange(value)` и блокируется, пока второй не подойдёт; тогда они меняются значениями и оба продолжают. Классический сценарий — обмен буферами между producer и consumer без копирования:

```java
Exchanger<String> exchanger = new Exchanger<>();

// Поток 1
String received = exchanger.exchange("Данные от потока 1");

// Поток 2 (параллельно)
String received = exchanger.exchange("Данные от потока 2");
```

На практике оба нужны редко: `Phaser` — для сложных многофазных алгоритмов с переменным составом, `Exchanger` — для парного обмена буферами (например, double buffering). В большинстве случаев хватает `CountDownLatch`, `CyclicBarrier` и `BlockingQueue`.

При двух worker первые две задачи могут ждать на фазе, пока третья стоит в очереди. Для этой схемы каждый зарегистрированный участник должен получить возможность стартовать, а пути отказа должны освобождать ожидающих (Q54).

## Q41. (!) Что такое `Concurrent Collection Classes`?

Это потокобезопасные коллекции из `java.util.concurrent`. Их ключевое отличие от «обёрток» `Collections.synchronizedXxx()` — они спроектированы под конкурентный доступ изнутри (тонкая блокировка, lock-free, copy-on-write), а не просто оборачивают каждый метод в один общий замок (подробнее в [вопросах по коллекциям](java-collections-interview.md)):

| Класс | Аналог | Механизм |
|---|---|---|
| `ConcurrentHashMap` | `HashMap` | В современном OpenJDK используются CAS, мониторы отдельных бакетов и совместный перенос при расширении |
| `CopyOnWriteArrayList` | `ArrayList` | Копирование при записи |
| `CopyOnWriteArraySet` | `HashSet` | Копирование при записи |
| `ConcurrentLinkedQueue` | `LinkedList` | Lock-free (CAS) |
| `ConcurrentSkipListMap` | `TreeMap` | Lock-free skip list |
| `ConcurrentSkipListSet` | `TreeSet` | Lock-free skip list |

**Почему это важно.** У `Collections.synchronizedMap()` операции сериализуются на общем мониторе. У `ConcurrentHashMap` отдельные записи могут идти параллельно. Разные ключи иногда попадают в один бакет, а при resize операции могут помогать переносу. Эффект зависит от модели нагрузки и распределения ключей.

`ConcurrentHashMap` не принимает `null` как ключ или значение. Во время конкурентных обновлений `size()` и `isEmpty()` характеризуют переходное состояние. Для счётчика по одному ключу используйте `map.merge(k, 1, Integer::sum)` вместо отдельного `get()` и `put()`.

**Как выбрать структуру.** `CopyOnWriteArrayList` хорош, когда читают часто, а пишут редко (каждая запись копирует весь массив — дорого). `ConcurrentLinkedQueue` и skip-list-коллекции — lock-free для интенсивной записи. `ConcurrentHashMap` — универсальный выбор для конкурентной map.

## Q42. Как работает `ConcurrentHashMap`?

```text
OpenJDK 26, ConcurrentHashMap.put. Таблица инициализирована, расширение сейчас не идёт.
A. Бакет пуст. Вставляется новый ключ.
B. В бакете уже есть цепочка из восьми узлов. Вставляется девятый отличный ключ в тот же бакет.
Для B сравните ёмкости таблицы 32 и 64. Других записей нет.
Как выполняется вставка? Для B укажите первичное действие treeifyBin до учёта новой записи в addCount.
Итоговое состояние после возможного переноса разбирается отдельно.
```

Главная идея — **блокировать как можно меньше**. До Java 8 это были сегменты (lock striping); с Java 8 синхронизация стала ещё тоньше — на уровне отдельного бакета. Конкретно:

1. **CAS** для вставки в пустой бакет — без всякой блокировки, оптимистично
2. **`synchronized` на первом узле бакета** — записи в непустой обычный бакет могут использовать его первый узел как монитор
3. **Красно-чёрные деревья** для длинных цепочек при достаточной ёмкости таблицы. Стоимость поиска зависит в том числе от хешей и сравнимости ключей

Разные ключи могут попасть в один бакет. При resize вставляющий поток может участвовать в переносе, даже если с его ключом никто больше не работает.



При вставке в пустой бакет `putVal` пробует CAS. Для обычного непустого бакета он захватывает монитор головного узла, проверяет, что тот по-прежнему возглавляет бакет, и добавляет новый узел. При добавлении восьмого узла в цепочку счётчик обхода равен семи, поэтому преобразования ещё нет. При добавлении девятого `binCount` достигает восьми и вызывается `treeifyBin`. При ёмкости ниже 64 этот путь запрашивает расширение таблицы, при достаточной ёмкости цепочка может стать деревом. [ConcurrentHashMap в OpenJDK 26](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/concurrent/ConcurrentHashMap.java)

Первичное действие `treeifyBin` не определяет состояние к возврату из `put`. Например, в таблице на 64 слота с 47 записями девятый узел сначала превращает цепочку в дерево. Затем `addCount` в однопоточном сценарии учитывает 48-ю запись и запускает перенос. Если бит 64 внутреннего хеша делит девять узлов на группы из четырёх и пяти, `transfer` оставляет два списка. Если в таблице на 64 всего девять записей, порог загрузки не достигнут и дерево сохраняется.

## Q43. Что такое `BlockingQueue`?

`BlockingQueue` — потокобезопасная очередь, где операции **умеют ждать**: `put()` блокируется, пока в полной очереди не освободится место, а `take()` — пока в пустой очереди не появится элемент. Это снимает с разработчика ручной `wait/notify` и автоматически даёт back-pressure: быстрый producer притормаживается, когда consumer не успевает.

| Реализация | Ограничена? | Порядок | Особенности |
|---|---|---|---|
| `ArrayBlockingQueue` | Да (fixed) | FIFO | Поддерживает fairness |
| `LinkedBlockingQueue` | Опционально | FIFO | Два lock (put/take) |
| `PriorityBlockingQueue` | Нет | По приоритету | Не FIFO! |
| `SynchronousQueue` | 0 элементов | — | Handoff: put ждёт take |
| `DelayQueue` | Нет | По задержке | Элементы доступны после delay |

Именно поэтому `BlockingQueue` — основа паттерна `Producer-Consumer` и внутренняя очередь задач в `ThreadPoolExecutor`. `SynchronousQueue` стоит выделить: у неё нет вместимости вовсе — `put()` напрямую передаёт элемент ждущему `take()` (handoff); её использует `newCachedThreadPool()`.

## Q44. Как решить `Producer-Consumer` проблему?

```text
Есть один производитель, один потребитель и очередь ёмкостью 100.
Они работают в отдельных задачах. При запросе немедленной остановки любой из них может ждать на очереди.
Как передавать элементы и как вывести обе задачи из ожидания?
```

Producer-Consumer — это паттерн, где одни потоки производят данные, другие их обрабатывают, а между ними стоит буфер. Задача — согласовать их скорости и потокобезопасно передать элементы. Самое простое и правильное решение — `BlockingQueue`: она сама блокирует producer на полной очереди и consumer на пустой, так что ручной `wait/notify` не нужен:

```java
BlockingQueue<Task> queue = new LinkedBlockingQueue<>(100);

Future<?> producer = executor.submit(() -> {
    while (!Thread.currentThread().isInterrupted()) {
        try {
            queue.put(generateTask());
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return;
        }
    }
});

Future<?> consumer = executor.submit(() -> {
    while (!Thread.currentThread().isInterrupted()) {
        try {
            process(queue.take());
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return;
        }
    }
});
```

**Почему именно `BlockingQueue`.** Ограниченная вместимость (в примере 100) даёт back-pressure: если producer быстрее consumer, очередь заполнится и `put()` притормозит producer, не давая памяти разрастись. Масштабировать можно горизонтально — добавляя потоки producer/consumer на ту же очередь.

**Остановка.** Для немедленного запроса остановки вызовите `producer.cancel(true)` и `consumer.cancel(true)`. Прерывание выводит из `put()` и `take()`; завершение другой работы зависит от `generateTask()` и `process()`. Для штатного дочитывания сначала завершите отправителей, затем поставьте по маркеру на потребителя.

**Маркер завершения.** Чтобы консьюмеры не зависли вечно на `take()` пустой очереди, применяют «ядовитую пилюлю» (poison pill) — специальный объект-маркер: получив его, consumer завершает цикл. На каждого consumer кладут по одной пилюле.

## Q45. Что такое `Java Thread Dump` и как его получить?

```text
JDK 26. Сервис перестал обрабатывать запросы.
1. Нужно выяснить, где ждут platform threads и какие мониторы они держат.
2. Нужно посмотреть стеки virtual threads, включая размонтированные.
Какие средства подходят каждой задаче?
```

`Thread Dump` — диагностический снимок потоков JVM, охват которого зависит от инструмента: для каждого показаны имя, состояние (`RUNNABLE`/`BLOCKED`/`WAITING`...), стек вызовов и какие блокировки он держит или ждёт. Это главный инструмент диагностики «зависаний»: по дампу видно, кто застрял в `synchronized`, кто кого ждёт, а блок `Found one Java-level deadlock` прямо называет участников взаимоблокировки.

Сценарий для JDK 26. Нужно проверить ожидания platform threads и отдельно увидеть virtual threads, включая размонтированные.

```bash
jstack "$pid"
kill -QUIT "$pid"
jcmd "$pid" Thread.print
jcmd "$pid" Thread.dump_to_file -format=json /tmp/threads.json
```

```java
ThreadMXBean bean = ManagementFactory.getThreadMXBean();
ThreadInfo[] infos = bean.dumpAllThreads(true, true);
long[] deadlocked = bean.findDeadlockedThreads();
```

`ThreadMXBean` охватывает platform threads. В JDK 26 обычный `Thread.print` может показать стек смонтированного virtual thread. Флаг `-l` добавляет детали ownable synchronizers. Для обзора в том числе размонтированных virtual threads используйте `Thread.dump_to_file`. Новый дамп содержит временные метки и сведения о блокировках `java.util.concurrent`, но не анализирует взаимоблокировки и не является единым stop-the-world снимком. Охват зависит от настроек отслеживания. [Диагностика virtual threads в JDK 26](https://docs.oracle.com/en/java/javase/26/core/virtual-threads.html)

**Совет.** `jcmd <PID> Thread.print` — предпочтительный способ в Java 17+ (работает без отдельного агента). Для удобного анализа дампов с графикой есть инструменты [тюнинга JVM](../../performance/jvm-performance-tuning-interview.md): `VisualVM` и `JFR` (`Java Flight Recorder`). А `bean.findDeadlockedThreads()` позволяет обнаруживать deadlock программно среди platform threads.

## Q46. (!) Что такое `Virtual Threads` и чем они отличаются от platform threads?

```text
Две версии сервиса запускают по одному потоку на запрос. Первая использует platform threads, вторая virtual threads.
Тысячи запросов ждут сетевого ответа. Операция ожидания поддерживает размонтирование, pinning отсутствует.
Что происходит с выполняющими потоками во время ожидания и после получения ответа?
```

**Virtual thread** — экземпляр `Thread`, планируемый JVM поверх carrier-потоков; **platform thread** в обычной реализации связан с потоком ОС на всё время жизни. Virtual thread не получает отдельную Java-кучу и не является переиспользуемым OS-потоком из прикладного пула. В Java 21 это стандартный API. См. [Thread Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html).

При исполнении virtual thread монтируется на carrier. Многие поддержанные JDK блокирующие операции позволяют его приостановить и освободить carrier, но это **не гарантия для любого I/O**. В Java 21 pinning внутри `synchronized` или native/foreign вызова может препятствовать unmount. Отдельные блокировки также могут удерживать поток ОС; не смешивайте все такие случаи с одним механизмом pinning. См. [руководство Virtual Threads Java 21](https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html).

| Характеристика | Platform thread | Virtual thread |
|---|---|---|
| Планирование | Поток ОС планирует ОС | JVM выбирает carrier, который затем планирует ОС |
| Стек/ресурсы | Ресурсы связаны с OS thread и настройками JVM/ОС | Стек может храниться и расти в куче; общего фиксированного размера на поток нет |
| При блокировке | Занимает свой OS thread | Часто освобождает carrier; есть ограничения и pinning |
| CPU-bound работа | Может исполнять её | Не добавляет физических вычислительных ресурсов и не гарантирует ускорения |
| Повторное использование | Пул возможен, но не обязателен по API | Обычно создаётся отдельный virtual thread на задачу |
| Время жизни JVM | Может быть non-daemon | Всегда daemon; для результата нужно явно дождаться задачи |

```java
import java.util.concurrent.Executors;

public class VirtualThreadExample {
    public static void main(String[] args) throws Exception {
        Thread thread = Thread.ofVirtual().name("vt-example").unstarted(() -> {});
        thread.start();
        thread.join();
        System.out.println(thread.isVirtual() + ":" + thread.isDaemon());

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            System.out.println(executor.submit(() -> Thread.currentThread().isVirtual()).get());
        }
    }
}
```

В OpenJDK 21 carrier-планировщик использует отдельный ForkJoinPool; это не `ForkJoinPool.commonPool()` прикладных CompletableFuture. Польза virtual threads — масштабирование множества ожидающих задач, а не обещание меньшей latency каждого запроса. Доступная память, сокеты, соединения с БД и ограничения удалённого сервиса всё равно ограничены: «100K запросов без OOM» и «миллионы потоков на любой машине» не являются API-гарантиями.

**Граница версий.** В JDK 24 изменение JEP 491 позволяет virtual threads освобождать carrier при блокировке в `synchronized`; ограничение Java 21 нельзя переносить на все новые JDK. Native/foreign случаи остаются отдельной темой. См. [изменения JDK 24](https://docs.oracle.com/en/java/javase/25/migrate/significant-changes-jdk-24.html) и [руководство Java 24](https://docs.oracle.com/en/java/javase/24/core/virtual-threads.html). Это уточнение версии, а не результат локального запуска JDK 24.

При поддерживаемом блокирующем ожидании JVM может размонтировать virtual thread и использовать освободившийся carrier для другой задачи. После ожидания virtual thread снова монтируется, возможно на другом carrier.


## Q47. Когда использовать и когда НЕ использовать `Virtual Threads`?

```text
Java 21. Один процесс выполняет много независимых HTTP-запросов через блокирующий
HttpClient.send с BodyHandlers.ofString(). Отдельная очередь содержит долгие вычисления.
Для всех HTTP-задач процесса допускается до десяти одновременно незавершённых вызовов
send, от входа в вызов до возврата или исключения. У вычислений свой предел параллелизма.
Как организовать исполнение обеих нагрузок и соблюдать оба ограничения?
```

Базовый критерий простой: **virtual threads выигрывают там, где потоки много ждут (I/O), и не дают ничего там, где они грузят CPU.** Их преимущество — дешёвая блокировка, а не ускорение вычислений.

**Используйте:**
- I/O-bound задачи с операциями, при ожидании которых JVM может размонтировать virtual thread. Проверяйте фактический путь HTTP, файлового вызова или JDBC-драйвера. Часть операций удерживает carrier, например на отдельных нативных путях.
- Серверные приложения с моделью thread-per-request — простой блокирующий код на масштабе реактивного
- Когда нужны тысячи/миллионы конкурентных задач, которые большую часть времени ждут

**НЕ используйте:**
- CPU-bound задачи (вычисления, криптография) — потоку нечего ждать, он всё время держит carrier; параллелизм всё равно ограничен числом ядер, выгоды нет
- В Java 21 код с `synchronized` вокруг блокирующего I/O может удерживать carrier и ограничивать масштабирование (см. Q48; в JDK 24 поведение изменилось)
- Для дорогих объектов избегайте кэша с отдельной копией на каждый virtual thread. При большом числе потоков память расходуется пропорционально числу инициализированных копий. `ScopedValue` передаёт контекст вызова (Q50). Переиспользование дорогих объектов зависит от их потокобезопасности и жизненного цикла.

```java
Semaphore inFlight = new Semaphore(10);
try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
    List<Future<String>> futures = urls.stream()
        .map(url -> exec.submit(() -> {
            inFlight.acquire();
            try {
                HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                    .timeout(Duration.ofSeconds(2))
                    .build();
                return httpClient.send(request, HttpResponse.BodyHandlers.ofString()).body();
            } finally {
                inFlight.release();
            }
        }))
        .toList();

    for (var future : futures) {
        System.out.println(future.get());
    }
}
```

Все HTTP-задачи используют один семафор. Разрешение берётся перед входом в `send` и возвращается в `finally` после выхода из этого вызова, в том числе при исключении. При нормальном возврате с `BodyHandlers.ofString()` тело уже прочитано. Если поток прервали во время `acquire()` и разрешение не было получено, он выходит до `try`. Долгие вычисления можно выполнять в отдельном ограниченном пуле platform threads. Размер пула выбирают по доступному CPU и измерениям. Настройка `HttpRequest.timeout` относится к HTTP-запросу. Ожидание permit и дедлайн всего пакета требуют отдельного бюджета.

**Два места наблюдения при отмене.** Прерывание выполняющегося `send` приводит к `InterruptedException`, а стандартный `HttpClient` пытается отменить обмен. Сервер, уже принявший запрос, может продолжать обработку после выхода клиента из `send`. Например, десять серверных обработчиков ждут сигнала, а один из десяти клиентов прерывается. После возврата его permit следующий клиент начинает вызов, пока соответствующий обработчик ещё работает. В этот момент у клиента десять вызовов, а на сервере возможны одиннадцать обработок. Если лимит задан по активным серверным обработкам, нужен допуск на сервере или протокол, по которому клиент получает подтверждение окончания работы от сервера, прежде чем освободить место в этом учёте. [HttpClient.send в JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpClient.html#send(java.net.http.HttpRequest,java.net.http.HttpResponse.BodyHandler)) · [BodyHandlers.ofString в JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpResponse.BodyHandlers.html#ofString())

## Q48. (!) Что такое thread pinning в контексте `Virtual Threads`?

```text
JDK 21 и JDK 24+. Виртуальный поток выполняет блокирующую операцию, которая при отсутствии pinning допускает размонтирование.
Сравните выполнение внутри synchronized и под ReentrantLock. Других причин pinning нет.
```

Сравните блокирующий вызов из virtual thread под монитором и под `ReentrantLock` в JDK 21 и JDK 24+.

**Pinning** («пришпиливание») — ситуация, когда virtual thread на блокирующей операции **не может сняться** с carrier thread и удерживает его занятым. Это убивает главное преимущество virtual threads: carrier простаивает вместе с заблокированным VT вместо того, чтобы обслуживать другие задачи. Если таких pinning-точек много, пул carrier-потоков исчерпывается и пропускная способность падает. В Java 21 существенны два случая:

1. **Внутри `synchronized` блока/метода** при выполнении блокирующей операции — реализация монитора привязана к carrier
2. **Внутри нативного метода (JNI)** или `foreign function` — JVM не контролирует нативный стек

```java
synchronized (monitor) {
    var response = httpClient.send(request, bodyHandler);
}

lock.lock();
try {
    var response = httpClient.send(request, bodyHandler);
} finally {
    lock.unlock();
}
```

В Java 21 при подтверждённой проблеме можно сократить критическую секцию или заменить монитор на `ReentrantLock`, сохранив протокол синхронизации. Для диагностики доступны `-Djdk.tracePinnedThreads=full` и событие JFR `jdk.VirtualThreadPinned`. Короткий `synchronized` без блокирующего вызова обычно не мешает масштабированию. В JDK 24 JEP 491 устраняет pinning из-за Java-мониторов. Для оставшихся случаев, например блокировки после обратного вызова из нативного кода, используйте событие JFR. Прежний флаг в JDK 24 выведен из употребления и не печатает трассу. [JEP 491](https://openjdk.org/jeps/491)

## Q49. Что такое `Structured Concurrency`?

```text
JDK 21 Preview. Два независимых запроса загружают пользователя и заказ. Для ответа нужны оба результата.
При ошибке любого запроса нужно запросить остановку второго. При выходе из операции дочерние задачи должны завершиться.
Как организовать запуск и ожидание?
```

В JDK 21 Preview два независимых запроса нужны для одного ответа. При ошибке любой подзадачи остальным нужно передать сигнал остановки. Как ограничить время жизни подзадач областью вызова?

`Structured Concurrency` (Preview в Java 21, JEP 453) — подход, при котором **время жизни параллельных подзадач привязано к лексическому блоку**, который их породил. Принцип тот же, что у `try-with-resources` для ресурсов: подзадачи нельзя «забыть» — `close()` дождётся завершения подзадач до выхода из блока. Это лечит главную боль ручной работы с `ExecutorService`/`Future` — утечку потоков и потерю ошибок при разветвлённой асинхронности:

```java
// JDK 21 Preview
try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    Subtask<String> user = scope.fork(() -> fetchUser(userId));
    Subtask<String> order = scope.fork(() -> fetchOrder(orderId));

    scope.join();           // ждём завершения задач или shutdown
    scope.throwIfFailed();  // бросит исключение, если любая задача упала

    return new Response(user.get(), order.get());
}
// Shutdown запрашивает прерывание соседа. Его выхода дожидается close().
```

Что это даёт:
- **Контроль времени жизни** — `close()` ждёт завершения подзадач; длительность зависит от их реакции на прерывание
- **Политика остановки в JDK 21 Preview** — `ShutdownOnFailure` запрашивает остановку при ошибке, `ShutdownOnSuccess` — при первом успехе; базовый `StructuredTaskScope` сам эти политики не выбирает
- **Читаемый стек** — в thread dump видна иерархия «родитель → подзадачи», а не плоский набор анонимных потоков пула

Два готовых варианта политики:
- **`ShutdownOnFailure`** – нужны все результаты: первая ошибка запрашивает остановку остальных подзадач
- **`ShutdownOnSuccess`** — нужен любой первый успех: первый успешный результат запрашивает остановку остальных

Пример относится к JDK 21 Preview. С preview в JDK 25 появились `open(Joiner)` и политики `Joiner`. В JDK 27 API остаётся preview, листинг с `ShutdownOnFailure` компилируйте именно на JDK 21 с `--enable-preview`. [StructuredTaskScope в JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/StructuredTaskScope.html)

## Q50. Что такое `Scoped Values` и чем они лучше `ThreadLocal`?

`ScopedValue` (окончательный API с JDK 25, JEP 506) подходит для неизменяемого контекста вызова, в том числе с virtual threads. Привязка значения действует на время выполнения `ScopedValue.where(...).run(...)` и восстанавливается после выхода из него. Сам ключ не позволяет менять привязанное значение через `set()`; если значение ссылается на изменяемый объект, он от этого не становится неизменяемым:

```java
private static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();

void handleRequest(String reqId) {
    ScopedValue.where(REQUEST_ID, reqId).run(() -> {
        processRequest();
    });
}

void processRequest() {
    String id = REQUEST_ID.get();
    callService();
}
```

| Характеристика | `ThreadLocal` | `ScopedValue` |
|---|---|---|
| Изменение привязки | `set()` / `remove()` | Лексическая привязка; возможна вложенная перепривязка |
| Время жизни значения | Требуется управлять очисткой при переиспользовании потока | Привязка автоматически заканчивается со scope |
| Наследование в дочерних потоках | `InheritableThreadLocal` (ненадёжно с пулами) | Автоматически через `StructuredTaskScope` |
| Производительность | Зависит от нагрузки и реализации | Зависит от нагрузки и реализации |

**Когда что.** Если контекст задаётся на время вызова и не требует `set()`, рассмотрите `ScopedValue`. Для изменяемого контекста и интеграций, использующих `ThreadLocal`, нужен другой выбор. Передача привязки в дочерние задачи относится к `StructuredTaskScope`, а не к произвольному созданию потоков.

Например, при внешней привязке `A` вложенный `where(REQUEST_ID, "B")` даёт последовательность чтений `A → B → A`. Вне обеих областей `REQUEST_ID.get()` бросает `NoSuchElementException`, если другой привязки нет. [ScopedValue JDK 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ScopedValue.html)

## Q51. (!) Как работает `ForkJoinPool` и алгоритм work-stealing подробно?

`ForkJoinPool` — реализация `ExecutorService` с work-stealing. Рекурсивная задача делится до порога `THRESHOLD`; малые части вычисляются напрямую. `fork()` планирует подзадачу, `compute()` описывает её вычисление, `join()` получает исход, ожидая при необходимости. Worker, ожидающий fork/join-задачу, может помогать её выполнению; это не обещание отсутствия ожидания. Независимые подзадачи **могут** выполняться параллельно, но число задач не равно числу одновременно занятых CPU. См. [ForkJoinTask Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ForkJoinTask.html).

В **обычном режиме `asyncMode=false` OpenJDK** worker помещает локально созданные задачи в deque и обрабатывает наиболее свежие в порядке LIFO. Поток, ищущий работу, забирает более старую задачу с противоположного конца (FIFO). При `asyncMode=true` локальная обработка задач, которые не ожидают через `join()`, использует FIFO. Имена HEAD/TAIL в схемах условны: в исходнике OpenJDK используются индексы `top` и `base`, поэтому надёжнее говорить «сторона владельца» и «сторона кражи». Возраст задачи не гарантирует её размер. См. [ForkJoinPool](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ForkJoinPool.html) и [OpenJDK 21+35](https://github.com/openjdk/jdk/blob/jdk-21%2B35/src/java.base/share/classes/java/util/concurrent/ForkJoinPool.java).

```java
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.stream.LongStream;

public class ForkJoinDetailExample {
    static class SumTask extends RecursiveTask<Long> {
        private final long[] array;
        private final int from, to;
        private static final int THRESHOLD = 10_000;

        SumTask(long[] array, int from, int to) {
            this.array = array;
            this.from = from;
            this.to = to;
        }

        @Override
        protected Long compute() {
            if (to - from <= THRESHOLD) {
                long sum = 0;
                for (int i = from; i < to; i++) sum += array[i];
                return sum;
            }
            int mid = from + (to - from) / 2;
            SumTask left = new SumTask(array, from, mid);
            SumTask right = new SumTask(array, mid, to);
            left.fork();
            long rightResult = right.compute();
            return left.join() + rightResult;
        }
    }

    public static void main(String[] args) {
        long[] data = LongStream.rangeClosed(1, 1_000_000).toArray();
        try (ForkJoinPool pool = new ForkJoinPool()) {
            System.out.println(pool.invoke(new SumTask(data, 0, data.length)));
        } // 500000500000
    }
}
```

`left.fork(); right.compute(); left.join()` оставляет одну часть текущему потоку и предоставляет другую пулу. Это распространённая схема разделения работы, а не гарантия, что `left` начнёт другой поток. Слишком мелкие задачи увеличивают накладные расходы; порог выбирают по измерениям.

Сравнивать следует конкретные реализации: оба пула реализуют `ExecutorService`.

| Характеристика | `ThreadPoolExecutor` | `ForkJoinPool` |
|---|---|---|
| Очереди | Общая `BlockingQueue<Runnable>` | Локальные deque и очереди внешних отправок |
| Получение работы | Рабочие потоки берут задачи из общей очереди | Work-stealing между очередями |
| Выбор задач | Политики пула настраиваются под нагрузку | Удобен для мелких делимых вычислений; принимает также Runnable/Callable |

Целевой параллелизм commonPool настраивается и не означает фиксированного числа workers. В OpenJDK 21+35 без свойства `java.util.concurrent.ForkJoinPool.common.parallelism` начальное значение — `max(1, availableProcessors() - 1)`; при малом числе CPU оно может быть **1**, но это не контракт single-thread executor. Дополнительные потоки возможны, например, для компенсации управляемой блокировки. Подробности commonPool, fallback у `CompletableFuture` и ограничения I/O см. в Q32; `ManagedBlocker` не превращает любую блокировку в безопасную для пула.


## Q52. (!) Как построить сложную цепочку `CompletableFuture` с обработкой ошибок?

Спроектируйте загрузку профиля с одной обязательной и двумя опциональными ветками. Общий отсчёт начинается на входе, включая время отправки и ожидания исполнителя.

```java
// JDK 21. Сроки считаются с одного момента, на входе в loadProfile.
// Пользователь обязателен, срок 2 с. Ошибка, отказ отправки или таймаут делают профиль недоступным.
// Заказы и отзывы опциональны. У каждой ветки срок 1 с, при ошибке,
// отказе отправки или таймауте нужен пустой список. На весь профиль отведено 3 с.
// Время в очереди входит в сроки. Executor передаёт работу независимым потокам,
// execute возвращается без ожидания места или результата, при отказе бросает
// RejectedExecutionException. Есть ёмкость для одновременной работы трёх задач.
// Бюджет ограничивает получение результата. Требования прервать supplier по таймауту нет.
interface ProfileLoader {
    CompletableFuture<UserProfile> loadProfile(
        Executor executor, Supplier<User> loadUser,
        Supplier<List<String>> loadOrders, Supplier<List<String>> loadReviews);
}
```

Разделите запуск, политику отказов веток и сборку. Здесь длительности отсчитываются по монотонному `System.nanoTime()`. Таймеры веток и результата устанавливаются до отправки, каждый с остатком от соответствующего срока. Отказ отправки обрабатывается в вызывающем потоке. Ошибка поставщика приходит при выполнении задачи. Для опциональной ветки оба сбоя дают fallback сразу, а отсутствие результата до её срока даёт тот же fallback по таймеру.

```java
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Supplier;

public class ProfilePipelineExample {
    record User(long id) {}
    record PartialProfile(User user, List<String> orders) {}
    record UserProfile(User user, List<String> orders, List<String> reviews) {}

    static class ProfileLoadException extends RuntimeException {
        ProfileLoadException(Throwable cause) { super("profile load failed", cause); }
    }

    static long remaining(long start, int seconds) {
        return Math.max(0L, TimeUnit.SECONDS.toNanos(seconds) - (System.nanoTime() - start));
    }

    static <T> void dispatch(Executor executor, Supplier<T> supplier,
                             CompletableFuture<T> result, long start, int seconds) {
        try {
            executor.execute(() -> {
                try {
                    if (result.isDone()) return;
                    if (remaining(start, seconds) == 0) {
                        throw new TimeoutException("branch");
                    }
                    T value = supplier.get();
                    if (remaining(start, seconds) == 0) {
                        throw new TimeoutException("branch");
                    }
                    result.complete(value);
                } catch (Exception failure) {
                    result.completeExceptionally(failure);
                }
            });
        } catch (RejectedExecutionException rejection) {
            result.completeExceptionally(rejection);
        }
    }

    static CompletableFuture<UserProfile> loadProfile(
            Executor executor, Supplier<User> loadUser,
            Supplier<List<String>> loadOrders, Supplier<List<String>> loadReviews) {
        long start = System.nanoTime();
        var user = new CompletableFuture<User>();
        var orders = new CompletableFuture<List<String>>();
        var reviews = new CompletableFuture<List<String>>();

        user.orTimeout(remaining(start, 2), TimeUnit.NANOSECONDS);
        orders.orTimeout(remaining(start, 1), TimeUnit.NANOSECONDS);
        reviews.orTimeout(remaining(start, 1), TimeUnit.NANOSECONDS);

        var profile = user.thenCombine(orders.exceptionally(failure -> List.of()), PartialProfile::new)
            .thenCombine(reviews.exceptionally(failure -> List.of()), (partial, items) ->
                new UserProfile(partial.user(), partial.orders(), items))
            .thenApply(value -> {
                if (remaining(start, 3) == 0) {
                    throw new CompletionException(new TimeoutException("profile"));
                }
                return value;
            })
            .orTimeout(remaining(start, 3), TimeUnit.NANOSECONDS)
            .exceptionally(failure -> {
                Throwable cause = failure instanceof CompletionException && failure.getCause() != null
                    ? failure.getCause() : failure;
                throw new ProfileLoadException(cause);
            });

        dispatch(executor, loadUser, user, start, 2);
        dispatch(executor, loadOrders, orders, start, 1);
        dispatch(executor, loadReviews, reviews, start, 1);
        return profile;
    }

    public static void main(String[] args) {
        try (ExecutorService pool = new ThreadPoolExecutor(
                3, 3, 0, TimeUnit.SECONDS, new ArrayBlockingQueue<>(3),
                new ThreadPoolExecutor.AbortPolicy())) {
            UserProfile profile = loadProfile(pool, () -> new User(7),
                () -> { throw new IllegalStateException("orders unavailable"); },
                () -> List.of("ok")).join();
            System.out.println(profile.user().id() + ":" + profile.orders().size()
                + ":" + profile.reviews().size()); // 7:0:1
        }
    }
}
```

`thenCombine` может ждать другой вход после отказа обязательной ветки. По этой причине у результата есть свой таймер. `orTimeout` завершает тот же Future с ошибкой. `completeOnTimeout` тоже действует на тот же Future, но подставляет обычное значение. Ни один из методов не останавливает уже запущенный supplier. Для реальной остановки нужны таймаут транспорта и поддержка отмены. Даже с таймером задержки планировщика и паузы JVM могут отсрочить наблюдение исхода, а закрытие executor ждёт по своему контракту. Пример обрабатывает обычные исключения поставщика. Ошибки JVM уровня `Error` не считаются штатным fallback. [Контракт timeout-методов](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html#orTimeout(long,java.util.concurrent.TimeUnit))

В таблице `CF<X>` означает `CompletableFuture<X>`; не путайте возвращаемое **функцией значение** с возвращаемой **методом стадией**.

| Метод | Функция/назначение | Результат метода |
|---|---|---|
| `thenApply` / `thenApplyAsync` | `T → U`; преобразование значения | Новый `CF<U>` |
| `thenCompose` | `T → CompletionStage<U>`; связывание стадий | Новый `CF<U>` |
| `thenCombine(other, fn)` | `(T, U) → V`; два нормальных исхода | Новый `CF<V>` |
| `exceptionally` | `Throwable → T`; fallback при ошибке | Новый `CF<T>` |
| `handle` | `(T, Throwable) → U`; успех или ошибка | Новый `CF<U>` |
| `whenComplete` | Наблюдение исхода без подмены значения | Новый `CF<T>`; ошибка наблюдателя тоже может повлиять на исход |
| `orTimeout` / `completeOnTimeout` | Ошибка/значение после timeout | Тот же `CF<T>` |

Поток продолжения определяется политикой исполнения (Q34/Q35), а не его типом результата. Использование commonPool само по себе не ошибка: отдельный исполнитель выбирают по требованиям к изоляции и характеру нагрузки (Q29). `allOf` может заменить барьер для группы, но возвращает `CF<Void>` и сам не собирает профиль. Сначала задайте требования к fallback и ошибкам, затем выберите композицию; [CompletionStage](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletionStage.html) не требует одного единственного архитектурного рецепта.

У произвольного `Executor` такой контракт отсутствует. `Runnable::run` может выполнить поставщик прямо в `loadProfile`; у пула `CallerRunsPolicy` способна сделать то же при перегрузке. Вариант с `supplyAsync(supplier, executor)` должен отдельно ловить синхронный `RejectedExecutionException` при отправке. Обработчики, присоединяемые к результату этого вызова, сами такую ошибку не получают. [Executor](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executor.html), [OpenJDK 21 CompletableFuture](https://github.com/openjdk/jdk/blob/jdk-21%2B35/src/java.base/share/classes/java/util/concurrent/CompletableFuture.java)

## Q53. Что такое `StampedLock` и когда его использовать вместо `ReadWriteLock`?

```text
Начальные координаты точки: x = 3, y = 4. Писатель сдвигает их на dx = 2 и dy = 1.
Все записи обеих координат проходят под writeLock одного и того же StampedLock, которым пользуется читатель.
Читателю нужны обе координаты одного состояния для расчёта расстояния до начала координат.
Записи редки. Как прочитать пару и что делать, если одновременно прошла запись?
```

`StampedLock` (Java 8) — альтернатива `ReentrantReadWriteLock` с **оптимистичным чтением**: в read-heavy сценарии читатели в идеале вообще не берут блокировку. Каждая операция получает «штамп» — токен, подтверждающий версию состояния; по нему потом проверяют, не было ли записи. Три режима: эксклюзивная запись (`writeLock`), пессимистичное чтение (`readLock`) и оптимистичное чтение (`tryOptimisticRead`).

```java
class Point {
    private double x, y;
    private final StampedLock lock = new StampedLock();

    // Запись — эксклюзивная блокировка
    void move(double dx, double dy) {
        long stamp = lock.writeLock();
        try {
            x += dx;
            y += dy;
        } finally {
            lock.unlockWrite(stamp);
        }
    }

    // Оптимистичное чтение — БЕЗ блокировки
    double distanceFromOrigin() {
        long stamp = lock.tryOptimisticRead(); // не блокирует!
        double cx = x, cy = y;
        if (!lock.validate(stamp)) {          // проверяем, не было ли записи
            // Кто-то писал — берём пессимистичную блокировку
            stamp = lock.readLock();
            try {
                cx = x; cy = y;
            } finally {
                lock.unlockRead(stamp);
            }
        }
        return Math.sqrt(cx * cx + cy * cy);
    }

    // Апгрейд read → write без освобождения
    void conditionalUpdate(double newX) {
        long stamp = lock.readLock();
        try {
            while (x < newX) {
                long ws = lock.tryConvertToWriteLock(stamp);
                if (ws != 0L) {
                    stamp = ws;
                    x = newX;
                    break;
                } else {
                    lock.unlockRead(stamp);
                    stamp = lock.writeLock();
                }
            }
        } finally {
            lock.unlock(stamp);
        }
    }
}
```

| Характеристика | `ReentrantReadWriteLock` | `StampedLock` |
|---|---|---|
| Реентерабельность | Да | **Нет** |
| Оптимистичное чтение | Нет | **Да** |
| Апгрейд read→write | Нет | Возможен (`tryConvertToWriteLock` возвращает 0 при неудаче) |
| Производительность | Зависит от нагрузки | Оптимистичное чтение может помочь при редких записях; нужно измерять |
| Сложность | Невысокая | Высокая |

Если `validate` возвращает `false`, отбросьте обе считанные координаты и перечитайте пару под read lock. Годятся расстояния 5 и √50: они соответствуют состояниям до и после сдвига. Смешанная пара не годится.

**Главное предостережение.** `StampedLock` не реентерабелен. Повторный блокирующий запрос write lock из кода, уже удерживающего несовместимый режим, может заблокировать сам себя. При неудачном `tryConvertToWriteLock` пример отпускает read lock, захватывает write lock и повторно проверяет условие. Между захватами другой поток мог изменить точку.

## Q54. Что такое `Phaser` и чем он отличается от `CountDownLatch` и `CyclicBarrier`?

```text
Пять работников начинают загрузку данных. После первой фазы двое заканчивают участие.
Оставшиеся трое переходят к обработке. Перед сохранением к ним присоединяется ещё один работник.
Как согласовать переходы при изменении числа участников?
```

`Phaser` — гибкий многоразовый синхронизатор фаз. В отличие от `CountDownLatch` (одноразовый) и `CyclicBarrier` (фиксированное число участников), `Phaser` поддерживает **динамическое добавление участников** и **произвольное количество фаз**.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class PhaserExample {
    static boolean advance(Phaser phaser) throws Exception {
        int phase = phaser.arrive();
        return phase >= 0 && phaser.awaitAdvanceInterruptibly(phase, 5, TimeUnit.SECONDS) >= 0;
    }

    static Future<Void> start(ExecutorService executor, Phaser phaser, Callable<Void> work) {
        return executor.submit(() -> {
            try {
                return work.call();
            } catch (Exception | Error failure) {
                phaser.forceTermination();
                throw failure;
            }
        });
    }

    static void run(int failLoadId) throws Exception {
        Phaser phaser = new Phaser(6); // Пять работников и координатор.
        List<Future<Void>> tasks = new ArrayList<>();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            try {
                for (int id = 0; id < 5; id++) {
                    int worker = id;
                    tasks.add(start(executor, phaser, () -> {
                        if (worker == failLoadId) throw new IllegalStateException("load " + worker);
                        System.out.println("load " + worker);
                        if (worker >= 3) {
                            phaser.arriveAndDeregister();
                            return null;
                        }
                        if (!advance(phaser)) return null;
                        System.out.println("process " + worker);
                        if (!advance(phaser)) return null;
                        System.out.println("save " + worker);
                        phaser.arriveAndDeregister();
                        return null;
                    }));
                }
                if (advance(phaser)) {
                    // Фаза обработки. Регистрация координатора пока держит переход к сохранению.
                    if (phaser.register() >= 0) {
                        tasks.add(start(executor, phaser, () -> {
                            if (!advance(phaser)) return null;
                            System.out.println("save 5");
                            phaser.arriveAndDeregister();
                            return null;
                        }));
                    }
                    phaser.arriveAndDeregister();
                }
                for (var task : tasks) task.get(5, TimeUnit.SECONDS);
            } catch (Exception | Error failure) {
                phaser.forceTermination();
                for (var task : tasks) task.cancel(true);
                throw failure;
            }
        }
    }

    public static void main(String[] args) throws Exception {
        run(args.length == 0 ? -1 : Integer.parseInt(args[0]));
    }
}
```

| Характеристика | `CountDownLatch` | `CyclicBarrier` | `Phaser` |
|---|---|---|---|
| Повторное использование | Нет | Да | Да |
| Количество участников | Фиксированное | Фиксированное | Динамическое |
| Количество фаз | 1 | Повторяемые барьеры с фиксированным числом участников | Повторяемые фазы с изменяемым составом |
| Ожидание | `await()` | `await()` | `arriveAndAwaitAdvance()` |
| Переопределение фазы | Нет | Нет | Да (`onAdvance()`) |

```java
// Кастомная логика при переходе фазы
Phaser customPhaser = new Phaser(3) {
    @Override
    protected boolean onAdvance(int phase, int registeredParties) {
        System.out.println("Завершена фаза " + phase);
        return registeredParties == 0; // true = завершить Phaser
    }
};
```

В загрузке участвуют пятеро, в обработке трое, в сохранении четверо. Координатор удерживает границу перед сохранением собственной регистрацией. Новый worker регистрируется в фазе обработки только для прибытия к её барьеру, поэтому сам обработку не выполняет. Владелец ждёт завершения всех задач, в том числе запускаемых как виртуальные daemon-потоки. Например, аргумент `3` моделирует сбой до прибытия в фазе загрузки. `forceTermination()` выпускает ожидающих, а `Future.get()` передаёт ошибку владельцу. При остановке внешней работы нужен кооперативный ответ на прерывание. [Phaser](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/Phaser.html)

## Q55. Что такое `Exchanger` и в каких сценариях применяется?

```text
У производителя есть полный буфер из десяти чисел, у потребителя — пустой буфер.
После передачи потребитель обрабатывает и очищает полученный буфер. Производитель продолжает писать в полученный пустой.
Как двум потокам обмениваться буферами без копирования?
```

`Exchanger<V>` — точка синхронизации для **обмена данными между двумя потоками**. Поток вызывает `exchange(V)` и блокируется, пока второй поток не вызовет `exchange()` с своим значением. После этого оба получают данные друг друга. В примере потребитель ожидает ровно десять партий по десять чисел.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExchangeExample {
    static void run(boolean failConsumer) throws Exception {
        var exchanger = new Exchanger<List<Integer>>();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var producer = executor.submit(() -> {
                List<Integer> buffer = new ArrayList<>();
                for (int i = 0; i < 100; i++) {
                    buffer.add(i);
                    if (buffer.size() == 10) {
                        buffer = exchanger.exchange(buffer, 1, TimeUnit.SECONDS);
                    }
                }
                return null;
            });
            var consumer = executor.submit(() -> {
                List<Integer> buffer = new ArrayList<>();
                for (int batch = 0; batch < 10; batch++) {
                    buffer = exchanger.exchange(buffer, 1, TimeUnit.SECONDS);
                    if (failConsumer && batch == 0) throw new IllegalStateException("consumer");
                    System.out.println(List.copyOf(buffer));
                    buffer.clear();
                }
                return null;
            });
            try {
                consumer.get(12, TimeUnit.SECONDS);
                producer.get(12, TimeUnit.SECONDS);
            } finally {
                consumer.cancel(true);
                producer.cancel(true);
            }
        }
    }

    public static void main(String[] args) throws Exception {
        run(args.length != 0);
    }
}
```

**Сценарии применения:**
- Паттерн "двойной буфер" (`double buffering`) — producer и consumer меняются буферами без копирования
- Пайплайны: передача данных между последовательными стадиями обработки
- Тестирование: синхронизация тест-треда и тестируемого кода

`exchanger.exchange(value, timeout, unit)` — вариант с таймаутом, бросает `TimeoutException` если второй поток не пришёл вовремя.

После обмена каждый поток изменяет только полученный список. Предыдущим списком уже владеет партнёр. При отказе потребителя владелец увидит причину через `Future.get()` и запросит отмену производителя. У производителя также ограничено ожидание обмена, если партнёр не приходит. При использовании двух направленных очередей передачу можно развести по времени. Тогда придётся отдельно согласовать число буферов, границы очередей и протокол остановки.

## Q56. Как использовать `StructuredTaskScope` для параллельных запросов с отменой?

Условия для JDK 21 Preview. В первом сценарии нужны оба результата, при ошибке любой подзадачи запросите остановку остальных. Во втором достаточно первого успешного ответа. Для третьего задайте общий дедлайн ожидания в 5 секунд.

```java
// JDK 21 Preview.
// fetchAllOrFail: нужны пользователь и заказ. При ошибке запросить остановку другой задачи.
// fetchFastest: вернуть первый успешный ответ и запросить остановку остальных.
// fetchWithTimeout: нужны пользователь и настройки. Общий дедлайн ожидания — 5 с.
// Дедлайн относится к ожиданию перед закрытием scope.
interface Queries {
    Response fetchAllOrFail(long userId, long orderId) throws Exception;
    String fetchFastest(List<String> endpoints) throws Exception;
    Response fetchWithTimeout(long userId) throws Exception;
}
```

`StructuredTaskScope` (Java 21 Preview, JEP 453) — рабочий API структурированной конкурентности. Подзадачи запускают через `fork()`, дожидаются через `join()`, а scope гарантирует, что при выходе из `try` `close()` дожидается их завершения; прерывание не обещает немедленной остановки. На основе этого строятся два готовых сценария плюс вариант с таймаутом:

```java
// Сценарий 1: ShutdownOnFailure — нужны ВСЕ результаты
Response fetchAllOrFail(long userId, long orderId) throws Exception {
    try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
        Subtask<User> userTask = scope.fork(() -> fetchUser(userId));
        Subtask<Order> orderTask = scope.fork(() -> fetchOrder(orderId));

        scope.join()           // ждём завершения задач или shutdown
             .throwIfFailed(); // если хоть одна упала — бросаем

        return new Response(userTask.get(), orderTask.get());
    }
}

// Сценарий 2: ShutdownOnSuccess — нужен ПЕРВЫЙ успешный результат
String fetchFastest(List<String> endpoints) throws Exception {
    if (endpoints.isEmpty()) throw new IllegalArgumentException("no endpoints");
    try (var scope = new StructuredTaskScope.ShutdownOnSuccess<String>()) {
        for (String endpoint : endpoints) {
            scope.fork(() -> httpGet(endpoint));
        }
        scope.join(); // ждём первого успеха либо завершения всех попыток
        return scope.result(); // возвращаем победителя
    }
}

// Сценарий 3: ShutdownOnFailure с дедлайном ожидания
Response fetchWithTimeout(long userId) throws Exception {
    Instant deadline = Instant.now().plusSeconds(5);
    try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
        Subtask<User> userTask = scope.fork(() -> fetchUser(userId));
        Subtask<Prefs> prefsTask = scope.fork(() -> fetchPrefs(userId));

        // Дедлайн включает открытие scope и fork. Он ограничивает joinUntil.
        scope.joinUntil(deadline)
             .throwIfFailed();

        return new Response(userTask.get(), prefsTask.get());
    }
}
```

Без явной проверки пустого списка не было бы ни одной подзадачи. `join()` вернул бы управление, а `result()` бросил бы `IllegalStateException`, поскольку нет ни успешного результата, ни ошибки подзадачи. Дедлайн `joinUntil` не включает ожидание фактического завершения в `close()`.

**Гарантии структурированной конкурентности:**
- Все дочерние задачи завершаются до выхода из блока `try` — нет «забытых» фоновых потоков
- В показанном `ShutdownOnFailure` ошибка одной задачи запрашивает прерывание остальных; для базового scope это не общее правило
- `close()` ждёт завершения подзадач, в том числе медленно реагирующих на прерывание
- Трассировка стека читаемая: видна иерархия «родитель → подзадачи» в thread dump

В связке с virtual threads это особенно выгодно: в Java 21 стандартный `StructuredTaskScope` запускает подзадачи в virtual threads. Это удобно для множества ожидающих запросов, но число соединений, память и ограничения удалённых сервисов остаются пределами масштабирования. Для примеров нужен запуск с `--enable-preview`.

---

## See also

- [Java Core](java-core-interview.md) — основы Java, ключевые слова, `Object`, иммутабельность
- [Java Collections](java-collections-interview.md) — потокобезопасные коллекции (`ConcurrentHashMap`, `BlockingQueue`)
- [Java 8+](java-8-interview.md) — `CompletableFuture`, лямбды, функциональные интерфейсы
- [Java Generics](java-generics-interview.md) — параметрический полиморфизм и его влияние на коллекции
- [OOP & Java](java-oop-interview.md) — инкапсуляция и принципы SOLID в контексте многопоточности
- [Java 17-21](java-17-21-interview.md) — `Virtual Threads`, `Structured Concurrency`, `ScopedValue`
- [Java Stream API](java-stream-interview.md) — параллельные стримы и их связь с `ForkJoinPool`
- [JVM](../../jvm/jvm-interview.md) — управление памятью, `GC` и его влияние на производительность потоков
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — `@Async`, `@Scheduled`, `ThreadPoolTaskExecutor`
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — паттерны многопоточного программирования
- [Профилирование приложений](../../performance/application-profiling-interview.md) — анализ deadlock, thread dump, `JFR`

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
- [Java Core](java-core-interview.md)
- [Rust](../rust/rust-interview.md) — ownership и borrowing, lifetimes, move/Copy/Clone, типы, struct и enum,…
