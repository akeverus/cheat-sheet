---
title: "Вопросы на собеседовании: Java 26–27"
description: "Практические изменения JDK 26 и 27 для backend: настройки HotSpot, structured concurrency, JFR и гибридный TLS."
tags:
  - interview
  - programming-languages
  - java-26-27-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Java 26–27"
  - "Java 27 interview"
prerequisites: []
next: []
updated: "2026-11-08"
---
# Вопросы на собеседовании: `Java 26–27`

Здесь собраны изменения JDK 26 и 27, которые влияют на запуск и сопровождение серверного приложения. Статус возможностей указан для JDK 26 GA и JDK 27 GA. JDK 27 вышел 15 сентября 2026 года. По политике поддержки Oracle Java 25 имеет статус LTS, а Java 26 и 27 относятся к промежуточным релизам.

## Полезные ссылки

- [OpenJDK 27](https://openjdk.org/projects/jdk/27/) · дата GA и список JEP.
- [JDK 26 release notes](https://www.oracle.com/java/technologies/javase/26all-relnotes.html) · изменения JDK 26.
- [JDK 27 release notes](https://www.oracle.com/java/technologies/javase/27all-relnotes.html) · изменения JDK 27 и совместимость.
- [Structured Concurrency, JDK 27](https://docs.oracle.com/en/java/javase/27/core/structured-concurrency.html) · статус preview и модель работы.
- [Параметры запуска JDK 27](https://docs.oracle.com/en/java/javase/27/docs/specs/man/java.html) · флаги HotSpot и ограничения фильтров JFR.
- [JSSE Reference Guide, JDK 27](https://docs.oracle.com/en/java/javase/27/security/java-secure-socket-extension-jsse-reference-guide.html) · гибридные TLS-группы.

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [Q1. Что изменилось в настройках JVM по умолчанию в JDK 27 и как проверить миграцию?](#q1-что-изменилось-в-настройках-jvm-по-умолчанию-в-jdk-27-и-как-проверить-миграцию)
- [Q2. Можно ли считать structured concurrency стабильным API в JDK 26–27?](#q2-можно-ли-считать-structured-concurrency-стабильным-api-в-jdk-2627)
- [Q3. Какие данные JFR скрывает в JDK 27 и где граница этой защиты?](#q3-какие-данные-jfr-скрывает-в-jdk-27-и-где-граница-этой-защиты)
- [Q4. Когда JDK 27 использует гибридный post-quantum обмен ключами TLS 1.3?](#q4-когда-jdk-27-использует-гибридный-post-quantum-обмен-ключами-tls-13)
- [See also](#see-also)

## Q1. Что изменилось в настройках JVM по умолчанию в JDK 27 и как проверить миграцию?

Сравните два запуска на одной 64-битной машине. Перед первым запуском каждой версии убедитесь, что переменные `JDK_JAVA_OPTIONS`, `JAVA_TOOL_OPTIONS` и `_JAVA_OPTIONS` не добавляют параметры JVM.

```sh
# OpenJDK HotSpot 26 и 27. JDK26 и JDK27 указывают на корни дистрибутивов.
# Один видимый процессор, heap до 128 МБ, без явного выбора GC и layout.
# JDK_JAVA_OPTIONS, JAVA_TOOL_OPTIONS и _JAVA_OPTIONS не добавляют флагов.
for jdk in "$JDK26" "$JDK27"; do
    "$jdk/bin/java" -XX:ActiveProcessorCount=1 -Xmx128m \
        -XX:+PrintFlagsFinal -version 2>&1 |
        rg 'Use(G1GC|SerialGC|CompactObjectHeaders|CompressedClassPointers)'
done
# Отдельный запуск на 27 со старой опцией из миграционного сценария:
"$JDK27/bin/java" -XX:-UseCompressedClassPointers -version
```

В такой конфигурации HotSpot 26 выбирает Serial GC и оставляет компактные заголовки выключенными. В HotSpot 27 по умолчанию выбирается G1 независимо от числа процессоров и доступной памяти, а на поддерживаемой 64-битной платформе включены compact object headers. Явный выбор сборщика, например `-XX:+UseSerialGC`, сохраняет силу. [JEP 523](https://openjdk.org/jeps/523), [JEP 534](https://openjdk.org/jeps/534).

Компактные заголовки появились в JDK 24 как экспериментальная возможность. В JDK 25 они стали штатной опцией, которую в основной линии HotSpot 25 и 26 включали через `-XX:+UseCompactObjectHeaders` без `-XX:+UnlockExperimentalVMOptions`. В JDK 27 для сравнения можно временно отключить их через `-XX:-UseCompactObjectHeaders`, сохранив тот же GC. [JEP 450](https://openjdk.org/jeps/450), [JEP 519](https://openjdk.org/jeps/519), [Q14 соседней темы](java-22-25-interview.md#q14--что-дают-compact-object-headers-jep-519).

`UseCompressedClassPointers` в JDK 27 стал obsolete. JVM предупреждает и игнорирует опцию для обоих значений. HotSpot продолжает использовать сжатые указатели на классы и при выключенных compact headers. Старый флаг стоит удалить из параметров запуска. При миграции проверяют фактический GC, размер heap, паузы и потребление памяти на одинаковой нагрузке. Команды выше проверяют конфигурацию, а влияние на приложение измеряют отдельно.

JDK 27 также добавил команду `jcmd <pid> VM.security_properties` для просмотра действующих security properties. `VM.info` и crash log на поддерживаемых платформах показывают текущее число открытых файловых дескрипторов. Диагностический вывод проверяют перед передачей.

## Q2. Можно ли считать structured concurrency стабильным API в JDK 26–27?

Сравните сборку и запуск одного и того же исходника на JDK 26 и 27. Для каждой версии берите `javac` и `java` из одного JDK. Сначала рассмотрите команды без дополнительных флагов. Затем определите, какие флаги нужны на каждом этапе и к какой стадии развития относится использованный API.

```java
// ScopeDemo.java. Проверяем JDK 26 и JDK 27, каждый отдельно.
// Базовые команды: javac ScopeDemo.java, затем java ScopeDemo.
// Значения подзадач заданы в коде. Внешних вызовов нет.
import java.util.concurrent.StructuredTaskScope;

public class ScopeDemo {
    public static void main(String[] args) throws Exception {
        try (var scope = StructuredTaskScope.open()) {
            var profile = scope.fork(() -> "profile");
            var orders = scope.fork(() -> 2);
            scope.join();
            System.out.println(profile.get() + ":" + orders.get());
        }
    }
}
```

`StructuredTaskScope` поставляется как **шестой preview в JDK 26** и **седьмой preview в JDK 27**. Обычная компиляция примера отклоняет использование preview API. Скомпилированный с preview класс требует `--enable-preview` и при запуске. При переходе между версиями его нужно пересобрать подходящим компилятором. Incubator-модуль подключается по другим правилам: например, для Vector API указывают `--add-modules jdk.incubator.vector`. [JEP 525](https://openjdk.org/jeps/525), [JEP 533](https://openjdk.org/jeps/533), [JEP 537](https://openjdk.org/jeps/537).

```sh
# Выполняйте каждую пару команд в отдельном каталоге с ScopeDemo.java.
"$JDK26/bin/javac" --release 26 --enable-preview ScopeDemo.java
"$JDK26/bin/java" --enable-preview ScopeDemo
"$JDK27/bin/javac" --release 27 --enable-preview ScopeDemo.java
"$JDK27/bin/java" --enable-preview ScopeDemo
```

На обеих версиях пример выводит `profile:2`. В прикладном fan-out `fork()` запускает связанные подзадачи, по умолчанию в виртуальных потоках. `join()` ждёт исхода по выбранной политике, например успеха всех задач. Политика `Joiner` определяет, при каких исходах отменяются незавершённые соседи. Связь потоков со scope видна в thread dump.

В JDK 27 появилась перегрузка `StructuredTaskScope.open(cfg -> cfg.withTimeout(Duration.ofMillis(200)))` со стандартной политикой. Если таймаут с момента открытия наступает до или во время ожидания в `join()`, scope отменяется. Незавершённые дочерние потоки получают прерывание. По стандартной политике `join()` выбрасывает `ExecutionException` с причиной `StructuredTaskScope.CancelledByTimeoutException`. При выходе из `try` метод `close()` ждёт завершения дочерних потоков, поэтому код, игнорирующий прерывание, может задержать выход за пределы 200 мс. Для внешних вызовов задают собственные таймауты в пределах бюджета запроса. [Javadoc StructuredTaskScope для JDK 27](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/concurrent/StructuredTaskScope.html).

На Java 25 виртуальные потоки уже доступны как стабильный API. Для `StructuredTaskScope` в этой версии действуют правила пятого preview. [Q8 про Java 25](java-22-25-interview.md#q8-какой-статус-у-structured-concurrency-в-java-25).

## Q3. Какие данные JFR скрывает в JDK 27 и где граница этой защиты?

Рассмотрите локальную запись HotSpot JDK 27. Имена и значения в команде вымышлены. Для сравнения границ представьте, что в другом запуске запись содержит также включённое событие `jdk.ProcessStart` с аргументом `--password fixture-child`.

```sh
# HotSpot JDK 27 GA, без переопределения фильтров FlightRecorderOptions.
# Сравните начальные свойства, переменные и строку запуска JVM.
# Отдельный случай: включённое jdk.ProcessStart содержит --password fixture-child.
DEMO_TOKEN=fixture-env "$JDK27/bin/java" -Ddemo.password=fixture-property \
    -Ddemo.region=test -XX:StartFlightRecording:filename=demo.jfr -version
"$JDK27/bin/jfr" print \
    --events jdk.InitialEnvironmentVariable,jdk.InitialSystemProperty,jdk.JVMInformation demo.jfr
```

В JDK 27 JFR применяет фильтры внутри процесса до выдачи событий. В примере значения `DEMO_TOKEN` и `demo.password` в начальных событиях заменяются на `[REDACTED]`. В `jdk.JVMInformation` значение `-Ddemo.password` также скрыто. Значение `demo.region` остаётся `test`. Просмотр через `jfr print` показывает уже сохранённые данные. [JEP 536](https://openjdk.org/jeps/536).

`redact-key` сопоставляет имена в `jdk.InitialSystemProperty`, `jdk.InitialEnvironmentVariable` и аргументах вида `-Dkey=...` в `jdk.JVMInformation`. `redact-argument` сопоставляет аргументы в `jdk.JVMInformation`, а также текст строки запуска в соответствующем начальном свойстве и совпавший текст аргументов в начальных переменных окружения. Сопоставление glob-шаблонов выполняется без учёта регистра. Эти фильтры не применяются к `jdk.ProcessStart`, поэтому аргумент дочернего процесса в таком событии может остаться видимым. [Параметры java в JDK 27](https://docs.oracle.com/en/java/javase/27/docs/specs/man/java.html).

`java -XX:FlightRecorderOptions:help` показывает стандартные шаблоны. Конфигурация `-XX:FlightRecorderOptions:redact-key=+demo.region` добавит шаблон к стандартным. Для аргументов аналогично используют `redact-argument=+...`. Значение `none` выключает соответствующий набор фильтров. В JDK 26 встроенный механизм JEP 536 ещё отсутствует. Перед передачей JFR проверяют содержимое и права доступа. По возможности секреты хранят вне аргументов запуска.

## Q4. Когда JDK 27 использует гибридный post-quantum обмен ключами TLS 1.3?

Сравните два полных рукопожатия в новой TLS-сессии. Предположим, что сертификат сервера успешно проверяется, а политика алгоритмов допускает перечисленные группы.

```text
Клиент в обоих случаях: SunJSSE из JDK 27 GA.
Протокол: TLS 1.3. Клиент использует список групп по умолчанию.
jdk.tls.namedGroups и SSLParameters.setNamedGroups не переопределены на клиенте.

Сервер A: из групп клиента допускает только X25519MLKEM768.
Сервер B: из групп клиента допускает только x25519.
Сравнивается согласованная группа обмена ключами.
```

[JEP 527](https://openjdk.org/jeps/527) добавил в SunJSSE JDK 27 гибридные группы для TLS 1.3. Первая в порядке предпочтения по умолчанию, `X25519MLKEM768`, сочетает ECDHE на X25519 и ML-KEM-768. Сервер A может согласовать эту группу. С сервером B возможна обычная `x25519`. Когда общих разрешённых групп нет, рукопожатие не установит соединение. Порядок предложений клиента сам по себе не гарантирует результат при нескольких общих группах.

SunJSSE JDK 27 также поддерживает `SecP256r1MLKEM768` и `SecP384r1MLKEM1024`. Их включают явно. Настроить список можно через системное свойство `jdk.tls.namedGroups` или через `SSLParameters.setNamedGroups(...)` на конкретном соединении. В диагностике полного TLS 1.3 handshake смотрят согласованную группу `key_share` в `ServerHello`. Имя cipher suite, например `TLS_AES_128_GCM_SHA256`, её не показывает. [JSSE Reference Guide, JDK 27](https://docs.oracle.com/en/java/javase/27/security/java-secure-socket-extension-jsse-reference-guide.html).

В JDK 24 появились самостоятельные [API для ML-KEM и ML-DSA](java-22-25-interview.md#q19-какие-post-quantum-алгоритмы-добавили-в-java-24-ml-kem-ml-dsa). Встроенную поддержку этих гибридных групп SunJSSE получил только в JDK 27, для TLS 1.3. TLS 1.2 этот механизм не использует.

---

## See also

- [Java 22–25](java-22-25-interview.md) · предыдущий статус preview и начало поддержки compact headers.
- [Java IO/NIO](java-io-nio-interview.md) · `HttpClient`, включая HTTP/3 в JDK 26.
- [Java Virtual Threads](java-virtual-threads-interview.md) · модель выполнения дочерних задач.
- [JVM Performance Tuning](../../performance/jvm-performance-tuning-interview.md) · измерение GC, heap и пауз.
- [TLS/SSL](../../security/tls-ssl-interview.md) · TLS handshake и выбор криптографических параметров.
