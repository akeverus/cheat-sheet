---
title: "Вопросы на собеседовании: Java 22-25"
description: "Руководство по вопросам собеседования на тему Modern Java (22–25, включая LTS 25): instance main methods, module import, flexible constructor bodies, scoped values, stream gatherers, compact object headers, post-quantum crypto."
tags:
  - interview
  - programming-languages
  - java-22-25-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Java 22-25"
  - "Java 25 LTS interview"
  - "Java 25 собеседование"
  - "Java 22 23 24 25 вопросы"
prerequisites: []
next: []
updated: "2026-06-24"
---
# Вопросы на собеседовании: `Java 22-25`

Руководство по изменениям Java в JDK 22–25. JDK 25 вышел в сентябре 2025 года и стал следующей LTS-версией после JDK 21 у поставщиков с таким циклом поддержки.

В JDK 25 финализировали scoped values, module imports, compact source files с instance main и flexible constructor bodies. Compact object headers и поколенческий Shenandoah получили статус штатных опций HotSpot. Между релизами 21 и 25 также стали стандартными FFM API, Stream Gatherers и Class-File API, а виртуальные потоки получили новую реализацию мониторов.

Дата последнего обновления: 2026-06-24

## Полезные ссылки

### Официальная документация

- [JDK 25 Release](https://openjdk.org/projects/jdk/25/) — список всех JEP в Java 25 LTS
- [JEPs in JDK 25 since JDK 21](https://openjdk.org/projects/jdk/25/jeps-since-jdk-21) — что накопилось между LTS
- [JDK 24 Release](https://openjdk.org/projects/jdk/24/) — JEP-список Java 24
- [New Features in Java 25 (Baeldung)](https://www.baeldung.com/java-25-features) — обзор нововведений Java 25
- [JEP 512: Compact Source Files and Instance Main Methods](https://openjdk.org/jeps/512) — упрощённый онбординг
- [JEP 511: Module Import Declarations](https://openjdk.org/jeps/511) — import module
- [JEP 506: Scoped Values](https://openjdk.org/jeps/506) — иммутабельная передача данных по потокам
- [JEP 485: Stream Gatherers](https://openjdk.org/jeps/485) — кастомные промежуточные операции стримов
- [JEP 491: Synchronize Virtual Threads without Pinning](https://openjdk.org/jeps/491) — конец пиннинга на synchronized

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Обзор**
- [Q1. (!) Что изменилось в Java с 21 по 25 LTS и почему 25 — ключевой релиз?](#q1--что-изменилось-в-java-с-21-по-25-lts-и-почему-25--ключевой-релиз)
- [Q2. (!) Какие фичи финализированы именно в Java 25?](#q2--какие-фичи-финализированы-именно-в-java-25)

**Язык: онбординг и синтаксис**
- [Q3. (!) Что такое compact source files и instance main methods (JEP 512)?](#q3--что-такое-compact-source-files-и-instance-main-methods-jep-512)
- [Q4. Что такое класс java.lang.IO и зачем он нужен?](#q4-что-такое-класс-javalangio-и-зачем-он-нужен)
- [Q5. (!) Что дают module import declarations (JEP 511)?](#q5--что-дают-module-import-declarations-jep-511)
- [Q6. (!) Что разрешают flexible constructor bodies (JEP 513)?](#q6--что-разрешают-flexible-constructor-bodies-jep-513)

**Конкурентность**
- [Q7. (!) Что такое scoped values (JEP 506) и чем они лучше ThreadLocal?](#q7--что-такое-scoped-values-jep-506-и-чем-они-лучше-threadlocal)
- [Q8. Какой статус у structured concurrency в Java 25?](#q8-какой-статус-у-structured-concurrency-в-java-25)
- [Q9. (!) Почему в Java 24 виртуальные потоки перестали пиниться на synchronized (JEP 491)?](#q9--почему-в-java-24-виртуальные-потоки-перестали-пиниться-на-synchronized-jep-491)

**Stream и API**
- [Q10. (!) Что такое stream gatherers (JEP 485) и какие есть встроенные?](#q10--что-такое-stream-gatherers-jep-485-и-какие-есть-встроенные)
- [Q11. Что такое Class-File API (JEP 484) и что он заменяет?](#q11-что-такое-class-file-api-jep-484-и-что-он-заменяет)
- [Q12. Что такое unnamed variables и patterns (JEP 456)?](#q12-что-такое-unnamed-variables-и-patterns-jep-456)
- [Q13. Что такое Foreign Function & Memory API (JEP 454) и чем он лучше JNI?](#q13-что-такое-foreign-function--memory-api-jep-454-и-чем-он-лучше-jni)

**Производительность, JVM и GC**
- [Q14. (!) Что дают compact object headers (JEP 519)?](#q14--что-дают-compact-object-headers-jep-519)
- [Q15. Что такое Generational Shenandoah (JEP 521)?](#q15-что-такое-generational-shenandoah-jep-521)
- [Q16. Что произошло с ZGC в Java 23–24?](#q16-что-произошло-с-zgc-в-java-2324)
- [Q17. Что такое AOT class loading / Project Leyden (JEP 483)?](#q17-что-такое-aot-class-loading--project-leyden-jep-483)

**Безопасность, документация и миграция**
- [Q18. Что такое Key Derivation Function API (JEP 510)?](#q18-что-такое-key-derivation-function-api-jep-510)
- [Q19. Какие post-quantum алгоритмы добавили в Java 24 (ML-KEM, ML-DSA)?](#q19-какие-post-quantum-алгоритмы-добавили-в-java-24-ml-kem-ml-dsa)
- [Q20. Что случилось со String Templates и почему их убрали?](#q20-что-случилось-со-string-templates-и-почему-их-убрали)
- [Q21. Что означает deprecation memory-access методов sun.misc.Unsafe (JEP 471)?](#q21-что-означает-deprecation-memory-access-методов-sunmiscunsafe-jep-471)
- [Q22. (!) Как мигрировать с Java 21 на Java 25: на что смотреть?](#q22--как-мигрировать-с-java-21-на-java-25-на-что-смотреть)

## Q1. (!) Что изменилось в Java с 21 по 25 LTS и почему 25 — ключевой релиз?

```text
Команда переносит приложение с JDK 21 на JDK 25, обе версии с LTS у её поставщика.
В проекте хотят использовать FFM, Stream.gather и ScopedValue.
Для каждой возможности нужно определить самый ранний релиз без preview.
Рассматриваем только JDK 22, 23, 24 и 25.
```

JDK 25 вышел в сентябре 2025 года. Для поставщиков, предлагающих LTS для 21 и 25, это следующая после 21 точка долгосрочной поддержки. Срок поддержки зависит от поставщика.

- **22:** финал FFM и unnamed variables/patterns. Начинается preview Gatherers и Class-File API.
- **23:** generational ZGC становится режимом по умолчанию при выборе ZGC. Module imports появляются в preview.
- **24:** Gatherers и Class-File API становятся стандартными. JEP 491 меняет реализацию мониторов для виртуальных потоков.
- **25:** Scoped Values, module imports, compact source files с instance main, flexible constructor bodies и KDF становятся стандартными. Компактные заголовки и generational Shenandoah переходят в статус product options HotSpot.

Так, сборку с FFM можно перевести на стабильный API уже на 22, с Gatherers на 24, а со Scoped Values на 25. Повторное использование preview-кода при смене JDK требует проверки исходников и пересборки.

[JEP в JDK 25 со времени JDK 21](https://openjdk.org/projects/jdk/25/jeps-since-jdk-21)

## Q2. (!) Какие фичи финализированы именно в Java 25?

```text
Цель команды на JDK 25: выбрать возможности для сборки без --enable-preview.
В списке ScopedValue, StructuredTaskScope, StableValue, PEM API, Vector API,
module imports, compact source files, flexible constructor bodies, KDF,
compact object headers и generational Shenandoah.
Для функций HotSpot отдельно выясните, нужен ли UnlockExperimentalVMOptions.
```

Пять ранее проходивших preview возможностей стали стандартными в JDK 25: Scoped Values ([JEP 506](https://openjdk.org/jeps/506)), KDF ([JEP 510](https://openjdk.org/jeps/510)), module import declarations ([JEP 511](https://openjdk.org/jeps/511)), compact source files и instance main ([JEP 512](https://openjdk.org/jeps/512)), flexible constructor bodies ([JEP 513](https://openjdk.org/jeps/513)). Их использование не требует `--enable-preview`.

Compact Object Headers ([JEP 519](https://openjdk.org/jeps/519)) и Generational Shenandoah ([JEP 521](https://openjdk.org/jeps/521)) перешли из experimental в product. Для них остались флаги включения, а `-XX:+UnlockExperimentalVMOptions` больше не нужен. JFR CPU-Time Profiling, напротив, появился как experimental-функция HotSpot ([JEP 509](https://openjdk.org/jeps/509)).

StructuredTaskScope (пятый preview), primitive types in patterns (третий preview), Stable Values (первый preview) и PEM API (первый preview) требуют `--enable-preview` на JDK 25. Vector API ([JEP 508](https://openjdk.org/jeps/508)) находится на десятом раунде incubator в модуле `jdk.incubator.vector`. В приложении на classpath его подключают через `--add-modules jdk.incubator.vector` при компиляции и запуске. Preview и incubator могут меняться между выпусками.

[Список JEP для JDK 25](https://openjdk.org/projects/jdk/25/)

## Q3. (!) Что такое compact source files и instance main methods (JEP 512)?

```java
// JDK 25, файл Hello.java целиком. Запуск: java Hello.java
void main() {
    IO.println("Привет, мир!");
}
```

Запуск напечатает `Привет, мир!`. В compact source file компилятор объявляет неявный класс. Обычный явно объявленный класс в JDK 25 тоже может иметь instance main.

Launcher выбирает подходящий `void main(String[] args)` раньше `void main()`, если доступны обе формы. Кандидат может быть статическим или экземплярным и иметь любой доступ кроме `private`. Для выбранного instance main нужен конструктор без параметров с доступом, отличным от `private`. Launcher создаёт экземпляр и вызывает метод. В compact source file конструктор предоставляется неявно.

Можно запустить `java Hello.java` либо отдельно скомпилировать `javac --release 25 Hello.java` и выполнить `java Hello` на JDK 25. Возможность прошла четыре preview с 21 по 24. Код со вспомогательным `IO` в ранних preview зависит от конкретного релиза.

[JEP 512](https://openjdk.org/jeps/512)

## Q4. Что такое класс java.lang.IO и зачем он нужен?

```java
// JDK 25. Hello.java целиком, запуск: java Hello.java
// Стандартный ввод содержит строку "Лена", затем наступает EOF.
class Hello {
    public static void main(String[] args) {
        String name = IO.readln("Имя? ");
        IO.println(name);
        IO.println(IO.readln() == null);
    }
}
```

`java.lang.IO` доступен через обычный неявный импорт `java.lang.*`, в том числе в классе из примера. Он предоставляет статические методы `print(Object)`, `println(Object)`, `println()`, `readln()` и `readln(String)`. В примере после приглашения появится `Лена`, затем на новой строке `true`: второй вызов чтения встретит EOF. Результат относится к входному потоку, который действительно закрыт после первой строки.

В JDK 25 реализация использует стандартные потоки ввода и вывода, поэтому локальную фикстуру можно подать через stdin. В JDK 24 одноимённый preview-класс был в `java.io` и использовал `Console`. Для логирования на сервере обычно нужен логгер с уровнями и настройкой формата.

[JEP 512](https://openjdk.org/jeps/512) · [Javadoc IO в JDK 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/IO.html)

## Q5. (!) Что дают module import declarations (JEP 511)?

```java
// JDK 25, обычный класс на classpath. javac --release 25 Main.java
// Затем раскомментируйте только строку import java.util.List и повторите.
import module java.base;
import module java.desktop;
// import java.util.List;
class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Ada");
        System.out.println(names);
    }
}
```

В первом варианте ссылка на `List` неоднозначна между `java.util.List` и `java.awt.List`. Во втором single-type import разрешает конфликт, `java Main` печатает `[Ada]`. Импорт пакета со звёздочкой также имеет приоритет над module import в JDK 25.

`import module M;` даёт простые имена публичным классам и интерфейсам верхнего уровня в пакетах M, экспортируемых текущему модулю, и в доступных экспортированных пакетах, которые читаются благодаря транзитивным зависимостям M. Это подстановка имён для исходника. В именованном модуле проверка читаемости и декларации `requires` сохраняются. Закрытые пакеты и непубличные типы остаются недоступными.

Compact source file неявно импортирует `java.base` на уровне модуля. Module imports были preview в JDK 23 и 24, финал в 25.

[JEP 511](https://openjdk.org/jeps/511)

## Q6. (!) Что разрешают flexible constructor bodies (JEP 513)?

```java
// JDK 25. Main.java целиком. Запуск: java Main.java
class Base {
    Base(int high) { System.out.println(high + ":" + low()); }
    int low() { return -1; }
}
class Range extends Base {
    private final int low;
    Range(int low, int high) {
        if (low < 0 || high < 0) throw new IllegalArgumentException();
        int normalizedHigh = Math.max(low, high);
        this.low = low;
        super(normalizedHigh);
    }
    @Override int low() { return low; }
}
class Main {
    public static void main(String[] args) { new Range(5, 3); }
}
```

Вывод `5:5`. Пролог проверяет аргументы, вычисляет верхнюю границу и записывает `this.low`. Затем `Base` вызывает переопределённый `low()`, который читает уже установленное поле.

До явного `super(...)` или `this(...)` можно выполнять операторы. Пролог и аргументы вызова находятся в early construction context. Доступ к строящемуся экземпляру ограничен. Исключение для полей самого класса действует только для простого присваивания полю без инициализатора в объявлении. Читать это поле, делать `low++`, вызывать методы экземпляра или обращаться к членам через `super` в прологе нельзя. Методы других, уже созданных объектов доступны. При делегировании через `this(...)` продолжают действовать правила definite assignment для `final`-полей.

JDK 22 разрешил пролог как preview с более строгим запретом на работу с экземпляром. Запись в поля без инициализатора появилась во втором preview (JDK 23). Третий preview вышел в JDK 24, финал в 25.

[JEP 447](https://openjdk.org/jeps/447) · [JEP 482](https://openjdk.org/jeps/482) · [JEP 513](https://openjdk.org/jeps/513)

## Q7. (!) Что такое scoped values (JEP 506) и чем они лучше ThreadLocal?

```java
// JDK 25, Main.java целиком. Запуск: java Main.java
class Main {
    private static final ScopedValue<String> USER = ScopedValue.newInstance();
    static void show() { System.out.println(USER.get()); }

    public static void main(String[] args) {
        ScopedValue.where(USER, "Ada").run(() -> {
            show();
            ScopedValue.where(USER, "Lin").run(Main::show);
            show();
        });
        System.out.println(USER.isBound());
    }
}
```

Вывод по строкам: `Ada`, `Lin`, `Ada`, `false`. Привязка видна методам в динамической области `run` или `call`. Вложенная привязка временно затеняет внешнюю. При выходе область заканчивается даже по исключению. Вызов `get()` без привязки выбрасывает `NoSuchElementException`.

Привязка неизменна в своей области, а переданный объект может быть изменяемым. У `ThreadLocal` есть `set` и `remove`, поэтому при обработке нескольких запросов на одном потоке очистку обычно организуют явно. StructuredTaskScope на JDK 25 захватывает привязки при открытии scope и передаёт их своим дочерним задачам. Обычный `Thread.start` и отправка задания в произвольный executor такой передачи не обещают.

Scoped Values были incubator в JDK 20, preview в 21–24 и стандартным API стали в 25. Scope из StructuredTaskScope в 25 по-прежнему требует preview.

[JEP 506](https://openjdk.org/jeps/506) · [Javadoc ScopedValue](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ScopedValue.html)

## Q8. Какой статус у structured concurrency в Java 25?

```java
// JDK 25. Main.java, компиляция: javac --enable-preview --release 25 Main.java
// Запуск: java --enable-preview Main
import java.util.concurrent.StructuredTaskScope;
class Main {
    public static void main(String[] args) throws InterruptedException {
        try (var scope = StructuredTaskScope.open()) {
            var user = scope.fork(() -> "Ada");
            var order = scope.fork(() -> 42);
            scope.join();
            System.out.println(user.get() + ":" + order.get());
        }
    }
}
```

Это пятый preview. Incubator был в JDK 19 и 20, первый preview в 21. Показанная фабрика `open()` без аргументов использует политику успеха всех подзадач. Здесь результат `Ada:42`. Если подзадача завершилась исключением, scope отменяет незавершённые подзадачи через прерывание и `join()` сообщает о сбое через `StructuredTaskScope.FailedException`. Политика зависит от выбранного `Joiner`: возможен, например, возврат первого успешного результата. `close()` дожидается окончания потоков подзадач, поэтому зависшая задача, которая игнорирует прерывание, может задержать выход из блока.

Для preview исходник компилируют компилятором JDK 25 с указанными флагами и запускают на том же feature release. В JDK 24 был другой API с публичными конструкторами и политиками в подклассах.

[JEP 505](https://openjdk.org/jeps/505)

## Q9. (!) Почему в Java 24 виртуальные потоки перестали пиниться на synchronized (JEP 491)?

```java
// Сравниваем OpenJDK HotSpot 22 и 24, без preview.
// Первый виртуальный поток удерживает обычный монитор в Thread.sleep.
// Нативных и FFM-кадров в вызывающем стеке нет.
class Main {
    public static void main(String[] args) throws InterruptedException {
        Object lock = new Object();
        Thread worker = Thread.startVirtualThread(() -> {
            synchronized (lock) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        worker.join();
    }
}
```

В JDK 22 внутри `synchronized` сон может застать виртуальный поток закреплённым на carrier. В JDK 24 ожидание из примера допускает отмонтирование при удержании монитора. Монитор остаётся у виртуального потока: конкурент, которому нужен тот же `lock`, ждёт его освобождения. JEP 491 также меняет ожидание захвата монитора и `Object.wait()` с повторным захватом монитора.

Причины pinning сохранились, например нативный или FFM-вызов с колбэком в Java, который блокируется. Для оставшихся причин закрепления в JDK 24 используют JFR-событие `jdk.VirtualThreadPinned`. Начиная с JDK 24 системное свойство `jdk.tracePinnedThreads` игнорируется.

В листинге один виртуальный поток, поэтому по его завершению нельзя судить о доступности carrier. Для отдельного опыта ограничьте scheduler одним carrier через `-Djdk.virtualThreadScheduler.parallelism=1` и `-Djdk.virtualThreadScheduler.maxPoolSize=1`. Пусть первый поток захватит монитор, подаст сигнал и будет ждать разрешения от управляющего платформенного потока, удерживая монитор. После сигнала запустите второй виртуальный поток. Когда ему не нужен `lock`, в JDK 24 он может выполниться до разрешения первому. В отдельном прогоне второй поток берёт тот же `lock` и проходит внутрь только после освобождения монитора. Управляющий поток должен уметь снять ожидание и при отсутствии прогресса, иначе проверка зависнет на реализации с pinning.

Выбор между `synchronized` и `ReentrantLock` теперь определяют требования к блокировке, например прерываемое ожидание и таймаут.

[JEP 491](https://openjdk.org/jeps/491)

## Q10. (!) Что такое stream gatherers (JEP 485) и какие есть встроенные?

```java
// JDK 24, Main.java целиком. Запуск: java Main.java
import java.util.stream.Gatherers;
import java.util.stream.Stream;
class Main {
    public static void main(String[] args) {
        var windows = Stream.of(1, 2, 3, 4, 5).gather(Gatherers.windowSliding(3));
        System.out.println(windows.toList());
    }
}
```

`gather` возвращает `Stream` и является промежуточной операцией. `toList()` запускает обработку: вывод `[[1, 2, 3], [2, 3, 4], [3, 4, 5]]`. `collect` тоже принимает стратегию, но является терминальной операцией. Gatherers были preview в JDK 22 и 23 и стали стандартными в 24.

- `windowFixed(n)` строит непересекающиеся окна, последнее может быть неполным.
- `windowSliding(n)` сдвигает окно по элементам. Для непустого входа короче окна вернёт одно неполное окно.
- `fold(init, fn)` выводит итог свёртки, `scan(init, fn)` выводит промежуточный итог после каждого элемента.
- `mapConcurrent(limit, fn)` выполняет mapper на виртуальных потоках с указанной верхней границей конкурентности и сохраняет encounter order выходов.

Свой `Gatherer` задаёт `integrator` для обработки очередного элемента. На один вход можно вызвать `downstream.push(...)` ноль, один или несколько раз. Например, фильтр ничего не отправляет для пропущенного значения, а разворачивание пары отправляет два значения, если downstream принимает оба. Возврат `false` из `integrator` прекращает дальнейшую подачу входных элементов. Если сам `push` вернул `false`, downstream больше не принимает значения. `initializer` создаёт состояние. `finisher` может отправить остаток, а `combiner` объединяет состояния раздельно обработанных частей при параллельной интеграции.

[JEP 485](https://openjdk.org/jeps/485) · [Javadoc Gatherers](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/stream/Gatherers.html)

## Q11. Что такое Class-File API (JEP 484) и что он заменяет?

```java
// JDK 24. Main.java целиком. Запуск: java Main.java
import java.lang.classfile.ClassFile;
import java.lang.constant.ClassDesc;
import java.lang.constant.MethodTypeDesc;
import static java.lang.constant.ConstantDescs.*;

class Main {
    public static void main(String[] args) {
        var api = ClassFile.of();
        byte[] bytes = api.build(ClassDesc.of("Hello"), cb -> cb
            .withMethodBody("main", MethodTypeDesc.of(CD_void, CD_String.arrayType()),
                ClassFile.ACC_PUBLIC | ClassFile.ACC_STATIC, code -> code.return_()));
        System.out.println(api.parse(bytes).methods().getFirst().methodName().stringValue());
    }
}
```

`java.lang.classfile` разбирает, генерирует и трансформирует файлы классов. Здесь код создаёт байты класса и извлекает имя метода `main`, даже если класс Hello никогда не загружался.

Формат class file и платформенный API развиваются вместе. Для инструментов JDK он стал путём замены внутренней копии ASM. Миграция отдельных компонентов происходит отдельно от финализации API. Сторонние библиотеки могут продолжать использовать ASM или Byte Buddy. Рефлексия работает с уже загруженными классами и решает другую задачу.

Два preview вышли в JDK 22 и 23. Начиная с JDK 24 пример работает без флагов preview.

[JEP 484](https://openjdk.org/jeps/484)

## Q12. Что такое unnamed variables и patterns (JEP 456)?

```java
// JDK 22. Main.java целиком. Запуск: java Main.java
import java.util.List;
class Main {
    record Point(int x, int y) {}

    static int parse(String s) {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException _) { return -1; }
    }

    public static void main(String[] args) {
        int count = 0;
        for (var _ : List.of("a", "b")) count++;
        Object p = new Point(4, 9);
        if (p instanceof Point(int x, _)) {
            System.out.println(count + ":" + x + ":" + parse("bad"));
        }
    }
}
```

Вывод `2:4:-1`. В `catch` и enhanced `for` подчёркивание объявляет переменную без имени. В record pattern `Point(int x, _)` оно сопоставляет компонент произвольного значения без привязки имени. Доступ к `x` сохраняется. Читать `_` как переменную нельзя, и его можно повторить там, где допустимы безымянные переменные или паттерны.

В try-with-resources можно объявить ресурс без имени, сохранив автоматический вызов `close()`. Например, этот метод печатает `body`, затем `closed`.

```java
static void resourceExample() throws Exception {
    try (AutoCloseable _ = () -> System.out.println("closed")) {
        System.out.println("body");
    }
}
```

В одной метке `case` можно объединить альтернативные паттерны без вводимых имён, например `case Point(_, _), Line(_, _) -> ...`, если в `switch` доступны оба подходящих record-типа.

С JDK 9 одиночный `_` перестал быть обычным идентификатором. Для JDK 21 нужен `javac --enable-preview --release 21 Main.java` и `java --enable-preview Main`. В JDK 22 возможность стандартная.

[JEP 443](https://openjdk.org/jeps/443) · [JEP 456](https://openjdk.org/jeps/456)

## Q13. Что такое Foreign Function & Memory API (JEP 454) и чем он лучше JNI?

```java
// JDK 22, macOS AArch64, LP64. Файл Main.java целиком.
// Запуск: java --enable-native-access=ALL-UNNAMED Main.java
import java.lang.foreign.*;
import static java.lang.foreign.ValueLayout.*;

class Main {
    public static void main(String[] args) throws Throwable {
        var linker = Linker.nativeLinker();
        try (var arena = Arena.ofConfined()) {
            var text = arena.allocateFrom("hello");
            var strlen = linker.downcallHandle(
                linker.defaultLookup().find("strlen").orElseThrow(),
                FunctionDescriptor.of(JAVA_LONG, ADDRESS));
            System.out.println((long) strlen.invokeExact(text));
        }
    }
}
```

Вывод `5`. В данном ABI `size_t` у `strlen` соответствует 64-битной целочисленной раскладке. Для другого ABI тип результата нужно проверить. `allocateFrom` размещает строку с нулевым терминатором. `Linker` строит `MethodHandle` по адресу символа и описанию сигнатуры. Флаг native access разрешает restricted downcall из unnamed module. Именованному модулю указывают его имя.

`MemorySegment` проверяет границы и срок жизни на стороне Java. Доступ к сегменту из `Arena.ofConfined()` после закрытия запрещён, как и доступ из чужого потока. При этом время жизни зависит от выбранной arena: `Arena.ofAuto()` управляется автоматически. Нативная функция выполняется по своему контракту. FFM не проверяет ABI за разработчика и не ограждает C-код от ошибок доступа. Для вызова существующей C-функции в примере не нужна JNI-обёртка. Выигрыш в производительности требует измерений.

FFM прошёл стадии incubator и preview. Начиная с JDK 22 API стандартный, `--enable-preview` для него не требуется.

[JEP 454](https://openjdk.org/jeps/454)

## Q14. (!) Что дают compact object headers (JEP 519)?

```bash
# 64-битные сборки OpenJDK HotSpot с поддержкой compact headers.
# Сравните JDK 24 и JDK 25. Для обоих заданы 8 байт выравнивания.
# В первом запуске нет -XX:+UnlockExperimentalVMOptions.
java -XX:ObjectAlignmentInBytes=8 -XX:+UseCompactObjectHeaders -version
```

В JDK 24 compact headers экспериментальны. Сначала указывают `-XX:+UnlockExperimentalVMOptions`, затем `-XX:+UseCompactObjectHeaders`. В JDK 25 вторую опцию можно применять самостоятельно. По умолчанию в 25 сохраняется обычная раскладка.

На поддерживаемом 64-битном HotSpot компактный заголовок занимает 64 бита. Обычный заголовок в этом сравнении занимает 96–128 бит. Компактная раскладка упаковывает указатель на класс в mark word. Размер всего объекта зависит от полей, специальных данных объекта, например длины массива, и выравнивания. Если обе раскладки округляются до одного размера, heap на таких объектах не уменьшится. Эффект по памяти и throughput измеряют на типичном профиле объектов.

[JEP 450](https://openjdk.org/jeps/450) · [JEP 519](https://openjdk.org/jeps/519)

## Q15. Что такое Generational Shenandoah (JEP 521)?

```bash
# OpenJDK HotSpot 25. Сборка и платформа поддерживают Shenandoah
# и флаг ShenandoahGCMode=generational. Настройки GC только из команд ниже.
# У сервиса много короткоживущих объектов и большой долгоживущий кэш.
# Сравните два запуска при одинаковой нагрузке и размере heap.
java -XX:+UseShenandoahGC -jar app.jar
java -XX:+UseShenandoahGC -XX:ShenandoahGCMode=generational -jar app.jar
```

В первой команде Shenandoah работает в однопоколенческом режиме. Во второй включается generational mode. Он позволяет чаще собирать молодое поколение и при этом реже выполнять работу по старому. Если основная масса объектов живёт недолго, это может снизить объём работы GC. Режим сам по себе не определяет расход CPU, throughput или длительность пауз. Для сравнения используйте одну поддерживаемую сборку, одинаковые JAR, heap, прогрев и профиль нагрузки. В обоих запусках проверьте выбранный режим по журналу `-Xlog:gc+init`. Затем сравните паузы, throughput и CPU по повторным прогонам.

Этот режим был экспериментальным в JDK 24. Для него перед флагом выбора режима требовался `-XX:+UnlockExperimentalVMOptions`. В JDK 25 он стал product feature, при этом значение по умолчанию не сменилось. Поддержка самого сборщика зависит от сборки HotSpot.

[JEP 404](https://openjdk.org/jeps/404) · [JEP 521](https://openjdk.org/jeps/521)

## Q16. Что произошло с ZGC в Java 23–24?

```bash
# Отдельные старты на HotSpot JDK 22, 23 и 24 с поддержкой ZGC.
# Каждый раз проверьте запуск по умолчанию для ZGC и явный минус.
java -XX:+UseZGC -Xlog:gc+init -version
java -XX:+UseZGC -XX:-ZGenerational -Xlog:gc+init -version
```

- **JDK 22:** при `-XX:+UseZGC` без второго флага используется non-generational ZGC. `-XX:+ZGenerational` включает поколенческий режим.
- **JDK 23:** при выборе ZGC поколенческий режим становится дефолтным. Минус пока переключает на deprecated non-generational режим.
- **JDK 24:** non-generational реализацию удалили. Оба знака `ZGenerational` дают предупреждение obsolete, выбор режима игнорируется. Поддерживаемый ZGC работает только в generational mode.

В JDK 25 HotSpot по-прежнему принимает устаревший флаг с предупреждением. Удалить его можно, сохранив явный `-XX:+UseZGC` там, где он нужен. Выбор режима ZGC зависит от версии, выбор самого GC зависит от настроек JVM.

[JEP 474](https://openjdk.org/jeps/474) · [JEP 490](https://openjdk.org/jeps/490)

## Q17. Что такое AOT class loading / Project Leyden (JEP 483)?

```bash
# OpenJDK HotSpot 24. Один и тот же локальный app.jar во всех командах.
# Приложение выполняет учебный запрос и само завершается; JAR не меняется.
java -XX:AOTMode=record -XX:AOTConfiguration=app.aotconf -jar app.jar
java -XX:AOTMode=create -XX:AOTConfiguration=app.aotconf -XX:AOTCache=app.aot -jar app.jar
java -XX:AOTCache=app.aot -jar app.jar
```

JEP 483 добавил в JDK 24 AOT class loading and linking. Первый запуск наблюдает за загрузкой и связыванием классов и записывает конфигурацию `app.aotconf`. Второй создаёт AOT cache `app.aot` на её основе. Третий стартует на HotSpot, где кэшированные классы доступны в загруженном и связанном виде. JVM и JIT продолжают работать. Кэш привязан к совместимой конфигурации запуска, артефактам и сборке JDK. Эффект зависит от того, какую часть пути старта покрыл тренировочный запуск.

Третий запуск в карточке использует режим `auto`. Если указанный файл отсутствует или несовместим, HotSpot может продолжить запуск без него. Диагностика зависит от сборки и настроек логирования. Для контрольной проверки на JDK 24 запустите `java -XX:AOTMode=on -XX:AOTCache=app.aot -jar app.jar`, затем поменяйте только путь на отсутствующий файл. С совместимым кэшем JVM запускает приложение. При недоступном для использования кэше в режиме `on` инициализация завершается ошибкой. Этот опыт проверяет использование кэша. Прирост скорости измеряют отдельно.

JDK 25 добавил сокращённую команду для первых двух шагов `java -XX:AOTCacheOutput=app.aot -jar app.jar`. Это управление кэшем HotSpot, у GraalVM Native Image другой артефакт и модель развертывания.

[JEP 483](https://openjdk.org/jeps/483) · [JEP 514](https://openjdk.org/jeps/514)

## Q18. Что такое Key Derivation Function API (JEP 510)?

```java
// OpenJDK 25 со штатным SunJCE. Main.java целиком.
// Массивы ниже синтетические, для локального прогона.
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KDF;
import javax.crypto.SecretKey;
import javax.crypto.spec.HKDFParameterSpec;

class Main {
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] secret = {1, 2, 3, 4};
        byte[] salt = {5, 6};
        byte[] info = {7, 8};
        KDF hkdf = KDF.getInstance("HKDF-SHA256", "SunJCE");
        AlgorithmParameterSpec params = HKDFParameterSpec.ofExtract()
            .addIKM(secret).addSalt(salt).thenExpand(info, 32);
        SecretKey derived = hkdf.deriveKey("AES", params);
        System.out.println(derived.getAlgorithm() + " " + derived.getEncoded().length);
    }
}
```

Входом служит исходный ключевой материал `secret`, соль и контекст `info`. На JDK 25 запуск `java Main.java` без preview печатает `AES 32`. SunJCE принимает заданные параметры, использует `info` на этапе expand и возвращает `SecretKey` с алгоритмом AES. При другом провайдере отдельно проверяют поддержку имени KDF, допустимые параметры деривации и совместимость выходного ключа с потребителем. В методе объявлено `throws GeneralSecurityException` для checked exceptions. Для генерации асимметричной пары нужен `KeyPairGenerator`. Параметры и алгоритм KDF в приложении определяет протокол. HKDF рассчитан на исходный ключевой материал и не заменяет специализированную функцию хеширования паролей.

KDF был preview в JDK 24 ([JEP 478](https://openjdk.org/jeps/478)) и стал стандартным в JDK 25 ([JEP 510](https://openjdk.org/jeps/510)). API расширяем через провайдеры. Для JDK 25 с подходящим провайдером preview-флаги не нужны.

[Javadoc KDF](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/javax/crypto/KDF.html) · [Провайдеры JDK 25](https://docs.oracle.com/en/java/javase/25/security/oracle-providers.html)

## Q19. Какие post-quantum алгоритмы добавили в Java 24 (ML-KEM, ML-DSA)?

```text
Тестовый стенд работает на JDK 24 со штатными провайдерами OpenJDK.
У протокола две роли: получить общий секрет для сеанса и проверить подпись
сообщения открытым ключом. Для каждой роли требуется выбрать добавленный
в этом выпуске стандартный алгоритм и соответствующий Java API.
```

- **ML-KEM**, FIPS 203, это механизм инкапсуляции ключей. Пара ключей создаётся через `KeyPairGenerator`, инкапсуляция и декапсуляция доступны через `javax.crypto.KEM`. Получившаяся сторонам общая секретная величина используется согласно протоколу.
- **ML-DSA**, FIPS 204, это алгоритм цифровой подписи. Подпись и проверка доступны через `java.security.Signature`. Пара ключей создаётся через `KeyPairGenerator`.

В локальном опыте на JDK 24 отправитель получает общий секрет и инкапсуляцию. Получатель передаёт инкапсуляцию декапсулятору со своим закрытым ключом. Проверяем только совпадение полученных ключей в процессе.

```java
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import javax.crypto.KEM;

class Main {
    public static void main(String[] args) throws Exception {
        var recipient = KeyPairGenerator.getInstance("ML-KEM").generateKeyPair();
        var kem = KEM.getInstance("ML-KEM");
        var sent = kem.newEncapsulator(recipient.getPublic()).encapsulate();
        var received = kem.newDecapsulator(recipient.getPrivate())
            .decapsulate(sent.encapsulation());
        System.out.println(MessageDigest.isEqual(sent.key().getEncoded(), received.getEncoded()));
    }
}
```

`java Main.java` печатает `true`. В протоколе между сторонами передаётся инкапсуляция. Ключ, возвращаемый каждому участнику локально, обрабатывается по правилам протокола.

Обе реализации доставлены в JDK 24 без preview. Наличие примитивов в JDK само по себе не включает постквантовый режим в TLS или любом другом протоколе. Его использование и совместимость со второй стороной зависят от реализации и конфигурации протокола. Подключение устойчивого к квантовым атакам механизма установления общего секрета помогает снизить риск будущего раскрытия записанного трафика.

[JEP 496](https://openjdk.org/jeps/496) · [JEP 497](https://openjdk.org/jeps/497)

## Q20. Что случилось со String Templates и почему их убрали?

```java
// Main.java целиком. Проверяем на JDK 22 и 23, каждый своим javac.
// Для каждого N: javac --enable-preview --release N Main.java
// После успешной компиляции: java --enable-preview Main
class Main {
    public static void main(String[] args) {
        String name = "Ada";
        System.out.println(STR."Привет, \{name}!");
    }
}
```

На JDK 22 с preview компилируется и печатает `Привет, Ada!`. На JDK 23 с preview этот исходник не компилируется. JDK 21 и 22 получили первый и второй preview. Предложение третьего preview отозвали, чтобы переработать дизайн. JDK 23–25 вышли без String Templates.

При миграции этот конкретный случай можно переписать как `"Привет, " + name + "!"` или `"Привет, %s!".formatted(name)`. Preview class files требуют matching feature release и соответствующего флага запуска, поэтому перенос включает пересборку исходников. Для прежних пользовательских processors следует отдельно перепроверять их контракт.

[JEP 430](https://openjdk.org/jeps/430) · [JEP 459](https://openjdk.org/jeps/459) · [JEP 465](https://openjdk.org/jeps/465) · [Обсуждение Amber](https://mail.openjdk.org/pipermail/amber-spec-experts/2024-April/004106.html)

## Q21. Что означает deprecation memory-access методов sun.misc.Unsafe (JEP 471)?

```text
Библиотека поддерживает JDK 23–25 и заменяет memory-access методы sun.misc.Unsafe.
Для элемента int[] вызывающий код должен применять атомарный режим доступа
напрямую, передавая массив и индекс как координаты. Вызов этого режима
через адаптер условием исключён.
В другой части нужен локальный off-heap буфер с явным завершением времени жизни.
Какой публичный API подходит для каждой операции?
```

При компиляции на JDK 23 методы доступа к памяти `sun.misc.Unsafe` помечены deprecated for removal. Начиная с JDK 24 по умолчанию первый их вызов вызывает предупреждение в рантайме. В JDK 25 этот режим сохраняется. `--sun-misc-unsafe-memory-access=debug` помогает найти место обращения с трассировкой. В пределах JDK 23–25 сами методы сохраняются.

Для прямого CAS на `int[]` создайте `VarHandle` через `MethodHandles.arrayElementVarHandle(int[].class)`. У `compareAndSet(array, index, expected, update)` массив и индекс задают координаты, остальные аргументы задают ожидаемое и новое значения.

Если интерфейс вызова допускает `MethodHandle`, готовый режим `COMPARE_AND_SET` можно адаптировать через `toMethodHandle`. Адаптер вызывает ту же атомарную операцию. Отдельные вызовы getter и setter образуют две операции, между которыми другой поток может изменить элемент. Сравните прямой и адаптированный вызовы на отдельных массивах с одинаковым начальным значением.

```java
static void comparePaths(int expected) throws Throwable {
    var handle = java.lang.invoke.MethodHandles.arrayElementVarHandle(int[].class);
    int[] direct = {7};
    int[] adapted = {7};
    var cas = handle.toMethodHandle(java.lang.invoke.VarHandle.AccessMode.COMPARE_AND_SET);
    boolean first = handle.compareAndSet(direct, 0, expected, 9);
    boolean second = (boolean) cas.invokeExact(adapted, 0, expected, 9);
    System.out.println(first + ":" + direct[0] + " " + second + ":" + adapted[0]);
}
```

При `expected = 7` получатся `true:9 true:9`, при `expected = 8` получатся `false:7 false:7`. В обоих случаях выбор интерфейса вызова сохраняет семантику CAS.

Для локального off-heap буфера подходит FFM. Буфер из `Arena.ofConfined()` привязан к потоку-владельцу и к сроку жизни arena. Try-with-resources даёт явную точку освобождения. Для переноса важно сверить ширину и выравнивание доступа, границы памяти и гарантии упорядочивания.

```java
static void bufferLifetime() {
    var layout = java.lang.foreign.ValueLayout.JAVA_INT;
    java.lang.foreign.MemorySegment buffer;
    try (var arena = java.lang.foreign.Arena.ofConfined()) {
        buffer = arena.allocate(layout);
        buffer.set(layout, 0, 42);
        System.out.println(buffer.get(layout, 0));
    }
    buffer.get(layout, 0); // IllegalStateException
}
```

[JEP 471](https://openjdk.org/jeps/471) · [JEP 498](https://openjdk.org/jeps/498) · [Javadoc VarHandle](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/invoke/VarHandle.html)

## Q22. (!) Как мигрировать с Java 21 на Java 25: на что смотреть?

```bash
# У сервиса на JDK 21 выбран non-generational ZGC.
# Сервис переносится на OpenJDK HotSpot 25 с поддержкой ZGC.
# Все прочие параметры и окружение совместимы. Проверяем старт JVM:
java -XX:+UseZGC -XX:-ZGenerational -version
```

В HotSpot 25 команда печатает предупреждение, что опция `ZGenerational` игнорируется, и завершается штатно. Если заменить минус на плюс, предупреждение сохраняется. Для миграции уберите оба варианта из конфигураций, оставив `-XX:+UseZGC` при намеренном выборе ZGC. Изменение режима GC требует замеров пауз, throughput и потребления памяти. Локальная проверка `-version` подтверждает только прием флагов.

Перед переносом пересоберите приложение на целевой версии, если использовались preview API или синтаксис. Проверьте зависимости на обращения к внутренним API и запускайте штатные тесты с нужными опциями. Для статической проверки JAR на конечном JDK подходят `jdeps --jdk-internals app.jar` и `jdeprscan --release 25 app.jar`. Эти отчёты не заменяют проверку рефлексивных вызовов и предупреждений в конкретном запуске. Отдельно проверьте совместимость CI/сборки и маршруты исполнения, использующие native access, агенты или виртуальные потоки.

При пересмотре обхода pinning сохраните исходную семантику блокировок. Scoped Values и compact headers можно оценивать отдельно от обязательных шагов миграции.

[JEP 490](https://openjdk.org/jeps/490) · [Oracle JDK 25 Migration Guide](https://docs.oracle.com/en/java/javase/25/migrate/)

---

## See also

- [Java 17-21](java-17-21-interview.md) — предыдущие LTS: records, sealed, pattern matching, virtual threads
- [Java Virtual Threads](java-virtual-threads-interview.md) — детали виртуальных потоков и пиннинга
- [Java Concurrency](java-concurrency-interview.md) — модель памяти, `synchronized`, `ReentrantLock`, `ThreadLocal`
- [Java Stream](java-stream-interview.md) — стримы и связь с gatherers
- [Java Pattern Matching](java-pattern-matching-interview.md) — record patterns и unnamed patterns
- [Java IO/NIO](java-io-nio-interview.md) — память, буферы, связь с FFM API
- [Java Modules](java-modules-interview.md) — JPMS и module import declarations
- [JVM](../../jvm/jvm-interview.md) — устройство HotSpot, заголовки объектов, GC
- [JVM Performance Tuning](../../performance/jvm-performance-tuning-interview.md) — GC-флаги, ZGC, Shenandoah, compact headers
- [GraalVM Native](../../jvm/graalvm-native-interview.md) — альтернативный путь ускорения старта vs Project Leyden
