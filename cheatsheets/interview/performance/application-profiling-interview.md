---
title: "Вопросы на собеседовании: Профилирование приложений"
description: "Практичные вопросы и ответы по profiling Java-приложений: CPU, memory, allocation, lock contention, flame graphs, JFR, async-profiler, heap/thread dumps, GC-анализ, APM, continuous profiling в production."
tags:
  - interview
  - performance
  - application-profiling-interview
  - profiling
  - jfr
  - async-profiler
  - flame-graph
  - apm
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Application Profiling"
  - "Java profiling собеседование"
  - "Профилирование приложений"
prerequisites: []
next: []
updated: "2026-12-12"
---
# Вопросы на собеседовании: Профилирование приложений

Практичные вопросы и ответы по profiling для `Senior Java Developer`: как находить узкие места по `CPU`, памяти, блокировкам и сетевым операциям в production. Покрывает `JFR`, `async-profiler`, `flame graphs`, `heap/thread dumps`, `GC`-анализ, `APM`-инструменты и `continuous profiling`.

## Полезные ссылки

### Официальная документация

- [Команды jcmd в JDK 27](https://docs.oracle.com/en/java/javase/27/docs/specs/man/jcmd.html)
- [Чтение записей через jfr](https://docs.oracle.com/en/java/javase/27/docs/specs/man/jfr.html)
- [Режимы async-profiler](https://github.com/async-profiler/async-profiler/blob/master/docs/ProfilingModes.md)
- [Flame graphs у Брендана Грегга](https://www.brendangregg.com/flamegraphs.html)
- [JVM Tool Interface](https://docs.oracle.com/en/java/javase/27/docs/specs/jvmti.html)
- [async-profiler GitHub](https://github.com/async-profiler/async-profiler) – низко-overhead профайлер для Linux/macOS
- [JDK Mission Control](https://www.oracle.com/java/technologies/jdk-mission-control.html) – GUI-анализатор JFR-записей
- [Eclipse MAT](https://eclipse.dev/mat/) – анализатор heap dump
- [Datadog Continuous Profiler](https://docs.datadoghq.com/profiler/) – APM с continuous profiling
- [Pyroscope](https://grafana.com/oss/pyroscope/) – open-source continuous profiling (Grafana)

### Дополнительные материалы

- [Monitoring Java Applications with Flight Recorder](https://www.baeldung.com/java-flight-recorder-monitoring)
- [A Guide to Java Profilers](https://www.baeldung.com/java-profilers) – обзор профайлеров Java
- [Diagnosing a Running JVM](https://www.baeldung.com/running-jvm-diagnose) – диагностика работающей JVM
- [JFR View Command in Java](https://www.baeldung.com/java-flight-recorder-view) – использование команды jfr view

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы профилирования**
- [Q1. (!) Что такое profiling и чем он отличается от мониторинга?](#q1--что-такое-profiling-и-чем-он-отличается-от-мониторинга)
- [Q2. (!) Как выбрать между sampling и instrumentation?](#q2--как-выбрать-между-sampling-и-instrumentation)
- [Q3. Что такое safepoint bias и как он влияет на точность профилирования?](#q3-что-такое-safepoint-bias-и-как-он-влияет-на-точность-профилирования)
- [Q4. Какие метрики обязательно связать с профилем?](#q4-какие-метрики-обязательно-связать-с-профилем)

**Java Flight Recorder (JFR)**
- [Q5. (!) Что такое JFR и как он работает?](#q5--что-такое-jfr-и-как-он-работает)
- [Q6. Как запустить JFR и какие настройки использовать?](#q6-как-запустить-jfr-и-какие-настройки-использовать)
- [Q7. Как анализировать JFR-записи?](#q7-как-анализировать-jfr-записи)
- [Q8. Какие ключевые JFR-события нужно знать?](#q8-какие-ключевые-jfr-события-нужно-знать)

**async-profiler**
- [Q9. (!) Как работает async-profiler и чем он лучше стандартных инструментов?](#q9--как-работает-async-profiler-и-чем-он-лучше-стандартных-инструментов)
- [Q10. Как использовать async-profiler на практике?](#q10-как-использовать-async-profiler-на-практике)
- [Q11. Когда использовать JFR, а когда async-profiler?](#q11-когда-использовать-jfr-а-когда-async-profiler)

**Flame Graphs**
- [Q12. (!) Как читать flame graph корректно?](#q12--как-читать-flame-graph-корректно)
- [Q13. Какие типы flame graph существуют и когда каждый полезен?](#q13-какие-типы-flame-graph-существуют-и-когда-каждый-полезен)

**CPU-профилирование**
- [Q14. (!) Как профилировать CPU bottleneck?](#q14--как-профилировать-cpu-bottleneck)
- [Q15. Что такое on-CPU и off-CPU анализ, и зачем оба?](#q15-что-такое-on-cpu-и-off-cpu-анализ-и-зачем-оба)
- [Q16. Как интерпретировать профиль и не ошибиться с root cause?](#q16-как-интерпретировать-профиль-и-не-ошибиться-с-root-cause)

**Allocation Profiling и Memory**
- [Q17. (!) Как профилировать allocation и memory pressure?](#q17--как-профилировать-allocation-и-memory-pressure)
- [Q18. Как снять и проанализировать heap dump?](#q18-как-снять-и-проанализировать-heap-dump)
- [Q19. Как найти memory leak с помощью профилирования?](#q19-как-найти-memory-leak-с-помощью-профилирования)

**Thread Dumps и Lock Contention**
- [Q20. (!) Как снять и анализировать thread dump?](#q20--как-снять-и-анализировать-thread-dump)
- [Q21. Как находить lock contention через профилирование?](#q21-как-находить-lock-contention-через-профилирование)

**GC-анализ**
- [Q22. (!) Как анализировать GC и связать его с профилированием?](#q22--как-анализировать-gc-и-связать-его-с-профилированием)
- [Q23. Как профилировать GC pauses и их влияние на latency?](#q23-как-профилировать-gc-pauses-и-их-влияние-на-latency)

**APM и Continuous Profiling**
- [Q24. (!) Что такое APM и как он дополняет профилирование?](#q24--что-такое-apm-и-как-он-дополняет-профилирование)
- [Q25. (!) Что такое continuous profiling и зачем он нужен?](#q25--что-такое-continuous-profiling-и-зачем-он-нужен)
- [Q26. Как работает Datadog Continuous Profiler?](#q26-как-работает-datadog-continuous-profiler)

**Профилирование в Production**
- [Q27. (!) Как профилировать production безопасно?](#q27--как-профилировать-production-безопасно)
- [Q28. Как профилировать сервис в Kubernetes/Docker?](#q28-как-профилировать-сервис-в-kubernetesdocker)
- [Q29. Как связать profiling с Prometheus/Grafana и алертингом?](#q29-как-связать-profiling-с-prometheusgrafana-и-алертингом)

**Heap dump и flame graphs – практика**
- [Q33. (!) Как анализировать heap dump с Eclipse MAT: практический сценарий?](#q33--как-анализировать-heap-dump-с-eclipse-mat-практический-сценарий)
- [Q34. Как читать flame graph и находить проблемы?](#q34-как-читать-flame-graph-и-находить-проблемы)

**Продвинутые темы профилирования**
- [Q35. Async Profiler vs JFR – когда что выбирать, отличия](#q35-async-profiler-vs-jfr--когда-что-выбирать-отличия)
- [Q36. Profiling в production – low-overhead инструменты](#q36-profiling-в-production--low-overhead-инструменты)
- [Q37. Heap Dump анализ – MAT, VisualVM, утечки памяти](#q37-heap-dump-анализ--mat-visualvm-утечки-памяти)
- [Q38. Thread Dump анализ – deadlock detection, jstack](#q38-thread-dump-анализ--deadlock-detection-jstack)
- [Q39. CPU-профилирование: чем отличаются sampling и instrumentation?](#q39-cpu-профилирование-чем-отличаются-sampling-и-instrumentation)
- [Q40. Профилирование аллокаций: что такое TLAB и allocation rate?](#q40-профилирование-аллокаций-что-такое-tlab-и-allocation-rate)
- [Q41. Профилирование запросов к БД: slow query log и EXPLAIN](#q41-профилирование-запросов-к-бд-slow-query-log-и-explain)
- [Q42. Profiling реактивных приложений – особенности Project Reactor](#q42-profiling-реактивных-приложений--особенности-project-reactor)

**Практика и Anti-patterns**
- [Q30. Какие anti-patterns в profiling чаще всего встречаются?](#q30-какие-anti-patterns-в-profiling-чаще-всего-встречаются)
- [Q31. Как построить системный процесс профилирования в команде?](#q31-как-построить-системный-процесс-профилирования-в-команде)
- [Q32. (!) Как ответить про profiling на senior-раунде за 1 минуту?](#q32--как-ответить-про-profiling-на-senior-раунде-за-1-минуту)

---

## Q1. (!) Что такое profiling и чем он отличается от мониторинга?

`Profiling` измеряет реальное поведение приложения на уровне отдельных методов и стек-трейсов: где именно тратится CPU, как аллоцируется память, где потоки блокируются. Мониторинг отвечает на вопрос «есть ли проблема», профилирование – «где именно она внутри кода».

**Ключевое отличие от мониторинга:**

| Аспект | Мониторинг | Профилирование |
|--------|-----------|----------------|
| Гранулярность | Метрики на уровне сервиса (p99, CPU%) | Стек-трейсы на уровне методов |
| Когда | Постоянно (24/7) | По запросу или continuous |
| Стоимость | Зависит от числа рядов и частоты измерений | Зависит от событий, частоты и глубины стеков |
| Цель | Обнаружение проблемы | Локализация root cause |
| Пример | "p99 latency вырос до 500ms" | "60% CPU тратится в `JsonParser.parse()`" |

После алерта сопоставьте метрики с профилем за то же окно. Если запись не велась, воспроизведите нагрузку. Профиль, снятый после окончания инцидента, может показывать уже другой режим работы.

```mermaid
graph LR
    A[Алерт по метрикам] --> B[Гипотеза]
    B --> C[Профилирование]
    C --> D[Root cause]
    D --> E[Изменение кода]
    E --> F[Re-profile]
    F -->|подтверждено| G[Deploy]
    F -->|не подтверждено| B
```

Ключевой принцип: **profile → hypothesis → change → re-profile**.

## Q2. (!) Как выбрать между sampling и instrumentation?

`Sampling` собирает выборку стеков. При CPU-семплировании частота попадания пути отражает его вклад в процессорную работу. Короткий редкий вызов можно пропустить. Миллион коротких вызовов вместе могут занять значительную часть выборки. Примеры инструментов включают async-profiler, JFR и perf.

`Instrumentation` добавляет замер в выбранные точки. Счётчик без пропусков на входе даёт число входов. Таймер вокруг метода включает ожидание и работу дочерних методов. Вставки меняют стоимость вызова и могут влиять на оптимизации JIT. Такой режим предлагают, например, JProfiler и YourKit.

```java
// Instrumentation по сути добавляет такой код в каждый метод:
public void processOrder(Order order) {
    long start = System.nanoTime();
    try {
        // оригинальный код
    } finally {
        Profiler.record("processOrder", System.nanoTime() - start);
    }
}
```

Для поиска горячего пути начните с выборки. Если нужен точный счётчик, инструментируйте конкретную границу и измерьте накладные расходы под нагрузкой.

## Q3. Что такое safepoint bias и как он влияет на точность профилирования?

Если профилировщик получает стек только в определённых безопасных точках JVM, между запросом снимка и наблюдением проходит время. Часто наблюдаемый кадр может оказаться ближайшей удобной точкой остановки. Такое систематическое смещение называют `safepoint bias`. Конкретное поведение зависит от механизма снятия стека и скомпилированного кода.

```java
// Если внутри участка нет опроса safepoint, наблюдение может сместиться.
for (int i = 0; i < array.length; i++) {
    sum += array[i];
}
```

Асинхронный сбор по сигналу позволяет наблюдать код и между такими точками. Сравните результаты с другим режимом, проверьте число пропущенных стеков и долю неизвестных кадров. Более длинная запись снижает случайный разброс, но сама по себе не исправляет систематическое смещение.

## Q4. Какие метрики обязательно связать с профилем?

Профиль без контекста метрик легко толкует неверно, поэтому к нему всегда привязывают минимальный набор показателей. Они отвечают на вопрос «насколько вообще больно пользователю и под какой нагрузкой снят этот профиль»:

- **Latency** p50/p95/p99 – основной SLI: что чувствует пользователь.
- **Throughput** (RPS) – под какой нагрузкой снимался профиль.
- **CPU utilization** – общая загрузка и распределение по ядрам.
- **GC pauses** – частота и длительность пауз (см. [Memory Management](memory-management-interview.md)).
- **Error rate** – процент ошибок.
- **Heap usage** – утилизация памяти.

Сравните одинаковые окна, версии, лимиты CPU и состав запросов. Даже короткие паузы GC при высоком расходе CPU могут снижать пропускную способность. Для проверки измерьте CPU на завершённый запрос и длину очереди.

## Q5. (!) Что такое JFR и как он работает?

Java Flight Recorder (JFR) собирает события внутри JVM. В OpenJDK он доступен с JDK 11. Состав событий, пороги и стеки определяются настройками конкретной записи.

**Архитектура JFR:**

```mermaid
graph TB
    subgraph JVM
        A[JFR Engine] --> B[Thread-local Buffers]
        B --> C[Global Buffer Pool]
        C --> D[Disk Repository]
    end
    D --> E[.jfr файл]
    E --> F[JDK Mission Control]
    E --> G[jfr CLI tool]
    E --> H[Programmatic API]
```

**Почему overhead такой низкий:**
- Каждый поток пишет в **свой** thread-local буфер – нет борьбы за общий lock.
- Буферизация уменьшает частоту обращений к общему хранилищу. При перегрузке возможна потеря событий.

**Ключевые особенности:**
- **Событийная модель** – JFR пишет не только стеки CPU, но и GC-события, I/O, monitor enter, exceptions и десятки других типов. Это даёт цельную картину «что вообще происходит в JVM», а не только CPU.
- `default` подходит для длительной записи. `profile` обычно даёт больше подробностей и требует замера стоимости.
- Для записи на диск задайте `maxage` и `maxsize`. При интенсивном потоке данных старые фрагменты могут исчезнуть раньше заданного срока.

## Q6. Как запустить JFR и какие настройки использовать?

JFR запускают тремя способами: флагом при старте JVM, командой `jcmd` на уже работающем процессе или программно из кода. Выбор зависит от того, есть ли у вас доступ к строке запуска и можно ли перезапустить приложение.

**1. При старте JVM** (когда можно перезапустить):

```bash
# Базовая запись
java -XX:StartFlightRecording=duration=60s,filename=recording.jfr \
     -jar myapp.jar

# С расширенным профилем
java -XX:StartFlightRecording=settings=profile,duration=300s,filename=detailed.jfr -jar myapp.jar

# Continuous recording с maxsize
java -XX:StartFlightRecording=name=continuous,disk=true,maxsize=500m,maxage=1h \
     -jar myapp.jar
```

**2. На работающем приложении через `jcmd`** (когда перезапуск недоступен – типичный production-кейс):

```bash
# Найти PID
jcmd | grep myapp

# Начать запись
jcmd <PID> JFR.start name=profile settings=profile duration=60s \
     filename=/tmp/recording.jfr

# Проверить имя и выгрузить активную запись до её окончания
jcmd <PID> JFR.check
jcmd <PID> JFR.dump name=profile filename=/tmp/dump.jfr

# При необходимости завершить досрочно
jcmd <PID> JFR.stop name=profile
```

**3. Программно из кода (JDK 11+)** (когда нужно записывать профиль по бизнес-событию):

```java
try (Recording recording = new Recording(Configuration.getConfiguration("profile"))) {
    recording.setMaxAge(Duration.ofMinutes(5));
    recording.setDestination(Path.of("/tmp/recording.jfr"));
    recording.start();

    // ... выполнение нагрузки ...

    recording.stop();
}
```

## Q7. Как анализировать JFR-записи?

`.jfr`-файл – это бинарный поток событий. Анализировать его можно тремя способами: быстрый CLI для разовых проверок, GUI-инструмент JMC для глубокого разбора и программный API для автоматизации.

**1. CLI-инструмент `jfr` (JDK 12+; подкоманда `jfr view` – с JDK 21)** – для быстрых проверок прямо в терминале:

```bash
# Вывод сводки
jfr summary recording.jfr

# Просмотр конкретных событий
jfr print --events jdk.ExecutionSample recording.jfr

# Вывести события пауз в JSON
jfr print --events jdk.GCPhasePause --json recording.jfr | jq .

# Распечатать до 64 сохранённых кадров каждого стека
jfr print --events jdk.ExecutionSample --stack-depth 64 recording.jfr
```

**2. JDK Mission Control (JMC)** – лучший инструмент для комплексного разбора:
- GUI с heat map, histogram, dependency view.
- Automated Analysis – автоматически прогоняет правила и подсвечивает подозрительные места (высокий allocation rate, длинные паузы, lock contention), так что не нужно знать заранее, что искать.

**3. Программный доступ (JDK 11+)** – когда анализ нужно автоматизировать (например, в CI):

```java
try (RecordingFile file = new RecordingFile(Path.of("recording.jfr"))) {
    while (file.hasMoreEvents()) {
        RecordedEvent event = file.readEvent();
        if (event.getEventType().getName().equals("jdk.ExecutionSample")) {
            RecordedStackTrace stack = event.getStackTrace();
            if (stack == null || stack.getFrames().isEmpty()) continue;
            RecordedMethod topMethod = stack.getFrames().get(0).getMethod();
            System.out.println(topMethod.getType().getName()
                + "." + topMethod.getName());
        }
    }
}
```

## Q8. Какие ключевые JFR-события нужно знать?

| Событие | Категория | Что показывает |
|---------|----------|----------------|
| `jdk.ExecutionSample` | Выполнение | Статистическая выборка стеков, без точного учёта CPU каждого потока |
| `jdk.ObjectAllocationSample` | Память | Выборка аллокаций с весом в байтах |
| `jdk.ObjectAllocationInNewTLAB` | Память | Объект, ради которого выдан новый TLAB, и размер буфера |
| `jdk.ObjectAllocationOutsideTLAB` | Memory | Аллокации вне TLAB (медленный путь) |
| `jdk.GCPhasePause` | GC | Длительность GC-пауз |
| `jdk.GarbageCollection` | GC | Общая информация о GC-циклах |
| `jdk.JavaMonitorEnter` | Locks | Конкуренция при входе в монитор с учётом порога записи |
| `jdk.JavaMonitorWait` | Locks | `Object.wait()` вызовы |
| `jdk.ThreadPark` | Locks | `LockSupport.park()` – concurrent locks |
| `jdk.FileRead` / `jdk.FileWrite` | I/O | Файловые операции с длительностью |
| `jdk.SocketRead` / `jdk.SocketWrite` | I/O | Сетевые операции |
| `jdk.JavaExceptionThrow` | Errors | Выброшенные исключения со стеками |

Главная ценность этой таблицы – понимать, под какую проблему какое событие смотреть: CPU-боттлнек → `ExecutionSample`, давление на GC → `ObjectAllocation*`, зависания на блокировках → `JavaMonitorEnter` / `ThreadPark`, медленный I/O → `Socket*` / `File*`.

Проверьте фактический шаблон в `$JAVA_HOME/lib/jfr/profile.jfc` и настройки активной записи через `JFR.check verbose=true`. В [шаблоне OpenJDK](https://github.com/openjdk/jdk/blob/master/src/jdk.jfr/share/conf/jfr/profile.jfc) есть отдельные настройки выборки и событий TLAB. Включение `profile` само по себе не обещает каждое событие.

## Q9. (!) Как работает async-profiler и чем он лучше стандартных инструментов?

async-profiler собирает Java-стеки асинхронно. Один из механизмов HotSpot, `AsyncGetCallTrace`, позволяет получить кадры из обработчика сигнала между safepoint. Схема ниже иллюстрирует этот вариант.

На Linux `perf_events` даёт доступ к программным и аппаратным событиям. При наличии прав, информации для раскрутки стека и символов можно связать Java, JNI и системные кадры. Если стек оборван, доля видимого вызывающего метода может быть завышена.

```mermaid
graph TB
    subgraph async-profiler
        A[perf_events / timer signal] -->|SIGPROF| B[Signal Handler]
        B --> C[AsyncGetCallTrace]
        C --> D[Java Stack Trace]
        B --> E[Native Unwinding]
        E --> F[Native Stack Trace]
        D --> G[Merged Flame Graph]
        F --> G
    end
```

**Преимущества:**
- Сбор по сигналу снижает зависимость от расположения safepoint.
- Объединяет Java + native стеки в одном графе (видно JNI, GC, компилятор).
- Частоту выборки можно подобрать под допустимые накладные расходы.
- Один инструмент закрывает несколько режимов: CPU, allocation, lock, wall-clock.
- Можно получить интерактивный HTML с flame graph.

## Q10. Как использовать async-profiler на практике?

На практике всё сводится к выбору режима через флаг `-e` (событие, по которому семплируем) и длительности `-d`. Ключевая идея – под разную проблему берётся разное событие: `cpu` для процессора, `alloc` для памяти, `lock` для блокировок, `wall` для ожиданий.

**Базовые команды:**

```bash
# CPU profiling на 30 секунд с flame graph
./asprof -d 30 -f cpu-flamegraph.html <PID>

# Allocation profiling (показывает, где создаются объекты)
./asprof -d 30 -e alloc -f alloc-flamegraph.html <PID>

# Lock contention profiling
./asprof -d 30 -e lock -f lock-flamegraph.html <PID>

# Wall-clock profiling (on-CPU + off-CPU)
./asprof -d 30 -e wall -f wall-flamegraph.html <PID>

# С фильтрацией по потокам
./asprof -d 30 -e cpu -t -f cpu-per-thread.html <PID>
# В отчёте с -t выберите интересующую группу потоков.
```

**Запуск как Java-agent:**

```bash
java -agentpath:/path/to/libasyncProfiler.so=start,event=cpu,file=profile.html -jar myapp.jar
```

**Программный API библиотеки async-profiler**

```java
// В приложении с подключённой библиотекой и доступным нативным агентом
AsyncProfiler profiler = AsyncProfiler.getInstance();
profiler.execute("start,event=cpu,file=profile.html");
// ... нагрузка ...
profiler.execute("stop");
```

## Q11. Когда использовать JFR, а когда async-profiler?

Когда причина неизвестна, начните с JFR. Сопоставьте в одном окне паузы GC, сетевые операции, ожидания мониторов и выборки исполнения. Уточните, какие события были включены и с какими порогами.

Если путь уходит в JNI, снимите CPU-профиль async-profiler с нативными кадрами. Для сравнения времени выполнения и ожидания пригодится режим `wall`. Оба инструмента умеют собирать выборки аллокаций. Проверяйте единицу веса и потери при сборе.

## Q12. (!) Как читать flame graph корректно?

`Flame graph` (изобретён Brendan Gregg) – это визуализация тысяч стек-трейсов, схлопнутых в одну картинку: чем шире блок, тем больше ресурса (CPU, аллокаций, ожиданий) на него приходится. Читается он не слева направо во времени, а «по ширине»: ищем самые широкие блоки. Правила чтения:

```mermaid
graph TB
    subgraph "Flame Graph – как читать"
        direction TB
        A["main() – ширина = 100% CPU"]
        A --> B["handleRequest() – 70%"]
        A --> C["healthCheck() – 30%"]
        B --> D["processData() – 40%"]
        B --> E["serializeResponse() – 30%"]
        D --> F["parseJson() – 25%"]
        D --> G["validate() – 15%"]
    end
```

**Ключевые принципы:**
- **Ширина блока** = доля ресурса (времени CPU / аллокаций / lock waits)
- **Высота** = глубина стека вызовов
- **Горизонтальный порядок** – алфавитный (НЕ хронологический!)
- Искать нужно **широкие "плато"** – методы, занимающие значительную долю

**Типичные ошибки:**
1. **Оптимизировать верхний helper-метод** вместо настоящей причины ниже по дереву (верх – это лишь то, где поток находился в момент снимка).
2. **Принимать ширину за абсолютное время** – это доля от общего ресурса, а не миллисекунды.
3. **Думать, что порядок слева направо = порядок выполнения** – он алфавитный, не временной.
4. **Игнорировать `[unknown]` фреймы** – за ними могут скрываться JIT stubs или native-код, и иногда именно там проблема.

**Рекомендация:** для сравнения «до/после» оптимизации используйте **differential flame graph** – он подсвечивает красным/зелёным изменения между двумя профилями, так что сразу видно, помогла правка или нет.

## Q13. Какие типы flame graph существуют и когда каждый полезен?

| Тип | Ось X | Когда использовать |
|-----|-------|--------------------|
| CPU flame graph | CPU time | Где тратится процессорное время |
| Allocation flame graph | Bytes allocated | Где создаются объекты (memory pressure) |
| Off-CPU flame graph | Wall-clock wait time | Где потоки ждут (I/O, locks) |
| Wall-clock flame graph | Wall time | Полная картина (on-CPU + off-CPU) |
| Differential flame graph | Вес в опорном профиле, цвет показывает изменение по легенде | Сравнить одинаковую нагрузку до и после |
| Icicle graph | Вес выбранного события | Корень расположен сверху |

Ширина зависит от выбранного события. Wall-clock включает выполнение и ожидания всех наблюдаемых потоков. При параллелизме сумма их времени может превышать длительность запроса.

**Генерация flame graph:**

```bash
# async-profiler – встроенная генерация
./asprof -d 30 -f flamegraph.html <PID>

# Для просмотра стеков в JFR откройте запись в JMC или выведите их текстом
jfr print --events jdk.ExecutionSample --stack-depth 64 recording.jfr

# Из perf через FlameGraph tools (Brendan Gregg)
perf script | stackcollapse-perf.pl | flamegraph.pl > perf-flamegraph.svg
```

## Q14. (!) Как профилировать CPU bottleneck?

CPU-bottleneck профилируют по чёткому циклу из четырёх шагов: зафиксировать окно деградации по метрикам → снять CPU-профиль → разобрать flame graph → исправить и перепроверить. Хаотичное «давайте просто попрофилируем» обычно ведёт к оптимизации не того места.

**1. Зафиксировать окно деградации** – связать с метриками (см. [метрики и трассировка](../monitoring/metrics-tracing-interview.md)):

```bash
# Быстрая проверка: что делает JVM прямо сейчас
jcmd <PID> Thread.print | head -100

# CPU utilization по процессу
top -Hp <PID>  # Linux: показать потоки
```

**2. Снять CPU profile:**

```bash
# async-profiler: 60 секунд CPU sampling
./asprof -d 60 -e cpu -f cpu.html <PID>

# JFR: с execution samples
jcmd <PID> JFR.start name=cpu settings=profile duration=60s \
     filename=/tmp/cpu.jfr
```

**3. Анализ flame graph:**

```bash
# Найти top-N горячих методов
./asprof -d 60 -e cpu -o flat <PID>

# Пример вывода:
#   --- Execution profile ---
#   Total samples: 12543
#       3214 (25.62%) com.example.JsonParser.parse
#       1987 (15.84%) java.util.HashMap.resize
#       1245 ( 9.93%) com.example.Validator.validate
```

**4. Оценить и исправить:**
- Алгоритмическая сложность (O(n²) → O(n log n))
- Лишние аллокации в горячем цикле
- Неэффективная сериализация
- Результат: "после оптимизации hot path CPU -22%, p99 -18%"

## Q15. Что такое on-CPU и off-CPU анализ, и зачем оба?

Поток в каждый момент либо что-то считает на процессоре (**on-CPU**), либо ждёт (**off-CPU**). Это два непересекающихся источника latency, и обычный CPU-профайлер видит только первый – поэтому нужны оба анализа.

**`on-CPU`** – поток реально выполняет код на процессоре (вычисления, парсинг, сериализация).

**off-CPU** включает как ожидание I/O, таймера или блокировки, так и время готового к исполнению потока в очереди планировщика. В это время ядро может обслуживать другой поток.

```mermaid
graph LR
    subgraph "Жизнь потока"
        A[on-CPU: вычисления] --> B[off-CPU: ожидание I/O]
        B --> C[on-CPU: обработка]
        C --> D[off-CPU: lock wait]
        D --> E[on-CPU: вычисления]
    end
```

**Почему мало одного on-CPU:** самые частые причины медленных сервисов вообще не нагружают процессор, и CPU-профиль их «не видит»:
- Поток ждёт ответа от БД – off-CPU.
- Поток заблокирован на `synchronized` – off-CPU.
- Поток ждёт DNS resolution – off-CPU.

```bash
# Wall-clock profiling покажет ОБА типа
./asprof -d 30 -e wall -t -f wall.html <PID>

# Чтобы выделить именно off-CPU интервалы, сопоставьте переключения контекста ОС.
```

При низком среднем CPU проверьте ожидания, насыщение одного ядра и ограничение CPU контейнера. В wall-профиле отделите фоновые потоки и свободных работников пула.

## Q16. Как интерпретировать профиль и не ошибиться с root cause?

Главная ошибка – принять верхний горячий метод за root cause и сразу его чинить. Чтобы не оптимизировать симптом, профиль прогоняют через три проверки:

**1. Воспроизводимость** – картина повторяется в нескольких прогонах, а не была разовым артефактом?

**2. Корреляция с метриками** – горячий метод действительно двигает пользовательскую latency, а не просто «много CPU где-то в фоне»?

```bash
# Сопоставить timestamp профиля с метриками
# В Grafana: наложить window профилирования на график latency/CPU
```

**3. Подтверждение гипотезы** – после изменения кода метрика реально улучшилась? Если нет – вы лечили симптом.

**Подводные камни** (метод в top ≠ виновник):
- Кадр `park` в wall-профиле может принадлежать свободному работнику пула.
- У `HashMap.get` проверьте частоту вызовов, стоимость хеширования и сравнения ключей.
- Для GC сопоставьте темп выделения, объём живых данных и запас памяти.
- Отделите прогрев JIT от устойчивой нагрузки, если исследуете именно её.

Если целевой показатель остался прежним, проверьте размер эффекта, шум и другие ограничения пути запроса.

## Q17. (!) Как профилировать allocation и memory pressure?

Профиль аллокаций показывает, какие пути создают основной объём данных. На нагрузку GC также влияют размер кучи, доля выживших объектов и выбранный сборщик. Сопоставьте байты в секунду и на запрос с [метриками памяти](memory-management-interview.md).

**Инструменты:**

```bash
# async-profiler: allocation profiling
./asprof -d 60 -e alloc -f alloc.html <PID>

# JFR: включить allocation events
jcmd <PID> JFR.start settings=profile duration=60s \
     filename=/tmp/alloc.jfr
# После окончания записи проверьте наличие событий
jfr summary /tmp/alloc.jfr
```

На графике с весом в байтах ищите широкие пути. Чтобы отличить краткоживущие объекты (churn) от переживших сборку, добавьте данные о живом наборе и переносе объектов в старое поколение (promotion). Место создания объекта не сообщает его срок жизни.

**Типичные находки и решения:**

```java
// ПРОБЛЕМА: аллокация строк в горячем цикле
for (Order order : orders) {
    String key = "order:" + order.getId() + ":status"; // новый String каждый раз
    cache.get(key);
}

// Если идентификатор неизменяем, ключ можно вычислить при создании Order.
// Оцените, сколько дополнительной памяти займут сохранённые строки.
for (Order order : orders) {
    cache.get(order.getStatusCacheKey());
}
```

```java
// ПРОБЛЕМА: autoboxing в горячем пути
Map<Long, Integer> scores = new HashMap<>(); // autoboxing Long, Integer
scores.put(userId, score); // возможна упаковка примитивов, часть значений кешируется

// РЕШЕНИЕ: примитивные коллекции (Eclipse Collections, fastutil)
LongIntHashMap primitiveScores = new LongIntHashMap();
primitiveScores.put(userId, score);
```

## Q18. Как снять и проанализировать heap dump?

`Heap dump` – это полный снимок содержимого Java Heap (формат HPROF): все живые объекты, их поля и ссылки на момент снятия. По нему отвечают на вопрос «что именно занимает память и кто это удерживает».

**Снятие heap dump:**

```bash
# Через jcmd (рекомендуется)
jcmd <PID> GC.heap_dump /tmp/heap.hprof

# Через jmap
jmap -dump:format=b,file=/tmp/heap.hprof <PID>

# Автоматически при OutOfMemoryError
java -XX:+HeapDumpOnOutOfMemoryError \
     -XX:HeapDumpPath=/tmp/dumps/ -jar myapp.jar
```

**Анализ в Eclipse MAT:**
1. Открыть dump → Leak Suspects Report (автоматический анализ)
2. Dominator Tree – кто удерживает больше всего памяти
3. Histogram – количество и размер объектов по классам
4. Path to GC Roots – цепочка ссылок от объекта до root

**Ключевые термины** (без них heap dump не прочитать):
- **Shallow size** – размер самого объекта без того, на что он ссылается. Часто обманчиво мал.
- **Retained size** учитывает объект и всё, что станет недостижимым при исчезновении всех путей через него. Это оценка по снимку, без обещания немедленно вернуть память ОС.
- **Dominator** лежит на каждом пути от корней к рассматриваемому объекту.

`jcmd GC.heap_dump` по умолчанию запрашивает полную сборку. Опция `-all` включает и недостижимые объекты. Обе операции могут надолго остановить приложение. Оцените свободное место, согласуйте окно и ограничьте доступ к файлу с пользовательскими данными.

## Q19. Как найти memory leak с помощью профилирования?

`Memory leak` в Java – это не «потерянная» память, как в C, а объекты, которые уже не нужны логически, но GC не может их собрать, потому что на них остаётся живая ссылка. Поэтому суть поиска утечки – найти **эту лишнюю ссылку**.

**Стратегия поиска** – сравнить два снимка во времени и посмотреть, что растёт:

```mermaid
graph TD
    A[Heap растёт после Full GC] --> B[Снять 2 heap dump]
    B --> C["Сравнить histogram (delta)"]
    C --> D[Найти растущие классы]
    D --> E[Path to GC Roots]
    E --> F[Найти нежелательную ссылку]
    F --> G[Fix + verify]
```

**Практические шаги:**

```bash
# 1. Снять baseline dump
jcmd <PID> GC.heap_dump /tmp/heap1.hprof

# 2. Подождать (или дать нагрузку)
sleep 300

# 3. Снять второй dump
jcmd <PID> GC.heap_dump /tmp/heap2.hprof

# 4. Сравнить гистограммы снимков в MAT
```

**Типичные причины утечек** (всё это – «забытые» живые ссылки):
- `static` коллекции без eviction – кэши без `maxSize` / TTL растут бесконечно.
- Listeners/callbacks, которые подписали, но не отписали при закрытии.
- `ThreadLocal` без `remove()` в пуле потоков – поток живёт долго и держит значение вечно (классический MDC leak).
- `ClassLoader` leak – особенно при hot redeploy: старый класслоадер не выгружается.
- `InputStream` / `Connection` без закрытия – формально не leak в heap, но держат native-ресурсы и файловые дескрипторы.

## Q20. (!) Как снять и анализировать thread dump?

Снимок потоков фиксирует стеки и состояния на момент сбора. В JDK 27 `Thread.print` охватывает платформенные и смонтированные виртуальные потоки. Для обзора виртуальных потоков с JDK 21 используйте `jcmd <PID> Thread.dump_to_file -format=json /tmp/threads.json`. Набор сведений о блокировках у этих форматов различается.

**Способы получения снимков**

```bash
# Через jcmd (рекомендуемый способ)
jcmd <PID> Thread.print > /tmp/threads.txt

# Через jstack
jstack <PID> > /tmp/threads.txt

# HotSpot в Unix со штатным обработчиком SIGQUIT
kill -3 <PID>   # вывод в stdout JVM

# Несколько снимков с интервалом (для анализа тренда)
for i in 1 2 3; do jcmd <PID> Thread.print > /tmp/td_$i.txt; sleep 5; done
```

**Состояния потоков:**

| Состояние | Значение | На что обратить внимание |
|-----------|---------|--------------------------|
| `RUNNABLE` | Выполняется | Горячий код или I/O (может быть и off-CPU) |
| `BLOCKED` | Ждёт монитора | Lock contention – кто держит lock? |
| `WAITING` | `Object.wait()` / `LockSupport.park()` | Ожидание условия |
| `TIMED_WAITING` | `sleep()` / `wait(timeout)` | Polling или timeout |

**Что искать** (по убыванию частоты на собеседовании):
1. **Много потоков в `BLOCKED` на одном мониторе** → lock contention; дальше ищем, кто этот монитор `locked`.
2. Повторяющийся стек требует проверки прогресса. Для deadlock найдите цикл зависимостей между владельцами и ожидающими.
3. При занятых работниках проверьте длину очереди и время ожидания задачи.

```
// Пример: lock contention в thread dump
"http-nio-8080-exec-15" BLOCKED
    at com.example.CacheService.get(CacheService.java:42)
    - waiting to lock <0x00000007a4c8e8d0> (a java.util.HashMap)

"http-nio-8080-exec-3" RUNNABLE
    at com.example.CacheService.put(CacheService.java:58)
    - locked <0x00000007a4c8e8d0> (a java.util.HashMap)
```

## Q21. Как находить lock contention через профилирование?

Конкуренция возникает, когда поток ждёт ресурс, занятый другим потоком. Измерьте время ожидания, найдите конкретный монитор или синхронизатор и установите владельца.

**Сигналы lock contention:**
- Много потоков в `BLOCKED` / `WAITING` в thread dump.
- Рост времени в monitor/lock событиях.
- Падение throughput при добавлении потоков может означать конкуренцию, насыщение CPU или перегрузку внешнего сервиса.

**Инструменты:**

```bash
# async-profiler: lock profiling
./asprof -d 30 -e lock -f lock.html <PID>
# Стеки ожидающих дополните снимком с информацией о владельцах.

# JFR: monitor events
jcmd <PID> JFR.start settings=profile duration=60s \
     filename=/tmp/locks.jfr
# Анализ jdk.JavaMonitorEnter, jdk.ThreadPark событий
```

**Типичные решения** (общая идея – дробить или убирать общий lock):
- Для независимых операций по ключам рассмотрите `ConcurrentHashMap`. Составной инвариант по нескольким ключам требует отдельной координации.
- Один глобальный lock → lock per partition (разнести данные по независимым lock-ам).
- `synchronized` → `ReadWriteLock`, если чтений сильно больше записей.
- Для счётчиков под нагрузкой рассмотрите `LongAdder`. Его `sum()` не даёт атомарного снимка при параллельных изменениях.

```java
// ПРОБЛЕМА: один lock на все операции
public class MetricsCollector {
    private final Map<String, Long> counters = new HashMap<>();

    public synchronized void increment(String key) { // global lock
        counters.merge(key, 1L, Long::sum);
    }
}

// РЕШЕНИЕ: ConcurrentHashMap + LongAdder
public class MetricsCollector {
    private final ConcurrentHashMap<String, LongAdder> counters =
        new ConcurrentHashMap<>();

    public void increment(String key) {
        counters.computeIfAbsent(key, k -> new LongAdder()).increment();
    }
}
```

## Q22. (!) Как анализировать GC и связать его с профилированием?

Сопоставьте паузы и работу конкурентных фаз с темпом выделения, объёмом выживших объектов, лимитом CPU и запасом памяти. В [разделе о настройке JVM](jvm-performance-tuning-interview.md) разобраны параметры сборщика. Схема ниже показывает один возможный сценарий для поколенческого GC.

**Включение GC-логов:**

```bash
# JDK 17+ unified logging
java -Xlog:gc*:file=gc.log:time,uptime,level,tags:filecount=5,filesize=50m \
     -jar myapp.jar
```

**Ключевые метрики GC для связи с профилем:**

```mermaid
graph LR
    A[Allocation Rate] -->|высокий| B[Частые Young GC]
    B -->|promotion| C[Рост Old Gen]
    C -->|full| D[Full GC / Long Pause]
    D -->|p99 spike| E[Пользовательская деградация]

    style D fill:#f66,color:#fff
```

**Анализ GC через JFR:**

```bash
# GC-события в JFR
jfr print --events "jdk.GarbageCollection,jdk.GCPhasePause" recording.jfr

# Пример вывода:
# jdk.GCPhasePause {
#   gcId = 142
#   name = "Pause Young (Normal)"
#   duration = 12.4 ms
# }
```

**Инструменты визуализации:**
- [GCEasy](https://gceasy.io) – онлайн-анализатор GC-логов
- [GCViewer](https://github.com/chewiebug/GCViewer) – десктопный анализатор
- JMC → GC tab – анализ GC из JFR-записи
- Grafana + `jmx_exporter` – realtime GC-дашборд

## Q23. Как профилировать GC pauses и их влияние на latency?

**Связь GC pauses с latency:**

Сравните интервалы STW с критическим путём запросов на той же JVM. Если p99 равен 100 мс, а максимум паузы составляет 80 мс, эти величины могут относиться к разным запросам. Пауза с 10:00:00.010 до 10:00:00.090 целиком перекрывается с ожиданием внешнего ответа до 10:00:00.120. В этом случае прямой задержки обработки ответа может не быть. Проверьте также очередь после паузы.

```bash
# Пример для строк HotSpot, заканчивающихся длительностью в ms
awk '/Pause/ && $NF ~ /^[0-9.]+ms$/ && $NF+0 > 50' gc.log
```

**Профилирование аллокаций → снижение GC pressure:**

```java
// ПРОБЛЕМА: 100MB/s allocation rate из-за temporary объектов
public List<OrderDTO> toDto(List<Order> orders) {
    return orders.stream()
        .map(o -> new OrderDTO(               // новый DTO
            o.getId(),
            formatDate(o.getCreated()),        // новый String
            formatMoney(o.getTotal()),         // новый String
            o.getItems().stream()              // новый Stream + Iterator
                .map(ItemDTO::from)            // новый DTO на каждый item
                .collect(toList())             // новый ArrayList
        ))
        .collect(toList());                    // новый ArrayList
}

// Вариант для сравнения с тем же преобразованием данных
public List<OrderDTO> toDtoPresized(List<Order> orders) {
    List<OrderDTO> result = new ArrayList<>(orders.size());
    for (Order o : orders) {
        result.add(new OrderDTO(o.getId(), formatDate(o.getCreated()),
            formatMoney(o.getTotal()), o.getItems().stream()
                .map(ItemDTO::from).collect(toList())));
    }
    return result;
}
```

Предварительный размер списка может сократить копирование массива. Измерьте эффект на реальных размерах заказов. При выборе сборщика сравните G1, ZGC, Shenandoah при наличии в сборке и Parallel GC на одной нагрузке. Учитывайте p99, throughput, потребление CPU и памяти. Целевое время паузы не задаёт верхнюю границу.

## Q24. (!) Что такое APM и как он дополняет профилирование?

`APM (Application Performance Management)` – это платформа, которая сводит в одном UI трассировку, метрики, профилирование и логи. Главная ценность для профилирования – она перекидывает мост от «какой запрос медленный» (distributed trace) к «какой код в нём медленный» (profile), чего по отдельности ни мониторинг, ни профайлер не дают.

Для примера рассмотрим сервис с трассировкой и включённым профилированием. На схеме предполагается, что агент связывает выборки с контекстом span.

**Ключевая интеграция APM с профилированием:**

```mermaid
graph TB
    A[Пользовательский запрос] --> B[Distributed Trace]
    B --> C[Медленный span]
    C --> D[Profile для этого span]
    D --> E[Горячий метод]
    E --> F[Оптимизация]

    style C fill:#ff9,color:#333
    style D fill:#9f9,color:#333
```

Если агент сохранил контекст span в выборке, можно отобрать связанные с ним кадры. Если есть только версия, экземпляр и интервал, профиль включает соседние запросы. Короткий span может вообще не попасть в выборку.

## Q25. (!) Что такое continuous profiling и зачем он нужен?

`Continuous profiling` – это постоянное (24/7) low-overhead профилирование, работающее в production всегда. Принципиальное отличие от ad-hoc профилирования: профиль не нужно успеть снять во время инцидента – он уже записан и доступен ретроспективно.

**Зачем нужен** (всё крутится вокруг «профиль был снят заранее»):
- Проблема случилась вчера в 3:00 и больше не повторяется – профиль того момента уже есть.
- Можно diff-ить профили между версиями и деплоями: что изменилось после релиза.
- **Regression detection** – ловит постепенные деградации, которые незаметны на одном снимке.
- **Cost attribution** – CPU flame graph показывает, например, что 20% процессора уходит в логирование, то есть в живые деньги на инфраструктуру.

**Архитектура:**

```mermaid
graph LR
    subgraph "Production pods"
        A1[Agent + profiler] --> B[Collector]
        A2[Agent + profiler] --> B
        A3[Agent + profiler] --> B
    end
    B --> C[Storage]
    C --> D[UI: flame graphs, diff, trends]
```

**Инструменты:**

Команда может хранить записи JFR и async-profiler у себя или использовать системы непрерывного профилирования, например Pyroscope, Parca или Datadog. Проверьте период хранения, потери при отправке и стоимость сбора.

Пример для [Java-агента Pyroscope](https://grafana.com/docs/pyroscope/latest/configure-client/language-sdks/java/) и доступного внутреннего коллектора.

```bash
export PYROSCOPE_APPLICATION_NAME=order-service
export PYROSCOPE_SERVER_ADDRESS=http://pyroscope:4040
java -javaagent:/opt/pyroscope.jar -jar myapp.jar
```

## Q26. Как работает Datadog Continuous Profiler?

Подключите [Java-агент Datadog](https://docs.datadoghq.com/profiler/enabling/java/) и настройте отправку в доступный Datadog Agent. Укажите одинаковые теги сервиса, окружения и версии в профилях и трассах. Проверьте приём данных.

**Подключение:**

```bash
# Подключение Java-agent
java -javaagent:/opt/dd-java-agent.jar \
     -Ddd.profiling.enabled=true \
     -Ddd.trace.enabled=true \
     -Ddd.service=order-service \
     -Ddd.env=production \
     -Ddd.version=1.2.3 \
     -jar myapp.jar
```

**Ключевые возможности:**
- Сопоставление trace и профиля при наличии связанных выборок.
- **Endpoint profiling** – агрегированный flame graph по конкретному HTTP-эндпоинту, а не по всему сервису.
- **Version comparison** – diff flame graph между версиями (например, v1.2.2 и v1.2.3): видно, какой метод подорожал после релиза.
- Для оценки затрат дополните долю CPU данными о загрузке и тарифе инфраструктуры.
- **Timeline view** – CPU, allocation, lock profiling на единой временной оси.

**Возможные типы профилей зависят от версии агента, JVM и настроек**
- CPU time – где тратится CPU
- Wall time – общее время (on-CPU + off-CPU)
- Allocations – где создаются объекты
- Heap live objects – что сейчас живёт в heap
- Lock contention – ожидание на lock-ах
- Thrown exceptions – откуда летят исключения

## Q27. (!) Как профилировать production безопасно?

Безопасное production-профилирование держится на одном принципе: overhead должен быть незаметен для пользователя, а любое действие – обратимо. Отсюда конкретные правила:

1. Начните с короткой записи на одной реплике. Сравните p99, CPU и ошибки с контрольной репликой.
2. Задайте пределы нагрузки и условия досрочной остановки. Если выборка мала, пересмотрите длительность и частоту.
3. **Минимально достаточный набор событий** – не включать всё сразу, каждое событие стоит overhead.
4. **Чёткий rollback-план** – заранее знать команду stop, если пойдёт не так.
5. **Согласовать с SRE** – кто включает, кто анализирует, где хранятся артефакты.

**Чеклист перед production profiling:**

```markdown
- [ ] Проверить overhead инструмента на staging
- [ ] Убедиться, что есть место на диске для артефактов
- [ ] Согласовать окно с on-call SRE
- [ ] Подготовить команды stop/rollback
- [ ] Не профилировать во время пиковой нагрузки (если можно)
- [ ] Не снимать heap dump без крайней необходимости (STW пауза!)
```

Проверяйте размер файлов и частоту снятия стеков. Даже `Thread.print` может быть дорогим при большом числе потоков. Для heap dump оцените паузу отдельно. Храните артефакты в закрытом каталоге с ограниченным сроком хранения.

## Q28. Как профилировать сервис в Kubernetes/Docker?

Профилирование в контейнере отличается от профилирования на «голой» машине тремя вещами: изоляцией, эфемерностью pod-ов и cgroup-лимитами. Если их не учесть, либо не подключишься к процессу, либо потеряешь артефакт, либо сделаешь неверные выводы. Подробнее о `Kubernetes` – в [Kubernetes](../devops/kubernetes-interview.md).

**Проблемы:**
- Проверьте лимиты CPU и памяти, которые реально видит процесс.
- Файл в слое контейнера может исчезнуть при его перезапуске. Том emptyDir переживает перезапуск контейнера в том же pod, но не удаление pod.
- Для локального attach нужны утилита, доступ к целевой JVM и подходящие права. В примере JVM имеет PID 1, в образе есть JDK и tar.

**Решения:**

```bash
# 1. Exec в pod и снять профиль
kubectl exec -it <pod> -- jcmd 1 JFR.start duration=60s \
    filename=/tmp/recording.jfr

# 2. После завершения записи скопировать файл
kubectl cp <pod>:/tmp/recording.jfr ./recording.jfr

# 3. async-profiler в Docker (нужны capabilities)
# Dockerfile:
# COPY async-profiler/ /opt/async-profiler/
kubectl exec -it <pod> -- /opt/async-profiler/asprof -d 30 \
    -f /tmp/profile.html 1
```

Проверьте доступность perf_events и ограничения контейнера. Если требуемый режим запрещён, используйте разрешённую запись JFR. Для регулярной диагностики заранее подготовьте каталог с квотой и выгрузкой в защищённое хранилище.

**Учёт cgroup limits:**

```bash
# JDK 17+ автоматически определяет cgroup limits
# Проверить:
jcmd 1 VM.info | grep "container"
# Available CPUs: 2 (container limited)
# Memory Limit: 4096M (container limited)
```

**Подводный камень:** снять профиль локально (8 CPU, 32 GB RAM) и перенести выводы на pod (2 CPU, 4 GB RAM). При других лимитах меняется и поведение GC, и количество доступных потоков, и горячие места – профиль будет нерепрезентативным.

## Q29. Как связать profiling с Prometheus/Grafana и алертингом?

Prometheus оценивает правило. Alertmanager отправляет уведомление обработчику, который выбирает нужную реплику и выгружает запись. Для просмотра в Grafana нужен источник профилей. Для редких сбоев полезна уже работающая запись с ограниченным окном.

```mermaid
graph TD
    A[Prometheus: метрики SLI] -->|алерт| B[Alert Manager]
    B --> C{Тип проблемы}
    C -->|CPU > 80%| D[Trigger CPU profile]
    C -->|p99 > SLO| E[Trigger wall profile]
    C -->|Heap > 80%| F[Trigger alloc profile]
    D --> G[Grafana: flame graph]
    E --> G
    F --> G
    G --> H[Root cause analysis]
    H --> I[Fix + Deploy]
    I -->|verify| A
```

**Автоматический trigger профилирования:**

Пример логики обработчика уведомлений в псевдокоде.

```text
если алерт закрыт или его fingerprint уже обработан, завершить
найти реплику по service, instance и времени инцидента
проверить лимит частоты и свободное место в хранилище
выгрузить окно непрерывной записи, включающее начало деградации
сохранить ссылку, версию, интервал и результат выгрузки
```

**Grafana + Pyroscope** для continuous profiling:
- Встроенный flame graph panel в Grafana
- Annotations на графиках – когда был деплой, когда снят профиль
- Exemplar links: из метрики → в trace → в profile

Так профилирование становится частью операционного цикла, а не "разовой магией".

## Q30. Какие anti-patterns в profiling чаще всего встречаются?

Почти все ошибки профилирования сводятся к одному: данные снимаются в нерепрезентативных условиях или выводы делаются без проверки. Ниже – самые частые из них.

| Anti-pattern | Почему плохо | Правильный подход |
|-------------|-------------|-------------------|
| Профилируют без репрезентативной нагрузки | Результат не отражает production | Использовать realistic load (replay, shadow traffic) |
| Оптимизируют micro-hotspot без бизнес-эффекта | Потраченное время без улучшения SLI | Сначала проверить влияние на p99/throughput |
| Делают выводы по одному профилю | Может быть артефакт / случайный всплеск | Минимум 3 прогона, сравнивать |
| Смешивают cold-start и steady-state | JIT-компиляция искажает картину | Дать warm-up перед снятием профиля |
| Игнорируют off-CPU | Пропускают I/O, lock waits, network | Снимать wall-clock профиль |
| Профилируют с heavy instrumentation в prod | Искажение поведения, деградация | Только sampling с low overhead |
| Анализируют локальный профиль для prod | Другое железо, другая нагрузка | Профилировать в production-like среде |
| Оптимизируют GC-флагами вместо кода | Лечат симптом, не причину | Сначала снизить allocation rate |

## Q31. Как построить системный процесс профилирования в команде?

Зрелость процесса профилирования проходит три уровня – от реактивного «тушим пожар» до встроенного в CI/CD. Цель – сдвинуть команду от ручного профилирования по факту инцидента к автоматическому обнаружению регрессий ещё до релиза.

```mermaid
graph TB
    subgraph "Level 1: Reactive"
        A[Инцидент] --> B[Ad-hoc profiling]
    end

    subgraph "Level 2: Proactive"
        C[Continuous profiling в prod] --> D[Regression detection]
        D --> E[Automatic alerts]
    end

    subgraph "Level 3: Integrated"
        F[Profile в CI/CD pipeline] --> G[Performance budgets]
        G --> H[Block merge если деградация]
    end
```

**Практические шаги:**

1. **Инструментарий** – выбрать и стандартизировать инструменты (`JFR` + `async-profiler` + APM)
2. **Runbook** – документировать: как снять профиль, где хранить, как интерпретировать
3. **Continuous profiling** – развернуть `Pyroscope` или подключить `Datadog Profiler`
4. **Baseline** – зафиксировать "нормальный" профиль для ключевых сценариев
5. **Performance tests** – интегрировать профилирование в нагрузочные тесты
6. **Review** – на post-mortem всегда включать анализ профиля

## Q32. (!) Как ответить про profiling на senior-раунде за 1 минуту?

Сильный ответ на senior-раунде укладывается в четыре такта и показывает не знание команд, а системный подход: симптом → диагностика → находка → измеримый результат. Шаблон:

**1. Симптом:** "p99 вырос после релиза X".

**2. Диагностика:** "По метрикам в [Grafana](../monitoring/observability-interview.md) нашли окно деградации, сняли `JFR` + `async-profiler`".

**3. Находка.** В учебном примере стеки ожидания ведут к пулу соединений. По трассам видно, что сервис держит соединение во время внешнего HTTP-вызова.

**4. Проверка.** Для сценария, где это допускает транзакционная семантика, вынесли HTTP-вызов за пределы транзакции. При тех же 500 RPS p99 снизился с 400 до 260 мс. Время удержания соединения уменьшилось, доля ошибок не выросла.

**Ключевые моменты для senior:**
- Показать **системный подход**: метрики → гипотеза → профиль → подтверждение
- Упомянуть конкретные инструменты: `JFR`, `async-profiler`, `flame graphs`
- Знать разницу `sampling` vs `instrumentation`, `on-CPU` vs `off-CPU`
- Понимать `safepoint bias` и почему `async-profiler` точнее
- Говорить об **измеримом результате** – "CPU −X%, p99 −Y%"
- Показать, что profiling – часть операционного процесса, а не разовая акция

## Q33. (!) Как анализировать heap dump с Eclipse MAT: практический сценарий?

**Eclipse MAT** (`Memory Analyzer Tool`) – де-факто стандарт для анализа Java heap dump; тянет файлы от сотен MB до десятков GB. Практический сценарий – это конвейер из четырёх инструментов внутри MAT: Leak Suspects → Dominator Tree → OQL → Histogram. Каждый отвечает на свой вопрос, и идти по ним стоит именно в этом порядке.

**Получение heap dump:**
```bash
# 1. При OOM (автоматически с флагом)
-XX:+HeapDumpOnOutOfMemoryError
-XX:HeapDumpPath=/tmp/heapdump.hprof

# 2. Вручную с возможной длительной паузой
jmap -dump:format=b,file=/tmp/heapdump.hprof <PID>

# 3. Через jcmd с запросом полной сборки
jcmd <PID> GC.heap_dump /tmp/heapdump.hprof

# 4. В Kubernetes (сначала exec в pod)
kubectl exec -it my-pod -- jcmd 1 GC.heap_dump /tmp/heapdump.hprof
kubectl cp my-pod:/tmp/heapdump.hprof ./heapdump.hprof
```

**Анализ в Eclipse MAT – шаги:**

**1. Leak Suspects Report** – первый шаг всегда
```
File → Open Heap Dump → Reports → Leak Suspects
```
MAT автоматически ищет объекты с аномально большим retained heap.

**2. Dominator Tree** – кто удерживает больше всего памяти
```
Window → Heap Dump Details → Dominator Tree
```
Показывает дерево: если удалить объект X, сколько памяти освободится.

```
# Пример вывода Dominator Tree:
Class                          Shallow Heap   Retained Heap
SomeCache                           32 B        287 MB
  └─ HashMap                        48 B        287 MB
      └─ HashMap$Node[]           1.2 MB        287 MB
```

**3. OQL (Object Query Language)** – SQL для heap
```sql
-- Найти все HashMap с размером > 10000 записей
SELECT * FROM java.util.HashMap h WHERE h.size > 10000

-- Найти крупные массивы байтов
SELECT * FROM byte[] b WHERE b.@length > 1048576

-- Найти все экземпляры кастомного класса
SELECT * FROM com.company.app.service.OrderService
```

**4. Histogram** – сколько объектов каждого типа
```
Window → Heap Dump Details → Histogram

Примеры гипотез для проверки по путям к корням
- byte[] могут принадлежать буферам, строкам или кешу
- String могут храниться в истории событий
- ThreadLocalMap$Entry может сохранять данные завершённых задач
```

**Типичный сценарий: ThreadLocal leak**
```java
// Причина: после задачи MDC не очищается
executor.submit(() -> {
    MDC.put("sessionId", session.getId());
    processRequest();
    // MDC.clear() забыли!
});

// В MAT: ищем ThreadLocalMap$Entry с большим retained heap
// OQL: SELECT * FROM java.lang.ThreadLocal$ThreadLocalMap$Entry
```

**Рекомендации:**
- В [дереве доминаторов](https://help.eclipse.org/latest/topic/org.eclipse.mat.ui.help/concepts/dominatortree.html) вложенность означает обязательность пути. Для конкретного поля смотрите входящие ссылки.
- В `finally` восстановите прежний MDC или очистите контекст на границе задачи. Перезапись одного ключа на фиксированном пуле сама по себе не доказывает неограниченный рост.
- Разбирайте дамп на выделенном защищённом узле с достаточным объёмом памяти.

## Q34. Как читать flame graph и находить проблемы?

**Flame graph** – визуализация тысяч стектрейсов, схлопнутых в одну фигуру: ширина блока = доля ресурса, высота = глубина стека. Цель чтения – найти самый широкий блок (где «горит» ресурс) и спуститься до конкретного метода-виновника.

**Правила чтения:**
```
┌──────────── processOrder (50% CPU) ──────────────┐  ← широкий = дорогой
│  ┌──── serializeJson (30%) ───┐  ┌─ dbQuery(20%)─┐ │
│  │ Jackson.write(30%)         │  │ HikariCP(20%) │ │
│  └────────────────────────────┘  └───────────────┘ │
└──────────────────────────────────────────────────────┘
         ↑ ось X = % времени (не хронологический порядок!)
         ↑ ось Y = глубина стека
```

**Что искать:**
1. Широкая вершина показывает большой собственный вес кадра, если стек не обрезан.
2. Высокая узкая ветвь означает большую глубину при малом весе.
3. Широкий `ObjectMapper.writeValue` может отражать объём данных. Для проверки пересоздания экземпляров найдите стеки конструкторов в профиле аллокаций.

**Типы flame graphs в async-profiler:**
```bash
# CPU flame graph (on-CPU – что реально выполнялось)
./asprof -e cpu -d 30 -f cpu.html <PID>

# Allocation flame graph (что выделяло память)
./asprof -e alloc -d 30 -f alloc.html <PID>

# Lock contention (что ждало мьютексов)
./asprof -e lock -d 30 -f lock.html <PID>

# Wall clock (on-CPU + off-CPU, видны блокировки IO)
./asprof -e wall -d 30 -f wall.html <PID>
```

**Учебный пример при 500 RPS и p99 в две секунды**

```text
Wall-clock, выборки работников на пути processOrder
processOrder (100%)
  ├─ getConnectionFromPool (65%)
  │    └─ HikariPool.getConnection (65%)
  └─ остальная работа (35%)
```

Сверьте число ожидающих, длительность выдачи и удержания соединения, тайм-ауты и загрузку базы. Доля выборок на пути получения соединения не равна доле p99. Если долго выполняется SQL, увеличение пула может усилить перегрузку. Если виден `park`, по вызывающим кадрам отличите ожидание соединения от простоя свободного работника.

---

## Q35. Async Profiler vs JFR – когда что выбирать, отличия

При расследовании всплеска p99 возьмите временную шкалу JFR. Если медленные запросы совпали с компиляцией, сравните прогретые реплики. Если CPU вырос на переходе в JNI, откройте смешанные стеки async-profiler и проверьте доступность символов.

У JFR есть разные механизмы выборки. [JEP 509](https://openjdk.org/jeps/509) описывает экспериментальное CPU-time профилирование в JDK 25 на Linux. Не переносите его свойства на обычное событие `jdk.ExecutionSample`. Проверьте набор событий и настройки именно установленной JVM.
```bash
# JFR – запуск
java -XX:StartFlightRecording=duration=60s,filename=profile.jfr,settings=profile MyApp

# async-profiler – запуск
./asprof -e cpu -d 60 -f profile.html <PID>         # CPU
./asprof -e alloc -d 60 -f alloc.html <PID>          # Allocation
./asprof -e wall -d 60 -f wall.html <PID>            # Wall clock (on+off CPU)
```

Перед сравнением убедитесь, что в обоих отчётах совпадают единицы, фильтры потоков, период прогрева и нагрузка. Записи в формате JFR могут быть получены разными сборщиками.

---

## Q36. Profiling в production – low-overhead инструменты

Определите допустимые изменения p99, CPU и частоты ошибок для своего сервиса. На контрольной и экспериментальной репликах сравните одинаковый трафик. Измерьте также скорость роста записи и стоимость выгрузки.

**Инструменты low-overhead profiling:**

**1. JFR (Continuous Recording):**
```bash
# Хранить до часа с дополнительным ограничением по размеру
java -XX:StartFlightRecording=name=continuous,settings=default,disk=true,maxage=1h,maxsize=500m MyApp

# Скачать дамп по требованию (без остановки)
jcmd <PID> JFR.dump name=continuous filename=/tmp/dump.jfr
```

**2. async-profiler с низким rate:**
```bash
# Интервал 10 мс, длительность 30 секунд
./asprof -e cpu -i 10ms -d 30 -f cpu.html <PID>
```

**3. Datadog и Pyroscope**

Для подключённого Java-агента Datadog можно задать `DD_PROFILING_ENABLED=true`. Для Pyroscope см. Q25. Перед расширением на весь сервис проверьте поступление записей и их метки.

**4. Сопоставление с Micrometer**

Сравните таймер запросов и паузы из метрик JVM с событиями `jdk.GCPhasePause` в том же интервале. Не добавляйте стеки и идентификаторы запросов в метки метрик. Если требуется программное чтение событий, используйте `jdk.jfr.consumer.RecordingStream`.

Избегайте частого вызова jstack в цикле и инструментирования каждого метода. Для снятия heap dump заранее оцените паузу и свободное место.

---

## Q37. Heap Dump анализ – MAT, VisualVM, утечки памяти

HPROF содержит граф объектов Java-кучи. В VisualVM можно посмотреть экземпляры и их ссылки, в MAT удобно исследовать удерживаемые поддеревья. Рост RSS при стабильной куче требует отдельных данных о нативной памяти.

**Как получить heap dump:**
```bash
# 1. Автоматически при OutOfMemoryError
java -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/tmp/heapdump.hprof MyApp

# 2. По требованию, возможна долгая остановка обработки
jcmd <PID> GC.heap_dump /tmp/heapdump.hprof
jmap -dump:format=b,file=/tmp/heapdump.hprof <PID>  # устаревший способ

# Для поиска долгоживущих объектов JFR даёт отдельные выборки OldObjectSample. Это не HPROF.
```

**Eclipse MAT (Memory Analyzer Tool) – основные операции:**

```
1. Open heap dump → MAT строит Object Graph
2. Leak Suspects Report → автоматически находит подозрительные accumulation points
3. Dominator Tree → объекты, удерживающие больше всего памяти
4. OQL (Object Query Language):
   SELECT * FROM java.util.HashMap h WHERE h.size > 10000
5. Retained Heap → сколько памяти освободится, если удалить объект
```

**Типичные утечки и как выглядят в MAT:**

```
Утечка 1: Static Map без ограничения размера
Dominator Tree: HashMap → удерживает 800MB → ключи – никогда не очищаемые Session ID

Утечка 2: ThreadLocal без remove()
Живой поток → ThreadLocalMap → Entry → value. Даже при очищенном слабом ключе значение может оставаться до очистки записи.

Утечка 3: Listeners/Callbacks не отписаны
OutgoingReferences: EventBus → List<Listener> → 10k объектов → все живые
```

**Практический checklist** (порядок не случаен – от «что весит» к «почему не собирается»):
1. Открыть Dominator Tree → найти топ-10 по Retained Heap (кто держит больше всего).
2. Для подозреваемого посмотреть Path to GC Roots – почему объект не собирается GC.
3. Запустить Leak Suspects Report для автоматических подсказок.
4. Оценить долю дубликатов строк и проверить, какие структуры их удерживают.

---

## Q38. Thread Dump анализ – deadlock detection, jstack

Для поиска взаимной блокировки платформенных потоков сопоставьте идентификаторы ожидаемых и захваченных мониторов в одном снимке. Диагностика JVM умеет распознавать ряд таких циклов. Отсутствие сообщения не исключает логическую зависимость задач, ожидание ресурсов или цикл с виртуальными потоками.

**Как получить:**
```bash
# jstack – классический способ
jstack <PID> > thread_dump.txt
jstack -l <PID>  # с блокировками (-l = long listing)

# jcmd – современный способ
jcmd <PID> Thread.print > thread_dump.txt

# kill -3 (SIGQUIT) – дамп в stdout приложения
kill -3 <PID>

# Снимок с виртуальными потоками, JDK 21+
jcmd <PID> Thread.dump_to_file -format=json /tmp/threads.json
```

**Состояния потоков:**
```
RUNNABLE      – выполняется или ожидает CPU
BLOCKED       – ждёт монитора (synchronized)
WAITING       – Object.wait(), LockSupport.park() без таймаута
TIMED_WAITING – Thread.sleep(), wait(timeout), park(timeout)
```

**Обнаружение deadlock:**
```
"Thread-1" waiting to lock <0x000...> held by "Thread-2"
"Thread-2" waiting to lock <0x000...> held by "Thread-1"
← jstack автоматически выводит "Found 1 deadlock"
```

**Анализ thread dump – паттерны:**
```
# Много потоков в состоянии BLOCKED на одном мониторе
→ Contention: один поток держит synchronized слишком долго

# Все потоки в WAITING на HikariPool
"at com.zaxxer.hikari.pool.HikariPool.getConnection(HikariPool.java:213)"
→ Сверить очередь, активные соединения и длительность транзакций.

# Потоки в TIMED_WAITING на sleep()
→ Проверить интервал опроса и задержку пробуждения. Сам sleep освобождает CPU.

# Много потоков RUNNABLE, высокое CPU
→ CPU-intensive работа или tight loop без park/sleep
```

Сгруппируйте одинаковые стеки локально в IntelliJ IDEA или VisualVM. Проверьте владельцев и динамику по нескольким снимкам.

---

## Q39. CPU-профилирование: чем отличаются sampling и instrumentation?

Сравним две задачи. Для оценки доли CPU у сериализации нужны выборки исполняемых стеков. Для подсчёта обращений к сериализатору нужен счётчик на границе вызова. В первом случае влияет частота выборки и качество раскрутки стека, во втором стоимость растёт с числом срабатываний.

```bash
# Интервал выборки CPU 10 мс
./asprof -e cpu -i 10ms -d 30 -f cpu.html <PID>

# JFR – sampling CPU
java -XX:StartFlightRecording=duration=30s,settings=profile,filename=cpu.jfr MyApp
# Посмотрите фактические настройки событий в profile.jfc.
```

Пример отдельного эксперимента JMH для сравнения сериализаторов. Поля `objectMapper` и `payload` подготовлены в состоянии бенчмарка. Он измеряет операцию на тестовых данных и не подсчитывает её вызовы в работающем сервисе.

```java
@Benchmark
@BenchmarkMode(Mode.AverageTime)
@Warmup(iterations = 5)
@Measurement(iterations = 10)
public void benchmarkJsonSerialization(Blackhole bh) throws Exception {
    bh.consume(objectMapper.writeValueAsString(payload));
}
// JMH – Java Microbenchmark Harness – правильный способ измерять
```

**Когда что:**
| Ситуация | Инструмент |
|---|---|
| Production CPU hotspot | async-profiler sampling |
| Число входов в метод | Счётчик без выборки |
| Регрессия между версиями | JMH benchmark |
| Нативный код + Java | async-profiler + perf_events |

---

## Q40. Профилирование аллокаций: что такое TLAB и allocation rate?

TLAB (Thread-Local Allocation Buffer) представляет собой участок кучи, выделенный потоку для быстрых аллокаций сдвигом указателя. При нехватке места JVM может выдать новый буфер либо разместить объект вне TLAB. В `ObjectAllocationInNewTLAB` различайте размер выданного буфера и размер конкретного объекта.

Allocation rate в байтах в секунду оценивают по изменению счётчика выделенных байтов за интервал. Для выборки `jdk.ObjectAllocationSample` суммируйте веса по стекам. Число записей не равно числу объектов.

**Как профилировать allocation:**

```bash
# Выборочный профиль аллокаций
./asprof -e alloc -d 30 -f alloc.html <PID>
# Показывает: какие методы аллоцируют больше всего байт

# JFR – allocation sampling
java -XX:StartFlightRecording=duration=30s,settings=profile,filename=alloc.jfr MyApp
jfr summary alloc.jfr
```

**Интерпретация allocation flame graph:**
```
processOrder (100% allocation)
├── JsonSerializer.serialize (60%)
│   └── String.format (40% от общего веса)
├── Hibernate.buildQuery (30%)
└── Прочее (10%)
```

**Типичные проблемы и решения:**
```java
// ПРОБЛЕМА: String.format в hot path → много String objects
log.debug("Order {}", String.format("(%d, %s)", id, name));
// Параметризованный вызов откладывает форматирование до проверки уровня
log.debug("Order ({}, {})", id, name);

// Если копия не нужна и данные стабильны, можно обойти исходные элементы
for (Order order : orders) {
    for (Item item : order.getItems()) {
        process(item);
    }
}
```

Например, при 500 МБ/с и 1 000 запросов/с на запрос в среднем приходится 500 КБ, включая фоновую работу. Сравните с базовым периодом при таком же составе нагрузки и проверьте паузы GC.

---

## Q41. Профилирование запросов к БД: slow query log и EXPLAIN

Профилирование БД-запросов идёт в два этапа: сначала находим «кто медленный» (slow query log и `pg_stat_statements`), затем разбираем «почему медленный» (`EXPLAIN ANALYZE`). Лезть в `EXPLAIN` до того, как нашли проблемный запрос, – пустая трата времени.

**1. Найти медленные запросы – slow query log в PostgreSQL:**
В [конфигурации PostgreSQL](https://www.postgresql.org/docs/current/runtime-config-logging.html) параметр `log_min_duration_statement = 100` включает журналирование завершённых операторов длительностью от 100 мс. Учитывайте конфиденциальность SQL и объём журнала. Если `pg_stat_statements` уже настроен, сравните среднее и суммарное время за период наблюдения.

```sql
SELECT query,
       calls,
       round(total_exec_time::numeric / calls, 2) AS avg_ms,
       round(total_exec_time::numeric, 2) AS total_ms,
       rows::numeric / calls AS avg_rows
FROM pg_stat_statements
ORDER BY avg_ms DESC
LIMIT 20;
```

**2. Понять причину – `EXPLAIN ANALYZE`:**
[EXPLAIN ANALYZE](https://www.postgresql.org/docs/current/using-explain.html) выполняет запрос. Используйте изолированный стенд с репрезентативными данными. Для оценки плана без выполнения опустите ANALYZE.

```sql
EXPLAIN (ANALYZE, BUFFERS, FORMAT TEXT)
SELECT o.*, c.name
FROM orders o
JOIN customers c ON c.id = o.customer_id
WHERE o.status = 'PENDING' AND o.created_at > now() - interval '1 day';

-- Что искать:
-- Seq Scan может быть выгоден при чтении большой части таблицы.
-- Для Nested Loop проверьте число повторений внутреннего узла.
-- Сравните оценку rows с actual rows на один проход и учтите loops.
-- shared read может обслужить кеш ОС.
-- cost задан в единицах планировщика, actual time указан в миллисекундах.
```

**Индексы – быстрый checklist:**
```sql
-- Частые последовательные сканирования за период статистики
SELECT relname, seq_scan, idx_scan,
       round(100.0 * idx_scan / NULLIF(seq_scan + idx_scan, 0), 1) AS idx_pct
FROM pg_stat_user_tables
WHERE seq_scan > 100
ORDER BY seq_scan DESC;

-- Найти неиспользуемые индексы
SELECT indexrelname, idx_scan
FROM pg_stat_user_indexes
WHERE idx_scan = 0 AND indexrelname NOT LIKE 'pg_%';
```

**Spring и Hibernate 6+ на тестовых данных.** Значения параметров могут содержать персональные данные.
```yaml
# application.yml
spring.jpa.show-sql: false  # в production не включать!
logging.level.org.hibernate.SQL: DEBUG       # SQL
logging.level.org.hibernate.orm.jdbc.bind: TRACE  # параметры

# p6spy – профилирование с временем выполнения
# datasource-proxy – для детальных метрик
```

---

## Q42. Profiling реактивных приложений – особенности Project Reactor

Главная проблема профилирования реактивных приложений: классические инструменты привязаны к потоку, а в реактивной модели один поток (обычно по одному на CPU) обслуживает множество запросов, перескакивая между ними. Поэтому thread dump и CPU-профиль «по потокам» не отвечают на вопрос «к какому запросу относится этот стек».

**Проблемы стандартного profiling:**
```
Thread-1 (reactor-http-nio-1): RUNNABLE
  processOrder → flatMap → map → ...
← Непонятно, к какому запросу принадлежит стектрейс!
```

**Reactor Debugger Agent:**
```java
// Вариант 1. Инструментация классов до запуска приложения
ReactorDebugAgent.init();

// Вариант 2. Глобальный сбор стеков при сборке цепочек, обычно дороже
Hooks.onOperatorDebug();
```

**Reactor Context для трассировки:**
```java
// Значение доступно через ContextView внутри подписки
Mono<String> currentId = Mono.deferContextual(ctx -> Mono.just(ctx.get("traceId")));
currentId.contextWrite(Context.of("traceId", traceId)).subscribe(this::logTraceId);
```

**Checkpoint – найти "где в цепочке проблема":**
```java
orderFlux
    .map(this::enrich)
    .checkpoint("after-enrich")   // имя появится в stacktrace при ошибке
    .flatMap(this::persist)
    .checkpoint("after-persist")
    .subscribe();
```

**async-profiler + wall clock для реактивных приложений:**
```bash
# Wall clock профиль – видит on-CPU И off-CPU (ожидание I/O)
./asprof -e wall -d 30 -f wall.html <PID>
# Время асинхронного запроса к БД измеряйте отдельным span.
```

**Метрики для реактивных приложений:**
```java
// reactor-core-micrometer и настроенный MeterRegistry
orderFlux.name("orders").tap(Micrometer.metrics(registry)).subscribe();
```

[Метрики Reactor](https://projectreactor.io/docs/core/release/reference/metrics.html) отражают жизненный цикл подписки. Для трассировки подключите Observation с обработчиком трасс и экспортом. Запись произвольной строки в Context не создаёт span. Изучите задержки внешних вызовов, очередь event loop и стеки блокирующих операций. [Checkpoint и агент отладки](https://projectreactor.io/docs/core/release/reference/debugging.html) помогают восстановить место сборки цепочки при ошибке.

---

## See also

- [JVM Performance Tuning](jvm-performance-tuning-interview.md) – настройка JVM-параметров
- [Memory Management](memory-management-interview.md) – управление памятью и GC
- [JVM Fundamentals](../jvm/jvm-interview.md) – основы JVM
- [Метрики и трассировка](../monitoring/metrics-tracing-interview.md) – Prometheus, distributed tracing
- [Observability](../monitoring/observability-interview.md) – наблюдаемость систем
- [Kubernetes](../devops/kubernetes-interview.md) – оркестрация контейнеров
- [Caching Performance](caching-performance-interview.md) – стратегии кеширования
- [Database Performance](database-performance-interview.md) – оптимизация БД-запросов
- [Network Performance](network-performance-interview.md) – сетевая производительность
- [Performance Testing](performance-testing-interview.md) – нагрузочное тестирование
