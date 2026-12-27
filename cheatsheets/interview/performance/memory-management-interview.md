---
title: "Вопросы на собеседовании: Управление памятью"
description: "Практичные вопросы и ответы по memory management в Java: модель памяти JVM, GC roots, утечки, Reference API, off-heap, memory-mapped files, object sizing, memory barriers, false sharing, NUMA."
tags:
  - interview
  - performance
  - memory-management-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Memory Management"
  - "Memory Management interview"
  - "JVM память"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Управление памятью

Практичные вопросы и ответы по memory management для `Senior Java Developer`: модель памяти `JVM`, области heap/metaspace/stack/direct, `GC` roots и алгоритмы сборки, типы ссылок (`WeakReference`/`SoftReference`/`PhantomReference`), утечки памяти и их диагностика, off-heap и memory-mapped files, размер объектов, memory barriers, false sharing, `NUMA`, тюнинг и эксплуатация в production.

## Полезные ссылки

### Официальная документация

- [JVM Spec · Run-Time Data Areas](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5) · описание всех областей памяти JVM
- [Garbage Collection Tuning Guide (JDK 21)](https://docs.oracle.com/en/java/javase/21/gctuning/) · официальный гайд по настройке GC
- [Java Flight Recorder](https://docs.oracle.com/en/java/javase/21/jfapi/) · JFR API и документация
- [java.lang.ref package](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ref/package-summary.html) · Reference API
- [JEP 454: Foreign Function & Memory API](https://openjdk.org/jeps/454) · Panama Foreign Memory
- [JEP 376: ZGC Concurrent Thread-Stack Processing](https://openjdk.org/jeps/376) · ZGC internals

### Baeldung

- [JVM Memory Model](https://www.baeldung.com/java-stack-heap) · heap vs stack
- [Weak, Soft, and Phantom References](https://www.baeldung.com/java-weak-reference) · типы ссылок
- [Memory Leaks in Java](https://www.baeldung.com/java-memory-leaks) · причины и диагностика утечек
- [Java Object Memory Layout](https://www.baeldung.com/java-memory-layout) · структура объектов в памяти
- [Off-Heap Memory in Java](https://www.baeldung.com/java-off-heap-memory) · direct и mapped буферы
- [False Sharing in Java](https://www.baeldung.com/java-false-sharing-contended) · `@Contended` и padding

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Модель памяти JVM**
- [Q1. (!) Как устроена память JVM? Какие основные области существуют?](#q1--как-устроена-память-jvm-какие-основные-области-существуют)
- [Q2. (!) Чем `heap` отличается от `stack` и когда какая область используется?](#q2--чем-heap-отличается-от-stack-и-когда-какая-область-используется)
- [Q3. Что такое `Metaspace` и чем он отличается от старого `PermGen`?](#q3-что-такое-metaspace-и-чем-он-отличается-от-старого-permgen)
- [Q4. Что такое `Direct Memory` и как ей управлять?](#q4-что-такое-direct-memory-и-как-ей-управлять)
- [Q5. Как устроен `Thread Stack` и что влияет на его размер?](#q5-как-устроен-thread-stack-и-что-влияет-на-его-размер)

**Generational GC и алгоритмы сборки**
- [Q6. (!) Как объяснить generational hypothesis и зачем heap делят на поколения?](#q6--как-объяснить-generational-hypothesis-и-зачем-heap-делят-на-поколения)
- [Q7. (!) Что такое GC roots и как сборщик определяет, какие объекты живы?](#q7--что-такое-gc-roots-и-как-сборщик-определяет-какие-объекты-живы)
- [Q8. (!) Как выбрать GC под требования latency/throughput?](#q8--как-выбрать-gc-под-требования-latencythroughput)
- [Q9. Как работает `G1 GC` и что такое mixed collections?](#q9-как-работает-g1-gc-и-что-такое-mixed-collections)
- [Q10. Как работает `ZGC` и почему он обеспечивает паузы менее 1 мс?](#q10-как-работает-zgc-и-почему-он-обеспечивает-паузы-менее-1-мс)
- [Q11. Что такое `safepoint` и почему он важен для latency?](#q11-что-такое-safepoint-и-почему-он-важен-для-latency)

**Reference API: `WeakReference`, `SoftReference`, `PhantomReference`**
- [Q12. (!) Какие типы ссылок существуют в Java и чем они отличаются?](#q12--какие-типы-ссылок-существуют-в-java-и-чем-они-отличаются)
- [Q13. Как использовать `WeakReference` и `WeakHashMap` для кэширования?](#q13-как-использовать-weakreference-и-weakhashmap-для-кэширования)
- [Q14. Как работает `SoftReference` и когда GC её очищает?](#q14-как-работает-softreference-и-когда-gc-её-очищает)
- [Q15. Зачем нужен `PhantomReference` и как он связан с `Cleaner`?](#q15-зачем-нужен-phantomreference-и-как-он-связан-с-cleaner)

**Утечки памяти: причины и диагностика**
- [Q16. (!) Как выявлять memory leak системно?](#q16--как-выявлять-memory-leak-системно)
- [Q17. (!) Какие самые частые причины утечек памяти в Java?](#q17--какие-самые-частые-причины-утечек-памяти-в-java)
- [Q18. Как анализировать heap dump с помощью Eclipse MAT?](#q18-как-анализировать-heap-dump-с-помощью-eclipse-mat)
- [Q19. Как управлять `Metaspace` и предотвращать classloader leaks?](#q19-как-управлять-metaspace-и-предотвращать-classloader-leaks)

**Off-heap память и Memory-Mapped Files**
- [Q20. (!) Когда полезен off-heap и в чем риски?](#q20--когда-полезен-off-heap-и-в-чем-риски)
- [Q21. Как работают memory-mapped files (`MappedByteBuffer`)?](#q21-как-работают-memory-mapped-files-mappedbytebuffer)
- [Q22. Что даёт Panama Foreign Memory API по сравнению с `Unsafe`?](#q22-что-даёт-panama-foreign-memory-api-по-сравнению-с-unsafe)

**Размер объектов и layout в памяти**
- [Q23. (!) Как устроен объект в памяти JVM (object header, alignment)?](#q23--как-устроен-объект-в-памяти-jvm-object-header-alignment)
- [Q24. Как измерить реальный размер объекта в Java?](#q24-как-измерить-реальный-размер-объекта-в-java)
- [Q25. Что такое Compressed Oops и как они экономят память?](#q25-что-такое-compressed-oops-и-как-они-экономят-память)

**Memory Barriers и False Sharing**
- [Q26. (!) Что такое memory barrier и зачем он нужен?](#q26--что-такое-memory-barrier-и-зачем-он-нужен)
- [Q27. (!) Что такое false sharing и как с ним бороться?](#q27--что-такое-false-sharing-и-как-с-ним-бороться)
- [Q28. Что такое NUMA и как JVM работает с NUMA-архитектурой?](#q28-что-такое-numa-и-как-jvm-работает-с-numa-архитектурой)

**Оптимизация allocation и promotion**
- [Q29. Что такое `allocation rate` и как на него влиять?](#q29-что-такое-allocation-rate-и-как-на-него-влиять)
- [Q30. Что такое `promotion rate` и почему он часто ломает p99?](#q30-что-такое-promotion-rate-и-почему-он-часто-ломает-p99)
- [Q31. Когда имеет смысл `String Deduplication`?](#q31-когда-имеет-смысл-string-deduplication)
- [Q32. Что такое Escape Analysis и Scalar Replacement?](#q32-что-такое-escape-analysis-и-scalar-replacement)

**Инструменты и GC-логи**
- [Q33. Какие инструменты выбрать для анализа памяти в dev и production?](#q33-какие-инструменты-выбрать-для-анализа-памяти-в-dev-и-production)
- [Q34. Как читать GC-логи и не делать ложных выводов?](#q34-как-читать-gc-логи-и-не-делать-ложных-выводов)

**Production-практика**
- [Q35. (!) Какие метрики памяти обязательны на дашборде?](#q35--какие-метрики-памяти-обязательны-на-дашборде)
- [Q36. Как строить алерты по памяти без шума?](#q36-как-строить-алерты-по-памяти-без-шума)
- [Q37. Какие anti-patterns memory tuning встречаются чаще всего?](#q37-какие-anti-patterns-memory-tuning-встречаются-чаще-всего)
- [Q38. Как память JVM взаимодействует с container limits в Docker/K8s?](#q38-как-память-jvm-взаимодействует-с-container-limits-в-dockerk8s)
- [Q39. Как отвечать на memory-вопросы на senior-раунде?](#q39-как-отвечать-на-memory-вопросы-на-senior-раунде)

---

## Q1. (!) Как устроена память JVM? Какие основные области существуют?

```text
HotSpot JDK 21, Linux, G1, платформенные потоки. После прогрева
занятый heap стабилен. Процесс загружает классы, компилирует
горячие методы, создаёт потоки и выделяет буферы ByteBuffer.allocateDirect по 1 МиБ.
Как распределить эти затраты и объяснить рост RSS при ровном heap?
```

В спецификации JVM heap и область методов общие, а стек JVM принадлежит потоку. В HotSpot метаданные классов хранятся преимущественно в нативном Metaspace. Зеркала `java.lang.Class` и объекты, на которые ссылаются статические поля, находятся в heap. [JVMS §2.5](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5)

```mermaid
flowchart TD
    P["HotSpot JDK 21, Linux, G1"]
    P --> A["Объекты приложения"]
    P --> B["Метаданные классов и машинный код"]
    P --> C["Платформенные потоки"]
    P --> D["ByteBuffer.allocateDirect"]
```

| Область | Что учитываем | Настройка или наблюдение |
|---|---|---|
| Heap | Объекты, массивы, Java-обёртки буферов | `-Xms`, `-Xmx`, heap pools |
| Metaspace | Нативные метаданные классов и загрузчиков | `-XX:MaxMetaspaceSize`, pool Metaspace |
| Стеки | Фреймы платформенных потоков | `-Xss`, число потоков, NMT Thread |
| Direct buffers | Память выделенных NIO-буферов | `-XX:MaxDirectMemorySize`, pool direct |
| Code cache и структуры JVM | JIT-код, структуры GC, служебные аллокации | CodeHeap pools, NMT по категориям |

RSS показывает резидентные страницы процесса. Зарезервированное адресное пространство, committed в NMT и RSS измеряют разные вещи. Рост RSS при ровном heap требует сверки direct и mapped pools, стека, метаданных, нативных аллокаций и отображений файлов. В контейнере дополнительно сверяют учёт cgroup.

## Q2. (!) Чем `heap` отличается от `stack` и когда какая область используется?

```text
HotSpot JDK 21. Платформенный поток выполняет Service.publish().
Поле экземпляра: private Object saved;
Тело метода: int id = 42; Object item = new int[] {id}; saved = item;
После возврата из метода сервис остаётся достижимым из GC root.
```

```java
final class Service {
    private Object saved;

    void publish() {
        int id = 42;
        Object item = new int[] {id};
        saved = item;
    }

    Object saved() { return saved; }
}
```

Фрейм метода содержит на уровне JVM локальные значения и операндный стек. При возврате фрейм заканчивает жизнь, а массив остаётся достижимым через `saved`. Ссылки могут находиться и в локальных переменных, и в полях объектов. Общий heap сам по себе не обеспечивает синхронизацию доступа.

После компиляции JIT локальные значения могут находиться в регистрах. Некоторые неубегающие объекты вообще не материализуются. Глубина рекурсии до `StackOverflowError` зависит от размера фреймов, платформы и режима исполнения. Фактор `-Xss × число платформенных потоков` даёт грубую оценку резервирования стеков. [JVMS §2.5–2.6](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5)

## Q3. Что такое `Metaspace` и чем он отличается от старого `PermGen`?

```text
Сравниваем Oracle HotSpot JDK 7 и HotSpot JDK 21. Сервис удерживает
новые defining class loaders и загруженные ими классы. Занятый
обычными объектами heap почти стабилен. Какие область и флаги проверить?
```

В HotSpot до JDK 8 часть данных классов хранилась в отдельном постоянном поколении PermGen с потолком `MaxPermSize`. JDK 8 убрал PermGen и перенёс метаданные в нативную память. При выгрузке загрузчика HotSpot может освобождать относящиеся к нему области метаданных. Elastic Metaspace в JDK 16 улучшил возврат неиспользованной памяти ОС. [JEP 122](https://openjdk.org/jeps/122), [JEP 387](https://openjdk.org/jeps/387)

```bash
java -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=256m -jar app.jar
```

В примере `MetaspaceSize` задаёт начальный порог GC по заполнению метаданных. `MaxMetaspaceSize` ограничивает их объём, его выбирают с запасом по измерениям загрузки и выгрузки классов. Без явного потолка действуют ограничения доступной нативной памяти. Лимит помогает сдержать расход, а исправление требует убрать удерживающие ссылки.

## Q4. Что такое `Direct Memory` и как ей управлять?

```text
HotSpot JDK 21, G1, -XX:MaxDirectMemorySize=4m. Программа хранит
два ByteBuffer.allocateDirect по 1 МиБ и один ByteBuffer.allocate
того же размера. Операций map нет. Где видны массивы, обёртки и буферы?
```

Обёртки обоих видов лежат в Java heap. У heap-буфера там же лежит массив байтов, а у выделенного direct-буфера за обёрткой есть нативная область. В JDK 21 HotSpot/OpenJDK очистка такой области связана с достижимостью обёртки и присоединённых к ней представлений. Потеря последней ссылки даёт возможность очистки, момент освобождения заранее неизвестен.

NIO старается передавать direct-буфер в нативное I/O без промежуточной копии из Java heap. Данные всё ещё могут копироваться на других слоях. JNI-код должен соблюдать время жизни области. При исчерпании лимита ёмкости direct-буферов новая аллокация может завершиться `OutOfMemoryError`. Флаг не задаёт потолок всей нативной памяти. [ByteBuffer JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/nio/ByteBuffer.html), [Bits в OpenJDK 21](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/nio/Bits.java)

```java
import java.lang.management.BufferPoolMXBean;
import java.lang.management.ManagementFactory;

class Pools {
    public static void main(String[] args) {
        ManagementFactory.getPlatformMXBeans(BufferPoolMXBean.class)
            .forEach(p -> System.out.printf("%s: used=%d capacity=%d%n",
                p.getName(), p.getMemoryUsed(), p.getTotalCapacity()));
    }
}
```

При двух удерживаемых буферах ёмкостью по 1 МиБ `direct.totalCapacity` вырастет на 2 МиБ. `memoryUsed` и `totalCapacity` могут отличаться из-за выравнивания и реализации. Ограничивайте размер и срок жизни пулов буферов. Если ресурсу нужен явный `close()`, используйте API с подходящим контрактом, например `Arena` из Q22.

## Q5. Как устроен `Thread Stack` и что влияет на его размер?

```text
64-bit HotSpot JDK 21, Linux, G1, -Xss1m. Есть 600 платформенных
потоков и 20 000 виртуальных. Отдельный рекурсивный вызов в одном
платформенном потоке переполняет стек. Оцените вклад стеков и причину ошибки.
```

Фрейм включает локальные переменные, операндный стек и служебные данные для исполнения метода. Фреймы вложенных вызовов накапливаются до возврата. Размер фрейма зависит от метода и режима исполнения. При переполнении допустимого стека одиночного потока возможен `StackOverflowError`.

Ориентир по резерву стеков 600 платформенных потоков равен 600 МиБ при 1 МиБ на поток, с поправками на реализацию, guard pages и другие потоки JVM. Реально затронутые страницы видны в RSS и могут занимать существенно меньше. Каждый виртуальный поток не резервирует отдельный нативный стек такого размера. При размонтировании фреймы HotSpot сохраняются в растущих по потребности stack chunks в heap. Платформенные потоки-носители используют собственные стеки. [JEP 444](https://openjdk.org/jeps/444)

## Q6. (!) Как объяснить generational hypothesis и зачем heap делят на поколения?

```text
HotSpot JDK 21, Parallel GC. В группе из 1000 одинаковых объектов
900 недостижимы к первой молодой сборке. Остальные ещё нужны.
У вас есть ссылки из старого поколения на часть молодых объектов.
Как использовать распределение времени жизни при сборке?
```

Слабая гипотеза поколений описывает типичную нагрузку: многие объекты становятся мусором вскоре после выделения. Выгодно часто собирать молодое поколение. Указатели из старого поколения отслеживаются отдельно, поэтому молодая сборка может учесть их без полного обхода старого поколения.

```mermaid
flowchart LR
    A["Parallel GC, JDK 21"] --> B["1000 объектов в Eden"]
    B --> C["900 недостижимы к молодой сборке"]
    B --> D["Остальные ещё нужны"]
    E["В старом поколении есть ссылки на часть молодых"] --> B
```

В Parallel GC выжившие объекты могут копироваться в Survivor и при последующих сборках переходить между survivor spaces. Возраст и доступное место в Survivor влияют на promotion. `MaxTenuringThreshold` задаёт верхнюю границу порога, фактический порог может быть ниже. Старое поколение собирается реже. Названия фаз, прямое размещение крупных объектов и участие старых областей зависят от сборщика. Mixed GC относится к G1 и разобран в Q9. Настройки и измерения разобраны в [JVM Performance Tuning](jvm-performance-tuning-interview.md). [GC Tuning Guide JDK 21](https://docs.oracle.com/en/java/javase/21/gctuning/)

## Q7. (!) Что такое GC roots и как сборщик определяет, какие объекты живы?

```text
HotSpot JDK 21. R обозначает GC root. В графе показаны все сильные
ссылки. C и D образуют цикл. R является единственным корнем.
Рассматриваем достижимость, без финализации и специальной обработки ссылок.
```

```mermaid
flowchart LR
    R["R: корень JVM"] --> A["A"]
    A --> B["B"]
    C["C"] --> D["D"]
    D --> C
```

Сборщик начинает обход с корней, известных JVM. Среди них могут быть живые ссылки во фреймах потоков и сильные JNI handles. Через живой класс можно дойти до его статического поля. Статическое поле класса выгружаемого загрузчика само по себе не становится глобальным корнем.

В этом графе A и B живы, а цикл C–D не удерживается. Простой mark-and-sweep помечает достижимое и освобождает остальное. Другие сборщики могут эвакуировать живые объекты или уплотнять области. Специальные ссылки обрабатываются по правилам Q12. Недостижимость делает сборку возможной, а `System.gc()` не задаёт момент освобождения.

## Q8. (!) Как выбрать GC под требования latency/throughput?

```text
HotSpot JDK 21, одинаковые 8 ГиБ heap, CPU и нагрузка на всех прогонах.
Требования: p99 запроса <= 50 мс, throughput >= 900 запросов/с.
Parallel: 84 мс, 1250/с. G1: 57 мс, 1050/с.
Generational ZGC: 43 мс, 980/с. Shenandoah: 46 мс, 870/с.
После прогрева запас по процессной памяти допустим у всех четырёх.
```

Условия выполняет Generational ZGC. Перед переходом стоит перепроверить результат на длительном прогоне с пиками аллокаций и CPU. В другом профиле нагрузки может выиграть другой сборщик. p99 запроса включает задержки приложения, очередей и внешних зависимостей, поэтому его измеряют отдельно от STW-пауз.

| Сборщик | Что сравнить на своём профиле |
|---|---|
| Parallel | Высокая пропускная способность при допустимых STW-паузах |
| G1 | Баланс throughput и управляемых пауз, цель паузы без гарантии |
| ZGC и Shenandoah | Короткие паузы за счёт конкурентной работы, запас CPU и памяти |
| Serial | Малый heap и ограниченные ресурсы, одна GC-нить |
| Epsilon | Изолированные эксперименты с конечным объёмом аллокаций, без освобождения объектов |

На JDK 21 generational mode включают `-XX:+UseZGC -XX:+ZGenerational`. Доступность Shenandoah проверяют в конкретной сборке. [GC Tuning Guide JDK 21](https://docs.oracle.com/en/java/javase/21/gctuning/), [JEP 439](https://openjdk.org/jeps/439)

## Q9. Как работает `G1 GC` и что такое mixed collections?

```text
HotSpot JDK 21, G1. Heap состоит из равных регионов. Concurrent
marking завершён. Есть регионы Eden и Survivor, несколько old-регионов
с малым количеством живых объектов и заполненные old-регионы.
Рассматриваем паузу с записью Pause Young (Mixed).
```

```mermaid
flowchart LR
    H["Регионы heap G1, JDK 21"] --> Y["Eden и Survivor"]
    H --> O1["Old: мало живых объектов"]
    H --> O2["Old: много живых объектов"]
```

Во время mixed collection G1 эвакуирует молодые регионы и выбранные старые регионы. Предпочтительны кандидаты, из которых можно освободить много памяти при разумной стоимости эвакуации с учётом цели паузы. Concurrent marking даёт данные о живых объектах. Adaptive IHOP оценивает, когда начать marking. `InitiatingHeapOccupancyPercent` задаёт исходную величину при адаптивном режиме, а не неизменный порог всего heap.

Если место заканчивается и G1 не успевает его освободить, возможна STW Full GC, параллельная начиная с JDK 10. В OpenJDK HotSpot 21.0.10 G1 считает humongous объект, чей полный размер с заголовком и выравниванием строго больше половины региона. Такой объект занимает один или несколько последовательных регионов старого поколения и может усилить фрагментацию. Размер региона и варианты его настройки сверяют с конкретным JDK. [G1 JDK 21](https://docs.oracle.com/en/java/javase/21/gctuning/garbage-first-g1-garbage-collector1.html), [JEP 307](https://openjdk.org/jeps/307), [HotSpot 21.0.10, is_humongous](https://github.com/openjdk/jdk21u/blob/jdk-21.0.10%2B7/src/hotspot/share/gc/g1/g1CollectedHeap.hpp#L1064-L1071)

Отдельный опыт. При регионе 1 МиБ, заголовке массива 16 байт и выравнивании 8 байт сравните два удерживаемых массива. У `byte[524272]` полный размер ровно 524 288 байт, у `byte[524273]` после округления 524 296 байт. Первый не относится к humongous, второй относится. На тихой фикстуре с `-XX:G1HeapRegionSize=1m -Xlog:gc+heap=info` можно сопоставить число `Humongous regions` после каждого выделения.

## Q10. Как работает `ZGC` и почему он обеспечивает паузы менее 1 мс?

```text
HotSpot JDK 24 запускается с -XX:+UseZGC. Сервис выделяет много
объектов. В логах есть короткие GC pauses, но p99 запросов временами
растёт и отмечены Allocation Stall. Что даёт алгоритм и чего он не обещает?
```

Цель ZGC: короткие STW-паузы, ориентир менее 1 мс. Длительность конкретной паузы и хвостовая задержка запроса не имеют такой гарантии. ZGC переносит основную работу по маркировке и перемещению объектов в конкурентные фазы. Colored pointers несут служебные биты, load barriers поддерживают корректное чтение при relocation. Generational ZGC использует также store barriers, в частности для отслеживания ссылок между поколениями.

На JDK 21 generational mode выбирали `-XX:+ZGenerational`, на 23 он стал режимом по умолчанию для ZGC, на 24 удалён non-generational mode. Когда приложению не хватает свободного места до окончания конкурентной работы, аллокация может ждать. Проверяют частоту stalls, CPU, объём живых данных и темп аллокаций. Фиксированного процента накладных расходов для всех нагрузок нет. [JEP 439](https://openjdk.org/jeps/439), [JEP 474](https://openjdk.org/jeps/474), [JEP 490](https://openjdk.org/jeps/490)

## Q11. Что такое `safepoint` и почему он важен для latency?

```text
HotSpot JDK 21.0.10, -Xlog:safepoint=info. Учебная строка одной VM-операции:
Reaching safepoint: 15000000 ns, Cleanup: 100000 ns,
At safepoint: 895000 ns, Leaving safepoint: 5000 ns, Total: 16000000 ns.
Какая часть остановки доминирует?
```

Глобальный safepoint позволяет JVM выполнить операцию при согласованном состоянии Java-потоков. Пример включает 15 мс на выход к safepoint, 0,1 мс на cleanup, 0,895 мс в фазе `At safepoint` и 0,005 мс на выход. Доминирует время достижения безопасного состояния. Одной строки недостаточно, чтобы назвать виновный поток или доказать, что потеря времени внутри GC.

В HotSpot поток в native может уже считаться безопасным, а возврат к Java синхронизируется с safepoint. Долгий JNI-вызов сам по себе не объясняет TTSP. Смотрят конкретную VM-операцию, JFR и таймлайн. Частота проверок в циклах зависит от кода и JIT. Флаг `GuaranteedSafepointInterval` не задаёт верхнюю границу TTSP. Формат разбивки зависит от обновления HotSpot: в 21.0.4 отдельного поля `Leaving safepoint` в этой строке нет. [Логирование safepoint в OpenJDK 21.0.10](https://github.com/openjdk/jdk21u/blob/jdk-21.0.10%2B7/src/hotspot/share/runtime/safepoint.cpp#L1067-L1081)

## Q12. (!) Какие типы ссылок существуют в Java и чем они отличаются?

```text
Java SE 21. У приложения есть обычная сильная ссылка на A,
SoftReference на B, WeakReference на C и PhantomReference на D
с ReferenceQueue. Других путей к объектам нет, обёртки ссылок
сохраняются. Сравните условия очистки, get() и уведомление.
```

```mermaid
flowchart LR
    S["Обычная ссылка"] --> A["A"]
    T["SoftReference"] -.-> B["B"]
    W["WeakReference"] -.-> C["C"]
    P["PhantomReference с очередью"] -.-> D["D"]
```

| Вид | Правило достижимости и наблюдение |
|---|---|
| Strong | Сильная достижимость сохраняет объект |
| Soft | GC выбирает момент очистки при потребности в памяти, после очистки `get()` возвращает `null` |
| Weak | При обнаружении слабой достижимости GC очищает слабые ссылки, `get()` возвращает `null` |
| Phantom | `get()` всегда возвращает `null`. GC может поставить очищенную ссылку в зарегистрированную очередь при обнаружении phantom reachability |

Обнаружение достижимости, очистка и появление записи в `ReferenceQueue` не образуют синхронного API. При чтении weak/soft ссылки сохраните результат одного `get()` в локальную переменную на время использования. [Reference API JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ref/package-summary.html)

## Q13. Как использовать `WeakReference` и `WeakHashMap` для кэширования?

```text
Java SE 21. WeakHashMap<Key, Value> остаётся сильно достижимой.
В карту помещён new Key("s-123"). У Value есть final Key owner,
указывающий на тот же экземпляр. Снаружи ссылку на Key убрали.
Достаточно ли этого, чтобы появилась возможность удалить запись?
```

Карта хранит значения сильными ссылками. Здесь значение через `owner` удерживает ключ, поэтому слабая ссылка на ключ не очищается. Если значение не ведёт обратно к ключу и других сильных или мягких путей нет, запись может исчезнуть после обработки ссылки GC и картой. Строковый литерал в качестве ключа может удерживаться живым классом и неудобен для такого кэша. Время жизни эффекта не выводится из одного `System.gc()`. [WeakHashMap JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/WeakHashMap.html)

У кэша на `Map<String, WeakReference<Metadata>>` обратная семантика: ключи и обёртки остаются сильными. Сами по себе очищенные weak values не убирают ключи. Для уборки используют `ReferenceQueue` и условное удаление соответствующей записи, либо готовый кэш с явным лимитом. `WeakHashMap` требует внешней синхронизации при совместном изменении. Caffeine с `weakKeys()` сравнивает ключи по identity, что важно при замене.

## Q14. Как работает `SoftReference` и когда GC её очищает?

```text
Java SE 21. SoftReference<byte[]> остаётся достижимой. Сильных
ссылок на массив нет. Каждая принятая запись должна оставаться
доступной до истечения 30 минут с момента приёма, независимо от GC.
Кэш вмещает до 10 000 записей. Новую запись разрешено отклонить,
если свободных мест нет.
```

`SoftReference` допускает очистку по решению GC, учитывающему потребность в памяти. Спецификация требует очистить ссылки на все softly reachable объекты перед тем, как VM бросит `OutOfMemoryError`. Из этого не получается срок жизни, точный порядок LRU или защита от исчерпания нативной памяти. `SoftRefLRUPolicyMSPerMB` относится к политике HotSpot и не является TTL. [SoftReference JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ref/SoftReference.html)

Для принятых записей нужны сильные ссылки и явный срок хранения. Правило приёма соблюдает предел вместимости без раннего вытеснения. Если 10 000 записей приняты в 12:00 и ещё живы в 12:01, следующую вставку отклоняют либо используют отдельно согласованное хранилище с той же гарантией. При автоматическом вытеснении по ёмкости TTL ограничивает срок сверху, а запись может исчезнуть раньше. В кэше с soft values очищенная ссылка может остаться в map. При конкурентном удалении после `ref.get() == null` используют `map.remove(key, ref)`, чтобы не удалить замену, которую успел положить другой поток. Размер ключей и обёрток учитывают отдельно.

## Q15. Зачем нужен `PhantomReference` и как он связан с `Cleaner`?

```text
Java SE 21. Отдельный State освобождает ресурс и не ссылается на
Resource. Конструктор сохраняет cleanable = CLEANER.register(this, state).
public void close() { cleanable.clean(); }
Сравните последовательное явное закрытие достижимого экземпляра
и потерю последней сильной ссылки на другой экземпляр без close().
```

`PhantomReference.get()` всегда возвращает `null`. Если ссылка зарегистрирована в `ReferenceQueue`, GC может поставить её в очередь при обнаружении phantom reachability. Наблюдатель должен сам удерживать объект `PhantomReference` до обработки. `Cleaner` использует этот механизм и выполняет действие после обнаружения либо по вызову `clean()`, максимум один раз. Срок фонового запуска и выполнение при выходе из JVM не гарантированы. [Cleaner JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ref/Cleaner.html)

```java
import java.lang.ref.Cleaner;
import java.util.concurrent.atomic.AtomicInteger;

final class Resource implements AutoCloseable {
    private static final Cleaner CLEANER = Cleaner.create();
    private final Cleaner.Cleanable cleanable;

    Resource(AtomicInteger releaseCount) {
        cleanable = CLEANER.register(this, new State(releaseCount));
    }

    private record State(AtomicInteger releaseCount) implements Runnable {
        public void run() { releaseCount.incrementAndGet(); }
    }

    public void close() { cleanable.clean(); }
}
```

У живого экземпляра первый явный вызов выполняет действие в вызывающем потоке до возврата. Счётчик имитирует освобождение. После двух последовательных вызовов `close()` у этого экземпляра он равен 1. Если другой экземпляр потерял последнюю сильную ссылку без закрытия, для его отдельного счётчика в заданный момент возможны 0 и 1. Интерфейс `AutoCloseable` сам по себе не определяет связь с `Cleaner`. Другой дизайн может освобождать ресурс напрямую в идемпотентном `close()` и разделять состояние с резервным действием. Для реального ресурса используют `try-with-resources`, а cleaner оставляют резервным путём. Внутренний объект, захвативший `this`, удерживал бы владельца. `finalize()` deprecated с JDK 9 и deprecated for removal с JDK 18. [JEP 421](https://openjdk.org/jeps/421)

## Q16. (!) Как выявлять memory leak системно?

```text
HotSpot JDK 21, G1. После прогрева при одинаковых нагрузке и числе
активных сессий снимки после сопоставимых циклов GC дают 420, 680 и
940 МиБ live heap. RSS растёт, direct pool и Metaspace стабильны.
Есть разрешение снять сравнимые heap dumps.
```

```mermaid
flowchart LR
    A["Снимок A, 420 МиБ"] --> B["Снимок B, 680 МиБ"]
    B --> C["Снимок C, 940 МиБ"]
    D["Та же нагрузка и число активных сессий"] --- B
```

Устойчивый рост живого heap делает удержание объектов рабочей гипотезой. Сравните снимки после прогрева и при одинаковой фазе работы. Сравнение histogram покажет, какие классы растут, dominator tree и paths to roots помогут найти владельца. Один полный дамп может показать аномальное удержание, а динамику подтверждают сравнимые наблюдения и знание ожидаемого времени жизни объектов.

JFR `OldObjectSample` даёт выборку старых объектов, опционально с путями к корням. Это материал для гипотезы. Полный HPROF получают через `jcmd <pid> GC.heap_dump <path>`. Команда может вызвать Full GC и создать большой чувствительный файл. Перед использованием проверяют паузу, свободное место, доступ и срок хранения. Флаги `HeapDumpOnOutOfMemoryError` и `HeapDumpPath` применяют по условиям эксплуатации. [jcmd JDK 21](https://docs.oracle.com/en/java/javase/21/docs/specs/man/jcmd.html)

## Q17. (!) Какие самые частые причины утечек памяти в Java?

```text
HotSpot JDK 21. Один поток из пула обслуживает запрос A, сохраняет
его контекст в ThreadLocal и завершает обработку исключением.
Затем тот же поток выполняет запрос B. Пул живёт до остановки сервиса.
```

`ThreadLocalMap` потока удерживает значения. Если их не убрать, данные запроса могут жить дольше него, а следующий запрос рискует увидеть старое значение. Ключи в `ThreadLocalMap` слабые, но удаление устаревшей записи не является немедленным следствием потери ключа.

```java
final class Context {
    private static final ThreadLocal<String> REQUEST = new ThreadLocal<>();

    static void handle(String requestId, Runnable work) {
        REQUEST.set(requestId);
        try {
            work.run();
        } finally {
            REQUEST.remove();
        }
    }
}
```

Также проверяют безразмерные коллекции, подписки без отписки и объекты старых class loaders. В дампе ищут сильный путь из долго живущего владельца. Для ThreadLocal начните с поиска кандидатов через OQL в Q18. Утечка файлового дескриптора или connection pool возможна без существенного роста live heap. Потоки и соединения закрывают по их контракту. Интернирование строк само по себе не гарантирует вечного удержания: проверяйте существующие сильные ссылки и стоимость string table. [ThreadLocal JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/ThreadLocal.html)

## Q18. Как анализировать heap dump с помощью Eclipse MAT?

```text
Heap dump HotSpot JDK 21. Все корни и сильные рёбра модели:
R1 → Cache, R2 → Stats, Cache → A, Cache → B, Stats → B.
Иных рёбер нет. Учитывайте размеры только Cache (64 байта),
массива A (80 МиБ) и массива B (40 МиБ).
Найдите shallow, reachable и retained size для Cache.
```

```mermaid
flowchart LR
    R1["GC root R1"] --> C["Cache"]
    R2["GC root R2"] --> S["Stats"]
    C --> A["A"]
    C --> B["B"]
    S --> B
```

Shallow size включает сам объект. В достижимом графе Cache есть оба массива. Из них в retained set попадёт только A: если убрать путь к Cache, B останется доступен по пути `R2 → Stats → B`. В указанном наборе shallow равен 64 байтам, reachable равен 120 МиБ + 64 байта, retained равен 80 МиБ + 64 байта. Если заменить только `R2 → Stats` на `Cache → Stats`, каждый путь к B пойдёт через Cache. Тогда retained вырастет до 120 МиБ + 64 байта в том же наборе. Доминатор X для Y лежит на каждом пути от корня к Y. Immediate dominator ближе всех к Y в этом отношении. Ребро dominator tree не обязательно соответствует Java-ссылке. [Eclipse MAT Dominator Tree](https://help.eclipse.org/latest/topic/org.eclipse.mat.ui.help/concepts/dominatortree.html)

Начните с histogram и Leak Suspects, затем проверьте retained heap в dominator tree и объясните удержание через Paths to GC Roots. Большой retained size сам по себе может отражать нормальный рабочий набор. Пример OQL для поиска крупных `HashMap` по полю экземпляра в HotSpot:

```sql
SELECT * FROM java.util.HashMap WHERE size > 10000
```

Для поиска записей ThreadLocal с ненулевым значением:

```sql
SELECT * FROM java.lang.ThreadLocal$ThreadLocalMap$Entry e WHERE e.value != null
```

Запрос даёт кандидатов. Для каждого проверьте поле `referent` слабой ссылки и сильный путь `Thread → threadLocals → table → Entry → value` через Paths to GC Roots. Сопоставьте время жизни значения с контрактом запроса. Ненулевое значение встречается и у нормальной записи. Поля OQL зависят от реализации класса в снимке. [Поля объектов в MAT OQL](https://help.eclipse.org/latest/topic/org.eclipse.mat.ui.help/reference/propertyaccessors.html) Heap dump не раскрывает содержимое нативных буферов.

## Q19. Как управлять `Metaspace` и предотвращать classloader leaks?

```text
HotSpot JDK 21, G1, выгрузка классов разрешена. После каждого
redeploy общий executor контейнера продолжает хранить listener,
созданный defining loader старого приложения. Metaspace растёт.
```

```mermaid
flowchart LR
    R["Долгоживущий executor"] --> L["Listener старого приложения"]
    L --> K["Класс listener"]
    K --> D["Defining loader старого приложения"]
```

Удержание экземпляра сохраняет его класс и загрузчик. Старые загрузчики помогают найти histogram по class loader и paths to roots. В таком кейсе отписывают listener, освобождают задачи и проверяют thread context class loader, `ThreadLocal`, драйверы и общие кэши. Живой загрузчик способен удерживать метаданные классов и их статический граф в heap. Метрики loaded/unloaded classes, pool Metaspace и `-Xlog:class+unload=info` показывают динамику. Падение used и возврат committed страниц могут происходить в разные моменты. [JLS §12.7](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.7), [JEP 387](https://openjdk.org/jeps/387)

## Q20. (!) Когда полезен off-heap и в чем риски?

```text
HotSpot JDK 21, G1. Сравниваем два дизайна: много долгоживущих
heap-объектов с полями либо плотный формат записей в ограниченном
off-heap буфере. Данные те же. Контейнер имеет жёсткий лимит памяти.
```

Off-heap подходит для I/O с direct-буферами, плотных хранилищ, mmap и native interop. Сборщик продолжает видеть Java-обёртки, но не обходит отдельные записи внутри области байтов. Плотное представление может снизить давление на heap и GC. Выигрыш проверяют под нагрузкой, включая копирование, кодирование и случайный доступ. При NIO channel write часть байтов может остаться в буфере, а отсутствие промежуточной копии из heap не означает end-to-end zero copy.

Бюджет памяти и способ освобождения задаются выбранным API. Для выделенного direct NIO это пул с ограничением и очистка по достижимости. В FFM `Arena.ofConfined()` позволяет закрыть область явно. В JDK 21 этот API требует включения preview на компиляции и запуске. В JDK 22 работает стандартный API из Q22. [Arena JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/foreign/Arena.html) Ручной вызов внутренних cleaner у NIO может оставить живые представления на освобождённую область.

Сопоставьте JVM buffer pool metrics, RSS и cgroup, а затем NMT на заранее включённом трекинге. NMT отражает категории JVM, покрытие нативных библиотек неполное. Heap dump может показать владельцев обёрток. [Native Memory Tracking JDK 21](https://docs.oracle.com/en/java/javase/21/vm/native-memory-tracking.html)

## Q21. Как работают memory-mapped files (`MappedByteBuffer`)?

```text
JDK 21, локальный файл размером 4 байта. FileChannel.map(READ_WRITE)
возвращает MappedByteBuffer. Канал закрыли, буфер остаётся сильно
достижимым. Файл не усекается. Можно ли читать буфер и когда исчезнет mapping?
```

Канал и отображение имеют разное время жизни. Закрытие канала не освобождает mapping. Доступ идёт через отображённые страницы, ядро может подгружать их по обращению и делать read-ahead. Объём отображения в виртуальной памяти не равен резидентному объёму.

```java
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

class MappedExample {
    public static void main(String[] args) throws Exception {
        Path path = Files.createTempFile("mapped-example", ".bin");
        Files.write(path, new byte[4]);
        MappedByteBuffer view;
        try (var channel = FileChannel.open(path, StandardOpenOption.READ,
                                                 StandardOpenOption.WRITE)) {
            view = channel.map(FileChannel.MapMode.READ_WRITE, 0, 4);
        }
        view.putInt(0, 42);
        System.out.println(view.getInt(0));
        view.force();
        try (var reader = FileChannel.open(path, StandardOpenOption.READ)) {
            var bytes = java.nio.ByteBuffer.allocate(4);
            while (bytes.hasRemaining()) {
                if (reader.read(bytes) < 0) throw new java.io.EOFException();
            }
            System.out.println(bytes.flip().getInt());
        }
    }
}
```

Пример дважды печатает `42`. Сначала читаем прежнее отображение после закрытия исходного канала. После `force()` читаем те же байты через новый канал. Чтение через новый канал показывает видимость байтов, а гарантию записи на локальное устройство задаёт контракт `force()`. Запускайте его в изолированном процессе и удаляйте временный файл после завершения процесса. `force()` для локального устройства записывает изменения отображения, но не снимает mapping. У `MappedByteBuffer` нет публичного `unmap()`, один вызов map с возвратом буфера ограничен `Integer.MAX_VALUE`. Если файл усечён, часть отображения может стать недоступной. Конкретный характер отказа зависит от JVM и ОС. В JDK 22 стандартный overload `FileChannel.map(..., Arena)` даёт управляемую область `MemorySegment`. [FileChannel JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/nio/channels/FileChannel.html), [FileChannel JDK 22](https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/nio/channels/FileChannel.html)

## Q22. Что даёт Panama Foreign Memory API по сравнению с `Unsafe`?

```text
OpenJDK 22, стандартный FFM API без --enable-preview. Один поток
создаёт Arena.ofConfined(), выделяет 4 выровненных байта и записывает
int 42 по смещению 0. Сравните чтение по смещениям 0 и 4 до
закрытия, и чтение по 0 после close().
```

```java
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

final class SegmentExample {
    public static void main(String[] args) {
        MemorySegment segment;
        try (var arena = Arena.ofConfined()) {
            segment = arena.allocate(ValueLayout.JAVA_INT);
            segment.set(ValueLayout.JAVA_INT, 0, 42);
            System.out.println(segment.get(ValueLayout.JAVA_INT, 0));
            try {
                segment.get(ValueLayout.JAVA_INT, 4);
                throw new AssertionError("Ожидался выход за границу");
            } catch (IndexOutOfBoundsException ex) {
                System.out.println(ex.getClass().getSimpleName());
            }
        }
        try {
            segment.get(ValueLayout.JAVA_INT, 0);
            throw new AssertionError("Область уже закрыта");
        } catch (IllegalStateException ex) {
            System.out.println(ex.getClass().getSimpleName());
        }
    }
}
```

Чтение до закрытия по 0 возвращает `42`, по 4 дало бы `IndexOutOfBoundsException`. После закрытия обычное чтение по 0 завершается `IllegalStateException`. Confined arena разрешает доступ только потоку-владельцу. Shared arena допускает несколько потоков, но не делает составные операции над данными атомарными. Auto arena освобождается недетерминированно, global arena живёт до конца процесса.

FFM стал окончательным в JDK 22 после инкубаций и preview. `MemorySegment` даёт границы и проверку срока жизни. `Linker` и `SymbolLookup` нужны при связывании с native функциями. Контракты чужого native-кода и restricted API требуют отдельной проверки, а обычное выделение в arena и доступ к байтам из примера её не требуют. [JEP 454](https://openjdk.org/jeps/454), [MemorySegment JDK 22](https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/lang/foreign/MemorySegment.html)

## Q23. (!) Как устроен объект в памяти JVM (object header, alignment)?

```text
64-bit HotSpot JDK 21, G1, UseCompressedOops и
UseCompressedClassPointers включены, ObjectAlignmentInBytes=8.
Mark word занимает 8 байт, Klass-указатель 4. Для массива есть
поле length на 4 байта. Сравните new Object() и new byte[1].
```

Обычный объект состоит из mark word, указателя на метаданные класса, полей и возможных зазоров выравнивания. Mark word содержит служебные данные, например состояние блокировки, возраст или identity hash в зависимости от состояния. У массивов есть длина и элементы. В заданном режиме shallow size пустого объекта равен 16 байтам (12 + 4 padding), массива `byte[1]` равен 24 (16 + 1 + 7 padding). Для `Integer` с полем `int` при этих условиях получается 16 байт. Boxing может переиспользовать объект, а JIT может устранить аллокацию.

HotSpot выбирает расположение полей с учётом наследования и alignment. Порядок полей в исходнике не задаёт физические смещения. Сжатие ссылок на объекты и сжатие указателей класса различаются. Compact Object Headers, экспериментальные в JDK 24 и продуктовая возможность в JDK 25, дают другой layout. [JEP 450](https://openjdk.org/jeps/450), [JEP 519](https://openjdk.org/jeps/519), [OpenJDK JOL](https://github.com/openjdk/jol)

## Q24. Как измерить реальный размер объекта в Java?

```text
64-bit HotSpot JDK 21. Все корни и сильные рёбра модели:
R1 → Owner1, R2 → Owner2, Owner1 → Array, Owner2 → Array.
Иных рёбер нет. Shallow каждого владельца равен 16 байтам,
общего массива Array равен 1040 байтам.
Чем измерить shallow, reachable и retained для Owner1 и какие числа получить?
```

```mermaid
flowchart LR
    R1["GC root R1"] --> O1["Owner1"]
    R2["GC root R2"] --> O2["Owner2"]
    O1 --> A["Array"]
    O2 --> A
```

`Instrumentation.getObjectSize(obj)` возвращает зависящую от JVM оценку shallow size. Нужен агент, который получает `Instrumentation` в `premain`, манифест с `Premain-Class` и запуск `-javaagent:size-agent.jar`. JOL показывает layout экземпляра через `ClassLayout.parseInstance(obj).toPrintable()`. `GraphLayout.parseInstance(obj).totalSize()` обходит достижимые объекты и включает общий массив.

Retained size в MAT считает память, которая стала бы недостижимой при удалении данного владельца. Из Owner1 достижимы сам Owner1 и Array, поэтому shallow и reachable равны 16 и 1056 байтам. Путь `R2 → Owner2 → Array` сохраняет массив после исключения Owner1 из корневого обхода, поэтому retained равен 16 байтам. Если заменить только `R2 → Owner2` на `Owner1 → Owner2`, граф из Owner1 будет включать обоих владельцев и массив, а обхода Owner1 не останется. Reachable и retained составят по 1072 байта. Параметры HotSpot и доступные JOL средства измерения влияют на точность. Ни одна из этих величин сама по себе не даёт RSS. [Instrumentation JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.instrument/java/lang/instrument/Instrumentation.html), [OpenJDK JOL](https://github.com/openjdk/jol)

## Q25. Что такое Compressed Oops и как они экономят память?

```text
64-bit HotSpot JDK 21, G1, обычные заголовки. Сравните массив
с миллионом элементов-ссылок на уже выделенные объекты.
В режиме A UseCompressedOops=true, в B false. Выравнивание
8 байт и режим сжатия Klass-указателей одинаковы.
```

Сжатая ссылка на объект в heap занимает 4 байта вместо 8. Только элементы массива занимают в A 4 000 000 байт, в B 8 000 000. Размер самих целей, заголовок массива и выравнивание считают отдельно. Для ненулевой закодированной ссылки HotSpot может восстанавливать адрес как `base + (narrow << shift)`. Есть и режим без сдвига для подходящего размещения heap.

При 8-байтовом выравнивании 32-битный индекс теоретически покрывает около 32 ГиБ, при другом alignment граница меняется. Реальное решение зависит от размещения и размера heap, сборщика и версии. Фактические режимы проверяют через `-XX:+PrintFlagsFinal` и `-Xlog:gc+heap+coops=debug`. Переход на более широкий oop способен увеличить live set, но сравнение 31 и 33 ГиБ требует измерения. [Java VM Performance Enhancements](https://docs.oracle.com/en/java/javase/21/vm/java-hotspot-virtual-machine-performance-enhancements.html)

## Q26. (!) Что такое memory barrier и зачем он нужен?

```text
Java SE 21. Изначально value=0 и ready=false. Единственный
писатель выполняет value = 42; ready = true. Поле ready volatile,
value обычное int. Читатель увидел ready == true и сразу читает value.
Других записей нет. Что гарантирует JMM?
```

```java
final class Message {
    private int value;
    private volatile boolean ready;

    void publish() {
        value = 42;
        ready = true;
    }

    int read() {
        return ready ? value : -1;
    }
}
```

Читатель в условии получает 42. Запись `ready` happens-before последующего чтения той же volatile переменной, а порядок внутри каждого потока замыкает цепочку от записи `value` до чтения. Аналогичную связь даёт выход из монитора и последующий вход в тот же монитор. VarHandle release/acquire задаёт соответствующий порядок, когда acquire видит значение от release. Отдельный fence без протокола передачи состояния не решает видимость.

JIT использует нужные ограничения на перестановку и аппаратные инструкции конкретной платформы. Volatile не делает `count++` атомарным. Другие примеры публикации есть в [Java Concurrency](../programming-languages/java/java-concurrency-interview.md). Для double-checked locking с обычными изменяемыми полями volatile-ссылка обеспечивает безопасную публикацию инициализированного экземпляра. [JLS §17.4.5](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html#jls-17.4.5), [VarHandle JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/invoke/VarHandle.html)

## Q27. (!) Что такое false sharing и как с ним бороться?

```text
На машине с линией кэша 64 байта потоки A и B закреплены на разных
ядрах. Каждый часто пишет только свой long. Измеренный адрес полей:
начало одной линии +8 и +16. Замков и общих счётчиков нет.
```

Независимые записи конкурируют за владение одной линией. Когерентность кэша работает с линиями, поэтому потоки могут постоянно передавать линию между ядрами. Это false sharing. Для проверки меняют размещение при тех же ядрах и нагрузке и сравнивают throughput. Полезны JMH и инструменты событий когерентности, например `perf c2c` на поддерживаемой Linux-платформе. Общий счётчик cache misses сам по себе причину не доказывает.

В HotSpot JDK 21 можно развести поля в разные группы `@jdk.internal.vm.annotation.Contended` с `-XX:-RestrictContended` и `--add-exports java.base/jdk.internal.vm.annotation=ALL-UNNAMED` для доступа к внутреннему пакету при компиляции и запуске. Это внутренний API. Ручной padding проверяют по фактическим смещениям, так как JVM выбирает layout. Если нужна агрегированная метрика под конкурентными обновлениями, рассмотрите `LongAdder`: он распределяет обновления, а `sum()` не является атомарным снимком при одновременной записи. [JEP 142](https://openjdk.org/jeps/142), [LongAdder JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/atomic/LongAdder.html)

## Q28. Что такое NUMA и как JVM работает с NUMA-архитектурой?

```text
Linux, HotSpot JDK 21, G1, -XX:+UseNUMA. ОС предоставляет два
NUMA-узла. Поток выделял молодые объекты на узле 0, затем ОС
перенесла его на узел 1. Страницы остались на узле 0.
```

Доступ на узле 1 к страницам на узле 0 становится удалённым. Локальность зависит от размещения страниц и потока, а стоимость различается на разных машинах. G1 с JDK 14 умеет предпочитать локальные регионы при размещении молодых объектов на Linux. Это не означает, что все выжившие объекты и потоки останутся на одном узле. У Parallel GC и ZGC свои политики и ограничения. [JEP 345](https://openjdk.org/jeps/345), [OpenJDK ZGC](https://wiki.openjdk.org/display/zgc/Main)

Сначала сверяют предоставленные процессу CPU и memory nodes, например через `numactl --hardware` и `numastat -p <pid>` на Linux. Затем сравнивают одинаковые прогоны с разными политиками размещения. Привязка к одному узлу может уменьшить удалённые обращения и одновременно ограничить CPU и доступную память.

## Q29. Что такое `allocation rate` и как на него влиять?

```text
HotSpot JDK 21, G1. За 5 с приложение выделило 600 МиБ новых
heap-объектов. Занятый heap между двумя наблюдениями вырос
на 20 МиБ, так как часть объектов была собрана. Один запрос выполняет
конкатенацию в цикле из 1000 элементов.
```

Скорость аллокации равна 120 МиБ/с. Разница heap usage включает освобождение и не даёт этот показатель напрямую. Увеличение темпа аллокаций способно ускорить заполнение Eden даже при стабильном live set. В JFR JDK 21 `jdk.ObjectAllocationSample` даёт взвешенную выборку для поиска горячих мест. `ObjectAllocationInNewTLAB` сообщает о выделении, вызвавшем выдачу TLAB, а `ObjectAllocationOutsideTLAB` о выделениях вне TLAB. Простая сумма размеров объектов этих двух событий не покрывает все аллокации внутри TLAB. [Конфигурация и метаданные JFR OpenJDK 21](https://github.com/openjdk/jdk21u/blob/master/src/hotspot/share/jfr/metadata/metadata.xml)

Строить результат в одном `StringBuilder` обычно дешевле, чем на каждой итерации копировать накопленную строку. Пример для списка строк:

```java
static String lines(java.util.List<String> values) {
    var out = new StringBuilder();
    for (String value : values) out.append(value).append('\n');
    return out.toString();
}
```

`lines(List.of("a", "b"))` возвращает `"a\nb\n"`. Builder всё равно может менять внутренний массив и выделяет строку результата. Прежде чем заменять Stream, boxing или копирование, подтвердите горячее место профилем. Пул и ThreadLocal-буфер способны снизить аллокации ценой удерживаемой памяти.

## Q30. Что такое `promotion rate` и почему он часто ломает p99?

```text
HotSpot JDK 21, G1. Инструмент отдельно измерил 240 МиБ переходов
из young в old за 4 с. Прямые humongous allocations в old
в этот счётчик не входят. При той же нагрузке Old occupancy
и p99 растут. Как связать наблюдения и что проверить?
```

Promotion rate равен 60 МиБ/с. Разница occupancy старого поколения включает также reclamation и прямые аллокации, поэтому сама по себе не даёт точную скорость promotion. Увеличение потока выживших объектов может приблизить concurrent marking, добавить mixed collections и увеличить давление на evacuation. Причинность для p99 проверяют по корреляции с GC log и таймлайном запросов.

Смотрят распределение возраста (`-Xlog:gc+age=trace`), заполнение Survivor, темп аллокаций, время жизни промежуточных данных и старое поколение после mixed GC. Малый Young, низкий фактический порог или недостаток Survivor могут ускорить promotion. У G1 обычно оставляют адаптивный размер Young: фиксация через `-Xmn` лишает его основного рычага достижения pause target. Меняйте один фактор и проверяйте p99 и throughput. [G1 Tuning JDK 21](https://docs.oracle.com/en/java/javase/21/gctuning/garbage-first-garbage-collector-tuning.html)

## Q31. Когда имеет смысл `String Deduplication`?

```text
HotSpot JDK 21, G1. После прогрева дамп показывает много разных
экземпляров String с одинаковым содержимым и разными byte[].
Большинство этих строк переживает несколько молодых GC. Ограничения
по CPU и p99 известны. Что можно выиграть, не меняя identity строк?
```

`-XX:+UseStringDeduplication` позволяет GC находить эквивалентные внутренние массивы и переиспользовать один массив для разных `String`. Размер объектов `String` и результаты сравнения по identity при этом сохраняются. `String.intern()` даёт вызывающему канонический экземпляр. В HotSpot JDK 21 массив внутри `String` имеет тип `byte[]`. При включённых Compact Strings кодировка позволяет хранить Latin-1 компактнее UTF-16. Дедупликация поддерживается несколькими сборщиками, включая G1, ZGC, Parallel, Serial и Shenandoah в соответствующих сборках. [JEP 192](https://openjdk.org/jeps/192), [OpenJDK 21 StringDedup](https://github.com/openjdk/jdk21u/tree/master/src/hotspot/share/gc/shared/stringdedup)

`StringDeduplicationAgeThreshold` влияет на отбор кандидатов. В G1 попадание в старое поколение тоже влияет на отбор. Сравните занимаемую backing arrays память, CPU, throughput и p99 в двух прогонах. При основном потоке уникальных значений работа по поиску совпадений может не окупиться.

## Q32. Что такое Escape Analysis и Scalar Replacement?

```text
HotSpot JDK 21, C2, escape analysis включён. Метод sum вызывается
на горячем пути: var p = new Point(x, y); return p.x() + p.y();
Point является record с двумя int. Ссылку на p не сохраняют и не
передают наружу. Что вправе убрать компилятор и что обещает Java?
```

Escape Analysis определяет, покидает ли ссылка анализируемый контекст. При scalar replacement JIT может представить поля отдельно и не создавать сам объект. HotSpot C2 не реализует общее размещение целого объекта на стеке как результат EA. Возможна и элиминация блокировки, если объект недоступен другим потокам. [Java HotSpot VM Performance Enhancements](https://docs.oracle.com/en/java/javase/21/vm/java-hotspot-virtual-machine-performance-enhancements.html)

```java
record Point(int x, int y) {}

static int sum(int x, int y) {
    var p = new Point(x, y);
    return p.x() + p.y();
}
```

`sum(3, 4)` возвращает 7 в любом режиме. Аллокации зависят от прогрева, inlining и решений компилятора. Публикация объекта в живой глобальный граф меняет предпосылку. Диагностировать разницу можно JMH с allocation profiler, сравнив одинаковые прогоны с `-XX:-DoEscapeAnalysis` и без него. `PrintEscapeAnalysis` и `PrintEliminateAllocations` требуют debug VM.

## Q33. Какие инструменты выбрать для анализа памяти в dev и production?

```text
HotSpot JDK 21, Linux, G1, production. RSS растёт, post-GC heap
стабилен, NMT summary был включён при старте. Сейчас нельзя вызывать
Full GC и снимать HPROF. Как проверить, где растёт память?
```

Начните со сверки RSS и cgroup, JVM pools, direct и mapped buffers, числа потоков, классов и NMT. Возьмите NMT baseline и затем summary.diff. NMT помогает локализовать изменение по категориям HotSpot, но пропускает сторонние нативные выделения. Reserved и committed сравнивают раздельно. Рост RSS при стабильном NMT требует сверки карт памяти ОС и нативных библиотек.

```bash
jcmd "$pid" VM.native_memory baseline
# После сопоставимого интервала
jcmd "$pid" VM.native_memory summary.diff
jcmd "$pid" JFR.start duration=60s settings=profile filename=diagnostic.jfr
```

JFR и async-profiler подходят для выборочного профилирования аллокаций и сопоставления GC с нагрузкой. Запись JFR зависит от набора событий, а стоимость измеряют. Для heap-retention при допустимых остановке и размере файла снимают HPROF и анализируют в MAT. JOL нужен для layout, VisualVM и профилировщики помогают исследовать живое приложение в подходящей среде. Ни `jcmd`, ни NMT не обладают нулевой стоимостью. [jcmd JDK 21](https://docs.oracle.com/en/java/javase/21/docs/specs/man/jcmd.html), [NMT JDK 21](https://docs.oracle.com/en/java/javase/21/vm/native-memory-tracking.html)

Подробнее в [вопросах по профилированию](application-profiling-interview.md).

## Q34. Как читать GC-логи и не делать ложных выводов?

```text
HotSpot JDK 21, G1, синтетический лог одного процесса:
[12.456s][info][gc] GC(42) Pause Young (Normal) (G1 Evacuation Pause) 1024M->256M(2048M) 8.123ms
Известна только эта строка. Можно ли вывести темп аллокаций,
размер live set после полной сборки или причину роста p99?
```

Это молодая evacuation pause длительностью 8,123 мс. Занятый heap изменился с 1024 до 256 МиБ, отображаемая capacity равна 2048 МиБ. Разница 768 МиБ относится к занятости heap за эту сборку. Она не равна темпу аллокаций и не даёт размер live set после полной сборки. Для p99 запроса нужны SLI и данные по очередям, CPU и времени safepoint. Concurrent cycle duration и STW pause учитывают отдельно.

```bash
-Xlog:gc*,safepoint:file=gc.log:time,uptime,level,tags:filecount=5,filesize=50m
```

По нескольким сопоставимым циклам смотрят тип, причину, уровень до и после, длительность пауз и возможные ошибки эвакуации. Частота сборок имеет смысл вместе с нагрузкой, GC CPU и требованиями сервиса. Увеличение heap может снизить частоту, а эффект на паузы и RSS проверяется отдельно. Unified logging появился в JDK 9. [JEP 271](https://openjdk.org/jeps/271), [G1 JDK 21](https://docs.oracle.com/en/java/javase/21/gctuning/garbage-first-g1-garbage-collector1.html)

## Q35. (!) Какие метрики памяти обязательны на дашборде?

```text
Linux, cgroup v2, HotSpot JDK 21, G1. Экспортируются JVM pool
gauges, JVM GC counters, classic histogram пауз с лейблом le,
process RSS и memory.current/memory.max контейнера. Нагрузка
стабильна. Heap после GC ровный, а RSS и memory.current растут.
```

Heap pool gauges показывают использование, committed и max за доступными метками. Для live set полезно сопоставимое значение после GC. За пределами heap смотрят Metaspace, CodeHeap, direct и mapped buffer pools и число потоков. RSS считают отдельно от использования cgroup. Сравнивают оба ряда с CPU, частотой пауз, p99 запросов и ошибками.

Пример для Prometheus при экспорте classic histogram Micrometer и расчёте p99 пауз на экземпляр сервиса:

```promql
histogram_quantile(
  0.99,
  sum by (job, instance, le) (rate(jvm_gc_pause_seconds_bucket[5m]))
)
```

Границы бакетов влияют на оценку. Если `_bucket` не экспортируется, по `_count` и `_sum` p99 восстановить нельзя. Allocation и promotion counters, например `jvm_gc_memory_allocated_bytes_total` и `jvm_gc_memory_promoted_bytes_total`, читают через `rate` с учётом реализации binder и GC. Pool name и наличие метрик сверяют с экспозицией. Экспорт и метки дополнительно разобраны в [Metrics & Tracing](../monitoring/metrics-tracing-interview.md). Для heap max и отдельных пулов возможны неопределённые значения. [Prometheus query functions](https://prometheus.io/docs/prometheus/latest/querying/functions/), [Micrometer JVM metrics](https://docs.micrometer.io/micrometer/reference/reference/jvm.html)

## Q36. Как строить алерты по памяти без шума?

```text
Prometheus, интервал оценки 1 минута. Один экземпляр HotSpot JDK 21
с G1. Есть валидные jvm_gc_live_data_size_bytes после сборок old
и jvm_gc_max_data_size_bytes > 0 с совпадающими метками.
Один пик выше 85% длится 3 минуты. Во втором случае ряд
остаётся выше 85% 15 минут подряд. Требуется отсечь краткий пик.
```

Для предупреждения о заполнении можно потребовать превышение порога на одном и том же наборе меток в течение 10 минут. Первый пик не даст firing. Второй даст firing на первой оценке, когда условие держится уже 10 минут. Серия сбрасывается, если вектор перестал содержать экземпляр. Следите за своевременностью обновления post-GC измерения: старый экспортированный gauge сам по себе не подтверждает новый рост.

```yaml
groups:
  - name: memory-alerts
    rules:
      - alert: HighPostGcLiveData
        expr: |
          (jvm_gc_live_data_size_bytes / jvm_gc_max_data_size_bytes > 0.85)
          and (jvm_gc_max_data_size_bytes > 0)
        for: 10m
        labels:
          severity: warning
        annotations:
          runbook: "Проверить свежесть post-GC gauge, метки экземпляра и запас памяти cgroup"
```

В runbook проверьте время последней подходящей сборки и обновления post-GC gauge, совпадение меток числителя и знаменателя, затем запас по `memory.current` и `memory.max` и счётчики `memory.events` для того же экземпляра. Свежий scrape не доказывает обновление значения после GC. В учебном примере при первом превышении в 12:00 и оценке каждую минуту firing наступает в 12:10. Если в 12:09 экземпляр исчез из результата выражения и вернулся в 12:10, отсчёт начинается снова. Пропущенный scrape может оставить ряд в результате из-за lookback. Порог иллюстративный. Для page сигнала учитывают риск близкого исчерпания cgroup или деградацию SLO. Отдельно проверяют отсутствие данных и рост allocation rate. Событие Micrometer `action="end of major GC"` не универсальный способ считать Full GC для всех сборщиков и версий. Для этого сверяют фактические метки и GC события. [Alerting rules Prometheus](https://prometheus.io/docs/prometheus/latest/configuration/alerting_rules/)

## Q37. Какие anti-patterns memory tuning встречаются чаще всего?

```text
HotSpot JDK 21, G1. Post-GC heap и throughput стабильны. p99
растёт во время пикового I/O, direct pool приближается к потолку.
Предлагают вместе поднять Xmx, включить DisableExplicitGC и
добавить неограниченный пул буферов. Бюджет контейнера фиксирован.
```

Каждое изменение следует из отдельной гипотезы. При этом сценарии сначала проверяют ёмкость и владельцев direct-буферов, их переиспользование и аллокации. Рост `Xmx` сокращает запас под нативную память. `DisableExplicitGC` отключает обработку явных запросов `System.gc()`, включая запрос, которым OpenJDK пытается высвободить direct memory при сбое резервирования. Обычный GC и обработка ссылок продолжаются. Пул без ограничения может закрепить пиковое потребление как постоянное.

Для повторяемой нагрузки меняйте один фактор и измеряйте allocation rate, p99, throughput и расход контейнерной памяти. Пара `-Xms = -Xmx` может быть оправдана стабильной нагрузкой с выделенным бюджетом, но требует учёта запаса. Импорт чужих настроек и постоянный `System.gc()` по расписанию не заменяют диагностику. [Bits в OpenJDK 21](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/nio/Bits.java), [Команда java JDK 21](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html)

## Q38. Как память JVM взаимодействует с container limits в Docker/K8s?

```text
HotSpot JDK 21, Linux cgroup v2, G1. memory.max=2048 МиБ,
UseContainerSupport включён, -Xmx1400m. Для учебной оценки
при пике считаем heap 1400, Metaspace 128, direct 128, code cache 64,
стеки 100, GC 100 и остальной учёт cgroup 80 МиБ.
Компоненты уже приведены к одной базе, пересечений нет.
```

```mermaid
flowchart LR
    L["cgroup memory.max: 2048 МиБ"] --> H["Heap 1400"]
    L --> M["Metaspace 128, direct 128, code cache 64"]
    L --> N["Стеки 100, GC 100, прочее 80"]
```

Сумма в этой модели равна 2000 МиБ, запас 48 МиБ. В реальности часть бюджетов относится к reserved или logical capacity, поэтому их простая сумма не равна `memory.current`. Сверяйте пики реального расхода. Cgroup учитывает, в частности, anonymous memory, файловый кэш и kernel memory. `memory.current` групповой, RSS относится к одному процессу.

`-Xmx` ограничивает heap. На поддерживаемом Linux HotSpot JDK 21 использует cgroup для эргономического выбора размера при отсутствии явного `-Xmx`. `MaxRAMPercentage` меняет этот выбор, но не устанавливает общий лимит JVM. Проверяют распознанную конфигурацию через `-Xlog:os+container=trace` и effective flags. Превышение cgroup может привести к убийству процесса ОС без Java heap dump. Диагноз сверяют с `memory.events` и статусом контейнера. [Команда java JDK 21](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html), [Лимиты памяти cgroup v2](https://docs.kernel.org/admin-guide/cgroup-v2.html)

Подробнее о контейнерах в [вопросах по Docker](../devops/docker-interview.md) и [Kubernetes](../devops/kubernetes-interview.md).

## Q39. Как отвечать на memory-вопросы на senior-раунде?

```text
Учебный кейс HotSpot JDK 21, G1. При одинаковой нагрузке p99 вырос
с 50 до 200 мс, участились Full GC. Сопоставимые дампы показывают
рост записей сессий. MAT: долгоживущая ConcurrentHashMap доминирует
над 800 МиБ объектов, многие сессии уже истекли. Сформулируйте
решение и измеримый способ подтвердить эффект.
```

На собеседовании свяжите симптом с проверяемым механизмом. Сначала назовите, какие данные собрали, в какой фазе нагрузки и почему они сопоставимы. Дальше покажите путь удержания и нарушение ожидаемого жизненного цикла. В учебном кейсе карта живёт дольше сессий и не ограничивает число записей. Исправление: управляемый кэш с пределом размера и сроком хранения, согласованным с семантикой сессии.

Подтвердите результат повтором прежнего профиля нагрузки: проверьте число активных и истёкших записей, устойчивость post-GC live set, Full GC, p99 и throughput. Для сравнения заранее задайте окно, объём трафика и критерий успеха. Например, повторите часовой профиль с 1000 запросов/с. На трёх сопоставимых post-GC наблюдениях после прогрева проверьте отсутствие восходящего тренда и накопления истёкших записей, p99 не выше 60 мс, throughput не ниже 1000 запросов/с и пик `memory.current` ниже `memory.max`. Это критерии прогона, измеренные результаты фиксируют отдельно. Если приводите собственный случай, отделите свой вклад от командного и указывайте измеренные значения. В этом сценарии 50 и 200 мс описывают исходные наблюдения, эффект исправления ещё предстоит измерить.

## See also

- [JVM Performance Tuning](jvm-performance-tuning-interview.md) — GC-флаги, escape analysis, JIT warm-up
- [Application Profiling](application-profiling-interview.md) — JFR, heap/thread dumps, allocation profiling
- [JVM Fundamentals](../jvm/jvm-interview.md) — архитектура JVM, ClassLoader, байткод
- [Java Concurrency](../programming-languages/java/java-concurrency-interview.md) — многопоточность, volatile, memory model
- [Java Collections](../programming-languages/java/java-collections-interview.md) — коллекции и их влияние на allocation rate
- [Docker](../devops/docker-interview.md) — container memory limits и cgroups
- [Kubernetes](../devops/kubernetes-interview.md) — resource requests/limits и OOM killer в поде

- [Caching Performance](caching-performance-interview.md)
- [Database Performance](database-performance-interview.md)
- [JVM Performance Tuning](jvm-performance-tuning-interview.md)
- [Network Performance](network-performance-interview.md)
- [Performance Testing](performance-testing-interview.md)
