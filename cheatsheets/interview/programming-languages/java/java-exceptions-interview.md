---
title: "Вопросы на собеседовании: Исключения в Java"
description: "Комплексное руководство по вопросам собеседования на тему Java Exceptions: иерархия исключений, checked vs unchecked, try-with-resources, кастомные исключения, обработка в многопоточном коде и best practices."
tags:
  - interview
  - programming-languages
  - java-exceptions-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Exceptions"
  - "Java Exceptions interview"
  - "Java Exceptions собеседование"
prerequisites:
  - "[java-exceptions](java-exceptions-interview.md)"
next: []
updated: "2026-05-27"
---
# Вопросы на собеседовании: Исключения в Java

Комплексное руководство по вопросам собеседования на тему `Java Exceptions` для `Senior Java Developer`. Включает иерархию исключений, механизмы обработки, `try-with-resources`, кастомные исключения, обработку в многопоточном коде, лямбдах и best practices.

## Полезные ссылки

### Официальная документация

- [Java Exceptions Tutorial](https://docs.oracle.com/javase/tutorial/essential/exceptions/) — официальный туториал Oracle
- [Throwable Hierarchy](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Throwable.html) — Javadoc иерархии `Throwable`
- [Java Exceptions Interview Questions (Baeldung)](https://www.baeldung.com/java-exceptions-interview-questions) — вопросы с ответами
- [Exception Handling in Java (Baeldung)](https://www.baeldung.com/java-exceptions) — обзор обработки исключений
- [Java Try with Resources (Baeldung)](https://www.baeldung.com/java-try-with-resources) — `try-with-resources` в деталях
- [Create a Custom Exception in Java (Baeldung)](https://www.baeldung.com/java-new-custom-exception) — создание кастомных исключений

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и классификация исключений**
- [Q1. (!) Что такое `Exception` и какова иерархия исключений в Java?](#q1--что-такое-exception-и-какова-иерархия-исключений-в-java)
- [Q2. Какова цель ключевых слов `throw` и `throws`?](#q2-какова-цель-ключевых-слов-throw-и-throws)
- [Q3. Как обработать `Exception` с помощью `try-catch-finally`?](#q3-как-обработать-exception-с-помощью-try-catch-finally)
- [Q4. Как поймать несколько `Exceptions`?](#q4-как-поймать-несколько-exceptions)
- [Q5. (!) В чём разница между `Checked` и `Unchecked Exception`?](#q5--в-чём-разница-между-checked-и-unchecked-exception)
- [Q6. (!) В чём разница между `Exception` и `Error`?](#q6--в-чём-разница-между-exception-и-error)
- [Q7. Какой `Exception` будет выброшен при выполнении следующего кода?](#q7-какой-exception-будет-выброшен-при-выполнении-следующего-кода)

**Цепочка, стек и иерархия**
- [Q8. Что такое `Exception Chaining`?](#q8-что-такое-exception-chaining)
- [Q9. (!) Что такое `Stacktrace` и как она связана с `Exception`?](#q9--что-такое-stacktrace-и-как-она-связана-с-exception)
- [Q10. Зачем создавать подклассы `Exception`?](#q10-зачем-создавать-подклассы-exception)
- [Q11. Каковы преимущества механизма `Exceptions`?](#q11-каковы-преимущества-механизма-exceptions)

**`try-with-resources` и управление ресурсами**
- [Q12. (!) Что такое `try-with-resources` и как он работает?](#q12--что-такое-try-with-resources-и-как-он-работает)
- [Q13. (!) Что такое `Suppressed Exceptions` в `try-with-resources`?](#q13--что-такое-suppressed-exceptions-в-try-with-resources)
- [Q14. Что такое `addSuppressed()` и `getSuppressed()`?](#q14-что-такое-addsuppressed-и-getsuppressed)

**Исключения в лямбдах и переопределении методов**
- [Q15. (!) Как выбросить `Exception` внутри лямбда-выражения?](#q15--как-выбросить-exception-внутри-лямбда-выражения)
- [Q16. Как переопределить метод, выбрасывающий `Exception`?](#q16-как-переопределить-метод-выбрасывающий-exception)
- [Q17. Будет ли компилироваться следующий код?](#q17-будет-ли-компилироваться-следующий-код)
- [Q18. Есть ли способ выбросить checked `Exception` из метода без `throws`?](#q18-есть-ли-способ-выбросить-checked-exception-из-метода-без-throws)

**Проектирование и кастомные исключения**
- [Q19. (!) Когда создавать кастомное исключение и как его правильно оформить?](#q19--когда-создавать-кастомное-исключение-и-как-его-правильно-оформить)
- [Q20. Когда использовать `RuntimeException` vs checked `Exception`?](#q20-когда-использовать-runtimeexception-vs-checked-exception)
- [Q21. (!) Как правильно проектировать иерархию исключений?](#q21--как-правильно-проектировать-иерархию-исключений)

**Порядок выполнения и подводные камни**
- [Q22. Что такое `try-catch-finally` и каков порядок выполнения?](#q22-что-такое-try-catch-finally-и-каков-порядок-выполнения)
- [Q23. Что произойдёт, если в `finally` есть `return`?](#q23-что-произойдёт-если-в-finally-есть-return)
- [Q24. Как перехватить все исключения (`catch Throwable`)?](#q24-как-перехватить-все-исключения-catch-throwable)

**Многопоточность и исключения**
- [Q25. (!) Как обработать исключения в многопоточном коде?](#q25--как-обработать-исключения-в-многопоточном-коде)
- [Q26. Что такое `UncaughtExceptionHandler`?](#q26-что-такое-uncaughtexceptionhandler)

**Логирование, тестирование и диагностика**
- [Q27. (!) Как правильно логировать исключения?](#q27--как-правильно-логировать-исключения)
- [Q28. Как тестировать код, выбрасывающий исключения?](#q28-как-тестировать-код-выбрасывающий-исключения)
- [Q29. Что такое `getCause()` и `initCause()`?](#q29-что-такое-getcause-и-initcause)

**Специальные типы и продвинутые темы**
- [Q30. Что такое `AssertionError` и когда использовать `assert`?](#q30-что-такое-assertionerror-и-когда-использовать-assert)
- [Q31. Как обработать `OutOfMemoryError` и `StackOverflowError`?](#q31-как-обработать-outofmemoryerror-и-stackoverflowerror)
- [Q32. Что такое `fail-fast` и `fail-safe` в контексте исключений?](#q32-что-такое-fail-fast-и-fail-safe-в-контексте-исключений)
- [Q33. Как обрабатывать исключения в `Spring` (`@ExceptionHandler`, `@ControllerAdvice`)?](#q33-как-обрабатывать-исключения-в-spring-exceptionhandler-controlleradvice)
- [Q34. Антипаттерны обработки исключений](#q34-антипаттерны-обработки-исключений)

**Продвинутые темы**
- [Q35. Как устроена цепочка исключений: `initCause()`, `getCause()`, `addSuppressed()`?](#q35-как-устроена-цепочка-исключений-initcause-getcause-addsuppressed)
- [Q36. Что такое multi-catch (Java 7): синтаксис и ограничения?](#q36-что-такое-multi-catch-java-7-синтаксис-и-ограничения)
- [Q37. Как работает try-with-resources с `AutoCloseable` и в каком порядке закрываются ресурсы?](#q37-как-работает-try-with-resources-с-autocloseable-и-в-каком-порядке-закрываются-ресурсы)
- [Q38. Как правильно создавать кастомные исключения и зачем нужен `serialVersionUID`?](#q38-как-правильно-создавать-кастомные-исключения-и-зачем-нужен-serialversionuid)
- [Q39. Как обрабатывать checked-исключения внутри лямбды?](#q39-как-обрабатывать-checked-исключения-внутри-лямбды)
- [Q40. Как правильно логировать исключения и что включать в сообщение?](#q40-как-правильно-логировать-исключения-и-что-включать-в-сообщение)
- [Q41. Сколько стоит создание исключения и почему `fillInStackTrace()` дорогой?](#q41-сколько-стоит-создание-исключения-и-почему-fillinstacktrace-дорогой)
- [Q42. Как организовать глобальную обработку исключений в Spring (`@ControllerAdvice`, `ProblemDetail`)?](#q42-как-организовать-глобальную-обработку-исключений-в-spring-controlleradvice-problemdetail)

---

## Q1. (!) Что такое `Exception` и какова иерархия исключений в Java?

Исключение (`Exception`) — это событие во время выполнения программы, которое прерывает нормальный поток инструкций (например, обращение к `null` или ошибка чтения файла). В Java любое исключение — это объект, и все они наследуются от класса `Throwable`, поэтому исключение можно создать, бросить, поймать и передать как обычный объект.

Условие. Расположите указанные типы в иерархии и определите, какие из них относятся к checked.

```mermaid
graph LR
    T["Throwable"]
    E["Exception"]
    R["RuntimeException"]
    I["IOException"]
    X["Error"]
```

Разбор иерархии:

```mermaid
graph TD
    Throwable["java.lang.Throwable"]
    Throwable --> Error["java.lang.Error"]
    Throwable --> Exception["java.lang.Exception"]

    Error --> OOM["OutOfMemoryError"]
    Error --> SOE["StackOverflowError"]
    Error --> NCDFE["NoClassDefFoundError"]

    Exception --> RE["RuntimeException<br/>(unchecked)"]
    Exception --> IOE["IOException<br/>(checked)"]
    Exception --> SQLE["SQLException<br/>(checked)"]

    RE --> NPE["NullPointerException"]
    RE --> IAE["IllegalArgumentException"]
    RE --> ISE["IllegalStateException"]
    RE --> AIOOBE["ArrayIndexOutOfBoundsException"]
    RE --> CCE["ClassCastException"]

    IOE --> FNFE["FileNotFoundException"]

    style Error fill:#f66,stroke:#333
    style RE fill:#fc9,stroke:#333
    style IOE fill:#9cf,stroke:#333
    style SQLE fill:#9cf,stroke:#333
```

Ключевые моменты:
- `Throwable` — корень иерархии; имеет два прямых наследника: `Error` и `Exception`
- `Error` — серьёзные проблемы JVM, от которых обычно невозможно восстановиться
- `RuntimeException` и `Error` со всеми их подклассами относятся к **unchecked**.
- `Throwable` и его подклассы вне этих двух веток относятся к **checked**. Для потенциально выбрасываемого checked-исключения компилятор требует подходящего обработчика или объявления в `throws`.

## Q2. Какова цель ключевых слов `throw` и `throws`?

Несмотря на похожие имена, это разные вещи: `throw` (действие) выбрасывает исключение прямо сейчас, а `throws` (декларация) лишь объявляет в сигнатуре, что метод может его выбросить.

**`throws`** объявляет в сигнатуре метода, что он может выбросить исключение. Вызывающий код должен перехватить объявленное checked-исключение или объявить его передачу дальше:

```java
public void readFile(String path) throws IOException {
    Files.readAllBytes(Path.of(path));
}
```

В одном объявлении можно перечислить несколько типов.

```java
void load(String path) throws IOException, SQLException {
    readFile(path);
    saveToDatabase(); // Метод объявляет throws SQLException.
}
```

**`throw`** — выбрасывает конкретный объект исключения, прерывая нормальный поток выполнения:

```java
public void setAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Возраст не может быть отрицательным: " + age);
    }
    this.age = age;
}
```

| Аспект | `throw` | `throws` |
|--------|---------|----------|
| Где используется | В теле метода | В сигнатуре метода |
| Что принимает | Объект исключения | Класс(ы) исключений |
| Количество | Одно исключение | Несколько через запятую |
| Обязательность | Программист решает | Нужен для checked-выброса наружу, если подходящий обработчик внутри метода отсутствует |

## Q3. Как обработать `Exception` с помощью `try-catch-finally`?

```java
try {
    String content = Files.readString(Path.of("config.yml"));
} catch (NoSuchFileException ex) {
    log.warn("Файл конфигурации не найден, используем значения по умолчанию", ex);
} catch (IOException ex) {
    log.error("Ошибка чтения конфигурации", ex);
} finally {
    log.info("Попытка чтения конфигурации завершена");
}
```

При завершении `try` по правилам языка `finally` выполняется после подходящего `catch`, если такой обработчик был вызван. Это распространяется на нормальный выход, `return` и неперехваченное исключение. Принудительное завершение JVM может прервать выполнение.

Правила:
- У обычного `try` должен быть хотя бы один `catch` или `finally`. У `try-with-resources` с объявленным ресурсом оба блока могут отсутствовать.
- Блоки `catch` проверяются последовательно — **дочерний тип должен стоять раньше родительского**, иначе ошибка компиляции
- В `try-finally` код очистки пишут вручную. Для `AutoCloseable` конструкция `try-with-resources` сама вызывает `close()` и обрабатывает сбой закрытия по правилам Q13.

## Q4. Как поймать несколько `Exceptions`?

Три способа:

**1. Несколько блоков `catch`** (порядок от более специфичного к общему):

```java
// Jackson 2.x, com.fasterxml.jackson.core.JsonParseException.
// parseAndSave объявляет IOException и SQLException.
// Этот фрагмент находится в методе с throws SQLException.
try {
    parseAndSave(data);
} catch (JsonParseException ex) {
    log.error("Невалидный JSON", ex);
} catch (IOException ex) {
    log.error("Ошибка ввода-вывода", ex);
}
```

**2. `Multi-catch` блок** (`Java 7+`) — один блок для нескольких несвязанных типов:

```java
try {
    parseAndSave(data);
} catch (JsonParseException | SQLException ex) {
    // ex неявно final; нельзя переприсвоить
    log.error("Ошибка обработки данных", ex);
}
```

**3. Общий `catch`** (антипаттерн — использовать осторожно):

```java
try {
    riskyOperation();
} catch (Exception ex) {
    // Перехватывает Exception и его подтипы, включая RuntimeException.
    log.error("Неожиданная ошибка", ex);
}
```

Фрагменты выполняются в методе, который объявляет оставшиеся checked-типы из `parseAndSave`. В Jackson 3 семейство `tools.jackson.core.JacksonException` стало unchecked, поэтому указанное родство с `IOException` относится к Jackson 2.x.

В `multi-catch` типы не могут быть связаны наследованием — `catch (IOException | FileNotFoundException ex)` не скомпилируется, т.к. `FileNotFoundException` — подкласс `IOException`.

## Q5. (!) В чём разница между `Checked` и `Unchecked Exception`?

Оцените компиляцию каждого метода отдельно. Затем определите поведение скомпилированного метода при вызове.

```java
void readConfig() {
    Files.readString(Path.of("app.conf"));
}

void process() {
    Objects.requireNonNull(null);
}
```

`readConfig` требует обработать или объявить `IOException`. `process` компилируется и при вызове выбрасывает `NullPointerException`.

| Критерий | `Checked Exception` | `Unchecked Exception` |
|----------|--------------------|-----------------------|
| Наследование | `Throwable` и его подклассы вне веток `RuntimeException` и `Error` | `RuntimeException` и `Error` с их подклассами |
| Проверка компилятором | Да — обязательно `try-catch` или `throws` | Нет — обработка опциональна |
| Типичная причина | Внешние условия (I/O, сеть, БД) | Ошибки программирования (логика, валидация) |
| Примеры | `IOException`, `SQLException`, `ClassNotFoundException` | `NullPointerException`, `IllegalArgumentException`, `ArrayIndexOutOfBoundsException` |
| Восстановимость | Определяется конкретной ошибкой и контрактом | Тоже определяется конкретной ошибкой и контрактом |

На собеседовании важно упомянуть дискуссию о checked exceptions: многие фреймворки (включая `Spring`) предпочитают unchecked-исключения для снижения boilerplate-кода. В `Kotlin`, например, checked exceptions вообще отсутствуют (подробнее в [вопросах по Kotlin Exceptions](../kotlin/kotlin-exceptions-interview.md)).

## Q6. (!) В чём разница между `Exception` и `Error`?

| Критерий | `Exception` | `Error` |
|----------|------------|---------|
| Наследование | `Throwable` → `Exception` | `Throwable` → `Error` |
| Восстановимость | Зависит от контракта и ситуации | Часто связаны с серьёзным сбоем среды |
| Источник | Логика приложения, внешние системы | JVM, системные ресурсы |
| Обработка | Рекомендуется | Не рекомендуется (кроме логирования) |

`catch (Exception e)` не перехватывает `Error`: это соседние ветки `Throwable`. Обработка `Exception` зависит от типа ошибки и возможностей вызывающего кода; `Error` обычно не перехватывают в бизнес-коде. При этом граница между «восстановимым» и «невосстановимым» не определяется одним только названием ветки.

Основные `Error`:
- **`OutOfMemoryError`** — JVM не может выделить память, `GC` не помогает
- **`StackOverflowError`** — переполнение стека (глубокая рекурсия)
- **`NoClassDefFoundError`** означает, что JVM не смогла получить определение класса, или что класс уже помечен ошибочным после неудачной инициализации. Во втором случае следующая попытка инициализации завершится этим типом.
- При первой неудачной инициализации выброшенный `Error` передаётся как есть. Другой `Throwable` JVM оборачивает в `ExceptionInInitializerError`, если может выделить объект обёртки.
- **`UnsupportedClassVersionError`** — `.class` файл скомпилирован более новой версией Java

```java
// Пример StackOverflowError — бесконечная рекурсия
public int factorial(int n) {
    return n * factorial(n - 1); // нет базового условия!
}
```

## Q7. Какой `Exception` будет выброшен при выполнении следующего кода?

```java
Integer[][] ints = {{1, 2, 3}, {null}, {7, 8, 9}};
System.out.println("value = " + ints[1][1].intValue());
```

Будет выброшен `ArrayIndexOutOfBoundsException`. Второй вложенный массив `{null}` содержит только один элемент (с индексом 0), а мы обращаемся к индексу 1 (`ints[1][1]`), который выходит за границы массива.

Обратите внимание: если бы обращение было к `ints[1][0].intValue()`, то был бы `NullPointerException`, т.к. `ints[1][0]` равно `null`.

## Q8. Что такое `Exception Chaining`?

Цепочка исключений (`Exception Chaining`) — оборачивание низкоуровневого исключения в более подходящее по уровню абстракции с сохранением исходного как причины. Так верхний слой получает осмысленное доменное исключение, но не теряет техническую первопричину. Оригинальное исключение передаётся как `cause`:

```java
public Order processOrder(OrderRequest request) {
    try {
        return repository.save(mapToOrder(request));
    } catch (DataAccessException ex) {
        throw new OrderProcessingException(
            "Не удалось сохранить заказ: " + request.getId(), ex
        );
    }
}
```

Преимущества:
- Сохраняется полный стек вызовов от первоначальной ошибки
- Верхний уровень видит доменное исключение, а не инфраструктурное
- Логгер выводит всю цепочку: основное → cause → cause of cause

Доступ к причине: `exception.getCause()` возвращает вложенное исключение.

Цепочка причин отличается от `multi-catch` и списка `suppressed` ошибок: эти механизмы решают другие задачи и не устанавливают `cause` автоматически.

## Q9. (!) Что такое `Stacktrace` и как она связана с `Exception`?

`Stack trace` — это снимок стека вызовов в момент создания исключения. Показывает цепочку вызовов методов от точки возникновения до корня потока:

```
com.app.OrderService.processOrder(OrderService.java:45)
com.app.OrderController.createOrder(OrderController.java:23)
...
java.lang.Thread.run(Thread.java:829)
```

Ключевые методы:
- `exception.getStackTrace()` — возвращает `StackTraceElement[]`
- `exception.printStackTrace()` — выводит в `System.err` (не использовать в production!)
- `exception.setStackTrace(StackTraceElement[])` — позволяет изменять стек (редко используется)

Полезные советы:
- По умолчанию стек захватывается при **создании** исключения (`new`), а не при `throw`; запись стека можно отключить
- Создание стека — **дорогая операция**; для исключений, которые бросаются часто, можно переопределить `fillInStackTrace()` и вернуть `this` для оптимизации
- Используйте `log.error("message", ex)` вместо `ex.printStackTrace()` — подробнее в [вопросах по логированию](../../logging/logging-interview.md)

## Q10. Зачем создавать подклассы `Exception`?

Создание подклассов (subclassing) нужно, когда:
1. Ни одно стандартное исключение не описывает ситуацию семантически точно
2. Нужно добавить дополнительный контекст (поля с кодами ошибок, ID ресурса и т.д.)
3. Нужна доменная иерархия для группировки ошибок

```java
public class PaymentException extends RuntimeException {
    private final String paymentId;
    private final ErrorCode errorCode;

    public PaymentException(String message, String paymentId, ErrorCode errorCode) {
        super(message);
        this.paymentId = paymentId;
        this.errorCode = errorCode;
    }

    public PaymentException(String message, String paymentId, ErrorCode errorCode, Throwable cause) {
        super(message, cause);
        this.paymentId = paymentId;
        this.errorCode = errorCode;
    }
    // getters
}
```

Выбирайте checked-тип, если контракт API должен обязать клиента **обработать или объявить** этот сбой. Возможность восстановления помогает принять решение. Unchecked-тип тоже можно обработать, если клиенту известна подходящая реакция.

## Q11. Каковы преимущества механизма `Exceptions`?

Исключения отделяют «что делаем» от «что делать при ошибке». Конкретные преимущества:

1. **Разделение логики и обработки ошибок** — основной код не засорён проверками возвращаемых кодов
2. **Распространение по стеку вызовов** — исключение автоматически поднимается до обработчика, не нужно передавать вручную
3. **Группировка по типам** — можно ловить `IOException` для всех I/O-ошибок, а не каждую по отдельности
4. **Проверка контракта**. Для checked-выброса требуется подходящий `catch` или объявление в `throws`.
5. **Информативность** — объект исключения несёт message, cause, stack trace

Компилятор проверяет наличие обработчика или декларации. Пустой `catch (IOException ignored) {}` вокруг вызова, объявляющего `throws IOException`, компилируется и может скрыть сбой.

## Q12. (!) Что такое `try-with-resources` и как он работает?

`try-with-resources` (`Java 7+`) — конструкция, которая автоматически закрывает ресурсы, реализующие интерфейс `AutoCloseable`, после выхода из блока `try`:

```java
try (BufferedReader reader = new BufferedReader(new FileReader("data.csv"));
     BufferedWriter writer = new BufferedWriter(new FileWriter("output.csv"))) {

    String line;
    while ((line = reader.readLine()) != null) {
        writer.write(transform(line));
        writer.newLine();
    }
}
```

```java
// Java 9+ — можно использовать effectively final переменные
BufferedReader reader = new BufferedReader(new FileReader("data.csv"));
try (reader) {  // reader — effectively final
    return reader.readLine();
}
```

В примере объявлены `reader` и `writer`. Определите, что произойдёт при выходе из тела и при ошибке создания второго ресурса.

После выхода из тела Java пытается вызвать `close()` для каждого успешно инициализированного ненулевого ресурса в обратном порядке. Если создание `writer` завершится исключением, закрывается уже созданный `reader`. При наличии основного исключения ошибки закрытия добавляются к нему как suppressed, если suppression включён.

```mermaid
graph LR
    A["data.csv"]
    B["output.csv"]
    C["transform(line)"]
```

Преимущества перед ручным `finally`:
- Нет boilerplate-кода проверки на `null` и вызова `close()`
- Попытка закрытия уже созданных ненулевых ресурсов даже при исключении
- Сохранение ошибок закрытия при включённом suppression

## Q13. (!) Что такое `Suppressed Exceptions` в `try-with-resources`?

Когда в блоке `try` возникает исключение И при закрытии ресурса (`close()`) тоже возникает исключение, основным остаётся исключение из тела. Ошибка `close()` добавляется к нему как **suppressed**, если у основного объекта `Throwable` не отключено подавление:

```java
public class FaultyResource implements AutoCloseable {
    public void doWork() {
        throw new RuntimeException("Ошибка в doWork");
    }

    @Override
    public void close() {
        throw new RuntimeException("Ошибка в close");
    }
}

try (var resource = new FaultyResource()) {
    resource.doWork();
}
```

В примере наружу выходит исключение с сообщением «Ошибка в doWork». Исключение «Ошибка в close» доступно через `getSuppressed()`. Попытка закрытия выполняется для успешно инициализированного ненулевого ресурса. Здесь два разных объекта. Если тело и `close()` выбрасывают один и тот же экземпляр, вызов `addSuppressed` с самим собой бросит `IllegalArgumentException`.

Доступ к suppressed:

```java
try {
    // ...
} catch (RuntimeException ex) {
    log.error("Основная ошибка: {}", ex.getMessage());
    for (Throwable suppressed : ex.getSuppressed()) {
        log.error("  Suppressed: {}", suppressed.getMessage());
    }
}
```

При ручном `finally` необработанное исключение из `close()` может затереть ошибку тела `try`. `try-with-resources` обычно сохраняет обе ошибки; при отключённом suppression у основного `Throwable` `getSuppressed()` останется пустым.

## Q14. Что такое `addSuppressed()` и `getSuppressed()`?

```text
Ресурсы уже инициализированы, порядок попыток закрытия задан списком.
R1.close() бросает AssertionError E со включённым suppression.
R2.close() бросает тот же объект E.
R3.close() бросает отдельный IOException F.
Ручная очистка должна попытаться закрыть каждый ресурс. Ошибку E нужно
передать наружу как причину обёртки. Где искать дополнительный сбой F?
```

`addSuppressed(Throwable)` присоединяет побочную ошибку к выбранному объекту, а `getSuppressed()` читает его список. В трансляции `try-with-resources` при сбое закрытия на фоне основной ошибки вызывается `addSuppressed`. Чтение списка выполняет прикладной код или средство диагностики.

```java
static void closeAll(List<AutoCloseable> resources) {
    Throwable primary = null;
    for (AutoCloseable resource : resources) {
        try {
            resource.close();
        } catch (Throwable failure) {
            if (primary == null) {
                primary = failure;
            } else if (primary != failure) {
                primary.addSuppressed(failure);
            }
        }
    }
    if (primary != null) {
        throw new RuntimeException("Ошибка закрытия ресурсов", primary);
    }
}
```

Это политика учебной границы очистки. Метод принимает список ненулевых ресурсов в порядке закрытия и пытается завершить обход после каждого сбоя, включая `Error`. Повтор того же объекта не добавляет новой информации. Проверка идентичности защищает от self-suppression. В заданной трассе `wrapper.getSuppressed()` пуст, а `wrapper.getCause().getSuppressed()` содержит `F`. При отключённом suppression список причины останется пустым. При критическом отказе среды даже диагностика и следующие попытки закрытия могут оказаться невозможными.

## Q15. (!) Как выбросить `Exception` внутри лямбда-выражения?

Стандартные функциональные интерфейсы (`Function`, `Consumer`, `Supplier`) **не объявляют checked exceptions** в сигнатуре. Поэтому:

**Unchecked — работают напрямую:**

```java
List<Integer> numbers = List.of(3, 9, 7, 0, 10);
numbers.forEach(i -> {
    if (i == 0) {
        throw new IllegalArgumentException("Ноль недопустим");
    }
    System.out.println(100 / i);
});
```

**Checked — нужен обходной путь.** Три подхода:

1. **Обернуть в unchecked внутри лямбды:**
```java
files.forEach(path -> {
    try {
        Files.readString(path);
    } catch (IOException e) {
        throw new UncheckedIOException(e); // стандартный враппер
    }
});
```

2. **Создать свой функциональный интерфейс с `throws`:**
```java
@FunctionalInterface
public interface CheckedConsumer<T> {
    void accept(T t) throws Exception;
}

public static <T> Consumer<T> unchecked(CheckedConsumer<T> consumer) {
    return t -> {
        try {
            consumer.accept(t);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    };
}

// Использование
files.forEach(unchecked(path -> Files.readString(path)));
```

3. **Sneaky throws** (трюк со стиранием типов — см. Q18)

Для `Consumer<Path>` компилятор отклонит и `path -> Files.readString(path)`, и `Files::readString`. Если цель имеет метод `void accept(Path path) throws IOException`, обе формы допустимы. Проверяется `throws` целевого метода.

Подробнее о лямбдах — в [вопросах по Java 8](java-8-interview.md).

## Q16. Как переопределить метод, выбрасывающий `Exception`?

Какие из трёх переопределений компилируются? Оцените каждый класс отдельно вместе с `Parent`.

```java
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

class Parent {
    void process() throws IOException { }
}

class ChildA extends Parent {
    @Override
    void process() throws FileNotFoundException { }
}

class ChildB extends Parent {
    @Override
    void process() throws Exception { }
}

class ChildC extends Parent {
    @Override
    void process() throws SQLException { }
}
```

**Разбор.** `ChildA` компилируется, поскольку `FileNotFoundException` наследует `IOException`. В `ChildB` объявлен более широкий checked-тип `Exception`, а в `ChildC` — checked-тип из другой ветки. Оба переопределения компилятор отклоняет.

В этом примере каждое checked-исключение переопределения должно совпадать с типом из `throws` родительского метода или быть его подтипом. Дочерний метод может убрать `throws` или объявить unchecked-исключение. Если у родительского метода нет checked-исключений, дочерний метод не может их добавить. Поэтому код, вызывающий метод через ссылку типа `Parent`, по-прежнему может ограничиться обработкой `IOException`. [JLS §8.4.8.3](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.8.3)

Это связано с принципом подстановки Лисков (LSP) — подробнее в [вопросах по Java OOP](java-oop-interview.md).

## Q17. Будет ли компилироваться следующий код?

```java
void doSomething() {
    throw new RuntimeException(new Exception("Chained Exception"));
}
```

**Да**, код компилируется. `RuntimeException` — unchecked, поэтому не требует `throws` в сигнатуре. Внутренний `Exception` передаётся как `cause` через конструктор `RuntimeException(Throwable cause)` — это обычная цепочка исключений. Компилятор проверяет только тип **выбрасываемого** исключения, а не его причины.

## Q18. Есть ли способ выбросить checked `Exception` из метода без `throws`?

Компилируется ли этот класс? Если вызвать `methodWithoutThrows()`, какой фактический тип будет у выброшенного исключения?

```java
import java.io.IOException;

class Example {
    @SuppressWarnings("unchecked")
    public static <T extends Throwable> void sneakyThrow(Throwable ex) throws T {
        throw (T) ex;
    }

    public void methodWithoutThrows() {
        sneakyThrow(new IOException("Read failed"));
    }
}
```

**Разбор.** Код компилируется. Аргумент имеет формальный тип `Throwable` и не задаёт нижнюю границу для `T`. При разрешении переменной типа, участвующей в `throws`, с верхней границей `Throwable` компилятор в данном вызове выводит `RuntimeException`. Поэтому `methodWithoutThrows()` не обязан объявлять checked-исключение. [JLS §18.4](https://docs.oracle.com/javase/specs/jls/se25/html/jls-18.html#jls-18.4)

Стирание `T` здесь даёт `Throwable`. Приведение `(T) ex` не превращает переданный объект в `RuntimeException`. Вызов выбрасывает исходный `IOException`. [JLS §4.6](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.6)

Этот приём называют **sneaky throw**. Его используют, например, в Lombok `@SneakyThrows`. В прикладном коде он скрывает checked-исключение из контракта вызова.

## Q19. (!) Когда создавать кастомное исключение и как его правильно оформить?

**Когда создавать:**
- Нужна доменная семантика (например, `OrderNotFoundException`, `InsufficientFundsException`)
- Нужно передать дополнительный контекст (коды ошибок, ID ресурсов)
- Стандартные исключения недостаточно точно описывают ситуацию

**Правила оформления:**

```java
public class OrderNotFoundException extends RuntimeException {

    private final String orderId;

    // Передаём контекст и сохраняем причину при оборачивании
    public OrderNotFoundException(String orderId) {
        super("Заказ не найден: " + orderId);
        this.orderId = orderId;
    }

    public OrderNotFoundException(String orderId, Throwable cause) {
        super("Заказ не найден: " + orderId, cause);
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}
```

**Рекомендации по оформлению:**
- Суффикс `Exception` в имени класса — узнаваемость с первого взгляда
- Наследовать от наиболее подходящего типа, а не просто от `Exception`
- Предусмотреть передачу `Throwable cause`, если исключение будет оборачивать другую ошибку
- Сделать поля контекста `final`; `Throwable` уже реализует `Serializable`
- Не создавать слишком глубокую иерархию — обычно достаточно 1-2 уровней
- Переиспользовать стандартные исключения (`IllegalArgumentException`, `IllegalStateException`) где уместно, а не плодить свои на каждый чих

## Q20. Когда использовать `RuntimeException` vs checked `Exception`?

Выбирайте checked-тип, если контракт должен потребовать от вызывающего кода **обработать или объявить** сбой. Возможная реакция клиента, например повтор операции или fallback, помогает обосновать выбор. Unchecked-тип подходит, когда такой обязанности на уровне компиляции нет.

| Критерий | Checked `Exception` | `RuntimeException` |
|----------|---------------------|--------------------|
| Когда | Контракт требует обработать или объявить сбой | Обязательная обработка в сигнатуре не нужна |
| Примеры | `IOException`, `SQLException` | `NullPointerException`, `IllegalArgumentException` |
| Тренд индустрии | Реже в новых API | Чаще — `Spring`, `Hibernate`, `Kotlin` |
| `throws` в сигнатуре | Обязательно | Нет |

В Spring многие доменные исключения имеют тип **unchecked**. Клиент checked-API может передать сбой дальше через `throws`. Выбор типа сам по себе ничего не говорит о безопасности повтора.

## Q21. (!) Как правильно проектировать иерархию исключений?

Хорошая иерархия исключений отражает домен, а не технические детали реализации, и позволяет вызывающему коду ловить ошибки на нужном уровне обобщения. Базовые правила:

1. **Наследоваться от подходящего базового типа** — не от `Exception` напрямую, если есть более точный. Это даёт вызывающему коду возможность ловить как конкретный подтип, так и общий предок одним `catch`.
2. **Включать контекст** — сообщение, cause, дополнительные поля (ID ресурса, код ошибки). Чем больше контекста несёт исключение, тем меньше времени уходит на разбор инцидента.
3. **Документировать `@throws`** в Javadoc — чтобы вызывающий код знал, что и при каких условиях может прилететь.
4. **Переиспользовать стандартные** где уместно:
   - `IllegalArgumentException` — невалидный аргумент
   - `IllegalStateException` — объект в неправильном состоянии
   - `UnsupportedOperationException` — операция не поддерживается
   - `NullPointerException` при нарушении требования к ненулевой ссылке
5. **Не создавать исключение на каждую ошибку** — группировать по смыслу, иначе иерархия раздувается и теряет ценность
6. **Именование**: `<Причина>Exception` — `OrderNotFoundException`, `PaymentDeclinedException`

Helpful NPE появились в HotSpot JDK 14 и включены по умолчанию с JDK 15. Это касается подходящих исключений, созданных JVM. У явного `Objects.requireNonNull` действуют его собственные перегрузки для сообщения.

Типичный шаблон — абстрактный базовый класс домена и конкретные подтипы под него. Тогда вызывающий код выбирает уровень детализации сам: ловит конкретный подтип, если умеет его обработать отдельно, либо общий предок — для единообразной реакции на любую ошибку домена.

```text
PaymentException имеет подтипы PaymentDeclinedException,
InsufficientFundsException и PaymentTimeoutException.
Declined и InsufficientFunds означают окончательный отказ этой операции.
Timeout означает, что ответ потерян: деньги уже могли списать.
До первого запроса сохранён идентификатор операции. Провайдер позволяет
проверить состояние по нему. Для одинаковых запросов с одним ключом
дедупликация действует только в документированном окне провайдера.
Как различить реакцию клиента на эти сбои?
```

```java
try {
    paymentService.charge(operation); // Ключ и параметры сохранены заранее.
} catch (InsufficientFundsException ex) {
    notifyUser("Недостаточно средств");
} catch (PaymentDeclinedException ex) {
    recordDecline(operation, ex);
} catch (PaymentTimeoutException ex) {
    scheduleReconciliation(operation, ex);
} catch (PaymentException ex) {
    throw new PaymentProcessingException("Сбой обработки платежа", ex);
}
```

Сверка читает состояние исходной операции. Подтверждённое списание фиксируют без нового запроса на списание. Пока исход неизвестен, повтор той же операции допустим только с теми же параметрами и сохранённым ключом в пределах гарантии провайдера. Если гарантии уже нет, операция остаётся на сверке. Новый ключ не устраняет риск повторного списания. Общий `catch` здесь сохраняет причину и передаёт неожиданный сбой владельцу обработки.

## Q22. Что такое `try-catch-finally` и каков порядок выполнения?

Порядок выполнения:

Сначала выполняется `try`. При исключении выбирается подходящий `catch`; после его обработки выполняется `finally`. Если обработчик не найден, `finally` всё равно выполняется, а затем исключение передаётся вызывающему коду. При обычном завершении `try` блок `finally` также выполняется.



```java
public String readFirstLine(String path) {
    BufferedReader reader = null;
    try {
        reader = new BufferedReader(new FileReader(path));
        return reader.readLine();
    } catch (IOException ex) {
        log.error("Ошибка чтения", ex);
        return "default";
    } finally {
        if (reader != null) {
            try { reader.close(); } catch (IOException ignored) {
                // Для разбора порядка: диагностика закрытия здесь теряется.
            }
        }
    }
}
```

Если чтение и закрытие завершатся сбоем, пример вернёт `"default"`, а в журнал попадёт только ошибка чтения. Пустой обработчик демонстрирует порядок исполнения. Для рабочего кода нужно определить политику диагностики очистки.

Начиная с `Java 7`, предпочтительнее использовать `try-with-resources` (см. Q12).

## Q23. Что произойдёт, если в `finally` есть `return`?

> [!quiz-input]
>
> ```java
> public int getValue() {
>     try {
>         return 1;
>     } finally {
>         return 2;
>     }
> }
>
> public int getValueAfterFailure() {
>     try {
>         throw new RuntimeException("Ошибка!");
>     } finally {
>         return 0;
>     }
> }
> ```

`return` из `finally` задаёт новый выход из метода. Оба метода компилируются. Компилятор с `-Xlint:finally` предупреждает, что такой блок `finally` не может завершиться нормально.

В `getValue()` выражение `1` вычисляется до входа в `finally`. Результат ещё не передан вызывающему коду, поэтому вызов заканчивается возвратом `2`. В `getValueAfterFailure()` `return 0` вытесняет ожидающий выброс `RuntimeException`. Это то же правило завершения, которое применяется к выходу из `try` или `catch`. [JLS 26 §14.20.2](https://docs.oracle.com/en/java/javase/26/docs/specs/jls/jls-14.html#jls-14.20.2).

Для самопроверки замените во втором методе только `return 0` на `closed++`, где `closed` равно `0` перед вызовом. Сначала предскажите, что получит вызывающий код и каким станет счётчик. После нормально завершившегося `finally` наружу выйдет исходный `RuntimeException`, а `closed` станет `1`.

Оставляйте в `finally` действия по очистке. Возврат значения при ожидаемом сбое оформляйте в соответствующем `catch`.

## Q24. Как перехватить все исключения (`catch Throwable`)?

`catch (Throwable t)` перехватывает и `Exception`, и `Error`, поскольку оба наследуют `Throwable`. Это максимально широкий перехват, уместный на отдельных границах системы, где можно зафиксировать сбой или управлять завершением:

```java
try {
    riskyOperation();
} catch (Throwable t) {
    try {
        log.error("Сбой на границе выполнения задачи", t);
    } finally {
        throw t;
    }
}
```

Сигнатура метода должна учитывать checked-исключения из `riskyOperation()`. Логирование здесь выполняется по возможности. Даже при сбое диагностики этот пример передаёт исходный объект дальше.

**Когда допустимо ловить `Throwable`:**
- В верхнеуровневом обработчике потока (логирование перед завершением)
- В фреймворках (контейнер сервлетов, `Spring`)
- В `UncaughtExceptionHandler`

**Когда НЕ надо:**
- В обычном бизнес-коде — ловить конкретные типы
- Нельзя считать, что перехват `OutOfMemoryError` или `StackOverflowError` сам по себе восстановил корректное состояние

Правило: в бизнес-логике ловите `Exception` или конкретные подтипы; `Throwable` — только на границах системы.

## Q25. (!) Как обработать исключения в многопоточном коде?

Исключение в потоке **не пробрасывается** в создавший его поток — каждый поток имеет свой стек. Способы обработки:

**1. `Thread.setUncaughtExceptionHandler`** — для «сырых» потоков. Он задаёт обработчик типа `UncaughtExceptionHandler`:

```java
Thread thread = new Thread(() -> {
    throw new RuntimeException("Ошибка в потоке");
});
thread.setUncaughtExceptionHandler((t, ex) ->
    log.error("Необработанное исключение в потоке {}: {}", t.getName(), ex.getMessage(), ex)
);
thread.start();
```

**2. `Future.get()`** — через `ExecutorService`:

```java
// Java 21. Метод владеет пулом и закрывает его при выходе.
try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
    Future<String> future = executor.submit(() -> {
        throw new IOException("Ошибка I/O");
    });
    try {
        String result = future.get();
        process(result);
    } catch (ExecutionException ex) {
        log.error("Задача завершилась с ошибкой", ex.getCause());
    } catch (InterruptedException ex) {
        future.cancel(true);
        Thread.currentThread().interrupt();
    }
}
```

`ExecutionException.getCause()` содержит сбой задачи. `InterruptedException` относится к ожидающему потоку. Отмена с прерыванием запрашивает остановку задачи. Задача должна сотрудничать с отменой, иначе закрытие пула может ждать её завершения.

**3. `CompletableFuture`**. Обработка сбоя по стадиям:

```java
CompletableFuture<Void> completion = CompletableFuture
    .supplyAsync(() -> riskyOperation())
    .exceptionally(ex -> {
        log.error("Ошибка получения результата", ex);
        return fallbackValue;
    })
    .thenAccept(result -> process(result));

completion.join(); // На границе, которая наблюдает итог всей цепочки.
```

Если упадёт `process(result)`, стадия `thenAccept` завершится исключением. Предыдущий `exceptionally` этот сбой не обработает. В данном примере `join()` передаёт сбой завершившейся стадии через `CompletionException`.

Подробнее — в [вопросах по Java Concurrency](java-concurrency-interview.md).

## Q26. Что такое `UncaughtExceptionHandler`?

`Thread.UncaughtExceptionHandler` получает исключение, которое не поймали внутри потока. JVM вызывает его перед тем, как поток умрёт, давая шанс залогировать ошибку, отправить алерт или записать метрику. Для потока без собственного обработчика JVM обращается к его группе.

```java
// Резервный обработчик на уровне процесса.
Thread.setDefaultUncaughtExceptionHandler((thread, ex) -> {
    log.error("FATAL: Необработанное исключение в потоке '{}': {}",
        thread.getName(), ex.getMessage(), ex);
    // Можно отправить алерт, записать метрику и т.д.
});
```

JVM вызывает обработчик конкретного потока или его `ThreadGroup`. Стандартная реализация группы делегирует родительской группе. В корне она передаёт сбой обработчику по умолчанию, если он задан. Без такого обработчика корневая группа пишет в `System.err`, кроме случая `ThreadDeath`. Переопределённая группа может реализовать свою политику.

## Q27. (!) Как правильно логировать исключения?

```java
void handleOrder(long orderId) {
    try {
        orderService.process(orderId);
    } catch (OrderProcessingException exception) {
        // Точка обработки сбоя.
    }
}
```

**Разбор примеров:**

```java
// ПРАВИЛЬНО — передаём исключение как последний аргумент
log.error("Ошибка обработки заказа orderId={}", orderId, exception);

// НЕПРАВИЛЬНО — теряется stack trace!
log.error("Ошибка: " + exception.getMessage());

// НЕПРАВИЛЬНО — конкатенация строк (performance)
log.error("Ошибка: " + exception);

// НЕПРАВИЛЬНО — printStackTrace() вместо логгера
exception.printStackTrace(); // идёт в System.err, не в лог-файл
```

| Уровень | Когда использовать |
|---------|-------------------|
| `ERROR` | Неожиданные ошибки, требующие внимания |
| `WARN` | Ожидаемые ошибки: retry, fallback |
| `DEBUG` | Бизнес-валидация, информационные |

**Антипаттерны:**
- «Проглотить» исключение: пустой `catch` без логирования
- Логировать И пробрасывать — двойное логирование одной ошибки
- Логировать только `getMessage()` без стек-трейса

Подробнее — в [вопросах по логированию](../../logging/logging-interview.md).

## Q28. Как тестировать код, выбрасывающий исключения?

**JUnit 5 — `assertThrows`:**

```text
В изолированной фикстуре заказ A42 отсутствует.
Контракт: orderService.findById("A42") выбрасывает OrderNotFoundException
с orderId "A42". Ошибка подготовки или сбой репозитория другого типа
должны привести к падению теста.
Выберите проверку, которая различит эти исходы.
```

```java
@Test
void shouldThrowWhenOrderNotFound() {
    var exception = assertThrows(OrderNotFoundException.class,
        () -> orderService.findById("A42"));

    assertEquals("A42", exception.getOrderId());
}
```

`assertThrows` принимает также подтип. Для контракта на точный тип есть `assertThrowsExactly`, начиная с JUnit Jupiter 5.8. Подготовка фикстуры должна выполняться до assertion.

**AssertJ — более выразительный синтаксис:**

```java
@Test
void shouldThrowWhenInvalidInput() {
    assertThatThrownBy(() -> service.process(null))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("не может быть null")
        .hasNoCause();
}

// Или через catchThrowable
Throwable thrown = catchThrowable(() -> service.process(null));
assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
```

Проверка причины полезна, когда операция оборачивает инфраструктурный сбой. В этой фикстуре репозиторий бросает конкретный `SQLException databaseFailure`.

```java
assertThatThrownBy(() -> orderService.loadOrder("A42"))
    .isInstanceOf(OrderProcessingException.class)
    .satisfies(error -> assertThat(error.getCause()).isSameAs(databaseFailure));
```

**Проверка, что исключение НЕ выбрасывается:**

```java
@Test
void shouldNotThrow() {
    assertDoesNotThrow(() -> service.process(validInput));
}
```

Подробнее о тестировании — в [вопросах по модульному тестированию](../../testing/unit-testing-interview.md).

## Q29. Что такое `getCause()` и `initCause()`?

Это два метода `Throwable` для работы с причиной (cause) в цепочке исключений: `getCause()` — читает причину, `initCause()` — устанавливает её. Идя по `getCause()`, можно дойти от верхнеуровневого доменного исключения до самого первого технического сбоя:

```java
// getCause() — получить причину
try {
    processOrder();
} catch (OrderProcessingException ex) {
    Throwable cause = ex.getCause();
    if (cause != null && cause.getCause() != null) {
        log.error("Два уровня причин при загрузке заказа", cause.getCause());
    } else {
        log.error("Сбой загрузки заказа", ex);
    }
}

// initCause() — установить причину (один раз!)
IOException ioEx = new IOException("Ошибка чтения");
ioEx.initCause(new DiskFailureException("Диск повреждён"));
// Повторный вызов initCause() бросит IllegalStateException
```

Предпочтительнее использовать конструктор с `Throwable cause` вместо `initCause()`. Если причина ещё не инициализирована, `getCause()` возвращает `null` и `initCause()` ещё доступен. Если причина была явно задана как `null`, чтение даёт тот же результат, но `initCause()` уже бросит `IllegalStateException`. Метод `initCause()` существует для обратной совместимости с исключениями, у которых нет конструктора с `cause`.

## Q30. Что такое `AssertionError` и когда использовать `assert`?

`AssertionError` — наследник `Error`, выбрасывается при нарушении assert-условия:

```java
public void processAge(int age) {
    assert age >= 0 : "Возраст не может быть отрицательным: " + age;
    // ...
}
```

Ключевые моменты:
- По умолчанию assertions **отключены** в JVM; включаются флагом `-ea` (`-enableassertions`)
- Используются для **инвариантов** и **внутренних допущений** (не для проверки входных данных!)
- В тестах используется `assert` из JUnit/AssertJ, а не `assert` из языка
- **Не заменяют** валидацию аргументов — для этого `Objects.requireNonNull()`, `IllegalArgumentException`

```java
// НЕ использовать assert для проверки аргументов публичного API!
public void setName(String name) {
    // НЕПРАВИЛЬНО: assert name != null;
    // ПРАВИЛЬНО:
    Objects.requireNonNull(name, "name must not be null");
}
```

## Q31. Как обработать `OutOfMemoryError` и `StackOverflowError`?

Оба наследуют `Error` и обычно сигнализируют о серьёзных проблемах, не решаемых в runtime.

**`OutOfMemoryError`:**
- Не ловить в бизнес-коде — после OOM состояние JVM непредсказуемо
- При исчерпании Java heap сопоставьте метрики и heap dump. В HotSpot для поддерживаемых отказов выделения в Java heap включают `-XX:+HeapDumpOnOutOfMemoryError`.
- Для нативного исчерпания, например ошибки создания потока, смотрите число потоков, лимиты ОС и потребление памяти процесса. Для памяти HotSpot можно заранее включить Native Memory Tracking. Увеличение `-Xmx` не устраняет эти причины и может сократить запас нативной памяти.
- Подробнее — в [вопросах по управлению памятью](../../performance/memory-management-interview.md)

**`StackOverflowError`:**
- Причина: слишком глубокая рекурсия (обычно бесконечная)
- Исправление: добавить базовый случай рекурсии, заменить на итеративный алгоритм
- Увеличить стек потока: `-Xss` (временная мера)

```java
// Рекурсия с базовым случаем и входом 0..12.
public int factorial(int n) {
    if (n < 0 || n > 12) throw new IllegalArgumentException("n outside 0..12");
    if (n <= 1) return 1;        // базовый случай!
    return n * factorial(n - 1);
}
```

Граница 12 учитывает диапазон `int`: `13!` в него не помещается. Ограничение входа также ограничивает глубину этой рекурсии. На верхней границе сбой можно зафиксировать по возможности и завершить единицу работы.

## Q32. Что такое `fail-fast` и `fail-safe` в контексте исключений?

Это две противоположные стратегии реакции на некорректное состояние. **Fail-fast** падает с исключением сразу, как только обнаружена проблема, — чтобы баг всплыл как можно раньше и ближе к причине. **Fail-safe** наоборот старается продолжить работу, не роняя процесс, жертвуя строгостью ради доступности.

| Критерий | `Fail-fast` | `Fail-safe` |
|----------|------------|-------------|
| Поведение | При ошибке немедленно бросить исключение | Продолжить работу, избежав сбоя |
| Пример в коллекциях | Итератор `ArrayList` обнаруживает структурные изменения по возможности (best effort) | `CopyOnWriteArrayList` — работает с копией |
| Пример в API | `Objects.requireNonNull()` в начале метода | Возврат default-значения или `Optional.empty()` |
| Когда использовать | Баги должны обнаруживаться рано | Доступность важнее строгой корректности |

```java
// Fail-fast: валидация аргументов в начале метода
public void createUser(String email, String name) {
    Objects.requireNonNull(email, "email");
    Objects.requireNonNull(name, "name");
    if (!email.contains("@")) {
        throw new IllegalArgumentException("Невалидный email: " + email);
    }
    // ... основная логика только после проверок
}

// Fail-fast в коллекциях
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
Iterator<String> iterator = list.iterator();
list.remove("b");
iterator.next();
```

Для этого фрагмента `ArrayList` в OpenJDK проверяет структурное изменение в `next()` и выбрасывает `ConcurrentModificationException`. Fail-fast диагностика работает по принципу best effort. На неё нельзя опираться для корректности программы или синхронизации потоков.

Рекомендация: в бизнес-логике — **fail-fast** (обнаруживать баги рано); на границах системы — **fail-safe** с логированием (не ронять весь сервис из-за одного запроса).

## Q33. Как обрабатывать исключения в `Spring` (`@ExceptionHandler`, `@ControllerAdvice`)?

```java
// Spring MVC 6.2. OrderNotFoundException принимает Long (см. Q38).
// GET /api/orders/42: сервис возвращает Optional.empty().
// Отдельно: сервис может выбросить ResponseStatusException(404),
// а запрос PUT на этот путь не поддерживается.
@RestController
class OrderController {
    private final OrderService orderService;

    OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/api/orders/{id}")
    Order getOrder(@PathVariable("id") Long id) {
        return orderService.findById(id)
            .orElseThrow(() -> new OrderNotFoundException(id));
    }
}
```

Обработчик в контроллере подходит для локального контракта. `@RestControllerAdvice` позволяет применить общее HTTP-сопоставление к нескольким контроллерам. В примере ниже 404 относится к отсутствующему заказу, а 500 формируется для явно выделенного неожиданного сбоя сервиса. Такой тип стоит вводить в адаптере для известной категории сбоев, сохраняя причину.

```java
@RestControllerAdvice
class OrderAdvice {
    private static final Logger log = LoggerFactory.getLogger(OrderAdvice.class);

    @ExceptionHandler(OrderNotFoundException.class)
    ResponseEntity<OrderError> handleNotFound(OrderNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new OrderError("order-not-found", ex.getOrderId()));
    }

    @ExceptionHandler(OrderServiceFailure.class)
    ResponseEntity<OrderError> handleUnexpected(OrderServiceFailure ex) {
        log.error("Сбой сервиса заказов", ex);
        return ResponseEntity.internalServerError()
            .body(new OrderError("internal-error", null));
    }
}

record OrderError(String code, Long orderId) {}
```

В MVC локальный `@ExceptionHandler` ищется прежде глобального. Если ни один handler не подошёл, остальные резолверы MVC могут обработать исключение. В этом сценарии `ResponseStatusException` сохраняет 404, а `HttpRequestMethodNotSupportedException` даёт 405. Общий `@ExceptionHandler(Exception.class)`, возвращающий 500, мог бы перехватить оба случая раньше штатных резолверов. Про вариант с `ProblemDetail` и сохранением ответов MVC см. Q42.

Подробнее в [вопросах по Spring Boot](../../frameworks/spring/spring-boot-interview.md) и [Spring MVC](../../frameworks/spring/spring-mvc-interview.md).

## Q34. Антипаттерны обработки исключений

Наиболее частые ошибки при работе с исключениями:

**1. Пустой `catch` (swallowing exceptions):**
```java
// При недоступной БД клиент получает 200, но заказ не сохранён.
void submit(Order order) {
    try {
        repository.save(order);
    } catch (DataAccessException failure) {
    }
}
```

Пустой обработчик даёт методу завершиться нормально после ошибки сохранения. Веб-слой не получает признака сбоя. Для этого сценария ошибка должна дойти до границы, которая формирует ответ и регистрирует отказ.

**2. `catch (Exception e)` везде:**
```java
// ПЛОХО — ловит всё подряд, включая NullPointerException
try {
    process();
} catch (Exception e) {
    return defaultValue;
}
```

**3. Логирование + пробрасывание (double logging):**
```java
// ПЛОХО — одна ошибка залогируется дважды
try {
    process();
} catch (IOException e) {
    log.error("Ошибка", e);
    throw e;  // Обработчик выше тоже залогирует
}
```

**4. Использование исключений для flow control:**
```java
// ПЛОХО — исключения дорогие, не использовать для обычной логики
try {
    int value = Integer.parseInt(input);
    return value;
} catch (NumberFormatException e) {
    return 0; // "нормальный" сценарий через исключение
}
```

**5. `throw new Exception()` (потеря типизации):**
```java
// ПЛОХО — вызывающий код не знает, что именно произошло
throw new Exception("Что-то пошло не так");
// ХОРОШО — конкретный тип
throw new OrderNotFoundException(orderId);
```

Следование этим правилам — признак зрелого разработчика, что ценится на собеседовании.

---

## Q35. Как устроена цепочка исключений: `initCause()`, `getCause()`, `addSuppressed()`?

> [!quiz-input]
>
> ```text
> Тело операции бросает AssertionError E. У E включён suppression,
> исходный список пуст. В первом прогоне close() бросает отдельный
> IOException F. Во втором close() бросает тот же экземпляр E.
>
> После ручной очистки внешнему слою передаётся только тот же E.
> Отдельный сбой F должен остаться в диагностике E как сбой закрытия.
> Повторный выброс того же объекта не считается отдельным сбоем.
> Внешний слой оборачивает полученный объект в UserLoadException.
> Где читать причину и сведения о сбое закрытия в каждом прогоне?
> ```

Цепочка исключений (`Exception Chaining`) сохраняет первопричину при оборачивании одного исключения в другое. Без неё при `throw new ServiceException("error")` теряется стектрейс исходной ошибки, и по логу невозможно понять, что реально пошло не так. Каждый объект сохраняет свой стек. Средство диагностики может вывести цепочку, пройдя по `getCause()`.

Есть два независимых механизма связи: **cause** (одна причина — что вызвало это исключение) и **suppressed** (набор побочных исключений, возникших по пути, например при закрытии ресурса).

**`initCause()` и `getCause()`:**

```java
public User loadUser(long id) {
    try {
        return userRepository.findById(id);
    } catch (SQLException e) {
        throw new UserLoadException("Failed to load user " + id, e);
    }
}
```

Если класс предоставляет только конструктор с сообщением и оставляет причину неинициализированной, её можно установить один раз через `initCause(e)` (Q29).

**`addSuppressed()` / `getSuppressed()`:**

Когда основное исключение уже летит наверх, а попутно (например, в `finally` при закрытии ресурса) возникает второе — второе нельзя просто бросить, иначе первое потеряется. Его прикрепляют к основному как suppressed:

```java
static void runAndClose(AutoCloseable resource, Runnable work) throws Exception {
    Throwable primary = null;
    try {
        work.run();
    } catch (Throwable failure) {
        primary = failure;
        throw failure;
    } finally {
        try {
            resource.close();
        } catch (Throwable closeFailure) {
            if (primary == null) {
                throw closeFailure;
            }
            if (primary != closeFailure) {
                primary.addSuppressed(closeFailure);
            }
        }
    }
}
```

В первом прогоне `runAndClose` передаёт исходный `E`, а `E.getSuppressed()` содержит `F`. Во втором прогоне проверка идентичности сохраняет `E` без self-suppression. Если сбой возник только в `close()`, наружу передаётся сам сбой закрытия. Это ручная политика для освобождения ресурса. Для обычной работы с `AutoCloseable` предпочтительнее `try-with-resources`, у которого есть крайний случай self-suppression из Q13.

Если внешний диагностический слой создаст `new UserLoadException("Сбой загрузки", primary)`, причина доступна через `wrapper.getCause()`, а ошибка закрытия через `wrapper.getCause().getSuppressed()`. На самой обёртке список будет пустым. При переводе ошибки между слоями сохраняйте реальную причину, если она есть.

У `wrapper` и `E` разные списки. Java позволяет прикрепить `E` к `wrapper` как suppressed, поскольку это два разных объекта. По договору этой задачи такой дубль нарушает условия, а перенос `F` на обёртку оставляет диагностику `E` без ошибки закрытия. Вызов `E.addSuppressed(E)` выбрасывает `IllegalArgumentException`. [Java SE 26 `Throwable.addSuppressed`](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/Throwable.html#addSuppressed(java.lang.Throwable)).

Для самопроверки измените только исход тела на нормальное завершение, оставив `IOException F` в `close()`. Предскажите объект на границе слоёв и список suppressed. В этой ветви наружу выходит сам `F`. Если внешний слой его оборачивает, причиной станет `F`, а нового suppressed-элемента не будет.

---

## Q36. Что такое multi-catch (Java 7): синтаксис и ограничения?

Multi-catch (`Java 7+`) позволяет перехватить несколько несвязанных типов исключений в одном блоке `catch`, если реакция на них одинакова. До Java 7 приходилось дублировать тело обработчика в каждом `catch`:

```java
// До Java 7 — дублирование
try {
    processRequest(request);
} catch (IOException e) {
    log.error("IO error", e);
    throw new ServiceException(e);
} catch (ParseException e) {
    log.error("Parse error", e);
    throw new ServiceException(e);
}

// Java 7+ — multi-catch (pipe separator)
try {
    processRequest(request);
} catch (IOException | ParseException e) {
    // e имеет тип: lub(IOException, ParseException), здесь Exception
    log.error("Processing error", e);
    throw new ServiceException(e);
}
```

Тип параметра multi-catch определяется как `lub` (наименьшая общая верхняя граница) типов альтернатив.

**Ограничения multi-catch.** Три ключевых правила, которые часто спрашивают:

```java
// 1. Нельзя поймать связанные иерархически типы
try { ... }
catch (Exception | IOException e) { }  // ОШИБКА КОМПИЛЯЦИИ: IOException extends Exception

// 2. Переменная e в multi-catch — неявно final (нельзя переприсвоить)
catch (IOException | ParseException e) {
    e = new IOException("other");  // ОШИБКА КОМПИЛЯЦИИ
}

// 3. Если нужна разная обработка — отдельные блоки catch
catch (IOException e) { handleIo(e); }
catch (ParseException e) { handleParse(e); }
```

**Практическое применение:**
```java
// Упрощение catch аналогичных «технических» исключений
catch (JdbcException | DataAccessException e) {
    throw new RepositoryException("DB error", e);
}
```

---

## Q37. Как работает try-with-resources с `AutoCloseable` и в каком порядке закрываются ресурсы?

`try-with-resources` компилятор разворачивает в обычный `try-finally` с вызовом `close()` и `addSuppressed()` под капотом — это синтаксический сахар, а не отдельная конструкция JVM. Java пытается вызвать `close()` для успешно инициализированных ненулевых ресурсов в **обратном порядке** объявления (LIFO). Это важно, когда ресурсы зависят друг от друга — например, `ResultSet` должен закрыться раньше `Statement` и `Connection`.

```java
try (
    Connection conn = dataSource.getConnection();
    PreparedStatement stmt = conn.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery()
) {
    while (rs.next()) {
        process(rs.getString("name"));
    }
}
```

В примере порядок попыток закрытия — `rs`, `stmt`, `conn`. Исключение при закрытии одного ресурса не отменяет попытки закрыть оставшиеся.

При активной транзакции приложение должно явно завершить её через `commit` или `rollback` до закрытия. JDBC оставляет результат закрытия активной транзакции реализации. Возврат соединения в пул сам по себе не определяет исход транзакции.

**Кастомный AutoCloseable:**
```java
public class MeasuredTimer implements AutoCloseable {
    private final String name;
    private final long start = System.nanoTime();

    public MeasuredTimer(String name) { this.name = name; }

    @Override
    public void close() {
        long elapsed = System.nanoTime() - start;
        log.info("{} took {}ms", name, elapsed / 1_000_000);
    }
}

// Использование
try (MeasuredTimer t = new MeasuredTimer("processOrder")) {
    orderService.process(order);
}
// При выходе из блока close() пишет длительность, в том числе после сбоя process().

// Lock в try-with-resources:
public class AutoLock implements AutoCloseable {
    private final Lock lock;
    public AutoLock(Lock lock) { this.lock = lock; lock.lock(); }
    @Override public void close() { lock.unlock(); }
}

try (AutoLock lock = new AutoLock(reentrantLock)) {
    // После успешного захвата Java вызовет close() при выходе из блока.
}
```

**Что происходит при исключении в close():**
- Если тело блока бросило исключение И close() тоже — основное исключение пробрасывается, исключение из close() добавляется через `addSuppressed`, если у основного исключения включён suppression.
- Если тело завершилось без исключения, сбой `close()` передаётся наружу как основной.
- Если тело и `close()` бросили один объект, автоматическая попытка присоединить его к самому себе завершится `IllegalArgumentException`. См. Q13 и ручную политику Q35.

---

## Q38. Как правильно создавать кастомные исключения и зачем нужен `serialVersionUID`?

Кастомное исключение должно нести доменный смысл и весь контекст, нужный для обработки и диагностики. Пример объявления:

```java
public class OrderNotFoundException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Long orderId;

    public OrderNotFoundException(Long orderId) {
        super("Order not found: " + orderId);
        this.orderId = orderId;
    }

    public OrderNotFoundException(Long orderId, Throwable cause) {
        super("Order not found: " + orderId, cause);
        this.orderId = orderId;
    }

    public Long getOrderId() { return orderId; }
}

public abstract class DomainException extends RuntimeException {
    protected DomainException(String message) { super(message); }
    protected DomainException(String message, Throwable cause) { super(message, cause); }
}

public class InsufficientStockException extends DomainException {
    @Serial private static final long serialVersionUID = 1L;
    private final int requested;
    private final int available;

    public InsufficientStockException(int requested, int available) {
        super(String.format("Insufficient stock: requested=%d, available=%d", requested, available));
        this.requested = requested;
        this.available = available;
    }
}
```

**Зачем serialVersionUID:** `Throwable` реализует `Serializable`. Если поле отсутствует, Java вычисляет ID по структуре класса; после изменения класса десериализация может завершиться `InvalidClassException`. Явный ID полезен, когда старые сериализованные экземпляры должны оставаться совместимыми. Одинаковый `serialVersionUID` сам по себе не делает несовместимое изменение формата совместимым. Если исключения никогда не сериализуют, объявлять поле ради работы с исключениями не требуется.

---

## Q39. Как обрабатывать checked-исключения внутри лямбды?

**Проблема:** стандартные функциональные интерфейсы (`Function`, `Consumer`, `Supplier`) не объявляют checked exceptions в сигнатуре, поэтому компилятор запрещает бросать их из лямбды. А многие полезные методы (тот же `Files.readString`) как раз бросают checked `IOException`.

```java
List<String> contents = paths.stream()
    .map(path -> Files.readString(path))
    .collect(toList());
```

**Решения:**

**1. Обернуть в try-catch внутри лямбды:**
```java
List<String> contents = paths.stream()
    .map(path -> {
        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new UncheckedIOException(e);  // оборачиваем в unchecked
        }
    })
    .collect(toList());
```

**2. Вспомогательный wrapper-метод:**
```java
@FunctionalInterface
public interface ThrowingFunction<T, R> {
    R apply(T t) throws Exception;

    static <T, R> Function<T, R> wrap(ThrowingFunction<T, R> f) {
        return t -> {
            try { return f.apply(t); }
            catch (RuntimeException e) { throw e; }
            catch (IOException e) { throw new UncheckedIOException(e); }
            catch (Exception e) { throw new RuntimeException(e); }
        };
    }
}

// Использование
List<String> contents = paths.stream()
    .map(ThrowingFunction.wrap(Files::readString))
    .collect(toList());
```

Стрим вызывает адаптер при терминальной операции. `IOException` сохраняется как причина `UncheckedIOException`. Уже unchecked-ошибка выходит тем же объектом.

**3. Sneaky throw (Lombok @SneakyThrows):**
```java
@SneakyThrows  // Lombok — "пробрасывает" checked без объявления
public String readFile(Path path) {
    return Files.readString(path);
}
// Компилятор доволен, но exception всё равно летит — осторожно с обработкой!
```

**4. Unchecked-обёртки стандартной библиотеки:**
```java
// java.io предоставляет UncheckedIOException
throw new UncheckedIOException(ioException);
```

**Рекомендация:** предпочитать вариант 1 (явный try-catch) или вариант 2 (ThrowingFunction). Sneaky throw скрывает информацию от вызывающего кода.

---

## Q40. Как правильно логировать исключения и что включать в сообщение?

Главная цель — чтобы по логу можно было восстановить, что, где и при каких данных сломалось, не открывая дебаггер. Ключевые правила (подробности в комментариях кода):

```java
void handleOrder(long orderId, long userId, String requestId) {
    try {
        orderService.process(orderId);
    } catch (OrderProcessingException e) {
        // Точка обработки сбоя.
    }
}
```

**Разбор примеров:**

```java
// ПРАВИЛО 1: передавать exception как второй аргумент (не в строку!)
// ПЛОХО — логгер получает только строку без объекта исключения
log.error("Error processing order: " + e.getMessage());

// ХОРОШО — логгер сам форматирует стектрейс
log.error("Error processing order {}", orderId, e);  // {} + exception как 3й аргумент

// ПРАВИЛО 2: включать контекст (что, где, с какими данными)
log.error("Failed to process order [orderId={}, userId={}, amount={}]",
          orderId, userId, amount, e);

// ПРАВИЛО 3: не логировать и не пробрасывать одновременно (double logging)
// ПЛОХО:
catch (Exception e) {
    log.error("Error", e);
    throw new ServiceException(e);  // обработчик выше залогирует снова!
}
// ХОРОШО — либо логировать, либо пробрасывать:
catch (Exception e) {
    throw new ServiceException("Failed to process order " + orderId, e);
}
// Логировать на верхнем уровне (GlobalExceptionHandler)

// ПРАВИЛО 4: уровни логирования
// ERROR — непредвиденные ошибки (баги, недоступность внешних систем)
// WARN  — предвиденные, но нежелательные ситуации (retry, fallback)
// INFO  — бизнес-события (заказ создан, платёж принят)
// DEBUG — технические детали (SQL, запросы, параметры)

// ПРАВИЛО 5: структурированное логирование (MDC)
Map<String, String> previousContext = MDC.getCopyOfContextMap();
try {
    MDC.put("orderId", String.valueOf(orderId));
    MDC.put("userId", String.valueOf(userId));
    processOrder();
} catch (OrderProcessingException e) {
    log.error("Order processing failed", e);
} finally {
    if (previousContext == null) {
        MDC.clear();
    } else {
        MDC.setContextMap(previousContext);
    }
}
```

**Что включать в message:** ключевые ID (orderId, userId, requestId), состояние входных данных (кратко), что пытались сделать. Пароли, токены и персональные данные исключайте из сообщения, MDC и сообщений причин. Передача `Throwable` может вывести сообщения всего дерева исключений. Если источник помещает туда чувствительные данные, нужна политика очистки в доверенной границе логирования.

---

## Q41. Сколько стоит создание исключения и почему `fillInStackTrace()` дорогой?

Создание `Throwable` обычно захватывает текущий стек через `fillInStackTrace()`. Стоимость зависит от реализации JVM, глубины стека и режима захвата; массив `StackTraceElement` может материализоваться отдельно при чтении стека. В горячем пути эту стоимость стоит измерять, прежде чем менять код.

Точные цифры зависят от JVM, нагрузки и числа кадров; универсального коэффициента относительно `if` нет.

**Проверка ожидаемого пустого значения до парсинга:**
```java
public int parseOrDefault(String s, int defaultVal) {
    if (s == null || s.isBlank()) return defaultVal;
    try { return Integer.parseInt(s); }
    catch (NumberFormatException e) { return defaultVal; }
}
```

Эта проверка убирает исключение для пустого значения. Неверный числовой формат по-прежнему обрабатывается через `NumberFormatException`; выбор политики зависит от контракта метода и измерений.

**Оптимизация — кастомное исключение без стектрейса:**
```java
// Для каждого выброса создаётся отдельный объект.
public class NoMoreElementsException extends RuntimeException {
    public NoMoreElementsException() {
        super(null, null, true, false);
    }
}

// Базовый класс с отключённым стектрейсом
public class LightweightException extends RuntimeException {
    public LightweightException(String message) {
        super(message, null, true, false);  // writableStackTrace = false
    }
}
```

Четвёртый аргумент конструктора отключает запись стека. Третий оставляет suppression включённым. Свежий объект изолирует список suppressed для каждого выброса. Общий экземпляр с включённым suppression мог бы сохранить ошибки закрытия от предыдущего вызова.

**JIT и исключения.** В HotSpot 26 компилятор C2 при определённых условиях может использовать заранее созданный объект без стека для некоторых неявных сбоев. На этот путь влияет `OmitStackTraceInFastThrow`. В показанном примере `Integer.parseInt("12x")` явно создаёт `NumberFormatException`. Частота вызова сама по себе не включает C2 fast throw для этого примера.

---

## Q42. Как организовать глобальную обработку исключений в Spring (`@ControllerAdvice`, `ProblemDetail`)?

```text
Spring Boot 3.5.16, Spring MVC 6.2.19, стандартные резолверы исключений.
Включено spring.mvc.problemdetails.enabled=true.
GET /api/orders/42 выбрасывает OrderNotFoundException с Long id = 42.
POST: подключён Bean Validation, аргумент @Valid @RequestBody,
параметра BindingResult нет. Тело запроса нарушает ограничение DTO.
Контракт POST требует 422. PUT на путь GET не поддерживается.
Локальные обработчики в контроллере отсутствуют.
Как организовать ответы MVC и приоритет обработчиков?
```

Используем контроллер из Q33 и добавляем следующий advice. Это отдельная конфигурация для примера Q42. В контроллере POST подключён Bean Validation, например через `spring-boot-starter-validation`, и используется `@Valid @RequestBody` без параметра `BindingResult`. Код использует API Spring Framework 6.2.

```java
@org.springframework.core.annotation.Order(-1)
@RestControllerAdvice
class ApiProblemAdvice extends ResponseEntityExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(ApiProblemAdvice.class);

    @ExceptionHandler(OrderNotFoundException.class)
    ResponseEntity<ProblemDetail> handleNotFound(OrderNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND, "Заказ не найден");
        problem.setType(URI.create("https://api.example.com/errors/order-not-found"));
        problem.setTitle("Order Not Found");
        problem.setProperty("orderId", ex.getOrderId());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.UNPROCESSABLE_ENTITY, "Некорректные данные заказа");
        problem.setTitle("Validation Failed");
        return handleExceptionInternal(ex, problem, headers,
            HttpStatus.UNPROCESSABLE_ENTITY, request);
    }

    @ExceptionHandler(OrderServiceFailure.class)
    ResponseEntity<ProblemDetail> handleUnexpected(OrderServiceFailure ex) {
        log.error("Сбой сервиса заказов", ex);
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.INTERNAL_SERVER_ERROR, "Внутренняя ошибка сервера");
        return ResponseEntity.internalServerError().body(problem);
    }
}
```

Для `GET /api/orders/42` ответ имеет HTTP-статус 404 и тело `application/problem+json`. MVC подставляет текущий путь в `instance`, если поле не задано. Расширение `orderId` разрешено контрактом API.

```json
{
  "type": "https://api.example.com/errors/order-not-found",
  "title": "Order Not Found",
  "status": 404,
  "detail": "Заказ не найден",
  "instance": "/api/orders/42",
  "orderId": 42
}
```

Унаследованные обработчики сохраняют статус и заголовки встроенных ошибок MVC. В частности, `ResponseStatusException(404)` сохраняет 404, а при неподдерживаемом методе клиент получит 405 и заголовок `Allow`. Узкий обработчик `OrderServiceFailure` отдаёт 500 с общим сообщением. У ошибок до входа в MVC, например в Servlet-фильтре, своя граница обработки.

Ручной возврат `ProblemDetail` работает без `spring.mvc.problemdetails.enabled=true`. В Boot 3.5.16 при включённом свойстве и отсутствии бина `ResponseEntityExceptionHandler` автоконфигурация регистрирует свой обработчик с порядком `0`. В показанном листинге наследник `ResponseEntityExceptionHandler` уже есть, поэтому Boot свой бин не создаёт. `@Order(-1)` задаёт приоритет относительно других зарегистрированных advice.

Другой вариант использует обычный `@RestControllerAdvice` с отдельным `@ExceptionHandler(MethodArgumentNotValidException.class)` без наследования. Если в контексте тогда есть встроенный advice Boot и оба обработчика применимы, обычный advice с `@Order(1)` уступит Boot: POST вернёт 400. С `@Order(-1)` сработает наш обработчик и вернёт 422 по контракту API. [Автоконфигурация Spring Boot 3.5.16](https://github.com/spring-projects/spring-boot/blob/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/web/servlet/WebMvcAutoConfiguration.java#L624-L635).

Для Spring Framework 7 используйте `HttpStatus.UNPROCESSABLE_CONTENT` или `ResponseEntity.unprocessableContent()`.

В одном advice совпадение по корневому исключению имеет приоритет перед совпадением по причине. Между разными advice порядок важнее: совпадение по причине в более приоритетном advice может выиграть у совпадения по корневому исключению в менее приоритетном. Формат тела описан в [RFC 9457](https://www.rfc-editor.org/rfc/rfc9457.html).

---

## See also

- [Java Core](java-core-interview.md) — базовые вопросы по Java
- [Java 8](java-8-interview.md) — лямбды, `Stream API`, `Optional`
- [Java I/O и NIO](java-io-nio-interview.md) — ввод-вывод и работа с ресурсами
- [Java Concurrency](java-concurrency-interview.md) — многопоточность и обработка ошибок в потоках
- [Java OOP](java-oop-interview.md) — наследование и полиморфизм (контракт `throws`)
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — `@ExceptionHandler`, `@ControllerAdvice`
- [Логирование](../../logging/logging-interview.md) — логирование исключений

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
- [Шпаргалка: Java: обработка исключений](../../../languages/java/java-exceptions.md) — теория
